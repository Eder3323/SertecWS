package com.telcel.gscrm.dicrm.sertec.vo;

/**
 * Objeto que encapsula los datos de un segmento de red
 * @author vibx954
 */
public class SegmentodeRedVO {
    
    private String cveOficinadeVentas;
    private String segmento;
    private Integer rangoInicial;
    private Integer rangoFinal;

    /**
     * i.@return El valor del atributo cveOficinadeVentas.
     */
    public String getCveOficinadeVentas() {
        return cveOficinadeVentas;
    }
    /**
     * i.@param cveOficinadeVentas El valor del atributo cveOficinadeVentas a establecer.
     */
    public void setCveOficinadeVentas(String cveOficinadeVentas) {
        this.cveOficinadeVentas = cveOficinadeVentas;
    }
    /**
     * i.@return El valor del atributo rangoFinal.
     */
    public Integer getRangoFinal() {
        return rangoFinal;
    }
    /**
     * i.@param rangoFinal El valor del atributo rangoFinal a establecer.
     */
    public void setRangoFinal(Integer rangoFinal) {
        this.rangoFinal = rangoFinal;
    }
    /**
     * i.@return El valor del atributo rangoInicial.
     */
    public Integer getRangoInicial() {
        return rangoInicial;
    }
    /**
     * i.@param rangoInicial El valor del atributo rangoInicial a establecer.
     */
    public void setRangoInicial(Integer rangoInicial) {
        this.rangoInicial = rangoInicial;
    }
    /**
     * i.@return El valor del atributo segmento.
     */
    public String getSegmento() {
        return segmento;
    }
    /**
     * i.@param segmento El valor del atributo segmento a establecer.
     */
    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }
}
