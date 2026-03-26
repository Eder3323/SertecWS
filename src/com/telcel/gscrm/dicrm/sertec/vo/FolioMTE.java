package com.telcel.gscrm.dicrm.sertec.vo;
import java.util.Date;

public class FolioMTE extends CommandVO{
	private String folio = null;
	private String cveModelo = null;
	private String esnImei = null;
	private String marca = null;
	private String nombreCAC = null;
	private String estatus = null;
	private String tipoOrden = null;
	private String esnImeiNuevo = null;
	private String fechaAlta = null;
	private String guiaEnvio = null;
	private String diagnostico = null;
	private String falla = null;
	private Integer numeracion = null; 
	private Date fechaHist = null;
	private String telefono = null;
	
	
	
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getFolio() {
		return folio;
	}
	public void setFolio(String folio) {
		this.folio = folio;
	}
	public String getCveModelo() {
		return cveModelo;
	}
	public void setCveModelo(String cveModelo) {
		this.cveModelo = cveModelo;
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
	public String getNombreCAC() {
		return nombreCAC;
	}
	public void setNombreCAC(String nombreCAC) {
		this.nombreCAC = nombreCAC;
	}
	
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getTipoOrden() {
		return tipoOrden;
	}
	public void setTipoOrden(String tipoOrden) {
		this.tipoOrden = tipoOrden;
	}
	public String getEsnImeiNuevo() {
		return esnImeiNuevo;
	}
	public void setEsnImeiNuevo(String esnImeiNuevo) {
		this.esnImeiNuevo = esnImeiNuevo;
	}
	public String getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(String fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	public String getGuiaEnvio() {
		return guiaEnvio;
	}
	public void setGuiaEnvio(String guiaEnvio) {
		this.guiaEnvio = guiaEnvio;
	}
	public String getDiagnostico() {
		return diagnostico;
	}
	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}
	public String getFalla() {
		return falla;
	}
	public void setFalla(String falla) {
		this.falla = falla;
	}
	public Integer getNumeracion() {
		return numeracion;
	}
	public void setNumeracion(Integer numeracion) {
		this.numeracion = numeracion;
	}
	public Date getFechaHist() {
		return fechaHist;
	}
	public void setFechaHist(Date fechaHist) {
		this.fechaHist = fechaHist;
	}
	
	
	
	
}
