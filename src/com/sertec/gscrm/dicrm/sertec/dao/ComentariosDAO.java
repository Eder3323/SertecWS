package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;

public class ComentariosDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(ComentariosDAO.class);
    
    /**
     * Metodo que apartir de un ComentarioVO y una conexion, inserta en la base, el comentario
     *
     * @param con , la conexion a utilizar
     * @param vo , El comentario a insertar
     * @return Object que contiene un string con el No. de folio insertado
     * @throws SQLException Excepci�n de Sql
     * @throws NullPointerException Excepci�n de para validar nulos
     */
    public Object insertar(Connection con, Object vo) throws SQLException, NullPointerException {
        logger.debug("Entra a insertar()");

        ComentarioVO comentarioVO = (ComentarioVO) vo;
        logger.debug("VO: " + comentarioVO);
		logger.debug("Folio:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: comentarioVO.getFolio()]");
		logger.debug("Comentarios:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: comentarioVO.getDescripcion()]");
		logger.debug("Usuario:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: comentarioVO.getUsuarioCrea()]");

        PreparedStatement ps = null;
        boolean indicadorInsert = false;
        Date fecha = DateUtil.getFechaActualDate(comentarioVO.getDiferenciaHoraria());
        logger.debug("datos en inserc�n de comentario:"+fecha+comentarioVO.getDiferenciaHoraria());
        try {
	        String sqlInsertaComentario = 
	            "INSERT INTO COMENTARIOS ( FOLIO, FECHA, DESCRIPCION, USUARIOCREA ) VALUES (?,?,?,? )";
	        ps = con.prepareStatement(sqlInsertaComentario);
	        agregarPs(1, ps, comentarioVO.getFolio(), String.class);
	        agregarPs(2, ps, new java.sql.Date(DateUtil.getFechaActualMillis(
	                comentarioVO.getDiferenciaHoraria())), Timestamp.class);
	        agregarPs(3, ps, comentarioVO.getDescripcion(), String.class);
	        agregarPs(4, ps, comentarioVO.getUsuarioCrea(), String.class);

			logger.debug("Insert Comentario:: DATO NO IMPRIMIBLE POR VERACODE [variables omitidas: comentarioVO.getFolio(), DateUtil.getFechaActualMillis(comentarioVO.getDiferenciaHoraria()), comentarioVO.getUsuarioCrea(), comentarioVO.getDescripcion().length()]");
	        
	        ps.executeUpdate();
        } 
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	        	
        }
        

        return comentarioVO.getFolio();
    }
    
	public List consultaComentarios(Connection con, String folio) throws SQLException {
		List comentarios = new ArrayList();
		ComentarioVO comentarioVO = null;
		
		PreparedStatement ps = null;
		ResultSet rs = null;
			
		String consulta = "SELECT C.FECHA, C.DESCRIPCION, C.USUARIOCREA, U.NOMBRECOMPLETO " +
				"FROM COMENTARIOS C, CATUSUARIO U " +
				"WHERE U.CVEUSUARIO = C.USUARIOCREA AND C.FOLIO = ? ORDER BY C.FECHA ASC";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, folio);
			
		rs = ps.executeQuery();
		while (rs.next()) {
			comentarioVO = new ComentarioVO();
			comentarioVO.setFechaComentario(rs.getTimestamp("FECHA"));
			comentarioVO.setDescripcion(rs.getString("DESCRIPCION"));
			comentarioVO.setUsuarioCrea(rs.getString("USUARIOCREA"));
			comentarioVO.setNombreCompletoComentario(rs.getString("NOMBRECOMPLETO"));
			
			comentarios.add(comentarioVO);
		}
		
		ps.close();
		if (rs != null) rs.close();
		
		return comentarios;
	}
    
    
}
