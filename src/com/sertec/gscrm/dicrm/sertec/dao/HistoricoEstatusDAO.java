package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;
import com.telcel.gscrm.dicrm.sertec.vo.HistoricoEstatusVO;

public class HistoricoEstatusDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(HistoricoEstatusDAO.class);
	
    /**
     * Metodo que invoca a la funci�n que inserta en el Hist�rico de estatus el registro del folio
     *
     * @param con : Conexi�n actual a la base de datos
     * @param vo :  vo con los datos para insertar el registro
     *
     * @return Object que contiene la cadena del n�mero de folio insertado
     *
     * @throws SQLException Excepci�n de Sql
     * @throws NullPointerException Excepci�n de para validar nulos
     *
     * @see insertaEstatus
     *      (java.sql.Connection, java.lang.String)
     */
    public Object insertar(Connection con, Object vo) throws SQLException, NullPointerException {
        logger.debug("Entrando a insertar()");

        HistoricoEstatusVO historicoEstatusVo = (HistoricoEstatusVO) vo;
        logger.debug("VO: " + historicoEstatusVo);
		logger.debug("Folio:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: historicoEstatusVo.getFolio()]");
		PreparedStatement ps = null;
        String cadenaLog = "";
        try {
	        String sqlInsertaEstatusFolio = "INSERT INTO HISTESTATUS ( FOLIO, FECHA, IDESTATUS, " +
	            "USUARIO, COMENTARIO ) VALUES (?,?,?,?,?)";
	        ps = con.prepareStatement(sqlInsertaEstatusFolio);
	        agregarPs(1, ps, historicoEstatusVo.getFolio(), String.class);
	        cadenaLog = cadenaLog + historicoEstatusVo.getFolio() + ", ";
	
	        if (historicoEstatusVo.getFechaHistorico() != null) {
	            //para capacitaci�n
	            agregarPs(2, ps, historicoEstatusVo.getFechaHistorico(), Timestamp.class);
	            cadenaLog = cadenaLog + historicoEstatusVo.getFechaHistorico() + ", ";
	        } 
	        else {
	            agregarPs(2, ps, new java.sql.Date(DateUtil.getFechaActualMillis(
	                    historicoEstatusVo.getDiferenciaHoraria())), Timestamp.class);
	            cadenaLog = cadenaLog + new java.sql.Date(DateUtil.getFechaActualMillis(
	                    historicoEstatusVo.getDiferenciaHoraria())) + ", ";
	        }
	
	        agregarPs(3, ps, historicoEstatusVo.getIdEstatus(), Integer.class);
	        cadenaLog = cadenaLog + historicoEstatusVo.getIdEstatus() + ", ";
	        agregarPs(4, ps, historicoEstatusVo.getUsuario(), String.class);
	        cadenaLog = cadenaLog + historicoEstatusVo.getUsuario() + ", ";
	        agregarPs(5, ps, historicoEstatusVo.getComentario(), String.class);
	        cadenaLog = cadenaLog + historicoEstatusVo.getComentario();

			logger.debug("insertar() - operación ejecutada correctamente");
	
	        try {
	            Thread.sleep(1000); 
	        } catch(InterruptedException ex) {
	            Thread.currentThread().interrupt();
	        }
	        ps.executeUpdate();
        } 
        finally {
        	ps.close();
        }
        
        return historicoEstatusVo.getFolio();
    }
    
	public List consultaHistoricoEstatus(Connection con, String folio) throws SQLException {
		List historicoEstatuses = new ArrayList();
		HistoricoEstatusVO historicoEstatusVO = null;
		
		PreparedStatement ps = null;
		ResultSet rs = null;
			
		String consulta = "SELECT H.FECHA, E.DESCRIPCION, H.USUARIO, U.NOMBRECOMPLETO, H.COMENTARIO " +
				"FROM HISTESTATUS H, CATESTATUS E, CATUSUARIO U " +
				"WHERE E.IDESTATUS = H.IDESTATUS AND H.USUARIO = U.CVEUSUARIO AND H.FOLIO = ? ORDER BY H.FECHA ASC";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, folio);
			
		rs = ps.executeQuery();
		while (rs.next()) {
			historicoEstatusVO = new HistoricoEstatusVO();
			historicoEstatusVO.setFechaHistorico(rs.getTimestamp("FECHA"));
			historicoEstatusVO.setDescripcionEstatus(rs.getString("DESCRIPCION"));
			historicoEstatusVO.setUsuario(rs.getString("USUARIO"));
			historicoEstatusVO.setNombreCompletoHistorico(rs.getString("NOMBRECOMPLETO"));
			historicoEstatusVO.setComentario(rs.getString("COMENTARIO"));
			
			historicoEstatuses.add(historicoEstatusVO);
		}
		
		ps.close();
		if (rs != null) rs.close();
		
		return historicoEstatuses;
	}
}
