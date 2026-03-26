/*
 * e-cac
 * Creado el May 19, 2005 por Alfredo Ledezma Melendez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.StringUtils;

/**
 * Representa una marca de material. La marca se puede identificar mediante la 
 * clave asignada por SAP
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class Marca extends GenericCatalogBean {
	
	public Marca(String clave, String descripcion, Integer activo, String cveMarcaM2K) {
		super.setClave(clave);
		super.setDescripcion(descripcion);		
		super.setActivo(activo);
		this.cveMarcaM2K = cveMarcaM2K;
	}
	
	
	public Marca(){ }
	
	/**
	 * Clave asignada a la marca en el sistema M2K.
	 */
	private String cveMarcaM2K = "";
	

	/**
	 * @return
	 */
	public String getCveMarcaM2K() {
		return StringUtils.defaultString(cveMarcaM2K);
	}

	/**
	 * @param string
	 */
	public void setCveMarcaM2K(String string) {
		cveMarcaM2K = string;
	}
	
	/**
	 * Obtiene la clave de la marca asignada por SAP.
	 * @return La clave de la marca asignada por SAP.
	 */
	public String getCveMarca(){
		return getClave();
	}
	
	/**
	 * Actualiza la clave de la marca asignada por SAP.
	 * @param cveMarca El nuevo valor para la clave de la marca asignada por SAP.
	 */
	public void setCveMarca(String cveMarca){
		setClave(cveMarca);
	}

}
