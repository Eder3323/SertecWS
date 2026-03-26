/*
 * Creado el Feb 21, 2005
 *
 * 
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ToStringBuilder;
import com.telcel.gscrm.dicrm.sertec.util.Settings;

/**
 * Representa una Oficina de Venta con sus almacenes y espor&aacute;dicos 
 * asociados.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA S. A. de C. V.
 */
public class OficinaDeVenta extends GenericCatalogBean {
    
    /**
     * La diferencia de horarios con respecto a México Centro
     */
    private int diferenciaHoraria;
    
    /**
     * Almacén default para realizar los ingresos con 969 de SAP
     */
    private String almacenDefault;
    
    /**
     * La calle donde se ubica el espor&aacute;dico.
     */
    private String calle;

    /**
     * El  n&uacute;mero exterior.
     */
    private String noExterior;

    /**
     * El  n&uacute;mero interior.
     */
    private String noInterior;

    /**
     * La colonia.
     */
    private String colonia;

    /**
     * La delegaci&oacute;n o municipio.
     */
    private String delegMun;

    /**
     * La clave de la ciudad.
     */
    private String cveCiudad;

    /**
     * La clave del estado.
     */
    private Estado estado;

    /**
     * La clave del pa&iacute;s.
     */
    private GenericCatalogBean pais;

    /**
     * El c&oacute;digo postal.
     */
    private String cp;

    /**
     * El campo direcciones dentro del cat&aacute;logo SAP. En este caso se 
     * almacenan los n&uacute;meros de tel&eacute;fono. 
     */
    private String numTelefonos;

    /**
     * El nombre de la impresora.
     */
    private String impresora;

    /**
     * Espor&aacute;dicos con los cuales puede facturar esta oficina de venta 
     * como objetos <code>Esporadico</code>.
     */
    //private List<Esporadico> esporadicos;

    /**
     * Almacenes disponibles para esta oficina de venta como objetos 
     * <code>GenericCatalogBean</code>.
     */
    //private List<Almacen> almacenes;
    
    /**
     * El identificador de la region a la cual pertenece la oficina de venta.
     */
    private String region;
    
    /**
     * La clave asignada a la oficina de venta en el sistema M2K.
     */
    private String cveM2K;
    
    /**
     * El usuario con el cual se realizar&aacute; la conexi&oacute;n a SAP.
     */
    private String usuarioSAP;
    
    /**
     * El password del usuario SAP.
     */
    private String passwdSAP;
    
    /**
     * El &aacute;mbito al cual pertenece esta oficina de ventas.
     */
    private GenericCatalogBean ambito;

    /**
     * El área a la cual pertenece esta oficina de ventas.
     */
    private GenericCatalogBean area;

    /**
     * Cadena en SAP que antecede a la regi&oacute;n, en este caso <i>RG</code>
     */
    public static final String ID_REGION_SAP = "MX";
    
    /**
     * Cadena en SAP que antecede a la regi&oacute;n, en este caso <i>RG</code>
     */
    public static final String ID_REGION_M2K = "R";
    
    /**
     * Determina el esporadico default para la oficina de ventas.
     */
    private String esporadicoDefault;
    
    /**
     * Lista con los segmentos de red asignados a la oficina de ventas
     */
    //private ArrayList<SegmentodeRedVO> listaSegmentosRed;
    
    private String segmento; 
    private int rangoInicial; 
    private int rangoFinal;
    private int consecutivo; 
    private int mes;
    private boolean foraneo; 
    
    /**
     * Identifica si una oficina de ventas es un piloto de una liberación del sistema.
     */
    private int pilot;
    
    /**
     * Construye una oficina de venta con todos sus propiedades poniendo un 
     * valor distinto de <code>null</code>, pero vac&iacute;o.
     */
    public OficinaDeVenta() {
        setActivo(Integer.valueOf(1));
        List<Almacen> almacenes = new LinkedList<Almacen>();
        almacenes.add(new Almacen()); 
        //setAlmacenes(almacenes);
        setCalle("");
        setClave("");
        setColonia("");
        setCp("");
        setCveCiudad("");
        setCveOficinaDeVenta("");
        setDelegMun("");
        setDescripcion("");
        //Esporadico esporadico = new Esporadico();
        //List<Esporadico> esporadicos = new LinkedList<Esporadico>();
        //esporadicos.add(esporadico);
        //setEsporadicos(esporadicos);
        setEstado(new Estado());
        setImpresora("");
        setNoExterior("");
        setNoInterior("");
        setNumTelefonos("");
        setPais(new GenericCatalogBean());
        setAmbito(new GenericCatalogBean());
        setArea(new GenericCatalogBean());
        setUsuarioSAP("");
        setPasswdSAP("");
        setPilot(0);
    }

    /**
     * Este método permite obtener una descripción corta de la oficina formateada en HTML
     * que se mostrará en la cabecera de la factura.
     */
    public String getDescripcionHTML() {
        return "<SPAN class='UserInfo'>C.A.C. "
            + getDescripcion()
            + " </SPAN><br><SPAN class='UserInfo'>"
            + getDireccion()
            + "</SPAN><br>";
    }

    /**
     * Construye la direcci&oacute;n de la oficina de venta.
     * @return
     */
    public String getDireccion() {
        String dir =
            getCalle()
                + " "
                + getNoExterior()
                + " "
                + getNoInterior()
                + " "
                + "Col. "
                + getColonia()
                + "Del. "
                + getDelegMun()
                + "Ciudad. "
                + getCveCiudad()
                + "Edo. "
                + getEstado().getDescripcion()
                + " "
                + getPais().getDescripcion()
                + "C.P. "
                + getCp();
        return dir;
    }

    /*public void addEsporadico(Esporadico esp) {
        if (esporadicos == null) {
            esporadicos = new LinkedList<Esporadico>();
        }
        esporadicos.add(esp);
    }*/

    /*public void addAlmacen(Almacen alm) {
        if (almacenes == null) {
            almacenes = new LinkedList<Almacen>();
        }
        almacenes.add(alm);
    }

    *//**
     * @return
     *//*
    public List<Almacen> getAlmacenes() {
        return almacenes;
    }*/

    /**
     * @return
     */
    public String getCalle() {
        return calle;
    }

    /**
     * @return
     */
    public String getColonia() {
        return colonia;
    }

    /**
     * @return
     */
    public String getCp() {
        return cp;
    }

    /**
     * @return
     */
    public String getCveCiudad() {
        return cveCiudad;
    }

    /**
     * @return
     */
    public String getDelegMun() {
        return delegMun;
    }

    /**
     * @return
     */
    /*public List<Esporadico> getEsporadicos() {
        return esporadicos;
    }*/

    /**
     * @return
     */
    public Estado getEstado() {
        return estado;
    }

    /**
     * @return
     */
    public String getImpresora() {
        return impresora;
    }

    /**
     * @return
     */
    public String getNoExterior() {
        return noExterior;
    }

    /**
     * @return
     */
    public String getNoInterior() {
        return noInterior;
    }

    /**
     * @return
     */
    public String getNumTelefonos() {
        return numTelefonos;
    }

    /**
     * @return
     */
    public GenericCatalogBean getPais() {
        return pais;
    }

    /**
     * @param list
     */
    /*public void setAlmacenes(List<Almacen> list) {
        almacenes = list;
    }*/

    /**
     * @param string
     */
    public void setCalle(String string) {
        calle = string;
    }

    /**
     * @param string
     */
    public void setColonia(String string) {
        colonia = string;
    }

    /**
     * @param string
     */
    public void setCp(String string) {
        cp = string;
    }

    /**
     * @param string
     */
    public void setCveCiudad(String string) {
        cveCiudad = string;
    }

    /**
     * @param string
     */
    public void setDelegMun(String string) {
        delegMun = string;
    }

    /**
     * @param list
     */
    /*public void setEsporadicos(List<Esporadico> list) {
        esporadicos = list;
    }*/

    /**
     * @param estado
     */
    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    /**
     * @param string
     */
    public void setImpresora(String string) {
        impresora = string;
    }

    /**
     * @param string
     */
    public void setNoExterior(String string) {
        noExterior = string;
    }

    /**
     * @param string
     */
    public void setNoInterior(String string) {
        noInterior = string;
    }

    /**
     * @param string
     */
    public void setNumTelefonos(String string) {
        numTelefonos = string;
    }

    /**
     * @param bean
     */
    public void setPais(GenericCatalogBean bean) {
        pais = bean;
    }

    public void setCveOficinaDeVenta(String cve) {
        setClave(cve);
    }

    public String getCveOficinaDeVenta() {
        return getClave();
    }

    /**
     * Obtiene el esporádico "preferente" o "preferido" para mostrarse en
     * las pantallas de selección de esporádico.
     * @return El esporádico 
     */
    /*public Esporadico getPreferedEsporadico(){
        if (getEsporadicoDefault()!=null){
            // si el esporadico default ya no esta ligado a la oficina esto
            // truena, por lo que la validacion debe realizarse, en cuyo caso
            // se devuelve el primer elemento de la lista de esporadicos
            Esporadico espo = getEsporadico(getEsporadicoDefault());
            if( espo == null ){
                espo = (Esporadico)getEsporadicos().get(0);
            }
            return espo;
        }else{
            if(getEsporadicos().size() > 0){
                return (Esporadico) getEsporadicos().get(0);
            }
            return new Esporadico();
        }
    }*/

    /**
     * Obtiene el espor&aacute;dico apuntado por <code>clave</code> configurado
     * para esta oficina de venta.
     * @param clave La clave del espor&aacute;dico.
     * @return El espor&aacute;dico que corresponde a la clave, <code>null</code>
     * si no se encuentra coincidencia. 
     */
    /*public Esporadico getEsporadico(String clave) {
        Iterator esporadicos = getEsporadicos().iterator();

        while (esporadicos.hasNext()) {
            Esporadico actual = (Esporadico) esporadicos.next();
            if (actual.getClave().equals(clave)) {
                return actual;
            }
        }
        return null;
    }*/

    /**
     * Obtiene el almac&eacute;n apuntado por <code>clave</code> configurado
     * para esta oficina de venta.
     * @param clave La clave del almac&eacute;n.
     * @return El almac&eacute;n que corresponde a la clave, <code>null</code>
     * si no se encuentra coincidencia. 
     */
    /*public Almacen getAlmacen(String clave) {
        Iterator almacenes = getAlmacenes().iterator();

        while (almacenes.hasNext()) {
            Almacen actual = (Almacen) almacenes.next();
            if (actual.getClave().equals(clave)) {
                return actual;
            }
        }
        return null;
    }*/
    /**
     * @return
     */
    public String getRegion() {
        return region;
    }

    /**
     * Actualiza el valor de la regi&oacute;n. En este caso, si el valor de la 
     * regi&oacute;n comienza con <code>ID_REGION_SAP</code> o 
     * <code>ID_REGION_M2K</code> se elimina esto, completando a dos posiciones 
     * el valor (rellenando con ceros a la izquierda en caso de ser necesario);
     * si el valor de la regi&oacute;n es <code>null</code> o la cadena 
     * vac&iacute;a, este el valor que se le asigna a la propiedad 
     * <code>region</code>.
     * @param string La cadena con la cual se desea actualizar el valor de
     * <code>region</code>que representa la regi&oacute;n
     */
    public void setRegion(String string) {
        if( StringUtils.isEmpty(string) ){
            this.region = string;
            return;
        }
        
        this.region = string;
        // caso donde la region viene de acuerdo al formato SAP (RGCX)
        if( this.region.toUpperCase().startsWith(ID_REGION_SAP) ){
            this.region = this.region.substring(2); // recortamos RG        
        }
        // caso donde la region viene de acuerdo al formato MOBILE (R
        if( this.region.toUpperCase().startsWith(ID_REGION_M2K) ){
            this.region = this.region.substring(1); // recortamos R
        }
        
        // solamente tenemos el numero de la region, le pegamos el 0 faltante
        if( !this.region.startsWith("0") && this.region.length() == 1 ){
            this.region = "0"+this.region;
        }
    }

    /**
     * @return
     */
    public GenericCatalogBean getAmbito() {
        return ambito;
    }

	/**
	 * @param bean
	 */
	public void setAmbito(GenericCatalogBean bean) {
		ambito = bean;
	}
	
	/**
	 * Obtiene la region de acuerdo al formato requerido por SAP (<i>RGXX</i>, 
	 * donde <i>XX</i> es el n&uacute;mero de regi&oacute;n a dos d&iacute;gitos.
	 * Para que este regrese correctamente la regi&oacute;n el valor de 
	 * <code>region</code> debe haber sido establecido mediante la funci&oacute;n 
	 * <code>setRegion(String)</code>.
	 * @see #setRegion(String) 
	 * @return La regi&oacute;n de acuerdo al formato SAP.
	 */
	public String getRegionSAP(){
		return ID_REGION_SAP+getRegion();
	}
	
	/**
	 * Obtiene la region de acuerdo al formato requerido por M2K (<i>RXX</i>, 
	 * donde <i>XX</i> es el n&uacute;mero de regi&oacute;n a dos d&iacute;gitos.
	 * Para que este regrese correctamente la regi&oacute;n el valor de 
	 * <code>region</code> debe haber sido establecido mediante la funci&oacute;n 
	 * <code>setRegion(String)</code>.
	 * @see #setRegion(String) 
	 * @return La regi&oacute;n de acuerdo al formato SAP.
	 */
	public String getRegionM2K(){
		return ID_REGION_M2K+getRegion();
	}
	/**
	 * @return
	 */
	public String getCveM2K() {
		return StringUtils.defaultString(cveM2K);
	}
	
	/**
	 * Obtiene el RFC correspondiente a la oficina de venta, para ponerlo como 
	 * valor por default al generar una nueva factura. Por el momento devuelve 
	 * el valor de <code>Settings.RFC_RADIOMOVIL_DIPSA</code>.
	 * @return El rfc asignado a esta oficina.
	 */
	public String getRfc(){
		return Settings.RFC_RADIOMOVIL_DIPSA;
	}
	
	/**
	 * @param string
	 */
	public void setCveM2K(String string) {
		cveM2K = string;
	}
	
	public int getRegionEntera(){
		return Integer.parseInt(getRegion());
	}
	/**
	 * @return
	 */
	public String getPasswdSAP() {
		return passwdSAP;
	}

	/**
	 * @return
	 */
	public String getUsuarioSAP() {
		return usuarioSAP;
	}

	/**
	 * @param string
	 */
	public void setPasswdSAP(String string) {
		passwdSAP = string;
	}

	/**
	 * @param string
	 */
	public void setUsuarioSAP(String string) {
		usuarioSAP = string;
	}

	/**
	 * @return Returns the esporadicoDefault.
	 */
	public String getEsporadicoDefault() {
		return esporadicoDefault;
	}
	/**
	 * @param esporadicoDefault The esporadicoDefault to set.
	 */
	public void setEsporadicoDefault(String esporadicoDefault) {
		this.esporadicoDefault = esporadicoDefault;
	}
	
	
	/**
	 * @return Returns the consecutivo.
	 */
	public int getConsecutivo() {
		return consecutivo;
	}
	/**
	 * @param consecutivo The consecutivo to set.
	 */
	public void setConsecutivo(int consecutivo) {
		this.consecutivo = consecutivo;
	}
	/**
	 * @return Returns the foraneo.
	 */
	public boolean isForaneo() {
		return foraneo;
	}
	/**
	 * @param foraneo The foraneo to set.
	 */
	public void setForaneo(boolean foraneo) {
		this.foraneo = foraneo;
	}
	/**
	 * @return Returns the mes.
	 */
	public int getMes() {
		return mes;
	}
	/**
	 * @param mes The mes to set.
	 */
	public void setMes(int mes) {
		this.mes = mes;
	}
	/**
	 * @return Returns the rangoFinal.
	 */
	public int getRangoFinal() {
		return rangoFinal;
	}
	/**
	 * @param rangoFinal The rangoFinal to set.
	 */
	public void setRangoFinal(int rangoFinal) {
		this.rangoFinal = rangoFinal;
	}
	/**
	 * @return Returns the rangoInicial.
	 */
	public int getRangoInicial() {
		return rangoInicial;
	}
	/**
	 * @param rangoInicial The rangoInicial to set.
	 */
	public void setRangoInicial(int rangoInicial) {
		this.rangoInicial = rangoInicial;
	}
	/**
	 * @return Returns the segmento.
	 */
	public String getSegmento() {
		return segmento;
	}
	/**
	 * @param segmento The segmento to set.
	 */
	public void setSegmento(String segmento) {
		this.segmento = segmento;
	}
	/**
	 * @return area
	 */
	public GenericCatalogBean getArea() {
		return area;
	}

	/**
	 * @param bean
	 */
	public void setArea(GenericCatalogBean bean) {
		area = bean;
	}

	/**
	 * Determina si una oficina de ventas es piloto en la liberacón de nueva funcionalidad en el sistema. 
	 * 
	 * @return true en caso de ser piloto, false en otro caso.
	 */
	public boolean isPilot(){
		return getPilot() > 0;
	}

	public int getPilot() {
		return pilot;
	}

	public void setPilot(int pilot) {
		this.pilot = pilot;
	}
	
	public String toString(){
        return (ToStringBuilder.reflectionToString(this));
    }
	/**
	 * @return Returns the diferenciaHoraria.
	 */
	public int getDiferenciaHoraria() {
		return diferenciaHoraria;
	}
	/**
	 * @param diferenciaHoraria The diferenciaHoraria to set.
	 */
	public void setDiferenciaHoraria(int diferenciaHoraria) {
		this.diferenciaHoraria = diferenciaHoraria;
	}
	/*	public ArrayList<SegmentodeRedVO> getListaSegmentosRed() {
        return listaSegmentosRed;
    }
    public void setListaSegmentosRed(ArrayList<SegmentodeRedVO> listaSegmentosRed) {
        this.listaSegmentosRed = listaSegmentosRed;
    }*/

	public String getAlmacenDefault() {
		return almacenDefault;
	}

	public void setAlmacenDefault(String almacenDefault) {
		this.almacenDefault = almacenDefault;
	}
}