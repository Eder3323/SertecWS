package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;

import com.telcel.gscrm.dicrm.sertec.db.Conexion;
import com.telcel.gscrm.dicrm.sertec.db.ConexionSIAP;
import com.telcel.gscrm.dicrm.sertec.excepciones.KioskoException;

/**
 * @author EX9299
 * @version 1.0
 * @since Aug 30, 2007
 */

public abstract class CommandService {
    
    /**
     * Mensaje que le da opciones al usuario para dar seguimiento al error.
     */
    private static final String OPCION_A_USUARIO = " Vuelva a intentarlo; Si el problema " +
        "persiste, favor de reportarlo a soporte.";
    
    /**
     * Mensaje para el usuario si hubo un error a la hora de consultar un registro de la BD.
     */
    protected static final String ERROR_CONEXION = "Error en la Base de Datos: No se ha podido " +
        "establecer comunicación con la BD." + OPCION_A_USUARIO;
    
    /**
     * Mensaje para el usuario si hubo un error a la hora de insertar un registro a la BD.
     */
    protected static final String ERROR_INSERTAR = "Se presentó un problema al insertar el " +
        "registro en la Base de Datos." + OPCION_A_USUARIO;

    /**
     * Mensaje para el usuario si hubo un error a la hora de actualizar un registro en la BD.
     */
    protected static final String ERROR_ACTUALIZAR = "Se presentó un problema al actualizar el " +
        "registro en la Base de Datos." + OPCION_A_USUARIO;

    /**
     * Mensaje para el usuario si hubo NullPointer exception.
     */
    protected static final String ERROR_NULLPOINTER = "Se presentó un problema interno " +
        "al no encontrarse datos" + OPCION_A_USUARIO;
    
    /**
     * Mensaje para el usuario si hubo un error a la hora de 'eliminar' un registro de la BD.
     */
    protected static final String ERROR_ELIMINAR = "Se presentó un problema al eliminar el " +
        "registro de la Base de Datos." + OPCION_A_USUARIO;

    /**
     * Mensaje para el usuario si hubo un error a la hora de hacer Rollback en la BD.
     */
    protected static final String ERROR_ROLLBACK = "Error en la Base de Datos: Problemas " +
        "haciendo rollback, muy posiblemente los datos quedaron en estado inconsistente.";

    /**
     * Mensaje para el usuario si hubo un error a la hora de consultar un registro de la BD.
     */
    protected static final String ERROR_CONSULTAR = "Se presentó un problema al consultar " +
        "información de la Base de Datos." + OPCION_A_USUARIO;
    
    
    /**
     * Clase que obtiene la conexion a la BD
     * @return Connection Una conexion a la base de datos
     * @throws KioskoException Excepcion de negocio
     */
    protected Connection getConexion() 
        throws KioskoException {
        Connection con;
		con = Conexion.getConnectionSertec();

        if (con == null) {
            throw new KioskoException(ERROR_CONEXION, KioskoException.DB_ERROR_CODE);
        }
        return con;
    }
    
    protected Connection getConexionSiap(Integer region) throws KioskoException {
            Connection con;
    		con = ConexionSIAP.getConnectionSiap(region);

            if (con == null) {
                throw new KioskoException(ERROR_CONEXION, KioskoException.DB_ERROR_CODE);
            }
            return con;
        }
    
    /**
     * Clase que obtiene la conexion a la BD
     * @return Connection Una conexion a la base de datos
     * @throws KioskoException Excepcion de negocio
     */
//    protected Connection getInformixConexion() 
//        throws KioskoException {
//        Connection con = Conexion.getConnectionInformix();
//        if (con == null) {
//            throw new KioskoException(ERROR_CONEXION, KioskoException.DB_ERROR_CODE);
//        }
//        return con;
//    }

}
