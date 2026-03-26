/*
 * e-cac
 * Creado el Apr 5, 2005 por Alfredo Ledezma Mel&eacute;ndez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

/**
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class Estado extends GenericCatalogBean {
	
	public Estado(String clave, String descripcion,  String cvePais, Integer activo, String cveEstadoM2K) {
		super.setClave(clave);
		super.setDescripcion(descripcion);
		this.cvePais=cvePais;
		super.setActivo(activo);
		this.cveEstadoM2K = cveEstadoM2K;
	}
		
	/**
	 * Clave del pa&iacute;s al cual pertenece este estado.
	 */
	private String cvePais;
	
	/**
	 * Clave del estado asignada por M2K
	 */
	private String cveEstadoM2K;
	
	
	public Estado(){
	}
	
	public Estado(String cvePais, String cveEstado, String descripcion){
		setClave(cveEstado);
		this.cvePais = cvePais;
		setDescripcion(descripcion);
		setActivo(Integer.valueOf(1));
	}
	
	public Estado(String cvePaisEstado, String descripcion ){
		String[] paisEdo = cvePaisEstado.split("\\~");
		LogManager.getLogger(this.getClass()).debug("Recibi como paisEStado:"+cvePaisEstado);
		if( paisEdo.length == 0 ){
			LogManager.getLogger(this.getClass()).warn("No se ha podido obtener " +
				"las claves de pais y estado para: "+descripcion);
		} else if( paisEdo.length == 1 ){
			LogManager.getLogger(this.getClass()).warn("No se ha podido obtener " +
				"la clave del estado: "+descripcion);
				cvePais = paisEdo[0];
		}else{
			this.cvePais = paisEdo[0];
			setClave(paisEdo[1]);	 
		}
		setDescripcion(descripcion);
		setActivo(Integer.valueOf(1));
	}
	
	/**
	 * @return
	 */
	public String getCvePais() {
		return cvePais;
	}

	/**
	 * @param string
	 */
	public void setCvePais(String string) {
		cvePais = string;
	}
	
	public void setCveEstado(String clave){
		setClave(clave);
	}
	
	public String getCveEstado(){
		return getClave();
	}
	/**
	 * @return
	 */
	public String getCveEstadoM2K() {
		return cveEstadoM2K;
	}

	/**
	 * @param string
	 */
	public void setCveEstadoM2K(String string) {
		cveEstadoM2K = string;
	}

}
