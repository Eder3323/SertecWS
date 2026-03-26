/**
 * @since 06/06/2006
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.Date;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;


/**
 * Clase encargada del manejo de la Tabla Diagnostico en la BD
 *
 * @author Jorge Ivan Patiño Franco - VIBX787
 * @version 1.0
 *
 * @since dd/mm/aaaa”
 */
public class DiagnosticoVO extends CommandVO {
    /** Numero de Folio */
    private String folio = null;

    /** Id de la Falla */
    private Integer idFalla = null;
    private String fallas = null;

    /** Descripción de la Falla */
    private String descFalla = null;
    private String diagnostico = null;

    /** UserId del Usuario que realiza el Diagnostico */
    private String usuarioDiagnostico = null;

    /** Nombre Completo del Usuario que realiza el Diagnostico */
    private String nombreUsuarioDiagnostico = null;
    private Date fechaDiagnostico = null;

    /** ID de la Garantía */
    private Integer idGarantia = null;

    /** Descripción de la Garantía (SI, NO, OTRO) */
    private String descGarantia = null;
    private String comentarioGarantia = null;

    /** Si el valor es 1 indica que si existe FFC */
    private String fallaFueraC = null;

    /** Si el valor de fallaFueraC es 1 esta descripción traera SI */
    private String descFfc = null;
    private Date fechaFueraCaja = null;

    /** Si el valor es 1 indica que si existe INCUMPLIMIENTO */
    private Integer idIncumplimiento = null;

    /** Si el valor de idIncumplimiento es 1 esta descripción traera SI */
    private String descIncum = null;
    private Date fechaIncumplimiento = null;

    /** ID del CSA */
    private Integer idCsa = null;
    private Integer idCsa2 = null;

    /** Nombre del CSA */
    private String descCsa = null;
    private String descCsa2 = null;
    private String nomMensajero = null;
    private String nomMensajero2 = null;
    private Date fechaEnvio = null;
    private Date fechaEnvio2 = null;
    private String noGuia = null;
    private String noGuia2 = null;
    private Float costoCotizacion = null;

    /** ID de la Reincidencia */
    private Integer idReincidencia = null;
    private Integer idReincidencia2 = null;

    /** Descripción de la Reincidencia */
    private String descReincidencia = null;
    private String descReincidencia2 = null;
    private Integer diasCompensacion = null;
    private Integer diasCompensacion2 = null;
    private Date fechaRecepcionCSA = null;
    private Date fechaRecepcionCSA2 = null;
    private String reparacion = null;

    /** ID del Tipo de Reparación */
    private Integer tipoReparacion = null;

    /** ID del Tipo de Equipo */
    private Integer tipoEquipo = null;
    
    /** Descripción del Tipo de Reparación */
    private String descTipoReparacion = null;
    
    /** Descripción del Tipo de Equipo */
    private String descTipoEquipo = null;
    
    private Date fechaReparacion = null;
    private String facturaReparacion = null;
    private String facturaReparacion2 = null;
    private Float costo = null;
    private Long folioEcac = null;
    private Long folioEcac2 = null;

    /** Si el valor es 1 indica que hay una reparación Express */
    private String repExpress = null;

    /** Si el valor de repExpress es 1 esta descripción traera SI */
    private String descRepExpress = null;
    private String nuevoEsnImei = null;
    
    private String nuevoSeriePin = null;

    /** Si el valor es 1 indica que ya se Realizo la revisión de control */
    private String revControl = null;

    /** Si el valor de ctrol es 1 esta descripción traera SI */
    private String descControl = null;
    private Date fechaRecepcion = null;
    private Date fechaRecepcion2 = null;
    private Date fechaRevision = null;

    /** Nombre del Asesor al que se le entrega el equipo */
    private String nomAsesorEntrega = null;
    private String idDiagnostico = null;

    /** Usuario de Reparacion */
    private String usuarioRepara = null;
    private String nomusuarioRepara = null;
    
    /** Accesorios que se envian al CSA*/
    private String accesoriosCsa = null;
    private String accesoriosCsa2 = null;
    /** Usuario que se envia al CSA*/
    private String usuarioEnvia = null;
    private String usuarioEnvia2 = null;
    
    /** Nombre del Usuario que se envia al CSA*/
    private String nomUsuarioEnvia = null;
    private String nomUsuarioEnvia2 = null;
    
    /** Datos del usuario que entrega ek equipo*/
    private String cveUserEntrega = null;
    private String nomUserEntrega = null;

    /** Costo de la Factura Incluye IVA */
    private Float costoIva = null;
    
    /** Nombre del Usuario que realiza diagnóstico */
    private String nomServicioTDiagnostico = null;
    /** Descripcion de Causa */
    private String descCausaNoEntrega = null;
    /** Ya se envio a diagnostico*/
    private Integer enviadoADescuento = null;
    private String enviadoADescuentoString = null;
    /** Marcar como Producto 8 */
    private Integer producto8 = null;
    
    private String isVirtual = null;
    
    /**
     * i.@return El valor del atributo enviadoADescuentoString.
     */
    public String getEnviadoADescuentoString() {
        return enviadoADescuentoString;
    }
    /**
     * i.@param enviadoADescuentoString El valor del atributo enviadoADescuentoString a establecer.
     */
    public void setEnviadoADescuentoString(String enviadoADescuentoString) {
        this.enviadoADescuentoString = enviadoADescuentoString;
    }
    /**
     * Constructor
     */
    public DiagnosticoVO() {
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
     * @return El valor del atributo comentarioGarantia.
     */
    public String getComentarioGarantia() {
        return comentarioGarantia;
    }

    /**
     * @param comentarioGarantia El valor del atributo comentarioGarantia a establecer.
     */
    public void setComentarioGarantia(String comentarioGarantia) {
        if ((comentarioGarantia != null) && !"".equals(comentarioGarantia.trim())) {
            this.comentarioGarantia = comentarioGarantia;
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
     * @return El valor del atributo costoCotizacion.
     */
    public Float getCostoCotizacion() {
        return costoCotizacion;
    }

    /**
     * @param costoCotizacion El valor del atributo costoCotizacion a establecer.
     */
    public void setCostoCotizacion(Float costoCotizacion) {
        if (costoCotizacion != null) {
            this.costoCotizacion = costoCotizacion;
        }
    }

    /**
     * @return El valor del atributo revControl.
     */
    public String getRevControl() {
        return revControl;
    }

    /**
     * @param revControl El valor del atributo revControl a establecer.
     */
    public void setRevControl(String revControl) {
        if ((revControl != null) && !"".equals(revControl.trim())) {
            this.revControl = revControl;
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
     * @return El valor del atributo descFalla.
     */
    public String getDescFalla() {
        return descFalla;
    }

    /**
     * @param descFalla El valor del atributo descFalla a establecer.
     */
    public void setDescFalla(String descFalla) {
        if ((descFalla != null) && !"".equals(descFalla.trim())) {
            this.descFalla = descFalla;
        }
    }

    /**
     * @return El valor del atributo descGarantia.
     */
    public String getDescGarantia() {
        return descGarantia;
    }

    /**
     * @param descGarantia El valor del atributo descGarantia a establecer.
     */
    public void setDescGarantia(String descGarantia) {
        if ((descGarantia != null) && !"".equals(descGarantia.trim())) {
            this.descGarantia = descGarantia;
        }
    }

    /**
     * @return El valor del atributo descReincidencia.
     */
    public String getDescReincidencia() {
        return descReincidencia;
    }

    /**
     * @param descReincidencia El valor del atributo descReincidencia a establecer.
     */
    public void setDescReincidencia(String descReincidencia) {
        if ((descReincidencia != null) && !"".equals(descReincidencia.trim())) {
            this.descReincidencia = descReincidencia;
        }
    }

    /**
     * @return El valor del atributo descTipoReparacion.
     */
    public String getDescTipoReparacion() {
        return descTipoReparacion;
    }

    /**
     * @param descTipoReparacion El valor del atributo descTipoReparacion a establecer.
     */
    public void setDescTipoReparacion(String descTipoReparacion) {
        if ((descTipoReparacion != null) && !"".equals(descTipoReparacion.trim())) {
            this.descTipoReparacion = descTipoReparacion;
        }
    }
    
    /**
     * @return El valor del atributo descTipoEquipo.
     */
    public String getDescTipoEquipo() {
        return descTipoEquipo;
    }

    /**
     * @param descTipoEquipo El valor del atributo descTipoEquipo a establecer.
     */
    public void setDescTipoEquipo(String descTipoEquipo) {
        if ((descTipoEquipo != null) && !"".equals(descTipoEquipo.trim())) {
            this.descTipoEquipo = descTipoEquipo;
        }
    }

    /**
     * @return El valor del atributo diagnostico.
     */
    public String getDiagnostico() {
        return diagnostico;
    }

    /**
     * @param diagnostico El valor del atributo diagnostico a establecer.
     */
    public void setDiagnostico(String diagnostico) {
        if ((diagnostico != null) && !"".equals(diagnostico.trim())) {
            this.diagnostico = diagnostico;
        }
    }

    /**
     * @return El valor del atributo diasCompensacion.
     */
    public Integer getDiasCompensacion() {
        return diasCompensacion;
    }

    /**
     * @param diasCompensacion El valor del atributo diasCompensacion a establecer.
     */
    public void setDiasCompensacion(Integer diasCompensacion) {
        if (diasCompensacion != null) {
            this.diasCompensacion = diasCompensacion;
        }
    }

    /**
     * @return El valor del atributo facturaReparacion.
     */
    public String getFacturaReparacion() {
        return facturaReparacion;
    }

    /**
     * @param facturaReparacion El valor del atributo facturaReparacion a establecer.
     */
    public void setFacturaReparacion(String facturaReparacion) {
        if ((facturaReparacion != null) && !"".equals(facturaReparacion.trim())) {
            this.facturaReparacion = facturaReparacion;
        }
    }

    /**
     * @return El valor del atributo facturaReparacion2.
     */
    public String getFacturaReparacion2() {
        return facturaReparacion2;
    }

    /**
     * @param facturaReparacion2 El valor del atributo facturaReparacion2 a establecer.
     */
    public void setFacturaReparacion2(String facturaReparacion2) {
        if ((facturaReparacion2 != null) && !"".equals(facturaReparacion2.trim())) {
            this.facturaReparacion2 = facturaReparacion2;
        }
    }    
    
    /**
     * @return El valor del atributo fallaFueraC.
     */
    public String getFallaFueraC() {
        return fallaFueraC;
    }

    /**
     * @param fallaFueraC El valor del atributo fallaFueraC a establecer.
     */
    public void setFallaFueraC(String fallaFueraC) {
        if ((fallaFueraC != null) && !"".equals(fallaFueraC.trim())) {
            this.fallaFueraC = fallaFueraC;
        }
    }

    /**
     * @return El valor del atributo fechaDiagnostico.
     */
    public Date getFechaDiagnostico() {
        return fechaDiagnostico;
    }
    
    /**
     * Metodo: getFechaDiagnosticoStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaDiagnosticoStringLarge() {
        return DateUtil.dateLargeToString(fechaDiagnostico);
    }

    /**
     * @param fechaDiagnostico El valor del atributo fechaDiagnostico a establecer.
     */
    public void setFechaDiagnostico(Date fechaDiagnostico) {
        if (fechaDiagnostico != null) {
            this.fechaDiagnostico = fechaDiagnostico;
        }
    }

    /**
     * @return El valor del atributo fechaEnvio.
     */
    public Date getFechaEnvio() {
        return fechaEnvio;
    }
    
    /**
     * @return El valor del atributo fechaEnvio.
     */
    public Date getFechaEnvio2() {
        return fechaEnvio2;
    }
    
    /**
     * Metodo: getFechaEnvioStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaEnvioStringLarge2() {
        return DateUtil.dateLargeToString(fechaEnvio2);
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
     * @return El valor del atributo fechaFueraCaja.
     */
    public Date getFechaFueraCaja() {
        return fechaFueraCaja;
    }
    
    /**
     * Metodo: getFechaFueraCajaStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaFueraCajaStringLarge() {
        return DateUtil.dateLargeToString(fechaFueraCaja);
    }

    /**
     * @param fechaFueraCaja El valor del atributo fechaFueraCaja a establecer.
     */
    public void setFechaFueraCaja(Date fechaFueraCaja) {
        if (fechaFueraCaja != null) {
            this.fechaFueraCaja = fechaFueraCaja;
        }
    }

    /**
     * @return El valor del atributo fechaIncumplimiento.
     */
    public Date getFechaIncumplimiento() {
        return fechaIncumplimiento;
    }

    /**
     * Metodo: getFechaIncumplimientoStringLarge
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaIncumplimientoStringLarge() {
        return DateUtil.dateLargeToString(fechaIncumplimiento);
    }
    
    /**
     * @param fechaIncumplimiento El valor del atributo fechaIncumplimiento a establecer.
     */
    public void setFechaIncumplimiento(Date fechaIncumplimiento) {
        if (fechaIncumplimiento != null) {
            this.fechaIncumplimiento = fechaIncumplimiento;
        }
    }

    /**
     * @return El valor del atributo fechaRecepcion.
     */
    public Date getFechaRecepcion() {
        return fechaRecepcion;
    }    
    
  
    /**
     * Metodo: getFechaRecepcionStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaRecepcionStringLarge() {
        return DateUtil.dateLargeToString(fechaRecepcion);
    }

    /**
     * @param fechaRecepcion El valor del atributo fechaRecepcion a establecer.
     */
    public void setFechaRecepcion(Date fechaRecepcion) {
        if (fechaRecepcion != null) {
            this.fechaRecepcion = fechaRecepcion;
        }
    }

    /**
     * @return El valor del atributo fechaRecepcionCSA.
     */
    public Date getFechaRecepcionCSA() {
        return fechaRecepcionCSA;
    }
    
    /**
     * Metodo: getFechaRecepcionCSAStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaRecepcionCSAStringLarge2() {
        return DateUtil.dateLargeToString(fechaRecepcionCSA2);
    }
    
    /**
     * Metodo: getFechaRecepcionCSAStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaRecepcionStringLarge2() {
        return DateUtil.dateLargeToString(fechaRecepcion2);
    }

    /**
     * Metodo: getFechaRecepcionCSAStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaRecepcionCSAStringLarge() {
        return DateUtil.dateLargeToString(fechaRecepcionCSA);
    }
    
    /**
     * @param fechaRecepcionCSA El valor del atributo fechaRecepcionCSA a establecer.
     */
    public void setFechaRecepcionCSA(Date fechaRecepcionCSA) {
        if (fechaRecepcionCSA != null) {
            this.fechaRecepcionCSA = fechaRecepcionCSA;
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
     * @return El valor del atributo fechaRevision.
     */
    public Date getFechaRevision() {
        return fechaRevision;
    }
    
    /**
     * Metodo: getFechaRevisionStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaRevisionStringLarge() {
        return DateUtil.dateLargeToString(fechaRevision);
    }

    /**
     * @param fechaRevision El valor del atributo fechaRevision a establecer.
     */
    public void setFechaRevision(Date fechaRevision) {
        if (fechaRevision != null) {
            this.fechaRevision = fechaRevision;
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
     * @return El valor del atributo idGarantia.
     */
    public Integer getIdGarantia() {
        return idGarantia;
    }

    /**
     * @param idGarantia El valor del atributo idGarantia a establecer.
     */
    public void setIdGarantia(Integer idGarantia) {
        if (idGarantia != null) {
            this.idGarantia = idGarantia;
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
     * @return El valor del atributo idDiagnostico.
     */
    public String getIdDiagnostico() {
        return idDiagnostico;
    }

    /**
     * @param idDiagnostico El valor del atributo idDiagnostico a establecer.
     */
    public void setIdDiagnostico(String idDiagnostico) {
        if ((idDiagnostico != null) && !"".equals(idDiagnostico.trim())) {
            this.idDiagnostico = idDiagnostico;
        }
    }

    /**
     * @return El valor del atributo idFalla.
     */
    public Integer getIdFalla() {
        return idFalla;
    }

    /**
     * @param idFalla El valor del atributo idFalla a establecer.
     */
    public void setIdFalla(Integer idFalla) {
        if (idFalla != null) {
            this.idFalla = idFalla;
        }
    }

    /**
     * @return El valor del atributo idIncumplimiento.
     */
    public Integer getIdIncumplimiento() {
        return idIncumplimiento;
    }

    /**
     * @param idIncumplimiento El valor del atributo idIncumplimiento a establecer.
     */
    public void setIdIncumplimiento(Integer idIncumplimiento) {
        if (idIncumplimiento != null) {
            this.idIncumplimiento = idIncumplimiento;
        }
    }

    /**
     * @return El valor del atributo idReincidencia.
     */
    public Integer getIdReincidencia() {
        return idReincidencia;
    }

    /**
     * @param idReincidencia El valor del atributo idReincidencia a establecer.
     */
    public void setIdReincidencia(Integer idReincidencia) {
        if (idReincidencia != null) {
            this.idReincidencia = idReincidencia;
        }
    }

    /**
     * @return El valor del atributo noGuia.
     */
    public String getNoGuia() {
        return noGuia;
    }

    /**
     * @param noGuia El valor del atributo noGuia a establecer.
     */
    public void setNoGuia(String noGuia) {
        if ((noGuia != null) && !"".equals(noGuia.trim())) {
            this.noGuia = noGuia;
        }
    }

    /**
     * @return El valor del atributo nomAsesorEntrega.
     */
    public String getNomAsesorEntrega() {
        return nomAsesorEntrega;
    }

    /**
     * @param nomAsesorEntrega El valor del atributo nomAsesorEntrega a establecer.
     */
    public void setNomAsesorEntrega(String nomAsesorEntrega) {
        if ((nomAsesorEntrega != null) && !"".equals(nomAsesorEntrega.trim())) {
            this.nomAsesorEntrega = nomAsesorEntrega;
        }
    }

    /**
     * @return El valor del atributo nomMensajero.
     */
    public String getNomMensajero() {
        return nomMensajero;
    }

    /**
     * @param nomMensajero El valor del atributo nomMensajero a establecer.
     */
    public void setNomMensajero(String nomMensajero) {
        if ((nomMensajero != null) && !"".equals(nomMensajero.trim())) {
            this.nomMensajero = nomMensajero;
        }
    }

    /**
     * @return El valor del atributo nuevoEsnImei.
     */
    public String getNuevoEsnImei() {
        return nuevoEsnImei;
    }

    /**
     * @param nuevoEsnImei El valor del atributo nuevoEsnImei a establecer.
     */
    public void setNuevoEsnImei(String nuevoEsnImei) {
        if ((nuevoEsnImei != null) && !"".equals(nuevoEsnImei.trim())) {
            this.nuevoEsnImei = nuevoEsnImei;
        }
    }

    /**
     * @return El valor del atributo nuevoSeriePin.
     */
    public String getNuevoSeriePin() {
        return nuevoSeriePin;
    }
    
    /**
     * @param nuevoSeriePin El valor del atributo nuevoSeriePin a establecer.
     */
    public void setNuevoSeriePin(String nuevoSeriePin) {
        if ((nuevoSeriePin != null) && !"".equals(nuevoSeriePin.trim())) {
            this.nuevoSeriePin = nuevoSeriePin;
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
     * @return El valor del atributo repExpress.
     */
    public String getRepExpress() {
        return repExpress;
    }

    /**
     * @param repExpress El valor del atributo repExpress a establecer.
     */
    public void setRepExpress(String repExpress) {
        if (repExpress != null) {
            this.repExpress = repExpress;
        }
    }

    /**
     * @return El valor del atributo tipoReparacion.
     */
    public Integer getTipoReparacion() {
        return tipoReparacion;
    }

    /**
     * @param tipoReparacion El valor del atributo tipoReparacion a establecer.
     */
    public void setTipoReparacion(Integer tipoReparacion) {
        if (tipoReparacion != null) {
            this.tipoReparacion = tipoReparacion;
        }
    }

    /**
     * @param tipoEquipo El valor del atributo tipoEquipo a establecer.
     */
    public void setTipoEquipo(Integer tipoEquipo) {
        if (tipoEquipo != null) {
            this.tipoEquipo = tipoEquipo;
        }
    }
    
    /**
     * @return El valor del atributo tipoEquipo.
     */
    public Integer getTipoEquipo() {
        return tipoEquipo;
    }
    
    /**
     * @return El valor del atributo usuarioDiagnostico.
     */
    public String getUsuarioDiagnostico() {
        return usuarioDiagnostico;
    }

    /**
     * @param usuarioDiagnostico El valor del atributo usuarioDiagnostico a establecer.
     */
    public void setUsuarioDiagnostico(String usuarioDiagnostico) {
        if ((usuarioDiagnostico != null) && !"".equals(usuarioDiagnostico.trim())) {
            this.usuarioDiagnostico = usuarioDiagnostico;
        }
    }

    /**
     * @return El valor del atributo descFfc.
     */
    public String getDescFfc() {
        return descFfc;
    }

    /**
     * @param descFfc El valor del atributo descFfc a establecer.
     */
    public void setDescFfc(String descFfc) {
        if ((descFfc != null) && !"".equals(descFfc.trim())) {
            this.descFfc = descFfc;
        }
    }

    /**
     * @return El valor del atributo descIncum.
     */
    public String getDescIncum() {
        return descIncum;
    }

    /**
     * @param descIncum El valor del atributo descIncum a establecer.
     */
    public void setDescIncum(String descIncum) {
        if ((descIncum != null) && !"".equals(descIncum.trim())) {
            this.descIncum = descIncum;
        }
    }

    /**
     * @return El valor del atributo descControl.
     */
    public String getDescControl() {
        return descControl;
    }

    /**
     * @param descControl El valor del atributo descControl a establecer.
     */
    public void setDescControl(String descControl) {
        if ((descControl != null) && !"".equals(descControl.trim())) {
            this.descControl = descControl;
        }
    }

    /**
     * @return El valor del atributo descRepExpress.
     */
    public String getDescRepExpress() {
        return descRepExpress;
    }

    /**
     * @param descRepExpress El valor del atributo descRepExpress a establecer.
     */
    public void setDescRepExpress(String descRepExpress) {
        if ((descRepExpress != null) && !"".equals(descRepExpress.trim())) {
            this.descRepExpress = descRepExpress;
        }
    }

    /**
     * @return El valor del atributo nombreUsuarioDiagnostico.
     */
    public String getNombreUsuarioDiagnostico() {
        return nombreUsuarioDiagnostico;
    }

    /**
     * @param nombreUsuarioDiagnostico El valor del atributo nombreUsuarioDiagnostico a establecer.
     */
    public void setNombreUsuarioDiagnostico(String nombreUsuarioDiagnostico) {
        if ((nombreUsuarioDiagnostico != null) && !"".equals(nombreUsuarioDiagnostico.trim())) {
            this.nombreUsuarioDiagnostico = nombreUsuarioDiagnostico;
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
     * @return El valor del atributo nomusuarioRepara.
     */
    public String getNomusuarioRepara() {
        return nomusuarioRepara;
    }

    /**
     * @param nomusuarioRepara El valor del atributo nomusuarioRepara a establecer.
     */
    public void setNomusuarioRepara(String nomusuarioRepara) {
        if ((nomusuarioRepara != null) && !"".equals(nomusuarioRepara.trim())) {
            this.nomusuarioRepara = nomusuarioRepara;
        }
    }
    
    /**
     * @return El valor del atributo accesoriosCsa.
     */
    public String getAccesoriosCsa() {
        return accesoriosCsa;
    }
    /**
     * @param accesoriosCsa El valor del atributo accesoriosCsa a establecer.
     */
    public void setAccesoriosCsa(String accesoriosCsa) {
        if ((accesoriosCsa != null) && !"".equals(accesoriosCsa.trim())) {
            this.accesoriosCsa = accesoriosCsa;
        }
        
    }
    
    /**
     * @return El valor del atributo usuarioEnvia.
     */
    public String getUsuarioEnvia() {
        return usuarioEnvia;
    }
    /**
     * @param usuarioEnvia El valor del atributo usuarioEnvia a establecer.
     */
    public void setUsuarioEnvia(String usuarioEnvia) {
        if ((usuarioEnvia != null) && !"".equals(usuarioEnvia.trim())) {
            this.usuarioEnvia = usuarioEnvia;
        }
    }
    
    /**
     * @return El valor del atributo nomUsuarioEnvia.
     */
    public String getNomUsuarioEnvia() {
        return nomUsuarioEnvia;
    }
    /**
     * @param nomUsuarioEnvia El valor del atributo nomUsuarioEnvia a establecer.
     */
    public void setNomUsuarioEnvia(String nomUsuarioEnvia) {
        if ((nomUsuarioEnvia != null) && !"".equals(nomUsuarioEnvia.trim())) {
            this.nomUsuarioEnvia = nomUsuarioEnvia;
        }
    }

    /**
     * @return El valor del atributo costoIva.
     */
    public Float getCostoIva() {
        return costoIva;
    }
    /**
     * @param costoIva El valor del atributo costoIva a establecer.
     */
    public void setCostoIva(Float costoIva) {
        this.costoIva = costoIva;
    }
    
    /**
     * Este equals recibe un folioVO para obtener su folio y compararlo con el
     * folio de DiagnosticoVO
     * 
     * @return Un boolean el cual nos dice si el objeto es igual
     * 
     * @param  objeto -Puede recibir un FolioVO o un DiagnosticoVO, y comparar el 
     * folio respectivo y decir si es igual al del VO actual
     */
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        FolioVO folioVO = new FolioVO();

        if (objeto.getClass() == getClass()) {
            DiagnosticoVO diagnosticoVO = (DiagnosticoVO) objeto;

            if ((diagnosticoVO.folio == null) && (folio == null)) {
                return true;
            } 
            else {
                if ((diagnosticoVO.folio != null) && (folio != null)) {
                    return diagnosticoVO.folio.equals(folio);
                } 
                else {
                    return false;
                }
            }
        } 
        else if (objeto.getClass() == folioVO.getClass()) {
            folioVO = (FolioVO) objeto;

            if ((folioVO.getFolio() == null) && (folio == null)) {
                return true;
            } 
            else {
                if ((folioVO.getFolio() != null) && (folio != null)) {
                    return folioVO.getFolio().equals(folio);
                } 
                else {
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Aqui solo regresamos el hashCode del Diagnostico
     * @return Regresa el hashCode
     */
    public int hashCode() {
        return (folio != null) ? folio.hashCode() : 0;
    }
    /**
     * @return El valor del atributo nomServicioTDiagnostico.
     */
    public String getNomServicioTDiagnostico() {
        return nomServicioTDiagnostico;
    }
    /**
     * @param nomServicioTDiagnostico El valor del atributo nomServicioTDiagnostico a establecer.
     */
    public void setNomServicioTDiagnostico(String nomServicioTDiagnostico) {
        this.nomServicioTDiagnostico = nomServicioTDiagnostico;
    }
    /**
     * @return El valor del atributo accesoriosCsa2.
     */
    public String getAccesoriosCsa2() {
        return accesoriosCsa2;
    }
    /**
     * @param accesoriosCsa2 El valor del atributo accesoriosCsa2 a establecer.
     */
    public void setAccesoriosCsa2(String accesoriosCsa2) {
        if ((accesoriosCsa2 != null) && !"".equals(accesoriosCsa2.trim())) {            
            this.accesoriosCsa2 = accesoriosCsa2;
        }
        
    }
    /**
     * @return El valor del atributo descCsa2.
     */
    public String getDescCsa2() {
        return descCsa2;
    }
    /**
     * @param descCsa2 El valor del atributo descCsa2 a establecer.
     */
    public void setDescCsa2(String descCsa2) {
        if ((descCsa2 != null) && !"".equals(descCsa2.trim())) {            
            this.descCsa2 = descCsa2;
        }
    }
    /**
     * @return El valor del atributo descReincidencia2.
     */
    public String getDescReincidencia2() {
        return descReincidencia2;
    }
    /**
     * @param descReincidencia2 El valor del atributo descReincidencia2 a establecer.
     */
    public void setDescReincidencia2(String descReincidencia2) {
        if ((descReincidencia2 != null) && !"".equals(descReincidencia2.trim())) {
            this.descReincidencia2 = descReincidencia2;
        }       
    }
    /**
     * @return El valor del atributo diasCompensacion2.
     */
    public Integer getDiasCompensacion2() {
        return diasCompensacion2;
    }
    /**
     * @param diasCompensacion2 El valor del atributo diasCompensacion2 a establecer.
     */
    public void setDiasCompensacion2(Integer diasCompensacion2) {
        if (diasCompensacion2 != null) {
            this.diasCompensacion2 = diasCompensacion2;
        }
    }
    /**
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaEnvio2StringLarge() {
        return DateUtil.dateLargeToString(fechaEnvio2);
    }
    /**
     * @param fechaEnvio2 El valor del atributo fechaEnvio2 a establecer.
     */
    public void setFechaEnvio2(Date fechaEnvio2) {
        if (fechaEnvio2 != null) {
            this.fechaEnvio2 = fechaEnvio2;            
        }
    }
    /**
     * @return El valor del atributo idCsa2.
     */
    public Integer getIdCsa2() {
        return idCsa2;
    }
    /**
     * @param idCsa2 El valor del atributo idCsa2 a establecer.
     */
    public void setIdCsa2(Integer idCsa2) {
        if (idCsa2 != null) {
            this.idCsa2 = idCsa2;
        }
    }
    /**
     * @return El valor del atributo idReincidencia2.
     */
    public Integer getIdReincidencia2() {
        return idReincidencia2;
    }
    /**
     * @param idReincidencia2 El valor del atributo idReincidencia2 a establecer.
     */
    public void setIdReincidencia2(Integer idReincidencia2) {
        if (idReincidencia2 != null) {
            this.idReincidencia2 = idReincidencia2;
        }    
    }
    /**
     * @return El valor del atributo noGuia2.
     */
    public String getNoGuia2() {
        return noGuia2;
    }
    /**
     * @param noGuia2 El valor del atributo noGuia2 a establecer.
     */
    public void setNoGuia2(String noGuia2) {
        if ((noGuia2 != null) && !"".equals(noGuia2.trim())) {
            this.noGuia2 = noGuia2;
        }
    }
    /**
     * @return El valor del atributo nomMensajero2.
     */
    public String getNomMensajero2() {
        return nomMensajero2;
    }
    /**
     * @param nomMensajero2 El valor del atributo nomMensajero2 a establecer.
     */
    public void setNomMensajero2(String nomMensajero2) {
        if ((nomMensajero2 != null) && !"".equals(nomMensajero2.trim())) {
            this.nomMensajero2 = nomMensajero2;
        }
    }
    /**
     * @return El valor del atributo nomUsuarioEnvia2.
     */
    public String getNomUsuarioEnvia2() {
        return nomUsuarioEnvia2;
    }
    /**
     * @param nomUsuarioEnvia2 El valor del atributo nomUsuarioEnvia2 a establecer.
     */
    public void setNomUsuarioEnvia2(String nomUsuarioEnvia2) {
        if ((nomUsuarioEnvia2 != null) && !"".equals(nomUsuarioEnvia2.trim())) {
            this.nomUsuarioEnvia2 = nomUsuarioEnvia2;
        }
    }
    /**
     * @return El valor del atributo usuarioEnvia2.
     */
    public String getUsuarioEnvia2() {
        return usuarioEnvia2;
    }
    /**
     * @param usuarioEnvia2 El valor del atributo usuarioEnvia2 a establecer.
     */
    public void setUsuarioEnvia2(String usuarioEnvia2) {
        if ((usuarioEnvia2 != null) && !"".equals(usuarioEnvia2.trim())) {
            this.usuarioEnvia2 = usuarioEnvia2;
        }
    }
    /**
     * @return El valor del atributo fechaRecepcionCSA2.
     */
    public Date getFechaRecepcionCSA2() {
        return fechaRecepcionCSA2;
    }
    /**
     * @param fechaRecepcionCSA2 El valor del atributo fechaRecepcionCSA2 a establecer.
     */
    public void setFechaRecepcionCSA2(Date fechaRecepcionCSA2) {
        this.fechaRecepcionCSA2 = fechaRecepcionCSA2;
    }
    /**
     * @return El valor del atributo fechaRecepcion2.
     */
    public Date getFechaRecepcion2() {
        return fechaRecepcion2;
    }
    /**
     * @param fechaRecepcion2 El valor del atributo fechaRecepcion2 a establecer.
     */
    public void setFechaRecepcion2(Date fechaRecepcion2) {
        if (fechaRecepcion2 != null) {
            this.fechaRecepcion2 = fechaRecepcion2;
        }
    }
    /**
     * @return El valor del atributo cveUserEntrega.
     */
    public String getCveUserEntrega() {
        return cveUserEntrega;
    }
    /**
     * @param cveUserEntrega El valor del atributo fechaRecepcion2 a establecer.
     */
    public void setCveUserEntrega(String cveUserEntrega) {
        this.cveUserEntrega = cveUserEntrega;
    }
    /**
     * @return El valor del atributo nomUserEntrega.
     */
    public String getNomUserEntrega() {
        return nomUserEntrega;
    }
    /**
     * @param nomUserEntrega El valor del atributo fechaRecepcion2 a establecer.
     */
    public void setNomUserEntrega(String nomUserEntrega) {
        this.nomUserEntrega = nomUserEntrega;
    }

    /**
     * @return El valor del atributo descCausaNoEntrega.
     */
    public String getDescCausaNoEntrega() {
        return descCausaNoEntrega;
    }
    /**
     * @param descCausaNoEntrega El valor del atributo descCausaNoEntrega a establecer.
     */
    public void setDescCausaNoEntrega(String descCausaNoEntrega) {
        this.descCausaNoEntrega = descCausaNoEntrega;
    }
    /**
     * i.@return El valor del atributo enviadoADescuento.
     */
    public Integer getEnviadoADescuento() {
        return enviadoADescuento;
    }
    /**
     * i.@param enviadoADescuento El valor del atributo enviadoADescuento a establecer.
     */
    public void setEnviadoADescuento(Integer enviadoADescuento) {
        this.enviadoADescuento = enviadoADescuento;
    }
    /**
     * @return Devuelve folioEcac.
     */
    public Long getFolioEcac() {
        return folioEcac;
    }
    /**
     * @param folioEcac El folioEcac a establecer.
     */
    public void setFolioEcac(Long folioEcac) {
        this.folioEcac = folioEcac;
    }
    
    /**
     * @return Devuelve folioEcac2.
     */
    public Long getFolioEcac2() {
        return folioEcac2;
    }
    /**
     * @param folioEcac2 El folioEcac2 a establecer.
     */
    public void setFolioEcac2(Long folioEcac2) {
        this.folioEcac2 = folioEcac2;
    }
    
	public String getFallas() {
		return fallas;
	}
	public void setFallas(String fallas) {
		this.fallas = fallas;
	}
	public Integer getProducto8() {
		return producto8;
	}
	public void setProducto8(Integer producto8) {
		this.producto8 = producto8;
	}
	public String getIsVirtual() {
		return isVirtual;
	}
	public void setIsVirtual(String isVirtual) {
		this.isVirtual = isVirtual;
	}
	
}
