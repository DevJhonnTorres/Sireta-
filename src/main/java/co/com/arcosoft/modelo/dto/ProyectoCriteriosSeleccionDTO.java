package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;


/**
*
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public class ProyectoCriteriosSeleccionDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(ProyectoCriteriosSeleccionDTO.class);
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long proyectoCriteriosId;
    private Long secuencia;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Long criterioSeleccionId_CriterioSeleccion;
    private Long proyectoId_Proyecto;
    private String nombreCriterio;
    

    public String getNombreCriterio() {
		return nombreCriterio;
	}

	public void setNombreCriterio(String nombreCriterio) {
		this.nombreCriterio = nombreCriterio;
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

    public Long getProyectoCriteriosId() {
        return proyectoCriteriosId;
    }

    public void setProyectoCriteriosId(Long proyectoCriteriosId) {
        this.proyectoCriteriosId = proyectoCriteriosId;
    }

    public Long getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(Long secuencia) {
        this.secuencia = secuencia;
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

    public Long getCriterioSeleccionId_CriterioSeleccion() {
        return criterioSeleccionId_CriterioSeleccion;
    }

    public void setCriterioSeleccionId_CriterioSeleccion(
        Long criterioSeleccionId_CriterioSeleccion) {
        this.criterioSeleccionId_CriterioSeleccion = criterioSeleccionId_CriterioSeleccion;
    }

    public Long getProyectoId_Proyecto() {
        return proyectoId_Proyecto;
    }

    public void setProyectoId_Proyecto(Long proyectoId_Proyecto) {
        this.proyectoId_Proyecto = proyectoId_Proyecto;
    }
}
