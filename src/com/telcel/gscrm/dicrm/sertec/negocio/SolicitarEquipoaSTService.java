package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.DiagnosticoDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;

public class SolicitarEquipoaSTService extends CommandService {

    /** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(SolicitarEquipoaSTService.class);
	
    /** Variable a para la IOC del DiagnosticoDAO */
    private DiagnosticoDAO diagnosticoDAO = new DiagnosticoDAO();

    /** 
     * Metodo que solicita el equipo a ST
     * @param usuario Usuario que solicita el equipo
     * @param folio Folio del equipo a solicitar
     * @throws ECACException Excepción de negocio
     * @see com.telcel.gscrm.dlyscrm.sertec.servicioClientes.detalleFolio.servicios.
     * 
     * SolicitarEquipoaSTService#
     * solicitarEquipo(com.telcel.gsa.dscl.ecac.beans.seguridad.Usuario, java.lang.String)
     */
    public void solicitarEquipo(Usuario usuario, String folio) throws ECACException {
        DiagnosticoVO diagnosticoVO = new DiagnosticoVO();
        diagnosticoVO.setCveUserEntrega(usuario.getCveUsuario());
        diagnosticoVO.setNomAsesorEntrega(usuario.getNombreCompleto());
        diagnosticoVO.setFolio(folio);
        Connection conSertec=null;
		try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
        try {
            conSertec.setAutoCommit(false);
            String existeF = diagnosticoDAO.consultaExistente(conSertec, diagnosticoVO.getFolio());
            
            if (existeF != null) {
                diagnosticoDAO.actualizar(conSertec, diagnosticoVO);
            }
            else {
                diagnosticoDAO.insertar(conSertec, diagnosticoVO);
            }
            conSertec.commit();
            conSertec.setAutoCommit(true);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:SES-SE01] -  " + ERROR_ACTUALIZAR);
        } 
        finally {
        	try {
				if (conSertec != null) conSertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
        }        
    }
    
}
