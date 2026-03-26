/*
 * e-CAC
 * Creado el Feb 23, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import com.sap.mw.jco.*;
/**
 * Manejador de excepciones lanzadas por <code>JCo</code> (Java Connector). 
 * En esta clase se realiza un agrupamiento a mayor nivel con respecto al 
 * especificado en la clase <code>JCO.Exception</code>, incluy
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class SAPExceptionHandler {

    /**
     * Agrupa excepciones causadas por alg&uacute;n error durante la 
     * ejecuci&oacute;n del RFC
     */
    public static final int RFC_GROUP = 1;

    /**
     * Agrupa excepciones causadas por JCo
     */
    public static final int JCO_GROUP = 2;

    /**
    	* Agrupa excepciones causadas por p&eacute;rdida de comunicaci&oacute;n
    	*/
    public static final int COMMUNICATION_GROUP = 3;

    /**
     * Agrupa excepciones causadas por errores durante la autenticaci&oacute;n
     * de los datos de conexi&oacute;n con SAP.
     */
    public static final int LOGON_GROUP = 4;

    /**
     * Agrupa excepciones causadas por errores durante la inicializaci&oacute;n
     * del JCo.
     */
    public static final int JCO_INITIALIZATION_GROUP = 5;

    /**
     * Agrupa excepciones causadas por falta de recursos de JCo.
     */
    public static final int RESOURCE_GROUP = 6;

    /**
     * Agrupa excepciones no contempladas para el manejo.
     */
    public static final int UNKNOWN_GROUP = 7;

    /**
     * Obtiene el grupo de la excepci&oacute;n de acuerdo a los que se definen
     * en esta clase.
     * @param group El grupo regresado por el m&eacute;todo <code>JCO.Exception</code>
     * @return Alguno de los grupos definidos por esta clase.
     */
    public static int getHigherGroup(int group) {
        switch (group) {
            // primer grupo: excepciones relacionadas a la ejecucion del RFC
            case JCO.Exception.JCO_ERROR_FIELD_NOT_FOUND :
            case JCO.Exception.JCO_ERROR_APPLICATION_EXCEPTION :
            case JCO.Exception.JCO_ERROR_ABAP_EXCEPTION :
            case JCO.Exception.JCO_ERROR_ILLEGAL_TID :
            case JCO.Exception.JCO_ERROR_FUNCTION_NOT_FOUND :
            case JCO.Exception.JCO_ERROR_SYSTEM_FAILURE :
            case JCO.Exception.JCO_ERROR_ILLEGAL_ARGUMENT :
            case JCO.Exception.JCO_ERROR_CONCURRENT_CALL :
                return RFC_GROUP;

            // segundo grupo: excepciones relacionadas con JCO
            case JCO.Exception.JCO_ERROR_CONVERSION :
            case JCO.Exception.JCO_ERROR_INTERNAL :
            case JCO.Exception.JCO_ERROR_CANCELLED :
            case JCO.Exception.JCO_ERROR_NOT_SUPPORTED :
            case JCO.Exception.JCO_ERROR_PROGRAM :
            case JCO.Exception.JCO_ERROR_UNSUPPORTED_CODEPAGE :
            case JCO.Exception.JCO_ERROR_XML_PARSER :
                return JCO_GROUP;

            // tercer grupo: excepciones por fallas en la comunicacion
            case JCO.Exception.JCO_ERROR_NULL_HANDLE :
            case JCO.Exception.JCO_ERROR_COMMUNICATION :
            case JCO.Exception.JCO_ERROR_PROTOCOL :
            case JCO.Exception.JCO_ERROR_STATE_BUSY :
                return COMMUNICATION_GROUP;

            // cuarto grupo: excepcion por errores en los datos de autenticacion
            case JCO.Exception.JCO_ERROR_LOGON_FAILURE :
                return LOGON_GROUP;

            // quinto grupo: excepciones durante la carga del conector
            case JCO.Exception.JCO_ERROR_INITIALIZATION :
            case JCO.Exception.JCO_ERROR_SERVER_STARTUP :
                return JCO_INITIALIZATION_GROUP;

            // sexto grupo: excepcion indicando que no se tienen recursos JCO 
            case JCO.Exception.JCO_ERROR_RESOURCE :
                return RESOURCE_GROUP;

            default :
                return UNKNOWN_GROUP;
         }
    }
    
    /**
     * Decodifica el grupo de la excepci&oacute;n regresando un mensaje 
     * adecuado para ser mostrado al usuario.
     * @param exception La excepci&oacute;n lanzada durante el uso de 
     * <code>JCO</code>.
     * @return La leyenda a mostrar al usuario en caso de que se presente la
     * excepci&oacute;n.
     */
    public static String decode(JCO.Exception exception) {
        String mensajeError = "";

        int group = getHigherGroup(exception.getGroup());

        switch (group) {
            // primer grupo: excepciones relacionadas a la ejecucion del RFC
            case RFC_GROUP :
                mensajeError += "[SAP:CS-01] - Ha ocurrido un error al ejecutar " +
                		"la función en el sistema SAP remoto";
                break;

                // segundo grupo: excepciones relacionadas con JCO
            case JCO_GROUP :
                mensajeError += "[SAP:CS-02] - Ha ocurrido un error con el " +
                		"conector de SAP.";
                break;

                // tercer grupo: excepciones por fallas en la comunicacion
            case COMMUNICATION_GROUP :
                mensajeError += "[SAP:CS-03] - No se ha podido establecer " +
                		"comunicación con el sistema SAP.";
                break;

                // cuarto grupo: excepcion por errores en los datos de autenticacion
            case LOGON_GROUP :
                mensajeError
                    += "[SAP:CS-04] - No se ha podido autenticar en SAP.";
                break;

                // quinto grupo: excepciones durante la carga del conector
            case JCO_INITIALIZATION_GROUP :
                mensajeError
                    += "[SAP:CS-05] - Ha ocurrido un error durante la " +
                    		"inicialización del conector SAP.";
                break;

                // sexto grupo: excepcion indicando que no se tienen recursos JCO 
            case RESOURCE_GROUP :
                mensajeError
                    += "[SAP:CS-06] - Se han agotado los recursos disponibles " +
                    		"en SAP.";
                break;

                // error no identificable
            case UNKNOWN_GROUP :
            default :
                mensajeError += "[SAP:CS-07] - Error no clasificado. Código " +
                		"de error: " +
                	exception.getGroup()+" Descripción detallada: "
                    + exception.getMessage();
        }
        
		if (exception.getKey() != null) {
			mensajeError += " - "+exception.getKey() ;
		}

        return mensajeError;
    }

    /**
     * Obtiene el mensaje asociado a la excepci&oacute;n a un nivel m&aacute;s
     * t&eacute;cnico. Se incluye el mensaje resultado de <code>decode</code> 
     * y el resultado de ejecutar <code>toString</code> sobre la 
     * excepci&oacute;n.
     * @param exception La excepci&oacute;n que se desea reportar.
     * @return Una cadena con la descripci&oacute;n t&eacute;cnica de la 
     * excepci&oacute;n.
     */
    public static String technicalDecode(JCO.Exception exception) {
        return decode(exception) + "\n" + exception.getMessage();
    }
}
