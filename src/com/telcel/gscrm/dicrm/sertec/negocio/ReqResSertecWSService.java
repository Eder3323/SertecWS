package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.ReqResSertecWSDAO;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.ReqResSertecWSVO;

public class ReqResSertecWSService extends CommandService {
	
	private static Logger logger = LogManager.getLogger(ReqResSertecWSService.class);
    private static final int MAX_REQ_RES_DB = 3900;
    private static final String TEXTO_TRUNCADO = "...[TRUNCADO PARA GUARDAR EN REQRESSERTECWS]";

    private ReqResSertecWSDAO reqResSertecWSDAO = new ReqResSertecWSDAO();

    public void insertarRequestResponse(ReqResSertecWSVO reqResSertecWSVO)
            throws ECACException {
        logger.debug("Entra a insertarRequestResponse()");
        Connection consertec = null;
        try {
            consertec = getConexion();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        try {
            consertec.setAutoCommit(false);

            // Evita ORA-12899 en columnas REQUEST/RESPONSE de REQRESSERTECWS
            if (reqResSertecWSVO != null) {
                String requestOriginal = reqResSertecWSVO.getRequest();
                String responseOriginal = reqResSertecWSVO.getResponse();

                reqResSertecWSVO.setRequest(truncarParaReqRes(requestOriginal));
                reqResSertecWSVO.setResponse(truncarParaReqRes(responseOriginal));

                logger.debug("insertarRequestResponse() - request length original: {}, guardado: {}",
                        requestOriginal != null ? requestOriginal.length() : 0,
                        reqResSertecWSVO.getRequest() != null ? reqResSertecWSVO.getRequest().length() : 0);

                logger.debug("insertarRequestResponse() - response length original: {}, guardado: {}",
                        responseOriginal != null ? responseOriginal.length() : 0,
                        reqResSertecWSVO.getResponse() != null ? reqResSertecWSVO.getResponse().length() : 0);
            }

            reqResSertecWSDAO.insertarReqRes(consertec, reqResSertecWSVO);
            consertec.commit();
            consertec.setAutoCommit(true);

        } catch (SQLException sqle) {
            try {
                consertec.rollback();
            } catch (SQLException noRollBack) {
                sqle.setNextException(noRollBack);
                throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                        "[ST:ICS_IC-01] - " + ERROR_ROLLBACK);
            }

            throw new ECACException(sqle, ECACException.DB_ERROR_CODE,
                    "[ST:ICS_IC-02] - " + ERROR_ACTUALIZAR);

        } finally {
            try {
                if (consertec != null) {
                    consertec.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        logger.debug("Termina Exitosamente insertarRequestResponse()");
    }

        private String truncarParaReqRes(String valor) {
            if (valor == null) {
                return null;
            }
            if (valor.length() <= MAX_REQ_RES_DB) {
                return valor;
            }
            int limite = MAX_REQ_RES_DB - TEXTO_TRUNCADO.length();
            if (limite <= 0) {
                return valor.substring(0, MAX_REQ_RES_DB);
            }
            return valor.substring(0, limite) + TEXTO_TRUNCADO;
        }

}
