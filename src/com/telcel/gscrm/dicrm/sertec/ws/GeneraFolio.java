package com.telcel.gscrm.dicrm.sertec.ws;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.negocio.ActualizarEstatusFolio;
import com.telcel.gscrm.dicrm.sertec.negocio.BuscarFolios;
import com.telcel.gscrm.dicrm.sertec.negocio.CambiosIMEI;
import com.telcel.gscrm.dicrm.sertec.negocio.ConsultaComentarioFolioService;
import com.telcel.gscrm.dicrm.sertec.negocio.ConsultaDetalleService;
import com.telcel.gscrm.dicrm.sertec.negocio.ConsultaFolioService;
import com.telcel.gscrm.dicrm.sertec.negocio.ConsultaSIAP;
import com.telcel.gscrm.dicrm.sertec.negocio.DatosSapService;
import com.telcel.gscrm.dicrm.sertec.negocio.InsertaComentarioFolioService;
import com.telcel.gscrm.dicrm.sertec.negocio.InsertaComentarioService;
import com.telcel.gscrm.dicrm.sertec.negocio.InsertarFolio;
import com.telcel.gscrm.dicrm.sertec.negocio.SiapService;
import com.telcel.gscrm.dicrm.sertec.negocio.SolicitarEquipoaST;
import com.telcel.gscrm.dicrm.sertec.negocio.TelcelUpPrepagoService;
import com.telcel.gscrm.dicrm.sertec.negocio.UsrXMLService;
import com.telcel.gscrm.dicrm.sertec.negocio.ValidarGarantia;
import com.telcel.gscrm.dicrm.sertec.util.EnviaMensajes;
import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import java.security.SecureRandom;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.util.Util;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioFolio;
import com.telcel.gscrm.dicrm.sertec.vo.ComentarioVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatosSapVO;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;
import com.telcel.gscrm.dicrm.sertec.vo.CatalogoMarcas;
import com.telcel.gscrm.dicrm.sertec.vo.FolioMTE;
import com.telcel.gscrm.dicrm.sertec.vo.FolioSmart;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.HistoricoEstatusVO;
import com.telcel.gscrm.dicrm.sertec.vo.Marca;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.SiapVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpClienteVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpSiniestrosVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLMarcasVO;

import com.telcel.gscrm.dicrm.sertec.vo.Usuario;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImei;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiProxy;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiSoapBindingStub;

import com.telcel.gscrm.dicrm.sertec.negocio.PreFolioDesbloqueo;
import com.telcel.gscrm.dicrm.sertec.vo.PreFolioDesbloqueoVO;

import com.telcel.gscrm.dicrm.sertec.vo.ReqResSertecWSVO;
import com.telcel.gscrm.dicrm.sertec.negocio.ReqResSertecWSService;

public class GeneraFolio {

	private static final SecureRandom SECURE_RANDOM = new SecureRandom();
	private Logger log = LogManager.getLogger(this.getClass());    
    private ValidarGarantia validarGarantia = new ValidarGarantia();
    private InsertarFolio insertarFolio = new InsertarFolio();
    private ActualizarEstatusFolio actualizarEstatusFolio = new ActualizarEstatusFolio();
    private UsrXMLService usrXMLService = new UsrXMLService();
    private SolicitarEquipoaST solicitarEquipoaST = new SolicitarEquipoaST();
    
    private BuscarFolios buscarFolios = new BuscarFolios();
    
    private DatosSapService datosSapService = new DatosSapService();
    
    private ConsultaDetalleService consultaDetalleService = new ConsultaDetalleService();
    
    private TelcelUpPrepagoService telcelUpPrepagoService = new TelcelUpPrepagoService();
    
    private ConsultaFolioService consultaFolioService = new ConsultaFolioService();
    
    private SiapService siapService = new SiapService();
    
    private CambiosIMEI cambiosIMEI = new CambiosIMEI();
    
    private ConsultaSIAP siap = new ConsultaSIAP();
    
    private String usuarioCrea = "VIBSTAD";
    
    private InsertaComentarioService insertaComentarioService = new InsertaComentarioService();
    
    private ReqResSertecWSVO reqResSertecWSVO = new ReqResSertecWSVO();
    private ReqResSertecWSService reqResSertecWSService = new ReqResSertecWSService();
    
    /**
     * Descripcion de errores
     */
	String errorIP0[] = {"01","Error la IP del servidor no tiene el formato correcto."};
	String errorIP[] = {"02","Error la IP no tiene acceso."};
	String errorSAP[] = {"03","Error Contingencia SAP activada."};
	String errorIn[] = {"04","Se genero folio con estatus Pendiente a Revisión; se debe mover a PMT manualmente."};
	String errorFo[] = {"05","Error existen folios sin cerrar en Sertec para esta serie IMEI."};
	String errorDat[] = {"06","Error existen parametros enviados sin información o incompletos."};
	String errorDanio[] = {"07","Tipo de Siniestro Invalido"};
	String errorNoF[] = {"08","Error no se pudo generar folio, favor de contactar al Administrador."};
	String errorSol[] = {"09","Error no se logro solicitar el equipo, favor de intentarlo directamente en Sertec."};
	String errorMov[] = {"10","Error El estatus al que se quiere avanzar el folio ya no es valido, favor de intentarlo directamente en Sertec."};
	String errorEmpty[] = {"11","Error no se encontro el folio indicado, verifique que sea correcto."};
	String errorBusq[] = {"12","Error no se logro realizar la busqueda del folio, favor de intentarlo directamente en Sertec."};
	String errorEst[] = {"13","Error el folio no se encuentra en un estatus valido para Entregarlo al Cliente."};
	String errorBusq2[] = {"14","Error no se logro realizar la busqueda de las oficinas, favor de intentarlo nuevamente."};
	String errorEmpty2[] = {"15","Error no se encontraron oficinas con la región dada, verifique que sea correcta."};
	String errorOficina[] = {"16","Error la oficina de ventas no es valida."};
	String errorTel[] = {"17","Error el número de telefono no es valido."};
	String errorCancelar[] = {"18","Error no se logro cancelar el folio. El estatus al que se quiere avanzar el folio ya no es valido, favor de intentarlo directamente en Sertec."};
	String errorImei[] = {"19","Error la serie IMEI no es correcta o no cumple con el digito verificador."};
	String errorRobado[] = {"20","Error la serie IMEI esta reportada como robada."};
	String errorUser[] = {"21","Error el usuario no tiene privilegios suficientes para cancelar este folio."};
	String errorMovimiento[] = {"22","Error no se logro avanzar el folio. El estatus al que se quiere avanzar el folio ya no es valido, favor de intentarlo directamente en Sertec."};
	String errorImeiNew[] = {"23","Error existen folios sin cerrar en Sertec para esta serie de IMEI original y de reemplazo"};
	String exito[] = {"00","Success"};	
	String errorFolio[] ={"23","Error longitud incorrecta de folio."};
	String errorFolioVacio[] ={"24","Error el folio ingresado no contiene información."};
	String errorEsnImei[] ={"25","Error longitud incorrecta de IMEI."};
	String errorEsnImeiVacio[] ={"26","Error el IMEI ingresado no contiene información."};
	String errorFechaInicialVacia[] ={"27","Error la fecha inicial no puede ir vacía."};
	String errorFechaFinalVacia[] ={"28","Error la fecha final no puede ir vacía."};
	String errorFechasVacias[] ={"29","Error las fechas están vacías."};
	String errorFormatoFechaInicial[] ={"30","Error el formato de la fecha incial es incorrecto, tiene que ser del tipo DD/MM/YYYY."};
	String errorFormatoFechaFinal[] ={"31","Error el formato de la fecha final es incorrecto, tiene que ser del tipo DD/MM/YYYY."};
	String errorFormatoFechas[] ={"32","Error el formato de la fecha inicial y la fecha final es incorrecto, tienen que ser del tipo DD/MM/YYYY."};
	String noDatos[] ={"33","No hay datos por mostrar."};
	String errorDatosEnviados[] ={"34","Error verifica que los datos ingresados, sean correctos."};
	String errorFolioSmart[] ={"35","Error, tienes que ingresar un Imei."};
	String errorIdEstatusInvalido[] ={"36","Error, ID de estatus no válido."};
	String errorDatos[] ={"37","Error, no puede haber campos vacíos."};
	String errorClave[] ={"38","Error, clave no válida."};
	String usuarioInactivo[] ={"39","El usuario no existe o está inactivo."};
	String errorDatosVaciosComentarioFolio[] = {"40","Error verifica que todos los datos este llenos."};
	String errorInsertarComentarioFolio[] = {"41","Error al insertar los valores en la tabla de COMENTARIOSFOLIO."};
	String errorImeiVacio[] ={"42","Error, tienes que ingresar un Imei."};	
	String TUPrepago[] = {"43","ERROR: El usuario no es candidato a contratacion de Telcel Up Prepago:","RECHAZO: El estatus del IMEI no es ACTIVO: ","RECHAZO: Fuera del periodo de 30 días. Expiró el día: ","RECHAZO: El equipo ya recibió Servicio Técnico antes de hoy. Folios encontrados: ","PENDIENTE: El equipo necesita un folio SERTEC del día de hoy","RECHAZO: SERTEC no aprobó TelcelUp para el equipo. DIAGNÓSTICO: ", "PENDIENTE: El folio SERTEC aún no ha recibido seguimiento TelcelUp Prepago", "AUTORIZADO: El cliente es candidato a TelcelUpPrepago"};
	String errorXMLusr[] = {"44","ERROR: El usuario no existe, favor de reportarlo a crm.integracion@mail.telcel.com"};
	String errorXMLdatos[] = {"45","ERROR: No existen registros"};
	String usuarioInvoca[] = {"46", "USUARIO QUE INVOCA NO EXISTE"};
	String errorNuevoImei1[] = {"47", "ERROR: El folio ya tiene un nuevo IMEI asignado.", "NUEVOESIMEI: "};
	String errorNuevoPreFolio[] = {"48", "Favor de volver a intentar más tarde. Si el problema persiste, contactar al Administrador."};
	String prefolioAsignado[] = {"49", "El IMEI ya tiene un prefolio asignado."};
	String ingresarTypeFolio[] = {"50", "Se requiere ingresar typeFolioSertec."};
	String ingresarTypeFolioCorrecto[] = {"51", "El valor de typeFolioSertec es incorrecto."};
	String errorIP1[] = {"52","El formato de la IP es incorrecto."};
	String usuarioNoValido[] = {"53","El usuario no es valido."};
	String errorImeiNoValido[] = {"54","IMEI no valido."};
	String ingresarDatos[] ={"55","Es necesario ingresar todos los campos."};
	
	String request;
	
	
	
	/**
	 * Método exclusivo de Asurion para Creación de Folios
	 *
	 * @return
	 * @throws ECACException 
	 */
	public String creaFolioSertec(Integer typeFolioSertec, String ipServer, String account, String accountHolderName,
			String email, String mobileDeviceNumber, String originalAssetIMEI, String notificationType,
			String notificationDescrption, String clientProductSKU, String replacedAssetIMEI, String store,
			Double transactionAmount, String replacedAssetICCID, String manufacture, String model, String guiaUPS,
			String claimid, String folioAsurion, String paymentStatus, String paymentDate) throws ECACException {

		log.debug("Entra a metodo creaFolioSertec()");
		
		request = (String.format(
				  "Request creaFolioSertec => {typeFolioSertec:%s, ipServer:'%s', account:'%s', accountHolderName:'%s',email:%s, mobileDeviceNumber:'%s', originalAssetIMEI:'%s', notificationType:'%s',"
				  + "notificationDescrption:%s, clientProductSKU:'%s', replacedAssetIMEI:'%s', store:'%s',transactionAmount:%s, replacedAssetICCID:'%s', manufacture:'%s', model:'%s',guiaUPS:%s, "
				  + "claimid:'%s', folioAsurion:'%s', paymentStatus:'%s', paymentDate:'%s'}",
				  typeFolioSertec, ipServer, account, accountHolderName, email, mobileDeviceNumber, originalAssetIMEI, notificationType, notificationDescrption, clientProductSKU, replacedAssetIMEI, 
				  store, transactionAmount, replacedAssetICCID, manufacture, model, guiaUPS, claimid, folioAsurion, paymentStatus,paymentDate
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("creaFolioSertec");
		reqResSertecWSVO.setRequest(request);


		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoDanio = false;
		boolean imeiCorrecto = false;
		String imeiVirtual;
		String isVirtual = "0";
		boolean cerrarFolio = false;
		String originalStore = "";

		String resp = "";

		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 1 && (ipServer != null && !"".equals(ipServer))
				&& (accountHolderName != null && !"".equals(accountHolderName)) &&
				// (mobileDeviceNumber != null &&
				// !"".equals(mobileDeviceNumber)) &&
				(originalAssetIMEI != null && !"".equals(originalAssetIMEI))
				&& (notificationDescrption != null && !"".equals(notificationDescrption))
				&& (replacedAssetIMEI != null && !"".equals(replacedAssetIMEI)) && (store != null && !"".equals(store))
				&& (manufacture != null && !"".equals(manufacture))
				&& (accountHolderName != null && !"Automation Test".equals(accountHolderName))
				&& (model != null && !"".equals(model))
				&& (transactionAmount != null && transactionAmount.toString().contains("."))) {
			datosCorrectos = true;
			if ("STOLEN".equalsIgnoreCase(notificationDescrption) || "DAMAGE".equalsIgnoreCase(notificationDescrption)
					|| "MLFUNC".equalsIgnoreCase(notificationDescrption) // GSF_290717
					|| "NONTECH".equalsIgnoreCase(notificationDescrption) // NBR_040718
					|| "PickupOnly".equalsIgnoreCase(notificationDescrption)) { // NBR_24.04.2023
				tipoDanio = true;
			}
		}
		originalStore = store;
		if ("0000".equals(store)) {
			cerrarFolio = true;

			String[] stores = {
					"M101","M101","M201","M301","M401",
					"M501","M601","M701","M801","M901"
			};

			store = stores[SECURE_RANDOM.nextInt(stores.length)];
		}

		if (verificador(originalAssetIMEI)) {
			imeiCorrecto = true;
		}

		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
			for (int i = 0; i < ipsValidas.length; i++) {
				if (ipServer.equals(ipsValidas[i].toString())) {
					ipCorrecta = true;
					usuarioCrea = "ASURWEB";
				} else {
					resp = respuesta(errorIP[0], errorIP[1], originalAssetIMEI, null);
				}
			}
		} else {
			resp = respuesta(errorIP0[0], errorIP0[1], originalAssetIMEI, null);
		}

		if (!datosCorrectos) {
			resp = respuesta(errorDat[0], errorDat[1], originalAssetIMEI, null);
		} else if (!tipoDanio) {
			resp = respuesta(errorDanio[0], errorDanio[1], originalAssetIMEI, null);
		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0], errorImei[1], originalAssetIMEI, null);
		}

		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoDanio && imeiCorrecto) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP)
					&& !Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0" + store.substring(1, 2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario(usuarioCrea);
				String respuestaValida = validarGarantia.consultarEsnImei(ofna, usuario, originalAssetIMEI);
				String creaFolio = "success";
				if ("success".equals(respuestaValida) || "estatusA".equals(respuestaValida)
						|| "telcelUp".equals(respuestaValida)) {
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						// creaFolio =
						// actualizarEstatusFolio.cancelarFolioASURION(ofna,
						// usuario, originalAssetIMEI,replacedAssetIMEI);
						resp = respuesta(errorFo[0], errorFo[1], originalAssetIMEI, null);
					} else {
						if ("success".equals(creaFolio)) {
							DatosSapVO datosSap = validarGarantia.getDatosSap();
							datosSap.setEsnImei(originalAssetIMEI);
							isVirtual = "0";
							// Se procede a guardar el folio con estatus
							// pendiente a revision
							String folio = insertarFolio.insertar(ofna, usuario, originalAssetIMEI, datosSap,
									mobileDeviceNumber, accountHolderName, account, email, guiaUPS,
									notificationDescrption, null, null, null, null, null, null, folioAsurion,
									paymentStatus, paymentDate, claimid, null, null, null);
							// Se arman los textos de Comentarios
							String comentario = "";
							if (insertarFolio.isRobado() || notificationDescrption.equals("STOLEN"))
								comentario = "EQUIPO ROBADO, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, SE ENVIA EQ DE REMPLAZO IMEI "
										+ replacedAssetIMEI + " " + manufacture + " y " + model
										+ ", EL USUARIO DEBE PAGAR EL DEDUCIBLE DE " + transactionAmount + " PESOS";
							else if (notificationDescrption.equals("MLFUNC"))
								comentario = "EQUIPO MLFUNC, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, SE ENVIA EQ DE REMPLAZO IMEI "
										+ replacedAssetIMEI + " " + manufacture + " y " + model
										+ ", EL USUARIO DEBE ENTREGAR EL EQUIPO MLFUNC Y PAGAR EL DEDUCIBLE DE "
										+ transactionAmount + " PESOS"; // GSF_
							else if (notificationDescrption.equals("NONTECH"))
								comentario = "EQUIPO NO SATISFACE AL CLIENTE, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, SE ENVIA EQ DE REMPLAZO IMEI "
										+ replacedAssetIMEI + " " + manufacture + " y " + model
										+ ", EL USUARIO DEBE ENTREGAR EL EQUIPO Y NO PAGA DEDUCIBLE "; // NBR_020718
							else if (notificationDescrption.equals("PickupOnly"))
								comentario = "EQUIPO REEMPLAZADO POR REPARACION, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, SE ENVIA EQ DE REEMPLAZO IMEI "
										+ replacedAssetIMEI + " " + manufacture + " y " + model
										+ ", USUARIO DEBE PAGAR EL DEDUCIBLE DE  " + transactionAmount
										+ " PESOS, NO TIENE QUE ENTREGAR EQUIPO DAÑADO"; // NBR_25.04.2023
							else
								comentario = "EQUIPO DAÑADO, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, SE ENVIA EQ DE REMPLAZO IMEI "
										+ replacedAssetIMEI + " " + manufacture + " y " + model
										+ ", EL USUARIO DEBE ENTREGAR EL EQUIPO DAÑADO Y PAGAR EL DEDUCIBLE DE "
										+ transactionAmount + " PESOS";
							// Se procede a mover el estatus del folio a PMT
							if ("success".equals(actualizarEstatusFolio.actualizarEstatus(usuario, ofna,
									insertarFolio.getFolioVO(), comentario, insertarFolio.isRobado(), comentario,
									replacedAssetIMEI, Settings.PENDIENTE_RECIBIR_PMT, isVirtual))) {
								resp = respuesta(exito[0], exito[1], originalAssetIMEI, folio);
								if (folio != null) {
									cambiosIMEI.actualizaIMEI(insertarFolio.getFolioVO().getMaterial(), folio,
											originalAssetIMEI, replacedAssetIMEI, mobileDeviceNumber, store,
											manufacture, model, isVirtual);
								}
								if (originalStore.equals("0000")) {
									comentario = "FOLIO CREADO PARA HISTORICO. EL EQUIPO FUE ENTREGADO A DOMICILIO. ";
									actualizarEstatusFolio.actualizarEstatus(usuario, ofna, insertarFolio.getFolioVO(),
											comentario, insertarFolio.isRobado(), comentario, replacedAssetIMEI,
											Settings.ENTREGADO_CLIENTE, isVirtual);
								}
							} else
								resp = respuesta(errorIn[0], errorIn[1], originalAssetIMEI, null);
						} else {
							resp = respuesta(errorImeiNew[0], errorImeiNew[1], originalAssetIMEI, null);
						}
					}
				}
			} else {
				resp = respuesta(errorSAP[0], errorSAP[1], originalAssetIMEI, null);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp.toString()]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo creaFolioSertec()");

		return resp;
	}
	
	@SuppressWarnings("unused")
	public String creaFolioSertecDesbloqueo(
			Integer typeFolioSertec,
			String ipServer,
			String accountHolderName,
			String email,
			String mobileDeviceNumber,
			String imei,
			String notificationDescrption,
			String clientProductSKU,
			String store,
			String manufacture,
			String model) throws ECACException{
		
		log.debug("Entra a metodo creaFolioSertecDesbloqueo()");
		request = (String.format(
				  "Request creaFolioSertecDesbloqueo => {typeFolioSertec:%s, ipServer:'%s', accountHolderName:'%s', email:'%s', mobileDeviceNumber:'%s', imei:'%s', notificationDescrption:'%s',"
				  + " clientProductSKU:'%s', store:'%s', manufacture:'%s', model:'%s'}",
				  typeFolioSertec, ipServer, accountHolderName,  email, mobileDeviceNumber, imei, notificationDescrption, clientProductSKU, store, manufacture, model
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("creaFolioSertecDesbloqueo");
		reqResSertecWSVO.setRequest(request);
		
		String resp = "";
		
		boolean datosCorrectos = false;
		boolean ipCorrecta = false;
		boolean tipoDanio = false;
		boolean usuarioValido = false;
		ComentarioVO comentarioFolio = new ComentarioVO();
		
		// Valida los parametros recibidos por el WS
		log.debug("valida parámetros de entrada");
		if (typeFolioSertec == 7 &&
				(ipServer != null && !"".equals(ipServer)) &&
				(accountHolderName != null && !"".equals(accountHolderName)) &&
				(mobileDeviceNumber != null && !"".equals(mobileDeviceNumber)) &&
				(imei != null && !"".equals(imei)) &&
				(notificationDescrption != null && !"".equals(notificationDescrption)) &&
				(store != null && !"".equals(store))) {
			datosCorrectos = true;
			if ("UNLOCK".equalsIgnoreCase(notificationDescrption)){
				tipoDanio = true;
			}
		} else if (typeFolioSertec != 7){
			throw new IllegalArgumentException("INVALID FOLIO TYPE");
		} else {
			throw new IllegalArgumentException("MANDATORY PARAMETERS MISSING");
		}
		
		// Valida el formato de la IP
		if (!Util.isValidIp(ipServer)) {
			throw new IllegalArgumentException("INVALID IP FORMAT");
		}		
		
		// Valida la IP  para permitir el ingreso
		String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
		for (int i=0; i<ipsValidas.length; i++) {
			if (ipServer.equals(ipsValidas[i].toString())) {
				ipCorrecta = true;
				usuarioCrea = "DESBQTER";  					
			}
		}
		
		usuarioValido = consultaDetalleService.activeUser(usuarioCrea);
		//Valida que el usuario está activo en Sertec
		if (usuarioValido == false){
			throw new IllegalArgumentException("USER NOT VALID. CONTACT SERTEC ADMIN.");
		}
		
		if (ipCorrecta != true) {
			throw new IllegalArgumentException("UNAUTHORIZED IP ADDRESS");
		}
		
		// Valida que el correo siga el patrán: "nombreDeUsuario@dominio.TLD"
		if (!isValidEmail(email)){
			throw new IllegalArgumentException("INVALID EMAIL");
		}
		
		// Valida si el IMEI es correcto
		if (!verificador(imei)) {
			throw new IllegalArgumentException("INVALID IMEI");
		}
		
		// Valida que la descripcion sea la correcta
		if (!"UNLOCK".equalsIgnoreCase(notificationDescrption)) {
			throw new IllegalArgumentException("NOTIFICATION DESCRIPTION INVALID");
		}
		
		// Se inicia las consultas del WS
		if (datosCorrectos && tipoDanio) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
		    if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP) && 
		        !Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
		      OficinaDeVenta ofna = new OficinaDeVenta();
		      ofna.setClave(store);
		      ofna.setRegion("0"+store.substring(1,2));
		      Usuario usuario = new Usuario();
		      usuario.setCveUsuario(usuarioCrea);	
		      String respuestaValida = validarGarantia.consultarEsnImei(ofna, usuario, imei);
		      String creaFolio = "success";
		      if ("success".equals(respuestaValida)
		          ||"estatusA".equals(respuestaValida)
		          ||"telcelUp".equals(respuestaValida)) {
		        // Se validan candados de Sertec
		        if (validarGarantia.isBanderaFoliosSinCerrar()) {
		          resp = respuesta(errorFo[0],errorFo[1],imei,null);
		        }
		        if("success".equals(creaFolio)){
		            DatosSapVO datosSap = validarGarantia.getDatosSap();
		            datosSap.setEsnImei(imei);
		            // Se procede a guardar el folio con estatus pendiente a revision
		            String folio = insertarFolio.insertarFolioDesbloqueo(ofna, usuario, imei, datosSap, mobileDeviceNumber, accountHolderName, null, email, null, notificationDescrption, null, null, null, null, null, null,null, null, null,null,null, null, null);
					log.debug("folio():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folio]");
		            if (folio != null && !"".equals(folio)) {
		              resp = respuesta2(exito[0],exito[1],folio);
		            }
		            // Se arman los textos de Comentarios
		            String comentario = "";
		            if (notificationDescrption.equals("UNLOCK")) {
		              comentario = "EQUIPO DESBLOQUEO DE TERMINALES MÓVILES";
		              comentarioFolio.setFolio(folio);
		              comentarioFolio.setUsuarioCrea(usuarioCrea);
		              comentarioFolio.setDescripcion(comentario);
		              insertaComentarioService.insertaComentario(comentarioFolio);
		            }
		          } else{
		            resp = respuesta(errorImeiNew[0],errorImeiNew[1],imei,null);
		          }
		      }
		    } else {
		    	resp = respuesta(errorSAP[0],errorSAP[1],imei,null);
		    }
		}
		log.debug("resp:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo creaFolioSertecDesbloqueo()");
		
		return resp;
	}
	
	public String creaFolioSertecIn(
			Integer typeFolioSertec,
			String ipServer,
			String account,
			String accountHolderName,
			String email,
			String mobileDeviceNumber,
			String originalAssetIMEI,
			String notificationType,
			String notificationDescrption,
			String clientProductSKU,
			String replacedAssetIMEI,
			String store,
			Double transactionAmount,
			String replacedAssetICCID,
			String manufacture,
			String model,
			String guiaUPS,
			String claimid,
			String folioAsurion,
			String paymentStatus,
			String paymentDate) throws ECACException {
		
		log.debug("Entra a metodo creaFolioSertecIncumplimiento()");
		request = (String.format(
				  "Request creaFolioSertecIn => {typeFolioSertec:%s, ipServer:'%s', account:'%s', accountHolderName:'%s', email:'%s', mobileDeviceNumber:'%s', originalAssetIMEI:'%s', "
				  + "notificationType:'%s', notificationDescrption:'%s', clientProductSKU:'%s', replacedAssetIMEI:'%s', store:'%s', transactionAmount:'%s', replacedAssetICCID:'%s',"
				  + " manufacture:'%s', model:'%s', guiaUPS:'%s', claimid:'%s', folioAsurion:'%s', paymentStatus:'%s', paymentDate:'%s'}",
				  typeFolioSertec, ipServer, account,  accountHolderName, email, mobileDeviceNumber, originalAssetIMEI, notificationType, notificationDescrption, clientProductSKU, replacedAssetIMEI, store,
				  transactionAmount, replacedAssetICCID, manufacture, model, guiaUPS, claimid, folioAsurion, paymentStatus, paymentDate
				  
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("creaFolioSertecIn");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoDanio = false;
		boolean imeiCorrecto = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 1 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(accountHolderName != null && !"".equals(accountHolderName)) &&
				(mobileDeviceNumber != null && !"".equals(mobileDeviceNumber)) &&
				(originalAssetIMEI != null && !"".equals(originalAssetIMEI)) &&
				(notificationDescrption != null && !"".equals(notificationDescrption)) &&				
				(store != null && !"".equals(store)) &&				
				(transactionAmount != null && transactionAmount.toString().contains("."))) {
			datosCorrectos = true;
			if ("STOLEN".equalsIgnoreCase(notificationDescrption) || "DAMAGE".equalsIgnoreCase(notificationDescrption) 
					|| "MLFUNC".equalsIgnoreCase(notificationDescrption) //GSF_290717
					|| "NONTECH".equalsIgnoreCase(notificationDescrption)) {  //NBR_040718
				tipoDanio = true;
			}
		} 
				 
		if (verificador(originalAssetIMEI)) {			
				imeiCorrecto = true;					
		}
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   					usuarioCrea = "ASURWEB";   					
   				} else {
   					resp = respuesta(errorIP[0],errorIP[1],originalAssetIMEI,null);
   				}
   			}
		} else {
			resp = respuesta(errorIP0[0],errorIP0[1],originalAssetIMEI,null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta(errorDat[0],errorDat[1],originalAssetIMEI,null);
		} else if (!tipoDanio) {
			resp = respuesta(errorDanio[0],errorDanio[1],originalAssetIMEI,null);
		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0],errorImei[1],originalAssetIMEI,null);
		} 		
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoDanio && imeiCorrecto) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP) && 
					!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0"+store.substring(1,2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario(usuarioCrea);	
				String respuestaValida = validarGarantia.consultarEsnImei(ofna, usuario, originalAssetIMEI); 
				String creaFolio = "success";
				if ("success".equals(respuestaValida)
						||"estatusA".equals(respuestaValida)
						||"telcelUp".equals(respuestaValida)) {
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						//creaFolio = actualizarEstatusFolio.cancelarFolioASURION(ofna, usuario, originalAssetIMEI,replacedAssetIMEI);
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} 
					if("success".equals(creaFolio)){
						DatosSapVO datosSap = validarGarantia.getDatosSap();
						datosSap.setEsnImei(originalAssetIMEI);
						// Se procede a guardar el folio con estatus pendiente a revision
						String folio = insertarFolio.insertar(ofna, usuario, originalAssetIMEI, datosSap, mobileDeviceNumber, accountHolderName, account, email, guiaUPS, notificationDescrption, null, null, null, null, null, null,folioAsurion, paymentStatus, paymentDate,claimid,null, null, null);
						// Se arman los textos de Comentarios
						String comentario = "";
						if (insertarFolio.isRobado() || notificationDescrption.equals("STOLEN"))
							comentario = "EQUIPO ROBADO, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, EL USUARIO DEBE PAGAR EL DEDUCIBLE DE "+transactionAmount+" PESOS";
						else if(notificationDescrption.equals("MLFUNC"))
							comentario = "EQUIPO MLFUNC, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, EL USUARIO DEBE ENTREGAR EL EQUIPO MLFUNC Y PAGAR EL DEDUCIBLE DE "+transactionAmount+" PESOS"; //GSF_
						else if(notificationDescrption.equals("NONTECH"))
							comentario = "EQUIPO NO SATISFACE AL CLIENTE, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, EL USUARIO DEBE ENTREGAR EL EQUIPO Y NO PAGA DEDUCIBLE "; //NBR_020718
						else	
							comentario = "EQUIPO DAÑADO, CUBIERTO CON POLIZA DE PROTECCION MOVIL TELCEL, EL USUARIO DEBE ENTREGAR EL EQUIPO DAÑADO Y PAGAR EL DEDUCIBLE DE "+transactionAmount+" PESOS";
						// Se procede a mover el estatus del folio a PMT
						if ("success".equals(actualizarEstatusFolio.actualizarEstatus(usuario, ofna, insertarFolio.getFolioVO(), comentario, insertarFolio.isRobado(), comentario, "", Settings.PENDIENTE_RECIBIR_PMT,"0")))
							resp = respuesta(exito[0],exito[1],originalAssetIMEI,folio);
						else
							resp = respuesta(errorIn[0],errorIn[1],originalAssetIMEI,folio);	
					}else{
						resp = respuesta(errorImeiNew[0],errorImeiNew[1],originalAssetIMEI,null);	
					}
										
				}
			} else {
				resp = respuesta(errorSAP[0],errorSAP[1],originalAssetIMEI,null);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo creaFolioSertecIn()");
		
		return resp;
	}
	
	/**Método que permite crear folio desde BES
	 * 	
	 * @return
	 * @throws ECACException 
	 */
	public String creaFolioSertecBES(Integer typeFolioSertec, String userBes, String account, String accountHolderName,
			String email, String mobileDeviceNumber, String originalAssetIMEI, String store, String estatus,
			String fuerzaVentas, String imeiAnterior, String folioSISACT, String marcaAnt, String modeloAnt,
			String nombreDAT, String imeiNuevo, String marca, String modelo, String cliente, String telefono,
			String pagoADMVO, String folioAsurion, String costoUnificadoImeiAnterior, String costoUnificadoImeiNuevo,
			String numeroOrden, String numerodeCuentaCliente) throws ECACException {

		log.debug("Entra a metodo creaFolioSertecBES()");

		request = (String.format(
				  "Request creaFolioSertecBES => {typeFolioSertec:%s, userBes:'%s', account:'%s', accountHolderName:'%s', email:'%s', mobileDeviceNumber:'%s', originalAssetIMEI:'%s', store:'%s',"
				  + " estatus:'%s', fuerzaVentas:'%s', imeiAnterior:'%s', folioSISACT:'%s', marcaAnt:'%s', modeloAnt:'%s', nombreDAT:'%s', imeiNuevo:'%s', marca:'%s', modelo:'%s', cliente:'%s',"
				  + " telefono:'%s', pagoADMVO:'%s', folioAsurion:'%s', costoUnificadoImeiAnterior:'%s', costoUnificadoImeiNuevo:'%s', numeroOrden:'%s', numerodeCuentaCliente:'%s'}",
				  typeFolioSertec, userBes, account,  accountHolderName, email, mobileDeviceNumber, originalAssetIMEI, store, estatus, fuerzaVentas, imeiAnterior, folioSISACT, marcaAnt,
				  modeloAnt, nombreDAT, imeiNuevo, marca, modelo, cliente, telefono, pagoADMVO, folioAsurion, costoUnificadoImeiAnterior, costoUnificadoImeiNuevo, numeroOrden, numerodeCuentaCliente
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("creaFolioSertecBES");
		reqResSertecWSVO.setRequest(request);

		if (store.equals("MX09")) {
			store = "M901";
		} else if (store.equals("MX08")) {
			store = "M801";
		} else if (store.equals("MX07")) {
			store = "M701";
		} else if (store.equals("MX06")) {
			store = "M601";
		} else if (store.equals("MX05")) {
			store = "M501";
		} else if (store.equals("MX04")) {
			store = "M401";
		} else if (store.equals("MX03")) {
			store = "M301";
		} else if (store.equals("MX02")) {
			store = "M201";
		} else if (store.equals("MX01")) {
			store = "M102";
		}
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean imeiCorrecto = false;
		boolean folioDat = false;
		String resp = "";

		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 3 && (userBes != null && !"".equals(userBes))
				&& (accountHolderName != null && !"".equals(accountHolderName))
				&& (mobileDeviceNumber != null && !"".equals(mobileDeviceNumber))
				&& (originalAssetIMEI != null && !"".equals(originalAssetIMEI))
				&& (account != null && !"".equals(account)) && (store != null && !"".equals(store))) {
			datosCorrectos = true;
		}

		if (verificador(originalAssetIMEI)) {
			imeiCorrecto = true;
		}
		if (account != null && !"".equals(account)) {
			if (account.length() > 15) {
				datosCorrectos = false;
			}
		}

		if (folioSISACT != null && !"".equals(folioSISACT)) {
			if (nombreDAT != null && !"".equals(nombreDAT)) {
				datosCorrectos = true;
				folioDat = true;
			} else {
				datosCorrectos = false;
			}
		}

		if (!datosCorrectos) {
			resp = respuesta(errorDat[0], errorDat[1], originalAssetIMEI, null);

		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0], errorImei[1], originalAssetIMEI, null);
		} else {
			if (userBes != null && !"".equals(userBes)) {
				if (userBes.equals("b3St3lc3l")) {
					usuarioCrea = "BESWSTEL";
					ipCorrecta = true;
				} else if (userBes.equals("m3s4seXp")) {
					usuarioCrea = "MESASEXP";
					ipCorrecta = true;
				} else {
					resp = respuesta(usuarioInvoca[0], usuarioInvoca[1], originalAssetIMEI, null);
				}
			}
		}

		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && imeiCorrecto) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP)
					&& !Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0" + store.substring(1, 2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario(usuarioCrea);
				validarGarantia.consultarEsnImeiBES(ofna, usuario, originalAssetIMEI);
				// Se validan candados de Sertec
				if (validarGarantia.isBanderaFoliosSinCerrar()) {
					// creaFolio =
					// actualizarEstatusFolio.cancelarFolioASURION(ofna,
					// usuario, originalAssetIMEI,replacedAssetIMEI);
					resp = respuesta(errorFo[0], errorFo[1], originalAssetIMEI, null);
				} else {
					DatosSapVO datosSap = validarGarantia.getDatosSap();
					datosSap.setEsnImei(originalAssetIMEI);
					// Se arman los textos de Comentarios
					String comentario = "FOLIO CREADO DESDE BES ";
					// Se procede a guardar el folio con estatus pendiente a
					// revision
					String folio = null;
					if ("TRADEIN".equals(estatus)) {
						if (folioDat) {
							folio = insertarFolio.insertarBESTradeInDat(ofna, usuario, originalAssetIMEI, datosSap,
									mobileDeviceNumber, accountHolderName, account, email, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, comentario);
						} else {
							folio = insertarFolio.insertarBESTradeIn(ofna, usuario, originalAssetIMEI, datosSap,
									mobileDeviceNumber, accountHolderName, account, email, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, comentario);
						}
					} else if ("MESASEXP".equals(usuarioCrea)) {
						folio = insertarFolio.insertarMesasExp(ofna, usuario, originalAssetIMEI, datosSap,
								mobileDeviceNumber, accountHolderName, account, email, null, null, null, null, null,
								null, null, null, null, null, null, null, null, null, null, comentario);
					} else {
						if (folioDat) {
							if(fuerzaVentas.length() > 40){
								fuerzaVentas= fuerzaVentas.substring(0, 39);
							}
							// Creación de objeto para DATs
							DatVO datObj = creaObjDat(estatus, fuerzaVentas, imeiAnterior, folioSISACT, marcaAnt,
									modeloAnt, nombreDAT, imeiNuevo, marca, modelo, cliente, telefono, pagoADMVO,
									folioAsurion, costoUnificadoImeiAnterior, costoUnificadoImeiNuevo, numeroOrden,
									numerodeCuentaCliente);
							folio = insertarFolio.insertarBESDat(ofna, usuario, originalAssetIMEI, datosSap,
									mobileDeviceNumber, accountHolderName, account, email, comentario, datObj);
						} else {
							folio = insertarFolio.insertarBES(ofna, usuario, originalAssetIMEI, datosSap,
									mobileDeviceNumber, accountHolderName, account, email, null, null, null, null, null,
									null, null, null, null, null, null, null, null, null, null, comentario, null);
						}
					}
					if (folio.length() > 13) {
						log.debug("folio :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folio]");
						resp = respuesta(errorNoF[0], errorNoF[1], originalAssetIMEI, null);
					} else {
						resp = respuesta(exito[0], exito[1], originalAssetIMEI, folio);
					}
				}
			} else {
				resp = respuesta(errorSAP[0], errorSAP[1], originalAssetIMEI, null);

			}
		}
		log.debug("folio :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo creaFolioSertecBES()");

		return resp;
	}
	
	// METODO PARA CREAR PREFOLIO PARA SISTEMA DE DESBLOQUEO IFT
	@SuppressWarnings("unused")
	public String creaPreFolioDesbloqueoSertec(
		Integer typeFolioSertec,
		String ipServer,
		String accountHolderName,
		String imei) throws ECACException{
		log.debug("Entra a metodo creaPreFolioDesbloqueoSertec()");
		
		request = (String.format(
				  "Request creaPreFolioDesbloqueoSertec => {typeFolioSertec:%s, ipServer:'%s', accountHolderName:'%s', imei:'%s'}",
				  typeFolioSertec, ipServer, accountHolderName, imei
				));
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("creaPreFolioDesbloqueoSertec");
		reqResSertecWSVO.setRequest(request);
		
		PreFolioDesbloqueo preFolioDesbloqueo = new PreFolioDesbloqueo();
		PreFolioDesbloqueoVO preFolioDesbloqueoVO = new PreFolioDesbloqueoVO(); 
		String resp = "";
		String prefolio = "";
		boolean datosCorrectos = false;
		boolean ipCorrecta = false;
		boolean usuarioValido = false;
		boolean isThereAPrefolio = false;
 
		// Valida los parametros recibidos por el WS
		log.debug("valida parametros de entrada");
 
		if(typeFolioSertec == null)
			return respuestaErrorCreaPreFolioDesbloqueoSertec(ingresarTypeFolio[0], ingresarTypeFolio[1]);
 
		if (typeFolioSertec == 7 &&
				(ipServer != null && !"".equals(ipServer)) &&
				(accountHolderName != null && !"".equals(accountHolderName)) &&
				(imei != null && !"".equals(imei.trim()))){
		datosCorrectos = true;
		} else if (typeFolioSertec != 7){
			return respuestaErrorCreaPreFolioDesbloqueoSertec(ingresarTypeFolioCorrecto[0], ingresarTypeFolioCorrecto[1]);
		} else {
			return respuestaErrorCreaPreFolioDesbloqueoSertec(ingresarDatos[0], ingresarDatos[1]);
		}
		// Valida el formato de la IP
		ipServer = ipServer.trim();
		if (!Util.isValidIp(ipServer)) {
			return respuestaErrorCreaPreFolioDesbloqueoSertec(errorIP1[0], errorIP1[1]);
		}		
		String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
		for (int i=0; i<ipsValidas.length; i++) {
			if (ipServer.equals(ipsValidas[i].toString())) {
				ipCorrecta = true;
			}
		}
		if (ipCorrecta != true) {
			return respuestaErrorCreaPreFolioDesbloqueoSertec(errorIP[0], errorIP[1]);
		}
		accountHolderName = accountHolderName.trim();
		if(accountHolderName.equals("DESBQTER")){
			usuarioValido = consultaDetalleService.activeUser(accountHolderName);
		}
 
		//Valida que el usuario esta activo en Sertec
		if (usuarioValido == false){
			return respuestaErrorCreaPreFolioDesbloqueoSertec(usuarioNoValido[0], usuarioNoValido[1]);
		}
		// Valida si el IMEI es correcto
		imei = imei.trim();
		if (!verificador(imei)) {
			return respuestaErrorCreaPreFolioDesbloqueoSertec(errorImeiNoValido[0], errorImeiNoValido[1]);
		}
		// Se inicia las consultas del WS
		if(datosCorrectos) {
			try{
				isThereAPrefolio = preFolioDesbloqueo.consultaPreFolioDesbloqueo(imei);
				if(isThereAPrefolio){ //Valida si ya existe un prefolio
					System.out.println("isThereaPrefolio: "+isThereAPrefolio);
					resp = respuestaCreaPreFolioDesbloqueoSertec(prefolioAsignado[0], prefolioAsignado[1], imei, null);
					return resp;
				}else{
					System.out.println("Entrará a preFolioDesbloqueo.insertaPreFolioDesbloqueo()");
					prefolio = preFolioDesbloqueo.insertaPreFolioDesbloqueo(imei);

					if (prefolio != null && !prefolio.trim().isEmpty()){
						resp = respuestaCreaPreFolioDesbloqueoSertec(exito[0],exito[1],imei,prefolio);
					}else{
						resp = respuestaCreaPreFolioDesbloqueoSertec(errorNuevoPreFolio[0], errorNuevoPreFolio[1], imei, null);
					}
				}
			}catch(ECACException e){
				// resp = respuestaCreaPreFolioDesbloqueoSertec(errorNuevoPreFolio[0],errorNuevoPreFolio[1],imei,null);
				throw new ECACException("mensajito", ECACException.DB_ERROR_CODE,"Error en creaPreFolioDesbloqueoSertec() con datos devueltos del imei: "+imei);
			}
		}
		log.debug("Sale del metodo creaPreFolioDesbloqueoSertec()");
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo creaPreFolioDesbloqueoSertec()");
		return resp;
	}
	
	//Actualización para Asurion
	public String recibeEquipos(
			Integer typeFolioSertec,
			String ipServer,
			String originalAssetIMEI) throws ECACException {
		
		log.debug("Entra a metodo recibeEquipos()");
		request = (String.format( "Request recibeEquipos => {typeFolioSertec:%s, ipServer:'%s', originalAssetIMEI:'%s'}",
				typeFolioSertec, ipServer, originalAssetIMEI 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("recibeEquipos");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;		
		boolean imeiCorrecto = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 1 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(originalAssetIMEI != null && !"".equals(originalAssetIMEI))) {
			datosCorrectos = true;			
		} 
				 
		if (verificador(originalAssetIMEI)) {
			imeiCorrecto = true;
		}
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   					String[] ipsAsurion = Settings.IPVALIDAS_ASURION.split(";");
   					for (int j=0; j<ipsAsurion.length; j++) {
   						if (ipServer.equals(ipsAsurion[j].toString())) {
   							usuarioCrea = "ASURWEB";
   						}else{
   							usuarioCrea = "VIBSTAD";
   						}
   					}
   				} else {
   					resp = respuesta(errorIP[0],errorIP[1],originalAssetIMEI,null);
   				}
   			}
		} else {
			resp = respuesta(errorIP0[0],errorIP0[1],originalAssetIMEI,null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta(errorDat[0],errorDat[1],originalAssetIMEI,null);
		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0],errorImei[1],originalAssetIMEI,null);
		} 		
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && imeiCorrecto) {
			if ("success".equals(actualizarEstatusFolio.actualizarEstatusMR(originalAssetIMEI))){
				resp = respuestaMD(exito[0],exito[1],originalAssetIMEI,"ÉXITO");
			}else{
				resp = respuestaMD(errorIn[0],errorIn[1],originalAssetIMEI,"ERROR");
			}
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo recibeEquipos()");
		return resp;
	}
	//Metodo usado por la gente de F1
	public String ingresaEquipoSertec(
			Integer typeFolioSertec,
			String ipServer,
			String accountHolderName,
			String email,
			String mobileDeviceNumber,
			String originalAssetIMEI,
			String store,
			String manufacture,
			String model,
			String carcaza,
			String display,
			String teclado,
			String antena,
			String camarat,
			String botonesl,
			String sensorh,
			String falla,
			String accesorios,
			String cveUsuario) throws ECACException {
		
		log.debug("Entra a metodo ingresaEquipoSertec()");
		request = (String.format(
				  "Request ingresaEquipoSertec => {typeFolioSertec:%s, ipServer:'%s', accountHolderName:'%s', email:'%s', mobileDeviceNumber:'%s', originalAssetIMEI:'%s', store:'%s', "
				  + "manufacture:'%s', model:'%s', carcaza:'%s', display:'%s', teclado:'%s', antena:'%s', camarat:'%s', botonesl:'%s', sensorh:'%s', falla:'%s', accesorios:'%s', cveUsuario:'%s'}",
				  typeFolioSertec, ipServer, accountHolderName,  email, mobileDeviceNumber, originalAssetIMEI, store, manufacture, model, carcaza, display, teclado, antena, camarat,
				  botonesl, sensorh, falla, accesorios, cveUsuario
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("ingresaEquipoSertec");
		reqResSertecWSVO.setRequest(request);
		
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoOficina = false;
		boolean tipoTel = false;
		boolean imeiCorrecto = false;
		
		String resp = "";
			
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 2 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(accountHolderName != null && !"".equals(accountHolderName)) &&
				(mobileDeviceNumber != null && !"".equals(mobileDeviceNumber)) &&
				(originalAssetIMEI != null && !"".equals(originalAssetIMEI)) &&
				(store != null && !"".equals(store)) &&
				(manufacture != null && !"".equals(manufacture)) &&
				(model != null && !"".equals(model)) &&
				(carcaza != null && !"".equals(carcaza)) &&
				(display != null && !"".equals(display)) &&
				(teclado != null && !"".equals(teclado)) &&
				(antena != null && !"".equals(antena)) &&
				(camarat != null && !"".equals(camarat)) &&
				(botonesl != null && !"".equals(botonesl)) &&
				(sensorh != null && !"".equals(sensorh)) &&
				(falla != null && !"".equals(falla)) &&
				(accesorios != null && !"".equals(accesorios)) &&
				(cveUsuario != null && !"".equals(cveUsuario))) {
			datosCorrectos = true;
			if (store.length() == 4 && store.startsWith("M") && 
					(store.startsWith("1", 1) || store.startsWith("2", 1) || store.startsWith("3", 1) || 
						store.startsWith("4", 1) || store.startsWith("5", 1) || store.startsWith("6", 1) || 
						store.startsWith("7", 1) || store.startsWith("8", 1) || store.startsWith("9", 1)) &&
					(store.startsWith("0", 2) || store.startsWith("1", 2) || store.startsWith("2", 2) || store.startsWith("3", 2) || 
						store.startsWith("4", 2) || store.startsWith("5", 2) || store.startsWith("6", 2) || 
						store.startsWith("7", 2) || store.startsWith("8", 2) || store.startsWith("9", 2) || store.startsWith("A", 2)) && 
					(store.startsWith("0", 3) || store.startsWith("1", 3) || store.startsWith("2", 3) || store.startsWith("3", 3) || 
						store.startsWith("4", 3) || store.startsWith("5", 3) || store.startsWith("6", 3) || 
						store.startsWith("7", 3) || store.startsWith("8", 3) || store.startsWith("9", 3))) {
				tipoOficina = true;
			}
			try {
				Long.parseLong(mobileDeviceNumber);
				tipoTel = true;
			} catch (Exception e) {
				tipoTel = false;
			}
		} 
			
		if (verificador(originalAssetIMEI)) {
			imeiCorrecto = true;
		}
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta(errorIP[0],errorIP[1],originalAssetIMEI,null);
   				}
   			}
		} else {
			resp = respuesta(errorIP0[0],errorIP0[1],originalAssetIMEI,null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta(errorDat[0],errorDat[1],originalAssetIMEI,null);
		} else if (!tipoOficina) {
			resp = respuesta(errorOficina[0],errorOficina[1],originalAssetIMEI,null);
		} else if (!tipoTel) {
			resp = respuesta(errorTel[0],errorTel[1],originalAssetIMEI,null);
		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0],errorImei[1],originalAssetIMEI,null);
		}
		
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoOficina && tipoTel && imeiCorrecto) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP) && 
					!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0"+store.substring(1,2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario(cveUsuario);
				String respuestaValida = validarGarantia.consultarEsnImei(ofna, usuario, originalAssetIMEI); 
				if ("success".equals(respuestaValida)) {
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} else if (validarGarantia.isBanderaEquipoRobado()) {
						resp = respuesta(errorRobado[0],errorRobado[1],originalAssetIMEI,null);
					} else {
						DatosSapVO datosSap = validarGarantia.getDatosSap();
						// Se procede a guardar el folio con estatus pendiente a revision
						String folio = insertarFolio.insertar(ofna, usuario, originalAssetIMEI, datosSap, mobileDeviceNumber, accountHolderName, "", email, "", "", carcaza, display, teclado, antena, camarat, botonesl, sensorh, falla, accesorios,null,null,null,null);
						
						if (folio != null && !"".equals(folio))
							resp = respuestaImp(exito[0],exito[1],originalAssetIMEI,folio);
						else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,folio);
					}
				}else if ("estatusA".equals(respuestaValida)){
					DatosSapVO datosSap = validarGarantia.getDatosSap();
					// Se procede a guardar el folio con estatus pendiente a revision
					String folio = insertarFolio.insertarEspecialA(ofna, usuario, originalAssetIMEI, datosSap, mobileDeviceNumber, accountHolderName, "", email, "", "", null, null, null, null, null, null, null, null, null);
					
					if (folio != null && !"".equals(folio))
						resp = respuestaImp(exito[0],exito[1],originalAssetIMEI,folio);
					else
						resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,folio);									
				}else if ("telcelUp".equals(respuestaValida)){
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} else {
						DatosSapVO datosSap = validarGarantia.getDatosSap();
						// Se procede a guardar el folio con estatus pendiente a revision
						String folio = insertarFolio.insertarTelcelUp(ofna, usuario, originalAssetIMEI, datosSap, mobileDeviceNumber, accountHolderName, "", email, "", "", null, null, null, null, null, null, null, null, null);
						if (folio != null && !"".equals(folio))
							resp = respuestaImp(exito[0],exito[1],originalAssetIMEI,folio);
						else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,folio);
					}
				}
			} else {
				resp = respuesta(errorSAP[0],errorSAP[1],originalAssetIMEI,null);
			}
		}
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo ingresaEquipoSertec()");
		
		return resp;
	}
	
	public String obtenerComentariosFolio(String telefono) throws ECACException {
		log.debug("Entra a metodo obtenerComentariosFolio()");
		
		log.debug("Entra a metodo obtenerComentariosFolio()");
		request = (String.format( "Request obtenerComentariosFolio => {telefono:%s}",
								  telefono
								));
						
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("obtenerComentariosFolio");
		reqResSertecWSVO.setRequest(request);
		
		String resp = "";
		StringBuffer comentariosObject = new StringBuffer();
		boolean validationData = false;
		List<ComentarioFolio> comentarios = null;
				
		if (telefono != null || !"".equals(telefono)){
			validationData = true;
		}
		try {
			if (validationData){
				ConsultaComentarioFolioService comentarioFolio =  new ConsultaComentarioFolioService();
				comentarios = comentarioFolio.consultaComentarioFolio(telefono);
				if (!comentarios.isEmpty()){					
					resp = respuestaConsultaComentarioFolio(exito[0], comentarios);
					
				} else {
					resp = respuestaComentarioFolio(errorInsertarComentarioFolio[0], errorInsertarComentarioFolio[1], telefono); 
				}
			} else {
				resp = respuestaComentarioFolio(errorDatosVaciosComentarioFolio[0], errorDatosVaciosComentarioFolio[1], telefono);
			}
		} catch (Exception e) {
			log.debug("Error: " + e);
		}
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");;
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo obtenerComentariosFolio()");
		return resp;
	}
	
	public String insertaComentarioFolio(String cveUsuario, String telefono, String comentario, String region) throws ECACException {
		log.debug("Entra a metodo insertaComentarioFolio()");
		request = (String.format( "Request insertaComentarioFolio => {cveUsuario:%s, telefono:'%s', comentario:'%s', region:'%s'}",
				cveUsuario, telefono, comentario, region
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("insertaComentarioFolio");
		reqResSertecWSVO.setRequest(request);
		
		String resp = "";
		int id;
		boolean idValidation = false,
				validationData = false,
				resultQuery = false;
		try {
			ConsultaComentarioFolioService comentarioFolioConsulta = new ConsultaComentarioFolioService();
			int idMax = comentarioFolioConsulta.consultaMaxIdComentarioFolio();
			id = idMax + 1;
			if (id != 0){
				idValidation = true;
			}
			if (cveUsuario != null || telefono != null || comentario != null || region != null || !"".equals(cveUsuario) || !"".equals(telefono) || !"".equals(comentario) || !"".equals(region)){
				validationData = true;
			}
			try {
				if (validationData && idValidation){
					InsertaComentarioFolioService comentarioFolio =  new InsertaComentarioFolioService();
					resultQuery = comentarioFolio.insertaComentarioFolio(id, cveUsuario, telefono, comentario, region);
					if (resultQuery){
						resp = respuestaComentarioFolio(exito[0], exito[1], telefono); 
					} else {
						resp = respuestaComentarioFolio(errorInsertarComentarioFolio[0], errorInsertarComentarioFolio[1], telefono); 
					}
				} else {
					resp = respuestaComentarioFolio(errorDatosVaciosComentarioFolio[0], errorDatosVaciosComentarioFolio[1], telefono);
				}
			} catch (Exception e) {
				log.debug("Error: " + e);
			}
		} catch (Exception e) {
			log.debug("Error: " + e);
		}
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo insertaComentarioFolio()");
		return resp;
	}
	
		
	public String getCatalogoMarcas(String ipServer) throws ECACException{
		
		log.debug("Entrando a getCatalogoMarcas");
		request = (String.format(
				  "Request getCatalogoMarcas => {ipServer:%s}",
				  ipServer 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("getCatalogoMarcas");
		reqResSertecWSVO.setRequest(request);
		
		Boolean ipCorrecta = false;
		Boolean datosCorrectos = false;
		List catalogoMarcas = null;
		
		String resp = "";		
		
		if(ipServer != null && !"".equals(ipServer)){
			datosCorrectos = true;
		}
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuestaCatalogoMarcaModelo(errorIP[0],errorIP[1],ipServer);
   				}
   			}
		}		
		if(datosCorrectos == true && ipCorrecta == true){
			try {				
				catalogoMarcas = consultaDetalleService.catalogoMarcaModelo();
				resp = respuestaCatalogoMarcas(catalogoMarcas);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		
		int maxCaracteres = 4000;
		String response = resp.substring(0, Math.min(resp.length(), maxCaracteres));
		reqResSertecWSVO.setResponse(response);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo getCatalogoMarcas()");	
		return resp;
	}
	//Consulta para Smart
	public String consultaFolioByEsnImei(String esnImei, String ipServer, String clave) throws SQLException, ECACException{

		log.debug("Entrando a consultaFolioByEsnImei");
		request =  (String.format(
				  "Request consultaFolioByImei => {esnImei:%s, ipServer:'%s', clave:'%s'}",
				  esnImei, ipServer, clave
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioByEsnImei");
		reqResSertecWSVO.setRequest(request);
		
		List foliosSmart = null;
		String resp = "";
		Boolean datosCorrectos = false;
		Boolean ipCorrecta = false;
		Boolean claveValida = false;
		Boolean imeiExiste = false;
		String comentario = null;
		
	
		
		if (("".equals(esnImei) || esnImei == null) || ("".equals(ipServer)||ipServer == null) ||("".equals(clave)||clave == null)) {
			resp = respuestaErrorConsultaFolioByImei(errorDatos[0], errorDatos[1]);
		} else {
			datosCorrectos = true;			
		}
		if(datosCorrectos){			
			if (Util.isValidIp(ipServer)) {
	   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
	   			for (int i=0; i<ipsValidas.length; i++) {
	   				if (ipServer.equals(ipsValidas[i].toString())) {
	   					ipCorrecta = true;
	   				} else {
	   					resp = respuestaCatalogoMarcaModelo(errorIP[0],errorIP[1],ipServer);
	   				}
	   			}
			}		
			if("159".equals(clave)){
				claveValida = true;				
			}else{
				resp = erroresFolioSmart(errorClave[0],errorClave[1]);				
			}	
			
			try {
				imeiExiste = consultaDetalleService.imeiExist(esnImei);
				
			} catch (Exception e) {
				e.printStackTrace();// TODO: handle exception
			}
			
			log.debug("Imei existe?: "+imeiExiste);
			if(imeiExiste==false){
				resp = erroresFolioSmart(errorEsnImeiVacio[0],errorEsnImeiVacio[1]);
			}	
			
		}else{
			resp =erroresFolioSmart(errorDatos[0], errorDatos[1]);		
		}
		
		if(datosCorrectos && ipCorrecta && claveValida && imeiExiste){	
		try {
			String folio = null;
			folio = consultaDetalleService.searchLastEsnImei(esnImei);
			comentario = consultaDetalleService.getComentario(folio);
			foliosSmart = consultaDetalleService.consultarFolioByEsnImei(esnImei, folio);
		} catch (ECACException e) {
			e.printStackTrace();
		}
		if (foliosSmart != null && !foliosSmart.isEmpty()) {
			resp = respuestaConsultaSmartByImei(foliosSmart, comentario);
		} else {
			resp = respuestaConsultaFolioByImei(errorEsnImeiVacio[0], "No se encontraron elementos con el ESN/IMEI: "+esnImei);
			}
		}else{			
		}
		log.debug("resp():: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Saliendo de consultaFolioByEsnImei");
		return resp;
	
	}
	
	public String updateStatusToFolioSmart(String esnImei, String idEstatus, String ipServer, String clave, String cveUser) throws ECACException{
		
		log.debug("Entrando a updateStatusToFolioSmart");
		request = (String.format( "Request updateStatusToFolioSmart => {esnImei:%s, idEstatus:'%s', ipServer:'%s', clave:'%s', cveUser:'%s'}",
				esnImei, idEstatus, ipServer,  clave, cveUser
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("updateStatusToFolioSmart");
		reqResSertecWSVO.setRequest(request);
		
		
		Boolean idEstatusValido =  false;
		Boolean claveValida = false;
		Boolean ipCorrecta = false;
		Boolean datosCorrectos = false;
		Boolean usuarioActivo = false;
		Boolean existeDiagnostico = false;
		
		String resp = "";
		String nombreUser = null;
		cveUser = cveUser.toUpperCase();

		log.debug("CVEUsuario Upper Case: :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: cveUser]");
		log.debug("fSMART :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: Settings.ESTATUS_FOLIO_SMART]");
				
		if((ipServer != null && !"".equals(ipServer))&&(esnImei != null && !"".equals(esnImei))&&
			(cveUser!=null && !"".equals(cveUser))&& (clave!=null && !"".equals(clave))){
			datosCorrectos = true;
		}
		log.debug(datosCorrectos);
		if(datosCorrectos == true){
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuestaCatalogoMarcaModelo(errorIP[0],errorIP[1],ipServer);
   				}
   			}
		}		
		if("159".equals(clave)){
			claveValida = true;
		}else{
			resp = erroresFolioSmart(errorClave[0],errorClave[1]);
		}
		String[] estatusFSmart = Settings.ESTATUS_FOLIO_SMART.split(";");
			for (int i=0; i<estatusFSmart.length; i++) {
				if (idEstatus.equals(estatusFSmart[i])) {
					idEstatusValido = true;
				}
			}
			if(!idEstatusValido){
				resp = erroresFolioSmart(errorIdEstatusInvalido[0],errorIdEstatusInvalido[1]);
			}
			try {
				usuarioActivo = consultaDetalleService.activeUser(cveUser);
			} catch (Exception e) {
				e.printStackTrace();// TODO: handle exception
			}
			log.debug("Estatus del usuario es activo?: "+usuarioActivo);
			if(usuarioActivo==false){
				resp = erroresFolioSmart(usuarioInactivo[0],usuarioInactivo[1]);
			}			
		}else{
			resp =erroresFolioSmart(errorDatos[0], errorDatos[1]);
		}
		if(datosCorrectos && ipCorrecta && claveValida && idEstatusValido && usuarioActivo){
			try {
				String folio = null;
				folio = consultaDetalleService.searchLastEsnImei(esnImei);

				log.debug("Folio para insert histestatus :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folio]");
				//valide si existe diagnostico
				existeDiagnostico = consultaDetalleService.verifyDiagnostic(folio);
				
				if(existeDiagnostico){
					log.debug("SI HAY DIAGNOSTICO ############");
				}else{
					
					log.debug("NO HAY DIAGNOSTICO ############");					
					nombreUser = consultaDetalleService.getNameByCveUser(cveUser);
					//Creamos tabla diagnostico
					consultaDetalleService.insertDiagnosticToSmart(folio, nombreUser, cveUser);
				}
				
				consultaDetalleService.updateStatusToSmart(esnImei, idEstatus, folio, cveUser);
				//UPDATE LAST LOG IN
				if("SISR9001".equals(cveUser)){
				consultaDetalleService.updateLastLogIn(cveUser);
				}else{log.debug("No se actualiza fecha log in porque no es el usuario: SISR9001");}
				String successfulOperation[] ={"Éxito","Operación Exitosa."};
				resp = exitoUpdateStatusBySmart(successfulOperation[0], successfulOperation[1]);
			} catch (Exception e) {
			log.debug(e);
			}
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo updateStatusToFolioSmart()");	
		
		return resp;
	}	
	


	public String validaGarantia(
			Integer typeFolioSertec,
			String ipServer,
			String originalAssetIMEI,
			String store) throws ECACException {
		
		log.debug("Entra a metodo validaGarantia()");
		
		request = (String.format(
				  "Request validaGarantia => {typeFolioSertec:%s, ipServer:'%s', originalAssetIMEI:'%s', store:'%s'}",
				  typeFolioSertec, ipServer, originalAssetIMEI, store
				));
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("validaGarantia");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoOficina = false;
		boolean imeiCorrecto = false;
		
		String resp = "";
			
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 2 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(originalAssetIMEI != null && !"".equals(originalAssetIMEI)) &&
				(store != null && !"".equals(store))) {
			datosCorrectos = true;
			if (store.length() == 4 && store.startsWith("M") && 
					(store.startsWith("1", 1) || store.startsWith("2", 1) || store.startsWith("3", 1) || 
						store.startsWith("4", 1) || store.startsWith("5", 1) || store.startsWith("6", 1) || 
						store.startsWith("7", 1) || store.startsWith("8", 1) || store.startsWith("9", 1)) &&
					(store.startsWith("0", 2) || store.startsWith("1", 2) || store.startsWith("2", 2) || store.startsWith("3", 2) || 
						store.startsWith("4", 2) || store.startsWith("5", 2) || store.startsWith("6", 2) || 
						store.startsWith("7", 2) || store.startsWith("8", 2) || store.startsWith("9", 2) || store.startsWith("A", 2)) && 
					(store.startsWith("0", 3) || store.startsWith("1", 3) || store.startsWith("2", 3) || store.startsWith("3", 3) || 
						store.startsWith("4", 3) || store.startsWith("5", 3) || store.startsWith("6", 3) || 
						store.startsWith("7", 3) || store.startsWith("8", 3) || store.startsWith("9", 3))) {
				tipoOficina = true;
			}
		} 
			
		if (verificador(originalAssetIMEI)) {
			imeiCorrecto = true;
		}
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   					String[] ipsAsurion = Settings.IPVALIDAS_ASURION.split(";");
   					for (int j=0; j<ipsAsurion.length; j++) {
   						if (ipServer.equals(ipsAsurion[j].toString())) {
   							usuarioCrea = "ASURWEB";
   							log.debug("Entra a metodo con usuario Asurion");
   						}else{
   							usuarioCrea = "VIBSTAD";
   						}
   					}
   				} else {
   					resp = respuesta(errorIP[0],errorIP[1],originalAssetIMEI,null);
   				}
   			}
		} else {
			resp = respuesta(errorIP0[0],errorIP0[1],originalAssetIMEI,null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta(errorDat[0],errorDat[1],originalAssetIMEI,null);
		} else if (!tipoOficina) {
			resp = respuesta(errorOficina[0],errorOficina[1],originalAssetIMEI,null);
		} else if (!imeiCorrecto) {
			resp = respuesta(errorImei[0],errorImei[1],originalAssetIMEI,null);
		}
				
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoOficina && imeiCorrecto) {
			// Se inicia consulta a SAP para obtener datos a patir del imei
			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP) && 
					!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0"+store.substring(1,2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario("VIBSTAD");
				String respuestaValida = validarGarantia.consultarEsnImei(ofna, usuario, originalAssetIMEI);
				if ("success".equals(respuestaValida)) {
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} else if (validarGarantia.isBanderaEquipoRobado()) {
						resp = respuesta(errorRobado[0],errorRobado[1],originalAssetIMEI,null);
					} else {
						DatosSapVO datosSap = validarGarantia.getDatosSap();				
						if (datosSap != null)
							resp = respDatosSap(exito[0],exito[1],originalAssetIMEI, datosSap.getFechaFacturacionString(),datosSap.getFechaActivacionImeiString(), datosSap.getProcesamientoGarantia(),datosSap.getComentarioSap(), datosSap.getMaterial());
						else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,null);
					}
				}else if ("estatusA".equals(respuestaValida)){ 
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} else if (validarGarantia.isBanderaEquipoRobado()) {
						resp = respuesta(errorRobado[0],errorRobado[1],originalAssetIMEI,null);
					} else {
						DatosSapVO datosSap = validarGarantia.getDatosSap();				
						
						if (datosSap != null)
						resp = respDatosSap(exito[0],exito[1],originalAssetIMEI, datosSap.getFechaFacturacionString(),datosSap.getFechaActivacionImeiString(), "El equipo cuenta Protección Móvil Telcel" +" "+datosSap.getProcesamientoGarantia(),datosSap.getComentarioSap(), datosSap.getMaterial());
						else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,null);
					}								
				}else if ("telcelUp".equals(respuestaValida)){
					// Se validan candados de Sertec
					if (validarGarantia.isBanderaFoliosSinCerrar()) {
						resp = respuesta(errorFo[0],errorFo[1],originalAssetIMEI,null);
					} else if (validarGarantia.isBanderaEquipoRobado()) {
						resp = respuesta(errorRobado[0],errorRobado[1],originalAssetIMEI,null);
					} else {
						DatosSapVO datosSap = validarGarantia.getDatosSap();										
						if (datosSap != null)
            		    resp = respDatosSap(exito[0],exito[1],originalAssetIMEI, datosSap.getFechaFacturacionString(),datosSap.getFechaActivacionImeiString(), "El equipo cuenta con Telcel Up." +" "+datosSap.getProcesamientoGarantia(),datosSap.getComentarioSap(), datosSap.getMaterial());
						else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,null);
					}
				}
			} else {
				resp = respuesta(errorSAP[0],errorSAP[1],originalAssetIMEI,null);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		
		log.debug("Sale del metodo validaGarantia()");
		
		return resp;
	}
	
	public String solicitaEquipoSertec(
			Integer typeFolioSertec,
			String ipServer,
			String cveUsuario,
			String nombreUsuario,
			String folio) throws ECACException {
		
		log.debug("Entra al metodo solicitaEquipoSertec()");
		
		request = (String.format( "Request solicitaEquipoSertec => {typeFolioSertec:%s, ipServer:'%s', cveUsuario:'%s', nombreUsuario:'%s', folio:'%s'}",
				typeFolioSertec, ipServer, cveUsuario,  nombreUsuario, folio
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("solicitaEquipoSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
			
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 3 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario)) &&
				(nombreUsuario != null && !"".equals(nombreUsuario)) &&
				(folio != null && !"".equals(folio))) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			usuario.setNombreCompleto(nombreUsuario);
			FolioVO folioVO = new FolioVO();
			folioVO.setFolio(folio);
			if ("success".equals(solicitarEquipoaST.solicitarEquipo(usuario, folioVO))) {
				resp = respuesta2(exito[0],exito[1],folio);		
			} else {
				resp = respuesta2(errorSol[0],errorSol[1],folio);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo solicitaEquipoSertec()");
		
		return resp;
	}
	
	//Telcel Up by IMEI
	public String getDatosTelcelUpPreByImei(String imei) throws ECACException{
		log.debug("Entra al metodo getDatosTelcelUpPreByImei()");
		
		request = (String.format(
				  "Request getDatosTelcelUpPreByImei => {imei:%s}",
				  imei
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("getDatosTelcelUpPreByImei");
		reqResSertecWSVO.setRequest(request);
		
		OficinaDeVenta ofna = new OficinaDeVenta();
		ofna.setCveOficinaDeVenta("M901");
		String resp =  "";
		log.debug("OFNA: "+ofna.getCveOficinaDeVenta());		
		
		if(imei.equals(null) || "".equals(imei)){
			resp = respuestaConsultaFolioByImei(errorImeiVacio[0], errorImeiVacio[1]);
		}else{			
			if(imei.length()!= 15){
				resp = respuestaConsultaFolioByImei(errorEsnImei[0], errorEsnImei[1]);
			}else{
			String getDatos = validaGarantia(2, "191.9.10.200", imei, ofna.getCveOficinaDeVenta());
			log.debug("Respuesta procesada (length={})", getDatos != null ? getDatos.length() : 0);	
				if(!"00".equals(StringUtils.substringBetween(getDatos, "<idResp>","</idResp>"))){
				resp = respuestaConsultaFolioByImei(StringUtils.substringBetween(getDatos, "<idResp>","</idResp>"), StringUtils.substringBetween(getDatos, "<descResp>","</descResp>"));
				}else{			
					String comentarioSAP = StringUtils.substringBetween(getDatos, "<comentarioSap>","</comentarioSap>");
					//log.debug(comentarioSAP.length());
					TelcelUpPrepagoVO telcelUpPre = new TelcelUpPrepagoVO();		
					telcelUpPre.setFechaFacturacionString(StringUtils.substringBetween(getDatos, "<fechaFacturacion>","</fechaFacturacion>"));
					telcelUpPre.setMaterial7000(StringUtils.substringBetween(getDatos, "<material>","</material>"));
		
		if(comentarioSAP.contains("IMEI") || comentarioSAP.contains("imei") || comentarioSAP.contains("Imei")){			
			resp = respuestaConsultaFolioByImei(errorDatosEnviados[0], StringUtils.substringBetween(getDatos, "<comentarioSap>","</comentarioSap>"));		
		}else{
			DatosSapVO datosSap = validarGarantia.getDatosSap();
			telcelUpPre.setEsnImei(imei);

			if("nulo".equals(datosSap.getDescMarca()) || datosSap.getDescMarca() == null|| datosSap.getDescMarca().equals(null) || "null".equals(datosSap.getDescMarca())){
				telcelUpPre.setMarca("");
			}else{
				telcelUpPre.setMarca(datosSap.getDescMarca());
			}
			
			if("nulo".equals(datosSap.getDescModelo()) || datosSap.getDescModelo() == null|| datosSap.getDescModelo().equals(null) || "null".equals(datosSap.getDescModelo())){
				telcelUpPre.setModelo("");
			}else{
				telcelUpPre.setModelo(datosSap.getDescModelo());	
			}
			//Implementar lo de color
			telcelUpPre.setColor("");

			log.debug("Datos equipo recibidos - IMEI, Marca, Modelo ,Material, FechaFacturacion ::" +
					"DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getEsnImei()" +
					",telcelUpPre.getMarca(),telcelUpPre.getModelo(),telcelUpPre.getMaterial7000()," +
					"telcelUpPre.getFechaFacturacionString()]");
		
		resp = respConsTelcelUpPrepago(exito[0], exito[1], telcelUpPre);
		}
	  }
	}
  }
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo getDatosTelcelUpPreByImei()");
		return resp;
	}
	
	
	public String entregaEquipoSertec(
			Integer typeFolioSertec,
			String ipServer,
			String cveUsuario,
			String comentario,
			String folio) throws ECACException{
		
		log.debug("Entra al metodo entregaEquipoSertec()");
		request = (String.format(
				  "Request entregaEquipoSertec => {typeFolioSertec:%s, ipServer:'%s', cveUsuario:'%s', comentario:'%s', folio:'%s'}",
				  typeFolioSertec, ipServer, cveUsuario, comentario, folio
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("entregaEquipoSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 4 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario)) &&
				(comentario != null && !"".equals(comentario)) &&
				(folio != null && !"".equals(folio))) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(folio.substring(0,4));
			ofna.setRegion("0"+folio.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			
			if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, null, null, null, null, null))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {
					folioVO = (FolioVO) buscarFolios.getListaFolios().get(0);
					if (Settings.ENTREGA_A_ASESOR_CON_CAMBIO_DE_EQUIPO.equals(folioVO.getIdEstatus().toString()) || 
							Settings.ENTREGADO_ASESOR.equals(folioVO.getIdEstatus().toString()) ||
							Settings.REINGRESO.equals(folioVO.getIdEstatus().toString())) {
						// Se procede a mover el estatus del folio a Entregado
						if ("success".equals(actualizarEstatusFolio.actualizarEstatus(usuario, ofna, folioVO, comentario, false, comentario, null, Settings.ENTREGADO_CLIENTE,"0")))
							resp = respuestaImpDiag(exito[0],exito[1],folio);
						else
							resp = respuesta2(errorMov[0],errorMov[1],folio);
					} else {
						resp = respuesta2(errorEst[0],errorEst[1],folio);
					}
				} else {
					resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo entregaEquipoSertec()");
		
		return resp;
	}
	
	public String cancelaFolioSertec(
			Integer typeFolioSertec,
			String ipServer,
			String cveUsuario,
			String comentario,
			String folio) throws ECACException{
		
		log.debug("Entra al metodo cancelaFolioSertec()");
		request = (String.format(
				  "Request cancelaFolioSertec => {typeFolioSertec:%s, ipServer:'%s', cveUsuario:'%s', comentario:'%s',folio:%s}",
				  typeFolioSertec, ipServer, cveUsuario, comentario, folio
				  ));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("cancelaFolioSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean usuarioValido = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 5 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario)) &&
				(comentario != null && !"".equals(comentario)) &&
				(folio != null && !"".equals(folio))) {
			datosCorrectos = true;
		} 
		
		// Valida si el usuario puede cancelar el folio
		if (usuarioCreoFolio(cveUsuario, folio)) {
			usuarioValido = true;
		} else if (usuarioEsJefe(cveUsuario, folio.substring(0,4))) {
			usuarioValido = true;
		}
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		if (!usuarioValido) {
			resp = respuesta2(errorUser[0],errorUser[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && usuarioValido) {
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(folio.substring(0,4));
			ofna.setRegion("0"+folio.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			
			if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, null, null, null, null, null))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {
					folioVO = (FolioVO) buscarFolios.getListaFolios().get(0);
					// Se procede a mover el estatus del folio a Cancelado
					if ("success".equals(actualizarEstatusFolio.actualizarEstatus(usuario, ofna, folioVO, comentario, false, comentario, null, Settings.CANCELADO,"0")))
						resp = respuesta2(exito[0],exito[1],folio);
					else
						resp = respuesta2(errorCancelar[0],errorCancelar[1],folio);
				} else {
					resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo cancelaFolioSertec()");
		
		return resp;
	}
	
	public String avanzaFolioSertec(
			Integer typeFolioSertec,
			String ipServer,
			String cveUsuario,
			String comentario,
			String folio,
			String idEstatus) throws ECACException{
		
		log.debug("Entra a metodo avanzaFolioSertec()");
		request = (String.format(
				  "Request avanzaFolioSertec => {typeFolioSertec:%s, ipServer:'%s', cveUsuario:'%s', cveUsuario:'%s',folio:%s, idEstatus:'%s'}",
				  typeFolioSertec, ipServer, cveUsuario, cveUsuario, folio, idEstatus
				));
		
		reqResSertecWSVO.setTipoFolioSertec(typeFolioSertec);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("avanzaFolioSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean estatusValido = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (typeFolioSertec == 5 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario)) &&
				(comentario != null && !"".equals(comentario)) &&
				(folio != null && !"".equals(folio)) &&
				(idEstatus != null )) {
			datosCorrectos = true;
		} 
		
		// Valida los estatus a los que se avanzara el folio
		if (Settings.ENTREGA_FACTURA.equals(idEstatus) || 
				Settings.ENTREGA_DE_INFORMACION.equals(idEstatus) || 
				Settings.CLIENTE_RECHAZA_REPARACION.equals(idEstatus) ||
				Settings.CLIENTE_ACEPTA_CONDICIONES.equals(idEstatus)) {
			estatusValido = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		if (!estatusValido) {
			resp = respuesta2(errorUser[0],errorUser[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && estatusValido) {
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(folio.substring(0,4));
			ofna.setRegion("0"+folio.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			
			if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, null, null, null, null, null))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {
					folioVO = (FolioVO) buscarFolios.getListaFolios().get(0);
					// Se procede a mover el estatus del folio a Cancelado
					if ("success".equals(actualizarEstatusFolio.actualizarEstatus(usuario, ofna, folioVO, comentario, false, comentario, null, idEstatus,"0")))
						resp = respuesta2(exito[0],exito[1],folio);
					else
						resp = respuesta2(errorCancelar[0],errorCancelar[1],folio);
				} else {
					resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo avanzaFolioSertec()");
		
		
		return resp;
	}
	
	public String consultaFolioSertec(
			String ipServer,
			String cveUsuario,
			String store,
			String folio,
			String originalAssetIMEI,
			String mobileDeviceNumber) throws ECACException {
		
		log.debug("Entra al metodo consultaFolioSertec() - x debug EDER");
		request = (String.format(
				  "Request consultaFolioSertec => {ipServer:%s, cveUsuario:'%s', store:'%s', folio:'%s', originalAssetIMEI:'%s', mobileDeviceNumber:'%s'}",
				  ipServer, cveUsuario, store,  folio, originalAssetIMEI, mobileDeviceNumber
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoOficina = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if ((ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario))) {
			datosCorrectos = true;
			tipoOficina = true;
			log.debug("1. datosCorrectos: " + datosCorrectos + "tipoOficina: " + tipoOficina);
			
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}

			log.debug("ipServer :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: ipServer]");
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
			log.debug("1. datosCorrectos: " + datosCorrectos );
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoOficina) {
			log.debug("1. Se inicia las consultas del WS " );
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(store);
			ofna.setRegion("0"+store.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			DiagnosticoVO diagnosticoVO = null;
			
			if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, originalAssetIMEI, mobileDeviceNumber, null, null, null))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {
					//if (buscarFolios.getListaFolios().size() <= 1) {
					resp = "<SertecWS><idResp>"+exito[0]+"</idResp><descResp>"+exito[1]+"</descResp>";
					for (int i=0; i<buscarFolios.getListaFolios().size(); i++) {
						folioVO = (FolioVO) buscarFolios.getListaFolios().get(i);
						try {
							diagnosticoVO = consultaDetalleService.consultarDiagnostico(folioVO.getFolio());
							if (diagnosticoVO != null) {
								resp += respuesta7(folioVO.getFolio(),folioVO.getEsnImei(),folioVO.getIdEstatus(),folioVO.getDescEstatus(),folioVO.getTelefono(),
									folioVO.getCliente(),folioVO.getFalla(),folioVO.getAccesorios(),diagnosticoVO.getDescFalla(),
									diagnosticoVO.getDiagnostico(),diagnosticoVO.getFechaDiagnosticoStringLarge(),
									diagnosticoVO.getFechaReparacionStringLarge(),diagnosticoVO.getReparacion(),
									diagnosticoVO.getDescTipoReparacion(),diagnosticoVO.getCostoCotizacion()+"",
									diagnosticoVO.getCosto()+"",diagnosticoVO.getCostoIva()+"",diagnosticoVO.getDescGarantia(),
									diagnosticoVO.getComentarioGarantia(),folioVO.getFechaPrestamoString(), folioVO.getCalimid(), folioVO.getFolioAsurion(),
									folioVO.getPaymentStatus(), folioVO.getPaymentDate());
							} else {
								resp += respuesta7(folioVO.getFolio(),folioVO.getEsnImei(),folioVO.getIdEstatus(),folioVO.getDescEstatus(),folioVO.getTelefono(),
									folioVO.getCliente(),folioVO.getFalla(),folioVO.getAccesorios(),
									null,null,null,null,null,null,null,null,null,null,null,folioVO.getFechaPrestamoString(), folioVO.getCalimid(), folioVO.getFolioAsurion(),
									folioVO.getPaymentStatus(), folioVO.getPaymentDate());
							}
						} catch (ECACException e) {
							resp += respuesta7(folioVO.getFolio(),folioVO.getEsnImei(),folioVO.getIdEstatus(),folioVO.getDescEstatus(),folioVO.getTelefono(),
									folioVO.getCliente(),folioVO.getFalla(),folioVO.getAccesorios(),
									null,null,null,null,null,null,null,null,null,null,null,folioVO.getFechaPrestamoString(), folioVO.getCalimid(), folioVO.getFolioAsurion(),
									folioVO.getPaymentStatus(), folioVO.getPaymentDate());
							//resp = respuesta2(errorBusq[0],errorBusq[1],folio);
							e.printStackTrace();
						}
					}
					resp += "</SertecWS>";
					/*} else {
						resp = respuesta5(exito[0],exito[1],buscarFolios.getListaFolios());
					}*/
				} else {
					resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaFolioSertec()");
		
		return resp;
	}
	
	//Consulta Folio BES
	public String consultaFolioBES(
			String ipServer,
			String cveUsuario,
			String store,
			String folio,
			String originalAssetIMEI,
			String mobileDeviceNumber) throws ECACException {
		
		log.debug("Entra a metodo consultaFolioBES()");
		request = (String.format(
				  "Request consultaFolioBES => {ipServer:%s, cveUsuario:'%s', store:'%s', folio:'%s',originalAssetIMEI:%s, mobileDeviceNumber:'%s'}",
				  ipServer, cveUsuario, store, folio, originalAssetIMEI, mobileDeviceNumber));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioBES");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = true;
		boolean datosCorrectos = true;
		boolean tipoOficina = true;
		String almacenECAC = "";
		
		String resp = "";
				
		 
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoOficina) {
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(store);
			ofna.setRegion("0"+store.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			FolioVO folioVOBes = null;
			DiagnosticoVO diagnosticoVO = null;
			TelcelUpPrepagoVO telcelUpPre = null;
			String apto = "0";
			if(!"".equals(folio)){
				try {
					//folio = originalAssetIMEI;
					apto = consultaFolioService.consultarFoliosInvalido(folio);
					diagnosticoVO = consultaDetalleService.consultarDiagnostico(folio);
					DatosSapVO datosSap = null;
					if(diagnosticoVO.getNuevoEsnImei()!=null && !"".equals(diagnosticoVO.getNuevoEsnImei())){
						String imei = diagnosticoVO.getNuevoEsnImei();
						datosSap = validarGarantia.consultarEsnImeiExtranet(ofna,imei);
						telcelUpPre = new TelcelUpPrepagoVO();																						
						telcelUpPre.setEsnImei(imei);
						telcelUpPre.setMaterial7000(datosSap.getMaterial());
					}						
					if(datosSap!=null){
						if("nulo".equals(datosSap.getDescMarca()) || datosSap.getDescMarca() == null|| datosSap.getDescMarca().equals(null) || "null".equals(datosSap.getDescMarca())){
							telcelUpPre.setMarca("");
						}else{
							telcelUpPre.setMarca(datosSap.getDescMarca());
							log.debug("Marca :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getMarca()]");
						}
						
						if("nulo".equals(datosSap.getDescModelo()) || datosSap.getDescModelo() == null|| datosSap.getDescModelo().equals(null) || "null".equals(datosSap.getDescModelo())){
							telcelUpPre.setModelo("");
						}else{
							telcelUpPre.setModelo(datosSap.getDescModelo());
							log.debug("Modelo :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getModelo()]");
						}
						
						
							almacenECAC = folio.substring(0, 4) + "-" +  "C000";
			
						
					
					}else{
						telcelUpPre = new TelcelUpPrepagoVO();
						telcelUpPre.setMarca("");
						telcelUpPre.setModelo("");
					}
					
				} catch (ECACException e) {
					// TODO Bloque catch generado automáticamente
					e.printStackTrace();
				}/* catch (SQLException e) {
					// TODO Bloque catch generado automáticamente
					e.printStackTrace();
				}*/					
				if("1".equals(apto)){
					resp = "<SertecWS><idResp>"+exito[0]+"</idResp><descResp>"+exito[1]+"</descResp>";																	
					resp += respuestaBESAcc(folio,diagnosticoVO,telcelUpPre,almacenECAC);																										
					resp += "</SertecWS>";
				}else{
					resp = "<SertecWS><idResp>"+"11"+"</idResp><descResp>"+"FALSE"+"</descResp>";
					resp += respuestaBESAcc(folio,diagnosticoVO,telcelUpPre,almacenECAC);					
					resp += "</SertecWS>";
				}	
				
				
			}else if ("success".equals(buscarFolios.buscarFoliosBES(originalAssetIMEI))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {					
					folioVO = (FolioVO) buscarFolios.getListaFolios().get(0);	
					buscarFolios.buscarFolio(folioVO.getFolio());
					folioVOBes = (FolioVO) buscarFolios.getListaFolios().get(0);
					folioVOBes.setEsnImei(originalAssetIMEI);
					apto = "0";
					try {
						apto = consultaFolioService.consultarFoliosInvalido(folioVOBes.getFolio());
						diagnosticoVO = consultaDetalleService.consultarDiagnostico(folioVOBes.getFolio());
						DatosSapVO datosSap = null;
						if(diagnosticoVO.getNuevoEsnImei()!=null && !"".equals(diagnosticoVO.getNuevoEsnImei())){
							String imei = diagnosticoVO.getNuevoEsnImei();
							datosSap = validarGarantia.consultarEsnImeiExtranet(ofna,imei);
							telcelUpPre = new TelcelUpPrepagoVO();																						
							telcelUpPre.setEsnImei(imei);
							telcelUpPre.setMaterial7000(datosSap.getMaterial());
						}						
						if(datosSap!=null){
							if("nulo".equals(datosSap.getDescMarca()) || datosSap.getDescMarca() == null|| datosSap.getDescMarca().equals(null) || "null".equals(datosSap.getDescMarca())){
								telcelUpPre.setMarca("");
							}else{
								telcelUpPre.setMarca(datosSap.getDescMarca());
								log.debug("Marca :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getMarca()]");
							}
							
							if("nulo".equals(datosSap.getDescModelo()) || datosSap.getDescModelo() == null|| datosSap.getDescModelo().equals(null) || "null".equals(datosSap.getDescModelo())){
								telcelUpPre.setModelo("");
							}else{
								telcelUpPre.setModelo(datosSap.getDescModelo());
								log.debug("Modelo :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getModelo()]");
							}
							
							/*String almacen = consultaDetalleService.consultaAlmacenECAC(folioVOBes.getFolio().substring(0, 4));	
							if(!"".equals(almacen)){
								almacenECAC = folioVOBes.getFolio().substring(0, 4) + "-" +  almacen;
							}else{*/
								almacenECAC = folioVOBes.getFolio().substring(0, 4) + "-" +  "C000";
							//}
							
						
						}else{
							telcelUpPre = new TelcelUpPrepagoVO();
							telcelUpPre.setMarca("");
							telcelUpPre.setModelo("");
						}
						
					} catch (ECACException e) {
						// TODO Bloque catch generado automáticamente
						e.printStackTrace();
					}/* catch (SQLException e) {
						// TODO Bloque catch generado automáticamente
						e.printStackTrace();
					}*/					
					if("1".equals(apto)){
						resp = "<SertecWS><idResp>"+exito[0]+"</idResp><descResp>"+exito[1]+"</descResp>";																	
						resp += respuestaBES(folioVOBes,diagnosticoVO,telcelUpPre,almacenECAC);																										
						resp += "</SertecWS>";
					}else{
						resp = "<SertecWS><idResp>"+"11"+"</idResp><descResp>"+"FALSE"+"</descResp>";
						resp += respuestaBES(folioVOBes,diagnosticoVO,telcelUpPre,almacenECAC);					
						resp += "</SertecWS>";
					}																			
				} else {					
					resp = "<SertecWS><idResp>"+errorEsnImeiVacio[0]+"</idResp><descResp>"+errorEsnImeiVacio[1]+"</descResp>";															
					resp += "</SertecWS>";
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
				
			
			
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaFolioSertec()");
		
		return resp;
	}
	
	public String consultaBasicaBES(
			String esnImei,
			String cveUsuario) throws ECACException {
		
		Boolean imeiExiste = false;
		Boolean usuarioValido = false;
		
		log.debug("Entra al metodo consultaBasicaBES()");
		
		request = (String.format(
				  "Request consultaBasicaBES => {telefono:%s, imei:'%s'}",
				  esnImei, cveUsuario 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("consultaBasicaBES");
		reqResSertecWSVO.setRequest(request);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		
		//Valida que los parámetros de entrada no sean: nulos, vacíos o '?'
		if (esNullOrEmptyOrQuestionMark(esnImei) || esNullOrEmptyOrQuestionMark(cveUsuario)) {
	        throw new IllegalArgumentException("Los campos 'esnImei' y 'cveUsuario' son obligatorios.");
	    }
		try {
			imeiExiste = consultaDetalleService.imeiExist(esnImei);
			log.debug("existe el IMEI: " + imeiExiste);
			usuarioValido = consultaDetalleService.activeUser(cveUsuario);
			log.debug("es usuario valido: " + usuarioValido);
			
		} catch (Exception e) {
			e.printStackTrace();// TODO: handle exception
		}
		
		//Valida que el IMEI exista en la BD
		if (imeiExiste == false){
			 throw new IllegalArgumentException("El IMEI no existe en Base de datos.");
		}
		
		//Valida que el usuario está activo en Sertec
		if (usuarioValido == false){
			throw new IllegalArgumentException("Usuario no válido. Contácte al administrador de Sertec.");
		}
		
		FolioVO folio = new FolioVO();
		
		try {
			folio = consultaDetalleService.consultaBasicaBes(esnImei);
			log.debug("folio: " + folio);
		} catch (ECACException e) {
			// TODO Auto-generated catch block
			log.error("Mensaje", e);
		}
		
		if (folio.getFolio() == null || folio.getTelefono() == null || folio.getFechaAlta() == null || folio.getUsuarioAlta() == null) {
	        throw new RuntimeException("La información obtenida de la base de datos es incompleta o nula.");
	    }
		
		String resp = "<SertecWS>" + respuestaConsultaBasicaBes(folio) +"</SertecWS>";
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		
		log.debug("Sale del metodo consultaBasicaBES()");
		return "<SertecWS>" + respuestaConsultaBasicaBes(folio) +"</SertecWS>";
	}


	private String respuestaConsultaBasicaBes(FolioVO folio) {
		String respuesta;
		respuesta = "<folio>"+ folio.getFolio() +"</folio>" + 
					 "<contactLogType>" + "S" + "</contactLogType>" +
				     "<telefono>"+ folio.getTelefono() +"</telefono>" + 
					 "<channelId>" + 638 + "</channelId>" +
				     "<mediaTypeId>" + 4 + "</mediaTypeId>" +
					 "<directionFlag>" + 1 + "</directionFlag>" +
				     "<manualFlag>" + 1 + "</manualFlag>" + 
					 "<contactContent>" + "Servicio Técnico" + "</contactContent>" +
				     "<reasonId>" + 5 + "</reasonId>" + 
				     "<fechaAlta>"+ folio.getFechaAlta().toString() +"</fechaAlta>" + 
				     "<usuarioAlta>"+ folio.getUsuarioAlta() +"</usuarioAlta>" +
				     "<cveOficina>"+ folio.getCveOficinaDeVentas() + " | " + folio.getNombreOfVentas().substring(folio.getNombreOfVentas().indexOf(')') + 1).trim() +"</cveOficina>";

		return respuesta;
	}
	
	private boolean esNullOrEmptyOrQuestionMark(String input) {
	    return input == null || input.isEmpty() || "?".equals(input.trim());
	}
	
	public String consultaParaEditar(
			String ipServer,
			String cveUsuario,
			String store,
			String folio) throws ECACException {
		
		log.debug("Entra al metodo consultaParaEditar()");
		
		request = (String.format(
				  "Request consultaParaEditar => {ipServer:%s, cveUsuario:'%s', store:'%s', folio:'%s'}",
				  ipServer, cveUsuario, store, folio
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaParaEditar");
		reqResSertecWSVO.setRequest(request);
		
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		boolean tipoOficina = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if ((ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario)) &&
				(store != null && !"".equals(store))) {
			datosCorrectos = true;
			if (store.length() == 4 && store.startsWith("M") && 
					(store.startsWith("1", 1) || store.startsWith("2", 1) || store.startsWith("3", 1) || 
						store.startsWith("4", 1) || store.startsWith("5", 1) || store.startsWith("6", 1) || 
						store.startsWith("7", 1) || store.startsWith("8", 1) || store.startsWith("9", 1)) &&
					(store.startsWith("0", 2) || store.startsWith("1", 2) || store.startsWith("2", 2) || store.startsWith("3", 2) || 
						store.startsWith("4", 2) || store.startsWith("5", 2) || store.startsWith("6", 2) || 
						store.startsWith("7", 2) || store.startsWith("8", 2) || store.startsWith("9", 2)) && 
					(store.startsWith("0", 3) || store.startsWith("1", 3) || store.startsWith("2", 3) || store.startsWith("3", 3) || 
						store.startsWith("4", 3) || store.startsWith("5", 3) || store.startsWith("6", 3) || 
						store.startsWith("7", 3) || store.startsWith("8", 3) || store.startsWith("9", 3))) {
				tipoOficina = true;
			}
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos && tipoOficina) {
			OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setClave(store);
			ofna.setRegion("0"+store.substring(1,2));
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			FolioVO folioVO = null;
			
			if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, null, null, null, null, null))) {
				if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {					
					folioVO = (FolioVO) buscarFolios.getListaFolios().get(0);
					resp = respuesta8(folioVO.getFolio(),folioVO.getCveMarca(),folioVO.getDescMarca(),folioVO.getCveModelo(),
							folioVO.getTelefono(),folioVO.getCliente(),folioVO.getTelCon1(),folioVO.getTelCon2(),
							folioVO.getEmail(),folioVO.getIccid(),folioVO.getFalla(),folioVO.getAccesorios(),
							folioVO.getDescCarcaza(),folioVO.getDescDisplay(),folioVO.getDescTeclado(), folioVO.getDescAntena(),
							folioVO.getDescCamaraT(),folioVO.getDescBotonesL(),folioVO.getDescSensorH(),
							folioVO.getDescEdoFisico());
				} else {
					resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
				}
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaParaEditar()");
		
		return resp;
	}
	
	public String editaFolioSertec(
			String ipServer,
			String cveUsuario,
			String nombreUsuario,
			String folio,
			String cveMarca, 
			String modelo, 
			String telefono, 
			String nombre, 
			String telContacto1, 
			String telContacto2, 
			String email, 
			String iccid, 
			String falla, 
			String accesorios, 
			String carcaza, 
			String display, 
			String teclado,
			String camarat, 
			String botonesl, 
			String sensorh,
			String antena) throws ECACException {
		
		log.debug("Entra al metodo editaFolioSertec()");
		request = (String.format(
				  "Request editaFolioSertec => {ipServer:%s, cveUsuario:'%s', nombreUsuario:'%s', folio:'%s', cveMarca:'%s', modelo:'%s', telefono:'%s', nombre:'%s', telContacto1:'%s', "
				  + "telContacto2:'%s', email:'%s', iccid:'%s', falla:'%s', accesorios:'%s', carcaza:'%s', display:'%s', teclado:'%s', camarat:'%s', botonesl:'%s', sensorh:'%s', antena:'%s'}",
				  ipServer, cveUsuario, nombreUsuario,  folio, cveMarca, modelo, telefono, nombre, telContacto1, telContacto2, email, iccid, falla, accesorios, carcaza, display, teclado,
				  camarat, botonesl, sensorh, antena
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("editaFolioSertec");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if ((ipServer != null && !"".equals(ipServer)) &&
				(cveUsuario != null && !"".equals(cveUsuario))) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			Usuario usuario = new Usuario();
			usuario.setCveUsuario(cveUsuario);
			
			if ("success".equals(actualizarEstatusFolio.editaFolio(folio,cveUsuario,nombreUsuario,cveMarca,modelo,telefono,
					nombre,telContacto1,telContacto2,email,iccid,falla,accesorios,carcaza,display,teclado,antena, camarat, botonesl, sensorh))) {
				resp = respuesta2(exito[0],exito[1],folio);
			} else { 
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo EditaFolioSertec()");
		
		return resp;
	}
	
	public String consultaComentarios(
			String ipServer,
			String folio) throws ECACException {
		
		log.debug("Entra al metodo consultaComentarios()");
		request = (String.format(
				  "Request consultaComentarios => {ipServer:%s, folio:'%s'}",
				  ipServer, folio
				  ));
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaComentarios");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if ((ipServer != null && !"".equals(ipServer))) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],folio);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],folio);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],folio);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {		
			try {
				if ("success".equals(consultaDetalleService.consultaHistoricoEstatus(folio))) {
					if (consultaDetalleService.getHistoricoEstatus() != null && !consultaDetalleService.getHistoricoEstatus().isEmpty()) {
						if ("success".equals(consultaDetalleService.consultaComentarios(folio))) {
							if (consultaDetalleService.getComentarios() != null && !consultaDetalleService.getComentarios().isEmpty()) {
								resp = respuesta6(exito[0],exito[1],consultaDetalleService.getHistoricoEstatus(),consultaDetalleService.getComentarios());
							} else {
								resp = respuesta6(exito[0],exito[1],consultaDetalleService.getHistoricoEstatus(),null);
							}
						} else {
							resp = respuesta6(exito[0],exito[1],consultaDetalleService.getHistoricoEstatus(),null);
						}
					} else {
						resp = respuesta2(errorEmpty[0],errorEmpty[1],folio);
					}
				} else { 
					resp = respuesta2(errorBusq[0],errorBusq[1],folio);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq[0],errorBusq[1],folio);
				e.printStackTrace();
			}
		}

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaComentarios()");
		
		return resp;
	}
	
	public String consultaOficinasDeVenta(
			Integer clave,
			String ipServer,
			Integer region) throws ECACException{
		
		log.debug("Entra al metodo consultaOficinasDeVenta()");
		request = (String.format(
				  "Request consultaOficinasDeVenta => {clave:%s, ipServer:'%s', region:'%s'}",
				  clave, ipServer, region 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaOficinasDeVenta");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (clave == 159 && 
				(ipServer != null && !"".equals(ipServer)) &&
				(region != null && region > 0 && region < 10)) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],null);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],null);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			try {
				List oficinas = consultaDetalleService.consultarOficinasDeVenta(region);
				if (oficinas != null && !oficinas.isEmpty()) {
					resp = respuesta4(oficinas);
				} else {
					resp = respuesta2(errorEmpty2[0],errorEmpty2[1],null);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq2[0],errorBusq2[1],null);
				e.printStackTrace();
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaOficinasDeVenta()");
		return resp;
	}
	
	public String consultaMarcas(
			Integer clave,
			String ipServer) throws ECACException{
		
		log.debug("Entra al metodo consultaMarcas()");
		request = (String.format(
				  "Request consultaMarcas => {clave:%s, ipServer:'%s'}",
				  clave, ipServer 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaMarcas");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		
		String resp = "";
		
		// Valida los parametros recibidos por el WS
		if (clave == 159 && 
				(ipServer != null && !"".equals(ipServer))) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
   			for (int i=0; i<ipsValidas.length; i++) {
   				if (ipServer.equals(ipsValidas[i].toString())) {
   					ipCorrecta = true;
   				} else {
   					resp = respuesta2(errorIP[0],errorIP[1],null);
   				}
   			}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],null);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			try {
				List marcas = consultaDetalleService.consultaMarcas();
				if (marcas != null && !marcas.isEmpty()) {
					resp = respuesta9(marcas);
				} else {
					resp = respuesta2(errorEmpty2[0],errorEmpty2[1],null);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq2[0],errorBusq2[1],null);
				e.printStackTrace();
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaMarcas()");
		
		return resp;
	}
	//MTE
	public String consultaFolioEnvioCorreo(
		String folio,
		String correos,
		String empresa,
		String idempresa,
		Integer clave,
		String ipServer,
		String fechaInicial,
		String fechaFinal,
		Integer ordenamiento,
		String paginado) throws ECACException{
		log.debug("Entra al metodo consultaFolioEnvioCorreo()");
		request = (String.format(
				  "Request cambioIMEI => {folio:%s, correos:'%s', empresa:'%s', idempresa:'%s', clave:'%s', ipServer:'%s', fechaInicial:'%s', fechaFinal:'%s', ordenamiento:'%s', paginado:'%s'}",
				  folio, correos, empresa, idempresa, clave, ipServer, fechaInicial, fechaFinal, ordenamiento, paginado
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioEnvioCorreo");
		reqResSertecWSVO.setRequest(request);
		
	
	boolean ipCorrecta = false;
	boolean datosCorrectos = false;
	String resp = "";	

	if (clave == 159 && 
			(ipServer != null && !"".equals(ipServer)) 
			             && folio.length()==13) {
		datosCorrectos = true;
	} 
	
	// Valida IP para permitir el ingreso
	if (Util.isValidIp(ipServer)) {
			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
			for (int i=0; i<ipsValidas.length; i++) {
				if (ipServer.equals(ipsValidas[i].toString())) {
					ipCorrecta = true;
				} else {
					resp = respuesta2(errorIP[0],errorIP[1],null);
				}
			}
	} else {
		resp = respuesta2(errorIP0[0],errorIP0[1],null);
	}
	
	if (!datosCorrectos) {
		resp = respuesta2(errorDat[0],errorDat[1],null);
	}
	if(folio.length() != 13){
		resp = respuesta2(errorFolio[0],errorFolio[1],null);
	}
	
	if("".equals(fechaInicial) && !"".equals(fechaFinal)){
		resp = respuesta2(errorFechaInicialVacia[0],errorFechaInicialVacia[1],null);
	}
	
	if(!"".equals(fechaInicial) && "".equals(fechaFinal)){
		resp = respuesta2(errorFechaFinalVacia[0],errorFechaFinalVacia[1],null);
	}

	// Se inicia las consultas del WS
	if (ipCorrecta && datosCorrectos) {
		try {
			List foliosMTE = consultaDetalleService.consultaFolioParaEnviarPorCorreo(folio,ordenamiento, fechaInicial, fechaFinal, empresa, idempresa);
			if (foliosMTE != null && !foliosMTE.isEmpty()) {
				resp = respuestaConsultaFolioEnvioCorreo(foliosMTE, correos);
			} else {
				resp = respuesta2(errorFolioVacio[0],errorFolioVacio[1],null);
			}
		} catch (ECACException e) {
			resp = respuesta2(errorBusq2[0],errorBusq2[1],null);
			e.printStackTrace();
		}
	}
	log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
	reqResSertecWSVO.setResponse(resp);
	reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
	log.debug("Sale del metodo consultaFolioEnvioCorreo()");
	
	return resp;
}
	//MTE
	public String consultaFolioHist(
			String folio,
			String empresa,
			String idempresa,
			Integer clave,
			String ipServer) throws ECACException{
			
		log.debug("Entra al metodo consultaFolioHist()");
		request = (String.format(
				  "Request consultaFolioHist => {folio:%s, empresa:'%s', idempresa:'%s', clave:'%s', ipServer:'%s'}",
				  folio, empresa, idempresa, clave, ipServer
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioHist");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		String resp = "";	

		if (clave == 159 && 
				(ipServer != null && !"".equals(ipServer)) 
				             && folio.length()==13) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
				String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
				log.debug(ipsValidas);
				for (int i=0; i<ipsValidas.length; i++) {
					if (ipServer.equals(ipsValidas[i].toString())) {
						ipCorrecta = true;
					} else {
						resp = respuesta2(errorIP[0],errorIP[1],null);
					}
				}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],null);
		}
		if(folio.length() != 13){
			resp = respuesta2(errorFolio[0],errorFolio[1],null);
		}				

		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {			
			try {
				FolioVO foliosMTE = consultaDetalleService.consultaFolioMTE(folio, empresa, idempresa);
				List histFolioMTE = consultaDetalleService.consultaHistFolio(folio, empresa, idempresa);
				if (foliosMTE != null && histFolioMTE != null && !histFolioMTE.isEmpty()) {
					resp = respuestaFolioHist(foliosMTE, histFolioMTE);
				} else {
					resp = respuesta2(errorFolioVacio[0],errorFolioVacio[1],null);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq2[0],errorBusq2[1],null);
				e.printStackTrace();
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaFolioHist()");
		
		return resp;
	}
	//MTE
	public String consultaFolioPDF(
			String folio,			
			String empresa,
			String idempresa,
			String correos,
			Integer clave,
			String ipServer) throws ECACException{
			
		log.debug("Entra al metodo consultaFolioPDF()");
		request = (String.format(
				  "Request consultaFolioPDF => {folio:%s, empresa:'%s', idempresa:'%s', correos:'%s', clave:'%s', ipServer:'%s'}",
				  folio, empresa, idempresa,  correos, clave, ipServer
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFolioPDF");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		String resp = "";	

		if (clave == 159 && 
				(ipServer != null && !"".equals(ipServer)) 
				             && folio.length()==13) {
			datosCorrectos = true;
		} 
		
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
				String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
				for (int i=0; i<ipsValidas.length; i++) {
					if (ipServer.equals(ipsValidas[i].toString())) {
						ipCorrecta = true;
					} else {
						resp = respuesta2(errorIP[0],errorIP[1],null);
					}
				}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],null);
		}
		if(folio.length() != 13){
			resp = respuesta2(errorFolio[0],errorFolio[1],null);
		}
				

		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			try {
				FolioVO foliosMTE = consultaDetalleService.consultaFolioMTE(folio, empresa, idempresa);
				List histFolioMTE = consultaDetalleService.consultaHistFolioPDF(folio, empresa, idempresa);
				if (foliosMTE != null && histFolioMTE != null && !histFolioMTE.isEmpty()) {
					resp = respuestaEnvioPDF(foliosMTE, correos,histFolioMTE, empresa);
				} else {
					resp = "<SertecWS><folioSertec><respuesta>" + "ERROR" + "</respuesta></folioSertec></SertecWS>";
				}
			} catch (ECACException e) {
				resp = "<SertecWS><folioSertec><respuesta>" + "ERROR" + "</respuesta></folioSertec></SertecWS>";
				e.printStackTrace();
			} 
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaFolioPDF()");
		
		return resp;
	}

	public String consultaFechasEnvioCorreo(
			String fechaInicial,
			String fechaFinal,
			String correos,
			String empresa,
			String idempresa,
			Integer clave,
			String ipServer,
			String estatus,
			Integer ordenamiento,
			Integer criterioOrdenamiento,
			String paginado,
			String numPgina) throws ECACException{
			
		log.debug("Entra al metodo consultaFechasEnvioCorreo()");
		request = (String.format(
				  "Request consultaFechasEnvioCorreo => {fechaInicial:%s, fechaFinal:'%s', correos:'%s', empresa:'%s',idempresa:%s, clave:'%s', ipServer:'%s', estatus:'%s',"
				  + "ordenamiento:%s, criterioOrdenamiento:'%s', paginado:'%s', numPgina:'%s'}",
				  fechaInicial, fechaFinal, correos, empresa, idempresa, clave, ipServer, estatus, ordenamiento, criterioOrdenamiento, paginado, numPgina
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultaFechasEnvioCorreo");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		String resp = "";
		if (clave == 159 && 
				(ipServer != null && !"".equals(ipServer)) 
				             && !"".equals(fechaInicial) && !"".equals(fechaFinal)
				             &&fechaInicial.length()==10 && fechaFinal.length()==10) {
			datosCorrectos = true;
		} 
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
				String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
				for (int i=0; i<ipsValidas.length; i++) {
					if (ipServer.equals(ipsValidas[i].toString())) {
						ipCorrecta = true;
					} else {
						resp = respuesta2(errorIP[0],errorIP[1],null);
					}
				}
		} else {
			resp = respuesta2(errorIP0[0],errorIP0[1],null);
		}
		
		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0],errorDat[1],null);
		}
		if("".equals(fechaInicial)){
			resp = respuesta2(errorFechaInicialVacia[0],errorFechaInicialVacia[1],null);
		}
		if("".equals(fechaFinal)){
			resp = respuesta2(errorFechaFinalVacia[0],errorFechaFinalVacia[1],null);
		}
		if("".equals(fechaInicial) && "".equals(fechaFinal)){
			resp = respuesta2(errorFechasVacias[0],errorFechasVacias[1],null);
		}
		if(fechaInicial.length()!=10){
			resp = respuesta2(errorFormatoFechaInicial[0], errorFormatoFechaInicial[1], null);
		}
		if(fechaFinal.length()!=10){
			resp = respuesta2(errorFormatoFechaFinal[0], errorFormatoFechaFinal[1], null);
		}
		if(fechaInicial.length()!=10 && fechaFinal.length()!=10){
			resp = respuesta2(errorDatosEnviados[0], errorDatosEnviados[1], null);
		}
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			try {
				//Go to Cadena
				int currentPage = Integer.valueOf(numPgina);
				int pageSize  = Integer.valueOf(paginado);
				int firstElement = Math.max((pageSize * (currentPage - 1)) + 1, 1);
				int lastElement = firstElement + pageSize - 1;
				
				List foliosMTE = consultaDetalleService.consultaFechasParaEnviarPorCorreo(fechaInicial, fechaFinal, empresa, ordenamiento, criterioOrdenamiento, firstElement, lastElement,estatus, idempresa);
				if (foliosMTE != null && !foliosMTE.isEmpty()) {
					resp = respuestaConsultaFechasEnvioCorreo(foliosMTE, correos, empresa, firstElement, lastElement);
				} else {
					resp = respuesta2(noDatos[0],noDatos[1],null);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorFormatoFechas[0],errorFormatoFechas[1],null);
				e.printStackTrace();
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaFechasEnvioCorreo()");
		
		return resp;
	}

	public String consultarEsnImeiEnvioCorreo(
			String esnImei,
			String correos,
			String empresa,
			String idempresa,
			Integer clave,
			String ipServer,
			String fechaInicial,
			String fechaFinal,
			Integer ordenamiento,
			Integer criterioOrdenamiento,
			String paginado,
			String numPgina) throws ECACException {
		log.debug("Entra al metodo consultarEsnImeiEnvioCorreo()");
		request = (String.format(
				  "Request cambioIMEI => {esnImei:%s, correos:'%s', empresa:'%s', idempresa:'%s', clave:'%s', ipServer:'%s', fechaInicial:'%s', fechaFinal:'%s', ordenamiento:'%s', "
				  + "criterioOrdenamiento:'%s', paginado:'%s', numPgina:'%s'}",
				  esnImei, correos, empresa, idempresa, clave, ipServer, fechaInicial, fechaFinal, ordenamiento, criterioOrdenamiento, paginado, numPgina
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer(ipServer);
		reqResSertecWSVO.setMetodo("consultarEsnImeiEnvioCorreo");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = false;
		boolean datosCorrectos = false;
		String resp = "";		
		if (clave == 159 && (ipServer != null && !"".equals(ipServer))) {
			datosCorrectos = true;
		}
		// Valida IP para permitir el ingreso
		if (Util.isValidIp(ipServer)) {
			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
			for (int i = 0; i < ipsValidas.length; i++) {
				if (ipServer.equals(ipsValidas[i].toString())) {
					ipCorrecta = true;
				} else {
					resp = respuesta2(errorIP[0], errorIP[1], null);
				}
			}
		} else {
			resp = respuesta2(errorIP0[0], errorIP0[1], null);
		}

		if (!datosCorrectos) {
			resp = respuesta2(errorDat[0], errorDat[1], null);
		}
		
		if("".equals(fechaInicial) && !"".equals(fechaFinal)){
			resp = respuesta2(errorFechaInicialVacia[0],errorFechaInicialVacia[1],null);
		}
		
		if(!"".equals(fechaInicial) && "".equals(fechaFinal)){
			resp = respuesta2(errorFechaFinalVacia[0],errorFechaFinalVacia[1],null);
		}
		
		
		
		// Se inicia las consultas del WS
		if (ipCorrecta && datosCorrectos) {
			try {
				//Go to cadena 
				int currentPage = Integer.valueOf(numPgina);
				int pageSize  = Integer.valueOf(paginado);
				int firstElement = Math.max((pageSize * (currentPage - 1)) + 1, 1);
				int lastElement = firstElement + pageSize - 1;				
				List foliosMTE = consultaDetalleService
						.consultaEsnImeiParaEnviarPorCorreo(esnImei,ordenamiento, criterioOrdenamiento, fechaInicial,fechaFinal, empresa, firstElement, lastElement, idempresa);
				if (foliosMTE != null && !foliosMTE.isEmpty()) {
					
					resp = respuestaConsultaEsnImeiEnvioCorreo(foliosMTE, correos, empresa, firstElement, lastElement);
				} else {
					resp = respuesta2(errorEsnImeiVacio[0],
							errorEsnImeiVacio[1], null);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq2[0], errorBusq2[1], null);
				e.printStackTrace();
			}
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultarEsnImeiEnvioCorreo()");

		return resp;
	}

	public String consultaMarcasXML(String claveUsuario) throws ECACException{		
		log.debug("Entra al metodo consultaMarcasXML()");
		request = (String.format(
				  "Request cambioIMEI => {claveUsuario:%s}",
				  claveUsuario
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("consultaMarcasXML");
		reqResSertecWSVO.setRequest(request);
		
		boolean ipCorrecta = true;
		boolean datosCorrectos = false;
		
		String resp = "";	
		//Validar Usuario 
		try {
			datosCorrectos = usrXMLService.usrExiste(claveUsuario);
		} catch (SQLException e1) {
			// TODO Bloque catch generado automáticamente
			e1.printStackTrace();
		}
		if (datosCorrectos) {
			try {
				List foliosTradeIn = consultaDetalleService.consultaEquiposTradeIn(claveUsuario);
				if (foliosTradeIn != null && !foliosTradeIn.isEmpty()) {
					resp = respuestaFoliosXML(foliosTradeIn);
				} else {
					resp = respuesta4(errorXMLdatos[0],errorXMLdatos[1]);
				}
			} catch (ECACException e) {
				resp = respuesta2(errorBusq2[0],errorBusq2[1],null);
				e.printStackTrace();
			}
		}else{ 
			resp = respuesta3(errorXMLusr[0],errorXMLusr[1]);
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo consultaMarcasXML()");		
		return resp;
	}

	public String returnVersion(String cveUsuario) {
		log.debug("Entra al metodo returnVersion()");
		String resp = "24.07.2026e";
		return resp;
	}
	
	public String recargaVariables(String cveUsuario) throws ECACException{

		log.debug("Entra a metodo recargaVariables()");
		request = (String.format( "Request recargaVariables => {cveUsuario:%s}",
				cveUsuario
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("recargaVariables");
		reqResSertecWSVO.setRequest(request);

		String resp = "La recarga de Settings fue exitosa";
		Settings.load();
		resp = Settings.IPVALIDAS_BBWS;

		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo recargaVariables()");	
		
		return resp;
	}

	private boolean usuarioCreoFolio(String cveUsuario, String folio) {
		boolean resp = false;
		
		OficinaDeVenta ofna = new OficinaDeVenta();
		ofna.setClave("M901");
		ofna.setRegion("09");
		Usuario usuario = new Usuario();
		usuario.setCveUsuario("VIBSTAD");
		
		if ("success".equals(buscarFolios.buscarFolios(usuario, ofna, folio, null, null, null, null, null))) {
			if (buscarFolios.getListaFolios() != null && !buscarFolios.getListaFolios().isEmpty()) {
				if (cveUsuario.equals(((FolioVO) buscarFolios.getListaFolios().get(0)).getUsuarioAlta())) {
					resp = true;
				}
			}
		}
		
		return resp;
	}
	
	private boolean usuarioEsJefe(String cveUsuario, String cveOficina) {
		boolean resp = false;
		
		try {
			if (consultaDetalleService.consultaEsJefe(cveUsuario, cveOficina)) {
				resp = true;
			}
		} catch (ECACException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
		return resp;
	}		
	
	//Métodos Telcel UP Sistemas Intranet Extranet
		public String consultaGeneral(String telefono, String token) throws ECACException {
			log.debug("Entra a metodo consultaGeneral()");
			
			request = (String.format(
					  "Request consultaGeneral => {telefono:%s, token:'%s'}",
					  telefono, token 
					));
			
			reqResSertecWSVO.setTipoFolioSertec(0);
			reqResSertecWSVO.setIpServer("NA");
			reqResSertecWSVO.setMetodo("consultaGeneral");
			reqResSertecWSVO.setRequest(request);
			
			String resp = "";
			boolean validationData = false;
			boolean validationtoken = false; 
					
			if (telefono != null || !"".equals(telefono)){
				validationData = true;
			}
			if(token != null || !"".equals(token)){
				if("s1st3m4s".equals(token)){
					validationtoken = true; 
				} 
			}
			try {
				if (validationData && validationtoken){
					TelcelUpPrepagoVO datosCliente = telcelUpPrepagoService.tuConsultaLinea(telefono);
					if(datosCliente.getCliente().getNombre() != null){
						resp = respuestaConsultaGeneral(exito[0], datosCliente);
					}else{
						resp = respuesta4(errorXMLdatos[0],errorXMLdatos[1]);
					}
									
				} else {
					resp = respuestaComentarioFolio(errorDatos[0], errorDatos[1], telefono);				
				}
			} catch (Exception e) {
				log.debug("Error: " + e);
			}
			log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
			reqResSertecWSVO.setResponse(resp);
			reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
			log.debug("Sale del metodo consultaGeneral()");
			return resp;
		}
		
		private String respuestaConsultaGeneral(String idResp,TelcelUpPrepagoVO datosCliente) {
			String estatusLinea = "INACTIVO";
			String producto = "S/P"; 
			if(datosCliente.getActivo() ==1){
				estatusLinea = "ACTIVO";
				Float costo = Float.valueOf(datosCliente.getPrecioEquipo());
				if(costo > 750 && costo < 2001){
					//Tipo A
					producto = "PMP01";
				}else if(costo > 2000 && costo < 3751){
					//Tipo B
					producto = "PMP02";
				}else if(costo > 3750 && costo < 5501){
					//Tipo C
					producto = "PMP03";
				}else if(costo > 5500 && costo < 10000){
					//Tipo D
					producto = "PMP04";
				}else if(costo > 10000){
					//Tipo E
					producto = "PMP05";
				}
			}
			
			return "<SertecWS><idResp>"+idResp+"</idResp><nomCliente>"+datosCliente.getCliente().getNombre() + " " + datosCliente.getCliente().getApat() + " " + datosCliente.getCliente().getAmat() +"</nomCliente><nomRempLegal>"+datosCliente.getCliente().getNombre() + " " + datosCliente.getCliente().getApat() + " " + datosCliente.getCliente().getAmat() +"</nomRempLegal>" +
					"<rfc>"+datosCliente.getCliente().getRFC()+"</rfc><calle>CALLE - "+datosCliente.getCliente().getCalle()+"</calle><colonia>"+datosCliente.getCliente().getColonia()+"</colonia><numExt>"+datosCliente.getCliente().getNumExt()+"</numExt>" +
							"<numInt>"+datosCliente.getCliente().getNumInt()+"</numInt><alcaldia>"+datosCliente.getCliente().getCiudad()+"</alcaldia><ciudad>"+datosCliente.getCliente().getCiudad()+"</ciudad>" +
									"<estado>"+datosCliente.getCliente().getEdo()+"</estado><pais>MEXICO</pais><cp>"+datosCliente.getCliente().getCp()+"</cp><region>"+datosCliente.getRegion()+"</region>" +
											"<fechaActiva>"+datosCliente.getFechaActivacionString()+"</fechaActiva><marca>"+datosCliente.getMarca()+"</marca><modelo>"+datosCliente.getModelo()+"</modelo><idSertec>"+datosCliente.getCliente().getIdCliente()+"</idSertec>" +
													"<imeiActivo>"+datosCliente.getEsnImei()+"</imeiActivo><mail>"+datosCliente.getCliente().getEmail()+"</mail><motivo>EQUIPO PROPIO</motivo><estatusLinea>"+estatusLinea+"</estatusLinea>" +
															"<costoPromedio>"+datosCliente.getPrecioEquipo()+"</costoPromedio><producto>"+producto+"</producto></SertecWS>";
		}
		
		//Métodos Telcel UP Sistemas Intranet Extranet Consulta IMEI
			public String consultaIMEI(String imei, String token) throws ECACException {
				log.debug("Entra a metodo consultaIMEI()");
				
				request = (String.format(
						  "Request consultaIMEI => {imei:'%s', token:'%s'}",
						  imei, token 
						));
				
				reqResSertecWSVO.setTipoFolioSertec(0);
				reqResSertecWSVO.setIpServer("NA");
				reqResSertecWSVO.setMetodo("consultaIMEI");
				reqResSertecWSVO.setRequest(request);
				
				String resp = "";
				StringBuffer comentariosObject = new StringBuffer();
				boolean validationData = false;
				boolean validationtoken = false; 
				String infoImei = "";
						
				if (imei != null || !"".equals(imei)){
					validationData = true;
				}
				if(token != null || !"".equals(token)){
					if("s1st3m4s".equals(token)){
						validationtoken = true; 
					}
				}
				try {
					if (validationData && validationtoken){
						OficinaDeVenta ofna = new OficinaDeVenta();
						ofna.setCveOficinaDeVenta("M901");					
						log.debug("OFNA: "+ofna.getCveOficinaDeVenta());							
						if(imei.equals(null) || "".equals(imei)){
							resp = respuestaConsultaFolioByImei(errorImeiVacio[0], errorImeiVacio[1]);
						}else{			
							if(imei.length()!= 15){
								resp = respuestaConsultaFolioByImei(errorEsnImei[0], errorEsnImei[1]);
							}else{
							DatosSapVO datosSap = validarGarantia.consultarEsnImeiExtranet(ofna,imei);
							TelcelUpPrepagoVO telcelUpPre = new TelcelUpPrepagoVO();																						
							telcelUpPre.setEsnImei(imei);

							if("nulo".equals(datosSap.getDescMarca()) || datosSap.getDescMarca() == null|| datosSap.getDescMarca().equals(null) || "null".equals(datosSap.getDescMarca())){
								telcelUpPre.setMarca("");
							}else{
								telcelUpPre.setMarca(datosSap.getDescMarca());
							}
							
							if("nulo".equals(datosSap.getDescModelo()) || datosSap.getDescModelo() == null|| datosSap.getDescModelo().equals(null) || "null".equals(datosSap.getDescModelo())){
								telcelUpPre.setModelo("");
							}else{
								telcelUpPre.setModelo(datosSap.getDescModelo());	
							}
							//Implementar lo de color
							telcelUpPre.setColor("");

								log.debug("Datos equipo recibidos:: DATO NO IMPRIMIBLE POR VERACODE [variables omitidas: " +
										"telcelUpPre.getEsnImei(), telcelUpPre.getMarca(), telcelUpPre.getModelo(), " +
										"telcelUpPre.getMaterial7000(), telcelUpPre.getFechaFacturacionString()]");

						resp = respuestaConsultaIMEI(exito[0], telcelUpPre);
						}							
						}
									
					} else {
						resp = respuestaComentarioFolio(errorDatos[0], errorDatos[1], imei);				
					}
				} catch (Exception e) {
					log.debug("Error: " + e);
				}
				log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
				reqResSertecWSVO.setResponse(resp);
				reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
				log.debug("Sale del metodo consultaIMEI()");	
				return resp;
			}
			
			private String respuestaConsultaIMEI(String idResp,TelcelUpPrepagoVO infoImei) {
				return "<SertecWS><idResp>"+idResp+"</idResp><marca>"+infoImei.getMarca()+"</marca><modelo>"+infoImei.getModelo()+"</modelo>" +
						"<estatus>ACTIVO</estatus></SertecWS>";
			}
			
			//Métodos Telcel UP Sistemas Intranet Extranet
			public String cambioIMEI(String telefono, String imei, String token) throws ECACException {
				log.debug("Entra a metodo cambioIMEI()");
								
				request = (String.format(
						  "Request cambioIMEI => {telefono:%s, imei:'%s', token:'%s'}",
						  telefono, imei, token 
						));
				
				reqResSertecWSVO.setTipoFolioSertec(0);
				reqResSertecWSVO.setIpServer("NA");
				reqResSertecWSVO.setMetodo("cambioIMEI");
				reqResSertecWSVO.setRequest(request);
				
				String resp = "";
				StringBuffer comentariosObject = new StringBuffer();
				boolean validationData = false;
				boolean validationtoken = false; 
				String infoImei = "";
				TelcelUpPrepagoVO telcelUpPre = null;
						
				if (imei != null || !"".equals(imei)){
					validationData = true;
				}
				if(token != null || !"".equals(token)){
					if("s1st3m4s".equals(token)){
						validationtoken = true; 
					} 
				}
				try {
					if (validationData && validationtoken){
						OficinaDeVenta ofna = new OficinaDeVenta();
						ofna.setCveOficinaDeVenta("M901");					
						log.debug("OFNA: "+ofna.getCveOficinaDeVenta());							
						if(imei.equals(null) || "".equals(imei)){
							resp = respuestaConsultaFolioByImei(errorImeiVacio[0], errorImeiVacio[1]);
						}else{			
							if(imei.length()!= 15){
								resp = respuestaConsultaFolioByImei(errorEsnImei[0], errorEsnImei[1]);
							}else{
								telcelUpPre = marcaModeloSAP(imei, ofna.getCveOficinaDeVenta());
							}
						}
						log.debug("Marca :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getMarca()]");
						log.debug("Modelo :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre.getModelo()]");
						TelcelUpPrepagoVO datosCliente = telcelUpPrepagoService.tuConsultaLinea(telefono);
						telcelUpPrepagoService.tuCambioImei(datosCliente, imei, telcelUpPre);
						resp = respuestaCambioIMEI(exito[0]);
					}else {
						resp = respuestaComentarioFolio(errorDatos[0], errorDatos[1], imei);				
					}
				} catch (Exception e) {
					log.debug("Error: " + e);
				}

				log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
				reqResSertecWSVO.setResponse(resp);
				reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
				log.debug("Sale del metodo cambioIMEI()");
				
				return resp;
				
			}
					
			private String respuestaCambioIMEI(String idResp) {
				return "<SertecWS><idResp>"+idResp+"</idResp><exito>SE REALIZO EL CAMBIO CON EXITO</exito></SertecWS>";
			}
			
			//Métodos Telcel UP Sistemas Intranet Extranet
					public String cancelacionProducto(String telefono, String producto, String token) throws ECACException {
						log.debug("Entra a metodo cancelacionProducto()");
						
						request = (String.format(
								  "Request cancelacionProducto => {telefono:%s, producto:'%s', token:'%s'}",
								  telefono, producto, token 
								));
						
						reqResSertecWSVO.setTipoFolioSertec(0);
						reqResSertecWSVO.setIpServer("NA");
						reqResSertecWSVO.setMetodo("cancelacionProducto");
						reqResSertecWSVO.setRequest(request);
						
						
						String resp = "";
						StringBuffer comentariosObject = new StringBuffer();
						boolean validationData = false;
						boolean validationtoken = false; 
						String infoImei = "";
								
						if (telefono != null || !"".equals(telefono)){
							validationData = true;
						}
						if(token != null || !"".equals(token)){
							if("s1st3m4s".equals(token)){
								validationtoken = true; 
							}
							
						}
						try {
							if (validationData && validationtoken){
								TelcelUpPrepagoVO datosCliente = telcelUpPrepagoService.tuConsultaLinea(telefono);
								datosCliente.setImportePrima("0.00");
								datosCliente.setMotivoBaja(producto);
								telcelUpPrepagoService.tuBajaLinea(datosCliente);
								resp = respuestacancelacionProducto(exito[0]);				
							} else {
								resp = respuestaComentarioFolio(errorDatos[0], errorDatos[1], telefono);				
							}
						} catch (Exception e) {
							log.debug("Error: " + e);
						}

						log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
						reqResSertecWSVO.setResponse(resp);
						reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
						log.debug("Sale del metodo cambioIMEI()");
						
						return resp;
					}
							
					private String respuestacancelacionProducto(String idResp) {
						return "<SertecWS><idResp>"+idResp+"</idResp><exito>SE REALIZO LA BAJA DEL PRODUCTO</exito></SertecWS>";
					}
					
					public String devolucionEquipo(String telefono, String monto,  String token) throws ECACException {
						
						log.debug("Entra a metodo devolucionEquipo()");
						request = (String.format(
								  "Request devolucionEquipo => {telefono:%s, monto:'%s', token:'%s'}",
								  telefono, monto, token 
								));
						
						reqResSertecWSVO.setTipoFolioSertec(0);
						reqResSertecWSVO.setIpServer("NA");
						reqResSertecWSVO.setMetodo("devolucionEquipo");
						reqResSertecWSVO.setRequest(request);
						
						String resp = "";						
						boolean validationData = false;
						boolean validationtoken = false; 
								
						if (telefono != null || !"".equals(telefono)){
							validationData = true;
						}
						if(token != null || !"".equals(token)){
							if("s1st3m4s".equals(token)){
								validationtoken = true; 
							}
							
						}
						try {
							if (validationData && validationtoken){
								/*TelcelUpPrepagoVO datosCliente = telcelUpPrepagoService.tuConsultaLinea(telefono);
								datosCliente.setImportePrima("0.00");
								datosCliente.setMotivoBaja("0");
								telcelUpPrepagoService.tuBajaLinea(datosCliente);*/
								resp = respuestaDevolucion(exito[0]);				
							} else {
								resp = respuestaComentarioFolio(errorDatos[0], errorDatos[1], telefono);				
							}
						} catch (Exception e) {
							log.debug("Error: " + e);
						}
						log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
						reqResSertecWSVO.setResponse(resp);
						reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
						log.debug("Sale del metodo devolucionEquipo()");
						return resp;
					}
							
					private String respuestaDevolucion(String idResp) {
						return "<SertecWS><idResp>"+idResp+"</idResp><exito>SE REALIZO LA DEVOLUCION</exito></SertecWS>";
					}
		//Inserta comentarios por parte de SISACT
		public String insertaCMT(String claveLegado, String usuarioUniversal, String folio) throws ECACException {
			
			log.debug("Entra a metodo insertaCMT()");
			request = (String.format("Request insertaCMT => {claveLegado:%s, usuarioUniversal:'%s', folio:'%s'}",
					claveLegado, usuarioUniversal, folio 
									));
							
			reqResSertecWSVO.setTipoFolioSertec(0);
			reqResSertecWSVO.setIpServer("NA");
			reqResSertecWSVO.setMetodo("insertaCMT");
			reqResSertecWSVO.setRequest(request);

				String resp = "";
				String nuevoImei = "";
				
				if(claveLegado.equals("s1s4ct4")){
					OficinaDeVenta ofna = new OficinaDeVenta();
					ofna.setClave("M901");
					ofna.setRegion("09");
					Usuario usuario = new Usuario();
					usuario.setCveUsuario("VIBSTAD");
					
					try {
						nuevoImei = consultaDetalleService.consultaNuevoImei(folio);
						
						if (nuevoImei != null && !nuevoImei.isEmpty()) {
							resp = respuesta5(errorNuevoImei1[0], errorNuevoImei1[1], errorNuevoImei1[2] + nuevoImei);
						} else {
							resp = respuesta3(exito[0], exito[1]);
						}
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}else{
					resp = respuesta3(errorXMLusr[0],errorXMLusr[1]);
				}
				log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
				reqResSertecWSVO.setResponse(resp);
				reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
				log.debug("Sale del metodo insertaCMT()");	
				return resp;
		}
		
//		private String respuestaCMT() {
//			return "<SertecWS><respuesta>"+ "TRUE" + "</respuesta></SertecWS>";
//		}
	
		public String tuConsultas(
				String folio,				
				String linea,
				String imeiActual,				
				String nombreCliente,
				String appCliente,
				String apmCliente) throws ECACException{
				
			log.debug("Entra al metodo tuConsultas()");
			request = (String.format( "Request tuConsultas => {folio:%s, linea:'%s', imeiActual:'%s', nombreCliente:'%s', appCliente:'%s', apmCliente:'%s'}",
					folio, linea, imeiActual, nombreCliente, appCliente, apmCliente
					));
			
			reqResSertecWSVO.setTipoFolioSertec(0);
			reqResSertecWSVO.setIpServer("NA");
			reqResSertecWSVO.setMetodo("tuConsultas");
			reqResSertecWSVO.setRequest(request);
			
			String resp = "";
									
			
			
			// Se inicia las consultas del WS
			
				try {
					//Go to Cadena										
					List foliosMTE = consultaDetalleService.consultaGeneralTU(imeiActual, linea, nombreCliente, appCliente, apmCliente,folio);
					if (foliosMTE != null && !foliosMTE.isEmpty()) {
						resp = "<SerteReporte>";
						for(int i=0;i<foliosMTE.size();i++){
							resp += resptuConsultaLinea(exito[0], exito[1],((TelcelUpPrepagoVO)foliosMTE.get(i)));
						}
						resp+="</SerteReporte>";
					} else {
						resp = respuesta2(noDatos[0],noDatos[1],null);
					}
				} catch (ECACException e) {
					resp = respuesta2(noDatos[0],noDatos[1],null);
					e.printStackTrace();
				}
				log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
				reqResSertecWSVO.setResponse(resp);
				reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
			log.debug("Sale del metodo tuConsultas()");			
			return resp;
		}
	
		
	private String respuestaCatalogoMarcaModelo(String idResp, String descResp, String ip) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><ipInvalida>"+ip+"</ipInvalida></SertecWS>";
	}
	private String erroresFolioSmart(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}
	
	private String exitoUpdateStatusBySmart(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}
	
	private String respuestaConsultaFolioByImei(String idResp, String respuesta) {
		return "<SertecWS><idResp>"+idResp+"</idResp><respuesta>"+respuesta+"</respuesta></SertecWS>";
	}
	
	private String respuestaErrorConsultaFolioByImei(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}
	
	private String respuesta(String idResp, String descResp, String imei, String folioSertec) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei><folioSertec>"+folioSertec+"</folioSertec></SertecWS>";
	}
	
	private String respuestaGetMarcaModeloPorImei(String idResp, String descResp, String marca, String modelo, String imei) {
		return "<SertecWS><marca>"+marca+"</marca><modelo>"+modelo+"</modelo><imeiConsultado>"+imei+"<imeiConsultado></SertecWS>";
	}
	
	private String respuestaMD(String idResp, String descResp, String imei, String estatus) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei><Status>"+estatus+"</Status></SertecWS>";
	}
	
	private String respuestaImp(String idResp, String descResp, String imei, String folioSertec) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei><folioSertec>"+folioSertec+"</folioSertec><urlImpresion>http://sertec.telcel.com:9080/e-cac/movimientosWebServiceAction!imprime.action?folioImp="+folioSertec+"</urlImpresion></SertecWS>";
	}

	private String respuestaImpDiag(String idResp, String descResp, String folioSertec) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><folioSertec>"+folioSertec+"</folioSertec><urlImpresion>http://sertec.telcel.com:9080/e-cac/movimientosWebServiceAction!imprimeDiagnostico.action?folio="+folioSertec+"</urlImpresion></SertecWS>";
	}
	private String respuesta2(String idResp, String descResp, String folioSertec) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><folioSertec>"+folioSertec+"</folioSertec></SertecWS>";
	}
	
	private String respuesta3(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}
	
	private String respuesta4(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}
	
	private String respuesta5(String idResp, String descResp, String imei) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei></SertecWS>";
	}
	
	private String respuestaErrorPostComentarioFolio(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}

private String respDatosSap(String idResp, String descResp, String imei, String fechaFacturacion, String fechaActivacion, String procesamientoGarantia, String comentarioSap, String material) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei>" +
				"<fechaFacturacion>"+fechaFacturacion+"</fechaFacturacion><fechaActivacion>"+fechaActivacion+"</fechaActivacion>"+
				"<procesamientoGarantia>"+procesamientoGarantia+"</procesamientoGarantia><comentarioSap>"+comentarioSap+"</comentarioSap><material>"+material+"</material></SertecWS>";
	}

	private String respuestaComentarioFolio(String idResp, String descResp, String telefono) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><telefonoCF>"+telefono+"</telefonoCF></SertecWS>";
	}

	private String respuestaConsultaComentarioFolio(String idResp, List <ComentarioFolio> lista) {
		StringBuffer resp = new StringBuffer();
		
		resp.append("<SertecWS>");
		for(ComentarioFolio comentario : lista){
			resp.append("<comentarioFolio><idComentario>"+ comentario.getIdComentario()+ "</idComentario>");
			resp.append("<cveUsuario>" + comentario.getCveUsuario() + "</cveUsuario>");
			resp.append("<telefono>" + comentario.getTelefono() + "</telefono>");
			resp.append("<comentario>" + comentario.getComentario() + "</comentario>");
			resp.append("<fecha>" + comentario.getFecha() + "</fecha>");
			resp.append("<folio>" + comentario.getFolio() + "</folio>");
			resp.append("<region>" + comentario.getRegion() + "</region></comentarioFolio>");
		}
		resp.append("</SertecWS>");
		
		return resp.toString();
	}
	
	/*private String respuesta3(String idResp, String descResp, String folioSertec, String estatus, String telefono, 
			String cliente, String fallaCliente, String accesorios,String fallas, String diagnostico, 
			String fechaDiagnostico, String fechaReparacion, String reparacion,String tipoReparacion, 
			String costoCotizacion, String costoReparacion, String costoTotal, String garantía,String comentario, String fechaPrestamo) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp>" +
				"<folioSertec>"+folioSertec+"</folioSertec><estatus>"+estatus+"</estatus>" +
				"<telefono>"+telefono+"</telefono><cliente>"+cliente+"</cliente>" +
				"<fallaCliente>"+fallaCliente+"</fallaCliente><accesorios>"+accesorios+"</accesorios>" +
				"<fallas>"+fallas+"</fallas><diagnostico>"+diagnostico+"</diagnostico>" +
				"<fechaDiagnostico>"+fechaDiagnostico+"</fechaDiagnostico><fechaReparacion>"+fechaReparacion+"</fechaReparacion>" +
				"<reparacion>"+reparacion+"</reparacion><tipoReparacion>"+tipoReparacion+"</tipoReparacion>" +
				"<costoCotizacion>"+costoCotizacion+"</costoCotizacion><costoReparacion>"+costoReparacion+"</costoReparacion>" +
				"<costoTotal>"+costoTotal+"</costoTotal><garantía>"+garantía+"</garantía><comentario>"+comentario+"</comentario><fechaEquipoPrestamo>"+fechaPrestamo+"</fechaEquipoPrestamo>" +
				"</SertecWS>";
	}*/
	
	private String respuesta4(List oficinas) {
		String ofnas = "";
		for (int i=0; i<oficinas.size();i++) { 
			ofnas += "<cveOficinaDeVentas>"+((OficinaDeVenta)oficinas.get(i)).getCveOficinaDeVenta()+"</cveOficinaDeVentas>" +
					"<descripcion>"+((OficinaDeVenta)oficinas.get(i)).getDescripcion()+"</descripcion>";
		}
		return "<SertecWS>"+ofnas+"</SertecWS>";
	}
	
	/*private String respuesta5(String idResp, String descResp, List folios) {
		String respuesta = "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp>";
		for (int i=0; i<folios.size(); i++) {
			respuesta += "<registro><folioSertec>"+((FolioVO)folios.get(i)).getFolio()+"</folioSertec><imei>"+((FolioVO)folios.get(i)).getEsnImei()+"</imei><estatus>"+((FolioVO)folios.get(i)).getDescEstatus()+"</estatus>" +
					"<telefono>"+((FolioVO)folios.get(i)).getTelefono()+"</telefono><cliente>"+((FolioVO)folios.get(i)).getCliente()+"</cliente>" +
					"<fallaCliente>"+((FolioVO)folios.get(i)).getFalla()+"</fallaCliente><accesorios>"+((FolioVO)folios.get(i)).getAccesorios()+"</accesorios></registro>";
		}		
		return respuesta+"</SertecWS>";
	}*/

	private String respuesta6(String idResp, String descResp, List historico, List comentarios) {
		String respuesta = "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp>";
		respuesta += "<historicoEstatus>";
		for (int i=0; i<historico.size(); i++) {
			respuesta += "<registro><fecha>"+((HistoricoEstatusVO)historico.get(i)).getFechaHistoricoStringLarge()+"</fecha><estatus>"+((HistoricoEstatusVO)historico.get(i)).getDescripcionEstatus()+"</estatus><cveUsuario>"+((HistoricoEstatusVO)historico.get(i)).getUsuario()+"</cveUsuario>" +
					"<usuario>"+((HistoricoEstatusVO)historico.get(i)).getNombreCompletoHistorico()+"</usuario><comentario>"+((HistoricoEstatusVO)historico.get(i)).getComentario()+"</comentario></registro>";
		}
		respuesta += "</historicoEstatus>";
		if (comentarios != null) { 
			respuesta +=	"<comentarios>";
			for (int i=0; i<comentarios.size(); i++) {
				respuesta += "<registro><fecha>"+((ComentarioVO)comentarios.get(i)).getFechaComentarioString()+"</fecha><cveUsuario>"+((ComentarioVO)comentarios.get(i)).getUsuarioCrea()+"</cveUsuario><usuario>"+((ComentarioVO)comentarios.get(i)).getNombreCompletoComentario()+"</usuario>" +
					"<comentario>"+((ComentarioVO)comentarios.get(i)).getDescripcion()+"</comentario></registro>";
			}
			respuesta += "</comentarios>";
		}
		return respuesta+"</SertecWS>";
	}
	
	private String respuesta7(String folioSertec, String esnimei, Integer idEstatus, String estatus, String telefono, 
			String cliente, String fallaCliente, String accesorios,String fallas, String diagnostico, 
			String fechaDiagnostico, String fechaReparacion, String reparacion,String tipoReparacion, 
			String costoCotizacion, String costoReparacion, String costoTotal, String garantia,String comentario, String fechaPrestamo,
			String claimid, String folioasruion, String payments, String paymentd) {
		return "<registro>" +
				"<folioSertec>"+folioSertec+"</folioSertec><esnimei>"+esnimei+"</esnimei><idEstatus>"+idEstatus+"</idEstatus><estatus>"+estatus+"</estatus>" +
				"<telefono>"+telefono+"</telefono><cliente>"+cliente+"</cliente>" +
				"<fallaCliente>"+fallaCliente+"</fallaCliente><accesorios>"+accesorios+"</accesorios>" +
				"<fallas>"+fallas+"</fallas><diagnostico>"+diagnostico+"</diagnostico>" +
				"<fechaDiagnostico>"+fechaDiagnostico+"</fechaDiagnostico><fechaReparacion>"+fechaReparacion+"</fechaReparacion>" +
				"<reparacion>"+reparacion+"</reparacion><tipoReparacion>"+tipoReparacion+"</tipoReparacion>" +
				"<costoCotizacion>"+costoCotizacion+"</costoCotizacion><costoReparacion>"+costoReparacion+"</costoReparacion>" +
				"<costoTotal>"+costoTotal+"</costoTotal><garantía>"+garantia+"</garantía><comentario>"+comentario+"</comentario><fechaEquipoPrestamo>"+fechaPrestamo+"</fechaEquipoPrestamo>" +
				//Datos nuevos de Asurion
				"<claimid>"+claimid+"</claimid><folioasurion>"+folioasruion+"</folioasurion><payments>"+payments+"</payments><paymentdate>"+paymentd+"</paymentdate>" +
				"</registro>";
	}
	
	private String respuestaBESAcc(String folio, DiagnosticoVO diagnosticoVO, TelcelUpPrepagoVO telceluppre, String almacenECAC ){
		String respuesta = "";
		if (diagnosticoVO != null) {
			respuesta = "<registro>" +
					"<folioSertec>"+folio+"</folioSertec><esnimei>"+"</esnimei><idEstatus>"+
					"</idEstatus><estatus>"+"</estatus><telefono>"+"</telefono><cliente>"+
				"</cliente>" +
				"<fallaCliente>"+"</fallaCliente><accesorios>"+"</accesorios>" +
				"<fallas>"+diagnosticoVO.getDescFalla()+"</fallas>";
				if(diagnosticoVO.getDiagnostico()!=null){
					respuesta = respuesta + "<diagnostico>"+diagnosticoVO.getDiagnostico()+"</diagnostico>";
				}else{
					respuesta = respuesta + "<diagnostico> </diagnostico>";
				}
				
				if(diagnosticoVO.getFechaDiagnosticoStringLarge()!=null){
					respuesta = respuesta + "<fechaDiagnostico>"+diagnosticoVO.getFechaDiagnosticoStringLarge()+"</fechaDiagnostico>";
				}else{
					respuesta = respuesta + "<fechaDiagnostico> </fechaDiagnostico>";
				}
				
				if(diagnosticoVO.getFechaReparacionStringLarge()!=null){
					respuesta = respuesta + "<fechaReparacion>"+diagnosticoVO.getFechaReparacionStringLarge()+"</fechaReparacion>";
				}else{
					respuesta = respuesta + "<fechaReparacion> </fechaReparacion>";
				}
				
				if(diagnosticoVO.getReparacion()!=null){
					respuesta = respuesta + "<reparacion>"+diagnosticoVO.getReparacion()+"</reparacion>";
				}else{
					respuesta = respuesta + "<reparacion> </reparacion>";
				}
				if(diagnosticoVO.getDescTipoReparacion()!=null){
					respuesta = respuesta + "<tipoReparacion>"+diagnosticoVO.getDescTipoReparacion()+"</tipoReparacion>";
				}else{
					respuesta = respuesta + "<tipoReparacion> </tipoReparacion>";
				}
				if(diagnosticoVO.getDescTipoReparacion()!=null){
					respuesta = respuesta + "<tipoReparacion>"+diagnosticoVO.getDescTipoReparacion()+"</tipoReparacion>";
				}else{
					respuesta = respuesta + "<tipoReparacion> </tipoReparacion>";
				}
				if(diagnosticoVO.getCostoCotizacion()!=null){
					respuesta = respuesta + "<costoCotizacion>"+diagnosticoVO.getCostoCotizacion()+"</costoCotizacion>";
				}else{
					respuesta = respuesta + "<costoCotizacion> </costoCotizacion>";
				}
				if(diagnosticoVO.getCosto()!=null){
					respuesta = respuesta + "<costoReparacion>"+diagnosticoVO.getCosto()+"</costoReparacion>";
				}else{
					respuesta = respuesta + "<costoReparacion> </costoReparacion>";
				}
				
				respuesta = respuesta + "<costoTotal>"+diagnosticoVO.getCostoIva()+"</costoTotal><garantía>"+diagnosticoVO.getDescGarantia()+"</garantía><comentario>"+diagnosticoVO.getComentarioGarantia()+"</comentario><fechaEquipoPrestamo>"+"</fechaEquipoPrestamo>" +
				"<claimid>"+"</claimid><payments>"+
				"</payments><paymentdate>"+"</paymentdate><folioSicatel>"+""+"</folioSicatel><imeiNuevo>"+telceluppre.getEsnImei()+"</imeiNuevo><sku>"+telceluppre.getMaterial7000()+"</sku><almacen>"+almacenECAC+"</almacen><descMarca>"+telceluppre.getMarca()+"</descMarca><descModelo>"+telceluppre.getModelo()+"</descModelo>"+"</registro>";
				return respuesta;
		} else {
			return "<registro>" +
					"<folioSertec>"+folio+"</folioSertec><esnimei>"+"</esnimei><idEstatus>"+
					"</idEstatus><estatus>"+"</estatus><telefono>" +"</telefono><cliente>"+
				"</cliente>" +
				"<fallaCliente>"+"</fallaCliente><accesorios>"+"</accesorios>" +
				"<fallas></fallas><diagnostico></diagnostico><fechaDiagnostico></fechaDiagnostico><fechaReparacion></fechaReparacion>" +
				"<reparacion></reparacion><tipoReparacion></tipoReparacion><costoCotizacion></costoCotizacion><costoReparacion></costoReparacion>" +
				"<costoTotal></costoTotal><garantía></garantía><comentario></comentario><fechaEquipoPrestamo>"+"</fechaEquipoPrestamo>" +
				"<claimid>"+"</claimid><payments>"
				+"</payments><paymentdate>"+"</paymentdate><folioSicatel>"+""+"</folioSicatel>"+"</registro>";
		}
	}
	
	private String respuestaBES(FolioVO folioVOBes, DiagnosticoVO diagnosticoVO, TelcelUpPrepagoVO telceluppre, String almacenECAC ){
		String respuesta = "";
		if (diagnosticoVO != null) {
			respuesta = "<registro>" +
					"<folioSertec>"+folioVOBes.getFolio()+"</folioSertec><esnimei>"+folioVOBes.getEsnImei()+"</esnimei><idEstatus>"+
					folioVOBes.getIdEstatus()+"</idEstatus><estatus>"+folioVOBes.getDescEstatus()+"</estatus><telefono>" +folioVOBes.getTelefono()+"</telefono><cliente>"+
				folioVOBes.getCliente()+"</cliente>" +
				"<fallaCliente>"+folioVOBes.getFalla()+"</fallaCliente><accesorios>"+folioVOBes.getAccesorios()+"</accesorios>" +
				"<fallas>"+diagnosticoVO.getDescFalla()+"</fallas>";
				if(diagnosticoVO.getDiagnostico()!=null){
					respuesta = respuesta + "<diagnostico>"+diagnosticoVO.getDiagnostico()+"</diagnostico>";
				}else{
					respuesta = respuesta + "<diagnostico> </diagnostico>";
				}
				
				if(diagnosticoVO.getFechaDiagnosticoStringLarge()!=null){
					respuesta = respuesta + "<fechaDiagnostico>"+diagnosticoVO.getFechaDiagnosticoStringLarge()+"</fechaDiagnostico>";
				}else{
					respuesta = respuesta + "<fechaDiagnostico> </fechaDiagnostico>";
				}
				
				if(diagnosticoVO.getFechaReparacionStringLarge()!=null){
					respuesta = respuesta + "<fechaReparacion>"+diagnosticoVO.getFechaReparacionStringLarge()+"</fechaReparacion>";
				}else{
					respuesta = respuesta + "<fechaReparacion> </fechaReparacion>";
				}
				
				if(diagnosticoVO.getReparacion()!=null){
					respuesta = respuesta + "<reparacion>"+diagnosticoVO.getReparacion()+"</reparacion>";
				}else{
					respuesta = respuesta + "<reparacion> </reparacion>";
				}
				if(diagnosticoVO.getDescTipoReparacion()!=null){
					respuesta = respuesta + "<tipoReparacion>"+diagnosticoVO.getDescTipoReparacion()+"</tipoReparacion>";
				}else{
					respuesta = respuesta + "<tipoReparacion> </tipoReparacion>";
				}
				if(diagnosticoVO.getDescTipoReparacion()!=null){
					respuesta = respuesta + "<tipoReparacion>"+diagnosticoVO.getDescTipoReparacion()+"</tipoReparacion>";
				}else{
					respuesta = respuesta + "<tipoReparacion> </tipoReparacion>";
				}
				if(diagnosticoVO.getCostoCotizacion()!=null){
					respuesta = respuesta + "<costoCotizacion>"+diagnosticoVO.getCostoCotizacion()+"</costoCotizacion>";
				}else{
					respuesta = respuesta + "<costoCotizacion> </costoCotizacion>";
				}
				if(diagnosticoVO.getCosto()!=null){
					respuesta = respuesta + "<costoReparacion>"+diagnosticoVO.getCosto()+"</costoReparacion>";
				}else{
					respuesta = respuesta + "<costoReparacion> </costoReparacion>";
				}
				
				respuesta = respuesta + "<costoTotal>"+diagnosticoVO.getCostoIva()+"</costoTotal><garantía>"+diagnosticoVO.getDescGarantia()+"</garantía><comentario>"+diagnosticoVO.getComentarioGarantia()+"</comentario><fechaEquipoPrestamo>"+folioVOBes.getFechaPrestamoString()+"</fechaEquipoPrestamo>" +
				"<claimid>"+folioVOBes.getCalimid()+"</claimid><payments>"+
				folioVOBes.getPaymentStatus()+"</payments><paymentdate>"+ folioVOBes.getPaymentDate()+"</paymentdate><folioSicatel>"+""+"</folioSicatel><imeiNuevo>"+telceluppre.getEsnImei()+"</imeiNuevo><sku>"+telceluppre.getMaterial7000()+"</sku><almacen>"+almacenECAC+"</almacen><descMarca>"+telceluppre.getMarca()+"</descMarca><descModelo>"+telceluppre.getModelo()+"</descModelo>"+"</registro>";
				return respuesta;
		} else {
			return "<registro>" +
					"<folioSertec>"+folioVOBes.getFolio()+"</folioSertec><esnimei>"+folioVOBes.getEsnImei()+"</esnimei><idEstatus>"+
					folioVOBes.getIdEstatus()+"</idEstatus><estatus>"+folioVOBes.getDescEstatus()+"</estatus><telefono>" +folioVOBes.getTelefono()+"</telefono><cliente>"+
				folioVOBes.getCliente()+"</cliente>" +
				"<fallaCliente>"+folioVOBes.getFalla()+"</fallaCliente><accesorios>"+folioVOBes.getAccesorios()+"</accesorios>" +
				"<fallas></fallas><diagnostico></diagnostico><fechaDiagnostico></fechaDiagnostico><fechaReparacion></fechaReparacion>" +
				"<reparacion></reparacion><tipoReparacion></tipoReparacion><costoCotizacion></costoCotizacion><costoReparacion></costoReparacion>" +
				"<costoTotal></costoTotal><garantía></garantía><comentario></comentario><fechaEquipoPrestamo>"+folioVOBes.getFechaPrestamoString()+"</fechaEquipoPrestamo>" +
				"<claimid>"+folioVOBes.getCalimid()+"</claimid><payments>"+
				folioVOBes.getPaymentStatus()+"</payments><paymentdate>"+ folioVOBes.getPaymentDate()+"</paymentdate><folioSicatel>"+""+"</folioSicatel>"+"</registro>";
		}
	}	
	
	private String respuesta8(String folioSertec, String cveMarca, String marca, String cveModelo, String telefono, String nombre, 
			String telContacto1, String telContacto2, String email, String iccid, String falla, String accesorios, 
			String carcaza, String display, String teclado, String antena, String camarat, String botonesl, String sensorh, String edoFisico) {
		return "<SertecWS>" +
		"<folioSertec>"+folioSertec+"</folioSertec><cvemarca>"+cveMarca+"</cveMarca><marca>"+marca+"</marca><cveModelo>"+cveModelo+"</cveModelo>" +
		"<telefono>"+telefono+"</telefono><nombre>"+nombre+"</nombre><telContacto1>"+telContacto1+"</telContacto1>" +
		"<telContacto2>"+telContacto2+"</telContacto2><email>"+email+"</email><iccid>"+iccid+"</iccid>" +
		"<falla>"+falla+"</falla><accesorios>"+accesorios+"</accesorios><edoFisico>"+edoFisico+"</edoFisico>" +
		"</SertecWS>";
	}
	
	
	private String respConsTelcelUpPrepago(String idResp, String descResp, TelcelUpPrepagoVO telcelUpPrepagoVO) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp>" +
				"<esnImei>"+telcelUpPrepagoVO.getEsnImei()+"</esnImei>"+
				"<marca>"+telcelUpPrepagoVO.getMarca()+"</marca>"+
				"<modelo>"+telcelUpPrepagoVO.getModelo()+"</modelo>"+
				"<color>"+telcelUpPrepagoVO.getColor()+"</color>"+
				"<fechaFacturacion>"+telcelUpPrepagoVO.getFechaFacturacionString()+"</fechaFacturacion>" +
				"<material7000>"+telcelUpPrepagoVO.getMaterial7000()+"</material7000></SertecWS>";
	}
	
	private String respuesta9(List marcas) {
		String marcs = "";
		for (int i=0; i<marcas.size();i++) { 
			marcs += "<cveMarca>"+((Marca)marcas.get(i)).getCveMarca()+"</cveMarca>" +
					"<descripcion>"+((Marca)marcas.get(i)).getDescripcion()+"</descripcion>";
		}
		return "<SertecWS>"+marcs+"</SertecWS>";
	}	
	
	private String respuestaConsultaFolioEnvioCorreo(List foliosMTE, String correos) {
		String xmlFoliosBB = "";
		StringBuilder mensajeCorreo = null; 
		String mensaje =  "Empresas.mitelcel.com";
		String folio = ((FolioMTE)foliosMTE.get(0)).getFolio();
		String marca = ((FolioMTE)foliosMTE.get(0)).getMarca();
		String cveModelo = ((FolioMTE)foliosMTE.get(0)).getCveModelo();
		String esnImei = ((FolioMTE)foliosMTE.get(0)).getEsnImei();
		String nombreCAC = ((FolioMTE)foliosMTE.get(0)).getNombreCAC();
		String falla = ((FolioMTE)foliosMTE.get(0)).getFalla();
		String estatus = ((FolioMTE)foliosMTE.get(0)).getEstatus();
		for (int i=0; i<foliosMTE.size();i++) { 
			xmlFoliosBB += 
					"<folioSertec><folio>"+((FolioMTE)foliosMTE.get(i)).getFolio()+"</folio>" +
					"<marca>"+((FolioMTE)foliosMTE.get(i)).getMarca()+"</marca>"+
					"<cveModelo>"+((FolioMTE)foliosMTE.get(i)).getCveModelo()+"</cveModelo>"+
					"<esnImei>"+((FolioMTE)foliosMTE.get(i)).getEsnImei()+"</esnImei>"+
					"<nombreCAC>"+((FolioMTE)foliosMTE.get(i)).getNombreCAC()+"</nombreCAC>"+
					"<falla>"+((FolioMTE)foliosMTE.get(i)).getFalla()+"</falla></folioSertec>";
					}
		if(correos!=null && !"".equals(correos)){
			String [] correosEnviar = correos.split(";");
			int tamnioCorreos = correosEnviar.length;
			for(int i=0; i<tamnioCorreos; i++){
			mensajeCorreo = EnviaMensajes.armarCorreoIndvidualMTE(folio, marca, cveModelo, esnImei, nombreCAC, falla,  mensaje, estatus);
			Boolean resp1 = EnviaMensajes.mandarIndividualCorreoMTE(mensajeCorreo.toString(), correosEnviar[i].toString(),
					 Settings.EMAILSERTEC, Settings.PWDEMAILSERTEC);
			}
		}
		
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}
	
	private String respuestaFolioHist(FolioVO foliosMTE, List folioHist) {
		String xmlFoliosBB = "";				
		 
			xmlFoliosBB += 
					"<folioSertec><folio>"+foliosMTE.getFolio()+"</folio>" +
					"<marca>"+foliosMTE.getDescMarca()+"</marca>"+
					"<cveModelo>"+foliosMTE.getCveModelo()+"</cveModelo>"+
					"<esnImei>"+foliosMTE.getEsnImei()+"</esnImei>"+
					"<nombreCAC>"+foliosMTE.getNombreOfVentas()+"</nombreCAC>"+
					"<falla>"+foliosMTE.getFalla()+"</falla>" +
					"<region>"+foliosMTE.getRegion()+"</region>" +
					"<linea>"+foliosMTE.getTelefono()+"</linea>" +
					"<diagnostico>"+foliosMTE.getDescEdoFisico()+"</diagnostico>" + //Lo usamos ya que es el unico valor de diagnostico 
					"<listaHist>";
					for(int j=0; j<folioHist.size();j++){
						xmlFoliosBB += "<folioHistEst><estatus>"+((FolioMTE)folioHist.get(j)).getEstatus()+"</estatus>" +
								"<fecha>"+((FolioMTE)folioHist.get(j)).getFechaAlta()+"</fecha>" +
								"<detalle>"+((FolioMTE)folioHist.get(j)).getFalla()+"</detalle>" +
								"</folioHistEst>";
						
					}
					
					xmlFoliosBB +=  "</listaHist></folioSertec>";
						
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}
	
	 public class FooterTable extends PdfPageEventHelper {
	        protected PdfPTable footer;
	        public FooterTable(PdfPTable footer) {
	            this.footer = footer;
	        }
	        public void onEndPage(PdfWriter writer, Document document) {
	            footer.writeSelectedRows(0, -1, 36, 64, writer.getDirectContent());
	        }
	    }
	//Envio PDF
	private String respuestaEnvioPDF(FolioVO foliosMTE, String correos, List histFolioMTE, String empresa) {
		String xmlFoliosBB = "";
		StringBuilder mensajeCorreo = null; 
		String mensaje =  "Empresas.mitelcel.com";
		String folio = foliosMTE.getFolio();
		String marca = foliosMTE.getDescMarca();
		String cveModelo = foliosMTE.getCveModelo();
		String esnImei = foliosMTE.getEsnImei();
		String nombreCAC = foliosMTE.getNombreOfVentas();
		String falla = foliosMTE.getFalla();	
		String region = foliosMTE.getRegion();
		SimpleDateFormat formateadorFinal = new SimpleDateFormat("dd/MM/yyyy");
		String fechaAlta = formateadorFinal.format(foliosMTE.getFechaFinal());
		String linea = foliosMTE.getTelefono();
		String diagnostico = foliosMTE.getDescEdoFisico();
		
		HashMap<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("folio", folio);
		parametros.put("marca", marca);
		parametros.put("cveModelo", cveModelo);
		parametros.put("esnImei", esnImei);
		parametros.put("nombreCAC", nombreCAC);
		parametros.put("falla", falla);
		parametros.put("listEstatus", histFolioMTE);
		
		Document documento = new Document();				
		FileOutputStream ficheroPdf = null;
		try {
			ficheroPdf = new FileOutputStream("ServicioTecnico.pdf");
			PdfWriter writer = PdfWriter.getInstance(documento, ficheroPdf);
			
			 PdfPTable table = new PdfPTable(1);
			 table.setTotalWidth(523);
			 Font piePagina = FontFactory.getFont(FontFactory.HELVETICA, 9,BaseColor.GRAY);
			 Paragraph legadoMTE = new Paragraph("Este documento ha sido generado mediante el servicio de Servicio Técnico de Mi Telcel Empresas DCD090706E42, publicado en el sitio web de Mi Telcel Empresas el 2011-06-07 18:00:00", piePagina);
			 PdfPCell cell = new PdfPCell(legadoMTE);
		     cell.setBorder(PdfPCell.NO_BORDER);
		     table.addCell(cell);
		     Paragraph mensajeMTE = new Paragraph("Mi Telcel Empresas México", piePagina);
		     cell = new PdfPCell(mensajeMTE);
		     cell.setBorder(PdfPCell.NO_BORDER);
		     table.addCell(cell);
		     FooterTable event = new FooterTable(table);
		     writer.setPageEvent(event);
			
			documento.open();
			Font titulos = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12,BaseColor.BLACK);
			Paragraph nombreEmpresa = new Paragraph(empresa, titulos);			
			Font textoRemarcado = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11,BaseColor.GRAY);	
			Font textoLineaIris = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11,BaseColor.BLUE);
			Font textoNormal = FontFactory.getFont(FontFactory.HELVETICA, 11, BaseColor.GRAY);	
			SimpleDateFormat formateador = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
			Date hoy = new Date();
		
			PdfPTable tablaEncabezado = new PdfPTable(2);
			tablaEncabezado.setWidthPercentage(100);
			try			
			{
				URL rutaca = this.getClass().getProtectionDomain().getCodeSource().getLocation();
				System.out.println(rutaca);
				String filename = rutaca + "mte_logo.png";
				Image foto = Image.getInstance(filename);
				foto.scaleToFit(75, 75);
				foto.setAlignment(Chunk.ALIGN_LEFT);
				PdfPCell cellImagen = new PdfPCell(foto);
				cellImagen.setBorder(PdfPCell.NO_BORDER);
				tablaEncabezado.addCell(cellImagen);
			}
			catch ( Exception e )
			{
				e.printStackTrace();
			}
			PdfPCell cellEmpresa = new PdfPCell(nombreEmpresa);
			cellEmpresa.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cellEmpresa.setBorder(PdfPCell.NO_BORDER);
			tablaEncabezado.addCell(cellEmpresa);
			documento.add(tablaEncabezado);
			Paragraph fechaConsulta = new Paragraph("Fecha de Consulta: " + formateador.format(hoy), textoNormal);	
			fechaConsulta.setAlignment(Element.ALIGN_RIGHT);
			documento.add(fechaConsulta);
			
			Paragraph espaciosTablas = new Paragraph(" ", textoNormal);
			documento.add(espaciosTablas);
			
			//Información del Folio
			float [] pointColumnWidths = {100F, 10F, 300F};  
			PdfPTable tablaDetalleFolio = new PdfPTable(pointColumnWidths);
			tablaDetalleFolio.setWidthPercentage(100);
			
			Paragraph textoMarcaModelo = new Paragraph(marca + cveModelo, titulos);			
			PdfPCell cellMarcaModelo = new PdfPCell(textoMarcaModelo);
			cellMarcaModelo.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellMarcaModelo.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellMarcaModelo);
			
			Paragraph lineaExtra = new Paragraph("|", textoLineaIris);			
			PdfPCell cellLinea2 = new PdfPCell(lineaExtra);
			cellLinea2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea2.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea2);
			
			Paragraph textoCac = new Paragraph("Solicitado en: " +nombreCAC, textoRemarcado);			
			PdfPCell cellCAC = new PdfPCell(textoCac);
			cellCAC.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellCAC.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellCAC);
			
			Paragraph textoRegion = new Paragraph("Región " + region, textoRemarcado);
			PdfPCell cellRegion = new PdfPCell(textoRegion);
			cellRegion.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellRegion.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellRegion);
			
			lineaExtra = new Paragraph("|", textoLineaIris);			
			cellLinea2 = new PdfPCell(lineaExtra);
			cellLinea2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea2.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea2);
			
			Paragraph textoFechaAlta = new Paragraph("Fecha del alta de folio: " +fechaAlta, textoRemarcado);			
			PdfPCell cellFechaAlta = new PdfPCell(textoFechaAlta);
			cellFechaAlta.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellFechaAlta.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellFechaAlta);
			
			Paragraph textoFolio = new Paragraph("Folio: " +folio, textoRemarcado);			
			PdfPCell cellFolio = new PdfPCell(textoFolio);
			cellFolio.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellFolio.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellFolio);
			
			lineaExtra = new Paragraph("|", textoLineaIris);			
			cellLinea2 = new PdfPCell(lineaExtra);
			cellLinea2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea2.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea2);
			
			Paragraph textoFalla = new Paragraph("Falla: ", textoRemarcado);			
			PdfPCell cellFalla = new PdfPCell(textoFalla);
			cellFalla.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellFalla.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellFalla);
			
			Paragraph textoEtiquetaLinea = new Paragraph("Número Telcel: " + linea, textoRemarcado);
			PdfPCell cellLinea = new PdfPCell(textoEtiquetaLinea);
			cellLinea.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea);
			
			lineaExtra = new Paragraph("|", textoLineaIris);			
			cellLinea2 = new PdfPCell(lineaExtra);
			cellLinea2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea2.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea2);
			
			Paragraph textoDescaFalla = new Paragraph(falla, textoNormal);			
			PdfPCell cellDescFalla = new PdfPCell(textoDescaFalla);
			cellDescFalla.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellDescFalla.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellDescFalla);
			
			Paragraph textoEsnImei = new Paragraph("IMEI: " + esnImei, textoRemarcado);				
			PdfPCell cellEsnImei = new PdfPCell(textoEsnImei);
			cellEsnImei.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellEsnImei.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellEsnImei);
			
			lineaExtra = new Paragraph("|", textoLineaIris);			
			cellLinea2 = new PdfPCell(lineaExtra);
			cellLinea2.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellLinea2.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellLinea2);
			
			Paragraph textoDiagnostico = new Paragraph("Diagnóstico: ", textoRemarcado);
			PdfPCell cellDiagnostico = new PdfPCell(textoDiagnostico);
			cellDiagnostico.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellDiagnostico.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellDiagnostico);
			
			Paragraph textoEspacio = new Paragraph("", textoRemarcado);				
			PdfPCell cellEspacio = new PdfPCell(textoEspacio);
			cellEspacio.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellEspacio.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellEspacio);
			
			Paragraph textoDescDiagnostico = new Paragraph(diagnostico, textoNormal);			
			PdfPCell cellDescDiagnostico = new PdfPCell(textoDescDiagnostico);
			cellDescDiagnostico.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellDescDiagnostico.setBorder(PdfPCell.NO_BORDER);
			tablaDetalleFolio.addCell(cellDescDiagnostico);
			
			documento.add(tablaDetalleFolio);
			documento.add(espaciosTablas);
			
			Font textoEspecial = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12,BaseColor.GRAY);
			Paragraph textoDescEspecial = new Paragraph("Estatus de Servicio Técnico", textoEspecial);
			documento.add(textoDescEspecial);
			documento.add(espaciosTablas);
			
			//Detalle Historico del Folio
			float [] pointColumnWidthsHist = {100F,100F, 250F}; 
			PdfPTable tablaHist = new PdfPTable(pointColumnWidthsHist);
			tablaHist.setWidthPercentage(100);
			
			Paragraph textoFecha = new Paragraph("Fecha", textoNormal);			
			PdfPCell cellFecha = new PdfPCell(textoFecha);
			cellFecha.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellFecha.setBorder(PdfPCell.NO_BORDER);
			tablaHist.addCell(cellFecha);
			
			Paragraph textoEstatus = new Paragraph("Estatus", textoNormal);			
			PdfPCell cellEstatus = new PdfPCell(textoEstatus);
			cellEstatus.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellEstatus.setBorder(PdfPCell.NO_BORDER);
			tablaHist.addCell(cellEstatus);
			
			Paragraph textoDetalle = new Paragraph("Detalle", textoNormal);			
			PdfPCell cellDetalle = new PdfPCell(textoDetalle);
			cellDetalle.setHorizontalAlignment(Element.ALIGN_LEFT);
			cellDetalle.setBorder(PdfPCell.NO_BORDER);
			tablaHist.addCell(cellDetalle);			
			
			Paragraph textoFechaHist = null;
			Paragraph textoEstatusHist = null;
			Paragraph textoDetalleHist = null;
			PdfPCell cellFechaHist = null;
			PdfPCell cellEstatusHist = null;
			PdfPCell cellDetalleaHist = null;
			SimpleDateFormat formateadorFechaAlta = null;
			for(int j=0; j<histFolioMTE.size();j++){
				formateadorFechaAlta = new SimpleDateFormat("dd/MM hh:mm");
				if(j==0){
					
					textoFechaHist = new Paragraph(formateadorFechaAlta.format(((FolioMTE)histFolioMTE.get(j)).getFechaHist()), textoNormal);
					cellFechaHist = new PdfPCell(textoFechaHist);
					cellFechaHist.setBackgroundColor(BaseColor.DARK_GRAY);       					
					cellFechaHist.setBorder(PdfPCell.NO_BORDER);
					tablaHist.addCell(cellFechaHist);
					textoEstatusHist = new Paragraph("Actualmente: " + ((FolioMTE)histFolioMTE.get(j)).getEstatus(), textoNormal);
					cellEstatusHist = new PdfPCell(textoEstatusHist);
					cellEstatusHist.setHorizontalAlignment(Element.ALIGN_CENTER);
					cellEstatusHist.setBackgroundColor(BaseColor.DARK_GRAY);       					
					cellEstatusHist.setBorder(PdfPCell.NO_BORDER);
					tablaHist.addCell(cellEstatusHist);
					textoDetalleHist = new Paragraph(((FolioMTE)histFolioMTE.get(j)).getFalla(), textoNormal);
					cellDetalleaHist = new PdfPCell(textoDetalleHist);
					cellDetalleaHist.setBackgroundColor(BaseColor.DARK_GRAY);       					
					cellDetalleaHist.setBorder(PdfPCell.NO_BORDER);
					tablaHist.addCell(cellDetalleaHist);
				}else{
					textoFechaHist = new Paragraph(formateadorFechaAlta.format(((FolioMTE)histFolioMTE.get(j)).getFechaHist()), textoNormal);
					cellFechaHist = new PdfPCell(textoFechaHist);
					cellFechaHist.setBorder(PdfPCell.NO_BORDER);					
					tablaHist.addCell(cellFechaHist);
					textoEstatusHist = new Paragraph(((FolioMTE)histFolioMTE.get(j)).getEstatus(), textoNormal);
					cellEstatusHist = new PdfPCell(textoEstatusHist);
					cellEstatusHist.setBorder(PdfPCell.NO_BORDER); 
					tablaHist.addCell(cellEstatusHist);
					textoDetalleHist = new Paragraph(((FolioMTE)histFolioMTE.get(j)).getFalla(), textoNormal);
					cellDetalleaHist = new PdfPCell(textoDetalleHist);					
					cellDetalleaHist.setBorder(PdfPCell.NO_BORDER);
					tablaHist.addCell(cellDetalleaHist);					
				}
				
			}
			documento.add(tablaHist);
			
			
		} catch (DocumentException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}finally{
			try {
				documento.close();
			} catch (Exception e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
		}						
		
		if(correos!=null && !"".equals(correos)){
			String [] correosEnviar = correos.split(";");
			int tamnioCorreos = correosEnviar.length;
			for(int i=0; i<tamnioCorreos; i++){
				mensajeCorreo = EnviaMensajes.armarCorreoMTE(mensaje);
				Boolean resp1 = EnviaMensajes.mandarCorreoMTEPDF(mensajeCorreo.toString(), correosEnviar[i].toString(), Settings.EMAILSERTEC, Settings.PWDEMAILSERTEC);
				if(resp1){
					xmlFoliosBB += 
							"<folioSertec><respuesta>" + "ÉXITO" + "</respuesta><linea>" +linea + "</linea></folioSertec>";
				}else{
					xmlFoliosBB +=  "<folioSertec><respuesta>" + "ERROR" + "</respuesta></folioSertec>";
				}
			}
		}else{
			xmlFoliosBB +=  "<folioSertec><respuesta>" + "ERROR"  + "</respuesta></folioSertec>";
		}
		
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}

	private String respuestaConsultaEsnImeiEnvioCorreo(List foliosMTE, String correos, String empresa, Integer inicio, Integer fin){
	
		String xmlFoliosBB = "";
		StringBuilder mensajeCorreo = null; 
		String mensaje =  "Empresas.mitelcel.com";
		Integer tamanioLista = foliosMTE.size();

		Integer total = ((FolioMTE)foliosMTE.get(0)).getNumeracion();
		
		log.debug("inicio = " + inicio);
		log.debug("fin = " + fin);
		log.debug("Tamaño = " + tamanioLista);
		log.debug("Total = " + total);
		
		boolean ultimoTramo = false;
		boolean fueraRango = false;
		
		if(inicio>total){
			fueraRango = true;
			log.debug("Fuero de Rango");
		}
		else if(total<=fin && total>=inicio){
			log.debug(":::::Ultimo tramo::::::");
			for (int i = inicio - 1; i < total; i++) {
				log.debug("FolioMTE :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: (FolioMTE) foliosMTE.get(i)).getFolio()]");
			}
			ultimoTramo = true;
		}else{		
			log.debug(":::::Normal::::::");
		for (int i=inicio-1; i<= fin-1; i++){
			log.debug("FolioMTE :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: (FolioMTE) foliosMTE.get(i)).getFolio()]");
		}
		}		
		
		
		
		if(fueraRango == true){
			xmlFoliosBB += 
					"<folioSertec>" +"Fuera de Rango" + "</folioSertec>";			
		}
		else if(ultimoTramo == true){
			for (int i=inicio-1; i<total; i++){
				xmlFoliosBB += 
						"<folioSertec><fechaAlta>"+((FolioMTE)foliosMTE.get(i)).getFechaAlta()+"</fechaAlta>" +
								"<folio>"+((FolioMTE)foliosMTE.get(i)).getFolio()+"</folio>" +
								"<marca>"+((FolioMTE)foliosMTE.get(i)).getMarca()+"</marca>"+
								"<cveModelo>"+((FolioMTE)foliosMTE.get(i)).getCveModelo()+"</cveModelo>"+
								"<esnImei>"+((FolioMTE)foliosMTE.get(i)).getEsnImei()+"</esnImei>"+
								"<nombreCAC>"+((FolioMTE)foliosMTE.get(i)).getNombreCAC()+"</nombreCAC>"+
								"<diagnostico>"+((FolioMTE)foliosMTE.get(i)).getDiagnostico()+"</diagnostico>"+
								"<estatus>"+((FolioMTE)foliosMTE.get(i)).getEstatus()+"</estatus></folioSertec>";
						}
		}
		else{
			for (int i=inicio-1; i<fin; i++){
				xmlFoliosBB += 
						"<folioSertec><fechaAlta>"+((FolioMTE)foliosMTE.get(i)).getFechaAlta()+"</fechaAlta>" +
								"<folio>"+((FolioMTE)foliosMTE.get(i)).getFolio()+"</folio>" +
								"<marca>"+((FolioMTE)foliosMTE.get(i)).getMarca()+"</marca>"+
								"<cveModelo>"+((FolioMTE)foliosMTE.get(i)).getCveModelo()+"</cveModelo>"+
								"<esnImei>"+((FolioMTE)foliosMTE.get(i)).getEsnImei()+"</esnImei>"+
								"<nombreCAC>"+((FolioMTE)foliosMTE.get(i)).getNombreCAC()+"</nombreCAC>"+
								"<diagnostico>"+((FolioMTE)foliosMTE.get(i)).getDiagnostico()+"</diagnostico>"+
								"<estatus>"+((FolioMTE)foliosMTE.get(i)).getEstatus()+"</estatus></folioSertec>";
						}
		}
		
		xmlFoliosBB += "<total>" + String.valueOf(total) + "</total>";

		log.debug("XML :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: xmlFoliosBB]");
				
		Document documento = new Document();				
		FileOutputStream ficheroPdf = null;
		try {
			ficheroPdf = new FileOutputStream("SertecMail.xls");
			PdfWriter.getInstance(documento, ficheroPdf);	
			
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle newCellStyle = workbook.createCellStyle();
			HSSFCellStyle newCellStyleCabecera = workbook.createCellStyle();
			HSSFCellStyle newCellStyleTitulos = workbook.createCellStyle();
			
			HSSFFont font = workbook.createFont();			
			HSSFFont fontCabecera = workbook.createFont();
			HSSFFont fontTitulos = workbook.createFont();
			
			fontCabecera.setFontHeightInPoints((short)30);
			newCellStyleCabecera.setFont(fontCabecera);
			newCellStyleCabecera.setFillForegroundColor((short) 18);
			newCellStyleCabecera.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						
			font.setFontHeightInPoints((short)15);
			font.setColor(HSSFColor.WHITE.index);
			newCellStyle.setFont(font);			
			newCellStyle.setFillForegroundColor((short) 56);
			newCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);		
			
			fontTitulos.setColor((short) 40);			
			newCellStyleTitulos.setFont(fontTitulos);						
			
			HSSFSheet sheet = workbook.createSheet("Sertec");						
	        HSSFRow row = null;
	        HSSFCell cell = null;
	        short numeroCelda = 0;
	        short cabeceraCelda = 0;
	        short titulo =0;
	        int numeroRenglon = 0;
	        row = sheet.createRow(numeroRenglon++);
	        for(int i=1;i<=10;i++){
	        	cell = row.createCell(cabeceraCelda++);
	        	cell.setCellStyle(newCellStyleCabecera);
	        	cell.setCellValue("");
	        }
	        row = sheet.createRow(numeroRenglon++);
	        for(int i=1;i<=10;i++){
	        	cell = row.createCell(titulo++);
	        	cell.setCellStyle(newCellStyle);
	        	cell.setCellValue("");
	        }	                    
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyle);
            cell.setCellValue((String) "Servicio Técnico");
            numeroCelda = 0;
            row = sheet.createRow(numeroRenglon++);
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Fecha de ingreso");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Folio");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Línea");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Marca");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Modelo");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "IMEI");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Lugar de ingreso");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Falla");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Diagnóstico");
            
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyleTitulos);
            cell.setCellValue((String) "Estatus");
	        
	        //Iterar sobre datos para escribir en la hoja	
            SimpleDateFormat formateadorFechaAlta = null;
            String textoFechaAltaT = null;
	        for (int j=0; j<foliosMTE.size();j++) {
	            row = sheet.createRow(numeroRenglon++);	            
	            numeroCelda = 0;
	            
	            	formateadorFechaAlta = new SimpleDateFormat("dd-MMM hh:mm");
					if( ((FolioMTE)foliosMTE.get(j)).getFechaHist() != null && !"".equals(((FolioMTE)foliosMTE.get(j)).getFechaHist())){
						textoFechaAltaT = formateadorFechaAlta.format(((FolioMTE)foliosMTE.get(j)).getFechaHist());
					}else{
						textoFechaAltaT = "";
					}	
	                cell = row.createCell(numeroCelda++);
	                cell.setCellValue((String) textoFechaAltaT);
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getFolio().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getTelefono().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getMarca().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getCveModelo().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getEsnImei().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getNombreCAC().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getFalla().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getDiagnostico().toString());
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getEstatus().toString());
	               
	            
	        }
	        
	        try {
				workbook.write(ficheroPdf);
				ficheroPdf.close();
			} catch (IOException e1) {
				// TODO Bloque catch generado automáticamente
				e1.printStackTrace();
			}
						
		} catch (DocumentException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
			
		} finally{
			/*try {
				documento.close();
			} catch (Exception e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}*/
		}
		
		
		
		if(correos!=null && !"".equals(correos)){
			String [] correosEnviar = correos.split(";");
			int tamanioCorreos = correosEnviar.length;
			for(int i=0; i<tamanioCorreos; i++){
			mensajeCorreo = EnviaMensajes.armarCorreoMTE(mensaje);
			Boolean resp1 = EnviaMensajes.mandarCorreoMasivoMTEMail(mensajeCorreo.toString(),correosEnviar[i].toString(),
					 Settings.EMAILSERTEC, Settings.PWDEMAILSERTEC);
			}
		}
		
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}
	
	private String respuestaConsultaFechasEnvioCorreo(List foliosMTE, String correos, String empresa, Integer inicio, Integer fin) {
		String xmlFoliosBB = "";
		String xmlPrueba = "";
		StringBuilder mensajeCorreo = null; 
		String mensaje =  "Empresas.mitelcel.com";		
		Integer total = ((FolioMTE)foliosMTE.get(0)).getNumeracion();
		Integer tamanioLista = foliosMTE.size();
		
		log.debug("Tamaño = " + tamanioLista);
		log.debug("Total = " + total);
		
		boolean ultimoTramo = false;
		boolean fueraRango = false;
		
		if(inicio>total){
			fueraRango = true;
			log.debug("Fuero de Rango");
		}
		else if(total<=fin && total>=inicio){
			log.debug(":::::Ultimo tramo::::::");
			for (int i = inicio - 1; i < total; i++) {
				FolioMTE folio = (FolioMTE) foliosMTE.get(i);
				log.debug("folio :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folio.getFolio()]");
			}
			ultimoTramo = true;
		}else{		
			log.debug(":::::Normal::::::");
			for (int i = inicio - 1; i < fin; i++) {
				FolioMTE folio = (FolioMTE) foliosMTE.get(i);
				log.debug("folio :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folio.getFolio()]");
			}
		}
		
		if(fueraRango == true){
			xmlFoliosBB += 
					"<folioSertec>" +"Fuera de Rango" + "</folioSertec>";			
		}
		else if(ultimoTramo == true){
			for (int i=inicio-1; i<total; i++){
				xmlFoliosBB += 
						"<folioSertec><fechaAlta>"+((FolioMTE)foliosMTE.get(i)).getFechaAlta()+"</fechaAlta>" +
						"<folio>"+((FolioMTE)foliosMTE.get(i)).getFolio()+"</folio>" +
						"<marca>"+((FolioMTE)foliosMTE.get(i)).getMarca()+"</marca>"+
						"<cveModelo>"+((FolioMTE)foliosMTE.get(i)).getCveModelo()+"</cveModelo>"+
						"<esnImei>"+((FolioMTE)foliosMTE.get(i)).getEsnImei()+"</esnImei>"+
						"<nombreCAC>"+((FolioMTE)foliosMTE.get(i)).getNombreCAC()+"</nombreCAC>"+
						"<diagnostico>"+((FolioMTE)foliosMTE.get(i)).getDiagnostico()+"</diagnostico>"+
						"<estatus>"+((FolioMTE)foliosMTE.get(i)).getEstatus()+"</estatus></folioSertec>";
						}
		}
		else{
			for (int i=inicio-1; i<fin; i++){
				xmlFoliosBB += 
						"<folioSertec><fechaAlta>"+((FolioMTE)foliosMTE.get(i)).getFechaAlta()+"</fechaAlta>" +
						"<folio>"+((FolioMTE)foliosMTE.get(i)).getFolio()+"</folio>" +
						"<marca>"+((FolioMTE)foliosMTE.get(i)).getMarca()+"</marca>"+
						"<cveModelo>"+((FolioMTE)foliosMTE.get(i)).getCveModelo()+"</cveModelo>"+
						"<esnImei>"+((FolioMTE)foliosMTE.get(i)).getEsnImei()+"</esnImei>"+
						"<nombreCAC>"+((FolioMTE)foliosMTE.get(i)).getNombreCAC()+"</nombreCAC>"+
						"<diagnostico>"+((FolioMTE)foliosMTE.get(i)).getDiagnostico()+"</diagnostico>"+
						"<estatus>"+((FolioMTE)foliosMTE.get(i)).getEstatus()+"</estatus></folioSertec>";
						}
		}
		
		xmlFoliosBB += "<total>" + String.valueOf(total) + "</total>";

		log.debug("XML :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: xmlFoliosBB]");

		Document documento = new Document();				
		FileOutputStream ficheroPdf = null;
		try {
			
			ficheroPdf = new FileOutputStream("Sertec.xls");
			
			PdfWriter.getInstance(documento, ficheroPdf);		
			
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle newCellStyle = workbook.createCellStyle();
			HSSFCellStyle newCellStyleCabecera = workbook.createCellStyle();
			HSSFCellStyle newCellStyleTitulos = workbook.createCellStyle();
			HSSFCellStyle newCellStyleRow = workbook.createCellStyle();
	        HSSFCellStyle newCellStyleRowOdd = workbook.createCellStyle();
			
			HSSFFont font = workbook.createFont();			
			HSSFFont fontCabecera = workbook.createFont();
			HSSFFont fontTitulos = workbook.createFont();
			HSSFFont fontRow = workbook.createFont();
			
			fontCabecera.setFontHeightInPoints((short)40);
			newCellStyleCabecera.setFont(fontCabecera);
			newCellStyleCabecera.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
			newCellStyleCabecera.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						
			font.setFontHeightInPoints((short)22);
			font.setColor(IndexedColors.WHITE.getIndex());
			newCellStyle.setFont(font);			
			newCellStyle.setFillForegroundColor((short) 56);
			newCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			newCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			
			fontTitulos.setColor((short) 40);
			fontTitulos.setFontHeightInPoints((short)16);
			newCellStyleTitulos.setFont(fontTitulos);
			newCellStyleTitulos.setAlignment(HorizontalAlignment.LEFT);
			newCellStyleTitulos.setVerticalAlignment(VerticalAlignment.CENTER);
			newCellStyleTitulos.setBorderBottom(BorderStyle.MEDIUM);
			newCellStyleTitulos.setBorderLeft(BorderStyle.THIN);
			newCellStyleTitulos.setBorderRight(BorderStyle.THIN);
			newCellStyleTitulos.setLeftBorderColor((short) 40);
			newCellStyleTitulos.setRightBorderColor((short) 40);
			newCellStyleTitulos.setTopBorderColor((short) 40);
			newCellStyleTitulos.setBottomBorderColor((short) 40);
			
			fontRow.setFontHeightInPoints((short)14);
			
			HSSFSheet sheet = workbook.createSheet("Sertec");
			
			// Establecer un estilo predeterminado para todas las celdas
			HSSFCellStyle defaultStyle = workbook.createCellStyle();
			defaultStyle.setBorderBottom(BorderStyle.NONE);
			defaultStyle.setBorderTop(BorderStyle.NONE);
			defaultStyle.setBorderLeft(BorderStyle.NONE);
			defaultStyle.setBorderRight(BorderStyle.NONE);
			defaultStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
			defaultStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
	        HSSFRow row = null;
	        HSSFCell cell = null;
	        
	        //Formato y bordes de las celdas impares
	        newCellStyleRow.setFont(fontRow);
			newCellStyleRow.setAlignment(HorizontalAlignment.LEFT);
			newCellStyleRow.setVerticalAlignment(VerticalAlignment.CENTER);
			newCellStyleRow.setBorderLeft(BorderStyle.THIN);
			newCellStyleRow.setBorderRight(BorderStyle.THIN);
			newCellStyleRow.setLeftBorderColor((short) 40);
			newCellStyleRow.setRightBorderColor((short) 40);
			newCellStyleRow.setBottomBorderColor((short) 40);
	        
	        //Formato de background de las celdas pares
	        newCellStyleRowOdd.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	        newCellStyleRowOdd.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
	        newCellStyleRowOdd.setAlignment(HorizontalAlignment.LEFT);
	        newCellStyleRowOdd.setVerticalAlignment(VerticalAlignment.CENTER);
	        newCellStyleRowOdd.setFont(fontRow);
	        
	        //Formato a los bordes de las celdas pares
	        newCellStyleRowOdd.setBorderLeft(BorderStyle.THIN);
	        newCellStyleRowOdd.setBorderRight(BorderStyle.THIN);
	        newCellStyleRowOdd.setLeftBorderColor((short) 40);
	        newCellStyleRowOdd.setRightBorderColor((short) 40);
	        newCellStyleRowOdd.setBottomBorderColor((short) 40);
	        
	        
	        int numeroCelda = 0;
	        int cabeceraCelda = 0;
//	        short titulo =0;
	        int numeroRenglon = 0;
	        row = sheet.createRow(numeroRenglon++);
	        row.setHeightInPoints(60);
	        
	        cell = row.createCell(cabeceraCelda++);
        	cell.setCellStyle(newCellStyleCabecera);
        	cell.setCellValue("");
	        
	        //Haciendo merge de las celdas de la cabecera
        	sheet.addMergedRegion(CellRangeAddress.valueOf("A1:J1"));    

        	
        	String imagePath = "C:\\Users\\Telcel\\IBM\\rationalsdp\\workspace\\SertecWS\\WebContent\\WEB-INF\\classes\\mte_logo.png";

        	
        	URL rutaca = this.getClass().getProtectionDomain().getCodeSource().getLocation();
        	System.out.println(rutaca);
        	File imagenFile = null;
			try {
				imagenFile = new File(new File(new File(rutaca.toURI()).getPath()).getParentFile().getParentFile(), "WEB-INF" + File.separator + "logomte.jpg");
			} catch (URISyntaxException e2) {
				// TODO Bloque catch generado automáticamente
				e2.printStackTrace();
			}
        	String rutaImagen = imagenFile.getAbsolutePath();

        	
        	System.out.println(rutaImagen);
        	
        	try {
        	    InputStream inputStream = new FileInputStream(new File(rutaImagen));
        	    log.debug("carga la imagen");
        	    byte[] imageBytes;
                imageBytes = IOUtils.toByteArray(inputStream);
        	    log.debug("convierte imagen en arreglo de bytes");
        	    log.debug("antes de agregar la imagen");
        	    int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_JPEG);
        	    log.debug("se agregó la imagen");
        	    inputStream.close();

        	    CreationHelper helper = workbook.getCreationHelper();
        	    Drawing drawing = sheet.createDrawingPatriarch();
        	    ClientAnchor anchor = helper.createClientAnchor();
        	    anchor.setCol1(0);
        	    anchor.setRow1(0);
        	    log.debug("en el try");
        	    Picture picture = drawing.createPicture(anchor, pictureIdx);
        	    picture.resize(0.8,0.6); // Largo , ancho
        	} catch (IOException e) {
        	    log.debug("en el catch");
        		System.out.println("Error: " + e.getMessage());
        	    e.printStackTrace();
        	}
	        
        	// Crea fila de Servicio Técnico
	        row = sheet.createRow(numeroRenglon++);
	        row.setHeightInPoints(30);
            cell = row.createCell(numeroCelda++);
            cell.setCellStyle(newCellStyle);
            cell.setCellValue((String) "Servicio Técnico");
            //Haciendo merge en la columna de Servicio Técnico
            sheet.addMergedRegion(CellRangeAddress.valueOf("A2:J2"));
            numeroCelda = 0;
            
            
            //Crea la fila de los encabezados
            String[] titulos = {"Fecha de ingreso", "Folio", "Línea", "Marca", "Modelo",
            					"IMEI", "Lugar de ingreso", "Falla", "Diagnóstico", "Estatus"};
            row = sheet.createRow(numeroRenglon++);
	        row.setHeightInPoints(40);  
	        
	        for (int i = 0; i < 10; i++){
	        	cell = row.createCell(i);
	        	cell.setCellValue(new HSSFRichTextString(titulos[i]));
	        	cell.setCellStyle(newCellStyleTitulos);
	        }
	        
	        //Iterar sobre datos para escribir en la hoja
            SimpleDateFormat formateadorFechaAlta = null;
            String textoFechaAltaT = null;
	        for (int j=0; j<foliosMTE.size();j++) {
	            row = sheet.createRow(numeroRenglon++);
	            
	            numeroCelda = 0;
	            
	            	//formateadorFechaAlta = new SimpleDateFormat("dd-MMM hh:mm");
	            	formateadorFechaAlta = new SimpleDateFormat("dd-MMM");
					if( ((FolioMTE)foliosMTE.get(j)).getFechaHist() != null && !"".equals(((FolioMTE)foliosMTE.get(j)).getFechaHist())){
						textoFechaAltaT = formateadorFechaAlta.format(((FolioMTE)foliosMTE.get(j)).getFechaHist());
					}else{
						textoFechaAltaT = "";
					}
					
	                cell = row.createCell(numeroCelda++);
	                cell.setCellValue((String) textoFechaAltaT);
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);	
	                
	                	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getFolio().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getTelefono().toString());            
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getMarca().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getCveModelo().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getEsnImei().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getNombreCAC().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getFalla().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getDiagnostico().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);
	                
	                cell = row.createCell(numeroCelda++);	                
	                cell.setCellValue((String) ((FolioMTE)foliosMTE.get(j)).getEstatus().toString());
	                cellStyle(foliosMTE, newCellStyleRow, newCellStyleRowOdd,
							cell, j);    
	        }
	        
	        //Ancho de las celdas para que se aprecien los nombres
            for (Row row1 : sheet) {
		        int lastCellNum = row1.getLastCellNum();
		        for (int i = 0; i < lastCellNum; i++) {
		            sheet.autoSizeColumn(i);
		        }
		    }

            // Recorrer todas las columnas de la hoja y darle formato de fondo blanco
            for (int i = 0; i < 256; i++) {
                sheet.setDefaultColumnStyle(i, defaultStyle);
            }
            
	        try {
				workbook.write(ficheroPdf);
				ficheroPdf.close();
			} catch (IOException e1) {
				// TODO Bloque catch generado automáticamente
				e1.printStackTrace();
			}
						
		} catch (DocumentException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
			
		} finally{
			/*try {
				documento.close();
			} catch (Exception e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}*/
		}
		
		if(correos!=null && !"".equals(correos)){
			String [] correosEnviar = correos.split(";");
			int tamanioCorreos = correosEnviar.length;		
			for(int i=0; i<tamanioCorreos; i++){			
				mensajeCorreo = EnviaMensajes.armarCorreoMTE(mensaje);
				EnviaMensajes.mandarCorreoMasivoMTE(mensajeCorreo.toString(),correosEnviar[i].toString(),Settings.EMAILSERTEC, Settings.PWDEMAILSERTEC);
			}
		}
		
		
		
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}


	private void cellStyle(List foliosMTE, HSSFCellStyle newCellStyleRow,
			HSSFCellStyle newCellStyleRowOdd, HSSFCell cell, int j) {
		if (j % 2 == 0) {
			if (j == foliosMTE.size() - 1) {
				newCellStyleRowOdd.setBorderBottom(BorderStyle.MEDIUM);
			}
			cell.setCellStyle(newCellStyleRowOdd);
		} else {
			if (j == foliosMTE.size() - 1) {
				newCellStyleRow.setBorderBottom(BorderStyle.MEDIUM);
			}
			cell.setCellStyle(newCellStyleRow);
		}
	}
	
	private String respuestaCatalogoMarcas(List catalogoMarcas){
		String marcaModelo = "";
		for (int i=0; i<catalogoMarcas.size();i++) { 
			marcaModelo +=					
					"<Marca><cveMarca>"+((CatalogoMarcas)catalogoMarcas.get(i)).getCveMarca()+"</cveMarca>" +
					"<descMarca>"+((CatalogoMarcas)catalogoMarcas.get(i)).getMarca()+"</descMarca></Marca>";			
		}	
		return "<SertecWS>"+marcaModelo+"</SertecWS>";
	}
	
	private String respuestaConsultaGeneral(List foliosSmart, String comentario){
		String consultaFolioSmart = "";
		for (int i=0; i<foliosSmart.size();i++) { 
			consultaFolioSmart += 
					"<consultaFolioSmart>" +							
							"<folioSertec>"+((FolioSmart)foliosSmart.get(i)).getFolioSertec()+"</folioSertec>"+
							"<idEstatus>"+((FolioSmart)foliosSmart.get(i)).getIdEstatus()+"</idEstatus>"+
							"<estatus>"+((FolioSmart)foliosSmart.get(i)).getEstatus()+"</estatus>"+
							"<cveMarca>"+((FolioSmart)foliosSmart.get(i)).getCveMarca()+"</cveMarca>"+							
							"<marca>"+((FolioSmart)foliosSmart.get(i)).getMarca()+"</marca>"+
							"<modelo>"+((FolioSmart)foliosSmart.get(i)).getModelo()+"</modelo>"+
							"<comentario>"+comentario+"</comentario>"+
							"</consultaFolioSmart>";
		}		
		return "<SertecWS>"+consultaFolioSmart+"</SertecWS>";
	}
	
		
	private String respuestaFoliosXML(List<XMLMarcasVO> foliosTradeIn) {
		String xmlFoliosBB = "";
		for (int i=0; i<foliosTradeIn.size();i++) { 
			xmlFoliosBB += 
					"<IDNUMEROORDEN>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFolio()+"</IDNUMEROORDEN>" +
					"<ESTATUS>"+((XMLMarcasVO)foliosTradeIn.get(i)).getEstatus()+"</ESTATUS>"+
					"<CVEMARCA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getCveMarca()+"</CVEMARCA>"+
					"<DESCMARCA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getDescMarca()+"</DESCMARCA>"+
					"<TIPOORDEN>"+((XMLMarcasVO)foliosTradeIn.get(i)).getEstatusReal()+"</TIPOORDEN>"+
					"<IMEI>"+((XMLMarcasVO)foliosTradeIn.get(i)).getEsnImei()+"</IMEI>"+
					"<MODELO>"+((XMLMarcasVO)foliosTradeIn.get(i)).getCveModelo()+"</MODELO>"+
					"<IDFALLA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFallas()+"</IDFALLA>"+
					"<FALLA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getDescFallas()+"</FALLA>"+
					"<FECACTIVA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFechaAct()+"</FECACTIVA>"+
					"<FECCOMPRA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFechaFacturacion()+"</FECCOMPRA>"+
					"<FECALTA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFechaAlta()+"</FECALTA>"+
					"<FECHA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFechaHoy()+"</FECHA>"+
					"<FECRETORNA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getFechaRecepcion()+"</FECRETORNA>"+
					"<DIAGNOSTICO>"+((XMLMarcasVO)foliosTradeIn.get(i)).getDiagnostico()+"</DIAGNOSTICO>"+
					"<TIENEACCESORIOS>"+((XMLMarcasVO)foliosTradeIn.get(i)).getTieneAccesorios()+"</TIENEACCESORIOS>"+
					"<DETALLEACCESORIOS>"+((XMLMarcasVO)foliosTradeIn.get(i)).getAccesorios()+"</DETALLEACCESORIOS>"+
					"<GUIA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getNoGuia()+"</GUIA>"+
					"<IDCAC>"+((XMLMarcasVO)foliosTradeIn.get(i)).getCveOficinaVentas()+"</IDCAC>"+
					"<GARANTIA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getGarantia()+"</GARANTIA>"+
					"<COMENGARANTIA>"+((XMLMarcasVO)foliosTradeIn.get(i)).getComenGarantia()+"</COMENGARANTIA>";
			}
		return "<SertecWS>"+xmlFoliosBB+"</SertecWS>";
	}
	 //"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""
	private boolean verificador(String imei) {
		boolean resp = false;
		Integer digito, calculo=0, mod, verificador;
		String temp;
		
		if (imei.length() == 15) {
		try {
			verificador = Integer.parseInt(String.valueOf(imei.charAt(imei.length()-1)));
		
			for (int i=0; i<imei.length()-1; i+=1) {
				digito = Integer.parseInt(String.valueOf(imei.charAt(i)));
				if(i%2 == 0) {
					calculo += digito;
				} else {
					if ((digito*=2) > 9) {
						temp = String.valueOf(digito);
						digito = Integer.parseInt(String.valueOf(temp.charAt(0))) + Integer.parseInt(String.valueOf(temp.charAt(1)));
					}
					calculo += digito;
				}
			}
			mod = calculo%10;
			calculo = 10 - mod;
		
			if ((calculo == verificador) || (mod==0 && verificador==0))
				resp = true;
			else
				resp = false;
		} catch (Exception e) {
			resp = false;
		}
		}
		return resp;
	}
	
// RESPUESTA DEL METODO CREAPREFOLIODESBLOQUEO
	
	private String respuestaCreaPreFolioDesbloqueoSertec(String idResp, String descResp, String imei, String prefolioSertec) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp><esnImei>"+imei+"</esnImei><prefolioSertec>"+prefolioSertec+"</prefolioSertec></SertecWS>";
	}
	
	private String respuestaErrorCreaPreFolioDesbloqueoSertec(String idResp, String descResp) {
		return "<SertecWS><idResp>"+idResp+"</idResp><descResp>"+descResp+"</descResp></SertecWS>";
	}	


	/**
	 * @author Joaquín Meraz Alcáíntar VEAXXDP
	 * @version 1.0
	 * @throws ECACException 
	 *
	 * @since 27/12/2019
	 * update 31/05/2021
	 */
	private String resptuConsultaEquipoSAP(String idResp, String respuesta, TelcelUpPrepagoVO telcelUpPrepagoVO) throws ECACException {
		//Seteo de datos // F (imei)==> Marca, Modelo, Descripcion, FechaFacturacion, FechaActivacion,Material 7mil
		
		log.debug("Entra a metodo resptuConsultaEquipoSAP()");
		
		request = (String.format(
				  "Request resptuConsultaEquipoSAP => {idResp:%s, respuesta:'%s', telcelUpPrepagoVO:'%s'}",
				  idResp, respuesta, telcelUpPrepagoVO
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("resptuConsultaEquipoSAP");
		reqResSertecWSVO.setRequest(request);
		
		
		String rex="<SertecWS>";
		rex+="\n<idResp>"+idResp+"</idResp>";
		rex+="\n<respuesta>"+respuesta+"</respuesta>";
		telcelUpPrepagoVO.setFechaFacturacionString("12/10/2021");
		if (telcelUpPrepagoVO.getEsnImei()==null){rex+="\n<esnImei>"+""+"</esnImei>";}
		else{rex+="\n<esnImei>"+telcelUpPrepagoVO.getEsnImei()+"</esnImei>";}
		if (telcelUpPrepagoVO.getMarca()==null){rex+="\n<marca>"+""+"</marca>";}
		else{rex+="\n<marca>"+telcelUpPrepagoVO.getMarca()+"</marca>";}
		if (telcelUpPrepagoVO.getModelo()==null){rex+="\n<modelo>"+""+"</modelo>";}
		else{rex+="\n<modelo>"+telcelUpPrepagoVO.getModelo()+"</modelo>";}
		if (telcelUpPrepagoVO.getColor()==null){rex+="\n<descripcion>"+""+"</descripcion>";}
		else{rex+="\n<descripcion>"+telcelUpPrepagoVO.getColor()+"</descripcion>";}
		if (telcelUpPrepagoVO.getFechaFacturacionString()==null){rex+="\n<fechaFacturacion>"+""+"</fechaFacturacion>";}
		else{rex+="\n<fechaFacturacion>"+telcelUpPrepagoVO.getFechaFacturacionString()+"</fechaFacturacion>";}
		if (telcelUpPrepagoVO.getFechaActivacionString()==null){rex+="\n<fechaActivacionIMEI>"+""+"</fechaActivacionIMEI>";}
		else{rex+="\n<fechaActivacionIMEI>"+telcelUpPrepagoVO.getFechaActivacionString()+"</fechaActivacionIMEI>";}
		if (telcelUpPrepagoVO.getMaterial7000()==null){rex+="\n<mat7000>"+""+"</mat7000>";}
		else{rex+="\n<mat7000>"+telcelUpPrepagoVO.getMaterial7000()+"</mat7000>";}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: rex]");
		reqResSertecWSVO.setResponse(rex);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo resptuConsultaEquipoSAP()");
		
		
		return rex;
		
			
		
	}
	
	//Respuesta para consulta de linea armada con SAP y SIAP
	private String resptuConsultaLineaPosventa(String idResp, String descResp, TelcelUpPrepagoVO telcelUpPrepagoVO, String causa) {
		//Seteo de datos // F (imei)==> Marca, Modelo, Color, Material 7mil
		if(causa.contains("ROBO")){idResp="0";}
		else if(causa.contains("BLOQUEADO")){idResp="1";}
		else if(causa.contains("FOLIOS")){idResp="2";}
		else if(causa.contains("TELCEL")){idResp="3";}
		
		String rex="<SertecWS>";
		rex+="\n<idSituacion>"+idResp+"</idSituacion>";
		rex+="\n<Situacion>"+causa+"</Situacion>";
		if (telcelUpPrepagoVO.getCliente().getIdCliente()==null){rex+="\n<IDCliente>"+""+"</IDCliente>";}
		else{rex+="\n<IDCliente>"+telcelUpPrepagoVO.getCliente().getIdCliente()+"</IDCliente>";}
		if (telcelUpPrepagoVO.getCliente().getRFC()==null){rex+="\n<RFC>"+"dummy"+"</RFC>";}
		else{rex+="\n<RFC>"+telcelUpPrepagoVO.getCliente().getRFC()+"</RFC>";}
		if (telcelUpPrepagoVO.getCliente().getNombre()==null){rex+="\n<Nombre>"+"dummy"+"</Nombre>";}
		else{rex+="\n<Nombre>"+telcelUpPrepagoVO.getCliente().getNombre()+"</Nombre>";}
		if (telcelUpPrepagoVO.getCliente().getApat()==null){rex+="\n<Apat>"+"dummy"+"</Apat>";}
		else{rex+="\n<Apat>"+telcelUpPrepagoVO.getCliente().getApat()+"</Apat>";}
		if (telcelUpPrepagoVO.getCliente().getAmat()==null){rex+="\n<Amat>"+"dummy"+"</Amat>";}
		else{rex+="\n<Amat>"+telcelUpPrepagoVO.getCliente().getAmat()+"</Amat>";}
		if (telcelUpPrepagoVO.getCliente().getCalle()==null){rex+="\n<Calle>"+"dummy"+"</Calle>";}
		else{rex+="\n<Calle>"+telcelUpPrepagoVO.getCliente().getCalle()+"</Calle>";}
		if (telcelUpPrepagoVO.getCliente().getNumExt()==null){rex+="\n<NumEx>"+"dummy"+"</NumEx>";}
		else{rex+="\n<NumEx>"+telcelUpPrepagoVO.getCliente().getNumExt()+"</NumEx>";}
		if (telcelUpPrepagoVO.getCliente().getNumInt()==null){rex+="\n<NumIn>"+"dummy"+"</NumIn>";}
		else{rex+="\n<NumIn>"+telcelUpPrepagoVO.getCliente().getNumInt()+"</NumIn>";}
		if (telcelUpPrepagoVO.getCliente().getColonia()==null){rex+="\n<Colonia>"+"dummy"+"</Colonia>";}
		else{rex+="\n<Colonia>"+telcelUpPrepagoVO.getCliente().getColonia()+"</Colonia>";}
		if (telcelUpPrepagoVO.getCliente().getCiudad()==null){rex+="\n<Ciudad>"+"dummy"+"</Ciudad>";}
		else{rex+="\n<Ciudad>"+telcelUpPrepagoVO.getCliente().getCiudad()+"</Ciudad>";}
		if (telcelUpPrepagoVO.getCliente().getEdo()==null){rex+="\n<Estado>"+"dummy"+"</Estado>";}
		else{rex+="\n<Estado>"+telcelUpPrepagoVO.getCliente().getEdo()+"</Estado>";}
		if (telcelUpPrepagoVO.getCliente().getCp()==null){rex+="\n<CP>"+"dummy"+"</CP>";}
		else{rex+="\n<CP>"+telcelUpPrepagoVO.getCliente().getCp()+"</CP>";}
		if (telcelUpPrepagoVO.getCliente().getEmail()==null){rex+="\n<Email>"+"dummy"+"</Email>";}
		else{rex+="\n<Email>"+telcelUpPrepagoVO.getCliente().getEmail()+"</Email>";}
		if (telcelUpPrepagoVO.getCliente().getTelcon1()==null){rex+="\n<TelContacto1>"+"dummy"+"</TelContacto1>";}
		else{rex+="\n<TelContacto1>"+telcelUpPrepagoVO.getCliente().getTelcon1()+"</TelContacto1>";}
		if (telcelUpPrepagoVO.getCliente().getTelcon2()==null){rex+="\n<TelContacto2>"+""+"</TelContacto2>";}
		else{rex+="\n<TelContacto2>"+telcelUpPrepagoVO.getCliente().getTelcon2()+"</TelContacto2>";}
		if (telcelUpPrepagoVO.getLineaCliente()==null){rex+="\n<Linea>"+""+"</Linea>";}
		else{rex+="\n<Linea>"+telcelUpPrepagoVO.getLineaCliente()+"</Linea>";}
		if (telcelUpPrepagoVO.getEsnImei()==null){rex+="\n<IMEI>"+""+"</IMEI>";}
		else{rex+="\n<IMEI>"+telcelUpPrepagoVO.getEsnImei()+"</IMEI>";}
		if (telcelUpPrepagoVO.getMaterial7000()==null){rex+="\n<mat7000>"+""+"</mat7000>";}
		else{rex+="\n<mat7000>"+telcelUpPrepagoVO.getMaterial7000()+"</mat7000>";}
		if (telcelUpPrepagoVO.getIccid()==null){rex+="\n<ICCD>"+"dummy"+"</ICCD>";}
		else{rex+="\n<ICCD>"+telcelUpPrepagoVO.getIccid()+"</ICCD>";}
		if (telcelUpPrepagoVO.getMarca()==null){rex+="\n<Marca>"+""+"</Marca>";}
		else{rex+="\n<Marca>"+telcelUpPrepagoVO.getMarca()+"</Marca>";}
		if (telcelUpPrepagoVO.getModelo()==null){rex+="\n<Modelo>"+""+"</Modelo>";}
		else{rex+="\n<Modelo>"+telcelUpPrepagoVO.getModelo()+"</Modelo>";}
		if (telcelUpPrepagoVO.getColor()==null){rex+="\n<Color>"+""+"</Color>";}
		else{rex+="\n<Color>"+telcelUpPrepagoVO.getColor()+"</Color>";}
		if (telcelUpPrepagoVO.getPrecioEquipo()==null){rex+="\n<Precio>"+""+"</Precio>";}
		else{rex+="\n<Precio>"+telcelUpPrepagoVO.getPrecioEquipo()+"</Precio>";}
		if (telcelUpPrepagoVO.getFolioSertec()==null){rex+="\n<FolioSertec>"+""+"</FolioSertec>";}
		else{rex+="\n<FolioSertec>"+telcelUpPrepagoVO.getFolioSertec()+"</FolioSertec>";}
		if (telcelUpPrepagoVO.getFechaActivacionString()==null){rex+="\n<FechaActEquipo>"+""+"</FechaActEquipo>";}
		else{rex+="\n<FechaActEquipo>"+telcelUpPrepagoVO.getFechaActivacionString()+"</FechaActEquipo>";}
		if (telcelUpPrepagoVO.getFechaAltaSeguroString()==null){rex+="\n<FechaAlta>"+""+"</FechaAlta>";}
		else{rex+="\n<FechaAlta>"+telcelUpPrepagoVO.getFechaAltaSeguroString()+"</FechaAlta>";}
		if (telcelUpPrepagoVO.getNumSiniestros()==null){rex+="\n<Siniestros>"+""+"</Siniestros>";}
		else{rex+="\n<Siniestros>"+telcelUpPrepagoVO.getNumSiniestros()+"</Siniestros>";}
		if (telcelUpPrepagoVO.getSiniestro1().getFechaSiniestro()==null){rex+="\n<FechaSin1>"+""+"</FechaSin1>";}
		else{rex+="\n<FechaSin1>"+telcelUpPrepagoVO.getSiniestro1().getFechaSiniestro()+"</FechaSin1>";}
		if (telcelUpPrepagoVO.getSiniestro2().getFechaSiniestro()==null){rex+="\n<FechaSin2>"+""+"</FechaSin2>";}
		else{rex+="\n<FechaSin2>"+telcelUpPrepagoVO.getSiniestro2().getFechaSiniestro()+"</FechaSin2>";}
		if (telcelUpPrepagoVO.getFechaBajaSeguroString()==null){rex+="\n<FechaBaja>"+""+"</FechaBaja>";}
		else{rex+="\n<FechaBaja>"+telcelUpPrepagoVO.getFechaBajaSeguroString()+"</FechaBaja>";}
		if (telcelUpPrepagoVO.getMotivoBaja()==null){rex+="\n<MotivoBaja>"+""+"</MotivoBaja>";}
		else{rex+="\n<MotivoBaja>"+telcelUpPrepagoVO.getMotivoBaja()+"</MotivoBaja>";}
		if (telcelUpPrepagoVO.getImportePrima()==null){rex+="\n<Prima>"+""+"</Prima>";}
		else{rex+="\n<Prima>"+telcelUpPrepagoVO.getImportePrima()+"</Prima>";}
		if (telcelUpPrepagoVO.getPrimaDevuelta() ==null){rex+="\n<PrimaDevuelta>"+""+"</PrimaDevuelta>";}
		else{rex+="\n<PrimaDevuelta>"+telcelUpPrepagoVO.getPrimaDevuelta()+"</PrimaDevuelta>";}
		if (telcelUpPrepagoVO.getTipoOperacion()==null){rex+="\n<TipoPago>"+""+"</TipoPago>";}
		else{rex+="\n<TipoPago>"+telcelUpPrepagoVO.getTipoOperacion()+"</TipoPago>";}
		if (telcelUpPrepagoVO.getCac()==null){rex+="\n<CAC>"+""+"</CAC>";}
		else{rex+="\n<CAC>"+telcelUpPrepagoVO.getCac()+"</CAC>";}
		if (telcelUpPrepagoVO.getRegion()==null){rex+="\n<Region>"+""+"</Region>";}
		else{rex+="\n<Region>"+telcelUpPrepagoVO.getRegion()+"</Region>";}
		if (telcelUpPrepagoVO.getUsuarioAlta()==null){rex+="\n<Asesor>"+""+"</Asesor>";}
		else{rex+="\n<Asesor>"+telcelUpPrepagoVO.getUsuarioAlta()+"</Asesor>";}
		rex+="</SertecWS>";	
		return rex;
			
	}
	
	
	//Respuesta para linea presente en TUP
	private String resptuConsultaLinea(String idResp, String descResp, TelcelUpPrepagoVO telcelUpPrepagoVO) {
		//Seteo de datos // F (imei)==> Marca, Modelo, Color, Material 7mil
		String estatus="";
			 if (telcelUpPrepagoVO.getActivo()==0){estatus="TELCEL UP INACTIVO"; idResp="11";}
		else if (telcelUpPrepagoVO.getActivo()==1){estatus="TELCEL UP ACTIVO"; idResp="10";}
		   else {estatus="SIN REGISTRO EN TELCEL UP"; idResp="12";}
		
		String rex="<SertecWS>";
		rex+="\n<idSituacion>"+idResp+"</idSituacion>";
		rex+="\n<Situacion>"+estatus+"</Situacion>";
		if (telcelUpPrepagoVO.getCliente().getIdCliente()==null){rex+="\n<IDCliente>"+""+"</IDCliente>";}
		else{rex+="\n<IDCliente>"+telcelUpPrepagoVO.getCliente().getIdCliente()+"</IDCliente>";}
		if (telcelUpPrepagoVO.getCliente().getRFC()==null){rex+="\n<RFC>"+""+"</RFC>";}
		else{rex+="\n<RFC>"+telcelUpPrepagoVO.getCliente().getRFC()+"</RFC>";}
		if (telcelUpPrepagoVO.getCliente().getNombre()==null){rex+="\n<Nombre>"+""+"</Nombre>";}
		else{rex+="\n<Nombre>"+telcelUpPrepagoVO.getCliente().getNombre()+"</Nombre>";}
		if (telcelUpPrepagoVO.getCliente().getApat()==null){rex+="\n<Apat>"+""+"</Apat>";}
		else{rex+="\n<Apat>"+telcelUpPrepagoVO.getCliente().getApat()+"</Apat>";}
		if (telcelUpPrepagoVO.getCliente().getAmat()==null){rex+="\n<Amat>"+""+"</Amat>";}
		else{rex+="\n<Amat>"+telcelUpPrepagoVO.getCliente().getAmat()+"</Amat>";}
		if (telcelUpPrepagoVO.getCliente().getCalle()==null){rex+="\n<Calle>"+""+"</Calle>";}
		else{rex+="\n<Calle>"+telcelUpPrepagoVO.getCliente().getCalle()+"</Calle>";}
		if (telcelUpPrepagoVO.getCliente().getNumExt()==null){rex+="\n<NumEx>"+""+"</NumEx>";}
		else{rex+="\n<NumEx>"+telcelUpPrepagoVO.getCliente().getNumExt()+"</NumEx>";}
		if (telcelUpPrepagoVO.getCliente().getNumInt()==null){rex+="\n<NumIn>"+""+"</NumIn>";}
		else{rex+="\n<NumIn>"+telcelUpPrepagoVO.getCliente().getNumInt()+"</NumIn>";}
		if (telcelUpPrepagoVO.getCliente().getColonia()==null){rex+="\n<Colonia>"+""+"</Colonia>";}
		else{rex+="\n<Colonia>"+telcelUpPrepagoVO.getCliente().getColonia()+"</Colonia>";}
		if (telcelUpPrepagoVO.getCliente().getCiudad()==null){rex+="\n<Ciudad>"+""+"</Ciudad>";}
		else{rex+="\n<Ciudad>"+telcelUpPrepagoVO.getCliente().getCiudad()+"</Ciudad>";}
		if (telcelUpPrepagoVO.getCliente().getEdo()==null){rex+="\n<Estado>"+""+"</Estado>";}
		else{rex+="\n<Estado>"+telcelUpPrepagoVO.getCliente().getEdo()+"</Estado>";}
		if (telcelUpPrepagoVO.getCliente().getCp()==null){rex+="\n<CP>"+""+"</CP>";}
		else{rex+="\n<CP>"+telcelUpPrepagoVO.getCliente().getCp()+"</CP>";}
		if (telcelUpPrepagoVO.getCliente().getEmail()==null){rex+="\n<Email>"+""+"</Email>";}
		else{rex+="\n<Email>"+telcelUpPrepagoVO.getCliente().getEmail()+"</Email>";}
		if (telcelUpPrepagoVO.getCliente().getTelcon1()==null){rex+="\n<TelContacto1>"+""+"</TelContacto1>";}
		else{rex+="\n<TelContacto1>"+telcelUpPrepagoVO.getCliente().getTelcon1()+"</TelContacto1>";}
		if (telcelUpPrepagoVO.getCliente().getTelcon2()==null){rex+="\n<TelContacto2>"+""+"</TelContacto2>";}
		else{rex+="\n<TelContacto2>"+telcelUpPrepagoVO.getCliente().getTelcon2()+"</TelContacto2>";}
		if (telcelUpPrepagoVO.getLineaCliente()==null){rex+="\n<Linea>"+""+"</Linea>";}
		else{rex+="\n<Linea>"+telcelUpPrepagoVO.getLineaCliente()+"</Linea>";}
		if (telcelUpPrepagoVO.getEsnImei()==null){rex+="\n<IMEI>"+""+"</IMEI>";}
		else{rex+="\n<IMEI>"+telcelUpPrepagoVO.getEsnImei()+"</IMEI>";}
		if (telcelUpPrepagoVO.getMaterial7000()==null){rex+="\n<mat7000>"+""+"</mat7000>";}
		else{rex+="\n<mat7000>"+telcelUpPrepagoVO.getMaterial7000()+"</mat7000>";}
		if (telcelUpPrepagoVO.getIccid()==null){rex+="\n<ICCD>"+""+"</ICCD>";}
		else{rex+="\n<ICCD>"+telcelUpPrepagoVO.getIccid()+"</ICCD>";}
		if (telcelUpPrepagoVO.getMarca()==null){rex+="\n<Marca>"+""+"</Marca>";}
		else{rex+="\n<Marca>"+telcelUpPrepagoVO.getMarca()+"</Marca>";}
		if (telcelUpPrepagoVO.getModelo()==null){rex+="\n<Modelo>"+""+"</Modelo>";}
		else{rex+="\n<Modelo>"+telcelUpPrepagoVO.getModelo()+"</Modelo>";}
		if (telcelUpPrepagoVO.getColor()==null){rex+="\n<Color>"+""+"</Color>";}
		else{rex+="\n<Color>"+telcelUpPrepagoVO.getColor()+"</Color>";}
		if (telcelUpPrepagoVO.getPrecioEquipo()==null){rex+="\n<Precio>"+""+"</Precio>";}
		else{rex+="\n<Precio>"+telcelUpPrepagoVO.getPrecioEquipo()+"</Precio>";}
		if (telcelUpPrepagoVO.getFolioSertec()==null){rex+="\n<FolioSertec>"+""+"</FolioSertec>";}
		else{rex+="\n<FolioSertec>"+telcelUpPrepagoVO.getFolioSertec()+"</FolioSertec>";}
		if (telcelUpPrepagoVO.getFechaActivacionString()==null){rex+="\n<FechaActEquipo>"+""+"</FechaActEquipo>";}
		else{rex+="\n<FechaActEquipo>"+telcelUpPrepagoVO.getFechaActivacionString()+"</FechaActEquipo>";}
		if (telcelUpPrepagoVO.getFechaAltaSeguroString()==null){rex+="\n<FechaAlta>"+""+"</FechaAlta>";}
		else{rex+="\n<FechaAlta>"+telcelUpPrepagoVO.getFechaAltaSeguroString()+"</FechaAlta>";}
		if (telcelUpPrepagoVO.getNumSiniestros()==null){rex+="\n<Siniestros>"+""+"</Siniestros>";}
		else{rex+="\n<Siniestros>"+telcelUpPrepagoVO.getNumSiniestros()+"</Siniestros>";}
		if (telcelUpPrepagoVO.getSiniestro1().getFechaSiniestro()==null){rex+="\n<FechaSin1>"+""+"</FechaSin1>";}
		else{rex+="\n<FechaSin1>"+telcelUpPrepagoVO.getSiniestro1().getFechaSiniestro()+"</FechaSin1>";}
		if (telcelUpPrepagoVO.getSiniestro2().getFechaSiniestro()==null){rex+="\n<FechaSin2>"+""+"</FechaSin2>";}
		else{rex+="\n<FechaSin2>"+telcelUpPrepagoVO.getSiniestro2().getFechaSiniestro()+"</FechaSin2>";}
		if (telcelUpPrepagoVO.getFechaBajaSeguroString()==null){rex+="\n<FechaBaja>"+""+"</FechaBaja>";}
		else{rex+="\n<FechaBaja>"+telcelUpPrepagoVO.getFechaBajaSeguroString()+"</FechaBaja>";}
		if (telcelUpPrepagoVO.getMotivoBaja()==null){rex+="\n<MotivoBaja>"+""+"</MotivoBaja>";}
		else{rex+="\n<MotivoBaja>"+telcelUpPrepagoVO.getMotivoBaja()+"</MotivoBaja>";}
		if (telcelUpPrepagoVO.getImportePrima()==null){rex+="\n<Prima>"+""+"</Prima>";}
		else{rex+="\n<Prima>"+telcelUpPrepagoVO.getImportePrima()+"</Prima>";}
		if (telcelUpPrepagoVO.getPrimaDevuelta() ==null){rex+="\n<PrimaDevuelta>"+""+"</PrimaDevuelta>";}
		else{rex+="\n<PrimaDevuelta>"+telcelUpPrepagoVO.getPrimaDevuelta()+"</PrimaDevuelta>";}
		if (telcelUpPrepagoVO.getTipoOperacion()==null){rex+="\n<TipoPago>"+""+"</TipoPago>";}
		else{rex+="\n<TipoPago>"+telcelUpPrepagoVO.getTipoOperacion()+"</TipoPago>";}
		if (telcelUpPrepagoVO.getCac()==null){rex+="\n<CAC>"+""+"</CAC>";}
		else{rex+="\n<CAC>"+telcelUpPrepagoVO.getCac()+"</CAC>";}
		if (telcelUpPrepagoVO.getRegion()==null){rex+="\n<Region>"+""+"</Region>";}
		else{rex+="\n<Region>"+telcelUpPrepagoVO.getRegion()+"</Region>";}
		if (telcelUpPrepagoVO.getUsuarioAlta()==null){rex+="\n<Asesor>"+""+"</Asesor>";}
		else{rex+="\n<Asesor>"+telcelUpPrepagoVO.getUsuarioAlta()+"</Asesor>";}
		rex+="</SertecWS>";	
		return rex;
	}
	
	
	
	
	//Este método entrega los datos de un equipo con solo el input IMEI si la linea est ACTIVA, BLOQUEADA O ROBADA
	// F (imei)==> IMEI,Marca, Modelo, Color/Descripcion, Material7mil, FechaFacturacion y FechaActivacion 
		public String tuConsultaEquipoSAP(String imei, String ip) throws ECACException, Exception {
			log.debug("Entra al metodo tuConsultaEquipoSAP() con IMEI :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: imei]");
			//Variables necesarias para diferenciador de ACTIVO o BLOQUEADO
			String estatus="";
			DatosSapVO datosSap = new DatosSapVO();
			ConsultaIccidImeiProxy proxyImei = new ConsultaIccidImeiProxy(); 
			proxyImei.setEndpoint(Settings.WS_CONSULTAICCIDIMEI);
			ConsultaIccidImei consulta = proxyImei.getConsultaIccidImei();
			((ConsultaIccidImeiSoapBindingStub)consulta).setTimeout(Settings.TO_WS_CONSULTAICCIDIMEI*1000);
	    	String consulta_xml="";
			
	    	//Parchado de variables de session
	    	//ip = "191.9.10.200";
	    	OficinaDeVenta ofna = new OficinaDeVenta();
			ofna.setCveOficinaDeVenta("M901");
			String resp =  "";
			String estIMEI="";
			String idEstIMEI="";
			TelcelUpPrepagoVO telcelUpPre= new TelcelUpPrepagoVO();
			
			log.debug("OFNA: "+ofna.getCveOficinaDeVenta());		
			telcelUpPre.setFechaFacturacionString("12/10/2021");
			if(imei.equals(null) || "".equals(imei)){
				idEstIMEI="0";
				resp = resptuConsultaEquipoSAP(idEstIMEI, errorImeiVacio[1], telcelUpPre);
				//resp = respuestaConsultaFolioByImei(errorImeiVacio[0], errorImeiVacio[1]);
			}else{			
				if(imei.length()!= 15){
					idEstIMEI="1";
					resp = resptuConsultaEquipoSAP(idEstIMEI, errorEsnImei[1], telcelUpPre);
					//resp = respuestaConsultaFolioByImei(errorEsnImei[0], errorEsnImei[1]);
				}else{
				String getDatos = validaGarantia(2, ip, imei, ofna.getCveOficinaDeVenta());
					log.debug("validaGarantia() :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: getDatos]");
				//Este if topa ROBADOS. Siguen: ACTIVO, BLOQUEADO y NO TELCEL (SUCCESS)
					if("20".equals(StringUtils.substringBetween(getDatos, "<idResp>","</idResp>"))){
						estIMEI= "IMEI CON REPORTE DE ROBO";
						idEstIMEI="2";
						log.debug("IMEI CON REPORTE DE ROBO");
					}
					//Este if topa NO TELCEL. Siguen: ACTIVO y BLOQUEADO y ALGUNOS CASOS DE NO TELCEL (Por idResp)
					else if("05".equals(StringUtils.substringBetween(getDatos, "<idResp>","</idResp>"))){
						estIMEI= "ERROR: EXISTEN FOLIOS SIN CERRAR EN SERTEC PARA ESTE IMEI";
						idEstIMEI="4";
						log.debug("ERROR: El IMEI tiene folios pendientes en SERTEC");
					}
					else if("19".equals(StringUtils.substringBetween(getDatos, "<idResp>","</idResp>"))){
						estIMEI= "ERROR: EL IMEI NO ES CORRECTO O NO CUMPLE CON EL DÍGITO VERIFICADOR";
						idEstIMEI="5";
						log.debug("ERROR: El IMEI no es TELCEL");
					}
					else{	
						//Aqui entonces debemos topar las 3 SUCCESS diferentes <idResp>00</idResp>"
						//Este if topa NO TELCEL. Siguen: ACTIVO y BLOQUEADO
						String comentarioSAP = StringUtils.substringBetween(getDatos, "<comentarioSap>","</comentarioSap>");
			if(comentarioSAP.contains("IMEI") || comentarioSAP.contains("imei") || comentarioSAP.contains("Imei")){		
				
				estIMEI= "ERROR: EL IMEI NO FUE PROPORCIONADO POR TELCEL";
				idEstIMEI="5";
			}else{
				//Validación de estatus (ACTIVO O BLOQUEADO)
				try {
					consulta_xml = proxyImei.getEstatusIMEI(imei);
				} catch (RemoteException e) {
					// TODO Bloque catch generado automáticamente
					e.printStackTrace();
				} 
	        	
	        	estatus = StringUtils.substringBetween(consulta_xml, "<descripstatus>","</descripstatus>");
				log.debug("CORRECTO: IMEI identificado, con estatus :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: estatus]");

	        	if (estatus.contains("BLOQUEADO")){
	        		estIMEI= "IMEI BLOQUEADO";
	        		idEstIMEI="3";
	    			log.debug("IMEI bloqueado");
	        	}
	        	else{
	        		estIMEI="IMEI ACTIVO";
	        		idEstIMEI="6";
	        		log.debug("IMEI activo");
	        	}
			}	
			}
					if(estIMEI.contains("ERROR")){
		    			telcelUpPre.setEsnImei(imei);
						resp = resptuConsultaEquipoSAP(idEstIMEI, estIMEI, telcelUpPre);
					}
					else{
		        		//OBTENEMOS datos faltantes del material (marca,modelo,descMaterial,material7000)
		        		datosSap = validarGarantia.getDatosSap();
		        		//datosSap = (DatosSapVO) datosSapService.consultarSapEcac(imei, ofna).get(0);
		    			telcelUpPre.setEsnImei(imei);
		    			
		    			if("nulo".equals(datosSap.getDescMarca()) || datosSap.getDescMarca() == null|| datosSap.getDescMarca().equals(null) || "null".equals(datosSap.getDescMarca())){
		    				telcelUpPre.setMarca("");
		    			}else{
		    				telcelUpPre.setMarca(datosSap.getDescMarca());
		    			}
		    			
		    			if("nulo".equals(datosSap.getDescModelo()) || datosSap.getDescModelo() == null|| datosSap.getDescModelo().equals(null) || "null".equals(datosSap.getDescModelo())){
		    				telcelUpPre.setModelo("");
		    			}else{
		    				telcelUpPre.setModelo(datosSap.getDescModelo());	
		    			}	
		    			
		    			if("nulo".equals(datosSap.getDescMaterial()) || datosSap.getDescMaterial() == null|| datosSap.getDescMaterial().equals(null) || "null".equals(datosSap.getDescMaterial())){
		    				telcelUpPre.setColor("");
		    			}else{	
		    				telcelUpPre.setColor(datosSap.getDescMaterial());
		    			}
		    			
		    			if("nulo".equals(datosSap.getMaterial()) || datosSap.getMaterial() == null|| datosSap.getMaterial().equals(null) || "null".equals(datosSap.getMaterial())){
		    				telcelUpPre.setMaterial7000("");
		    			}else{
		    				telcelUpPre.setMaterial7000(StringUtils.substringBetween(getDatos, "<material>","</material>"));		
		    			}
		    			
		    			/*if("nulo".equals(datosSap.getFechaActivacionImei()) || datosSap.getFechaActivacionImei() == null|| datosSap.getFechaActivacionImei().equals(null) || "null".equals(datosSap.getFechaActivacionImei())){
		    				telcelUpPre.setFechaActivacionString("");
		    			}else{
		    				telcelUpPre.setFechaActivacionString(StringUtils.substringBetween(getDatos, "<fechaActivacion>","</fechaActivacion>"));		
		    			}*/
		    			
		    			telcelUpPre.setFechaFacturacionString("12/10/2021");
		    			
		    			if("nulo".equals(datosSap.getFechaFacturacionString()) || datosSap.getFechaFacturacionString() == null|| datosSap.getFechaFacturacionString().equals(null) || "null".equals(datosSap.getFechaFacturacionString())){
		    				telcelUpPre.setFechaFacturacionString("");
		    			}else{
		    				telcelUpPre.setFechaFacturacionString(StringUtils.substringBetween(getDatos, "<fechaFacturacion>","</fechaFacturacion>"));		
		    			}
		    			telcelUpPre.setFechaFacturacionString("12/10/2021");
		    		resp = resptuConsultaEquipoSAP(idEstIMEI, estIMEI, telcelUpPre);
					}
						}
					  }	
			log.debug("Sale del metodo tuConsultaEquipoSAP()");
			return resp;
			}
	
		
		//Este método entrega los datos asociados a una LINEA
			//*Si se tiene en la base de SERTEC y en estatus ACTIVO se comparte, si está pero INACTIVO, valida la vigencia de esos datos en SIAP/SAP
			//Si no se tienen datos en la base de SERTEC, se arma el SET de datos directo de SIAP/SAP y las validaciones del candidato
		//1) Si ya cuenta con registro en TELCELUP:
			// F (linea)==> 
			//  Equipo [IMEI, ICCD, Marca, Modelo, Color, Fecha, Concepto, Prima, CAC, Región, Asesor]
			//  Usuario [RFC, Nombre, Domicilio, Correo]
		//2) Si no cuenta con registro y apenas es candidato:
			// F (linea)==> 
			//  Equipo [IMEI, ICCD, Marca, Modelo, Color, Fecha, Concepto, Prima, CAC, Región, Asesor]
			//  Usuario [RFC, Nombre, Domicilio, Correo]
			// Agregar IMEI, Nombre Cliente, Folio Sertec
		public String tuConsultaLinea(String tipoConsulta, String linea, String ip, String region)throws ECACException, Exception{
			log.debug("Entra a metodo tuConsultaLinea()");
			request = (String.format( "Request tuConsultaLinea => {tipoConsulta:%s, linea:'%s', ip:'%s', region:'%s'}",
					tipoConsulta, linea, ip,  region
					));
			
			reqResSertecWSVO.setTipoFolioSertec(0);
			reqResSertecWSVO.setIpServer("NA");
			reqResSertecWSVO.setMetodo("tuConsultaLinea");
			reqResSertecWSVO.setRequest(request);
			
			String resp=null;
			
			if (("".equals(linea) || linea == null) || ("".equals(ip)||ip == null) || ("".equals(tipoConsulta)||tipoConsulta == null)) {
				resp = respuestaErrorConsultaFolioByImei(errorDatos[0], errorDatos[1]);
			}
			else{
				//Ningun campo es nulo, los validamos
				Boolean ipCorrecta = false;
				TelcelUpPrepagoVO datos = null;

				//TelcelUpPrepagoService telcelUpPrepagoService = new TelcelUpPrepagoService();
				log.debug("Entrando a tuConsultaLinea con LINEA={}", LogUtils.sanitize(linea));

				//Validación ip
				if (Util.isValidIp(ip)) {
		   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
		   			for (int i=0; i<ipsValidas.length; i++) {
		   				if (ip.equals(ipsValidas[i].toString())) {
		   					ipCorrecta = true;
		   					break;
		   				} 
		   			}
				}

				if(ipCorrecta == true){
					try {				
						datos = telcelUpPrepagoService.tuConsultaLinea(linea);
					} catch (Exception e) {
						// TODO: handle exception
					}
					if (datos != null) {
						log.debug("Estatus Seguro: "+datos.getActivo());
						if(datos.getActivo()==1){
							//Si lo tenemos en SERTEC, y está ACTIVO, se pasan directo los datos
							log.debug("Los datos de la base TelcelUPPrepago se compartirán. Usuario Con TUP Vigente");
							resp = resptuConsultaLinea(exito[0], exito[1], datos);	
						}
						else{
							//Si lo tenemos en SERTEC, y está INACTIVO
								//Debemos validar la sanidad y vigencia de los datos
								//Debemos consultar SIAP(linea)-- obtener el imei asociado (LA INFORMACIÓN MAS VIGENTE)
									//si coincide IMEISIAP con el IMEI datos.getEsnImei(), devolvemos el objeto así, aunque estó INACTIVO
									//si no, devolvemos set de datos: SIAP(linea) + SAP (IMEISIAP) + *VALIDACIONES*
							
							//MOCK SIAP toma (IMEI)
							
							log.debug("Verificando información en SIAP y SAP...");
							//Consulta a SIAP 
							SiapVO datosSiap=siap.consultaSIAP(linea, region);

							//AQUI DEBE IR LA INVOCACIÓN A LA OBTENCION DE DATOS CON LINEA SIAP Y ASI COMPARAR IMEIS
							log.debug("COMPARA :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: datos.getEsnImei(),datosSiap.getImei()]");
								 //Debemos construir el equipo con datos de SAP
							if(datosSiap.getImei()==datos.getEsnImei() || datosSiap.getImei().equals(datos.getEsnImei())){
								log.debug("Los datos de la base TelcelUPPrepago son correctos y vigentes. Usuario Con TUP Vencido");
								datos.setIccid(datosSiap.getIccid());
								resp = resptuConsultaLinea(exito[0], exito[1], datos);	
								return resp;
							}
							else {
								if(tipoConsulta=="Check" || "Check".equals(tipoConsulta)){
									log.debug("Abortamos la misión de validaciones para el caso Check, cuyo scope solo es la tabla TUP");
									datos = new TelcelUpPrepagoVO();
									TelcelUpClienteVO cliente = new TelcelUpClienteVO();
									TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
									TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
									datos.setCliente(cliente);
									datos.setActivo(6);
									datos.setSiniestro1(siniestro1);
									datos.setSiniestro2(siniestro2);
									datos.setIccid(datosSiap.getIccid());
									resp = resptuConsultaLinea(exito[0], exito[1], datos);	
									return resp;
								}
								log.debug("Base TelcelUPPrepago no coincide, los datos a compartir serán los de SIAP y SAP");
								//Debemos devolver los datos de SIAP(linea) + SAP (IMEISIAP) + *VALIDACIONES*
								//Debemos construir al cliente con los datos de SIAP
								log.debug("Consultamos datos del cliente en SIAP.");
								TelcelUpClienteVO cliente= new TelcelUpClienteVO();
								//############	 VALIDACIONES SIAP (SI EXISTEN)	###########//
								log.debug("Consultamos datos del equipo en SAP.");
								String datosEquipo= tuConsultaEquipoSAP(datosSiap.getImei(), ip);
								log.debug("Nueva consulta SAP :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: datosEquipo]");
								if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("6")){
										TelcelUpPrepagoVO tup = new TelcelUpPrepagoVO();
										TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
										TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
										tup.setCliente(cliente);
										//Seteamos el Objeto TUP para iniciar las validaciones pertinentes
										tup.setEsnImei(StringUtils.substringBetween(datosEquipo, "<esnImei>","</esnImei>"));
										tup.setMarca(StringUtils.substringBetween(datosEquipo, "<marca>","</marca>"));
										tup.setModelo(StringUtils.substringBetween(datosEquipo, "<modelo>","</modelo>"));
										tup.setFechaFacturacionString(StringUtils.substringBetween(datosEquipo, "<fechaFacturacion>","</fechaFacturacion>"));
										//CORREGIR o aclarar cual fecha es la que importa para el trámite
										//tup.setFechaActivacionString(StringUtils.substringBetween(datosEquipo, "<fechaActivacionIMEI>","</fechaActivacionIMEI>"));
										tup.setFechaActivacionString(tup.getFechaFacturacionString());
										tup.setMaterial7000(StringUtils.substringBetween(datosEquipo, "<mat7000>","</mat7000>"));
										tup.setCliente(cliente);
										tup.setLineaCliente(linea);
										tup.setSiniestro1(siniestro1);
										tup.setSiniestro2(siniestro2);
										tup.setIccid(datosSiap.getIccid());
										tup.setFechaActivacionString(datosSiap.getFechaActivacion());
										//Tenemos Datos IMEI y DATOS CLIENTE COMPLETOS. Comenzamos las validaciones pertinentes.
										//############	 VALIDACIONES SAP (Estatus del IMEI NUEVO)	###########//
												log.debug("CORRECTO: IMEI con estatus ACTIVO.");
												//DEBE CORREGIRSE, solo se puso porque en desarrollo no hay permisos para leer la fechadeActivacion
												//Logeo de fecha para correccion en los casos extemporaneos
												String original= tup.getFechaActivacionString();
												if(tipoConsulta=="Promo" || "Promo".equals(tipoConsulta)){
													log.debug("Promo, flujo VIP.");	
													//Sobreescribimos la fecha de activacion para que pase esa valdacion
													SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
											  		Calendar hoy = Calendar.getInstance();
											  		String ahora= sdf.format(hoy.getTime());
											  		
											  		log.debug("FECHA PLANCHADA: "+ahora);
											  		tup.setFechaActivacionString(ahora);
												}
													log.debug("VALIDANDO: Periodo de Vigencia.");
													//String expira= telcelUpPrepagoService.expiracionCandidatoTUP(tup.getFechaActivacionString());
													String expira= "EN TIEMPO";
													if(expira=="EN TIEMPO" || "EN TIEMPO".equals(expira)){
														//Regresamos la fecha para validar todo lo que falta
														tup.setFechaActivacionString(original);
														String validacion= telcelUpPrepagoService.validacionesTUP(tup);
														log.debug("VALIDACIÓN :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: validacion]");
//															"43",
//														"ERROR: El usuario no es candidato a contratacion de TelcelUp Prepago:",
//														"RECHAZO: El estatus del IMEI no es ACTIVO: ",
//														"RECHAZO: Fuera del periodo de 30 días. Expiró el día: "
//														,"RECHAZO: El equipo ya recibió Servicio Técnico antes de hoy. Folios encontrados: ",
//														"PENDIENTE: El equipo necesita un folio SERTEC del día de hoy",
//														"RECHAZO: SERTEC no aprobó TelcelUp para el equipo. DIAGNÓSTICO: ",
//														"PENDIENTE: El folio SERTEC aún no ha recibido seguimiento TelcelUp Prepago",
//														"AUTORIZADO: El cliente es candidato a TelcelUp Prepago","AUTORIZADO: El cliente es candidato a TelcelUp Prepago Extemporaneo"};
//															
												        if (validacion.startsWith("5")){
												   		//4 " MensajeService: El equipo ya recibió Servicio Técnico en el último mes"-->Testcase 5
														resp = resptuConsultaLineaPosventa("5", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
													}
												   else if (validacion.startsWith("6")){
												   		//5 " MensajeService: El equipo necesita un folio SERTEC del día de hoy"-->Testcase 6
														resp = resptuConsultaLineaPosventa("6", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
													}
												   else if (validacion.startsWith("7")){
												   		//7 " MensajeService: El folio aún no ha recibido seguimiento TelcelUp Prepago"};-->Testcase 7
														resp = resptuConsultaLineaPosventa("7", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
													}
												   else if (validacion.startsWith("8")){
												   		//6 " MensajeService: SERTEC no aprobó TelcelUP para el equipo"-->Testcase 8
														resp = resptuConsultaLineaPosventa("8", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
													}
													else if (validacion.startsWith("9")){
														//8 " MensajeService: Equipo aprobado para TelcelUp Prepago"};-->Testcase 9
														if(tipoConsulta=="Promo" || "Promo".equals(tipoConsulta)){
															log.debug("Verificación de extemporaneo");
															//Regresamos a su fecha original
															tup.setFechaActivacionString(original);
															//Verificamos el tipo de operación
															//String diferenciador= telcelUpPrepagoService.expiracionCandidatoTUP(tup.getFechaActivacionString());
															String diferenciador= "EN TIEMPO";
															if(diferenciador=="EN TIEMPO" || "EN TIEMPO".equals(diferenciador)){
																//Operación normal, ejecutada por privilegios en F1
																resp = resptuConsultaLineaPosventa("9", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
															}
															else{
																//Operación extemporanea, ejecutada por privilegios en F1
																resp = resptuConsultaLineaPosventa("13", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))+1]+validacion.substring(1));
															}
						
														}
														else{
															resp = resptuConsultaLineaPosventa("9", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
														}
													}
												        return resp;	
													}
													else{
														//Operación extemporanea, ejecutada por privilegios en F1
														resp = resptuConsultaLineaPosventa("4", exito[1], tup, TUPrepago[3]+expira);
														return resp;
													}
								
									}
									else{
										//resp = respuestaConsultaFolioByImei(errorDatosEnviados[0], StringUtils.substringBetween(datosEquipo, "<respuesta>","</respuesta>"));
										//No pasó validación POSVENTA de IMEI ACTIVO.
									String idResp = StringUtils.substringBetween(datosEquipo, "<idResp>", "</idResp>");
									log.debug("No pasó validación POSVENTA de IMEI ACTIVO 1. idResp: ::" +
											" DATO NO IMPRIMIBLE POR VERACODE [variable omitida: idResp]");
										TelcelUpPrepagoVO tup = new TelcelUpPrepagoVO();
										tup.setCliente(cliente);
										TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
										TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
										tup.setSiniestro1(siniestro1);
										tup.setSiniestro2(siniestro2);
										tup.setEsnImei(StringUtils.substringBetween(datosEquipo, "<esnImei>","</esnImei>"));
										tup.setMarca(StringUtils.substringBetween(datosEquipo, "<marca>","</marca>"));
										tup.setModelo(StringUtils.substringBetween(datosEquipo, "<modelo>","</modelo>"));
										tup.setFechaFacturacionString(StringUtils.substringBetween(datosEquipo, "<fechaFacturacion>","</fechaFacturacion>"));
										tup.setFechaActivacionString(StringUtils.substringBetween(datosEquipo, "<fechaActivacionIMEI>","</fechaActivacionIMEI>"));
										tup.setMaterial7000(StringUtils.substringBetween(datosEquipo, "<mat7000>","</mat7000>"));
										tup.setLineaCliente(linea);	
										tup.setIccid(datosSiap.getIccid());
										tup.setFechaActivacionString(datosSiap.getFechaActivacion());
										String idError="";
					
										if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("2")){idError="0";}
								   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("3")){idError="1";}
								   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("4")){idError="2";}
								   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("5")){idError="3";}
										resp = resptuConsultaLineaPosventa(idError, exito[1], tup, TUPrepago[2]+StringUtils.substringBetween(datosEquipo, "<respuesta>","</respuesta>"));
										
									}
							}		
						}
						}
					else {
						if(tipoConsulta=="Check" || "Check".equals(tipoConsulta)){
							log.debug("Abortamos la misión de validaciones para el caso Check, cuyo scope solo es la tabla TUP");
							datos = new TelcelUpPrepagoVO();
							TelcelUpClienteVO cliente= new TelcelUpClienteVO();
							TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
							TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
							datos.setCliente(cliente);
							datos.setSiniestro1(siniestro1);
			 	        	datos.setSiniestro2(siniestro2);
							datos.setActivo(6);
							resp = resptuConsultaLinea(exito[0], exito[1], datos);
							return resp;
						}

						//En este caso devolvemos set de datos: SIAP(linea) + SAP (IMEISIAP) + *VALIDACIONES*
						log.debug("No hay registros para la linea en BD TUP, los datos a compartir serán los de SIAP y SAP");
						//Debemos construir al cliente con los datos de SIAP
						log.debug("Consultamos datos del cliente en SIAP.");
						TelcelUpClienteVO cliente= new TelcelUpClienteVO();
						//############	 VALIDACIONES SIAP (SI EXISTEN)	###########//
						log.debug("Consultamos datos del equipo en SAP.");					
						SiapVO datosSiap=siap.consultaSIAP(linea, region);
						
						
						//AQUI DEBE IR LA CONSULTA A SIAP PARA DATOS DE CLIENTE
						log.debug("LINEA e IMEI:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: linea,datosSiap.getImei()]");
						//Debemos construir el equipo con datos de SAP
						 if(datosSiap.getImei()!=null){
							 String datosEquipo= tuConsultaEquipoSAP(datosSiap.getImei(), ip);
							 log.debug("Consulta SAP:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: datosEquipo]");
								if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("6")){
									TelcelUpPrepagoVO tup = new TelcelUpPrepagoVO();
									TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
									TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
									tup.setCliente(cliente);
									tup.setSiniestro1(siniestro1);
									tup.setSiniestro2(siniestro2);
									//Seteamos el Objeto TUP para iniciar las validaciones pertinentes
									tup.setEsnImei(StringUtils.substringBetween(datosEquipo, "<esnImei>","</esnImei>"));
									tup.setMarca(StringUtils.substringBetween(datosEquipo, "<marca>","</marca>"));
									tup.setModelo(StringUtils.substringBetween(datosEquipo, "<modelo>","</modelo>"));
									tup.setFechaFacturacionString(StringUtils.substringBetween(datosEquipo, "<fechaFacturacion>","</fechaFacturacion>"));
									tup.setFechaActivacionString(StringUtils.substringBetween(datosEquipo, "<fechaActivacionIMEI>","</fechaActivacionIMEI>"));
									tup.setMaterial7000(StringUtils.substringBetween(datosEquipo, "<mat7000>","</mat7000>"));
									tup.setCliente(cliente);
									tup.setLineaCliente(linea);
									tup.setIccid(datosSiap.getIccid());
									tup.setFechaActivacionString(datosSiap.getFechaActivacion());
									//Tenemos Datos IMEI y DATOS CLIENTE COMPLETOS. Comenzamos las validaciones pertinentes.
									//############	 VALIDACIONES SAP (Estatus del IMEI NUEVO)	###########//
											log.debug("CORRECTO: IMEI con estatus ACTIVOz.");
											//Logeo de fecha para correccion en los casos extemporaneos
											String original= tup.getFechaActivacionString();
											if(tipoConsulta=="Promo" || "Promo".equals(tipoConsulta)){
												log.debug("Promo, flujo VIP.");	
												//Sobreescribimos la fecha de activacion para que pase esa valdacion
												SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
										  		Calendar hoy = Calendar.getInstance();
										  		String ahora= sdf.format(hoy.getTime());
										  		
										  		log.debug("FECHA PLANCHADA: "+ahora);
										  		tup.setFechaActivacionString(ahora);
											}
											
											log.debug("VALIDANDO: Periodo de Vigencia.");
											//String expira= telcelUpPrepagoService.expiracionCandidatoTUP(tup.getFechaActivacionString());
											String expira= "EN TIEMPO";
											if(expira=="EN TIEMPO" || "EN TIEMPO".equals(expira)){
												//Regresamos la fecha para validar todo lo que falta												
												String validacion= telcelUpPrepagoService.validacionesTUP(tup);
												log.debug("VALIDACIÓN :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: validacion]");
										        if (validacion.startsWith("5")){
										   		//5 " MensajeService: El equipo ya recibió Servicio Técnico en el último mes"-->Testcase 5
												resp = resptuConsultaLineaPosventa("5", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
											}
										   else if (validacion.startsWith("6")){
											   		log.debug("Caso 6 we: "+TUPrepago[Character.getNumericValue(validacion.charAt(0))]);
										   		//6 " MensajeService: El equipo necesita un folio SERTEC del día de hoy"-->Testcase 6
												resp = resptuConsultaLineaPosventa("6", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]);
											}
										   else if (validacion.startsWith("7")){
										   		//7 " MensajeService: El folio aún no ha recibido seguimiento TelcelUp Prepago"};-->Testcase 7
											   log.debug("Caso 7 we: "+TUPrepago[Character.getNumericValue(validacion.charAt(0))]);
												resp = resptuConsultaLineaPosventa("7", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
											}
										   else if (validacion.startsWith("8")){
										   		//6 " MensajeService: SERTEC no aprobó TelcelUP para el equipo"-->Testcase 8
											   log.debug("Caso 8 we: "+TUPrepago[Character.getNumericValue(validacion.charAt(0))]);
												resp = resptuConsultaLineaPosventa("8", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
											}
										   else if (validacion.startsWith("9")){
											   log.debug("Caso 9 y 13 we: "+TUPrepago[Character.getNumericValue(validacion.charAt(0))]);
												//8 " MensajeService: Equipo aprobado para TelcelUp Prepago"};-->Testcase 9
												if(tipoConsulta=="Promo" || "Promo".equals(tipoConsulta)){
													log.debug("Verificación de extemporaneo");
													//Regresamos a su fecha original
													tup.setFechaActivacionString(original);
													//Verificamos el tipo de operación
													//String diferenciador= telcelUpPrepagoService.expiracionCandidatoTUP(tup.getFechaActivacionString());
													String diferenciador= "EN TIEMPO";
													if(diferenciador=="EN TIEMPO" || "EN TIEMPO".equals(diferenciador)){
														//Operación normal, ejecutada por privilegios en F1
														resp = resptuConsultaLineaPosventa("9", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
													}
													else{
														//Operación extemporanea, ejecutada por privilegios en F1
														resp = resptuConsultaLineaPosventa("13", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))+1]+validacion.substring(1));
													}
				
												}
												else{
													resp = resptuConsultaLineaPosventa("9", exito[1], tup, TUPrepago[Character.getNumericValue(validacion.charAt(0))]+validacion.substring(1));
												}
											}
										        return resp;
											}
											else{
												//Expiró
												resp = resptuConsultaLineaPosventa("4", exito[1], tup, TUPrepago[3]+expira);
												return resp;
											}
											
								}
								else{
									//No pasó validación POSVENTA de IMEI ACTIVO.
									TelcelUpPrepagoVO tup = new TelcelUpPrepagoVO();
									TelcelUpSiniestrosVO siniestro1 = new TelcelUpSiniestrosVO();
									TelcelUpSiniestrosVO siniestro2 = new TelcelUpSiniestrosVO();
									tup.setCliente(cliente);
									tup.setSiniestro1(siniestro1);
									tup.setSiniestro2(siniestro2);
									//Seteamos el Objeto TUP
									tup.setEsnImei(StringUtils.substringBetween(datosEquipo, "<esnImei>","</esnImei>"));
									tup.setMarca(StringUtils.substringBetween(datosEquipo, "<marca>","</marca>"));
									tup.setModelo(StringUtils.substringBetween(datosEquipo, "<modelo>","</modelo>"));
									tup.setFechaFacturacionString(StringUtils.substringBetween(datosEquipo, "<fechaFacturacion>","</fechaFacturacion>"));
									tup.setFechaActivacionString(StringUtils.substringBetween(datosEquipo, "<fechaActivacionIMEI>","</fechaActivacionIMEI>"));
									tup.setMaterial7000(StringUtils.substringBetween(datosEquipo, "<mat7000>","</mat7000>"));
									tup.setCliente(cliente);
									tup.setLineaCliente(linea);
									tup.setIccid(datosSiap.getIccid());
									tup.setFechaActivacionString(datosSiap.getFechaActivacion());
									String idError="";
									
									if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("2")){idError="0";}
									   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("3")){idError="1";}
									   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("4")){idError="2";}
									   else if (StringUtils.substringBetween(datosEquipo, "<idResp>","</idResp>").equals("5")){idError="3";}
									resp = resptuConsultaLineaPosventa(idError, exito[1], tup, TUPrepago[2]+StringUtils.substringBetween(datosEquipo, "<respuesta>","</respuesta>"));
								}
						
							
							}else{
								resp = respuestaCatalogoMarcaModelo("0","La linea no tiene información",linea);
							}
						 }						
				}	
				else {
						resp = respuestaCatalogoMarcaModelo(errorIP[0],errorIP[1],ip);
					}
			}

			log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
			reqResSertecWSVO.setResponse(resp);
			reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
			log.debug("Sale del metodo tuConsultaLinea()");	
			return resp;	
		}
		
	//Este método inserta los datos correspondientes al registro de una linea TU Prepago
			// F (
			//  Equipo [IMEI, ICCD, Marca, Modelo, Color, Fecha, Concepto, Prima, CAC, Región, Asesor]
			//  Usuario [RFC, Nombre, Domicilio, Correo]
			//	)==>  REGISTRO EXITOSO (Mensaje POSITIVO) o REGISTRO FALLIDO (Mensaje de ERROR)	
	public String tuInsertaLinea(
			String identificador,
			String linea,
			String imei,
			String mat7000,
			String iccd,
			String marca,
			String modelo,
			String color,
			String fechaAct,
			String concepto, //Se usará para indicar el tipo de Producto (segón la prima)
			String prima,
			String precio,
			String tipoOp,
			String cac,
			String region,
			String asesor,
			String rfc,
			String email,
			String nombre,
			String apat,
			String amat,
			String calle,
			String numExt,
			String numInt,	//puede ser nulo
			String cp,
			String colonia,
			String ciudad,
			String estado,
			String contacto1,
			String contacto2,   //puede ser nulo
			String folioSertec, //puede ser nulo solo para el caso de Activacion
			String ip)throws SQLException, ECACException{
		
		log.debug("Entra a metodo tuInsertaLinea()");
		request = (String.format( "Request tuInsertaLinea => {identificador:%s, linea:'%s', mat7000:'%s', iccd:'%s', marca:'%s', modelo:'%s', color:'%s', fechaAct:'%s', concepto:'%s', "
				+ "prima:'%s', precio:'%s', tipoOp:'%s', cac:'%s', region:'%s', asesor:'%s', rfc:'%s', email:'%s', nombre:'%s', apat:'%s', amat:'%s', calle:'%s', numExt:'%s', numInt:'%s',"
				+ " cp:'%s', colonia:'%s', ciudad:'%s', estado:'%s', contacto1:'%s', contacto2:'%s', folioSertec:'%s', ip:'%s'}",
				identificador, linea, mat7000,  iccd, marca, modelo, color, fechaAct, concepto, prima, precio, tipoOp, cac, region, asesor, rfc, email, nombre, apat, amat, calle, numExt, 
				numInt, cp, colonia, ciudad, estado, contacto1, contacto2, folioSertec, ip
								));
						
						reqResSertecWSVO.setTipoFolioSertec(0);
						reqResSertecWSVO.setIpServer("NA");
						reqResSertecWSVO.setMetodo("tuInsertaLinea");
						reqResSertecWSVO.setRequest(request);
		
		String resp=null;
		int id=0;
		
		if (("".equals(identificador) || identificador == null) || 
			//("".equals(linea) || linea == null) || "?".equals(linea) || 
			("".equals(linea) || linea == null) || 
			("".equals(imei) || imei == null) || 
			("".equals(mat7000) || mat7000 == null) || 
			("".equals(iccd)|| iccd == null) ||
			("".equals(marca) || marca == null) || 
			("".equals(modelo)|| modelo == null) || 
			("".equals(color)|| color == null) ||
			("".equals(fechaAct) || fechaAct == null) || 
			("".equals(concepto) || concepto == null) || 
			("".equals(prima)|| prima == null) || 
			("".equals(precio)|| precio == null) ||
			("".equals(tipoOp)|| tipoOp == null) || 
			("".equals(cac) || cac == null) || 
			("".equals(region)|| region == null) ||
			("".equals(asesor) || asesor == null) || 
			("".equals(rfc)|| rfc == null) ||
			("".equals(email) || email == null) || 
			("".equals(nombre) || nombre == null) || 
			("".equals(apat)|| apat == null) ||
			("".equals(amat) || amat == null) || 
			("".equals(calle)|| calle == null) ||
			("".equals(numExt) || numExt == null) || 
			("".equals(cp) || cp == null) || 
			("".equals(colonia)|| colonia == null) ||
			("".equals(ciudad)|| ciudad == null)|| 
			("".equals(estado) || estado == null || 
			("".equals(contacto1)|| contacto1 == null) ||
			("".equals(ip)|| ip == null))) {
			resp = "No puede haber campos vacios excepto numInt y contacto2."; id=0;
		}
		else{
			//Ningun campo obligatorio es nulo, los validamos
			Boolean ipCorrecta = false;
			String registrar = null;
			log.debug("Entrando a tuInsertaLinea con campos completos");
			
			//Validación ip
			if (Util.isValidIp(ip)) {
	   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
	   			for (int i=0; i<ipsValidas.length; i++) {
	   				if (ip.equals(ipsValidas[i].toString())) {
	   					ipCorrecta = true;
	   					break;
	   				} 
	   			}
			}

			if(ipCorrecta == true){
				try {	
					//Instanciamos los objetos a insertar.
					 TelcelUpPrepagoVO equipo = new TelcelUpPrepagoVO();  
				     TelcelUpClienteVO cliente = new TelcelUpClienteVO();
				     //Validacion de Folio SERTEC necesaria para POSVENTA, difer=="A"
		        	//Datos Cliente
	 	        	cliente.setNombre(nombre.toUpperCase());
	 	        	cliente.setApat(apat.toUpperCase());
	 	        	cliente.setAmat(amat.toUpperCase());
	 	        	cliente.setCalle(calle.toUpperCase());
	 	        	cliente.setNumExt(numExt.toUpperCase());
	 	        	cliente.setNumInt(numInt.toUpperCase());
	 	        	cliente.setCp(cp.toUpperCase());
	 	        	cliente.setColonia(colonia.toUpperCase());
	 	        	cliente.setCiudad(ciudad.toUpperCase());
	 	        	cliente.setEdo(estado.toUpperCase());
	 	        	cliente.setEmail(email);
	 	        	cliente.setRFC(rfc.toUpperCase());
		 	        	//F1
		 	        	cliente.setTelcon1(contacto1);
		 	        	cliente.setTelcon2(contacto2);
	 	        	//Datos Equipo TUPrepago
	 	        	equipo.setLineaCliente(linea.toUpperCase());
	 	        	equipo.setEsnImei(imei);
	 	        	equipo.setMarca(marca.toUpperCase());
	 	        	equipo.setModelo(modelo.toUpperCase());
	 	        	equipo.setColor(color.toUpperCase());
	 	        	equipo.setFechaActivacionString(fechaAct);
	 	        	equipo.setFolioSertec(folioSertec);
	 	        	equipo.setMaterial7000(mat7000);
		 	        	//F1
		 	        	equipo.setIccid(iccd);
		 	        	equipo.setTipoOperacion(tipoOp.toUpperCase());
		 	        	equipo.setConceptoPago(concepto.toUpperCase());
		 	        	equipo.setImportePrima(prima);
		 	        	equipo.setPrecioEquipo(precio);
		 	        	equipo.setUsuarioAlta(asesor.toUpperCase());
		 	        	equipo.setCac(cac);
		 	        	equipo.setRegion(region);
		 	        	equipo.setCliente(cliente);
	 	        	
	 	        	if ((identificador=="P" || "P".equals(identificador))){
	 	        		//Se identifica operación POSVENTA
	 	        		//Forzoso el folio SERTEC
	 	        		log.debug("ALTA POSVENTA de TELCEL UP");
	 	        		if (!"".equals(equipo.getFolioSertec()) && equipo.getFolioSertec() != null){
	 	        			registrar = telcelUpPrepagoService.tuInsertaLinea(equipo);
	 	       				if (!"".equals(registrar) && registrar != null) {
	 	       					siapService.productoTUP(region, "Alta", equipo.getLineaCliente());
	 	       					resp = "OPERACION EXITOSA: El usuario se registró en Base de Datos TELCELUP Prepago en POSVENTA"; id=3;}
	 	       				else {resp="OPERACION FALLIDA: Error con Base de Datos TELCELUPPrepago"; id=4;}		
	 	        		}
	 	        		else{resp="OPERACION FALLIDA: La operación en POSVENTA necesita un FolioSertec"; id=5;}
	 	       			}
	 	        	else if ((identificador=="A" || "A".equals(identificador))) {
	 	        		log.debug("ALTA TELCEL UP desde ACTIVACION INCIAL");
	 	        			equipo.setFolioSertec("TUP LINEA NUEVA");
	 	        			registrar = telcelUpPrepagoService.tuInsertaLinea(equipo);
		 	        		if (!"".equals(registrar) && registrar != null) {
		 	        			siapService.productoTUP(region, "Alta", equipo.getLineaCliente());
		 	        			resp = "OPERACION EXITOSA: El usuario se registró en Base de Datos TELCELUP Prepago en ACTIVACION"; id=6;}
		 					else {resp="OPERACION FALLIDA: Error con Base de Datos TELCELUP Prepago"; id=7;}	
	 	        	}
	 	        	else if ((identificador=="V" || "V".equals(identificador))){
	 	        		//Se identifica operación POSVENTA por promoción
	 	        		//Forzoso el folio SERTEC y le pegamos indicado de promo
	 	        		log.debug("ALTA POSVENTA de TELCEL UP FORZADA");
	 	        		if (!"".equals(equipo.getFolioSertec()) && equipo.getFolioSertec() != null){
	 	        			registrar = telcelUpPrepagoService.tuInsertaLinea(equipo);
	 	       				if (!"".equals(registrar) && registrar != null) {
	 	       					siapService.productoTUP(region, "Alta", equipo.getLineaCliente());
	 	       					resp = "OPERACION EXITOSA: El usuario se registró en Base de Datos TELCELUP Prepago en POSVENTA"; id=3;}
	 	       				else {resp="OPERACION FALLIDA: Error con Base de Datos TELCELUPPrepago"; id=4;}		
	 	        		}
	 	        		else{resp="OPERACION FALLIDA: La operación en POSVENTA necesita un FolioSertec"; id=5;}
	 	        	}else if ((identificador=="T" || "T".equals(identificador))){
	 	        		//Se identifica operación POSVENTA sin Folio Sertec caso 13 de Respuesta WS
	 	        		log.debug("ALTA POSVENTA de TELCEL UP Con Vobo Supervisor");	 	        		
	 	        		registrar = telcelUpPrepagoService.tuInsertaLinea(equipo);
	 	       			if (!"".equals(registrar) && registrar != null) {
	 	       				siapService.productoTUP(region, "Alta", equipo.getLineaCliente());
	 	       				resp = "OPERACION EXITOSA: El usuario se registró en Base de Datos TELCELUP Prepago en POSVENTA"; id=3;
	 	       			}else {
	 	       				resp="OPERACION FALLIDA: Error con Base de Datos TELCELUPPrepago"; id=4;
	 	       			}			 	        			
	 	       		}
	 	        	else{resp="OPERACION NO DEFINIDA"; id=2;}
	 	        			
				} catch (Exception e) {
					// TODO: handle exception
				}
				
			}	
			else {
					resp = "IP no autorizada"; id=1;
				}
		}
		
		log.debug("resp: " + resp);
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo tuInsertaLinea()");	
		
		return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";	
	}

	//Este método registra la baja de una linea TU Prepago
	// F (idcliente, motivo de baja, prima devuelta, ip]
	// ==>  REGISTRO EXITOSO (Mensaje POSITIVO) o REGISTRO FALLIDO (Mensaje de ERROR)
	public String tuBajaLinea(
			String idcliente,
			String motivoBaja,
			String primaDevuelta,
			String ip
			
			)throws SQLException, ECACException{
		
		log.debug("Entra a metodo tuBajaLinea()");
		request = (String.format( "Request tuBajaLinea => {idcliente:%s, motivoBaja:'%s', primaDevuelta:'%s', ip:'%s'}",
				idcliente, motivoBaja, primaDevuelta,  ip
								));
						
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("tuBajaLinea");
		reqResSertecWSVO.setRequest(request);
		
		String resp=null;
		int id=0;
		if (
			("".equals(idcliente) || idcliente == null) || 	
			("".equals(ip)|| ip == null) || 
			("".equals(motivoBaja)|| motivoBaja == null) ||
			("".equals(primaDevuelta)|| primaDevuelta == null)
			) {
			resp = "No puede haber campos vacios."; id=0;
		}
		else{
			//Ningun campo obligatorio es nulo, los validamos
			Boolean ipCorrecta = false;
			log.debug("Entrando a tuBajaLinea con campos completos");
			log.debug("Cliente: {}, Motivo Baja: {}, Prima Devuelta: {}",
					LogUtils.sanitize(idcliente),
					LogUtils.sanitize(motivoBaja),
					LogUtils.sanitize(primaDevuelta));
			//Validación ip
			if (Util.isValidIp(ip)) {
	   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
	   			for (int i=0; i<ipsValidas.length; i++) {
	   				if (ip.equals(ipsValidas[i].toString())) {
	   					ipCorrecta = true;
	   					break;
	   				} 
	   			}
			}

			if(ipCorrecta == true){
				try {	
					//Instanciamos los objetos a insertar.
					 TelcelUpPrepagoVO equipo = new TelcelUpPrepagoVO();  
		        	//Datos Cliente
	 	        	equipo.setIdCliente(Integer.valueOf(idcliente));
	 	        	equipo.setMotivoBaja(motivoBaja.toUpperCase());
	 	        	equipo.setPrimaDevuelta(primaDevuelta);
	 	        	resp = telcelUpPrepagoService.tuBajaLinea(equipo);
	 	        	if(resp.contains("FALLIDA")){
	 	        		id=2;
	 	        	}else{
	 	        		id=3;
	 	        		TelcelUpPrepagoVO equipoBusqueda = new TelcelUpPrepagoVO();  
	 	        		equipoBusqueda = telcelUpPrepagoService.tuConsultaIdCliente(idcliente);
	 	        		siapService.productoTUP(equipoBusqueda.getRegion(), "BAJA", equipoBusqueda.getLineaCliente());
	 	        	}
				} catch (Exception e) {
					// TODO: handle exception
				}
				
			}	
			else {
				resp = "IP no autorizada"; id=1;
				}
		}
		
		log.debug("resp: " + resp);
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo tuBajaLinea()");	
		
		return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";	
	}
	
	//Este método registra cambios de IMEI de un cliente TUP
	// F (idcliente, telefono, 
	//imeiAnt, marcaAnt, modeloAnt, imeiNuevo, marcaNuevo, modeloNuevo, fechaAct, mat7000, 
	//folio, fechaIngreso, fechaSalida, tipo, motivo, ip]
	// ==>  REGISTRO EXITOSO (Mensaje POSITIVO) o REGISTRO FALLIDO (Mensaje de ERROR)
	public String tuCambioEquipo(
			String idcliente,
			String telefono,
			String imeiAnt,
			String marcaAnt,
			String modeloAnt,
			String imeiNuevo,
			String marcaNuevo,
			String modeloNuevo,
			String colorNuevo,
			String fechaAct,
			String mat7000,
			String folio,
			String fechaIngreso,
			String fechaSalida,
			String tipo,		//Garantia o Satisfaccion
			String motivo,
			String ip
			
			)throws SQLException, ECACException{
		log.debug("Entra a metodo tuCambioEquipo()");
		request = (String.format( "Request cambioIMEI => {idcliente:%s, telefono:'%s', imeiAnt:'%s', marcaAnt:'%s', modeloAnt:'%s', imeiNuevo:'%s', marcaNuevo:'%s', modeloNuevo:'%s', "
				+ "colorNuevo:'%s', fechaAct:'%s', mat7000:'%s', folio:'%s', fechaIngreso:'%s', fechaSalida:'%s', tipo:'%s', motivo:'%s', ip:'%s'}",
				idcliente, telefono, imeiAnt,  marcaAnt, modeloAnt, imeiNuevo, marcaNuevo, modeloNuevo, colorNuevo, fechaAct, mat7000, folio, fechaIngreso, fechaSalida, tipo, motivo, ip
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("tuCambioEquipo");
		reqResSertecWSVO.setRequest(request);
		
		String resp="INVOCACION FALLIDA ";
		int id=0;
		Boolean camposVacios = false; 
		SiapVO aptoSIAP = new SiapVO();
		if  (
			("".equals(idcliente) || idcliente == null) || 
			("".equals(telefono)|| telefono == null) || 
			("".equals(imeiAnt)|| imeiAnt == null) ||
			("".equals(marcaAnt)|| marcaAnt == null) ||
			("".equals(modeloAnt) || modeloAnt == null) || 
		    ("".equals(imeiNuevo)|| imeiNuevo == null) || 
			("".equals(marcaNuevo)|| marcaNuevo == null) ||
			("".equals(modeloNuevo)|| modeloNuevo == null) ||
			("".equals(colorNuevo)|| colorNuevo == null) ||
			("".equals(fechaAct) || fechaAct == null) || 
			("".equals(mat7000)|| mat7000 == null) || 
			("".equals(folio)|| folio == null) ||			
			("".equals(tipo)|| tipo == null) ||
			("".equals(motivo)|| motivo == null) ||
			("".equals(ip)|| ip == null)
				) {
			resp = "No puede haber campos vacios."; id=0;
			camposVacios = true;
			
			log.debug("return: " + resp);
			reqResSertecWSVO.setResponse(resp);
			reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
			log.debug("Sale del metodo tuCambioEquipo()");
			
		}
		if(!camposVacios){
				if(motivo.equals("GARANTIA")){
					if(("".equals(fechaIngreso)|| fechaIngreso == null) || //Satisfacción no pedir
							("".equals(fechaSalida)|| fechaSalida == null) ){ //Satisfacción no pedir ){
						resp = "No puede haber campos vacios."; id=0;
						camposVacios = true; 
						log.debug("return: " + resp);
						reqResSertecWSVO.setResponse(resp);
						reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
						log.debug("Sale del metodo tuCambioEquipo()");
					}
				}			
		}

			//Ningun campo obligatorio es nulo, los validamos
			Boolean ipCorrecta = false;
			log.debug("Entrando a tuCambioEquipo con campos completos");
		log.debug("Cliente: {}, Cambia de IMEI: {} al IMEI {}",
				LogUtils.sanitize(idcliente),
				LogUtils.sanitize(imeiAnt),
				LogUtils.sanitize(imeiNuevo));
		//Validación ip
			if (Util.isValidIp(ip)) {
	   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
	   			for (int i=0; i<ipsValidas.length; i++) {
	   				if (ip.equals(ipsValidas[i].toString())) {
	   					ipCorrecta = true;	   					
	   					break;
	   				} 
	   			}
			}
			TelcelUpPrepagoVO cliente = new TelcelUpPrepagoVO();  
			cliente = telcelUpPrepagoService.tuConsultaIdCliente(idcliente);
			 aptoSIAP = siapService.cambioImei(cliente.getRegion(),imeiNuevo,telefono);
			if(ipCorrecta && !camposVacios && aptoSIAP.isAptoSiap()){
				try {	
					//Instanciamos los objetos a insertar/update.
					 TelcelUpPrepagoVO equipoOld = new TelcelUpPrepagoVO();  
					 TelcelUpPrepagoVO equipoNew = new TelcelUpPrepagoVO();  
					 
		        	//Datos Cliente
	 	        	equipoOld.setIdCliente(Integer.valueOf(idcliente));
	 	        	equipoNew.setIdCliente(Integer.valueOf(idcliente));
	 	        	equipoOld.setLineaCliente(telefono);
	 	        	equipoNew.setLineaCliente(telefono);
	 	        	
	 	        	equipoOld.setEsnImei(imeiAnt);
	 	        	equipoOld.setMarca(marcaAnt);
	 	        	equipoOld.setModelo(modeloAnt);
	 	        	equipoNew.setEsnImei(imeiNuevo);
	 	        	equipoNew.setMarca(marcaNuevo);
	 	        	equipoNew.setModelo(modeloNuevo);
	 	        	equipoNew.setColor(colorNuevo.toUpperCase());
	 	        	equipoNew.setFechaActivacionString(fechaAct);
	 	        	equipoNew.setMaterial7000(mat7000);
	 	        	equipoNew.setFolioSertec(folio);	//Folio del cambio
	 	        	equipoNew.setTipoOperacion(tipo.toUpperCase());
	 	        	equipoNew.setMotivoBaja(motivo.toUpperCase());
	 	        	equipoOld.setFechaActivacionString(fechaIngreso);	//Uso el campo por atomicidad
	 	        	//fechaSalida supustamente es un sysdate
	 	        	
	 	        	resp = telcelUpPrepagoService.tuCambioImei(equipoOld, imeiNuevo, equipoNew);	
	 	        	id=3;
	 	        	
	 	        	log.debug("return: " + resp);
	 				reqResSertecWSVO.setResponse(resp);
	 				reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
	 				log.debug("Sale del metodo tuCambioEquipo()");
	 	        	
				} catch (Exception e) {
					resp = resp + e.getMessage();
				}
				return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";
			}	
			else {
				if(camposVacios){
					return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";
				}else{
					if(!aptoSIAP.isAptoSiap()){
						resp = aptoSIAP.getMensajeError(); 
						id=1;
						log.debug("return :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
						reqResSertecWSVO.setResponse(resp);
						reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
						log.debug("Sale del metodo tuCambioEquipo()");
						return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";
						
					}else{
						resp = "IP no autorizada"; 
						id=1;
						log.debug("return :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
						reqResSertecWSVO.setResponse(resp);
						reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
						log.debug("Sale del metodo tuCambioEquipo()");
						return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";
					}
					
				}
				
			}
			
	}
	
	public TelcelUpPrepagoVO marcaModeloSAP(				
			String originalAssetIMEI,
			String store) throws ECACException {
		
		log.debug("Entra a metodo marcaModeloSAP()");
		request = (String.format( "Request marcaModeloSAP => {originalAssetIMEI:%s, store:'%s'}",
				originalAssetIMEI, store 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("marcaModeloSAP");
		reqResSertecWSVO.setRequest(request);
		
		TelcelUpPrepagoVO telcelUpPre = new TelcelUpPrepagoVO();
		String resp = "";

			if (!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.NEW_CONTINGENCIA_SAP) && 
					!Settings.CONTINGENCIA_SAP_ACTIVA.equals(Settings.CONTINGENCIA_SAP)) {
				OficinaDeVenta ofna = new OficinaDeVenta();
				ofna.setClave(store);
				ofna.setRegion("0"+store.substring(1,2));
				Usuario usuario = new Usuario();
				usuario.setCveUsuario("VIBSTAD");					
				
						DatosSapVO datosSap = null;
						try {
							datosSap = (DatosSapVO) datosSapService.consultarSapEcac(originalAssetIMEI, ofna).get(0);
						} catch (ECACException e) {
							// TODO Bloque catch generado automáticamente
							e.printStackTrace();
						} catch (Exception e) {
							// TODO Bloque catch generado automáticamente
							e.printStackTrace();
						}				
						if (datosSap != null){
							telcelUpPre = new TelcelUpPrepagoVO();
							telcelUpPre.setMarca(datosSap.getCveMarca());
							telcelUpPre.setModelo(datosSap.getDescModelo());								
						}else
							resp = respuesta(errorNoF[0],errorNoF[1],originalAssetIMEI,null);					
			} else {
				resp = respuesta(errorSAP[0],errorSAP[1],originalAssetIMEI,null);
			}
			log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
			log.debug("telcelUpPre :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: telcelUpPre]");
			reqResSertecWSVO.setResponse(telcelUpPre.toString());
			reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
			log.debug("Sale del metodo marcaModeloSAP()");
		
		return telcelUpPre;
	}
	public String tuCambioLinea(
			String idcliente,
			String telefonoNuevo,			
			String ip
			
			)throws SQLException, ECACException{
		
		log.debug("Entra a metodo tuCambioLinea()");
		request = (String.format( "Request tuCambioLinea => {idcliente:%s, telefonoNuevo:'%s', ip:'%s'}",
				idcliente, telefonoNuevo, ip 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("tuCambioLinea");
		reqResSertecWSVO.setRequest(request);
		
		String resp="INVOCACION FALLIDA ";
		int id=0;
		if  (
			("".equals(idcliente) || idcliente == null) || 			
			("".equals(ip)|| ip == null)
				) {
			resp = "No puede haber campos vacios."; id=0;
		}
		else{
			//Ningun campo obligatorio es nulo, los validamos
			Boolean ipCorrecta = false;
			log.debug("Entrando a tuCambioEquipo con campos completos");
			log.debug("Cliente: {}, Cambia de telefono: {}",
					LogUtils.sanitize(idcliente),
					LogUtils.sanitize(telefonoNuevo));
			//Validación ip
			if (Util.isValidIp(ip)) {
	   			String[] ipsValidas = Settings.IPVALIDAS_SERTECWS.split(";");
	   			for (int i=0; i<ipsValidas.length; i++) {
	   				if (ip.equals(ipsValidas[i].toString())) {
	   					ipCorrecta = true;
	   					break;
	   				} 
	   			}
			}

			if(ipCorrecta == true){
				try {	
					//Operacion Cambio de Numero
					resp = telcelUpPrepagoService.tuCambioLinea(Integer.valueOf(idcliente), telefonoNuevo);
					id=3;					
				} catch (Exception e) {						
					resp = resp + e.getMessage();
				}
				
			}	
			else {
				resp = "IP no autorizada"; id=1;
				}
		}
		log.debug("resp: " + resp);
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo tuCambioLinea()");
		return "<SertecWS>\n<id>"+id+"</id>\n<descripcion>"+resp+"</descripcion>\n<SertecWS>";	
	}
	
	
	private String respuestaConsultaSmartByImei(List foliosSmart, String comentario){
		String consultaFolioSmart = "";
		for (int i=0; i<foliosSmart.size();i++) { 
			consultaFolioSmart += 
					"<consultaFolioSmart>" +							
							"<folioSertec>"+((FolioSmart)foliosSmart.get(i)).getFolioSertec()+"</folioSertec>"+
							"<idEstatus>"+((FolioSmart)foliosSmart.get(i)).getIdEstatus()+"</idEstatus>"+
							"<estatus>"+((FolioSmart)foliosSmart.get(i)).getEstatus()+"</estatus>"+
							"<cveMarca>"+((FolioSmart)foliosSmart.get(i)).getCveMarca()+"</cveMarca>"+							
							"<marca>"+((FolioSmart)foliosSmart.get(i)).getMarca()+"</marca>"+
							"<modelo>"+((FolioSmart)foliosSmart.get(i)).getModelo()+"</modelo>"+
							"<comentario>"+comentario+"</comentario>"+
							"</consultaFolioSmart>";
		}		
		return "<SertecWS>"+consultaFolioSmart+"</SertecWS>";
	}
	
	
	
	public String tuConsultaPaperless(String telephone, String userKey, String folio)throws ECACException, Exception{
		
		log.debug("Entra a metodo tuConsultaPaperless()");
		request = (String.format( "Request tuConsultaPaperless => {telephone:%s, userKey:'%s', folio:'%s'}",
				telephone, userKey, folio 
				));
		
		reqResSertecWSVO.setTipoFolioSertec(0);
		reqResSertecWSVO.setIpServer("NA");
		reqResSertecWSVO.setMetodo("tuConsultaPaperless");
		reqResSertecWSVO.setRequest(request);
		
		String resp = "";
		FolioVO folioP = new FolioVO();
		boolean datos = false;
		
		if(!userKey.equals("p0rt4lw3b")){
			resp = respuesta(usuarioInvoca[0],usuarioInvoca[1],"",null);
		}else{
			if(telephone!=null && !telephone.equals("")){
				folioP.setTelefono(telephone);
				datos = true;
			}			
			if(folio!=null && !folio.equals("")){
				folioP.setFolio(folio);
				datos = true;
			}	
			if(datos){
				folioP = consultaFolioService.consultarPaperless(folioP);
				if(folioP.getFolioFilenet()!=null || folioP.getRfc()!=null){
					resp = respuestaPaperles(folioP);
				}else{
					resp = respuesta(errorXMLdatos[0],errorXMLdatos[1],"",null);
				}
			}else{
				resp = respuesta(errorDat[0],errorDat[1],"",null);
			}
			
		}
		log.debug("resp :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: resp]");
		reqResSertecWSVO.setResponse(resp);
		reqResSertecWSService.insertarRequestResponse(reqResSertecWSVO);
		log.debug("Sale del metodo tuConsultaPaperless()");	
		
		return resp;
	}
	
	private String respuestaPaperles(FolioVO folioP){
		String consultaPaperless = "";
		consultaPaperless += 
					"<consultaPaperless>" +							
							"<RFC>"+folioP.getRfc()+"</RFC>"+
							"<folioFilenet>"+folioP.getFolioFilenet()+"</folioFilenet>"+							
							"<telefono>"+folioP.getTelefono()+"</telefono>" +
							"<folioSertec>"+ folioP.getFolio() + "</folioSertec>";		
		if(folioP.getFolio()!=null){
			consultaPaperless += "<rfcDiagnostico>"+folioP.getRfcDiagnostico()+"</rfcDiagnostico>"+
					"<folioFilenetdiagnostico>"+folioP.getFolioFilnetDiagnostico()+"</folioFilenetdiagnostico>"+							
					"";	
		}
		return "</consultaPaperless><SertecWS>"+consultaPaperless+"</SertecWS>";
	}
	
	private boolean isValidEmail(String email) {
		
		// Patrón: "nombreDeUsuario@dominio.TLD"
		String emailRegex = "^([a-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$";
		
		Pattern pattern = Pattern.compile(emailRegex); 
		
		return pattern.matcher(email).matches();
	}
	
	public DatVO creaObjDat(String estatus, String fuerzaVentas, String imeiAnterior, String folioSISACT,
			String marcaAnt, String modeloAnt, String nombreDAT, String imeiNuevo, String marca, String modelo,
			String cliente, String telefono, String pagoADMVO, String folioAsurion, String costoUnificadoImeiAnterior,
			String costoUnificadoImeiNuevo, String numeroOrden, String numerodeCuentaCliente) {
		DatVO objDat = new DatVO();
		objDat.setEstatus(estatus);
		objDat.setFuerzaVentas(fuerzaVentas);
		objDat.setImeiAnterior(imeiAnterior);
		objDat.setFolioSISACT(folioSISACT);
		objDat.setMarcaAnt(marcaAnt);
		objDat.setModeloAnt(modeloAnt);
		objDat.setNombreDAT(nombreDAT);
		objDat.setImeiNuevo(imeiNuevo);
		objDat.setMarca(marca);
		objDat.setModelo(modelo);
		objDat.setCliente(cliente);
		objDat.setTelefono(telefono);
		objDat.setPagoADMVO(pagoADMVO);
		objDat.setFolioAsurion(folioAsurion);
		objDat.setCostoUnificadoImeiAnterior(costoUnificadoImeiAnterior);
		objDat.setCostoUnificadoImeiNuevo(costoUnificadoImeiNuevo);
		objDat.setNumeroOrden(numeroOrden);
		objDat.setNumerodeCuentaCliente(numerodeCuentaCliente);
		return objDat;
	}
	
}
