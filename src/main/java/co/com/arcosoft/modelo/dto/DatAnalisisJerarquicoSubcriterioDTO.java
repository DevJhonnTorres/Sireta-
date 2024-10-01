package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;


/**
* @author Zathura Code Generator http://zathuracode.org
* www.zathuracode.org
*
*/
public class DatAnalisisJerarquicoSubcriterioDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisJerarquicoSubcriterioDTO.class);
    private Long compania;
    private Long datAnalisisJerarquicoSubcriterioId;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double mtzNormalizada1;
    private Double mtzNormalizada10;
    private Double mtzNormalizada11;
    private Double mtzNormalizada12;
    private Double mtzNormalizada13;
    private Double mtzNormalizada14;
    private Double mtzNormalizada15;
    private Double mtzNormalizada16;
    private Double mtzNormalizada17;
    private Double mtzNormalizada18;
    private Double mtzNormalizada19;
    private Double mtzNormalizada2;
    private Double mtzNormalizada20;
    private Double mtzNormalizada3;
    private Double mtzNormalizada4;
    private Double mtzNormalizada5;
    private Double mtzNormalizada6;
    private Double mtzNormalizada7;
    private Double mtzNormalizada8;
    private Double mtzNormalizada9;
    private Double relacionConsistencia;
    private Long usuarioDigitacion;
    private Double alternativa1;
    private Double alternativa10;
    private Double alternativa11;
    private Double alternativa12;
    private Double alternativa13;
    private Double alternativa14;
    private Double alternativa15;
    private Double alternativa16;
    private Double alternativa17;
    private Double alternativa18;
    private Double alternativa19;
    private Double alternativa2;
    private Double alternativa20;
    private Double alternativa3;
    private Double alternativa4;
    private Double alternativa5;
    private Double alternativa6;
    private Double alternativa7;
    private Double alternativa8;
    private Double alternativa9;
    private Double vectorPromedio;
    private Long alternativaStaId_AlternativaSta;
    private Long criterioSeleccionId_CriterioSeleccion;
    private Long proyectoId_Proyecto;
    private Long subCriterioSeleccionId_SubCriterioSeleccion;

    private String color;
    
    private String nomAlternativa;
    private String nomCriterio;
    private String nomSubCriterio;
    private Long secuencia;
    private String modificarValores;
    private String tipoValor;
    
    private String colorAlternativa;
    private String colorMatriz;
    private String colorValorPromedio;
    private String colorVariable;

    
    
    
    
    
    
    
    public String getColorAlternativa() {
		return colorAlternativa;
	}

	public String getColorMatriz() {
		return colorMatriz;
	}

	public String getColorValorPromedio() {
		return colorValorPromedio;
	}

	public String getColorVariable() {
		return colorVariable;
	}

	public void setColorAlternativa(String colorAlternativa) {
		this.colorAlternativa = colorAlternativa;
	}

	public void setColorMatriz(String colorMatriz) {
		this.colorMatriz = colorMatriz;
	}

	public void setColorValorPromedio(String colorValorPromedio) {
		this.colorValorPromedio = colorValorPromedio;
	}

	public void setColorVariable(String colorVariable) {
		this.colorVariable = colorVariable;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public String getModificarValores() {
		return modificarValores;
	}

	public void setModificarValores(String modificarValores) {
		this.modificarValores = modificarValores;
	}

	public Long getSecuencia() {
		return secuencia;
	}

	public void setSecuencia(Long secuencia) {
		this.secuencia = secuencia;
	}

	public String getNomAlternativa() {
		return nomAlternativa;
	}

	public String getNomCriterio() {
		return nomCriterio;
	}

	public String getNomSubCriterio() {
		return nomSubCriterio;
	}

	public void setNomAlternativa(String nomAlternativa) {
		this.nomAlternativa = nomAlternativa;
	}

	public void setNomCriterio(String nomCriterio) {
		this.nomCriterio = nomCriterio;
	}

	public void setNomSubCriterio(String nomSubCriterio) {
		this.nomSubCriterio = nomSubCriterio;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public Long getDatAnalisisJerarquicoSubcriterioId() {
        return datAnalisisJerarquicoSubcriterioId;
    }

    public void setDatAnalisisJerarquicoSubcriterioId(
        Long datAnalisisJerarquicoSubcriterioId) {
        this.datAnalisisJerarquicoSubcriterioId = datAnalisisJerarquicoSubcriterioId;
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

    public Double getMtzNormalizada1() {
        return mtzNormalizada1;
    }

    public void setMtzNormalizada1(Double mtzNormalizada1) {
        this.mtzNormalizada1 = mtzNormalizada1;
    }

    public Double getMtzNormalizada10() {
        return mtzNormalizada10;
    }

    public void setMtzNormalizada10(Double mtzNormalizada10) {
        this.mtzNormalizada10 = mtzNormalizada10;
    }

    public Double getMtzNormalizada11() {
        return mtzNormalizada11;
    }

    public void setMtzNormalizada11(Double mtzNormalizada11) {
        this.mtzNormalizada11 = mtzNormalizada11;
    }

    public Double getMtzNormalizada12() {
        return mtzNormalizada12;
    }

    public void setMtzNormalizada12(Double mtzNormalizada12) {
        this.mtzNormalizada12 = mtzNormalizada12;
    }

    public Double getMtzNormalizada13() {
        return mtzNormalizada13;
    }

    public void setMtzNormalizada13(Double mtzNormalizada13) {
        this.mtzNormalizada13 = mtzNormalizada13;
    }

    public Double getMtzNormalizada14() {
        return mtzNormalizada14;
    }

    public void setMtzNormalizada14(Double mtzNormalizada14) {
        this.mtzNormalizada14 = mtzNormalizada14;
    }

    public Double getMtzNormalizada15() {
        return mtzNormalizada15;
    }

    public void setMtzNormalizada15(Double mtzNormalizada15) {
        this.mtzNormalizada15 = mtzNormalizada15;
    }

    public Double getMtzNormalizada16() {
        return mtzNormalizada16;
    }

    public void setMtzNormalizada16(Double mtzNormalizada16) {
        this.mtzNormalizada16 = mtzNormalizada16;
    }

    public Double getMtzNormalizada17() {
        return mtzNormalizada17;
    }

    public void setMtzNormalizada17(Double mtzNormalizada17) {
        this.mtzNormalizada17 = mtzNormalizada17;
    }

    public Double getMtzNormalizada18() {
        return mtzNormalizada18;
    }

    public void setMtzNormalizada18(Double mtzNormalizada18) {
        this.mtzNormalizada18 = mtzNormalizada18;
    }

    public Double getMtzNormalizada19() {
        return mtzNormalizada19;
    }

    public void setMtzNormalizada19(Double mtzNormalizada19) {
        this.mtzNormalizada19 = mtzNormalizada19;
    }

    public Double getMtzNormalizada2() {
        return mtzNormalizada2;
    }

    public void setMtzNormalizada2(Double mtzNormalizada2) {
        this.mtzNormalizada2 = mtzNormalizada2;
    }

    public Double getMtzNormalizada20() {
        return mtzNormalizada20;
    }

    public void setMtzNormalizada20(Double mtzNormalizada20) {
        this.mtzNormalizada20 = mtzNormalizada20;
    }

    public Double getMtzNormalizada3() {
        return mtzNormalizada3;
    }

    public void setMtzNormalizada3(Double mtzNormalizada3) {
        this.mtzNormalizada3 = mtzNormalizada3;
    }

    public Double getMtzNormalizada4() {
        return mtzNormalizada4;
    }

    public void setMtzNormalizada4(Double mtzNormalizada4) {
        this.mtzNormalizada4 = mtzNormalizada4;
    }

    public Double getMtzNormalizada5() {
        return mtzNormalizada5;
    }

    public void setMtzNormalizada5(Double mtzNormalizada5) {
        this.mtzNormalizada5 = mtzNormalizada5;
    }

    public Double getMtzNormalizada6() {
        return mtzNormalizada6;
    }

    public void setMtzNormalizada6(Double mtzNormalizada6) {
        this.mtzNormalizada6 = mtzNormalizada6;
    }

    public Double getMtzNormalizada7() {
        return mtzNormalizada7;
    }

    public void setMtzNormalizada7(Double mtzNormalizada7) {
        this.mtzNormalizada7 = mtzNormalizada7;
    }

    public Double getMtzNormalizada8() {
        return mtzNormalizada8;
    }

    public void setMtzNormalizada8(Double mtzNormalizada8) {
        this.mtzNormalizada8 = mtzNormalizada8;
    }

    public Double getMtzNormalizada9() {
        return mtzNormalizada9;
    }

    public void setMtzNormalizada9(Double mtzNormalizada9) {
        this.mtzNormalizada9 = mtzNormalizada9;
    }

    public Double getRelacionConsistencia() {
        return relacionConsistencia;
    }

    public void setRelacionConsistencia(Double relacionConsistencia) {
        this.relacionConsistencia = relacionConsistencia;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

    public Double getAlternativa1() {
        return alternativa1;
    }

    public void setAlternativa1(Double alternativa1) {
        this.alternativa1 = alternativa1;
    }

    public Double getAlternativa10() {
        return alternativa10;
    }

    public void setAlternativa10(Double alternativa10) {
        this.alternativa10 = alternativa10;
    }

    public Double getAlternativa11() {
        return alternativa11;
    }

    public void setAlternativa11(Double alternativa11) {
        this.alternativa11 = alternativa11;
    }

    public Double getAlternativa12() {
        return alternativa12;
    }

    public void setAlternativa12(Double alternativa12) {
        this.alternativa12 = alternativa12;
    }

    public Double getAlternativa13() {
        return alternativa13;
    }

    public void setAlternativa13(Double alternativa13) {
        this.alternativa13 = alternativa13;
    }

    public Double getAlternativa14() {
        return alternativa14;
    }

    public void setAlternativa14(Double alternativa14) {
        this.alternativa14 = alternativa14;
    }

    public Double getAlternativa15() {
        return alternativa15;
    }

    public void setAlternativa15(Double alternativa15) {
        this.alternativa15 = alternativa15;
    }

    public Double getAlternativa16() {
        return alternativa16;
    }

    public void setAlternativa16(Double alternativa16) {
        this.alternativa16 = alternativa16;
    }

    public Double getAlternativa17() {
        return alternativa17;
    }

    public void setAlternativa17(Double alternativa17) {
        this.alternativa17 = alternativa17;
    }

    public Double getAlternativa18() {
        return alternativa18;
    }

    public void setAlternativa18(Double alternativa18) {
        this.alternativa18 = alternativa18;
    }

    public Double getAlternativa19() {
        return alternativa19;
    }

    public void setAlternativa19(Double alternativa19) {
        this.alternativa19 = alternativa19;
    }

    public Double getAlternativa2() {
        return alternativa2;
    }

    public void setAlternativa2(Double alternativa2) {
        this.alternativa2 = alternativa2;
    }

    public Double getAlternativa20() {
        return alternativa20;
    }

    public void setAlternativa20(Double alternativa20) {
        this.alternativa20 = alternativa20;
    }

    public Double getAlternativa3() {
        return alternativa3;
    }

    public void setAlternativa3(Double alternativa3) {
        this.alternativa3 = alternativa3;
    }

    public Double getAlternativa4() {
        return alternativa4;
    }

    public void setAlternativa4(Double alternativa4) {
        this.alternativa4 = alternativa4;
    }

    public Double getAlternativa5() {
        return alternativa5;
    }

    public void setAlternativa5(Double alternativa5) {
        this.alternativa5 = alternativa5;
    }

    public Double getAlternativa6() {
        return alternativa6;
    }

    public void setAlternativa6(Double alternativa6) {
        this.alternativa6 = alternativa6;
    }

    public Double getAlternativa7() {
        return alternativa7;
    }

    public void setAlternativa7(Double alternativa7) {
        this.alternativa7 = alternativa7;
    }

    public Double getAlternativa8() {
        return alternativa8;
    }

    public void setAlternativa8(Double alternativa8) {
        this.alternativa8 = alternativa8;
    }

    public Double getAlternativa9() {
        return alternativa9;
    }

    public void setAlternativa9(Double alternativa9) {
        this.alternativa9 = alternativa9;
    }

    public Double getVectorPromedio() {
        return vectorPromedio;
    }

    public void setVectorPromedio(Double vectorPromedio) {
        this.vectorPromedio = vectorPromedio;
    }

    public Long getAlternativaStaId_AlternativaSta() {
        return alternativaStaId_AlternativaSta;
    }

    public void setAlternativaStaId_AlternativaSta(
        Long alternativaStaId_AlternativaSta) {
        this.alternativaStaId_AlternativaSta = alternativaStaId_AlternativaSta;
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

    public Long getSubCriterioSeleccionId_SubCriterioSeleccion() {
        return subCriterioSeleccionId_SubCriterioSeleccion;
    }

    public void setSubCriterioSeleccionId_SubCriterioSeleccion(
        Long subCriterioSeleccionId_SubCriterioSeleccion) {
        this.subCriterioSeleccionId_SubCriterioSeleccion = subCriterioSeleccionId_SubCriterioSeleccion;
    }
}
