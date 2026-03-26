package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import java.util.Date;


/**
 * @author VIB2AF8 Silvia Ibañez Valerio
 * @version 1.0   Bean del Historico de Estatus
 *
 * @since 15/06/2006
 */
public class HistoricoEstatusVO extends CommandVO {
    //    Variables para detalle Histórico
    private String folio = null;
    private Date fechaHistorico = null;
    private Integer idEstatus = null;
    private String descripcionEstatus = null;
    private String usuario = null;
    private String comentario = null;
    private String nombreCompletoHistorico = null;
    private Integer activo = null;
    private Date nuevaFecha = null;

   
    /**
     * @param folio EL folio a establecer
     * @param fechaHistorico La fechaHistorico a establecer
     * @param idEstatus El idEstatus a establecer
     * @param descripcionEstatus La descripcionEstatus a establecer
     * @param usuario El usuario a establecer
     * @param comentario La comentario a establecer
     * @param nombreCompletoHistorico El nombreCompletoHistorico a establecer
     */
    public HistoricoEstatusVO(String folio, Date fechaHistorico, Integer idEstatus,
        String descripcionEstatus, String usuario, 
        String comentario, String nombreCompletoHistorico) {
        super();
        this.folio = folio;
        this.fechaHistorico = fechaHistorico;
        this.idEstatus = idEstatus;
        this.descripcionEstatus = descripcionEstatus;
        this.usuario = usuario;
        this.comentario = comentario;
        this.nombreCompletoHistorico = nombreCompletoHistorico;
    }

    /**
     * Constructor
     */
    public HistoricoEstatusVO() {
    }

    /**
     * Aqui sobreescribimos el metodo equals, asi podra comprar con objetos del mismo tipo.
     *
     * @param objeto El objeto a comparar
     *
     * @return La comparación con el Objeto recibido
     */
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (objeto instanceof HistoricoEstatusVO) {
            HistoricoEstatusVO historicoVO = (HistoricoEstatusVO) objeto;

            if ((historicoVO.folio == null) && (folio == null) &&
                    (historicoVO.fechaHistorico == null) && (fechaHistorico == null)) {
                return true;
            } 
            else {
                if ((historicoVO.getFolio() != null) && (folio != null) &&
                        (historicoVO.getFechaHistorico() != null) && (fechaHistorico != null)) {
                    if (historicoVO.getFolio().equals(folio) &&
                            (historicoVO.getFechaHistorico().toString().equals(
                                    fechaHistorico.toString()))) {
                        return true;
                    }
                } 
                else {
                    return false;
                }
            }
        }

        return false;
    }

    /**
     * Aqui solo regresamos el hashCode del folio
     *
     * @return Regresa el hashCode
     */
    public int hashCode() {
        return (folio != null) ? folio.hashCode() : 0;
    }

    /**
     * @return Devuelve comentario.
     */
    public String getComentario() {
        return comentario;
    }

    /**
     * @param comentario El comentario a establecer.
     */
    public void setComentario(String comentario) {
        if ((comentario != null) && !"".equals(comentario.trim())) {
            this.comentario = comentario;
        }
    }

    /**
     * @return Devuelve fechaHistorico.
     */
    public Date getFechaHistorico() {
        return fechaHistorico;
    }

    /**
     * Metodo: getFechaHistoricoStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaHistoricoStringLarge() {
        return DateUtil.dateLargeToString(fechaHistorico);
    }
    
    /**
     * Metodo: getFechaHistoricoStringLarge24
     *
     * @return String con el siguiente formato: dd/MM/yyyy k:mm:ss
     */
    public String getFechaHistoricoStringLarge24() {
        return DateUtil.dateLargeToString24(fechaHistorico);
    }
    
    
    /**
     * Metodo: getFechaHistoricoStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getnuevaFechaHistoricoStringLarge() {
        return DateUtil.dateLargeToString(nuevaFecha);
    }

    /**
     * @param fechaHistorico El fechaHistorico a establecer.
     */
    public void setFechaHistorico(Date fechaHistorico) {
        if (fechaHistorico != null) {
            this.fechaHistorico = fechaHistorico;
        }
    }

    /**
     * @return Devuelve folio.
     */
    public String getFolio() {
        return folio;
    }

    /**
     * @param folio El folio a establecer.
     */
    public void setFolio(String folio) {
        if ((folio != null) && !"".equals(folio.trim())) {
            this.folio = folio;
        }
    }

    /**
     * @return Devuelve idEstatus.
     */
    public Integer getIdEstatus() {
        return idEstatus;
    }

    /**
     * @param idEstatus El idEstatus a establecer.
     */
    public void setIdEstatus(Integer idEstatus) {
        if (idEstatus != null) {
            this.idEstatus = idEstatus;
        }
    }

    /**
     * @return Devuelve usuario.
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario El usuario a establecer.
     */
    public void setUsuario(String usuario) {
        if ((usuario != null) && !"".equals(usuario.trim())) {
            this.usuario = usuario;
        }
    }

    /**
     * @return Devuelve descripcionEstatus.
     */
    public String getDescripcionEstatus() {
        return descripcionEstatus;
    }

    /**
     * @param descripcionEstatus El descripcionEstatus a establecer.
     */
    public void setDescripcionEstatus(String descripcionEstatus) {
        this.descripcionEstatus = descripcionEstatus;
    }

    /**
     * @return Devuelve nombreCompletoHistorico.
     */
    public String getNombreCompletoHistorico() {
        return nombreCompletoHistorico;
    }

    /**
     * @param nombreCompletoHistorico El nombreCompletoHistorico a establecer.
     */
    public void setNombreCompletoHistorico(String nombreCompletoHistorico) {
        this.nombreCompletoHistorico = nombreCompletoHistorico;
    }

    /**
     * Se sobreescribe el metodo toString heredado para que muestre las caracteristicas del VO
     *
     * @return El string de las propiedades
     */
    public String toString() {
        return ReflectionToStringBuilder.reflectionToString(
                this, ToStringStyle.DEFAULT_STYLE, true);
    }
    /**
     * @return El valor del atributo nuevaFecha.
     */
    public Date getNuevaFecha() {
        return nuevaFecha;
    }
    /**
     * @param nuevaFecha El valor del atributo nuevaFecha a establecer.
     */
    public void setNuevaFecha(Date nuevaFecha) {
        this.nuevaFecha = nuevaFecha;
    }
    /**
     * @return El valor del atributo activo.
     */
    public Integer getActivo() {
        return activo;
    }
    /**
     *  @param activo El valor del atributo activo a establecer.
     */
    public void setActivo(Integer activo) {
        this.activo = activo;
    }
}
