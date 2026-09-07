package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;

public class DiagnosticoDAO extends CommandDAO {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(DiagnosticoDAO.class);

    /**
     * Este metodo realiza la insercion de un registro en la tabla Diagnostico
     *
     * @param con Conexion a la BD
     * @param vo Objeto VO Diagnostico que posee todos los atributos a insertar
     *
     * @return el folios que se inserto
     *
     * @throws SQLException Excepci�n de Sql
     */
    public Object insertar(Connection con, Object vo) throws SQLException {
        DiagnosticoVO diagnosticovo = (DiagnosticoVO) vo;

        PreparedStatement ps = null;
        StringBuffer cadenaLog = new StringBuffer("");
        
        logger.debug("insertar() - Datos del DiagnosticoVO: " + diagnosticovo);
        try {

 	        StringBuffer sqlDiagnostico = new StringBuffer("INSERT INTO DIAGNOSTICO " +
	                "(FOLIO,IDFALLA,DIAGNOSTICO,USUARIODIAGNOSTICO,FECHADIAGNOSTICO,IDGARANTIA," +
	                "COMENGARANTIA,FALLAFUERAC, FECHAFUERACAJA, " +
	                "IDINCUMPLIMIENTO, FECHAINCUMPLIMIENT, " +
	                "IDCSA, NOMMENSAJERO, FECHAENVIO, NOGUIA, COSTOCOTIZACION, " +
	                "IDREINCIDENCIA, DIASCOMPENSACION, FECHARECEPCIONCSA, REPARACION, TIPOREPARACION," +
	                "FECHAREPARACION, FACTURAREPARACION, " +
	                "COSTO, REPEXPRESS, NUEVOESNIMEI, REVCONTROL, FECHAREVISION, " +
	                "NOMASESORENTREGA, USUARIOREPARA, ACCESORIOSCSA, COSTOIVA, USERENTREGA, FOLIOECAC, " +
	                "FALLAS, PRODUCTO8, SERIEPIN, FACTURAREPARACION2, FOLIOECAC2, VIRTUAL) VALUES" +
	                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
/*FACTURACION SEED STOCK
	        StringBuffer sqlDiagnostico = new StringBuffer("INSERT INTO DIAGNOSTICO " +
	                "(FOLIO,IDFALLA,DIAGNOSTICO,USUARIODIAGNOSTICO,FECHADIAGNOSTICO,IDGARANTIA," +
	                "COMENGARANTIA,FALLAFUERAC, FECHAFUERACAJA, " +
	                "IDINCUMPLIMIENTO, FECHAINCUMPLIMIENT, " +
	                "IDCSA, NOMMENSAJERO, FECHAENVIO, NOGUIA, COSTOCOTIZACION, " +
	                "IDREINCIDENCIA, DIASCOMPENSACION, FECHARECEPCIONCSA, REPARACION, TIPOREPARACION," +
	                "FECHAREPARACION, FACTURAREPARACION, " +
	                "COSTO, REPEXPRESS, NUEVOESNIMEI, REVCONTROL, FECHARECEPCION, FECHAREVISION, " +
	                "NOMASESORENTREGA, USUARIOREPARA, ACCESORIOSCSA, COSTOIVA, USERENTREGA, FOLIOECAC, " +
	                "FALLAS, PRODUCTO8) VALUES" +
	                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
----------------------*/
            logger.debug("insertar():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: diagnosticovo.getFolio()a]");
	        ps = con.prepareStatement(sqlDiagnostico.toString());
	
	        agregarPs(1, ps, diagnosticovo.getFolio(), String.class);
	        agregarPs(2, ps, diagnosticovo.getIdFalla(), Integer.class);
	        agregarPs(3, ps, diagnosticovo.getDiagnostico(), String.class);
	        agregarPs(4, ps, diagnosticovo.getUsuarioDiagnostico(), String.class);
	        agregarPs(5, ps, diagnosticovo.getFechaDiagnostico(), Timestamp.class);
	        agregarPs(6, ps, diagnosticovo.getIdGarantia(), Integer.class);
	        agregarPs(7, ps, diagnosticovo.getComentarioGarantia(), String.class);
	        agregarPs(8, ps, diagnosticovo.getFallaFueraC(), String.class);
	        agregarPs(9, ps, diagnosticovo.getFechaFueraCaja(), Timestamp.class);
	        agregarPs(10, ps, diagnosticovo.getIdIncumplimiento(), Integer.class);
	        agregarPs(11, ps, diagnosticovo.getFechaIncumplimiento(), Timestamp.class);
	        agregarPs(12, ps, diagnosticovo.getIdCsa(), Integer.class);
	        agregarPs(13, ps, diagnosticovo.getNomMensajero(), String.class);
	        agregarPs(14, ps, diagnosticovo.getFechaEnvio(), Timestamp.class);
	        agregarPs(15, ps, diagnosticovo.getNoGuia(), String.class);
	        agregarPs(16, ps, diagnosticovo.getCostoCotizacion(), Float.class);
	        agregarPs(17, ps, diagnosticovo.getIdReincidencia(), Integer.class);
	        agregarPs(18, ps, diagnosticovo.getDiasCompensacion(), Integer.class);
	        agregarPs(19, ps, diagnosticovo.getFechaRecepcion(), Timestamp.class);
	        agregarPs(20, ps, diagnosticovo.getReparacion(), String.class);
	        agregarPs(21, ps, diagnosticovo.getTipoReparacion(), Integer.class);
	        agregarPs(22, ps, diagnosticovo.getFechaReparacion(), Timestamp.class);
	        agregarPs(23, ps, diagnosticovo.getFacturaReparacion(), String.class);
	        agregarPs(24, ps, diagnosticovo.getCosto(), Float.class);
	        agregarPs(25, ps, diagnosticovo.getRepExpress(), String.class);
	        agregarPs(26, ps, diagnosticovo.getNuevoEsnImei(), String.class);
	        agregarPs(27, ps, diagnosticovo.getRevControl(), String.class);
	        //quitando la insercion de fechaRecepcion 	       	      
	        
	        agregarPs(28, ps, diagnosticovo.getFechaRevision(), Timestamp.class);
	        agregarPs(29, ps, diagnosticovo.getNomAsesorEntrega(), String.class);
	        agregarPs(30, ps, diagnosticovo.getUsuarioRepara(), String.class);
	        agregarPs(31, ps, diagnosticovo.getAccesoriosCsa(), String.class);
	        agregarPs(32, ps, diagnosticovo.getCostoIva(), Float.class);
	        agregarPs(33, ps, diagnosticovo.getCveUserEntrega(), String.class);
	        if (diagnosticovo.getFolioEcac()==null)
	        	diagnosticovo.setFolioEcac(0L);
	        agregarPs(34, ps, diagnosticovo.getFolioEcac(), Long.class);
	        agregarPs(35, ps, diagnosticovo.getFallas(), String.class);
	        agregarPs(36, ps, diagnosticovo.getProducto8(), Integer.class);
/*FACTURACION SEED STOCK*/

	        agregarPs(37, ps, diagnosticovo.getNuevoSeriePin(), String.class);
	        agregarPs(38, ps, diagnosticovo.getFacturaReparacion2(), String.class);
	        if (diagnosticovo.getFolioEcac2()==null)
	        	diagnosticovo.setFolioEcac2(0L);
	        agregarPs(39, ps, diagnosticovo.getFolioEcac2(), Long.class);		        
/*----------------------*/
	        
	        agregarPs(40, ps, diagnosticovo.getIsVirtual(), String.class);
	        agregarLogInsertar(diagnosticovo, cadenaLog);

            logger.debug("insertar() - operación ejecutada correctamente");
	        int iDiagnostico = ps.executeUpdate();
	        logger.debug("Se inserto el registro en Diagnostico");
        }
        finally {
        	ps.close();
        }	
        return diagnosticovo.getFolio();
    }
    
    /**
     * Este metodo se encarga de ejecutar la actualzacion de estatus de un folio y realiza
     * modificaciones en las tablas de FOLIOS, en la de HISESTATUS y en la de DIAGNOSTICO
     *
     * @param con La conexi�n a BD necesaria para poder realizar los inserts y updates
     * @param vo de diagnostico que contiene los atributos a necesitar para la actualizacion
     *
     * @throws SQLException Excepci�n de Sql
     */
    public void actualizar(Connection con, Object vo) throws SQLException {
        DiagnosticoVO diagnosticovo = (DiagnosticoVO) vo;
        PreparedStatement ps = null;
        StringBuffer cadenaLog = new StringBuffer("");
        
        logger.debug("actualizar() - Entrando al metodo actualizar() " + diagnosticovo);
        try {
	        StringBuffer sqlDiagnostico = new StringBuffer("UPDATE DIAGNOSTICO SET FOLIO =? ");
	        llenarStringBuffer1(diagnosticovo, sqlDiagnostico);
	        
	        if (diagnosticovo.getRepExpress() != null) {
	            sqlDiagnostico.append(", REPEXPRESS= ?");
	        }
	
	        if (diagnosticovo.getNuevoEsnImei() != null) {
	            sqlDiagnostico.append(",NUEVOESNIMEI = ?");
	        }
	
	        if (diagnosticovo.getRevControl() != null) {
	            sqlDiagnostico.append(", REVCONTROL= ?");
	        }
	
	        if (diagnosticovo.getFechaRecepcion() != null) {
	            sqlDiagnostico.append(", FECHARECEPCION= ?");
	        }
	
	        if (diagnosticovo.getFechaRevision() != null) {
	            sqlDiagnostico.append(", FECHAREVISION= ?");
	        }
	
	        if (diagnosticovo.getNomAsesorEntrega() != null) {
	            sqlDiagnostico.append(", NOMASESORENTREGA= ?");
	        }
	
	        if (diagnosticovo.getUsuarioRepara() != null) {
	            sqlDiagnostico.append(", USUARIOREPARA= ?");
	        }
	
	        if (diagnosticovo.getAccesoriosCsa() != null) {
	            sqlDiagnostico.append(", ACCESORIOSCSA= ?");
	        }
	
	        if (diagnosticovo.getUsuarioEnvia() != null) {
	            sqlDiagnostico.append(", USUARIOENVIA= ?");
	        }
	        if (diagnosticovo.getCostoIva() != null) {
	            sqlDiagnostico.append(", COSTOIVA= ?");
	        }
	        
	        //se agregan los datos del segundo envio
	        if (diagnosticovo.getIdCsa2() != null) {
	            sqlDiagnostico.append(", IDCSA2 = ?");
	        }
	        if (diagnosticovo.getNoGuia2() != null) {
	            sqlDiagnostico.append(", NOGUIA2= ?");
	        }
	        if (diagnosticovo.getFechaEnvio2() != null) {
	            sqlDiagnostico.append(", FECHAENVIO2= ?");
	        }
	        if (diagnosticovo.getNomMensajero2() != null) {
	            sqlDiagnostico.append(", NOMENSAJERO2= ?");
	        }
	        if (diagnosticovo.getFechaRecepcion2() != null) {
	            sqlDiagnostico.append(", FECHARECEPCION2= ?");
	        }
	        if (diagnosticovo.getDiasCompensacion2() != null) {
	            sqlDiagnostico.append(", DIASCOMPENSACION2 = ?");
	        } 
	        if (diagnosticovo.getAccesoriosCsa2() != null) {
	            sqlDiagnostico.append(", ACCESORIOSCSA2= ?");
	        } 
	        if (diagnosticovo.getIdReincidencia2() != null) {
	            sqlDiagnostico.append(", IDREINCIDENCIA2= ?");
	        } 
	        if (diagnosticovo.getUsuarioEnvia2() != null) {
	            sqlDiagnostico.append(", USUARIOENVIA2= ?");
	        } 
	        if (diagnosticovo.getCveUserEntrega() != null) {
	            sqlDiagnostico.append(", USERENTREGA= ?");
	        }
	        if (diagnosticovo.getEnviadoADescuento() != null) {
	            sqlDiagnostico.append(", ENVIADOADESC = ?");
	        }
	        if (diagnosticovo.getFolioEcac() != null) {
	            sqlDiagnostico.append(", FOLIOECAC = ?");
	        }
	        if (diagnosticovo.getFallas() != null) {
	            sqlDiagnostico.append(", FALLAS = ?");
	        }
	        if (diagnosticovo.getProducto8() != null) {
	            sqlDiagnostico.append(", PRODUCTO8 = ?");
	        }
/*FACTURACION SEED STOCK*/
	        if (diagnosticovo.getNuevoSeriePin() != null) {
	            sqlDiagnostico.append(", SERIEPIN = ?");
	        }
	        if (diagnosticovo.getFacturaReparacion2() != null) {
	            sqlDiagnostico.append(", FACTURAREPARACION2= ?");
	        }
	        if (diagnosticovo.getFolioEcac2() != null) {
	            sqlDiagnostico.append(", FOLIOECAC2 = ?");
	        }
	        
	        if (diagnosticovo.getIsVirtual() != null) {
	            sqlDiagnostico.append(", VIRTUAL = ?");
	        }
/*-----------------------*/	        
	        //se agregarin los datos del segundo envio
	        
	        
	        sqlDiagnostico.append(" WHERE FOLIO = ?");
	
	        // Se construye dinamicamente la asignacion de los valores
	        int contador = 1;
	        ps = con.prepareStatement(sqlDiagnostico.toString());
	        
	        contador = agregarPsActualizarParte1(diagnosticovo, ps, cadenaLog, contador);
	        contador = agregarPsActualizarParte2(diagnosticovo, ps, cadenaLog, contador);
	        agregarPsActualizarParte3(diagnosticovo, ps, cadenaLog, contador);
	
	        cadenaLog = cadenaLog.delete(cadenaLog.length() - 2, cadenaLog.length());
            logger.info("UPDATE() ejecutado - contador: {}", LogUtils.sanitize(contador));
	        
	        int iDiagnostico = ps.executeUpdate();
        } 
        finally {
        	ps.close();
        }
    }
    
    /**
     * Metodo que consulta si existe un registro
     *
     * @param con La conexi�n a BD necesaria para poder realizar la consulta
     * @param folio Indica el filtro de la consulta
     *
     * @return Boolean indica si el registro existe o no
     *
     * @throws SQLException Excepci�n de Sql
     */
    public String consultaExistente(Connection con, String folio)
        throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        String retorno = null;
        try {
	        List listaRegistrosIncum = new LinkedList();
	
	        logger.info("Entrando al m�todo consultaExistente()");
	
	        StringBuffer sqlConsulaFolioD = new StringBuffer(" SELECT FOLIO ");
	        sqlConsulaFolioD.append(" FROM DIAGNOSTICO ");
	        sqlConsulaFolioD.append(" WHERE FOLIO = ? ");
	
	        ps = con.prepareStatement(sqlConsulaFolioD.toString());
	        agregarPs(1, ps, folio, String.class);
	        rs = ps.executeQuery(); //Ejecuci�n de Query


            logger.debug("consultaExistente() -- ejecución con folio:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: sqlConsulaFolioD.toString() , folio]");
	        while (rs.next()) {
	            retorno = rs.getString("FOLIO");
	        }
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return retorno;
    }
    
    /**
     * @param cadenaLog
     */
    private void agregarLogInsertar(DiagnosticoVO diagnosticovo, StringBuffer cadenaLog) {
        cadenaLog.append(diagnosticovo.getFolio() + ", ");
        cadenaLog.append(diagnosticovo.getIdFalla() + ", ");
        cadenaLog.append(diagnosticovo.getDiagnostico() + ", ");
        cadenaLog.append(diagnosticovo.getUsuarioDiagnostico() + ", ");
        cadenaLog.append(diagnosticovo.getFechaDiagnostico() + ", ");
        cadenaLog.append(diagnosticovo.getIdGarantia() + ", ");
        cadenaLog.append(diagnosticovo.getComentarioGarantia() + ", ");
        cadenaLog.append(diagnosticovo.getFallaFueraC() + ", ");
        cadenaLog.append(diagnosticovo.getFechaFueraCaja() + ", ");
        cadenaLog.append(diagnosticovo.getIdIncumplimiento() + ", ");
        cadenaLog.append(diagnosticovo.getFechaIncumplimiento() + ", ");
        cadenaLog.append(diagnosticovo.getIdCsa() + ", ");
        cadenaLog.append(diagnosticovo.getNomMensajero() + ", ");
        cadenaLog.append(diagnosticovo.getFechaEnvio() + ", ");
        cadenaLog.append(diagnosticovo.getNoGuia() + ", ");
        cadenaLog.append(diagnosticovo.getCostoCotizacion() + ", ");
        cadenaLog.append(diagnosticovo.getIdReincidencia() + ", ");
        cadenaLog.append(diagnosticovo.getDiasCompensacion() + ", ");
        cadenaLog.append(diagnosticovo.getFechaRecepcion() + ", ");
        cadenaLog.append(diagnosticovo.getReparacion() + ", ");
        cadenaLog.append(diagnosticovo.getTipoReparacion() + ", ");
        cadenaLog.append(diagnosticovo.getFechaReparacion() + ", ");
        cadenaLog.append(diagnosticovo.getFacturaReparacion() + ", ");
        cadenaLog.append(diagnosticovo.getCosto() + ", ");
        cadenaLog.append(diagnosticovo.getRepExpress() + ", ");
        cadenaLog.append(diagnosticovo.getNuevoEsnImei() + ", ");
        cadenaLog.append(diagnosticovo.getRevControl() + ", ");
        cadenaLog.append(diagnosticovo.getFechaRecepcion() + ", ");
        cadenaLog.append(diagnosticovo.getFechaRevision() + ", ");
        cadenaLog.append(diagnosticovo.getNomAsesorEntrega() + ", ");
        cadenaLog.append(diagnosticovo.getUsuarioRepara() + ", ");
        cadenaLog.append(diagnosticovo.getAccesoriosCsa() + ", ");
        cadenaLog.append(diagnosticovo.getCostoIva());
    }
    
    /**
     * @param diagnosticovo
     * @param sqlDiagnostico
     */
    private void llenarStringBuffer1(DiagnosticoVO diagnosticovo, StringBuffer sqlDiagnostico) {
        if (diagnosticovo.getIdFalla() != null) {
            sqlDiagnostico.append(", IDFALLA= ?");
        }

        if (diagnosticovo.getDiagnostico() != null) {
            sqlDiagnostico.append(", DIAGNOSTICO = ?");
        }

        if (diagnosticovo.getFechaDiagnostico() != null) {
            sqlDiagnostico.append(", FECHADIAGNOSTICO= ?");
        }

        if (diagnosticovo.getIdGarantia() != null) {
            sqlDiagnostico.append(", IDGARANTIA= ?");
        }

        if (diagnosticovo.getComentarioGarantia() != null) {
            sqlDiagnostico.append(", COMENGARANTIA= ?");
        }

        if (diagnosticovo.getFallaFueraC() != null) {
            sqlDiagnostico.append(", FALLAFUERAC= ?");
        }

        if (diagnosticovo.getFechaFueraCaja() != null) {
            sqlDiagnostico.append(", FECHAFUERACAJA= ?");
        }

        if (diagnosticovo.getIdIncumplimiento() != null) {
            sqlDiagnostico.append(", IDINCUMPLIMIENTO= ?");
        }

        if (diagnosticovo.getFechaIncumplimiento() != null) {
            sqlDiagnostico.append(", FECHAINCUMPLIMIENT= ?");
        }

        if (diagnosticovo.getIdCsa() != null) {
            sqlDiagnostico.append(",IDCSA = ?");
        }

        if (diagnosticovo.getNomMensajero() != null) {
            sqlDiagnostico.append(",NOMMENSAJERO= ?");
        }

        if (diagnosticovo.getFechaEnvio() != null) {
            sqlDiagnostico.append(", FECHAENVIO = ?");
        }

        if (diagnosticovo.getNoGuia() != null) {
            sqlDiagnostico.append(", NOGUIA= ?");
        }

        if (diagnosticovo.getCostoCotizacion() != null) {
            sqlDiagnostico.append(", COSTOCOTIZACION= ?");
        }

        if (diagnosticovo.getIdReincidencia() != null) {
            sqlDiagnostico.append(", IDREINCIDENCIA= ?");
        }

        if (diagnosticovo.getDiasCompensacion() != null) {
            sqlDiagnostico.append(", DIASCOMPENSACION= ?");
        }

        if (diagnosticovo.getFechaRecepcionCSA() != null) {
            sqlDiagnostico.append(", FECHARECEPCIONCSA= ?");
        }

        if (diagnosticovo.getReparacion() != null) {
            sqlDiagnostico.append(", REPARACION= ?");
        }

        if (diagnosticovo.getTipoReparacion() != null) {
            sqlDiagnostico.append(",TIPOREPARACION = ?");
        }

        if (diagnosticovo.getFechaReparacion() != null) {
            sqlDiagnostico.append(", FECHAREPARACION= ?");
        }

        if (diagnosticovo.getFacturaReparacion() != null) {
            sqlDiagnostico.append(", FACTURAREPARACION= ?");
        }
        
        if (diagnosticovo.getCosto() != null) {
            sqlDiagnostico.append(", COSTO= ?");
        }
    }
    
    /**
     * @param diagnosticovo
     * @param ps
     * @param cadenaLog
     * @param contador
     * @return
     * @throws SQLException
     */
    private int agregarPsActualizarParte1(DiagnosticoVO diagnosticovo, 
        PreparedStatement ps, StringBuffer cadenaLog, int contador) throws SQLException {
        agregarPs(contador++, ps, diagnosticovo.getFolio(), String.class);
        cadenaLog.append(diagnosticovo.getFolio() + ", ");

        if (diagnosticovo.getIdFalla() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdFalla(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdFalla() + ", ");
        }

        if (diagnosticovo.getDiagnostico() != null) {
            agregarPs(contador++, ps, diagnosticovo.getDiagnostico(), String.class);
            cadenaLog.append(diagnosticovo.getDiagnostico() + ", ");
        }

        if (diagnosticovo.getFechaDiagnostico() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaDiagnostico(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaDiagnostico() + ", ");
        }

        if (diagnosticovo.getIdGarantia() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdGarantia(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdGarantia() + ", ");
        }

        if (diagnosticovo.getComentarioGarantia() != null) {
            agregarPs(contador++, ps, diagnosticovo.getComentarioGarantia(), String.class);
            cadenaLog.append(diagnosticovo.getComentarioGarantia() + ", ");
        }

        if (diagnosticovo.getFallaFueraC() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFallaFueraC(), String.class);
            cadenaLog.append(diagnosticovo.getFallaFueraC() + ", ");
        }

        if (diagnosticovo.getFechaFueraCaja() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaFueraCaja(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaFueraCaja() + ", ");
        }

        if (diagnosticovo.getIdIncumplimiento() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdIncumplimiento(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdIncumplimiento() + ", ");
        }

        if (diagnosticovo.getFechaIncumplimiento() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaIncumplimiento(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaIncumplimiento() + ", ");
        }

        if (diagnosticovo.getIdCsa() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdCsa(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdCsa() + ", ");
        }

        if (diagnosticovo.getNomMensajero() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNomMensajero(), String.class);
            cadenaLog.append(diagnosticovo.getNomMensajero() + ", ");
        }

        if (diagnosticovo.getFechaEnvio() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaEnvio(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaEnvio() + ", ");
        }

        if (diagnosticovo.getNoGuia() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNoGuia(), String.class);
            cadenaLog.append(diagnosticovo.getNoGuia() + ", ");
        }
        return contador;
    }
    
    /**
     * @param diagnosticovo
     * @param ps
     * @param cadenaLog
     * @param contador
     * @throws SQLException
     */
    private int agregarPsActualizarParte2(DiagnosticoVO diagnosticovo, 
        PreparedStatement ps, StringBuffer cadenaLog, int contador) throws SQLException {
        if (diagnosticovo.getCostoCotizacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getCostoCotizacion(), Float.class);
            cadenaLog.append(diagnosticovo.getCostoCotizacion() + ", ");
        }

        if (diagnosticovo.getIdReincidencia() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdReincidencia(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdReincidencia() + ", ");
        }

        if (diagnosticovo.getDiasCompensacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getDiasCompensacion(), Integer.class);
            cadenaLog.append(diagnosticovo.getDiasCompensacion() + ", ");
        }

        if (diagnosticovo.getFechaRecepcionCSA() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaRecepcionCSA(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaRecepcionCSA() + ", ");
        }

        if (diagnosticovo.getReparacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getReparacion(), String.class);
            cadenaLog.append(diagnosticovo.getReparacion() + ", ");
        }

        if (diagnosticovo.getTipoReparacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getTipoReparacion(), Integer.class);
            cadenaLog.append(diagnosticovo.getTipoReparacion() + ", ");
        }

        if (diagnosticovo.getFechaReparacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaReparacion(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaReparacion() + ", ");
        }

        if (diagnosticovo.getFacturaReparacion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFacturaReparacion(), String.class);
            cadenaLog.append(diagnosticovo.getFacturaReparacion() + ", ");
        }

        if (diagnosticovo.getCosto() != null) {
            agregarPs(contador++, ps, diagnosticovo.getCosto(), Float.class);
            cadenaLog.append(diagnosticovo.getCosto() + ", ");
        }

        if (diagnosticovo.getRepExpress() != null) {
            agregarPs(contador++, ps, diagnosticovo.getRepExpress(), String.class);
            cadenaLog.append(diagnosticovo.getRepExpress() + ", ");
        }

        if (diagnosticovo.getNuevoEsnImei() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNuevoEsnImei(), String.class);
            cadenaLog.append(diagnosticovo.getNuevoEsnImei() + ", ");
        }

        if (diagnosticovo.getRevControl() != null) {
            agregarPs(contador++, ps, diagnosticovo.getRevControl(), String.class);
            cadenaLog.append(diagnosticovo.getRevControl() + ", ");
        }

        if (diagnosticovo.getFechaRecepcion() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaRecepcion(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaRecepcion() + ", ");
        }

        if (diagnosticovo.getFechaRevision() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaRevision(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaRevision() + ", ");
        }

        if (diagnosticovo.getNomAsesorEntrega() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNomAsesorEntrega(), String.class);
            cadenaLog.append(diagnosticovo.getNomAsesorEntrega() + ", ");
        }

        if (diagnosticovo.getUsuarioRepara() != null) {
            agregarPs(contador++, ps, diagnosticovo.getUsuarioRepara(), String.class);
            cadenaLog.append(diagnosticovo.getUsuarioRepara() + ", ");
        }

        if (diagnosticovo.getAccesoriosCsa() != null) {
            agregarPs(contador++, ps, diagnosticovo.getAccesoriosCsa(), String.class);
            cadenaLog.append(diagnosticovo.getAccesoriosCsa() + ", ");
        }
        
        if (diagnosticovo.getUsuarioEnvia() != null) {
            agregarPs(contador++, ps, diagnosticovo.getUsuarioEnvia(), String.class);
            cadenaLog.append(diagnosticovo.getUsuarioEnvia() + ", ");
        }
        
        return contador;
        

        //se agregan los campos del segundo envio        
    }
    
    private void agregarPsActualizarParte3(DiagnosticoVO diagnosticovo, 
            PreparedStatement ps, StringBuffer cadenaLog, int contador) throws SQLException {
        
        if (diagnosticovo.getCostoIva() != null) {
            agregarPs(contador++, ps, diagnosticovo.getCostoIva(), Float.class);
            cadenaLog.append(diagnosticovo.getCostoIva() + ", ");
        }
        
        if (diagnosticovo.getIdCsa2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdCsa2(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdCsa2() + ", ");
        }
        
        if (diagnosticovo.getNoGuia2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNoGuia2(), String.class);
            cadenaLog.append(diagnosticovo.getNoGuia2() + ", ");
        }
        
        if (diagnosticovo.getFechaEnvio2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaEnvio2(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaEnvio2() + ", ");
        }
        
        if (diagnosticovo.getNomMensajero2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getNomMensajero2(), String.class);
            cadenaLog.append(diagnosticovo.getNomMensajero2() + ", ");
        }
        
        if (diagnosticovo.getFechaRecepcion2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFechaRecepcion2(), Timestamp.class);
            cadenaLog.append(diagnosticovo.getFechaRecepcion2() + ", ");
        }
        
        if (diagnosticovo.getDiasCompensacion2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getDiasCompensacion2(), Integer.class);
            cadenaLog.append(diagnosticovo.getDiasCompensacion2() + ", ");
        }
        
        if (diagnosticovo.getAccesoriosCsa2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getAccesoriosCsa2(), String.class);
            cadenaLog.append(diagnosticovo.getAccesoriosCsa2() + ", ");
        }
        
        if (diagnosticovo.getIdReincidencia2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getIdReincidencia2(), Integer.class);
            cadenaLog.append(diagnosticovo.getIdReincidencia2() + ", ");
        }
        
        if (diagnosticovo.getUsuarioEnvia2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getUsuarioEnvia2(), String.class);
            cadenaLog.append(diagnosticovo.getUsuarioEnvia2() + ", ");
        }
        
        if (diagnosticovo.getCveUserEntrega() != null) {
            agregarPs(contador++, ps, diagnosticovo.getCveUserEntrega(), String.class);
            cadenaLog.append(diagnosticovo.getCveUserEntrega() + ", ");
        }
        if (diagnosticovo.getEnviadoADescuento() != null) {
            agregarPs(contador++, ps, diagnosticovo.getEnviadoADescuento(), Integer.class);
            cadenaLog.append(diagnosticovo.getEnviadoADescuento() + ", ");
        }
        if (diagnosticovo.getFolioEcac() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFolioEcac(), Long.class);
            cadenaLog.append("folioEcac: " + diagnosticovo.getFolioEcac() + ", ");
        }
        if (diagnosticovo.getFallas() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFallas(), String.class);
            cadenaLog.append(diagnosticovo.getFallas() + ", ");
        }
        if (diagnosticovo.getProducto8() != null) {
        	agregarPs(contador++, ps, diagnosticovo.getProducto8(), Integer.class);
        	cadenaLog.append(diagnosticovo.getProducto8() + ", ");
        }
/*FACTURACION SEED STOCK*/
        if (diagnosticovo.getNuevoSeriePin() != null) {
        	agregarPs(contador++, ps, diagnosticovo.getNuevoSeriePin(), String.class);
        	cadenaLog.append(diagnosticovo.getNuevoSeriePin() + ", ");
        }
        if (diagnosticovo.getFacturaReparacion2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFacturaReparacion2(), String.class);
            cadenaLog.append(diagnosticovo.getFacturaReparacion2() + ", ");
        }
        if (diagnosticovo.getFolioEcac2() != null) {
            agregarPs(contador++, ps, diagnosticovo.getFolioEcac2(), Long.class);
            cadenaLog.append("folioEcac2: " + diagnosticovo.getFolioEcac2() + ", ");
        }
/*-----------------------*/      
        
        if(diagnosticovo.getIsVirtual()!=null){
        	agregarPs(contador++, ps, diagnosticovo.getIsVirtual(), String.class);
            cadenaLog.append(diagnosticovo.getIsVirtual() + ", ");
        }
        
        agregarPs(contador, ps, diagnosticovo.getFolio(), String.class);
        logger.debug("valor agregado al ultimo en el qry folio es:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: diagnosticovo.getFolio()]");
        cadenaLog.append(diagnosticovo.getFolio());

    }
    
    /**
     * (sin Javadoc)
     *
     * @see com.telcel.gscrm.dlyscrm.sertec.infraestructura.integracion.DAO#consultarRegistro
     *      (java.sql.Connection, java.lang.String)
     */
    public Object consultarRegistro(Connection con, String llave)
        throws SQLException {
        logger.debug("Entra a consultarRegistro()");

        DiagnosticoVO diagnosticoVO = new DiagnosticoVO();

        PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuffer sqlConsultaDiag = new StringBuffer();
        
        try {

	        sqlConsultaDiag.append(" SELECT D.FOLIO,  D.IDFALLA, F.DESCRIPCION AS FALLA,  ");
	        sqlConsultaDiag.append(" D.DIAGNOSTICO,  D.USUARIODIAGNOSTICO, ");
	        sqlConsultaDiag.append(" U.NOMBRECOMPLETO AS USUARIODIAG,  " +
	                "TO_CHAR(D.FECHADIAGNOSTICO,'DD/MM/YYYY HH:MI:SS') AS FECHADIAGNOSTICO,  ");
	        sqlConsultaDiag.append(" D.IDGARANTIA, L3.VALOR AS DESCGARANTIA,   D.COMENGARANTIA, ");
	        sqlConsultaDiag.append(" D.FALLAFUERAC,(CASE D.FALLAFUERAC WHEN '1' THEN 'SI' END) ");
	        sqlConsultaDiag.append(" AS DESCFFC, TO_CHAR(D.FECHAFUERACAJA,'DD/MM/YYYY HH:MI:SS') " +
	                " AS FECHAFUERACAJA,  D.IDINCUMPLIMIENTO,");
	        sqlConsultaDiag.append(" (CASE D.IDINCUMPLIMIENTO WHEN 1 THEN 'SI' END) AS DESCINCUMP,");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHAINCUMPLIMIENT,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHAINCUMPLIMIENT, D.IDCSA, C.NOMBRE AS CSA, ");
	        sqlConsultaDiag.append(" D.NOMMENSAJERO, TO_CHAR(D.FECHAENVIO,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHAENVIO, D.NOGUIA, ");
	        sqlConsultaDiag.append(" D.COSTOCOTIZACION, D.IDREINCIDENCIA,  ");
	        sqlConsultaDiag.append(" L.VALOR AS REINCIDENCIA, D.DIASCOMPENSACION, ");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHARECEPCIONCSA,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHARECEPCIONCSA, D.REPARACION, D.TIPOREPARACION, ");
	        sqlConsultaDiag.append(" L2.VALOR AS DESCTIPOREPARACION, " +
	                " TO_CHAR(D.FECHAREPARACION,'DD/MM/YYYY HH:MI:SS') AS FECHAREPARACION,   ");
	        sqlConsultaDiag.append(" D.FACTURAREPARACION, D.COSTO, D.FACTURAREPARACION2, D.REPEXPRESS, ");
	        sqlConsultaDiag.append(" (CASE D.REPEXPRESS WHEN '1' THEN 'SI' END) AS EXPRESS, ");
	        sqlConsultaDiag.append(" D.NUEVOESNIMEI, D.SERIEPIN, D.REVCONTROL, ");
	        sqlConsultaDiag.append(" (CASE D.REVCONTROL WHEN '1' THEN 'SI' END) ");
	        sqlConsultaDiag.append(" AS CONTROL, TO_CHAR(D.FECHARECEPCION,'DD/MM/YYYY HH:MI:SS') " +
	                " AS FECHARECEPCION, TO_CHAR(D.FECHAREVISION,'DD/MM/YYYY HH:MI:SS')  " +
	                " AS FECHAREVISION, ");
	        sqlConsultaDiag.append(" D.NOMASESORENTREGA, D.USUARIOREPARA, D.ACCESORIOSCSA,  ");
	        sqlConsultaDiag.append(" D.USUARIOENVIA, U2.NOMBRECOMPLETO AS NOMUSUARIOENVIA,D.COSTOIVA,");
	        //se agregan los datos del segundo envio
	        sqlConsultaDiag.append(" D.IDCSA2, D.NOGUIA2,");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHAENVIO2,'DD/MM/YYYY HH:MI:SS') AS FECHAENVIO2, ");
	        sqlConsultaDiag.append(" D.NOMENSAJERO2, TO_CHAR(D.FECHARECEPCION2,'DD/MM/YYYY HH:MI:SS')" +
	                " AS FECHARECEPCION2, ");
	        sqlConsultaDiag.append(" D.DIASCOMPENSACION2, D.ACCESORIOSCSA2, ");
	        sqlConsultaDiag.append(" D.IDREINCIDENCIA2, D.USUARIOENVIA2, ");
	        sqlConsultaDiag.append(" D.USERENTREGA, L4.VALOR AS CAUSA, ");
	        //se agregaron los datos del segundo envio
	        // se agrega el campo para almacen
	        sqlConsultaDiag.append(" D.ENVIADOADESC, D.FOLIOECAC, D.FOLIOECAC2, D.FALLAS ");        
	        //se agrego el campo para almacen
	        sqlConsultaDiag.append(" FROM DIAGNOSTICO D");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L ");
	        sqlConsultaDiag.append("       ON D.IDREINCIDENCIA = L.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L2 ");
	        sqlConsultaDiag.append("       ON D.TIPOREPARACION = L2.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L3");
	        sqlConsultaDiag.append("       ON D.IDGARANTIA = L3.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L4 "); 
	        sqlConsultaDiag.append("       ON D.CAUSANOENTREGA = L4.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATFALLA F ");
	        sqlConsultaDiag.append("       ON D.IDFALLA = F.IDFALLA");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATCSA C");
	        sqlConsultaDiag.append("       ON D.IDCSA = C.IDCSA ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATUSUARIO U2");
	        sqlConsultaDiag.append("       ON D.USUARIOENVIA = U2.CVEUSUARIO");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATUSUARIO U ");
	        sqlConsultaDiag.append("       ON D.USUARIODIAGNOSTICO = U.CVEUSUARIO ");
	        sqlConsultaDiag.append(" WHERE D.FOLIO = ? ");

/*FACTURACION SEED STOCK        	
        	sqlConsultaDiag.append(" SELECT D.FOLIO,  D.IDFALLA, F.DESCRIPCION AS FALLA,  ");
	        sqlConsultaDiag.append(" D.DIAGNOSTICO,  D.USUARIODIAGNOSTICO, ");
	        sqlConsultaDiag.append(" U.NOMBRECOMPLETO AS USUARIODIAG,  " +
	                "TO_CHAR(D.FECHADIAGNOSTICO,'DD/MM/YYYY HH:MI:SS') AS FECHADIAGNOSTICO,  ");
	        sqlConsultaDiag.append(" D.IDGARANTIA, L3.VALOR AS DESCGARANTIA,   D.COMENGARANTIA, ");
	        sqlConsultaDiag.append(" D.FALLAFUERAC,(CASE D.FALLAFUERAC WHEN '1' THEN 'SI' END) ");
	        sqlConsultaDiag.append(" AS DESCFFC, TO_CHAR(D.FECHAFUERACAJA,'DD/MM/YYYY HH:MI:SS') " +
	                " AS FECHAFUERACAJA,  D.IDINCUMPLIMIENTO,");
	        sqlConsultaDiag.append(" (CASE D.IDINCUMPLIMIENTO WHEN 1 THEN 'SI' END) AS DESCINCUMP,");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHAINCUMPLIMIENT,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHAINCUMPLIMIENT, D.IDCSA, C.NOMBRE AS CSA, ");
	        sqlConsultaDiag.append(" D.NOMMENSAJERO, TO_CHAR(D.FECHAENVIO,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHAENVIO, D.NOGUIA, ");
	        sqlConsultaDiag.append(" D.COSTOCOTIZACION, D.IDREINCIDENCIA,  ");
	        sqlConsultaDiag.append(" L.VALOR AS REINCIDENCIA, D.DIASCOMPENSACION, ");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHARECEPCIONCSA,'DD/MM/YYYY HH:MI:SS') AS " +
	                " FECHARECEPCIONCSA, D.REPARACION, D.TIPOREPARACION, ");
	        sqlConsultaDiag.append(" L2.VALOR AS DESCTIPOREPARACION, " +
	                " TO_CHAR(D.FECHAREPARACION,'DD/MM/YYYY HH:MI:SS') AS FECHAREPARACION,   ");
	        sqlConsultaDiag.append(" D.FACTURAREPARACION, D.COSTO, D.REPEXPRESS, ");
	        sqlConsultaDiag.append(" (CASE D.REPEXPRESS WHEN '1' THEN 'SI' END) AS EXPRESS, ");
	        sqlConsultaDiag.append(" D.NUEVOESNIMEI, D.REVCONTROL, ");
	        sqlConsultaDiag.append(" (CASE D.REVCONTROL WHEN '1' THEN 'SI' END) ");
	        sqlConsultaDiag.append(" AS CONTROL, TO_CHAR(D.FECHARECEPCION,'DD/MM/YYYY HH:MI:SS') " +
	                " AS FECHARECEPCION, TO_CHAR(D.FECHAREVISION,'DD/MM/YYYY HH:MI:SS')  " +
	                " AS FECHAREVISION, ");
	        sqlConsultaDiag.append(" D.NOMASESORENTREGA, D.USUARIOREPARA, D.ACCESORIOSCSA,  ");
	        sqlConsultaDiag.append(" D.USUARIOENVIA, U2.NOMBRECOMPLETO AS NOMUSUARIOENVIA,D.COSTOIVA,");
	        //se agregan los datos del segundo envio
	        sqlConsultaDiag.append(" D.IDCSA2, D.NOGUIA2,");
	        sqlConsultaDiag.append(" TO_CHAR(D.FECHAENVIO2,'DD/MM/YYYY HH:MI:SS') AS FECHAENVIO2, ");
	        sqlConsultaDiag.append(" D.NOMENSAJERO2, TO_CHAR(D.FECHARECEPCION2,'DD/MM/YYYY HH:MI:SS')" +
	                " AS FECHARECEPCION2, ");
	        sqlConsultaDiag.append(" D.DIASCOMPENSACION2, D.ACCESORIOSCSA2, ");
	        sqlConsultaDiag.append(" D.IDREINCIDENCIA2, D.USUARIOENVIA2, ");
	        sqlConsultaDiag.append(" D.USERENTREGA, L4.VALOR AS CAUSA, ");
	        //se agregaron los datos del segundo envio
	        // se agrega el campo para almacen
	        sqlConsultaDiag.append(" D.ENVIADOADESC, D.FOLIOECAC, D.FALLAS ");        
	        //se agrego el campo para almacen
	        sqlConsultaDiag.append(" FROM DIAGNOSTICO D");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L ");
	        sqlConsultaDiag.append("       ON D.IDREINCIDENCIA = L.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L2 ");
	        sqlConsultaDiag.append("       ON D.TIPOREPARACION = L2.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L3");
	        sqlConsultaDiag.append("       ON D.IDGARANTIA = L3.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN LISTAVALORES L4 "); 
	        sqlConsultaDiag.append("       ON D.CAUSANOENTREGA = L4.IDLISTAVALOR ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATFALLA F ");
	        sqlConsultaDiag.append("       ON D.IDFALLA = F.IDFALLA");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATCSA C");
	        sqlConsultaDiag.append("       ON D.IDCSA = C.IDCSA ");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATUSUARIO U2");
	        sqlConsultaDiag.append("       ON D.USUARIOENVIA = U2.CVEUSUARIO");
	        sqlConsultaDiag.append("    LEFT OUTER JOIN CATUSUARIO U ");
	        sqlConsultaDiag.append("       ON D.USUARIODIAGNOSTICO = U.CVEUSUARIO ");
	        sqlConsultaDiag.append(" WHERE D.FOLIO = ? ");
---------------------*/	    	
	        ps = con.prepareStatement(sqlConsultaDiag.toString());
	        agregarPs(1, ps, llave, String.class);

            logger.debug("consultarRegistro() --Query de Diagnostico con Descriciones:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: sqlConsultaDiag.toString(),llave ]");
	        rs = ps.executeQuery();
	
	        while (rs.next()) {
	            getDiagnosticoVO(diagnosticoVO, rs);
	        }
	        if(diagnosticoVO.getFallas() != null && !"".equals(diagnosticoVO.getFallas()))
	        	diagnosticoVO.setDescFalla(consultarDescripcionFallas(diagnosticoVO.getFallas(), con));
        } 
        finally {
        	ps.close();
        	rs.close();
        }
        return diagnosticoVO;
    }
    
    /**
     * @param diagnosticoVO
     * @param rs
     *
     * @throws SQLException
     */
    private void getDiagnosticoVO(DiagnosticoVO diagnosticoVO, ResultSet rs)
        throws SQLException {
        try {
            diagnosticoVO.setFolio(rs.getString("FOLIO"));
            diagnosticoVO.setIdFalla(Integer.valueOf(rs.getInt("IDFALLA")));
            diagnosticoVO.setDescFalla(rs.getString("FALLA"));
            diagnosticoVO.setDiagnostico(rs.getString("DIAGNOSTICO"));
            diagnosticoVO.setUsuarioDiagnostico(rs.getString("USUARIODIAGNOSTICO"));
            diagnosticoVO.setNombreUsuarioDiagnostico(rs.getString("USUARIODIAG"));
            diagnosticoVO.setFechaDiagnostico(DateUtil
                .stringToDateLarge(rs.getString("FECHADIAGNOSTICO")));
            diagnosticoVO.setIdGarantia(Integer.valueOf(rs.getInt("IDGARANTIA")));
            diagnosticoVO.setDescGarantia(rs.getString("DESCGARANTIA"));
            diagnosticoVO.setComentarioGarantia(rs.getString("COMENGARANTIA"));
            diagnosticoVO.setFallaFueraC(rs.getString("FALLAFUERAC"));
            diagnosticoVO.setDescFfc(rs.getString("DESCFFC"));
            diagnosticoVO.setFechaFueraCaja(DateUtil
                    .stringToDateLarge(rs.getString("FECHAFUERACAJA")));
            diagnosticoVO.setIdIncumplimiento(Integer.valueOf(rs.getInt("IDINCUMPLIMIENTO")));
            diagnosticoVO.setDescIncum(rs.getString("DESCINCUMP"));
            diagnosticoVO.setFechaIncumplimiento(DateUtil
                    .stringToDateLarge(rs.getString("FECHAINCUMPLIMIENT")));
            diagnosticoVO.setIdCsa(Integer.valueOf(rs.getInt("IDCSA")));
            diagnosticoVO.setDescCsa(rs.getString("CSA"));
            diagnosticoVO.setNomMensajero(rs.getString("NOMMENSAJERO"));
            diagnosticoVO.setFechaEnvio(DateUtil
                    .stringToDateLarge(rs.getString("FECHAENVIO")));
            diagnosticoVO.setNoGuia(rs.getString("NOGUIA"));
            diagnosticoVO.setCostoCotizacion(new Float(rs.getFloat("COSTOCOTIZACION")));
            diagnosticoVO.setIdReincidencia(Integer.valueOf(rs.getInt("IDREINCIDENCIA")));
            diagnosticoVO.setDescReincidencia(rs.getString("REINCIDENCIA"));
            diagnosticoVO.setDiasCompensacion(Integer.valueOf(rs.getInt("DIASCOMPENSACION")));
            diagnosticoVO.setFechaRecepcionCSA(DateUtil
                    .stringToDateLarge(rs.getString("FECHARECEPCIONCSA")));
            diagnosticoVO.setReparacion(rs.getString("REPARACION"));
            diagnosticoVO.setTipoReparacion(Integer.valueOf(rs.getInt("TIPOREPARACION")));
            diagnosticoVO.setDescTipoReparacion(rs.getString("DESCTIPOREPARACION"));
            diagnosticoVO.setFechaReparacion(DateUtil
                    .stringToDateLarge(rs.getString("FECHAREPARACION")));
            diagnosticoVO.setFacturaReparacion(rs.getString("FACTURAREPARACION"));
            diagnosticoVO.setCosto(new Float(rs.getFloat("COSTO")));
/*FACTURACION SEED STOCK*/
            diagnosticoVO.setFacturaReparacion2(rs.getString("FACTURAREPARACION2"));
/*----------------------*/
            diagnosticoVO.setRepExpress(rs.getString("REPEXPRESS"));
            diagnosticoVO.setDescRepExpress(rs.getString("EXPRESS"));
            diagnosticoVO.setNuevoEsnImei(rs.getString("NUEVOESNIMEI"));
/*FACTURACION SEED STOCK*/
            diagnosticoVO.setNuevoSeriePin(rs.getString("SERIEPIN"));
/*----------------------*/
            diagnosticoVO.setRevControl(rs.getString("REVCONTROL"));
            diagnosticoVO.setDescControl(rs.getString("CONTROL"));
            diagnosticoVO.setFechaRecepcion(DateUtil
                    .stringToDateLarge(rs.getString("FECHARECEPCION")));
            diagnosticoVO.setFechaRevision(DateUtil
                    .stringToDateLarge(rs.getString("FECHAREVISION")));
            diagnosticoVO.setNomAsesorEntrega(rs.getString("NOMASESORENTREGA"));
            diagnosticoVO.setUsuarioRepara(rs.getString("USUARIOREPARA"));
            diagnosticoVO.setAccesoriosCsa(rs.getString("ACCESORIOSCSA"));
            diagnosticoVO.setUsuarioEnvia(rs.getString("USUARIOENVIA"));
            diagnosticoVO.setNomUsuarioEnvia(rs.getString("NOMUSUARIOENVIA"));
            diagnosticoVO.setCostoIva(new Float(rs.getFloat("COSTOIVA")));
            
            //SE AGREGAN LOS DATOS DEL SEGUNDO ENVIO
            diagnosticoVO.setIdCsa2(Integer.valueOf(rs.getInt("IDCSA2")));
            diagnosticoVO.setNoGuia2(rs.getString("NOGUIA2"));            
            diagnosticoVO.setFechaEnvio2(DateUtil
                    .stringToDateLarge(rs.getString("FECHAENVIO2")));            
            diagnosticoVO.setNomMensajero2(rs.getString("NOMENSAJERO2"));
            diagnosticoVO.setFechaRecepcion2(DateUtil
                    .stringToDateLarge(rs.getString("FECHARECEPCION2")));
            
            logger.debug("getDiagnosticoVO() - VALOR DE FECHA DE RECEPCION2: " + 
                    diagnosticoVO.getFechaRecepcion2());
            
            
            diagnosticoVO.setDiasCompensacion2(Integer.valueOf(rs.getInt("DIASCOMPENSACION2")));
            diagnosticoVO.setAccesoriosCsa2(rs.getString("ACCESORIOSCSA2"));
            diagnosticoVO.setIdReincidencia2(Integer.valueOf(rs.getInt("IDREINCIDENCIA2")));
            diagnosticoVO.setUsuarioEnvia2(rs.getString("USUARIOENVIA2"));
            diagnosticoVO.setCveUserEntrega(rs.getString("USERENTREGA"));
            diagnosticoVO.setDescCausaNoEntrega(rs.getString("CAUSA"));
            
            //SE AGREGARON LOS DATOS DEL SEGUNDO ENVIO
            diagnosticoVO.setEnviadoADescuento(Integer.valueOf(rs.getInt("ENVIADOADESC")));
            logger.debug("getDiagnosticoVO() - ENVIADOADESC:" +  
                    diagnosticoVO.getEnviadoADescuento());
            diagnosticoVO.setFolioEcac(new Long(rs.getLong("FOLIOECAC")));
/*FACTURACION SEED STOCK*/
            diagnosticoVO.setFolioEcac2(new Long(rs.getLong("FOLIOECAC2")));
/*----------------------*/
            diagnosticoVO.setFallas(rs.getString("FALLAS"));
        }
        catch (ECACException ex) {
            logger.error("getDiagnosticoVO() - Error al convertir la Fecha!", ex);
        }
    }

    private String consultarDescripcionFallas(String claves, Connection con)
            throws SQLException {

        PreparedStatement ps = null;
        ResultSet rs = null;
        StringBuffer sqlConsultaDiag = new StringBuffer();
        String descripciones = "";

        try {

            // 🔥 Convertir claves a lista segura
            List<String> listaClaves = obtenerListaClaves(claves);

            sqlConsultaDiag.append(" SELECT DESCRIPCION AS FALLA FROM CATFALLA ");
            sqlConsultaDiag.append(" WHERE IDFALLA IN (");

            for (int i = 0; i < listaClaves.size(); i++) {
                sqlConsultaDiag.append("?");
                if (i < listaClaves.size() - 1) {
                    sqlConsultaDiag.append(",");
                }
            }

            sqlConsultaDiag.append(")");

            ps = con.prepareStatement(sqlConsultaDiag.toString());

            //  SET DE PARAMETROS
            int contador = 1;
            for (String clave : listaClaves) {
                ps.setString(contador++, clave);
            }

            logger.debug("consultarDescripcionFallas() -- Query segura ejecutada");

            rs = ps.executeQuery();

            while (rs.next()) {
                descripciones += rs.getString("FALLA") + ", ";
            }

            if (!"".equals(descripciones)) {
                descripciones = descripciones.substring(0, descripciones.lastIndexOf(","));
            }

        } finally {
            if (ps != null) ps.close();
            if (rs != null) rs.close();
        }

        return descripciones;
    }

    private List<String> obtenerListaClaves(String claves) {
        List<String> lista = new ArrayList<>();

        if (claves != null && !claves.trim().isEmpty()) {
            String[] arr = claves.replace("'", "").split(",");

            for (String c : arr) {
                if (!c.trim().isEmpty()) {
                    lista.add(c.trim());
                }
            }
        }

        return lista;
    }
}
