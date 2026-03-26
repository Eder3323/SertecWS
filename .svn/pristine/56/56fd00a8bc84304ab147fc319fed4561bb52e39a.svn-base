package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

public class NumeroFolio extends CommandDAO{

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(NumeroFolio.class);

    /**
     * Método: getnumeroFolio
     *
     * @param con : Conexion a la Base de Datos
     * @param cac : Representa el numero del CAC donde se realizará la inserción
     * @param region : Representa la Región del Cac
     *
     * @return Regresa el numero de folio generado en una string
     *
     * @throws SQLException Excepción de Sql
     */
    public String getNumeroFolio(Connection con, String cac, String region)
        throws SQLException {
        logger.debug("Entrando al método getNumeroFolio()");

        // Inicialización de variables
        String strFolio = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        // Query para DB2
        /*
        StringBuffer sqlConsulta = new StringBuffer(
            " SELECT CVEOFICINADEVENTAS, REGION, CONSECUTIVO, MES, MONTH(CURRENT) AS MESBASE, ");
        sqlConsulta.append(" SUBSTRING(YEAR(CURRENT) FROM 3 FOR 2) AS ANIOBASE ");
        sqlConsulta.append(" FROM CATSOFICINADEVENTAS ");
        sqlConsulta.append(" WHERE CVEOFICINADEVENTAS = ? ");
        sqlConsulta.append(" AND REGION = ? ");
        */
        
        //           Query para Oracle
        StringBuffer sqlConsulta = new StringBuffer("SELECT CVEOFICINADEVENTAS, REGION, " +
            "CONSECUTIVO, MES,  TO_CHAR(SYSDATE, 'MM') AS MESBASE, ");
        sqlConsulta.append(" TO_CHAR(SYSDATE, 'YY') AS ANIOBASE  ");
        sqlConsulta.append(" FROM CATSOFICINADEVENTAS ");
        sqlConsulta.append(" WHERE CVEOFICINADEVENTAS = ? ");
        
        ps = con.prepareStatement(sqlConsulta.toString());
        agregarPs(1, ps, cac, String.class);

        logger.debug("getNumeroFolio() -- Consulta de consecutivo: " + sqlConsulta.toString());
        logger.debug("getNumeroFolio() -- Valores: " + cac + ", " + region);
        rs = ps.executeQuery();
        
        while (rs.next()) {

            //Primera parte del Folio
            strFolio = rs.getString("CVEOFICINADEVENTAS");
            //Validación de la longitud del MES
            if (rs.getString("MESBASE").length() < 2) {
                strFolio = strFolio + "0" + rs.getString("MESBASE");
            } 
            else {
                strFolio = strFolio + rs.getString("MESBASE");
            }

            strFolio = strFolio + rs.getString("ANIOBASE");

            //Valida que el mes actual sea igual al mes de la tabla
            String strMesBase = null; 
            //Variables de Ayuda
            logger.debug("CAMPO MESBASE: " + rs.getString("MESBASE"));
            logger.debug("CAMPO MES: " + rs.getString("MES"));
            
            if (rs.getString("MESBASE").toString().startsWith("0")) {
                strMesBase = rs.getString("MESBASE").substring(1);
            }
            else {
                strMesBase = rs.getString("MESBASE");
            }
            
            if (strMesBase.equals(rs.getString("MES"))) {
                logger.debug("BASE CON: " + rs.getInt("CONSECUTIVO"));
                strFolio = strFolio + this.getConsecutivo(rs.getInt("CONSECUTIVO"));
            } 
            else {
                strFolio = strFolio + this.getConsecutivo(0);
            }
        }
        if (rs != null) rs.close();
        ps.close();
        logger.debug("Valor del consecutivo: " + strFolio);

        return strFolio;
    }

    /**
     * Método: setConsecutivo Actualiza el campo de consecutivo y mes de la Tabla CAC
     *
     * @param con : Conexion a la Base de Datos
     * @param numFolio : número de folio generado 
     *
     * @return Regresa si la operación fue exitosa (True)
     * @throws SQLException Excepción de Sql
     */
    public boolean setConsecutivo(Connection con, String numFolio)
        throws SQLException {
        // Declaracion de variables
        StringBuffer sqlUpdate = new StringBuffer();
        String strRegion;
        String strCac;
        String strMes;
        @SuppressWarnings("unused")
		String strAnio;
        Integer intMesFinal;
        String strConsecutivo = null;
        PreparedStatement ps = null;
        int intResp = 0;
        boolean booRes = false;

        //Separación de los campos que tiene el folio
        strRegion = numFolio.substring(0, 2);
        strCac = numFolio.substring(0, 4);
        strMes = numFolio.substring(4, 6);
        intMesFinal = Integer.valueOf(strMes);
        strAnio = numFolio.substring(6, 8);
        strConsecutivo = numFolio.substring(8);
        
        sqlUpdate.append(" UPDATE CATSOFICINADEVENTAS  SET CONSECUTIVO = ?, MES = ? ");
        sqlUpdate.append(" WHERE CVEOFICINADEVENTAS = ? ");
        
        logger.debug("setConsecutivo() - Update de consecutivo: " + sqlUpdate.toString());

        ps = con.prepareStatement(sqlUpdate.toString());
        
        agregarPs(1, ps, strConsecutivo, String.class);
        agregarPs(2, ps, intMesFinal, Integer.class);
        agregarPs(3, ps, strCac, String.class);

        logger.debug("setConsecutivo() - sql: " + sqlUpdate.toString() + " -- Valores: " +
            strConsecutivo + ", " + intMesFinal + ", " + strCac + ", " + strRegion);
        
        //Realiza el update a la tabla de Centros 
        intResp = ps.executeUpdate();
        logger.debug("Termina el Metodo setConsecutivo()");
        ps.close();

        if (intResp == 1) {
            booRes = true;
        }

        return booRes;
    }

    /**
     * Método: getConsecutivo Arma el consecutivo con la longitud de 5
     *
     * @param consecutivo : Numero de consecutivo
     *
     * @return Regresa el consecutivo en formac de cadena
     * @throws SQLException Excepción de Sql
     */
    public String getConsecutivo(int consecutivo) throws SQLException {
        // Declaracion de Variables
        int intCons = 0;
        int longitud;
        int ltemp;
        int ltemp2 = 0;
        String strCons = "";
        logger.debug("CONSECUTIVO PRIMERO: " + consecutivo);

        //Aumenta el consecutivo
        intCons = consecutivo + 1;
        

        //Extrae la longuitud de la cadena
        longitud = Integer.toString(intCons).length();
        ltemp = 5 - longitud;

        //Aumenta los ceros de la derecha
        while (ltemp2 < ltemp) {
            strCons = "0" + strCons;
            ltemp2++;
        }

        logger.debug("CONSECUTIVO: " + (strCons + intCons));
        return strCons + intCons;
    }
}
