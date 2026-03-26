/*
 * e-cac
 * Creado el Apr 7, 2005 por Alfredo Ledezma Mel&eacute;ndez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * Representa un almac&eacute;n dentro del sistema SAP.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
public class Almacen extends GenericCatalogBean {
	
	/**
	 * Construye un objeto con valores no vac&iacute;os.
	 */
	public Almacen (){
		setActivo(Integer.valueOf(1));		
		setClaveAlmacen("");		
		setDescripcion("");
	}
	
	/**
	 * Construye un objeto con valores no vac&iacute;os.
	 */
	public Almacen (String cveAlmacen,String descripcion){
		setActivo(Integer.valueOf(1));		
		setClaveAlmacen(cveAlmacen);		
		setDescripcion(descripcion);
	}
	

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return ReflectionToStringBuilder.toString(this);
	}

	public void setNombreAlmacen(String nombre){
		setDescripcion(nombre);
	}
	
	public String getNombreAlmacen(){
		return getDescripcion();
	}
	
	public void setClaveAlmacen(String cve){
		setClave(cve);
	}
	
	public String getClaveAlmacen(){
		return getClave();
	}
	
	/**
	 * Determina si este objeto es v&aacute;lido. 
	 * @return <code>true</code> si tiene valores distintos de <code>null</code>
	 * nob vac&iacute;os para las propiedades <code>claveAlmacen</code> y 
	 * <code>nombreAlmacen</code>, <code>false</code> en cualquier otro caso.
	 */
	public boolean isValid(){
		return ( !StringUtils.isEmpty( getClaveAlmacen() ) && 
				 !StringUtils.isEmpty( getNombreAlmacen() ) );
	}
}