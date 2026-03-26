/*
 * Creado el Apr 7, 2005
 *
 * 
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * @author Guillermo Domínguez
 *
 * Este método permite guardar los datos de un ambito
 */
public class Ambito extends GenericCatalogBean{
	int idAmbito;
	String descripcion;
	String region;
	
    /**
     * @return Returns the region.
     */
    public String getRegion() {
        return region;
    }
    /**
     * @param region The region to set.
     */
    public void setRegion(String region) {
        this.region = region;
    }
	private GenericCatalogBean area;

	public Ambito(int id, String desc){
		setIdAmbito(id);
		setDescripcion(desc);
	}
	
	public String getId(){
		return String.valueOf(getIdAmbito());
	}

	/**
	 * @return
	 */
	public int getIdAmbito() {
		return idAmbito;
	}

	/**
	 * @param i
	 */
	public void setIdAmbito(int i) {
		idAmbito = i;
	}
	
	public String getClave(){
		return getId();
	}
	/**
	 * @return area
	 */
	public GenericCatalogBean getArea() {
		return area;
	}
	/**
	 * @param bean
	 */
	public void setArea(GenericCatalogBean bean) {
		area = bean;
	}

	public String toString(){
		return ReflectionToStringBuilder.toString(this);
	}

}
