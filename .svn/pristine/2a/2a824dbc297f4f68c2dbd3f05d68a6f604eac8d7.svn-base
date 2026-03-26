package com.telcel.gscrm.dicrm.sertec.negocio;
 
import java.sql.Connection;
import java.sql.SQLException;
 
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;
 
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.sertec.gscrm.dicrm.sertec.dao.FoliosDesbloqueoDAO;
import com.telcel.gscrm.dicrm.sertec.vo.PreFolioDesbloqueoVO;
 
public class PreFolioDesbloqueo extends CommandService{
    private static Logger logger = LogManager.getLogger(PreFolioDesbloqueo.class);
 
	FoliosDesbloqueoDAO foliosDesbloqueoDAO = new FoliosDesbloqueoDAO();
	PreFolioDesbloqueoVO preFolioDesbloqueoVO = new PreFolioDesbloqueoVO();
	public boolean consultaPreFolioDesbloqueo(String imeiPF) throws ECACException{
		logger.debug("consultaPreFolio() - Entra a consultaPreFolioDesbloqueo");
		boolean isThereAPrefolio=false;
		Connection consertec=null;
 
		try {
			consertec = getConexion();
			isThereAPrefolio = foliosDesbloqueoDAO.consultaBDPreFolioDesbloqueo(consertec, imeiPF);
		} catch (Exception e1) {
			throw new ECACException(e1, ECACException.DB_ERROR_CODE,
                    "Error en consultaPreFolio con el imei: " + 
                            imeiPF);
		}finally {
        	try {
				if (consertec != null) consertec.close();
			} catch (SQLException e2) {
				throw new ECACException(e2, ECACException.DB_ERROR_CODE,
	                    "Error en consultaPreFolio con el imei: " + 
	                            imeiPF);
			}
        }
 
        logger.debug("Sale del método consultaPreFolioDesbloqueo(): isThereAPrefolio" +isThereAPrefolio);
        return isThereAPrefolio;
	}
	public String insertaPreFolioDesbloqueo(String imei) throws ECACException{
		logger.debug("Entra a PreFolioDesbloqueo.insertaPreFolioDesbloqueo()");
		Connection consertec = null;
		String prefolio = "";
		boolean respuesta = false;
 
		preFolioDesbloqueoVO = generaNombrePrefolio();
		preFolioDesbloqueoVO.setIMEI(imei);
		try{
			consertec = getConexion();
		}catch(Exception e){
			e.printStackTrace();
		}
		try{
			consertec.setAutoCommit(false);
			respuesta = foliosDesbloqueoDAO.insertaBDRegistroDesbloqueo(consertec,preFolioDesbloqueoVO);
			consertec.commit();
			consertec.setAutoCommit(true);
		}catch(SQLException sqle){
			try{
				consertec.rollback();
			}catch(SQLException noRollback){
				sqle.setNextException(noRollback);
				throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
					"[ST:PFD-01] - " + ERROR_ROLLBACK);
			}
 
			throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
				"[ST:PFD-02] - " + ERROR_INSERTAR);
		}finally{
			System.out.println("Respuesta de insertaPreFolioDesbloqueo(): prefolio "+preFolioDesbloqueoVO.getPreFolio());
			try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
		}
 
		if(respuesta)
			prefolio = preFolioDesbloqueoVO.getPreFolio();
 
		logger.debug("Sale de PreFolioDesbloqueo.insertaPreFolioDesbloqueo()");
 
		return prefolio;
	}
 
	public PreFolioDesbloqueoVO generaNombrePrefolio(){
		logger.debug("Entra a PreFolioDesbloqueo.generaNombrePrefolio()");
 
		final String PREFIJO = "DESQ";
 
		Connection consertec = null;
		PreFolioDesbloqueoVO preFolioDesbloqueoVO = new PreFolioDesbloqueoVO();
		StringBuilder sbNombrePrefijo = new StringBuilder();
		String[] strFecha = new String[10];
		String[] strFechaDias = new String[10];
		String[] strFechaTiempo = new String[10];
 
		try{
			consertec = getConexion();
			preFolioDesbloqueoVO.setFechaalta(foliosDesbloqueoDAO.consultarFechaBD(consertec));
		}catch(Exception e){
			e.printStackTrace();
		}
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): "+preFolioDesbloqueoVO.getFechaalta());
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): "+preFolioDesbloqueoVO.getFechaalta());
		strFecha[0] = preFolioDesbloqueoVO.getFechaalta();
		// Se divide formato  por el espacio " " 
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): Después de reasignar strFecha[0]: "+strFecha[0]);
		strFecha = strFecha[0].split(" "); // DD/MM/YY HH24:mm:ss
		System.out.println("preFolioDesbloqueoVO.getFechaalta(): Después de reasignar strFecha: "+strFecha);
		strFechaDias[0] = strFecha[0]; // toma la parte DD/MM/YY
		strFechaTiempo[0] = strFecha[1]; // toma la parte HH24:mm:ss
 
		// se reasinga la división de los formatos en los mismos arreglos
		strFechaDias = strFechaDias[0].split("/"); 
		System.out.println("PreFolioDesbloqueo.generaNombrePrefolio() -> strFechaDias: "+strFechaDias);
		strFechaTiempo = strFechaTiempo[0].split(":");
		System.out.println("PreFolioDesbloqueo.generaNombrePrefolio() -> strFechaTiempo: "+strFechaTiempo);
 
		sbNombrePrefijo.append(PREFIJO + strFechaDias[0].substring(0) + strFechaDias[1] + strFechaDias[2]); //DESQDDMMYY
		sbNombrePrefijo.append(strFechaTiempo[0] + strFechaTiempo[1] + strFechaTiempo[2].substring(1)); //HH24:mm:s
		preFolioDesbloqueoVO.setPreFolio(sbNombrePrefijo.toString());
 
		logger.debug("Sale de PreFolioDesbloqueo.generaNombrePrefolio(): preFolioDesbloqueoVO.fechaalta: "+preFolioDesbloqueoVO.getFechaalta());
		logger.debug("Sale de PreFolioDesbloqueo.generaNombrePrefolio(): preFolioDesbloqueoVO.prefolio: "+preFolioDesbloqueoVO.getPreFolio());
 
		return preFolioDesbloqueoVO;
	}
 
	public boolean insertaRegistroDesbloqueo(String imei) throws ECACException{
		Connection consertec = null;
		boolean insertaRegistro = false;
 
		try{
			consertec = getConexion();
		}catch(Exception e){
			e.printStackTrace();
		}
 
		try{
			consertec.setAutoCommit(false);
			insertaRegistro = foliosDesbloqueoDAO.insertaBDRegistroDesbloqueo(consertec,preFolioDesbloqueoVO);
			consertec.commit();
			consertec.setAutoCommit(true);
		}catch(SQLException sqle){
			try{
				consertec.rollback();
			}catch(SQLException noReollback){
				sqle.setNextException(noReollback);
				throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
				"[ST:IRD-01] - "+ ERROR_ROLLBACK);
			}
 
			throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
			"[ST:IRD-02] - " + ERROR_INSERTAR);
		}finally{
			System.out.println("Respuesta de insertaRegistroDesbloqueo(): "+ insertaRegistro);
			try { if(consertec != null) consertec.close(); } catch(SQLException e) { e.printStackTrace(); }
		}
 
		return insertaRegistro;
	}
}