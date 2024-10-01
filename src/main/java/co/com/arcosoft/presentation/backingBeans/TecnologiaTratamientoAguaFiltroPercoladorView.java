package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFiltroPercoladorDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;

import org.primefaces.event.RowEditEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;


/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class TecnologiaTratamientoAguaFiltroPercoladorView
    implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaFiltroPercoladorView.class);
    private InputText txtAlternativaStaId;
    private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
    private InputText txtApdcDbo5PercapitaKghabdia;
    private InputText txtApdcDqoPercapitaKghabdia;
    private InputText txtApdcEcoliPercapitaUfchabdia;
    private InputText txtApdcHuevosHelmintosPercapitaHuevosl;
    private InputText txtApdcNitrogenoTotalPercapitaKghabdia;
    private InputText txtApdcSstPercapitaKghabdia;
    private InputText txtApdcSulfatosPercapitaKghabdia;
    private InputText txtCalculoAreaFinal;
    private InputText txtCaudalMaximoDiario;
    private InputText txtCaudalMaximoHorario;
    private InputText txtCaudalMaximoMensual;
    private InputText txtCcddDbo5AfluenteKgdia;
    private InputText txtCcddDqoAfluenteKgdia;
    private InputText txtCcddSstAfluenteKgdia;
    private InputText txtCcddTaTemperaturaAmbienteoc;
    private InputText txtCcddTitemperaturaAfluenteoc;
    private InputText txtCdaColiformesFecalesUfc100ml;
    private InputText txtCdaDbomgl;
    private InputText txtCdaDqomlg;
    private InputText txtCdaEcoliUfc100Ml;
    private InputText txtCdaHuevosDeHelmintosHuevoslitro;
    private InputText txtCdaNitrogenoTotalmgl;
    private InputText txtCdaPh;
    private InputText txtCdaSstmgl;
    private InputText txtCdaSulfatosmgl;
    private InputText txtCdaTemperatura;
    private InputText txtCompania;
    private InputText txtDdAniocenso;
    private InputText txtDdAreaComercial;
    private InputText txtDdAreaIndustrial;
    private InputText txtDdAreaInfiltracionHas;
    private InputText txtDdAreaInstitucionales;
    private InputText txtDdCaudalDeAguasResidualesComerciales;
    private InputText txtDdCaudalDeAguasResidualesDomesticas;
    private InputText txtDdCaudalDeAguasResidualesIndustriales;
    private InputText txtDdCaudalDeAguasResidualesInstitucionales;
    private InputText txtDdCaudalDeInfiltracionLs;
    private InputText txtDdCaudalTotalDeAguasResiduales;
    private InputText txtDdCenso2018;
    private InputText txtDdCoberturaDeAlcantarillado;
    private InputText txtDdDotacionNeta;
    private InputText txtDdFactorDeRetorno;
    private InputText txtDdFactorProduccionDeAguasResidualesComerciales;
    private InputText txtDdFactorProduccionDeAguasResidualesIndustriales;
    private InputText txtDdFactorProduccionDeAguasResidualesInstitucionales;
    private InputText txtDdInfiltracionLshas;
    private InputText txtDdMunicipio;
    private InputText txtDdNumeroDeHabitantesPorVivienda;
    private InputText txtDdNumeroDeUsuarios;
    private InputText txtDdPeriodoDeDisenio;
    private InputText txtDdPlanta;
    private InputText txtDdPoblacionActual;
    private InputText txtDdPoblacionEsperada;
    private InputText txtDdQmedioLs;
    private InputText txtDdTasaGeometrica;
    private InputText txtDdcCaudalDeCadaReactor;
    private InputText txtDdcCaudalDeDiseniols;
    private InputText txtDdcCaudalMaximols;
    private InputText txtDdcCaudalMediols;
    private InputText txtDdcDboMgl;
    private InputText txtDdcDqoMgl;
    private InputText txtDdcNumeroDeUnidades;
    private InputText txtDdcSstMgl;
    private InputText txtDistanciaLinderosParaarea;
    private InputText txtEstado;
    private InputText txtFmd;
    private InputText txtFmdCalcu;
    private InputText txtFmh;
    private InputText txtFmhCalcu;
    private InputText txtFmm;
    private InputText txtFmmCalcu;
    private InputText txtFpercoladorAlturaFalsoFondo;
    private InputText txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
    private InputText txtFpercoladorCargaHidraulicaAplicadaLM2Min;
    private InputText txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
    private InputText txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
    private InputText txtFpercoladorCaudalPorUnidadDeTratamiento;
    private InputText txtFpercoladorColiformesFecalesUfc100Ml;
    private InputText txtFpercoladorDbo5AfluenteKgDia;
    private InputText txtFpercoladorDbo5EfluenteMgL;
    private InputText txtFpercoladorDboMgL;
    private InputText txtFpercoladorDiametroM;
    private InputText txtFpercoladorDimensionAlturaUtilM;
    private InputText txtFpercoladorDqoAfluenteKgDia;
    private InputText txtFpercoladorDqoMgL;
    private InputText txtFpercoladorEColiUfc100Ml;
    private InputText txtFpercoladorEspesorDeLosaIntermediaM;
    private InputText txtFpercoladorEspesorDeLosaM;
    private InputText txtFpercoladorEspesorDeMurosM;
    private InputText txtFpercoladorFactorDeRecirculacion;
    private InputText txtFpercoladorFiltroAlturaDeExcavacionM;
    private InputText txtFpercoladorFiltroAlturaDeLechoM;
    private InputText txtFpercoladorFiltroAlturaTotalM;
    private InputText txtFpercoladorFiltroDiametroM;
    private InputText txtFpercoladorHuevosDeHelmintosHuevosLitro;
    private InputText txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
    private InputText txtFpercoladorKATemperaturaDeDiseno;
    private InputText txtFpercoladorNitogenoTotalMgL;
    private InputText txtFpercoladorNumeroDeUnidades;
    private InputText txtFpercoladorPorcRemocionReqFiltroPercolador;
    private InputText txtFpercoladorProduccionDeLodosKgDia;
    private InputText txtFpercoladorProfundidad;
    private InputText txtFpercoladorQLS;
    private InputText txtFpercoladorSstAfluenteKgDia;
    private InputText txtFpercoladorSstMgL;
    private InputText txtFpercoladorSulfatosMgL;
    private InputText txtFpercoladorTemperaturaC;
    private InputText txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
    private InputText txtPorcenAdministracion;
    private InputText txtPorcenImprevistos;
    private InputText txtPorcenIvaSobreUtilidad;
    private InputText txtPorcenUtilidad;
    private InputText txtSubtotalCostoOcv;
    private InputText txtSubtotalCostoOcvAdministracion;
    private InputText txtSubtotalCostoOcvImprevistos;
    private InputText txtSubtotalCostoOcvIvaEquipos;
    private InputText txtSubtotalCostoOcvIvaSobreUtilidad;
    private InputText txtSubtotalCostoOcvUtilidad;
    private InputText txtSubtotalRecursos;
    private InputText txtTipoTecnologia;
    private InputText txtTotalCostoOcvPrimerAnio;
    private InputText txtTotalCostoOcvPrimerProyectado;
    private InputText txtUsuarioDigitacion;
    private InputText txtTecnologiaTratamientoAguaId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<TecnologiaTratamientoAguaFiltroPercoladorDTO> data;
    private TecnologiaTratamientoAguaFiltroPercoladorDTO selectedTecnologiaTratamientoAguaFiltroPercolador;
    private TecnologiaTratamientoAguaFiltroPercolador entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaFiltroPercoladorView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaFiltroPercoladorDTO tecnologiaTratamientoAguaFiltroPercoladorDTO =
                (TecnologiaTratamientoAguaFiltroPercoladorDTO) e.getObject();

            if (txtAlternativaStaId == null) {
                txtAlternativaStaId = new InputText();
            }

            txtAlternativaStaId.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getAlternativaStaId());

            if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
                txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
            }

            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcColiformesFecalesPercapitaUfchabdia());

            if (txtApdcDbo5PercapitaKghabdia == null) {
                txtApdcDbo5PercapitaKghabdia = new InputText();
            }

            txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcDbo5PercapitaKghabdia());

            if (txtApdcDqoPercapitaKghabdia == null) {
                txtApdcDqoPercapitaKghabdia = new InputText();
            }

            txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcDqoPercapitaKghabdia());

            if (txtApdcEcoliPercapitaUfchabdia == null) {
                txtApdcEcoliPercapitaUfchabdia = new InputText();
            }

            txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcEcoliPercapitaUfchabdia());

            if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
                txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
            }

            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcHuevosHelmintosPercapitaHuevosl());

            if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
                txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
            }

            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcNitrogenoTotalPercapitaKghabdia());

            if (txtApdcSstPercapitaKghabdia == null) {
                txtApdcSstPercapitaKghabdia = new InputText();
            }

            txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcSstPercapitaKghabdia());

            if (txtApdcSulfatosPercapitaKghabdia == null) {
                txtApdcSulfatosPercapitaKghabdia = new InputText();
            }

            txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getApdcSulfatosPercapitaKghabdia());

            if (txtCalculoAreaFinal == null) {
                txtCalculoAreaFinal = new InputText();
            }

            txtCalculoAreaFinal.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCalculoAreaFinal());

            if (txtCaudalMaximoDiario == null) {
                txtCaudalMaximoDiario = new InputText();
            }

            txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCaudalMaximoDiario());

            if (txtCaudalMaximoHorario == null) {
                txtCaudalMaximoHorario = new InputText();
            }

            txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCaudalMaximoHorario());

            if (txtCaudalMaximoMensual == null) {
                txtCaudalMaximoMensual = new InputText();
            }

            txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCaudalMaximoMensual());

            if (txtCcddDbo5AfluenteKgdia == null) {
                txtCcddDbo5AfluenteKgdia = new InputText();
            }

            txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCcddDbo5AfluenteKgdia());

            if (txtCcddDqoAfluenteKgdia == null) {
                txtCcddDqoAfluenteKgdia = new InputText();
            }

            txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCcddDqoAfluenteKgdia());

            if (txtCcddSstAfluenteKgdia == null) {
                txtCcddSstAfluenteKgdia = new InputText();
            }

            txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCcddSstAfluenteKgdia());

            if (txtCcddTaTemperaturaAmbienteoc == null) {
                txtCcddTaTemperaturaAmbienteoc = new InputText();
            }

            txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCcddTaTemperaturaAmbienteoc());

            if (txtCcddTitemperaturaAfluenteoc == null) {
                txtCcddTitemperaturaAfluenteoc = new InputText();
            }

            txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCcddTitemperaturaAfluenteoc());

            if (txtCdaColiformesFecalesUfc100ml == null) {
                txtCdaColiformesFecalesUfc100ml = new InputText();
            }

            txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaColiformesFecalesUfc100ml());

            if (txtCdaDbomgl == null) {
                txtCdaDbomgl = new InputText();
            }

            txtCdaDbomgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaDbomgl());

            if (txtCdaDqomlg == null) {
                txtCdaDqomlg = new InputText();
            }

            txtCdaDqomlg.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaDqomlg());

            if (txtCdaEcoliUfc100Ml == null) {
                txtCdaEcoliUfc100Ml = new InputText();
            }

            txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaEcoliUfc100Ml());

            if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
                txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
            }

            txtCdaHuevosDeHelmintosHuevoslitro.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaHuevosDeHelmintosHuevoslitro());

            if (txtCdaNitrogenoTotalmgl == null) {
                txtCdaNitrogenoTotalmgl = new InputText();
            }

            txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaNitrogenoTotalmgl());

            if (txtCdaPh == null) {
                txtCdaPh = new InputText();
            }

            txtCdaPh.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaPh());

            if (txtCdaSstmgl == null) {
                txtCdaSstmgl = new InputText();
            }

            txtCdaSstmgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaSstmgl());

            if (txtCdaSulfatosmgl == null) {
                txtCdaSulfatosmgl = new InputText();
            }

            txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaSulfatosmgl());

            if (txtCdaTemperatura == null) {
                txtCdaTemperatura = new InputText();
            }

            txtCdaTemperatura.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCdaTemperatura());

            if (txtCompania == null) {
                txtCompania = new InputText();
            }

            txtCompania.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getCompania());

            if (txtDdAniocenso == null) {
                txtDdAniocenso = new InputText();
            }

            txtDdAniocenso.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdAniocenso());

            if (txtDdAreaComercial == null) {
                txtDdAreaComercial = new InputText();
            }

            txtDdAreaComercial.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdAreaComercial());

            if (txtDdAreaIndustrial == null) {
                txtDdAreaIndustrial = new InputText();
            }

            txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdAreaIndustrial());

            if (txtDdAreaInfiltracionHas == null) {
                txtDdAreaInfiltracionHas = new InputText();
            }

            txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdAreaInfiltracionHas());

            if (txtDdAreaInstitucionales == null) {
                txtDdAreaInstitucionales = new InputText();
            }

            txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdAreaInstitucionales());

            if (txtDdCaudalDeAguasResidualesComerciales == null) {
                txtDdCaudalDeAguasResidualesComerciales = new InputText();
            }

            txtDdCaudalDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalDeAguasResidualesComerciales());

            if (txtDdCaudalDeAguasResidualesDomesticas == null) {
                txtDdCaudalDeAguasResidualesDomesticas = new InputText();
            }

            txtDdCaudalDeAguasResidualesDomesticas.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalDeAguasResidualesDomesticas());

            if (txtDdCaudalDeAguasResidualesIndustriales == null) {
                txtDdCaudalDeAguasResidualesIndustriales = new InputText();
            }

            txtDdCaudalDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalDeAguasResidualesIndustriales());

            if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
                txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdCaudalDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalDeAguasResidualesInstitucionales());

            if (txtDdCaudalDeInfiltracionLs == null) {
                txtDdCaudalDeInfiltracionLs = new InputText();
            }

            txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalDeInfiltracionLs());

            if (txtDdCaudalTotalDeAguasResiduales == null) {
                txtDdCaudalTotalDeAguasResiduales = new InputText();
            }

            txtDdCaudalTotalDeAguasResiduales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCaudalTotalDeAguasResiduales());

            if (txtDdCenso2018 == null) {
                txtDdCenso2018 = new InputText();
            }

            txtDdCenso2018.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCenso2018());

            if (txtDdCoberturaDeAlcantarillado == null) {
                txtDdCoberturaDeAlcantarillado = new InputText();
            }

            txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdCoberturaDeAlcantarillado());

            if (txtDdDotacionNeta == null) {
                txtDdDotacionNeta = new InputText();
            }

            txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdDotacionNeta());

            if (txtDdFactorDeRetorno == null) {
                txtDdFactorDeRetorno = new InputText();
            }

            txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdFactorDeRetorno());

            if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
                txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdFactorProduccionDeAguasResidualesComerciales());

            if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
                txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

            if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
                txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

            if (txtDdInfiltracionLshas == null) {
                txtDdInfiltracionLshas = new InputText();
            }

            txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdInfiltracionLshas());

            if (txtDdMunicipio == null) {
                txtDdMunicipio = new InputText();
            }

            txtDdMunicipio.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdMunicipio());

            if (txtDdNumeroDeHabitantesPorVivienda == null) {
                txtDdNumeroDeHabitantesPorVivienda = new InputText();
            }

            txtDdNumeroDeHabitantesPorVivienda.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdNumeroDeHabitantesPorVivienda());

            if (txtDdNumeroDeUsuarios == null) {
                txtDdNumeroDeUsuarios = new InputText();
            }

            txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdNumeroDeUsuarios());

            if (txtDdPeriodoDeDisenio == null) {
                txtDdPeriodoDeDisenio = new InputText();
            }

            txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdPeriodoDeDisenio());

            if (txtDdPlanta == null) {
                txtDdPlanta = new InputText();
            }

            txtDdPlanta.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdPlanta());

            if (txtDdPoblacionActual == null) {
                txtDdPoblacionActual = new InputText();
            }

            txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdPoblacionActual());

            if (txtDdPoblacionEsperada == null) {
                txtDdPoblacionEsperada = new InputText();
            }

            txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdPoblacionEsperada());

            if (txtDdQmedioLs == null) {
                txtDdQmedioLs = new InputText();
            }

            txtDdQmedioLs.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdQmedioLs());

            if (txtDdTasaGeometrica == null) {
                txtDdTasaGeometrica = new InputText();
            }

            txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdTasaGeometrica());

            if (txtDdcCaudalDeCadaReactor == null) {
                txtDdcCaudalDeCadaReactor = new InputText();
            }

            txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcCaudalDeCadaReactor());

            if (txtDdcCaudalDeDiseniols == null) {
                txtDdcCaudalDeDiseniols = new InputText();
            }

            txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcCaudalDeDiseniols());

            if (txtDdcCaudalMaximols == null) {
                txtDdcCaudalMaximols = new InputText();
            }

            txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcCaudalMaximols());

            if (txtDdcCaudalMediols == null) {
                txtDdcCaudalMediols = new InputText();
            }

            txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcCaudalMediols());

            if (txtDdcDboMgl == null) {
                txtDdcDboMgl = new InputText();
            }

            txtDdcDboMgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcDboMgl());

            if (txtDdcDqoMgl == null) {
                txtDdcDqoMgl = new InputText();
            }

            txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcDqoMgl());

            if (txtDdcNumeroDeUnidades == null) {
                txtDdcNumeroDeUnidades = new InputText();
            }

            txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcNumeroDeUnidades());

            if (txtDdcSstMgl == null) {
                txtDdcSstMgl = new InputText();
            }

            txtDdcSstMgl.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDdcSstMgl());

            if (txtDistanciaLinderosParaarea == null) {
                txtDistanciaLinderosParaarea = new InputText();
            }

            txtDistanciaLinderosParaarea.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getDistanciaLinderosParaarea());

            if (txtEstado == null) {
                txtEstado = new InputText();
            }

            txtEstado.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getEstado());

            if (txtFmd == null) {
                txtFmd = new InputText();
            }

            txtFmd.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmd());

            if (txtFmdCalcu == null) {
                txtFmdCalcu = new InputText();
            }

            txtFmdCalcu.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmdCalcu());

            if (txtFmh == null) {
                txtFmh = new InputText();
            }

            txtFmh.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmh());

            if (txtFmhCalcu == null) {
                txtFmhCalcu = new InputText();
            }

            txtFmhCalcu.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmhCalcu());

            if (txtFmm == null) {
                txtFmm = new InputText();
            }

            txtFmm.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmm());

            if (txtFmmCalcu == null) {
                txtFmmCalcu = new InputText();
            }

            txtFmmCalcu.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFmmCalcu());

            if (txtFpercoladorAlturaFalsoFondo == null) {
                txtFpercoladorAlturaFalsoFondo = new InputText();
            }

            txtFpercoladorAlturaFalsoFondo.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorAlturaFalsoFondo());

            if (txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro == null) {
                txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro = new InputText();
            }

            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro());

            if (txtFpercoladorCargaHidraulicaAplicadaLM2Min == null) {
                txtFpercoladorCargaHidraulicaAplicadaLM2Min = new InputText();
            }

            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorCargaHidraulicaAplicadaLM2Min());

            if (txtFpercoladorCargaOrganicaAplicadaKgdbo5M3 == null) {
                txtFpercoladorCargaOrganicaAplicadaKgdbo5M3 = new InputText();
            }

            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorCargaOrganicaAplicadaKgdbo5M3());

            if (txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia == null) {
                txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia = new InputText();
            }

            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia());

            if (txtFpercoladorCaudalPorUnidadDeTratamiento == null) {
                txtFpercoladorCaudalPorUnidadDeTratamiento = new InputText();
            }

            txtFpercoladorCaudalPorUnidadDeTratamiento.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorCaudalPorUnidadDeTratamiento());

            if (txtFpercoladorColiformesFecalesUfc100Ml == null) {
                txtFpercoladorColiformesFecalesUfc100Ml = new InputText();
            }

            txtFpercoladorColiformesFecalesUfc100Ml.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorColiformesFecalesUfc100Ml());

            if (txtFpercoladorDbo5AfluenteKgDia == null) {
                txtFpercoladorDbo5AfluenteKgDia = new InputText();
            }

            txtFpercoladorDbo5AfluenteKgDia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDbo5AfluenteKgDia());

            if (txtFpercoladorDbo5EfluenteMgL == null) {
                txtFpercoladorDbo5EfluenteMgL = new InputText();
            }

            txtFpercoladorDbo5EfluenteMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDbo5EfluenteMgL());

            if (txtFpercoladorDboMgL == null) {
                txtFpercoladorDboMgL = new InputText();
            }

            txtFpercoladorDboMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDboMgL());

            if (txtFpercoladorDiametroM == null) {
                txtFpercoladorDiametroM = new InputText();
            }

            txtFpercoladorDiametroM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDiametroM());

            if (txtFpercoladorDimensionAlturaUtilM == null) {
                txtFpercoladorDimensionAlturaUtilM = new InputText();
            }

            txtFpercoladorDimensionAlturaUtilM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDimensionAlturaUtilM());

            if (txtFpercoladorDqoAfluenteKgDia == null) {
                txtFpercoladorDqoAfluenteKgDia = new InputText();
            }

            txtFpercoladorDqoAfluenteKgDia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDqoAfluenteKgDia());

            if (txtFpercoladorDqoMgL == null) {
                txtFpercoladorDqoMgL = new InputText();
            }

            txtFpercoladorDqoMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorDqoMgL());

            if (txtFpercoladorEColiUfc100Ml == null) {
                txtFpercoladorEColiUfc100Ml = new InputText();
            }

            txtFpercoladorEColiUfc100Ml.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorEColiUfc100Ml());

            if (txtFpercoladorEspesorDeLosaIntermediaM == null) {
                txtFpercoladorEspesorDeLosaIntermediaM = new InputText();
            }

            txtFpercoladorEspesorDeLosaIntermediaM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorEspesorDeLosaIntermediaM());

            if (txtFpercoladorEspesorDeLosaM == null) {
                txtFpercoladorEspesorDeLosaM = new InputText();
            }

            txtFpercoladorEspesorDeLosaM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorEspesorDeLosaM());

            if (txtFpercoladorEspesorDeMurosM == null) {
                txtFpercoladorEspesorDeMurosM = new InputText();
            }

            txtFpercoladorEspesorDeMurosM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorEspesorDeMurosM());

            if (txtFpercoladorFactorDeRecirculacion == null) {
                txtFpercoladorFactorDeRecirculacion = new InputText();
            }

            txtFpercoladorFactorDeRecirculacion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorFactorDeRecirculacion());

            if (txtFpercoladorFiltroAlturaDeExcavacionM == null) {
                txtFpercoladorFiltroAlturaDeExcavacionM = new InputText();
            }

            txtFpercoladorFiltroAlturaDeExcavacionM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorFiltroAlturaDeExcavacionM());

            if (txtFpercoladorFiltroAlturaDeLechoM == null) {
                txtFpercoladorFiltroAlturaDeLechoM = new InputText();
            }

            txtFpercoladorFiltroAlturaDeLechoM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorFiltroAlturaDeLechoM());

            if (txtFpercoladorFiltroAlturaTotalM == null) {
                txtFpercoladorFiltroAlturaTotalM = new InputText();
            }

            txtFpercoladorFiltroAlturaTotalM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorFiltroAlturaTotalM());

            if (txtFpercoladorFiltroDiametroM == null) {
                txtFpercoladorFiltroDiametroM = new InputText();
            }

            txtFpercoladorFiltroDiametroM.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorFiltroDiametroM());

            if (txtFpercoladorHuevosDeHelmintosHuevosLitro == null) {
                txtFpercoladorHuevosDeHelmintosHuevosLitro = new InputText();
            }

            txtFpercoladorHuevosDeHelmintosHuevosLitro.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorHuevosDeHelmintosHuevosLitro());

            if (txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada == null) {
                txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada = new InputText();
            }

            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada());

            if (txtFpercoladorKATemperaturaDeDiseno == null) {
                txtFpercoladorKATemperaturaDeDiseno = new InputText();
            }

            txtFpercoladorKATemperaturaDeDiseno.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorKATemperaturaDeDiseno());

            if (txtFpercoladorNitogenoTotalMgL == null) {
                txtFpercoladorNitogenoTotalMgL = new InputText();
            }

            txtFpercoladorNitogenoTotalMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorNitogenoTotalMgL());

            if (txtFpercoladorNumeroDeUnidades == null) {
                txtFpercoladorNumeroDeUnidades = new InputText();
            }

            txtFpercoladorNumeroDeUnidades.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorNumeroDeUnidades());

            if (txtFpercoladorPorcRemocionReqFiltroPercolador == null) {
                txtFpercoladorPorcRemocionReqFiltroPercolador = new InputText();
            }

            txtFpercoladorPorcRemocionReqFiltroPercolador.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorPorcRemocionReqFiltroPercolador());

            if (txtFpercoladorProduccionDeLodosKgDia == null) {
                txtFpercoladorProduccionDeLodosKgDia = new InputText();
            }

            txtFpercoladorProduccionDeLodosKgDia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorProduccionDeLodosKgDia());

            if (txtFpercoladorProfundidad == null) {
                txtFpercoladorProfundidad = new InputText();
            }

            txtFpercoladorProfundidad.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorProfundidad());

            if (txtFpercoladorQLS == null) {
                txtFpercoladorQLS = new InputText();
            }

            txtFpercoladorQLS.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorQLS());

            if (txtFpercoladorSstAfluenteKgDia == null) {
                txtFpercoladorSstAfluenteKgDia = new InputText();
            }

            txtFpercoladorSstAfluenteKgDia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorSstAfluenteKgDia());

            if (txtFpercoladorSstMgL == null) {
                txtFpercoladorSstMgL = new InputText();
            }

            txtFpercoladorSstMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorSstMgL());

            if (txtFpercoladorSulfatosMgL == null) {
                txtFpercoladorSulfatosMgL = new InputText();
            }

            txtFpercoladorSulfatosMgL.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorSulfatosMgL());

            if (txtFpercoladorTemperaturaC == null) {
                txtFpercoladorTemperaturaC = new InputText();
            }

            txtFpercoladorTemperaturaC.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorTemperaturaC());

            if (txtFpercoladorVolumenRequeridoDeMedioFiltranteM3 == null) {
                txtFpercoladorVolumenRequeridoDeMedioFiltranteM3 = new InputText();
            }

            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFpercoladorVolumenRequeridoDeMedioFiltranteM3());

            if (txtPorcenAdministracion == null) {
                txtPorcenAdministracion = new InputText();
            }

            txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getPorcenAdministracion());

            if (txtPorcenImprevistos == null) {
                txtPorcenImprevistos = new InputText();
            }

            txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getPorcenImprevistos());

            if (txtPorcenIvaSobreUtilidad == null) {
                txtPorcenIvaSobreUtilidad = new InputText();
            }

            txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getPorcenIvaSobreUtilidad());

            if (txtPorcenUtilidad == null) {
                txtPorcenUtilidad = new InputText();
            }

            txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getPorcenUtilidad());

            if (txtSubtotalCostoOcv == null) {
                txtSubtotalCostoOcv = new InputText();
            }

            txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcv());

            if (txtSubtotalCostoOcvAdministracion == null) {
                txtSubtotalCostoOcvAdministracion = new InputText();
            }

            txtSubtotalCostoOcvAdministracion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcvAdministracion());

            if (txtSubtotalCostoOcvImprevistos == null) {
                txtSubtotalCostoOcvImprevistos = new InputText();
            }

            txtSubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcvImprevistos());

            if (txtSubtotalCostoOcvIvaEquipos == null) {
                txtSubtotalCostoOcvIvaEquipos = new InputText();
            }

            txtSubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcvIvaEquipos());

            if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
                txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
            }

            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcvIvaSobreUtilidad());

            if (txtSubtotalCostoOcvUtilidad == null) {
                txtSubtotalCostoOcvUtilidad = new InputText();
            }

            txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalCostoOcvUtilidad());

            if (txtSubtotalRecursos == null) {
                txtSubtotalRecursos = new InputText();
            }

            txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getSubtotalRecursos());

            if (txtTipoTecnologia == null) {
                txtTipoTecnologia = new InputText();
            }

            txtTipoTecnologia.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getTipoTecnologia());

            if (txtTotalCostoOcvPrimerAnio == null) {
                txtTotalCostoOcvPrimerAnio = new InputText();
            }

            txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getTotalCostoOcvPrimerAnio());

            if (txtTotalCostoOcvPrimerProyectado == null) {
                txtTotalCostoOcvPrimerProyectado = new InputText();
            }

            txtTotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getTotalCostoOcvPrimerProyectado());

            if (txtUsuarioDigitacion == null) {
                txtUsuarioDigitacion = new InputText();
            }

            txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getUsuarioDigitacion());

            if (txtTecnologiaTratamientoAguaId == null) {
                txtTecnologiaTratamientoAguaId = new InputText();
            }

            txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getTecnologiaTratamientoAguaId());

            if (txtFechaCreacion == null) {
                txtFechaCreacion = new Calendar();
            }

            txtFechaCreacion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFechaCreacion());

            if (txtFechaModificacion == null) {
                txtFechaModificacion = new Calendar();
            }

            txtFechaModificacion.setValue(tecnologiaTratamientoAguaFiltroPercoladorDTO.getFechaModificacion());

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaFiltroPercolador = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaFiltroPercolador = null;

        if (txtAlternativaStaId != null) {
            txtAlternativaStaId.setValue(null);
            txtAlternativaStaId.setDisabled(true);
        }

        if (txtApdcColiformesFecalesPercapitaUfchabdia != null) {
            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(null);
            txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(true);
        }

        if (txtApdcDbo5PercapitaKghabdia != null) {
            txtApdcDbo5PercapitaKghabdia.setValue(null);
            txtApdcDbo5PercapitaKghabdia.setDisabled(true);
        }

        if (txtApdcDqoPercapitaKghabdia != null) {
            txtApdcDqoPercapitaKghabdia.setValue(null);
            txtApdcDqoPercapitaKghabdia.setDisabled(true);
        }

        if (txtApdcEcoliPercapitaUfchabdia != null) {
            txtApdcEcoliPercapitaUfchabdia.setValue(null);
            txtApdcEcoliPercapitaUfchabdia.setDisabled(true);
        }

        if (txtApdcHuevosHelmintosPercapitaHuevosl != null) {
            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(null);
            txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(true);
        }

        if (txtApdcNitrogenoTotalPercapitaKghabdia != null) {
            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(null);
            txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(true);
        }

        if (txtApdcSstPercapitaKghabdia != null) {
            txtApdcSstPercapitaKghabdia.setValue(null);
            txtApdcSstPercapitaKghabdia.setDisabled(true);
        }

        if (txtApdcSulfatosPercapitaKghabdia != null) {
            txtApdcSulfatosPercapitaKghabdia.setValue(null);
            txtApdcSulfatosPercapitaKghabdia.setDisabled(true);
        }

        if (txtCalculoAreaFinal != null) {
            txtCalculoAreaFinal.setValue(null);
            txtCalculoAreaFinal.setDisabled(true);
        }

        if (txtCaudalMaximoDiario != null) {
            txtCaudalMaximoDiario.setValue(null);
            txtCaudalMaximoDiario.setDisabled(true);
        }

        if (txtCaudalMaximoHorario != null) {
            txtCaudalMaximoHorario.setValue(null);
            txtCaudalMaximoHorario.setDisabled(true);
        }

        if (txtCaudalMaximoMensual != null) {
            txtCaudalMaximoMensual.setValue(null);
            txtCaudalMaximoMensual.setDisabled(true);
        }

        if (txtCcddDbo5AfluenteKgdia != null) {
            txtCcddDbo5AfluenteKgdia.setValue(null);
            txtCcddDbo5AfluenteKgdia.setDisabled(true);
        }

        if (txtCcddDqoAfluenteKgdia != null) {
            txtCcddDqoAfluenteKgdia.setValue(null);
            txtCcddDqoAfluenteKgdia.setDisabled(true);
        }

        if (txtCcddSstAfluenteKgdia != null) {
            txtCcddSstAfluenteKgdia.setValue(null);
            txtCcddSstAfluenteKgdia.setDisabled(true);
        }

        if (txtCcddTaTemperaturaAmbienteoc != null) {
            txtCcddTaTemperaturaAmbienteoc.setValue(null);
            txtCcddTaTemperaturaAmbienteoc.setDisabled(true);
        }

        if (txtCcddTitemperaturaAfluenteoc != null) {
            txtCcddTitemperaturaAfluenteoc.setValue(null);
            txtCcddTitemperaturaAfluenteoc.setDisabled(true);
        }

        if (txtCdaColiformesFecalesUfc100ml != null) {
            txtCdaColiformesFecalesUfc100ml.setValue(null);
            txtCdaColiformesFecalesUfc100ml.setDisabled(true);
        }

        if (txtCdaDbomgl != null) {
            txtCdaDbomgl.setValue(null);
            txtCdaDbomgl.setDisabled(true);
        }

        if (txtCdaDqomlg != null) {
            txtCdaDqomlg.setValue(null);
            txtCdaDqomlg.setDisabled(true);
        }

        if (txtCdaEcoliUfc100Ml != null) {
            txtCdaEcoliUfc100Ml.setValue(null);
            txtCdaEcoliUfc100Ml.setDisabled(true);
        }

        if (txtCdaHuevosDeHelmintosHuevoslitro != null) {
            txtCdaHuevosDeHelmintosHuevoslitro.setValue(null);
            txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(true);
        }

        if (txtCdaNitrogenoTotalmgl != null) {
            txtCdaNitrogenoTotalmgl.setValue(null);
            txtCdaNitrogenoTotalmgl.setDisabled(true);
        }

        if (txtCdaPh != null) {
            txtCdaPh.setValue(null);
            txtCdaPh.setDisabled(true);
        }

        if (txtCdaSstmgl != null) {
            txtCdaSstmgl.setValue(null);
            txtCdaSstmgl.setDisabled(true);
        }

        if (txtCdaSulfatosmgl != null) {
            txtCdaSulfatosmgl.setValue(null);
            txtCdaSulfatosmgl.setDisabled(true);
        }

        if (txtCdaTemperatura != null) {
            txtCdaTemperatura.setValue(null);
            txtCdaTemperatura.setDisabled(true);
        }

        if (txtCompania != null) {
            txtCompania.setValue(null);
            txtCompania.setDisabled(true);
        }

        if (txtDdAniocenso != null) {
            txtDdAniocenso.setValue(null);
            txtDdAniocenso.setDisabled(true);
        }

        if (txtDdAreaComercial != null) {
            txtDdAreaComercial.setValue(null);
            txtDdAreaComercial.setDisabled(true);
        }

        if (txtDdAreaIndustrial != null) {
            txtDdAreaIndustrial.setValue(null);
            txtDdAreaIndustrial.setDisabled(true);
        }

        if (txtDdAreaInfiltracionHas != null) {
            txtDdAreaInfiltracionHas.setValue(null);
            txtDdAreaInfiltracionHas.setDisabled(true);
        }

        if (txtDdAreaInstitucionales != null) {
            txtDdAreaInstitucionales.setValue(null);
            txtDdAreaInstitucionales.setDisabled(true);
        }

        if (txtDdCaudalDeAguasResidualesComerciales != null) {
            txtDdCaudalDeAguasResidualesComerciales.setValue(null);
            txtDdCaudalDeAguasResidualesComerciales.setDisabled(true);
        }

        if (txtDdCaudalDeAguasResidualesDomesticas != null) {
            txtDdCaudalDeAguasResidualesDomesticas.setValue(null);
            txtDdCaudalDeAguasResidualesDomesticas.setDisabled(true);
        }

        if (txtDdCaudalDeAguasResidualesIndustriales != null) {
            txtDdCaudalDeAguasResidualesIndustriales.setValue(null);
            txtDdCaudalDeAguasResidualesIndustriales.setDisabled(true);
        }

        if (txtDdCaudalDeAguasResidualesInstitucionales != null) {
            txtDdCaudalDeAguasResidualesInstitucionales.setValue(null);
            txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(true);
        }

        if (txtDdCaudalDeInfiltracionLs != null) {
            txtDdCaudalDeInfiltracionLs.setValue(null);
            txtDdCaudalDeInfiltracionLs.setDisabled(true);
        }

        if (txtDdCaudalTotalDeAguasResiduales != null) {
            txtDdCaudalTotalDeAguasResiduales.setValue(null);
            txtDdCaudalTotalDeAguasResiduales.setDisabled(true);
        }

        if (txtDdCenso2018 != null) {
            txtDdCenso2018.setValue(null);
            txtDdCenso2018.setDisabled(true);
        }

        if (txtDdCoberturaDeAlcantarillado != null) {
            txtDdCoberturaDeAlcantarillado.setValue(null);
            txtDdCoberturaDeAlcantarillado.setDisabled(true);
        }

        if (txtDdDotacionNeta != null) {
            txtDdDotacionNeta.setValue(null);
            txtDdDotacionNeta.setDisabled(true);
        }

        if (txtDdFactorDeRetorno != null) {
            txtDdFactorDeRetorno.setValue(null);
            txtDdFactorDeRetorno.setDisabled(true);
        }

        if (txtDdFactorProduccionDeAguasResidualesComerciales != null) {
            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(null);
            txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(true);
        }

        if (txtDdFactorProduccionDeAguasResidualesIndustriales != null) {
            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(null);
            txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(true);
        }

        if (txtDdFactorProduccionDeAguasResidualesInstitucionales != null) {
            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(null);
            txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(true);
        }

        if (txtDdInfiltracionLshas != null) {
            txtDdInfiltracionLshas.setValue(null);
            txtDdInfiltracionLshas.setDisabled(true);
        }

        if (txtDdMunicipio != null) {
            txtDdMunicipio.setValue(null);
            txtDdMunicipio.setDisabled(true);
        }

        if (txtDdNumeroDeHabitantesPorVivienda != null) {
            txtDdNumeroDeHabitantesPorVivienda.setValue(null);
            txtDdNumeroDeHabitantesPorVivienda.setDisabled(true);
        }

        if (txtDdNumeroDeUsuarios != null) {
            txtDdNumeroDeUsuarios.setValue(null);
            txtDdNumeroDeUsuarios.setDisabled(true);
        }

        if (txtDdPeriodoDeDisenio != null) {
            txtDdPeriodoDeDisenio.setValue(null);
            txtDdPeriodoDeDisenio.setDisabled(true);
        }

        if (txtDdPlanta != null) {
            txtDdPlanta.setValue(null);
            txtDdPlanta.setDisabled(true);
        }

        if (txtDdPoblacionActual != null) {
            txtDdPoblacionActual.setValue(null);
            txtDdPoblacionActual.setDisabled(true);
        }

        if (txtDdPoblacionEsperada != null) {
            txtDdPoblacionEsperada.setValue(null);
            txtDdPoblacionEsperada.setDisabled(true);
        }

        if (txtDdQmedioLs != null) {
            txtDdQmedioLs.setValue(null);
            txtDdQmedioLs.setDisabled(true);
        }

        if (txtDdTasaGeometrica != null) {
            txtDdTasaGeometrica.setValue(null);
            txtDdTasaGeometrica.setDisabled(true);
        }

        if (txtDdcCaudalDeCadaReactor != null) {
            txtDdcCaudalDeCadaReactor.setValue(null);
            txtDdcCaudalDeCadaReactor.setDisabled(true);
        }

        if (txtDdcCaudalDeDiseniols != null) {
            txtDdcCaudalDeDiseniols.setValue(null);
            txtDdcCaudalDeDiseniols.setDisabled(true);
        }

        if (txtDdcCaudalMaximols != null) {
            txtDdcCaudalMaximols.setValue(null);
            txtDdcCaudalMaximols.setDisabled(true);
        }

        if (txtDdcCaudalMediols != null) {
            txtDdcCaudalMediols.setValue(null);
            txtDdcCaudalMediols.setDisabled(true);
        }

        if (txtDdcDboMgl != null) {
            txtDdcDboMgl.setValue(null);
            txtDdcDboMgl.setDisabled(true);
        }

        if (txtDdcDqoMgl != null) {
            txtDdcDqoMgl.setValue(null);
            txtDdcDqoMgl.setDisabled(true);
        }

        if (txtDdcNumeroDeUnidades != null) {
            txtDdcNumeroDeUnidades.setValue(null);
            txtDdcNumeroDeUnidades.setDisabled(true);
        }

        if (txtDdcSstMgl != null) {
            txtDdcSstMgl.setValue(null);
            txtDdcSstMgl.setDisabled(true);
        }

        if (txtDistanciaLinderosParaarea != null) {
            txtDistanciaLinderosParaarea.setValue(null);
            txtDistanciaLinderosParaarea.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue(null);
            txtEstado.setDisabled(true);
        }

        if (txtFmd != null) {
            txtFmd.setValue(null);
            txtFmd.setDisabled(true);
        }

        if (txtFmdCalcu != null) {
            txtFmdCalcu.setValue(null);
            txtFmdCalcu.setDisabled(true);
        }

        if (txtFmh != null) {
            txtFmh.setValue(null);
            txtFmh.setDisabled(true);
        }

        if (txtFmhCalcu != null) {
            txtFmhCalcu.setValue(null);
            txtFmhCalcu.setDisabled(true);
        }

        if (txtFmm != null) {
            txtFmm.setValue(null);
            txtFmm.setDisabled(true);
        }

        if (txtFmmCalcu != null) {
            txtFmmCalcu.setValue(null);
            txtFmmCalcu.setDisabled(true);
        }

        if (txtFpercoladorAlturaFalsoFondo != null) {
            txtFpercoladorAlturaFalsoFondo.setValue(null);
            txtFpercoladorAlturaFalsoFondo.setDisabled(true);
        }

        if (txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro != null) {
            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setValue(null);
            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setDisabled(true);
        }

        if (txtFpercoladorCargaHidraulicaAplicadaLM2Min != null) {
            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setValue(null);
            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setDisabled(true);
        }

        if (txtFpercoladorCargaOrganicaAplicadaKgdbo5M3 != null) {
            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setValue(null);
            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setDisabled(true);
        }

        if (txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia != null) {
            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setValue(null);
            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setDisabled(true);
        }

        if (txtFpercoladorCaudalPorUnidadDeTratamiento != null) {
            txtFpercoladorCaudalPorUnidadDeTratamiento.setValue(null);
            txtFpercoladorCaudalPorUnidadDeTratamiento.setDisabled(true);
        }

        if (txtFpercoladorColiformesFecalesUfc100Ml != null) {
            txtFpercoladorColiformesFecalesUfc100Ml.setValue(null);
            txtFpercoladorColiformesFecalesUfc100Ml.setDisabled(true);
        }

        if (txtFpercoladorDbo5AfluenteKgDia != null) {
            txtFpercoladorDbo5AfluenteKgDia.setValue(null);
            txtFpercoladorDbo5AfluenteKgDia.setDisabled(true);
        }

        if (txtFpercoladorDbo5EfluenteMgL != null) {
            txtFpercoladorDbo5EfluenteMgL.setValue(null);
            txtFpercoladorDbo5EfluenteMgL.setDisabled(true);
        }

        if (txtFpercoladorDboMgL != null) {
            txtFpercoladorDboMgL.setValue(null);
            txtFpercoladorDboMgL.setDisabled(true);
        }

        if (txtFpercoladorDiametroM != null) {
            txtFpercoladorDiametroM.setValue(null);
            txtFpercoladorDiametroM.setDisabled(true);
        }

        if (txtFpercoladorDimensionAlturaUtilM != null) {
            txtFpercoladorDimensionAlturaUtilM.setValue(null);
            txtFpercoladorDimensionAlturaUtilM.setDisabled(true);
        }

        if (txtFpercoladorDqoAfluenteKgDia != null) {
            txtFpercoladorDqoAfluenteKgDia.setValue(null);
            txtFpercoladorDqoAfluenteKgDia.setDisabled(true);
        }

        if (txtFpercoladorDqoMgL != null) {
            txtFpercoladorDqoMgL.setValue(null);
            txtFpercoladorDqoMgL.setDisabled(true);
        }

        if (txtFpercoladorEColiUfc100Ml != null) {
            txtFpercoladorEColiUfc100Ml.setValue(null);
            txtFpercoladorEColiUfc100Ml.setDisabled(true);
        }

        if (txtFpercoladorEspesorDeLosaIntermediaM != null) {
            txtFpercoladorEspesorDeLosaIntermediaM.setValue(null);
            txtFpercoladorEspesorDeLosaIntermediaM.setDisabled(true);
        }

        if (txtFpercoladorEspesorDeLosaM != null) {
            txtFpercoladorEspesorDeLosaM.setValue(null);
            txtFpercoladorEspesorDeLosaM.setDisabled(true);
        }

        if (txtFpercoladorEspesorDeMurosM != null) {
            txtFpercoladorEspesorDeMurosM.setValue(null);
            txtFpercoladorEspesorDeMurosM.setDisabled(true);
        }

        if (txtFpercoladorFactorDeRecirculacion != null) {
            txtFpercoladorFactorDeRecirculacion.setValue(null);
            txtFpercoladorFactorDeRecirculacion.setDisabled(true);
        }

        if (txtFpercoladorFiltroAlturaDeExcavacionM != null) {
            txtFpercoladorFiltroAlturaDeExcavacionM.setValue(null);
            txtFpercoladorFiltroAlturaDeExcavacionM.setDisabled(true);
        }

        if (txtFpercoladorFiltroAlturaDeLechoM != null) {
            txtFpercoladorFiltroAlturaDeLechoM.setValue(null);
            txtFpercoladorFiltroAlturaDeLechoM.setDisabled(true);
        }

        if (txtFpercoladorFiltroAlturaTotalM != null) {
            txtFpercoladorFiltroAlturaTotalM.setValue(null);
            txtFpercoladorFiltroAlturaTotalM.setDisabled(true);
        }

        if (txtFpercoladorFiltroDiametroM != null) {
            txtFpercoladorFiltroDiametroM.setValue(null);
            txtFpercoladorFiltroDiametroM.setDisabled(true);
        }

        if (txtFpercoladorHuevosDeHelmintosHuevosLitro != null) {
            txtFpercoladorHuevosDeHelmintosHuevosLitro.setValue(null);
            txtFpercoladorHuevosDeHelmintosHuevosLitro.setDisabled(true);
        }

        if (txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada != null) {
            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setValue(null);
            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setDisabled(true);
        }

        if (txtFpercoladorKATemperaturaDeDiseno != null) {
            txtFpercoladorKATemperaturaDeDiseno.setValue(null);
            txtFpercoladorKATemperaturaDeDiseno.setDisabled(true);
        }

        if (txtFpercoladorNitogenoTotalMgL != null) {
            txtFpercoladorNitogenoTotalMgL.setValue(null);
            txtFpercoladorNitogenoTotalMgL.setDisabled(true);
        }

        if (txtFpercoladorNumeroDeUnidades != null) {
            txtFpercoladorNumeroDeUnidades.setValue(null);
            txtFpercoladorNumeroDeUnidades.setDisabled(true);
        }

        if (txtFpercoladorPorcRemocionReqFiltroPercolador != null) {
            txtFpercoladorPorcRemocionReqFiltroPercolador.setValue(null);
            txtFpercoladorPorcRemocionReqFiltroPercolador.setDisabled(true);
        }

        if (txtFpercoladorProduccionDeLodosKgDia != null) {
            txtFpercoladorProduccionDeLodosKgDia.setValue(null);
            txtFpercoladorProduccionDeLodosKgDia.setDisabled(true);
        }

        if (txtFpercoladorProfundidad != null) {
            txtFpercoladorProfundidad.setValue(null);
            txtFpercoladorProfundidad.setDisabled(true);
        }

        if (txtFpercoladorQLS != null) {
            txtFpercoladorQLS.setValue(null);
            txtFpercoladorQLS.setDisabled(true);
        }

        if (txtFpercoladorSstAfluenteKgDia != null) {
            txtFpercoladorSstAfluenteKgDia.setValue(null);
            txtFpercoladorSstAfluenteKgDia.setDisabled(true);
        }

        if (txtFpercoladorSstMgL != null) {
            txtFpercoladorSstMgL.setValue(null);
            txtFpercoladorSstMgL.setDisabled(true);
        }

        if (txtFpercoladorSulfatosMgL != null) {
            txtFpercoladorSulfatosMgL.setValue(null);
            txtFpercoladorSulfatosMgL.setDisabled(true);
        }

        if (txtFpercoladorTemperaturaC != null) {
            txtFpercoladorTemperaturaC.setValue(null);
            txtFpercoladorTemperaturaC.setDisabled(true);
        }

        if (txtFpercoladorVolumenRequeridoDeMedioFiltranteM3 != null) {
            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setValue(null);
            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setDisabled(true);
        }

        if (txtPorcenAdministracion != null) {
            txtPorcenAdministracion.setValue(null);
            txtPorcenAdministracion.setDisabled(true);
        }

        if (txtPorcenImprevistos != null) {
            txtPorcenImprevistos.setValue(null);
            txtPorcenImprevistos.setDisabled(true);
        }

        if (txtPorcenIvaSobreUtilidad != null) {
            txtPorcenIvaSobreUtilidad.setValue(null);
            txtPorcenIvaSobreUtilidad.setDisabled(true);
        }

        if (txtPorcenUtilidad != null) {
            txtPorcenUtilidad.setValue(null);
            txtPorcenUtilidad.setDisabled(true);
        }

        if (txtSubtotalCostoOcv != null) {
            txtSubtotalCostoOcv.setValue(null);
            txtSubtotalCostoOcv.setDisabled(true);
        }

        if (txtSubtotalCostoOcvAdministracion != null) {
            txtSubtotalCostoOcvAdministracion.setValue(null);
            txtSubtotalCostoOcvAdministracion.setDisabled(true);
        }

        if (txtSubtotalCostoOcvImprevistos != null) {
            txtSubtotalCostoOcvImprevistos.setValue(null);
            txtSubtotalCostoOcvImprevistos.setDisabled(true);
        }

        if (txtSubtotalCostoOcvIvaEquipos != null) {
            txtSubtotalCostoOcvIvaEquipos.setValue(null);
            txtSubtotalCostoOcvIvaEquipos.setDisabled(true);
        }

        if (txtSubtotalCostoOcvIvaSobreUtilidad != null) {
            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(null);
            txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(true);
        }

        if (txtSubtotalCostoOcvUtilidad != null) {
            txtSubtotalCostoOcvUtilidad.setValue(null);
            txtSubtotalCostoOcvUtilidad.setDisabled(true);
        }

        if (txtSubtotalRecursos != null) {
            txtSubtotalRecursos.setValue(null);
            txtSubtotalRecursos.setDisabled(true);
        }

        if (txtTipoTecnologia != null) {
            txtTipoTecnologia.setValue(null);
            txtTipoTecnologia.setDisabled(true);
        }

        if (txtTotalCostoOcvPrimerAnio != null) {
            txtTotalCostoOcvPrimerAnio.setValue(null);
            txtTotalCostoOcvPrimerAnio.setDisabled(true);
        }

        if (txtTotalCostoOcvPrimerProyectado != null) {
            txtTotalCostoOcvPrimerProyectado.setValue(null);
            txtTotalCostoOcvPrimerProyectado.setDisabled(true);
        }

        if (txtUsuarioDigitacion != null) {
            txtUsuarioDigitacion.setValue(null);
            txtUsuarioDigitacion.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtTecnologiaTratamientoAguaId != null) {
            txtTecnologiaTratamientoAguaId.setValue(null);
            txtTecnologiaTratamientoAguaId.setDisabled(false);
        }

        if (btnSave != null) {
            btnSave.setDisabled(true);
        }

        if (btnDelete != null) {
            btnDelete.setDisabled(true);
        }

        return "";
    }

    public void listener_txtFechaCreacion() {
        Date inputDate = (Date) txtFechaCreacion.getValue();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        FacesContext.getCurrentInstance()
                    .addMessage("",
            new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
    }

    public void listener_txtFechaModificacion() {
        Date inputDate = (Date) txtFechaModificacion.getValue();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        FacesContext.getCurrentInstance()
                    .addMessage("",
            new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
    }

    public void listener_txtId() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = (tecnologiaTratamientoAguaId != null)
                ? businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtAlternativaStaId.setDisabled(false);
            txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
            txtApdcDbo5PercapitaKghabdia.setDisabled(false);
            txtApdcDqoPercapitaKghabdia.setDisabled(false);
            txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
            txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
            txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
            txtApdcSstPercapitaKghabdia.setDisabled(false);
            txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
            txtCalculoAreaFinal.setDisabled(false);
            txtCaudalMaximoDiario.setDisabled(false);
            txtCaudalMaximoHorario.setDisabled(false);
            txtCaudalMaximoMensual.setDisabled(false);
            txtCcddDbo5AfluenteKgdia.setDisabled(false);
            txtCcddDqoAfluenteKgdia.setDisabled(false);
            txtCcddSstAfluenteKgdia.setDisabled(false);
            txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
            txtCcddTitemperaturaAfluenteoc.setDisabled(false);
            txtCdaColiformesFecalesUfc100ml.setDisabled(false);
            txtCdaDbomgl.setDisabled(false);
            txtCdaDqomlg.setDisabled(false);
            txtCdaEcoliUfc100Ml.setDisabled(false);
            txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
            txtCdaNitrogenoTotalmgl.setDisabled(false);
            txtCdaPh.setDisabled(false);
            txtCdaSstmgl.setDisabled(false);
            txtCdaSulfatosmgl.setDisabled(false);
            txtCdaTemperatura.setDisabled(false);
            txtCompania.setDisabled(false);
            txtDdAniocenso.setDisabled(false);
            txtDdAreaComercial.setDisabled(false);
            txtDdAreaIndustrial.setDisabled(false);
            txtDdAreaInfiltracionHas.setDisabled(false);
            txtDdAreaInstitucionales.setDisabled(false);
            txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
            txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
            txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
            txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
            txtDdCaudalDeInfiltracionLs.setDisabled(false);
            txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
            txtDdCenso2018.setDisabled(false);
            txtDdCoberturaDeAlcantarillado.setDisabled(false);
            txtDdDotacionNeta.setDisabled(false);
            txtDdFactorDeRetorno.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
            txtDdInfiltracionLshas.setDisabled(false);
            txtDdMunicipio.setDisabled(false);
            txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
            txtDdNumeroDeUsuarios.setDisabled(false);
            txtDdPeriodoDeDisenio.setDisabled(false);
            txtDdPlanta.setDisabled(false);
            txtDdPoblacionActual.setDisabled(false);
            txtDdPoblacionEsperada.setDisabled(false);
            txtDdQmedioLs.setDisabled(false);
            txtDdTasaGeometrica.setDisabled(false);
            txtDdcCaudalDeCadaReactor.setDisabled(false);
            txtDdcCaudalDeDiseniols.setDisabled(false);
            txtDdcCaudalMaximols.setDisabled(false);
            txtDdcCaudalMediols.setDisabled(false);
            txtDdcDboMgl.setDisabled(false);
            txtDdcDqoMgl.setDisabled(false);
            txtDdcNumeroDeUnidades.setDisabled(false);
            txtDdcSstMgl.setDisabled(false);
            txtDistanciaLinderosParaarea.setDisabled(false);
            txtEstado.setDisabled(false);
            txtFmd.setDisabled(false);
            txtFmdCalcu.setDisabled(false);
            txtFmh.setDisabled(false);
            txtFmhCalcu.setDisabled(false);
            txtFmm.setDisabled(false);
            txtFmmCalcu.setDisabled(false);
            txtFpercoladorAlturaFalsoFondo.setDisabled(false);
            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setDisabled(false);
            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setDisabled(false);
            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setDisabled(false);
            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setDisabled(false);
            txtFpercoladorCaudalPorUnidadDeTratamiento.setDisabled(false);
            txtFpercoladorColiformesFecalesUfc100Ml.setDisabled(false);
            txtFpercoladorDbo5AfluenteKgDia.setDisabled(false);
            txtFpercoladorDbo5EfluenteMgL.setDisabled(false);
            txtFpercoladorDboMgL.setDisabled(false);
            txtFpercoladorDiametroM.setDisabled(false);
            txtFpercoladorDimensionAlturaUtilM.setDisabled(false);
            txtFpercoladorDqoAfluenteKgDia.setDisabled(false);
            txtFpercoladorDqoMgL.setDisabled(false);
            txtFpercoladorEColiUfc100Ml.setDisabled(false);
            txtFpercoladorEspesorDeLosaIntermediaM.setDisabled(false);
            txtFpercoladorEspesorDeLosaM.setDisabled(false);
            txtFpercoladorEspesorDeMurosM.setDisabled(false);
            txtFpercoladorFactorDeRecirculacion.setDisabled(false);
            txtFpercoladorFiltroAlturaDeExcavacionM.setDisabled(false);
            txtFpercoladorFiltroAlturaDeLechoM.setDisabled(false);
            txtFpercoladorFiltroAlturaTotalM.setDisabled(false);
            txtFpercoladorFiltroDiametroM.setDisabled(false);
            txtFpercoladorHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setDisabled(false);
            txtFpercoladorKATemperaturaDeDiseno.setDisabled(false);
            txtFpercoladorNitogenoTotalMgL.setDisabled(false);
            txtFpercoladorNumeroDeUnidades.setDisabled(false);
            txtFpercoladorPorcRemocionReqFiltroPercolador.setDisabled(false);
            txtFpercoladorProduccionDeLodosKgDia.setDisabled(false);
            txtFpercoladorProfundidad.setDisabled(false);
            txtFpercoladorQLS.setDisabled(false);
            txtFpercoladorSstAfluenteKgDia.setDisabled(false);
            txtFpercoladorSstMgL.setDisabled(false);
            txtFpercoladorSulfatosMgL.setDisabled(false);
            txtFpercoladorTemperaturaC.setDisabled(false);
            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
            txtPorcenAdministracion.setDisabled(false);
            txtPorcenImprevistos.setDisabled(false);
            txtPorcenIvaSobreUtilidad.setDisabled(false);
            txtPorcenUtilidad.setDisabled(false);
            txtSubtotalCostoOcv.setDisabled(false);
            txtSubtotalCostoOcvAdministracion.setDisabled(false);
            txtSubtotalCostoOcvImprevistos.setDisabled(false);
            txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
            txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
            txtSubtotalCostoOcvUtilidad.setDisabled(false);
            txtSubtotalRecursos.setDisabled(false);
            txtTipoTecnologia.setDisabled(false);
            txtTotalCostoOcvPrimerAnio.setDisabled(false);
            txtTotalCostoOcvPrimerProyectado.setDisabled(false);
            txtUsuarioDigitacion.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtTecnologiaTratamientoAguaId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtAlternativaStaId.setValue(entity.getAlternativaStaId());
            txtAlternativaStaId.setDisabled(false);
            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(entity.getApdcColiformesFecalesPercapitaUfchabdia());
            txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
            txtApdcDbo5PercapitaKghabdia.setValue(entity.getApdcDbo5PercapitaKghabdia());
            txtApdcDbo5PercapitaKghabdia.setDisabled(false);
            txtApdcDqoPercapitaKghabdia.setValue(entity.getApdcDqoPercapitaKghabdia());
            txtApdcDqoPercapitaKghabdia.setDisabled(false);
            txtApdcEcoliPercapitaUfchabdia.setValue(entity.getApdcEcoliPercapitaUfchabdia());
            txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(entity.getApdcHuevosHelmintosPercapitaHuevosl());
            txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(entity.getApdcNitrogenoTotalPercapitaKghabdia());
            txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
            txtApdcSstPercapitaKghabdia.setValue(entity.getApdcSstPercapitaKghabdia());
            txtApdcSstPercapitaKghabdia.setDisabled(false);
            txtApdcSulfatosPercapitaKghabdia.setValue(entity.getApdcSulfatosPercapitaKghabdia());
            txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
            txtCalculoAreaFinal.setValue(entity.getCalculoAreaFinal());
            txtCalculoAreaFinal.setDisabled(false);
            txtCaudalMaximoDiario.setValue(entity.getCaudalMaximoDiario());
            txtCaudalMaximoDiario.setDisabled(false);
            txtCaudalMaximoHorario.setValue(entity.getCaudalMaximoHorario());
            txtCaudalMaximoHorario.setDisabled(false);
            txtCaudalMaximoMensual.setValue(entity.getCaudalMaximoMensual());
            txtCaudalMaximoMensual.setDisabled(false);
            txtCcddDbo5AfluenteKgdia.setValue(entity.getCcddDbo5AfluenteKgdia());
            txtCcddDbo5AfluenteKgdia.setDisabled(false);
            txtCcddDqoAfluenteKgdia.setValue(entity.getCcddDqoAfluenteKgdia());
            txtCcddDqoAfluenteKgdia.setDisabled(false);
            txtCcddSstAfluenteKgdia.setValue(entity.getCcddSstAfluenteKgdia());
            txtCcddSstAfluenteKgdia.setDisabled(false);
            txtCcddTaTemperaturaAmbienteoc.setValue(entity.getCcddTaTemperaturaAmbienteoc());
            txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
            txtCcddTitemperaturaAfluenteoc.setValue(entity.getCcddTitemperaturaAfluenteoc());
            txtCcddTitemperaturaAfluenteoc.setDisabled(false);
            txtCdaColiformesFecalesUfc100ml.setValue(entity.getCdaColiformesFecalesUfc100ml());
            txtCdaColiformesFecalesUfc100ml.setDisabled(false);
            txtCdaDbomgl.setValue(entity.getCdaDbomgl());
            txtCdaDbomgl.setDisabled(false);
            txtCdaDqomlg.setValue(entity.getCdaDqomlg());
            txtCdaDqomlg.setDisabled(false);
            txtCdaEcoliUfc100Ml.setValue(entity.getCdaEcoliUfc100Ml());
            txtCdaEcoliUfc100Ml.setDisabled(false);
            txtCdaHuevosDeHelmintosHuevoslitro.setValue(entity.getCdaHuevosDeHelmintosHuevoslitro());
            txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
            txtCdaNitrogenoTotalmgl.setValue(entity.getCdaNitrogenoTotalmgl());
            txtCdaNitrogenoTotalmgl.setDisabled(false);
            txtCdaPh.setValue(entity.getCdaPh());
            txtCdaPh.setDisabled(false);
            txtCdaSstmgl.setValue(entity.getCdaSstmgl());
            txtCdaSstmgl.setDisabled(false);
            txtCdaSulfatosmgl.setValue(entity.getCdaSulfatosmgl());
            txtCdaSulfatosmgl.setDisabled(false);
            txtCdaTemperatura.setValue(entity.getCdaTemperatura());
            txtCdaTemperatura.setDisabled(false);
            txtCompania.setValue(entity.getCompania());
            txtCompania.setDisabled(false);
            txtDdAniocenso.setValue(entity.getDdAniocenso());
            txtDdAniocenso.setDisabled(false);
            txtDdAreaComercial.setValue(entity.getDdAreaComercial());
            txtDdAreaComercial.setDisabled(false);
            txtDdAreaIndustrial.setValue(entity.getDdAreaIndustrial());
            txtDdAreaIndustrial.setDisabled(false);
            txtDdAreaInfiltracionHas.setValue(entity.getDdAreaInfiltracionHas());
            txtDdAreaInfiltracionHas.setDisabled(false);
            txtDdAreaInstitucionales.setValue(entity.getDdAreaInstitucionales());
            txtDdAreaInstitucionales.setDisabled(false);
            txtDdCaudalDeAguasResidualesComerciales.setValue(entity.getDdCaudalDeAguasResidualesComerciales());
            txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
            txtDdCaudalDeAguasResidualesDomesticas.setValue(entity.getDdCaudalDeAguasResidualesDomesticas());
            txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
            txtDdCaudalDeAguasResidualesIndustriales.setValue(entity.getDdCaudalDeAguasResidualesIndustriales());
            txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
            txtDdCaudalDeAguasResidualesInstitucionales.setValue(entity.getDdCaudalDeAguasResidualesInstitucionales());
            txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
            txtDdCaudalDeInfiltracionLs.setValue(entity.getDdCaudalDeInfiltracionLs());
            txtDdCaudalDeInfiltracionLs.setDisabled(false);
            txtDdCaudalTotalDeAguasResiduales.setValue(entity.getDdCaudalTotalDeAguasResiduales());
            txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
            txtDdCenso2018.setValue(entity.getDdCenso2018());
            txtDdCenso2018.setDisabled(false);
            txtDdCoberturaDeAlcantarillado.setValue(entity.getDdCoberturaDeAlcantarillado());
            txtDdCoberturaDeAlcantarillado.setDisabled(false);
            txtDdDotacionNeta.setValue(entity.getDdDotacionNeta());
            txtDdDotacionNeta.setDisabled(false);
            txtDdFactorDeRetorno.setValue(entity.getDdFactorDeRetorno());
            txtDdFactorDeRetorno.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(entity.getDdFactorProduccionDeAguasResidualesComerciales());
            txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(entity.getDdFactorProduccionDeAguasResidualesIndustriales());
            txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(entity.getDdFactorProduccionDeAguasResidualesInstitucionales());
            txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
            txtDdInfiltracionLshas.setValue(entity.getDdInfiltracionLshas());
            txtDdInfiltracionLshas.setDisabled(false);
            txtDdMunicipio.setValue(entity.getDdMunicipio());
            txtDdMunicipio.setDisabled(false);
            txtDdNumeroDeHabitantesPorVivienda.setValue(entity.getDdNumeroDeHabitantesPorVivienda());
            txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
            txtDdNumeroDeUsuarios.setValue(entity.getDdNumeroDeUsuarios());
            txtDdNumeroDeUsuarios.setDisabled(false);
            txtDdPeriodoDeDisenio.setValue(entity.getDdPeriodoDeDisenio());
            txtDdPeriodoDeDisenio.setDisabled(false);
            txtDdPlanta.setValue(entity.getDdPlanta());
            txtDdPlanta.setDisabled(false);
            txtDdPoblacionActual.setValue(entity.getDdPoblacionActual());
            txtDdPoblacionActual.setDisabled(false);
            txtDdPoblacionEsperada.setValue(entity.getDdPoblacionEsperada());
            txtDdPoblacionEsperada.setDisabled(false);
            txtDdQmedioLs.setValue(entity.getDdQmedioLs());
            txtDdQmedioLs.setDisabled(false);
            txtDdTasaGeometrica.setValue(entity.getDdTasaGeometrica());
            txtDdTasaGeometrica.setDisabled(false);
            txtDdcCaudalDeCadaReactor.setValue(entity.getDdcCaudalDeCadaReactor());
            txtDdcCaudalDeCadaReactor.setDisabled(false);
            txtDdcCaudalDeDiseniols.setValue(entity.getDdcCaudalDeDiseniols());
            txtDdcCaudalDeDiseniols.setDisabled(false);
            txtDdcCaudalMaximols.setValue(entity.getDdcCaudalMaximols());
            txtDdcCaudalMaximols.setDisabled(false);
            txtDdcCaudalMediols.setValue(entity.getDdcCaudalMediols());
            txtDdcCaudalMediols.setDisabled(false);
            txtDdcDboMgl.setValue(entity.getDdcDboMgl());
            txtDdcDboMgl.setDisabled(false);
            txtDdcDqoMgl.setValue(entity.getDdcDqoMgl());
            txtDdcDqoMgl.setDisabled(false);
            txtDdcNumeroDeUnidades.setValue(entity.getDdcNumeroDeUnidades());
            txtDdcNumeroDeUnidades.setDisabled(false);
            txtDdcSstMgl.setValue(entity.getDdcSstMgl());
            txtDdcSstMgl.setDisabled(false);
            txtDistanciaLinderosParaarea.setValue(entity.getDistanciaLinderosParaarea());
            txtDistanciaLinderosParaarea.setDisabled(false);
            txtEstado.setValue(entity.getEstado());
            txtEstado.setDisabled(false);
            txtFechaCreacion.setValue(entity.getFechaCreacion());
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setValue(entity.getFechaModificacion());
            txtFechaModificacion.setDisabled(false);
            txtFmd.setValue(entity.getFmd());
            txtFmd.setDisabled(false);
            txtFmdCalcu.setValue(entity.getFmdCalcu());
            txtFmdCalcu.setDisabled(false);
            txtFmh.setValue(entity.getFmh());
            txtFmh.setDisabled(false);
            txtFmhCalcu.setValue(entity.getFmhCalcu());
            txtFmhCalcu.setDisabled(false);
            txtFmm.setValue(entity.getFmm());
            txtFmm.setDisabled(false);
            txtFmmCalcu.setValue(entity.getFmmCalcu());
            txtFmmCalcu.setDisabled(false);
            txtFpercoladorAlturaFalsoFondo.setValue(entity.getFpercoladorAlturaFalsoFondo());
            txtFpercoladorAlturaFalsoFondo.setDisabled(false);
            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setValue(entity.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro());
            txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setDisabled(false);
            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setValue(entity.getFpercoladorCargaHidraulicaAplicadaLM2Min());
            txtFpercoladorCargaHidraulicaAplicadaLM2Min.setDisabled(false);
            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setValue(entity.getFpercoladorCargaOrganicaAplicadaKgdbo5M3());
            txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setDisabled(false);
            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setValue(entity.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia());
            txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setDisabled(false);
            txtFpercoladorCaudalPorUnidadDeTratamiento.setValue(entity.getFpercoladorCaudalPorUnidadDeTratamiento());
            txtFpercoladorCaudalPorUnidadDeTratamiento.setDisabled(false);
            txtFpercoladorColiformesFecalesUfc100Ml.setValue(entity.getFpercoladorColiformesFecalesUfc100Ml());
            txtFpercoladorColiformesFecalesUfc100Ml.setDisabled(false);
            txtFpercoladorDbo5AfluenteKgDia.setValue(entity.getFpercoladorDbo5AfluenteKgDia());
            txtFpercoladorDbo5AfluenteKgDia.setDisabled(false);
            txtFpercoladorDbo5EfluenteMgL.setValue(entity.getFpercoladorDbo5EfluenteMgL());
            txtFpercoladorDbo5EfluenteMgL.setDisabled(false);
            txtFpercoladorDboMgL.setValue(entity.getFpercoladorDboMgL());
            txtFpercoladorDboMgL.setDisabled(false);
            txtFpercoladorDiametroM.setValue(entity.getFpercoladorDiametroM());
            txtFpercoladorDiametroM.setDisabled(false);
            txtFpercoladorDimensionAlturaUtilM.setValue(entity.getFpercoladorDimensionAlturaUtilM());
            txtFpercoladorDimensionAlturaUtilM.setDisabled(false);
            txtFpercoladorDqoAfluenteKgDia.setValue(entity.getFpercoladorDqoAfluenteKgDia());
            txtFpercoladorDqoAfluenteKgDia.setDisabled(false);
            txtFpercoladorDqoMgL.setValue(entity.getFpercoladorDqoMgL());
            txtFpercoladorDqoMgL.setDisabled(false);
            txtFpercoladorEColiUfc100Ml.setValue(entity.getFpercoladorEColiUfc100Ml());
            txtFpercoladorEColiUfc100Ml.setDisabled(false);
            txtFpercoladorEspesorDeLosaIntermediaM.setValue(entity.getFpercoladorEspesorDeLosaIntermediaM());
            txtFpercoladorEspesorDeLosaIntermediaM.setDisabled(false);
            txtFpercoladorEspesorDeLosaM.setValue(entity.getFpercoladorEspesorDeLosaM());
            txtFpercoladorEspesorDeLosaM.setDisabled(false);
            txtFpercoladorEspesorDeMurosM.setValue(entity.getFpercoladorEspesorDeMurosM());
            txtFpercoladorEspesorDeMurosM.setDisabled(false);
            txtFpercoladorFactorDeRecirculacion.setValue(entity.getFpercoladorFactorDeRecirculacion());
            txtFpercoladorFactorDeRecirculacion.setDisabled(false);
            txtFpercoladorFiltroAlturaDeExcavacionM.setValue(entity.getFpercoladorFiltroAlturaDeExcavacionM());
            txtFpercoladorFiltroAlturaDeExcavacionM.setDisabled(false);
            txtFpercoladorFiltroAlturaDeLechoM.setValue(entity.getFpercoladorFiltroAlturaDeLechoM());
            txtFpercoladorFiltroAlturaDeLechoM.setDisabled(false);
            txtFpercoladorFiltroAlturaTotalM.setValue(entity.getFpercoladorFiltroAlturaTotalM());
            txtFpercoladorFiltroAlturaTotalM.setDisabled(false);
            txtFpercoladorFiltroDiametroM.setValue(entity.getFpercoladorFiltroDiametroM());
            txtFpercoladorFiltroDiametroM.setDisabled(false);
            txtFpercoladorHuevosDeHelmintosHuevosLitro.setValue(entity.getFpercoladorHuevosDeHelmintosHuevosLitro());
            txtFpercoladorHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setValue(entity.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada());
            txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setDisabled(false);
            txtFpercoladorKATemperaturaDeDiseno.setValue(entity.getFpercoladorKATemperaturaDeDiseno());
            txtFpercoladorKATemperaturaDeDiseno.setDisabled(false);
            txtFpercoladorNitogenoTotalMgL.setValue(entity.getFpercoladorNitogenoTotalMgL());
            txtFpercoladorNitogenoTotalMgL.setDisabled(false);
            txtFpercoladorNumeroDeUnidades.setValue(entity.getFpercoladorNumeroDeUnidades());
            txtFpercoladorNumeroDeUnidades.setDisabled(false);
            txtFpercoladorPorcRemocionReqFiltroPercolador.setValue(entity.getFpercoladorPorcRemocionReqFiltroPercolador());
            txtFpercoladorPorcRemocionReqFiltroPercolador.setDisabled(false);
            txtFpercoladorProduccionDeLodosKgDia.setValue(entity.getFpercoladorProduccionDeLodosKgDia());
            txtFpercoladorProduccionDeLodosKgDia.setDisabled(false);
            txtFpercoladorProfundidad.setValue(entity.getFpercoladorProfundidad());
            txtFpercoladorProfundidad.setDisabled(false);
            txtFpercoladorQLS.setValue(entity.getFpercoladorQLS());
            txtFpercoladorQLS.setDisabled(false);
            txtFpercoladorSstAfluenteKgDia.setValue(entity.getFpercoladorSstAfluenteKgDia());
            txtFpercoladorSstAfluenteKgDia.setDisabled(false);
            txtFpercoladorSstMgL.setValue(entity.getFpercoladorSstMgL());
            txtFpercoladorSstMgL.setDisabled(false);
            txtFpercoladorSulfatosMgL.setValue(entity.getFpercoladorSulfatosMgL());
            txtFpercoladorSulfatosMgL.setDisabled(false);
            txtFpercoladorTemperaturaC.setValue(entity.getFpercoladorTemperaturaC());
            txtFpercoladorTemperaturaC.setDisabled(false);
            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setValue(entity.getFpercoladorVolumenRequeridoDeMedioFiltranteM3());
            txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
            txtPorcenAdministracion.setValue(entity.getPorcenAdministracion());
            txtPorcenAdministracion.setDisabled(false);
            txtPorcenImprevistos.setValue(entity.getPorcenImprevistos());
            txtPorcenImprevistos.setDisabled(false);
            txtPorcenIvaSobreUtilidad.setValue(entity.getPorcenIvaSobreUtilidad());
            txtPorcenIvaSobreUtilidad.setDisabled(false);
            txtPorcenUtilidad.setValue(entity.getPorcenUtilidad());
            txtPorcenUtilidad.setDisabled(false);
            txtSubtotalCostoOcv.setValue(entity.getSubtotalCostoOcv());
            txtSubtotalCostoOcv.setDisabled(false);
            txtSubtotalCostoOcvAdministracion.setValue(entity.getSubtotalCostoOcvAdministracion());
            txtSubtotalCostoOcvAdministracion.setDisabled(false);
            txtSubtotalCostoOcvImprevistos.setValue(entity.getSubtotalCostoOcvImprevistos());
            txtSubtotalCostoOcvImprevistos.setDisabled(false);
            txtSubtotalCostoOcvIvaEquipos.setValue(entity.getSubtotalCostoOcvIvaEquipos());
            txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(entity.getSubtotalCostoOcvIvaSobreUtilidad());
            txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
            txtSubtotalCostoOcvUtilidad.setValue(entity.getSubtotalCostoOcvUtilidad());
            txtSubtotalCostoOcvUtilidad.setDisabled(false);
            txtSubtotalRecursos.setValue(entity.getSubtotalRecursos());
            txtSubtotalRecursos.setDisabled(false);
            txtTipoTecnologia.setValue(entity.getTipoTecnologia());
            txtTipoTecnologia.setDisabled(false);
            txtTotalCostoOcvPrimerAnio.setValue(entity.getTotalCostoOcvPrimerAnio());
            txtTotalCostoOcvPrimerAnio.setDisabled(false);
            txtTotalCostoOcvPrimerProyectado.setValue(entity.getTotalCostoOcvPrimerProyectado());
            txtTotalCostoOcvPrimerProyectado.setDisabled(false);
            txtUsuarioDigitacion.setValue(entity.getUsuarioDigitacion());
            txtUsuarioDigitacion.setDisabled(false);
            txtTecnologiaTratamientoAguaId.setValue(entity.getTecnologiaTratamientoAguaId());
            txtTecnologiaTratamientoAguaId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedTecnologiaTratamientoAguaFiltroPercolador = (TecnologiaTratamientoAguaFiltroPercoladorDTO) (evt.getComponent()
                                                                                                               .getAttributes()
                                                                                                               .get("selectedTecnologiaTratamientoAguaFiltroPercolador"));
        txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getAlternativaStaId());
        txtAlternativaStaId.setDisabled(false);
        txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcColiformesFecalesPercapitaUfchabdia());
        txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
        txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcDbo5PercapitaKghabdia());
        txtApdcDbo5PercapitaKghabdia.setDisabled(false);
        txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcDqoPercapitaKghabdia());
        txtApdcDqoPercapitaKghabdia.setDisabled(false);
        txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcEcoliPercapitaUfchabdia());
        txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
        txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcHuevosHelmintosPercapitaHuevosl());
        txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
        txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcNitrogenoTotalPercapitaKghabdia());
        txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
        txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcSstPercapitaKghabdia());
        txtApdcSstPercapitaKghabdia.setDisabled(false);
        txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getApdcSulfatosPercapitaKghabdia());
        txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
        txtCalculoAreaFinal.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCalculoAreaFinal());
        txtCalculoAreaFinal.setDisabled(false);
        txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCaudalMaximoDiario());
        txtCaudalMaximoDiario.setDisabled(false);
        txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCaudalMaximoHorario());
        txtCaudalMaximoHorario.setDisabled(false);
        txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCaudalMaximoMensual());
        txtCaudalMaximoMensual.setDisabled(false);
        txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCcddDbo5AfluenteKgdia());
        txtCcddDbo5AfluenteKgdia.setDisabled(false);
        txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCcddDqoAfluenteKgdia());
        txtCcddDqoAfluenteKgdia.setDisabled(false);
        txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCcddSstAfluenteKgdia());
        txtCcddSstAfluenteKgdia.setDisabled(false);
        txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCcddTaTemperaturaAmbienteoc());
        txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
        txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCcddTitemperaturaAfluenteoc());
        txtCcddTitemperaturaAfluenteoc.setDisabled(false);
        txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaColiformesFecalesUfc100ml());
        txtCdaColiformesFecalesUfc100ml.setDisabled(false);
        txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaDbomgl());
        txtCdaDbomgl.setDisabled(false);
        txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaDqomlg());
        txtCdaDqomlg.setDisabled(false);
        txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaEcoliUfc100Ml());
        txtCdaEcoliUfc100Ml.setDisabled(false);
        txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaHuevosDeHelmintosHuevoslitro());
        txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
        txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaNitrogenoTotalmgl());
        txtCdaNitrogenoTotalmgl.setDisabled(false);
        txtCdaPh.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaPh());
        txtCdaPh.setDisabled(false);
        txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaSstmgl());
        txtCdaSstmgl.setDisabled(false);
        txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaSulfatosmgl());
        txtCdaSulfatosmgl.setDisabled(false);
        txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCdaTemperatura());
        txtCdaTemperatura.setDisabled(false);
        txtCompania.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getCompania());
        txtCompania.setDisabled(false);
        txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdAniocenso());
        txtDdAniocenso.setDisabled(false);
        txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdAreaComercial());
        txtDdAreaComercial.setDisabled(false);
        txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdAreaIndustrial());
        txtDdAreaIndustrial.setDisabled(false);
        txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdAreaInfiltracionHas());
        txtDdAreaInfiltracionHas.setDisabled(false);
        txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdAreaInstitucionales());
        txtDdAreaInstitucionales.setDisabled(false);
        txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalDeAguasResidualesComerciales());
        txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
        txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalDeAguasResidualesDomesticas());
        txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
        txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalDeAguasResidualesIndustriales());
        txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
        txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalDeAguasResidualesInstitucionales());
        txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalDeInfiltracionLs());
        txtDdCaudalDeInfiltracionLs.setDisabled(false);
        txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCaudalTotalDeAguasResiduales());
        txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
        txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCenso2018());
        txtDdCenso2018.setDisabled(false);
        txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdCoberturaDeAlcantarillado());
        txtDdCoberturaDeAlcantarillado.setDisabled(false);
        txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdDotacionNeta());
        txtDdDotacionNeta.setDisabled(false);
        txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdFactorDeRetorno());
        txtDdFactorDeRetorno.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdFactorProduccionDeAguasResidualesComerciales());
        txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdFactorProduccionDeAguasResidualesIndustriales());
        txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdFactorProduccionDeAguasResidualesInstitucionales());
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdInfiltracionLshas());
        txtDdInfiltracionLshas.setDisabled(false);
        txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdMunicipio());
        txtDdMunicipio.setDisabled(false);
        txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdNumeroDeHabitantesPorVivienda());
        txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
        txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdNumeroDeUsuarios());
        txtDdNumeroDeUsuarios.setDisabled(false);
        txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdPeriodoDeDisenio());
        txtDdPeriodoDeDisenio.setDisabled(false);
        txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdPlanta());
        txtDdPlanta.setDisabled(false);
        txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdPoblacionActual());
        txtDdPoblacionActual.setDisabled(false);
        txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdPoblacionEsperada());
        txtDdPoblacionEsperada.setDisabled(false);
        txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdQmedioLs());
        txtDdQmedioLs.setDisabled(false);
        txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdTasaGeometrica());
        txtDdTasaGeometrica.setDisabled(false);
        txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcCaudalDeCadaReactor());
        txtDdcCaudalDeCadaReactor.setDisabled(false);
        txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcCaudalDeDiseniols());
        txtDdcCaudalDeDiseniols.setDisabled(false);
        txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcCaudalMaximols());
        txtDdcCaudalMaximols.setDisabled(false);
        txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcCaudalMediols());
        txtDdcCaudalMediols.setDisabled(false);
        txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcDboMgl());
        txtDdcDboMgl.setDisabled(false);
        txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcDqoMgl());
        txtDdcDqoMgl.setDisabled(false);
        txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcNumeroDeUnidades());
        txtDdcNumeroDeUnidades.setDisabled(false);
        txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDdcSstMgl());
        txtDdcSstMgl.setDisabled(false);
        txtDistanciaLinderosParaarea.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getDistanciaLinderosParaarea());
        txtDistanciaLinderosParaarea.setDisabled(false);
        txtEstado.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtFmd.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmd());
        txtFmd.setDisabled(false);
        txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmdCalcu());
        txtFmdCalcu.setDisabled(false);
        txtFmh.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmh());
        txtFmh.setDisabled(false);
        txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmhCalcu());
        txtFmhCalcu.setDisabled(false);
        txtFmm.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmm());
        txtFmm.setDisabled(false);
        txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFmmCalcu());
        txtFmmCalcu.setDisabled(false);
        txtFpercoladorAlturaFalsoFondo.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorAlturaFalsoFondo());
        txtFpercoladorAlturaFalsoFondo.setDisabled(false);
        txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro());
        txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setDisabled(false);
        txtFpercoladorCargaHidraulicaAplicadaLM2Min.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorCargaHidraulicaAplicadaLM2Min());
        txtFpercoladorCargaHidraulicaAplicadaLM2Min.setDisabled(false);
        txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorCargaOrganicaAplicadaKgdbo5M3());
        txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setDisabled(false);
        txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia());
        txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setDisabled(false);
        txtFpercoladorCaudalPorUnidadDeTratamiento.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorCaudalPorUnidadDeTratamiento());
        txtFpercoladorCaudalPorUnidadDeTratamiento.setDisabled(false);
        txtFpercoladorColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorColiformesFecalesUfc100Ml());
        txtFpercoladorColiformesFecalesUfc100Ml.setDisabled(false);
        txtFpercoladorDbo5AfluenteKgDia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDbo5AfluenteKgDia());
        txtFpercoladorDbo5AfluenteKgDia.setDisabled(false);
        txtFpercoladorDbo5EfluenteMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDbo5EfluenteMgL());
        txtFpercoladorDbo5EfluenteMgL.setDisabled(false);
        txtFpercoladorDboMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDboMgL());
        txtFpercoladorDboMgL.setDisabled(false);
        txtFpercoladorDiametroM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDiametroM());
        txtFpercoladorDiametroM.setDisabled(false);
        txtFpercoladorDimensionAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDimensionAlturaUtilM());
        txtFpercoladorDimensionAlturaUtilM.setDisabled(false);
        txtFpercoladorDqoAfluenteKgDia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDqoAfluenteKgDia());
        txtFpercoladorDqoAfluenteKgDia.setDisabled(false);
        txtFpercoladorDqoMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorDqoMgL());
        txtFpercoladorDqoMgL.setDisabled(false);
        txtFpercoladorEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorEColiUfc100Ml());
        txtFpercoladorEColiUfc100Ml.setDisabled(false);
        txtFpercoladorEspesorDeLosaIntermediaM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorEspesorDeLosaIntermediaM());
        txtFpercoladorEspesorDeLosaIntermediaM.setDisabled(false);
        txtFpercoladorEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorEspesorDeLosaM());
        txtFpercoladorEspesorDeLosaM.setDisabled(false);
        txtFpercoladorEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorEspesorDeMurosM());
        txtFpercoladorEspesorDeMurosM.setDisabled(false);
        txtFpercoladorFactorDeRecirculacion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorFactorDeRecirculacion());
        txtFpercoladorFactorDeRecirculacion.setDisabled(false);
        txtFpercoladorFiltroAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorFiltroAlturaDeExcavacionM());
        txtFpercoladorFiltroAlturaDeExcavacionM.setDisabled(false);
        txtFpercoladorFiltroAlturaDeLechoM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorFiltroAlturaDeLechoM());
        txtFpercoladorFiltroAlturaDeLechoM.setDisabled(false);
        txtFpercoladorFiltroAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorFiltroAlturaTotalM());
        txtFpercoladorFiltroAlturaTotalM.setDisabled(false);
        txtFpercoladorFiltroDiametroM.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorFiltroDiametroM());
        txtFpercoladorFiltroDiametroM.setDisabled(false);
        txtFpercoladorHuevosDeHelmintosHuevosLitro.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorHuevosDeHelmintosHuevosLitro());
        txtFpercoladorHuevosDeHelmintosHuevosLitro.setDisabled(false);
        txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada());
        txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setDisabled(false);
        txtFpercoladorKATemperaturaDeDiseno.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorKATemperaturaDeDiseno());
        txtFpercoladorKATemperaturaDeDiseno.setDisabled(false);
        txtFpercoladorNitogenoTotalMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorNitogenoTotalMgL());
        txtFpercoladorNitogenoTotalMgL.setDisabled(false);
        txtFpercoladorNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorNumeroDeUnidades());
        txtFpercoladorNumeroDeUnidades.setDisabled(false);
        txtFpercoladorPorcRemocionReqFiltroPercolador.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorPorcRemocionReqFiltroPercolador());
        txtFpercoladorPorcRemocionReqFiltroPercolador.setDisabled(false);
        txtFpercoladorProduccionDeLodosKgDia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorProduccionDeLodosKgDia());
        txtFpercoladorProduccionDeLodosKgDia.setDisabled(false);
        txtFpercoladorProfundidad.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorProfundidad());
        txtFpercoladorProfundidad.setDisabled(false);
        txtFpercoladorQLS.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorQLS());
        txtFpercoladorQLS.setDisabled(false);
        txtFpercoladorSstAfluenteKgDia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorSstAfluenteKgDia());
        txtFpercoladorSstAfluenteKgDia.setDisabled(false);
        txtFpercoladorSstMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorSstMgL());
        txtFpercoladorSstMgL.setDisabled(false);
        txtFpercoladorSulfatosMgL.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorSulfatosMgL());
        txtFpercoladorSulfatosMgL.setDisabled(false);
        txtFpercoladorTemperaturaC.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorTemperaturaC());
        txtFpercoladorTemperaturaC.setDisabled(false);
        txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getFpercoladorVolumenRequeridoDeMedioFiltranteM3());
        txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
        txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getPorcenAdministracion());
        txtPorcenAdministracion.setDisabled(false);
        txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getPorcenImprevistos());
        txtPorcenImprevistos.setDisabled(false);
        txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getPorcenIvaSobreUtilidad());
        txtPorcenIvaSobreUtilidad.setDisabled(false);
        txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getPorcenUtilidad());
        txtPorcenUtilidad.setDisabled(false);
        txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcv());
        txtSubtotalCostoOcv.setDisabled(false);
        txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcvAdministracion());
        txtSubtotalCostoOcvAdministracion.setDisabled(false);
        txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcvImprevistos());
        txtSubtotalCostoOcvImprevistos.setDisabled(false);
        txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcvIvaEquipos());
        txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
        txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcvIvaSobreUtilidad());
        txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
        txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalCostoOcvUtilidad());
        txtSubtotalCostoOcvUtilidad.setDisabled(false);
        txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getSubtotalRecursos());
        txtSubtotalRecursos.setDisabled(false);
        txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getTipoTecnologia());
        txtTipoTecnologia.setDisabled(false);
        txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getTotalCostoOcvPrimerAnio());
        txtTotalCostoOcvPrimerAnio.setDisabled(false);
        txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getTotalCostoOcvPrimerProyectado());
        txtTotalCostoOcvPrimerProyectado.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaFiltroPercolador.getTecnologiaTratamientoAguaId());
        txtTecnologiaTratamientoAguaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaFiltroPercolador == null) &&
                    (entity == null)) {
                action_create();
            } else {
                action_modify();
            }

            data = null;
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_create() {
        try {
            entity = new TecnologiaTratamientoAguaFiltroPercolador();

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);

            entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
            entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(
                    txtApdcColiformesFecalesPercapitaUfchabdia));
            entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcDbo5PercapitaKghabdia));
            entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcDqoPercapitaKghabdia));
            entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(
                    txtApdcEcoliPercapitaUfchabdia));
            entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(
                    txtApdcHuevosHelmintosPercapitaHuevosl));
            entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcNitrogenoTotalPercapitaKghabdia));
            entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcSstPercapitaKghabdia));
            entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcSulfatosPercapitaKghabdia));
            entity.setCalculoAreaFinal(FacesUtils.checkDouble(
                    txtCalculoAreaFinal));
            entity.setCaudalMaximoDiario(FacesUtils.checkDouble(
                    txtCaudalMaximoDiario));
            entity.setCaudalMaximoHorario(FacesUtils.checkDouble(
                    txtCaudalMaximoHorario));
            entity.setCaudalMaximoMensual(FacesUtils.checkDouble(
                    txtCaudalMaximoMensual));
            entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddDbo5AfluenteKgdia));
            entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddDqoAfluenteKgdia));
            entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddSstAfluenteKgdia));
            entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(
                    txtCcddTaTemperaturaAmbienteoc));
            entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(
                    txtCcddTitemperaturaAfluenteoc));
            entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(
                    txtCdaColiformesFecalesUfc100ml));
            entity.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
            entity.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
            entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(
                    txtCdaEcoliUfc100Ml));
            entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(
                    txtCdaHuevosDeHelmintosHuevoslitro));
            entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(
                    txtCdaNitrogenoTotalmgl));
            entity.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
            entity.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
            entity.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
            entity.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
            entity.setDdAreaComercial(FacesUtils.checkDouble(txtDdAreaComercial));
            entity.setDdAreaIndustrial(FacesUtils.checkDouble(
                    txtDdAreaIndustrial));
            entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(
                    txtDdAreaInfiltracionHas));
            entity.setDdAreaInstitucionales(FacesUtils.checkDouble(
                    txtDdAreaInstitucionales));
            entity.setDdCaudalDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesComerciales));
            entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesDomesticas));
            entity.setDdCaudalDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesIndustriales));
            entity.setDdCaudalDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesInstitucionales));
            entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(
                    txtDdCaudalDeInfiltracionLs));
            entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(
                    txtDdCaudalTotalDeAguasResiduales));
            entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
            entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(
                    txtDdCoberturaDeAlcantarillado));
            entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
            entity.setDdFactorDeRetorno(FacesUtils.checkDouble(
                    txtDdFactorDeRetorno));
            entity.setDdFactorProduccionDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesComerciales));
            entity.setDdFactorProduccionDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesIndustriales));
            entity.setDdFactorProduccionDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesInstitucionales));
            entity.setDdInfiltracionLshas(FacesUtils.checkDouble(
                    txtDdInfiltracionLshas));
            entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
            entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(
                    txtDdNumeroDeHabitantesPorVivienda));
            entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(
                    txtDdNumeroDeUsuarios));
            entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(
                    txtDdPeriodoDeDisenio));
            entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
            entity.setDdPoblacionActual(FacesUtils.checkDouble(
                    txtDdPoblacionActual));
            entity.setDdPoblacionEsperada(FacesUtils.checkDouble(
                    txtDdPoblacionEsperada));
            entity.setDdQmedioLs(FacesUtils.checkDouble(txtDdQmedioLs));
            entity.setDdTasaGeometrica(FacesUtils.checkDouble(
                    txtDdTasaGeometrica));
            entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(
                    txtDdcCaudalDeCadaReactor));
            entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(
                    txtDdcCaudalDeDiseniols));
            entity.setDdcCaudalMaximols(FacesUtils.checkDouble(
                    txtDdcCaudalMaximols));
            entity.setDdcCaudalMediols(FacesUtils.checkDouble(
                    txtDdcCaudalMediols));
            entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
            entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
            entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(
                    txtDdcNumeroDeUnidades));
            entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
            entity.setDistanciaLinderosParaarea(FacesUtils.checkDouble(
                    txtDistanciaLinderosParaarea));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setFmd(FacesUtils.checkDouble(txtFmd));
            entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
            entity.setFmh(FacesUtils.checkDouble(txtFmh));
            entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
            entity.setFmm(FacesUtils.checkDouble(txtFmm));
            entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
            entity.setFpercoladorAlturaFalsoFondo(FacesUtils.checkDouble(
                    txtFpercoladorAlturaFalsoFondo));
            entity.setFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(FacesUtils.checkDouble(
                    txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro));
            entity.setFpercoladorCargaHidraulicaAplicadaLM2Min(FacesUtils.checkDouble(
                    txtFpercoladorCargaHidraulicaAplicadaLM2Min));
            entity.setFpercoladorCargaOrganicaAplicadaKgdbo5M3(FacesUtils.checkDouble(
                    txtFpercoladorCargaOrganicaAplicadaKgdbo5M3));
            entity.setFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(FacesUtils.checkDouble(
                    txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia));
            entity.setFpercoladorCaudalPorUnidadDeTratamiento(FacesUtils.checkDouble(
                    txtFpercoladorCaudalPorUnidadDeTratamiento));
            entity.setFpercoladorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtFpercoladorColiformesFecalesUfc100Ml));
            entity.setFpercoladorDbo5AfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorDbo5AfluenteKgDia));
            entity.setFpercoladorDbo5EfluenteMgL(FacesUtils.checkDouble(
                    txtFpercoladorDbo5EfluenteMgL));
            entity.setFpercoladorDboMgL(FacesUtils.checkDouble(
                    txtFpercoladorDboMgL));
            entity.setFpercoladorDiametroM(FacesUtils.checkDouble(
                    txtFpercoladorDiametroM));
            entity.setFpercoladorDimensionAlturaUtilM(FacesUtils.checkDouble(
                    txtFpercoladorDimensionAlturaUtilM));
            entity.setFpercoladorDqoAfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorDqoAfluenteKgDia));
            entity.setFpercoladorDqoMgL(FacesUtils.checkDouble(
                    txtFpercoladorDqoMgL));
            entity.setFpercoladorEColiUfc100Ml(FacesUtils.checkDouble(
                    txtFpercoladorEColiUfc100Ml));
            entity.setFpercoladorEspesorDeLosaIntermediaM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeLosaIntermediaM));
            entity.setFpercoladorEspesorDeLosaM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeLosaM));
            entity.setFpercoladorEspesorDeMurosM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeMurosM));
            entity.setFpercoladorFactorDeRecirculacion(FacesUtils.checkDouble(
                    txtFpercoladorFactorDeRecirculacion));
            entity.setFpercoladorFiltroAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaDeExcavacionM));
            entity.setFpercoladorFiltroAlturaDeLechoM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaDeLechoM));
            entity.setFpercoladorFiltroAlturaTotalM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaTotalM));
            entity.setFpercoladorFiltroDiametroM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroDiametroM));
            entity.setFpercoladorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtFpercoladorHuevosDeHelmintosHuevosLitro));
            entity.setFpercoladorKA20EnFuncionDeLaAlturaAdoptada(FacesUtils.checkDouble(
                    txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada));
            entity.setFpercoladorKATemperaturaDeDiseno(FacesUtils.checkDouble(
                    txtFpercoladorKATemperaturaDeDiseno));
            entity.setFpercoladorNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtFpercoladorNitogenoTotalMgL));
            entity.setFpercoladorNumeroDeUnidades(FacesUtils.checkDouble(
                    txtFpercoladorNumeroDeUnidades));
            entity.setFpercoladorPorcRemocionReqFiltroPercolador(FacesUtils.checkDouble(
                    txtFpercoladorPorcRemocionReqFiltroPercolador));
            entity.setFpercoladorProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtFpercoladorProduccionDeLodosKgDia));
            entity.setFpercoladorProfundidad(FacesUtils.checkDouble(
                    txtFpercoladorProfundidad));
            entity.setFpercoladorQLS(FacesUtils.checkDouble(txtFpercoladorQLS));
            entity.setFpercoladorSstAfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorSstAfluenteKgDia));
            entity.setFpercoladorSstMgL(FacesUtils.checkDouble(
                    txtFpercoladorSstMgL));
            entity.setFpercoladorSulfatosMgL(FacesUtils.checkDouble(
                    txtFpercoladorSulfatosMgL));
            entity.setFpercoladorTemperaturaC(FacesUtils.checkDouble(
                    txtFpercoladorTemperaturaC));
            entity.setFpercoladorVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(
                    txtFpercoladorVolumenRequeridoDeMedioFiltranteM3));
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    txtPorcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    txtPorcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtPorcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
            entity.setSubtotalCostoOcv(FacesUtils.checkDouble(
                    txtSubtotalCostoOcv));
            entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvAdministracion));
            entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvImprevistos));
            entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvIvaEquipos));
            entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvIvaSobreUtilidad));
            entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvUtilidad));
            entity.setSubtotalRecursos(FacesUtils.checkDouble(
                    txtSubtotalRecursos));
            entity.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
            entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            businessDelegator2View.saveTecnologiaTratamientoAguaFiltroPercolador(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
            action_clear();
        } catch (Exception e) {
            entity = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_modify() {
        try {
            if (entity == null) {
                Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaFiltroPercolador.getTecnologiaTratamientoAguaId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);
            }

            entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
            entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(
                    txtApdcColiformesFecalesPercapitaUfchabdia));
            entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcDbo5PercapitaKghabdia));
            entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcDqoPercapitaKghabdia));
            entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(
                    txtApdcEcoliPercapitaUfchabdia));
            entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(
                    txtApdcHuevosHelmintosPercapitaHuevosl));
            entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcNitrogenoTotalPercapitaKghabdia));
            entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcSstPercapitaKghabdia));
            entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(
                    txtApdcSulfatosPercapitaKghabdia));
            entity.setCalculoAreaFinal(FacesUtils.checkDouble(
                    txtCalculoAreaFinal));
            entity.setCaudalMaximoDiario(FacesUtils.checkDouble(
                    txtCaudalMaximoDiario));
            entity.setCaudalMaximoHorario(FacesUtils.checkDouble(
                    txtCaudalMaximoHorario));
            entity.setCaudalMaximoMensual(FacesUtils.checkDouble(
                    txtCaudalMaximoMensual));
            entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddDbo5AfluenteKgdia));
            entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddDqoAfluenteKgdia));
            entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(
                    txtCcddSstAfluenteKgdia));
            entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(
                    txtCcddTaTemperaturaAmbienteoc));
            entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(
                    txtCcddTitemperaturaAfluenteoc));
            entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(
                    txtCdaColiformesFecalesUfc100ml));
            entity.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
            entity.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
            entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(
                    txtCdaEcoliUfc100Ml));
            entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(
                    txtCdaHuevosDeHelmintosHuevoslitro));
            entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(
                    txtCdaNitrogenoTotalmgl));
            entity.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
            entity.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
            entity.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
            entity.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
            entity.setDdAreaComercial(FacesUtils.checkDouble(txtDdAreaComercial));
            entity.setDdAreaIndustrial(FacesUtils.checkDouble(
                    txtDdAreaIndustrial));
            entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(
                    txtDdAreaInfiltracionHas));
            entity.setDdAreaInstitucionales(FacesUtils.checkDouble(
                    txtDdAreaInstitucionales));
            entity.setDdCaudalDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesComerciales));
            entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesDomesticas));
            entity.setDdCaudalDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesIndustriales));
            entity.setDdCaudalDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    txtDdCaudalDeAguasResidualesInstitucionales));
            entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(
                    txtDdCaudalDeInfiltracionLs));
            entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(
                    txtDdCaudalTotalDeAguasResiduales));
            entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
            entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(
                    txtDdCoberturaDeAlcantarillado));
            entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
            entity.setDdFactorDeRetorno(FacesUtils.checkDouble(
                    txtDdFactorDeRetorno));
            entity.setDdFactorProduccionDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesComerciales));
            entity.setDdFactorProduccionDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesIndustriales));
            entity.setDdFactorProduccionDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    txtDdFactorProduccionDeAguasResidualesInstitucionales));
            entity.setDdInfiltracionLshas(FacesUtils.checkDouble(
                    txtDdInfiltracionLshas));
            entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
            entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(
                    txtDdNumeroDeHabitantesPorVivienda));
            entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(
                    txtDdNumeroDeUsuarios));
            entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(
                    txtDdPeriodoDeDisenio));
            entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
            entity.setDdPoblacionActual(FacesUtils.checkDouble(
                    txtDdPoblacionActual));
            entity.setDdPoblacionEsperada(FacesUtils.checkDouble(
                    txtDdPoblacionEsperada));
            entity.setDdQmedioLs(FacesUtils.checkDouble(txtDdQmedioLs));
            entity.setDdTasaGeometrica(FacesUtils.checkDouble(
                    txtDdTasaGeometrica));
            entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(
                    txtDdcCaudalDeCadaReactor));
            entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(
                    txtDdcCaudalDeDiseniols));
            entity.setDdcCaudalMaximols(FacesUtils.checkDouble(
                    txtDdcCaudalMaximols));
            entity.setDdcCaudalMediols(FacesUtils.checkDouble(
                    txtDdcCaudalMediols));
            entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
            entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
            entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(
                    txtDdcNumeroDeUnidades));
            entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
            entity.setDistanciaLinderosParaarea(FacesUtils.checkDouble(
                    txtDistanciaLinderosParaarea));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setFmd(FacesUtils.checkDouble(txtFmd));
            entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
            entity.setFmh(FacesUtils.checkDouble(txtFmh));
            entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
            entity.setFmm(FacesUtils.checkDouble(txtFmm));
            entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
            entity.setFpercoladorAlturaFalsoFondo(FacesUtils.checkDouble(
                    txtFpercoladorAlturaFalsoFondo));
            entity.setFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(FacesUtils.checkDouble(
                    txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro));
            entity.setFpercoladorCargaHidraulicaAplicadaLM2Min(FacesUtils.checkDouble(
                    txtFpercoladorCargaHidraulicaAplicadaLM2Min));
            entity.setFpercoladorCargaOrganicaAplicadaKgdbo5M3(FacesUtils.checkDouble(
                    txtFpercoladorCargaOrganicaAplicadaKgdbo5M3));
            entity.setFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(FacesUtils.checkDouble(
                    txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia));
            entity.setFpercoladorCaudalPorUnidadDeTratamiento(FacesUtils.checkDouble(
                    txtFpercoladorCaudalPorUnidadDeTratamiento));
            entity.setFpercoladorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtFpercoladorColiformesFecalesUfc100Ml));
            entity.setFpercoladorDbo5AfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorDbo5AfluenteKgDia));
            entity.setFpercoladorDbo5EfluenteMgL(FacesUtils.checkDouble(
                    txtFpercoladorDbo5EfluenteMgL));
            entity.setFpercoladorDboMgL(FacesUtils.checkDouble(
                    txtFpercoladorDboMgL));
            entity.setFpercoladorDiametroM(FacesUtils.checkDouble(
                    txtFpercoladorDiametroM));
            entity.setFpercoladorDimensionAlturaUtilM(FacesUtils.checkDouble(
                    txtFpercoladorDimensionAlturaUtilM));
            entity.setFpercoladorDqoAfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorDqoAfluenteKgDia));
            entity.setFpercoladorDqoMgL(FacesUtils.checkDouble(
                    txtFpercoladorDqoMgL));
            entity.setFpercoladorEColiUfc100Ml(FacesUtils.checkDouble(
                    txtFpercoladorEColiUfc100Ml));
            entity.setFpercoladorEspesorDeLosaIntermediaM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeLosaIntermediaM));
            entity.setFpercoladorEspesorDeLosaM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeLosaM));
            entity.setFpercoladorEspesorDeMurosM(FacesUtils.checkDouble(
                    txtFpercoladorEspesorDeMurosM));
            entity.setFpercoladorFactorDeRecirculacion(FacesUtils.checkDouble(
                    txtFpercoladorFactorDeRecirculacion));
            entity.setFpercoladorFiltroAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaDeExcavacionM));
            entity.setFpercoladorFiltroAlturaDeLechoM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaDeLechoM));
            entity.setFpercoladorFiltroAlturaTotalM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroAlturaTotalM));
            entity.setFpercoladorFiltroDiametroM(FacesUtils.checkDouble(
                    txtFpercoladorFiltroDiametroM));
            entity.setFpercoladorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtFpercoladorHuevosDeHelmintosHuevosLitro));
            entity.setFpercoladorKA20EnFuncionDeLaAlturaAdoptada(FacesUtils.checkDouble(
                    txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada));
            entity.setFpercoladorKATemperaturaDeDiseno(FacesUtils.checkDouble(
                    txtFpercoladorKATemperaturaDeDiseno));
            entity.setFpercoladorNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtFpercoladorNitogenoTotalMgL));
            entity.setFpercoladorNumeroDeUnidades(FacesUtils.checkDouble(
                    txtFpercoladorNumeroDeUnidades));
            entity.setFpercoladorPorcRemocionReqFiltroPercolador(FacesUtils.checkDouble(
                    txtFpercoladorPorcRemocionReqFiltroPercolador));
            entity.setFpercoladorProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtFpercoladorProduccionDeLodosKgDia));
            entity.setFpercoladorProfundidad(FacesUtils.checkDouble(
                    txtFpercoladorProfundidad));
            entity.setFpercoladorQLS(FacesUtils.checkDouble(txtFpercoladorQLS));
            entity.setFpercoladorSstAfluenteKgDia(FacesUtils.checkDouble(
                    txtFpercoladorSstAfluenteKgDia));
            entity.setFpercoladorSstMgL(FacesUtils.checkDouble(
                    txtFpercoladorSstMgL));
            entity.setFpercoladorSulfatosMgL(FacesUtils.checkDouble(
                    txtFpercoladorSulfatosMgL));
            entity.setFpercoladorTemperaturaC(FacesUtils.checkDouble(
                    txtFpercoladorTemperaturaC));
            entity.setFpercoladorVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(
                    txtFpercoladorVolumenRequeridoDeMedioFiltranteM3));
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    txtPorcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    txtPorcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtPorcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
            entity.setSubtotalCostoOcv(FacesUtils.checkDouble(
                    txtSubtotalCostoOcv));
            entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvAdministracion));
            entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvImprevistos));
            entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvIvaEquipos));
            entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvIvaSobreUtilidad));
            entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(
                    txtSubtotalCostoOcvUtilidad));
            entity.setSubtotalRecursos(FacesUtils.checkDouble(
                    txtSubtotalRecursos));
            entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            businessDelegator2View.updateTecnologiaTratamientoAguaFiltroPercolador(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaFiltroPercolador = (TecnologiaTratamientoAguaFiltroPercoladorDTO) (evt.getComponent()
                                                                                                                   .getAttributes()
                                                                                                                   .get("selectedTecnologiaTratamientoAguaFiltroPercolador"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaFiltroPercolador.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegator2View.deleteTecnologiaTratamientoAguaFiltroPercolador(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
            action_clear();
            data = null;
        } catch (Exception e) {
            throw e;
        }
    }

    public String action_closeDialog() {
        setShowDialog(false);
        action_clear();

        return "";
    }

    public String actionDeleteDataTableEditable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaFiltroPercolador = (TecnologiaTratamientoAguaFiltroPercoladorDTO) (evt.getComponent()
                                                                                                                   .getAttributes()
                                                                                                                   .get("selectedTecnologiaTratamientoAguaFiltroPercolador"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaFiltroPercolador.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaFiltroPercolador(entity);
            data.remove(selectedTecnologiaTratamientoAguaFiltroPercolador);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
            action_clear();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_modifyWitDTO(Long alternativaStaId,
        Double apdcColiformesFecalesPercapitaUfchabdia,
        Double apdcDbo5PercapitaKghabdia, Double apdcDqoPercapitaKghabdia,
        Double apdcEcoliPercapitaUfchabdia,
        Double apdcHuevosHelmintosPercapitaHuevosl,
        Double apdcNitrogenoTotalPercapitaKghabdia,
        Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia,
        Double calculoAreaFinal, Double caudalMaximoDiario,
        Double caudalMaximoHorario, Double caudalMaximoMensual,
        Double ccddDbo5AfluenteKgdia, Double ccddDqoAfluenteKgdia,
        Double ccddSstAfluenteKgdia, Double ccddTaTemperaturaAmbienteoc,
        Double ccddTitemperaturaAfluenteoc,
        Double cdaColiformesFecalesUfc100ml, Double cdaDbomgl,
        Double cdaDqomlg, Double cdaEcoliUfc100Ml,
        Double cdaHuevosDeHelmintosHuevoslitro, Double cdaNitrogenoTotalmgl,
        Double cdaPh, Double cdaSstmgl, Double cdaSulfatosmgl,
        Double cdaTemperatura, Long compania, Double ddAniocenso,
        Double ddAreaComercial, Double ddAreaIndustrial,
        Double ddAreaInfiltracionHas, Double ddAreaInstitucionales,
        Double ddCaudalDeAguasResidualesComerciales,
        Double ddCaudalDeAguasResidualesDomesticas,
        Double ddCaudalDeAguasResidualesIndustriales,
        Double ddCaudalDeAguasResidualesInstitucionales,
        Double ddCaudalDeInfiltracionLs, Double ddCaudalTotalDeAguasResiduales,
        Double ddCenso2018, Double ddCoberturaDeAlcantarillado,
        Double ddDotacionNeta, Double ddFactorDeRetorno,
        Double ddFactorProduccionDeAguasResidualesComerciales,
        Double ddFactorProduccionDeAguasResidualesIndustriales,
        Double ddFactorProduccionDeAguasResidualesInstitucionales,
        Double ddInfiltracionLshas, String ddMunicipio,
        Double ddNumeroDeHabitantesPorVivienda, Double ddNumeroDeUsuarios,
        Double ddPeriodoDeDisenio, String ddPlanta, Double ddPoblacionActual,
        Double ddPoblacionEsperada, Double ddQmedioLs, Double ddTasaGeometrica,
        Double ddcCaudalDeCadaReactor, Double ddcCaudalDeDiseniols,
        Double ddcCaudalMaximols, Double ddcCaudalMediols, Double ddcDboMgl,
        Double ddcDqoMgl, Double ddcNumeroDeUnidades, Double ddcSstMgl,
        Double distanciaLinderosParaarea, String estado, Date fechaCreacion,
        Date fechaModificacion, Double fmd, Double fmdCalcu, Double fmh,
        Double fmhCalcu, Double fmm, Double fmmCalcu,
        Double fpercoladorAlturaFalsoFondo,
        Double fpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro,
        Double fpercoladorCargaHidraulicaAplicadaLM2Min,
        Double fpercoladorCargaOrganicaAplicadaKgdbo5M3,
        Double fpercoladorCargaOrganicaUnidadKgdbo5M3Dia,
        Double fpercoladorCaudalPorUnidadDeTratamiento,
        Double fpercoladorColiformesFecalesUfc100Ml,
        Double fpercoladorDbo5AfluenteKgDia, Double fpercoladorDbo5EfluenteMgL,
        Double fpercoladorDboMgL, Double fpercoladorDiametroM,
        Double fpercoladorDimensionAlturaUtilM,
        Double fpercoladorDqoAfluenteKgDia, Double fpercoladorDqoMgL,
        Double fpercoladorEColiUfc100Ml,
        Double fpercoladorEspesorDeLosaIntermediaM,
        Double fpercoladorEspesorDeLosaM, Double fpercoladorEspesorDeMurosM,
        Double fpercoladorFactorDeRecirculacion,
        Double fpercoladorFiltroAlturaDeExcavacionM,
        Double fpercoladorFiltroAlturaDeLechoM,
        Double fpercoladorFiltroAlturaTotalM,
        Double fpercoladorFiltroDiametroM,
        Double fpercoladorHuevosDeHelmintosHuevosLitro,
        Double fpercoladorKA20EnFuncionDeLaAlturaAdoptada,
        Double fpercoladorKATemperaturaDeDiseno,
        Double fpercoladorNitogenoTotalMgL, Double fpercoladorNumeroDeUnidades,
        Double fpercoladorPorcRemocionReqFiltroPercolador,
        Double fpercoladorProduccionDeLodosKgDia,
        Double fpercoladorProfundidad, Double fpercoladorQLS,
        Double fpercoladorSstAfluenteKgDia, Double fpercoladorSstMgL,
        Double fpercoladorSulfatosMgL, Double fpercoladorTemperaturaC,
        Double fpercoladorVolumenRequeridoDeMedioFiltranteM3,
        Double porcenAdministracion, Double porcenImprevistos,
        Double porcenIvaSobreUtilidad, Double porcenUtilidad,
        Double subtotalCostoOcv, Double subtotalCostoOcvAdministracion,
        Double subtotalCostoOcvImprevistos, Double subtotalCostoOcvIvaEquipos,
        Double subtotalCostoOcvIvaSobreUtilidad,
        Double subtotalCostoOcvUtilidad, Double subtotalRecursos,
        Long tecnologiaTratamientoAguaId, String tipoTecnologia,
        Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado,
        Long usuarioDigitacion) throws Exception {
        try {
            entity.setAlternativaStaId(FacesUtils.checkLong(alternativaStaId));
            entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(
                    apdcColiformesFecalesPercapitaUfchabdia));
            entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(
                    apdcDbo5PercapitaKghabdia));
            entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(
                    apdcDqoPercapitaKghabdia));
            entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(
                    apdcEcoliPercapitaUfchabdia));
            entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(
                    apdcHuevosHelmintosPercapitaHuevosl));
            entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(
                    apdcNitrogenoTotalPercapitaKghabdia));
            entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(
                    apdcSstPercapitaKghabdia));
            entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(
                    apdcSulfatosPercapitaKghabdia));
            entity.setCalculoAreaFinal(FacesUtils.checkDouble(calculoAreaFinal));
            entity.setCaudalMaximoDiario(FacesUtils.checkDouble(
                    caudalMaximoDiario));
            entity.setCaudalMaximoHorario(FacesUtils.checkDouble(
                    caudalMaximoHorario));
            entity.setCaudalMaximoMensual(FacesUtils.checkDouble(
                    caudalMaximoMensual));
            entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(
                    ccddDbo5AfluenteKgdia));
            entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(
                    ccddDqoAfluenteKgdia));
            entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(
                    ccddSstAfluenteKgdia));
            entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(
                    ccddTaTemperaturaAmbienteoc));
            entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(
                    ccddTitemperaturaAfluenteoc));
            entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(
                    cdaColiformesFecalesUfc100ml));
            entity.setCdaDbomgl(FacesUtils.checkDouble(cdaDbomgl));
            entity.setCdaDqomlg(FacesUtils.checkDouble(cdaDqomlg));
            entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(cdaEcoliUfc100Ml));
            entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(
                    cdaHuevosDeHelmintosHuevoslitro));
            entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(
                    cdaNitrogenoTotalmgl));
            entity.setCdaPh(FacesUtils.checkDouble(cdaPh));
            entity.setCdaSstmgl(FacesUtils.checkDouble(cdaSstmgl));
            entity.setCdaSulfatosmgl(FacesUtils.checkDouble(cdaSulfatosmgl));
            entity.setCdaTemperatura(FacesUtils.checkDouble(cdaTemperatura));
            entity.setCompania(FacesUtils.checkLong(compania));
            entity.setDdAniocenso(FacesUtils.checkDouble(ddAniocenso));
            entity.setDdAreaComercial(FacesUtils.checkDouble(ddAreaComercial));
            entity.setDdAreaIndustrial(FacesUtils.checkDouble(ddAreaIndustrial));
            entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(
                    ddAreaInfiltracionHas));
            entity.setDdAreaInstitucionales(FacesUtils.checkDouble(
                    ddAreaInstitucionales));
            entity.setDdCaudalDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    ddCaudalDeAguasResidualesComerciales));
            entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(
                    ddCaudalDeAguasResidualesDomesticas));
            entity.setDdCaudalDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    ddCaudalDeAguasResidualesIndustriales));
            entity.setDdCaudalDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    ddCaudalDeAguasResidualesInstitucionales));
            entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(
                    ddCaudalDeInfiltracionLs));
            entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(
                    ddCaudalTotalDeAguasResiduales));
            entity.setDdCenso2018(FacesUtils.checkDouble(ddCenso2018));
            entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(
                    ddCoberturaDeAlcantarillado));
            entity.setDdDotacionNeta(FacesUtils.checkDouble(ddDotacionNeta));
            entity.setDdFactorDeRetorno(FacesUtils.checkDouble(
                    ddFactorDeRetorno));
            entity.setDdFactorProduccionDeAguasResidualesComerciales(FacesUtils.checkDouble(
                    ddFactorProduccionDeAguasResidualesComerciales));
            entity.setDdFactorProduccionDeAguasResidualesIndustriales(FacesUtils.checkDouble(
                    ddFactorProduccionDeAguasResidualesIndustriales));
            entity.setDdFactorProduccionDeAguasResidualesInstitucionales(FacesUtils.checkDouble(
                    ddFactorProduccionDeAguasResidualesInstitucionales));
            entity.setDdInfiltracionLshas(FacesUtils.checkDouble(
                    ddInfiltracionLshas));
            entity.setDdMunicipio(FacesUtils.checkString(ddMunicipio));
            entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(
                    ddNumeroDeHabitantesPorVivienda));
            entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(
                    ddNumeroDeUsuarios));
            entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(
                    ddPeriodoDeDisenio));
            entity.setDdPlanta(FacesUtils.checkString(ddPlanta));
            entity.setDdPoblacionActual(FacesUtils.checkDouble(
                    ddPoblacionActual));
            entity.setDdPoblacionEsperada(FacesUtils.checkDouble(
                    ddPoblacionEsperada));
            entity.setDdQmedioLs(FacesUtils.checkDouble(ddQmedioLs));
            entity.setDdTasaGeometrica(FacesUtils.checkDouble(ddTasaGeometrica));
            entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(
                    ddcCaudalDeCadaReactor));
            entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(
                    ddcCaudalDeDiseniols));
            entity.setDdcCaudalMaximols(FacesUtils.checkDouble(
                    ddcCaudalMaximols));
            entity.setDdcCaudalMediols(FacesUtils.checkDouble(ddcCaudalMediols));
            entity.setDdcDboMgl(FacesUtils.checkDouble(ddcDboMgl));
            entity.setDdcDqoMgl(FacesUtils.checkDouble(ddcDqoMgl));
            entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(
                    ddcNumeroDeUnidades));
            entity.setDdcSstMgl(FacesUtils.checkDouble(ddcSstMgl));
            entity.setDistanciaLinderosParaarea(FacesUtils.checkDouble(
                    distanciaLinderosParaarea));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setFmd(FacesUtils.checkDouble(fmd));
            entity.setFmdCalcu(FacesUtils.checkDouble(fmdCalcu));
            entity.setFmh(FacesUtils.checkDouble(fmh));
            entity.setFmhCalcu(FacesUtils.checkDouble(fmhCalcu));
            entity.setFmm(FacesUtils.checkDouble(fmm));
            entity.setFmmCalcu(FacesUtils.checkDouble(fmmCalcu));
            entity.setFpercoladorAlturaFalsoFondo(FacesUtils.checkDouble(
                    fpercoladorAlturaFalsoFondo));
            entity.setFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(FacesUtils.checkDouble(
                    fpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro));
            entity.setFpercoladorCargaHidraulicaAplicadaLM2Min(FacesUtils.checkDouble(
                    fpercoladorCargaHidraulicaAplicadaLM2Min));
            entity.setFpercoladorCargaOrganicaAplicadaKgdbo5M3(FacesUtils.checkDouble(
                    fpercoladorCargaOrganicaAplicadaKgdbo5M3));
            entity.setFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(FacesUtils.checkDouble(
                    fpercoladorCargaOrganicaUnidadKgdbo5M3Dia));
            entity.setFpercoladorCaudalPorUnidadDeTratamiento(FacesUtils.checkDouble(
                    fpercoladorCaudalPorUnidadDeTratamiento));
            entity.setFpercoladorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    fpercoladorColiformesFecalesUfc100Ml));
            entity.setFpercoladorDbo5AfluenteKgDia(FacesUtils.checkDouble(
                    fpercoladorDbo5AfluenteKgDia));
            entity.setFpercoladorDbo5EfluenteMgL(FacesUtils.checkDouble(
                    fpercoladorDbo5EfluenteMgL));
            entity.setFpercoladorDboMgL(FacesUtils.checkDouble(
                    fpercoladorDboMgL));
            entity.setFpercoladorDiametroM(FacesUtils.checkDouble(
                    fpercoladorDiametroM));
            entity.setFpercoladorDimensionAlturaUtilM(FacesUtils.checkDouble(
                    fpercoladorDimensionAlturaUtilM));
            entity.setFpercoladorDqoAfluenteKgDia(FacesUtils.checkDouble(
                    fpercoladorDqoAfluenteKgDia));
            entity.setFpercoladorDqoMgL(FacesUtils.checkDouble(
                    fpercoladorDqoMgL));
            entity.setFpercoladorEColiUfc100Ml(FacesUtils.checkDouble(
                    fpercoladorEColiUfc100Ml));
            entity.setFpercoladorEspesorDeLosaIntermediaM(FacesUtils.checkDouble(
                    fpercoladorEspesorDeLosaIntermediaM));
            entity.setFpercoladorEspesorDeLosaM(FacesUtils.checkDouble(
                    fpercoladorEspesorDeLosaM));
            entity.setFpercoladorEspesorDeMurosM(FacesUtils.checkDouble(
                    fpercoladorEspesorDeMurosM));
            entity.setFpercoladorFactorDeRecirculacion(FacesUtils.checkDouble(
                    fpercoladorFactorDeRecirculacion));
            entity.setFpercoladorFiltroAlturaDeExcavacionM(FacesUtils.checkDouble(
                    fpercoladorFiltroAlturaDeExcavacionM));
            entity.setFpercoladorFiltroAlturaDeLechoM(FacesUtils.checkDouble(
                    fpercoladorFiltroAlturaDeLechoM));
            entity.setFpercoladorFiltroAlturaTotalM(FacesUtils.checkDouble(
                    fpercoladorFiltroAlturaTotalM));
            entity.setFpercoladorFiltroDiametroM(FacesUtils.checkDouble(
                    fpercoladorFiltroDiametroM));
            entity.setFpercoladorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    fpercoladorHuevosDeHelmintosHuevosLitro));
            entity.setFpercoladorKA20EnFuncionDeLaAlturaAdoptada(FacesUtils.checkDouble(
                    fpercoladorKA20EnFuncionDeLaAlturaAdoptada));
            entity.setFpercoladorKATemperaturaDeDiseno(FacesUtils.checkDouble(
                    fpercoladorKATemperaturaDeDiseno));
            entity.setFpercoladorNitogenoTotalMgL(FacesUtils.checkDouble(
                    fpercoladorNitogenoTotalMgL));
            entity.setFpercoladorNumeroDeUnidades(FacesUtils.checkDouble(
                    fpercoladorNumeroDeUnidades));
            entity.setFpercoladorPorcRemocionReqFiltroPercolador(FacesUtils.checkDouble(
                    fpercoladorPorcRemocionReqFiltroPercolador));
            entity.setFpercoladorProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    fpercoladorProduccionDeLodosKgDia));
            entity.setFpercoladorProfundidad(FacesUtils.checkDouble(
                    fpercoladorProfundidad));
            entity.setFpercoladorQLS(FacesUtils.checkDouble(fpercoladorQLS));
            entity.setFpercoladorSstAfluenteKgDia(FacesUtils.checkDouble(
                    fpercoladorSstAfluenteKgDia));
            entity.setFpercoladorSstMgL(FacesUtils.checkDouble(
                    fpercoladorSstMgL));
            entity.setFpercoladorSulfatosMgL(FacesUtils.checkDouble(
                    fpercoladorSulfatosMgL));
            entity.setFpercoladorTemperaturaC(FacesUtils.checkDouble(
                    fpercoladorTemperaturaC));
            entity.setFpercoladorVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(
                    fpercoladorVolumenRequeridoDeMedioFiltranteM3));
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    porcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    porcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    porcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(porcenUtilidad));
            entity.setSubtotalCostoOcv(FacesUtils.checkDouble(subtotalCostoOcv));
            entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(
                    subtotalCostoOcvAdministracion));
            entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(
                    subtotalCostoOcvImprevistos));
            entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(
                    subtotalCostoOcvIvaEquipos));
            entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(
                    subtotalCostoOcvIvaSobreUtilidad));
            entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(
                    subtotalCostoOcvUtilidad));
            entity.setSubtotalRecursos(FacesUtils.checkDouble(subtotalRecursos));
            entity.setTipoTecnologia(FacesUtils.checkString(tipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    totalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    totalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
            businessDelegator2View.updateTecnologiaTratamientoAguaFiltroPercolador(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaFiltroPercoladorView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtAlternativaStaId() {
        return txtAlternativaStaId;
    }

    public void setTxtAlternativaStaId(InputText txtAlternativaStaId) {
        this.txtAlternativaStaId = txtAlternativaStaId;
    }

    public InputText getTxtApdcColiformesFecalesPercapitaUfchabdia() {
        return txtApdcColiformesFecalesPercapitaUfchabdia;
    }

    public void setTxtApdcColiformesFecalesPercapitaUfchabdia(
        InputText txtApdcColiformesFecalesPercapitaUfchabdia) {
        this.txtApdcColiformesFecalesPercapitaUfchabdia = txtApdcColiformesFecalesPercapitaUfchabdia;
    }

    public InputText getTxtApdcDbo5PercapitaKghabdia() {
        return txtApdcDbo5PercapitaKghabdia;
    }

    public void setTxtApdcDbo5PercapitaKghabdia(
        InputText txtApdcDbo5PercapitaKghabdia) {
        this.txtApdcDbo5PercapitaKghabdia = txtApdcDbo5PercapitaKghabdia;
    }

    public InputText getTxtApdcDqoPercapitaKghabdia() {
        return txtApdcDqoPercapitaKghabdia;
    }

    public void setTxtApdcDqoPercapitaKghabdia(
        InputText txtApdcDqoPercapitaKghabdia) {
        this.txtApdcDqoPercapitaKghabdia = txtApdcDqoPercapitaKghabdia;
    }

    public InputText getTxtApdcEcoliPercapitaUfchabdia() {
        return txtApdcEcoliPercapitaUfchabdia;
    }

    public void setTxtApdcEcoliPercapitaUfchabdia(
        InputText txtApdcEcoliPercapitaUfchabdia) {
        this.txtApdcEcoliPercapitaUfchabdia = txtApdcEcoliPercapitaUfchabdia;
    }

    public InputText getTxtApdcHuevosHelmintosPercapitaHuevosl() {
        return txtApdcHuevosHelmintosPercapitaHuevosl;
    }

    public void setTxtApdcHuevosHelmintosPercapitaHuevosl(
        InputText txtApdcHuevosHelmintosPercapitaHuevosl) {
        this.txtApdcHuevosHelmintosPercapitaHuevosl = txtApdcHuevosHelmintosPercapitaHuevosl;
    }

    public InputText getTxtApdcNitrogenoTotalPercapitaKghabdia() {
        return txtApdcNitrogenoTotalPercapitaKghabdia;
    }

    public void setTxtApdcNitrogenoTotalPercapitaKghabdia(
        InputText txtApdcNitrogenoTotalPercapitaKghabdia) {
        this.txtApdcNitrogenoTotalPercapitaKghabdia = txtApdcNitrogenoTotalPercapitaKghabdia;
    }

    public InputText getTxtApdcSstPercapitaKghabdia() {
        return txtApdcSstPercapitaKghabdia;
    }

    public void setTxtApdcSstPercapitaKghabdia(
        InputText txtApdcSstPercapitaKghabdia) {
        this.txtApdcSstPercapitaKghabdia = txtApdcSstPercapitaKghabdia;
    }

    public InputText getTxtApdcSulfatosPercapitaKghabdia() {
        return txtApdcSulfatosPercapitaKghabdia;
    }

    public void setTxtApdcSulfatosPercapitaKghabdia(
        InputText txtApdcSulfatosPercapitaKghabdia) {
        this.txtApdcSulfatosPercapitaKghabdia = txtApdcSulfatosPercapitaKghabdia;
    }

    public InputText getTxtCalculoAreaFinal() {
        return txtCalculoAreaFinal;
    }

    public void setTxtCalculoAreaFinal(InputText txtCalculoAreaFinal) {
        this.txtCalculoAreaFinal = txtCalculoAreaFinal;
    }

    public InputText getTxtCaudalMaximoDiario() {
        return txtCaudalMaximoDiario;
    }

    public void setTxtCaudalMaximoDiario(InputText txtCaudalMaximoDiario) {
        this.txtCaudalMaximoDiario = txtCaudalMaximoDiario;
    }

    public InputText getTxtCaudalMaximoHorario() {
        return txtCaudalMaximoHorario;
    }

    public void setTxtCaudalMaximoHorario(InputText txtCaudalMaximoHorario) {
        this.txtCaudalMaximoHorario = txtCaudalMaximoHorario;
    }

    public InputText getTxtCaudalMaximoMensual() {
        return txtCaudalMaximoMensual;
    }

    public void setTxtCaudalMaximoMensual(InputText txtCaudalMaximoMensual) {
        this.txtCaudalMaximoMensual = txtCaudalMaximoMensual;
    }

    public InputText getTxtCcddDbo5AfluenteKgdia() {
        return txtCcddDbo5AfluenteKgdia;
    }

    public void setTxtCcddDbo5AfluenteKgdia(InputText txtCcddDbo5AfluenteKgdia) {
        this.txtCcddDbo5AfluenteKgdia = txtCcddDbo5AfluenteKgdia;
    }

    public InputText getTxtCcddDqoAfluenteKgdia() {
        return txtCcddDqoAfluenteKgdia;
    }

    public void setTxtCcddDqoAfluenteKgdia(InputText txtCcddDqoAfluenteKgdia) {
        this.txtCcddDqoAfluenteKgdia = txtCcddDqoAfluenteKgdia;
    }

    public InputText getTxtCcddSstAfluenteKgdia() {
        return txtCcddSstAfluenteKgdia;
    }

    public void setTxtCcddSstAfluenteKgdia(InputText txtCcddSstAfluenteKgdia) {
        this.txtCcddSstAfluenteKgdia = txtCcddSstAfluenteKgdia;
    }

    public InputText getTxtCcddTaTemperaturaAmbienteoc() {
        return txtCcddTaTemperaturaAmbienteoc;
    }

    public void setTxtCcddTaTemperaturaAmbienteoc(
        InputText txtCcddTaTemperaturaAmbienteoc) {
        this.txtCcddTaTemperaturaAmbienteoc = txtCcddTaTemperaturaAmbienteoc;
    }

    public InputText getTxtCcddTitemperaturaAfluenteoc() {
        return txtCcddTitemperaturaAfluenteoc;
    }

    public void setTxtCcddTitemperaturaAfluenteoc(
        InputText txtCcddTitemperaturaAfluenteoc) {
        this.txtCcddTitemperaturaAfluenteoc = txtCcddTitemperaturaAfluenteoc;
    }

    public InputText getTxtCdaColiformesFecalesUfc100ml() {
        return txtCdaColiformesFecalesUfc100ml;
    }

    public void setTxtCdaColiformesFecalesUfc100ml(
        InputText txtCdaColiformesFecalesUfc100ml) {
        this.txtCdaColiformesFecalesUfc100ml = txtCdaColiformesFecalesUfc100ml;
    }

    public InputText getTxtCdaDbomgl() {
        return txtCdaDbomgl;
    }

    public void setTxtCdaDbomgl(InputText txtCdaDbomgl) {
        this.txtCdaDbomgl = txtCdaDbomgl;
    }

    public InputText getTxtCdaDqomlg() {
        return txtCdaDqomlg;
    }

    public void setTxtCdaDqomlg(InputText txtCdaDqomlg) {
        this.txtCdaDqomlg = txtCdaDqomlg;
    }

    public InputText getTxtCdaEcoliUfc100Ml() {
        return txtCdaEcoliUfc100Ml;
    }

    public void setTxtCdaEcoliUfc100Ml(InputText txtCdaEcoliUfc100Ml) {
        this.txtCdaEcoliUfc100Ml = txtCdaEcoliUfc100Ml;
    }

    public InputText getTxtCdaHuevosDeHelmintosHuevoslitro() {
        return txtCdaHuevosDeHelmintosHuevoslitro;
    }

    public void setTxtCdaHuevosDeHelmintosHuevoslitro(
        InputText txtCdaHuevosDeHelmintosHuevoslitro) {
        this.txtCdaHuevosDeHelmintosHuevoslitro = txtCdaHuevosDeHelmintosHuevoslitro;
    }

    public InputText getTxtCdaNitrogenoTotalmgl() {
        return txtCdaNitrogenoTotalmgl;
    }

    public void setTxtCdaNitrogenoTotalmgl(InputText txtCdaNitrogenoTotalmgl) {
        this.txtCdaNitrogenoTotalmgl = txtCdaNitrogenoTotalmgl;
    }

    public InputText getTxtCdaPh() {
        return txtCdaPh;
    }

    public void setTxtCdaPh(InputText txtCdaPh) {
        this.txtCdaPh = txtCdaPh;
    }

    public InputText getTxtCdaSstmgl() {
        return txtCdaSstmgl;
    }

    public void setTxtCdaSstmgl(InputText txtCdaSstmgl) {
        this.txtCdaSstmgl = txtCdaSstmgl;
    }

    public InputText getTxtCdaSulfatosmgl() {
        return txtCdaSulfatosmgl;
    }

    public void setTxtCdaSulfatosmgl(InputText txtCdaSulfatosmgl) {
        this.txtCdaSulfatosmgl = txtCdaSulfatosmgl;
    }

    public InputText getTxtCdaTemperatura() {
        return txtCdaTemperatura;
    }

    public void setTxtCdaTemperatura(InputText txtCdaTemperatura) {
        this.txtCdaTemperatura = txtCdaTemperatura;
    }

    public InputText getTxtCompania() {
        return txtCompania;
    }

    public void setTxtCompania(InputText txtCompania) {
        this.txtCompania = txtCompania;
    }

    public InputText getTxtDdAniocenso() {
        return txtDdAniocenso;
    }

    public void setTxtDdAniocenso(InputText txtDdAniocenso) {
        this.txtDdAniocenso = txtDdAniocenso;
    }

    public InputText getTxtDdAreaComercial() {
        return txtDdAreaComercial;
    }

    public void setTxtDdAreaComercial(InputText txtDdAreaComercial) {
        this.txtDdAreaComercial = txtDdAreaComercial;
    }

    public InputText getTxtDdAreaIndustrial() {
        return txtDdAreaIndustrial;
    }

    public void setTxtDdAreaIndustrial(InputText txtDdAreaIndustrial) {
        this.txtDdAreaIndustrial = txtDdAreaIndustrial;
    }

    public InputText getTxtDdAreaInfiltracionHas() {
        return txtDdAreaInfiltracionHas;
    }

    public void setTxtDdAreaInfiltracionHas(InputText txtDdAreaInfiltracionHas) {
        this.txtDdAreaInfiltracionHas = txtDdAreaInfiltracionHas;
    }

    public InputText getTxtDdAreaInstitucionales() {
        return txtDdAreaInstitucionales;
    }

    public void setTxtDdAreaInstitucionales(InputText txtDdAreaInstitucionales) {
        this.txtDdAreaInstitucionales = txtDdAreaInstitucionales;
    }

    public InputText getTxtDdCaudalDeAguasResidualesComerciales() {
        return txtDdCaudalDeAguasResidualesComerciales;
    }

    public void setTxtDdCaudalDeAguasResidualesComerciales(
        InputText txtDdCaudalDeAguasResidualesComerciales) {
        this.txtDdCaudalDeAguasResidualesComerciales = txtDdCaudalDeAguasResidualesComerciales;
    }

    public InputText getTxtDdCaudalDeAguasResidualesDomesticas() {
        return txtDdCaudalDeAguasResidualesDomesticas;
    }

    public void setTxtDdCaudalDeAguasResidualesDomesticas(
        InputText txtDdCaudalDeAguasResidualesDomesticas) {
        this.txtDdCaudalDeAguasResidualesDomesticas = txtDdCaudalDeAguasResidualesDomesticas;
    }

    public InputText getTxtDdCaudalDeAguasResidualesIndustriales() {
        return txtDdCaudalDeAguasResidualesIndustriales;
    }

    public void setTxtDdCaudalDeAguasResidualesIndustriales(
        InputText txtDdCaudalDeAguasResidualesIndustriales) {
        this.txtDdCaudalDeAguasResidualesIndustriales = txtDdCaudalDeAguasResidualesIndustriales;
    }

    public InputText getTxtDdCaudalDeAguasResidualesInstitucionales() {
        return txtDdCaudalDeAguasResidualesInstitucionales;
    }

    public void setTxtDdCaudalDeAguasResidualesInstitucionales(
        InputText txtDdCaudalDeAguasResidualesInstitucionales) {
        this.txtDdCaudalDeAguasResidualesInstitucionales = txtDdCaudalDeAguasResidualesInstitucionales;
    }

    public InputText getTxtDdCaudalDeInfiltracionLs() {
        return txtDdCaudalDeInfiltracionLs;
    }

    public void setTxtDdCaudalDeInfiltracionLs(
        InputText txtDdCaudalDeInfiltracionLs) {
        this.txtDdCaudalDeInfiltracionLs = txtDdCaudalDeInfiltracionLs;
    }

    public InputText getTxtDdCaudalTotalDeAguasResiduales() {
        return txtDdCaudalTotalDeAguasResiduales;
    }

    public void setTxtDdCaudalTotalDeAguasResiduales(
        InputText txtDdCaudalTotalDeAguasResiduales) {
        this.txtDdCaudalTotalDeAguasResiduales = txtDdCaudalTotalDeAguasResiduales;
    }

    public InputText getTxtDdCenso2018() {
        return txtDdCenso2018;
    }

    public void setTxtDdCenso2018(InputText txtDdCenso2018) {
        this.txtDdCenso2018 = txtDdCenso2018;
    }

    public InputText getTxtDdCoberturaDeAlcantarillado() {
        return txtDdCoberturaDeAlcantarillado;
    }

    public void setTxtDdCoberturaDeAlcantarillado(
        InputText txtDdCoberturaDeAlcantarillado) {
        this.txtDdCoberturaDeAlcantarillado = txtDdCoberturaDeAlcantarillado;
    }

    public InputText getTxtDdDotacionNeta() {
        return txtDdDotacionNeta;
    }

    public void setTxtDdDotacionNeta(InputText txtDdDotacionNeta) {
        this.txtDdDotacionNeta = txtDdDotacionNeta;
    }

    public InputText getTxtDdFactorDeRetorno() {
        return txtDdFactorDeRetorno;
    }

    public void setTxtDdFactorDeRetorno(InputText txtDdFactorDeRetorno) {
        this.txtDdFactorDeRetorno = txtDdFactorDeRetorno;
    }

    public InputText getTxtDdFactorProduccionDeAguasResidualesComerciales() {
        return txtDdFactorProduccionDeAguasResidualesComerciales;
    }

    public void setTxtDdFactorProduccionDeAguasResidualesComerciales(
        InputText txtDdFactorProduccionDeAguasResidualesComerciales) {
        this.txtDdFactorProduccionDeAguasResidualesComerciales = txtDdFactorProduccionDeAguasResidualesComerciales;
    }

    public InputText getTxtDdFactorProduccionDeAguasResidualesIndustriales() {
        return txtDdFactorProduccionDeAguasResidualesIndustriales;
    }

    public void setTxtDdFactorProduccionDeAguasResidualesIndustriales(
        InputText txtDdFactorProduccionDeAguasResidualesIndustriales) {
        this.txtDdFactorProduccionDeAguasResidualesIndustriales = txtDdFactorProduccionDeAguasResidualesIndustriales;
    }

    public InputText getTxtDdFactorProduccionDeAguasResidualesInstitucionales() {
        return txtDdFactorProduccionDeAguasResidualesInstitucionales;
    }

    public void setTxtDdFactorProduccionDeAguasResidualesInstitucionales(
        InputText txtDdFactorProduccionDeAguasResidualesInstitucionales) {
        this.txtDdFactorProduccionDeAguasResidualesInstitucionales = txtDdFactorProduccionDeAguasResidualesInstitucionales;
    }

    public InputText getTxtDdInfiltracionLshas() {
        return txtDdInfiltracionLshas;
    }

    public void setTxtDdInfiltracionLshas(InputText txtDdInfiltracionLshas) {
        this.txtDdInfiltracionLshas = txtDdInfiltracionLshas;
    }

    public InputText getTxtDdMunicipio() {
        return txtDdMunicipio;
    }

    public void setTxtDdMunicipio(InputText txtDdMunicipio) {
        this.txtDdMunicipio = txtDdMunicipio;
    }

    public InputText getTxtDdNumeroDeHabitantesPorVivienda() {
        return txtDdNumeroDeHabitantesPorVivienda;
    }

    public void setTxtDdNumeroDeHabitantesPorVivienda(
        InputText txtDdNumeroDeHabitantesPorVivienda) {
        this.txtDdNumeroDeHabitantesPorVivienda = txtDdNumeroDeHabitantesPorVivienda;
    }

    public InputText getTxtDdNumeroDeUsuarios() {
        return txtDdNumeroDeUsuarios;
    }

    public void setTxtDdNumeroDeUsuarios(InputText txtDdNumeroDeUsuarios) {
        this.txtDdNumeroDeUsuarios = txtDdNumeroDeUsuarios;
    }

    public InputText getTxtDdPeriodoDeDisenio() {
        return txtDdPeriodoDeDisenio;
    }

    public void setTxtDdPeriodoDeDisenio(InputText txtDdPeriodoDeDisenio) {
        this.txtDdPeriodoDeDisenio = txtDdPeriodoDeDisenio;
    }

    public InputText getTxtDdPlanta() {
        return txtDdPlanta;
    }

    public void setTxtDdPlanta(InputText txtDdPlanta) {
        this.txtDdPlanta = txtDdPlanta;
    }

    public InputText getTxtDdPoblacionActual() {
        return txtDdPoblacionActual;
    }

    public void setTxtDdPoblacionActual(InputText txtDdPoblacionActual) {
        this.txtDdPoblacionActual = txtDdPoblacionActual;
    }

    public InputText getTxtDdPoblacionEsperada() {
        return txtDdPoblacionEsperada;
    }

    public void setTxtDdPoblacionEsperada(InputText txtDdPoblacionEsperada) {
        this.txtDdPoblacionEsperada = txtDdPoblacionEsperada;
    }

    public InputText getTxtDdQmedioLs() {
        return txtDdQmedioLs;
    }

    public void setTxtDdQmedioLs(InputText txtDdQmedioLs) {
        this.txtDdQmedioLs = txtDdQmedioLs;
    }

    public InputText getTxtDdTasaGeometrica() {
        return txtDdTasaGeometrica;
    }

    public void setTxtDdTasaGeometrica(InputText txtDdTasaGeometrica) {
        this.txtDdTasaGeometrica = txtDdTasaGeometrica;
    }

    public InputText getTxtDdcCaudalDeCadaReactor() {
        return txtDdcCaudalDeCadaReactor;
    }

    public void setTxtDdcCaudalDeCadaReactor(
        InputText txtDdcCaudalDeCadaReactor) {
        this.txtDdcCaudalDeCadaReactor = txtDdcCaudalDeCadaReactor;
    }

    public InputText getTxtDdcCaudalDeDiseniols() {
        return txtDdcCaudalDeDiseniols;
    }

    public void setTxtDdcCaudalDeDiseniols(InputText txtDdcCaudalDeDiseniols) {
        this.txtDdcCaudalDeDiseniols = txtDdcCaudalDeDiseniols;
    }

    public InputText getTxtDdcCaudalMaximols() {
        return txtDdcCaudalMaximols;
    }

    public void setTxtDdcCaudalMaximols(InputText txtDdcCaudalMaximols) {
        this.txtDdcCaudalMaximols = txtDdcCaudalMaximols;
    }

    public InputText getTxtDdcCaudalMediols() {
        return txtDdcCaudalMediols;
    }

    public void setTxtDdcCaudalMediols(InputText txtDdcCaudalMediols) {
        this.txtDdcCaudalMediols = txtDdcCaudalMediols;
    }

    public InputText getTxtDdcDboMgl() {
        return txtDdcDboMgl;
    }

    public void setTxtDdcDboMgl(InputText txtDdcDboMgl) {
        this.txtDdcDboMgl = txtDdcDboMgl;
    }

    public InputText getTxtDdcDqoMgl() {
        return txtDdcDqoMgl;
    }

    public void setTxtDdcDqoMgl(InputText txtDdcDqoMgl) {
        this.txtDdcDqoMgl = txtDdcDqoMgl;
    }

    public InputText getTxtDdcNumeroDeUnidades() {
        return txtDdcNumeroDeUnidades;
    }

    public void setTxtDdcNumeroDeUnidades(InputText txtDdcNumeroDeUnidades) {
        this.txtDdcNumeroDeUnidades = txtDdcNumeroDeUnidades;
    }

    public InputText getTxtDdcSstMgl() {
        return txtDdcSstMgl;
    }

    public void setTxtDdcSstMgl(InputText txtDdcSstMgl) {
        this.txtDdcSstMgl = txtDdcSstMgl;
    }

    public InputText getTxtDistanciaLinderosParaarea() {
        return txtDistanciaLinderosParaarea;
    }

    public void setTxtDistanciaLinderosParaarea(
        InputText txtDistanciaLinderosParaarea) {
        this.txtDistanciaLinderosParaarea = txtDistanciaLinderosParaarea;
    }

    public InputText getTxtEstado() {
        return txtEstado;
    }

    public void setTxtEstado(InputText txtEstado) {
        this.txtEstado = txtEstado;
    }

    public InputText getTxtFmd() {
        return txtFmd;
    }

    public void setTxtFmd(InputText txtFmd) {
        this.txtFmd = txtFmd;
    }

    public InputText getTxtFmdCalcu() {
        return txtFmdCalcu;
    }

    public void setTxtFmdCalcu(InputText txtFmdCalcu) {
        this.txtFmdCalcu = txtFmdCalcu;
    }

    public InputText getTxtFmh() {
        return txtFmh;
    }

    public void setTxtFmh(InputText txtFmh) {
        this.txtFmh = txtFmh;
    }

    public InputText getTxtFmhCalcu() {
        return txtFmhCalcu;
    }

    public void setTxtFmhCalcu(InputText txtFmhCalcu) {
        this.txtFmhCalcu = txtFmhCalcu;
    }

    public InputText getTxtFmm() {
        return txtFmm;
    }

    public void setTxtFmm(InputText txtFmm) {
        this.txtFmm = txtFmm;
    }

    public InputText getTxtFmmCalcu() {
        return txtFmmCalcu;
    }

    public void setTxtFmmCalcu(InputText txtFmmCalcu) {
        this.txtFmmCalcu = txtFmmCalcu;
    }

    public InputText getTxtFpercoladorAlturaFalsoFondo() {
        return txtFpercoladorAlturaFalsoFondo;
    }

    public void setTxtFpercoladorAlturaFalsoFondo(
        InputText txtFpercoladorAlturaFalsoFondo) {
        this.txtFpercoladorAlturaFalsoFondo = txtFpercoladorAlturaFalsoFondo;
    }

    public InputText getTxtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro() {
        return txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
    }

    public void setTxtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(
        InputText txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro) {
        this.txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro = txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
    }

    public InputText getTxtFpercoladorCargaHidraulicaAplicadaLM2Min() {
        return txtFpercoladorCargaHidraulicaAplicadaLM2Min;
    }

    public void setTxtFpercoladorCargaHidraulicaAplicadaLM2Min(
        InputText txtFpercoladorCargaHidraulicaAplicadaLM2Min) {
        this.txtFpercoladorCargaHidraulicaAplicadaLM2Min = txtFpercoladorCargaHidraulicaAplicadaLM2Min;
    }

    public InputText getTxtFpercoladorCargaOrganicaAplicadaKgdbo5M3() {
        return txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
    }

    public void setTxtFpercoladorCargaOrganicaAplicadaKgdbo5M3(
        InputText txtFpercoladorCargaOrganicaAplicadaKgdbo5M3) {
        this.txtFpercoladorCargaOrganicaAplicadaKgdbo5M3 = txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
    }

    public InputText getTxtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia() {
        return txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
    }

    public void setTxtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(
        InputText txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia) {
        this.txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia = txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
    }

    public InputText getTxtFpercoladorCaudalPorUnidadDeTratamiento() {
        return txtFpercoladorCaudalPorUnidadDeTratamiento;
    }

    public void setTxtFpercoladorCaudalPorUnidadDeTratamiento(
        InputText txtFpercoladorCaudalPorUnidadDeTratamiento) {
        this.txtFpercoladorCaudalPorUnidadDeTratamiento = txtFpercoladorCaudalPorUnidadDeTratamiento;
    }

    public InputText getTxtFpercoladorColiformesFecalesUfc100Ml() {
        return txtFpercoladorColiformesFecalesUfc100Ml;
    }

    public void setTxtFpercoladorColiformesFecalesUfc100Ml(
        InputText txtFpercoladorColiformesFecalesUfc100Ml) {
        this.txtFpercoladorColiformesFecalesUfc100Ml = txtFpercoladorColiformesFecalesUfc100Ml;
    }

    public InputText getTxtFpercoladorDbo5AfluenteKgDia() {
        return txtFpercoladorDbo5AfluenteKgDia;
    }

    public void setTxtFpercoladorDbo5AfluenteKgDia(
        InputText txtFpercoladorDbo5AfluenteKgDia) {
        this.txtFpercoladorDbo5AfluenteKgDia = txtFpercoladorDbo5AfluenteKgDia;
    }

    public InputText getTxtFpercoladorDbo5EfluenteMgL() {
        return txtFpercoladorDbo5EfluenteMgL;
    }

    public void setTxtFpercoladorDbo5EfluenteMgL(
        InputText txtFpercoladorDbo5EfluenteMgL) {
        this.txtFpercoladorDbo5EfluenteMgL = txtFpercoladorDbo5EfluenteMgL;
    }

    public InputText getTxtFpercoladorDboMgL() {
        return txtFpercoladorDboMgL;
    }

    public void setTxtFpercoladorDboMgL(InputText txtFpercoladorDboMgL) {
        this.txtFpercoladorDboMgL = txtFpercoladorDboMgL;
    }

    public InputText getTxtFpercoladorDiametroM() {
        return txtFpercoladorDiametroM;
    }

    public void setTxtFpercoladorDiametroM(InputText txtFpercoladorDiametroM) {
        this.txtFpercoladorDiametroM = txtFpercoladorDiametroM;
    }

    public InputText getTxtFpercoladorDimensionAlturaUtilM() {
        return txtFpercoladorDimensionAlturaUtilM;
    }

    public void setTxtFpercoladorDimensionAlturaUtilM(
        InputText txtFpercoladorDimensionAlturaUtilM) {
        this.txtFpercoladorDimensionAlturaUtilM = txtFpercoladorDimensionAlturaUtilM;
    }

    public InputText getTxtFpercoladorDqoAfluenteKgDia() {
        return txtFpercoladorDqoAfluenteKgDia;
    }

    public void setTxtFpercoladorDqoAfluenteKgDia(
        InputText txtFpercoladorDqoAfluenteKgDia) {
        this.txtFpercoladorDqoAfluenteKgDia = txtFpercoladorDqoAfluenteKgDia;
    }

    public InputText getTxtFpercoladorDqoMgL() {
        return txtFpercoladorDqoMgL;
    }

    public void setTxtFpercoladorDqoMgL(InputText txtFpercoladorDqoMgL) {
        this.txtFpercoladorDqoMgL = txtFpercoladorDqoMgL;
    }

    public InputText getTxtFpercoladorEColiUfc100Ml() {
        return txtFpercoladorEColiUfc100Ml;
    }

    public void setTxtFpercoladorEColiUfc100Ml(
        InputText txtFpercoladorEColiUfc100Ml) {
        this.txtFpercoladorEColiUfc100Ml = txtFpercoladorEColiUfc100Ml;
    }

    public InputText getTxtFpercoladorEspesorDeLosaIntermediaM() {
        return txtFpercoladorEspesorDeLosaIntermediaM;
    }

    public void setTxtFpercoladorEspesorDeLosaIntermediaM(
        InputText txtFpercoladorEspesorDeLosaIntermediaM) {
        this.txtFpercoladorEspesorDeLosaIntermediaM = txtFpercoladorEspesorDeLosaIntermediaM;
    }

    public InputText getTxtFpercoladorEspesorDeLosaM() {
        return txtFpercoladorEspesorDeLosaM;
    }

    public void setTxtFpercoladorEspesorDeLosaM(
        InputText txtFpercoladorEspesorDeLosaM) {
        this.txtFpercoladorEspesorDeLosaM = txtFpercoladorEspesorDeLosaM;
    }

    public InputText getTxtFpercoladorEspesorDeMurosM() {
        return txtFpercoladorEspesorDeMurosM;
    }

    public void setTxtFpercoladorEspesorDeMurosM(
        InputText txtFpercoladorEspesorDeMurosM) {
        this.txtFpercoladorEspesorDeMurosM = txtFpercoladorEspesorDeMurosM;
    }

    public InputText getTxtFpercoladorFactorDeRecirculacion() {
        return txtFpercoladorFactorDeRecirculacion;
    }

    public void setTxtFpercoladorFactorDeRecirculacion(
        InputText txtFpercoladorFactorDeRecirculacion) {
        this.txtFpercoladorFactorDeRecirculacion = txtFpercoladorFactorDeRecirculacion;
    }

    public InputText getTxtFpercoladorFiltroAlturaDeExcavacionM() {
        return txtFpercoladorFiltroAlturaDeExcavacionM;
    }

    public void setTxtFpercoladorFiltroAlturaDeExcavacionM(
        InputText txtFpercoladorFiltroAlturaDeExcavacionM) {
        this.txtFpercoladorFiltroAlturaDeExcavacionM = txtFpercoladorFiltroAlturaDeExcavacionM;
    }

    public InputText getTxtFpercoladorFiltroAlturaDeLechoM() {
        return txtFpercoladorFiltroAlturaDeLechoM;
    }

    public void setTxtFpercoladorFiltroAlturaDeLechoM(
        InputText txtFpercoladorFiltroAlturaDeLechoM) {
        this.txtFpercoladorFiltroAlturaDeLechoM = txtFpercoladorFiltroAlturaDeLechoM;
    }

    public InputText getTxtFpercoladorFiltroAlturaTotalM() {
        return txtFpercoladorFiltroAlturaTotalM;
    }

    public void setTxtFpercoladorFiltroAlturaTotalM(
        InputText txtFpercoladorFiltroAlturaTotalM) {
        this.txtFpercoladorFiltroAlturaTotalM = txtFpercoladorFiltroAlturaTotalM;
    }

    public InputText getTxtFpercoladorFiltroDiametroM() {
        return txtFpercoladorFiltroDiametroM;
    }

    public void setTxtFpercoladorFiltroDiametroM(
        InputText txtFpercoladorFiltroDiametroM) {
        this.txtFpercoladorFiltroDiametroM = txtFpercoladorFiltroDiametroM;
    }

    public InputText getTxtFpercoladorHuevosDeHelmintosHuevosLitro() {
        return txtFpercoladorHuevosDeHelmintosHuevosLitro;
    }

    public void setTxtFpercoladorHuevosDeHelmintosHuevosLitro(
        InputText txtFpercoladorHuevosDeHelmintosHuevosLitro) {
        this.txtFpercoladorHuevosDeHelmintosHuevosLitro = txtFpercoladorHuevosDeHelmintosHuevosLitro;
    }

    public InputText getTxtFpercoladorKA20EnFuncionDeLaAlturaAdoptada() {
        return txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
    }

    public void setTxtFpercoladorKA20EnFuncionDeLaAlturaAdoptada(
        InputText txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada) {
        this.txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada = txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
    }

    public InputText getTxtFpercoladorKATemperaturaDeDiseno() {
        return txtFpercoladorKATemperaturaDeDiseno;
    }

    public void setTxtFpercoladorKATemperaturaDeDiseno(
        InputText txtFpercoladorKATemperaturaDeDiseno) {
        this.txtFpercoladorKATemperaturaDeDiseno = txtFpercoladorKATemperaturaDeDiseno;
    }

    public InputText getTxtFpercoladorNitogenoTotalMgL() {
        return txtFpercoladorNitogenoTotalMgL;
    }

    public void setTxtFpercoladorNitogenoTotalMgL(
        InputText txtFpercoladorNitogenoTotalMgL) {
        this.txtFpercoladorNitogenoTotalMgL = txtFpercoladorNitogenoTotalMgL;
    }

    public InputText getTxtFpercoladorNumeroDeUnidades() {
        return txtFpercoladorNumeroDeUnidades;
    }

    public void setTxtFpercoladorNumeroDeUnidades(
        InputText txtFpercoladorNumeroDeUnidades) {
        this.txtFpercoladorNumeroDeUnidades = txtFpercoladorNumeroDeUnidades;
    }

    public InputText getTxtFpercoladorPorcRemocionReqFiltroPercolador() {
        return txtFpercoladorPorcRemocionReqFiltroPercolador;
    }

    public void setTxtFpercoladorPorcRemocionReqFiltroPercolador(
        InputText txtFpercoladorPorcRemocionReqFiltroPercolador) {
        this.txtFpercoladorPorcRemocionReqFiltroPercolador = txtFpercoladorPorcRemocionReqFiltroPercolador;
    }

    public InputText getTxtFpercoladorProduccionDeLodosKgDia() {
        return txtFpercoladorProduccionDeLodosKgDia;
    }

    public void setTxtFpercoladorProduccionDeLodosKgDia(
        InputText txtFpercoladorProduccionDeLodosKgDia) {
        this.txtFpercoladorProduccionDeLodosKgDia = txtFpercoladorProduccionDeLodosKgDia;
    }

    public InputText getTxtFpercoladorProfundidad() {
        return txtFpercoladorProfundidad;
    }

    public void setTxtFpercoladorProfundidad(
        InputText txtFpercoladorProfundidad) {
        this.txtFpercoladorProfundidad = txtFpercoladorProfundidad;
    }

    public InputText getTxtFpercoladorQLS() {
        return txtFpercoladorQLS;
    }

    public void setTxtFpercoladorQLS(InputText txtFpercoladorQLS) {
        this.txtFpercoladorQLS = txtFpercoladorQLS;
    }

    public InputText getTxtFpercoladorSstAfluenteKgDia() {
        return txtFpercoladorSstAfluenteKgDia;
    }

    public void setTxtFpercoladorSstAfluenteKgDia(
        InputText txtFpercoladorSstAfluenteKgDia) {
        this.txtFpercoladorSstAfluenteKgDia = txtFpercoladorSstAfluenteKgDia;
    }

    public InputText getTxtFpercoladorSstMgL() {
        return txtFpercoladorSstMgL;
    }

    public void setTxtFpercoladorSstMgL(InputText txtFpercoladorSstMgL) {
        this.txtFpercoladorSstMgL = txtFpercoladorSstMgL;
    }

    public InputText getTxtFpercoladorSulfatosMgL() {
        return txtFpercoladorSulfatosMgL;
    }

    public void setTxtFpercoladorSulfatosMgL(
        InputText txtFpercoladorSulfatosMgL) {
        this.txtFpercoladorSulfatosMgL = txtFpercoladorSulfatosMgL;
    }

    public InputText getTxtFpercoladorTemperaturaC() {
        return txtFpercoladorTemperaturaC;
    }

    public void setTxtFpercoladorTemperaturaC(
        InputText txtFpercoladorTemperaturaC) {
        this.txtFpercoladorTemperaturaC = txtFpercoladorTemperaturaC;
    }

    public InputText getTxtFpercoladorVolumenRequeridoDeMedioFiltranteM3() {
        return txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
    }

    public void setTxtFpercoladorVolumenRequeridoDeMedioFiltranteM3(
        InputText txtFpercoladorVolumenRequeridoDeMedioFiltranteM3) {
        this.txtFpercoladorVolumenRequeridoDeMedioFiltranteM3 = txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
    }

    public InputText getTxtPorcenAdministracion() {
        return txtPorcenAdministracion;
    }

    public void setTxtPorcenAdministracion(InputText txtPorcenAdministracion) {
        this.txtPorcenAdministracion = txtPorcenAdministracion;
    }

    public InputText getTxtPorcenImprevistos() {
        return txtPorcenImprevistos;
    }

    public void setTxtPorcenImprevistos(InputText txtPorcenImprevistos) {
        this.txtPorcenImprevistos = txtPorcenImprevistos;
    }

    public InputText getTxtPorcenIvaSobreUtilidad() {
        return txtPorcenIvaSobreUtilidad;
    }

    public void setTxtPorcenIvaSobreUtilidad(
        InputText txtPorcenIvaSobreUtilidad) {
        this.txtPorcenIvaSobreUtilidad = txtPorcenIvaSobreUtilidad;
    }

    public InputText getTxtPorcenUtilidad() {
        return txtPorcenUtilidad;
    }

    public void setTxtPorcenUtilidad(InputText txtPorcenUtilidad) {
        this.txtPorcenUtilidad = txtPorcenUtilidad;
    }

    public InputText getTxtSubtotalCostoOcv() {
        return txtSubtotalCostoOcv;
    }

    public void setTxtSubtotalCostoOcv(InputText txtSubtotalCostoOcv) {
        this.txtSubtotalCostoOcv = txtSubtotalCostoOcv;
    }

    public InputText getTxtSubtotalCostoOcvAdministracion() {
        return txtSubtotalCostoOcvAdministracion;
    }

    public void setTxtSubtotalCostoOcvAdministracion(
        InputText txtSubtotalCostoOcvAdministracion) {
        this.txtSubtotalCostoOcvAdministracion = txtSubtotalCostoOcvAdministracion;
    }

    public InputText getTxtSubtotalCostoOcvImprevistos() {
        return txtSubtotalCostoOcvImprevistos;
    }

    public void setTxtSubtotalCostoOcvImprevistos(
        InputText txtSubtotalCostoOcvImprevistos) {
        this.txtSubtotalCostoOcvImprevistos = txtSubtotalCostoOcvImprevistos;
    }

    public InputText getTxtSubtotalCostoOcvIvaEquipos() {
        return txtSubtotalCostoOcvIvaEquipos;
    }

    public void setTxtSubtotalCostoOcvIvaEquipos(
        InputText txtSubtotalCostoOcvIvaEquipos) {
        this.txtSubtotalCostoOcvIvaEquipos = txtSubtotalCostoOcvIvaEquipos;
    }

    public InputText getTxtSubtotalCostoOcvIvaSobreUtilidad() {
        return txtSubtotalCostoOcvIvaSobreUtilidad;
    }

    public void setTxtSubtotalCostoOcvIvaSobreUtilidad(
        InputText txtSubtotalCostoOcvIvaSobreUtilidad) {
        this.txtSubtotalCostoOcvIvaSobreUtilidad = txtSubtotalCostoOcvIvaSobreUtilidad;
    }

    public InputText getTxtSubtotalCostoOcvUtilidad() {
        return txtSubtotalCostoOcvUtilidad;
    }

    public void setTxtSubtotalCostoOcvUtilidad(
        InputText txtSubtotalCostoOcvUtilidad) {
        this.txtSubtotalCostoOcvUtilidad = txtSubtotalCostoOcvUtilidad;
    }

    public InputText getTxtSubtotalRecursos() {
        return txtSubtotalRecursos;
    }

    public void setTxtSubtotalRecursos(InputText txtSubtotalRecursos) {
        this.txtSubtotalRecursos = txtSubtotalRecursos;
    }

    public InputText getTxtTipoTecnologia() {
        return txtTipoTecnologia;
    }

    public void setTxtTipoTecnologia(InputText txtTipoTecnologia) {
        this.txtTipoTecnologia = txtTipoTecnologia;
    }

    public InputText getTxtTotalCostoOcvPrimerAnio() {
        return txtTotalCostoOcvPrimerAnio;
    }

    public void setTxtTotalCostoOcvPrimerAnio(
        InputText txtTotalCostoOcvPrimerAnio) {
        this.txtTotalCostoOcvPrimerAnio = txtTotalCostoOcvPrimerAnio;
    }

    public InputText getTxtTotalCostoOcvPrimerProyectado() {
        return txtTotalCostoOcvPrimerProyectado;
    }

    public void setTxtTotalCostoOcvPrimerProyectado(
        InputText txtTotalCostoOcvPrimerProyectado) {
        this.txtTotalCostoOcvPrimerProyectado = txtTotalCostoOcvPrimerProyectado;
    }

    public InputText getTxtUsuarioDigitacion() {
        return txtUsuarioDigitacion;
    }

    public void setTxtUsuarioDigitacion(InputText txtUsuarioDigitacion) {
        this.txtUsuarioDigitacion = txtUsuarioDigitacion;
    }

    public Calendar getTxtFechaCreacion() {
        return txtFechaCreacion;
    }

    public void setTxtFechaCreacion(Calendar txtFechaCreacion) {
        this.txtFechaCreacion = txtFechaCreacion;
    }

    public Calendar getTxtFechaModificacion() {
        return txtFechaModificacion;
    }

    public void setTxtFechaModificacion(Calendar txtFechaModificacion) {
        this.txtFechaModificacion = txtFechaModificacion;
    }

    public InputText getTxtTecnologiaTratamientoAguaId() {
        return txtTecnologiaTratamientoAguaId;
    }

    public void setTxtTecnologiaTratamientoAguaId(
        InputText txtTecnologiaTratamientoAguaId) {
        this.txtTecnologiaTratamientoAguaId = txtTecnologiaTratamientoAguaId;
    }

    public List<TecnologiaTratamientoAguaFiltroPercoladorDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaFiltroPercolador();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaFiltroPercoladorDTO> tecnologiaTratamientoAguaFiltroPercoladorDTO) {
        this.data = tecnologiaTratamientoAguaFiltroPercoladorDTO;
    }

    public TecnologiaTratamientoAguaFiltroPercoladorDTO getSelectedTecnologiaTratamientoAguaFiltroPercolador() {
        return selectedTecnologiaTratamientoAguaFiltroPercolador;
    }

    public void setSelectedTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercoladorDTO tecnologiaTratamientoAguaFiltroPercolador) {
        this.selectedTecnologiaTratamientoAguaFiltroPercolador = tecnologiaTratamientoAguaFiltroPercolador;
    }

    public CommandButton getBtnSave() {
        return btnSave;
    }

    public void setBtnSave(CommandButton btnSave) {
        this.btnSave = btnSave;
    }

    public CommandButton getBtnModify() {
        return btnModify;
    }

    public void setBtnModify(CommandButton btnModify) {
        this.btnModify = btnModify;
    }

    public CommandButton getBtnDelete() {
        return btnDelete;
    }

    public void setBtnDelete(CommandButton btnDelete) {
        this.btnDelete = btnDelete;
    }

    public CommandButton getBtnClear() {
        return btnClear;
    }

    public void setBtnClear(CommandButton btnClear) {
        this.btnClear = btnClear;
    }

    public TimeZone getTimeZone() {
        return java.util.TimeZone.getDefault();
    }

    public IBusinessDelegator2View getBusinessDelegator2View() {
        return businessDelegator2View;
    }

    public void setBusinessDelegator2View(
        IBusinessDelegator2View businessDelegator2View) {
        this.businessDelegator2View = businessDelegator2View;
    }

    public boolean isShowDialog() {
        return showDialog;
    }

    public void setShowDialog(boolean showDialog) {
        this.showDialog = showDialog;
    }
}
