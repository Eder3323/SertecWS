package com.telcel.gscrm.dicrm.sertec.vo;

import java.io.Serializable;
/**
 * Nahum Badillo Rubio
 * 10/01/2022
 * @author VEAFC9C
 * Obtener lo perfiles para saber a que sistema actualizar 
 *
 */

public class PerfiladorVO implements Serializable {
	private String region = null;
	private String tipoLinea = null;
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getTipoLinea() {
		return tipoLinea;
	}
	public void setTipoLinea(String tipoLinea) {
		this.tipoLinea = tipoLinea;
	}
	
	
}
