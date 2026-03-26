/*
 * Creado el Feb 16, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import com.sap.mw.jco.IFunctionTemplate;
import com.sap.mw.jco.JCO;
import com.sap.mw.jco.JCO.Client;
import com.telcel.gsa.bridge.sap.exception.ESAPJCoException;

/**
 * Ejecutor de funciones SAP. Se encarga de instanciar, obtener el repositorio 
 * y ejecutar la funci&oacute;n en SAP.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com>Alfredo Ledezma
 * Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
public class SAPFunctionExecuter {
    
    /**
     * Conexi&oacute;n con la cual se ejecutar&aacute;n las funciones.
     */
    private JCO.Client connection;
    
    /**
     * Nombre del pool de conexiones.
     */
    private String poolName;
    
    /**
     * El repositorio de metadatos para SAP.
     */
    private JCO.Repository repository;
    
    /**
     * El nombre del pool y repositorio que se utilizar&aacute;.
     */
    private String poolRepositoryName;

  public SAPFunctionExecuter(String environment, Client conexion) {
    this.connection = conexion;
    this.poolRepositoryName = environment;
    this.poolName = null;
    
    repository = new JCO.Repository(environment, connection);
  }
    
    /**
     * Crea un ejecutor de funciones de SAP, dados el nombre para el repositorio
     * y la conexi&oacute;n con la cual se ejecutar&aacute;n y crear&aacute;n
     * las funciones
     * @param environment El nombre a asignar al repositorio de metadatos (ambiente SAP).
     * @param connection La conexi&oacute;n SAP.
     */
    public SAPFunctionExecuter(String environment, String poolName, JCO.Client connection) 
    throws ESAPJCoException {
        this.connection = connection;
        this.poolRepositoryName = environment;
        this.poolName = poolName;
        
        // creamos el repositorio
        StandardRepositoryManager repoMan = StandardRepositoryManager.getSingleInstance();
        repository = (JCO.Repository)repoMan.getRepository(environment, poolName, connection, true);
    }
    
    /**
     * Crea un ejecutor de funciones de SAP que toma las conexiones para ejecutar
     * las funciones del pool apuntado por <code>environment</code>, el
     * repositorio toma el nombre de <code>environment</code> de igual manera.
     * @param poolRepositoryName
     */
    public SAPFunctionExecuter(String poolRepositoryName, String poolName) 
    throws ESAPJCoException {
        this.poolRepositoryName = poolRepositoryName;
        this.poolName = poolName;
        SAPConnectionPool.addPool(poolRepositoryName);
        
        StandardRepositoryManager repoMan = StandardRepositoryManager.getSingleInstance();
        repository = repoMan.getRepository(poolRepositoryName, poolName, true);
    }
    
    /**
     * Ejecuta la funci&oacute;n con nombre <code>fName</code>
     * @param fName El nombre de la funci&oacute;n.
     * @param idResult El identificador del resultado que se quiere obtener.
     * @return Un objeto que contiene el resultado
     * de la ejecuci&oacute;n (de los par&aacute;metros export, la estructura
     * apuntada por la cadena <code>idResult</code>); <code>null</code> en
     * caso que <code>fName</code> sea nulo.
     */
    public Object executeFunction(String fName, String idResult)
    throws JCO.Exception {
        JCO.Function function = createFunction(fName);
        
        if (function == null) {
            // haz algo mal
            return null;
        } else {
            // ejecutamos la funcion
            synchronized(connection){
                connection.execute(function);
            }
            return function.getExportParameterList().getValue(idResult);
        }
    }
    
    /**
     * Ejecuta la funci&oacute;n <code>function</code>
     * @param function La funci&oacute;n previamente instanciada y
     * con los par&aacute;metros de entrada correctamente configurados.
     * @param idResult El identificador del resultado que se quiere obtener.
     * @return Un objeto que contiene el resultado
     * de la ejecuci&oacute;n (de los par&aacute;metros export, la estructura
     * apuntada por la cadena <code>idResult</code>); <code>null</code> en
     * caso que <code>function</code> sea nulo.
     */
    public Object executeFunction(JCO.Function function, String idResult)
    throws JCO.Exception {
        if (function == null) {
            // haz algo mal
            return null;
        } else {
            // ejecutamos la funcion
            synchronized(connection){
                connection.execute(function);
            }
            return function.getExportParameterList().getValue(idResult);
        }
    }
    
    /**
     * Ejecuta la funci&oacute;n <code>function</code>
     * @param function La funci&oacute;n previamente instanciada y
     * con los par&aacute;metros de entrada correctamente configurados.
     * @return <code>true</code> si la funci&oacute;n puede ser ejecutada
     * correctamente, <code>false</code> en cualquier otro caso.
     * @throws JCO.Exception Si ocurre alg&uacute;n error utilizando
     * <code>JCo</code>.
     */
    public boolean executeFunction(JCO.Function function)
    throws JCO.Exception {
        if (function == null) {
            return false;
        } else {
            synchronized(connection){
                connection.execute(function);
            }
            return true;
        }
    }
    
    /**
     * Crea la funci&oacute;n con nombre <code>fName</code> Ejecuta la funci&oacute;n <code>function</code>
     * @param function La funci&oacute;n previamente instanciada y
     * con los par&aacute;metros de entrada correctamente configurados.
     * @return <code>true</code> si la funci&oacute;n puede ser ejecutada
     * correctamente, <code>false</code> en cualquier otro caso.
     * @throws JCO.Exception Si ocurre alg&uacute;n error utilizando
     * <code>JCo</code>.
     */
    public boolean executeFunction(String fName)
    throws JCO.Exception {
        if (fName == null) {
            return false;
        } else {
            JCO.Function function = createFunction(fName);
            synchronized(connection){
                connection.execute(function);
            }
            return true;
        }
    }
    
    /**
     * Crea la funci&oacute;n con nombre <code>name</code>
     * @param name El nombre de la funci&oacute;n.
     * @return Un objeto <code>JCO.Function</code> representando la
     * funci&oacute;n pedida.
     * @throws JCO.Exception Si ocurre un error durante la creaci&oacute;n
     */
    public JCO.Function createFunction(String name) throws JCO.Exception {
      IFunctionTemplate ft =
                repository.getFunctionTemplate(name.toUpperCase());
        if (ft == null)
            return null;
        return ft.getFunction();
    }
}
