package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author EX9299
 * @version 1.0
 * @since Aug 30, 2007
 */

public abstract class CommandDAO {
    /** Variable para el log de la consola. */
    private static Logger logger = LogManager.getLogger(CommandDAO.class);
    
    /**
     * M�todo que valida un campo para ver si es nulo y en caso de serlo, insertar un null a la
     * base de datos para la posici�n indicada para el prepared statement. El m�todo cuenta con el
     * soporte para los siguientes tipos de dato: - String - Integer - Date - Timestamp - Float
     * Ejemplo: agregarPs(4, ps, folioVO.getEsnImei(), String.class);
     *
     * @param posicion La posici�n del parametro en el query.
     * @param ps El prepared statement que estamos formando.
     * @param campo El atributo del VO que estamos probando.
     * @param tipo El tipo de dato del par�metro campo.
     * @throws SQLException Excepci�n de base de datos.
     */
    protected void agregarPs(int posicion, PreparedStatement ps,
            Object campo, Class tipo) throws SQLException {
        if (campo == null) {
            if (String.class == tipo) {
                ps.setNull(posicion, Types.VARCHAR);
            }
            else if (Integer.class == tipo) {
                ps.setNull(posicion, Types.INTEGER);
            }
            else if (Date.class == tipo) {
                ps.setNull(posicion, Types.DATE);
            }
            else if (Timestamp.class == tipo) {
                ps.setNull(posicion, Types.TIMESTAMP);
            }
            else if (Float.class == tipo) {
                ps.setNull(posicion, Types.FLOAT);
            }
        }
        else {
            if (String.class == tipo) {
                ps.setString(posicion, (String) campo);
            }
            else if (Integer.class == tipo) {
                ps.setInt(posicion, ((Integer) campo).intValue());
            }
            else if (Date.class == tipo) {
                ps.setDate(posicion, new java.sql.Date(((Date) campo).getTime()));
            }
            else if (Timestamp.class == tipo) {
                ps.setTimestamp(posicion, new Timestamp(((Date) campo).getTime()));
            }
            else if (Float.class == tipo) {
                ps.setFloat(posicion, ((Float) campo).floatValue());
            }
            else if (Long.class == tipo) {
                ps.setLong(posicion, ((Long) campo).longValue());
            }
        }
    }

    /**
     * M�todo que regresa el id de la llave para una tabla donde es consecutivo.
     * 
     * @param con La conexion a utilizar.
     * @param tabla Nombre de la tabla que queremos conocer su id.
     * @param campo Nombre del campo llave.
     * @return Regresa el maximo id de la Tabla.
     * @throws SQLException Error al manejar la conexion
     */
    public int consultarMaximo(Connection con, String tabla, String campo) throws SQLException {
        logger.debug("Entrando a consultarMaximo()");

        PreparedStatement ps = null;
        ResultSet rs = null;
        int maxRegistro;
        StringBuffer sqlConsultaEquipos = new StringBuffer();
        sqlConsultaEquipos.append(" select max(" + campo + ") as MAXIMO");
        sqlConsultaEquipos.append(" from " + tabla);
        ps = con.prepareStatement(sqlConsultaEquipos.toString());
        rs = ps.executeQuery();
        rs.next();
        maxRegistro = rs.getInt("MAXIMO");
        logger.debug("El registro Maximo fue: " + maxRegistro);

        return maxRegistro + 1;
    }
    
    public ArrayList<String> getListaHistorico(Connection con, String cveOfna)
			throws SQLException {
		logger.debug("Entra a metodo getHistoricoClavesOfna()");
		boolean estaVacio = true;

		if (con == null || cveOfna == null || "".equals(cveOfna)) {
			logger.debug("getLista:null.");
			return null;

		}

		ArrayList<String> lista = new ArrayList<String>();
		String query = "SELECT CVEOFICINADEVENTASANT FROM HISTCVEOFICINADEVENTAS WHERE "
				+ "CVEOFICINADEVENTAS = ? ";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, cveOfna);
		ResultSet rs = ps.executeQuery();
        logger.debug("getSegmentosdeRed() - cveOfna:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: cveOfna]");
		while (rs.next()) {
			lista.add(rs.getString("CVEOFICINADEVENTASANT"));
		}
		if (lista.isEmpty()) {
			return lista;
		}
		if (rs != null) rs.close();
		ps.close();
		
		return lista;
	}
}
