/**
 * Modulo:      Comentarios.java Autor:          VIB2FED Creado:         Jueves, 27 de Abril de
 * 2006 01:06:31 p.m. Proposito:     Define la Clase Comentarios
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import java.util.Date;


/**
 * @author VIB2FED
 * @version 1.0
 *
 * @since 27-04-06
 */
public class ComentarioVO extends CommandVO {
    private String folio = null;
    private String descripcion = null;
    private String usuarioCrea = null;
    private Date fechaComentario = null;
    private String nombreCompletoComentario = null;

    /**
     * @param folio El folio a establecer
     * @param descripcion La descripcion a establecer
     * @param usuarioCrea El usuarioCrea a establecer
     */
    public ComentarioVO(String folio, String descripcion, String usuarioCrea) {
        this.folio = folio;
        this.descripcion = descripcion;
        this.usuarioCrea = usuarioCrea;
    }

    /**
     * Constructor por Defecto
     */
    public ComentarioVO() {
    }

    /**
     * @return Devuelve descripcion.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion El descripcion a establecer.
     */
    public void setDescripcion(String descripcion) {
        if ((descripcion != null) && !"".equals(descripcion.trim())) {
            this.descripcion = descripcion;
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
     * @return Devuelve usuarioCrea.
     */
    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    /**
     * @param usuarioCrea El usuarioCrea a establecer.
     */
    public void setUsuarioCrea(String usuarioCrea) {
        if ((usuarioCrea != null) && !"".equals(usuarioCrea.trim())) {
            this.usuarioCrea = usuarioCrea;
        }
    }

    /**
     * @return Devuelve fechaComentario.
     */
    public Date getFechaComentario() {
        return fechaComentario;
    }

    /**
     * @return Fecha en formato String
     */
    public String getFechaComentarioString() {
        return DateUtil.dateLargeToString(fechaComentario);
    }

    /**
     * @param fechaComentario El fechaComentario a establecer.
     */
    public void setFechaComentario(Date fechaComentario) {
        if (fechaComentario != null) {
            this.fechaComentario = fechaComentario;
        }
    }

    /**
     * @return Devuelve nombreCompletoComentario.
     */
    public String getNombreCompletoComentario() {
        return nombreCompletoComentario;
    }

    /**
     * @param nombreCompletoComentario El nombreCompletoComentario a establecer.
     */
    public void setNombreCompletoComentario(String nombreCompletoComentario) {
        if ((nombreCompletoComentario != null) && !"".equals(nombreCompletoComentario.trim())) {
            this.nombreCompletoComentario = nombreCompletoComentario;
        }
    }

    /**
     * Sobreescribimos el metodo Heredado de toString el cual nos arrojara ahora los valores de los
     * campos en este VO, los valores asignados a cada propiedad
     * @return El String del VO
     */
    public String toString() {
        return ReflectionToStringBuilder.reflectionToString(this, 
            ToStringStyle.DEFAULT_STYLE, true);
    }
}
