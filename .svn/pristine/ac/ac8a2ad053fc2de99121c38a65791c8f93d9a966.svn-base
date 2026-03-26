/*
 * e-CAC
 * Creado el Feb 21, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * Representa un material devuelto por SAP.
 * 
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com>Alfredo Ledezma
 *         Mel&eacute;ndez </a>
 * @version 1.0 RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class Material extends GenericCatalogBean {

	/**
	 * Es la clave del material en SAP que se debe agregar al realizar una
	 * activacion
	 */
	public static final String CVE_MATERIAL_ACTIVACION = "10000499";

	/**
	 * Es la clave del material en SAP que se debe agregar al realizar una
	 * activacion
	 */
	public static final String CVE_MATERIAL_SWITCH = "10000427";

	/**
	 * Construye un material con los valores por default (valores
	 * vaci&iacute;os, no <code>null</code>).
	 */
	public Material() {
		setActivo(Integer.valueOf(1));
		setClave("");
		setCveMaterial("");
		setDenominacion("");
		setDescripcion("");
		setMarca(new GenericCatalogBean("", ""));
		setModelo("");
		setTipoMaterial(new GenericCatalogBean("", ""));
		setTipoProducto(new GenericCatalogBean("", ""));
		setRotacion("");
		setAsociados(new LinkedList());
	}

	/**
	 * La marca.
	 */
	private GenericCatalogBean marca;

	/**
	 * El modelo.
	 */
	private String modelo;

	/**
	 * El tipo de material
	 */
	private GenericCatalogBean tipoMaterial;

	/**
	 * El tipo de producto.
	 */
	private GenericCatalogBean tipoProducto;

	/**
	 * La denominaci&oacute;n.
	 */
	private String denominacion;

	/**
	 * La marca devuelta por M2K.
	 */
	private String marcaM2K;

	/**
	 * Indica si el material requiere serie para poder salir del almac&eacute;n.
	 */
	private int requiereAlmacen;

	/**
	 * Indica si el material requiere almac&eacute;n para poder salir del
	 * almac&eacute;n.
	 */
	private int requiereSerie;
	
  /**
   * Indicador de rotaci&oacute;n (EN LINEA, OBSOLETO, etc.)
   */   
	private String rotacion;
    
  /**
   * Lista de materiales asociados.
   */  
  private List asociados;
  
  public String getDenominacion() {
		return denominacion;
	}

	/**
	 * @return
	 */
	public GenericCatalogBean getMarca() {
		return marca;
	}

	/**
	 * @return
	 */
	public GenericCatalogBean getTipoMaterial() {
		return tipoMaterial;
	}

	/**
	 * @return
	 */
	public GenericCatalogBean getTipoProducto() {
		return tipoProducto;
	}

	/**
	 * @param string
	 */
	public void setDenominacion(String string) {
		denominacion = string;
	}

	/**
	 * @param bean
	 */
	public void setMarca(GenericCatalogBean bean) {
		marca = bean;
	}

	/**
	 * Obtiene la representaci&oacute;n de este objeto como una cadena.
	 * 
	 * @return Una cadena con los valores de este objeto.
	 */
	public String toString() {
		return ReflectionToStringBuilder.reflectionToString(this);
	}

	/**
	 * @param bean
	 */
	public void setTipoMaterial(GenericCatalogBean bean) {
		tipoMaterial = bean;
	}

	/**
	 * @param bean
	 */
	public void setTipoProducto(GenericCatalogBean bean) {
		tipoProducto = bean;
	}

	/**
	 * @return
	 */
	public String getModelo() {
		return modelo;
	}

	/**
	 * @param string
	 */
	public void setModelo(String string) {
		modelo = string;
	}

	/**
	 * Determina si la instancia de este objeto es v&aacute;lida, esto es, que
	 * tanga valores v&aacute;lidos para la marca, el tipo de material y el tipo
	 * de producto.
	 * 
	 * @return <code>true</code> si todos estos valores son distintos de
	 *         <code>null</code>,<code>false</code> en cualquier otro
	 *         caso.
	 */
	public boolean isValid() {
		return (this.getMarca() != null && this.getTipoMaterial() != null && this
				.getTipoProducto() != null);
	}

	public void setCveMaterial(String clave) {
		setClave(clave);
	}

	public String getClaveMaterial() {
		return getClave();
	}

	/**
	 * @return
	 */
	public String getMarcaM2K() {
		return marcaM2K;
	}

	/**
	 * @param string
	 */
	public void setMarcaM2K(String string) {
		marcaM2K = string;
	}

	/**
	 * Determina si este material requiere almac&eacute;n.
	 * 
	 * @return <code>true</code> si el material requiere almac&eacute;n,
	 *         <code>false</code> en cualquier otro caso.
	 */
	public boolean requiereAlmacen() {
		return requiereAlmacen != 0;
	}

	/**
	 * Determina si este material requiere serie.
	 * 
	 * @return <code>true</code> si el material requiere almac&eacute;n,
	 *         <code>false</code> en cualquier otro caso.
	 */
	public boolean requiereSerie() {
		return requiereSerie != 0;
	}

	/**
	 * Actualiza la bandera para ver si este material requiere almac&eacute;n a
	 * partir de un valor entero, para realizar esta operaci&oacute;n se toma el
	 * valor 0 como <code>false</code> y cualquier otro valor como
	 * <code>true</code>.
	 * 
	 * @param i
	 *            El valor entero a establecer.
	 */
	public void setRequiereAlmacen(int i) {
		requiereAlmacen = i;
	}

	/**
	 * Actualiza la bandera para ver si este material requiere serie a partir de
	 * un valor entero, para realizar esta operaci&oacute;n se toma el valor 0
	 * como <code>false</code> y cualquier otro valor como <code>true</code>.
	 * 
	 * @param i
	 *            El valor entero a establecer
	 */
	public void setRequiereSerie(int i) {
		requiereSerie = i;
	}

	/**
	 * @return
	 */
	public int getRequiereAlmacen() {
		return requiereAlmacen;
	}

	/**
	 * @return
	 */
	public int getRequiereSerie() {
		return requiereSerie;
	}

/**
 * @return Returns the asociados.
 */
public List getAsociados() {
	return asociados;
}
/**
 * @param asociados The asociados to set.
 */
public void setAsociados(List asociados) {
	this.asociados = asociados;
}

/**
 * @return Returns the rotacion.
 */
public String getRotacion() {
	return rotacion;
}
/**
 * @param rotacion The rotacion to set.
 */
public void setRotacion(String rotacion) {
	this.rotacion = rotacion;
}
}
