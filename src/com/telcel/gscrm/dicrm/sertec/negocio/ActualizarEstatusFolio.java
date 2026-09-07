package com.telcel.gscrm.dicrm.sertec.negocio;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;


import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatosDocumentoSAP;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.HistoricoEstatusVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;


public class ActualizarEstatusFolio {

    /** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(ActualizarEstatusFolio.class);
    
    private ActualizaDiagnosticoService actualizaDiagnosticoService = new ActualizaDiagnosticoService();
    private InsertaComentarioService insertaComentarioService = new InsertaComentarioService();
    private ConsultaHistoricoSertec consultaHistoricoSertec = new ConsultaHistoricoSertec();
    
    String folio = "";
	/**
	 * M�todo que actualiza el estatus del folio dependiendo de la opci�n
	 * seleccionada.
	 * 
	 * @return El nombre del result al que se va a redirigir.
	 */
	@SuppressWarnings("unused")
	public String actualizarEstatus(Usuario user, OficinaDeVenta ofna, FolioVO folioVO, String txtComentario,
			boolean isRobado, String reparacionRealizada, String txtNuevoEsnImei, String idSigEstatus, String isVirtual) {
		log.debug("Entra en execute() de actualizar estatus Folio");		
		
		List listaDeEnvio = new LinkedList();
		DatosDocumentoSAP datosSAP = new DatosDocumentoSAP();
		String reenvio = "success";
		String estatusAux = "";
		//isReingreso = "false";
		folio = folioVO.getFolio();		
		
		try {

			//seteamos el valor para programaHTC
			if (folioVO.getCveModelo() != null) {
				if (folioVO.getCveMarca().equals(Settings.MARCA_PROGRAMAHTC) && folioVO.getCveModelo().toUpperCase().equals(Settings.MODELO_PROGRAMAHTC)){
					folioVO.setProgramaHTC("1");
					//modificamos para agregar comentario cuando se esta selccionando el check...
					ComentarioVO comentario = new ComentarioVO();
					comentario.setUsuarioCrea(user.getCveUsuario());
					StringBuffer textoComentario = new StringBuffer("SE HA SELCCIONADO ENVIO POR PROGRAMA UH OH");
					comentario.setDescripcion(textoComentario.toString());
					comentario.setFolio(folioVO.getFolio());
					comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
					            
					insertaComentarioService.insertaComentario(comentario);
				}
			}
			// Asignamos el estatus 
			folioVO.setIdEstatus(Integer.parseInt(idSigEstatus));
			
			if (txtComentario != null && txtComentario.length() > 230)
				txtComentario = txtComentario.substring(0, 230);
	    					
			HistoricoEstatusVO historicoEstatusVO = new HistoricoEstatusVO();
			historicoEstatusVO.setFolio(folioVO.getFolio());
			historicoEstatusVO.setUsuario(user.getCveUsuario());
			historicoEstatusVO.setComentario(txtComentario);
				
			historicoEstatusVO.setIdEstatus(Integer.valueOf(idSigEstatus));
			historicoEstatusVO.setFechaHistorico(new java.sql.Date(DateUtil.getFechaActualMillis(0)));

			DiagnosticoVO diagnosticoVO = new DiagnosticoVO();
			diagnosticoVO.setFolio(folioVO.getFolio());
			diagnosticoVO.setIsVirtual(isVirtual);
			diagnosticoVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
			if(Settings.PENDIENTE_RECIBIR_PMT.equals(idSigEstatus)){
				diagnosticoVO.setDiasCompensacion(4);
			}		
			
			crearDiagnostico(diagnosticoVO, user.getCveUsuario(), isRobado, reparacionRealizada, txtNuevoEsnImei, idSigEstatus);				
			actualizaDiagnosticoService.diagnostico(diagnosticoVO, folioVO,	historicoEstatusVO, user, ofna);														
			} catch (ECACException e) {
				log.error("execute() - Error al utilizar el Servicio!", e);
				//TODO MSC Estos action mandan exception pero mandan como si fueran success 
				if (e.toString().contains("SAP")) {
					log.error("Error en SAP ");
					return "Error al procesar la solicitud con el sistema SAP.";
				} else {
					log.debug("Sale de execute() de actualizar estatus Folio con excepcion ECACException y result: ERROR");		
					return "Sale de execute() de actualizar estatus Folio con excepcion ECACException y result: ERROR";
				}
			} 
	
		log.debug("Sale de execute() de actualizar estatus Folio con: "+reenvio);		
		return reenvio;
		
	}
	
	public String actualizarEstatusMR(String imei) {
		log.debug("Entra en execute() de actualizar estatus Folio");
		String reenvio = "success";
		Boolean resultado = false;
		try {
			resultado = actualizaDiagnosticoService.moduloResgurdoAct(imei);
		} catch (ECACException e) {
			log.error("execute() - Error al utilizar el Servicio!", e);
		} 
		if(!resultado){
			reenvio = "NonSuccess";
		}
		return reenvio;
		
	}
	
	/**
	 * M�todo que complementa un diagnosticoVO con informaci�n que queremos se
	 * actualice en la BD.
	 * 
	 * @param diagnosticoVO
	 *            El Objeto a almacenar.
	 * @param cveUsuario
	 *            Clave del usuario en session.
	 * @throws ECACException
	 *             Excepci�n de negocio.
	 */
	private void crearDiagnostico(DiagnosticoVO diagnosticoVO, String cveUsuario, boolean isRobado,
			String reparacionRealizada, String txtNuevoEsnImei, String idSigEstatus) throws ECACException {
			
		String tSiniestro = reparacionRealizada.substring(7, 13);
		
		
		diagnosticoVO.setFolio(folio);
		if(Settings.PENDIENTE_RECIBIR_PMT.equals(idSigEstatus)){
			diagnosticoVO.setUsuarioDiagnostico(cveUsuario);
			diagnosticoVO.setFechaDiagnostico(DateUtil.getFechaActualDate(0));
			String idFalla="";
			String desDiagnostico="";
			String comtGarantia="";
			// Se coloca la primer falla
			if (isRobado){
				idFalla = "6854";
				desDiagnostico = "EQUIPO REPORTADO POR ROBO Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL";
				comtGarantia=  "NO, EQUIPO ROBADO";
			}else if (tSiniestro.equals("MLFUNC")){
				idFalla = "9105";
				desDiagnostico = "EQUIPO REPORTADO POR MLFUNC Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL";
				comtGarantia= "NO, EQUIPO MLFUNC";
			}else if (tSiniestro.equals("NOTECH")){
				idFalla = "9574";
				desDiagnostico = "CLIENTE INSATISFECHO CON SU EQUIPO Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL";
				comtGarantia= "NO, EQUIPO NOTECH";
			}else if (tSiniestro.equals("REEMPL")){
				idFalla = "17641";
				desDiagnostico = "EQUIPO REEMPLAZADO POR REPARACION, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL";
				comtGarantia= "NO, EQUIPO PickupOnly";
			}else{
				idFalla = "7013";
				desDiagnostico = "EQUIPO REPORTADO POR DA�O Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL";
				comtGarantia=  "NO, EQUIPO DA�ADO";
			}

			// String idFalla = (isRobado) ? "6854" : "7013";
			diagnosticoVO.setIdFalla(Integer.valueOf(idFalla));
			diagnosticoVO.setFallas(idFalla);
			//diagnosticoVO.setDiagnostico((isRobado) ? 
				//"EQUIPO REPORTADO POR ROBO Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL" : 
					//"EQUIPO REPORTADO POR DA�O Y CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL");
			diagnosticoVO.setDiagnostico(desDiagnostico);
			diagnosticoVO.setComentarioGarantia(comtGarantia);
			diagnosticoVO.setIdGarantia(42);	// No tiene garantia
			//diagnosticoVO.setComentarioGarantia((isRobado) ? "NO, EQUIPO ROBADO" : "NO EQUIPO DA�ADO");
		}
		establecerSecciones(diagnosticoVO, cveUsuario, isRobado, reparacionRealizada, txtNuevoEsnImei, idSigEstatus);
		
		log.debug("Saliendo de crearDiagnostico()");
	}
	
	/**
	 * M�todo extraido para establecer las secciones de los diferentes JSPs que
	 * se pueden mostrar.
	 * 
	 * @param diagnosticoVO
	 *            El VO que estamos complementando dependiendo de la secci�n
	 * @param cveUsuario
	 *            Clave del usuario en session.
	 * @param ofna
	 *            Objeto en session de la Oficina de Ventas.
	 * 
	 * @throws ECACException
	 *             Excepci�n de negocio.
	 */
	private void establecerSecciones(DiagnosticoVO diagnosticoVO, String cveUsuario,  
			boolean isRobado, String reparacionRealizada, String txtNuevoEsnImei, String idSigEstatus) throws ECACException {
		
		if(Settings.PENDIENTE_RECIBIR_PMT.equals(idSigEstatus)){
			log.debug("Entra a secPMT para poner la reparaci�n");
			diagnosticoVO.setFolioEcac(0L);
			if(isRobado)
				diagnosticoVO.setTipoReparacion(256);
			else if (diagnosticoVO.getIdFalla() == 6866)
				diagnosticoVO.setTipoReparacion(303);
			else 
			diagnosticoVO.setTipoReparacion(255);			
			diagnosticoVO.setRepExpress("0");
	
			diagnosticoVO.setReparacion(reparacionRealizada);	
			diagnosticoVO.setFechaReparacion(DateUtil.getFechaActualDate(0));
		
			diagnosticoVO.setNuevoEsnImei(txtNuevoEsnImei);		
			diagnosticoVO.setUsuarioRepara(cveUsuario);
		}
	}
	
	public String editaFolio(String folio, String cveUsuario, String nombreUsuario, String marca, String modelo, String telefono,
			String nombre, String telContacto1, String telContacto2, String email, String iccid, String falla,
			String accesorios, String carcaza, String display, String teclado, String antena, String camarat, String botonesl, String sensorh) {
		String reenvio = "error";
		log.debug("Entra a editaFolio()");
		
		try {			
			if (actualizaDiagnosticoService.editaFolio(folio, cveUsuario, marca, modelo, telefono,
					nombre, telContacto1, telContacto2, email, iccid, falla,
					accesorios, carcaza, display, teclado, antena, camarat, botonesl, sensorh)) {
				ComentarioVO comentarioVO = new ComentarioVO();
				comentarioVO.setDescripcion("Se editan datos generales del Folio Sertec dsde el Servicio Web");
				comentarioVO.setDiferenciaHoraria(0);
				comentarioVO.setFechaComentario(new Date());
				comentarioVO.setFolio(folio);
				comentarioVO.setNombreCompletoComentario(nombreUsuario);
				comentarioVO.setUsuarioCrea(cveUsuario);
				insertaComentarioService.insertaComentario(comentarioVO);
				reenvio = "success";
			}
			
		} catch (ECACException e) {
			log.error("execute() - Error al utilizar el Servicio!", e);
			return "error"; 
		} 
		
		log.debug("Sale de editaFolio()");
		return reenvio;	
	}
	 public String cancelarFolioASURION(OficinaDeVenta ofna, Usuario usuario, String originalAssetIMEI, String replacedAssetIMEI) {    
	    	log.debug("Entra a cancelarFolioASURION()");
	    	List<FolioVO> listaHistFoliosCandados = null;
	    	Integer estatusCancela = Integer.valueOf(Settings.CANCELADO);
	    	String regresa = "nonsuccess";
			try {
				listaHistFoliosCandados = consultaHistoricoSertec.consultarBDHistFolios(originalAssetIMEI);
			} catch (ECACException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
			Boolean contador = false;
	    	log.debug("cancelarFolioASURION() - Obtengo listaFolios: ");    	    	
	    	if (!listaHistFoliosCandados.isEmpty() && listaHistFoliosCandados!=null) {
				for(FolioVO valor : listaHistFoliosCandados){	
					if (Settings.CANCELADO.equals(valor.getIdEstatus().toString())){
    					contador = false;
    				}else if(Settings.ENTREGADO_CLIENTE.equals(valor.getIdEstatus().toString())){
    					contador = false;
        			}else if(Settings.ENTREGADO_ACC.equals(valor.getIdEstatus().toString())){
        				contador = false;
            		}else if(Settings.NOTIFICAR_REPARACION_CON_COSTO_ECSA.equals(valor.getIdEstatus().toString())){
            			contador = false;
                	}else if(Settings.CANCELADO_ECSA.equals(valor.getIdEstatus().toString())){
                		contador = false;
                    }else if(Settings.CANCELADO_ACC.equals(valor.getIdEstatus().toString())) {
                    	contador = false;
                    }else if(Settings.BUY_BACK.equals(valor.getIdEstatus().toString())) {
                        contador = false;
                    }else if(Settings.ASESORIA.equals(valor.getIdEstatus().toString())) {
                        contador = false;                        	
                    }else if(valor.getIdEstatus()==1089) {
                        contador = false;                        	
                    }else{
                        contador = true;
                    }
					if(contador == true){
						if(!"".equals(valor.getEsnImeiNuevo())){
							if(!replacedAssetIMEI.equals(valor.getEsnImeiNuevo())){						
								String folioCancela = valor.getFolio().toString();
								try {	
									if (actualizaDiagnosticoService.canceaFolioASR(folioCancela, estatusCancela)&&
											actualizaDiagnosticoService.histFolioASR(folioCancela, estatusCancela)) {									
										regresa = "success";
									}
								} catch (ECACException e) {
									log.error("execute() - Error al utilizar el Servicio!", e);
									return "error"; 
								} 
							}
						}
						
					}
				}    
	    	}
	    	return regresa;
	}
}
