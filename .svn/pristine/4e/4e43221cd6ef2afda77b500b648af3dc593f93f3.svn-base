package com.sertec.gscrm.dicrm.sertec.dao;

import java.util.List;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.sap.functions.ZTCE_CAC_STATUS_SERIE;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;

public class SerieAD {

	/**
	 * Logger asociado a esta clase.
	 */
	private static Logger log = LogManager.getLogger(SerieAD.class);
	private static Object respuesta;
	
	public static List getEstatusSerieSAPSertec(String cveMaterial,
			String numeroSerie, OficinaDeVenta oficina) throws ECACException {
		ZTCE_CAC_STATUS_SERIE fStatus = new ZTCE_CAC_STATUS_SERIE();

		List dStatus;
		try {
			dStatus = fStatus.getStatusSerie(cveMaterial, numeroSerie, oficina);
			respuesta = fStatus.dameRespuesta();
		} catch (ECACException e) {
			respuesta = fStatus.dameRespuesta();
			throw e;
		}
		return dStatus;
	}
	
}
