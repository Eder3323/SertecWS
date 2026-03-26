package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

public class ProveedorDAO extends CommandDAO{

	private static Logger logger = LogManager.getLogger(ProveedorDAO.class);
	
    /**
     * Metodo para realizar la búsqueda de la descripción de un proveedor
     *
     * @param con : es la conexión a la base de Datos de sertec
     * @param llave : llave para filtrar la consulta
     *
     * @return String: regresa la descripción del proveedor
     * @throws SQLException Excepción de Sql
     * @throws NullPointerException Excepción de para validar nulos
     * @see com.telcel.gscrm.dlyscrm.sertec.infraestructura.integracion.DAO#consultarDescripcionProv
     * (java.sql.Connection,
     *      java.lang.String)
     */
    public String consultarDescripcionProv(Connection con, String llave)
        throws SQLException, NullPointerException {
        logger.info("Entra a consultarDescripcionProv()");

        String descProveedor = null;

        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        StringBuffer sqlConsultaProv = new StringBuffer("SELECT CVEPROVEEDOR, DESCRIPCION ");
	        sqlConsultaProv.append("FROM CATSPROVEEDOR ");  
	        sqlConsultaProv.append(" WHERE CVEPROVEEDOR = ? ");
	
	        ps = con.prepareStatement(sqlConsultaProv.toString());
	        agregarPs(1, ps, llave, String.class);
	        
	        logger.debug("consultarDescripcionProv() -- Query de los Proveedores: " + 
	                sqlConsultaProv  + " -- Valores: " + llave);
	
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            descProveedor = rs.getString("DESCRIPCION");
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return descProveedor;
    }
	
}
