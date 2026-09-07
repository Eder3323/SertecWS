package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.DiagnosticoDAO;
import com.sertec.gscrm.dicrm.sertec.dao.FlujosDAO;
import com.sertec.gscrm.dicrm.sertec.dao.FoliosDAO;
import com.sertec.gscrm.dicrm.sertec.dao.HistoricoEstatusDAO;
import com.sertec.gscrm.dicrm.sertec.dao.RespBesDAO;
import com.sertec.gscrm.dicrm.sertec.dao.RespMobileDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;
import com.telcel.gscrm.dicrm.sertec.vo.FlujosVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.HistoricoEstatusVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;
import com.telcel.gscrm.dicrm.sertec.util.LogUtils;

public class ActualizaDiagnosticoService extends CommandService {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(ActualizaDiagnosticoService.class);
    
    private FoliosDAO foliosDAO = new FoliosDAO();
    private FlujosDAO flujosDAO = new FlujosDAO();
    private HistoricoEstatusDAO historicoEstatusDAO = new HistoricoEstatusDAO();
    private DiagnosticoDAO diagnosticoDAO = new DiagnosticoDAO();
    private RespBesDAO respBesDAO = new RespBesDAO();
    private RespMobileDAO respMobileDAO = new RespMobileDAO();
    
	/**
     * Ejecuta el metodo actualizaDiagnostico de la clase diagnosticoDAOImpl
     * @param diagnosticovo DiagnosticoVO
     * @param foliovo FolioVO
     * @param historicoEstatusVO Objeto de Historico de Estatus
     * @throws ECACException La excepcion lanzada
	 * @throws ESAPJCoException 
     */
    public void diagnostico(DiagnosticoVO diagnosticovo, FolioVO foliovo, 
        HistoricoEstatusVO historicoEstatusVO, Usuario user, OficinaDeVenta oficina)
        throws ECACException {
        logger.debug("Entro al service de Diagnostico()");

        Connection conSertec = null;
        try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
		List diagnostico = adicionarEstatus();            

        //El nuevo diagnostico
        String idDiagnostico = foliovo.getIdEstatus().toString();
        int index = diagnostico.indexOf(idDiagnostico);
        logger.debug("diagnostico() - El diagnostico es: " + idDiagnostico);
        
        try {
            conSertec.setAutoCommit(false);
            
            Integer estatusActualFolio = //1002;
                foliosDAO.consultarEstatusFolio(conSertec, foliovo.getFolio());
            logger.debug("diagnostico() - estatusActualFolio: " + estatusActualFolio);
            FlujosVO flujo = (FlujosVO) flujosDAO.consultarRegistro(conSertec,
                estatusActualFolio.toString());
            logger.debug("diagnostico() - flujo: " + flujo);
            boolean bandera = false;
            if (flujo.getEstatusSig() != null) {
                StringTokenizer st = new StringTokenizer(flujo.getEstatusSig(), ",");
                while (st.hasMoreTokens()) {
                    if (st.nextToken().trim().equals(foliovo.getIdEstatus().toString().trim())) {
                        bandera = true;
                    }
                }
            }
            if (bandera) {
            	// Cualquiera que sea el caso, siempre inserta un registro en el historico de estatus
            	historicoEstatusDAO.insertar(conSertec, historicoEstatusVO);
            	seleccionarCaso(diagnosticovo, foliovo, conSertec, idDiagnostico, index, user, oficina);
            }
            else {
                throw new ECACException("[ST:ADS_D-01] - El estatus al que se quiere avanzar el " +
                        "folio ya no es valido para el estatus con el que se cuenta.",
                        ECACException.SECURITY_VIOLATION_ERROR_CODE);
            }
            conSertec.commit();
            conSertec.setAutoCommit(true);
            
            if(foliovo.getIdEstatus() == Integer.parseInt(Settings.ENTREGA_A_ASESOR_CON_CAMBIO_DE_EQUIPO))
            	diagnosticovo = (DiagnosticoVO) diagnosticoDAO.consultarRegistro(conSertec, foliovo.getFolio());
            
            if(foliovo.getIdEstatus() == Integer.parseInt(Settings.ENTREGADO_ASESOR)){
            	if(foliosDAO.haEstadoEnEstatus(conSertec, foliovo, Integer.parseInt(Settings.ASIGNACION_SERIE))){
            		diagnosticovo = (DiagnosticoVO) diagnosticoDAO.consultarRegistro(conSertec, foliovo.getFolio());
            		foliovo.setAsignacionSerie(true);
            	}
            }
        } 
        catch (SQLException sqlException) {
            try {
            	conSertec.rollback();
            } 
            catch (SQLException exception) {
            	sqlException.setNextException(sqlException);
                throw new ECACException(sqlException, ECACException.DB_ERROR_CODE,
                    "[ST:ADS_D-02] - " + ERROR_ROLLBACK);
            }
            sqlException.printStackTrace();
            throw new ECACException(sqlException, ECACException.DB_ERROR_CODE,
                "[ST:ADS_D-03] - " + ERROR_ACTUALIZAR);
        }
        finally {
            try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }                     
        
	}
    
    
    
    /**
    * @return
    */
    @SuppressWarnings("unchecked")
    private List adicionarEstatus() {
        //  Lista de IDESTATUS
        List diagnostico = new ArrayList();
        diagnostico.add("1001"); //0 Capturada sin Imprimir
        diagnostico.add("1002"); //1 Pendiente a Revisi�n
        diagnostico.add("1003"); //2 Reparado
        diagnostico.add("1004"); //3 Entregado a Asesor
        diagnostico.add("1005"); //4 Entregado
        diagnostico.add("1006"); //5 Revisado (FFC)
        diagnostico.add("1007"); //6 Notificar reparacion por cortesia
        diagnostico.add("1008"); //7 Acepta Reparaci�n por cortesia
        diagnostico.add("1009"); //8 Sin reparaci�n
        diagnostico.add("1010"); //9 Reparado por cortesia
        diagnostico.add("1011"); //10 Rechaza Reparaci�n por cortes�a
        diagnostico.add("1012"); //11 Cotizacion por Telcel
        diagnostico.add("1013"); //12 Rechaza Cotizaci�n por Cac
        diagnostico.add("1014"); //13 Acepta Cotizaci�n por Cac
        diagnostico.add("1015"); //14 Emisi�n de formato de pago
        diagnostico.add("1016"); //15 Reparado con Costo en CAC
        diagnostico.add("1017"); //16 Cotizaci�n por CSA
        diagnostico.add("1018"); //17 Acepta cotizar con CSA
        diagnostico.add("1019"); //18 Pendiente Env�o a cotizar CSA
        diagnostico.add("1020"); //19 Env�o a cotizar CSA
        diagnostico.add("1021"); //20 Notificaci�n del CSA
        diagnostico.add("1022"); //21 Acepta reparaci�n con costo CSA
        diagnostico.add("1023"); //22 Reparaci�n Autorizada con Costo en CSA
        diagnostico.add("1024"); //23 Reparado con Costo CSA (cambio f�sico)
        diagnostico.add("1025"); //24 Reparado con Costo CSA
        diagnostico.add("1026"); //25 Cambio Fisico por Incumplimiento
        diagnostico.add("1027"); //26 Rechaza reparaci�n con Costo
        diagnostico.add("1028"); //27 Reparaci�n Rechazada con Costo en CSA
        diagnostico.add("1029"); //28 Rechaza cotizaci�n con CSA
        diagnostico.add("1030"); //29 Pendiente Factura
        diagnostico.add("1031"); //30 Pendiente Env�o a CSA
        diagnostico.add("1032"); //31 Envio a CSA
        diagnostico.add("1033"); //32 Recepci�n de Equipo
        diagnostico.add("1034"); //33 Reparado CSA (cambio f�sico)
        diagnostico.add("1035"); //34 Reparado CSA
        diagnostico.add("1036"); //35 Cambio Fisico por Incumplimiento
        diagnostico.add("1037"); //36 Entrega a Almac�n
        diagnostico.add("1038"); //37 Entrega a Asesor con cambio de equipo
        diagnostico.add("1039"); //38 Emisi�n de formato de pago 
        diagnostico.add("1040"); //39 Emisi�n de formato de pago 
        diagnostico.add("1099"); //40 Cancelada
        diagnostico.add("1041"); //41 Entrega de Factura
        diagnostico.add("1042"); //42 No autorizado, Recibido en CAC
        diagnostico.add("1043"); //43 Cambio Fisico por Incumplimiento
        diagnostico.add("1044"); //44 Solicitar Informacion
        diagnostico.add("1045"); //45 Entrega de Informacion
        diagnostico.add("1046"); //46 Cliente Rechaza Reparaci�n
        diagnostico.add("1047"); //47 Notificar a Usuario
        diagnostico.add("1048"); //48 Cliente Acepta Condiciones
        diagnostico.add("1049"); //49 Monitoreo
        diagnostico.add("1050"); //50 Revisado
        diagnostico.add("1051"); //51 No Reparado en CSA
        diagnostico.add("1052"); //52 Reparado CSA por Cortes�a
        diagnostico.add("1053"); //53 Resguardo
        diagnostico.add("1054"); //54 Reingreso
        diagnostico.add("1055"); //55 Reincidente
        diagnostico.add("1056"); //56 Reincidente III
        //Estados creados en Sertec para dar seguimiento a folios creados en CSA
        diagnostico.add("1057"); //57 Reingreso por CSA
        diagnostico.add("1058"); //58 Capturado sin Imprimir
        diagnostico.add("1059"); //59 Recepccion de doctos
        diagnostico.add("1060"); //60 Valoraci�n
        diagnostico.add("1061"); //61 Reposicion de Equipo  CSA
        diagnostico.add("1062"); //62 No Procede Cambio
        diagnostico.add("1063"); //63 Entregado Asesor conCambio de Equipo CSA
        diagnostico.add("1064"); //64 Cliente Notificado Sin Cambio
        diagnostico.add("2022"); //65 Reingresado en C.A.C.
        diagnostico.add("1065"); //66 Incumplimiento por Ruta
        diagnostico.add("1066"); //67 Reparaci�n con costo en CSA
        diagnostico.add("1067"); //68 Emisi�n de Factura de Reparaci�n
        diagnostico.add("1068"); //69 Asignacion de Serie
        diagnostico.add("4002"); //70 Pendiente a revision Accesorio
        diagnostico.add("4003"); //71 Reparado Accesorio
        diagnostico.add("4004"); //72 Entregado a Asesor Accesorio
        diagnostico.add("4005"); //73 Entregado Accesorio
        diagnostico.add("4006"); //74 Cambio por Garantia Accesorio
        diagnostico.add("4038"); //75 Entrega a Asesor con Cambio de Accesorio
        diagnostico.add("4099"); //76 Cancalado Accesorio
        diagnostico.add("4053"); //77 Resguardo Accesorio
        diagnostico.add("1097"); //78 EQ + 90 Dias
        diagnostico.add("1073"); //79 Buy Back
        diagnostico.add("1076"); //80 Pendiente por recibir por PMT
        diagnostico.add("1077"); //81 REcibido por PMT   
        diagnostico.add("1078"); //82 Incumplimineto por PMT
        diagnostico.add("984");//83 Pendiente Trade In
        return diagnostico;
    }
    
    /**
    * @param diagnosticovo 
    * @param foliovo
    * @param conSertec
    * @param idDiagnostico
    * @param index
    * @throws SQLException
    */
    private void seleccionarCaso(DiagnosticoVO diagnosticovo, FolioVO foliovo, 
             Connection conSertec, String idDiagnostico, int index, Usuario user, OficinaDeVenta oficina) 
    	throws SQLException, ECACException {
    	
        logger.debug("Valor de Index: " + index);
        
        switch (index) {
            case 0: // Capturada sin Imprimir
            case 1: // Pendiente a Revisi�n
            case 25: // 1026 Cambio fisico por Incumplimiento (Proceso Automatico)
            case 58: // 1058 Capturada sin Imprimir, CSA
            case 70: // 4002 Pendiente Revision Acc
                break;
                
            //Inserci�n de Diagnostico
            case 6:   //1007 Notificar reparacion por cortesia
            case 11:  //1012 Cotizacion por Telcel
            case 16:  //1017 Cotizaci�n por CSA
                diagnosticoDAO.insertar(conSertec, diagnosticovo);
                foliosDAO.actualizar(conSertec, foliovo);
                break;  
                
            //Actualizaci�n de Diagnostico
            case 9:   //1010 Reparado por cortesia 
            case 14: //1015 Emisi�n de formato de pago
            case 15:  //1016 Reparado con Costo en CAC
            case 18:  //1019 Pendiente Env�o a cotizar CSA
            case 19:  //1020 Env�o a cotizar CSA
            case 20:  //1021 Notificaci�n del CSA
            case 23: //1024 Reparado con Costo CSA (cambio f�sico)
            case 24: //1025 Reparado con Costo CSA
            case 31: //1032 Envio a CSA
            case 32: //1033 Recepci�n de Equipo
            case 33: //1034 Reparado CSA (cambio f�sico)
            case 34: //1035 Reparado  CSA
            case 37: //1038 Entrega a Asesor con cambio de equipo
            case 38: //1039 Emisi�n de Formato de Pago
            case 39: //1040 Emisi�n de Formato de Pago
            case 51: //1051 No Reparado en CSA
            case 52: //1052 Reparado CSA por Cortes�a
            case 66: //1065 Incumplimiento por Ruta
            case 68: //1066 Emisi�n de Formato de Pago
            case 69: //1068 Asignacion de Serie
            case 75: //4038 Entrega a Asesor con cambio de equipo
            case 83: //984 Pendiente Trade In

                diagnosticoDAO.actualizar(conSertec, diagnosticovo);
                foliosDAO.actualizar(conSertec, foliovo);
                break;   

            //Solo Actualizaci�n del Folio
            case 4: //1005 Entregado al Cliente
            case 7: //1008 Acepta Reparaci�n por cortesia
            case 10: //1011 Rechaza Reparaci�n por cortes�a
            case 12: //1013 Rechaza Cotizaci�n por Cac
            case 13: //1014 Acepta Cotizaci�n por Cac
            case 17: //1018 Acepta cotizar con CSA
            case 21: //1022 Acepta reparaci�n con costo CSA
            case 22: //Reparaci�n Autorizada con Costo en CSA
            case 26: //1027 Rechaza reparaci�n con Costo
            case 27: //1028 Reparaci�n Rechazada con Costo en CSA
            case 28: //1029 Rechaza cotizaci�n con CSA
            case 36: //1037 Entrega a Almac�n
            case 41: //1041 Entrega de Factura
            case 42: //1042 No Autorizado, Recibido en CAC
            case 43: //1043 Cambio Fisico por Incumplimiento
            case 44: //Solicitar Informaci�n
            case 45: //Entrega de Informaci�n
            case 46: //Cliente Rechaza Reparaci�n
            case 47: //Notificar a Cliente
            case 48: //Cliente Acepta Condiciones
            case 49: //1049 Monitoreo            	
            case 53: //1053 Resguardo
            case 59: //1059 Recepci�n de Doctos
            case 60: //1060 Valoraci�n
            case 61: //1061 Reposici�n de Equipo CSA
            case 62: //1062 No Procede Cambio 
            case 64: //1064 Cliente notificado, Sin Cambio
            case 73: //4005 Entreado Acc
            case 77: //4053 Resguardo Acc
            
                foliosDAO.actualizar(conSertec, foliovo);
                break;  

            case 2:  //1003 Reparado
            case 3:  //1004 Entregado a Asesor
            case 5:  //1006 Revisado (FFC)
            case 8:  //1009 Sin Reparaci�n
            case 29: //1030 Pendiente Factura
            case 30: //1031 Pendiente Env�o a CSA
            case 35: //Cambio Fisico por Incumplimiento
            case 40: //1099 Cancelada
            case 50: //1050 Revisado
            case 55: //1055 Reingreso
            case 56: //1056 Reincidente III 
            case 63: //1063 Entregado a Asesor con Cambio de Equipo
            case 65: //2022 Reingresado en C.A.C.
            case 67: //1066 Reparaci�n con costo en CSA
            case 71: //4003 Entregado Acc
            case 72: //4004 Entregado a Asesor Acc
            case 74: //4006 CG_Accesorio Acc
            case 76: //4099 Cancelado Acc         	
            case 78: //1097 EQ + 90 Dias
            case 79: //1073 Movimiento Buy Back
            case 80: //1076 Pendiente por Recibir por PMT
            case 81: //1077 Recibido por PMT
            case 82: //1078 Incumplimiento por PMT
            	
                String existeF = diagnosticoDAO.consultaExistente(conSertec, foliovo.getFolio());
                
                if (existeF != null) {
                    diagnosticoDAO.actualizar(conSertec, diagnosticovo);
                    foliosDAO.actualizar(conSertec, foliovo);
                }
                else {
                    diagnosticoDAO.insertar(conSertec, diagnosticovo);
                    foliosDAO.actualizar(conSertec, foliovo);
                }
                break;
            default:
                logger.error("El tipo del estatus no esta catalogado, index: " + index +
                    ",El idDiagnostico es:" + idDiagnostico);
        }
    }
    
    public boolean editaFolio(String folio, String cveUsuario, String marca, String modelo, String telefono,
			String nombre, String telContacto1, String telContacto2, String email, String iccid, String falla,
			String accesorios, String carcaza, String display, String teclado, String antena, String camarat, String botonesl, String sensorh) throws ECACException {
    	logger.debug("Entro al service editaFolio()");
    	boolean resp = false;
        Connection conSertec = null;
        try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
                
        try {       	       	
            conSertec.setAutoCommit(false);
            
            if (foliosDAO.editaFolio(conSertec, folio, cveUsuario, marca, modelo, telefono,
					nombre, telContacto1, telContacto2, email, iccid, falla,
					accesorios, carcaza, display, teclado, antena, camarat, botonesl, sensorh))
            	resp = true;

           	conSertec.commit();
           	conSertec.setAutoCommit(true);
        } catch (SQLException sqle) {
            try {
            	conSertec.rollback();
            } 
            catch (SQLException noRollBack) {
            	sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ADS_D-02] - " + ERROR_ROLLBACK);
            }
            sqle.printStackTrace();
            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                "[ST:ADS_D-03] - " + ERROR_ACTUALIZAR);
        }
        finally {
            try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    	
    	logger.debug("Sale del service editaFolio()");
    	return resp;
    }
    
    
    public boolean canceaFolioASR(String folio, Integer status) throws ECACException {
    	logger.debug("Entro al service canceaFolioASR()");
    	boolean resp = false;
        Connection conSertec = null;
        try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
                
        try {       	       	
            conSertec.setAutoCommit(false);
            
            if (foliosDAO.cancelaFolioASUR(conSertec, folio, status)){
            	resp = true;
            }
           	conSertec.commit();
           	conSertec.setAutoCommit(true);
        } catch (SQLException sqle) {
            try {
            	conSertec.rollback();
            } 
            catch (SQLException noRollBack) {
            	sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ADS_D-02] - " + ERROR_ROLLBACK);
            }
            sqle.printStackTrace();
            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                "[ST:ADS_D-03] - " + ERROR_ACTUALIZAR);
        }
        finally {
            try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    	
    	logger.debug("Sale del service canceaFolioASR()");
    	return resp;
    }
    
    public boolean histFolioASR(String folio, Integer status) throws ECACException {
    	logger.debug("Entro al service histFolioASR()");
    	boolean resp = false;
        Connection conSertec = null;
        try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
                
        try {       	       	
            conSertec.setAutoCommit(false);
            
            if (foliosDAO.saveCancelASUR(conSertec, folio, status)){
            	resp = true;
            }
           	conSertec.commit();
           	conSertec.setAutoCommit(true);
        } catch (SQLException sqle) {
            try {
            	conSertec.rollback();
            } 
            catch (SQLException noRollBack) {
            	sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ADS_D-02] - " + ERROR_ROLLBACK);
            }
            sqle.printStackTrace();
            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                "[ST:ADS_D-03] - " + ERROR_ACTUALIZAR);
        }
        finally {
            try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    	
    	logger.debug("Sale del service histFolioASR()");
    	return resp;
    }
    
    public boolean moduloResgurdoAct(String imei)
            throws ECACException {
            logger.debug("Entro al service de moduloResgurdoAct()");
            Boolean actualiza = false;
            Connection conSertec = null;
            try {
    			conSertec = getConexion();
    		} catch (Exception e1) {
    			e1.printStackTrace();
    		}    		    		                       
            
            try {
                conSertec.setAutoCommit(false);                
                actualiza = foliosDAO.actualizaFolioMR(conSertec, imei);                
                conSertec.commit();
                conSertec.setAutoCommit(true);                                
            } 
            catch (SQLException sqle) {
                try {
                	conSertec.rollback();
                } 
                catch (SQLException noRollBack) {
                    sqle.setNextException(noRollBack);
                    throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                        "[ST:ADS_D-02] - " + ERROR_ROLLBACK);
                }
                sqle.printStackTrace();
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ADS_D-03] - " + ERROR_ACTUALIZAR);
            }
            finally {
                try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
            }  
            return actualiza; 
            
    	}
    public void insertarLogBES(String folio, String request, String response) throws ECACException {
        logger.debug("Entro a insertarLogBES()");

        Connection conSertec = null;

        try {
            conSertec = getConexion();
            logger.debug("insertarLogBES() - Conexion a BD abierta");

            conSertec.setAutoCommit(false);

            respBesDAO.insertarLog(conSertec, folio, request, response);

            conSertec.commit();

        } catch (SQLException sqle) {
            try {
                if (conSertec != null) {
                    conSertec.rollback();
                }
            } catch (SQLException rollbackEx) {
                logger.error("Error al hacer rollback en insertarLogBES()", rollbackEx);
            }

            throw new ECACException(
                    sqle,
                    ECACException.DB_ERROR_CODE,
                    "[ST:ADS_EAF-01] - " + ERROR_CONSULTAR
            );

        } catch (Exception e) {
            try {
                if (conSertec != null) {
                    conSertec.rollback();
                }
            } catch (SQLException rollbackEx) {
                logger.error("Error al hacer rollback en insertarLogBES()", rollbackEx);
            }

            throw new ECACException(
                    e,
                    ECACException.DB_ERROR_CODE,
                    "[ST:ADS_EAF-99] - Error general al insertar log BES"
            );

        } finally {
            try {
                if (conSertec != null) {
                    conSertec.setAutoCommit(true);
                    conSertec.close();
                }
            } catch (SQLException e) {
                logger.debug(e);
            }
        }
    }

 public void insertarLogMobile(String folio, String request, String response) throws ECACException {
        logger.debug("Entro a insertarLogMobile()");

        Connection conSertec = null;                 
        try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		} 
        logger.debug("insertarLogMobile() - Conexion a BD abierta");	        

        try {
            respMobileDAO.insertarLog(conSertec, folio, request, response);
            conSertec.commit();
        } 
        catch (SQLException sqle) {
            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                "[ST:ADS_EAF-01] - " + ERROR_CONSULTAR);
        }
        finally {
        	try { 
				if (conSertec != null){
					conSertec.close(); 
				} 
			}catch (SQLException e) { 
				logger.debug(e); 
			}
        }
        
        
    }
}
