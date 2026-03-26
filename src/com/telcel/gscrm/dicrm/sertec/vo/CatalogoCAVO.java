package com.telcel.gscrm.dicrm.sertec.vo;


import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


import java.io.Serializable;


/**
 * @author NAHUM BADILLO RUBIO - VEAFC9C
 * @since 10/01/2022
 * Define la clase DatosSap que se utiliza para almacenar los datos  extraidos desde una
 * consulta al Sistema Sap.
 */
public class CatalogoCAVO implements Serializable {
	
	 /**
	 * 
	 */
	private static final long serialVersionUID = 3938528980842193969L;

	/** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(CatalogoCAVO.class);
	
    private String cveMarcaM2k = null;
    private String descEquipoM2k = null;
    private String cveModeloM2k = null;
	public String getCveMarcaM2k() {
		return cveMarcaM2k;
	}
	public void setCveMarcaM2k(String cveMarcaM2k) {
		this.cveMarcaM2k = cveMarcaM2k;
	}
	public String getDescEquipoM2k() {
		return descEquipoM2k;
	}
	public void setDescEquipoM2k(String descEquipoM2k) {
		this.descEquipoM2k = descEquipoM2k;
	}
	public String getCveModeloM2k() {
		return cveModeloM2k;
	}
	public void setCveModeloM2k(String cveModeloM2k) {
		this.cveModeloM2k = cveModeloM2k;
	}	
    
    
}