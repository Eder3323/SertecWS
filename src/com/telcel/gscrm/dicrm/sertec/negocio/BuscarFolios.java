package com.telcel.gscrm.dicrm.sertec.negocio;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;
import com.telcel.gscrm.dicrm.sertec.util.Settings;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.OficinaDeVenta;
import com.telcel.gscrm.dicrm.sertec.vo.Usuario;

public class BuscarFolios {

	/** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(BuscarFolios.class);
	
    private ConsultaFolioService consultaFolioService = new ConsultaFolioService();
    
    private List listaFolios = null;
    
    FolioVO folioVO = new FolioVO();
    
    /**
     * M�todo que carga los catalogos necesarios a los mapas correspondientes.
     *
     * @return El nombre del result al que se va a redirigir.
     *
     * @see com.opensymphony.xwork2.ActionSupport#execute()
     */
    public String buscarFolios(Usuario usuario, OficinaDeVenta ofna, String noFolio, String esnImei, String numTel, 
    		String cliente, String fechaInicial, String fechaFinal) {
        log.debug("Entrando a buscarFolios()");

        try {
            //Llenamos el VO con los datos que se tengan
            folioVO.setFolio(noFolio);
            folioVO.setEsnImei(esnImei);  
            folioVO.setTelefono(numTel);
            folioVO.setCliente(cliente);

            log.debug("VALORES: {}", LogUtils.sanitize(esnImei));

            if (esnImei != null && !"".equals(esnImei)) {
                Calendar calendar = GregorianCalendar.getInstance();
                calendar.setTime(GregorianCalendar.getInstance().getTime());
                calendar.add(Calendar.DAY_OF_YEAR, -730);
                
                folioVO.setFechaAlta(calendar.getTime());
                folioVO.setFechaFinal(GregorianCalendar.getInstance().getTime());
                log.debug("FECHA INICIAL: " + folioVO.getFechaAlta());
                log.debug("FECHAS FINAL: " + folioVO.getFechaFinal());
                
            }
            
            if (fechaInicial != null && fechaFinal != null &&
            		!fechaInicial.equals("") && !fechaFinal.equals("")) {
               
                folioVO.setFechaAlta(DateUtil.stringToDateLarge(fechaInicial + " 00:00:00"));
                folioVO.setFechaFinal(DateUtil.stringToDateLarge(fechaFinal + " 23:59:59"));
                
                GregorianCalendar dateIni = new GregorianCalendar();
				dateIni.setTime(folioVO.getFechaAlta());
				GregorianCalendar dateFin = new GregorianCalendar();
				dateFin.setTime(folioVO.getFechaFinal());

				int dias = 0;
                if (dateIni.get(Calendar.YEAR) == dateFin.get(Calendar.YEAR)) {
                    dias = dateFin.get(Calendar.DAY_OF_YEAR) - dateIni.get(Calendar.DAY_OF_YEAR);
                } else {
                    int diasAnyo = dateIni.isLeapYear(dateIni.get(Calendar.YEAR)) ? 366 : 365;
                    int rangoAnyos = dateFin.get(Calendar.YEAR) - dateIni.get(Calendar.YEAR);
                    dias = (rangoAnyos * diasAnyo) + (dateFin.get(Calendar.DAY_OF_YEAR) - dateIni.get(Calendar.DAY_OF_YEAR));
                }
                if (dias > Settings.LIMITE_DIAS_FOLIOS) {
                    return "El numero de dias que comprende el intervalo de fechas es maximo de "+Settings.LIMITE_DIAS_FOLIOS+", vuelva a intentarlo";
                }
                               
                if (log.isDebugEnabled()) {
                    log.debug("execute() - La fecha Inicial que envia: " +
                        DateUtil.stringToDate(fechaInicial + " 00:00:00"));
                    log.debug("execute() - La fecha final que envia: " +
                        DateUtil.stringToDate(fechaFinal + " 23:59:59"));
                    log.debug("execute() - La fechaInicial transformada " + folioVO.getFechaAlta());
                    log.debug("execute() - La fechaFinal transformada: " + folioVO.getFechaFinal());
                }
            }
           
            log.debug("execute() - Filtros en folioVO: " + folioVO);

            // Consultamos que folios hacen martch en la BD
            listaFolios = consultaFolioService.consultarFoliosBD(folioVO);
                 
        } 
        catch (ECACException ex) {
            log.error("execute() - Error al utilizar el Servicio!", ex);

            return "execute() - Error al utilizar el Servicio! "+ex;
        }

        log.debug("Saliendo de buscarFolios()");

        return "success";
    }
    
    public String buscarFolio(String folio) {
        log.debug("Entrando a buscarFolio()");

        try {
            //Llenamos el VO con los datos que se tengan
            folioVO.setFolio(folio);

            // Consultamos que folios hacen martch en la BD
            listaFolios = consultaFolioService.consultarFolioUnico(folioVO);
                 
        } 
        catch (ECACException ex) {
            log.error("execute() - Error al utilizar el Servicio!", ex);

            return "execute() - Error al utilizar el Servicio! "+ex;
        }

        log.debug("Saliendo de buscarFolios()");

        return "success";
    }
    
    public String buscarFoliosBES(String esnImei) {
        log.debug("Entrando a buscarFoliosBES()");

        try {
            //Llenamos el VO con los datos que se tengan
            
            folioVO.setEsnImei(esnImei);  
            

            log.debug("VALORES: {}", LogUtils.sanitize(esnImei));
            
            if (esnImei != null && !"".equals(esnImei)) {
                Calendar calendar = GregorianCalendar.getInstance();
                calendar.setTime(GregorianCalendar.getInstance().getTime());
                calendar.add(Calendar.DAY_OF_YEAR, -730);
                
                folioVO.setFechaAlta(calendar.getTime());
                folioVO.setFechaFinal(GregorianCalendar.getInstance().getTime());
                log.debug("FECHA INICIAL: " + folioVO.getFechaAlta());
                log.debug("FECHAS FINAL: " + folioVO.getFechaFinal());
                
            }
            
            
            // Consultamos que folios hacen martch en la BD
            listaFolios = consultaFolioService.consultarFoliosBES(folioVO);
                 
        } 
        catch (ECACException ex) {
            log.error("execute() - Error al utilizar el Servicio!", ex);

            return "execute() - Error al utilizar el Servicio! "+ex;
        }

        log.debug("Saliendo de buscarFolios()");

        return "success";
    }

	public List getListaFolios() {
		return listaFolios;
	}

	public void setListaFolios(List listaFolios) {
		this.listaFolios = listaFolios;
	}
	
}
