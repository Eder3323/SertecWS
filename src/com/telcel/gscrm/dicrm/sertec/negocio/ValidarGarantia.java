package com.telcel.gscrm.dicrm.sertec.negocio;

import java.io.StringReader;
import java.rmi.RemoteException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImei;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiProxy;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiSoapBindingStub;
import com.sertec.gscrm.dicrm.sertec.dao.SerieAD;
import com.telcel.gscrm.dccrm.telcelup.consulta.TelcelUpProxy;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatosSapVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;
import com.telcel.sds.crm.prepago.gsm.ServiciosGerenciaSisCRM;
import com.telcel.sds.crm.prepago.gsm.ServiciosGerenciaSisCRMProxy;
import com.telcel.sds.crm.prepago.gsm.ServiciosGerenciaSisCRMSoapBindingStub;
import com.telcel.sds.m2k.web.servicios.ControlWebService;
import com.telcel.sds.m2k.web.servicios.ControlWebServiceProxy;
import com.telcel.sds.m2k.web.servicios.ControlWebServiceSoapBindingStub;

public class ValidarGarantia {

    /** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(ValidarGarantia.class);
	
    private ConsultaHistoricoSertec consultaHistoricoSertec = new ConsultaHistoricoSertec();
    private DatosSapService datosSapService = new DatosSapService();
    
    private DatosSapVO datosSap;   
    private boolean banderaFoliosSinCerrar;
    private boolean banderaEquipoRobado;
    private String consultaImei = "";
    
    String consultaFechaHist;
    private String consultaImeiPMT = null; 
    private Map mapaMateriales9000;

	public static DocumentBuilderFactory secureFactory() throws ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

		factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
		factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
		factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
		factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

		factory.setXIncludeAware(false);
		factory.setExpandEntityReferences(false);

		return factory;
	}
    
	public String consultarEsnImei(OficinaDeVenta ofna, Usuario usuario, String txtEsnImei) {
        log.debug("Entra a consultarEsnImei()");
        boolean reemplazaMat = false;
        String validacion = "success";
        try {
   	        	        	
                List<FolioVO> listaHistFoliosCandados = consultaHistoricoSertec.consultarBDHistFolios(txtEsnImei);
            	log.debug("consultarEsnImei() - Obtengo listaFolios: ");
            	Boolean contador = false;
            	banderaFoliosSinCerrar = false;
            	if (!listaHistFoliosCandados.isEmpty()) {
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
                        }else if(valor.getIdEstatus()==995) {
                            contador = false;                        	
                        }else if(valor.getIdEstatus()==991) {
                            contador = false;                        	
                        }else{
                            contador = true;
                         break;
                        }
        			}    
            	}
            	if(contador == true){
            		banderaFoliosSinCerrar = true;
            	}

    		if(!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)){
        		log.debug("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: txtEsnImei]");
        		if ("1".equals(Settings.ACTIVA_FECHAACTIVACION)) {
        		try {
        			//Fecha historico de llamadas
        			ServiciosGerenciaSisCRMProxy serviciosGerenciaSisCRMProxy = new ServiciosGerenciaSisCRMProxy();
        			serviciosGerenciaSisCRMProxy.setEndpoint(Settings.WS_HISTORICO_IMEI);
        			ServiciosGerenciaSisCRM serviciosGerenciaSisCRM = serviciosGerenciaSisCRMProxy.getServiciosGerenciaSisCRM();
        			((ServiciosGerenciaSisCRMSoapBindingStub)serviciosGerenciaSisCRM).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
        			String consultaImeiHistorico_xml = serviciosGerenciaSisCRMProxy.getDatosImeiHistorico(txtEsnImei);

					DocumentBuilderFactory docBuilderFactoryHist = secureFactory();
					DocumentBuilder docBuilderHist = docBuilderFactoryHist.newDocumentBuilder();
					Document docHist = docBuilderHist.parse(new InputSource(new StringReader(consultaImeiHistorico_xml)));
        			docHist.getDocumentElement().normalize();
             	
        			NodeList listaNodosHijosHist = docHist.getElementsByTagName("ItemHistoricoImei");
             	
        			int contHist=0;
        			for(int i=0; i<listaNodosHijosHist.getLength(); i++){
        				// se extrae el nodo
        				Node historicoImei = listaNodosHijosHist.item(i);
        				Element elementoHist = (Element) historicoImei;
        				//	se valida que nodo sea del tipo element_node
        				if(historicoImei.getNodeType() == Node.ELEMENT_NODE){
        					// se convierte el nodo a elemento para extraer los valores
        					String status = getTagValue("status",elementoHist);        					
        					if(contHist==1){        						
        						consultaFechaHist = getTagValue("fechaMovto",elementoHist);        						
        						contHist = 2;
        					}
        					if(status.contains("Inicial")){
        						contHist++;
        					}
        				}
        			}//Termina Fecha historico de llamadas
        		
        		} catch (Exception e) {        			        			
                    	e.printStackTrace();
        		}        			
        		}
        		
        		//Servicio que consultar� si el IMEI cuenta con el beneficio de Telcel UP
        		String folioAsurion = null;
        		if(!Settings.CONTINGENCIA_CIRCULO_AZUL.equals(Settings.CONTINGENCIA_CIRCULO)){
        			log.debug("Entra al WS de Circulo Azul");
        			Integer regionC = Integer.valueOf(ofna.getRegion());
        			Boolean respuesta= false; //Variable de prueba 
        			try {
        				TelcelUpProxy proxy = new TelcelUpProxy(Settings.WS_CIRCULO_IMEI);
        				String cadenaEnvia = "<PETICION><LINEA><IMEI>" + txtEsnImei +
        						"</IMEI><REGION>" + String.valueOf(regionC) + 
        						"</REGION></LINEA><SEGURIDAD><USUARIO>SERTEC</USUARIO></SEGURIDAD></PETICION>";
        				log.debug("Solicitud Circulo Azul:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: cadenaEnvia]");
        				String consultaImei_TelcelUp = proxy.telcelUpImei(cadenaEnvia);	
        				
        				log.debug("Respuesta Circulo Azul:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: consultaImei_TelcelUp]");
						DocumentBuilderFactory docBuilderFactory = secureFactory();
						DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
						Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_TelcelUp)));
                     	doc.getDocumentElement().normalize();
                     	Element elemento = (Element) doc.getElementsByTagName("LINEA").item(0);
                     	NodeList ImeiDesc = elemento.getElementsByTagName("FOLIO").item(0).getChildNodes();
                     	if(ImeiDesc != null){
                     		folioAsurion = ImeiDesc.item(0).getNodeValue();
                         	log.debug("Folio Asurion recibido:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioAsurion]");
                         	if(folioAsurion != null){
                         		if(!"".equals(folioAsurion)){
                         			respuesta = true;
                         		}else{
                         			respuesta = false;
                         		}                 		
                         	}else{
                         		respuesta = false;
                         	}
                     	}else{
                     		respuesta = false;
                     	}
                     	
        			}catch (Exception e) {
						log.error("Validacion Circulo Azul:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exceptionMessage]");
						/*
						log.error("Error en validación de garantía (Circulo Azul): {}",
								LogUtils.sanitize(e.getMessage()), e);
						*/
					}
         			log.debug("Validacion Circulo Azul resultado:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: respuesta]");
        			if(respuesta){
        				validacion = "telcelUp";
        			}
        		}
        		
        		String estatusConsulta = "";
        		String proveedor_value = "";
        		String esnimei_value = "";
        		String marca_value = "";
        		String modelo_value = "";
    			try {
    				ConsultaIccidImeiProxy proxyImei = new ConsultaIccidImeiProxy(); 
    				proxyImei.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
    				ConsultaIccidImei consulta = proxyImei.getConsultaIccidImei();
    				((ConsultaIccidImeiSoapBindingStub)consulta).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
                
                	String consulta_xml = proxyImei.getEstatusIMEI(txtEsnImei); 
                	log.debug("Respuesta BD Marcas:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: consulta_xml]");

					DocumentBuilderFactory docBuilderFactory = secureFactory();
					DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
                 	Document doc = docBuilder.parse(new InputSource(new StringReader(consulta_xml)));
                 	doc.getDocumentElement().normalize();
                 	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
                 	NodeList codigoSalida = elemento.getElementsByTagName("codigosalida").item(0).getChildNodes();
                 	estatusConsulta = codigoSalida.item(0).getNodeValue();
                 	
                 	NodeList estatus_node = elemento.getElementsByTagName("estatus").item(0).getChildNodes();
                 	String estatus_value = estatus_node.item(0).getNodeValue();
                 	
                 	NodeList esnimei_node = elemento.getElementsByTagName("imei").item(0).getChildNodes();
                 	esnimei_value = esnimei_node.item(0).getNodeValue();
                 	NodeList marca_node = elemento.getElementsByTagName("marca").item(0).getChildNodes();
                 	marca_value = marca_node.item(0).getNodeValue();
                 	NodeList modelo_node = elemento.getElementsByTagName("modelo").item(0).getChildNodes();
                 	modelo_value = modelo_node.item(0).getNodeValue();
                 	NodeList proveedor_node = elemento.getElementsByTagName("proveedor").item(0).getChildNodes();
                 	proveedor_value = proveedor_node.item(0).getNodeValue();
                 	
                 	if ("10".equals(estatus_value))
                 		banderaEquipoRobado = true;
                 	else 
                 		banderaEquipoRobado = false;
                 	
                } catch (RemoteException e) {
            		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
                    	datosSap.setProcesamientoGarantia("ERROR : Caduco el tiempo de respuesta.");	
            		} else {
                    	datosSap.setProcesamientoGarantia("ERROR : El WS no responde.");
                        e.printStackTrace();
                    }	
                }
    			
    			 datosSap = (DatosSapVO) datosSapService.consultarSapEcac(txtEsnImei, ofna).get(0);
    			 log.debug("Validacion Datos SAP:: DATO NO IMPRIMIBLE POR VERACODE [variables omitidas: datosSap, cveMarca, cveModelo, descModelo, descMarca, descProveedor]"); 
    			
    			if (datosSap.getHistoricoSap().equals("Si")) {
        			datosSap.setProcesamientoGarantia("Si");
        		} else {	
                 	if (estatusConsulta.equals("-1")) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");                 		
                 	} else if (!(proveedor_value.toUpperCase()).matches(Settings.PROVEEDORES_GARANTIA_SIANTEL)) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");
                 	} else {
                 		datosSap.setProcesamientoGarantia("Si");
                 		datosSap.setEsnImei(esnimei_value);
                 		datosSap.setDescMarca(marca_value);
                 		datosSap.setDescModelo(modelo_value);
                 		datosSap.setDescProveedor(proveedor_value);
                 	}
        		}
        		
        		String region = "";
        		if(!Settings.CONTINGENCIA_M2K_ACTIVA.equals(Settings.CONTINGENCIA_M2K)){
                	try{
                		log.debug("Entra a M2K");
                    	ControlWebServiceProxy consultaSeguroPMT = new ControlWebServiceProxy();            	
                    	consultaSeguroPMT.setEndpoint(Settings.WS_MDOSK);
                    	ControlWebService interfazPmt = consultaSeguroPMT.getControlWebService();
                    	((ControlWebServiceSoapBindingStub)interfazPmt).setTimeout(Settings.TO_WS_MDOSK*1000);                    	
                    	//String regionConsutla = region.substring(2,3);
                    	String regionConsutla = "I";
                    	String mandaInformacion = Settings.TRAMAMDOSKUNO+regionConsutla+Settings.TRAMAMDOSKDOS+Settings.TRAMAMDOSKTRES+txtEsnImei+Settings.TRAMAMDOSKFIN;
                    	String consultaImei_xmlPMT =  consultaSeguroPMT.ejecutaServicio(mandaInformacion);
                    	log.debug("Respuesta m2k recibida:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: consultaImei_xmlPMT]");
						DocumentBuilderFactory docBuilderFactory = secureFactory();
						DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
                     	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xmlPMT)));
                     	doc.getDocumentElement().normalize();
                     	Element elemento = (Element) doc.getElementsByTagName("RespuestaOK").item(0);
                     	NodeList imeiDesc = null;
                     	if(elemento!=null){
                     		imeiDesc = elemento.getElementsByTagName("IndSeg").item(0).getChildNodes();
                     	}else{
                     		elemento = (Element) doc.getElementsByTagName("RespuestaError").item(0);
                     		imeiDesc = elemento.getElementsByTagName("ESTATUS").item(0).getChildNodes();
                     	}
                     	
                     	consultaImeiPMT = imeiDesc.item(0).getNodeValue();
                     	if ("null".equals(consultaImeiPMT.toString())) {
                     		consultaImeiPMT = "No";
                     	}else if ("S".equals(consultaImeiPMT)){
                     		consultaImeiPMT = "Si";
                     	}else if ("FALLIDO".equals(consultaImeiPMT)){
                     		consultaImeiPMT = "No";
                     	}
                    }catch (Exception e) {
                		if ((e+"").indexOf("java.net.SocketTimeoutException") > 0) {
                			consultaImeiPMT = "SERVICIO NO DISPONIBLE";
                		} else {
                			consultaImeiPMT = "SERVICIO NO DISPONIBLE";
                        	e.printStackTrace();
                        }	
                    }
                }else{
                	consultaImeiPMT = "CONTINGENCIA M2K ACTIVA";
                }
        		                                        
                if(consultaFechaHist!=null){
                	SimpleDateFormat formatoDelTexto = new SimpleDateFormat("dd-MMM-yy",Locale.ENGLISH);
            		String strFecha = consultaFechaHist;
            		Date fecha = null;
            		try {
            			fecha = formatoDelTexto.parse(strFecha);
            		} catch (ParseException ex) {
            			ex.printStackTrace();
            		}
                    datosSap.setFechaActivacionImei(fecha);
                }
                
                
                if(!banderaFoliosSinCerrar){
                	String folioAux = consultaHistoricoSertec.consultarIMEINuevo(txtEsnImei);
                    if(folioAux!=null){
                    	String mensajePMT = consultaHistoricoSertec.consultaHistoricoPMT(folioAux);
                    	if(mensajePMT.equals("ASURION")){
                    		validacion = "estatusA";                		                	
    					} else if (mensajePMT.equals("TELCEL")) {
    						if ("Si".equals(datosSap.getProcesamientoGarantia())
    								&& "Si".equals(consultaImeiPMT)) {
    							validacion = "estatusA";
    						} else if ("Si".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "No".equals(consultaImeiPMT)) {
    							validacion = "success";
    						} else if ("No".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "Si".equals(consultaImeiPMT)) {
    							validacion = "estatusA";
    						} else if ("No".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "No".equals(consultaImeiPMT)) {
    							validacion = "success";
    						} else {
    							validacion = "success";
    						}
    					}
                    }
                }
                          	
               	
    		} else {
        		log.debug("Contingencia SAP activa:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: CONTINGENCIA_SAP_MENSAJE]");        		
                log.debug("Sale de consultarEsnImei() con: ST:CONTINGENCIA_SAP y result: ERROR");
                return "consultarEsnImei() - Contingencia SAP " + Settings.CONTINGENCIA_SAP_MENSAJE;        		
        	}

    		
			
    				
        }catch (ECACException ge) {
            log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("/jspSertec/servicioClientes/validarGarantia/vg_selHistoricoSap.jsp");
            setTipo(false);
            setType("AJAX");*/
            log.debug("Sale de consultarEsnImei() con: ECACException y result: ERROR");
            return "consultarEsnImei() - Error al utilizar el Servicio! - "+ge;
        }catch (Exception e){
        	log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            log.debug("Sale de consultarEsnImei() con: Exception y result: ERROR");
            return "consultarEsnImei() - Error al utilizar el Servicio! - "+e;  
        }
             
        
        log.debug("Saliendo de consultarEsnImei() con: SUCCESS");
        return validacion;
    }
	
	
	public DatosSapVO consultarEsnImeiExtranet(OficinaDeVenta ofna, String txtEsnImei) {
        log.debug("Entra a consultarEsnImei()");
        boolean reemplazaMat = false;
        String validacion = "success";
        try {
   	        	        	                

    		if(!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)){
        		log.debug("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: txtEsnImei]");
        		
        		
        		String estatusConsulta = "";
        		String proveedor_value = "";
        		String esnimei_value = "";
        		String marca_value = "";
        		String modelo_value = "";
    			
    			
    			 datosSap = (DatosSapVO) datosSapService.consultarSapEcac(txtEsnImei, ofna).get(0);
    			 log.debug("Validacion Datos SAP:: DATO NO IMPRIMIBLE POR VERACODE [variables omitidas: datosSap, cveMarca, cveModelo, descModelo, descMarca, descProveedor, material]"); 
    			
    			if (datosSap.getHistoricoSap().equals("Si")) {
        			datosSap.setProcesamientoGarantia("Si");
        		} else {	
                 	if (estatusConsulta.equals("-1")) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");                 		
                 	} else if (!(proveedor_value.toUpperCase()).matches(Settings.PROVEEDORES_GARANTIA_SIANTEL)) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");
                 	} else {
                 		datosSap.setProcesamientoGarantia("Si");
                 		datosSap.setEsnImei(esnimei_value);
                 		datosSap.setDescMarca(marca_value);
                 		datosSap.setDescModelo(modelo_value);
                 		datosSap.setDescProveedor(proveedor_value);
                 	}
        		}        		        		          	               	
    		} else {
        		log.debug("Contingencia SAP activa:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: CONTINGENCIA_SAP_MENSAJE]");        		
                log.debug("Sale de consultarEsnImei() con: ST:CONTINGENCIA_SAP y result: ERROR");
                return datosSap;        		
        	}

    		
			
    				
        }catch (ECACException ge) {
            log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("/jspSertec/servicioClientes/validarGarantia/vg_selHistoricoSap.jsp");
            setTipo(false);
            setType("AJAX");*/
            log.debug("Sale de consultarEsnImei() con: ECACException y result: ERROR");
            return datosSap;
        }catch (Exception e){
        	log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            log.debug("Sale de consultarEsnImei() con: Exception y result: ERROR");
            return datosSap; 
        }
             
        
        log.debug("Saliendo de consultarEsnImei() con: SUCCESS");
        return datosSap;
    }
	
	
	public String consultarEsnImeiBES(OficinaDeVenta ofna, Usuario usuario, String txtEsnImei) {
        log.debug("Entra a consultarEsnImei()");
        boolean reemplazaMat = false;
        String validacion = "success";
        try {   	        	        	                
            	banderaFoliosSinCerrar = false;            	

    		if(!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)){
        		log.debug("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: txtEsnImei]");
        		if ("1".equals(Settings.ACTIVA_FECHAACTIVACION)) {
        		try {
        			//Fecha historico de llamadas
        			ServiciosGerenciaSisCRMProxy serviciosGerenciaSisCRMProxy = new ServiciosGerenciaSisCRMProxy();
        			serviciosGerenciaSisCRMProxy.setEndpoint(Settings.WS_HISTORICO_IMEI);
        			ServiciosGerenciaSisCRM serviciosGerenciaSisCRM = serviciosGerenciaSisCRMProxy.getServiciosGerenciaSisCRM();
        			((ServiciosGerenciaSisCRMSoapBindingStub)serviciosGerenciaSisCRM).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
        			String consultaImeiHistorico_xml = serviciosGerenciaSisCRMProxy.getDatosImeiHistorico(txtEsnImei);

					DocumentBuilderFactory docBuilderFactoryHist = secureFactory();
					DocumentBuilder docBuilderHist = docBuilderFactoryHist.newDocumentBuilder();
					Document docHist = docBuilderHist.parse(new InputSource(new StringReader(consultaImeiHistorico_xml)));
        			docHist.getDocumentElement().normalize();
             	
        			NodeList listaNodosHijosHist = docHist.getElementsByTagName("ItemHistoricoImei");
             	
        			int contHist=0;
        			for(int i=0; i<listaNodosHijosHist.getLength(); i++){
        				// se extrae el nodo
        				Node historicoImei = listaNodosHijosHist.item(i);
        				Element elementoHist = (Element) historicoImei;
        				//	se valida que nodo sea del tipo element_node
        				if(historicoImei.getNodeType() == Node.ELEMENT_NODE){
        					// se convierte el nodo a elemento para extraer los valores
        					String status = getTagValue("status",elementoHist);        					
        					if(contHist==1){        						
        						consultaFechaHist = getTagValue("fechaMovto",elementoHist);        						
        						contHist = 2;
        					}
        					if(status.contains("Inicial")){
        						contHist++;
        					}
        				}
        			}//Termina Fecha historico de llamadas
        		
        		} catch (Exception e) {        			        			
                    	e.printStackTrace();
        		}        			
        		}
        		
        		//Servicio que consultar� si el IMEI cuenta con el beneficio de Telcel UP
        		String folioAsurion = null;
        		Boolean respuesta= false; //Variable de prueba         		
        		
        		String estatusConsulta = "";
        		String proveedor_value = "";
        		String esnimei_value = "";
        		String marca_value = "";
        		String modelo_value = "";    			
    			
    			 datosSap = (DatosSapVO) datosSapService.consultarSapEcac(txtEsnImei, ofna).get(0);
    			 log.debug("Validacion Datos SAP:: DATO NO IMPRIMIBLE POR VERACODE [variables omitidas: datosSap, cveMarca, cveModelo, descModelo, descMarca, descProveedor]"); 
    			
    			if (datosSap.getHistoricoSap().equals("Si")) {
        			datosSap.setProcesamientoGarantia("Si");
        		} else {	
                 	if (estatusConsulta.equals("-1")) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");                 		
                 	} else if (!(proveedor_value.toUpperCase()).matches(Settings.PROVEEDORES_GARANTIA_SIANTEL)) {
                 		datosSap.setProcesamientoGarantia("No");
                 		datosSap.setComentarioSap(datosSap.getComentarioSap()+" \n\n" +
                 				"El IMEI no fue encontrado en ninguna de las bases de datos de Telcel, " +
                 				"la garantia no puede ser procesada. ");
                 	} else {
                 		datosSap.setProcesamientoGarantia("Si");
                 		datosSap.setEsnImei(esnimei_value);
                 		datosSap.setDescMarca(marca_value);
                 		datosSap.setDescModelo(modelo_value);
                 		datosSap.setDescProveedor(proveedor_value);
                 	}
        		}        		        		        		
        		                                        
                if(consultaFechaHist!=null){
                	SimpleDateFormat formatoDelTexto = new SimpleDateFormat("dd-MMM-yy",Locale.ENGLISH);
            		String strFecha = consultaFechaHist;
            		Date fecha = null;
            		try {
            			fecha = formatoDelTexto.parse(strFecha);
            		} catch (ParseException ex) {
            			ex.printStackTrace();
            		}
                    datosSap.setFechaActivacionImei(fecha);
                }
                
                
                if(!banderaFoliosSinCerrar){
                	String folioAux = consultaHistoricoSertec.consultarIMEINuevo(txtEsnImei);
                    if(folioAux!=null){
                    	String mensajePMT = consultaHistoricoSertec.consultaHistoricoPMT(folioAux);
                    	if(mensajePMT.equals("ASURION")){
                    		validacion = "estatusA";                		                	
    					} else if (mensajePMT.equals("TELCEL")) {
    						if ("Si".equals(datosSap.getProcesamientoGarantia())
    								&& "Si".equals(consultaImeiPMT)) {
    							validacion = "estatusA";
    						} else if ("Si".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "No".equals(consultaImeiPMT)) {
    							validacion = "success";
    						} else if ("No".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "Si".equals(consultaImeiPMT)) {
    							validacion = "estatusA";
    						} else if ("No".equals(datosSap
    								.getProcesamientoGarantia())
    								&& "No".equals(consultaImeiPMT)) {
    							validacion = "success";
    						} else {
    							validacion = "success";
    						}
    					}
                    }
                }
                          	
               	
    		} else {
        		log.debug("Contingencia SAP activa:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: CONTINGENCIA_SAP_MENSAJE]");        		
                log.debug("Sale de consultarEsnImei() con: ST:CONTINGENCIA_SAP y result: ERROR");
                return "consultarEsnImei() - Contingencia SAP " + Settings.CONTINGENCIA_SAP_MENSAJE;        		
        	}

    		
			
    				
        }catch (ECACException ge) {
            log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("/jspSertec/servicioClientes/validarGarantia/vg_selHistoricoSap.jsp");
            setTipo(false);
            setType("AJAX");*/
            log.debug("Sale de consultarEsnImei() con: ECACException y result: ERROR");
            return "consultarEsnImei() - Error al utilizar el Servicio! - "+ge;
        }catch (Exception e){
        	log.error("consultarEsnImei:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: exception]");
            log.debug("Sale de consultarEsnImei() con: Exception y result: ERROR");
            return "consultarEsnImei() - Error al utilizar el Servicio! - "+e;  
        }
             
        
        log.debug("Saliendo de consultarEsnImei() con: SUCCESS");
        return validacion;
    }

	/**
	 * Metodo que retorna el nombre de los tags en los xml
	 * @param tag
	 * @param elemento
	 * @return vacio la palabra por default si no hay informacion
	 */
    public static String getTagValue(String tag, Element elemento) {
		NodeList lista = elemento.getElementsByTagName(tag).item(0).getChildNodes();
	    Node valor = (Node) lista.item(0);
	    if(valor!=null){
	    	return valor.getNodeValue();
	    }
	    else{
	    	return "vacio";
	    }
	}  
	public DatosSapVO getDatosSap() {
		return datosSap;
	}

	public void setDatosSap(DatosSapVO datosSap) {
		this.datosSap = datosSap;
	}

	public boolean isBanderaFoliosSinCerrar() {
		return banderaFoliosSinCerrar;
	}

	public void setBanderaFoliosSinCerrar(boolean banderaFoliosSinCerrar) {
		this.banderaFoliosSinCerrar = banderaFoliosSinCerrar;
	}

	public boolean isBanderaEquipoRobado() {
		return banderaEquipoRobado;
	}

	public void setBanderaEquipoRobado(boolean banderaEquipoRobado) {
		this.banderaEquipoRobado = banderaEquipoRobado;
	}
	
}
