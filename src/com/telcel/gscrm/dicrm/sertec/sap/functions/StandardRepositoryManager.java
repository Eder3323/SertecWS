/*
 * e-sapjco
 * Creado el Oct 29, 2008 por Alfredo Ledezma Mel&eacute;ndez
 *
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.sap.functions;

import com.sap.mw.jco.IRepository;
import com.sap.mw.jco.JCO;
import com.telcel.gsa.bridge.sap.exception.ESAPJCoException;
import java.util.Map;
import java.util.TreeMap;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

/**
 * Singleton para manejo de objetos JCO.Repository (creacion de cache de repositorios)
 * Tomado y adaptado a partir del ar&iacute;culo <i>Tips and tricks for SAP
 * Java Connector (JCo) Client Programming</i>
 * @author <a href='mailto:alfredo.melendez@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * <p>Radiom&oacute;vil DIPSA S. A. de C. V.
 */
public class StandardRepositoryManager {

  /**
   * Logger asociado a la clase.
   */
  private static Logger LOG = LogManager.getLogger(StandardRepositoryManager.class);
  /**
   * Objeto singleton para la instancia.
   */
  static private StandardRepositoryManager repositoryManager = null;
  /**
   * Cache de objetos <code>JCO.Repository</code>
   */
  static private Map items = null;

  /**
   * Nadie nos puede instanciar.
   */
  protected StandardRepositoryManager() {
    items = new TreeMap();
  }

  /**
   * Obtenci&oacute;n de la instancia del singleton.
   * @return La instancia &uacute;nica.
   */
  static public synchronized StandardRepositoryManager getSingleInstance() {
    if (repositoryManager == null) {
      repositoryManager = new StandardRepositoryManager();
    }
    return repositoryManager;
  }

  /**
   * Crea un repositorio dados el nombre del repositorio y el nombre del pool 
   * de conexiones al cual pertenece.
   * @param repositoryName Nombre del repositorio.
   * @param poolName Nombre del pool de conexiones (previamente creado)
   * @return El repositorio creado.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el 
   * repositorio ya se encuentra previamente creado.
   */
  public synchronized JCO.Repository createRepository(String repositoryName, String poolName)
          throws ESAPJCoException {
    if (items.containsKey(repositoryName)) {
      throw new ESAPJCoException("Ya existe un repositorio para el sistema " +
              repositoryName, ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
              "No se ha podido acceder al repositorio de funciones. Reintente.");
    }
    LOG.info("Creando repositorio con nombre: " + repositoryName + " para pool " +
            "de conexiones: " + poolName);

    JCO.Repository repository = new JCO.Repository(repositoryName, poolName);
    items.put(repositoryName, repository);
    return repository;
  }

  /**
   * Crea un repositorio dado un pool de conexiones.
   * @param pool El pool de conexiones.
   * @return El repositorio creado.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el repositorio
   * ha sido creado previamente.
   */
  public synchronized JCO.Repository createRepository(JCO.Pool pool)
          throws ESAPJCoException {
    JCO.Client client = null;
    try {
      client = JCO.getClient(pool.getName());
      String name = client.getAttributes().getSystemID();
      JCO.releaseClient(client);
      client = null;
      if (items.containsKey(name)) {
        throw new ESAPJCoException("Ya existe un repositorio para el sistema " + name,
                ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
                "No se ha podido acceder al repositorio de funciones. Reintente.");
      }
      JCO.Repository repository = new JCO.Repository(name, pool.getName());
      items.put(name, repository);
      return repository;
    } catch (Exception ex) {
      throw new ESAPJCoException(ex, ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
              "Error en obteniendo definición de funciones en SAP. Reintente");
    } finally {
      if (client != null) {
        JCO.releaseClient(client);
      }
    }
  }

  /**
   * Valida si un repositorio ya existe.
   * @param systemId El identificador del repositorio.
   * @return <code>true</code> si el repositorio existe.
   */
  public boolean existsRepository(String systemId) {
    JCO.Repository repository = (JCO.Repository) items.get(systemId);
    return (repository != null);
  }

  /**
   * Valida si un repositorio existe.
   * @param pool El pool de conexiones.
   * @return <code>true</code> si el repositorio existe.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si no se puede
   * obtener/acceder a la definici&oacute;n de los repositorios.
   */
  public boolean existsRepository(JCO.Pool pool) throws ESAPJCoException {
    JCO.Client client = null;
    try {
      client = JCO.getClient(pool.getName());
      String name = client.getAttributes().getSystemID();
      JCO.releaseClient(client);
      client = null;
      return this.existsRepository(name);
    } catch (Exception ex) {
      throw new ESAPJCoException(ex, ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
              "Error en obteniendo definición de funciones en SAP. Reintente");
    } finally {
      if (client != null) {
        JCO.releaseClient(client);
      }
    }
  }

  /**
   * Obtiene el repositorio correspondiente al pool enviado.
   * @param pool El pool de conexiones.
   * @return El repositorio correspondiente.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el repositorio
   * a&uacute;n no ha sido creado o no se puede obtener.
   */
  public synchronized JCO.Repository getRepository(JCO.Pool pool) throws ESAPJCoException {
    return this.getRepository(pool, false);
  }

  /**
   * Obtiene el repositorio dados su nombre, el del pool de conexiones y un 
   * indicador de si se debe crear, en caso de no existir.
   * @param repositoryName El nombre del repositorio.
   * @param poolName El nombre del pool de conexiones.
   * @param createIfDoesNotExist Indicador para crear el repositorio si no existe.
   * @return El repositorio indicado.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el 
   * repositorio no existe y no se indica que se cree 
   * (<code>createIfDoesNotExist</code>) o bien si ocurre alg&uacute;n error
   * durante el acceso/creaci&oacute;n del mismo.
   */
  public synchronized JCO.Repository getRepository(String repositoryName,
          String poolName, boolean createIfDoesNotExist) throws ESAPJCoException {
    try {
      return this.getRepository(repositoryName);
    } catch (ESAPJCoException ex) {
      if (createIfDoesNotExist) {
        return this.createRepository(repositoryName, poolName);
      } else {
        throw ex;
      }
    }
  }

  /**
   * Obtiene un repositorio dados su nombre, el nombre del pool de conexiones, 
   * una conexi&oacute;n y el indicador de creaci&oacute;n en caso de no existir.
   * @param repositoryName El nombre del repositorio.
   * @param poolName El nombre del pool de conexiones.
   * @param client La conexi&oacute;n.
   * @param createIfDoesNotExist Indicador para crear el repositorio si no existe.
   * @return El repositorio indicado.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el 
   * repositorio no existe y no se indica que se cree 
   * (<code>createIfDoesNotExist</code>) o bien si ocurre alg&uacute;n error
   * durante el acceso/creaci&oacute;n del mismo.
   */
  public synchronized IRepository getRepository(String repositoryName,
          String poolName, JCO.Client client, boolean createIfDoesNotExist)
          throws ESAPJCoException {
    LOG.info("Obteniendo repositorio para nombre de repositorio: " + repositoryName +
            " con cliente: " + client.toString() + " e indicador de creacion: " + createIfDoesNotExist);
    LOG.debug("Los items antes de obtener repositorio son: " + items.toString());
    try {
      return this.getRepository(repositoryName);
    } catch (ESAPJCoException ex) {
      LOG.debug("Repositorio no encontrado!!! Creando repositorio?:" + createIfDoesNotExist);
      if (createIfDoesNotExist) {
        return this.createRepository(repositoryName, poolName);
      } else {
        LOG.info("Repositorio no encontrado, no creado");
        throw ex;
      }
    }
  }

  /**
   * Obtiene el repositorio configurado dado un pool de conexiones.
   * @param pool El pool de conexiones.
   * @param createIfDoesNotExist Indicador para crear el repositorio si no existe.
   * @return El repositorio indicado.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si el 
   * repositorio no existe y no se indica que se cree 
   * (<code>createIfDoesNotExist</code>) o bien si ocurre alg&uacute;n error
   * durante el acceso/creaci&oacute;n del mismo.
   */
  public synchronized JCO.Repository getRepository(JCO.Pool pool,
          boolean createIfDoesNotExist) throws ESAPJCoException {
    JCO.Client client = null;
    try {
      client = JCO.getClient(pool.getName());
      String name = client.getAttributes().getSystemID();
      JCO.releaseClient(client);
      client = null;
      try {
        return this.getRepository(name);
      } catch (ESAPJCoException ex) {
        if (createIfDoesNotExist) {
          return this.createRepository(pool);
        } else {
          throw ex;
        }
      }
    } catch (Exception ex) {
      throw new ESAPJCoException(ex, ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
              "Error en obteniendo definición de funciones en SAP. Reintente");
    } finally {
      if (client != null) {
        JCO.releaseClient(client);
      }
    }
  }

  /**
   * Obtiene el repositorio dado el identificador dentro del cache.
   * @param systemId El identificador del cache.
   * @return El repositorio.
   * @throws com.telcel.gsa.bridge.sap.exception.ESAPJCoException Si ocurre 
   * alg&uacute;n error obteniendo/accediendo el repositorio.
   */
  public synchronized JCO.Repository getRepository(String systemId)
          throws ESAPJCoException {
    LOG.debug("Obteniendo repositorio para systemID: " + systemId);
    LOG.debug("Tengo como items HERE:" + items.toString());
    JCO.Repository repository = null;
    repository = (JCO.Repository) items.get(systemId);
    LOG.info("Repositorio obtenido es:" + repository);
    if (repository == null) {
      throw new ESAPJCoException("No existe un repositorio para el sistema " +
              systemId + ".", ESAPJCoException.SAP_JAVA_CONNECTOR_ERROR_CODE,
              "Error obteniendo definición de funciones en SAP. Reintente");
    }
    return repository;
  }

  /**
   * Borra un repositorio dentro del cache.
   * @param repository El repositorio a eliminar.
   */
  public synchronized void removeRepository(JCO.Repository repository) {
    String name = repository.getName();
    if (items.containsValue(repository)) {
      items.remove(name);
    }
  }

  /**
   * Elimina todos los repositorios dentro del cache.
   */
  public synchronized void removeAll() {
    items = new TreeMap();
  }
}