package com.telcel.gscrm.dicrm.sertec.vo;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * @author David Hernández Ortega - VIB2FED 
 * @since 18 de Mayo de 2006
 * Define la clase DatosSap que se utiliza para almacenar los datos  extraidos desde una
 * consulta al Sistema Sap.
 */
public class DatosSapVO {
	
	 /** Variable para el log de la consola */
    private static Logger log = LogManager.getLogger(DatosSapVO.class);
	
    private String esnImei = null;
    private String cveMarca = null;
    private String descMarca = null;
    private String cveModelo = null;
    private String descModelo = null;
    private Integer plataforma = null;
    private String descPlataforma = null;
    private String numFactura = null;
    private Date fechaFacturacion = null;
    private String vendido = null;
    private String cveProveedor = null;
    private String descProveedor = null;
    private String estatusSerie = null;
    private String comentarioSap = null;
    private String descMaterial = null;
    private String material = null; 
    private String almacen = null;
    private List<MaterialesSAP> materiales9000 = new ArrayList<MaterialesSAP>();
    private String material9000 = null;
    private String descMaterial9000 = null;
    private String historicoSap = null;
    private String procesamientoGarantia = null;    
    private Date fechaActivacionImei = null;

    /**
     * @param esnImei A asignarse
     * @param descMarca A asignarse
     * @param descModelo A asignarse
     * @param descPlataforma A asignarse
     * @param numFactura A asignarse
     * @param fechaFacturacion A asignarse
     * @param vendido A asignarse
     * @param descProveedor A asignarse
     * @param estatusSerie A asignarse
     */
    public DatosSapVO(String esnImei, String descMarca, String descModelo, String descPlataforma,
        String numFactura, Date fechaFacturacion, String vendido, String descProveedor, 
        String estatusSerie, String material, String almacen) {
        this.esnImei = esnImei;
        this.descMarca = descMarca;
        this.descModelo = descModelo;
        this.descPlataforma = descPlataforma;
        this.numFactura = numFactura;
        this.fechaFacturacion = fechaFacturacion;
        this.vendido = vendido;
        this.descProveedor = descProveedor;
        this.estatusSerie = estatusSerie;
        this.material = material;
        this.almacen = almacen;
        
    }

    /**
     * Constructor
     */
    public DatosSapVO() {
    }

    /**
     * @return Devuelve el esnImei.
     */
    public String getEsnImei() {
        return esnImei;
    }

    /**
     * @param esnImei el esnImei to set.
     */
    public void setEsnImei(String esnImei) {
        if ((esnImei != null) && !"".equals(esnImei.trim())) {
            this.esnImei = esnImei;
        }
    }

    
    /**
     * @return Devuelve el estatusSerie.
     */
    public String getEstatusSerie() {
        return estatusSerie;
    }

    /**
     * @param estatusSerie el estatusSerie to set.
     */
    public void setEstatusSerie(String estatusSerie) {
        if ((estatusSerie != null) && !"".equals(estatusSerie.trim())) {
            this.estatusSerie = estatusSerie;
        }
    }

    /**
     * @return Devuelve el fechaFacturacion.
     */
    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    /**
     * @return String de fechaFacturacion con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaFacturacionLarge() {
        return DateUtil.dateLargeToString(fechaFacturacion);
    }

    /**
     * @return String de fechaFacturacion con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaFacturacionString() {
        return DateUtil.dateToString(fechaFacturacion);
    }

    /**
     * @param fechaFacturacion el fechaFacturacion to set.
     */
    public void setFechaFacturacion(Date fechaFacturacion) {
        if (fechaFacturacion != null) {
            this.fechaFacturacion = fechaFacturacion;
        }
    }

    /**
     * @return Devuelve el descMarca.
     */
    public String getDescMarca() {
        return descMarca;
    }

    /**
     * @param descMarca el descMarca to set.
     */
    public void setDescMarca(String descMarca) {
        if ((descMarca != null) && !"".equals(descMarca.trim())) {
            this.descMarca = descMarca;
        }
    }

    /**
     * @return Devuelve el descModelo.
     */
    public String getDescModelo() {
        return descModelo;
    }

    /**
     * @param descModelo el descModelo to set.
     */
    public void setDescModelo(String descModelo) {
        if ((descModelo != null) && !"".equals(descModelo.trim())) {
            this.descModelo = descModelo;
        }
    }

    /**
     * @return Devuelve el numFactura.
     */
    public String getNumFactura() {
        return numFactura;
    }

    /**
     * @param numFactura el numFactura to set.
     */
    public void setNumFactura(String numFactura) {
        if ((numFactura != null) && !"".equals(numFactura.trim())) {
            this.numFactura = numFactura;
        }
    }

    /**
     * @return Devuelve el descPlataforma.
     */
    public String getDescPlataforma() {
        return descPlataforma;
    }

    /**
     * @param descPlataforma el descPlataforma to set.
     */
    public void setDescPlataforma(String descPlataforma) {
        if (descPlataforma != null) {
            this.descPlataforma = descPlataforma;
        }
    }

    /**
     * @return Devuelve el descProveedor.
     */
    public String getDescProveedor() {
        return descProveedor;
    }

    /**
     * @param descProveedor el descProveedor to set.
     */
    public void setDescProveedor(String descProveedor) {
        if ((descProveedor != null) && !"".equals(descProveedor.trim())) {
            this.descProveedor = descProveedor;
        }
    }

    /**
     * @return Devuelve el vendido.
     */
    public String getVendido() {
        return vendido;
    }

    /**
     * @param vendido el vendido to set.
     */
    public void setVendido(String vendido) {
        if ((vendido != null) && !"".equals(vendido.trim())) {
            this.vendido = vendido;
        }
    }

    /**
     * Sobreescribimos el toString para poder revisar las propiedades del VO
     *
     * @return Contiene los campos del VO y sus valores actuales
     */
    public String toString() {
        return ReflectionToStringBuilder.reflectionToString(this, 
            ToStringStyle.DEFAULT_STYLE, true);
    }

    /**
     * @return Devuelve cveMarca.
     */
    public String getCveMarca() {
        return cveMarca;
    }

    /**
     * @param cveMarca El cveMarca a establecer.
     */
    public void setCveMarca(String cveMarca) {
        if ((cveMarca != null) && !"".equals(cveMarca.trim())) {
            this.cveMarca = cveMarca;
        }
    }

    /**
     * @return Devuelve cveModelo.
     */
    public String getCveModelo() {
        return cveModelo;
    }

    /**
     * @param cveModelo El cveModelo a establecer.
     */
    public void setCveModelo(String cveModelo) {
        if ((cveModelo != null) && !"".equals(cveModelo.trim())) {
            this.cveModelo = cveModelo;
        }
    }

    /**
     * @return El valor del atributo comentarioSap.
     */
    public String getComentarioSap() {
        return comentarioSap;
    }

    /**
     * @param comentarioSap El valor del atributo comentarioSap a establecer.
     */
    public void setComentarioSap(String comentarioSap) {
        this.comentarioSap = comentarioSap;
    }

    /**
     * @return El valor del atributo plataforma.
     */
    public Integer getPlataforma() {
        return plataforma;
    }

    /**
     * @param plataforma El valor del atributo plataforma a establecer.
     */
    public void setPlataforma(Integer plataforma) {
        this.plataforma = plataforma;
    }

    /**
     * @return El valor del atributo cveProveedor.
     */
    public String getCveProveedor() {
        return cveProveedor;
    }

    /**
     * @param cveProveedor El valor del atributo cveProveedor a establecer.
     */
    public void setCveProveedor(String cveProveedor) {
        if ((cveProveedor != null) && !"".equals(cveProveedor.trim())) {
            this.cveProveedor = cveProveedor;
        }
    }

	public String getAlmacen() {
		return almacen;
	}

	public void setAlmacen(String almacen) {
		this.almacen = almacen;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public List<MaterialesSAP> getMateriales9000() {
		return materiales9000;
	}


	public void setMateriales9000(List<MaterialesSAP> materiales9000) {
		this.materiales9000 = materiales9000;
	}

	public String getMaterial9000() {
		return material9000;
	}

	public void setMaterial9000(String material9000) {
		try{
			NumberFormat formato = new DecimalFormat("#######");
			this.material9000 = formato.format(Double.parseDouble(material9000));
		}catch(Exception e){
			this.material9000="";
			log.error("Error al formatear material9000: "+e.getMessage());
		}
	}

	public String getDescMaterial() {
		return descMaterial;
	}

	public void setDescMaterial(String descMaterial) {
		this.descMaterial = descMaterial;
	}

	public String getDescMaterial9000() {
		return descMaterial9000;
	}

	public void setDescMaterial9000(String descMaterial9000) {
		this.descMaterial9000 = descMaterial9000;
	}

	public String getHistoricoSap() {
		return historicoSap;
	}
	
	public void setHistoricoSap(String historicoSap) {
		this.historicoSap = historicoSap;
	}
	
	public String getProcesamientoGarantia() {
		return procesamientoGarantia;
	}
	
	public void setProcesamientoGarantia(String procesamientoGarantia) {
		this.procesamientoGarantia = procesamientoGarantia;
	}

	public Date getFechaActivacionImei() {
		return fechaActivacionImei;
	}

	public void setFechaActivacionImei(Date fechaActivacionImei) {
		this.fechaActivacionImei = fechaActivacionImei;
	}
	
	/**
     * @return String de fechaActivacion con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaActivacionImeiString() {
        return DateUtil.dateToString(fechaActivacionImei);
    }
	
}
