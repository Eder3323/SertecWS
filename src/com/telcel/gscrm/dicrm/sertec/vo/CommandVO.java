package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * @author VIBX778 -- Jesús Gabriel García Méndez
 * @version 1.0  Bean abstracto con propiedades genéricas utilizadas en varias capas.
 *
 * @since 24/01/2007
 */
public abstract class CommandVO {
    
    /**
     * Propiedad para asignar la cantidad de horas de la diferencia de horario.
     */
    private Integer diferenciaHoraria = null;

    /**
     * @return El valor del atributo diferenciaHoraria.
     */
    public Integer getDiferenciaHoraria() {
        return diferenciaHoraria;
    }
    /**
     * @param diferenciaHoraria El valor del atributo diferenciaHoraria a establecer.
     */
    public void setDiferenciaHoraria(int diferenciaHoraria) {
        Integer diferenciaHorariaI = Integer.valueOf(diferenciaHoraria);
        this.diferenciaHoraria = diferenciaHorariaI;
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
