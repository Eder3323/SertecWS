package com.telcel.gscrm.dicrm.sertec.negocio;

import java.util.Map;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import java.io.StringReader;

import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImei;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiProxy;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiSoapBindingStub;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatVO;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatosSapVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;

public class InsertarFolio {

    /** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(InsertarFolio.class);
	
    private InsertFolioService insertFolioService = new InsertFolioService();
    private InsertaComentarioService insertaComentarioService = new InsertaComentarioService();
    
    private boolean isRobado = false;
    private FolioVO folioVO = null;
    
    private String folio;
    
    
    private String consultaImei = "";
    
    /**
     * Método que inserta los datos de un folio.
     *
     * @return El nombre del result al que se va a redirigir.
     *
     * @see com.opensymphony.xwork2.ActionSupport#execute()
     */
    public String insertar(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei) || "STOLEN".equalsIgnoreCase(notificationDescrption)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }
            
            if (guiaUPS != null && !"".equals(guiaUPS)) {
            	coment2 = "Se envía equipo con guia :"+guiaUPS;
            }
            
            if (notificationDescrption.equals("MLFUNC")){//GSF_
            	falla = "MLFUNC";
            }
            folioVO = generarFolioVO(Integer.valueOf(Settings.PENDIENTE_REVISION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh );                            
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2 != null && !(coment1+coment2).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("nuevoFolioAction.action");
            setTipo(false);
            setType("AJAX");*/
            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }
        
        /*if(txtNumTel!=null && idRegion!=null && idTipoCte!=null) {
    		txtNumTelHF=txtNumTel;
    		idRegionHF=idRegion;
    		idTipoCteHF=idTipoCte;
    		idPlataformaHF=idPlataforma;
        }
        idMarcaJson=idMarca;
        bndValidateOrUpdate=true;*/
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    
    /**
     * Método que inserta los datos de un folio.
     *
     * @return El nombre del result al que se va a redirigir.
     *
     * @see com.opensymphony.xwork2.ActionSupport#execute()
     */
    public String insertarFolioDesbloqueo(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertarFolioDesbloqueo() de InsertarFolio");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei) || "STOLEN".equalsIgnoreCase(notificationDescrption)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }
            
            if (guiaUPS != null && !"".equals(guiaUPS)) {
            	coment2 = "Se envía equipo con guia :"+guiaUPS;
            }
            
            if (notificationDescrption.equals("MLFUNC")){//GSF_
            	falla = "MLFUNC";
            }
            folioVO = generarFolioVODesbloqueo(Integer.valueOf(Settings.PENDIENTE_REVISION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh );                            
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2 != null && !(coment1+coment2).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("nuevoFolioAction.action");
            setTipo(false);
            setType("AJAX");*/
            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }
        
        /*if(txtNumTel!=null && idRegion!=null && idTipoCte!=null) {
    		txtNumTelHF=txtNumTel;
    		idRegionHF=idRegion;
    		idTipoCteHF=idTipoCte;
    		idPlataformaHF=idPlataforma;
        }
        idMarcaJson=idMarca;
        bndValidateOrUpdate=true;*/
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    
    public String insertarEspecialA(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei) || "STOLEN".equalsIgnoreCase(notificationDescrption)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }
            
            if (guiaUPS != null && !"".equals(guiaUPS)) {
            	coment2 = "Se envía equipo con guia :"+guiaUPS;
            }
            
            folioVO = generarFolioVO(Integer.valueOf(Settings.ESPECIAL_ASURION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, null,null,null, null, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolioEspecialPMT(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2 != null && !(coment1+coment2).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("nuevoFolioAction.action");
            setTipo(false);
            setType("AJAX");*/
            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }
        
        /*if(txtNumTel!=null && idRegion!=null && idTipoCte!=null) {
    		txtNumTelHF=txtNumTel;
    		idRegionHF=idRegion;
    		idTipoCteHF=idTipoCte;
    		idPlataformaHF=idPlataforma;
        }
        idMarcaJson=idMarca;
        bndValidateOrUpdate=true;*/
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    public String insertarTelcelUp(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei) || "STOLEN".equalsIgnoreCase(notificationDescrption)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }
            
            if (guiaUPS != null && !"".equals(guiaUPS)) {
            	coment2 = "Se envía equipo con guia :"+guiaUPS;
            }
            
            folioVO = generarFolioVO(Integer.valueOf(Settings.PENDIENTE_ENTREGA_ST), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, null,null,null, null, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolioTelcelUp(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2 != null && !(coment1+coment2).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);
            /*setMensaje(ge.getMensajeUsuario());
            setUrl("nuevoFolioAction.action");
            setTipo(false);
            setType("AJAX");*/
            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }
        
        /*if(txtNumTel!=null && idRegion!=null && idTipoCte!=null) {
    		txtNumTelHF=txtNumTel;
    		idRegionHF=idRegion;
    		idTipoCteHF=idTipoCte;
    		idPlataformaHF=idPlataforma;
        }
        idMarcaJson=idMarca;
        bndValidateOrUpdate=true;*/
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    private FolioVO generarFolioVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion,String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh)
        	throws ECACException {
        	log.debug("Entrando a generarFolioVO()");

        	/*log.debug("generarFolioVO() - La diferencia horaria con de la oficina con" +
        			"respecto al servidor es :" + ofna.getDiferenciaHoraria());*/

        	FolioVO folioVO = new FolioVO();

        	folioVO.setFolio(folio);

        	// Establecemos la información que obtenemos de la sección de SAP.
        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.
        	folioVO.setEsnImei(datosSap.getEsnImei());
        	folioVO.setCveMarca(datosSap.getCveMarca());
        	folioVO.setCveModelo(datosSap.getCveModelo());
        	if(datosSap.getPlataforma() != null){
        		folioVO.setPlataforma(datosSap.getPlataforma());
        	} else {
        		folioVO.setPlataforma(30);
        	}
        	
        	folioVO.setVendido(datosSap.getVendido());
        	folioVO.setMaterial(datosSap.getMaterial());
        	folioVO.setAlmacen(datosSap.getAlmacen());
        	folioVO.setMaterial9000(datosSap.getMaterial9000());

        	if (datosSap.getFechaFacturacion() != null) {
        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());
        	}  
        	if (datosSap.getFechaActivacionImeiString() != null ){

            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());
        	}
        	

        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());
        	folioVO.setNumFactura(datosSap.getNumFactura());
        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());
        	folioVO.setCveProveedor(datosSap.getCveProveedor());
        	folioVO.setDescProveedor(datosSap.getDescProveedor());

        	// Establecemos la información que obtenemos de la sección de Detalle del Folio
        	folioVO.setTelefono(telefono);

        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){
            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));
            	}    	
            	
        		folioVO.setIdDistribuidor(null);
            	    	
           		folioVO.setIdTipoCliente(Integer.valueOf(31));
            	
            	folioVO.setCliente(cliente);
            	Boolean banderaAlfa = true;
                banderaAlfa = evaluarImei(datosSap.getEsnImei());
                if(banderaAlfa == true){
                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());
                }else{
                	folioVO.setFechaActivacion(null);
                }    	
            	folioVO.setTelCon1(account);
            	folioVO.setTelCon2("");
            	folioVO.setExt1("");
            	folioVO.setExt2("");
            	folioVO.setEmail(email);
            	folioVO.setIccid("");
            	if (falla != null && !"".equals(falla) && !falla.equals("MLFUNC")) {
            		folioVO.setFalla(falla.length() > 252 ? falla.substring(0,252) : falla);
            	} else {
            		if (isRobado){ 
            			folioVO.setFalla("EQUIPO ROBADO CUBIERTO CON PÓLIZA DE PROTECCIÓN MÓVIL TELCEL, ES NECESARIO QUE EL USUARIO PAGUE EL DEDUCIBLE PARA PODER ENTREGAR EL EQUIPO DE REMPLAZO");
            		}else if(falla !=null){
            			if(falla.equals("MLFUNC")){
            				folioVO.setFalla("EQUIPO MLFUNC CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, ES NECESARIO QUE EL USUARIO ENTREGUE EQUIPO MLFUNC Y PAGUE EL DEDUCIBLE PARA PODER ENTREGAR EL EQUIPO DE REMPLAZO");//GSF_
            			}
            			}else { 
            				folioVO.setFalla("EQUIPO DAÑADO CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, ES NECESARIO QUE EL USUARIO ENTREGUE EQUIPO DAÑADO Y PAGUE EL DEDUCIBLE PARA PODER ENTREGAR EL EQUIPO DE REMPLAZO");	
            		}
            	}
            	
            	if (accesorios != null && !"".equals(accesorios)) {
            		folioVO.setAccesorios(accesorios);
            	} else {
            		folioVO.setAccesorios("SOLO HANDSET");
            	}
            	
            	folioVO.setNota("");
            	            	
           		folioVO.setIdAntena(5);
           		folioVO.setIdCarcaza(15);
           		folioVO.setIdDisplay(22);
           		folioVO.setIdTeclado(28);
           		folioVO.setIdCamaraT(501);
           		folioVO.setIdBotonesL(502);
           		folioVO.setIdSensorH(503);
            	
           		if (carcaza != null && !"".equals(carcaza) && display != null && !"".equals(display) && teclado != null && !"".equals(teclado) && antena != null && !"".equals(antena) && camarat != null && !"".equals(camarat) && botonesl != null && !"".equals(botonesl) && sensorh != null && !"".equals(sensorh)) {
           			folioVO.setDescEdoFisico("Carcaza: "+carcaza+", Mica de Display: "+display+", Teclado: "+teclado+", Antena: "+antena+", Camara: "+camarat+", Botones: "+botonesl+", Sensor: "+sensorh);
           		} else {
           			if (isRobado){
           				folioVO.setDescEdoFisico("Carcaza: EQUIPO ROBADO, Mica de Display: EQUIPO ROBADO, Teclado: EQUIPO ROBADO, Antena: EQUIPO ROBADO, Camara Trasera: EQUIPO ROBADO, Botones Laterales: EQUIPO ROBADO, Sensor de Huella: EQUIPO ROBADO");
           			} else if(falla !=null){
            			if(falla.equals("MLFUNC")){
            				folioVO.setDescEdoFisico("Carcaza: EQUIPO MLFUNC, Mica de Display: EQUIPO MLFUNC, Teclado: EQUIPO MLFUNC, Antena: EQUIPO MLFUNC, Camara Trasera: EQUIPO MLFUNC, Botones Laterales: EQUIPO MLFUNC, Sensor de Huella: EQUIPO MLFUNC"); //GSF_
            			}
           			}else{
        				folioVO.setDescEdoFisico("Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");
        			}
           		}
           		
           		
           			if(folioAsurion != null){
               			folioVO.setFolioAsurion(folioAsurion);
               		}
               		if(paymentStatus !=null){
               			folioVO.setPaymentStatus(paymentStatus);
               		}else{
               			folioVO.setPaymentStatus("PENDING");
               		}
               		if(paymentDate != null){
               			folioVO.setPaymentDate(paymentDate);
               		}
               		if(calimid != null){
               			folioVO.setCalimid(calimid);
               		}
           		
           		           		
           		
            	// Establecemos la información que obtenemos del usuario en sesión
            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());
            	folioVO.setCveOficinaDeVentas(ofna.getClave());
            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());
            	folioVO.setRegion(ofna.getRegion());
            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());
            	folioVO.setUsuarioAlta(usuario.getCveUsuario());
            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	log.debug("Saliendo de generarFolioVO()");
        	
        	return folioVO;
        }
    
	private FolioVO generarFolioVODesbloqueo(Integer idEstatusValido, Usuario usuario, OficinaDeVenta ofna,
			DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado,
			String carcaza, String display, String teclado, String antena, String falla, String accesorios,
			String folioAsurion, String paymentStatus, String paymentDate, String calimid, String camarat,
			String botonesl, String sensorh) throws ECACException {
		log.debug("Entrando a generarFolioVODesbloqueo()");

		/*
		 * log.
		 * debug("generarFolioVO() - La diferencia horaria con de la oficina con"
		 * + "respecto al servidor es :" + ofna.getDiferenciaHoraria());
		 */

		FolioVO folioVO = new FolioVO();

		folioVO.setFolio(folio);

		// Establecemos la información que obtenemos de la sección de SAP.
		folioVO.setIdEstatus(idEstatusValido); // Se establece por default la
												// primera vez.
		folioVO.setEsnImei(datosSap.getEsnImei() != null ? datosSap.getEsnImei() : null);
		folioVO.setCveMarca(datosSap.getCveMarca() != null ? datosSap.getCveMarca() : null);
		folioVO.setCveModelo(datosSap.getCveModelo() != null ? datosSap.getCveModelo() : null);
		folioVO.setPlataforma(datosSap.getPlataforma() != null ? datosSap.getPlataforma() : 30);

		// if(datosSap.getPlataforma() != null){
		// folioVO.setPlataforma(datosSap.getPlataforma());
		// } else {
		// folioVO.setPlataforma(30);
		// }

		folioVO.setVendido(datosSap.getVendido() != null ? datosSap.getVendido() : null);
		folioVO.setMaterial(datosSap.getMaterial() != null ? datosSap.getMaterial() : null);
		folioVO.setAlmacen(datosSap.getAlmacen() != null ? datosSap.getAlmacen() : null);
		folioVO.setMaterial9000(datosSap.getMaterial9000() != null ? datosSap.getMaterial9000() : null);

		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion() != null ? datosSap.getFechaFacturacion() : null);

		// if (datosSap.getFechaFacturacion() != null) {
		// folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());
		// }

		folioVO.setFechaActivacionImei(
				datosSap.getFechaActivacionImei() != null ? datosSap.getFechaActivacionImei() : null);

		// if (datosSap.getFechaActivacionImeiString() != null ){
		//
		// folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());
		// }

		folioVO.setEstatusSerie(datosSap.getEstatusSerie() != null ? datosSap.getEstatusSerie() : null);
		folioVO.setNumFactura(datosSap.getNumFactura() != null ? datosSap.getNumFactura() : null);
		log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());
		folioVO.setCveProveedor(datosSap.getCveProveedor() != null ? datosSap.getCveProveedor() : null);
		folioVO.setDescProveedor(datosSap.getDescProveedor() != null ? datosSap.getDescProveedor() : null);

		// Establecemos la información que obtenemos de la sección de Detalle
		// del Folio
		folioVO.setTelefono(telefono);

		if (ofna.getClave() != null || !"".equals(ofna.getClave())) {
			folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1, 2)));
		}

		folioVO.setIdDistribuidor(null);

		folioVO.setIdTipoCliente(Integer.valueOf(31));

		folioVO.setCliente(cliente);
		Boolean banderaAlfa = true;
		banderaAlfa = evaluarImei(datosSap.getEsnImei());
		if (banderaAlfa == true) {
			folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());
		} else {
			folioVO.setFechaActivacion(null);
		}
		folioVO.setTelCon1(account);
		folioVO.setTelCon2("");
		folioVO.setExt1("");
		folioVO.setExt2("");
		folioVO.setEmail(email);
		folioVO.setIccid("");
		if (falla != null && !"".equals(falla)) {
			folioVO.setFalla(falla);
		}

		if (accesorios != null && !"".equals(accesorios)) {
			folioVO.setAccesorios(accesorios);
		} else {
			folioVO.setAccesorios("SOLO HANDSET");
		}

		folioVO.setNota("");

		folioVO.setIdAntena(null);
		folioVO.setIdCarcaza(null);
		folioVO.setIdDisplay(null);
		folioVO.setIdTeclado(null);
		folioVO.setIdCamaraT(null);
		folioVO.setIdBotonesL(null);
		folioVO.setIdSensorH(null);

		if (carcaza != null && !"".equals(carcaza) && display != null && !"".equals(display) && teclado != null
				&& !"".equals(teclado) && antena != null && !"".equals(antena) && camarat != null && !"".equals(camarat)
				&& botonesl != null && !"".equals(botonesl) && sensorh != null && !"".equals(sensorh)) {
			folioVO.setDescEdoFisico(
					"Carcaza: " + carcaza + ", Mica de Display: " + display + ", Teclado: " + teclado + ", Antena: "
							+ antena + ", Camara: " + camarat + ", Botones: " + botonesl + ", Sensor: " + sensorh);
		} else {
			if (isRobado) {
				folioVO.setDescEdoFisico(
						"Carcaza: EQUIPO ROBADO, Mica de Display: EQUIPO ROBADO, Teclado: EQUIPO ROBADO, Antena: EQUIPO ROBADO, Camara Trasera: EQUIPO ROBADO, Botones Laterales: EQUIPO ROBADO, Sensor de Huella: EQUIPO ROBADO");
			} else {
				folioVO.setDescEdoFisico(
						"Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");
			}
		}

		if (folioAsurion != null) {
			folioVO.setFolioAsurion(folioAsurion);
		}
		if (paymentStatus != null) {
			folioVO.setPaymentStatus(paymentStatus);
		} else {
			folioVO.setPaymentStatus("PENDING");
		}
		if (paymentDate != null) {
			folioVO.setPaymentDate(paymentDate);
		}
		if (calimid != null) {
			folioVO.setCalimid(calimid);
		}

		// Establecemos la información que obtenemos del usuario en sesión
		log.debug("generarFolioVODesbloqueo() - setIdCac: " + ofna.getClave());
		folioVO.setCveOficinaDeVentas(ofna.getClave());
		log.debug("generarFolioVODesbloqueo() - setRegion: " + ofna.getRegion());
		folioVO.setRegion(ofna.getRegion());
		log.debug("generarFolioVODesbloqueo() - setUsuarioAlta: " + usuario.getCveUsuario());
		folioVO.setUsuarioAlta(usuario.getCveUsuario());
		// folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
		log.debug("Saliendo de generarFolioVODesbloqueo()");

		return folioVO;
	}
    
    private FolioVO generarFolioBESVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion,String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh)
        	throws ECACException {
        	log.debug("Entrando a generarFolioVO()");

        	/*log.debug("generarFolioVO() - La diferencia horaria con de la oficina con" +
        			"respecto al servidor es :" + ofna.getDiferenciaHoraria());*/

        	FolioVO folioVO = new FolioVO();

        	folioVO.setFolio(folio);

        	// Establecemos la información que obtenemos de la sección de SAP.
        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.
        	folioVO.setEsnImei(datosSap.getEsnImei());
        	folioVO.setCveMarca(datosSap.getCveMarca());
        	folioVO.setCveModelo(datosSap.getCveModelo());
        	if(datosSap.getPlataforma() != null){
        		folioVO.setPlataforma(datosSap.getPlataforma());
        	} else {
        		folioVO.setPlataforma(30);
        	}
        	
        	folioVO.setVendido(datosSap.getVendido());
        	folioVO.setMaterial(datosSap.getMaterial());
        	folioVO.setAlmacen(datosSap.getAlmacen());
        	folioVO.setMaterial9000(datosSap.getMaterial9000());

        	if (datosSap.getFechaFacturacion() != null) {
        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());
        	}  
        	if (datosSap.getFechaActivacionImeiString() != null ){

            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());
        	}
        	

        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());
        	folioVO.setNumFactura(datosSap.getNumFactura());
        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());
        	folioVO.setCveProveedor(datosSap.getCveProveedor());
        	folioVO.setDescProveedor(datosSap.getDescProveedor());

        	// Establecemos la información que obtenemos de la sección de Detalle del Folio
        	folioVO.setTelefono(telefono);

        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){
            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));
            	}    	
            	
        		folioVO.setIdDistribuidor(null);
            	    	
           		folioVO.setIdTipoCliente(Integer.valueOf(31));
            	
            	folioVO.setCliente(cliente);
            	Boolean banderaAlfa = true;
                banderaAlfa = evaluarImei(datosSap.getEsnImei());
                if(banderaAlfa == true){
                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());
                }else{
                	folioVO.setFechaActivacion(null);
                }    	
            	folioVO.setTelCon1(account);
            	folioVO.setTelCon2("");
            	folioVO.setExt1("");
            	folioVO.setExt2("");
            	folioVO.setEmail(email);
            	folioVO.setIccid("");
            	folioVO.setFalla("Ingreso de equipo por trámite de renovación por Telcel Up");	
            	
            	
            	if (accesorios != null && !"".equals(accesorios)) {
            		folioVO.setAccesorios(accesorios);
            	} else {
            		folioVO.setAccesorios("SOLO HANDSET");
            	}
            	
            	folioVO.setNota("");
            	            	
           		folioVO.setIdAntena(5);
           		folioVO.setIdCarcaza(15);
           		folioVO.setIdDisplay(22);
           		folioVO.setIdTeclado(28);
           		folioVO.setIdCamaraT(501);
           		folioVO.setIdBotonesL(502);
           		folioVO.setIdSensorH(503);
            	
           		if (carcaza != null && !"".equals(carcaza) && display != null && !"".equals(display) && teclado != null && !"".equals(teclado) && antena != null && !"".equals(antena) && camarat != null && !"".equals(camarat) && botonesl != null && !"".equals(botonesl) && sensorh != null && !"".equals(sensorh)) {
           			folioVO.setDescEdoFisico("Carcaza: "+carcaza+", Mica de Display: "+display+", Teclado: "+teclado+", Antena: "+antena+", Camara: "+camarat+", Botones: "+botonesl+", Sensor: "+sensorh);
           		} else {
           			if (isRobado){
           				folioVO.setDescEdoFisico("Carcaza: EQUIPO ROBADO, Mica de Display: EQUIPO ROBADO, Teclado: EQUIPO ROBADO, Antena: EQUIPO ROBADO, Camara Trasera: EQUIPO ROBADO, Botones Laterales: EQUIPO ROBADO, Sensor de Huella: EQUIPO ROBADO");
           			} else if(falla !=null){
            			if(falla.equals("MLFUNC")){
            				folioVO.setDescEdoFisico("Carcaza: EQUIPO MLFUNC, Mica de Display: EQUIPO MLFUNC, Teclado: EQUIPO MLFUNC, Antena: EQUIPO MLFUNC, Camara Trasera: EQUIPO MLFUNC, Botones Laterales: EQUIPO MLFUNC, Sensor de Huella: EQUIPO MLFUNC"); //GSF_
            			}
           			}else{
        				folioVO.setDescEdoFisico("Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");
        			}
           		}
           		
           		
           			if(folioAsurion != null){
               			folioVO.setFolioAsurion(folioAsurion);
               		}
               		if(paymentStatus !=null){
               			folioVO.setPaymentStatus(paymentStatus);
               		}else{
               			folioVO.setPaymentStatus("PENDING");
               		}
               		if(paymentDate != null){
               			folioVO.setPaymentDate(paymentDate);
               		}
               		if(calimid != null){
               			folioVO.setCalimid(calimid);
               		}
           		
           		           		
           		
            	// Establecemos la información que obtenemos del usuario en sesión
            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());
            	folioVO.setCveOficinaDeVentas(ofna.getClave());
            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());
            	folioVO.setRegion(ofna.getRegion());
            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());
            	folioVO.setUsuarioAlta(usuario.getCveUsuario());
            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	log.debug("Saliendo de generarFolioVO()");
        	
        	return folioVO;
        }
    
    private FolioVO generaFolioMesasExpVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion,String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh)
        	throws ECACException {
        	log.debug("Entrando a generarFolioVO()");

        	/*log.debug("generarFolioVO() - La diferencia horaria con de la oficina con" +
        			"respecto al servidor es :" + ofna.getDiferenciaHoraria());*/

        	FolioVO folioVO = new FolioVO();

        	folioVO.setFolio(folio);

        	// Establecemos la información que obtenemos de la sección de SAP.
        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.
        	folioVO.setEsnImei(datosSap.getEsnImei());
        	folioVO.setCveMarca(datosSap.getCveMarca());
        	folioVO.setCveModelo(datosSap.getCveModelo());
        	if(datosSap.getPlataforma() != null){
        		folioVO.setPlataforma(datosSap.getPlataforma());
        	} else {
        		folioVO.setPlataforma(30);
        	}
        	
        	folioVO.setVendido(datosSap.getVendido());
        	folioVO.setMaterial(datosSap.getMaterial());
        	folioVO.setAlmacen(datosSap.getAlmacen());
        	folioVO.setMaterial9000(datosSap.getMaterial9000());

        	if (datosSap.getFechaFacturacion() != null) {
        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());
        	}  
        	if (datosSap.getFechaActivacionImeiString() != null ){

            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());
        	}
        	

        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());
        	folioVO.setNumFactura(datosSap.getNumFactura());
        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());
        	folioVO.setCveProveedor(datosSap.getCveProveedor());
        	folioVO.setDescProveedor(datosSap.getDescProveedor());

        	// Establecemos la información que obtenemos de la sección de Detalle del Folio
        	folioVO.setTelefono(telefono);

        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){
            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));
            	}    	
            	
        		folioVO.setIdDistribuidor(null);
            	    	
           		folioVO.setIdTipoCliente(Integer.valueOf(31));
            	
            	folioVO.setCliente(cliente);
            	Boolean banderaAlfa = true;
                banderaAlfa = evaluarImei(datosSap.getEsnImei());
                if(banderaAlfa == true){
                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());
                }else{
                	folioVO.setFechaActivacion(null);
                }    	
            	folioVO.setTelCon1(account);
            	folioVO.setTelCon2("");
            	folioVO.setExt1("");
            	folioVO.setExt2("");
            	folioVO.setEmail(email);
            	folioVO.setIccid("");            	
            	folioVO.setFalla("EQUIPO PROVENIENTE DE MESAS DE EXPERIENCIA");
            	
            	
            	if (accesorios != null && !"".equals(accesorios)) {
            		folioVO.setAccesorios(accesorios);
            	} else {
            		folioVO.setAccesorios("SOLO HANDSET");
            	}
            	
            	folioVO.setNota("");
            	            	
           		folioVO.setIdAntena(5);
           		folioVO.setIdCarcaza(15);
           		folioVO.setIdDisplay(22);
           		folioVO.setIdTeclado(28);
           		folioVO.setIdCamaraT(501);
           		folioVO.setIdBotonesL(502);
           		folioVO.setIdSensorH(503);            	           		
           		folioVO.setDescEdoFisico("Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");           		
           		
           		
           			if(folioAsurion != null){
               			folioVO.setFolioAsurion(folioAsurion);
               		}
               		if(paymentStatus !=null){
               			folioVO.setPaymentStatus(paymentStatus);
               		}else{
               			folioVO.setPaymentStatus("PENDING");
               		}
               		if(paymentDate != null){
               			folioVO.setPaymentDate(paymentDate);
               		}
               		if(calimid != null){
               			folioVO.setCalimid(calimid);
               		}
           		
           		           		
           		
            	// Establecemos la información que obtenemos del usuario en sesión
            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());
            	folioVO.setCveOficinaDeVentas(ofna.getClave());
            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());
            	folioVO.setRegion(ofna.getRegion());
            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());
            	folioVO.setUsuarioAlta(usuario.getCveUsuario());
            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	log.debug("Saliendo de generarFolioVO()");
        	
        	return folioVO;
        }
    
    
    private FolioVO generarFolioTradeInVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion,String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh)
        	throws ECACException {
        	log.debug("Entrando a generarFolioVO()");

        	/*log.debug("generarFolioVO() - La diferencia horaria con de la oficina con" +
        			"respecto al servidor es :" + ofna.getDiferenciaHoraria());*/

        	FolioVO folioVO = new FolioVO();

        	folioVO.setFolio(folio);

        	// Establecemos la información que obtenemos de la sección de SAP.
        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.
        	folioVO.setEsnImei(datosSap.getEsnImei());
        	folioVO.setCveMarca(datosSap.getCveMarca());
        	folioVO.setCveModelo(datosSap.getCveModelo());
        	if(datosSap.getPlataforma() != null){
        		folioVO.setPlataforma(datosSap.getPlataforma());
        	} else {
        		folioVO.setPlataforma(30);
        	}
        	
        	folioVO.setVendido(datosSap.getVendido());
        	folioVO.setMaterial(datosSap.getMaterial());
        	folioVO.setAlmacen(datosSap.getAlmacen());
        	folioVO.setMaterial9000(datosSap.getMaterial9000());

        	if (datosSap.getFechaFacturacion() != null) {
        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());
        	}  
        	if (datosSap.getFechaActivacionImeiString() != null ){

            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());
        	}
        	

        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());
        	folioVO.setNumFactura(datosSap.getNumFactura());
        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());
        	folioVO.setCveProveedor(datosSap.getCveProveedor());
        	folioVO.setDescProveedor(datosSap.getDescProveedor());

        	// Establecemos la información que obtenemos de la sección de Detalle del Folio
        	folioVO.setTelefono(telefono);

        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){
            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));
            	}    	
            	
        		folioVO.setIdDistribuidor(null);
            	    	
           		folioVO.setIdTipoCliente(Integer.valueOf(31));
            	
            	folioVO.setCliente(cliente);
            	Boolean banderaAlfa = true;
                banderaAlfa = evaluarImei(datosSap.getEsnImei());
                if(banderaAlfa == true){
                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());
                }else{
                	folioVO.setFechaActivacion(null);
                }    	
            	folioVO.setTelCon1(account);
            	folioVO.setTelCon2("");
            	folioVO.setExt1("");
            	folioVO.setExt2("");
            	folioVO.setEmail(email);
            	folioVO.setIccid("");            	
            	folioVO.setFalla("EQUIPO INGRESADO POR EL PROGRAMA TRADE IN");
            	
            	
            	if (accesorios != null && !"".equals(accesorios)) {
            		folioVO.setAccesorios(accesorios);
            	} else {
            		folioVO.setAccesorios("SOLO HANDSET");
            	}
            	
            	folioVO.setNota("");
            	            	
           		folioVO.setIdAntena(1);
           		folioVO.setIdCarcaza(10);
           		folioVO.setIdDisplay(17);
           		folioVO.setIdTeclado(24);
           		folioVO.setIdCamaraT(508);
           		folioVO.setIdBotonesL(509);
           		folioVO.setIdSensorH(518);
            	
           		folioVO.setDescEdoFisico("Carcaza: BUENA, Mica de Display: BUENA, Teclado: BUENO, Antena: BUENA, Camara Trasera: BUENA, Botones Laterales: BUENO, Sensor de Huella: BUENO");
           		
           		
           		
           			if(folioAsurion != null){
               			folioVO.setFolioAsurion(folioAsurion);
               		}
               		if(paymentStatus !=null){
               			folioVO.setPaymentStatus(paymentStatus);
               		}else{
               			folioVO.setPaymentStatus("PENDING");
               		}
               		if(paymentDate != null){
               			folioVO.setPaymentDate(paymentDate);
               		}
               		if(calimid != null){
               			folioVO.setCalimid(calimid);
               		}
           		
           		           		
           		
            	// Establecemos la información que obtenemos del usuario en sesión
            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());
            	folioVO.setCveOficinaDeVentas(ofna.getClave());
            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());
            	folioVO.setRegion(ofna.getRegion());
            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());
            	folioVO.setUsuarioAlta(usuario.getCveUsuario());
            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	log.debug("Saliendo de generarFolioVO()");
        	
        	return folioVO;
        }
    
    public Boolean evaluarImei(String txtEsnImei){
    	Boolean prueba = true;    	
    	if(txtEsnImei != null && txtEsnImei.length() > 12){
    		prueba = true;
		}else if (txtEsnImei != null && txtEsnImei.length() <= 12){
			prueba = false;
		}    	     
    	return prueba;   	
    }
    
    public String insertarBES(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
                        
            folioVO = generarFolioBESVO(Integer.valueOf(Settings.PENDIENTE_ENTREGA_ST), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    public String insertarMesasExp(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertarMesasExp() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
                        
            folioVO = generaFolioMesasExpVO(Integer.valueOf(Settings.PENDIENTE_REVISION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    
    public String insertarBESTradeIn(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertarBESTradeIn() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
                        
            folioVO = generarFolioTradeInVO(Integer.valueOf(Settings.PENDIENTE_REVISION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    
    public String insertarBESTradeInDat(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertarBESTradeIn() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
                        
            folioVO = generarFolioTradeInVO(Integer.valueOf(Settings.PENDIENTE_REVISION), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    
    public String insertarBESDat(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        
        try {

        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);

            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }

            String coment1 = "";
            String coment2 = "";
            
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
                        
            folioVO = generarFolioBESVO(Integer.valueOf(Settings.PENDIENTE_ENTREGA_ST), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh);
                
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
                
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
                
            //establecerCatalogos();
            
            log.debug("execute() - Folio a mostrar: " + folio);
            
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
        
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    public String insertarBESDat(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String coment, DatVO datObj) {

        log.debug("Entra a insertarBESDat() de InsertarFolioAction");

        try {
 
        	log.debug("execute() - No encontre un folio en session, lo genero.");

            log.debug("execute() - EMEI " + txtEsnImei);

            String coment1 = "";

            String coment2 = "";

            if ("ROBADO (REPORTE)".equals(consultaImei)) {

            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";

            	isRobado = true;

            }                        

            folioVO = generarFolioBESDatVO(Integer.valueOf(Settings.RECIBIDO_DAT), user, ofna, datosSap, telefono, cliente, account, email, isRobado, datObj.getFolioAsurion());                

            //se llena el objeto datos SAP (de tipo FolioVO)

            folio = (String) insertFolioService.insertarFolioDat(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()), datObj);

            //establecerCatalogos();

            log.debug("execute() - Folio a mostrar: " + folio);

            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {

            	ComentarioVO comentario = new ComentarioVO();

            	comentario.setUsuarioCrea(user.getCveUsuario());

            	StringBuffer txtComentario = new 

            	StringBuffer(coment1+coment2+coment);

            	comentario.setDescripcion(txtComentario.toString());

            	comentario.setFolio(folio);

            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());

            	insertaComentarioService.insertaComentario(comentario);

            }

            // **************************************************************************************** Fin

        }catch (ECACException ge) {

            log.error("execute() - Error al utilizar el Servicio!", ge);            

            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");

            return "execute() - Error al utilizar el Servicio! - "+ge;

        }               

       	log.debug("Sale de insertar() de insertarBESDat con : SUCCESS");

       	return folio;

    }


    private FolioVO generarFolioBESDatVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String folioAsurion)

        	throws ECACException {

        	log.debug("Entrando a generarFolioBESDatVO()");
 
        	FolioVO folioVO = new FolioVO();
 
        	folioVO.setFolio(folio);
 
        	// Establecemos la información que obtenemos de la sección de SAP.

        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.

        	folioVO.setEsnImei(datosSap.getEsnImei());

        	folioVO.setCveMarca(datosSap.getCveMarca());

        	folioVO.setCveModelo(datosSap.getCveModelo());

        	if(datosSap.getPlataforma() != null){

        		folioVO.setPlataforma(datosSap.getPlataforma());

        	} else {

        		folioVO.setPlataforma(30);

        	}

        	folioVO.setVendido(datosSap.getVendido());

        	folioVO.setMaterial(datosSap.getMaterial());

        	folioVO.setAlmacen(datosSap.getAlmacen());

        	folioVO.setMaterial9000(datosSap.getMaterial9000());
 
        	if (datosSap.getFechaFacturacion() != null) {

        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());

        	}  

        	if (datosSap.getFechaActivacionImeiString() != null ){
 
            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());

        	}

 
        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());

        	folioVO.setNumFactura(datosSap.getNumFactura());

        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());

        	folioVO.setCveProveedor(datosSap.getCveProveedor());

        	folioVO.setDescProveedor(datosSap.getDescProveedor());
 
        	// Establecemos la información que obtenemos de la sección de Detalle del Folio

        	folioVO.setTelefono(telefono);
 
        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){

            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));

            	}   

        		folioVO.setCveOficinaDeVentas(ofna.getClave());

        		folioVO.setIdDistribuidor(null);

           		folioVO.setIdTipoCliente(Integer.valueOf(31));

            	folioVO.setCliente(cliente);

            	Boolean banderaAlfa = true;

                banderaAlfa = evaluarImei(datosSap.getEsnImei());

                if(banderaAlfa == true){

                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());

                }else{

                	folioVO.setFechaActivacion(null);

                }    	

            	folioVO.setTelCon1(account);

            	folioVO.setTelCon2("");

            	folioVO.setExt1("");

            	folioVO.setExt2("");

            	folioVO.setEmail(email);

            	folioVO.setIccid("");

            	folioVO.setFalla("Ingreso de equipo por trámite de renovación por Telcel Up");	
 
            	folioVO.setAccesorios("SOLO HANDSET");            

            	folioVO.setNota("");

           		folioVO.setIdAntena(5);

           		folioVO.setIdCarcaza(15);

           		folioVO.setIdDisplay(22);

           		folioVO.setIdTeclado(28);

           		folioVO.setIdCamaraT(501);

           		folioVO.setIdBotonesL(502);

           		folioVO.setIdSensorH(503);


           		if (isRobado){

           			folioVO.setDescEdoFisico("Carcaza: EQUIPO ROBADO, Mica de Display: EQUIPO ROBADO, Teclado: EQUIPO ROBADO, Antena: EQUIPO ROBADO, Camara Trasera: EQUIPO ROBADO, Botones Laterales: EQUIPO ROBADO, Sensor de Huella: EQUIPO ROBADO");

           		}else{

        			folioVO.setDescEdoFisico("Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");

           		}

           		if(folioAsurion != null){

               			folioVO.setFolioAsurion(folioAsurion);

               	}

            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());

            	folioVO.setCveOficinaDeVentas(ofna.getClave());

            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());

            	folioVO.setRegion(ofna.getRegion());

            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());

            	folioVO.setUsuarioAlta(usuario.getCveUsuario());

            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());

            	log.debug("Saliendo de generarFolioVO()");
 
        	

        	return folioVO;

        }
    public String insertarBES(OficinaDeVenta ofna, Usuario user, String txtEsnImei, DatosSapVO datosSap, String telefono, String cliente, String account, String email, String guiaUPS, String notificationDescrption, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion, String paymentStatus, String paymentDate, String calimid, String coment, String camarat, String botonesl, String sensorh, String tt) {
        log.debug("Entra a insertar() de InsertarFolioAction");
        try {
 
        	log.debug("execute() - No encontre un folio en session, lo genero.");
            log.debug("execute() - EMEI " + txtEsnImei);
 
            // Parte correspondiente a la consulta del ICCID e IMEI robados y la insersion de un comentario en la BD a partir del folio
            if (notificationDescrption == null || "".equals(notificationDescrption)) {
            try {
            	ConsultaIccidImeiProxy consultaIccidImeiProxy = new ConsultaIccidImeiProxy();
            	consultaIccidImeiProxy.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
               	ConsultaIccidImei interfaz = consultaIccidImeiProxy.getConsultaIccidImei();
            	((ConsultaIccidImeiSoapBindingStub)interfaz).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
            	// Imei de pruebas "010093301617265" txtEsnImei
            	String consultaImei_xml = consultaIccidImeiProxy.getEstatusIMEI(txtEsnImei);
             	DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
             	DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
             	Document doc = docBuilder.parse(new InputSource(new StringReader(consultaImei_xml)));
             	doc.getDocumentElement().normalize();
             	Element elemento = (Element) doc.getElementsByTagName("ConsultaIMEI").item(0);
             	NodeList ImeiDesc = elemento.getElementsByTagName("descripstatus").item(0).getChildNodes();
             	consultaImei = ImeiDesc.item(0).getNodeValue();
            } catch (Exception e) {
        		if (e.getMessage().indexOf("java.net.SocketTimeoutException") > 0) {
        			consultaImei = "ERROR : Caduco el tiempo de respuesta";	
        		} else {
        			consultaImei = "ERROR : El WS no responde";
                	e.printStackTrace();
                }	
            }
            }
 
            String coment1 = "";
            String coment2 = "";
            if ("ROBADO (REPORTE)".equals(consultaImei)) {
            	coment1 = "El IMEI se encuentra boletinado como ROBADO. ";
            	isRobado = true;
            }                        
            folioVO = generarFolioBESVO(Integer.valueOf(Settings.PENDIENTE_ENTREGA_ST), user, ofna, datosSap, telefono, cliente, account, email, isRobado, carcaza, display, teclado, antena, falla, accesorios, folioAsurion, paymentStatus, paymentDate,calimid, camarat, botonesl, sensorh, tt);
            /*if ("Cliente ALO".equals(txtIsALO))
            	folioVO.setPlataforma(251);*/
            //se llena el objeto datos SAP (de tipo FolioVO)
            folio = (String) insertFolioService.insertarFolio(folioVO,Integer.valueOf(ofna.getDiferenciaHoraria()));
            //establecerCatalogos();
            log.debug("execute() - Folio a mostrar: " + folio);
            if (coment1+coment2+coment != null && !(coment1+coment2+coment).equals("")) {
            	ComentarioVO comentario = new ComentarioVO();
            	comentario.setUsuarioCrea(user.getCveUsuario());
            	StringBuffer txtComentario = new 
            	StringBuffer(coment1+coment2+coment);
            	comentario.setDescripcion(txtComentario.toString());
            	comentario.setFolio(folio);
            	comentario.setDiferenciaHoraria(ofna.getDiferenciaHoraria());
            	insertaComentarioService.insertaComentario(comentario);
            }
            // **************************************************************************************** Fin
        }catch (ECACException ge) {
            log.error("execute() - Error al utilizar el Servicio!", ge);            
            log.debug("Sale de insertar() de InsertarFolioAction con ECACException y result: ERROR");
            return "execute() - Error al utilizar el Servicio! - "+ge;
        }               
       	log.debug("Sale de insertar() de InsertarFolioAction con : SUCCESS");
       	return folio;
    }
    private FolioVO generarFolioBESVO(Integer idEstatusValido,Usuario usuario,OficinaDeVenta ofna, DatosSapVO datosSap, String telefono, String cliente, String account, String email, boolean isRobado, String carcaza, String display, String teclado, String antena, String falla, String accesorios, String folioAsurion,String paymentStatus, String paymentDate, String calimid, String camarat, String botonesl, String sensorh, String tt)

        	throws ECACException {

        	log.debug("Entrando a generarFolioVO()");
 
        	/*log.debug("generarFolioVO() - La diferencia horaria con de la oficina con" +

        			"respecto al servidor es :" + ofna.getDiferenciaHoraria());*/
 
        	FolioVO folioVO = new FolioVO();
 
        	folioVO.setFolio(folio);
 
        	// Establecemos la información que obtenemos de la sección de SAP.

        	folioVO.setIdEstatus(idEstatusValido); // Se establece por default la primera vez.

        	folioVO.setEsnImei(datosSap.getEsnImei());

        	folioVO.setCveMarca(datosSap.getCveMarca());

        	folioVO.setCveModelo(datosSap.getCveModelo());

        	if(datosSap.getPlataforma() != null){

        		folioVO.setPlataforma(datosSap.getPlataforma());

        	} else {

        		folioVO.setPlataforma(30);

        	}

        	folioVO.setVendido(datosSap.getVendido());

        	folioVO.setMaterial(datosSap.getMaterial());

        	folioVO.setAlmacen(datosSap.getAlmacen());

        	folioVO.setMaterial9000(datosSap.getMaterial9000());
 
        	if (datosSap.getFechaFacturacion() != null) {

        		folioVO.setFechaFacturacion(datosSap.getFechaFacturacion());

        	}  

        	if (datosSap.getFechaActivacionImeiString() != null ){
 
            	folioVO.setFechaActivacionImei(datosSap.getFechaActivacionImei());

        	}

 
        	folioVO.setEstatusSerie(datosSap.getEstatusSerie());

        	folioVO.setNumFactura(datosSap.getNumFactura());

        	log.debug("generarFolioVO() - idProveedor: " + datosSap.getCveProveedor());

        	folioVO.setCveProveedor(datosSap.getCveProveedor());

        	folioVO.setDescProveedor(datosSap.getDescProveedor());
 
        	// Establecemos la información que obtenemos de la sección de Detalle del Folio

        	folioVO.setTelefono(telefono);
 
        		if(ofna.getClave() != null || !"".equals(ofna.getClave())){

            		folioVO.setRegionTel(Integer.valueOf(ofna.getClave().substring(1,2)));

            	}    	

        		folioVO.setIdDistribuidor(null);

           		folioVO.setIdTipoCliente(Integer.valueOf(31));

            	folioVO.setCliente(cliente);

            	Boolean banderaAlfa = true;

                banderaAlfa = evaluarImei(datosSap.getEsnImei());

                if(banderaAlfa == true){

                	folioVO.setFechaActivacion(datosSap.getFechaActivacionImei());

                }else{

                	folioVO.setFechaActivacion(null);

                }    	

            	folioVO.setTelCon1(account);

            	folioVO.setTelCon2("");

            	folioVO.setExt1("");

            	folioVO.setExt2("");

            	folioVO.setEmail(email);

            	folioVO.setIccid("");

            	folioVO.setFalla("Ingreso de equipo por trámite de renovación por Telcel Up");	

            	if(tt != null && !"".equals(tt)){

            		folioVO.setFolioTT(tt);

            	}else{

            		folioVO.setFolioTT(null);

            	}


            	if (accesorios != null && !"".equals(accesorios)) {

            		folioVO.setAccesorios(accesorios);

            	} else {

            		folioVO.setAccesorios("SOLO HANDSET");

            	}

            	folioVO.setNota("");

           		folioVO.setIdAntena(5);

           		folioVO.setIdCarcaza(15);

           		folioVO.setIdDisplay(22);

           		folioVO.setIdTeclado(28);

           		folioVO.setIdCamaraT(501);

           		folioVO.setIdBotonesL(502);

           		folioVO.setIdSensorH(503);

           		if (carcaza != null && !"".equals(carcaza) && display != null && !"".equals(display) && teclado != null && !"".equals(teclado) && antena != null && !"".equals(antena) && camarat != null && !"".equals(camarat) && botonesl != null && !"".equals(botonesl) && sensorh != null && !"".equals(sensorh)) {

           			folioVO.setDescEdoFisico("Carcaza: "+carcaza+", Mica de Display: "+display+", Teclado: "+teclado+", Antena: "+antena+", Camara: "+camarat+", Botones: "+botonesl+", Sensor: "+sensorh);

           		} else {

           			if (isRobado){

           				folioVO.setDescEdoFisico("Carcaza: EQUIPO ROBADO, Mica de Display: EQUIPO ROBADO, Teclado: EQUIPO ROBADO, Antena: EQUIPO ROBADO, Camara Trasera: EQUIPO ROBADO, Botones Laterales: EQUIPO ROBADO, Sensor de Huella: EQUIPO ROBADO");

           			} else if(falla !=null){

            			if(falla.equals("MLFUNC")){

            				folioVO.setDescEdoFisico("Carcaza: EQUIPO MLFUNC, Mica de Display: EQUIPO MLFUNC, Teclado: EQUIPO MLFUNC, Antena: EQUIPO MLFUNC, Camara Trasera: EQUIPO MLFUNC, Botones Laterales: EQUIPO MLFUNC, Sensor de Huella: EQUIPO MLFUNC"); //GSF_

            			}

           			}else{

        				folioVO.setDescEdoFisico("Carcaza: EQUIPO DAÑADO, Mica de Display: EQUIPO DAÑADO, Teclado: EQUIPO DAÑADO, Antena: EQUIPO DAÑADO, Camara Trasera: EQUIPO DAÑADO, Botones Laterales: EQUIPO DAÑADO, Sensor de Huella: EQUIPO DAÑADO");

        			}

           		}


           			if(folioAsurion != null){

               			folioVO.setFolioAsurion(folioAsurion);

               		}

               		if(paymentStatus !=null){

               			folioVO.setPaymentStatus(paymentStatus);

               		}else{

               			folioVO.setPaymentStatus("PENDING");

               		}

               		if(paymentDate != null){

               			folioVO.setPaymentDate(paymentDate);

               		}

               		if(calimid != null){

               			folioVO.setCalimid(calimid);

               		}


            	// Establecemos la información que obtenemos del usuario en sesión

            	log.debug("generarFolioVO() - setIdCac: " + ofna.getClave());

            	folioVO.setCveOficinaDeVentas(ofna.getClave());

            	log.debug("generarFolioVO() - setRegion: " + ofna.getRegion());

            	folioVO.setRegion(ofna.getRegion());

            	log.debug("generarFolioVO() - setUsuarioAlta: " + usuario.getCveUsuario());

            	folioVO.setUsuarioAlta(usuario.getCveUsuario());

            	//folioVO.setDiferenciaHoraria(ofna.getDiferenciaHoraria());

            	log.debug("Saliendo de generarFolioVO()");

        	return folioVO;

        }
 

	public boolean isRobado() {
		return isRobado;
	}

	public void setRobado(boolean isRobado) {
		this.isRobado = isRobado;
	}

	public FolioVO getFolioVO() {
		return folioVO;
	}

	public void setFolioVO(FolioVO folioVO) {
		this.folioVO = folioVO;
	}
    
}
