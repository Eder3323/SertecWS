package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.vo.FlujosVO;

public class FlujosDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(FlujosDAO.class);

    /**
     * Metodo que consulta el registro del flujo
     *
     * @param con conexión para realizar la consulta
     * @param llave , Llave en el filtro, al hacer el query 
     * @return Object que contiene el vo del flujo
     * @throws SQLException Excepción de Sql
     * @throws NullPointerException Excepción de para validar nulos
     */
    public Object consultarRegistro(Connection con, String llave)
        throws SQLException, NullPointerException {
        logger.debug("Entra a consultarRegistro()");

        FlujosVO flujoVO = new FlujosVO();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Integer intEstatus;
        intEstatus = Integer.valueOf(llave);
        StringBuffer sqlConsultaEstatus = new StringBuffer();
        try {
	        sqlConsultaEstatus.append(" SELECT IDESTATUS, ESTATUSSIG, IDSEC ");
	        sqlConsultaEstatus.append("  FROM FLUJOS ");
	        sqlConsultaEstatus.append("  WHERE IDESTATUS = ? ");
	        ps = con.prepareStatement(sqlConsultaEstatus.toString());
	
	        agregarPs(1, ps, intEstatus, Integer.class);
	
	        logger.debug("consultarRegistro()-- Query de los Flujos: " + sqlConsultaEstatus + 
	            " -- Valores: " + intEstatus);
	
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            flujoVO.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));
	            flujoVO.setEstatusSig(rs.getString("ESTATUSSIG"));
	            flujoVO.setIdSec(rs.getString("IDSEC"));
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        logger.debug("Sale de consultarRegistro()");
        
        return flujoVO;
    }
}
