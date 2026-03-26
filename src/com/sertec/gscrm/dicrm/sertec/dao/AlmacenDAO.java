package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

public class AlmacenDAO extends CommandDAO{

	private static Logger logger = LogManager.getLogger(AlmacenDAO.class);
	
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
    public String consultaAlmacenECAC(Connection con, String llave)
        throws SQLException, NullPointerException {
        logger.info("Entra a consultaAlmacenECAC()");

        String almacenECAC = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        StringBuffer sqlConsultaProv = new StringBuffer("SELECT CLAVE_ALMACEN FROM ME_SGEYME_CACS where CLAVE_OFICINA = ? ");	        
	        ps = con.prepareStatement(sqlConsultaProv.toString());
	        agregarPs(1, ps, llave, String.class);
	        
	        logger.debug("consultaAlmacenECAC() -- Query de los Proveedores: " + 
	                sqlConsultaProv  + " -- Valores: " + llave);
	
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	        	almacenECAC = rs.getString("CLAVE_ALMACEN");
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return almacenECAC;
    }
	
}
