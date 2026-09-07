package com.sertec.gscrm.dicrm.sertec.dao;
 
import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
 
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
 
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.PreFolioDesbloqueoVO;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
 
public class FoliosDesbloqueoDAO extends CommandDAO{
    private static Logger logger = LogManager.getLogger(FoliosDesbloqueoDAO.class);
	public boolean consultaBDPreFolioDesbloqueo(Connection consertec, String imei) throws SQLException{
		logger.debug("consultaBDPreFolioDesbloqueo() - Entra a consultaBDPreFolioDesbloqueo");
		List<String> listaPreFolioDesbloqueoVO = new LinkedList<String>();
		boolean isTherAPreFolio = false;
 
		PreparedStatement ps = null;
		ResultSet rs = null;
        try {
            StringBuffer sqlConsultaPrefolio = new StringBuffer(" SELECT IMEI FROM FOLIOSDESBLOQUEO WHERE IMEI = ? ");
            ps = consertec.prepareStatement(sqlConsultaPrefolio.toString());
			ps.setString(1, imei);
            logger.debug("sqlConsultaPrefolio() QUERY: " + sqlConsultaPrefolio.toString());
            rs = ps.executeQuery();
 
            while (rs.next()) {     
                listaPreFolioDesbloqueoVO.add(rs.getString("IMEI"));            
            }
        }catch(SQLException sql){
        	sql.printStackTrace();
        }finally { if(ps!=null){ ps.close(); } if(rs!=null){ rs.close(); }
			logger.debug("consultaBDPreFolioDesbloqueo() - Sale a consultaBDPreFolioDesbloqueo");
        }
		if(!listaPreFolioDesbloqueoVO.isEmpty()){
			isTherAPreFolio=true;
		}
 
		return isTherAPreFolio;
	}
 
	public String consultarFechaBD(Connection con) throws SQLException{
		logger.debug("Entra a FoliosDesbloqueoDAO.consultarFechaBD()");
 
		PreparedStatement ps = null;
		ResultSet rs = null;
		// List<String> respuestaBD = new ArrayList<String>();
		String strFecha = "";
		try{
			StringBuffer queryString = new StringBuffer("SELECT (TO_CHAR(SYSDATE, 'dd/MM/yy HH24:mm:ss')) AS FECHITA FROM DUAL");
																					// 	dd/MM/yy HH24:mm:ss
			ps = con.prepareStatement(queryString.toString());
 
			rs = ps.executeQuery();
			while (rs.next()) {
				strFecha = rs.getString("FECHITA");
			}
		}catch(SQLException sql){
        	sql.printStackTrace();
        }finally { if(ps!=null){ ps.close(); } if(rs!=null){ rs.close(); } }
 
		// strFecha = respuestaBD.get(0).substring(0);
		logger.debug("Sale de FoliosDesbloqueoDAO.consultarFechaBD(): strFech:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: strFecha]");
		
		return strFecha;
	}
 
	public boolean insertaBDRegistroDesbloqueo(Connection consertec, PreFolioDesbloqueoVO preFolioDesbloqueoVO) throws SQLException{
		logger.debug("Entra en FoliosDesbloqueoDAO.insertaBDRegistroDesbloqueo()");
		PreparedStatement ps = null;
		StringBuilder strRegistro = new StringBuilder();
 
		boolean insertaRegistro = false;
 
		strRegistro.append("INSERT INTO FOLIOSDESBLOQUEO (IMEI,PREFOLIO,FECHAALTA,ACTIVO)");
		strRegistro.append(" VALUES (?,?,"
						+ "TO_DATE(?, 'DD/MM/YY HH24:MI:SS'),1)");
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): "+preFolioDesbloqueoVO.getIMEI());
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): "+preFolioDesbloqueoVO.getPreFolio());
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): "+preFolioDesbloqueoVO.getFechaalta());
		try{
			ps = consertec.prepareStatement(strRegistro.toString());
			agregarPs(1, ps, preFolioDesbloqueoVO.getIMEI(),String.class);
			agregarPs(2, ps, preFolioDesbloqueoVO.getPreFolio(),String.class);
			agregarPs(3, ps, preFolioDesbloqueoVO.getFechaalta(),String.class);
 
			ps.executeUpdate();
			insertaRegistro = true;
		}catch(Exception e){
			e.printStackTrace();
		}finally{
			if(ps != null) ps.close();
		}
		logger.debug("Entra en FoliosDesbloqueoDAO.insertaBDRegistroDesbloqueo()");
 
		return insertaRegistro;
	}
 
	public PreFolioDesbloqueoVO getFromResultSetFolio(Connection consertec, ResultSet rs)
			throws SQLException {
		PreFolioDesbloqueoVO preFolioDesbloqueoVO = new PreFolioDesbloqueoVO();
		preFolioDesbloqueoVO.setIMEI(rs.getString("IMEI"));
 
		if (rs.getString("PREFOLIO") != null) {
			preFolioDesbloqueoVO.setPreFolio(rs.getString("PREFOLIO"));
		} else {
			preFolioDesbloqueoVO.setPreFolio("");
		}
 
		try {
			preFolioDesbloqueoVO.setFechaalta(DateUtil.dateToString(rs.getDate("FECHAALTA")));
			preFolioDesbloqueoVO.setActivo(rs.getInt("ACTIVO"));
		} catch (Exception ex) {
			logger.error("getFromResultSet() - Error al convertir la Fecha!", ex);
			ex.printStackTrace();
		}
 
		return preFolioDesbloqueoVO;
	}
}