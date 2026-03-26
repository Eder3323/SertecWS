package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

public class MedicionDAO extends CommandService {

	private static Logger logger = LogManager.getLogger(MedicionDAO.class);
	
    /**
     * Metodo que apartir de un ComentarioVO y una conexion, inserta en la base, el Valor de Tiempo inicial de servicio
     *
     * @param con , la conexion a utilizar
     * @param idTipo , tipo Servicio
     * @param user , usuario SAP Servicio
     * @param folio , folio Genérico o folio Sertec
     * @return Object que contiene un string con el ID Medicion insertado
     * @throws SQLException Excepción de Sql
     * @throws NullPointerException Excepción de para validar nulos
     */
    public int inicio(Integer idTipo, String folio) throws Exception {
        Integer secuencial = 0;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
        	con = getConexion();
        	
        	String sqlConsulta ="select S_MEDICION_SERVICIOS.NEXTVAL from dual";
        	ps = con.prepareStatement(sqlConsulta);
        	rs = ps.executeQuery();
        	while (rs.next()) {
        		secuencial=rs.getInt(1);
	        }
	        String sqlInserta = 
	            "insert into MEDICIONSERVICIOS " +
	            "(IDMEDICION,IDTIPOMOVIMIENTO,INICIO,REFERENCIA) " +
	            "values (?,?,SYSDATE,?)";
	        ps = con.prepareStatement(sqlInserta);
	        ps.setInt(1, secuencial);
	        ps.setInt(2, idTipo);
	        ps.setString(3, folio);
	
	        ps.executeUpdate();
        }catch(Exception ex){
        	throw new Exception("Error al insertar Medicion "+ex);
        }finally {
        	ps.close();
        	rs.close();
        }
        
        return secuencial;
    }

}
