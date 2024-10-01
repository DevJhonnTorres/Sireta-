package co.com.arcosoft.presentation.backingBeans;

import java.util.ArrayList;
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.io.Serializable;
import java.sql.*;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.event.RowEditEvent;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.bean.ManagedProperty;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaHumedalartificialDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura/
 *         www.zathuracode.org
 * 
 */

@ManagedBean
@ViewScoped
public class TecnologiaTratamientoAguaHumedalartificialView implements Serializable {

	private static final long serialVersionUID = 1L;

	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaHumedalartificialView.class);

	public TecnologiaTratamientoAguaHumedalartificialView() {
		super();
	}

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	private InputText txtTotalRegistros;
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

	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputText txtCaudalMaximoDiario;
	private InputText txtCaudalMaximoHorario;
	private InputText txtCaudalMaximoMensual;

	private InputText txtAlternativaStaId;
	private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
	private InputText txtApdcDbo5PercapitaKghabdia;
	private InputText txtApdcDqoPercapitaKghabdia;
	private InputText txtApdcEcoliPercapitaUfchabdia;
	private InputText txtApdcHuevosHelmintosPercapitaHuevosl;
	private InputText txtApdcNitrogenoTotalPercapitaKghabdia;
	private InputText txtApdcSstPercapitaKghabdia;
	private InputText txtApdcSulfatosPercapitaKghabdia;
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
	private InputText txtEstado;
	
	private InputText txtHuarticalculosanchoM;
	private InputText txtHuarticalculosareaSuperficialM2;
	private InputText txtHuarticalculosareaTranversalM2;
	private InputText txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;
	private InputText txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1;
	private InputText txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1;
	private InputText txtHuarticridisealturaDelMedioM;
	private InputText txtHuarticridisecargaHidraulicaCmd;
	private InputText txtHuarticridisecaudalM3d;
	private InputText txtHuarticridisedboAfluenteMgl;
	private InputText txtHuarticridisedboEfluenteEsperadoMgl;
	private InputText txtHuarticulos;
	private InputText txtHuarticuloscargaHidraulicaCmd;
	private InputText txtHuarticuloscargaHidraulicaCmd2;
	private InputText txtHuarticulosconstanteCorregidaParaTemperaturaND1;
	private InputText txtHuarticulosconstantePara20gcND1;
	private InputText txtHuarticulosdboEfluenteGm3;
	private InputText txtHuarticuloslargoM;
	private InputText txtHuarticulosnitrogenoAmoniacalEfluenteMgl;
	private InputText txtHuarticulosnoColiformesFecales100MlEfluente;
	private InputText txtHuarticulosnoColiformesFecales100MlEfluente2;
	private InputText txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho;
	private InputText txtHuarticulosrelacionLargoancho;
	private InputText txtHuarticulosremocionColiformesFecalesPorcen;
	private InputText txtHuarticulosremocionColiformesFecalesPorcen2;
	private InputText txtHuarticulosremocionDbo5Porcen;
	private InputText txtHuarticulosremocionNPorcen;
	private InputText txtHuarticulosremocionSstPorcen;
	private InputText txtHuarticulosremocionSstPorcen2;
	private InputText txtHuarticulosstEfluenteMgl;
	private InputText txtHuarticulosstEfluenteMgl2;
	private InputText txtHuarticulostiempoDeRetencionHidraulicoD;
	private InputText txtHuarticulostiempoDeRetencionHidraulicoD2;
	private InputText txtHuartidatosentraalturaDelMedioM;
	private InputText txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d;
	private InputText txtHuartidatosentraconstantePara20gcDboD1;
	private InputText txtHuartidatosentralargoDeLaRaizM;
	private InputText txtHuartidatosentrapendiente;
	private InputText txtHuartidatosentraporosidadDelMedio;
	private InputText txtHuartidatosentratemperaturaGc;
	private SelectOneMenu txtHuartidatosentratipoDeLecho;
	private InputText txtnitrogenoAmoniacalAfluente;
	//
	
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
	private List<TecnologiaTratamientoAguaHumedalartificialDTO> data;
	private TecnologiaTratamientoAguaHumedalartificialDTO selectedTecnologiaTratamientoAguaHumedalartificial;
	private TecnologiaTratamientoAguaHumedalartificial entity;
	private boolean showDialog;

	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public void rowEventListener(RowEditEvent e) {
		try {

			TecnologiaTratamientoAguaHumedalartificialDTO tecnologiaTratamientoAguaHumedalartificialDTO = (TecnologiaTratamientoAguaHumedalartificialDTO) e
					.getObject();

			if (txtAlternativaStaId == null) {
				txtAlternativaStaId = new InputText();
			}
			txtAlternativaStaId.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getAlternativaStaId());

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCaudalMaximoMensual());
			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFmmCalcu());

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}
			txtApdcColiformesFecalesPercapitaUfchabdia.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getApdcColiformesFecalesPercapitaUfchabdia());
			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}
			txtApdcDbo5PercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcDbo5PercapitaKghabdia());
			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}
			txtApdcDqoPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcDqoPercapitaKghabdia());
			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}
			txtApdcEcoliPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcEcoliPercapitaUfchabdia());
			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}
			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcHuevosHelmintosPercapitaHuevosl());
			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}
			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcNitrogenoTotalPercapitaKghabdia());
			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}
			txtApdcSstPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcSstPercapitaKghabdia());
			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}
			txtApdcSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getApdcSulfatosPercapitaKghabdia());
			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}
			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCcddDbo5AfluenteKgdia());
			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}
			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCcddDqoAfluenteKgdia());
			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}
			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCcddSstAfluenteKgdia());
			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}
			txtCcddTaTemperaturaAmbienteoc
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCcddTaTemperaturaAmbienteoc());
			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}
			txtCcddTitemperaturaAfluenteoc
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCcddTitemperaturaAfluenteoc());
			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}
			txtCdaColiformesFecalesUfc100ml
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaColiformesFecalesUfc100ml());
			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}
			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaDbomgl());
			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}
			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaDqomlg());
			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}
			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaEcoliUfc100Ml());
			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}
			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaHuevosDeHelmintosHuevoslitro());
			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}
			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaNitrogenoTotalmgl());
			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}
			txtCdaPh.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaPh());
			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}
			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaSstmgl());
			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}
			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaSulfatosmgl());
			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}
			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCdaTemperatura());
			if (txtCompania == null) {
				txtCompania = new InputText();
			}
			txtCompania.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getCompania());
			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}
			txtDdAniocenso.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdAniocenso());
			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}
			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdAreaComercial());
			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}
			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdAreaIndustrial());
			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}
			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdAreaInfiltracionHas());
			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}
			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdAreaInstitucionales());
			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}
			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalDeAguasResidualesComerciales());
			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}
			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalDeAguasResidualesDomesticas());
			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}
			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalDeAguasResidualesIndustriales());
			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}
			txtDdCaudalDeAguasResidualesInstitucionales.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalDeAguasResidualesInstitucionales());
			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}
			txtDdCaudalDeInfiltracionLs
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalDeInfiltracionLs());
			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}
			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCaudalTotalDeAguasResiduales());
			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}
			txtDdCenso2018.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCenso2018());
			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}
			txtDdCoberturaDeAlcantarillado
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdCoberturaDeAlcantarillado());
			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}
			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdDotacionNeta());
			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}
			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdFactorDeRetorno());
			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}
			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getDdFactorProduccionDeAguasResidualesComerciales());
			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}
			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getDdFactorProduccionDeAguasResidualesIndustriales());
			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
					.getDdFactorProduccionDeAguasResidualesInstitucionales());
			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}
			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdInfiltracionLshas());
			if (txtDdMunicipio == null) {
				txtDdMunicipio = new InputText();
			}
			txtDdMunicipio.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdMunicipio());
			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}
			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdNumeroDeHabitantesPorVivienda());
			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}
			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdNumeroDeUsuarios());
			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}
			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdPeriodoDeDisenio());
			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}
			txtDdPlanta.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdPlanta());
			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}
			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdPoblacionActual());
			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}
			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdPoblacionEsperada());
			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}
			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdQmedioLs());
			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}
			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdTasaGeometrica());
			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}
			txtDdcCaudalDeCadaReactor
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcCaudalDeCadaReactor());
			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}
			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcCaudalDeDiseniols());
			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}
			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcCaudalMaximols());
			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}
			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcCaudalMediols());
			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}
			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcDboMgl());
			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}
			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcDqoMgl());
			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}
			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcNumeroDeUnidades());
			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}
			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getDdcSstMgl());
			if (txtEstado == null) {
				txtEstado = new InputText();
			}
			txtEstado.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getEstado());
			if (txtHuarticalculosanchoM == null) {
				txtHuarticalculosanchoM = new InputText();
			}
			txtHuarticalculosanchoM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticalculosanchoM());
			if (txtHuarticalculosareaSuperficialM2 == null) {
				txtHuarticalculosareaSuperficialM2 = new InputText();
			}
			txtHuarticalculosareaSuperficialM2
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticalculosareaSuperficialM2());
			if (txtHuarticalculosareaTranversalM2 == null) {
				txtHuarticalculosareaTranversalM2 = new InputText();
			}
			txtHuarticalculosareaTranversalM2
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticalculosareaTranversalM2());
			if (txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve == null) {
				txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve = new InputText();
			}
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
							.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve());
			if (txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 == null) {
				txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 = new InputText();
			}
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
							.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1());
			if (txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1 == null) {
				txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1 = new InputText();
			}
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
							.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1());
			if (txtHuarticridisealturaDelMedioM == null) {
				txtHuarticridisealturaDelMedioM = new InputText();
			}
			txtHuarticridisealturaDelMedioM
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticridisealturaDelMedioM());
			if (txtHuarticridisecargaHidraulicaCmd == null) {
				txtHuarticridisecargaHidraulicaCmd = new InputText();
			}
			txtHuarticridisecargaHidraulicaCmd
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticridisecargaHidraulicaCmd());
			if (txtHuarticridisecaudalM3d == null) {
				txtHuarticridisecaudalM3d = new InputText();
			}
			txtHuarticridisecaudalM3d
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticridisecaudalM3d());
			if (txtHuarticridisedboAfluenteMgl == null) {
				txtHuarticridisedboAfluenteMgl = new InputText();
			}
			txtHuarticridisedboAfluenteMgl
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticridisedboAfluenteMgl());
			if (txtHuarticridisedboEfluenteEsperadoMgl == null) {
				txtHuarticridisedboEfluenteEsperadoMgl = new InputText();
			}
			txtHuarticridisedboEfluenteEsperadoMgl
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticridisedboEfluenteEsperadoMgl());
			if (txtHuarticulos == null) {
				txtHuarticulos = new InputText();
			}
			txtHuarticulos.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulos());
			if (txtHuarticuloscargaHidraulicaCmd == null) {
				txtHuarticuloscargaHidraulicaCmd = new InputText();
			}
			txtHuarticuloscargaHidraulicaCmd
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticuloscargaHidraulicaCmd());
			if (txtHuarticuloscargaHidraulicaCmd2 == null) {
				txtHuarticuloscargaHidraulicaCmd2 = new InputText();
			}
			txtHuarticuloscargaHidraulicaCmd2
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticuloscargaHidraulicaCmd2());
			if (txtHuarticulosconstanteCorregidaParaTemperaturaND1 == null) {
				txtHuarticulosconstanteCorregidaParaTemperaturaND1 = new InputText();
			}
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosconstanteCorregidaParaTemperaturaND1());
			if (txtHuarticulosconstantePara20gcND1 == null) {
				txtHuarticulosconstantePara20gcND1 = new InputText();
			}
			txtHuarticulosconstantePara20gcND1
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosconstantePara20gcND1());
			if (txtHuarticulosdboEfluenteGm3 == null) {
				txtHuarticulosdboEfluenteGm3 = new InputText();
			}
			txtHuarticulosdboEfluenteGm3
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosdboEfluenteGm3());
			if (txtHuarticuloslargoM == null) {
				txtHuarticuloslargoM = new InputText();
			}
			txtHuarticuloslargoM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticuloslargoM());
			if (txtHuarticulosnitrogenoAmoniacalEfluenteMgl == null) {
				txtHuarticulosnitrogenoAmoniacalEfluenteMgl = new InputText();
			}
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosnitrogenoAmoniacalEfluenteMgl());
			if (txtHuarticulosnoColiformesFecales100MlEfluente == null) {
				txtHuarticulosnoColiformesFecales100MlEfluente = new InputText();
			}
			txtHuarticulosnoColiformesFecales100MlEfluente.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosnoColiformesFecales100MlEfluente());
			if (txtHuarticulosnoColiformesFecales100MlEfluente2 == null) {
				txtHuarticulosnoColiformesFecales100MlEfluente2 = new InputText();
			}
			txtHuarticulosnoColiformesFecales100MlEfluente2.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosnoColiformesFecales100MlEfluente2());
			if (txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho == null) {
				txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho = new InputText();
			}
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
					.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho());
			if (txtHuarticulosrelacionLargoancho == null) {
				txtHuarticulosrelacionLargoancho = new InputText();
			}
			txtHuarticulosrelacionLargoancho
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosrelacionLargoancho());
			if (txtHuarticulosremocionColiformesFecalesPorcen == null) {
				txtHuarticulosremocionColiformesFecalesPorcen = new InputText();
			}
			txtHuarticulosremocionColiformesFecalesPorcen.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionColiformesFecalesPorcen());
			if (txtHuarticulosremocionColiformesFecalesPorcen2 == null) {
				txtHuarticulosremocionColiformesFecalesPorcen2 = new InputText();
			}
			txtHuarticulosremocionColiformesFecalesPorcen2.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionColiformesFecalesPorcen2());
			if (txtHuarticulosremocionDbo5Porcen == null) {
				txtHuarticulosremocionDbo5Porcen = new InputText();
			}
			txtHuarticulosremocionDbo5Porcen
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionDbo5Porcen());
			if (txtHuarticulosremocionNPorcen == null) {
				txtHuarticulosremocionNPorcen = new InputText();
			}
			txtHuarticulosremocionNPorcen
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionNPorcen());
			if (txtHuarticulosremocionSstPorcen == null) {
				txtHuarticulosremocionSstPorcen = new InputText();
			}
			txtHuarticulosremocionSstPorcen
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionSstPorcen());
			if (txtHuarticulosremocionSstPorcen2 == null) {
				txtHuarticulosremocionSstPorcen2 = new InputText();
			}
			txtHuarticulosremocionSstPorcen2
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosremocionSstPorcen2());
			if (txtHuarticulosstEfluenteMgl == null) {
				txtHuarticulosstEfluenteMgl = new InputText();
			}
			txtHuarticulosstEfluenteMgl
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosstEfluenteMgl());
			if (txtHuarticulosstEfluenteMgl2 == null) {
				txtHuarticulosstEfluenteMgl2 = new InputText();
			}
			txtHuarticulosstEfluenteMgl2
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulosstEfluenteMgl2());
			if (txtHuarticulostiempoDeRetencionHidraulicoD == null) {
				txtHuarticulostiempoDeRetencionHidraulicoD = new InputText();
			}
			txtHuarticulostiempoDeRetencionHidraulicoD.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulostiempoDeRetencionHidraulicoD());
			if (txtHuarticulostiempoDeRetencionHidraulicoD2 == null) {
				txtHuarticulostiempoDeRetencionHidraulicoD2 = new InputText();
			}
			txtHuarticulostiempoDeRetencionHidraulicoD2.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuarticulostiempoDeRetencionHidraulicoD2());
			if (txtHuartidatosentraalturaDelMedioM == null) {
				txtHuartidatosentraalturaDelMedioM = new InputText();
			}
			txtHuartidatosentraalturaDelMedioM
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentraalturaDelMedioM());
			if (txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d == null) {
				txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d = new InputText();
			}
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO
							.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d());
			if (txtHuartidatosentraconstantePara20gcDboD1 == null) {
				txtHuartidatosentraconstantePara20gcDboD1 = new InputText();
			}
			txtHuartidatosentraconstantePara20gcDboD1.setValue(
					tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentraconstantePara20gcDboD1());
			if (txtHuartidatosentralargoDeLaRaizM == null) {
				txtHuartidatosentralargoDeLaRaizM = new InputText();
			}
			txtHuartidatosentralargoDeLaRaizM
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentralargoDeLaRaizM());
			if (txtHuartidatosentrapendiente == null) {
				txtHuartidatosentrapendiente = new InputText();
			}
			txtHuartidatosentrapendiente
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentrapendiente());
			if (txtHuartidatosentraporosidadDelMedio == null) {
				txtHuartidatosentraporosidadDelMedio = new InputText();
			}
			txtHuartidatosentraporosidadDelMedio
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentraporosidadDelMedio());
			if (txtHuartidatosentratemperaturaGc == null) {
				txtHuartidatosentratemperaturaGc = new InputText();
			}
			txtHuartidatosentratemperaturaGc
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentratemperaturaGc());
			if (txtHuartidatosentratipoDeLecho == null) {
				txtHuartidatosentratipoDeLecho = new SelectOneMenu();
			}
			txtHuartidatosentratipoDeLecho
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getHuartidatosentratipoDeLecho());
			if (txtPorcenAdministracion == null) {
				txtPorcenAdministracion = new InputText();
			}
			txtPorcenAdministracion.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getPorcenAdministracion());
			if (txtPorcenImprevistos == null) {
				txtPorcenImprevistos = new InputText();
			}
			txtPorcenImprevistos.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getPorcenImprevistos());
			if (txtPorcenIvaSobreUtilidad == null) {
				txtPorcenIvaSobreUtilidad = new InputText();
			}
			txtPorcenIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getPorcenIvaSobreUtilidad());
			if (txtPorcenUtilidad == null) {
				txtPorcenUtilidad = new InputText();
			}
			txtPorcenUtilidad.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getPorcenUtilidad());
			if (txtSubtotalCostoOcv == null) {
				txtSubtotalCostoOcv = new InputText();
			}
			txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcv());
			if (txtSubtotalCostoOcvAdministracion == null) {
				txtSubtotalCostoOcvAdministracion = new InputText();
			}
			txtSubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcvAdministracion());
			if (txtSubtotalCostoOcvImprevistos == null) {
				txtSubtotalCostoOcvImprevistos = new InputText();
			}
			txtSubtotalCostoOcvImprevistos
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcvImprevistos());
			if (txtSubtotalCostoOcvIvaEquipos == null) {
				txtSubtotalCostoOcvIvaEquipos = new InputText();
			}
			txtSubtotalCostoOcvIvaEquipos
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcvIvaEquipos());
			if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
				txtSubtotalCostoOcvIvaSobreUtilidad = new InputText();
			}
			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcvIvaSobreUtilidad());
			if (txtSubtotalCostoOcvUtilidad == null) {
				txtSubtotalCostoOcvUtilidad = new InputText();
			}
			txtSubtotalCostoOcvUtilidad
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalCostoOcvUtilidad());
			if (txtSubtotalRecursos == null) {
				txtSubtotalRecursos = new InputText();
			}
			txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getSubtotalRecursos());
			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}
			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getTipoTecnologia());
			if (txtTotalCostoOcvPrimerAnio == null) {
				txtTotalCostoOcvPrimerAnio = new InputText();
			}
			txtTotalCostoOcvPrimerAnio
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getTotalCostoOcvPrimerAnio());
			if (txtTotalCostoOcvPrimerProyectado == null) {
				txtTotalCostoOcvPrimerProyectado = new InputText();
			}
			txtTotalCostoOcvPrimerProyectado
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getTotalCostoOcvPrimerProyectado());
			if (txtUsruAlturaTotalM == null) {
				txtUsruAlturaTotalM = new InputText();
			}
			txtUsruAlturaTotalM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruAlturaTotalM());
			if (txtUsruAlturaUtilM == null) {
				txtUsruAlturaUtilM = new InputText();
			}
			txtUsruAlturaUtilM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruAlturaUtilM());
			if (txtUsruDistanciaALinderosM == null) {
				txtUsruDistanciaALinderosM = new InputText();
			}
			txtUsruDistanciaALinderosM
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruDistanciaALinderosM());
			if (txtUsruEspesorDeLosaM == null) {
				txtUsruEspesorDeLosaM = new InputText();
			}
			txtUsruEspesorDeLosaM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruEspesorDeLosaM());
			if (txtUsruEspesorDeMurosM == null) {
				txtUsruEspesorDeMurosM = new InputText();
			}
			txtUsruEspesorDeMurosM.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruEspesorDeMurosM());
			if (txtUsruL1M == null) {
				txtUsruL1M = new InputText();
			}
			txtUsruL1M.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruL1M());
			if (txtUsruProfundidadDeExcavacionM == null) {
				txtUsruProfundidadDeExcavacionM = new InputText();
			}
			txtUsruProfundidadDeExcavacionM
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsruProfundidadDeExcavacionM());
			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}
			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getUsuarioDigitacion());
			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}
			txtTecnologiaTratamientoAguaId
					.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getTecnologiaTratamientoAguaId());
			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}
			txtFechaCreacion.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFechaCreacion());
			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}
			txtFechaModificacion.setValue(tecnologiaTratamientoAguaHumedalartificialDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);

			action_modify();

		} catch (Exception ex) {

		}

	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAguaHumedalartificial = null;
		setShowDialog(true);
		return "";
	}

	public String action_clear() {

		entity = null;
		selectedTecnologiaTratamientoAguaHumedalartificial = null;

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
		if (txtEstado != null) {
			txtEstado.setValue(null);
			txtEstado.setDisabled(true);
		}
		if (txtHuarticalculosanchoM != null) {
			txtHuarticalculosanchoM.setValue(null);
			txtHuarticalculosanchoM.setDisabled(true);
		}
		if (txtHuarticalculosareaSuperficialM2 != null) {
			txtHuarticalculosareaSuperficialM2.setValue(null);
			txtHuarticalculosareaSuperficialM2.setDisabled(true);
		}
		if (txtHuarticalculosareaTranversalM2 != null) {
			txtHuarticalculosareaTranversalM2.setValue(null);
			txtHuarticalculosareaTranversalM2.setDisabled(true);
		}
		if (txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve != null) {
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setValue(null);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setDisabled(true);
		}
		if (txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 != null) {
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1.setValue(null);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1.setDisabled(true);
		}
		if (txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1 != null) {
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setValue(null);
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setDisabled(true);
		}
		if (txtHuarticridisealturaDelMedioM != null) {
			txtHuarticridisealturaDelMedioM.setValue(null);
			txtHuarticridisealturaDelMedioM.setDisabled(true);
		}
		if (txtHuarticridisecargaHidraulicaCmd != null) {
			txtHuarticridisecargaHidraulicaCmd.setValue(null);
			txtHuarticridisecargaHidraulicaCmd.setDisabled(true);
		}
		if (txtHuarticridisecaudalM3d != null) {
			txtHuarticridisecaudalM3d.setValue(null);
			txtHuarticridisecaudalM3d.setDisabled(true);
		}
		if (txtHuarticridisedboAfluenteMgl != null) {
			txtHuarticridisedboAfluenteMgl.setValue(null);
			txtHuarticridisedboAfluenteMgl.setDisabled(true);
		}
		if (txtHuarticridisedboEfluenteEsperadoMgl != null) {
			txtHuarticridisedboEfluenteEsperadoMgl.setValue(null);
			txtHuarticridisedboEfluenteEsperadoMgl.setDisabled(true);
		}
		if (txtHuarticulos != null) {
			txtHuarticulos.setValue(null);
			txtHuarticulos.setDisabled(true);
		}
		if (txtHuarticuloscargaHidraulicaCmd != null) {
			txtHuarticuloscargaHidraulicaCmd.setValue(null);
			txtHuarticuloscargaHidraulicaCmd.setDisabled(true);
		}
		if (txtHuarticuloscargaHidraulicaCmd2 != null) {
			txtHuarticuloscargaHidraulicaCmd2.setValue(null);
			txtHuarticuloscargaHidraulicaCmd2.setDisabled(true);
		}
		if (txtHuarticulosconstanteCorregidaParaTemperaturaND1 != null) {
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setValue(null);
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setDisabled(true);
		}
		if (txtHuarticulosconstantePara20gcND1 != null) {
			txtHuarticulosconstantePara20gcND1.setValue(null);
			txtHuarticulosconstantePara20gcND1.setDisabled(true);
		}
		if (txtHuarticulosdboEfluenteGm3 != null) {
			txtHuarticulosdboEfluenteGm3.setValue(null);
			txtHuarticulosdboEfluenteGm3.setDisabled(true);
		}
		if (txtHuarticuloslargoM != null) {
			txtHuarticuloslargoM.setValue(null);
			txtHuarticuloslargoM.setDisabled(true);
		}
		if (txtHuarticulosnitrogenoAmoniacalEfluenteMgl != null) {
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setValue(null);
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setDisabled(true);
		}
		if (txtHuarticulosnoColiformesFecales100MlEfluente != null) {
			txtHuarticulosnoColiformesFecales100MlEfluente.setValue(null);
			txtHuarticulosnoColiformesFecales100MlEfluente.setDisabled(true);
		}
		if (txtHuarticulosnoColiformesFecales100MlEfluente2 != null) {
			txtHuarticulosnoColiformesFecales100MlEfluente2.setValue(null);
			txtHuarticulosnoColiformesFecales100MlEfluente2.setDisabled(true);
		}
		if (txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho != null) {
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setValue(null);
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setDisabled(true);
		}
		if (txtHuarticulosrelacionLargoancho != null) {
			txtHuarticulosrelacionLargoancho.setValue(null);
			txtHuarticulosrelacionLargoancho.setDisabled(true);
		}
		if (txtHuarticulosremocionColiformesFecalesPorcen != null) {
			txtHuarticulosremocionColiformesFecalesPorcen.setValue(null);
			txtHuarticulosremocionColiformesFecalesPorcen.setDisabled(true);
		}
		if (txtHuarticulosremocionColiformesFecalesPorcen2 != null) {
			txtHuarticulosremocionColiformesFecalesPorcen2.setValue(null);
			txtHuarticulosremocionColiformesFecalesPorcen2.setDisabled(true);
		}
		if (txtHuarticulosremocionDbo5Porcen != null) {
			txtHuarticulosremocionDbo5Porcen.setValue(null);
			txtHuarticulosremocionDbo5Porcen.setDisabled(true);
		}
		if (txtHuarticulosremocionNPorcen != null) {
			txtHuarticulosremocionNPorcen.setValue(null);
			txtHuarticulosremocionNPorcen.setDisabled(true);
		}
		if (txtHuarticulosremocionSstPorcen != null) {
			txtHuarticulosremocionSstPorcen.setValue(null);
			txtHuarticulosremocionSstPorcen.setDisabled(true);
		}
		if (txtHuarticulosremocionSstPorcen2 != null) {
			txtHuarticulosremocionSstPorcen2.setValue(null);
			txtHuarticulosremocionSstPorcen2.setDisabled(true);
		}
		if (txtHuarticulosstEfluenteMgl != null) {
			txtHuarticulosstEfluenteMgl.setValue(null);
			txtHuarticulosstEfluenteMgl.setDisabled(true);
		}
		if (txtHuarticulosstEfluenteMgl2 != null) {
			txtHuarticulosstEfluenteMgl2.setValue(null);
			txtHuarticulosstEfluenteMgl2.setDisabled(true);
		}
		if (txtHuarticulostiempoDeRetencionHidraulicoD != null) {
			txtHuarticulostiempoDeRetencionHidraulicoD.setValue(null);
			txtHuarticulostiempoDeRetencionHidraulicoD.setDisabled(true);
		}
		if (txtHuarticulostiempoDeRetencionHidraulicoD2 != null) {
			txtHuarticulostiempoDeRetencionHidraulicoD2.setValue(null);
			txtHuarticulostiempoDeRetencionHidraulicoD2.setDisabled(true);
		}
		if (txtHuartidatosentraalturaDelMedioM != null) {
			txtHuartidatosentraalturaDelMedioM.setValue(null);
			txtHuartidatosentraalturaDelMedioM.setDisabled(true);
		}
		if (txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d != null) {
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d.setValue(null);
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d.setDisabled(true);
		}
		if (txtHuartidatosentraconstantePara20gcDboD1 != null) {
			txtHuartidatosentraconstantePara20gcDboD1.setValue(null);
			txtHuartidatosentraconstantePara20gcDboD1.setDisabled(true);
		}
		if (txtHuartidatosentralargoDeLaRaizM != null) {
			txtHuartidatosentralargoDeLaRaizM.setValue(null);
			txtHuartidatosentralargoDeLaRaizM.setDisabled(true);
		}
		if (txtHuartidatosentrapendiente != null) {
			txtHuartidatosentrapendiente.setValue(null);
			txtHuartidatosentrapendiente.setDisabled(true);
		}
		if (txtHuartidatosentraporosidadDelMedio != null) {
			txtHuartidatosentraporosidadDelMedio.setValue(null);
			txtHuartidatosentraporosidadDelMedio.setDisabled(true);
		}
		if (txtHuartidatosentratemperaturaGc != null) {
			txtHuartidatosentratemperaturaGc.setValue(null);
			txtHuartidatosentratemperaturaGc.setDisabled(true);
		}
		if (txtHuartidatosentratipoDeLecho != null) {
			txtHuartidatosentratipoDeLecho.setValue(null);
			txtHuartidatosentratipoDeLecho.setDisabled(true);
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
			entity = tecnologiaTratamientoAguaId != null
					? businessDelegator2View.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {

			txtFmd.setDisabled(false);
			txtFmdCalcu.setDisabled(false);
			txtFmh.setDisabled(false);
			txtFmhCalcu.setDisabled(false);
			txtFmm.setDisabled(false);
			txtFmmCalcu.setDisabled(false);
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoMensual.setDisabled(false);

			txtAlternativaStaId.setDisabled(false);
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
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
			txtHuarticalculosanchoM.setDisabled(false);
			txtHuarticalculosareaSuperficialM2.setDisabled(false);
			txtHuarticalculosareaTranversalM2.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setDisabled(false);
			txtHuarticridisealturaDelMedioM.setDisabled(false);
			txtHuarticridisecargaHidraulicaCmd.setDisabled(false);
			txtHuarticridisecaudalM3d.setDisabled(false);
			txtHuarticridisedboAfluenteMgl.setDisabled(false);
			txtHuarticridisedboEfluenteEsperadoMgl.setDisabled(false);
			txtHuarticulos.setDisabled(false);
			txtHuarticuloscargaHidraulicaCmd.setDisabled(false);
			txtHuarticuloscargaHidraulicaCmd2.setDisabled(false);
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setDisabled(false);
			txtHuarticulosconstantePara20gcND1.setDisabled(false);
			txtHuarticulosdboEfluenteGm3.setDisabled(false);
			txtHuarticuloslargoM.setDisabled(false);
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setDisabled(false);
			txtHuarticulosnoColiformesFecales100MlEfluente.setDisabled(false);
			txtHuarticulosnoColiformesFecales100MlEfluente2.setDisabled(false);
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setDisabled(false);
			txtHuarticulosrelacionLargoancho.setDisabled(false);
			txtHuarticulosremocionColiformesFecalesPorcen.setDisabled(false);
			txtHuarticulosremocionColiformesFecalesPorcen2.setDisabled(false);
			txtHuarticulosremocionDbo5Porcen.setDisabled(false);
			txtHuarticulosremocionNPorcen.setDisabled(false);
			txtHuarticulosremocionSstPorcen.setDisabled(false);
			txtHuarticulosremocionSstPorcen2.setDisabled(false);
			txtHuarticulosstEfluenteMgl.setDisabled(false);
			txtHuarticulosstEfluenteMgl2.setDisabled(false);
			txtHuarticulostiempoDeRetencionHidraulicoD.setDisabled(false);
			txtHuarticulostiempoDeRetencionHidraulicoD2.setDisabled(false);
			txtHuartidatosentraalturaDelMedioM.setDisabled(false);
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d.setDisabled(false);
			txtHuartidatosentraconstantePara20gcDboD1.setDisabled(false);
			txtHuartidatosentralargoDeLaRaizM.setDisabled(false);
			txtHuartidatosentrapendiente.setDisabled(false);
			txtHuartidatosentraporosidadDelMedio.setDisabled(false);
			txtHuartidatosentratemperaturaGc.setDisabled(false);
			txtHuartidatosentratipoDeLecho.setDisabled(false);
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

			txtCaudalMaximoDiario.setValue(entity.getCaudalMaximoDiario());
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoHorario.setValue(entity.getCaudalMaximoHorario());
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoMensual.setValue(entity.getCaudalMaximoMensual());
			txtCaudalMaximoMensual.setDisabled(false);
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
			txtHuarticalculosanchoM.setValue(entity.getHuarticalculosanchoM());
			txtHuarticalculosanchoM.setDisabled(false);
			txtHuarticalculosareaSuperficialM2.setValue(entity.getHuarticalculosareaSuperficialM2());
			txtHuarticalculosareaSuperficialM2.setDisabled(false);
			txtHuarticalculosareaTranversalM2.setValue(entity.getHuarticalculosareaTranversalM2());
			txtHuarticalculosareaTranversalM2.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve
					.setValue(entity.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve());
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1
					.setValue(entity.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1());
			txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1.setDisabled(false);
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1
					.setValue(entity.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1());
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setDisabled(false);
			txtHuarticridisealturaDelMedioM.setValue(entity.getHuarticridisealturaDelMedioM());
			txtHuarticridisealturaDelMedioM.setDisabled(false);
			txtHuarticridisecargaHidraulicaCmd.setValue(entity.getHuarticridisecargaHidraulicaCmd());
			txtHuarticridisecargaHidraulicaCmd.setDisabled(false);
			txtHuarticridisecaudalM3d.setValue(entity.getHuarticridisecaudalM3d());
			txtHuarticridisecaudalM3d.setDisabled(false);
			txtHuarticridisedboAfluenteMgl.setValue(entity.getHuarticridisedboAfluenteMgl());
			txtHuarticridisedboAfluenteMgl.setDisabled(false);
			txtHuarticridisedboEfluenteEsperadoMgl.setValue(entity.getHuarticridisedboEfluenteEsperadoMgl());
			txtHuarticridisedboEfluenteEsperadoMgl.setDisabled(false);
			txtHuarticulos.setValue(entity.getHuarticulos());
			txtHuarticulos.setDisabled(false);
			txtHuarticuloscargaHidraulicaCmd.setValue(entity.getHuarticuloscargaHidraulicaCmd());
			txtHuarticuloscargaHidraulicaCmd.setDisabled(false);
			txtHuarticuloscargaHidraulicaCmd2.setValue(entity.getHuarticuloscargaHidraulicaCmd2());
			txtHuarticuloscargaHidraulicaCmd2.setDisabled(false);
			txtHuarticulosconstanteCorregidaParaTemperaturaND1
					.setValue(entity.getHuarticulosconstanteCorregidaParaTemperaturaND1());
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setDisabled(false);
			txtHuarticulosconstantePara20gcND1.setValue(entity.getHuarticulosconstantePara20gcND1());
			txtHuarticulosconstantePara20gcND1.setDisabled(false);
			txtHuarticulosdboEfluenteGm3.setValue(entity.getHuarticulosdboEfluenteGm3());
			txtHuarticulosdboEfluenteGm3.setDisabled(false);
			txtHuarticuloslargoM.setValue(entity.getHuarticuloslargoM());
			txtHuarticuloslargoM.setDisabled(false);
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setValue(entity.getHuarticulosnitrogenoAmoniacalEfluenteMgl());
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setDisabled(false);
			txtHuarticulosnoColiformesFecales100MlEfluente
					.setValue(entity.getHuarticulosnoColiformesFecales100MlEfluente());
			txtHuarticulosnoColiformesFecales100MlEfluente.setDisabled(false);
			txtHuarticulosnoColiformesFecales100MlEfluente2
					.setValue(entity.getHuarticulosnoColiformesFecales100MlEfluente2());
			txtHuarticulosnoColiformesFecales100MlEfluente2.setDisabled(false);
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho
					.setValue(entity.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho());
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setDisabled(false);
			txtHuarticulosrelacionLargoancho.setValue(entity.getHuarticulosrelacionLargoancho());
			txtHuarticulosrelacionLargoancho.setDisabled(false);
			txtHuarticulosremocionColiformesFecalesPorcen
					.setValue(entity.getHuarticulosremocionColiformesFecalesPorcen());
			txtHuarticulosremocionColiformesFecalesPorcen.setDisabled(false);
			txtHuarticulosremocionColiformesFecalesPorcen2
					.setValue(entity.getHuarticulosremocionColiformesFecalesPorcen2());
			txtHuarticulosremocionColiformesFecalesPorcen2.setDisabled(false);
			txtHuarticulosremocionDbo5Porcen.setValue(entity.getHuarticulosremocionDbo5Porcen());
			txtHuarticulosremocionDbo5Porcen.setDisabled(false);
			txtHuarticulosremocionNPorcen.setValue(entity.getHuarticulosremocionNPorcen());
			txtHuarticulosremocionNPorcen.setDisabled(false);
			txtHuarticulosremocionSstPorcen.setValue(entity.getHuarticulosremocionSstPorcen());
			txtHuarticulosremocionSstPorcen.setDisabled(false);
			txtHuarticulosremocionSstPorcen2.setValue(entity.getHuarticulosremocionSstPorcen2());
			txtHuarticulosremocionSstPorcen2.setDisabled(false);
			txtHuarticulosstEfluenteMgl.setValue(entity.getHuarticulosstEfluenteMgl());
			txtHuarticulosstEfluenteMgl.setDisabled(false);
			txtHuarticulosstEfluenteMgl2.setValue(entity.getHuarticulosstEfluenteMgl2());
			txtHuarticulosstEfluenteMgl2.setDisabled(false);
			txtHuarticulostiempoDeRetencionHidraulicoD.setValue(entity.getHuarticulostiempoDeRetencionHidraulicoD());
			txtHuarticulostiempoDeRetencionHidraulicoD.setDisabled(false);
			txtHuarticulostiempoDeRetencionHidraulicoD2.setValue(entity.getHuarticulostiempoDeRetencionHidraulicoD2());
			txtHuarticulostiempoDeRetencionHidraulicoD2.setDisabled(false);
			txtHuartidatosentraalturaDelMedioM.setValue(entity.getHuartidatosentraalturaDelMedioM());
			txtHuartidatosentraalturaDelMedioM.setDisabled(false);
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d
					.setValue(entity.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d());
			txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d.setDisabled(false);
			txtHuartidatosentraconstantePara20gcDboD1.setValue(entity.getHuartidatosentraconstantePara20gcDboD1());
			txtHuartidatosentraconstantePara20gcDboD1.setDisabled(false);
			txtHuartidatosentralargoDeLaRaizM.setValue(entity.getHuartidatosentralargoDeLaRaizM());
			txtHuartidatosentralargoDeLaRaizM.setDisabled(false);
			txtHuartidatosentrapendiente.setValue(entity.getHuartidatosentrapendiente());
			txtHuartidatosentrapendiente.setDisabled(false);
			txtHuartidatosentraporosidadDelMedio.setValue(entity.getHuartidatosentraporosidadDelMedio());
			txtHuartidatosentraporosidadDelMedio.setDisabled(false);
			txtHuartidatosentratemperaturaGc.setValue(entity.getHuartidatosentratemperaturaGc());
			txtHuartidatosentratemperaturaGc.setDisabled(false);
			txtHuartidatosentratipoDeLecho.setValue(entity.getHuartidatosentratipoDeLecho());
			txtHuartidatosentratipoDeLecho.setDisabled(false);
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

		selectedTecnologiaTratamientoAguaHumedalartificial = (TecnologiaTratamientoAguaHumedalartificialDTO) (evt
				.getComponent().getAttributes().get("selectedTecnologiaTratamientoAguaHumedalartificial"));
		txtAlternativaStaId.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getAlternativaStaId());
		txtAlternativaStaId.setDisabled(false);

		txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCaudalMaximoDiario());
		txtCaudalMaximoDiario.setDisabled(false);
		txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCaudalMaximoHorario());
		txtCaudalMaximoHorario.setDisabled(false);
		txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCaudalMaximoMensual());
		txtCaudalMaximoMensual.setDisabled(false);
		txtFmd.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmd());
		txtFmd.setDisabled(false);
		txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmdCalcu());
		txtFmdCalcu.setDisabled(false);
		txtFmh.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmh());
		txtFmh.setDisabled(false);
		txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmhCalcu());
		txtFmhCalcu.setDisabled(false);
		txtFmm.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmm());
		txtFmm.setDisabled(false);
		txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFmmCalcu());
		txtFmmCalcu.setDisabled(false);

		txtApdcColiformesFecalesPercapitaUfchabdia.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getApdcColiformesFecalesPercapitaUfchabdia());
		txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
		txtApdcDbo5PercapitaKghabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcDbo5PercapitaKghabdia());
		txtApdcDbo5PercapitaKghabdia.setDisabled(false);
		txtApdcDqoPercapitaKghabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcDqoPercapitaKghabdia());
		txtApdcDqoPercapitaKghabdia.setDisabled(false);
		txtApdcEcoliPercapitaUfchabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcEcoliPercapitaUfchabdia());
		txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
		txtApdcHuevosHelmintosPercapitaHuevosl
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcHuevosHelmintosPercapitaHuevosl());
		txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
		txtApdcNitrogenoTotalPercapitaKghabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcNitrogenoTotalPercapitaKghabdia());
		txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
		txtApdcSstPercapitaKghabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcSstPercapitaKghabdia());
		txtApdcSstPercapitaKghabdia.setDisabled(false);
		txtApdcSulfatosPercapitaKghabdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getApdcSulfatosPercapitaKghabdia());
		txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
		txtCcddDbo5AfluenteKgdia
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCcddDbo5AfluenteKgdia());
		txtCcddDbo5AfluenteKgdia.setDisabled(false);
		txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCcddDqoAfluenteKgdia());
		txtCcddDqoAfluenteKgdia.setDisabled(false);
		txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCcddSstAfluenteKgdia());
		txtCcddSstAfluenteKgdia.setDisabled(false);
		txtCcddTaTemperaturaAmbienteoc
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCcddTaTemperaturaAmbienteoc());
		txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
		txtCcddTitemperaturaAfluenteoc
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCcddTitemperaturaAfluenteoc());
		txtCcddTitemperaturaAfluenteoc.setDisabled(false);
		txtCdaColiformesFecalesUfc100ml
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaColiformesFecalesUfc100ml());
		txtCdaColiformesFecalesUfc100ml.setDisabled(false);
		txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaDbomgl());
		txtCdaDbomgl.setDisabled(false);
		txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaDqomlg());
		txtCdaDqomlg.setDisabled(false);
		txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaEcoliUfc100Ml());
		txtCdaEcoliUfc100Ml.setDisabled(false);
		txtCdaHuevosDeHelmintosHuevoslitro
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaHuevosDeHelmintosHuevoslitro());
		txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaNitrogenoTotalmgl());
		txtCdaNitrogenoTotalmgl.setDisabled(false);
		txtCdaPh.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaPh());
		txtCdaPh.setDisabled(false);
		txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaSstmgl());
		txtCdaSstmgl.setDisabled(false);
		txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaSulfatosmgl());
		txtCdaSulfatosmgl.setDisabled(false);
		txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCdaTemperatura());
		txtCdaTemperatura.setDisabled(false);
		txtCompania.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getCompania());
		txtCompania.setDisabled(false);
		txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdAniocenso());
		txtDdAniocenso.setDisabled(false);
		txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdAreaComercial());
		txtDdAreaComercial.setDisabled(false);
		txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdAreaIndustrial());
		txtDdAreaIndustrial.setDisabled(false);
		txtDdAreaInfiltracionHas
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdAreaInfiltracionHas());
		txtDdAreaInfiltracionHas.setDisabled(false);
		txtDdAreaInstitucionales
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdAreaInstitucionales());
		txtDdAreaInstitucionales.setDisabled(false);
		txtDdCaudalDeAguasResidualesComerciales
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalDeAguasResidualesComerciales());
		txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
		txtDdCaudalDeAguasResidualesDomesticas
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalDeAguasResidualesDomesticas());
		txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
		txtDdCaudalDeAguasResidualesIndustriales.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalDeAguasResidualesIndustriales());
		txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
		txtDdCaudalDeAguasResidualesInstitucionales.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalDeAguasResidualesInstitucionales());
		txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdCaudalDeInfiltracionLs
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalDeInfiltracionLs());
		txtDdCaudalDeInfiltracionLs.setDisabled(false);
		txtDdCaudalTotalDeAguasResiduales
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCaudalTotalDeAguasResiduales());
		txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
		txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCenso2018());
		txtDdCenso2018.setDisabled(false);
		txtDdCoberturaDeAlcantarillado
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdCoberturaDeAlcantarillado());
		txtDdCoberturaDeAlcantarillado.setDisabled(false);
		txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdDotacionNeta());
		txtDdDotacionNeta.setDisabled(false);
		txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdFactorDeRetorno());
		txtDdFactorDeRetorno.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getDdFactorProduccionDeAguasResidualesComerciales());
		txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
				.getDdFactorProduccionDeAguasResidualesIndustriales());
		txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesInstitucionales
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
						.getDdFactorProduccionDeAguasResidualesInstitucionales());
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdInfiltracionLshas());
		txtDdInfiltracionLshas.setDisabled(false);
		txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdMunicipio());
		txtDdMunicipio.setDisabled(false);
		txtDdNumeroDeHabitantesPorVivienda
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdNumeroDeHabitantesPorVivienda());
		txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
		txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdNumeroDeUsuarios());
		txtDdNumeroDeUsuarios.setDisabled(false);
		txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdPeriodoDeDisenio());
		txtDdPeriodoDeDisenio.setDisabled(false);
		txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdPlanta());
		txtDdPlanta.setDisabled(false);
		txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdPoblacionActual());
		txtDdPoblacionActual.setDisabled(false);
		txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdPoblacionEsperada());
		txtDdPoblacionEsperada.setDisabled(false);
		txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdQmedioLs());
		txtDdQmedioLs.setDisabled(false);
		txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdTasaGeometrica());
		txtDdTasaGeometrica.setDisabled(false);
		txtDdcCaudalDeCadaReactor
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcCaudalDeCadaReactor());
		txtDdcCaudalDeCadaReactor.setDisabled(false);
		txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcCaudalDeDiseniols());
		txtDdcCaudalDeDiseniols.setDisabled(false);
		txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcCaudalMaximols());
		txtDdcCaudalMaximols.setDisabled(false);
		txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcCaudalMediols());
		txtDdcCaudalMediols.setDisabled(false);
		txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcDboMgl());
		txtDdcDboMgl.setDisabled(false);
		txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcDqoMgl());
		txtDdcDqoMgl.setDisabled(false);
		txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcNumeroDeUnidades());
		txtDdcNumeroDeUnidades.setDisabled(false);
		txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getDdcSstMgl());
		txtDdcSstMgl.setDisabled(false);
		txtEstado.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getEstado());
		txtEstado.setDisabled(false);
		txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFechaCreacion());
		txtFechaCreacion.setDisabled(false);
		txtFechaModificacion.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getFechaModificacion());
		txtFechaModificacion.setDisabled(false);
		txtHuarticalculosanchoM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticalculosanchoM());
		txtHuarticalculosanchoM.setDisabled(false);
		txtHuarticalculosareaSuperficialM2
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticalculosareaSuperficialM2());
		txtHuarticalculosareaSuperficialM2.setDisabled(false);
		txtHuarticalculosareaTranversalM2
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticalculosareaTranversalM2());
		txtHuarticalculosareaTranversalM2.setDisabled(false);
		txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
						.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve());
		txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setDisabled(false);
		txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
						.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1());
		txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1.setDisabled(false);
		txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
						.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1());
		txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setDisabled(false);
		txtHuarticridisealturaDelMedioM
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticridisealturaDelMedioM());
		txtHuarticridisealturaDelMedioM.setDisabled(false);
		txtHuarticridisecargaHidraulicaCmd
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticridisecargaHidraulicaCmd());
		txtHuarticridisecargaHidraulicaCmd.setDisabled(false);
		txtHuarticridisecaudalM3d
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticridisecaudalM3d());
		txtHuarticridisecaudalM3d.setDisabled(false);
		txtHuarticridisedboAfluenteMgl
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticridisedboAfluenteMgl());
		txtHuarticridisedboAfluenteMgl.setDisabled(false);
		txtHuarticridisedboEfluenteEsperadoMgl
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticridisedboEfluenteEsperadoMgl());
		txtHuarticridisedboEfluenteEsperadoMgl.setDisabled(false);
		txtHuarticulos.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulos());
		txtHuarticulos.setDisabled(false);
		txtHuarticuloscargaHidraulicaCmd
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticuloscargaHidraulicaCmd());
		txtHuarticuloscargaHidraulicaCmd.setDisabled(false);
		txtHuarticuloscargaHidraulicaCmd2
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticuloscargaHidraulicaCmd2());
		txtHuarticuloscargaHidraulicaCmd2.setDisabled(false);
		txtHuarticulosconstanteCorregidaParaTemperaturaND1.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
				.getHuarticulosconstanteCorregidaParaTemperaturaND1());
		txtHuarticulosconstanteCorregidaParaTemperaturaND1.setDisabled(false);
		txtHuarticulosconstantePara20gcND1
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosconstantePara20gcND1());
		txtHuarticulosconstantePara20gcND1.setDisabled(false);
		txtHuarticulosdboEfluenteGm3
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosdboEfluenteGm3());
		txtHuarticulosdboEfluenteGm3.setDisabled(false);
		txtHuarticuloslargoM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticuloslargoM());
		txtHuarticuloslargoM.setDisabled(false);
		txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosnitrogenoAmoniacalEfluenteMgl());
		txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setDisabled(false);
		txtHuarticulosnoColiformesFecales100MlEfluente.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosnoColiformesFecales100MlEfluente());
		txtHuarticulosnoColiformesFecales100MlEfluente.setDisabled(false);
		txtHuarticulosnoColiformesFecales100MlEfluente2.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosnoColiformesFecales100MlEfluente2());
		txtHuarticulosnoColiformesFecales100MlEfluente2.setDisabled(false);
		txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
				.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho());
		txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setDisabled(false);
		txtHuarticulosrelacionLargoancho
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosrelacionLargoancho());
		txtHuarticulosrelacionLargoancho.setDisabled(false);
		txtHuarticulosremocionColiformesFecalesPorcen.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionColiformesFecalesPorcen());
		txtHuarticulosremocionColiformesFecalesPorcen.setDisabled(false);
		txtHuarticulosremocionColiformesFecalesPorcen2.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionColiformesFecalesPorcen2());
		txtHuarticulosremocionColiformesFecalesPorcen2.setDisabled(false);
		txtHuarticulosremocionDbo5Porcen
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionDbo5Porcen());
		txtHuarticulosremocionDbo5Porcen.setDisabled(false);
		txtHuarticulosremocionNPorcen
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionNPorcen());
		txtHuarticulosremocionNPorcen.setDisabled(false);
		txtHuarticulosremocionSstPorcen
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionSstPorcen());
		txtHuarticulosremocionSstPorcen.setDisabled(false);
		txtHuarticulosremocionSstPorcen2
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosremocionSstPorcen2());
		txtHuarticulosremocionSstPorcen2.setDisabled(false);
		txtHuarticulosstEfluenteMgl
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosstEfluenteMgl());
		txtHuarticulosstEfluenteMgl.setDisabled(false);
		txtHuarticulosstEfluenteMgl2
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulosstEfluenteMgl2());
		txtHuarticulosstEfluenteMgl2.setDisabled(false);
		txtHuarticulostiempoDeRetencionHidraulicoD.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulostiempoDeRetencionHidraulicoD());
		txtHuarticulostiempoDeRetencionHidraulicoD.setDisabled(false);
		txtHuarticulostiempoDeRetencionHidraulicoD2.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuarticulostiempoDeRetencionHidraulicoD2());
		txtHuarticulostiempoDeRetencionHidraulicoD2.setDisabled(false);
		txtHuartidatosentraalturaDelMedioM
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentraalturaDelMedioM());
		txtHuartidatosentraalturaDelMedioM.setDisabled(false);
		txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial
						.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d());
		txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d.setDisabled(false);
		txtHuartidatosentraconstantePara20gcDboD1.setValue(
				selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentraconstantePara20gcDboD1());
		txtHuartidatosentraconstantePara20gcDboD1.setDisabled(false);
		txtHuartidatosentralargoDeLaRaizM
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentralargoDeLaRaizM());
		txtHuartidatosentralargoDeLaRaizM.setDisabled(false);
		txtHuartidatosentrapendiente
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentrapendiente());
		txtHuartidatosentrapendiente.setDisabled(false);
		txtHuartidatosentraporosidadDelMedio
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentraporosidadDelMedio());
		txtHuartidatosentraporosidadDelMedio.setDisabled(false);
		txtHuartidatosentratemperaturaGc
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentratemperaturaGc());
		txtHuartidatosentratemperaturaGc.setDisabled(false);
		txtHuartidatosentratipoDeLecho
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getHuartidatosentratipoDeLecho());
		txtHuartidatosentratipoDeLecho.setDisabled(false);
		txtPorcenAdministracion.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getPorcenAdministracion());
		txtPorcenAdministracion.setDisabled(false);
		txtPorcenImprevistos.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getPorcenImprevistos());
		txtPorcenImprevistos.setDisabled(false);
		txtPorcenIvaSobreUtilidad
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getPorcenIvaSobreUtilidad());
		txtPorcenIvaSobreUtilidad.setDisabled(false);
		txtPorcenUtilidad.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getPorcenUtilidad());
		txtPorcenUtilidad.setDisabled(false);
		txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcv());
		txtSubtotalCostoOcv.setDisabled(false);
		txtSubtotalCostoOcvAdministracion
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcvAdministracion());
		txtSubtotalCostoOcvAdministracion.setDisabled(false);
		txtSubtotalCostoOcvImprevistos
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcvImprevistos());
		txtSubtotalCostoOcvImprevistos.setDisabled(false);
		txtSubtotalCostoOcvIvaEquipos
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcvIvaEquipos());
		txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
		txtSubtotalCostoOcvIvaSobreUtilidad
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcvIvaSobreUtilidad());
		txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
		txtSubtotalCostoOcvUtilidad
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalCostoOcvUtilidad());
		txtSubtotalCostoOcvUtilidad.setDisabled(false);
		txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getSubtotalRecursos());
		txtSubtotalRecursos.setDisabled(false);
		txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getTipoTecnologia());
		txtTipoTecnologia.setDisabled(false);
		txtTotalCostoOcvPrimerAnio
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getTotalCostoOcvPrimerAnio());
		txtTotalCostoOcvPrimerAnio.setDisabled(false);
		txtTotalCostoOcvPrimerProyectado
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getTotalCostoOcvPrimerProyectado());
		txtTotalCostoOcvPrimerProyectado.setDisabled(false);
		txtUsruAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruAlturaTotalM());
		txtUsruAlturaTotalM.setDisabled(false);
		txtUsruAlturaUtilM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruAlturaUtilM());
		txtUsruAlturaUtilM.setDisabled(false);
		txtUsruDistanciaALinderosM
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruDistanciaALinderosM());
		txtUsruDistanciaALinderosM.setDisabled(false);
		txtUsruEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruEspesorDeLosaM());
		txtUsruEspesorDeLosaM.setDisabled(false);
		txtUsruEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruEspesorDeMurosM());
		txtUsruEspesorDeMurosM.setDisabled(false);
		txtUsruL1M.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruL1M());
		txtUsruL1M.setDisabled(false);
		txtUsruProfundidadDeExcavacionM
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsruProfundidadDeExcavacionM());
		txtUsruProfundidadDeExcavacionM.setDisabled(false);
		txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getUsuarioDigitacion());
		txtUsuarioDigitacion.setDisabled(false);
		txtTecnologiaTratamientoAguaId
				.setValue(selectedTecnologiaTratamientoAguaHumedalartificial.getTecnologiaTratamientoAguaId());
		txtTecnologiaTratamientoAguaId.setDisabled(true);
		btnSave.setDisabled(false);
		setShowDialog(true);

		return "";
	}

	public String action_save() {
		try {
			if (selectedTecnologiaTratamientoAguaHumedalartificial == null && entity == null) {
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
			entity = new TecnologiaTratamientoAguaHumedalartificial();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);

			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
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
			entity.setHuarticalculosanchoM(FacesUtils.checkDouble(txtHuarticalculosanchoM));
			entity.setHuarticalculosareaSuperficialM2(FacesUtils.checkDouble(txtHuarticalculosareaSuperficialM2));
			entity.setHuarticalculosareaTranversalM2(FacesUtils.checkDouble(txtHuarticalculosareaTranversalM2));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1));
			entity.setHuarticridisealturaDelMedioM(FacesUtils.checkDouble(txtHuarticridisealturaDelMedioM));
			entity.setHuarticridisecargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticridisecargaHidraulicaCmd));
			entity.setHuarticridisecaudalM3d(FacesUtils.checkDouble(txtHuarticridisecaudalM3d));
			entity.setHuarticridisedboAfluenteMgl(FacesUtils.checkDouble(txtHuarticridisedboAfluenteMgl));
			entity.setHuarticridisedboEfluenteEsperadoMgl(
					FacesUtils.checkDouble(txtHuarticridisedboEfluenteEsperadoMgl));
			entity.setHuarticulos(FacesUtils.checkDouble(txtHuarticulos));
			entity.setHuarticuloscargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd));
			entity.setHuarticuloscargaHidraulicaCmd2(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd2));
			entity.setHuarticulosconstanteCorregidaParaTemperaturaND1(
					FacesUtils.checkDouble(txtHuarticulosconstanteCorregidaParaTemperaturaND1));
			entity.setHuarticulosconstantePara20gcND1(FacesUtils.checkDouble(txtHuarticulosconstantePara20gcND1));
			entity.setHuarticulosdboEfluenteGm3(FacesUtils.checkDouble(txtHuarticulosdboEfluenteGm3));
			entity.setHuarticuloslargoM(FacesUtils.checkDouble(txtHuarticuloslargoM));
			entity.setHuarticulosnitrogenoAmoniacalEfluenteMgl(
					FacesUtils.checkDouble(txtHuarticulosnitrogenoAmoniacalEfluenteMgl));
			entity.setHuarticulosnoColiformesFecales100MlEfluente(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente));
			entity.setHuarticulosnoColiformesFecales100MlEfluente2(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente2));
			entity.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
					FacesUtils.checkDouble(txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho));
			entity.setHuarticulosrelacionLargoancho(FacesUtils.checkDouble(txtHuarticulosrelacionLargoancho));
			entity.setHuarticulosremocionColiformesFecalesPorcen(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen));
			entity.setHuarticulosremocionColiformesFecalesPorcen2(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen2));
			entity.setHuarticulosremocionDbo5Porcen(FacesUtils.checkDouble(txtHuarticulosremocionDbo5Porcen));
			entity.setHuarticulosremocionNPorcen(FacesUtils.checkDouble(txtHuarticulosremocionNPorcen));
			entity.setHuarticulosremocionSstPorcen(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen));
			entity.setHuarticulosremocionSstPorcen2(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen2));
			entity.setHuarticulosstEfluenteMgl(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl));
			entity.setHuarticulosstEfluenteMgl2(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl2));
			entity.setHuarticulostiempoDeRetencionHidraulicoD(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD));
			entity.setHuarticulostiempoDeRetencionHidraulicoD2(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD2));
			entity.setHuartidatosentraalturaDelMedioM(FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM));
			entity.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
					FacesUtils.checkDouble(txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d));
			entity.setHuartidatosentraconstantePara20gcDboD1(
					FacesUtils.checkDouble(txtHuartidatosentraconstantePara20gcDboD1));
			entity.setHuartidatosentralargoDeLaRaizM(FacesUtils.checkDouble(txtHuartidatosentralargoDeLaRaizM));
			entity.setHuartidatosentrapendiente(FacesUtils.checkDouble(txtHuartidatosentrapendiente));
			entity.setHuartidatosentraporosidadDelMedio(FacesUtils.checkDouble(txtHuartidatosentraporosidadDelMedio));
			entity.setHuartidatosentratemperaturaGc(FacesUtils.checkDouble(txtHuartidatosentratemperaturaGc));
			entity.setHuartidatosentratipoDeLecho(FacesUtils.checkString(txtHuartidatosentratipoDeLecho));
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
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.saveTecnologiaTratamientoAguaHumedalartificial(entity, dataDetalle);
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
						selectedTecnologiaTratamientoAguaHumedalartificial.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View
						.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);
			}

			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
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
			entity.setHuarticalculosanchoM(FacesUtils.checkDouble(txtHuarticalculosanchoM));
			entity.setHuarticalculosareaSuperficialM2(FacesUtils.checkDouble(txtHuarticalculosareaSuperficialM2));
			entity.setHuarticalculosareaTranversalM2(FacesUtils.checkDouble(txtHuarticalculosareaTranversalM2));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1));
			entity.setHuarticridisealturaDelMedioM(FacesUtils.checkDouble(txtHuarticridisealturaDelMedioM));
			entity.setHuarticridisecargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticridisecargaHidraulicaCmd));
			entity.setHuarticridisecaudalM3d(FacesUtils.checkDouble(txtHuarticridisecaudalM3d));
			entity.setHuarticridisedboAfluenteMgl(FacesUtils.checkDouble(txtHuarticridisedboAfluenteMgl));
			entity.setHuarticridisedboEfluenteEsperadoMgl(
					FacesUtils.checkDouble(txtHuarticridisedboEfluenteEsperadoMgl));
			entity.setHuarticulos(FacesUtils.checkDouble(txtHuarticulos));
			entity.setHuarticuloscargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd));
			entity.setHuarticuloscargaHidraulicaCmd2(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd2));
			entity.setHuarticulosconstanteCorregidaParaTemperaturaND1(
					FacesUtils.checkDouble(txtHuarticulosconstanteCorregidaParaTemperaturaND1));
			entity.setHuarticulosconstantePara20gcND1(FacesUtils.checkDouble(txtHuarticulosconstantePara20gcND1));
			entity.setHuarticulosdboEfluenteGm3(FacesUtils.checkDouble(txtHuarticulosdboEfluenteGm3));
			entity.setHuarticuloslargoM(FacesUtils.checkDouble(txtHuarticuloslargoM));
			entity.setHuarticulosnitrogenoAmoniacalEfluenteMgl(
					FacesUtils.checkDouble(txtHuarticulosnitrogenoAmoniacalEfluenteMgl));
			entity.setHuarticulosnoColiformesFecales100MlEfluente(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente));
			entity.setHuarticulosnoColiformesFecales100MlEfluente2(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente2));
			entity.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
					FacesUtils.checkDouble(txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho));
			entity.setHuarticulosrelacionLargoancho(FacesUtils.checkDouble(txtHuarticulosrelacionLargoancho));
			entity.setHuarticulosremocionColiformesFecalesPorcen(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen));
			entity.setHuarticulosremocionColiformesFecalesPorcen2(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen2));
			entity.setHuarticulosremocionDbo5Porcen(FacesUtils.checkDouble(txtHuarticulosremocionDbo5Porcen));
			entity.setHuarticulosremocionNPorcen(FacesUtils.checkDouble(txtHuarticulosremocionNPorcen));
			entity.setHuarticulosremocionSstPorcen(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen));
			entity.setHuarticulosremocionSstPorcen2(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen2));
			entity.setHuarticulosstEfluenteMgl(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl));
			entity.setHuarticulosstEfluenteMgl2(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl2));
			entity.setHuarticulostiempoDeRetencionHidraulicoD(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD));
			entity.setHuarticulostiempoDeRetencionHidraulicoD2(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD2));
			entity.setHuartidatosentraalturaDelMedioM(FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM));
			entity.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
					FacesUtils.checkDouble(txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d));
			entity.setHuartidatosentraconstantePara20gcDboD1(
					FacesUtils.checkDouble(txtHuartidatosentraconstantePara20gcDboD1));
			entity.setHuartidatosentralargoDeLaRaizM(FacesUtils.checkDouble(txtHuartidatosentralargoDeLaRaizM));
			entity.setHuartidatosentrapendiente(FacesUtils.checkDouble(txtHuartidatosentrapendiente));
			entity.setHuartidatosentraporosidadDelMedio(FacesUtils.checkDouble(txtHuartidatosentraporosidadDelMedio));
			entity.setHuartidatosentratemperaturaGc(FacesUtils.checkDouble(txtHuartidatosentratemperaturaGc));
			entity.setHuartidatosentratipoDeLecho(FacesUtils.checkString(txtHuartidatosentratipoDeLecho));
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
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaHumedalartificial(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAguaHumedalartificial = (TecnologiaTratamientoAguaHumedalartificialDTO) (evt
					.getComponent().getAttributes().get("selectedTecnologiaTratamientoAguaHumedalartificial"));
			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaHumedalartificial.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAguaHumedalartificial(entity);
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
			selectedTecnologiaTratamientoAguaHumedalartificial = (TecnologiaTratamientoAguaHumedalartificialDTO) (evt
					.getComponent().getAttributes().get("selectedTecnologiaTratamientoAguaHumedalartificial"));
			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaHumedalartificial.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAguaHumedalartificial(entity);
			data.remove(selectedTecnologiaTratamientoAguaHumedalartificial);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(Long alternativaStaId, Double apdcColiformesFecalesPercapitaUfchabdia,
			Double apdcDbo5PercapitaKghabdia, Double apdcDqoPercapitaKghabdia, Double apdcEcoliPercapitaUfchabdia,
			Double apdcHuevosHelmintosPercapitaHuevosl, Double apdcNitrogenoTotalPercapitaKghabdia,
			Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia, Double ccddDbo5AfluenteKgdia,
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
			Double huarticalculosanchoM, Double huarticalculosareaSuperficialM2, Double huarticalculosareaTranversalM2,
			Double huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve,
			Double huarticalculosconstanteCorregidaParaTemperaturaColiformesD1,
			Double huarticalculosconstanteCorregidaParaTemperaturaDboD1, Double huarticridisealturaDelMedioM,
			Double huarticridisecargaHidraulicaCmd, Double huarticridisecaudalM3d, Double huarticridisedboAfluenteMgl,
			Double huarticridisedboEfluenteEsperadoMgl, Double huarticulos, Double huarticuloscargaHidraulicaCmd,
			Double huarticuloscargaHidraulicaCmd2, Double huarticulosconstanteCorregidaParaTemperaturaND1,
			Double huarticulosconstantePara20gcND1, Double huarticulosdboEfluenteGm3, Double huarticuloslargoM,
			Double huarticulosnitrogenoAmoniacalEfluenteMgl, Double huarticulosnoColiformesFecales100MlEfluente,
			Double huarticulosnoColiformesFecales100MlEfluente2,
			Double huarticulosporcentajeOcupadoPorLasRaicesEnElLecho, Double huarticulosrelacionLargoancho,
			Double huarticulosremocionColiformesFecalesPorcen, Double huarticulosremocionColiformesFecalesPorcen2,
			Double huarticulosremocionDbo5Porcen, Double huarticulosremocionNPorcen,
			Double huarticulosremocionSstPorcen, Double huarticulosremocionSstPorcen2, Double huarticulosstEfluenteMgl,
			Double huarticulosstEfluenteMgl2, Double huarticulostiempoDeRetencionHidraulicoD,
			Double huarticulostiempoDeRetencionHidraulicoD2, Double huartidatosentraalturaDelMedioM,
			Double huartidatosentraconductividadHidraulicaDelLechoM3m2d, Double huartidatosentraconstantePara20gcDboD1,
			Double huartidatosentralargoDeLaRaizM, Double huartidatosentrapendiente,
			Double huartidatosentraporosidadDelMedio, Double huartidatosentratemperaturaGc,
			String huartidatosentratipoDeLecho, Double porcenAdministracion, Double porcenImprevistos,
			Double porcenIvaSobreUtilidad, Double porcenUtilidad, Double subtotalCostoOcv,
			Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Double usruAlturaTotalM,
			Double usruAlturaUtilM, Double usruDistanciaALinderosM, Double usruEspesorDeLosaM,
			Double usruEspesorDeMurosM, Double usruL1M, Double usruProfundidadDeExcavacionM, Long usuarioDigitacion)
			throws Exception {
		try {

			entity.setAlternativaStaId(FacesUtils.checkLong(alternativaStaId));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(apdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(apdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(apdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(apdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(apdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(apdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(apdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(apdcSulfatosPercapitaKghabdia));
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
			entity.setHuarticalculosanchoM(FacesUtils.checkDouble(huarticalculosanchoM));
			entity.setHuarticalculosareaSuperficialM2(FacesUtils.checkDouble(huarticalculosareaSuperficialM2));
			entity.setHuarticalculosareaTranversalM2(FacesUtils.checkDouble(huarticalculosareaTranversalM2));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
					FacesUtils.checkDouble(huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
					FacesUtils.checkDouble(huarticalculosconstanteCorregidaParaTemperaturaColiformesD1));
			entity.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
					FacesUtils.checkDouble(huarticalculosconstanteCorregidaParaTemperaturaDboD1));
			entity.setHuarticridisealturaDelMedioM(FacesUtils.checkDouble(huarticridisealturaDelMedioM));
			entity.setHuarticridisecargaHidraulicaCmd(FacesUtils.checkDouble(huarticridisecargaHidraulicaCmd));
			entity.setHuarticridisecaudalM3d(FacesUtils.checkDouble(huarticridisecaudalM3d));
			entity.setHuarticridisedboAfluenteMgl(FacesUtils.checkDouble(huarticridisedboAfluenteMgl));
			entity.setHuarticridisedboEfluenteEsperadoMgl(FacesUtils.checkDouble(huarticridisedboEfluenteEsperadoMgl));
			entity.setHuarticulos(FacesUtils.checkDouble(huarticulos));
			entity.setHuarticuloscargaHidraulicaCmd(FacesUtils.checkDouble(huarticuloscargaHidraulicaCmd));
			entity.setHuarticuloscargaHidraulicaCmd2(FacesUtils.checkDouble(huarticuloscargaHidraulicaCmd2));
			entity.setHuarticulosconstanteCorregidaParaTemperaturaND1(
					FacesUtils.checkDouble(huarticulosconstanteCorregidaParaTemperaturaND1));
			entity.setHuarticulosconstantePara20gcND1(FacesUtils.checkDouble(huarticulosconstantePara20gcND1));
			entity.setHuarticulosdboEfluenteGm3(FacesUtils.checkDouble(huarticulosdboEfluenteGm3));
			entity.setHuarticuloslargoM(FacesUtils.checkDouble(huarticuloslargoM));
			entity.setHuarticulosnitrogenoAmoniacalEfluenteMgl(
					FacesUtils.checkDouble(huarticulosnitrogenoAmoniacalEfluenteMgl));
			entity.setHuarticulosnoColiformesFecales100MlEfluente(
					FacesUtils.checkDouble(huarticulosnoColiformesFecales100MlEfluente));
			entity.setHuarticulosnoColiformesFecales100MlEfluente2(
					FacesUtils.checkDouble(huarticulosnoColiformesFecales100MlEfluente2));
			entity.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
					FacesUtils.checkDouble(huarticulosporcentajeOcupadoPorLasRaicesEnElLecho));
			entity.setHuarticulosrelacionLargoancho(FacesUtils.checkDouble(huarticulosrelacionLargoancho));
			entity.setHuarticulosremocionColiformesFecalesPorcen(
					FacesUtils.checkDouble(huarticulosremocionColiformesFecalesPorcen));
			entity.setHuarticulosremocionColiformesFecalesPorcen2(
					FacesUtils.checkDouble(huarticulosremocionColiformesFecalesPorcen2));
			entity.setHuarticulosremocionDbo5Porcen(FacesUtils.checkDouble(huarticulosremocionDbo5Porcen));
			entity.setHuarticulosremocionNPorcen(FacesUtils.checkDouble(huarticulosremocionNPorcen));
			entity.setHuarticulosremocionSstPorcen(FacesUtils.checkDouble(huarticulosremocionSstPorcen));
			entity.setHuarticulosremocionSstPorcen2(FacesUtils.checkDouble(huarticulosremocionSstPorcen2));
			entity.setHuarticulosstEfluenteMgl(FacesUtils.checkDouble(huarticulosstEfluenteMgl));
			entity.setHuarticulosstEfluenteMgl2(FacesUtils.checkDouble(huarticulosstEfluenteMgl2));
			entity.setHuarticulostiempoDeRetencionHidraulicoD(
					FacesUtils.checkDouble(huarticulostiempoDeRetencionHidraulicoD));
			entity.setHuarticulostiempoDeRetencionHidraulicoD2(
					FacesUtils.checkDouble(huarticulostiempoDeRetencionHidraulicoD2));
			entity.setHuartidatosentraalturaDelMedioM(FacesUtils.checkDouble(huartidatosentraalturaDelMedioM));
			entity.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
					FacesUtils.checkDouble(huartidatosentraconductividadHidraulicaDelLechoM3m2d));
			entity.setHuartidatosentraconstantePara20gcDboD1(
					FacesUtils.checkDouble(huartidatosentraconstantePara20gcDboD1));
			entity.setHuartidatosentralargoDeLaRaizM(FacesUtils.checkDouble(huartidatosentralargoDeLaRaizM));
			entity.setHuartidatosentrapendiente(FacesUtils.checkDouble(huartidatosentrapendiente));
			entity.setHuartidatosentraporosidadDelMedio(FacesUtils.checkDouble(huartidatosentraporosidadDelMedio));
			entity.setHuartidatosentratemperaturaGc(FacesUtils.checkDouble(huartidatosentratemperaturaGc));
			entity.setHuartidatosentratipoDeLecho(FacesUtils.checkString(huartidatosentratipoDeLecho));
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
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(usruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(usruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(usruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(usruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(usruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(usruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(usruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			businessDelegator2View.updateTecnologiaTratamientoAguaHumedalartificial(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaHumedalartificialView").requestRender();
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

	public InputText getTxtDdMunicipio() {
		return txtDdMunicipio;
	}

	public void setTxtDdMunicipio(InputText txtDdMunicipio) {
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

	public InputText getTxtHuarticalculosanchoM() {
		return txtHuarticalculosanchoM;
	}

	public void setTxtHuarticalculosanchoM(InputText txtHuarticalculosanchoM) {
		this.txtHuarticalculosanchoM = txtHuarticalculosanchoM;
	}

	public InputText getTxtHuarticalculosareaSuperficialM2() {
		return txtHuarticalculosareaSuperficialM2;
	}

	public void setTxtHuarticalculosareaSuperficialM2(InputText txtHuarticalculosareaSuperficialM2) {
		this.txtHuarticalculosareaSuperficialM2 = txtHuarticalculosareaSuperficialM2;
	}

	public InputText getTxtHuarticalculosareaTranversalM2() {
		return txtHuarticalculosareaTranversalM2;
	}

	public void setTxtHuarticalculosareaTranversalM2(InputText txtHuarticalculosareaTranversalM2) {
		this.txtHuarticalculosareaTranversalM2 = txtHuarticalculosareaTranversalM2;
	}

	public InputText getTxtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve() {
		return txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;
	}

	public void setTxtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
			InputText txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve) {
		this.txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve = txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;
	}

	public InputText getTxtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1() {
		return txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1;
	}

	public void setTxtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
			InputText txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1) {
		this.txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 = txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1;
	}

	public InputText getTxtHuarticalculosconstanteCorregidaParaTemperaturaDboD1() {
		return txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1;
	}

	public void setTxtHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
			InputText txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1) {
		this.txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1 = txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1;
	}

	public InputText getTxtHuarticridisealturaDelMedioM() {
		return txtHuarticridisealturaDelMedioM;
	}

	public void setTxtHuarticridisealturaDelMedioM(InputText txtHuarticridisealturaDelMedioM) {
		this.txtHuarticridisealturaDelMedioM = txtHuarticridisealturaDelMedioM;
	}

	public InputText getTxtHuarticridisecargaHidraulicaCmd() {
		return txtHuarticridisecargaHidraulicaCmd;
	}

	public void setTxtHuarticridisecargaHidraulicaCmd(InputText txtHuarticridisecargaHidraulicaCmd) {
		this.txtHuarticridisecargaHidraulicaCmd = txtHuarticridisecargaHidraulicaCmd;
	}

	public InputText getTxtHuarticridisecaudalM3d() {
		return txtHuarticridisecaudalM3d;
	}

	public void setTxtHuarticridisecaudalM3d(InputText txtHuarticridisecaudalM3d) {
		this.txtHuarticridisecaudalM3d = txtHuarticridisecaudalM3d;
	}

	public InputText getTxtHuarticridisedboAfluenteMgl() {
		return txtHuarticridisedboAfluenteMgl;
	}

	public void setTxtHuarticridisedboAfluenteMgl(InputText txtHuarticridisedboAfluenteMgl) {
		this.txtHuarticridisedboAfluenteMgl = txtHuarticridisedboAfluenteMgl;
	}

	public InputText getTxtHuarticridisedboEfluenteEsperadoMgl() {
		return txtHuarticridisedboEfluenteEsperadoMgl;
	}

	public void setTxtHuarticridisedboEfluenteEsperadoMgl(InputText txtHuarticridisedboEfluenteEsperadoMgl) {
		this.txtHuarticridisedboEfluenteEsperadoMgl = txtHuarticridisedboEfluenteEsperadoMgl;
	}

	public InputText getTxtHuarticulos() {
		return txtHuarticulos;
	}

	public void setTxtHuarticulos(InputText txtHuarticulos) {
		this.txtHuarticulos = txtHuarticulos;
	}

	public InputText getTxtHuarticuloscargaHidraulicaCmd() {
		return txtHuarticuloscargaHidraulicaCmd;
	}

	public void setTxtHuarticuloscargaHidraulicaCmd(InputText txtHuarticuloscargaHidraulicaCmd) {
		this.txtHuarticuloscargaHidraulicaCmd = txtHuarticuloscargaHidraulicaCmd;
	}

	public InputText getTxtHuarticuloscargaHidraulicaCmd2() {
		return txtHuarticuloscargaHidraulicaCmd2;
	}

	public void setTxtHuarticuloscargaHidraulicaCmd2(InputText txtHuarticuloscargaHidraulicaCmd2) {
		this.txtHuarticuloscargaHidraulicaCmd2 = txtHuarticuloscargaHidraulicaCmd2;
	}

	public InputText getTxtHuarticulosconstanteCorregidaParaTemperaturaND1() {
		return txtHuarticulosconstanteCorregidaParaTemperaturaND1;
	}

	public void setTxtHuarticulosconstanteCorregidaParaTemperaturaND1(
			InputText txtHuarticulosconstanteCorregidaParaTemperaturaND1) {
		this.txtHuarticulosconstanteCorregidaParaTemperaturaND1 = txtHuarticulosconstanteCorregidaParaTemperaturaND1;
	}

	public InputText getTxtHuarticulosconstantePara20gcND1() {
		return txtHuarticulosconstantePara20gcND1;
	}

	public void setTxtHuarticulosconstantePara20gcND1(InputText txtHuarticulosconstantePara20gcND1) {
		this.txtHuarticulosconstantePara20gcND1 = txtHuarticulosconstantePara20gcND1;
	}

	public InputText getTxtHuarticulosdboEfluenteGm3() {
		return txtHuarticulosdboEfluenteGm3;
	}

	public void setTxtHuarticulosdboEfluenteGm3(InputText txtHuarticulosdboEfluenteGm3) {
		this.txtHuarticulosdboEfluenteGm3 = txtHuarticulosdboEfluenteGm3;
	}

	public InputText getTxtHuarticuloslargoM() {
		return txtHuarticuloslargoM;
	}

	public void setTxtHuarticuloslargoM(InputText txtHuarticuloslargoM) {
		this.txtHuarticuloslargoM = txtHuarticuloslargoM;
	}

	public InputText getTxtHuarticulosnitrogenoAmoniacalEfluenteMgl() {
		return txtHuarticulosnitrogenoAmoniacalEfluenteMgl;
	}

	public void setTxtHuarticulosnitrogenoAmoniacalEfluenteMgl(InputText txtHuarticulosnitrogenoAmoniacalEfluenteMgl) {
		this.txtHuarticulosnitrogenoAmoniacalEfluenteMgl = txtHuarticulosnitrogenoAmoniacalEfluenteMgl;
	}

	public InputText getTxtHuarticulosnoColiformesFecales100MlEfluente() {
		return txtHuarticulosnoColiformesFecales100MlEfluente;
	}

	public void setTxtHuarticulosnoColiformesFecales100MlEfluente(
			InputText txtHuarticulosnoColiformesFecales100MlEfluente) {
		this.txtHuarticulosnoColiformesFecales100MlEfluente = txtHuarticulosnoColiformesFecales100MlEfluente;
	}

	public InputText getTxtHuarticulosnoColiformesFecales100MlEfluente2() {
		return txtHuarticulosnoColiformesFecales100MlEfluente2;
	}

	public void setTxtHuarticulosnoColiformesFecales100MlEfluente2(
			InputText txtHuarticulosnoColiformesFecales100MlEfluente2) {
		this.txtHuarticulosnoColiformesFecales100MlEfluente2 = txtHuarticulosnoColiformesFecales100MlEfluente2;
	}

	public InputText getTxtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho() {
		return txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho;
	}

	public void setTxtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
			InputText txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho) {
		this.txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho = txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho;
	}

	public InputText getTxtHuarticulosrelacionLargoancho() {
		return txtHuarticulosrelacionLargoancho;
	}

	public void setTxtHuarticulosrelacionLargoancho(InputText txtHuarticulosrelacionLargoancho) {
		this.txtHuarticulosrelacionLargoancho = txtHuarticulosrelacionLargoancho;
	}

	public InputText getTxtHuarticulosremocionColiformesFecalesPorcen() {
		return txtHuarticulosremocionColiformesFecalesPorcen;
	}

	public void setTxtHuarticulosremocionColiformesFecalesPorcen(
			InputText txtHuarticulosremocionColiformesFecalesPorcen) {
		this.txtHuarticulosremocionColiformesFecalesPorcen = txtHuarticulosremocionColiformesFecalesPorcen;
	}

	public InputText getTxtHuarticulosremocionColiformesFecalesPorcen2() {
		return txtHuarticulosremocionColiformesFecalesPorcen2;
	}

	public void setTxtHuarticulosremocionColiformesFecalesPorcen2(
			InputText txtHuarticulosremocionColiformesFecalesPorcen2) {
		this.txtHuarticulosremocionColiformesFecalesPorcen2 = txtHuarticulosremocionColiformesFecalesPorcen2;
	}

	public InputText getTxtHuarticulosremocionDbo5Porcen() {
		return txtHuarticulosremocionDbo5Porcen;
	}

	public void setTxtHuarticulosremocionDbo5Porcen(InputText txtHuarticulosremocionDbo5Porcen) {
		this.txtHuarticulosremocionDbo5Porcen = txtHuarticulosremocionDbo5Porcen;
	}

	public InputText getTxtHuarticulosremocionNPorcen() {
		return txtHuarticulosremocionNPorcen;
	}

	public void setTxtHuarticulosremocionNPorcen(InputText txtHuarticulosremocionNPorcen) {
		this.txtHuarticulosremocionNPorcen = txtHuarticulosremocionNPorcen;
	}

	public InputText getTxtHuarticulosremocionSstPorcen() {
		return txtHuarticulosremocionSstPorcen;
	}

	public void setTxtHuarticulosremocionSstPorcen(InputText txtHuarticulosremocionSstPorcen) {
		this.txtHuarticulosremocionSstPorcen = txtHuarticulosremocionSstPorcen;
	}

	public InputText getTxtHuarticulosremocionSstPorcen2() {
		return txtHuarticulosremocionSstPorcen2;
	}

	public void setTxtHuarticulosremocionSstPorcen2(InputText txtHuarticulosremocionSstPorcen2) {
		this.txtHuarticulosremocionSstPorcen2 = txtHuarticulosremocionSstPorcen2;
	}

	public InputText getTxtHuarticulosstEfluenteMgl() {
		return txtHuarticulosstEfluenteMgl;
	}

	public void setTxtHuarticulosstEfluenteMgl(InputText txtHuarticulosstEfluenteMgl) {
		this.txtHuarticulosstEfluenteMgl = txtHuarticulosstEfluenteMgl;
	}

	public InputText getTxtHuarticulosstEfluenteMgl2() {
		return txtHuarticulosstEfluenteMgl2;
	}

	public void setTxtHuarticulosstEfluenteMgl2(InputText txtHuarticulosstEfluenteMgl2) {
		this.txtHuarticulosstEfluenteMgl2 = txtHuarticulosstEfluenteMgl2;
	}

	public InputText getTxtHuarticulostiempoDeRetencionHidraulicoD() {
		return txtHuarticulostiempoDeRetencionHidraulicoD;
	}

	public void setTxtHuarticulostiempoDeRetencionHidraulicoD(InputText txtHuarticulostiempoDeRetencionHidraulicoD) {
		this.txtHuarticulostiempoDeRetencionHidraulicoD = txtHuarticulostiempoDeRetencionHidraulicoD;
	}

	public InputText getTxtHuarticulostiempoDeRetencionHidraulicoD2() {
		return txtHuarticulostiempoDeRetencionHidraulicoD2;
	}

	public void setTxtHuarticulostiempoDeRetencionHidraulicoD2(InputText txtHuarticulostiempoDeRetencionHidraulicoD2) {
		this.txtHuarticulostiempoDeRetencionHidraulicoD2 = txtHuarticulostiempoDeRetencionHidraulicoD2;
	}

	public InputText getTxtHuartidatosentraalturaDelMedioM() {
		return txtHuartidatosentraalturaDelMedioM;
	}

	public void setTxtHuartidatosentraalturaDelMedioM(InputText txtHuartidatosentraalturaDelMedioM) {
		this.txtHuartidatosentraalturaDelMedioM = txtHuartidatosentraalturaDelMedioM;
	}

	public InputText getTxtHuartidatosentraconductividadHidraulicaDelLechoM3m2d() {
		return txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d;
	}

	public void setTxtHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
			InputText txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d) {
		this.txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d = txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d;
	}

	public InputText getTxtHuartidatosentraconstantePara20gcDboD1() {
		return txtHuartidatosentraconstantePara20gcDboD1;
	}

	public void setTxtHuartidatosentraconstantePara20gcDboD1(InputText txtHuartidatosentraconstantePara20gcDboD1) {
		this.txtHuartidatosentraconstantePara20gcDboD1 = txtHuartidatosentraconstantePara20gcDboD1;
	}

	public InputText getTxtHuartidatosentralargoDeLaRaizM() {
		return txtHuartidatosentralargoDeLaRaizM;
	}

	public void setTxtHuartidatosentralargoDeLaRaizM(InputText txtHuartidatosentralargoDeLaRaizM) {
		this.txtHuartidatosentralargoDeLaRaizM = txtHuartidatosentralargoDeLaRaizM;
	}

	public InputText getTxtHuartidatosentrapendiente() {
		return txtHuartidatosentrapendiente;
	}

	public void setTxtHuartidatosentrapendiente(InputText txtHuartidatosentrapendiente) {
		this.txtHuartidatosentrapendiente = txtHuartidatosentrapendiente;
	}

	public InputText getTxtHuartidatosentraporosidadDelMedio() {
		return txtHuartidatosentraporosidadDelMedio;
	}

	public void setTxtHuartidatosentraporosidadDelMedio(InputText txtHuartidatosentraporosidadDelMedio) {
		this.txtHuartidatosentraporosidadDelMedio = txtHuartidatosentraporosidadDelMedio;
	}

	public InputText getTxtHuartidatosentratemperaturaGc() {
		return txtHuartidatosentratemperaturaGc;
	}

	public void setTxtHuartidatosentratemperaturaGc(InputText txtHuartidatosentratemperaturaGc) {
		this.txtHuartidatosentratemperaturaGc = txtHuartidatosentratemperaturaGc;
	}

	public SelectOneMenu getTxtHuartidatosentratipoDeLecho() {
		return txtHuartidatosentratipoDeLecho;
	}

	public void setTxtHuartidatosentratipoDeLecho(SelectOneMenu txtHuartidatosentratipoDeLecho) {
		this.txtHuartidatosentratipoDeLecho = txtHuartidatosentratipoDeLecho;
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

	public List<TecnologiaTratamientoAguaHumedalartificialDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataTecnologiaTratamientoAguaHumedalartificial();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	public void setData(
			List<TecnologiaTratamientoAguaHumedalartificialDTO> tecnologiaTratamientoAguaHumedalartificialDTO) {
		this.data = tecnologiaTratamientoAguaHumedalartificialDTO;
	}

	public TecnologiaTratamientoAguaHumedalartificialDTO getSelectedTecnologiaTratamientoAguaHumedalartificial() {
		return selectedTecnologiaTratamientoAguaHumedalartificial;
	}

	public void setSelectedTecnologiaTratamientoAguaHumedalartificial(
			TecnologiaTratamientoAguaHumedalartificialDTO tecnologiaTratamientoAguaHumedalartificial) {
		this.selectedTecnologiaTratamientoAguaHumedalartificial = tecnologiaTratamientoAguaHumedalartificial;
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

	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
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

	public InputText getTxtCaudalMaximoDiario() {
		return txtCaudalMaximoDiario;
	}

	public void setTxtCaudalMaximoDiario(InputText txtCaudalMaximoDiario) {
		this.txtCaudalMaximoDiario = txtCaudalMaximoDiario;
	}

	
	
	
	public InputText getTxtnitrogenoAmoniacalAfluente() {
		return txtnitrogenoAmoniacalAfluente;
	}

	public void setTxtnitrogenoAmoniacalAfluente(InputText txtnitrogenoAmoniacalAfluente) {
		this.txtnitrogenoAmoniacalAfluente = txtnitrogenoAmoniacalAfluente;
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

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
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
	
	public List<Ciudad> getCiudad() {
		return ciudad;
	}

	public void setCiudad(List<Ciudad> ciudad) {
		this.ciudad = ciudad;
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
	
	public void calcularHumedal() {
		
		//datos ingresados
		
		Double caudalHoraria = FacesUtils.checkDouble(txtCaudalMaximoHorario);
		Double caudalMaxiMensual = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		Double caudalMedioLs = FacesUtils.checkDouble(txtDdcCaudalMediols);
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double temperatura = FacesUtils.checkDouble(txtCdaTemperatura);
		Double constantepara20cdbo = FacesUtils.checkDouble(txtHuartidatosentraconstantePara20gcDboD1);
		Double remocionafluentemgl = 0.0; //falta mapear
		Double remocciondbo5 = 0.0; //falta mapear
		Double nitrogenoAmoniacalAfluente = 0.0; //Falta mapear
		Double remocionNporcen = 0.0; //Falta mapear
		Double dboAfluenteMgl = 0.0; //Falta mapear c21
		Double porosidadDelMedio = FacesUtils.checkDouble(txtHuartidatosentraporosidadDelMedio); //c33
		Double alturaDelMedio = FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM); //c37
		
		//datos calculados
		Double caudalMedioM3d = 0.0; //c19
		Double dboEfluenteMgl = 0.0; //c23
		Double constanteCorregidaParaTemperaturaDBO = 0.0; //c38
		
		//datos de entrada inicio
		
		//caudal medio (m3/d)
		
		if(caudalMedioLs != null && numeroUnidades != null) {
			
			Double resultado = caudalMedioLs*86.4/numeroUnidades;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			//.setValue(resultadoRedondeado);
			//caudalMedioM3d = FacesUtils.checkDouble(input);
		}
		
		//caudal maximo (m3/d)
		if(caudalMaxiMensual != null && numeroUnidades != null) {
			
			Double resultado = caudalMaxiMensual*86.4/numeroUnidades;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			//.setValue(resultadoRedondeado);
		}
		
		//dbo efluente mgl
		if(remocionafluentemgl != null && remocciondbo5 != null) {
			Double resultado = remocionafluentemgl-(remocionafluentemgl*remocciondbo5/100);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			//.setValue(resultadoRedondeado);
		}
		
		//nitrogeno amoniacal efluente
		if(nitrogenoAmoniacalAfluente != null && remocionNporcen != null) {
			Double resultado = nitrogenoAmoniacalAfluente-(nitrogenoAmoniacalAfluente * remocionNporcen/100);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			//.setValue(resultadoRedondeado);
			//dboEfluenteMgl = FacesUtils.checkDouble();
		}
		
		//fin datos de entrada
		
		//constante corregida para temperatura (DBO)
		if(constantepara20cdbo != null && temperatura != null) {
			Double resultado = constantepara20cdbo* Math.pow(1.06,temperatura-20);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setValue(resultadoRedondeado);
			constanteCorregidaParaTemperaturaDBO = FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1);
		}
		//area superficial
		if(caudalMedioM3d != null && dboAfluenteMgl != null && dboEfluenteMgl != null && porosidadDelMedio != null && alturaDelMedio != null && constanteCorregidaParaTemperaturaDBO != null) {
			
		}
		
	}
	
	//cargar recursos humedal
	
	

}
