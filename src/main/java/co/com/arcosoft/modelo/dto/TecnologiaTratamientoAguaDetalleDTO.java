package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaColectores;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFiltroPercolador;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaLodosActivados;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediSecundario;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaTbiodigestor;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;

/**
 *
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
public class TecnologiaTratamientoAguaDetalleDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaDetalleDTO.class);
	private Double cantidad;
	private String descUnidadMedida;
	private String observacion;
	private Long tecnologiaTratamientoAguaDetalleId;
	private Double valorTotal;
	private Double valorUnitario;
	private Long recursosTtaguaId_RecursosTtagua;
	private Long tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
	private String nombreRecurso;
	private String clasificacion;
	private String codigoRecurso;
	private Long tecnologiaTratamientoAguaUASBCircu;
	private Long tecnologiaTratamientoAguaFacultativa;
	private Long tecnologiaTratamientoAguaSedimentador;
	private Long tecnologiaTratamientoAguaAnaerobios;

	private Long tecnologiaTratamientoAguaSediSecundarioId;
	private Long tecnologiaTratamientoAguaLodosActivadosId;
	private Long tecnologiaTratamientoAguaColectoresId;
	private Long tecnologiaTratamientoAguaFiltroPercoladorId;
	private Long TecnologiaTratamientoAguaTbiodigestorId;
	private String tipoRecurso;
	private String colorTipoCosto;
	
	 	private Double valorunisedeprimario;
	    private Double valorunilaguna;
	    private Double valoruniseptico;
	    private Double valoruniuasb;
	    private Double valorunisedisecunedario;
	    private Double valorunilodos;
	    private Double valorunibiodigestor;
	    private Double valorunicolectores;
	    private Double valorunifpercolador;
	    private Double valorunianaerobios;
	    private Double valorunihumedal;
	    private Double valorunilagunafacultativabafles;

	    
	    
	    
	    
	    
	    
	public Double getValorunisedeprimario() {
			return valorunisedeprimario;
		}

		public void setValorunisedeprimario(Double valorunisedeprimario) {
			this.valorunisedeprimario = valorunisedeprimario;
		}

		public Double getValorunilaguna() {
			return valorunilaguna;
		}

		public void setValorunilaguna(Double valorunilaguna) {
			this.valorunilaguna = valorunilaguna;
		}

		public Double getValoruniseptico() {
			return valoruniseptico;
		}

		public void setValoruniseptico(Double valoruniseptico) {
			this.valoruniseptico = valoruniseptico;
		}

		public Double getValoruniuasb() {
			return valoruniuasb;
		}

		public void setValoruniuasb(Double valoruniuasb) {
			this.valoruniuasb = valoruniuasb;
		}

		public Double getValorunisedisecunedario() {
			return valorunisedisecunedario;
		}

		public void setValorunisedisecunedario(Double valorunisedisecunedario) {
			this.valorunisedisecunedario = valorunisedisecunedario;
		}

		public Double getValorunilodos() {
			return valorunilodos;
		}

		public void setValorunilodos(Double valorunilodos) {
			this.valorunilodos = valorunilodos;
		}

		public Double getValorunibiodigestor() {
			return valorunibiodigestor;
		}

		public void setValorunibiodigestor(Double valorunibiodigestor) {
			this.valorunibiodigestor = valorunibiodigestor;
		}

		public Double getValorunicolectores() {
			return valorunicolectores;
		}

		public void setValorunicolectores(Double valorunicolectores) {
			this.valorunicolectores = valorunicolectores;
		}

		public Double getValorunifpercolador() {
			return valorunifpercolador;
		}

		public void setValorunifpercolador(Double valorunifpercolador) {
			this.valorunifpercolador = valorunifpercolador;
		}

		public Double getValorunianaerobios() {
			return valorunianaerobios;
		}

		public void setValorunianaerobios(Double valorunianaerobios) {
			this.valorunianaerobios = valorunianaerobios;
		}

		public Double getValorunihumedal() {
			return valorunihumedal;
		}

		public void setValorunihumedal(Double valorunihumedal) {
			this.valorunihumedal = valorunihumedal;
		}

		public Double getValorunilagunafacultativabafles() {
			return valorunilagunafacultativabafles;
		}

		public void setValorunilagunafacultativabafles(Double valorunilagunafacultativabafles) {
			this.valorunilagunafacultativabafles = valorunilagunafacultativabafles;
		}

	public String getColorTipoCosto() {
		return colorTipoCosto;
	}

	public void setColorTipoCosto(String colorTipoCosto) {
		this.colorTipoCosto = colorTipoCosto;
	}

	public String getTipoRecurso() {
		return tipoRecurso;
	}

	public void setTipoRecurso(String tipoRecurso) {
		this.tipoRecurso = tipoRecurso;
	}

	public Long getTecnologiaTratamientoAguaSediSecundarioId() {
		return tecnologiaTratamientoAguaSediSecundarioId;
	}

	public void setTecnologiaTratamientoAguaSediSecundarioId(Long tecnologiaTratamientoAguaSediSecundarioId) {
		this.tecnologiaTratamientoAguaSediSecundarioId = tecnologiaTratamientoAguaSediSecundarioId;
	}

	public Long getTecnologiaTratamientoAguaLodosActivadosId() {
		return tecnologiaTratamientoAguaLodosActivadosId;
	}

	public void setTecnologiaTratamientoAguaLodosActivadosId(Long tecnologiaTratamientoAguaLodosActivadosId) {
		this.tecnologiaTratamientoAguaLodosActivadosId = tecnologiaTratamientoAguaLodosActivadosId;
	}

	public Long getTecnologiaTratamientoAguaColectoresId() {
		return tecnologiaTratamientoAguaColectoresId;
	}

	public void setTecnologiaTratamientoAguaColectoresId(Long tecnologiaTratamientoAguaColectoresId) {
		this.tecnologiaTratamientoAguaColectoresId = tecnologiaTratamientoAguaColectoresId;
	}

	public Long getTecnologiaTratamientoAguaFiltroPercoladorId() {
		return tecnologiaTratamientoAguaFiltroPercoladorId;
	}

	public void setTecnologiaTratamientoAguaFiltroPercoladorId(Long tecnologiaTratamientoAguaFiltroPercoladorId) {
		this.tecnologiaTratamientoAguaFiltroPercoladorId = tecnologiaTratamientoAguaFiltroPercoladorId;
	}

	public Long getTecnologiaTratamientoAguaTbiodigestorId() {
		return TecnologiaTratamientoAguaTbiodigestorId;
	}

	public void setTecnologiaTratamientoAguaTbiodigestorId(Long tecnologiaTratamientoAguaTbiodigestorId) {
		TecnologiaTratamientoAguaTbiodigestorId = tecnologiaTratamientoAguaTbiodigestorId;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public Double getCantidad() {
		return cantidad;
	}

	public void setCantidad(Double cantidad) {
		this.cantidad = cantidad;
	}

	public String getDescUnidadMedida() {
		return descUnidadMedida;
	}

	public void setDescUnidadMedida(String descUnidadMedida) {
		this.descUnidadMedida = descUnidadMedida;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Long getTecnologiaTratamientoAguaDetalleId() {
		return tecnologiaTratamientoAguaDetalleId;
	}

	public void setTecnologiaTratamientoAguaDetalleId(Long tecnologiaTratamientoAguaDetalleId) {
		this.tecnologiaTratamientoAguaDetalleId = tecnologiaTratamientoAguaDetalleId;
	}

	public Double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public Double getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(Double valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public Long getRecursosTtaguaId_RecursosTtagua() {
		return recursosTtaguaId_RecursosTtagua;
	}

	public void setRecursosTtaguaId_RecursosTtagua(Long recursosTtaguaId_RecursosTtagua) {
		this.recursosTtaguaId_RecursosTtagua = recursosTtaguaId_RecursosTtagua;
	}

	public Long getTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua() {
		return tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
	}

	public void setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
			Long tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua) {
		this.tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua = tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
	}

	public String getCodigoRecurso() {
		return codigoRecurso;
	}

	public void setCodigoRecurso(String codigoRecurso) {
		this.codigoRecurso = codigoRecurso;
	}

	public Long getTecnologiaTratamientoAguaUASBCircu() {
		return tecnologiaTratamientoAguaUASBCircu;
	}

	public void setTecnologiaTratamientoAguaUASBCircu(Long tecnologiaTratamientoAguaUASBCircu) {
		this.tecnologiaTratamientoAguaUASBCircu = tecnologiaTratamientoAguaUASBCircu;
	}

	public Long getTecnologiaTratamientoAguaFacultativa() {
		return tecnologiaTratamientoAguaFacultativa;
	}

	public void setTecnologiaTratamientoAguaFacultativa(Long tecnologiaTratamientoAguaFacultativa) {
		this.tecnologiaTratamientoAguaFacultativa = tecnologiaTratamientoAguaFacultativa;
	}

	public Long getTecnologiaTratamientoAguaSedimentador() {
		return tecnologiaTratamientoAguaSedimentador;
	}

	public void setTecnologiaTratamientoAguaSedimentador(Long tecnologiaTratamientoAguaSedimentador) {
		this.tecnologiaTratamientoAguaSedimentador = tecnologiaTratamientoAguaSedimentador;
	}

	public Long getTecnologiaTratamientoAguaAnaerobios() {
		return tecnologiaTratamientoAguaAnaerobios;
	}

	public void setTecnologiaTratamientoAguaAnaerobios(Long tecnologiaTratamientoAguaAnaerobios) {
		this.tecnologiaTratamientoAguaAnaerobios = tecnologiaTratamientoAguaAnaerobios;
	}
}
