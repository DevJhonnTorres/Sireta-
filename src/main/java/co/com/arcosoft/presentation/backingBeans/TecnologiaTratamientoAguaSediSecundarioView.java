package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediSecundarioDTO;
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
public class TecnologiaTratamientoAguaSediSecundarioView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediSecundarioView.class);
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
    private InputText txtPorcenAdministracion;
    private InputText txtPorcenImprevistos;
    private InputText txtPorcenIvaSobreUtilidad;
    private InputText txtPorcenUtilidad;
    private InputText txtSsecundarioAlturaDeExcavacionM;
    private InputText txtSsecundarioAlturaM;
    private InputText txtSsecundarioAlturaTotalM;
    private InputText txtSsecundarioAlturaUtil;
    private InputText txtSsecundarioAreaUnidad;
    private InputText txtSsecundarioCargaAplicadaParaCaudalMaximo;
    private InputText txtSsecundarioCargaSobreElVertederoM3MDia;
    private InputText txtSsecundarioCargaSobreVerteCaudalMaximo;
    private InputText txtSsecundarioCargaSuperficialAplicadaM3M2D;
    private InputText txtSsecundarioCaudalPorUnidad;
    private InputText txtSsecundarioColiformesFecalesUfc100Ml;
    private InputText txtSsecundarioDbo5EfluenteMgL;
    private InputText txtSsecundarioDiametroM;
    private InputText txtSsecundarioDimensionamientoAlturaUtil;
    private InputText txtSsecundarioDqoEfluenteMgL;
    private InputText txtSsecundarioEColiUfc100Ml;
    private InputText txtSsecundarioEspesorDeMurosM;
    private InputText txtSsecundarioEspesorLosaM;
    private InputText txtSsecundarioHuevosDeHelmintosHuevosL;
    private InputText txtSsecundarioL1M;
    private InputText txtSsecundarioNitrogenoTotalMgL;
    private InputText txtSsecundarioNumeroDeUnidades;
    private InputText txtSsecundarioRemdbo5;
    private InputText txtSsecundarioRemdqo;
    private InputText txtSsecundarioRemocioncoliformesFecales;
    private InputText txtSsecundarioRemocionecoli;
    private InputText txtSsecundarioRemocionhuevosDeHelmintos;
    private InputText txtSsecundarioRemocionnitrogenoTotal;
    private InputText txtSsecundarioRemsst;
    private InputText txtSsecundarioRemsulfatos;
    private InputText txtSsecundarioSeccion;
    private InputText txtSsecundarioSstEfluenteMgL;
    private InputText txtSsecundarioSulfatosEfluenteMgL;
    private InputText txtSsecundarioTiempoDeReteHidraCaudalMaximo;
    private InputText txtSsecundarioTiempoDeRetencion;
    private InputText txtSsecundarioTiempoDeRetencionMinimoHoras;
    private InputText txtSsecundarioVolumen;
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
    private List<TecnologiaTratamientoAguaSediSecundarioDTO> data;
    private TecnologiaTratamientoAguaSediSecundarioDTO selectedTecnologiaTratamientoAguaSediSecundario;
    private TecnologiaTratamientoAguaSediSecundario entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaSediSecundarioView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaSediSecundarioDTO tecnologiaTratamientoAguaSediSecundarioDTO =
                (TecnologiaTratamientoAguaSediSecundarioDTO) e.getObject();

            if (txtAlternativaStaId == null) {
                txtAlternativaStaId = new InputText();
            }

            txtAlternativaStaId.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getAlternativaStaId());

            if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
                txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
            }

            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcColiformesFecalesPercapitaUfchabdia());

            if (txtApdcDbo5PercapitaKghabdia == null) {
                txtApdcDbo5PercapitaKghabdia = new InputText();
            }

            txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcDbo5PercapitaKghabdia());

            if (txtApdcDqoPercapitaKghabdia == null) {
                txtApdcDqoPercapitaKghabdia = new InputText();
            }

            txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcDqoPercapitaKghabdia());

            if (txtApdcEcoliPercapitaUfchabdia == null) {
                txtApdcEcoliPercapitaUfchabdia = new InputText();
            }

            txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcEcoliPercapitaUfchabdia());

            if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
                txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
            }

            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcHuevosHelmintosPercapitaHuevosl());

            if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
                txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
            }

            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcNitrogenoTotalPercapitaKghabdia());

            if (txtApdcSstPercapitaKghabdia == null) {
                txtApdcSstPercapitaKghabdia = new InputText();
            }

            txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcSstPercapitaKghabdia());

            if (txtApdcSulfatosPercapitaKghabdia == null) {
                txtApdcSulfatosPercapitaKghabdia = new InputText();
            }

            txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getApdcSulfatosPercapitaKghabdia());

            if (txtCalculoAreaFinal == null) {
                txtCalculoAreaFinal = new InputText();
            }

            txtCalculoAreaFinal.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCalculoAreaFinal());

            if (txtCaudalMaximoDiario == null) {
                txtCaudalMaximoDiario = new InputText();
            }

            txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCaudalMaximoDiario());

            if (txtCaudalMaximoHorario == null) {
                txtCaudalMaximoHorario = new InputText();
            }

            txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCaudalMaximoHorario());

            if (txtCaudalMaximoMensual == null) {
                txtCaudalMaximoMensual = new InputText();
            }

            txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCaudalMaximoMensual());

            if (txtCcddDbo5AfluenteKgdia == null) {
                txtCcddDbo5AfluenteKgdia = new InputText();
            }

            txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCcddDbo5AfluenteKgdia());

            if (txtCcddDqoAfluenteKgdia == null) {
                txtCcddDqoAfluenteKgdia = new InputText();
            }

            txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCcddDqoAfluenteKgdia());

            if (txtCcddSstAfluenteKgdia == null) {
                txtCcddSstAfluenteKgdia = new InputText();
            }

            txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCcddSstAfluenteKgdia());

            if (txtCcddTaTemperaturaAmbienteoc == null) {
                txtCcddTaTemperaturaAmbienteoc = new InputText();
            }

            txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCcddTaTemperaturaAmbienteoc());

            if (txtCcddTitemperaturaAfluenteoc == null) {
                txtCcddTitemperaturaAfluenteoc = new InputText();
            }

            txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCcddTitemperaturaAfluenteoc());

            if (txtCdaColiformesFecalesUfc100ml == null) {
                txtCdaColiformesFecalesUfc100ml = new InputText();
            }

            txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaColiformesFecalesUfc100ml());

            if (txtCdaDbomgl == null) {
                txtCdaDbomgl = new InputText();
            }

            txtCdaDbomgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaDbomgl());

            if (txtCdaDqomlg == null) {
                txtCdaDqomlg = new InputText();
            }

            txtCdaDqomlg.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaDqomlg());

            if (txtCdaEcoliUfc100Ml == null) {
                txtCdaEcoliUfc100Ml = new InputText();
            }

            txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaEcoliUfc100Ml());

            if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
                txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
            }

            txtCdaHuevosDeHelmintosHuevoslitro.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaHuevosDeHelmintosHuevoslitro());

            if (txtCdaNitrogenoTotalmgl == null) {
                txtCdaNitrogenoTotalmgl = new InputText();
            }

            txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaNitrogenoTotalmgl());

            if (txtCdaPh == null) {
                txtCdaPh = new InputText();
            }

            txtCdaPh.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaPh());

            if (txtCdaSstmgl == null) {
                txtCdaSstmgl = new InputText();
            }

            txtCdaSstmgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaSstmgl());

            if (txtCdaSulfatosmgl == null) {
                txtCdaSulfatosmgl = new InputText();
            }

            txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaSulfatosmgl());

            if (txtCdaTemperatura == null) {
                txtCdaTemperatura = new InputText();
            }

            txtCdaTemperatura.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCdaTemperatura());

            if (txtCompania == null) {
                txtCompania = new InputText();
            }

            txtCompania.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getCompania());

            if (txtDdAniocenso == null) {
                txtDdAniocenso = new InputText();
            }

            txtDdAniocenso.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdAniocenso());

            if (txtDdAreaComercial == null) {
                txtDdAreaComercial = new InputText();
            }

            txtDdAreaComercial.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdAreaComercial());

            if (txtDdAreaIndustrial == null) {
                txtDdAreaIndustrial = new InputText();
            }

            txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdAreaIndustrial());

            if (txtDdAreaInfiltracionHas == null) {
                txtDdAreaInfiltracionHas = new InputText();
            }

            txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdAreaInfiltracionHas());

            if (txtDdAreaInstitucionales == null) {
                txtDdAreaInstitucionales = new InputText();
            }

            txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdAreaInstitucionales());

            if (txtDdCaudalDeAguasResidualesComerciales == null) {
                txtDdCaudalDeAguasResidualesComerciales = new InputText();
            }

            txtDdCaudalDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalDeAguasResidualesComerciales());

            if (txtDdCaudalDeAguasResidualesDomesticas == null) {
                txtDdCaudalDeAguasResidualesDomesticas = new InputText();
            }

            txtDdCaudalDeAguasResidualesDomesticas.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalDeAguasResidualesDomesticas());

            if (txtDdCaudalDeAguasResidualesIndustriales == null) {
                txtDdCaudalDeAguasResidualesIndustriales = new InputText();
            }

            txtDdCaudalDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalDeAguasResidualesIndustriales());

            if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
                txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdCaudalDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalDeAguasResidualesInstitucionales());

            if (txtDdCaudalDeInfiltracionLs == null) {
                txtDdCaudalDeInfiltracionLs = new InputText();
            }

            txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalDeInfiltracionLs());

            if (txtDdCaudalTotalDeAguasResiduales == null) {
                txtDdCaudalTotalDeAguasResiduales = new InputText();
            }

            txtDdCaudalTotalDeAguasResiduales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCaudalTotalDeAguasResiduales());

            if (txtDdCenso2018 == null) {
                txtDdCenso2018 = new InputText();
            }

            txtDdCenso2018.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCenso2018());

            if (txtDdCoberturaDeAlcantarillado == null) {
                txtDdCoberturaDeAlcantarillado = new InputText();
            }

            txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdCoberturaDeAlcantarillado());

            if (txtDdDotacionNeta == null) {
                txtDdDotacionNeta = new InputText();
            }

            txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdDotacionNeta());

            if (txtDdFactorDeRetorno == null) {
                txtDdFactorDeRetorno = new InputText();
            }

            txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdFactorDeRetorno());

            if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
                txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdFactorProduccionDeAguasResidualesComerciales());

            if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
                txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

            if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
                txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

            if (txtDdInfiltracionLshas == null) {
                txtDdInfiltracionLshas = new InputText();
            }

            txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdInfiltracionLshas());

            if (txtDdMunicipio == null) {
                txtDdMunicipio = new InputText();
            }

            txtDdMunicipio.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdMunicipio());

            if (txtDdNumeroDeHabitantesPorVivienda == null) {
                txtDdNumeroDeHabitantesPorVivienda = new InputText();
            }

            txtDdNumeroDeHabitantesPorVivienda.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdNumeroDeHabitantesPorVivienda());

            if (txtDdNumeroDeUsuarios == null) {
                txtDdNumeroDeUsuarios = new InputText();
            }

            txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdNumeroDeUsuarios());

            if (txtDdPeriodoDeDisenio == null) {
                txtDdPeriodoDeDisenio = new InputText();
            }

            txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdPeriodoDeDisenio());

            if (txtDdPlanta == null) {
                txtDdPlanta = new InputText();
            }

            txtDdPlanta.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdPlanta());

            if (txtDdPoblacionActual == null) {
                txtDdPoblacionActual = new InputText();
            }

            txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdPoblacionActual());

            if (txtDdPoblacionEsperada == null) {
                txtDdPoblacionEsperada = new InputText();
            }

            txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdPoblacionEsperada());

            if (txtDdQmedioLs == null) {
                txtDdQmedioLs = new InputText();
            }

            txtDdQmedioLs.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdQmedioLs());

            if (txtDdTasaGeometrica == null) {
                txtDdTasaGeometrica = new InputText();
            }

            txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdTasaGeometrica());

            if (txtDdcCaudalDeCadaReactor == null) {
                txtDdcCaudalDeCadaReactor = new InputText();
            }

            txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcCaudalDeCadaReactor());

            if (txtDdcCaudalDeDiseniols == null) {
                txtDdcCaudalDeDiseniols = new InputText();
            }

            txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcCaudalDeDiseniols());

            if (txtDdcCaudalMaximols == null) {
                txtDdcCaudalMaximols = new InputText();
            }

            txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcCaudalMaximols());

            if (txtDdcCaudalMediols == null) {
                txtDdcCaudalMediols = new InputText();
            }

            txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcCaudalMediols());

            if (txtDdcDboMgl == null) {
                txtDdcDboMgl = new InputText();
            }

            txtDdcDboMgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcDboMgl());

            if (txtDdcDqoMgl == null) {
                txtDdcDqoMgl = new InputText();
            }

            txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcDqoMgl());

            if (txtDdcNumeroDeUnidades == null) {
                txtDdcNumeroDeUnidades = new InputText();
            }

            txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcNumeroDeUnidades());

            if (txtDdcSstMgl == null) {
                txtDdcSstMgl = new InputText();
            }

            txtDdcSstMgl.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDdcSstMgl());

            if (txtDistanciaLinderosParaarea == null) {
                txtDistanciaLinderosParaarea = new InputText();
            }

            txtDistanciaLinderosParaarea.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getDistanciaLinderosParaarea());

            if (txtEstado == null) {
                txtEstado = new InputText();
            }

            txtEstado.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getEstado());

            if (txtFmd == null) {
                txtFmd = new InputText();
            }

            txtFmd.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmd());

            if (txtFmdCalcu == null) {
                txtFmdCalcu = new InputText();
            }

            txtFmdCalcu.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmdCalcu());

            if (txtFmh == null) {
                txtFmh = new InputText();
            }

            txtFmh.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmh());

            if (txtFmhCalcu == null) {
                txtFmhCalcu = new InputText();
            }

            txtFmhCalcu.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmhCalcu());

            if (txtFmm == null) {
                txtFmm = new InputText();
            }

            txtFmm.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmm());

            if (txtFmmCalcu == null) {
                txtFmmCalcu = new InputText();
            }

            txtFmmCalcu.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFmmCalcu());

            if (txtPorcenAdministracion == null) {
                txtPorcenAdministracion = new InputText();
            }

            txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getPorcenAdministracion());

            if (txtPorcenImprevistos == null) {
                txtPorcenImprevistos = new InputText();
            }

            txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getPorcenImprevistos());

            if (txtPorcenIvaSobreUtilidad == null) {
                txtPorcenIvaSobreUtilidad = new InputText();
            }

            txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getPorcenIvaSobreUtilidad());

            if (txtPorcenUtilidad == null) {
                txtPorcenUtilidad = new InputText();
            }

            txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getPorcenUtilidad());

            if (txtSsecundarioAlturaDeExcavacionM == null) {
                txtSsecundarioAlturaDeExcavacionM = new InputText();
            }

            txtSsecundarioAlturaDeExcavacionM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioAlturaDeExcavacionM());

            if (txtSsecundarioAlturaM == null) {
                txtSsecundarioAlturaM = new InputText();
            }

            txtSsecundarioAlturaM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioAlturaM());

            if (txtSsecundarioAlturaTotalM == null) {
                txtSsecundarioAlturaTotalM = new InputText();
            }

            txtSsecundarioAlturaTotalM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioAlturaTotalM());

            if (txtSsecundarioAlturaUtil == null) {
                txtSsecundarioAlturaUtil = new InputText();
            }

            txtSsecundarioAlturaUtil.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioAlturaUtil());

            if (txtSsecundarioAreaUnidad == null) {
                txtSsecundarioAreaUnidad = new InputText();
            }

            txtSsecundarioAreaUnidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioAreaUnidad());

            if (txtSsecundarioCargaAplicadaParaCaudalMaximo == null) {
                txtSsecundarioCargaAplicadaParaCaudalMaximo = new InputText();
            }

            txtSsecundarioCargaAplicadaParaCaudalMaximo.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioCargaAplicadaParaCaudalMaximo());

            if (txtSsecundarioCargaSobreElVertederoM3MDia == null) {
                txtSsecundarioCargaSobreElVertederoM3MDia = new InputText();
            }

            txtSsecundarioCargaSobreElVertederoM3MDia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioCargaSobreElVertederoM3MDia());

            if (txtSsecundarioCargaSobreVerteCaudalMaximo == null) {
                txtSsecundarioCargaSobreVerteCaudalMaximo = new InputText();
            }

            txtSsecundarioCargaSobreVerteCaudalMaximo.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioCargaSobreVerteCaudalMaximo());

            if (txtSsecundarioCargaSuperficialAplicadaM3M2D == null) {
                txtSsecundarioCargaSuperficialAplicadaM3M2D = new InputText();
            }

            txtSsecundarioCargaSuperficialAplicadaM3M2D.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioCargaSuperficialAplicadaM3M2D());

            if (txtSsecundarioCaudalPorUnidad == null) {
                txtSsecundarioCaudalPorUnidad = new InputText();
            }

            txtSsecundarioCaudalPorUnidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioCaudalPorUnidad());

            if (txtSsecundarioColiformesFecalesUfc100Ml == null) {
                txtSsecundarioColiformesFecalesUfc100Ml = new InputText();
            }

            txtSsecundarioColiformesFecalesUfc100Ml.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioColiformesFecalesUfc100Ml());

            if (txtSsecundarioDbo5EfluenteMgL == null) {
                txtSsecundarioDbo5EfluenteMgL = new InputText();
            }

            txtSsecundarioDbo5EfluenteMgL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioDbo5EfluenteMgL());

            if (txtSsecundarioDiametroM == null) {
                txtSsecundarioDiametroM = new InputText();
            }

            txtSsecundarioDiametroM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioDiametroM());

            if (txtSsecundarioDimensionamientoAlturaUtil == null) {
                txtSsecundarioDimensionamientoAlturaUtil = new InputText();
            }

            txtSsecundarioDimensionamientoAlturaUtil.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioDimensionamientoAlturaUtil());

            if (txtSsecundarioDqoEfluenteMgL == null) {
                txtSsecundarioDqoEfluenteMgL = new InputText();
            }

            txtSsecundarioDqoEfluenteMgL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioDqoEfluenteMgL());

            if (txtSsecundarioEColiUfc100Ml == null) {
                txtSsecundarioEColiUfc100Ml = new InputText();
            }

            txtSsecundarioEColiUfc100Ml.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioEColiUfc100Ml());

            if (txtSsecundarioEspesorDeMurosM == null) {
                txtSsecundarioEspesorDeMurosM = new InputText();
            }

            txtSsecundarioEspesorDeMurosM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioEspesorDeMurosM());

            if (txtSsecundarioEspesorLosaM == null) {
                txtSsecundarioEspesorLosaM = new InputText();
            }

            txtSsecundarioEspesorLosaM.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioEspesorLosaM());

            if (txtSsecundarioHuevosDeHelmintosHuevosL == null) {
                txtSsecundarioHuevosDeHelmintosHuevosL = new InputText();
            }

            txtSsecundarioHuevosDeHelmintosHuevosL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioHuevosDeHelmintosHuevosL());

            if (txtSsecundarioL1M == null) {
                txtSsecundarioL1M = new InputText();
            }

            txtSsecundarioL1M.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioL1M());

            if (txtSsecundarioNitrogenoTotalMgL == null) {
                txtSsecundarioNitrogenoTotalMgL = new InputText();
            }

            txtSsecundarioNitrogenoTotalMgL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioNitrogenoTotalMgL());

            if (txtSsecundarioNumeroDeUnidades == null) {
                txtSsecundarioNumeroDeUnidades = new InputText();
            }

            txtSsecundarioNumeroDeUnidades.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioNumeroDeUnidades());

            if (txtSsecundarioRemdbo5 == null) {
                txtSsecundarioRemdbo5 = new InputText();
            }

            txtSsecundarioRemdbo5.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemdbo5());

            if (txtSsecundarioRemdqo == null) {
                txtSsecundarioRemdqo = new InputText();
            }

            txtSsecundarioRemdqo.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemdqo());

            if (txtSsecundarioRemocioncoliformesFecales == null) {
                txtSsecundarioRemocioncoliformesFecales = new InputText();
            }

            txtSsecundarioRemocioncoliformesFecales.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemocioncoliformesFecales());

            if (txtSsecundarioRemocionecoli == null) {
                txtSsecundarioRemocionecoli = new InputText();
            }

            txtSsecundarioRemocionecoli.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemocionecoli());

            if (txtSsecundarioRemocionhuevosDeHelmintos == null) {
                txtSsecundarioRemocionhuevosDeHelmintos = new InputText();
            }

            txtSsecundarioRemocionhuevosDeHelmintos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemocionhuevosDeHelmintos());

            if (txtSsecundarioRemocionnitrogenoTotal == null) {
                txtSsecundarioRemocionnitrogenoTotal = new InputText();
            }

            txtSsecundarioRemocionnitrogenoTotal.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemocionnitrogenoTotal());

            if (txtSsecundarioRemsst == null) {
                txtSsecundarioRemsst = new InputText();
            }

            txtSsecundarioRemsst.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemsst());

            if (txtSsecundarioRemsulfatos == null) {
                txtSsecundarioRemsulfatos = new InputText();
            }

            txtSsecundarioRemsulfatos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioRemsulfatos());

            if (txtSsecundarioSeccion == null) {
                txtSsecundarioSeccion = new InputText();
            }

            txtSsecundarioSeccion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioSeccion());

            if (txtSsecundarioSstEfluenteMgL == null) {
                txtSsecundarioSstEfluenteMgL = new InputText();
            }

            txtSsecundarioSstEfluenteMgL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioSstEfluenteMgL());

            if (txtSsecundarioSulfatosEfluenteMgL == null) {
                txtSsecundarioSulfatosEfluenteMgL = new InputText();
            }

            txtSsecundarioSulfatosEfluenteMgL.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioSulfatosEfluenteMgL());

            if (txtSsecundarioTiempoDeReteHidraCaudalMaximo == null) {
                txtSsecundarioTiempoDeReteHidraCaudalMaximo = new InputText();
            }

            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioTiempoDeReteHidraCaudalMaximo());

            if (txtSsecundarioTiempoDeRetencion == null) {
                txtSsecundarioTiempoDeRetencion = new InputText();
            }

            txtSsecundarioTiempoDeRetencion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioTiempoDeRetencion());

            if (txtSsecundarioTiempoDeRetencionMinimoHoras == null) {
                txtSsecundarioTiempoDeRetencionMinimoHoras = new InputText();
            }

            txtSsecundarioTiempoDeRetencionMinimoHoras.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioTiempoDeRetencionMinimoHoras());

            if (txtSsecundarioVolumen == null) {
                txtSsecundarioVolumen = new InputText();
            }

            txtSsecundarioVolumen.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSsecundarioVolumen());

            if (txtSubtotalCostoOcv == null) {
                txtSubtotalCostoOcv = new InputText();
            }

            txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcv());

            if (txtSubtotalCostoOcvAdministracion == null) {
                txtSubtotalCostoOcvAdministracion = new InputText();
            }

            txtSubtotalCostoOcvAdministracion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcvAdministracion());

            if (txtSubtotalCostoOcvImprevistos == null) {
                txtSubtotalCostoOcvImprevistos = new InputText();
            }

            txtSubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcvImprevistos());

            if (txtSubtotalCostoOcvIvaEquipos == null) {
                txtSubtotalCostoOcvIvaEquipos = new InputText();
            }

            txtSubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcvIvaEquipos());

            if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
                txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
            }

            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcvIvaSobreUtilidad());

            if (txtSubtotalCostoOcvUtilidad == null) {
                txtSubtotalCostoOcvUtilidad = new InputText();
            }

            txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalCostoOcvUtilidad());

            if (txtSubtotalRecursos == null) {
                txtSubtotalRecursos = new InputText();
            }

            txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getSubtotalRecursos());

            if (txtTipoTecnologia == null) {
                txtTipoTecnologia = new InputText();
            }

            txtTipoTecnologia.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getTipoTecnologia());

            if (txtTotalCostoOcvPrimerAnio == null) {
                txtTotalCostoOcvPrimerAnio = new InputText();
            }

            txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getTotalCostoOcvPrimerAnio());

            if (txtTotalCostoOcvPrimerProyectado == null) {
                txtTotalCostoOcvPrimerProyectado = new InputText();
            }

            txtTotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getTotalCostoOcvPrimerProyectado());

            if (txtUsuarioDigitacion == null) {
                txtUsuarioDigitacion = new InputText();
            }

            txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getUsuarioDigitacion());

            if (txtTecnologiaTratamientoAguaId == null) {
                txtTecnologiaTratamientoAguaId = new InputText();
            }

            txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getTecnologiaTratamientoAguaId());

            if (txtFechaCreacion == null) {
                txtFechaCreacion = new Calendar();
            }

            txtFechaCreacion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFechaCreacion());

            if (txtFechaModificacion == null) {
                txtFechaModificacion = new Calendar();
            }

            txtFechaModificacion.setValue(tecnologiaTratamientoAguaSediSecundarioDTO.getFechaModificacion());

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaSediSecundario = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaSediSecundario = null;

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

        if (txtSsecundarioAlturaDeExcavacionM != null) {
            txtSsecundarioAlturaDeExcavacionM.setValue(null);
            txtSsecundarioAlturaDeExcavacionM.setDisabled(true);
        }

        if (txtSsecundarioAlturaM != null) {
            txtSsecundarioAlturaM.setValue(null);
            txtSsecundarioAlturaM.setDisabled(true);
        }

        if (txtSsecundarioAlturaTotalM != null) {
            txtSsecundarioAlturaTotalM.setValue(null);
            txtSsecundarioAlturaTotalM.setDisabled(true);
        }

        if (txtSsecundarioAlturaUtil != null) {
            txtSsecundarioAlturaUtil.setValue(null);
            txtSsecundarioAlturaUtil.setDisabled(true);
        }

        if (txtSsecundarioAreaUnidad != null) {
            txtSsecundarioAreaUnidad.setValue(null);
            txtSsecundarioAreaUnidad.setDisabled(true);
        }

        if (txtSsecundarioCargaAplicadaParaCaudalMaximo != null) {
            txtSsecundarioCargaAplicadaParaCaudalMaximo.setValue(null);
            txtSsecundarioCargaAplicadaParaCaudalMaximo.setDisabled(true);
        }

        if (txtSsecundarioCargaSobreElVertederoM3MDia != null) {
            txtSsecundarioCargaSobreElVertederoM3MDia.setValue(null);
            txtSsecundarioCargaSobreElVertederoM3MDia.setDisabled(true);
        }

        if (txtSsecundarioCargaSobreVerteCaudalMaximo != null) {
            txtSsecundarioCargaSobreVerteCaudalMaximo.setValue(null);
            txtSsecundarioCargaSobreVerteCaudalMaximo.setDisabled(true);
        }

        if (txtSsecundarioCargaSuperficialAplicadaM3M2D != null) {
            txtSsecundarioCargaSuperficialAplicadaM3M2D.setValue(null);
            txtSsecundarioCargaSuperficialAplicadaM3M2D.setDisabled(true);
        }

        if (txtSsecundarioCaudalPorUnidad != null) {
            txtSsecundarioCaudalPorUnidad.setValue(null);
            txtSsecundarioCaudalPorUnidad.setDisabled(true);
        }

        if (txtSsecundarioColiformesFecalesUfc100Ml != null) {
            txtSsecundarioColiformesFecalesUfc100Ml.setValue(null);
            txtSsecundarioColiformesFecalesUfc100Ml.setDisabled(true);
        }

        if (txtSsecundarioDbo5EfluenteMgL != null) {
            txtSsecundarioDbo5EfluenteMgL.setValue(null);
            txtSsecundarioDbo5EfluenteMgL.setDisabled(true);
        }

        if (txtSsecundarioDiametroM != null) {
            txtSsecundarioDiametroM.setValue(null);
            txtSsecundarioDiametroM.setDisabled(true);
        }

        if (txtSsecundarioDimensionamientoAlturaUtil != null) {
            txtSsecundarioDimensionamientoAlturaUtil.setValue(null);
            txtSsecundarioDimensionamientoAlturaUtil.setDisabled(true);
        }

        if (txtSsecundarioDqoEfluenteMgL != null) {
            txtSsecundarioDqoEfluenteMgL.setValue(null);
            txtSsecundarioDqoEfluenteMgL.setDisabled(true);
        }

        if (txtSsecundarioEColiUfc100Ml != null) {
            txtSsecundarioEColiUfc100Ml.setValue(null);
            txtSsecundarioEColiUfc100Ml.setDisabled(true);
        }

        if (txtSsecundarioEspesorDeMurosM != null) {
            txtSsecundarioEspesorDeMurosM.setValue(null);
            txtSsecundarioEspesorDeMurosM.setDisabled(true);
        }

        if (txtSsecundarioEspesorLosaM != null) {
            txtSsecundarioEspesorLosaM.setValue(null);
            txtSsecundarioEspesorLosaM.setDisabled(true);
        }

        if (txtSsecundarioHuevosDeHelmintosHuevosL != null) {
            txtSsecundarioHuevosDeHelmintosHuevosL.setValue(null);
            txtSsecundarioHuevosDeHelmintosHuevosL.setDisabled(true);
        }

        if (txtSsecundarioL1M != null) {
            txtSsecundarioL1M.setValue(null);
            txtSsecundarioL1M.setDisabled(true);
        }

        if (txtSsecundarioNitrogenoTotalMgL != null) {
            txtSsecundarioNitrogenoTotalMgL.setValue(null);
            txtSsecundarioNitrogenoTotalMgL.setDisabled(true);
        }

        if (txtSsecundarioNumeroDeUnidades != null) {
            txtSsecundarioNumeroDeUnidades.setValue(null);
            txtSsecundarioNumeroDeUnidades.setDisabled(true);
        }

        if (txtSsecundarioRemdbo5 != null) {
            txtSsecundarioRemdbo5.setValue(null);
            txtSsecundarioRemdbo5.setDisabled(true);
        }

        if (txtSsecundarioRemdqo != null) {
            txtSsecundarioRemdqo.setValue(null);
            txtSsecundarioRemdqo.setDisabled(true);
        }

        if (txtSsecundarioRemocioncoliformesFecales != null) {
            txtSsecundarioRemocioncoliformesFecales.setValue(null);
            txtSsecundarioRemocioncoliformesFecales.setDisabled(true);
        }

        if (txtSsecundarioRemocionecoli != null) {
            txtSsecundarioRemocionecoli.setValue(null);
            txtSsecundarioRemocionecoli.setDisabled(true);
        }

        if (txtSsecundarioRemocionhuevosDeHelmintos != null) {
            txtSsecundarioRemocionhuevosDeHelmintos.setValue(null);
            txtSsecundarioRemocionhuevosDeHelmintos.setDisabled(true);
        }

        if (txtSsecundarioRemocionnitrogenoTotal != null) {
            txtSsecundarioRemocionnitrogenoTotal.setValue(null);
            txtSsecundarioRemocionnitrogenoTotal.setDisabled(true);
        }

        if (txtSsecundarioRemsst != null) {
            txtSsecundarioRemsst.setValue(null);
            txtSsecundarioRemsst.setDisabled(true);
        }

        if (txtSsecundarioRemsulfatos != null) {
            txtSsecundarioRemsulfatos.setValue(null);
            txtSsecundarioRemsulfatos.setDisabled(true);
        }

        if (txtSsecundarioSeccion != null) {
            txtSsecundarioSeccion.setValue(null);
            txtSsecundarioSeccion.setDisabled(true);
        }

        if (txtSsecundarioSstEfluenteMgL != null) {
            txtSsecundarioSstEfluenteMgL.setValue(null);
            txtSsecundarioSstEfluenteMgL.setDisabled(true);
        }

        if (txtSsecundarioSulfatosEfluenteMgL != null) {
            txtSsecundarioSulfatosEfluenteMgL.setValue(null);
            txtSsecundarioSulfatosEfluenteMgL.setDisabled(true);
        }

        if (txtSsecundarioTiempoDeReteHidraCaudalMaximo != null) {
            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setValue(null);
            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setDisabled(true);
        }

        if (txtSsecundarioTiempoDeRetencion != null) {
            txtSsecundarioTiempoDeRetencion.setValue(null);
            txtSsecundarioTiempoDeRetencion.setDisabled(true);
        }

        if (txtSsecundarioTiempoDeRetencionMinimoHoras != null) {
            txtSsecundarioTiempoDeRetencionMinimoHoras.setValue(null);
            txtSsecundarioTiempoDeRetencionMinimoHoras.setDisabled(true);
        }

        if (txtSsecundarioVolumen != null) {
            txtSsecundarioVolumen.setValue(null);
            txtSsecundarioVolumen.setDisabled(true);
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
                ? businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId)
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
            txtPorcenAdministracion.setDisabled(false);
            txtPorcenImprevistos.setDisabled(false);
            txtPorcenIvaSobreUtilidad.setDisabled(false);
            txtPorcenUtilidad.setDisabled(false);
            txtSsecundarioAlturaDeExcavacionM.setDisabled(false);
            txtSsecundarioAlturaM.setDisabled(false);
            txtSsecundarioAlturaTotalM.setDisabled(false);
            txtSsecundarioAlturaUtil.setDisabled(false);
            txtSsecundarioAreaUnidad.setDisabled(false);
            txtSsecundarioCargaAplicadaParaCaudalMaximo.setDisabled(false);
            txtSsecundarioCargaSobreElVertederoM3MDia.setDisabled(false);
            txtSsecundarioCargaSobreVerteCaudalMaximo.setDisabled(false);
            txtSsecundarioCargaSuperficialAplicadaM3M2D.setDisabled(false);
            txtSsecundarioCaudalPorUnidad.setDisabled(false);
            txtSsecundarioColiformesFecalesUfc100Ml.setDisabled(false);
            txtSsecundarioDbo5EfluenteMgL.setDisabled(false);
            txtSsecundarioDiametroM.setDisabled(false);
            txtSsecundarioDimensionamientoAlturaUtil.setDisabled(false);
            txtSsecundarioDqoEfluenteMgL.setDisabled(false);
            txtSsecundarioEColiUfc100Ml.setDisabled(false);
            txtSsecundarioEspesorDeMurosM.setDisabled(false);
            txtSsecundarioEspesorLosaM.setDisabled(false);
            txtSsecundarioHuevosDeHelmintosHuevosL.setDisabled(false);
            txtSsecundarioL1M.setDisabled(false);
            txtSsecundarioNitrogenoTotalMgL.setDisabled(false);
            txtSsecundarioNumeroDeUnidades.setDisabled(false);
            txtSsecundarioRemdbo5.setDisabled(false);
            txtSsecundarioRemdqo.setDisabled(false);
            txtSsecundarioRemocioncoliformesFecales.setDisabled(false);
            txtSsecundarioRemocionecoli.setDisabled(false);
            txtSsecundarioRemocionhuevosDeHelmintos.setDisabled(false);
            txtSsecundarioRemocionnitrogenoTotal.setDisabled(false);
            txtSsecundarioRemsst.setDisabled(false);
            txtSsecundarioRemsulfatos.setDisabled(false);
            txtSsecundarioSeccion.setDisabled(false);
            txtSsecundarioSstEfluenteMgL.setDisabled(false);
            txtSsecundarioSulfatosEfluenteMgL.setDisabled(false);
            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setDisabled(false);
            txtSsecundarioTiempoDeRetencion.setDisabled(false);
            txtSsecundarioTiempoDeRetencionMinimoHoras.setDisabled(false);
            txtSsecundarioVolumen.setDisabled(false);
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
            txtPorcenAdministracion.setValue(entity.getPorcenAdministracion());
            txtPorcenAdministracion.setDisabled(false);
            txtPorcenImprevistos.setValue(entity.getPorcenImprevistos());
            txtPorcenImprevistos.setDisabled(false);
            txtPorcenIvaSobreUtilidad.setValue(entity.getPorcenIvaSobreUtilidad());
            txtPorcenIvaSobreUtilidad.setDisabled(false);
            txtPorcenUtilidad.setValue(entity.getPorcenUtilidad());
            txtPorcenUtilidad.setDisabled(false);
            txtSsecundarioAlturaDeExcavacionM.setValue(entity.getSsecundarioAlturaDeExcavacionM());
            txtSsecundarioAlturaDeExcavacionM.setDisabled(false);
            txtSsecundarioAlturaM.setValue(entity.getSsecundarioAlturaM());
            txtSsecundarioAlturaM.setDisabled(false);
            txtSsecundarioAlturaTotalM.setValue(entity.getSsecundarioAlturaTotalM());
            txtSsecundarioAlturaTotalM.setDisabled(false);
            txtSsecundarioAlturaUtil.setValue(entity.getSsecundarioAlturaUtil());
            txtSsecundarioAlturaUtil.setDisabled(false);
            txtSsecundarioAreaUnidad.setValue(entity.getSsecundarioAreaUnidad());
            txtSsecundarioAreaUnidad.setDisabled(false);
            txtSsecundarioCargaAplicadaParaCaudalMaximo.setValue(entity.getSsecundarioCargaAplicadaParaCaudalMaximo());
            txtSsecundarioCargaAplicadaParaCaudalMaximo.setDisabled(false);
            txtSsecundarioCargaSobreElVertederoM3MDia.setValue(entity.getSsecundarioCargaSobreElVertederoM3MDia());
            txtSsecundarioCargaSobreElVertederoM3MDia.setDisabled(false);
            txtSsecundarioCargaSobreVerteCaudalMaximo.setValue(entity.getSsecundarioCargaSobreVerteCaudalMaximo());
            txtSsecundarioCargaSobreVerteCaudalMaximo.setDisabled(false);
            txtSsecundarioCargaSuperficialAplicadaM3M2D.setValue(entity.getSsecundarioCargaSuperficialAplicadaM3M2D());
            txtSsecundarioCargaSuperficialAplicadaM3M2D.setDisabled(false);
            txtSsecundarioCaudalPorUnidad.setValue(entity.getSsecundarioCaudalPorUnidad());
            txtSsecundarioCaudalPorUnidad.setDisabled(false);
            txtSsecundarioColiformesFecalesUfc100Ml.setValue(entity.getSsecundarioColiformesFecalesUfc100Ml());
            txtSsecundarioColiformesFecalesUfc100Ml.setDisabled(false);
            txtSsecundarioDbo5EfluenteMgL.setValue(entity.getSsecundarioDbo5EfluenteMgL());
            txtSsecundarioDbo5EfluenteMgL.setDisabled(false);
            txtSsecundarioDiametroM.setValue(entity.getSsecundarioDiametroM());
            txtSsecundarioDiametroM.setDisabled(false);
            txtSsecundarioDimensionamientoAlturaUtil.setValue(entity.getSsecundarioDimensionamientoAlturaUtil());
            txtSsecundarioDimensionamientoAlturaUtil.setDisabled(false);
            txtSsecundarioDqoEfluenteMgL.setValue(entity.getSsecundarioDqoEfluenteMgL());
            txtSsecundarioDqoEfluenteMgL.setDisabled(false);
            txtSsecundarioEColiUfc100Ml.setValue(entity.getSsecundarioEColiUfc100Ml());
            txtSsecundarioEColiUfc100Ml.setDisabled(false);
            txtSsecundarioEspesorDeMurosM.setValue(entity.getSsecundarioEspesorDeMurosM());
            txtSsecundarioEspesorDeMurosM.setDisabled(false);
            txtSsecundarioEspesorLosaM.setValue(entity.getSsecundarioEspesorLosaM());
            txtSsecundarioEspesorLosaM.setDisabled(false);
            txtSsecundarioHuevosDeHelmintosHuevosL.setValue(entity.getSsecundarioHuevosDeHelmintosHuevosL());
            txtSsecundarioHuevosDeHelmintosHuevosL.setDisabled(false);
            txtSsecundarioL1M.setValue(entity.getSsecundarioL1M());
            txtSsecundarioL1M.setDisabled(false);
            txtSsecundarioNitrogenoTotalMgL.setValue(entity.getSsecundarioNitrogenoTotalMgL());
            txtSsecundarioNitrogenoTotalMgL.setDisabled(false);
            txtSsecundarioNumeroDeUnidades.setValue(entity.getSsecundarioNumeroDeUnidades());
            txtSsecundarioNumeroDeUnidades.setDisabled(false);
            txtSsecundarioRemdbo5.setValue(entity.getSsecundarioRemdbo5());
            txtSsecundarioRemdbo5.setDisabled(false);
            txtSsecundarioRemdqo.setValue(entity.getSsecundarioRemdqo());
            txtSsecundarioRemdqo.setDisabled(false);
            txtSsecundarioRemocioncoliformesFecales.setValue(entity.getSsecundarioRemocioncoliformesFecales());
            txtSsecundarioRemocioncoliformesFecales.setDisabled(false);
            txtSsecundarioRemocionecoli.setValue(entity.getSsecundarioRemocionecoli());
            txtSsecundarioRemocionecoli.setDisabled(false);
            txtSsecundarioRemocionhuevosDeHelmintos.setValue(entity.getSsecundarioRemocionhuevosDeHelmintos());
            txtSsecundarioRemocionhuevosDeHelmintos.setDisabled(false);
            txtSsecundarioRemocionnitrogenoTotal.setValue(entity.getSsecundarioRemocionnitrogenoTotal());
            txtSsecundarioRemocionnitrogenoTotal.setDisabled(false);
            txtSsecundarioRemsst.setValue(entity.getSsecundarioRemsst());
            txtSsecundarioRemsst.setDisabled(false);
            txtSsecundarioRemsulfatos.setValue(entity.getSsecundarioRemsulfatos());
            txtSsecundarioRemsulfatos.setDisabled(false);
            txtSsecundarioSeccion.setValue(entity.getSsecundarioSeccion());
            txtSsecundarioSeccion.setDisabled(false);
            txtSsecundarioSstEfluenteMgL.setValue(entity.getSsecundarioSstEfluenteMgL());
            txtSsecundarioSstEfluenteMgL.setDisabled(false);
            txtSsecundarioSulfatosEfluenteMgL.setValue(entity.getSsecundarioSulfatosEfluenteMgL());
            txtSsecundarioSulfatosEfluenteMgL.setDisabled(false);
            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setValue(entity.getSsecundarioTiempoDeReteHidraCaudalMaximo());
            txtSsecundarioTiempoDeReteHidraCaudalMaximo.setDisabled(false);
            txtSsecundarioTiempoDeRetencion.setValue(entity.getSsecundarioTiempoDeRetencion());
            txtSsecundarioTiempoDeRetencion.setDisabled(false);
            txtSsecundarioTiempoDeRetencionMinimoHoras.setValue(entity.getSsecundarioTiempoDeRetencionMinimoHoras());
            txtSsecundarioTiempoDeRetencionMinimoHoras.setDisabled(false);
            txtSsecundarioVolumen.setValue(entity.getSsecundarioVolumen());
            txtSsecundarioVolumen.setDisabled(false);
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
        selectedTecnologiaTratamientoAguaSediSecundario = (TecnologiaTratamientoAguaSediSecundarioDTO) (evt.getComponent()
                                                                                                           .getAttributes()
                                                                                                           .get("selectedTecnologiaTratamientoAguaSediSecundario"));
        txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getAlternativaStaId());
        txtAlternativaStaId.setDisabled(false);
        txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcColiformesFecalesPercapitaUfchabdia());
        txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
        txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcDbo5PercapitaKghabdia());
        txtApdcDbo5PercapitaKghabdia.setDisabled(false);
        txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcDqoPercapitaKghabdia());
        txtApdcDqoPercapitaKghabdia.setDisabled(false);
        txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcEcoliPercapitaUfchabdia());
        txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
        txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcHuevosHelmintosPercapitaHuevosl());
        txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
        txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcNitrogenoTotalPercapitaKghabdia());
        txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
        txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcSstPercapitaKghabdia());
        txtApdcSstPercapitaKghabdia.setDisabled(false);
        txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getApdcSulfatosPercapitaKghabdia());
        txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
        txtCalculoAreaFinal.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCalculoAreaFinal());
        txtCalculoAreaFinal.setDisabled(false);
        txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCaudalMaximoDiario());
        txtCaudalMaximoDiario.setDisabled(false);
        txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCaudalMaximoHorario());
        txtCaudalMaximoHorario.setDisabled(false);
        txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCaudalMaximoMensual());
        txtCaudalMaximoMensual.setDisabled(false);
        txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCcddDbo5AfluenteKgdia());
        txtCcddDbo5AfluenteKgdia.setDisabled(false);
        txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCcddDqoAfluenteKgdia());
        txtCcddDqoAfluenteKgdia.setDisabled(false);
        txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCcddSstAfluenteKgdia());
        txtCcddSstAfluenteKgdia.setDisabled(false);
        txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCcddTaTemperaturaAmbienteoc());
        txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
        txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCcddTitemperaturaAfluenteoc());
        txtCcddTitemperaturaAfluenteoc.setDisabled(false);
        txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaColiformesFecalesUfc100ml());
        txtCdaColiformesFecalesUfc100ml.setDisabled(false);
        txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaDbomgl());
        txtCdaDbomgl.setDisabled(false);
        txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaDqomlg());
        txtCdaDqomlg.setDisabled(false);
        txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaEcoliUfc100Ml());
        txtCdaEcoliUfc100Ml.setDisabled(false);
        txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaHuevosDeHelmintosHuevoslitro());
        txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
        txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaNitrogenoTotalmgl());
        txtCdaNitrogenoTotalmgl.setDisabled(false);
        txtCdaPh.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaPh());
        txtCdaPh.setDisabled(false);
        txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaSstmgl());
        txtCdaSstmgl.setDisabled(false);
        txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaSulfatosmgl());
        txtCdaSulfatosmgl.setDisabled(false);
        txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCdaTemperatura());
        txtCdaTemperatura.setDisabled(false);
        txtCompania.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getCompania());
        txtCompania.setDisabled(false);
        txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdAniocenso());
        txtDdAniocenso.setDisabled(false);
        txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdAreaComercial());
        txtDdAreaComercial.setDisabled(false);
        txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdAreaIndustrial());
        txtDdAreaIndustrial.setDisabled(false);
        txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdAreaInfiltracionHas());
        txtDdAreaInfiltracionHas.setDisabled(false);
        txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdAreaInstitucionales());
        txtDdAreaInstitucionales.setDisabled(false);
        txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalDeAguasResidualesComerciales());
        txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
        txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalDeAguasResidualesDomesticas());
        txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
        txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalDeAguasResidualesIndustriales());
        txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
        txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalDeAguasResidualesInstitucionales());
        txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalDeInfiltracionLs());
        txtDdCaudalDeInfiltracionLs.setDisabled(false);
        txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCaudalTotalDeAguasResiduales());
        txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
        txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCenso2018());
        txtDdCenso2018.setDisabled(false);
        txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdCoberturaDeAlcantarillado());
        txtDdCoberturaDeAlcantarillado.setDisabled(false);
        txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdDotacionNeta());
        txtDdDotacionNeta.setDisabled(false);
        txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdFactorDeRetorno());
        txtDdFactorDeRetorno.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdFactorProduccionDeAguasResidualesComerciales());
        txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdFactorProduccionDeAguasResidualesIndustriales());
        txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdFactorProduccionDeAguasResidualesInstitucionales());
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdInfiltracionLshas());
        txtDdInfiltracionLshas.setDisabled(false);
        txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdMunicipio());
        txtDdMunicipio.setDisabled(false);
        txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdNumeroDeHabitantesPorVivienda());
        txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
        txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdNumeroDeUsuarios());
        txtDdNumeroDeUsuarios.setDisabled(false);
        txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdPeriodoDeDisenio());
        txtDdPeriodoDeDisenio.setDisabled(false);
        txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdPlanta());
        txtDdPlanta.setDisabled(false);
        txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdPoblacionActual());
        txtDdPoblacionActual.setDisabled(false);
        txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdPoblacionEsperada());
        txtDdPoblacionEsperada.setDisabled(false);
        txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdQmedioLs());
        txtDdQmedioLs.setDisabled(false);
        txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdTasaGeometrica());
        txtDdTasaGeometrica.setDisabled(false);
        txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcCaudalDeCadaReactor());
        txtDdcCaudalDeCadaReactor.setDisabled(false);
        txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcCaudalDeDiseniols());
        txtDdcCaudalDeDiseniols.setDisabled(false);
        txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcCaudalMaximols());
        txtDdcCaudalMaximols.setDisabled(false);
        txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcCaudalMediols());
        txtDdcCaudalMediols.setDisabled(false);
        txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcDboMgl());
        txtDdcDboMgl.setDisabled(false);
        txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcDqoMgl());
        txtDdcDqoMgl.setDisabled(false);
        txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcNumeroDeUnidades());
        txtDdcNumeroDeUnidades.setDisabled(false);
        txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDdcSstMgl());
        txtDdcSstMgl.setDisabled(false);
        txtDistanciaLinderosParaarea.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getDistanciaLinderosParaarea());
        txtDistanciaLinderosParaarea.setDisabled(false);
        txtEstado.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtFmd.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmd());
        txtFmd.setDisabled(false);
        txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmdCalcu());
        txtFmdCalcu.setDisabled(false);
        txtFmh.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmh());
        txtFmh.setDisabled(false);
        txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmhCalcu());
        txtFmhCalcu.setDisabled(false);
        txtFmm.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmm());
        txtFmm.setDisabled(false);
        txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getFmmCalcu());
        txtFmmCalcu.setDisabled(false);
        txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getPorcenAdministracion());
        txtPorcenAdministracion.setDisabled(false);
        txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getPorcenImprevistos());
        txtPorcenImprevistos.setDisabled(false);
        txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getPorcenIvaSobreUtilidad());
        txtPorcenIvaSobreUtilidad.setDisabled(false);
        txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getPorcenUtilidad());
        txtPorcenUtilidad.setDisabled(false);
        txtSsecundarioAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioAlturaDeExcavacionM());
        txtSsecundarioAlturaDeExcavacionM.setDisabled(false);
        txtSsecundarioAlturaM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioAlturaM());
        txtSsecundarioAlturaM.setDisabled(false);
        txtSsecundarioAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioAlturaTotalM());
        txtSsecundarioAlturaTotalM.setDisabled(false);
        txtSsecundarioAlturaUtil.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioAlturaUtil());
        txtSsecundarioAlturaUtil.setDisabled(false);
        txtSsecundarioAreaUnidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioAreaUnidad());
        txtSsecundarioAreaUnidad.setDisabled(false);
        txtSsecundarioCargaAplicadaParaCaudalMaximo.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioCargaAplicadaParaCaudalMaximo());
        txtSsecundarioCargaAplicadaParaCaudalMaximo.setDisabled(false);
        txtSsecundarioCargaSobreElVertederoM3MDia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioCargaSobreElVertederoM3MDia());
        txtSsecundarioCargaSobreElVertederoM3MDia.setDisabled(false);
        txtSsecundarioCargaSobreVerteCaudalMaximo.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioCargaSobreVerteCaudalMaximo());
        txtSsecundarioCargaSobreVerteCaudalMaximo.setDisabled(false);
        txtSsecundarioCargaSuperficialAplicadaM3M2D.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioCargaSuperficialAplicadaM3M2D());
        txtSsecundarioCargaSuperficialAplicadaM3M2D.setDisabled(false);
        txtSsecundarioCaudalPorUnidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioCaudalPorUnidad());
        txtSsecundarioCaudalPorUnidad.setDisabled(false);
        txtSsecundarioColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioColiformesFecalesUfc100Ml());
        txtSsecundarioColiformesFecalesUfc100Ml.setDisabled(false);
        txtSsecundarioDbo5EfluenteMgL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioDbo5EfluenteMgL());
        txtSsecundarioDbo5EfluenteMgL.setDisabled(false);
        txtSsecundarioDiametroM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioDiametroM());
        txtSsecundarioDiametroM.setDisabled(false);
        txtSsecundarioDimensionamientoAlturaUtil.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioDimensionamientoAlturaUtil());
        txtSsecundarioDimensionamientoAlturaUtil.setDisabled(false);
        txtSsecundarioDqoEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioDqoEfluenteMgL());
        txtSsecundarioDqoEfluenteMgL.setDisabled(false);
        txtSsecundarioEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioEColiUfc100Ml());
        txtSsecundarioEColiUfc100Ml.setDisabled(false);
        txtSsecundarioEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioEspesorDeMurosM());
        txtSsecundarioEspesorDeMurosM.setDisabled(false);
        txtSsecundarioEspesorLosaM.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioEspesorLosaM());
        txtSsecundarioEspesorLosaM.setDisabled(false);
        txtSsecundarioHuevosDeHelmintosHuevosL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioHuevosDeHelmintosHuevosL());
        txtSsecundarioHuevosDeHelmintosHuevosL.setDisabled(false);
        txtSsecundarioL1M.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioL1M());
        txtSsecundarioL1M.setDisabled(false);
        txtSsecundarioNitrogenoTotalMgL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioNitrogenoTotalMgL());
        txtSsecundarioNitrogenoTotalMgL.setDisabled(false);
        txtSsecundarioNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioNumeroDeUnidades());
        txtSsecundarioNumeroDeUnidades.setDisabled(false);
        txtSsecundarioRemdbo5.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemdbo5());
        txtSsecundarioRemdbo5.setDisabled(false);
        txtSsecundarioRemdqo.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemdqo());
        txtSsecundarioRemdqo.setDisabled(false);
        txtSsecundarioRemocioncoliformesFecales.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemocioncoliformesFecales());
        txtSsecundarioRemocioncoliformesFecales.setDisabled(false);
        txtSsecundarioRemocionecoli.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemocionecoli());
        txtSsecundarioRemocionecoli.setDisabled(false);
        txtSsecundarioRemocionhuevosDeHelmintos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemocionhuevosDeHelmintos());
        txtSsecundarioRemocionhuevosDeHelmintos.setDisabled(false);
        txtSsecundarioRemocionnitrogenoTotal.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemocionnitrogenoTotal());
        txtSsecundarioRemocionnitrogenoTotal.setDisabled(false);
        txtSsecundarioRemsst.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemsst());
        txtSsecundarioRemsst.setDisabled(false);
        txtSsecundarioRemsulfatos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioRemsulfatos());
        txtSsecundarioRemsulfatos.setDisabled(false);
        txtSsecundarioSeccion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioSeccion());
        txtSsecundarioSeccion.setDisabled(false);
        txtSsecundarioSstEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioSstEfluenteMgL());
        txtSsecundarioSstEfluenteMgL.setDisabled(false);
        txtSsecundarioSulfatosEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioSulfatosEfluenteMgL());
        txtSsecundarioSulfatosEfluenteMgL.setDisabled(false);
        txtSsecundarioTiempoDeReteHidraCaudalMaximo.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioTiempoDeReteHidraCaudalMaximo());
        txtSsecundarioTiempoDeReteHidraCaudalMaximo.setDisabled(false);
        txtSsecundarioTiempoDeRetencion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioTiempoDeRetencion());
        txtSsecundarioTiempoDeRetencion.setDisabled(false);
        txtSsecundarioTiempoDeRetencionMinimoHoras.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioTiempoDeRetencionMinimoHoras());
        txtSsecundarioTiempoDeRetencionMinimoHoras.setDisabled(false);
        txtSsecundarioVolumen.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSsecundarioVolumen());
        txtSsecundarioVolumen.setDisabled(false);
        txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcv());
        txtSubtotalCostoOcv.setDisabled(false);
        txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcvAdministracion());
        txtSubtotalCostoOcvAdministracion.setDisabled(false);
        txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcvImprevistos());
        txtSubtotalCostoOcvImprevistos.setDisabled(false);
        txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcvIvaEquipos());
        txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
        txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcvIvaSobreUtilidad());
        txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
        txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalCostoOcvUtilidad());
        txtSubtotalCostoOcvUtilidad.setDisabled(false);
        txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getSubtotalRecursos());
        txtSubtotalRecursos.setDisabled(false);
        txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getTipoTecnologia());
        txtTipoTecnologia.setDisabled(false);
        txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getTotalCostoOcvPrimerAnio());
        txtTotalCostoOcvPrimerAnio.setDisabled(false);
        txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getTotalCostoOcvPrimerProyectado());
        txtTotalCostoOcvPrimerProyectado.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaSediSecundario.getTecnologiaTratamientoAguaId());
        txtTecnologiaTratamientoAguaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaSediSecundario == null) &&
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
            entity = new TecnologiaTratamientoAguaSediSecundario();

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
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    txtPorcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    txtPorcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtPorcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
            entity.setSsecundarioAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaDeExcavacionM));
            entity.setSsecundarioAlturaM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaM));
            entity.setSsecundarioAlturaTotalM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaTotalM));
            entity.setSsecundarioAlturaUtil(FacesUtils.checkDouble(
                    txtSsecundarioAlturaUtil));
            entity.setSsecundarioAreaUnidad(FacesUtils.checkDouble(
                    txtSsecundarioAreaUnidad));
            entity.setSsecundarioCargaAplicadaParaCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioCargaAplicadaParaCaudalMaximo));
            entity.setSsecundarioCargaSobreElVertederoM3MDia(FacesUtils.checkDouble(
                    txtSsecundarioCargaSobreElVertederoM3MDia));
            entity.setSsecundarioCargaSobreVerteCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioCargaSobreVerteCaudalMaximo));
            entity.setSsecundarioCargaSuperficialAplicadaM3M2D(FacesUtils.checkDouble(
                    txtSsecundarioCargaSuperficialAplicadaM3M2D));
            entity.setSsecundarioCaudalPorUnidad(FacesUtils.checkDouble(
                    txtSsecundarioCaudalPorUnidad));
            entity.setSsecundarioColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtSsecundarioColiformesFecalesUfc100Ml));
            entity.setSsecundarioDbo5EfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioDbo5EfluenteMgL));
            entity.setSsecundarioDiametroM(FacesUtils.checkDouble(
                    txtSsecundarioDiametroM));
            entity.setSsecundarioDimensionamientoAlturaUtil(FacesUtils.checkDouble(
                    txtSsecundarioDimensionamientoAlturaUtil));
            entity.setSsecundarioDqoEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioDqoEfluenteMgL));
            entity.setSsecundarioEColiUfc100Ml(FacesUtils.checkDouble(
                    txtSsecundarioEColiUfc100Ml));
            entity.setSsecundarioEspesorDeMurosM(FacesUtils.checkDouble(
                    txtSsecundarioEspesorDeMurosM));
            entity.setSsecundarioEspesorLosaM(FacesUtils.checkDouble(
                    txtSsecundarioEspesorLosaM));
            entity.setSsecundarioHuevosDeHelmintosHuevosL(FacesUtils.checkDouble(
                    txtSsecundarioHuevosDeHelmintosHuevosL));
            entity.setSsecundarioL1M(FacesUtils.checkDouble(txtSsecundarioL1M));
            entity.setSsecundarioNitrogenoTotalMgL(FacesUtils.checkDouble(
                    txtSsecundarioNitrogenoTotalMgL));
            entity.setSsecundarioNumeroDeUnidades(FacesUtils.checkDouble(
                    txtSsecundarioNumeroDeUnidades));
            entity.setSsecundarioRemdbo5(FacesUtils.checkDouble(
                    txtSsecundarioRemdbo5));
            entity.setSsecundarioRemdqo(FacesUtils.checkDouble(
                    txtSsecundarioRemdqo));
            entity.setSsecundarioRemocioncoliformesFecales(FacesUtils.checkDouble(
                    txtSsecundarioRemocioncoliformesFecales));
            entity.setSsecundarioRemocionecoli(FacesUtils.checkDouble(
                    txtSsecundarioRemocionecoli));
            entity.setSsecundarioRemocionhuevosDeHelmintos(FacesUtils.checkDouble(
                    txtSsecundarioRemocionhuevosDeHelmintos));
            entity.setSsecundarioRemocionnitrogenoTotal(FacesUtils.checkDouble(
                    txtSsecundarioRemocionnitrogenoTotal));
            entity.setSsecundarioRemsst(FacesUtils.checkDouble(
                    txtSsecundarioRemsst));
            entity.setSsecundarioRemsulfatos(FacesUtils.checkDouble(
                    txtSsecundarioRemsulfatos));
            entity.setSsecundarioSeccion(FacesUtils.checkDouble(
                    txtSsecundarioSeccion));
            entity.setSsecundarioSstEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioSstEfluenteMgL));
            entity.setSsecundarioSulfatosEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioSulfatosEfluenteMgL));
            entity.setSsecundarioTiempoDeReteHidraCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeReteHidraCaudalMaximo));
            entity.setSsecundarioTiempoDeRetencion(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeRetencion));
            entity.setSsecundarioTiempoDeRetencionMinimoHoras(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeRetencionMinimoHoras));
            entity.setSsecundarioVolumen(FacesUtils.checkDouble(
                    txtSsecundarioVolumen));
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
            businessDelegator2View.saveTecnologiaTratamientoAguaSediSecundario(entity);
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
                Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaSediSecundario.getTecnologiaTratamientoAguaId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);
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
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    txtPorcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    txtPorcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    txtPorcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
            entity.setSsecundarioAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaDeExcavacionM));
            entity.setSsecundarioAlturaM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaM));
            entity.setSsecundarioAlturaTotalM(FacesUtils.checkDouble(
                    txtSsecundarioAlturaTotalM));
            entity.setSsecundarioAlturaUtil(FacesUtils.checkDouble(
                    txtSsecundarioAlturaUtil));
            entity.setSsecundarioAreaUnidad(FacesUtils.checkDouble(
                    txtSsecundarioAreaUnidad));
            entity.setSsecundarioCargaAplicadaParaCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioCargaAplicadaParaCaudalMaximo));
            entity.setSsecundarioCargaSobreElVertederoM3MDia(FacesUtils.checkDouble(
                    txtSsecundarioCargaSobreElVertederoM3MDia));
            entity.setSsecundarioCargaSobreVerteCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioCargaSobreVerteCaudalMaximo));
            entity.setSsecundarioCargaSuperficialAplicadaM3M2D(FacesUtils.checkDouble(
                    txtSsecundarioCargaSuperficialAplicadaM3M2D));
            entity.setSsecundarioCaudalPorUnidad(FacesUtils.checkDouble(
                    txtSsecundarioCaudalPorUnidad));
            entity.setSsecundarioColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtSsecundarioColiformesFecalesUfc100Ml));
            entity.setSsecundarioDbo5EfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioDbo5EfluenteMgL));
            entity.setSsecundarioDiametroM(FacesUtils.checkDouble(
                    txtSsecundarioDiametroM));
            entity.setSsecundarioDimensionamientoAlturaUtil(FacesUtils.checkDouble(
                    txtSsecundarioDimensionamientoAlturaUtil));
            entity.setSsecundarioDqoEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioDqoEfluenteMgL));
            entity.setSsecundarioEColiUfc100Ml(FacesUtils.checkDouble(
                    txtSsecundarioEColiUfc100Ml));
            entity.setSsecundarioEspesorDeMurosM(FacesUtils.checkDouble(
                    txtSsecundarioEspesorDeMurosM));
            entity.setSsecundarioEspesorLosaM(FacesUtils.checkDouble(
                    txtSsecundarioEspesorLosaM));
            entity.setSsecundarioHuevosDeHelmintosHuevosL(FacesUtils.checkDouble(
                    txtSsecundarioHuevosDeHelmintosHuevosL));
            entity.setSsecundarioL1M(FacesUtils.checkDouble(txtSsecundarioL1M));
            entity.setSsecundarioNitrogenoTotalMgL(FacesUtils.checkDouble(
                    txtSsecundarioNitrogenoTotalMgL));
            entity.setSsecundarioNumeroDeUnidades(FacesUtils.checkDouble(
                    txtSsecundarioNumeroDeUnidades));
            entity.setSsecundarioRemdbo5(FacesUtils.checkDouble(
                    txtSsecundarioRemdbo5));
            entity.setSsecundarioRemdqo(FacesUtils.checkDouble(
                    txtSsecundarioRemdqo));
            entity.setSsecundarioRemocioncoliformesFecales(FacesUtils.checkDouble(
                    txtSsecundarioRemocioncoliformesFecales));
            entity.setSsecundarioRemocionecoli(FacesUtils.checkDouble(
                    txtSsecundarioRemocionecoli));
            entity.setSsecundarioRemocionhuevosDeHelmintos(FacesUtils.checkDouble(
                    txtSsecundarioRemocionhuevosDeHelmintos));
            entity.setSsecundarioRemocionnitrogenoTotal(FacesUtils.checkDouble(
                    txtSsecundarioRemocionnitrogenoTotal));
            entity.setSsecundarioRemsst(FacesUtils.checkDouble(
                    txtSsecundarioRemsst));
            entity.setSsecundarioRemsulfatos(FacesUtils.checkDouble(
                    txtSsecundarioRemsulfatos));
            entity.setSsecundarioSeccion(FacesUtils.checkDouble(
                    txtSsecundarioSeccion));
            entity.setSsecundarioSstEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioSstEfluenteMgL));
            entity.setSsecundarioSulfatosEfluenteMgL(FacesUtils.checkDouble(
                    txtSsecundarioSulfatosEfluenteMgL));
            entity.setSsecundarioTiempoDeReteHidraCaudalMaximo(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeReteHidraCaudalMaximo));
            entity.setSsecundarioTiempoDeRetencion(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeRetencion));
            entity.setSsecundarioTiempoDeRetencionMinimoHoras(FacesUtils.checkDouble(
                    txtSsecundarioTiempoDeRetencionMinimoHoras));
            entity.setSsecundarioVolumen(FacesUtils.checkDouble(
                    txtSsecundarioVolumen));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaSediSecundario(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaSediSecundario = (TecnologiaTratamientoAguaSediSecundarioDTO) (evt.getComponent()
                                                                                                               .getAttributes()
                                                                                                               .get("selectedTecnologiaTratamientoAguaSediSecundario"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaSediSecundario.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegator2View.deleteTecnologiaTratamientoAguaSediSecundario(entity);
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
            selectedTecnologiaTratamientoAguaSediSecundario = (TecnologiaTratamientoAguaSediSecundarioDTO) (evt.getComponent()
                                                                                                               .getAttributes()
                                                                                                               .get("selectedTecnologiaTratamientoAguaSediSecundario"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaSediSecundario.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaSediSecundario(entity);
            data.remove(selectedTecnologiaTratamientoAguaSediSecundario);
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
        Double porcenAdministracion, Double porcenImprevistos,
        Double porcenIvaSobreUtilidad, Double porcenUtilidad,
        Double ssecundarioAlturaDeExcavacionM, Double ssecundarioAlturaM,
        Double ssecundarioAlturaTotalM, Double ssecundarioAlturaUtil,
        Double ssecundarioAreaUnidad,
        Double ssecundarioCargaAplicadaParaCaudalMaximo,
        Double ssecundarioCargaSobreElVertederoM3MDia,
        Double ssecundarioCargaSobreVerteCaudalMaximo,
        Double ssecundarioCargaSuperficialAplicadaM3M2D,
        Double ssecundarioCaudalPorUnidad,
        Double ssecundarioColiformesFecalesUfc100Ml,
        Double ssecundarioDbo5EfluenteMgL, Double ssecundarioDiametroM,
        Double ssecundarioDimensionamientoAlturaUtil,
        Double ssecundarioDqoEfluenteMgL, Double ssecundarioEColiUfc100Ml,
        Double ssecundarioEspesorDeMurosM, Double ssecundarioEspesorLosaM,
        Double ssecundarioHuevosDeHelmintosHuevosL, Double ssecundarioL1M,
        Double ssecundarioNitrogenoTotalMgL,
        Double ssecundarioNumeroDeUnidades, Double ssecundarioRemdbo5,
        Double ssecundarioRemdqo, Double ssecundarioRemocioncoliformesFecales,
        Double ssecundarioRemocionecoli,
        Double ssecundarioRemocionhuevosDeHelmintos,
        Double ssecundarioRemocionnitrogenoTotal, Double ssecundarioRemsst,
        Double ssecundarioRemsulfatos, Double ssecundarioSeccion,
        Double ssecundarioSstEfluenteMgL,
        Double ssecundarioSulfatosEfluenteMgL,
        Double ssecundarioTiempoDeReteHidraCaudalMaximo,
        Double ssecundarioTiempoDeRetencion,
        Double ssecundarioTiempoDeRetencionMinimoHoras,
        Double ssecundarioVolumen, Double subtotalCostoOcv,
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
            entity.setPorcenAdministracion(FacesUtils.checkDouble(
                    porcenAdministracion));
            entity.setPorcenImprevistos(FacesUtils.checkDouble(
                    porcenImprevistos));
            entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(
                    porcenIvaSobreUtilidad));
            entity.setPorcenUtilidad(FacesUtils.checkDouble(porcenUtilidad));
            entity.setSsecundarioAlturaDeExcavacionM(FacesUtils.checkDouble(
                    ssecundarioAlturaDeExcavacionM));
            entity.setSsecundarioAlturaM(FacesUtils.checkDouble(
                    ssecundarioAlturaM));
            entity.setSsecundarioAlturaTotalM(FacesUtils.checkDouble(
                    ssecundarioAlturaTotalM));
            entity.setSsecundarioAlturaUtil(FacesUtils.checkDouble(
                    ssecundarioAlturaUtil));
            entity.setSsecundarioAreaUnidad(FacesUtils.checkDouble(
                    ssecundarioAreaUnidad));
            entity.setSsecundarioCargaAplicadaParaCaudalMaximo(FacesUtils.checkDouble(
                    ssecundarioCargaAplicadaParaCaudalMaximo));
            entity.setSsecundarioCargaSobreElVertederoM3MDia(FacesUtils.checkDouble(
                    ssecundarioCargaSobreElVertederoM3MDia));
            entity.setSsecundarioCargaSobreVerteCaudalMaximo(FacesUtils.checkDouble(
                    ssecundarioCargaSobreVerteCaudalMaximo));
            entity.setSsecundarioCargaSuperficialAplicadaM3M2D(FacesUtils.checkDouble(
                    ssecundarioCargaSuperficialAplicadaM3M2D));
            entity.setSsecundarioCaudalPorUnidad(FacesUtils.checkDouble(
                    ssecundarioCaudalPorUnidad));
            entity.setSsecundarioColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    ssecundarioColiformesFecalesUfc100Ml));
            entity.setSsecundarioDbo5EfluenteMgL(FacesUtils.checkDouble(
                    ssecundarioDbo5EfluenteMgL));
            entity.setSsecundarioDiametroM(FacesUtils.checkDouble(
                    ssecundarioDiametroM));
            entity.setSsecundarioDimensionamientoAlturaUtil(FacesUtils.checkDouble(
                    ssecundarioDimensionamientoAlturaUtil));
            entity.setSsecundarioDqoEfluenteMgL(FacesUtils.checkDouble(
                    ssecundarioDqoEfluenteMgL));
            entity.setSsecundarioEColiUfc100Ml(FacesUtils.checkDouble(
                    ssecundarioEColiUfc100Ml));
            entity.setSsecundarioEspesorDeMurosM(FacesUtils.checkDouble(
                    ssecundarioEspesorDeMurosM));
            entity.setSsecundarioEspesorLosaM(FacesUtils.checkDouble(
                    ssecundarioEspesorLosaM));
            entity.setSsecundarioHuevosDeHelmintosHuevosL(FacesUtils.checkDouble(
                    ssecundarioHuevosDeHelmintosHuevosL));
            entity.setSsecundarioL1M(FacesUtils.checkDouble(ssecundarioL1M));
            entity.setSsecundarioNitrogenoTotalMgL(FacesUtils.checkDouble(
                    ssecundarioNitrogenoTotalMgL));
            entity.setSsecundarioNumeroDeUnidades(FacesUtils.checkDouble(
                    ssecundarioNumeroDeUnidades));
            entity.setSsecundarioRemdbo5(FacesUtils.checkDouble(
                    ssecundarioRemdbo5));
            entity.setSsecundarioRemdqo(FacesUtils.checkDouble(
                    ssecundarioRemdqo));
            entity.setSsecundarioRemocioncoliformesFecales(FacesUtils.checkDouble(
                    ssecundarioRemocioncoliformesFecales));
            entity.setSsecundarioRemocionecoli(FacesUtils.checkDouble(
                    ssecundarioRemocionecoli));
            entity.setSsecundarioRemocionhuevosDeHelmintos(FacesUtils.checkDouble(
                    ssecundarioRemocionhuevosDeHelmintos));
            entity.setSsecundarioRemocionnitrogenoTotal(FacesUtils.checkDouble(
                    ssecundarioRemocionnitrogenoTotal));
            entity.setSsecundarioRemsst(FacesUtils.checkDouble(
                    ssecundarioRemsst));
            entity.setSsecundarioRemsulfatos(FacesUtils.checkDouble(
                    ssecundarioRemsulfatos));
            entity.setSsecundarioSeccion(FacesUtils.checkDouble(
                    ssecundarioSeccion));
            entity.setSsecundarioSstEfluenteMgL(FacesUtils.checkDouble(
                    ssecundarioSstEfluenteMgL));
            entity.setSsecundarioSulfatosEfluenteMgL(FacesUtils.checkDouble(
                    ssecundarioSulfatosEfluenteMgL));
            entity.setSsecundarioTiempoDeReteHidraCaudalMaximo(FacesUtils.checkDouble(
                    ssecundarioTiempoDeReteHidraCaudalMaximo));
            entity.setSsecundarioTiempoDeRetencion(FacesUtils.checkDouble(
                    ssecundarioTiempoDeRetencion));
            entity.setSsecundarioTiempoDeRetencionMinimoHoras(FacesUtils.checkDouble(
                    ssecundarioTiempoDeRetencionMinimoHoras));
            entity.setSsecundarioVolumen(FacesUtils.checkDouble(
                    ssecundarioVolumen));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaSediSecundario(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaSediSecundarioView").requestRender();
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

    public InputText getTxtSsecundarioAlturaDeExcavacionM() {
        return txtSsecundarioAlturaDeExcavacionM;
    }

    public void setTxtSsecundarioAlturaDeExcavacionM(
        InputText txtSsecundarioAlturaDeExcavacionM) {
        this.txtSsecundarioAlturaDeExcavacionM = txtSsecundarioAlturaDeExcavacionM;
    }

    public InputText getTxtSsecundarioAlturaM() {
        return txtSsecundarioAlturaM;
    }

    public void setTxtSsecundarioAlturaM(InputText txtSsecundarioAlturaM) {
        this.txtSsecundarioAlturaM = txtSsecundarioAlturaM;
    }

    public InputText getTxtSsecundarioAlturaTotalM() {
        return txtSsecundarioAlturaTotalM;
    }

    public void setTxtSsecundarioAlturaTotalM(
        InputText txtSsecundarioAlturaTotalM) {
        this.txtSsecundarioAlturaTotalM = txtSsecundarioAlturaTotalM;
    }

    public InputText getTxtSsecundarioAlturaUtil() {
        return txtSsecundarioAlturaUtil;
    }

    public void setTxtSsecundarioAlturaUtil(InputText txtSsecundarioAlturaUtil) {
        this.txtSsecundarioAlturaUtil = txtSsecundarioAlturaUtil;
    }

    public InputText getTxtSsecundarioAreaUnidad() {
        return txtSsecundarioAreaUnidad;
    }

    public void setTxtSsecundarioAreaUnidad(InputText txtSsecundarioAreaUnidad) {
        this.txtSsecundarioAreaUnidad = txtSsecundarioAreaUnidad;
    }

    public InputText getTxtSsecundarioCargaAplicadaParaCaudalMaximo() {
        return txtSsecundarioCargaAplicadaParaCaudalMaximo;
    }

    public void setTxtSsecundarioCargaAplicadaParaCaudalMaximo(
        InputText txtSsecundarioCargaAplicadaParaCaudalMaximo) {
        this.txtSsecundarioCargaAplicadaParaCaudalMaximo = txtSsecundarioCargaAplicadaParaCaudalMaximo;
    }

    public InputText getTxtSsecundarioCargaSobreElVertederoM3MDia() {
        return txtSsecundarioCargaSobreElVertederoM3MDia;
    }

    public void setTxtSsecundarioCargaSobreElVertederoM3MDia(
        InputText txtSsecundarioCargaSobreElVertederoM3MDia) {
        this.txtSsecundarioCargaSobreElVertederoM3MDia = txtSsecundarioCargaSobreElVertederoM3MDia;
    }

    public InputText getTxtSsecundarioCargaSobreVerteCaudalMaximo() {
        return txtSsecundarioCargaSobreVerteCaudalMaximo;
    }

    public void setTxtSsecundarioCargaSobreVerteCaudalMaximo(
        InputText txtSsecundarioCargaSobreVerteCaudalMaximo) {
        this.txtSsecundarioCargaSobreVerteCaudalMaximo = txtSsecundarioCargaSobreVerteCaudalMaximo;
    }

    public InputText getTxtSsecundarioCargaSuperficialAplicadaM3M2D() {
        return txtSsecundarioCargaSuperficialAplicadaM3M2D;
    }

    public void setTxtSsecundarioCargaSuperficialAplicadaM3M2D(
        InputText txtSsecundarioCargaSuperficialAplicadaM3M2D) {
        this.txtSsecundarioCargaSuperficialAplicadaM3M2D = txtSsecundarioCargaSuperficialAplicadaM3M2D;
    }

    public InputText getTxtSsecundarioCaudalPorUnidad() {
        return txtSsecundarioCaudalPorUnidad;
    }

    public void setTxtSsecundarioCaudalPorUnidad(
        InputText txtSsecundarioCaudalPorUnidad) {
        this.txtSsecundarioCaudalPorUnidad = txtSsecundarioCaudalPorUnidad;
    }

    public InputText getTxtSsecundarioColiformesFecalesUfc100Ml() {
        return txtSsecundarioColiformesFecalesUfc100Ml;
    }

    public void setTxtSsecundarioColiformesFecalesUfc100Ml(
        InputText txtSsecundarioColiformesFecalesUfc100Ml) {
        this.txtSsecundarioColiformesFecalesUfc100Ml = txtSsecundarioColiformesFecalesUfc100Ml;
    }

    public InputText getTxtSsecundarioDbo5EfluenteMgL() {
        return txtSsecundarioDbo5EfluenteMgL;
    }

    public void setTxtSsecundarioDbo5EfluenteMgL(
        InputText txtSsecundarioDbo5EfluenteMgL) {
        this.txtSsecundarioDbo5EfluenteMgL = txtSsecundarioDbo5EfluenteMgL;
    }

    public InputText getTxtSsecundarioDiametroM() {
        return txtSsecundarioDiametroM;
    }

    public void setTxtSsecundarioDiametroM(InputText txtSsecundarioDiametroM) {
        this.txtSsecundarioDiametroM = txtSsecundarioDiametroM;
    }

    public InputText getTxtSsecundarioDimensionamientoAlturaUtil() {
        return txtSsecundarioDimensionamientoAlturaUtil;
    }

    public void setTxtSsecundarioDimensionamientoAlturaUtil(
        InputText txtSsecundarioDimensionamientoAlturaUtil) {
        this.txtSsecundarioDimensionamientoAlturaUtil = txtSsecundarioDimensionamientoAlturaUtil;
    }

    public InputText getTxtSsecundarioDqoEfluenteMgL() {
        return txtSsecundarioDqoEfluenteMgL;
    }

    public void setTxtSsecundarioDqoEfluenteMgL(
        InputText txtSsecundarioDqoEfluenteMgL) {
        this.txtSsecundarioDqoEfluenteMgL = txtSsecundarioDqoEfluenteMgL;
    }

    public InputText getTxtSsecundarioEColiUfc100Ml() {
        return txtSsecundarioEColiUfc100Ml;
    }

    public void setTxtSsecundarioEColiUfc100Ml(
        InputText txtSsecundarioEColiUfc100Ml) {
        this.txtSsecundarioEColiUfc100Ml = txtSsecundarioEColiUfc100Ml;
    }

    public InputText getTxtSsecundarioEspesorDeMurosM() {
        return txtSsecundarioEspesorDeMurosM;
    }

    public void setTxtSsecundarioEspesorDeMurosM(
        InputText txtSsecundarioEspesorDeMurosM) {
        this.txtSsecundarioEspesorDeMurosM = txtSsecundarioEspesorDeMurosM;
    }

    public InputText getTxtSsecundarioEspesorLosaM() {
        return txtSsecundarioEspesorLosaM;
    }

    public void setTxtSsecundarioEspesorLosaM(
        InputText txtSsecundarioEspesorLosaM) {
        this.txtSsecundarioEspesorLosaM = txtSsecundarioEspesorLosaM;
    }

    public InputText getTxtSsecundarioHuevosDeHelmintosHuevosL() {
        return txtSsecundarioHuevosDeHelmintosHuevosL;
    }

    public void setTxtSsecundarioHuevosDeHelmintosHuevosL(
        InputText txtSsecundarioHuevosDeHelmintosHuevosL) {
        this.txtSsecundarioHuevosDeHelmintosHuevosL = txtSsecundarioHuevosDeHelmintosHuevosL;
    }

    public InputText getTxtSsecundarioL1M() {
        return txtSsecundarioL1M;
    }

    public void setTxtSsecundarioL1M(InputText txtSsecundarioL1M) {
        this.txtSsecundarioL1M = txtSsecundarioL1M;
    }

    public InputText getTxtSsecundarioNitrogenoTotalMgL() {
        return txtSsecundarioNitrogenoTotalMgL;
    }

    public void setTxtSsecundarioNitrogenoTotalMgL(
        InputText txtSsecundarioNitrogenoTotalMgL) {
        this.txtSsecundarioNitrogenoTotalMgL = txtSsecundarioNitrogenoTotalMgL;
    }

    public InputText getTxtSsecundarioNumeroDeUnidades() {
        return txtSsecundarioNumeroDeUnidades;
    }

    public void setTxtSsecundarioNumeroDeUnidades(
        InputText txtSsecundarioNumeroDeUnidades) {
        this.txtSsecundarioNumeroDeUnidades = txtSsecundarioNumeroDeUnidades;
    }

    public InputText getTxtSsecundarioRemdbo5() {
        return txtSsecundarioRemdbo5;
    }

    public void setTxtSsecundarioRemdbo5(InputText txtSsecundarioRemdbo5) {
        this.txtSsecundarioRemdbo5 = txtSsecundarioRemdbo5;
    }

    public InputText getTxtSsecundarioRemdqo() {
        return txtSsecundarioRemdqo;
    }

    public void setTxtSsecundarioRemdqo(InputText txtSsecundarioRemdqo) {
        this.txtSsecundarioRemdqo = txtSsecundarioRemdqo;
    }

    public InputText getTxtSsecundarioRemocioncoliformesFecales() {
        return txtSsecundarioRemocioncoliformesFecales;
    }

    public void setTxtSsecundarioRemocioncoliformesFecales(
        InputText txtSsecundarioRemocioncoliformesFecales) {
        this.txtSsecundarioRemocioncoliformesFecales = txtSsecundarioRemocioncoliformesFecales;
    }

    public InputText getTxtSsecundarioRemocionecoli() {
        return txtSsecundarioRemocionecoli;
    }

    public void setTxtSsecundarioRemocionecoli(
        InputText txtSsecundarioRemocionecoli) {
        this.txtSsecundarioRemocionecoli = txtSsecundarioRemocionecoli;
    }

    public InputText getTxtSsecundarioRemocionhuevosDeHelmintos() {
        return txtSsecundarioRemocionhuevosDeHelmintos;
    }

    public void setTxtSsecundarioRemocionhuevosDeHelmintos(
        InputText txtSsecundarioRemocionhuevosDeHelmintos) {
        this.txtSsecundarioRemocionhuevosDeHelmintos = txtSsecundarioRemocionhuevosDeHelmintos;
    }

    public InputText getTxtSsecundarioRemocionnitrogenoTotal() {
        return txtSsecundarioRemocionnitrogenoTotal;
    }

    public void setTxtSsecundarioRemocionnitrogenoTotal(
        InputText txtSsecundarioRemocionnitrogenoTotal) {
        this.txtSsecundarioRemocionnitrogenoTotal = txtSsecundarioRemocionnitrogenoTotal;
    }

    public InputText getTxtSsecundarioRemsst() {
        return txtSsecundarioRemsst;
    }

    public void setTxtSsecundarioRemsst(InputText txtSsecundarioRemsst) {
        this.txtSsecundarioRemsst = txtSsecundarioRemsst;
    }

    public InputText getTxtSsecundarioRemsulfatos() {
        return txtSsecundarioRemsulfatos;
    }

    public void setTxtSsecundarioRemsulfatos(
        InputText txtSsecundarioRemsulfatos) {
        this.txtSsecundarioRemsulfatos = txtSsecundarioRemsulfatos;
    }

    public InputText getTxtSsecundarioSeccion() {
        return txtSsecundarioSeccion;
    }

    public void setTxtSsecundarioSeccion(InputText txtSsecundarioSeccion) {
        this.txtSsecundarioSeccion = txtSsecundarioSeccion;
    }

    public InputText getTxtSsecundarioSstEfluenteMgL() {
        return txtSsecundarioSstEfluenteMgL;
    }

    public void setTxtSsecundarioSstEfluenteMgL(
        InputText txtSsecundarioSstEfluenteMgL) {
        this.txtSsecundarioSstEfluenteMgL = txtSsecundarioSstEfluenteMgL;
    }

    public InputText getTxtSsecundarioSulfatosEfluenteMgL() {
        return txtSsecundarioSulfatosEfluenteMgL;
    }

    public void setTxtSsecundarioSulfatosEfluenteMgL(
        InputText txtSsecundarioSulfatosEfluenteMgL) {
        this.txtSsecundarioSulfatosEfluenteMgL = txtSsecundarioSulfatosEfluenteMgL;
    }

    public InputText getTxtSsecundarioTiempoDeReteHidraCaudalMaximo() {
        return txtSsecundarioTiempoDeReteHidraCaudalMaximo;
    }

    public void setTxtSsecundarioTiempoDeReteHidraCaudalMaximo(
        InputText txtSsecundarioTiempoDeReteHidraCaudalMaximo) {
        this.txtSsecundarioTiempoDeReteHidraCaudalMaximo = txtSsecundarioTiempoDeReteHidraCaudalMaximo;
    }

    public InputText getTxtSsecundarioTiempoDeRetencion() {
        return txtSsecundarioTiempoDeRetencion;
    }

    public void setTxtSsecundarioTiempoDeRetencion(
        InputText txtSsecundarioTiempoDeRetencion) {
        this.txtSsecundarioTiempoDeRetencion = txtSsecundarioTiempoDeRetencion;
    }

    public InputText getTxtSsecundarioTiempoDeRetencionMinimoHoras() {
        return txtSsecundarioTiempoDeRetencionMinimoHoras;
    }

    public void setTxtSsecundarioTiempoDeRetencionMinimoHoras(
        InputText txtSsecundarioTiempoDeRetencionMinimoHoras) {
        this.txtSsecundarioTiempoDeRetencionMinimoHoras = txtSsecundarioTiempoDeRetencionMinimoHoras;
    }

    public InputText getTxtSsecundarioVolumen() {
        return txtSsecundarioVolumen;
    }

    public void setTxtSsecundarioVolumen(InputText txtSsecundarioVolumen) {
        this.txtSsecundarioVolumen = txtSsecundarioVolumen;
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

    public List<TecnologiaTratamientoAguaSediSecundarioDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaSediSecundario();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaSediSecundarioDTO> tecnologiaTratamientoAguaSediSecundarioDTO) {
        this.data = tecnologiaTratamientoAguaSediSecundarioDTO;
    }

    public TecnologiaTratamientoAguaSediSecundarioDTO getSelectedTecnologiaTratamientoAguaSediSecundario() {
        return selectedTecnologiaTratamientoAguaSediSecundario;
    }

    public void setSelectedTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundarioDTO tecnologiaTratamientoAguaSediSecundario) {
        this.selectedTecnologiaTratamientoAguaSediSecundario = tecnologiaTratamientoAguaSediSecundario;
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
