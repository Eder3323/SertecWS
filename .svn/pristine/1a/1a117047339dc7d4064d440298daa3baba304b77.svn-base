package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.ComentariosDAO;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;

public class InsertaComentarioService extends CommandService {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(InsertaComentarioService.class);

    private ComentariosDAO comentariosDAO = new ComentariosDAO();
    
    /**
     * Método que inserta un comentario
     *
     * @param comentarioVO vo del comentario
     *
     * @throws ECACException Excepción de Ecac
     */
    public void insertaComentario(ComentarioVO comentarioVO)
        throws ECACException {
        logger.debug("Entra a insertaComentario()");

        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            consertec.setAutoCommit(false);
            comentariosDAO.insertar(consertec, comentarioVO);
            consertec.commit();
            consertec.setAutoCommit(true);
        } 
        catch (SQLException sqle) {
            try {
            	consertec.rollback();
            } 
            catch (SQLException noRollBack) {
                sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ICS_IC-01] - " + ERROR_ROLLBACK);
            }
            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                "[ST:ICS_IC-02] - " + ERROR_ACTUALIZAR);
        }
        finally {
        	try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }

        logger.debug("Termina Exitosamente insertaComentario()");
    }
    
}
