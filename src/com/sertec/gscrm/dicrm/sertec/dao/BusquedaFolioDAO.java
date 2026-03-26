package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.CatalogoMarcas;
import com.telcel.gscrm.dicrm.sertec.vo.FolioMTE;
import com.telcel.gscrm.dicrm.sertec.vo.FolioSmart;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.Marca;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpClienteVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpSiniestrosVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLFallasVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLMarcasVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLUsrVO;

public class BusquedaFolioDAO extends CommandDAO {
	private static Logger logger = LogManager.getLogger(BusquedaFolioDAO.class);
	
	public Integer banUnion = Integer.valueOf(0);
	
	
    /**
     * Este metodo genera el query para acceder a la tabla de folios y  devuelve una lista con los
     * folios encontrados
     * @param con conexion a la BD
     * @param folio que contiene los datos de busqueda
     *
     * @return Una lista q contiene los folios seleccionados
     *
     * @throws SQLException Excepción de sql
     *
     * @see com.telcel.gscrm.dlyscrm.sertec.integracion.dao. BusquedaFolioDAO#consultarFoliosBD
     *      (com.telcel.gscrm.dlyscrm.sertec.integracion.vo.FolioVO)
     */
	public List consultarFolioBES(Connection con, FolioVO folio)
	        throws SQLException {
		List listFolios = new LinkedList();
		String query = "SELECT FOLIO  FROM FOLIOS WHERE IDESTATUS <> '1099' AND ESNIMEI = ? ORDER BY FECHAALTA DESC";
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setString(1, folio.getEsnImei());
    	ResultSet rs = ps.executeQuery();
    	while (rs.next()){
    		FolioVO unFolioVO = new FolioVO();
            unFolioVO.setFolio(rs.getString("FOLIO"));
    		listFolios.add(unFolioVO);
    	}
    	
    	rs.close();
    	ps.close();
		return listFolios;
		
	}
	public String consultarFolioInvalido(Connection con, String folio)
	        throws SQLException {
		String apto = "1";
		String query = "SELECT folio FROM histestatus where comentario like '%NO PROCEDE%' and folio = ?";
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setString(1, folio);
    	ResultSet rs = ps.executeQuery();
    	while (rs.next()){
    		if(rs.getString("FOLIO")!= null && !"".equals(rs.getString("FOLIO"))){
    			if(folio.equals(rs.getString("FOLIO"))){
    				apto="0";
    			}else{
    				apto= "1";
    			}    			
    		}else{
    			apto="1";
    		}
    	}
    	
    	rs.close();
    	ps.close();
		return apto;
		
	}
	public List consultarFolioUnico(Connection con, FolioVO folio)
	        throws SQLException {
		List listFolios = new LinkedList();
		PreparedStatement ps = null;
	    ResultSet rs = null;
	    String query = "SELECT F.FOLIO,F.ESNIMEI, F.IDESTATUS, CE.DESCRIPCION AS ESTATUS,F.TELEFONO, " +
	    		"F.CLIENTE, F.FALLA, F.ACCESORIOS, F.CLAIMID, F.PAYMENTS, F.PAYMENTD, " +
	    		"TO_CHAR(F.FECHAPRESTAMO, 'DD/MM/YYYY HH:MI:SS') AS FECHAPRESTAMO " + 
	    		"FROM FOLIOS F , CATESTATUS CE WHERE CE.IDESTATUS=F.IDESTATUS AND F.FOLIO = ?";
    	ps = con.prepareStatement(query);
    	ps.setString(1, folio.getFolio());
    	rs = ps.executeQuery();
    	Map mapaFoliosSinRep = new LinkedHashMap();
    	while (rs.next()) {
            mapaFoliosSinRep = llenarMapaFolio(mapaFoliosSinRep, rs, con);
        }
        // 
        //Una vez que se llena el mapa se obtienen todos los folios
        logger.debug("MAPA DE FOLIOS: " + mapaFoliosSinRep.size());
        if (mapaFoliosSinRep != null) {
            Iterator iterator = mapaFoliosSinRep.entrySet().iterator();
            while (iterator.hasNext()) {
                
                Map.Entry e = (Map.Entry) iterator.next(); 
                FolioVO folioMapa = new FolioVO();
                folioMapa = (FolioVO) e.getValue();
                listFolios.add(folioMapa);
            }
        } 
	    return listFolios;
	}
    public List consultarTodos(Connection con, FolioVO folio)
        throws SQLException {
        logger.debug("Entra a consultarTodos()");

        List listFolios = new LinkedList();

        PreparedStatement ps = null;
        ResultSet rs = null;
        int contador = 0;
        String valorLog = null;
        String cadenaLog = "";

        String clavesAnteriores = null;
        
        try {
	        if (null != folio.getCveOficinaDeVentas() && !"".equals(folio.getCveOficinaDeVentas())) {
	            clavesAnteriores = getHistoricoClavesOfna(con, folio.getCveOficinaDeVentas());
	        }
	        
	        StringBuffer sqlConsultaFolio = prepararConsultaFolioOptimo(folio, clavesAnteriores);
	
	        logger.debug("consultarTodos(): QUERY ARMADO" + sqlConsultaFolio.toString());
	        ps = con.prepareStatement(sqlConsultaFolio.toString());
	
	        if (folio.getFolio() != null) {
	            agregarPs(++contador, ps, folio.getFolio(), String.class);
	            cadenaLog = cadenaLog + folio.getFolio() + ", ";
	        }
	        
	        if (folio.getCveMarca() != null) {
	            agregarPs(++contador, ps, folio.getCveMarca(), String.class);
	            cadenaLog = cadenaLog + folio.getCveMarca() + ", ";	            
	            
	            if(folio.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
	            	String cveSony = Settings.CVEMARCASONY;
	            	agregarPs(++contador, ps, cveSony, String.class);
		            cadenaLog = cadenaLog + cveSony + ", ";
	            }
	        }	        

	        if (folio.getEsnImei() != null) {
	            agregarPs(++contador, ps, folio.getFechaAlta(), Timestamp.class);
	            agregarPs(++contador, ps, folio.getFechaFinal(), Timestamp.class);
	            cadenaLog = cadenaLog + folio.getEsnImei() + ", ";
	            cadenaLog = cadenaLog + folio.getEsnImei() + ", ";
	            cadenaLog = cadenaLog + folio.getFechaAlta() + ", ";
	            cadenaLog = cadenaLog + folio.getFechaFinal() + ", ";
	        }
	
	        if (folio.getTelefono() != null) {
	            agregarPs(++contador, ps, folio.getTelefono(), String.class);
	            cadenaLog = cadenaLog + folio.getTelefono() + ", ";
	        }
	        
	        if (folio.getIdEstatus() != null) {
	            agregarPs(++contador, ps, folio.getIdEstatus(), Integer.class);
	            cadenaLog = cadenaLog + folio.getIdEstatus() + ", ";
	        }
	        if (folio.getParamEstatus() != null) {
	            List listEstatus = folio.getParamEstatus();
	
	            //Consulta por Estatus
	            for (int i = 0; i < listEstatus.size(); i++) {
	                Integer valor = (Integer) listEstatus.get(i);
	                agregarPs(++contador, ps, valor, Integer.class);
	                valorLog = valorLog + valor + ", ";
	            }
	            cadenaLog = cadenaLog + valorLog;
	        }
	
	        if (folio.getCliente() != null) {
	            agregarPs(++contador, ps, "%" + folio.getCliente().toUpperCase() + "%", String.class);
	            cadenaLog = cadenaLog + "%" + folio.getCliente().toUpperCase() + "%" + ", ";
	        }
	
	        if ((folio.getFechaAlta() != null) && (folio.getFechaFinal() != null) && 
	                (folio.getEsnImei() == null)) {
	            agregarPs(++contador, ps, folio.getFechaAlta(), Timestamp.class);
	            agregarPs(++contador, ps, folio.getFechaFinal(), Timestamp.class);
	            cadenaLog = cadenaLog + folio.getFechaAlta() + ", ";
	            cadenaLog = cadenaLog + folio.getFechaFinal() + ", ";
	        }
	        
	        if (folio.getCveOficinaDeVentas() != null) {
	            agregarPs(++contador, ps, folio.getCveOficinaDeVentas(), String.class);
	            cadenaLog = cadenaLog + folio.getCveOficinaDeVentas() + ", ";
	        } 
	        
	        if (folio.getFolioMasivo() != null) {
	            agregarPs(++contador, ps, folio.getFolioMasivo(), String.class);
	            cadenaLog = cadenaLog + folio.getFolioMasivo() + ", ";
	        }
	
	        if (!cadenaLog.equals("") && (cadenaLog.substring(cadenaLog.length() - 1, 
	                cadenaLog.length()).equals(", "))) {
	            cadenaLog = cadenaLog.substring(0, cadenaLog.length() - 1);
	        }
	        
	        //Filtros del UNION
	        if (banUnion.equals(Integer.valueOf(1))) {
	            logger.debug("ENTRE A BANDERA");
	            if (folio.getFolio() != null) {
	                agregarPs(++contador, ps, folio.getFolio(), String.class);
	                cadenaLog = cadenaLog + folio.getFolio() + ", ";
	            }
	            
		        if (folio.getCveMarca() != null) {
		            agregarPs(++contador, ps, folio.getCveMarca(), String.class);
		            cadenaLog = cadenaLog + folio.getCveMarca() + ", ";
		            
		            if(folio.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
		            	String cveSony = Settings.CVEMARCASONY;
		            	agregarPs(++contador, ps, cveSony, String.class);
			            cadenaLog = cadenaLog + cveSony + ", ";
		            }		            
		        }	            
	            
	            if (folio.getEsnImei() != null) {
	                logger.debug("ENTRE A ESN IMEI DEL SEGUNDO QUERY");
	                agregarPs(++contador, ps, folio.getFechaAlta(), Timestamp.class);
	                agregarPs(++contador, ps, folio.getFechaFinal(), Timestamp.class);
	                cadenaLog = cadenaLog + folio.getEsnImei() + ", ";
	                cadenaLog = cadenaLog + folio.getFechaAlta() + ", ";
	                cadenaLog = cadenaLog + folio.getFechaFinal() + ", ";
	            }
	    
	            if (folio.getTelefono() != null) {
	                agregarPs(++contador, ps, folio.getTelefono(), String.class);
	                cadenaLog = cadenaLog + folio.getTelefono() + ", ";
	            }
	            
	            if (folio.getParamEstatus() != null) {
	                List listEstatus = folio.getParamEstatus();
	    
	                //Consulta por Estatus
	                for (int i = 0; i < listEstatus.size(); i++) {
	                    Integer valor = (Integer) listEstatus.get(i);
	                    agregarPs(++contador, ps, valor, Integer.class);
	                    valorLog = valorLog + valor + ", ";
	                }
	                cadenaLog = cadenaLog + valorLog;
	            }
	            
	            if (folio.getCliente() != null) {
	                agregarPs(++contador, ps, "%" + folio.getCliente()
	                    .toUpperCase() + "%", String.class);
	                cadenaLog = cadenaLog + "%" + folio.getCliente().toUpperCase() + "%" + ", ";
	            }
	    
	            if ((folio.getFechaAlta() != null) && (folio.getFechaFinal() != null) && 
	                    (folio.getEsnImei() == null)) {
	                agregarPs(++contador, ps, folio.getFechaAlta(), Timestamp.class);
	                agregarPs(++contador, ps, folio.getFechaFinal(), Timestamp.class);
	                cadenaLog = cadenaLog + folio.getFechaAlta() + ", ";
	                cadenaLog = cadenaLog + folio.getFechaFinal() + ", ";
	            }
	            
	            if (folio.getCveOficinaDeVentas() != null) {
	                logger.debug("UNO");
	                agregarPs(++contador, ps, folio.getCveOficinaDeVentas(), String.class);
	                cadenaLog = cadenaLog + folio.getCveOficinaDeVentas() + ", ";
	            } 
	            
	            if (folio.getFolioMasivo() != null) {
	                agregarPs(++contador, ps, folio.getFolioMasivo(), String.class);
	                cadenaLog = cadenaLog + folio.getFolioMasivo() + ", ";
	            }
	    
	            if (!cadenaLog.equals("") && (cadenaLog.substring(cadenaLog.length() - 1, 
	                    cadenaLog.length()).equals(", "))) {
	                cadenaLog = cadenaLog.substring(0, cadenaLog.length() - 1);
	            }
	        }
	        
	        logger.debug("consultarTodos() - qry= " + sqlConsultaFolio + " -- Valores: " + cadenaLog);
	        logger.debug("consultarTodos() - qry= " + sqlConsultaFolio + " -- Valores: " + cadenaLog);
	        ps.setQueryTimeout(Settings.TIMEOUT_QUERIES);
	        rs = ps.executeQuery();
	        logger.debug("consultarTodos() - YA SE EJECUTO" );
	        Map mapaFoliosSinRep = new LinkedHashMap();
	        
	        while (rs.next()) {
	            mapaFoliosSinRep = llenarMapaFoliosOptimo(mapaFoliosSinRep, rs, con);
	        }
	        // 
	        //Una vez que se llena el mapa se obtienen todos los folios
	        logger.debug("MAPA DE FOLIOS: " + mapaFoliosSinRep.size());
	        if (mapaFoliosSinRep != null) {
	            Iterator iterator = mapaFoliosSinRep.entrySet().iterator();
	            while (iterator.hasNext()) {
	                
	                Map.Entry e = (Map.Entry) iterator.next(); 
	                FolioVO folioMapa = new FolioVO();
	                folioMapa = (FolioVO) e.getValue();
	                listFolios.add(folioMapa);
	            }
	        }     
	        logger.debug("consultarTodos() - Se agregaron los folios y se cerraran conexiones");
        }
	    finally {
	    	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
	    }
	    banUnion = Integer.valueOf(0);
        return listFolios;
    }
	
    /**
     * metodo que carga el historial de clave de oficina de ventas
     * @param con Conexion con la base de datos
     * @param cveOfna Clave de la oficina de ventas
     * @return String lista con el historico de claves que ha tenido la oficina
     * @throws SQLException Excpecion de base de datos
     */
    public String getHistoricoClavesOfna(Connection con, String cveOfna)
			throws SQLException {
		logger.debug("Entra a metodo getHistoricoClavesOfna()");
		boolean estaVacio = true;
		if (con == null || cveOfna == null || "".equals(cveOfna)) {
			return null;
		}

		StringBuffer claves = new StringBuffer();

		ArrayList<String> lista = getListaHistorico(con, cveOfna);
		if (!lista.isEmpty()) {

			Iterator iterInicial = lista.iterator();
			Iterator iter, iter2;
			String cadena = "";

			while (iterInicial.hasNext()) {
				String indice = (String) iterInicial.next();
				logger.debug("listaAux::" + indice);
				claves.append("'");

				claves.append(indice);
				claves.append("',");
				ArrayList<String> listAux = getListaHistorico(con, indice);
				if (!listAux.isEmpty()) {
					iter = listAux.iterator();

					while (iter.hasNext()) {
						String indice2 = (String) iter.next();
						claves.append("'");
						claves.append(indice2);
						claves.append("',");

						ArrayList<String> listAux2 = getListaHistorico(con,
								indice2);
						if (!listAux2.isEmpty()) {
							iter2 = listAux2.iterator();
							while (iter2.hasNext()) {
								String indice3 = (String) iter2.next();
								claves.append("'");
								claves.append(indice3);
								claves.append("',");
							}

						}

					}

				}
			}
			claves.deleteCharAt(claves.length() - 1);
		}
		return claves.toString();
	}   
    
    /**
     * Método que crea el query para la busqueda de folios de acuerdo a los criterios de busqueda
     * introducidos por el usuario.
     * @param folio Objeto FolioVO con los criterios de busqueda.
     * @param clavesAnteriores historico de oficinas de venta
     * @return El string del query formado dentro de un StringBuffer.
     */
    private StringBuffer prepararConsultaFolioOptimo(FolioVO folio, String clavesAnteriores) {
        StringBuffer sqlConsultaFolio = new StringBuffer(" SELECT F.FOLIOASURION, F.PAYMENTS, F.PAYMENTD, F.CLAIMID, F.CLIENTE, F.FOLIO AS FOLIO, F.IDESTATUS AS IDESTATUS, F.ESNIMEI AS ESNIMEI,  ");
        sqlConsultaFolio.append(" F.MATERIAL AS MATERIAL, F.CVEOFICINADEVENTAS  AS IDCAC, F.CVEMARCA AS MARCA, F.CVEMODELO AS MODELO, ");
        sqlConsultaFolio.append(" F.TELEFONO AS TELEFONO, F.ACCESORIOS, F.DESCEDOFISICO, F.FALLA AS FALLA, ");
        sqlConsultaFolio.append(" TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");
        sqlConsultaFolio.append(" F.FOLIOPADRE, F.FOLIOMASIVO, F.EMAIL, ");
        sqlConsultaFolio.append(" M.DESCRIPCION AS DESCMARCA, ");
        sqlConsultaFolio.append(" D.NUEVOESNIMEI AS ESNIMEINUEVO, D.IDFALLA AS IDFALLA, ");
        sqlConsultaFolio.append(" CE.IDESTATUS AS IDESTATUS, CE.DESCRIPCION AS ESTATUS,  ");
        sqlConsultaFolio.append(" CC.NOMBRE AS CAC, F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO ");
        sqlConsultaFolio.append(" FROM FOLIOS F LEFT OUTER JOIN CATSMARCA M ON F.CVEMARCA = M.CVEMARCA, ");
        sqlConsultaFolio.append(" DIAGNOSTICO D, CATESTATUS CE, CATSOFICINADEVENTAS CC ");
        sqlConsultaFolio.append(" WHERE (F.FOLIO = D.FOLIO) ");
        sqlConsultaFolio.append(" AND ( F.IDESTATUS = CE.IDESTATUS ) ");
        sqlConsultaFolio.append(" AND ( F.CVEOFICINADEVENTAS  = CC.CVEOFICINADEVENTAS ) ");
        sqlConsultaFolio.append(" AND ( F.REGION = CC.REGION )  ");
        
        // Consulta por Folio
        if (folio.getFolio() != null) {
            sqlConsultaFolio.append(" AND F.FOLIO =?");
        }
        
        /*
         * Revision de Marcas en caso que sea usuario de STT.
         */
		if (folio.getCveMarca() != null) {
			if(folio.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
				sqlConsultaFolio.append(" AND (M.CVEMARCA=? OR M.CVEMARCA=?)");
			}
			else{
				sqlConsultaFolio.append(" AND M.CVEMARCA=?");
			}
        }         

        // Consulta por ESNIMEI
        if (folio.getEsnImei() != null) {
            sqlConsultaFolio.append(" AND (( F.ESNIMEI like '" + folio.getEsnImei() + "%') OR ( D.NUEVOESNIMEI like '" + folio.getEsnImei() +  "%')) ");
            sqlConsultaFolio.append(" AND ( F.FECHAALTA BETWEEN ? AND ? ) ");
            logger.debug("FECHA UNO");
        }
        
        // Consulta por Telefono
        if (folio.getTelefono() != null) { 
            sqlConsultaFolio.append(" AND F.TELEFONO = ?");
        }

        // Consulta por Estatus
        if (folio.getIdEstatus() != null) {
            sqlConsultaFolio.append(" AND F.IDESTATUS= ?");
        }
        
        if (folio.getParamEstatus() != null) {
            List listEstatus = folio.getParamEstatus();
            int tamano;

            //Consulta por Estatus
            sqlConsultaFolio.append(" AND F.IDESTATUS IN (");

            for (int i = 0; i < listEstatus.size(); i++) {
                if (i != (listEstatus.size() - 1)) {
                    sqlConsultaFolio.append("?,");
                } 
                else {
                    sqlConsultaFolio.append("?");
                }
            }

            sqlConsultaFolio.append(" )");
        }

        // Consulta por Nombre de Cliente
        if (folio.getCliente() != null) {
            sqlConsultaFolio.append(" AND F.CLIENTE LIKE ?");
        }

        // Consulta por Fechas iniciales y finales
        logger.debug("FECHA DOS");
        if ((folio.getFechaAlta() != null) && (folio.getFechaFinal() != null) && 
               (folio.getEsnImei() == null)) {
            sqlConsultaFolio.append(" AND (F.FECHAALTA BETWEEN ? AND ? )");
            logger.debug("FECHA DOS");
        }

        // Consulta por CAC
        if (folio.getCveOficinaDeVentas() != null) {
            if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
                sqlConsultaFolio.append(" AND (F.CVEOFICINADEVENTAS = ?)");
            }
            else {
                sqlConsultaFolio.append(" AND (F.CVEOFICINADEVENTAS = ?");            
                sqlConsultaFolio.append(" OR F.CVEOFICINADEVENTAS IN ( ");                
                sqlConsultaFolio.append(clavesAnteriores);
                sqlConsultaFolio.append(")) ");
            }
        }

        // Consulta por Folio Masivo
        if (folio.getFolioMasivo() != null) {
            sqlConsultaFolio.append(" AND F.FOLIOMASIVO =?");
        }     

        //Agregar UNION [SILVIA]
        sqlConsultaFolio = llenarCadenaConsultaUnionOptimo(sqlConsultaFolio, 
                clavesAnteriores, folio);
        return sqlConsultaFolio;
    }
    
    /**
     * @param sqlConsultaFolio
     * @param clavesAnteriores Historico de oficinas de venta
     * @param folioFiltro para realizar los filtros
     */
    private StringBuffer llenarCadenaConsultaUnionOptimo(StringBuffer sqlConsultaFolio,
            String clavesAnteriores, FolioVO folioFiltro) {
        banUnion = Integer.valueOf(1);
        StringBuffer sqlUnion = sqlConsultaFolio;
        
        logger.debug("llenarCadenaConsultaUnion()-- Ingrese a la consulta de Union");
        
        sqlUnion.append(" UNION ");
        sqlUnion.append("  SELECT F.FOLIOASURION, F.PAYMENTS, F.PAYMENTD, F.CLAIMID, F.CLIENTE, F.FOLIO AS FOLIO, F.IDESTATUS AS IDESTATUS, F.ESNIMEI AS ESNIMEI, F.MATERIAL AS MATERIAL, ");
        sqlUnion.append("  F.CVEOFICINADEVENTAS AS IDCAC, F.CVEMARCA AS MARCA, F.CVEMODELO AS MODELO, ");
        sqlUnion.append("  F.TELEFONO AS TELEFONO, F.ACCESORIOS, F.DESCEDOFISICO, F.FALLA AS FALLA, ");
        sqlUnion.append("  TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");
        sqlUnion.append("  F.FOLIOPADRE, F.FOLIOMASIVO,  F.EMAIL, ");
        sqlUnion.append("  M.DESCRIPCION AS DESCMARCA, ");
        sqlUnion.append("  '' AS ESNIMEINUEVO,  0 AS IDFALLA, ");
        sqlUnion.append("  CE.IDESTATUS AS IDESTATUS, CE.DESCRIPCION AS ESTATUS, ");
        sqlUnion.append("  CC.NOMBRE AS CAC, F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO  ");
        sqlUnion.append("  FROM FOLIOS F LEFT OUTER JOIN CATSMARCA M ON F.CVEMARCA = M.CVEMARCA, ");
        sqlUnion.append("  CATESTATUS CE, CATSOFICINADEVENTAS CC ");
        sqlUnion.append("  WHERE ( F.IDESTATUS = CE.IDESTATUS )  ");
        sqlUnion.append("  AND ( F.CVEOFICINADEVENTAS  = CC.CVEOFICINADEVENTAS )  ");
        sqlUnion.append("  AND ( F.REGION = CC.REGION ) ");
        
        logger.debug("EL VALOR DE ESTATUS: " + folioFiltro.getIdEstatus());
        if (folioFiltro.getIdEstatus() != null) {
            sqlUnion.append(" AND ( F.IDESTATUS IN ( ");
            sqlUnion.append(folioFiltro.getIdEstatus() + " ) )");
        }
        
        
        if (folioFiltro.getFolio() != null) {
            logger.debug("FOLIOOOOOOO");
            sqlUnion.append(" AND F.FOLIO =?");
            
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,  ");
            sqlUnion.append(" 1047, 1048, 1049,  1060, 1063, 1064, 2017, 2099, 4002, 1073, 1074))");*/
        }

        if(folioFiltro.getCveMarca() != null){
        	if(folioFiltro.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
        		sqlUnion.append(" AND (M.CVEMARCA=? OR M.CVEMARCA=?)");
			}
			else{
				sqlUnion.append(" AND M.CVEMARCA=?");
			}        	
        }
        
        if (folioFiltro.getEsnImei() != null) { //Si la consulta es por ESNIMEI
            logger.debug("IMEIIIII");
            sqlUnion.append(" AND ( F.ESNIMEI like '" + folioFiltro.getEsnImei() + "%' ) ");
            sqlUnion.append(" AND ( F.FECHAALTA BETWEEN ? AND ? ) ");
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,  ");
            sqlUnion.append(" 1047, 1048, 1049,  1060, 1063, 1064, 2017, 2099, 4002, 1073, 1074))");*/
            logger.debug("FECHA TRES");
        }
        

        if (folioFiltro.getTelefono() != null) { //Si la consulta es por telefono
            logger.debug("TELEFONOOOOOO");
            sqlUnion.append(" AND F.TELEFONO = ?");
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,");
            sqlUnion.append(" 1047, 1048, 1049,  1060, 1063, 1064, 2017, 2099, 4002, 1073, 1074))");*/
        }
        
        if (folioFiltro.getParamEstatus() != null) {
            logger.debug("getParamEstatusSSSSSSS");
            List listEstatus = folioFiltro.getParamEstatus();
            int tamano;

            //Consulta por Estatus
            sqlUnion.append(" AND F.IDESTATUS IN (");

            for (int i = 0; i < listEstatus.size(); i++) {
                if (i != (listEstatus.size() - 1)) {
                    sqlUnion.append("?,");
                } 
                else {
                    sqlUnion.append("?");
                }
            }

            sqlUnion.append(" )");
        }

        if (folioFiltro.getCliente() != null) { //Si la consulta es por Nombre del cliente
            logger.debug("CLIENTEEEEEEE");
            sqlUnion.append(" AND F.CLIENTE LIKE ?");
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,");
            sqlUnion.append(" 1047, 1048, 1049,  1060, 1063, 1064, 2017, 2099, 4002, 1073, 1074))");*/
        }

        //Si la consulta es por fechas iniciales y finales
        if ((folioFiltro.getFechaAlta() != null) && (folioFiltro.getFechaFinal() != null) && 
               (folioFiltro.getEsnImei() == null)) {
            logger.debug("FECHA CUATRO");
            sqlUnion.append(" AND ( F.FECHAALTA BETWEEN ? AND ?)");
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,");
            sqlUnion.append(" 1047, 1048, 1049, 1060, 1063,1064, 2017, 2099, 4002, 1073, 1074))");*/
        }
        //se modifica para habilitar el historico de oficinas de venta
        if (folioFiltro.getCveOficinaDeVentas() != null) { //Si la consulta es por CAC
            logger.debug("OFICINAAAAAAAAA");
            /*sqlUnion.append(" AND ( F.IDESTATUS IN (1001,1002,2001,2002, 1044, 1045, 1046,");
            sqlUnion.append(" 1047, 1048, 1049,  1060, 1063,1064, 2017, 2099, 4002, 1073, 1074))");*/
            if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
                sqlUnion.append(" AND (F.CVEOFICINADEVENTAS = ?)");
            }
            else {
                sqlUnion.append(" AND (F.CVEOFICINADEVENTAS = ?");            
                sqlUnion.append(" OR F.CVEOFICINADEVENTAS IN ( ");                
                sqlUnion.append(clavesAnteriores);
                sqlUnion.append(")) ");
            }
        }
        if (folioFiltro.getFolioMasivo() != null) {
            sqlUnion.append(" AND F.FOLIOMASIVO =?");
        }
        return sqlUnion;
    }   
    
    /**
     * Funcion para llenar del Mapa los folios
     * @param mapaRecibido Mapa recibido  
     * @param rs El Resultset de la consulta
     * @param con Conexión a la base de Datos
     * @return Map Mapa con el Folio Vo Folio obtenido del Mapa
     */
    private Map llenarMapaFoliosOptimo(Map mapaRecibido, ResultSet rs, Connection con) 
        throws SQLException  {
        FolioVO unFolioVO = new FolioVO();
        unFolioVO.setFolio(rs.getString("FOLIO"));
        unFolioVO.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));

        if (rs.getString("CLIENTE") != null) {
            unFolioVO.setCliente(rs.getString("CLIENTE"));
        }
        
        if (rs.getString("FOLIOMASIVO") != null) {
            unFolioVO.setFolioMasivo(rs.getString("FOLIOMASIVO"));
        }
        
        if (rs.getString("EMAIL") != null) {
            unFolioVO.setEmail(rs.getString("EMAIL"));
        }
        
        if (rs.getString("FOLIOPADRE") != null) {
            unFolioVO.setFolioPadre(rs.getString("FOLIOPADRE"));
        }
        if (rs.getString("MATERIAL") != null) {
        	unFolioVO.setMaterial(rs.getString("MATERIAL")); 
        }
        if (rs.getString("MARCA") != null) {
            unFolioVO.setCveMarca(rs.getString("MARCA"));
        }
        if (rs.getString("MODELO") != null) {
            unFolioVO.setDescModelo(rs.getString("MODELO"));
            unFolioVO.setCveModelo(rs.getString("MODELO"));
        }
        if (rs.getString("DESCMARCA") != null) {
            unFolioVO.setDescMarca(rs.getString("DESCMARCA"));
        }
        if (rs.getString("ACCESORIOS") != null) {
            unFolioVO.setAccesorios(rs.getString("ACCESORIOS"));
        }
        if (rs.getString("DESCEDOFISICO") != null) {
            unFolioVO.setDescEdoFisico(rs.getString("DESCEDOFISICO"));
        }
        if (rs.getString("ESNIMEI") != null) {
            unFolioVO.setEsnImei(rs.getString("ESNIMEI"));
        } 
        else {
            unFolioVO.setEsnImei(" ");
        }
        unFolioVO.setEsnImeiNuevo(rs.getString("ESNIMEINUEVO"));
        if (rs.getString("TELEFONO") != null) {
            unFolioVO.setTelefono(rs.getString("TELEFONO"));
        } 
        else {
            unFolioVO.setTelefono(" ");
        }
        
        if (rs.getString("CLAIMID") != null) {
            unFolioVO.setCalimid(rs.getString("CLAIMID"));
        } 
        else {
            unFolioVO.setCalimid(" ");
        }
        
        if (rs.getString("FOLIOASURION") != null) {
            unFolioVO.setFolioAsurion(rs.getString("FOLIOASURION"));
        } 
        else {
            unFolioVO.setFolioAsurion(" ");
        }
        
        if (rs.getString("PAYMENTS") != null) {
            unFolioVO.setPaymentStatus(rs.getString("PAYMENTS"));
        } 
        else {
            unFolioVO.setPaymentStatus(" ");
        }
        
        if (rs.getString("PAYMENTD") != null) {
            unFolioVO.setPaymentDate(rs.getString("PAYMENTD"));
        } 
        else {
            unFolioVO.setPaymentDate(" ");
        }
        
        try {
            unFolioVO.setFechaAlta(DateUtil.stringToDateLarge(rs.getString("FECHAALTA")));
        }
        catch (ECACException ex) {
            logger.error("getFromResultSet() - Error al convertir la Fecha!", ex);
        }
        unFolioVO.setFalla(rs.getString("FALLA"));
        unFolioVO.setDescEstatus(rs.getString("ESTATUS"));
        unFolioVO.setDescOficinaDeVentas(rs.getString("CAC"));
        
        unFolioVO.setIdEquipoDePrestamo(rs.getInt("IDEQUIPODEPRESTAMO"));
        unFolioVO.setFechaPrestamo(rs.getDate("FECHAPRESTAMO"));
        
        if (unFolioVO.getIdEstatus().intValue() == Integer.parseInt(Settings.ENTREGADO_CLIENTE) 
        		&& unFolioVO.getFolio()!=null) {
            Date dteFechaEntrega = consultarFechaEntrega(unFolioVO.getFolio(), con,
                    unFolioVO.getIdEstatus());
            unFolioVO.setFechaFinal(dteFechaEntrega);
        }
        mapaRecibido.put(unFolioVO.getFolio(), unFolioVO);
        
        return mapaRecibido;
    }
    
    
    
    private Map llenarMapaFolio(Map mapaRecibido, ResultSet rs, Connection con) 
            throws SQLException  {
            FolioVO unFolioVO = new FolioVO();
            unFolioVO.setFolio(rs.getString("FOLIO"));
            unFolioVO.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));

            if (rs.getString("ESNIMEI") != null) {
                unFolioVO.setCliente(rs.getString("ESNIMEI"));
            }
            
            if (rs.getString("ESTATUS") != null) {
                unFolioVO.setDescEstatus(rs.getString("ESTATUS"));
            }
            
            if (rs.getString("TELEFONO") != null) {
                unFolioVO.setTelefono(rs.getString("TELEFONO"));
            }
            
            if (rs.getString("CLIENTE") != null) {
                unFolioVO.setCliente(rs.getString("CLIENTE"));
            }
            if (rs.getString("FALLA") != null) {
            	unFolioVO.setFalla(rs.getString("FALLA")); 
            }
            if (rs.getString("ACCESORIOS") != null) {
                unFolioVO.setAccesorios(rs.getString("ACCESORIOS"));
            }
            
            if (rs.getString("CLAIMID") != null) {
                unFolioVO.setCalimid(rs.getString("CLAIMID"));
            }
            if (rs.getString("PAYMENTS") != null) {
                unFolioVO.setPaymentStatus(rs.getString("PAYMENTS"));
            }
            if (rs.getString("PAYMENTD") != null) {
                unFolioVO.setPaymentDate(rs.getString("PAYMENTD"));
            }
            if (rs.getString("FECHAPRESTAMO") != null) {
                unFolioVO.setFechaPrestamo(rs.getDate("FECHAPRESTAMO"));
            }             
            mapaRecibido.put(unFolioVO.getFolio(), unFolioVO);
            
            return mapaRecibido;
        }
    
    /**
     * Metodo que Extrae la Fecha de Entrega de un folio
     *
     * @param filtroFolio Numero de folio por el cual se va a realizar el filtro
     * @param con Conexion de la Base de Datos para realizar la consulta
     * @param filtroEstatus Indica el filtro de Estatus
     *
     * @return Fecha de Entrega
     *
     * @throws SQLException Excepcion de SQL
     */
    public java.util.Date consultarFechaEntrega(String filtroFolio, Connection con, 
        Integer filtroEstatus)
        throws SQLException {
        logger.debug("Entrando a consultarFechaEntrega()");

        java.util.Date fechaEntrega = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append(" SELECT B.FOLIO,  ");
        sqlConsultaHistorico.append(" TO_CHAR(B.FECHA,'DD/MM/YYYY HH:MI:SS') AS FECHA ");
        sqlConsultaHistorico.append("  FROM HISTESTATUS B ");
        sqlConsultaHistorico.append("  WHERE B.FOLIO = ? ");
        sqlConsultaHistorico.append("  AND B.IDESTATUS = ? ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	        
	        agregarPs(1, ps, filtroFolio, String.class);
	        agregarPs(2, ps, filtroEstatus, Integer.class);
	        
	        logger.debug("consultarFechaEntrega(): " +
	                sqlConsultaHistorico.toString() + " -- Valores: " + filtroFolio + ", " + filtroEstatus); 
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            fechaEntrega = DateUtil.stringToDateLarge(rs.getString("FECHA"));
	            logger.debug("consultarFechaEntrega()-- Fecha de Entrega: " + fechaEntrega);
	        }     
        }
        catch (ECACException ex) {
            logger.error("consultarFechaEntrega() - Error al convertir la Fecha!", ex);
        }
        finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        
        return fechaEntrega;
    }
    
    public List consultaOficinas(Connection con,Integer region)
            throws SQLException {
            logger.debug("Entrando a consultaOficinas()");

            List oficinas = new ArrayList();
            OficinaDeVenta oficina = null;
            
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append(" SELECT cveoficinadeventas, nombre ");
            sqlConsultaHistorico.append(" FROM CATSOFICINADEVENTAS ");
            sqlConsultaHistorico.append("  where activo = ? ");
            sqlConsultaHistorico.append("  and region = ? ");

            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        agregarPs(1, ps, 1, Integer.class);
    	        agregarPs(2, ps, "0"+region, String.class);
    	        
    	        logger.debug("consultaOficinas(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " + 1 + ", 0" + region); 
    	        rs = ps.executeQuery();
    	
    	        while (rs.next()) {
    	        	logger.debug("Entra a llenar oficinas de ventas");
    	        	oficina = new OficinaDeVenta();
    	            oficina.setCveOficinaDeVenta(rs.getString("cveoficinadeventas"));
    	            oficina.setDescripcion(rs.getString("nombre"));
    	            oficinas.add(oficina);
    	        }     
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            
            return oficinas;
        }
    
    public boolean consultaEsJefe(Connection con, String cveUsuario, String cveOficina) throws SQLException {
    	boolean resp = false;
    	
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append(" SELECT COUNT(*) AS ESJEFE ");
        sqlConsultaHistorico.append(" FROM CATUSUARIO CU, USUARIOGRUPOCALIFICADO UGC, CATGRUPOCALIFICADO CGC, CATSOFICINADEVENTAS COV ");
        sqlConsultaHistorico.append(" where CGC.IDGRUPO in (1,503,505,507) and CGC.IDGRUPOCALIFICADO = UGC.IDGRUPOCALIFICADO and UGC.IDUSUARIO = CU.IDUSUARIO and CGC.IDAMBITO = COV.IDAMBITO ");
        sqlConsultaHistorico.append(" and CU.CVEUSUARIO = ? and COV.CVEOFICINADEVENTAS = ? ");
    	
        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	        
	        agregarPs(1, ps, cveUsuario, String.class);
	        agregarPs(2, ps, cveOficina, String.class);
	        
	        logger.debug("consultaEsJefe(): " +
	                sqlConsultaHistorico.toString() + " -- Valores: " + cveUsuario + ", " + cveOficina); 
	        rs = ps.executeQuery();
	
	        if (rs.next()) {
	        	if (Integer.parseInt(rs.getString("ESJEFE")) > 0) {
	        		resp = true;
	        	}
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        
    	return resp;
    }
 
    public List consultaMarcas(Connection con)
            throws SQLException {
            logger.debug("Entrando a consultaMarcas()");

            List marcas = new ArrayList();
            Marca marca = null;
            
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append(" SELECT CVEMARCA, DESCRIPCION FROM CATSMARCA where ACTIVO = ? ");

            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        agregarPs(1, ps, 1, Integer.class);
    	        
    	        logger.debug("consultaMarcas(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " + 1 ); 
    	        rs = ps.executeQuery();
    	
    	        while (rs.next()) {
    	        	marca = new Marca();
    	            marca.setCveMarca(rs.getString("CVEMARCA"));
    	            marca.setDescripcion(rs.getString("DESCRIPCION"));
    	            marcas.add(marca);
    	        }     
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            
            return marcas;
        }
    
    public List consultaFolioEnvioMail(Connection con, String folio, Integer ordenamiento, String fechaInicial, String fechaFinal, String empresa, String idempresa)
            throws SQLException {
            logger.debug("Entrando a consultaFolioMail()");

            List foliosMte = new ArrayList();
            FolioMTE folioMTE =  new FolioMTE();
            
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT A.FOLIO, A.ESNIMEI, A.FECHAALTA, B.DESCRIPCION AS MARCA, A.CVEMODELO AS MODELO, " +
            		                     " C.NOMBRE AS LUGARDEINGRESO, A.FALLA, D.DIAGNOSTICO, E.DESCRIPCION AS ESTATUS  FROM FOLIOS" +
            		                     " A LEFT OUTER JOIN CATSMARCA B ON A.CVEMARCA = B.CVEMARCA LEFT OUTER JOIN CATSOFICINADEVENTAS" +
            		                     " C ON A.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS LEFT OUTER JOIN DIAGNOSTICO D ON A.FOLIO = " +
            		                     "D.FOLIO LEFT OUTER JOIN CATESTATUSMTE E ON A.IDESTATUS = E.IDESTATUS WHERE A.FOLIO = ? " );
            
            if(!"".equals(empresa) && empresa!=null){
            	sqlConsultaHistorico.append(" AND A.CLIENTE=? ");
            }
            
            if(!"".equals(idempresa) && idempresa!=null){
            	sqlConsultaHistorico.append(" AND A.IDEMPRESA=? ");
            }
            
            if(!"".equals(fechaInicial) && !"".equals(fechaFinal)){
            	sqlConsultaHistorico.append(" AND FECHAALTA BETWEEN TO_DATE (?,'DD/MM/YYYY') AND TO_DATE (?,'DD/MM/YYYY') ");
            }
            
            switch (ordenamiento) {
    		case 1:
    			sqlConsultaHistorico.append(" ORDER BY A.FECHAALTA");
    			break;
    		case 2:
    			sqlConsultaHistorico.append(" ORDER BY A.FOLIO");
    			break;
    		case 3:
    			sqlConsultaHistorico.append(" ORDER BY A.ESNIMEI");
    			break;
    		case 4:
    			sqlConsultaHistorico.append(" ORDER BY B.DESCRIPCION");
    			break;
    		case 5:
    			sqlConsultaHistorico.append(" ORDER BY E.DESCRIPCION");
    			break;
    		default:
    			break;
    		}
                        
            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        ps.setString(1, folio);
    	        Integer contar = 1; 
    	        if(!"".equals(empresa) && empresa!=null){
    	        	contar++;
    	        	ps.setString(contar, empresa);
    	        }
    	        
    	        if(!"".equals(idempresa) && idempresa!=null){
    	        	contar++;
    	        	ps.setString(contar, idempresa);
    	        }
    	           
    	        if(!"".equals(fechaInicial) && !"".equals(fechaFinal)){
    	        	contar++;
    	        	ps.setString(contar, fechaInicial);
    	        	contar++;
    	        	ps.setString(contar, fechaFinal);
    	        }
    	        
    	        logger.debug("consultaFolioMail(): " + 
    	                sqlConsultaHistorico.toString() + " -- Valores: " + 1 ); 
    	        rs = ps.executeQuery();
    	
    	        while (rs.next()) {
    	        	folioMTE.setFolio(rs.getString("FOLIO"));
    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	        	folioMTE.setMarca(rs.getString("MARCA"));
    	        	folioMTE.setCveModelo(rs.getString("MODELO"));
    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	        	folioMTE.setNombreCAC(rs.getString("LUGARDEINGRESO"));
    	        	folioMTE.setFalla(rs.getString("FALLA"));
    	        	folioMTE.setEstatus(rs.getString("ESTATUS"));
    	        	foliosMte.add(folioMTE);
    	        }     
            } catch(SQLException e){
            	logger.debug(e.getMessage());
            }finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            
            return foliosMte;
        }
    
    public List consultaEsnImeiEnvioMail(Connection con, String esnImei, Integer ordenamiento, Integer criterioOrdenamiento, String fechaInicial, String fechaFinal, String empresa, Integer inicio, Integer fin , String idempresa)
            throws SQLException {
            logger.debug("Entrando a consultaFolioMail()");
            List <FolioMTE> foliosMte = new ArrayList <FolioMTE>();
            List <FolioMTE> foliosMte2 = new ArrayList <FolioMTE>();
            FolioMTE folioMTE = null;
            
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT ROWNUM as NUMREG, A.TELEFONO, A.FOLIO, A.ESNIMEI, A.FECHAALTA, B.DESCRIPCION AS MARCA, A.CVEMODELO AS MODELO, " +
            		                     " C.NOMBRE AS LUGARDEINGRESO, A.FALLA, D.DIAGNOSTICO, E.DESCRIPCION AS ESTATUS  FROM FOLIOS" +
            		                     " A LEFT OUTER JOIN CATSMARCA B ON A.CVEMARCA = B.CVEMARCA LEFT OUTER JOIN CATSOFICINADEVENTAS" +
            		                     " C ON A.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS LEFT OUTER JOIN DIAGNOSTICO D ON A.FOLIO = " +
            		                     "D.FOLIO  LEFT OUTER JOIN CATESTATUSMTE E ON A.IDESTATUS = E.IDESTATUS WHERE  ");
            
            if(!"".equals(empresa) && empresa!=null){
            	sqlConsultaHistorico.append(" A.CLIENTE=? ");
            }
            
            if(!"".equals(idempresa) && idempresa!=null){
            	sqlConsultaHistorico.append(" A.IDEMPRESA=? ");
            }
            
            sqlConsultaHistorico.append(" AND A.ESNIMEI IN (");
            
            String[] esnImeis =esnImei.split(";");    		
    		for(int j=0;j<esnImeis.length;j++){
    			if(j==0){
    				sqlConsultaHistorico.append(" ?");
    			}else{
    				sqlConsultaHistorico.append(" , ?");
    			}
    		}
            
    		sqlConsultaHistorico.append(" ) ");
            
    		 if(!"".equals(fechaInicial) && !"".equals(fechaFinal)){
             	sqlConsultaHistorico.append(" AND FECHAALTA BETWEEN TO_DATE (?,'DD/MM/YYYY') AND TO_DATE (?,'DD/MM/YYYY') ");
             }
    		 
            
            switch (ordenamiento) {
    		case 1:
    			sqlConsultaHistorico.append(" ORDER BY A.FECHAALTA ");
    			break;
    		case 2:
    			sqlConsultaHistorico.append(" ORDER BY A.FOLIO");
    			break;
    		case 3:
    			sqlConsultaHistorico.append(" ORDER BY A.ESNIMEI");
    			break;
    		case 4:
    			sqlConsultaHistorico.append(" ORDER BY B.DESCRIPCION");
    			break;
    		case 5:
    			sqlConsultaHistorico.append(" ORDER BY E.DESCRIPCION");
    			break;
    		default:
    			break;
    		}
            
            
            switch (criterioOrdenamiento) {
    		case 1:
    			sqlConsultaHistorico.append(" ASC ");
    			break;
    		case 2:
    			sqlConsultaHistorico.append(" DESC ");
    			break;    		
    		default:
    			break;
    		}
            
           
            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        Integer contador = 0;
    	        if(!"".equals(empresa) && empresa!=null){
    	        	contador++;
    	        	ps.setString(contador, empresa);
    	        }
    	        
    	        if(!"".equals(idempresa) && idempresa!=null){
    	        	contador++;
    	        	ps.setString(contador, idempresa);
    	        }	            			
    			
    			for(int j=0;j<esnImeis.length;j++){
    				contador++;
    				ps.setString(contador, esnImeis[j]);
    			}
    	        
    	        if(!"".equals(fechaInicial) && !"".equals(fechaFinal)){
    	        	 contador++;
    	        	 ps.setString(contador, fechaInicial);
    	        	 contador++;
    	        	 ps.setString(contador, fechaFinal);
    	        }
    	        logger.debug("consultaFolioMail(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " +  esnImei + " " + empresa); 
    	        rs = ps.executeQuery();
    	        Integer registro = inicio;
    	        Integer numeracion = 1;
    	        while (rs.next()) {
    	        	folioMTE = new FolioMTE();
    	        	folioMTE.setFolio(rs.getString("FOLIO"));
    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	        	folioMTE.setFechaAlta(rs.getString("FECHAALTA"));
    	        	if(rs.getString("MARCA")!=null){
    	        		folioMTE.setMarca(rs.getString("MARCA"));
    	        	}else{
    	        		folioMTE.setMarca("");
    	        	}
    	        	
    	        	folioMTE.setCveModelo(rs.getString("MODELO"));
    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	        	folioMTE.setNombreCAC(rs.getString("LUGARDEINGRESO"));
    	        	folioMTE.setFalla(rs.getString("FALLA"));
    	        	if(rs.getString("DIAGNOSTICO")!=null){
    	        		folioMTE.setDiagnostico(rs.getString("DIAGNOSTICO"));
    	        	}else{
    	        		folioMTE.setDiagnostico("");
    	        	}
    	        	
    	        	folioMTE.setEstatus(rs.getString("ESTATUS"));
    	        	folioMTE.setNumeracion(numeracion);
    	        	folioMTE.setFechaHist(rs.getDate("FECHAALTA"));
    	        	folioMTE.setTelefono(rs.getString("TELEFONO"));
    	        	foliosMte.add(folioMTE);
    	        	numeracion++;
    	        }    	      
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            if(fin >0 && !foliosMte2.isEmpty()){
            	foliosMte2.get(0).setNumeracion(foliosMte.size());
            	return foliosMte2;
            }else{
            	if(!foliosMte.isEmpty()){
            		foliosMte.get(0).setNumeracion(foliosMte.size());
            	}            	
            	return foliosMte;
            }
            
        }
    
    public List consultaFechasEnvioMail(Connection con, String fechaInicial, String fechaFinal, String empresa, Integer ordenamiento, 
    		Integer criterioOrdenamiento, Integer inicio, Integer fin, String estatus, String idempresa)
            throws SQLException {
            logger.debug("Entrando a consultaFolioMail()");
            List <FolioMTE> foliosMte = new ArrayList <FolioMTE>();
            List <FolioMTE> foliosMte2 = new ArrayList <FolioMTE>();
            FolioMTE folioMTE = null;
            fechaInicial = fechaInicial + " 00:00:00";
            fechaFinal = fechaFinal + " 23:59:59";
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT ROWNUM as NUMREG, A.FOLIO, A.ESNIMEI, A.FECHAALTA, B.DESCRIPCION AS MARCA, A.CVEMODELO AS MODELO, " +
            		"C.NOMBRE AS LUGARDEINGRESO, A.FALLA, D.DIAGNOSTICO, E.DESCRIPCION AS ESTATUS, A.TELEFONO " +
            		" FROM FOLIOS A LEFT OUTER JOIN CATSMARCA B ON A.CVEMARCA = B.CVEMARCA " +
            		"LEFT OUTER JOIN CATSOFICINADEVENTAS C ON A.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS " +
            		"LEFT OUTER JOIN DIAGNOSTICO D ON A.FOLIO = D.FOLIO  " +
            		"LEFT OUTER JOIN CATESTATUSMTE E ON A.IDESTATUS = E.IDESTATUS " +
            		"WHERE FECHAALTA BETWEEN TO_DATE (?,'DD/MM/YYYY hh24:mi:ss') AND TO_DATE (?,'DD/MM/YYYY hh24:mi:ss') ");
            
            if(!"".equals(empresa) && empresa!=null){
            	sqlConsultaHistorico.append(" AND A.CLIENTE=? ");
            }
            
            if(!"".equals(idempresa) && idempresa!=null){
            	sqlConsultaHistorico.append(" AND A.IDEMPRESA=? ");
            }
            
            
            switch (ordenamiento) {
    		case 1:
    			sqlConsultaHistorico.append(" ORDER BY FECHAALTA ");
    			break;
    		case 2:
    			sqlConsultaHistorico.append(" ORDER BY A.FOLIO ");
    			break;
    		case 3:
    			sqlConsultaHistorico.append(" ORDER BY A.ESNIMEI ");
    			break;
    		case 4:
    			sqlConsultaHistorico.append(" ORDER BY B.DESCRIPCION ");
    			break;
    		case 5:
    			sqlConsultaHistorico.append(" ORDER BY E.DESCRIPCION ");
    			break;
    		default:
    			break;
    		}
            
            switch (criterioOrdenamiento) {
    		case 1:
    			sqlConsultaHistorico.append(" ASC ");
    			break;
    		case 2:
    			sqlConsultaHistorico.append(" DESC ");
    			break;
    		default:
    			break;
    		}
            
            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        ps.setString(1, fechaInicial);
    	        ps.setString(2, fechaFinal);
    	        
    	        Integer contar = 2; 
    	        if(!"".equals(empresa) && empresa!=null){
    	        	contar++;
    	        	ps.setString(contar, empresa);
    	        }
    	        
    	        if(!"".equals(idempresa) && idempresa!=null){
    	        	contar++;
    	        	ps.setString(contar, idempresa);
    	        }
    	        
    	        logger.debug("consultaFechasMail(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " + fechaInicial + fechaFinal + idempresa ); 
    	        rs = ps.executeQuery();
    	        Integer registro = inicio;
    	        Integer numeracion = 1;
    	        while (rs.next()) {
    	        	if(estatus!=null && !"".equals(estatus)){
    	        		if(estatus.equals(rs.getString("ESTATUS"))){
    	        			folioMTE = new FolioMTE();
    	    	        	folioMTE.setFolio(rs.getString("FOLIO"));
    	    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	    	        	folioMTE.setFechaAlta(rs.getString("FECHAALTA"));
    	    	        	if(rs.getString("MARCA")!=null){
    	    	        		folioMTE.setMarca(rs.getString("MARCA"));
    	    	        	}else{
    	    	        		folioMTE.setMarca("");
    	    	        	}
    	    	        	folioMTE.setTelefono(rs.getString("TELEFONO"));
    	    	        	folioMTE.setCveModelo(rs.getString("MODELO"));
    	    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	    	        	folioMTE.setNombreCAC(rs.getString("LUGARDEINGRESO"));
    	    	        	folioMTE.setFalla(rs.getString("FALLA"));
    	    	        	if(rs.getString("DIAGNOSTICO")!=null){
    	    	        		folioMTE.setDiagnostico(rs.getString("DIAGNOSTICO"));
    	    	        	}else{
    	    	        		folioMTE.setDiagnostico("");
    	    	        	}
    	    	        	
    	    	        	folioMTE.setEstatus(rs.getString("ESTATUS"));
    	    	        	folioMTE.setNumeracion(numeracion);
    	    	        	folioMTE.setFechaHist(rs.getDate("FECHAALTA"));
    	    	        	foliosMte.add(folioMTE);
    	    	        	numeracion++;
    	        		}
    	        	}else{
    	        		folioMTE = new FolioMTE();
        	        	folioMTE.setFolio(rs.getString("FOLIO"));
        	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
        	        	folioMTE.setFechaAlta(rs.getString("FECHAALTA"));
        	        	if(rs.getString("MARCA")!=null){
	    	        		folioMTE.setMarca(rs.getString("MARCA"));
	    	        	}else{
	    	        		folioMTE.setMarca("");
	    	        	}
        	        	folioMTE.setTelefono(rs.getString("TELEFONO"));
        	        	folioMTE.setCveModelo(rs.getString("MODELO"));
        	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
        	        	folioMTE.setNombreCAC(rs.getString("LUGARDEINGRESO"));
        	        	folioMTE.setFalla(rs.getString("FALLA"));
        	        	if(rs.getString("DIAGNOSTICO")!=null){
	    	        		folioMTE.setDiagnostico(rs.getString("DIAGNOSTICO"));
	    	        	}else{
	    	        		folioMTE.setDiagnostico("");
	    	        	}
        	        	folioMTE.setEstatus(rs.getString("ESTATUS"));
        	        	folioMTE.setFechaHist(rs.getDate("FECHAALTA"));
        	        	folioMTE.setNumeracion(numeracion);
        	        	foliosMte.add(folioMTE);
        	        	numeracion++;
    	        	}
    	        }
    	     /*   
    	        for (int i = inicio-1; i<= fin-1; i++){
	        		System.out.println(":::::Prueba::::::");
	        		System.out.println(foliosMte.get(i).getFolio());
	        		folioMTE = new FolioMTE();
    	        	folioMTE.setFolio(foliosMte.get(i).getFolio());
    	        	folioMTE.setEsnImei(foliosMte.get(i).getEsnImei());
    	        	folioMTE.setFechaAlta(foliosMte.get(i).getFechaAlta());
    	        	folioMTE.setMarca(foliosMte.get(i).getMarca());
    	        	folioMTE.setCveModelo(foliosMte.get(i).getCveModelo());			    	        	
    	        	folioMTE.setNombreCAC(foliosMte.get(i).getNombreCAC());
    	        	folioMTE.setFalla(foliosMte.get(i).getFalla());
    	        	folioMTE.setDiagnostico(foliosMte.get(i).getDiagnostico());
    	        	folioMTE.setEstatus(foliosMte.get(i).getEstatus());
    	        	folioMTE.setFechaHist(foliosMte.get(i).getFechaHist());
    	        	foliosMte2.add(folioMTE);
	        	}*/
    	        
    	        
    	      /*  if(inicio > 0 && fin > 0 && foliosMte.size()>inicio){    	        	
	    	        for(int i = 0; i<foliosMte.size();i++){	 		    	        	
	    	        	if(registro<=fin){
	    	        		if(registro ==  foliosMte.get(i).getNumeracion()){
			    	        	folioMTE = new FolioMTE();
			    	        	folioMTE.setFolio(foliosMte.get(i).getFolio());
			    	        	folioMTE.setEsnImei(foliosMte.get(i).getEsnImei());
			    	        	folioMTE.setFechaAlta(foliosMte.get(i).getFechaAlta());
			    	        	folioMTE.setMarca(foliosMte.get(i).getMarca());
			    	        	folioMTE.setCveModelo(foliosMte.get(i).getCveModelo());			    	        	
			    	        	folioMTE.setNombreCAC(foliosMte.get(i).getNombreCAC());
			    	        	folioMTE.setFalla(foliosMte.get(i).getFalla());
			    	        	folioMTE.setDiagnostico(foliosMte.get(i).getDiagnostico());
			    	        	folioMTE.setEstatus(foliosMte.get(i).getEstatus());
			    	        	folioMTE.setFechaHist(foliosMte.get(i).getFechaHist());
			    	        	foliosMte2.add(folioMTE);
			    	        	registro++;
	    	        		}
	    	        	}    
    	        	}		        	  
            	}  */ 	        		    	        
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }       
            if(fin > 0 && !foliosMte2.isEmpty()){
            	foliosMte2.get(0).setNumeracion(foliosMte.size());
            	return foliosMte2;
            }else{
            	if(!foliosMte.isEmpty()){
            		foliosMte.get(0).setNumeracion(foliosMte.size());
            	}            	
            	return foliosMte;
            }
           /* return foliosMte;*/
        }
    
    public FolioVO consultaFolioMTE(Connection con, String folio, String empresa, String idempresa) throws SQLException {
            logger.debug("Entrando a folioMTE()");
            
            FolioVO folioMTE = null;
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT F.FOLIO, MF.DESCRIPCION AS MARCA, F.CVEMODELO, F.ESNIMEI, C.NOMBRE AS CAC, F.FALLA, F.REGION, F.TELEFONO, D.DIAGNOSTICO, F.FECHAALTA  FROM FOLIOS F " + 
            						" LEFT OUTER JOIN CATSMARCA  MF ON F.CVEMARCA=MF.CVEMARCA, CATSOFICINADEVENTAS C, DIAGNOSTICO D " +
            						" WHERE F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS AND F.FOLIO = D.FOLIO AND F.FOLIO = ? ");
            
            if(!"".equals(empresa) && empresa!=null){
            	sqlConsultaHistorico.append(" AND F.CLIENTE=? ");
            }
            
            if(!"".equals(idempresa) && idempresa!=null){
            	sqlConsultaHistorico.append(" AND F.IDEMPRESA=? ");
            }

            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        ps.setString(1, folio);
    	        Integer contar = 1; 
    	        if(!"".equals(empresa) && empresa!=null){
    	        	contar++;
    	        	ps.setString(contar, empresa);
    	        }
    	        
    	        if(!"".equals(idempresa) && idempresa!=null){
    	        	contar++;
    	        	ps.setString(contar, idempresa);
    	        }
    	        
    	        logger.debug("consultaFechasMail(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " + 1 ); 
    	        rs = ps.executeQuery();
    	 
    	        while (rs.next()) {
    	        	folioMTE = new FolioVO();
    	        	folioMTE.setFolio(rs.getString("FOLIO"));
    	        	folioMTE.setDescMarca(rs.getString("MARCA"));
    	        	folioMTE.setCveModelo(rs.getString("CVEMODELO"));
    	        	folioMTE.setEsnImei(rs.getString("ESNIMEI"));
    	        	folioMTE.setNombreOfVentas(rs.getString("CAC"));
    	        	folioMTE.setFalla(rs.getString("FALLA"));
    	        	folioMTE.setRegion(rs.getString("REGION"));
    	        	folioMTE.setTelefono(rs.getString("TELEFONO"));
    	        	if(rs.getString("DIAGNOSTICO")!=null){
    	        		folioMTE.setDescEdoFisico(rs.getString("DIAGNOSTICO"));
    	        	}else{
    	        		folioMTE.setDescEdoFisico(rs.getString("DIAGNOSTICO"));
    	        	}
    	        	    	        	
					folioMTE.setFechaFinal(rs.getDate("FECHAALTA"));					
    	        }     
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            
            return folioMTE;
        }
    
    public List consultaHistFolio(Connection con, String folio, String empresa, String idempresa) throws SQLException {
            logger.debug("Entrando a consultaHistFolio()");

            List <FolioMTE> foliosMte = new ArrayList <FolioMTE>();
            FolioMTE folioMTE = null;
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT TO_CHAR(H.FECHA,'YYYY-MM-DD HH24:MI:SS') AS FECHA, E.DESCRIPCION, H.COMENTARIO FROM HISTESTATUS H, CATESTATUSMTE E , FOLIOS F" +
            				" WHERE H.IDESTATUS = E.IDESTATUS AND H.FOLIO = ? AND H.FOLIO = F.FOLIO  ");
            
            if(!"".equals(empresa) && empresa!=null){
            	sqlConsultaHistorico.append(" AND F.CLIENTE=? ORDER BY H.FECHA DESC ");
            }
            
            if(!"".equals(idempresa) && idempresa!=null){
            	sqlConsultaHistorico.append(" AND F.IDEMPRESA=? ORDER BY H.FECHA DESC ");
            }
            

            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	        
    	        ps.setString(1, folio);
    	        Integer contar = 1; 
    	        if(!"".equals(empresa) && empresa!=null){
    	        	contar++;
    	        	ps.setString(contar, empresa);
    	        }
    	        
    	        if(!"".equals(idempresa) && idempresa!=null){
    	        	contar++;
    	        	ps.setString(contar, idempresa);
    	        }
    	        
    	        logger.debug("consultaFechasMail(): " + sqlConsultaHistorico.toString() + " -- Valores: " + folio); 
    	        rs = ps.executeQuery();
    	 
    	        while (rs.next()) {
    	        	folioMTE = new FolioMTE();    
    	        	folioMTE.setFechaAlta(rs.getString("FECHA"));  
    	        	if(rs.getString("COMENTARIO").contains("null")){
    	        		folioMTE.setFalla("Equipo ingresado para revisión");
    	        	}else{
    	        		folioMTE.setFalla(rs.getString("COMENTARIO"));
    	        	}    	        	
    	        	folioMTE.setEstatus(rs.getString("DESCRIPCION"));
    	        	foliosMte.add(folioMTE);
    	        }     
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            
            return foliosMte;
        }
    
    public List consultaHistFolioPDF(Connection con, String folio, String empresa, String idempresa) throws SQLException {
        logger.debug("Entrando a consultaHistFolio()");

        List <FolioMTE> foliosMte = new ArrayList <FolioMTE>();
        FolioMTE folioMTE = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT H.FECHA, E.DESCRIPCION, H.COMENTARIO FROM HISTESTATUS H, CATESTATUSMTE E , FOLIOS F" +
        				" WHERE H.IDESTATUS = E.IDESTATUS AND H.FOLIO = ? AND H.FOLIO = F.FOLIO  ");
        
        if(!"".equals(empresa) && empresa!=null){
        	sqlConsultaHistorico.append("  AND F.CLIENTE = ?  ");
        }
        
        if(!"".equals(idempresa) && idempresa!=null){
        	sqlConsultaHistorico.append(" AND F.IDEMPRESA=?  ");
        }
        
        sqlConsultaHistorico.append(" ORDER BY H.FECHA DESC ");
        
        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, folio);
	        
	        Integer contar = 1; 
	        if(!"".equals(empresa) && empresa!=null){
	        	contar++;
	        	ps.setString(contar, empresa);
	        }
	        
	        if(!"".equals(idempresa) && idempresa!=null){
	        	contar++;
	        	ps.setString(contar, idempresa);
	        }
	        
	        logger.debug("consultaFechasMail(): " + sqlConsultaHistorico.toString() + " -- Valores: " + folio); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	folioMTE = new FolioMTE();    
	        	folioMTE.setFechaHist(rs.getDate("FECHA"));   
	        	if(rs.getString("COMENTARIO").contains("null")){
	        		folioMTE.setFalla("Equipo ingresado para revisión");
	        	}else{
	        		folioMTE.setFalla(rs.getString("COMENTARIO"));
	        	}
	        	
	        	folioMTE.setEstatus(rs.getString("DESCRIPCION"));
	        	foliosMte.add(folioMTE);
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        
        return foliosMte;
    }
    
    
    
    
    public List<XMLMarcasVO> consultaEquiposTradeIn(Connection con, XMLUsrVO usrXml, List<XMLFallasVO> listaFalla)
            throws SQLException {
            logger.debug("Entrando a consultaEquiposTradeIn()");
            String[] listaRegion = {"01","02","03","04","05","06","07","08","09"};
            String[] listaEstatus = {"1019","1031","1032","1033","1020","1006","1055","1036","1073","3017","3073"};
            List <XMLMarcasVO> foliosTradeIn = new ArrayList <XMLMarcasVO>();
            XMLMarcasVO foliosMarcas = null;
            int contador = 1;
            
            StringBuffer query = new StringBuffer("SELECT ");

            query.append(" A.FOLIO, HE.IDESTATUS , B.CVEMARCA, HE.IDESTATUS AS ESTATUSREAL, B.ESNIMEI, B.CVEMODELO, A.FALLAS, TO_CHAR(B.FECHAACTIVACIONIMEI, 'DD/MM/YYYY') AS FECHAACTIVACION, ");
            query.append(" TO_CHAR(B.FECHAFACTURACION,'DD/MM/YYYY') AS FECHAFACTURACION, TO_CHAR(B.FECHAALTA,'DD/MM/YYYY') AS FECHAALTA, TO_CHAR(SYSDATE,'DD/MM/YYYY') AS FECHAHOY, "); 
            query.append(" TO_CHAR(A.FECHARECEPCIONCSA,'DD/MM/YYYY') AS FECHARECEPCION, A.DIAGNOSTICO, A.ACCESORIOSCSA, A.NOGUIA,B.CVEOFICINADEVENTAS, A.IDGARANTIA, A.COMENGARANTIA ");    
            query.append(" FROM DIAGNOSTICO A,  HISTESTATUS HE, FOLIOS B "); 
            query.append(" WHERE (HE.FECHA >= TO_DATE(?,'DD/MM/YYYY HH24:MI:SS') ");
            query.append(" AND HE.FECHA <= TO_DATE(TO_CHAR(SYSDATE,'DD/MM/YYYY HH24:MI:SS'),'DD/MM/YYYY HH24:MI:SS')) ");
            query.append(" AND B.CVEMARCA = ? ");

            if (listaEstatus.length > 1) {
              query.append(" AND HE.IDESTATUS IN (");
              for (int i = 0; i < listaEstatus.length; i++) {
                if (i != listaEstatus.length - 1)
                  query.append("?,");
                else {
                  query.append("?");
                }
              }
              query.append(") ");
            } else {
              query.append(" ");
            }
            query.append(" AND B.FOLIO=HE.FOLIO ");

            if (listaRegion.length > 1) {
              query.append(" AND B.REGION IN (");
              for (int i = 0; i < listaRegion.length; i++) {
                if (i != listaRegion.length - 1)
                  query.append("?,");
                else {
                  query.append("?");
                }
              }
              query.append(") ");
            } else {
              query.append(" ");
            }            

            query.append(" AND A.FOLIO=HE.FOLIO ");

            /*if (listaFalla.size() > 1) {
              query.append(" AND A.FALLAS  NOT IN (");
              for (int i = 0; i < listaFalla.size(); i++) {
                if (i != listaFalla.size() - 1)
                  query.append("?,");
                else {
                  query.append("?");
                }
              }
              query.append(") ");
            } else {
              query.append(" ");
            }*/
            //query.append(" AND B.FECHAALTA BETWEEN TO_DATE(?,'DD/MM/YYYY HH24:MI:SS') and  TO_DATE(TO_CHAR(SYSDATE,'DD/MM/YYYY HH24:MI:SS'),'DD/MM/YYYY HH24:MI:SS')  ");
            query.append(" ORDER BY 1 DESC ");
            
            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(query.toString());
    	        
    	        agregarPs(contador++, ps, usrXml.getFechaUltima(), String.class);
    	        agregarPs(contador++, ps, usrXml.getCveMarca(), String.class);    	        
    	        if (listaEstatus.length > 1) {
    	            for (int i = 0; i < listaEstatus.length; i++) {
    	            	agregarPs(contador++, ps, listaEstatus[i],String.class);
    	            }

    	         }
    	        if (listaRegion.length > 1) {
    	            for (int i = 0; i < listaRegion.length; i++) {
    	            	agregarPs(contador++, ps,  listaRegion[i],String.class);
    	            }

    	          }
    	       /* for (int i = 0; i < listaFalla.size(); i++) {
    	        	agregarPs(contador++, ps,  (String)listaFalla.get(i),String.class);
    	        }*/
    	        //agregarPs(contador++, ps, usrXml.getFechaUltima(), String.class);
    	        logger.debug("consultaEquiposTradeIn(): " +
    	        		query.toString() + " -- Valores: " + ""); 
    	        rs = ps.executeQuery();
    	
    	        while (rs.next()) {
    	        	foliosMarcas = new XMLMarcasVO();
    	        	foliosMarcas.setFolio(rs.getString("FOLIO"));
    	        	if(rs.getString("IDESTATUS").equals("1019")||
    	        			rs.getString("IDESTATUS").equals("1020")||
    	        			rs.getString("IDESTATUS").equals("1031")||
    	        			rs.getString("IDESTATUS").equals("1032")||    	        			
    	        			rs.getString("IDESTATUS").equals("1073")||
    	        			rs.getString("IDESTATUS").equals("3017")||
    	        			rs.getString("IDESTATUS").equals("3073")){
    	        		foliosMarcas.setEstatus("NORMAL");
    	        	}else if(rs.getString("IDESTATUS").equals("1019")){
    	        		foliosMarcas.setEstatus("RECIBIDOS");
    	        	}else if(rs.getString("IDESTATUS").equals("1006")){
    	        		foliosMarcas.setEstatus("REVISADO FFC");
    	        	}else if(rs.getString("IDESTATUS").equals("1055")){
    	        		foliosMarcas.setEstatus("REINCIDENCIA");
    	        	}else if(rs.getString("IDESTATUS").equals("1036")){
    	        		foliosMarcas.setEstatus("INCUMPLIMIENTO");
    	        	}else{
    	        		foliosMarcas.setEstatus("NINGUNO");
    	        	}  
    	        	String descEstatus = tipoOrden(con, rs.getString("IDESTATUS"));
    	        	foliosMarcas.setEstatusReal(descEstatus);
    	        	
    	        	foliosMarcas.setCveMarca(rs.getString("CVEMARCA")); 
    	        	foliosMarcas.setDescMarca(usrXml.getDescMarca());
    	        	
    	        	if(rs.getString("FECHARECEPCION")!=null){
    	        		foliosMarcas.setFechaRecepcion(rs.getString("FECHARECEPCION"));
    	        		foliosMarcas.setFechaHoy(rs.getString("FECHAHOY")); 
    	        	}else{
    	        		foliosMarcas.setFechaRecepcion("");
    	        		foliosMarcas.setFechaHoy("");
    	        	}
    	        	foliosMarcas.setDiagnostico(rs.getString("DIAGNOSTICO"));   
    	        	if(rs.getString("ACCESORIOSCSA")!=null){
    	        		foliosMarcas.setTieneAccesorios("true");
    	        		foliosMarcas.setAccesorios(rs.getString("ACCESORIOSCSA"));
    	        	}else{
    	        		foliosMarcas.setTieneAccesorios("");
    	        		foliosMarcas.setAccesorios("");
    	        	}
    	        	
    	        	foliosMarcas.setEsnImei(rs.getString("ESNIMEI"));
    	        	foliosMarcas.setFechaAct(rs.getString("FECHAACTIVACION"));
    	        	foliosMarcas.setFechaAlta(rs.getString("FECHAALTA"));
    	        	if(rs.getString("NOGUIA")!=null){
    	        		foliosMarcas.setNoGuia(rs.getString("NOGUIA"));
    	        	}else{
    	        		foliosMarcas.setNoGuia("");
    	        	}
    	        	
    	        	foliosMarcas.setCveModelo(rs.getString("CVEMODELO"));
    	        	foliosMarcas.setFechaFacturacion(rs.getString("FECHAFACTURACION"));    	        	
    	        	if(rs.getString("FALLAS")!=null){
    	        		String fallasLargo = rs.getString("FALLAS");    	        		     	        	
        	        	String[] fallasSeparadas = fallasLargo.split(",");
        	        	for (int i = 0; i < fallasSeparadas.length; i++){
        	        		for (int a = 0; a < listaFalla.size(); a++) {
            	        		if(fallasSeparadas[i].toString().equals(listaFalla.get(a).getIdFalla())){
            	        			if(listaFalla.get(a).getFallaMarca()!=null){
            	        				if(i==0){
            	        					foliosMarcas.setFallas(listaFalla.get(a).getFallaMarca());
            	        					foliosMarcas.setDescFallas(listaFalla.get(a).getDescFalla());
            	        				}else{
            	        					foliosMarcas.setFallas("," + listaFalla.get(a).getFallaMarca());
            	        					foliosMarcas.setDescFallas("," +listaFalla.get(a).getDescFalla());
            	        				}
            	        				  
            	        			}else{
            	        				if(i==0){
            	        					foliosMarcas.setFallas(listaFalla.get(a).getIdFalla());
            	        					foliosMarcas.setDescFallas(listaFalla.get(a).getDescFalla());
            	        				}else{
            	        					foliosMarcas.setFallas("," + listaFalla.get(a).getIdFalla()); 
            	        					foliosMarcas.setDescFallas("," +listaFalla.get(a).getDescFalla());
            	        				}
            	        			}
            	        		}
            	        	}
        	        	}
    	        	}    	        	
    	        	
    	        	
    	        	String oficina = oficinaCompuesta(con, rs.getString("CVEOFICINADEVENTAS"));
    	        	foliosMarcas.setCveOficinaVentas(oficina);    	        	
    	        	if(rs.getString("IDGARANTIA")!=null && ( rs.getString("IDGARANTIA").equals("41") || rs.getString("IDGARANTIA").equals("43"))){
    	        		foliosMarcas.setGarantia("Si");
    	        	}else if(rs.getString("IDGARANTIA")!=null && rs.getString("IDGARANTIA").equals("42")){
    	        		foliosMarcas.setGarantia("No");
    	        	}else{
    	        		foliosMarcas.setGarantia("Si");
    	        	}
    	        	if(rs.getString("COMENGARANTIA")!=null){
    	        		foliosMarcas.setComenGarantia(rs.getString("COMENGARANTIA")); 
    	        	}else{
    	        		foliosMarcas.setComenGarantia("");
    	        	}
    	            foliosTradeIn.add(foliosMarcas);
    	        }     
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }
            return foliosTradeIn;
        }
    
    public String tipoOrden(Connection con, String idEstatus) throws SQLException {
		logger.debug("Ingresa a tipoOrden() con descripcion de el estatus");				
		PreparedStatement ps = null;
		ResultSet rs = null;
		String descEstatus = null;		
			
		String consulta = "SELECT DESCRIPCION FROM CATESTATUS where IDESTATUS = ? ";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, idEstatus);
			
		rs = ps.executeQuery();
		while (rs.next()) {			
			descEstatus = rs.getString("DESCRIPCION");
		}				
		ps.close();
		if (rs != null) rs.close();
		
		return descEstatus;
	}
    
    public String oficinaCompuesta(Connection con, String cveOficina) throws SQLException {					
		PreparedStatement ps = null;
		ResultSet rs = null;
		String oficinaCompuesta = null;		
			
		String consulta = "SELECT CVEOFICINADEVENTAS, NOMBRE, CALLE, NUMEXTERIOR, COLONIA, DELEGMUNICIPIO, CP FROM CATSOFICINADEVENTAS where CVEOFICINADEVENTAS = ? ";
		
		ps = con.prepareStatement(consulta);
		ps.setString(1, cveOficina);
			
		rs = ps.executeQuery();
		while (rs.next()) {			
			
		    oficinaCompuesta = rs.getString("CVEOFICINADEVENTAS") + "-"  + rs.getString("NOMBRE")+ "," +
			rs.getString("CALLE") + "," +
			rs.getString("NUMEXTERIOR") + "," +
			rs.getString("COLONIA") + "," +
			rs.getString("DELEGMUNICIPIO") + "," +
			rs.getString("CP");
		}				
		ps.close();
		if (rs != null) rs.close();
		
		return oficinaCompuesta;
	}
    
    public List<XMLFallasVO> consultaFallas(Connection conn, String cveMarca) throws Exception{
    	XMLFallasVO allDatos = null;
    	List <XMLFallasVO> listaFallas = new ArrayList <XMLFallasVO>();
      PreparedStatement statement = null;
      ResultSet resultSet = null;
      try {
    	  logger.debug("Consulta de Lista de Fallas ");

        allDatos = new XMLFallasVO();        
        try {
        	String consulta = "select IDFALLA,DESCRIPCION,FALLA_MARCA from CATFALLA where ACTIVO=1 AND CVEMARCA = ? order by 1";
        	statement = conn.prepareStatement(consulta);
        	statement.setString(1, cveMarca);
        	resultSet = statement.executeQuery();
          
        } catch (SQLException sqlex) {
        	logger.debug( 
            "ERROR al consultar la lista de Fallas: " + 
            sqlex.getMessage());
          throw new Exception("ERROR al consultar Lista de Fallas " + 
            sqlex.getMessage());
        }

        while (resultSet.next()) {
        	allDatos = new XMLFallasVO();  
        	allDatos.setIdFalla(resultSet.getString("IDFALLA"));
        	allDatos.setDescFalla(resultSet.getString("DESCRIPCION"));
        	allDatos.setFallaMarca(resultSet.getString("FALLA_MARCA"));        	
        	listaFallas.add(allDatos);
        }  
      } catch (Exception ex) {
    	  logger.debug("ERROR al Obtener Lista de Fallas: " + 
          ex.getMessage());
        throw new Exception("ERROR al Obtener Lista de Fallas " + 
          ex.getMessage());
      } finally {
        if (resultSet != null)
          try {
            resultSet.close();
            resultSet = null;
          } catch (Exception localException1) {
          }
        if (statement != null)
          try {
            statement.close();
            statement = null;
          }
          catch (Exception localException2) {
          }
      }
      return listaFallas;
    }
    
    
    
    public ArrayList consultaFallasNA(Connection conn) throws Exception {
        ArrayList allDatos = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
          allDatos = new ArrayList();
          logger.debug( "Consulta Claves DE Fallas NA");

          String qry = "SELECT IDFALLA FROM CATFALLA where falla_marca like ('N/A')";;
          statement = conn.createStatement();
          try {
            resultSet = statement.executeQuery(qry);
          } catch (SQLException ex) {
        	  logger.debug(
              "ERROR: No se pudo consultar Claves DE Fallas NA: " + 
              ex.getMessage());
            throw new Exception(
              "ERROR: No se pudo consultar Claves DE Fallas NA " + 
              ex.getMessage());
          }

          while (resultSet.next()) {
            String fecha = resultSet.getString(1);
            allDatos.add(fecha);
          }
        }
        catch (Exception ex) {
        	logger.debug("ERROR - en la realizacion Claves DE Fallas NA: " + 
            ex.toString());
          throw new Exception(
            "ERROR - en la realizacion Claves DE Fallas NA " + ex);
        } finally {
          if (resultSet != null)
            try {
              resultSet.close();
              resultSet = null;
            } catch (Exception localException1) {
            }
          if (statement != null)
            try {
              statement.close();
              statement = null;
            } catch (Exception localException2) {
            }
        }
        return allDatos;
      }
    
    public List consultarFolioByEsnImei(Connection con, String esnImei, String folio) throws SQLException {
        logger.debug("Entrando a consultarFolioByEsnImei()");

        List <FolioSmart> listaFolioSmart = new ArrayList <FolioSmart>();
        FolioSmart fSmart = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT F.FOLIO AS FOLIO, CE.DESCRIPCION AS ESTATUS, 	CM.CVEMARCA AS CVEMARCA, CM.DESCRIPCION AS MARCA, " +
        		" F.CVEMODELO AS MODELO, F.IDESTATUS AS IDESTATUS, F.CVEMODELO AS MODELO FROM FOLIOS F JOIN CATESTATUS CE ON F.IDESTATUS = " +
        		" CE.IDESTATUS JOIN CATSMARCA CM ON F.CVEMARCA = CM.CVEMARCA WHERE F.ESNIMEI = ? AND F.FOLIO = ?");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, esnImei);
	        ps.setString(2, folio);
	        
	        logger.debug("consultarFolioSmart(): " + sqlConsultaHistorico.toString() + " -- Valores: " + esnImei); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	fSmart = new FolioSmart();    	        	    	
	        	fSmart.setFolioSertec(rs.getString("FOLIO"));
	        	fSmart.setEstatus(rs.getString("ESTATUS"));
	        	fSmart.setIdEstatus(rs.getString("IDESTATUS"));
	        	fSmart.setCveMarca(rs.getString("CVEMARCA"));
	        	fSmart.setMarca(rs.getString("MARCA"));
	        	fSmart.setModelo(rs.getString("MODELO"));
	        	listaFolioSmart.add(fSmart);
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        
        
        return listaFolioSmart;
    }
    
    public FolioVO consultaBasicaBes(Connection con, String esnImei) throws SQLException{
    	logger.debug("Entrando a consultaBasicaBes()");
    	
    	FolioVO folio = null;
    	StringBuffer sql = new StringBuffer();
    	sql.append("SELECT F.FOLIO, F.ESNIMEI, F.TELEFONO, F.FECHAALTA, F.USUARIOALTA, F.CVEOFICINADEVENTAS, C.NOMBRE "
    			+ "FROM FOLIOS F JOIN CATSOFICINADEVENTAS C ON F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS WHERE F.ESNIMEI = ? ");
    	
    	PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sql.toString());
	        
	        ps.setString(1, esnImei);
	        
	        logger.debug("consultarFolioSmart(): " + sql.toString() + " -- Valores: " + esnImei); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	folio = new FolioVO();
	        	folio.setFolio(rs.getString("FOLIO"));
	        	folio.setEsnImei(rs.getString("ESNIMEI"));
	        	folio.setTelefono(rs.getString("TELEFONO"));
	        	folio.setFechaAlta(rs.getDate("FECHAALTA"));
	        	folio.setUsuarioAlta(rs.getString("USUARIOALTA"));
	        	folio.setCveOficinaDeVentas(rs.getString("CVEOFICINADEVENTAS"));
	        	folio.setNombreOfVentas(rs.getString("NOMBRE"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
    	
    	return folio;
    }
    
    public List consultarFolioSmart(Connection con, String folioSmart) throws SQLException {
        logger.debug("Entrando a consultaHistFolio()");

        List <FolioSmart> listaFolioSmart = new ArrayList <FolioSmart>();
        FolioSmart fSmart = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT F.FOLIOSMART AS FOLIO_SMART, F.FOLIO AS FOLIO, " +
        		" F.ESNIMEI AS IMEI, CE.DESCRIPCION AS ESTATUS, CM.DESCRIPCION AS MARCA, " +
        		" F.CVEMODELO AS MODELO FROM FOLIOS F JOIN CATSMARCA CM ON F.CVEMARCA =  " +
        		" CM.CVEMARCA JOIN CATESTATUS CE ON CE.IDESTATUS = F.IDESTATUS " +
        		" WHERE F.FOLIOSMART = ? ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, folioSmart);
	        
	        logger.debug("consultarFolioSmart(): " + sqlConsultaHistorico.toString() + " -- Valores: " + folioSmart); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	fSmart = new FolioSmart();    	        	    	        
	        	fSmart.setFolioSmart(rs.getString("FOLIO_SMART"));
	        	fSmart.setFolioSertec(rs.getString("FOLIO"));
	        	fSmart.setImei(rs.getString("IMEI"));
	        	fSmart.setEstatus(rs.getString("ESTATUS"));
	        	fSmart.setMarca(rs.getString("MARCA"));
	        	fSmart.setModelo(rs.getString("MODELO"));
	        	listaFolioSmart.add(fSmart);
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        
        return listaFolioSmart;
    }

    public List catalogoMarcaModelo(Connection con) throws SQLException {
        logger.debug("Entrando a catalogoMarcaModelo()");

        List <CatalogoMarcas> listaCatalogoMa = new ArrayList <CatalogoMarcas>();
        CatalogoMarcas catalogoMarcas = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT CVEMARCA AS CVEMARCA, DESCRIPCION AS MARCA FROM CATSMARCA WHERE ACTIVO = 1 AND CVEMARCA <> 'GENERICO'  ORDER BY DESCRIPCION ASC ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());	        	        
	        logger.debug("catalogoMarcaModelo(): " + sqlConsultaHistorico.toString()); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	catalogoMarcas = new CatalogoMarcas();    	        	    	        
	        	catalogoMarcas.setCveMarca(rs.getString("CVEMARCA"));
	        	catalogoMarcas.setMarca(rs.getString("MARCA"));
	        	//catalogoMarcaModelo.setModelo(rs.getString("MODELO"));	        	
	        	listaCatalogoMa.add(catalogoMarcas);
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }        
        return listaCatalogoMa;
    }
    
    
    public String searchLastEsnImei(Connection connection, String esnImei) throws SQLException{
    	logger.debug("Entrando a searchLastEsnImei()");
    	
        List <String> listEsnImeis = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT FOLIO FROM FOLIOS WHERE ESNIMEI = ? ORDER BY FECHAALTA DESC ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, esnImei);
	        
	        logger.debug("searchLastEsnImei(): " + sqlConsultaHistorico.toString() + " -- Valores: " + esnImei); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listEsnImeis.add(rs.getString("FOLIO"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        return listEsnImeis.get(0);         
    }
    
    public String getComentario(Connection connection, String folio) throws SQLException{
    	logger.debug("Entrando a getComentario()");
    	
        List <String> listaComentarios = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT TO_CHAR(FECHA,'DD/MM/YYYY HH:MI:SS'), COMENTARIO FROM HISTESTATUS WHERE FOLIO = ? ORDER BY FECHA DESC ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, folio);
	        
	        logger.debug("getComentario(): " + sqlConsultaHistorico.toString() + " -- Valores: " + folio); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listaComentarios.add(rs.getString("COMENTARIO"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        return listaComentarios.get(0);         
    }
    
    public void updateStatusToSmart(Connection connection, String esnImei, String idEstatus, String folio, String cveUser) throws SQLException{
    	logger.debug("Entra a updateStatusToSmart Se actualizara el imei: "+ esnImei+" con folio: "+folio+" y el idEstatus: "+idEstatus);
    	String claveCadena = null;
    	
    	String query = " UPDATE FOLIOS SET IDESTATUS = ? WHERE ESNIMEI = ? AND FOLIO = ? ";
    	PreparedStatement ps = connection.prepareStatement(query.toString());    	
    		ps.setString(1, idEstatus);
    		ps.setString(2, esnImei);   
    		ps.setString(3, folio);  
    	int intResp = ps.executeUpdate();
    	
    	
        logger.debug("insertar updateStatusToSmart() - Resultado Query: " + intResp);   
        String comentario = "ACTUALIZACIÓN DE ESTATUS BY SISTEMAS R9";
        query = " INSERT INTO HISTESTATUS (FOLIO,FECHA,IDESTATUS,USUARIO,COMENTARIO,IDHISTUSUARIO) " +
        		" VALUES (?,SYSDATE, ?, ?, ?,null) ";
    	ps = connection.prepareStatement(query.toString());    	
    		ps.setString(1, folio);
    		ps.setString(2, idEstatus);
    		ps.setString(3, cveUser);
    		ps.setString(4, comentario);
    	
    	logger.debug(ps.toString());
    	intResp = ps.executeUpdate();
        logger.debug("insertar updateStatusToSmart - Resultado Query: " + intResp);
    }
    
    
    public Boolean verifyDiagnostic(Connection connection, String folio) throws SQLException{
    	logger.debug("Entrando a verifyDiasgnostic()");
    	
    	Boolean verificacion = false;
        List <String> listFolios = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT FOLIO FROM DIAGNOSTICO WHERE FOLIO = ?  ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, folio);
	        
	        logger.debug("activeUser(): " + sqlConsultaHistorico.toString() + " -- Valores: " + folio); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listFolios.add(rs.getString("FOLIO"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        if(!listFolios.isEmpty()){
        	verificacion = true;
        }        
        return verificacion;
    }
    
    public Boolean activeUser(Connection connection, String cveUsuario) throws SQLException{
    	logger.debug("Entrando a activeUser()");
    	
    	Boolean verificacion = false;
        List <String> listUsers = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT CVEUSUARIO FROM CATUSUARIO WHERE CVEUSUARIO = ? AND ACTIVO = 1 ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, cveUsuario.toUpperCase());
	        
	        logger.debug("activeUser(): " + sqlConsultaHistorico.toString() + " -- Valores: " + cveUsuario); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listUsers.add(rs.getString("CVEUSUARIO"));
	        }
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        if(!listUsers.isEmpty()){
        	verificacion = true;
        }
        return verificacion;         
    }
    
    
    public Boolean imeiExist(Connection connection, String esnImei) throws SQLException{
    	logger.debug("Entrando a imeiExist()");
    	
    	Boolean verificacion = false;
        List <String> listImeis = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT ESNIMEI FROM FOLIOS WHERE ESNIMEI = ? ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, esnImei);
	        
	        logger.debug("imeiExist(): " + sqlConsultaHistorico.toString() + " -- Valores: " + esnImei); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listImeis.add(rs.getString("ESNIMEI"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }
        if(!listImeis.isEmpty()){
        	verificacion = true;
        }        
        return verificacion;
    }
   
    public void updateLastLogIn(Connection connection, String cveUser) throws SQLException{
    	logger.debug("Entra a updateLastLogIn");
    	
    	String query = " UPDATE CATUSUARIO SET FECHALOG = SYSDATE WHERE CVEUSUARIO = ? ";
    	PreparedStatement ps = connection.prepareStatement(query.toString());    	
    		ps.setString(1, cveUser);
    	int intResp = ps.executeUpdate();
    	
   
        logger.debug("Actualiza última fecha de log in updateLastLogIn - Resultado Query: " + intResp);
    }
    
    
    public void insertDiagnosticToSmart(Connection connection, String folio, String nombre, String cveUser) throws SQLException{
    	logger.debug("Entra a insertDiagnosticToSmart");
    	
    	String query = " INSERT INTO DIAGNOSTICO (FOLIO,IDFALLA," +
    			" DIAGNOSTICO,USUARIODIAGNOSTICO,FECHADIAGNOSTICO," +
    			" IDGARANTIA,COMENGARANTIA,FALLAFUERAC,FECHAFUERACAJA,IDINCUMPLIMIENTO," +
    			" FECHAINCUMPLIMIENT,IDCSA,NOMMENSAJERO,FECHAENVIO,NOGUIA,COSTOCOTIZACION," +
    			" IDREINCIDENCIA,DIASCOMPENSACION,FECHARECEPCIONCSA,REPARACION,TIPOREPARACION," +
    			" FECHAREPARACION,FACTURAREPARACION,COSTO,REPEXPRESS,NUEVOESNIMEI,REVCONTROL," +
    			" FECHARECEPCION,FECHAREVISION,NOMASESORENTREGA,USUARIOREPARA,ACCESORIOSCSA," +
    			" USUARIOENVIA,COSTOIVA,USERENTREGA,IDCSA2,NOGUIA2,FECHAENVIO2,NOMENSAJERO2," +
    			" FECHARECEPCIONCSA2,DIASCOMPENSACION2,ACCESORIOSCSA2,IDREINCIDENCIA2,USUARIOENVIA2," +
    			" FECHARECEPCION2,CAUSANOENTREGA,ENVIADOADESC,FOLIOECAC,FALLAS,PRODUCTO8,SERIEPIN," +
    			" FACTURAREPARACION2,FOLIOECAC2,CVEMARCANUEVO,CVEMODELONUEVO) VALUES " +
    			" (? , null,null,null,null,null,null,null,null,null,null,null," +
    			" null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null," +
    			" ? , null,null,null,null," +
    			" ? , null,null,null,null,null,null,null,null,null,null,null,null,0,null,null,null,null,0,null,null) ";
    	
    	
    	PreparedStatement ps = connection.prepareStatement(query.toString());    	
    		ps.setString(1, folio);
    		ps.setString(2, nombre);
    		ps.setString(3, cveUser);
    	int intResp = ps.executeUpdate();
    	
   
        logger.debug("inserta -->insertDiagnosticToSmart - Resultado Query: " + intResp);
    }
    
    
    
    public String getNameByCveUser(Connection connection, String cveUsuario) throws SQLException{
    	logger.debug("Entrando a getNameByCveUser()");
    	
        List <String> listUsers = new ArrayList<String>();
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        sqlConsultaHistorico.append (" SELECT NOMBRECOMPLETO FROM CATUSUARIO WHERE CVEUSUARIO = ? ");

        PreparedStatement ps = null;        
        ResultSet rs = null;
        try {
	        ps = connection.prepareStatement(sqlConsultaHistorico.toString());
	        
	        ps.setString(1, cveUsuario);
	        
	        logger.debug("activeUser(): " + sqlConsultaHistorico.toString() + " -- Valores: " + cveUsuario); 
	        rs = ps.executeQuery();
	 
	        while (rs.next()) {
	        	listUsers.add(rs.getString("NOMBRECOMPLETO"));
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }              
        return listUsers.get(0);         
    }
    
    public List consultaGeneralTU(Connection con, String esnimei, String linea, 
    		String nomCliente, String app, String apm, String folio)
            throws SQLException {
            logger.debug("Entrando a consultaGeneralTU()");
            List foliosTU = new ArrayList ();            
            TelcelUpPrepagoVO datosPre = null;
            TelcelUpClienteVO datosCliente = null;
            
            TelcelUpPrepagoVO equipo = null;
            TelcelUpClienteVO cliente = null;
            TelcelUpSiniestrosVO siniestro1 = null;
            TelcelUpSiniestrosVO siniestro2 = null;
            
            StringBuffer sqlConsultaHistorico = new StringBuffer();
            sqlConsultaHistorico.append (" SELECT P.ACTIVO, P.IDCLIENTE, D.RFC, D.NOMBRE, D.APELLIDOPATERNO, D.APELLIDOMATERNO, D.CALLE, D.NUMEXTERIOR, D.NUMINTERIOR, D.COLONIA, D.CIUDAD, D.ESTADO, D.CP, D.EMAIL, D.TELCONTACTO1, D.TELCONTACTO2, " +
            " P.TELEFONO, P.ESNIMEI, P.MATERIAL7000, P.ICCID, P.MARCA, P.MODELO, P.COLOR, P.PRECIO, P.FOLIO, P.FECHAACTIMEI, P.FECHAALTASEGURO, P.NUMEROSINIESTROS, P.FECHABAJASEGURO, P.MOTIVOBAJA, " +
            " P.IMPORTEPRIMA, P.PRIMADEVUELTA, P.TIPO_OPERACION, P.CAC, P.REGION, P.USUARIOUNIVERSALALTA "+
            		" FROM TUPREPAGOZ P, TUDATOSCLIENTEZ D where P.IDCLIENTE = D.IDCLIENTE ");                                   
            
            if(!"".equals(esnimei) && esnimei!=null){
            	sqlConsultaHistorico.append(" AND P.ESNIMEI=? ");
            }
            
            if(!"".equals(linea) && linea!=null){
            	sqlConsultaHistorico.append(" AND P.TELEFONO=? ");
            }
            
            if(!"".equals(nomCliente) && nomCliente!=null){
            	sqlConsultaHistorico.append(" AND D.NOMBRE=? AND D.APELLIDOPATERNO=? AND D.APELLIDOMATERNO=? ");
            }
            
            if(!"".equals(folio) && folio!=null){
            	sqlConsultaHistorico.append(" AND P.FOLIO = ? ");
            }
            
            sqlConsultaHistorico.append(" ORDER BY P.FECHAALTASEGURO DESC");                        
                                    
            PreparedStatement ps = null;        
            ResultSet rs = null;
            try {
    	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
    	            	        
    	        Integer contar = 1; 
    	            	        
    	        if(!"".equals(esnimei) && esnimei!=null){    	        	
    	        	ps.setString(contar, esnimei);
    	        	contar++;
    	        }
    	        if(!"".equals(linea) && linea!=null){    	        	
    	        	ps.setString(contar, linea);
    	        	contar++;
    	        }
    	        if(!"".equals(nomCliente) && nomCliente!=null){    	        	
    	        	ps.setString(contar, nomCliente);
    	        	contar++;
    	        	ps.setString(contar, app);
    	        	contar++;
    	        	ps.setString(contar, apm);
    	        	contar++;
    	        }
    	        if(!"".equals(folio) && folio!=null){    	        	
    	        	ps.setString(contar, folio);
    	        	contar++;
    	        }
    	        
    	        logger.debug("consultaGeneralTU(): " +
    	                sqlConsultaHistorico.toString() + " -- Valores: " ); 
    	        rs = ps.executeQuery();    	        
    	        while (rs.next()) {    	        	    	        		
    	        	equipo = new TelcelUpPrepagoVO();  
    	        	cliente = new TelcelUpClienteVO();
    	        	siniestro1 = new TelcelUpSiniestrosVO();
    	        	siniestro2 = new TelcelUpSiniestrosVO();
    	        	    	        	
     	        	equipo.setLineaCliente(rs.getString("TELEFONO"));
     	        	equipo.setEsnImei(rs.getString("ESNIMEI"));
     	        	equipo.setIccid(rs.getString("ICCID"));
     	        	equipo.setMaterial7000(rs.getString("MATERIAL7000"));
     	        	equipo.setMarca(rs.getString("MARCA"));
     	        	equipo.setModelo(rs.getString("MODELO"));
     	        	equipo.setColor(rs.getString("COLOR"));
     	        	equipo.setFechaActivacionString(rs.getString("FECHAACTIMEI"));
     	        	equipo.setFechaAltaSeguroString(rs.getString("FECHAALTASEGURO"));
     	        	equipo.setFechaBajaSeguroString(rs.getString("FECHABAJASEGURO"));   
     	        	if(rs.getString("FECHABAJASEGURO")!= null){
     	        		equipo.setActivo(1);
     	        	}else if(rs.getString("ACTIVO").equals("1")){
     	        		equipo.setActivo(1);
     	        	}else{
     	        		equipo.setActivo(0);
     	        	}
     	        	equipo.setImportePrima(rs.getString("IMPORTEPRIMA"));
     	        	equipo.setPrimaDevuelta(rs.getString("PRIMADEVUELTA"));
     	        	equipo.setPrecioEquipo(rs.getString("PRECIO"));
     	        	equipo.setUsuarioAlta(rs.getString("USUARIOUNIVERSALALTA"));
     	        	equipo.setFolioSertec(rs.getString("FOLIO"));
     	        	equipo.setCac(rs.getString("CAC"));
     	        	equipo.setRegion(rs.getString("REGION"));
     	        	equipo.setTipoOperacion(rs.getString("TIPO_OPERACION")); 
     	        	equipo.setMotivoBaja(rs.getString("MOTIVOBAJA"));
     	        	equipo.setNumSiniestros(rs.getInt("NUMEROSINIESTROS"));
     	        	//Datos Cliente
     	        	cliente.setIdCliente(Integer.valueOf(rs.getString("IDCLIENTE")));
     	        	Integer idCliente = Integer.valueOf(rs.getString("IDCLIENTE"));
     	        	cliente.setNombre(rs.getString("NOMBRE"));
     	        	cliente.setApat(rs.getString("APELLIDOPATERNO"));
     	        	cliente.setAmat(rs.getString("APELLIDOMATERNO"));
     	        	cliente.setCalle(rs.getString("CALLE"));
     	        	cliente.setNumExt(rs.getString("NUMEXTERIOR"));
     	        	cliente.setNumInt(rs.getString("NUMINTERIOR"));
     	        	cliente.setCp (rs.getString("CP"));
     	        	cliente.setColonia(rs.getString("COLONIA"));;
     	        	cliente.setEdo(rs.getString("ESTADO"));
     	        	cliente.setCiudad(rs.getString("CIUDAD"));
     	        	cliente.setEmail(rs.getString("EMAIL"));
     	        	cliente.setRFC(rs.getString("RFC"));
     	        	cliente.setTelcon1(rs.getString("TELCONTACTO1"));
     	        	cliente.setTelcon2(rs.getString("TELCONTACTO2"));
     	        	
     	        	//Seteamos cliente a linea
     	        	equipo.setCliente(cliente);
     	        	//##################################################################
     	        	//Vamos por sus siniestros
     	        	ArrayList<String[]> lista = new ArrayList<String[]>();
     	        	sqlConsultaHistorico.setLength(0);
     	        	PreparedStatement ns = null;        
     	            ResultSet ms = null;
     	        	
     	        	sqlConsultaHistorico.append("SELECT fechapago,foliosertec FROM TUPAGOSZ where idcliente = ? order by fechapago");
     	    	        	
     	        	ns = con.prepareStatement(sqlConsultaHistorico.toString());
     	        	ns.setInt(1, idCliente);
     	        	ms = ns.executeQuery();
     	        	
     	        	while (ms.next()) {
     	        		String [] sin= new String[2];
     	        		sin[0]=ms.getString("fechapago");
     	        		sin[1]=ms.getString("foliosertec");	
     	        		logger.debug("PAGODATE: "+sin[0]);
     	        		logger.debug("FOLIO: "+sin[1]);
     	        		lista.add(sin);
     	        	}
    	 	   		
     	        	if(lista.size()>0){
     	        		if(lista.size()==1){
        	 	   			logger.debug("1 Siniestro. "+lista.get(0)[0]+" "+lista.get(0)[1]);
        	 	   			siniestro1.setFechaSiniestro(lista.get(0)[0]);
        	 	   			siniestro1.setFolioSertec(lista.get(0)[1]);
        	 	   			siniestro2.setFechaSiniestro("");
        	 	   			siniestro2.setFolioSertec("");
        	 	   			equipo.setSiniestro1(siniestro1);
        	 	   			equipo.setSiniestro2(siniestro2); 
        	 	   		}
        	 	   		else{
        	 	   			logger.debug("2 Siniestros. "+lista.get(0)[0]+" "+lista.get(0)[1]+" y "+lista.get(1)[0]+" "+lista.get(1)[1]);
        		 	   		siniestro1.setFechaSiniestro(lista.get(0)[0]);
        	 	   			siniestro1.setFolioSertec(lista.get(0)[1]);
        		 	   		siniestro2.setFechaSiniestro(lista.get(1)[0]);
        	 	   			siniestro2.setFolioSertec(lista.get(1)[1]);
        	 	   			equipo.setSiniestro1(siniestro1);
        	 	   			equipo.setSiniestro2(siniestro2); 
        	 	   		}     	        		         	        	
     	        	}else{
     	        		siniestro1.setFechaSiniestro("");
    	 	   			siniestro1.setFolioSertec("");
    	 	   			siniestro2.setFechaSiniestro("");
    	 	   			siniestro2.setFolioSertec("");
    	 	   			equipo.setSiniestro1(siniestro1);
    	 	   			equipo.setSiniestro2(siniestro2);
     	        	}
    	 	   		
    	 	   		    	 	   		
    	 	   		//##################################################################
     	        	
     	        	foliosTU.add(equipo);
    	        }
    	        	            	            	      	        	              		        		    	        
            } finally {
            	if(ps!=null){
            		ps.close();
            	}        	
            	if(rs!=null){
            		rs.close();
            	}
            }       
            logger.debug("Listas generadas: "+foliosTU.size());	
            return foliosTU;                       
        }
    
    public FolioVO consultaPaperless(Connection con, FolioVO folio) throws SQLException{
    	logger.debug("Entra a consultaPaperless()");
    	PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuilder sqlConsultaFolio = new StringBuilder(" SELECT FOLIO, RFC, FOLIOFILENET, HOMOCLAVE, TELEFONO FROM FOLIOS ");
        if (folio.getFolio()!=null) {
        	sqlConsultaFolio.append(" WHERE FOLIO = ? ");
        	if (folio.getTelefono()!=null) {
	        	sqlConsultaFolio.append(" AND TELEFONO = ? ");	        	
	        }
        }else{
        	if (folio.getTelefono()!=null) {
	        	sqlConsultaFolio.append(" WHERE TELEFONO = ? ");	        
	        }
        }
        sqlConsultaFolio.append(" ORDER BY FECHAALTA ASC ");
        logger.debug(sqlConsultaFolio.toString());
        ps = con.prepareStatement(sqlConsultaFolio.toString());
        if (folio.getFolio()!=null) {
        	logger.debug("FOLIO" + folio.getFolio());
        	ps.setString(1, folio.getFolio());        		       	        
	        if(folio.getTelefono()!=null){
	        	logger.debug("FOLIO + TELEFONO");
	        	ps.setString(2, folio.getTelefono());
	        }	        
        }else{        	
	        if(folio.getTelefono()!=null){
	        		logger.debug("TELEFONO " + folio.getTelefono());
	        		ps.setString(1, folio.getTelefono());	        
	        }
        }        
        rs = ps.executeQuery();        
        while (rs.next()) {            
        	folio.setFolioFilenet(rs.getString("FOLIOFILENET"));        	
        	folio.setFolio(rs.getString("FOLIO"));
        	folio.setRfc(rs.getString("RFC") + rs.getString("HOMOCLAVE"));
        	folio.setTelefono(rs.getString("TELEFONO"));
        }  
        if(folio.getFolio()!=null){
        	sqlConsultaFolio = new StringBuilder(" SELECT RFC, FOLIOFILENET, HOMOCLAVE FROM DIAGNOSTICO WHERE FOLIO = ?  ");
        	ps = con.prepareStatement(sqlConsultaFolio.toString());
        	ps.setString(1, folio.getFolio());
        	rs = ps.executeQuery();        
            while (rs.next()) {            
            	folio.setFolioFilnetDiagnostico(rs.getString("FOLIOFILENET"));     
            	folio.setRfcDiagnostico(rs.getString("RFC") + rs.getString("HOMOCLAVE"));
            }
        }
    	return folio;
    	
    }
    


// Método para revisar si el folio tiene un nuevo IMEI asignado en BD y devuelve su valor
public String consultaNuevoESNImei (Connection con, String folio) throws SQLException{
    	
    	logger.debug("Entra al método validateNuevoESNImei()");
    	
    	PreparedStatement ps = null;
    	ResultSet rs = null;
    	
    	String sql = "SELECT NUEVOESNIMEI FROM diagnostico WHERE folio = ?";
    	
    	String nuevoesimei = "";
    	
    	 try {
    		 
	    	ps = con.prepareStatement(sql);
	    	ps.setString(1, folio);    		 
			
			rs = ps.executeQuery();
			
			if (rs.next()) {
			    nuevoesimei = rs.getString("NUEVOESNIMEI");
			    logger.debug("NUEVO IMEI asignado: " + nuevoesimei);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
		}
    	 
    	 logger.debug("Saliendo del método validateNuevoESNImei()");
    	 
    	 return nuevoesimei;
    }
}
