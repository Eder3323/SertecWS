/*
 * e-cac
 * Creado el Feb 28, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.sap.mw.jco.JCO;

/**
 * Representa una funci&oacute;n SAP ejecutada desde <code>JCo</code>.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0 RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
@SuppressWarnings("unchecked")
public class SAPFunction {
	
	/**
	 * Logger configurado para esta clase.
	 */
	private static Logger log = LogManager.getLogger(SAPFunction.class);
	
    /**
     * Nombre de la funci&oacute;n.
     */
    public String funcion;

    /**
     * Lista de par&aacute;metros (objetos <code>SAPParameter</code>) 
     */
    private List parametros;

	/**
	 * Tablas de par&aacute;metros de la funci&oacute;n. 
	 */
	private Map tablaParametros;
	
    /**
     * Nombre de la respuesta (&eacute;xito o error) que regresa SAP.
     */
    public String respuesta;

    /**
     * Nombre de la variable donde se almacena el resultado de la 
     * operaci&oacute;n.
     */
    public String resultado;

    /**
     * Crea y ejecuta las funciones en SAP mediante <code>JCo</code>
     */
    public SAPFunctionExecuter lanzador;

	/**
	 * Funci&oacute;n correspondiente a este objeto como un 
	 * <code>JCO.Function</code>
	 */
	private JCO.Function funcionJCO;
	
    /**
     * Construye una instancia de esta clase con los valores por default.
	 */
    public SAPFunction() {
    	setFuncion("");
    	setParametros(new LinkedList());
    	setRespuesta("");
    	setResultado("");
    }
	
	/**
     * Identificador por default para el repositorio de funciones.
     */
    private static final String DEFAULT_REPOSITORY_NAME = "FUNCIONES_SAP";

    /**
     * Crea un objeto de esta clase dados el nombre de la funci&oacute;n, 
     * la lista de par&aacute;metros,
     * el nombre de la respuesta de &eacute;xito o fracaso y
     * la variable donde se obtendr&aacute; el resultado.
     * @param funcion El nombre de la funci&oacute;n.
     * @param parametros La lista de par&aacute;metros como objetos 
     * <code>SAPParameter</code>
     * @param respuesta El nombre de la respuesta de &eacute;xito o fracaso.
     * @param resultado La variable donde se obtendr&aacute; el resultado. 
     */
    public SAPFunction(
        String funcion,
        List parametros,
        String respuesta,
        String resultado) {
        this.funcion = funcion;
        this.parametros = parametros;
        this.respuesta = respuesta;
        this.resultado = resultado;
    }
    
	/**
	 * Crea un objeto de esta clase dados el nombre de la funci&oacute;n, 
	 * el nombre de la respuesta de &eacute;xito o fracaso, 
	 * un &uacute;nico par&aacute;metro y
	 * la variable donde se obtendr&aacute; el resultado.
	 * @param funcion El nombre de la funci&oacute;n
	 * @param parametro El par&aacute;metro de la funci&oacute;n como un
	 * objeto <code>SAPParameter</code>.
	 * @param respuesta El nombre de la variable de respuesta.
	 * @param resultado El nombre de la variable de resultado.
	 */
    public SAPFunction(    
    String funcion,
	SAPParameter parametro,
	String respuesta,
	String resultado){
		this(funcion, Collections.singletonList(parametro), respuesta, resultado);
	}

    /**
     * Crea un objeto de esta clase dados el nombre de la funci&oacute;n, 
     * el nombre de la respuesta de &eacute;xito o fracaso y
     * la variable donde se obtendr&aacute; el resultado. En este caso, se 
     * considera que la funci&oacute;n no recibe par&aacute;metros.
     * @param funcion El nombre de la funci&oacute;n
     * @param respuesta El nombre de la variable de respuesta.
     * @param resultado El nombre de la variable de resultado.
     */
    protected SAPFunction(String funcion, String respuesta, String resultado) {
        this(funcion, new LinkedList(), respuesta, resultado);
    }

	/**
     * Ejecuta la funci&oacute;n apuntada por este objeto tomando la 
     * conexi&oacute;n a SAP con los par&aacute;metros definidos por el 
     * m&eacute;todo <code>getConnection()</code> de la clase 
     * <code>SAPConnectionPool</code>.
     * @see SAPConnectionPool#getConexion()
	 * @return <code>true</code> si se ejecuta correctamente la funci&oacute;n, 
     * <code>false</code> en otro caso
     * @throws JCO.Exception Si ocurre alg&uacute;n error durante la 
     * ejecuci&oacute;n.
     */
    public boolean execute() 
    throws JCO.Exception {
        JCO.Client conexion = SAPConnectionPool.getConexion();
        return execute(conexion);
    }

   /**
    * Ejecuta la funci&oacute;n apuntada por este objeto, tomando como datos 
    * para obtener la conexi&oacute;n los apuntados por <code>settings</code> 
    * @param settings El objeto con las propiedades de conexi&oacute;n a SAP.
    * @return <code>true</code> si se ejecuta correctamente la funci&oacute;n, 
    * <code>false</code> en otro caso
    * @throws JCO.Exception Si ocurre alg&uacute;n error durante la 
    * ejecuci&oacute;n.
    */
    public boolean execute(SAPLogonProperties settings) throws JCO.Exception {
    	log.debug("Ingresa a Conexión");
        JCO.Client conexion = null;
		try {
			conexion = SAPConnectionPool.getConexion(settings);
		} catch (Exception e) {
			log.debug("Erro de Conexión: " + e.getMessage());
			e.getMessage();
		} 
        log.debug("Crea Conexión");
        return execute(conexion);
    }

   /**
    * Ejecuta la funci&oacute;n apuntada por este objeto tomando la 
    * conexi&oacute;n necesaria del pool de conexiones apuntada por 
    * <code>idAmbiente</code>
    * @param idAmbiente El identificador del pool de conexiones.
   	* @return <code>true</code> si se ejecuta correctamente la funci&oacute;n, 
    * <code>false</code> en otro caso
    * @throws JCO.Exception Si ocurre alg&uacute;n error durante la 
    * ejecuci&oacute;n.
    */
    public boolean execute(String idAmbiente) throws JCO.Exception {
    	JCO.Client conexion = null;
    	try{
    		conexion = SAPConnectionPool.getConexion(idAmbiente);
    	}catch(JCO.Exception e1){
    		log.debug("Mensaje" + e1.getMessage());
    	}catch(Exception e1){
    		log.debug("Mensaje Exception" + e1.getMessage());
    	}
        
        return execute(conexion);
    }

    /**
     * Ejecuta la funci&oacute;n apuntada por este objeto.  
     * @param conexion La conexi&oacute;n a SAP.
     * @return <code>true</code> si se ejecuta correctamente la funci&oacute;n, 
     * <code>false</code> en otro caso
     * @throws JCO.Exception Si ocurre alg&uacute;n error durante la 
     * ejecuci&oacute;n.
     */
    private boolean execute(JCO.Client conexion) throws JCO.Exception {
    	boolean resEjecucion = true;
    	log.debug("Se ingresa a lanzador lanzador");
		try {
			lanzador = new SAPFunctionExecuter(DEFAULT_REPOSITORY_NAME, conexion);
			if( getFuncionJCO() == null ){
			   setFuncionJCO(lanzador.createFunction(this.getFuncion()));
			}
			log.debug("Se crea lanzador");
			Iterator params = getParametros().iterator();
			while (params.hasNext()) {        	
				SAPParameter parSAP = (SAPParameter) params.next();
				log.debug("Poniendo parametro "+StringUtils.defaultString(parSAP.getNombre(), "null")+" con valor:"+((parSAP.getValor() == null)? "null": parSAP.toString()));
				getFuncionJCO().getImportParameterList().setValue(
			        parSAP.getValor(),
			        parSAP.getNombre());
			}
			
			// si tenemos tabla de parametros llenemos antes de ejecutar
			if( getTablaParametros() != null && !getTablaParametros().isEmpty() ){
				log.debug("Estableciendo parametros de tabla");
				for(Iterator llaves = getTablaParametros().keySet().iterator(); 
					llaves.hasNext(); ){
					String llave = (String)llaves.next();
					// esta es una lista de listas con cada uno de los parametros
					log.debug("Poniendo parametros de tabla "+llave);
					
					// obtenemos la tabla en la posicion correspondientes
					JCO.Table paramTable = getFuncionJCO().getTableParameterList().getTable(llave);
					
					List tabla = (List)getTablaParametros().get(llave);
					for( Iterator renglones = tabla.iterator(); 
						 renglones.hasNext();  ){
						 	log.debug("Agregando renglon a la tabla "+llave);
							paramTable.appendRow();  			 
						 	for( Iterator parametros = ((List)renglones.next()).iterator();
						 		parametros.hasNext(); ){
						 		SAPParameter parametro = (SAPParameter)parametros.next();
						 		log.debug("Agregando el parametro:"+parametro.toString());
						 		paramTable.setValue(parametro.getValor(), parametro.getNombre());
						 	}
					}
				}
			}
			
			resEjecucion = lanzador.executeFunction(getFuncionJCO());
			
			// cerramos la conexion a SAP
			synchronized(conexion){
			    JCO.releaseClient(conexion);
			}
		} catch (JCO.Exception e) { // excepcion regresamos la conexion al pool
			log.debug("JOCExeption "+e.getMessage());
			throw e;
		}finally{
			releaseClientQuietly(conexion);
		}
		
        log.debug("Obtuve como resultado de ejecucion:"+resEjecucion);
        return resEjecucion;
    }
    
	/**
	 * Crea una tabla de par&aacute;metros vac&iacute;a para que sean ingresados 
	 * durante la ejecuci&oacute;n de la funci&oacute;n. Toda operaci&oacute;n 
	 * para establecer par&aacute;metros dentro de la tabla debe ser anterior
	 * a la ejecuci&oacute;n de la funci&oacute;n y mediante el m&eacute;todo
	 * <code>addRenglonTablaParametros(String, List)</code>
	 * @see #addRenglonTablaParametros(String, List)
	 * @param nombre El nombre de la tabla en la funci&oacute;n SAP.
	 */
	public void creaTablaParametros(String nombre){
		if( getTablaParametros() == null ){
			setTablaParametros(new TreeMap());
		}
		
		getTablaParametros().put(nombre, new LinkedList());
	}
	
	/**
	 * Agrega como un rengl&oacute;n de valores los par&aacute;metros apuntados 
	 * por <code>parametros</code> a la tabla de par&aacute;metros 
	 * <code>nombreTabla</code>. 
	 * @param nombreTabla El nombre de la tabla a la cual se agregar&aacute; 
	 * la lista de par&aacute;metros.
	 * @param parametros La lista de par&aacute;metros a agregar como 
	 * rengl&oacute;n.
	 * @throws IllegalArgumentException Si la tabla no ha sido creada previamente
	 * mediante la funci&oacute;n <code>addRenglonTablaParametro(String, List)</code>
	 * @see #addRenglonTablaParametros(String, List) 
	 */
	public void addRenglonTablaParametros(String nombreTabla, List parametros )
	throws IllegalArgumentException {
		if( getTablaParametros().containsKey(nombreTabla) ){
			List datos = (List)getTablaParametros().get(nombreTabla);
			if( datos == null ){
				datos = new LinkedList();	
			}
			datos.add(parametros);
		}else{
			throw new IllegalArgumentException("No se ha creado la tabla "+
			nombreTabla+". Imposible agregar la lista de parametros");
		}
	}
   
    /**
     * Devuelve una conexi&oacute;n al pool de SAP sin generar nig&uacute;n tipo 
     * de excepci&oacute;n
     * @param con La conexi&oacute;n al sistema SAP remoto.
     */
    public static void releaseClientQuietly(JCO.Client con){
    	try{
    		JCO.releaseClient(con);
    	}catch(Exception e){
    		log.info("No he podido devolver la conexion a SAP", e);
    	}
    }

    /**
     * @return
     */
    public SAPFunctionExecuter getLanzador() {
        return lanzador;
    }

    /**
     * @return
     */
    public String getFuncion() {
        return funcion;
    }

    /**
     * @return
     */
    public List getParametros() {
        return parametros;
    }

    /**
     * @return
     */
    public String getRespuesta() {
        return respuesta;
    }

    /**
     * @return
     */
    private String getResultado() {
        return resultado;
    }

    /**
     * @param executer
     */
    public void setLanzador(SAPFunctionExecuter executer) {
        lanzador = executer;
    }

    /**
     * @param string
     */
    public void setFuncion(String string) {
        funcion = string;
    }

    /**
     * @param it
     */
    public void setParametros(List list) {
        parametros = list;
    }

    /**
     * @param string
     */
    public void setRespuesta(String string) {
        respuesta = string;
    }

    /**
     * @param string
     */
    public void setResultado(String string) {
        resultado = string;
    }

    /* (no Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return new ReflectionToStringBuilder(this).toString();
    }
    
    /**
     * Obtiene el resultado apuntado por <code>resultado</code> de la lista de 
     * tablas de resultados. Este m&eacute;todo debe ser llamada posteriormente
     * a la ejecuci&oacute;n (cualquiera de los sabores del m&eacute;todo 
     * <code>execute</code>).
     * @return La tabla de resultados cuyo identificador es el valor de 
     * <code>getNombre</code>.
     */
    public JCO.Table getTableResultado(){
    	return getFuncionJCO().getTableParameterList().getTable(getResultado());
    }
    
    
	/**
	 * Obtiene de la funci&oacute;n que se est&aacute; ejecutando 
	 * un objeto <code>JCO.Table</code> apuntado por <code>nombreTabla</code>.
	 * Este m&eacute;todo debe ser llamado posteriormente de la ejecuci&oacute;n
	 * (cualquiera de los sabores del m&eacute;todo <code>execute</code>)
	 * @return La tabla de resultados cuyo identificador es el valor de 
     * <code>nombreTabla</code>.
	 */
	public JCO.Table getTable(String nombreTabla){
		return getFuncionJCO().getTableParameterList().getTable(nombreTabla);
    }
    
    /**
	 * Obtiene el resultado apuntado por <code>respuesta</code> de la lista de 
	 * tablas de resultados. Este m&eacute;todo debe ser llamada posteriormente
	 * a la ejecuci&oacute;n (cualquiera de los sabores del m&eacute;todo 
	 * <code>execute</code>)
	 * @return La tabla con el resultado.
	 */
    public JCO.Table getTableRespuesta(){
    	return getTable(getRespuesta());
    }
    
    /**
     * Obtiene el valor del par&aacute;metro de salida apuntado por 
     * <code>resultado</code>. Este m&eacute;todo debe ser llamada posteriormente
     * a la ejecuci&oacute;n.
     * @return El valor apuntado por <code>resultado</code> en la lista de 
     * par&aacute;metros de resultado de la funci&oacute;n.
     */
    public Object getValorResultado(){
    	return getFuncionJCO().getExportParameterList().getValue(getResultado());
    }
    
	/**
	 * Obtiene el valor del par&aacute;metro de salida apuntado por 
	 * <code>nombreResultado</code>. Este m&eacute;todo debe ser llamado 
	 * posteriormente a la ejecuci&oacute;n.
	 * @return El valor apuntado por <code>nombreResultado</code> en la lista de 
	 * par&aacute;metros de resultado de la funci&oacute;n.
	 */
	public Object getValor(String nombreResultado){
		return getFuncionJCO().getExportParameterList().getValue(nombreResultado);
	}
    
    /**
     * Obtiene el valor del par&aacute;metro de salida apuntado por
     * <code>respuesta</code>. Este m&eacute;todo debe ser llamada posteriormente
     * a la ejecuci&oacute;n.
     * @return
     */
    public Object getValorRespuesta(){
    	return getFuncionJCO().getExportParameterList().getValue(getRespuesta());
    }
    
    /**
     * Obtiene el objeto <code>JCO.Function</code> correspondiente a los datos
     * de este objeto.
     * @return La funci&oacute;n correspondiente a este objeto.
     */
    public JCO.Function getFuncionJCO() {
        return funcionJCO;
    }

    /**
     * Actualiza el valor de la funci&oacute;n correspondiente a este objeto.
     * @param function La nueva funci&oacute;n.
     */
    protected void setFuncionJCO(JCO.Function function) {
        funcionJCO = function;
    }
    
    /**
     * Actualiza el par&aacute;metro &uacute;nico de esta funci&oacute;n, si 
     * se tienen par&aacute;metros cargados previamente, estos se descartan.
     * @param param El par&aacute;metro de la funci&oacute;n.
     */
    public void setParametro(SAPParameter param){
    	setParametros(Collections.singletonList(param));
    }
    
    /**
     * Agrega un par&aacute;metro a la lista de par&acute;metros 
     * @param param El par&aacute;metro a agregar.
     */
    public void addParametro(SAPParameter param){
    	if(getParametros() == null){
    		setParametros(new LinkedList());
    	}
    	getParametros().add(param);
    }
    
    /**
     * Agrega un par&aacute;metro a la lista de par&aacute;metros, dados su nombre y su valor.
     * @param name El nombre del par&aacute;metro.
     * @param value El valor del par&aacute;metro.
     */
    public void addParametro(String name, Object value){
    	addParametro(new SAPParameter(name, value));
    }
    
	/**
	 * @return
	 */
	private Map getTablaParametros() {
		return tablaParametros;
	}

	/**
	 * @param map
	 */
	private void setTablaParametros(Map map) {
		tablaParametros = map;
	}
	

}