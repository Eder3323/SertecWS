/*
 * Creado el 27/10/2004
 *
 * 
 */
package com.telcel.gscrm.dicrm.sertec.util;
 
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

//import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.db.Conexion;

/**
 * Configuraci&oacute;n est�tica de la aplicaci�n, como 
 * puede ser el IVA, configuraci&oacute;n por default para el acceso a 
 * SAP, etc. Los valores de esta clase se cargan solamente la primera vez que 
 * se hace referencia a la misma, para que cualquier cambio en la base de datos
 * se refleje en los valores de la misma, es necesario realizar una recarga.
 * @version 2.0 Se agrega la propiedad <code>parametrosSAP</code> para utilizar 
 * un objeto <code>SAPLogonProperties</code>
 */
@SuppressWarnings("unused")
public class Settings {
	/**
	 * Prefijo para los esquemas existentes dentro de la base de datos 
	 */
	public static final String PREFIJO_ESQUEMA_BASE_DATOS = "ECAC";

	public static final String PREFIJO_ESQUEMA_BD = "ECAC";
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico de la ANTENA = "ANTENA"
	 */
	public static final String ANTENA = "ANTENA";
	
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico de la CARCAZA = "CARCAZA"
	 */
	public static final String CARCAZA = "CARCAZA";
	
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico del DISPLAY = "DISPLAY"
	 */
	public static final String DISPLAY = "DISPLAY";
	
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico del TECLADO = "TECLADO"
	 */
	public static final String TECLADO = "TECLADO";
	
	/**
	* Discriminador del catalogo LISTAVALORES para el estado f�sico de la CAMARA = "CAMARA"
	 */
	public static final String CAMARA = "CAMARA";
	
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico de la BOTONES = "BOTONES"
	 */
	public static final String BOTONES = "BOTONES";
	
	/**
	 * Discriminador del catalogo LISTAVALORES para el estado f�sico de la SENSOR = "SENSOR"
	 */
	public static final String SENSOR = "SENSOR";
	
	/**
	 * Nombre del usuario en sesi�n, USUARIO = "user"
	 */
	public static final String USUARIO = "user";
	
	/**
	 * Nombre del usuario en sesi�n, USER = "oficinaDeVenta"
	 */
	public static final String OFICINA_DE_VENTA = "oficinaDeVenta";
    	
	/**
	 * Bandera que indica si hay Contingencia SAP
	 *  0 - Sin Contingencia (SAP Disponible)
	 *  1 - Contingencia Activa (SAP no esta Disponible)
	 */
	public static String CONTINGENCIA_SAP = "0";
	
	/**
	 * Bandera que indica si hay Contingencia M2K
	 *  0 - Sin Contingencia (M2K Disponible)
	 *  1 - Contingencia Activa (M2K no esta Disponible)
	 */
	public static String CONTINGENCIA_M2K = "0";
	
	/**
	 * Bandera que indica si hay Contingencia Circulo Azul
	 *  0 - Sin Contingencia (Circulo Azul Disponible)
	 *  1 - Contingencia Activa (Circulo Azul Disponible)
	 */
	public static String CONTINGENCIA_CIRCULO = "0";
	
	/**
	 * Mensaje que se muestra al usuario en caso de Contingencia
	 */
	public static String CONTINGENCIA_SAP_MENSAJE = "";
	
	/**
	 * VAariables agregadas para calculo de d�as
	 */
	public static String REGION_9 = "09";
	public static int DIAS_NOKIA=9;
	public static int DIAS_REGION9=7;
	
	/**
	 * Mensaje que se muestra al usuario en caso de Contingencia
	 */
	public static String MARCA_SIN_PERMISO = "";
	
	/**
	 * Limite de dias al buscar folios por fecha
	 */
	public static int LIMITE_DIAS_FOLIOS = 0;
	
	/**
	 * Limite de dias al buscar todos por fecha
	 */
	public static int LIMITE_DIAS_TODOS = 0;
	
	/**
	 * dias de garantia para accesorios
	 */
	public static int DIAS_GARANTIA_ACC = 0;
	
	/**
	 * Constante para la clave de la marca SONY
	 */
	public static String CVEMARCASONY = "123";
	
	/**
	 * Constante para la clave de la marca SONY-ERIC
	 */
	public static String CVEMARCASONYERIC = "124";
	
	/**
	 * Nueva constante de new contingencia SAP
	 */
	public static String NEW_CONTINGENCIA_SAP = "0";
	
	/**
	 * Nueva constante para controlar el pool SAP para oficinas de venta.
	 */
	public static String POOLSAP_POR_OFICINA = "0";
	
	/**
	 * Nueva constante para controlar la consulta hacia la fecha de activacion.
	 */
	public static String ACTIVA_FECHAACTIVACION = "1";
	
	/**
	 * Nueva constante para controlar la variable Connection_Timeout del pool SAP.
	 */
	public static int CONNECTIONTIMEOUT_SAP = 60000;
	
	/**
	 * Nueva constante para controlar la variable Max_Wait_Time del pool de SAP.
	 */
	public static int MAXWAITTIME_SAP = 30000;
	
	/**
	 * Nueva constante para controlar la variable Timeout Check Period de SAP.
	 */
	public static int TIMEOUTCHECKPERIOD_SAP = 60000;
	
	/**
	 * Nueva constante para controlar la variable Idle Timeout de SAP.
	 */
	public static String IDLETIMEOUT_SAP = "120";
	
	/**
	 * Nueva constante para controlar la variable Connections Number de SAP.
	 */
	public static String CONNECTIONSNUMBER_SAP = "100";
	
	/**
	 * Limite de dias para reporte de equipos de 90 dias
	 */
	public static int LIMITE_DIAS_90 = 90;
	
	/**
	 * TimeOut para Queries
	 */
	public static int TIMEOUT_QUERIES = 60;
	
	/**
	 * TimeOut para Queries
	 */
	public static int TIMEOUT_QUERIES_ALMACEN = 60;
	
	/**
	 * Bandera que indica que se DESACTIVA SAP
	 *  0 - Sin Contingencia (SAP Disponible)
	 *  1 - Contingencia Activa (SAP no esta Disponible)
	 */
	public static String DESACTIVA_SAP = "0";
	
	/**
	 * Valor para la Contingencia SAP Activa
	 */
	public static final String CONTINGENCIA_SAP_ACTIVA = "1";
	
	/**
	 * Valor para la Contingencia M2K Activa
	 */
	public static final String CONTINGENCIA_M2K_ACTIVA = "1";
	
	/**
	 * Valor para la Contingencia SAP Activa
	 */
	public static final String CONTINGENCIA_CIRCULO_AZUL = "1";	
    
    // COMIENZAN IDENTIFICADORES DE ESTATUS DE FOLIOS DE SERTEC
	/**
     * Identificador del tipo de descuento TIPO_DESC_BUY_BACK = "231"
     */
    public static final String TIPO_DESC_BUYBACK = "231";
	 /**
     * Identificador del estatus del folio BUY_BACK = 1073
     */
    public static final String BUY_BACK = "1073";
    /**
     * Identificador del estatus del folio ASESORIA = 1074
     */
    public static final String ASESORIA = "1074";
    /**
     * Identificador del estatus del folio PENDIENTE_RECIBIR_PMT = "1076"
     */
    public static final String PENDIENTE_RECIBIR_PMT = "1076";
	/**
	 * Identificador del estatus del folio PENDIENTE_RECIBIR_PMT = "1076"
	 */
	public static final String PENDIENTE_TRADE_IN = "984";
    /**
     * Identificador del estatus del folio RECIBIDO_PMT = "1077"
     */
    public static final String RECIBIDO_PMT = "1077";
    /**
     * Identificador del estatus del folio INCUMPLIMIENTO_PMT = "1078"
     */
    public static final String INCUMPLIMIENTO_PMT = "1078";
    /**
     * Identificador del tipo de descuento TIPO_DESC_BLACKBERRY = "232"
     */
    public static final String TIPO_DESC_BLACKBERRY = "232";
    /**
     * Identificador del tipo de descuento TIPO_DESC_IPHONE = "233"
     */
    public static final String TIPO_DESC_IPHONE = "233";
    /**
     * Identificador del tipo de descuento TIPO_DESC_IPHONE = "257"
     */
    public static final String TIPO_PROTECCION_MT = "257";
    /**
     * Identificador del estatus del folio CAPTURADO_SIN_IMPRIMIR = "1001"
     */
    public static final String CAPTURADO_SIN_IMPRIMIR = "1001";
    
    /**
     * Identificador del estatus del folio PENDIENTE_REVISION = "1002"
     */
    public static final String PENDIENTE_REVISION = "1002";
    
    /**
     * Identificador del estatus del folio REPARADO = "1003"
     */
    public static final String REPARADO = "1003";
    
    /**
     * Identificador del estatus del folio ENTREGADO_ASESOR = "1004"
     */
    public static final String ENTREGADO_ASESOR = "1004";
    
    /**
     * Identificador del estatus del folio ENTREGADO_CLIENTE = "1005"
     */
    public static final String ENTREGADO_CLIENTE = "1005";
    
    /**
     * Identificador del estatus del folio REVISADO_FFC = "1006"
     */
    public static final String REVISADO_FFC = "1006";
    
    /**
     * Identificador del estatus del folio NOTIFICAR_REPARACION_CORTESIA = "1007"
     */
    public static final String NOTIFICAR_REPARACION_CORTESIA = "1007";
    
    /**
     * Identificador del estatus del folio ACEPTA_REPARACION_CORTESIA = "1008"
     */
    public static final String ACEPTA_REPARACION_CORTESIA = "1008";
    
    /**
     * Identificador del estatus del folio SIN_REPARACION = "1009"
     */
    public static final String SIN_REPARACION = "1009";
    
    /**
     * Identificador del estatus del folio REPARADO_CORTESIA = "1010"
     */
    public static final String REPARADO_CORTESIA = "1010";
    
    /**
     * Identificador del estatus del folio RECHAZA_REPARACION_CORTESIA = "1011"
     */
    public static final String RECHAZA_REPARACION_CORTESIA = "1011";
    
    /**
     * Identificador del estatus del folio COTIZACION_TELCEL = "1012"
     */
    public static final String COTIZACION_TELCEL = "1012";
    
    /**
     * Identificador del estatus del folio RECHAZA_COTIZACION_CAC = "1013"
     */
    public static final String RECHAZA_COTIZACION_CAC = "1013";
    
    /**
     * Identificador del estatus del folio ACEPTA_COTIZACION_CAC = "1014"
     */
    public static final String ACEPTA_COTIZACION_CAC = "1014";
    
    /**
     * Identificador del estatus del folio EMISION_FACTURA = "1015"
     */
    public static final String EMISION_FACTURA = "1015";
    
    /**
     * Identificador del estatus del folio REPARADO_COSTO_CAC = "1016"
     */
    public static final String REPARADO_COSTO_CAC = "1016";
    
    /**
     * Identificador del estatus del folio REQ_AUT_ENVIO_COTIZAR = "1017"
     */
    public static final String REQ_AUT_ENVIO_COTIZAR = "1017";
    
    /**
     * Identificador del estatus del folio CLIENTE_ACEPTA_COTIZAR_CSA = "1018"
     */
    public static final String CLIENTE_ACEPTA_COTIZAR_CSA = "1018";
    
    /**
     * Identificador del estatus del folio PENDIENTE_ENVIO_COTIZAR_CSA = "1019"
     */
    public static final String PENDIENTE_ENVIO_COTIZAR_CSA = "1019";
    
    /**
     * Identificador del estatus del folio ENVIADO_COTIZAR_CSA = "1020"
     */
    public static final String ENVIADO_COTIZAR_CSA = "1020";
    
    /**
     * Identificador del estatus del folio COTIZADO_CSA = "1021"
     */
    public static final String COTIZADO_CSA = "1021";
    
    /**
     * Identificador del estatus del folio ACEPTA_PRESUPUESTO_CSA = "1022"
     */
    public static final String ACEPTA_PRESUPUESTO_CSA = "1022";
    
    /**
     * Identificador del estatus del folio REPARACION_COSTO_AUTORIZADA_CSA = "1023"
     */
    public static final String REPARACION_COSTO_AUTORIZADA_CSA = "1023";
    
    /**
     * Identificador del estatus del folio REPARADO_COSTO_CSA_CF = "1024"
     */
    public static final String REPARADO_COSTO_CSA_CF = "1024";
    
    /**
     * Identificador del estatus del folio REPARADO_COSTO_CSA = "1025"
     */
    public static final String REPARADO_COSTO_CSA = "1025";
    
    /**
     * Identificador del estatus del folio CAMBIO_FISICO_INCUMPLIMIENTO = "1026"
     */
    public static final String CAMBIO_FISICO_INCUMPLIMIENTO = "1026";
    
    /**
     * Identificador del estatus del folio RECHAZA_PRESUPUESTO_CSA = "1027"
     */
    public static final String RECHAZA_PRESUPUESTO_CSA = "1027";
    
    /**
     * Identificador del estatus del folio REPARACION_COSTO_RECHAZADA_CSA = "1028"
     */
    public static final String REPARACION_COSTO_RECHAZADA_CSA = "1028";
    
    /**
     * Identificador del estatus del folio RECHAZA_COTIZAR_CSA = "1029"
     */
    public static final String RECHAZA_COTIZAR_CSA = "1029";
    
    /**
     * Identificador del estatus del folio PENDIENTE_FACTURA = "1030"
     */
    public static final String PENDIENTE_FACTURA = "1030";
    
    /**
     * Identificador del estatus del folio PENDIENTE_ENVIO_CSA = "1031"
     */
    public static final String PENDIENTE_ENVIO_CSA = "1031";
    
    /**
     * Identificador del estatus del folio ENVIO_CSA = "1032"
     */
    public static final String ENVIO_CSA = "1032";
    
    /**
     * Identificador del estatus del folio RECEPCION_EQUIPO = "1033"
     */
    public static final String RECEPCION_EQUIPO = "1033";
    
    /**
     * Identificador del estatus del folio REPARADO_CSA_CF = "1034"
     */
    public static final String REPARADO_CSA_CF = "1034";
    
    /**
     * Identificador del estatus del folio REPARADO_CSA = "1035"
     */
    public static final String REPARADO_CSA = "1035";
    
    /**
     * Identificador del estatus del folio CAMBIO_FISICO_INCUMPLIMIENTO_1036 = "1036"
     */
    public static final String CAMBIO_FISICO_INCUMPLIMIENTO_1036 = "1036";
    
    /**
     * Identificador del estatus del folio ENTREGA_ALMACEN = "1037"
     */
    public static final String ENTREGA_ALMACEN = "1037";
    
    /**
     * Identificador del estatus del folio ENTREGADO_ASESOR_CE = "1038"
     */
    public static final String ENTREGADO_ASESOR_CE = "1038";
    
    /**
     * Identificador del estatus del folio EMISION_FACTURA_1039 = "1039"
     */
    public static final String EMISION_FACTURA_1039 = "1039";
    
    /**
     * Identificador del estatus del folio EMISION_FACTURA_1040 = "1040"
     */
    public static final String EMISION_FACTURA_1040 = "1040";
    
    /**
     * Identificador del estatus del folio ENTREGA_FACTURA = "1041"
     */
    public static final String ENTREGA_FACTURA = "1041";
    
    /**
     * Identificador del estatus del folio NO_AUTORIZADO_RECIBIDO_CAC = "1042"
     */
    public static final String NO_AUTORIZADO_RECIBIDO_CAC = "1042";
    
    /**
     * Identificador del estatus del folio CAMBIO_FISICO_INCUMPLIMIENTO_1043 = "1043"
     */
    public static final String CAMBIO_FISICO_INCUMPLIMIENTO_1043 = "1043";
    
    /**
     * Identificador del estatus del folio SOLICITAR_INFORMACION = "1044"
     */
    public static final String SOLICITAR_INFORMACION = "1044";
    
    /**
     * Identificador del estatus del folio ENTREGA_DE_INFORMACION = "1045"
     */
    public static final String ENTREGA_DE_INFORMACION = "1045";
    
    /**
     * Identificador del estatus del folio CLIENTE_RECHAZA_REPARACION = "1046"
     */
    public static final String CLIENTE_RECHAZA_REPARACION = "1046";
    
    /**
     * Identificador del estatus del folio NOTIFICAR_A_CLIENTE = "1047"
     */
    public static final String NOTIFICAR_A_CLIENTE = "1047";
    
    /**
     * Identificador del estatus del folio CLIENTE_ACEPTA_CONDICIONES = "1048"
     */
    public static final String CLIENTE_ACEPTA_CONDICIONES = "1048";
    
    /**
     * Identificador del estatus del folio MONITOREO = "1049"
     */
    public static final String MONITOREO = "1049";
    
    /**
     * Identificador del estatus del folio REVISADO = "1050"
     */
    public static final String REVISADO = "1050";
    
    /**
     * Identificador del estatus del folio NO_REPARADO_CSA = "1051"
     */
    public static final String NO_REPARADO_CSA = "1051";
    
    /**
     * Identificador del estatus del folio REPARADO_CSA_CORTESIA = "1052"
     */
    public static final String REPARADO_CSA_CORTESIA = "1052";
    
    /**
     * Identificador del estatus del folio RESGUARDO = "1053"
     */
    public static final String RESGUARDO = "1053";
    
    /**
     * Identificador del estatus del folio REINGRESO = "1054"
     */
    public static final String REINGRESO = "1054";
    
    /**
     * Identificador del estatus del folio REINCIDENTE = "1055"
     */
    public static final String REINCIDENTE = "1055";
    
    /**
     * Identificador del estatus del folio REINCIDENTE_III = "1056"
     */
    public static final String REINCIDENTE_III = "1056";
    
    /**
     * Identificador del estatus NO AVANZADOS POR CAC para Reportes de Almacen = "1098"
     */
    public static final String NO_AVANZADO_POR_CAC = "1098";
    
    /**
     * Identificador del estatus del folio PENDIENTE_ENTREGA_ST = "1084"
     */
    public static final String PENDIENTE_ENTREGA_ST = "1084";
    
    /**
     * Identificador del estatus del folio ESPECIAL_ASURION = "1084"
     */
    public static final String ESPECIAL_ASURION = "1087";
    /**
     * Identificador del estatus del folio CANCELADO = "1099"
     */
    public static final String CANCELADO = "1099";
    
    
    // Estatus creados por SertecMarcas
    /**
     * Identificador del estatus del folio REINGRESO_POR_CSA_ECSA = "1057"
     */
    public static final String REINGRESO_POR_CSA_ECSA = "1057";
    
    /**
     * Identificador del estatus del folio CAPTURADO_SIN_IMPRIMIR_CSA_ECSA = "1058"
     */
    public static final String CAPTURADO_SIN_IMPRIMIR_CSA_ECSA = "1058";
    /**
     * Identificador del estatus del folio RECEPCION_DE_DOCTOS_ECSA = "1059"
     */
    public static final String RECEPCION_DE_DOCTOS_ECSA = "1059";
    
    /**
     * Identificador del estatus del folio VALORACION_ECSA = "1060"
     */
    public static final String VALORACION_ECSA = "1060";
    
    /**
     * Identificador del estatus del folio REPOSICION_DE_EQUIPO_CSA_ECSA = "1061"
     */
    public static final String REPOSICION_DE_EQUIPO_CSA_ECSA = "1061";
    
    /**
     * Identificador del estatus del folio NO_PROCEDE_CAMBIO_ECSA = "1062"
     */
    public static final String NO_PROCEDE_CAMBIO_ECSA = "1062";
    
    /**
     * Identificador del estatus del folio CLIENTE_NOTIFICADO_SIN_CAMBIO_ECSA = "1064"
     */
    public static final String CLIENTE_NOTIFICADO_SIN_CAMBIO_ECSA = "1064";   
    
    /**
     * Identificador del estatus del folio INCUMPLIMIENTO_POR_RUTA = "1065"
     */
    public static final String INCUMPLIMIENTO_POR_RUTA = "1065"; 
    
    /**
     * Identificador del estatus del folio INCUMPLIMIENTO_POR_RUTA = "1066"
     */
    public static final String REPARACION_CON_COSTO_EN_CSA= "1066";
    
     /**
     * Identificador del estatus del folio EMISION_FACTURA_1067 = "1067"
     */
    public static final String EMISION_FACTURA_1067= "1067";
    
    /**
     * Identificador del estatus del folio ASIGNACION_SERIE = "1068"
     */
    public static final String ASIGNACION_SERIE = "1068";  

    /**
     * Identificador del estatus del folio PENDIENTE_REVISION_ACC = "4002"
     */
    public static final String PENDIENTE_REVISION_ACC = "4002";    
    
    /**
     * Identificador del estatus del folio REPARADO_ACC = "4003"
     */
    public static final String REPARADO_ACC = "4003";

    /**
     * Identificador del estatus del folio RESGUARDO_ACC = "4053"
     */
    public static final String RESGUARDO_ACC = "4053";    
    
    /**
     * Identificador del estatus del folio CANCELADO_ACC = "4099"
     */
    public static final String CANCELADO_ACC = "4099";    
    
    /**
     * Identificador del estatus del folio CG_ACCESORIOS_ACC = "4006"
     */
    public static final String CG_ACCESORIOS_ACC = "4006";    
    
    /**
     * Identificador del estatus del folio ENTREGADO_ASESOR_ACC = "4004"
     */
    public static final String ENTREGADO_ASESOR_ACC = "4004";    
    
    /**
     * Identificador del estatus del folio ENTREGADO_ASESOR_CA_ACC = "4038"
     */
    public static final String ENTREGADO_ASESOR_CA_ACC = "4038";        
    
    /**
     * Identificador del estatus del folio ENTREGADO_ACC = "4005"
     */
    public static final String ENTREGADO_ACC = "4005";        
    
    /**
     * Identificador del estatus del folio CAPTURADO_SIN_IMPRIMIR_ECSA = "2001"
     */
    public static final String CAPTURADO_SIN_IMPRIMIR_ECSA = "2001";
    
    /**
     * Identificador del estatus del folio PENDIENTE_REVISION_ECSA = "2002"
     */
    public static final String PENDIENTE_REVISION_ECSA = "2002";
    
    /**
     * Identificador del estatus del folio REVISADO_ECSA = "2003"
     */
    public static final String REVISADO_ECSA = "2003";
    
    /**
     * Identificador del estatus del folio REPARACION_POR_CORTESIA_ECSA = "2004"
     */
    public static final String REPARACION_POR_CORTESIA_ECSA = "2004";
        
    /**
     * Identificador del estatus del folio NOTIFICAR_REPARACION_CON_COSTO_ECSA = "2005"
     */
    public static final String NOTIFICAR_REPARACION_CON_COSTO_ECSA = "2005";
    
    /**
     * Identificador del estatus del folio REPARADO_ECSA = "2006"
     */
    public static final String REPARADO_ECSA = "2006";
    
    /**
     * Identificador del estatus del folio SIN_REPARACION_ECSA = "2007"
     */
    public static final String SIN_REPARACION_ECSA = "2007";
    
    /**
     * Identificador del estatus del folio REVISADO_FFC_ECSA = "2008"
     */
    public static final String REVISADO_FFC_ECSA = "2008";
        
    /**
     * Identificador del estatus del folio REINCIDENTE_ECSA = "2009"
     */
    public static final String REINCIDENTE_ECSA = "2009";
    
    /**
     * Identificador del estatus del folio REINCIDENTE_III_ECSA = "2010"
     */
    public static final String REINCIDENTE_III_ECSA = "2010";

    /**
     * Identificador del estatus del folio CAMBIO_FISICO_POR_INCUMPLIMIENTO_ECSA = "2011"
     */
    public static final String CAMBIO_FISICO_POR_INCUMPLIMIENTO_ECSA = "2011";
    
    /**
     * Identificador del estatus del folio ENTREGADO_ECSA = "2012"
     */
    public static final String ENTREGADO_ECSA = "2012";
    
    /**
     * Identificador del estatus del folio ENTREGADO_CON_CAMBIO_DE_EQUIPO_ECSA = "2013"
     */
    public static final String ENTREGADO_CON_CAMBIO_DE_EQUIPO_ECSA = "2013";
    
    /**
     * Identificador del estatus del folio CAMBIO_FISICO_NO_REALIZADO_ECSA = "2014"
     */
    public static final String CAMBIO_FISICO_NO_REALIZADO_ECSA = "2014";
    
    /**
     * Identificador del estatus del folio EN_RESGUARDO_CSA_ECSA = "2015"
     */
    public static final String EN_RESGUARDO_CSA_ECSA = "2015";
    
    /**
     * Identificador del estatus del folio ENTREGADO_FUERA_DE_TIEMPO_ECSA = "2016"
     */
    public static final String ENTREGADO_FUERA_DE_TIEMPO_ECSA = "2016";
    
    /**
     * Identificador del estatus del folio MONITOREO_ECSA = "2017"
     */
    public static final String MONITOREO_ECSA = "2017";
    
    /**
     * Identificador del estatus del folio REPARACION_ACEPTADA_ECSA = "2018"
     */
    public static final String REPARACION_ACEPTADA_ECSA = "2018";
    
    /**
     * Identificador del estatus del folio REPARACION_RECHAZADA_ECSA = "2019"
     */
    public static final String REPARACION_RECHAZADA_ECSA = "2019";
    
    /**
     * Identificador del estatus del folio EQUIPO_REPARADO_CON_COSTO_ECSA = "2020"
     */
    public static final String EQUIPO_REPARADO_CON_COSTO_ECSA = "2020";
    
    /**
     * Identificador del estatus del folio ENTREGADO_SIN_REPARAR_ECSA = "2021"
     */
    public static final String ENTREGADO_SIN_REPARAR_ECSA = "2021";
    
    /**
     * Identificador del estatus del folio REINGRESADO_EN_CAC = "2022"
     */
    public static final String REINGRESADO_EN_CAC = "2022";
    
    /**
     * Identificador del estatus del folio ENVIAR_ACCESORIOS_PENDIENTES = "2023"
     */
    public static final String ENVIAR_ACCESORIOS_PENDIENTES = "2023";
    
    /**
     * Identificador del estatus del folio CANCELADO_ECSA = "2099"
     */
    public static final String CANCELADO_ECSA = "2099";
    
    //////////////////////////////////////////////////////////////////////
    //Inician los estatus para Almacen************************************
    //////////////////////////////////////////////////////////////////////
    
    /**
     * Id area para el tipo de ambito Almacen, ID_AREA_ALMACEN = 6
     */
    public static final int ID_AREA_ALMACEN = 6;
    
    /**
     * Id area para el tipo de ambito CAC, ID_AREA_CAC = 1
     */
    public static final int ID_AREA_CAC = 1;
    
    /**
     * Id area para el tipo de ambito Centro de Ventas Coorporativas, ID_AREA_CVC = 3
     */
    public static final int ID_AREA_CVC = 3;

    /**
     * Identificador del estatus del folio ENVIO_EQUIPOS_A_PROVEEDOR = "3001"
     */
    public static final String ENVIO_A_PROVEEDOR = "3001";
    
    /**
     * Identificador del estatus del folio ENVIO_A_PROVEEDOR_ACC = "5001"
     */
    public static final String ENVIO_A_PROVEEDOR_ACC = "5001";
    
    /**
     * Identificador del estatus del folio DEVOLUCION_A_ALMACEN_POR_PROVEEDOR = "3002"
     */
    public static final String DEVOLUCION_A_ALMACEN_POR_PROVEEDOR = "3002";
    
    /**
     * Identificador del estatus del folio ENVIO_EQUIPOS_A_ALMACEN = "3003"
     */
    public static final String ENVIO_A_ALMACEN = "3003";
    
    /**
     * Identificador del estatus del folio PENDIENTE_ENVIO_DESCUENTO = "3004"
     */
    public static final String PENDIENTE_ENVIO_A_REEMPLAZO = "3004";
    
   /**
     * Identificador del estatus del folio ACLARACION_DE_ALMACEN = "3005"
     */
    public static final String ACLARACION_DE_ALMACEN = "3005";
    
    /**
     * Identificador del estatus del folio DEVOLVER_EQUIPOS_AL_CAC = "3006"
     */
    public static final String DEVOLUCION_AL_CAC_POR_ALMACEN = "3006";
    
    /**
     * Identificador del estatus del folio DEVOLUCION_AL_CAC = "3009"
     */
    public static final String DEVOLUCION_AL_CAC_POR_PROVEEDOR = "3009";
    
    /**
     * Identificador del estatus del folio ACLARACION_POR_PROVEEDOR = "3010"
     */
    public static final String ACLARACION_POR_PROVEEDOR = "3010";
    
    /**
     * Identificador del estatus del folio EQUIPO_REEMPLAZADO = "3011"
     */
    public static final String EQUIPO_REEMPLAZADO = "3011";
    
    /**
     * Identificador del estatus del folio TRAMITAR_DESCUENTO = "3012"
     */
    public static final String TRAMITAR_DESCUENTO = "3012";
    
    /**
     * Identificador del estatus del folio ENVIADO_A_DESCUENTO = "3013"
     */
    public static final String ENVIADO_A_DESCUENTO = "3013";
    
    /**
     * Identificador del estatus del folio NO_PROCEDE_DESCUENTO = "3014"
     */
    public static final String NO_PROCEDE_DESCUENTO = "3014";
    
    /**
     * Identificador del estatus del folio ENVIAR_A_REEMPLAZO_DUMMY = "3015"
     */
    public static final String ENVIAR_A_REEMPLAZO_DUMMY = "3015";
    /**
     * Identificador del estatus del folio PENDIENTE_ENVIO_A_REEMPLAZO_PMT = "3018"
     */
    public static final String PENDIENTE_ENVIO_A_REEMPLAZO_PMT = "3018";
    /**
     * Identificador del estatus del folio ENVIO_A_ASURION = "3019"
     */
    public static final String ENVIO_A_ASURION = "3019";
    /**
     * Identificador del estatus del folio ENVIAR_A_REEMPLAZO_ACC = "5015"
     */
    public static final String ENVIAR_A_REEMPLAZO_ACC = "5015";
    
    /**
     * Identificador del estatus del folio RECEPCION_FISICA_ALMACEN = "3016"
     */
    public static final String RECEPCION_FISICA_ALMACEN = "3016";
    /**
     * Identificador del estatus del folio ENVIADO_A_DESCUENTO_BUYBACK = "3017"
     */
    public static final String ENVIADO_A_DESCUENTO_BUYBACK = "3017";
    /**
     * Identificador del estatus del folio ENVIADO_CON_RETARDO = "3097"
     */
    public static final String ENVIADOS_A_PROVEEDOR = "3095";
    
    /**
     * Identificador del estatus del folio ENVIADO_CON_RETARDO = "3097"
     */
    public static final String GARANTIAS_TOTALES = "3096";
    
    /**
     * Identificador del estatus del folio ENVIADO_CON_RETARDO = "3097"
     */
    public static final String ENVIADO_CON_RETARDO = "3097";
    
    /**
     * Identificador del estatus del folio CANCELACION_FOLIO = "3099"
     */
    public static final String CANCELACION_FOLIO = "3099";
                
    /**
     * Identificador del tipo de descuento FFC = 92
     */
    public static final String TIPO_DESC_FFC = "92";
    
    /**
     * Identificador del tipo de descuento INCUMPLIMIENTO = 93
     */
    public static final String TIPO_DESC_INCUMPLIMIENTO = "93";
    
    /**
     * Identificador del tipo de descuento TIPO_DESC_REINCIDENTE = "94"
     */
    public static final String TIPO_DESC_REINCIDENTE = "94";
    
    /**
     * Identificador del tipo de descuento TIPO_DESC_TODOS = "143"
     */
    public static final String TIPO_DESC_TODOS = "143";
    
    /**
     * Identificador del tipo de descuento TIPO_DESC_ACCESORIOS = "210"
     */
    public static final String TIPO_DESC_ACCESORIOS = "210";
    
    /**
     * Identificador del tipo de descuento DIAS_DE_ENVIO = "6"
     */
    public static final int DIAS_DE_ENVIO = 6;
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_FALTA_ACCESORIO = "99"
     */
    public static final String RECHAZO_EQ_ALMACEN_FALTA_ACCESORIO = "99";
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_FALTA_EQUIPO = "100"
     */
    public static final String RECHAZO_EQ_ALMACEN_FALTA_EQUIPO = "100";
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_FALTA_DOCUMENTACION = "101"
     */
    public static final String RECHAZO_EQ_ALMACEN_FALTA_DOCUMENTACION = "101";
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_IMEI_INCORRECTO = "102"
     */
    public static final String RECHAZO_EQ_ALMACEN_IMEI_INCORRECTO = "102";
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_EQ_SIN_TRASPASO = "103"
     */
    public static final String RECHAZO_EQ_ALMACEN_EQ_SIN_TRASPASO = "103";
    
    /**
     * Id de la causa de rechazo del almacen al CAC RECHAZO_EQ_ALMACEN_OTRO = "104"
     */
    public static final String RECHAZO_EQ_ALMACEN_OTRO = "104";
    
    /**
     * Id de los folios marcados como REINCIDENTES 1 = "140"
     */
    public static final String QREINCIDENCIA1 = "140";
    
    /**
     * Id de los folios marcados como REINCIDENTES 3 = "141"
     */
    public static final String QREINCIDENCIA3 = "141";

        
    //-- terminan estatus de SertecMarcas
    
    // DATOS DE LA CUENTA DE CORREO DE SERTEC
    
    /**
     * Identificador del E-mail de sertec que se utiliza para mandar correos autom�ticos
     */
    public static final String EMAILSERTEC = "sertec.info";
    /**
     * Identificador del password del E-mail de sertec que se utiliza para mandar correos autom�ticos
     */
    public static final String PWDEMAILSERTEC = "XXX";
        
    // DATOS DE LA CUENTA DE CORREO DE SERTEC

    /**
     * Identificador para la plataforma TDMA = "29"
     */
    public static final String PLATAFORMA_TDMA = "29";
    
    /**
     * Identificador para la plataforma GSM = "30"
     */
    public static final String PLATAFORMA_GSM = "30";

    /**
     * Identificador para el tipo de cliente tarifario = "31"
     */
    public static final String TIPOCLIENTE_TARIFARIO = "31";
    
    /**
     * Identificador para el tipo de cliente prepago = "32" 
     */
    public static final String TIPOCLIENTE_PREPAGO = "32";
    
    /**
     * Identificador para el tipo de cliente distribuidor  = "33"
     */
    public static final String TIPOCLIENTE_DISTRIBUIDOR = "33";
    
    /**
     * Identificador para el tipo de cliente corporativo = "34" 
     */
    public static final String TIPOCLIENTE_CORPORATIVO = "34";
    
    /**
     * Identificador para el tipo de cliente tip = "35" 
     */
    public static final String TIPOCLIENTE_TIP = "35";
    
    /**
     * Identificador para el Garant�a = Si 
     */
    public static final String GARANTIA_SI = "41";
    
    /**
     * Identificador para el Garant�a = No 
     */
    public static final String GARANTIA_NO = "42";
    
    /**
     * Identificador para el Garant�a = Otro 
     */
    public static final String GARANTIA_OTRO = "43";
    
    /**
     * Identificador para la sustituir Garantia 41 por SI  
     */
    public static final String STRING_GARANTIA_SI = "SI";
    /**
     * Identificador para la sustituir Garantia 42 por NO 
     */
    public static final String STRING_GARANTIA_NO = "NO";
    /**
     * Identificador para la sustituir Garantia 43 por OTRO  
     */
    public static final String STRING_GARANTIA_OTRO = "OTRO";    
    
    // COMIENZAN NOMBRES DE REPORTES DE SERTEC
    
    /**
     * Nombre para el reporte general de "INCUMPLIMIENTOS"
     */
    public static final String INCUMPLIMIENTOS = "INCUMPLIMIENTOS";
    
    /**
     * Nombre para el reporte general de "FALLA_FUERA_DE_CAJA"
     */
    public static final String FALLA_FUERA_DE_CAJA = "FALLA_FUERA_DE_CAJA";
    
    /**
     * Nombre para el reporte general de "INGRESADOS"
     */
    public static final String INGRESADOS = "INGRESADOS";
    
    /**
     * Nombre para el reporte general de "TOTAL_DE_GARANTIAS_INGRESADOS"
     */
    public static final String TOTAL_DE_GARANTIAS_INGRESADOS = "TOTAL_DE_GARANTIAS_INGRESADOS";
    
    /**
     * Nombre para el reporte general de "TOTAL_DE_EQUIPOS_FUERA_DE_GARANTIA"
     */
    public static final String TOTAL_DE_EQUIPOS_FUERA_DE_GARANTIA = 
        "TOTAL_DE_EQUIPOS_FUERA_DE_GARANTIA";
    
    /**
     * Nombre para el reporte general de "REPARACIONES_CON_COSTO"
     */
    public static final String REPARACIONES_CON_COSTO = "REPARACIONES_CON_COSTO";
    
    /**
     * Nombre para el reporte general de "EQUIPOS_ENVIADOS_A_CSA"
     */
    public static final String EQUIPOS_ENVIADOS_A_CSA = "EQUIPOS_ENVIADOS_A_CSA";
    
    /**
     * Nombre para el reporte general de "CAMBIOS_ESN_O_IMEI"
     */
    public static final String CAMBIOS_ESN_O_IMEI = "CAMBIOS_ESN_O_IMEI";
    
    /**
     * Nombre para reporte de "ALARMA_90_DIAS"
     */
    public static final String ALARMA_90_DIAS = "ALARMA_90_DIAS";
    
    /**      
     * Nombre para el reporte general de "ESTATUS_DE_EQUIPOS"
     */
    public static final String ESTATUS_DE_EQUIPOS = "ESTATUS_DE_EQUIPOS";
    
    /**
     * Nombre para el reporte general de "EQUIPOS_EN_PRESTAMO"
     */
    public static final String EQUIPOS_EN_PRESTAMO = "EQUIPOS_EN_PRESTAMO";
    
    /**
     * Nombre para el reporte general de "FALLAS"
     */
    public static final String FALLAS = "FALLAS";
    
    /**
     * Nombre para el reporte general de "TIEMPOS_TOTALES"
     */
    public static final String TIEMPOS_TOTALES = "TIEMPOS_TOTALES";
    
    /**
     * Nombre para el reporte general de "EQUIPOS_REINCIDENTES"
     */
    public static final String EQUIPOS_REINCIDENTES = "EQUIPOS_REINCIDENTES";

    /**
     * Nombre para el reporte general de "CAMBIOS DE CSA Y DIA DE COMPENSACION"
     */
    public static final String CAMBIOS_CSA_DIAS_COMPENSACION = "CAMBIOS_DE_CSA_Y_DIAS_DE_COMPENSACION";
    
    /**
     * Nombre para el reporte general de "FOLIOS_INGRESADOS"
     */
    public static final String FOLIOS_INGRESADOS = "FOLIOS_INGRESADOS";
    
    /**
     * Nombre para el reporte general de "PLANEACION EQUIPOS PRESTAMO ENVIADOS AL CSA"
     */
    public static final String PLANEACION_EQUIPOS_PRES = "PLANEACION_EQUIPOS_PRES";
    
    /**
     * Nombre para el reporte general de "PLANEACION EQUIPOS PRESTAMO EN EL CAC"
     */
    public static final String PLANEACION_EQUIPOS_PRES_CAC = "PLANEACION_EQUIPOS_PRES_CAC";
    
    /**
     * Nombre para el reporte general de "EQUIPOS ENTREGADOS EN EL MISMO DIA"
     */
    public static final String EQUIPOS_ENTREGADOS_MISMO_DIA = "EQUIPOS_ENTREGADOS_MISMO_DIA";
    
    /**
     * Nombre para el reporte general de "EQUIPOS NO ENTREGADOS EN EL MISMO DIA"
     */
    public static final String EQUIPOS_NO_ENTREGADOS_MISMO_DIA = "EQUIPOS_NO_ENTREGADOS_MISMO_DIA";
    
    /**
     * Nombre para el reporte general de "SIMBOX"
     */
    public static final String SIMBOX = "SIMBOX";
    
    /**
     * Nombre para el reporte general de "EQUIPOS CON MAS DE 90 DIAS DE INGRESO"
     */
    public static final String EQUIPOS_CON_90_DIAS = "EQUIPOS CON MAS DE 180 DIAS DE INGRESO";
    
    /**
     * Nombre para el reporte general de Informaci�n Operativa CACs y Marcas 
     */
    public static final String INFORMACION_OPERATIVA = "INFORMACION_OPERATIVA";

//  COMIENZAN NUMERO DE REPORTES DE SERTEC
    
    /**
     * N�mero para el reporte general de "INCUMPLIMIENTOS"
     */
    public static final int INCUMPLIMIENTOS_NUM = 51;
    
    /**
     * N�mero para el reporte general de "FALLA_FUERA_DE_CAJA"
     */
    public static final int FALLA_FUERA_DE_CAJA_NUM = 52;
    
    /**
     * N�mero para el reporte general de "INGRESADOS"
     */
    public static final int INGRESADOS_NUM = 53;
    
    /**
     * N�mero para el reporte general de "TOTAL_DE_GARANTIAS_INGRESADOS"
     */
    public static final int TOTAL_DE_GARANTIAS_INGRESADOS_NUM = 54;
    
    /**
     * N�mero para el reporte general de "TOTAL_DE_EQUIPOS_FUERA_DE_GARANTIA"
     */
    public static final int TOTAL_DE_EQUIPOS_FUERA_DE_GARANTIA_NUM = 55;
    
    /**
     * N�mero para el reporte general de "REPARACIONES_CON_COSTO"
     */
    public static final int REPARACIONES_CON_COSTO_NUM = 56;
    
    /**
     * N�mero para el reporte general de "EQUIPOS_ENVIADOS_A_CSA"
     */
    public static final int EQUIPOS_ENVIADOS_A_CSA_NUM = 57;
    
    /**
     * N�mero para el reporte general de "CAMBIOS_ESN_O_IMEI"
     */
    public static final int CAMBIOS_ESN_O_IMEI_NUM = 58;
    
    /**
     * N�mero para el reporte general de "ESTATUS_DE_EQUIPOS"
     */
    public static final int ESTATUS_DE_EQUIPOS_NUM = 59;
    
    /**
     * N�mero para el reporte general de "EQUIPOS_EN_PRESTAMO"
     */
    public static final int EQUIPOS_EN_PRESTAMO_NUM = 60;
    
    /**
     * N�mero para el reporte general de "FALLAS"
     */
    public static final int FALLAS_NUM = 61;
    
    /**
     * N�mero para el reporte general de "TIEMPOS_TOTALES"
     */
    public static final int TIEMPOS_TOTALES_NUM = 62;
    
    /**
     * N�mero para el reporte general de "EQUIPOS_REINCIDENTES"
     */
    public static final int EQUIPOS_REINCIDENTES_NUM = 63;

    /**
     * N�mero para el reporte general de "CAMBIOS_CSA Y/O DIAS DE COMPENSACION"
     */
    public static final int CAMBIOS_CSA_DIAS_COMPENSACION_NUM = 64;

    /**
     * N�mero para el reporte general de "FOLIOS_INGRESADOS"
     */
    public static final int FOLIOS_INGRESADOS_NUM = 182;
    
    /**
     * N�mero para el reporte general de "PLANEACION EQUIPOS PRESTAMO ENVIADOS AL CSA"
     */    
    public static final int PLANEACION_EQUIPOS_PRES_NUM = 207;
    
    /**
     * N�mero para el reporte general de "PLANEACION EQUIPOS PRESTAMO EN EL CAC"
     */    
    public static final int PLANEACION_EQUIPOS_PRES_CAC_NUM = 208;
    
    /**
     * N�mero para el reporte general de "SIMBOX"
     */
    public static final int SIMBOX_NUM = 197;
    
    /**
     * N�mero para el reporte general de "EQUIPOS CON MAS DE 90 DIAS"
     */
    public static final int EQUIPOS_CON_90_DIAS_NUM = 145;
    
    /**
     * N�mero para el reporte general de "EQUIPOS ENTREGADOS EL MISMO DIA"
     */    
    public static final int EQUIPOS_ENTREGADOS_MISMO_DIA_NUM = 211;
    
    /**
     * N�mero para el reporte general de "EQUIPOS NO ENTREGADOS EL MISMO DIA"
     */    
    public static final int EQUIPOS_NO_ENTREGADOS_MISMO_DIA_NUM = 212;
    
    /**
     * N�mero para el reporte general de "INFORMACION OPERATIVA"
     */
    public static final int INFORMACION_OPERATIVA_NUM = 214;
    
    
    /*********************************************************************************************/
    // Constantes para cargar de Base de datos los Time Outs de los WS
    
    public static int TO_WS_CONSULTAICCIDIMEI = 10;
    public static int TO_END_POINT_PERFILES = 10;
    public static int TO_WS_PREPAGO_GSM = 10;
    public static int TO_WS_PREPAGO_GSM_ADIC = 10;
    public static int TO_WS_ACT_GSM_HIST = 10;
    public static int TO_WS_MOBILE = 10;
    public static int TO_WS_ACT_M2K = 10;
    public static int TO_URL_WS_CAZUL = 10;
    public static int TO_WS_PRODUCTO_8 = 10;
    public static int TO_WS_FACTURACION_ECAC = 10;
    public static int TO_WS_MDOSK = 10; 
    
    
    /*********************************************************************************************/
    // Constantes para cargar de Base de datos los End point's de los WS 
    /**
     * Constante para almacenar el valor del End Point de WS_CIRCULO_IMEI
     */
    public static String WS_CIRCULO_IMEI = "";
    
    /**
     * Constante para almacenar el valor del End Point de CIRCULO_IMEI_USUARIO
     */
    public static String CIRCULO_IMEI_USUARIO = "";
    
    
    /**
     * Constante para almacenar el valor del End Point de WS_MDOSK
     */
    public static String WS_MDOSK = "";
    /**
     * Constante para almacenar el valor del XML 1
     */
    public static String TRAMAMDOSKUNO = "";
    
    /**
     * Constante para almacenar el valor del XML 2
     */
    public static String TRAMAMDOSKDOS = "";
    /**
     * Constante para almacenar el valor del XML 3
     */
    public static String TRAMAMDOSKTRES = "";
    /**
     * Constante para almacenar el valor del XML 4
     */
    public static String TRAMAMDOSKFIN = "";      
    /**
     * Constante para almacenar las marcas con garantia en SIANTEL
     */
    public static String PROVEEDORES_GARANTIA_SIANTEL = "";
    
    /**
     * Constante para el valor del End Point de WS_HISTORICO_IMEI
     */
    public static String WS_HISTORICO_IMEI = "";

    /**
     * Constante para el valor del End Point de WS_PACSERVICE
     */
    public static String WS_PACSERVICE = "";

    /**
     * Constante para la badera de ACTIVA_DESVIO_QA
     */
    public static String ACTIVA_DESVIO_QA = "0";
    /**
     * Constante para las oficinas desviadas OFICINAS_DESVIADAS_QA
     */
    public static String OFICINAS_DESVIADAS_QA = "";
    /**
     * Constante para la direccion del ambiente QA DIRECCION_QA
     */
    public static String DIRECCION_QA = "";
    /**
     * Constante para el password del servicio de validacion del PAC PASSWORD_PAC_QA
     */
    public static String PASSWORD_PAC_QA = "";
    /**
     * Constante para la lista de ips validas para el ws IPVALIDAS_SERTECWS
     */
    public static String IPVALIDAS_SERTECWS = "";
    /**
     * Constante para la lista de ips validas para el ws IPVALIDAS_SERTECWS
     */
    public static String ESTATUS_FOLIO_SMART = "";
    /**
     * Constante para la lista de ips validas para el ws IPVALIDAS_BBWS
     */
    public static String IPVALIDAS_BBWS = "";
    /**
     * Constante para la lista de ips validas para el ws IPVALIDAS_ASURION
     */
    public static String IPVALIDAS_ASURION = "";
    /**
     * Constante para almacenar las oficinas sin facturacion ECAC
     */
    public static String OFICINAS_SIN_FACT_ECAC = "";
    
    /**
     *  Constante para almacenar las oficinas que no deben realizar movimientos 969
     */
    public static String OFICINAS_SIN_MOV969 = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_CONSULTAICCIDIMEI
     */
    public static String WS_CONSULTAICCIDIMEI = "";
      
    /**
     * Constante para almacenar el valor del End Point de WS_PERFILES
     */
    public static String WS_PERFILES = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_PREPAGO_TDMA 
     */
    public static String WS_PREPAGO_TDMA = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_PREPAGO_GSM 
     */
    public static String WS_PREPAGO_GSM = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_PREPAGO_GSM_ADIC 
     */
    public static String WS_PREPAGO_GSM_ADIC = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_MOBILE 
     */
    public static String WS_MOBILE = "";
    /**
     * Constante para almacenar el valor del End Point de WS_ACT_M2K 
     */
    public static String WS_ACT_M2K = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_ACT_GSM_HIST 
     */
    public static String WS_ACT_GSM_HIST = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_ACT_TDMA_HIST2 
     */
    public static String WS_ACT_TDMA_HIST2 = "";
    
    /**
     * Constante para almacenar el valor del End Point de WS_PRODUCTO_8 
     */
    public static String WS_PRODUCTO_8 = "";
    
    /**
     * Constante para almacenar las claves de los CACs para los que aplica el Producto-8 
     */
    public static String PRODUCTO_8_CACS = "";
    
    /**
     * Constante para almacenar el valor del End Point para Facturacion C/Costo,
     *  Seed Stock e Intercambio Swap a trav�s de ECAC en Sertec
     */
    public static String WS_FACTURACION_ECAC = "";
    
    /**
     * Constante para almacenar el nombre del SMPPMENSAJES
     */
	public static String SMPPMENSAJES = "";
	
	/**
     * Constante para almacenar el valor 1
     */
	public static String APLICA_PROFECO = "";
	
	/**
     * Constante para almacenar el valor 2
     */
	public static String NO_APLICA_PROFECO = "";
	
	/**
     * Constante para almacenar el servidor de mensajes SMS
     */
	public static String IP_SRV_SMSS = "";
	
	/**
     * Constante para almacenar el puerto para el servidor SMS
     */
	public static int PTO_SRV_SMSS = 0;
	
	/**
     * Constante para almacenar el servidor del socket que valida si un numero es telcel
     */
	public static String IP_SRV_ESTELCEL = "";
	
	/**
     * Constante para almacenar el puerto para el servidor que valida si un numero es telcel
     */
	public static int PTO_SRV_ESTELCEL = 0;
	
	/**
     * Constante para almacenar el servidor del socket para extraer la region y plataforma del telefono
     */
	public static String IP_SRV_EXT_DATOS_TEL = "10.191.104.85";
	
	/**
     * Constante para almacenar el mapeo de POSPAGO a Otro para el servico que extrae la region y plataforma del telefono
     */
	public static String MAP_TIPOCLIENTE_POS = "TARIFARIO";
	
	/**
     * Constante para almacenar el mapeo del codigo para PREPAGO para el servico que extrae la region y plataforma del telefono
     */
	public static String MAP_TIPOCLIENTE_PRE_COD = "32";
	
	/**
     * Constante para almacenar el mapeo del codigo para TARIFARIO/POSPAGO para el servico que extrae la region y plataforma del telefono
     */
	public static String MAP_TIPOCLIENTE_POS_COD = "31";
	
	/**
     * Constante para almacenar el mapeo del codigo para PREPAGO ALO para el servico que extrae la region y plataforma del telefono
     */
	public static String MAP_TIPOCLIENTE_PREAL_COD = "";
	
	/**
     * Constante para almacenar el mapeo de POSPAGO a Otro para el servico que extrae la region y plataforma del telefono
     */
	public static int TIMEOUT_SRV_EXT_DATOS_TEL = 15000;
	

	/**
     * Constante para almacenar el puerto para el servidor que valida si un numero es telcel
     */
	public static int PTO_SRV_EXT_DATOS_TEL = 60007;
	
	
	/**
     * Constante para almacenar el Mapa de mapListaValores 
     */
    public static HashMap<String, String> mapListaValores = new HashMap<String, String>();
    
    /**
     * Constante para almacenar el Mapa de Perfiles
     */
    public static HashMap<String, String> mapListaPerfiles = new HashMap<String, String>();
    
    /**
     * Constante para el tipo de env�o a CSA 
     */
    public static String TIPO_ENVIO_CSA = "ENVIO_A_CSA";
    
    /**
     * Constante para el tipo de env�o TIPO_ENVIO_ALMACEN = "ENVIO_A_ALMACEN" 
     */
    public static String TIPO_ENVIO_ALMACEN = "ENVIO_A_ALMACEN";
    
    /**
     * Constante para el tipo de env�o TIPO_ENVIO_PROVEEDOR = "ENVIO_A_PROVEEDOR" 
     */
    public static String TIPO_ENVIO_PROVEEDOR = "ENVIO_A_PROVEEDOR";
    
    /**
     * Constante para el tipo de env�o TIPO_ENVIO_PROVEEDOR_ACC = "ENVIO_A_PROVEEDOR_ACC" 
     */
    public static String TIPO_ENVIO_PROVEEDOR_ACC = "ENVIO_A_PROVEEDOR_ACC";
    
    /**
     * Constante para el tipo de env�o a FOLIO_GENERICO 
     */
    public static String TIPO_DE_ENVIOS = "FOLIO_GENERICO";
        
    /**
     * Constante para el tipo de env�o a CSA de comentario 1
     */
    public static String ENVIO_CSA_COMENTARIO1 = "ENVIO1";

    /**
     * Constante para el tipo de env�o a CSA de comentario 2
     */
    public static String ENVIO_CSA_COMENTARIO2 = "ENVIO2";
    
    
    /**
     * Constante para el tipo de env�o TIPO_ENVIO_SIGADE = "ENVIO_SIGADE" 
     */
    public static String TIPO_ENVIO_SIGADE = "ENVIO_SIGADE";
    /*********************************************************************************************/
    
    
	/**
	 * Identificador de la regi&oacute;n correspondiente al ambiente corporativo.
	 */
	private static final int REGION_CORPORATIVO = 0;

	/**
	 * Identificador de la regi&oacute;n considerada como desarrollo.
	 */
	private final int REGION_DESARROLLO = -1;

	/**
	 * Identificador correspondiente a la primera regi&oacute;n (la 1)
	 */
	public static final int REGION_INICIAL = 1;

	/**
	 * Identificador correspondiente a la &uacute;ltima regi&oacute;n (la 9)
	 */
	public static final int REGION_FINAL = 9;
	
	/**
	 * La fecha en que SAP no tiene precios, utilizada para generar precios manuales
	 */
	public static Date FECHA_ANTIGUA = new Date();

	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n las fotos.
	 */
	public static String RUTA_HTTP_FOTOS;
	
	/**
	 * Indicador del nivel de logger configurado para la aplicaci&oacute;n. Los
	 * valores posibles son: 0 para DEBUG, 1 para INFO, 2 para WARN, 
	 * 3 para ERROR y 4 para FATAL.
	 */
	public static int NIVEL_DE_DEBUG;
	
	/**
	 * Indicador del nivel de logger configurado para la aplicaci&oacute;n en WAS85. Los
	 * valores posibles son: 0 para DEBUG, 1 para INFO, 2 para WARN, 
	 * 3 para ERROR y 4 para FATAL.
	 */
	public static int NIVEL_DE_DEBUG_WAS85=-1;

	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n los archivos 
	 * <code>JavaScript</code>
	 */
	public static String RUTA_HTTP_JS;

	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n los archivos 
	 * de hoja de estilo.
	 */
	public static String RUTA_HTTP_ESTILOS;

	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n los archivos 
	 * <code>HTML</code>.
	 */
	public static String RUTA_HTTP_HTML;
	
	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n la 
	 * documentaci&oacute;n (manuales, tutoriales, etc.)
	 */ 
	public static String RUTA_DOCS;
	
	/**
	 * Ruta del contenedor HTTP donde se ubica el sistema PAC y desde
	 * donde se debe acceder a Sertec
	 */ 
	public static String RUTA_HTTP_REFER_PAC = "";
	
	/**
	 * Ruta del contenedor HTTP donde se ubica el sistema PAC y desde
	 * donde se debe acceder a Sertec
	 */
	public static String PUERTO_HTTP_REFER_PAC = "";
	
	/**
	 * Correo electr&oacute;nico del administrador.
	 */
	public static String ADMON_EMAIL;
	
	/**
	 * Texto del mensaje del error
	 */
	public static String TEXT_ERROR;
	
	/**
	 * RFC de RadioMovil DIPSA. Default para ingreso de clientes nuevos.
	 */
	public static String RFC_RADIOMOVIL_DIPSA;

	/**
	 * Ruta del WebServices de Circulo Azul
	 */
	public static String URL_WS_CAZUL;
	
	/**
	 * Ruta del WebServices de Circulo Azul
	 */
	public static String URL_MENSAJE_USUARIO;
	
	/**
	 * Ruta del WebServices de Circulo Azul
	 */
	public static boolean BND_VAL_CANDADOS;
	
	/**
	 * Ruta del WebServices de Circulo Azul
	 */
	public static String FREEMARKER_CONF;
	
	
	/**
	 * Ambiente MQSeries datos cliente.
	 */
	public static String AM_MQ_DTS_CTE;

	/**
	 * Ambiente MQSeries consultas de la linea pospago.
	 */
	public static String AM_MQ_CON_LIN_POS;

	/**
	 * Ambiente MQSeries consultas de la linea prepago GSM.
	 */
	public static String AM_MQ_CON_LIN_PRE_GSM;

	/**
	 * Ambiente MQSeries consultas de la linea prepago TDMA.
	 */
	public static String AM_MQ_CON_LIN_PRE_TDMA;

	/**
	 * Ambiente MQSeries switch prepago TDMA.
	 */
	public static String AM_MQ_SW_PRE_TDMA;
	
	/**
	 * Ambiente MQSeries switch consulta prepago TDMA.
	 */
	public static String AM_MQ_SW_CON_PRE_TDMA;

	/**
	 * Ambiente MQSeries switch IMEI prepago.
	 */
	public static String AM_MQ_SW_IMEI_PRE_GSM;

	/**
	 * Ambiente MQSeries switch ICCID prepago.
	 */
	public static String AM_MQ_SW_ICCID_PRE_GSM;
	
	/**
	 * Identificador del ambiente al cual se conectar&aacute; con el sistema SAP.
	 */
	public static String ID_AMBIENTE_SAP;
	
	/**
	 * Server para el ambiente para la consulta de subsidy lock.
	 */
	public static String SUBSIDY_SERVER;

	/**
	 * Servlet para el ambiente para la consulta de subsidy lock.
	 */
	public static String SUBSIDY_SERVLET;
	
	/**
	 * Direcci�n a la que hay que redireccionar. Si tiene NO_REDIRECT como valor entonces no debe redireccionar
	 */
	public static String IP_REDIRECT="NO_REDIRECT";
	
	/**
	 * Direcci�n a la que hay que redireccionar para la direcci�n de 
	 */
	public static String URL_INTRANET_SERVCLIENTES="NO_REDIRECT";
	
	/**
	 * Puerto del Application Server *para recarga de configuraci&oacute;n 
	 * por default. 
	 */
	public static String PUERTO_DEFAULT_WAS;
	
	/**
	 * Determina cual sera el servicio que se usara para la generaci�n de las facturas SAP.
	 * Se tiene v�a JCO o JCAPS.
	 */
	public static String SERVICIO_SAP_GENERAR_FACTURA;
	
	/**
	 * Valor del action para la invocaci�n del Web Service en BPM de GenerarFactura.
	 */
	public static String WS_BPM_GENERAFACTURA_ACTION;
	
	/**
	 * Valor del end point para la invocaci�n del Web Service en BPM de GenerarFactura.
	 */
	public static String WS_BPM_GENERAFACTURA_ENDPOINT;
	
	/**
	 * Valor del end point para la invocaci�n del Web Service en Scheduler.
	 */
	public static String WS_SCHEDULER_ENDPOINT;

	/**
	 * Dias de conciliacion SAP
	 */
	public static int DIAS_CONCILIACION_SAP;

	/**
	 * URL para la contingencia automatica
	 */
	public static String URL_CONTINGENCIA;

	/**
	 * Usuario para el servicio de Scheduler
	 */
	public static String WS_USER_ECAC;
	/**
	 * Password para el servicio de Scheduler
	 */
	public static String WS_PASSWORD_ECAC;
	
	/**
	 * Anticipaci�n minima de programaci�n para una contingencia en minutos
	 */
	public static int ANTICIPACION_CONTINGENCIA;

    /**
	 * Duracion minima de una contingencia en minutos
	 */
	public static int DURACION_MIN_CONTINGENCIA;

    /**
	 * Duracion en milisegundos para la recarga de la bandeja de prestamos
	 */
	public static int RECARGA_BANDEJA_PRESTAMOS;

    /**
	 * Duracion en milisegundos para la recarga de la bandeja de prestamos del administrador
	 */
	public static int RECARGA_BANDEJA_PRESTAMOS_ADM;

	/**
	 * Oficina de venta para conexion con SAP.
	 */
	public static String OFNA_PARA_CONEXION_SAP;

	/**
	 * Mapa con los ip's validas para la invocacion del WS de consulta serie sap.
	 */
	public static Map<String, String> IPS_REMOTAS_VALIDAS = new TreeMap<String, String>();

	/**
	 * Condicion de pago por default.
	 */
	public static String CONDICION_DE_PAGO_DEFAULT;

	/**
	 * Identificador de Rotaci�n EN LINEA.
	 */
	public static String ROTACION_EN_LINEA;
	
	/**
	 * URL para la reimpresion de facturas.
	 */
	public static String URL_REIMPRESION_FACTURA;
	
	/**
	 * Ruta del contenedor HTTP donde se almacenar&aacute;n los archivos 
	 * de sonido
	 */
	public static String RUTA_HTTP_SOUND;

	/**
	 * Usuario para la utilizacion del WS de IOH
	 */
	public static String END_POINT_IOH_CONSULTAS_USER;
	/**
	 * Pasword para la utilizacion del WS de IOH
	 */
	public static String END_POINT_IOH_CONSULTAS_PASS;
	/**
	 * End point para la utilizacion del WS de IOH
	 */
	public static String END_POINT_IOH_CONSULTAS;
	/**
	 * Prefijo de invocacion del servicioo de IOH
	 */
	public static String PREFIJO_INVOCACION_IOH;
	/**
	 * End point para la utilizacion del WS de Perfiles
	 */
	public static String END_POINT_PERFILES;
	
	/**
	 * Mapa con los esquemas de la base de datos.
	 */
	public static Map<String, String> ESQUEMAS = new TreeMap<String, String>();
	
	/**
	 * Server y puerto de Java MQ para el env�o de mensajeria JMS.
	 */
	public static String JMS_SERVER_PUERTO;
	
	/**
	 * Queue de entrada para Java MQ para el env�o de mensajeria JMS
	 * del proceso de facturaci�n SAP.
	 */
	public static String JMS_QUEUE_IN_FACTURACION_SAP;
	
	/**
	 * Queue de salida para Java MQ para el env�o de mensajeria JMS
	 * del proceso de facturaci�n SAP.
	 */
	public static String JMS_QUEUE_OUT_FACTURACION_SAP;
	
	/**
	 * Queue de contingencia para Java MQ para el env�o de mensajeria JMS
	 * del proceso de facturaci�n SAP.
	 */
	public static String JMS_QUEUE_CONTINGECIA_SAP;
	
	/**
	 * Queue de cancelacion de solicitud para Java MQ para el env�o de mensajeria JMS
	 * del proceso de facturaci�n SAP.
	 */
	public static String JMS_QUEUE_CANCEL_SOLICITUD_SAP;

	/**
	 * Tel�fono del administrador, que puede ser usado para el env�o de SMS.
	 */
	public static String ADMON_TELEFONO;
	
	/**
	 * N�mero de d�as de vigencia para folios e-cac del tipo Contrataci�n/redenci�n.
	 */
	public static int VIGENCIA_CONTRATACION;
	
	/**
	 * N�mero de d�as de vigencia para folios e-cac del tipo Cambio de equipo / Garant�a.
	 */
	public static int VIGENCIA_GARANTIA;

	/**
	 * N�mero de d�as de vigencia para folios e-cac del tipo Ventas postpago.
	 */
	public static int VIGENCIA_POSTPAGO;

	/**
	 * Hora maxima en la que es posible realizar la actualizacion de bandeja, para de estar forma
	 * evitar que se constatemente actualizando la bandeja, aun cuando ya no sean horarios productivos.
	 * El formato debe ser hhmm
	 */
	public static long HORA_MAXIMA_ACTUALIZA_BANDEJA;

	/**
	 * Hora minima en la que es posible realizar la actualizacion de bandeja, para de estar forma
	 * evitar que se constatemente actualizando la bandeja, aun cuando ya no sean horarios productivos.
	 * El formato debe ser hhmm
	 */
	public static long HORA_MINIMA_ACTUALIZA_BANDEJA;
	
	/**
	 * Tiempo maximo de esperapara respuesta del web service de prepago
	 * en millisegundos	  
	 */
	public static int TIMEOUT_WS_PREPAGO = 10000;
	
	/**
	 * clave de la marca HTC QUE ES LA QUE ESTA INCLUIDA EN EL PROGRAMA  
	 */
	public static String MARCA_PROGRAMAHTC = "";
	/**
	 * clave de la marca HTC QUE ES LA QUE ESTA INCLUIDA EN EL PROGRAMA  
	 */
	public static String MODELO_PROGRAMAHTC = "";
	
	public static String SEND_BY_SIAP = ""; 
	
	public static String END_P_SIAP = "";
	
	public static String USUARIO_SIAP = "";
	
	public static String PASS_SIAP = "";
	
	/**
     * Send By CA
     */
    public static String SEND_BY_CA = "";
    
    /**
     * Usuario CA
     */
    public static String USUARIO_CA = "";
    
    /**
     * Fuerza de Ventas CA
     */
    public static String FZA_VENTAS_CA = "";
    /**
     * Variable para el end point de CA para consulta de marca modelo M2K
     */
    public static String END_P_CA = "";
    
    /**
     * Variable para el end point de CA para consulta de marca modelo M2K
     */
    public static String END_P_M2K = "";
    
    /**
     * Bandera CA
     */
    public static String BANDERA_M2K = "";
    
    /**
     * Send By CA
     */
    public static String SEND_BY_M2K = "";
    
    /**
     * Usuario CA
     */
    public static String USUARIO_M2K = "";
    
    /**
     * Fuerza de Ventas CA
     */
    public static String FZA_VENTAS_M2K = "";
    
    /**
     * Client Id BES
     */
    
    public static String CLIENT_ID_BES = "";
    
    
    /**
     * Send By BES Cambio IMEI
     */
    public static String SEND_BY_BES_CI = "";
    
    /**
     * End Point BES Cambio Imei
     */
    public static String END_POINT_BES_CI = "";
    
    /**
     * Identificador Sistema BD Imei
     */
    public static String SYS_BD_IMEI = "";
    
    /**
     * SendBy Seguro Celular 
     */
    public static String SEND_BY_SWR = "";
    
    /**
     * End Point Seguro Celular 
     */
    public static String END_POINT_SWR = "";
    
    /**
     * SendBy Seguro Celular 
     */
    public static String SEND_BY_BES_SC = "";
    
    /**
     * End Point Seguro Celular 
     */
    public static String END_POINT_BES_SC = "";
    
    /**
     * SendBy DSAF
     */
    public static String SEND_BY_DSAF = "";
    
    /**
     * Url DSAF
     */
    public static String URL_DSAF = "";
	
	/**
	 * TEXTO HTC QUE ES LA QUE ESTA INCLUIDA EN EL PROGRAMA  
	 */
	public static String LEGAL_PROGRAMAHTC = "";
	private static final Logger log=LogManager.getLogger(Settings.class);
	
	static {
		log.info("### Inicia carga de settings de la aplicacion...");
		load();
		log.info("### Termina carga de settings de la aplicacion...");
	}
	
	
	public static void loadSchemas()
	{
	    String esquema = "ECAC0";
	    for(int i = 1; i <= 9; i++){
		    ESQUEMAS.put("0"+i,esquema+i);
	    }    
	}

	/**
	 * Realiza la carga de las propiedades b&aacute;sicas de la 
	 * aplicaci&oacute;n en las variables est&aacute;ticas de este objeto.
	 */
	public static void load() {
		Connection con = null;
		try{
			try {
				con = Conexion.getConnectionSertec();
			} catch (Exception e1) {
				log.error("Ocurrio un error al obtener la conexion a BD: "+e1.getMessage(), e1);				
			}
			log.info("Conexion: " + con);
			loadDBSertec(con);
			//loadDBPerfiles(con);
			//loadDBData(con);
			//loadSchemas();
		}catch (Exception e){
			log.error("Ocurrio un error durante la carga de settings: "+e.getMessage(), e);			
		}
		finally{
			try {
				if (con != null){con.close();}
			} catch (SQLException e) {
				log.error("Ocurrio un error al intentar cerra la conexion de DB: "+e.getMessage(), e);
			}
		}
		
		loadLoggerLevel(); //Sin bronca

	}

	private static void loadLoggerLevel() {
		//			Establece el nivel de depuraci�n para el logger
		//			a partir de lo guardado en el setting
		//			debug 0, info 1, warn 2, error 3, fatal 4
		Level nivel = null;
		switch (NIVEL_DE_DEBUG) {
			case 0 :
				nivel = Level.DEBUG;
				break;
			case 1 :
				nivel = Level.INFO;
				break;
			case 2 :
				nivel = Level.WARN;
				break;
			case 3 :
				nivel = Level.ERROR;
				break;
			case 4 :
				nivel = Level.FATAL;
				break;
		}
		/** MSC Se agrega la conf de log para 8.5 si esta es -1 deja la
		 * conf. normal si es diferente la setea para was 8.5
		 */
		if(NIVEL_DE_DEBUG_WAS85>=0){
			log.info("### Seta valor de Log para WAS8.5 :"+NIVEL_DE_DEBUG_WAS85);
			switch (NIVEL_DE_DEBUG_WAS85) {
			case 0 :
				nivel = Level.DEBUG;
				break;
			case 1 :
				nivel = Level.INFO;
				break;
			case 2 :
				nivel = Level.WARN;
				break;
			case 3 :
				nivel = Level.ERROR;
				break;
			case 4 :
				nivel = Level.FATAL;
				break;
			}
		}
		log.info("### Nivel de Log que se va a setear: "+nivel);
		Configurator.setRootLevel(nivel);	
	}

	public static void loadDBData(Connection con) {
		try {
			// carga del usuario de generacion de prestamo durante la cancelacion
			
			log.debug(
				"la ip del datasource es:" + con.getMetaData().getURL());

			PreparedStatement ps = con.prepareStatement("select * from SETTING where TRIM(LLAVE)=TRIM(?)");
			
			ps.setString(1, "RUTA_HTTP_FOTOS");
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				RUTA_HTTP_FOTOS = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "RUTA_HTTP_JS");
			rs = ps.executeQuery();
			if (rs.next()) {
				RUTA_HTTP_JS = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "IP_REDIRECT");
			rs = ps.executeQuery();
			if (rs.next()) {
				IP_REDIRECT = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "URL_INTRANET_SERVCLIENTES");
			rs = ps.executeQuery();
			if (rs.next()) {
				URL_INTRANET_SERVCLIENTES = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "RUTA_HTTP_ESTILOS");
			rs = ps.executeQuery();
			if (rs.next()) {
				RUTA_HTTP_ESTILOS = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "RUTA_DOCS");
			rs = ps.executeQuery();
			if (rs.next()) {
				RUTA_DOCS = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "RUTA_HTTP_HTML");
			rs = ps.executeQuery();
			if (rs.next()) {
				RUTA_HTTP_HTML = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "NIVEL_DE_DEBUG");
			rs = ps.executeQuery();
			if (rs.next()) {
				NIVEL_DE_DEBUG = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "NIVEL_DE_DEBUG_WAS85");
			rs = ps.executeQuery();
			if (rs.next()) {
				NIVEL_DE_DEBUG_WAS85 = rs.getInt("VALOR");
			}
			
			if (rs != null) rs.close();
			ps.setString(1, "MARCA_PROGRAMAHTC");
			rs = ps.executeQuery();
			if (rs.next()) {
				MARCA_PROGRAMAHTC = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			ps.setString(1, "LEGAL_PROGRAMAHTC");
			rs = ps.executeQuery();
			if (rs.next()) {
				LEGAL_PROGRAMAHTC = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			if (rs != null) rs.close();
			ps.setString(1, "MODELO_PROGRAMAHTC");
			rs = ps.executeQuery();
			if (rs.next()) {
				MODELO_PROGRAMAHTC = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			ps.setString(1, "AM_MQ_DTS_CTE");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_DTS_CTE = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_CON_LIN_POS");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_CON_LIN_POS = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_CON_LIN_PRE_GSM");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_CON_LIN_PRE_GSM = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_CON_LIN_PRE_TDMA");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_CON_LIN_PRE_TDMA = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_SW_PRE_TDMA");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_SW_PRE_TDMA = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "AM_MQ_SW_CON_PRE_TDMA");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_SW_CON_PRE_TDMA = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_SW_IMEI_PRE_GSM");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_SW_IMEI_PRE_GSM = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "AM_MQ_SW_ICCID_PRE_GSM");
			rs = ps.executeQuery();
			if (rs.next()) {
				AM_MQ_SW_ICCID_PRE_GSM = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "URL_WS_CAZUL");
			rs = ps.executeQuery();
			if (rs.next()) {
				URL_WS_CAZUL = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
						
			ps.setString(1, "RFC_RADIOMOVIL_DIPSA");
			rs = ps.executeQuery();
			if (rs.next()) {
				RFC_RADIOMOVIL_DIPSA = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "ID_AMBIENTE_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
				ID_AMBIENTE_SAP = rs.getString("VALOR").trim();
			}			
			if (rs != null) rs.close();
						
			ps.setString(1, "ADMON_EMAIL");
			rs = ps.executeQuery();
			if (rs.next()) {
				ADMON_EMAIL = rs.getString("VALOR").trim();
			}			
			if (rs != null) rs.close();
			
			ps.setString(1, "TEXT_ERROR");
			rs = ps.executeQuery();
			if (rs.next()) {
				TEXT_ERROR = rs.getString("VALOR").trim();
			}			
			if (rs != null) rs.close();
		
			ps.setString(1, "SUBSIDY_SERVER");
			rs = ps.executeQuery();
			if (rs.next()) {
				SUBSIDY_SERVER = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
		
			ps.setString(1, "SUBSIDY_SERVLET");
			rs = ps.executeQuery();
			if (rs.next()) {
				SUBSIDY_SERVLET = rs.getString("VALOR").trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "PUERTO_DEFAULT_WAS");
			rs = ps.executeQuery();
			if (rs.next()) {
			    PUERTO_DEFAULT_WAS = StringUtils.defaultString(rs.getString("VALOR"), "9080").trim();
			}
			if (rs != null) rs.close();

			ps.setString(1, "SERVICIO_SAP_GENERAR_FACTURA");
			rs = ps.executeQuery();
			if (rs.next()) {
				SERVICIO_SAP_GENERAR_FACTURA = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "WS_BPM_GENERAFACTURA_ACTION");
			rs = ps.executeQuery();
			if (rs.next()) {
				WS_BPM_GENERAFACTURA_ACTION = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();

			ps.setString(1, "WS_BPM_GENERAFACTURA_ENDPOINT");
			rs = null;
			if (rs.next()) {
				WS_BPM_GENERAFACTURA_ENDPOINT = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();

			ps.setString(1, "WS_SCHEDULER_ENDPOINT");
			rs = null;
			if (rs.next()) {
			    WS_SCHEDULER_ENDPOINT = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();
			log.debug(
					"WS_SCHEDULER_ENDPOINT:" + WS_SCHEDULER_ENDPOINT);

			ps.setString(1, "DIAS_CONCILIACION_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
			    DIAS_CONCILIACION_SAP = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			log.debug(
					"DIAS_CONCILIACION_SAP:" + DIAS_CONCILIACION_SAP);

			ps.setString(1, "URL_CONTINGENCIA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    URL_CONTINGENCIA = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "WS_USER_ECAC");
			rs = ps.executeQuery();
			if (rs.next()) {
			    WS_USER_ECAC = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "WS_PASSWORD_ECAC");
			rs = null;
			if (rs.next()) {
			    WS_PASSWORD_ECAC = StringUtils.defaultString(rs.getString("VALOR")).trim();
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "ANTICIPACION_CONTINGENCIA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    ANTICIPACION_CONTINGENCIA = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "DURACION_MIN_CONTINGENCIA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    DURACION_MIN_CONTINGENCIA = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "RECARGA_BANDEJA_PRESTAMOS");
			rs = ps.executeQuery();
			if (rs.next()) {
			    RECARGA_BANDEJA_PRESTAMOS = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "RECARGA_BANDEJA_PRESTAMOS_ADM");
			rs = ps.executeQuery();
			if (rs.next()) {
			    RECARGA_BANDEJA_PRESTAMOS_ADM = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "OFNA_PARA_CONEXION_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
			    OFNA_PARA_CONEXION_SAP = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "CONDICION_DE_PAGO_DEFAULT");
			rs = ps.executeQuery();
			if (rs.next()) {
			    CONDICION_DE_PAGO_DEFAULT = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "ROTACION_EN_LINEA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    ROTACION_EN_LINEA = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "URL_REIMPRESION_FACTURA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    URL_REIMPRESION_FACTURA = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "RUTA_HTTP_SOUND");
			rs = ps.executeQuery();
			if (rs.next()) {
			    RUTA_HTTP_SOUND = rs.getString("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "JMS_SERVER_PUERTO");
			rs = ps.executeQuery();
			if (rs.next()) {
				JMS_SERVER_PUERTO = rs.getString("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "JMS_QUEUE_IN_FACTURACION_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
				JMS_QUEUE_IN_FACTURACION_SAP = rs.getString("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "JMS_QUEUE_OUT_FACTURACION_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
				JMS_QUEUE_OUT_FACTURACION_SAP = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "JMS_QUEUE_CONTINGECIA_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
				JMS_QUEUE_CONTINGECIA_SAP = rs.getString("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "JMS_QUEUE_CANCEL_SOLICITUD_SAP");
			rs = ps.executeQuery();
			if (rs.next()) {
				JMS_QUEUE_CANCEL_SOLICITUD_SAP = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "ADMON_TELEFONO");
			rs = ps.executeQuery();
			if (rs.next()) {
				ADMON_TELEFONO = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "END_POINT_IOH_CONSULTAS_USER");
			rs = ps.executeQuery();
			if (rs.next()) {
			    END_POINT_IOH_CONSULTAS_USER = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "END_POINT_IOH_CONSULTAS_PASS");
			rs = ps.executeQuery();
			if (rs.next()) {
			    END_POINT_IOH_CONSULTAS_PASS = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "END_POINT_IOH_CONSULTAS");
			rs = ps.executeQuery();
			if (rs.next()) {
			    END_POINT_IOH_CONSULTAS = rs.getString("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "PREFIJO_INVOCACION_IOH");
			rs = ps.executeQuery();
			if (rs.next()) {
			    PREFIJO_INVOCACION_IOH = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "END_POINT_PERFILES");
			rs = ps.executeQuery();	
			if (rs.next()) {
			    END_POINT_PERFILES = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "VIGENCIA_CONTRATACION");
			rs = ps.executeQuery();
			if (rs.next()) {
			    VIGENCIA_CONTRATACION = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "VIGENCIA_GARANTIA");
			rs = ps.executeQuery();
			if (rs.next()) {
			    VIGENCIA_GARANTIA = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "VIGENCIA_POSTPAGO");
			rs = ps.executeQuery();
			if (rs.next()) {
			    VIGENCIA_POSTPAGO = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "HORA_MAXIMA_ACTUALIZA_BANDEJA");
			rs = ps.executeQuery();
			if (rs.next()) {
				HORA_MAXIMA_ACTUALIZA_BANDEJA = rs.getLong("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "HORA_MINIMA_ACTUALIZA_BANDEJA");
			rs = ps.executeQuery();
			if (rs.next()) {
				HORA_MINIMA_ACTUALIZA_BANDEJA = rs.getLong("VALOR");
			}
			if (rs != null) rs.close();

			ps.setString(1, "TIMEOUT_WS_PREPAGO");
			rs = ps.executeQuery();
			if (rs.next()) {
				TIMEOUT_WS_PREPAGO = rs.getInt("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "URL_MENSAJE_USUARIO");
			rs = ps.executeQuery();
			if (rs.next()) {
				URL_MENSAJE_USUARIO = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			//MSC
			ps.setString(1, "FREEMARKER_CONF");
			rs = ps.executeQuery();
			if (rs.next()) {
				FREEMARKER_CONF = rs.getString("VALOR");
			}
			if (rs != null) rs.close();
			
			ps.setString(1, "BND_VAL_CANDADOS");
			rs = ps.executeQuery();
			if (rs.next()) {
				BND_VAL_CANDADOS = Boolean.parseBoolean(rs.getString("VALOR"));
			}
			if (rs != null) rs.close();
			
			ps.close();
					
		} catch (SQLException esql) {
			log.error(
				"error al obtener los settings", esql);
		}
	}

    //METODO DE LISTA VALORES EN SETTINGS
    public static void loadDBSertec(Connection conSertec) {
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            ps = conSertec.prepareStatement("select * from LISTAVALORES WHERE ACTIVO = ?");
            
            ps.setString(1, "1");
            rs = ps.executeQuery();
            HashMap<String, String> mapListaValoresLocal = new HashMap<String, String>();
            while (rs.next()) {     
            	mapListaValores.put(rs.getString(1) + "|" + rs.getString(2), rs.getString(3));
                mapListaValoresLocal.put(rs.getString(2), rs.getString(3));
            }               
            WS_PERFILES = (String) mapListaValoresLocal.get("WS_PERFILES");
            WS_PREPAGO_TDMA = (String) mapListaValoresLocal.get("WS_PREPAGO_TDMA");
            WS_PREPAGO_GSM = (String) mapListaValoresLocal.get("WS_PREPAGO_GSM");
            WS_PREPAGO_GSM_ADIC = (String) mapListaValoresLocal.get("WS_PREPAGO_GSM_ADIC");
            WS_MOBILE = (String) mapListaValoresLocal.get("WS_MOBILE");
            WS_ACT_M2K = (String) mapListaValoresLocal.get("WS_ACT_M2K");
            WS_ACT_GSM_HIST = (String) mapListaValoresLocal.get("WS_ACT_GSM_HIST");
            WS_ACT_TDMA_HIST2 = (String) mapListaValoresLocal.get("WS_ACT_TDMA_HIST2");
            WS_PRODUCTO_8 = (String) mapListaValoresLocal.get("WS_PRODUCTO_8");
            WS_FACTURACION_ECAC = (String) mapListaValoresLocal.get("WS_FACTURACION_ECAC");
            PRODUCTO_8_CACS = (String) mapListaValoresLocal.get("PRODUCTO_8_CACS");
            RUTA_HTTP_REFER_PAC = (String) mapListaValoresLocal.get("RUTA_HTTP_REFER_PAC");
            PUERTO_HTTP_REFER_PAC = (String) mapListaValoresLocal.get("PUERTO_HTTP_REFER_PAC");
            WS_CONSULTAICCIDIMEI = (String) mapListaValoresLocal.get("WS_CONSULTAICCIDIMEI");
            WS_MDOSK = (String) mapListaValoresLocal.get("WS_MDOSK");
            WS_CIRCULO_IMEI = (String) mapListaValoresLocal.get("WS_CIRCULO_IMEI");
            TRAMAMDOSKUNO = (String) mapListaValoresLocal.get("TRAMAMDOSKUNO"); 
            TRAMAMDOSKDOS = (String) mapListaValoresLocal.get("TRAMAMDOSKDOS"); 
            TRAMAMDOSKTRES = (String) mapListaValoresLocal.get("TRAMAMDOSKTRES"); 
            TRAMAMDOSKFIN = (String) mapListaValoresLocal.get("TRAMAMDOSKFIN"); 
            WS_HISTORICO_IMEI = (String) mapListaValoresLocal.get("WS_HISTORICO_IMEI");
            PROVEEDORES_GARANTIA_SIANTEL = (String) mapListaValoresLocal.get("PROVEEDORES_GARANTIA_SIANTEL");
            OFICINAS_SIN_MOV969 = (String) mapListaValoresLocal.get("OFICINAS_SIN_MOV969");
        	SMPPMENSAJES = (String) mapListaValoresLocal.get("SMPPMENSAJES");
        	APLICA_PROFECO = (String) mapListaValoresLocal.get("APLICA_PROFECO");
        	NO_APLICA_PROFECO = (String) mapListaValoresLocal.get("NO_APLICA_PROFECO");
        	IP_SRV_SMSS = (String) mapListaValoresLocal.get("IP_SRV_SMSS");
        	PTO_SRV_SMSS = Integer.parseInt(mapListaValoresLocal.get("PTO_SRV_SMSS"));
        	IP_SRV_ESTELCEL = (String) mapListaValoresLocal.get("IP_SRV_ESTELCEL");
        	PTO_SRV_ESTELCEL = Integer.parseInt(mapListaValoresLocal.get("PTO_SRV_ESTELCEL"));
        	IP_SRV_EXT_DATOS_TEL = (String) mapListaValoresLocal.get("IP_SRV_EXT_DATOS_TEL");
        	PTO_SRV_EXT_DATOS_TEL = Integer.parseInt(mapListaValoresLocal.get("PTO_SRV_EXT_DATOS_TEL"));
        	MAP_TIPOCLIENTE_POS = (String)(mapListaValoresLocal.get("MAP_TIPOCLIENTE_POS"));
        	MAP_TIPOCLIENTE_POS_COD = (String)(mapListaValoresLocal.get("MAP_TIPOCLIENTE_POS_COD"));
        	MAP_TIPOCLIENTE_PRE_COD = (String)(mapListaValoresLocal.get("MAP_TIPOCLIENTE_PRE_COD"));
        	MAP_TIPOCLIENTE_PREAL_COD = (String)(mapListaValoresLocal.get("MAP_TIPOCLIENTE_PREAL_COD"));
        	TIMEOUT_SRV_EXT_DATOS_TEL = Integer.parseInt(mapListaValoresLocal.get("TIMEOUT_SRV_EXT_DATOS_TEL"));
        	CONTINGENCIA_SAP = (String) mapListaValoresLocal.get("CONTINGENCIA_SAP");
        	CONTINGENCIA_M2K = (String) mapListaValoresLocal.get("CONTINGENCIA_M2K"); 
        	CONTINGENCIA_CIRCULO = (String) mapListaValoresLocal.get("CONTINGENCIA_CIRCULO"); 
        	DESACTIVA_SAP = (String) mapListaValoresLocal.get("DESACTIVA_SAP");
            CONTINGENCIA_SAP_MENSAJE = (String) mapListaValoresLocal.get("CONTINGENCIA_SAP_MENSAJE");
            MARCA_SIN_PERMISO = (String) mapListaValoresLocal.get("MARCA_SIN_PERMISO");
            TO_WS_CONSULTAICCIDIMEI = Integer.parseInt(mapListaValoresLocal.get("TO_WS_CONSULTAICCIDIMEI"));
            TO_END_POINT_PERFILES = Integer.parseInt(mapListaValoresLocal.get("TO_END_POINT_PERFILES"));
            TO_WS_PREPAGO_GSM = Integer.parseInt(mapListaValoresLocal.get("TO_WS_PREPAGO_GSM"));
            TO_WS_PREPAGO_GSM_ADIC = Integer.parseInt(mapListaValoresLocal.get("TO_WS_PREPAGO_GSM_ADIC"));
            TO_WS_ACT_GSM_HIST = Integer.parseInt(mapListaValoresLocal.get("TO_WS_ACT_GSM_HIST"));
        	REGION_9 = (String) mapListaValoresLocal.get("REGION_9");
         	DIAS_NOKIA = Integer.parseInt(mapListaValoresLocal.get("DIAS_NOKIA"));
            DIAS_REGION9 = Integer.parseInt(mapListaValoresLocal.get("DIAS_REGION9"));
            TO_WS_MOBILE = Integer.parseInt(mapListaValoresLocal.get("TO_WS_MOBILE"));
            TO_WS_ACT_M2K = Integer.parseInt(mapListaValoresLocal.get("TO_WS_ACT_M2K"));
            TO_URL_WS_CAZUL = Integer.parseInt(mapListaValoresLocal.get("TO_URL_WS_CAZUL"));
            TO_WS_PRODUCTO_8 = Integer.parseInt(mapListaValoresLocal.get("TO_WS_PRODUCTO_8"));
            TO_WS_FACTURACION_ECAC = Integer.parseInt(mapListaValoresLocal.get("TO_WS_FACTURACION_ECAC"));
            LIMITE_DIAS_FOLIOS = Integer.parseInt(mapListaValoresLocal.get("LIMITE_DIAS_FOLIOS"));
            LIMITE_DIAS_TODOS = Integer.parseInt(mapListaValoresLocal.get("LIMITE_DIAS_TODOS"));
            TIMEOUT_QUERIES = Integer.parseInt(mapListaValoresLocal.get("TIMEOUT_QUERIES"));
            TIMEOUT_QUERIES_ALMACEN = Integer.parseInt(mapListaValoresLocal.get("TIMEOUT_QUERIES_ALMACEN"));
            OFICINAS_SIN_FACT_ECAC = (String) mapListaValoresLocal.get("OFICINAS_SIN_FACT_ECAC");
            DIAS_GARANTIA_ACC = Integer.parseInt(mapListaValoresLocal.get("DIAS_GARANTIA_ACC"));
            CVEMARCASONY = (String) mapListaValoresLocal.get("CVEMARCASONY");
            CVEMARCASONYERIC = (String) mapListaValoresLocal.get("CVEMARCASONYERIC");
            NEW_CONTINGENCIA_SAP = (String) mapListaValoresLocal.get("NEW_CONTINGENCIA_SAP");
            POOLSAP_POR_OFICINA = (String) mapListaValoresLocal.get("POOLSAP_POR_OFICINA");
            ACTIVA_FECHAACTIVACION = (String) mapListaValoresLocal.get("ACTIVA_FECHAACTIVACION");
            CONNECTIONTIMEOUT_SAP = Integer.parseInt(mapListaValoresLocal.get("CONNECTIONTIMEOUT_SAP"));
            MAXWAITTIME_SAP = Integer.parseInt(mapListaValoresLocal.get("MAXWAITTIME_SAP"));
            TIMEOUTCHECKPERIOD_SAP = Integer.parseInt(mapListaValoresLocal.get("TIMEOUTCHECKPERIOD_SAP"));
            IDLETIMEOUT_SAP = (String) mapListaValoresLocal.get("IDLETIMEOUT_SAP");
            CONNECTIONSNUMBER_SAP = (String) mapListaValoresLocal.get("CONNECTIONSNUMBER_SAP");
            WS_PACSERVICE = (String) mapListaValoresLocal.get("WS_PACSERVICE");
            ACTIVA_DESVIO_QA = (String) mapListaValoresLocal.get("ACTIVA_DESVIO_QA");
            OFICINAS_DESVIADAS_QA = (String) mapListaValoresLocal.get("OFICINAS_DESVIADAS_QA");
            DIRECCION_QA = (String) mapListaValoresLocal.get("DIRECCION_QA");
            PASSWORD_PAC_QA = (String) mapListaValoresLocal.get("PASSWORD_PAC_QA");
            IPVALIDAS_SERTECWS = (String) mapListaValoresLocal.get("IPVALIDAS_SERTECWS");            
            IPVALIDAS_BBWS = (String) mapListaValoresLocal.get("IPVALIDAS_BBWS");
            IPVALIDAS_ASURION = (String) mapListaValoresLocal.get("IPVALIDAS_ASURION");
            ESTATUS_FOLIO_SMART = (String) mapListaValoresLocal.get("ESTATUS_FOLIO_SMART");     
            
            //### SIAP
            SEND_BY_SIAP = (String) mapListaValoresLocal.get("SEND_BY_SIAP");    
            END_P_SIAP = (String) mapListaValoresLocal.get("END_P_SIAP"); 
            USUARIO_SIAP = (String) mapListaValoresLocal.get("USUARIO_SIAP");    
            PASS_SIAP = (String) mapListaValoresLocal.get("PASS_SIAP");
            
            //CA
            SEND_BY_CA= (String) mapListaValoresLocal.get("SEND_BY_CA");
            USUARIO_CA= (String) mapListaValoresLocal.get("USUARIO_CA");
            FZA_VENTAS_CA= (String) mapListaValoresLocal.get("FZA_VENTAS_CA");
            END_P_CA= (String) mapListaValoresLocal.get("END_P_CA");
            
          //SERVICIO M2K CAMBIO DE EQUIPO
            END_P_M2K= (String) mapListaValoresLocal.get("END_P_M2K");
            SEND_BY_M2K= (String) mapListaValoresLocal.get("SEND_BY_M2K");
            USUARIO_M2K= (String) mapListaValoresLocal.get("USUARIO_M2K");
            FZA_VENTAS_M2K= (String) mapListaValoresLocal.get("FZA_VENTAS_M2K");
            BANDERA_M2K= (String) mapListaValoresLocal.get("BANDERA_M2K");
            
          //Datos generlaes BES 
            CLIENT_ID_BES= (String) mapListaValoresLocal.get("CLIENT_ID_BES");
            
            //Servicio BES Cambio IMEI            
            SEND_BY_BES_CI= (String) mapListaValoresLocal.get("SEND_BY_BES_CI");
            END_POINT_BES_CI= (String) mapListaValoresLocal.get("END_POINT_BES_CI");
            SYS_BD_IMEI= (String) mapListaValoresLocal.get("SYS_BD_IMEI");
            
            //Dsaf 
            
            SEND_BY_DSAF =(String) mapListaValoresLocal.get("SEND_BY_DSAF");
            URL_DSAF = (String) mapListaValoresLocal.get("URL_DSAF");
            
          //Seguro Celular  
            SEND_BY_BES_SC =(String) mapListaValoresLocal.get("SEND_BY_BES_SC");
            END_POINT_BES_SC = (String) mapListaValoresLocal.get("END_POINT_BES_SC");
            
            //Cambio IMEI nuevo a BES 
            SEND_BY_SWR =(String) mapListaValoresLocal.get("SEND_BY_SWR");
            END_POINT_SWR =(String) mapListaValoresLocal.get("END_POINT_SWR");
            
            
        } catch (SQLException esql) {
            log.error("error al obtener los Valores de los WS", esql);
        } finally {
        	try {
				if (rs != null) rs.close();
				ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
        }
    }
    
    public static void loadDBPerfiles(Connection conSertec) {
        ResultSet rs = null;
        PreparedStatement ps = null;
        try {
            ps = conSertec.prepareStatement("select ID_RELACION, PERFIL, CLAVE from RELACION_PERFILES");
            rs = ps.executeQuery();
            
            while (rs.next()) {
            	if(rs.getString("PERFIL").contains("DEFAULT |") 
            			|| rs.getInt("ID_RELACION")==4 || rs.getInt("ID_RELACION")==5 || rs.getInt("ID_RELACION")==6)
            		mapListaPerfiles.put(rs.getString("CLAVE"), rs.getString("PERFIL"));
            }               
        } catch (SQLException esql) {
            log.error("error al obtener los Valores de la tabla RELACION_PERFILES", esql);
        } finally {
        	try {
				if (rs != null) rs.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
        }
    }
    
	private static void loadNonDBData() {
		log.debug("ip_redirect"+IP_REDIRECT);
		try {
			FECHA_ANTIGUA= new SimpleDateFormat("dd/MM/yyyy").parse("01/09/1975");
		} catch (ParseException e) {
			log.debug("fecha Antigua fallo al parsear",e);
		}
		String resultado = null;
		Properties props = new Properties();

	}

	/**
	 * Constructor por default. No realiza la inicializaci&oacute;n de los
	 * campos de la clase.
	 */
	public Settings() {
	}

	/* (no Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return ReflectionToStringBuilder.reflectionToString(this);		
	}
	
	public static List getClusterIPs(Connection con){
	    String sIPs          = "";
	    List<String> ips     = new LinkedList<String>();
	    PreparedStatement ps = null;
	    ResultSet rs         = null;
	    String localIP       = "";
	    
	    try{
            InetAddress localhost = InetAddress.getLocalHost();
            log.debug("HostAddress:"+localhost.getHostAddress());
            localIP = "http://"+localhost.getHostAddress()+":"+PUERTO_DEFAULT_WAS;
        }catch(UnknownHostException uhe){
            log.debug("ERRORSOTE DE LOOKUP", uhe);
        }
        
	    try {
	        ps = con.prepareStatement("SELECT VALOR FROM setting " +
	            		"WHERE TRIM(llave) = TRIM(?)");
	        
	        ps.setString(1, "IPS_RECARGA_CONFIGURACION");
	        rs = ps.executeQuery();
	        while(rs.next()){
	            String[] aIPs = rs.getString("VALOR").split(",");
	            for( int i = 0; i < aIPs.length; i++ ){
	                ips.add(aIPs[i]);
	            }
	        }
        }catch (SQLException e) {
            log.debug("ERRORSOTE DE BD", e);
        }finally{
        	try {
				ps.close();
				if (rs != null) rs.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
		}
        if( !ips.contains(localIP) ){
            ips.add(localIP);
        }
		return ips;

	}
	

	/*
	 *Clave de Region 01
	 */
	public static String REGION_01 = "01";
	/*
	 *Clave de Region 02
	 */
	public static String REGION_02 = "02";
	/*
	 *Clave de Region 03
	 */
	public static String REGION_03 = "03";
	/*
	 *Clave de Region 04 
	 */
	public static String REGION_04 = "04";
	/*
	 *Clave de Region 05 
	 */
	public static String REGION_05 = "05";
	/*
	 *Clave de Region 06
	 */
	public static String REGION_06 = "06";
	/*
	 *Clave de Region 07 
	 */
	public static String REGION_07 = "07";
	/*
	 *Clave de Region 08
	 */
	public static String REGION_08 = "08";
	/*
	 *Clave de Region 09 
	 */
	public static String REGION_09 = "09";
	
	/*
	 *Clave de almacen de entrada para region 09 
	 */
	public static String ALMACEN_R9 = "VI00"; //VT01
	
	/*
	 *Clave de almacen de entrada para region 09 
	 */
	public static String ALMACEN_R9_RECEPCION = "GT05"; //AG01
	
	/*
	 *Clave de almacen de entrada para region 09 
	 */
	public static String ALMACEN_R9_IPHONE = "BB01"; //VBB1
	
	/*
	 *Clave de almacen de proveedor 
	 */
	public static String ALMACEN_R9_PROVEEDOR = "VI02"; //V003
	
	/*
	 *Clave de almacen de ventas
	 */
	public static String ALMACEN_R1_VENTAS = "CD01"; //1002
	
	public static String ALMACEN_R2_VENTAS = "CD01"; //2002
	
	public static String ALMACEN_R3_VENTAS = "CD01"; //3002
	
	public static String ALMACEN_R4_VENTAS = "CD01"; //4002
	
	public static String ALMACEN_R5_VENTAS = "CD01"; //5002
	
	public static String ALMACEN_R6_VENTAS = "CD01"; //6002
	
	public static String ALMACEN_R7_VENTAS = "CD01"; //7002
	
	public static String ALMACEN_R8_VENTAS = "CD01"; //8002
	
	public static String ALMACEN_R9_VENTAS = "VI09"; //VC00
	
	/*
	 *Clave de almacen de ventas
	 */
	public static String ALMACEN_REGIONALES_VENTAS = "CD02"; //D000
	
	/*
	 *Clave de almacen de entrada para regionales 
	 */
	public static String ALMACEN_REGIONALES = "VI04"; //V006
	
	/*
	 *Clave de almacen SIGADE 
	 */
	public static String ALMACEN_SIGADE = "GT04"; //VG09
	
	
	/*
	 *Clave de marca APPLE 
	 */
	public static String MARCA_APPLE = "APPLE";
	
	/*
	 *Clave de marca BLACKBERRY 
	 */
	public static String MARCA_BLACKBERRY = "BLACKBERRY";
	
	/*
	 *Clave para tipos de Fallas Genericas
	 */
	public static String FALLAS_TELCEL = "0";
	
	/*
	 *Clave para tipos de Fallas Genericas
	 */
	public static String FALLAS_OTRO = "21";
	
	//USUARIOS SAP POR REGION
	public static String PERFIL_SAP_1C = "1C";
	
	public static String PERFIL_SAP_1A = "1A";
	
	public static String PERFIL_SAP_2C = "2C";
	
	public static String PERFIL_SAP_2A = "2A";
	
	public static String PERFIL_SAP_3C = "3C";
	
	public static String PERFIL_SAP_3A = "3A";
	
	public static String PERFIL_SAP_4C = "4C";
	
	public static String PERFIL_SAP_4A = "4A";
	
	public static String PERFIL_SAP_5C = "5C";
	
	public static String PERFIL_SAP_5A = "5A";
	
	public static String PERFIL_SAP_6C = "6C";
	
	public static String PERFIL_SAP_6A = "6A";
	
	public static String PERFIL_SAP_7C = "7C";
	
	public static String PERFIL_SAP_7A = "7A";
	
	public static String PERFIL_SAP_8C = "8C";
	
	public static String PERFIL_SAP_8A = "8A";
	
	public static String PERFIL_SAP_9C = "9C";
	
	public static String PERFIL_SAP_9A = "9A";
	
	/*
	 * Estatus entrega a asesor con cambio de equipo
	 */
	public static String ENTREGA_A_ASESOR_CON_CAMBIO_DE_EQUIPO = "1038";
	/*
	 * Estatus entrega a asesor con cambio de equipo
	 */
	public static String SERIE_REPETIDA = "E-58";
	/*
	 * Medici�n de Servicios, Entrada a Almacen en Estatus Entregado Asesor con cambio de Equipo
	 */
	public static Integer MS_SAP_ENTRADA_ENTREGADO_ASESOR = 126;
	/*
	 * Medici�n de Servicios, Entrada a Almacen en Estatus Asignaci�n de Serie
	 */
	public static Integer MS_SAP_ENTRADA_ASIGNACION_SERIE = 127;
	/*
	 * Medici�n de Servicios, Traspaso al Almacen de Garant�as Regionales
	 */
	public static Integer MS_SAP_TRASPASO_ALMACEN_GARANTIAS_REGIONALES = 128;
	/*
	 * Medici�n de Servicios, Traspaso al Almacen Central de R9
	 */
	public static Integer MS_SAP_TRASPASO_ALMACEN_R9 = 129;
	/*
	 * Medici�n de Servicios, Traspaso al Almacen de Garant�as de R9
	 */
	public static Integer MS_SAP_TRASPASO_ALMACEN_GARANTIAS_R9 = 130;
	/*
	 * Medici�n de Servicios, Traspaso al Almacen de Costos
	 */
	public static Integer MS_SAP_TRASPASO_ALMACEN_COSTOS = 131;
	/*
	 * Medici�n de Servicios, Traspaso al Almacen de Costos
	 */
	public static Integer MS_SAP_OBTEN_CLAVE9000 = 132;
	/*
	 * Medici�n de Servicios, Validaci�n Entrada al Almacen en Estatus Entregado a Asesor
	 */
	public static Integer MS_SAP_VAL_ENTRADA_ENTREGADO_ASESOR = 133;
	/*
	 * Medici�n de Servicios, Validaci�n Entrada al Almacen en Estatus Asignaci�n de Serie
	 */
	public static Integer MS_SAP_VAL_ENTRADA_ASIGNACION_SERIE = 134;
	/*
	 * Medici�n de Servicios, Validaci�n Traspaso al Almacen de Garantias Regiones 1 a 8
	 */
	public static Integer MS_SAP_VAL_TRASPASO_ALMACEN_GARANTIAS_REGIONALES = 135;
	/*
	 * Medici�n de Servicios, Validaci�n Traspaso al Almacen Central de R9
	 */
	public static Integer MS_SAP_VAL_TRASPASO_ALMACEN_R9 = 136;
	/*
	 * Medici�n de Servicios, Validaci�n Traspaso al Almacen de Garantias de R9
	 */
	public static Integer MS_SAP_VAL_TRASPASO_ALMACEN_GARANTIAS_R9 = 137;
	/*
	 * Medici�n de Servicios, Validaci�n Traspaso al Almacen de Costos
	 */
	public static Integer MS_SAP_VAL_TRASPASO_ALMACEN_COSTOS = 138;
	/*
	 * Medici�n de Servicios, Entrada al Almacen del CAC
	 */
	public static Integer MS_SAP_ENTRADA969_ENVIO_DESCUENTO = 139;
	/*
	 * Medici�n de Servicios, Validaci�n Entrada al Almacen del CAC
	 */
	public static Integer MS_SAP_VAL_ENTRADA969_ENVIO_DESCUENTO = 140;
	/*
	 * Medici�n de Servicios, Validaci�n de la Garant�a
	 */
	public static Integer MS_SAP_VALIDA_GARANTIA = 141;
	/*
	 * Medici�n de Servicios, Validaci�n del Traspaso al Almac�n R9 de Equipo Recibido F�sicamente
	 */
	public static Integer MS_SAP_VAL_TRASPASO_ALMACEN_R9_RECEPCION = 142;
	/*
	 * Medici�n de Servicios, Traspaso al Almac�n R9 de Equipo Recibido F�sicamente
	 */
	public static Integer MS_SAP_TRASPASO911_ALMACEN_R9_RECEPCION = 143;
	/**
	 * Valor para activar o desactivar SAP 4.6 
	 */	
	public static final String DESACTIVA_SAP_46 = "1";


	public static final String RECIBIDO_DAT = "8002";
}	

