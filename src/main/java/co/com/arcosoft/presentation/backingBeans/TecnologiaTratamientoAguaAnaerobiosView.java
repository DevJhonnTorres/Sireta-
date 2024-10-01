package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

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
public class TecnologiaTratamientoAguaAnaerobiosView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaAnaerobiosView.class);
	
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	private int activeTapIndex = 0;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	private InputText txtTotalRegistros;
	
	private Double calculoAreafinal;
	private InputText txtDistanciaLinderosParaArea;
	
	private InputText txtAlternativaStaId;
	private InputText txtAlturaDeExcavacionM;
	private InputText txtAlturaDelLechoM;
	private InputText txtAlturaTotalM;
	private InputText txtAlturaUtilM;
	private InputText txtAncho;
	private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
	private InputText txtApdcDbo5PercapitaKghabdia;
	private InputText txtApdcDqoPercapitaKghabdia;
	private InputText txtApdcEcoliPercapitaUfchabdia;
	private InputText txtApdcHuevosHelmintosPercapitaHuevosl;
	private InputText txtApdcNitrogenoTotalPercapitaKghabdia;
	private InputText txtApdcSstPercapitaKghabdia;
	private InputText txtApdcSulfatosPercapitaKghabdia;
	private InputText txtAreaDelFiltroM2;
	private InputText txtBordeLibre;
	private InputText txtCaudalMaximoDiario;
	private InputText txtCaudalMaximoDiarioFdm;
	private InputText txtCaudalMaximoHorario;
	private InputText txtCaudalMaximoHorarioFdm;
	private InputText txtCaudalMaximoM3d;
	private InputText txtCaudalMaximoMensual;
	private InputText txtCaudalMaximoMensualFdm;
	private InputText txtCaudalMedioLs;
	private InputText txtCaudalMedioM3d;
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
	private InputText txtChequeoTiempoDeRetencionH;
	private InputText txtCompania;
	private InputText txtConstante1;
	private InputText txtConstante2;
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
	private InputText txtDiametro;
	private InputText txtDiametroM;
	private InputText txtDiametroMfiltro;
	private InputText txtDqoAfluenteMgl;
	private InputText txtDqoEfluenteMgl;
	private InputText txtEficienciaDeRemocionDqo5;
	private InputText txtEspesorDeLosaInferiorM;
	private InputText txtEspesorDeLosaSuperiorM;
	private InputText txtEspesorDeMurosM;
	private InputText txtEstado;
	private InputText txtFalsoFondo;
	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputText txtLargo;
	private InputText txtNumeroDeUnidades;
	private InputText txtNumeroDeUnidades2;
	private InputText txtPorcenAdministracion;
	private InputText txtPorcenImprevistos;
	private InputText txtPorcenIvaSobreUtilidad;
	private InputText txtPorcenUtilidad;
	private InputText txtPorosidadDelLecho;
	private InputText txtRelacionLargoAncho;
	private InputText txtSeccionCircular;
	private InputText txtSeccionRectangular;
	private InputText txtSobrenadante;
	private InputText txtSubtotalCostoOcv;
	private InputText txtSubtotalCostoOcvAdministracion;
	private InputText txtSubtotalCostoOcvImprevistos;
	private InputText txtSubtotalCostoOcvIvaEquipos;
	private InputText txtSubtotalCostoOcvIvaSobreUtilidad;
	private InputText txtSubtotalCostoOcvUtilidad;
	private InputText txtSubtotalRecursos;
	private InputText txtTiempoDeRetencionH;
	private SelectOneMenu txtTipoTecnologia;
	private InputText txtTotalCostoOcvPrimerAnio;
	private InputText txtTotalCostoOcvPrimerProyectado;
	private InputText txtUsruAlturaTotalM;
	private InputText txtUsruAlturaUtilM;
	private InputText txtUsruDistanciaALinderosM;
	private InputText txtUsruEspesorDeLosaM;
	private InputText txtUsruEspesorDeMurosM;
	private InputText txtUsruL1M;
	private InputText txtUsruProfundidadDeExcavacionM;
	private InputText txtUsuarioDigitacion;
	private InputText txtVolumenDeMaterialRequerido;
	private InputText txtVolumenDeVaciosDeCadaFiltroM3;
	private InputText txtVolumenRequeridoDeMedioFiltranteM3;
	private InputText txtTecnologiaTratamientoAguaId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<TecnologiaTratamientoAguaAnaerobiosDTO> data;
	private TecnologiaTratamientoAguaAnaerobiosDTO selectedTecnologiaTratamientoAguaAnaerobios;
	private TecnologiaTratamientoAguaAnaerobios entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public TecnologiaTratamientoAguaAnaerobiosView() {
		super();
	}

	public void rowEventListener(RowEditEvent e) {
		try {
			TecnologiaTratamientoAguaAnaerobiosDTO tecnologiaTratamientoAguaAnaerobiosDTO = (TecnologiaTratamientoAguaAnaerobiosDTO) e
					.getObject();

			if (txtAlternativaStaId == null) {
				txtAlternativaStaId = new InputText();
			}

			txtAlternativaStaId.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAlternativaStaId());

			if (txtAlturaDeExcavacionM == null) {
				txtAlturaDeExcavacionM = new InputText();
			}

			txtAlturaDeExcavacionM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAlturaDeExcavacionM());

			if (txtAlturaDelLechoM == null) {
				txtAlturaDelLechoM = new InputText();
			}

			txtAlturaDelLechoM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAlturaDelLechoM());

			if (txtAlturaTotalM == null) {
				txtAlturaTotalM = new InputText();
			}

			txtAlturaTotalM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAlturaTotalM());

			if (txtAlturaUtilM == null) {
				txtAlturaUtilM = new InputText();
			}

			txtAlturaUtilM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAlturaUtilM());

			if (txtAncho == null) {
				txtAncho = new InputText();
			}

			txtAncho.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAncho());

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcColiformesFecalesPercapitaUfchabdia());

			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}

			txtApdcDbo5PercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcDbo5PercapitaKghabdia());

			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}

			txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcDqoPercapitaKghabdia());

			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}

			txtApdcEcoliPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcEcoliPercapitaUfchabdia());

			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}

			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcHuevosHelmintosPercapitaHuevosl());

			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcNitrogenoTotalPercapitaKghabdia());

			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}

			txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcSstPercapitaKghabdia());

			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}

			txtApdcSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getApdcSulfatosPercapitaKghabdia());

			if (txtAreaDelFiltroM2 == null) {
				txtAreaDelFiltroM2 = new InputText();
			}

			txtAreaDelFiltroM2.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getAreaDelFiltroM2());

			if (txtBordeLibre == null) {
				txtBordeLibre = new InputText();
			}

			txtBordeLibre.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getBordeLibre());

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoDiarioFdm == null) {
				txtCaudalMaximoDiarioFdm = new InputText();
			}

			txtCaudalMaximoDiarioFdm.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoDiarioFdm());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoHorarioFdm == null) {
				txtCaudalMaximoHorarioFdm = new InputText();
			}

			txtCaudalMaximoHorarioFdm.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoHorarioFdm());

			if (txtCaudalMaximoM3d == null) {
				txtCaudalMaximoM3d = new InputText();
			}

			txtCaudalMaximoM3d.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoM3d());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoMensual());

			if (txtCaudalMaximoMensualFdm == null) {
				txtCaudalMaximoMensualFdm = new InputText();
			}

			txtCaudalMaximoMensualFdm.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMaximoMensualFdm());

			if (txtCaudalMedioLs == null) {
				txtCaudalMedioLs = new InputText();
			}

			txtCaudalMedioLs.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMedioLs());

			if (txtCaudalMedioM3d == null) {
				txtCaudalMedioM3d = new InputText();
			}

			txtCaudalMedioM3d.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCaudalMedioM3d());

			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}

			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCcddDbo5AfluenteKgdia());

			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}

			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCcddDqoAfluenteKgdia());

			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}

			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCcddSstAfluenteKgdia());

			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}

			txtCcddTaTemperaturaAmbienteoc
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCcddTaTemperaturaAmbienteoc());

			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}

			txtCcddTitemperaturaAfluenteoc
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCcddTitemperaturaAfluenteoc());

			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}

			txtCdaColiformesFecalesUfc100ml
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaColiformesFecalesUfc100ml());

			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}

			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaDbomgl());

			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}

			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaDqomlg());

			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}

			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaEcoliUfc100Ml());

			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaHuevosDeHelmintosHuevoslitro());

			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}

			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaNitrogenoTotalmgl());

			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}

			txtCdaPh.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaPh());

			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}

			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaSstmgl());

			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}

			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaSulfatosmgl());

			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}

			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCdaTemperatura());

			if (txtChequeoTiempoDeRetencionH == null) {
				txtChequeoTiempoDeRetencionH = new InputText();
			}

			txtChequeoTiempoDeRetencionH
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getChequeoTiempoDeRetencionH());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getCompania());

			if (txtConstante1 == null) {
				txtConstante1 = new InputText();
			}

			txtConstante1.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getConstante1());

			if (txtConstante2 == null) {
				txtConstante2 = new InputText();
			}

			txtConstante2.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getConstante2());

			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}

			txtDdAniocenso.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdAniocenso());

			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}

			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdAreaComercial());

			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}

			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdAreaIndustrial());

			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}

			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdAreaInfiltracionHas());

			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}

			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdAreaInstitucionales());

			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}

			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalDeAguasResidualesComerciales());

			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}

			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalDeAguasResidualesDomesticas());

			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}

			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalDeAguasResidualesIndustriales());

			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalDeAguasResidualesInstitucionales());

			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}

			txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalDeInfiltracionLs());

			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}

			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCaudalTotalDeAguasResiduales());

			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}

			txtDdCenso2018.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCenso2018());

			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}

			txtDdCoberturaDeAlcantarillado
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdCoberturaDeAlcantarillado());

			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}

			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdDotacionNeta());

			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}

			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdFactorDeRetorno());

			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					tecnologiaTratamientoAguaAnaerobiosDTO.getDdFactorProduccionDeAguasResidualesComerciales());

			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					tecnologiaTratamientoAguaAnaerobiosDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					tecnologiaTratamientoAguaAnaerobiosDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}

			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdInfiltracionLshas());

			if (txtDdMunicipio == null) {
				txtDdMunicipio = new SelectOneMenu();
			}

			txtDdMunicipio.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdMunicipio());

			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}

			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdNumeroDeHabitantesPorVivienda());

			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}

			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdNumeroDeUsuarios());

			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}

			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdPeriodoDeDisenio());

			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}

			txtDdPlanta.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdPlanta());

			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}

			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdPoblacionActual());

			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}

			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdPoblacionEsperada());

			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}

			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdQmedioLs());

			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}

			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdTasaGeometrica());

			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}

			txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcCaudalDeCadaReactor());

			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}

			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcCaudalDeDiseniols());

			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}

			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcCaudalMaximols());

			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}

			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcCaudalMediols());

			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}

			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcDboMgl());

			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}

			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcDqoMgl());

			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}

			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcNumeroDeUnidades());

			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}

			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDdcSstMgl());

			if (txtDiametro == null) {
				txtDiametro = new InputText();
			}

			txtDiametro.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDiametro());

			if (txtDiametroM == null) {
				txtDiametroM = new InputText();
			}

			txtDiametroM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDiametroM());

			if (txtDiametroMfiltro == null) {
				txtDiametroMfiltro = new InputText();
			}

			txtDiametroMfiltro.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDiametroMfiltro());

			if (txtDqoAfluenteMgl == null) {
				txtDqoAfluenteMgl = new InputText();
			}

			txtDqoAfluenteMgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDqoAfluenteMgl());

			if (txtDqoEfluenteMgl == null) {
				txtDqoEfluenteMgl = new InputText();
			}

			txtDqoEfluenteMgl.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getDqoEfluenteMgl());

			if (txtEficienciaDeRemocionDqo5 == null) {
				txtEficienciaDeRemocionDqo5 = new InputText();
			}

			txtEficienciaDeRemocionDqo5.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getEficienciaDeRemocionDqo5());

			if (txtEspesorDeLosaInferiorM == null) {
				txtEspesorDeLosaInferiorM = new InputText();
			}

			txtEspesorDeLosaInferiorM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getEspesorDeLosaInferiorM());

			if (txtEspesorDeLosaSuperiorM == null) {
				txtEspesorDeLosaSuperiorM = new InputText();
			}

			txtEspesorDeLosaSuperiorM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getEspesorDeLosaSuperiorM());

			if (txtEspesorDeMurosM == null) {
				txtEspesorDeMurosM = new InputText();
			}

			txtEspesorDeMurosM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getEspesorDeMurosM());

			if (txtEstado == null) {
				txtEstado = new InputText();
			}

			txtEstado.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getEstado());

			if (txtFalsoFondo == null) {
				txtFalsoFondo = new InputText();
			}

			txtFalsoFondo.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFalsoFondo());

			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFmmCalcu());

			if (txtLargo == null) {
				txtLargo = new InputText();
			}

			txtLargo.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getLargo());

			if (txtNumeroDeUnidades == null) {
				txtNumeroDeUnidades = new InputText();
			}

			txtNumeroDeUnidades.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getNumeroDeUnidades());

			if (txtNumeroDeUnidades2 == null) {
				txtNumeroDeUnidades2 = new InputText();
			}

			txtNumeroDeUnidades2.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getNumeroDeUnidades2());

			if (txtPorcenAdministracion == null) {
				txtPorcenAdministracion = new InputText();
			}

			txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getPorcenAdministracion());

			if (txtPorcenImprevistos == null) {
				txtPorcenImprevistos = new InputText();
			}

			txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getPorcenImprevistos());

			if (txtPorcenIvaSobreUtilidad == null) {
				txtPorcenIvaSobreUtilidad = new InputText();
			}

			txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getPorcenIvaSobreUtilidad());

			if (txtPorcenUtilidad == null) {
				txtPorcenUtilidad = new InputText();
			}

			txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getPorcenUtilidad());

			if (txtPorosidadDelLecho == null) {
				txtPorosidadDelLecho = new InputText();
			}

			txtPorosidadDelLecho.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getPorosidadDelLecho());

			if (txtRelacionLargoAncho == null) {
				txtRelacionLargoAncho = new InputText();
			}

			txtRelacionLargoAncho.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getRelacionLargoAncho());

			if (txtSeccionCircular == null) {
				txtSeccionCircular = new InputText();
			}

			txtSeccionCircular.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSeccionCircular());

			if (txtSeccionRectangular == null) {
				txtSeccionRectangular = new InputText();
			}

			txtSeccionRectangular.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSeccionRectangular());

			if (txtSobrenadante == null) {
				txtSobrenadante = new InputText();
			}

			txtSobrenadante.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSobrenadante());

			if (txtSubtotalCostoOcv == null) {
				txtSubtotalCostoOcv = new InputText();
			}

			txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcv());

			if (txtSubtotalCostoOcvAdministracion == null) {
				txtSubtotalCostoOcvAdministracion = new InputText();
			}

			txtSubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcvAdministracion());

			if (txtSubtotalCostoOcvImprevistos == null) {
				txtSubtotalCostoOcvImprevistos = new InputText();
			}

			txtSubtotalCostoOcvImprevistos
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcvImprevistos());

			if (txtSubtotalCostoOcvIvaEquipos == null) {
				txtSubtotalCostoOcvIvaEquipos = new InputText();
			}

			txtSubtotalCostoOcvIvaEquipos
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcvIvaEquipos());

			if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
				txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
			}

			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcvIvaSobreUtilidad());

			if (txtSubtotalCostoOcvUtilidad == null) {
				txtSubtotalCostoOcvUtilidad = new InputText();
			}

			txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalCostoOcvUtilidad());

			if (txtSubtotalRecursos == null) {
				txtSubtotalRecursos = new InputText();
			}

			txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getSubtotalRecursos());

			if (txtTiempoDeRetencionH == null) {
				txtTiempoDeRetencionH = new InputText();
			}

			txtTiempoDeRetencionH.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getTiempoDeRetencionH());

			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}

			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getTipoTecnologia());

			if (txtTotalCostoOcvPrimerAnio == null) {
				txtTotalCostoOcvPrimerAnio = new InputText();
			}

			txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getTotalCostoOcvPrimerAnio());

			if (txtTotalCostoOcvPrimerProyectado == null) {
				txtTotalCostoOcvPrimerProyectado = new InputText();
			}

			txtTotalCostoOcvPrimerProyectado
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getTotalCostoOcvPrimerProyectado());

			if (txtUsruAlturaTotalM == null) {
				txtUsruAlturaTotalM = new InputText();
			}

			txtUsruAlturaTotalM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruAlturaTotalM());

			if (txtUsruAlturaUtilM == null) {
				txtUsruAlturaUtilM = new InputText();
			}

			txtUsruAlturaUtilM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruAlturaUtilM());

			if (txtUsruDistanciaALinderosM == null) {
				txtUsruDistanciaALinderosM = new InputText();
			}

			txtUsruDistanciaALinderosM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruDistanciaALinderosM());

			if (txtUsruEspesorDeLosaM == null) {
				txtUsruEspesorDeLosaM = new InputText();
			}

			txtUsruEspesorDeLosaM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruEspesorDeLosaM());

			if (txtUsruEspesorDeMurosM == null) {
				txtUsruEspesorDeMurosM = new InputText();
			}

			txtUsruEspesorDeMurosM.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruEspesorDeMurosM());

			if (txtUsruL1M == null) {
				txtUsruL1M = new InputText();
			}

			txtUsruL1M.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruL1M());

			if (txtUsruProfundidadDeExcavacionM == null) {
				txtUsruProfundidadDeExcavacionM = new InputText();
			}

			txtUsruProfundidadDeExcavacionM
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsruProfundidadDeExcavacionM());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getUsuarioDigitacion());

			if (txtVolumenDeMaterialRequerido == null) {
				txtVolumenDeMaterialRequerido = new InputText();
			}

			txtVolumenDeMaterialRequerido
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getVolumenDeMaterialRequerido());

			if (txtVolumenDeVaciosDeCadaFiltroM3 == null) {
				txtVolumenDeVaciosDeCadaFiltroM3 = new InputText();
			}

			txtVolumenDeVaciosDeCadaFiltroM3
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getVolumenDeVaciosDeCadaFiltroM3());

			if (txtVolumenRequeridoDeMedioFiltranteM3 == null) {
				txtVolumenRequeridoDeMedioFiltranteM3 = new InputText();
			}

			txtVolumenRequeridoDeMedioFiltranteM3
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getVolumenRequeridoDeMedioFiltranteM3());

			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}

			txtTecnologiaTratamientoAguaId
					.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getTecnologiaTratamientoAguaId());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(tecnologiaTratamientoAguaAnaerobiosDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAguaAnaerobios = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedTecnologiaTratamientoAguaAnaerobios = null;
		
		activeTapIndex = 0;
		
		if (dataDetalle != null) {
			dataDetalle = null;
		}

		if (txtAlternativaStaId != null) {
			txtAlternativaStaId.setValue(null);
			txtAlternativaStaId.setDisabled(true);
		}

		if (txtAlturaDeExcavacionM != null) {
			txtAlturaDeExcavacionM.setValue(null);
			txtAlturaDeExcavacionM.setDisabled(false);
		}

		if (txtAlturaDelLechoM != null) {
			txtAlturaDelLechoM.setValue(null);
			txtAlturaDelLechoM.setDisabled(false);
		}

		if (txtAlturaTotalM != null) {
			txtAlturaTotalM.setValue(null);
			txtAlturaTotalM.setDisabled(true);
		}

		if (txtAlturaUtilM != null) {
			txtAlturaUtilM.setValue(null);
			txtAlturaUtilM.setDisabled(true);
		}

		if (txtAncho != null) {
			txtAncho.setValue(null);
			txtAncho.setDisabled(true);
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

		if (txtAreaDelFiltroM2 != null) {
			txtAreaDelFiltroM2.setValue(null);
			txtAreaDelFiltroM2.setDisabled(true);
		}

		if (txtBordeLibre != null) {
			txtBordeLibre.setValue(null);
			txtBordeLibre.setDisabled(false);
		}

		if (txtCaudalMaximoDiario != null) {
			txtCaudalMaximoDiario.setValue(null);
			txtCaudalMaximoDiario.setDisabled(true);
		}

		if (txtCaudalMaximoDiarioFdm != null) {
			txtCaudalMaximoDiarioFdm.setValue(null);
			txtCaudalMaximoDiarioFdm.setDisabled(true);
		}

		if (txtCaudalMaximoHorario != null) {
			txtCaudalMaximoHorario.setValue(null);
			txtCaudalMaximoHorario.setDisabled(true);
		}

		if (txtCaudalMaximoHorarioFdm != null) {
			txtCaudalMaximoHorarioFdm.setValue(null);
			txtCaudalMaximoHorarioFdm.setDisabled(true);
		}

		if (txtCaudalMaximoM3d != null) {
			txtCaudalMaximoM3d.setValue(null);
			txtCaudalMaximoM3d.setDisabled(true);
		}

		if (txtCaudalMaximoMensual != null) {
			txtCaudalMaximoMensual.setValue(null);
			txtCaudalMaximoMensual.setDisabled(true);
		}

		if (txtCaudalMaximoMensualFdm != null) {
			txtCaudalMaximoMensualFdm.setValue(null);
			txtCaudalMaximoMensualFdm.setDisabled(true);
		}

		if (txtCaudalMedioLs != null) {
			txtCaudalMedioLs.setValue(null);
			txtCaudalMedioLs.setDisabled(true);
		}

		if (txtCaudalMedioM3d != null) {
			txtCaudalMedioM3d.setValue(null);
			txtCaudalMedioM3d.setDisabled(true);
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

		if (txtChequeoTiempoDeRetencionH != null) {
			txtChequeoTiempoDeRetencionH.setValue(null);
			txtChequeoTiempoDeRetencionH.setDisabled(true);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(true);
		}

		if (txtConstante1 != null) {
			txtConstante1.setValue(null);
			txtConstante1.setDisabled(false);
		}

		if (txtConstante2 != null) {
			txtConstante2.setValue(null);
			txtConstante2.setDisabled(false);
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

		if (txtDiametro != null) {
			txtDiametro.setValue(null);
			txtDiametro.setDisabled(true);
		}

		if (txtDiametroM != null) {
			txtDiametroM.setValue(null);
			txtDiametroM.setDisabled(true);
		}

		if (txtDiametroMfiltro != null) {
			txtDiametroMfiltro.setValue(null);
			txtDiametroMfiltro.setDisabled(true);
		}

		if (txtDqoAfluenteMgl != null) {
			txtDqoAfluenteMgl.setValue(null);
			txtDqoAfluenteMgl.setDisabled(true);
		}

		if (txtDqoEfluenteMgl != null) {
			txtDqoEfluenteMgl.setValue(null);
			txtDqoEfluenteMgl.setDisabled(false);
		}

		if (txtEficienciaDeRemocionDqo5 != null) {
			txtEficienciaDeRemocionDqo5.setValue(null);
			txtEficienciaDeRemocionDqo5.setDisabled(true);
		}

		if (txtEspesorDeLosaInferiorM != null) {
			txtEspesorDeLosaInferiorM.setValue(null);
			txtEspesorDeLosaInferiorM.setDisabled(false);
		}

		if (txtEspesorDeLosaSuperiorM != null) {
			txtEspesorDeLosaSuperiorM.setValue(null);
			txtEspesorDeLosaSuperiorM.setDisabled(false);
		}

		if (txtEspesorDeMurosM != null) {
			txtEspesorDeMurosM.setValue(null);
			txtEspesorDeMurosM.setDisabled(false);
		}

		if (txtEstado != null) {
			txtEstado.setValue(null);
			txtEstado.setDisabled(true);
		}

		if (txtFalsoFondo != null) {
			txtFalsoFondo.setValue(null);
			txtFalsoFondo.setDisabled(false);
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

		if (txtLargo != null) {
			txtLargo.setValue(null);
			txtLargo.setDisabled(true);
		}

		if (txtNumeroDeUnidades != null) {
			txtNumeroDeUnidades.setValue(null);
			txtNumeroDeUnidades.setDisabled(true);
		}

		if (txtNumeroDeUnidades2 != null) {
			txtNumeroDeUnidades2.setValue(null);
			txtNumeroDeUnidades2.setDisabled(true);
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

		if (txtPorosidadDelLecho != null) {
			txtPorosidadDelLecho.setValue(null);
			txtPorosidadDelLecho.setDisabled(false);
		}

		if (txtRelacionLargoAncho != null) {
			txtRelacionLargoAncho.setValue(null);
			txtRelacionLargoAncho.setDisabled(false);
		}

		if (txtSeccionCircular != null) {
			txtSeccionCircular.setValue(null);
			txtSeccionCircular.setDisabled(true);
		}

		if (txtSeccionRectangular != null) {
			txtSeccionRectangular.setValue(null);
			txtSeccionRectangular.setDisabled(true);
		}

		if (txtSobrenadante != null) {
			txtSobrenadante.setValue(null);
			txtSobrenadante.setDisabled(false);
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

		if (txtTiempoDeRetencionH != null) {
			txtTiempoDeRetencionH.setValue(null);
			txtTiempoDeRetencionH.setDisabled(true);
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

		if (txtUsruAlturaTotalM != null) {
			txtUsruAlturaTotalM.setValue(null);
			txtUsruAlturaTotalM.setDisabled(true);
		}

		if (txtUsruAlturaUtilM != null) {
			txtUsruAlturaUtilM.setValue(null);
			txtUsruAlturaUtilM.setDisabled(true);
		}

		if (txtUsruDistanciaALinderosM != null) {
			txtUsruDistanciaALinderosM.setValue(null);
			txtUsruDistanciaALinderosM.setDisabled(true);
		}

		if (txtUsruEspesorDeLosaM != null) {
			txtUsruEspesorDeLosaM.setValue(null);
			txtUsruEspesorDeLosaM.setDisabled(true);
		}

		if (txtUsruEspesorDeMurosM != null) {
			txtUsruEspesorDeMurosM.setValue(null);
			txtUsruEspesorDeMurosM.setDisabled(true);
		}

		if (txtUsruL1M != null) {
			txtUsruL1M.setValue(null);
			txtUsruL1M.setDisabled(true);
		}

		if (txtUsruProfundidadDeExcavacionM != null) {
			txtUsruProfundidadDeExcavacionM.setValue(null);
			txtUsruProfundidadDeExcavacionM.setDisabled(true);
		}

		if (txtUsuarioDigitacion != null) {
			txtUsuarioDigitacion.setValue(null);
			txtUsuarioDigitacion.setDisabled(true);
		}

		if (txtVolumenDeMaterialRequerido != null) {
			txtVolumenDeMaterialRequerido.setValue(null);
			txtVolumenDeMaterialRequerido.setDisabled(true);
		}

		if (txtVolumenDeVaciosDeCadaFiltroM3 != null) {
			txtVolumenDeVaciosDeCadaFiltroM3.setValue(null);
			txtVolumenDeVaciosDeCadaFiltroM3.setDisabled(true);
		}

		if (txtVolumenRequeridoDeMedioFiltranteM3 != null) {
			txtVolumenRequeridoDeMedioFiltranteM3.setValue(null);
			txtVolumenRequeridoDeMedioFiltranteM3.setDisabled(true);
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
					? businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
			txtAlternativaStaId.setDisabled(false);
			txtAlturaDeExcavacionM.setDisabled(false);
			txtAlturaDelLechoM.setDisabled(false);
			txtAlturaTotalM.setDisabled(false);
			txtAlturaUtilM.setDisabled(false);
			txtAncho.setDisabled(false);
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
			txtAreaDelFiltroM2.setDisabled(false);
			txtBordeLibre.setDisabled(false);
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoDiarioFdm.setDisabled(false);
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoHorarioFdm.setDisabled(false);
			txtCaudalMaximoM3d.setDisabled(false);
			txtCaudalMaximoMensual.setDisabled(false);
			txtCaudalMaximoMensualFdm.setDisabled(false);
			txtCaudalMedioLs.setDisabled(false);
			txtCaudalMedioM3d.setDisabled(false);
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
			txtChequeoTiempoDeRetencionH.setDisabled(false);
			txtCompania.setDisabled(false);
			txtConstante1.setDisabled(false);
			txtConstante2.setDisabled(false);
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
			txtDiametro.setDisabled(false);
			txtDiametroM.setDisabled(false);
			txtDiametroMfiltro.setDisabled(false);
			txtDqoAfluenteMgl.setDisabled(false);
			txtDqoEfluenteMgl.setDisabled(false);
			txtEficienciaDeRemocionDqo5.setDisabled(false);
			txtEspesorDeLosaInferiorM.setDisabled(false);
			txtEspesorDeLosaSuperiorM.setDisabled(false);
			txtEspesorDeMurosM.setDisabled(false);
			txtEstado.setDisabled(false);
			txtFalsoFondo.setDisabled(false);
			txtFmd.setDisabled(false);
			txtFmdCalcu.setDisabled(false);
			txtFmh.setDisabled(false);
			txtFmhCalcu.setDisabled(false);
			txtFmm.setDisabled(false);
			txtFmmCalcu.setDisabled(false);
			txtLargo.setDisabled(false);
			txtNumeroDeUnidades.setDisabled(false);
			txtNumeroDeUnidades2.setDisabled(false);
			txtPorcenAdministracion.setDisabled(false);
			txtPorcenImprevistos.setDisabled(false);
			txtPorcenIvaSobreUtilidad.setDisabled(false);
			txtPorcenUtilidad.setDisabled(false);
			txtPorosidadDelLecho.setDisabled(false);
			txtRelacionLargoAncho.setDisabled(false);
			txtSeccionCircular.setDisabled(false);
			txtSeccionRectangular.setDisabled(false);
			txtSobrenadante.setDisabled(false);
			txtSubtotalCostoOcv.setDisabled(false);
			txtSubtotalCostoOcvAdministracion.setDisabled(false);
			txtSubtotalCostoOcvImprevistos.setDisabled(false);
			txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
			txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
			txtSubtotalCostoOcvUtilidad.setDisabled(false);
			txtSubtotalRecursos.setDisabled(false);
			txtTiempoDeRetencionH.setDisabled(false);
			txtTipoTecnologia.setDisabled(false);
			txtTotalCostoOcvPrimerAnio.setDisabled(false);
			txtTotalCostoOcvPrimerProyectado.setDisabled(false);
			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM.setDisabled(false);
			txtUsuarioDigitacion.setDisabled(false);
			txtVolumenDeMaterialRequerido.setDisabled(false);
			txtVolumenDeVaciosDeCadaFiltroM3.setDisabled(false);
			txtVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setDisabled(false);
			txtTecnologiaTratamientoAguaId.setDisabled(false);
			btnSave.setDisabled(false);
		} else {
			txtAlternativaStaId.setValue(entity.getAlternativaStaId());
			txtAlternativaStaId.setDisabled(false);
			txtAlturaDeExcavacionM.setValue(entity.getAlturaDeExcavacionM());
			txtAlturaDeExcavacionM.setDisabled(false);
			txtAlturaDelLechoM.setValue(entity.getAlturaDelLechoM());
			txtAlturaDelLechoM.setDisabled(false);
			txtAlturaTotalM.setValue(entity.getAlturaTotalM());
			txtAlturaTotalM.setDisabled(false);
			txtAlturaUtilM.setValue(entity.getAlturaUtilM());
			txtAlturaUtilM.setDisabled(false);
			txtAncho.setValue(entity.getAncho());
			txtAncho.setDisabled(false);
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
			txtAreaDelFiltroM2.setValue(entity.getAreaDelFiltroM2());
			txtAreaDelFiltroM2.setDisabled(false);
			txtBordeLibre.setValue(entity.getBordeLibre());
			txtBordeLibre.setDisabled(false);
			txtCaudalMaximoDiario.setValue(entity.getCaudalMaximoDiario());
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoDiarioFdm.setValue(entity.getCaudalMaximoDiarioFdm());
			txtCaudalMaximoDiarioFdm.setDisabled(false);
			txtCaudalMaximoHorario.setValue(entity.getCaudalMaximoHorario());
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoHorarioFdm.setValue(entity.getCaudalMaximoHorarioFdm());
			txtCaudalMaximoHorarioFdm.setDisabled(false);
			txtCaudalMaximoM3d.setValue(entity.getCaudalMaximoM3d());
			txtCaudalMaximoM3d.setDisabled(false);
			txtCaudalMaximoMensual.setValue(entity.getCaudalMaximoMensual());
			txtCaudalMaximoMensual.setDisabled(false);
			txtCaudalMaximoMensualFdm.setValue(entity.getCaudalMaximoMensualFdm());
			txtCaudalMaximoMensualFdm.setDisabled(false);
			txtCaudalMedioLs.setValue(entity.getCaudalMedioLs());
			txtCaudalMedioLs.setDisabled(false);
			txtCaudalMedioM3d.setValue(entity.getCaudalMedioM3d());
			txtCaudalMedioM3d.setDisabled(false);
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
			txtChequeoTiempoDeRetencionH.setValue(entity.getChequeoTiempoDeRetencionH());
			txtChequeoTiempoDeRetencionH.setDisabled(false);
			txtCompania.setValue(entity.getCompania());
			txtCompania.setDisabled(false);
			txtConstante1.setValue(entity.getConstante1());
			txtConstante1.setDisabled(false);
			txtConstante2.setValue(entity.getConstante2());
			txtConstante2.setDisabled(false);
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
			txtDiametro.setValue(entity.getDiametro());
			txtDiametro.setDisabled(false);
			txtDiametroM.setValue(entity.getDiametroM());
			txtDiametroM.setDisabled(false);
			txtDiametroMfiltro.setValue(entity.getDiametroMfiltro());
			txtDiametroMfiltro.setDisabled(false);
			txtDqoAfluenteMgl.setValue(entity.getDqoAfluenteMgl());
			txtDqoAfluenteMgl.setDisabled(false);
			txtDqoEfluenteMgl.setValue(entity.getDqoEfluenteMgl());
			txtDqoEfluenteMgl.setDisabled(false);
			txtEficienciaDeRemocionDqo5.setValue(entity.getEficienciaDeRemocionDqo5());
			txtEficienciaDeRemocionDqo5.setDisabled(false);
			txtEspesorDeLosaInferiorM.setValue(entity.getEspesorDeLosaInferiorM());
			txtEspesorDeLosaInferiorM.setDisabled(false);
			txtEspesorDeLosaSuperiorM.setValue(entity.getEspesorDeLosaSuperiorM());
			txtEspesorDeLosaSuperiorM.setDisabled(false);
			txtEspesorDeMurosM.setValue(entity.getEspesorDeMurosM());
			txtEspesorDeMurosM.setDisabled(false);
			txtEstado.setValue(entity.getEstado());
			txtEstado.setDisabled(false);
			txtFalsoFondo.setValue(entity.getFalsoFondo());
			txtFalsoFondo.setDisabled(false);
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
			txtLargo.setValue(entity.getLargo());
			txtLargo.setDisabled(false);
			txtNumeroDeUnidades.setValue(entity.getNumeroDeUnidades());
			txtNumeroDeUnidades.setDisabled(false);
			txtNumeroDeUnidades2.setValue(entity.getNumeroDeUnidades2());
			txtNumeroDeUnidades2.setDisabled(false);
			txtPorcenAdministracion.setValue(entity.getPorcenAdministracion());
			txtPorcenAdministracion.setDisabled(false);
			txtPorcenImprevistos.setValue(entity.getPorcenImprevistos());
			txtPorcenImprevistos.setDisabled(false);
			txtPorcenIvaSobreUtilidad.setValue(entity.getPorcenIvaSobreUtilidad());
			txtPorcenIvaSobreUtilidad.setDisabled(false);
			txtPorcenUtilidad.setValue(entity.getPorcenUtilidad());
			txtPorcenUtilidad.setDisabled(false);
			txtPorosidadDelLecho.setValue(entity.getPorosidadDelLecho());
			txtPorosidadDelLecho.setDisabled(false);
			txtRelacionLargoAncho.setValue(entity.getRelacionLargoAncho());
			txtRelacionLargoAncho.setDisabled(false);
			txtSeccionCircular.setValue(entity.getSeccionCircular());
			txtSeccionCircular.setDisabled(false);
			txtSeccionRectangular.setValue(entity.getSeccionRectangular());
			txtSeccionRectangular.setDisabled(false);
			txtSobrenadante.setValue(entity.getSobrenadante());
			txtSobrenadante.setDisabled(false);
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
			txtTiempoDeRetencionH.setValue(entity.getTiempoDeRetencionH());
			txtTiempoDeRetencionH.setDisabled(false);
			txtTipoTecnologia.setValue(entity.getTipoTecnologia());
			txtTipoTecnologia.setDisabled(false);
			txtTotalCostoOcvPrimerAnio.setValue(entity.getTotalCostoOcvPrimerAnio());
			txtTotalCostoOcvPrimerAnio.setDisabled(false);
			txtTotalCostoOcvPrimerProyectado.setValue(entity.getTotalCostoOcvPrimerProyectado());
			txtTotalCostoOcvPrimerProyectado.setDisabled(false);
			txtUsruAlturaTotalM.setValue(entity.getUsruAlturaTotalM());
			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setValue(entity.getUsruAlturaUtilM());
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM.setValue(entity.getUsruDistanciaALinderosM());
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setValue(entity.getUsruEspesorDeLosaM());
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setValue(entity.getUsruEspesorDeMurosM());
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setValue(entity.getUsruL1M());
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM.setValue(entity.getUsruProfundidadDeExcavacionM());
			txtUsruProfundidadDeExcavacionM.setDisabled(false);
			txtUsuarioDigitacion.setValue(entity.getUsuarioDigitacion());
			txtUsuarioDigitacion.setDisabled(false);
			txtVolumenDeMaterialRequerido.setValue(entity.getVolumenDeMaterialRequerido());
			txtVolumenDeMaterialRequerido.setDisabled(false);
			txtVolumenDeVaciosDeCadaFiltroM3.setValue(entity.getVolumenDeVaciosDeCadaFiltroM3());
			txtVolumenDeVaciosDeCadaFiltroM3.setDisabled(false);
			txtVolumenRequeridoDeMedioFiltranteM3.setValue(entity.getVolumenRequeridoDeMedioFiltranteM3());
			txtVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
			txtTecnologiaTratamientoAguaId.setValue(entity.getTecnologiaTratamientoAguaId());
			txtTecnologiaTratamientoAguaId.setDisabled(true);
			btnSave.setDisabled(false);

			if (btnDelete != null) {
				btnDelete.setDisabled(false);
			}
		}
	}

	public String action_edit(ActionEvent evt) {
		selectedTecnologiaTratamientoAguaAnaerobios = (TecnologiaTratamientoAguaAnaerobiosDTO) (evt.getComponent().getAttributes().get("selectedTecnologiaTratamientoAguaAnaerobios"));
		
		try {
		
		txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAlternativaStaId());
		txtAlternativaStaId.setDisabled(false);
		txtAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAlturaDeExcavacionM());
		txtAlturaDeExcavacionM.setDisabled(false);
		txtAlturaDelLechoM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAlturaDelLechoM());
		txtAlturaDelLechoM.setDisabled(false);
		txtAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAlturaTotalM());
		txtAlturaTotalM.setDisabled(false);
		txtAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAlturaUtilM());
		txtAlturaUtilM.setDisabled(false);
		txtAncho.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAncho());
		txtAncho.setDisabled(false);
		txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcColiformesFecalesPercapitaUfchabdia());
		txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
		txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcDbo5PercapitaKghabdia());
		txtApdcDbo5PercapitaKghabdia.setDisabled(false);
		txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcDqoPercapitaKghabdia());
		txtApdcDqoPercapitaKghabdia.setDisabled(false);
		txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcEcoliPercapitaUfchabdia());
		txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
		txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcHuevosHelmintosPercapitaHuevosl());
		txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
		txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcNitrogenoTotalPercapitaKghabdia());
		txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
		txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcSstPercapitaKghabdia());
		txtApdcSstPercapitaKghabdia.setDisabled(false);
		txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getApdcSulfatosPercapitaKghabdia());
		txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
		txtAreaDelFiltroM2.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getAreaDelFiltroM2());
		txtAreaDelFiltroM2.setDisabled(false);
		txtBordeLibre.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getBordeLibre());
		txtBordeLibre.setDisabled(false);
		txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoDiario());
		txtCaudalMaximoDiario.setDisabled(false);
		txtCaudalMaximoDiarioFdm.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoDiarioFdm());
		txtCaudalMaximoDiarioFdm.setDisabled(false);
		txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoHorario());
		txtCaudalMaximoHorario.setDisabled(false);
		txtCaudalMaximoHorarioFdm.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoHorarioFdm());
		txtCaudalMaximoHorarioFdm.setDisabled(false);
		txtCaudalMaximoM3d.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoM3d());
		txtCaudalMaximoM3d.setDisabled(false);
		txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoMensual());
		txtCaudalMaximoMensual.setDisabled(false);
		txtCaudalMaximoMensualFdm.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMaximoMensualFdm());
		txtCaudalMaximoMensualFdm.setDisabled(false);
		txtCaudalMedioLs.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMedioLs());
		txtCaudalMedioLs.setDisabled(false);
		txtCaudalMedioM3d.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCaudalMedioM3d());
		txtCaudalMedioM3d.setDisabled(false);
		txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCcddDbo5AfluenteKgdia());
		txtCcddDbo5AfluenteKgdia.setDisabled(false);
		txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCcddDqoAfluenteKgdia());
		txtCcddDqoAfluenteKgdia.setDisabled(false);
		txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCcddSstAfluenteKgdia());
		txtCcddSstAfluenteKgdia.setDisabled(false);
		txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCcddTaTemperaturaAmbienteoc());
		txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
		txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCcddTitemperaturaAfluenteoc());
		txtCcddTitemperaturaAfluenteoc.setDisabled(false);
		txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaColiformesFecalesUfc100ml());
		txtCdaColiformesFecalesUfc100ml.setDisabled(false);
		txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaDbomgl());
		txtCdaDbomgl.setDisabled(false);
		txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaDqomlg());
		txtCdaDqomlg.setDisabled(false);
		txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaEcoliUfc100Ml());
		txtCdaEcoliUfc100Ml.setDisabled(false);
		txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaHuevosDeHelmintosHuevoslitro());
		txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaNitrogenoTotalmgl());
		txtCdaNitrogenoTotalmgl.setDisabled(false);
		txtCdaPh.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaPh());
		txtCdaPh.setDisabled(false);
		txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaSstmgl());
		txtCdaSstmgl.setDisabled(false);
		txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaSulfatosmgl());
		txtCdaSulfatosmgl.setDisabled(false);
		txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCdaTemperatura());
		txtCdaTemperatura.setDisabled(false);
		txtChequeoTiempoDeRetencionH.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getChequeoTiempoDeRetencionH());
		txtChequeoTiempoDeRetencionH.setDisabled(false);
		txtCompania.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getCompania());
		txtCompania.setDisabled(false);
		txtConstante1.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getConstante1());
		txtConstante1.setDisabled(false);
		txtConstante2.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getConstante2());
		txtConstante2.setDisabled(false);
		txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdAniocenso());
		txtDdAniocenso.setDisabled(false);
		txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdAreaComercial());
		txtDdAreaComercial.setDisabled(false);
		txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdAreaIndustrial());
		txtDdAreaIndustrial.setDisabled(false);
		txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdAreaInfiltracionHas());
		txtDdAreaInfiltracionHas.setDisabled(false);
		txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdAreaInstitucionales());
		txtDdAreaInstitucionales.setDisabled(false);
		txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalDeAguasResidualesComerciales());
		txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
		txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalDeAguasResidualesDomesticas());
		txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
		txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalDeAguasResidualesIndustriales());
		txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
		txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalDeAguasResidualesInstitucionales());
		txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalDeInfiltracionLs());
		txtDdCaudalDeInfiltracionLs.setDisabled(false);
		txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCaudalTotalDeAguasResiduales());
		txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
		txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCenso2018());
		txtDdCenso2018.setDisabled(false);
		txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdCoberturaDeAlcantarillado());
		txtDdCoberturaDeAlcantarillado.setDisabled(false);
		txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdDotacionNeta());
		txtDdDotacionNeta.setDisabled(false);
		txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdFactorDeRetorno());
		txtDdFactorDeRetorno.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdFactorProduccionDeAguasResidualesComerciales());
		txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdFactorProduccionDeAguasResidualesIndustriales());
		txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdFactorProduccionDeAguasResidualesInstitucionales());
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdInfiltracionLshas());
		txtDdInfiltracionLshas.setDisabled(false);
		txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdMunicipio());
		txtDdMunicipio.setDisabled(false);
		txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdNumeroDeHabitantesPorVivienda());
		txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
		txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdNumeroDeUsuarios());
		txtDdNumeroDeUsuarios.setDisabled(false);
		txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdPeriodoDeDisenio());
		txtDdPeriodoDeDisenio.setDisabled(false);
		txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdPlanta());
		txtDdPlanta.setDisabled(false);
		txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdPoblacionActual());
		txtDdPoblacionActual.setDisabled(false);
		txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdPoblacionEsperada());
		txtDdPoblacionEsperada.setDisabled(false);
		txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdQmedioLs());
		txtDdQmedioLs.setDisabled(false);
		txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdTasaGeometrica());
		txtDdTasaGeometrica.setDisabled(false);
		txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcCaudalDeCadaReactor());
		txtDdcCaudalDeCadaReactor.setDisabled(false);
		txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcCaudalDeDiseniols());
		txtDdcCaudalDeDiseniols.setDisabled(false);
		txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcCaudalMaximols());
		txtDdcCaudalMaximols.setDisabled(false);
		txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcCaudalMediols());
		txtDdcCaudalMediols.setDisabled(false);
		txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcDboMgl());
		txtDdcDboMgl.setDisabled(false);
		txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcDqoMgl());
		txtDdcDqoMgl.setDisabled(false);
		txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcNumeroDeUnidades());
		txtDdcNumeroDeUnidades.setDisabled(false);
		txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDdcSstMgl());
		txtDdcSstMgl.setDisabled(false);
		txtDiametro.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDiametro());
		txtDiametro.setDisabled(false);
		txtDiametroM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDiametroM());
		txtDiametroM.setDisabled(false);
		txtDiametroMfiltro.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDiametroMfiltro());
		txtDiametroMfiltro.setDisabled(false);
		txtDqoAfluenteMgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDqoAfluenteMgl());
		txtDqoAfluenteMgl.setDisabled(false);
		txtDqoEfluenteMgl.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getDqoEfluenteMgl());
		txtDqoEfluenteMgl.setDisabled(false);
		txtEficienciaDeRemocionDqo5.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getEficienciaDeRemocionDqo5());
		txtEficienciaDeRemocionDqo5.setDisabled(false);
		txtEspesorDeLosaInferiorM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getEspesorDeLosaInferiorM());
		txtEspesorDeLosaInferiorM.setDisabled(false);
		txtEspesorDeLosaSuperiorM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getEspesorDeLosaSuperiorM());
		txtEspesorDeLosaSuperiorM.setDisabled(false);
		txtEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getEspesorDeMurosM());
		txtEspesorDeMurosM.setDisabled(false);
		txtEstado.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getEstado());
		txtEstado.setDisabled(false);
		txtFalsoFondo.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFalsoFondo());
		txtFalsoFondo.setDisabled(false);
		txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFechaCreacion());
		txtFechaCreacion.setDisabled(false);
		txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFechaModificacion());
		txtFechaModificacion.setDisabled(false);
		txtFmd.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmd());
		txtFmd.setDisabled(false);
		txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmdCalcu());
		txtFmdCalcu.setDisabled(false);
		txtFmh.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmh());
		txtFmh.setDisabled(false);
		txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmhCalcu());
		txtFmhCalcu.setDisabled(false);
		txtFmm.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmm());
		txtFmm.setDisabled(false);
		txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getFmmCalcu());
		txtFmmCalcu.setDisabled(false);
		txtLargo.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getLargo());
		txtLargo.setDisabled(false);
		txtNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getNumeroDeUnidades());
		txtNumeroDeUnidades.setDisabled(false);
		txtNumeroDeUnidades2.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getNumeroDeUnidades2());
		txtNumeroDeUnidades2.setDisabled(false);
		txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getPorcenAdministracion());
		txtPorcenAdministracion.setDisabled(false);
		txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getPorcenImprevistos());
		txtPorcenImprevistos.setDisabled(false);
		txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getPorcenIvaSobreUtilidad());
		txtPorcenIvaSobreUtilidad.setDisabled(false);
		txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getPorcenUtilidad());
		txtPorcenUtilidad.setDisabled(false);
		txtPorosidadDelLecho.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getPorosidadDelLecho());
		txtPorosidadDelLecho.setDisabled(false);
		txtRelacionLargoAncho.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getRelacionLargoAncho());
		txtRelacionLargoAncho.setDisabled(false);
		txtSeccionCircular.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSeccionCircular());
		txtSeccionCircular.setDisabled(false);
		txtSeccionRectangular.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSeccionRectangular());
		txtSeccionRectangular.setDisabled(false);
		txtSobrenadante.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSobrenadante());
		txtSobrenadante.setDisabled(false);
		txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcv());
		txtSubtotalCostoOcv.setDisabled(false);
		txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcvAdministracion());
		txtSubtotalCostoOcvAdministracion.setDisabled(false);
		txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcvImprevistos());
		txtSubtotalCostoOcvImprevistos.setDisabled(false);
		txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcvIvaEquipos());
		txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
		txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcvIvaSobreUtilidad());
		txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
		txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalCostoOcvUtilidad());
		txtSubtotalCostoOcvUtilidad.setDisabled(false);
		txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getSubtotalRecursos());
		txtSubtotalRecursos.setDisabled(false);
		txtTiempoDeRetencionH.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getTiempoDeRetencionH());
		txtTiempoDeRetencionH.setDisabled(false);
		txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getTipoTecnologia());
		txtTipoTecnologia.setDisabled(false);
		txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getTotalCostoOcvPrimerAnio());
		txtTotalCostoOcvPrimerAnio.setDisabled(false);
		txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getTotalCostoOcvPrimerProyectado());
		txtTotalCostoOcvPrimerProyectado.setDisabled(false);
		txtUsruAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruAlturaTotalM());
		txtUsruAlturaTotalM.setDisabled(false);
		txtUsruAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruAlturaUtilM());
		txtUsruAlturaUtilM.setDisabled(false);
		txtUsruDistanciaALinderosM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruDistanciaALinderosM());
		txtUsruDistanciaALinderosM.setDisabled(false);
		txtUsruEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruEspesorDeLosaM());
		txtUsruEspesorDeLosaM.setDisabled(false);
		txtUsruEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruEspesorDeMurosM());
		txtUsruEspesorDeMurosM.setDisabled(false);
		txtUsruL1M.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruL1M());
		txtUsruL1M.setDisabled(false);
		txtUsruProfundidadDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsruProfundidadDeExcavacionM());
		txtUsruProfundidadDeExcavacionM.setDisabled(false);
		txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getUsuarioDigitacion());
		txtUsuarioDigitacion.setDisabled(false);
		txtVolumenDeMaterialRequerido.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getVolumenDeMaterialRequerido());
		txtVolumenDeMaterialRequerido.setDisabled(false);
		txtVolumenDeVaciosDeCadaFiltroM3.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getVolumenDeVaciosDeCadaFiltroM3());
		txtVolumenDeVaciosDeCadaFiltroM3.setDisabled(false);
		txtVolumenRequeridoDeMedioFiltranteM3.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getVolumenRequeridoDeMedioFiltranteM3());
		txtVolumenRequeridoDeMedioFiltranteM3.setDisabled(false);
		txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaAnaerobios.getTecnologiaTratamientoAguaId());
		txtTecnologiaTratamientoAguaId.setDisabled(true);
		btnSave.setDisabled(false);
		setShowDialog(true);

		dataDetalle = null;
		dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(
				selectedTecnologiaTratamientoAguaAnaerobios.getTecnologiaTratamientoAguaId());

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
			if ((selectedTecnologiaTratamientoAguaAnaerobios == null) && (entity == null)) {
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
			entity = new TecnologiaTratamientoAguaAnaerobios();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setEstado("A");
			entity.setFechaCreacion(date);

			entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
			entity.setAlturaDeExcavacionM(FacesUtils.checkDouble(txtAlturaDeExcavacionM));
			entity.setAlturaDelLechoM(FacesUtils.checkDouble(txtAlturaDelLechoM));
			entity.setAlturaTotalM(FacesUtils.checkDouble(txtAlturaTotalM));
			entity.setAlturaUtilM(FacesUtils.checkDouble(txtAlturaUtilM));
			entity.setAncho(FacesUtils.checkDouble(txtAncho));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entity.setAreaDelFiltroM2(FacesUtils.checkDouble(txtAreaDelFiltroM2));
			entity.setBordeLibre(FacesUtils.checkDouble(txtBordeLibre));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoDiarioFdm(FacesUtils.checkDouble(txtCaudalMaximoDiarioFdm));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoHorarioFdm(FacesUtils.checkDouble(txtCaudalMaximoHorarioFdm));
			entity.setCaudalMaximoM3d(FacesUtils.checkDouble(txtCaudalMaximoM3d));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setCaudalMaximoMensualFdm(FacesUtils.checkDouble(txtCaudalMaximoMensualFdm));
			entity.setCaudalMedioLs(FacesUtils.checkDouble(txtCaudalMedioLs));
			entity.setCaudalMedioM3d(FacesUtils.checkDouble(txtCaudalMedioM3d));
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
			entity.setChequeoTiempoDeRetencionH(FacesUtils.checkDouble(txtChequeoTiempoDeRetencionH));
			// entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setConstante1(FacesUtils.checkDouble(txtConstante1));
			entity.setConstante2(FacesUtils.checkDouble(txtConstante2));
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
			entity.setDiametro(FacesUtils.checkDouble(txtDiametro));
			entity.setDiametroM(FacesUtils.checkDouble(txtDiametroM));
			entity.setDiametroMfiltro(FacesUtils.checkDouble(txtDiametroMfiltro));
			entity.setDqoAfluenteMgl(FacesUtils.checkDouble(txtDqoAfluenteMgl));
			entity.setDqoEfluenteMgl(FacesUtils.checkDouble(txtDqoEfluenteMgl));
			entity.setEficienciaDeRemocionDqo5(FacesUtils.checkDouble(txtEficienciaDeRemocionDqo5));
			entity.setEspesorDeLosaInferiorM(FacesUtils.checkDouble(txtEspesorDeLosaInferiorM));
			entity.setEspesorDeLosaSuperiorM(FacesUtils.checkDouble(txtEspesorDeLosaSuperiorM));
			entity.setEspesorDeMurosM(FacesUtils.checkDouble(txtEspesorDeMurosM));
			// entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFalsoFondo(FacesUtils.checkDouble(txtFalsoFondo));
			// entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setLargo(FacesUtils.checkDouble(txtLargo));
			entity.setNumeroDeUnidades(FacesUtils.checkDouble(txtNumeroDeUnidades));
			entity.setNumeroDeUnidades2(FacesUtils.checkDouble(txtNumeroDeUnidades2));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			entity.setPorosidadDelLecho(FacesUtils.checkDouble(txtPorosidadDelLecho));
			entity.setRelacionLargoAncho(FacesUtils.checkDouble(txtRelacionLargoAncho));
			entity.setSeccionCircular(FacesUtils.checkDouble(txtSeccionCircular));
			entity.setSeccionRectangular(FacesUtils.checkDouble(txtSeccionRectangular));
			entity.setSobrenadante(FacesUtils.checkDouble(txtSobrenadante));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			entity.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			entity.setTiempoDeRetencionH(FacesUtils.checkDouble(txtTiempoDeRetencionH));
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			//entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setVolumenDeMaterialRequerido(FacesUtils.checkDouble(txtVolumenDeMaterialRequerido));
			entity.setVolumenDeVaciosDeCadaFiltroM3(FacesUtils.checkDouble(txtVolumenDeVaciosDeCadaFiltroM3));
			entity.setVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(txtVolumenRequeridoDeMedioFiltranteM3));
			businessDelegator2View.saveTecnologiaTratamientoAguaAnaerobios(entity,dataDetalle);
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
						selectedTecnologiaTratamientoAguaAnaerobios.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);
			}

			entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
			entity.setAlturaDeExcavacionM(FacesUtils.checkDouble(txtAlturaDeExcavacionM));
			entity.setAlturaDelLechoM(FacesUtils.checkDouble(txtAlturaDelLechoM));
			entity.setAlturaTotalM(FacesUtils.checkDouble(txtAlturaTotalM));
			entity.setAlturaUtilM(FacesUtils.checkDouble(txtAlturaUtilM));
			entity.setAncho(FacesUtils.checkDouble(txtAncho));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entity.setAreaDelFiltroM2(FacesUtils.checkDouble(txtAreaDelFiltroM2));
			entity.setBordeLibre(FacesUtils.checkDouble(txtBordeLibre));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoDiarioFdm(FacesUtils.checkDouble(txtCaudalMaximoDiarioFdm));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoHorarioFdm(FacesUtils.checkDouble(txtCaudalMaximoHorarioFdm));
			entity.setCaudalMaximoM3d(FacesUtils.checkDouble(txtCaudalMaximoM3d));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setCaudalMaximoMensualFdm(FacesUtils.checkDouble(txtCaudalMaximoMensualFdm));
			entity.setCaudalMedioLs(FacesUtils.checkDouble(txtCaudalMedioLs));
			entity.setCaudalMedioM3d(FacesUtils.checkDouble(txtCaudalMedioM3d));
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
			entity.setChequeoTiempoDeRetencionH(FacesUtils.checkDouble(txtChequeoTiempoDeRetencionH));
			//entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setConstante1(FacesUtils.checkDouble(txtConstante1));
			entity.setConstante2(FacesUtils.checkDouble(txtConstante2));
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
			entity.setDiametro(FacesUtils.checkDouble(txtDiametro));
			entity.setDiametroM(FacesUtils.checkDouble(txtDiametroM));
			entity.setDiametroMfiltro(FacesUtils.checkDouble(txtDiametroMfiltro));
			entity.setDqoAfluenteMgl(FacesUtils.checkDouble(txtDqoAfluenteMgl));
			entity.setDqoEfluenteMgl(FacesUtils.checkDouble(txtDqoEfluenteMgl));
			entity.setEficienciaDeRemocionDqo5(FacesUtils.checkDouble(txtEficienciaDeRemocionDqo5));
			entity.setEspesorDeLosaInferiorM(FacesUtils.checkDouble(txtEspesorDeLosaInferiorM));
			entity.setEspesorDeLosaSuperiorM(FacesUtils.checkDouble(txtEspesorDeLosaSuperiorM));
			entity.setEspesorDeMurosM(FacesUtils.checkDouble(txtEspesorDeMurosM));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFalsoFondo(FacesUtils.checkDouble(txtFalsoFondo));
			entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setLargo(FacesUtils.checkDouble(txtLargo));
			entity.setNumeroDeUnidades(FacesUtils.checkDouble(txtNumeroDeUnidades));
			entity.setNumeroDeUnidades2(FacesUtils.checkDouble(txtNumeroDeUnidades2));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			entity.setPorosidadDelLecho(FacesUtils.checkDouble(txtPorosidadDelLecho));
			entity.setRelacionLargoAncho(FacesUtils.checkDouble(txtRelacionLargoAncho));
			entity.setSeccionCircular(FacesUtils.checkDouble(txtSeccionCircular));
			entity.setSeccionRectangular(FacesUtils.checkDouble(txtSeccionRectangular));
			entity.setSobrenadante(FacesUtils.checkDouble(txtSobrenadante));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			entity.setTiempoDeRetencionH(FacesUtils.checkDouble(txtTiempoDeRetencionH));
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setVolumenDeMaterialRequerido(FacesUtils.checkDouble(txtVolumenDeMaterialRequerido));
			entity.setVolumenDeVaciosDeCadaFiltroM3(FacesUtils.checkDouble(txtVolumenDeVaciosDeCadaFiltroM3));
			entity.setVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(txtVolumenRequeridoDeMedioFiltranteM3));
			businessDelegator2View.updateTecnologiaTratamientoAguaAnaerobios(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAguaAnaerobios = (TecnologiaTratamientoAguaAnaerobiosDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaAnaerobios"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaAnaerobios.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAguaAnaerobios(entity);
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
			selectedTecnologiaTratamientoAguaAnaerobios = (TecnologiaTratamientoAguaAnaerobiosDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaAnaerobios"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaAnaerobios.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAguaAnaerobios(entity);
			data.remove(selectedTecnologiaTratamientoAguaAnaerobios);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(Long alternativaStaId, Double alturaDeExcavacionM, Double alturaDelLechoM,
			Double alturaTotalM, Double alturaUtilM, Double ancho, Double apdcColiformesFecalesPercapitaUfchabdia,
			Double apdcDbo5PercapitaKghabdia, Double apdcDqoPercapitaKghabdia, Double apdcEcoliPercapitaUfchabdia,
			Double apdcHuevosHelmintosPercapitaHuevosl, Double apdcNitrogenoTotalPercapitaKghabdia,
			Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia, Double areaDelFiltroM2,
			Double bordeLibre, Double caudalMaximoDiario, Double caudalMaximoDiarioFdm, Double caudalMaximoHorario,
			Double caudalMaximoHorarioFdm, Double caudalMaximoM3d, Double caudalMaximoMensual,
			Double caudalMaximoMensualFdm, Double caudalMedioLs, Double caudalMedioM3d, Double ccddDbo5AfluenteKgdia,
			Double ccddDqoAfluenteKgdia, Double ccddSstAfluenteKgdia, Double ccddTaTemperaturaAmbienteoc,
			Double ccddTitemperaturaAfluenteoc, Double cdaColiformesFecalesUfc100ml, Double cdaDbomgl, Double cdaDqomlg,
			Double cdaEcoliUfc100Ml, Double cdaHuevosDeHelmintosHuevoslitro, Double cdaNitrogenoTotalmgl, Double cdaPh,
			Double cdaSstmgl, Double cdaSulfatosmgl, Double cdaTemperatura, Double chequeoTiempoDeRetencionH,
			Long compania, Double constante1, Double constante2, Double ddAniocenso, Double ddAreaComercial,
			Double ddAreaIndustrial, Double ddAreaInfiltracionHas, Double ddAreaInstitucionales,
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
			Double ddcNumeroDeUnidades, Double ddcSstMgl, Double diametro, Double diametroM, Double diametroMfiltro,
			Double dqoAfluenteMgl, Double dqoEfluenteMgl, Double eficienciaDeRemocionDqo5,
			Double espesorDeLosaInferiorM, Double espesorDeLosaSuperiorM, Double espesorDeMurosM, String estado,
			Double falsoFondo, Date fechaCreacion, Date fechaModificacion, Double fmd, Double fmdCalcu, Double fmh,
			Double fmhCalcu, Double fmm, Double fmmCalcu, Double largo, Double numeroDeUnidades,
			Double numeroDeUnidades2, Double porcenAdministracion, Double porcenImprevistos,
			Double porcenIvaSobreUtilidad, Double porcenUtilidad, Double porosidadDelLecho, Double relacionLargoAncho,
			Double seccionCircular, Double seccionRectangular, Double sobrenadante, Double subtotalCostoOcv,
			Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, Double tiempoDeRetencionH, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Double usruAlturaTotalM,
			Double usruAlturaUtilM, Double usruDistanciaALinderosM, Double usruEspesorDeLosaM,
			Double usruEspesorDeMurosM, Double usruL1M, Double usruProfundidadDeExcavacionM, Long usuarioDigitacion,
			Double volumenDeMaterialRequerido, Double volumenDeVaciosDeCadaFiltroM3,
			Double volumenRequeridoDeMedioFiltranteM3) throws Exception {
		try {
			entity.setAlternativaStaId(FacesUtils.checkLong(alternativaStaId));
			entity.setAlturaDeExcavacionM(FacesUtils.checkDouble(alturaDeExcavacionM));
			entity.setAlturaDelLechoM(FacesUtils.checkDouble(alturaDelLechoM));
			entity.setAlturaTotalM(FacesUtils.checkDouble(alturaTotalM));
			entity.setAlturaUtilM(FacesUtils.checkDouble(alturaUtilM));
			entity.setAncho(FacesUtils.checkDouble(ancho));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(apdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(apdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(apdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(apdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(apdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(apdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(apdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(apdcSulfatosPercapitaKghabdia));
			entity.setAreaDelFiltroM2(FacesUtils.checkDouble(areaDelFiltroM2));
			entity.setBordeLibre(FacesUtils.checkDouble(bordeLibre));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(caudalMaximoDiario));
			entity.setCaudalMaximoDiarioFdm(FacesUtils.checkDouble(caudalMaximoDiarioFdm));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(caudalMaximoHorario));
			entity.setCaudalMaximoHorarioFdm(FacesUtils.checkDouble(caudalMaximoHorarioFdm));
			entity.setCaudalMaximoM3d(FacesUtils.checkDouble(caudalMaximoM3d));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(caudalMaximoMensual));
			entity.setCaudalMaximoMensualFdm(FacesUtils.checkDouble(caudalMaximoMensualFdm));
			entity.setCaudalMedioLs(FacesUtils.checkDouble(caudalMedioLs));
			entity.setCaudalMedioM3d(FacesUtils.checkDouble(caudalMedioM3d));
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
			entity.setChequeoTiempoDeRetencionH(FacesUtils.checkDouble(chequeoTiempoDeRetencionH));
			entity.setCompania(FacesUtils.checkLong(compania));
			entity.setConstante1(FacesUtils.checkDouble(constante1));
			entity.setConstante2(FacesUtils.checkDouble(constante2));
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
			entity.setDiametro(FacesUtils.checkDouble(diametro));
			entity.setDiametroM(FacesUtils.checkDouble(diametroM));
			entity.setDiametroMfiltro(FacesUtils.checkDouble(diametroMfiltro));
			entity.setDqoAfluenteMgl(FacesUtils.checkDouble(dqoAfluenteMgl));
			entity.setDqoEfluenteMgl(FacesUtils.checkDouble(dqoEfluenteMgl));
			entity.setEficienciaDeRemocionDqo5(FacesUtils.checkDouble(eficienciaDeRemocionDqo5));
			entity.setEspesorDeLosaInferiorM(FacesUtils.checkDouble(espesorDeLosaInferiorM));
			entity.setEspesorDeLosaSuperiorM(FacesUtils.checkDouble(espesorDeLosaSuperiorM));
			entity.setEspesorDeMurosM(FacesUtils.checkDouble(espesorDeMurosM));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFalsoFondo(FacesUtils.checkDouble(falsoFondo));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(fmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(fmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(fmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(fmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(fmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(fmmCalcu));
			entity.setLargo(FacesUtils.checkDouble(largo));
			entity.setNumeroDeUnidades(FacesUtils.checkDouble(numeroDeUnidades));
			entity.setNumeroDeUnidades2(FacesUtils.checkDouble(numeroDeUnidades2));
			entity.setPorcenAdministracion(FacesUtils.checkDouble(porcenAdministracion));
			entity.setPorcenImprevistos(FacesUtils.checkDouble(porcenImprevistos));
			entity.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(porcenIvaSobreUtilidad));
			entity.setPorcenUtilidad(FacesUtils.checkDouble(porcenUtilidad));
			entity.setPorosidadDelLecho(FacesUtils.checkDouble(porosidadDelLecho));
			entity.setRelacionLargoAncho(FacesUtils.checkDouble(relacionLargoAncho));
			entity.setSeccionCircular(FacesUtils.checkDouble(seccionCircular));
			entity.setSeccionRectangular(FacesUtils.checkDouble(seccionRectangular));
			entity.setSobrenadante(FacesUtils.checkDouble(sobrenadante));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(subtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(subtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(subtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(subtotalCostoOcvIvaEquipos));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(subtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(subtotalCostoOcvUtilidad));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(subtotalRecursos));
			entity.setTiempoDeRetencionH(FacesUtils.checkDouble(tiempoDeRetencionH));
			entity.setTipoTecnologia(FacesUtils.checkString(tipoTecnologia));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(totalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(totalCostoOcvPrimerProyectado));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(usruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(usruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(usruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(usruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(usruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(usruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(usruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			entity.setVolumenDeMaterialRequerido(FacesUtils.checkDouble(volumenDeMaterialRequerido));
			entity.setVolumenDeVaciosDeCadaFiltroM3(FacesUtils.checkDouble(volumenDeVaciosDeCadaFiltroM3));
			entity.setVolumenRequeridoDeMedioFiltranteM3(FacesUtils.checkDouble(volumenRequeridoDeMedioFiltranteM3));
			businessDelegator2View.updateTecnologiaTratamientoAguaAnaerobios(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaAnaerobiosView").requestRender();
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

	public InputText getTxtAlternativaStaId() {
		return txtAlternativaStaId;
	}

	public void setTxtAlternativaStaId(InputText txtAlternativaStaId) {
		this.txtAlternativaStaId = txtAlternativaStaId;
	}

	public InputText getTxtAlturaDeExcavacionM() {
		return txtAlturaDeExcavacionM;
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

	public void setTxtAlturaDeExcavacionM(InputText txtAlturaDeExcavacionM) {
		this.txtAlturaDeExcavacionM = txtAlturaDeExcavacionM;
	}

	public InputText getTxtAlturaDelLechoM() {
		return txtAlturaDelLechoM;
	}

	public void setTxtAlturaDelLechoM(InputText txtAlturaDelLechoM) {
		this.txtAlturaDelLechoM = txtAlturaDelLechoM;
	}

	public InputText getTxtAlturaTotalM() {
		return txtAlturaTotalM;
	}

	public void setTxtAlturaTotalM(InputText txtAlturaTotalM) {
		this.txtAlturaTotalM = txtAlturaTotalM;
	}

	public InputText getTxtAlturaUtilM() {
		return txtAlturaUtilM;
	}

	public void setTxtAlturaUtilM(InputText txtAlturaUtilM) {
		this.txtAlturaUtilM = txtAlturaUtilM;
	}

	public InputText getTxtAncho() {
		return txtAncho;
	}

	public void setTxtAncho(InputText txtAncho) {
		this.txtAncho = txtAncho;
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

	public InputText getTxtAreaDelFiltroM2() {
		return txtAreaDelFiltroM2;
	}

	public void setTxtAreaDelFiltroM2(InputText txtAreaDelFiltroM2) {
		this.txtAreaDelFiltroM2 = txtAreaDelFiltroM2;
	}

	public InputText getTxtBordeLibre() {
		return txtBordeLibre;
	}

	public void setTxtBordeLibre(InputText txtBordeLibre) {
		this.txtBordeLibre = txtBordeLibre;
	}

	public InputText getTxtCaudalMaximoDiario() {
		return txtCaudalMaximoDiario;
	}

	public void setTxtCaudalMaximoDiario(InputText txtCaudalMaximoDiario) {
		this.txtCaudalMaximoDiario = txtCaudalMaximoDiario;
	}

	public InputText getTxtCaudalMaximoDiarioFdm() {
		return txtCaudalMaximoDiarioFdm;
	}

	public void setTxtCaudalMaximoDiarioFdm(InputText txtCaudalMaximoDiarioFdm) {
		this.txtCaudalMaximoDiarioFdm = txtCaudalMaximoDiarioFdm;
	}

	public InputText getTxtCaudalMaximoHorario() {
		return txtCaudalMaximoHorario;
	}

	public void setTxtCaudalMaximoHorario(InputText txtCaudalMaximoHorario) {
		this.txtCaudalMaximoHorario = txtCaudalMaximoHorario;
	}

	public InputText getTxtCaudalMaximoHorarioFdm() {
		return txtCaudalMaximoHorarioFdm;
	}

	public void setTxtCaudalMaximoHorarioFdm(InputText txtCaudalMaximoHorarioFdm) {
		this.txtCaudalMaximoHorarioFdm = txtCaudalMaximoHorarioFdm;
	}

	public InputText getTxtCaudalMaximoM3d() {
		return txtCaudalMaximoM3d;
	}

	public void setTxtCaudalMaximoM3d(InputText txtCaudalMaximoM3d) {
		this.txtCaudalMaximoM3d = txtCaudalMaximoM3d;
	}

	public InputText getTxtCaudalMaximoMensual() {
		return txtCaudalMaximoMensual;
	}

	public void setTxtCaudalMaximoMensual(InputText txtCaudalMaximoMensual) {
		this.txtCaudalMaximoMensual = txtCaudalMaximoMensual;
	}

	public InputText getTxtCaudalMaximoMensualFdm() {
		return txtCaudalMaximoMensualFdm;
	}

	public void setTxtCaudalMaximoMensualFdm(InputText txtCaudalMaximoMensualFdm) {
		this.txtCaudalMaximoMensualFdm = txtCaudalMaximoMensualFdm;
	}

	public InputText getTxtCaudalMedioLs() {
		return txtCaudalMedioLs;
	}

	public void setTxtCaudalMedioLs(InputText txtCaudalMedioLs) {
		this.txtCaudalMedioLs = txtCaudalMedioLs;
	}

	public InputText getTxtCaudalMedioM3d() {
		return txtCaudalMedioM3d;
	}

	public void setTxtCaudalMedioM3d(InputText txtCaudalMedioM3d) {
		this.txtCaudalMedioM3d = txtCaudalMedioM3d;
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

	public InputText getTxtChequeoTiempoDeRetencionH() {
		return txtChequeoTiempoDeRetencionH;
	}

	public void setTxtChequeoTiempoDeRetencionH(InputText txtChequeoTiempoDeRetencionH) {
		this.txtChequeoTiempoDeRetencionH = txtChequeoTiempoDeRetencionH;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtConstante1() {
		return txtConstante1;
	}

	public void setTxtConstante1(InputText txtConstante1) {
		this.txtConstante1 = txtConstante1;
	}

	public InputText getTxtConstante2() {
		return txtConstante2;
	}

	public void setTxtConstante2(InputText txtConstante2) {
		this.txtConstante2 = txtConstante2;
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

	public InputText getTxtDiametro() {
		return txtDiametro;
	}

	public void setTxtDiametro(InputText txtDiametro) {
		this.txtDiametro = txtDiametro;
	}

	public InputText getTxtDiametroM() {
		return txtDiametroM;
	}

	public void setTxtDiametroM(InputText txtDiametroM) {
		this.txtDiametroM = txtDiametroM;
	}

	public InputText getTxtDiametroMfiltro() {
		return txtDiametroMfiltro;
	}

	public void setTxtDiametroMfiltro(InputText txtDiametroMfiltro) {
		this.txtDiametroMfiltro = txtDiametroMfiltro;
	}

	public InputText getTxtDqoAfluenteMgl() {
		return txtDqoAfluenteMgl;
	}

	public void setTxtDqoAfluenteMgl(InputText txtDqoAfluenteMgl) {
		this.txtDqoAfluenteMgl = txtDqoAfluenteMgl;
	}

	public InputText getTxtDqoEfluenteMgl() {
		return txtDqoEfluenteMgl;
	}

	public void setTxtDqoEfluenteMgl(InputText txtDqoEfluenteMgl) {
		this.txtDqoEfluenteMgl = txtDqoEfluenteMgl;
	}

	public InputText getTxtEficienciaDeRemocionDqo5() {
		return txtEficienciaDeRemocionDqo5;
	}

	public void setTxtEficienciaDeRemocionDqo5(InputText txtEficienciaDeRemocionDqo5) {
		this.txtEficienciaDeRemocionDqo5 = txtEficienciaDeRemocionDqo5;
	}

	public InputText getTxtEspesorDeLosaInferiorM() {
		return txtEspesorDeLosaInferiorM;
	}

	public void setTxtEspesorDeLosaInferiorM(InputText txtEspesorDeLosaInferiorM) {
		this.txtEspesorDeLosaInferiorM = txtEspesorDeLosaInferiorM;
	}

	public InputText getTxtEspesorDeLosaSuperiorM() {
		return txtEspesorDeLosaSuperiorM;
	}

	public void setTxtEspesorDeLosaSuperiorM(InputText txtEspesorDeLosaSuperiorM) {
		this.txtEspesorDeLosaSuperiorM = txtEspesorDeLosaSuperiorM;
	}

	public InputText getTxtEspesorDeMurosM() {
		return txtEspesorDeMurosM;
	}

	public void setTxtEspesorDeMurosM(InputText txtEspesorDeMurosM) {
		this.txtEspesorDeMurosM = txtEspesorDeMurosM;
	}

	public InputText getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(InputText txtEstado) {
		this.txtEstado = txtEstado;
	}

	public InputText getTxtFalsoFondo() {
		return txtFalsoFondo;
	}

	public void setTxtFalsoFondo(InputText txtFalsoFondo) {
		this.txtFalsoFondo = txtFalsoFondo;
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

	public InputText getTxtLargo() {
		return txtLargo;
	}

	public void setTxtLargo(InputText txtLargo) {
		this.txtLargo = txtLargo;
	}

	public InputText getTxtNumeroDeUnidades() {
		return txtNumeroDeUnidades;
	}

	public void setTxtNumeroDeUnidades(InputText txtNumeroDeUnidades) {
		this.txtNumeroDeUnidades = txtNumeroDeUnidades;
	}

	public InputText getTxtNumeroDeUnidades2() {
		return txtNumeroDeUnidades2;
	}

	public void setTxtNumeroDeUnidades2(InputText txtNumeroDeUnidades2) {
		this.txtNumeroDeUnidades2 = txtNumeroDeUnidades2;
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

	public InputText getTxtPorosidadDelLecho() {
		return txtPorosidadDelLecho;
	}

	public void setTxtPorosidadDelLecho(InputText txtPorosidadDelLecho) {
		this.txtPorosidadDelLecho = txtPorosidadDelLecho;
	}

	public InputText getTxtRelacionLargoAncho() {
		return txtRelacionLargoAncho;
	}

	public void setTxtRelacionLargoAncho(InputText txtRelacionLargoAncho) {
		this.txtRelacionLargoAncho = txtRelacionLargoAncho;
	}

	public InputText getTxtSeccionCircular() {
		return txtSeccionCircular;
	}

	public void setTxtSeccionCircular(InputText txtSeccionCircular) {
		this.txtSeccionCircular = txtSeccionCircular;
	}

	public InputText getTxtSeccionRectangular() {
		return txtSeccionRectangular;
	}

	public void setTxtSeccionRectangular(InputText txtSeccionRectangular) {
		this.txtSeccionRectangular = txtSeccionRectangular;
	}

	public InputText getTxtSobrenadante() {
		return txtSobrenadante;
	}

	public void setTxtSobrenadante(InputText txtSobrenadante) {
		this.txtSobrenadante = txtSobrenadante;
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

	public InputText getTxtTiempoDeRetencionH() {
		return txtTiempoDeRetencionH;
	}

	public void setTxtTiempoDeRetencionH(InputText txtTiempoDeRetencionH) {
		this.txtTiempoDeRetencionH = txtTiempoDeRetencionH;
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

	public InputText getTxtUsruAlturaTotalM() {
		return txtUsruAlturaTotalM;
	}

	public void setTxtUsruAlturaTotalM(InputText txtUsruAlturaTotalM) {
		this.txtUsruAlturaTotalM = txtUsruAlturaTotalM;
	}

	public InputText getTxtUsruAlturaUtilM() {
		return txtUsruAlturaUtilM;
	}

	public void setTxtUsruAlturaUtilM(InputText txtUsruAlturaUtilM) {
		this.txtUsruAlturaUtilM = txtUsruAlturaUtilM;
	}

	public InputText getTxtUsruDistanciaALinderosM() {
		return txtUsruDistanciaALinderosM;
	}

	public void setTxtUsruDistanciaALinderosM(InputText txtUsruDistanciaALinderosM) {
		this.txtUsruDistanciaALinderosM = txtUsruDistanciaALinderosM;
	}

	public InputText getTxtUsruEspesorDeLosaM() {
		return txtUsruEspesorDeLosaM;
	}

	public void setTxtUsruEspesorDeLosaM(InputText txtUsruEspesorDeLosaM) {
		this.txtUsruEspesorDeLosaM = txtUsruEspesorDeLosaM;
	}

	public InputText getTxtUsruEspesorDeMurosM() {
		return txtUsruEspesorDeMurosM;
	}

	public void setTxtUsruEspesorDeMurosM(InputText txtUsruEspesorDeMurosM) {
		this.txtUsruEspesorDeMurosM = txtUsruEspesorDeMurosM;
	}

	public InputText getTxtUsruL1M() {
		return txtUsruL1M;
	}

	public void setTxtUsruL1M(InputText txtUsruL1M) {
		this.txtUsruL1M = txtUsruL1M;
	}

	public InputText getTxtUsruProfundidadDeExcavacionM() {
		return txtUsruProfundidadDeExcavacionM;
	}

	public void setTxtUsruProfundidadDeExcavacionM(InputText txtUsruProfundidadDeExcavacionM) {
		this.txtUsruProfundidadDeExcavacionM = txtUsruProfundidadDeExcavacionM;
	}

	public InputText getTxtUsuarioDigitacion() {
		return txtUsuarioDigitacion;
	}

	public void setTxtUsuarioDigitacion(InputText txtUsuarioDigitacion) {
		this.txtUsuarioDigitacion = txtUsuarioDigitacion;
	}

	public InputText getTxtVolumenDeMaterialRequerido() {
		return txtVolumenDeMaterialRequerido;
	}

	public void setTxtVolumenDeMaterialRequerido(InputText txtVolumenDeMaterialRequerido) {
		this.txtVolumenDeMaterialRequerido = txtVolumenDeMaterialRequerido;
	}

	public InputText getTxtVolumenDeVaciosDeCadaFiltroM3() {
		return txtVolumenDeVaciosDeCadaFiltroM3;
	}

	public void setTxtVolumenDeVaciosDeCadaFiltroM3(InputText txtVolumenDeVaciosDeCadaFiltroM3) {
		this.txtVolumenDeVaciosDeCadaFiltroM3 = txtVolumenDeVaciosDeCadaFiltroM3;
	}

	public InputText getTxtVolumenRequeridoDeMedioFiltranteM3() {
		return txtVolumenRequeridoDeMedioFiltranteM3;
	}

	public void setTxtVolumenRequeridoDeMedioFiltranteM3(InputText txtVolumenRequeridoDeMedioFiltranteM3) {
		this.txtVolumenRequeridoDeMedioFiltranteM3 = txtVolumenRequeridoDeMedioFiltranteM3;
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

	public List<TecnologiaTratamientoAguaAnaerobiosDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataTecnologiaTratamientoAguaAnaerobios();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<TecnologiaTratamientoAguaAnaerobiosDTO> tecnologiaTratamientoAguaAnaerobiosDTO) {
		this.data = tecnologiaTratamientoAguaAnaerobiosDTO;
	}

	public TecnologiaTratamientoAguaAnaerobiosDTO getSelectedTecnologiaTratamientoAguaAnaerobios() {
		return selectedTecnologiaTratamientoAguaAnaerobios;
	}

	public void setSelectedTecnologiaTratamientoAguaAnaerobios(
			TecnologiaTratamientoAguaAnaerobiosDTO tecnologiaTratamientoAguaAnaerobios) {
		this.selectedTecnologiaTratamientoAguaAnaerobios = tecnologiaTratamientoAguaAnaerobios;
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
	
	// metodo general

	public SelectOneMenu getTxtTipoTecnologiaFiltro() {
		return txtTipoTecnologiaFiltro;
	}

	public void setTxtTipoTecnologiaFiltro(SelectOneMenu txtTipoTecnologiaFiltro) {
		this.txtTipoTecnologiaFiltro = txtTipoTecnologiaFiltro;
	}

	public InputText getTxtTotalRegistros() {
		return txtTotalRegistros;
	}

	public void setTxtTotalRegistros(InputText txtTotalRegistros) {
		this.txtTotalRegistros = txtTotalRegistros;
	}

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

		if (dboAportesPerca != null && poblacionesperada != null) {
			Double resultado = dboAportesPerca * poblacionesperada;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCcddDbo5AfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (dqoAportesPerca != null && poblacionesperada != null) {
			Double resultado = dqoAportesPerca * poblacionesperada;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCcddDqoAfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (sstAportesPerca != null && poblacionesperada != null) {
			Double resultado = sstAportesPerca * poblacionesperada;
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

	// Calculo Anaerobios

	public void calcularAnaerobios() {

		// ingresados anaerobios
		Double dboEfluente = FacesUtils.checkDouble(txtDqoEfluenteMgl);
		Double constante1 = FacesUtils.checkDouble(txtConstante1);
		Double constante2 = FacesUtils.checkDouble(txtConstante2);
		Double caudalMedioLs = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double porosidadDelLecho = FacesUtils.checkDouble(txtPorosidadDelLecho);
		Double sobrenadante = FacesUtils.checkDouble(txtSobrenadante);
		Double bordeLibre = FacesUtils.checkDouble(txtBordeLibre);
		Double falsoFondo = FacesUtils.checkDouble(txtFalsoFondo);
		Double relacionLargoAnchoAna = FacesUtils.checkDouble(txtRelacionLargoAncho);
		Double alturaLecho = FacesUtils.checkDouble(txtAlturaDelLechoM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtEspesorDeMurosM);
		// calculos anaerobios
		Double eficienciaAnaerobiosBQO5 = 0.0;
		Double tiempoRetencionHAnaero = 0.0;
		Double afluenteBQOmgl = FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia);
		Double caudalmedio = 0.0;
		Double volumenDeVaciosFlitro = 0.0;
		Double volumenDeMaterialR = 0.0;
		Double areaFiltroM2 = 0.0;
		Double chequeoTiempoRetencion = 0.0;
		Double anchoAnaerobios = 0.0;
		Double largoAnaerobios = 0.0;
		Double diametroAnaerobios = 0.0;
		Double diametroMAnaerobios = 0.0;
		Double alturaUtilMAnaerobios = 0.0;
		Double volumenRequeridoMedioFiltrante = 0.0;
		Double alturaTotalFiltro = 0.0;
		
		Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
		Double calculoArea = 0.0;

		// caudal medio (m3/d)
		if (caudalMedioLs != null) {
			Double resultado = caudalMedioLs * 86.4;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCaudalMedioM3d.setValue(resultadoRedondeado);
			caudalmedio = FacesUtils.checkDouble(txtCaudalMedioM3d);
		}

		// Eficiencia de remocion dbo
		if (afluenteBQOmgl != null && dboEfluente != null) {
			Double resultado = (afluenteBQOmgl - dboEfluente) / afluenteBQOmgl;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtEficienciaDeRemocionDqo5.setValue(resultadoRedondeado);
			eficienciaAnaerobiosBQO5 = FacesUtils.checkDouble(txtEficienciaDeRemocionDqo5);
		}
		// tiempo retencion (h)
		if (eficienciaAnaerobiosBQO5 != null && constante1 != null && constante2 != null) {
			double resultado = Math.pow(((1 - eficienciaAnaerobiosBQO5) / constante1), (-1 / constante2));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtTiempoDeRetencionH.setValue(resultadoRedondeado);
			tiempoRetencionHAnaero = FacesUtils.checkDouble(txtTiempoDeRetencionH);
		}

		// Volumen de vacios de cada filtro (m3)
		if (tiempoRetencionHAnaero != null && numeroUnidades != null && caudalmedio != null) {
			double resultado = (tiempoRetencionHAnaero / (24 * numeroUnidades)) * caudalmedio;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtVolumenDeVaciosDeCadaFiltroM3.setValue(resultadoRedondeado);
			volumenDeVaciosFlitro = FacesUtils.checkDouble(txtVolumenDeVaciosDeCadaFiltroM3);
		}
		// volumen material requerido
		if (porosidadDelLecho != null && volumenDeVaciosFlitro != null) {
			double resultado = volumenDeVaciosFlitro / porosidadDelLecho;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtVolumenDeMaterialRequerido.setValue(resultadoRedondeado);
			volumenDeMaterialR = FacesUtils.checkDouble(txtVolumenDeMaterialRequerido);
		}
		// area del filtro (m2)
		if (volumenDeMaterialR != null && eficienciaAnaerobiosBQO5 != null) {
			double resultado = volumenDeMaterialR / eficienciaAnaerobiosBQO5;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtAreaDelFiltroM2.setValue(resultadoRedondeado);
			areaFiltroM2 = FacesUtils.checkDouble(txtAreaDelFiltroM2);
		}
		// Chequeo tiempo de retencion
		if (areaFiltroM2 != null && falsoFondo != null && sobrenadante != null && volumenDeVaciosFlitro != null
				&& numeroUnidades != null && tiempoRetencionHAnaero != null && caudalmedio != null) {
			double resultado = 24 * (areaFiltroM2 * falsoFondo + sobrenadante + volumenDeVaciosFlitro)
					/ (caudalmedio * numeroUnidades) + tiempoRetencionHAnaero;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtChequeoTiempoDeRetencionH.setValue(resultadoRedondeado);
			chequeoTiempoRetencion = FacesUtils.checkDouble(txtChequeoTiempoDeRetencionH);

		}
		// ANCHO
		if (relacionLargoAnchoAna != null && areaFiltroM2 != null) {
			double resultado = Math.pow(areaFiltroM2 / relacionLargoAnchoAna, 0.5);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtAncho.setValue(resultadoRedondeado);
			anchoAnaerobios = FacesUtils.checkDouble(txtAncho);
		}
		// Largo anaerobios
		if (anchoAnaerobios != null && relacionLargoAnchoAna != null) {
			double resultado = anchoAnaerobios * relacionLargoAnchoAna;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtLargo.setValue(resultadoRedondeado);
			largoAnaerobios = FacesUtils.checkDouble(txtLargo);
		}
		// Diametro
		if (areaFiltroM2 != null) {
			double resultado = Math.pow(areaFiltroM2 * Math.PI, 0.5);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDiametro.setValue(resultadoRedondeado);
			diametroAnaerobios = FacesUtils.checkDouble(txtDiametro);
		}
		// diametro m
		if (diametroAnaerobios != null) {
			double resultado = diametroAnaerobios;
			double resultadoRedondeado = Math.round(resultado);
			txtDiametroM.setValue(resultadoRedondeado);
			diametroMAnaerobios = FacesUtils.checkDouble(txtDiametroM);
		}
		// altura util
		if (alturaLecho != null && falsoFondo != null && bordeLibre != null) {
			double resultado = alturaLecho + falsoFondo + bordeLibre;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtAlturaUtilM.setValue(resultadoRedondeado);
			alturaUtilMAnaerobios = FacesUtils.checkDouble(txtAlturaUtilM);
		}
		// volumen requerido de medio filtrante
		if (volumenDeMaterialR != null) {
			Double resultado = volumenDeMaterialR;
			double resultadoRedondeado = Math.round(resultado);
			txtVolumenRequeridoDeMedioFiltranteM3.setValue(resultadoRedondeado);
			volumenRequeridoMedioFiltrante = FacesUtils.checkDouble(txtVolumenRequeridoDeMedioFiltranteM3);
		}
		// diametro m filtros
		if (diametroMAnaerobios != null) {
			txtDiametroMfiltro.setValue(diametroMAnaerobios);
		}
		// Altura total filtro
		if (espesorDeMuros != null && alturaUtilMAnaerobios != null && bordeLibre != null) {
			Double resultado = espesorDeMuros + alturaUtilMAnaerobios + bordeLibre;
			double resultadoRedondeado = Math.round(resultado);
			txtAlturaTotalM.setValue(resultadoRedondeado);
			alturaTotalFiltro = FacesUtils.checkDouble(txtAlturaTotalM);
		}
		
		//calculo area
		if(distanciaLinderosArea != null && anchoAnaerobios != null && largoAnaerobios != null) {
			Double resultado = (anchoAnaerobios+distanciaLinderosArea)*(largoAnaerobios+distanciaLinderosArea);
			double resultadoRedondeado = Math.round(resultado);
			calculoAreafinal = (resultadoRedondeado);
			calculoArea = resultadoRedondeado;
		}
	}
	
	//filtro
	public void action_ConsultarDatos() throws Exception {

		String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

		if (tipoTecno == null) {
			tipoTecno = "";
		}

		if (tipoTecno != null) {

			long totalRegistros = 0;
			data = businessDelegator2View.getDataTratamientoAguaAnaerobiosByFiltros(tipoTecno);

			if (data != null && data.size() > 0) {

				for (TecnologiaTratamientoAguaAnaerobiosDTO data1 : data) {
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
		Double anchoAnaerobios = FacesUtils.checkDouble(txtAncho);
		Double largoAnaerobios = FacesUtils.checkDouble(txtLargo);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double calculoArea = calculoAreafinal;
		Double alturaDeExca = FacesUtils.checkDouble(txtAlturaDeExcavacionM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtEspesorDeMurosM);
		Double espesorDeLosaInte = FacesUtils.checkDouble(txtEspesorDeLosaInferiorM);
		Double espesorDeLosaSupe = FacesUtils.checkDouble(txtEspesorDeLosaSuperiorM);
		Double alturaTotal = FacesUtils.checkDouble(txtAlturaTotalM);
		Double volumenDeMaterialReque = FacesUtils.checkDouble(txtVolumenDeMaterialRequerido);
		Double caudalMedioLs = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		
		//calculados
		Double excavacionAMaquinaHastaProfunReque = 0.0;
		Double rellenoConMaterialSeleSitioCompac90Por = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaInferior = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaSupe = 0.0;
		Double SuministroVaciadOConcretoEstructural4000PsiMuros = 0.0;
		
		if (dataDetalle != null && dataDetalle.size()>0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);
				dataDetalle = null;
			}
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "anaerobios");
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
					
					
					//Excavación a maquina hasta la profundidad requerida
					if (data.getCodigo().equals("AN1.01") && anchoAnaerobios != null && largoAnaerobios != null && alturaDeExca != null) {
						
						cantidad = (anchoAnaerobios+0.5)*(largoAnaerobios+0.5)*alturaDeExca;
						excavacionAMaquinaHastaProfunReque = cantidad;
					}
					
					//Relleno con material seleccionado del sitio compactado al 90% PM
					if (data.getCodigo().equals("AN1.02") && excavacionAMaquinaHastaProfunReque != null ) {
						
						cantidad = 0.12*excavacionAMaquinaHastaProfunReque;
						rellenoConMaterialSeleSitioCompac90Por = cantidad;
					}
					
					//Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("AN1.03") && excavacionAMaquinaHastaProfunReque != null && rellenoConMaterialSeleSitioCompac90Por != null) {
						
						cantidad = (excavacionAMaquinaHastaProfunReque - rellenoConMaterialSeleSitioCompac90Por)/0.9;
						
					}
					
					//Suministro y colocación de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("AN1.04") && excavacionAMaquinaHastaProfunReque != null && alturaDeExca != null) {
						
						cantidad = 0.2*excavacionAMaquinaHastaProfunReque/alturaDeExca;
						
					}
					
					//Suministro y vaciado de concreto simple para solado 
					if (data.getCodigo().equals("AN1.05") && espesorDeMuros != null && anchoAnaerobios != null && largoAnaerobios != null  && numeroDeUnidad != null) {
						
						Double d32 = anchoAnaerobios;
						Double d33 = largoAnaerobios;
						Double d21 = numeroDeUnidad;
						Double d49 = espesorDeMuros;
						cantidad = 0.5*((d32*d21/2+d49*d21/2)*(d33+2*d49));
						
					}
					
					//Suministro y vaciado de concreto estructural 4000 Psi   Losa inferior
					if (data.getCodigo().equals("AN1.06") && espesorDeLosaInte != null && anchoAnaerobios != null && largoAnaerobios != null && espesorDeMuros != null) {
						
						cantidad = (anchoAnaerobios+2*espesorDeMuros)*(largoAnaerobios+2*espesorDeMuros)*espesorDeLosaInte;
						SuministroVaciadoConcretoEstructural4000PsiLosaInferior = cantidad;
					}
					
					//Suministro y vaciado de concreto estructural 4000 Psi   Losa inferior
					if (data.getCodigo().equals("AN1.07") && espesorDeLosaSupe != null && anchoAnaerobios != null && largoAnaerobios != null && espesorDeMuros != null) {
						
						cantidad = (anchoAnaerobios+2*espesorDeMuros)*(largoAnaerobios+2*espesorDeMuros)*espesorDeLosaSupe;
						SuministroVaciadoConcretoEstructural4000PsiLosaSupe = cantidad;
					}
					
					//Suministro y vaciado de concreto estructural 4000 Psi   Muros
					if (data.getCodigo().equals("AN1.08") && alturaTotal != null && anchoAnaerobios != null && largoAnaerobios != null && espesorDeMuros != null) {
						
						cantidad = (alturaTotal*(2*(alturaTotal+2*espesorDeMuros)+2*(largoAnaerobios+2*espesorDeMuros))*espesorDeMuros);
						SuministroVaciadOConcretoEstructural4000PsiMuros = cantidad;
					}
					
					//Suministro, corte, figuración y colocación de acero de refuerzo
					if (data.getCodigo().equals("AN1.09") && SuministroVaciadoConcretoEstructural4000PsiLosaInferior != null && SuministroVaciadOConcretoEstructural4000PsiMuros != null && SuministroVaciadoConcretoEstructural4000PsiLosaSupe != null) {
						
						cantidad = 110*(SuministroVaciadoConcretoEstructural4000PsiLosaInferior+SuministroVaciadOConcretoEstructural4000PsiMuros+SuministroVaciadoConcretoEstructural4000PsiLosaSupe);
						
					}
					
					//Impermeabilización de estructuras con SIKAGUARD 63 o similar.
					if (data.getCodigo().equals("AN1.10") && alturaTotal != null && espesorDeMuros != null && SuministroVaciadOConcretoEstructural4000PsiMuros != null) {
						
						cantidad = 2*(SuministroVaciadOConcretoEstructural4000PsiMuros/(espesorDeMuros*alturaTotal));
						
					}
					
					// Suministro e instalación de material filtrante 
					
					if (data.getCodigo().equals("AN1.11") && volumenDeMaterialReque != null ) {
						
						cantidad = volumenDeMaterialReque;
						
					}
					
					//Suministro en obra e instalación de escalera metálica para acceso
					
					if (data.getCodigo().equals("AN1.12")) {
						
						cantidad = 4.0;
						
					}
					
					//Obra hidrosanitaria

					//Tubería distribución 6
					
					if (data.getCodigo().equals("AN2.1")&& anchoAnaerobios != null && largoAnaerobios != null) {
						
						cantidad = (anchoAnaerobios/0.5)*largoAnaerobios;
						
					}
					
					//Vertedero fibra de vidrio recolector
					if (data.getCodigo().equals("AN2.2")&& anchoAnaerobios != null && largoAnaerobios != null) {
						
						cantidad = (anchoAnaerobios/1)*largoAnaerobios;
						
					}
					
					//Tubería de alimentación 8"
					if (data.getCodigo().equals("AN2.3")&& anchoAnaerobios != null) {
						
						cantidad = anchoAnaerobios;
						
					}
					
					//Tubería de interconexión 10" aligerada
					if (data.getCodigo().equals("AN2.4")&& largoAnaerobios != null) {
						
						cantidad = 3*largoAnaerobios;
						
					}
					
					//OBRA ARQUITECTÓNICA
					
					//Unidad de operaciones
					if (data.getCodigo().equals("AN3.1")) {
						
						cantidad = 0.0;
						
					}
					
					//Cerramiento
					if (data.getCodigo().equals("AN3.2")&& calculoArea != null) {
						
						cantidad = 4.0*Math.pow(calculoArea,0.5);
						
					}
					
					//Empradización
					if (data.getCodigo().equals("AN3.3")&& calculoArea != null && anchoAnaerobios != null && espesorDeMuros != null) {
						
						cantidad = calculoArea-Math.pow(anchoAnaerobios+espesorDeMuros,2);
						
					}
					
					//obra electrica
					
					//sistema de bombeo
					
					if (data.getCodigo().equals("AN4.1")) {
						
						cantidad = 0.0;
						
					}
					
					//unidad de operaciones
					
					if (data.getCodigo().equals("AN4.2")) {
						
						cantidad = 0.0;
						
					}
					
					//Alumbrado externo
					
					if (data.getCodigo().equals("AN4.3")&& calculoArea != null && anchoAnaerobios != null && espesorDeMuros != null) {
						
					
						        double D5 = numeroDeUnidad;
						        double D6 = caudalMedioLs;

						        double resultado;
						        
						        if ((D6 / 90) < 1) {
						            resultado = 1.1 / (D5 * 4);
						        } else if ((D6 / 90) < 2) {
						            resultado = 1.2 / (D5 * 3);
						        } else if ((D6 / 90) < 3) {
						            resultado = 1.4 / (D5 * 2);
						        } else if ((D6 / 90) < 4) {
						            resultado = 1.6 / D5;
						        } else if ((D6 / 90) < 5) {
						            resultado = (D6 / 90) / D5;
						        } else if ((D6 / 90) < 6) {
						            resultado = (D6 / 90) / D5;
						        } else {
						            resultado = (D6 / 90) / D5;
						        }
						        
						        
						
						cantidad = resultado;
						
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
