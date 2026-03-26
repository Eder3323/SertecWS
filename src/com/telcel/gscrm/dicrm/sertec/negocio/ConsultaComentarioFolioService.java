package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.ConsultaComentarioFolioDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioFolio;

public class ConsultaComentarioFolioService extends CommandService{
    private static Logger logger = LogManager.getLogger(ConsultaFolioService.class);
    
    /**
     * Clase que obtienen el mayor id de los comentarios
     *
     * @return int maximo id
     * @throws ECACException Excepción de Ecac
     */
    public int consultaMaxIdComentarioFolio(){
        logger.debug("Entra a consultaMaxIdComentarioFolio");
        int id = 0;
        Connection connection = null;
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ConsultaComentarioFolioDAO consultaMaxIdComentarioFolio = new ConsultaComentarioFolioDAO();
			id = consultaMaxIdComentarioFolio.getMaxIdComentaries(connection);
        } 
        catch (SQLException e) {
            e.printStackTrace();
        } 
        finally {
            try { 
            	if (connection != null){
            		connection.close(); 
            	}
            } catch (SQLException e) { 
            	e.printStackTrace(); 
            }
        }
		return id;
    }
    
    /**
     * Clase que obtienen todos los comentarios con base a la linea
     *
     * @param String telefono
     * @return List lista con los comentarios de una linea
     * @throws ECACException Excepción de Ecac
     */
    public List consultaComentarioFolio(String telefono){
        logger.debug("Entra a consultaComentarioFolio");

        List<ComentarioFolio> listComentarios = null;
        Connection connection = null;
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}

        try {
        	ConsultaComentarioFolioDAO consultaComentarioFolio = new ConsultaComentarioFolioDAO();
        	listComentarios = consultaComentarioFolio.getComentaries(connection, telefono);
        } 
        catch (SQLException e) {
            e.printStackTrace();
        } 
        finally {
            try { 
            	if (connection != null){
            		connection.close(); 
            	}
            } catch (SQLException e) { 
            	e.printStackTrace(); 
            }
        }
        return listComentarios;
    }
}
