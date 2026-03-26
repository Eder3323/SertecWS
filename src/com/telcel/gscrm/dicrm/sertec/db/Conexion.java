package com.telcel.gscrm.dicrm.sertec.db;

import java.sql.Connection;
import java.util.MissingResourceException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


/**
 * @author EX9299
 * @since 30/AG/2007
 * @version 1.0
 */
public class Conexion {

    /**Logger para la clase*/
    
    private static Logger logger = LogManager.getLogger(Conexion.class);
    
    /**
     * Contexto JNDI donde se realiza la b&uacute;squeda de los datos de las
     * fuentes de datos.
     */
    private static Context ctx;
    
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
     * Datasource configurado para Informix
     */
//    private static DataSource dSInformix;
    
    static {
        init();
    }
    
    private static void init() throws MissingResourceException {
        try {
            initCtx = new InitialContext();
            //String dsSertecName = "jdbc/e-cac";//Desarrollo
            String dsSertecName = "jdbc/sertec";//Producción
            dsSertec = (DataSource) initCtx.lookup(dsSertecName);
            logger.debug("dsSertec:" + dsSertec);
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
    public static Connection getConnectionSertec() {
        Connection con = null;
        try {
            con = dsSertec.getConnection();
			//Class.forName("oracle.jdbc.driver.OracleDriver");
        }
        catch (Exception sqle) {
            LogManager.getLogger(Conexion.class).error("Error obteniendo " +
                "conexion a base de datos SERTEC.", sqle);
            con = null;
        }
        return con;
    }
    
    /**
     * Obtiene una conexi&oacute;n del <code>DataSource</code> SERTEC,
     *  
     * @return Una conexión a la base de datos, <code>null</code> si ocurre algún error.
     */
//    public static Connection getConnectionInformix() {
//        Connection con = null;
//        try {
//            con = dSInformix.getConnection();
////        	Class.forName("com.informix.jdbc.IfxDriver");
////			con = DriverManager.getConnection("jdbc:informix-sqli://192.9.198.36:40429/admonlys:INFORMIXSERVER=online_kios",
////					"vibki01", 
////			   		"CRMKiosco01");
//        }
//        catch (Exception sqle) {
//            LogManager.getLogger(Conexion.class).error("Error obteniendo " +
//                "conexion a base de datos admonlys.", sqle);
//            con = null;
//        }
//        return con;
//    }

}
