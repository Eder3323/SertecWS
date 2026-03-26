/*
 * Creado el Feb 23, 2005
 *
 * 
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * Representa una filtro para realizar la b&uacute;squeda de materiales en SAP.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez.</a>
 * @version 1.1 Se agrega b&uacute;squeda por descripci&oacute;n de la marca.
 */
public class FiltroMaterial {

	/**
	 * Identificador para realizar b&uacute;squeda de materiales dejando de lado 
	 * un valor del filtro.  
	 */
	public static String ID_FILTRO_TODOS = "TODOS";
	
	/**
	 * Identificador para realizar b&uacute;squeda de materiales 
	 * para que no salga ningun material  
	 */
	public static String ID_FILTRO_NINGUNO = "NINGUNO";
	
	/**
	 * La clave de la cveMarca
	 */
	private String cveMarca;

	/**
	 * La descripci&oacute;n del material.
	 */
	private String descripcion;

	/**
	 * El modelo.
	 */
	private String modelo;

	/**
	 * La denominaci&oacute;n.
	 */
	private String denominacion;

	/**
	 * La clave de material m&iacute;nimo.
	 */
	private String materialMinimo;

	/**
	 * La clave de material m&aacute;ximo.
	 */
	private String materialMaximo;

	/**
	 * La clave del tipo de material.
	 */
	private String cveTipoDeMaterial;

	/**
	 * La clave del tipo de producto.
	 */
	private String cveTipoProducto;

	/**
	 * Tipo de rotación.
	 */
	private String tipoRotacion;

    /**
     * @return Returns the tipoRotacion.
     */
    public String getTipoRotacion() {
        return tipoRotacion;
    }
    /**
     * @param tipoRotacion The tipoRotacion to set.
     */
    public void setTipoRotacion(String tipoRotacion) {
        this.tipoRotacion = tipoRotacion;
    }
	/**
	 * Construye un material con sus valores nulos.
	 *
	 */
	public FiltroMaterial() {
	}

	/**
	 * Contruye un filtro de material con valores por default para poder 
	 * ser mostrado en la pantalla.
	 * @return Un filtro con valores por defecto.
	 */
	public static FiltroMaterial buildFiltroPantalla() {
		FiltroMaterial f = new FiltroMaterial();
		f.setCveMarca(ID_FILTRO_TODOS);
		f.setCveTipoDeMaterial("XXXXX");//ES CUALQUIER COSA PARA QUE EL FILTRO INICIAL NO DE RESULTADOS
		f.setCveTipoProducto(ID_FILTRO_TODOS);
		f.setDenominacion("");
		f.setDescripcion("");
		f.setMaterialMaximo("");
		f.setMaterialMinimo("");
		f.setModelo("");
		f.setTipoRotacion("");
		return f;
	}

	/**
	 * @return
	 */
	public String getDenominacion() {
		return denominacion;
	}

	/**
	 * @return
	 */
	public String getCveMarca() {
		return cveMarca;
	}

	/**
	 * @return
	 */
	public String getMaterialMaximo() {
		return materialMaximo;
	}

	/**
	 * @return
	 */
	public String getMaterialMinimo() {
		return materialMinimo;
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
	public void setDenominacion(String s) {
		denominacion = s;
	}

	/**
	 * @param string
	 */
	public void setCveMarca(String string) {
		cveMarca = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialMaximo(String string) {
		materialMaximo = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialMinimo(String string) {
		materialMinimo = string;
	}

	/**
	 * @param string
	 */
	public void setModelo(String string) {
		modelo = string;
	}

	/**
	 * Obtiene la representaci&oacute;n de este objeto como un objeto cadena.
	 * @return La representaci&oacute;n de este objeto como un objeto cadena.
	 */
	public String toString() {
		return ReflectionToStringBuilder.reflectionToString(this);
	}

	/**
	 * @return
	 */
	public String getCveTipoDeMaterial() {
		return cveTipoDeMaterial;
	}

	/**
	 * @param string
	 */
	public void setCveTipoDeMaterial(String string) {
		cveTipoDeMaterial = string;
	}

	/**
	 * @return
	 */
	public String getCveTipoProducto() {
		return cveTipoProducto;
	}

	/**
	 * @param string
	 */
	public void setCveTipoProducto(String string) {
		cveTipoProducto = string;
	}

	/**
	 * @return
	 */
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * @param string
	 */
	public void setDescripcion(String string) {
		descripcion = string;
	}
}
