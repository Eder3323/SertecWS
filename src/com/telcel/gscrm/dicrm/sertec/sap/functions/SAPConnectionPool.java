/*
 * e-CAC<br/>
 * Creado el 10/02/2005
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import java.util.Properties;
import java.util.ResourceBundle;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sap.mw.jco.JCO;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
/**
 * e-CAC<br/>
 * Pool de conexiones a SAP. La creaci&oacute;n del pool para alguno de 
 * los ambientes SAP se hace bajo demanda, i. e. se crea solamente la 
 * primera vez que se desea obtener una conexi&oacute;n del mismo.
 * 
 * <p>Actualmente esta clase puede obtener una conexi&oacute;n de
 * dos maneras diferentes: <br>
 * <ol>
 * <li> Usando los datos de un archivo de propiedades (apuntado por el valor 
 * de <code>RESOURCE_FILE</code>).
 * <li> Usando los datos previamente cargado en un objeto del tipo 
 * <code>Settings</code>
 * </ol>
 * <p>
 * Se definen adem&aacute;s los valores de los identificadores de los ambientes 
 * de SAP (productivo, pre-productivo y desarrollo), con los cuales se puede
 * acceder al pool configurado para estos ambientes.
 * 
 * <p>En el caso de acceder al pool mediante el archivo de propiedades, se 
 * permite acceder/crear un pool de conexiones identificado arbitrariamente,
 * claro est&aacute; respetando el formato de dicho archivo para el ingreso 
 * de los datos de configuraci&oacute;n del mismo.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0.1
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br>
 */
public class SAPConnectionPool {

    /**
	 * Nombre del pool gen&eacute;rico utilizado para obtenci&oacute;n
	 * de conexiones mediante objeto <code>Settings</code>  
	 */
	private static final String ID_POOL_GENERICO = "G_POOL";
	
	private static Logger log = LogManager.getLogger(SAPConnectionPool.class);

	/**
	 * Nadie puede instanciar esta clase.
	 */
	private SAPConnectionPool() {
	}

	/**
	 * Obtiene una conexi&oacute;n (cliente) al sistema SAP utilizando el 
	 * un objeto <code>SAPLogonProperties</code>. La obtenci&oacute;n de la 
	 * conexi&oacute;n se realiza de manera s&iacute;ncrona para evitar acceso 
	 * concurrente a cualquiera de las conexiones del pool.
	 * @param settings El objeto con las propiedades configuradas para el 
	 * acceso a SAP. 
	 * @return La conexi&oacute;n como un objeto <code>JCO.Client</code>
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n
	 */
	public synchronized static JCO.Client getConexion(SAPLogonProperties settings) throws JCO.Exception{
		JCO.Client respClient = null;
		log.debug("Get Conexi�n JCO");
		try{
			addPool(settings);
		}catch(JCO.Exception e1){
			log.debug("Mesaje" + e1.getMessage());
		}
		
		
		log.debug("regresa con configuraci�n"); 
		try {

			respClient = JCO.getClient(settings.getEnv());
		} catch (Exception e) {
			log.debug("Error al obtener client AbapException: " + e.getMessage()); 
		}
		
		return respClient;
	}
	
	/**
	 * Obtiene una conexi&oacute;n (cliente) al sistema SAP utilizando el 
	 * identificador para un ambiente en SAP. La obtenci&oacute;n de la 
	 * conexi&oacute;n se realiza de manera s&iacute;ncrona para evitar acceso 
	 * concurrente a cualquiera de las conexiones del pool.
	 * @param idAmbiente El identificador del ambiente al cual se conecta SAP.
	 * @return La conexi&oacute;n como un objeto <code>JCO.Client</code>
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n 
	 */
	public synchronized static JCO.Client getConexion(String idAmbiente) throws JCO.Exception {
		if( idAmbiente.equals( ID_POOL_GENERICO )){
			throw new IllegalArgumentException("No se permite utilizar el " +
				"ambiente configurado para acceso mediante un objeto Settings");
		}
		addPool(idAmbiente);
		return JCO.getClient(idAmbiente);
		
	}
	
	/**
	 * Obtiene una conexi&oacute;n (cliente) al sistema SAP utilizando el 
	 * los valores est&aacute;ticos o por default que tenga la clase 
	 * <code>SAPLogonProperties</code>. El pool que se da de alta tiene como 
	 * identificador el valor de <code>ID_POOL_GENERICO</code>.
	 * @return La conexi&oacute;n como un objeto <code>JCO.Client</code>
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n
	 */
	public static JCO.Client getConexion() throws JCO.Exception {
		return getConexion(new SAPLogonProperties());
	}
	
	/**
	 * A&ntilde;ade o crea el pool de conexiones bajo el identificador 
	 * <code>ID_POOL_GENERICO</code> con los datos contenidos en 
	 * <code>settings</code>
	 * @param settings El objeto con las propiedades para realizar la
	 * conexi&oacute;n.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n
	 */
	/**
	 * @param settings
	 * @throws JCO.Exception
	 */
	public static void addPool(SAPLogonProperties settings) throws JCO.Exception {
		log.debug("addPool");		
		String idAmbiente;

		if( StringUtils.isEmpty(settings.getEnv()) ){
			LogManager.getLogger(SAPConnectionPool.class).debug("No se ha configurado " +
				"un nombre de ambiente para pool de conexiones. Tomando valor " +
				"por default="+ID_POOL_GENERICO);
				idAmbiente = ID_POOL_GENERICO;
		}else{
			idAmbiente = settings.getEnv();
			LogManager.getLogger(SAPConnectionPool.class)
					.debug("SAPConnectionPool:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: idAmbiente]");
		}
							
		
		/*		
		if (pool == null) { // sin configuracion del pool, lo anadimos
			LogManager.getLogger(SAPConnectionPool.class).info("INICIANDO ALTA DEL POOL " +
					"PARA EL AMBIENTE: "+settings.getEnv()+" CON LOS SIGUIENTES DATOS: " +
					settings.toString());
			JCO.addClientPool(
				idAmbiente,
				settings.getConnections(),
				settings.getLogonProps());
			
			// Se coloca el tiempo maximo de espera para obtener una conexion.
			// El defult son 600000ms (10min), entonces se baja a 60000ms (1min).
			// Esto se aplica por cada conexion del Pool, pero se puede definir a nivel de PoolManager.

			JCO.getClientPoolManager().getPool(idAmbiente).setConnectionTimeout(Settings.CONNECTIONTIMEOUT_SAP);
			JCO.getClientPoolManager().getPool(idAmbiente).setMaxWaitTime(Settings.MAXWAITTIME_SAP);
			JCO.getClientPoolManager().getPool(idAmbiente).setTimeoutCheckPeriod(Settings.TIMEOUTCHECKPERIOD_SAP);
		}	*/


		log.debug("INICIANDO ALTA DEL POOL:: DATO NO IMPRIMIBLE POR VERACODE " +
				"[variables omitidas: settings.getEnv(), settings.toString(), idAmbiente, settings.getConnections(), " +
				"settings.getLogonProps()]");

			log.debug("addcliente");						
			try{
				JCO.addClientPool(idAmbiente, settings.getConnections(), settings.getLogonProps());
				log.debug("conection");
				JCO.getClientPoolManager().getPool(idAmbiente).setConnectionTimeout(Settings.CONNECTIONTIMEOUT_SAP);
				JCO.getClientPoolManager().getPool(idAmbiente).setMaxWaitTime(Settings.MAXWAITTIME_SAP);
				JCO.getClientPoolManager().getPool(idAmbiente).setTimeoutCheckPeriod(Settings.TIMEOUTCHECKPERIOD_SAP);
			}catch(JCO.Exception e1){
				log.debug("elemento: " + e1.getMessage());
			}catch(Exception e1){
				log.debug("elemento 2:" + e1.getMessage());
			}catch(Throwable e2){
				log.debug("elemento 3:" + e2.getMessage());
			}
						
												
	}

	/**
	 * A&ntilde;ade el pool de conexiones configurado para el ambiente deseado;
	 * si el pool todav&iacute;a no ha sido cargado, se toman los datos 
	 * correspondientes del archivo de propiedades apuntado por 
	 * <code>RESOURCE_FILE</code>.
	 * @param idAmbiente El ambiente del cual se desea agregar el pool.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n
	 */
	public static void addPool(String idAmbiente) throws JCO.Exception {
		JCO.Pool pool = JCO.getClientPoolManager().getPool(idAmbiente);

		if (pool == null) { // sin configuracion del pool, lo creamos
			SAPLogonProperties settings = new SAPLogonProperties(idAmbiente);
			try {
				addPool(settings);
			} catch (Exception e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * Remueve el pool configurado para un ambiente dado. <font color='red'>
	 * Al ejecutarse este m&eacute;todo se forza el cierre de todas las 
	 * conexiones activas en el pool</font>
	 * @param idAmbiente El identificador del ambiente asignado al pool por 
	 * remover.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante la 
	 * remoci&oacute;n del pool.
	 */
	public static void removePool(String idAmbiente) throws JCO.Exception{
	    JCO.Pool pool = JCO.getClientPoolManager().getPool(idAmbiente);
	    if( pool != null ){
			LogManager.getLogger(SAPConnectionPool.class)
					.debug("Dando de baja pool:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: idAmbiente]");
			JCO.removeClientPool(idAmbiente);
	    }
	}

	/**
	 * Resetea (remueve y vuelve a registrar) el pool configurado para un 
	 * ambiente dado. <font color='red'>Al ejecutarse este m&eacute;todo se 
	 * forza el cierre de todas las conexiones activas en el pool</font>
	 * @param idAmbiente El identificador del ambiente asignado al pool por 
	 * resetear.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el reseteo 
	 * del pool.
	 * @see #removePool(String)
	 * @see #addPool(String)
	 */
	public static void resetPool(String idAmbiente) throws JCO.Exception{
	    LogManager.getLogger(SAPConnectionPool.class).debug("Dando de baja pool "+idAmbiente);
	    removePool(idAmbiente);
	    addPool(idAmbiente);
	}
	
	/**
	 * Resetea (remueve y vuelve a registrar) el pool configurado para los datos
	 * contenidos en <code>settings</code>. 
	 * <font color='red'>Al ejecutarse este m&eacute;todo se 
	 * forza el cierre de todas las conexiones activas en el pool</font>
	 * @param settings La configuraci&oacute;n de la conexi&oacute;n a SAP.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el reseteo 
	 * del pool.
	 * @see #removePool(String)
	 * @see #addPool(SAPLogonProperties)
	 */
	public static void resetPool(SAPLogonProperties settings) throws JCO.Exception{
	    removePool(settings.getEnv());
	    try {
			addPool(settings);
		} catch (Exception e) {
			// TODO Bloque catch generado autom�ticamente
			e.printStackTrace();
		}
	}
	
	/**
	 * Resetea (remueve y vuelve a registrar) el pool apuntado por 
	 * <code>idAmbiente</code> tomando los datos complementarios para la 
	 * configuraci&oacute;n de <code>resources</code>. 
	 * <font color='red'>Al ejecutarse este m&eacute;todo se 
	 * forza el cierre de todas las conexiones activas en el pool</font>
	 * @param idAmbiente El identificador del pool.
	 * @param resources Los datos complementarios de configuraci&oacute;n.
	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el reseteo 
	 * del pool.
	 * @see #removePool(String)
	 * @see #addPool(String, ResourceBundle)
	 */
	public static void resetPool(String idAmbiente, ResourceBundle resources) throws JCO.Exception{
	    removePool(idAmbiente);
	    addPool(idAmbiente, resources);
	}
	
	/**
	 * @deprecated Usese el m&eacute;todo <code>addPool(SAPLogonProperties 
	 * settings)</code> o <code>addPool(String idAmbiente)</code>
	 * de esta misma clase  
	 * A&ntilde;ade el pool de conexiones configurado para el ambiente deseado
	 * con los datos contenidos en <code>bonche</code>. Cabe notar que para la
	 * obtenci&oacute;n de los par&aacute;metros de SAP <code>bonche</code> debe
	 * tener entradas correspondientes para los siguientes campos:
	 * <ul>
	 * <li>usuario-A
	 * <li>cliente-A
	 * <li>lenguaje-A
	 * <li>host-A
	 * <li>numero-sistema-A
	 * </ul>
	 * donde <i>A</i> indica el identificador del ambiente que se desea cargar.
	 * @param idAmbiente El identificador del ambiente del cual se desea 
	 * acceder/crear el pool.
	 * @param bonche El archivo con las propiedades necesarias para acceder/crear
	 * el pool.
 	 * @throws JCO.Exception Si ocurre alg&uacute;n error durante el 
	 * acceso/obtenci&oacute;n de la conexi&oacute;n
	 */
	private static void addPool(String idAmbiente, ResourceBundle bonche)
		throws JCO.Exception {
		// carga del objeto Properties
		Properties logonProperties = new Properties();

		logonProperties.setProperty(
			"jco.client.client",
			bonche.getString("cliente-" + idAmbiente));
		logonProperties.setProperty(
			"jco.client.user",
			bonche.getString("usuario-" + idAmbiente));
		logonProperties.setProperty(
			"jco.client.passwd",
			bonche.getString("password-" + idAmbiente));
		logonProperties.setProperty(
			"jco.client.ashost",
			bonche.getString("host-" + idAmbiente));
		logonProperties.setProperty(
			"jco.client.sysnr",
			bonche.getString("numero-sistema-" + idAmbiente));
		JCO.addClientPool(
			idAmbiente,
			Integer.parseInt(bonche.getString("no-conexiones")),
			logonProperties);
	}
}