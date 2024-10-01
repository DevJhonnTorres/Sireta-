package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaLodosActivadosDTO;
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
public class TecnologiaTratamientoAguaLodosActivadosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaLodosActivadosView.class);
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
    private InputText txtLactivadosAlturaDeExcavacionM;
    private InputText txtLactivadosAlturaTotalM;
    private InputText txtLactivadosAnchoM;
    private InputText txtLactivadosAnchoMUnidad;
    private InputText txtLactivadosAreaM2;
    private InputText txtLactivadosCalculoDeArea;
    private InputText txtLactivadosColiformesFecalesUfc100Ml;
    private InputText txtLactivadosDboMgL;
    private InputText txtLactivadosDistanciaALinderos;
    private InputText txtLactivadosDqoMgL;
    private InputText txtLactivadosEColiUfc100Ml;
    private InputText txtLactivadosEspesorDeMurosM;
    private InputText txtLactivadosEspesorLosaM;
    private InputText txtLactivadosHuevosDeHelmintosHuevosLitro;
    private InputText txtLactivadosLongitudM;
    private InputText txtLactivadosLongitudMUnidad;
    private InputText txtLactivadosNitogenoTotalMgL;
    private InputText txtLactivadosNumeroDeUnidades;
    private InputText txtLactivadosProduccionDeLodosKgDia;
    private InputText txtLactivadosProfundidadUtilMUnidad;
    private InputText txtLactivadosQLS;
    private InputText txtLactivadosRelacAMReco0204;
    private InputText txtLactivadosSstMgL;
    private InputText txtLactivadosSulfatosMgL;
    private InputText txtLactivadosTemperaturaC;
    private InputText txtLactivadosTrh;
    private InputText txtLactivadosVolumenDelTanqueDeAeracion;
    private InputText txtLactivadosXvMgLSsvlmRecom15003000;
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
    private List<TecnologiaTratamientoAguaLodosActivadosDTO> data;
    private TecnologiaTratamientoAguaLodosActivadosDTO selectedTecnologiaTratamientoAguaLodosActivados;
    private TecnologiaTratamientoAguaLodosActivados entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaLodosActivadosView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaLodosActivadosDTO tecnologiaTratamientoAguaLodosActivadosDTO =
                (TecnologiaTratamientoAguaLodosActivadosDTO) e.getObject();

            if (txtAlternativaStaId == null) {
                txtAlternativaStaId = new InputText();
            }

            txtAlternativaStaId.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getAlternativaStaId());

            if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
                txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
            }

            txtApdcColiformesFecalesPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcColiformesFecalesPercapitaUfchabdia());

            if (txtApdcDbo5PercapitaKghabdia == null) {
                txtApdcDbo5PercapitaKghabdia = new InputText();
            }

            txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcDbo5PercapitaKghabdia());

            if (txtApdcDqoPercapitaKghabdia == null) {
                txtApdcDqoPercapitaKghabdia = new InputText();
            }

            txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcDqoPercapitaKghabdia());

            if (txtApdcEcoliPercapitaUfchabdia == null) {
                txtApdcEcoliPercapitaUfchabdia = new InputText();
            }

            txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcEcoliPercapitaUfchabdia());

            if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
                txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
            }

            txtApdcHuevosHelmintosPercapitaHuevosl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcHuevosHelmintosPercapitaHuevosl());

            if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
                txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
            }

            txtApdcNitrogenoTotalPercapitaKghabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcNitrogenoTotalPercapitaKghabdia());

            if (txtApdcSstPercapitaKghabdia == null) {
                txtApdcSstPercapitaKghabdia = new InputText();
            }

            txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcSstPercapitaKghabdia());

            if (txtApdcSulfatosPercapitaKghabdia == null) {
                txtApdcSulfatosPercapitaKghabdia = new InputText();
            }

            txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getApdcSulfatosPercapitaKghabdia());

            if (txtCalculoAreaFinal == null) {
                txtCalculoAreaFinal = new InputText();
            }

            txtCalculoAreaFinal.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCalculoAreaFinal());

            if (txtCaudalMaximoDiario == null) {
                txtCaudalMaximoDiario = new InputText();
            }

            txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCaudalMaximoDiario());

            if (txtCaudalMaximoHorario == null) {
                txtCaudalMaximoHorario = new InputText();
            }

            txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCaudalMaximoHorario());

            if (txtCaudalMaximoMensual == null) {
                txtCaudalMaximoMensual = new InputText();
            }

            txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCaudalMaximoMensual());

            if (txtCcddDbo5AfluenteKgdia == null) {
                txtCcddDbo5AfluenteKgdia = new InputText();
            }

            txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCcddDbo5AfluenteKgdia());

            if (txtCcddDqoAfluenteKgdia == null) {
                txtCcddDqoAfluenteKgdia = new InputText();
            }

            txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCcddDqoAfluenteKgdia());

            if (txtCcddSstAfluenteKgdia == null) {
                txtCcddSstAfluenteKgdia = new InputText();
            }

            txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCcddSstAfluenteKgdia());

            if (txtCcddTaTemperaturaAmbienteoc == null) {
                txtCcddTaTemperaturaAmbienteoc = new InputText();
            }

            txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCcddTaTemperaturaAmbienteoc());

            if (txtCcddTitemperaturaAfluenteoc == null) {
                txtCcddTitemperaturaAfluenteoc = new InputText();
            }

            txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCcddTitemperaturaAfluenteoc());

            if (txtCdaColiformesFecalesUfc100ml == null) {
                txtCdaColiformesFecalesUfc100ml = new InputText();
            }

            txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaColiformesFecalesUfc100ml());

            if (txtCdaDbomgl == null) {
                txtCdaDbomgl = new InputText();
            }

            txtCdaDbomgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaDbomgl());

            if (txtCdaDqomlg == null) {
                txtCdaDqomlg = new InputText();
            }

            txtCdaDqomlg.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaDqomlg());

            if (txtCdaEcoliUfc100Ml == null) {
                txtCdaEcoliUfc100Ml = new InputText();
            }

            txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaEcoliUfc100Ml());

            if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
                txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
            }

            txtCdaHuevosDeHelmintosHuevoslitro.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaHuevosDeHelmintosHuevoslitro());

            if (txtCdaNitrogenoTotalmgl == null) {
                txtCdaNitrogenoTotalmgl = new InputText();
            }

            txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaNitrogenoTotalmgl());

            if (txtCdaPh == null) {
                txtCdaPh = new InputText();
            }

            txtCdaPh.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaPh());

            if (txtCdaSstmgl == null) {
                txtCdaSstmgl = new InputText();
            }

            txtCdaSstmgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaSstmgl());

            if (txtCdaSulfatosmgl == null) {
                txtCdaSulfatosmgl = new InputText();
            }

            txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaSulfatosmgl());

            if (txtCdaTemperatura == null) {
                txtCdaTemperatura = new InputText();
            }

            txtCdaTemperatura.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCdaTemperatura());

            if (txtCompania == null) {
                txtCompania = new InputText();
            }

            txtCompania.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getCompania());

            if (txtDdAniocenso == null) {
                txtDdAniocenso = new InputText();
            }

            txtDdAniocenso.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdAniocenso());

            if (txtDdAreaComercial == null) {
                txtDdAreaComercial = new InputText();
            }

            txtDdAreaComercial.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdAreaComercial());

            if (txtDdAreaIndustrial == null) {
                txtDdAreaIndustrial = new InputText();
            }

            txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdAreaIndustrial());

            if (txtDdAreaInfiltracionHas == null) {
                txtDdAreaInfiltracionHas = new InputText();
            }

            txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdAreaInfiltracionHas());

            if (txtDdAreaInstitucionales == null) {
                txtDdAreaInstitucionales = new InputText();
            }

            txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdAreaInstitucionales());

            if (txtDdCaudalDeAguasResidualesComerciales == null) {
                txtDdCaudalDeAguasResidualesComerciales = new InputText();
            }

            txtDdCaudalDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalDeAguasResidualesComerciales());

            if (txtDdCaudalDeAguasResidualesDomesticas == null) {
                txtDdCaudalDeAguasResidualesDomesticas = new InputText();
            }

            txtDdCaudalDeAguasResidualesDomesticas.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalDeAguasResidualesDomesticas());

            if (txtDdCaudalDeAguasResidualesIndustriales == null) {
                txtDdCaudalDeAguasResidualesIndustriales = new InputText();
            }

            txtDdCaudalDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalDeAguasResidualesIndustriales());

            if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
                txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdCaudalDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalDeAguasResidualesInstitucionales());

            if (txtDdCaudalDeInfiltracionLs == null) {
                txtDdCaudalDeInfiltracionLs = new InputText();
            }

            txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalDeInfiltracionLs());

            if (txtDdCaudalTotalDeAguasResiduales == null) {
                txtDdCaudalTotalDeAguasResiduales = new InputText();
            }

            txtDdCaudalTotalDeAguasResiduales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCaudalTotalDeAguasResiduales());

            if (txtDdCenso2018 == null) {
                txtDdCenso2018 = new InputText();
            }

            txtDdCenso2018.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCenso2018());

            if (txtDdCoberturaDeAlcantarillado == null) {
                txtDdCoberturaDeAlcantarillado = new InputText();
            }

            txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdCoberturaDeAlcantarillado());

            if (txtDdDotacionNeta == null) {
                txtDdDotacionNeta = new InputText();
            }

            txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdDotacionNeta());

            if (txtDdFactorDeRetorno == null) {
                txtDdFactorDeRetorno = new InputText();
            }

            txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdFactorDeRetorno());

            if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
                txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesComerciales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdFactorProduccionDeAguasResidualesComerciales());

            if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
                txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

            if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
                txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
            }

            txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

            if (txtDdInfiltracionLshas == null) {
                txtDdInfiltracionLshas = new InputText();
            }

            txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdInfiltracionLshas());

            if (txtDdMunicipio == null) {
                txtDdMunicipio = new InputText();
            }

            txtDdMunicipio.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdMunicipio());

            if (txtDdNumeroDeHabitantesPorVivienda == null) {
                txtDdNumeroDeHabitantesPorVivienda = new InputText();
            }

            txtDdNumeroDeHabitantesPorVivienda.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdNumeroDeHabitantesPorVivienda());

            if (txtDdNumeroDeUsuarios == null) {
                txtDdNumeroDeUsuarios = new InputText();
            }

            txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdNumeroDeUsuarios());

            if (txtDdPeriodoDeDisenio == null) {
                txtDdPeriodoDeDisenio = new InputText();
            }

            txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdPeriodoDeDisenio());

            if (txtDdPlanta == null) {
                txtDdPlanta = new InputText();
            }

            txtDdPlanta.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdPlanta());

            if (txtDdPoblacionActual == null) {
                txtDdPoblacionActual = new InputText();
            }

            txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdPoblacionActual());

            if (txtDdPoblacionEsperada == null) {
                txtDdPoblacionEsperada = new InputText();
            }

            txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdPoblacionEsperada());

            if (txtDdQmedioLs == null) {
                txtDdQmedioLs = new InputText();
            }

            txtDdQmedioLs.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdQmedioLs());

            if (txtDdTasaGeometrica == null) {
                txtDdTasaGeometrica = new InputText();
            }

            txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdTasaGeometrica());

            if (txtDdcCaudalDeCadaReactor == null) {
                txtDdcCaudalDeCadaReactor = new InputText();
            }

            txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcCaudalDeCadaReactor());

            if (txtDdcCaudalDeDiseniols == null) {
                txtDdcCaudalDeDiseniols = new InputText();
            }

            txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcCaudalDeDiseniols());

            if (txtDdcCaudalMaximols == null) {
                txtDdcCaudalMaximols = new InputText();
            }

            txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcCaudalMaximols());

            if (txtDdcCaudalMediols == null) {
                txtDdcCaudalMediols = new InputText();
            }

            txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcCaudalMediols());

            if (txtDdcDboMgl == null) {
                txtDdcDboMgl = new InputText();
            }

            txtDdcDboMgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcDboMgl());

            if (txtDdcDqoMgl == null) {
                txtDdcDqoMgl = new InputText();
            }

            txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcDqoMgl());

            if (txtDdcNumeroDeUnidades == null) {
                txtDdcNumeroDeUnidades = new InputText();
            }

            txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcNumeroDeUnidades());

            if (txtDdcSstMgl == null) {
                txtDdcSstMgl = new InputText();
            }

            txtDdcSstMgl.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDdcSstMgl());

            if (txtDistanciaLinderosParaarea == null) {
                txtDistanciaLinderosParaarea = new InputText();
            }

            txtDistanciaLinderosParaarea.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getDistanciaLinderosParaarea());

            if (txtEstado == null) {
                txtEstado = new InputText();
            }

            txtEstado.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getEstado());

            if (txtFmd == null) {
                txtFmd = new InputText();
            }

            txtFmd.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmd());

            if (txtFmdCalcu == null) {
                txtFmdCalcu = new InputText();
            }

            txtFmdCalcu.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmdCalcu());

            if (txtFmh == null) {
                txtFmh = new InputText();
            }

            txtFmh.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmh());

            if (txtFmhCalcu == null) {
                txtFmhCalcu = new InputText();
            }

            txtFmhCalcu.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmhCalcu());

            if (txtFmm == null) {
                txtFmm = new InputText();
            }

            txtFmm.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmm());

            if (txtFmmCalcu == null) {
                txtFmmCalcu = new InputText();
            }

            txtFmmCalcu.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFmmCalcu());

            if (txtLactivadosAlturaDeExcavacionM == null) {
                txtLactivadosAlturaDeExcavacionM = new InputText();
            }

            txtLactivadosAlturaDeExcavacionM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosAlturaDeExcavacionM());

            if (txtLactivadosAlturaTotalM == null) {
                txtLactivadosAlturaTotalM = new InputText();
            }

            txtLactivadosAlturaTotalM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosAlturaTotalM());

            if (txtLactivadosAnchoM == null) {
                txtLactivadosAnchoM = new InputText();
            }

            txtLactivadosAnchoM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosAnchoM());

            if (txtLactivadosAnchoMUnidad == null) {
                txtLactivadosAnchoMUnidad = new InputText();
            }

            txtLactivadosAnchoMUnidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosAnchoMUnidad());

            if (txtLactivadosAreaM2 == null) {
                txtLactivadosAreaM2 = new InputText();
            }

            txtLactivadosAreaM2.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosAreaM2());

            if (txtLactivadosCalculoDeArea == null) {
                txtLactivadosCalculoDeArea = new InputText();
            }

            txtLactivadosCalculoDeArea.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosCalculoDeArea());

            if (txtLactivadosColiformesFecalesUfc100Ml == null) {
                txtLactivadosColiformesFecalesUfc100Ml = new InputText();
            }

            txtLactivadosColiformesFecalesUfc100Ml.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosColiformesFecalesUfc100Ml());

            if (txtLactivadosDboMgL == null) {
                txtLactivadosDboMgL = new InputText();
            }

            txtLactivadosDboMgL.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosDboMgL());

            if (txtLactivadosDistanciaALinderos == null) {
                txtLactivadosDistanciaALinderos = new InputText();
            }

            txtLactivadosDistanciaALinderos.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosDistanciaALinderos());

            if (txtLactivadosDqoMgL == null) {
                txtLactivadosDqoMgL = new InputText();
            }

            txtLactivadosDqoMgL.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosDqoMgL());

            if (txtLactivadosEColiUfc100Ml == null) {
                txtLactivadosEColiUfc100Ml = new InputText();
            }

            txtLactivadosEColiUfc100Ml.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosEColiUfc100Ml());

            if (txtLactivadosEspesorDeMurosM == null) {
                txtLactivadosEspesorDeMurosM = new InputText();
            }

            txtLactivadosEspesorDeMurosM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosEspesorDeMurosM());

            if (txtLactivadosEspesorLosaM == null) {
                txtLactivadosEspesorLosaM = new InputText();
            }

            txtLactivadosEspesorLosaM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosEspesorLosaM());

            if (txtLactivadosHuevosDeHelmintosHuevosLitro == null) {
                txtLactivadosHuevosDeHelmintosHuevosLitro = new InputText();
            }

            txtLactivadosHuevosDeHelmintosHuevosLitro.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosHuevosDeHelmintosHuevosLitro());

            if (txtLactivadosLongitudM == null) {
                txtLactivadosLongitudM = new InputText();
            }

            txtLactivadosLongitudM.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosLongitudM());

            if (txtLactivadosLongitudMUnidad == null) {
                txtLactivadosLongitudMUnidad = new InputText();
            }

            txtLactivadosLongitudMUnidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosLongitudMUnidad());

            if (txtLactivadosNitogenoTotalMgL == null) {
                txtLactivadosNitogenoTotalMgL = new InputText();
            }

            txtLactivadosNitogenoTotalMgL.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosNitogenoTotalMgL());

            if (txtLactivadosNumeroDeUnidades == null) {
                txtLactivadosNumeroDeUnidades = new InputText();
            }

            txtLactivadosNumeroDeUnidades.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosNumeroDeUnidades());

            if (txtLactivadosProduccionDeLodosKgDia == null) {
                txtLactivadosProduccionDeLodosKgDia = new InputText();
            }

            txtLactivadosProduccionDeLodosKgDia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosProduccionDeLodosKgDia());

            if (txtLactivadosProfundidadUtilMUnidad == null) {
                txtLactivadosProfundidadUtilMUnidad = new InputText();
            }

            txtLactivadosProfundidadUtilMUnidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosProfundidadUtilMUnidad());

            if (txtLactivadosQLS == null) {
                txtLactivadosQLS = new InputText();
            }

            txtLactivadosQLS.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosQLS());

            if (txtLactivadosRelacAMReco0204 == null) {
                txtLactivadosRelacAMReco0204 = new InputText();
            }

            txtLactivadosRelacAMReco0204.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosRelacAMReco0204());

            if (txtLactivadosSstMgL == null) {
                txtLactivadosSstMgL = new InputText();
            }

            txtLactivadosSstMgL.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosSstMgL());

            if (txtLactivadosSulfatosMgL == null) {
                txtLactivadosSulfatosMgL = new InputText();
            }

            txtLactivadosSulfatosMgL.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosSulfatosMgL());

            if (txtLactivadosTemperaturaC == null) {
                txtLactivadosTemperaturaC = new InputText();
            }

            txtLactivadosTemperaturaC.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosTemperaturaC());

            if (txtLactivadosTrh == null) {
                txtLactivadosTrh = new InputText();
            }

            txtLactivadosTrh.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosTrh());

            if (txtLactivadosVolumenDelTanqueDeAeracion == null) {
                txtLactivadosVolumenDelTanqueDeAeracion = new InputText();
            }

            txtLactivadosVolumenDelTanqueDeAeracion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosVolumenDelTanqueDeAeracion());

            if (txtLactivadosXvMgLSsvlmRecom15003000 == null) {
                txtLactivadosXvMgLSsvlmRecom15003000 = new InputText();
            }

            txtLactivadosXvMgLSsvlmRecom15003000.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getLactivadosXvMgLSsvlmRecom15003000());

            if (txtPorcenAdministracion == null) {
                txtPorcenAdministracion = new InputText();
            }

            txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getPorcenAdministracion());

            if (txtPorcenImprevistos == null) {
                txtPorcenImprevistos = new InputText();
            }

            txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getPorcenImprevistos());

            if (txtPorcenIvaSobreUtilidad == null) {
                txtPorcenIvaSobreUtilidad = new InputText();
            }

            txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getPorcenIvaSobreUtilidad());

            if (txtPorcenUtilidad == null) {
                txtPorcenUtilidad = new InputText();
            }

            txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getPorcenUtilidad());

            if (txtSubtotalCostoOcv == null) {
                txtSubtotalCostoOcv = new InputText();
            }

            txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcv());

            if (txtSubtotalCostoOcvAdministracion == null) {
                txtSubtotalCostoOcvAdministracion = new InputText();
            }

            txtSubtotalCostoOcvAdministracion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcvAdministracion());

            if (txtSubtotalCostoOcvImprevistos == null) {
                txtSubtotalCostoOcvImprevistos = new InputText();
            }

            txtSubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcvImprevistos());

            if (txtSubtotalCostoOcvIvaEquipos == null) {
                txtSubtotalCostoOcvIvaEquipos = new InputText();
            }

            txtSubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcvIvaEquipos());

            if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
                txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
            }

            txtSubtotalCostoOcvIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcvIvaSobreUtilidad());

            if (txtSubtotalCostoOcvUtilidad == null) {
                txtSubtotalCostoOcvUtilidad = new InputText();
            }

            txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalCostoOcvUtilidad());

            if (txtSubtotalRecursos == null) {
                txtSubtotalRecursos = new InputText();
            }

            txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getSubtotalRecursos());

            if (txtTipoTecnologia == null) {
                txtTipoTecnologia = new InputText();
            }

            txtTipoTecnologia.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getTipoTecnologia());

            if (txtTotalCostoOcvPrimerAnio == null) {
                txtTotalCostoOcvPrimerAnio = new InputText();
            }

            txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getTotalCostoOcvPrimerAnio());

            if (txtTotalCostoOcvPrimerProyectado == null) {
                txtTotalCostoOcvPrimerProyectado = new InputText();
            }

            txtTotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getTotalCostoOcvPrimerProyectado());

            if (txtUsuarioDigitacion == null) {
                txtUsuarioDigitacion = new InputText();
            }

            txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getUsuarioDigitacion());

            if (txtTecnologiaTratamientoAguaId == null) {
                txtTecnologiaTratamientoAguaId = new InputText();
            }

            txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getTecnologiaTratamientoAguaId());

            if (txtFechaCreacion == null) {
                txtFechaCreacion = new Calendar();
            }

            txtFechaCreacion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFechaCreacion());

            if (txtFechaModificacion == null) {
                txtFechaModificacion = new Calendar();
            }

            txtFechaModificacion.setValue(tecnologiaTratamientoAguaLodosActivadosDTO.getFechaModificacion());

            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaLodosActivados = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaLodosActivados = null;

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

        if (txtLactivadosAlturaDeExcavacionM != null) {
            txtLactivadosAlturaDeExcavacionM.setValue(null);
            txtLactivadosAlturaDeExcavacionM.setDisabled(true);
        }

        if (txtLactivadosAlturaTotalM != null) {
            txtLactivadosAlturaTotalM.setValue(null);
            txtLactivadosAlturaTotalM.setDisabled(true);
        }

        if (txtLactivadosAnchoM != null) {
            txtLactivadosAnchoM.setValue(null);
            txtLactivadosAnchoM.setDisabled(true);
        }

        if (txtLactivadosAnchoMUnidad != null) {
            txtLactivadosAnchoMUnidad.setValue(null);
            txtLactivadosAnchoMUnidad.setDisabled(true);
        }

        if (txtLactivadosAreaM2 != null) {
            txtLactivadosAreaM2.setValue(null);
            txtLactivadosAreaM2.setDisabled(true);
        }

        if (txtLactivadosCalculoDeArea != null) {
            txtLactivadosCalculoDeArea.setValue(null);
            txtLactivadosCalculoDeArea.setDisabled(true);
        }

        if (txtLactivadosColiformesFecalesUfc100Ml != null) {
            txtLactivadosColiformesFecalesUfc100Ml.setValue(null);
            txtLactivadosColiformesFecalesUfc100Ml.setDisabled(true);
        }

        if (txtLactivadosDboMgL != null) {
            txtLactivadosDboMgL.setValue(null);
            txtLactivadosDboMgL.setDisabled(true);
        }

        if (txtLactivadosDistanciaALinderos != null) {
            txtLactivadosDistanciaALinderos.setValue(null);
            txtLactivadosDistanciaALinderos.setDisabled(true);
        }

        if (txtLactivadosDqoMgL != null) {
            txtLactivadosDqoMgL.setValue(null);
            txtLactivadosDqoMgL.setDisabled(true);
        }

        if (txtLactivadosEColiUfc100Ml != null) {
            txtLactivadosEColiUfc100Ml.setValue(null);
            txtLactivadosEColiUfc100Ml.setDisabled(true);
        }

        if (txtLactivadosEspesorDeMurosM != null) {
            txtLactivadosEspesorDeMurosM.setValue(null);
            txtLactivadosEspesorDeMurosM.setDisabled(true);
        }

        if (txtLactivadosEspesorLosaM != null) {
            txtLactivadosEspesorLosaM.setValue(null);
            txtLactivadosEspesorLosaM.setDisabled(true);
        }

        if (txtLactivadosHuevosDeHelmintosHuevosLitro != null) {
            txtLactivadosHuevosDeHelmintosHuevosLitro.setValue(null);
            txtLactivadosHuevosDeHelmintosHuevosLitro.setDisabled(true);
        }

        if (txtLactivadosLongitudM != null) {
            txtLactivadosLongitudM.setValue(null);
            txtLactivadosLongitudM.setDisabled(true);
        }

        if (txtLactivadosLongitudMUnidad != null) {
            txtLactivadosLongitudMUnidad.setValue(null);
            txtLactivadosLongitudMUnidad.setDisabled(true);
        }

        if (txtLactivadosNitogenoTotalMgL != null) {
            txtLactivadosNitogenoTotalMgL.setValue(null);
            txtLactivadosNitogenoTotalMgL.setDisabled(true);
        }

        if (txtLactivadosNumeroDeUnidades != null) {
            txtLactivadosNumeroDeUnidades.setValue(null);
            txtLactivadosNumeroDeUnidades.setDisabled(true);
        }

        if (txtLactivadosProduccionDeLodosKgDia != null) {
            txtLactivadosProduccionDeLodosKgDia.setValue(null);
            txtLactivadosProduccionDeLodosKgDia.setDisabled(true);
        }

        if (txtLactivadosProfundidadUtilMUnidad != null) {
            txtLactivadosProfundidadUtilMUnidad.setValue(null);
            txtLactivadosProfundidadUtilMUnidad.setDisabled(true);
        }

        if (txtLactivadosQLS != null) {
            txtLactivadosQLS.setValue(null);
            txtLactivadosQLS.setDisabled(true);
        }

        if (txtLactivadosRelacAMReco0204 != null) {
            txtLactivadosRelacAMReco0204.setValue(null);
            txtLactivadosRelacAMReco0204.setDisabled(true);
        }

        if (txtLactivadosSstMgL != null) {
            txtLactivadosSstMgL.setValue(null);
            txtLactivadosSstMgL.setDisabled(true);
        }

        if (txtLactivadosSulfatosMgL != null) {
            txtLactivadosSulfatosMgL.setValue(null);
            txtLactivadosSulfatosMgL.setDisabled(true);
        }

        if (txtLactivadosTemperaturaC != null) {
            txtLactivadosTemperaturaC.setValue(null);
            txtLactivadosTemperaturaC.setDisabled(true);
        }

        if (txtLactivadosTrh != null) {
            txtLactivadosTrh.setValue(null);
            txtLactivadosTrh.setDisabled(true);
        }

        if (txtLactivadosVolumenDelTanqueDeAeracion != null) {
            txtLactivadosVolumenDelTanqueDeAeracion.setValue(null);
            txtLactivadosVolumenDelTanqueDeAeracion.setDisabled(true);
        }

        if (txtLactivadosXvMgLSsvlmRecom15003000 != null) {
            txtLactivadosXvMgLSsvlmRecom15003000.setValue(null);
            txtLactivadosXvMgLSsvlmRecom15003000.setDisabled(true);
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
                ? businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId)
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
            txtLactivadosAlturaDeExcavacionM.setDisabled(false);
            txtLactivadosAlturaTotalM.setDisabled(false);
            txtLactivadosAnchoM.setDisabled(false);
            txtLactivadosAnchoMUnidad.setDisabled(false);
            txtLactivadosAreaM2.setDisabled(false);
            txtLactivadosCalculoDeArea.setDisabled(false);
            txtLactivadosColiformesFecalesUfc100Ml.setDisabled(false);
            txtLactivadosDboMgL.setDisabled(false);
            txtLactivadosDistanciaALinderos.setDisabled(false);
            txtLactivadosDqoMgL.setDisabled(false);
            txtLactivadosEColiUfc100Ml.setDisabled(false);
            txtLactivadosEspesorDeMurosM.setDisabled(false);
            txtLactivadosEspesorLosaM.setDisabled(false);
            txtLactivadosHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtLactivadosLongitudM.setDisabled(false);
            txtLactivadosLongitudMUnidad.setDisabled(false);
            txtLactivadosNitogenoTotalMgL.setDisabled(false);
            txtLactivadosNumeroDeUnidades.setDisabled(false);
            txtLactivadosProduccionDeLodosKgDia.setDisabled(false);
            txtLactivadosProfundidadUtilMUnidad.setDisabled(false);
            txtLactivadosQLS.setDisabled(false);
            txtLactivadosRelacAMReco0204.setDisabled(false);
            txtLactivadosSstMgL.setDisabled(false);
            txtLactivadosSulfatosMgL.setDisabled(false);
            txtLactivadosTemperaturaC.setDisabled(false);
            txtLactivadosTrh.setDisabled(false);
            txtLactivadosVolumenDelTanqueDeAeracion.setDisabled(false);
            txtLactivadosXvMgLSsvlmRecom15003000.setDisabled(false);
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
            txtLactivadosAlturaDeExcavacionM.setValue(entity.getLactivadosAlturaDeExcavacionM());
            txtLactivadosAlturaDeExcavacionM.setDisabled(false);
            txtLactivadosAlturaTotalM.setValue(entity.getLactivadosAlturaTotalM());
            txtLactivadosAlturaTotalM.setDisabled(false);
            txtLactivadosAnchoM.setValue(entity.getLactivadosAnchoM());
            txtLactivadosAnchoM.setDisabled(false);
            txtLactivadosAnchoMUnidad.setValue(entity.getLactivadosAnchoMUnidad());
            txtLactivadosAnchoMUnidad.setDisabled(false);
            txtLactivadosAreaM2.setValue(entity.getLactivadosAreaM2());
            txtLactivadosAreaM2.setDisabled(false);
            txtLactivadosCalculoDeArea.setValue(entity.getLactivadosCalculoDeArea());
            txtLactivadosCalculoDeArea.setDisabled(false);
            txtLactivadosColiformesFecalesUfc100Ml.setValue(entity.getLactivadosColiformesFecalesUfc100Ml());
            txtLactivadosColiformesFecalesUfc100Ml.setDisabled(false);
            txtLactivadosDboMgL.setValue(entity.getLactivadosDboMgL());
            txtLactivadosDboMgL.setDisabled(false);
            txtLactivadosDistanciaALinderos.setValue(entity.getLactivadosDistanciaALinderos());
            txtLactivadosDistanciaALinderos.setDisabled(false);
            txtLactivadosDqoMgL.setValue(entity.getLactivadosDqoMgL());
            txtLactivadosDqoMgL.setDisabled(false);
            txtLactivadosEColiUfc100Ml.setValue(entity.getLactivadosEColiUfc100Ml());
            txtLactivadosEColiUfc100Ml.setDisabled(false);
            txtLactivadosEspesorDeMurosM.setValue(entity.getLactivadosEspesorDeMurosM());
            txtLactivadosEspesorDeMurosM.setDisabled(false);
            txtLactivadosEspesorLosaM.setValue(entity.getLactivadosEspesorLosaM());
            txtLactivadosEspesorLosaM.setDisabled(false);
            txtLactivadosHuevosDeHelmintosHuevosLitro.setValue(entity.getLactivadosHuevosDeHelmintosHuevosLitro());
            txtLactivadosHuevosDeHelmintosHuevosLitro.setDisabled(false);
            txtLactivadosLongitudM.setValue(entity.getLactivadosLongitudM());
            txtLactivadosLongitudM.setDisabled(false);
            txtLactivadosLongitudMUnidad.setValue(entity.getLactivadosLongitudMUnidad());
            txtLactivadosLongitudMUnidad.setDisabled(false);
            txtLactivadosNitogenoTotalMgL.setValue(entity.getLactivadosNitogenoTotalMgL());
            txtLactivadosNitogenoTotalMgL.setDisabled(false);
            txtLactivadosNumeroDeUnidades.setValue(entity.getLactivadosNumeroDeUnidades());
            txtLactivadosNumeroDeUnidades.setDisabled(false);
            txtLactivadosProduccionDeLodosKgDia.setValue(entity.getLactivadosProduccionDeLodosKgDia());
            txtLactivadosProduccionDeLodosKgDia.setDisabled(false);
            txtLactivadosProfundidadUtilMUnidad.setValue(entity.getLactivadosProfundidadUtilMUnidad());
            txtLactivadosProfundidadUtilMUnidad.setDisabled(false);
            txtLactivadosQLS.setValue(entity.getLactivadosQLS());
            txtLactivadosQLS.setDisabled(false);
            txtLactivadosRelacAMReco0204.setValue(entity.getLactivadosRelacAMReco0204());
            txtLactivadosRelacAMReco0204.setDisabled(false);
            txtLactivadosSstMgL.setValue(entity.getLactivadosSstMgL());
            txtLactivadosSstMgL.setDisabled(false);
            txtLactivadosSulfatosMgL.setValue(entity.getLactivadosSulfatosMgL());
            txtLactivadosSulfatosMgL.setDisabled(false);
            txtLactivadosTemperaturaC.setValue(entity.getLactivadosTemperaturaC());
            txtLactivadosTemperaturaC.setDisabled(false);
            txtLactivadosTrh.setValue(entity.getLactivadosTrh());
            txtLactivadosTrh.setDisabled(false);
            txtLactivadosVolumenDelTanqueDeAeracion.setValue(entity.getLactivadosVolumenDelTanqueDeAeracion());
            txtLactivadosVolumenDelTanqueDeAeracion.setDisabled(false);
            txtLactivadosXvMgLSsvlmRecom15003000.setValue(entity.getLactivadosXvMgLSsvlmRecom15003000());
            txtLactivadosXvMgLSsvlmRecom15003000.setDisabled(false);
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
        selectedTecnologiaTratamientoAguaLodosActivados = (TecnologiaTratamientoAguaLodosActivadosDTO) (evt.getComponent()
                                                                                                           .getAttributes()
                                                                                                           .get("selectedTecnologiaTratamientoAguaLodosActivados"));
        txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getAlternativaStaId());
        txtAlternativaStaId.setDisabled(false);
        txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcColiformesFecalesPercapitaUfchabdia());
        txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
        txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcDbo5PercapitaKghabdia());
        txtApdcDbo5PercapitaKghabdia.setDisabled(false);
        txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcDqoPercapitaKghabdia());
        txtApdcDqoPercapitaKghabdia.setDisabled(false);
        txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcEcoliPercapitaUfchabdia());
        txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
        txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcHuevosHelmintosPercapitaHuevosl());
        txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
        txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcNitrogenoTotalPercapitaKghabdia());
        txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
        txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcSstPercapitaKghabdia());
        txtApdcSstPercapitaKghabdia.setDisabled(false);
        txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getApdcSulfatosPercapitaKghabdia());
        txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
        txtCalculoAreaFinal.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCalculoAreaFinal());
        txtCalculoAreaFinal.setDisabled(false);
        txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCaudalMaximoDiario());
        txtCaudalMaximoDiario.setDisabled(false);
        txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCaudalMaximoHorario());
        txtCaudalMaximoHorario.setDisabled(false);
        txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCaudalMaximoMensual());
        txtCaudalMaximoMensual.setDisabled(false);
        txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCcddDbo5AfluenteKgdia());
        txtCcddDbo5AfluenteKgdia.setDisabled(false);
        txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCcddDqoAfluenteKgdia());
        txtCcddDqoAfluenteKgdia.setDisabled(false);
        txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCcddSstAfluenteKgdia());
        txtCcddSstAfluenteKgdia.setDisabled(false);
        txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCcddTaTemperaturaAmbienteoc());
        txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
        txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCcddTitemperaturaAfluenteoc());
        txtCcddTitemperaturaAfluenteoc.setDisabled(false);
        txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaColiformesFecalesUfc100ml());
        txtCdaColiformesFecalesUfc100ml.setDisabled(false);
        txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaDbomgl());
        txtCdaDbomgl.setDisabled(false);
        txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaDqomlg());
        txtCdaDqomlg.setDisabled(false);
        txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaEcoliUfc100Ml());
        txtCdaEcoliUfc100Ml.setDisabled(false);
        txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaHuevosDeHelmintosHuevoslitro());
        txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
        txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaNitrogenoTotalmgl());
        txtCdaNitrogenoTotalmgl.setDisabled(false);
        txtCdaPh.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaPh());
        txtCdaPh.setDisabled(false);
        txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaSstmgl());
        txtCdaSstmgl.setDisabled(false);
        txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaSulfatosmgl());
        txtCdaSulfatosmgl.setDisabled(false);
        txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCdaTemperatura());
        txtCdaTemperatura.setDisabled(false);
        txtCompania.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getCompania());
        txtCompania.setDisabled(false);
        txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdAniocenso());
        txtDdAniocenso.setDisabled(false);
        txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdAreaComercial());
        txtDdAreaComercial.setDisabled(false);
        txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdAreaIndustrial());
        txtDdAreaIndustrial.setDisabled(false);
        txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdAreaInfiltracionHas());
        txtDdAreaInfiltracionHas.setDisabled(false);
        txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdAreaInstitucionales());
        txtDdAreaInstitucionales.setDisabled(false);
        txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalDeAguasResidualesComerciales());
        txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
        txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalDeAguasResidualesDomesticas());
        txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
        txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalDeAguasResidualesIndustriales());
        txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
        txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalDeAguasResidualesInstitucionales());
        txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalDeInfiltracionLs());
        txtDdCaudalDeInfiltracionLs.setDisabled(false);
        txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCaudalTotalDeAguasResiduales());
        txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
        txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCenso2018());
        txtDdCenso2018.setDisabled(false);
        txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdCoberturaDeAlcantarillado());
        txtDdCoberturaDeAlcantarillado.setDisabled(false);
        txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdDotacionNeta());
        txtDdDotacionNeta.setDisabled(false);
        txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdFactorDeRetorno());
        txtDdFactorDeRetorno.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdFactorProduccionDeAguasResidualesComerciales());
        txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdFactorProduccionDeAguasResidualesIndustriales());
        txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdFactorProduccionDeAguasResidualesInstitucionales());
        txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
        txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdInfiltracionLshas());
        txtDdInfiltracionLshas.setDisabled(false);
        txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdMunicipio());
        txtDdMunicipio.setDisabled(false);
        txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdNumeroDeHabitantesPorVivienda());
        txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
        txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdNumeroDeUsuarios());
        txtDdNumeroDeUsuarios.setDisabled(false);
        txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdPeriodoDeDisenio());
        txtDdPeriodoDeDisenio.setDisabled(false);
        txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdPlanta());
        txtDdPlanta.setDisabled(false);
        txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdPoblacionActual());
        txtDdPoblacionActual.setDisabled(false);
        txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdPoblacionEsperada());
        txtDdPoblacionEsperada.setDisabled(false);
        txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdQmedioLs());
        txtDdQmedioLs.setDisabled(false);
        txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdTasaGeometrica());
        txtDdTasaGeometrica.setDisabled(false);
        txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcCaudalDeCadaReactor());
        txtDdcCaudalDeCadaReactor.setDisabled(false);
        txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcCaudalDeDiseniols());
        txtDdcCaudalDeDiseniols.setDisabled(false);
        txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcCaudalMaximols());
        txtDdcCaudalMaximols.setDisabled(false);
        txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcCaudalMediols());
        txtDdcCaudalMediols.setDisabled(false);
        txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcDboMgl());
        txtDdcDboMgl.setDisabled(false);
        txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcDqoMgl());
        txtDdcDqoMgl.setDisabled(false);
        txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcNumeroDeUnidades());
        txtDdcNumeroDeUnidades.setDisabled(false);
        txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDdcSstMgl());
        txtDdcSstMgl.setDisabled(false);
        txtDistanciaLinderosParaarea.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getDistanciaLinderosParaarea());
        txtDistanciaLinderosParaarea.setDisabled(false);
        txtEstado.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtFmd.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmd());
        txtFmd.setDisabled(false);
        txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmdCalcu());
        txtFmdCalcu.setDisabled(false);
        txtFmh.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmh());
        txtFmh.setDisabled(false);
        txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmhCalcu());
        txtFmhCalcu.setDisabled(false);
        txtFmm.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmm());
        txtFmm.setDisabled(false);
        txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getFmmCalcu());
        txtFmmCalcu.setDisabled(false);
        txtLactivadosAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosAlturaDeExcavacionM());
        txtLactivadosAlturaDeExcavacionM.setDisabled(false);
        txtLactivadosAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosAlturaTotalM());
        txtLactivadosAlturaTotalM.setDisabled(false);
        txtLactivadosAnchoM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosAnchoM());
        txtLactivadosAnchoM.setDisabled(false);
        txtLactivadosAnchoMUnidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosAnchoMUnidad());
        txtLactivadosAnchoMUnidad.setDisabled(false);
        txtLactivadosAreaM2.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosAreaM2());
        txtLactivadosAreaM2.setDisabled(false);
        txtLactivadosCalculoDeArea.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosCalculoDeArea());
        txtLactivadosCalculoDeArea.setDisabled(false);
        txtLactivadosColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosColiformesFecalesUfc100Ml());
        txtLactivadosColiformesFecalesUfc100Ml.setDisabled(false);
        txtLactivadosDboMgL.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosDboMgL());
        txtLactivadosDboMgL.setDisabled(false);
        txtLactivadosDistanciaALinderos.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosDistanciaALinderos());
        txtLactivadosDistanciaALinderos.setDisabled(false);
        txtLactivadosDqoMgL.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosDqoMgL());
        txtLactivadosDqoMgL.setDisabled(false);
        txtLactivadosEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosEColiUfc100Ml());
        txtLactivadosEColiUfc100Ml.setDisabled(false);
        txtLactivadosEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosEspesorDeMurosM());
        txtLactivadosEspesorDeMurosM.setDisabled(false);
        txtLactivadosEspesorLosaM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosEspesorLosaM());
        txtLactivadosEspesorLosaM.setDisabled(false);
        txtLactivadosHuevosDeHelmintosHuevosLitro.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosHuevosDeHelmintosHuevosLitro());
        txtLactivadosHuevosDeHelmintosHuevosLitro.setDisabled(false);
        txtLactivadosLongitudM.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosLongitudM());
        txtLactivadosLongitudM.setDisabled(false);
        txtLactivadosLongitudMUnidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosLongitudMUnidad());
        txtLactivadosLongitudMUnidad.setDisabled(false);
        txtLactivadosNitogenoTotalMgL.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosNitogenoTotalMgL());
        txtLactivadosNitogenoTotalMgL.setDisabled(false);
        txtLactivadosNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosNumeroDeUnidades());
        txtLactivadosNumeroDeUnidades.setDisabled(false);
        txtLactivadosProduccionDeLodosKgDia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosProduccionDeLodosKgDia());
        txtLactivadosProduccionDeLodosKgDia.setDisabled(false);
        txtLactivadosProfundidadUtilMUnidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosProfundidadUtilMUnidad());
        txtLactivadosProfundidadUtilMUnidad.setDisabled(false);
        txtLactivadosQLS.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosQLS());
        txtLactivadosQLS.setDisabled(false);
        txtLactivadosRelacAMReco0204.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosRelacAMReco0204());
        txtLactivadosRelacAMReco0204.setDisabled(false);
        txtLactivadosSstMgL.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosSstMgL());
        txtLactivadosSstMgL.setDisabled(false);
        txtLactivadosSulfatosMgL.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosSulfatosMgL());
        txtLactivadosSulfatosMgL.setDisabled(false);
        txtLactivadosTemperaturaC.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosTemperaturaC());
        txtLactivadosTemperaturaC.setDisabled(false);
        txtLactivadosTrh.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosTrh());
        txtLactivadosTrh.setDisabled(false);
        txtLactivadosVolumenDelTanqueDeAeracion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosVolumenDelTanqueDeAeracion());
        txtLactivadosVolumenDelTanqueDeAeracion.setDisabled(false);
        txtLactivadosXvMgLSsvlmRecom15003000.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getLactivadosXvMgLSsvlmRecom15003000());
        txtLactivadosXvMgLSsvlmRecom15003000.setDisabled(false);
        txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getPorcenAdministracion());
        txtPorcenAdministracion.setDisabled(false);
        txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getPorcenImprevistos());
        txtPorcenImprevistos.setDisabled(false);
        txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getPorcenIvaSobreUtilidad());
        txtPorcenIvaSobreUtilidad.setDisabled(false);
        txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getPorcenUtilidad());
        txtPorcenUtilidad.setDisabled(false);
        txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcv());
        txtSubtotalCostoOcv.setDisabled(false);
        txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcvAdministracion());
        txtSubtotalCostoOcvAdministracion.setDisabled(false);
        txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcvImprevistos());
        txtSubtotalCostoOcvImprevistos.setDisabled(false);
        txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcvIvaEquipos());
        txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
        txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcvIvaSobreUtilidad());
        txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
        txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalCostoOcvUtilidad());
        txtSubtotalCostoOcvUtilidad.setDisabled(false);
        txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getSubtotalRecursos());
        txtSubtotalRecursos.setDisabled(false);
        txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getTipoTecnologia());
        txtTipoTecnologia.setDisabled(false);
        txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getTotalCostoOcvPrimerAnio());
        txtTotalCostoOcvPrimerAnio.setDisabled(false);
        txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getTotalCostoOcvPrimerProyectado());
        txtTotalCostoOcvPrimerProyectado.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaLodosActivados.getTecnologiaTratamientoAguaId());
        txtTecnologiaTratamientoAguaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaLodosActivados == null) &&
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
            entity = new TecnologiaTratamientoAguaLodosActivados();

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
            entity.setLactivadosAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtLactivadosAlturaDeExcavacionM));
            entity.setLactivadosAlturaTotalM(FacesUtils.checkDouble(
                    txtLactivadosAlturaTotalM));
            entity.setLactivadosAnchoM(FacesUtils.checkDouble(
                    txtLactivadosAnchoM));
            entity.setLactivadosAnchoMUnidad(FacesUtils.checkDouble(
                    txtLactivadosAnchoMUnidad));
            entity.setLactivadosAreaM2(FacesUtils.checkDouble(
                    txtLactivadosAreaM2));
            entity.setLactivadosCalculoDeArea(FacesUtils.checkDouble(
                    txtLactivadosCalculoDeArea));
            entity.setLactivadosColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtLactivadosColiformesFecalesUfc100Ml));
            entity.setLactivadosDboMgL(FacesUtils.checkDouble(
                    txtLactivadosDboMgL));
            entity.setLactivadosDistanciaALinderos(FacesUtils.checkDouble(
                    txtLactivadosDistanciaALinderos));
            entity.setLactivadosDqoMgL(FacesUtils.checkDouble(
                    txtLactivadosDqoMgL));
            entity.setLactivadosEColiUfc100Ml(FacesUtils.checkDouble(
                    txtLactivadosEColiUfc100Ml));
            entity.setLactivadosEspesorDeMurosM(FacesUtils.checkDouble(
                    txtLactivadosEspesorDeMurosM));
            entity.setLactivadosEspesorLosaM(FacesUtils.checkDouble(
                    txtLactivadosEspesorLosaM));
            entity.setLactivadosHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtLactivadosHuevosDeHelmintosHuevosLitro));
            entity.setLactivadosLongitudM(FacesUtils.checkDouble(
                    txtLactivadosLongitudM));
            entity.setLactivadosLongitudMUnidad(FacesUtils.checkDouble(
                    txtLactivadosLongitudMUnidad));
            entity.setLactivadosNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtLactivadosNitogenoTotalMgL));
            entity.setLactivadosNumeroDeUnidades(FacesUtils.checkDouble(
                    txtLactivadosNumeroDeUnidades));
            entity.setLactivadosProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtLactivadosProduccionDeLodosKgDia));
            entity.setLactivadosProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    txtLactivadosProfundidadUtilMUnidad));
            entity.setLactivadosQLS(FacesUtils.checkDouble(txtLactivadosQLS));
            entity.setLactivadosRelacAMReco0204(FacesUtils.checkDouble(
                    txtLactivadosRelacAMReco0204));
            entity.setLactivadosSstMgL(FacesUtils.checkDouble(
                    txtLactivadosSstMgL));
            entity.setLactivadosSulfatosMgL(FacesUtils.checkDouble(
                    txtLactivadosSulfatosMgL));
            entity.setLactivadosTemperaturaC(FacesUtils.checkDouble(
                    txtLactivadosTemperaturaC));
            entity.setLactivadosTrh(FacesUtils.checkDouble(txtLactivadosTrh));
            entity.setLactivadosVolumenDelTanqueDeAeracion(FacesUtils.checkDouble(
                    txtLactivadosVolumenDelTanqueDeAeracion));
            entity.setLactivadosXvMgLSsvlmRecom15003000(FacesUtils.checkDouble(
                    txtLactivadosXvMgLSsvlmRecom15003000));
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
            businessDelegator2View.saveTecnologiaTratamientoAguaLodosActivados(entity);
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
                Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaLodosActivados.getTecnologiaTratamientoAguaId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);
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
            entity.setLactivadosAlturaDeExcavacionM(FacesUtils.checkDouble(
                    txtLactivadosAlturaDeExcavacionM));
            entity.setLactivadosAlturaTotalM(FacesUtils.checkDouble(
                    txtLactivadosAlturaTotalM));
            entity.setLactivadosAnchoM(FacesUtils.checkDouble(
                    txtLactivadosAnchoM));
            entity.setLactivadosAnchoMUnidad(FacesUtils.checkDouble(
                    txtLactivadosAnchoMUnidad));
            entity.setLactivadosAreaM2(FacesUtils.checkDouble(
                    txtLactivadosAreaM2));
            entity.setLactivadosCalculoDeArea(FacesUtils.checkDouble(
                    txtLactivadosCalculoDeArea));
            entity.setLactivadosColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    txtLactivadosColiformesFecalesUfc100Ml));
            entity.setLactivadosDboMgL(FacesUtils.checkDouble(
                    txtLactivadosDboMgL));
            entity.setLactivadosDistanciaALinderos(FacesUtils.checkDouble(
                    txtLactivadosDistanciaALinderos));
            entity.setLactivadosDqoMgL(FacesUtils.checkDouble(
                    txtLactivadosDqoMgL));
            entity.setLactivadosEColiUfc100Ml(FacesUtils.checkDouble(
                    txtLactivadosEColiUfc100Ml));
            entity.setLactivadosEspesorDeMurosM(FacesUtils.checkDouble(
                    txtLactivadosEspesorDeMurosM));
            entity.setLactivadosEspesorLosaM(FacesUtils.checkDouble(
                    txtLactivadosEspesorLosaM));
            entity.setLactivadosHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    txtLactivadosHuevosDeHelmintosHuevosLitro));
            entity.setLactivadosLongitudM(FacesUtils.checkDouble(
                    txtLactivadosLongitudM));
            entity.setLactivadosLongitudMUnidad(FacesUtils.checkDouble(
                    txtLactivadosLongitudMUnidad));
            entity.setLactivadosNitogenoTotalMgL(FacesUtils.checkDouble(
                    txtLactivadosNitogenoTotalMgL));
            entity.setLactivadosNumeroDeUnidades(FacesUtils.checkDouble(
                    txtLactivadosNumeroDeUnidades));
            entity.setLactivadosProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    txtLactivadosProduccionDeLodosKgDia));
            entity.setLactivadosProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    txtLactivadosProfundidadUtilMUnidad));
            entity.setLactivadosQLS(FacesUtils.checkDouble(txtLactivadosQLS));
            entity.setLactivadosRelacAMReco0204(FacesUtils.checkDouble(
                    txtLactivadosRelacAMReco0204));
            entity.setLactivadosSstMgL(FacesUtils.checkDouble(
                    txtLactivadosSstMgL));
            entity.setLactivadosSulfatosMgL(FacesUtils.checkDouble(
                    txtLactivadosSulfatosMgL));
            entity.setLactivadosTemperaturaC(FacesUtils.checkDouble(
                    txtLactivadosTemperaturaC));
            entity.setLactivadosTrh(FacesUtils.checkDouble(txtLactivadosTrh));
            entity.setLactivadosVolumenDelTanqueDeAeracion(FacesUtils.checkDouble(
                    txtLactivadosVolumenDelTanqueDeAeracion));
            entity.setLactivadosXvMgLSsvlmRecom15003000(FacesUtils.checkDouble(
                    txtLactivadosXvMgLSsvlmRecom15003000));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaLodosActivados(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaLodosActivados = (TecnologiaTratamientoAguaLodosActivadosDTO) (evt.getComponent()
                                                                                                               .getAttributes()
                                                                                                               .get("selectedTecnologiaTratamientoAguaLodosActivados"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaLodosActivados.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegator2View.deleteTecnologiaTratamientoAguaLodosActivados(entity);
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
            selectedTecnologiaTratamientoAguaLodosActivados = (TecnologiaTratamientoAguaLodosActivadosDTO) (evt.getComponent()
                                                                                                               .getAttributes()
                                                                                                               .get("selectedTecnologiaTratamientoAguaLodosActivados"));

            Long tecnologiaTratamientoAguaId = new Long(selectedTecnologiaTratamientoAguaLodosActivados.getTecnologiaTratamientoAguaId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaLodosActivados(entity);
            data.remove(selectedTecnologiaTratamientoAguaLodosActivados);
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
        Double lactivadosAlturaDeExcavacionM, Double lactivadosAlturaTotalM,
        Double lactivadosAnchoM, Double lactivadosAnchoMUnidad,
        Double lactivadosAreaM2, Double lactivadosCalculoDeArea,
        Double lactivadosColiformesFecalesUfc100Ml, Double lactivadosDboMgL,
        Double lactivadosDistanciaALinderos, Double lactivadosDqoMgL,
        Double lactivadosEColiUfc100Ml, Double lactivadosEspesorDeMurosM,
        Double lactivadosEspesorLosaM,
        Double lactivadosHuevosDeHelmintosHuevosLitro,
        Double lactivadosLongitudM, Double lactivadosLongitudMUnidad,
        Double lactivadosNitogenoTotalMgL, Double lactivadosNumeroDeUnidades,
        Double lactivadosProduccionDeLodosKgDia,
        Double lactivadosProfundidadUtilMUnidad, Double lactivadosQLS,
        Double lactivadosRelacAMReco0204, Double lactivadosSstMgL,
        Double lactivadosSulfatosMgL, Double lactivadosTemperaturaC,
        Double lactivadosTrh, Double lactivadosVolumenDelTanqueDeAeracion,
        Double lactivadosXvMgLSsvlmRecom15003000, Double porcenAdministracion,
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
            entity.setLactivadosAlturaDeExcavacionM(FacesUtils.checkDouble(
                    lactivadosAlturaDeExcavacionM));
            entity.setLactivadosAlturaTotalM(FacesUtils.checkDouble(
                    lactivadosAlturaTotalM));
            entity.setLactivadosAnchoM(FacesUtils.checkDouble(lactivadosAnchoM));
            entity.setLactivadosAnchoMUnidad(FacesUtils.checkDouble(
                    lactivadosAnchoMUnidad));
            entity.setLactivadosAreaM2(FacesUtils.checkDouble(lactivadosAreaM2));
            entity.setLactivadosCalculoDeArea(FacesUtils.checkDouble(
                    lactivadosCalculoDeArea));
            entity.setLactivadosColiformesFecalesUfc100Ml(FacesUtils.checkDouble(
                    lactivadosColiformesFecalesUfc100Ml));
            entity.setLactivadosDboMgL(FacesUtils.checkDouble(lactivadosDboMgL));
            entity.setLactivadosDistanciaALinderos(FacesUtils.checkDouble(
                    lactivadosDistanciaALinderos));
            entity.setLactivadosDqoMgL(FacesUtils.checkDouble(lactivadosDqoMgL));
            entity.setLactivadosEColiUfc100Ml(FacesUtils.checkDouble(
                    lactivadosEColiUfc100Ml));
            entity.setLactivadosEspesorDeMurosM(FacesUtils.checkDouble(
                    lactivadosEspesorDeMurosM));
            entity.setLactivadosEspesorLosaM(FacesUtils.checkDouble(
                    lactivadosEspesorLosaM));
            entity.setLactivadosHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(
                    lactivadosHuevosDeHelmintosHuevosLitro));
            entity.setLactivadosLongitudM(FacesUtils.checkDouble(
                    lactivadosLongitudM));
            entity.setLactivadosLongitudMUnidad(FacesUtils.checkDouble(
                    lactivadosLongitudMUnidad));
            entity.setLactivadosNitogenoTotalMgL(FacesUtils.checkDouble(
                    lactivadosNitogenoTotalMgL));
            entity.setLactivadosNumeroDeUnidades(FacesUtils.checkDouble(
                    lactivadosNumeroDeUnidades));
            entity.setLactivadosProduccionDeLodosKgDia(FacesUtils.checkDouble(
                    lactivadosProduccionDeLodosKgDia));
            entity.setLactivadosProfundidadUtilMUnidad(FacesUtils.checkDouble(
                    lactivadosProfundidadUtilMUnidad));
            entity.setLactivadosQLS(FacesUtils.checkDouble(lactivadosQLS));
            entity.setLactivadosRelacAMReco0204(FacesUtils.checkDouble(
                    lactivadosRelacAMReco0204));
            entity.setLactivadosSstMgL(FacesUtils.checkDouble(lactivadosSstMgL));
            entity.setLactivadosSulfatosMgL(FacesUtils.checkDouble(
                    lactivadosSulfatosMgL));
            entity.setLactivadosTemperaturaC(FacesUtils.checkDouble(
                    lactivadosTemperaturaC));
            entity.setLactivadosTrh(FacesUtils.checkDouble(lactivadosTrh));
            entity.setLactivadosVolumenDelTanqueDeAeracion(FacesUtils.checkDouble(
                    lactivadosVolumenDelTanqueDeAeracion));
            entity.setLactivadosXvMgLSsvlmRecom15003000(FacesUtils.checkDouble(
                    lactivadosXvMgLSsvlmRecom15003000));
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
            businessDelegator2View.updateTecnologiaTratamientoAguaLodosActivados(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaLodosActivadosView").requestRender();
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

    public InputText getTxtLactivadosAlturaDeExcavacionM() {
        return txtLactivadosAlturaDeExcavacionM;
    }

    public void setTxtLactivadosAlturaDeExcavacionM(
        InputText txtLactivadosAlturaDeExcavacionM) {
        this.txtLactivadosAlturaDeExcavacionM = txtLactivadosAlturaDeExcavacionM;
    }

    public InputText getTxtLactivadosAlturaTotalM() {
        return txtLactivadosAlturaTotalM;
    }

    public void setTxtLactivadosAlturaTotalM(
        InputText txtLactivadosAlturaTotalM) {
        this.txtLactivadosAlturaTotalM = txtLactivadosAlturaTotalM;
    }

    public InputText getTxtLactivadosAnchoM() {
        return txtLactivadosAnchoM;
    }

    public void setTxtLactivadosAnchoM(InputText txtLactivadosAnchoM) {
        this.txtLactivadosAnchoM = txtLactivadosAnchoM;
    }

    public InputText getTxtLactivadosAnchoMUnidad() {
        return txtLactivadosAnchoMUnidad;
    }

    public void setTxtLactivadosAnchoMUnidad(
        InputText txtLactivadosAnchoMUnidad) {
        this.txtLactivadosAnchoMUnidad = txtLactivadosAnchoMUnidad;
    }

    public InputText getTxtLactivadosAreaM2() {
        return txtLactivadosAreaM2;
    }

    public void setTxtLactivadosAreaM2(InputText txtLactivadosAreaM2) {
        this.txtLactivadosAreaM2 = txtLactivadosAreaM2;
    }

    public InputText getTxtLactivadosCalculoDeArea() {
        return txtLactivadosCalculoDeArea;
    }

    public void setTxtLactivadosCalculoDeArea(
        InputText txtLactivadosCalculoDeArea) {
        this.txtLactivadosCalculoDeArea = txtLactivadosCalculoDeArea;
    }

    public InputText getTxtLactivadosColiformesFecalesUfc100Ml() {
        return txtLactivadosColiformesFecalesUfc100Ml;
    }

    public void setTxtLactivadosColiformesFecalesUfc100Ml(
        InputText txtLactivadosColiformesFecalesUfc100Ml) {
        this.txtLactivadosColiformesFecalesUfc100Ml = txtLactivadosColiformesFecalesUfc100Ml;
    }

    public InputText getTxtLactivadosDboMgL() {
        return txtLactivadosDboMgL;
    }

    public void setTxtLactivadosDboMgL(InputText txtLactivadosDboMgL) {
        this.txtLactivadosDboMgL = txtLactivadosDboMgL;
    }

    public InputText getTxtLactivadosDistanciaALinderos() {
        return txtLactivadosDistanciaALinderos;
    }

    public void setTxtLactivadosDistanciaALinderos(
        InputText txtLactivadosDistanciaALinderos) {
        this.txtLactivadosDistanciaALinderos = txtLactivadosDistanciaALinderos;
    }

    public InputText getTxtLactivadosDqoMgL() {
        return txtLactivadosDqoMgL;
    }

    public void setTxtLactivadosDqoMgL(InputText txtLactivadosDqoMgL) {
        this.txtLactivadosDqoMgL = txtLactivadosDqoMgL;
    }

    public InputText getTxtLactivadosEColiUfc100Ml() {
        return txtLactivadosEColiUfc100Ml;
    }

    public void setTxtLactivadosEColiUfc100Ml(
        InputText txtLactivadosEColiUfc100Ml) {
        this.txtLactivadosEColiUfc100Ml = txtLactivadosEColiUfc100Ml;
    }

    public InputText getTxtLactivadosEspesorDeMurosM() {
        return txtLactivadosEspesorDeMurosM;
    }

    public void setTxtLactivadosEspesorDeMurosM(
        InputText txtLactivadosEspesorDeMurosM) {
        this.txtLactivadosEspesorDeMurosM = txtLactivadosEspesorDeMurosM;
    }

    public InputText getTxtLactivadosEspesorLosaM() {
        return txtLactivadosEspesorLosaM;
    }

    public void setTxtLactivadosEspesorLosaM(
        InputText txtLactivadosEspesorLosaM) {
        this.txtLactivadosEspesorLosaM = txtLactivadosEspesorLosaM;
    }

    public InputText getTxtLactivadosHuevosDeHelmintosHuevosLitro() {
        return txtLactivadosHuevosDeHelmintosHuevosLitro;
    }

    public void setTxtLactivadosHuevosDeHelmintosHuevosLitro(
        InputText txtLactivadosHuevosDeHelmintosHuevosLitro) {
        this.txtLactivadosHuevosDeHelmintosHuevosLitro = txtLactivadosHuevosDeHelmintosHuevosLitro;
    }

    public InputText getTxtLactivadosLongitudM() {
        return txtLactivadosLongitudM;
    }

    public void setTxtLactivadosLongitudM(InputText txtLactivadosLongitudM) {
        this.txtLactivadosLongitudM = txtLactivadosLongitudM;
    }

    public InputText getTxtLactivadosLongitudMUnidad() {
        return txtLactivadosLongitudMUnidad;
    }

    public void setTxtLactivadosLongitudMUnidad(
        InputText txtLactivadosLongitudMUnidad) {
        this.txtLactivadosLongitudMUnidad = txtLactivadosLongitudMUnidad;
    }

    public InputText getTxtLactivadosNitogenoTotalMgL() {
        return txtLactivadosNitogenoTotalMgL;
    }

    public void setTxtLactivadosNitogenoTotalMgL(
        InputText txtLactivadosNitogenoTotalMgL) {
        this.txtLactivadosNitogenoTotalMgL = txtLactivadosNitogenoTotalMgL;
    }

    public InputText getTxtLactivadosNumeroDeUnidades() {
        return txtLactivadosNumeroDeUnidades;
    }

    public void setTxtLactivadosNumeroDeUnidades(
        InputText txtLactivadosNumeroDeUnidades) {
        this.txtLactivadosNumeroDeUnidades = txtLactivadosNumeroDeUnidades;
    }

    public InputText getTxtLactivadosProduccionDeLodosKgDia() {
        return txtLactivadosProduccionDeLodosKgDia;
    }

    public void setTxtLactivadosProduccionDeLodosKgDia(
        InputText txtLactivadosProduccionDeLodosKgDia) {
        this.txtLactivadosProduccionDeLodosKgDia = txtLactivadosProduccionDeLodosKgDia;
    }

    public InputText getTxtLactivadosProfundidadUtilMUnidad() {
        return txtLactivadosProfundidadUtilMUnidad;
    }

    public void setTxtLactivadosProfundidadUtilMUnidad(
        InputText txtLactivadosProfundidadUtilMUnidad) {
        this.txtLactivadosProfundidadUtilMUnidad = txtLactivadosProfundidadUtilMUnidad;
    }

    public InputText getTxtLactivadosQLS() {
        return txtLactivadosQLS;
    }

    public void setTxtLactivadosQLS(InputText txtLactivadosQLS) {
        this.txtLactivadosQLS = txtLactivadosQLS;
    }

    public InputText getTxtLactivadosRelacAMReco0204() {
        return txtLactivadosRelacAMReco0204;
    }

    public void setTxtLactivadosRelacAMReco0204(
        InputText txtLactivadosRelacAMReco0204) {
        this.txtLactivadosRelacAMReco0204 = txtLactivadosRelacAMReco0204;
    }

    public InputText getTxtLactivadosSstMgL() {
        return txtLactivadosSstMgL;
    }

    public void setTxtLactivadosSstMgL(InputText txtLactivadosSstMgL) {
        this.txtLactivadosSstMgL = txtLactivadosSstMgL;
    }

    public InputText getTxtLactivadosSulfatosMgL() {
        return txtLactivadosSulfatosMgL;
    }

    public void setTxtLactivadosSulfatosMgL(InputText txtLactivadosSulfatosMgL) {
        this.txtLactivadosSulfatosMgL = txtLactivadosSulfatosMgL;
    }

    public InputText getTxtLactivadosTemperaturaC() {
        return txtLactivadosTemperaturaC;
    }

    public void setTxtLactivadosTemperaturaC(
        InputText txtLactivadosTemperaturaC) {
        this.txtLactivadosTemperaturaC = txtLactivadosTemperaturaC;
    }

    public InputText getTxtLactivadosTrh() {
        return txtLactivadosTrh;
    }

    public void setTxtLactivadosTrh(InputText txtLactivadosTrh) {
        this.txtLactivadosTrh = txtLactivadosTrh;
    }

    public InputText getTxtLactivadosVolumenDelTanqueDeAeracion() {
        return txtLactivadosVolumenDelTanqueDeAeracion;
    }

    public void setTxtLactivadosVolumenDelTanqueDeAeracion(
        InputText txtLactivadosVolumenDelTanqueDeAeracion) {
        this.txtLactivadosVolumenDelTanqueDeAeracion = txtLactivadosVolumenDelTanqueDeAeracion;
    }

    public InputText getTxtLactivadosXvMgLSsvlmRecom15003000() {
        return txtLactivadosXvMgLSsvlmRecom15003000;
    }

    public void setTxtLactivadosXvMgLSsvlmRecom15003000(
        InputText txtLactivadosXvMgLSsvlmRecom15003000) {
        this.txtLactivadosXvMgLSsvlmRecom15003000 = txtLactivadosXvMgLSsvlmRecom15003000;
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

    public List<TecnologiaTratamientoAguaLodosActivadosDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaLodosActivados();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaLodosActivadosDTO> tecnologiaTratamientoAguaLodosActivadosDTO) {
        this.data = tecnologiaTratamientoAguaLodosActivadosDTO;
    }

    public TecnologiaTratamientoAguaLodosActivadosDTO getSelectedTecnologiaTratamientoAguaLodosActivados() {
        return selectedTecnologiaTratamientoAguaLodosActivados;
    }

    public void setSelectedTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivadosDTO tecnologiaTratamientoAguaLodosActivados) {
        this.selectedTecnologiaTratamientoAguaLodosActivados = tecnologiaTratamientoAguaLodosActivados;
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
