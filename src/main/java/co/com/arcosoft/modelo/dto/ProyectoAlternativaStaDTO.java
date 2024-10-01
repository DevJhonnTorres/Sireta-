package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.com.arcosoft.modelo.AlternativaSta;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;


/**
* @author Zathura Code Generator http://zathuracode.org
* www.zathuracode.org
*
*/
public class ProyectoAlternativaStaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(ProyectoAlternativaStaDTO.class);
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long proyectoAlternativaStaId;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Long alternativaStaId_AlternativaSta;
    private Long proyectoId_Proyecto;
    private String nombreAlternativaSta;
    private Long secuencia;
    
    
    
    

    
    
    public Long getSecuencia() {
		return secuencia;
	}

	public void setSecuencia(Long secuencia) {
		this.secuencia = secuencia;
	}

	public Long getAlternativaStaId_AlternativaSta() {
		return alternativaStaId_AlternativaSta;
	}

	public void setAlternativaStaId_AlternativaSta(Long alternativaStaId_AlternativaSta) {
		this.alternativaStaId_AlternativaSta = alternativaStaId_AlternativaSta;
	}

	public String getNombreAlternativaSta() {
		return nombreAlternativaSta;
	}

	public void setNombreAlternativaSta(String nombreAlternativaSta) {
		this.nombreAlternativaSta = nombreAlternativaSta;
	}


	public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public Long getProyectoAlternativaStaId() {
        return proyectoAlternativaStaId;
    }

    public void setProyectoAlternativaStaId(Long proyectoAlternativaStaId) {
        this.proyectoAlternativaStaId = proyectoAlternativaStaId;
    }

    public Long getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(Long usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(Long usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

   

    public Long getProyectoId_Proyecto() {
        return proyectoId_Proyecto;
    }

    public void setProyectoId_Proyecto(Long proyectoId_Proyecto) {
        this.proyectoId_Proyecto = proyectoId_Proyecto;
    }
}
