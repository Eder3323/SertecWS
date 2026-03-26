package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.LinkedList;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.negocio.ValidarGarantia;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;

public class HistoricosDAO extends CommandDAO {

	/** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(HistoricosDAO.class);
	
    public List<FolioVO> consultarBDHistFolios(Connection con, String esnImei)  throws SQLException {
        logger.debug("Entrando a consultaBDHist L 161()");

        List listDatosSertecEIVO = new LinkedList();    

        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            StringBuffer sqlConsultaHist = new StringBuffer(" SELECT F.FOLIO, F.IDESTATUS,  F.ESNIMEI AS ESN, ");
            sqlConsultaHist.append(" F.TELEFONO ,   ");
            sqlConsultaHist.append(" TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");
            sqlConsultaHist.append(" D.IDFALLA AS FALLA,  (CASE D.IDGARANTIA  WHEN 41 THEN 'SI' ");
            sqlConsultaHist.append(" WHEN 42 THEN 'NO' WHEN 43 THEN 'OTRO' ELSE '' END) AS GARANTIA, ");
            sqlConsultaHist.append(" D.NUEVOESNIMEI AS NUEVOESN, ");
            sqlConsultaHist.append(" CC.NOMBRE AS CAC ,   CE.DESCRIPCION AS ESTATUS, CF.DESCRIPCION AS DESCFALLA, ");
            sqlConsultaHist.append(" F.PROGRAMAHTC, TO_CHAR(F.FECHAESTATUSENTREGA,'DD/MM/YYYY HH:MI:SS') AS FECHAESTATUS ");
            sqlConsultaHist.append(" FROM DIAGNOSTICO D ");
            sqlConsultaHist.append(" LEFT OUTER JOIN CATFALLA CF ON D.IDFALLA = CF.IDFALLA,  ");
            sqlConsultaHist.append(" FOLIOS F, CATESTATUS CE, CATSOFICINADEVENTAS CC");
            sqlConsultaHist.append(" WHERE (D.FOLIO = F.FOLIO) ");
            sqlConsultaHist.append(" AND ( F.IDESTATUS = CE.IDESTATUS ) ");
            sqlConsultaHist.append(" AND ( F.CVEOFICINADEVENTAS = CC.CVEOFICINADEVENTAS ) ");
            sqlConsultaHist.append(" AND ( F.REGION = CC.REGION ) ");
            sqlConsultaHist.append(" AND (( F.ESNIMEI like'" + esnImei + "%') OR ( D.NUEVOESNIMEI like'" + esnImei + "%' )) ");
            sqlConsultaHist.append(" AND ( F.FECHAALTA BETWEEN ? AND ? ) ");
            
            sqlConsultaHist.append(" UNION ");
            sqlConsultaHist.append(" SELECT F.FOLIO AS FOLIO, F.IDESTATUS AS IDESTATUS,  F.ESNIMEI AS ESN, ");
            sqlConsultaHist.append(" F.TELEFONO ,  TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");  
            sqlConsultaHist.append(" 0 AS FALLA, '' AS GARANTIA,  '' AS NUEVOESN,  CC.NOMBRE AS CAC,  ");   
            sqlConsultaHist.append(" CE.DESCRIPCION AS ESTATUS,   '' AS DESCFALLA, ");            
            sqlConsultaHist.append(" F.PROGRAMAHTC, TO_CHAR(F.FECHAESTATUSENTREGA,'DD/MM/YYYY HH:MI:SS') AS FECHAESTATUS");
            sqlConsultaHist.append(" FROM FOLIOS F, CATESTATUS CE, CATSOFICINADEVENTAS CC "); 
            sqlConsultaHist.append(" WHERE ( F.IDESTATUS = CE.IDESTATUS )   ");
            sqlConsultaHist.append(" AND ( F.CVEOFICINADEVENTAS = CC.CVEOFICINADEVENTAS ) "); 
            sqlConsultaHist.append(" AND ( F.REGION = CC.REGION ) ");
            sqlConsultaHist.append(" AND ( F.ESNIMEI like'" + esnImei + "%' )"); 
            /*sqlConsultaHist.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002,1044, 1045, 1046,  ");
            sqlConsultaHist.append(" 1047, 1048, 1049, 2017, 2099, 1074 ))");*/        
            sqlConsultaHist.append(" ORDER BY FECHAALTA DESC ");

            ps = con.prepareStatement(sqlConsultaHist.toString());
            logger.debug("consultaBDHist() QUERY: " + sqlConsultaHist.toString());
            //--COA
            
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(GregorianCalendar.getInstance().getTime());
            calendar.add(Calendar.DAY_OF_YEAR, -400);
            
            logger.debug("consultaBDHist() FECHA INI: " + calendar.getTime());
            logger.debug("consultaBDHist() FECHA FIN: " + GregorianCalendar.getInstance().getTime());
            
            agregarPs(1, ps, calendar.getTime(), Timestamp.class);
            agregarPs(2, ps, GregorianCalendar.getInstance().getTime(), Timestamp.class);	        

            //--COA        
            
            logger.debug("consultaBDHist() - qry Historicos= " + sqlConsultaHist + 
                " -- Valores: " + esnImei + ", " + esnImei  + " Fecha Inial: " + calendar.getTime()
                    .toString() + " Fecha Final: " + GregorianCalendar.getInstance().getTime()
                        .toString());
            
            rs = ps.executeQuery();

            while (rs.next()) {     
                listDatosSertecEIVO.add(getFromResultSetFolio(con, rs));            
            }
        } 
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        return listDatosSertecEIVO;
    }
	
	public FolioVO getFromResultSetFolio(Connection con, ResultSet rs)
			throws SQLException {
		FolioVO unDatosSertecEIVO = new FolioVO();
		unDatosSertecEIVO.setFolio(rs.getString("FOLIO"));
		//logger.debug("getFromResultSet() - Folio a procesar:"
				//+ unDatosSertecEIVO.getFolio());

		if (rs.getString("TELEFONO") != null) {
			unDatosSertecEIVO.setTelefono(rs.getString("TELEFONO"));
		} else {
			unDatosSertecEIVO.setTelefono(" ");
		}

		if (rs.getString("ESN") != null) {
			unDatosSertecEIVO.setEsnImei(rs.getString("ESN"));
		} else {
			unDatosSertecEIVO.setEsnImei(" ");
		}

		if (rs.getString("NUEVOESN") != null) {
			unDatosSertecEIVO.setEsnImeiNuevo(rs.getString("NUEVOESN"));
		} else {
			unDatosSertecEIVO.setEsnImeiNuevo("");
		}
		try {
			unDatosSertecEIVO.setFechaAlta(DateUtil.stringToDateLarge(rs
					.getString("FECHAALTA")));
		} catch (ECACException ex) {
			logger.error("getFromResultSet() - Error al convertir la Fecha!",
					ex);
		}
		if(rs.getString("FECHAESTATUS")!=null){
			try {
				unDatosSertecEIVO.setFechaEntrega(DateUtil.stringToDateLarge(rs
						.getString("FECHAESTATUS")));
			} catch (ECACException ex) {
				logger.error("getFromResultSet() - Error al convertir la Fecha!",
						ex);
			}
		}						
		unDatosSertecEIVO.setDescOficinaDeVentas(rs.getString("CAC"));
		unDatosSertecEIVO.setDescEstatus(rs.getString("ESTATUS"));
		unDatosSertecEIVO.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));
		unDatosSertecEIVO.setFalla(rs.getString("DESCFALLA"));
        if (rs.getString("PROGRAMAHTC") != null) {
            unDatosSertecEIVO.setProgramaHTC(rs.getString("PROGRAMAHTC"));
        } 
   

		return unDatosSertecEIVO;
	}
    
    /**
     * Método de obtiene la Fecha de Entrega de un cliente.
     *
     * @param con : Conexión actual a la base de datos
     * @param strFolio : Folio a consultar en históricos
     *
     * @return FechaEntr
     *
     * @throws SQLException Excepción de Sql
     */
    public Date getFechaEntrega(Connection con, String strFolio)
        throws SQLException {
        //VARIABLES PARA REALIZAR EL QUERY DE LA FECHA DE ENTREGA DEL CLIENTE
        PreparedStatement ps = null;
        ResultSet rsFecha = null;
        java.sql.Date FechaEntr = null;
        try {
	        if (strFolio != null) {
	            StringBuffer sqlConsultaFecha = new StringBuffer(
	            		// EL ESTATUS DEBE ESTAR EN ENTREGADO
	                    "SELECT FECHA FROM HISTESTATUS WHERE FOLIO = ? " + " AND IDESTATUS = 1005"); 
	
	            ps = con.prepareStatement(sqlConsultaFecha.toString());
	            agregarPs(1, ps, strFolio, String.class);
	
	            logger.debug("getFechaEntrega() - qry= " + sqlConsultaFecha + 
	                    " -- Valores: " + strFolio);
	            rsFecha = ps.executeQuery();
	
	            while (rsFecha.next()) {
	                FechaEntr = rsFecha.getDate("FECHA");
	            }
	        }
        } 
        finally {
        	ps.close();
        	rsFecha.close();
        }
        return FechaEntr;
    }
    public String consultarIMEINuevo(Connection con, String imei) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String folioB = null;
        List listaRegistrosIncum = new LinkedList();

        try {
	        logger.info("Entrando al método consultarIMEINuevo(s)");
	
	        StringBuffer sqlConsulaFolioD = new StringBuffer(" SELECT FOLIO ");
	        sqlConsulaFolioD.append(" FROM DIAGNOSTICO ");
	        sqlConsulaFolioD.append(" WHERE NUEVOESNIMEI = ? ");
	
	        ps = con.prepareStatement(sqlConsulaFolioD.toString());
	        agregarPs(1, ps, imei, String.class);
	        rs = ps.executeQuery(); //Ejecución de Query
	                
	        logger.info("consultarFolioEcac() -- Query de Diagnostico: " + 
	            sqlConsulaFolioD.toString() + " -- Valores: " + imei);
	
	        while (rs.next()) {
	        	folioB = rs.getString("FOLIO");
	        }
        } 
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        return folioB;
    }
    
    /**
     * Metodo que permite saber su el IMEI fue reemplazado por Telcel o Asurion.
     * @param con
     * @param folio
     * @return
     * @throws SQLException
     */
    public String consultarHistoricoPMT(Connection con, String folio)  throws SQLException {
        logger.debug("Entrando a consultarHistoricoPMT");

        String estatus = "TELCEL";  

        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            StringBuffer sqlConsultaHist = new StringBuffer(" SELECT IDESTATUS");
            sqlConsultaHist.append(" FROM HISTESTATUS");
            sqlConsultaHist.append(" where FOLIO = ?");
            

            ps = con.prepareStatement(sqlConsultaHist.toString());
            agregarPs(1, ps, folio, String.class);
            logger.debug("consultarHistoricoPMT() QUERY: " + sqlConsultaHist.toString());	        
            rs = ps.executeQuery();

            while (rs.next()) {     
                if(rs.getString("IDESTATUS").equals("1077")){
                	estatus = "ASURION";
                }else if(rs.getString("IDESTATUS").equals("1078")){
                	estatus = "TELCEL";
                	break;
                }
            }
        } 
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        return estatus;
    }
}
