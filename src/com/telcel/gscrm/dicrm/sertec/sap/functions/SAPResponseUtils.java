/*
 * e-CAC
 * Creado el Mar 8, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import org.apache.commons.lang.StringUtils;

/**
 * Conjunto de utiler&iacute;as para el manejo de la respuesta gen&eacute;rica. 
 * Esta clase puede manejar la respuesta devuelta por SAP en el siguiente 
 * formato:
 * <center> <i>EN-MENSAJE</i> </center>
 * <p> donde <i>E</i> indica el tipo de error o mensaje de &eacute;xito, y 
 * <i>MENSAJE</i> la respuesta asociada. 
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class SAPResponseUtils {
	
	/**
	 * Separador del c&oacute;digo de respuesta. En este caso la cadena
	 * "-"
	 */
	public static String  DEFAULT_CODE_SEPARATOR  = "-";
	
	/**
	 * Separador de los datos regresados por SAP. En este caso la cadena
	 * "|"
	 */
	public static String  DEFAULT_DATA_SEPARATOR  = "|";
	
	
	/**
	 * Determina si el mensaje devuelto por SAP es del tipo <code>warning</code>.
	 * @param response La respuesta retornada por SAP.
	 * @return <code>true</code> si el mensaje es del tipo advertencia, 
	 * <code>false</code> en cualquier otro caso.
	 */
	public static boolean isWarning(String response){
		return response.startsWith("W") || response.startsWith("w");
	}

	/**
	 * Determina si el mensaje devuelto por SAP es del tipo <code>error</code>.
	 * @param response La respuesta retornada por SAP.
	 * @return <code>true</code> si el mensaje es del tipo error, 
	 * <code>false</code> en cualquier otro caso.
	 */
	public static boolean isError(String response){
		return response.startsWith("E") || response.startsWith("e");
	}
	
	/**
	 * Determina si el mensaje devuelto por SAP es de &eacute;xito.
	 * @param response La respuesta retornada por SAP.
	 * @return <code>true</code> si el mensaje es de &eacute;xito,  
	 * <code>false</code> en cualquier otro caso.
	 */
	public static boolean isSuccess(String response){
		return response.startsWith("S1") || response.startsWith("s1"); 		
	}
	
	/**
	 * Obtiene el mensaje de respuesta devuelto por SAP.
	 * @param response La respuesta retornada por SAP.
	 * @return La descripci&oacute;n asociada al c&oacute;digo de respuesta
	 * devuelto por SAP.
	 */
	public static String getMessage(String response){
		return StringUtils.right(response, 
		response.length()-response.indexOf(DEFAULT_CODE_SEPARATOR)-1).trim();		
	}
	
	/**
	 * Determina si el mensaje devuelto por SAP en la llamada 
	 * a la funcionde URL_REIMPRESION es de &eacute;xito.
	 * @param response La respuesta retornada por SAP.
	 * @return <code>true</code> si el mensaje es de &eacute;xito,  
	 * <code>false</code> en cualquier otro caso.
	 */
	public static boolean isSuccessURL(String response){
		return response.startsWith("S-URL") || response.startsWith("s-URL"); 		
	}
	
	/**
	 * Obtiene el c&oacute;digo de mensaje devuelto por SAP, utilizando para 
	 * obtenerlo el separador del c&oacute;digo de respuesta por default 
	 * <code>DEFAULT_CODE_SEPARATOR</code>.
	 * @param La respuesta devuelta por SAP.
	 * @return El c&oacute;digo de respuesta.
	 */
	public static String getResponseCode(String response){
		return StringUtils.left(response, 
		response.indexOf(DEFAULT_CODE_SEPARATOR)).trim();
	}
}