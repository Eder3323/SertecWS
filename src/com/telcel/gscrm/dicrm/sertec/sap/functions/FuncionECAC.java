/*
 * Created on Mar 14, 2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import java.math.BigDecimal;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sap.mw.jco.JCO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatosDocumentoSAP;

/**
 * Representa una funci&oacute;n a ser ejecutada en SAP desde el e-CAC.
 * Para todas aqu&eacute;llas clases que correspondan a las interfaces SAP, 
 * solamente debe definirse la funci&oacute;n <code>procesaDatosSAP</code> Y 
 * <code>getIdTipoMovimiento</code>, 
 * as&iacute; como alguna funci&oacute;n de conveniencia para obtener los datos
 * de la forma conveniente a la funci&oacute;n.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 2.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
@SuppressWarnings({"unused","unchecked"})
public abstract class FuncionECAC extends SAPFunction {

	/**
	 * El mensaje de error a mostrar al usuario.
	 */
	public String mensajeErrorUsuario = "";

	/**
	 * El mensaje de error a mostrar al desarrollador de la aplicaci&oacute;n.
	 */
	public String mensajeErrorDesa = "";

	/**
	 * El mensaje devuelto por SAP al ejecutar la funci&oacute;n.
	 */
	public String mensajeSAP = "";

	/**
	 * La bit&aacute;cora de errores configurada para esta clase.
	 */
	public Logger log = LogManager.getLogger(this.getClass());

	/**
	 * Formateador para la fecha que se le mandar&aacute; a SAP.
	 */
	public static final DateFormat DATE_FORMATTER =
		new SimpleDateFormat("yyyyMMdd");

	/**
	 * Formateador para los valores monetarios dentro de la factura.
	 */
	public static final DecimalFormat PRICE_FORMATTER =
		new DecimalFormat("##0.00");

	/**
	 * Cero como BigDecimal.
	 */
	public static final BigDecimal ZERO = new BigDecimal("0.00");

	/**
	 * Cien como BigDecimal.
	 */
	public static final BigDecimal ONE_HUNDRED = new BigDecimal("100.00");

	/**
	 * Etiqueta a mostrar cuando la contingencia SAP se encuentre activa.
	 */
	public static final String ETIQUETA_CONTINGENCIA_ACTIVA =
		"Contingencia SAP Activa ";

	/**
	 * Obtiene el mensaje de error para el desarrollador.
	 * @return El mensaje de error para el desarrollador.
	 */
	public String getMensajeErrorDesa() {
		return mensajeErrorDesa;
	}

	/**
	 * Obtiene el mensaje de error para el usuario.
	 * @return El mensaje de error para el usuario.
	 */
	public String getMensajeErrorUsuario() {
		return mensajeErrorUsuario;
	}

	/**
	 * Obtiene el mensaje devuelto por SAP.
	 * @return El mensaje devuelto por SAP.
	 */
	public String getMensajeSAP() {
		return mensajeSAP;
	}

	/**
	 * Actualiza el mensaje de error del desarrollador.
	 * @param string El nuevo valor del mensaje de error del desarrollador.
	 */
	public void setMensajeErrorDesa(String string) {
		mensajeErrorDesa = string;
	}

	/**
	 * Actualiza el mensaje de error del usuario.
	 * @param string
	 */
	public void setMensajeErrorUsuario(String string) {
		mensajeErrorUsuario = string;
	}

	/**
	 * Actualiza el mensaje SAP.
	 * @param string El nuevo valor para el mensaje SAP.
	 */
	public void setMensajeSAP(String string) {
		mensajeSAP = string;
	}

	/**
	 * Ejecuta el proceso general de ejecuci&oacute;n de la funci&oacute;n 
	 * asignada a esta clase. En este proceso se involucra el m&eacute;todo 
	 * <code>procesaDatosSAP</code>, el cual se encarga dar tratamiento a los
	 * resultados devueltos por la interfaz SAP que se est&aacute; desarrollando.
	 * @param parametros La lista de par&aacute;metros que ser&aacute;n enviados
	 * a la funci&oacute;n (como objetos <code>SAPParameter</code>.
	 * @param con La conexi&oacute;n a la base de datos. Este par&aacute;metro
	 * puede tener el valor <code>null</code> si no se acceder&aacute;n datos
	 * dentro de la base de datos durante la carga de los objetos.
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP.
	 */
	public Object ejecutaFuncion(Connection con)
		throws ECACException {
		Object resultado = null;
		Object respuesta = null;
		try {
			if (execute()) {
				respuesta = getValorRespuesta();

				log.debug("La respuesta que obtuve es:" + respuesta);
				if (!isOperacionExitosa()) {
					throw new ECACException(
						"[e-CAC:SAP-01] - "+getPrefijoError()+" Datos incorrectos al ejecutar en "
							+ "SAP: "
							+ getValorRespuesta(),
						ECACException.SAP_DATA_ERROR_CODE,
						getMensajeErrorUsuario());
				}
				resultado = procesaDatosSAP(con);
			} else {
				mensajeErrorUsuario =
					"[e-CAC:SAP-02] - No se  ha podido ejecutar la función "
						+ getFuncion()
						+ " en SAP.";
				throw new ECACException(
					mensajeErrorUsuario,
					ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
					mensajeErrorUsuario);
			}
		} catch (JCO.Exception jcoE) {
			decodificaMensajesExcepcion(jcoE);
			log.error(
				"Error durante la ejecución de la función "
					+ this.getFuncion()
					+ ", los parámetros ingresados son:"
					+ getParametros().toString(),
				jcoE);
			throw new ECACException(
				jcoE,
				ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
				getMensajeErrorUsuario());
		} catch (NullPointerException npe) {
			this.mensajeErrorDesa = npe.getMessage();
			this.mensajeErrorUsuario =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación "
					+ "con el sistema SAP. Inténtelo nuevamente.";
			this.mensajeSAP =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación con el "
					+ "sistema SAP. Inténtelo nuevamente.";
			
			log.error("Error de NullPointer durante la ejecucion de la funcion " +
				"en SAP", npe);
			throw new ECACException(
				npe,
				ECACException.PARAMETRO_NULL_ERROR_CODE,
				this.mensajeErrorUsuario);
		}

		return resultado;
	}

	
	/**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code> el 
	 * cual no recibe ning&uacute;n par&aacute;metro. Este m&eacute;todo toma como
	 * valores para los par&aacute;metros la propiedad <code>parametros</code>
	 * y para lo conexi&oacute;n <code>null</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */
	public Object ejecutaFuncion() throws ECACException {
		return ejecutaFuncion((Connection) null);
	}

	/**
	 * Este m&eacute;todo es el encargado de dar tratamiento a los datos 
	 * devueltos por el sistema SAP. Para que <code>ejecutaFuncion</code>, 
	 * en cualquiera de sus variedades, funcione correctamente la 
	 * implementaci&oacute;n heredada debe cumplir con lo siguiente:
	 * <ul>
	 * <li>En caso de no encontrar datos en SAP, debe retornar <code>null</code>.
	 * <li>A&uacute;n cuando se tenga un mayor manejo de excepciones dentro de 
	 * la implementaci&oacute;n de este m&eacute;todo, siempre se debe 
	 * enviar una <code>ECACException</code>.
	 * </ul> 
	 * @param con La conexi&oacute;n a la base de datos.
	 * @return El valor obtenido al procesar los datos devueltos por SAP.
	 * @throws ECACException Si ocurre alg&uacute;n error durante el 
	 * procesamientocon de la informaci&oacute;n.  
	 */
	public abstract Object procesaDatosSAP(Connection con)
		throws ECACException;

	/**
	 * Obtiene el prefijo de error definido para cada una de las interfaces. 
	 * @return El prefijo de error.
	 */
	protected abstract String getPrefijoError();

	/**
	 * Verifica que el resultado de la operaci&oacute;n con el sistema SAP haya 
	 * sido exitosa. Esta implementaci&oacute;n por default verifica que
	 * la respuesta devuelta por SAP sea del tipo <code>String</code> y 
	 * que alguna de las siguientes ejecuciones sea verdadera:
	 * <ul>
	 * <li>SAPResponseUtils.isSuccess(respuesta)
	 * <li>SAPResponseUtils.isWarning(respuesta)){
	 * </ul>
	 * <p>Las clases herederas de esta clase que devuelvan en 
	 * <code>respuesta</code> un objeto distinto a una cadena o requieran un 
	 * manejo m&aacute;s preciso, deber&aacute;n sobreescribir este 
	 * m&eacute;todo.  
	 * @return <code>true</code> si se cumplen las condiciones antes descritas, 
	 * <code>false</code> en cualquier otro caso.
	 * @throws UnsupportedOperationException Si el valor devuelto por SAp  
	 */
	protected boolean isOperacionExitosa() {
		LogManager.getLogger(FuncionECAC.class).debug("Respuesta en isOperacionExitosa(): " + getValorRespuesta());
		Object oResp = getValorRespuesta();
		if (oResp instanceof String) {
			String respuesta = (String) oResp;
			if (SAPResponseUtils.isSuccess(respuesta)
				|| SAPResponseUtils.isWarning(respuesta)
				|| SAPResponseUtils.isSuccessURL(respuesta)) {
				return true;
			} else {
				setErrorFromSAP(respuesta);
				return false;
			}
		} else {
			throw new UnsupportedOperationException(
				"[e-CAC:EXE-01] - La implementación padre para "
					+ "el manejo de respuestas SAP no puede darle tratamiento a una "
					+ "respuesta del tipo:"
					+ getValorRespuesta().getClass().toString()
					+ ". Necesita sobreescribir la funcion isRespuestaValida() " 
					+"- "+getPrefijoError());
		}
	}

	/**
	 * Actualiza los valores de los mensajes de usuario y desarrollador con 
	 * el que haya devuelto SAP.
	 * @param respuesta La respuesta devuelta por SAP.
	 */
	public void setErrorFromSAP(String respuesta) {
		String mensaje =
			"[SAP:"
				+ SAPResponseUtils.getResponseCode(respuesta)
				+ "] - "
				+ SAPResponseUtils.getMessage(respuesta);
		setMensajeErrorDesa(mensaje);
		setMensajeErrorUsuario(mensaje);
	}

	/**
	 * Decodifica los mensajes de usuario y desarrollador relacionados con la 
	 * excepci&oacute;n generada por el conector de SAP.
	 * @param jcoE La excepci&oacute;n lanzada por el conector SAP.
	 */
	public void decodificaMensajesExcepcion(JCO.Exception jcoE) {
		mensajeErrorUsuario = SAPExceptionHandler.decode(jcoE);
		mensajeErrorDesa = SAPExceptionHandler.technicalDecode(jcoE);
	}

	/**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code> el 
	 * cual no recibe ning&uacute;n par&aacute;metro. Este m&eacute;todo toma como
	 * valores para los par&aacute;metros la propiedad <code>parametros</code>
	 * y para lo conexi&oacute;n <code>null</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */
	public Object ejecutaFuncion(
		String baseConfig,
		String poolID,
		String user,
		String passwd)
		throws ECACException {
	    
	    validaUsuarioPassSAP(user, passwd, baseConfig+"-"+poolID);
	    
	    SAPLogonProperties props = new SAPLogonProperties(baseConfig);
		
		props.setEnv(poolID);
		props.setUser(user);
		props.setPasswd(passwd);
		
		return ejecutaFuncion(props);
	}

	/**
	 * Valida que el usuario y el password para la alta del pool SAP no sean 
	 * nulos.
     * @param user El usuario.
     * @param passwd El password.
     * @param idPool El identificador del pool. Solamente se utiliza para 
     * enviarlo en el mensaje de la excepci&oacute;n.
     * @throws ECACException Si <code>usuario</code> o <code>passwd</code> 
     * son <code>null</code> 
     */
    public void validaUsuarioPassSAP(String user, String passwd, String idPool) 
    throws ECACException {
        if( user == null ){
	        throw new ECACException("[SAP:ACC-01] - No se tiene configurado " +
	        		"el usuario SAP para el pool "+idPool+". Comuníquese con el " +
	        		"<a href='"+Settings.ADMON_EMAIL+"'>administrador</a> del " +
	        		"sistema.", ECACException.PARAMETRO_NULL_ERROR_CODE);
	    }
	    
	    if( passwd == null ){
	        throw new ECACException("[SAP:ACC-01] - No se tiene configurado " +
	        		"el password SAP para el pool "+idPool+". Comuníquese con el " +
	        		"<a href='"+Settings.ADMON_EMAIL+"'>administrador</a> del " +
	        		"sistema.", ECACException.PARAMETRO_NULL_ERROR_CODE);
	    }
    }

    /**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code> el 
	 * cual recibe solamente la conexi&oacute;n. Este m&eacute;todo toma como
	 * valores para los par&aacute;metros la propiedad <code>parametros</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */
	public Object ejecutaFuncion(
		Connection con,
		String baseConfig,
		String poolID,
		String user,
		String passwd)
		throws ECACException {
		log.debug("El poolID es:"+poolID+" base:"+baseConfig);
		
		validaUsuarioPassSAP(user, passwd, baseConfig+"-"+poolID);
		
		SAPLogonProperties props = new SAPLogonProperties(baseConfig);
		
		props.setEnv(poolID);
		props.setPasswd(passwd);
		props.setUser(user);
		
		return ejecutaFuncion(con, props);
	}

	/**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code>. 
	 * Este m&eacute;todo toma como valores para los par&aacute;metros la 
	 * propiedad <code>parametros</code>, para lo conexi&oacute;n 
	 * <code>null</code> y toma los datos de conex&oacute;n a SAP configurados
	 * para el ambiente <code>idAmbiente</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @param idAmbiente El identificador de ambiente a partir de cual se 
	 * tomar&aacute; la configuraci&oacute;n de accesso a SAP.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */	
	public Object ejecutaFuncion(String idAmbiente) throws ECACException {
		SAPLogonProperties props = new SAPLogonProperties(idAmbiente);
		validaUsuarioPassSAP(props.getUser(), props.getPasswd(), idAmbiente);
		
		return ejecutaFuncion(props);
	}
	
	/**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code>. 
	 * Este m&eacute;todo toma como valores para los par&aacute;metros la 
	 * propiedad <code>parametros</code>, para lo conexi&oacute;n 
	 * <code>null</code> y toma los datos de conex&oacute;n a SAP configurados
	 * para el ambiente <code>idAmbiente</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @param con La conexi&oacute;n a la base de datos.
	 * @param idAmbiente El identificador del ambiente para carga de 
	 * configuraci&oacute;n de la conexi&oacute;n SAP.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */
	public Object ejecutaFuncion(Connection con, String idAmbiente) 
	throws ECACException {
		SAPLogonProperties props = new SAPLogonProperties(idAmbiente);
		
		validaUsuarioPassSAP(props.getUser(), props.getPasswd(), idAmbiente);
		return ejecutaFuncion(con, props);
	}
	
	/**
	 * M&eacute;todo de conveniencia de la funci&oacute;n 
	 * <code>ejecutaFuncion(java.util.List, java.sql.Connection con)</code>. 
	 * Este m&eacute;todo toma como valores para los par&aacute;metros la 
	 * propiedad <code>parametros</code>, para lo conexi&oacute;n 
	 * <code>null</code> y toma los datos de conex&oacute;n a SAP configurados
	 * con <code>props</code>. 
	 * @see #ejecutaFuncion(List, Connection)
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>, 
	 * <code>null</code> si alg&uacute;n error ocurre.
	 * @param props Los datos de acceso para establecer la conexi&oacute;n 
	 * a SAP.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP, o bien no se encuentran datos que correspondan con los
	 * par&aacute;metros deseados.	 
	 */	
	private Object ejecutaFuncion(SAPLogonProperties props) throws ECACException{
	    return ejecutaFuncion(null, props);		
	}
	
	/**
	 * Ejecuta el proceso general de ejecuci&oacute;n de la funci&oacute;n 
	 * asignada a esta clase. En este proceso se involucra el m&eacute;todo 
	 * <code>procesaDatosSAP</code>, el cual se encarga dar tratamiento a los
	 * resultados devueltos por la interfaz SAP que se est&aacute; desarrollando.
	 * @param con La conexi&oacute;n a la base de datos. Este par&aacute;metro
	 * puede tener el valor <code>null</code> si no se acceder&aacute;n datos
	 * dentro de la base de datos durante la carga de los objetos.
	 * @param props La configuraci&oacute;n de acceso al servidor SAP.
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP.
	 */
	private Object ejecutaFuncion(Connection con, SAPLogonProperties props)
	throws ECACException{
		log.debug("Los parametros recibidos son:" + getParametros().toString());
		Object resultado = null;
		Object respuesta = null;

		try {
			if (execute(props)) {
				respuesta = getValorRespuesta();

				log.debug("La respuesta que obtuve es:" + respuesta);
				if (!isOperacionExitosa()) {
					throw new ECACException(
						"[e-CAC:SAP-01] - Datos incorrectos al ejecutar en "
							+ "SAP: "
							+ getValorRespuesta(),
						ECACException.SAP_DATA_ERROR_CODE,
						getMensajeErrorUsuario());
				}

				resultado = procesaDatosSAP(con);

			} else {
				mensajeErrorUsuario =
					"[e-CAC:SAP-02] - No se  ha podido ejecutar la función "
						+ getFuncion()
						+ " en SAP.";
				throw new ECACException(
					mensajeErrorUsuario,
					ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
					mensajeErrorUsuario);
			}
		} catch (JCO.Exception jcoE) {
			decodificaMensajesExcepcion(jcoE);
			if (jcoE.getGroup()!=JCO.Exception.JCO_ERROR_COMMUNICATION){
				log.debug(
					"Error durante la ejecucion de la función "
						+ this.getFuncion()
						+ ", los parametros ingresados son:"
						+ getParametros().toString(),
					jcoE);
			}else{
				log.debug(
						"Error "+jcoE.getMessage()+ " durante la ejecucion de la función "
							+ this.getFuncion()
							+ ", los parametros ingresados son:"
							+ getParametros().toString());
			}
			log.debug(">> JCOExeption: "+jcoE.getMessage());
			throw new ECACException(
				jcoE,
				ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
				getMensajeErrorUsuario());
		} catch (NullPointerException npe) {
			this.mensajeErrorDesa = npe.getMessage();
			this.mensajeErrorUsuario =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación "
					+ "con el sistema SAP. Inténtelo nuevamente.";
			this.mensajeSAP =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación con el "
					+ "sistema SAP. Inténtelo nuevamente.";
			log.debug(">> NullPointerException: "+npe.getMessage());
			throw new ECACException(
				npe,
				ECACException.PARAMETRO_NULL_ERROR_CODE,
				this.mensajeErrorUsuario);
		} catch (Exception e) {
			log.debug(">> Exception: "+e.getMessage());
			throw new ECACException(
					e,
					ECACException.PARAMETRO_NULL_ERROR_CODE,
					""+e.getMessage());
		} 

		return resultado;
	}
	
	/**
	 * Construye las observaciones a mandar al sistema SAP eliminando los
	 * saltos de l&iacute;nea y tabuladores enviados por espacios en blanco.
	 * Esta sustituci&oacute;n es muy importante debido a que hace fallar los 
	 * procesos de carga de SAP.
	 * @param observaciones La cadena de observaciones.
	 * @return las observaciones a mandar al sistema SAP eliminando los 
	 * saltos de l&iacute;nea y tabuladores enviados por espacios en blanco.
	 */
	public static String buildObservacionesSAP(String observaciones){
		LogManager.getLogger(FuncionECAC.class).debug("Recibi como texto:"+observaciones);
		
		if( StringUtils.isEmpty(observaciones) ){
			LogManager.getLogger(FuncionECAC.class).debug("Comentario vacio... se devuelve cadena vacia");
			return "";
		}else{
			// \u0009 el es tabulat "\t"
			String observacionesSAP = observaciones.replaceAll("\\t", " ");
			observacionesSAP = observacionesSAP.replaceAll("\\r\\n", " ");
			observacionesSAP = observacionesSAP.replaceAll("\\n", " ");
			observacionesSAP = observacionesSAP.replaceAll("\\r", " ");
		
			LogManager.getLogger(FuncionECAC.class).debug("Obtuve sustituyendo:"+observacionesSAP);
			return observacionesSAP;
		}
	}
	
	/**
	 * Construye el importe redondeado a cuatro posiciones dado el importe devuelto
	 * por la interfaz en SAP. Este m&eacute;todo reconoce la cadena 
	 * &quote;NO_EXISTE&quote; o cadenas terminadas en - como valores 
	 * <code>null</code> para el resultado.
	 * @param importe La cadena que indica el importe.
	 * @return Si la cadena es igual a &quote;NO_EXISTE&quote; o termina con 
	 * &quote;-&quote; devuelve <code>null</code>, el importe como un 
	 * <code>BigDecimal</code> redondeado a cuatro posiciones utilizando 
	 * <code>BigDecimal.ROUND_HALF_UP</code>.
	 */
	public BigDecimal buildImporteSAP(String importe){
		log.debug("Recibiendo como importe:"+importe);
		if( importe == null ){
			return null;
		}else if( importe.trim().equals("NO_EXISTE") || 
				  importe.trim().endsWith("-") ){
				return null;
		}
		
		BigDecimal asBD = new BigDecimal(importe.trim());
		
		asBD= asBD.setScale(4, BigDecimal.ROUND_HALF_UP);
		return asBD;
	}	
    
    
    /**
   * Obtiene la cantidad a partir de una cadena.
   * @param string La cadena a convertir.
   * @return El valor resultado de la conversi&oacute;n, <code>0</code>
   * si la cadena no viene en formato v&aacute;lido.
   */
  public static int buildCantidad(String string) {
      int cantidad = 0;
      
      // cadena vacia o null, se devuelve cero
      if( StringUtils.isEmpty(string) ){
          return cantidad;
      }
      
      // alguna cadena, se intenta convertir
      // se quitan los caracteres posteriores al primer punto decimal
      int posPoint = string.indexOf(".");
      if( posPoint < 0 ){
          posPoint = string.length();
      }
      
      String clean = string.substring(0, posPoint);
      try{
          cantidad = Integer.parseInt(clean);
      }catch(NumberFormatException nfe){
          LogManager.getLogger(FuncionECAC.class).warn("No se ha podido " +
                  "convertir "+string+" a entero. Regresando cero");
      }
      return cantidad;
  }
  
  
  /**
	 * Ejecuta el proceso general de ejecuci&oacute;n de la funci&oacute;n 
	 * asignada a esta clase, si existe algun error SAP devuelve una tabla de errores.
	 * En este proceso se involucra el m&eacute;todo 
	 * <code>procesaDatosSAP</code>, el cual se encarga dar tratamiento a los
	 * resultados devueltos por la interfaz SAP que se est&aacute; desarrollando.
	 * @param con La conexi&oacute;n a la base de datos. Este par&aacute;metro
	 * puede tener el valor <code>null</code> si no se acceder&aacute;n datos
	 * dentro de la base de datos durante la carga de los objetos.
	 * @param props La configuraci&oacute;n de acceso al servidor SAP.
	 * @return El objeto devuelto por <code>procesaDatosSAP</code>.
	 * @throws ECACException Si ocurre alg&uacute;n error accediendo a los datos
	 * registrados en SAP.
	 */
	private Object ejecutaFuncionSAP(Connection con, SAPLogonProperties props)
	throws ECACException{
		log.debug("Los parametros recibidos son:" + getParametros().toString());
		Object resultado = null;
		Object respuesta = null;
		DatosDocumentoSAP datosSAP = new DatosDocumentoSAP();
		//Map session = ActionContext.getContext().getSession();
		
		
		try {
			List<DatosDocumentoSAP> listaErrores = new ArrayList<DatosDocumentoSAP>();
			if (execute(props)) {
				respuesta = getValorRespuesta();

				log.debug("La respuesta que obtuve es:" + respuesta);
				
				if (!isOperacionExitosa2()) {
					/*if(session.get("erroresSAP")!=null){
						listaErrores = (List<DatosDocumentoSAP>) session.get("erroresSAP");
						session.remove("erroresSAP");
					}*/
					
					JCO.Table errores = getTable("TO_ERROR");
					for(int i = 0; i<errores.getNumRows();i++){
						errores.setRow(i);
						datosSAP.setCveInfor(errores.getString("CVE_INFOR"));
						datosSAP.setError(errores.getString("TXT_ERROR")+", realizar en SAP movimiento manuamente.");
						listaErrores.add(datosSAP);
					}
					
					/*if(!listaErrores.isEmpty())
						session.put("erroresSAP",listaErrores);*/
				}
				else{
				resultado = procesaDatosSAP(con);
				}

			} else {
				mensajeErrorUsuario =
					"[e-CAC:SAP-02] - No se  ha podido ejecutar la función "
						+ getFuncion()
						+ " en SAP.";
				datosSAP.setError("[e-CAC:SAP-02] - No se  ha podido ejecutar la función "
						+ getFuncion()
						+ " en SAP.");
				listaErrores.add(datosSAP);
				//session.put("erroresSAP",listaErrores);
				throw new ECACException(
					mensajeErrorUsuario,
					ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
					mensajeErrorUsuario);
			}
		} catch (JCO.Exception jcoE) {
			List<DatosDocumentoSAP> listaErrores = new ArrayList<DatosDocumentoSAP>();
			decodificaMensajesExcepcion(jcoE);
			if (jcoE.getGroup()!=JCO.Exception.JCO_ERROR_COMMUNICATION){
				log.error(
					"Error durante la ejecucion de la función "
						+ this.getFuncion()
						+ ", los parametros ingresados son: "
						+ getParametros().toString(),
					jcoE);
				mensajeErrorUsuario="SAP-Error: " + jcoE.getMessage();
				datosSAP.setError("SAP-Error: " + jcoE.getMessage());
				listaErrores.add(datosSAP);
				//session.put("erroresSAP",listaErrores);
			}else{
				log.error(
						"Error "+jcoE.getMessage()+ " durante la ejecucion de la función "
							+ this.getFuncion()
							+ ", los parametros ingresados son:"
							+ getParametros().toString());
				mensajeErrorUsuario="Error durante la ejecucion de la función ";
				datosSAP.setError("Error durante la ejecucion de la función "
						+ this.getFuncion()
						+ ", los parametros ingresados son:"
						+ getParametros().toString());
				listaErrores.add(datosSAP);
				//session.put("erroresSAP",listaErrores);
			}

			throw new ECACException(
				jcoE,
				ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
				getMensajeErrorUsuario());
		} catch (NullPointerException npe) {
			List<DatosDocumentoSAP> listaErrores = new ArrayList<DatosDocumentoSAP>();
			this.mensajeErrorDesa = npe.getMessage();
			this.mensajeErrorUsuario =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación "
					+ "con el sistema SAP. Inténtelo nuevamente.";
			this.mensajeSAP =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación con el "
					+ "sistema SAP. Inténtelo nuevamente.";
			datosSAP.setError("[e-CAC:SAP-03] - No se ha podido ejecutar la operación "
					+ "con el sistema SAP. Inténtelo nuevamente.");
			listaErrores.add(datosSAP);
			//session.put("erroresSAP",listaErrores);
			throw new ECACException(
				npe,
				ECACException.PARAMETRO_NULL_ERROR_CODE,
				this.mensajeErrorUsuario);
		}

		return resultado;
	}
	
	public Object ejecutaFuncionSAP(String idAmbiente) throws ECACException {
		SAPLogonProperties props = new SAPLogonProperties(idAmbiente);
		
		validaUsuarioPassSAP(props.getUser(), props.getPasswd(), idAmbiente);
		
		return ejecutaFuncionSAP(props);
	}
	
	private Object ejecutaFuncionSAP(SAPLogonProperties props) throws ECACException{
	    return ejecutaFuncionSAP(null, props);		
	}
	
	public Object ejecutaMantenimientoSeries(String idAmbiente) throws ECACException {
		SAPLogonProperties props = new SAPLogonProperties(idAmbiente);
		
		validaUsuarioPassSAP(props.getUser(), props.getPasswd(), idAmbiente);
		
		return ejecutaMantenimientoseries(props);
	}
	
	
	private Object ejecutaMantenimientoseries(SAPLogonProperties props) throws ECACException{
	    return ejecutaMantenimientoSeries(null, props);		
	}
	
	
	private Object ejecutaMantenimientoSeries(Connection con, SAPLogonProperties props)
	throws ECACException{
		log.debug("Los parametros recibidos son:" + getParametros().toString());
		Object resultado = null;
		Object respuesta = null;

		try {
			if (execute(props)) {
				respuesta = getValorRespuesta();

				log.debug("La respuesta que obtuve es:" + respuesta);
				if (!isOperacionExitosa2()) {
					JCO.Table res = getTable("TO_SER");
					List<DatosDocumentoSAP> listaErrores = new ArrayList<DatosDocumentoSAP>();
					DatosDocumentoSAP datosSAP = new DatosDocumentoSAP();
					// Map session = ActionContext.getContext().getSession();
					 for(int i = 0; i<res.getNumRows();i++){
							res.setRow(i);
							datosSAP.setCveInfor(res.getString("CVE_INFOR"));
							datosSAP.setError(res.getString("TXT_RESPUESTA"));
							datosSAP.setRespuesta(res.getString("TXT_RESPUESTA"));
							listaErrores.add(datosSAP);
						}
						//session.put("erroresSAP",listaErrores);
					
					throw new ECACException(
						"[e-CAC:SAP-01] - Datos incorrectos al ejecutar en "
							+ "SAP: "
							+ getValorRespuesta(),
						ECACException.SAP_DATA_ERROR_CODE,
						getMensajeErrorUsuario());
				}

				resultado = procesaDatosSAP(con);

			} else {
				mensajeErrorUsuario =
					"[e-CAC:SAP-02] - No se  ha podido ejecutar la función "
						+ getFuncion()
						+ " en SAP.";
				throw new ECACException(
					mensajeErrorUsuario,
					ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
					mensajeErrorUsuario);
			}
		} catch (JCO.Exception jcoE) {
			decodificaMensajesExcepcion(jcoE);
			if (jcoE.getGroup()!=JCO.Exception.JCO_ERROR_COMMUNICATION){
				log.error(
					"Error durante la ejecucion de la función "
						+ this.getFuncion()
						+ ", los parametros ingresados son:"
						+ getParametros().toString(),
					jcoE);
			}else{
				log.error(
						"Error "+jcoE.getMessage()+ " durante la ejecucion de la función "
							+ this.getFuncion()
							+ ", los parametros ingresados son:"
							+ getParametros().toString());
			}

			throw new ECACException(
				jcoE,
				ECACException.SAP_JAVA_CONNECTOR_ERROR_CODE,
				getMensajeErrorUsuario());
		} catch (NullPointerException npe) {
			this.mensajeErrorDesa = npe.getMessage();
			this.mensajeErrorUsuario =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación "
					+ "con el sistema SAP. Inténtelo nuevamente.";
			this.mensajeSAP =
				"[e-CAC:SAP-03] - No se ha podido ejecutar la operación con el "
					+ "sistema SAP. Inténtelo nuevamente.";

			throw new ECACException(
				npe,
				ECACException.PARAMETRO_NULL_ERROR_CODE,
				this.mensajeErrorUsuario);
		}

		return resultado;
	}
	
	protected boolean isOperacionExitosa2() {
		LogManager.getLogger(FuncionECAC.class).debug("Respuesta en isOperacionExitosa(): " + getValorRespuesta());
		Object oResp = getValorRespuesta();
		if (oResp instanceof String) {
			String respuesta = (String) oResp;
			if (respuesta.startsWith("S")
				|| respuesta.startsWith("s")) {
				return true;
			} else {
				setErrorFromSAP(respuesta);
				return false;
			}
		} else {
			throw new UnsupportedOperationException(
				"[e-CAC:EXE-01] - La implementación padre para "
					+ "el manejo de respuestas SAP no puede darle tratamiento a una "
					+ "respuesta del tipo:"
					+ getValorRespuesta().getClass().toString()
					+ ". Necesita sobreescribir la funcion isRespuestaValida() " 
					+"- "+getPrefijoError());
		}
	}

  
  
}