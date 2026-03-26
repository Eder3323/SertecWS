package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import java.util.Date;
import java.util.List;


/**
 * @author VIB2AF8 Silvia Ibañez Valerio
 * @version 1.0   Bean de los Reportes
 *
 * @since 29/07/2006
 */
public class ReporteVO {
    private String folio = null;
    private Date fechaAlta = null;
    private String telefono = null;
    private String descPlataforma = null;
    private String descMarca = null;
    private String descModelo = null;
    private String esnImei = null;
    private String esnImeiNuevo = null;
    private String descEstatus = null;
    private String ingDiagnostico = null;
    private String ingRepara = null;
    private String asesor = null;
    private Date fechaPrestamo = null;
    private Date fechaDevolucion = null;
    private Date fechaEntrega = null;
    private String esnImeiPrestamo = null;
    private Integer idTelPrestamo = null;
    private String plaformaPrestamo = null;
    private String marcaPrestamo = null;
    private String modeloPrestamo = null;
    private String falla = null;
    private String reparacion = null;
    private Date fechaReparacion = null; 
    private String descCsa = null;
    private Float costo = null;
    private String noFactura = null;
    private String garantia = null;
    private String tipoReincidencia = null;
    private Date fechaEnvio = null;
    private Date fechaRegreso = null;
    private String guia = null;
    private Integer dias = null;
    private Integer cantidad = null;
    private String usuarioRepara = null;
    private String usuarioAlta = null;    
    private String nombreCac = null;
    private Date fechaEstatus = null;
    private String cliente = null;
    private String descripcion = null;
    private String diagnostico = null;
    //variables agregadas para reporte 'Equipos enviados a CSA'
    private String tipoGarantia=null;
    private String comentarioGarantia=null;

    
    //Propiedades para los filtros de la busqueda
    private String usuarioFiltro = null;
    private Integer idEstatus = null;
    private Integer idCsa = null;
    private Integer idPlataforma = null;
    private String cveMarca = null;
    private String cveModelo = null;
    private Date fechaInicial = null;
    private Date fechaFinal = null;
    private String cveOficinaVentas = null;
    private String descOficinaVentas = null;    
    private String region = null;
    private String regionales = null;    
    private Integer indicador = null;
    private Integer reporte = null;
    private Integer indicaGarantia = null;
    private String cveAlmacen=null;
    private String folioSigade=null; 
    private String tipoCliente = null;
 
    //Propiedades para los tiempo de Entrega
    private Long diasEnvio = null;
    private Long diasEntregaTotal = null;
    private Long diasEntregaCsa = null;
    private Long diasEntregaCliente = null;
    private Long tiempoPrimerEstatus = null;
    private Long diasTranscurridos = null;

    
    //Propiedades para el Reporte de Incidencia
    private Date fechaAlta2 = null;
    private Date fechaAlta3 = null;
    private String esnCambio1 = null;
    private String esnCambio2 = null;
    
    //Atributo para realizar la busqueda de Estatus en el IN
    private List paramEstatus = null;

    //Propiedades para asignar los cambios de CSA
    private String cambio = null;
    private String quienCambia = null;
    private Date fechaCambio = null;
   
    //Propiedades para saber si es reporte de CAC o CSA
    private boolean isCAC;
    //Propiedades para saber si es reporte de CAC o CSA
    private boolean is90Dias = false;
    
    //Atributos para reporte de equipos con mas fallas
    private int totalEquipos;
    private double sumaEquipos;
    private String porcentajeDeSuma;
    
    //Atributos Anexados Al por requerimiento 
    private String fechaEntregado = null;
    private String horaEntregado = null;
    private Date fechaReincidente = null;
    private Date fechaReincidenteIII = null;
    private Date fechaIncumplimiento = null;
   
    /**
     * Constructor
     */
    public ReporteVO() {
    }

    /**
     * @return El valor del atributo asesor.
     */
    public String getAsesor() {
        return asesor;
    }

    /**
     * @param asesor El valor del atributo asesor a establecer.
     */
    public void setAsesor(String asesor) {
        if ((asesor != null) && !"".equals(asesor.trim())) {
            this.asesor = asesor;
        }
    }

    /**
     * @return El valor del atributo cantidad.
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad El valor del atributo cantidad a establecer.
     */
    public void setCantidad(Integer cantidad) {
        if (cantidad != null) {
            this.cantidad = cantidad;
        }
    }

    /**
     * @return El valor del atributo costo.
     */
    public Float getCosto() {
        return costo;
    }

    /**
     * @param costo El valor del atributo costo a establecer.
     */
    public void setCosto(Float costo) {
        if (costo != null) {
            this.costo = costo;
        }
    }

    /**
     * @return El valor del atributo descCsa.
     */
    public String getDescCsa() {
        return descCsa;
    }

    /**
     * @param descCsa El valor del atributo descCsa a establecer.
     */
    public void setDescCsa(String descCsa) {
        if ((descCsa != null) && !"".equals(descCsa.trim())) {
            this.descCsa = descCsa;
        }
    }

    /**
     * @return El valor del atributo descEstatus.
     */
    public String getDescEstatus() {
        return descEstatus;
    }

    /**
     * @param descEstatus El valor del atributo descEstatus a establecer.
     */
    public void setDescEstatus(String descEstatus) {
        if ((descEstatus != null) && !"".equals(descEstatus.trim())) {
            this.descEstatus = descEstatus;
        }
    }

    /**
     * @return El valor del atributo descMarca.
     */
    public String getDescMarca() {
        return descMarca;
    }

    /**
     * @param descMarca El valor del atributo descMarca a establecer.
     */
    public void setDescMarca(String descMarca) {
        if ((descMarca != null) && !"".equals(descMarca.trim())) {
            this.descMarca = descMarca;
        }
    }

    /**
     * @return El valor del atributo descModelo.
     */
    public String getDescModelo() {
        return descModelo;
    }

    /**
     * @param descModelo El valor del atributo descModelo a establecer.
     */
    public void setDescModelo(String descModelo) {
        if ((descModelo != null) && !"".equals(descModelo.trim())) {
            this.descModelo = descModelo;
        }
    }

    /**
     * @return El valor del atributo descPlataforma.
     */
    public String getDescPlataforma() {
        return descPlataforma;
    }

    /**
     * @param descPlataforma El valor del atributo descPlataforma a establecer.
     */
    public void setDescPlataforma(String descPlataforma) {
        if ((descPlataforma != null) && !"".equals(descPlataforma.trim())) {
            this.descPlataforma = descPlataforma;
        }
    }

    /**
     * @return El valor del atributo dias.
     */
    public Integer getDias() {
        return dias;
    }

    /**
     * @param dias El valor del atributo dias a establecer.
     */
    public void setDias(Integer dias) {
        if (dias != null) {
            this.dias = dias;
        }
    }

    /**
     * @return El valor del atributo esnImei.
     */
    public String getEsnImei() {
        return esnImei;
    }

    /**
     * @param esnImei El valor del atributo esnImei a establecer.
     */
    public void setEsnImei(String esnImei) {
        if ((esnImei != null) && !"".equals(esnImei.trim())) {
            this.esnImei = esnImei;
        }
    }

    /**
     * @return El valor del atributo esnImeiNuevo.
     */
    public String getEsnImeiNuevo() {
        return esnImeiNuevo;
    }

    /**
     * @param esnImeiNuevo El valor del atributo esnImeiNuevo a establecer.
     */
    public void setEsnImeiNuevo(String esnImeiNuevo) {
        if ((esnImeiNuevo != null) && !"".equals(esnImeiNuevo.trim())) {
            this.esnImeiNuevo = esnImeiNuevo;
        }
    }

    /**
     * @return El valor del atributo esnImeiPrestamo.
     */
    public String getEsnImeiPrestamo() {
        return esnImeiPrestamo;
    }

    /**
     * @param esnImeiPrestamo El valor del atributo esnImeiPrestamo a establecer.
     */
    public void setEsnImeiPrestamo(String esnImeiPrestamo) {
        if ((esnImeiPrestamo != null) && !"".equals(esnImeiPrestamo.trim())) {
            this.esnImeiPrestamo = esnImeiPrestamo;
        }
    }

    /**
     * @return El valor del atributo falla.
     */
    public String getFalla() {
        return falla;
    }

    /**
     * @param falla El valor del atributo falla a establecer.
     */
    public void setFalla(String falla) {
        if ((falla != null) && !"".equals(falla.trim())) {
            this.falla = falla;
        }
    }

    /**
     * @return El valor del atributo fechaAlta.
     */
    public Date getFechaAlta() {
        return fechaAlta;
    }

    /**
     * Metodo: getFechaAltaStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaAltaStringLarge() {
        return DateUtil.dateLargeToString(fechaAlta);
    }

    /**
     * @param fechaAlta El valor del atributo fechaAlta a establecer.
     */
    public void setFechaAlta(Date fechaAlta) {
        if (fechaAlta != null) {
            this.fechaAlta = fechaAlta;
        }
    }

    /**
     * @return El valor del atributo fechaDevolucion.
     */
    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    /**
     * @param fechaDevolucion El valor del atributo fechaDevolucion a establecer.
     */
    public void setFechaDevolucion(Date fechaDevolucion) {
        if (fechaDevolucion != null) {
            this.fechaDevolucion = fechaDevolucion;
        }
    }

    /**
     * @return El valor del atributo fechaEntrega.
     */
    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    /**
     * Metodo: getFechaEntregaStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaEntregaStringLarge() {
        return DateUtil.dateLargeToString(fechaEntrega);
    }

    /**
     * @param fechaEntrega El valor del atributo fechaEntrega a establecer.
     */
    public void setFechaEntrega(Date fechaEntrega) {
        if (fechaEntrega != null) {
            this.fechaEntrega = fechaEntrega;
        }
    }

    /**
     * @return El valor del atributo fechaEnvio.
     */
    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    /**
     * Metodo: getFechaEnvioStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaEnvioStringLarge() {
        return DateUtil.dateLargeToString(fechaEnvio);
    }

    /**
     * @param fechaEnvio El valor del atributo fechaEnvio a establecer.
     */
    public void setFechaEnvio(Date fechaEnvio) {
        if (fechaEnvio != null) {
            this.fechaEnvio = fechaEnvio;
        }
    }

    /**
     * @return El valor del atributo fechaPrestamo.
     */
    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    /**
     * Metodo: getFechaPrestamoString
     *
     * @return String con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaPrestamoString() {
        return DateUtil.dateToString(fechaPrestamo);
    }

    /**
     * @param fechaPrestamo El valor del atributo fechaPrestamo a establecer.
     */
    public void setFechaPrestamo(Date fechaPrestamo) {
        if (fechaPrestamo != null) {
            this.fechaPrestamo = fechaPrestamo;
        }
    }

    /**
     * @return El valor del atributo fechaRegreso.
     */
    public Date getFechaRegreso() {
        return fechaRegreso;
    }

    /**
     * Metodo: getFechaRegresoString
     *
     * @return String con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaRegresoString() {
        return DateUtil.dateToString(fechaRegreso);
    }

    /**
     * @param fechaRegreso El valor del atributo fechaRegreso a establecer.
     */
    public void setFechaRegreso(Date fechaRegreso) {
        if (fechaRegreso != null) {
            this.fechaRegreso = fechaRegreso;
        }
    }

    /**
     * @return El valor del atributo folio.
     */
    public String getFolio() {
        return folio;
    }

    /**
     * @param folio El valor del atributo folio a establecer.
     */
    public void setFolio(String folio) {
        if ((folio != null) && !"".equals(folio.trim())) {
            this.folio = folio;
        }
    }

    /**
     * @return El valor del atributo garantia.
     */
    public String getGarantia() {
        return garantia;
    }

    /**
     * @param garantia El valor del atributo garantia a establecer.
     */
    public void setGarantia(String garantia) {
        if ((garantia != null) && !"".equals(garantia.trim())) {
            this.garantia = garantia;
        }
    }

    /**
     * @return El valor del atributo guia.
     */
    public String getGuia() {
        return guia;
    }

    /**
     * @param guia El valor del atributo guia a establecer.
     */
    public void setGuia(String guia) {
        if ((guia != null) && !"".equals(guia.trim())) {
            this.guia = guia;
        }
    }

    /**
     * @return El valor del atributo idTelPrestamo.
     */
    public Integer getIdTelPrestamo() {
        return idTelPrestamo;
    }

    /**
     * @param idTelPrestamo El valor del atributo idTelPrestamo a establecer.
     */
    public void setIdTelPrestamo(Integer idTelPrestamo) {
        if (idTelPrestamo != null) {
            this.idTelPrestamo = idTelPrestamo;
        }
    }

    /**
     * @return El valor del atributo marcaPrestamo.
     */
    public String getMarcaPrestamo() {
        return marcaPrestamo;
    }

    /**
     * @param marcaPrestamo El valor del atributo marcaPrestamo a establecer.
     */
    public void setMarcaPrestamo(String marcaPrestamo) {
        if ((marcaPrestamo != null) && !"".equals(marcaPrestamo.trim())) {
            this.marcaPrestamo = marcaPrestamo;
        }
    }

    /**
     * @return El valor del atributo modeloPrestamo.
     */
    public String getModeloPrestamo() {
        return modeloPrestamo;
    }

    /**
     * @param modeloPrestamo El valor del atributo modeloPrestamo a establecer.
     */
    public void setModeloPrestamo(String modeloPrestamo) {
        if ((modeloPrestamo != null) && !"".equals(modeloPrestamo.trim())) {
            this.modeloPrestamo = modeloPrestamo;
        }
    }

    /**
     * @return El valor del atributo noFactura.
     */
    public String getNoFactura() {
        return noFactura;
    }

    /**
     * @param noFactura El valor del atributo noFactura a establecer.
     */
    public void setNoFactura(String noFactura) {
        if ((noFactura != null) && !"".equals(noFactura.trim())) {
            this.noFactura = noFactura;
        }
    }

    /**
     * @return El valor del atributo plaformaPrestamo.
     */
    public String getPlaformaPrestamo() {
        return plaformaPrestamo;
    }

    /**
     * @param plaformaPrestamo El valor del atributo plaformaPrestamo a establecer.
     */
    public void setPlaformaPrestamo(String plaformaPrestamo) {
        if ((plaformaPrestamo != null) && !"".equals(plaformaPrestamo.trim())) {
            this.plaformaPrestamo = plaformaPrestamo;
        }
    }

    /**
     * @return El valor del atributo reparacion.
     */
    public String getReparacion() {
        return reparacion;
    }

    /**
     * @param reparacion El valor del atributo reparacion a establecer.
     */
    public void setReparacion(String reparacion) {
        if ((reparacion != null) && !"".equals(reparacion.trim())) {
            this.reparacion = reparacion;
        }
    }

    /**
     * @return El valor del atributo telefono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * @param telefono El valor del atributo telefono a establecer.
     */
    public void setTelefono(String telefono) {
        if ((telefono != null) && !"".equals(telefono.trim())) {
            this.telefono = telefono;
        }
    }

    /**
     * @return El valor del atributo tipoReincidencia.
     */
    public String getTipoReincidencia() {
        return tipoReincidencia;
    }

    /**
     * @param tipoReincidencia El valor del atributo tipoReincidencia a establecer.
     */
    public void setTipoReincidencia(String tipoReincidencia) {
        if ((tipoReincidencia != null) && !"".equals(tipoReincidencia.trim())) {
            this.tipoReincidencia = tipoReincidencia;
        }
    }

    /**
     * @return El valor del atributo usuarioRepara.
     */
    public String getUsuarioRepara() {
        return usuarioRepara;
    }

    /**
     * @param usuarioRepara El valor del atributo usuarioRepara a establecer.
     */
    public void setUsuarioRepara(String usuarioRepara) {
        if ((usuarioRepara != null) && !"".equals(usuarioRepara.trim())) {
            this.usuarioRepara = usuarioRepara;
        }
    }

    /**
     * @return El valor del atributo cveMarca.
     */
    public String getCveMarca() {
        return cveMarca;
    }

    /**
     * @param cveMarca El valor del atributo cveMarca a establecer.
     */
    public void setCveMarca(String cveMarca) {
        if ((cveMarca != null) && !"".equals(cveMarca.trim())) {
            this.cveMarca = cveMarca;
        }
    }

    /**
     * @return El valor del atributo cveModelo.
     */
    public String getCveModelo() {
        return cveModelo;
    }

    /**
     * @param cveModelo El valor del atributo cveModelo a establecer.
     */
    public void setCveModelo(String cveModelo) {
        if ((cveModelo != null) && !"".equals(cveModelo.trim())) {
            this.cveModelo = cveModelo;
        }
    }

    /**
     * @return El valor del atributo fechaFinal.
     */
    public Date getFechaFinal() {
        return fechaFinal;
    }

    /**
     * @param fechaFinal El valor del atributo fechaFinal a establecer.
     */
    public void setFechaFinal(Date fechaFinal) {
        if (fechaFinal != null) {
            this.fechaFinal = fechaFinal;
        }
    }

    /**
     * @return El valor del atributo fechaInicial.
     */
    public Date getFechaInicial() {
        return fechaInicial;
    }

    /**
     * @param fechaInicial El valor del atributo fechaInicial a establecer.
     */
    public void setFechaInicial(Date fechaInicial) {
        if (fechaInicial != null) {
            this.fechaInicial = fechaInicial;
        }
    }

    /**
     * @return El valor del atributo idCsa.
     */
    public Integer getIdCsa() {
        return idCsa;
    }

    /**
     * @param idCsa El valor del atributo idCsa a establecer.
     */
    public void setIdCsa(Integer idCsa) {
        if (idCsa != null) {
            this.idCsa = idCsa;
        }
    }

    /**
     * @return El valor del atributo idEstatus.
     */
    public Integer getIdEstatus() {
        return idEstatus;
    }

    /**
     * @param idEstatus El valor del atributo idEstatus a establecer.
     */
    public void setIdEstatus(Integer idEstatus) {
        if (idEstatus != null) {
            this.idEstatus = idEstatus;
        }
    }

    /**
     * @return El valor del atributo idPlataforma.
     */
    public Integer getIdPlataforma() {
        return idPlataforma;
    }

    /**
     * @param idPlataforma El valor del atributo idPlataforma a establecer.
     */
    public void setIdPlataforma(Integer idPlataforma) {
        if (idPlataforma != null) {
            this.idPlataforma = idPlataforma;
        }
    }

    /**
     * @return El valor del atributo usuarioFiltro.
     */
    public String getUsuarioFiltro() {
        return usuarioFiltro;
    }

    /**
     * @param usuarioFiltro El valor del atributo usuarioFiltro a establecer.
     */
    public void setUsuarioFiltro(String usuarioFiltro) {
        if ((usuarioFiltro != null) && !"".equals(usuarioFiltro.trim())) {
            this.usuarioFiltro = usuarioFiltro;
        }
    }

    /**
     * @return El valor del atributo cveOficinaVentas.
     */
    public String getCveOficinaVentas() {
        return cveOficinaVentas;
    }

    /**
     * @param cveOficinaVentas El valor del atributo cveOficinaVentas a establecer.
     */
    public void setCveOficinaVentas(String cveOficinaVentas) {
        if ((cveOficinaVentas != null) && !"".equals(cveOficinaVentas.trim())) {
            this.cveOficinaVentas = cveOficinaVentas;
        }
    }

    /**
     * @return El valor del atributo nombreCac.
     */
    public String getNombreCac() {
        return nombreCac;
    }

    /**
     * @param nombreCac El valor del atributo nombreCac a establecer.
     */
    public void setNombreCac(String nombreCac) {
        if ((nombreCac != null) && !"".equals(nombreCac.trim())) {
            this.nombreCac = nombreCac;
        }
    }

    /**
     * @return El valor del atributo region.
     */
    public String getRegion() {
        return region;
    }

    /**
     * @param region El valor del atributo region a establecer.
     */
    public void setRegion(String region) {
        if ((region != null) && !"".equals(region.trim())) {
            this.region = region;
        }
    }

    /**
     * @return El valor del atributo ingDiagnostico.
     */
    public String getIngDiagnostico() {
        return ingDiagnostico;
    }

    /**
     * @param ingDiagnostico El valor del atributo ingDiagnostico a establecer.
     */
    public void setIngDiagnostico(String ingDiagnostico) {
        if ((ingDiagnostico != null) && !"".equals(ingDiagnostico.trim())) {
            this.ingDiagnostico = ingDiagnostico;
        }
    }

    /**
     * @return El valor del atributo ingRepara.
     */
    public String getIngRepara() {
        return ingRepara;
    }

    /**
     * @param ingRepara El valor del atributo ingRepara a establecer.
     */
    public void setIngRepara(String ingRepara) {
        if ((ingRepara != null) && !"".equals(ingRepara.trim())) {
            this.ingRepara = ingRepara;
        }
    }

    /**
     * @return El valor del atributo indicador.
     */
    public Integer getIndicador() {
        return indicador;
    }

    /**
     * @param indicador El valor del atributo indicador a establecer.
     */
    public void setIndicador(Integer indicador) {
        if (indicador != null) {
            this.indicador = indicador;
        }
    }

    /**
     * @return El valor del atributo reporte.
     */
    public Integer getReporte() {
        return reporte;
    }

    /**
     * @param reporte El valor del atributo reporte a establecer.
     */
    public void setReporte(Integer reporte) {
        if (reporte != null) {
            this.reporte = reporte;
        }
    }

    /**
     * @return El valor del atributo indicaGarantia.
     */
    public Integer getIndicaGarantia() {
        return indicaGarantia;
    }

    /**
     * @param indicaGarantia El valor del atributo indicaGarantia a establecer.
     */
    public void setIndicaGarantia(Integer indicaGarantia) {
        if (indicaGarantia != null) {
            this.indicaGarantia = indicaGarantia;
        }
    }

    /**
     * Sobreescribimos el metodo para que nos muestre las propiedades del VO
     *
     * @return Un String con las propiedades del VO
     */
    public String toString() {
        return ReflectionToStringBuilder
        .reflectionToString(this, ToStringStyle.DEFAULT_STYLE, true);
    }
    /**
     * @return El valor del atributo diasEntregaCliente.
     */
    public Long getDiasEntregaCliente() {
        return diasEntregaCliente;
    }
    /**
     * @param diasEntregaCliente El valor del atributo diasEntregaCliente a establecer.
     */
    public void setDiasEntregaCliente(Long diasEntregaCliente) {
        if (diasEntregaCliente != null) {
            this.diasEntregaCliente = diasEntregaCliente;
        }
    }
    /**
     * @return El valor del atributo diasEntregaCsa.
     */
    public Long getDiasEntregaCsa() {
        return diasEntregaCsa;
    }
    /**
     * @param diasEntregaCsa El valor del atributo diasEntregaCsa a establecer.
     */
    public void setDiasEntregaCsa(Long diasEntregaCsa) {
        if (diasEntregaCsa != null) {
            this.diasEntregaCsa = diasEntregaCsa;
        }
    }
    /**
     * @return El valor del atributo diasEntregaTotal.
     */
    public Long getDiasEntregaTotal() {
        return diasEntregaTotal;
    }
    /**
     * @param diasEntregaTotal El valor del atributo diasEntregaTotal a establecer.
     */
    public void setDiasEntregaTotal(Long diasEntregaTotal) {
        if (diasEntregaTotal != null) {
            this.diasEntregaTotal = diasEntregaTotal;
        }
    }
    /**
     * @return El valor del atributo diasEnvio.
     */
    public Long getDiasEnvio() {
        return diasEnvio;
    }
    /**
     * @param diasEnvio El valor del atributo diasEnvio a establecer.
     */
    public void setDiasEnvio(Long diasEnvio) {
        if (diasEnvio != null) {
            this.diasEnvio = diasEnvio;
        }
    }
    
    /**
     * @return El valor del atributo fechaReparacion.
     */
    public Date getFechaReparacion() {
        return fechaReparacion;
    }
    
    /**
     * Metodo: getFechaReparacionStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaReparacionStringLarge() {
        return DateUtil.dateLargeToString(fechaReparacion);
    }
    
    /**
     * @param fechaReparacion El valor del atributo fechaReparacion a establecer.
     */
    public void setFechaReparacion(Date fechaReparacion) {
        if (fechaReparacion != null) {
            this.fechaReparacion = fechaReparacion;
        }
        
    }
    /**
     * @return El valor del atributo esnCambio1.
     */
    public String getEsnCambio1() {
        return esnCambio1;
    }
    /**
     * @param esnCambio1 El valor del atributo esnCambio1 a establecer.
     */
    public void setEsnCambio1(String esnCambio1) {
        if ((esnCambio1 != null) && !"".equals(esnCambio1.trim())) {
            this.esnCambio1 = esnCambio1;
        }
    }
    /**
     * @return El valor del atributo esnCambio2.
     */
    public String getEsnCambio2() {
        return esnCambio2;
    }
    /**
     * @param esnCambio2 El valor del atributo esnCambio2 a establecer.
     */
    public void setEsnCambio2(String esnCambio2) {
        if ((esnCambio2 != null) && !"".equals(esnCambio2.trim())) {
            this.esnCambio2 = esnCambio2;
        }
    }
    /**
     * @return El valor del atributo fechaAlta2.
     */
    public Date getFechaAlta2() {
        return fechaAlta2;
    }
    
    /**
     * Metodo: getFechaAlta2StringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaAlta2StringLarge() {
        return DateUtil.dateLargeToString(fechaAlta2);
    }
    
    /**
     * @param fechaAlta2 El valor del atributo fechaAlta2 a establecer.
     */
    public void setFechaAlta2(Date fechaAlta2) {
        if (fechaAlta2 != null) {
            this.fechaAlta2 = fechaAlta2;
        }
    }
    /**
     * @return El valor del atributo fechaAlta3.
     */
    public Date getFechaAlta3() {
        return fechaAlta3;
    }
    
    /**
     * Metodo: getFechaAlta3StringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaAlta3StringLarge() {
        return DateUtil.dateLargeToString(fechaAlta3);
    }
    /**
     * @param fechaAlta3 El valor del atributo fechaAlta3 a establecer.
     */
    public void setFechaAlta3(Date fechaAlta3) {
        if (fechaAlta3 != null) {
            this.fechaAlta3 = fechaAlta3;
        }
    }
    
    /**
     * @return Devuelve paramEstatus.
     */
    public List getParamEstatus() {
        return paramEstatus;
    }

    /**
     * @param paramEstatus El paramEstatus a establecer.
     */
    public void setParamEstatus(List paramEstatus) {
        this.paramEstatus = paramEstatus;
    }
    
    /**
     * @return El valor del atributo cambio.
     */
    public String getCambio() {
        return cambio;
    }
    /**
     * @param cambio El valor del atributo cambio a establecer.
     */
    public void setCambio(String cambio) {
        this.cambio = cambio;
    }
    /**
     * @return El valor del atributo fechaCambioStringLarge.
     */
    public String getFechaCambioStringLarge() {
        return DateUtil.dateLargeToString(fechaCambio);
    }
    
    public String getFechaEstatusStringLarge() {
        return DateUtil.dateLargeToString(fechaEstatus);
    }
    
    /**
     * @return El valor del atributo fechaCambio.
     */
    public Date getFechaCambio() {
        return fechaCambio;
    }
    /**
     * @param fechaCambio El valor del atributo fechaCambio a establecer.
     */
    public void setFechaCambio(Date fechaCambio) {
        this.fechaCambio = fechaCambio;
    }
    /**
     * @return El valor del atributo quienCambia.
     */
    public String getQuienCambia() {
        return quienCambia;
    }
    /**
     * @param quienCambia El valor del atributo quienCambia a establecer.
     */
    public void setQuienCambia(String quienCambia) {
        this.quienCambia = quienCambia;
    }
    /**
     * @return El valor del atributo isCAC.
     */
    public boolean isCAC() {
        return isCAC;
    }
    /**
     * @param isCAC El valor del atributo isCAC a establecer.
     */
    public void setCAC(boolean isCAC) {
        this.isCAC = isCAC;
    }

	public String getCveAlmacen() {
		return cveAlmacen;
	}

	public void setCveAlmacen(String cveAlmacen) {
		this.cveAlmacen = cveAlmacen;
	}

	public String getFolioSigade() {
		return folioSigade;
	}

	public void setFolioSigade(String folioSigade) {
		this.folioSigade = folioSigade;
	}

	public Date getFechaEstatus() {
		return fechaEstatus;
	}

	public void setFechaEstatus(Date fechaEstatus) {
		this.fechaEstatus = fechaEstatus;
	}

	public Long getTiempoPrimerEstatus() {
		return tiempoPrimerEstatus;
	}

	public void setTiempoPrimerEstatus(Long tiempoPrimerEstatus) {
		this.tiempoPrimerEstatus = tiempoPrimerEstatus;
	}

	public boolean is90Dias() {
		return is90Dias;
	}

	public void setIs90Dias(boolean is90Dias) {
		this.is90Dias = is90Dias;
	}

	public Long getDiasTranscurridos() {
		return diasTranscurridos;
	}

	public void setDiasTranscurridos(Long diasTranscurridos) {
		this.diasTranscurridos = diasTranscurridos;
	}
	
	public String getCliente() {
		return cliente;
	}
	
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	
	public int getTotalEquipos() {
		return totalEquipos;
	}

	public void setTotalEquipos(int totalEquipos) {
		this.totalEquipos = totalEquipos;
	}

	public double getSumaEquipos() {
		return sumaEquipos;
	}

	public void setSumaEquipos(double sumaEquipos) {
		this.sumaEquipos = sumaEquipos;
	}

	public String getPorcentajeDeSuma() {
		return porcentajeDeSuma;
	}

	public void setPorcentajeDeSuma(String porcentajeDeSuma) {
		this.porcentajeDeSuma = porcentajeDeSuma;
	}

	public String getTipoCliente() {
		return tipoCliente;
	}

	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}

	public String getRegionales() {
		return regionales;
	}

	public void setRegionales(String regionales) {
		this.regionales = regionales;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getDescOficinaVentas() {
		return descOficinaVentas;
	}

	public void setDescOficinaVentas(String descOficinaVentas) {
		this.descOficinaVentas = descOficinaVentas;
	}

	public String getUsuarioAlta() {
		return usuarioAlta;
	}

	public void setUsuarioAlta(String usuarioAlta) {
		this.usuarioAlta = usuarioAlta;
	}

	public void setTipoGarantia(String tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}

	public String getTipoGarantia() {
		return tipoGarantia;
	}

	public void setComentarioGarantia(String comentarioGarantia) {
		this.comentarioGarantia = comentarioGarantia;
	}

	public String getComentarioGarantia() {
		return comentarioGarantia;
	}

	public String getFechaEntregado() {
		return fechaEntregado;
	}

	public void setFechaEntregado(String fechaEntregado) {
		this.fechaEntregado = fechaEntregado;
	}

	public String getHoraEntregado() {
		return horaEntregado;
	}

	public void setHoraEntregado(String horaEntregado) {
		this.horaEntregado = horaEntregado;
	}

	public Date getFechaReincidente() {
		return fechaReincidente;
	}

	public void setFechaReincidente(Date fechaReincidente) {
		this.fechaReincidente = fechaReincidente;
	}

	public Date getFechaReincidenteIII() {
		return fechaReincidenteIII;
	}

	public void setFechaReincidenteIII(Date fechaReincidenteIII) {
		this.fechaReincidenteIII = fechaReincidenteIII;
	}

	public Date getFechaIncumplimiento() {
		return fechaIncumplimiento;
	}

	public void setFechaIncumplimiento(Date fechaIncumplimiento) {
		this.fechaIncumplimiento = fechaIncumplimiento;
	}
	
}
