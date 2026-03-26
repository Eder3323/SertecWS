package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


public class RespBesDAO extends CommandDAO {
	
	private static Logger logger = LogManager.getLogger(RespBesDAO.class);
	
	
	public void insertarLog(Connection con, String folio, String request,  String response) throws SQLException {
    	logger.debug("Info: " + folio);
    	
    	String claveCadena = null; 
    	String query = "INSERT INTO RESPBES (FOLIO,REQUEST,RESPONSE) VALUES (?, ?, ?)";
    	PreparedStatement ps = con.prepareStatement(query.toString());    	
    	ps.setString(1, folio);
    	ps.setString(2, request);
    	ps.setString(3, response);	
    	int intResp = ps.executeUpdate();
        logger.debug("INSERTAR LOG BES() - Resultado Query: " + intResp);  
                
    }

}
