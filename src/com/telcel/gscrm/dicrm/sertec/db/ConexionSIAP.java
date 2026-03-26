package com.telcel.gscrm.dicrm.sertec.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.MissingResourceException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


/**
 * @author VEAFC9C
 * @since 21/10/2021
 * @version 1.0
 */
public class ConexionSIAP {

    /**Logger para la clase*/
    
    private static Logger logger = LogManager.getLogger(Conexion.class);
    
    /**
     * Contexto JNDI donde se realiza la b&uacute;squeda de los datos de las
     * fuentes de datos.
     */
    private static Context siapCtx;
    
    /**
     * Contexto JNDI donde se realiza la busqueda de los datos de las
     * fuentes de datos.
     */
    private static Context initCtx;
    
    /**
     * Datasource configurado para Sertec
     */
    private static DataSource dsSertec;
    
    /**
     * Datasource configurado para Siap
     */
    private static DataSource dbSiap;
    
    static {
        init();
    }
    
    private static void init() throws MissingResourceException {
        try {
            initCtx = new InitialContext();            
            //BD Siap
            String dsSiapName = "jdbc/siap04";
            dbSiap = (DataSource) initCtx.lookup(dsSiapName);
            logger.debug("dsSertec:" + dbSiap);
//           
        }
        catch (NamingException e1) {
            dsSertec = null;
            logger.error("DATASOURCE dsSertec: " + dsSertec);
//            logger.error("DATASOURCE dSInformix: " + dSInformix);
        }
    }
    
    /**
     * Obtiene una conexi&oacute;n del <code>DataSource</code> SERTEC,
     *  
     * @return Una conexión a la base de datos, <code>null</code> si ocurre algún error.
     */      
    
    public static Connection getConnectionSiap(Integer region) {
        Connection con = null;
        try {
            con = dbSiap.getConnection();
			//Class.forName("oracle.jdbc.driver.OracleDriver");
        }
        catch (Exception sqle) {
            LogManager.getLogger(Conexion.class).error("Error obteniendo " +
                "conexion a base de datos Siap.", sqle);
            con = null;
        }
        return con;
    }
    
    
    
}
