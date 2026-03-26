/*
 * Creado el 18/05/2006
 */
package com.telcel.gscrm.dicrm.sertec.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;


/**
 * Clase que contiene métodos que ayudan en el manejo de Fechas.
 * Como métodos para convertir fechas a cadenas y cadenas a fechas.
 *
 * @author David Hernández Ortega - VIB2FED
 * @author Gabriel García Méndez
 * @version 1.0
 *
 * @since 18/05/2006
 */
public abstract class DateUtil {
    
    /** Variable para el log de la consola */
    private static Logger logger = LogManager.getLogger(DateUtil.class);

    private static final long UNA_HORA = 3600000;
    
    /**
     * Método que regresa la fecha actual del sistema con el formato dd/MM/yyyy hh:mm:ss.
     *
     * @param diferenciaHoraria Entero con la diferencia horaria correspondiente a la Oficina de
     *                          Ventas en la que se encuentra firmado el usuario.
     * 
     * @return String con la fecha actual en el formato dd/MM/yyyy hh:mm:ss.
     */
    public static String getDateLarge(Integer diferenciaHoraria) {
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return dateFormatter.format(DateUtil.getFechaActualDate(diferenciaHoraria));
    }

    /**
     * Método que regresa la fecha actual del sistema.
     * 
     * @param diferenciaHoraria Entero con la diferencia horaria correspondiente a la Oficina de
     *                          Ventas en la que se encuentra firmado el usuario.
     *
     * @return Date con la fecha actual.
     */
    public static Date getFechaActualDate(Integer diferenciaHoraria) {
        return new Date(getFechaActualMillis(diferenciaHoraria));
    }

    /**
     * Método que regresa la fecha actual del sistema en currentTimeMillis.
     * @param diferenciaHoraria Entero con la diferencia horaria correspondiente a la Oficina de
     *                          Ventas en la que se encuentra firmado el usuario.
     *
     * @return long con la fecha actual en currentTimeMillis de acuerdo a la Zona Horaria.
     */
    public static long getFechaActualMillis(Integer diferenciaHoraria) {
        long tiempoDeZonaHorariaR9 = System.currentTimeMillis();
        long tiempoAjusteZonaHoraria = (diferenciaHoraria != null ?
                diferenciaHoraria.longValue() : 0) * UNA_HORA;
        long tiempoAjustadoPorZonaHoraria = tiempoDeZonaHorariaR9 - tiempoAjusteZonaHoraria;
        return tiempoAjustadoPorZonaHoraria;
    }

    /**
     * Método que regresa la fecha actual del sistema con el formato yyyy-MM-dd.
     *
     * @param diferenciaHoraria Entero con la diferencia horaria correspondiente a la Oficina de
     *                          Ventas en la que se encuentra firmado el usuario.
     * 
     * @return String con la fecha actual en el formato yyyy-MM-dd.
     */
    public static String getFechaActualAMD(Integer diferenciaHoraria) {
        SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormatter.format(DateUtil.getFechaActualDate(diferenciaHoraria));
    }

    /**
     * Método que regresa la fecha actual del sistema con el formato dd/MM/yyyy.
     *
     * @param diferenciaHoraria Entero con la diferencia horaria correspondiente a la Oficina de
     *                          Ventas en la que se encuentra firmado el usuario.
     * 
     * @return String con la fecha actual en el formato dd/MM/yyyy.
     */
    public static String getFechaActualDMA(Integer diferenciaHoraria) {
        SimpleDateFormat formateador = new SimpleDateFormat("dd/MM/yyyy");
        return formateador.format(DateUtil.getFechaActualDate(diferenciaHoraria));
    }

    /**
     * Método que convierte un String con el formato dd/MM/yyy al formato yyyy-MM-dd.
     *
     * @param fecha String con la fecha a convertir.
     *
     * @return String con la fecha convertida al formato yyyy-MM-dd.
     */
    public static String diagonalesAGuiones(String fecha) {
        String fechaArm = null;

        if ((fecha != null) && !"".equals(fecha.trim())) {
            String day = fecha.substring(0, 2);
            String month = fecha.substring(3, 5);
            String year = fecha.substring(6, 10);
            fechaArm = year + "-" + month + "-" + day;
        }

        return fechaArm;
    }

    /**
     * Método que convierte un String con el formato yyyy-MM-dd al formato dd/MM/yyyy.
     *
     * @param fecha String con la fecha a convertir.
     *
     * @return String con la fecha convertida al formato dd/MM/yyyy.
     */
    public static String guionesADiagonales(String fecha) {
        String fechaArm = null;

        if ((fecha != null) && !"".equals(fecha.trim())) {
            String year = fecha.substring(0, 4);
            String month = fecha.substring(5, 7);
            String day = fecha.substring(8, 10);
            fechaArm = day + "/" + month + "/" + year;
        }

        return fechaArm;
    }
    
    /**
     * Método que regresa el mes actual.
     * 
     * @return String con el mes actual.
     */
    public static String mesActual() {
        SimpleDateFormat formateador = new SimpleDateFormat("MM");
        // No nos interesa enviarle la diferencia horaria, ya que sólo queremos el mes.
        String mes = formateador.format(DateUtil.getFechaActualDate(null));
        logger.debug("Saliendo de mesActual(), con mes: " + mes);
        return mes;
    }
    
    /**
     * Método que en base al mes (1 - 12) te dice el año que le corresponde de acuerdo a la fecha
     * actual.
     * En el caso de que el mes sea diciembre, valida la fecha actual y si es diciembre
     * regresa el año actual; si es enero, regresará un año anterior al de la fecha actual.
     * 
     * @param mes String con el número de mes a saber el año.
     * 
     * @return String con el año corresponiente al mes.
     */
    public static String anioDelMes(String mes) {
        logger.debug("Entrando a anioDelMes() - mes: " + mes);
        SimpleDateFormat formateador = new SimpleDateFormat("MM/yyyy");
        // No nos interesa enviarle la diferencia horaria, ya que sólo queremos el mes y año.
        String mesAnio = formateador.format(DateUtil.getFechaActualDate(null));
        String month = mesAnio.substring(0, 2);
        String year = mesAnio.substring(3);
        if (Integer.parseInt(mes) > 11 && Integer.parseInt(month) < 2) {
            year = "" + (Integer.parseInt(year) - 1);
        }
        logger.debug("Saliendo de anioDelMes(), con año: " + year);
        return year;
    }
    
    /**
     * Método que regresa la descripción del mes correspondiente al número (1 - 12).
     * 
     * @param idMes Número de mes.
     * 
     * @return String con la descripción del mes.
     */
    public static String obtenerDescripcionMes(String idMes) {
        String descripcion = "";
        int id = idMes != null ? Integer.parseInt(idMes) : 13;
        switch (id) {
            case 1:
                descripcion  = "ENERO";
                break;
            case 2:
                descripcion  = "FEBRERO";
                break;
            case 3:
                descripcion  = "MARZO";
                break;
            case 4:
                descripcion  = "ABRIL";
                break;
            case 5:
                descripcion  = "MAYO";
                break;
            case 6:
                descripcion  = "JUNIO";
                break;
            case 7:
                descripcion  = "JULIO";
                break;
            case 8:
                descripcion  = "AGOSTO";
                break;
            case 9:
                descripcion  = "SEPTIEMBRE";
                break;
            case 10:
                descripcion  = "OCTUBRE";
                break;
            case 11:
                descripcion  = "NOVIEMBRE";
                break;
            case 12:
                descripcion  = "DICIEMBRE";
                break;
            default:
                descripcion = "";
        }
        return descripcion;
    }

    /**
     * Método que convierte un java.util.Date a un String con el formato dd/MM/yyyy.
     *
     * @param fecha Date con la fecha a convertir.
     *
     * @return String con la fecha enviada convertida al formato dd/MM/yyyy.
     */
    public static String dateToString(Date fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return fecha != null ? formato.format(fecha) : null;
    }

    /**
     * Método que convierte un java.util.Date a un String con el formato dd/MM/yyyy hh:mm:ss.
     *
     * @param fecha Date con la fecha a convertir.
     *
     * @return String con la fecha enviada convertida al formato dd/MM/yyyy hh:mm:ss.
     */
    public static String dateLargeToString(Date fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return fecha != null ? formato.format(fecha) : null;
    }

    /**
     * Método que convierte un java.util.Date a un String con el formato yyyy/MM/dd
     *
     * @param fecha Date con la fecha a convertir.
     *
     * @return String con la fecha enviada convertida al formato yyyy/MM/dd
     */
    public static String dateToStringAnioMesDia(Date fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        return fecha != null ? formato.format(fecha) : null;
    }
    /**
     * Método que convierte un java.util.Date a un String con el formato dd/MM/yyyy k:mm:ss.
     *
     * @param fecha Date con la fecha a convertir.
     *
     * @return String con la fecha enviada convertida al formato dd/MM/yyyy hh:mm:ss.
     */
    public static String dateLargeToString24(Date fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy k:mm:ss");
        return fecha != null ? formato.format(fecha) : null;
    }
    
    /**
     * Método que convierte un String yyyy/MM/dd a un String con el formato dd/MM/yyyy.
     *
     * @param String Date con la fecha a convertir.
     *
     * @return String con la fecha enviada convertida al formato dd/MM/yyyy.
     */
    public static String toDiaMesAnio(String fecha) {
    	if(fecha== null && fecha.length()<10)
    	{
    		return "";
    	}
    	
    	if(fecha.charAt(4)=='-' || fecha.charAt(4)=='/'){
        	fecha = fecha.substring(8, 10) + "/" + fecha.substring(5,7) + "/" + fecha.substring(0,4);
        }	
    	    	
        return fecha;
    }
    
    /**
     * Método que convierte un String con el formato dd/MM/yyyy a un java.util.Date.
     *
     * @param fecha El string con formato dd/MM/yyyy.
     *
     * @return El objeto Date con la fecha enviada.
     * 
     * @throws ECACException Excepción de negocio.
     */
    public static Date stringToDate(String fecha) throws ECACException {
    	if(fecha!= null && fecha.length()>=10)
    	{
    		if(fecha.charAt(4)=='-'){
    			fecha = fecha.substring(8, 10) + "/" + fecha.substring(5,7) + "/" + fecha.substring(0,4);
    		}
    	}
    	
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaEnDate;

        try {
            fechaEnDate = fecha != null ? formato.parse(fecha) : null;
        } 
        catch (ParseException ex) {
            throw new ECACException(ex.getMessage(), ECACException.PARSE_ERROR_CODE,"Error de conversión de fecha.");
        }

        return fechaEnDate;
    }
    
    public static Date stringToDate2(String fecha) throws ECACException {
    	if(fecha!= null && fecha.length()>=10)
    	{
    		if(fecha.charAt(4)=='-'){
    			fecha = fecha.substring(8, 10) + "/" + fecha.substring(5,7) + "/" + fecha.substring(0,4);
    		}
    	}
    	
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaEnDate;

        try {
            fechaEnDate = fecha != null ? formato.parse(fecha) : null;
        } 
        catch (ParseException ex) {
            fechaEnDate = null;
        }

        return fechaEnDate;
    }
    
    /**
     * Método que convierte un String con el formato dd/MM/yyyy hh:mm:ss a un java.util.Date.
     *
     * @param fecha El string con formato dd/MM/yyyy hh:mm:ss.
     *
     * @return El objeto Date con la fecha enviada.
     * 
     * @throws ECACException Excepción de negocio.
     */
    public static Date stringToDateLarge(String fecha) throws ECACException {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date fechaEnDate;
        try {
            fechaEnDate = fecha != null ? formato.parse(fecha) : null;
        } 
        catch (ParseException ex) {
            throw new ECACException(ex.getMessage(), ECACException.PARSE_ERROR_CODE,
                "Error de conversión de fecha.");
        }
        return fechaEnDate;
    }


    /**
     * Método que convierte un String con el formato MM/dd/yyyy a un java.util.Date.
     *
     * @param fecha El string con formato dd/MM/yyyy.
     *
     * @return El objeto Date con la fecha enviada.
     * 
     * @throws ECACException Excepción de negocio.
     */
    public static Date stringMDYToDate(String fecha) throws ECACException {
        SimpleDateFormat sf = new SimpleDateFormat("MM/dd/yyyy");
        Date dfecha = null;

        try {
            dfecha = fecha != null ? sf.parse(fecha) : null;
            logger.debug("stringMDYToDate() - fecha: " + dfecha);
        } 
        catch (ParseException e) {
            throw new ECACException(e.getMessage(), ECACException.PARSE_ERROR_CODE,
            "Error de conversión de fecha.");
        }

        return dfecha;
    }
    
    /**
     * Método que genera un folio masivo 
     * @return fechaConMillis Fecha con formato DDMMYYhhmmsss.
     * @throws ECACException Excepción de Ecac
     */
    public static String generarFechaMillis() throws ECACException {
        String fecha = null;
        String hora = null; 
        String segundos = null;
        String fechaConMillis = null;
        
        Calendar calendar = new GregorianCalendar();
        
        int dia = calendar.get(Calendar.DAY_OF_MONTH);
        int mes = calendar.get(Calendar.MONTH) + 1; 
        int annio = calendar.get(Calendar.YEAR);
        int horas = calendar.get(Calendar.HOUR_OF_DAY);
        int mins = calendar.get(Calendar.MINUTE);
        int segs = calendar.get(Calendar.MILLISECOND);
        
        fecha =  (dia < 10 ?  "0" + dia : "" + dia) + (mes < 10 ?  "0" + mes : "" + mes) + 
            ("" + annio).substring(2);
        
        hora =  (horas < 10 ?  "0" + horas : "" + horas) + (mins < 10 ?  "0" + mins : "" + mins);
        
        hora =  (horas < 10 ?  "0" + horas : "" + horas) + (mins < 10 ?  "0" + mins : "" + mins);
        
        if (segs < 10) {
            segundos = "00" + segs; 
        }
        else if (segs < 100) {
            segundos = "0" + segs; 
        }
        else {
            segundos = "" + segs;    
        }
        
        fechaConMillis = fecha + hora + segundos;
        
        return fechaConMillis;
        
    }
    
   public static int getDifDias(Date fecha1,Date fecha2) throws UnsupportedOperationException
   {
	   long dias = 0;
	   if(fecha1 !=null && fecha2 !=null){
		  if(fecha1.compareTo(fecha2) > 0)
		  {
			  logger.debug("La fecha final no puede ser menor a la inicial.");
			  throw new UnsupportedOperationException("La fecha final no puede ser menor a la inicial.");
		  }
		  else {
			  long diferencia = fecha2.getTime() - fecha1.getTime();
			  // Conversion Milisegundos a Dias
			  dias = diferencia / (1000*60*60*24);
		  }
	   }
    
	   return ( (int) dias);
    }
   
   public static String dateToStringddMMyyyy(Date fecha) {
       SimpleDateFormat formato = new SimpleDateFormat("ddMMyyyy");
       return fecha != null ? formato.format(fecha) : null;
   }
 
   public static Date stringToDate3(String fecha) throws ECACException {
	      if(fecha!= null && fecha.length()>=10)
	      {
	            if(fecha.charAt(4)=='-'){
	                  fecha = fecha.substring(8, 10) + "-" + fecha.substring(5,7) + "-" + fecha.substring(0,4);
	            }
	      }
	      
	        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
	        Date fechaEnDate;

	        try {
	            fechaEnDate = fecha != null ? formato.parse(fecha) : null;
	        } 
	        catch (ParseException ex) {
	            fechaEnDate = null;
	        }

	        return fechaEnDate;
	    }
   public static Date stringToDate4(String fecha) throws ECACException {
	   int hora, minuto, segundo;
	   Calendar calendario = Calendar.getInstance();
	   hora =calendario.get(Calendar.HOUR_OF_DAY);
	   minuto = calendario.get(Calendar.MINUTE);
	   segundo = calendario.get(Calendar.SECOND);
	      if(fecha!= null && fecha.length()>=10)
	      {
	            if(fecha.charAt(4)=='-'){
	                  fecha = fecha.substring(8, 10) + "-" + fecha.substring(5,7) + "-" + fecha.substring(0,4);
	            }
	      }
	      
	        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
	        Date fechaEnDate;

	        try {
	            fechaEnDate = fecha != null ? formato.parse(fecha) : null;
	        } 
	        catch (ParseException ex) {
	            fechaEnDate = null;
	        }
	        Calendar calendar2 = GregorianCalendar.getInstance();
	        calendar2.setTime(fechaEnDate);              
	        calendar2.add(Calendar.SECOND,segundo);
	        calendar2.add(Calendar.MINUTE, minuto);
	        calendar2.add(Calendar.HOUR,(hora+12)); 
	        fechaEnDate=calendar2.getTime();     
	        return fechaEnDate;
	    }
   
}
