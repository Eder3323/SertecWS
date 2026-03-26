/*
 * e-cac
 * Creado el Apr 8, 2005 por Alfredo Ledezma Mel&eacute;ndez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.excepciones;


/**
 * Representa una excepci&oacute;n generada durante la ejecuci&oacute;n de 
 * alg&uacute;n componente dentro del <code>e-CAC</code>. Este tipo de 
 * excepci&oacute;n, adem&aacute;s de contener las propiedades y m&eacute;todos 
 * definidos por la clase <code>Exception</code> contiene un c&oacute;digo de 
 * error as&iacutel; como el mensaje asociado al mismo. Se tienen  
 * los equivalentes a los constructores definidos por <code>Exception</code>, 
 * incluyendo como par&aacute;metros las propiedades anteriormente mencionadas. 
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class ECACException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5071349231519952103L;

	/**
	 * Identifica excepciones causadas por alg&uacute;n error durante la 
	 * ejecuci&oacute;n del RFC
	 */
	public static final int SAP_JAVA_CONNECTOR_ERROR_CODE = 1;

	/**
	 * Identifica excepciones causadas por alg&uacute;n error durante la 
	 * lecto/escritura de la base de datos.
	 */
	public static final int DB_ERROR_CODE = 2;

	/**
	 * Identifica excepciones causadas por alg&uacute;n error en los datos devueltos
	 * por SAP.
	 */
	public static final int SAP_DATA_ERROR_CODE = 3;

	/**
	 * Identifica excepciones causadas por valores incorrectos en los 
	 * par&aacute;metros enviados a alguna funci&oacute;n.
	 */
	public static final int PARAMETER_BINDING_ERROR_CODE = 4;

	/**
	 * Agrupa excepciones causadas por que alg&uacute;n parámetro viene en nulo 
	 */
	public static final int PARAMETRO_NULL_ERROR_CODE = 5;

	/**
	 * Identifica excepciones causadas por alg&uacute;n error durante la 
	 * lecto/escritura a la salida estandar o al sistema de archivos.
	 */
	public static final int IO_ERROR_CODE = 6;

	/**
	 * Agrupa excepciones de interface identificación de teléfono.
	 */
	public static final int INTERFASE_IDENTIFICA_TEL_ERROR_CODE = 7;

	/**
	 * Agrupa excepciones de interface switch de tdma en prepago
	 */
	public static final int INTERFASE_SWITCH_PRE_TDMA_ERROR_CODE = 8;

	/**
	 * Agrupa excepciones de interface switch de iccid en prepago
	 */
	public static final int INTERFASE_SWITCH_PRE_ICCID_ERROR_CODE = 9;

	/**
	 * Agrupa excepciones de interface switch de imei en prepago.
	 */
	public static final int INTERFASE_SWITCH_PRE_IMEI_ERROR_CODE = 10;
	
	/**
	 * Agrupa excepciones de interface switch de imei en prepago.
	 */
	public static final int INTERFASE_SWITCH_POST_IMEI_ICCID_ERROR_CODE = 11;
		
	/**
	 * Agrupa excepciones de interface switch de imei en prepago.
	 */
	public static final int INTERFASE_SWITCH_POST_TDMA_ERROR_CODE = 12;
	
	/**
	 * Agrupa excepciones de parseo de respuesta mqseries switch prepago
	 */
	public static final int INTERFASE_PARSEO_SWITCH_PRE_ERROR_CODE = 13;
		
	/**
	 * Agrupa excepciones de interface switch de al consultar al switch
	 */
	public static final int INTERFASE_SWITCH_CONSULTA = 14;
	
	/**
	 * Agrupa excepciones de interface switch de al consultar al switch
	 */
	public static final int INTERFASE_ACTIVACION = 15;
	
	/**
	 * Agrupa excepciones de seguridad de la aplicaci&oacute;n.
	 */
	public static final int SECURITY_VIOLATION_ERROR_CODE = 16;

	/**
	 * Agrupa excepciones de la asignacion de series
	 */
	public static final int ERROR_SERIES = 17;

	/**
	 * Agrupa excepciones de la consultas de informacion de la línea.
	 */
	public static final int ERROR_CONSULTAS = 18;
	
	/**
	 * Agrupa excepciones relacionadas con deshabilitar el acceso a SAP.
	 */
	public static final int SAP_DISABLED_ERROR_CODE = 19;
			
	/** 
	 * Indica que el servicio de MQ no respondió adecuadamente
	 */
	public static final int INTERFASE_SWITCH_PRE_NOT_AVAILABLE_ERROR_CODE = 20;
	
	/**
	 * La excepción indica que la activación aún no está lista pero no hay error
	 */
	public static final int INTERFASE_ACTIVACION_PENDIENTE = 21;
	
	/** 
	 * Indica que el servicio de SWITCH POSTPAGO marco un error
	 */
	public static final int INTERFASE_SWITCH_POST_ERROR_CODE = 22;
	
	/**
	 * Indica algun error en el servicio de Circulo Azul.
	 */
	public static final int WEB_SERVICE_CIRCULO_AZUL = 23;
			
	/** 
	 * Indica que el servicio de MQ no respondió adecuadamente
	 */
	public static final int INTERFASE_SWITCH_PRE_ESN_PENDIENTE_A_CONSULTA = 24;
	
	/**
	 * La excepción indica que el recurso no est&aacute; disponible
	 */
	public static final int NOT_AVALAIBLE_RESOURCE_CODE = 25;
	
	/**
	 * La excepción indica que hubo un error al hacer un parsing
	 */
	public static final int PARSE_ERROR_CODE = 26;
    
    /**
     * Indica algun error en el servicio de Prepago.
     */
    public static final int WEB_SERVICE_PREPAGO = 27;
	
	/**
	 * La excepción indica que el recurso no est&aacute; disponible
	 */
	public static final int ERROR_WEB_SERVICE_INVOKE_SOAP = 28;
	
	/**
	 * La excepción indica que el recurso no est&aacute; disponible
	 */
	public static final int WEB_SERVICE_INSERTA_COMENTARIOS = 29;
	
	/**
	 * La excepción indica que ocurrio un error en la generación de factura a SAP
	 */
	public static final int ERROR_GENERACION_FACTURA_SAP = 30;
	
	/**
	 * La excepción indica que para el material(es) no se tienen existencias.
	 */
	public static final int STOCK_UNAVAILABLE_MATERIAL_ERROR_CODE = 31;
	
	/**
	 * La excepción indice que ocurrio un error en el servicio de Java MQ para el envío de mensajería JMS.
	 */
	public static final int ERROR_JMS_SERVICE = 32;
	
	/**
	 * El c&oacute;digo de error asociado a esta excepci&oacute;n.
	 */
	private int codigoError;

	/**
	 * El mensaje que ser&aacute; mostrado al usuario.
	 */
	private String mensajeUsuario;

	/**
	 * Construye una excepci&oacute; e-CAC con los valores de <code>message</code> 
	 * y <code>mensajeUsuario</code> en <code>null</code>
	 */
	public ECACException() {
	}

	/**
	 * Construye una excepci&oacute; e-CAC  dados los valores para el mensaje 
	 * del usuario y el c&oacute;digo de error.
	 * @param mensajeUsuario El mensaje a mostrar al usuario.
	 * @param codigoError El c&oacute;digo de error.
	 */
	public ECACException(String mensajeUsuario, int codigoError) {
		super(mensajeUsuario);
		this.mensajeUsuario = mensajeUsuario;
		this.codigoError = codigoError;
	}

	/**
	  * Construye una excepci&oacute; e-CAC  dados los valores para el mensaje de 
	  * la excepci&oacute;n (<code>message</code>), la excepci&oacute;n que
	  * est&aacute; causando esta, as&iacute; como el c&oacute;digo de error y 
	  * el mensaje a mostrar al usuario  
	  * @param message El mensaje de la excepci&oacute;n.
	  * @param cause La causa de esta excepci&oacute;n.
	  * @param codigoError El c&oacute;digo de error.
	  * @param mensajeUsuario El mensaje a mostrar al usuario.
	  */
	public ECACException(
		String message,
		Throwable cause,
		int codigoError,
		String mensajeUsuario) {
		super(message, cause);
		this.mensajeUsuario = mensajeUsuario;
		this.codigoError = codigoError;

	}

	/**
	 * Construye una excepci&oacute;n e-CAC dados la excepci&oacute;n causante 
	 * de esta, el c&oacute;digo de error y el mensaje a mostrar al usuario.
	 * @param cause La causa de esta excepci&oacute;n.
	 * @param codigoError El c&oacute;digo de error.
	 * @param mensajeUsuario El mensaje a mostrar al usuario.
	 */
	public ECACException(
		Throwable cause,
		int codigoError,
		String mensajeUsuario) {
		super(cause);
		this.mensajeUsuario = mensajeUsuario;
		this.codigoError = codigoError;
	}

	/**
	 * Construye una excepci&oacute;n e-CAC dados los valores para el mensaje de
	 * la excepci&oacute;n (<code>message</code>), el c&oacute;digo de error y 
	 * el mensaje a mostrar al usuario.
	 * @param message El mensaje de la excepci&oacute;n.
	 * @param codigoError El c&oacute;digo de error.
	 * @param mensajeUsuario El mensaje a mostrar al usuario.
	 */
	public ECACException(
		String message,
		int codigoError,
		String mensajeUsuario) {
		super(message);
		this.mensajeUsuario = mensajeUsuario;
		this.codigoError = codigoError;
	}

	/**
	 * Obtiene el c&oacute;digo de error.
	 * @return El c&oacute;digo de error.
	 */
	public int getCodigoError() {
		return codigoError;
	}

	/**
	 * Obtiene el mensaje a mostrar al usuario.
	 * @return El mensaje a mostrar al usuario.
	 */
	public String getMensajeUsuario() {
		return mensajeUsuario;
	}

	/**
	 * Actualiza el valor del c&oacute;digo de error.
	 * @param i El nuevo valor del c&oacute;digo de error.
	 */
	public void setCodigoError(int i) {
		codigoError = i;
	}

	/**
	 * Actualiza el valor del mensaje de usuario.
	 * @param string El nuevo valor para el mensaje de usuario.
	 */
	public void setMensajeUsuario(String string) {
		mensajeUsuario = string;
	}
}
