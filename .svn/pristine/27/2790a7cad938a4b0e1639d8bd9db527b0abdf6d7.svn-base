package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.negocio.ConsultaFolioService;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioFolio;

public class ConsultaComentarioFolioDAO extends CommandDAO {
    private static Logger logger = LogManager.getLogger(ConsultaFolioService.class);
    
    public int getMaxIdComentaries(Connection connection) throws SQLException {
		logger.debug("Entro a getMaxIdComentaries");
		int id = 0;
        String query = "SELECT MAX(IDCOMENTARIO) AS ID FROM COMENTARIOSFOLIO";
        PreparedStatement ps = connection.prepareStatement(query);
        ResultSet rs = ps.executeQuery();
        if (rs.next()){
        	id = rs.getInt("ID");
        } 
        rs.close();
        ps.close();
		return id;
	}
    
	public List getComentaries(Connection connection, String telefono) throws SQLException {
		logger.debug("Entro a getComentaries");
		ComentarioFolio comentarioFolio;  	
    	ArrayList<ComentarioFolio> listaComentarios = new ArrayList<ComentarioFolio>();    	    	
        String query = "SELECT IDCOMENTARIO, CVEUSURIO, TELEFONO, FECHA, FOLIO, COMENTARIO, REGION FROM COMENTARIOSFOLIO WHERE TELEFONO = ? ORDER BY FECHA DESC";
        PreparedStatement ps = connection.prepareStatement(query);
        agregarPs(1, ps, telefono, String.class);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
        	comentarioFolio = new ComentarioFolio();
        	comentarioFolio.setIdComentario(rs.getString("IDCOMENTARIO"));
        	comentarioFolio.setCveUsuario(rs.getString("CVEUSURIO"));
        	comentarioFolio.setTelefono(rs.getString("TELEFONO"));
        	comentarioFolio.setFecha(rs.getString("FECHA"));
        	comentarioFolio.setFolio(rs.getString("FOLIO"));
        	comentarioFolio.setComentario(rs.getString("COMENTARIO"));
        	comentarioFolio.setRegion(rs.getString("REGION"));
        	listaComentarios.add(comentarioFolio);
        }
        rs.close();
        ps.close();
        return listaComentarios;
    }
}