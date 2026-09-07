/*
 * Creado el 27/12/2006
 */
package com.telcel.gscrm.dicrm.sertec.util;
import com.telcel.mail.EnviaMail;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import java.util.Properties;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.text.DecimalFormat;
import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import org.owasp.encoder.Encode;



/**
 * Clase que utiliza el jar de mensajes y permite mandar un SMS al  tel�fono que se le indique
 *
 * @author
 * @version 1.0
 *
 * @since 
 */
public abstract class EnviaMensajes {
	
	private EnviaMensajes() {
		//Se crea constructor
	}
	
	//Parametros para el servicio de envio de SMSs
	//Se deben de poner en donde se tengan los parametros de la aplicacion 
	//y se puedan actualizar mediate DB (Settings)
	
	/** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(EnviaMensajes.class);

    /**
     * Método que permite envíar un mensaje SMS al teléfono especificado.
     *
     * @param mensaje string con el mensaje a env�ar .
     * @param telefono string con el telefono al que se debe env�ar el mensaje.  throws
     *        ECACException Excepci�n de negocio.
     * @param validaProfeco boolean para permitir o no que valide profeco
     */
	public static String mandarMensaje(String mensaje, String telefono, boolean validaProfeco)
	{
		String respuesta ="";
		String mensajeSa = "";
		String mensajeSe = "";
		String mensajeSi = "";
		String mensajeSo = "";
		String mensajeSu = "";
		String mensajeSA = "";
		String mensajeSE = "";
		String mensajeSI = "";
		String mensajeSO = "";
		String mensajeSU = "";
		String mensajeSn = "";
		String mensajeSN = "";
		if ((mensaje == null) || (telefono == null))
		{
			return "";
		}
		else
		{
			mensajeSa = mensaje.replaceAll("á", "a");
			mensajeSe = mensajeSa.replaceAll("é", "e");
			mensajeSi = mensajeSe.replaceAll("í", "i");
			mensajeSo = mensajeSi.replaceAll("ó", "o");
			mensajeSu = mensajeSo.replaceAll("ú", "u");
			mensajeSA = mensajeSu.replaceAll("Á", "A");
			mensajeSE = mensajeSA.replaceAll("É", "E");
			mensajeSI = mensajeSE.replaceAll("Í", "I");
			mensajeSO = mensajeSI.replaceAll("Ó", "O");
			mensajeSU = mensajeSO.replaceAll("Ú", "U");
			mensajeSn = mensajeSU.replaceAll("ñ", "n");
			mensajeSN = mensajeSn.replaceAll("Ñ", "N");
					
			String size = new DecimalFormat("000").format(mensajeSN.length());
			respuesta = enviaSMS(mensajeSN, telefono, size,validaProfeco);
		}
		return respuesta;
	}

	private static String enviaSMS(String mensaje, String telefono, String size, boolean validaProfeco)
	{
		Socket socket = null;
		PrintWriter out = null;
		BufferedReader in = null;

		String tel = telefono != null ? telefono.trim() : "";
		String sz  = size != null ? size.trim() : "";
		String msg = mensaje != null ? mensaje.trim() : "";

		if (!tel.matches("\\d{10,15}")) {
			throw new IllegalArgumentException("Teléfono inválido");
		}

		if (!sz.matches("\\d{1,5}")) {
			throw new IllegalArgumentException("Size inválido");
		}

		msg = msg.replaceAll("[\\r\\n]+", " ");

		if (msg.length() > 160) {
			msg = msg.substring(0, 160);
		}

		if (!msg.matches("[\\p{L}\\p{N}\\s.,;:!¡¿?@#%()_\\-+/=]{0,160}")) {
			throw new IllegalArgumentException("Mensaje inválido");
		}

		try
		{
			socket = new Socket(Settings.IP_SRV_SMSS, Settings.PTO_SRV_SMSS);
			out = new PrintWriter(socket.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			String telSeguro = Encode.forHtmlContent(tel);
			String szSeguro = Encode.forHtmlContent(sz);
			String msgSeguro = Encode.forHtmlContent(msg);

			String fromUserSeguro = Settings.SMPPMENSAJES
					+ (validaProfeco ? Settings.APLICA_PROFECO : Settings.NO_APLICA_PROFECO)
					+ telSeguro + szSeguro + msgSeguro;

			out.print(fromUserSeguro);
			out.print("\r\n");
			out.flush();

			String fromServer = in.readLine();

			return fromServer;
		}
		catch (IOException e)
		{
			logger.error("enviaSMS:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
		}
		catch (Exception e)
		{
			logger.error("enviaSMS:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: Exception]");
		}
		finally
		{
			if (in != null) {
				try {
					in.close();
				} catch (IOException e) {
					logger.error("enviaSMS cierre BufferedReader:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: IOException]");
				}
			}

			if (out != null) {
				out.close();
			}

			closeSocket(socket);
		}

		return "2";
	}

	/**
	 * 
	 * @param socket
	 */
	private static void closeSocket(Socket socket)
	{
		try
		{
			if (socket != null)
				socket.close();
		}
		catch (IOException e)
		{
			logger.debug(e);
		}		
	}
	
    /**
     * M�todo que permite env�ar un mensaje de correo a la direcci�n especificada.
     *
     * @param body string con el mensaje a env�ar .
     * @param subject string con el asunto del mensaje a env�ar .
     * @param sentTo direcciones de correo a las cuales se desea enviar el mensaje.
     * @param sentCc direcciones de correo a las cuales se desea enviar copia del mensaje.
     * @param user autorizado para el env�o de mensajes de correo.
     * @param password del usuario autorizado para el env�o de mensajes de correo, seg�n la .
     *        throws ECACException Excepci�n de negocio.
     */
    public static boolean mandarCorreo(String body, String subject, String sentTo, String user, String password) {

        if ((sentTo == null) || (subject == null) || (body == null) || (user == null) ||
                (password == null) || "".equals(sentTo) || "".equals(subject) || "".equals(body) ||
                "".equals(user) || "".equals(password)) {
            logger.debug("mandarCorreo() -- No se tiene la informaci�n suficiente " +
                "para mandar el mail.");
            logger.debug("mandarCorreo() -- Sale de mandaCorreo con error.");
            return false;
        } 
        else {
        	try{
        		EnviaMail clienteSMTP = new EnviaMail(user, password);        	
        		clienteSMTP.setSubject(subject);
        		clienteSMTP.setTo(sentTo);
        		clienteSMTP.setFrom("sertec.info@mail.telcel.com");
        		clienteSMTP.setContent(body);
        		clienteSMTP.send();
        		logger.debug("mandarCorreo() -- Sale de mandaCorreo exitoso.");
        		return true;
        	} catch(Exception e){
        		logger.debug(e);
        		return false;     		        		
        	}
        }
    }
 
    public static boolean mandarCorreoMasivoMTE(String body, String correos, String user, String password) {

        if ((body == null) || (user == null) ||
                (password == null) || "".equals(body) ||
                "".equals(user) || "".equals(password)) {
            logger.debug("mandarCorreo() -- No se tiene la informaci�n suficiente " +
                "para mandar el mail.");
            logger.debug("mandarCorreo() -- Sale de mandaCorreo con error.");
            return false;
        } 
        else {
        	try{
        		Properties props = new Properties();
                props.put("mail.smtp.host", "imss2.telcel.com");
                props.setProperty("mail.smtp.port", "25");
                props.setProperty("mail.smtp.user", "sertec.info@mail.telcel.com");
                props.setProperty("mail.smtp.auth", "true");

                Session session = Session.getDefaultInstance(props, null);
    		
        		BodyPart adjunto = new MimeBodyPart();
                adjunto.setDataHandler(
                    new DataHandler(new FileDataSource("Sertec.xls")));
                adjunto.setFileName(" ReporteServicioTecnico.xls ");
                
                MimeBodyPart htmlPart = new MimeBodyPart();
                htmlPart.setContent( body, "text/html; charset=ISO-8859-1");
                
                MimeMultipart multiParte = new MimeMultipart();
                multiParte.addBodyPart(adjunto);
                multiParte.addBodyPart(htmlPart);

                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress("sertec.info@mail.telcel.com"));
                message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(correos));
                message.setSubject("MTE | Consulta de equipos en Servicio T\u00E9cnico");
                message.setContent(multiParte);

                Transport t = session.getTransport("smtp");
                t.connect("sertec.info@mail.telcel.com", "4a5916b3");
                t.sendMessage(message, message.getAllRecipients());
                t.close();
                
        		logger.debug("mandarCorreo() -- Sale de mandaCorreo exitoso.");
        		return true;
        	} catch(Exception e){
        		logger.debug(e);
        		return false;     		        		
        	}
        }
    }
    
    public static boolean mandarCorreoMasivoMTEMail(String body, String correos, String user, String password) {

        if ((body == null) || (user == null) ||
                (password == null) || "".equals(body) ||
                "".equals(user) || "".equals(password)) {
            logger.debug("mandarCorreo() -- No se tiene la informaci�n suficiente " +
                "para mandar el mail.");
            logger.debug("mandarCorreo() -- Sale de mandaCorreo con error.");
            return false;
        } 
        else {
        	try{
        		Properties props = new Properties();
                props.put("mail.smtp.host", "imss2.telcel.com");
                props.setProperty("mail.smtp.port", "25");
                props.setProperty("mail.smtp.user", "sertec.info@mail.telcel.com");
                props.setProperty("mail.smtp.auth", "true");

                Session session = Session.getDefaultInstance(props, null);
    		
        		BodyPart adjunto = new MimeBodyPart();
                adjunto.setDataHandler(
                    new DataHandler(new FileDataSource("SertecMail.xls")));
                adjunto.setFileName(" ReporteServicioTecnico.xls ");
                
                MimeBodyPart htmlPart = new MimeBodyPart();
                htmlPart.setContent( body, "text/html; charset=ISO-8859-1");
                
                MimeMultipart multiParte = new MimeMultipart();
                multiParte.addBodyPart(adjunto);
                multiParte.addBodyPart(htmlPart);

                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress("sertec.info@mail.telcel.com"));
                message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(correos));
                message.setSubject("MTE | Consulta de equipos en Servicio T\u00E9cnico");
                message.setContent(multiParte);

                Transport t = session.getTransport("smtp");
                t.connect("sertec.info@mail.telcel.com", "4a5916b3");
                t.sendMessage(message, message.getAllRecipients());
                t.close();
                
        		logger.debug("mandarCorreo() -- Sale de mandaCorreo exitoso.");
        		return true;
        	} catch(Exception e){
        		logger.debug(e);
        		return false;     		        		
        	}
        }
    }
    
    
    public static boolean mandarCorreoMTEPDF(String body, String correos, String user, String password) {

        if ((body == null) || (user == null) ||
                (password == null) || "".equals(body) ||
                "".equals(user) || "".equals(password)) {
            logger.debug("mandarCorreo() -- No se tiene la informaci�n suficiente " +
                "para mandar el mail.");
            logger.debug("mandarCorreo() -- Sale de mandaCorreo con error.");
            return false;
        } 
        else {
        	try{
        		Properties props = new Properties();
                props.put("mail.smtp.host", "imss2.telcel.com");
                props.setProperty("mail.smtp.port", "25");
                props.setProperty("mail.smtp.user", "sertec.info@mail.telcel.com");
                props.setProperty("mail.smtp.auth", "true");

                Session session = Session.getDefaultInstance(props, null);
    		
        		BodyPart adjunto = new MimeBodyPart();
                adjunto.setDataHandler(
                    new DataHandler(new FileDataSource("ServicioTecnico.pdf")));
                adjunto.setFileName("Estatus de Servicio Tecnico.pdf");
                
                MimeBodyPart htmlPart = new MimeBodyPart();
                htmlPart.setContent( body, "text/html; charset=ISO-8859-1");
                
                MimeMultipart multiParte = new MimeMultipart();
                multiParte.addBodyPart(adjunto);
                multiParte.addBodyPart(htmlPart);

                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress("sertec.info@mail.telcel.com"));
                message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(correos));
                message.setSubject("MTE | Consulta de equipos en Servicio T\u00E9cnico");
                message.setContent(multiParte);

                Transport t = session.getTransport("smtp");
                t.connect("sertec.info@mail.telcel.com", "4a5916b3");
                t.sendMessage(message, message.getAllRecipients());
                t.close();
                
        		logger.debug("mandarCorreo() -- Sale de mandaCorreo exitoso.");
        		return true;
        	} catch(Exception e){
        		logger.error("Mensaje",e);
        		return false;     		        		
        	}
        }
    }
    
    public static boolean mandarIndividualCorreoMTE(String body, String correos, String user, String password) {

        if ((body == null) || (user == null) ||
                (password == null) || "".equals(body) ||
                "".equals(user) || "".equals(password)) {
            logger.debug("mandarCorreo() -- No se tiene la información suficiente " +
                "para mandar el mail.");
            logger.debug("mandarCorreo() -- Sale de mandaCorreo con error.");
            return false;
        } 
        else {
        	try{
        		Properties props = new Properties();
                props.put("mail.smtp.host", "imss2.telcel.com");
                props.setProperty("mail.smtp.port", "25");
                props.setProperty("mail.smtp.user", "sertec.info@mail.telcel.com");
                props.setProperty("mail.smtp.auth", "true");

                Session session = Session.getDefaultInstance(props, null);    		        		                
                MimeBodyPart htmlPart = new MimeBodyPart();
                htmlPart.setContent( body, "text/html; charset=ISO-8859-1");                
                MimeMultipart multiParte = new MimeMultipart();                
                multiParte.addBodyPart(htmlPart);

                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress("sertec.info@mail.telcel.com"));
                message.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(correos));
                message.setSubject("MTE | Notificación de ingreso a Servicio T\u00E9cnico");
                message.setContent(multiParte);

                Transport t = session.getTransport("smtp");
                t.connect("sertec.info@mail.telcel.com","4a5916b3");
                t.sendMessage(message, message.getAllRecipients());
                t.close();
                
        		logger.debug("mandarCorreo() -- Sale de mandaCorreo exitoso.");
        		return true;
        	} catch(Exception e){
        		logger.debug(e);
        		return false;     		        		
        	}
        }
    }

public static StringBuilder armarCorreoIndvidualMTE(String folio, String marca, String cveModelo, String esnImei, String nombreCAC, String falla, String mensaje, String estatus) {  
	StringBuilder mensajeCorreoIndividualMTE = new StringBuilder();
	mensajeCorreoIndividualMTE.append("<html><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\"><title>MTE Notificaci&oacute;n de ingreso a Servicio t&eacute;cnico</title></head>"+
			"<body style=\"padding: 0px; background-color: #eaeaea; padding: 0;\" bgcolor=\"#eaeaea\"><table width=\"100%\" border=\"0\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" bgcolor=\"#eaeaea\">"+
			"<tr><td style=\"padding: 20px 0px;\"><table width=\"600\" border=\"0\" valign=\"top\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" bgcolor=\"#FFFFFF\"><tr>"+
			"<td style=\"padding: 30px 50px 0 50px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr>"+
			"<td style=\"padding-bottom: 20px; vertical-align: middle;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 95px;\"><tr><td>"+
			"<a href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/login__;!!LgsMHu29VFSF66Dmwrc!1ybBIJRNNmE-pSPwa-6RSaElsky5hJLmD7Zu0DmiHDKPXhYTGDSFHph93vEYlf5LS392gRzjkQfPfuZEVuUJzVGZ$\" target=\"_blank\" style=\"text-decoration: none; border: none;\">"+
			"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/MTEfooter.png\" alt=\"Mi Telcel Empresas\"/>"+
			"</a></td></tr></table></td></tr></table></td></tr><td valign=\"middle\" style=\"padding: 1px 44px;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\">"+
			"<tr><td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 26px; font-weight: 600; text-align: center; color: #4a4a4a; padding: 50px 6px 20px 6px;\">Hola!</td></tr><tr>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 16px; color: #4a4a4a; padding: 0 6px 0 6px;\">Tu equipo se ha ingresado exitosamente para revisión de Servicio Técnico con el folio:</td>"+
			"</tr></table><table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr><td style=\"color: #4a4a4a; font-size: 16px; padding: 20px 6px 20px 6px;\" >"+
			"<table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 18px; text-align: center; color: #4a4a4a; padding: 20px 20px 20px 20px; background-color: #f4f8fd;\">"+
			"<strong>" + folio + " </strong></td></tr></table></td></tr></table><table style=\"border-collapse:collapse; border-spacing:0; max-width:  512px !important; width: 100%;\">"+
			"<tr><td style=\"padding: 0 6px 0 6px;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr style=\"vertical-align: top;\">"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">Marca:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>" + marca + " </strong></td></tr>"+
			"<tr style=\"vertical-align: top;\"><td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">Modelo:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>"+ cveModelo+"</strong></td></tr>"+
			"<tr style=\"vertical-align: top;\"><td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">IMEI:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>"+esnImei+"</strong></tr>"+
			"<tr style=\"vertical-align: top;\"><td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">Lugar:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>"+nombreCAC+"</strong></tr>"+
			"<tr style=\"vertical-align: top;\"><td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">Falla reportada:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>"+falla+"</strong></tr>"+
			"<tr style=\"vertical-align: top;\"><td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; white-space: nowrap; font-size: 16px; padding: 3px 0 0 0;\">Estatus:</td>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color: #4a4a4a; font-size: 16px; padding: 3px 0 3px 20px;\"><strong>"+estatus+"</strong></tr></table></td></tr></table>"+
			"<table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr>"+
			"<td style=\"color: #4a4a4a; font-family:Arial,Helvetica,sans-serif; font-size: 16px; padding: 40px 6px 20px 6px;\">Puedes consultar el estatus de Servicio Técnico de tu equipo en la sección <a href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/servicio-tecnico__;!!LgsMHu29VFSF66Dmwrc!1ybBIJRNNmE-pSPwa-6RSaElsky5hJLmD7Zu0DmiHDKPXhYTGDSFHph93vEYlf5LS392gRzjkQfPfuZEVqhheIrp$\" style=\"color: #4a4a4a; text-decoration: none;\"><strong>Consulta de Servicio Técnico</strong></a></td>"+
			"</tr></table><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr><td></td></tr></table>"+
			"<table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 101px;\" align=\"center\">"+
			"<tr><td><a href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/login__;!!LgsMHu29VFSF66Dmwrc!1ybBIJRNNmE-pSPwa-6RSaElsky5hJLmD7Zu0DmiHDKPXhYTGDSFHph93vEYlf5LS392gRzjkQfPfuZEVuUJzVGZ$\" target=\"_blank\" style=\"outline:0;text-decoration:none;\">"+
			"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/MTEfooter.png\" alt=\"Mi Telcel Empresas\">"+
			"</a></td></tr></table></td><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:70px\" align=\"center\"><tr><td>"+
			"<a href=\"https://www.telcel.com/empresas\" target=\"_blank\" style=\"max-width:101px;outline:0;text-decoration:none;\">"+
			"<img style=\"-ms-interpolation-mode:bicubic;clear:both; outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/TelcelEmpresasFooter.png\" alt=\"Telcel Empresas\">"+
			"</a></td></tr></table></td><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:81px\" align=\"center\"><tr><td>"+
			"<a href=\"https://www.telcel.com/\" target=\"_blank\" style=\"max-width:101px;outline:0;text-decoration:none;\">"+
			"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/Telcel.png\" alt=\"Telcel\">"+
			"</a></td></tr></table></td></tr></table></td></tr><tr>"+
			"<td style=\"background-color: #f8f8f8!important; padding: 30px 50px; color:#4a4a4a; font-size:12px; font-weight:400; line-height:1.3;\" bgcolor=\"#f8f8f8\"><table><tr>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px;\">Radiom&oacute;vil Dipsa S.A. de C.V. est&aacute; comprometido con la protecci&oacute;n de tus datos personales al ser responsable de su uso, manejo y confidencialidad. <a style=\"font-family:Arial,Helvetica,sans-serif;color:#0754b9; text-decoration:none\" href=\"https://www.telcel.com/aviso-de-privacidad\">Consulta nuestro Aviso de Privacidad.</a></td>"+
			"</tr><tr><td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px;\">Telcel nunca te pedir&aacute; que reveles, verifiques ni compartas tu contrase&ntilde;a o claves de acceso de Mi Telcel Empresas por tel&eacute;fono, SMS, correo electr&oacute;nico ni Redes Sociales. Si recibes por cualquier medio un enlace para actualizar la informaci&oacute;n de tu cuenta sin haberlo solicitado, NO hagas clic en el enlace y haz caso omiso.</td>"+
			"</tr><tr><td><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr><td></td></tr></table></td></tr><tr>"+
			"<td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px; padding-top: 10px;\">Este correo se genera de forma autom&aacute;tica al realizar algunos movimientos en el portal de Mi Telcel Empresas. No es necesario que respondas el correo.</td>"+
			"</tr><tr><td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px;\">&#169; Radiom&oacute;vil Dipsa S.A. de C.V. Todos los derechos reservados.</td>"+
			"</tr></table></td></tr></table></td></tr></table></body></html>");
	
	return mensajeCorreoIndividualMTE;
}

public static StringBuilder armarCorreoMTE(String mensaje) {  
	StringBuilder mensajeCorreoMasivoMTE = new StringBuilder();
	mensajeCorreoMasivoMTE.append(" <html><head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\"><title>MTE  Notificaci&oacute;n de ingreso a Servicio t&eacute;cnico</title></head>"+
	"<body style=\"padding: 0px; background-color: #eaeaea; padding: 0;\" bgcolor=\"#eaeaea\"><table width=\"100%\" border=\"0\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" bgcolor=\"#eaeaea\"> "+
	"<tr><td style=\"padding: 20px 0px;\"><table width=\"600\" border=\"0\" valign=\"top\" align=\"center\" cellpadding=\"0\" cellspacing=\"0\" bgcolor=\"#FFFFFF\"><tr> "+
	"<td style=\"padding: 30px 50px 0 50px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr> "+
	"<td style=\"padding-bottom: 20px; vertical-align: middle;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 95px;\"><tr><td> "+
	"<a href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/login__;!!LgsMHu29VFSF66Dmwrc!1Ep3NvTQrOOdObFrN8KadUZfW7oaoZA2_MHvexd1Yk6RKUrW6gHWVtpZWqMkrQzEJnEIn8GE5eirqb4C7_y2sJin$\" target=\"_blank\" style=\"text-decoration: none; border: none;\"> "+
	"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/MTEfooter.png\" alt=\"Mi Telcel Empresas\"/> "+
	"</a></td></tr></table></td></tr></table></td></tr><tr><td valign=\"middle\" style=\"padding: 1px 44px;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr> "+
	"<td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 26px; font-weight: 600; text-align: center; color: #4a4a4a; padding: 50px 6px 20px 6px;\">¡Hola!</td></tr><tr> "+
	"<td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 16px; color: #4a4a4a; padding: 0 6px 40px 6px;\">Descarga el documento adjunto para conocer el detalle de los equipos ingresados a Servicio T&eacute;cnico.</td> "+
	"</tr><tr><td><table align=\"center\" style=\"width: 120px; height: 120px;\"><tr><td style=\"text-align: center; background-color: #f4f8fd; height: 120px\"> "+
	"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/icon_adjunto_mail.png\" alt=\"\"/> "+
	"</td></tr></table></td></tr><tr> "+
	"<td style=\"font-family:Arial,Helvetica,sans-serif;font-size: 16px; color: #4a4a4a; padding: 40px 6px 40px 6px;\">Si deseas saber el diagn&oacute;stico de tus equipos, ingresa a <a style=\"text-decoration: none; color: #4a4a4a\" href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/servicio-tecnico__;!!LgsMHu29VFSF66Dmwrc!1Ep3NvTQrOOdObFrN8KadUZfW7oaoZA2_MHvexd1Yk6RKUrW6gHWVtpZWqMkrQzEJnEIn8GE5eirqb4C7-5VsDAk$\"><strong>Consulta Servicio T&eacute;cnico</strong></a>.</td> "+
	"</tr></table><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr><td></td></tr></table> "+
	"<table style=\"border-collapse:collapse; border-spacing:0; width: 100%;\"><tr><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width: 101px;\" align=\"center\"> "+
	"<tr><td><a href=\"https://urldefense.com/v3/__https://empresas.mitelcel.com/login__;!!LgsMHu29VFSF66Dmwrc!1Ep3NvTQrOOdObFrN8KadUZfW7oaoZA2_MHvexd1Yk6RKUrW6gHWVtpZWqMkrQzEJnEIn8GE5eirqb4C7_y2sJin$\" target=\"_blank\" style=\"outline:0;text-decoration:none;\"> "+
	"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/MTEfooter.png\" alt=\"Mi Telcel Empresas\"> "+
	"</a></td></tr></table></td><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:70px\" align=\"center\"><tr><td> "+
	"<a href=\"https://www.telcel.com/empresas\" target=\"_blank\" style=\"max-width:101px;outline:0;text-decoration:none;\"> "+
	"<img style=\"-ms-interpolation-mode:bicubic;clear:both; outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/TelcelEmpresasFooter.png\" alt=\"Telcel Empresas\"> "+
	"</a></td></tr></table></td><td style=\"padding: 30px 0px;\"><table style=\"border-collapse:collapse; border-spacing:0; width:81px\" align=\"center\"><tr><td> "+
	"<a href=\"https://www.telcel.com/\" target=\"_blank\" style=\"max-width:101px;outline:0;text-decoration:none;\"> "+
	"<img style=\"-ms-interpolation-mode:bicubic;clear:both;outline:0;text-decoration:none; max-width: 100%; width: 100%;\" src=\"http://img1.telcel.com/mitelcel/empresas/mailings/images/Telcel.png\" alt=\"Telcel\"> "+
	"</a></td></tr></table></td></tr></table></td></tr><tr><td style=\"background-color: #f8f8f8!important; padding: 30px 50px; color:#4a4a4a; font-size:12px; font-weight:400; line-height:1.3;\" bgcolor=\"#f8f8f8\"> "+
	"<table><tr><td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px;\">Radiom&oacute;vil Dipsa S.A. de C.V. est&aacute; comprometido con la protecci&oacute;n de tus datos personales al ser responsable de su uso, manejo y confidencialidad. <a style=\"font-family:Arial,Helvetica,sans-serif;color:#0754b9; text-decoration:none\" href=\"https://www.telcel.com/aviso-de-privacidad\">Consulta nuestro Aviso de Privacidad.</a></td> "+
	"</tr><tr><td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px;\">Telcel nunca te pedir&aacute; que reveles, verifiques ni compartas tu contrase&ntilde;a o claves de acceso de Mi Telcel Empresas por tel&eacute;fono, SMS, correo electr&oacute;nico ni Redes Sociales. Si recibes por cualquier medio un enlace para actualizar la informaci&oacute;n de tu cuenta sin haberlo solicitado, NO hagas clic en el enlace y haz caso omiso.</td> "+
	"</tr><tr><td><table style=\"border-collapse:collapse; border-spacing:0; width:100%; border-bottom: solid 1px #dbe4f4;\"><tr><td></td></tr></table></td></tr><tr> "+
	"<td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px; padding-bottom: 10px; padding-top: 10px;\">Este correo se genera de forma autom&aacute;tica al realizar algunos movimientos en el portal de Mi Telcel Empresas. No es necesario que respondas el correo.</td> "+
	"</tr><tr><td style=\"font-family:Arial,Helvetica,sans-serif;color:#4a4a4a; font-size:12px;\">&#169; Radiom&oacute;vil Dipsa S.A. de C.V. Todos los derechos reservados.</td> "+
	"</tr></table></td></tr></table></td></tr></table></body></html> ");
	return mensajeCorreoMasivoMTE;
}

}
