package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Random;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.FoliosDAO;
import com.sertec.gscrm.dicrm.sertec.dao.HistoricoEstatusDAO;
import com.sertec.gscrm.dicrm.sertec.dao.NumeroFolio;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.DatVO;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.HistoricoEstatusVO;

public class InsertFolioService extends CommandService {

    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(InsertFolioService.class);
	
    private NumeroFolio numeroFolio = new NumeroFolio();
    private FoliosDAO foliosDAO = new FoliosDAO();
    private HistoricoEstatusDAO historicoEstatusDAO = new HistoricoEstatusDAO();
    
    /**
     * M�todo que permite insertar un folio
     * @param folioVO : Objeto Folio el cual trae todos los valores del folio a Insertar
     * @param diferenciaHoraria Diferencia Horaria con R9
     *
     * @return Regresa una Cadena con el numero de folio insertado
     *
     * @throws ECACException Excepci�n de Ecac
     */
    public Object insertarFolio(FolioVO folioVO, Integer diferenciaHoraria) throws ECACException {
        logger.debug("insertFolio() - Entra a insertFolio() :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioVO.toString()]");
        String estatusFolio = "1002";
        if (diferenciaHoraria == null) {
            logger.error("diferenciaHoraria viene null");
        }
        folioVO.setDiferenciaHoraria(diferenciaHoraria.intValue());
        String numFolioTemp = insertarFolioAux(folioVO, estatusFolio);
        return numFolioTemp;
    }

    public Object insertarFolioTradeIn(FolioVO folioVO, Integer diferenciaHoraria) throws ECACException {
        logger.debug("insertFolio() - Entra a insertarFolioTradeIn() :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioVO.toString()]");
        String estatusFolio = "984"; //Estatus Pendiente Trade In
        folioVO.setDiferenciaHoraria(diferenciaHoraria.intValue());
        String numFolioTemp = insertarFolioAuxTradeIn(folioVO, estatusFolio);

        return numFolioTemp;
    }
    
    
    /**
     * M�todo que permite insertar un folio Telcel Up
     * @param folioVO : Objeto Folio el cual trae todos los valores del folio a Insertar
     * @param diferenciaHoraria Diferencia Horaria con R9
     *
     * @return Regresa una Cadena con el numero de folio insertado
     *
     * @throws ECACException Excepci�n de Ecac
     */
    public Object insertarFolioTelcelUp(FolioVO folioVO, Integer diferenciaHoraria) throws ECACException {
        logger.debug("insertFolio() - Entra a insertFolio()" + folioVO.toString());
        String estatusFolio = "1084";
        folioVO.setDiferenciaHoraria(diferenciaHoraria.intValue());
        String numFolioTemp = insertarFolioAux(folioVO, estatusFolio);

        return numFolioTemp;
    }
    
    /**
     * M�todo que permite insertar un folio PMT
     * @param folioVO : Objeto Folio el cual trae todos los valores del folio a Insertar
     * @param diferenciaHoraria Diferencia Horaria con R9
     *
     * @return Regresa una Cadena con el numero de folio insertado
     *
     * @throws ECACException Excepci�n de Ecac
     */
    public Object insertarFolioEspecialPMT(FolioVO folioVO, Integer diferenciaHoraria) throws ECACException {
        logger.debug("insertFolio() - Entra a insertFolio()" + folioVO.toString());
        String estatusFolio = "1087";
        folioVO.setDiferenciaHoraria(diferenciaHoraria.intValue());
        String numFolioTemp = insertarFolioAux(folioVO, estatusFolio);

        return numFolioTemp;
    }
	
    /**
     * Se utiliza para insertar un folio
     *
     * @param folioVO
     * @param estatusFolio
     *
     * @return n�mero de folio insertado
     *
     * @throws NumberFormatException
     * @throws ECACException
     */
    private String insertarFolioAux(FolioVO folioVO, String estatusFolio)
        throws ECACException {
        logger.debug("insertarFolioAux() - Entra a insertarFolioAux()");
        if (folioVO.getDiferenciaHoraria() == null) {
            //diferenciaHoraria venía null, se asigna 0
            folioVO.setDiferenciaHoraria(0);
        }
        String folioInsertado = null;

        folioVO.setNip(Integer.valueOf(getNumeroNip()));

        String numFolioTemp = null;
        String descripcionEstatus = null;

        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            consertec.setAutoCommit(false);
            numFolioTemp = numeroFolio.getNumeroFolio(consertec, folioVO.getCveOficinaDeVentas(),
                    folioVO.getRegion());
            if(folioVO.getComentarioAsesoria()!=null || folioVO.getCveTipoAsesoria()!=null){            	
            	numFolioTemp = ("S" + numFolioTemp.substring(1, numFolioTemp.length()));            	
            	folioVO.setIdEstatus(1074);
            	estatusFolio = String.valueOf(1074);
            	
            }
            if (numFolioTemp == null) {
                throw new ECACException(
                        new SQLException("No existe configuración de folio para CAC: "
                                + folioVO.getCveOficinaDeVentas()
                                + ", region: " + folioVO.getRegion()),
                        ECACException.DB_ERROR_CODE,
                        "[ST:IFS_IFA-03] - No se pudo generar el folio para la oficina "
                                + folioVO.getCveOficinaDeVentas()
                );
            }
            folioVO.setFolio(numFolioTemp);
            logger.debug("insertarFolioAux() - folio seteado :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioVO.getFolio(]");
            if (folioVO.getFechaAlta() == null) {
                folioVO.setFechaAlta(
                        DateUtil.getFechaActualDate(folioVO.getDiferenciaHoraria().intValue())
                );
            }
            logger.debug("insertarFolioAux() - fechaAlta seteada: :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioVO.getFechaAlta()]");
           folioInsertado = (String) foliosDAO.insertar(consertec, folioVO);

            if (folioInsertado != null) {
                HistoricoEstatusVO historicoEstatusVo = new HistoricoEstatusVO();
                historicoEstatusVo.setFolio(folioVO.getFolio() );

                historicoEstatusVo.setDiferenciaHoraria(folioVO.getDiferenciaHoraria().intValue());
                historicoEstatusVo.setIdEstatus(Integer.valueOf(estatusFolio));
                historicoEstatusVo.setUsuario(folioVO.getUsuarioAlta());

                if (estatusFolio.equals("1002") || estatusFolio.equals("4002")) {
                	if (folioVO.getFechaActivacion() == null){
                		descripcionEstatus = "Pendiente a revisión";
                	} else {
                		descripcionEstatus =folioVO.getFechaActivacion()+":Fec.Act.IMEI. Pendiente a revisión";
                	}
                } 
                else if (estatusFolio.equals("1074")) {
                    descripcionEstatus = "Registro Asesoria";
                }else if (estatusFolio.equals("1084")) {
                    descripcionEstatus = "Bendeficio Telcel Up";
                }else if (estatusFolio.equals("1087")) {
                    descripcionEstatus = "ESTE EQUIPO CUENTA CON UNA PÓLIZA DE PROTECCIÓN MÓVIL TELCEL";
                }else{
                	descripcionEstatus = "ORDEN CAPTURADA";
                }

                historicoEstatusVo.setComentario(descripcionEstatus);
                historicoEstatusVo.setFechaHistorico(
                        DateUtil.getFechaActualDate(historicoEstatusVo.getDiferenciaHoraria()));

                logger.debug("insertarFolioAux() - historicoEstatusVo: " +
                    historicoEstatusVo.toString());

                //Inserta el Historico de Estatus
                historicoEstatusDAO.insertar(consertec, historicoEstatusVo);
                if(folioVO.getFolio().startsWith("S")){
                	String otroFolio = ("M" + folioVO.getFolio().substring(1, numFolioTemp.length()));
                	numeroFolio.setConsecutivo(consertec, otroFolio);
                }else{
                	numeroFolio.setConsecutivo(consertec, folioVO.getFolio());
                }
            }

            consertec.commit();
            consertec.setAutoCommit(true);
        } 
        catch (SQLException sqle) {
            logger.debug("ERROR SQL en insertarFolioAux - folio:: DATO NO IMPRIMIBLE POR VERACODE [variable omitida:  folioVO.getFolio(),sqle]");
            try {
            	consertec.rollback();
            } 
            catch (SQLException noRollBack) {
                sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:IFS_IFA-01] - " + ERROR_ROLLBACK);
            }

            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:IFS_IFA-02] - " + "Error al insertar El folio " + numFolioTemp);

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } finally {
        	try {
				if (consertec != null) consertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
        }
        logger.debug("Sale de insertarFolioAux()");

        return numFolioTemp;
    }

    private String insertarFolioAuxTradeIn(FolioVO folioVO, String estatusFolio)
            throws ECACException {
        logger.debug("insertarFolioAuxTradeIn() - Entra a insertarFolioAuxTradeIn()");

        String folioInsertado = null;

        folioVO.setNip(Integer.valueOf(getNumeroNip()));

        String numFolioTemp = null;
        String descripcionEstatus = null;

        Connection consertec=null;
        try {
            consertec = getConexion();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        try {
            consertec.setAutoCommit(false);
            numFolioTemp = numeroFolio.getNumeroFolio(consertec, folioVO.getCveOficinaDeVentas(),
                    folioVO.getRegion());


            folioVO.setFolio(numFolioTemp);
            logger.debug("insertarFolioAuxTradeIn() - numFolioTemp::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida:  numFolioTemp]");

            if (folioVO.getFechaAlta() == null) {
                folioVO.setFechaAlta(
                        DateUtil.getFechaActualDate(folioVO.getDiferenciaHoraria().intValue())
                );
            }

            folioInsertado = (String) foliosDAO.insertar(consertec, folioVO);
            logger.debug("insertarFolioAuxTradeIn() - Folio a Insertar: ::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida:  folioVO.getFolio()]");

            if (folioInsertado != null) {
                HistoricoEstatusVO historicoEstatusVo = new HistoricoEstatusVO();
                historicoEstatusVo.setFolio(folioVO.getFolio());

                historicoEstatusVo.setDiferenciaHoraria(folioVO.getDiferenciaHoraria().intValue());
                historicoEstatusVo.setIdEstatus(Integer.valueOf("1002"));
                historicoEstatusVo.setUsuario(folioVO.getUsuarioAlta());

                descripcionEstatus = "Pendiente a revisión por Trade In";

                historicoEstatusVo.setComentario(descripcionEstatus);
                historicoEstatusVo.setFechaHistorico(
                        DateUtil.getFechaActualDate(historicoEstatusVo.getDiferenciaHoraria()));
                logger.debug("insertarFolioAux() - historicoEstatusVo:::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida:  historicoEstatusVo.toString()]");

                //Inserta el Historico de Estatus
                historicoEstatusDAO.insertar(consertec, historicoEstatusVo);

                if(folioVO.getFolio().startsWith("S")){
                    String otroFolio = ("M" + folioVO.getFolio().substring(1, numFolioTemp.length()));
                    numeroFolio.setConsecutivo(consertec, otroFolio);
                }else{
                    numeroFolio.setConsecutivo(consertec, folioVO.getFolio());
                }
            }

            consertec.commit();
            consertec.setAutoCommit(true);
        }
        catch (SQLException sqle) {

            try {
                consertec.rollback();
            }
            catch (SQLException noRollBack) {
                sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                        "[ST:IFS_IFA-01] - " + ERROR_ROLLBACK);
            }

            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:IFS_IFA-02] - " + "Error al insertar El folio " + numFolioTemp);

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (consertec != null) consertec.close();
            } catch (SQLException e) {
                // TODO Bloque catch generado automáticamente
                e.printStackTrace();
            }
        }
        logger.debug("Sale de insertarFolioAux()");

        return numFolioTemp;
    }
    /**
     * Metodo que genera un numero aleatorio para el Nip del Folio.
     *
     * @return Regresa una Cadena con un numero Nip Generado de forma aleatoria
     */
    public String getNumeroNip() {
        int retorno;
              
        retorno = (int)(hashCode()* 100) + (1001 * 2);

        return String.valueOf(retorno).substring(0, 4);
    }
    public Object insertarFolioDat(FolioVO folioVO, Integer diferenciaHoraria, DatVO datObj) throws ECACException {
        logger.debug("insertFolio() - Entra a insertFolio()" + folioVO.toString());
        String estatusFolio = "8002";
        folioVO.setDiferenciaHoraria(diferenciaHoraria.intValue());
        String numFolioTemp = insertarFolioDatAux(folioVO, estatusFolio, datObj);
        return numFolioTemp;
    }
    private String insertarFolioDatAux(FolioVO folioVO, String estatusFolio, DatVO datObj)

            throws ECACException {

            logger.debug("insertarFolioAux() - Entra a insertarFolioAux()");
 
            String folioInsertado = null;
 
            folioVO.setNip(Integer.valueOf(getNumeroNip()));
 
            String numFolioTemp = null;

            String descripcionEstatus = null;
 
            Connection consertec=null;

    		try {

    			consertec = getConexion();

    		} catch (Exception e1) {

    			e1.printStackTrace();

    		}
 
            try {

                consertec.setAutoCommit(false);

                numFolioTemp = numeroFolio.getNumeroFolio(consertec, folioVO.getCveOficinaDeVentas(), folioVO.getRegion());                                

                numFolioTemp = ("D" + numFolioTemp.substring(1, numFolioTemp.length()));       

                folioVO.setFolio(numFolioTemp);

                logger.debug("insertarFolioAux() - numFolioTemp: :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: numFolioTemp]");
                folioInsertado = (String) foliosDAO.insertarDat(consertec, folioVO,datObj);

                logger.debug("insertarFolioAux() - Folio a Insertar :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: folioVO.getFolio()]");
                if (folioInsertado != null) {

                    HistoricoEstatusVO historicoEstatusVo = new HistoricoEstatusVO();

                    historicoEstatusVo.setFolio(folioVO.getFolio());
 
                    historicoEstatusVo.setDiferenciaHoraria(folioVO.getDiferenciaHoraria().intValue());

                    historicoEstatusVo.setIdEstatus(Integer.valueOf(estatusFolio));

                    historicoEstatusVo.setUsuario(folioVO.getUsuarioAlta());
 
                    descripcionEstatus ="Equipo recibido del DAT";                  
 
                    historicoEstatusVo.setComentario(descripcionEstatus);

                    historicoEstatusVo.setFechaHistorico(DateUtil.getFechaActualDate(historicoEstatusVo.getDiferenciaHoraria()));
 
                    logger.debug("insertarFolioAux() - historicoEstatusVo: " + historicoEstatusVo.toString());
 
                    //Inserta el Historico de Estatus

                    historicoEstatusDAO.insertar(consertec, historicoEstatusVo);                                

                    if(folioVO.getFolio().startsWith("D")){

                    	String otroFolio = ("M" + folioVO.getFolio().substring(1, numFolioTemp.length()));

                    	numeroFolio.setConsecutivo(consertec, otroFolio);

                    }else{

                    	numeroFolio.setConsecutivo(consertec, folioVO.getFolio());

                    }

                }
 
                consertec.commit();

                consertec.setAutoCommit(true);

            } 

            catch (SQLException sqle) {
 
                try {

                	consertec.rollback();

                } 

                catch (SQLException noRollBack) {

                    sqle.setNextException(noRollBack);

                    throw new ECACException(sqle, ECACException.DB_ERROR_CODE,

                        "[ST:IFS_IFA-01] - " + ERROR_ROLLBACK);

                }
 
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,

                        "[ST:IFS_IFA-02] - " + "Error al insertar El folio " + numFolioTemp);
 
            } 

            finally {

            	try {

    				if (consertec != null) consertec.close();

    			} catch (SQLException e) {

    				// TODO Bloque catch generado autom�ticamente

    				e.printStackTrace();

    			}

            }

            logger.debug("Sale de insertarFolioAux()");
 
            return numFolioTemp;

        }
 
}
