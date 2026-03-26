/*
 * Creado el 18/07/2006
 *
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;


/**
 * @author VIB2AF8 Silvia Ibañez Valerio
 * @version 1.0 Define la clase Flujo
 *
 * @since 18/07/2006
 */
public class FlujosVO {
    private Integer idEstatus = null;
    private String estatusSig = null;
    private String estatusAnt = null;
    private String idSec = null;

    /**
     * Constructor
     */
    public FlujosVO() {
    }

    /**
     * @param idEstatus El idEstatus a establecer
     * @param estatusSig El estatusSig a establecer
     * @param idSec El idSec a establecer
     */
    public FlujosVO(Integer idEstatus, String estatusSig, String idSec) {
        super();
        this.idEstatus = idEstatus;
        this.estatusSig = estatusSig;
        this.idSec = idSec;
    }

    /**
     * Sobreescribimos el metodo para que nos regrese las propiedades del VO
     *
     * @return Cadena que enumera los atributos del VO
     */
    public String toString() {
        return ReflectionToStringBuilder.reflectionToString(this, 
            ToStringStyle.DEFAULT_STYLE, true);
    }

    /**
     * @return Devuelve estatusSig.
     */
    public String getEstatusSig() {
        return estatusSig;
    }

    /**
     * @param estatusSig El estatusSig a establecer.
     */
    public void setEstatusSig(String estatusSig) {
        if ((estatusSig != null) && !"".equals(estatusSig.trim())) {
            this.estatusSig = estatusSig;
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
     * @return Devuelve idSec.
     */
    public String getIdSec() {
        return idSec;
    }

    /**
     * @param idSec El idSec a establecer.
     */
    public void setIdSec(String idSec) {
        if ((idSec != null) && !"".equals(idSec.trim())) {
            this.idSec = idSec;
        }
    }
    /**
     * @return El valor del atributo estatusAnt.
     */
    public String getEstatusAnt() {
        return estatusAnt;
    }
    /**
     * @param estatusAnt El valor del atributo estatusAnt a establecer.
     */
    public void setEstatusAnt(String estatusAnt) {
        if ((estatusAnt != null) && !"".equals(estatusAnt.trim())) {
            this.estatusAnt = estatusAnt;
        }        
    }
}
