package com.telcel.gscrm.dicrm.sertec.negocio;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import com.telcel.gscrm.dicrm.sertec.util.SecurityUtils;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.SiapVO;

import java.nio.charset.StandardCharsets;
import java.util.GregorianCalendar;
import java.text.SimpleDateFormat;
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
import java.util.concurrent.TimeUnit;
import org.owasp.encoder.Encode;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import org.apache.commons.lang.StringUtils;

public class ConsultaSIAP {
	
	private Logger log = LogManager.getLogger(this.getClass());  
	
	public SiapVO consultaSIAP(String telefono, String region) {
		String telefonoNorm = telefono != null ? telefono.trim() : "";
		String regionNorm = region != null ? region.trim() : "";
		String imeiSIAP = "";
		String responseString = "";
		String outputString = "";		
		String messageUUID = "d7afe18b-47cf-4edf-b35f-526892b1309e";		
		String version = "1.0";
		String sendBy  = Settings.SEND_BY_SIAP;				
		String inputXML = "";	
		long timeInMillis = System.currentTimeMillis();
		GregorianCalendar calendar = new GregorianCalendar();
		calendar.setTimeInMillis(timeInMillis);
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
		String ahora = dateFormat.format(calendar.getTime());
		String ft = ahora.substring(0, 10);
		String sc = ahora.substring(11, ahora.length());
		SiapVO datosSiap = new SiapVO();
		if (!telefonoNorm.matches("\\d{10,15}")) {
			throw new IllegalArgumentException("Teléfono inválido");
		}
		String telefonoSeguro = Encode.forXmlContent(telefonoNorm);
		String regionSeguro = Encode.forXmlContent(regionNorm);
		String messageUUIDSeguro = Encode.forXmlContent(messageUUID);
		String versionSeguro = Encode.forXmlContent(version);
		String sendBySeguro = Encode.forXmlContent(sendBy);
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:sis=\"http://www.amx.com.mx/mexico/telcel/di/sds/gsac/dsa/esb/sistnacactiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_1\">"
					+ "<soapenv:Header/>"
					+ "<soapenv:Body>"
					+ "<sis:consultaLinea001>"
					+ " <controlData>"
					+ " <v1:messageUUID>"
					+ messageUUIDSeguro
					+ "</v1:messageUUID><v1:requestDate>"
					+ ft
					+ "T"
					+ sc
					+ "</v1:requestDate><v1:sendBy>"
					+ sendBySeguro
					+ "</v1:sendBy><v1:version>"
					+ versionSeguro
					+ "</v1:version> </controlData>"  
					+ " <consultaLinea001>"
					+ " <region>"
					+ regionSeguro
					+"</region>"
					+ " <msisdn>"
					+ telefonoSeguro
					+ "</msisdn>"
					+ " <iccid>000000000000000000</iccid>"
					+ " <imei>000000000000000</imei>"	
					+ " </consultaLinea001>"	
					+ " </sis:consultaLinea001>"	
					+ " </soapenv:Body>"	
					+ " </soapenv:Envelope>";					
			
			String urlTT = Settings.END_P_SIAP;
			log.debug("URL SIAP:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: urlTT]");
			log.debug("mensaje SIAP generado (length={})",
					inputXML != null ? inputXML.length() : 0);
			// FIX Server-Side Request Forgery (SSRF) (CWE ID 918)
//			SecurityUtils.validateUrl(urlTT);
//			URL url = new URL(urlTT);
//			URLConnection connection = url.openConnection();
//			HttpURLConnection httpConn = (HttpURLConnection) connection;
			HttpURLConnection httpConn = SecurityUtils.openValidatedHttpConnection(urlTT);
			byte[] payload = inputXML.getBytes(StandardCharsets.UTF_8);

			httpConn = putPropiedadesSIAP(httpConn);
			httpConn.setRequestProperty("Content-Length", String.valueOf(payload.length));
			OutputStream out = null;
			BufferedReader in = null;

			try {
				out = httpConn.getOutputStream();
				out.write(payload);
				out.flush();

				InputStreamReader isr;
				if (httpConn.getResponseCode() == 200) {
					isr = new InputStreamReader(httpConn.getInputStream());
				} else {
					isr = new InputStreamReader(httpConn.getErrorStream());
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
						log.error("consultaSIAP:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (out != null) {
					try {
						out.close();
					} catch (IOException e) {
						log.error("consultaSIAP:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
					}
				}

				if (httpConn != null) {
					httpConn.disconnect();
				}
			}
			log.debug("Salida SIAP recibida (length={})",
					outputString != null ? outputString.length() : 0);
			imeiSIAP = StringUtils.substringBetween(outputString,"<imei>", "</imei>");	
			if(imeiSIAP!=null){
				datosSiap.setIccid(StringUtils.substringBetween(outputString,"<iccid>", "</iccid>"));
				datosSiap.setImei(imeiSIAP);
				String fecha = StringUtils.substringBetween(outputString,"<activationDate>", "</activationDate>");
				String dia = fecha.substring(8, 10);
				String mes = fecha.substring(5, 7);
				String year = fecha.substring(0, 4);
				datosSiap.setFechaActivacion(dia + "/" + mes + "/" + year);
			}
		} catch (Exception e) {
			log.error("error al notificar a BES, {}",
					LogUtils.sanitize(e.getMessage()), e);
		}

		log.info("se actualizo exitosamente el ticket ");
		return datosSiap;
	}
	
	private HttpURLConnection putPropiedadesSIAP(HttpURLConnection httpConn)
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

}
