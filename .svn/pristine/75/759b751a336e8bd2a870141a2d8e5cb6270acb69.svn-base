/*
 * Creado el 22/10/2004
 *
 * 
 */
package com.telcel.gscrm.dicrm.sertec.vo;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

/**
 * @author Guillermo Domínguez
 *
 * En esta clase se guardan los datos de un usuario 
 */
public class Usuario extends GenericCatalogBean{

    /**
     * Centro en el cual est&aacute; despachando el usuario.
     */
    private int centro;

    /**
     * Clave del jefe del usuario.
     */
    private String cveJefe;

    /**
     * Clave del usuario.
     */
    private String cveUsuario;

    /**
     * Departamento del usuario.
     */
    private String departamento;

    /**
     * Correo electr&oacute;nico del usuario.
     */
    private String eMail;

    /**
     * Gerencia del usuario.
     */
    private String gerencia;

    /**
     * Identificador del rol asignado al usuario.
     */
    private int idRol;

    /**
     * Identificador del usuario
     */
    private int idUsuario;

    /**
     * La direcci&oacute;n IP desde la cual est&aacute; 
     * ingresando.
     */
    private String ipAddress;

    /**
     * Nombre completo del usuario.
     */
    private String nombreCompleto;

    /**
     * N&uacute;mero de empleado del usuario.
     */
    private int numEmpleado;

    /**
     * Contrase&ntilde;a del usuario.
     */
    private String password;

    /**
     * Lista de permisos de este usuario.
     */
    private List permisos;
    
    /**
     * Lista de permisos de este usuario con el perfil de default
     */
    private List permisosRestringido;

    /**
     * Puesto del usuario.
     */
    private String puesto;

    /**
     * Regi&oacute;n del usuario.
     */
    private int region;

    /**
     * Tel&eacute;fono del usuario.
     */
    private String telefono;
    
    /**
     * El perfil de default del usuario.
     */
    private String perfilDefault;

    /**
     * La lista de ambitos a los que pertenece el usuario
     */
    private List<Ambito> ambitos = new LinkedList<Ambito>();


    private Ambito ambitoElegido;
    
    
    public Usuario(){
    }
    
    /**
     * Parámetro del Usuario que indica si éste se encuentra firmado físicamente en el CAC en el que
     * declara estar o no.
     * true si esta firmado físicamente en el CAC
     * false si no esta firmado físicamente en el CAC
     */
    private boolean inCAC = false;
    
    /**
     * Método constructor para la clase Usuario, versión reducida.
     * 
     * @param nombre Valor para el nombre del usuario.
     * @author vib1f3d - Roberto Rojas Plata.
     */
    public Usuario(String nombre){
    	setNombreCompleto(nombre);
    }
    
    /**
     * @return true si el usuario tiene un solo ambito
     * y false si no tiene ninguno o tiene más de uno
     */
    public boolean tieneUnSoloAmbito() {
        return (getAmbitos().size() == 1);
    }

    /**
     * @return true si el usuario no tiene ningun ambito, false de otra manera
     */
    public boolean noTieneAmbito() {
        return (getAmbitos().size() == 0);
    }

    /**
     * @return
     */
    public int getCentro() {
        return centro;
    }

    /**
     * @return
     */
    public String getCveJefe() {
        return cveJefe;
    }

    /**
     * @return
     */
    public String getCveUsuario() {
        return cveUsuario;
    }

    /**
     * @return
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     * @return
     */
    public String getEMail() {
        return eMail;
    }

    /**
     * @return
     */
    public String getGerencia() {
        return gerencia;
    }

    /**
     * @return
     */
    public int getIdRol() {
        return idRol;
    }

    /**
     * @return
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * @return
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * @return
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * @return
     */
    public int getNumEmpleado() {
        return numEmpleado;
    }

    /**
     * @return
     */
    public String getPassword() {
        return password;
    }

    /**
     * @return
     */
    public List getPermisos() {
        return permisos;
    }

    /**
     * @return
     */
    public String getPuesto() {
        return puesto;
    }

    /**
     * @return
     */
    public int getRegion() {
        return region;
    }

    /**
     * @return
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * @param i
     */
    public void setCentro(int i) {
        centro = i;
    }

    /**
     * @param string
     */
    public void setCveJefe(String string) {
        cveJefe = string;
    }

    /**
     * @param string
     */
    public void setCveUsuario(String string) {
        cveUsuario = string;
    }

    /**
     * @param string
     */
    public void setDepartamento(String string) {
        departamento = string;
    }

    /**
     * @param string
     */
    public void setEMail(String string) {
        eMail = string;
    }

    /**
     * @param string
     */
    public void setGerencia(String string) {
        gerencia = string;
    }

    /**
     * @param i
     */
    public void setIdRol(int i) {
        idRol = i;
    }

    /**
     * @param i
     */
    public void setIdUsuario(int i) {
        idUsuario = i;
    }

    /**
     * @param string
     */
    public void setIpAddress(String string) {
        ipAddress = string;
    }

    /**
     * @param string
     */
    public void setNombreCompleto(String string) {
        nombreCompleto = string;
    }

    /**
     * @param i
     */
    public void setNumEmpleado(int i) {
        numEmpleado = i;
    }

    /**
     * @param string
     */
    public void setPassword(String string) {
        password = string;
    }

    /**
     * @param list
     */
    public void setPermisos(List list) {
        permisos = list;
    }

    /**
     * @param string
     */
    public void setPuesto(String string) {
        puesto = string;
    }

    /**
     * @param c
     */
    public void setRegion(char c) {
        region = c;
    }

    /**
     * @param string
     */
    public void setTelefono(String string) {
        telefono = string;
    }

    /**Este método permite obtener una descripción corta del usuario
     * que se coloca en la cabecera del menu.
     */
    public String getDescripcionHTML(OficinaDeVenta ofSup) {
        return "<SPAN class='UserInfo'>Usuario: "
            + getCveUsuario() + " - " + getNombreCompleto()
            + " </SPAN>&nbsp;&nbsp;<SPAN class='UserInfo'>Regi&oacute;n: "
            + ofSup.getRegion()
            + "</SPAN><br>";
    }

    /* (no Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
    /**
     * @param i
     */
    public void setRegion(String i) {
        region = Integer.parseInt(i.trim());
    }

    /**
     * @return la lista de objetos Ambito en los que el usuario tiene algun grupo
     */
    public List getAmbitos() {
        return ambitos;
    }

    /**
     * @param list agrega un ambito a la lista de ambitos del usuario
     */
    public void addAmbito(Ambito ambito) {
        ambitos.add(ambito);
    }

    /**
     * @param list establece la lista de ambitos del usuario
     */
    public void setAmbitos(List<Ambito> list) {
        ambitos = list;
    }
    
    /**
     * @return devuelve el primer ambito de la lista de ambitos, se usa cuando el
     * ambito solo tiene un ambito
     */
    public Ambito getFirstAmbito(){
        return (Ambito)getAmbitos().get(0); 
    }

    /**
     * @return el ambito elegido por el usuario
     */
    public Ambito getAmbitoElegido() {
        return ambitoElegido;
    }

    /**
     * @param ambito el ambito elegido por el usuario
     */
    public void setAmbitoElegido(Ambito ambito) {
        ambitoElegido = ambito;
    }

    /* (no Javadoc)
     * @see com.telcel.gsa.dscl.ecac.beans.Combable#getDescripcion()
     */
    public String getDescripcion() {
        return getNombreCompleto();
    }

    /* (no Javadoc)
     * @see com.telcel.gsa.dscl.ecac.beans.GenericCatalogBean#setClave(java.lang.String)
     */
    public void setClave(String string) {
        try {
            setIdUsuario(Integer.parseInt(string));
        } catch (NumberFormatException e) {
            LogManager.getLogger(Usuario.class).debug("error de formateo de la clave a numero",e);
        }
    }

    /* (no Javadoc)
     * @see com.telcel.gsa.dscl.ecac.beans.GenericCatalogBean#setDescripcion(java.lang.String)
     */
    public void setDescripcion(String string) {
        setNombreCompleto(string);
    }

    /* (no Javadoc)
     * @see com.telcel.gsa.dscl.ecac.beans.GenericCatalogBean#getClave()
     */
    public String getClave() {      
        return String.valueOf(getIdUsuario());
    }

     /**
     * @return Returns the permisosRestringido.
     */
    public List getPermisosRestringido() {
        return permisosRestringido;
    }
    /**
     * @param permisosRestringido The permisosRestringido to set.
     */
    public void setPermisosRestringido(List permisosRestringido) {
        this.permisosRestringido = permisosRestringido;
    }
    /**
     * @return Returns the perfilDefault.
     */
    public String getPerfilDefault() {
        return perfilDefault;
    }
    /**
     * @param perfilDefault The perfilDefault to set.
     */
    public void setPerfilDefault(String perfilDefault) {
        this.perfilDefault = perfilDefault;
    }
    
    /**
     * Método que evalúa si el Usuario se encuentra firmado desde una máquina dentro del
     * CAC en el cual eligió el ámbito.
     * @param ofna Bean con la Oficina de Ventas
     * @return true Sólo si se firmo desde una máquina dentro del CAC del ámbito elegido.
     */
    public void isUserInCAC(OficinaDeVenta ofna) {
        LogManager.getLogger(Usuario.class).debug("Entrando a isUserInCAC()");
        if (ofna != null && this.ipAddress != null) {
            StringTokenizer st = new StringTokenizer(this.ipAddress, ".");
            int count = 0;
            String segmentoFisico = "";
            int ultimoOcteto = 0;
            
            if (LogManager.getLogger(Usuario.class).isDebugEnabled()) {
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - ipAddress: " + this.ipAddress);
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - segmento: " + ofna.getSegmento());
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - rangoInicial: " + ofna.getRangoInicial());
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - rangoFinal: " + ofna.getRangoFinal());
            }
            
            // Aqui se hace la lógica para decidir si el Usuario esta firmado físicamente en el CAC o no.
            while (st.hasMoreTokens() && count < 3) {
                count++;
                segmentoFisico += count < 3 ? (st.nextToken() + ".") : st.nextToken();
            }
            ultimoOcteto = Integer.parseInt(st.nextToken());

            if (LogManager.getLogger(Usuario.class).isDebugEnabled()) {
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - segmentoFisico: " + segmentoFisico);
                LogManager.getLogger(Usuario.class).debug("isUserInCAC() - ultimoOcteto: " + ultimoOcteto);
            }
            
            SegmentodeRedVO sRed = new SegmentodeRedVO();
            sRed.setSegmento(ofna.getSegmento());
            sRed.setRangoInicial(Integer.valueOf(ofna.getRangoInicial()));
            sRed.setRangoFinal(Integer.valueOf(ofna.getRangoFinal()));
            
            /*ofna.getListaSegmentosRed().add(sRed);
            
            for (int i = 0; i < ofna.getListaSegmentosRed().size(); i++) {
                if (validaSegmento(segmentoFisico, ultimoOcteto, 
                        (SegmentodeRedVO) ofna.getListaSegmentosRed().get(i))) {
                    LogManager.getLogger(Usuario.class).debug("isUserInCAC() - Usuario.inCAC = true");
                    this.inCAC = true;
                    break;
                }
            }*/
            
            // XXX [Gabriel] MOCK de la Oficina de Ventas física, para
            // omitir las validaciones, comentar fuera de desarrollo!!!
//            if (Seguridad.isUserInRole(this, Seguridad.PA_ADMON_PERMISOS_GRUPOS) || 
//               (Seguridad.isUserInRoleRestringido(this, Seguridad.AC_ANULAR_VALIDACION_FISICA))) {
                LogManager.getLogger(Usuario.class).debug("Entre al mock de validacion fisica.");
                this.inCAC = true;
//            }
        }
        LogManager.getLogger(Usuario.class).debug("Saliendo de isUserInCAC(), con inCAC: " + this.inCAC);
    }
    /**
     * Valida si un segmento de red esta asignado a la oficina de ventas
     * @param segmentoFisico Segmento fisico del lugar donde esta el usuario
     * @param ultimoOcteto ultimo octeto de la direccion ip del usuario
     * @param sRed Objeto que encapsula el segmento a verificar
     */
    private boolean validaSegmento(String segmentoFisico, int ultimoOcteto, SegmentodeRedVO sRed) {
        if (segmentoFisico.equals(sRed.getSegmento()) &&
                ultimoOcteto >= sRed.getRangoInicial().intValue() &&
                ultimoOcteto <= sRed.getRangoFinal().intValue()) {
            LogManager.getLogger(Usuario.class).debug("validaSegmento() - es true");
            return true;
        }
        LogManager.getLogger(Usuario.class).debug("validaSegmento() - es false");
        return false;
    }

    /**
     * @return El valor del atributo inCAC.
     */
    public boolean isInCAC() {
        return inCAC;
    }
    /**
     * @param inCAC El valor del atributo inCAC a establecer.
     */
    public void setInCAC(boolean inCAC) {
        this.inCAC = inCAC;
    }

    /**
     * Método que obtiene los permisos del usuario.
     * @return Los permisos separados por coma.
     */
    public String getPermisosUsuario(){
		@SuppressWarnings("unused")
		Iterator it = getPermisos().iterator();
		return StringUtils.join(getPermisos().iterator(),',');
    }
}