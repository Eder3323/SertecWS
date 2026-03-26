package com.telcel.gscrm.dicrm.sertec.negocio;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.TelcelUpPrepagoDAO;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImei;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiProxy;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiSoapBindingStub;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;

import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
/**
 * @author Francisco Chávez Echeverría VEAXXDS
 * @version .
 *
 * @since 07/10/2019
 */
public class TelcelUpPrepagoService extends CommandService {

    //Declaración de Variables
    private static Logger logger = LogManager.getLogger(TelcelUpPrepagoService.class);
    private TelcelUpPrepagoDAO telcelUpPrepagoDAO = new TelcelUpPrepagoDAO();
  	
  	/**
	 * @author Joaquín Meraz Alcántar VEAXXDP
	 * @version 1.0
	 * @throws SQLException 
	 *
	 * @since 27/12/2019
	 */
  	
    //Este método efectua todas las validaciones pertinentes previo a autorizar TUP en posventa
  	public String validacionesTUP(TelcelUpPrepagoVO tup) throws SQLException {
  		String resp="";
		logger.debug("VALIDANDO: Periodo 30 dias.");
		//DEBE CORREGIRSE, solo se puso porque en desarrollo no hay permisos para leer la fechadeActivacion
		String enTiempo=expiracionCandidatoTUP(tup.getFechaActivacionString());		
		
		if (enTiempo=="EN TIEMPO"){
			logger.debug("CORRECTO: Equipo dentro del periodo de 30 dias.");
			logger.debug("VALIDANDO: Sin folios previos al dia de hoy en SERTEC.");
			//Está en el periodo válido, procedemos a validar folios de los últimos 30 dias.
			int foliosMes= foliosMesTU(tup.getEsnImei(), tup.getFechaActivacionString());
			if(foliosMes==0){
				logger.debug("CORRECTO: Equipo sin Folios Sertec Previos a Hoy.");
				logger.debug("VALIDANDO: Existencia de FolioSertec con el IMEI asociado a la LINEA fechado HOY.");
				//No cuenta con foliosSERTEC desde su activación y hasta ayer, proceder a validar un folioSertec de hoy
				String folio = foliosHoy(tup.getEsnImei());
				if (folio!=null && !folio.equals("")){
					logger.debug("CORRECTO: Existe un folio emitido hoy asociado al IMEI. "+folio);
					tup.setFolioSertec(folio);
					logger.debug("VALIDANDO: VistoBueno del FolioSertecHoy para aplicación de TelcelUp.");
					//Verificamos que SERTEC dio seguimiento a folioRevisión para TelcelUp
					String aprobacionTUP = checkAprobatorio(tup.getFolioSertec());
					if (aprobacionTUP.startsWith("1")){
						//Cumplió satisfactoriamente con todas las validaciones. 
						 	//Integridad de Datos Cliente y Equipo.
							//Validaciones
						logger.debug("CORRECTO: Usuario aprobado para TelcelUp Prepago.");
						resp = "8";	
					}
					else if (aprobacionTUP.startsWith("0")){
						logger.debug("ERROR: El folio no tuvo seguimiento como TelcelUp Prepago");						
						//7 " MensajeService: El folio aún no ha recibido seguimiento TelcelUp Prepago"};
						resp = "7";	
					} 
					else{
						logger.debug("ERROR: Usuario rechazado para TelcelUp Prepago.");
						//6 " MensajeService: SERTEC no aprobó TelcelUP para el equipo"
						resp = "6"+aprobacionTUP.substring(1);
						}
				}
				else{
					//El equipo no cuenta con un Folio SERTEC de hoy.
					logger.debug("ERROR: No existe un folio emitido hoy asociado al IMEI.");
					//5 " MensajeService: El equipo necesita un folio SERTEC del día de hoy"
					resp = "5";
				}	
			}
			else{
				//No cumple con el criterio de 0 incidentes de Servicio Técnico en el último mes.
				//resp=rechazadoTUPrepago(errorTUP[0],errorTUP[1],errorTUP[4]+foliosMes);
				logger.debug("ERROR: Equipo con Folios SERTEC previos a hoy.");
				//4 " MensajeService: El equipo ya recibió Servicio Técnico en el último mes"
				resp = "4"+Integer.toString(foliosMes);
			}
		}
		else {
			//No cumple con los 30 dias de límite para ActivacionPosventa
			//resp=rechazadoTUPrepago(errorTUP[0],errorTUP[1],errorTUP[3]+expiracion);
			logger.debug("ERROR: Equipo fuera del periodo de 30 dias.");
			//3 "MensajeService: Fuera del periodo de 30 dias."
			resp = "3"+enTiempo;
		}
		
	
		return resp;
	}

  	//Valida periodo de maximo 30 dias posteriores a la activación
  	public String expiracionCandidatoTUP(String fechaActivacionIMEI){
  		String expiracion="";
  		String ahora="";
  		logger.debug("Entrando a expiracionCandidatoTUP (Service) con FechaActivacionIMEI: "+fechaActivacionIMEI);
  		
  		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
  		Calendar fechalimite = Calendar.getInstance();
  		Calendar hoy = Calendar.getInstance();
  		try{
  		   //Parseo de string a Calendar para poder operar
  		   fechalimite.setTime(sdf.parse(fechaActivacionIMEI));
  		}catch(ParseException e){
  			e.printStackTrace();
  		 }
  			//Añadimos 31 dias a partir de la fecha de activación. significa al 31 expira, el 30 aun en periodo
  			//Sería la fecha límite de contratación 
  		fechalimite.add(Calendar.DAY_OF_MONTH, 31);  
  	
  		expiracion = sdf.format(fechalimite.getTime());
  		ahora= sdf.format(hoy.getTime());
  		logger.debug("Fecha de activación: "+fechaActivacionIMEI);
  		logger.debug("Fecha de expiración: "+expiracion);
  		logger.debug("Fecha de hoy: "+ahora);

  		int filtroMes= fechalimite.compareTo(hoy);
  		
		if (filtroMes==0 || filtroMes==1){
			return "EN TIEMPO";
			}
		else {
			return expiracion;
		}	
  	}
  	
  	//Valida que el equipo no cuente con folios previos a hoy
  	public int foliosMesTU(String imei, String fechaActivacion) throws SQLException {
		logger.debug("Entrando a foliosMesTU (Service) con IMEI: "+imei);
			//fechaActivacion="02/01/2020";
			Connection connection = null;
			int conteo = 0;
			try {
				connection = getConexion();
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				conteo=telcelUpPrepagoDAO.foliosMesTU(connection, imei, fechaActivacion);
				logger.debug("Saliendo de foliosMesTU (Service)");
			} finally {
					if (connection != null)
						connection.close();	
			}	
		return conteo;
  	}
  	
  	//Valida y devuelve el folio asociado que debe existir hoy
  	public String foliosHoy(String imei) throws SQLException {
			logger.debug("Entrando a foliosHoy (Service) con IMEI: "+imei);
				Connection connection = null;
				String folio = null;
				try {
					connection = getConexion();
				} catch (Exception e) {
					e.printStackTrace();
				}
				try {
					folio=telcelUpPrepagoDAO.foliosHoy(connection, imei);
					logger.debug("Saliendo de foliosHoy (Service)");
				} finally {
						if (connection != null)
							connection.close();	
				}	
			return folio;
	}
  	
  	//Valida que SERTEC dio seguimiento como TUP y la Aprobación o Rechazo que da
	public String checkAprobatorio(String folioSertec) throws SQLException {
		// TODO Apéndice de método generado automáticamente
					logger.debug("Entrando a checkAprobatorio (Service) con folioSertec: "+folioSertec);
						Connection connection = null;
						String estatus = null;
						try {
							connection = getConexion();
						} catch (Exception e) {
							e.printStackTrace();
						}
						try {
							estatus=telcelUpPrepagoDAO.checkFolio(connection, folioSertec);
							logger.debug("Saliendo de checkAprobatorio (Service) con Estatus de ServicioTecnico: "+estatus);
						} finally {
								if (connection != null)
									connection.close();	
						}	
					return estatus;

	}
	
	//Este método devuelve todos los datos de un registro de TELCEL UP, activo o inactivo
  	public TelcelUpPrepagoVO tuConsultaLinea(String linea) throws SQLException {
		// TODO Apéndice de método generado automáticamente
			logger.debug("Entrando a tuConsultaLinea (Service) con linea: "+linea);
				Connection connection = null;
				TelcelUpPrepagoVO tup = null;
				try {
					connection = getConexion();
				} catch (Exception e) {
					e.printStackTrace();
				}
				try {
					tup=telcelUpPrepagoDAO.tuConsultaLinea(connection, linea);
					logger.debug("Saliendo de tuConsultaLinea (Service) con linea: "+linea+" y IMEI: "+tup.getEsnImei());
				} finally {
						if (connection != null)
							connection.close();	
				}	
			return tup;
	}

  	//Este método permite la inserción de un nuevo cliente TUP
	public String tuInsertaLinea(TelcelUpPrepagoVO equipo) throws SQLException {
		// TODO Apéndice de método generado automáticamente
					logger.debug("Entrando a tuInsertaLinea (Service) con TUprepago completo: ");
						Connection connection = null;
						
						String tup = null;
						try {
							connection = getConexion();
							//Desabilitmos autocommit por si se genera algun error en las 2 inserciones independientes
							connection.setAutoCommit(false);
						} catch (Exception e) {
							e.printStackTrace();
						}
						try {
							tup=telcelUpPrepagoDAO.tuInsertaLinea(connection, equipo);
							if (tup.contains("CORRECTO")){
								connection.commit();
								logger.debug("Saliendo de tuInsertaLinea (Service) : "+tup);
							}
							else {connection.rollback();}	
						} finally {
								if (connection != null)
									connection.close();
									
						}	
					return tup;

	}

	
	//Este método permite la inserción de un nuevo cliente TUP
		public String tuBajaLinea(TelcelUpPrepagoVO equipo) throws SQLException {
			// TODO Apéndice de método generado automáticamente
						logger.debug("Entrando a tuBajaLinea (Service) con TUprepago completo: ");
							Connection connection = null;
							String ejecucion = "BAJA FALLIDA";
							int update=0;
							try {
								connection = getConexion();
								//Desabilitmos autocommit por si se genera algun error en las 2 inserciones independientes
								connection.setAutoCommit(false);
							} catch (Exception e) {
								e.printStackTrace();
							}
							try {
								update=telcelUpPrepagoDAO.tuBajaLinea(connection, equipo);
								if (update==1){
									connection.commit();
									logger.debug("Saliendo de tuBajaLinea (Service) con baja exitosa.");
									ejecucion="BAJA EXITOSA";
								}
								else {connection.rollback();}	
							} finally {
									if (connection != null)
										connection.close();			
							}	
						return ejecucion;
		}
		
		
		public String tuCambioImei(TelcelUpPrepagoVO equipoV, String imeiNuevo, TelcelUpPrepagoVO equipoN) throws SQLException {
			// TODO Apéndice de método generado automáticamente
						logger.debug("Entrando a tuCambioImei (Service) con TUprepago completo: ");
							Connection connection = null;		
							String resp = "";
							try {
								connection = getConexion();
								//Desabilitmos autocommit por si se genera algun error en las 2 inserciones independientes
								connection.setAutoCommit(false);
							} catch (Exception e) {
								e.printStackTrace();
							}
							try {
								resp = telcelUpPrepagoDAO.tuCambioIMEI(connection, equipoV, imeiNuevo, equipoN);
								connection.commit();
									
							} finally {
									if (connection != null)
										connection.close();			
							}	
							return resp;
		}
		public String tuCambioLinea(Integer idCliente, String telefono) throws SQLException {
			// TODO Apéndice de método generado automáticamente
						logger.debug("Entrando a tuCambioLinea (Service) con TUprepago completo: ");
							Connection connection = null;		
							String resp = "";
							try {
								connection = getConexion();
								//Desabilitmos autocommit por si se genera algun error en las 2 inserciones independientes
								connection.setAutoCommit(false);
							} catch (Exception e) {
								e.printStackTrace();
							}
							try {
								resp = telcelUpPrepagoDAO.tuCambioLinea(connection, idCliente, telefono);
								connection.commit();
									
							} finally {
									if (connection != null)
										connection.close();			
							}	
							return resp;
		}
		
		public TelcelUpPrepagoVO tuConsultaIdCliente(String idCliente) throws SQLException {
			// TODO Apéndice de método generado automáticamente
				logger.debug("Entrando a tuConsultaIdCliente (Service) con linea: "+idCliente);
					Connection connection = null;
					TelcelUpPrepagoVO tup = null;
					try {
						connection = getConexion();
					} catch (Exception e) {
						e.printStackTrace();
					}
					try {
						tup=telcelUpPrepagoDAO.tuConsultaCliente(connection, idCliente);
						logger.debug("Saliendo de tuConsultaIdCliente (Service) con linea: "+idCliente+" y IMEI: "+tup.getEsnImei());
					} finally {
							if (connection != null)
								connection.close();	
					}	
				return tup;
		}

    
}
		
