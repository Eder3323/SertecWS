package com.telcel.gscrm.dicrm.sertec.negocio;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import com.telcel.gscrm.dicrm.sertec.util.LogUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Date;

import com.sertec.gscrm.dicrm.sertec.dao.AlmacenDAO;
import com.sertec.gscrm.dicrm.sertec.dao.BusquedaFolioDAO;
import com.sertec.gscrm.dicrm.sertec.dao.ComentariosDAO;
import com.sertec.gscrm.dicrm.sertec.dao.CommandService;
import com.sertec.gscrm.dicrm.sertec.dao.ConsultasSertecDAO;
import com.sertec.gscrm.dicrm.sertec.dao.DiagnosticoDAO;
import com.sertec.gscrm.dicrm.sertec.dao.HistoricoEstatusDAO;
import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.vo.DiagnosticoVO;
import com.telcel.gscrm.dicrm.sertec.vo.FolioBB;
import com.telcel.gscrm.dicrm.sertec.vo.FolioVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLFallasVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLMarcasVO;
import com.telcel.gscrm.dicrm.sertec.vo.XMLUsrVO;

public class ConsultaDetalleService extends CommandService {

    //Declaraci�n de Variables
    private static Logger logger = LogManager.getLogger(ConsultaDetalleService.class);
	
    private DiagnosticoDAO diagnosticoDAO = new DiagnosticoDAO();
    private BusquedaFolioDAO busquedaFolioDAO = new BusquedaFolioDAO();
    private ComentariosDAO comentariosDAO = new ComentariosDAO();
    private HistoricoEstatusDAO historicoEstatusDAO = new HistoricoEstatusDAO();
    private UsrXMLService usrXMLService = new UsrXMLService();
    private AlmacenDAO almacenDAO = new AlmacenDAO();
    private ConsultasSertecDAO consultasSertecDAO = new ConsultasSertecDAO();
    
    private List historicoEstatus = null;
    private List comentarios = null;
    
    private TreeMap<String, String> fallas = null;
    
    /**
     * Metodo para realizar la b�squeda del Diagnostico
     * 
     * @param strFolio
     *            Indica el numero de Folio del cual se realizar� la consulta
     *            del Diagnostico
     * 
     * @return DiagnosticoVO: DiagnosticoVO que regresa la consulta de
     *         Diagnostico
     * 
     * @throws ECACException
     *             Excepci�n de negocio.
     */
    public DiagnosticoVO consultarDiagnostico(String strFolio)
        throws ECACException {
        logger.debug("Entrando al m�todo consultaDetalleFolio()");

        DiagnosticoVO diagnosticoVO = null;
        Connection conSertec=null;
		try {
			conSertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            diagnosticoVO = (DiagnosticoVO) diagnosticoDAO.consultarRegistro(
                    conSertec, strFolio);
        } 
        catch (SQLException e) {
            throw new ECACException(e, ECACException.DB_ERROR_CODE,
                    "[ST:CDS_CD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (conSertec != null) conSertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }

        logger.debug("consultarDiagnostico() -- Folio generado de " + 
                "consultarDiagnostico(): " + diagnosticoVO.toString());
        return diagnosticoVO;
    }
    
    public List consultarOficinasDeVenta(Integer region) throws ECACException {
        logger.debug("Entra a consultarOficinasDeVenta");

        List listOficinas;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            listOficinas = busquedaFolioDAO.consultaOficinas(consertec, region);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (listOficinas.isEmpty() ? ":( No se encontro nada..." :
                                  (", el tama�o es: " +
            listOficinas.size())));

        return listOficinas;
    }
    
    public String consultaHistoricoEstatus(String folio) throws ECACException {
        logger.debug("Entra a consultaHistoricoEstatus");

        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	historicoEstatus = historicoEstatusDAO.consultaHistoricoEstatus(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (historicoEstatus.isEmpty() ? ":( No se encontro nada..." :
                                  (", el tama�o es: " +
                                		  historicoEstatus.size())));

        return "success";
    }
    
    public String consultaComentarios(String folio) throws ECACException {
        logger.debug("Entra a consultaComentarios");

        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            comentarios = comentariosDAO.consultaComentarios(consertec, folio);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (comentarios.isEmpty() ? ":( No se encontro nada..." :
                                  (", el tama�o es: " +
                                		  comentarios.size())));

        return "success";
    }

    public boolean consultaEsJefe(String cveUsuario, String cveOficina) throws ECACException {
        logger.debug("Entra a consultaEsJefe");
        boolean resp = false;
        
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
            resp = busquedaFolioDAO.consultaEsJefe(consertec, cveUsuario, cveOficina);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Sale de consultaEsJefe");

        return resp;
    }
    
    public List consultaMarcas() throws ECACException {
        logger.debug("Entra a consultaMarcas");

        List marcas;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	marcas = busquedaFolioDAO.consultaMarcas(consertec);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (marcas.isEmpty() ? ":( No se encontro nada..." :
                                  (", el tama�o es: " +
                                		  marcas.size())));

        return marcas;
    }
    
   
    public List consultaFolioParaEnviarPorCorreo(String folio, Integer ordenamiento, String fechaInicial, String fechaFinal, String empresa, String idempresa) throws ECACException {
    	 logger.debug("Entra a consultaFolioParaEnviarPorCorreo");
    	 
         List foliosMTE;
         Connection consertec=null;
         try {
             consertec = getConexion();
         } catch (Exception e1) {
             e1.printStackTrace();
         }
         try {
        	 foliosMTE = busquedaFolioDAO.consultaFolioEnvioMail(consertec, folio, ordenamiento, fechaInicial,fechaFinal, empresa, idempresa);
         } 
         catch (SQLException sqlE) {
             throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                     "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
         } 
         finally {
             try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
         }
         logger.debug("Lista generada: " +
             (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
                                   (", el tama�o es: " +
                                		   foliosMTE.size())));

         return foliosMTE;
     }
    
    
    public List consultaEsnImeiParaEnviarPorCorreo(String esnImei,Integer ordenamiento, Integer criterioOrdenamiento, String fechaInicial, String fechaFinal, String empresa, Integer inicio, Integer fin, String idempresa) throws ECACException {
   	 logger.debug("Entra a consultaEsnImeiParaEnviarPorCorreo");

        List foliosMTE;
        Connection consertec=null;
        try {
            consertec = getConexion();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        try {
       	 foliosMTE = busquedaFolioDAO.consultaEsnImeiEnvioMail(consertec, esnImei,ordenamiento, criterioOrdenamiento, fechaInicial,fechaFinal, empresa,inicio,fin,idempresa);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Lista generada: " +
            (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
                                  (", el tama�o es: " +
                               		   foliosMTE.size())));

        return foliosMTE;
    }
    
    public List consultaFechasParaEnviarPorCorreo(String fechaInicial, String fechaFinal, String empresa, Integer orden, Integer criterioOrden, Integer inicio, Integer fin, String estatus, String idempresa) throws ECACException {
      	 logger.debug("Entra a consultaFechasParaEnviarPorCorreo");

           List foliosMTE;
           Connection consertec=null;
           try {
               consertec = getConexion();
           } catch (Exception e1) {
               e1.printStackTrace();
           }

           try {
          	 foliosMTE = busquedaFolioDAO.consultaFechasEnvioMail(consertec, fechaInicial, fechaFinal, empresa, orden, criterioOrden, inicio, fin,estatus, idempresa);
           } 
           catch (SQLException sqlE) {
               throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                       "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
           } 
           finally {
               try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
           }
           logger.debug("Lista generada: " +
               (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
                                     (", el tama�o es: " +
                                  		   foliosMTE.size())));

           return foliosMTE;
       }

    public List<XMLMarcasVO> consultaEquiposTradeIn(String claveUsuario) throws ECACException {
        logger.debug("Entra a consultaEquiposTradeIn");

           List<XMLMarcasVO> foliosTradeIn = null;
           List<XMLFallasVO> catFallas = new ArrayList <XMLFallasVO>();
           Connection consertec=null;
   		try {
   			consertec = getConexion();
   		} catch (Exception e1) {
   			e1.printStackTrace();
   		}

           try {        	 
        	   XMLUsrVO xmlUsr = usrXMLService.cveMarca(claveUsuario);
        	   if(xmlUsr.getFechaUltima() == null){        		           	   
        		    DateFormat formatoDeHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        		    Date datefechaActual = new Date();
        		    datefechaActual.setHours(0);//Reinicia la hora        		            		   
        	        String fecha = null;         	        
        	        fecha = formatoDeHora.format(datefechaActual);
        	        logger.debug("Fecha nueva" + fecha); 
        	        xmlUsr.setFechaUltima(fecha);
        	   }
        	   
        	   catFallas = busquedaFolioDAO.consultaFallas(consertec,xmlUsr.getCveMarca());			        	         	   
        	   foliosTradeIn = busquedaFolioDAO.consultaEquiposTradeIn(consertec, xmlUsr, catFallas);
        	   if(foliosTradeIn!=null && foliosTradeIn.size() > 1){
        		   usrXMLService.actualizaFecha(claveUsuario);
        	   }
           } 
           catch (SQLException sqlE) {
               throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                       "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
           }  catch (Exception e) {
				// TODO Bloque catch generado autom�ticamente
				e.printStackTrace();
			}
           finally {
               try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
           }
           logger.debug("Lista generada: " +
               (foliosTradeIn.isEmpty() ? ":( No se encontro nada..." :
                                     (", el tama�o es: " +
                                    		 foliosTradeIn.size())));

           return foliosTradeIn;
       }
   
    public FolioVO consultaFolioMTE(String folio, String empresa, String idempresa) throws ECACException {
        logger.debug("Entra a consultaFolioMTE");

        FolioVO folioMTE;
        Connection consertec=null;
		try {
			consertec = getConexion();
		} catch (Exception e1) {
			e1.printStackTrace();
		}

        try {
        	folioMTE = busquedaFolioDAO.consultaFolioMTE(consertec, folio, empresa, idempresa);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
        logger.debug("Sale de consultaFolioMTE");
        return folioMTE;
    }
    
    public List consultaHistFolio(String folio, String empresa, String idempresa) throws ECACException {
     	 logger.debug("Entra a consultaHistFolio");

          List foliosMTE;
          Connection consertec=null;
          try {
              consertec = getConexion();
          } catch (Exception e1) {
              e1.printStackTrace();
          }

          try {
         	 foliosMTE = busquedaFolioDAO.consultaHistFolio(consertec,  folio, empresa, idempresa);
          } 
          catch (SQLException sqlE) {
              throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                      "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
          } 
          finally {
              try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
          }
          logger.debug("Lista generada: " +
              (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
                                    (", el tama�o es: " +
                                 		   foliosMTE.size())));

          return foliosMTE;
      }
    
    public List consultarFolioByEsnImei(String esnImei, String folio) throws ECACException {
    	 logger.debug("Entra a consultarFolioByEsnImei");

         List listaFolioSmart;
         Connection consertec=null;
         try {
             consertec = getConexion();
         } catch (Exception e1) {
             e1.printStackTrace();
         }

         try {
       	  listaFolioSmart = busquedaFolioDAO.consultarFolioByEsnImei(consertec, esnImei, folio);
         } 
         catch (SQLException sqlE) {
             throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                     "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
         } 
         finally {
             try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
         }
         logger.debug("Lista generada: " +
             (listaFolioSmart.isEmpty() ? ":( No se encontro nada..." :
                                   (", el tama�o es: " +
                                   		listaFolioSmart.size())));

         return listaFolioSmart;
     }
    
    public FolioVO consultaBasicaBes(String esnImei) throws ECACException {
    	logger.debug("Entra a consultaBasicaBes()");
    	
    	FolioVO folio = new FolioVO();
    	Connection consertec=null;
        try {
            consertec = getConexion();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        try {
        	folio = busquedaFolioDAO.consultaBasicaBes(consertec, esnImei);
        } 
        catch (SQLException sqlE) {
            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
        } 
        finally {
            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    	
    	return folio;
    }

    
    public List consultarFolioSmart(String folioSmart) throws ECACException {
     	 logger.debug("Entra a consultaFolioSmart");

          List listaFolioSmart;
          Connection consertec=null;
          try {
              consertec = getConexion();
          } catch (Exception e1) {
              e1.printStackTrace();
          }

          try {
        	  listaFolioSmart = busquedaFolioDAO.consultarFolioSmart(consertec, folioSmart);
          } 
          catch (SQLException sqlE) {
              throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                      "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
          } 
          finally {
              try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
          }
          logger.debug("Lista generada: " +
              (listaFolioSmart.isEmpty() ? ":( No se encontro nada..." :
                                    (", el tama�o es: " +
                                    		listaFolioSmart.size())));

          return listaFolioSmart;
      }

    public List catalogoMarcaModelo() throws ECACException {
    	 logger.debug("Entra a catalogoMarcaModelo");

         List catalogoMarcaModelo;
         Connection consertec=null;
         try {
             consertec = getConexion();
         } catch (Exception e1) {
             e1.printStackTrace();
         }

         try {
        	 catalogoMarcaModelo = busquedaFolioDAO.catalogoMarcaModelo(consertec);
         } 
         catch (SQLException sqlE) {
             throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
                     "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
         } 
         finally {
             try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
         }
         logger.debug("Lista generada: " +
             (catalogoMarcaModelo.isEmpty() ? ":( No se encontro nada..." :
                                   (", el tama�o es: " +
                                		   catalogoMarcaModelo.size())));

         return catalogoMarcaModelo;
     }
    
	public void updateStatusToSmart(String esnImei, String idEstatus, String folio, String cveUser) throws ECACException, SQLException {
		
		logger.debug("Entra a updateStatusToSmart");
		Connection connection = null;
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			busquedaFolioDAO.updateStatusToSmart(connection, esnImei, idEstatus, folio, cveUser);
		} finally {
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	public Boolean verifyDiagnostic( String folio) throws ECACException, SQLException {
		
		logger.debug("Entra a verifyDiagnostic");
		Boolean existeDiagnostico = false;
		Connection connection = null;
		
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			existeDiagnostico = busquedaFolioDAO.verifyDiagnostic(connection, folio);
		} finally {
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return existeDiagnostico;
	}
	
	public String searchLastEsnImei(String esnImei) throws ECACException, SQLException {
		
		logger.debug("Entra a updateStatusToSmart");
		Connection connection = null;
		String folio = "";
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			folio = busquedaFolioDAO.searchLastEsnImei(connection, esnImei);
		} finally {
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return folio;
	}
	
public String getComentario(String folio) throws ECACException, SQLException {
		
		logger.debug("Entra a getComentario");
		Connection connection = null;
		String comentario = "";
		try {
			connection = getConexion();
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			comentario = busquedaFolioDAO.getComentario(connection, folio);
		} finally {
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return comentario;
	}
    
	 public boolean activeUser(String cveUsuario) throws ECACException {
         logger.debug("Entra a activeUser con usuario::: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: cveUsuario]");
         boolean verificacion = false;
	        
	        Connection consertec=null;
			try {
				consertec = getConexion();
			} catch (Exception e1) {
				e1.printStackTrace();
			}

	        try {
	        	verificacion = busquedaFolioDAO.activeUser(consertec, cveUsuario);
	        } 
	        catch (SQLException sqlE) {
	            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
	                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
	        } 
	        finally {
	            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
	        }
	        logger.debug("Sale de activeUser con " + verificacion);
	        return verificacion;
	    }
	 
	 public boolean imeiExist(String esnImei) throws ECACException {
         logger.debug("Entra a imeiExist con esnImei: {}", LogUtils.sanitize(esnImei));
	        boolean verificacion = false;
	        
	        Connection consertec=null;
			try {
				consertec = getConexion();
			} catch (Exception e1) {
				e1.printStackTrace();
			}

	        try {
	        	verificacion = busquedaFolioDAO.imeiExist(consertec, esnImei);
	        } 
	        catch (SQLException sqlE) {
	            throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
	                    "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
	        } 
	        finally {
	            try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
	        }
	        logger.debug("Sale de imeiExist");
	        return verificacion;
	    }
	 
		public void updateLastLogIn(String cveUser) throws ECACException, SQLException {
			
			logger.debug("Entra a updateLastLogIn para Sistemas R9");
			Connection connection = null;
			try {
				connection = getConexion();
			} catch (Exception e) {
				e.printStackTrace();
			}

			try {
				busquedaFolioDAO.updateLastLogIn(connection, cveUser);
			} finally {
				try {
					if (connection != null)
						connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			
		}
		
		 public List consultaHistFolioPDF(String folio, String empresa, String idempresa) throws ECACException {
	    	 logger.debug("Entra a consultaHistFolio");

	         List foliosMTE;
	         Connection consertec=null;
	         try {
	             consertec = getConexion();
	         } catch (Exception e1) {
	             e1.printStackTrace();
	         }

	         try {
	        	 foliosMTE = busquedaFolioDAO.consultaHistFolioPDF(consertec,  folio, empresa, idempresa);
	         } 
	         catch (SQLException sqlE) {
	             throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
	                     "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
	         } 
	         finally {
	             try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
	         }
	         logger.debug("Lista generada: " +
	             (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
	                                   (", el tama�o es: " +
	                                		   foliosMTE.size())));

	         return foliosMTE;
	     }
		 public String getNameByCveUser(String cveUser) throws ECACException, SQLException {
				
				logger.debug("Entra a getNameByCveUser para Sistemas R9");
				Connection connection = null;
				String nombreA = null;
				try {
					connection = getConexion();
				} catch (Exception e) {
					e.printStackTrace();
				}

				try {
					nombreA = busquedaFolioDAO.getNameByCveUser(connection, cveUser);
				} finally {
					try {
						if (connection != null)
							connection.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				return nombreA;
			}
					
			public void insertDiagnosticToSmart(String folio, String nombre, String cveUser) throws ECACException, SQLException {
				
				logger.debug("Entra a insertDiagnosticToSmart");
				Connection connection = null;
				try {
					connection = getConexion();
				} catch (Exception e) {
					e.printStackTrace();
				}

				try {
					busquedaFolioDAO.insertDiagnosticToSmart(connection, folio, nombre, cveUser);
				} finally {
					try {
						if (connection != null)
							connection.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				
			}
			
			public String consultaAlmacenECAC(String cveOf) throws SQLException {
				
				logger.debug("Entra a consultaAlmacenECAC");
				Connection connection = null;
				String almacenECAC = "";
				try {
					connection = getConexion();
				} catch (Exception e) {
					e.printStackTrace();
				}

				try {
					almacenECAC = almacenDAO.consultaAlmacenECAC(connection, cveOf);
				} finally {
					try {
						if (connection != null)
							connection.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				return almacenECAC; 
				
			}
			 public List consultaGeneralTU(String esnimei, String linea, 
			    		String nomCliente, String app, String apm, String folio) throws ECACException {
		      	 logger.debug("Entra a consultaGeneralTU");

		           List foliosMTE;
		           Connection consertec=null;
		           try {
		               consertec = getConexion();
		           } catch (Exception e1) {
		               e1.printStackTrace();
		           }

		           try {
		          	 foliosMTE = busquedaFolioDAO.consultaGeneralTU(consertec, esnimei, linea, nomCliente, app, apm, folio);
		           } 
		           catch (SQLException sqlE) {
		               throw new ECACException(sqlE, ECACException.DB_ERROR_CODE,
		                       "[ST:CFS_CFBD-01] - " + ERROR_CONSULTAR);
		           } 
		           finally {
		               try { if (consertec != null) consertec.close(); } catch (SQLException e) { e.printStackTrace(); }
		           }
		           logger.debug("Lista generada: " +
		               (foliosMTE.isEmpty() ? ":( No se encontro nada..." :
		                                     (", el tama�o es: " +
		                                  		   foliosMTE.size())));

		           return foliosMTE;
		       }
	
			 public String consultaFzaVentas(String cveOf) throws SQLException {
					
					logger.debug("Entra a consultaFzaVentas");
					Connection connection = null;
					String fzaVentas = "";
					try {
						connection = getConexion();
					} catch (Exception e) {
						e.printStackTrace();
					}

					try {
						fzaVentas = consultasSertecDAO.getFzaVenta(connection, cveOf);
					} finally {
						try {
							if (connection != null)
								connection.close();
						} catch (SQLException e) {
							e.printStackTrace();
						}
					}
					return fzaVentas; 
					
				}
			    
			 	// Ocupa el m�todo consultaNuevoESNImei de BusquedaFolioDAO para validar si el folio tiene
			 	// nuevo IMEI asignado
				public String consultaNuevoImei(String folio) throws SQLException{
			    	
			    	String nuevoImei;
			    	
			    	logger.debug("Entra al m�todo consultaNuevoImei()");
			    	
			    	Connection consertec=null;
			    	
					try {
						consertec = getConexion();
						logger.debug("Se estableci� la conexi�n");
					} catch (Exception e1) {
						e1.printStackTrace();
						logger.debug("No se estableci� la conexi�n");
					}
					
					try {
						nuevoImei = busquedaFolioDAO.consultaNuevoESNImei(consertec, folio);
                        logger.debug("Nuevo IMEI :: DATO NO IMPRIMIBLE POR VERACODE [variable omitida: nuevoImei]");
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
						return null;
					} finally {
						if (consertec != null) consertec.close();
					}
					
					logger.debug("Saliendo del m�todo consultaNuevoImei()");
					
					return nuevoImei;
			    }

	public List getHistoricoEstatus() {
		return historicoEstatus;
	}

	public void setHistoricoEstatus(List historicoEstatus) {
		this.historicoEstatus = historicoEstatus;
	}

	public List getComentarios() {
		return comentarios;
	}

	public void setComentarios(List comentarios) {
		this.comentarios = comentarios;
	}
    
    
}
