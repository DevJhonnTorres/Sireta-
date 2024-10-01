package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaColectoresDTO;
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
public class TecnologiaTratamientoAguaColectoresView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaColectoresView.class);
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
    private InputText txtLcolectoresAlturaDeExcesoEntibado;
    private InputText txtLcolectoresAnchoDeLaExcavacion;
    private InputText txtLcolectoresCaidaEnCamara;
    private InputText txtLcolectoresCaidaPorPendiente;
    private InputText txtLcolectoresCaidaTotal;
    private InputText txtLcolectoresCaidasEnCamaras;
    private InputText txtLcolectoresCamaras1525;
    private InputText txtLcolectoresCamaras2535;
    private InputText txtLcolectoresCamarasDe3540;
    private InputText txtLcolectoresCamrasDeMayor45;
    private InputText txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    private InputText txtLcolectoresDiametroCalculado;
    private InputText txtLcolectoresDiametroComercialSeleccionado;
    private InputText txtLcolectoresDiametroExterno;
    private InputText txtLcolectoresDiasDeBombeoDeAgua;
    private InputText txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    private InputText txtLcolectoresEntibados;
    private InputText txtLcolectoresFranjaTuberia;
    private InputText txtLcolectoresLongitudDeEntibado;
    private InputText txtLcolectoresNAsumido;
    private InputText txtLcolectoresNumeroDeCamarasEstimado;
    private InputText txtLcolectoresPorcDeLongitudDeExcavacionAMaquina;
    private InputText txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    private InputText txtLcolectoresPorcDeLongitudDeExcavacionEnSeco;
    private InputText txtLcolectoresPorcDeLongitudDeExcavacionManual;
    private InputText txtLcolectoresProfundidadDeLlegada;
    private InputText txtLcolectoresProfundidadInicialColectorFinal;
    private InputText txtLcolectoresQTuboLleno;
    private InputText txtLcolectoresRelacionQQ;
    private InputText txtLcolectoresRelacionYDAdoptada;
    private InputText txtLcolectoresSAsumidaPendienteDeLaTuberia;
    private InputText txtLcolectoresSeccionesDeCamaras;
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
    private List<TecnologiaTratamientoAguaColectoresDTO> data;
    private TecnologiaTratamientoAguaColectoresDTO selectedTecnologiaTratamientoAguaColectores;
    private TecnologiaTratamientoAguaColectores entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaColectoresView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaColectoresDTO tecnologiaTratamientoAguaColectoresDTO =
                (TecnologiaTratamientoAguaColectoresDTO) e.getObject();

            if (txtAlternativaStaId == null) {
                txtAlternativaStaId = new InputText();
            }

            txtAlternativaStaId.setValue(tecnologiaTratamientoAguaColectoresDTO.getAlternativaStaId());

            if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
                txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
            }

            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcColiformesFecalesPercapitaUfchabdia());

            if (txtApdcDbo5PercapitaKghabdia == null) {
                txtApdcDbo5PercapitaKghabdia = new InputText();
            }

            txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcDbo5PercapitaKghabdia());

            if (txtApdcDqoPercapitaKghabdia == null) {
                txtApdcDqoPercapitaKghabdia = new InputText();
            }

            txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcDqoPercapitaKghabdia());

            if (txtApdcEcoliPercapitaUfchabdia == null) {
                txtApdcEcoliPercapitaUfchabdia = new InputText();
            }

            txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcEcoliPercapitaUfchabdia());

            if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
                txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
            }

            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcHuevosHelmintosPercapitaHuevosl());

            if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
                txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
            }

            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcNitrogenoTotalPercapitaKghabdia());

            if (txtApdcSstPercapitaKghabdia == null) {
                txtApdcSstPercapitaKghabdia = new InputText();
            }

            txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcSstPercapitaKghabdia());

            if (txtApdcSulfatosPercapitaKghabdia == null) {
                txtApdcSulfatosPercapitaKghabdia = new InputText();
            }

            txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getApdcSulfatosPercapitaKghabdia());

            if (txtCalculoAreaFinal == null) {
                txtCalculoAreaFinal = new InputText();
            }

            txtCalculoAreaFinal.setValue(tecnologiaTratamientoAguaColectoresDTO.getCalculoAreaFinal());

            if (txtCaudalMaximoDiario == null) {
                txtCaudalMaximoDiario = new InputText();
            }

            txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaColectoresDTO.getCaudalMaximoDiario());

            if (txtCaudalMaximoHorario == null) {
                txtCaudalMaximoHorario = new InputText();
            }

            txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaColectoresDTO.getCaudalMaximoHorario());

            if (txtCaudalMaximoMensual == null) {
                txtCaudalMaximoMensual = new InputText();
            }

            txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaColectoresDTO.getCaudalMaximoMensual());

            if (txtCcddDbo5AfluenteKgdia == null) {
                txtCcddDbo5AfluenteKgdia = new InputText();
            }

            txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getCcddDbo5AfluenteKgdia());

            if (txtCcddDqoAfluenteKgdia == null) {
                txtCcddDqoAfluenteKgdia = new InputText();
            }

            txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getCcddDqoAfluenteKgdia());

            if (txtCcddSstAfluenteKgdia == null) {
                txtCcddSstAfluenteKgdia = new InputText();
            }

            txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaColectoresDTO.getCcddSstAfluenteKgdia());

            if (txtCcddTaTemperaturaAmbienteoc == null) {
                txtCcddTaTemperaturaAmbienteoc = new InputText();
            }

            txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaColectoresDTO.getCcddTaTemperaturaAmbienteoc());

            if (txtCcddTitemperaturaAfluenteoc == null) {
                txtCcddTitemperaturaAfluenteoc = new InputText();
            }

            txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaColectoresDTO.getCcddTitemperaturaAfluenteoc());

            if (txtCdaColiformesFecalesUfc100ml == null) {
                txtCdaColiformesFecalesUfc100ml = new InputText();
            }

            txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaColiformesFecalesUfc100ml());

            if (txtCdaDbomgl == null) {
                txtCdaDbomgl = new InputText();
            }

            txtCdaDbomgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaDbomgl());

            if (txtCdaDqomlg == null) {
                txtCdaDqomlg = new InputText();
            }

            txtCdaDqomlg.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaDqomlg());

            if (txtCdaEcoliUfc100Ml == null) {
                txtCdaEcoliUfc100Ml = new InputText();
            }

            txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaEcoliUfc100Ml());

            if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
                txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
            }

            txtCdaHuevosDeHelmintosHuevoslitro.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaHuevosDeHelmintosHuevoslitro());

            if (txtCdaNitrogenoTotalmgl == null) {
                txtCdaNitrogenoTotalmgl = new InputText();
            }

            txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaNitrogenoTotalmgl());

            if (txtCdaPh == null) {
                txtCdaPh = new InputText();
            }

            txtCdaPh.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaPh());

            if (txtCdaSstmgl == null) {
                txtCdaSstmgl = new InputText();
            }

            txtCdaSstmgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaSstmgl());

            if (txtCdaSulfatosmgl == null) {
                txtCdaSulfatosmgl = new InputText();
            }

            txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaSulfatosmgl());

            if (txtCdaTemperatura == null) {
                txtCdaTemperatura = new InputText();
            }

            txtCdaTemperatura.setValue(tecnologiaTratamientoAguaColectoresDTO.getCdaTemperatura());

            if (txtCompania == null) {
                txtCompania = new InputText();
            }

            txtCompania.setValue(tecnologiaTratamientoAguaColectoresDTO.getCompania());

            if (txtDdAniocenso == null) {
                txtDdAniocenso = new InputText();
            }

            txtDdAniocenso.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdAniocenso());

            if (txtDdAreaComercial == null) {
                txtDdAreaComercial = new InputText();
            }

            txtDdAreaComercial.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdAreaComercial());

            if (txtDdAreaIndustrial == null) {
                txtDdAreaIndustrial = new InputText();
            }

            txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdAreaIndustrial());

            if (txtDdAreaInfiltracionHas == null) {
                txtDdAreaInfiltracionHas = new InputText();
            }

            txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdAreaInfiltracionHas());

            if (txtDdAreaInstitucionales == null) {
                txtDdAreaInstitucionales = new InputText();
            }

            txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdAreaInstitucionales());

            if (txtDdCaudalDeAguasResidualesComerciales == null) {
                txtDdCaudalDeAguasResidualesComerciales = new InputText();
            }

            txtDdCaudalDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalDeAguasResidualesComerciales());

            if (txtDdCaudalDeAguasResidualesDomesticas == null) {
                txtDdCaudalDeAguasResidualesDomesticas = new InputText();
            }

            txtDdCaudalDeAguasResidualesDomesticas.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalDeAguasResidualesDomesticas());

            if (txtDdCaudalDeAguasResidualesIndustriales == null) {
                txtDdCaudalDeAguasResidualesIndustriales = new InputText();
            }

            txtDdCaudalDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalDeAguasResidualesIndustriales());

            if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
                txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdCaudalDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalDeAguasResidualesInstitucionales());

            if (txtDdCaudalDeInfiltracionLs == null) {
                txtDdCaudalDeInfiltracionLs = new InputText();
            }

            txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalDeInfiltracionLs());

            if (txtDdCaudalTotalDeAguasResiduales == null) {
                txtDdCaudalTotalDeAguasResiduales = new InputText();
            }

            txtDdCaudalTotalDeAguasResiduales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCaudalTotalDeAguasResiduales());

            if (txtDdCenso2018 == null) {
                txtDdCenso2018 = new InputText();
            }

            txtDdCenso2018.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCenso2018());

            if (txtDdCoberturaDeAlcantarillado == null) {
                txtDdCoberturaDeAlcantarillado = new InputText();
            }

            txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdCoberturaDeAlcantarillado());

            if (txtDdDotacionNeta == null) {
                txtDdDotacionNeta = new InputText();
            }

            txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdDotacionNeta());

            if (txtDdFactorDeRetorno == null) {
                txtDdFactorDeRetorno = new InputText();
            }

            txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdFactorDeRetorno());

            if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
                txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdFactorProduccionDeAguasResidualesComerciales());

            if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
                txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

            if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
                txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

            if (txtDdInfiltracionLshas == null) {
                txtDdInfiltracionLshas = new InputText();
            }

            txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdInfiltracionLshas());

            if (txtDdMunicipio == null) {
                txtDdMunicipio = new InputText();
            }

            txtDdMunicipio.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdMunicipio());

            if (txtDdNumeroDeHabitantesPorVivienda == null) {
                txtDdNumeroDeHabitantesPorVivienda = new InputText();
            }

            txtDdNumeroDeHabitantesPorVivienda.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdNumeroDeHabitantesPorVivienda());

            if (txtDdNumeroDeUsuarios == null) {
                txtDdNumeroDeUsuarios = new InputText();
            }

            txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdNumeroDeUsuarios());

            if (txtDdPeriodoDeDisenio == null) {
                txtDdPeriodoDeDisenio = new InputText();
            }

            txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdPeriodoDeDisenio());

            if (txtDdPlanta == null) {
                txtDdPlanta = new InputText();
            }

            txtDdPlanta.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdPlanta());

            if (txtDdPoblacionActual == null) {
                txtDdPoblacionActual = new InputText();
            }

            txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdPoblacionActual());

            if (txtDdPoblacionEsperada == null) {
                txtDdPoblacionEsperada = new InputText();
            }

            txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdPoblacionEsperada());

            if (txtDdQmedioLs == null) {
                txtDdQmedioLs = new InputText();
            }

            txtDdQmedioLs.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdQmedioLs());

            if (txtDdTasaGeometrica == null) {
                txtDdTasaGeometrica = new InputText();
            }

            txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdTasaGeometrica());

            if (txtDdcCaudalDeCadaReactor == null) {
                txtDdcCaudalDeCadaReactor = new InputText();
            }

            txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcCaudalDeCadaReactor());

            if (txtDdcCaudalDeDiseniols == null) {
                txtDdcCaudalDeDiseniols = new InputText();
            }

            txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcCaudalDeDiseniols());

            if (txtDdcCaudalMaximols == null) {
                txtDdcCaudalMaximols = new InputText();
            }

            txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcCaudalMaximols());

            if (txtDdcCaudalMediols == null) {
                txtDdcCaudalMediols = new InputText();
            }

            txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcCaudalMediols());

            if (txtDdcDboMgl == null) {
                txtDdcDboMgl = new InputText();
            }

            txtDdcDboMgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcDboMgl());

            if (txtDdcDqoMgl == null) {
                txtDdcDqoMgl = new InputText();
            }

            txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcDqoMgl());

            if (txtDdcNumeroDeUnidades == null) {
                txtDdcNumeroDeUnidades = new InputText();
            }

            txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcNumeroDeUnidades());

            if (txtDdcSstMgl == null) {
                txtDdcSstMgl = new InputText();
            }

            txtDdcSstMgl.setValue(tecnologiaTratamientoAguaColectoresDTO.getDdcSstMgl());

            if (txtDistanciaLinderosParaarea == null) {
                txtDistanciaLinderosParaarea = new InputText();
            }

            txtDistanciaLinderosParaarea.setValue(tecnologiaTratamientoAguaColectoresDTO.getDistanciaLinderosParaarea());

            if (txtEstado == null) {
                txtEstado = new InputText();
            }

            txtEstado.setValue(tecnologiaTratamientoAguaColectoresDTO.getEstado());

            if (txtFmd == null) {
                txtFmd = new InputText();
            }

            txtFmd.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmd());

            if (txtFmdCalcu == null) {
                txtFmdCalcu = new InputText();
            }

            txtFmdCalcu.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmdCalcu());

            if (txtFmh == null) {
                txtFmh = new InputText();
            }

            txtFmh.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmh());

            if (txtFmhCalcu == null) {
                txtFmhCalcu = new InputText();
            }

            txtFmhCalcu.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmhCalcu());

            if (txtFmm == null) {
                txtFmm = new InputText();
            }

            txtFmm.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmm());

            if (txtFmmCalcu == null) {
                txtFmmCalcu = new InputText();
            }

            txtFmmCalcu.setValue(tecnologiaTratamientoAguaColectoresDTO.getFmmCalcu());

            if (txtLcolectoresAlturaDeExcesoEntibado == null) {
                txtLcolectoresAlturaDeExcesoEntibado = new InputText();
            }

            txtLcolectoresAlturaDeExcesoEntibado.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresAlturaDeExcesoEntibado());

            if (txtLcolectoresAnchoDeLaExcavacion == null) {
                txtLcolectoresAnchoDeLaExcavacion = new InputText();
            }

            txtLcolectoresAnchoDeLaExcavacion.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresAnchoDeLaExcavacion());

            if (txtLcolectoresCaidaEnCamara == null) {
                txtLcolectoresCaidaEnCamara = new InputText();
            }

            txtLcolectoresCaidaEnCamara.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCaidaEnCamara());

            if (txtLcolectoresCaidaPorPendiente == null) {
                txtLcolectoresCaidaPorPendiente = new InputText();
            }

            txtLcolectoresCaidaPorPendiente.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCaidaPorPendiente());

            if (txtLcolectoresCaidaTotal == null) {
                txtLcolectoresCaidaTotal = new InputText();
            }

            txtLcolectoresCaidaTotal.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCaidaTotal());

            if (txtLcolectoresCaidasEnCamaras == null) {
                txtLcolectoresCaidasEnCamaras = new InputText();
            }

            txtLcolectoresCaidasEnCamaras.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCaidasEnCamaras());

            if (txtLcolectoresCamaras1525 == null) {
                txtLcolectoresCamaras1525 = new InputText();
            }

            txtLcolectoresCamaras1525.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCamaras1525());

            if (txtLcolectoresCamaras2535 == null) {
                txtLcolectoresCamaras2535 = new InputText();
            }

            txtLcolectoresCamaras2535.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCamaras2535());

            if (txtLcolectoresCamarasDe3540 == null) {
                txtLcolectoresCamarasDe3540 = new InputText();
            }

            txtLcolectoresCamarasDe3540.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCamarasDe3540());

            if (txtLcolectoresCamrasDeMayor45 == null) {
                txtLcolectoresCamrasDeMayor45 = new InputText();
            }

            txtLcolectoresCamrasDeMayor45.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCamrasDeMayor45());

            if (txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar == null) {
                txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar = new InputText();
            }

            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar());

            if (txtLcolectoresDiametroCalculado == null) {
                txtLcolectoresDiametroCalculado = new InputText();
            }

            txtLcolectoresDiametroCalculado.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresDiametroCalculado());

            if (txtLcolectoresDiametroComercialSeleccionado == null) {
                txtLcolectoresDiametroComercialSeleccionado = new InputText();
            }

            txtLcolectoresDiametroComercialSeleccionado.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresDiametroComercialSeleccionado());

            if (txtLcolectoresDiametroExterno == null) {
                txtLcolectoresDiametroExterno = new InputText();
            }

            txtLcolectoresDiametroExterno.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresDiametroExterno());

            if (txtLcolectoresDiasDeBombeoDeAgua == null) {
                txtLcolectoresDiasDeBombeoDeAgua = new InputText();
            }

            txtLcolectoresDiasDeBombeoDeAgua.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresDiasDeBombeoDeAgua());

            if (txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta == null) {
                txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta = new InputText();
            }

            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta());

            if (txtLcolectoresEntibados == null) {
                txtLcolectoresEntibados = new InputText();
            }

            txtLcolectoresEntibados.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresEntibados());

            if (txtLcolectoresFranjaTuberia == null) {
                txtLcolectoresFranjaTuberia = new InputText();
            }

            txtLcolectoresFranjaTuberia.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresFranjaTuberia());

            if (txtLcolectoresLongitudDeEntibado == null) {
                txtLcolectoresLongitudDeEntibado = new InputText();
            }

            txtLcolectoresLongitudDeEntibado.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresLongitudDeEntibado());

            if (txtLcolectoresNAsumido == null) {
                txtLcolectoresNAsumido = new InputText();
            }

            txtLcolectoresNAsumido.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresNAsumido());

            if (txtLcolectoresNumeroDeCamarasEstimado == null) {
                txtLcolectoresNumeroDeCamarasEstimado = new InputText();
            }

            txtLcolectoresNumeroDeCamarasEstimado.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresNumeroDeCamarasEstimado());

            if (txtLcolectoresPorcDeLongitudDeExcavacionAMaquina == null) {
                txtLcolectoresPorcDeLongitudDeExcavacionAMaquina = new InputText();
            }

            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresPorcDeLongitudDeExcavacionAMaquina());

            if (txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua == null) {
                txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua = new InputText();
            }

            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua());

            if (txtLcolectoresPorcDeLongitudDeExcavacionEnSeco == null) {
                txtLcolectoresPorcDeLongitudDeExcavacionEnSeco = new InputText();
            }

            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresPorcDeLongitudDeExcavacionEnSeco());

            if (txtLcolectoresPorcDeLongitudDeExcavacionManual == null) {
                txtLcolectoresPorcDeLongitudDeExcavacionManual = new InputText();
            }

            txtLcolectoresPorcDeLongitudDeExcavacionManual.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresPorcDeLongitudDeExcavacionManual());

            if (txtLcolectoresProfundidadDeLlegada == null) {
                txtLcolectoresProfundidadDeLlegada = new InputText();
            }

            txtLcolectoresProfundidadDeLlegada.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresProfundidadDeLlegada());

            if (txtLcolectoresProfundidadInicialColectorFinal == null) {
                txtLcolectoresProfundidadInicialColectorFinal = new InputText();
            }

            txtLcolectoresProfundidadInicialColectorFinal.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresProfundidadInicialColectorFinal());

            if (txtLcolectoresQTuboLleno == null) {
                txtLcolectoresQTuboLleno = new InputText();
            }

            txtLcolectoresQTuboLleno.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresQTuboLleno());

            if (txtLcolectoresRelacionQQ == null) {
                txtLcolectoresRelacionQQ = new InputText();
            }

            txtLcolectoresRelacionQQ.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresRelacionQQ());

            if (txtLcolectoresRelacionYDAdoptada == null) {
                txtLcolectoresRelacionYDAdoptada = new InputText();
            }

            txtLcolectoresRelacionYDAdoptada.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresRelacionYDAdoptada());

            if (txtLcolectoresSAsumidaPendienteDeLaTuberia == null) {
                txtLcolectoresSAsumidaPendienteDeLaTuberia = new InputText();
            }

            txtLcolectoresSAsumidaPendienteDeLaTuberia.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresSAsumidaPendienteDeLaTuberia());

            if (txtLcolectoresSeccionesDeCamaras == null) {
                txtLcolectoresSeccionesDeCamaras = new InputText();
            }

            txtLcolectoresSeccionesDeCamaras.setValue(tecnologiaTratamientoAguaColectoresDTO.getLcolectoresSeccionesDeCamaras());

            if (txtPorcenAdministracion == null) {
                txtPorcenAdministracion = new InputText();
            }

            txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaColectoresDTO.getPorcenAdministracion());

            if (txtPorcenImprevistos == null) {
                txtPorcenImprevistos = new InputText();
            }

            txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaColectoresDTO.getPorcenImprevistos());

            if (txtPorcenIvaSobreUtilidad == null) {
                txtPorcenIvaSobreUtilidad = new InputText();
            }

            txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaColectoresDTO.getPorcenIvaSobreUtilidad());

            if (txtPorcenUtilidad == null) {
                txtPorcenUtilidad = new InputText();
            }

            txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaColectoresDTO.getPorcenUtilidad());

            if (txtSubtotalCostoOcv == null) {
                txtSubtotalCostoOcv = new InputText();
            }

            txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcv());

            if (txtSubtotalCostoOcvAdministracion == null) {
                txtSubtotalCostoOcvAdministracion = new InputText();
            }

            txtSubtotalCostoOcvAdministracion.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcvAdministracion());

            if (txtSubtotalCostoOcvImprevistos == null) {
                txtSubtotalCostoOcvImprevistos = new InputText();
            }

            txtSubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcvImprevistos());

            if (txtSubtotalCostoOcvIvaEquipos == null) {
                txtSubtotalCostoOcvIvaEquipos = new InputText();
            }

            txtSubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcvIvaEquipos());

            if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
                txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
            }

            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcvIvaSobreUtilidad());

            if (txtSubtotalCostoOcvUtilidad == null) {
                txtSubtotalCostoOcvUtilidad = new InputText();
            }

            txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalCostoOcvUtilidad());

            if (txtSubtotalRecursos == null) {
                txtSubtotalRecursos = new InputText();
            }

            txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaColectoresDTO.getSubtotalRecursos());

            if (txtTipoTecnologia == null) {
                txtTipoTecnologia = new InputText();
            }

            txtTipoTecnologia.setValue(tecnologiaTratamientoAguaColectoresDTO.getTipoTecnologia());

            if (txtTotalCostoOcvPrimerAnio == null) {
                txtTotalCostoOcvPrimerAnio = new InputText();
            }

            txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaColectoresDTO.getTotalCostoOcvPrimerAnio());

            if (txtTotalCostoOcvPrimerProyectado == null) {
                txtTotalCostoOcvPrimerProyectado = new InputText();
            }

            txtTotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaColectoresDTO.getTotalCostoOcvPrimerProyectado());

            if (txtUsuarioDigitacion == null) {
                txtUsuarioDigitacion = new InputText();
            }

            txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaColectoresDTO.getUsuarioDigitacion());

            if (txtTecnologiaTratamientoAguaId == null) {
                txtTecnologiaTratamientoAguaId = new InputText();
            }

            txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaColectoresDTO.getTecnologiaTratamientoAguaId());

            if (txtFechaCreacion == null) {
                txtFechaCreacion = new Calendar();
            }

            txtFechaCreacion.setValue(tecnologiaTratamientoAguaColectoresDTO.getFechaCreacion());

            if (txtFechaModificacion == null) {
                txtFechaModificacion = new Calendar();
            }

            txtFechaModificacion.setValue(tecnologiaTratamientoAguaColectoresDTO.getFechaModificacion());

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaColectores = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaColectores = null;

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

        if (txtLcolectoresAlturaDeExcesoEntibado != null) {
            txtLcolectoresAlturaDeExcesoEntibado.setValue(null);
            txtLcolectoresAlturaDeExcesoEntibado.setDisabled(true);
        }

        if (txtLcolectoresAnchoDeLaExcavacion != null) {
            txtLcolectoresAnchoDeLaExcavacion.setValue(null);
            txtLcolectoresAnchoDeLaExcavacion.setDisabled(true);
        }

        if (txtLcolectoresCaidaEnCamara != null) {
            txtLcolectoresCaidaEnCamara.setValue(null);
            txtLcolectoresCaidaEnCamara.setDisabled(true);
        }

        if (txtLcolectoresCaidaPorPendiente != null) {
            txtLcolectoresCaidaPorPendiente.setValue(null);
            txtLcolectoresCaidaPorPendiente.setDisabled(true);
        }

        if (txtLcolectoresCaidaTotal != null) {
            txtLcolectoresCaidaTotal.setValue(null);
            txtLcolectoresCaidaTotal.setDisabled(true);
        }

        if (txtLcolectoresCaidasEnCamaras != null) {
            txtLcolectoresCaidasEnCamaras.setValue(null);
            txtLcolectoresCaidasEnCamaras.setDisabled(true);
        }

        if (txtLcolectoresCamaras1525 != null) {
            txtLcolectoresCamaras1525.setValue(null);
            txtLcolectoresCamaras1525.setDisabled(true);
        }

        if (txtLcolectoresCamaras2535 != null) {
            txtLcolectoresCamaras2535.setValue(null);
            txtLcolectoresCamaras2535.setDisabled(true);
        }

        if (txtLcolectoresCamarasDe3540 != null) {
            txtLcolectoresCamarasDe3540.setValue(null);
            txtLcolectoresCamarasDe3540.setDisabled(true);
        }

        if (txtLcolectoresCamrasDeMayor45 != null) {
            txtLcolectoresCamrasDeMayor45.setValue(null);
            txtLcolectoresCamrasDeMayor45.setDisabled(true);
        }

        if (txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar != null) {
            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setValue(null);
            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setDisabled(true);
        }

        if (txtLcolectoresDiametroCalculado != null) {
            txtLcolectoresDiametroCalculado.setValue(null);
            txtLcolectoresDiametroCalculado.setDisabled(true);
        }

        if (txtLcolectoresDiametroComercialSeleccionado != null) {
            txtLcolectoresDiametroComercialSeleccionado.setValue(null);
            txtLcolectoresDiametroComercialSeleccionado.setDisabled(true);
        }

        if (txtLcolectoresDiametroExterno != null) {
            txtLcolectoresDiametroExterno.setValue(null);
            txtLcolectoresDiametroExterno.setDisabled(true);
        }

        if (txtLcolectoresDiasDeBombeoDeAgua != null) {
            txtLcolectoresDiasDeBombeoDeAgua.setValue(null);
            txtLcolectoresDiasDeBombeoDeAgua.setDisabled(true);
        }

        if (txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta != null) {
            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setValue(null);
            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setDisabled(true);
        }

        if (txtLcolectoresEntibados != null) {
            txtLcolectoresEntibados.setValue(null);
            txtLcolectoresEntibados.setDisabled(true);
        }

        if (txtLcolectoresFranjaTuberia != null) {
            txtLcolectoresFranjaTuberia.setValue(null);
            txtLcolectoresFranjaTuberia.setDisabled(true);
        }

        if (txtLcolectoresLongitudDeEntibado != null) {
            txtLcolectoresLongitudDeEntibado.setValue(null);
            txtLcolectoresLongitudDeEntibado.setDisabled(true);
        }

        if (txtLcolectoresNAsumido != null) {
            txtLcolectoresNAsumido.setValue(null);
            txtLcolectoresNAsumido.setDisabled(true);
        }

        if (txtLcolectoresNumeroDeCamarasEstimado != null) {
            txtLcolectoresNumeroDeCamarasEstimado.setValue(null);
            txtLcolectoresNumeroDeCamarasEstimado.setDisabled(true);
        }

        if (txtLcolectoresPorcDeLongitudDeExcavacionAMaquina != null) {
            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setValue(null);
            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setDisabled(true);
        }

        if (txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua != null) {
            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setValue(null);
            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setDisabled(true);
        }

        if (txtLcolectoresPorcDeLongitudDeExcavacionEnSeco != null) {
            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setValue(null);
            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setDisabled(true);
        }

        if (txtLcolectoresPorcDeLongitudDeExcavacionManual != null) {
            txtLcolectoresPorcDeLongitudDeExcavacionManual.setValue(null);
            txtLcolectoresPorcDeLongitudDeExcavacionManual.setDisabled(true);
        }

        if (txtLcolectoresProfundidadDeLlegada != null) {
            txtLcolectoresProfundidadDeLlegada.setValue(null);
            txtLcolectoresProfundidadDeLlegada.setDisabled(true);
        }

        if (txtLcolectoresProfundidadInicialColectorFinal != null) {
            txtLcolectoresProfundidadInicialColectorFinal.setValue(null);
            txtLcolectoresProfundidadInicialColectorFinal.setDisabled(true);
        }

        if (txtLcolectoresQTuboLleno != null) {
            txtLcolectoresQTuboLleno.setValue(null);
            txtLcolectoresQTuboLleno.setDisabled(true);
        }

        if (txtLcolectoresRelacionQQ != null) {
            txtLcolectoresRelacionQQ.setValue(null);
            txtLcolectoresRelacionQQ.setDisabled(true);
        }

        if (txtLcolectoresRelacionYDAdoptada != null) {
            txtLcolectoresRelacionYDAdoptada.setValue(null);
            txtLcolectoresRelacionYDAdoptada.setDisabled(true);
        }

        if (txtLcolectoresSAsumidaPendienteDeLaTuberia != null) {
            txtLcolectoresSAsumidaPendienteDeLaTuberia.setValue(null);
            txtLcolectoresSAsumidaPendienteDeLaTuberia.setDisabled(true);
        }

        if (txtLcolectoresSeccionesDeCamaras != null) {
            txtLcolectoresSeccionesDeCamaras.setValue(null);
            txtLcolectoresSeccionesDeCamaras.setDisabled(true);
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
                ? businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId)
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
            txtLcolectoresAlturaDeExcesoEntibado.setDisabled(false);
            txtLcolectoresAnchoDeLaExcavacion.setDisabled(false);
            txtLcolectoresCaidaEnCamara.setDisabled(false);
            txtLcolectoresCaidaPorPendiente.setDisabled(false);
            txtLcolectoresCaidaTotal.setDisabled(false);
            txtLcolectoresCaidasEnCamaras.setDisabled(false);
            txtLcolectoresCamaras1525.setDisabled(false);
            txtLcolectoresCamaras2535.setDisabled(false);
            txtLcolectoresCamarasDe3540.setDisabled(false);
            txtLcolectoresCamrasDeMayor45.setDisabled(false);
            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setDisabled(false);
            txtLcolectoresDiametroCalculado.setDisabled(false);
            txtLcolectoresDiametroComercialSeleccionado.setDisabled(false);
            txtLcolectoresDiametroExterno.setDisabled(false);
            txtLcolectoresDiasDeBombeoDeAgua.setDisabled(false);
            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setDisabled(false);
            txtLcolectoresEntibados.setDisabled(false);
            txtLcolectoresFranjaTuberia.setDisabled(false);
            txtLcolectoresLongitudDeEntibado.setDisabled(false);
            txtLcolectoresNAsumido.setDisabled(false);
            txtLcolectoresNumeroDeCamarasEstimado.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionManual.setDisabled(false);
            txtLcolectoresProfundidadDeLlegada.setDisabled(false);
            txtLcolectoresProfundidadInicialColectorFinal.setDisabled(false);
            txtLcolectoresQTuboLleno.setDisabled(false);
            txtLcolectoresRelacionQQ.setDisabled(false);
            txtLcolectoresRelacionYDAdoptada.setDisabled(false);
            txtLcolectoresSAsumidaPendienteDeLaTuberia.setDisabled(false);
            txtLcolectoresSeccionesDeCamaras.setDisabled(false);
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
            txtLcolectoresAlturaDeExcesoEntibado.setValue(entity.getLcolectoresAlturaDeExcesoEntibado());
            txtLcolectoresAlturaDeExcesoEntibado.setDisabled(false);
            txtLcolectoresAnchoDeLaExcavacion.setValue(entity.getLcolectoresAnchoDeLaExcavacion());
            txtLcolectoresAnchoDeLaExcavacion.setDisabled(false);
            txtLcolectoresCaidaEnCamara.setValue(entity.getLcolectoresCaidaEnCamara());
            txtLcolectoresCaidaEnCamara.setDisabled(false);
            txtLcolectoresCaidaPorPendiente.setValue(entity.getLcolectoresCaidaPorPendiente());
            txtLcolectoresCaidaPorPendiente.setDisabled(false);
            txtLcolectoresCaidaTotal.setValue(entity.getLcolectoresCaidaTotal());
            txtLcolectoresCaidaTotal.setDisabled(false);
            txtLcolectoresCaidasEnCamaras.setValue(entity.getLcolectoresCaidasEnCamaras());
            txtLcolectoresCaidasEnCamaras.setDisabled(false);
            txtLcolectoresCamaras1525.setValue(entity.getLcolectoresCamaras1525());
            txtLcolectoresCamaras1525.setDisabled(false);
            txtLcolectoresCamaras2535.setValue(entity.getLcolectoresCamaras2535());
            txtLcolectoresCamaras2535.setDisabled(false);
            txtLcolectoresCamarasDe3540.setValue(entity.getLcolectoresCamarasDe3540());
            txtLcolectoresCamarasDe3540.setDisabled(false);
            txtLcolectoresCamrasDeMayor45.setValue(entity.getLcolectoresCamrasDeMayor45());
            txtLcolectoresCamrasDeMayor45.setDisabled(false);
            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setValue(entity.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar());
            txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setDisabled(false);
            txtLcolectoresDiametroCalculado.setValue(entity.getLcolectoresDiametroCalculado());
            txtLcolectoresDiametroCalculado.setDisabled(false);
            txtLcolectoresDiametroComercialSeleccionado.setValue(entity.getLcolectoresDiametroComercialSeleccionado());
            txtLcolectoresDiametroComercialSeleccionado.setDisabled(false);
            txtLcolectoresDiametroExterno.setValue(entity.getLcolectoresDiametroExterno());
            txtLcolectoresDiametroExterno.setDisabled(false);
            txtLcolectoresDiasDeBombeoDeAgua.setValue(entity.getLcolectoresDiasDeBombeoDeAgua());
            txtLcolectoresDiasDeBombeoDeAgua.setDisabled(false);
            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setValue(entity.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta());
            txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setDisabled(false);
            txtLcolectoresEntibados.setValue(entity.getLcolectoresEntibados());
            txtLcolectoresEntibados.setDisabled(false);
            txtLcolectoresFranjaTuberia.setValue(entity.getLcolectoresFranjaTuberia());
            txtLcolectoresFranjaTuberia.setDisabled(false);
            txtLcolectoresLongitudDeEntibado.setValue(entity.getLcolectoresLongitudDeEntibado());
            txtLcolectoresLongitudDeEntibado.setDisabled(false);
            txtLcolectoresNAsumido.setValue(entity.getLcolectoresNAsumido());
            txtLcolectoresNAsumido.setDisabled(false);
            txtLcolectoresNumeroDeCamarasEstimado.setValue(entity.getLcolectoresNumeroDeCamarasEstimado());
            txtLcolectoresNumeroDeCamarasEstimado.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setValue(entity.getLcolectoresPorcDeLongitudDeExcavacionAMaquina());
            txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setValue(entity.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua());
            txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setValue(entity.getLcolectoresPorcDeLongitudDeExcavacionEnSeco());
            txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setDisabled(false);
            txtLcolectoresPorcDeLongitudDeExcavacionManual.setValue(entity.getLcolectoresPorcDeLongitudDeExcavacionManual());
            txtLcolectoresPorcDeLongitudDeExcavacionManual.setDisabled(false);
            txtLcolectoresProfundidadDeLlegada.setValue(entity.getLcolectoresProfundidadDeLlegada());
            txtLcolectoresProfundidadDeLlegada.setDisabled(false);
            txtLcolectoresProfundidadInicialColectorFinal.setValue(entity.getLcolectoresProfundidadInicialColectorFinal());
            txtLcolectoresProfundidadInicialColectorFinal.setDisabled(false);
            txtLcolectoresQTuboLleno.setValue(entity.getLcolectoresQTuboLleno());
            txtLcolectoresQTuboLleno.setDisabled(false);
            txtLcolectoresRelacionQQ.setValue(entity.getLcolectoresRelacionQQ());
            txtLcolectoresRelacionQQ.setDisabled(false);
            txtLcolectoresRelacionYDAdoptada.setValue(entity.getLcolectoresRelacionYDAdoptada());
            txtLcolectoresRelacionYDAdoptada.setDisabled(false);
            txtLcolectoresSAsumidaPendienteDeLaTuberia.setValue(entity.getLcolectoresSAsumidaPendienteDeLaTuberia());
            txtLcolectoresSAsumidaPendienteDeLaTuberia.setDisabled(false);
            txtLcolectoresSeccionesDeCamaras.setValue(entity.getLcolectoresSeccionesDeCamaras());
            txtLcolectoresSeccionesDeCamaras.setDisabled(false);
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
        selectedTecnologiaTratamientoAguaColectores = (TecnologiaTratamientoAguaColectoresDTO) (evt.getComponent()
                                                                                                   .getAttributes()
                                                                                                   .get("selectedTecnologiaTratamientoAguaColectores"));
        txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaColectores.getAlternativaStaId());
        txtAlternativaStaId.setDisabled(false);
        txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcColiformesFecalesPercapitaUfchabdia());
        txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
        txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcDbo5PercapitaKghabdia());
        txtApdcDbo5PercapitaKghabdia.setDisabled(false);
        txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcDqoPercapitaKghabdia());
        txtApdcDqoPercapitaKghabdia.setDisabled(false);
        txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcEcoliPercapitaUfchabdia());
        txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
        txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcHuevosHelmintosPercapitaHuevosl());
        txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
        txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcNitrogenoTotalPercapitaKghabdia());
        txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
        txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcSstPercapitaKghabdia());
        txtApdcSstPercapitaKghabdia.setDisabled(false);
        txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaColectores.getApdcSulfatosPercapitaKghabdia());
        txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
        txtCalculoAreaFinal.setValue(selectedTecnologiaTratamientoAguaColectores.getCalculoAreaFinal());
        txtCalculoAreaFinal.setDisabled(false);
        txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaColectores.getCaudalMaximoDiario());
        txtCaudalMaximoDiario.setDisabled(false);
        txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaColectores.getCaudalMaximoHorario());
        txtCaudalMaximoHorario.setDisabled(false);
        txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaColectores.getCaudalMaximoMensual());
        txtCaudalMaximoMensual.setDisabled(false);
        txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaColectores.getCcddDbo5AfluenteKgdia());
        txtCcddDbo5AfluenteKgdia.setDisabled(false);
        txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaColectores.getCcddDqoAfluenteKgdia());
        txtCcddDqoAfluenteKgdia.setDisabled(false);
        txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaColectores.getCcddSstAfluenteKgdia());
        txtCcddSstAfluenteKgdia.setDisabled(false);
        txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaColectores.getCcddTaTemperaturaAmbienteoc());
        txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
        txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaColectores.getCcddTitemperaturaAfluenteoc());
        txtCcddTitemperaturaAfluenteoc.setDisabled(false);
        txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaColiformesFecalesUfc100ml());
        txtCdaColiformesFecalesUfc100ml.setDisabled(false);
        txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaDbomgl());
        txtCdaDbomgl.setDisabled(false);
        txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaDqomlg());
        txtCdaDqomlg.setDisabled(false);
        txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaEcoliUfc100Ml());
        txtCdaEcoliUfc100Ml.setDisabled(false);
        txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaHuevosDeHelmintosHuevoslitro());
        txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
        txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaNitrogenoTotalmgl());
        txtCdaNitrogenoTotalmgl.setDisabled(false);
        txtCdaPh.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaPh());
        txtCdaPh.setDisabled(false);
        txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaSstmgl());
        txtCdaSstmgl.setDisabled(false);
        txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaSulfatosmgl());
        txtCdaSulfatosmgl.setDisabled(false);
        txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaColectores.getCdaTemperatura());
        txtCdaTemperatura.setDisabled(false);
        txtCompania.setValue(selectedTecnologiaTratamientoAguaColectores.getCompania());
        txtCompania.setDisabled(false);
        txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaColectores.getDdAniocenso());
        txtDdAniocenso.setDisabled(false);
        txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaColectores.getDdAreaComercial());
        txtDdAreaComercial.setDisabled(false);
        txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaColectores.getDdAreaIndustrial());
        txtDdAreaIndustrial.setDisabled(false);
        txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaColectores.getDdAreaInfiltracionHas());
        txtDdAreaInfiltracionHas.setDisabled(false);
        txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdAreaInstitucionales());
        txtDdAreaInstitucionales.setDisabled(false);
        txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalDeAguasResidualesComerciales());
        txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
        txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalDeAguasResidualesDomesticas());
        txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
        txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalDeAguasResidualesIndustriales());
        txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
        txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalDeAguasResidualesInstitucionales());
        txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalDeInfiltracionLs());
        txtDdCaudalDeInfiltracionLs.setDisabled(false);
        txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCaudalTotalDeAguasResiduales());
        txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
        txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCenso2018());
        txtDdCenso2018.setDisabled(false);
        txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaColectores.getDdCoberturaDeAlcantarillado());
        txtDdCoberturaDeAlcantarillado.setDisabled(false);
        txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaColectores.getDdDotacionNeta());
        txtDdDotacionNeta.setDisabled(false);
        txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaColectores.getDdFactorDeRetorno());
        txtDdFactorDeRetorno.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdFactorProduccionDeAguasResidualesComerciales());
        txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdFactorProduccionDeAguasResidualesIndustriales());
        txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaColectores.getDdFactorProduccionDeAguasResidualesInstitucionales());
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaColectores.getDdInfiltracionLshas());
        txtDdInfiltracionLshas.setDisabled(false);
        txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaColectores.getDdMunicipio());
        txtDdMunicipio.setDisabled(false);
        txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaColectores.getDdNumeroDeHabitantesPorVivienda());
        txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
        txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaColectores.getDdNumeroDeUsuarios());
        txtDdNumeroDeUsuarios.setDisabled(false);
        txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaColectores.getDdPeriodoDeDisenio());
        txtDdPeriodoDeDisenio.setDisabled(false);
        txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaColectores.getDdPlanta());
        txtDdPlanta.setDisabled(false);
        txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaColectores.getDdPoblacionActual());
        txtDdPoblacionActual.setDisabled(false);
        txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaColectores.getDdPoblacionEsperada());
        txtDdPoblacionEsperada.setDisabled(false);
        txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaColectores.getDdQmedioLs());
        txtDdQmedioLs.setDisabled(false);
        txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaColectores.getDdTasaGeometrica());
        txtDdTasaGeometrica.setDisabled(false);
        txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcCaudalDeCadaReactor());
        txtDdcCaudalDeCadaReactor.setDisabled(false);
        txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcCaudalDeDiseniols());
        txtDdcCaudalDeDiseniols.setDisabled(false);
        txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcCaudalMaximols());
        txtDdcCaudalMaximols.setDisabled(false);
        txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcCaudalMediols());
        txtDdcCaudalMediols.setDisabled(false);
        txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcDboMgl());
        txtDdcDboMgl.setDisabled(false);
        txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcDqoMgl());
        txtDdcDqoMgl.setDisabled(false);
        txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcNumeroDeUnidades());
        txtDdcNumeroDeUnidades.setDisabled(false);
        txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaColectores.getDdcSstMgl());
        txtDdcSstMgl.setDisabled(false);
        txtDistanciaLinderosParaarea.setValue(selectedTecnologiaTratamientoAguaColectores.getDistanciaLinderosParaarea());
        txtDistanciaLinderosParaarea.setDisabled(false);
        txtEstado.setValue(selectedTecnologiaTratamientoAguaColectores.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaColectores.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaColectores.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtFmd.setValue(selectedTecnologiaTratamientoAguaColectores.getFmd());
        txtFmd.setDisabled(false);
        txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaColectores.getFmdCalcu());
        txtFmdCalcu.setDisabled(false);
        txtFmh.setValue(selectedTecnologiaTratamientoAguaColectores.getFmh());
        txtFmh.setDisabled(false);
        txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaColectores.getFmhCalcu());
        txtFmhCalcu.setDisabled(false);
        txtFmm.setValue(selectedTecnologiaTratamientoAguaColectores.getFmm());
        txtFmm.setDisabled(false);
        txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaColectores.getFmmCalcu());
        txtFmmCalcu.setDisabled(false);
        txtLcolectoresAlturaDeExcesoEntibado.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresAlturaDeExcesoEntibado());
        txtLcolectoresAlturaDeExcesoEntibado.setDisabled(false);
        txtLcolectoresAnchoDeLaExcavacion.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresAnchoDeLaExcavacion());
        txtLcolectoresAnchoDeLaExcavacion.setDisabled(false);
        txtLcolectoresCaidaEnCamara.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCaidaEnCamara());
        txtLcolectoresCaidaEnCamara.setDisabled(false);
        txtLcolectoresCaidaPorPendiente.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCaidaPorPendiente());
        txtLcolectoresCaidaPorPendiente.setDisabled(false);
        txtLcolectoresCaidaTotal.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCaidaTotal());
        txtLcolectoresCaidaTotal.setDisabled(false);
        txtLcolectoresCaidasEnCamaras.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCaidasEnCamaras());
        txtLcolectoresCaidasEnCamaras.setDisabled(false);
        txtLcolectoresCamaras1525.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCamaras1525());
        txtLcolectoresCamaras1525.setDisabled(false);
        txtLcolectoresCamaras2535.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCamaras2535());
        txtLcolectoresCamaras2535.setDisabled(false);
        txtLcolectoresCamarasDe3540.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCamarasDe3540());
        txtLcolectoresCamarasDe3540.setDisabled(false);
        txtLcolectoresCamrasDeMayor45.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCamrasDeMayor45());
        txtLcolectoresCamrasDeMayor45.setDisabled(false);
        txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar());
        txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar.setDisabled(false);
        txtLcolectoresDiametroCalculado.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresDiametroCalculado());
        txtLcolectoresDiametroCalculado.setDisabled(false);
        txtLcolectoresDiametroComercialSeleccionado.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresDiametroComercialSeleccionado());
        txtLcolectoresDiametroComercialSeleccionado.setDisabled(false);
        txtLcolectoresDiametroExterno.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresDiametroExterno());
        txtLcolectoresDiametroExterno.setDisabled(false);
        txtLcolectoresDiasDeBombeoDeAgua.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresDiasDeBombeoDeAgua());
        txtLcolectoresDiasDeBombeoDeAgua.setDisabled(false);
        txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta());
        txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta.setDisabled(false);
        txtLcolectoresEntibados.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresEntibados());
        txtLcolectoresEntibados.setDisabled(false);
        txtLcolectoresFranjaTuberia.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresFranjaTuberia());
        txtLcolectoresFranjaTuberia.setDisabled(false);
        txtLcolectoresLongitudDeEntibado.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresLongitudDeEntibado());
        txtLcolectoresLongitudDeEntibado.setDisabled(false);
        txtLcolectoresNAsumido.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresNAsumido());
        txtLcolectoresNAsumido.setDisabled(false);
        txtLcolectoresNumeroDeCamarasEstimado.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresNumeroDeCamarasEstimado());
        txtLcolectoresNumeroDeCamarasEstimado.setDisabled(false);
        txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresPorcDeLongitudDeExcavacionAMaquina());
        txtLcolectoresPorcDeLongitudDeExcavacionAMaquina.setDisabled(false);
        txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua());
        txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua.setDisabled(false);
        txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresPorcDeLongitudDeExcavacionEnSeco());
        txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setDisabled(false);
        txtLcolectoresPorcDeLongitudDeExcavacionManual.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresPorcDeLongitudDeExcavacionManual());
        txtLcolectoresPorcDeLongitudDeExcavacionManual.setDisabled(false);
        txtLcolectoresProfundidadDeLlegada.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresProfundidadDeLlegada());
        txtLcolectoresProfundidadDeLlegada.setDisabled(false);
        txtLcolectoresProfundidadInicialColectorFinal.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresProfundidadInicialColectorFinal());
        txtLcolectoresProfundidadInicialColectorFinal.setDisabled(false);
        txtLcolectoresQTuboLleno.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresQTuboLleno());
        txtLcolectoresQTuboLleno.setDisabled(false);
        txtLcolectoresRelacionQQ.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresRelacionQQ());
        txtLcolectoresRelacionQQ.setDisabled(false);
        txtLcolectoresRelacionYDAdoptada.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresRelacionYDAdoptada());
        txtLcolectoresRelacionYDAdoptada.setDisabled(false);
        txtLcolectoresSAsumidaPendienteDeLaTuberia.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresSAsumidaPendienteDeLaTuberia());
        txtLcolectoresSAsumidaPendienteDeLaTuberia.setDisabled(false);
        txtLcolectoresSeccionesDeCamaras.setValue(selectedTecnologiaTratamientoAguaColectores.getLcolectoresSeccionesDeCamaras());
        txtLcolectoresSeccionesDeCamaras.setDisabled(false);
        txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaColectores.getPorcenAdministracion());
        txtPorcenAdministracion.setDisabled(false);
        txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaColectores.getPorcenImprevistos());
        txtPorcenImprevistos.setDisabled(false);
        txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaColectores.getPorcenIvaSobreUtilidad());
        txtPorcenIvaSobreUtilidad.setDisabled(false);
        txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaColectores.getPorcenUtilidad());
        txtPorcenUtilidad.setDisabled(false);
        txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcv());
        txtSubtotalCostoOcv.setDisabled(false);
        txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcvAdministracion());
        txtSubtotalCostoOcvAdministracion.setDisabled(false);
        txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcvImprevistos());
        txtSubtotalCostoOcvImprevistos.setDisabled(false);
        txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcvIvaEquipos());
        txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
        txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcvIvaSobreUtilidad());
        txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
        txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalCostoOcvUtilidad());
        txtSubtotalCostoOcvUtilidad.setDisabled(false);
        txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaColectores.getSubtotalRecursos());
        txtSubtotalRecursos.setDisabled(false);
        txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaColectores.getTipoTecnologia());
        txtTipoTecnologia.setDisabled(false);
        txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaColectores.getTotalCostoOcvPrimerAnio());
        txtTotalCostoOcvPrimerAnio.setDisabled(false);
        txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaColectores.getTotalCostoOcvPrimerProyectado());
        txtTotalCostoOcvPrimerProyectado.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaColectores.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaColectores.getTecnologiaTratamientoAguaId());
        txtTecnologiaTratamientoAguaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaColectores == null) &&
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
            entity = new TecnologiaTratamientoAguaColectores();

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
            entity.setLcolectoresAlturaDeExcesoEntibado(FacesUtils.checkDouble(
                    txtLcolectoresAlturaDeExcesoEntibado));
            entity.setLcolectoresAnchoDeLaExcavacion(FacesUtils.checkDouble(
                    txtLcolectoresAnchoDeLaExcavacion));
            entity.setLcolectoresCaidaEnCamara(FacesUtils.checkDouble(
                    txtLcolectoresCaidaEnCamara));
            entity.setLcolectoresCaidaPorPendiente(FacesUtils.checkDouble(
                    txtLcolectoresCaidaPorPendiente));
            entity.setLcolectoresCaidaTotal(FacesUtils.checkDouble(
                    txtLcolectoresCaidaTotal));
            entity.setLcolectoresCaidasEnCamaras(FacesUtils.checkDouble(
                    txtLcolectoresCaidasEnCamaras));
            entity.setLcolectoresCamaras1525(FacesUtils.checkDouble(
                    txtLcolectoresCamaras1525));
            entity.setLcolectoresCamaras2535(FacesUtils.checkDouble(
                    txtLcolectoresCamaras2535));
            entity.setLcolectoresCamarasDe3540(FacesUtils.checkDouble(
                    txtLcolectoresCamarasDe3540));
            entity.setLcolectoresCamrasDeMayor45(FacesUtils.checkDouble(
                    txtLcolectoresCamrasDeMayor45));
            entity.setLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(FacesUtils.checkDouble(
                    txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar));
            entity.setLcolectoresDiametroCalculado(FacesUtils.checkDouble(
                    txtLcolectoresDiametroCalculado));
            entity.setLcolectoresDiametroComercialSeleccionado(FacesUtils.checkDouble(
                    txtLcolectoresDiametroComercialSeleccionado));
            entity.setLcolectoresDiametroExterno(FacesUtils.checkDouble(
                    txtLcolectoresDiametroExterno));
            entity.setLcolectoresDiasDeBombeoDeAgua(FacesUtils.checkDouble(
                    txtLcolectoresDiasDeBombeoDeAgua));
            entity.setLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(FacesUtils.checkDouble(
                    txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta));
            entity.setLcolectoresEntibados(FacesUtils.checkDouble(
                    txtLcolectoresEntibados));
            entity.setLcolectoresFranjaTuberia(FacesUtils.checkDouble(
                    txtLcolectoresFranjaTuberia));
            entity.setLcolectoresLongitudDeEntibado(FacesUtils.checkDouble(
                    txtLcolectoresLongitudDeEntibado));
            entity.setLcolectoresNAsumido(FacesUtils.checkDouble(
                    txtLcolectoresNAsumido));
            entity.setLcolectoresNumeroDeCamarasEstimado(FacesUtils.checkDouble(
                    txtLcolectoresNumeroDeCamarasEstimado));
            entity.setLcolectoresPorcDeLongitudDeExcavacionAMaquina(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionAMaquina));
            entity.setLcolectoresPorcDeLongitudDeExcavacionBajoAgua(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua));
            entity.setLcolectoresPorcDeLongitudDeExcavacionEnSeco(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionEnSeco));
            entity.setLcolectoresPorcDeLongitudDeExcavacionManual(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionManual));
            entity.setLcolectoresProfundidadDeLlegada(FacesUtils.checkDouble(
                    txtLcolectoresProfundidadDeLlegada));
            entity.setLcolectoresProfundidadInicialColectorFinal(FacesUtils.checkDouble(
                    txtLcolectoresProfundidadInicialColectorFinal));
            entity.setLcolectoresQTuboLleno(FacesUtils.checkDouble(
                    txtLcolectoresQTuboLleno));
            entity.setLcolectoresRelacionQQ(FacesUtils.checkDouble(
                    txtLcolectoresRelacionQQ));
            entity.setLcolectoresRelacionYDAdoptada(FacesUtils.checkDouble(
                    txtLcolectoresRelacionYDAdoptada));
            entity.setLcolectoresSAsumidaPendienteDeLaTuberia(FacesUtils.checkDouble(
                    txtLcolectoresSAsumidaPendienteDeLaTuberia));
            entity.setLcolectoresSeccionesDeCamaras(FacesUtils.checkDouble(
                    txtLcolectoresSeccionesDeCamaras));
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
            businessDelegator2View.saveTecnologiaTratamientoAguaColectores(entity);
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
                Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaColectores.getTecnologiaTratamientoAguaId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);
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
            entity.setLcolectoresAlturaDeExcesoEntibado(FacesUtils.checkDouble(
                    txtLcolectoresAlturaDeExcesoEntibado));
            entity.setLcolectoresAnchoDeLaExcavacion(FacesUtils.checkDouble(
                    txtLcolectoresAnchoDeLaExcavacion));
            entity.setLcolectoresCaidaEnCamara(FacesUtils.checkDouble(
                    txtLcolectoresCaidaEnCamara));
            entity.setLcolectoresCaidaPorPendiente(FacesUtils.checkDouble(
                    txtLcolectoresCaidaPorPendiente));
            entity.setLcolectoresCaidaTotal(FacesUtils.checkDouble(
                    txtLcolectoresCaidaTotal));
            entity.setLcolectoresCaidasEnCamaras(FacesUtils.checkDouble(
                    txtLcolectoresCaidasEnCamaras));
            entity.setLcolectoresCamaras1525(FacesUtils.checkDouble(
                    txtLcolectoresCamaras1525));
            entity.setLcolectoresCamaras2535(FacesUtils.checkDouble(
                    txtLcolectoresCamaras2535));
            entity.setLcolectoresCamarasDe3540(FacesUtils.checkDouble(
                    txtLcolectoresCamarasDe3540));
            entity.setLcolectoresCamrasDeMayor45(FacesUtils.checkDouble(
                    txtLcolectoresCamrasDeMayor45));
            entity.setLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(FacesUtils.checkDouble(
                    txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar));
            entity.setLcolectoresDiametroCalculado(FacesUtils.checkDouble(
                    txtLcolectoresDiametroCalculado));
            entity.setLcolectoresDiametroComercialSeleccionado(FacesUtils.checkDouble(
                    txtLcolectoresDiametroComercialSeleccionado));
            entity.setLcolectoresDiametroExterno(FacesUtils.checkDouble(
                    txtLcolectoresDiametroExterno));
            entity.setLcolectoresDiasDeBombeoDeAgua(FacesUtils.checkDouble(
                    txtLcolectoresDiasDeBombeoDeAgua));
            entity.setLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(FacesUtils.checkDouble(
                    txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta));
            entity.setLcolectoresEntibados(FacesUtils.checkDouble(
                    txtLcolectoresEntibados));
            entity.setLcolectoresFranjaTuberia(FacesUtils.checkDouble(
                    txtLcolectoresFranjaTuberia));
            entity.setLcolectoresLongitudDeEntibado(FacesUtils.checkDouble(
                    txtLcolectoresLongitudDeEntibado));
            entity.setLcolectoresNAsumido(FacesUtils.checkDouble(
                    txtLcolectoresNAsumido));
            entity.setLcolectoresNumeroDeCamarasEstimado(FacesUtils.checkDouble(
                    txtLcolectoresNumeroDeCamarasEstimado));
            entity.setLcolectoresPorcDeLongitudDeExcavacionAMaquina(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionAMaquina));
            entity.setLcolectoresPorcDeLongitudDeExcavacionBajoAgua(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua));
            entity.setLcolectoresPorcDeLongitudDeExcavacionEnSeco(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionEnSeco));
            entity.setLcolectoresPorcDeLongitudDeExcavacionManual(FacesUtils.checkDouble(
                    txtLcolectoresPorcDeLongitudDeExcavacionManual));
            entity.setLcolectoresProfundidadDeLlegada(FacesUtils.checkDouble(
                    txtLcolectoresProfundidadDeLlegada));
            entity.setLcolectoresProfundidadInicialColectorFinal(FacesUtils.checkDouble(
                    txtLcolectoresProfundidadInicialColectorFinal));
            entity.setLcolectoresQTuboLleno(FacesUtils.checkDouble(
                    txtLcolectoresQTuboLleno));
            entity.setLcolectoresRelacionQQ(FacesUtils.checkDouble(
                    txtLcolectoresRelacionQQ));
            entity.setLcolectoresRelacionYDAdoptada(FacesUtils.checkDouble(
                    txtLcolectoresRelacionYDAdoptada));
            entity.setLcolectoresSAsumidaPendienteDeLaTuberia(FacesUtils.checkDouble(
                    txtLcolectoresSAsumidaPendienteDeLaTuberia));
            entity.setLcolectoresSeccionesDeCamaras(FacesUtils.checkDouble(
                    txtLcolectoresSeccionesDeCamaras));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaColectores(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaColectores = (TecnologiaTratamientoAguaColectoresDTO) (evt.getComponent()
                                                                                                       .getAttributes()
                                                                                                       .get("selectedTecnologiaTratamientoAguaColectores"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaColectores.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegator2View.deleteTecnologiaTratamientoAguaColectores(entity);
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
            selectedTecnologiaTratamientoAguaColectores = (TecnologiaTratamientoAguaColectoresDTO) (evt.getComponent()
                                                                                                       .getAttributes()
                                                                                                       .get("selectedTecnologiaTratamientoAguaColectores"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaColectores.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaColectores(entity);
            data.remove(selectedTecnologiaTratamientoAguaColectores);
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
        Double lcolectoresAlturaDeExcesoEntibado,
        Double lcolectoresAnchoDeLaExcavacion, Double lcolectoresCaidaEnCamara,
        Double lcolectoresCaidaPorPendiente, Double lcolectoresCaidaTotal,
        Double lcolectoresCaidasEnCamaras, Double lcolectoresCamaras1525,
        Double lcolectoresCamaras2535, Double lcolectoresCamarasDe3540,
        Double lcolectoresCamrasDeMayor45,
        Double lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar,
        Double lcolectoresDiametroCalculado,
        Double lcolectoresDiametroComercialSeleccionado,
        Double lcolectoresDiametroExterno,
        Double lcolectoresDiasDeBombeoDeAgua,
        Double lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta,
        Double lcolectoresEntibados, Double lcolectoresFranjaTuberia,
        Double lcolectoresLongitudDeEntibado, Double lcolectoresNAsumido,
        Double lcolectoresNumeroDeCamarasEstimado,
        Double lcolectoresPorcDeLongitudDeExcavacionAMaquina,
        Double lcolectoresPorcDeLongitudDeExcavacionBajoAgua,
        Double lcolectoresPorcDeLongitudDeExcavacionEnSeco,
        Double lcolectoresPorcDeLongitudDeExcavacionManual,
        Double lcolectoresProfundidadDeLlegada,
        Double lcolectoresProfundidadInicialColectorFinal,
        Double lcolectoresQTuboLleno, Double lcolectoresRelacionQQ,
        Double lcolectoresRelacionYDAdoptada,
        Double lcolectoresSAsumidaPendienteDeLaTuberia,
        Double lcolectoresSeccionesDeCamaras, Double porcenAdministracion,
        Double porcenImprevistos, Double porcenIvaSobreUtilidad,
        Double porcenUtilidad, Double subtotalCostoOcv,
        Double subtotalCostoOcvAdministracion,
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
            entity.setLcolectoresAlturaDeExcesoEntibado(FacesUtils.checkDouble(
                    lcolectoresAlturaDeExcesoEntibado));
            entity.setLcolectoresAnchoDeLaExcavacion(FacesUtils.checkDouble(
                    lcolectoresAnchoDeLaExcavacion));
            entity.setLcolectoresCaidaEnCamara(FacesUtils.checkDouble(
                    lcolectoresCaidaEnCamara));
            entity.setLcolectoresCaidaPorPendiente(FacesUtils.checkDouble(
                    lcolectoresCaidaPorPendiente));
            entity.setLcolectoresCaidaTotal(FacesUtils.checkDouble(
                    lcolectoresCaidaTotal));
            entity.setLcolectoresCaidasEnCamaras(FacesUtils.checkDouble(
                    lcolectoresCaidasEnCamaras));
            entity.setLcolectoresCamaras1525(FacesUtils.checkDouble(
                    lcolectoresCamaras1525));
            entity.setLcolectoresCamaras2535(FacesUtils.checkDouble(
                    lcolectoresCamaras2535));
            entity.setLcolectoresCamarasDe3540(FacesUtils.checkDouble(
                    lcolectoresCamarasDe3540));
            entity.setLcolectoresCamrasDeMayor45(FacesUtils.checkDouble(
                    lcolectoresCamrasDeMayor45));
            entity.setLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(FacesUtils.checkDouble(
                    lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar));
            entity.setLcolectoresDiametroCalculado(FacesUtils.checkDouble(
                    lcolectoresDiametroCalculado));
            entity.setLcolectoresDiametroComercialSeleccionado(FacesUtils.checkDouble(
                    lcolectoresDiametroComercialSeleccionado));
            entity.setLcolectoresDiametroExterno(FacesUtils.checkDouble(
                    lcolectoresDiametroExterno));
            entity.setLcolectoresDiasDeBombeoDeAgua(FacesUtils.checkDouble(
                    lcolectoresDiasDeBombeoDeAgua));
            entity.setLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(FacesUtils.checkDouble(
                    lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta));
            entity.setLcolectoresEntibados(FacesUtils.checkDouble(
                    lcolectoresEntibados));
            entity.setLcolectoresFranjaTuberia(FacesUtils.checkDouble(
                    lcolectoresFranjaTuberia));
            entity.setLcolectoresLongitudDeEntibado(FacesUtils.checkDouble(
                    lcolectoresLongitudDeEntibado));
            entity.setLcolectoresNAsumido(FacesUtils.checkDouble(
                    lcolectoresNAsumido));
            entity.setLcolectoresNumeroDeCamarasEstimado(FacesUtils.checkDouble(
                    lcolectoresNumeroDeCamarasEstimado));
            entity.setLcolectoresPorcDeLongitudDeExcavacionAMaquina(FacesUtils.checkDouble(
                    lcolectoresPorcDeLongitudDeExcavacionAMaquina));
            entity.setLcolectoresPorcDeLongitudDeExcavacionBajoAgua(FacesUtils.checkDouble(
                    lcolectoresPorcDeLongitudDeExcavacionBajoAgua));
            entity.setLcolectoresPorcDeLongitudDeExcavacionEnSeco(FacesUtils.checkDouble(
                    lcolectoresPorcDeLongitudDeExcavacionEnSeco));
            entity.setLcolectoresPorcDeLongitudDeExcavacionManual(FacesUtils.checkDouble(
                    lcolectoresPorcDeLongitudDeExcavacionManual));
            entity.setLcolectoresProfundidadDeLlegada(FacesUtils.checkDouble(
                    lcolectoresProfundidadDeLlegada));
            entity.setLcolectoresProfundidadInicialColectorFinal(FacesUtils.checkDouble(
                    lcolectoresProfundidadInicialColectorFinal));
            entity.setLcolectoresQTuboLleno(FacesUtils.checkDouble(
                    lcolectoresQTuboLleno));
            entity.setLcolectoresRelacionQQ(FacesUtils.checkDouble(
                    lcolectoresRelacionQQ));
            entity.setLcolectoresRelacionYDAdoptada(FacesUtils.checkDouble(
                    lcolectoresRelacionYDAdoptada));
            entity.setLcolectoresSAsumidaPendienteDeLaTuberia(FacesUtils.checkDouble(
                    lcolectoresSAsumidaPendienteDeLaTuberia));
            entity.setLcolectoresSeccionesDeCamaras(FacesUtils.checkDouble(
                    lcolectoresSeccionesDeCamaras));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaColectores(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaColectoresView").requestRender();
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

    public InputText getTxtLcolectoresAlturaDeExcesoEntibado() {
        return txtLcolectoresAlturaDeExcesoEntibado;
    }

    public void setTxtLcolectoresAlturaDeExcesoEntibado(
        InputText txtLcolectoresAlturaDeExcesoEntibado) {
        this.txtLcolectoresAlturaDeExcesoEntibado = txtLcolectoresAlturaDeExcesoEntibado;
    }

    public InputText getTxtLcolectoresAnchoDeLaExcavacion() {
        return txtLcolectoresAnchoDeLaExcavacion;
    }

    public void setTxtLcolectoresAnchoDeLaExcavacion(
        InputText txtLcolectoresAnchoDeLaExcavacion) {
        this.txtLcolectoresAnchoDeLaExcavacion = txtLcolectoresAnchoDeLaExcavacion;
    }

    public InputText getTxtLcolectoresCaidaEnCamara() {
        return txtLcolectoresCaidaEnCamara;
    }

    public void setTxtLcolectoresCaidaEnCamara(
        InputText txtLcolectoresCaidaEnCamara) {
        this.txtLcolectoresCaidaEnCamara = txtLcolectoresCaidaEnCamara;
    }

    public InputText getTxtLcolectoresCaidaPorPendiente() {
        return txtLcolectoresCaidaPorPendiente;
    }

    public void setTxtLcolectoresCaidaPorPendiente(
        InputText txtLcolectoresCaidaPorPendiente) {
        this.txtLcolectoresCaidaPorPendiente = txtLcolectoresCaidaPorPendiente;
    }

    public InputText getTxtLcolectoresCaidaTotal() {
        return txtLcolectoresCaidaTotal;
    }

    public void setTxtLcolectoresCaidaTotal(InputText txtLcolectoresCaidaTotal) {
        this.txtLcolectoresCaidaTotal = txtLcolectoresCaidaTotal;
    }

    public InputText getTxtLcolectoresCaidasEnCamaras() {
        return txtLcolectoresCaidasEnCamaras;
    }

    public void setTxtLcolectoresCaidasEnCamaras(
        InputText txtLcolectoresCaidasEnCamaras) {
        this.txtLcolectoresCaidasEnCamaras = txtLcolectoresCaidasEnCamaras;
    }

    public InputText getTxtLcolectoresCamaras1525() {
        return txtLcolectoresCamaras1525;
    }

    public void setTxtLcolectoresCamaras1525(
        InputText txtLcolectoresCamaras1525) {
        this.txtLcolectoresCamaras1525 = txtLcolectoresCamaras1525;
    }

    public InputText getTxtLcolectoresCamaras2535() {
        return txtLcolectoresCamaras2535;
    }

    public void setTxtLcolectoresCamaras2535(
        InputText txtLcolectoresCamaras2535) {
        this.txtLcolectoresCamaras2535 = txtLcolectoresCamaras2535;
    }

    public InputText getTxtLcolectoresCamarasDe3540() {
        return txtLcolectoresCamarasDe3540;
    }

    public void setTxtLcolectoresCamarasDe3540(
        InputText txtLcolectoresCamarasDe3540) {
        this.txtLcolectoresCamarasDe3540 = txtLcolectoresCamarasDe3540;
    }

    public InputText getTxtLcolectoresCamrasDeMayor45() {
        return txtLcolectoresCamrasDeMayor45;
    }

    public void setTxtLcolectoresCamrasDeMayor45(
        InputText txtLcolectoresCamrasDeMayor45) {
        this.txtLcolectoresCamrasDeMayor45 = txtLcolectoresCamrasDeMayor45;
    }

    public InputText getTxtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar() {
        return txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    }

    public void setTxtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(
        InputText txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar) {
        this.txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar = txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    }

    public InputText getTxtLcolectoresDiametroCalculado() {
        return txtLcolectoresDiametroCalculado;
    }

    public void setTxtLcolectoresDiametroCalculado(
        InputText txtLcolectoresDiametroCalculado) {
        this.txtLcolectoresDiametroCalculado = txtLcolectoresDiametroCalculado;
    }

    public InputText getTxtLcolectoresDiametroComercialSeleccionado() {
        return txtLcolectoresDiametroComercialSeleccionado;
    }

    public void setTxtLcolectoresDiametroComercialSeleccionado(
        InputText txtLcolectoresDiametroComercialSeleccionado) {
        this.txtLcolectoresDiametroComercialSeleccionado = txtLcolectoresDiametroComercialSeleccionado;
    }

    public InputText getTxtLcolectoresDiametroExterno() {
        return txtLcolectoresDiametroExterno;
    }

    public void setTxtLcolectoresDiametroExterno(
        InputText txtLcolectoresDiametroExterno) {
        this.txtLcolectoresDiametroExterno = txtLcolectoresDiametroExterno;
    }

    public InputText getTxtLcolectoresDiasDeBombeoDeAgua() {
        return txtLcolectoresDiasDeBombeoDeAgua;
    }

    public void setTxtLcolectoresDiasDeBombeoDeAgua(
        InputText txtLcolectoresDiasDeBombeoDeAgua) {
        this.txtLcolectoresDiasDeBombeoDeAgua = txtLcolectoresDiasDeBombeoDeAgua;
    }

    public InputText getTxtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta() {
        return txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    }

    public void setTxtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(
        InputText txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta) {
        this.txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta = txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    }

    public InputText getTxtLcolectoresEntibados() {
        return txtLcolectoresEntibados;
    }

    public void setTxtLcolectoresEntibados(InputText txtLcolectoresEntibados) {
        this.txtLcolectoresEntibados = txtLcolectoresEntibados;
    }

    public InputText getTxtLcolectoresFranjaTuberia() {
        return txtLcolectoresFranjaTuberia;
    }

    public void setTxtLcolectoresFranjaTuberia(
        InputText txtLcolectoresFranjaTuberia) {
        this.txtLcolectoresFranjaTuberia = txtLcolectoresFranjaTuberia;
    }

    public InputText getTxtLcolectoresLongitudDeEntibado() {
        return txtLcolectoresLongitudDeEntibado;
    }

    public void setTxtLcolectoresLongitudDeEntibado(
        InputText txtLcolectoresLongitudDeEntibado) {
        this.txtLcolectoresLongitudDeEntibado = txtLcolectoresLongitudDeEntibado;
    }

    public InputText getTxtLcolectoresNAsumido() {
        return txtLcolectoresNAsumido;
    }

    public void setTxtLcolectoresNAsumido(InputText txtLcolectoresNAsumido) {
        this.txtLcolectoresNAsumido = txtLcolectoresNAsumido;
    }

    public InputText getTxtLcolectoresNumeroDeCamarasEstimado() {
        return txtLcolectoresNumeroDeCamarasEstimado;
    }

    public void setTxtLcolectoresNumeroDeCamarasEstimado(
        InputText txtLcolectoresNumeroDeCamarasEstimado) {
        this.txtLcolectoresNumeroDeCamarasEstimado = txtLcolectoresNumeroDeCamarasEstimado;
    }

    public InputText getTxtLcolectoresPorcDeLongitudDeExcavacionAMaquina() {
        return txtLcolectoresPorcDeLongitudDeExcavacionAMaquina;
    }

    public void setTxtLcolectoresPorcDeLongitudDeExcavacionAMaquina(
        InputText txtLcolectoresPorcDeLongitudDeExcavacionAMaquina) {
        this.txtLcolectoresPorcDeLongitudDeExcavacionAMaquina = txtLcolectoresPorcDeLongitudDeExcavacionAMaquina;
    }

    public InputText getTxtLcolectoresPorcDeLongitudDeExcavacionBajoAgua() {
        return txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    }

    public void setTxtLcolectoresPorcDeLongitudDeExcavacionBajoAgua(
        InputText txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua) {
        this.txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua = txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    }

    public InputText getTxtLcolectoresPorcDeLongitudDeExcavacionEnSeco() {
        return txtLcolectoresPorcDeLongitudDeExcavacionEnSeco;
    }

    public void setTxtLcolectoresPorcDeLongitudDeExcavacionEnSeco(
        InputText txtLcolectoresPorcDeLongitudDeExcavacionEnSeco) {
        this.txtLcolectoresPorcDeLongitudDeExcavacionEnSeco = txtLcolectoresPorcDeLongitudDeExcavacionEnSeco;
    }

    public InputText getTxtLcolectoresPorcDeLongitudDeExcavacionManual() {
        return txtLcolectoresPorcDeLongitudDeExcavacionManual;
    }

    public void setTxtLcolectoresPorcDeLongitudDeExcavacionManual(
        InputText txtLcolectoresPorcDeLongitudDeExcavacionManual) {
        this.txtLcolectoresPorcDeLongitudDeExcavacionManual = txtLcolectoresPorcDeLongitudDeExcavacionManual;
    }

    public InputText getTxtLcolectoresProfundidadDeLlegada() {
        return txtLcolectoresProfundidadDeLlegada;
    }

    public void setTxtLcolectoresProfundidadDeLlegada(
        InputText txtLcolectoresProfundidadDeLlegada) {
        this.txtLcolectoresProfundidadDeLlegada = txtLcolectoresProfundidadDeLlegada;
    }

    public InputText getTxtLcolectoresProfundidadInicialColectorFinal() {
        return txtLcolectoresProfundidadInicialColectorFinal;
    }

    public void setTxtLcolectoresProfundidadInicialColectorFinal(
        InputText txtLcolectoresProfundidadInicialColectorFinal) {
        this.txtLcolectoresProfundidadInicialColectorFinal = txtLcolectoresProfundidadInicialColectorFinal;
    }

    public InputText getTxtLcolectoresQTuboLleno() {
        return txtLcolectoresQTuboLleno;
    }

    public void setTxtLcolectoresQTuboLleno(InputText txtLcolectoresQTuboLleno) {
        this.txtLcolectoresQTuboLleno = txtLcolectoresQTuboLleno;
    }

    public InputText getTxtLcolectoresRelacionQQ() {
        return txtLcolectoresRelacionQQ;
    }

    public void setTxtLcolectoresRelacionQQ(InputText txtLcolectoresRelacionQQ) {
        this.txtLcolectoresRelacionQQ = txtLcolectoresRelacionQQ;
    }

    public InputText getTxtLcolectoresRelacionYDAdoptada() {
        return txtLcolectoresRelacionYDAdoptada;
    }

    public void setTxtLcolectoresRelacionYDAdoptada(
        InputText txtLcolectoresRelacionYDAdoptada) {
        this.txtLcolectoresRelacionYDAdoptada = txtLcolectoresRelacionYDAdoptada;
    }

    public InputText getTxtLcolectoresSAsumidaPendienteDeLaTuberia() {
        return txtLcolectoresSAsumidaPendienteDeLaTuberia;
    }

    public void setTxtLcolectoresSAsumidaPendienteDeLaTuberia(
        InputText txtLcolectoresSAsumidaPendienteDeLaTuberia) {
        this.txtLcolectoresSAsumidaPendienteDeLaTuberia = txtLcolectoresSAsumidaPendienteDeLaTuberia;
    }

    public InputText getTxtLcolectoresSeccionesDeCamaras() {
        return txtLcolectoresSeccionesDeCamaras;
    }

    public void setTxtLcolectoresSeccionesDeCamaras(
        InputText txtLcolectoresSeccionesDeCamaras) {
        this.txtLcolectoresSeccionesDeCamaras = txtLcolectoresSeccionesDeCamaras;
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

    public List<TecnologiaTratamientoAguaColectoresDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaColectores();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaColectoresDTO> tecnologiaTratamientoAguaColectoresDTO) {
        this.data = tecnologiaTratamientoAguaColectoresDTO;
    }

    public TecnologiaTratamientoAguaColectoresDTO getSelectedTecnologiaTratamientoAguaColectores() {
        return selectedTecnologiaTratamientoAguaColectores;
    }

    public void setSelectedTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectoresDTO tecnologiaTratamientoAguaColectores) {
        this.selectedTecnologiaTratamientoAguaColectores = tecnologiaTratamientoAguaColectores;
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
