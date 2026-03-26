package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.ReqResSertecWSVO;

public class ReqResSertecWSDAO extends CommandDAO {
	
	private static Logger logger = LogManager.getLogger(ReqResSertecWSDAO.class);
	
    public Object insertarReqRes(Connection con, Object vo) throws SQLException, NullPointerException {
        logger.debug("Entra a insertar()");

        ReqResSertecWSVO reqResSertecWSVO = (ReqResSertecWSVO) vo;
        logger.debug("VO: " + reqResSertecWSVO);
        logger.debug("tipoFolioSertec: " + reqResSertecWSVO.getTipoFolioSertec());
        logger.debug("ipServer: " + reqResSertecWSVO.getIpServer());
        logger.debug("metodo: " + reqResSertecWSVO.getMetodo());
        logger.debug("request: " + reqResSertecWSVO.getRequest());
        logger.debug("response: " + reqResSertecWSVO.getResponse());
        
      

        PreparedStatement ps = null;
        boolean indicadorInsert = false;
        Date fecha = DateUtil.getFechaActualDate(reqResSertecWSVO.getDiferenciaHoraria());
        logger.debug("datos en insercón de comentario:"+fecha+reqResSertecWSVO.getDiferenciaHoraria());
        Timestamp ts = new Timestamp(DateUtil.getFechaActualMillis(reqResSertecWSVO.getDiferenciaHoraria()));
        try {
	        String sqlInsertaReqRes = 
	            "INSERT INTO REQRESSERTECWS (TIPOFOLIOSERTEC, IPSERVER, METODO, FECHAEJECUCION, REQUEST, RESPONSE) VALUES (?,?,?,?,?,? )";
	        ps = con.prepareStatement(sqlInsertaReqRes);
	        agregarPs(1, ps, reqResSertecWSVO.getTipoFolioSertec(), Integer.class);
	        agregarPs(2, ps, reqResSertecWSVO.getIpServer(), String.class);
	        agregarPs(3, ps, reqResSertecWSVO.getMetodo(), String.class);
	        agregarPs(4, ps, ts, Timestamp.class);
	        agregarPs(5, ps, reqResSertecWSVO.getRequest(), String.class);
	        agregarPs(6, ps, reqResSertecWSVO.getResponse(), String.class);
	
	        logger.debug("Query de Insert de sqlInsertaReqRes: " + sqlInsertaReqRes + 
	            " -- Valores: " + reqResSertecWSVO.getTipoFolioSertec() + ", "  + reqResSertecWSVO.getIpServer() +  ", " + reqResSertecWSVO.getMetodo() +
	            new java.sql.Date(DateUtil.getFechaActualMillis(reqResSertecWSVO.getDiferenciaHoraria())) +
	            ", " + reqResSertecWSVO.getRequest() +
	            ", " + reqResSertecWSVO.getResponse());
	        
	        ps.executeUpdate();
        } 
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	        	
        }
        

        return reqResSertecWSVO.getMetodo();
    }
	

}
    
