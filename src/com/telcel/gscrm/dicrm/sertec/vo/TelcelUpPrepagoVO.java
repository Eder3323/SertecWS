package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.Date;
/**
 * @author Francisco Chávez Echeverría VEAXXDS
 * @version .
 *
 * @since 07/10/2019
 * 
 * Joaquin Meraz Alcántar VEAXXDP
 * @since 27/12/2019
 */
public class TelcelUpPrepagoVO extends CommandVO{
	Integer activo = null;
	Integer idCliente = null;
	String lineaCliente = null;
	String esnImei = null;
	String marca = null;
	String modelo = null;
	String color = null;
	String conceptoPago = null;
	String importePrima = null;
	String precioEquipo = null;
	String usuarioAlta = null;
	String iccid = null;
	String cac = null;
	String region = null;
	Integer numSiniestros = null;
	Date fechaAltaSeguro = null;
	String fechaAltaSeguroString = null;
	Date fechaBajaSeguro = null;
	String fechaBajaSeguroString = null;
	String motivoBaja = null;			//Motivo de Baja, y tambien motivo de Cambio de Equipo
	String primaDevuelta = null;
	String tipoOperacion = null;		//Tipo de operacion y tambien tipo de Cambio de Equipo

	Date fechaFacturacion = null;
	String fechaFacturacionString = null;
	
	Date fechaActivacion = null;
	String fechaActivacionString = null;
	
	String material7000 = null;
	String folioSertec= null;
	
	TelcelUpClienteVO cliente = null;
	TelcelUpSiniestrosVO siniestro1 = null;
	TelcelUpSiniestrosVO siniestro2 = null;
	
	
	
	public Integer getActivo() {
		return activo;
	}
	public void setActivo(Integer activo) {
		this.activo = activo;
	}
	public Integer getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}
	public String getLineaCliente() {
		return lineaCliente;
	}
	public void setLineaCliente(String lineaCliente) {
		this.lineaCliente = lineaCliente;
	}
	public String getEsnImei() {
		return esnImei;
	}
	public void setEsnImei(String esnImei) {
		this.esnImei = esnImei;
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getConceptoPago() {
		return conceptoPago;
	}
	public void setConceptoPago(String conceptoPago) {
		this.conceptoPago = conceptoPago;
	}
	public String getImportePrima() {
		return importePrima;
	}
	public void setImportePrima(String importePrima) {
		this.importePrima = importePrima;
	}
	
	public String getPrecioEquipo() {
		return precioEquipo;
	}
	public void setPrecioEquipo(String precioEquipo) {
		this.precioEquipo = precioEquipo;
	}
	public String getUsuarioAlta() {
		return usuarioAlta;
	}
	public void setUsuarioAlta(String usuarioAlta) {
		this.usuarioAlta = usuarioAlta;
	}
	public String getIccid() {
		return iccid;
	}
	public void setIccid(String iccid) {
		this.iccid = iccid;
	}
	public String getCac() {
		return cac;
	}
	public void setCac(String cac) {
		this.cac = cac;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	
	public Integer getNumSiniestros() {
		return numSiniestros;
	}
	public void setNumSiniestros(Integer numSiniestros) {
		this.numSiniestros = numSiniestros;
	}
	public Date getFechaAltaSeguro() {
		return fechaAltaSeguro;
	}
	public void setFechaAltaSeguro(Date fechaAltaSeguro) {
		this.fechaAltaSeguro = fechaAltaSeguro;
	}
	public String getFechaAltaSeguroString() {
		return fechaAltaSeguroString;
	}
	public void setFechaAltaSeguroString(String fechaAltaSeguroString) {
		this.fechaAltaSeguroString = fechaAltaSeguroString;
	}
	public Date getFechaBajaSeguro() {
		return fechaBajaSeguro;
	}
	public void setFechaBajaSeguro(Date fechaBajaSeguro) {
		this.fechaBajaSeguro = fechaBajaSeguro;
	}
	public String getFechaBajaSeguroString() {
		return fechaBajaSeguroString;
	}
	public void setFechaBajaSeguroString(String fechaBajaSeguroString) {
		this.fechaBajaSeguroString = fechaBajaSeguroString;
	}
	public String getPrimaDevuelta() {
		return primaDevuelta;
	}
	public void setPrimaDevuelta(String primaDevuelta) {
		this.primaDevuelta = primaDevuelta;
	}
	public String getMotivoBaja() {
		return motivoBaja;
	}
	public void setMotivoBaja(String motivoBaja) {
		this.motivoBaja = motivoBaja;
	}
	
	

	public Date getFechaFacturacion() {
		return fechaFacturacion;
	}
	public void setFechaFacturacion(Date fechaFacturacion) {
		this.fechaFacturacion = fechaFacturacion;
	}
	public String getFechaFacturacionString() {
		return fechaFacturacionString;
	}
	public void setFechaFacturacionString(String fechaFacturacionString) {
		this.fechaFacturacionString = fechaFacturacionString;
	}
	
	
	
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getFechaActivacionString() {
		return fechaActivacionString;
	}
	public void setFechaActivacionString(String fechaActivacionString) {
		this.fechaActivacionString = fechaActivacionString;
	}
	public String getMaterial7000() {
		return material7000;
	}
	public void setMaterial7000(String material7000) {
		this.material7000 = material7000;
	}
	
	
	
	public String getTipoOperacion() {
		return tipoOperacion;
	}
	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
	}
	
	
	
	public String getFolioSertec() {
		return folioSertec;
	}
	public void setFolioSertec(String folioSertec) {
		this.folioSertec = folioSertec;
	}
	//Objeto Embebido para datos de cliente
	public TelcelUpClienteVO getCliente() {
		return cliente;
	}
	public void setCliente(TelcelUpClienteVO cliente) {
		this.cliente = cliente;
	}
	public TelcelUpSiniestrosVO getSiniestro1() {
		return siniestro1;
	}
	public void setSiniestro1(TelcelUpSiniestrosVO siniestro1) {
		this.siniestro1 = siniestro1;
	}
	public TelcelUpSiniestrosVO getSiniestro2() {
		return siniestro2;
	}
	public void setSiniestro2(TelcelUpSiniestrosVO siniestro2) {
		this.siniestro2 = siniestro2;
	}
	
	@Override
	public String toString() {
		return "TelcelUpPrepagoVO [idCliente=" + idCliente + ", lineaCliente="
				+ lineaCliente + ", esnImei=" + esnImei
				+ ", marca=" + marca + ", modelo="
				+ modelo + ", color=" + color + ", conceptoPago="
				+ conceptoPago + ", importePrima=" + importePrima
				+ ", usuarioAlta=" + usuarioAlta + ", iccid=" + iccid
				+ ", cac=" + cac + ", region=" + region + 
				", numSiniestros=" + numSiniestros
				+ ", fechaAltaSeguro=" + fechaAltaSeguro
				+ ", fechaAltaSeguroString=" + fechaAltaSeguroString
				+ ", fechaBajaSeguro=" + fechaBajaSeguro
				+ ", fechaBajaSeguroString=" + fechaBajaSeguroString
				+ ", motivoBaja=" + motivoBaja + ", fechaFacturacion="
				+ fechaFacturacion + ", fechaFacturacionString="
				+ fechaFacturacionString + ", material7000=" + material7000
				
				+ ", getIdCliente()=" + getIdCliente() + ", getLineaCliente()="
				+ getLineaCliente() + ", getEsnImei()=" + getEsnImei()
				+ ", getMarca()=" + getMarca() + ", getModelo()=" + getModelo()
				+ ", getColor()=" + getColor() + ", getConceptoPago()="
				+ getConceptoPago() + ", getImportePrima()="
				+ getImportePrima() + ", getUsuarioAlta()=" + getUsuarioAlta()
				+ ", getIccid()=" + getIccid() + ", getCac()=" + getCac()
				+ ", getRegion()=" + getRegion() + ", getNumSiniestros()="
				+ getNumSiniestros() + ", getFechaAltaSeguro()="
				+ getFechaAltaSeguro() + ", getFechaAltaSeguroString()="
				+ getFechaAltaSeguroString() + ", getFechaBajaSeguro()="
				+ getFechaBajaSeguro() + ", getFechaBajaSeguroString()="
				+ getFechaBajaSeguroString() + ", getMotivoBaja()="
				+ getMotivoBaja() + ", getFechaFacturacion()="
				+ getFechaFacturacion() + ", getFechaFacturacionString()="
				+ getFechaFacturacionString() + ", getMaterial7000()="
				+ getMaterial7000() + ", getDiferenciaHoraria()="
				+ getDiferenciaHoraria() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ "]";
	}		
		
}
