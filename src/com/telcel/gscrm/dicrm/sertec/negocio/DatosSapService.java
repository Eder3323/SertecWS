package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.List;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.MaterialAD;
import com.sertec.gscrm.dicrm.sertec.dao.MedicionDAO;
import com.sertec.gscrm.dicrm.sertec.dao.ProveedorDAO;
import com.sertec.gscrm.dicrm.sertec.dao.SerieAD;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.DatosSapVO;
import com.telcel.gscrm.dicrm.sertec.vo.DatosStatusSerie;
import com.telcel.gscrm.dicrm.sertec.vo.Material;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;


public class DatosSapService extends CommandService {

    private Logger logger = LogManager.getLogger(this.getClass());
	
    private MedicionDAO medicionDAO = new MedicionDAO();
    private ProveedorDAO proveedorDAO = new ProveedorDAO();
    
    /**
     * M�todo que permite realizar la consulta del estatus de Esn en Sap
     *
     * @param esnImei Cadena con el Esn/Imei que se va a buscar en Sap
     * @param oficinaDeVenta clave de la oficina de ventas
     *
     * @return lista con los DatosSapVO que tienen la informaci�n traida de Sap  usando los m�todos
     *         de E-cac
     *
     * @throws ECACException Excepci�n de Ecac
     */
    @SuppressWarnings("unchecked")
	public List consultarSapEcac(String esnImei, OficinaDeVenta oficinaDeVenta)
        throws ECACException, Exception {
        logger.debug("consultarSapEcac() - Entra a consultaSapEcac");
        List consultaSapEcac = new LinkedList();
        List listDatosSap = new LinkedList();
        DatosSapVO datosSapVO = new DatosSapVO();
        Connection conOracle = null;
        datosSapVO.setHistoricoSap("Si");
        boolean reemplazaMat = false;
    	
        try {
        	String imeiCorregido = "";
        	if (esnImei.length() == 12) {
        		imeiCorregido = esnImei.substring(0, 12);
        	} else if (esnImei.length() > 14) {
        		imeiCorregido = esnImei.substring(0, 15);
        	}
            //int id_Medicion = medicionDAO.inicio(Settings.MS_SAP_VALIDA_GARANTIA, imeiCorregido);
        	
                 	try {
                 		listDatosSap = SerieAD.getEstatusSerieSAPSertec(null, imeiCorregido, oficinaDeVenta);
                 		reemplazaMat = false;
                 	} catch (ECACException geg) {
                 		//logger.debug(">>>>> La lista de datpos SAp es: "+listDatosSap+" CodigoError: "+ge.getCodigoError());
                 		if (geg.getCodigoError() == 3) {
                 			datosSapVO.setComentarioSap("NO SE ENCONTRO INFORMACION EN SAP");
                 			datosSapVO.setHistoricoSap("No");
                 		} else {
                 			datosSapVO.setComentarioSap("ERROR: NO SE PUDO CONSULTAR EN SAP");
                 		}
                 	}                
            
            //medicionDAO.fin(id_Medicion);
            
            if ((listDatosSap == null) || (listDatosSap.size() == 0)) {
                logger.debug("consultarSapEcac() - No hay datos de SAP del ESN::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: esnImei]");
                datosSapVO.setHistoricoSap("No");
            } 
            else {
                logger.debug("consultarSapEcac() - Datos de SAP correctos del ESN::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: esnImei]");
                DatosStatusSerie datosStatusSerie = (DatosStatusSerie) listDatosSap.get(0);
                logger.debug("consultarSapEcac() - datosStatusSerie recibido correctamente");
                datosSapVO.setEsnImei(esnImei);
                datosSapVO.setFechaFacturacion(datosStatusSerie.getFechaFactura());
                datosSapVO.setNumFactura(datosStatusSerie.getFolioFactura());
                datosSapVO.setDescMarca(datosStatusSerie.getDescMaterial());
                datosSapVO.setCveProveedor(datosStatusSerie.getCveProveedor());
                datosSapVO.setDescMaterial(datosStatusSerie.getDescMaterial());                    
                datosSapVO.setAlmacen(datosStatusSerie.getCveAlmacen() + "  "+ datosStatusSerie.getDescAlmacen());

                if ((datosSapVO.getCveProveedor() != null) &&
                         !(datosSapVO.getCveProveedor().equals(""))) {
                    datosSapVO.setDescProveedor(consultarDescProveedor(datosSapVO.getCveProveedor()));
                }
                logger.debug("consultarSapEcac() - CveProveedor:" + datosStatusSerie.getCveProveedor());

                    if (datosStatusSerie.getDescStatus() != null) {
                        if (datosStatusSerie.getDescStatus().length() > 60) {
                            datosSapVO.setEstatusSerie(
                                    datosStatusSerie.getDescStatus().substring(0, 59));
                        } 
                        else {
                            datosSapVO.setEstatusSerie(datosStatusSerie.getDescStatus());
                        }
                    }
                    
                    if (datosStatusSerie.getDescOficinaDeVentas() != null) {
                        if (datosStatusSerie.getDescOficinaDeVentas().length() > 60) {
                            datosSapVO.setVendido(datosStatusSerie.getDescOficinaDeVentas().substring(0,59));
                        }
                        else {
                            datosSapVO.setVendido(datosStatusSerie.getDescOficinaDeVentas());
                        }
                    }
                    
                    if (datosStatusSerie.getCveMaterial() != null){
                    	//Conexion a Oracle
                		try {
                			conOracle = getConexion();
                		} catch (Exception e1) {
                			e1.printStackTrace();
                		}
                		
                		Material mat = new Material();
                		
                		if (reemplazaMat) {
                			String nuevoMaterial = MaterialAD.getNuevoMaterial(conOracle, datosStatusSerie.getCveMaterial());
                			NumberFormat formato = new DecimalFormat("000000000000000000");
                            String materialFormateado = formato.format(Double.parseDouble(nuevoMaterial));
                            mat = MaterialAD.getInstance(conOracle, materialFormateado);
                            if (mat != null) {
                                datosSapVO.setDescModelo(mat.getModelo());
                                datosSapVO.setCveModelo(mat.getModelo());
                                datosSapVO.setCveMarca(mat.getMarca().getClave());
                                datosSapVO.setDescMarca(mat.getMarca().getDescripcion());
                                datosSapVO.setMaterial(nuevoMaterial);
                            } else {
                            	datosSapVO.setMaterial(nuevoMaterial);
                            }
                		} else {
                			NumberFormat formato = new DecimalFormat("000000000000000000");
                            String materialFormateado = formato.format(Double.parseDouble(datosStatusSerie.getCveMaterial()));
                			mat = MaterialAD.getInstance(conOracle, materialFormateado);
                            if (mat != null) {
                                datosSapVO.setDescModelo(mat.getModelo());
                                datosSapVO.setCveModelo(mat.getModelo());
                                datosSapVO.setCveMarca(mat.getMarca().getClave());
                                datosSapVO.setDescMarca(mat.getMarca().getDescripcion());
                                datosSapVO.setMaterial(datosStatusSerie.getCveMaterial());
                            } else {
                            	datosSapVO.setMaterial(datosStatusSerie.getCveMaterial());
                            }
                		}
	
                    }
                  
                    if ((datosSapVO.getEsnImei() == null) || (datosSapVO.getNumFactura() == null) ||
                            (datosSapVO.getFechaFacturacion() == null) ||
                            (datosSapVO.getCveModelo() == null) || (datosSapVO.getCveMarca() == null)) {
                        datosSapVO.setComentarioSap("NO SE ENTRARON TODOS LOS DATOS EN SAP");
                        
                    }
            }
        } 
        catch (ECACException ge) {
            if (ge.getCodigoError() == 3) {
                datosSapVO.setComentarioSap("NO SE ENCONTRO INFORMACION EN SAP");
                datosSapVO.setHistoricoSap("No");
            }
            else {
                datosSapVO.setComentarioSap("ERROR: NO SE PUDO CONSULTAR EN SAP");
            }
        }
        finally{
        	if (conOracle != null) conOracle.close();
        }

        consultaSapEcac.add(datosSapVO);
        logger.debug("consultarSapEcac() - Conexion cerrada 1...");

        return consultaSapEcac;
    }
	
    /**
     * Metodo para realizar la b�squeda de una Marca
     *
     * @param cveProveedor proveedor a buscar
     *
     * @return String: Cadena con la descripci�n
     *
     * @throws ECACException Excepci�n de Ecac
     */
    public String consultarDescProveedor(String cveProveedor)
        throws ECACException {
        logger.debug("Entrando al m�todo consultarDescProveedor()");

        String descProveedor = null;
        Connection conSertec=null;
		try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            descProveedor = (String) proveedorDAO.consultarDescripcionProv(conSertec, cveProveedor);
        } 
        catch (SQLException e) {
            throw new ECACException(e, ECACException.DB_ERROR_CODE,
                "[ST:DSS_CDP-01] - " + ERROR_CONSULTAR);
        } 
        finally {
        	try {
				if (conSertec != null) conSertec.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
        }

        logger.debug("consultarDescProveedor()--cveProveedor: " + cveProveedor);

        return descProveedor;
    }
    
}
