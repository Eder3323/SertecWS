package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.BusquedaFolioDAO;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;

public class ConsultaFolioService extends CommandService {

    private static Logger logger = LogManager.getLogger(ConsultaFolioService.class);
    
    private BusquedaFolioDAO busquedaFolioDAO = new BusquedaFolioDAO();
    
    /**
     * Clase que implementa la busqueda de un folio en la BD de sertec de acuerdo al objeto Folio
     *
     * @param folio folioVO
     * @return List lista con los folios consultados 
     * @throws ECACException Excepción de Ecac
     */
    public List consultarFoliosBD(FolioVO folio) throws ECACException {
        logger.debug("Entra a consultarFoliosBD");

        List listFolios;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            listFolios = busquedaFolioDAO.consultarTodos(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (listFolios.isEmpty() ? ":( No se encontro nada..." :
                                  (((FolioVO) listFolios.get(0)).getFolio() + ", el tamaño es: " +
            listFolios.size())));

        return listFolios;
    }
    
    public List consultarFolioUnico(FolioVO folio) throws ECACException {
        logger.debug("Entra a consultarFolioUnico");

        List listFolios;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            listFolios = busquedaFolioDAO.consultarFolioUnico(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (listFolios.isEmpty() ? ":( No se encontro nada..." :
                                  (((FolioVO) listFolios.get(0)).getFolio() + ", el tamaño es: " +
            listFolios.size())));

        return listFolios;
    }
    public List consultarFoliosBES(FolioVO folio) throws ECACException {
        logger.debug("Entra a consultarFoliosBES");

        List listFolios;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            listFolios = busquedaFolioDAO.consultarFolioBES(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (listFolios.isEmpty() ? ":( No se encontro nada..." :
                                  (((FolioVO) listFolios.get(0)).getFolio() + ", el tamaño es: " +
            listFolios.size())));

        return listFolios;
    }
    public String consultarFoliosInvalido(String folio) throws ECACException {
        logger.debug("Entra a consultarFoliosInvalido");

        String apto = null;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            apto = busquedaFolioDAO.consultarFolioInvalido(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        

        return apto;
    }
    
    public FolioVO consultarPaperless(FolioVO folio) throws ECACException {
        logger.debug("Entra a consultarFoliosInvalido");
        FolioVO newFolio = new FolioVO();
        String apto = null;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	newFolio = busquedaFolioDAO.consultaPaperless(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        

        return newFolio;
    }
    
}
