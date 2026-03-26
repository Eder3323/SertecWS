package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


public class ConsultasSertecDAO extends CommandDAO {
	
	private static Logger logger = LogManager.getLogger(ConsultasSertecDAO.class);

    public String consultaListaValoresPorLlave(Connection conSertec, String llave) throws SQLException {
    	String valor = "";
    	
        String query = "SELECT VALOR FROM LISTAVALORES WHERE LLAVE = ?";
        PreparedStatement ps = conSertec.prepareStatement(query);
        agregarPs(1, ps, llave, String.class);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
        	valor = rs.getString("VALOR");
        }
        rs.close();
        ps.close();
            
        return valor;
    }
    
    public String getFzaVenta(Connection conn, String key) throws SQLException {    	
    	StringBuffer sqlSelect = new StringBuffer();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String par = "";

        try {
            sqlSelect.append("SELECT FZAVENTAS FROM CAT_RELACIONCVEFZA ");
            sqlSelect.append("WHERE CVEOFICINADEVENTAS = ? ");
            
            ps = conn.prepareStatement(sqlSelect.toString());
	        ps.setString(1, key);
	        rs = ps.executeQuery();	  
	        
	        while (rs.next()) {
	            par = rs.getString(1);
	        }
		} catch (SQLException sqle) {
			logger.info("getFzaVenta() QUERY: " + sqlSelect.toString() + " LLAVE= " + key);
			logger.error("Error al consultar: " + sqle.getMessage());
		} finally {
			ps.close();
        	rs.close();
        }
        logger.debug("Concluye Query Fza Ventas");
        return par;
    }
	
}
