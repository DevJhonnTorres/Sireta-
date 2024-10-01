package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaUasbcircuDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputnumber.InputNumber;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.event.CellEditEvent;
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
public class TecnologiaTratamientoAguaUasbcircuView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaUasbcircuView.class);

	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;
	private int activeTapIndex = 0;

	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetalle() {
		return dataDetalle;
	}

	public void setDataDetalle(List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) {
		this.dataDetalle = dataDetalle;
	}

	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	private InputText txtTotalRegistros;
	private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
	private InputText alternativaStdId;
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
	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputNumber txtPorcenAdministracion;
	private InputNumber txtPorcenImprevistos;
	private InputNumber txtPorcenIvaSobreUtilidad;
	private InputNumber txtPorcenUtilidad;
	private InputNumber txtSubtotalCostoOcv;
	private InputNumber txtSubtotalCostoOcvAdministracion;
	private InputNumber txtSubtotalCostoOcvImprevistos;
	private InputNumber txtSubtotalCostoOcvIvaEquipos;
	private InputNumber txtSubtotalCostoOcvIvaSobreUtilidad;
	private InputNumber txtSubtotalCostoOcvUtilidad;
	private InputNumber txtSubtotalRecursos;
	private SelectOneMenu txtTipoTecnologia;
	private InputNumber txtTotalCostoOcvPrimerAnio;
	private InputNumber txtTotalCostoOcvPrimerProyectado;
	private InputText txtUasbDboEfluenteMgL;
	private InputText txtUasbDqoEfluenteMgL;
	private InputText txtUasbRemocionDboporcen;
	private InputText txtUasbRemocionDqoporcen;
	private InputText txtUasbSstEfluenteMgL;
	private InputText txtUasbapccColiformesFecalesPercapita;
	private InputText txtUasbapccDbo5PercapitaKgHab;
	private InputText txtUasbapccDqoPercapitaKgHab;
	private InputText txtUasbapccEColiPercapitaUfcHab;
	private InputText txtUasbapccHuevosDeHelmintosPercapita;
	private InputText txtUasbapccNitrogenoTotalPercapitaKg;
	private InputText txtUasbapccSstPercapitaKgHab;
	private InputText txtUasbapccSulfatosPercapitaKgHab;
	private InputText txtUasbccdDbo5AfluenteKgDia;
	private InputText txtUasbccdDqoAfluenteKgDia;
	private InputText txtUasbccdSstAfluenteKgDia;
	private InputText txtUasbccdTaTemperaturaAmbienteOc;
	private InputText txtUasbccdTitemperaturaAfluenteOc;
	private InputText txtUasbcdaColiformesFecalesUfc100Ml;
	private InputText txtUasbcdaDboMgl;
	private InputText txtUasbcdaDqoMgl;
	private InputText txtUasbcdaEColiUfc100Ml;
	private InputText txtUasbcdaHuevosDeHelmintosHuevosLitro;
	private InputText txtUasbcdaNitogenoTotalMgl;
	private InputText txtUasbcdaSstMgl;
	private InputText txtUasbcdaSulfatosMgl;
	private InputText txtUasbcirAlturaDeExcavacionM;
	private InputText txtUasbcirAlturaTotalM;
	private InputText txtUasbcirAlturaUtilM;
	private InputText txtUasbcirDiametroInteriorM;
	private InputText txtUasbcirEspesorDeLosaM;
	private InputText txtUasbcirEspesorDeMurosM;
	private InputText txtUasbcirL1M;
	private InputText txtUasbdatosCaudalDeCadaReactorLs;
	private InputText txtUasbdatosCaudalDeDisenioLs;
	private InputText txtUasbdatosCaudalMaximoLs;
	private InputText txtUasbdatosCaudalMedioLs;
	private InputText txtUasbdatosDboMgL;
	private InputText txtUasbdatosDqoMgL;
	private InputText txtUasbdatosNumeroDeUnidades;
	private InputText txtUasbdatosSstMgL;
	private InputText txtUasbdimenAlturaM;
	private InputText txtUasbdimenAnchoM;
	private InputText txtUasbdimenAreaM2;
	private InputText txtUasbdimenCargaOrganicaKgdqo;
	private InputText txtUasbdimenDiametroM;
	private InputText txtUasbdimenLargoM;
	private InputText txtUasbdimenRelacionLb;
	private InputText txtUasbdimenTiempoRetencionH;
	private InputText txtUasbdimenVelocidadMh;
	private InputText txtUasbdimenVolumenM3;
	private InputText txtUsruAlturaTotalM;
	private InputText txtUsruAlturaUtilM;
	private InputText txtUsruDistanciaALinderosM;
	private InputText txtUsruEspesorDeLosaM;
	private InputText txtUsruEspesorDeMurosM;
	private InputText txtUsruL1M;
	private InputText txtUsruProfundidadDeExcavacionM;
	private InputText txtUsuarioDigitacion;
	private InputText txtTecnologiaTratamientoAguaId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<TecnologiaTratamientoAguaUasbcircuDTO> data;
	private TecnologiaTratamientoAguaUasbcircuDTO selectedTecnologiaTratamientoAguaUasbcircu;
	private TecnologiaTratamientoAguaUasbcircu entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;
	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public TecnologiaTratamientoAguaUasbcircuView() {
		super();
	}

	public void rowEventListener(RowEditEvent e) {
		try {
			TecnologiaTratamientoAguaUasbcircuDTO tecnologiaTratamientoAguaUasbcircuDTO = (TecnologiaTratamientoAguaUasbcircuDTO) e
					.getObject();

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcColiformesFecalesPercapitaUfchabdia());

			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}

			txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcDbo5PercapitaKghabdia());

			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}

			txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcDqoPercapitaKghabdia());

			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}

			txtApdcEcoliPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcEcoliPercapitaUfchabdia());

			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}

			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcHuevosHelmintosPercapitaHuevosl());

			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcNitrogenoTotalPercapitaKghabdia());

			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}

			txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcSstPercapitaKghabdia());

			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}

			txtApdcSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getApdcSulfatosPercapitaKghabdia());

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCaudalMaximoMensual());

			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}

			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCcddDbo5AfluenteKgdia());

			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}

			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCcddDqoAfluenteKgdia());

			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}

			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCcddSstAfluenteKgdia());

			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}

			txtCcddTaTemperaturaAmbienteoc
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCcddTaTemperaturaAmbienteoc());

			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}

			txtCcddTitemperaturaAfluenteoc
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCcddTitemperaturaAfluenteoc());

			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}

			txtCdaColiformesFecalesUfc100ml
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaColiformesFecalesUfc100ml());

			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}

			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaDbomgl());

			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}

			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaDqomlg());

			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}

			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaEcoliUfc100Ml());

			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaHuevosDeHelmintosHuevoslitro());

			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}

			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaNitrogenoTotalmgl());

			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}

			txtCdaPh.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaPh());

			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}

			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaSstmgl());

			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}

			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaSulfatosmgl());

			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}

			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCdaTemperatura());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getCompania());

			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}

			txtDdAniocenso.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdAniocenso());

			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}

			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdAreaComercial());

			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}

			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdAreaIndustrial());

			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}

			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdAreaInfiltracionHas());

			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}

			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdAreaInstitucionales());

			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}

			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalDeAguasResidualesComerciales());

			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}

			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalDeAguasResidualesDomesticas());

			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}

			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalDeAguasResidualesIndustriales());

			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalDeAguasResidualesInstitucionales());

			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}

			txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalDeInfiltracionLs());

			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}

			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCaudalTotalDeAguasResiduales());

			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}

			txtDdCenso2018.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCenso2018());

			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}

			txtDdCoberturaDeAlcantarillado
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdCoberturaDeAlcantarillado());

			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}

			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdDotacionNeta());

			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}

			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdFactorDeRetorno());

			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					tecnologiaTratamientoAguaUasbcircuDTO.getDdFactorProduccionDeAguasResidualesComerciales());

			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					tecnologiaTratamientoAguaUasbcircuDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					tecnologiaTratamientoAguaUasbcircuDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}

			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdInfiltracionLshas());

			if (txtDdMunicipio == null) {
				txtDdMunicipio = new SelectOneMenu();
			}

			txtDdMunicipio.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdMunicipio());

			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}

			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdNumeroDeHabitantesPorVivienda());

			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}

			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdNumeroDeUsuarios());

			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}

			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdPeriodoDeDisenio());

			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}

			txtDdPlanta.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdPlanta());

			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}

			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdPoblacionActual());

			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}

			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdPoblacionEsperada());

			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}

			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdQmedioLs());

			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}

			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdTasaGeometrica());

			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}

			txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcCaudalDeCadaReactor());

			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}

			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcCaudalDeDiseniols());

			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}

			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcCaudalMaximols());

			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}

			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcCaudalMediols());

			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}

			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcDboMgl());

			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}

			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcDqoMgl());

			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}

			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcNumeroDeUnidades());

			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}

			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getDdcSstMgl());

			if (txtEstado == null) {
				txtEstado = new InputText();
			}

			txtEstado.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getEstado());

			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFmmCalcu());

			if (txtPorcenAdministracion == null) {
				txtPorcenAdministracion = new InputNumber();
			}

			txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getPorcenAdministracion());

			if (txtPorcenImprevistos == null) {
				txtPorcenImprevistos = new InputNumber();
			}

			txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getPorcenImprevistos());

			if (txtPorcenIvaSobreUtilidad == null) {
				txtPorcenIvaSobreUtilidad = new InputNumber();
			}

			txtPorcenIvaSobreUtilidad.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getPorcenIvaSobreUtilidad());

			if (txtPorcenUtilidad == null) {
				txtPorcenUtilidad = new InputNumber();
			}

			txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getPorcenUtilidad());

			if (txtSubtotalCostoOcv == null) {
				txtSubtotalCostoOcv = new InputNumber();
			}

			txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcv());

			if (txtSubtotalCostoOcvAdministracion == null) {
				txtSubtotalCostoOcvAdministracion = new InputNumber();
			}

			txtSubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcvAdministracion());

			if (txtSubtotalCostoOcvImprevistos == null) {
				txtSubtotalCostoOcvImprevistos = new InputNumber();
			}

			txtSubtotalCostoOcvImprevistos
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcvImprevistos());

			if (txtSubtotalCostoOcvIvaEquipos == null) {
				txtSubtotalCostoOcvIvaEquipos = new InputNumber();
			}

			txtSubtotalCostoOcvIvaEquipos
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcvIvaEquipos());

			if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
				txtSubtotalCostoOcvIvaSobreUtilidad = new InputNumber();
			}

			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcvIvaSobreUtilidad());

			if (txtSubtotalCostoOcvUtilidad == null) {
				txtSubtotalCostoOcvUtilidad = new InputNumber();
			}

			txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalCostoOcvUtilidad());

			if (txtSubtotalRecursos == null) {
				txtSubtotalRecursos = new InputNumber();
			}

			txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getSubtotalRecursos());

			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}

			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getTipoTecnologia());

			if (txtTotalCostoOcvPrimerAnio == null) {
				txtTotalCostoOcvPrimerAnio = new InputNumber();
			}

			txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getTotalCostoOcvPrimerAnio());

			if (txtTotalCostoOcvPrimerProyectado == null) {
				txtTotalCostoOcvPrimerProyectado = new InputNumber();
			}

			txtTotalCostoOcvPrimerProyectado
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getTotalCostoOcvPrimerProyectado());

			if (txtUasbDboEfluenteMgL == null) {
				txtUasbDboEfluenteMgL = new InputText();
			}

			txtUasbDboEfluenteMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbDboEfluenteMgL());

			if (txtUasbDqoEfluenteMgL == null) {
				txtUasbDqoEfluenteMgL = new InputText();
			}

			txtUasbDqoEfluenteMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbDqoEfluenteMgL());

			if (txtUasbRemocionDboporcen == null) {
				txtUasbRemocionDboporcen = new InputText();
			}

			txtUasbRemocionDboporcen.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbRemocionDboporcen());

			if (txtUasbRemocionDqoporcen == null) {
				txtUasbRemocionDqoporcen = new InputText();
			}

			txtUasbRemocionDqoporcen.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbRemocionDqoporcen());

			if (txtUasbSstEfluenteMgL == null) {
				txtUasbSstEfluenteMgL = new InputText();
			}

			txtUasbSstEfluenteMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbSstEfluenteMgL());

			if (txtUasbapccColiformesFecalesPercapita == null) {
				txtUasbapccColiformesFecalesPercapita = new InputText();
			}

			txtUasbapccColiformesFecalesPercapita
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccColiformesFecalesPercapita());

			if (txtUasbapccDbo5PercapitaKgHab == null) {
				txtUasbapccDbo5PercapitaKgHab = new InputText();
			}

			txtUasbapccDbo5PercapitaKgHab
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccDbo5PercapitaKgHab());

			if (txtUasbapccDqoPercapitaKgHab == null) {
				txtUasbapccDqoPercapitaKgHab = new InputText();
			}

			txtUasbapccDqoPercapitaKgHab.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccDqoPercapitaKgHab());

			if (txtUasbapccEColiPercapitaUfcHab == null) {
				txtUasbapccEColiPercapitaUfcHab = new InputText();
			}

			txtUasbapccEColiPercapitaUfcHab
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccEColiPercapitaUfcHab());

			if (txtUasbapccHuevosDeHelmintosPercapita == null) {
				txtUasbapccHuevosDeHelmintosPercapita = new InputText();
			}

			txtUasbapccHuevosDeHelmintosPercapita
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccHuevosDeHelmintosPercapita());

			if (txtUasbapccNitrogenoTotalPercapitaKg == null) {
				txtUasbapccNitrogenoTotalPercapitaKg = new InputText();
			}

			txtUasbapccNitrogenoTotalPercapitaKg
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccNitrogenoTotalPercapitaKg());

			if (txtUasbapccSstPercapitaKgHab == null) {
				txtUasbapccSstPercapitaKgHab = new InputText();
			}

			txtUasbapccSstPercapitaKgHab.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccSstPercapitaKgHab());

			if (txtUasbapccSulfatosPercapitaKgHab == null) {
				txtUasbapccSulfatosPercapitaKgHab = new InputText();
			}

			txtUasbapccSulfatosPercapitaKgHab
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbapccSulfatosPercapitaKgHab());

			if (txtUasbccdDbo5AfluenteKgDia == null) {
				txtUasbccdDbo5AfluenteKgDia = new InputText();
			}

			txtUasbccdDbo5AfluenteKgDia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbccdDbo5AfluenteKgDia());

			if (txtUasbccdDqoAfluenteKgDia == null) {
				txtUasbccdDqoAfluenteKgDia = new InputText();
			}

			txtUasbccdDqoAfluenteKgDia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbccdDqoAfluenteKgDia());

			if (txtUasbccdSstAfluenteKgDia == null) {
				txtUasbccdSstAfluenteKgDia = new InputText();
			}

			txtUasbccdSstAfluenteKgDia.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbccdSstAfluenteKgDia());

			if (txtUasbccdTaTemperaturaAmbienteOc == null) {
				txtUasbccdTaTemperaturaAmbienteOc = new InputText();
			}

			txtUasbccdTaTemperaturaAmbienteOc
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbccdTaTemperaturaAmbienteOc());

			if (txtUasbccdTitemperaturaAfluenteOc == null) {
				txtUasbccdTitemperaturaAfluenteOc = new InputText();
			}

			txtUasbccdTitemperaturaAfluenteOc
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbccdTitemperaturaAfluenteOc());

			if (txtUasbcdaColiformesFecalesUfc100Ml == null) {
				txtUasbcdaColiformesFecalesUfc100Ml = new InputText();
			}

			txtUasbcdaColiformesFecalesUfc100Ml
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaColiformesFecalesUfc100Ml());

			if (txtUasbcdaDboMgl == null) {
				txtUasbcdaDboMgl = new InputText();
			}

			txtUasbcdaDboMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaDboMgl());

			if (txtUasbcdaDqoMgl == null) {
				txtUasbcdaDqoMgl = new InputText();
			}

			txtUasbcdaDqoMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaDqoMgl());

			if (txtUasbcdaEColiUfc100Ml == null) {
				txtUasbcdaEColiUfc100Ml = new InputText();
			}

			txtUasbcdaEColiUfc100Ml.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaEColiUfc100Ml());

			if (txtUasbcdaHuevosDeHelmintosHuevosLitro == null) {
				txtUasbcdaHuevosDeHelmintosHuevosLitro = new InputText();
			}

			txtUasbcdaHuevosDeHelmintosHuevosLitro
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaHuevosDeHelmintosHuevosLitro());

			if (txtUasbcdaNitogenoTotalMgl == null) {
				txtUasbcdaNitogenoTotalMgl = new InputText();
			}

			txtUasbcdaNitogenoTotalMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaNitogenoTotalMgl());

			if (txtUasbcdaSstMgl == null) {
				txtUasbcdaSstMgl = new InputText();
			}

			txtUasbcdaSstMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaSstMgl());

			if (txtUasbcdaSulfatosMgl == null) {
				txtUasbcdaSulfatosMgl = new InputText();
			}

			txtUasbcdaSulfatosMgl.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcdaSulfatosMgl());

			if (txtUasbcirAlturaDeExcavacionM == null) {
				txtUasbcirAlturaDeExcavacionM = new InputText();
			}

			txtUasbcirAlturaDeExcavacionM
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirAlturaDeExcavacionM());

			if (txtUasbcirAlturaTotalM == null) {
				txtUasbcirAlturaTotalM = new InputText();
			}

			txtUasbcirAlturaTotalM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirAlturaTotalM());

			if (txtUasbcirAlturaUtilM == null) {
				txtUasbcirAlturaUtilM = new InputText();
			}

			txtUasbcirAlturaUtilM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirAlturaUtilM());

			if (txtUasbcirDiametroInteriorM == null) {
				txtUasbcirDiametroInteriorM = new InputText();
			}

			txtUasbcirDiametroInteriorM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirDiametroInteriorM());

			if (txtUasbcirEspesorDeLosaM == null) {
				txtUasbcirEspesorDeLosaM = new InputText();
			}

			txtUasbcirEspesorDeLosaM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirEspesorDeLosaM());

			if (txtUasbcirEspesorDeMurosM == null) {
				txtUasbcirEspesorDeMurosM = new InputText();
			}

			txtUasbcirEspesorDeMurosM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirEspesorDeMurosM());

			if (txtUasbcirL1M == null) {
				txtUasbcirL1M = new InputText();
			}

			txtUasbcirL1M.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbcirL1M());

			if (txtUasbdatosCaudalDeCadaReactorLs == null) {
				txtUasbdatosCaudalDeCadaReactorLs = new InputText();
			}

			txtUasbdatosCaudalDeCadaReactorLs
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosCaudalDeCadaReactorLs());

			if (txtUasbdatosCaudalDeDisenioLs == null) {
				txtUasbdatosCaudalDeDisenioLs = new InputText();
			}

			txtUasbdatosCaudalDeDisenioLs
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosCaudalDeDisenioLs());

			if (txtUasbdatosCaudalMaximoLs == null) {
				txtUasbdatosCaudalMaximoLs = new InputText();
			}

			txtUasbdatosCaudalMaximoLs.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosCaudalMaximoLs());

			if (txtUasbdatosCaudalMedioLs == null) {
				txtUasbdatosCaudalMedioLs = new InputText();
			}

			txtUasbdatosCaudalMedioLs.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosCaudalMedioLs());

			if (txtUasbdatosDboMgL == null) {
				txtUasbdatosDboMgL = new InputText();
			}

			txtUasbdatosDboMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosDboMgL());

			if (txtUasbdatosDqoMgL == null) {
				txtUasbdatosDqoMgL = new InputText();
			}

			txtUasbdatosDqoMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosDqoMgL());

			if (txtUasbdatosNumeroDeUnidades == null) {
				txtUasbdatosNumeroDeUnidades = new InputText();
			}

			txtUasbdatosNumeroDeUnidades.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosNumeroDeUnidades());

			if (txtUasbdatosSstMgL == null) {
				txtUasbdatosSstMgL = new InputText();
			}

			txtUasbdatosSstMgL.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdatosSstMgL());

			if (txtUasbdimenAlturaM == null) {
				txtUasbdimenAlturaM = new InputText();
			}

			txtUasbdimenAlturaM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenAlturaM());

			if (txtUasbdimenAnchoM == null) {
				txtUasbdimenAnchoM = new InputText();
			}

			txtUasbdimenAnchoM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenAnchoM());

			if (txtUasbdimenAreaM2 == null) {
				txtUasbdimenAreaM2 = new InputText();
			}

			txtUasbdimenAreaM2.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenAreaM2());

			if (txtUasbdimenCargaOrganicaKgdqo == null) {
				txtUasbdimenCargaOrganicaKgdqo = new InputText();
			}

			txtUasbdimenCargaOrganicaKgdqo
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenCargaOrganicaKgdqo());

			if (txtUasbdimenDiametroM == null) {
				txtUasbdimenDiametroM = new InputText();
			}

			txtUasbdimenDiametroM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenDiametroM());

			if (txtUasbdimenLargoM == null) {
				txtUasbdimenLargoM = new InputText();
			}

			txtUasbdimenLargoM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenLargoM());

			if (txtUasbdimenRelacionLb == null) {
				txtUasbdimenRelacionLb = new InputText();
			}

			txtUasbdimenRelacionLb.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenRelacionLb());

			if (txtUasbdimenTiempoRetencionH == null) {
				txtUasbdimenTiempoRetencionH = new InputText();
			}

			txtUasbdimenTiempoRetencionH.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenTiempoRetencionH());

			if (txtUasbdimenVelocidadMh == null) {
				txtUasbdimenVelocidadMh = new InputText();
			}

			txtUasbdimenVelocidadMh.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenVelocidadMh());

			if (txtUasbdimenVolumenM3 == null) {
				txtUasbdimenVolumenM3 = new InputText();
			}

			txtUasbdimenVolumenM3.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUasbdimenVolumenM3());

			if (txtUsruAlturaTotalM == null) {
				txtUsruAlturaTotalM = new InputText();
			}

			txtUsruAlturaTotalM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruAlturaTotalM());

			if (txtUsruAlturaUtilM == null) {
				txtUsruAlturaUtilM = new InputText();
			}

			txtUsruAlturaUtilM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruAlturaUtilM());

			if (txtUsruDistanciaALinderosM == null) {
				txtUsruDistanciaALinderosM = new InputText();
			}

			txtUsruDistanciaALinderosM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruDistanciaALinderosM());

			if (txtUsruEspesorDeLosaM == null) {
				txtUsruEspesorDeLosaM = new InputText();
			}

			txtUsruEspesorDeLosaM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruEspesorDeLosaM());

			if (txtUsruEspesorDeMurosM == null) {
				txtUsruEspesorDeMurosM = new InputText();
			}

			txtUsruEspesorDeMurosM.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruEspesorDeMurosM());

			if (txtUsruL1M == null) {
				txtUsruL1M = new InputText();
			}

			txtUsruL1M.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruL1M());

			if (txtUsruProfundidadDeExcavacionM == null) {
				txtUsruProfundidadDeExcavacionM = new InputText();
			}

			txtUsruProfundidadDeExcavacionM
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsruProfundidadDeExcavacionM());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getUsuarioDigitacion());

			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}

			txtTecnologiaTratamientoAguaId
					.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getTecnologiaTratamientoAguaId());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(tecnologiaTratamientoAguaUasbcircuDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAguaUasbcircu = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedTecnologiaTratamientoAguaUasbcircu = null;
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

		if (txtUasbDboEfluenteMgL != null) {
			txtUasbDboEfluenteMgL.setValue(null);
			txtUasbDboEfluenteMgL.setDisabled(true);
		}

		if (txtUasbDqoEfluenteMgL != null) {
			txtUasbDqoEfluenteMgL.setValue(null);
			txtUasbDqoEfluenteMgL.setDisabled(true);
		}

		if (txtUasbRemocionDboporcen != null) {
			txtUasbRemocionDboporcen.setValue(null);
			txtUasbRemocionDboporcen.setDisabled(true);
		}

		if (txtUasbRemocionDqoporcen != null) {
			txtUasbRemocionDqoporcen.setValue(null);
			txtUasbRemocionDqoporcen.setDisabled(true);
		}

		if (txtUasbSstEfluenteMgL != null) {
			txtUasbSstEfluenteMgL.setValue(null);
			txtUasbSstEfluenteMgL.setDisabled(true);
		}

		if (txtUasbapccColiformesFecalesPercapita != null) {
			txtUasbapccColiformesFecalesPercapita.setValue(null);
			txtUasbapccColiformesFecalesPercapita.setDisabled(true);
		}

		if (txtUasbapccDbo5PercapitaKgHab != null) {
			txtUasbapccDbo5PercapitaKgHab.setValue(null);
			txtUasbapccDbo5PercapitaKgHab.setDisabled(true);
		}

		if (txtUasbapccDqoPercapitaKgHab != null) {
			txtUasbapccDqoPercapitaKgHab.setValue(null);
			txtUasbapccDqoPercapitaKgHab.setDisabled(true);
		}

		if (txtUasbapccEColiPercapitaUfcHab != null) {
			txtUasbapccEColiPercapitaUfcHab.setValue(null);
			txtUasbapccEColiPercapitaUfcHab.setDisabled(true);
		}

		if (txtUasbapccHuevosDeHelmintosPercapita != null) {
			txtUasbapccHuevosDeHelmintosPercapita.setValue(null);
			txtUasbapccHuevosDeHelmintosPercapita.setDisabled(true);
		}

		if (txtUasbapccNitrogenoTotalPercapitaKg != null) {
			txtUasbapccNitrogenoTotalPercapitaKg.setValue(null);
			txtUasbapccNitrogenoTotalPercapitaKg.setDisabled(true);
		}

		if (txtUasbapccSstPercapitaKgHab != null) {
			txtUasbapccSstPercapitaKgHab.setValue(null);
			txtUasbapccSstPercapitaKgHab.setDisabled(true);
		}

		if (txtUasbapccSulfatosPercapitaKgHab != null) {
			txtUasbapccSulfatosPercapitaKgHab.setValue(null);
			txtUasbapccSulfatosPercapitaKgHab.setDisabled(true);
		}

		if (txtUasbccdDbo5AfluenteKgDia != null) {
			txtUasbccdDbo5AfluenteKgDia.setValue(null);
			txtUasbccdDbo5AfluenteKgDia.setDisabled(true);
		}

		if (txtUasbccdDqoAfluenteKgDia != null) {
			txtUasbccdDqoAfluenteKgDia.setValue(null);
			txtUasbccdDqoAfluenteKgDia.setDisabled(true);
		}

		if (txtUasbccdSstAfluenteKgDia != null) {
			txtUasbccdSstAfluenteKgDia.setValue(null);
			txtUasbccdSstAfluenteKgDia.setDisabled(true);
		}

		if (txtUasbccdTaTemperaturaAmbienteOc != null) {
			txtUasbccdTaTemperaturaAmbienteOc.setValue(null);
			txtUasbccdTaTemperaturaAmbienteOc.setDisabled(true);
		}

		if (txtUasbccdTitemperaturaAfluenteOc != null) {
			txtUasbccdTitemperaturaAfluenteOc.setValue(null);
			txtUasbccdTitemperaturaAfluenteOc.setDisabled(true);
		}

		if (txtUasbcdaColiformesFecalesUfc100Ml != null) {
			txtUasbcdaColiformesFecalesUfc100Ml.setValue(null);
			txtUasbcdaColiformesFecalesUfc100Ml.setDisabled(true);
		}

		if (txtUasbcdaDboMgl != null) {
			txtUasbcdaDboMgl.setValue(null);
			txtUasbcdaDboMgl.setDisabled(true);
		}

		if (txtUasbcdaDqoMgl != null) {
			txtUasbcdaDqoMgl.setValue(null);
			txtUasbcdaDqoMgl.setDisabled(true);
		}

		if (txtUasbcdaEColiUfc100Ml != null) {
			txtUasbcdaEColiUfc100Ml.setValue(null);
			txtUasbcdaEColiUfc100Ml.setDisabled(true);
		}

		if (txtUasbcdaHuevosDeHelmintosHuevosLitro != null) {
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setValue(null);
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setDisabled(true);
		}

		if (txtUasbcdaNitogenoTotalMgl != null) {
			txtUasbcdaNitogenoTotalMgl.setValue(null);
			txtUasbcdaNitogenoTotalMgl.setDisabled(true);
		}

		if (txtUasbcdaSstMgl != null) {
			txtUasbcdaSstMgl.setValue(null);
			txtUasbcdaSstMgl.setDisabled(true);
		}

		if (txtUasbcdaSulfatosMgl != null) {
			txtUasbcdaSulfatosMgl.setValue(null);
			txtUasbcdaSulfatosMgl.setDisabled(true);
		}

		if (txtUasbcirAlturaDeExcavacionM != null) {
			txtUasbcirAlturaDeExcavacionM.setValue(null);
			txtUasbcirAlturaDeExcavacionM.setDisabled(false);
		}

		if (txtUasbcirAlturaTotalM != null) {
			txtUasbcirAlturaTotalM.setValue(null);
			txtUasbcirAlturaTotalM.setDisabled(true);
		}

		if (txtUasbcirAlturaUtilM != null) {
			txtUasbcirAlturaUtilM.setValue(null);
			txtUasbcirAlturaUtilM.setDisabled(true);
		}

		if (txtUasbcirDiametroInteriorM != null) {
			txtUasbcirDiametroInteriorM.setValue(null);
			txtUasbcirDiametroInteriorM.setDisabled(true);
		}

		if (txtUasbcirEspesorDeLosaM != null) {
			txtUasbcirEspesorDeLosaM.setValue(null);
			txtUasbcirEspesorDeLosaM.setDisabled(false);
		}

		if (txtUasbcirEspesorDeMurosM != null) {
			txtUasbcirEspesorDeMurosM.setValue(null);
			txtUasbcirEspesorDeMurosM.setDisabled(false);
		}

		if (txtUasbcirL1M != null) {
			txtUasbcirL1M.setValue(null);
			txtUasbcirL1M.setDisabled(true);
		}

		if (txtUasbdatosCaudalDeCadaReactorLs != null) {
			txtUasbdatosCaudalDeCadaReactorLs.setValue(null);
			txtUasbdatosCaudalDeCadaReactorLs.setDisabled(true);
		}

		if (txtUasbdatosCaudalDeDisenioLs != null) {
			txtUasbdatosCaudalDeDisenioLs.setValue(null);
			txtUasbdatosCaudalDeDisenioLs.setDisabled(true);
		}

		if (txtUasbdatosCaudalMaximoLs != null) {
			txtUasbdatosCaudalMaximoLs.setValue(null);
			txtUasbdatosCaudalMaximoLs.setDisabled(true);
		}

		if (txtUasbdatosCaudalMedioLs != null) {
			txtUasbdatosCaudalMedioLs.setValue(null);
			txtUasbdatosCaudalMedioLs.setDisabled(true);
		}

		if (txtUasbdatosDboMgL != null) {
			txtUasbdatosDboMgL.setValue(null);
			txtUasbdatosDboMgL.setDisabled(true);
		}

		if (txtUasbdatosDqoMgL != null) {
			txtUasbdatosDqoMgL.setValue(null);
			txtUasbdatosDqoMgL.setDisabled(true);
		}

		if (txtUasbdatosNumeroDeUnidades != null) {
			txtUasbdatosNumeroDeUnidades.setValue(null);
			txtUasbdatosNumeroDeUnidades.setDisabled(true);
		}

		if (txtUasbdatosSstMgL != null) {
			txtUasbdatosSstMgL.setValue(null);
			txtUasbdatosSstMgL.setDisabled(true);
		}

		if (txtUasbdimenAlturaM != null) {
			txtUasbdimenAlturaM.setValue(null);
			txtUasbdimenAlturaM.setDisabled(true);
		}

		if (txtUasbdimenAnchoM != null) {
			txtUasbdimenAnchoM.setValue(null);
			txtUasbdimenAnchoM.setDisabled(true);
		}

		if (txtUasbdimenAreaM2 != null) {
			txtUasbdimenAreaM2.setValue(null);
			txtUasbdimenAreaM2.setDisabled(true);
		}

		if (txtUasbdimenCargaOrganicaKgdqo != null) {
			txtUasbdimenCargaOrganicaKgdqo.setValue(null);
			txtUasbdimenCargaOrganicaKgdqo.setDisabled(false);
		}

		if (txtUasbdimenDiametroM != null) {
			txtUasbdimenDiametroM.setValue(null);
			txtUasbdimenDiametroM.setDisabled(true);
		}

		if (txtUasbdimenLargoM != null) {
			txtUasbdimenLargoM.setValue(null);
			txtUasbdimenLargoM.setDisabled(true);
		}

		if (txtUasbdimenRelacionLb != null) {
			txtUasbdimenRelacionLb.setValue(null);
			txtUasbdimenRelacionLb.setDisabled(false);
		}

		if (txtUasbdimenTiempoRetencionH != null) {
			txtUasbdimenTiempoRetencionH.setValue(null);
			txtUasbdimenTiempoRetencionH.setDisabled(true);
		}

		if (txtUasbdimenVelocidadMh != null) {
			txtUasbdimenVelocidadMh.setValue(null);
			txtUasbdimenVelocidadMh.setDisabled(false);
		}

		if (txtUasbdimenVolumenM3 != null) {
			txtUasbdimenVolumenM3.setValue(null);
			txtUasbdimenVolumenM3.setDisabled(true);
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
			txtUsruDistanciaALinderosM.setDisabled(false);
		}

		if (txtUsruEspesorDeLosaM != null) {
			txtUsruEspesorDeLosaM.setValue(null);
			txtUsruEspesorDeLosaM.setDisabled(false);
		}

		if (txtUsruEspesorDeMurosM != null) {
			txtUsruEspesorDeMurosM.setValue(null);
			txtUsruEspesorDeMurosM.setDisabled(false);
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
					? businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId)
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
			txtUasbDboEfluenteMgL.setDisabled(false);
			txtUasbDqoEfluenteMgL.setDisabled(false);
			txtUasbRemocionDboporcen.setDisabled(false);
			txtUasbRemocionDqoporcen.setDisabled(false);
			txtUasbSstEfluenteMgL.setDisabled(false);
			txtUasbapccColiformesFecalesPercapita.setDisabled(false);
			txtUasbapccDbo5PercapitaKgHab.setDisabled(false);
			txtUasbapccDqoPercapitaKgHab.setDisabled(false);
			txtUasbapccEColiPercapitaUfcHab.setDisabled(false);
			txtUasbapccHuevosDeHelmintosPercapita.setDisabled(false);
			txtUasbapccNitrogenoTotalPercapitaKg.setDisabled(false);
			txtUasbapccSstPercapitaKgHab.setDisabled(false);
			txtUasbapccSulfatosPercapitaKgHab.setDisabled(false);
			txtUasbccdDbo5AfluenteKgDia.setDisabled(false);
			txtUasbccdDqoAfluenteKgDia.setDisabled(false);
			txtUasbccdSstAfluenteKgDia.setDisabled(false);
			txtUasbccdTaTemperaturaAmbienteOc.setDisabled(false);
			txtUasbccdTitemperaturaAfluenteOc.setDisabled(false);
			txtUasbcdaColiformesFecalesUfc100Ml.setDisabled(false);
			txtUasbcdaDboMgl.setDisabled(false);
			txtUasbcdaDqoMgl.setDisabled(false);
			txtUasbcdaEColiUfc100Ml.setDisabled(false);
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setDisabled(false);
			txtUasbcdaNitogenoTotalMgl.setDisabled(false);
			txtUasbcdaSstMgl.setDisabled(false);
			txtUasbcdaSulfatosMgl.setDisabled(false);
			txtUasbcirAlturaDeExcavacionM.setDisabled(false);
			txtUasbcirAlturaTotalM.setDisabled(false);
			txtUasbcirAlturaUtilM.setDisabled(false);
			txtUasbcirDiametroInteriorM.setDisabled(false);
			txtUasbcirEspesorDeLosaM.setDisabled(false);
			txtUasbcirEspesorDeMurosM.setDisabled(false);
			txtUasbcirL1M.setDisabled(false);
			txtUasbdatosCaudalDeCadaReactorLs.setDisabled(false);
			txtUasbdatosCaudalDeDisenioLs.setDisabled(false);
			txtUasbdatosCaudalMaximoLs.setDisabled(false);
			txtUasbdatosCaudalMedioLs.setDisabled(false);
			txtUasbdatosDboMgL.setDisabled(false);
			txtUasbdatosDqoMgL.setDisabled(false);
			txtUasbdatosNumeroDeUnidades.setDisabled(false);
			txtUasbdatosSstMgL.setDisabled(false);
			txtUasbdimenAlturaM.setDisabled(false);
			txtUasbdimenAnchoM.setDisabled(false);
			txtUasbdimenAreaM2.setDisabled(false);
			txtUasbdimenCargaOrganicaKgdqo.setDisabled(false);
			txtUasbdimenDiametroM.setDisabled(false);
			txtUasbdimenLargoM.setDisabled(false);
			txtUasbdimenRelacionLb.setDisabled(false);
			txtUasbdimenTiempoRetencionH.setDisabled(false);
			txtUasbdimenVelocidadMh.setDisabled(false);
			txtUasbdimenVolumenM3.setDisabled(false);
			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM.setDisabled(false);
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
			txtUasbDboEfluenteMgL.setValue(entity.getUasbDboEfluenteMgL());
			txtUasbDboEfluenteMgL.setDisabled(false);
			txtUasbDqoEfluenteMgL.setValue(entity.getUasbDqoEfluenteMgL());
			txtUasbDqoEfluenteMgL.setDisabled(false);
			txtUasbRemocionDboporcen.setValue(entity.getUasbRemocionDboporcen());
			txtUasbRemocionDboporcen.setDisabled(false);
			txtUasbRemocionDqoporcen.setValue(entity.getUasbRemocionDqoporcen());
			txtUasbRemocionDqoporcen.setDisabled(false);
			txtUasbSstEfluenteMgL.setValue(entity.getUasbSstEfluenteMgL());
			txtUasbSstEfluenteMgL.setDisabled(false);
			txtUasbapccColiformesFecalesPercapita.setValue(entity.getUasbapccColiformesFecalesPercapita());
			txtUasbapccColiformesFecalesPercapita.setDisabled(false);
			txtUasbapccDbo5PercapitaKgHab.setValue(entity.getUasbapccDbo5PercapitaKgHab());
			txtUasbapccDbo5PercapitaKgHab.setDisabled(false);
			txtUasbapccDqoPercapitaKgHab.setValue(entity.getUasbapccDqoPercapitaKgHab());
			txtUasbapccDqoPercapitaKgHab.setDisabled(false);
			txtUasbapccEColiPercapitaUfcHab.setValue(entity.getUasbapccEColiPercapitaUfcHab());
			txtUasbapccEColiPercapitaUfcHab.setDisabled(false);
			txtUasbapccHuevosDeHelmintosPercapita.setValue(entity.getUasbapccHuevosDeHelmintosPercapita());
			txtUasbapccHuevosDeHelmintosPercapita.setDisabled(false);
			txtUasbapccNitrogenoTotalPercapitaKg.setValue(entity.getUasbapccNitrogenoTotalPercapitaKg());
			txtUasbapccNitrogenoTotalPercapitaKg.setDisabled(false);
			txtUasbapccSstPercapitaKgHab.setValue(entity.getUasbapccSstPercapitaKgHab());
			txtUasbapccSstPercapitaKgHab.setDisabled(false);
			txtUasbapccSulfatosPercapitaKgHab.setValue(entity.getUasbapccSulfatosPercapitaKgHab());
			txtUasbapccSulfatosPercapitaKgHab.setDisabled(false);
			txtUasbccdDbo5AfluenteKgDia.setValue(entity.getUasbccdDbo5AfluenteKgDia());
			txtUasbccdDbo5AfluenteKgDia.setDisabled(false);
			txtUasbccdDqoAfluenteKgDia.setValue(entity.getUasbccdDqoAfluenteKgDia());
			txtUasbccdDqoAfluenteKgDia.setDisabled(false);
			txtUasbccdSstAfluenteKgDia.setValue(entity.getUasbccdSstAfluenteKgDia());
			txtUasbccdSstAfluenteKgDia.setDisabled(false);
			txtUasbccdTaTemperaturaAmbienteOc.setValue(entity.getUasbccdTaTemperaturaAmbienteOc());
			txtUasbccdTaTemperaturaAmbienteOc.setDisabled(false);
			txtUasbccdTitemperaturaAfluenteOc.setValue(entity.getUasbccdTitemperaturaAfluenteOc());
			txtUasbccdTitemperaturaAfluenteOc.setDisabled(false);
			txtUasbcdaColiformesFecalesUfc100Ml.setValue(entity.getUasbcdaColiformesFecalesUfc100Ml());
			txtUasbcdaColiformesFecalesUfc100Ml.setDisabled(false);
			txtUasbcdaDboMgl.setValue(entity.getUasbcdaDboMgl());
			txtUasbcdaDboMgl.setDisabled(false);
			txtUasbcdaDqoMgl.setValue(entity.getUasbcdaDqoMgl());
			txtUasbcdaDqoMgl.setDisabled(false);
			txtUasbcdaEColiUfc100Ml.setValue(entity.getUasbcdaEColiUfc100Ml());
			txtUasbcdaEColiUfc100Ml.setDisabled(false);
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setValue(entity.getUasbcdaHuevosDeHelmintosHuevosLitro());
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setDisabled(false);
			txtUasbcdaNitogenoTotalMgl.setValue(entity.getUasbcdaNitogenoTotalMgl());
			txtUasbcdaNitogenoTotalMgl.setDisabled(false);
			txtUasbcdaSstMgl.setValue(entity.getUasbcdaSstMgl());
			txtUasbcdaSstMgl.setDisabled(false);
			txtUasbcdaSulfatosMgl.setValue(entity.getUasbcdaSulfatosMgl());
			txtUasbcdaSulfatosMgl.setDisabled(false);
			txtUasbcirAlturaDeExcavacionM.setValue(entity.getUasbcirAlturaDeExcavacionM());
			txtUasbcirAlturaDeExcavacionM.setDisabled(false);
			txtUasbcirAlturaTotalM.setValue(entity.getUasbcirAlturaTotalM());
			txtUasbcirAlturaTotalM.setDisabled(false);
			txtUasbcirAlturaUtilM.setValue(entity.getUasbcirAlturaUtilM());
			txtUasbcirAlturaUtilM.setDisabled(false);
			txtUasbcirDiametroInteriorM.setValue(entity.getUasbcirDiametroInteriorM());
			txtUasbcirDiametroInteriorM.setDisabled(false);
			txtUasbcirEspesorDeLosaM.setValue(entity.getUasbcirEspesorDeLosaM());
			txtUasbcirEspesorDeLosaM.setDisabled(false);
			txtUasbcirEspesorDeMurosM.setValue(entity.getUasbcirEspesorDeMurosM());
			txtUasbcirEspesorDeMurosM.setDisabled(false);
			txtUasbcirL1M.setValue(entity.getUasbcirL1M());
			txtUasbcirL1M.setDisabled(false);
			txtUasbdatosCaudalDeCadaReactorLs.setValue(entity.getUasbdatosCaudalDeCadaReactorLs());
			txtUasbdatosCaudalDeCadaReactorLs.setDisabled(false);
			txtUasbdatosCaudalDeDisenioLs.setValue(entity.getUasbdatosCaudalDeDisenioLs());
			txtUasbdatosCaudalDeDisenioLs.setDisabled(false);
			txtUasbdatosCaudalMaximoLs.setValue(entity.getUasbdatosCaudalMaximoLs());
			txtUasbdatosCaudalMaximoLs.setDisabled(false);
			txtUasbdatosCaudalMedioLs.setValue(entity.getUasbdatosCaudalMedioLs());
			txtUasbdatosCaudalMedioLs.setDisabled(false);
			txtUasbdatosDboMgL.setValue(entity.getUasbdatosDboMgL());
			txtUasbdatosDboMgL.setDisabled(false);
			txtUasbdatosDqoMgL.setValue(entity.getUasbdatosDqoMgL());
			txtUasbdatosDqoMgL.setDisabled(false);
			txtUasbdatosNumeroDeUnidades.setValue(entity.getUasbdatosNumeroDeUnidades());
			txtUasbdatosNumeroDeUnidades.setDisabled(false);
			txtUasbdatosSstMgL.setValue(entity.getUasbdatosSstMgL());
			txtUasbdatosSstMgL.setDisabled(false);
			txtUasbdimenAlturaM.setValue(entity.getUasbdimenAlturaM());
			txtUasbdimenAlturaM.setDisabled(false);
			txtUasbdimenAnchoM.setValue(entity.getUasbdimenAnchoM());
			txtUasbdimenAnchoM.setDisabled(false);
			txtUasbdimenAreaM2.setValue(entity.getUasbdimenAreaM2());
			txtUasbdimenAreaM2.setDisabled(false);
			txtUasbdimenCargaOrganicaKgdqo.setValue(entity.getUasbdimenCargaOrganicaKgdqo());
			txtUasbdimenCargaOrganicaKgdqo.setDisabled(false);
			txtUasbdimenDiametroM.setValue(entity.getUasbdimenDiametroM());
			txtUasbdimenDiametroM.setDisabled(false);
			txtUasbdimenLargoM.setValue(entity.getUasbdimenLargoM());
			txtUasbdimenLargoM.setDisabled(false);
			txtUasbdimenRelacionLb.setValue(entity.getUasbdimenRelacionLb());
			txtUasbdimenRelacionLb.setDisabled(false);
			txtUasbdimenTiempoRetencionH.setValue(entity.getUasbdimenTiempoRetencionH());
			txtUasbdimenTiempoRetencionH.setDisabled(false);
			txtUasbdimenVelocidadMh.setValue(entity.getUasbdimenVelocidadMh());
			txtUasbdimenVelocidadMh.setDisabled(false);
			txtUasbdimenVolumenM3.setValue(entity.getUasbdimenVolumenM3());
			txtUasbdimenVolumenM3.setDisabled(false);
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
			txtTecnologiaTratamientoAguaId.setValue(entity.getTecnologiaTratamientoAguaId());
			txtTecnologiaTratamientoAguaId.setDisabled(true);
			btnSave.setDisabled(false);

			if (btnDelete != null) {
				btnDelete.setDisabled(false);
			}
		}
	}

	public String action_edit(ActionEvent evt) {
		selectedTecnologiaTratamientoAguaUasbcircu = (TecnologiaTratamientoAguaUasbcircuDTO) (evt.getComponent()
				.getAttributes().get("selectedTecnologiaTratamientoAguaUasbcircu"));
		try {

			Date date = new Date();

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcColiformesFecalesPercapitaUfchabdia());
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcDbo5PercapitaKghabdia());
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcDqoPercapitaKghabdia());
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcEcoliPercapitaUfchabdia());
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcHuevosHelmintosPercapitaHuevosl());
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcNitrogenoTotalPercapitaKghabdia());
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcSstPercapitaKghabdia());
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getApdcSulfatosPercapitaKghabdia());
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
			txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCaudalMaximoDiario());
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCaudalMaximoHorario());
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCaudalMaximoMensual());
			txtCaudalMaximoMensual.setDisabled(false);
			txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCcddDbo5AfluenteKgdia());
			txtCcddDbo5AfluenteKgdia.setDisabled(false);
			txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCcddDqoAfluenteKgdia());
			txtCcddDqoAfluenteKgdia.setDisabled(false);
			txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCcddSstAfluenteKgdia());
			txtCcddSstAfluenteKgdia.setDisabled(false);
			txtCcddTaTemperaturaAmbienteoc
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCcddTaTemperaturaAmbienteoc());
			txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
			txtCcddTitemperaturaAfluenteoc
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCcddTitemperaturaAfluenteoc());
			txtCcddTitemperaturaAfluenteoc.setDisabled(false);
			txtCdaColiformesFecalesUfc100ml
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaColiformesFecalesUfc100ml());
			txtCdaColiformesFecalesUfc100ml.setDisabled(false);
			txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaDbomgl());
			txtCdaDbomgl.setDisabled(false);
			txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaDqomlg());
			txtCdaDqomlg.setDisabled(false);
			txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaEcoliUfc100Ml());
			txtCdaEcoliUfc100Ml.setDisabled(false);
			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaHuevosDeHelmintosHuevoslitro());
			txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
			txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaNitrogenoTotalmgl());
			txtCdaNitrogenoTotalmgl.setDisabled(false);
			txtCdaPh.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaPh());
			txtCdaPh.setDisabled(false);
			txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaSstmgl());
			txtCdaSstmgl.setDisabled(false);
			txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaSulfatosmgl());
			txtCdaSulfatosmgl.setDisabled(false);
			txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCdaTemperatura());
			txtCdaTemperatura.setDisabled(false);
			// txtCompania.setValue(companiaId);
			// txtCompania.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getCompania());
			// txtCompania.setDisabled(false);
			txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdAniocenso());
			txtDdAniocenso.setDisabled(false);
			txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdAreaComercial());
			txtDdAreaComercial.setDisabled(false);
			txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdAreaIndustrial());
			txtDdAreaIndustrial.setDisabled(false);
			txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdAreaInfiltracionHas());
			txtDdAreaInfiltracionHas.setDisabled(false);
			txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdAreaInstitucionales());
			txtDdAreaInstitucionales.setDisabled(false);
			txtDdCaudalDeAguasResidualesComerciales
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalDeAguasResidualesComerciales());
			txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalDeAguasResidualesDomesticas());
			txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalDeAguasResidualesIndustriales());
			txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalDeAguasResidualesInstitucionales());
			txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
			txtDdCaudalDeInfiltracionLs
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalDeInfiltracionLs());
			txtDdCaudalDeInfiltracionLs.setDisabled(false);
			txtDdCaudalTotalDeAguasResiduales
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCaudalTotalDeAguasResiduales());
			txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
			txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCenso2018());
			txtDdCenso2018.setDisabled(false);
			txtDdCoberturaDeAlcantarillado
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdCoberturaDeAlcantarillado());
			txtDdCoberturaDeAlcantarillado.setDisabled(false);
			txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdDotacionNeta());
			txtDdDotacionNeta.setDisabled(false);
			txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdFactorDeRetorno());
			txtDdFactorDeRetorno.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					selectedTecnologiaTratamientoAguaUasbcircu.getDdFactorProduccionDeAguasResidualesComerciales());
			txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					selectedTecnologiaTratamientoAguaUasbcircu.getDdFactorProduccionDeAguasResidualesIndustriales());
			txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					selectedTecnologiaTratamientoAguaUasbcircu.getDdFactorProduccionDeAguasResidualesInstitucionales());
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
			txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdInfiltracionLshas());
			txtDdInfiltracionLshas.setDisabled(false);
			txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdMunicipio());
			txtDdMunicipio.setDisabled(false);
			txtDdNumeroDeHabitantesPorVivienda
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdNumeroDeHabitantesPorVivienda());
			txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
			txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdNumeroDeUsuarios());
			txtDdNumeroDeUsuarios.setDisabled(false);
			txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdPeriodoDeDisenio());
			txtDdPeriodoDeDisenio.setDisabled(false);
			txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdPlanta());
			txtDdPlanta.setDisabled(false);
			txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdPoblacionActual());
			txtDdPoblacionActual.setDisabled(false);
			txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdPoblacionEsperada());
			txtDdPoblacionEsperada.setDisabled(false);
			txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdQmedioLs());
			txtDdQmedioLs.setDisabled(false);
			txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdTasaGeometrica());
			txtDdTasaGeometrica.setDisabled(false);
			txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcCaudalDeCadaReactor());
			txtDdcCaudalDeCadaReactor.setDisabled(false);
			txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcCaudalDeDiseniols());
			txtDdcCaudalDeDiseniols.setDisabled(false);
			txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcCaudalMaximols());
			txtDdcCaudalMaximols.setDisabled(false);
			txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcCaudalMediols());
			txtDdcCaudalMediols.setDisabled(false);
			txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcDboMgl());
			txtDdcDboMgl.setDisabled(false);
			txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcDqoMgl());
			txtDdcDqoMgl.setDisabled(false);
			txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcNumeroDeUnidades());
			txtDdcNumeroDeUnidades.setDisabled(false);
			txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getDdcSstMgl());
			txtDdcSstMgl.setDisabled(false);
			txtEstado.setValue("A");
			;
			txtFechaModificacion.setValue(date);
			// txtEstado.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getEstado());
			// txtEstado.setDisabled(false);
			txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFechaCreacion());
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFechaModificacion());
			txtFechaModificacion.setDisabled(false);
			txtFmd.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmd());
			txtFmd.setDisabled(false);
			txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmdCalcu());
			txtFmdCalcu.setDisabled(false);
			txtFmh.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmh());
			txtFmh.setDisabled(false);
			txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmhCalcu());
			txtFmhCalcu.setDisabled(false);
			txtFmm.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmm());
			txtFmm.setDisabled(false);
			txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getFmmCalcu());
			txtFmmCalcu.setDisabled(false);
			txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getPorcenAdministracion());
			txtPorcenAdministracion.setDisabled(false);
			txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getPorcenImprevistos());
			txtPorcenImprevistos.setDisabled(false);
			txtPorcenIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getPorcenIvaSobreUtilidad());
			txtPorcenIvaSobreUtilidad.setDisabled(false);
			txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getPorcenUtilidad());
			txtPorcenUtilidad.setDisabled(false);
			txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcv());
			txtSubtotalCostoOcv.setDisabled(false);
			txtSubtotalCostoOcvAdministracion
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcvAdministracion());
			txtSubtotalCostoOcvAdministracion.setDisabled(false);
			txtSubtotalCostoOcvImprevistos
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcvImprevistos());
			txtSubtotalCostoOcvImprevistos.setDisabled(false);
			txtSubtotalCostoOcvIvaEquipos
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcvIvaEquipos());
			txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcvIvaSobreUtilidad());
			txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
			txtSubtotalCostoOcvUtilidad
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalCostoOcvUtilidad());
			txtSubtotalCostoOcvUtilidad.setDisabled(false);
			txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getSubtotalRecursos());
			txtSubtotalRecursos.setDisabled(false);
			txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getTipoTecnologia());
			txtTipoTecnologia.setDisabled(false);
			txtTotalCostoOcvPrimerAnio
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getTotalCostoOcvPrimerAnio());
			txtTotalCostoOcvPrimerAnio.setDisabled(false);
			txtTotalCostoOcvPrimerProyectado
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getTotalCostoOcvPrimerProyectado());
			txtTotalCostoOcvPrimerProyectado.setDisabled(false);
			txtUasbDboEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbDboEfluenteMgL());
			txtUasbDboEfluenteMgL.setDisabled(false);
			txtUasbDqoEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbDqoEfluenteMgL());
			txtUasbDqoEfluenteMgL.setDisabled(false);
			txtUasbRemocionDboporcen.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbRemocionDboporcen());
			txtUasbRemocionDboporcen.setDisabled(false);
			txtUasbRemocionDqoporcen.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbRemocionDqoporcen());
			txtUasbRemocionDqoporcen.setDisabled(false);
			txtUasbSstEfluenteMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbSstEfluenteMgL());
			txtUasbSstEfluenteMgL.setDisabled(false);
			txtUasbapccColiformesFecalesPercapita
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccColiformesFecalesPercapita());
			txtUasbapccColiformesFecalesPercapita.setDisabled(false);
			txtUasbapccDbo5PercapitaKgHab
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccDbo5PercapitaKgHab());
			txtUasbapccDbo5PercapitaKgHab.setDisabled(false);
			txtUasbapccDqoPercapitaKgHab
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccDqoPercapitaKgHab());
			txtUasbapccDqoPercapitaKgHab.setDisabled(false);
			txtUasbapccEColiPercapitaUfcHab
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccEColiPercapitaUfcHab());
			txtUasbapccEColiPercapitaUfcHab.setDisabled(false);
			txtUasbapccHuevosDeHelmintosPercapita
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccHuevosDeHelmintosPercapita());
			txtUasbapccHuevosDeHelmintosPercapita.setDisabled(false);
			txtUasbapccNitrogenoTotalPercapitaKg
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccNitrogenoTotalPercapitaKg());
			txtUasbapccNitrogenoTotalPercapitaKg.setDisabled(false);
			txtUasbapccSstPercapitaKgHab
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccSstPercapitaKgHab());
			txtUasbapccSstPercapitaKgHab.setDisabled(false);
			txtUasbapccSulfatosPercapitaKgHab
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbapccSulfatosPercapitaKgHab());
			txtUasbapccSulfatosPercapitaKgHab.setDisabled(false);
			txtUasbccdDbo5AfluenteKgDia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbccdDbo5AfluenteKgDia());
			txtUasbccdDbo5AfluenteKgDia.setDisabled(false);
			txtUasbccdDqoAfluenteKgDia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbccdDqoAfluenteKgDia());
			txtUasbccdDqoAfluenteKgDia.setDisabled(false);
			txtUasbccdSstAfluenteKgDia
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbccdSstAfluenteKgDia());
			txtUasbccdSstAfluenteKgDia.setDisabled(false);
			txtUasbccdTaTemperaturaAmbienteOc
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbccdTaTemperaturaAmbienteOc());
			txtUasbccdTaTemperaturaAmbienteOc.setDisabled(false);
			txtUasbccdTitemperaturaAfluenteOc
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbccdTitemperaturaAfluenteOc());
			txtUasbccdTitemperaturaAfluenteOc.setDisabled(false);
			txtUasbcdaColiformesFecalesUfc100Ml
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaColiformesFecalesUfc100Ml());
			txtUasbcdaColiformesFecalesUfc100Ml.setDisabled(false);
			txtUasbcdaDboMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaDboMgl());
			txtUasbcdaDboMgl.setDisabled(false);
			txtUasbcdaDqoMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaDqoMgl());
			txtUasbcdaDqoMgl.setDisabled(false);
			txtUasbcdaEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaEColiUfc100Ml());
			txtUasbcdaEColiUfc100Ml.setDisabled(false);
			txtUasbcdaHuevosDeHelmintosHuevosLitro
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaHuevosDeHelmintosHuevosLitro());
			txtUasbcdaHuevosDeHelmintosHuevosLitro.setDisabled(false);
			txtUasbcdaNitogenoTotalMgl
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaNitogenoTotalMgl());
			txtUasbcdaNitogenoTotalMgl.setDisabled(false);
			txtUasbcdaSstMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaSstMgl());
			txtUasbcdaSstMgl.setDisabled(false);
			txtUasbcdaSulfatosMgl.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcdaSulfatosMgl());
			txtUasbcdaSulfatosMgl.setDisabled(false);
			txtUasbcirAlturaDeExcavacionM
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirAlturaDeExcavacionM());
			txtUasbcirAlturaDeExcavacionM.setDisabled(false);
			txtUasbcirAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirAlturaTotalM());
			txtUasbcirAlturaTotalM.setDisabled(false);
			txtUasbcirAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirAlturaUtilM());
			txtUasbcirAlturaUtilM.setDisabled(false);
			txtUasbcirDiametroInteriorM
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirDiametroInteriorM());
			txtUasbcirDiametroInteriorM.setDisabled(false);
			txtUasbcirEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirEspesorDeLosaM());
			txtUasbcirEspesorDeLosaM.setDisabled(false);
			txtUasbcirEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirEspesorDeMurosM());
			txtUasbcirEspesorDeMurosM.setDisabled(false);
			txtUasbcirL1M.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbcirL1M());
			txtUasbcirL1M.setDisabled(false);
			txtUasbdatosCaudalDeCadaReactorLs
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosCaudalDeCadaReactorLs());
			txtUasbdatosCaudalDeCadaReactorLs.setDisabled(false);
			txtUasbdatosCaudalDeDisenioLs
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosCaudalDeDisenioLs());
			txtUasbdatosCaudalDeDisenioLs.setDisabled(false);
			txtUasbdatosCaudalMaximoLs
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosCaudalMaximoLs());
			txtUasbdatosCaudalMaximoLs.setDisabled(false);
			txtUasbdatosCaudalMedioLs.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosCaudalMedioLs());
			txtUasbdatosCaudalMedioLs.setDisabled(false);
			txtUasbdatosDboMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosDboMgL());
			txtUasbdatosDboMgL.setDisabled(false);
			txtUasbdatosDqoMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosDqoMgL());
			txtUasbdatosDqoMgL.setDisabled(false);
			txtUasbdatosNumeroDeUnidades
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosNumeroDeUnidades());
			txtUasbdatosNumeroDeUnidades.setDisabled(false);
			txtUasbdatosSstMgL.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdatosSstMgL());
			txtUasbdatosSstMgL.setDisabled(false);
			txtUasbdimenAlturaM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenAlturaM());
			txtUasbdimenAlturaM.setDisabled(false);
			txtUasbdimenAnchoM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenAnchoM());
			txtUasbdimenAnchoM.setDisabled(false);
			txtUasbdimenAreaM2.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenAreaM2());
			txtUasbdimenAreaM2.setDisabled(false);
			txtUasbdimenCargaOrganicaKgdqo
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenCargaOrganicaKgdqo());
			txtUasbdimenCargaOrganicaKgdqo.setDisabled(false);
			txtUasbdimenDiametroM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenDiametroM());
			txtUasbdimenDiametroM.setDisabled(false);
			txtUasbdimenLargoM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenLargoM());
			txtUasbdimenLargoM.setDisabled(false);
			txtUasbdimenRelacionLb.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenRelacionLb());
			txtUasbdimenRelacionLb.setDisabled(false);
			txtUasbdimenTiempoRetencionH
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenTiempoRetencionH());
			txtUasbdimenTiempoRetencionH.setDisabled(false);
			txtUasbdimenVelocidadMh.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenVelocidadMh());
			txtUasbdimenVelocidadMh.setDisabled(false);
			txtUasbdimenVolumenM3.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUasbdimenVolumenM3());
			txtUasbdimenVolumenM3.setDisabled(false);
			txtUsruAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruAlturaTotalM());
			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruAlturaUtilM());
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruDistanciaALinderosM());
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruEspesorDeLosaM());
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruEspesorDeMurosM());
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruL1M());
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsruProfundidadDeExcavacionM());
			txtUsruProfundidadDeExcavacionM.setDisabled(false);
			txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getUsuarioDigitacion());
			txtUsuarioDigitacion.setDisabled(false);
			txtTecnologiaTratamientoAguaId
					.setValue(selectedTecnologiaTratamientoAguaUasbcircu.getTecnologiaTratamientoAguaId());
			txtTecnologiaTratamientoAguaId.setDisabled(true);
			dataDetalle = null;
			dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(
					selectedTecnologiaTratamientoAguaUasbcircu.getTecnologiaTratamientoAguaId());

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
			if ((selectedTecnologiaTratamientoAguaUasbcircu == null) && (entity == null)) {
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
			entity = new TecnologiaTratamientoAguaUasbcircu();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setEstado("A");
			entity.setFechaCreacion(date);
			entity.setAlternativastaid(FacesUtils.checkLong(alternativaStdId));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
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
			// entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entity.setDdAreaComercial(FacesUtils.checkDouble(txtDdAreaComercial));
			entity.setDdAreaIndustrial(FacesUtils.checkDouble(txtDdAreaIndustrial));
			entity.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtDdAreaInfiltracionHas));
			entity.setDdAreaInstitucionales(FacesUtils.checkDouble(txtDdAreaInstitucionales));
			entity.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesComerciales));
			entity.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesDomesticas));
			entity.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesIndustriales));
			entity.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesInstitucionales));
			entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtDdCaudalDeInfiltracionLs));
			entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtDdCaudalTotalDeAguasResiduales));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtDdCoberturaDeAlcantarillado));
			entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
			entity.setDdFactorDeRetorno(FacesUtils.checkDouble(txtDdFactorDeRetorno));
			entity.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesComerciales));
			entity.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesIndustriales));
			entity.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesInstitucionales));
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
			// entity.setEstado(FacesUtils.checkString(txtEstado));
			// entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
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
			entity.setUasbDboEfluenteMgL(FacesUtils.checkDouble(txtUasbDboEfluenteMgL));
			entity.setUasbDqoEfluenteMgL(FacesUtils.checkDouble(txtUasbDqoEfluenteMgL));
			entity.setUasbRemocionDboporcen(FacesUtils.checkDouble(txtUasbRemocionDboporcen));
			entity.setUasbRemocionDqoporcen(FacesUtils.checkDouble(txtUasbRemocionDqoporcen));
			entity.setUasbSstEfluenteMgL(FacesUtils.checkDouble(txtUasbSstEfluenteMgL));
			entity.setUasbapccColiformesFecalesPercapita(FacesUtils.checkDouble(txtUasbapccColiformesFecalesPercapita));
			entity.setUasbapccDbo5PercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDbo5PercapitaKgHab));
			entity.setUasbapccDqoPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDqoPercapitaKgHab));
			entity.setUasbapccEColiPercapitaUfcHab(FacesUtils.checkDouble(txtUasbapccEColiPercapitaUfcHab));
			entity.setUasbapccHuevosDeHelmintosPercapita(FacesUtils.checkDouble(txtUasbapccHuevosDeHelmintosPercapita));
			entity.setUasbapccNitrogenoTotalPercapitaKg(FacesUtils.checkDouble(txtUasbapccNitrogenoTotalPercapitaKg));
			entity.setUasbapccSstPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSstPercapitaKgHab));
			entity.setUasbapccSulfatosPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSulfatosPercapitaKgHab));
			entity.setUasbccdDbo5AfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDbo5AfluenteKgDia));
			entity.setUasbccdDqoAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDqoAfluenteKgDia));
			entity.setUasbccdSstAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdSstAfluenteKgDia));
			entity.setUasbccdTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtUasbccdTaTemperaturaAmbienteOc));
			entity.setUasbccdTitemperaturaAfluenteOc(FacesUtils.checkDouble(txtUasbccdTitemperaturaAfluenteOc));
			entity.setUasbcdaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtUasbcdaColiformesFecalesUfc100Ml));
			entity.setUasbcdaDboMgl(FacesUtils.checkDouble(txtUasbcdaDboMgl));
			entity.setUasbcdaDqoMgl(FacesUtils.checkDouble(txtUasbcdaDqoMgl));
			entity.setUasbcdaEColiUfc100Ml(FacesUtils.checkDouble(txtUasbcdaEColiUfc100Ml));
			entity.setUasbcdaHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtUasbcdaHuevosDeHelmintosHuevosLitro));
			entity.setUasbcdaNitogenoTotalMgl(FacesUtils.checkDouble(txtUasbcdaNitogenoTotalMgl));
			entity.setUasbcdaSstMgl(FacesUtils.checkDouble(txtUasbcdaSstMgl));
			entity.setUasbcdaSulfatosMgl(FacesUtils.checkDouble(txtUasbcdaSulfatosMgl));
			entity.setUasbcirAlturaDeExcavacionM(FacesUtils.checkDouble(txtUasbcirAlturaDeExcavacionM));
			entity.setUasbcirAlturaTotalM(FacesUtils.checkDouble(txtUasbcirAlturaTotalM));
			entity.setUasbcirAlturaUtilM(FacesUtils.checkDouble(txtUasbcirAlturaUtilM));
			entity.setUasbcirDiametroInteriorM(FacesUtils.checkDouble(txtUasbcirDiametroInteriorM));
			entity.setUasbcirEspesorDeLosaM(FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM));
			entity.setUasbcirEspesorDeMurosM(FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM));
			entity.setUasbcirL1M(FacesUtils.checkDouble(txtUasbcirL1M));
			entity.setUasbdatosCaudalDeCadaReactorLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs));
			entity.setUasbdatosCaudalDeDisenioLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeDisenioLs));
			entity.setUasbdatosCaudalMaximoLs(FacesUtils.checkDouble(txtUasbdatosCaudalMaximoLs));
			entity.setUasbdatosCaudalMedioLs(FacesUtils.checkDouble(txtUasbdatosCaudalMedioLs));
			entity.setUasbdatosDboMgL(FacesUtils.checkDouble(txtUasbdatosDboMgL));
			entity.setUasbdatosDqoMgL(FacesUtils.checkDouble(txtUasbdatosDqoMgL));
			entity.setUasbdatosNumeroDeUnidades(FacesUtils.checkDouble(txtUasbdatosNumeroDeUnidades));
			entity.setUasbdatosSstMgL(FacesUtils.checkDouble(txtUasbdatosSstMgL));
			entity.setUasbdimenAlturaM(FacesUtils.checkDouble(txtUasbdimenAlturaM));
			entity.setUasbdimenAnchoM(FacesUtils.checkDouble(txtUasbdimenAnchoM));
			entity.setUasbdimenAreaM2(FacesUtils.checkDouble(txtUasbdimenAreaM2));
			entity.setUasbdimenCargaOrganicaKgdqo(FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo));
			entity.setUasbdimenDiametroM(FacesUtils.checkDouble(txtUasbdimenDiametroM));
			entity.setUasbdimenLargoM(FacesUtils.checkDouble(txtUasbdimenLargoM));
			entity.setUasbdimenRelacionLb(FacesUtils.checkDouble(txtUasbdimenRelacionLb));
			entity.setUasbdimenTiempoRetencionH(FacesUtils.checkDouble(txtUasbdimenTiempoRetencionH));
			entity.setUasbdimenVelocidadMh(FacesUtils.checkDouble(txtUasbdimenVelocidadMh));
			entity.setUasbdimenVolumenM3(FacesUtils.checkDouble(txtUasbdimenVolumenM3));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			// entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.saveTecnologiaTratamientoAguaUasbcircu(entity, dataDetalle);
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
						selectedTecnologiaTratamientoAguaUasbcircu.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);
			}

			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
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
			entity.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesComerciales));
			entity.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesDomesticas));
			entity.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesIndustriales));
			entity.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtDdCaudalDeAguasResidualesInstitucionales));
			entity.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtDdCaudalDeInfiltracionLs));
			entity.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtDdCaudalTotalDeAguasResiduales));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtDdCoberturaDeAlcantarillado));
			entity.setDdDotacionNeta(FacesUtils.checkDouble(txtDdDotacionNeta));
			entity.setDdFactorDeRetorno(FacesUtils.checkDouble(txtDdFactorDeRetorno));
			entity.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesComerciales));
			entity.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesIndustriales));
			entity.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtDdFactorProduccionDeAguasResidualesInstitucionales));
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
			entity.setUasbDboEfluenteMgL(FacesUtils.checkDouble(txtUasbDboEfluenteMgL));
			entity.setUasbDqoEfluenteMgL(FacesUtils.checkDouble(txtUasbDqoEfluenteMgL));
			entity.setUasbRemocionDboporcen(FacesUtils.checkDouble(txtUasbRemocionDboporcen));
			entity.setUasbRemocionDqoporcen(FacesUtils.checkDouble(txtUasbRemocionDqoporcen));
			entity.setUasbSstEfluenteMgL(FacesUtils.checkDouble(txtUasbSstEfluenteMgL));
			entity.setUasbapccColiformesFecalesPercapita(FacesUtils.checkDouble(txtUasbapccColiformesFecalesPercapita));
			entity.setUasbapccDbo5PercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDbo5PercapitaKgHab));
			entity.setUasbapccDqoPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDqoPercapitaKgHab));
			entity.setUasbapccEColiPercapitaUfcHab(FacesUtils.checkDouble(txtUasbapccEColiPercapitaUfcHab));
			entity.setUasbapccHuevosDeHelmintosPercapita(FacesUtils.checkDouble(txtUasbapccHuevosDeHelmintosPercapita));
			entity.setUasbapccNitrogenoTotalPercapitaKg(FacesUtils.checkDouble(txtUasbapccNitrogenoTotalPercapitaKg));
			entity.setUasbapccSstPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSstPercapitaKgHab));
			entity.setUasbapccSulfatosPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSulfatosPercapitaKgHab));
			entity.setUasbccdDbo5AfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDbo5AfluenteKgDia));
			entity.setUasbccdDqoAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDqoAfluenteKgDia));
			entity.setUasbccdSstAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdSstAfluenteKgDia));
			entity.setUasbccdTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtUasbccdTaTemperaturaAmbienteOc));
			entity.setUasbccdTitemperaturaAfluenteOc(FacesUtils.checkDouble(txtUasbccdTitemperaturaAfluenteOc));
			entity.setUasbcdaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtUasbcdaColiformesFecalesUfc100Ml));
			entity.setUasbcdaDboMgl(FacesUtils.checkDouble(txtUasbcdaDboMgl));
			entity.setUasbcdaDqoMgl(FacesUtils.checkDouble(txtUasbcdaDqoMgl));
			entity.setUasbcdaEColiUfc100Ml(FacesUtils.checkDouble(txtUasbcdaEColiUfc100Ml));
			entity.setUasbcdaHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtUasbcdaHuevosDeHelmintosHuevosLitro));
			entity.setUasbcdaNitogenoTotalMgl(FacesUtils.checkDouble(txtUasbcdaNitogenoTotalMgl));
			entity.setUasbcdaSstMgl(FacesUtils.checkDouble(txtUasbcdaSstMgl));
			entity.setUasbcdaSulfatosMgl(FacesUtils.checkDouble(txtUasbcdaSulfatosMgl));
			entity.setUasbcirAlturaDeExcavacionM(FacesUtils.checkDouble(txtUasbcirAlturaDeExcavacionM));
			entity.setUasbcirAlturaTotalM(FacesUtils.checkDouble(txtUasbcirAlturaTotalM));
			entity.setUasbcirAlturaUtilM(FacesUtils.checkDouble(txtUasbcirAlturaUtilM));
			entity.setUasbcirDiametroInteriorM(FacesUtils.checkDouble(txtUasbcirDiametroInteriorM));
			entity.setUasbcirEspesorDeLosaM(FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM));
			entity.setUasbcirEspesorDeMurosM(FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM));
			entity.setUasbcirL1M(FacesUtils.checkDouble(txtUasbcirL1M));
			entity.setUasbdatosCaudalDeCadaReactorLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs));
			entity.setUasbdatosCaudalDeDisenioLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeDisenioLs));
			entity.setUasbdatosCaudalMaximoLs(FacesUtils.checkDouble(txtUasbdatosCaudalMaximoLs));
			entity.setUasbdatosCaudalMedioLs(FacesUtils.checkDouble(txtUasbdatosCaudalMedioLs));
			entity.setUasbdatosDboMgL(FacesUtils.checkDouble(txtUasbdatosDboMgL));
			entity.setUasbdatosDqoMgL(FacesUtils.checkDouble(txtUasbdatosDqoMgL));
			entity.setUasbdatosNumeroDeUnidades(FacesUtils.checkDouble(txtUasbdatosNumeroDeUnidades));
			entity.setUasbdatosSstMgL(FacesUtils.checkDouble(txtUasbdatosSstMgL));
			entity.setUasbdimenAlturaM(FacesUtils.checkDouble(txtUasbdimenAlturaM));
			entity.setUasbdimenAnchoM(FacesUtils.checkDouble(txtUasbdimenAnchoM));
			entity.setUasbdimenAreaM2(FacesUtils.checkDouble(txtUasbdimenAreaM2));
			entity.setUasbdimenCargaOrganicaKgdqo(FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo));
			entity.setUasbdimenDiametroM(FacesUtils.checkDouble(txtUasbdimenDiametroM));
			entity.setUasbdimenLargoM(FacesUtils.checkDouble(txtUasbdimenLargoM));
			entity.setUasbdimenRelacionLb(FacesUtils.checkDouble(txtUasbdimenRelacionLb));
			entity.setUasbdimenTiempoRetencionH(FacesUtils.checkDouble(txtUasbdimenTiempoRetencionH));
			entity.setUasbdimenVelocidadMh(FacesUtils.checkDouble(txtUasbdimenVelocidadMh));
			entity.setUasbdimenVolumenM3(FacesUtils.checkDouble(txtUasbdimenVolumenM3));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaUasbcircu(entity, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAguaUasbcircu = (TecnologiaTratamientoAguaUasbcircuDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaUasbcircu"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaUasbcircu.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAguaUasbcircu(entity);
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
			selectedTecnologiaTratamientoAguaUasbcircu = (TecnologiaTratamientoAguaUasbcircuDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaUasbcircu"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaUasbcircu.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAguaUasbcircu(entity);
			data.remove(selectedTecnologiaTratamientoAguaUasbcircu);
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
			Double ddcNumeroDeUnidades, Double ddcSstMgl, String estado, Date fechaCreacion, Date fechaModificacion,
			Double fmd, Double fmdCalcu, Double fmh, Double fmhCalcu, Double fmm, Double fmmCalcu,
			Double porcenAdministracion, Double porcenImprevistos, Double porcenIvaSobreUtilidad, Double porcenUtilidad,
			Double subtotalCostoOcv, Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Double uasbDboEfluenteMgL,
			Double uasbDqoEfluenteMgL, Double uasbRemocionDboporcen, Double uasbRemocionDqoporcen,
			Double uasbSstEfluenteMgL, Double uasbapccColiformesFecalesPercapita, Double uasbapccDbo5PercapitaKgHab,
			Double uasbapccDqoPercapitaKgHab, Double uasbapccEColiPercapitaUfcHab,
			Double uasbapccHuevosDeHelmintosPercapita, Double uasbapccNitrogenoTotalPercapitaKg,
			Double uasbapccSstPercapitaKgHab, Double uasbapccSulfatosPercapitaKgHab, Double uasbccdDbo5AfluenteKgDia,
			Double uasbccdDqoAfluenteKgDia, Double uasbccdSstAfluenteKgDia, Double uasbccdTaTemperaturaAmbienteOc,
			Double uasbccdTitemperaturaAfluenteOc, Double uasbcdaColiformesFecalesUfc100Ml, Double uasbcdaDboMgl,
			Double uasbcdaDqoMgl, Double uasbcdaEColiUfc100Ml, Double uasbcdaHuevosDeHelmintosHuevosLitro,
			Double uasbcdaNitogenoTotalMgl, Double uasbcdaSstMgl, Double uasbcdaSulfatosMgl,
			Double uasbcirAlturaDeExcavacionM, Double uasbcirAlturaTotalM, Double uasbcirAlturaUtilM,
			Double uasbcirDiametroInteriorM, Double uasbcirEspesorDeLosaM, Double uasbcirEspesorDeMurosM,
			Double uasbcirL1M, Double uasbdatosCaudalDeCadaReactorLs, Double uasbdatosCaudalDeDisenioLs,
			Double uasbdatosCaudalMaximoLs, Double uasbdatosCaudalMedioLs, Double uasbdatosDboMgL,
			Double uasbdatosDqoMgL, Double uasbdatosNumeroDeUnidades, Double uasbdatosSstMgL, Double uasbdimenAlturaM,
			Double uasbdimenAnchoM, Double uasbdimenAreaM2, Double uasbdimenCargaOrganicaKgdqo,
			Double uasbdimenDiametroM, Double uasbdimenLargoM, Double uasbdimenRelacionLb,
			Double uasbdimenTiempoRetencionH, Double uasbdimenVelocidadMh, Double uasbdimenVolumenM3,
			Double usruAlturaTotalM, Double usruAlturaUtilM, Double usruDistanciaALinderosM, Double usruEspesorDeLosaM,
			Double usruEspesorDeMurosM, Double usruL1M, Double usruProfundidadDeExcavacionM, Long usuarioDigitacion)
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
			entity.setUasbDboEfluenteMgL(FacesUtils.checkDouble(uasbDboEfluenteMgL));
			entity.setUasbDqoEfluenteMgL(FacesUtils.checkDouble(uasbDqoEfluenteMgL));
			entity.setUasbRemocionDboporcen(FacesUtils.checkDouble(uasbRemocionDboporcen));
			entity.setUasbRemocionDqoporcen(FacesUtils.checkDouble(uasbRemocionDqoporcen));
			entity.setUasbSstEfluenteMgL(FacesUtils.checkDouble(uasbSstEfluenteMgL));
			entity.setUasbapccColiformesFecalesPercapita(FacesUtils.checkDouble(uasbapccColiformesFecalesPercapita));
			entity.setUasbapccDbo5PercapitaKgHab(FacesUtils.checkDouble(uasbapccDbo5PercapitaKgHab));
			entity.setUasbapccDqoPercapitaKgHab(FacesUtils.checkDouble(uasbapccDqoPercapitaKgHab));
			entity.setUasbapccEColiPercapitaUfcHab(FacesUtils.checkDouble(uasbapccEColiPercapitaUfcHab));
			entity.setUasbapccHuevosDeHelmintosPercapita(FacesUtils.checkDouble(uasbapccHuevosDeHelmintosPercapita));
			entity.setUasbapccNitrogenoTotalPercapitaKg(FacesUtils.checkDouble(uasbapccNitrogenoTotalPercapitaKg));
			entity.setUasbapccSstPercapitaKgHab(FacesUtils.checkDouble(uasbapccSstPercapitaKgHab));
			entity.setUasbapccSulfatosPercapitaKgHab(FacesUtils.checkDouble(uasbapccSulfatosPercapitaKgHab));
			entity.setUasbccdDbo5AfluenteKgDia(FacesUtils.checkDouble(uasbccdDbo5AfluenteKgDia));
			entity.setUasbccdDqoAfluenteKgDia(FacesUtils.checkDouble(uasbccdDqoAfluenteKgDia));
			entity.setUasbccdSstAfluenteKgDia(FacesUtils.checkDouble(uasbccdSstAfluenteKgDia));
			entity.setUasbccdTaTemperaturaAmbienteOc(FacesUtils.checkDouble(uasbccdTaTemperaturaAmbienteOc));
			entity.setUasbccdTitemperaturaAfluenteOc(FacesUtils.checkDouble(uasbccdTitemperaturaAfluenteOc));
			entity.setUasbcdaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(uasbcdaColiformesFecalesUfc100Ml));
			entity.setUasbcdaDboMgl(FacesUtils.checkDouble(uasbcdaDboMgl));
			entity.setUasbcdaDqoMgl(FacesUtils.checkDouble(uasbcdaDqoMgl));
			entity.setUasbcdaEColiUfc100Ml(FacesUtils.checkDouble(uasbcdaEColiUfc100Ml));
			entity.setUasbcdaHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(uasbcdaHuevosDeHelmintosHuevosLitro));
			entity.setUasbcdaNitogenoTotalMgl(FacesUtils.checkDouble(uasbcdaNitogenoTotalMgl));
			entity.setUasbcdaSstMgl(FacesUtils.checkDouble(uasbcdaSstMgl));
			entity.setUasbcdaSulfatosMgl(FacesUtils.checkDouble(uasbcdaSulfatosMgl));
			entity.setUasbcirAlturaDeExcavacionM(FacesUtils.checkDouble(uasbcirAlturaDeExcavacionM));
			entity.setUasbcirAlturaTotalM(FacesUtils.checkDouble(uasbcirAlturaTotalM));
			entity.setUasbcirAlturaUtilM(FacesUtils.checkDouble(uasbcirAlturaUtilM));
			entity.setUasbcirDiametroInteriorM(FacesUtils.checkDouble(uasbcirDiametroInteriorM));
			entity.setUasbcirEspesorDeLosaM(FacesUtils.checkDouble(uasbcirEspesorDeLosaM));
			entity.setUasbcirEspesorDeMurosM(FacesUtils.checkDouble(uasbcirEspesorDeMurosM));
			entity.setUasbcirL1M(FacesUtils.checkDouble(uasbcirL1M));
			entity.setUasbdatosCaudalDeCadaReactorLs(FacesUtils.checkDouble(uasbdatosCaudalDeCadaReactorLs));
			entity.setUasbdatosCaudalDeDisenioLs(FacesUtils.checkDouble(uasbdatosCaudalDeDisenioLs));
			entity.setUasbdatosCaudalMaximoLs(FacesUtils.checkDouble(uasbdatosCaudalMaximoLs));
			entity.setUasbdatosCaudalMedioLs(FacesUtils.checkDouble(uasbdatosCaudalMedioLs));
			entity.setUasbdatosDboMgL(FacesUtils.checkDouble(uasbdatosDboMgL));
			entity.setUasbdatosDqoMgL(FacesUtils.checkDouble(uasbdatosDqoMgL));
			entity.setUasbdatosNumeroDeUnidades(FacesUtils.checkDouble(uasbdatosNumeroDeUnidades));
			entity.setUasbdatosSstMgL(FacesUtils.checkDouble(uasbdatosSstMgL));
			entity.setUasbdimenAlturaM(FacesUtils.checkDouble(uasbdimenAlturaM));
			entity.setUasbdimenAnchoM(FacesUtils.checkDouble(uasbdimenAnchoM));
			entity.setUasbdimenAreaM2(FacesUtils.checkDouble(uasbdimenAreaM2));
			entity.setUasbdimenCargaOrganicaKgdqo(FacesUtils.checkDouble(uasbdimenCargaOrganicaKgdqo));
			entity.setUasbdimenDiametroM(FacesUtils.checkDouble(uasbdimenDiametroM));
			entity.setUasbdimenLargoM(FacesUtils.checkDouble(uasbdimenLargoM));
			entity.setUasbdimenRelacionLb(FacesUtils.checkDouble(uasbdimenRelacionLb));
			entity.setUasbdimenTiempoRetencionH(FacesUtils.checkDouble(uasbdimenTiempoRetencionH));
			entity.setUasbdimenVelocidadMh(FacesUtils.checkDouble(uasbdimenVelocidadMh));
			entity.setUasbdimenVolumenM3(FacesUtils.checkDouble(uasbdimenVolumenM3));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(usruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(usruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(usruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(usruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(usruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(usruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(usruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaUasbcircu(entity, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaUasbcircuView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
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

	public InputNumber getTxtPorcenAdministracion() {
		return txtPorcenAdministracion;
	}

	public void setTxtPorcenAdministracion(InputNumber txtPorcenAdministracion) {
		this.txtPorcenAdministracion = txtPorcenAdministracion;
	}

	public InputNumber getTxtPorcenImprevistos() {
		return txtPorcenImprevistos;
	}

	public void setTxtPorcenImprevistos(InputNumber txtPorcenImprevistos) {
		this.txtPorcenImprevistos = txtPorcenImprevistos;
	}

	public InputNumber getTxtPorcenIvaSobreUtilidad() {
		return txtPorcenIvaSobreUtilidad;
	}

	public void setTxtPorcenIvaSobreUtilidad(InputNumber txtPorcenIvaSobreUtilidad) {
		this.txtPorcenIvaSobreUtilidad = txtPorcenIvaSobreUtilidad;
	}

	public InputNumber getTxtPorcenUtilidad() {
		return txtPorcenUtilidad;
	}

	public void setTxtPorcenUtilidad(InputNumber txtPorcenUtilidad) {
		this.txtPorcenUtilidad = txtPorcenUtilidad;
	}

	public InputNumber getTxtSubtotalCostoOcv() {
		return txtSubtotalCostoOcv;
	}

	public InputText getAlternativaStdId() {
		return alternativaStdId;
	}

	public void setAlternativaStdId(InputText alternativaStdId) {
		this.alternativaStdId = alternativaStdId;
	}

	public void setTxtSubtotalCostoOcv(InputNumber txtSubtotalCostoOcv) {
		this.txtSubtotalCostoOcv = txtSubtotalCostoOcv;
	}

	public InputNumber getTxtSubtotalCostoOcvAdministracion() {
		return txtSubtotalCostoOcvAdministracion;
	}

	public void setTxtSubtotalCostoOcvAdministracion(InputNumber txtSubtotalCostoOcvAdministracion) {
		this.txtSubtotalCostoOcvAdministracion = txtSubtotalCostoOcvAdministracion;
	}

	public InputNumber getTxtSubtotalCostoOcvImprevistos() {
		return txtSubtotalCostoOcvImprevistos;
	}

	public void setTxtSubtotalCostoOcvImprevistos(InputNumber txtSubtotalCostoOcvImprevistos) {
		this.txtSubtotalCostoOcvImprevistos = txtSubtotalCostoOcvImprevistos;
	}

	public InputNumber getTxtSubtotalCostoOcvIvaEquipos() {
		return txtSubtotalCostoOcvIvaEquipos;
	}

	public void setTxtSubtotalCostoOcvIvaEquipos(InputNumber txtSubtotalCostoOcvIvaEquipos) {
		this.txtSubtotalCostoOcvIvaEquipos = txtSubtotalCostoOcvIvaEquipos;
	}

	public InputNumber getTxtSubtotalCostoOcvIvaSobreUtilidad() {
		return txtSubtotalCostoOcvIvaSobreUtilidad;
	}

	public void setTxtSubtotalCostoOcvIvaSobreUtilidad(InputNumber txtSubtotalCostoOcvIvaSobreUtilidad) {
		this.txtSubtotalCostoOcvIvaSobreUtilidad = txtSubtotalCostoOcvIvaSobreUtilidad;
	}

	public InputNumber getTxtSubtotalCostoOcvUtilidad() {
		return txtSubtotalCostoOcvUtilidad;
	}

	public void setTxtSubtotalCostoOcvUtilidad(InputNumber txtSubtotalCostoOcvUtilidad) {
		this.txtSubtotalCostoOcvUtilidad = txtSubtotalCostoOcvUtilidad;
	}

	public InputNumber getTxtSubtotalRecursos() {
		return txtSubtotalRecursos;
	}

	public void setTxtSubtotalRecursos(InputNumber txtSubtotalRecursos) {
		this.txtSubtotalRecursos = txtSubtotalRecursos;
	}

	public SelectOneMenu getTxtTipoTecnologia() {
		return txtTipoTecnologia;
	}

	public void setTxtTipoTecnologia(SelectOneMenu txtTipoTecnologia) {
		this.txtTipoTecnologia = txtTipoTecnologia;
	}

	public InputNumber getTxtTotalCostoOcvPrimerAnio() {
		return txtTotalCostoOcvPrimerAnio;
	}

	public void setTxtTotalCostoOcvPrimerAnio(InputNumber txtTotalCostoOcvPrimerAnio) {
		this.txtTotalCostoOcvPrimerAnio = txtTotalCostoOcvPrimerAnio;
	}

	public InputNumber getTxtTotalCostoOcvPrimerProyectado() {
		return txtTotalCostoOcvPrimerProyectado;
	}

	public void setTxtTotalCostoOcvPrimerProyectado(InputNumber txtTotalCostoOcvPrimerProyectado) {
		this.txtTotalCostoOcvPrimerProyectado = txtTotalCostoOcvPrimerProyectado;
	}

	public InputText getTxtUasbDboEfluenteMgL() {
		return txtUasbDboEfluenteMgL;
	}

	public void setTxtUasbDboEfluenteMgL(InputText txtUasbDboEfluenteMgL) {
		this.txtUasbDboEfluenteMgL = txtUasbDboEfluenteMgL;
	}

	public InputText getTxtUasbDqoEfluenteMgL() {
		return txtUasbDqoEfluenteMgL;
	}

	public void setTxtUasbDqoEfluenteMgL(InputText txtUasbDqoEfluenteMgL) {
		this.txtUasbDqoEfluenteMgL = txtUasbDqoEfluenteMgL;
	}

	public InputText getTxtUasbRemocionDboporcen() {
		return txtUasbRemocionDboporcen;
	}

	public void setTxtUasbRemocionDboporcen(InputText txtUasbRemocionDboporcen) {
		this.txtUasbRemocionDboporcen = txtUasbRemocionDboporcen;
	}

	public InputText getTxtUasbRemocionDqoporcen() {
		return txtUasbRemocionDqoporcen;
	}

	public void setTxtUasbRemocionDqoporcen(InputText txtUasbRemocionDqoporcen) {
		this.txtUasbRemocionDqoporcen = txtUasbRemocionDqoporcen;
	}

	public InputText getTxtUasbSstEfluenteMgL() {
		return txtUasbSstEfluenteMgL;
	}

	public void setTxtUasbSstEfluenteMgL(InputText txtUasbSstEfluenteMgL) {
		this.txtUasbSstEfluenteMgL = txtUasbSstEfluenteMgL;
	}

	public InputText getTxtUasbapccColiformesFecalesPercapita() {
		return txtUasbapccColiformesFecalesPercapita;
	}

	public void setTxtUasbapccColiformesFecalesPercapita(InputText txtUasbapccColiformesFecalesPercapita) {
		this.txtUasbapccColiformesFecalesPercapita = txtUasbapccColiformesFecalesPercapita;
	}

	public InputText getTxtUasbapccDbo5PercapitaKgHab() {
		return txtUasbapccDbo5PercapitaKgHab;
	}

	public void setTxtUasbapccDbo5PercapitaKgHab(InputText txtUasbapccDbo5PercapitaKgHab) {
		this.txtUasbapccDbo5PercapitaKgHab = txtUasbapccDbo5PercapitaKgHab;
	}

	public InputText getTxtUasbapccDqoPercapitaKgHab() {
		return txtUasbapccDqoPercapitaKgHab;
	}

	public void setTxtUasbapccDqoPercapitaKgHab(InputText txtUasbapccDqoPercapitaKgHab) {
		this.txtUasbapccDqoPercapitaKgHab = txtUasbapccDqoPercapitaKgHab;
	}

	public InputText getTxtUasbapccEColiPercapitaUfcHab() {
		return txtUasbapccEColiPercapitaUfcHab;
	}

	public void setTxtUasbapccEColiPercapitaUfcHab(InputText txtUasbapccEColiPercapitaUfcHab) {
		this.txtUasbapccEColiPercapitaUfcHab = txtUasbapccEColiPercapitaUfcHab;
	}

	public InputText getTxtUasbapccHuevosDeHelmintosPercapita() {
		return txtUasbapccHuevosDeHelmintosPercapita;
	}

	public void setTxtUasbapccHuevosDeHelmintosPercapita(InputText txtUasbapccHuevosDeHelmintosPercapita) {
		this.txtUasbapccHuevosDeHelmintosPercapita = txtUasbapccHuevosDeHelmintosPercapita;
	}

	public InputText getTxtUasbapccNitrogenoTotalPercapitaKg() {
		return txtUasbapccNitrogenoTotalPercapitaKg;
	}

	public void setTxtUasbapccNitrogenoTotalPercapitaKg(InputText txtUasbapccNitrogenoTotalPercapitaKg) {
		this.txtUasbapccNitrogenoTotalPercapitaKg = txtUasbapccNitrogenoTotalPercapitaKg;
	}

	public InputText getTxtUasbapccSstPercapitaKgHab() {
		return txtUasbapccSstPercapitaKgHab;
	}

	public void setTxtUasbapccSstPercapitaKgHab(InputText txtUasbapccSstPercapitaKgHab) {
		this.txtUasbapccSstPercapitaKgHab = txtUasbapccSstPercapitaKgHab;
	}

	public InputText getTxtUasbapccSulfatosPercapitaKgHab() {
		return txtUasbapccSulfatosPercapitaKgHab;
	}

	public void setTxtUasbapccSulfatosPercapitaKgHab(InputText txtUasbapccSulfatosPercapitaKgHab) {
		this.txtUasbapccSulfatosPercapitaKgHab = txtUasbapccSulfatosPercapitaKgHab;
	}

	public InputText getTxtUasbccdDbo5AfluenteKgDia() {
		return txtUasbccdDbo5AfluenteKgDia;
	}

	public void setTxtUasbccdDbo5AfluenteKgDia(InputText txtUasbccdDbo5AfluenteKgDia) {
		this.txtUasbccdDbo5AfluenteKgDia = txtUasbccdDbo5AfluenteKgDia;
	}

	public InputText getTxtUasbccdDqoAfluenteKgDia() {
		return txtUasbccdDqoAfluenteKgDia;
	}

	public void setTxtUasbccdDqoAfluenteKgDia(InputText txtUasbccdDqoAfluenteKgDia) {
		this.txtUasbccdDqoAfluenteKgDia = txtUasbccdDqoAfluenteKgDia;
	}

	public InputText getTxtUasbccdSstAfluenteKgDia() {
		return txtUasbccdSstAfluenteKgDia;
	}

	public void setTxtUasbccdSstAfluenteKgDia(InputText txtUasbccdSstAfluenteKgDia) {
		this.txtUasbccdSstAfluenteKgDia = txtUasbccdSstAfluenteKgDia;
	}

	public InputText getTxtUasbccdTaTemperaturaAmbienteOc() {
		return txtUasbccdTaTemperaturaAmbienteOc;
	}

	public void setTxtUasbccdTaTemperaturaAmbienteOc(InputText txtUasbccdTaTemperaturaAmbienteOc) {
		this.txtUasbccdTaTemperaturaAmbienteOc = txtUasbccdTaTemperaturaAmbienteOc;
	}

	public InputText getTxtUasbccdTitemperaturaAfluenteOc() {
		return txtUasbccdTitemperaturaAfluenteOc;
	}

	public void setTxtUasbccdTitemperaturaAfluenteOc(InputText txtUasbccdTitemperaturaAfluenteOc) {
		this.txtUasbccdTitemperaturaAfluenteOc = txtUasbccdTitemperaturaAfluenteOc;
	}

	public InputText getTxtUasbcdaColiformesFecalesUfc100Ml() {
		return txtUasbcdaColiformesFecalesUfc100Ml;
	}

	public void setTxtUasbcdaColiformesFecalesUfc100Ml(InputText txtUasbcdaColiformesFecalesUfc100Ml) {
		this.txtUasbcdaColiformesFecalesUfc100Ml = txtUasbcdaColiformesFecalesUfc100Ml;
	}

	public InputText getTxtUasbcdaDboMgl() {
		return txtUasbcdaDboMgl;
	}

	public void setTxtUasbcdaDboMgl(InputText txtUasbcdaDboMgl) {
		this.txtUasbcdaDboMgl = txtUasbcdaDboMgl;
	}

	public InputText getTxtUasbcdaDqoMgl() {
		return txtUasbcdaDqoMgl;
	}

	public void setTxtUasbcdaDqoMgl(InputText txtUasbcdaDqoMgl) {
		this.txtUasbcdaDqoMgl = txtUasbcdaDqoMgl;
	}

	public InputText getTxtUasbcdaEColiUfc100Ml() {
		return txtUasbcdaEColiUfc100Ml;
	}

	public void setTxtUasbcdaEColiUfc100Ml(InputText txtUasbcdaEColiUfc100Ml) {
		this.txtUasbcdaEColiUfc100Ml = txtUasbcdaEColiUfc100Ml;
	}

	public InputText getTxtUasbcdaHuevosDeHelmintosHuevosLitro() {
		return txtUasbcdaHuevosDeHelmintosHuevosLitro;
	}

	public void setTxtUasbcdaHuevosDeHelmintosHuevosLitro(InputText txtUasbcdaHuevosDeHelmintosHuevosLitro) {
		this.txtUasbcdaHuevosDeHelmintosHuevosLitro = txtUasbcdaHuevosDeHelmintosHuevosLitro;
	}

	public InputText getTxtUasbcdaNitogenoTotalMgl() {
		return txtUasbcdaNitogenoTotalMgl;
	}

	public void setTxtUasbcdaNitogenoTotalMgl(InputText txtUasbcdaNitogenoTotalMgl) {
		this.txtUasbcdaNitogenoTotalMgl = txtUasbcdaNitogenoTotalMgl;
	}

	public InputText getTxtUasbcdaSstMgl() {
		return txtUasbcdaSstMgl;
	}

	public void setTxtUasbcdaSstMgl(InputText txtUasbcdaSstMgl) {
		this.txtUasbcdaSstMgl = txtUasbcdaSstMgl;
	}

	public InputText getTxtUasbcdaSulfatosMgl() {
		return txtUasbcdaSulfatosMgl;
	}

	public void setTxtUasbcdaSulfatosMgl(InputText txtUasbcdaSulfatosMgl) {
		this.txtUasbcdaSulfatosMgl = txtUasbcdaSulfatosMgl;
	}

	public InputText getTxtUasbcirAlturaDeExcavacionM() {
		return txtUasbcirAlturaDeExcavacionM;
	}

	public void setTxtUasbcirAlturaDeExcavacionM(InputText txtUasbcirAlturaDeExcavacionM) {
		this.txtUasbcirAlturaDeExcavacionM = txtUasbcirAlturaDeExcavacionM;
	}

	public InputText getTxtUasbcirAlturaTotalM() {
		return txtUasbcirAlturaTotalM;
	}

	public void setTxtUasbcirAlturaTotalM(InputText txtUasbcirAlturaTotalM) {
		this.txtUasbcirAlturaTotalM = txtUasbcirAlturaTotalM;
	}

	public InputText getTxtUasbcirAlturaUtilM() {
		return txtUasbcirAlturaUtilM;
	}

	public void setTxtUasbcirAlturaUtilM(InputText txtUasbcirAlturaUtilM) {
		this.txtUasbcirAlturaUtilM = txtUasbcirAlturaUtilM;
	}

	public InputText getTxtUasbcirDiametroInteriorM() {
		return txtUasbcirDiametroInteriorM;
	}

	public void setTxtUasbcirDiametroInteriorM(InputText txtUasbcirDiametroInteriorM) {
		this.txtUasbcirDiametroInteriorM = txtUasbcirDiametroInteriorM;
	}

	public InputText getTxtUasbcirEspesorDeLosaM() {
		return txtUasbcirEspesorDeLosaM;
	}

	public void setTxtUasbcirEspesorDeLosaM(InputText txtUasbcirEspesorDeLosaM) {
		this.txtUasbcirEspesorDeLosaM = txtUasbcirEspesorDeLosaM;
	}

	public InputText getTxtUasbcirEspesorDeMurosM() {
		return txtUasbcirEspesorDeMurosM;
	}

	public void setTxtUasbcirEspesorDeMurosM(InputText txtUasbcirEspesorDeMurosM) {
		this.txtUasbcirEspesorDeMurosM = txtUasbcirEspesorDeMurosM;
	}

	public InputText getTxtUasbcirL1M() {
		return txtUasbcirL1M;
	}

	public void setTxtUasbcirL1M(InputText txtUasbcirL1M) {
		this.txtUasbcirL1M = txtUasbcirL1M;
	}

	public InputText getTxtUasbdatosCaudalDeCadaReactorLs() {
		return txtUasbdatosCaudalDeCadaReactorLs;
	}

	public void setTxtUasbdatosCaudalDeCadaReactorLs(InputText txtUasbdatosCaudalDeCadaReactorLs) {
		this.txtUasbdatosCaudalDeCadaReactorLs = txtUasbdatosCaudalDeCadaReactorLs;
	}

	public InputText getTxtUasbdatosCaudalDeDisenioLs() {
		return txtUasbdatosCaudalDeDisenioLs;
	}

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

	public void setTxtUasbdatosCaudalDeDisenioLs(InputText txtUasbdatosCaudalDeDisenioLs) {
		this.txtUasbdatosCaudalDeDisenioLs = txtUasbdatosCaudalDeDisenioLs;
	}

	public InputText getTxtUasbdatosCaudalMaximoLs() {
		return txtUasbdatosCaudalMaximoLs;
	}

	public void setTxtUasbdatosCaudalMaximoLs(InputText txtUasbdatosCaudalMaximoLs) {
		this.txtUasbdatosCaudalMaximoLs = txtUasbdatosCaudalMaximoLs;
	}

	public InputText getTxtUasbdatosCaudalMedioLs() {
		return txtUasbdatosCaudalMedioLs;
	}

	public void setTxtUasbdatosCaudalMedioLs(InputText txtUasbdatosCaudalMedioLs) {
		this.txtUasbdatosCaudalMedioLs = txtUasbdatosCaudalMedioLs;
	}

	public InputText getTxtUasbdatosDboMgL() {
		return txtUasbdatosDboMgL;
	}

	public void setTxtUasbdatosDboMgL(InputText txtUasbdatosDboMgL) {
		this.txtUasbdatosDboMgL = txtUasbdatosDboMgL;
	}

	public InputText getTxtUasbdatosDqoMgL() {
		return txtUasbdatosDqoMgL;
	}

	public void setTxtUasbdatosDqoMgL(InputText txtUasbdatosDqoMgL) {
		this.txtUasbdatosDqoMgL = txtUasbdatosDqoMgL;
	}

	public InputText getTxtUasbdatosNumeroDeUnidades() {
		return txtUasbdatosNumeroDeUnidades;
	}

	public void setTxtUasbdatosNumeroDeUnidades(InputText txtUasbdatosNumeroDeUnidades) {
		this.txtUasbdatosNumeroDeUnidades = txtUasbdatosNumeroDeUnidades;
	}

	public InputText getTxtUasbdatosSstMgL() {
		return txtUasbdatosSstMgL;
	}

	public void setTxtUasbdatosSstMgL(InputText txtUasbdatosSstMgL) {
		this.txtUasbdatosSstMgL = txtUasbdatosSstMgL;
	}

	public InputText getTxtUasbdimenAlturaM() {
		return txtUasbdimenAlturaM;
	}

	public void setTxtUasbdimenAlturaM(InputText txtUasbdimenAlturaM) {
		this.txtUasbdimenAlturaM = txtUasbdimenAlturaM;
	}

	public InputText getTxtUasbdimenAnchoM() {
		return txtUasbdimenAnchoM;
	}

	public void setTxtUasbdimenAnchoM(InputText txtUasbdimenAnchoM) {
		this.txtUasbdimenAnchoM = txtUasbdimenAnchoM;
	}

	public InputText getTxtUasbdimenAreaM2() {
		return txtUasbdimenAreaM2;
	}

	public void setTxtUasbdimenAreaM2(InputText txtUasbdimenAreaM2) {
		this.txtUasbdimenAreaM2 = txtUasbdimenAreaM2;
	}

	public InputText getTxtUasbdimenCargaOrganicaKgdqo() {
		return txtUasbdimenCargaOrganicaKgdqo;
	}

	public void setTxtUasbdimenCargaOrganicaKgdqo(InputText txtUasbdimenCargaOrganicaKgdqo) {
		this.txtUasbdimenCargaOrganicaKgdqo = txtUasbdimenCargaOrganicaKgdqo;
	}

	public InputText getTxtUasbdimenDiametroM() {
		return txtUasbdimenDiametroM;
	}

	public void setTxtUasbdimenDiametroM(InputText txtUasbdimenDiametroM) {
		this.txtUasbdimenDiametroM = txtUasbdimenDiametroM;
	}

	public InputText getTxtUasbdimenLargoM() {
		return txtUasbdimenLargoM;
	}

	public void setTxtUasbdimenLargoM(InputText txtUasbdimenLargoM) {
		this.txtUasbdimenLargoM = txtUasbdimenLargoM;
	}

	public InputText getTxtUasbdimenRelacionLb() {
		return txtUasbdimenRelacionLb;
	}

	public void setTxtUasbdimenRelacionLb(InputText txtUasbdimenRelacionLb) {
		this.txtUasbdimenRelacionLb = txtUasbdimenRelacionLb;
	}

	public InputText getTxtUasbdimenTiempoRetencionH() {
		return txtUasbdimenTiempoRetencionH;
	}

	public void setTxtUasbdimenTiempoRetencionH(InputText txtUasbdimenTiempoRetencionH) {
		this.txtUasbdimenTiempoRetencionH = txtUasbdimenTiempoRetencionH;
	}

	public InputText getTxtUasbdimenVelocidadMh() {
		return txtUasbdimenVelocidadMh;
	}

	public void setTxtUasbdimenVelocidadMh(InputText txtUasbdimenVelocidadMh) {
		this.txtUasbdimenVelocidadMh = txtUasbdimenVelocidadMh;
	}

	public InputText getTxtUasbdimenVolumenM3() {
		return txtUasbdimenVolumenM3;
	}

	public void setTxtUasbdimenVolumenM3(InputText txtUasbdimenVolumenM3) {
		this.txtUasbdimenVolumenM3 = txtUasbdimenVolumenM3;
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

	public List<TecnologiaTratamientoAguaUasbcircuDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataTecnologiaTratamientoAguaUasbcircu();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<TecnologiaTratamientoAguaUasbcircuDTO> tecnologiaTratamientoAguaUasbcircuDTO) {
		this.data = tecnologiaTratamientoAguaUasbcircuDTO;
	}

	public TecnologiaTratamientoAguaUasbcircuDTO getSelectedTecnologiaTratamientoAguaUasbcircu() {
		return selectedTecnologiaTratamientoAguaUasbcircu;
	}

	public void setSelectedTecnologiaTratamientoAguaUasbcircu(
			TecnologiaTratamientoAguaUasbcircuDTO tecnologiaTratamientoAguaUasbcircu) {
		this.selectedTecnologiaTratamientoAguaUasbcircu = tecnologiaTratamientoAguaUasbcircu;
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

	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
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

	public void calcularTecnologiasGenerales() {

		// Datos demograficos ingresados
		Double aniocenso = FacesUtils.checkDouble(txtDdAniocenso);
		Double poblacioncenso2018 = FacesUtils.checkDouble(txtDdCenso2018);
		Double tasageografica = FacesUtils.checkDouble(txtDdTasaGeometrica);
		Double periododisenio = FacesUtils.checkDouble(txtDdPeriodoDeDisenio);
		Double numerohabitantesxvivienda = FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda);
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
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

	public void CalcularUasb() {

		// Ingresados o calculados anteriores
		Double numeroUni = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double caudalMaximoM = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		Double dbomgl = FacesUtils.checkDouble(txtCdaDbomgl);
		Double dqomgl = FacesUtils.checkDouble(txtCdaDqomlg);
		Double cargaOrganicaDqo = FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo);
		Double velocidadmh = FacesUtils.checkDouble(txtUasbdimenVelocidadMh);
		Double relacionLb = FacesUtils.checkDouble(txtUasbdimenRelacionLb);
		Double infiltracionHas = FacesUtils.checkDouble(txtDdInfiltracionLshas);
		Double caudalMaximoH = FacesUtils.checkDouble(txtCaudalMaximoHorario);

		// Formulas resultados
		Double caudalDeCadaReactor = 0.0;
		Double volumenM3 = 0.0;
		Double areaM2 = 0.0;
		Double alturaM = 0.0;
		Double anchoM = 0.0;
		Double largoM = 0.0;
		Double diametroM = 0.0;
		Double tiempoRetencionH = 0.0;
		Double dboPorcen = 0.0;
		Double dqoPorcen = 0.0;
		Double dboEfluente = 0.0;
		Double dqoEfluente = 0.0;
		Double sstEfluente = 0.0;
		Double alturaUtilM = 0.0;
		Double diametroInte = 0.0;
		Double alturaTotal = 0.0;
		Double espesorMuros = FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM);

		// Caudal de cada reactor
		if (numeroUni != null && caudalMaximoM != null) {
			Double resultado = caudalMaximoM / numeroUni;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdatosCaudalDeCadaReactorLs.setValue(resultadoRedondeado);
			caudalDeCadaReactor = FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs);
		}
		if (caudalMaximoM != null) {
			txtUasbdatosCaudalMedioLs.setValue(caudalMaximoM);
		}
		if (caudalMaximoM != null) {
			txtUasbdatosCaudalDeDisenioLs.setValue(caudalMaximoM);
		}
		if (caudalMaximoH != null) {
			txtUasbdatosCaudalMaximoLs.setValue(caudalMaximoH);
		}

		// dimensiones de cada reactor

		// Volumen (m3)
		if (caudalDeCadaReactor != null && dbomgl != null && cargaOrganicaDqo != null) {
			Double constante = 86400.0;
			Double constante1 = 1000000.0;
			Double resultado = dbomgl * constante * caudalDeCadaReactor / (cargaOrganicaDqo * constante1);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenVolumenM3.setValue(resultadoRedondeado);
			volumenM3 = FacesUtils.checkDouble(txtUasbdimenVolumenM3);
		}
		// AreM2
		if (caudalDeCadaReactor != null && velocidadmh != null) {
			Double constante = 3.6;
			Double resultado = (caudalDeCadaReactor * constante) / velocidadmh;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenAreaM2.setValue(resultadoRedondeado);
			areaM2 = FacesUtils.checkDouble(txtUasbdimenAreaM2);
		}
		// Altura
		if (volumenM3 != null && areaM2 != null) {
			Double resultado = volumenM3 / areaM2;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenAlturaM.setValue(resultadoRedondeado);
			alturaM = FacesUtils.checkDouble(txtUasbdimenAlturaM);
		}
		// anchoM
		if (relacionLb != null && areaM2 != null) {
			Double resultado = Math.sqrt(areaM2 / relacionLb);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenAnchoM.setValue(resultadoRedondeado);
			anchoM = FacesUtils.checkDouble(txtUasbdimenAnchoM);
		}
		// largoM
		if (anchoM != null && relacionLb != null) {
			Double resultado = relacionLb * anchoM;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenLargoM.setValue(resultadoRedondeado);
			largoM = FacesUtils.checkDouble(txtUasbdimenLargoM);
		}
		// Diametro M
		if (areaM2 != null) {
			Double constante0 = 4.0;
			Double constante1 = Math.PI;
			Double resultado = Math.sqrt(areaM2 * constante0 / constante1);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenDiametroM.setValue(resultadoRedondeado);
			diametroM = FacesUtils.checkDouble(txtUasbdimenDiametroM);
		}
		// tiempo de retencion
		if (volumenM3 != null && caudalDeCadaReactor != null) {
			Double constante = 3.6;
			Double resultado = volumenM3 / (constante * caudalDeCadaReactor);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbdimenTiempoRetencionH.setValue(resultadoRedondeado);
			tiempoRetencionH = FacesUtils.checkDouble(txtUasbdimenTiempoRetencionH);
		}
		// remocion dbo %
		if (tiempoRetencionH != null) {
			Double constante0 = 100.0;
			Double constante1 = 1.0;
			Double constante2 = 0.68;
			Double constante3 = 0.35;

			Double resultado = constante0 * (constante1 - constante2 * Math.pow(tiempoRetencionH, -constante3));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbRemocionDboporcen.setValue(resultadoRedondeado);
			dboPorcen = FacesUtils.checkDouble(txtUasbRemocionDboporcen);
		}

		// remocion dqo %
		if (tiempoRetencionH != null) {
			Double constante0 = 100.0;
			Double constante1 = 1.0;
			Double constante2 = 0.7;
			Double constante3 = 0.5;

			Double resultado = constante0 * (constante1 - constante2 * Math.pow(tiempoRetencionH, -constante3));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbRemocionDqoporcen.setValue(resultadoRedondeado);
			dqoPorcen = FacesUtils.checkDouble(txtUasbRemocionDqoporcen);
		}
		// dbo efluente
		if (dboPorcen != null && dbomgl != null) {
			Double constante0 = 100.0;

			Double resultado = (constante0 - dboPorcen) * dbomgl / constante0;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbDboEfluenteMgL.setValue(resultadoRedondeado);
			dboEfluente = FacesUtils.checkDouble(txtUasbDboEfluenteMgL);
		}
		// dbo efluente
		if (dqoPorcen != null && dqomgl != null) {
			Double constante0 = 100.0;

			Double resultado = (constante0 - dqoPorcen) * dqomgl / constante0;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbDqoEfluenteMgL.setValue(resultadoRedondeado);
			dqoEfluente = FacesUtils.checkDouble(txtUasbDqoEfluenteMgL);
		}
		if (infiltracionHas != null) {
			Double resultado = 0.5 * infiltracionHas;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbSstEfluenteMgL.setValue(resultadoRedondeado);
			sstEfluente = FacesUtils.checkDouble(txtUasbSstEfluenteMgL);
		}
		// diametro interior
		if (alturaM != null) {
			txtUasbcirDiametroInteriorM.setValue(alturaM);
			diametroInte = FacesUtils.checkDouble(txtUasbcirDiametroInteriorM);
		}
		//
		if (alturaM != null) {
			txtUasbcirAlturaUtilM.setValue(alturaM);
			alturaUtilM = FacesUtils.checkDouble(txtUasbcirAlturaUtilM);
		}

		if (alturaUtilM != null) {
			txtUasbcirAlturaTotalM.setValue(alturaUtilM + 1);
		}
		if (diametroInte != null && espesorMuros != null) {
			double constante0 = 2.0;
			double constante1 = 0.4;

			txtUasbcirL1M.setValue(diametroInte + (constante0 * constante1) + constante1);
		}
		// alturA util
		if (alturaM != null) {
			txtUsruAlturaUtilM.setValue(alturaM);
		}
		// altura total
		if (alturaM != null) {
			txtUsruAlturaTotalM.setValue(alturaM + 1);
			alturaTotal = FacesUtils.checkDouble(txtUsruAlturaTotalM);
		}
		// profundidad
		if (alturaTotal != null) {
			txtUsruProfundidadDeExcavacionM.setValue(alturaTotal / 2);
		}
		// L1 m
		if (espesorMuros != null && anchoM != null) {
			Double resultado = anchoM + 2 * espesorMuros + 0.4;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUsruL1M.setValue(resultadoRedondeado);
		}

	}

	// consultar datos

	public void action_ConsultarDatos() throws Exception {

		String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

		if (tipoTecno == null) {
			tipoTecno = "";
		}

		if (tipoTecno != null) {

			long totalRegistros = 0;
			data = businessDelegator2View.getDataTratamientoAguaUASBByFiltros(tipoTecno);

			if (data != null && data.size() > 0) {

				for (TecnologiaTratamientoAguaUasbcircuDTO data1 : data) {
					totalRegistros += 1;
				}
				txtTotalRegistros.setValue(totalRegistros);
			} else {
				txtTotalRegistros.setValue(totalRegistros);
			}

		}

	}

	

	public void cargarRecursosUasb() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double l1m = FacesUtils.checkDouble(txtUasbcirL1M);
		Double profundidadDeExcavacion = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);
		Double anchoDimensionamineto = FacesUtils.checkDouble(txtUasbdimenAnchoM);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double largoDimensionamiento = FacesUtils.checkDouble(txtUasbdimenLargoM);
		Double espesorDeMurosUASBcircu = FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM);
		Double espesorDeLosasUASBcircu = FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM);
		Double alturaTotal = FacesUtils.checkDouble(txtUasbcirAlturaTotalM);
		Double profundidadExca = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);
		Double distanciaDeLinderos = FacesUtils.checkDouble(txtUsruDistanciaALinderosM);
		

		// Guardan variables para las operaciones
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroyvaciadodeconcretosimpleparasolado = 0.0;
		Double suministroyvaciadodeconcretoestructural3000Psi = 0.0;
		Double Suministrocortefiguracionycolocaciondeaceroderefuerzo = 0.0;
		Double impermeabilizaciondeestructurasconSIKAGUARD63osimilar = 0.0;
		Double juntasdecontruccion = 0.0;
		Double empradizacion = 0.0;
		Double suministroVaciadoDeConcretoEstructural3000PsiMuros = 0.0;
		Double suministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double tuberiaDeInterconexion10Aligerada = 0.0;
		Double casetaDeBombeo = 0.0;
		Double cerramiento = 0.0;
		if (dataDetalle != null && dataDetalle.size()>0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);
				dataDetalle = null;
			}
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "uasb");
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

					if (data.getCodigo().equals("UASB1.01") && l1m != null && anchoDimensionamineto != null
							&& profundidadDeExcavacion != null) {
						Double constante = 1.5;
						cantidad = (constante * l1m * (profundidadDeExcavacion + anchoDimensionamineto));
						excavacionamaquinahastalaprofundidadrequerida = cantidad;

					}
					if (data.getCodigo().equals("UASB1.02") && excavacionamaquinahastalaprofundidadrequerida != null) {

						Double constante1 = 0.5;

						cantidad = constante1 * excavacionamaquinahastalaprofundidadrequerida;
						rellenoconmaterialseleccionadodelsitiocompactadoal90PM = cantidad;
					}
					if (data.getCodigo().equals("UASB1.03") && excavacionamaquinahastalaprofundidadrequerida != null
							&& rellenoconmaterialseleccionadodelsitiocompactadoal90PM != null) {

						cantidad = (excavacionamaquinahastalaprofundidadrequerida
								- rellenoconmaterialseleccionadodelsitiocompactadoal90PM);

					}
					if (data.getCodigo().equals("UASB1.04") && anchoDimensionamineto != null
							&& largoDimensionamiento != null && espesorDeMurosUASBcircu != null) {

						Double constante = 0.25;
						cantidad = constante * (anchoDimensionamineto + 2 * espesorDeMurosUASBcircu)
								* (largoDimensionamiento + 2 * espesorDeMurosUASBcircu);

					}
					if (data.getCodigo().equals("UASB1.05") && espesorDeLosasUASBcircu != null
							&& anchoDimensionamineto != null && largoDimensionamiento != null
							&& espesorDeMurosUASBcircu != null) {

						cantidad = espesorDeLosasUASBcircu * (anchoDimensionamineto + 2 * espesorDeMurosUASBcircu)
								* (largoDimensionamiento + 2 * espesorDeMurosUASBcircu);

					}
					//Suministro y vaciado de concreto estructural 3000 Psi  losa de fondo
					if (data.getCodigo().equals("UASB1.06") && espesorDeLosasUASBcircu != null
							&& anchoDimensionamineto != null && largoDimensionamiento != null
							&& espesorDeMurosUASBcircu != null) {

						cantidad = espesorDeLosasUASBcircu * (anchoDimensionamineto + 2 * espesorDeMurosUASBcircu)* (largoDimensionamiento + 2 * espesorDeMurosUASBcircu);
						suministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;

					}
					//Suministro y vaciado de concreto estructural 3000 Psi - Muros
					if (data.getCodigo().equals("UASB1.07") && espesorDeLosasUASBcircu != null && largoDimensionamiento != null && anchoDimensionamineto != null) {

						cantidad = (espesorDeLosasUASBcircu*2+espesorDeLosasUASBcircu*2+anchoDimensionamineto*4)*largoDimensionamiento*espesorDeLosasUASBcircu;
						suministroVaciadoDeConcretoEstructural3000PsiMuros = cantidad;
					}
					//Suministro, corte, figuración y colocación de acero de refuerzo
					if (data.getCodigo().equals("UASB1.08") && suministroVaciadoDeConcretoEstructural3000PsiMuros != null && suministroVaciadoConcretoEstructural3000PsiLosaFondo != null) {

						cantidad = 100*(suministroVaciadoConcretoEstructural3000PsiLosaFondo+suministroVaciadoDeConcretoEstructural3000PsiMuros);
					}
					//Impermeabilización de estructuras con SIKAGUARD 63 o similar. 
					if (data.getCodigo().equals("UASB1.09") && alturaTotal != null && largoDimensionamiento != null) {

						cantidad = (largoDimensionamiento*4)*alturaTotal;
					}
					//Juntas de construcción
					if (data.getCodigo().equals("UASB1.10") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = 3*(anchoDimensionamineto*2+largoDimensionamiento*2);
					}
					//Suministro y colocación de baranda HG, Diámetro  1½ "
					if (data.getCodigo().equals("UASB1.11") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = 2*anchoDimensionamineto+2*largoDimensionamiento;
					}
					//Suministro en obra e instalación de escalera metálica para acceso
					if (data.getCodigo().equals("UASB1.12") && profundidadExca != null) {

						cantidad = profundidadExca ;
					}
					
					//OBRA HIDROSANITARIA
					
					//Tubería de alimentación 8" 
					if (data.getCodigo().equals("UASB2.01") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = (anchoDimensionamineto/0.5)*largoDimensionamiento;
						tuberiaAlimentacion8 = cantidad;
					}
					//Tubería de interconexión 10" aligerada
					if (data.getCodigo().equals("UASB2.02") && largoDimensionamiento != null) {

						cantidad = 2*largoDimensionamiento;
						tuberiaDeInterconexion10Aligerada = cantidad;
					}
					//Suministro, transporte e instalación de la tubería de extracción y manejo de lodos
					if (data.getCodigo().equals("UASB2.03") && tuberiaDeInterconexion10Aligerada != null && tuberiaAlimentacion8 != null) {

						cantidad = tuberiaAlimentacion8 + tuberiaDeInterconexion10Aligerada;
						
					}
					//Suministro, transporte e instalación de geomembrana captua de biogás
					if (data.getCodigo().equals("UASB2.04") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = anchoDimensionamineto*largoDimensionamiento;
						
					}
					//Remate geomembrana sobre muros
					if (data.getCodigo().equals("UASB2.05") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = (anchoDimensionamineto+0.5)*(largoDimensionamiento*0.5)*2;
						
					}
					
					//equipos 
					
					//SISTEMA DE BOMBEO INGRESO AGUA RESIDUAL - INCL CASETA
					if (data.getCodigo().equals("UASB3.01") && anchoDimensionamineto != null && largoDimensionamiento != null) {

						cantidad = 1.0;
						
					}
					
					//obra arquitectonica 
					
					//Caseta de bombeo
					
					if (data.getCodigo().equals("UASB4.01")) {
						
						double resultado;
						double k16 = FacesUtils.checkDouble(txtCaudalMaximoHorario);

						if ((k16 / 90) < 1) {
						    resultado = 1.1;
						} else if ((k16 / 90) < 2) {
						    resultado = 1.2;
						} else if ((k16 / 90) < 3) {
						    resultado = 1.4;
						} else if ((k16 / 90) < 4) {
						    resultado = 1.6;
						} else if ((k16 / 90) < 5) {
						    resultado = 1.8;
						} else if ((k16 / 90) < 6) {
						    resultado = 2;
						} else {
						    resultado = 3;
						}

						cantidad = resultado; 
						casetaDeBombeo = cantidad;
						}
					
					//Bombas
					
					if (data.getCodigo().equals("UASB4.02") && casetaDeBombeo != null) {
						cantidad = casetaDeBombeo*3; 
					}
					
					//Unidad de operaciones
					
					if (data.getCodigo().equals("UASB4.03")) {
						
						double resultado;
						double k16 = FacesUtils.checkDouble(txtCaudalMaximoHorario);

						if ((k16 / 90) < 1) {
						    resultado = 1.1;
						} else if ((k16 / 90) < 2) {
						    resultado = 1.2;
						} else if ((k16 / 90) < 3) {
						    resultado = 1.4;
						} else if ((k16 / 90) < 4) {
						    resultado = 1.6;
						} else if ((k16 / 90) < 5) {
						    resultado = 1.8;
						} else if ((k16 / 90) < 6) {
						    resultado = 2;
						} else {
						    resultado = 3;
						}

						cantidad = resultado; 
						
						}
					
					//Cerramiento
					
					if (data.getCodigo().equals("UASB4.04") && anchoDimensionamineto != null && distanciaDeLinderos != null) {
						cantidad = ((anchoDimensionamineto+distanciaDeLinderos*2)+(largoDimensionamiento+distanciaDeLinderos*2))*2; 
						cerramiento = cantidad;
					}
					
					//Empradización
					if (data.getCodigo().equals("UASB4.05") && cerramiento != null && l1m != null) {
						cantidad = Math.pow((cerramiento/4),2)-Math.pow(l1m, 2); 
					}
					
					//obra electrica
					
					//Unidad de operaciones
					
					if (data.getCodigo().equals("UASB5.01")) {
						
						double resultado;
						double k16 = FacesUtils.checkDouble(txtCaudalMaximoHorario);

						if ((k16 / 90) < 1) {
						    resultado = 1.1;
						} else if ((k16 / 90) < 2) {
						    resultado = 1.2;
						} else if ((k16 / 90) < 3) {
						    resultado = 1.4;
						} else if ((k16 / 90) < 4) {
						    resultado = 1.6;
						} else if ((k16 / 90) < 5) {
						    resultado = 1.8;
						} else if ((k16 / 90) < 6) {
						    resultado = 2;
						} else {
						    resultado = 3;
						}

						cantidad = resultado; 
						
						}
					
						//Alumbrado externo
					
					if (data.getCodigo().equals("UASB5.02")) {
						
						cantidad = 0.10; 
					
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
	
	public void onCellEditEventos(CellEditEvent evt) throws Exception {

		// caso 1 : la tabla transaccional no tiene valores Long datCompras =
		Long TecnoAgua = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
		if (TecnoAgua != null) {
			selectTecDetalle = (TecnologiaTratamientoAguaDetalleDTO) (evt.getComponent().getAttributes()
					.get("selectTecDetalle"));
			if (selectTecDetalle.getTecnologiaTratamientoAguaDetalleId() != null) {
				Long TecnoDetalleid = selectTecDetalle.getTecnologiaTratamientoAguaDetalleId().longValue();

				String columnaCell = evt.getColumn().getHeaderText();
				TecnologiaTratamientoAguaDetalle entityTecnologiaTratamientoAguaDetalle = null;
				Object oldValue = evt.getOldValue();
				Object newValue = evt.getNewValue();

				if (newValue != null) {
					entityTecnologiaTratamientoAguaDetalle = businessDelegator2View
							.getTecnologiaTratamientoAguaDetalle(TecnoDetalleid);
					if (columnaCell.equals("Unidad de medida")) {
						entityTecnologiaTratamientoAguaDetalle
								.setDescUnidadMedida(String.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("Precio unitario")) {

						entityTecnologiaTratamientoAguaDetalle
								.setValorUnitario(Double.valueOf(evt.getNewValue().toString()));
						Double valorUnitario = Double.valueOf(evt.getNewValue().toString());
						Double cantidad = entityTecnologiaTratamientoAguaDetalle.getCantidad();
						Double valorTotal = valorUnitario * cantidad;
						valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
						entityTecnologiaTratamientoAguaDetalle.setValorTotal(valorTotal);
					}

					if (columnaCell.equals("Observación")) {

						entityTecnologiaTratamientoAguaDetalle
								.setObservacion(String.valueOf(evt.getNewValue().toString()));

					}

					entity = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(TecnoAgua);
					entityTecnologiaTratamientoAguaDetalle.setTecnologiaTratamientoAguaUASBCircu(entity);
					businessDelegator2View
							.updateTecnologiaTratamientoAguaDetalle(entityTecnologiaTratamientoAguaDetalle);

					selectTecDetalle = null;
					entityTecnologiaTratamientoAguaDetalle = null;

					dataDetalle = null;
					dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(TecnoAgua);
				}

			}
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Upps!",
					"Para poder modificar la información, primero los datos deben estar grabados. "));

		}

	}
	
	

}
