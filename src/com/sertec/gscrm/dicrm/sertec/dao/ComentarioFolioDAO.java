package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ComentarioFolioDAO extends CommandDAO{
	/** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(NumeroFolio.class);
    
    /**
     * M�todo: postComentarioFolio Ingresa un comentario perteneciente a algun folio.
     *
     * @param connection : Conexion a la Base de Datos
     * @param telefono : N�mero de linea
     * @param comentario : Comentario del folio
     *
     * @return Regresa si la operaci�n fue exitosa (True)
     * @throws SQLException Excepci�n de Sql
     */
    public boolean postComentarioFolio(Connection connection, int id, String cveUsuario, String telefono, String comentario, String region) {
        // Declaracion de variables
        String sqlInsert = new String(); 
        PreparedStatement ps;
        int intResp;
        boolean booRes = false;

        // Creaci�n del query
        try {
        	sqlInsert = "INSERT INTO COMENTARIOSFOLIO(IDCOMENTARIO, CVEUSURIO, TELEFONO, FECHA, FOLIO, COMENTARIO, REGION) VALUES(?, ?, ?, SYSDATE, '00000000', ?, ?)";        
            logger.debug("postComentarioFolio() - Insert de comentario: " + sqlInsert);
            ps = connection.prepareStatement(sqlInsert);
            agregarPs(1, ps, id, Integer.class);
            agregarPs(2, ps, cveUsuario, String.class);
            agregarPs(3, ps, telefono, String.class);
            agregarPs(4, ps, comentario, String.class);
            agregarPs(5, ps, region, String.class);

            logger.debug("postComentarioFolio() - valores: {}, {}, {}",
                    LogUtils.sanitizeAll(id, telefono, comentario));
            
            //Realiza el insert a la tabla de COMENTARIOSFOLIO 
            intResp = ps.executeUpdate();
            logger.debug("Termina el Metodo postComentarioFolio()");
            ps.close();

    		if (intResp == 1) {
                booRes = true;
            }

            return booRes;
        } catch(SQLException e) {
        	return booRes;
        }
        
    }
}
