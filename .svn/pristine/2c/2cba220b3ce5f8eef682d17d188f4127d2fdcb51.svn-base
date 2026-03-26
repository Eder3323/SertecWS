package com.telcel.gscrm.dicrm.sertec.negocio;

import java.util.Map;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;

public class SolicitarEquipoaST {

	/** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(SolicitarEquipoaST.class);
    
    /** Variable de acceso al servicio que inserta comentarios */
    private SolicitarEquipoaSTService solicitarEquipoaSTService = new SolicitarEquipoaSTService();
    
    /**
     * Método que actualiza el estatus del folio dependiendo de la opción seleccionada.
     * @return El nombre del result al que se va a redirigir.
     */
    public String solicitarEquipo(Usuario user, FolioVO folioVO) {
        log.debug("Entrando a metodo execute() de solictarEquipoST");
        

        try {
           solicitarEquipoaSTService.solicitarEquipo(user, folioVO.getFolio());
        } 
        catch (ECACException e) {
            log.error("solicitarEquipo() - Error al utilizar el Servicio! ERROR");

            return "solicitarEquipo() - Error al utilizar el Servicio! ERROR";
        }
        log.debug("Se ha solicitado el equipo satisfactoriamente");
                
        log.debug("Saliendo de metodo execute() de solictarEquipoST, con: SUCCESS");
        return "success";
    }
}
