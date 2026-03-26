package com.telcel.gscrm.dicrm.sertec.negocio;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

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

import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.TelcelUpPrepagoVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLUsrVO;
/**
 * @author ANA MARÍA MILLAN GARCIA VEAXXE7
 * @version .
 *
 * @since 28/05/2020
 */
public class UsrXMLService extends CommandService {

    //Declaración de Variables
    private static Logger logger = LogManager.getLogger(UsrXMLService.class);
    private UsrXmlDAO usrxmlDAO = new UsrXmlDAO();
    
  	
  	
  	
    /**
     * Consultará la marca del usuario
     * @param cveUsuario
     * @return
     * @throws SQLException
     */
  	public XMLUsrVO cveMarca(String cveUsuario) throws SQLException {
  		XMLUsrVO marca= new XMLUsrVO();
  		Connection consertec=null;
  		try {
   			consertec = getConexion();
   		} catch (Exception e1) {
   			e1.printStackTrace();
   		}
		marca = usrxmlDAO.consultaMarcaUsr(consertec, cveUsuario);
		consertec.close();
		return marca;
	}
  	
  	public void actualizaFecha(String cveUsuario) throws SQLException {
  		String marca=null;
  		Connection consertec=null;
  		try {
   			consertec = getConexion();
   		} catch (Exception e1) {
   			e1.printStackTrace();
   		}
		usrxmlDAO.updateDate(consertec, cveUsuario);			
		consertec.close();		
	}
  	
  	public boolean usrExiste(String cveUsuario) throws SQLException {
  		boolean existe=false;
  		Connection consertec=null;
  		try {
   			consertec = getConexion();
   		} catch (Exception e1) {
   			e1.printStackTrace();
   		}
  		existe = usrxmlDAO.existeUser(consertec, cveUsuario);
		consertec.close();
		return existe;
	}

  	    
}
		
