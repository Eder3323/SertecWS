package com.telcel.gscrm.dicrm.sertec.vo;

import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import java.util.Date;
import java.util.List;


/**
 * @author David Hernández Ortega - VIB2FED
 * @version 1.3  Vo para la manipulación de los Folios de Sertec, incluye descripciones.
 *
 * @since 11/06/2006
 */
public class FolioVO extends CommandVO {
    private String folio = null;
    private Integer nip = null;
    private Integer idEstatus = null;
    private Integer idEstatusAnterior = null;
    private String esnImei = null;
    private String esnImeiNuevo = null;
    private String cveOficinaDeVentas = null;
    private String nombreOfVentas = null;
    private Integer idArea = null;
    private String region = null;
    private String cveMarca = null;
    private String cveModelo = null;
    private Integer plataforma = null;
    private String vendido = null;
    private Date fechaFacturacion = null;
    private Date fechaActivacionImei = null;    
    private String estatusSerie = null;
    private String numFactura = null;
    private String cveProveedor = null;
    private String comentarioSap = null;
    private String telefono = null;
    private Integer regionTel = null;
    private Integer idDistribuidor = null;
    private Integer idTipoCliente = null;
    private String cliente = null;
    private Date fechaActivacion = null;
    private String telCon1 = null;
    private String telCon2 = null;
    private String ext1 = null;
    private String ext2 = null;
    private String email = null;
    private String iccid = null;
    private String falla = null;
    private String accesorios = null;
    private String nota = null;
    private Integer idEquipoDePrestamo = null;
    private Date fechaPrestamo = null;
    private Date fechaDevolucion = null;
    private Date fechaEntrega = null;
    private Integer idAntena = null;
    private Integer idCarcaza = null;
    private Integer idDisplay = null;
    private Integer idTeclado = null;
    private Integer idCamaraT = null;
    private Integer idBotonesL = null;
    private Integer idSensorH = null;
    private String descEdoFisico = null;
    private Date fechaAlta = null;
    private String usuarioAlta = null;
    private Date fechaFinal = null;
    private String usuarioPrestamo = null;
    private String usuarioEntrega = null;
    private String nombreFacturaSap = null;
    private Integer producto8 = null;
    private String marcaEquipoPrestamo = null;
    private String modeloEquipoPrestamo = null;

    //Se agregan atributos para las descripciones   
    private String descOficinaDeVentas = null;
    private String descAntena = null;
    private String descCarcaza = null;
    private String descDisplay = null;
    private String descTeclado = null;
    private String descCamaraT = null;
    private String descBotonesL = null;
    private String descSensorH = null;
    private String descDistribuidor = null;
    private String descListaValor = null; //Tipo de Cliente  
    private String descMarca = null;
    private String descModelo = null;
    private String descEstatus = null;
    private String descEstatusAnterior = null;    
    private String descPlataforma = null;
    private String descProveedor = null;
    private String descTipo = null;
    private String descMaterial9000 = null;
    
    private String folioGenerico;
    private String tipoFolioGenerico;
    //atributos para almacen
    private String material=null;
    private String almacen=null;
    private String cveAlmacen=null;
    private String material9000 = null;
    private String mensajeSAP = null;
    
    //numero de documento generado por algun movimiento en sap
    private String documentoSAP = null;
    private boolean isAsignacionSerie = false;
    
    private String historicoSap = null;
    private String procesamientoGarantia = null;   
    
    //Campos para el registo de la asesoria
    private String comentarioAsesoria = null;
    private String cveTipoAsesoria = null;
    
    //campo para programa HTC
    private String programaHTC= null;
    
    //campos adicionales info pago Asurion
    private String folioAsurion = null;
    private String paymentStatus = null;
    private String paymentDate = null; 
    private String calimid = null;
    private String folioSmart =  null;
    
    
    //Campos paperles
    private String rfc = null;
    private String folioFilenet = null;    
    private String folioFilnetDiagnostico = null;  
    private String rfcDiagnostico = null;
  //TT
    private String folioTT = null;
    /**
     * i.@return El valor del atributo folioGenerico.
     */
    public String getFolioGenerico() {
        return folioGenerico;
    }
    
    /**
     * i.@param folioGenerico El valor del atributo folioGenerico a establecer.
     */
    public void setFolioGenerico(String folioGenerico) {
        this.folioGenerico = folioGenerico;
    }
    /**
     * i.@return El valor del atributo tipoFolioGenerico.
     */
    public String getTipoFolioGenerico() {
        return tipoFolioGenerico;
    }
    /**
     * i.@param tipoFolioGenerico El valor del atributo tipoFolioGenerico a establecer.
     */
    public void setTipoFolioGenerico(String tipoFolioGenerico) {
        this.tipoFolioGenerico = tipoFolioGenerico;
    }
    //Artibuto para especificar que se esta generando un nuevo folio
    //por reingreso s servicio tecnico
    
    private boolean isReingreso;
    
    //artibuto para saber quien es el folio padre (en caso de un renigreso)
    
    private String folioPadre = null;
    
    //Atributo para almacenar el folio de altas masivas al que pertenece el folio actual.
    private String folioMasivo = null;


    //Atributo para realizar la busqueda de Estatus en el IN
    private List paramEstatus = null;

    //Atributo para la pantalla de Resguardo
    private Integer indicaResguardo = null;
    
    //  Atributo para indicar si la consulta de realiza con el Equipo de Prestamo
    private Integer isEquipoPrestamo = null;
    
    // Atributo de Equipo de Prestamo en Csa
    private String epoPrestamoCsa = null;
    
    //atributo para indicar si viene de la Pantalla de Pendientes
    private boolean indicaPendientes;
    
    //  Atributo de el CAC de Seguimiento
    private String cacSeguimiento = null;
    
    
    /**
     * Constructor por defecto
     */
    public FolioVO() {
    }
    
    /**
     * @return Devuelve descEstatusAnterior.
     */
    public String getDescEstatusAnterior() {
        return descEstatusAnterior;
    }
    /**
     * @param descEstatusAnterior El descEstatusAnterior a establecer.
     */
    public void setDescEstatusAnterior(String descEstatusAnterior) {
        this.descEstatusAnterior = descEstatusAnterior;
    }

    /**
     * @return Devuelve accesorios.
     */
    public String getAccesorios() {
        return accesorios;
    }

    /**
     * @param accesorios El accesorios a establecer.
     */
    public void setAccesorios(String accesorios) {
        this.accesorios = accesorios;
    }

    /**
     * @return Devuelve cliente.
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * @param cliente El cliente a establecer.
     */
    public void setCliente(String cliente) {
        if ((cliente != null) && !"".equals(cliente.trim())) {
            this.cliente = cliente;
        }
    }

    /**
     * @return Devuelve descEdoFisico.
     */
    public String getDescEdoFisico() {
        return descEdoFisico;
    }

    /**
     * @param descEdoFisico El descEdoFisico a establecer.
     */
    public void setDescEdoFisico(String descEdoFisico) {
        this.descEdoFisico = descEdoFisico;
    }

    /**
     * @return Devuelve email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email El email a establecer.
     */
    public void setEmail(String email) {
        if ((email != null) && !"".equals(email.trim())) {
            this.email = email;
        }
    }

    /**
     * @return Devuelve esnImei.
     */
    public String getEsnImei() {
        return esnImei;
    }

    /**
     * @param esnImei El esnImei a establecer.
     */
    public void setEsnImei(String esnImei) {
        if ((esnImei != null) && !"".equals(esnImei.trim())) {
            this.esnImei = esnImei;
        }
    }

    /**
     * @return Devuelve estatusSerie.
     */
    public String getEstatusSerie() {
        return estatusSerie;
    }

    /**
     * @param estatusSerie El estatusSerie a establecer.
     */
    public void setEstatusSerie(String estatusSerie) {
        if ((estatusSerie != null) && !"".equals(estatusSerie.trim())) {
            this.estatusSerie = estatusSerie;
        }
    }

    /**
     * @return Devuelve ext1.
     */
    public String getExt1() {
        return ext1;
    }

    /**
     * @param ext1 El ext1 a establecer.
     */
    public void setExt1(String ext1) {
        if ((ext1 != null) && !"".equals(ext1.trim())) {
            this.ext1 = ext1;
        }
    }

    /**
     * @return Devuelve ext2.
     */
    public String getExt2() {
        return ext2;
    }

    /**
     * @param ext2 El ext2 a establecer.
     */
    public void setExt2(String ext2) {
        if ((ext2 != null) && !"".equals(ext2.trim())) {
            this.ext2 = ext2;
        }
    }

    /**
     * @return Devuelve falla.
     */
    public String getFalla() {
        return falla;
    }

    /**
     * @param falla El falla a establecer.
     */
    public void setFalla(String falla) {
        this.falla = falla;
    }

    /**
     * @return Devuelve fechaActivacion.
     */
    public Date getFechaActivacion() {
        return fechaActivacion;
    }

    /**
     * Metodo: getFechaActivacionString
     *
     * @return String con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaActivacionString() {
        return DateUtil.dateToString(fechaActivacion);
    }

    /**
     * Metodo: getFechaActivacionLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaActivacionLarge() {
        return DateUtil.dateLargeToString(fechaActivacion);
    }

    /**
     * @param fechaActivacion El fechaActivacion a establecer.
     */
    public void setFechaActivacion(Date fechaActivacion) {
        if (fechaActivacion != null) {
            this.fechaActivacion = fechaActivacion;
        }
    }

    /**
     * @return Devuelve fechaAlta.
     */
    public Date getFechaAlta() {
        return fechaAlta;
    }

    /**
     * Metodo: getFechaAltaString
     *
     * @return String con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaAltaString() {
        return DateUtil.dateToString(fechaAlta);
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
     * @param fechaAlta El fechaAlta a establecer.
     */
    public void setFechaAlta(Date fechaAlta) {
        if (fechaAlta != null) {
            this.fechaAlta = fechaAlta;
        }
    }

    /**
     * @return Devuelve fechaDevolucion.
     */
    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    /**
     * Metodo: getFechaDevolucionString
     *
     * @return String con el siguiente formato: dd/MM/yyyy
     */
    public String getFechaDevolucionString() {
        return DateUtil.dateToString(fechaDevolucion);
    }

    /**
     * @param fechaDevolucion El fechaDevolucion a establecer.
     */
    public void setFechaDevolucion(Date fechaDevolucion) {
        if (fechaDevolucion != null) {
            this.fechaDevolucion = fechaDevolucion;
        }
    }

    /**
     * @return Devuelve fechaFacturacion.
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
     * @param fechaFacturacion El fechaFacturacion a establecer.
     */
    public void setFechaFacturacion(Date fechaFacturacion) {
        if (fechaFacturacion != null) {
            this.fechaFacturacion = fechaFacturacion;
        }
    }

    /**
     * @return Devuelve fechaPrestamo.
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
     * @param fechaPrestamo El fechaPrestamo a establecer.
     */
    public void setFechaPrestamo(Date fechaPrestamo) {
        if (fechaPrestamo != null) {
            this.fechaPrestamo = fechaPrestamo;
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
     * @return Devuelve iccid.
     */
    public String getIccid() {
        return iccid;
    }

    /**
     * @param iccid El iccid a establecer.
     */
    public void setIccid(String iccid) {
        this.iccid = iccid;
    }

    /**
     * @return Devuelve idAntena.
     */
    public Integer getIdAntena() {
        return idAntena;
    }

    /**
     * @param idAntena El idAntena a establecer.
     */
    public void setIdAntena(Integer idAntena) {
        if (idAntena != null) {
            this.idAntena = idAntena;
        }
    }

    /**
     * @return Devuelve idCarcaza.
     */
    public Integer getIdCarcaza() {
        return idCarcaza;
    }

    /**
     * @param idCarcaza El idCarcaza a establecer.
     */
    public void setIdCarcaza(Integer idCarcaza) {
        if (idCarcaza != null) {
            this.idCarcaza = idCarcaza;
        }
    }

    /**
     * @return Devuelve idDisplay.
     */
    public Integer getIdDisplay() {
        return idDisplay;
    }

    /**
     * @param idDisplay El idDisplay a establecer.
     */
    public void setIdDisplay(Integer idDisplay) {
        if (idDisplay != null) {
            this.idDisplay = idDisplay;
        }
    }

    
    
        
    /**
     * @return Devuelve idDistribuidor.
     */
    public Integer getIdDistribuidor() {
        return idDistribuidor;
    }

    /**
     * @param idDistribuidor El idDistribuidor a establecer.
     */
    public void setIdDistribuidor(Integer idDistribuidor) {
        if (idDistribuidor != null) {
            this.idDistribuidor = idDistribuidor;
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
     * @return Devuelve idTipoCliente.
     */
    public Integer getIdTipoCliente() {
        return idTipoCliente;
    }

    /**
     * @param idTipoCliente El idListaValor a establecer.
     */
    public void setIdTipoCliente(Integer idTipoCliente) {
        if (idTipoCliente != null) {
            this.idTipoCliente = idTipoCliente;
        }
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
     * @return Devuelve cveProveedor.
     */
    public String getCveProveedor() {
        return cveProveedor;
    }

    /**
     * @param cveProveedor El cveProveedor a establecer.
     */
    public void setCveProveedor(String cveProveedor) {
        if ((cveProveedor != null) && !"".equals(cveProveedor.trim())) {
            this.cveProveedor = cveProveedor;
        }
    }

    /**
     * @return Devuelve idTeclado.
     */
    public Integer getIdTeclado() {
        return idTeclado;
    }

    /**
     * @param idTeclado El idTeclado a establecer.
     */
    public void setIdTeclado(Integer idTeclado) {
        if (idTeclado != null) {
            this.idTeclado = idTeclado;
        }
    }

    /**
     * @return Devuelve nip.
     */
    public Integer getNip() {
        return nip;
    }

    /**
     * @param nip El nip a establecer.
     */
    public void setNip(Integer nip) {
        if (nip != null) {
            this.nip = nip;
        }
    }

    /**
     * @return Devuelve nota.
     */
    public String getNota() {
        return nota;
    }

    /**
     * @param nota El nota a establecer.
     */
    public void setNota(String nota) {
        if ((nota != null) && !"".equals(nota.trim())) {
            this.nota = nota;
        }
    }

    /**
     * @return Devuelve numFactura.
     */
    public String getNumFactura() {
        return numFactura;
    }

    /**
     * @param numFactura El numFactura a establecer.
     */
    public void setNumFactura(String numFactura) {
        if ((numFactura != null) && !"".equals(numFactura.trim())) {
            this.numFactura = numFactura;
        }
    }

    /**
     * @return Devuelve plataforma.
     */
    public Integer getPlataforma() {
        return plataforma;
    }

    /**
     * @param plataforma El plataforma a establecer.
     */
    public void setPlataforma(Integer plataforma) {
        if (plataforma != null) {
            this.plataforma = plataforma;
        }
    }

    /**
     * @return Devuelve region.
     */
    public String getRegion() {
        return region;
    }

    /**
     * @param region El region a establecer.
     */
    public void setRegion(String region) {
        if ((region != null) && !"".equals(region.trim())) {
            this.region = region;
        }
    }

    /**
     * @return Devuelve regionTel.
     */
    public Integer getRegionTel() {
        return regionTel;
    }

    /**
     * @param regionTel El regionTel a establecer.
     */
    public void setRegionTel(Integer regionTel) {
        if (regionTel != null) {
            this.regionTel = regionTel;
        }
    }

    /**
     * @return Devuelve telCon1.
     */
    public String getTelCon1() {
        return telCon1;
    }

    /**
     * @param telCon1 El telCon1 a establecer.
     */
    public void setTelCon1(String telCon1) {
        if ((telCon1 != null) && !"".equals(telCon1.trim())) {
            this.telCon1 = telCon1;
        }
    }

    /**
     * @return Devuelve telCon2.
     */
    public String getTelCon2() {
        return telCon2;
    }

    /**
     * @param telCon2 El telCon2 a establecer.
     */
    public void setTelCon2(String telCon2) {
        if ((telCon2 != null) && !"".equals(telCon2.trim())) {
            this.telCon2 = telCon2;
        }
    }

    /**
     * @return Devuelve telefono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * @param telefono El telefono a establecer.
     */
    public void setTelefono(String telefono) {
        if ((telefono != null) && !"".equals(telefono.trim())) {
            this.telefono = telefono;
        }
    }

    /**
     * @return Devuelve idEquipoDePrestamo.
     */
    public Integer getIdEquipoDePrestamo() {
        return idEquipoDePrestamo;
    }

    /**
     * @param idEquipoDePrestamo El idEquipoDePrestamo a establecer.
     */
    public void setIdEquipoDePrestamo(Integer idEquipoDePrestamo) {
        if (idEquipoDePrestamo != null) {
            this.idEquipoDePrestamo = idEquipoDePrestamo;
        }
    }

    /**
     * @return Devuelve usuarioAlta.
     */
    public String getUsuarioAlta() {
        return usuarioAlta;
    }

    /**
     * @param usuarioAlta El usuarioAlta a establecer.
     */
    public void setUsuarioAlta(String usuarioAlta) {
        if ((usuarioAlta != null) && !"".equals(usuarioAlta.trim())) {
            this.usuarioAlta = usuarioAlta;
        }
    }

    /**
     * @return Devuelve vendido.
     */
    public String getVendido() {
        return vendido;
    }

    /**
     * @param vendido El vendido a establecer.
     */
    public void setVendido(String vendido) {
        if ((vendido != null) && !"".equals(vendido.trim())) {
            this.vendido = vendido;
        }
    }

    /**
     * Metodo: toString
     *
     * @return La clase en forma de String
     */
    public String toString() {
        return ReflectionToStringBuilder
            .reflectionToString(this, ToStringStyle.DEFAULT_STYLE, true);
    }

    /**
     * @return Devuelve fechaFinal de acuerdo a la busqueda por fechas.
     */
    public Date getFechaFinal() {
        return fechaFinal;
    }

    /**
     * Metodo: getFechaFinalString
     *
     * @return la fechaFinal en forma de Cadena
     */
    public String getFechaFinalString() {
        return DateUtil.dateToString(fechaFinal);
    }

    
    /**
     * Metodo: getFechaFinalStringLarge
     *
     * @return String con el siguiente formato: dd/MM/yyyy hh:mm:ss
     */
    public String getFechaFinalStringLarge() {
        return DateUtil.dateLargeToString(fechaFinal);
    }
    
    /**
     * @param fechaFinal El fechaFinal a establecer.
     */
    public void setFechaFinal(Date fechaFinal) {
        if (fechaFinal != null) {
            this.fechaFinal = fechaFinal;
        }
    }

    /**
     * @return Devuelve comentarioSap.
     */
    public String getComentarioSap() {
        return comentarioSap;
    }

    /**
     * @param comentarioSap El comentarioSap a establecer.
     */
    public void setComentarioSap(String comentarioSap) {
        if ((comentarioSap != null) && !"".equals(comentarioSap.trim())) {
            this.comentarioSap = comentarioSap;
        }
    }

    /**
     * @return Devuelve cveOficinaDeVentas.
     */
    public String getCveOficinaDeVentas() {
        return cveOficinaDeVentas;
    }

    /**
     * @param cveOficinaDeVentas El cveOficinaDeVentas a establecer.
     */
    public void setCveOficinaDeVentas(String cveOficinaDeVentas) {
        if ((cveOficinaDeVentas != null) && !"".equals(cveOficinaDeVentas.trim())) {
            this.cveOficinaDeVentas = cveOficinaDeVentas;
        }
    }

    /**
     * @return Devuelve descAntena.
     */
    public String getDescAntena() {
        return descAntena;
    }

    /**
     * @param descAntena El descAntena a establecer.
     */
    public void setDescAntena(String descAntena) {
        if ((descAntena != null) && !"".equals(descAntena.trim())) {
            this.descAntena = descAntena;
        }
    }

    /**
     * @return Devuelve descCarcaza.
     */
    public String getDescCarcaza() {
        return descCarcaza;
    }

    /**
     * @param descCarcaza El descCarcaza a establecer.
     */
    public void setDescCarcaza(String descCarcaza) {
        if ((descCarcaza != null) && !"".equals(descCarcaza.trim())) {
            this.descCarcaza = descCarcaza;
        }
    }

    /**
     * @return Devuelve descDisplay.
     */
    public String getDescDisplay() {
        return descDisplay;
    }

    /**
     * @param descDisplay El descDisplay a establecer.
     */
    public void setDescDisplay(String descDisplay) {
        if ((descDisplay != null) && !"".equals(descDisplay.trim())) {
            this.descDisplay = descDisplay;
        }
    }

    /**
     * @return Devuelve descCamarat.
     */
    public String getDescCamaraT() {
        return descCamaraT;
    }

    /**
     * @param descCamaraT El descCamaraT a establecer.
     */
    public void setDescCamaraT(String descCamaraT) {
        if ((descCamaraT != null) && !"".equals(descCamaraT.trim())) {
            this.descCamaraT = descCamaraT;
        }
    }

    /**
     * @return Devuelve descBotonesL.
     */
    public String getDescBotonesL() {
        return descBotonesL;
    }

    /**
     * @param descBotonesL El descBotonesL a establecer.
     */
    public void setDescBotonesL(String descBotonesL) {
        if ((descBotonesL != null) && !"".equals(descBotonesL.trim())) {
            this.descBotonesL = descBotonesL;
        }
    }    
    
    /**
     * @return Devuelve descSensorH.
     */
    public String getDescSensorH() {
        return descSensorH;
    }

    /**
     * @param descBotonesL El descBotonesL a establecer.
     */
    public void setDescSensorH(String descSensorH) {
        if ((descSensorH != null) && !"".equals(descSensorH.trim())) {
            this.descSensorH = descSensorH;
        }
    }  
    
    /**
     * @return Devuelve descDistribuidor.
     */
    public String getDescDistribuidor() {
        return descDistribuidor;
    }

    /**
     * @param descDistribuidor El descDistribuidor a establecer.
     */
    public void setDescDistribuidor(String descDistribuidor) {
        if ((descDistribuidor != null) && !"".equals(descDistribuidor.trim())) {
            this.descDistribuidor = descDistribuidor;
        }
    }

    /**
     * @return Devuelve descListaValor.
     */
    public String getDescListaValor() {
        return descListaValor;
    }

    /**
     * @param descListaValor El descListaValor a establecer.
     */
    public void setDescListaValor(String descListaValor) {
        if ((descListaValor != null) && !"".equals(descListaValor.trim())) {
            this.descListaValor = descListaValor;
        }
    }

    /**
     * @return Devuelve descOficinaDeVentas.
     */
    public String getDescOficinaDeVentas() {
        return descOficinaDeVentas;
    }

    /**
     * @param descOficinaDeVentas El descOficinaDeVentas a establecer.
     */
    public void setDescOficinaDeVentas(String descOficinaDeVentas) {
        if ((descOficinaDeVentas != null) && !"".equals(descOficinaDeVentas.trim())) {
            this.descOficinaDeVentas = descOficinaDeVentas;
        }
    }

    /**
     * @return Devuelve descTeclado.
     */
    public String getDescTeclado() {
        return descTeclado;
    }

    /**
     * @param descTeclado El descTeclado a establecer.
     */
    public void setDescTeclado(String descTeclado) {
        if ((descTeclado != null) && !"".equals(descTeclado.trim())) {
            this.descTeclado = descTeclado;
        }
    }

    /**
     * @return Devuelve descMarca.
     */
    public String getDescMarca() {
        return descMarca;
    }

    /**
     * @param descMarca El descMarca a establecer.
     */
    public void setDescMarca(String descMarca) {
        if ((descMarca != null) && !"".equals(descMarca.trim())) {
            this.descMarca = descMarca;
        }
    }

    /**
     * @return Devuelve descModelo.
     */
    public String getDescModelo() {
        return descModelo;
    }

    /**
     * @param descModelo El descModelo a establecer.
     */
    public void setDescModelo(String descModelo) {
        if ((descModelo != null) && !"".equals(descModelo.trim())) {
            this.descModelo = descModelo;
        }
    }

    /**
     * @return Devuelve descEstatus.
     */
    public String getDescEstatus() {
        return descEstatus;
    }

    /**
     * @param descEstatus El descEstatus a establecer.
     */
    public void setDescEstatus(String descEstatus) {
        if ((descEstatus != null) && !"".equals(descEstatus.trim())) {
            this.descEstatus = descEstatus;
        }
    }

    /**
     * @return Devuelve descPlataforma.
     */
    public String getDescPlataforma() {
        return descPlataforma;
    }

    /**
     * @param descPlataforma El descPlataforma a establecer.
     */
    public void setDescPlataforma(String descPlataforma) {
        if ((descPlataforma != null) && !"".equals(descPlataforma.trim())) {
            this.descPlataforma = descPlataforma;
        }
    }

    /**
     * @return Devuelve descProveedor.
     */
    public String getDescProveedor() {
        return descProveedor;
    }

    /**
     * @param descProveedor El descProveedor a establecer.
     */
    public void setDescProveedor(String descProveedor) {
        if ((descProveedor != null) && !"".equals(descProveedor.trim())) {
            this.descProveedor = descProveedor;
        }
    }

    /**
     * @return Devuelve descTipo.
     */
    public String getDescTipo() {
        return descTipo;
    }

    /**
     * @param descTipo El descTipo a establecer.
     */
    public void setDescTipo(String descTipo) {
        if ((descTipo != null) && !"".equals(descTipo.trim())) {
            this.descTipo = descTipo;
        }
    }

    /**
     * @return Devuelve esnImeiNuevo.
     */
    public String getEsnImeiNuevo() {
        return esnImeiNuevo;
    }

    /**
     * @param esnImeiNuevo El esnImeiNuevo a establecer.
     */
    public void setEsnImeiNuevo(String esnImeiNuevo) {
        this.esnImeiNuevo = esnImeiNuevo;
    }

    /**
     * @return Devuelve usuarioPrestamo.
     */
    public String getUsuarioPrestamo() {
        return usuarioPrestamo;
    }

    /**
     * @param usuarioPrestamo El usuarioPrestamo a establecer.
     */
    public void setUsuarioPrestamo(String usuarioPrestamo) {
        if ((usuarioPrestamo != null) && !"".equals(usuarioPrestamo.trim())) {
            this.usuarioPrestamo = usuarioPrestamo;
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
     * @return Devuelve fechaEntrega.
     */
    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    /**
     * @param fechaEntrega El fechaEntrega a establecer.
     */
    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    /**
     * @return Devuelve usuarioEntrega.
     */
    public String getUsuarioEntrega() {
        return usuarioEntrega;
    }

    /**
     * @param usuarioEntrega El usuarioEntrega a establecer.
     */
    public void setUsuarioEntrega(String usuarioEntrega) {
        if ((usuarioEntrega != null) && !"".equals(usuarioEntrega.trim())) {
            this.usuarioEntrega = usuarioEntrega;
        }
    }

    /**
     * Método getNombreFacturaSap
     *
     * @return Devuelve nombreFacturaSap
     */
    public String getNombreFacturaSap() {
        return nombreFacturaSap;
    }

    /**
     * Metodo setNombreFacturaSap
     *
     * @param nombreFacturaSap El nombre de la Factura a establecer
     */
    public void setNombreFacturaSap(String nombreFacturaSap) {
        this.nombreFacturaSap = nombreFacturaSap;
    }

    /**
     * Aqui sobreescribimos el metodo equals, asi podra comprar con objetos del mismo tipo o con
     * EquipoPrestamoVO a partir del idTelefonoPrestamo
     *
     * @param objeto El objeto a comparar
     *
     * @return La comparación con el Objeto recibido
     */
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (objeto instanceof FolioVO) {
            FolioVO folioVO = (FolioVO) objeto;

            if ((folioVO.folio == null) && (folio == null)) {
                return true;
            } 
            else {
                if ((folioVO.folio != null) && (folio != null)) {
                    return folioVO.folio.equals(folio);
                } 
                else {
                    return false;
                }
            }
        } 
        /*else {
            if (objeto instanceof EquipoPrestamoVO) {
                EquipoPrestamoVO equipoPrestamoVO;
                equipoPrestamoVO = (EquipoPrestamoVO) objeto;

                if ((equipoPrestamoVO.getIdEquipoDePrestamo() == null) &&
                        (idEquipoDePrestamo == null)) {
                    return true;
                } 
                else {
                    if ((equipoPrestamoVO.getIdEquipoDePrestamo() != null) &&
                            (idEquipoDePrestamo != null)) {
                        return equipoPrestamoVO
                           .getIdEquipoDePrestamo().intValue() == idEquipoDePrestamo.intValue();
                    } 
                    else {
                        return false;
                    }
                }
            }
        }*/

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
     * @return El valor del atributo indicaResguardo.
     */
    public Integer getIndicaResguardo() {
        return indicaResguardo;
    }
    /**
     * @param indicaResguardo El valor del atributo indicaResguardo a establecer.
     */
    public void setIndicaResguardo(Integer indicaResguardo) {
        this.indicaResguardo = indicaResguardo;
    }
    /**
     * @return El valor del atributo isEquipoPrestamo.
     */
    public Integer getIsEquipoPrestamo() {
        return isEquipoPrestamo;
    }
    /**
     * @param isEquipoPrestamo El valor del atributo isEquipoPrestamo a establecer.
     */
    public void setIsEquipoPrestamo(Integer isEquipoPrestamo) {
        this.isEquipoPrestamo = isEquipoPrestamo;
    }
    /**
     * @return El valor del atributo idEstatusAnterior.
     */
    public Integer getIdEstatusAnterior() {
        return idEstatusAnterior;
    }
    /**
     * @param idEstatusAnterior El valor del atributo idEstatusAnterior a establecer.
     */
    public void setIdEstatusAnterior(Integer idEstatusAnterior) {
        this.idEstatusAnterior = idEstatusAnterior;
    }
    /**
     * @return El valor del atributo isReingreso.
     */
    public boolean isReingreso() {
        return isReingreso;
    }
    /**
     * @param isReingreso El valor del atributo isReingreso a establecer.
     */
    public void setReingreso(boolean isReingreso) {
        this.isReingreso = isReingreso;
    }
    /**
     * @return El valor del atributo folioPadre.
     */
    public String getFolioPadre() {
        return folioPadre;
    }
    /**
     * @param folioPadre El valor del atributo folioPadre a establecer.
     */
    public void setFolioPadre(String folioPadre) {
        this.folioPadre = folioPadre;
    }    
    /**
     * @return Devuelve folioMasivo.
     */
    public String getFolioMasivo() {
        return folioMasivo;
    }
    /**
     * @param folioMasivo El folioMasivo a establecer.
     */
    public void setFolioMasivo(String folioMasivo) {
        this.folioMasivo = folioMasivo;
    }
    /**
     * @return El valor del atributo epoPrestamoCsa.
     */
    public String getEpoPrestamoCsa() {
        return epoPrestamoCsa;
    }
    /**
     * @param epoPrestamoCsa El valor del atributo epoPrestamoCsa a establecer.
     */
    public void setEpoPrestamoCsa(String epoPrestamoCsa) {
        this.epoPrestamoCsa = epoPrestamoCsa;
    }

    /**
     * @return El valor del atributo indicaPendientes.
     */
    public boolean isIndicaPendientes() {
        return indicaPendientes;
    }
    /**
     * @param indicaPendientes El valor del atributo indicaPendientes a establecer.
     */
    public void setIndicaPendientes(boolean indicaPendientes) {
        this.indicaPendientes = indicaPendientes;
    }
    /**
     * @return El valor del atributo cacSeguimiento.
     */
    public String getCacSeguimiento() {
        return cacSeguimiento;
    }
    /**
     * @param cacSeguimiento El valor del atributo cacSeguimiento a establecer.
     */
    public void setCacSeguimiento(String cacSeguimiento) {
        this.cacSeguimiento = cacSeguimiento;
    }
    /**
     * @return Devuelve idArea.
     */
    public Integer getIdArea() {
        return idArea;
    }
    /**
     * @param idArea El idArea a establecer.
     */
    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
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
	public String getMaterial9000() {
		return material9000;
	}
	public void setMaterial9000(String material9000) {
		this.material9000 = material9000;
	}
	public String getDocumentoSAP() {
		return documentoSAP;
	}
	public void setDocumentoSAP(String documentoSAP) {
		this.documentoSAP = documentoSAP;
	}
	public boolean isAsignacionSerie() {
		return isAsignacionSerie;
	}
	public void setAsignacionSerie(boolean isAsignacionSerie) {
		this.isAsignacionSerie = isAsignacionSerie;
	}
	public String getMensajeSAP() {
		return mensajeSAP;
	}
	public void setMensajeSAP(String mensajeSAP) {
		this.mensajeSAP = mensajeSAP;
	}
	public String getDescMaterial9000() {
		return descMaterial9000;
	}
	public void setDescMaterial9000(String descMaterial9000) {
		this.descMaterial9000 = descMaterial9000;
	}
	public Integer getProducto8() {
		return producto8;
	}
	public void setProducto8(Integer producto8) {
		this.producto8 = producto8;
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
	public String getMarcaEquipoPrestamo() {
		return marcaEquipoPrestamo;
	}
	public void setMarcaEquipoPrestamo(String marcaEquipoPrestamo) {
		this.marcaEquipoPrestamo = marcaEquipoPrestamo;
	}
	public String getModeloEquipoPrestamo() {
		return modeloEquipoPrestamo;
	}
	public void setModeloEquipoPrestamo(String modeloEquipoPrestamo) {
		this.modeloEquipoPrestamo = modeloEquipoPrestamo;
	}
	public void setCveAlmacen(String cveAlmacen) {
		this.cveAlmacen = cveAlmacen;
	}
	public String getCveAlmacen() {
		return cveAlmacen;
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
    /*public String getFechaActivacionImeiString() {
        return DateUtil.dateToString(fechaActivacionImei);
    }*/
	public String getComentarioAsesoria() {
		return comentarioAsesoria;
	}
	public void setComentarioAsesoria(String comentarioAsesoria) {
		this.comentarioAsesoria = comentarioAsesoria;
	}
	public String getCveTipoAsesoria() {
		return cveTipoAsesoria;
	}
	public void setCveTipoAsesoria(String cveTipoAsesoria) {
		this.cveTipoAsesoria = cveTipoAsesoria;
	}
	public String getProgramaHTC() {
		return programaHTC;
	}
	public void setProgramaHTC(String programaHTC) {
		this.programaHTC = programaHTC;
	}
	public String getFolioAsurion() {
		return folioAsurion;
	}
	public void setFolioAsurion(String folioAsurion) {
		this.folioAsurion = folioAsurion;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public String getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}
	public String getCalimid() {
		return calimid;
	}
	public void setCalimid(String calimid) {
		this.calimid = calimid;
	}
	public String getNombreOfVentas() {
		return nombreOfVentas;
	}
	public void setNombreOfVentas(String nombreOfVentas) {
		this.nombreOfVentas = nombreOfVentas;
	}
	public String getFolioSmart() {
		return folioSmart;
	}
	public void setFolioSmart(String folioSmart) {
		this.folioSmart = folioSmart;
	}	
	public String getFolioFilenet() {
		return folioFilenet;
	}
	public void setFolioFilenet(String folioFilenet) {
		this.folioFilenet = folioFilenet;
	}	
	public String getFolioFilnetDiagnostico() {
		return folioFilnetDiagnostico;
	}
	public void setFolioFilnetDiagnostico(String folioFilnetDiagnostico) {
		this.folioFilnetDiagnostico = folioFilnetDiagnostico;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getRfcDiagnostico() {
		return rfcDiagnostico;
	}
	public void setRfcDiagnostico(String rfcDiagnostico) {
		this.rfcDiagnostico = rfcDiagnostico;
	}
	public Integer getIdCamaraT() {
		return idCamaraT;
	}
	public void setIdCamaraT(Integer idCamaraT) {
		this.idCamaraT = idCamaraT;
	}
	public Integer getIdBotonesL() {
		return idBotonesL;
	}
	public void setIdBotonesL(Integer idBotonesL) {
		this.idBotonesL = idBotonesL;
	}
	public Integer getIdSensorH() {
		return idSensorH;
	}
	public void setIdSensorH(Integer idSensorH) {
		this.idSensorH = idSensorH;
	}

	public String getFolioTT() {
		return folioTT;
	}

	public void setFolioTT(String folioTT) {
		this.folioTT = folioTT;
	}
	
	
	
	
	
	
}
