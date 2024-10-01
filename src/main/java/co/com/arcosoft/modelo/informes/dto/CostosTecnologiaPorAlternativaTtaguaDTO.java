package co.com.arcosoft.modelo.informes.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.*;

import java.util.Date;


/**
*
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public class CostosTecnologiaPorAlternativaTtaguaDTO implements Serializable {
	private BigInteger alternativaStaId;
	private String nombreAlternativa;
	private String tipoTecnologia;
	private String nombreRecurso;
	private BigDecimal valorTotalRecurso;
	
    private String clasificacion;

	public BigInteger getAlternativaStaId() {
		return alternativaStaId;
	}

	public void setAlternativaStaId(BigInteger alternativaStaId) {
		this.alternativaStaId = alternativaStaId;
	}

	public String getNombreAlternativa() {
		return nombreAlternativa;
	}

	public void setNombreAlternativa(String nombreAlternativa) {
		this.nombreAlternativa = nombreAlternativa;
	}

	public String getTipoTecnologia() {
		return tipoTecnologia;
	}

	public void setTipoTecnologia(String tipoTecnologia) {
		this.tipoTecnologia = tipoTecnologia;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public BigDecimal getValorTotalRecurso() {
		return valorTotalRecurso;
	}

	public void setValorTotalRecurso(BigDecimal valorTotalRecurso) {
		this.valorTotalRecurso = valorTotalRecurso;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
    
}
