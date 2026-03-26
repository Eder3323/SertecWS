package com.sertec.gscrm.dicrm.sertec.dao;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.ReporteVO;

public class FoliosDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(FoliosDAO.class);
    
    /**Metodo que averigua si el folio ha estado en cierto estatus con anterioridad
     * @param con Conexion a la bd
     * @param folioVO folio que se va a consultar
     * @param idEstatus estatus que se quiere verificar
     * @return boolean true si el folio si ha estado en el estatus indicado
     * @throws SQLException Excepcion de base de datos
     */
    public boolean haEstadoEnEstatus(Connection con, FolioVO folioVO, Integer idEstatus)
        throws SQLException {
        boolean haEstado = false;
        logger.debug("haEstadoEnEstatus() - entrando al metodo haEstadoEnEstatus()");
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        //se verifica si el folio ha estado en el estatus actual (folioVO.idEstatus)
	        String query = "SELECT IDESTATUS FROM  HISTESTATUS WHERE FOLIO = ? " +
	            "AND IDESTATUS = ?";
	        logger.debug("haEstadoEnEstatus() - Query Ejecutado" + query + ", Valores" +
	                "; " + folioVO.getFolio() + "," + idEstatus);
	        ps = con.prepareStatement(query);
	        agregarPs(1, ps, folioVO.getFolio(), String.class);
	        agregarPs(2, ps, idEstatus, Integer.class);
	        
	        rs = ps.executeQuery(); 
	        haEstado = rs.next() ? true : false;
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        logger.debug("haEstadoEnEstatus() - en dao, saliendo de metodo");        
        return haEstado;
    }
    
    
    /**Metodo que averigua si el folio ha estado en cierto estatus con anterioridad
     * @param con Conexion a la bd
     * @param folioVO folio que se va a consultar
     * @param idEstatus estatus que se quiere verificar
     * @return boolean true si el folio si ha estado en el estatus indicado
     * @throws SQLException Excepcion de base de datos
     */
    public boolean haEstadoEnEstatus(Connection con, FolioVO folioVO, Integer estatus[])
        throws SQLException {
        boolean haEstado = false;
        String valores = "";
        logger.debug("haEstadoEnEstatus() - entrando al metodo haEstadoEnEstatus()");
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        //se verifica si el folio ha estado en una lista de Estatus
	        String query = "SELECT IDESTATUS, COMENTARIO FROM  HISTESTATUS WHERE FOLIO = ? " +
	            "AND IDESTATUS IN(";
	        for(int i=0; i<estatus.length; i++){
	        	query += estatus[i].toString() + ",";
	        	valores += estatus[i].toString() + ",";
	        }
	        
	        query = query.substring(0, query.length()-1) + ")";
	        
	        logger.debug("haEstadoEnEstatus() - Query Ejecutado" + query + ", Valores" +
	                "; " + folioVO.getFolio() + "," + valores);
	        
	        ps = con.prepareStatement(query);
	        agregarPs(1, ps, folioVO.getFolio(), String.class);
	        
	        rs = ps.executeQuery(); 
	        haEstado = rs.next() ? true : false;
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        logger.debug("haEstadoEnEstatus() - en dao, saliendo de metodo");        
        return haEstado;
    }
    
    /**Metodo que averigua si el folio ha estado en cierto estatus con anterioridad
     * @param con Conexion a la bd
     * @param folioVO folio que se va a consultar
     * @param idEstatus estatus que se quiere verificar
     * @return boolean true si el folio si ha estado en el estatus indicado
     * @throws SQLException Excepcion de base de datos
     */
    public boolean haEstadoEnEstatusParaSAP(Connection con, FolioVO folioVO, Integer estatus[])
        throws SQLException {
        boolean haEstado = false;
        String valores = "";
        logger.debug("haEstadoEnEstatus() - entrando al metodo haEstadoEnEstatus()");
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        //se verifica si el folio ha estado en una lista de Estatus
	        String query = "SELECT IDESTATUS, COMENTARIO FROM  HISTESTATUS WHERE FOLIO = ? " +
	            "AND IDESTATUS IN(";
	        for(int i=0; i<estatus.length; i++){
	        	query += estatus[i].toString() + ",";
	        	valores += estatus[i].toString() + ",";
	        }
	        
	        query = query.substring(0, query.length()-1) + ")";
	        
	        logger.debug("haEstadoEnEstatus() - Query Ejecutado" + query + ", Valores" +
	                "; " + folioVO.getFolio() + "," + valores);
	        
	        ps = con.prepareStatement(query);
	        agregarPs(1, ps, folioVO.getFolio(), String.class);
	        
	        rs = ps.executeQuery(); 
	        int ocurrencias = 0;
	        while (rs.next()) {
	        	if (rs.getString("COMENTARIO").indexOf("ENTRADA AL ALMACEN (") > 0)
	        		ocurrencias++;
	        }
	        if (ocurrencias > 0)
	        	haEstado = true;
	        else 
	        	haEstado = false;
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        logger.debug("haEstadoEnEstatus() - en dao, saliendo de metodo");        
        return haEstado;
    }
    
    /**
     * Verifica si el folio ha regresado entre estatus especificos seguns las
     * propiedades del VO idEstatus e idEstatusanterior
     * 
     * @param folioVO El folio a verificar
     * @param con conexion a la base de datos
     * 
     * @return boolean si el folio ha regresado entre los estatus definidos
     * 
     * @throws SQLException Excepcion de SQL
     */
    public boolean haRegresadoEstatus(Connection con, FolioVO folioVO) 
        throws SQLException {
        logger.debug("haRegresadoEstatus() - en dao, entrando al metodo " + folioVO.getIdEstatus());
        PreparedStatement ps = null;
        ResultSet rs = null;
        //XXX  [UZZIEL]  REVISAR EL BUG  =)  POR EL ESTATUS DE RECEPCION DE EQUIPO        
        try {
	        String query = "SELECT IDESTATUS FROM  HISTESTATUS WHERE FOLIO = ? " +
	            " AND IDESTATUS = ?";
	        logger.debug("haRegresadoEstatus() - Query Ejecutado" + query + ", Valores" +
	                "; " + folioVO.getFolio() + "," + folioVO.getIdEstatus());
	        ps = con.prepareStatement(query);
	        agregarPs(1, ps, folioVO.getFolio(), String.class);
	        agregarPs(2, ps, folioVO.getIdEstatus(), Integer.class);
	       
	        rs = ps.executeQuery();    
	        if (rs.next()) {
	            //y si ha estado mas de una ves en el folio anterior
	            query = "SELECT COUNT(IDESTATUS) FROM  HISTESTATUS WHERE FOLIO = ? " +
	                " AND IDESTATUS = ?";
	            logger.debug("haRegresadoEstatus() - Query Ejecutado" + query + ", Valores" +
	                "; " + folioVO.getFolio() + "," + folioVO.getIdEstatusAnterior());
	            ps = con.prepareStatement(query);
	            agregarPs(1, ps, folioVO.getFolio(), String.class);
	            agregarPs(2, ps, folioVO.getIdEstatusAnterior(), Integer.class);
	            rs = ps.executeQuery();
	            if (rs.next()) {
	                if (rs.getInt(1) > 1) {
	                    return true;
	                }
	            }
	        }        
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        logger.debug("haRegresadoEstatus() - en dao, saliendo de metodo");        
        return false;
    }
    
    /**
     * Método para obtener los folios en incumplimiento
     *
     * @param fecha1 Fecha
     * @param fecha2 Fecha
     * @param estatus Estatus del folio
     *
     * @return List lista de folios en incumplimiento
     */
    public List muestraFoliosIncumplimiento(Date fecha1, Date fecha2, Integer estatus) {
        List resultados = new LinkedList();

        return resultados;
    }

    /**
     * Metodo para inserción de un folio
     *
     * @param con : Conexion a la Base de Datos
     * @param vo : Bean que contiene la información del Folio a insertar
     *
     * @return cadena del No. de folio insertado
     *
     * @throws SQLException Excepción de Sql
     */
    public Object insertar(Connection con, Object vo) throws SQLException {
        FolioVO folioVO = (FolioVO) vo;
        String retorno = folioVO.getFolio();
        logger.debug("insertar() - folioVO: " + folioVO);

        PreparedStatement ps = null;
        StringBuffer cadenaLog = new StringBuffer("");
        
        boolean indicadorInsert = true;
        String fechaAltaFolio;
        try {
	        StringBuffer sqlInsertaFolio = new StringBuffer("INSERT INTO FOLIOS ( FOLIO,  ");
	        sqlInsertaFolio.append(" NIP, IDESTATUS, ESNIMEI, CVEOFICINADEVENTAS, REGION,");
	        sqlInsertaFolio.append(" CVEMARCA, CVEMODELO, PLATAFORMA, VENDIDO, FECHAFACTURACION,");
	        sqlInsertaFolio.append(" ESTATUSSERIE, NUMFACTURA, CVEPROVEEDOR, COMENTARIOSAP, TELEFONO,");
	        sqlInsertaFolio.append(" REGIONTEL, IDDISTRIBUIDOR, IDTIPOCLIENTE,   CLIENTE,");
	        sqlInsertaFolio.append(" FECHAACTIVACION, TELCON1, TELCON2,  EXT1, EXT2,");
	        sqlInsertaFolio.append(" EMAIL, ICCID, FALLA, ACCESORIOS,");
	        sqlInsertaFolio.append(" NOTA, IDEQUIPODEPRESTAMO, FECHAPRESTAMO, USUARIOPRESTAMO, ");
	        sqlInsertaFolio.append(" FECHADEVOLUCION, FECHAENTREGA, USUARIOENTREGA, IDANTENA, ");
	        sqlInsertaFolio.append(" IDCARCAZA, IDDISPLAY, IDTECLADO, ");	
	        sqlInsertaFolio.append(" DESCEDOFISICO, FECHAALTA,  USUARIOALTA, NOMBREFACTURASAP, " +
	                "FOLIOPADRE, FOLIOMASIVO, EPOPRESTAMOCSA,  CACSEGUIMIENTO, MATERIAL, ALMACEN, MAT9000, " +
	                " ASESORIAS, TIPOASESORIA, FECHAACTIVACIONIMEI, CLAIMID, FOLIOASURION, PAYMENTS, PAYMENTD, FOLIOSMART, IDCAMARAT, IDBOTONESL, IDSENSORH)");
	        sqlInsertaFolio.append(" VALUES (?,?,?,?,?,?," + "?,?,?,?,?," + "?,?,?,?,?," + "?,?,?,?," +
	            "?,?,?,?,?," + "?,?,?,?," + "?,?,?,?,?,?,?,?," + "?,?,?," + "?,?,?," + "?,?,?,?,?,?,?,?, ? , ?, ?, ?, ? ,?,?,?,?,?,?)");
	
	        ps = con.prepareStatement(sqlInsertaFolio.toString());
	
	        logger.debug("insertar() - Folio a Insertar: " + folioVO.getFolio());
	        agregarInsertar(folioVO, ps, cadenaLog);
	
	        cadenaLog.append(folioVO.getDescEdoFisico() + ", " + 
	            new java.sql.Date(DateUtil.getFechaActualMillis(folioVO.getDiferenciaHoraria())) + 
	            ", " + folioVO.getUsuarioAlta() + ", " + folioVO.getNombreFacturaSap() + ", " + folioVO.getFechaActivacionImei());
	
	        logger.debug("insertar() - Query: " + sqlInsertaFolio.toString() + 
	                " -- Valores: " + cadenaLog);
	
	        int intResp = ps.executeUpdate();
	        logger.debug("insertar() - Resultado Query: " + intResp);
        } 
        finally {
        	ps.close();
        }
        return retorno;
    }

    /**
     * @param folioVO
     * @param ps
     * @param cadenaLog
     * @throws SQLException
     */
    private void agregarInsertar(FolioVO folioVO, PreparedStatement ps, 
        StringBuffer cadenaLog) throws SQLException {
        agregarPs(1, ps, folioVO.getFolio(), String.class);
        agregarPs(2, ps, folioVO.getNip(), Integer.class);
        agregarPs(3, ps, folioVO.getIdEstatus(), Integer.class);
        agregarPs(4, ps, folioVO.getEsnImei(), String.class);
        agregarPs(5, ps, folioVO.getCveOficinaDeVentas(), String.class);
        agregarPs(6, ps, folioVO.getRegion(), String.class);
        agregarPs(7, ps, folioVO.getCveMarca(), String.class);
        agregarPs(8, ps, folioVO.getCveModelo(), String.class);
        agregarPs(9, ps, folioVO.getPlataforma(), Integer.class);
        agregarPs(10, ps, folioVO.getVendido(), String.class);
        
        cadenaLog.append(folioVO.getFolio() + ", " + folioVO.getNip() + 
            ", " + folioVO.getIdEstatus() + ", " + folioVO.getEsnImei() + 
            ", " + folioVO.getCveOficinaDeVentas() + ", " + folioVO.getRegion() + 
            ", " + folioVO.getCveMarca() + ", " + folioVO.getCveModelo() + 
            ", " + folioVO.getPlataforma() + ", " + folioVO.getVendido() + ", ");

        agregarPs(11, ps, folioVO.getFechaFacturacion(), java.util.Date.class);
        agregarPs(12, ps, folioVO.getEstatusSerie(), String.class);
        agregarPs(13, ps, folioVO.getNumFactura(), String.class);
        agregarPs(14, ps, folioVO.getCveProveedor(), String.class);
        agregarPs(15, ps, folioVO.getComentarioSap(), String.class);
        agregarPs(16, ps, folioVO.getTelefono(), String.class);
        agregarPs(17, ps, folioVO.getRegionTel(), Integer.class);
        agregarPs(18, ps, folioVO.getIdDistribuidor(), Integer.class);
        agregarPs(19, ps, folioVO.getIdTipoCliente(), Integer.class);
        agregarPs(20, ps, folioVO.getCliente(), String.class);
        
        cadenaLog.append(folioVO.getFechaFacturacion() + ", " + folioVO.getEstatusSerie() + 
            ", " + folioVO.getNumFactura() + ", " + folioVO.getCveProveedor() + 
            ", " + folioVO.getComentarioSap() + ", " + folioVO.getTelefono() + 
            ", " + folioVO.getRegionTel() + ", " + folioVO.getIdDistribuidor() + 
            ", " + folioVO.getIdTipoCliente() + ", " + folioVO.getCliente() + ", ");
        
        agregarPs(21, ps, folioVO.getFechaActivacion(), java.util.Date.class);
        agregarPs(22, ps, folioVO.getTelCon1(), String.class);
        agregarPs(23, ps, folioVO.getTelCon2(), String.class);
        agregarPs(24, ps, folioVO.getExt1(), String.class);
        agregarPs(25, ps, folioVO.getExt2(), String.class);
        agregarPs(26, ps, folioVO.getEmail(), String.class);
        agregarPs(27, ps, folioVO.getIccid(), String.class);
        agregarPs(28, ps, folioVO.getFalla(), String.class);
        agregarPs(29, ps, folioVO.getAccesorios(), String.class);
        agregarPs(30, ps, folioVO.getNota(), String.class);
        
        cadenaLog.append(folioVO.getFechaActivacion() + ", " + folioVO.getTelCon1() + 
            ", " + folioVO.getTelCon2() + ", " + folioVO.getExt1() + 
            ", " + folioVO.getExt2() + ", " + folioVO.getEmail() + 
            ", " + folioVO.getIccid() + ", " + folioVO.getFalla() + 
            ", " + folioVO.getAccesorios() + ", " + folioVO.getNota() + ", ");
        
        agregarPs(31, ps, folioVO.getIdEquipoDePrestamo(), Integer.class);
        agregarPs(32, ps, folioVO.getFechaPrestamo(), java.util.Date.class);
        agregarPs(33, ps, folioVO.getUsuarioPrestamo(), String.class);
        agregarPs(34, ps, folioVO.getFechaDevolucion(), java.util.Date.class);
        agregarPs(35, ps, folioVO.getFechaEntrega(), java.util.Date.class);
        agregarPs(36, ps, folioVO.getUsuarioEntrega(), String.class);
        agregarPs(37, ps, folioVO.getIdAntena(), Integer.class);
        agregarPs(38, ps, folioVO.getIdCarcaza(), Integer.class);
        agregarPs(39, ps, folioVO.getIdDisplay(), Integer.class);
        agregarPs(40, ps, folioVO.getIdTeclado(), Integer.class);
        agregarPs(60, ps, folioVO.getIdCamaraT(), Integer.class);
        agregarPs(61, ps, folioVO.getIdBotonesL(), Integer.class);
        agregarPs(62, ps, folioVO.getIdSensorH(), Integer.class);

        cadenaLog.append(folioVO.getIdEquipoDePrestamo() + ", " + 
            folioVO.getFechaPrestamo() + 
            ", " + folioVO.getUsuarioPrestamo() + ", " + folioVO.getFechaDevolucion() + 
            ", " + folioVO.getFechaEntrega() + ", " + folioVO.getUsuarioEntrega() + 
            ", " + folioVO.getIdAntena() + ", " + folioVO.getIdCarcaza() + 
            ", " + folioVO.getIdDisplay() + ", " + folioVO.getIdTeclado() + 
            ", " + folioVO.getIdCamaraT() + ", " + folioVO.getIdBotonesL() + 
            ", " + folioVO.getIdSensorH() + ", ");
            
        agregarPs(41, ps, folioVO.getDescEdoFisico(), String.class);
        agregarPs(42, ps, new java.sql.Date(
                DateUtil.getFechaActualMillis(folioVO.getDiferenciaHoraria())), Timestamp.class);
        agregarPs(43, ps, folioVO.getUsuarioAlta(), String.class);
        agregarPs(44, ps, folioVO.getNombreFacturaSap(), String.class);
        agregarPs(45, ps, folioVO.getFolioPadre(), String.class);
        agregarPs(46, ps, folioVO.getFolioMasivo(), String.class);
        agregarPs(47, ps, folioVO.getEpoPrestamoCsa(), String.class);
        agregarPs(48, ps, folioVO.getCacSeguimiento(), String.class);
        agregarPs(49, ps, folioVO.getMaterial(), String.class);
        agregarPs(50, ps, folioVO.getAlmacen(), String.class);
        if (folioVO.getMaterial9000() != null && !"".equals(folioVO.getMaterial9000())) { 
        	NumberFormat formatoRev = new DecimalFormat("000000000000000000");
        	String materialFormateado = formatoRev.format(Double.parseDouble(folioVO.getMaterial9000()));
        	agregarPs(51, ps, materialFormateado, String.class);
        } else {
        	agregarPs(51, ps, folioVO.getMaterial9000(), String.class);
        }
        agregarPs(52, ps, folioVO.getComentarioAsesoria(), String.class);
        agregarPs(53, ps, folioVO.getCveTipoAsesoria(), String.class);
        agregarPs(54, ps, folioVO.getFechaActivacionImei(), java.util.Date.class);
        agregarPs(55, ps, folioVO.getCalimid(), String.class);
        agregarPs(56, ps, folioVO.getFolioAsurion(), String.class);
        agregarPs(57, ps, folioVO.getPaymentStatus(), String.class);
        agregarPs(58, ps, folioVO.getPaymentDate(), String.class);
        agregarPs(59, ps, folioVO.getFolioSmart(), String.class);
        
        
    }

    /**
     * VIB3CC6 Este metodo actualiza el estatus de un folio
     *
     * @param con conexión para realizar la consulta
     * @param vo con los valores a utilizar
     *
     * @throws SQLException Excepción de Sql
     *
     * @see com.telcel.gscrm.dlyscrm.sertec.infraestructura.integracion.DAO#actualizar
     *      (java.sql.Connection, java.lang.Object)
     */
    public synchronized void actualizar(Connection con, Object vo) throws SQLException {
        FolioVO folioVO = (FolioVO) vo;
       
        PreparedStatement ps = null;
        StringBuffer cadenaLog = new StringBuffer("");
        
        logger.debug("Entrando al metodo actualizar() ");
        logger.debug("Datos del FolioVO: " + folioVO + " ID a actualizar: " + folioVO.getFolio());
        int contador = 1;
        try {
	        StringBuffer sqlUpdateFolio = new StringBuffer("UPDATE FOLIOS SET ");
	
	        llenarCadenaUpdateFolio1(folioVO, sqlUpdateFolio);
	        llenarCadenaUpdateFolio2(folioVO, sqlUpdateFolio);
	        
	        sqlUpdateFolio.deleteCharAt(sqlUpdateFolio.length() - 1);
	
	        sqlUpdateFolio.append(" WHERE FOLIO = ?");
	
	        /** ***************************************************** */
	        ps = con.prepareStatement(sqlUpdateFolio.toString());
	
	
	        contador = llenarAgregarPsActualizarPar1(folioVO, ps, contador, cadenaLog);
	        contador = llenarAgregarPsActualizarPar2(folioVO, ps, contador, cadenaLog);
	        contador = llenarAgregarPsActualizarPar3(folioVO, ps, contador, cadenaLog);
	        
	        cadenaLog = cadenaLog.delete(cadenaLog.length() - 2, cadenaLog.length());
	
	        logger.debug("actualizar() - Query generado: " + sqlUpdateFolio.toString() + 
	                " -- Valores: " + cadenaLog);
	        
	        if (contador > 1) {
	            int intResp = ps.executeUpdate();
	        }
        } catch (Exception e){
        	e.printStackTrace();
        } 
        finally {
        	ps.close();
        }
    }

    /**
     * @param folioVO
     * @param ps
     * @param contador
     *
     * @return
     *
     * @throws SQLException
     */
    private int llenarAgregarPsActualizarPar1(FolioVO folioVO, 
        PreparedStatement ps, int contador, StringBuffer cadenaLog)
        throws SQLException {

        if (folioVO.getIdEstatus() != null) {
            agregarPs(contador++, ps, folioVO.getIdEstatus(), Integer.class);
            cadenaLog.append(folioVO.getIdEstatus() + ", ");
        }

        if (folioVO.getEsnImei() != null) {
            agregarPs(contador++, ps, folioVO.getEsnImei(), String.class);
            cadenaLog.append(folioVO.getEsnImei() + ", ");
        }

        if (folioVO.getCveMarca() != null) {
            agregarPs(contador++, ps, folioVO.getCveMarca(), String.class);
            cadenaLog.append(folioVO.getCveMarca() + ", ");
        }

        if (folioVO.getCveModelo() != null) {
            agregarPs(contador++, ps, folioVO.getCveModelo(), String.class);
            cadenaLog.append(folioVO.getCveModelo() + ", ");
        }

        if (folioVO.getPlataforma() != null) {
            agregarPs(contador++, ps, folioVO.getPlataforma(), Integer.class);
            cadenaLog.append(folioVO.getPlataforma() + ", ");
        }

        if (folioVO.getVendido() != null) {
            agregarPs(contador++, ps, folioVO.getVendido(), String.class);
            cadenaLog.append(folioVO.getVendido() + ", ");
        }

        if (folioVO.getFechaFacturacion() != null) {
            agregarPs(contador++, ps, folioVO.getFechaFacturacion(), Date.class);
            cadenaLog.append(folioVO.getFechaFacturacion() + ", ");
        }

        if (folioVO.getEstatusSerie() != null) {
            agregarPs(contador++, ps, folioVO.getEstatusSerie(), String.class);
            cadenaLog.append(folioVO.getEstatusSerie() + ", ");
        }

        if (folioVO.getNumFactura() != null) {
            agregarPs(contador++, ps, folioVO.getNumFactura(), String.class);
            cadenaLog.append(folioVO.getNumFactura() + ", ");
        }

        if (folioVO.getCveProveedor() != null) {
            agregarPs(contador++, ps, folioVO.getCveProveedor(), String.class);
            cadenaLog.append(folioVO.getCveProveedor() + ", ");
        }

        if (folioVO.getComentarioSap() != null) {
            agregarPs(contador++, ps, folioVO.getComentarioSap(), String.class);
            cadenaLog.append(folioVO.getComentarioSap() + ", ");
        }

        if (folioVO.getTelefono() != null) {
            agregarPs(contador++, ps, folioVO.getTelefono(), String.class);
            cadenaLog.append(folioVO.getTelefono() + ", ");
        }

        if (folioVO.getRegionTel() != null) {
            agregarPs(contador++, ps, folioVO.getRegionTel(), Integer.class);
            cadenaLog.append(folioVO.getRegionTel() + ", ");
        }

        if (folioVO.getIdDistribuidor() != null) {
            agregarPs(contador++, ps, folioVO.getIdDistribuidor(), Integer.class);
            cadenaLog.append(folioVO.getIdDistribuidor() + ", ");
        }


        return contador;
    }

    /**
     * @param folioVO
     * @param ps
     * @param contador
     *
     * @return
     *
     * @throws SQLException
     */
    private int llenarAgregarPsActualizarPar2(FolioVO folioVO, 
        PreparedStatement ps, int contador, StringBuffer cadenaLog)
        throws SQLException {

        if (folioVO.getIdTipoCliente() != null) {
            agregarPs(contador++, ps, folioVO.getIdTipoCliente(), Integer.class);
            cadenaLog.append(folioVO.getIdTipoCliente() + ", ");
        }

        if (folioVO.getCliente() != null) {
            agregarPs(contador++, ps, folioVO.getCliente(), String.class);
            cadenaLog.append(folioVO.getCliente() + ", ");
        }

        if (folioVO.getFechaActivacion() != null) {
            agregarPs(contador++, ps, folioVO.getFechaActivacion(), Date.class);
            cadenaLog.append(folioVO.getFechaActivacion() + ", ");
        }

        if (folioVO.getTelCon1() != null) {
            agregarPs(contador++, ps, folioVO.getTelCon1(), String.class);
            cadenaLog.append(folioVO.getTelCon1() + ", ");
        }

        if (folioVO.getTelCon2() != null) {
            agregarPs(contador++, ps, folioVO.getTelCon2(), String.class);
            cadenaLog.append(folioVO.getTelCon2() + ", ");
        }

        if (folioVO.getExt1() != null) {
            agregarPs(contador++, ps, folioVO.getExt1(), String.class);
            cadenaLog.append(folioVO.getExt1() + ", ");
        }

        if (folioVO.getExt2() != null) {
            agregarPs(contador++, ps, folioVO.getExt2(), String.class);
            cadenaLog.append(folioVO.getExt2() + ", ");
        }

        if (folioVO.getEmail() != null) {
            agregarPs(contador++, ps, folioVO.getEmail(), String.class);
            cadenaLog.append(folioVO.getEmail() + ", ");
        }

        if (folioVO.getIccid() != null) {
            agregarPs(contador++, ps, folioVO.getIccid(), String.class);
            cadenaLog.append(folioVO.getIccid() + ", ");
        }

        if (folioVO.getFalla() != null) {
            agregarPs(contador++, ps, folioVO.getFalla(), String.class);
            cadenaLog.append(folioVO.getFalla() + ", ");
        }

        if (folioVO.getAccesorios() != null) {
            agregarPs(contador++, ps, folioVO.getAccesorios(), String.class);
            cadenaLog.append(folioVO.getAccesorios() + ", ");
        }

        if (folioVO.getNota() != null) {
            agregarPs(contador++, ps, folioVO.getNota(), String.class);
            cadenaLog.append(folioVO.getNota() + ", ");
        }

        

        return contador;
    }

    /**
     * @param folioVO
     * @param ps
     * @param contador
     *
     * @return
     *
     * @throws SQLException
     */
    private int llenarAgregarPsActualizarPar3(FolioVO folioVO, 
        PreparedStatement ps, int contador, StringBuffer cadenaLog)
        throws SQLException {
        if (folioVO.getIdAntena() != null) {
            agregarPs(contador++, ps, folioVO.getIdAntena(), Integer.class);
            cadenaLog.append(folioVO.getIdAntena() + ", ");
        }

        if (folioVO.getIdCarcaza() != null) {
            agregarPs(contador++, ps, folioVO.getIdCarcaza(), Integer.class);
            cadenaLog.append(folioVO.getIdCarcaza() + ", ");
        }

        if (folioVO.getIdDisplay() != null) {
            agregarPs(contador++, ps, folioVO.getIdDisplay(), Integer.class);
            cadenaLog.append(folioVO.getIdDisplay() + ", ");
        }

        if (folioVO.getIdTeclado() != null) {
            agregarPs(contador++, ps, folioVO.getIdTeclado(), Integer.class);
            cadenaLog.append(folioVO.getIdTeclado() + ", ");
        }
        
        if (folioVO.getIdCamaraT() != null) {
            agregarPs(contador++, ps, folioVO.getIdCamaraT(), Integer.class);
            cadenaLog.append(folioVO.getIdCamaraT() + ", ");
        }
        
        if (folioVO.getIdBotonesL() != null) {
            agregarPs(contador++, ps, folioVO.getIdBotonesL(), Integer.class);
            cadenaLog.append(folioVO.getIdBotonesL() + ", ");
        }
        
        if (folioVO.getIdSensorH() != null) {
            agregarPs(contador++, ps, folioVO.getIdSensorH(), Integer.class);
            cadenaLog.append(folioVO.getIdSensorH() + ", ");
        }

        if (folioVO.getDescEdoFisico() != null) {
            agregarPs(contador++, ps, folioVO.getDescEdoFisico(), String.class);
            cadenaLog.append(folioVO.getDescEdoFisico() + ", ");
        }
        
        if (folioVO.getNombreFacturaSap() != null) {
            agregarPs(contador++, ps, folioVO.getNombreFacturaSap(), String.class);
            cadenaLog.append(folioVO.getNombreFacturaSap() + ", ");
        }

        if (folioVO.getIdEquipoDePrestamo() != null) {
        	if (folioVO.getIdEquipoDePrestamo() == -9)
        		agregarPs(contador++, ps, null, Integer.class);
        	else
        		agregarPs(contador++, ps, folioVO.getIdEquipoDePrestamo(), Integer.class);
            cadenaLog.append(folioVO.getIdEquipoDePrestamo() + ", ");
        }

        if (folioVO.getFechaPrestamo() != null) {
            agregarPs(contador++, ps, folioVO.getFechaPrestamo(), Date.class);
            cadenaLog.append(folioVO.getFechaPrestamo() + ", ");
        }
        if (folioVO.getUsuarioPrestamo() != null) {
            agregarPs(contador++, ps, folioVO.getUsuarioPrestamo(), String.class);
            cadenaLog.append(folioVO.getUsuarioPrestamo() + ", ");
        }

        if (folioVO.getFechaDevolucion() != null) {
            agregarPs(contador++, ps, folioVO.getFechaDevolucion(), Date.class);
            cadenaLog.append(folioVO.getFechaDevolucion() + ", ");
        }

        if (folioVO.getFechaEntrega() != null) {
            agregarPs(contador++, ps, folioVO.getFechaEntrega(), Date.class);
            cadenaLog.append(folioVO.getFechaEntrega() + ", ");
        }

        if (folioVO.getUsuarioEntrega() != null) {
            agregarPs(contador++, ps, folioVO.getUsuarioEntrega(), String.class);
            cadenaLog.append(folioVO.getUsuarioEntrega() + ", ");
        }

        if (folioVO.getCacSeguimiento() != null) {
            agregarPs(contador++, ps, folioVO.getCacSeguimiento(), String.class);
            cadenaLog.append(folioVO.getCacSeguimiento() + ", ");
        }
        
        if (folioVO.getMaterial() != null) {
            agregarPs(contador++, ps, folioVO.getMaterial(), String.class);
            cadenaLog.append(folioVO.getMaterial() + ", ");
        }
        
        if (folioVO.getMaterial9000() != null) {
        	if (!"".equals(folioVO.getMaterial9000())) {
        		NumberFormat formatoRev = new DecimalFormat("000000000000000000");
        		String materialFormateado = formatoRev.format(Double.parseDouble(folioVO.getMaterial9000()));        	
        		agregarPs(contador++, ps, materialFormateado, String.class);
        		cadenaLog.append(materialFormateado + ", ");
        	} else {       	
        		agregarPs(contador++, ps, folioVO.getMaterial9000(), String.class);
        		cadenaLog.append(folioVO.getMaterial9000() + ", ");
        	}
        }
                
        if (folioVO.getAlmacen() != null) {
            agregarPs(contador++, ps, folioVO.getAlmacen(), String.class);
            cadenaLog.append(folioVO.getAlmacen() + ", ");
        }
        if (folioVO.getProgramaHTC() != null) {
            agregarPs(contador++, ps, folioVO.getProgramaHTC(), String.class);
            cadenaLog.append(folioVO.getProgramaHTC() + ", ");
        }
        agregarPs(contador, ps, folioVO.getFolio(), String.class);
        cadenaLog.append(folioVO.getFolio());


        return contador;
    }
   
    /**
     * @param folioVO
     * @param sqlUpdateFolio
     */
    private void llenarCadenaUpdateFolio2(FolioVO folioVO, StringBuffer sqlUpdateFolio) {
        if (folioVO.getExt2() != null) {
            sqlUpdateFolio.append(" EXT2 = ?,");
        }

        if (folioVO.getEmail() != null) {
            sqlUpdateFolio.append(" EMAIL = ?,");
        }

        if (folioVO.getIccid() != null) {
            sqlUpdateFolio.append(" ICCID = ?,");
        }

        if (folioVO.getFalla() != null) {
            sqlUpdateFolio.append(" FALLA = ?,");
        }

        if (folioVO.getAccesorios() != null) {
            sqlUpdateFolio.append(" ACCESORIOS = ?,");
        }

        if (folioVO.getNota() != null) {
            sqlUpdateFolio.append(" NOTA = ?,");
        }

        if (folioVO.getIdAntena() != null) {
            sqlUpdateFolio.append(" IDANTENA = ?,");
        }

        if (folioVO.getIdCarcaza() != null) {
            sqlUpdateFolio.append(" IDCARCAZA = ?,");
        }

        if (folioVO.getIdDisplay() != null) {
            sqlUpdateFolio.append(" IDDISPLAY = ?,");
        }

        if (folioVO.getIdTeclado() != null) {
            sqlUpdateFolio.append(" IDTECLADO = ?,");
        }
        
        if (folioVO.getIdCamaraT() != null) {
            sqlUpdateFolio.append(" IDCAMARAT = ?,");
        }
        
        if (folioVO.getIdBotonesL() != null) {
            sqlUpdateFolio.append(" IDBOTONESL = ?,");
        }
        
        if (folioVO.getIdSensorH() != null) {
            sqlUpdateFolio.append(" IDSENSORH = ?,");
        }

        if (folioVO.getDescEdoFisico() != null) {
            sqlUpdateFolio.append(" DESCEDOFISICO = ?,");
        }
        
        if (folioVO.getNombreFacturaSap() != null) {
            sqlUpdateFolio.append(" NOMBREFACTURASAP = ?,");
        }

        if (folioVO.getIdEquipoDePrestamo() != null) {
            sqlUpdateFolio.append(" IDEQUIPODEPRESTAMO = ?,");
        }

        if (folioVO.getFechaPrestamo() != null) {
            sqlUpdateFolio.append(" FECHAPRESTAMO = ?,");
        }

        if (folioVO.getUsuarioPrestamo() != null) {
            sqlUpdateFolio.append(" USUARIOPRESTAMO = ?,");
        }

        if (folioVO.getFechaDevolucion() != null) {
            sqlUpdateFolio.append(" FECHADEVOLUCION = ?,");
        }

        if (folioVO.getFechaEntrega() != null) {
            sqlUpdateFolio.append(" FECHAENTREGA = ?,");
        }
        else{
        	sqlUpdateFolio.append(" FECHAENTREGA = NULL,");
        }

        if (folioVO.getUsuarioEntrega() != null) {
            sqlUpdateFolio.append(" USUARIOENTREGA = ?,");
        }
        else{
        	sqlUpdateFolio.append(" USUARIOENTREGA = NULL,");
        }
        
        if (folioVO.getCacSeguimiento() != null) {
            sqlUpdateFolio.append(" CACSEGUIMIENTO = ?,");
        }
        
        if (folioVO.getMaterial() != null) {
            sqlUpdateFolio.append(" MATERIAL = ?,");
        }
        
        if (folioVO.getMaterial9000() != null) {
            sqlUpdateFolio.append(" MAT9000 = ?,");
        }
        
        if (folioVO.getAlmacen() != null) {
            sqlUpdateFolio.append(" ALMACEN = ?,");
        }
        
        if (folioVO.getProgramaHTC() != null) {
            sqlUpdateFolio.append(" PROGRAMAHTC = ?,");
        }
    }

    /**
     * @param folioVO
     * @param sqlUpdateFolio
     */
    private void llenarCadenaUpdateFolio1(FolioVO folioVO, StringBuffer sqlUpdateFolio) {
        if (folioVO.getIdEstatus() != null) {
            sqlUpdateFolio.append(" IDESTATUS = ?,");
        }

        if (folioVO.getEsnImei() != null) {
            sqlUpdateFolio.append(" ESNIMEI = ?,");
        }

        if (folioVO.getCveMarca() != null) {
            sqlUpdateFolio.append(" CVEMARCA = ?,");
        }

        if (folioVO.getCveModelo() != null) {
            sqlUpdateFolio.append(" CVEMODELO = ?,");
        }

        if (folioVO.getPlataforma() != null) {
            sqlUpdateFolio.append(" PLATAFORMA = ?,");
        }

        if (folioVO.getVendido() != null) {
            sqlUpdateFolio.append(" VENDIDO = ?,");
        }

        if (folioVO.getFechaFacturacion() != null) {
            sqlUpdateFolio.append(" FECHAFACTURACION = ?,");
        }

        if (folioVO.getEstatusSerie() != null) {
            sqlUpdateFolio.append(" ESTATUSSERIE = ?,");
        }

        if (folioVO.getNumFactura() != null) {
            sqlUpdateFolio.append(" NUMFACTURA = ?,");
        }

        if (folioVO.getCveProveedor() != null) {
            sqlUpdateFolio.append(" CVEPROVEEDOR = ?,");
        }

        if (folioVO.getComentarioSap() != null) {
            sqlUpdateFolio.append(" COMENTARIOSAP = ?,");
        }

        if (folioVO.getTelefono() != null) {
            sqlUpdateFolio.append(" TELEFONO = ?,");
        }

        if (folioVO.getRegionTel() != null) {
            sqlUpdateFolio.append(" REGIONTEL = ?,");
        }

        if (folioVO.getIdDistribuidor() != null) {
            sqlUpdateFolio.append(" IDDISTRIBUIDOR = ?,");
        }

        if (folioVO.getIdTipoCliente() != null) {
            sqlUpdateFolio.append(" IDTIPOCLIENTE = ?,");
        }

        if (folioVO.getCliente() != null) {
            sqlUpdateFolio.append(" CLIENTE = ?,");
        }

        if (folioVO.getFechaActivacion() != null) {
            sqlUpdateFolio.append(" FECHAACTIVACION = ?,");
        }

        if (folioVO.getTelCon1() != null) {
            sqlUpdateFolio.append(" TELCON1 = ?,");
        }

        if (folioVO.getTelCon2() != null) {
            sqlUpdateFolio.append(" TELCON2 = ?,");
        }

        if (folioVO.getExt1() != null) {
            sqlUpdateFolio.append(" EXT1 = ?,");
        }
    }

    /**
     * Este metodo aun no esta implementado
     *
     * @param con conexión para realizar la consulta
     * @param vo con los valores a utilizar
     *
     * @throws SQLException Excepción de Sql
     */
    public void eliminar(Connection con, Object vo) throws SQLException {
        // Método no implementado
    }

    /**
     * Este metodo aun no esta implementado
     *
     * @param con conexión para realizar la consulta
     *
     * @return Una lista que contiene los registros seleccionados
     *
     * @throws SQLException Excepción de Sql
     */
    public List consultarTodos(Connection con) throws SQLException {
        return null;
    }

    /**
     * Consulta de un folio
     *
     * @param con conexión para realizar la consulta
     * @param llave para filtrar la consulta
     *
     * @return Object que contiene el registro consultado
     *
     * @throws SQLException Excepción de Sql
     */
    public Object consultarRegistro(Connection con, String llave)
        throws SQLException {
        logger.debug("Entra a consultarRegistro()");

        FolioVO folioVO = new FolioVO();

        PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuffer sqlConsultaFolio = new StringBuffer();
        try {
	        sqlConsultaFolio.append(" SELECT F.FOLIO,  F.NIP, F.IDESTATUS, F.ESNIMEI, F.CVEOFICINADEVENTAS, ");
	        sqlConsultaFolio.append(" F.REGION, F.CVEMARCA, F.CVEMODELO, F.PLATAFORMA,  F.VENDIDO, ");
	        sqlConsultaFolio.append(" F.FECHAFACTURACION, F.ESTATUSSERIE, F.NUMFACTURA, ");
	        sqlConsultaFolio.append(" F.CVEPROVEEDOR,  F.COMENTARIOSAP, F.TELEFONO, F.REGIONTEL, ");
	        sqlConsultaFolio.append(" F.IDDISTRIBUIDOR, F.IDTIPOCLIENTE, F.CLIENTE, ");
	        sqlConsultaFolio.append(" F.FECHAACTIVACION, F.TELCON1, F.TELCON2, F.EXT1, F.EXT2, ");
	        sqlConsultaFolio.append(" F.EMAIL, F.ICCID, F.FALLA, F.ACCESORIOS, F.NOTA, ");
	        sqlConsultaFolio.append(" F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO, F.USUARIOPRESTAMO, ");
	        sqlConsultaFolio.append(" F.FECHADEVOLUCION, F.FECHAENTREGA, F.USUARIOENTREGA, ");
	        sqlConsultaFolio.append(" F.IDANTENA,   F.IDCARCAZA, F.IDDISPLAY,  F.IDTECLADO, ");
	        sqlConsultaFolio.append(" F.IDCAMARAT,   F.IDBOTONESL, F.IDSENSORH, ");
	        sqlConsultaFolio.append(" F.DESCEDOFISICO, TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') ");
	        sqlConsultaFolio.append(" AS FECHAALTA, F.USUARIOALTA, F.NOMBREFACTURASAP, F.MAT9000, ");
	        sqlConsultaFolio.append(" F.FOLIOPADRE, F.FOLIOMASIVO, F.EPOPRESTAMOCSA, F.CACSEGUIMIENTO, F.MATERIAL, F.ALMACEN,  ");
	        sqlConsultaFolio.append(" E.DESCRIPCION AS DESCESTATUS, C.NOMBRE AS CAC, M.DESCRIPCION AS MARCA, ");
	        sqlConsultaFolio.append(" L1.VALOR AS NOMPLAT, P.DESCRIPCION AS PROVEEDOR, D.RAZONSOCIAL AS DISTRIBUIDOR, ");
	        sqlConsultaFolio.append(" L2.VALOR AS TIPO,  L3.VALOR AS ANTENA, L4.VALOR AS CARCAZA, L5.VALOR AS DISPLAY, ");
	        sqlConsultaFolio.append(" L6.VALOR AS TECLADO, G.NUEVOESNIMEI AS NUEVOESN, SG.DOCUMENTO_SAP, G.PRODUCTO8, ");
	        sqlConsultaFolio.append(" L7.VALOR AS CAMARAT,  L8.VALOR AS BOTONESL, L9.VALOR AS SENSORH, ");
	        sqlConsultaFolio.append(" MAT.DESCRIPCION AS DESCMAT9000, MEP.DESCRIPCION AS MARCAEQUIPOPRES, EP.CVEMODELO AS MODELOEQUIPOPRES");
	        sqlConsultaFolio.append(" FROM FOLIOS  F");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN SEGUIMIENTOGARANTIA SG ");
	        sqlConsultaFolio.append(" ON F.FOLIO = SG.FOLIO ");
	        
	        
	        sqlConsultaFolio.append(" LEFT OUTER JOIN EQUIPODEPRESTAMO EP ");
	        sqlConsultaFolio.append(" ON F.IDEQUIPODEPRESTAMO = EP.IDEQUIPODEPRESTAMO ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSMARCA MEP ");
	        sqlConsultaFolio.append(" ON EP.CVEMARCA = MEP.CVEMARCA ");
	        
	        sqlConsultaFolio.append(" LEFT OUTER JOIN DIAGNOSTICO G     ");
	        sqlConsultaFolio.append(" ON F.FOLIO = G.FOLIO");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSPROVEEDOR P");
	        sqlConsultaFolio.append(" ON F.CVEPROVEEDOR = P.CVEPROVEEDOR");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN CATDISTRIBUIDOR  D");
	        sqlConsultaFolio.append(" ON F.IDDISTRIBUIDOR = D.IDDISTRIBUIDOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L1 ");
	        sqlConsultaFolio.append(" ON F.PLATAFORMA = L1.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L2 ");
	        sqlConsultaFolio.append(" ON F.IDTIPOCLIENTE = L2.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L3 ");
	        sqlConsultaFolio.append(" ON F.IDANTENA = L3.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L4 ");
	        sqlConsultaFolio.append(" ON F.IDCARCAZA = L4.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L5 ");
	        sqlConsultaFolio.append(" ON F.IDDISPLAY = L5.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L6 ");
	        sqlConsultaFolio.append(" ON F.IDTECLADO = L6.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L7 ");
	        sqlConsultaFolio.append(" ON F.IDCAMARAT = L7.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L8 ");
	        sqlConsultaFolio.append(" ON F.IDBOTONESL = L8.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L9 ");
	        sqlConsultaFolio.append(" ON F.IDSENSORH = L9.IDLISTAVALOR ");
	        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSMARCA M ");
	        sqlConsultaFolio.append(" ON F.CVEMARCA = M.CVEMARCA ");
	        sqlConsultaFolio.append(" LEFT JOIN CATSMATERIAL MAT ");
	        sqlConsultaFolio.append(" ON F.MAT9000 = MAT.CVEMATERIAL, ");
	        sqlConsultaFolio.append(" CATESTATUS E,  ");
	        sqlConsultaFolio.append(" CATSOFICINADEVENTAS C ");
	        sqlConsultaFolio.append(" WHERE F.IDESTATUS = E.IDESTATUS");
	        sqlConsultaFolio.append("  AND F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS");
	        sqlConsultaFolio.append("  AND F.FOLIO = ?");
	
	        ps = con.prepareStatement(sqlConsultaFolio.toString());
	        agregarPs(1, ps, llave, String.class);
	        logger.debug("consultarRegistro() -- Query de Folio con Descriciones: " +
	            sqlConsultaFolio.toString() + " -- Valores: " + llave);
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            llenarFoliovo(folioVO, rs);
	            if ((folioVO.getIdEstatus().intValue() == Integer.parseInt(Settings.ENTREGADO_CLIENTE) || 
	            		folioVO.getIdEstatus().intValue() == Integer.parseInt(Settings.ENTREGADO_ACC)) 
	            		&& folioVO.getFolio()!=null) {
	                Date dteFechaEntrega = 
	                	consultarFechaEntrega(folioVO.getFolio(), con, folioVO.getIdEstatus());
	                folioVO.setFechaFinal(dteFechaEntrega);
	            }            
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return folioVO;
    }

    /**
     * @param folioVO
     * @param rs
     *
     * @throws SQLException
     */
    private void llenarFoliovo(FolioVO folioVO, ResultSet rs) 
        throws SQLException {
        folioVO.setFolio(rs.getString("FOLIO"));
        folioVO.setNip(Integer.valueOf(rs.getInt("NIP")));
        folioVO.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));
        folioVO.setDescEstatus(rs.getString("DESCESTATUS"));
        folioVO.setEsnImei(rs.getString("ESNIMEI"));
        folioVO.setCveOficinaDeVentas(rs.getString("CVEOFICINADEVENTAS"));
        folioVO.setDescOficinaDeVentas(rs.getString("CAC"));
        folioVO.setRegion(rs.getString("REGION"));
        folioVO.setCveMarca(rs.getString("CVEMARCA"));
        folioVO.setDescMarca(rs.getString("MARCA"));
        folioVO.setCveModelo(rs.getString("CVEMODELO"));
        folioVO.setDescModelo(rs.getString("CVEMODELO"));
        folioVO.setPlataforma(rs.getInt("PLATAFORMA") != 0 ?
        		Integer.valueOf(rs.getInt("PLATAFORMA")) : null);
        folioVO.setDescPlataforma(rs.getString("NOMPLAT"));
        folioVO.setVendido(rs.getString("VENDIDO"));
        folioVO.setFechaFacturacion(rs.getDate("FECHAFACTURACION"));
        folioVO.setEstatusSerie(rs.getString("ESTATUSSERIE"));
        folioVO.setNumFactura(rs.getString("NUMFACTURA"));
        folioVO.setCveProveedor(rs.getString("CVEPROVEEDOR"));
        folioVO.setDescProveedor(rs.getString("PROVEEDOR"));
        folioVO.setComentarioSap(rs.getString("COMENTARIOSAP"));
        folioVO.setTelefono(rs.getString("TELEFONO"));
        folioVO.setRegionTel(Integer.valueOf(rs.getInt("REGIONTEL")));
        folioVO.setIdDistribuidor(rs.getInt("IDDISTRIBUIDOR") != 0 ?
        		Integer.valueOf(rs.getInt("IDDISTRIBUIDOR")) : null);
        folioVO.setDescDistribuidor(rs.getString("DISTRIBUIDOR"));
        folioVO.setIdTipoCliente(rs.getInt("IDTIPOCLIENTE") != 0 ?
        		Integer.valueOf(rs.getInt("IDTIPOCLIENTE")) : null);
        folioVO.setDescTipo(rs.getString("TIPO"));
        folioVO.setCliente(rs.getString("CLIENTE"));
        folioVO.setFechaActivacion(rs.getDate("FECHAACTIVACION"));
        folioVO.setTelCon1(rs.getString("TELCON1"));
        folioVO.setTelCon2(rs.getString("TELCON2"));
        folioVO.setExt1(rs.getString("EXT1"));
        folioVO.setExt2(rs.getString("EXT2"));
        folioVO.setEmail(rs.getString("EMAIL"));
        folioVO.setIccid(rs.getString("ICCID"));
        folioVO.setFalla(rs.getString("FALLA"));
        folioVO.setAccesorios(rs.getString("ACCESORIOS"));
        folioVO.setNota(rs.getString("NOTA"));
        folioVO.setIdEquipoDePrestamo(rs.getInt("IDEQUIPODEPRESTAMO") != 0 ?
        		Integer.valueOf(rs.getInt("IDEQUIPODEPRESTAMO")) : null);
        folioVO.setFechaPrestamo(rs.getDate("FECHAPRESTAMO"));
        folioVO.setUsuarioPrestamo(rs.getString("USUARIOPRESTAMO"));
        folioVO.setFechaDevolucion(rs.getDate("FECHADEVOLUCION"));
        folioVO.setFechaEntrega(rs.getDate("FECHAENTREGA"));
        folioVO.setUsuarioEntrega(rs.getString("USUARIOENTREGA"));
        folioVO.setIdAntena(rs.getInt("IDANTENA") != 0 ?
        		Integer.valueOf(rs.getInt("IDANTENA")) : null);
        folioVO.setDescAntena(rs.getString("ANTENA"));
        folioVO.setIdCarcaza(rs.getInt("IDCARCAZA") != 0 ?
        		Integer.valueOf(rs.getInt("IDCARCAZA")) : null);
        folioVO.setDescCarcaza(rs.getString("CARCAZA"));
        folioVO.setIdDisplay(rs.getInt("IDDISPLAY") != 0 ?
        		Integer.valueOf(rs.getInt("IDDISPLAY")) : null);
        folioVO.setDescDisplay(rs.getString("DISPLAY"));
        folioVO.setIdTeclado(rs.getInt("IDTECLADO") != 0 ?
        		Integer.valueOf(rs.getInt("IDTECLADO")) : null);
        folioVO.setDescTeclado(rs.getString("TECLADO"));
        folioVO.setIdCamaraT(rs.getInt("IDCAMARAT") != 0 ?
        		Integer.valueOf(rs.getInt("IDCAMARAT")) : null);
        folioVO.setDescCamaraT(rs.getString("CAMARA"));
        folioVO.setIdBotonesL(rs.getInt("IDBOTONESL") != 0 ?
        		Integer.valueOf(rs.getInt("IDBOTONESL")) : null);
        folioVO.setDescBotonesL(rs.getString("BOTONES"));
        folioVO.setIdSensorH(rs.getInt("IDSENSORH") != 0 ?
        		Integer.valueOf(rs.getInt("IDSENSORH")) : null);
        folioVO.setDescSensorH(rs.getString("SENSOR"));
        folioVO.setDescEdoFisico(rs.getString("DESCEDOFISICO"));
        folioVO.setFolioMasivo(rs.getString("FOLIOMASIVO"));
        folioVO.setEpoPrestamoCsa(rs.getString("EPOPRESTAMOCSA"));
        folioVO.setAlmacen(rs.getString("ALMACEN"));
        folioVO.setMaterial(rs.getString("MATERIAL"));
        folioVO.setMaterial9000(rs.getString("MAT9000"));
        folioVO.setDescMaterial9000(rs.getString("DESCMAT9000"));
        folioVO.setDocumentoSAP(rs.getString("DOCUMENTO_SAP"));
        folioVO.setProducto8(rs.getInt("PRODUCTO8") != 0 ?
        		Integer.valueOf(rs.getInt("PRODUCTO8")) : null);
        
        folioVO.setMarcaEquipoPrestamo(rs.getString("MARCAEQUIPOPRES"));
        folioVO.setModeloEquipoPrestamo(rs.getString("MODELOEQUIPOPRES"));              
        
        try {
            folioVO.setFechaAlta(DateUtil.stringToDateLarge(rs.getString("FECHAALTA")));
        }
        catch (ECACException ex) {
            logger.error("llenarFoliovo() - Error al convertir la Fecha!", ex);
        }
        folioVO.setUsuarioAlta(rs.getString("USUARIOALTA"));
        folioVO.setNombreFacturaSap(rs.getString("NOMBREFACTURASAP"));
        folioVO.setEsnImeiNuevo(rs.getString("NUEVOESN"));
        folioVO.setFolioPadre(rs.getString("FOLIOPADRE"));
              
    }

    /**
     * Metodo que Extrae el nombre del Ing. de St que cambio el estatus
     *
     * @param filtroFolio Numero de folio por el cual se va a realizar el filtro
     * @param con Conexion de la Base de Datos para realizar la consulta
     * @param filtroEstatus Indica el filtro de Estatus
     *
     * @return Nombre del Ing. de ST 
     *
     * @throws SQLException Excepcion de SQL
     */
    public String consultarnombreSTDiagnostico(String filtroFolio, Connection con, 
        Integer filtroEstatus)
        throws SQLException {
        logger.debug("Entrando a consultarFechaEntrega()");
        String nombreSTDiagnostico = null;
        java.util.Date fechaEntrega = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuffer sqlConsultaHistorico = new StringBuffer();
        try {
	        sqlConsultaHistorico.append(" SELECT B.FOLIO, B.IDESTATUS, ");
	        sqlConsultaHistorico.append(" B.USUARIO, D.NOMBRECOMPLETO");
	        sqlConsultaHistorico.append(" FROM HISTESTATUS B, CATUSUARIO D");
	        sqlConsultaHistorico.append(" WHERE B.USUARIO=D.CVEUSUARIO AND ");
	        sqlConsultaHistorico.append(" B.FOLIO = ? AND B.IDESTATUS IN (");
	        sqlConsultaHistorico.append(Settings.ENTREGADO_ASESOR);
	        sqlConsultaHistorico.append(",");
	        sqlConsultaHistorico.append(Settings.ENTREGADO_ASESOR_CE);
	        sqlConsultaHistorico.append(",");
	        sqlConsultaHistorico.append(Settings.ENTREGADO_ASESOR_ACC);
	        sqlConsultaHistorico.append(",");
	        sqlConsultaHistorico.append(Settings.ENTREGADO_ASESOR_CA_ACC);
	        sqlConsultaHistorico.append(")");
	        
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	
	        agregarPs(1, ps, filtroFolio, String.class);
	        
	        logger.debug("consultarnombreSTDiagnostico(): " +
	                sqlConsultaHistorico.toString() + " -- Valores: " + filtroFolio);
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            nombreSTDiagnostico = rs.getString("NOMBRECOMPLETO");
	            logger.debug("consultarnombreSTDiagnostico()-- nombreSTDiagnostico: " + 
	                    nombreSTDiagnostico);
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return nombreSTDiagnostico;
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
        PreparedStatement ps = null;
        ResultSet rs = null;
		try {
	        sqlConsultaHistorico.append(" SELECT TO_CHAR(B.FECHA,'DD/MM/YYYY HH:MI:SS') AS FECHA");
	        sqlConsultaHistorico.append("  FROM HISTESTATUS B");
	        sqlConsultaHistorico.append("  WHERE B.FOLIO = '" + filtroFolio + "'");
	        sqlConsultaHistorico.append("  AND B.IDESTATUS = " + filtroEstatus);
	
	        ps = con.prepareStatement(sqlConsultaHistorico.toString());
	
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
        	ps.close();
        	rs.close();
        }
        return fechaEntrega;
    }
       
    /**
     * Consulta de un folio
     *
     * @param con conexión para realizar la consulta
     * @param vo con los valores a utilizar
     *
     * @return Object que contiene el registro consultado
     *
     * @throws SQLException Excepción de Sql
     */
    public Object consultarRegistro(Connection con, Object vo)
        throws SQLException {
        logger.debug("Entra a consultarRegistro()");

        FolioVO folioVO = (FolioVO) vo;
        List listaFolios = new LinkedList();
        PreparedStatement ps = null;
        ResultSet rs = null;

        StringBuffer sqlConsultaFolio = new StringBuffer();
        llenarCadenaConsulta(sqlConsultaFolio);
        
        try {
	        String clavesAnteriores = null;
	        if (null != folioVO.getCveOficinaDeVentas() &&
	                !"".equals(folioVO.getCveOficinaDeVentas())) {
	            clavesAnteriores = getHistoricoClavesOfna(con, folioVO.getCveOficinaDeVentas());
	        }
	        
	        sqlConsultaFolio = asignarCondiciones(folioVO, sqlConsultaFolio, clavesAnteriores);
	
	        if (folioVO.getParamEstatus() != null) {
	            List listEstatus = new ArrayList();
	            listEstatus = (List) folioVO.getParamEstatus();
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
	
	        if (folioVO.isIndicaPendientes()) {
	            sqlConsultaFolio = llenarCadenaConsultaUnion(sqlConsultaFolio, 
	                folioVO.getCveOficinaDeVentas(), clavesAnteriores);
	        }
	        
	        ps = con.prepareStatement(sqlConsultaFolio.toString());
	
	        logger.debug("consultarRegistro() -- QUERY: " + sqlConsultaFolio.toString());
	        
	        llenarPrepareStatement(folioVO, ps, sqlConsultaFolio);        
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            listaFolios.add(getFromResultSet(rs));
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return listaFolios;
    }

    /**
    * @param folioVO
     * @param sqlConsultaFolio
     * @param clavesAnteriores Historico de oficinas de venta
    */
    private StringBuffer asignarCondiciones(FolioVO folioVO, StringBuffer sqlConsultaFolio, 
        String clavesAnteriores) {
        if (folioVO.getCveOficinaDeVentas() != null) { //Si la consulta es por CAC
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

        if (folioVO.getRegion() != null) { //Consulta por Region
            sqlConsultaFolio.append(" AND F.REGION  = ? ");
        }

        if (folioVO.getEsnImei() != null) { //Consulta por EsnImei
            sqlConsultaFolio.append(" AND F.ESNIMEI = ? ");
        }

        if (folioVO.getCveMarca() != null) { //Consulta por Marca
        	if(folioVO.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
        		sqlConsultaFolio.append(" AND (F.CVEMARCA = ? OR F.CVEMARCA = ?) ");
        	}
        	else{
        		sqlConsultaFolio.append(" AND F.CVEMARCA = ? ");
        	}	
        }

        if (folioVO.getCveModelo() != null) { //Consulta por Modelo
            sqlConsultaFolio.append(" AND F.CVEMODELO = ? ");
        }

        if (folioVO.getTelefono() != null) { //Consulta por Telefono
            sqlConsultaFolio.append(" AND F.TELEFONO = ? ");
        }

        if (folioVO.getCliente() != null) { //Consulta por Cliente
            sqlConsultaFolio.append(" AND F.CLIENTE LIKE ? ");
        }

        if (folioVO.getFechaDevolucion() != null) { //Consulta por Fecha de Devolucion
            sqlConsultaFolio.append(" AND F.FECHADEVOLUCION <= ? ");
        }

        if (folioVO.getFechaPrestamo() != null) { //Consulta por Fecha de Prestamo
            sqlConsultaFolio.append(" AND F.FECHAPRESTAMO <= ? ");
        }

        if (folioVO.getFechaEntrega() != null) { //Consulta por Fecha de Prestamo
            sqlConsultaFolio.append(" AND F.FECHAENTREGA <= ? ");
        }

        if (folioVO.getUsuarioPrestamo() != null) { //Consulta por Usuario de Prestamo
            sqlConsultaFolio.append(" AND F.USUARIOPRESTAMO = ? ");
        }

        if (folioVO.getUsuarioEntrega() != null) { //Consulta por Usuario de Devolucion
            sqlConsultaFolio.append(" AND F.USUARIOENTREGA = ? ");
        }

        //Si la consulta es por fechas iniciales y finales
        if ((folioVO.getFechaAlta() != null) && (folioVO.getFechaFinal() != null)) {
            sqlConsultaFolio.append(" AND F.FECHAALTA BETWEEN ? AND ? ");
        }

        if (folioVO.getUsuarioAlta() != null) { //Consulta por Usuario de Alta del Folio
            sqlConsultaFolio.append(" AND F.USUARIOALTA = ? ");
        }
        
        if (folioVO.getIsEquipoPrestamo() != null) { //Consulta para el Equipo de Prestamo
            sqlConsultaFolio.append(" AND F.FECHAENTREGA IS NULL ");
            sqlConsultaFolio.append(" AND F.IDEQUIPODEPRESTAMO IS NOT NULL ");
        }

        if (folioVO.getIndicaResguardo() != null) { 
            if (folioVO.getIndicaResguardo().intValue() == 1 && (folioVO.getFechaAlta() != null)) {
                sqlConsultaFolio.append(" AND F.FECHAALTA <= ? ");
            }
        }
        return sqlConsultaFolio;
    }
  
    /**
     * @param folioVO
     * @param ps
     * @param contador
     * @param sqlConsultaFolio
     *
     * @throws SQLException
     */
    private void llenarPrepareStatement(FolioVO folioVO, PreparedStatement ps,
        StringBuffer sqlConsultaFolio) throws SQLException {
        int contador = 0; //Contador utilizado para realizar el barrido de los parametros
        StringBuffer cadenaLog = new StringBuffer("");

        
        if (folioVO.getCveOficinaDeVentas() != null) {
            agregarPs(++contador, ps, folioVO.getCveOficinaDeVentas(), String.class);
            cadenaLog.append(folioVO.getCveOficinaDeVentas() + ", ");
        }

        if (folioVO.getRegion() != null) {
            agregarPs(++contador, ps, folioVO.getRegion(), String.class);
            cadenaLog.append(folioVO.getRegion() + ", ");
        }

        if (folioVO.getEsnImei() != null) {
            agregarPs(++contador, ps, folioVO.getEsnImei(), String.class);
            cadenaLog.append(folioVO.getEsnImei() + ", ");
        }

        if (folioVO.getCveMarca() != null) {
            agregarPs(++contador, ps, folioVO.getCveMarca(), String.class);
            
            if(folioVO.getCveMarca().equals(Settings.CVEMARCASONYERIC)){
            	String cveSony = Settings.CVEMARCASONY;
            	agregarPs(++contador, ps, cveSony, String.class);
            }
            
            cadenaLog.append(folioVO.getCveMarca() + ", ");
        }

        if (folioVO.getCveModelo() != null) {
            agregarPs(++contador, ps, folioVO.getCveModelo(), String.class);
            cadenaLog.append(folioVO.getCveModelo() + ", ");
        }

        if (folioVO.getTelefono() != null) {
            agregarPs(++contador, ps, folioVO.getTelefono(), String.class);
            cadenaLog.append(folioVO.getTelefono() + ", ");
        }

        if (folioVO.getCliente() != null) {
            agregarPs(++contador, ps, "%" + folioVO.getCliente().toUpperCase() + "%", String.class);
            cadenaLog.append("%" + folioVO.getCliente().toUpperCase() + "%" + ", ");
        }

        if (folioVO.getFechaDevolucion() != null) {
            agregarPs(++contador, ps, folioVO.getFechaDevolucion(), Timestamp.class);
            cadenaLog.append(folioVO.getFechaDevolucion() + ", ");
        }

        if (folioVO.getFechaPrestamo() != null) {
            agregarPs(++contador, ps, folioVO.getFechaPrestamo(), Timestamp.class);
            cadenaLog.append(folioVO.getFechaPrestamo() + ", ");
        }

        if (folioVO.getFechaEntrega() != null) {
            agregarPs(++contador, ps, folioVO.getFechaEntrega(), Timestamp.class);
            cadenaLog.append(folioVO.getFechaEntrega() + ", ");
        }

        if (folioVO.getUsuarioPrestamo() != null) {
            agregarPs(++contador, ps, folioVO.getUsuarioPrestamo(), String.class);
            cadenaLog.append(folioVO.getUsuarioPrestamo() + ", ");
        }

        if (folioVO.getUsuarioEntrega() != null) {
            agregarPs(++contador, ps, folioVO.getUsuarioEntrega(), String.class);
            cadenaLog.append(folioVO.getUsuarioEntrega() + ", ");
        }
        if ((folioVO.getFechaAlta() != null) && (folioVO.getFechaFinal() != null)) {
            agregarPs(++contador, ps, folioVO.getFechaAlta(), Timestamp.class);
            agregarPs(++contador, ps, folioVO.getFechaFinal(), Timestamp.class);
            cadenaLog.append(folioVO.getFechaAlta() + ", ");
            cadenaLog.append(folioVO.getFechaFinal() + ", ");
        }
        
        if (folioVO.getIndicaResguardo() != null) { 
            if (folioVO.getIndicaResguardo().intValue() == 1 && (folioVO.getFechaAlta() != null)) {
                agregarPs(++contador, ps, folioVO.getFechaAlta(), Timestamp.class);
                cadenaLog.append(folioVO.getFechaAlta() + ", ");
            }
        }
        if (folioVO.getParamEstatus() != null) {
            List listEstatus = new LinkedList();
            listEstatus = (LinkedList) folioVO.getParamEstatus();

            //Consulta por Estatus
            for (int i = 0; i < listEstatus.size(); i++) {
                Integer valor = (Integer) listEstatus.get(i);
                agregarPs(++contador, ps, valor, Integer.class);
                cadenaLog.append(valor + ", ");
            }
        }
        logger.debug("consultarRegistro() - llenarPrepareStatement " + " -- Valores: " + cadenaLog);
    }

    /**
     * @param sqlConsultaFolio
     */
    /*private void llenarCadenaConsulta(StringBuffer sqlConsultaFolio) {
        sqlConsultaFolio.append(" SELECT F.FOLIO, F.NIP, F.IDESTATUS, F.ESNIMEI, F.MATERIAL, ");
        sqlConsultaFolio.append(" F.CVEOFICINADEVENTAS,  F.REGION, F.CVEMARCA, ");
        sqlConsultaFolio.append(" F.CVEMODELO, F.PLATAFORMA,  F.VENDIDO, ");
        sqlConsultaFolio.append(" F.FECHAFACTURACION, F.ESTATUSSERIE, F.NUMFACTURA, ");
        sqlConsultaFolio.append(" F.CVEPROVEEDOR,   F.COMENTARIOSAP, ");
        sqlConsultaFolio.append(" F.TELEFONO, F.REGIONTEL, ");
        sqlConsultaFolio.append(" F.IDDISTRIBUIDOR,  F.IDTIPOCLIENTE, F.CLIENTE, ");
        sqlConsultaFolio.append(" F.FECHAACTIVACION, F.TELCON1, F.TELCON2, F.EXT1, F.EXT2, ");
        sqlConsultaFolio.append(" F.EMAIL, F.ICCID, F.FALLA, F.ACCESORIOS, F.NOTA, ");
        sqlConsultaFolio.append(" F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO, F.USUARIOPRESTAMO, ");
        sqlConsultaFolio.append(" F.FECHADEVOLUCION, F.FECHAENTREGA, F.USUARIOENTREGA, ");
        sqlConsultaFolio.append(" F.IDANTENA,  F.IDCARCAZA, F.IDDISPLAY,  F.IDTECLADO, ");
        sqlConsultaFolio.append(" F.FOLIOMASIVO, F.DESCEDOFISICO, TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS')  ");
        sqlConsultaFolio.append(" AS FECHAALTA, F.USUARIOALTA, F.NOMBREFACTURASAP, ");
        sqlConsultaFolio.append(" P.DESCRIPCION AS PROVEEDOR, D.RAZONSOCIAL AS DISTRIBUIDOR,  ");
        sqlConsultaFolio.append(" L1.VALOR AS NOMPLAT, L2.VALOR AS TIPO, M.DESCRIPCION AS MARCA, ");
        sqlConsultaFolio.append(" L3.VALOR AS ANTENA, L4.VALOR AS CARCAZA, L5.VALOR AS DISPLAY,");
        sqlConsultaFolio.append(" L6.VALOR AS TECLADO, E.DESCRIPCION AS DESCESTATUS,");
        sqlConsultaFolio.append(" C.NOMBRE AS CAC ");        
        sqlConsultaFolio.append(" FROM FOLIOS F");
        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSPROVEEDOR  P ");
        sqlConsultaFolio.append("     ON F.CVEPROVEEDOR = P.CVEPROVEEDOR");
        sqlConsultaFolio.append(" LEFT OUTER JOIN CATDISTRIBUIDOR D ");
        sqlConsultaFolio.append("     ON F.IDDISTRIBUIDOR = D.IDDISTRIBUIDOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L1 ");
        sqlConsultaFolio.append("     ON F.PLATAFORMA = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L2 ");
        sqlConsultaFolio.append("     ON F.IDTIPOCLIENTE = L2.IDLISTAVALOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES L3 ");
        sqlConsultaFolio.append("     ON F.IDANTENA = L3.IDLISTAVALOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L4 ");
        sqlConsultaFolio.append("     ON F.IDCARCAZA = L4.IDLISTAVALOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L5 ");
        sqlConsultaFolio.append("     ON F.IDDISPLAY = L5.IDLISTAVALOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L6 ");
        sqlConsultaFolio.append(" 	  ON F.IDTECLADO  = L6.IDLISTAVALOR "); 
        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSMARCA  M ");
        sqlConsultaFolio.append("     ON F.CVEMARCA = M.CVEMARCA,  ");
        sqlConsultaFolio.append(" CATSOFICINADEVENTAS C, CATESTATUS  E  ");
        sqlConsultaFolio.append(" WHERE F.IDESTATUS = E.IDESTATUS ");
        sqlConsultaFolio.append(" AND F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS ");
    }*/
    
    private void llenarCadenaConsulta(StringBuffer sqlConsultaFolio) {
        sqlConsultaFolio.append(" SELECT F.FOLIO, F.NIP, F.IDESTATUS, F.ESNIMEI, F.MATERIAL, ");
        sqlConsultaFolio.append(" F.CVEOFICINADEVENTAS,  F.REGION, F.CVEMARCA, ");
        sqlConsultaFolio.append(" F.CVEMODELO, F.PLATAFORMA,  F.VENDIDO, ");
        sqlConsultaFolio.append(" F.FECHAFACTURACION, F.ESTATUSSERIE, F.NUMFACTURA, ");
        sqlConsultaFolio.append(" F.CVEPROVEEDOR,   F.COMENTARIOSAP, ");
        sqlConsultaFolio.append(" F.TELEFONO, F.REGIONTEL, ");
        sqlConsultaFolio.append(" F.IDDISTRIBUIDOR,  F.IDTIPOCLIENTE, F.CLIENTE, ");
        sqlConsultaFolio.append(" F.FECHAACTIVACION, F.TELCON1, F.TELCON2, F.EXT1, F.EXT2, ");
        sqlConsultaFolio.append(" F.EMAIL, F.ICCID, F.FALLA, F.ACCESORIOS, F.NOTA, ");
        sqlConsultaFolio.append(" F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO, F.USUARIOPRESTAMO, ");
        sqlConsultaFolio.append(" F.FECHADEVOLUCION, F.FECHAENTREGA, F.USUARIOENTREGA, ");
        sqlConsultaFolio.append(" F.IDANTENA,  F.IDCARCAZA, F.IDDISPLAY,  F.IDTECLADO, ");
        sqlConsultaFolio.append(" F.IDCAMARAT,  F.IDBOTONESL, F.IDSENSORH, ");
        sqlConsultaFolio.append(" F.FOLIOMASIVO, F.DESCEDOFISICO, TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS')  ");
        sqlConsultaFolio.append(" AS FECHAALTA, F.USUARIOALTA, F.NOMBREFACTURASAP, ");
        sqlConsultaFolio.append(" P.DESCRIPCION AS PROVEEDOR, D.RAZONSOCIAL AS DISTRIBUIDOR,  ");        
        sqlConsultaFolio.append(" L1.VALOR AS NOMPLAT, L1.VALOR AS TIPO, M.DESCRIPCION AS MARCA, ");
        sqlConsultaFolio.append(" L1.VALOR AS ANTENA, L1.VALOR AS CARCAZA, L1.VALOR AS DISPLAY,");
        sqlConsultaFolio.append(" L1.VALOR AS CAMARAT, L1.VALOR AS BOTONESL, L1.VALOR AS SENSORH,");
        sqlConsultaFolio.append(" L1.VALOR AS TECLADO, E.DESCRIPCION AS DESCESTATUS,");
        sqlConsultaFolio.append(" C.NOMBRE AS CAC ");        
        sqlConsultaFolio.append(" FROM FOLIOS F");
        sqlConsultaFolio.append(" LEFT OUTER JOIN CATSPROVEEDOR  P ");
        sqlConsultaFolio.append("     ON F.CVEPROVEEDOR = P.CVEPROVEEDOR");
        sqlConsultaFolio.append(" LEFT OUTER JOIN CATDISTRIBUIDOR D ");
        sqlConsultaFolio.append("     ON F.IDDISTRIBUIDOR = D.IDDISTRIBUIDOR ");
        sqlConsultaFolio.append(" LEFT OUTER JOIN LISTAVALORES  L1 ON");
        sqlConsultaFolio.append("     ( F.PLATAFORMA = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDTIPOCLIENTE = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDANTENA = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDCARCAZA = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDDISPLAY = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDCAMARAT = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDBOTONESL = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append("     and F.IDSENSORH = L1.IDLISTAVALOR ");
        sqlConsultaFolio.append(" 	  and F.IDTECLADO  = L1.IDLISTAVALOR ), "); 
        sqlConsultaFolio.append(" CATSOFICINADEVENTAS C, CATESTATUS  E, ");
        sqlConsultaFolio.append(" CATSMARCA M");
        sqlConsultaFolio.append(" WHERE F.IDESTATUS = E.IDESTATUS ");
        sqlConsultaFolio.append(" AND F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS ");
        sqlConsultaFolio.append(" AND F.CVEMARCA=M.CVEMARCA ");
    }
    
    /**
     * @param sqlConsultaFolio
     */
    private void llenarCadenaConsultaOptimo(StringBuffer sqlConsultaFolio) {
    	sqlConsultaFolio.append(" SELECT F.FOLIO AS FOLIO,  F.CLIENTE, ");
        sqlConsultaFolio.append(" F.IDESTATUS AS IDESTATUS, F.ESNIMEI AS ESNIMEI, ");
        sqlConsultaFolio.append(" F.CVEOFICINADEVENTAS  AS IDCAC, F.TELEFONO AS TELEFONO, F.FALLA AS FALLA,");
        sqlConsultaFolio.append(" TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");
        sqlConsultaFolio.append(" D.NUEVOESNIMEI AS ESNIMEINUEVO,  D.IDFALLA AS IDFALLA, ");
        sqlConsultaFolio.append(" CE.IDESTATUS AS IDESTATUS, CE.DESCRIPCION AS ESTATUS, ");
        sqlConsultaFolio.append(" CC.NOMBRE AS CAC");
        sqlConsultaFolio.append(" FROM FOLIOS F, CATESTATUS CE, CATSOFICINADEVENTAS CC, DIAGNOSTICO D");
        sqlConsultaFolio.append(" WHERE (F.FOLIO = D.FOLIO) AND ( F.IDESTATUS = CE.IDESTATUS ) ");
        sqlConsultaFolio.append(" AND ( F.CVEOFICINADEVENTAS  = CC.CVEOFICINADEVENTAS ) ");
        sqlConsultaFolio.append(" AND ( F.REGION = CC.REGION ) ");
    }
    
    /**
     * @param sqlConsultaFolio
     * @param clavesAnteriores Historico de oficinas de venta
     */
    private StringBuffer llenarCadenaConsultaUnion(StringBuffer sqlConsultaFolio,
            String oficina, String clavesAnteriores) {
        
        StringBuffer sqlLlenaUnion = sqlConsultaFolio;
        logger.debug("llenarCadenaConsultaUnion()-- Ingrese a la consulta de Union");
        
        sqlLlenaUnion.append(" UNION ");
        sqlLlenaUnion.append(" SELECT F.FOLIO,  F.NIP, F.IDESTATUS, F.ESNIMEI,  ");
        sqlLlenaUnion.append(" F.CVEOFICINADEVENTAS, F.REGION, F.CVEMARCA,  F.CVEMODELO, F.PLATAFORMA, F.VENDIDO, ");
        sqlLlenaUnion.append(" F.FECHAFACTURACION, F.ESTATUSSERIE, F.NUMFACTURA, ");
        sqlLlenaUnion.append(" F.CVEPROVEEDOR,   F.COMENTARIOSAP, ");
        sqlLlenaUnion.append(" F.TELEFONO, F.REGIONTEL, F.IDDISTRIBUIDOR, ");
        sqlLlenaUnion.append(" F.IDTIPOCLIENTE,   F.CLIENTE, F.FECHAACTIVACION, ");
        sqlLlenaUnion.append(" F.TELCON1, F.TELCON2, F.EXT1, F.EXT2, F.EMAIL, F.ICCID, F.FALLA, ");
        sqlLlenaUnion.append(" F.ACCESORIOS, F.NOTA,  F.IDEQUIPODEPRESTAMO, F.FECHAPRESTAMO, ");
        sqlLlenaUnion.append(" F.USUARIOPRESTAMO, F.FECHADEVOLUCION, F.FECHAENTREGA, ");
        sqlLlenaUnion.append(" F.USUARIOENTREGA, F.IDANTENA,   F.IDCARCAZA, ");
        sqlLlenaUnion.append(" F.IDDISPLAY,  F.IDTECLADO, F.FOLIOMASIVO, F.DESCEDOFISICO, ");
        sqlLlenaUnion.append(" F.IDCAMARAT, F.IDBOTONESL,   F.IDSENSORH, ");
        sqlLlenaUnion.append(" TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS')  AS FECHAALTA, F.USUARIOALTA, F.NOMBREFACTURASAP,  ");
        sqlLlenaUnion.append(" '' AS PROVEEDOR, '' AS DISTRIBUIDOR, '' AS NOMPLAT, '' AS TIPO, '' AS MARCA, ");
        sqlLlenaUnion.append(" '' AS ANTENA, '' AS CARCAZA, '' AS DISPLAY, '' AS TECLADO,  E.DESCRIPCION AS DESCESTATUS, C.NOMBRE AS CAC ");
        sqlLlenaUnion.append(" '' AS CAMARAT, '' AS BOTONESL, '' AS SENSORH, ");
        sqlLlenaUnion.append(" FROM FOLIOS F, CATESTATUS  E, CATSOFICINADEVENTAS C ");
        sqlLlenaUnion.append(" WHERE F.IDESTATUS = E.IDESTATUS  ");
        sqlLlenaUnion.append(" AND F.CVEOFICINADEVENTAS = C.CVEOFICINADEVENTAS ");        
        sqlLlenaUnion.append(" AND F.IDESTATUS = ");
        sqlLlenaUnion.append(Settings.VALORACION_ECSA);
        if (oficina != null) { //Si la consulta es por CAC
            if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
                sqlConsultaFolio.append(" AND (F.CACSEGUIMIENTO = '" + oficina + "')");
            }
            else {
                sqlConsultaFolio.append(" AND (F.CACSEGUIMIENTO = '" + oficina + "'");
                sqlConsultaFolio.append(" OR F.CACSEGUIMIENTO IN ( ");                
                sqlConsultaFolio.append(clavesAnteriores);
                sqlConsultaFolio.append(")) ");
            }
        }
        
        return sqlLlenaUnion;
    }
    
    /**
     * @param sqlConsultaFolio
     * @param clavesAnteriores Historico de oficinas de venta
     */
    private StringBuffer llenarCadenaConsultaUnionOptimo(StringBuffer sqlConsultaFolio,
            String oficina, String clavesAnteriores) {
        
        StringBuffer sqlLlenaUnion = sqlConsultaFolio;
        logger.debug("llenarCadenaConsultaUnionOptimo()-- Ingrese a la consulta de Union");
        
        sqlLlenaUnion.append(" UNION ");
        sqlLlenaUnion.append(" SELECT F.FOLIO AS FOLIO, F.CLIENTE, ");
        sqlLlenaUnion.append(" F.IDESTATUS AS IDESTATUS, F.ESNIMEI AS ESNIMEI,");
        sqlLlenaUnion.append(" F.CVEOFICINADEVENTAS AS IDCAC, ");
        sqlLlenaUnion.append(" F.TELEFONO AS TELEFONO, ");
        sqlLlenaUnion.append(" F.FALLA AS FALLA,");
        sqlLlenaUnion.append(" TO_CHAR(F.FECHAALTA,'DD/MM/YYYY HH:MI:SS') AS FECHAALTA, ");
        sqlLlenaUnion.append(" '' AS ESNIMEINUEVO,  0 AS IDFALLA, ");
        sqlLlenaUnion.append(" CE.IDESTATUS AS IDESTATUS, CE.DESCRIPCION AS ESTATUS,");
        sqlLlenaUnion.append(" CC.NOMBRE AS CAC");
        sqlLlenaUnion.append(" FROM FOLIOS F,  CATESTATUS CE, CATSOFICINADEVENTAS CC");
        sqlLlenaUnion.append(" WHERE ( F.IDESTATUS = CE.IDESTATUS )  ");
        sqlLlenaUnion.append(" AND ( F.CVEOFICINADEVENTAS  = CC.CVEOFICINADEVENTAS )  ");
        sqlLlenaUnion.append(" AND ( F.REGION = CC.REGION )  ");
        sqlLlenaUnion.append(" AND F.CVEOFICINADEVENTAS = CC.CVEOFICINADEVENTAS ");
        sqlLlenaUnion.append(" AND ( F.IDESTATUS IN (1001, 1002 , 1044, 1045, 1046,  ");
        sqlLlenaUnion.append(" 1047, 1048, 1049  ))");        
        sqlLlenaUnion.append(" AND F.IDESTATUS = ");
        sqlLlenaUnion.append(Settings.VALORACION_ECSA); 
        if (oficina != null) { //Si la consulta es por CAC
            if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
                sqlConsultaFolio.append(" AND (F.CACSEGUIMIENTO = '" + oficina + "')");
            }
            else {
                sqlConsultaFolio.append(" AND (F.CACSEGUIMIENTO = '" + oficina + "'");
                sqlConsultaFolio.append(" OR F.CACSEGUIMIENTO IN ( ");                
                sqlConsultaFolio.append(clavesAnteriores);
                sqlConsultaFolio.append(")) ");
            }
        }
        
        return sqlLlenaUnion;
    }

    /**
     * Metodo consultarEstatusFolio: Metodo para buscar el estatus de un folio
     *
     * @param con : Conexion a la Base de Datos
     * @param folio : Numero de Folio
     *
     * @return estatus del folio
     *
     * @throws SQLException Excepción de Sql
     */
    public Integer consultarEstatusFolio(Connection con, String folio)
        throws SQLException {
        logger.info("Entrando al método consultarEstatusFolio()");

        Integer intEstatusFolio = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        String sqlConsEst = "SELECT IDESTATUS FROM FOLIOS WHERE FOLIO = ?";
	        ps = con.prepareStatement(sqlConsEst);
	        agregarPs(1, ps, folio, String.class);
	        logger.debug("consultarEstatusFolio() -- Query del Estatus del Folio: " +
	            sqlConsEst + " -- Valores: " + folio);
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            intEstatusFolio = Integer.valueOf(rs.getInt("IDESTATUS"));
	        }
        } 
        finally {        	
        	ps.close();
        	rs.close();
        }
        return intEstatusFolio;
    }
    
    /**
     * Metodo consultarEstatusFolio: Metodo para buscar el estatus de un folio
     *
     * @param con : Conexion a la Base de Datos
     * @param folio : Numero de Folio
     *
     * @return estatus del folio
     *
     * @throws SQLException Excepción de Sql
     */
    public FolioVO consultarEstatusDesCFolio(Connection con, String folio)
        throws SQLException {
        logger.info("Entrando al método consultarEstatusFolio()");

        Integer intEstatusFolio = null;
        FolioVO folioRegreso = new FolioVO();
        PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuffer sqlConsEst = new StringBuffer();
        try {
	        sqlConsEst.append(" SELECT F.IDESTATUS, CE.DESCRIPCION");
	        sqlConsEst.append(" FROM FOLIOS F,  CATESTATUS CE");
	        sqlConsEst.append(" WHERE ( F.IDESTATUS = CE.IDESTATUS )");  
	        sqlConsEst.append(" AND F.FOLIO = ? ");
	        
	        ps = con.prepareStatement(sqlConsEst.toString());
	        agregarPs(1, ps, folio, String.class);
	        logger.debug("consultarEstatusFolio() -- Query del Estatus del Folio: " +
	            sqlConsEst.toString() + " -- Valores: " + folio);
	      
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	        	folioRegreso.setIdEstatus(Integer.valueOf(rs.getInt("IDESTATUS")));
	            folioRegreso.setDescEstatus(rs.getString("DESCRIPCION"));
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return folioRegreso;
    }

    /**
     * llenado del folioVo
     *
     * @param rs ResultSet del folio
     *
     * @return folioVO con los datos del folio
     *
     * @throws SQLException Excepción de Sql
     */
    private FolioVO getFromResultSet(ResultSet rs) throws SQLException {
        FolioVO folioVO = new FolioVO();

        folioVO.setFolio(rs.getString("FOLIO"));
        folioVO.setNip(rs.getInt("NIP") != 0 ?
        		Integer.valueOf(rs.getInt("NIP")) : null);
        folioVO.setIdEstatus(rs.getInt("IDESTATUS") != 0 ?
        		Integer.valueOf(rs.getInt("IDESTATUS")) : null);
        if (rs.getString("DESCESTATUS")!= null) {
        	folioVO.setDescEstatus(rs.getString("DESCESTATUS"));
        } 
        if (rs.getString("ESNIMEI")!= null) {
        	folioVO.setEsnImei(rs.getString("ESNIMEI"));
        }
        if (rs.getString("MATERIAL")!= null) {
        	folioVO.setMaterial(rs.getString("MATERIAL"));
        }
        if (rs.getString("CVEOFICINADEVENTAS")!= null) {
        	folioVO.setCveOficinaDeVentas(rs.getString("CVEOFICINADEVENTAS"));
        }
        if (rs.getString("CAC")!= null) {
        	folioVO.setDescOficinaDeVentas(rs.getString("CAC"));
        }
        if (rs.getString("REGION")!= null) {
        	folioVO.setRegion(rs.getString("REGION"));
        }
        if (rs.getString("CVEMARCA")!= null) {
        	folioVO.setCveMarca(rs.getString("CVEMARCA"));
        }
        if (rs.getString("MARCA")!= null) {
        	folioVO.setDescMarca(rs.getString("MARCA"));
        }
        if (rs.getString("CVEMODELO")!= null) {
        	folioVO.setCveModelo(rs.getString("CVEMODELO"));
        }
        folioVO.setPlataforma(rs.getInt("PLATAFORMA") != 0 ?
        		Integer.valueOf(rs.getInt("PLATAFORMA")) : null);
        if (rs.getString("NOMPLAT")!= null) {
        	folioVO.setDescPlataforma(rs.getString("NOMPLAT"));
        }
        if (rs.getString("VENDIDO")!= null) {
        	folioVO.setVendido(rs.getString("VENDIDO"));
        }
        if (rs.getString("VENDIDO")!= null) {
        	folioVO.setVendido(rs.getString("VENDIDO"));
        }
        if (rs.getDate("FECHAFACTURACION")!= null) {
        	folioVO.setFechaFacturacion(rs.getDate("FECHAFACTURACION"));
        }
        if (rs.getString("ESTATUSSERIE")!= null) {
        	folioVO.setEstatusSerie(rs.getString("ESTATUSSERIE"));
        }
        if (rs.getString("NUMFACTURA")!= null) {
        	folioVO.setNumFactura(rs.getString("NUMFACTURA"));
        }
        if (rs.getString("CVEPROVEEDOR")!= null) {
        	folioVO.setCveProveedor(rs.getString("CVEPROVEEDOR"));
        }
        if (rs.getString("PROVEEDOR")!= null) {
        	folioVO.setDescProveedor(rs.getString("PROVEEDOR"));
        }
        if (rs.getString("COMENTARIOSAP")!= null) {
        	folioVO.setComentarioSap(rs.getString("COMENTARIOSAP"));
        }        
        if (rs.getString("TELEFONO")!= null) {
        	folioVO.setTelefono(rs.getString("TELEFONO"));
        }
        folioVO.setRegionTel(rs.getInt("REGIONTEL") != 0 ?
        		Integer.valueOf(rs.getInt("REGIONTEL")) : null);
        folioVO.setIdDistribuidor(rs.getInt("IDDISTRIBUIDOR") != 0 ?
        		Integer.valueOf(rs.getInt("IDDISTRIBUIDOR")) : null);
        if (rs.getString("DISTRIBUIDOR")!= null) {
        	folioVO.setDescDistribuidor(rs.getString("DISTRIBUIDOR"));
        }
        folioVO.setIdTipoCliente(rs.getInt("IDTIPOCLIENTE") != 0 ?
        		Integer.valueOf(rs.getInt("IDTIPOCLIENTE")) : null);
        if (rs.getString("TIPO")!= null) {
        	folioVO.setDescTipo(rs.getString("TIPO"));
        }
        if (rs.getString("CLIENTE")!= null) {
        	folioVO.setCliente(rs.getString("CLIENTE"));
        }
        if (rs.getDate("FECHAACTIVACION")!= null) {
        	folioVO.setFechaActivacion(rs.getDate("FECHAACTIVACION"));
        }
        if (rs.getString("TELCON1")!= null) {
        	folioVO.setTelCon1(rs.getString("TELCON1"));
        }
        if (rs.getString("TELCON2")!= null) {
        	folioVO.setTelCon2(rs.getString("TELCON2"));
        }
        if (rs.getString("EXT1")!= null) {
        	folioVO.setExt1(rs.getString("EXT1"));
        }
        if (rs.getString("EXT2")!= null) {
        	folioVO.setExt2(rs.getString("EXT2"));
        }
        if (rs.getString("EMAIL")!= null) {
        	folioVO.setEmail(rs.getString("EMAIL"));
        }
        if (rs.getString("ICCID")!= null) {
        	folioVO.setIccid(rs.getString("ICCID"));
        }
        if (rs.getString("FALLA")!= null) {
        	folioVO.setFalla(rs.getString("FALLA"));
        }
        if (rs.getString("ACCESORIOS")!= null) {
        	folioVO.setAccesorios(rs.getString("ACCESORIOS"));
        }
        if (rs.getString("NOTA")!= null) {
        	folioVO.setNota(rs.getString("NOTA"));
        }
        folioVO.setIdEquipoDePrestamo(rs.getInt("IDEQUIPODEPRESTAMO") != 0 ?
        		Integer.valueOf(rs.getInt("IDEQUIPODEPRESTAMO")) : null);
        if (rs.getDate("FECHAPRESTAMO")!= null) {
        	folioVO.setFechaPrestamo(rs.getDate("FECHAPRESTAMO"));
        }
        if (rs.getString("USUARIOPRESTAMO")!= null) {
        	folioVO.setUsuarioPrestamo(rs.getString("USUARIOPRESTAMO"));
        }
        if (rs.getDate("FECHAPRESTAMO")!= null) {
        	folioVO.setFechaPrestamo(rs.getDate("FECHAPRESTAMO"));
        }
        if (rs.getDate("FECHADEVOLUCION")!= null) {
        	folioVO.setFechaDevolucion(rs.getDate("FECHADEVOLUCION"));
        }
        if (rs.getDate("FECHAENTREGA")!= null) {
        	folioVO.setFechaEntrega(rs.getDate("FECHAENTREGA"));
        }
        if (rs.getString("USUARIOENTREGA")!= null) {
        	folioVO.setUsuarioEntrega(rs.getString("USUARIOENTREGA"));
        }
        folioVO.setIdAntena(rs.getInt("IDANTENA") != 0 ?
        		Integer.valueOf(rs.getInt("IDANTENA")) : null);
        folioVO.setDescAntena(rs.getString("ANTENA"));
        folioVO.setIdCarcaza(rs.getInt("IDCARCAZA") != 0 ?
        		Integer.valueOf(rs.getInt("IDCARCAZA")) : null);
        folioVO.setDescCarcaza(rs.getString("CARCAZA"));
        folioVO.setIdDisplay(rs.getInt("IDDISPLAY") != 0 ?
        		Integer.valueOf(rs.getInt("IDDISPLAY")) : null);
        folioVO.setDescDisplay(rs.getString("DISPLAY"));
        folioVO.setIdCamaraT(rs.getInt("IDCAMARAT") != 0 ?
        		Integer.valueOf(rs.getInt("IDCAMARAT")) : null);
        folioVO.setDescCamaraT(rs.getString("CAMARAT"));
        folioVO.setIdBotonesL(rs.getInt("IDBOTONESL") != 0 ?
        		Integer.valueOf(rs.getInt("IDBOTONESL")) : null);
        folioVO.setDescBotonesL(rs.getString("BOTONESL"));
        folioVO.setIdSensorH(rs.getInt("IDSENSORH") != 0 ?
        		Integer.valueOf(rs.getInt("IDSENSORH")) : null);
        folioVO.setDescSensorH(rs.getString("SENSORH"));
        folioVO.setIdTeclado(rs.getInt("IDTECLADO") != 0 ?
        		Integer.valueOf(rs.getInt("IDTECLADO")) : null);
        if (rs.getString("TECLADO")!= null) {
        	folioVO.setDescTeclado(rs.getString("TECLADO"));
        }
        if (rs.getString("DESCEDOFISICO")!= null) {
        	folioVO.setDescEdoFisico(rs.getString("DESCEDOFISICO"));
        }
        if (rs.getString("FOLIOMASIVO")!= null) {
        	folioVO.setFolioMasivo(rs.getString("FOLIOMASIVO"));
        }
        
        try {
            folioVO.setFechaAlta(DateUtil.stringToDateLarge(rs.getString("FECHAALTA")));
        }
        catch (ECACException ex) {
            logger.error("llenarFoliovo() - Error al convertir la Fecha!", ex);
        }
        
        if (rs.getString("USUARIOALTA")!= null) {
        	folioVO.setUsuarioAlta(rs.getString("USUARIOALTA"));
        }
        if (rs.getString("NOMBREFACTURASAP")!= null) {
        	folioVO.setNombreFacturaSap(rs.getString("NOMBREFACTURASAP"));
        }

        return folioVO;
    }
    
    /**
     * llenado del folioVo
     *
     * @param rs ResultSet del folio
     *
     * @return folioVO con los datos del folio
     *
     * @throws SQLException Excepción de Sql
     */
    private FolioVO getFromResultSetOptimo(ResultSet rs) throws SQLException {
        FolioVO folioVO = new FolioVO();

        folioVO.setFolio(rs.getString("FOLIO"));
        folioVO.setIdEstatus(rs.getInt("IDESTATUS") != 0 ?
        		Integer.valueOf(rs.getInt("IDESTATUS")) : null);
        if (rs.getString("ESTATUS")!= null) {
        	folioVO.setDescEstatus(rs.getString("ESTATUS"));
        } 
        if (rs.getString("ESNIMEI")!= null) {
        	folioVO.setEsnImei(rs.getString("ESNIMEI"));
        }
        if (rs.getString("CLIENTE")!= null) {
        	folioVO.setCliente(rs.getString("CLIENTE"));
        }
        if (rs.getString("IDCAC")!= null) {
        	folioVO.setCveOficinaDeVentas(rs.getString("IDCAC"));
        }
        if (rs.getString("CAC")!= null) {
        	folioVO.setDescOficinaDeVentas(rs.getString("CAC"));
        }        
        if (rs.getString("TELEFONO")!= null) {
        	folioVO.setTelefono(rs.getString("TELEFONO"));
        }
        
        if (rs.getString("FALLA")!= null) {
        	folioVO.setFalla(rs.getString("FALLA"));
        }
        try {
            folioVO.setFechaAlta(DateUtil.stringToDateLarge(rs.getString("FECHAALTA")));
        }
        catch (ECACException ex) {
            logger.error("llenarFoliovo() - Error al convertir la Fecha!", ex);
        }
        return folioVO;
    }

    /**
     * Metodo consultarComenEstatus: Metodo para buscar el comentario del estatus de un folio
     * @author VIB2AF8 Silvia Ibañez Valerio
     * @param con : Conexion a la Base de Datos
     * @param folio : Numero de Folio
     * @param idEstatus : Numero de Estatus
     * @throws SQLException se arroja Exception
     * @return String del comentario
     */
	public String consultarComenEstatus(Connection con, String folio, Integer idEstatus) throws SQLException {	
		logger.info("Entrando al método consultarComenEstatus()");

        Integer intEstatusFolio = null;
        String comentario = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
	        String sqlConsEst = "SELECT COMENTARIO FROM HISTESTATUS " + 
	        " WHERE FOLIO = ? " +
	        " AND IDESTATUS = ? ";
	        ps = con.prepareStatement(sqlConsEst);
	        agregarPs(1, ps, folio, String.class);
	        agregarPs(2, ps, idEstatus, Integer.class);
	        logger.debug("consultarComenEstatus() -- Query del Comentario Estatus : " +
	            sqlConsEst + " -- Valores: " + folio + ", " + idEstatus);
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	        	comentario = rs.getString("COMENTARIO");
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
		return comentario;
	}

	public String consultarOficinaVentas(Connection con, String folio)
    throws SQLException {
    logger.debug("Entrando al método consultarOficinaVentas(): " + folio);

    String cveOficina = null;

    PreparedStatement ps = null;
    ResultSet rs = null;
    try{
    StringBuffer sqlConsultaCAC = new StringBuffer("SELECT FOLIO, CVEOFICINADEVENTAS ");
    sqlConsultaCAC.append(" FROM FOLIOS WHERE FOLIO = '" + folio + "'");
    ps = con.prepareStatement(sqlConsultaCAC.toString());

    logger.debug("consultarOficinaVentas() -- CAC del Folio: " +
    		sqlConsultaCAC.toString());
    rs = ps.executeQuery();
    while (rs.next()) {
    	cveOficina = (rs.getString("CVEOFICINADEVENTAS"));
    }
    }
    finally{
    	ps.close();
    	rs.close();
    }
    return cveOficina;
	}

    public int contadorEquipoPrestamo(Connection con, ReporteVO reporteVO )
			throws SQLException {
		StringBuffer sqlConsulta = new StringBuffer();
		String cadenaLog = "";
		int contador = 0;
		String[] arrClavesAnteriores = null;
		int cantidad = 0;
		sqlConsulta.append(" SELECT COUNT(F.FOLIO) AS CANTIDAD ");	
		sqlConsulta.append(" FROM FOLIOS F  WHERE  F.REGION=? ");
		sqlConsulta.append(" AND IDEQUIPODEPRESTAMO IS NOT NULL ");

		String clavesAnteriores = null;
		if (null != reporteVO.getCveOficinaVentas()) {
			clavesAnteriores = getHistoricoClavesOfnaHist(con, reporteVO
					.getCveOficinaVentas());
			if (null != clavesAnteriores && !"".equals(clavesAnteriores))
				arrClavesAnteriores = clavesAnteriores.split(",");
			if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
				sqlConsulta.append(" AND F.CVEOFICINADEVENTAS = ?");
			} else {
				sqlConsulta.append(" AND (F.CVEOFICINADEVENTAS = ?");
				sqlConsulta.append(" OR F.CVEOFICINADEVENTAS IN ( ");
				for (int i = 0; i < arrClavesAnteriores.length; i++)
					sqlConsulta.append("?,");
				sqlConsulta.deleteCharAt(sqlConsulta
						.length() - 1);
				sqlConsulta.append(" )) ");
			}
		}

		sqlConsulta.append(" AND F.FECHADEVOLUCION < SYSDATE ");

		PreparedStatement ps1 = null;
		ResultSet rs1 = null;

		try {
			ps1 = con.prepareStatement(sqlConsulta.toString());
			agregarPs(1, ps1, reporteVO.getRegion(), String.class);
			cadenaLog = cadenaLog + reporteVO.getRegion() + ", ";

			if (null != reporteVO.getCveOficinaVentas()) {
				if (null == clavesAnteriores || "".equals(clavesAnteriores)) {
					agregarPs(2, ps1, reporteVO.getCveOficinaVentas(),
							String.class);
					cadenaLog = cadenaLog + reporteVO.getCveOficinaVentas()
							+ ", ";
				} else {
					agregarPs(2, ps1, reporteVO.getCveOficinaVentas(),
							String.class);
					cadenaLog = cadenaLog + reporteVO.getCveOficinaVentas()
							+ ", ";
					if (null != arrClavesAnteriores)
						for (int i = 0; i < arrClavesAnteriores.length; i++) {
							agregarPs(3 + i, ps1, arrClavesAnteriores[i],
									String.class);
							cadenaLog = cadenaLog + arrClavesAnteriores[i]
									+ ", ";
						}
				}
			}

			ps1.setQueryTimeout(Settings.TIMEOUT_QUERIES);
			rs1 = ps1.executeQuery();

			while (rs1.next()) {
				cantidad = rs1.getInt("CANTIDAD");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
        	ps1.close();
        	rs1.close();
		}
		return cantidad;
	}

	/**
	 * 
	 * @param con
	 * @param cveMaterial
	 * @return
	 * @throws SQLException
	 */
	public String consultarCVEMARCAM2KMarcas(Connection con, String cveMaterial)
			throws SQLException {
		logger.debug("Entra a consultarCVEMARCAM2KMarcas()");
		String descripcion = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		StringBuffer sqlConsultaEstatus = new StringBuffer();
		try {
			sqlConsultaEstatus.append(" SELECT CVEMARCAM2K ");
			sqlConsultaEstatus.append("  FROM CATSMARCA ");
			sqlConsultaEstatus.append("  WHERE CVEMARCA = ? ");
			ps = con.prepareStatement(sqlConsultaEstatus.toString());

			agregarPs(1, ps, cveMaterial, String.class);

			logger.debug("consultarDescripsion()-- Query del Estatus: "
					+ sqlConsultaEstatus + " -- Valores: " + cveMaterial);

			rs = ps.executeQuery();

			while (rs.next()) {
				descripcion = rs.getString("CVEMARCAM2K");
			}
		} finally {
        	ps.close();
        	rs.close();
		}
		return descripcion;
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
	
    public ArrayList<String> getListaHistorico(Connection con, String cveOfna)
			throws SQLException {
		logger.debug("Entra a metodo getHistoricoClavesOfna()");
		boolean estaVacio = true;

		if (con == null || cveOfna == null || "".equals(cveOfna)) {
			logger.debug("getLista:null.");
			return null;

		}

		ArrayList<String> lista = new ArrayList<String>();
		String query = "SELECT CVEOFICINADEVENTASANT FROM HISTCVEOFICINADEVENTAS WHERE "
				+ "CVEOFICINADEVENTAS = ? ";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, cveOfna);
		ResultSet rs = ps.executeQuery();
		logger.debug("getSegmentosdeRed() - Query ejecutado: " + query
				+ ", valores: " + cveOfna);
		while (rs.next()) {
			lista.add(rs.getString("CVEOFICINADEVENTASANT"));
		}
		if (lista.isEmpty()) {
			return lista;
		}
		if (rs != null) rs.close();
		ps.close();
		
		return lista;
	}
    
    /**
     * metodo que carga el historial de clave de oficina de ventas de la tabla HISTCVEOFICINADEVENTAS solamente
     * @param con Conexion con la base de datos
     * @param cveOfna Clave de la oficina de ventas
     * @return String lista con el historico de claves que ha tenido la oficina
     * @throws SQLException Excpecion de base de datos
     */
    public String getHistoricoClavesOfnaHist(Connection con, String cveOfna)  
        throws SQLException {
        logger.debug("Entra a metodo getHistoricoClavesOfna()");
        boolean estaVacio = true;
        if (con == null || cveOfna == null || "".equals(cveOfna)) {
            return null;
        }
        String query = "SELECT CVEOFICINADEVENTASANT FROM HISTCVEOFICINADEVENTAS WHERE " +
                "CVEOFICINADEVENTAS = ? AND ACTIVO = 1";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, cveOfna);
        ResultSet rs = ps.executeQuery();
        logger.debug("getSegmentosdeRed() - Query ejecutado: " +
                query + ", valores: " + cveOfna);
        StringBuffer claves = new StringBuffer();
        while (rs.next()) {
            estaVacio = false;
            claves.append(rs.getString("CVEOFICINADEVENTASANT"));
            claves.append(",");
        }
        if (!estaVacio) {
            claves.deleteCharAt(claves.length() - 1);
        }
        else {
            return null;
        }
        if (rs != null) rs.close();
        ps.close();
        
        return claves.toString();
    }
    
    public boolean editaFolio(Connection con, String folio, String cveUsuario, String marca, String modelo, String telefono,
			String nombre, String telContacto1, String telContacto2, String email, String iccid, String falla,
			String accesorios, String carcaza, String display, String teclado, String antena, String camarat, String botonesl, String sensorh)
            throws SQLException {
            boolean resp = false;
            logger.debug("Entra al metodo editaFolio()");
            PreparedStatement ps = null;

            try {
   	        String query = "UPDATE FOLIOS SET CVEMARCA = ?, CVEMODELO = ?, TELEFONO = ?, CLIENTE = ?, " +
   	        		"TELCON1 = ?, TELCON2 = ?, EMAIL = ?, ICCID = ?, FALLA = ?, ACCESORIOS = ?, " +
   	        		"DESCEDOFISICO = ? WHERE FOLIO = ?";

    	        ps = con.prepareStatement(query);
    	        agregarPs(1, ps, marca, String.class);
    	        agregarPs(2, ps, modelo, String.class);
    	        agregarPs(3, ps, telefono, String.class);
    	        agregarPs(4, ps, nombre, String.class);
    	        agregarPs(5, ps, telContacto1, String.class);
    	        agregarPs(6, ps, telContacto2, String.class);
    	        agregarPs(7, ps, email, String.class);
    	        agregarPs(8, ps, iccid, String.class);
    	        agregarPs(9, ps, falla, String.class);
    	        agregarPs(10, ps, accesorios, String.class);
    	        agregarPs(11, ps, "Carcaza: "+carcaza+", Mica de Display: "+display+", Teclado: "+teclado+", Camara: "+camarat+", Botones: "+botonesl+", Sensor: "+sensorh+", Antena: "+antena, String.class);
    	        agregarPs(12, ps, folio, String.class);
    	        
    	        if (ps.executeUpdate() == 1)
    	        	resp = true;
    	        
            } 
            finally {
            	ps.close();
            }
            logger.debug("Sale del metodo editaFolio()");        
            return resp;
        }
    
    //NBR Cambios para actualizar el modulo de resguardo
    public boolean actualizaFolioMR(Connection con, String imei) throws SQLException {
            boolean resp = false;
            logger.debug("Entra al metodo actualizaFolio() con " + imei);
            PreparedStatement ps = null;

            try {
   	        String query = "UPDATE IMEIS SET IMEISSTATUSENVIO = 'ERA' WHERE IMEIANTERIOR = ?";

    	        ps = con.prepareStatement(query);
    	        agregarPs(1, ps, imei, String.class);    	        
    	        
    	        if (ps.executeUpdate() == 1)
    	        	resp = true;
    	        
            } 
            finally {
            	ps.close();
            }
            logger.debug("Sale del metodo actualizaFolio()");        
            return resp;
        }
    
    public boolean cancelaFolioASUR(Connection con, String folio, Integer status)
            throws SQLException {
            boolean resp = false;
            logger.debug("Entra al metodo editaFolio()");
            PreparedStatement ps = null;

            try {
   	        String query = "UPDATE FOLIOS SET IDESTATUS= ? WHERE FOLIO = ?";

    	        ps = con.prepareStatement(query);
    	        agregarPs(1, ps, status, Integer.class);
    	        agregarPs(2, ps, folio, String.class);    	        
    	        
    	        if (ps.executeUpdate() == 1)
    	        	resp = true;
    	        
            } 
            finally {
            	ps.close();
            }
            logger.debug("Sale del metodo editaFolio()");        
            return resp;
        }
    
    public boolean saveCancelASUR(Connection con, String folio, Integer status)
            throws SQLException {
            boolean resp = false;
            logger.debug("Entra al metodo editaFolio()");
            PreparedStatement ps = null;

            try {
   	        String query = "INSERT INTO HISTESTATUS VALUES(?,SYSDATE,?,'ASURWEB','SE CANCELA EL FOLIO A PETICIÓN DE ASURION',null)";

    	        ps = con.prepareStatement(query);
    	        agregarPs(1, ps, folio, String.class);
    	        agregarPs(2, ps, status, Integer.class);
    	        if (ps.executeUpdate() == 1)
    	        	resp = true;
    	        
            } 
            finally {
            	ps.close();
            }
            logger.debug("Sale del metodo editaFolio()");        
            return resp;
        }
    
    public Object insertarDat(Connection con, Object vo, DatVO datObj) throws SQLException {
        FolioVO folioVO = (FolioVO) vo;
        String retorno = folioVO.getFolio();
        logger.debug("insertar() - folioVO: " + folioVO);
 
        PreparedStatement ps = null;
        PreparedStatement fd = null;
        StringBuffer cadenaLog = new StringBuffer("");
        boolean indicadorInsert = true;
        String fechaAltaFolio;
        try {
	        StringBuffer sqlInsertaFolio = new StringBuffer("INSERT INTO FOLIOS ( FOLIO,  ");
	        sqlInsertaFolio.append(" NIP, IDESTATUS, ESNIMEI, CVEOFICINADEVENTAS, REGION,");
	        sqlInsertaFolio.append(" CVEMARCA, CVEMODELO, PLATAFORMA, VENDIDO, FECHAFACTURACION,");
	        sqlInsertaFolio.append(" ESTATUSSERIE, NUMFACTURA, CVEPROVEEDOR, COMENTARIOSAP, TELEFONO,");
	        sqlInsertaFolio.append(" REGIONTEL, IDDISTRIBUIDOR, IDTIPOCLIENTE,   CLIENTE,");
	        sqlInsertaFolio.append(" FECHAACTIVACION, TELCON1, TELCON2,  EXT1, EXT2,");
	        sqlInsertaFolio.append(" EMAIL, ICCID, FALLA, ACCESORIOS,");
	        sqlInsertaFolio.append(" NOTA, IDEQUIPODEPRESTAMO, FECHAPRESTAMO, USUARIOPRESTAMO, ");
	        sqlInsertaFolio.append(" FECHADEVOLUCION, FECHAENTREGA, USUARIOENTREGA, IDANTENA, ");
	        sqlInsertaFolio.append(" IDCARCAZA, IDDISPLAY, IDTECLADO, ");	
	        sqlInsertaFolio.append(" DESCEDOFISICO, FECHAALTA,  USUARIOALTA, NOMBREFACTURASAP, " +
	                "FOLIOPADRE, FOLIOMASIVO, EPOPRESTAMOCSA,  CACSEGUIMIENTO, MATERIAL, ALMACEN, MAT9000, " +
	                " ASESORIAS, TIPOASESORIA, FECHAACTIVACIONIMEI, CLAIMID, FOLIOASURION, PAYMENTS, PAYMENTD, FOLIOSMART, IDCAMARAT, IDBOTONESL, IDSENSORH)");
	        sqlInsertaFolio.append(" VALUES (?,?,?,?,?,?," + "?,?,?,?,?," + "?,?,?,?,?," + "?,?,?,?," +
	            "?,?,?,?,?," + "?,?,?,?," + "?,?,?,?,?,?,?,?," + "?,?,?," + "?,?,?," + "?,?,?,?,?,?,?,?, ? , ?, ?, ?, ? ,?,?,?,?,?,?)");
	        ps = con.prepareStatement(sqlInsertaFolio.toString());
	        logger.debug("insertar() - Folio a Insertar: " + folioVO.getFolio());
	        agregarInsertar(folioVO, ps, cadenaLog);
	        cadenaLog.append(folioVO.getDescEdoFisico() + ", " + 
	            new java.sql.Date(DateUtil.getFechaActualMillis(folioVO.getDiferenciaHoraria())) + 
	            ", " + folioVO.getUsuarioAlta() + ", " + folioVO.getNombreFacturaSap() + ", " + folioVO.getFechaActivacionImei());
	        logger.debug("insertar() - Query: " + sqlInsertaFolio.toString() + 
	                " -- Valores: " + cadenaLog);
	        int intResp = ps.executeUpdate();
	        logger.debug("insertar() - Resultado Query: " + intResp);
	        if(intResp==1){
	        	sqlInsertaFolio = new StringBuffer(" INSERT INTO IMEIS (IMEISID,IMEIANTERIOR,FOLIOSISACT,MARCAANT,MODELOANT,FUERZAVENTAS,NOMBREDAT,IMEINUEVO,MARCA,MODELO,CLIENTE,TELEFONO,PAGOADMVO, ");
	        	sqlInsertaFolio.append(" FOLIOASURION,IMEISSTATUSENVIO,IMEISALTADATE,NOGUIA,FECHAINGRESO,FECHAENVIO,ACCESORIOS,OBSERVACION,STATUSMOVIL,STATUSMOVILMENSAJE,USUARIOCANCELA, "); 
	        	sqlInsertaFolio.append(" FECHARECIBIDO,DIASDESFASE,COSTOUNIFICADOANTERIOR,COSTOUNIFICADONUEVO,ORDENBES,CUENTACLIENTE,FOLIO)" ); 
	        	sqlInsertaFolio.append(" VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,SYSDATE,?,SYSDATE,null,0,null,0,0,'-', null,0,?,?,?,?,?) ");
		        fd = con.prepareStatement(sqlInsertaFolio.toString());
		        logger.debug("insertar() - Folio a Insertar: " + folioVO.getFolio());
		        agregarInsertarIMEIS(datObj, fd, cadenaLog, folioVO.getFolio());
		        cadenaLog.append(folioVO.getDescEdoFisico() + ", " + 
		            new java.sql.Date(DateUtil.getFechaActualMillis(folioVO.getDiferenciaHoraria())) + 
		            ", " + folioVO.getUsuarioAlta() + ", " + folioVO.getNombreFacturaSap() + ", " + folioVO.getFechaActivacionImei());
		        logger.debug("insertar() - Query: " + sqlInsertaFolio.toString() + 
		                " -- Valores: " + cadenaLog);
		        fd.executeUpdate();
	        }

        } 
        finally {
        	ps.close();
        }
        return retorno;
    }
    private void agregarInsertarIMEIS(DatVO datVO, PreparedStatement ps, StringBuffer cadenaLog, String folio) throws SQLException {
        agregarPs(1, ps, folio, String.class);
        agregarPs(2, ps, datVO.getImeiAnterior(), String.class);
        agregarPs(3, ps, datVO.getFolioSISACT(), String.class);
        agregarPs(4, ps, datVO.getMarcaAnt(), String.class);
        agregarPs(5, ps, datVO.getModeloAnt(), String.class);
        agregarPs(6, ps, datVO.getFuerzaVentas(), String.class);
        agregarPs(7, ps, datVO.getNombreDAT(), String.class);
        agregarPs(8, ps, datVO.getImeiNuevo(), String.class);
        agregarPs(9, ps, datVO.getMarca(), String.class);
        agregarPs(10, ps, datVO.getModelo(), String.class);                       
        agregarPs(11, ps, datVO.getCliente(), String.class);
        agregarPs(12, ps, datVO.getTelefono(), String.class);
        agregarPs(13, ps, datVO.getPagoADMVO(), String.class);
        agregarPs(14, ps, datVO.getFolioAsurion(), String.class);
        agregarPs(15, ps, datVO.getEstatus(), String.class);            
        agregarPs(16, ps, datVO.getNumGuia(), String.class);
        agregarPs(17, ps, datVO.getCostoUnificadoImeiAnterior(), String.class);
        agregarPs(18, ps, datVO.getCostoUnificadoImeiNuevo(), String.class);            
        agregarPs(19, ps, datVO.getNumeroOrden(), String.class);            
        agregarPs(20, ps, datVO.getNumerodeCuentaCliente(), String.class);  
        agregarPs(21, ps, folio, String.class);
    }
}
