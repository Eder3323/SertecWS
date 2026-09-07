package com.telcel.gscrm.dicrm.sertec.negocio;

import java.rmi.RemoteException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.TelcelUpPrepagoDAO;
import com.sertec.gscrm.dicrm.sertec.dao.UsrXmlDAO;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImei;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiProxy;
import com.telcel.gsa.dsaf.imeiccidws.ws.ConsultaIccidImeiSoapBindingStub;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.excepciones.KioskoException;

import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.SiapVO;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLUsrVO;
//import oracle.jdbc.driver.OracleTypes;
/**
 * @author NAHUM BADILLO RUBIO VEAFC9C
 * @version .
 *
 * @since 21/10/2020
 */
public class SiapService extends CommandService {

    //Declaraci�n de Variables
    private static Logger logger = LogManager.getLogger(SiapService.class);
    
  	
  	public SiapVO cambioImei(String region, String imeiNew, String telefono){
  		SiapVO respuesta = new SiapVO();
  		Connection conn = null;
		CallableStatement call = null;
		ResultSet rset = null;
		
		try {
			conn = getConexionSiap(Integer.valueOf(region));
		} catch (NumberFormatException e) {
			logger.debug("Error" + e.getMessage());
		} catch (KioskoException e) {
			logger.debug("Error" + e.getMessage());
		}
		
		try{
		//Crea la consulta
		call = conn.prepareCall("{CALL SP_CAMBIA_IMEI_CRM(?,?,?,?,?,?,?,?,?,?)}");
		call.setString(1, Settings.USUARIO_SIAP);
		call.setString(2, Settings.PASS_SIAP);
		call.setString(3, Settings.USUARIO_SIAP);
		call.setString(4, Settings.PASS_SIAP);
		call.setString(5, telefono);
		call.setString(6, imeiNew);
		call.setString(7, "10");
		/*call.registerOutParameter(8, OracleTypes.INTEGER);
		call.registerOutParameter(9, OracleTypes.VARCHAR);
		call.registerOutParameter(10, OracleTypes.VARCHAR);*/
		
		//Ejecuta consulta
		call.execute();
		
		Integer codigoError = call.getInt(8);
		String mensajeError = call.getString(9).trim() + " - " + StringUtils.substringBetween( call.getString(10), "<BODY>", "</BODY>").trim();
		logger.debug("Codigo error SIAP" +codigoError);
		if(codigoError!=100){
			respuesta.setAptoSiap(false);
			respuesta.setMensajeError(mensajeError);
			logger.debug("Error SIAP :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: mensajeError]");
  		}else{
  			respuesta.setAptoSiap(true);
  		}
		} catch (SQLException e) {
			logger.debug("Error" + e.getMessage());
		}
		
  		
  		return respuesta;
  	}
  	
  	public SiapVO productoTUP(String region, String operacion, String telefono){
  		SiapVO respuesta = new SiapVO();
  		Connection conn = null;
		CallableStatement call = null;
		ResultSet rset = null;
		
		try {
			conn = getConexionSiap(Integer.valueOf(region));
		} catch (NumberFormatException e) {
			logger.debug("Error" + e.getMessage());
		} catch (KioskoException e) {
			logger.debug("Error" + e.getMessage());
		}
		
		try{
		//Crea la consulta
		call = conn.prepareCall("{CALL SP_SERV_ADICIONALES_INT(?,?,?,?,?,?,?,?,?,?,?)}");
		call.setString(1, Settings.USUARIO_SIAP);
		call.setString(2, Settings.PASS_SIAP);
		call.setString(3, Settings.USUARIO_SIAP);
		call.setString(4, Settings.PASS_SIAP);
		call.setString(5, operacion);
		call.setString(6, telefono);
		call.setString(7, "45");
		call.setString(8, "0");
		/*call.registerOutParameter(9,OracleTypes.INTEGER);
		call.registerOutParameter(10,OracleTypes.VARCHAR);
		call.registerOutParameter(11,OracleTypes.VARCHAR);*/
		
		//Ejecuta consulta
		call.execute();
		
		Integer codigoError = call.getInt(8);
		String mensajeError = call.getString(9).trim() + " - " + StringUtils.substringBetween( call.getString(10), "<BODY>", "</BODY>").trim();
		if(codigoError!=100){
			respuesta.setAptoSiap(false);
			respuesta.setMensajeError(mensajeError);
			logger.debug("Error SIAP: :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: mensajeError]");
  		}else{
  			respuesta.setAptoSiap(true);
  		}
		} catch (SQLException e) {
			logger.debug("Error" + e.getMessage());
		}
		
  		
  		return respuesta;
  	}
  	
    

  	    
}
		
