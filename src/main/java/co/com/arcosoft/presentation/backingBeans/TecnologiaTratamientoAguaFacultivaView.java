
package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFacultivaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

import org.apache.commons.collections4.SetValuedMap;
import org.apache.poi.hssf.record.chart.BarRecord;
import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.event.RowEditEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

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
import javax.faces.model.SelectItem;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class TecnologiaTratamientoAguaFacultivaView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaFacultivaView.class);
	
	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;
	private int activeTapIndex = 0;
	private InputText txtTotalRegistros;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	
	private Double calculoAreafinal;
	private InputText txtDistanciaLinderosParaArea;
	
	private InputText alternativaStdId;
	private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
	private InputText txtApdcDbo5PercapitaKghabdia;
	private InputText txtApdcDqoPercapitaKghabdia;
	private InputText txtApdcEcoliPercapitaUfchabdia;
	private InputText txtApdcHuevosHelmintosPercapitaHuevosl;
	private InputText txtApdcNitrogenoTotalPercapitaKghabdia;
	private InputText txtApdcSstPercapitaKghabdia;
	private InputText txtApdcSulfatosPercapitaKghabdia;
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
	private SelectOneMenu txtDdMunicipio;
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
	private InputText txtEstado;

	private InputText txtFacultivaAComp1;
	private InputText txtFacultivaAreaRequeridaHectareas;
	private InputText txtFacultivaAsCoronaM2;
	private InputText txtFacultivaAsLYB;
	private InputText txtFacultivaAsUtilM2;
	private InputText txtFacultivaBArribaUtilAsumido;
	private InputText txtFacultivaBEnElFondo;
	private InputText txtFacultivaBL;
	private InputText txtFacultivaBUtilM;
	private InputText txtFacultivaBordeLibre;
	private InputText txtFacultivaCargaOrganicaAAplicarDbo;
	private InputText txtFacultivaCargaOrganicaAAplicarDqo;
	private InputText txtFacultivaCargaOrganicaSuperficialDbohadia;
	private InputText txtFacultivaChequeoTrh;
	private InputText txtFacultivaChequeoTrhCumple;
	private InputText txtFacultivaColiformesFecalesUfc100Ml;
	private InputText txtFacultivaConcretosIncRefuerzo;
	private InputText txtFacultivaDboEfluente;
	private InputText txtFacultivaDboFiltrada;
	private InputText txtFacultivaDboMgl;
	private InputText txtFacultivaDqoMgl;
	private InputText txtFacultivaEColiUfc100Ml;
	private InputText txtFacultivaEficiencia;
	private InputText txtFacultivaEquipoElectromecanico;
	private InputText txtFacultivaExcavaciones;
	private InputText txtFacultivaH;
	private InputText txtFacultivaHUtilM;
	private InputText txtFacultivaHuevosDeHelmintosHuevoslitro;
	private InputText txtFacultivaImpermeabilizaciones;
	private InputText txtFacultivaK1;
	private InputText txtFacultivaKt;
	private InputText txtFacultivaLArribaUtil;
	private InputText txtFacultivaLComp1;
	private InputText txtFacultivaLEnElFondo;
	private InputText txtFacultivaLUtilM;
	private InputText txtFacultivaManejoDeGases;
	private InputText txtFacultivaManejoDeLodos;
	private InputText txtFacultivaNitrogenoTotalMgl;
	private InputText txtFacultivaNuevoTrh;
	private InputText txtFacultivaNumeroDeUnidades;
	private InputText txtFacultivaPorcenRemCf;
	private InputText txtFacultivaPorcenRemDbo5;
	private InputText txtFacultivaPorcenRemHh;
	private InputText txtFacultivaQLs;
	private InputText txtFacultivaS;
	private InputText txtFacultivaSstMgl;
	private InputText txtFacultivaSulfatosMgl;
	private InputText txtFacultivaTalud;
	private InputText txtFacultivaTemperaturaC;
	private InputText txtFacultivaTrh;
	private InputText txtFacultivaTrhQf1;
	private InputText txtFacultivaTrhQf2;
	private InputText txtFacultivaTrhQf3;
	private InputText txtFacultivaTuberias;
	private InputText txtFacultivaVolComp1;
	private InputText txtFacultivaVolComp2;
	private InputText txtFacultivaVolComp3;
	private InputText txtFacultivaVolumenRequerido;
	private InputText txtFacultivaVolumenUtil;
	private InputText txtFacultivaVolumenUtil2;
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
	private SelectOneMenu txtTipoTecnologia;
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
	private List<TecnologiaTratamientoAguaFacultivaDTO> data;
	private TecnologiaTratamientoAguaFacultivaDTO selectedTecnologiaTratamientoAguaFacultiva;
	private TecnologiaTratamientoAguaFacultiva entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public TecnologiaTratamientoAguaFacultivaView() {
		super();
	}

	public void rowEventListener(RowEditEvent e) {
		try {
			TecnologiaTratamientoAguaFacultivaDTO tecnologiaTratamientoAguaFacultivaDTO = (TecnologiaTratamientoAguaFacultivaDTO) e
					.getObject();

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcColiformesFecalesPercapitaUfchabdia());

			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}

			txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcDbo5PercapitaKghabdia());

			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}

			txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcDqoPercapitaKghabdia());

			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}

			txtApdcEcoliPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcEcoliPercapitaUfchabdia());

			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}

			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcHuevosHelmintosPercapitaHuevosl());

			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcNitrogenoTotalPercapitaKghabdia());

			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}

			txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcSstPercapitaKghabdia());

			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}

			txtApdcSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getApdcSulfatosPercapitaKghabdia());

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCaudalMaximoMensual());

			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}

			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCcddDbo5AfluenteKgdia());

			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}

			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCcddDqoAfluenteKgdia());

			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}

			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCcddSstAfluenteKgdia());

			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}

			txtCcddTaTemperaturaAmbienteoc
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCcddTaTemperaturaAmbienteoc());

			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}

			txtCcddTitemperaturaAfluenteoc
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCcddTitemperaturaAfluenteoc());

			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}

			txtCdaColiformesFecalesUfc100ml
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaColiformesFecalesUfc100ml());

			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}

			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaDbomgl());

			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}

			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaDqomlg());

			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}

			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaEcoliUfc100Ml());

			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaHuevosDeHelmintosHuevoslitro());

			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}

			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaNitrogenoTotalmgl());

			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}

			txtCdaPh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaPh());

			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}

			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaSstmgl());

			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}

			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaSulfatosmgl());

			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}

			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCdaTemperatura());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(tecnologiaTratamientoAguaFacultivaDTO.getCompania());

			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}

			txtDdAniocenso.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdAniocenso());

			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}

			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdAreaComercial());

			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}

			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdAreaIndustrial());

			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}

			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdAreaInfiltracionHas());

			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}

			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdAreaInstitucionales());

			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}

			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalDeAguasResidualesComerciales());

			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}

			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalDeAguasResidualesDomesticas());

			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}

			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalDeAguasResidualesIndustriales());

			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalDeAguasResidualesInstitucionales());

			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}

			txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalDeInfiltracionLs());

			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}

			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCaudalTotalDeAguasResiduales());

			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}

			txtDdCenso2018.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCenso2018());

			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}

			txtDdCoberturaDeAlcantarillado
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdCoberturaDeAlcantarillado());

			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}

			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdDotacionNeta());

			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}

			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdFactorDeRetorno());

			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					tecnologiaTratamientoAguaFacultivaDTO.getDdFactorProduccionDeAguasResidualesComerciales());

			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					tecnologiaTratamientoAguaFacultivaDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					tecnologiaTratamientoAguaFacultivaDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}

			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdInfiltracionLshas());

			if (txtDdMunicipio == null) {
				txtDdMunicipio = new SelectOneMenu();
			}

			txtDdMunicipio.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdMunicipio());

			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}

			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdNumeroDeHabitantesPorVivienda());

			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}

			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdNumeroDeUsuarios());

			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}

			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdPeriodoDeDisenio());

			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}

			txtDdPlanta.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdPlanta());

			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}

			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdPoblacionActual());

			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}

			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdPoblacionEsperada());

			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}

			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdQmedioLs());

			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}

			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdTasaGeometrica());

			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}

			txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcCaudalDeCadaReactor());

			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}

			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcCaudalDeDiseniols());

			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}

			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcCaudalMaximols());

			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}

			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcCaudalMediols());

			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}

			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcDboMgl());

			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}

			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcDqoMgl());

			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}

			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcNumeroDeUnidades());

			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}

			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getDdcSstMgl());

			if (txtEstado == null) {
				txtEstado = new InputText();
			}

			txtEstado.setValue(tecnologiaTratamientoAguaFacultivaDTO.getEstado());

			if (txtFacultivaAComp1 == null) {
				txtFacultivaAComp1 = new InputText();
			}

			txtFacultivaAComp1.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaAComp1());

			if (txtFacultivaAreaRequeridaHectareas == null) {
				txtFacultivaAreaRequeridaHectareas = new InputText();
			}

			txtFacultivaAreaRequeridaHectareas
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaAreaRequeridaHectareas());

			if (txtFacultivaAsCoronaM2 == null) {
				txtFacultivaAsCoronaM2 = new InputText();
			}

			txtFacultivaAsCoronaM2.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaAsCoronaM2());

			if (txtFacultivaAsLYB == null) {
				txtFacultivaAsLYB = new InputText();
			}

			txtFacultivaAsLYB.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaAsLYB());

			if (txtFacultivaAsUtilM2 == null) {
				txtFacultivaAsUtilM2 = new InputText();
			}

			txtFacultivaAsUtilM2.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaAsUtilM2());

			if (txtFacultivaBArribaUtilAsumido == null) {
				txtFacultivaBArribaUtilAsumido = new InputText();
			}

			txtFacultivaBArribaUtilAsumido
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaBArribaUtilAsumido());

			if (txtFacultivaBEnElFondo == null) {
				txtFacultivaBEnElFondo = new InputText();
			}

			txtFacultivaBEnElFondo.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaBEnElFondo());

			if (txtFacultivaBL == null) {
				txtFacultivaBL = new InputText();
			}

			txtFacultivaBL.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaBL());

			if (txtFacultivaBUtilM == null) {
				txtFacultivaBUtilM = new InputText();
			}

			txtFacultivaBUtilM.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaBUtilM());

			if (txtFacultivaBordeLibre == null) {
				txtFacultivaBordeLibre = new InputText();
			}

			txtFacultivaBordeLibre.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaBordeLibre());

			if (txtFacultivaCargaOrganicaAAplicarDbo == null) {
				txtFacultivaCargaOrganicaAAplicarDbo = new InputText();
			}

			txtFacultivaCargaOrganicaAAplicarDbo
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaCargaOrganicaAAplicarDbo());

			if (txtFacultivaCargaOrganicaAAplicarDqo == null) {
				txtFacultivaCargaOrganicaAAplicarDqo = new InputText();
			}

			txtFacultivaCargaOrganicaAAplicarDqo
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaCargaOrganicaAAplicarDqo());

			if (txtFacultivaCargaOrganicaSuperficialDbohadia == null) {
				txtFacultivaCargaOrganicaSuperficialDbohadia = new InputText();
			}

			txtFacultivaCargaOrganicaSuperficialDbohadia
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaCargaOrganicaSuperficialDbohadia());

			if (txtFacultivaChequeoTrh == null) {
				txtFacultivaChequeoTrh = new InputText();
			}

			txtFacultivaChequeoTrh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaChequeoTrh());

			if (txtFacultivaChequeoTrhCumple == null) {
				txtFacultivaChequeoTrhCumple = new InputText();
			}

			txtFacultivaChequeoTrhCumple.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaChequeoTrhCumple());

			if (txtFacultivaColiformesFecalesUfc100Ml == null) {
				txtFacultivaColiformesFecalesUfc100Ml = new InputText();
			}

			txtFacultivaColiformesFecalesUfc100Ml
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaColiformesFecalesUfc100Ml());

			if (txtFacultivaConcretosIncRefuerzo == null) {
				txtFacultivaConcretosIncRefuerzo = new InputText();
			}

			txtFacultivaConcretosIncRefuerzo
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaConcretosIncRefuerzo());

			if (txtFacultivaDboEfluente == null) {
				txtFacultivaDboEfluente = new InputText();
			}

			txtFacultivaDboEfluente.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaDboEfluente());

			if (txtFacultivaDboFiltrada == null) {
				txtFacultivaDboFiltrada = new InputText();
			}

			txtFacultivaDboFiltrada.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaDboFiltrada());

			if (txtFacultivaDboMgl == null) {
				txtFacultivaDboMgl = new InputText();
			}

			txtFacultivaDboMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaDboMgl());

			if (txtFacultivaDqoMgl == null) {
				txtFacultivaDqoMgl = new InputText();
			}

			txtFacultivaDqoMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaDqoMgl());

			if (txtFacultivaEColiUfc100Ml == null) {
				txtFacultivaEColiUfc100Ml = new InputText();
			}

			txtFacultivaEColiUfc100Ml.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaEColiUfc100Ml());

			if (txtFacultivaEficiencia == null) {
				txtFacultivaEficiencia = new InputText();
			}

			txtFacultivaEficiencia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaEficiencia());

			if (txtFacultivaEquipoElectromecanico == null) {
				txtFacultivaEquipoElectromecanico = new InputText();
			}

			txtFacultivaEquipoElectromecanico
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaEquipoElectromecanico());

			if (txtFacultivaExcavaciones == null) {
				txtFacultivaExcavaciones = new InputText();
			}

			txtFacultivaExcavaciones.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaExcavaciones());

			if (txtFacultivaH == null) {
				txtFacultivaH = new InputText();
			}

			txtFacultivaH.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaH());

			if (txtFacultivaHUtilM == null) {
				txtFacultivaHUtilM = new InputText();
			}

			txtFacultivaHUtilM.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaHUtilM());

			if (txtFacultivaHuevosDeHelmintosHuevoslitro == null) {
				txtFacultivaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtFacultivaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaHuevosDeHelmintosHuevoslitro());

			if (txtFacultivaImpermeabilizaciones == null) {
				txtFacultivaImpermeabilizaciones = new InputText();
			}

			txtFacultivaImpermeabilizaciones
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaImpermeabilizaciones());

			if (txtFacultivaK1 == null) {
				txtFacultivaK1 = new InputText();
			}

			txtFacultivaK1.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaK1());

			if (txtFacultivaKt == null) {
				txtFacultivaKt = new InputText();
			}

			txtFacultivaKt.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaKt());

			if (txtFacultivaLArribaUtil == null) {
				txtFacultivaLArribaUtil = new InputText();
			}

			txtFacultivaLArribaUtil.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaLArribaUtil());

			if (txtFacultivaLComp1 == null) {
				txtFacultivaLComp1 = new InputText();
			}

			txtFacultivaLComp1.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaLComp1());

			if (txtFacultivaLEnElFondo == null) {
				txtFacultivaLEnElFondo = new InputText();
			}

			txtFacultivaLEnElFondo.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaLEnElFondo());

			if (txtFacultivaLUtilM == null) {
				txtFacultivaLUtilM = new InputText();
			}

			txtFacultivaLUtilM.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaLUtilM());

			if (txtFacultivaManejoDeGases == null) {
				txtFacultivaManejoDeGases = new InputText();
			}

			txtFacultivaManejoDeGases.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaManejoDeGases());

			if (txtFacultivaManejoDeLodos == null) {
				txtFacultivaManejoDeLodos = new InputText();
			}

			txtFacultivaManejoDeLodos.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaManejoDeLodos());

			if (txtFacultivaNitrogenoTotalMgl == null) {
				txtFacultivaNitrogenoTotalMgl = new InputText();
			}

			txtFacultivaNitrogenoTotalMgl
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaNitrogenoTotalMgl());

			if (txtFacultivaNuevoTrh == null) {
				txtFacultivaNuevoTrh = new InputText();
			}

			txtFacultivaNuevoTrh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaNuevoTrh());

			if (txtFacultivaNumeroDeUnidades == null) {
				txtFacultivaNumeroDeUnidades = new InputText();
			}

			txtFacultivaNumeroDeUnidades.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaNumeroDeUnidades());

			if (txtFacultivaPorcenRemCf == null) {
				txtFacultivaPorcenRemCf = new InputText();
			}

			txtFacultivaPorcenRemCf.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaPorcenRemCf());

			if (txtFacultivaPorcenRemDbo5 == null) {
				txtFacultivaPorcenRemDbo5 = new InputText();
			}

			txtFacultivaPorcenRemDbo5.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaPorcenRemDbo5());

			if (txtFacultivaPorcenRemHh == null) {
				txtFacultivaPorcenRemHh = new InputText();
			}

			txtFacultivaPorcenRemHh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaPorcenRemHh());

			if (txtFacultivaQLs == null) {
				txtFacultivaQLs = new InputText();
			}

			txtFacultivaQLs.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaQLs());

			if (txtFacultivaS == null) {
				txtFacultivaS = new InputText();
			}

			txtFacultivaS.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaS());

			if (txtFacultivaSstMgl == null) {
				txtFacultivaSstMgl = new InputText();
			}

			txtFacultivaSstMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaSstMgl());

			if (txtFacultivaSulfatosMgl == null) {
				txtFacultivaSulfatosMgl = new InputText();
			}

			txtFacultivaSulfatosMgl.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaSulfatosMgl());

			if (txtFacultivaTalud == null) {
				txtFacultivaTalud = new InputText();
			}

			txtFacultivaTalud.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTalud());

			if (txtFacultivaTemperaturaC == null) {
				txtFacultivaTemperaturaC = new InputText();
			}

			txtFacultivaTemperaturaC.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTemperaturaC());

			if (txtFacultivaTrh == null) {
				txtFacultivaTrh = new InputText();
			}

			txtFacultivaTrh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTrh());

			if (txtFacultivaTrhQf1 == null) {
				txtFacultivaTrhQf1 = new InputText();
			}

			txtFacultivaTrhQf1.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTrhQf1());

			if (txtFacultivaTrhQf2 == null) {
				txtFacultivaTrhQf2 = new InputText();
			}

			txtFacultivaTrhQf2.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTrhQf2());

			if (txtFacultivaTrhQf3 == null) {
				txtFacultivaTrhQf3 = new InputText();
			}

			txtFacultivaTrhQf3.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTrhQf3());

			if (txtFacultivaTuberias == null) {
				txtFacultivaTuberias = new InputText();
			}

			txtFacultivaTuberias.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaTuberias());

			if (txtFacultivaVolComp1 == null) {
				txtFacultivaVolComp1 = new InputText();
			}

			txtFacultivaVolComp1.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolComp1());

			if (txtFacultivaVolComp2 == null) {
				txtFacultivaVolComp2 = new InputText();
			}

			txtFacultivaVolComp2.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolComp2());

			if (txtFacultivaVolComp3 == null) {
				txtFacultivaVolComp3 = new InputText();
			}

			txtFacultivaVolComp3.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolComp3());

			if (txtFacultivaVolumenRequerido == null) {
				txtFacultivaVolumenRequerido = new InputText();
			}

			txtFacultivaVolumenRequerido.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolumenRequerido());

			if (txtFacultivaVolumenUtil == null) {
				txtFacultivaVolumenUtil = new InputText();
			}

			txtFacultivaVolumenUtil.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolumenUtil());

			if (txtFacultivaVolumenUtil2 == null) {
				txtFacultivaVolumenUtil2 = new InputText();
			}

			txtFacultivaVolumenUtil2.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFacultivaVolumenUtil2());

			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFmmCalcu());

			if (txtPorcenAdministracion == null) {
				txtPorcenAdministracion = new InputText();
			}

			txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaFacultivaDTO.getPorcenAdministracion());

			if (txtPorcenImprevistos == null) {
				txtPorcenImprevistos = new InputText();
			}

			txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaFacultivaDTO.getPorcenImprevistos());

			if (txtPorcenIvaSobreUtilidad == null) {
				txtPorcenIvaSobreUtilidad = new InputText();
			}

			txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaFacultivaDTO.getPorcenIvaSobreUtilidad());

			if (txtPorcenUtilidad == null) {
				txtPorcenUtilidad = new InputText();
			}

			txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaFacultivaDTO.getPorcenUtilidad());

			if (txtSubtotalCostoOcv == null) {
				txtSubtotalCostoOcv = new InputText();
			}

			txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcv());

			if (txtSubtotalCostoOcvAdministracion == null) {
				txtSubtotalCostoOcvAdministracion = new InputText();
			}

			txtSubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcvAdministracion());

			if (txtSubtotalCostoOcvImprevistos == null) {
				txtSubtotalCostoOcvImprevistos = new InputText();
			}

			txtSubtotalCostoOcvImprevistos
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcvImprevistos());

			if (txtSubtotalCostoOcvIvaEquipos == null) {
				txtSubtotalCostoOcvIvaEquipos = new InputText();
			}

			txtSubtotalCostoOcvIvaEquipos
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcvIvaEquipos());

			if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
				txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
			}

			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcvIvaSobreUtilidad());

			if (txtSubtotalCostoOcvUtilidad == null) {
				txtSubtotalCostoOcvUtilidad = new InputText();
			}

			txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalCostoOcvUtilidad());

			if (txtSubtotalRecursos == null) {
				txtSubtotalRecursos = new InputText();
			}

			txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaFacultivaDTO.getSubtotalRecursos());

			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}

			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaFacultivaDTO.getTipoTecnologia());

			if (txtTotalCostoOcvPrimerAnio == null) {
				txtTotalCostoOcvPrimerAnio = new InputText();
			}

			txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaFacultivaDTO.getTotalCostoOcvPrimerAnio());

			if (txtTotalCostoOcvPrimerProyectado == null) {
				txtTotalCostoOcvPrimerProyectado = new InputText();
			}

			txtTotalCostoOcvPrimerProyectado
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getTotalCostoOcvPrimerProyectado());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaFacultivaDTO.getUsuarioDigitacion());

			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}

			txtTecnologiaTratamientoAguaId
					.setValue(tecnologiaTratamientoAguaFacultivaDTO.getTecnologiaTratamientoAguaId());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(tecnologiaTratamientoAguaFacultivaDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAguaFacultiva = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedTecnologiaTratamientoAguaFacultiva = null;
		
		activeTapIndex = 0;
		
		if (dataDetalle != null) {
			dataDetalle = null;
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
			txtCdaColiformesFecalesUfc100ml.setDisabled(false);
		}

		if (txtCdaDbomgl != null) {
			txtCdaDbomgl.setValue(null);
			txtCdaDbomgl.setDisabled(false);
		}

		if (txtCdaDqomlg != null) {
			txtCdaDqomlg.setValue(null);
			txtCdaDqomlg.setDisabled(false);
		}

		if (txtCdaEcoliUfc100Ml != null) {
			txtCdaEcoliUfc100Ml.setValue(null);
			txtCdaEcoliUfc100Ml.setDisabled(false);
		}

		if (txtCdaHuevosDeHelmintosHuevoslitro != null) {
			txtCdaHuevosDeHelmintosHuevoslitro.setValue(null);
			txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		}

		if (txtCdaNitrogenoTotalmgl != null) {
			txtCdaNitrogenoTotalmgl.setValue(null);
			txtCdaNitrogenoTotalmgl.setDisabled(false);
		}

		if (txtCdaPh != null) {
			txtCdaPh.setValue(null);
			txtCdaPh.setDisabled(false);
		}

		if (txtCdaSstmgl != null) {
			txtCdaSstmgl.setValue(null);
			txtCdaSstmgl.setDisabled(false);
		}

		if (txtCdaSulfatosmgl != null) {
			txtCdaSulfatosmgl.setValue(null);
			txtCdaSulfatosmgl.setDisabled(false);
		}

		if (txtCdaTemperatura != null) {
			txtCdaTemperatura.setValue(null);
			txtCdaTemperatura.setDisabled(false);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(true);
		}

		if (txtDdAniocenso != null) {
			txtDdAniocenso.setValue(null);
			txtDdAniocenso.setDisabled(false);
		}

		if (txtDdAreaComercial != null) {
			txtDdAreaComercial.setValue(null);
			txtDdAreaComercial.setDisabled(false);
		}

		if (txtDdAreaIndustrial != null) {
			txtDdAreaIndustrial.setValue(null);
			txtDdAreaIndustrial.setDisabled(false);
		}

		if (txtDdAreaInfiltracionHas != null) {
			txtDdAreaInfiltracionHas.setValue(null);
			txtDdAreaInfiltracionHas.setDisabled(false);
		}

		if (txtDdAreaInstitucionales != null) {
			txtDdAreaInstitucionales.setValue(null);
			txtDdAreaInstitucionales.setDisabled(false);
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
			txtDdCenso2018.setDisabled(false);
		}

		if (txtDdCoberturaDeAlcantarillado != null) {
			txtDdCoberturaDeAlcantarillado.setValue(null);
			txtDdCoberturaDeAlcantarillado.setDisabled(false);
		}

		if (txtDdDotacionNeta != null) {
			txtDdDotacionNeta.setValue(null);
			txtDdDotacionNeta.setDisabled(false);
		}

		if (txtDdFactorDeRetorno != null) {
			txtDdFactorDeRetorno.setValue(null);
			txtDdFactorDeRetorno.setDisabled(false);
		}

		if (txtDdFactorProduccionDeAguasResidualesComerciales != null) {
			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(null);
			txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		}

		if (txtDdFactorProduccionDeAguasResidualesIndustriales != null) {
			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(null);
			txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		}

		if (txtDdFactorProduccionDeAguasResidualesInstitucionales != null) {
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(null);
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		}

		if (txtDdInfiltracionLshas != null) {
			txtDdInfiltracionLshas.setValue(null);
			txtDdInfiltracionLshas.setDisabled(false);
		}

		if (txtDdMunicipio != null) {
			txtDdMunicipio.setValue(null);
			txtDdMunicipio.setDisabled(false);
		}

		if (txtDdNumeroDeHabitantesPorVivienda != null) {
			txtDdNumeroDeHabitantesPorVivienda.setValue(null);
			txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
		}

		if (txtDdNumeroDeUsuarios != null) {
			txtDdNumeroDeUsuarios.setValue(null);
			txtDdNumeroDeUsuarios.setDisabled(true);
		}

		if (txtDdPeriodoDeDisenio != null) {
			txtDdPeriodoDeDisenio.setValue(null);
			txtDdPeriodoDeDisenio.setDisabled(false);
		}

		if (txtDdPlanta != null) {
			txtDdPlanta.setValue(null);
			txtDdPlanta.setDisabled(false);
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
			txtDdTasaGeometrica.setDisabled(false);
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
			txtDdcNumeroDeUnidades.setDisabled(false);
		}

		if (txtDdcSstMgl != null) {
			txtDdcSstMgl.setValue(null);
			txtDdcSstMgl.setDisabled(true);
		}

		if (txtEstado != null) {
			txtEstado.setValue(null);
			txtEstado.setDisabled(true);
		}

		// aparte

		if (txtFacultivaAComp1 != null) {
			txtFacultivaAComp1.setValue(null);
			txtFacultivaAComp1.setDisabled(true);
		}

		if (txtFacultivaAreaRequeridaHectareas != null) {
			txtFacultivaAreaRequeridaHectareas.setValue(null);
			txtFacultivaAreaRequeridaHectareas.setDisabled(true);
		}

		if (txtFacultivaAsCoronaM2 != null) {
			txtFacultivaAsCoronaM2.setValue(null);
			txtFacultivaAsCoronaM2.setDisabled(true);
		}

		if (txtFacultivaAsLYB != null) {
			txtFacultivaAsLYB.setValue(null);
			txtFacultivaAsLYB.setDisabled(true);
		}

		if (txtFacultivaAsUtilM2 != null) {
			txtFacultivaAsUtilM2.setValue(null);
			txtFacultivaAsUtilM2.setDisabled(true);
		}

		if (txtFacultivaBArribaUtilAsumido != null) {
			txtFacultivaBArribaUtilAsumido.setValue(null);
			txtFacultivaBArribaUtilAsumido.setDisabled(false);
		}

		if (txtFacultivaBEnElFondo != null) {
			txtFacultivaBEnElFondo.setValue(null);
			txtFacultivaBEnElFondo.setDisabled(true);
		}

		if (txtFacultivaBL != null) {
			txtFacultivaBL.setValue(null);
			txtFacultivaBL.setDisabled(false);
		}

		if (txtFacultivaBUtilM != null) {
			txtFacultivaBUtilM.setValue(null);
			txtFacultivaBUtilM.setDisabled(true);
		}

		if (txtFacultivaBordeLibre != null) {
			txtFacultivaBordeLibre.setValue(null);
			txtFacultivaBordeLibre.setDisabled(false);
		}

		if (txtFacultivaCargaOrganicaAAplicarDbo != null) {
			txtFacultivaCargaOrganicaAAplicarDbo.setValue(null);
			txtFacultivaCargaOrganicaAAplicarDbo.setDisabled(true);
		}

		if (txtFacultivaCargaOrganicaAAplicarDqo != null) {
			txtFacultivaCargaOrganicaAAplicarDqo.setValue(null);
			txtFacultivaCargaOrganicaAAplicarDqo.setDisabled(true);
		}

		if (txtFacultivaCargaOrganicaSuperficialDbohadia != null) {
			txtFacultivaCargaOrganicaSuperficialDbohadia.setValue(null);
			txtFacultivaCargaOrganicaSuperficialDbohadia.setDisabled(true);
		}

		if (txtFacultivaChequeoTrh != null) {
			txtFacultivaChequeoTrh.setValue(null);
			txtFacultivaChequeoTrh.setDisabled(true);
		}

		if (txtFacultivaChequeoTrhCumple != null) {
			txtFacultivaChequeoTrhCumple.setValue(null);
			txtFacultivaChequeoTrhCumple.setDisabled(true);
		}

		if (txtFacultivaColiformesFecalesUfc100Ml != null) {
			txtFacultivaColiformesFecalesUfc100Ml.setValue(null);
			txtFacultivaColiformesFecalesUfc100Ml.setDisabled(true);
		}

		if (txtFacultivaConcretosIncRefuerzo != null) {
			txtFacultivaConcretosIncRefuerzo.setValue(null);
			txtFacultivaConcretosIncRefuerzo.setDisabled(true);
		}

		if (txtFacultivaDboEfluente != null) {
			txtFacultivaDboEfluente.setValue(null);
			txtFacultivaDboEfluente.setDisabled(true);
		}

		if (txtFacultivaDboFiltrada != null) {
			txtFacultivaDboFiltrada.setValue(null);
			txtFacultivaDboFiltrada.setDisabled(true);
		}

		if (txtFacultivaDboMgl != null) {
			txtFacultivaDboMgl.setValue(null);
			txtFacultivaDboMgl.setDisabled(true);
		}

		if (txtFacultivaDqoMgl != null) {
			txtFacultivaDqoMgl.setValue(null);
			txtFacultivaDqoMgl.setDisabled(true);
		}

		if (txtFacultivaEColiUfc100Ml != null) {
			txtFacultivaEColiUfc100Ml.setValue(null);
			txtFacultivaEColiUfc100Ml.setDisabled(true);
		}

		if (txtFacultivaEficiencia != null) {
			txtFacultivaEficiencia.setValue(null);
			txtFacultivaEficiencia.setDisabled(true);
		}

		if (txtFacultivaEquipoElectromecanico != null) {
			txtFacultivaEquipoElectromecanico.setValue(null);
			txtFacultivaEquipoElectromecanico.setDisabled(true);
		}

		if (txtFacultivaExcavaciones != null) {
			txtFacultivaExcavaciones.setValue(null);
			txtFacultivaExcavaciones.setDisabled(true);
		}

		if (txtFacultivaH != null) {
			txtFacultivaH.setValue(null);
			txtFacultivaH.setDisabled(false);
		}

		if (txtFacultivaHUtilM != null) {
			txtFacultivaHUtilM.setValue(null);
			txtFacultivaHUtilM.setDisabled(true);
		}

		if (txtFacultivaHuevosDeHelmintosHuevoslitro != null) {
			txtFacultivaHuevosDeHelmintosHuevoslitro.setValue(null);
			txtFacultivaHuevosDeHelmintosHuevoslitro.setDisabled(true);
		}

		if (txtFacultivaImpermeabilizaciones != null) {
			txtFacultivaImpermeabilizaciones.setValue(null);
			txtFacultivaImpermeabilizaciones.setDisabled(true);
		}

		if (txtFacultivaK1 != null) {
			txtFacultivaK1.setValue(null);
			txtFacultivaK1.setDisabled(true);
		}

		if (txtFacultivaKt != null) {
			txtFacultivaKt.setValue(null);
			txtFacultivaKt.setDisabled(true);
		}

		if (txtFacultivaLArribaUtil != null) {
			txtFacultivaLArribaUtil.setValue(null);
			txtFacultivaLArribaUtil.setDisabled(true);
		}

		if (txtFacultivaLComp1 != null) {
			txtFacultivaLComp1.setValue(null);
			txtFacultivaLComp1.setDisabled(true);
		}

		if (txtFacultivaLEnElFondo != null) {
			txtFacultivaLEnElFondo.setValue(null);
			txtFacultivaLEnElFondo.setDisabled(true);
		}

		if (txtFacultivaLUtilM != null) {
			txtFacultivaLUtilM.setValue(null);
			txtFacultivaLUtilM.setDisabled(true);
		}

		if (txtFacultivaManejoDeGases != null) {
			txtFacultivaManejoDeGases.setValue(null);
			txtFacultivaManejoDeGases.setDisabled(false);
		}

		if (txtFacultivaManejoDeLodos != null) {
			txtFacultivaManejoDeLodos.setValue(null);
			txtFacultivaManejoDeLodos.setDisabled(false);
		}

		if (txtFacultivaNitrogenoTotalMgl != null) {
			txtFacultivaNitrogenoTotalMgl.setValue(null);
			txtFacultivaNitrogenoTotalMgl.setDisabled(true);
		}

		if (txtFacultivaNuevoTrh != null) {
			txtFacultivaNuevoTrh.setValue(null);
			txtFacultivaNuevoTrh.setDisabled(true);
		}

		if (txtFacultivaNumeroDeUnidades != null) {
			txtFacultivaNumeroDeUnidades.setValue(null);
			txtFacultivaNumeroDeUnidades.setDisabled(true);
		}

		if (txtFacultivaPorcenRemCf != null) {
			txtFacultivaPorcenRemCf.setValue(null);
			txtFacultivaPorcenRemCf.setDisabled(true);
		}

		if (txtFacultivaPorcenRemDbo5 != null) {
			txtFacultivaPorcenRemDbo5.setValue(null);
			txtFacultivaPorcenRemDbo5.setDisabled(true);
		}

		if (txtFacultivaPorcenRemHh != null) {
			txtFacultivaPorcenRemHh.setValue(null);
			txtFacultivaPorcenRemHh.setDisabled(true);
		}

		if (txtFacultivaQLs != null) {
			txtFacultivaQLs.setValue(null);
			txtFacultivaQLs.setDisabled(true);
		}

		if (txtFacultivaS != null) {
			txtFacultivaS.setValue(null);
			txtFacultivaS.setDisabled(false);
		}

		if (txtFacultivaSstMgl != null) {
			txtFacultivaSstMgl.setValue(null);
			txtFacultivaSstMgl.setDisabled(true);
		}

		if (txtFacultivaSulfatosMgl != null) {
			txtFacultivaSulfatosMgl.setValue(null);
			txtFacultivaSulfatosMgl.setDisabled(true);
		}

		if (txtFacultivaTalud != null) {
			txtFacultivaTalud.setValue(null);
			txtFacultivaTalud.setDisabled(true);
		}

		if (txtFacultivaTemperaturaC != null) {
			txtFacultivaTemperaturaC.setValue(null);
			txtFacultivaTemperaturaC.setDisabled(true);
		}

		if (txtFacultivaTrh != null) {
			txtFacultivaTrh.setValue(null);
			txtFacultivaTrh.setDisabled(true);
		}

		if (txtFacultivaTrhQf1 != null) {
			txtFacultivaTrhQf1.setValue(null);
			txtFacultivaTrhQf1.setDisabled(true);
		}

		if (txtFacultivaTrhQf2 != null) {
			txtFacultivaTrhQf2.setValue(null);
			txtFacultivaTrhQf2.setDisabled(true);
		}

		if (txtFacultivaTrhQf3 != null) {
			txtFacultivaTrhQf3.setValue(null);
			txtFacultivaTrhQf3.setDisabled(true);
		}

		if (txtFacultivaTuberias != null) {
			txtFacultivaTuberias.setValue(null);
			txtFacultivaTuberias.setDisabled(true);
		}

		if (txtFacultivaVolComp1 != null) {
			txtFacultivaVolComp1.setValue(null);
			txtFacultivaVolComp1.setDisabled(true);
		}

		if (txtFacultivaVolComp2 != null) {
			txtFacultivaVolComp2.setValue(null);
			txtFacultivaVolComp2.setDisabled(true);
		}

		if (txtFacultivaVolComp3 != null) {
			txtFacultivaVolComp3.setValue(null);
			txtFacultivaVolComp3.setDisabled(true);
		}

		if (txtFacultivaVolumenRequerido != null) {
			txtFacultivaVolumenRequerido.setValue(null);
			txtFacultivaVolumenRequerido.setDisabled(true);
		}

		if (txtFacultivaVolumenUtil != null) {
			txtFacultivaVolumenUtil.setValue(null);
			txtFacultivaVolumenUtil.setDisabled(true);
		}

		if (txtFacultivaVolumenUtil2 != null) {
			txtFacultivaVolumenUtil2.setValue(null);
			txtFacultivaVolumenUtil2.setDisabled(true);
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

		if (txtTipoTecnologia != null) {
			txtTipoTecnologia.setValue(null);
			txtTipoTecnologia.setDisabled(false);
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
			btnSave.setDisabled(false);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(false);
		}

		return "";
	}

	public void listener_txtFechaCreacion() {
		Date inputDate = (Date) txtFechaCreacion.getValue();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public void listener_txtFechaModificacion() {
		Date inputDate = (Date) txtFechaModificacion.getValue();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public void listener_txtId() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = (tecnologiaTratamientoAguaId != null)
					? businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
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
			txtEstado.setDisabled(false);
			txtFacultivaAComp1.setDisabled(false);
			txtFacultivaAreaRequeridaHectareas.setDisabled(false);
			txtFacultivaAsCoronaM2.setDisabled(false);
			txtFacultivaAsLYB.setDisabled(false);
			txtFacultivaAsUtilM2.setDisabled(false);
			txtFacultivaBArribaUtilAsumido.setDisabled(false);
			txtFacultivaBEnElFondo.setDisabled(false);
			txtFacultivaBL.setDisabled(false);
			txtFacultivaBUtilM.setDisabled(false);
			txtFacultivaBordeLibre.setDisabled(false);
			txtFacultivaCargaOrganicaAAplicarDbo.setDisabled(false);
			txtFacultivaCargaOrganicaAAplicarDqo.setDisabled(false);
			txtFacultivaCargaOrganicaSuperficialDbohadia.setDisabled(false);
			txtFacultivaChequeoTrh.setDisabled(false);
			txtFacultivaChequeoTrhCumple.setDisabled(false);
			txtFacultivaColiformesFecalesUfc100Ml.setDisabled(false);
			txtFacultivaConcretosIncRefuerzo.setDisabled(false);
			txtFacultivaDboEfluente.setDisabled(false);
			txtFacultivaDboFiltrada.setDisabled(false);
			txtFacultivaDboMgl.setDisabled(false);
			txtFacultivaDqoMgl.setDisabled(false);
			txtFacultivaEColiUfc100Ml.setDisabled(false);
			txtFacultivaEficiencia.setDisabled(false);
			txtFacultivaEquipoElectromecanico.setDisabled(false);
			txtFacultivaExcavaciones.setDisabled(false);
			txtFacultivaH.setDisabled(false);
			txtFacultivaHUtilM.setDisabled(false);
			txtFacultivaHuevosDeHelmintosHuevoslitro.setDisabled(false);
			txtFacultivaImpermeabilizaciones.setDisabled(false);
			txtFacultivaK1.setDisabled(false);
			txtFacultivaKt.setDisabled(false);
			txtFacultivaLArribaUtil.setDisabled(false);
			txtFacultivaLComp1.setDisabled(false);
			txtFacultivaLEnElFondo.setDisabled(false);
			txtFacultivaLUtilM.setDisabled(false);
			txtFacultivaManejoDeGases.setDisabled(false);
			txtFacultivaManejoDeLodos.setDisabled(false);
			txtFacultivaNitrogenoTotalMgl.setDisabled(false);
			txtFacultivaNuevoTrh.setDisabled(false);
			txtFacultivaNumeroDeUnidades.setDisabled(false);
			txtFacultivaPorcenRemCf.setDisabled(false);
			txtFacultivaPorcenRemDbo5.setDisabled(false);
			txtFacultivaPorcenRemHh.setDisabled(false);
			txtFacultivaQLs.setDisabled(false);
			txtFacultivaS.setDisabled(false);
			txtFacultivaSstMgl.setDisabled(false);
			txtFacultivaSulfatosMgl.setDisabled(false);
			txtFacultivaTalud.setDisabled(false);
			txtFacultivaTemperaturaC.setDisabled(false);
			txtFacultivaTrh.setDisabled(false);
			txtFacultivaTrhQf1.setDisabled(false);
			txtFacultivaTrhQf2.setDisabled(false);
			txtFacultivaTrhQf3.setDisabled(false);
			txtFacultivaTuberias.setDisabled(false);
			txtFacultivaVolComp1.setDisabled(false);
			txtFacultivaVolComp2.setDisabled(false);
			txtFacultivaVolComp3.setDisabled(false);
			txtFacultivaVolumenRequerido.setDisabled(false);
			txtFacultivaVolumenUtil.setDisabled(false);
			txtFacultivaVolumenUtil2.setDisabled(false);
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
			txtTipoTecnologia.setDisabled(false);
			txtTotalCostoOcvPrimerAnio.setDisabled(false);
			txtTotalCostoOcvPrimerProyectado.setDisabled(false);
			txtUsuarioDigitacion.setDisabled(false);
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setDisabled(false);
			txtTecnologiaTratamientoAguaId.setDisabled(false);
			btnSave.setDisabled(false);
		} else {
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
			txtDdFactorProduccionDeAguasResidualesComerciales
					.setValue(entity.getDdFactorProduccionDeAguasResidualesComerciales());
			txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesIndustriales
					.setValue(entity.getDdFactorProduccionDeAguasResidualesIndustriales());
			txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesInstitucionales
					.setValue(entity.getDdFactorProduccionDeAguasResidualesInstitucionales());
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
			txtEstado.setValue(entity.getEstado());
			txtEstado.setDisabled(false);
			txtFacultivaAComp1.setValue(entity.getFacultivaAComp1());
			txtFacultivaAComp1.setDisabled(false);
			txtFacultivaAreaRequeridaHectareas.setValue(entity.getFacultivaAreaRequeridaHectareas());
			txtFacultivaAreaRequeridaHectareas.setDisabled(false);
			txtFacultivaAsCoronaM2.setValue(entity.getFacultivaAsCoronaM2());
			txtFacultivaAsCoronaM2.setDisabled(false);
			txtFacultivaAsLYB.setValue(entity.getFacultivaAsLYB());
			txtFacultivaAsLYB.setDisabled(false);
			txtFacultivaAsUtilM2.setValue(entity.getFacultivaAsUtilM2());
			txtFacultivaAsUtilM2.setDisabled(false);
			txtFacultivaBArribaUtilAsumido.setValue(entity.getFacultivaBArribaUtilAsumido());
			txtFacultivaBArribaUtilAsumido.setDisabled(false);
			txtFacultivaBEnElFondo.setValue(entity.getFacultivaBEnElFondo());
			txtFacultivaBEnElFondo.setDisabled(false);
			txtFacultivaBL.setValue(entity.getFacultivaBL());
			txtFacultivaBL.setDisabled(false);
			txtFacultivaBUtilM.setValue(entity.getFacultivaBUtilM());
			txtFacultivaBUtilM.setDisabled(false);
			txtFacultivaBordeLibre.setValue(entity.getFacultivaBordeLibre());
			txtFacultivaBordeLibre.setDisabled(false);
			txtFacultivaCargaOrganicaAAplicarDbo.setValue(entity.getFacultivaCargaOrganicaAAplicarDbo());
			txtFacultivaCargaOrganicaAAplicarDbo.setDisabled(false);
			txtFacultivaCargaOrganicaAAplicarDqo.setValue(entity.getFacultivaCargaOrganicaAAplicarDqo());
			txtFacultivaCargaOrganicaAAplicarDqo.setDisabled(false);
			txtFacultivaCargaOrganicaSuperficialDbohadia
					.setValue(entity.getFacultivaCargaOrganicaSuperficialDbohadia());
			txtFacultivaCargaOrganicaSuperficialDbohadia.setDisabled(false);
			txtFacultivaChequeoTrh.setValue(entity.getFacultivaChequeoTrh());
			txtFacultivaChequeoTrh.setDisabled(false);
			txtFacultivaChequeoTrhCumple.setValue(entity.getFacultivaChequeoTrhCumple());
			txtFacultivaChequeoTrhCumple.setDisabled(false);
			txtFacultivaColiformesFecalesUfc100Ml.setValue(entity.getFacultivaColiformesFecalesUfc100Ml());
			txtFacultivaColiformesFecalesUfc100Ml.setDisabled(false);
			txtFacultivaConcretosIncRefuerzo.setValue(entity.getFacultivaConcretosIncRefuerzo());
			txtFacultivaConcretosIncRefuerzo.setDisabled(false);
			txtFacultivaDboEfluente.setValue(entity.getFacultivaDboEfluente());
			txtFacultivaDboEfluente.setDisabled(false);
			txtFacultivaDboFiltrada.setValue(entity.getFacultivaDboFiltrada());
			txtFacultivaDboFiltrada.setDisabled(false);
			txtFacultivaDboMgl.setValue(entity.getFacultivaDboMgl());
			txtFacultivaDboMgl.setDisabled(false);
			txtFacultivaDqoMgl.setValue(entity.getFacultivaDqoMgl());
			txtFacultivaDqoMgl.setDisabled(false);
			txtFacultivaEColiUfc100Ml.setValue(entity.getFacultivaEColiUfc100Ml());
			txtFacultivaEColiUfc100Ml.setDisabled(false);
			txtFacultivaEficiencia.setValue(entity.getFacultivaEficiencia());
			txtFacultivaEficiencia.setDisabled(false);
			txtFacultivaEquipoElectromecanico.setValue(entity.getFacultivaEquipoElectromecanico());
			txtFacultivaEquipoElectromecanico.setDisabled(false);
			txtFacultivaExcavaciones.setValue(entity.getFacultivaExcavaciones());
			txtFacultivaExcavaciones.setDisabled(false);
			txtFacultivaH.setValue(entity.getFacultivaH());
			txtFacultivaH.setDisabled(false);
			txtFacultivaHUtilM.setValue(entity.getFacultivaHUtilM());
			txtFacultivaHUtilM.setDisabled(false);
			txtFacultivaHuevosDeHelmintosHuevoslitro.setValue(entity.getFacultivaHuevosDeHelmintosHuevoslitro());
			txtFacultivaHuevosDeHelmintosHuevoslitro.setDisabled(false);
			txtFacultivaImpermeabilizaciones.setValue(entity.getFacultivaImpermeabilizaciones());
			txtFacultivaImpermeabilizaciones.setDisabled(false);
			txtFacultivaK1.setValue(entity.getFacultivaK1());
			txtFacultivaK1.setDisabled(false);
			txtFacultivaKt.setValue(entity.getFacultivaKt());
			txtFacultivaKt.setDisabled(false);
			txtFacultivaLArribaUtil.setValue(entity.getFacultivaLArribaUtil());
			txtFacultivaLArribaUtil.setDisabled(false);
			txtFacultivaLComp1.setValue(entity.getFacultivaLComp1());
			txtFacultivaLComp1.setDisabled(false);
			txtFacultivaLEnElFondo.setValue(entity.getFacultivaLEnElFondo());
			txtFacultivaLEnElFondo.setDisabled(false);
			txtFacultivaLUtilM.setValue(entity.getFacultivaLUtilM());
			txtFacultivaLUtilM.setDisabled(false);
			txtFacultivaManejoDeGases.setValue(entity.getFacultivaManejoDeGases());
			txtFacultivaManejoDeGases.setDisabled(false);
			txtFacultivaManejoDeLodos.setValue(entity.getFacultivaManejoDeLodos());
			txtFacultivaManejoDeLodos.setDisabled(false);
			txtFacultivaNitrogenoTotalMgl.setValue(entity.getFacultivaNitrogenoTotalMgl());
			txtFacultivaNitrogenoTotalMgl.setDisabled(false);
			txtFacultivaNuevoTrh.setValue(entity.getFacultivaNuevoTrh());
			txtFacultivaNuevoTrh.setDisabled(false);
			txtFacultivaNumeroDeUnidades.setValue(entity.getFacultivaNumeroDeUnidades());
			txtFacultivaNumeroDeUnidades.setDisabled(false);
			txtFacultivaPorcenRemCf.setValue(entity.getFacultivaPorcenRemCf());
			txtFacultivaPorcenRemCf.setDisabled(false);
			txtFacultivaPorcenRemDbo5.setValue(entity.getFacultivaPorcenRemDbo5());
			txtFacultivaPorcenRemDbo5.setDisabled(false);
			txtFacultivaPorcenRemHh.setValue(entity.getFacultivaPorcenRemHh());
			txtFacultivaPorcenRemHh.setDisabled(false);
			txtFacultivaQLs.setValue(entity.getFacultivaQLs());
			txtFacultivaQLs.setDisabled(false);
			txtFacultivaS.setValue(entity.getFacultivaS());
			txtFacultivaS.setDisabled(false);
			txtFacultivaSstMgl.setValue(entity.getFacultivaSstMgl());
			txtFacultivaSstMgl.setDisabled(false);
			txtFacultivaSulfatosMgl.setValue(entity.getFacultivaSulfatosMgl());
			txtFacultivaSulfatosMgl.setDisabled(false);
			txtFacultivaTalud.setValue(entity.getFacultivaTalud());
			txtFacultivaTalud.setDisabled(false);
			txtFacultivaTemperaturaC.setValue(entity.getFacultivaTemperaturaC());
			txtFacultivaTemperaturaC.setDisabled(false);
			txtFacultivaTrh.setValue(entity.getFacultivaTrh());
			txtFacultivaTrh.setDisabled(false);
			txtFacultivaTrhQf1.setValue(entity.getFacultivaTrhQf1());
			txtFacultivaTrhQf1.setDisabled(false);
			txtFacultivaTrhQf2.setValue(entity.getFacultivaTrhQf2());
			txtFacultivaTrhQf2.setDisabled(false);
			txtFacultivaTrhQf3.setValue(entity.getFacultivaTrhQf3());
			txtFacultivaTrhQf3.setDisabled(false);
			txtFacultivaTuberias.setValue(entity.getFacultivaTuberias());
			txtFacultivaTuberias.setDisabled(false);
			txtFacultivaVolComp1.setValue(entity.getFacultivaVolComp1());
			txtFacultivaVolComp1.setDisabled(false);
			txtFacultivaVolComp2.setValue(entity.getFacultivaVolComp2());
			txtFacultivaVolComp2.setDisabled(false);
			txtFacultivaVolComp3.setValue(entity.getFacultivaVolComp3());
			txtFacultivaVolComp3.setDisabled(false);
			txtFacultivaVolumenRequerido.setValue(entity.getFacultivaVolumenRequerido());
			txtFacultivaVolumenRequerido.setDisabled(false);
			txtFacultivaVolumenUtil.setValue(entity.getFacultivaVolumenUtil());
			txtFacultivaVolumenUtil.setDisabled(false);
			txtFacultivaVolumenUtil2.setValue(entity.getFacultivaVolumenUtil2());
			txtFacultivaVolumenUtil2.setDisabled(false);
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
		selectedTecnologiaTratamientoAguaFacultiva = (TecnologiaTratamientoAguaFacultivaDTO) (evt.getComponent().getAttributes().get("selectedTecnologiaTratamientoAguaFacultiva"));
		
		try {
		
		Date date = new Date();
		
		txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcColiformesFecalesPercapitaUfchabdia());
		txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
		txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcDbo5PercapitaKghabdia());
		txtApdcDbo5PercapitaKghabdia.setDisabled(false);
		txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcDqoPercapitaKghabdia());
		txtApdcDqoPercapitaKghabdia.setDisabled(false);
		txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcEcoliPercapitaUfchabdia());
		txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
		txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcHuevosHelmintosPercapitaHuevosl());
		txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
		txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcNitrogenoTotalPercapitaKghabdia());
		txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
		txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcSstPercapitaKghabdia());
		txtApdcSstPercapitaKghabdia.setDisabled(false);
		txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getApdcSulfatosPercapitaKghabdia());
		txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
		txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCaudalMaximoDiario());
		txtCaudalMaximoDiario.setDisabled(false);
		txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCaudalMaximoHorario());
		txtCaudalMaximoHorario.setDisabled(false);
		txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCaudalMaximoMensual());
		txtCaudalMaximoMensual.setDisabled(false);
		txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCcddDbo5AfluenteKgdia());
		txtCcddDbo5AfluenteKgdia.setDisabled(false);
		txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCcddDqoAfluenteKgdia());
		txtCcddDqoAfluenteKgdia.setDisabled(false);
		txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCcddSstAfluenteKgdia());
		txtCcddSstAfluenteKgdia.setDisabled(false);
		txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCcddTaTemperaturaAmbienteoc());
		txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
		txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCcddTitemperaturaAfluenteoc());
		txtCcddTitemperaturaAfluenteoc.setDisabled(false);
		txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaColiformesFecalesUfc100ml());
		txtCdaColiformesFecalesUfc100ml.setDisabled(false);
		txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaDbomgl());
		txtCdaDbomgl.setDisabled(false);
		txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaDqomlg());
		txtCdaDqomlg.setDisabled(false);
		txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaEcoliUfc100Ml());
		txtCdaEcoliUfc100Ml.setDisabled(false);
		txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaHuevosDeHelmintosHuevoslitro());
		txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaNitrogenoTotalmgl());
		txtCdaNitrogenoTotalmgl.setDisabled(false);
		txtCdaPh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaPh());
		txtCdaPh.setDisabled(false);
		txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaSstmgl());
		txtCdaSstmgl.setDisabled(false);
		txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaSulfatosmgl());
		txtCdaSulfatosmgl.setDisabled(false);
		txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCdaTemperatura());
		txtCdaTemperatura.setDisabled(false);
		txtCompania.setValue(selectedTecnologiaTratamientoAguaFacultiva.getCompania());
		txtCompania.setDisabled(false);
		txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdAniocenso());
		txtDdAniocenso.setDisabled(false);
		txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdAreaComercial());
		txtDdAreaComercial.setDisabled(false);
		txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdAreaIndustrial());
		txtDdAreaIndustrial.setDisabled(false);
		txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdAreaInfiltracionHas());
		txtDdAreaInfiltracionHas.setDisabled(false);
		txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdAreaInstitucionales());
		txtDdAreaInstitucionales.setDisabled(false);
		txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalDeAguasResidualesComerciales());
		txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
		txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalDeAguasResidualesDomesticas());
		txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
		txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalDeAguasResidualesIndustriales());
		txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
		txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalDeAguasResidualesInstitucionales());
		txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalDeInfiltracionLs());
		txtDdCaudalDeInfiltracionLs.setDisabled(false);
		txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCaudalTotalDeAguasResiduales());
		txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
		txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCenso2018());
		txtDdCenso2018.setDisabled(false);
		txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdCoberturaDeAlcantarillado());
		txtDdCoberturaDeAlcantarillado.setDisabled(false);
		txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdDotacionNeta());
		txtDdDotacionNeta.setDisabled(false);
		txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdFactorDeRetorno());
		txtDdFactorDeRetorno.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdFactorProduccionDeAguasResidualesComerciales());
		txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdFactorProduccionDeAguasResidualesIndustriales());
		txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdFactorProduccionDeAguasResidualesInstitucionales());
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdInfiltracionLshas());
		txtDdInfiltracionLshas.setDisabled(false);
		txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdMunicipio());
		txtDdMunicipio.setDisabled(false);
		txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdNumeroDeHabitantesPorVivienda());
		txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
		txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdNumeroDeUsuarios());
		txtDdNumeroDeUsuarios.setDisabled(false);
		txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdPeriodoDeDisenio());
		txtDdPeriodoDeDisenio.setDisabled(false);
		txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdPlanta());
		txtDdPlanta.setDisabled(false);
		txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdPoblacionActual());
		txtDdPoblacionActual.setDisabled(false);
		txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdPoblacionEsperada());
		txtDdPoblacionEsperada.setDisabled(false);
		txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdQmedioLs());
		txtDdQmedioLs.setDisabled(false);
		txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdTasaGeometrica());
		txtDdTasaGeometrica.setDisabled(false);
		txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcCaudalDeCadaReactor());
		txtDdcCaudalDeCadaReactor.setDisabled(false);
		txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcCaudalDeDiseniols());
		txtDdcCaudalDeDiseniols.setDisabled(false);
		txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcCaudalMaximols());
		txtDdcCaudalMaximols.setDisabled(false);
		txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcCaudalMediols());
		txtDdcCaudalMediols.setDisabled(false);
		txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcDboMgl());
		txtDdcDboMgl.setDisabled(false);
		txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcDqoMgl());
		txtDdcDqoMgl.setDisabled(false);
		txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcNumeroDeUnidades());
		txtDdcNumeroDeUnidades.setDisabled(false);
		txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getDdcSstMgl());
		txtDdcSstMgl.setDisabled(false);
		txtEstado.setValue(selectedTecnologiaTratamientoAguaFacultiva.getEstado());
		txtEstado.setDisabled(false);
		txtFacultivaAComp1.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaAComp1());
		txtFacultivaAComp1.setDisabled(false);
		txtFacultivaAreaRequeridaHectareas.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaAreaRequeridaHectareas());
		txtFacultivaAreaRequeridaHectareas.setDisabled(false);
		txtFacultivaAsCoronaM2.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaAsCoronaM2());
		txtFacultivaAsCoronaM2.setDisabled(false);
		txtFacultivaAsLYB.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaAsLYB());
		txtFacultivaAsLYB.setDisabled(false);
		txtFacultivaAsUtilM2.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaAsUtilM2());
		txtFacultivaAsUtilM2.setDisabled(false);
		txtFacultivaBArribaUtilAsumido.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaBArribaUtilAsumido());
		txtFacultivaBArribaUtilAsumido.setDisabled(false);
		txtFacultivaBEnElFondo.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaBEnElFondo());
		txtFacultivaBEnElFondo.setDisabled(false);
		txtFacultivaBL.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaBL());
		txtFacultivaBL.setDisabled(false);
		txtFacultivaBUtilM.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaBUtilM());
		txtFacultivaBUtilM.setDisabled(false);
		txtFacultivaBordeLibre.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaBordeLibre());
		txtFacultivaBordeLibre.setDisabled(false);
		txtFacultivaCargaOrganicaAAplicarDbo.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaCargaOrganicaAAplicarDbo());
		txtFacultivaCargaOrganicaAAplicarDbo.setDisabled(false);
		txtFacultivaCargaOrganicaAAplicarDqo.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaCargaOrganicaAAplicarDqo());
		txtFacultivaCargaOrganicaAAplicarDqo.setDisabled(false);
		txtFacultivaCargaOrganicaSuperficialDbohadia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaCargaOrganicaSuperficialDbohadia());
		txtFacultivaCargaOrganicaSuperficialDbohadia.setDisabled(false);
		txtFacultivaChequeoTrh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaChequeoTrh());
		txtFacultivaChequeoTrh.setDisabled(false);
		txtFacultivaChequeoTrhCumple.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaChequeoTrhCumple());
		txtFacultivaChequeoTrhCumple.setDisabled(false);
		txtFacultivaColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaColiformesFecalesUfc100Ml());
		txtFacultivaColiformesFecalesUfc100Ml.setDisabled(false);
		txtFacultivaConcretosIncRefuerzo.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaConcretosIncRefuerzo());
		txtFacultivaConcretosIncRefuerzo.setDisabled(false);
		txtFacultivaDboEfluente.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaDboEfluente());
		txtFacultivaDboEfluente.setDisabled(false);
		txtFacultivaDboFiltrada.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaDboFiltrada());
		txtFacultivaDboFiltrada.setDisabled(false);
		txtFacultivaDboMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaDboMgl());
		txtFacultivaDboMgl.setDisabled(false);
		txtFacultivaDqoMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaDqoMgl());
		txtFacultivaDqoMgl.setDisabled(false);
		txtFacultivaEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaEColiUfc100Ml());
		txtFacultivaEColiUfc100Ml.setDisabled(false);
		txtFacultivaEficiencia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaEficiencia());
		txtFacultivaEficiencia.setDisabled(false);
		txtFacultivaEquipoElectromecanico.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaEquipoElectromecanico());
		txtFacultivaEquipoElectromecanico.setDisabled(false);
		txtFacultivaExcavaciones.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaExcavaciones());
		txtFacultivaExcavaciones.setDisabled(false);
		txtFacultivaH.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaH());
		txtFacultivaH.setDisabled(false);
		txtFacultivaHUtilM.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaHUtilM());
		txtFacultivaHUtilM.setDisabled(false);
		txtFacultivaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaHuevosDeHelmintosHuevoslitro());
		txtFacultivaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		txtFacultivaImpermeabilizaciones.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaImpermeabilizaciones());
		txtFacultivaImpermeabilizaciones.setDisabled(false);
		txtFacultivaK1.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaK1());
		txtFacultivaK1.setDisabled(false);
		txtFacultivaKt.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaKt());
		txtFacultivaKt.setDisabled(false);
		txtFacultivaLArribaUtil.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaLArribaUtil());
		txtFacultivaLArribaUtil.setDisabled(false);
		txtFacultivaLComp1.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaLComp1());
		txtFacultivaLComp1.setDisabled(false);
		txtFacultivaLEnElFondo.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaLEnElFondo());
		txtFacultivaLEnElFondo.setDisabled(false);
		txtFacultivaLUtilM.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaLUtilM());
		txtFacultivaLUtilM.setDisabled(false);
		txtFacultivaManejoDeGases.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaManejoDeGases());
		txtFacultivaManejoDeGases.setDisabled(false);
		txtFacultivaManejoDeLodos.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaManejoDeLodos());
		txtFacultivaManejoDeLodos.setDisabled(false);
		txtFacultivaNitrogenoTotalMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaNitrogenoTotalMgl());
		txtFacultivaNitrogenoTotalMgl.setDisabled(false);
		txtFacultivaNuevoTrh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaNuevoTrh());
		txtFacultivaNuevoTrh.setDisabled(false);
		txtFacultivaNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaNumeroDeUnidades());
		txtFacultivaNumeroDeUnidades.setDisabled(false);
		txtFacultivaPorcenRemCf.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaPorcenRemCf());
		txtFacultivaPorcenRemCf.setDisabled(false);
		txtFacultivaPorcenRemDbo5.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaPorcenRemDbo5());
		txtFacultivaPorcenRemDbo5.setDisabled(false);
		txtFacultivaPorcenRemHh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaPorcenRemHh());
		txtFacultivaPorcenRemHh.setDisabled(false);
		txtFacultivaQLs.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaQLs());
		txtFacultivaQLs.setDisabled(false);
		txtFacultivaS.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaS());
		txtFacultivaS.setDisabled(false);
		txtFacultivaSstMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaSstMgl());
		txtFacultivaSstMgl.setDisabled(false);
		txtFacultivaSulfatosMgl.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaSulfatosMgl());
		txtFacultivaSulfatosMgl.setDisabled(false);
		txtFacultivaTalud.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTalud());
		txtFacultivaTalud.setDisabled(false);
		txtFacultivaTemperaturaC.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTemperaturaC());
		txtFacultivaTemperaturaC.setDisabled(false);
		txtFacultivaTrh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTrh());
		txtFacultivaTrh.setDisabled(false);
		txtFacultivaTrhQf1.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTrhQf1());
		txtFacultivaTrhQf1.setDisabled(false);
		txtFacultivaTrhQf2.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTrhQf2());
		txtFacultivaTrhQf2.setDisabled(false);
		txtFacultivaTrhQf3.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTrhQf3());
		txtFacultivaTrhQf3.setDisabled(false);
		txtFacultivaTuberias.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaTuberias());
		txtFacultivaTuberias.setDisabled(false);
		txtFacultivaVolComp1.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolComp1());
		txtFacultivaVolComp1.setDisabled(false);
		txtFacultivaVolComp2.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolComp2());
		txtFacultivaVolComp2.setDisabled(false);
		txtFacultivaVolComp3.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolComp3());
		txtFacultivaVolComp3.setDisabled(false);
		txtFacultivaVolumenRequerido.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolumenRequerido());
		txtFacultivaVolumenRequerido.setDisabled(false);
		txtFacultivaVolumenUtil.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolumenUtil());
		txtFacultivaVolumenUtil.setDisabled(false);
		txtFacultivaVolumenUtil2.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFacultivaVolumenUtil2());
		txtFacultivaVolumenUtil2.setDisabled(false);
		//txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFechaCreacion());
		//txtFechaCreacion.setDisabled(false);
		txtFechaModificacion.setValue(date);
		txtFechaModificacion.setDisabled(false);
		txtFmd.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmd());
		txtFmd.setDisabled(false);
		txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmdCalcu());
		txtFmdCalcu.setDisabled(false);
		txtFmh.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmh());
		txtFmh.setDisabled(false);
		txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmhCalcu());
		txtFmhCalcu.setDisabled(false);
		txtFmm.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmm());
		txtFmm.setDisabled(false);
		txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaFacultiva.getFmmCalcu());
		txtFmmCalcu.setDisabled(false);
		txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaFacultiva.getPorcenAdministracion());
		txtPorcenAdministracion.setDisabled(false);
		txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaFacultiva.getPorcenImprevistos());
		txtPorcenImprevistos.setDisabled(false);
		txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaFacultiva.getPorcenIvaSobreUtilidad());
		txtPorcenIvaSobreUtilidad.setDisabled(false);
		txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaFacultiva.getPorcenUtilidad());
		txtPorcenUtilidad.setDisabled(false);
		txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcv());
		txtSubtotalCostoOcv.setDisabled(false);
		txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcvAdministracion());
		txtSubtotalCostoOcvAdministracion.setDisabled(false);
		txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcvImprevistos());
		txtSubtotalCostoOcvImprevistos.setDisabled(false);
		txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcvIvaEquipos());
		txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
		txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcvIvaSobreUtilidad());
		txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
		txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalCostoOcvUtilidad());
		txtSubtotalCostoOcvUtilidad.setDisabled(false);
		txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaFacultiva.getSubtotalRecursos());
		txtSubtotalRecursos.setDisabled(false);
		txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaFacultiva.getTipoTecnologia());
		txtTipoTecnologia.setDisabled(false);
		txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaFacultiva.getTotalCostoOcvPrimerAnio());
		txtTotalCostoOcvPrimerAnio.setDisabled(false);
		txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaFacultiva.getTotalCostoOcvPrimerProyectado());
		txtTotalCostoOcvPrimerProyectado.setDisabled(false);
		txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaFacultiva.getUsuarioDigitacion());
		txtUsuarioDigitacion.setDisabled(false);
		txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaFacultiva.getTecnologiaTratamientoAguaId());
		txtTecnologiaTratamientoAguaId.setDisabled(true);
		btnSave.setDisabled(false);
		setShowDialog(true);

		dataDetalle = null;
		dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(
				selectedTecnologiaTratamientoAguaFacultiva.getTecnologiaTratamientoAguaId());

		btnSave.setDisabled(false);
		setShowDialog(true);
		activeTapIndex = 0;
	} catch (Exception e) {
		entity = null;
	}
	return "";
}

	public String action_save() {
		try {
			if ((selectedTecnologiaTratamientoAguaFacultiva == null) && (entity == null)) {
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
			entity = new TecnologiaTratamientoAguaFacultiva();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setEstado("A");
			entity.setFechaCreacion(date);
			
			entity.setAlternativastaid(FacesUtils.checkLong(alternativaStdId));
			
			entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entity.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entity.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entity.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entity.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entity.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entity.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			//entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entity.setDdAreaComercial(FacesUtils.checkDouble(txtDdAreaComercial));
			entity.setDdAreaIndustrial(FacesUtils.checkDouble(txtDdAreaIndustrial));
			entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtDdAreaInfiltracionHas));
			entity.setDdAreaInstitucionales(FacesUtils.checkDouble(txtDdAreaInstitucionales));
			entity.setDdCaudalDeAguasResidualesComerciales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesComerciales));
			entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesDomesticas));
			entity.setDdCaudalDeAguasResidualesIndustriales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesIndustriales));
			entity.setDdCaudalDeAguasResidualesInstitucionales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesInstitucionales));
			entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtDdCaudalDeInfiltracionLs));
			entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtDdCaudalTotalDeAguasResiduales));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtDdCoberturaDeAlcantarillado));
			entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
			entity.setDdFactorDeRetorno(FacesUtils.checkDouble(txtDdFactorDeRetorno));
			entity.setDdFactorProduccionDeAguasResidualesComerciales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesComerciales));
			entity.setDdFactorProduccionDeAguasResidualesIndustriales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesIndustriales));
			entity.setDdFactorProduccionDeAguasResidualesInstitucionales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesInstitucionales));
			entity.setDdInfiltracionLshas(FacesUtils.checkDouble(txtDdInfiltracionLshas));
			entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entity.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entity.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entity.setDdQmedioLs(FacesUtils.checkDouble(txtDdQmedioLs));
			entity.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entity.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entity.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			//entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFacultivaAComp1(FacesUtils.checkDouble(txtFacultivaAComp1));
			entity.setFacultivaAreaRequeridaHectareas(FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas));
			entity.setFacultivaAsCoronaM2(FacesUtils.checkDouble(txtFacultivaAsCoronaM2));
			entity.setFacultivaAsLYB(FacesUtils.checkDouble(txtFacultivaAsLYB));
			entity.setFacultivaAsUtilM2(FacesUtils.checkDouble(txtFacultivaAsUtilM2));
			entity.setFacultivaBArribaUtilAsumido(FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido));
			entity.setFacultivaBEnElFondo(FacesUtils.checkDouble(txtFacultivaBEnElFondo));
			entity.setFacultivaBL(FacesUtils.checkDouble(txtFacultivaBL));
			entity.setFacultivaBUtilM(FacesUtils.checkDouble(txtFacultivaBUtilM));
			entity.setFacultivaBordeLibre(FacesUtils.checkDouble(txtFacultivaBordeLibre));
			entity.setFacultivaCargaOrganicaAAplicarDbo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDbo));
			entity.setFacultivaCargaOrganicaAAplicarDqo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDqo));
			entity.setFacultivaCargaOrganicaSuperficialDbohadia(FacesUtils.checkDouble(txtFacultivaCargaOrganicaSuperficialDbohadia));
			entity.setFacultivaChequeoTrh(FacesUtils.checkDouble(txtFacultivaChequeoTrh));
			entity.setFacultivaChequeoTrhCumple(FacesUtils.checkString(txtFacultivaChequeoTrhCumple));
			entity.setFacultivaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtFacultivaColiformesFecalesUfc100Ml));
			entity.setFacultivaConcretosIncRefuerzo(FacesUtils.checkDouble(txtFacultivaConcretosIncRefuerzo));
			entity.setFacultivaDboEfluente(FacesUtils.checkDouble(txtFacultivaDboEfluente));
			entity.setFacultivaDboFiltrada(FacesUtils.checkDouble(txtFacultivaDboFiltrada));
			entity.setFacultivaDboMgl(FacesUtils.checkDouble(txtFacultivaDboMgl));
			entity.setFacultivaDqoMgl(FacesUtils.checkDouble(txtFacultivaDqoMgl));
			entity.setFacultivaEColiUfc100Ml(FacesUtils.checkDouble(txtFacultivaEColiUfc100Ml));
			entity.setFacultivaEficiencia(FacesUtils.checkDouble(txtFacultivaEficiencia));
			entity.setFacultivaEquipoElectromecanico(FacesUtils.checkDouble(txtFacultivaEquipoElectromecanico));
			entity.setFacultivaExcavaciones(FacesUtils.checkDouble(txtFacultivaExcavaciones));
			entity.setFacultivaH(FacesUtils.checkDouble(txtFacultivaH));
			entity.setFacultivaHUtilM(FacesUtils.checkDouble(txtFacultivaHUtilM));
			entity.setFacultivaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtFacultivaHuevosDeHelmintosHuevoslitro));
			entity.setFacultivaImpermeabilizaciones(FacesUtils.checkDouble(txtFacultivaImpermeabilizaciones));
			entity.setFacultivaK1(FacesUtils.checkDouble(txtFacultivaK1));
			entity.setFacultivaKt(FacesUtils.checkDouble(txtFacultivaKt));
			entity.setFacultivaLArribaUtil(FacesUtils.checkDouble(txtFacultivaLArribaUtil));
			entity.setFacultivaLComp1(FacesUtils.checkDouble(txtFacultivaLComp1));
			entity.setFacultivaLEnElFondo(FacesUtils.checkDouble(txtFacultivaLEnElFondo));
			entity.setFacultivaLUtilM(FacesUtils.checkDouble(txtFacultivaLUtilM));
			entity.setFacultivaManejoDeGases(FacesUtils.checkDouble(txtFacultivaManejoDeGases));
			entity.setFacultivaManejoDeLodos(FacesUtils.checkDouble(txtFacultivaManejoDeLodos));
			entity.setFacultivaNitrogenoTotalMgl(FacesUtils.checkDouble(txtFacultivaNitrogenoTotalMgl));
			entity.setFacultivaNuevoTrh(FacesUtils.checkDouble(txtFacultivaNuevoTrh));
			entity.setFacultivaNumeroDeUnidades(FacesUtils.checkDouble(txtFacultivaNumeroDeUnidades));
			entity.setFacultivaPorcenRemCf(FacesUtils.checkDouble(txtFacultivaPorcenRemCf));
			entity.setFacultivaPorcenRemDbo5(FacesUtils.checkDouble(txtFacultivaPorcenRemDbo5));
			entity.setFacultivaPorcenRemHh(FacesUtils.checkDouble(txtFacultivaPorcenRemHh));
			entity.setFacultivaQLs(FacesUtils.checkDouble(txtFacultivaQLs));
			entity.setFacultivaS(FacesUtils.checkDouble(txtFacultivaS));
			entity.setFacultivaSstMgl(FacesUtils.checkDouble(txtFacultivaSstMgl));
			entity.setFacultivaSulfatosMgl(FacesUtils.checkDouble(txtFacultivaSulfatosMgl));
			entity.setFacultivaTalud(FacesUtils.checkDouble(txtFacultivaTalud));
			entity.setFacultivaTemperaturaC(FacesUtils.checkDouble(txtFacultivaTemperaturaC));
			entity.setFacultivaTrh(FacesUtils.checkDouble(txtFacultivaTrh));
			entity.setFacultivaTrhQf1(FacesUtils.checkDouble(txtFacultivaTrhQf1));
			entity.setFacultivaTrhQf2(FacesUtils.checkDouble(txtFacultivaTrhQf2));
			entity.setFacultivaTrhQf3(FacesUtils.checkDouble(txtFacultivaTrhQf3));
			entity.setFacultivaTuberias(FacesUtils.checkDouble(txtFacultivaTuberias));
			entity.setFacultivaVolComp1(FacesUtils.checkDouble(txtFacultivaVolComp1));
			entity.setFacultivaVolComp2(FacesUtils.checkDouble(txtFacultivaVolComp2));
			entity.setFacultivaVolComp3(FacesUtils.checkDouble(txtFacultivaVolComp3));
			entity.setFacultivaVolumenRequerido(FacesUtils.checkString(txtFacultivaVolumenRequerido));
			entity.setFacultivaVolumenUtil(FacesUtils.checkDouble(txtFacultivaVolumenUtil));
			entity.setFacultivaVolumenUtil2(FacesUtils.checkDouble(txtFacultivaVolumenUtil2));
			//entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			//entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			entity.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			//entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.saveTecnologiaTratamientoAguaFacultiva(entity,dataDetalle);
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
				Long tecnologiaTratamientoAguaId = new Long(
						selectedTecnologiaTratamientoAguaFacultiva.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);
			}

			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entity.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entity.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entity.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entity.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entity.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entity.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entity.setDdAreaComercial(FacesUtils.checkDouble(txtDdAreaComercial));
			entity.setDdAreaIndustrial(FacesUtils.checkDouble(txtDdAreaIndustrial));
			entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtDdAreaInfiltracionHas));
			entity.setDdAreaInstitucionales(FacesUtils.checkDouble(txtDdAreaInstitucionales));
			entity.setDdCaudalDeAguasResidualesComerciales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesComerciales));
			entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesDomesticas));
			entity.setDdCaudalDeAguasResidualesIndustriales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesIndustriales));
			entity.setDdCaudalDeAguasResidualesInstitucionales(FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesInstitucionales));
			entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtDdCaudalDeInfiltracionLs));
			entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtDdCaudalTotalDeAguasResiduales));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtDdCoberturaDeAlcantarillado));
			entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
			entity.setDdFactorDeRetorno(FacesUtils.checkDouble(txtDdFactorDeRetorno));
			entity.setDdFactorProduccionDeAguasResidualesComerciales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesComerciales));
			entity.setDdFactorProduccionDeAguasResidualesIndustriales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesIndustriales));
			entity.setDdFactorProduccionDeAguasResidualesInstitucionales(FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesInstitucionales));
			entity.setDdInfiltracionLshas(FacesUtils.checkDouble(txtDdInfiltracionLshas));
			entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entity.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entity.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entity.setDdQmedioLs(FacesUtils.checkDouble(txtDdQmedioLs));
			entity.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entity.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entity.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFacultivaAComp1(FacesUtils.checkDouble(txtFacultivaAComp1));
			entity.setFacultivaAreaRequeridaHectareas(FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas));
			entity.setFacultivaAsCoronaM2(FacesUtils.checkDouble(txtFacultivaAsCoronaM2));
			entity.setFacultivaAsLYB(FacesUtils.checkDouble(txtFacultivaAsLYB));
			entity.setFacultivaAsUtilM2(FacesUtils.checkDouble(txtFacultivaAsUtilM2));
			entity.setFacultivaBArribaUtilAsumido(FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido));
			entity.setFacultivaBEnElFondo(FacesUtils.checkDouble(txtFacultivaBEnElFondo));
			entity.setFacultivaBL(FacesUtils.checkDouble(txtFacultivaBL));
			entity.setFacultivaBUtilM(FacesUtils.checkDouble(txtFacultivaBUtilM));
			entity.setFacultivaBordeLibre(FacesUtils.checkDouble(txtFacultivaBordeLibre));
			entity.setFacultivaCargaOrganicaAAplicarDbo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDbo));
			entity.setFacultivaCargaOrganicaAAplicarDqo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDqo));
			entity.setFacultivaCargaOrganicaSuperficialDbohadia(FacesUtils.checkDouble(txtFacultivaCargaOrganicaSuperficialDbohadia));
			entity.setFacultivaChequeoTrh(FacesUtils.checkDouble(txtFacultivaChequeoTrh));
			entity.setFacultivaChequeoTrhCumple(FacesUtils.checkString(txtFacultivaChequeoTrhCumple));
			entity.setFacultivaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtFacultivaColiformesFecalesUfc100Ml));
			entity.setFacultivaConcretosIncRefuerzo(FacesUtils.checkDouble(txtFacultivaConcretosIncRefuerzo));
			entity.setFacultivaDboEfluente(FacesUtils.checkDouble(txtFacultivaDboEfluente));
			entity.setFacultivaDboFiltrada(FacesUtils.checkDouble(txtFacultivaDboFiltrada));
			entity.setFacultivaDboMgl(FacesUtils.checkDouble(txtFacultivaDboMgl));
			entity.setFacultivaDqoMgl(FacesUtils.checkDouble(txtFacultivaDqoMgl));
			entity.setFacultivaEColiUfc100Ml(FacesUtils.checkDouble(txtFacultivaEColiUfc100Ml));
			entity.setFacultivaEficiencia(FacesUtils.checkDouble(txtFacultivaEficiencia));
			entity.setFacultivaEquipoElectromecanico(FacesUtils.checkDouble(txtFacultivaEquipoElectromecanico));
			entity.setFacultivaExcavaciones(FacesUtils.checkDouble(txtFacultivaExcavaciones));
			entity.setFacultivaH(FacesUtils.checkDouble(txtFacultivaH));
			entity.setFacultivaHUtilM(FacesUtils.checkDouble(txtFacultivaHUtilM));
			entity.setFacultivaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtFacultivaHuevosDeHelmintosHuevoslitro));
			entity.setFacultivaImpermeabilizaciones(FacesUtils.checkDouble(txtFacultivaImpermeabilizaciones));
			entity.setFacultivaK1(FacesUtils.checkDouble(txtFacultivaK1));
			entity.setFacultivaKt(FacesUtils.checkDouble(txtFacultivaKt));
			entity.setFacultivaLArribaUtil(FacesUtils.checkDouble(txtFacultivaLArribaUtil));
			entity.setFacultivaLComp1(FacesUtils.checkDouble(txtFacultivaLComp1));
			entity.setFacultivaLEnElFondo(FacesUtils.checkDouble(txtFacultivaLEnElFondo));
			entity.setFacultivaLUtilM(FacesUtils.checkDouble(txtFacultivaLUtilM));
			entity.setFacultivaManejoDeGases(FacesUtils.checkDouble(txtFacultivaManejoDeGases));
			entity.setFacultivaManejoDeLodos(FacesUtils.checkDouble(txtFacultivaManejoDeLodos));
			entity.setFacultivaNitrogenoTotalMgl(FacesUtils.checkDouble(txtFacultivaNitrogenoTotalMgl));
			entity.setFacultivaNuevoTrh(FacesUtils.checkDouble(txtFacultivaNuevoTrh));
			entity.setFacultivaNumeroDeUnidades(FacesUtils.checkDouble(txtFacultivaNumeroDeUnidades));
			entity.setFacultivaPorcenRemCf(FacesUtils.checkDouble(txtFacultivaPorcenRemCf));
			entity.setFacultivaPorcenRemDbo5(FacesUtils.checkDouble(txtFacultivaPorcenRemDbo5));
			entity.setFacultivaPorcenRemHh(FacesUtils.checkDouble(txtFacultivaPorcenRemHh));
			entity.setFacultivaQLs(FacesUtils.checkDouble(txtFacultivaQLs));
			entity.setFacultivaS(FacesUtils.checkDouble(txtFacultivaS));
			entity.setFacultivaSstMgl(FacesUtils.checkDouble(txtFacultivaSstMgl));
			entity.setFacultivaSulfatosMgl(FacesUtils.checkDouble(txtFacultivaSulfatosMgl));
			entity.setFacultivaTalud(FacesUtils.checkDouble(txtFacultivaTalud));
			entity.setFacultivaTemperaturaC(FacesUtils.checkDouble(txtFacultivaTemperaturaC));
			entity.setFacultivaTrh(FacesUtils.checkDouble(txtFacultivaTrh));
			entity.setFacultivaTrhQf1(FacesUtils.checkDouble(txtFacultivaTrhQf1));
			entity.setFacultivaTrhQf2(FacesUtils.checkDouble(txtFacultivaTrhQf2));
			entity.setFacultivaTrhQf3(FacesUtils.checkDouble(txtFacultivaTrhQf3));
			entity.setFacultivaTuberias(FacesUtils.checkDouble(txtFacultivaTuberias));
			entity.setFacultivaVolComp1(FacesUtils.checkDouble(txtFacultivaVolComp1));
			entity.setFacultivaVolComp2(FacesUtils.checkDouble(txtFacultivaVolComp2));
			entity.setFacultivaVolComp3(FacesUtils.checkDouble(txtFacultivaVolComp3));
			entity.setFacultivaVolumenRequerido(FacesUtils.checkString(txtFacultivaVolumenRequerido));
			entity.setFacultivaVolumenUtil(FacesUtils.checkDouble(txtFacultivaVolumenUtil));
			entity.setFacultivaVolumenUtil2(FacesUtils.checkDouble(txtFacultivaVolumenUtil2));
			entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaFacultiva(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAguaFacultiva = (TecnologiaTratamientoAguaFacultivaDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaFacultiva"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaFacultiva.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAguaFacultiva(entity);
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
			selectedTecnologiaTratamientoAguaFacultiva = (TecnologiaTratamientoAguaFacultivaDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaFacultiva"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaFacultiva.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAguaFacultiva(entity);
			data.remove(selectedTecnologiaTratamientoAguaFacultiva);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(Double apdcColiformesFecalesPercapitaUfchabdia, Double apdcDbo5PercapitaKghabdia,
			Double apdcDqoPercapitaKghabdia, Double apdcEcoliPercapitaUfchabdia,
			Double apdcHuevosHelmintosPercapitaHuevosl, Double apdcNitrogenoTotalPercapitaKghabdia,
			Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia, Double caudalMaximoDiario,
			Double caudalMaximoHorario, Double caudalMaximoMensual, Double ccddDbo5AfluenteKgdia,
			Double ccddDqoAfluenteKgdia, Double ccddSstAfluenteKgdia, Double ccddTaTemperaturaAmbienteoc,
			Double ccddTitemperaturaAfluenteoc, Double cdaColiformesFecalesUfc100ml, Double cdaDbomgl, Double cdaDqomlg,
			Double cdaEcoliUfc100Ml, Double cdaHuevosDeHelmintosHuevoslitro, Double cdaNitrogenoTotalmgl, Double cdaPh,
			Double cdaSstmgl, Double cdaSulfatosmgl, Double cdaTemperatura, Long compania, Double ddAniocenso,
			Double ddAreaComercial, Double ddAreaIndustrial, Double ddAreaInfiltracionHas, Double ddAreaInstitucionales,
			Double ddCaudalDeAguasResidualesComerciales, Double ddCaudalDeAguasResidualesDomesticas,
			Double ddCaudalDeAguasResidualesIndustriales, Double ddCaudalDeAguasResidualesInstitucionales,
			Double ddCaudalDeInfiltracionLs, Double ddCaudalTotalDeAguasResiduales, Double ddCenso2018,
			Double ddCoberturaDeAlcantarillado, Double ddDotacionNeta, Double ddFactorDeRetorno,
			Double ddFactorProduccionDeAguasResidualesComerciales,
			Double ddFactorProduccionDeAguasResidualesIndustriales,
			Double ddFactorProduccionDeAguasResidualesInstitucionales, Double ddInfiltracionLshas, String ddMunicipio,
			Double ddNumeroDeHabitantesPorVivienda, Double ddNumeroDeUsuarios, Double ddPeriodoDeDisenio,
			String ddPlanta, Double ddPoblacionActual, Double ddPoblacionEsperada, Double ddQmedioLs,
			Double ddTasaGeometrica, Double ddcCaudalDeCadaReactor, Double ddcCaudalDeDiseniols,
			Double ddcCaudalMaximols, Double ddcCaudalMediols, Double ddcDboMgl, Double ddcDqoMgl,
			Double ddcNumeroDeUnidades, Double ddcSstMgl, String estado, Double facultivaAComp1,
			Double facultivaAreaRequeridaHectareas, Double facultivaAsCoronaM2, Double facultivaAsLYB,
			Double facultivaAsUtilM2, Double facultivaBArribaUtilAsumido, Double facultivaBEnElFondo,
			Double facultivaBL, Double facultivaBUtilM, Double facultivaBordeLibre,
			Double facultivaCargaOrganicaAAplicarDbo, Double facultivaCargaOrganicaAAplicarDqo,
			Double facultivaCargaOrganicaSuperficialDbohadia, Double facultivaChequeoTrh,
			String facultivaChequeoTrhCumple, Double facultivaColiformesFecalesUfc100Ml,
			Double facultivaConcretosIncRefuerzo, Double facultivaDboEfluente, Double facultivaDboFiltrada,
			Double facultivaDboMgl, Double facultivaDqoMgl, Double facultivaEColiUfc100Ml, Double facultivaEficiencia,
			Double facultivaEquipoElectromecanico, Double facultivaExcavaciones, Double facultivaH,
			Double facultivaHUtilM, Double facultivaHuevosDeHelmintosHuevoslitro, Double facultivaImpermeabilizaciones,
			Double facultivaK1, Double facultivaKt, Double facultivaLArribaUtil, Double facultivaLComp1,
			Double facultivaLEnElFondo, Double facultivaLUtilM, Double facultivaManejoDeGases,
			Double facultivaManejoDeLodos, Double facultivaNitrogenoTotalMgl, Double facultivaNuevoTrh,
			Double facultivaNumeroDeUnidades, Double facultivaPorcenRemCf, Double facultivaPorcenRemDbo5,
			Double facultivaPorcenRemHh, Double facultivaQLs, Double facultivaS, Double facultivaSstMgl,
			Double facultivaSulfatosMgl, Double facultivaTalud, Double facultivaTemperaturaC, Double facultivaTrh,
			Double facultivaTrhQf1, Double facultivaTrhQf2, Double facultivaTrhQf3, Double facultivaTuberias,
			Double facultivaVolComp1, Double facultivaVolComp2, Double facultivaVolComp3,
			Double facultivaVolumenRequerido, Double facultivaVolumenUtil, Double facultivaVolumenUtil2,
			Date fechaCreacion, Date fechaModificacion, Double fmd, Double fmdCalcu, Double fmh, Double fmhCalcu,
			Double fmm, Double fmmCalcu, Double porcenAdministracion, Double porcenImprevistos,
			Double porcenIvaSobreUtilidad, Double porcenUtilidad, Double subtotalCostoOcv,
			Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Long usuarioDigitacion)
			throws Exception {
		try {
			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(apdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(apdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(apdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(apdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(apdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(apdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(apdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(apdcSulfatosPercapitaKghabdia));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(caudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(caudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(caudalMaximoMensual));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(ccddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(ccddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(ccddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(ccddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(ccddTitemperaturaAfluenteoc));
			entity.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(cdaColiformesFecalesUfc100ml));
			entity.setCdaDbomgl(FacesUtils.checkDouble(cdaDbomgl));
			entity.setCdaDqomlg(FacesUtils.checkDouble(cdaDqomlg));
			entity.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(cdaEcoliUfc100Ml));
			entity.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(cdaHuevosDeHelmintosHuevoslitro));
			entity.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(cdaNitrogenoTotalmgl));
			entity.setCdaPh(FacesUtils.checkDouble(cdaPh));
			entity.setCdaSstmgl(FacesUtils.checkDouble(cdaSstmgl));
			entity.setCdaSulfatosmgl(FacesUtils.checkDouble(cdaSulfatosmgl));
			entity.setCdaTemperatura(FacesUtils.checkDouble(cdaTemperatura));
			entity.setCompania(FacesUtils.checkLong(compania));
			entity.setDdAniocenso(FacesUtils.checkDouble(ddAniocenso));
			entity.setDdAreaComercial(FacesUtils.checkDouble(ddAreaComercial));
			entity.setDdAreaIndustrial(FacesUtils.checkDouble(ddAreaIndustrial));
			entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(ddAreaInfiltracionHas));
			entity.setDdAreaInstitucionales(FacesUtils.checkDouble(ddAreaInstitucionales));
			entity.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(ddCaudalDeAguasResidualesComerciales));
			entity.setDdCaudalDeAguasResidualesDomesticas(FacesUtils.checkDouble(ddCaudalDeAguasResidualesDomesticas));
			entity.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(ddCaudalDeAguasResidualesIndustriales));
			entity.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(ddCaudalDeAguasResidualesInstitucionales));
			entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(ddCaudalDeInfiltracionLs));
			entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(ddCaudalTotalDeAguasResiduales));
			entity.setDdCenso2018(FacesUtils.checkDouble(ddCenso2018));
			entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(ddCoberturaDeAlcantarillado));
			entity.setDdDotacionNeta(FacesUtils.checkDouble(ddDotacionNeta));
			entity.setDdFactorDeRetorno(FacesUtils.checkDouble(ddFactorDeRetorno));
			entity.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(ddFactorProduccionDeAguasResidualesComerciales));
			entity.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(ddFactorProduccionDeAguasResidualesIndustriales));
			entity.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(ddFactorProduccionDeAguasResidualesInstitucionales));
			entity.setDdInfiltracionLshas(FacesUtils.checkDouble(ddInfiltracionLshas));
			entity.setDdMunicipio(FacesUtils.checkString(ddMunicipio));
			entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(ddNumeroDeHabitantesPorVivienda));
			entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(ddNumeroDeUsuarios));
			entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(ddPeriodoDeDisenio));
			entity.setDdPlanta(FacesUtils.checkString(ddPlanta));
			entity.setDdPoblacionActual(FacesUtils.checkDouble(ddPoblacionActual));
			entity.setDdPoblacionEsperada(FacesUtils.checkDouble(ddPoblacionEsperada));
			entity.setDdQmedioLs(FacesUtils.checkDouble(ddQmedioLs));
			entity.setDdTasaGeometrica(FacesUtils.checkDouble(ddTasaGeometrica));
			entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(ddcCaudalDeCadaReactor));
			entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(ddcCaudalDeDiseniols));
			entity.setDdcCaudalMaximols(FacesUtils.checkDouble(ddcCaudalMaximols));
			entity.setDdcCaudalMediols(FacesUtils.checkDouble(ddcCaudalMediols));
			entity.setDdcDboMgl(FacesUtils.checkDouble(ddcDboMgl));
			entity.setDdcDqoMgl(FacesUtils.checkDouble(ddcDqoMgl));
			entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(ddcNumeroDeUnidades));
			entity.setDdcSstMgl(FacesUtils.checkDouble(ddcSstMgl));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFacultivaAComp1(FacesUtils.checkDouble(facultivaAComp1));
			entity.setFacultivaAreaRequeridaHectareas(FacesUtils.checkDouble(facultivaAreaRequeridaHectareas));
			entity.setFacultivaAsCoronaM2(FacesUtils.checkDouble(facultivaAsCoronaM2));
			entity.setFacultivaAsLYB(FacesUtils.checkDouble(facultivaAsLYB));
			entity.setFacultivaAsUtilM2(FacesUtils.checkDouble(facultivaAsUtilM2));
			entity.setFacultivaBArribaUtilAsumido(FacesUtils.checkDouble(facultivaBArribaUtilAsumido));
			entity.setFacultivaBEnElFondo(FacesUtils.checkDouble(facultivaBEnElFondo));
			entity.setFacultivaBL(FacesUtils.checkDouble(facultivaBL));
			entity.setFacultivaBUtilM(FacesUtils.checkDouble(facultivaBUtilM));
			entity.setFacultivaBordeLibre(FacesUtils.checkDouble(facultivaBordeLibre));
			entity.setFacultivaCargaOrganicaAAplicarDbo(FacesUtils.checkDouble(facultivaCargaOrganicaAAplicarDbo));
			entity.setFacultivaCargaOrganicaAAplicarDqo(FacesUtils.checkDouble(facultivaCargaOrganicaAAplicarDqo));
			entity.setFacultivaCargaOrganicaSuperficialDbohadia(
					FacesUtils.checkDouble(facultivaCargaOrganicaSuperficialDbohadia));
			entity.setFacultivaChequeoTrh(FacesUtils.checkDouble(facultivaChequeoTrh));
			entity.setFacultivaChequeoTrhCumple(FacesUtils.checkString(facultivaChequeoTrhCumple));
			entity.setFacultivaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(facultivaColiformesFecalesUfc100Ml));
			entity.setFacultivaConcretosIncRefuerzo(FacesUtils.checkDouble(facultivaConcretosIncRefuerzo));
			entity.setFacultivaDboEfluente(FacesUtils.checkDouble(facultivaDboEfluente));
			entity.setFacultivaDboFiltrada(FacesUtils.checkDouble(facultivaDboFiltrada));
			entity.setFacultivaDboMgl(FacesUtils.checkDouble(facultivaDboMgl));
			entity.setFacultivaDqoMgl(FacesUtils.checkDouble(facultivaDqoMgl));
			entity.setFacultivaEColiUfc100Ml(FacesUtils.checkDouble(facultivaEColiUfc100Ml));
			entity.setFacultivaEficiencia(FacesUtils.checkDouble(facultivaEficiencia));
			entity.setFacultivaEquipoElectromecanico(FacesUtils.checkDouble(facultivaEquipoElectromecanico));
			entity.setFacultivaExcavaciones(FacesUtils.checkDouble(facultivaExcavaciones));
			entity.setFacultivaH(FacesUtils.checkDouble(facultivaH));
			entity.setFacultivaHUtilM(FacesUtils.checkDouble(facultivaHUtilM));
			entity.setFacultivaHuevosDeHelmintosHuevoslitro(
					FacesUtils.checkDouble(facultivaHuevosDeHelmintosHuevoslitro));
			entity.setFacultivaImpermeabilizaciones(FacesUtils.checkDouble(facultivaImpermeabilizaciones));
			entity.setFacultivaK1(FacesUtils.checkDouble(facultivaK1));
			entity.setFacultivaKt(FacesUtils.checkDouble(facultivaKt));
			entity.setFacultivaLArribaUtil(FacesUtils.checkDouble(facultivaLArribaUtil));
			entity.setFacultivaLComp1(FacesUtils.checkDouble(facultivaLComp1));
			entity.setFacultivaLEnElFondo(FacesUtils.checkDouble(facultivaLEnElFondo));
			entity.setFacultivaLUtilM(FacesUtils.checkDouble(facultivaLUtilM));
			entity.setFacultivaManejoDeGases(FacesUtils.checkDouble(facultivaManejoDeGases));
			entity.setFacultivaManejoDeLodos(FacesUtils.checkDouble(facultivaManejoDeLodos));
			entity.setFacultivaNitrogenoTotalMgl(FacesUtils.checkDouble(facultivaNitrogenoTotalMgl));
			entity.setFacultivaNuevoTrh(FacesUtils.checkDouble(facultivaNuevoTrh));
			entity.setFacultivaNumeroDeUnidades(FacesUtils.checkDouble(facultivaNumeroDeUnidades));
			entity.setFacultivaPorcenRemCf(FacesUtils.checkDouble(facultivaPorcenRemCf));
			entity.setFacultivaPorcenRemDbo5(FacesUtils.checkDouble(facultivaPorcenRemDbo5));
			entity.setFacultivaPorcenRemHh(FacesUtils.checkDouble(facultivaPorcenRemHh));
			entity.setFacultivaQLs(FacesUtils.checkDouble(facultivaQLs));
			entity.setFacultivaS(FacesUtils.checkDouble(facultivaS));
			entity.setFacultivaSstMgl(FacesUtils.checkDouble(facultivaSstMgl));
			entity.setFacultivaSulfatosMgl(FacesUtils.checkDouble(facultivaSulfatosMgl));
			entity.setFacultivaTalud(FacesUtils.checkDouble(facultivaTalud));
			entity.setFacultivaTemperaturaC(FacesUtils.checkDouble(facultivaTemperaturaC));
			entity.setFacultivaTrh(FacesUtils.checkDouble(facultivaTrh));
			entity.setFacultivaTrhQf1(FacesUtils.checkDouble(facultivaTrhQf1));
			entity.setFacultivaTrhQf2(FacesUtils.checkDouble(facultivaTrhQf2));
			entity.setFacultivaTrhQf3(FacesUtils.checkDouble(facultivaTrhQf3));
			entity.setFacultivaTuberias(FacesUtils.checkDouble(facultivaTuberias));
			entity.setFacultivaVolComp1(FacesUtils.checkDouble(facultivaVolComp1));
			entity.setFacultivaVolComp2(FacesUtils.checkDouble(facultivaVolComp2));
			entity.setFacultivaVolComp3(FacesUtils.checkDouble(facultivaVolComp3));
			entity.setFacultivaVolumenRequerido(FacesUtils.checkString(facultivaVolumenRequerido));
			entity.setFacultivaVolumenUtil(FacesUtils.checkDouble(facultivaVolumenUtil));
			entity.setFacultivaVolumenUtil2(FacesUtils.checkDouble(facultivaVolumenUtil2));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(fmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(fmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(fmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(fmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(fmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(fmmCalcu));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(porcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(porcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(porcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(porcenUtilidad));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(subtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(subtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(subtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(subtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(subtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(subtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(subtotalRecursos));
			entity.setTipoTecnologia(FacesUtils.checkString(tipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(totalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(totalCostoOcvPrimerProyectado));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaFacultiva(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaFacultivaView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
	}
	
	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
	}

	public InputText getTxtApdcColiformesFecalesPercapitaUfchabdia() {
		return txtApdcColiformesFecalesPercapitaUfchabdia;
	}

	public void setTxtApdcColiformesFecalesPercapitaUfchabdia(InputText txtApdcColiformesFecalesPercapitaUfchabdia) {
		this.txtApdcColiformesFecalesPercapitaUfchabdia = txtApdcColiformesFecalesPercapitaUfchabdia;
	}

	public InputText getTxtApdcDbo5PercapitaKghabdia() {
		return txtApdcDbo5PercapitaKghabdia;
	}

	public void setTxtApdcDbo5PercapitaKghabdia(InputText txtApdcDbo5PercapitaKghabdia) {
		this.txtApdcDbo5PercapitaKghabdia = txtApdcDbo5PercapitaKghabdia;
	}

	public InputText getTxtApdcDqoPercapitaKghabdia() {
		return txtApdcDqoPercapitaKghabdia;
	}

	public void setTxtApdcDqoPercapitaKghabdia(InputText txtApdcDqoPercapitaKghabdia) {
		this.txtApdcDqoPercapitaKghabdia = txtApdcDqoPercapitaKghabdia;
	}

	public InputText getTxtApdcEcoliPercapitaUfchabdia() {
		return txtApdcEcoliPercapitaUfchabdia;
	}

	public void setTxtApdcEcoliPercapitaUfchabdia(InputText txtApdcEcoliPercapitaUfchabdia) {
		this.txtApdcEcoliPercapitaUfchabdia = txtApdcEcoliPercapitaUfchabdia;
	}

	public InputText getTxtApdcHuevosHelmintosPercapitaHuevosl() {
		return txtApdcHuevosHelmintosPercapitaHuevosl;
	}

	public void setTxtApdcHuevosHelmintosPercapitaHuevosl(InputText txtApdcHuevosHelmintosPercapitaHuevosl) {
		this.txtApdcHuevosHelmintosPercapitaHuevosl = txtApdcHuevosHelmintosPercapitaHuevosl;
	}

	public InputText getTxtApdcNitrogenoTotalPercapitaKghabdia() {
		return txtApdcNitrogenoTotalPercapitaKghabdia;
	}

	public void setTxtApdcNitrogenoTotalPercapitaKghabdia(InputText txtApdcNitrogenoTotalPercapitaKghabdia) {
		this.txtApdcNitrogenoTotalPercapitaKghabdia = txtApdcNitrogenoTotalPercapitaKghabdia;
	}

	public InputText getTxtApdcSstPercapitaKghabdia() {
		return txtApdcSstPercapitaKghabdia;
	}

	public void setTxtApdcSstPercapitaKghabdia(InputText txtApdcSstPercapitaKghabdia) {
		this.txtApdcSstPercapitaKghabdia = txtApdcSstPercapitaKghabdia;
	}

	public InputText getTxtApdcSulfatosPercapitaKghabdia() {
		return txtApdcSulfatosPercapitaKghabdia;
	}

	public void setTxtApdcSulfatosPercapitaKghabdia(InputText txtApdcSulfatosPercapitaKghabdia) {
		this.txtApdcSulfatosPercapitaKghabdia = txtApdcSulfatosPercapitaKghabdia;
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

	public void setTxtCcddTaTemperaturaAmbienteoc(InputText txtCcddTaTemperaturaAmbienteoc) {
		this.txtCcddTaTemperaturaAmbienteoc = txtCcddTaTemperaturaAmbienteoc;
	}

	public InputText getTxtCcddTitemperaturaAfluenteoc() {
		return txtCcddTitemperaturaAfluenteoc;
	}

	public void setTxtCcddTitemperaturaAfluenteoc(InputText txtCcddTitemperaturaAfluenteoc) {
		this.txtCcddTitemperaturaAfluenteoc = txtCcddTitemperaturaAfluenteoc;
	}

	public InputText getTxtCdaColiformesFecalesUfc100ml() {
		return txtCdaColiformesFecalesUfc100ml;
	}

	public void setTxtCdaColiformesFecalesUfc100ml(InputText txtCdaColiformesFecalesUfc100ml) {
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

	public void setTxtCdaHuevosDeHelmintosHuevoslitro(InputText txtCdaHuevosDeHelmintosHuevoslitro) {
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

	public void setTxtDdCaudalDeAguasResidualesComerciales(InputText txtDdCaudalDeAguasResidualesComerciales) {
		this.txtDdCaudalDeAguasResidualesComerciales = txtDdCaudalDeAguasResidualesComerciales;
	}

	public InputText getTxtDdCaudalDeAguasResidualesDomesticas() {
		return txtDdCaudalDeAguasResidualesDomesticas;
	}

	public void setTxtDdCaudalDeAguasResidualesDomesticas(InputText txtDdCaudalDeAguasResidualesDomesticas) {
		this.txtDdCaudalDeAguasResidualesDomesticas = txtDdCaudalDeAguasResidualesDomesticas;
	}

	public InputText getTxtDdCaudalDeAguasResidualesIndustriales() {
		return txtDdCaudalDeAguasResidualesIndustriales;
	}

	public void setTxtDdCaudalDeAguasResidualesIndustriales(InputText txtDdCaudalDeAguasResidualesIndustriales) {
		this.txtDdCaudalDeAguasResidualesIndustriales = txtDdCaudalDeAguasResidualesIndustriales;
	}

	public InputText getTxtDdCaudalDeAguasResidualesInstitucionales() {
		return txtDdCaudalDeAguasResidualesInstitucionales;
	}

	public void setTxtDdCaudalDeAguasResidualesInstitucionales(InputText txtDdCaudalDeAguasResidualesInstitucionales) {
		this.txtDdCaudalDeAguasResidualesInstitucionales = txtDdCaudalDeAguasResidualesInstitucionales;
	}

	public InputText getTxtDdCaudalDeInfiltracionLs() {
		return txtDdCaudalDeInfiltracionLs;
	}

	public void setTxtDdCaudalDeInfiltracionLs(InputText txtDdCaudalDeInfiltracionLs) {
		this.txtDdCaudalDeInfiltracionLs = txtDdCaudalDeInfiltracionLs;
	}

	public InputText getTxtDdCaudalTotalDeAguasResiduales() {
		return txtDdCaudalTotalDeAguasResiduales;
	}

	public void setTxtDdCaudalTotalDeAguasResiduales(InputText txtDdCaudalTotalDeAguasResiduales) {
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

	public void setTxtDdCoberturaDeAlcantarillado(InputText txtDdCoberturaDeAlcantarillado) {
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

	public SelectOneMenu getTxtDdMunicipio() {
		return txtDdMunicipio;
	}

	public void setTxtDdMunicipio(SelectOneMenu txtDdMunicipio) {
		this.txtDdMunicipio = txtDdMunicipio;
	}

	public InputText getTxtDdNumeroDeHabitantesPorVivienda() {
		return txtDdNumeroDeHabitantesPorVivienda;
	}

	public void setTxtDdNumeroDeHabitantesPorVivienda(InputText txtDdNumeroDeHabitantesPorVivienda) {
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

	public void setTxtDdcCaudalDeCadaReactor(InputText txtDdcCaudalDeCadaReactor) {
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

	public InputText getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(InputText txtEstado) {
		this.txtEstado = txtEstado;
	}

	public InputText getTxtFacultivaAComp1() {
		return txtFacultivaAComp1;
	}

	public void setTxtFacultivaAComp1(InputText txtFacultivaAComp1) {
		this.txtFacultivaAComp1 = txtFacultivaAComp1;
	}

	public InputText getTxtFacultivaAreaRequeridaHectareas() {
		return txtFacultivaAreaRequeridaHectareas;
	}

	public void setTxtFacultivaAreaRequeridaHectareas(InputText txtFacultivaAreaRequeridaHectareas) {
		this.txtFacultivaAreaRequeridaHectareas = txtFacultivaAreaRequeridaHectareas;
	}

	public InputText getTxtFacultivaAsCoronaM2() {
		return txtFacultivaAsCoronaM2;
	}

	public void setTxtFacultivaAsCoronaM2(InputText txtFacultivaAsCoronaM2) {
		this.txtFacultivaAsCoronaM2 = txtFacultivaAsCoronaM2;
	}

	public InputText getTxtFacultivaAsLYB() {
		return txtFacultivaAsLYB;
	}

	public void setTxtFacultivaAsLYB(InputText txtFacultivaAsLYB) {
		this.txtFacultivaAsLYB = txtFacultivaAsLYB;
	}

	public InputText getTxtFacultivaAsUtilM2() {
		return txtFacultivaAsUtilM2;
	}

	public void setTxtFacultivaAsUtilM2(InputText txtFacultivaAsUtilM2) {
		this.txtFacultivaAsUtilM2 = txtFacultivaAsUtilM2;
	}

	public InputText getTxtFacultivaBArribaUtilAsumido() {
		return txtFacultivaBArribaUtilAsumido;
	}

	public void setTxtFacultivaBArribaUtilAsumido(InputText txtFacultivaBArribaUtilAsumido) {
		this.txtFacultivaBArribaUtilAsumido = txtFacultivaBArribaUtilAsumido;
	}

	public InputText getTxtFacultivaBEnElFondo() {
		return txtFacultivaBEnElFondo;
	}

	public void setTxtFacultivaBEnElFondo(InputText txtFacultivaBEnElFondo) {
		this.txtFacultivaBEnElFondo = txtFacultivaBEnElFondo;
	}

	public InputText getTxtFacultivaBL() {
		return txtFacultivaBL;
	}

	public void setTxtFacultivaBL(InputText txtFacultivaBL) {
		this.txtFacultivaBL = txtFacultivaBL;
	}

	public InputText getTxtFacultivaBUtilM() {
		return txtFacultivaBUtilM;
	}

	public void setTxtFacultivaBUtilM(InputText txtFacultivaBUtilM) {
		this.txtFacultivaBUtilM = txtFacultivaBUtilM;
	}

	public InputText getTxtFacultivaBordeLibre() {
		return txtFacultivaBordeLibre;
	}

	public void setTxtFacultivaBordeLibre(InputText txtFacultivaBordeLibre) {
		this.txtFacultivaBordeLibre = txtFacultivaBordeLibre;
	}

	public InputText getTxtFacultivaCargaOrganicaAAplicarDbo() {
		return txtFacultivaCargaOrganicaAAplicarDbo;
	}

	public void setTxtFacultivaCargaOrganicaAAplicarDbo(InputText txtFacultivaCargaOrganicaAAplicarDbo) {
		this.txtFacultivaCargaOrganicaAAplicarDbo = txtFacultivaCargaOrganicaAAplicarDbo;
	}

	public InputText getTxtFacultivaCargaOrganicaAAplicarDqo() {
		return txtFacultivaCargaOrganicaAAplicarDqo;
	}

	public void setTxtFacultivaCargaOrganicaAAplicarDqo(InputText txtFacultivaCargaOrganicaAAplicarDqo) {
		this.txtFacultivaCargaOrganicaAAplicarDqo = txtFacultivaCargaOrganicaAAplicarDqo;
	}

	public InputText getTxtFacultivaCargaOrganicaSuperficialDbohadia() {
		return txtFacultivaCargaOrganicaSuperficialDbohadia;
	}

	public void setTxtFacultivaCargaOrganicaSuperficialDbohadia(
			InputText txtFacultivaCargaOrganicaSuperficialDbohadia) {
		this.txtFacultivaCargaOrganicaSuperficialDbohadia = txtFacultivaCargaOrganicaSuperficialDbohadia;
	}

	public InputText getTxtFacultivaChequeoTrh() {
		return txtFacultivaChequeoTrh;
	}

	public void setTxtFacultivaChequeoTrh(InputText txtFacultivaChequeoTrh) {
		this.txtFacultivaChequeoTrh = txtFacultivaChequeoTrh;
	}

	public InputText getTxtFacultivaChequeoTrhCumple() {
		return txtFacultivaChequeoTrhCumple;
	}

	public void setTxtFacultivaChequeoTrhCumple(InputText txtFacultivaChequeoTrhCumple) {
		this.txtFacultivaChequeoTrhCumple = txtFacultivaChequeoTrhCumple;
	}

	public InputText getTxtFacultivaColiformesFecalesUfc100Ml() {
		return txtFacultivaColiformesFecalesUfc100Ml;
	}

	public void setTxtFacultivaColiformesFecalesUfc100Ml(InputText txtFacultivaColiformesFecalesUfc100Ml) {
		this.txtFacultivaColiformesFecalesUfc100Ml = txtFacultivaColiformesFecalesUfc100Ml;
	}

	public InputText getTxtFacultivaConcretosIncRefuerzo() {
		return txtFacultivaConcretosIncRefuerzo;
	}

	public void setTxtFacultivaConcretosIncRefuerzo(InputText txtFacultivaConcretosIncRefuerzo) {
		this.txtFacultivaConcretosIncRefuerzo = txtFacultivaConcretosIncRefuerzo;
	}

	public InputText getTxtFacultivaDboEfluente() {
		return txtFacultivaDboEfluente;
	}

	public void setTxtFacultivaDboEfluente(InputText txtFacultivaDboEfluente) {
		this.txtFacultivaDboEfluente = txtFacultivaDboEfluente;
	}

	public InputText getTxtFacultivaDboFiltrada() {
		return txtFacultivaDboFiltrada;
	}

	public void setTxtFacultivaDboFiltrada(InputText txtFacultivaDboFiltrada) {
		this.txtFacultivaDboFiltrada = txtFacultivaDboFiltrada;
	}

	public InputText getTxtFacultivaDboMgl() {
		return txtFacultivaDboMgl;
	}

	public void setTxtFacultivaDboMgl(InputText txtFacultivaDboMgl) {
		this.txtFacultivaDboMgl = txtFacultivaDboMgl;
	}

	public InputText getTxtFacultivaDqoMgl() {
		return txtFacultivaDqoMgl;
	}

	public void setTxtFacultivaDqoMgl(InputText txtFacultivaDqoMgl) {
		this.txtFacultivaDqoMgl = txtFacultivaDqoMgl;
	}

	public InputText getTxtFacultivaEColiUfc100Ml() {
		return txtFacultivaEColiUfc100Ml;
	}

	public void setTxtFacultivaEColiUfc100Ml(InputText txtFacultivaEColiUfc100Ml) {
		this.txtFacultivaEColiUfc100Ml = txtFacultivaEColiUfc100Ml;
	}

	public InputText getTxtFacultivaEficiencia() {
		return txtFacultivaEficiencia;
	}

	public void setTxtFacultivaEficiencia(InputText txtFacultivaEficiencia) {
		this.txtFacultivaEficiencia = txtFacultivaEficiencia;
	}

	public InputText getTxtFacultivaEquipoElectromecanico() {
		return txtFacultivaEquipoElectromecanico;
	}

	public void setTxtFacultivaEquipoElectromecanico(InputText txtFacultivaEquipoElectromecanico) {
		this.txtFacultivaEquipoElectromecanico = txtFacultivaEquipoElectromecanico;
	}

	public InputText getTxtFacultivaExcavaciones() {
		return txtFacultivaExcavaciones;
	}

	public void setTxtFacultivaExcavaciones(InputText txtFacultivaExcavaciones) {
		this.txtFacultivaExcavaciones = txtFacultivaExcavaciones;
	}

	public InputText getTxtFacultivaH() {
		return txtFacultivaH;
	}

	public void setTxtFacultivaH(InputText txtFacultivaH) {
		this.txtFacultivaH = txtFacultivaH;
	}
	
	public InputText getTxtTotalRegistros() {
		return txtTotalRegistros;
	}

	public void setTxtTotalRegistros(InputText txtTotalRegistros) {
		this.txtTotalRegistros = txtTotalRegistros;
	}

	public SelectOneMenu getTxtTipoTecnologiaFiltro() {
		return txtTipoTecnologiaFiltro;
	}

	public void setTxtTipoTecnologiaFiltro(SelectOneMenu txtTipoTecnologiaFiltro) {
		this.txtTipoTecnologiaFiltro = txtTipoTecnologiaFiltro;
	}

	public InputText getTxtFacultivaHUtilM() {
		return txtFacultivaHUtilM;
	}

	public void setTxtFacultivaHUtilM(InputText txtFacultivaHUtilM) {
		this.txtFacultivaHUtilM = txtFacultivaHUtilM;
	}

	public InputText getTxtFacultivaHuevosDeHelmintosHuevoslitro() {
		return txtFacultivaHuevosDeHelmintosHuevoslitro;
	}

	public void setTxtFacultivaHuevosDeHelmintosHuevoslitro(InputText txtFacultivaHuevosDeHelmintosHuevoslitro) {
		this.txtFacultivaHuevosDeHelmintosHuevoslitro = txtFacultivaHuevosDeHelmintosHuevoslitro;
	}

	public InputText getTxtFacultivaImpermeabilizaciones() {
		return txtFacultivaImpermeabilizaciones;
	}

	public void setTxtFacultivaImpermeabilizaciones(InputText txtFacultivaImpermeabilizaciones) {
		this.txtFacultivaImpermeabilizaciones = txtFacultivaImpermeabilizaciones;
	}

	public InputText getTxtFacultivaK1() {
		return txtFacultivaK1;
	}

	public void setTxtFacultivaK1(InputText txtFacultivaK1) {
		this.txtFacultivaK1 = txtFacultivaK1;
	}
	
	public InputText getAlternativaStdId() {
		return alternativaStdId;
	}

	public void setAlternativaStdId(InputText alternativaStdId) {
		this.alternativaStdId = alternativaStdId;
	}

	public InputText getTxtFacultivaKt() {
		return txtFacultivaKt;
	}

	public void setTxtFacultivaKt(InputText txtFacultivaKt) {
		this.txtFacultivaKt = txtFacultivaKt;
	}

	public InputText getTxtFacultivaLArribaUtil() {
		return txtFacultivaLArribaUtil;
	}

	public void setTxtFacultivaLArribaUtil(InputText txtFacultivaLArribaUtil) {
		this.txtFacultivaLArribaUtil = txtFacultivaLArribaUtil;
	}

	public InputText getTxtFacultivaLComp1() {
		return txtFacultivaLComp1;
	}

	public void setTxtFacultivaLComp1(InputText txtFacultivaLComp1) {
		this.txtFacultivaLComp1 = txtFacultivaLComp1;
	}

	public InputText getTxtFacultivaLEnElFondo() {
		return txtFacultivaLEnElFondo;
	}

	public void setTxtFacultivaLEnElFondo(InputText txtFacultivaLEnElFondo) {
		this.txtFacultivaLEnElFondo = txtFacultivaLEnElFondo;
	}

	public InputText getTxtFacultivaLUtilM() {
		return txtFacultivaLUtilM;
	}

	public void setTxtFacultivaLUtilM(InputText txtFacultivaLUtilM) {
		this.txtFacultivaLUtilM = txtFacultivaLUtilM;
	}

	public InputText getTxtFacultivaManejoDeGases() {
		return txtFacultivaManejoDeGases;
	}

	public void setTxtFacultivaManejoDeGases(InputText txtFacultivaManejoDeGases) {
		this.txtFacultivaManejoDeGases = txtFacultivaManejoDeGases;
	}

	public InputText getTxtFacultivaManejoDeLodos() {
		return txtFacultivaManejoDeLodos;
	}

	public void setTxtFacultivaManejoDeLodos(InputText txtFacultivaManejoDeLodos) {
		this.txtFacultivaManejoDeLodos = txtFacultivaManejoDeLodos;
	}

	public InputText getTxtFacultivaNitrogenoTotalMgl() {
		return txtFacultivaNitrogenoTotalMgl;
	}

	public void setTxtFacultivaNitrogenoTotalMgl(InputText txtFacultivaNitrogenoTotalMgl) {
		this.txtFacultivaNitrogenoTotalMgl = txtFacultivaNitrogenoTotalMgl;
	}

	public InputText getTxtFacultivaNuevoTrh() {
		return txtFacultivaNuevoTrh;
	}

	public void setTxtFacultivaNuevoTrh(InputText txtFacultivaNuevoTrh) {
		this.txtFacultivaNuevoTrh = txtFacultivaNuevoTrh;
	}

	public InputText getTxtFacultivaNumeroDeUnidades() {
		return txtFacultivaNumeroDeUnidades;
	}

	public void setTxtFacultivaNumeroDeUnidades(InputText txtFacultivaNumeroDeUnidades) {
		this.txtFacultivaNumeroDeUnidades = txtFacultivaNumeroDeUnidades;
	}

	public InputText getTxtFacultivaPorcenRemCf() {
		return txtFacultivaPorcenRemCf;
	}

	public void setTxtFacultivaPorcenRemCf(InputText txtFacultivaPorcenRemCf) {
		this.txtFacultivaPorcenRemCf = txtFacultivaPorcenRemCf;
	}

	public InputText getTxtFacultivaPorcenRemDbo5() {
		return txtFacultivaPorcenRemDbo5;
	}

	public void setTxtFacultivaPorcenRemDbo5(InputText txtFacultivaPorcenRemDbo5) {
		this.txtFacultivaPorcenRemDbo5 = txtFacultivaPorcenRemDbo5;
	}

	public InputText getTxtFacultivaPorcenRemHh() {
		return txtFacultivaPorcenRemHh;
	}

	public void setTxtFacultivaPorcenRemHh(InputText txtFacultivaPorcenRemHh) {
		this.txtFacultivaPorcenRemHh = txtFacultivaPorcenRemHh;
	}

	public InputText getTxtFacultivaQLs() {
		return txtFacultivaQLs;
	}

	public void setTxtFacultivaQLs(InputText txtFacultivaQLs) {
		this.txtFacultivaQLs = txtFacultivaQLs;
	}

	public InputText getTxtFacultivaS() {
		return txtFacultivaS;
	}

	public void setTxtFacultivaS(InputText txtFacultivaS) {
		this.txtFacultivaS = txtFacultivaS;
	}

	public InputText getTxtFacultivaSstMgl() {
		return txtFacultivaSstMgl;
	}

	public void setTxtFacultivaSstMgl(InputText txtFacultivaSstMgl) {
		this.txtFacultivaSstMgl = txtFacultivaSstMgl;
	}

	public InputText getTxtFacultivaSulfatosMgl() {
		return txtFacultivaSulfatosMgl;
	}

	public void setTxtFacultivaSulfatosMgl(InputText txtFacultivaSulfatosMgl) {
		this.txtFacultivaSulfatosMgl = txtFacultivaSulfatosMgl;
	}

	public InputText getTxtFacultivaTalud() {
		return txtFacultivaTalud;
	}

	public void setTxtFacultivaTalud(InputText txtFacultivaTalud) {
		this.txtFacultivaTalud = txtFacultivaTalud;
	}

	public InputText getTxtFacultivaTemperaturaC() {
		return txtFacultivaTemperaturaC;
	}

	public void setTxtFacultivaTemperaturaC(InputText txtFacultivaTemperaturaC) {
		this.txtFacultivaTemperaturaC = txtFacultivaTemperaturaC;
	}

	public InputText getTxtFacultivaTrh() {
		return txtFacultivaTrh;
	}

	public void setTxtFacultivaTrh(InputText txtFacultivaTrh) {
		this.txtFacultivaTrh = txtFacultivaTrh;
	}

	public InputText getTxtFacultivaTrhQf1() {
		return txtFacultivaTrhQf1;
	}

	public void setTxtFacultivaTrhQf1(InputText txtFacultivaTrhQf1) {
		this.txtFacultivaTrhQf1 = txtFacultivaTrhQf1;
	}

	public InputText getTxtFacultivaTrhQf2() {
		return txtFacultivaTrhQf2;
	}

	public void setTxtFacultivaTrhQf2(InputText txtFacultivaTrhQf2) {
		this.txtFacultivaTrhQf2 = txtFacultivaTrhQf2;
	}

	public InputText getTxtFacultivaTrhQf3() {
		return txtFacultivaTrhQf3;
	}

	public void setTxtFacultivaTrhQf3(InputText txtFacultivaTrhQf3) {
		this.txtFacultivaTrhQf3 = txtFacultivaTrhQf3;
	}

	public InputText getTxtFacultivaTuberias() {
		return txtFacultivaTuberias;
	}

	public void setTxtFacultivaTuberias(InputText txtFacultivaTuberias) {
		this.txtFacultivaTuberias = txtFacultivaTuberias;
	}

	public InputText getTxtFacultivaVolComp1() {
		return txtFacultivaVolComp1;
	}

	public void setTxtFacultivaVolComp1(InputText txtFacultivaVolComp1) {
		this.txtFacultivaVolComp1 = txtFacultivaVolComp1;
	}

	public InputText getTxtFacultivaVolComp2() {
		return txtFacultivaVolComp2;
	}

	public void setTxtFacultivaVolComp2(InputText txtFacultivaVolComp2) {
		this.txtFacultivaVolComp2 = txtFacultivaVolComp2;
	}

	public InputText getTxtFacultivaVolComp3() {
		return txtFacultivaVolComp3;
	}

	public void setTxtFacultivaVolComp3(InputText txtFacultivaVolComp3) {
		this.txtFacultivaVolComp3 = txtFacultivaVolComp3;
	}

	public InputText getTxtFacultivaVolumenRequerido() {
		return txtFacultivaVolumenRequerido;
	}

	public void setTxtFacultivaVolumenRequerido(InputText txtFacultivaVolumenRequerido) {
		this.txtFacultivaVolumenRequerido = txtFacultivaVolumenRequerido;
	}

	public InputText getTxtFacultivaVolumenUtil() {
		return txtFacultivaVolumenUtil;
	}

	public void setTxtFacultivaVolumenUtil(InputText txtFacultivaVolumenUtil) {
		this.txtFacultivaVolumenUtil = txtFacultivaVolumenUtil;
	}

	public InputText getTxtFacultivaVolumenUtil2() {
		return txtFacultivaVolumenUtil2;
	}

	public void setTxtFacultivaVolumenUtil2(InputText txtFacultivaVolumenUtil2) {
		this.txtFacultivaVolumenUtil2 = txtFacultivaVolumenUtil2;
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

	public void setTxtPorcenIvaSobreUtilidad(InputText txtPorcenIvaSobreUtilidad) {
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

	public void setTxtSubtotalCostoOcvAdministracion(InputText txtSubtotalCostoOcvAdministracion) {
		this.txtSubtotalCostoOcvAdministracion = txtSubtotalCostoOcvAdministracion;
	}

	public InputText getTxtSubtotalCostoOcvImprevistos() {
		return txtSubtotalCostoOcvImprevistos;
	}

	public void setTxtSubtotalCostoOcvImprevistos(InputText txtSubtotalCostoOcvImprevistos) {
		this.txtSubtotalCostoOcvImprevistos = txtSubtotalCostoOcvImprevistos;
	}

	public InputText getTxtSubtotalCostoOcvIvaEquipos() {
		return txtSubtotalCostoOcvIvaEquipos;
	}

	public void setTxtSubtotalCostoOcvIvaEquipos(InputText txtSubtotalCostoOcvIvaEquipos) {
		this.txtSubtotalCostoOcvIvaEquipos = txtSubtotalCostoOcvIvaEquipos;
	}

	public InputText getTxtSubtotalCostoOcvIvaSobreUtilidad() {
		return txtSubtotalCostoOcvIvaSobreUtilidad;
	}

	public void setTxtSubtotalCostoOcvIvaSobreUtilidad(InputText txtSubtotalCostoOcvIvaSobreUtilidad) {
		this.txtSubtotalCostoOcvIvaSobreUtilidad = txtSubtotalCostoOcvIvaSobreUtilidad;
	}

	public InputText getTxtSubtotalCostoOcvUtilidad() {
		return txtSubtotalCostoOcvUtilidad;
	}

	public void setTxtSubtotalCostoOcvUtilidad(InputText txtSubtotalCostoOcvUtilidad) {
		this.txtSubtotalCostoOcvUtilidad = txtSubtotalCostoOcvUtilidad;
	}

	public InputText getTxtSubtotalRecursos() {
		return txtSubtotalRecursos;
	}

	public void setTxtSubtotalRecursos(InputText txtSubtotalRecursos) {
		this.txtSubtotalRecursos = txtSubtotalRecursos;
	}

	public SelectOneMenu getTxtTipoTecnologia() {
		return txtTipoTecnologia;
	}

	public void setTxtTipoTecnologia(SelectOneMenu txtTipoTecnologia) {
		this.txtTipoTecnologia = txtTipoTecnologia;
	}

	public InputText getTxtTotalCostoOcvPrimerAnio() {
		return txtTotalCostoOcvPrimerAnio;
	}

	public void setTxtTotalCostoOcvPrimerAnio(InputText txtTotalCostoOcvPrimerAnio) {
		this.txtTotalCostoOcvPrimerAnio = txtTotalCostoOcvPrimerAnio;
	}

	public InputText getTxtTotalCostoOcvPrimerProyectado() {
		return txtTotalCostoOcvPrimerProyectado;
	}

	public void setTxtTotalCostoOcvPrimerProyectado(InputText txtTotalCostoOcvPrimerProyectado) {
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

	public void setTxtTecnologiaTratamientoAguaId(InputText txtTecnologiaTratamientoAguaId) {
		this.txtTecnologiaTratamientoAguaId = txtTecnologiaTratamientoAguaId;
	}

	public List<TecnologiaTratamientoAguaFacultivaDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataTecnologiaTratamientoAguaFacultiva();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<TecnologiaTratamientoAguaFacultivaDTO> tecnologiaTratamientoAguaFacultivaDTO) {
		this.data = tecnologiaTratamientoAguaFacultivaDTO;
	}

	public TecnologiaTratamientoAguaFacultivaDTO getSelectedTecnologiaTratamientoAguaFacultiva() {
		return selectedTecnologiaTratamientoAguaFacultiva;
	}

	public void setSelectedTecnologiaTratamientoAguaFacultiva(
			TecnologiaTratamientoAguaFacultivaDTO tecnologiaTratamientoAguaFacultiva) {
		this.selectedTecnologiaTratamientoAguaFacultiva = tecnologiaTratamientoAguaFacultiva;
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

	public IBusinessDelegatorView getBusinessDelegatorView() {
		return businessDelegatorView;
	}	

	public Double getCalculoAreafinal() {
		return calculoAreafinal;
	}

	public void setCalculoAreafinal(Double calculoAreafinal) {
		this.calculoAreafinal = calculoAreafinal;
	}

	public InputText getTxtDistanciaLinderosParaArea() {
		return txtDistanciaLinderosParaArea;
	}

	public void setTxtDistanciaLinderosParaArea(InputText txtDistanciaLinderosParaArea) {
		this.txtDistanciaLinderosParaArea = txtDistanciaLinderosParaArea;
	}

	public void setBusinessDelegatorView(IBusinessDelegatorView businessDelegatorView) {
		this.businessDelegatorView = businessDelegatorView;
	}

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
	}
	
	//login, ciudad, etc
	
	public List<Ciudad> getCiudad() {
		return ciudad;
	}

	public void setCiudad(List<Ciudad> ciudad) {
		this.ciudad = ciudad;
	}

	public SelectItem[] getSelectItemCiudad() {

		if (ciudad == null || ciudad.size() == 0) {
			try {
				Object[] condicion = { "estado_1", true, "A", "=" };
				List<Ciudad> lista = businessDelegatorView.findByCriteriaInCiudad(condicion, null, null);
				selectItemCiudad = new SelectItem[lista.size()];

				int i = 0;
				for (Ciudad c : lista) {
					selectItemCiudad[i] = new SelectItem(c.getCiudadId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemCiudad;
	}

	public void setSelectItemCiudad(SelectItem[] selectItemCiudad) {
		this.selectItemCiudad = selectItemCiudad;
	}

	public String getLoginSession() throws Exception {

		FacesContext fc = FacesContext.getCurrentInstance();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String login = null;
		String passWord = null;

		if (auth != null) {

			login = auth.getName();

		} else {

			throw new Exception("No user logged in ");

		}

		return login;
	}

	public String getCompaniaIdSession() throws Exception {

		String compania = null;

		Object[] condicion = { "login", true, getLoginSession(), "=" };
		List<Usuarios> u = businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null);

		if (u != null) {
			for (Usuarios usuarios : u) {
				compania = usuarios.getCompania().getCompaniaId().toString();
			}
		}

		return compania;
	}

	public String getUsuarioIdSession() throws Exception {

		String usuarioId = null;

		Object[] condicion = { "login", true, getLoginSession(), "=" };
		List<Usuarios> u = businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null);

		if (u != null) {
			for (Usuarios usuarios : u) {
				usuarioId = usuarios.getUsuarioId().toString();
			}
		}

		return usuarioId;
	}
	
	public List<ListaRecursosTtaguaDTO> getListaRecursosTtagua() {
		return listaRecursosTtagua;
	}

	public void setListaRecursosTtagua(List<ListaRecursosTtaguaDTO> listaRecursosTtagua) {
		this.listaRecursosTtagua = listaRecursosTtagua;
	}
	
	public TecnologiaTratamientoAguaDetalleDTO getSelectTecDetalle() {
		return selectTecDetalle;
	}

	public void setSelectTecDetalle(TecnologiaTratamientoAguaDetalleDTO selectTecDetalle) {
		this.selectTecDetalle = selectTecDetalle;
	}
	
	public List<RecursosTtaguaDTO> getRecursosTtagua() {
		return recursosTtagua;
	}

	public void setRecursosTtagua(List<RecursosTtaguaDTO> recursosTtagua) {
		this.recursosTtagua = recursosTtagua;
	}
	
	//metodo general

	public void calcularTecnologiasGenerales() {

		// Datos demograficos ingresados
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double aniocenso = FacesUtils.checkDouble(txtDdAniocenso);
		Double poblacioncenso2018 = FacesUtils.checkDouble(txtDdCenso2018);
		Double tasageografica = FacesUtils.checkDouble(txtDdTasaGeometrica);
		Double periododisenio = FacesUtils.checkDouble(txtDdPeriodoDeDisenio);
		Double numerohabitantesxvivienda = FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda);
		// Calculos de datos demograficos
		Double poblacionactual = 0.0;
		Double poblacionesperada = 0.0;
		Double numerousuarios = 0.0;

		// calculos datos demograficos inicio
		if (aniocenso != null && poblacioncenso2018 != null && tasageografica != null) {

			double resultado = (poblacioncenso2018 * Math.pow((1 + tasageografica), aniocenso - 2018));
			double resultadoRedon = Math.round(resultado);
			txtDdPoblacionActual.setValue(resultadoRedon);
			poblacionactual = FacesUtils.checkDouble(txtDdPoblacionActual);
		}

		if (poblacionactual != null && tasageografica != null && periododisenio != null) {
			double resultado = (poblacionactual * Math.pow((1 + tasageografica), periododisenio));
			double resultadoRedon = Math.round(resultado);
			txtDdPoblacionEsperada.setValue(resultadoRedon);
			poblacionesperada = FacesUtils.checkDouble(txtDdPoblacionEsperada);
		}
		if (poblacionesperada != null && numerohabitantesxvivienda != null) {

			Double resultado = (poblacionesperada / numerohabitantesxvivienda);
			double resultadoRedon = Math.round(resultado);
			txtDdNumeroDeUsuarios.setValue(resultadoRedon);
			numerousuarios = FacesUtils.checkDouble(txtDdNumeroDeUsuarios);
		}
		// final

		// Datos ingresados caudal de diseño
		Double DotacionNeta = FacesUtils.checkDouble(txtDdDotacionNeta);
		Double coberturaAlcantarillado = FacesUtils.checkDouble(txtDdCoberturaDeAlcantarillado);
		Double factorRetorno = FacesUtils.checkDouble(txtDdFactorDeRetorno);
		Double factorProduccionAguasRIndustri = FacesUtils
				.checkDouble(txtDdFactorProduccionDeAguasResidualesIndustriales);
		Double areaIndustri = FacesUtils.checkDouble(txtDdAreaIndustrial);
		Double factorProduccionAguasRComerci = FacesUtils
				.checkDouble(txtDdFactorProduccionDeAguasResidualesComerciales);
		Double areaComerial = FacesUtils.checkDouble(txtDdAreaComercial);
		Double factorProduccionAguasRInstitucio = FacesUtils
				.checkDouble(txtDdFactorProduccionDeAguasResidualesInstitucionales);
		Double areaInstitu = FacesUtils.checkDouble(txtDdAreaInstitucionales);
		Double areaInfiltracionHas = FacesUtils.checkDouble(txtDdAreaInfiltracionHas);
		Double infiltracionHas = FacesUtils.checkDouble(txtDdInfiltracionLshas);
		// calculos caudal de diseño
		Double caudalAguaDomesticas = 0.0;
		Double caudalAguaIndustriales = 0.0;
		Double caudalAguaComercial = 0.0;
		Double caudalAguaInstitu = 0.0;
		Double caudalTotalDeAguas = 0.0;
		Double caudalDeinfiltracion = 0.0;
		Double qMedioLs = 0.0;

		// inicio calculos caudales de diseño
		if (poblacionesperada != null && DotacionNeta != null && factorRetorno != null
				&& coberturaAlcantarillado != null) {

			Double constante = 86400.0;
			Double resultado = (poblacionesperada * DotacionNeta * factorRetorno * coberturaAlcantarillado / constante);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalDeAguasResidualesDomesticas.setValue(resultadoRedondeado);
			caudalAguaDomesticas = FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesDomesticas);
		}
		if (factorProduccionAguasRIndustri != null && areaIndustri != null) {
			Double resultado = (factorProduccionAguasRIndustri * areaIndustri);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalDeAguasResidualesIndustriales.setValue(resultadoRedondeado);
			caudalAguaIndustriales = FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesIndustriales);
		}
		if (factorProduccionAguasRComerci != null && areaComerial != null) {
			Double resultado = (factorProduccionAguasRComerci * areaComerial);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalDeAguasResidualesComerciales.setValue(resultadoRedondeado);
			caudalAguaComercial = FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesComerciales);
		}
		if (factorProduccionAguasRInstitucio != null && areaInstitu != null) {
			Double resultado = (factorProduccionAguasRInstitucio * areaInstitu);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalDeAguasResidualesInstitucionales.setValue(resultadoRedondeado);
			caudalAguaInstitu = FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesInstitucionales);
		}
		if (caudalAguaDomesticas != null && caudalAguaIndustriales != null && caudalAguaComercial != null
				&& caudalAguaInstitu != null) {
			Double resultado = (caudalAguaDomesticas + caudalAguaIndustriales + caudalAguaComercial
					+ caudalAguaInstitu);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalTotalDeAguasResiduales.setValue(resultadoRedondeado);
			caudalTotalDeAguas = FacesUtils.checkDouble(txtDdCaudalTotalDeAguasResiduales);
		}
		if (areaInfiltracionHas != null && infiltracionHas != null) {

			Double resultado = (areaInfiltracionHas * infiltracionHas);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdCaudalDeInfiltracionLs.setValue(resultadoRedondeado);
			caudalDeinfiltracion = FacesUtils.checkDouble(txtDdCaudalDeInfiltracionLs);
		}
		if (caudalTotalDeAguas != null && caudalDeinfiltracion != null) {

			Double resultado = (caudalTotalDeAguas + caudalDeinfiltracion);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDdQmedioLs.setValue(resultadoRedondeado);
			qMedioLs = FacesUtils.checkDouble(txtDdQmedioLs);
		}

		// Datos variable de mayoracion
		Double fmh = 0.0;
		Double fmd = 0.0;
		Double fmm = 0.0;
		Double fmhCalculado = 0.0;
		Double fmdCalculado = 0.0;
		Double fmmCalculado = 0.0;
		Double caudalMaximoH = 0.0;
		Double caudalMaximoD = 0.0;
		Double caudalMaximoM = 0.0;
		// Factor de mayoracion
		if (caudalTotalDeAguas != null) {

			// constantes de 10,90,700
			Double constanteK5 = 10.0;
			Double constanteK7 = 90.0;
			Double constanteK9 = 700.0;
			// fmh
			Double constanteL5 = 4.0;
			Double constanteL7 = 2.9;
			Double constanteL9 = 2.0;
			// fmD
			Double constanteM5 = 3.0;
			Double constanteM7 = 2.1;
			Double constanteM9 = 1.5;
			// fmh
			Double constanteN5 = 1.7;
			Double constanteN7 = 1.5;
			Double constanteN9 = 1.2;

			Double fmh1L6 = (constanteL7 - constanteL5) / (constanteK7 - constanteK5);
			Double fmh2L8 = (constanteL9 - constanteL5) / (constanteK9 - constanteK7);
			Double fmd1M6 = (constanteM7 - constanteM5) / (constanteK7 - constanteK5);
			Double fmd2M8 = (constanteM9 - constanteM7) / (constanteK9 - constanteK7);
			Double fmm1N6 = (constanteN7 - constanteN5) / (constanteK7 - constanteK5);
			Double fmm2N8 = (constanteN9 - constanteN7) / (constanteK9 - constanteK7);

			if (caudalTotalDeAguas <= constanteK5) {
				fmh = (constanteL5);
				txtFmh.setValue(fmh);
			} else if (caudalTotalDeAguas > constanteK5) {
				fmh = (constanteL7 + (-constanteK7 + caudalTotalDeAguas) * fmh1L6);
				txtFmh.setValue(fmh);
			} else if (caudalTotalDeAguas == constanteK7) {
				fmh = (constanteL7);
				txtFmh.setValue(fmh);
			} else if (caudalTotalDeAguas > constanteK7) {
				fmh = (constanteL9 - (constanteK9 - caudalTotalDeAguas) * fmh2L8);
				txtFmh.setValue(fmh);
			} else if (caudalTotalDeAguas == constanteK9) {
				fmh = (constanteL9);
				txtFmh.setValue(fmh);
			} else if (caudalTotalDeAguas > constanteK9) {
				fmh = (constanteL9);
				txtFmh.setValue(fmh);
			}

			if (caudalTotalDeAguas <= constanteK5) {
				fmd = constanteM5;
				txtFmd.setValue(fmd);
			} else if (caudalTotalDeAguas > constanteK5) {
				fmd = constanteM7 + (-constanteK7 + caudalTotalDeAguas) * fmd1M6;
				txtFmd.setValue(fmd);
			} else if (caudalTotalDeAguas == constanteK7) {
				fmd = constanteM7;
				txtFmd.setValue(fmd);
			} else if (caudalTotalDeAguas > constanteK7) {
				fmd = constanteM9 - (constanteK9 - caudalTotalDeAguas) * fmd2M8;
				txtFmd.setValue(fmd);
			} else if (caudalTotalDeAguas == constanteK9) {
				fmd = constanteM9;
				txtFmd.setValue(fmd);
			} else if (caudalTotalDeAguas > constanteK9) {
				fmd = constanteM9;
				txtFmd.setValue(fmd);
			}

			if (caudalTotalDeAguas <= constanteK5) {
				fmm = constanteN5;
				txtFmm.setValue(fmm);
			} else if (caudalTotalDeAguas > constanteK5) {
				fmm = constanteN7 + (-constanteK7 + caudalTotalDeAguas) * fmm1N6;
				txtFmm.setValue(fmm);
			} else if (caudalTotalDeAguas == constanteK7) {
				fmm = constanteN7;
				txtFmm.setValue(fmm);
			} else if (caudalTotalDeAguas > constanteK7) {
				fmm = constanteN9 - (constanteK9 - caudalTotalDeAguas) * fmm2N8;
				txtFmm.setValue(fmm);
			} else if (caudalTotalDeAguas == constanteK9) {
				fmm = constanteN9;
				txtFmm.setValue(fmm);
			} else if (caudalTotalDeAguas > constanteK9) {
				fmm = constanteN9;
				txtFmm.setValue(fmm);
			}

		}

		if (fmh != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmh * caudalTotalDeAguas + caudalDeinfiltracion;
			txtFmhCalcu.setValue(resultado);
			fmhCalculado = FacesUtils.checkDouble(txtFmhCalcu);
		}
		if (fmd != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmd * caudalTotalDeAguas + caudalDeinfiltracion;
			txtFmdCalcu.setValue(resultado);
			fmdCalculado = FacesUtils.checkDouble(txtFmdCalcu);
		}
		if (fmm != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmm * caudalTotalDeAguas + caudalDeinfiltracion;
			txtFmmCalcu.setValue(resultado);
			fmmCalculado = FacesUtils.checkDouble(txtFmmCalcu);
		}

		if (fmhCalculado != null && caudalTotalDeAguas != null) {

			Double resultado = 0.0;

			if (fmhCalculado < 30) {
				resultado = 3 * caudalTotalDeAguas;
			} else {
				resultado = fmhCalculado;
			}
			txtCaudalMaximoHorario.setValue(resultado);
			caudalMaximoH = FacesUtils.checkDouble(txtCaudalMaximoHorario);
		}

		if (fmdCalculado != null && caudalTotalDeAguas != null) {

			Double resultado = 0.0;

			if (fmdCalculado < 30) {
				resultado = 3 * caudalTotalDeAguas;
			} else {
				resultado = fmdCalculado;
			}
			txtCaudalMaximoDiario.setValue(resultado);
			caudalMaximoD = FacesUtils.checkDouble(txtCaudalMaximoDiario);
		}

		if (fmmCalculado != null && caudalTotalDeAguas != null) {

			Double resultado = 0.0;

			if (fmmCalculado < 30) {
				resultado = 3 * caudalTotalDeAguas;
			} else {
				resultado = fmmCalculado;
			}
			txtCaudalMaximoMensual.setValue(resultado);
			caudalMaximoM = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		}

		// Datos percapital
				Double caudalDeCadaReactor = caudalMaximoM / numeroUnidades;
				Double dboMgl = FacesUtils.checkDouble(txtCdaDbomgl);
				Double dqoMgl = FacesUtils.checkDouble(txtCdaDqomlg);
				Double sstMlg = FacesUtils.checkDouble(txtCdaSstmgl);
				Double sulfatosPerca = FacesUtils.checkDouble(txtCdaSulfatosmgl);
				Double nitrogrnoTo = FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl);
				Double eColiPercapita = FacesUtils.checkDouble(txtCdaEcoliUfc100Ml);
				Double coliformesFeca = FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml);
				Double huevosHelmeticos = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro);
				// RESULTADOS PERCAPITAL
				Double dqoAportesPerca = 0.0;
				Double dboAportesPerca = 0.0;
				Double sstAportesPerca = 0.0;
				// APORTES PERCAPITAL
				if (caudalDeCadaReactor != null && dqoMgl != null && poblacionactual != null && areaComerial != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (caudalDeCadaReactor * dqoMgl * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcDbo5PercapitaKghabdia.setValue(resultadoRedondeado);
					dboAportesPerca = FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia);
				}

				if (caudalDeCadaReactor != null && dboMgl != null && poblacionactual != null && areaComerial != null
						&& caudalTotalDeAguas != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (caudalDeCadaReactor * dboMgl * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcDqoPercapitaKghabdia.setValue(resultadoRedondeado);
					dqoAportesPerca = FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia);
				}
				if (caudalDeCadaReactor != null && sstMlg != null && poblacionactual != null && areaComerial != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (caudalDeCadaReactor * sstMlg * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcSstPercapitaKghabdia.setValue(resultadoRedondeado);
					sstAportesPerca = FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia);
				}
				if (caudalDeCadaReactor != null && sulfatosPerca != null && poblacionactual != null && areaComerial != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (caudalDeCadaReactor * sulfatosPerca * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcSulfatosPercapitaKghabdia.setValue(resultadoRedondeado);
				}
				if (qMedioLs != null && nitrogrnoTo != null && poblacionactual != null && caudalDeCadaReactor != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (caudalDeCadaReactor * nitrogrnoTo * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcNitrogenoTotalPercapitaKghabdia.setValue(resultadoRedondeado);
				}
				if (caudalDeCadaReactor != null && eColiPercapita != null && poblacionactual != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (eColiPercapita * caudalDeCadaReactor * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcEcoliPercapitaUfchabdia.setValue(resultadoRedondeado);
				}
				if (caudalDeCadaReactor != null && coliformesFeca != null && poblacionactual != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (coliformesFeca * caudalDeCadaReactor * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcColiformesFecalesPercapitaUfchabdia.setValue(resultadoRedondeado);
				}
				// preguntar porque algunas estan vacias en excel
				if (caudalDeCadaReactor != null && huevosHelmeticos != null && poblacionactual != null) {
					Double constante = 86400.0;
					Double constante2 = 1000000.0;
					Double resultado = (huevosHelmeticos * caudalDeCadaReactor * constante / (poblacionactual * constante2));
					double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
					txtApdcHuevosHelmintosPercapitaHuevosl.setValue(resultadoRedondeado);
				}
		// cargas contaminantes
		// calidad de agua
		Double temperatura = FacesUtils.checkDouble(txtCdaTemperatura);
		// resultados de cargas
		Double tiTemperatura = 0.0;
		Double taTemperaturaAmbi = 0.0;

		if (dboAportesPerca != null && poblacionactual != null) {
			Double resultado = dboAportesPerca * poblacionactual;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCcddDbo5AfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (dqoAportesPerca != null && poblacionactual != null) {
			Double resultado = dqoAportesPerca * poblacionactual;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCcddDqoAfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (sstAportesPerca != null && poblacionactual != null) {
			Double resultado = sstAportesPerca * poblacionactual;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCcddSstAfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (temperatura != null) {
			txtCcddTitemperaturaAfluenteoc.setValue(temperatura);
			tiTemperatura = FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc);
		}
		if (tiTemperatura != null) {
			txtCcddTaTemperaturaAmbienteoc.setValue(tiTemperatura - 2);
			taTemperaturaAmbi = FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc);
		}

	}

	// Calculos Facultiva
	public void calcularTecnologiaFacultiva() {

		// ingresados
		Double distanciaDeLinderos = 0.0;
		Double temperatura = FacesUtils.checkDouble(txtCdaTemperatura);
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double dboMgl = FacesUtils.checkDouble(txtCdaDbomgl);
		Double h = FacesUtils.checkDouble(txtFacultivaH);
		Double s = FacesUtils.checkDouble(txtFacultivaS);
		Double bordeLibre = FacesUtils.checkDouble(txtFacultivaBordeLibre);
		Double bL = FacesUtils.checkDouble(txtFacultivaBL);
		Double bArribautilasumido = FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido);
		Double huevosHelmintos = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro);
		// calculos carga organica superficial que puede aplicarse
		Double cargaOrganicaSuper = 0.0;
		Double cargaOrganicaAplicarDBO = 0.0;
		Double bEnelFondo = 0.0;
		Double lEnElFondo = 0.0;
		Double lArribaUltil = 0.0;
		Double volumenUtil = 0.0;
		Double chequeoTrh = 0.0;
		Double eficiencia = 0.0;
		Double trh = 0.0;
		Double areaRequeridaHectareas = 0.0;
		Double lUtilM = 0.0;
		Double bUtilM = 0.0;
		Double lCom1 = 0.0;
		Double volComp1 = 0.0;
		Double volComp2 = 0.0;
		Double qMedioLs = FacesUtils.checkDouble(txtDdQmedioLs);
		Double kt = 0.0;
		Double k1 = 0.0;
		Double trhhqf1 = 0.0;
		Double trhhqf2 = 0.0;
		Double trhhqf3 = 0.0;
		Double remcf = 0.0;
		Double dboEfluente = 0.0;
		String chequoCumple = "";
		Double calculoDeArea = 0.0;

		if (temperatura != null) {
			Double constante0 = 350.0;
			Double constante1 = 1.107;
			Double constante2 = 0.002;
			Double constante3 = 25.0;

			Double resultado = (constante0 * Math.pow(constante1 - constante2 * temperatura, temperatura - constante3));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaCargaOrganicaSuperficialDbohadia.setValue(resultadoRedondeado);
			cargaOrganicaSuper = FacesUtils.checkDouble(txtFacultivaCargaOrganicaSuperficialDbohadia);
		}

		// carga organica a aplicar DBO
		if (qMedioLs != null && numeroUnidades != null && dboMgl != null) {

			Double constante0 = 86400.0;
			Double constante1 = 1000000.0;

			Double resultado = qMedioLs * dboMgl * constante0 / (constante1 * numeroUnidades);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaCargaOrganicaAAplicarDbo.setValue(resultadoRedondeado);
			cargaOrganicaAplicarDBO = FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDbo);
		}

		// carga organica a aplicar DBO otra
		if (qMedioLs != null && numeroUnidades != null && dboMgl != null) {

			Double constante0 = 86400.0;
			Double constante1 = 1000.0;

			Double resultado = qMedioLs * dboMgl * constante0 / (constante1 * numeroUnidades);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaCargaOrganicaAAplicarDqo.setValue(resultadoRedondeado);
		}
		// AreaRequerida
		if (cargaOrganicaAplicarDBO != null && cargaOrganicaSuper != null) {
			Double resultado = cargaOrganicaAplicarDBO / cargaOrganicaSuper;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaAreaRequeridaHectareas.setValue(resultadoRedondeado);
			areaRequeridaHectareas = FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas);
		}
		// B en el fondo
		if (h != null && s != null && bArribautilasumido != null) {

			Double constante = 2.0;

			Double resultado = bArribautilasumido - constante * h * s;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaBEnElFondo.setValue(resultadoRedondeado);
			bEnelFondo = FacesUtils.checkDouble(txtFacultivaBEnElFondo);
		}

		// L arriba util
		if (bL != null && bArribautilasumido != null) {
			Double resultado = bArribautilasumido * bL;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaLArribaUtil.setValue(resultadoRedondeado);
			lArribaUltil = FacesUtils.checkDouble(txtFacultivaLArribaUtil);
		}

		// L EN EL FONDO
		if (h != null && s != null && lArribaUltil != null) {

			Double constante = 2.0;

			Double resultado = lArribaUltil - constante * h * s;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaLEnElFondo.setValue(resultadoRedondeado);
			lEnElFondo = FacesUtils.checkDouble(txtFacultivaLEnElFondo);

		}
		// Volumen util //esta malo revisar
		if (h != null && bEnelFondo != null && lEnElFondo != null && bArribautilasumido != null
				&& lArribaUltil != null) {
			Double resultado = h * (bEnelFondo * lEnElFondo + bArribautilasumido * lArribaUltil
					+ Math.pow(bEnelFondo * lEnElFondo * bArribautilasumido * lArribaUltil, 0.5)) / 3;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaVolumenUtil.setValue(resultadoRedondeado);
			volumenUtil = FacesUtils.checkDouble(txtFacultivaVolumenUtil);
		}
		if (volumenUtil != null && qMedioLs != null && numeroUnidades != null) {

			Double constante0 = 86400.0;
			Double constante1 = 1000.0;

			Double resultado = volumenUtil / (qMedioLs / (numeroUnidades * constante1)) / constante0;
			double resultadoRedondeado = Math.round(resultado * 100) / 100;
			txtFacultivaChequeoTrh.setValue(resultadoRedondeado);
			chequeoTrh = FacesUtils.checkDouble(txtFacultivaChequeoTrh);

			if (chequeoTrh < 4) {
				txtFacultivaChequeoTrhCumple.setValue("No aceptado");
			} else {
				txtFacultivaChequeoTrhCumple.setValue("Aceptado");
			}
			 chequoCumple = FacesUtils.checkString(txtFacultivaChequeoTrhCumple);
		}
		
		//falta Volumen requerido
		
		if(chequoCumple != null ) {
			if(chequoCumple == "No aceptado") {
				Double resultado = 4*chequeoTrh*86.4;
				txtFacultivaVolumenRequerido.setValue(resultado);
			}else {
				String resultadoString = "Correcto";
				txtFacultivaVolumenRequerido.setValue(resultadoString);
			}
			
		}
		
		if (temperatura != null) {
			Double constante0 = 2.0;
			Double constante1 = 20.0;

			Double resultado = constante0 * temperatura + constante1;
			txtFacultivaEficiencia.setValue(resultado);
			eficiencia = FacesUtils.checkDouble(txtFacultivaEficiencia);
		}
		if (volumenUtil != null && qMedioLs != null) {
			Double constante0 = 86400.0;
			Double constante1 = 1000.0;

			Double resultado = volumenUtil / (qMedioLs * constante0 / constante1);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaTrh.setValue(resultadoRedondeado);
			trh = FacesUtils.checkDouble(txtFacultivaTrh);
		}
		// K1

		if (temperatura != null) {
			Double constante0 = 0.1;
			Double constante1 = 1.03;
			Double constante2 = 20.0;

			Double resultado = constante0 * Math.pow(constante1, temperatura - constante2);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaK1.setValue(resultadoRedondeado);
			k1 = FacesUtils.checkDouble(txtFacultivaK1);
		}
		// KT
		if (temperatura != null) {
			Double constante0 = 2.6;
			Double constante1 = 1.19;
			Double constante2 = 20.0;

			Double resultado = constante0 * Math.pow(constante1, temperatura - constante2);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaKt.setValue(resultadoRedondeado);
			kt = FacesUtils.checkDouble(txtFacultivaKt);
		}

		if (bArribautilasumido != null && s != null && bordeLibre != null && lArribaUltil != null) {

			Double constante = 2.0;

			Double resultado = (bArribautilasumido + s * bordeLibre * constante)
					* (lArribaUltil + s * bordeLibre * constante);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaAsCoronaM2.setValue(resultadoRedondeado);
		}
		if (areaRequeridaHectareas != null) {
			Double resultado = areaRequeridaHectareas * 10000;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaAsUtilM2.setValue(resultadoRedondeado);
		}
		// LI util
		if (lArribaUltil != null) {
			txtFacultivaLUtilM.setValue(lArribaUltil);
			lUtilM = FacesUtils.checkDouble(txtFacultivaLUtilM);
		}
		// B UTIL
		if (bArribautilasumido != null) {
			txtFacultivaBUtilM.setValue(bArribautilasumido);
			bUtilM = FacesUtils.checkDouble(txtFacultivaBUtilM);
		}
		// As L y B
		if (lUtilM != null && bUtilM != null) {
			Double resultado = lUtilM * bUtilM;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaAsLYB.setValue(resultadoRedondeado);
		}
		// L comp 1
		if (lUtilM != null) {
			Double resultado = lUtilM / 3;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaLComp1.setValue(resultadoRedondeado);
			lCom1 = FacesUtils.checkDouble(txtFacultivaLComp1);
		}
		// A comp 1
		if (bUtilM != null && lCom1 != null) {
			Double resultado = bUtilM * lCom1;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaAComp1.setValue(resultadoRedondeado);
		}
		// h uitl
		if (h != null) {
			txtFacultivaHUtilM.setValue(h);
		}
		// talud
		if (s != null) {
			txtFacultivaTalud.setValue(s);
		}
		// Vol. Comp 1
		if (bUtilM != null && lCom1 != null && h != null && s != null) {

			Double C37 = bUtilM;
			Double C39 = lCom1;
			Double C41 = h;
			Double C42 = s;

			Double resultado = (C39 - C42 * C41) * C42 * C41 * C41 + (C39 - C42 * C41) * (C37 - 2 * C42 * C41) * C41
					+ (C37 - 2 * C42 * C41) * C42 * C41 * C41 / 2 + (C41 * Math.pow((C42 * C41), 2)) * 4 / 6;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaVolComp1.setValue(resultadoRedondeado);
			volComp1 = FacesUtils.checkDouble(txtFacultivaVolComp1);
			// (C39 - C42 * C41) * C42 * C41 * C41 +(C39 - C42 * C41) * (C37 - 2 * C42 *
			// C41) * C41 +(C37 - 2 * C42 * C41) * C42 * C41 * C41 / 2 +(C41 * Math.pow((C42
			// * C41), 2)) * 4 / 6;

		}

		if (bUtilM != null && lCom1 != null && h != null && s != null) {

			Double C37 = bUtilM;
			Double C39 = lCom1;
			Double C41 = h;
			Double C42 = s;

			Double resultado = (C39 * (C37 - 2 * C42 * C41) * C41 + C42 * C41 * C39 * C41);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaVolComp2.setValue(resultadoRedondeado);
			volComp2 = FacesUtils.checkDouble(txtFacultivaVolComp2);
			// (C39 * (C37 - 2 * C42 * C41) * C41 + C42 * C41 * C39 * C41);

		}
		if (volComp1 != null) {
			txtFacultivaVolComp3.setValue(volComp1);
		}
		if (bUtilM != null && lCom1 != null && h != null && s != null) {

			Double C36 = lUtilM;
			Double C37 = bUtilM;
			Double C39 = lCom1;
			Double C41 = h;
			Double C42 = s;

			Double resultado = (C36 - 2 * C41 * C42) * (C37 - 2 * C41 * C42) * C41
					+ (C36 - 2 * C41 * C42) * C41 * C42 * C41 + (C37 - 2 * C41 * C42) * C41 * C42 * C41
					+ (Math.pow(C41 * C42, 2)) * C41 * 4 / 3;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaVolumenUtil.setValue(resultadoRedondeado);

			// (C36 - 2 * C41 * C42) * (C37 - 2 * C41 * C42) * C41 +(C36 - 2 * C41 * C42) *
			// C41 * C42 * C41 +(C37 - 2 * C41 * C42) * C41 * C42 * C41 +(Math.pow(C41 *
			// C42, 2)) * C41 * 4 / 3;
		}
		if (volComp1 != null && qMedioLs != null) {
			Double constante = 86.4;
			Double resultado = volComp1 / (constante * qMedioLs);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaTrhQf1.setValue(resultadoRedondeado);
			trhhqf1 = FacesUtils.checkDouble(txtFacultivaTrhQf1);
		}
		if (volComp2 != null && qMedioLs != null) {
			Double constante = 86.4;
			Double resultado = volComp2 / (constante * qMedioLs);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaTrhQf2.setValue(resultadoRedondeado);
			trhhqf2 = FacesUtils.checkDouble(txtFacultivaTrhQf2);
		}
		if (volComp1 != null && qMedioLs != null) {
			Double constante = 86.4;
			Double resultado = volComp1 / (constante * qMedioLs);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaTrhQf3.setValue(resultadoRedondeado);
			trhhqf3 = FacesUtils.checkDouble(txtFacultivaTrhQf3);
		}

		// rem cf
		if (kt != null && trhhqf1 != null && trhhqf2 != null && trhhqf3 != null) {
			Double constante = 1.0;
			Double resultado = (constante - constante / ((kt * trhhqf1) * (kt * trhhqf2) * (kt * trhhqf3)));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaPorcenRemCf.setValue(resultadoRedondeado);
			remcf = FacesUtils.checkDouble(txtFacultivaPorcenRemCf);
		}
		// remhh
		if (huevosHelmintos != null && trhhqf1 != null && trhhqf2 != null && trhhqf3 != null) {
			double c12 = (huevosHelmintos);
			double c47 = (trhhqf1);
			double c48 = (trhhqf2);
			double c49 = (trhhqf3);
			double resultado = 100 * (c12 - c12 * (0.14 * Math.pow(2.72, (-0.38 * c47)))* (0.14 * Math.pow(2.72, (-0.38 * c48))) * (0.14 * Math.pow(2.72, (-0.38 * c49)))) / c12;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaPorcenRemHh.setValue(resultadoRedondeado);
		}
		// remDbo
		if (dboMgl != null && k1 != null && trhhqf1 != null && trhhqf2 != null && trhhqf3 != null) {
			Double resultado = 100* (dboMgl - (dboMgl / ((1 + (k1 * trhhqf1)) * (1 + (k1 * trhhqf2)) * (1 + (k1 * trhhqf3)))))
					/ dboMgl;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaPorcenRemDbo5.setValue(resultadoRedondeado);
		}
		// dbo efluente
		if (dboMgl != null && k1 != null && trhhqf1 != null && trhhqf2 != null && trhhqf3 != null) {
			Double resultado = (dboMgl / ((1 + (k1 * trhhqf1)) * (1 + (k1 * trhhqf2)) * (1 + (k1 * trhhqf3))));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaDboEfluente.setValue(resultadoRedondeado);
			dboEfluente = FacesUtils.checkDouble(txtFacultivaDboEfluente);
		}
		// dboFiltrada
		if (dboEfluente != null) {
			Double constante = 0.3;
			Double resultado = constante * dboEfluente;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaDboFiltrada.setValue(resultadoRedondeado);
		}
		//
		if (dboEfluente != null) {
			txtFacultivaEquipoElectromecanico.setValue(dboEfluente);
		}
		// excavaciones
		if (volumenUtil != null) {
			txtFacultivaExcavaciones.setValue(volumenUtil);
		}
		// concretos
		Double largo = bArribautilasumido / 2;
		Double ancho = 1.0;
		Double esperolosa = 0.25;
		Double espesormuros = 0.2;
		if (largo != null && ancho != null && esperolosa != null && espesormuros != null) {
			Double resultado = (largo + 2 * espesormuros) * (ancho + 2 * espesormuros) * esperolosa
					+ (largo * 2 * espesormuros * 0) + (ancho * 2 * espesormuros * 0);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaConcretosIncRefuerzo.setValue(resultadoRedondeado);
		}
		// tuberias
		if (bArribautilasumido != null) {
			txtFacultivaTuberias.setValue(bArribautilasumido);
		}
		// impermeabilizaciones
		if (bEnelFondo != null && lEnElFondo != null) {
			Double resultado = lEnElFondo * bEnelFondo + (lEnElFondo + 3) * 2 * 2 + (bEnelFondo + 3) * 2 * 2;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaImpermeabilizaciones.setValue(resultadoRedondeado);
		}
		//calculo De Area
		Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
		Double calculoArea = 0.0;
		
		
		if(distanciaLinderosArea != null && bArribautilasumido != null && lArribaUltil != null && numeroUnidades != null) {
			Double resultado = (lArribaUltil+2*distanciaLinderosArea)*(bArribautilasumido*4)*numeroUnidades;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			calculoAreafinal =(resultadoRedondeado);
			calculoArea = resultadoRedondeado;
		}
		
		if (lArribaUltil != null && bArribautilasumido != null && numeroUnidades != null) {
			Double resultado = (lArribaUltil+2*distanciaDeLinderos)*(bArribautilasumido+distanciaDeLinderos*4)*numeroUnidades;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaImpermeabilizaciones.setValue(resultadoRedondeado);
		}
	}
	
	
	public void action_ConsultarDatos() throws Exception {

		String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

		if (tipoTecno == null) {
			tipoTecno = "laguna_Facultiva_Bafles";
			tipoTecno = "laguna_Facultiva";
		}

		if (tipoTecno != null) {

			long totalRegistros = 0;
			data = businessDelegator2View.getDataTratamientoAguaFacultativaByFiltros(tipoTecno);

			if (data != null && data.size() > 0) {

				for (TecnologiaTratamientoAguaFacultivaDTO data1 : data) {
					totalRegistros += 1;
				}
				txtTotalRegistros.setValue(totalRegistros);
			} else {
				txtTotalRegistros.setValue(totalRegistros);
			}

		}

	}
	
	public void cargarRecursos() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double excavaciones = FacesUtils.checkDouble(txtFacultivaExcavaciones);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double impermeabilizacion = FacesUtils.checkDouble(txtFacultivaImpermeabilizaciones);
		Double concretoIncR = FacesUtils.checkDouble(txtFacultivaConcretosIncRefuerzo);
		Double benelfondo = FacesUtils.checkDouble(txtFacultivaBEnElFondo);
		Double bArribaUtilAsumido = FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido);
		Double tuberias = FacesUtils.checkDouble(txtFacultivaTuberias);
		Double calculoArea = calculoAreafinal;
		Double areaRequeridaHecta = FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas);
		//calculados
		Double excavacion = 0.0;
		Double estructurasDeConcretoIncRefuerzo = 0.0;
		
		if (dataDetalle != null && dataDetalle.size()>0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);
				dataDetalle = null;
			}
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "facultativa");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorUnitario() != null) {
						valorUnitario = data.getValorUnitario().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					//OBRA 
					
					
					//Excavacion
					if (data.getCodigo().equals("FA1.01") && excavaciones != null ) {
						
						cantidad = excavaciones;
						excavacion = cantidad;
					}
					//Relleno con material del sitio + Conf. Taludes
					if (data.getCodigo().equals("FA1.02") && excavacion != null) {
						Double constante = 0.51;
						cantidad = constante*excavacion;

					}
					//impermeabilizacion
					
					if (data.getCodigo().equals("FA1.03") && impermeabilizacion != null) {
						
						cantidad = impermeabilizacion;
					}
					//Estructuras de concreto.  Inc. Refuerzo
					if (data.getCodigo().equals("FA1.04") && concretoIncR != null) {
						Double constante = 2.0;
						cantidad = constante*impermeabilizacion;
						estructurasDeConcretoIncRefuerzo = cantidad;
					}
					//Remates geomembrana sobre muros
					if (data.getCodigo().equals("FA1.05") && benelfondo != null && bArribaUtilAsumido != null) {
						Double constante = 0.7;
						Double constante2 = 4.5;
						cantidad = benelfondo*constante*constante2+(bArribaUtilAsumido)*2/4;
						
					}
					
					//OBRA HIDROSANITARIA
					
					//Tubería de alimentación 8"
					if (data.getCodigo().equals("FA2.01") && tuberias != null ) {
						Double constante = 2.0;
						
						cantidad = tuberias/constante;
					}
					//Tubería de interconexión 10" aligerada
					if (data.getCodigo().equals("FA2.02") && bArribaUtilAsumido != null ) {
						Double constante = 2.0;
						
						cantidad = constante*bArribaUtilAsumido;
					}
					//Vertedero fibra de vidrio //ingresado por el usuario
					if (data.getCodigo().equals("FA2.03")) {
						Double constante = 1.0;
						
						cantidad = constante;
					}
					//Obra arquitectonica
					
					//Unidad de operaciones //ingresado por el usuario
					if (data.getCodigo().equals("FA3.01") ) {
						Double constante = 30.0;
						
						cantidad = constante*bArribaUtilAsumido;
					}
					//Cerramiento //le faltan 2 variables completar
					if (data.getCodigo().equals("FA3.02") && calculoArea != null ) {
						Double constante = Math.pow(4.0*calculoArea, 0.5);
						
						cantidad = constante*bArribaUtilAsumido;
					}
					//Empradización //faltan variables
					if (data.getCodigo().equals("FA3.03") && calculoArea != null && areaRequeridaHecta != null ) {
						Double constante = calculoArea-areaRequeridaHecta*10000;
						
						cantidad = constante;
					}
					
					//Obra electrica
					
					//Sistema de bombeo //se ingresa
					
					if (data.getCodigo().equals("FA4.01") ) {
						Double constante = 1.0;
						
						cantidad = constante;
					}
					//Unidad de operaciones
					if (data.getCodigo().equals("FA4.02") ) {
						Double constante = 1.0;
						
						cantidad = constante;
					}
					//Alumbrado externo
					if (data.getCodigo().equals("FA4.03") ) {
						Double constante = 1.0;
						
						cantidad = constante;
					}
					
					
					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					dataDetalle.add(dto);
					Double subTotalRecursos = 0.0;
					if (dataDetalle != null && dataDetalle.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
							subTotalRecursos += dataDet.getValorTotal();
							
						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtSubtotalRecursos.setValue(subTotalRecursos);
						txtSubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(txtSubtotalCostoOcv);
						txtSubtotalCostoOcvAdministracion.setValue(subtotalCostoOcv * 0.1);
						subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion);
						txtSubtotalCostoOcvImprevistos.setValue(subtotalCostoOcv * 0.07);
						subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos);
						txtSubtotalCostoOcvUtilidad.setValue(subtotalCostoOcv * 0.08);
						subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad);
						txtSubtotalCostoOcvIvaSobreUtilidad.setValue(subtotalCostoOcvUtilidad * 0.16);
						subtotalCostoOcvIvaSobreUtilidad = FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad);
						txtSubtotalCostoOcvIvaEquipos.setValue(0.0);
						subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos);
						txtTotalCostoOcvPrimerAnio.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio);
						txtTotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}
	}

}
