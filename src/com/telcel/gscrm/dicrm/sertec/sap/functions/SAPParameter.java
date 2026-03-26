/*
 * e-CAC
 * Creado el Feb 28, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;

/**
 * e-CAC<br/>
 * Representa un par&aacute;metro de funci&oacute;n para SAP (tupla llave-valor.) 
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma 
 * Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class SAPParameter {
	
	/**
	 * El nombre del par&aacute;metro al que corresponde el valor.
	 */
	public String nombre;
	
	/**
	 * El valor del par&aacute;metro.
	 */
	public Object valor;
	
	/**
	 * Crea un par&aacute;metro de funci&oacute;n SAP.
	 * @param nombre El nombre. 
	 * @param valor El valor.
	 */
	public SAPParameter(String nombreCampo, Object valor){
		this.nombre = nombreCampo;
		this.valor = valor;
	}

    /**
     * Obtiene el nombre.
     * @return El nombre asociado.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el valor.
     * @return El valor.
     */
    public Object getValor() {
        return valor;
    }

    /**
     * Actualiza el nombre.
     * @param string El nuevo valor de <code>nombre</code>.
     */
    public void setNombre(String string) {
        nombre = string;
    }

    /**
     * Actualiza el valor.
     * @param object El nuevo valor.
     */
    public void setValor(Object object) {
        valor = object;
    }
    
    /* (no Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString(){
    	return new ReflectionToStringBuilder(this).toString();
    }
}