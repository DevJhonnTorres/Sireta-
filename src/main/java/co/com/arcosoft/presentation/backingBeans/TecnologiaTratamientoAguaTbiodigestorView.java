package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaTbiodigestorDTO;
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
public class TecnologiaTratamientoAguaTbiodigestorView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaTbiodigestorView.class);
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
    private InputText txtSubtotalCostoOcv;
    private InputText txtSubtotalCostoOcvAdministracion;
    private InputText txtSubtotalCostoOcvImprevistos;
    private InputText txtSubtotalCostoOcvIvaEquipos;
    private InputText txtSubtotalCostoOcvIvaSobreUtilidad;
    private InputText txtSubtotalCostoOcvUtilidad;
    private InputText txtSubtotalRecursos;
    private InputText txtTbiodigestorAlturaDeExcavacionM;
    private InputText txtTbiodigestorAlturaTotalM;
    private InputText txtTbiodigestorAnchoM;
    private InputText txtTbiodigestorAnchoMUnidad;
    private InputText txtTbiodigestorCalculoDeArea;
    private InputText txtTbiodigestorColiformesFecalesUfc100Ml;
    private InputText txtTbiodigestorDboMgL;
    private InputText txtTbiodigestorDistanciaALinderos;
    private InputText txtTbiodigestorDqoMgL;
    private InputText txtTbiodigestorEColiUfc100Ml;
    private InputText txtTbiodigestorEficienciaSedimentadorPrimario;
    private InputText txtTbiodigestorEficienciaSedimentadorSecundario;
    private InputText txtTbiodigestorEspesorDeMurosM;
    private InputText txtTbiodigestorEspesorLosaM;
    private InputText txtTbiodigestorHuevosDeHelmintosHuevosLitro;
    private InputText txtTbiodigestorLongitudM;
    private InputText txtTbiodigestorLongitudMUnidad;
    private InputText txtTbiodigestorNitogenoTotalMgL;
    private InputText txtTbiodigestorNumeroDeUnidades;
    private InputText txtTbiodigestorProfundidadUtilMUnidad;
    private InputText txtTbiodigestorQLS;
    private InputText txtTbiodigestorSprimarioConcentracionPorc;
    private InputText txtTbiodigestorSprimarioProduccionDeLodosKgDia;
    private InputText txtTbiodigestorSprimarioProduccionDeLodosM3Dia;
    private InputText txtTbiodigestorSsecundarioConcentracionPorc;
    private InputText txtTbiodigestorSsecundarioProduccionDeLodosKgDia;
    private InputText txtTbiodigestorSsecundarioProduccionDeLodosM3Dia;
    private InputText txtTbiodigestorSstMgL;
    private InputText txtTbiodigestorSulfatosMgL;
    private InputText txtTbiodigestorTemperaturaC;
    private InputText txtTbiodigestorTiempoDeDigestionAnaerobia;
    private InputText txtTbiodigestorTrh;
    private InputText txtTbiodigestorVolumenDelTanqueDeBiodigestor;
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
    private List<TecnologiaTratamientoAguaTbiodigestorDTO> data;
    private TecnologiaTratamientoAguaTbiodigestorDTO selectedTecnologiaTratamientoAguaTbiodigestor;
    private TecnologiaTratamientoAguaTbiodigestor entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaTbiodigestorView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaTbiodigestorDTO tecnologiaTratamientoAguaTbiodigestorDTO =
                (TecnologiaTratamientoAguaTbiodigestorDTO) e.getObject();

            if (txtAlternativaStaId == null) {
                txtAlternativaStaId = new InputText();
            }

            txtAlternativaStaId.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getAlternativaStaId());

            if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
                txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
            }

            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcColiformesFecalesPercapitaUfchabdia());

            if (txtApdcDbo5PercapitaKghabdia == null) {
                txtApdcDbo5PercapitaKghabdia = new InputText();
            }

            txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcDbo5PercapitaKghabdia());

            if (txtApdcDqoPercapitaKghabdia == null) {
                txtApdcDqoPercapitaKghabdia = new InputText();
            }

            txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcDqoPercapitaKghabdia());

            if (txtApdcEcoliPercapitaUfchabdia == null) {
                txtApdcEcoliPercapitaUfchabdia = new InputText();
            }

            txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcEcoliPercapitaUfchabdia());

            if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
                txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
            }

            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcHuevosHelmintosPercapitaHuevosl());

            if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
                txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
            }

            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcNitrogenoTotalPercapitaKghabdia());

            if (txtApdcSstPercapitaKghabdia == null) {
                txtApdcSstPercapitaKghabdia = new InputText();
            }

            txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcSstPercapitaKghabdia());

            if (txtApdcSulfatosPercapitaKghabdia == null) {
                txtApdcSulfatosPercapitaKghabdia = new InputText();
            }

            txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getApdcSulfatosPercapitaKghabdia());

            if (txtCalculoAreaFinal == null) {
                txtCalculoAreaFinal = new InputText();
            }

            txtCalculoAreaFinal.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCalculoAreaFinal());

            if (txtCaudalMaximoDiario == null) {
                txtCaudalMaximoDiario = new InputText();
            }

            txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCaudalMaximoDiario());

            if (txtCaudalMaximoHorario == null) {
                txtCaudalMaximoHorario = new InputText();
            }

            txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCaudalMaximoHorario());

            if (txtCaudalMaximoMensual == null) {
                txtCaudalMaximoMensual = new InputText();
            }

            txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCaudalMaximoMensual());

            if (txtCcddDbo5AfluenteKgdia == null) {
                txtCcddDbo5AfluenteKgdia = new InputText();
            }

            txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCcddDbo5AfluenteKgdia());

            if (txtCcddDqoAfluenteKgdia == null) {
                txtCcddDqoAfluenteKgdia = new InputText();
            }

            txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCcddDqoAfluenteKgdia());

            if (txtCcddSstAfluenteKgdia == null) {
                txtCcddSstAfluenteKgdia = new InputText();
            }

            txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCcddSstAfluenteKgdia());

            if (txtCcddTaTemperaturaAmbienteoc == null) {
                txtCcddTaTemperaturaAmbienteoc = new InputText();
            }

            txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCcddTaTemperaturaAmbienteoc());

            if (txtCcddTitemperaturaAfluenteoc == null) {
                txtCcddTitemperaturaAfluenteoc = new InputText();
            }

            txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCcddTitemperaturaAfluenteoc());

            if (txtCdaColiformesFecalesUfc100ml == null) {
                txtCdaColiformesFecalesUfc100ml = new InputText();
            }

            txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaColiformesFecalesUfc100ml());

            if (txtCdaDbomgl == null) {
                txtCdaDbomgl = new InputText();
            }

            txtCdaDbomgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaDbomgl());

            if (txtCdaDqomlg == null) {
                txtCdaDqomlg = new InputText();
            }

            txtCdaDqomlg.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaDqomlg());

            if (txtCdaEcoliUfc100Ml == null) {
                txtCdaEcoliUfc100Ml = new InputText();
            }

            txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaEcoliUfc100Ml());

            if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
                txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
            }

            txtCdaHuevosDeHelmintosHuevoslitro.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaHuevosDeHelmintosHuevoslitro());

            if (txtCdaNitrogenoTotalmgl == null) {
                txtCdaNitrogenoTotalmgl = new InputText();
            }

            txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaNitrogenoTotalmgl());

            if (txtCdaPh == null) {
                txtCdaPh = new InputText();
            }

            txtCdaPh.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaPh());

            if (txtCdaSstmgl == null) {
                txtCdaSstmgl = new InputText();
            }

            txtCdaSstmgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaSstmgl());

            if (txtCdaSulfatosmgl == null) {
                txtCdaSulfatosmgl = new InputText();
            }

            txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaSulfatosmgl());

            if (txtCdaTemperatura == null) {
                txtCdaTemperatura = new InputText();
            }

            txtCdaTemperatura.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCdaTemperatura());

            if (txtCompania == null) {
                txtCompania = new InputText();
            }

            txtCompania.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getCompania());

            if (txtDdAniocenso == null) {
                txtDdAniocenso = new InputText();
            }

            txtDdAniocenso.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdAniocenso());

            if (txtDdAreaComercial == null) {
                txtDdAreaComercial = new InputText();
            }

            txtDdAreaComercial.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdAreaComercial());

            if (txtDdAreaIndustrial == null) {
                txtDdAreaIndustrial = new InputText();
            }

            txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdAreaIndustrial());

            if (txtDdAreaInfiltracionHas == null) {
                txtDdAreaInfiltracionHas = new InputText();
            }

            txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdAreaInfiltracionHas());

            if (txtDdAreaInstitucionales == null) {
                txtDdAreaInstitucionales = new InputText();
            }

            txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdAreaInstitucionales());

            if (txtDdCaudalDeAguasResidualesComerciales == null) {
                txtDdCaudalDeAguasResidualesComerciales = new InputText();
            }

            txtDdCaudalDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalDeAguasResidualesComerciales());

            if (txtDdCaudalDeAguasResidualesDomesticas == null) {
                txtDdCaudalDeAguasResidualesDomesticas = new InputText();
            }

            txtDdCaudalDeAguasResidualesDomesticas.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalDeAguasResidualesDomesticas());

            if (txtDdCaudalDeAguasResidualesIndustriales == null) {
                txtDdCaudalDeAguasResidualesIndustriales = new InputText();
            }

            txtDdCaudalDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalDeAguasResidualesIndustriales());

            if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
                txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdCaudalDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalDeAguasResidualesInstitucionales());

            if (txtDdCaudalDeInfiltracionLs == null) {
                txtDdCaudalDeInfiltracionLs = new InputText();
            }

            txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalDeInfiltracionLs());

            if (txtDdCaudalTotalDeAguasResiduales == null) {
                txtDdCaudalTotalDeAguasResiduales = new InputText();
            }

            txtDdCaudalTotalDeAguasResiduales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCaudalTotalDeAguasResiduales());

            if (txtDdCenso2018 == null) {
                txtDdCenso2018 = new InputText();
            }

            txtDdCenso2018.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCenso2018());

            if (txtDdCoberturaDeAlcantarillado == null) {
                txtDdCoberturaDeAlcantarillado = new InputText();
            }

            txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdCoberturaDeAlcantarillado());

            if (txtDdDotacionNeta == null) {
                txtDdDotacionNeta = new InputText();
            }

            txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdDotacionNeta());

            if (txtDdFactorDeRetorno == null) {
                txtDdFactorDeRetorno = new InputText();
            }

            txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdFactorDeRetorno());

            if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
                txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdFactorProduccionDeAguasResidualesComerciales());

            if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
                txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

            if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
                txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

            if (txtDdInfiltracionLshas == null) {
                txtDdInfiltracionLshas = new InputText();
            }

            txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdInfiltracionLshas());

            if (txtDdMunicipio == null) {
                txtDdMunicipio = new InputText();
            }

            txtDdMunicipio.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdMunicipio());

            if (txtDdNumeroDeHabitantesPorVivienda == null) {
                txtDdNumeroDeHabitantesPorVivienda = new InputText();
            }

            txtDdNumeroDeHabitantesPorVivienda.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdNumeroDeHabitantesPorVivienda());

            if (txtDdNumeroDeUsuarios == null) {
                txtDdNumeroDeUsuarios = new InputText();
            }

            txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdNumeroDeUsuarios());

            if (txtDdPeriodoDeDisenio == null) {
                txtDdPeriodoDeDisenio = new InputText();
            }

            txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdPeriodoDeDisenio());

            if (txtDdPlanta == null) {
                txtDdPlanta = new InputText();
            }

            txtDdPlanta.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdPlanta());

            if (txtDdPoblacionActual == null) {
                txtDdPoblacionActual = new InputText();
            }

            txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdPoblacionActual());

            if (txtDdPoblacionEsperada == null) {
                txtDdPoblacionEsperada = new InputText();
            }

            txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdPoblacionEsperada());

            if (txtDdQmedioLs == null) {
                txtDdQmedioLs = new InputText();
            }

            txtDdQmedioLs.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdQmedioLs());

            if (txtDdTasaGeometrica == null) {
                txtDdTasaGeometrica = new InputText();
            }

            txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdTasaGeometrica());

            if (txtDdcCaudalDeCadaReactor == null) {
                txtDdcCaudalDeCadaReactor = new InputText();
            }

            txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcCaudalDeCadaReactor());

            if (txtDdcCaudalDeDiseniols == null) {
                txtDdcCaudalDeDiseniols = new InputText();
            }

            txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcCaudalDeDiseniols());

            if (txtDdcCaudalMaximols == null) {
                txtDdcCaudalMaximols = new InputText();
            }

            txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcCaudalMaximols());

            if (txtDdcCaudalMediols == null) {
                txtDdcCaudalMediols = new InputText();
            }

            txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcCaudalMediols());

            if (txtDdcDboMgl == null) {
                txtDdcDboMgl = new InputText();
            }

            txtDdcDboMgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcDboMgl());

            if (txtDdcDqoMgl == null) {
                txtDdcDqoMgl = new InputText();
            }

            txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcDqoMgl());

            if (txtDdcNumeroDeUnidades == null) {
                txtDdcNumeroDeUnidades = new InputText();
            }

            txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcNumeroDeUnidades());

            if (txtDdcSstMgl == null) {
                txtDdcSstMgl = new InputText();
            }

            txtDdcSstMgl.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDdcSstMgl());

            if (txtDistanciaLinderosParaarea == null) {
                txtDistanciaLinderosParaarea = new InputText();
            }

            txtDistanciaLinderosParaarea.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getDistanciaLinderosParaarea());

            if (txtEstado == null) {
                txtEstado = new InputText();
            }

            txtEstado.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getEstado());

            if (txtFmd == null) {
                txtFmd = new InputText();
            }

            txtFmd.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmd());

            if (txtFmdCalcu == null) {
                txtFmdCalcu = new InputText();
            }

            txtFmdCalcu.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmdCalcu());

            if (txtFmh == null) {
                txtFmh = new InputText();
            }

            txtFmh.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmh());

            if (txtFmhCalcu == null) {
                txtFmhCalcu = new InputText();
            }

            txtFmhCalcu.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmhCalcu());

            if (txtFmm == null) {
                txtFmm = new InputText();
            }

            txtFmm.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmm());

            if (txtFmmCalcu == null) {
                txtFmmCalcu = new InputText();
            }

            txtFmmCalcu.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFmmCalcu());

            if (txtPorcenAdministracion == null) {
                txtPorcenAdministracion = new InputText();
            }

            txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getPorcenAdministracion());

            if (txtPorcenImprevistos == null) {
                txtPorcenImprevistos = new InputText();
            }

            txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getPorcenImprevistos());

            if (txtPorcenIvaSobreUtilidad == null) {
                txtPorcenIvaSobreUtilidad = new InputText();
            }

            txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getPorcenIvaSobreUtilidad());

            if (txtPorcenUtilidad == null) {
                txtPorcenUtilidad = new InputText();
            }

            txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getPorcenUtilidad());

            if (txtSubtotalCostoOcv == null) {
                txtSubtotalCostoOcv = new InputText();
            }

            txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcv());

            if (txtSubtotalCostoOcvAdministracion == null) {
                txtSubtotalCostoOcvAdministracion = new InputText();
            }

            txtSubtotalCostoOcvAdministracion.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcvAdministracion());

            if (txtSubtotalCostoOcvImprevistos == null) {
                txtSubtotalCostoOcvImprevistos = new InputText();
            }

            txtSubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcvImprevistos());

            if (txtSubtotalCostoOcvIvaEquipos == null) {
                txtSubtotalCostoOcvIvaEquipos = new InputText();
            }

            txtSubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcvIvaEquipos());

            if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
                txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
            }

            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcvIvaSobreUtilidad());

            if (txtSubtotalCostoOcvUtilidad == null) {
                txtSubtotalCostoOcvUtilidad = new InputText();
            }

            txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalCostoOcvUtilidad());

            if (txtSubtotalRecursos == null) {
                txtSubtotalRecursos = new InputText();
            }

            txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getSubtotalRecursos());

            if (txtTbiodigestorAlturaDeExcavacionM == null) {
                txtTbiodigestorAlturaDeExcavacionM = new InputText();
            }

            txtTbiodigestorAlturaDeExcavacionM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorAlturaDeExcavacionM());

            if (txtTbiodigestorAlturaTotalM == null) {
                txtTbiodigestorAlturaTotalM = new InputText();
            }

            txtTbiodigestorAlturaTotalM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorAlturaTotalM());

            if (txtTbiodigestorAnchoM == null) {
                txtTbiodigestorAnchoM = new InputText();
            }

            txtTbiodigestorAnchoM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorAnchoM());

            if (txtTbiodigestorAnchoMUnidad == null) {
                txtTbiodigestorAnchoMUnidad = new InputText();
            }

            txtTbiodigestorAnchoMUnidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorAnchoMUnidad());

            if (txtTbiodigestorCalculoDeArea == null) {
                txtTbiodigestorCalculoDeArea = new InputText();
            }

            txtTbiodigestorCalculoDeArea.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorCalculoDeArea());

            if (txtTbiodigestorColiformesFecalesUfc100Ml == null) {
                txtTbiodigestorColiformesFecalesUfc100Ml = new InputText();
            }

            txtTbiodigestorColiformesFecalesUfc100Ml.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorColiformesFecalesUfc100Ml());

            if (txtTbiodigestorDboMgL == null) {
                txtTbiodigestorDboMgL = new InputText();
            }

            txtTbiodigestorDboMgL.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorDboMgL());

            if (txtTbiodigestorDistanciaALinderos == null) {
                txtTbiodigestorDistanciaALinderos = new InputText();
            }

            txtTbiodigestorDistanciaALinderos.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorDistanciaALinderos());

            if (txtTbiodigestorDqoMgL == null) {
                txtTbiodigestorDqoMgL = new InputText();
            }

            txtTbiodigestorDqoMgL.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorDqoMgL());

            if (txtTbiodigestorEColiUfc100Ml == null) {
                txtTbiodigestorEColiUfc100Ml = new InputText();
            }

            txtTbiodigestorEColiUfc100Ml.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorEColiUfc100Ml());

            if (txtTbiodigestorEficienciaSedimentadorPrimario == null) {
                txtTbiodigestorEficienciaSedimentadorPrimario = new InputText();
            }

            txtTbiodigestorEficienciaSedimentadorPrimario.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorEficienciaSedimentadorPrimario());

            if (txtTbiodigestorEficienciaSedimentadorSecundario == null) {
                txtTbiodigestorEficienciaSedimentadorSecundario = new InputText();
            }

            txtTbiodigestorEficienciaSedimentadorSecundario.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorEficienciaSedimentadorSecundario());

            if (txtTbiodigestorEspesorDeMurosM == null) {
                txtTbiodigestorEspesorDeMurosM = new InputText();
            }

            txtTbiodigestorEspesorDeMurosM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorEspesorDeMurosM());

            if (txtTbiodigestorEspesorLosaM == null) {
                txtTbiodigestorEspesorLosaM = new InputText();
            }

            txtTbiodigestorEspesorLosaM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorEspesorLosaM());

            if (txtTbiodigestorHuevosDeHelmintosHuevosLitro == null) {
                txtTbiodigestorHuevosDeHelmintosHuevosLitro = new InputText();
            }

            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorHuevosDeHelmintosHuevosLitro());

            if (txtTbiodigestorLongitudM == null) {
                txtTbiodigestorLongitudM = new InputText();
            }

            txtTbiodigestorLongitudM.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorLongitudM());

            if (txtTbiodigestorLongitudMUnidad == null) {
                txtTbiodigestorLongitudMUnidad = new InputText();
            }

            txtTbiodigestorLongitudMUnidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorLongitudMUnidad());

            if (txtTbiodigestorNitogenoTotalMgL == null) {
                txtTbiodigestorNitogenoTotalMgL = new InputText();
            }

            txtTbiodigestorNitogenoTotalMgL.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorNitogenoTotalMgL());

            if (txtTbiodigestorNumeroDeUnidades == null) {
                txtTbiodigestorNumeroDeUnidades = new InputText();
            }

            txtTbiodigestorNumeroDeUnidades.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorNumeroDeUnidades());

            if (txtTbiodigestorProfundidadUtilMUnidad == null) {
                txtTbiodigestorProfundidadUtilMUnidad = new InputText();
            }

            txtTbiodigestorProfundidadUtilMUnidad.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorProfundidadUtilMUnidad());

            if (txtTbiodigestorQLS == null) {
                txtTbiodigestorQLS = new InputText();
            }

            txtTbiodigestorQLS.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorQLS());

            if (txtTbiodigestorSprimarioConcentracionPorc == null) {
                txtTbiodigestorSprimarioConcentracionPorc = new InputText();
            }

            txtTbiodigestorSprimarioConcentracionPorc.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSprimarioConcentracionPorc());

            if (txtTbiodigestorSprimarioProduccionDeLodosKgDia == null) {
                txtTbiodigestorSprimarioProduccionDeLodosKgDia = new InputText();
            }

            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSprimarioProduccionDeLodosKgDia());

            if (txtTbiodigestorSprimarioProduccionDeLodosM3Dia == null) {
                txtTbiodigestorSprimarioProduccionDeLodosM3Dia = new InputText();
            }

            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSprimarioProduccionDeLodosM3Dia());

            if (txtTbiodigestorSsecundarioConcentracionPorc == null) {
                txtTbiodigestorSsecundarioConcentracionPorc = new InputText();
            }

            txtTbiodigestorSsecundarioConcentracionPorc.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSsecundarioConcentracionPorc());

            if (txtTbiodigestorSsecundarioProduccionDeLodosKgDia == null) {
                txtTbiodigestorSsecundarioProduccionDeLodosKgDia = new InputText();
            }

            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSsecundarioProduccionDeLodosKgDia());

            if (txtTbiodigestorSsecundarioProduccionDeLodosM3Dia == null) {
                txtTbiodigestorSsecundarioProduccionDeLodosM3Dia = new InputText();
            }

            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSsecundarioProduccionDeLodosM3Dia());

            if (txtTbiodigestorSstMgL == null) {
                txtTbiodigestorSstMgL = new InputText();
            }

            txtTbiodigestorSstMgL.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSstMgL());

            if (txtTbiodigestorSulfatosMgL == null) {
                txtTbiodigestorSulfatosMgL = new InputText();
            }

            txtTbiodigestorSulfatosMgL.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorSulfatosMgL());

            if (txtTbiodigestorTemperaturaC == null) {
                txtTbiodigestorTemperaturaC = new InputText();
            }

            txtTbiodigestorTemperaturaC.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorTemperaturaC());

            if (txtTbiodigestorTiempoDeDigestionAnaerobia == null) {
                txtTbiodigestorTiempoDeDigestionAnaerobia = new InputText();
            }

            txtTbiodigestorTiempoDeDigestionAnaerobia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorTiempoDeDigestionAnaerobia());

            if (txtTbiodigestorTrh == null) {
                txtTbiodigestorTrh = new InputText();
            }

            txtTbiodigestorTrh.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorTrh());

            if (txtTbiodigestorVolumenDelTanqueDeBiodigestor == null) {
                txtTbiodigestorVolumenDelTanqueDeBiodigestor = new InputText();
            }

            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTbiodigestorVolumenDelTanqueDeBiodigestor());

            if (txtTipoTecnologia == null) {
                txtTipoTecnologia = new InputText();
            }

            txtTipoTecnologia.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTipoTecnologia());

            if (txtTotalCostoOcvPrimerAnio == null) {
                txtTotalCostoOcvPrimerAnio = new InputText();
            }

            txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTotalCostoOcvPrimerAnio());

            if (txtTotalCostoOcvPrimerProyectado == null) {
                txtTotalCostoOcvPrimerProyectado = new InputText();
            }

            txtTotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTotalCostoOcvPrimerProyectado());

            if (txtUsuarioDigitacion == null) {
                txtUsuarioDigitacion = new InputText();
            }

            txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getUsuarioDigitacion());

            if (txtTecnologiaTratamientoAguaId == null) {
                txtTecnologiaTratamientoAguaId = new InputText();
            }

            txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getTecnologiaTratamientoAguaId());

            if (txtFechaCreacion == null) {
                txtFechaCreacion = new Calendar();
            }

            txtFechaCreacion.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFechaCreacion());

            if (txtFechaModificacion == null) {
                txtFechaModificacion = new Calendar();
            }

            txtFechaModificacion.setValue(tecnologiaTratamientoAguaTbiodigestorDTO.getFechaModificacion());

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaTbiodigestor = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaTbiodigestor = null;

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

        if (txtTbiodigestorAlturaDeExcavacionM != null) {
            txtTbiodigestorAlturaDeExcavacionM.setValue(null);
            txtTbiodigestorAlturaDeExcavacionM.setDisabled(true);
        }

        if (txtTbiodigestorAlturaTotalM != null) {
            txtTbiodigestorAlturaTotalM.setValue(null);
            txtTbiodigestorAlturaTotalM.setDisabled(true);
        }

        if (txtTbiodigestorAnchoM != null) {
            txtTbiodigestorAnchoM.setValue(null);
            txtTbiodigestorAnchoM.setDisabled(true);
        }

        if (txtTbiodigestorAnchoMUnidad != null) {
            txtTbiodigestorAnchoMUnidad.setValue(null);
            txtTbiodigestorAnchoMUnidad.setDisabled(true);
        }

        if (txtTbiodigestorCalculoDeArea != null) {
            txtTbiodigestorCalculoDeArea.setValue(null);
            txtTbiodigestorCalculoDeArea.setDisabled(true);
        }

        if (txtTbiodigestorColiformesFecalesUfc100Ml != null) {
            txtTbiodigestorColiformesFecalesUfc100Ml.setValue(null);
            txtTbiodigestorColiformesFecalesUfc100Ml.setDisabled(true);
        }

        if (txtTbiodigestorDboMgL != null) {
            txtTbiodigestorDboMgL.setValue(null);
            txtTbiodigestorDboMgL.setDisabled(true);
        }

        if (txtTbiodigestorDistanciaALinderos != null) {
            txtTbiodigestorDistanciaALinderos.setValue(null);
            txtTbiodigestorDistanciaALinderos.setDisabled(true);
        }

        if (txtTbiodigestorDqoMgL != null) {
            txtTbiodigestorDqoMgL.setValue(null);
            txtTbiodigestorDqoMgL.setDisabled(true);
        }

        if (txtTbiodigestorEColiUfc100Ml != null) {
            txtTbiodigestorEColiUfc100Ml.setValue(null);
            txtTbiodigestorEColiUfc100Ml.setDisabled(true);
        }

        if (txtTbiodigestorEficienciaSedimentadorPrimario != null) {
            txtTbiodigestorEficienciaSedimentadorPrimario.setValue(null);
            txtTbiodigestorEficienciaSedimentadorPrimario.setDisabled(true);
        }

        if (txtTbiodigestorEficienciaSedimentadorSecundario != null) {
            txtTbiodigestorEficienciaSedimentadorSecundario.setValue(null);
            txtTbiodigestorEficienciaSedimentadorSecundario.setDisabled(true);
        }

        if (txtTbiodigestorEspesorDeMurosM != null) {
            txtTbiodigestorEspesorDeMurosM.setValue(null);
            txtTbiodigestorEspesorDeMurosM.setDisabled(true);
        }

        if (txtTbiodigestorEspesorLosaM != null) {
            txtTbiodigestorEspesorLosaM.setValue(null);
            txtTbiodigestorEspesorLosaM.setDisabled(true);
        }

        if (txtTbiodigestorHuevosDeHelmintosHuevosLitro != null) {
            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setValue(null);
            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setDisabled(true);
        }

        if (txtTbiodigestorLongitudM != null) {
            txtTbiodigestorLongitudM.setValue(null);
            txtTbiodigestorLongitudM.setDisabled(true);
        }

        if (txtTbiodigestorLongitudMUnidad != null) {
            txtTbiodigestorLongitudMUnidad.setValue(null);
            txtTbiodigestorLongitudMUnidad.setDisabled(true);
        }

        if (txtTbiodigestorNitogenoTotalMgL != null) {
            txtTbiodigestorNitogenoTotalMgL.setValue(null);
            txtTbiodigestorNitogenoTotalMgL.setDisabled(true);
        }

        if (txtTbiodigestorNumeroDeUnidades != null) {
            txtTbiodigestorNumeroDeUnidades.setValue(null);
            txtTbiodigestorNumeroDeUnidades.setDisabled(true);
        }

        if (txtTbiodigestorProfundidadUtilMUnidad != null) {
            txtTbiodigestorProfundidadUtilMUnidad.setValue(null);
            txtTbiodigestorProfundidadUtilMUnidad.setDisabled(true);
        }

        if (txtTbiodigestorQLS != null) {
            txtTbiodigestorQLS.setValue(null);
            txtTbiodigestorQLS.setDisabled(true);
        }

        if (txtTbiodigestorSprimarioConcentracionPorc != null) {
            txtTbiodigestorSprimarioConcentracionPorc.setValue(null);
            txtTbiodigestorSprimarioConcentracionPorc.setDisabled(true);
        }

        if (txtTbiodigestorSprimarioProduccionDeLodosKgDia != null) {
            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setValue(null);
            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setDisabled(true);
        }

        if (txtTbiodigestorSprimarioProduccionDeLodosM3Dia != null) {
            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setValue(null);
            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setDisabled(true);
        }

        if (txtTbiodigestorSsecundarioConcentracionPorc != null) {
            txtTbiodigestorSsecundarioConcentracionPorc.setValue(null);
            txtTbiodigestorSsecundarioConcentracionPorc.setDisabled(true);
        }

        if (txtTbiodigestorSsecundarioProduccionDeLodosKgDia != null) {
            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setValue(null);
            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setDisabled(true);
        }

        if (txtTbiodigestorSsecundarioProduccionDeLodosM3Dia != null) {
            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setValue(null);
            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setDisabled(true);
        }

        if (txtTbiodigestorSstMgL != null) {
            txtTbiodigestorSstMgL.setValue(null);
            txtTbiodigestorSstMgL.setDisabled(true);
        }

        if (txtTbiodigestorSulfatosMgL != null) {
            txtTbiodigestorSulfatosMgL.setValue(null);
            txtTbiodigestorSulfatosMgL.setDisabled(true);
        }

        if (txtTbiodigestorTemperaturaC != null) {
            txtTbiodigestorTemperaturaC.setValue(null);
            txtTbiodigestorTemperaturaC.setDisabled(true);
        }

        if (txtTbiodigestorTiempoDeDigestionAnaerobia != null) {
            txtTbiodigestorTiempoDeDigestionAnaerobia.setValue(null);
            txtTbiodigestorTiempoDeDigestionAnaerobia.setDisabled(true);
        }

        if (txtTbiodigestorTrh != null) {
            txtTbiodigestorTrh.setValue(null);
            txtTbiodigestorTrh.setDisabled(true);
        }

        if (txtTbiodigestorVolumenDelTanqueDeBiodigestor != null) {
            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setValue(null);
            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setDisabled(true);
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
                ? businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId)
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
            txtSubtotalCostoOcv.setDisabled(false);
            txtSubtotalCostoOcvAdministracion.setDisabled(false);
            txtSubtotalCostoOcvImprevistos.setDisabled(false);
            txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
            txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
            txtSubtotalCostoOcvUtilidad.setDisabled(false);
            txtSubtotalRecursos.setDisabled(false);
            txtTbiodigestorAlturaDeExcavacionM.setDisabled(false);
            txtTbiodigestorAlturaTotalM.setDisabled(false);
            txtTbiodigestorAnchoM.setDisabled(false);
            txtTbiodigestorAnchoMUnidad.setDisabled(false);
            txtTbiodigestorCalculoDeArea.setDisabled(false);
            txtTbiodigestorColiformesFecalesUfc100Ml.setDisabled(false);
            txtTbiodigestorDboMgL.setDisabled(false);
            txtTbiodigestorDistanciaALinderos.setDisabled(false);
            txtTbiodigestorDqoMgL.setDisabled(false);
            txtTbiodigestorEColiUfc100Ml.setDisabled(false);
            txtTbiodigestorEficienciaSedimentadorPrimario.setDisabled(false);
            txtTbiodigestorEficienciaSedimentadorSecundario.setDisabled(false);
            txtTbiodigestorEspesorDeMurosM.setDisabled(false);
            txtTbiodigestorEspesorLosaM.setDisabled(false);
            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtTbiodigestorLongitudM.setDisabled(false);
            txtTbiodigestorLongitudMUnidad.setDisabled(false);
            txtTbiodigestorNitogenoTotalMgL.setDisabled(false);
            txtTbiodigestorNumeroDeUnidades.setDisabled(false);
            txtTbiodigestorProfundidadUtilMUnidad.setDisabled(false);
            txtTbiodigestorQLS.setDisabled(false);
            txtTbiodigestorSprimarioConcentracionPorc.setDisabled(false);
            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setDisabled(false);
            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setDisabled(false);
            txtTbiodigestorSsecundarioConcentracionPorc.setDisabled(false);
            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setDisabled(false);
            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setDisabled(false);
            txtTbiodigestorSstMgL.setDisabled(false);
            txtTbiodigestorSulfatosMgL.setDisabled(false);
            txtTbiodigestorTemperaturaC.setDisabled(false);
            txtTbiodigestorTiempoDeDigestionAnaerobia.setDisabled(false);
            txtTbiodigestorTrh.setDisabled(false);
            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setDisabled(false);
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
            txtTbiodigestorAlturaDeExcavacionM.setValue(entity.getTbiodigestorAlturaDeExcavacionM());
            txtTbiodigestorAlturaDeExcavacionM.setDisabled(false);
            txtTbiodigestorAlturaTotalM.setValue(entity.getTbiodigestorAlturaTotalM());
            txtTbiodigestorAlturaTotalM.setDisabled(false);
            txtTbiodigestorAnchoM.setValue(entity.getTbiodigestorAnchoM());
            txtTbiodigestorAnchoM.setDisabled(false);
            txtTbiodigestorAnchoMUnidad.setValue(entity.getTbiodigestorAnchoMUnidad());
            txtTbiodigestorAnchoMUnidad.setDisabled(false);
            txtTbiodigestorCalculoDeArea.setValue(entity.getTbiodigestorCalculoDeArea());
            txtTbiodigestorCalculoDeArea.setDisabled(false);
            txtTbiodigestorColiformesFecalesUfc100Ml.setValue(entity.getTbiodigestorColiformesFecalesUfc100Ml());
            txtTbiodigestorColiformesFecalesUfc100Ml.setDisabled(false);
            txtTbiodigestorDboMgL.setValue(entity.getTbiodigestorDboMgL());
            txtTbiodigestorDboMgL.setDisabled(false);
            txtTbiodigestorDistanciaALinderos.setValue(entity.getTbiodigestorDistanciaALinderos());
            txtTbiodigestorDistanciaALinderos.setDisabled(false);
            txtTbiodigestorDqoMgL.setValue(entity.getTbiodigestorDqoMgL());
            txtTbiodigestorDqoMgL.setDisabled(false);
            txtTbiodigestorEColiUfc100Ml.setValue(entity.getTbiodigestorEColiUfc100Ml());
            txtTbiodigestorEColiUfc100Ml.setDisabled(false);
            txtTbiodigestorEficienciaSedimentadorPrimario.setValue(entity.getTbiodigestorEficienciaSedimentadorPrimario());
            txtTbiodigestorEficienciaSedimentadorPrimario.setDisabled(false);
            txtTbiodigestorEficienciaSedimentadorSecundario.setValue(entity.getTbiodigestorEficienciaSedimentadorSecundario());
            txtTbiodigestorEficienciaSedimentadorSecundario.setDisabled(false);
            txtTbiodigestorEspesorDeMurosM.setValue(entity.getTbiodigestorEspesorDeMurosM());
            txtTbiodigestorEspesorDeMurosM.setDisabled(false);
            txtTbiodigestorEspesorLosaM.setValue(entity.getTbiodigestorEspesorLosaM());
            txtTbiodigestorEspesorLosaM.setDisabled(false);
            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setValue(entity.getTbiodigestorHuevosDeHelmintosHuevosLitro());
            txtTbiodigestorHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtTbiodigestorLongitudM.setValue(entity.getTbiodigestorLongitudM());
            txtTbiodigestorLongitudM.setDisabled(false);
            txtTbiodigestorLongitudMUnidad.setValue(entity.getTbiodigestorLongitudMUnidad());
            txtTbiodigestorLongitudMUnidad.setDisabled(false);
            txtTbiodigestorNitogenoTotalMgL.setValue(entity.getTbiodigestorNitogenoTotalMgL());
            txtTbiodigestorNitogenoTotalMgL.setDisabled(false);
            txtTbiodigestorNumeroDeUnidades.setValue(entity.getTbiodigestorNumeroDeUnidades());
            txtTbiodigestorNumeroDeUnidades.setDisabled(false);
            txtTbiodigestorProfundidadUtilMUnidad.setValue(entity.getTbiodigestorProfundidadUtilMUnidad());
            txtTbiodigestorProfundidadUtilMUnidad.setDisabled(false);
            txtTbiodigestorQLS.setValue(entity.getTbiodigestorQLS());
            txtTbiodigestorQLS.setDisabled(false);
            txtTbiodigestorSprimarioConcentracionPorc.setValue(entity.getTbiodigestorSprimarioConcentracionPorc());
            txtTbiodigestorSprimarioConcentracionPorc.setDisabled(false);
            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setValue(entity.getTbiodigestorSprimarioProduccionDeLodosKgDia());
            txtTbiodigestorSprimarioProduccionDeLodosKgDia.setDisabled(false);
            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setValue(entity.getTbiodigestorSprimarioProduccionDeLodosM3Dia());
            txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setDisabled(false);
            txtTbiodigestorSsecundarioConcentracionPorc.setValue(entity.getTbiodigestorSsecundarioConcentracionPorc());
            txtTbiodigestorSsecundarioConcentracionPorc.setDisabled(false);
            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setValue(entity.getTbiodigestorSsecundarioProduccionDeLodosKgDia());
            txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setDisabled(false);
            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setValue(entity.getTbiodigestorSsecundarioProduccionDeLodosM3Dia());
            txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setDisabled(false);
            txtTbiodigestorSstMgL.setValue(entity.getTbiodigestorSstMgL());
            txtTbiodigestorSstMgL.setDisabled(false);
            txtTbiodigestorSulfatosMgL.setValue(entity.getTbiodigestorSulfatosMgL());
            txtTbiodigestorSulfatosMgL.setDisabled(false);
            txtTbiodigestorTemperaturaC.setValue(entity.getTbiodigestorTemperaturaC());
            txtTbiodigestorTemperaturaC.setDisabled(false);
            txtTbiodigestorTiempoDeDigestionAnaerobia.setValue(entity.getTbiodigestorTiempoDeDigestionAnaerobia());
            txtTbiodigestorTiempoDeDigestionAnaerobia.setDisabled(false);
            txtTbiodigestorTrh.setValue(entity.getTbiodigestorTrh());
            txtTbiodigestorTrh.setDisabled(false);
            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setValue(entity.getTbiodigestorVolumenDelTanqueDeBiodigestor());
            txtTbiodigestorVolumenDelTanqueDeBiodigestor.setDisabled(false);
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
        selectedTecnologiaTratamientoAguaTbiodigestor = (TecnologiaTratamientoAguaTbiodigestorDTO) (evt.getComponent()
                                                                                                       .getAttributes()
                                                                                                       .get("selectedTecnologiaTratamientoAguaTbiodigestor"));
        txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getAlternativaStaId());
        txtAlternativaStaId.setDisabled(false);
        txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcColiformesFecalesPercapitaUfchabdia());
        txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
        txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcDbo5PercapitaKghabdia());
        txtApdcDbo5PercapitaKghabdia.setDisabled(false);
        txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcDqoPercapitaKghabdia());
        txtApdcDqoPercapitaKghabdia.setDisabled(false);
        txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcEcoliPercapitaUfchabdia());
        txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
        txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcHuevosHelmintosPercapitaHuevosl());
        txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
        txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcNitrogenoTotalPercapitaKghabdia());
        txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
        txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcSstPercapitaKghabdia());
        txtApdcSstPercapitaKghabdia.setDisabled(false);
        txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getApdcSulfatosPercapitaKghabdia());
        txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
        txtCalculoAreaFinal.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCalculoAreaFinal());
        txtCalculoAreaFinal.setDisabled(false);
        txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCaudalMaximoDiario());
        txtCaudalMaximoDiario.setDisabled(false);
        txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCaudalMaximoHorario());
        txtCaudalMaximoHorario.setDisabled(false);
        txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCaudalMaximoMensual());
        txtCaudalMaximoMensual.setDisabled(false);
        txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCcddDbo5AfluenteKgdia());
        txtCcddDbo5AfluenteKgdia.setDisabled(false);
        txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCcddDqoAfluenteKgdia());
        txtCcddDqoAfluenteKgdia.setDisabled(false);
        txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCcddSstAfluenteKgdia());
        txtCcddSstAfluenteKgdia.setDisabled(false);
        txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCcddTaTemperaturaAmbienteoc());
        txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
        txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCcddTitemperaturaAfluenteoc());
        txtCcddTitemperaturaAfluenteoc.setDisabled(false);
        txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaColiformesFecalesUfc100ml());
        txtCdaColiformesFecalesUfc100ml.setDisabled(false);
        txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaDbomgl());
        txtCdaDbomgl.setDisabled(false);
        txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaDqomlg());
        txtCdaDqomlg.setDisabled(false);
        txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaEcoliUfc100Ml());
        txtCdaEcoliUfc100Ml.setDisabled(false);
        txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaHuevosDeHelmintosHuevoslitro());
        txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
        txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaNitrogenoTotalmgl());
        txtCdaNitrogenoTotalmgl.setDisabled(false);
        txtCdaPh.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaPh());
        txtCdaPh.setDisabled(false);
        txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaSstmgl());
        txtCdaSstmgl.setDisabled(false);
        txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaSulfatosmgl());
        txtCdaSulfatosmgl.setDisabled(false);
        txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCdaTemperatura());
        txtCdaTemperatura.setDisabled(false);
        txtCompania.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getCompania());
        txtCompania.setDisabled(false);
        txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdAniocenso());
        txtDdAniocenso.setDisabled(false);
        txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdAreaComercial());
        txtDdAreaComercial.setDisabled(false);
        txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdAreaIndustrial());
        txtDdAreaIndustrial.setDisabled(false);
        txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdAreaInfiltracionHas());
        txtDdAreaInfiltracionHas.setDisabled(false);
        txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdAreaInstitucionales());
        txtDdAreaInstitucionales.setDisabled(false);
        txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalDeAguasResidualesComerciales());
        txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
        txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalDeAguasResidualesDomesticas());
        txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
        txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalDeAguasResidualesIndustriales());
        txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
        txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalDeAguasResidualesInstitucionales());
        txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalDeInfiltracionLs());
        txtDdCaudalDeInfiltracionLs.setDisabled(false);
        txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCaudalTotalDeAguasResiduales());
        txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
        txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCenso2018());
        txtDdCenso2018.setDisabled(false);
        txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdCoberturaDeAlcantarillado());
        txtDdCoberturaDeAlcantarillado.setDisabled(false);
        txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdDotacionNeta());
        txtDdDotacionNeta.setDisabled(false);
        txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdFactorDeRetorno());
        txtDdFactorDeRetorno.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdFactorProduccionDeAguasResidualesComerciales());
        txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdFactorProduccionDeAguasResidualesIndustriales());
        txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdFactorProduccionDeAguasResidualesInstitucionales());
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdInfiltracionLshas());
        txtDdInfiltracionLshas.setDisabled(false);
        txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdMunicipio());
        txtDdMunicipio.setDisabled(false);
        txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdNumeroDeHabitantesPorVivienda());
        txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
        txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdNumeroDeUsuarios());
        txtDdNumeroDeUsuarios.setDisabled(false);
        txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdPeriodoDeDisenio());
        txtDdPeriodoDeDisenio.setDisabled(false);
        txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdPlanta());
        txtDdPlanta.setDisabled(false);
        txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdPoblacionActual());
        txtDdPoblacionActual.setDisabled(false);
        txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdPoblacionEsperada());
        txtDdPoblacionEsperada.setDisabled(false);
        txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdQmedioLs());
        txtDdQmedioLs.setDisabled(false);
        txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdTasaGeometrica());
        txtDdTasaGeometrica.setDisabled(false);
        txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcCaudalDeCadaReactor());
        txtDdcCaudalDeCadaReactor.setDisabled(false);
        txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcCaudalDeDiseniols());
        txtDdcCaudalDeDiseniols.setDisabled(false);
        txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcCaudalMaximols());
        txtDdcCaudalMaximols.setDisabled(false);
        txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcCaudalMediols());
        txtDdcCaudalMediols.setDisabled(false);
        txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcDboMgl());
        txtDdcDboMgl.setDisabled(false);
        txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcDqoMgl());
        txtDdcDqoMgl.setDisabled(false);
        txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcNumeroDeUnidades());
        txtDdcNumeroDeUnidades.setDisabled(false);
        txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDdcSstMgl());
        txtDdcSstMgl.setDisabled(false);
        txtDistanciaLinderosParaarea.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getDistanciaLinderosParaarea());
        txtDistanciaLinderosParaarea.setDisabled(false);
        txtEstado.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtFmd.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmd());
        txtFmd.setDisabled(false);
        txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmdCalcu());
        txtFmdCalcu.setDisabled(false);
        txtFmh.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmh());
        txtFmh.setDisabled(false);
        txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmhCalcu());
        txtFmhCalcu.setDisabled(false);
        txtFmm.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmm());
        txtFmm.setDisabled(false);
        txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getFmmCalcu());
        txtFmmCalcu.setDisabled(false);
        txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getPorcenAdministracion());
        txtPorcenAdministracion.setDisabled(false);
        txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getPorcenImprevistos());
        txtPorcenImprevistos.setDisabled(false);
        txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getPorcenIvaSobreUtilidad());
        txtPorcenIvaSobreUtilidad.setDisabled(false);
        txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getPorcenUtilidad());
        txtPorcenUtilidad.setDisabled(false);
        txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcv());
        txtSubtotalCostoOcv.setDisabled(false);
        txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcvAdministracion());
        txtSubtotalCostoOcvAdministracion.setDisabled(false);
        txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcvImprevistos());
        txtSubtotalCostoOcvImprevistos.setDisabled(false);
        txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcvIvaEquipos());
        txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
        txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcvIvaSobreUtilidad());
        txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
        txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalCostoOcvUtilidad());
        txtSubtotalCostoOcvUtilidad.setDisabled(false);
        txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getSubtotalRecursos());
        txtSubtotalRecursos.setDisabled(false);
        txtTbiodigestorAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorAlturaDeExcavacionM());
        txtTbiodigestorAlturaDeExcavacionM.setDisabled(false);
        txtTbiodigestorAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorAlturaTotalM());
        txtTbiodigestorAlturaTotalM.setDisabled(false);
        txtTbiodigestorAnchoM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorAnchoM());
        txtTbiodigestorAnchoM.setDisabled(false);
        txtTbiodigestorAnchoMUnidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorAnchoMUnidad());
        txtTbiodigestorAnchoMUnidad.setDisabled(false);
        txtTbiodigestorCalculoDeArea.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorCalculoDeArea());
        txtTbiodigestorCalculoDeArea.setDisabled(false);
        txtTbiodigestorColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorColiformesFecalesUfc100Ml());
        txtTbiodigestorColiformesFecalesUfc100Ml.setDisabled(false);
        txtTbiodigestorDboMgL.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorDboMgL());
        txtTbiodigestorDboMgL.setDisabled(false);
        txtTbiodigestorDistanciaALinderos.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorDistanciaALinderos());
        txtTbiodigestorDistanciaALinderos.setDisabled(false);
        txtTbiodigestorDqoMgL.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorDqoMgL());
        txtTbiodigestorDqoMgL.setDisabled(false);
        txtTbiodigestorEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorEColiUfc100Ml());
        txtTbiodigestorEColiUfc100Ml.setDisabled(false);
        txtTbiodigestorEficienciaSedimentadorPrimario.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorEficienciaSedimentadorPrimario());
        txtTbiodigestorEficienciaSedimentadorPrimario.setDisabled(false);
        txtTbiodigestorEficienciaSedimentadorSecundario.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorEficienciaSedimentadorSecundario());
        txtTbiodigestorEficienciaSedimentadorSecundario.setDisabled(false);
        txtTbiodigestorEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorEspesorDeMurosM());
        txtTbiodigestorEspesorDeMurosM.setDisabled(false);
        txtTbiodigestorEspesorLosaM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorEspesorLosaM());
        txtTbiodigestorEspesorLosaM.setDisabled(false);
        txtTbiodigestorHuevosDeHelmintosHuevosLitro.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorHuevosDeHelmintosHuevosLitro());
        txtTbiodigestorHuevosDeHelmintosHuevosLitro.setDisabled(false);
        txtTbiodigestorLongitudM.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorLongitudM());
        txtTbiodigestorLongitudM.setDisabled(false);
        txtTbiodigestorLongitudMUnidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorLongitudMUnidad());
        txtTbiodigestorLongitudMUnidad.setDisabled(false);
        txtTbiodigestorNitogenoTotalMgL.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorNitogenoTotalMgL());
        txtTbiodigestorNitogenoTotalMgL.setDisabled(false);
        txtTbiodigestorNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorNumeroDeUnidades());
        txtTbiodigestorNumeroDeUnidades.setDisabled(false);
        txtTbiodigestorProfundidadUtilMUnidad.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorProfundidadUtilMUnidad());
        txtTbiodigestorProfundidadUtilMUnidad.setDisabled(false);
        txtTbiodigestorQLS.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorQLS());
        txtTbiodigestorQLS.setDisabled(false);
        txtTbiodigestorSprimarioConcentracionPorc.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSprimarioConcentracionPorc());
        txtTbiodigestorSprimarioConcentracionPorc.setDisabled(false);
        txtTbiodigestorSprimarioProduccionDeLodosKgDia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSprimarioProduccionDeLodosKgDia());
        txtTbiodigestorSprimarioProduccionDeLodosKgDia.setDisabled(false);
        txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSprimarioProduccionDeLodosM3Dia());
        txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setDisabled(false);
        txtTbiodigestorSsecundarioConcentracionPorc.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSsecundarioConcentracionPorc());
        txtTbiodigestorSsecundarioConcentracionPorc.setDisabled(false);
        txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSsecundarioProduccionDeLodosKgDia());
        txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setDisabled(false);
        txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSsecundarioProduccionDeLodosM3Dia());
        txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setDisabled(false);
        txtTbiodigestorSstMgL.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSstMgL());
        txtTbiodigestorSstMgL.setDisabled(false);
        txtTbiodigestorSulfatosMgL.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorSulfatosMgL());
        txtTbiodigestorSulfatosMgL.setDisabled(false);
        txtTbiodigestorTemperaturaC.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorTemperaturaC());
        txtTbiodigestorTemperaturaC.setDisabled(false);
        txtTbiodigestorTiempoDeDigestionAnaerobia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorTiempoDeDigestionAnaerobia());
        txtTbiodigestorTiempoDeDigestionAnaerobia.setDisabled(false);
        txtTbiodigestorTrh.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorTrh());
        txtTbiodigestorTrh.setDisabled(false);
        txtTbiodigestorVolumenDelTanqueDeBiodigestor.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTbiodigestorVolumenDelTanqueDeBiodigestor());
        txtTbiodigestorVolumenDelTanqueDeBiodigestor.setDisabled(false);
        txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTipoTecnologia());
        txtTipoTecnologia.setDisabled(false);
        txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTotalCostoOcvPrimerAnio());
        txtTotalCostoOcvPrimerAnio.setDisabled(false);
        txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTotalCostoOcvPrimerProyectado());
        txtTotalCostoOcvPrimerProyectado.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaTbiodigestor.getTecnologiaTratamientoAguaId());
        txtTecnologiaTratamientoAguaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaTbiodigestor == null) &&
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
            entity = new TecnologiaTratamientoAguaTbiodigestor();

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
            entity.setTbiodigestorAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtTbiodigestorAlturaDeExcavacionM));
            entity.setTbiodigestorAlturaTotalM(FacesUtils.checkDouble(
                    txtTbiodigestorAlturaTotalM));
            entity.setTbiodigestorAnchoM(FacesUtils.checkDouble(
                    txtTbiodigestorAnchoM));
            entity.setTbiodigestorAnchoMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorAnchoMUnidad));
            entity.setTbiodigestorCalculoDeArea(FacesUtils.checkDouble(
                    txtTbiodigestorCalculoDeArea));
            entity.setTbiodigestorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtTbiodigestorColiformesFecalesUfc100Ml));
            entity.setTbiodigestorDboMgL(FacesUtils.checkDouble(
                    txtTbiodigestorDboMgL));
            entity.setTbiodigestorDistanciaALinderos(FacesUtils.checkDouble(
                    txtTbiodigestorDistanciaALinderos));
            entity.setTbiodigestorDqoMgL(FacesUtils.checkDouble(
                    txtTbiodigestorDqoMgL));
            entity.setTbiodigestorEColiUfc100Ml(FacesUtils.checkDouble(
                    txtTbiodigestorEColiUfc100Ml));
            entity.setTbiodigestorEficienciaSedimentadorPrimario(FacesUtils.checkDouble(
                    txtTbiodigestorEficienciaSedimentadorPrimario));
            entity.setTbiodigestorEficienciaSedimentadorSecundario(FacesUtils.checkDouble(
                    txtTbiodigestorEficienciaSedimentadorSecundario));
            entity.setTbiodigestorEspesorDeMurosM(FacesUtils.checkDouble(
                    txtTbiodigestorEspesorDeMurosM));
            entity.setTbiodigestorEspesorLosaM(FacesUtils.checkDouble(
                    txtTbiodigestorEspesorLosaM));
            entity.setTbiodigestorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtTbiodigestorHuevosDeHelmintosHuevosLitro));
            entity.setTbiodigestorLongitudM(FacesUtils.checkDouble(
                    txtTbiodigestorLongitudM));
            entity.setTbiodigestorLongitudMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorLongitudMUnidad));
            entity.setTbiodigestorNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtTbiodigestorNitogenoTotalMgL));
            entity.setTbiodigestorNumeroDeUnidades(FacesUtils.checkDouble(
                    txtTbiodigestorNumeroDeUnidades));
            entity.setTbiodigestorProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorProfundidadUtilMUnidad));
            entity.setTbiodigestorQLS(FacesUtils.checkDouble(txtTbiodigestorQLS));
            entity.setTbiodigestorSprimarioConcentracionPorc(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioConcentracionPorc));
            entity.setTbiodigestorSprimarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSprimarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSsecundarioConcentracionPorc(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioConcentracionPorc));
            entity.setTbiodigestorSsecundarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSsecundarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSstMgL(FacesUtils.checkDouble(
                    txtTbiodigestorSstMgL));
            entity.setTbiodigestorSulfatosMgL(FacesUtils.checkDouble(
                    txtTbiodigestorSulfatosMgL));
            entity.setTbiodigestorTemperaturaC(FacesUtils.checkDouble(
                    txtTbiodigestorTemperaturaC));
            entity.setTbiodigestorTiempoDeDigestionAnaerobia(FacesUtils.checkDouble(
                    txtTbiodigestorTiempoDeDigestionAnaerobia));
            entity.setTbiodigestorTrh(FacesUtils.checkDouble(txtTbiodigestorTrh));
            entity.setTbiodigestorVolumenDelTanqueDeBiodigestor(FacesUtils.checkDouble(
                    txtTbiodigestorVolumenDelTanqueDeBiodigestor));
            entity.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
            entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            businessDelegator2View.saveTecnologiaTratamientoAguaTbiodigestor(entity);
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
                Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaTbiodigestor.getTecnologiaTratamientoAguaId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);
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
            entity.setTbiodigestorAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtTbiodigestorAlturaDeExcavacionM));
            entity.setTbiodigestorAlturaTotalM(FacesUtils.checkDouble(
                    txtTbiodigestorAlturaTotalM));
            entity.setTbiodigestorAnchoM(FacesUtils.checkDouble(
                    txtTbiodigestorAnchoM));
            entity.setTbiodigestorAnchoMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorAnchoMUnidad));
            entity.setTbiodigestorCalculoDeArea(FacesUtils.checkDouble(
                    txtTbiodigestorCalculoDeArea));
            entity.setTbiodigestorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtTbiodigestorColiformesFecalesUfc100Ml));
            entity.setTbiodigestorDboMgL(FacesUtils.checkDouble(
                    txtTbiodigestorDboMgL));
            entity.setTbiodigestorDistanciaALinderos(FacesUtils.checkDouble(
                    txtTbiodigestorDistanciaALinderos));
            entity.setTbiodigestorDqoMgL(FacesUtils.checkDouble(
                    txtTbiodigestorDqoMgL));
            entity.setTbiodigestorEColiUfc100Ml(FacesUtils.checkDouble(
                    txtTbiodigestorEColiUfc100Ml));
            entity.setTbiodigestorEficienciaSedimentadorPrimario(FacesUtils.checkDouble(
                    txtTbiodigestorEficienciaSedimentadorPrimario));
            entity.setTbiodigestorEficienciaSedimentadorSecundario(FacesUtils.checkDouble(
                    txtTbiodigestorEficienciaSedimentadorSecundario));
            entity.setTbiodigestorEspesorDeMurosM(FacesUtils.checkDouble(
                    txtTbiodigestorEspesorDeMurosM));
            entity.setTbiodigestorEspesorLosaM(FacesUtils.checkDouble(
                    txtTbiodigestorEspesorLosaM));
            entity.setTbiodigestorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtTbiodigestorHuevosDeHelmintosHuevosLitro));
            entity.setTbiodigestorLongitudM(FacesUtils.checkDouble(
                    txtTbiodigestorLongitudM));
            entity.setTbiodigestorLongitudMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorLongitudMUnidad));
            entity.setTbiodigestorNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtTbiodigestorNitogenoTotalMgL));
            entity.setTbiodigestorNumeroDeUnidades(FacesUtils.checkDouble(
                    txtTbiodigestorNumeroDeUnidades));
            entity.setTbiodigestorProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    txtTbiodigestorProfundidadUtilMUnidad));
            entity.setTbiodigestorQLS(FacesUtils.checkDouble(txtTbiodigestorQLS));
            entity.setTbiodigestorSprimarioConcentracionPorc(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioConcentracionPorc));
            entity.setTbiodigestorSprimarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSprimarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    txtTbiodigestorSprimarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSsecundarioConcentracionPorc(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioConcentracionPorc));
            entity.setTbiodigestorSsecundarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSsecundarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    txtTbiodigestorSsecundarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSstMgL(FacesUtils.checkDouble(
                    txtTbiodigestorSstMgL));
            entity.setTbiodigestorSulfatosMgL(FacesUtils.checkDouble(
                    txtTbiodigestorSulfatosMgL));
            entity.setTbiodigestorTemperaturaC(FacesUtils.checkDouble(
                    txtTbiodigestorTemperaturaC));
            entity.setTbiodigestorTiempoDeDigestionAnaerobia(FacesUtils.checkDouble(
                    txtTbiodigestorTiempoDeDigestionAnaerobia));
            entity.setTbiodigestorTrh(FacesUtils.checkDouble(txtTbiodigestorTrh));
            entity.setTbiodigestorVolumenDelTanqueDeBiodigestor(FacesUtils.checkDouble(
                    txtTbiodigestorVolumenDelTanqueDeBiodigestor));
            entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    txtTotalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            businessDelegator2View.updateTecnologiaTratamientoAguaTbiodigestor(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaTbiodigestor = (TecnologiaTratamientoAguaTbiodigestorDTO) (evt.getComponent()
                                                                                                           .getAttributes()
                                                                                                           .get("selectedTecnologiaTratamientoAguaTbiodigestor"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaTbiodigestor.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegator2View.deleteTecnologiaTratamientoAguaTbiodigestor(entity);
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
            selectedTecnologiaTratamientoAguaTbiodigestor = (TecnologiaTratamientoAguaTbiodigestorDTO) (evt.getComponent()
                                                                                                           .getAttributes()
                                                                                                           .get("selectedTecnologiaTratamientoAguaTbiodigestor"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaTbiodigestor.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaTbiodigestor(entity);
            data.remove(selectedTecnologiaTratamientoAguaTbiodigestor);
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
        Double subtotalCostoOcv, Double subtotalCostoOcvAdministracion,
        Double subtotalCostoOcvImprevistos, Double subtotalCostoOcvIvaEquipos,
        Double subtotalCostoOcvIvaSobreUtilidad,
        Double subtotalCostoOcvUtilidad, Double subtotalRecursos,
        Double tbiodigestorAlturaDeExcavacionM,
        Double tbiodigestorAlturaTotalM, Double tbiodigestorAnchoM,
        Double tbiodigestorAnchoMUnidad, Double tbiodigestorCalculoDeArea,
        Double tbiodigestorColiformesFecalesUfc100Ml,
        Double tbiodigestorDboMgL, Double tbiodigestorDistanciaALinderos,
        Double tbiodigestorDqoMgL, Double tbiodigestorEColiUfc100Ml,
        Double tbiodigestorEficienciaSedimentadorPrimario,
        Double tbiodigestorEficienciaSedimentadorSecundario,
        Double tbiodigestorEspesorDeMurosM, Double tbiodigestorEspesorLosaM,
        Double tbiodigestorHuevosDeHelmintosHuevosLitro,
        Double tbiodigestorLongitudM, Double tbiodigestorLongitudMUnidad,
        Double tbiodigestorNitogenoTotalMgL,
        Double tbiodigestorNumeroDeUnidades,
        Double tbiodigestorProfundidadUtilMUnidad, Double tbiodigestorQLS,
        Double tbiodigestorSprimarioConcentracionPorc,
        Double tbiodigestorSprimarioProduccionDeLodosKgDia,
        Double tbiodigestorSprimarioProduccionDeLodosM3Dia,
        Double tbiodigestorSsecundarioConcentracionPorc,
        Double tbiodigestorSsecundarioProduccionDeLodosKgDia,
        Double tbiodigestorSsecundarioProduccionDeLodosM3Dia,
        Double tbiodigestorSstMgL, Double tbiodigestorSulfatosMgL,
        Double tbiodigestorTemperaturaC,
        Double tbiodigestorTiempoDeDigestionAnaerobia, Double tbiodigestorTrh,
        Double tbiodigestorVolumenDelTanqueDeBiodigestor,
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
            entity.setTbiodigestorAlturaDeExcavacionM(FacesUtils.checkDouble(
                    tbiodigestorAlturaDeExcavacionM));
            entity.setTbiodigestorAlturaTotalM(FacesUtils.checkDouble(
                    tbiodigestorAlturaTotalM));
            entity.setTbiodigestorAnchoM(FacesUtils.checkDouble(
                    tbiodigestorAnchoM));
            entity.setTbiodigestorAnchoMUnidad(FacesUtils.checkDouble(
                    tbiodigestorAnchoMUnidad));
            entity.setTbiodigestorCalculoDeArea(FacesUtils.checkDouble(
                    tbiodigestorCalculoDeArea));
            entity.setTbiodigestorColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    tbiodigestorColiformesFecalesUfc100Ml));
            entity.setTbiodigestorDboMgL(FacesUtils.checkDouble(
                    tbiodigestorDboMgL));
            entity.setTbiodigestorDistanciaALinderos(FacesUtils.checkDouble(
                    tbiodigestorDistanciaALinderos));
            entity.setTbiodigestorDqoMgL(FacesUtils.checkDouble(
                    tbiodigestorDqoMgL));
            entity.setTbiodigestorEColiUfc100Ml(FacesUtils.checkDouble(
                    tbiodigestorEColiUfc100Ml));
            entity.setTbiodigestorEficienciaSedimentadorPrimario(FacesUtils.checkDouble(
                    tbiodigestorEficienciaSedimentadorPrimario));
            entity.setTbiodigestorEficienciaSedimentadorSecundario(FacesUtils.checkDouble(
                    tbiodigestorEficienciaSedimentadorSecundario));
            entity.setTbiodigestorEspesorDeMurosM(FacesUtils.checkDouble(
                    tbiodigestorEspesorDeMurosM));
            entity.setTbiodigestorEspesorLosaM(FacesUtils.checkDouble(
                    tbiodigestorEspesorLosaM));
            entity.setTbiodigestorHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    tbiodigestorHuevosDeHelmintosHuevosLitro));
            entity.setTbiodigestorLongitudM(FacesUtils.checkDouble(
                    tbiodigestorLongitudM));
            entity.setTbiodigestorLongitudMUnidad(FacesUtils.checkDouble(
                    tbiodigestorLongitudMUnidad));
            entity.setTbiodigestorNitogenoTotalMgL(FacesUtils.checkDouble(
                    tbiodigestorNitogenoTotalMgL));
            entity.setTbiodigestorNumeroDeUnidades(FacesUtils.checkDouble(
                    tbiodigestorNumeroDeUnidades));
            entity.setTbiodigestorProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    tbiodigestorProfundidadUtilMUnidad));
            entity.setTbiodigestorQLS(FacesUtils.checkDouble(tbiodigestorQLS));
            entity.setTbiodigestorSprimarioConcentracionPorc(FacesUtils.checkDouble(
                    tbiodigestorSprimarioConcentracionPorc));
            entity.setTbiodigestorSprimarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    tbiodigestorSprimarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSprimarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    tbiodigestorSprimarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSsecundarioConcentracionPorc(FacesUtils.checkDouble(
                    tbiodigestorSsecundarioConcentracionPorc));
            entity.setTbiodigestorSsecundarioProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    tbiodigestorSsecundarioProduccionDeLodosKgDia));
            entity.setTbiodigestorSsecundarioProduccionDeLodosM3Dia(FacesUtils.checkDouble(
                    tbiodigestorSsecundarioProduccionDeLodosM3Dia));
            entity.setTbiodigestorSstMgL(FacesUtils.checkDouble(
                    tbiodigestorSstMgL));
            entity.setTbiodigestorSulfatosMgL(FacesUtils.checkDouble(
                    tbiodigestorSulfatosMgL));
            entity.setTbiodigestorTemperaturaC(FacesUtils.checkDouble(
                    tbiodigestorTemperaturaC));
            entity.setTbiodigestorTiempoDeDigestionAnaerobia(FacesUtils.checkDouble(
                    tbiodigestorTiempoDeDigestionAnaerobia));
            entity.setTbiodigestorTrh(FacesUtils.checkDouble(tbiodigestorTrh));
            entity.setTbiodigestorVolumenDelTanqueDeBiodigestor(FacesUtils.checkDouble(
                    tbiodigestorVolumenDelTanqueDeBiodigestor));
            entity.setTipoTecnologia(FacesUtils.checkString(tipoTecnologia));
            entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(
                    totalCostoOcvPrimerAnio));
            entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(
                    totalCostoOcvPrimerProyectado));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
            businessDelegator2View.updateTecnologiaTratamientoAguaTbiodigestor(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaTbiodigestorView").requestRender();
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

    public InputText getTxtTbiodigestorAlturaDeExcavacionM() {
        return txtTbiodigestorAlturaDeExcavacionM;
    }

    public void setTxtTbiodigestorAlturaDeExcavacionM(
        InputText txtTbiodigestorAlturaDeExcavacionM) {
        this.txtTbiodigestorAlturaDeExcavacionM = txtTbiodigestorAlturaDeExcavacionM;
    }

    public InputText getTxtTbiodigestorAlturaTotalM() {
        return txtTbiodigestorAlturaTotalM;
    }

    public void setTxtTbiodigestorAlturaTotalM(
        InputText txtTbiodigestorAlturaTotalM) {
        this.txtTbiodigestorAlturaTotalM = txtTbiodigestorAlturaTotalM;
    }

    public InputText getTxtTbiodigestorAnchoM() {
        return txtTbiodigestorAnchoM;
    }

    public void setTxtTbiodigestorAnchoM(InputText txtTbiodigestorAnchoM) {
        this.txtTbiodigestorAnchoM = txtTbiodigestorAnchoM;
    }

    public InputText getTxtTbiodigestorAnchoMUnidad() {
        return txtTbiodigestorAnchoMUnidad;
    }

    public void setTxtTbiodigestorAnchoMUnidad(
        InputText txtTbiodigestorAnchoMUnidad) {
        this.txtTbiodigestorAnchoMUnidad = txtTbiodigestorAnchoMUnidad;
    }

    public InputText getTxtTbiodigestorCalculoDeArea() {
        return txtTbiodigestorCalculoDeArea;
    }

    public void setTxtTbiodigestorCalculoDeArea(
        InputText txtTbiodigestorCalculoDeArea) {
        this.txtTbiodigestorCalculoDeArea = txtTbiodigestorCalculoDeArea;
    }

    public InputText getTxtTbiodigestorColiformesFecalesUfc100Ml() {
        return txtTbiodigestorColiformesFecalesUfc100Ml;
    }

    public void setTxtTbiodigestorColiformesFecalesUfc100Ml(
        InputText txtTbiodigestorColiformesFecalesUfc100Ml) {
        this.txtTbiodigestorColiformesFecalesUfc100Ml = txtTbiodigestorColiformesFecalesUfc100Ml;
    }

    public InputText getTxtTbiodigestorDboMgL() {
        return txtTbiodigestorDboMgL;
    }

    public void setTxtTbiodigestorDboMgL(InputText txtTbiodigestorDboMgL) {
        this.txtTbiodigestorDboMgL = txtTbiodigestorDboMgL;
    }

    public InputText getTxtTbiodigestorDistanciaALinderos() {
        return txtTbiodigestorDistanciaALinderos;
    }

    public void setTxtTbiodigestorDistanciaALinderos(
        InputText txtTbiodigestorDistanciaALinderos) {
        this.txtTbiodigestorDistanciaALinderos = txtTbiodigestorDistanciaALinderos;
    }

    public InputText getTxtTbiodigestorDqoMgL() {
        return txtTbiodigestorDqoMgL;
    }

    public void setTxtTbiodigestorDqoMgL(InputText txtTbiodigestorDqoMgL) {
        this.txtTbiodigestorDqoMgL = txtTbiodigestorDqoMgL;
    }

    public InputText getTxtTbiodigestorEColiUfc100Ml() {
        return txtTbiodigestorEColiUfc100Ml;
    }

    public void setTxtTbiodigestorEColiUfc100Ml(
        InputText txtTbiodigestorEColiUfc100Ml) {
        this.txtTbiodigestorEColiUfc100Ml = txtTbiodigestorEColiUfc100Ml;
    }

    public InputText getTxtTbiodigestorEficienciaSedimentadorPrimario() {
        return txtTbiodigestorEficienciaSedimentadorPrimario;
    }

    public void setTxtTbiodigestorEficienciaSedimentadorPrimario(
        InputText txtTbiodigestorEficienciaSedimentadorPrimario) {
        this.txtTbiodigestorEficienciaSedimentadorPrimario = txtTbiodigestorEficienciaSedimentadorPrimario;
    }

    public InputText getTxtTbiodigestorEficienciaSedimentadorSecundario() {
        return txtTbiodigestorEficienciaSedimentadorSecundario;
    }

    public void setTxtTbiodigestorEficienciaSedimentadorSecundario(
        InputText txtTbiodigestorEficienciaSedimentadorSecundario) {
        this.txtTbiodigestorEficienciaSedimentadorSecundario = txtTbiodigestorEficienciaSedimentadorSecundario;
    }

    public InputText getTxtTbiodigestorEspesorDeMurosM() {
        return txtTbiodigestorEspesorDeMurosM;
    }

    public void setTxtTbiodigestorEspesorDeMurosM(
        InputText txtTbiodigestorEspesorDeMurosM) {
        this.txtTbiodigestorEspesorDeMurosM = txtTbiodigestorEspesorDeMurosM;
    }

    public InputText getTxtTbiodigestorEspesorLosaM() {
        return txtTbiodigestorEspesorLosaM;
    }

    public void setTxtTbiodigestorEspesorLosaM(
        InputText txtTbiodigestorEspesorLosaM) {
        this.txtTbiodigestorEspesorLosaM = txtTbiodigestorEspesorLosaM;
    }

    public InputText getTxtTbiodigestorHuevosDeHelmintosHuevosLitro() {
        return txtTbiodigestorHuevosDeHelmintosHuevosLitro;
    }

    public void setTxtTbiodigestorHuevosDeHelmintosHuevosLitro(
        InputText txtTbiodigestorHuevosDeHelmintosHuevosLitro) {
        this.txtTbiodigestorHuevosDeHelmintosHuevosLitro = txtTbiodigestorHuevosDeHelmintosHuevosLitro;
    }

    public InputText getTxtTbiodigestorLongitudM() {
        return txtTbiodigestorLongitudM;
    }

    public void setTxtTbiodigestorLongitudM(InputText txtTbiodigestorLongitudM) {
        this.txtTbiodigestorLongitudM = txtTbiodigestorLongitudM;
    }

    public InputText getTxtTbiodigestorLongitudMUnidad() {
        return txtTbiodigestorLongitudMUnidad;
    }

    public void setTxtTbiodigestorLongitudMUnidad(
        InputText txtTbiodigestorLongitudMUnidad) {
        this.txtTbiodigestorLongitudMUnidad = txtTbiodigestorLongitudMUnidad;
    }

    public InputText getTxtTbiodigestorNitogenoTotalMgL() {
        return txtTbiodigestorNitogenoTotalMgL;
    }

    public void setTxtTbiodigestorNitogenoTotalMgL(
        InputText txtTbiodigestorNitogenoTotalMgL) {
        this.txtTbiodigestorNitogenoTotalMgL = txtTbiodigestorNitogenoTotalMgL;
    }

    public InputText getTxtTbiodigestorNumeroDeUnidades() {
        return txtTbiodigestorNumeroDeUnidades;
    }

    public void setTxtTbiodigestorNumeroDeUnidades(
        InputText txtTbiodigestorNumeroDeUnidades) {
        this.txtTbiodigestorNumeroDeUnidades = txtTbiodigestorNumeroDeUnidades;
    }

    public InputText getTxtTbiodigestorProfundidadUtilMUnidad() {
        return txtTbiodigestorProfundidadUtilMUnidad;
    }

    public void setTxtTbiodigestorProfundidadUtilMUnidad(
        InputText txtTbiodigestorProfundidadUtilMUnidad) {
        this.txtTbiodigestorProfundidadUtilMUnidad = txtTbiodigestorProfundidadUtilMUnidad;
    }

    public InputText getTxtTbiodigestorQLS() {
        return txtTbiodigestorQLS;
    }

    public void setTxtTbiodigestorQLS(InputText txtTbiodigestorQLS) {
        this.txtTbiodigestorQLS = txtTbiodigestorQLS;
    }

    public InputText getTxtTbiodigestorSprimarioConcentracionPorc() {
        return txtTbiodigestorSprimarioConcentracionPorc;
    }

    public void setTxtTbiodigestorSprimarioConcentracionPorc(
        InputText txtTbiodigestorSprimarioConcentracionPorc) {
        this.txtTbiodigestorSprimarioConcentracionPorc = txtTbiodigestorSprimarioConcentracionPorc;
    }

    public InputText getTxtTbiodigestorSprimarioProduccionDeLodosKgDia() {
        return txtTbiodigestorSprimarioProduccionDeLodosKgDia;
    }

    public void setTxtTbiodigestorSprimarioProduccionDeLodosKgDia(
        InputText txtTbiodigestorSprimarioProduccionDeLodosKgDia) {
        this.txtTbiodigestorSprimarioProduccionDeLodosKgDia = txtTbiodigestorSprimarioProduccionDeLodosKgDia;
    }

    public InputText getTxtTbiodigestorSprimarioProduccionDeLodosM3Dia() {
        return txtTbiodigestorSprimarioProduccionDeLodosM3Dia;
    }

    public void setTxtTbiodigestorSprimarioProduccionDeLodosM3Dia(
        InputText txtTbiodigestorSprimarioProduccionDeLodosM3Dia) {
        this.txtTbiodigestorSprimarioProduccionDeLodosM3Dia = txtTbiodigestorSprimarioProduccionDeLodosM3Dia;
    }

    public InputText getTxtTbiodigestorSsecundarioConcentracionPorc() {
        return txtTbiodigestorSsecundarioConcentracionPorc;
    }

    public void setTxtTbiodigestorSsecundarioConcentracionPorc(
        InputText txtTbiodigestorSsecundarioConcentracionPorc) {
        this.txtTbiodigestorSsecundarioConcentracionPorc = txtTbiodigestorSsecundarioConcentracionPorc;
    }

    public InputText getTxtTbiodigestorSsecundarioProduccionDeLodosKgDia() {
        return txtTbiodigestorSsecundarioProduccionDeLodosKgDia;
    }

    public void setTxtTbiodigestorSsecundarioProduccionDeLodosKgDia(
        InputText txtTbiodigestorSsecundarioProduccionDeLodosKgDia) {
        this.txtTbiodigestorSsecundarioProduccionDeLodosKgDia = txtTbiodigestorSsecundarioProduccionDeLodosKgDia;
    }

    public InputText getTxtTbiodigestorSsecundarioProduccionDeLodosM3Dia() {
        return txtTbiodigestorSsecundarioProduccionDeLodosM3Dia;
    }

    public void setTxtTbiodigestorSsecundarioProduccionDeLodosM3Dia(
        InputText txtTbiodigestorSsecundarioProduccionDeLodosM3Dia) {
        this.txtTbiodigestorSsecundarioProduccionDeLodosM3Dia = txtTbiodigestorSsecundarioProduccionDeLodosM3Dia;
    }

    public InputText getTxtTbiodigestorSstMgL() {
        return txtTbiodigestorSstMgL;
    }

    public void setTxtTbiodigestorSstMgL(InputText txtTbiodigestorSstMgL) {
        this.txtTbiodigestorSstMgL = txtTbiodigestorSstMgL;
    }

    public InputText getTxtTbiodigestorSulfatosMgL() {
        return txtTbiodigestorSulfatosMgL;
    }

    public void setTxtTbiodigestorSulfatosMgL(
        InputText txtTbiodigestorSulfatosMgL) {
        this.txtTbiodigestorSulfatosMgL = txtTbiodigestorSulfatosMgL;
    }

    public InputText getTxtTbiodigestorTemperaturaC() {
        return txtTbiodigestorTemperaturaC;
    }

    public void setTxtTbiodigestorTemperaturaC(
        InputText txtTbiodigestorTemperaturaC) {
        this.txtTbiodigestorTemperaturaC = txtTbiodigestorTemperaturaC;
    }

    public InputText getTxtTbiodigestorTiempoDeDigestionAnaerobia() {
        return txtTbiodigestorTiempoDeDigestionAnaerobia;
    }

    public void setTxtTbiodigestorTiempoDeDigestionAnaerobia(
        InputText txtTbiodigestorTiempoDeDigestionAnaerobia) {
        this.txtTbiodigestorTiempoDeDigestionAnaerobia = txtTbiodigestorTiempoDeDigestionAnaerobia;
    }

    public InputText getTxtTbiodigestorTrh() {
        return txtTbiodigestorTrh;
    }

    public void setTxtTbiodigestorTrh(InputText txtTbiodigestorTrh) {
        this.txtTbiodigestorTrh = txtTbiodigestorTrh;
    }

    public InputText getTxtTbiodigestorVolumenDelTanqueDeBiodigestor() {
        return txtTbiodigestorVolumenDelTanqueDeBiodigestor;
    }

    public void setTxtTbiodigestorVolumenDelTanqueDeBiodigestor(
        InputText txtTbiodigestorVolumenDelTanqueDeBiodigestor) {
        this.txtTbiodigestorVolumenDelTanqueDeBiodigestor = txtTbiodigestorVolumenDelTanqueDeBiodigestor;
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

    public List<TecnologiaTratamientoAguaTbiodigestorDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaTbiodigestor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaTbiodigestorDTO> tecnologiaTratamientoAguaTbiodigestorDTO) {
        this.data = tecnologiaTratamientoAguaTbiodigestorDTO;
    }

    public TecnologiaTratamientoAguaTbiodigestorDTO getSelectedTecnologiaTratamientoAguaTbiodigestor() {
        return selectedTecnologiaTratamientoAguaTbiodigestor;
    }

    public void setSelectedTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestorDTO tecnologiaTratamientoAguaTbiodigestor) {
        this.selectedTecnologiaTratamientoAguaTbiodigestor = tecnologiaTratamientoAguaTbiodigestor;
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
