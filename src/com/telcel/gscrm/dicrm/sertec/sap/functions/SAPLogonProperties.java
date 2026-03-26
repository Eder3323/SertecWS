/*
 * e-CAC
 * Creado el Mar 8, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import java.util.Enumeration;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.ResourceBundle;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;

import com.telcel.gscrm.dicrm.sertec.util.Settings;


/**
 * Representa los datos necesarios para realizar la conexi&oacute;n al sistema
 * SAP utilizando <code>JCo</code> (sistema destino, usuario, password, etc.)
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma 
 * Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class SAPLogonProperties {

	/**
	 * Identificador del ambiente de SAP, por ejemplo: "DV2", "PREPRD", 
	 * "PRD" o cualquier otro.
	 */
	private String env;

	/**
	 * Propiedades de configuraci&oacute;n para la conexi&oacute;n. Se obtiene
	 * del archivo <code>sap-logon.properties</code>
	 */
	private Properties logonProps;

	/**
	 * N&uacute;mero de conexiones configuradas para el pool.
	 */
	private int connections;

	/**
	 * Nombre del archivo fuente de la configuraci&oacute;n del acceso 
	 * a los ambientes SAP (<code>sap-logon.properties</code>. Este debe 
	 * encontrarse disponible en el <code>classpath</code> que hace uso de 
	 * estas clases.
	 */
	public static final String CONFIGURATION_FILE = "sap-logon";

	/**
	 * Identificador de la propiedad con el n&uacute;mero de conexiones a 
	 * a mantener en el pool.
	 */
	private static final String ID_CONNECTIONS_NUMBER = "connections.number";
	
	/**
	 * Identificador de la propiedad para establecer el usuario.
	 */
	private static final String ID_USER_SAP = "jco.client.user";
	
	/**
	 * Identificador de la propiedad para establecer el passwd. 
	 */	
	private static final String ID_PASSWD_SAP = "jco.client.passwd"; 
	
	/**
	 * N&uacute;mero de conexiones por default durante la alta de un pool de 
	 * conexiones a SAP. Su valor es 5.
	 */
	public static int DEFAULT_CONNECTION_NUMBER = 5;
	
	/**
	 * Crea un objeto con las propiedades necesarias para establecer una 
	 * conexi&oacute;n a SAP mediante <code>JCo</code>. Esta carga se realiza
	 * tomando los parametros de conexi&oacute;n del archivo 
	 * <code>CONFIGURATION_FILE</code> apuntados por el identificador de la 
	 * variable <code>ambiente-default</code>.
	 * @throws MissingResourceException Si los par&aacute;metros apuntados por esta, no se encuentran 
	 * correctamente configurado.
	 */
	public SAPLogonProperties() throws MissingResourceException {
		// cargamos los datos del archivo de configuracion
		ResourceBundle config = ResourceBundle.getBundle(CONFIGURATION_FILE);

		// veamos si existe al ambiente por default
		setEnv(config.getString("ambiente-default"));
		
		init(config, env);
	}

	/**
	 * Crea un objeto con las propiedades necesarias para establecer una 
	 * conexi&oacute;n a SAP mediante <code>JCo</code>. Esta carga se realiza
	 * tomando los parametros de conexi&oacute;n del archivo 
	 * <code>CONFIGURATION_FILE</code> apuntados por el identificador de la 
	 * variable <code>ambiente-default</code>.
	 *  @throws MissingResourceException Si los par&aacute;metros apuntados 
	 * por esta, no se encuentran correctamente configurados
	 * @param env El identificador de ambiente para el cual se est&aacute;n 
	 * obteniendo los valores para la conexi&oacute;n.
	 */
	public SAPLogonProperties(String env) throws MissingResourceException {
		setEnv(env);
		ResourceBundle config = ResourceBundle.getBundle(CONFIGURATION_FILE);

		// ambiente pedido por el usuario
		init(config, env);
	}

	/**
	 * Crea un objeto con las propiedades necesarias para establecer una 
	 * conexi&oacute;n a SAP mediante <code>JCo</code>. Esta carga se realiza
	 * tomando los parametros de conexi&oacute;n del archivo 
	 * <code>CONFIGURATION_FILE</code> apuntados por el identificador de la 
	 * variable <code>ambiente-default</code>.
	 * @throws MissingResourceException Si los par&aacute;metros apuntados
	 * por esta, no se encuentran correctamente configurado.
	 * @param env El identificador de ambiente para el cual se est&aacute;n.
	 * @param user El usuario de SAP.
	 * @param passwd El password del usuario de SAP.
	 */
	public SAPLogonProperties(String env, String user, String passwd) 
	throws MissingResourceException {
		ResourceBundle config = ResourceBundle.getBundle(CONFIGURATION_FILE);

		// ambiente pedido por el usuario
		init(config, env);
		
		setUser(user);
		setPasswd(passwd);
		setEnv(env);
	}

	/**
	 * Inicializa este objeto con los datos apuntados por las propiedades 
	 * del archivo <code>CONFIGURATION_FILE</code>.
	 * @param config Propiedades como un objeto <code>ResourceBundle</code> 
	 * @throws MissingResourceException Si no se encuentran las propiedades 
	 * apuntadas por la variable <code>env</code>
	 * @see SAPLogonProperties#env
	 * @see SAPLogonProperties#CONFIGURATION_FILE
	 */
	private void init(ResourceBundle config, String env)
		throws MissingResourceException {
		// armamos el objeto properties
		setLogonProps(buildFromResourceBundle(config, env));
		
		// numero de conexiones
		String nConn = getLogonProps().getProperty(ID_CONNECTIONS_NUMBER);
		
		if( nConn == null ){
			setConnections(DEFAULT_CONNECTION_NUMBER);
		}else{
			setConnections(Integer.parseInt(nConn));
		}
		
		// quitamos la propiedad del numero de conexiones
		getLogonProps().remove(ID_CONNECTIONS_NUMBER);
	}

	/**
	 * @return
	 */
	public int getConnections() {
		return connections;
	}

	/**
	 * @return
	 */
	public String getEnv() {
		return env;
	}

	/**
	 * @param env
	 */
	public void setEnv(String env) {
		if( env == null ){
			throw new IllegalArgumentException("No se puede configurar el " +
				"acceso al ambiente SAP para un ambiente NULL");
		}
		this.env = env;
	}

	/**
	 * Obtiene una instancia de este objeto cargado con las propiedades apuntadas
	 * por <code>env</code> en el archivo <code>CONFIGURATION_FILE</code>.
	 * @param env El ambiente del cual se desea obtener el objeto de propiedades.
	 * @return Una instancia de esta clase conteniendo los par&aacute;metros de 
	 * conexi&oacute;n apuntados por <code>env</code>
	 * @throws MissingResourceException Si no se encuentran la propiedades en 
	 * el archivo <code>CONFIG_FILE</code>
	 */
	public static SAPLogonProperties getInstance(String env)
		throws MissingResourceException {
		return new SAPLogonProperties(env);
	}

	/**
	 * Devuelve la representaci&oacute;n de este objeto como una cadena.
	 * @return Este objeto como una cadena.
	 */
	public String toString() {
		return ReflectionToStringBuilder.reflectionToString(this);
	}
	
	/**
	 * Construye el objeto <code>Properties</code> para realizar la 
	 * conexi&oacute;n a SAP, este m&eacute;todo devuelve el objeto con todas
	 * las propiedades del tipo &lt;PROPIEDAD&gt;-&lt;AMBIENTE&gt;
	 * @param config El Resource bundle con las propiedades a cargar.
	 * @param env El ambiente para el cual se obtendr&aacute; la lista de 
	 * propiedades.
	 * @return Un objeto <code>Properties</code> con las propiedades apuntadas 
	 * para el ambiente <code>env</code>, si no existen propiedades con las 
	 * caracter&iacute;sticas no se incluyen propiedades dentro del objeto.
	 */
	public static Properties buildFromResourceBundle(
		ResourceBundle config,
		String env) {
		// cargamos los datos del archivo de configuracion
		Enumeration keys = config.getKeys();
		Properties props = new Properties();
		String envID = "-" + env;

		while (keys.hasMoreElements()) {
			String key = (String) keys.nextElement();
			String propValue = config.getString(key);
			if (key.endsWith(envID)) {
				String trimmedKey = 
					StringUtils.substringBeforeLast(key,envID);
				props.setProperty(trimmedKey,
					propValue);
			}
		}
		
		// Se sustituyen las propiedades con los valores de la tabla LISTAVALORES de la base de datos.
		props.setProperty("jco.client.idle_timeout",Settings.IDLETIMEOUT_SAP);
		props.setProperty("connections.number",Settings.CONNECTIONSNUMBER_SAP);
		
		return props;
	}
	/**
	 * @return
	 */
	public Properties getLogonProps() {
		return logonProps;
	}

	/**
	 * @param properties
	 */
	public void setLogonProps(Properties properties) {
		logonProps = properties;
	}

	/**
	 * @param i
	 */
	public void setConnections(int i) {
		connections = i;
	}
	
	/**
	 * Actualiza dentro del objeto <code>logonProps</code> la propiedad 
	 * correspondiente al usuario de conexi&oacute;n a SAP.
	 * @param user El nombre del usuario.
	 */
	public void setUser(String user){
		getLogonProps().setProperty(ID_USER_SAP, user);
	}

	/**
	 * Obtiene del objeto <code>logonProps</code> la propiedad
	 * correspondiente al usuario de conexi&oacute;n a SAP.
	 * @return El nombre del usuario.
	 */
	public String getUser(){
	    return getLogonProps().getProperty(ID_USER_SAP);
	}

	/**
	 * Actualiza dentro del objeto <code>logonProps</code> la propiedad 
	 * correspondiente al passwd de conexi&oacute;n a SAP.
	 * @param passwd El passwd del usuario.
	 */
	public void setPasswd(String passwd){
		 getLogonProps().setProperty(ID_PASSWD_SAP, passwd);
	}

	/**
	 * Obtiene del objeto <code>logonProps</code> la propiedad
	 * correspondiente al password de conexi&oacute;n a SAP.
	 * @return El password del usuario.
	 * @see #getUser()
	 */
	public String getPasswd(){
	    return getLogonProps().getProperty(ID_PASSWD_SAP);
	}
}