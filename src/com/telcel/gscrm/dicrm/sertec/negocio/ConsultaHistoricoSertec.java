package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.HistoricosDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;

public class ConsultaHistoricoSertec extends CommandService{

	/** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(ConsultaHistoricoSertec.class);
	
    private HistoricosDAO historicosDAO = new HistoricosDAO();
    
    /**
     *  Método consulta los folios
     * @param esnImei
     * @return
     * @throws ECACException
     */
    public List<FolioVO> consultarBDHistFolios(String esnImei) throws ECACException {
        logger.debug("consultarBDHist() - Entra a consultarBDHist");

        List<FolioVO> listdatosSertecEIVO = new LinkedList<FolioVO>();
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {        	
            listdatosSertecEIVO = historicosDAO.consultarBDHistFolios(consertec, esnImei);
        } 
        catch (SQLException ge) {
            
            throw new ECACException(ge, ECACException.DB_ERROR_CODE,
                    "[ST:CHSS_CBDH-01] - " + "Error al consultar el Historico del Esn/Imei: " + 
                        esnImei);
            
        } 
        finally {
        	try {
				if (consertec != null) consertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
        }

        return listdatosSertecEIVO;
    }
    public String consultarIMEINuevo(String esnImei) throws ECACException {
        logger.debug("consultarBDHist() - Entra a consultarBDHist");

        String imeiNuevo = null;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	imeiNuevo = historicosDAO.consultarIMEINuevo(consertec, esnImei);
        } 
        catch (SQLException ge) {
            
            throw new ECACException(ge, ECACException.DB_ERROR_CODE,
                    "[ST:CHSS_CBDH-01] - " + "Error al consultar el Historico del Esn/Imei: " + 
                        esnImei);
            
        } 
        finally {
        	try {
				if (consertec != null) consertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
        	
        }

        return imeiNuevo;
    }
    public String consultaHistoricoPMT(String folio) throws ECACException {
        logger.debug("consultarBDHist() - Entra a consultarBDHist");

        String mensaje = null;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	mensaje = historicosDAO.consultarHistoricoPMT(consertec, folio);
        } 
        catch (SQLException ge) {
            
            throw new ECACException(ge, ECACException.DB_ERROR_CODE,
                    "[ST:CHSS_CBDH-01] - " + "Error al consultar el Historico PMT: " + 
                    		folio);
            
        } 
        finally {
        	try {
				if (consertec != null) consertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
        	
        }

        return mensaje;
    }
	
}
