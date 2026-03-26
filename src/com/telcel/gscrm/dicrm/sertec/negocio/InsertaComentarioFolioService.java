package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.ComentarioFolioDAO;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;

public class InsertaComentarioFolioService extends CommandService {
	
	//Declaración de variables
    private static Logger logger = LogManager.getLogger(ConsultaDetalleService.class);
	
	public boolean insertaComentarioFolio(int id, String cveUsuario, String telefono, String comentario, String region) throws ECACException, SQLException {	
		logger.debug("Entra a insertaComentarioFolioService");
		Connection connection = null;
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ComentarioFolioDAO comentarioFolio = new ComentarioFolioDAO();
			return comentarioFolio.postComentarioFolio(connection, id, cveUsuario, telefono, comentario, region);
		} finally {
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
}
