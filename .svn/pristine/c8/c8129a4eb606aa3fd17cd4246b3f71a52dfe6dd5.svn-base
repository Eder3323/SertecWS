package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpClienteVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpSiniestrosVO;

public class TelcelUpPrepagoDAO extends CommandDAO {
	private static Logger logger = LogManager.getLogger(TelcelUpPrepagoDAO.class);

	/**
	 * @author Joaquín Meraz Alcántar VEAXXDP
	 * @version 1.0
	 * @throws SQLException 
	 *
	 * @since 27/12/2019
	 */
  
	public int foliosMesTU(Connection con, String imei, String fechaActivacion) throws SQLException {
		// TODO Apéndice de método generado automáticamente 
		int conteo= 0;
		StringBuffer query = new StringBuffer();
		//Tenemos FORMATO FECHAACTIVACION 02/01/2019, necesitamos FORMATO QUERY 2020/01/28 
	    String [] order = fechaActivacion.split("/");
	    fechaActivacion=order[2]+"/"+order[1]+"/"+order[0];
	    
        //Este método cuenta si existen folios Sertec en los ultimos 30menos1 días asociados al IMEI del equipoCandidato.
		query.append ("SELECT COUNT (folio) FROM FOLIOS WHERE esnimei = ? and fechaalta >{ts ?} and fechaalta <{ts ?} and idestatus!= 1099");
		PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
        	SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");  
	    	Date date = new Date();
	        String hoy=formatter.format(date);
	        
	        ps = con.prepareStatement(query.toString());    	        
	         ps.setString(1, imei);
			 ps.setString(2, fechaActivacion);
			 ps.setString(3, hoy);
			 logger.debug("foliosMesTU(): " +query.toString()+"values: "+imei+" "+fechaActivacion+" "+hoy);
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        if (rs.next()) {
	        	conteo = rs.getInt(1);
	        }
	        logger.debug("CONTEO DE FOLIOS EN EL MES: "+conteo);
	        
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }     
		return conteo;
	}
	
	//Este método busca un Folio Sertec asociado al IMEI del equipoCandidato con fecha de HOY
	public String foliosHoy(Connection con, String imei) throws SQLException{
		String folio= "";
		StringBuffer query = new StringBuffer();
	        
        query.append ("SELECT * FROM folios WHERE fechaalta =(SELECT MAX(fechaalta) FROM folios where fechaalta > {ts ?} and esnimei = ?) and esnimei = ?");
        PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
	        ps = con.prepareStatement(query.toString()); 
	        //'2020-01-13' formato requerido por el query
	        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
	    	Date date = new Date();
	        String hoy=formatter.format(date);
	        
			 ps.setString(1, hoy);
			 ps.setString(2, imei);
			 ps.setString(3, imei);
			 logger.debug("foliosHoy(): " +query.toString()+"values: "+hoy+" "+imei+" "+imei);
	        
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        
	        if (rs.next()) {
	        	folio=(rs.getString("FOLIO"));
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
	
	//Este método busca el Folio de Hoy y verifica su seguimiento como TUP y su estatus
	public String checkFolio(Connection con, String folioSertec) throws SQLException {
		// TODO Apéndice de método generado automáticamente 
		int check= 0;
		String diagnostico= "";
		String res ="";
		StringBuffer query = new StringBuffer();
	        
		query.append ("SELECT TELCELUP, DIAGNOSTICO FROM FOLIOS F JOIN CATESTATUS C on F.idestatus = C.idestatus  JOIN DIAGNOSTICO D on F.folio = D.folio where F.folio=?");
        PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
	        ps = con.prepareStatement(query.toString()); 
	        ps.setString(1, folioSertec);
	        logger.debug("checkFolio(): " +query.toString()+"values: "+folioSertec);
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        
	        if (rs.next()) {
	        	check=(rs.getInt("TELCELUP"));
	        	diagnostico=(rs.getString("DIAGNOSTICO"));	        	 
	        	 logger.debug("Folio: "+folioSertec+" con diagnostico: "+diagnostico+" y VoBo de ServicioTecnico: "+check); 
	        	 res= check+diagnostico;
	        }    
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }      
		return res;
	}
	
	//Query que obtiene el maximo id de registro en todas las tablas, (a falta de un autogenerador)
	public int obtenMaxIdCliente(Connection con) throws SQLException {
    	logger.debug("Entrando a obtenMaxIdCliente (DAO)");

        int maxIdCliente = 0;
        StringBuffer query = new StringBuffer();	        
        //Este Query obtiene y verifica la sanidad de los datos y el indice maestro IDCLIENTE cuyo máximo debe ser igual para todas las tablas.
	    //query.append ("SELECT MAX(IDCLIENTE) FROM TUPREPAGO");
	    //ZZZQuery Productivo
	    query.append ("SELECT MAX(IDCLIENTE) FROM TUPREPAGOZ");
        PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
	        ps = con.prepareStatement(query.toString());    	        
	        logger.debug("obtenMaxIdCliente(): " +query.toString());
	        
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        
	        if (rs.next()) {
	        	maxIdCliente = rs.getInt(1);
	        }
	        logger.debug("ID ACTUAL: "+maxIdCliente);
	        
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }            
        
        return maxIdCliente;
	}
	
	//Este método devuelve los datos más vigentes en tabla de un cliente TUP (cliente y equipo)
	public TelcelUpPrepagoVO tuConsultaLinea(Connection con, String linea) throws SQLException {
    	logger.debug("Entrando a tuConsultaLinea (DAO) con linea: "+linea);

        TelcelUpPrepagoVO equipo = null;
        TelcelUpClienteVO cliente = null;
        TelcelUpSiniestrosVO siniestro1 = null;
        TelcelUpSiniestrosVO siniestro2 = null;
        StringBuffer query = new StringBuffer();
         	        
	    //Este Query garantiza un retorno único siempre, y que además es el último poseedor de la linea 
        //query.append ("SELECT C.NOMBRE, C.APELLIDOPATERNO, C.APELLIDOMATERNO, C.CALLE, C.NUMEXTERIOR, C.NUMINTERIOR, C.CP, C.COLONIA, C.CIUDAD, C.ESTADO, C.EMAIL, C.RFC, C.TELCONTACTO1, C.TELCONTACTO2,"+
        //			" E.IDCLIENTE, E.TELEFONO, E.ESNIMEI, E.ICCID, E.MATERIAL7000, E.MARCA, E.MODELO, E.COLOR, E.FECHAACTIMEI, E.FECHAALTASEGURO, E.FECHABAJASEGURO, E.CONCEPTOPAGO, E.IMPORTEPRIMA, E.PRIMADEVUELTA, E.PRECIO, E.USUARIOUNIVERSALALTA, E.CAC, E.REGION, E.ACTIVO, E.TIPO_OPERACION, E.MOTIVOBAJA, E.NUMEROSINIESTROS, E.FOLIO"+
        //			" FROM TUDATOSCLIENTE C JOIN TUPREPAGO E ON C.IDCLIENTE=E.IDCLIENTE where E.IDCLIENTE= (SELECT MAX (C.IDCLIENTE) FROM TUDATOSCLIENTE C JOIN TUPREPAGO E ON C.IDCLIENTE=E.IDCLIENTE where E.TELEFONO=?)");
        //ZZZQuery productivo
        query.append ("SELECT C.NOMBRE, C.APELLIDOPATERNO, C.APELLIDOMATERNO, C.CALLE, C.NUMEXTERIOR, C.NUMINTERIOR, C.CP, C.COLONIA, C.CIUDAD, C.ESTADO, C.EMAIL, C.RFC, C.TELCONTACTO1, C.TELCONTACTO2,"+
				 	" E.IDCLIENTE, E.TELEFONO, E.ESNIMEI, E.ICCID, E.MATERIAL7000, E.MARCA, E.MODELO, E.COLOR, E.FECHAACTIMEI, E.FECHAALTASEGURO, E.FECHABAJASEGURO, E.IMPORTEPRIMA, E.PRIMADEVUELTA, E.PRECIO, E.USUARIOUNIVERSALALTA, E.CAC, E.REGION, E.ACTIVO, E.TIPO_OPERACION, E.MOTIVOBAJA, E.NUMEROSINIESTROS, E.FOLIO"+
				 	" FROM TUDATOSCLIENTEZ C JOIN TUPREPAGOZ E ON C.IDCLIENTE=E.IDCLIENTE where E.IDCLIENTE= (SELECT MAX (C.IDCLIENTE) FROM TUDATOSCLIENTEZ C JOIN TUPREPAGOZ E ON C.IDCLIENTE=E.IDCLIENTE where E.TELEFONO=?)");

        
        PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
	        ps = con.prepareStatement(query.toString());    	        
	        ps.setString(1, linea);
	        logger.debug("tuConsultaLinea(): " +query.toString() + " -- Valores: " + linea );
	        
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        while (rs.next()) {
	        	equipo = new TelcelUpPrepagoVO();  
	        	cliente = new TelcelUpClienteVO();
	        	siniestro1 = new TelcelUpSiniestrosVO();
	        	siniestro2 = new TelcelUpSiniestrosVO();
	        	
	        	equipo.setActivo(rs.getInt("ACTIVO"));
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
 	        	//equipo.setConceptoPago(rs.getString("CONCEPTOPAGO"));	//ZZZ SE VA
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
 	        	query.setLength(0);
 	        	//query.append("SELECT fechapago,foliosertec FROM TUPAGOS where idcliente = "+
 	        	//"(SELECT E.IDCLIENTE FROM TUDATOSCLIENTE C JOIN TUPREPAGO E ON C.IDCLIENTE=E.IDCLIENTE where E.IDCLIENTE= "+
 	        	//"(SELECT MAX (C.IDCLIENTE) FROM TUDATOSCLIENTE C JOIN TUPREPAGO E ON C.IDCLIENTE=E.IDCLIENTE where E.TELEFONO=?)) order by fechapago");
 	        	//ZZZ query productivo
 	        	query.append("SELECT fechapago,foliosertec FROM TUPAGOSZ where idcliente = "+
 	    	    "(SELECT E.IDCLIENTE FROM TUDATOSCLIENTEZ C JOIN TUPREPAGOZ E ON C.IDCLIENTE=E.IDCLIENTE where E.IDCLIENTE= "+
 	    	    "(SELECT MAX (C.IDCLIENTE) FROM TUDATOSCLIENTEZ C JOIN TUPREPAGOZ E ON C.IDCLIENTE=E.IDCLIENTE where E.TELEFONO=?)) order by fechapago");
 	    	        	
 	        	ps = con.prepareStatement(query.toString());
 	        	ps.setString(1, linea);
 	        	rs = ps.executeQuery();
 	        	
 	        	while (rs.next()) {
 	        		String [] sin= new String[2];
 	        		sin[0]=rs.getString("fechapago");
 	        		sin[1]=rs.getString("foliosertec");	
 	        		logger.debug("PAGODATE: "+sin[0]);
 	        		logger.debug("FOLIO: "+sin[1]);
 	   			lista.add(sin);
 	        	}
	 	   		if (lista.isEmpty()) {
	 	   		logger.debug("NO tiene siniestros registrados!");
	 	   		}
	 	   		else{logger.debug("SÍ tiene siniestros registrados!");
	 	   		if(lista.size()==1){
	 	   			logger.debug("1 Siniestro. "+lista.get(0)[0]+" "+lista.get(0)[1]);
	 	   			siniestro1.setFechaSiniestro(lista.get(0)[0]);
	 	   			siniestro1.setFolioSertec(lista.get(0)[1]);
	 	   			}
	 	   		else{
	 	   			logger.debug("2 Siniestros. "+lista.get(0)[0]+" "+lista.get(0)[1]+" y "+lista.get(1)[0]+" "+lista.get(1)[1]);
		 	   		siniestro1.setFechaSiniestro(lista.get(0)[0]);
	 	   			siniestro1.setFolioSertec(lista.get(0)[1]);
		 	   		siniestro2.setFechaSiniestro(lista.get(1)[0]);
	 	   			siniestro2.setFolioSertec(lista.get(1)[1]);
	 	   		}
	 	   		
	 	   		}
	 	   		//##################################################################
 	        	equipo.setSiniestro1(siniestro1);
 	        	equipo.setSiniestro2(siniestro2);
 	        	
 	        	logger.debug("Saliendo de tuConsultaLinea (DAO)");
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }            
        return equipo;
	}
	
	//Este método inserta el registro de un cliente TUP (cliente y equipo)
	public String tuInsertaLinea (Connection con, TelcelUpPrepagoVO equipo) throws SQLException {
		logger.debug("Entrando a tuInsertaLinea (DAO) con TUprepago completo: ");
		String resp=null;
		StringBuffer query1 = new StringBuffer();
		StringBuffer query2 = new StringBuffer();
		
		//Esta Función obtiene el indice maestro IDCLIENTE máximo
	    int idcliente = obtenMaxIdCliente(con)+1;
	    logger.debug("ID cliente a Asignar: "+idcliente);
	    //Se setea el IDCLIENTE que tendrá el registro (tanto para TUDATOSCLIENTE como para TUPREPAGO debe ser el mismo) 
	    equipo.setIdCliente(idcliente);
         							 
        PreparedStatement psc = null;    
        PreparedStatement psl = null;   
        ResultSet rs = null;
        
        try {
        	//query1.append ("INSERT INTO TUPREPAGO E (E.TELEFONO, E.ESNIMEI, E.MATERIAL7000, E.ICCID, E.MARCA, E.MODELO, E.COLOR, E.CONCEPTOPAGO, E.IMPORTEPRIMA,  E.PRECIO, E.USUARIOUNIVERSALALTA, E.CAC, E.REGION, E.IDCLIENTE, E.ACTIVO, E.TIPO_OPERACION, E.FOLIO, E.FECHAACTIMEI, E.FECHAALTASEGURO) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate,sysdate)");
    		//ZZZ query productivo
        	query1.append ("INSERT INTO TUPREPAGOZ E (E.TELEFONO, E.ESNIMEI, E.MATERIAL7000, E.ICCID, E.MARCA, E.MODELO, E.COLOR, E.IMPORTEPRIMA,  E.PRECIO, E.USUARIOUNIVERSALALTA, E.CAC, E.REGION, E.IDCLIENTE, E.ACTIVO, E.TIPO_OPERACION, E.FOLIO, E.FECHAACTIMEI, E.FECHAALTASEGURO) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate,sysdate)");
    		
        	psl = con.prepareStatement(query1.toString()); 	        
	        psl.setString(1, equipo.getLineaCliente());
	        psl.setString(2, equipo.getEsnImei());
	        psl.setString(3, equipo.getMaterial7000());
	        psl.setString(4, equipo.getIccid());
	        psl.setString(5, equipo.getMarca());
	        psl.setString(6, equipo.getModelo());
	        psl.setString(7, equipo.getColor());	    
	        psl.setString(8, equipo.getImportePrima());
	        psl.setString(9, equipo.getPrecioEquipo());
	        psl.setString(10, equipo.getUsuarioAlta());
	        psl.setString(11, equipo.getCac());
	        psl.setString(12, equipo.getRegion());
	        psl.setInt(13, equipo.getIdCliente());
	        psl.setInt(14, 1);
	        psl.setString (15, equipo.getTipoOperacion());
	        if(equipo.getFolioSertec() != null && !"".equals(equipo.getFolioSertec())){
	        	psl.setString (16, equipo.getFolioSertec());
	        }else{
	        	psl.setString (16, "N");
	        }
	        
	        //Corregir para que tome el string de Activacion
	        java.sql.Date date = new java.sql.Date(Calendar.getInstance().getTime().getTime());
	        System.out.println("FECHA FORMATEADA: "+date);
	        
	        String text = "31-01-1991 15:00:00.001";
	        Timestamp ts = Timestamp.valueOf(text);
	        System.out.println("FECHA TIMESTAMP"+ts);
	        //psl.setTimestamp(18, ts);
	        
	        java.sql.Date now = new java.sql.Date(new Date().getTime());
	        System.out.println("FECHA DATE"+now);
	        //psl.setDate(18, now);
	        
	        //Ejecutamos inserción linea
    	        if (psl.executeUpdate() == 1){
    	        	logger.debug("Se insertó equipo/linea con ID: "+equipo.getIdCliente());
    	        	//Si la inserción de linea/equipo fue exitosa, procedemos a la inserción de cliente
    	        	try { 
    	        		//query2.append ("INSERT INTO TUDATOSCLIENTE C (C.NOMBRE, C.APELLIDOPATERNO, C.APELLIDOMATERNO, C.CALLE, C.NUMEXTERIOR, C.NUMINTERIOR, C.CP, C.COLONIA, C.CIUDAD, C.ESTADO,  C.EMAIL, C.RFC, C.IDCLIENTE, C.TELCONTACTO1, C.TELCONTACTO2) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
    	        		//ZZZ query productivo
    	        		query2.append ("INSERT INTO TUDATOSCLIENTEZ C (C.NOMBRE, C.APELLIDOPATERNO, C.APELLIDOMATERNO, C.CALLE, C.NUMEXTERIOR, C.NUMINTERIOR, C.CP, C.COLONIA, C.CIUDAD, C.ESTADO,  C.EMAIL, C.RFC, C.IDCLIENTE, C.TELCONTACTO1, C.TELCONTACTO2) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
    	        		
    	        		psc = con.prepareStatement(query2.toString()); 
    	    	        psc.setString(1, equipo.getCliente().getNombre());
    	    	        psc.setString(2, equipo.getCliente().getApat());
    	    	        psc.setString(3, equipo.getCliente().getAmat());
    	    	        psc.setString(4, equipo.getCliente().getCalle());
    	    	        psc.setString(5, equipo.getCliente().getNumExt());
    	    	        psc.setString(6, equipo.getCliente().getNumInt());
    	    	        psc.setString(7, equipo.getCliente().getCp());
    	    	        psc.setString(8, equipo.getCliente().getColonia()); 	  
    	    	        psc.setString(9, equipo.getCliente().getCiudad());
    	    	        psc.setString(10, equipo.getCliente().getEdo());
    	    	        psc.setString(11, equipo.getCliente().getEmail());
    	    	        psc.setString(12, equipo.getCliente().getRFC());
    	    	        psc.setInt(13, equipo.getIdCliente());
    	    	        psc.setString(14, equipo.getCliente().getTelcon1());
    	    	  
    	    	        psc.setString(15, equipo.getCliente().getTelcon2());
    	    	        
    	    	        
    	        	        if (psc.executeUpdate() == 1){
    	        	        	//Si la inserción de cliente fue exitosa, podemos devolver el idcliente
    	        	        	resp="CORRECTO:  se inserto con ID: "+Integer.toString(obtenMaxIdCliente(con));
    	        	        	logger.debug(resp); 
    	        	        	
    	        	        }else{resp="ERROR: INSERCION 2 FALLIDA";}
    	        	        
    	                }
    	        	 finally {
    	             	psc.close();
    	             }
    	        	//Si la inserción de linea/equipo fue exitosa, procedemos a la inserción de cliente
    	        }else{resp="ERROR: INSERCION 1 y 2 FALLIDA";}
        }
        finally {
         	psl.close();
         }
        return resp;
	}
	
	//Query que obtiene el maximo id de registro en todas las tablas, (a falta de un autogenerador)
	public int tuBajaLinea(Connection con, TelcelUpPrepagoVO equipo) throws SQLException {
    	logger.debug("Entrando a tuBajaLinea (DAO)");
        int ejecucion = 0;
        StringBuffer query = new StringBuffer();	        
        //Este Query obtiene y verifica la sanidad de los datos y el indice maestro IDCLIENTE cuyo máximo debe ser igual para todas las tablas.
	    //query.append ("UPDATE TUPREPAGO SET ACTIVO=0, MOTIVOBAJA=?, PRIMADEVUELTA=?, FECHABAJASEGURO=sysdate WHERE IDCLIENTE=?");
	    //ZZZQuery Productivo
	    query.append ("UPDATE TUPREPAGOZ SET ACTIVO=0, MOTIVOBAJA=?, PRIMADEVUELTA=?, FECHABAJASEGURO=sysdate WHERE IDCLIENTE=?");

        PreparedStatement ps = null;        
        
        try {
	        ps = con.prepareStatement(query.toString());    	        
	        logger.debug("tuBajaLinea(): " +query.toString());
	        ps.setString(1, equipo.getMotivoBaja());
	        ps.setString(2, equipo.getPrimaDevuelta());
	        ps.setInt(3, equipo.getIdCliente());

	        ejecucion=ps.executeUpdate();
	        logger.debug("SE EJECUTÓ QUERY");  
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        }            
        return ejecucion;
	}

	//Este método inserta el registro de un cambio de equipo y actualiza TUP (cliente y equipo)
	public String tuCambioIMEI (Connection con, TelcelUpPrepagoVO actual, String imeiN, TelcelUpPrepagoVO nuevo) throws SQLException {
		logger.debug("Entrando a tuCambioIMEI (DAO) con TUprepago completo: ");
		String resp=null;
		StringBuffer query1 = new StringBuffer();
		StringBuffer query2 = new StringBuffer();
		         							 
        PreparedStatement psc = null;    
        PreparedStatement psl = null;   
        ResultSet rs = null;
        //Inserción de registro en tabla TUCAMBIOSIMEI 
        //Datos Cliente
     	//equipoOld.setIdCliente(Integer.valueOf(idcliente));
     	//equipoNew.setIdCliente(Integer.valueOf(idcliente));
     	//equipoOld.setLineaCliente(telefono);
     	//equipoNew.setLineaCliente(telefono);
     	
     	//equipoOld.setEsnImei(imeiAnt);
     	//equipoOld.setMarca(marcaAnt);
     	//equipoOld.setModelo(modeloAnt);
     	//equipoNew.setEsnImei(imeiNuevo);
     	//equipoNew.setMarca(marcaNuevo);
     	//equipoNew.setModelo(modeloNuevo);
     	//equipoNew.setFechaActivacionString(fechaAct);
     	//equipoNew.setMaterial7000(mat7000);
     	//equipoNew.setFolioSertec(folio);	//Folio del cambio
     	//equipoNew.setTipoOperacion(tipo);
     	//equipoNew.setMotivoBaja(motivo);
     	//equipoOld.setFechaActivacionString(fechaIngreso);	//Uso el campo por atomicidad
     	//fechaSalida supustamente es un sysdate
        try {
        	//INSERT INTO TUCAMBIOSIMEI (IDCLIENTE,TELEFONO,IMEIANTERIOR,MARCAANTERIOR,MODELOANTERIOR,IMEIACTUAL,MARCAACTUAL,MODELOACTUAL,FECHACAMBIO,FECHAINGRESO,FOLIO,CAMBIOPOR,MOTIVO)
        	//VALUES (19,'5555555502','356457100832742','APPLE','IPXR-64GB', '352546098999999',  'APPLE','IPXR-128GB',{ts '2019-08-12 00:00:00.0'}, {ts '2019-08-10 00:00:00.0'}, 'Z906081300999','GARANTIA','N/A')
        	        	//query1.append ("INSERT INTO TUCAMBIOSIMEI (IDCLIENTE,TELEFONO,IMEIANTERIOR,MARCAANTERIOR,MODELOANTERIOR,IMEIACTUAL,MARCAACTUAL,MODELOACTUAL,FECHACAMBIO,FECHAINGRESO,FOLIO,CAMBIOPOR,MOTIVO) VALUES (?,?,?,?,?,?,?,?,sysdate,sysdate,?,?,?)");
        	    		///ZZZ Query productivo
        	        	query1.append ("INSERT INTO TUCAMBIOSIMEIZ (IDCLIENTE,TELEFONO,IMEIANTERIOR,MARCAANTERIOR,MODELOANTERIOR,IMEIACTUAL,MARCAACTUAL,MODELOACTUAL,FECHACAMBIO,FECHAINGRESO,FOLIO,CAMBIOPOR,MOTIVO) VALUES (?,?,?,?,?,?,?,?,sysdate,{ts ?},?,?,?)");
        	    		
        	        	psl = con.prepareStatement(query1.toString()); 	
        	    		logger.debug("idCliente: "+actual.getIdCliente());
        	    		logger.debug("lineaCliente: "+actual.getLineaCliente());
        	    		logger.debug("imeiViejo: "+actual.getEsnImei());
        	    		logger.debug("marcaViejo: "+actual.getMarca());
        	    		logger.debug("modeloViejo: "+actual.getModelo());
        	    		logger.debug("imeiNuevo: "+nuevo.getEsnImei());
        	    		logger.debug("marcaNuevo: "+nuevo.getMarca());
        	    		logger.debug("modeloNuevo: "+nuevo.getModelo());
        	    		logger.debug("Folio: "+nuevo.getFolioSertec());
        	    		logger.debug("Tipo: "+nuevo.getTipoOperacion());
        	    		logger.debug("motivoBaja: "+nuevo.getMotivoBaja());

        		           psl.setInt(1, actual.getIdCliente());
        		        psl.setString(2, actual.getLineaCliente());
        		        psl.setString(3, actual.getEsnImei());
        		        psl.setString(4, actual.getMarca());
        		        psl.setString(5, actual.getModelo());
        		        psl.setString(6, nuevo.getEsnImei());
        		        psl.setString(7, nuevo.getMarca());
        		        psl.setString(8, nuevo.getModelo());
        		        //FECHAS 2
        		        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
        		    	Date date = new Date();
        		        String hoy=formatter.format(date)+" 00:00:00.0";
        		        System.out.println(hoy);
        		        
        		        psl.setString (9, hoy);
        		        if(nuevo.getFolioSertec() != null || !"".equals(nuevo.getFolioSertec())){
        		        	psl.setString (10, nuevo.getFolioSertec());
        		        }else{
        		        	psl.setString (10, "");
        		        }
        		        
        		        psl.setString (11, nuevo.getTipoOperacion());
        		        psl.setString (12, nuevo.getMotivoBaja());
        		        System.out.println("QUERY: "+query1.toString());
        		        boolean respuestaEJe = psl.execute();
        		        System.out.println("Respuesta Insert 1: "+respuestaEJe);
        		        
        		        //Ejecutamos inserción linea            		        
        	    	        if (!respuestaEJe){
        	    	        	logger.debug("Se insertó actualización de equipo del cliente: "+actual.getIdCliente());
        	    	        	//Si la inserción del cambio de equipo fue exitosa, procedemos a la actualización de datos vigentes
        	    	        	try { 
        	    	        		// UPDATE TUPREPAGO SET ESNIMEI='352546098999999',MARCA='SAFIA',MODELO='KYOGRE',COLOR='PLATA', MATERIAL7000='70013512',FECHAACTIMEI={ts '0017-08-20 17:55:41'} WHERE IDCLIENTE = 19
        	    	        		//query2.append ("UPDATE TUPREPAGO SET ESNIMEI=?,MARCA=?,MODELO=?,COLOR=?, MATERIAL7000=?,FECHAACTIMEI=sysdate WHERE IDCLIENTE = ?");
        	    	        		//ZZZ query productivo
        	    	        		query2.append ("UPDATE TUPREPAGOZ SET ESNIMEI=?,MARCA=?,MODELO=?,COLOR=?, MATERIAL7000=?,FECHAACTIMEI=sysdate WHERE IDCLIENTE = ?");
        	    	        		
        	    	        		logger.debug("nuevoIMEI: "+nuevo.getEsnImei());
        	    	        		logger.debug("nuevoMarca: "+nuevo.getMarca());
        	    	        		logger.debug("nuevoModelo: "+nuevo.getModelo());
        	    	        		logger.debug("nuevoColor: "+nuevo.getColor());
        	    	        		logger.debug("nuevoMaterial: "+nuevo.getMaterial7000());
        	    	        		logger.debug("Cliente: "+nuevo.getIdCliente());
        	    	        		
        	    	        		psc = con.prepareStatement(query2.toString()); 
        	    	    	        psc.setString(1, nuevo.getEsnImei());
        	    	    	        psc.setString(2, nuevo.getMarca());
        	    	    	        psc.setString(3, nuevo.getModelo());
        	    	    	        psc.setString(4, nuevo.getColor());
        	    	    	        psc.setString(5, nuevo.getMaterial7000());
        	    	    	           psc.setInt(6, nuevo.getIdCliente());
        	    	    	           
        	    	        	        if (psc.executeUpdate() == 1){
        	    	        	        	//Si la insercion del cambio
        	    	        	        	resp="CORRECTO: se actualizaron datos del cliente con ID: "+nuevo.getIdCliente();
        	    	        	        	logger.debug(resp); 
        	    	        	        	
        	    	        	        }else{resp="ERROR: ACTUALIZACION FALLIDA";}
        	    	        	        
        	    	                }
        	    	        	 finally {
        	    	             	psc.close();
        	    	             }
        	    	        	//Si la inserción de linea/equipo fue exitosa, procedemos a la actualización de datos equioi en tabla TUPREPAGO
        	    	        }else{resp="ERROR: INSERCION Y ACTUALIZACION FALLIDA";}
        	        }
        	        finally {
        	         	psl.close();
        	         }
        	        return resp;
	}
	
	public String tuCambioLinea (Connection con, Integer idCliente, String telefono) throws SQLException {
		logger.debug("Entrando a tuCambioIMEI (DAO) con TUprepago completo: ");
		String resp=null;
		StringBuffer query1 = new StringBuffer();
		StringBuffer query2 = new StringBuffer();
		         							 
        PreparedStatement psc = null;    
        PreparedStatement psl = null;   
        ResultSet rs = null;
        
        try {
        	
        	        	query1.append ("INSERT INTO TUCAMBIOSLINEA (IDCLIENTE,TELEFONO,FECHACAMBIO) VALUES (?,?,sysdate)");
        	    		
        	        	psl = con.prepareStatement(query1.toString()); 	
        	    		

        		        psl.setInt(1, idCliente);
        		        psl.setString(2, telefono);
        		                		        
        		        System.out.println("QUERY: "+query1.toString());
        		        boolean respuestaEJe = psl.execute();
        		        System.out.println("Respuesta Insert 1: "+respuestaEJe);
        		        
        		        //Ejecutamos inserción linea            		        
        	    	        if (!respuestaEJe){
        	    	        	logger.debug("Se insertó actualización de telefono del cliente: "+idCliente);
        	    	        	//Si la inserción del cambio de telefono fue exitosa, procedemos a la actualización de datos vigentes
        	    	        	try { 
        	    	        		
        	    	        		query2.append ("UPDATE TUPREPAGOZ SET TELEFONO=? WHERE IDCLIENTE = ?");
        	    	        		
        	    	        		        	    	        		
        	    	        		psc = con.prepareStatement(query2.toString()); 
        	    	    	        psc.setString(1, telefono);
        	    	    	        psc.setInt(2, idCliente);
        	    	    	           
        	    	        	        if (psc.executeUpdate() == 1){
        	    	        	        	//Si la insercion del cambio
        	    	        	        	resp="CORRECTO: se actualizo el telefono del cliente con ID: "+idCliente;
        	    	        	        	logger.debug(resp); 
        	    	        	        	
        	    	        	        }else{resp="ERROR: ACTUALIZACION FALLIDA";}
        	    	        	        
        	    	                }
        	    	        	 finally {
        	    	             	psc.close();
        	    	             }
        	    	        	//Si la inserción de linea/equipo fue exitosa, procedemos a la actualización de datos equioi en tabla TUPREPAGO
        	    	        }else{resp="ERROR: INSERCION Y ACTUALIZACION FALLIDA";}
        	        }
        	        finally {
        	         	psl.close();
        	         }
        	        return resp;
	}
	
	public TelcelUpPrepagoVO tuConsultaCliente(Connection con, String idCliente) throws SQLException {
    	logger.debug("Entrando a tuConsultaCliente (DAO) con IdCliente: "+idCliente);

        TelcelUpPrepagoVO equipo = null;
        StringBuffer query = new StringBuffer();
         	        	 
        query.append ("SELECT TELEFONO, REGION FROM TUPREPAGOZ where IDCLIENTE=?");
        
        PreparedStatement ps = null;        
        ResultSet rs = null;
        
        try {
	        ps = con.prepareStatement(query.toString());    	        
	        ps.setString(1, idCliente);
	        logger.debug("tuConsultaCliente(): " +query.toString() + " -- Valores: " + idCliente );
	        
	        rs = ps.executeQuery();
	        logger.debug("SE EJECUTÓ QUERY");
	        while (rs.next()) {
	        	equipo = new TelcelUpPrepagoVO();  	        		        	
 	        	equipo.setLineaCliente(rs.getString("TELEFONO"));
 	        	equipo.setRegion(rs.getString("REGION")); 	        	
 	        	
 	        	logger.debug("Saliendo de tuConsultaLinea (DAO)");
	        }     
        } finally {
        	if(ps!=null){
        		ps.close();
        	}        	
        	if(rs!=null){
        		rs.close();
        	}
        }            
        return equipo;
	}
	
}

	
        		
	       

