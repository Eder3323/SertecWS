package com.telcel.gscrm.dicrm.sertec.excepciones;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

/**
 * Clase que implmementa los metodos necesarios para la conexion a al BD
 * @author EX9299
 * @version 1.0
 * @since 30/Ag/2007
 */

@SuppressWarnings("serial")
public class KioskoException extends Exception {
    
    /**Variable del logger*/    
    Logger logger = LogManager.getLogger(this.getClass());
    
    /**
     * El mensaje que sera mostrado al usuario.
     */
    private String mensajeUsuario;
    
    /**
     * El mensaje que sera mostrado al usuario.
     */
    private int codigoError;
    
    /**
     * Message
     */
    
    private String message;
    
    /**
     * Identifica excepciones causadas por alg&uacute;n error durante la 
     * lecto/escritura de la base de datos.
     */
    public static final int DB_ERROR_CODE = 2;
    
    /**
     * Construye una excepci&oacute;n e-CAC dados la excepci&oacute;n causante 
     * de esta, el c&oacute;digo de error y el mensaje a mostrar al usuario.
     * @param cause La causa de esta excepci&oacute;n.
     * @param codigoError El c&oacute;digo de error.
     * @param mensajeUsuario El mensaje a mostrar al usuario.
     */
    
    public KioskoException(
        Throwable cause,
        int codigoError,
        String mensajeUsuario) {
        super(cause);
        this.message = cause.getMessage();
        this.mensajeUsuario = mensajeUsuario;
        this.codigoError = codigoError;
    }

    
    /**
     * Construye una excepci&oacute; e-CAC  dados los valores para el mensaje 
     * del usuario y el c&oacute;digo de error.
     * @param mensajeUsuario El mensaje a mostrar al usuario.
     * @param codigoError El c&oacute;digo de error.
     */
    public KioskoException(String mensajeUsuario, int codigoError) {
        super(mensajeUsuario);
        this.mensajeUsuario = mensajeUsuario;
        this.codigoError = codigoError;
    }
    
    /**
     * @param codigoError2 codigo del error
     * @param mensajeUsuario2 mensaje al usuario
     * @param message2 mensaje al usuario
     */
    public KioskoException(int codigoError2, String mensajeUsuario2, String message2) {
        super(mensajeUsuario2);
        this.codigoError = codigoError2;
        this.message = message2;
    }


    /**
     * @return El valor del atributo codigoError.
     */
    public int getCodigoError() {
        return codigoError;
    }
    /**
     * @param codigoError El valor del atributo codigoError a establecer.
     */
    public void setCodigoError(int codigoError) {
        this.codigoError = codigoError;
    }
    /**
     * @return El valor del atributo mensajeUsuario.
     */
    public String getMensajeUsuario() {
        return mensajeUsuario;
    }
    /**
     * @param mensajeUsuario El valor del atributo mensajeUsuario a establecer.
     */
    public void setMensajeUsuario(String mensajeUsuario) {
        this.mensajeUsuario = mensajeUsuario;
    }
    /**
     * @return El valor del atributo message.
     */
    public String getMessage() {
        return message;
    }
    /**
     * @param message El valor del atributo message a establecer.
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
