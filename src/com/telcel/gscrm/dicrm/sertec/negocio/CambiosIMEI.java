package com.telcel.gscrm.dicrm.sertec.negocio;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.Set;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import com.telcel.gscrm.dicrm.sertec.util.SecurityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.lang.StringUtils;
import org.owasp.encoder.Encode;

import com.sertec.gscrm.dicrm.sertec.dao.ConsultasSertecDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.CatalogoCAVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatosSapVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.PerfiladorVO;
import com.telcel.gscrm.dicrm.sertec.negocio.DatosSapService;
import com.telcel.gscrm.dicrm.sertec.util.Settings;



public class CambiosIMEI {
	private Logger log = LogManager.getLogger(this.getClass());  
	private DatosSapService datosSapService = new DatosSapService();
	private ActualizaDiagnosticoService actualizaDiagnosticoService = new ActualizaDiagnosticoService();
	private ConsultaDetalleService consultaDetalleService = new ConsultaDetalleService();	
	
	
	public void actualizaIMEI(String material7000,String folio, String imieAnt, String imeiNew, String linea, String store, String marca, String modelo, String isVirtual){		
		PerfiladorVO perfil = new PerfiladorVO();
		OficinaDeVenta ofna = new OficinaDeVenta();
		ofna.setClave(store);
		ofna.setRegion("0"+store.substring(1,2));
		String customerID = null;
		String accion = "N";		
		
		if("1".equals(isVirtual)){		
			accion = "Y";
		}	
		
		customerID = customerIDClient(folio, imieAnt);
		if(customerID!=null){
			log.debug("Cambio de imei en BES");
			//cambioImeiBES(folio,imeiNew, "3", linea, imieAnt, perfil.getRegion().trim(), "VIBSTAD");
			swrBES(folio,imeiNew,"4",linea,imieAnt,material7000,customerID,accion);	
		}else{
			log.debug("Cambio de imei en mobile");
			//actualizaDatosMobile(material7000,folio, imeiNew,"CASUR",ofna,linea, marca, modelo, perfil.getRegion().trim());
		}								
		
	}
	
	public PerfiladorVO servicioRest(String linea) throws SQLException{
		String inputXML = linea;	
		String urlPerfliador = "http://intranet.telcel.com:9046/profileRest/";
		PerfiladorVO perfil = new PerfiladorVO();
		try {
			URL url = new URL(urlPerfliador + inputXML);			
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            if (conn.getResponseCode() != 200) {
                throw new RuntimeException("Failed : HTTP Error code : "
                        + conn.getResponseCode());
            }
            InputStreamReader in = new InputStreamReader(conn.getInputStream());
            BufferedReader br = new BufferedReader(in);
            String output;
            while ((output = br.readLine()) != null) {
            	perfil.setTipoLinea(StringUtils.substringBetween(output,	"plataforma=", "tech"));
            	perfil.setRegion(StringUtils.substringBetween(output,	"region=", "plataforma"));            	
            }
            
            conn.disconnect();
						
		} catch (IOException e) {
			// TODO Bloque catch generado autom�ticamente
			e.printStackTrace();
		} 		 			       				
		return perfil;
	}
	public void cambioImeiBES(String folio, String imeiNuevo, String motivo, String telefono, String imeiAnterior, String region, String noEmpleado){	
		log.debug("Entra Servicio cambioImeiBES: " + telefono);
		String orderOfertaSus = null;
		String orderOfertaSeguro = null;
		String mensajeActualiza = null;
		orderOfertaSus = actualizaSuscriptor(folio,imeiNuevo,motivo,telefono,imeiAnterior,region);
		if(orderOfertaSus!=null){
			try {
				TimeUnit.SECONDS.sleep(2);
			} catch (InterruptedException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
			orderOfertaSeguro = actualizaOrden(folio,imeiNuevo, motivo, telefono, imeiAnterior, region, orderOfertaSus);
			if(orderOfertaSeguro!=null){
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Bloque catch generado autom�ticamente
					e.printStackTrace();
				}
				mensajeActualiza = actualizaImeiBES(folio,imeiNuevo, motivo, telefono, imeiAnterior, region, orderOfertaSeguro, noEmpleado);
				
			}
		}				
		
		log.debug("Salida Servicio cambioImeiBES " + mensajeActualiza);
	}
	
	public void actualizaDatosMobile(String material7mil, String folio, String imeiNuevo, String motivo, OficinaDeVenta ofna, String telefono, String marca, String modelo, String region){	
		log.debug("Entra Servicio Mobile y CA");		
		String respuestaM2K = null;		
	
		if(material7mil!=null){			
			log.debug("Entra Servicio Mobile y CA");
			CatalogoCAVO equipoMobile = servicioCA(material7mil);
			respuestaM2K = serviciom2K(folio, telefono,equipoMobile.getCveMarcaM2k(),equipoMobile.getCveModeloM2k(),motivo,imeiNuevo,region);			
			
		}else{			
			respuestaM2K = serviciom2K(folio,telefono,marca,modelo,motivo,imeiNuevo,region);
			log.debug("Respuesta M2K:" + respuestaM2K);			
		}
		

	}
	
	public String actualizaSuscriptor(String folio, String imeiNuevo, String motivo, String telefono, String imeiAnterior, String region){
		String ordenIdOferta = null;
		String responseString = "";
		String outputString = "";
		String messageUUID = "d7afe18b-47cf-4edf-b35f-260988A";		
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_BES_CI;				
		String sistema = Settings.SYS_BD_IMEI;		
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		String inputXML = "";
		Integer regionI = Integer.valueOf(region);
		region = String.valueOf(regionI);
		
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:act=\"http://www.amx.com.mx/mexico/telcel/di/sds/bes/ti/esb/actualizacionimeiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_2\">"
					+ "<soapenv:Header /><soapenv:Body><act:actualizarImeiEnSuscripcion><controlData><v1:version>"
					+ version
					+ "</v1:version><v1:messageUUID>"					
					+messageUUID
					+"</v1:messageUUID><v1:requestDate>" 
					+ ft
					+ "T"
					+ sc
					+"</v1:requestDate><v1:sendBy>"					
					+sendBy					
					+"</v1:sendBy><v1:besCrmRequestHeader><v1:beId>101</v1:beId><v1:regionId>101</v1:regionId><v1:operatorInfo><v1:operatorCode>101</v1:operatorCode><v1:orgId>101</v1:orgId></v1:operatorInfo><v1:channelType>638</v1:channelType></v1:besCrmRequestHeader>" 
					+"</controlData><actualizarImeiEnSuscripcion><msisdn>"
					+ telefono
					+"</msisdn><imei>"
					+imeiAnterior
					+"</imei><nuevoImei>"
					+imeiNuevo
					+"</nuevoImei><idMotivo>"
					+motivo
					+"</idMotivo><region>"
					+region
					+"</region><sistema>"
					+sistema
					+"</sistema></actualizarImeiEnSuscripcion></act:actualizarImeiEnSuscripcion></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_POINT_BES_CI;
			log.debug("mensaje cambio a bd generado (length={})",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();


			httpConn = putPropiedadesBES(httpConn);
			httpConn.setRequestProperty("Content-Length", String.valueOf(b.length()));

			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getErrorStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}			
			ordenIdOferta = StringUtils.substringBetween(outputString,
					"<ordenIdSuscripcion>", "</ordenIdSuscripcion>");	
			log.debug("mensaje salida BUS: " + outputString);
			actualizaDiagnosticoService.insertarLogBES(folio, inputXML, outputString);

		} catch (Exception e) {
			log.error("error al notificar a BES," + e);
		}

		log.info("se actualizo exitosamente el ticket ");
		return ordenIdOferta;
	}
	
	public String actualizaOrden(String folio, String imeiNuevo, String motivo, String telefono, String imeiAnterior, String region, String orderOfertaSus){
		String ordenIdOferta = null;
		String responseString = "";
		String outputString = "";
		String messageUUID = "d7afe18b-47cf-4edf-b35f-260988B";			
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_BES_CI;
		String sistema = Settings.SYS_BD_IMEI;
				
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		String inputXML = "";
		Integer regionI = Integer.valueOf(region);
		region = String.valueOf(regionI);
		
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:act=\"http://www.amx.com.mx/mexico/telcel/di/sds/bes/ti/esb/actualizacionimeiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_2\">"
					+ "<soapenv:Header/><soapenv:Body><act:actualizarImeiEnOfertaSeguro><controlData><v1:version>"
					+ version
					+ "</v1:version>"
					+"<v1:messageUUID>"
					+messageUUID
					+"</v1:messageUUID><v1:requestDate>" 
					+ ft
					+ "T"
					+ sc
					+"</v1:requestDate>"
					+"<v1:sendBy>"
					+sendBy
					+"</v1:sendBy><v1:besCrmRequestHeader><v1:beId>101</v1:beId><v1:regionId>101</v1:regionId><v1:operatorInfo><v1:operatorCode>101</v1:operatorCode><v1:orgId>101</v1:orgId></v1:operatorInfo><v1:channelType>638</v1:channelType></v1:besCrmRequestHeader>" 
					+"</controlData><actualizarImeiEnOfertaSeguro><ordenIdSuscripcion>"
					+orderOfertaSus
					+"</ordenIdSuscripcion> <msisdn>"
					+ telefono
					+"</msisdn><imei>"
					+imeiAnterior
					+"</imei><nuevoImei>"
					+imeiNuevo
					+"</nuevoImei><idMotivo>"
					+motivo
					+"</idMotivo><region>"
					+region
					+"</region><sistema>"
					+sistema
					+"</sistema></actualizarImeiEnOfertaSeguro></act:actualizarImeiEnOfertaSeguro></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_POINT_BES_CI;
			log.debug("mensaje cambio a bd generado (length={})",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();


			httpConn = putPropiedadesBES(httpConn);
			httpConn.setRequestProperty("Content-Length",

			String.valueOf(b.length()));

			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getInputStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}			
			ordenIdOferta = StringUtils.substringBetween(outputString,
					"<ordenIdOferta>", "</ordenIdOferta>");	
			log.debug("mensaje salida BUS 2: " + outputString);
			actualizaDiagnosticoService.insertarLogBES(folio, inputXML, outputString);
			

		} catch (Exception e) {
			log.error("error al notificar a BES," + e);
		}

		log.info("se actualizo exitosamente actualizarImeiEnOfertaSeguro ");
		return ordenIdOferta;
	}
	
	public String actualizaImeiBES(String folio, String imeiNuevo, String motivo, String telefono, String imeiAnterior, String region, String orderOfertaSeguro, String noEmpleado){
		String mensajeActualizacion = null;
		String responseString = "";
		String outputString = "";
		String messageUUID = "d7afe18b-47cf-4edf-b35f-260988C";			
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_BES_CI;
		String sistema = Settings.SYS_BD_IMEI;
				
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		String inputXML = "";
		Integer regionI = Integer.valueOf(region);
		region = String.valueOf(regionI);
		
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:act=\"http://www.amx.com.mx/mexico/telcel/di/sds/bes/ti/esb/actualizacionimeiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_2\">"
					+ "<soapenv:Header/><soapenv:Body><act:actualizarImeiEnIMEIDB><controlData><v1:version>"
					+ version
					+ "</v1:version>"
					+"<v1:messageUUID>"
					+messageUUID
					+"</v1:messageUUID><v1:requestDate>" 
					+ ft
					+ "T"
					+ sc
					+"</v1:requestDate>"
					+"<v1:sendBy>"
					+sendBy
					+"</v1:sendBy><v1:besCrmRequestHeader><v1:beId>101</v1:beId><v1:regionId>101</v1:regionId><v1:operatorInfo><v1:operatorCode>101</v1:operatorCode><v1:orgId>101</v1:orgId></v1:operatorInfo><v1:channelType>638</v1:channelType></v1:besCrmRequestHeader>" 
					+"</controlData><actualizarImeiEnIMEIDB><ordenIdOferta>"
					+orderOfertaSeguro
					+"</ordenIdOferta> <msisdn>"
					+ telefono
					+"</msisdn><imei>"
					+imeiAnterior
					+"</imei><nuevoImei>"
					+imeiNuevo
					+"</nuevoImei><noEmpleado>64668</noEmpleado><region>"
					+region
					+"</region><sistema>"
					+sistema
					+"</sistema><plataforma>0"
					+"</plataforma></actualizarImeiEnIMEIDB></act:actualizarImeiEnIMEIDB></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_POINT_BES_CI;
			log.debug("mensaje cambio a bd generado (length={})",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();


			httpConn = putPropiedadesBES(httpConn);
			httpConn.setRequestProperty("Content-Length",

			String.valueOf(b.length()));

			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getInputStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}			
			mensajeActualizacion = StringUtils.substringBetween(outputString,
					"<esb:description>", "</esb:description>");	
			log.debug("mensaje salida BUS 3: " + outputString);
			actualizaDiagnosticoService.insertarLogBES(folio, inputXML, outputString);
			

		} catch (Exception e) {
			log.error("error al notificar a BES," + e);
		}
		
		return mensajeActualizacion;
	}
	
	public CatalogoCAVO servicioCA(String cveMaterial) {		
		String responseString = "";
		String outputString = "";		
		String messageUUID = "d7afe18b-47cf-4edf-b35f-526892b1309e";		
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_CA;
		String usuarioCA = Settings.USUARIO_CA;
		String fzvCA =Settings.FZA_VENTAS_CA;
		String inputXML = "";
		CatalogoCAVO equipoM2K = new CatalogoCAVO();
				
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:con=\"http://www.amx.com.mx/mexico/telcel/di/sds/gscrm/dccrm/consultaequipocaservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_1\"><soapenv:Header/><soapenv:Body><con:consultaEquipos><controlData>"
					+ "<v1:messageUUID>"//UUID
					+ messageUUID
					+ "</v1:messageUUID><v1:requestDate>"
					+ ft
					+ "T"
					+ sc
					+ "</v1:requestDate><v1:sendBy>"
					+ sendBy
					+ "</v1:sendBy><v1:version>"
					+ version
					+ "</v1:version> </controlData> <consultaEquipos> <seguridadCRM> <usuario>"
					+ usuarioCA
					+ "</usuario><fuerzaVenta>"					
					+ fzvCA
					+ "</fuerzaVenta></seguridadCRM><usuario><numeroEmpleado>64668</numeroEmpleado></usuario><idregion>9</idregion><sku>"
					+ cveMaterial
					+ "</sku></consultaEquipos></con:consultaEquipos></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_P_CA;;
			log.debug("mensaje CA:",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();


			httpConn = putPropiedades(httpConn);
			httpConn.setRequestProperty("Content-Length",

			String.valueOf(b.length()));

			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getInputStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}			
			String marca = StringUtils.substringBetween(outputString,
					"<marca>", "</marca>");
			String modelo = StringUtils.substringBetween(outputString,
					"<modelo>", "</modelo>");
			
			if(marca!=null && modelo!=null){
				equipoM2K.setCveMarcaM2k(marca);
				equipoM2K.setCveModeloM2k(modelo);
			}						
			
			log.info("El SERVICIO DE CA respondi� satisfactoriamente con codigo :"
					+ marca + ".. " + modelo);

		} catch (Exception e) {
			log.error("Error al consultar el servicio de CA," + e);
		}
		
		return equipoM2K;

	}
	
	public String serviciom2K(String folio, String telefono, String marca, String modelo, String motivo, String esnimei, String region) {	
		String mensajeM2k = "";
		String responseString = "";
		String outputString = "";		
		String messageUUID = "d7afe18b-47cf-4edf-b35f-526892b1309e";		
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_M2K;
		String usuarioM2k = Settings.USUARIO_M2K;
		String fzvM2k =Settings.FZA_VENTAS_M2K;
		String inputXML = "";		
				
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:igt=\"http://www.amx.com.mx/mexico/telcel/di/sds/gsa/dai/esb/igtoc73m2kservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_1\"><soapenv:Header/><soapenv:Body><igt:cambioEquipo><controlData>"
					+ "<v1:messageUUID>"//UUID
					+ messageUUID
					+ "</v1:messageUUID><v1:requestDate>"
					+ ft
					+ "T"
					+ sc
					+ "</v1:requestDate><v1:sendBy>"
					+ sendBy
					+ "</v1:sendBy><v1:version>"
					+ version
					+ "</v1:version> </controlData>"  
					+ " <cambioEquipo> <usuario>"
					+ usuarioM2k
					+ "</usuario><region>"
					+ region
					+"</region><funcion>I*UA</funcion><accion>A</accion><aplicacion><telefono>"					
					+ telefono
					+ "</telefono><motivo>"
					+ motivo
					+ "</motivo><marca>"
					+ marca
					+ "</marca><modelo>"
					+ modelo
					+ "</modelo><imei>"
					+ esnimei
					+ "</imei><fzaVentas>"
					+ fzvM2k
					+ "</fzaVentas><autentica>N</autentica></aplicacion></cambioEquipo></igt:cambioEquipo></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_P_M2K;
			log.debug("mensaje M2k:",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();

			httpConn = putPropiedades(httpConn);
			httpConn.setRequestProperty("Content-Length",String.valueOf(b.length()));
			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getInputStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}	
			log.debug("Salida M2k: " + outputString);
			String mensajeM2kError = StringUtils.substringBetween(outputString,
					"<NS7:description>", "</NS7:description>");	
			actualizaDiagnosticoService.insertarLogMobile(folio, inputXML, outputString);
			if(!"".equals(mensajeM2kError) && mensajeM2kError!=null){
				mensajeM2k = " ." + mensajeM2kError;
			}else{
				mensajeM2k = StringUtils.substringBetween(outputString,
						"<esb:businessMeaning>", "</esb:businessMeaning>");	
			}

		} catch (Exception e) {
			log.error("error al notificar a BES," + e);
		}

		log.info("se actualizo exitosamente el ticket ");
		return mensajeM2k;

	}
	
	public String customerIDClient(String folio, String imeiNuevo){
		String imeiNormalizado = imeiNuevo != null ? imeiNuevo.trim() : "";
		String mensajeActualizacion = null;
		String responseString = "";
		String outputString = "";
		String messageUUID = "ADE3-42RF-35TR-ODU4 -" + imeiNormalizado;
		String version = "1.0.0";
		String sendBy  = Settings.SEND_BY_SWR;

		String messageUUIDSeguro = Encode.forXmlContent(messageUUID);
		String versionSeguro = Encode.forXmlContent(version);
		String sendBySeguro = Encode.forXmlContent(sendBy);
	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		String inputXML = "";

		if (!imeiNormalizado.matches("[a-zA-Z0-9]{1,30}")) {
			throw new IllegalArgumentException("IMEI inválido");
		}
		String imeiSeguro = Encode.forXmlContent(imeiNormalizado);

		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tel=\"http://www.amx.com.mx/mexico/telcel/di/sds/bes/crm/esb/telcelinterfaceservices\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_2\">"
					+ "<soapenv:Header/><soapenv:Body><tel:queryIMEI><controlData><v1:version>"
					+ versionSeguro
					+ "</v1:version><v1:businessCode>SendIMEINote</v1:businessCode>"
					+"<v1:messageUUID>"
					+messageUUIDSeguro
					+"</v1:messageUUID><v1:requestDate>" 
					+ ft
					+ "T"
					+ sc
					+"</v1:requestDate>"
					+"<v1:sendBy>"
					+sendBySeguro
					+"</v1:sendBy><v1:besCrmRequestHeader><v1:beId>101</v1:beId><v1:regionId>1000.00</v1:regionId><v1:operatorInfo><v1:operatorCode>101</v1:operatorCode><v1:orgId>1000.00</v1:orgId></v1:operatorInfo>	<v1:channelType>622</v1:channelType></v1:besCrmRequestHeader>" 
					+"</controlData><queryIMEI><iMEI>"
					+imeiSeguro
					+"</iMEI>"
					+"</queryIMEI></tel:queryIMEI></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.END_POINT_SWR;
			log.debug("mensaje cambio a SWR_BES generado (length={})",
					inputXML != null ? inputXML.length() : 0);
			// FIX Server-Side Request Forgery (SSRF) (CWE ID 918)
//			SecurityUtils.validateUrl(urlTT);
//			URL url = new URL(urlTT);
//			URLConnection connection = url.openConnection();
//			HttpURLConnection httpConn = (HttpURLConnection) connection;
			HttpURLConnection httpConn = SecurityUtils.openValidatedHttpConnection(urlTT);

			byte[] payload = inputXML.getBytes(StandardCharsets.UTF_8);

			httpConn = putPropiedadesBES(httpConn);
			httpConn.setRequestProperty("Content-Length", String.valueOf(payload.length));

			OutputStream out = null;
			BufferedReader in = null;

			try {
				out = httpConn.getOutputStream();
				out.write(payload);
				out.flush();
				InputStreamReader isr;
				if (httpConn.getResponseCode() == 200) {
					isr = new InputStreamReader(httpConn.getInputStream(), StandardCharsets.UTF_8);
				} else {
					isr = new InputStreamReader(httpConn.getErrorStream(), StandardCharsets.UTF_8);
				}

				in = new BufferedReader(isr);

				while ((responseString = in.readLine()) != null) {
					outputString = outputString + responseString;
				}

			} finally {
				if (in != null) {
					try {
						in.close();
					} catch (IOException e) {
						log.error("customerIDClient:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (out != null) {
					try {
						out.close();
					} catch (IOException e) {
						log.error("customerIDClient:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (httpConn != null) {
					httpConn.disconnect();
				}
			}
			mensajeActualizacion = StringUtils.substringBetween(outputString,
					"<customerId>", "</customerId>");
			log.debug("mensaje customerId:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: mensajeActualizacion]");
			log.debug("mensaje customerId salida recibido:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: outputString]");
			actualizaDiagnosticoService.insertarLogBES(folio, inputXML, outputString);

		} catch (Exception e) {
			log.error("Error al notificar a BES: {}",
					LogUtils.sanitize(e.getMessage()), e);
		}
		
		return mensajeActualizacion;
	}
	
	public String imeiVirtual(OficinaDeVenta ofna, String cveUsuario){
		String imeiVirtual = "";
		
		String fzaVenta = obtieneFuerzaVentas(ofna.getCveOficinaDeVenta());
		
		imeiVirtual = asignarIMEIVirtual(fzaVenta,ofna.getRegion(),cveUsuario);
		
		return imeiVirtual;
}
 
 public String obtieneFuerzaVentas(String cveOficina){
		String fzaVentas = null;
		
		try {
			fzaVentas = consultaDetalleService.consultaFzaVentas(cveOficina);
		} catch (SQLException e) {
			log.debug("Error:" + e.getMessage());
		}		
		return fzaVentas;
	}
 
 public String asignarIMEIVirtual(String fzaVenta, String region, String cveUsuario){
		String imeiAsignado = null;		
		String responseString = "";
		String outputString = "";		
		String messageUUID = "sertec-" + cveUsuario + "-" + fzaVenta;		
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_DSAF;			
		String inputXML = "";	
		
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ime=\"http://www.amx.com.mx/mexico/telcel/di/sds/gsa/dai/esb/imeiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_1\">"
					+ "<soapenv:Header/><soapenv:Body><ime:asignarIMEIVirtual><controlData><v1:messageUUID>"//UUID
					+ messageUUID
					+ "</v1:messageUUID><v1:requestDate>"
					+ ft
					+ "T"
					+ sc
					+ "</v1:requestDate><v1:sendBy>"
					+ sendBy
					+ "</v1:sendBy><v1:version>"
					+ version
					+ "</v1:version></controlData><asignarIMEIVirtual><accion>1</accion><fuerzaVenta>"  					
					+ fzaVenta
					+ "</fuerzaVenta><region>"
					+ Integer.valueOf(region)
					+"</region><proyecto>IMEI_CR258</proyecto><aplicacion>25</aplicacion><usuario>"
					+ cveUsuario
					+ "</usuario></asignarIMEIVirtual></ime:asignarIMEIVirtual></soapenv:Body></soapenv:Envelope>";					
			
			String urlTT = Settings.URL_DSAF;
			log.debug("mensaje dsaf:",
					inputXML != null ? inputXML.length() : 0);
			// SSRF FIX
			SecurityUtils.validateUrl(urlTT);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();

			httpConn = putPropiedadesDsaf(httpConn);
			httpConn.setRequestProperty("Content-Length",String.valueOf(b.length()));
			OutputStream out = httpConn.getOutputStream();
			out.write(b.getBytes());
			out.close();
			InputStreamReader isr = null;
			if (httpConn.getResponseCode() == 200) {
				isr = new InputStreamReader(httpConn.getInputStream());
			} else {
				isr = new InputStreamReader(httpConn.getErrorStream());
			}
			BufferedReader in = new BufferedReader(isr);
			// Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString = outputString + responseString;
			}	
			log.debug("Salida Desaf: " + outputString);			
			imeiAsignado = StringUtils.substringBetween(outputString,
					"<IMEI>", "</IMEI>");							

		} catch (Exception e) {
			log.error("error al notificar a BES," + e);
		}

		log.info("Se asigno IMEI Virtual");
		
		return imeiAsignado;
		
	}

    public String swrBES(String folio, String imeiNuevo, String motivo, String telefono, String imeiAnterior, String skuImei, String customerID, String tipoIMEI) {
        String mensajeActualizacion = null;
        String responseString = "";
        String outputString = "";
        String messageUUID = "ADE3-42RF-35TR-ODU4 -" + folio;
        String version = "1.0.0";
        String sendBy = Settings.SEND_BY_SWR;

        long timeInMillis = System.currentTimeMillis();
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTimeInMillis(timeInMillis);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
        String ahora = dateFormat.format(calendar.getTime());
        String ft = ahora.substring(0, 10);
        String sc = ahora.substring(11, ahora.length());
        String inputXML = "";

        String folioNormalizado = folio != null ? folio.trim() : "";
        String imeiNuevoNormalizado = imeiNuevo != null ? imeiNuevo.trim() : "";
        String imeiAnteriorNormalizado = imeiAnterior != null ? imeiAnterior.trim() : "";
        String skuImeiNormalizado = skuImei != null ? skuImei.trim() : "";
        String customerIDNormalizado = customerID != null ? customerID.trim() : "";
        String tipoIMEINormalizado = tipoIMEI != null ? tipoIMEI.trim() : "";

        if (!folioNormalizado.matches("[a-zA-Z0-9\\-]{1,40}")) {
            throw new IllegalArgumentException("Folio inválido");
        }
        if (!imeiNuevoNormalizado.matches("[a-zA-Z0-9]{1,30}")) {
            throw new IllegalArgumentException("IMEI nuevo inválido");
        }
        if (!imeiAnteriorNormalizado.matches("[a-zA-Z0-9]{1,30}")) {
            throw new IllegalArgumentException("IMEI anterior inválido");
        }
        if (!skuImeiNormalizado.matches("[a-zA-Z0-9\\-]{1,40}")) {
            throw new IllegalArgumentException("SKU inválido");
        }
        if (!customerIDNormalizado.matches("[a-zA-Z0-9\\-]{1,40}")) {
            throw new IllegalArgumentException("CustomerID inválido");
        }
        if (!tipoIMEINormalizado.matches("[a-zA-Z0-9]{1,10}")) {
            throw new IllegalArgumentException("Tipo IMEI inválido");
        }

        String folioSeguro = Encode.forXmlContent(folioNormalizado);
        String imeiNuevoSeguro = Encode.forXmlContent(imeiNuevoNormalizado);
        String imeiAnteriorSeguro = Encode.forXmlContent(imeiAnteriorNormalizado);
        String skuImeiSeguro = Encode.forXmlContent(skuImeiNormalizado);
        String customerIDSeguro = Encode.forXmlContent(customerIDNormalizado);
        String tipoIMEISeguro = Encode.forXmlContent(tipoIMEINormalizado);
		String messageUUIDSeguro = Encode.forXmlContent("ADE3-42RF-35TR-ODU4 -" + folioNormalizado);
		String versionSeguro = Encode.forXmlContent(version);
		String sendBySeguro = Encode.forXmlContent(sendBy);

        try {

            inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:tel=\"http://www.amx.com.mx/mexico/telcel/di/sds/bes/crm/esb/telcelinterfaceservices\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_2\">"
                    + "<soapenv:Header/><soapenv:Body><tel:swapResource><controlData><v1:version>"
                    + versionSeguro
                    + "</v1:version><v1:businessCode>ReturnAndExchangeGoods</v1:businessCode>"
                    + "<v1:messageUUID>"
                    + messageUUIDSeguro
                    + "</v1:messageUUID><v1:requestDate>"
                    + ft
                    + "T"
                    + sc
                    + "</v1:requestDate>"
                    + "<v1:sendBy>"
                    + sendBySeguro
                    + "</v1:sendBy><v1:besCrmRequestHeader><v1:beId>101</v1:beId><v1:regionId>101</v1:regionId><v1:operatorInfo><v1:operatorCode>CT638</v1:operatorCode><v1:orgId>6000000638</v1:orgId></v1:operatorInfo><v1:channelType>638</v1:channelType></v1:besCrmRequestHeader>"
                    + " </controlData><swapResource><custId>"
                    + customerIDSeguro
                    + "</custId><oldIMEI>"
                    + imeiAnteriorSeguro
                    + "</oldIMEI> <newIMEI>"
                    + imeiNuevoSeguro
                    + "</newIMEI><skuCode>"
                    + skuImeiSeguro
                    + "</skuCode><folio>"
                    + folioSeguro
                    + "</folio><reason>1</reason><oldGoodsReturnMethod>R</oldGoodsReturnMethod><oldGoodsHandlingMethod>R</oldGoodsHandlingMethod>"
                    + "<isFakeFlag>"
                    + tipoIMEISeguro
                    + "</isFakeFlag></swapResource></tel:swapResource></soapenv:Body></soapenv:Envelope>";

            String urlTT = Settings.END_POINT_SWR;
            log.debug("mensaje cambio a SWR_BES generado (length={})",
                    inputXML != null ? inputXML.length() : 0);
			// FIX Server-Side Request Forgery (SSRF) (CWE ID 918)
//			SecurityUtils.validateUrl(urlTT);
//			URL url = new URL(urlTT);
//			URLConnection connection = url.openConnection();
//            HttpURLConnection httpConn = (HttpURLConnection) connection;
			HttpURLConnection httpConn = SecurityUtils.openValidatedHttpConnection(urlTT);

			byte[] payload = inputXML.getBytes(StandardCharsets.UTF_8);
            httpConn = putPropiedadesBES(httpConn);

			httpConn.setRequestProperty("Content-Length", String.valueOf(payload.length));

			OutputStream out = null;
			BufferedReader in = null;

			try {
				out = httpConn.getOutputStream();
				out.write(payload);
				out.flush();

				InputStreamReader isr;
				if (httpConn.getResponseCode() == 200) {
					isr = new InputStreamReader(httpConn.getInputStream(), StandardCharsets.UTF_8);
				} else {
					isr = new InputStreamReader(httpConn.getErrorStream(), StandardCharsets.UTF_8);
				}

				in = new BufferedReader(isr);

				while ((responseString = in.readLine()) != null) {
					outputString = outputString + responseString;
				}

			} finally {
				if (in != null) {
					try {
						in.close();
					} catch (IOException e) {
						log.error("swrBES:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (out != null) {
					try {
						out.close();
					} catch (IOException e) {
						log.error("swrBES:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (httpConn != null) {
					httpConn.disconnect();
				}
			}
            mensajeActualizacion = StringUtils.substringBetween(outputString,
                    "<retMessage>", "</retMessage>");
            log.debug("mensaje salida Cambio de IMEI recibido (length={})",
                    outputString != null ? outputString.length() : 0);
            actualizaDiagnosticoService.insertarLogBES(folio, inputXML, outputString);


        } catch (Exception e) {
            log.error("Error al notificar a BES: {}", LogUtils.sanitize(e.getMessage()), e);
        }

        return mensajeActualizacion;
    }
 
	private HttpURLConnection putPropiedadesDsaf(HttpURLConnection httpConn)
			throws ProtocolException {
		String SOAPAction = "<SOAP action of the webservice to be consumed>";

		httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
		httpConn.setRequestProperty("SOAPAction", SOAPAction);		
		httpConn.setRequestMethod("POST");
		httpConn.setDoOutput(true);
		httpConn.setDoInput(true);
		HttpURLConnection conSaliente = httpConn;
		return conSaliente;

	}
	
	private HttpURLConnection putPropiedadesBES(HttpURLConnection httpConn)
			throws ProtocolException {
		String SOAPAction = "<SOAP action of the webservice to be consumed>";

		httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
		httpConn.setRequestProperty("SOAPAction", SOAPAction);		
		httpConn.setRequestProperty("Client-Id",Settings.CLIENT_ID_BES);		
		httpConn.setRequestMethod("POST");
		httpConn.setDoOutput(true);
		httpConn.setDoInput(true);
		HttpURLConnection conSaliente = httpConn;
		return conSaliente;

	}
	
	private HttpURLConnection putPropiedades(HttpURLConnection httpConn)
			throws ProtocolException {
		String SOAPAction = "<SOAP action of the webservice to be consumed>";

		httpConn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
		httpConn.setRequestProperty("SOAPAction", SOAPAction);
		httpConn.setRequestProperty("Bes-Password", "1");
		httpConn.setRequestProperty("Bes-Usuario", "bes10002");
		httpConn.setRequestProperty("Client-Id",
				"1");
		httpConn.setRequestProperty(
				"Token",
				"1");
		httpConn.setRequestMethod("POST");
		httpConn.setDoOutput(true);
		httpConn.setDoInput(true);
		HttpURLConnection conSaliente = httpConn;
		return conSaliente;

	}
	
	

}
