package com.telcel.gscrm.dicrm.sertec.vo;
import com.telcel.gscrm.dicrm.sertec.util.DateUtil;

import java.util.Date;

public class ReqResSertecWSVO extends CommandVO {
	
    private Integer tipoFolioSertec = null;
    private String ipServer = null;
    private String metodo = null;
    private Date fechaEjecucion = null;
    private String request = null;
    private String response = null;
    
    
    
    
	public ReqResSertecWSVO(Integer tipoFolioSertec, String ipServer, String metodo, Date fechaEjecucion,
			String request, String response) {
		this.tipoFolioSertec = tipoFolioSertec;
		this.ipServer = ipServer;
		this.metodo = metodo;
		this.fechaEjecucion = fechaEjecucion;
		this.request = request;
		this.response = response;
	}
	
	public ReqResSertecWSVO() {
    }
	
	public Integer getTipoFolioSertec() {
		return tipoFolioSertec;
	}
	public void setTipoFolioSertec(Integer tipoFolioSertec) {
		this.tipoFolioSertec = tipoFolioSertec;
	}
	public String getIpServer() {
		return ipServer;
	}
	public void setIpServer(String ipServer) {
		this.ipServer = ipServer;
	}
	public String getMetodo() {
		return metodo;
	}
	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}
	public Date getFechaEjecucion() {
		return fechaEjecucion;
	}
	public void setFechaEjecucion(Date fechaEjecucion) {
		this.fechaEjecucion = fechaEjecucion;
	}
	public String getRequest() {
		return request;
	}
	public void setRequest(String request) {
		this.request = request;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
    
}

