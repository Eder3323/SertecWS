/*
 * e-cac
 * Creado el Jul 20, 2005 por Alfredo Ledezma Melendez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.sap.mw.jco.JCO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatosStatusSerie;
import com.telcel.gscrm.dicrm.sertec.vo.GenericCatalogBean;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;


/**
 * Obtiene el estatus de una serie en SAP.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class ZTCE_CAC_STATUS_SERIE extends FuncionECAC {
	
    /* (non-Javadoc)
     * @see com.telcel.gsa.ecac.bridge.sap.functions.FuncionECAC#getPrefijoError()
     */
    protected String getPrefijoError() {
        return "SS";
    }
	/**
	 * Cadena de la fecha devuelta por SAP cuando no se tiene una fecha 
	 * v&aacute;lida para la facturaci&oacute;n.
	 */
	private static final String FECHA_CEROS = "0000-00-00";
	 
	public ZTCE_CAC_STATUS_SERIE(){
		setFuncion("ZTCE_CAC_STATUS_SERIE_STC");
		setRespuesta("PO_RESPUESTA");
		setResultado("TO_DATOS_SERIE");
	}
	
	/**
	 * Obtiene la lista de estatus asociados a uan serie.
	 * @param cveMaterial La clave del material (opcional)
	 * @param numeroSerie El n&uacute;mero de serie.
	 * @param oficina La oficina de ventas donde se realiza la operaci&oacute;n.
	 * @return La lista con los estatus de la serie, nunca <code>null</code>
	 * @throws ECACException Si ocurre alg&uacute;n error durante la 
	 * operaci&oacute;n.
	 */
	public List getStatusSerie(String cveMaterial, String numeroSerie, 
	OficinaDeVenta oficina) throws ECACException{
		addParametro(new SAPParameter("PI_MATERIAL", cveMaterial));
		addParametro(new SAPParameter("PI_SERIE", numeroSerie));
		
		if( oficina == null ){
			return (List) ejecutaFuncion(Settings.ID_AMBIENTE_SAP);
		}else{			
			return (List) ejecutaFuncion("EPM", 
				"1".equals(Settings.POOLSAP_POR_OFICINA) ? oficina.getClave()+"EPM" : "EPM",
				"STC_SERTEC0","5tc_53Rt3c");
		}
	}	

	/* (non-Javadoc)
	 * @see com.telcel.gsa.ecac.bridge.sap.functions.FuncionECAC#procesaDatosSAP(java.sql.Connection)
	 */
	public Object procesaDatosSAP(Connection con) throws ECACException {
		JCO.Table data = getTableResultado();
		List<DatosStatusSerie> statusList = new LinkedList<DatosStatusSerie>();
		DatosStatusSerie status = new DatosStatusSerie();
		for( int i = 0; i < data.getNumRows(); i++){
			status = buildStatusSerie(data, i);
			statusList.add(status);
		}
		return statusList;
	}
	
	public Object dameRespuesta() {
		return getValorRespuesta();
	}
	
	/**
	 * Formateador de fecha de facturaci&oacute;n (yyyy-MM-dd)
	 */
	public static final SimpleDateFormat FECHA_FACT_FORMATTER = new SimpleDateFormat("yyyy-MM-dd");
	
	/**
	 * Construye un objeto <code>DatosStatusSerie</code> a partir de un 
	 * rengl&oacute;n de la tabla <code>data</code>.
	 * @param data La tabla con los datos del estatus de la serie.
	 * @param row El n&uacute;mero de rengl&oacute;n de donde se obtendr&aacute;.
	 * @return Un objeto <code> DatosStatusSerie</code>, nunca <code>null</code>
	 */
	public DatosStatusSerie buildStatusSerie(JCO.Table data, int row){
		data.setRow(row);
		
		DatosStatusSerie statusData = new DatosStatusSerie();
		
		statusData.setCveMaterial(data.getString("MATNR"));
		statusData.setNumeroSerie(data.getString("SERNR"));
		statusData.setDescMaterial(data.getString("MAKTX"));
		statusData.setIdStatus(data.getString("STAT"));
		statusData.setDescStatus(data.getString("DSTAT"));
		statusData.setRegion(data.getString("WERK"));
		statusData.setFolioFactura(data.getString("VBELN"));
		statusData.setNombreCliente(data.getString("NAME1"));
    
    // manejo de estatus de la serie
    @SuppressWarnings("unused")
	GenericCatalogBean estatus = new GenericCatalogBean();
    String tipoStock = StringUtils.defaultString(data.getString("LBBSA"));
    String labelStock = StringUtils.defaultString(data.getString("LBL_STATUS"));
    statusData.setEstatus(new GenericCatalogBean(tipoStock, labelStock));
    
		String fecha = data.getString("FKDAT");
		log.debug("La fecha es:"+fecha);
		if( StringUtils.isEmpty(fecha) || StringUtils.equals(fecha, FECHA_CEROS) ){
			statusData.setFechaFactura(null);
		}else{
			try{
				statusData.setFechaFactura(FECHA_FACT_FORMATTER.parse(fecha));
			}catch(ParseException pe){
				log.error("El formato de fecha devuelto por SAP es incorrecto. " +
					"La fecha recibida es: "+fecha, pe);
					statusData.setFechaFactura(null);
			}
		}
		statusData.setCveAlmacen(data.getString("LAGER"));
		statusData.setDescAlmacen(data.getString("LGOBE"));
		statusData.setCveOficinaDeVentas(data.getString("VKBUR"));
		statusData.setDescOficinaDeVentas(data.getString("BEZEI"));
		statusData.setCveProveedor(data.getString("ELIEF"));
		
		return statusData;
	}
}
