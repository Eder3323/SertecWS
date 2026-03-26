package com.telcel.gscrm.dicrm.sertec.negocio;

import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.SiapVO;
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

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import org.apache.commons.lang.StringUtils;

public class ConsultaSIAP {
	
	private Logger log = LogManager.getLogger(this.getClass());  
	
	public SiapVO consultaSIAP(String telefono, String region) {	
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
		try {

			inputXML = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:sis=\"http://www.amx.com.mx/mexico/telcel/di/sds/gsac/dsa/esb/sistnacactiservice\" xmlns:v1=\"http://amx.com/mexico/telcel/esb/v1_1\">"
					+ "<soapenv:Header/>"
					+ "<soapenv:Body>"
					+ "<sis:consultaLinea001>"
					+ " <controlData>"
					+ " <v1:messageUUID>"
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
					+ " <consultaLinea001>"
					+ " <region>"
					+ region
					+"</region>"
					+ " <msisdn>"
					+ telefono
					+ "</msisdn>"
					+ " <iccid>000000000000000000</iccid>"
					+ " <imei>000000000000000</imei>"	
					+ " </consultaLinea001>"	
					+ " </sis:consultaLinea001>"	
					+ " </soapenv:Body>"	
					+ " </soapenv:Envelope>";					
			
			String urlTT = Settings.END_P_SIAP;
			log.debug("URL SIAP:" + urlTT);
			log.debug("mensaje SIAP: " + inputXML);
			URL url = new URL(urlTT);
			URLConnection connection = url.openConnection();
			HttpURLConnection httpConn = (HttpURLConnection) connection;
			ByteArrayOutputStream bout = new ByteArrayOutputStream();
			byte[] buffer = new byte[inputXML.length()];
			buffer = inputXML.getBytes();
			bout.write(buffer);
			String b = bout.toString();
			if (b.indexOf("error") != -1) {
				System.out.println(b);
			} else {
				System.out.println("Error");
			}

			httpConn = putPropiedadesSIAP(httpConn);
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
			log.debug("Salida Siap: " + outputString);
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
			log.error("error al notificar a BES," + e);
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
