package com.telcel.gscrm.dicrm.sertec.ws;
 
import java.io.ByteArrayOutputStream;
import org.apache.axis.Message;
import org.apache.axis.MessageContext;
import org.apache.axis.handlers.BasicHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
 
public class SoapAuditHandler extends BasicHandler {
  private static final Logger log = LogManager.getLogger("SOAP_AUDIT");
 
  @Override
  public void invoke(MessageContext ctx) {
    try {
      Message req = ctx.getRequestMessage();
      if (req != null) {
        log.debug("SOAP REQUEST:\n" + sanitize(toXml(req)));
      }
 
      // Opcional: response
      Message res = ctx.getResponseMessage();
      if (res != null) {
        log.debug("SOAP RESPONSE:\n" + sanitize(toXml(res)));
      }
    } catch (Exception e) {
      log.warn("No pude auditar SOAP", e);
    }
  }
 
  private String toXml(Message msg) throws Exception {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    msg.writeTo(out);
    return out.toString("UTF-8");
  }
 
  private String sanitize(String xml) {
    // Enmascara cosas sensibles (ajusta tags si aplica)
    xml = xml.replaceAll("(?i)(<password>)(.*?)(</password>)", "$1****$3");
    xml = xml.replaceAll("(?i)(<passwd>)(.*?)(</passwd>)", "$1****$3");
 
    // Evita logs gigantes si llegan adjuntos/requests enormes
    int max = 12000;
    return xml.length() > max ? xml.substring(0, max) + "\n...<truncado>..." : xml;
  }
}