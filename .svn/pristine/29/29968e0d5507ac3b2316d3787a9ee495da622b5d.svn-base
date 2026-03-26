/*
 * e-cac
 * Creado el Apr 4, 2005 por Alfredo Ledezma Mel&eacute;ndez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * Representa un valor dentro de un cat&aacute;logo sencillo compuesto
 * solamente por su clave y su descripci&oacute;n, representadas como un par 
 * de cadenas.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 * 
 */
public class GenericCatalogBean implements Combable {

	/**
	 * Valor que indica que un elemento del cat&aacute;logo no est&aacute;
	 * activo (no debe mostrarse al usuario).
	 */
	public static final Integer ESTATUS_INACTIVO = Integer.valueOf(0);

	/**
	 * Determina el estado del elemento dentro del material. Esta propiedad no 
	 * se incluye en los procesos normales de igualdad.
	 */
	private transient Integer activo;

	/**
	 * La descripci&oacute;n.
	 */
	private String descripcion;

	/**
	 * La clave.
	 */
	private String clave;

	/**
	 * Construye un objeto dados su <code>clave</code> y <code>descripcion</code>.
	 * @param clave La clave.
	 * @param descripcion La descripci&oacute;n.
	 */
	public GenericCatalogBean(String clave, String descripcion) {
		this.descripcion = descripcion;
		this.clave = clave;
		this.activo = Integer.valueOf(1);
	}

	/**
	 * Construye un objeto dados la <code>clave</code>, la <code>descripcion</code>, 
	 * y si este objeto esta activo o no.
	 * @param clave La clave.
	 * @param descripcion La descripci&oacute;n.
	 * @param activo Indica si el objeto est&aacute; activo o no.
	 */
	public GenericCatalogBean(
		String clave,
		String descripcion,
		Integer activo) {
		this(clave, descripcion);
		this.activo = activo;
	}

	/**
	 * Construye una instancia de esta clase con los valores por default.
	 */
	public GenericCatalogBean() {
	}

	/**
	 * @see com.telcel.gsa.dscl.ecac.beans.Combable#getId()
	 */
	public String getId() {
		return getClave();
	}

	/**
	 * Devuelve el valor de la descripci&oacute;n.
	 * @return La descripci&oacute;n.
	 */
	public String getDescripcion() {
		return this.descripcion;
	}

	/**
	 * Obtiene la representaci&oacute;n de este objeto como una cadena
	 * @return Este objeto como una cadena.
	 */
	public String toString() {
		return ReflectionToStringBuilder.reflectionToString(
			this,
			ToStringStyle.DEFAULT_STYLE,
			true);
	}

	/**
	 * Determina si este objeto es igual a alg&uacute;n otro objeto, 
	 * <font color='red'>NO</font> tomando en cuenta el valor de 
	 * <code>activo</code>.
	 * @param that El objeto con el cual se desea comparar.
	 * @return <code>true</code> si ambos objetos son iguales, <code>false</code>
	 * en cualquier otro caso.
	 */
	public boolean equals(Object o) {
		return EqualsBuilder.reflectionEquals(this, o);
	}

	/**
	 * Obtiene el valor de <code>activo</code>.
	 * @return El valor de <code>activo</code>.
	 */
	public Integer getActivo() {
		return activo;
	}

	/**
	 * Actualiza el valor de <code>activo</code>
	 * @param integer el nuevo valor de <code>activo</code>.
	 */
	public void setActivo(Integer integer) {
		activo = integer;
	}

	/**
	 * Determina si este objeto est&aacute; activo.
	 * @return true Si el valor de <code>activo</code> es distinto a cero.
	 */
	public boolean isActivo() {
		return getActivo() != null && getActivo().intValue() != 0;
	}
	/**
	 * Obtiene el valor de la <code>clave</code>.
	 * @return el valor de la <code>clave</code>.
	 */
	public String getClave() {
		return clave;
	}

	/**
	 * Actualiza el valor de <code>clave</code>.
	 * @param string El nuevo valor de <code>clave</code>.
	 */
	public void setClave(String string) {
		clave = string;
	}

	/**
	 * Actualiza el valor de <code>descripcion</code>.
	 * @param string El nuevo valor de <code>descripcion</code>.
	 */
	public void setDescripcion(String string) {
		descripcion = string;
	}

	/**
	 * Actualiza el valor de <code>clave</code> con el resultado de la 
	 * funci&oacute;n <code>toString</code> de <code>n</code>.
	 * @param n El objeto <code>Number</code> con el cual se actualizar&aacute;
	 * la clave.
	 */
	public void setClave(Number n) {
		this.clave = n.toString();
	}

	public static String getDescription(String cve, List lista) {
		String valor = null;
		Iterator it = lista.iterator();
		while (it.hasNext()) {
			GenericCatalogBean gcb = (GenericCatalogBean) it.next();
			if (gcb.getClave().equals(cve)) {
				return gcb.getDescripcion();
			}
		}
		return valor;
	}
	
	/**
	 * Obtiene la clave y descripci&ioacute;n de este objeto separados por 
	 * un gui&oacute;n.
	 * @return La clave y descripci&ioacute;n de este objeto separados por 
	 * un gui&oacute;n.
	 */
	public String getClaveDescripcion(){
		return StringUtils.defaultString(getClave())+" - "+
			   StringUtils.defaultString(getDescripcion());
	}
}