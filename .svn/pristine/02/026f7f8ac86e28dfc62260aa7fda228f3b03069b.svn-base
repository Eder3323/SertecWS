/*
 * e-cac
 * Creado el Jul 20, 2005 por Alfredo Ledezma Melendez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * Bean contenedor de los datos asociados al estatus de una serie en SAP.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class DatosStatusSerie {
	
	/**
	 * Formateador para las fechas del objeto en espa&ntilde;ol. 
	 * El formato utilizado es <code>dd 'de' MMMM 'de' yyyy</code>
	 */
	SimpleDateFormat formatter = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", new Locale("es", "mx"));
	
	/**
	 * N&uacute;mero de serie.
	 */
	private String numeroSerie;
	
	/**
	 * Clave del material
	 */
	private String cveMaterial;
	
	/**
	 * Descrioci&oacute;n asociada a la clave del material.
	 */
	private String descMaterial;
	
	/**
	 * Identificador del estatus de la serie.
	 */
	private String idStatus;
	
	/**
	 * Descripci&oacute;n del estatus de la serie.
	 */
	private String descStatus;
	
	/**
	 * La regi&oacute;n.
	 */
	private String region;
	
	/**
	 * El folio de la factura.
	 */
	private String folioFactura;
	
	/**
	 * La fecha en la cual se realiz&oacute; la facturaci&oacute;n (en caso de 
	 * existir dicho movimiento(.
	 */
	private Date fechaFactura;
	
	/**
	 * Clave del almac&eacute;n.
	 */
	private String cveAlmacen;
	
	/**
	 * Descripci&oacute;n del almac&eacute;n.
	 */
	private String descAlmacen;
	
	/**
	 * Clave de la oficina de ventas.
	 */
	private String cveOficinaDeVentas;
	
	/**
	 * 
	 */
	private String descOficinaDeVentas;
	
	/**
	 * 
	 * @return La clave SAP del proveedor que vendió a TELCEL  la serie 
	 */
	private String cveProveedor;
	
	/**
	 * Estatus asociado a la serie.
	 */  
	private GenericCatalogBean estatus;
	
	/**
	 * Representa el nombre del cliente al que se le vendió la serie.
	 */
	private String nombreCliente;
	
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	/**
	 * @return
	 */
	public String getRegion() {
		return region;
	}
	
	/**
	 * @return
	 */
	public String getCveAlmacen() {
		return cveAlmacen;
	}
	
	/**
	 * @return
	 */
	public String getCveMaterial() {
		return cveMaterial;
	}
	
	/**
	 * @return
	 */
	public String getCveOficinaDeVentas() {
		return cveOficinaDeVentas;
	}
	
	/**
	 * @return
	 */
	public String getDescAlmacen() {
		return descAlmacen;
	}
	
	/**
	 * @return
	 */
	public String getDescMaterial() {
		return descMaterial;
	}
	
	/**
	 * @return
	 */
	public String getDescOficinaDeVentas() {
		return descOficinaDeVentas;
	}
	
	/**
	 * @return
	 */
	public String getDescStatus() {
		return descStatus;
	}
	
	/**
	 * @return
	 */
	public Date getFechaFactura() {
		return fechaFactura;
	}
	
	/**
	 * @return
	 */
	public String getFolioFactura() {
		return folioFactura;
	}
	
	/**
	 * @return
	 */
	public String getIdStatus() {
		return idStatus;
	}
	
	/**
	 * @param string
	 */
	public void setRegion(String string) {
		region = string;
	}
	
	/**
	 * @param string
	 */
	public void setCveAlmacen(String string) {
		cveAlmacen = string;
	}
	
	/**
	 * @param string
	 */
	public void setCveMaterial(String string) {
		cveMaterial = string;
	}
	
	/**
	 * @param string
	 */
	public void setCveOficinaDeVentas(String string) {
		cveOficinaDeVentas = string;
	}
	
	/**
	 * @param string
	 */
	public void setDescAlmacen(String string) {
		descAlmacen = string;
	}
	
	/**
	 * @param string
	 */
	public void setDescMaterial(String string) {
		descMaterial = string;
	}
	
	/**
	 * @param string
	 */
	public void setDescOficinaDeVentas(String string) {
		descOficinaDeVentas = string;
	}
	
	/**
	 * @param string
	 */
	public void setDescStatus(String string) {
		descStatus = string;
	}
	
	/**
	 * @param date
	 */
	public void setFechaFactura(Date date) {
		fechaFactura = date;
	}
	
	/**
	 * @param string
	 */
	public void setFolioFactura(String string) {
		folioFactura = string;
	}
	
	/**
	 * @param string
	 */
	public void setIdStatus(String string) {
		idStatus = string;
	}
	
	/**
	 * @return
	 */
	public String getNumeroSerie() {
		return numeroSerie;
	}
	
	/**
	 * @param string
	 */
	public void setNumeroSerie(String string) {
		numeroSerie = string;
	}
	
	/**
	 * Obtiene la representaci&oacute;n de este objeto como una cadena.
	 * @return La representaci&oacute;n de este objeto como una cadena.
	 */
	public String toString(){
		return ReflectionToStringBuilder.reflectionToString(this);
	}
	
	/**
	 * Obtiene la fecha de la factura como una cadena utilizando el valor de 
	 * <code>fechaFactura</code> formateado con <code>formatter</code>.
	 * @return La fecha en el formato definido por <code>formatter</code>
	 * @see #formatter
	 */
	public String getFechaFacturaAsString(){
		if(getFechaFactura() == null){
			return "";
		}else{
			return formatter.format(getFechaFactura());
		}
	}
	
	/**
	 * Obtiene la descripci&oacute;n completa del material.
	 * @return La descripci&oacute;n completa del material.
	 */
	public String getDescCompletaMaterial(){
		return getCveMaterial() + " - " + getDescMaterial();
	}
	
	/**
	 * Obtiene la descripci&oacute;n completa del status.
	 * @return La descripci&oacute;n completa del status.
	 */
	public String getDescCompletaStatus(){
		return getIdStatus() + " - " + getDescStatus();
	}
	
	/**
	 * Obtiene la descripci&oacute;n completa del almac&eacute;n.
	 * @return La descripci&oacute;n completa del almac&eacute;n.
	 */
	public String getDescCompletaAlmacen(){
		if( StringUtils.isEmpty(getCveAlmacen()) ){
			return "";
		}else{
			return "(" + getCveAlmacen() + ") - " + getDescAlmacen();
		}
	}
	
	/**
	 * Obtiene la descripci&oacute;n completa de la oficina de ventas.
	 * @return La descripci&oacute;n completa de la oficina de ventas.
	 */
	public String getDescCompletaOficinaDeVentas(){
		if( StringUtils.isEmpty(getCveOficinaDeVentas()) ){
			return "";
		}else{
			return "(" + getCveOficinaDeVentas() + ") - " + getDescOficinaDeVentas();
		}
	}
	/**
	 * @return Returns the cveProveedor.
	 */
	public String getCveProveedor() {
		return cveProveedor;
	}
	/**
	 * @param cveProveedor The cveProveedor to set.
	 */
	public void setCveProveedor(String cveProveedor) {
		this.cveProveedor = cveProveedor;
	}
	/**
	 * @return Returns the estatus.
	 */
	public GenericCatalogBean getEstatus() {
		return estatus;
	}
	/**
	 * @param estatus The estatus to set.
	 */
	public void setEstatus(GenericCatalogBean estatus) {
		this.estatus = estatus;
	}
}