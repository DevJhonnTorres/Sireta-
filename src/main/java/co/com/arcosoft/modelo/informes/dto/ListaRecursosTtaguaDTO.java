package co.com.arcosoft.modelo.informes.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.*;

import java.util.Date;


/**
*
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public class ListaRecursosTtaguaDTO implements Serializable {
 
    private String clasificacion;
    private String codigo;
    private Long compania;
    private String descFormula;
    private String descUnidadMedida;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String infoAdicional;
    private String infoAdicional2;
    private String nombre;
    private Long recursosTtaguaId;
    private Long usuarioDigitacion;
    private BigDecimal valorUnitario;
    private String  tipoRecurso; 
    private BigDecimal valorunisedeprimario;
    private BigDecimal valorunilaguna;
    private BigDecimal valoruniseptico;
    private BigDecimal valoruniuasb;
    private BigDecimal valorunisedisecunedario;
    private BigDecimal valorunilodos;
    private BigDecimal valorunibiodigestor;
    private BigDecimal valorunicolectores;
    private BigDecimal valorunifpercolador;
    private BigDecimal valorunianaerobios;
    private BigDecimal valorunihumedal;
    private BigDecimal valorunilagunafacultativabafles;
    

    
    
    
	public BigDecimal getValorunisedeprimario() {
		return valorunisedeprimario;
	}

	public void setValorunisedeprimario(BigDecimal valorunisedeprimario) {
		this.valorunisedeprimario = valorunisedeprimario;
	}

	public BigDecimal getValorunilaguna() {
		return valorunilaguna;
	}

	public void setValorunilaguna(BigDecimal valorunilaguna) {
		this.valorunilaguna = valorunilaguna;
	}

	public BigDecimal getValoruniseptico() {
		return valoruniseptico;
	}

	public void setValoruniseptico(BigDecimal valoruniseptico) {
		this.valoruniseptico = valoruniseptico;
	}

	public BigDecimal getValoruniuasb() {
		return valoruniuasb;
	}

	public void setValoruniuasb(BigDecimal valoruniuasb) {
		this.valoruniuasb = valoruniuasb;
	}

	public BigDecimal getValorunisedisecunedario() {
		return valorunisedisecunedario;
	}

	public void setValorunisedisecunedario(BigDecimal valorunisedisecunedario) {
		this.valorunisedisecunedario = valorunisedisecunedario;
	}

	public BigDecimal getValorunilodos() {
		return valorunilodos;
	}

	public void setValorunilodos(BigDecimal valorunilodos) {
		this.valorunilodos = valorunilodos;
	}

	public BigDecimal getValorunibiodigestor() {
		return valorunibiodigestor;
	}

	public void setValorunibiodigestor(BigDecimal valorunibiodigestor) {
		this.valorunibiodigestor = valorunibiodigestor;
	}

	public BigDecimal getValorunicolectores() {
		return valorunicolectores;
	}

	public void setValorunicolectores(BigDecimal valorunicolectores) {
		this.valorunicolectores = valorunicolectores;
	}

	public BigDecimal getValorunifpercolador() {
		return valorunifpercolador;
	}

	public void setValorunifpercolador(BigDecimal valorunifpercolador) {
		this.valorunifpercolador = valorunifpercolador;
	}

	public BigDecimal getValorunianaerobios() {
		return valorunianaerobios;
	}

	public void setValorunianaerobios(BigDecimal valorunianaerobios) {
		this.valorunianaerobios = valorunianaerobios;
	}

	public BigDecimal getValorunihumedal() {
		return valorunihumedal;
	}

	public void setValorunihumedal(BigDecimal valorunihumedal) {
		this.valorunihumedal = valorunihumedal;
	}

	public BigDecimal getValorunilagunafacultativabafles() {
		return valorunilagunafacultativabafles;
	}

	public void setValorunilagunafacultativabafles(BigDecimal valorunilagunafacultativabafles) {
		this.valorunilagunafacultativabafles = valorunilagunafacultativabafles;
	}

	public String getTipoRecurso() {
		return tipoRecurso;
	}

	public void setTipoRecurso(String tipoRecurso) {
		this.tipoRecurso = tipoRecurso;
	}

	public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public String getDescFormula() {
        return descFormula;
    }

    public void setDescFormula(String descFormula) {
        this.descFormula = descFormula;
    }

    public String getDescUnidadMedida() {
        return descUnidadMedida;
    }

    public void setDescUnidadMedida(String descUnidadMedida) {
        this.descUnidadMedida = descUnidadMedida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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

    public String getInfoAdicional() {
        return infoAdicional;
    }

    public void setInfoAdicional(String infoAdicional) {
        this.infoAdicional = infoAdicional;
    }

    public String getInfoAdicional2() {
        return infoAdicional2;
    }

    public void setInfoAdicional2(String infoAdicional2) {
        this.infoAdicional2 = infoAdicional2;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getRecursosTtaguaId() {
        return recursosTtaguaId;
    }

    public void setRecursosTtaguaId(Long recursosTtaguaId) {
        this.recursosTtaguaId = recursosTtaguaId;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }
}
