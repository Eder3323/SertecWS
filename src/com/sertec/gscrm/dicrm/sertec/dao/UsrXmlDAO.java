package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.vo.XMLUsrVO;

/**
 * 
 * @author veaxxe7 ANA MARÍA MILLAN GARCIA 
 *
 */
public class UsrXmlDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(UsrXmlDAO.class);
    
      
	public XMLUsrVO consultaMarcaUsr(Connection con, String cveUsuario) throws SQLException {
		logger.debug("Ingresa a consultar marca del usuario consultaMarcaUsr()");
		String cveMarca = null;			
		PreparedStatement ps = null;
		ResultSet rs = null;
		XMLUsrVO userxml =  new XMLUsrVO();
			
		String consulta = "SELECT CVEMARCA, TO_CHAR(ULTIMACONSULTA,'DD/MM/YYYY HH24:MI:SS') AS ULTIMAFECHA" +
				" FROM CATXMLUSR where CVEUSUARIO = ? ";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, cveUsuario);
			
		rs = ps.executeQuery();
		while (rs.next()) {
			userxml.setCveMarca(rs.getString("CVEMARCA"));
			userxml.setFechaUltima(rs.getString("ULTIMAFECHA"));
			String descMarca = descMarca(con, rs.getString("CVEMARCA"));
			userxml.setDescMarca(descMarca);
		}				
		ps.close();
		if (rs != null) rs.close();
		
		return userxml;
	}
	
	public String descMarca(Connection con, String cveMarca) throws SQLException {
		logger.debug("Ingresa a consultar marca del usuario descMarca()");				
		PreparedStatement ps = null;
		ResultSet rs = null;
		String descMarca = null;		
			
		String consulta = "SELECT DESCRIPCION FROM CATSMARCA where cvemarca = ? ";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, cveMarca);
			
		rs = ps.executeQuery();
		while (rs.next()) {			
			descMarca = rs.getString("DESCRIPCION");
		}				
		ps.close();
		if (rs != null) rs.close();
		
		return descMarca;
	}
	
	public void updateDate(Connection connection, String cveUser) throws SQLException{
    	logger.debug("Entra a updateDate()");
    	
    	String query = " UPDATE CATXMLUSR SET ULTIMACONSULTA = SYSDATE WHERE CVEUSUARIO = ? ";
    	PreparedStatement ps = connection.prepareStatement(query.toString());    	
    		ps.setString(1, cveUser);
    	int intResp = ps.executeUpdate();    	   
        logger.debug("Actualiza la fecha de la ultima consulta del usuario: " + intResp);
    }
	
	public boolean existeUser(Connection con, String cveUsuario) throws SQLException {
		logger.debug("Ingresa a consultar marca del usuario consultaMarcaUsr()");
		boolean existe = false;			
		PreparedStatement ps = null;
		ResultSet rs = null;
		String user = null;
			
		String consulta = "SELECT CVEUSUARIO FROM CATXMLUSR where CVEUSUARIO = ?  AND ACTIVO = 1";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, cveUsuario);
			
		rs = ps.executeQuery();
		while (rs.next()) {
			user = rs.getString("CVEUSUARIO");
			
		}
		if(user != null){
			existe = true;
			logger.debug("¿Usuario Existe?" + existe);	
		}
		
		ps.close();
		if (rs != null) rs.close();
		
		return existe;
	}
    
    
}
