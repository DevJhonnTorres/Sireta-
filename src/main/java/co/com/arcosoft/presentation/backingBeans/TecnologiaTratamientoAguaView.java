package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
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
public class TecnologiaTratamientoAguaView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaView.class);
	
	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;

	private InputText alternativaStdId;
	private InputText txtArVariable1;
	private InputText txtArVariable10;
	private InputText txtArVariable2;
	private InputText txtArVariable3;
	private InputText txtArVariable4;
	private InputText txtArVariable5;
	private InputText txtArVariable6;
	private InputText txtArVariable7;
	private InputText txtArVariable8;
	private InputText txtArVariable9;
	private InputText txtCompania;
	private Double rrr;
	private InputText txtDeVariable1;
	private InputText txtDeVariable10;
	private InputText txtDeVariable2;
	private InputText txtDeVariable3;
	private InputText txtDeVariable4;
	private InputText txtDeVariable5;
	private InputText txtDeVariable6;
	private InputText txtDeVariable7;
	private InputText txtDeVariable8;
	private InputText txtDeVariable9;
	private InputText txtEstado;
	private SelectOneMenu txtTipoTecnologia;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	private InputText txtTsrVariable1;
	private InputText txtTsrVariable2;
	private InputText txtTsrVariable3;
	private InputText txtTsrVariable4;
	private InputText txtUsuarioDigitacion;
	private InputText txtVlteVariable1;
	private InputText txtVlteVariable2;
	private InputText txtVlteVariable3;
	private InputText txtZaeVariable1;
	private InputText txtZaldVariable1;
	private InputText txtZaldVariable2;
	private InputText txtZdVariable1;
	private InputText txtZdVariable2;
	private InputText txtZsVariable1;
	private InputText txtZsVariable2;
	private InputText txtTecnologiaTratamientoAguaId;
	private InputNumber txtsubtotalCostoOcv;
	private InputNumber txtsubtotalRecursos;
	private InputNumber txtsubtotalCostoOcvAdministracion;
	private InputNumber txtsubtotalCostoOcvImprevistos;
	private InputNumber txtsubtotalCostoOcvUtilidad;
	private InputNumber txtsubtotalCostoOcvIvaSobreUtilidad;
	private InputNumber txtsubtotalCostoOcvIvaEquipos;
	private InputNumber txttotalCostoOcvPrimerAnio;
	private InputNumber txttotalCostoOcvPrimerProyectado;

	//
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
	private InputText txtCdeColiformesFecalesEfluenteUfc100ml;
	private InputText txtCdeDboEfluentemgl;
	private InputText txtCdeDqoEfluenteMgl;
	private InputText txtCdeHuevosDeHelmintosl;
	private InputText txtCdeSstEfluenteMgl;
	private InputText txtCkgColiformesFecalesEfluenteUfc100ml;
	private InputText txtCkgDboEfluenteKgd;
	private InputText txtCkgDqoEfluenteKgd;
	private InputText txtCkgHuevosDeHelmintosdia;
	private InputText txtCkgSstEfluenteKgd;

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

	private InputText txtDzmAlturam;
	private InputText txtDzmAnchom;
	private InputText txtDzmAreaM2;
	private InputText txtDzmCargaOrganicaKgDbom3;
	private InputText txtDzmDiametrobm;
	private InputText txtDzmLargom;
	private InputText txtDzmRelacionlb;
	private InputText txtDzmTiempoDeRetencionTotalenLaathoras;
	private InputText txtDzmTiempoRetencionh;
	private InputText txtDzmVelocidadmh;
	private InputText txtDzmVolumenm3;
	private InputText txtDzsAnchoSuperiorm;
	private InputText txtDzsLargoTotalAsumidom;
	private InputText txtDzsLargoTotalConAnchoCalculadom3;
	private InputText txtDzsProfundidadZonaDeSedimentacionm;
	private InputText txtDzsRelacionlbArriba;
	private InputText txtDzsTalud;
	private InputText txtDzsTiempoDeRetencionhoras;
	private InputText txtDzsVolumenRequeridom3;
	private InputText txtDzsVolumenTotalCalculadom3;
	private InputText txtDzsVolumenTotalConAnchoCalculadom3;

	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputText txtRmKt;
	private InputText txtRmRemocionColiformesFecalesporcen;
	private InputText txtRmRemocionCqoporcen;
	private InputText txtRmRemocionDboporcen;
	private InputText txtRmRemocionHuevosh;
	private InputText txtRmRemocionSst;

	private InputText txtUsruAlturaTotalM;
	private InputText txtUsruAlturaUtilM;
	private InputText txtUsruDistanciaALinderosM;
	private InputText txtUsruEspesorDeLosaM;
	private InputText txtUsruEspesorDeMurosM;
	private InputText txtUsruL1M;
	private InputText txtUsruProfundidadDeExcavacionM;

	//

	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private InputText txtTotalRegistros;
	private int activeTapIndex = 0;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<TecnologiaTratamientoAguaDTO> data;
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	private TecnologiaTratamientoAguaDTO selectedTecnologiaTratamientoAgua;
	private TecnologiaTratamientoAgua entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public TecnologiaTratamientoAguaView() {
		super();
	}

	public void rowEventListener(RowEditEvent e) {
		try {
			TecnologiaTratamientoAguaDTO tecnologiaTratamientoAguaDTO = (TecnologiaTratamientoAguaDTO) e.getObject();

			//

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaDTO.getApdcColiformesFecalesPercapitaUfchabdia());

			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}

			txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaDTO.getApdcDbo5PercapitaKghabdia());

			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}

			txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaDTO.getApdcDqoPercapitaKghabdia());

			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}

			txtApdcEcoliPercapitaUfchabdia.setValue(tecnologiaTratamientoAguaDTO.getApdcEcoliPercapitaUfchabdia());

			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}

			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaDTO.getApdcHuevosHelmintosPercapitaHuevosl());

			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaDTO.getApdcNitrogenoTotalPercapitaKghabdia());

			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}

			txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaDTO.getApdcSstPercapitaKghabdia());

			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}

			txtApdcSulfatosPercapitaKghabdia.setValue(tecnologiaTratamientoAguaDTO.getApdcSulfatosPercapitaKghabdia());

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaDTO.getCaudalMaximoMensual());

			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}

			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaDTO.getCcddDbo5AfluenteKgdia());

			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}

			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaDTO.getCcddDqoAfluenteKgdia());

			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}

			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaDTO.getCcddSstAfluenteKgdia());

			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}

			txtCcddTaTemperaturaAmbienteoc.setValue(tecnologiaTratamientoAguaDTO.getCcddTaTemperaturaAmbienteoc());

			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}

			txtCcddTitemperaturaAfluenteoc.setValue(tecnologiaTratamientoAguaDTO.getCcddTitemperaturaAfluenteoc());

			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}

			txtCdaColiformesFecalesUfc100ml.setValue(tecnologiaTratamientoAguaDTO.getCdaColiformesFecalesUfc100ml());

			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}

			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaDTO.getCdaDbomgl());

			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}

			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaDTO.getCdaDqomlg());

			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}

			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaDTO.getCdaEcoliUfc100Ml());

			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaDTO.getCdaHuevosDeHelmintosHuevoslitro());

			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}

			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaDTO.getCdaNitrogenoTotalmgl());

			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}

			txtCdaPh.setValue(tecnologiaTratamientoAguaDTO.getCdaPh());

			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}

			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaDTO.getCdaSstmgl());

			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}

			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaDTO.getCdaSulfatosmgl());

			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}

			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaDTO.getCdaTemperatura());

			if (txtCdeColiformesFecalesEfluenteUfc100ml == null) {
				txtCdeColiformesFecalesEfluenteUfc100ml = new InputText();
			}

			txtCdeColiformesFecalesEfluenteUfc100ml
					.setValue(tecnologiaTratamientoAguaDTO.getCdeColiformesFecalesEfluenteUfc100ml());

			if (txtCdeDboEfluentemgl == null) {
				txtCdeDboEfluentemgl = new InputText();
			}

			txtCdeDboEfluentemgl.setValue(tecnologiaTratamientoAguaDTO.getCdeDboEfluentemgl());

			if (txtCdeDqoEfluenteMgl == null) {
				txtCdeDqoEfluenteMgl = new InputText();
			}

			txtCdeDqoEfluenteMgl.setValue(tecnologiaTratamientoAguaDTO.getCdeDqoEfluenteMgl());

			if (txtCdeHuevosDeHelmintosl == null) {
				txtCdeHuevosDeHelmintosl = new InputText();
			}

			txtCdeHuevosDeHelmintosl.setValue(tecnologiaTratamientoAguaDTO.getCdeHuevosDeHelmintosl());

			if (txtCdeSstEfluenteMgl == null) {
				txtCdeSstEfluenteMgl = new InputText();
			}

			txtCdeSstEfluenteMgl.setValue(tecnologiaTratamientoAguaDTO.getCdeSstEfluenteMgl());

			if (txtCkgColiformesFecalesEfluenteUfc100ml == null) {
				txtCkgColiformesFecalesEfluenteUfc100ml = new InputText();
			}

			txtCkgColiformesFecalesEfluenteUfc100ml
					.setValue(tecnologiaTratamientoAguaDTO.getCkgColiformesFecalesEfluenteUfc100ml());

			if (txtCkgDboEfluenteKgd == null) {
				txtCkgDboEfluenteKgd = new InputText();
			}

			txtCkgDboEfluenteKgd.setValue(tecnologiaTratamientoAguaDTO.getCkgDboEfluenteKgd());

			if (txtCkgDqoEfluenteKgd == null) {
				txtCkgDqoEfluenteKgd = new InputText();
			}

			txtCkgDqoEfluenteKgd.setValue(tecnologiaTratamientoAguaDTO.getCkgDqoEfluenteKgd());

			if (txtCkgHuevosDeHelmintosdia == null) {
				txtCkgHuevosDeHelmintosdia = new InputText();
			}

			txtCkgHuevosDeHelmintosdia.setValue(tecnologiaTratamientoAguaDTO.getCkgHuevosDeHelmintosdia());

			if (txtCkgSstEfluenteKgd == null) {
				txtCkgSstEfluenteKgd = new InputText();
			}

			txtCkgSstEfluenteKgd.setValue(tecnologiaTratamientoAguaDTO.getCkgSstEfluenteKgd());

			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}

			txtDdAniocenso.setValue(tecnologiaTratamientoAguaDTO.getDdAniocenso());

			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}

			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaDTO.getDdAreaComercial());

			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}

			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaDTO.getDdAreaIndustrial());

			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}

			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaDTO.getDdAreaInfiltracionHas());

			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}

			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaDTO.getDdAreaInstitucionales());

			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}

			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalDeAguasResidualesComerciales());

			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}

			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalDeAguasResidualesDomesticas());

			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}

			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalDeAguasResidualesIndustriales());

			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalDeAguasResidualesInstitucionales());

			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}

			txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalDeInfiltracionLs());

			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}

			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaDTO.getDdCaudalTotalDeAguasResiduales());

			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}

			txtDdCenso2018.setValue(tecnologiaTratamientoAguaDTO.getDdCenso2018());

			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}

			txtDdCoberturaDeAlcantarillado.setValue(tecnologiaTratamientoAguaDTO.getDdCoberturaDeAlcantarillado());

			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}

			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaDTO.getDdDotacionNeta());

			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}

			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaDTO.getDdFactorDeRetorno());

			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaDTO.getDdFactorProduccionDeAguasResidualesComerciales());

			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}

			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaDTO.getDdInfiltracionLshas());

			if (txtDdMunicipio == null) {
				txtDdMunicipio = new SelectOneMenu();
			}

			txtDdMunicipio.setValue(tecnologiaTratamientoAguaDTO.getDdMunicipio());

			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}

			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaDTO.getDdNumeroDeHabitantesPorVivienda());

			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}

			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaDTO.getDdNumeroDeUsuarios());

			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}

			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaDTO.getDdPeriodoDeDisenio());

			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}

			txtDdPlanta.setValue(tecnologiaTratamientoAguaDTO.getDdPlanta());

			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}

			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaDTO.getDdPoblacionActual());

			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}

			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaDTO.getDdPoblacionEsperada());

			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}

			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaDTO.getDdQmedioLs());

			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}

			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaDTO.getDdTasaGeometrica());

			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}

			txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaDTO.getDdcCaudalDeCadaReactor());

			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}

			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaDTO.getDdcCaudalDeDiseniols());

			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}

			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaDTO.getDdcCaudalMaximols());

			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}

			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaDTO.getDdcCaudalMediols());

			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}

			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaDTO.getDdcDboMgl());

			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}

			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaDTO.getDdcDqoMgl());

			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}

			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaDTO.getDdcNumeroDeUnidades());

			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}

			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaDTO.getDdcSstMgl());

			if (txtDeVariable1 == null) {
				txtDeVariable1 = new InputText();
			}

			txtDeVariable1.setValue(tecnologiaTratamientoAguaDTO.getDeVariable1());

			if (txtDzmAlturam == null) {
				txtDzmAlturam = new InputText();
			}

			txtDzmAlturam.setValue(tecnologiaTratamientoAguaDTO.getDzmAlturam());

			if (txtDzmAnchom == null) {
				txtDzmAnchom = new InputText();
			}

			txtDzmAnchom.setValue(tecnologiaTratamientoAguaDTO.getDzmAnchom());

			if (txtDzmAreaM2 == null) {
				txtDzmAreaM2 = new InputText();
			}

			txtDzmAreaM2.setValue(tecnologiaTratamientoAguaDTO.getDzmAreaM2());

			if (txtDzmCargaOrganicaKgDbom3 == null) {
				txtDzmCargaOrganicaKgDbom3 = new InputText();
			}

			txtDzmCargaOrganicaKgDbom3.setValue(tecnologiaTratamientoAguaDTO.getDzmCargaOrganicaKgDbom3());

			if (txtDzmDiametrobm == null) {
				txtDzmDiametrobm = new InputText();
			}

			txtDzmDiametrobm.setValue(tecnologiaTratamientoAguaDTO.getDzmDiametrobm());

			if (txtDzmLargom == null) {
				txtDzmLargom = new InputText();
			}

			txtDzmLargom.setValue(tecnologiaTratamientoAguaDTO.getDzmLargom());

			if (txtDzmRelacionlb == null) {
				txtDzmRelacionlb = new InputText();
			}

			txtDzmRelacionlb.setValue(tecnologiaTratamientoAguaDTO.getDzmRelacionlb());

			if (txtDzmTiempoDeRetencionTotalenLaathoras == null) {
				txtDzmTiempoDeRetencionTotalenLaathoras = new InputText();
			}

			txtDzmTiempoDeRetencionTotalenLaathoras
					.setValue(tecnologiaTratamientoAguaDTO.getDzmTiempoDeRetencionTotalenLaathoras());

			if (txtDzmTiempoRetencionh == null) {
				txtDzmTiempoRetencionh = new InputText();
			}

			txtDzmTiempoRetencionh.setValue(tecnologiaTratamientoAguaDTO.getDzmTiempoRetencionh());

			if (txtDzmVelocidadmh == null) {
				txtDzmVelocidadmh = new InputText();
			}

			txtDzmVelocidadmh.setValue(tecnologiaTratamientoAguaDTO.getDzmVelocidadmh());

			if (txtDzmVolumenm3 == null) {
				txtDzmVolumenm3 = new InputText();
			}

			txtDzmVolumenm3.setValue(tecnologiaTratamientoAguaDTO.getDzmVolumenm3());

			if (txtDzsAnchoSuperiorm == null) {
				txtDzsAnchoSuperiorm = new InputText();
			}

			txtDzsAnchoSuperiorm.setValue(tecnologiaTratamientoAguaDTO.getDzsAnchoSuperiorm());

			if (txtDzsLargoTotalAsumidom == null) {
				txtDzsLargoTotalAsumidom = new InputText();
			}

			txtDzsLargoTotalAsumidom.setValue(tecnologiaTratamientoAguaDTO.getDzsLargoTotalAsumidom());

			if (txtDzsLargoTotalConAnchoCalculadom3 == null) {
				txtDzsLargoTotalConAnchoCalculadom3 = new InputText();
			}

			txtDzsLargoTotalConAnchoCalculadom3
					.setValue(tecnologiaTratamientoAguaDTO.getDzsLargoTotalConAnchoCalculadom3());

			if (txtDzsProfundidadZonaDeSedimentacionm == null) {
				txtDzsProfundidadZonaDeSedimentacionm = new InputText();
			}

			txtDzsProfundidadZonaDeSedimentacionm
					.setValue(tecnologiaTratamientoAguaDTO.getDzsProfundidadZonaDeSedimentacionm());

			if (txtDzsRelacionlbArriba == null) {
				txtDzsRelacionlbArriba = new InputText();
			}

			txtDzsRelacionlbArriba.setValue(tecnologiaTratamientoAguaDTO.getDzsRelacionlbArriba());

			if (txtDzsTalud == null) {
				txtDzsTalud = new InputText();
			}

			txtDzsTalud.setValue(tecnologiaTratamientoAguaDTO.getDzsTalud());

			if (txtDzsTiempoDeRetencionhoras == null) {
				txtDzsTiempoDeRetencionhoras = new InputText();
			}

			txtDzsTiempoDeRetencionhoras.setValue(tecnologiaTratamientoAguaDTO.getDzsTiempoDeRetencionhoras());

			if (txtDzsVolumenRequeridom3 == null) {
				txtDzsVolumenRequeridom3 = new InputText();
			}

			txtDzsVolumenRequeridom3.setValue(tecnologiaTratamientoAguaDTO.getDzsVolumenRequeridom3());

			if (txtDzsVolumenTotalCalculadom3 == null) {
				txtDzsVolumenTotalCalculadom3 = new InputText();
			}

			txtDzsVolumenTotalCalculadom3.setValue(tecnologiaTratamientoAguaDTO.getDzsVolumenTotalCalculadom3());

			if (txtDzsVolumenTotalConAnchoCalculadom3 == null) {
				txtDzsVolumenTotalConAnchoCalculadom3 = new InputText();
			}

			txtDzsVolumenTotalConAnchoCalculadom3
					.setValue(tecnologiaTratamientoAguaDTO.getDzsVolumenTotalConAnchoCalculadom3());

			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaDTO.getFmmCalcu());

			if (txtRmKt == null) {
				txtRmKt = new InputText();
			}

			txtRmKt.setValue(tecnologiaTratamientoAguaDTO.getRmKt());

			if (txtRmRemocionColiformesFecalesporcen == null) {
				txtRmRemocionColiformesFecalesporcen = new InputText();
			}

			txtRmRemocionColiformesFecalesporcen
					.setValue(tecnologiaTratamientoAguaDTO.getRmRemocionColiformesFecalesporcen());

			if (txtRmRemocionCqoporcen == null) {
				txtRmRemocionCqoporcen = new InputText();
			}

			txtRmRemocionCqoporcen.setValue(tecnologiaTratamientoAguaDTO.getRmRemocionCqoporcen());

			if (txtRmRemocionDboporcen == null) {
				txtRmRemocionDboporcen = new InputText();
			}

			txtRmRemocionDboporcen.setValue(tecnologiaTratamientoAguaDTO.getRmRemocionDboporcen());

			if (txtRmRemocionHuevosh == null) {
				txtRmRemocionHuevosh = new InputText();
			}

			txtRmRemocionHuevosh.setValue(tecnologiaTratamientoAguaDTO.getRmRemocionHuevosh());

			if (txtRmRemocionSst == null) {
				txtRmRemocionSst = new InputText();
			}

			txtRmRemocionSst.setValue(tecnologiaTratamientoAguaDTO.getRmRemocionSst());

			if (txtUsruAlturaTotalM == null) {
				txtUsruAlturaTotalM = new InputText();
			}

			txtUsruAlturaTotalM.setValue(tecnologiaTratamientoAguaDTO.getUsruAlturaTotalM());

			if (txtUsruAlturaUtilM == null) {
				txtUsruAlturaUtilM = new InputText();
			}

			txtUsruAlturaUtilM.setValue(tecnologiaTratamientoAguaDTO.getUsruAlturaUtilM());

			if (txtUsruDistanciaALinderosM == null) {
				txtUsruDistanciaALinderosM = new InputText();
			}

			txtUsruDistanciaALinderosM.setValue(tecnologiaTratamientoAguaDTO.getUsruDistanciaALinderosM());

			if (txtUsruEspesorDeLosaM == null) {
				txtUsruEspesorDeLosaM = new InputText();
			}

			txtUsruEspesorDeLosaM.setValue(tecnologiaTratamientoAguaDTO.getUsruEspesorDeLosaM());

			if (txtUsruEspesorDeMurosM == null) {
				txtUsruEspesorDeMurosM = new InputText();
			}

			txtUsruEspesorDeMurosM.setValue(tecnologiaTratamientoAguaDTO.getUsruEspesorDeMurosM());

			if (txtUsruL1M == null) {
				txtUsruL1M = new InputText();
			}

			txtUsruL1M.setValue(tecnologiaTratamientoAguaDTO.getUsruL1M());

			if (txtUsruProfundidadDeExcavacionM == null) {
				txtUsruProfundidadDeExcavacionM = new InputText();
			}

			txtUsruProfundidadDeExcavacionM.setValue(tecnologiaTratamientoAguaDTO.getUsruProfundidadDeExcavacionM());

			//

			if (txtArVariable1 == null) {
				txtArVariable1 = new InputText();
			}

			txtArVariable1.setValue(tecnologiaTratamientoAguaDTO.getArVariable1());

			if (txtArVariable10 == null) {
				txtArVariable10 = new InputText();
			}

			txtArVariable10.setValue(tecnologiaTratamientoAguaDTO.getArVariable10());

			if (txtArVariable2 == null) {
				txtArVariable2 = new InputText();
			}

			txtArVariable2.setValue(tecnologiaTratamientoAguaDTO.getArVariable2());

			if (txtArVariable3 == null) {
				txtArVariable3 = new InputText();
			}

			txtArVariable3.setValue(tecnologiaTratamientoAguaDTO.getArVariable3());

			if (txtArVariable4 == null) {
				txtArVariable4 = new InputText();
			}

			txtArVariable4.setValue(tecnologiaTratamientoAguaDTO.getArVariable4());

			if (txtArVariable5 == null) {
				txtArVariable5 = new InputText();
			}

			txtArVariable5.setValue(tecnologiaTratamientoAguaDTO.getArVariable5());

			if (txtArVariable6 == null) {
				txtArVariable6 = new InputText();
			}

			txtArVariable6.setValue(tecnologiaTratamientoAguaDTO.getArVariable6());

			if (txtArVariable7 == null) {
				txtArVariable7 = new InputText();
			}

			txtArVariable7.setValue(tecnologiaTratamientoAguaDTO.getArVariable7());

			if (txtArVariable8 == null) {
				txtArVariable8 = new InputText();
			}

			txtArVariable8.setValue(tecnologiaTratamientoAguaDTO.getArVariable8());

			if (txtArVariable9 == null) {
				txtArVariable9 = new InputText();
			}

			txtArVariable9.setValue(tecnologiaTratamientoAguaDTO.getArVariable9());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(tecnologiaTratamientoAguaDTO.getCompania());

			if (txtDeVariable1 == null) {
				txtDeVariable1 = new InputText();
			}

			txtDeVariable1.setValue(tecnologiaTratamientoAguaDTO.getDeVariable1());

			if (txtDeVariable10 == null) {
				txtDeVariable10 = new InputText();
			}

			txtDeVariable10.setValue(tecnologiaTratamientoAguaDTO.getDeVariable10());

			if (txtDeVariable2 == null) {
				txtDeVariable2 = new InputText();
			}

			txtDeVariable2.setValue(tecnologiaTratamientoAguaDTO.getDeVariable2());

			if (txtDeVariable3 == null) {
				txtDeVariable3 = new InputText();
			}

			txtDeVariable3.setValue(tecnologiaTratamientoAguaDTO.getDeVariable3());

			if (txtDeVariable4 == null) {
				txtDeVariable4 = new InputText();
			}

			txtDeVariable4.setValue(tecnologiaTratamientoAguaDTO.getDeVariable4());

			if (txtDeVariable5 == null) {
				txtDeVariable5 = new InputText();
			}

			txtDeVariable5.setValue(tecnologiaTratamientoAguaDTO.getDeVariable5());

			if (txtDeVariable6 == null) {
				txtDeVariable6 = new InputText();
			}

			txtDeVariable6.setValue(tecnologiaTratamientoAguaDTO.getDeVariable6());

			if (txtDeVariable7 == null) {
				txtDeVariable7 = new InputText();
			}

			txtDeVariable7.setValue(tecnologiaTratamientoAguaDTO.getDeVariable7());

			if (txtDeVariable8 == null) {
				txtDeVariable8 = new InputText();
			}

			txtDeVariable8.setValue(tecnologiaTratamientoAguaDTO.getDeVariable8());

			if (txtDeVariable9 == null) {
				txtDeVariable9 = new InputText();
			}

			txtDeVariable9.setValue(tecnologiaTratamientoAguaDTO.getDeVariable9());

			if (txtEstado == null) {
				txtEstado = new InputText();
			}

			txtEstado.setValue(tecnologiaTratamientoAguaDTO.getEstado());

			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}

			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaDTO.getTipoTecnologia());

			if (txtTsrVariable1 == null) {
				txtTsrVariable1 = new InputText();
			}

			txtTsrVariable1.setValue(tecnologiaTratamientoAguaDTO.getTsrVariable1());

			if (txtTsrVariable2 == null) {
				txtTsrVariable2 = new InputText();
			}

			txtTsrVariable2.setValue(tecnologiaTratamientoAguaDTO.getTsrVariable2());

			if (txtTsrVariable3 == null) {
				txtTsrVariable3 = new InputText();
			}

			txtTsrVariable3.setValue(tecnologiaTratamientoAguaDTO.getTsrVariable3());

			if (txtTsrVariable4 == null) {
				txtTsrVariable4 = new InputText();
			}

			txtTsrVariable4.setValue(tecnologiaTratamientoAguaDTO.getTsrVariable4());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaDTO.getUsuarioDigitacion());

			if (txtVlteVariable1 == null) {
				txtVlteVariable1 = new InputText();
			}

			txtVlteVariable1.setValue(tecnologiaTratamientoAguaDTO.getVlteVariable1());

			if (txtVlteVariable2 == null) {
				txtVlteVariable2 = new InputText();
			}

			txtVlteVariable2.setValue(tecnologiaTratamientoAguaDTO.getVlteVariable2());

			if (txtVlteVariable3 == null) {
				txtVlteVariable3 = new InputText();
			}

			txtVlteVariable3.setValue(tecnologiaTratamientoAguaDTO.getVlteVariable3());

			if (txtZaeVariable1 == null) {
				txtZaeVariable1 = new InputText();
			}

			txtZaeVariable1.setValue(tecnologiaTratamientoAguaDTO.getZaeVariable1());

			if (txtZaldVariable1 == null) {
				txtZaldVariable1 = new InputText();
			}

			txtZaldVariable1.setValue(tecnologiaTratamientoAguaDTO.getZaldVariable1());

			if (txtZaldVariable2 == null) {
				txtZaldVariable2 = new InputText();
			}

			txtZaldVariable2.setValue(tecnologiaTratamientoAguaDTO.getZaldVariable2());

			if (txtZdVariable1 == null) {
				txtZdVariable1 = new InputText();
			}

			txtZdVariable1.setValue(tecnologiaTratamientoAguaDTO.getZdVariable1());

			if (txtZdVariable2 == null) {
				txtZdVariable2 = new InputText();
			}

			txtZdVariable2.setValue(tecnologiaTratamientoAguaDTO.getZdVariable2());

			if (txtZsVariable1 == null) {
				txtZsVariable1 = new InputText();
			}

			txtZsVariable1.setValue(tecnologiaTratamientoAguaDTO.getZsVariable1());

			if (txtZsVariable2 == null) {
				txtZsVariable2 = new InputText();
			}

			txtZsVariable2.setValue(tecnologiaTratamientoAguaDTO.getZsVariable2());

			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}

			txtTecnologiaTratamientoAguaId.setValue(tecnologiaTratamientoAguaDTO.getTecnologiaTratamientoAguaId());

			if (txtsubtotalCostoOcv == null) {
				txtsubtotalCostoOcv = new InputNumber();
			}
			txtsubtotalCostoOcv.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvAdministracion());

			if (txtsubtotalCostoOcvAdministracion == null) {
				txtsubtotalCostoOcvAdministracion = new InputNumber();
			}
			txtsubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvAdministracion());

			if (txtsubtotalCostoOcvImprevistos == null) {
				txtsubtotalCostoOcvImprevistos = new InputNumber();
			}
			txtsubtotalCostoOcvImprevistos.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvImprevistos());

			if (txtsubtotalCostoOcvUtilidad == null) {
				txtsubtotalCostoOcvUtilidad = new InputNumber();
			}
			txtsubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvUtilidad());

			if (txtsubtotalCostoOcvIvaSobreUtilidad == null) {
				txtsubtotalCostoOcvIvaSobreUtilidad = new InputNumber();
			}
			txtsubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvIvaSobreUtilidad());

			if (txtsubtotalCostoOcvIvaEquipos == null) {
				txtsubtotalCostoOcvIvaEquipos = new InputNumber();
			}
			txtsubtotalCostoOcvIvaEquipos.setValue(tecnologiaTratamientoAguaDTO.getSubtotalCostoOcvIvaEquipos());

			if (txttotalCostoOcvPrimerAnio == null) {
				txttotalCostoOcvPrimerAnio = new InputNumber();
			}
			txttotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaDTO.getTotalCostoOcvPrimerAnio());

			if (txttotalCostoOcvPrimerProyectado == null) {
				txttotalCostoOcvPrimerProyectado = new InputNumber();
			}
			txttotalCostoOcvPrimerProyectado.setValue(tecnologiaTratamientoAguaDTO.getTotalCostoOcvPrimerProyectado());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(tecnologiaTratamientoAguaDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(tecnologiaTratamientoAguaDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAgua = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedTecnologiaTratamientoAgua = null;
		activeTapIndex = 0;

		// hola mañana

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

		if (txtCdeColiformesFecalesEfluenteUfc100ml != null) {
			txtCdeColiformesFecalesEfluenteUfc100ml.setValue(null);
			txtCdeColiformesFecalesEfluenteUfc100ml.setDisabled(true);
		}

		if (txtCdeDboEfluentemgl != null) {
			txtCdeDboEfluentemgl.setValue(null);
			txtCdeDboEfluentemgl.setDisabled(true);
		}

		if (txtCdeDqoEfluenteMgl != null) {
			txtCdeDqoEfluenteMgl.setValue(null);
			txtCdeDqoEfluenteMgl.setDisabled(true);
		}

		if (txtCdeHuevosDeHelmintosl != null) {
			txtCdeHuevosDeHelmintosl.setValue(null);
			txtCdeHuevosDeHelmintosl.setDisabled(true);
		}

		if (txtCdeSstEfluenteMgl != null) {
			txtCdeSstEfluenteMgl.setValue(null);
			txtCdeSstEfluenteMgl.setDisabled(true);
		}

		if (txtCkgColiformesFecalesEfluenteUfc100ml != null) {
			txtCkgColiformesFecalesEfluenteUfc100ml.setValue(null);
			txtCkgColiformesFecalesEfluenteUfc100ml.setDisabled(true);
		}

		if (txtCkgDboEfluenteKgd != null) {
			txtCkgDboEfluenteKgd.setValue(null);
			txtCkgDboEfluenteKgd.setDisabled(true);
		}

		if (txtCkgDqoEfluenteKgd != null) {
			txtCkgDqoEfluenteKgd.setValue(null);
			txtCkgDqoEfluenteKgd.setDisabled(true);
		}

		if (txtCkgHuevosDeHelmintosdia != null) {
			txtCkgHuevosDeHelmintosdia.setValue(null);
			txtCkgHuevosDeHelmintosdia.setDisabled(true);
		}

		if (txtCkgSstEfluenteKgd != null) {
			txtCkgSstEfluenteKgd.setValue(null);
			txtCkgSstEfluenteKgd.setDisabled(true);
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

		if (txtDzmAlturam != null) {
			txtDzmAlturam.setValue(null);
			txtDzmAlturam.setDisabled(true);
		}

		if (txtDzmAnchom != null) {
			txtDzmAnchom.setValue(null);
			txtDzmAnchom.setDisabled(true);
		}

		if (txtDzmAreaM2 != null) {
			txtDzmAreaM2.setValue(null);
			txtDzmAreaM2.setDisabled(true);
		}

		if (txtDzmCargaOrganicaKgDbom3 != null) {
			txtDzmCargaOrganicaKgDbom3.setValue(null);
			txtDzmCargaOrganicaKgDbom3.setDisabled(false);
		}

		if (txtDzmDiametrobm != null) {
			txtDzmDiametrobm.setValue(null);
			txtDzmDiametrobm.setDisabled(true);
		}

		if (txtDzmLargom != null) {
			txtDzmLargom.setValue(null);
			txtDzmLargom.setDisabled(true);
		}

		if (txtDzmRelacionlb != null) {
			txtDzmRelacionlb.setValue(null);
			txtDzmRelacionlb.setDisabled(false);
		}

		if (txtDzmTiempoDeRetencionTotalenLaathoras != null) {
			txtDzmTiempoDeRetencionTotalenLaathoras.setValue(null);
			txtDzmTiempoDeRetencionTotalenLaathoras.setDisabled(false);
		}

		if (txtDzmTiempoRetencionh != null) {
			txtDzmTiempoRetencionh.setValue(null);
			txtDzmTiempoRetencionh.setDisabled(true);
		}

		if (txtDzmVelocidadmh != null) {
			txtDzmVelocidadmh.setValue(null);
			txtDzmVelocidadmh.setDisabled(false);
		}

		if (txtDzmVolumenm3 != null) {
			txtDzmVolumenm3.setValue(null);
			txtDzmVolumenm3.setDisabled(true);
		}

		if (txtDzsAnchoSuperiorm != null) {
			txtDzsAnchoSuperiorm.setValue(null);
			txtDzsAnchoSuperiorm.setDisabled(true);
		}

		if (txtDzsLargoTotalAsumidom != null) {
			txtDzsLargoTotalAsumidom.setValue(null);
			txtDzsLargoTotalAsumidom.setDisabled(true);
		}

		if (txtDzsLargoTotalConAnchoCalculadom3 != null) {
			txtDzsLargoTotalConAnchoCalculadom3.setValue(null);
			txtDzsLargoTotalConAnchoCalculadom3.setDisabled(true);
		}

		if (txtDzsProfundidadZonaDeSedimentacionm != null) {
			txtDzsProfundidadZonaDeSedimentacionm.setValue(null);
			txtDzsProfundidadZonaDeSedimentacionm.setDisabled(false);
		}

		if (txtDzsRelacionlbArriba != null) {
			txtDzsRelacionlbArriba.setValue(null);
			txtDzsRelacionlbArriba.setDisabled(false);
		}

		if (txtDzsTalud != null) {
			txtDzsTalud.setValue(null);
			txtDzsTalud.setDisabled(false);
		}

		if (txtDzsTiempoDeRetencionhoras != null) {
			txtDzsTiempoDeRetencionhoras.setValue(null);
			txtDzsTiempoDeRetencionhoras.setDisabled(true);
		}

		if (txtDzsVolumenRequeridom3 != null) {
			txtDzsVolumenRequeridom3.setValue(null);
			txtDzsVolumenRequeridom3.setDisabled(true);
		}

		if (txtDzsVolumenTotalCalculadom3 != null) {
			txtDzsVolumenTotalCalculadom3.setValue(null);
			txtDzsVolumenTotalCalculadom3.setDisabled(true);
		}

		if (txtDzsVolumenTotalConAnchoCalculadom3 != null) {
			txtDzsVolumenTotalConAnchoCalculadom3.setValue(null);
			txtDzsVolumenTotalConAnchoCalculadom3.setDisabled(true);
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

		if (txtRmKt != null) {
			txtRmKt.setValue(null);
			txtRmKt.setDisabled(true);
		}

		if (txtRmRemocionColiformesFecalesporcen != null) {
			txtRmRemocionColiformesFecalesporcen.setValue(null);
			txtRmRemocionColiformesFecalesporcen.setDisabled(true);
		}

		if (txtRmRemocionCqoporcen != null) {
			txtRmRemocionCqoporcen.setValue(null);
			txtRmRemocionCqoporcen.setDisabled(true);
		}

		if (txtRmRemocionDboporcen != null) {
			txtRmRemocionDboporcen.setValue(null);
			txtRmRemocionDboporcen.setDisabled(true);
		}

		if (txtRmRemocionHuevosh != null) {
			txtRmRemocionHuevosh.setValue(null);
			txtRmRemocionHuevosh.setDisabled(true);
		}

		if (txtRmRemocionSst != null) {
			txtRmRemocionSst.setValue(null);
			txtRmRemocionSst.setDisabled(true);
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

		//

		if (dataDetalle != null) {
			dataDetalle = null;
		}
		if (txtArVariable10 != null) {
			txtArVariable10.setValue(null);
			txtArVariable10.setDisabled(true);
		}

		if (txtArVariable2 != null) {
			txtArVariable2.setValue(null);
			txtArVariable2.setDisabled(true);
		}

		if (txtArVariable3 != null) {
			txtArVariable3.setValue(null);
			txtArVariable3.setDisabled(true);
		}

		if (txtArVariable4 != null) {
			txtArVariable4.setValue(null);
			txtArVariable4.setDisabled(true);
		}

		if (txtArVariable5 != null) {
			txtArVariable5.setValue(null);
			txtArVariable5.setDisabled(true);
		}

		if (txtArVariable6 != null) {
			txtArVariable6.setValue(null);
			txtArVariable6.setDisabled(true);
		}

		if (txtArVariable7 != null) {
			txtArVariable7.setValue(null);
			txtArVariable7.setDisabled(true);
		}

		if (txtArVariable8 != null) {
			txtArVariable8.setValue(null);
			txtArVariable8.setDisabled(true);
		}

		if (txtArVariable9 != null) {
			txtArVariable9.setValue(null);
			txtArVariable9.setDisabled(true);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(false);
		}

		if (txtDeVariable1 != null) {
			txtDeVariable1.setValue(null);
			txtDeVariable1.setDisabled(false);
		}

		if (txtDeVariable10 != null) {
			txtDeVariable10.setValue(null);
			txtDeVariable10.setDisabled(false);
		}

		if (txtDeVariable2 != null) {
			txtDeVariable2.setValue(null);
			txtDeVariable2.setDisabled(false);
		}

		if (txtDeVariable3 != null) {
			txtDeVariable3.setValue(null);
			txtDeVariable3.setDisabled(false);
		}

		if (txtDeVariable4 != null) {
			txtDeVariable4.setValue(null);
			txtDeVariable4.setDisabled(true);
		}

		if (txtDeVariable5 != null) {
			txtDeVariable5.setValue(null);
			txtDeVariable5.setDisabled(false);
		}

		if (txtDeVariable6 != null) {
			txtDeVariable6.setValue(null);
			txtDeVariable6.setDisabled(false);
		}

		if (txtDeVariable7 != null) {
			txtDeVariable7.setValue(null);
			txtDeVariable7.setDisabled(false);
		}

		if (txtDeVariable8 != null) {
			txtDeVariable8.setValue(null);
			txtDeVariable8.setDisabled(false);
		}

		if (txtDeVariable9 != null) {
			txtDeVariable9.setValue(null);
			txtDeVariable9.setDisabled(false);
		}

		if (txtEstado != null) {
			txtEstado.setValue(null);
			txtEstado.setDisabled(false);
		}

		if (txtTipoTecnologia != null) {
			txtTipoTecnologia.setValue(null);
			txtTipoTecnologia.setDisabled(false);
		}

		if (txtTsrVariable1 != null) {
			txtTsrVariable1.setValue(null);
			txtTsrVariable1.setDisabled(false);
		}

		if (txtTsrVariable2 != null) {
			txtTsrVariable2.setValue(null);
			txtTsrVariable2.setDisabled(false);
		}

		if (txtTsrVariable3 != null) {
			txtTsrVariable3.setValue(null);
			txtTsrVariable3.setDisabled(false);
		}

		if (txtTsrVariable4 != null) {
			txtTsrVariable4.setValue(null);
			txtTsrVariable4.setDisabled(false);
		}

		if (txtUsuarioDigitacion != null) {
			txtUsuarioDigitacion.setValue(null);
			txtUsuarioDigitacion.setDisabled(false);
		}

		if (txtVlteVariable1 != null) {
			txtVlteVariable1.setValue(null);
			txtVlteVariable1.setDisabled(true);
		}

		if (txtVlteVariable2 != null) {
			txtVlteVariable2.setValue(null);
			txtVlteVariable2.setDisabled(true);
		}

		if (txtVlteVariable3 != null) {
			txtVlteVariable3.setValue(null);
			txtVlteVariable3.setDisabled(true);
		}

		if (txtZaeVariable1 != null) {
			txtZaeVariable1.setValue(null);
			txtZaeVariable1.setDisabled(true);
		}

		if (txtZaldVariable1 != null) {
			txtZaldVariable1.setValue(null);
			txtZaldVariable1.setDisabled(false);
		}

		if (txtZaldVariable2 != null) {
			txtZaldVariable2.setValue(null);
			txtZaldVariable2.setDisabled(true);
		}

		if (txtZdVariable1 != null) {
			txtZdVariable1.setValue(null);
			txtZdVariable1.setDisabled(true);
		}

		if (txtZdVariable2 != null) {
			txtZdVariable2.setValue(null);
			txtZdVariable2.setDisabled(true);
		}

		if (txtZsVariable1 != null) {
			txtZsVariable1.setValue(null);
			txtZsVariable1.setDisabled(true);
		}

		if (txtZsVariable2 != null) {
			txtZsVariable2.setValue(null);
			txtZsVariable2.setDisabled(true);
		}

		if (txtsubtotalCostoOcv != null) {
			txtsubtotalCostoOcv.setValue(null);
			txtsubtotalCostoOcv.setDisabled(true);
		}

		if (txtsubtotalCostoOcvAdministracion != null) {
			txtsubtotalCostoOcvAdministracion.setValue(null);
			txtsubtotalCostoOcvAdministracion.setDisabled(true);
		}

		if (txtsubtotalCostoOcvImprevistos != null) {
			txtsubtotalCostoOcvImprevistos.setValue(null);
			txtsubtotalCostoOcvImprevistos.setDisabled(true);
		}

		if (txtsubtotalCostoOcvUtilidad != null) {
			txtsubtotalCostoOcvUtilidad.setValue(null);
			txtsubtotalCostoOcvUtilidad.setDisabled(true);
		}

		if (txtsubtotalCostoOcvIvaSobreUtilidad != null) {
			txtsubtotalCostoOcvIvaSobreUtilidad.setValue(null);
			txtsubtotalCostoOcvIvaSobreUtilidad.setDisabled(true);
		}

		if (txtsubtotalCostoOcvIvaEquipos != null) {
			txtsubtotalCostoOcvIvaEquipos.setValue(null);
			txtsubtotalCostoOcvIvaEquipos.setDisabled(true);
		}

		if (txttotalCostoOcvPrimerAnio != null) {
			txttotalCostoOcvPrimerAnio.setValue(null);
			txttotalCostoOcvPrimerAnio.setDisabled(true);
		}

		if (txttotalCostoOcvPrimerProyectado != null) {
			txttotalCostoOcvPrimerProyectado.setValue(null);
			txttotalCostoOcvPrimerProyectado.setDisabled(true);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(false);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(false);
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
					? businessDelegator2View.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {

			//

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
			txtCdeColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCdeDboEfluentemgl.setDisabled(false);
			txtCdeDqoEfluenteMgl.setDisabled(false);
			txtCdeHuevosDeHelmintosl.setDisabled(false);
			txtCdeSstEfluenteMgl.setDisabled(false);
			txtCkgColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCkgDboEfluenteKgd.setDisabled(false);
			txtCkgDqoEfluenteKgd.setDisabled(false);
			txtCkgHuevosDeHelmintosdia.setDisabled(false);
			txtCkgSstEfluenteKgd.setDisabled(false);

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

			txtDzmAlturam.setDisabled(false);
			txtDzmAnchom.setDisabled(false);
			txtDzmAreaM2.setDisabled(false);
			txtDzmCargaOrganicaKgDbom3.setDisabled(false);
			txtDzmDiametrobm.setDisabled(false);
			txtDzmLargom.setDisabled(false);
			txtDzmRelacionlb.setDisabled(false);
			txtDzmTiempoDeRetencionTotalenLaathoras.setDisabled(false);
			txtDzmTiempoRetencionh.setDisabled(false);
			txtDzmVelocidadmh.setDisabled(false);
			txtDzmVolumenm3.setDisabled(false);
			txtDzsAnchoSuperiorm.setDisabled(false);
			txtDzsLargoTotalAsumidom.setDisabled(false);
			txtDzsLargoTotalConAnchoCalculadom3.setDisabled(false);
			txtDzsProfundidadZonaDeSedimentacionm.setDisabled(false);
			txtDzsRelacionlbArriba.setDisabled(false);
			txtDzsTalud.setDisabled(false);
			txtDzsTiempoDeRetencionhoras.setDisabled(false);
			txtDzsVolumenRequeridom3.setDisabled(false);
			txtDzsVolumenTotalCalculadom3.setDisabled(false);
			txtDzsVolumenTotalConAnchoCalculadom3.setDisabled(false);

			txtFmd.setDisabled(false);
			txtFmdCalcu.setDisabled(false);
			txtFmh.setDisabled(false);
			txtFmhCalcu.setDisabled(false);
			txtFmm.setDisabled(false);
			txtFmmCalcu.setDisabled(false);
			txtRmKt.setDisabled(false);
			txtRmRemocionColiformesFecalesporcen.setDisabled(false);
			txtRmRemocionCqoporcen.setDisabled(false);
			txtRmRemocionDboporcen.setDisabled(false);
			txtRmRemocionHuevosh.setDisabled(false);
			txtRmRemocionSst.setDisabled(false);

			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM.setDisabled(false);

			//

			txtArVariable1.setDisabled(false);
			txtArVariable10.setDisabled(false);
			txtArVariable2.setDisabled(false);
			txtArVariable3.setDisabled(false);
			txtArVariable4.setDisabled(false);
			txtArVariable5.setDisabled(false);
			txtArVariable6.setDisabled(false);
			txtArVariable7.setDisabled(false);
			txtArVariable8.setDisabled(false);
			txtArVariable9.setDisabled(false);
			txtCompania.setDisabled(false);
			txtDeVariable1.setDisabled(false);
			txtDeVariable10.setDisabled(false);
			txtDeVariable2.setDisabled(false);
			txtDeVariable3.setDisabled(false);
			txtDeVariable4.setDisabled(false);
			txtDeVariable5.setDisabled(false);
			txtDeVariable6.setDisabled(false);
			txtDeVariable7.setDisabled(false);
			txtDeVariable8.setDisabled(false);
			txtDeVariable9.setDisabled(false);
			txtEstado.setDisabled(false);
			txtTipoTecnologia.setDisabled(false);
			txtTsrVariable1.setDisabled(false);
			txtTsrVariable2.setDisabled(false);
			txtTsrVariable3.setDisabled(false);
			txtTsrVariable4.setDisabled(false);
			txtUsuarioDigitacion.setDisabled(false);
			txtVlteVariable1.setDisabled(false);
			txtVlteVariable2.setDisabled(false);
			txtVlteVariable3.setDisabled(false);
			txtZaeVariable1.setDisabled(false);
			txtZaldVariable1.setDisabled(false);
			txtZaldVariable2.setDisabled(false);
			txtZdVariable1.setDisabled(false);
			txtZdVariable2.setDisabled(false);
			txtZsVariable1.setDisabled(false);
			txtZsVariable2.setDisabled(false);
			txtsubtotalCostoOcv.setDisabled(false);
			txtsubtotalCostoOcvAdministracion.setDisabled(false);
			txtsubtotalCostoOcvImprevistos.setDisabled(false);
			txtsubtotalCostoOcvUtilidad.setDisabled(false);
			txtsubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
			txtsubtotalCostoOcvIvaEquipos.setDisabled(false);
			txttotalCostoOcvPrimerAnio.setDisabled(false);
			txttotalCostoOcvPrimerProyectado.setDisabled(false);
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setDisabled(false);
			txtTecnologiaTratamientoAguaId.setDisabled(false);
			btnSave.setDisabled(false);
		} else {

			//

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
			txtCdeColiformesFecalesEfluenteUfc100ml.setValue(entity.getCdeColiformesFecalesEfluenteUfc100ml());
			txtCdeColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCdeDboEfluentemgl.setValue(entity.getCdeDboEfluentemgl());
			txtCdeDboEfluentemgl.setDisabled(false);
			txtCdeDqoEfluenteMgl.setValue(entity.getCdeDqoEfluenteMgl());
			txtCdeDqoEfluenteMgl.setDisabled(false);
			txtCdeHuevosDeHelmintosl.setValue(entity.getCdeHuevosDeHelmintosl());
			txtCdeHuevosDeHelmintosl.setDisabled(false);
			txtCdeSstEfluenteMgl.setValue(entity.getCdeSstEfluenteMgl());
			txtCdeSstEfluenteMgl.setDisabled(false);
			txtCkgColiformesFecalesEfluenteUfc100ml.setValue(entity.getCkgColiformesFecalesEfluenteUfc100ml());
			txtCkgColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCkgDboEfluenteKgd.setValue(entity.getCkgDboEfluenteKgd());
			txtCkgDboEfluenteKgd.setDisabled(false);
			txtCkgDqoEfluenteKgd.setValue(entity.getCkgDqoEfluenteKgd());
			txtCkgDqoEfluenteKgd.setDisabled(false);
			txtCkgHuevosDeHelmintosdia.setValue(entity.getCkgHuevosDeHelmintosdia());
			txtCkgHuevosDeHelmintosdia.setDisabled(false);
			txtCkgSstEfluenteKgd.setValue(entity.getCkgSstEfluenteKgd());
			txtCkgSstEfluenteKgd.setDisabled(false);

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

			txtDzmAlturam.setValue(entity.getDzmAlturam());
			txtDzmAlturam.setDisabled(false);
			txtDzmAnchom.setValue(entity.getDzmAnchom());
			txtDzmAnchom.setDisabled(false);
			txtDzmAreaM2.setValue(entity.getDzmAreaM2());
			txtDzmAreaM2.setDisabled(false);
			txtDzmCargaOrganicaKgDbom3.setValue(entity.getDzmCargaOrganicaKgDbom3());
			txtDzmCargaOrganicaKgDbom3.setDisabled(false);
			txtDzmDiametrobm.setValue(entity.getDzmDiametrobm());
			txtDzmDiametrobm.setDisabled(false);
			txtDzmLargom.setValue(entity.getDzmLargom());
			txtDzmLargom.setDisabled(false);
			txtDzmRelacionlb.setValue(entity.getDzmRelacionlb());
			txtDzmRelacionlb.setDisabled(false);
			txtDzmTiempoDeRetencionTotalenLaathoras.setValue(entity.getDzmTiempoDeRetencionTotalenLaathoras());
			txtDzmTiempoDeRetencionTotalenLaathoras.setDisabled(false);
			txtDzmTiempoRetencionh.setValue(entity.getDzmTiempoRetencionh());
			txtDzmTiempoRetencionh.setDisabled(false);
			txtDzmVelocidadmh.setValue(entity.getDzmVelocidadmh());
			txtDzmVelocidadmh.setDisabled(false);
			txtDzmVolumenm3.setValue(entity.getDzmVolumenm3());
			txtDzmVolumenm3.setDisabled(false);
			txtDzsAnchoSuperiorm.setValue(entity.getDzsAnchoSuperiorm());
			txtDzsAnchoSuperiorm.setDisabled(false);
			txtDzsLargoTotalAsumidom.setValue(entity.getDzsLargoTotalAsumidom());
			txtDzsLargoTotalAsumidom.setDisabled(false);
			txtDzsLargoTotalConAnchoCalculadom3.setValue(entity.getDzsLargoTotalConAnchoCalculadom3());
			txtDzsLargoTotalConAnchoCalculadom3.setDisabled(false);
			txtDzsProfundidadZonaDeSedimentacionm.setValue(entity.getDzsProfundidadZonaDeSedimentacionm());
			txtDzsProfundidadZonaDeSedimentacionm.setDisabled(false);
			txtDzsRelacionlbArriba.setValue(entity.getDzsRelacionlbArriba());
			txtDzsRelacionlbArriba.setDisabled(false);
			txtDzsTalud.setValue(entity.getDzsTalud());
			txtDzsTalud.setDisabled(false);
			txtDzsTiempoDeRetencionhoras.setValue(entity.getDzsTiempoDeRetencionhoras());
			txtDzsTiempoDeRetencionhoras.setDisabled(false);
			txtDzsVolumenRequeridom3.setValue(entity.getDzsVolumenRequeridom3());
			txtDzsVolumenRequeridom3.setDisabled(false);
			txtDzsVolumenTotalCalculadom3.setValue(entity.getDzsVolumenTotalCalculadom3());
			txtDzsVolumenTotalCalculadom3.setDisabled(false);
			txtDzsVolumenTotalConAnchoCalculadom3.setValue(entity.getDzsVolumenTotalConAnchoCalculadom3());
			txtDzsVolumenTotalConAnchoCalculadom3.setDisabled(false);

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
			txtRmKt.setValue(entity.getRmKt());
			txtRmKt.setDisabled(false);
			txtRmRemocionColiformesFecalesporcen.setValue(entity.getRmRemocionColiformesFecalesporcen());
			txtRmRemocionColiformesFecalesporcen.setDisabled(false);
			txtRmRemocionCqoporcen.setValue(entity.getRmRemocionCqoporcen());
			txtRmRemocionCqoporcen.setDisabled(false);
			txtRmRemocionDboporcen.setValue(entity.getRmRemocionDboporcen());
			txtRmRemocionDboporcen.setDisabled(false);
			txtRmRemocionHuevosh.setValue(entity.getRmRemocionHuevosh());
			txtRmRemocionHuevosh.setDisabled(false);
			txtRmRemocionSst.setValue(entity.getRmRemocionSst());
			txtRmRemocionSst.setDisabled(false);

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
			//

			txtArVariable1.setValue(entity.getArVariable1());
			txtArVariable1.setDisabled(false);
			txtArVariable10.setValue(entity.getArVariable10());
			txtArVariable10.setDisabled(false);
			txtArVariable2.setValue(entity.getArVariable2());
			txtArVariable2.setDisabled(false);
			txtArVariable3.setValue(entity.getArVariable3());
			txtArVariable3.setDisabled(false);
			txtArVariable4.setValue(entity.getArVariable4());
			txtArVariable4.setDisabled(false);
			txtArVariable5.setValue(entity.getArVariable5());
			txtArVariable5.setDisabled(false);
			txtArVariable6.setValue(entity.getArVariable6());
			txtArVariable6.setDisabled(false);
			txtArVariable7.setValue(entity.getArVariable7());
			txtArVariable7.setDisabled(false);
			txtArVariable8.setValue(entity.getArVariable8());
			txtArVariable8.setDisabled(false);
			txtArVariable9.setValue(entity.getArVariable9());
			txtArVariable9.setDisabled(false);
			txtCompania.setValue(entity.getCompania());
			txtCompania.setDisabled(false);
			txtDeVariable1.setValue(entity.getDeVariable1());
			txtDeVariable1.setDisabled(false);
			txtDeVariable10.setValue(entity.getDeVariable10());
			txtDeVariable10.setDisabled(false);
			txtDeVariable2.setValue(entity.getDeVariable2());
			txtDeVariable2.setDisabled(false);
			txtDeVariable3.setValue(entity.getDeVariable3());
			txtDeVariable3.setDisabled(false);
			txtDeVariable4.setValue(entity.getDeVariable4());
			txtDeVariable4.setDisabled(false);
			txtDeVariable5.setValue(entity.getDeVariable5());
			txtDeVariable5.setDisabled(false);
			txtDeVariable6.setValue(entity.getDeVariable6());
			txtDeVariable6.setDisabled(false);
			txtDeVariable7.setValue(entity.getDeVariable7());
			txtDeVariable7.setDisabled(false);
			txtDeVariable8.setValue(entity.getDeVariable8());
			txtDeVariable8.setDisabled(false);
			txtDeVariable9.setValue(entity.getDeVariable9());
			txtDeVariable9.setDisabled(false);
			txtEstado.setValue(entity.getEstado());
			txtEstado.setDisabled(false);
			txtsubtotalCostoOcv.setDisabled(false);
			txtsubtotalCostoOcvAdministracion.setDisabled(false);
			txtsubtotalCostoOcvImprevistos.setDisabled(false);
			txtsubtotalCostoOcvUtilidad.setDisabled(false);
			txtsubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
			txtsubtotalCostoOcvIvaEquipos.setDisabled(false);
			txttotalCostoOcvPrimerAnio.setDisabled(false);
			txttotalCostoOcvPrimerProyectado.setDisabled(false);
			txtFechaCreacion.setValue(entity.getFechaCreacion());
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setValue(entity.getFechaModificacion());
			txtFechaModificacion.setDisabled(false);
			txtTipoTecnologia.setValue(entity.getTipoTecnologia());
			txtTipoTecnologia.setDisabled(false);
			txtTsrVariable1.setValue(entity.getTsrVariable1());
			txtTsrVariable1.setDisabled(false);
			txtTsrVariable2.setValue(entity.getTsrVariable2());
			txtTsrVariable2.setDisabled(false);
			txtTsrVariable3.setValue(entity.getTsrVariable3());
			txtTsrVariable3.setDisabled(false);
			txtTsrVariable4.setValue(entity.getTsrVariable4());
			txtTsrVariable4.setDisabled(false);
			txtUsuarioDigitacion.setValue(entity.getUsuarioDigitacion());
			txtUsuarioDigitacion.setDisabled(false);
			txtVlteVariable1.setValue(entity.getVlteVariable1());
			txtVlteVariable1.setDisabled(false);
			txtVlteVariable2.setValue(entity.getVlteVariable2());
			txtVlteVariable2.setDisabled(false);
			txtVlteVariable3.setValue(entity.getVlteVariable3());
			txtVlteVariable3.setDisabled(false);
			txtZaeVariable1.setValue(entity.getZaeVariable1());
			txtZaeVariable1.setDisabled(false);
			txtZaldVariable1.setValue(entity.getZaldVariable1());
			txtZaldVariable1.setDisabled(false);
			txtZaldVariable2.setValue(entity.getZaldVariable2());
			txtZaldVariable2.setDisabled(false);
			txtZdVariable1.setValue(entity.getZdVariable1());
			txtZdVariable1.setDisabled(false);
			txtZdVariable2.setValue(entity.getZdVariable2());
			txtZdVariable2.setDisabled(false);
			txtZsVariable1.setValue(entity.getZsVariable1());
			txtZsVariable1.setDisabled(false);
			txtZsVariable2.setValue(entity.getZsVariable2());
			txtZsVariable2.setDisabled(false);
			txtTecnologiaTratamientoAguaId.setValue(entity.getTecnologiaTratamientoAguaId());
			txtTecnologiaTratamientoAguaId.setDisabled(true);
			btnSave.setDisabled(false);

			if (btnDelete != null) {
				btnDelete.setDisabled(false);
			}
		}
	}
	
	//edit laguna 
	
	public String action_editLaguna(ActionEvent evt) {
		selectedTecnologiaTratamientoAgua = (TecnologiaTratamientoAguaDTO) (evt.getComponent().getAttributes().get("selectedTecnologiaTratamientoAgua"));
		try {
			
			// txtsubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcv());
						// txtsubtotalCostoOcv.setDisabled(true);

						// txtsubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvAdministracion());
						// txtsubtotalCostoOcvAdministracion.setDisabled(true);

						// txtsubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvImprevistos());
						// txtsubtotalCostoOcvImprevistos.setDisabled(true);

						// txtsubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvUtilidad());
						// txtsubtotalCostoOcvUtilidad.setDisabled(true);

						// txtsubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvIvaSobreUtilidad());
						// txtsubtotalCostoOcvIvaSobreUtilidad.setDisabled(true);

						// txtsubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvIvaEquipos());
						// txtsubtotalCostoOcvIvaEquipos.setDisabled(true);

						// txttotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAgua.getTotalCostoOcvPrimerAnio());
						// txttotalCostoOcvPrimerAnio.setDisabled(true);

						// txttotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAgua.getTotalCostoOcvPrimerProyectado());
						// txttotalCostoOcvPrimerProyectado.setDisabled(true);

						// txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());
						// txtTecnologiaTratamientoAguaId.setDisabled(true);
						dataDetalle = null;
						dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(
								selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());

						btnSave.setDisabled(false);
						setShowDialog(true);
						activeTapIndex = 0;
					} catch (Exception e) {
						entity = null;
					}
					return "";
				}

			
		

	public String action_edit(ActionEvent evt) {
		selectedTecnologiaTratamientoAgua = (TecnologiaTratamientoAguaDTO) (evt.getComponent().getAttributes().get("selectedTecnologiaTratamientoAgua"));
		try {

			//

			txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcColiformesFecalesPercapitaUfchabdia());
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcDbo5PercapitaKghabdia());
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcDqoPercapitaKghabdia());
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcEcoliPercapitaUfchabdia());
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAgua.getApdcHuevosHelmintosPercapitaHuevosl());
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcNitrogenoTotalPercapitaKghabdia());
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcSstPercapitaKghabdia());
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAgua.getApdcSulfatosPercapitaKghabdia());
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);

			txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAgua.getCaudalMaximoDiario());
			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAgua.getCaudalMaximoHorario());
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAgua.getCaudalMaximoMensual());
			txtCaudalMaximoMensual.setDisabled(false);
			txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAgua.getCcddDbo5AfluenteKgdia());
			txtCcddDbo5AfluenteKgdia.setDisabled(false);
			txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAgua.getCcddDqoAfluenteKgdia());
			txtCcddDqoAfluenteKgdia.setDisabled(false);
			txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAgua.getCcddSstAfluenteKgdia());
			txtCcddSstAfluenteKgdia.setDisabled(false);
			txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAgua.getCcddTaTemperaturaAmbienteoc());
			txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
			txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAgua.getCcddTitemperaturaAfluenteoc());
			txtCcddTitemperaturaAfluenteoc.setDisabled(false);
			txtCdaColiformesFecalesUfc100ml
					.setValue(selectedTecnologiaTratamientoAgua.getCdaColiformesFecalesUfc100ml());
			txtCdaColiformesFecalesUfc100ml.setDisabled(false);
			txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAgua.getCdaDbomgl());
			txtCdaDbomgl.setDisabled(false);
			txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAgua.getCdaDqomlg());
			txtCdaDqomlg.setDisabled(false);
			txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAgua.getCdaEcoliUfc100Ml());
			txtCdaEcoliUfc100Ml.setDisabled(false);
			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(selectedTecnologiaTratamientoAgua.getCdaHuevosDeHelmintosHuevoslitro());
			txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
			txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAgua.getCdaNitrogenoTotalmgl());
			txtCdaNitrogenoTotalmgl.setDisabled(false);
			txtCdaPh.setValue(selectedTecnologiaTratamientoAgua.getCdaPh());
			txtCdaPh.setDisabled(false);
			txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAgua.getCdaSstmgl());
			txtCdaSstmgl.setDisabled(false);
			txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAgua.getCdaSulfatosmgl());
			txtCdaSulfatosmgl.setDisabled(false);
			txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAgua.getCdaTemperatura());
			txtCdaTemperatura.setDisabled(false);
			txtCdeColiformesFecalesEfluenteUfc100ml
					.setValue(selectedTecnologiaTratamientoAgua.getCdeColiformesFecalesEfluenteUfc100ml());
			txtCdeColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCdeDboEfluentemgl.setValue(selectedTecnologiaTratamientoAgua.getCdeDboEfluentemgl());
			txtCdeDboEfluentemgl.setDisabled(false);
			txtCdeDqoEfluenteMgl.setValue(selectedTecnologiaTratamientoAgua.getCdeDqoEfluenteMgl());
			txtCdeDqoEfluenteMgl.setDisabled(false);
			txtCdeHuevosDeHelmintosl.setValue(selectedTecnologiaTratamientoAgua.getCdeHuevosDeHelmintosl());
			txtCdeHuevosDeHelmintosl.setDisabled(false);
			txtCdeSstEfluenteMgl.setValue(selectedTecnologiaTratamientoAgua.getCdeSstEfluenteMgl());
			txtCdeSstEfluenteMgl.setDisabled(false);
			txtCkgColiformesFecalesEfluenteUfc100ml
					.setValue(selectedTecnologiaTratamientoAgua.getCkgColiformesFecalesEfluenteUfc100ml());
			txtCkgColiformesFecalesEfluenteUfc100ml.setDisabled(false);
			txtCkgDboEfluenteKgd.setValue(selectedTecnologiaTratamientoAgua.getCkgDboEfluenteKgd());
			txtCkgDboEfluenteKgd.setDisabled(false);
			txtCkgDqoEfluenteKgd.setValue(selectedTecnologiaTratamientoAgua.getCkgDqoEfluenteKgd());
			txtCkgDqoEfluenteKgd.setDisabled(false);
			txtCkgHuevosDeHelmintosdia.setValue(selectedTecnologiaTratamientoAgua.getCkgHuevosDeHelmintosdia());
			txtCkgHuevosDeHelmintosdia.setDisabled(false);
			txtCkgSstEfluenteKgd.setValue(selectedTecnologiaTratamientoAgua.getCkgSstEfluenteKgd());
			txtCkgSstEfluenteKgd.setDisabled(false);

			txtDdAniocenso.setValue(selectedTecnologiaTratamientoAgua.getDdAniocenso());
			txtDdAniocenso.setDisabled(false);
			txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAgua.getDdAreaComercial());
			txtDdAreaComercial.setDisabled(false);
			txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAgua.getDdAreaIndustrial());
			txtDdAreaIndustrial.setDisabled(false);
			txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAgua.getDdAreaInfiltracionHas());
			txtDdAreaInfiltracionHas.setDisabled(false);
			txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAgua.getDdAreaInstitucionales());
			txtDdAreaInstitucionales.setDisabled(false);
			txtDdCaudalDeAguasResidualesComerciales
					.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalDeAguasResidualesComerciales());
			txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalDeAguasResidualesDomesticas());
			txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalDeAguasResidualesIndustriales());
			txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalDeAguasResidualesInstitucionales());
			txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
			txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalDeInfiltracionLs());
			txtDdCaudalDeInfiltracionLs.setDisabled(false);
			txtDdCaudalTotalDeAguasResiduales
					.setValue(selectedTecnologiaTratamientoAgua.getDdCaudalTotalDeAguasResiduales());
			txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
			txtDdCenso2018.setValue(selectedTecnologiaTratamientoAgua.getDdCenso2018());
			txtDdCenso2018.setDisabled(false);
			txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAgua.getDdCoberturaDeAlcantarillado());
			txtDdCoberturaDeAlcantarillado.setDisabled(false);
			txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAgua.getDdDotacionNeta());
			txtDdDotacionNeta.setDisabled(false);
			txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAgua.getDdFactorDeRetorno());
			txtDdFactorDeRetorno.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesComerciales
					.setValue(selectedTecnologiaTratamientoAgua.getDdFactorProduccionDeAguasResidualesComerciales());
			txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesIndustriales
					.setValue(selectedTecnologiaTratamientoAgua.getDdFactorProduccionDeAguasResidualesIndustriales());
			txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					selectedTecnologiaTratamientoAgua.getDdFactorProduccionDeAguasResidualesInstitucionales());
			txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
			txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAgua.getDdInfiltracionLshas());
			txtDdInfiltracionLshas.setDisabled(false);
			txtDdMunicipio.setValue(selectedTecnologiaTratamientoAgua.getDdMunicipio());
			txtDdMunicipio.setDisabled(false);
			txtDdNumeroDeHabitantesPorVivienda
					.setValue(selectedTecnologiaTratamientoAgua.getDdNumeroDeHabitantesPorVivienda());
			txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
			txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAgua.getDdNumeroDeUsuarios());
			txtDdNumeroDeUsuarios.setDisabled(false);
			txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAgua.getDdPeriodoDeDisenio());
			txtDdPeriodoDeDisenio.setDisabled(false);
			txtDdPlanta.setValue(selectedTecnologiaTratamientoAgua.getDdPlanta());
			txtDdPlanta.setDisabled(false);
			txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAgua.getDdPoblacionActual());
			txtDdPoblacionActual.setDisabled(false);
			txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAgua.getDdPoblacionEsperada());
			txtDdPoblacionEsperada.setDisabled(false);
			txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAgua.getDdQmedioLs());
			txtDdQmedioLs.setDisabled(false);
			txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAgua.getDdTasaGeometrica());
			txtDdTasaGeometrica.setDisabled(false);
			txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAgua.getDdcCaudalDeCadaReactor());
			txtDdcCaudalDeCadaReactor.setDisabled(false);
			txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAgua.getDdcCaudalDeDiseniols());
			txtDdcCaudalDeDiseniols.setDisabled(false);
			txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAgua.getDdcCaudalMaximols());
			txtDdcCaudalMaximols.setDisabled(false);
			txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAgua.getDdcCaudalMediols());
			txtDdcCaudalMediols.setDisabled(false);
			txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAgua.getDdcDboMgl());
			txtDdcDboMgl.setDisabled(false);
			txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAgua.getDdcDqoMgl());
			txtDdcDqoMgl.setDisabled(false);
			txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAgua.getDdcNumeroDeUnidades());
			txtDdcNumeroDeUnidades.setDisabled(false);
			txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAgua.getDdcSstMgl());
			txtDdcSstMgl.setDisabled(false);

			txtDzmAlturam.setValue(selectedTecnologiaTratamientoAgua.getDzmAlturam());
			txtDzmAlturam.setDisabled(false);
			txtDzmAnchom.setValue(selectedTecnologiaTratamientoAgua.getDzmAnchom());
			txtDzmAnchom.setDisabled(false);
			txtDzmAreaM2.setValue(selectedTecnologiaTratamientoAgua.getDzmAreaM2());
			txtDzmAreaM2.setDisabled(false);
			txtDzmCargaOrganicaKgDbom3.setValue(selectedTecnologiaTratamientoAgua.getDzmCargaOrganicaKgDbom3());
			txtDzmCargaOrganicaKgDbom3.setDisabled(false);
			txtDzmDiametrobm.setValue(selectedTecnologiaTratamientoAgua.getDzmDiametrobm());
			txtDzmDiametrobm.setDisabled(false);
			txtDzmLargom.setValue(selectedTecnologiaTratamientoAgua.getDzmLargom());
			txtDzmLargom.setDisabled(false);
			txtDzmRelacionlb.setValue(selectedTecnologiaTratamientoAgua.getDzmRelacionlb());
			txtDzmRelacionlb.setDisabled(false);
			txtDzmTiempoDeRetencionTotalenLaathoras
					.setValue(selectedTecnologiaTratamientoAgua.getDzmTiempoDeRetencionTotalenLaathoras());
			txtDzmTiempoDeRetencionTotalenLaathoras.setDisabled(false);
			txtDzmTiempoRetencionh.setValue(selectedTecnologiaTratamientoAgua.getDzmTiempoRetencionh());
			txtDzmTiempoRetencionh.setDisabled(false);
			txtDzmVelocidadmh.setValue(selectedTecnologiaTratamientoAgua.getDzmVelocidadmh());
			txtDzmVelocidadmh.setDisabled(false);
			txtDzmVolumenm3.setValue(selectedTecnologiaTratamientoAgua.getDzmVolumenm3());
			txtDzmVolumenm3.setDisabled(false);
			txtDzsAnchoSuperiorm.setValue(selectedTecnologiaTratamientoAgua.getDzsAnchoSuperiorm());
			txtDzsAnchoSuperiorm.setDisabled(false);
			txtDzsLargoTotalAsumidom.setValue(selectedTecnologiaTratamientoAgua.getDzsLargoTotalAsumidom());
			txtDzsLargoTotalAsumidom.setDisabled(false);
			txtDzsLargoTotalConAnchoCalculadom3
					.setValue(selectedTecnologiaTratamientoAgua.getDzsLargoTotalConAnchoCalculadom3());
			txtDzsLargoTotalConAnchoCalculadom3.setDisabled(false);
			txtDzsProfundidadZonaDeSedimentacionm
					.setValue(selectedTecnologiaTratamientoAgua.getDzsProfundidadZonaDeSedimentacionm());
			txtDzsProfundidadZonaDeSedimentacionm.setDisabled(false);
			txtDzsRelacionlbArriba.setValue(selectedTecnologiaTratamientoAgua.getDzsRelacionlbArriba());
			txtDzsRelacionlbArriba.setDisabled(false);
			txtDzsTalud.setValue(selectedTecnologiaTratamientoAgua.getDzsTalud());
			txtDzsTalud.setDisabled(false);
			txtDzsTiempoDeRetencionhoras.setValue(selectedTecnologiaTratamientoAgua.getDzsTiempoDeRetencionhoras());
			txtDzsTiempoDeRetencionhoras.setDisabled(false);
			txtDzsVolumenRequeridom3.setValue(selectedTecnologiaTratamientoAgua.getDzsVolumenRequeridom3());
			txtDzsVolumenRequeridom3.setDisabled(false);
			txtDzsVolumenTotalCalculadom3.setValue(selectedTecnologiaTratamientoAgua.getDzsVolumenTotalCalculadom3());
			txtDzsVolumenTotalCalculadom3.setDisabled(false);
			txtDzsVolumenTotalConAnchoCalculadom3
					.setValue(selectedTecnologiaTratamientoAgua.getDzsVolumenTotalConAnchoCalculadom3());
			txtDzsVolumenTotalConAnchoCalculadom3.setDisabled(false);

			txtFmd.setValue(selectedTecnologiaTratamientoAgua.getFmd());
			txtFmd.setDisabled(false);
			txtFmdCalcu.setValue(selectedTecnologiaTratamientoAgua.getFmdCalcu());
			txtFmdCalcu.setDisabled(false);
			txtFmh.setValue(selectedTecnologiaTratamientoAgua.getFmh());
			txtFmh.setDisabled(false);
			txtFmhCalcu.setValue(selectedTecnologiaTratamientoAgua.getFmhCalcu());
			txtFmhCalcu.setDisabled(false);
			txtFmm.setValue(selectedTecnologiaTratamientoAgua.getFmm());
			txtFmm.setDisabled(false);
			txtFmmCalcu.setValue(selectedTecnologiaTratamientoAgua.getFmmCalcu());
			txtFmmCalcu.setDisabled(false);
			txtRmKt.setValue(selectedTecnologiaTratamientoAgua.getRmKt());
			txtRmKt.setDisabled(false);
			txtRmRemocionColiformesFecalesporcen
					.setValue(selectedTecnologiaTratamientoAgua.getRmRemocionColiformesFecalesporcen());
			txtRmRemocionColiformesFecalesporcen.setDisabled(false);
			txtRmRemocionCqoporcen.setValue(selectedTecnologiaTratamientoAgua.getRmRemocionCqoporcen());
			txtRmRemocionCqoporcen.setDisabled(false);
			txtRmRemocionDboporcen.setValue(selectedTecnologiaTratamientoAgua.getRmRemocionDboporcen());
			txtRmRemocionDboporcen.setDisabled(false);
			txtRmRemocionHuevosh.setValue(selectedTecnologiaTratamientoAgua.getRmRemocionHuevosh());
			txtRmRemocionHuevosh.setDisabled(false);
			txtRmRemocionSst.setValue(selectedTecnologiaTratamientoAgua.getRmRemocionSst());
			txtRmRemocionSst.setDisabled(false);

			txtUsruAlturaTotalM.setValue(selectedTecnologiaTratamientoAgua.getUsruAlturaTotalM());
			txtUsruAlturaTotalM.setDisabled(false);
			txtUsruAlturaUtilM.setValue(selectedTecnologiaTratamientoAgua.getUsruAlturaUtilM());
			txtUsruAlturaUtilM.setDisabled(false);
			txtUsruDistanciaALinderosM.setValue(selectedTecnologiaTratamientoAgua.getUsruDistanciaALinderosM());
			txtUsruDistanciaALinderosM.setDisabled(false);
			txtUsruEspesorDeLosaM.setValue(selectedTecnologiaTratamientoAgua.getUsruEspesorDeLosaM());
			txtUsruEspesorDeLosaM.setDisabled(false);
			txtUsruEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAgua.getUsruEspesorDeMurosM());
			txtUsruEspesorDeMurosM.setDisabled(false);
			txtUsruL1M.setValue(selectedTecnologiaTratamientoAgua.getUsruL1M());
			txtUsruL1M.setDisabled(false);
			txtUsruProfundidadDeExcavacionM
					.setValue(selectedTecnologiaTratamientoAgua.getUsruProfundidadDeExcavacionM());
			txtUsruProfundidadDeExcavacionM.setDisabled(false);

			//

			txtArVariable1.setValue(selectedTecnologiaTratamientoAgua.getArVariable1());
			txtArVariable1.setDisabled(false);
			txtArVariable10.setValue(selectedTecnologiaTratamientoAgua.getArVariable10());
			txtArVariable10.setDisabled(true);
			txtArVariable2.setValue(selectedTecnologiaTratamientoAgua.getArVariable2());
			txtArVariable2.setDisabled(true);
			txtArVariable3.setValue(selectedTecnologiaTratamientoAgua.getArVariable3());
			txtArVariable3.setDisabled(true);
			txtArVariable4.setValue(selectedTecnologiaTratamientoAgua.getArVariable4());
			txtArVariable4.setDisabled(true);
			txtArVariable5.setValue(selectedTecnologiaTratamientoAgua.getArVariable5());
			txtArVariable5.setDisabled(true);
			txtArVariable6.setValue(selectedTecnologiaTratamientoAgua.getArVariable6());
			txtArVariable6.setDisabled(true);
			txtArVariable7.setValue(selectedTecnologiaTratamientoAgua.getArVariable7());
			txtArVariable7.setDisabled(true);
			txtArVariable8.setValue(selectedTecnologiaTratamientoAgua.getArVariable8());
			txtArVariable8.setDisabled(true);
			txtArVariable9.setValue(selectedTecnologiaTratamientoAgua.getArVariable9());
			txtArVariable9.setDisabled(true);
			// txtCompania.setValue(selectedTecnologiaTratamientoAgua.getCompania());
			// txtCompania.setDisabled(false);
			txtDeVariable1.setValue(selectedTecnologiaTratamientoAgua.getDeVariable1());
			txtDeVariable1.setDisabled(false);
			txtDeVariable10.setValue(selectedTecnologiaTratamientoAgua.getDeVariable10());
			txtDeVariable10.setDisabled(false);
			txtDeVariable2.setValue(selectedTecnologiaTratamientoAgua.getDeVariable2());
			txtDeVariable2.setDisabled(false);
			txtDeVariable3.setValue(selectedTecnologiaTratamientoAgua.getDeVariable3());
			txtDeVariable3.setDisabled(false);
			txtDeVariable4.setValue(selectedTecnologiaTratamientoAgua.getDeVariable4());
			txtDeVariable4.setDisabled(true);
			txtDeVariable5.setValue(selectedTecnologiaTratamientoAgua.getDeVariable5());
			txtDeVariable5.setDisabled(false);
			txtDeVariable6.setValue(selectedTecnologiaTratamientoAgua.getDeVariable6());
			txtDeVariable6.setDisabled(false);
			txtDeVariable7.setValue(selectedTecnologiaTratamientoAgua.getDeVariable7());
			txtDeVariable7.setDisabled(false);
			txtDeVariable8.setValue(selectedTecnologiaTratamientoAgua.getDeVariable8());
			txtDeVariable8.setDisabled(false);
			txtDeVariable9.setValue(selectedTecnologiaTratamientoAgua.getDeVariable9());
			txtDeVariable9.setDisabled(false);
			// txtEstado.setValue(selectedTecnologiaTratamientoAgua.getEstado());
			// txtEstado.setDisabled(false);
			// txtFechaCreacion.setValue(selectedTecnologiaTratamientoAgua.getFechaCreacion());
			// txtFechaCreacion.setDisabled(false);
			// txtFechaModificacion.setValue(selectedTecnologiaTratamientoAgua.getFechaModificacion());
			// txtFechaModificacion.setDisabled(false);
			txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAgua.getTipoTecnologia());
			txtTipoTecnologia.setDisabled(false);
			txtTsrVariable1.setValue(selectedTecnologiaTratamientoAgua.getTsrVariable1());
			txtTsrVariable1.setDisabled(false);
			txtTsrVariable2.setValue(selectedTecnologiaTratamientoAgua.getTsrVariable2());
			txtTsrVariable2.setDisabled(false);
			txtTsrVariable3.setValue(selectedTecnologiaTratamientoAgua.getTsrVariable3());
			txtTsrVariable3.setDisabled(false);
			txtTsrVariable4.setValue(selectedTecnologiaTratamientoAgua.getTsrVariable4());
			txtTsrVariable4.setDisabled(false);
			// txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAgua.getUsuarioDigitacion());
			// txtUsuarioDigitacion.setDisabled(false);
			txtVlteVariable1.setValue(selectedTecnologiaTratamientoAgua.getVlteVariable1());
			txtVlteVariable1.setDisabled(true);
			txtVlteVariable2.setValue(selectedTecnologiaTratamientoAgua.getVlteVariable2());
			txtVlteVariable2.setDisabled(true);
			txtVlteVariable3.setValue(selectedTecnologiaTratamientoAgua.getVlteVariable3());
			txtVlteVariable3.setDisabled(true);
			txtZaeVariable1.setValue(selectedTecnologiaTratamientoAgua.getZaeVariable1());
			txtZaeVariable1.setDisabled(true);
			txtZaldVariable1.setValue(selectedTecnologiaTratamientoAgua.getZaldVariable1());
			txtZaldVariable1.setDisabled(false);
			txtZaldVariable2.setValue(selectedTecnologiaTratamientoAgua.getZaldVariable2());
			txtZaldVariable2.setDisabled(true);
			txtZdVariable1.setValue(selectedTecnologiaTratamientoAgua.getZdVariable1());
			txtZdVariable1.setDisabled(true);
			txtZdVariable2.setValue(selectedTecnologiaTratamientoAgua.getZdVariable2());
			txtZdVariable2.setDisabled(true);
			txtZsVariable1.setValue(selectedTecnologiaTratamientoAgua.getZsVariable1());
			txtZsVariable1.setDisabled(true);
			txtZsVariable2.setValue(selectedTecnologiaTratamientoAgua.getZsVariable2());
			txtZsVariable2.setDisabled(true);
			// txtsubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcv());
			// txtsubtotalCostoOcv.setDisabled(true);

			// txtsubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvAdministracion());
			// txtsubtotalCostoOcvAdministracion.setDisabled(true);

			// txtsubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvImprevistos());
			// txtsubtotalCostoOcvImprevistos.setDisabled(true);

			// txtsubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvUtilidad());
			// txtsubtotalCostoOcvUtilidad.setDisabled(true);

			// txtsubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvIvaSobreUtilidad());
			// txtsubtotalCostoOcvIvaSobreUtilidad.setDisabled(true);

			// txtsubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAgua.getSubtotalCostoOcvIvaEquipos());
			// txtsubtotalCostoOcvIvaEquipos.setDisabled(true);

			// txttotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAgua.getTotalCostoOcvPrimerAnio());
			// txttotalCostoOcvPrimerAnio.setDisabled(true);

			// txttotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAgua.getTotalCostoOcvPrimerProyectado());
			// txttotalCostoOcvPrimerProyectado.setDisabled(true);

			// txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());
			// txtTecnologiaTratamientoAguaId.setDisabled(true);
			dataDetalle = null;
			dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(
					selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());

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
			if ((selectedTecnologiaTratamientoAgua == null) && (entity == null)) {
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
			entity = new TecnologiaTratamientoAgua();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";

			//
			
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
			entity.setCdeColiformesFecalesEfluenteUfc100ml(FacesUtils.checkDouble(txtCdeColiformesFecalesEfluenteUfc100ml));
			entity.setCdeDboEfluentemgl(FacesUtils.checkDouble(txtCdeDboEfluentemgl));
			entity.setCdeDqoEfluenteMgl(FacesUtils.checkDouble(txtCdeDqoEfluenteMgl));
			entity.setCdeHuevosDeHelmintosl(FacesUtils.checkDouble(txtCdeHuevosDeHelmintosl));
			entity.setCdeSstEfluenteMgl(FacesUtils.checkDouble(txtCdeSstEfluenteMgl));
			entity.setCkgColiformesFecalesEfluenteUfc100ml(FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml));
			entity.setCkgDboEfluenteKgd(FacesUtils.checkDouble(txtCkgDboEfluenteKgd));
			entity.setCkgDqoEfluenteKgd(FacesUtils.checkDouble(txtCkgDqoEfluenteKgd));
			entity.setCkgHuevosDeHelmintosdia(FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia));
			entity.setCkgSstEfluenteKgd(FacesUtils.checkDouble(txtCkgSstEfluenteKgd));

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

			entity.setDzmAlturam(FacesUtils.checkDouble(txtDzmAlturam));
			entity.setDzmAnchom(FacesUtils.checkDouble(txtDzmAnchom));
			entity.setDzmAreaM2(FacesUtils.checkDouble(txtDzmAreaM2));
			entity.setDzmCargaOrganicaKgDbom3(FacesUtils.checkDouble(txtDzmCargaOrganicaKgDbom3));
			entity.setDzmDiametrobm(FacesUtils.checkDouble(txtDzmDiametrobm));
			entity.setDzmLargom(FacesUtils.checkDouble(txtDzmLargom));
			entity.setDzmRelacionlb(FacesUtils.checkDouble(txtDzmRelacionlb));
			entity.setDzmTiempoDeRetencionTotalenLaathoras(FacesUtils.checkDouble(txtDzmTiempoDeRetencionTotalenLaathoras));
			entity.setDzmTiempoRetencionh(FacesUtils.checkDouble(txtDzmTiempoRetencionh));
			entity.setDzmVelocidadmh(FacesUtils.checkDouble(txtDzmVelocidadmh));
			entity.setDzmVolumenm3(FacesUtils.checkDouble(txtDzmVolumenm3));
			entity.setDzsAnchoSuperiorm(FacesUtils.checkDouble(txtDzsAnchoSuperiorm));
			entity.setDzsLargoTotalAsumidom(FacesUtils.checkDouble(txtDzsLargoTotalAsumidom));
			entity.setDzsLargoTotalConAnchoCalculadom3(FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3));
			entity.setDzsProfundidadZonaDeSedimentacionm(FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm));
			entity.setDzsRelacionlbArriba(FacesUtils.checkDouble(txtDzsRelacionlbArriba));
			entity.setDzsTalud(FacesUtils.checkDouble(txtDzsTalud));
			entity.setDzsTiempoDeRetencionhoras(FacesUtils.checkDouble(txtDzsTiempoDeRetencionhoras));
			entity.setDzsVolumenRequeridom3(FacesUtils.checkDouble(txtDzsVolumenRequeridom3));
			entity.setDzsVolumenTotalCalculadom3(FacesUtils.checkDouble(txtDzsVolumenTotalCalculadom3));
			entity.setDzsVolumenTotalConAnchoCalculadom3(FacesUtils.checkDouble(txtDzsVolumenTotalConAnchoCalculadom3));

			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setRmKt(FacesUtils.checkDouble(txtRmKt));
			entity.setRmRemocionColiformesFecalesporcen(FacesUtils.checkDouble(txtRmRemocionColiformesFecalesporcen));
			entity.setRmRemocionCqoporcen(FacesUtils.checkDouble(txtRmRemocionCqoporcen));
			entity.setRmRemocionDboporcen(FacesUtils.checkDouble(txtRmRemocionDboporcen));
			entity.setRmRemocionHuevosh(FacesUtils.checkDouble(txtRmRemocionHuevosh));
			entity.setRmRemocionSst(FacesUtils.checkDouble(txtRmRemocionSst));

			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			//

			entity.setCompania(compania);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setArVariable1(FacesUtils.checkDouble(txtArVariable1));
			entity.setArVariable10(FacesUtils.checkDouble(txtArVariable10));
			entity.setArVariable2(FacesUtils.checkDouble(txtArVariable2));
			entity.setArVariable3(FacesUtils.checkDouble(txtArVariable3));
			entity.setArVariable4(FacesUtils.checkDouble(txtArVariable4));
			entity.setArVariable5(FacesUtils.checkDouble(txtArVariable5));
			entity.setArVariable6(FacesUtils.checkDouble(txtArVariable6));
			entity.setArVariable7(FacesUtils.checkDouble(txtArVariable7));
			entity.setArVariable8(FacesUtils.checkDouble(txtArVariable8));
			entity.setArVariable9(FacesUtils.checkDouble(txtArVariable9));
			// entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDeVariable1(FacesUtils.checkDouble(txtDeVariable1));
			entity.setDeVariable10(FacesUtils.checkDouble(txtDeVariable10));
			entity.setDeVariable2(FacesUtils.checkDouble(txtDeVariable2));
			entity.setDeVariable3(FacesUtils.checkDouble(txtDeVariable3));
			entity.setDeVariable4(FacesUtils.checkDouble(txtDeVariable4));
			entity.setDeVariable5(FacesUtils.checkDouble(txtDeVariable5));
			entity.setDeVariable6(FacesUtils.checkDouble(txtDeVariable6));
			entity.setDeVariable7(FacesUtils.checkDouble(txtDeVariable7));
			entity.setDeVariable8(FacesUtils.checkDouble(txtDeVariable8));
			entity.setDeVariable9(FacesUtils.checkDouble(txtDeVariable9));
			entity.setEstado(estado);
			entity.setFechaCreacion(date);
			// entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTsrVariable1(FacesUtils.checkDouble(txtTsrVariable1));
			entity.setTsrVariable2(FacesUtils.checkDouble(txtTsrVariable2));
			entity.setTsrVariable3(FacesUtils.checkDouble(txtTsrVariable3));
			entity.setTsrVariable4(FacesUtils.checkDouble(txtTsrVariable4));
			// entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setVlteVariable1(FacesUtils.checkDouble(txtVlteVariable1));
			entity.setVlteVariable2(FacesUtils.checkDouble(txtVlteVariable2));
			entity.setVlteVariable3(FacesUtils.checkDouble(txtVlteVariable3));
			entity.setZaeVariable1(FacesUtils.checkDouble(txtZaeVariable1));
			entity.setZaldVariable1(FacesUtils.checkDouble(txtZaldVariable1));
			entity.setZaldVariable2(FacesUtils.checkDouble(txtZaldVariable2));
			entity.setZdVariable1(FacesUtils.checkDouble(txtZdVariable1));
			entity.setZdVariable2(FacesUtils.checkDouble(txtZdVariable2));
			entity.setZsVariable1(FacesUtils.checkDouble(txtZsVariable1));
			entity.setZsVariable2(FacesUtils.checkDouble(txtZsVariable2));
			entity.setSubtotalRecursos(FacesUtils.checkDouble(txtsubtotalRecursos));
			entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtsubtotalCostoOcv));
			entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos));
			entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad));
			entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad));
			entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos));
			entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio));
			entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txttotalCostoOcvPrimerProyectado));
			businessDelegator2View.saveTecnologiaTratamientoAgua(entity, dataDetalle);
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
						selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId);
			}

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			//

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
			entity.setCdeColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCdeColiformesFecalesEfluenteUfc100ml));
			entity.setCdeDboEfluentemgl(FacesUtils.checkDouble(txtCdeDboEfluentemgl));
			entity.setCdeDqoEfluenteMgl(FacesUtils.checkDouble(txtCdeDqoEfluenteMgl));
			entity.setCdeHuevosDeHelmintosl(FacesUtils.checkDouble(txtCdeHuevosDeHelmintosl));
			entity.setCdeSstEfluenteMgl(FacesUtils.checkDouble(txtCdeSstEfluenteMgl));
			entity.setCkgColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml));
			entity.setCkgDboEfluenteKgd(FacesUtils.checkDouble(txtCkgDboEfluenteKgd));
			entity.setCkgDqoEfluenteKgd(FacesUtils.checkDouble(txtCkgDqoEfluenteKgd));
			entity.setCkgHuevosDeHelmintosdia(FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia));
			entity.setCkgSstEfluenteKgd(FacesUtils.checkDouble(txtCkgSstEfluenteKgd));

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

			entity.setDzmAlturam(FacesUtils.checkDouble(txtDzmAlturam));
			entity.setDzmAnchom(FacesUtils.checkDouble(txtDzmAnchom));
			entity.setDzmAreaM2(FacesUtils.checkDouble(txtDzmAreaM2));
			entity.setDzmCargaOrganicaKgDbom3(FacesUtils.checkDouble(txtDzmCargaOrganicaKgDbom3));
			entity.setDzmDiametrobm(FacesUtils.checkDouble(txtDzmDiametrobm));
			entity.setDzmLargom(FacesUtils.checkDouble(txtDzmLargom));
			entity.setDzmRelacionlb(FacesUtils.checkDouble(txtDzmRelacionlb));
			entity.setDzmTiempoDeRetencionTotalenLaathoras(
					FacesUtils.checkDouble(txtDzmTiempoDeRetencionTotalenLaathoras));
			entity.setDzmTiempoRetencionh(FacesUtils.checkDouble(txtDzmTiempoRetencionh));
			entity.setDzmVelocidadmh(FacesUtils.checkDouble(txtDzmVelocidadmh));
			entity.setDzmVolumenm3(FacesUtils.checkDouble(txtDzmVolumenm3));
			entity.setDzsAnchoSuperiorm(FacesUtils.checkDouble(txtDzsAnchoSuperiorm));
			entity.setDzsLargoTotalAsumidom(FacesUtils.checkDouble(txtDzsLargoTotalAsumidom));
			entity.setDzsLargoTotalConAnchoCalculadom3(FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3));
			entity.setDzsProfundidadZonaDeSedimentacionm(FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm));
			entity.setDzsRelacionlbArriba(FacesUtils.checkDouble(txtDzsRelacionlbArriba));
			entity.setDzsTalud(FacesUtils.checkDouble(txtDzsTalud));
			entity.setDzsTiempoDeRetencionhoras(FacesUtils.checkDouble(txtDzsTiempoDeRetencionhoras));
			entity.setDzsVolumenRequeridom3(FacesUtils.checkDouble(txtDzsVolumenRequeridom3));
			entity.setDzsVolumenTotalCalculadom3(FacesUtils.checkDouble(txtDzsVolumenTotalCalculadom3));
			entity.setDzsVolumenTotalConAnchoCalculadom3(FacesUtils.checkDouble(txtDzsVolumenTotalConAnchoCalculadom3));

			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entity.setRmKt(FacesUtils.checkDouble(txtRmKt));
			entity.setRmRemocionColiformesFecalesporcen(FacesUtils.checkDouble(txtRmRemocionColiformesFecalesporcen));
			entity.setRmRemocionCqoporcen(FacesUtils.checkDouble(txtRmRemocionCqoporcen));
			entity.setRmRemocionDboporcen(FacesUtils.checkDouble(txtRmRemocionDboporcen));
			entity.setRmRemocionHuevosh(FacesUtils.checkDouble(txtRmRemocionHuevosh));
			entity.setRmRemocionSst(FacesUtils.checkDouble(txtRmRemocionSst));

			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			//

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setArVariable1(FacesUtils.checkDouble(txtArVariable1));
			entity.setArVariable10(FacesUtils.checkDouble(txtArVariable10));
			entity.setArVariable2(FacesUtils.checkDouble(txtArVariable2));
			entity.setArVariable3(FacesUtils.checkDouble(txtArVariable3));
			entity.setArVariable4(FacesUtils.checkDouble(txtArVariable4));
			entity.setArVariable5(FacesUtils.checkDouble(txtArVariable5));
			entity.setArVariable6(FacesUtils.checkDouble(txtArVariable6));
			entity.setArVariable7(FacesUtils.checkDouble(txtArVariable7));
			entity.setArVariable8(FacesUtils.checkDouble(txtArVariable8));
			entity.setArVariable9(FacesUtils.checkDouble(txtArVariable9));
			// entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDeVariable1(FacesUtils.checkDouble(txtDeVariable1));
			entity.setDeVariable10(FacesUtils.checkDouble(txtDeVariable10));
			entity.setDeVariable2(FacesUtils.checkDouble(txtDeVariable2));
			entity.setDeVariable3(FacesUtils.checkDouble(txtDeVariable3));
			entity.setDeVariable4(FacesUtils.checkDouble(txtDeVariable4));
			entity.setDeVariable5(FacesUtils.checkDouble(txtDeVariable5));
			entity.setDeVariable6(FacesUtils.checkDouble(txtDeVariable6));
			entity.setDeVariable7(FacesUtils.checkDouble(txtDeVariable7));
			entity.setDeVariable8(FacesUtils.checkDouble(txtDeVariable8));
			entity.setDeVariable9(FacesUtils.checkDouble(txtDeVariable9));
			entity.setEstado("A");
			// entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(date);
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entity.setTsrVariable1(FacesUtils.checkDouble(txtTsrVariable1));
			entity.setTsrVariable2(FacesUtils.checkDouble(txtTsrVariable2));
			entity.setTsrVariable3(FacesUtils.checkDouble(txtTsrVariable3));
			entity.setTsrVariable4(FacesUtils.checkDouble(txtTsrVariable4));
			// entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setVlteVariable1(FacesUtils.checkDouble(txtVlteVariable1));
			entity.setVlteVariable2(FacesUtils.checkDouble(txtVlteVariable2));
			entity.setVlteVariable3(FacesUtils.checkDouble(txtVlteVariable3));
			entity.setZaeVariable1(FacesUtils.checkDouble(txtZaeVariable1));
			entity.setZaldVariable1(FacesUtils.checkDouble(txtZaldVariable1));
			entity.setZaldVariable2(FacesUtils.checkDouble(txtZaldVariable2));
			entity.setZdVariable1(FacesUtils.checkDouble(txtZdVariable1));
			entity.setZdVariable2(FacesUtils.checkDouble(txtZdVariable2));
			entity.setZsVariable1(FacesUtils.checkDouble(txtZsVariable1));
			entity.setZsVariable2(FacesUtils.checkDouble(txtZsVariable2));
			// entity.setSubtotalRecursos(FacesUtils.checkDouble(txtsubtotalRecursos));
			// entity.setSubtotalCostoOcv(FacesUtils.checkDouble(txtsubtotalCostoOcv));
			// entity.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			// entity.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos));
			// entity.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad));
			// entity.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad));
			// entity.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos));
			// entity.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio));
			// entity.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txttotalCostoOcvPrimerProyectado));
			businessDelegator2View.updateTecnologiaTratamientoAgua(entity, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAgua = (TecnologiaTratamientoAguaDTO) (evt.getComponent().getAttributes()
					.get("selectedTecnologiaTratamientoAgua"));

			Long id = selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId().longValue();
			Object[] condicion = { "tecnologiaTratamientoAguaId", true, id, "=" };
			List<TecnologiaTratamientoAgua> lista = (id != null)
					? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAgua(condicion, null, null)
					: null;
			if (selectedTecnologiaTratamientoAgua != null && lista != null && lista.size() > 0) {

				Object[] condicionEliminarDetalle = { "tecnologiaTratamientoAgua.tecnologiaTratamientoAguaId", true, id,
						"=" };
				List<TecnologiaTratamientoAguaDetalle> listaDetalle = (id != null)
						? businessDelegator2View
								.findByCriteriaInTecnologiaTratamientoAguaDetalle(condicionEliminarDetalle, null, null)
						: null;
				if (listaDetalle != null && listaDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalle entidad : listaDetalle) {
						businessDelegator2View.deleteTecnologiaTratamientoAguaDetalle(entidad);
					}
				}
				if (listaDetalle == null || listaDetalle.isEmpty()) {
					Object[] condicionEliminarPpal = { "tecnologiaTratamientoAguaId", true, id, "=" };
					List<TecnologiaTratamientoAgua> listaPpal = (id != null)
							? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAgua(condicionEliminarPpal,
									null, null)
							: null;
					if (listaPpal != null && listaPpal.size() > 0) {
						TecnologiaTratamientoAgua entidadPpal = listaPpal.get(0);
						businessDelegator2View.deleteTecnologiaTratamientoAgua(entidadPpal);
					}

				}

				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
						"Proceso exitoso!", "El movimiento de incentivo fue eliminado exitosamente!!!"));

				action_ConsultarDatos();

			} else {
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
						"Upps!",
						"Para poder eliminar el movimiento de incentivos debe tener permisos de administrador "));

			}
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAgua(entity);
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
			selectedTecnologiaTratamientoAgua = (TecnologiaTratamientoAguaDTO) (evt.getComponent().getAttributes()
					.get("selectedTecnologiaTratamientoAgua"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAgua.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAgua(entity);
			data.remove(selectedTecnologiaTratamientoAgua);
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
			Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia, Double arVariable1,
			Double arVariable10, Double arVariable2, Double arVariable3, Double arVariable4, Double arVariable5,
			Double arVariable6, Double arVariable7, Double arVariable8, Double arVariable9, Double caudalMaximoDiario,
			Double caudalMaximoHorario, Double caudalMaximoMensual, Double ccddDbo5AfluenteKgdia,
			Double ccddDqoAfluenteKgdia, Double ccddSstAfluenteKgdia, Double ccddTaTemperaturaAmbienteoc,
			Double ccddTitemperaturaAfluenteoc, Double cdaColiformesFecalesUfc100ml, Double cdaDbomgl, Double cdaDqomlg,
			Double cdaEcoliUfc100Ml, Double cdaHuevosDeHelmintosHuevoslitro, Double cdaNitrogenoTotalmgl, Double cdaPh,
			Double cdaSstmgl, Double cdaSulfatosmgl, Double cdaTemperatura, Double cdeColiformesFecalesEfluenteUfc100ml,
			Double cdeDboEfluentemgl, Double cdeDqoEfluenteMgl, Double cdeHuevosDeHelmintosl, Double cdeSstEfluenteMgl,
			Double ckgColiformesFecalesEfluenteUfc100ml, Double ckgDboEfluenteKgd, Double ckgDqoEfluenteKgd,
			Double ckgHuevosDeHelmintosdia, Double ckgSstEfluenteKgd, Long compania, Double ddAniocenso,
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
			Double ddcNumeroDeUnidades, Double ddcSstMgl, Double deVariable1, Double deVariable10, Double deVariable2,
			Double deVariable3, Double deVariable4, Double deVariable5, Double deVariable6, Double deVariable7,
			Double deVariable8, Double deVariable9, Double dzmAlturam, Double dzmAnchom, Double dzmAreaM2,
			Double dzmCargaOrganicaKgDbom3, Double dzmDiametrobm, Double dzmLargom, Double dzmRelacionlb,
			Double dzmTiempoDeRetencionTotalenLaathoras, Double dzmTiempoRetencionh, Double dzmVelocidadmh,
			Double dzmVolumenm3, Double dzsAnchoSuperiorm, Double dzsLargoTotalAsumidom,
			Double dzsLargoTotalConAnchoCalculadom3, Double dzsProfundidadZonaDeSedimentacionm,
			Double dzsRelacionlbArriba, Double dzsTalud, Double dzsTiempoDeRetencionhoras, Double dzsVolumenRequeridom3,
			Double dzsVolumenTotalCalculadom3, Double dzsVolumenTotalConAnchoCalculadom3, String estado,
			Date fechaCreacion, Date fechaModificacion, Double fmd, Double fmdCalcu, Double fmh, Double fmhCalcu,
			Double fmm, Double fmmCalcu, Double rmKt, Double rmRemocionColiformesFecalesporcen,
			Double rmRemocionCqoporcen, Double rmRemocionDboporcen, Double rmRemocionHuevosh, Double rmRemocionSst,
			Double subtotalCostoOcv, Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Double tsrVariable1,
			Double tsrVariable2, Double tsrVariable3, Double tsrVariable4, Double usruAlturaTotalM,
			Double usruAlturaUtilM, Double usruDistanciaALinderosM, Double usruEspesorDeLosaM,
			Double usruEspesorDeMurosM, Double usruL1M, Double usruProfundidadDeExcavacionM, Long usuarioDigitacion,
			Double vlteVariable1, Double vlteVariable2, Double vlteVariable3, Double zaeVariable1, Double zaldVariable1,
			Double zaldVariable2, Double zdVariable1, Double zdVariable2, Double zsVariable1, Double zsVariable2)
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
			entity.setArVariable1(FacesUtils.checkDouble(arVariable1));
			entity.setArVariable10(FacesUtils.checkDouble(arVariable10));
			entity.setArVariable2(FacesUtils.checkDouble(arVariable2));
			entity.setArVariable3(FacesUtils.checkDouble(arVariable3));
			entity.setArVariable4(FacesUtils.checkDouble(arVariable4));
			entity.setArVariable5(FacesUtils.checkDouble(arVariable5));
			entity.setArVariable6(FacesUtils.checkDouble(arVariable6));
			entity.setArVariable7(FacesUtils.checkDouble(arVariable7));
			entity.setArVariable8(FacesUtils.checkDouble(arVariable8));
			entity.setArVariable9(FacesUtils.checkDouble(arVariable9));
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
			entity.setCdeColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(cdeColiformesFecalesEfluenteUfc100ml));
			entity.setCdeDboEfluentemgl(FacesUtils.checkDouble(cdeDboEfluentemgl));
			entity.setCdeDqoEfluenteMgl(FacesUtils.checkDouble(cdeDqoEfluenteMgl));
			entity.setCdeHuevosDeHelmintosl(FacesUtils.checkDouble(cdeHuevosDeHelmintosl));
			entity.setCdeSstEfluenteMgl(FacesUtils.checkDouble(cdeSstEfluenteMgl));
			entity.setCkgColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(ckgColiformesFecalesEfluenteUfc100ml));
			entity.setCkgDboEfluenteKgd(FacesUtils.checkDouble(ckgDboEfluenteKgd));
			entity.setCkgDqoEfluenteKgd(FacesUtils.checkDouble(ckgDqoEfluenteKgd));
			entity.setCkgHuevosDeHelmintosdia(FacesUtils.checkDouble(ckgHuevosDeHelmintosdia));
			entity.setCkgSstEfluenteKgd(FacesUtils.checkDouble(ckgSstEfluenteKgd));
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
			entity.setDeVariable1(FacesUtils.checkDouble(deVariable1));
			entity.setDeVariable10(FacesUtils.checkDouble(deVariable10));
			entity.setDeVariable2(FacesUtils.checkDouble(deVariable2));
			entity.setDeVariable3(FacesUtils.checkDouble(deVariable3));
			entity.setDeVariable4(FacesUtils.checkDouble(deVariable4));
			entity.setDeVariable5(FacesUtils.checkDouble(deVariable5));
			entity.setDeVariable6(FacesUtils.checkDouble(deVariable6));
			entity.setDeVariable7(FacesUtils.checkDouble(deVariable7));
			entity.setDeVariable8(FacesUtils.checkDouble(deVariable8));
			entity.setDeVariable9(FacesUtils.checkDouble(deVariable9));
			entity.setDzmAlturam(FacesUtils.checkDouble(dzmAlturam));
			entity.setDzmAnchom(FacesUtils.checkDouble(dzmAnchom));
			entity.setDzmAreaM2(FacesUtils.checkDouble(dzmAreaM2));
			entity.setDzmCargaOrganicaKgDbom3(FacesUtils.checkDouble(dzmCargaOrganicaKgDbom3));
			entity.setDzmDiametrobm(FacesUtils.checkDouble(dzmDiametrobm));
			entity.setDzmLargom(FacesUtils.checkDouble(dzmLargom));
			entity.setDzmRelacionlb(FacesUtils.checkDouble(dzmRelacionlb));
			entity.setDzmTiempoDeRetencionTotalenLaathoras(
					FacesUtils.checkDouble(dzmTiempoDeRetencionTotalenLaathoras));
			entity.setDzmTiempoRetencionh(FacesUtils.checkDouble(dzmTiempoRetencionh));
			entity.setDzmVelocidadmh(FacesUtils.checkDouble(dzmVelocidadmh));
			entity.setDzmVolumenm3(FacesUtils.checkDouble(dzmVolumenm3));
			entity.setDzsAnchoSuperiorm(FacesUtils.checkDouble(dzsAnchoSuperiorm));
			entity.setDzsLargoTotalAsumidom(FacesUtils.checkDouble(dzsLargoTotalAsumidom));
			entity.setDzsLargoTotalConAnchoCalculadom3(FacesUtils.checkDouble(dzsLargoTotalConAnchoCalculadom3));
			entity.setDzsProfundidadZonaDeSedimentacionm(FacesUtils.checkDouble(dzsProfundidadZonaDeSedimentacionm));
			entity.setDzsRelacionlbArriba(FacesUtils.checkDouble(dzsRelacionlbArriba));
			entity.setDzsTalud(FacesUtils.checkDouble(dzsTalud));
			entity.setDzsTiempoDeRetencionhoras(FacesUtils.checkDouble(dzsTiempoDeRetencionhoras));
			entity.setDzsVolumenRequeridom3(FacesUtils.checkDouble(dzsVolumenRequeridom3));
			entity.setDzsVolumenTotalCalculadom3(FacesUtils.checkDouble(dzsVolumenTotalCalculadom3));
			entity.setDzsVolumenTotalConAnchoCalculadom3(FacesUtils.checkDouble(dzsVolumenTotalConAnchoCalculadom3));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setFmd(FacesUtils.checkDouble(fmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(fmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(fmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(fmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(fmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(fmmCalcu));
			entity.setRmKt(FacesUtils.checkDouble(rmKt));
			entity.setRmRemocionColiformesFecalesporcen(FacesUtils.checkDouble(rmRemocionColiformesFecalesporcen));
			entity.setRmRemocionCqoporcen(FacesUtils.checkDouble(rmRemocionCqoporcen));
			entity.setRmRemocionDboporcen(FacesUtils.checkDouble(rmRemocionDboporcen));
			entity.setRmRemocionHuevosh(FacesUtils.checkDouble(rmRemocionHuevosh));
			entity.setRmRemocionSst(FacesUtils.checkDouble(rmRemocionSst));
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
			entity.setTsrVariable1(FacesUtils.checkDouble(tsrVariable1));
			entity.setTsrVariable2(FacesUtils.checkDouble(tsrVariable2));
			entity.setTsrVariable3(FacesUtils.checkDouble(tsrVariable3));
			entity.setTsrVariable4(FacesUtils.checkDouble(tsrVariable4));
			entity.setUsruAlturaTotalM(FacesUtils.checkDouble(usruAlturaTotalM));
			entity.setUsruAlturaUtilM(FacesUtils.checkDouble(usruAlturaUtilM));
			entity.setUsruDistanciaALinderosM(FacesUtils.checkDouble(usruDistanciaALinderosM));
			entity.setUsruEspesorDeLosaM(FacesUtils.checkDouble(usruEspesorDeLosaM));
			entity.setUsruEspesorDeMurosM(FacesUtils.checkDouble(usruEspesorDeMurosM));
			entity.setUsruL1M(FacesUtils.checkDouble(usruL1M));
			entity.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(usruProfundidadDeExcavacionM));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			entity.setVlteVariable1(FacesUtils.checkDouble(vlteVariable1));
			entity.setVlteVariable2(FacesUtils.checkDouble(vlteVariable2));
			entity.setVlteVariable3(FacesUtils.checkDouble(vlteVariable3));
			entity.setZaeVariable1(FacesUtils.checkDouble(zaeVariable1));
			entity.setZaldVariable1(FacesUtils.checkDouble(zaldVariable1));
			entity.setZaldVariable2(FacesUtils.checkDouble(zaldVariable2));
			entity.setZdVariable1(FacesUtils.checkDouble(zdVariable1));
			entity.setZdVariable2(FacesUtils.checkDouble(zdVariable2));
			entity.setZsVariable1(FacesUtils.checkDouble(zsVariable1));
			entity.setZsVariable2(FacesUtils.checkDouble(zsVariable2));
			businessDelegator2View.updateTecnologiaTratamientoAgua(entity, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
	}
	
	//consultar datos tanque
	
	public void action_ConsultarDatos() throws Exception {

		String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

		if (tipoTecno == null) {
			tipoTecno = "tanque_septico";
		}

		if (tipoTecno != null) {

			long totalRegistros = 0;
			data = businessDelegator2View.getDataTratamientoAguaByFiltros(tipoTecno);

			if (data != null && data.size() > 0) {

				for (TecnologiaTratamientoAguaDTO data1 : data) {
					totalRegistros += 1;
				}
				txtTotalRegistros.setValue(totalRegistros);
			} else {
				txtTotalRegistros.setValue(totalRegistros);
			}

		}

	}
	
	
	
	//consultar datos laguna
	
	
	public void action_ConsultarDatosLaguna() throws Exception {

		String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

		if (tipoTecno == null) {
			tipoTecno = "Laguna_alta_t";
		}

		if (tipoTecno != null) {

			long totalRegistros = 0;
			data = businessDelegator2View.getDataTratamientoAguaByFiltros(tipoTecno);

			if (data != null && data.size() > 0) {

				for (TecnologiaTratamientoAguaDTO data1 : data) {
					totalRegistros += 1;
				}
				txtTotalRegistros.setValue(totalRegistros);
			} else {
				txtTotalRegistros.setValue(totalRegistros);
			}

		}

	}
	
	
	public void calcularValoresTecnologia() {
		// ingresadas por el usu
		Double poblacion = FacesUtils.checkDouble(txtDeVariable1);
		// ingresadas por el usu
		Double coedeRetorno = FacesUtils.checkDouble(txtDeVariable3);
		// ingresadas por el usu
		Double dotacion = FacesUtils.checkDouble(txtDeVariable2);
		// ingresadas por el usu
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDeVariable7);
		// ingresadas por el usu
		Double temperatura = FacesUtils.checkDouble(txtDeVariable5);
		// ingresadas por el usu
		Double relacionLargoAncho = FacesUtils.checkDouble(txtDeVariable6);
		// ingresadas por el usu
		Double PeriododeretirodelodosnDE = FacesUtils.checkDouble(txtDeVariable8);
		// ingresadas por el usu
		Double porcentajeevacuacionlodos = FacesUtils.checkDouble(txtDeVariable9);
		porcentajeevacuacionlodos = porcentajeevacuacionlodos / 100;
		// ingresadas por el usu
		Double porcentajeespumasrelacionnvolumenlodos = FacesUtils.checkDouble(txtDeVariable10);
		porcentajeespumasrelacionnvolumenlodos = porcentajeespumasrelacionnvolumenlodos / 100;

		// ingresadas por el usu
		Double factorrdependedelintervaloderetirodelodosrDE = FacesUtils.checkDouble(txtZaldVariable1);
		// ingresadas por el usu
		Double profundidadm = FacesUtils.checkDouble(txtArVariable1);

		Double tiemporequeridoparaladigestionndlodosdastdND = 0.0;
		Double tiempodigestionlodos = 0.0;
		Double volumendealmacenamientodelodosm3 = 0.0;

		Double volumendealmacenamientodeespumasm3vend = 0.0;
		Double volumendezonadesedimentacionm3vsnd = 0.0;
		Double volumendelazonadesedimentacionm3 = 0.0;

		Double volumentotalm3 = 0.0;
		Double anchototal = 0.0;
		Double areadeltanquesepticom2 = 0.0;
		Double volumendelprimercompartimientom3 = 0.0;
		Double largoTotallND = 0.0;
		Double volumendelsegundocompartimientom3 = 0.0;

		// No se usaron
		Double largodelprimercompartimientoL1ND = 0.0;
		Double areadelprimercompartimientoAr1ND = 0.0;
		Double areadelsegundocompartimientoAr1ND = 0.0;
		Double largodelsegundocompartimientoL1ND = 0.0;

		if (poblacion != null && dotacion != null && coedeRetorno != null) {
			// Caudal de diseño (l/s) (Poblacion [MULTIPLICA] Dotacion [MULTIPLICA]
			// Coeficente de retorno) [DIVIDE] 86400) [SUMA] Caudal de infiltracion
			Double caudalInfiltra = 3.5;
			txtDeVariable4.setValue(((poblacion * dotacion * coedeRetorno) / 86400) + caudalInfiltra);

		}

		if (poblacion != null && dotacion != null && numeroDeUnidad != null) {

			// Tiempo medio de retención hidráulico (días) st

			Double constante1 = 1.5;
			Double constante2 = 0.3;
			Double Resultado1 = constante1 - (constante2 * Math.log10((poblacion / numeroDeUnidad) * dotacion));

			if (Resultado1 < 0.2) {
				Resultado1 = 0.2;
			} else {
				Resultado1 = constante1 - (constante2 * Math.log10((poblacion / numeroDeUnidad) * dotacion));
			}

			txtZsVariable1.setValue(Resultado1);
			tiempodigestionlodos = FacesUtils.checkDouble(txtZsVariable1);
		}

		if (poblacion != null && dotacion != null && numeroDeUnidad != null && tiempodigestionlodos != null) {
			// Volumen de zona de sedimentación (m3)vs ND

			Double constante = 0.001;

			Double ResultadoVolumensedimentacion = constante * (poblacion / numeroDeUnidad) * dotacion
					* tiempodigestionlodos;
			txtZsVariable2.setValue(ResultadoVolumensedimentacion);

			volumendezonadesedimentacionm3vsnd = FacesUtils.checkDouble(txtZsVariable2);
		}

		if (temperatura != null) {
			// Tiempo requerido para la digestiónde lodos (días) td ND
			txtZdVariable1.setValue(30 * Math.pow(1.035, (35 - temperatura)));

			tiemporequeridoparaladigestionndlodosdastdND = FacesUtils.checkDouble(txtZdVariable1);

		}

		if (poblacion != null && tiemporequeridoparaladigestionndlodosdastdND != null && numeroDeUnidad != null) {
			// Volumen de la zona de sedimentación(m3) Vd ND

			txtZdVariable2.setValue(
					(0.5 * 0.001 * poblacion * tiemporequeridoparaladigestionndlodosdastdND) / numeroDeUnidad);

			volumendelazonadesedimentacionm3 = FacesUtils.checkDouble(txtZdVariable2);
		}

		if (poblacion != null && numeroDeUnidad != null && PeriododeretirodelodosnDE != null
				&& porcentajeevacuacionlodos != null && factorrdependedelintervaloderetirodelodosrDE != null) {

			// Volumen de almacenamiento de lodos(m3)
			volumendealmacenamientodelodosm3 = (factorrdependedelintervaloderetirodelodosrDE * poblacion
					* PeriododeretirodelodosnDE * porcentajeevacuacionlodos) / numeroDeUnidad;

			txtZaldVariable2.setValue(volumendealmacenamientodelodosm3);

		}

		if (porcentajeespumasrelacionnvolumenlodos != null && volumendealmacenamientodelodosm3 != null) {
			// Volumen de almacenamiento de espumas (m3)

			txtZaeVariable1.setValue(volumendealmacenamientodelodosm3 * porcentajeespumasrelacionnvolumenlodos);
			volumendealmacenamientodeespumasm3vend = FacesUtils.checkDouble(txtZaeVariable1);
		}

		if (porcentajeespumasrelacionnvolumenlodos != null && volumendelazonadesedimentacionm3 != null) {
			// Volumen Total (m3) Vt ND
			txtVlteVariable1.setValue(volumendealmacenamientodeespumasm3vend + volumendezonadesedimentacionm3vsnd
					+ volumendealmacenamientodelodosm3 + volumendelazonadesedimentacionm3);
			volumentotalm3 = FacesUtils.checkDouble(txtVlteVariable1);
		}
		if (volumentotalm3 != null) {

			// Volumen del primer compartimiento (m3)
			txtVlteVariable2.setValue(volumentotalm3 * 2 / 3);
			volumendelprimercompartimientom3 = FacesUtils.checkDouble(txtVlteVariable2);

		}
		if (volumentotalm3 != null) {

			// Volumen del segundo compartimiento (m3)
			txtVlteVariable3.setValue(volumentotalm3 * 1 / 3);
			volumendelsegundocompartimientom3 = FacesUtils.checkDouble(txtVlteVariable3);
		}
		if (volumentotalm3 != null && profundidadm != null) {
			// Area del tanque séptico (m2)

			txtArVariable2.setValue(volumentotalm3 / profundidadm);
			areadeltanquesepticom2 = FacesUtils.checkDouble(txtArVariable2);

		}
		if (areadeltanquesepticom2 != null && relacionLargoAncho != null) {
			// Ancho Total
			txtArVariable4.setValue(Math.sqrt(areadeltanquesepticom2 / relacionLargoAncho));
			anchototal = FacesUtils.checkDouble(txtArVariable4);
		}
		if (anchototal != null && relacionLargoAncho != null) {
			// Largo Total
			txtArVariable3.setValue(anchototal * relacionLargoAncho);
			largoTotallND = FacesUtils.checkDouble(txtArVariable3);

		}
		if (volumendelprimercompartimientom3 != null && profundidadm != null) {
			// Area del primer compartimiento

			txtArVariable5.setValue(volumendelprimercompartimientom3 / profundidadm);
			areadelprimercompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable5);
		}

		if (largoTotallND != null && relacionLargoAncho != null) {
			// Largo del primer compartimiento L1 ND

			txtArVariable6.setValue(largoTotallND * (relacionLargoAncho - 1) / relacionLargoAncho);
			largodelprimercompartimientoL1ND = FacesUtils.checkDouble(txtArVariable6);
		}
		if (anchototal != null) {
			// Ancho del primer compartimiento A1 ND
			txtArVariable7.setValue(anchototal);
			anchototal = FacesUtils.checkDouble(txtArVariable7);
		}
		if (volumendelsegundocompartimientom3 != null && profundidadm != null) {
			// Area del segundo compartimiento Ar2 ND

			txtArVariable8.setValue(volumendelsegundocompartimientom3 / profundidadm);
			areadelsegundocompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable8);
		}
		if (largoTotallND != null && relacionLargoAncho != null) {
			// Largo del segundo compartimiento L2 ND

			txtArVariable9.setValue((largoTotallND * 1) / relacionLargoAncho);
			largodelsegundocompartimientoL1ND = FacesUtils.checkDouble(txtArVariable9);
		}
		if (anchototal != null) {
			// Ancho del segundo compartimiento A1 ND
			txtArVariable10.setValue(anchototal);
		}
	}
	
	public void cargarRecursosLagunaAlta() throws Exception {
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		Double profundidadExca = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);
		Double l1M = FacesUtils.checkDouble(txtUsruL1M);
		Double profunZonaSedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		Double anchoZonaMezcla = FacesUtils.checkDouble(txtDzmAnchom);
		Double espesorDelosa = FacesUtils.checkDouble(txtUsruEspesorDeLosaM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtUsruEspesorDeMurosM);
		Double largoZonaMez = FacesUtils.checkDouble(txtDzmLargom);
		Double alturaTotal = FacesUtils.checkDouble(txtUsruAlturaTotalM);
		Double largoTotalAsumidoSedi = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		Double largoTotalConAnchoCalculado = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);
		Double distanciaLinderos = FacesUtils.checkDouble(txtUsruDistanciaALinderosM);
		
		//ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		
		// Guardan variables para las operaciones
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		
		listaRecursosTtagua = null;
		listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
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
				
				//Excavación en tierra a la profundidad requerida 
				if (data.getCodigo().equals("Tal1.01") && l1M != null && profundidadExca != null && profunZonaSedi != null && anchoSuperior != null && anchoZonaMezcla != null) {
					Double constante = 1.5;
					cantidad = constante * profundidadExca*(l1M*anchoZonaMezcla)+anchoSuperior*anchoZonaMezcla*profunZonaSedi;
					excavacionamaquinahastalaprofundidadrequerida = cantidad;
				}
				//Relleno con material seleccionado del sitio compactado al 90% PM
				if (data.getCodigo().equals("Tal1.02") && excavacionamaquinahastalaprofundidadrequerida != null) {

					Double constante1 = 0.5;
					
					cantidad = constante1 * excavacionamaquinahastalaprofundidadrequerida;
					rellenoconmaterialseleccionadodelsitiocompactadoal90PM = cantidad;
				}
				//Retiro de material sobrante en el sitio
				if (data.getCodigo().equals("Tal1.03") && excavacionamaquinahastalaprofundidadrequerida != null && rellenoconmaterialseleccionadodelsitiocompactadoal90PM != null) {
					
					cantidad = excavacionamaquinahastalaprofundidadrequerida - rellenoconmaterialseleccionadodelsitiocompactadoal90PM;
					
				}
				//Suministro y colocación de base en roca muerta compactada al 95% PM
				if (data.getCodigo().equals("Tal1.04") && l1M != null && anchoZonaMezcla != null) {
					
					cantidad = 0.25 * l1M* anchoZonaMezcla;
					
				}
				//Suministro y vaciado de concreto simple para solado 
				
				if (data.getCodigo().equals("Tal1.05") && l1M != null && anchoZonaMezcla != null) {
					
					cantidad = 0.5 * l1M* anchoZonaMezcla;
					
				}

				//Suministro y vaciado de concreto estructural 3000 Psi  losa de fondo 0.25 m //revisar
				
				if (data.getCodigo().equals("Tal1.06") && espesorDelosa != null && anchoZonaMezcla != null && largoZonaMez != null) {
					
					cantidad = espesorDelosa * l1M* largoZonaMez * anchoZonaMezcla ;
					SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					
				}

				// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
				if (data.getCodigo().equals("Tal1.07") && espesorDeMuros != null && anchoZonaMezcla != null && largoZonaMez != null && alturaTotal != null) {
					
					cantidad = (largoZonaMez * 2+anchoZonaMezcla*2+ espesorDeMuros * 4)*alturaTotal*espesorDeMuros; 
					suministroVaciadoconcretoestructural3000PsiMuros =cantidad;
				}

				//Suministro, corte, figuración y colocación de acero de refuerzo //revisar
				if (data.getCodigo().equals("Tal1.08") && SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null && suministroVaciadoconcretoestructural3000PsiMuros != null) {
					
					cantidad = 100*(SuministroVaciadoConcretoEstructural3000PsiLosaFondo+suministroVaciadoconcretoestructural3000PsiMuros); 
					
				}

				//Impermeabilización de estructuras con SIKAGUARD 63 o similar. 
				
				if (data.getCodigo().equals("Tal1.09") && largoZonaMez != null && anchoZonaMezcla != null && espesorDeMuros != null && espesorDelosa != null) {
					
					cantidad = (largoZonaMez * 2 + anchoZonaMezcla*2+ espesorDeMuros*4)*espesorDelosa; 
					
				}

				//Juntas de construcción

				if (data.getCodigo().equals("Tal1.10") && largoZonaMez != null && anchoZonaMezcla != null) {
					
					cantidad = 3*(largoZonaMez*2+anchoZonaMezcla*2); 
					
				}
				
				//Geomembrana impermeable //probar formula
				if (data.getCodigo().equals("Tal1.11") && largoTotalAsumidoSedi != null && anchoSuperior != null) {
					
					cantidad = 1.5*anchoSuperior*largoTotalAsumidoSedi; 
					
				}
			
				//Remate geomembrana sobre muros
				
				if (data.getCodigo().equals("Tal1.12") && anchoZonaMezcla != null && anchoSuperior != null) {
					
					cantidad = 1.2*anchoSuperior*largoTotalAsumidoSedi/3; 
					
				}

				//Mallas
				
				if (data.getCodigo().equals("Tal1.13") && profunZonaSedi != null && anchoZonaMezcla != null) {
					
					cantidad = 0.5*anchoZonaMezcla*profunZonaSedi; 
					
				}

				//Suministro y colocación de baranda HG, Diámetro  1½ "
				if (data.getCodigo().equals("Tal1.14") && largoZonaMez != null && anchoZonaMezcla != null) {
					
					cantidad = 2*largoZonaMez+anchoZonaMezcla; 
					
				}
			
				//Suministro en obra e instalación de escalera metálica para acceso

				
				if (data.getCodigo().equals("Tal1.15") && alturaTotal != null) {
					
					cantidad = alturaTotal; 
					
				}
				
				//OBRA SANITARIA
				
				//Tubería de alimentación 8" //revisar
				
				if (data.getCodigo().equals("Tal2.01") && anchoZonaMezcla != null && largoZonaMez != null) {
					
					cantidad = (anchoZonaMezcla/0.5)*largoZonaMez; 
					tuberiaAlimentacion8 = cantidad;
				}
				
				//Tubería de interconexión 10" aligerada
				
				if (data.getCodigo().equals("Tal2.02") && largoTotalConAnchoCalculado != null && largoZonaMez != null) {
					
					cantidad = 2*(largoTotalConAnchoCalculado+largoZonaMez); 
					tuberaInterConexion10Aligerada = cantidad;
				}
				
				//Suministro, transporte e instalación de la tubería de extracción y manejo de lodos
				
				if (data.getCodigo().equals("Tal2.03") && tuberiaAlimentacion8 != null && tuberaInterConexion10Aligerada != null) {
					
					cantidad = (tuberiaAlimentacion8+tuberaInterConexion10Aligerada); 
					
				}

				//Suministro, transporte e instalación de geomembrana captua de biogás
				if (data.getCodigo().equals("Tal2.04") && anchoZonaMezcla != null && largoZonaMez != null) {
					
					cantidad = anchoZonaMezcla*largoZonaMez; 
					
				}

				//Remate geomembrana sobre muros

				if (data.getCodigo().equals("Tal2.05") && anchoZonaMezcla != null && largoZonaMez != null) {
					
					cantidad = 2*1.1*anchoZonaMezcla+2*1.1*largoZonaMez; 
					
				}
				
				//EQUIPOS

				//SISTEMA DE BOMBEO INGRESO AGUA RESIDUAL - INCL CASETA
				
				if (data.getCodigo().equals("Tal3.01")) {
					
					cantidad = 1.0; 
					
				}
				
				//OBRA ARQUITECTONICA
				
				//Caseta de bombeo
				
				if (data.getCodigo().equals("Tal4.01")) {
				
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
				Casetadebombeo = cantidad;
				}

				//Bombas
				
				if (data.getCodigo().equals("Tal4.02") && Casetadebombeo != null) {
							
					cantidad = Casetadebombeo*3; 
					
				}

				//Unidad de operaciones
				
				if (data.getCodigo().equals("Tal4.03")) {
					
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
				
				if (data.getCodigo().equals("Tal4.04") && anchoSuperior != null && largoZonaMez != null && largoTotalConAnchoCalculado != null && distanciaLinderos != null) {
					
					cantidad = ((largoTotalConAnchoCalculado + largoZonaMez + distanciaLinderos*2)+(anchoSuperior+distanciaLinderos*2))*2;
				}
				
				//Empradización
				if (data.getCodigo().equals("Tal4.05") && anchoZonaMezcla != null && largoZonaMez != null && largoTotalConAnchoCalculado != null && distanciaLinderos != null) {
					
					cantidad = (anchoZonaMezcla+distanciaLinderos*2)*(largoZonaMez+largoTotalConAnchoCalculado+distanciaLinderos*2)-(largoTotalConAnchoCalculado+anchoZonaMezcla)*(anchoSuperior);
				}
				//Unidad operaciones
				
				if (data.getCodigo().equals("Tal4.06")) {
					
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
				
				if (data.getCodigo().equals("Tal5.01")) {
					
					cantidad = 0.10; 
				
				}
				
				cantidad = (double) Math.round((cantidad) * 1000) / 1000;
				dto.setCantidad(cantidad);
				Double valorTotal = valorUnitario * cantidad;
				valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
				dto.setValorTotal(valorTotal);
				dataDetalle.add(dto);

			}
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
				txtsubtotalRecursos.setValue(subTotalRecursos);
				txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
				subtotalCostoOcv = FacesUtils.checkDouble(txtsubtotalCostoOcv);
				txtsubtotalCostoOcvAdministracion.setValue(subtotalCostoOcv * 0.1);
				subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion);
				txtsubtotalCostoOcvImprevistos.setValue(subtotalCostoOcv * 0.07);
				subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos);
				txtsubtotalCostoOcvUtilidad.setValue(subtotalCostoOcv * 0.08);
				subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad);
				txtsubtotalCostoOcvIvaSobreUtilidad.setValue(subtotalCostoOcvUtilidad * 0.16);
				subtotalCostoOcvIvaSobreUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad);
				txtsubtotalCostoOcvIvaEquipos.setValue(0.0);
				subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos);
				txttotalCostoOcvPrimerAnio.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
						+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad + subtotalCostoOcvIvaSobreUtilidad
						+ subtotalCostoOcvIvaEquipos);
				totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio);
				txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
			}

		}

	}

	public void cargarRecursosLagunaAltaMantenimiento() throws Exception {
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		
		listaRecursosTtagua = null;
		listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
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
		
				//Costo equipo manejo de biogas
				if (data.getCodigo().equals("Tal3.01")) {
					
					//rrr = data.setValorUnitario(valorUnitario);
					
			
				}
			}
		}
	}	
	
	public void cargarRecursos() throws Exception {
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu
		Double poblacion = FacesUtils.checkDouble(txtDeVariable1);
		// ingresadas por el usu
		Double coedeRetorno = FacesUtils.checkDouble(txtDeVariable3);
		// ingresadas por el usu
		Double dotacion = FacesUtils.checkDouble(txtDeVariable2);
		// ingresadas por el usu
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDeVariable7);
		// ingresadas por el usu
		Double temperatura = FacesUtils.checkDouble(txtDeVariable5);
		// ingresadas por el usu
		Double relacionLargoAncho = FacesUtils.checkDouble(txtDeVariable6);
		// ingresadas por el usu
		Double PeriododeretirodelodosnDE = FacesUtils.checkDouble(txtDeVariable8);
		// ingresadas por el usu
		Double excavasion = FacesUtils.checkDouble(txtTsrVariable1);
		// ingresadas por el usu
		Double porcentajeevacuacionlodos = FacesUtils.checkDouble(txtDeVariable9);
		porcentajeevacuacionlodos = porcentajeevacuacionlodos / 100;
		// ingresadas por el usu
		Double porcentajeespumasrelacionnvolumenlodos = FacesUtils.checkDouble(txtDeVariable10);
		porcentajeespumasrelacionnvolumenlodos = porcentajeespumasrelacionnvolumenlodos / 100;
		// ingresadas por el usu
		Double factorrdependedelintervaloderetirodelodosrDE = FacesUtils.checkDouble(txtZaldVariable1);
		// ingresadas por el usu
		Double profundidadm = FacesUtils.checkDouble(txtArVariable1);
		// ingresadas por el usu
		Double espesor = FacesUtils.checkDouble(txtTsrVariable2);
		// ingresadas por el usu
		Double bordeLibre = FacesUtils.checkDouble(txtTsrVariable3);
		// ingresadas por el usu
		Double espesorLosa = FacesUtils.checkDouble(txtTsrVariable4);

		Double areadelprimercompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable5);
		Double areadelsegundocompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable8);
		Double largodelprimercompartimientoL1ND = FacesUtils.checkDouble(txtArVariable6);
		Double largodelsegundocompartimientoL1ND = FacesUtils.checkDouble(txtArVariable9);
		Double anchototal = FacesUtils.checkDouble(txtArVariable7);
		Double largoTotallND = FacesUtils.checkDouble(txtArVariable3);

		// Guardan variables para las operaciones
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroyvaciadodeconcretosimpleparasolado = 0.0;
		Double suministroyvaciadodeconcretoestructural3000Psi = 0.0;
		Double Suministrocortefiguracionycolocaciondeaceroderefuerzo = 0.0;
		Double impermeabilizaciondeestructurasconSIKAGUARD63osimilar = 0.0;
		Double juntasdecontruccion = 0.0;
		Double empradizacion = 0.0;

		listaRecursosTtagua = null;
		listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "tanque_septico");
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

				if (data.getCodigo().equals("Ts1.01") && numeroDeUnidad != null
						&& areadelprimercompartimientoAr1ND != null && areadelsegundocompartimientoAr1ND != null
						&& excavasion != null) {
					Double constante = 1.2;
					cantidad = (numeroDeUnidad * (areadelprimercompartimientoAr1ND + areadelsegundocompartimientoAr1ND))
							* excavasion * constante;
					excavacionamaquinahastalaprofundidadrequerida = cantidad;

				}
				if (data.getCodigo().equals("Ts1.02") && excavacionamaquinahastalaprofundidadrequerida != null) {

					Double constante1 = 0.2;
					Double constante2 = 1.1;
					cantidad = constante1 * excavacionamaquinahastalaprofundidadrequerida / constante2;
					rellenoconmaterialseleccionadodelsitiocompactadoal90PM = cantidad;
				}
				if (data.getCodigo().equals("Ts1.03") && excavacionamaquinahastalaprofundidadrequerida != null
						&& rellenoconmaterialseleccionadodelsitiocompactadoal90PM != null) {

					Double constante = 0.9;
					cantidad = (excavacionamaquinahastalaprofundidadrequerida - rellenoconmaterialseleccionadodelsitiocompactadoal90PM) / constante;

				}
				if (data.getCodigo().equals("Ts1.04") && excavacionamaquinahastalaprofundidadrequerida != null
						&& profundidadm != null) {

					Double constante = 0.2;
					cantidad = constante * (excavacionamaquinahastalaprofundidadrequerida / profundidadm);

				}
				if (data.getCodigo().equals("Ts1.05") && espesor != null && largodelprimercompartimientoL1ND != null
						&& largodelsegundocompartimientoL1ND != null && anchototal != null) {

					Double constante = 0.05;
					Double constante2 = 3.0;
					Double constante3 = 2.0;
					cantidad = constante * ((espesor * constante2 + largodelsegundocompartimientoL1ND
							+ largodelprimercompartimientoL1ND) + (espesor * constante3 + anchototal));
					suministroyvaciadodeconcretosimpleparasolado = cantidad;

				}
				if (data.getCodigo().equals("Ts1.06") && largoTotallND != null && bordeLibre != null
						&& espesorLosa != null && profundidadm != null && espesor != null
						&& largodelprimercompartimientoL1ND != null && largodelsegundocompartimientoL1ND != null
						&& anchototal != null) {

					Double constante1 = 2.0;
					Double constante2 = 3.0;

					cantidad = (profundidadm + bordeLibre)
							* (largodelprimercompartimientoL1ND + largodelsegundocompartimientoL1ND
									+ constante2 * espesor)
							* constante1 * espesor + (profundidadm + bordeLibre) * (constante2 * anchototal) * espesor
							+ espesorLosa * (anchototal + espesor * constante1)
									* (largoTotallND + constante2 * espesor);
					suministroyvaciadodeconcretoestructural3000Psi = cantidad;

				}
				if (data.getCodigo().equals("Ts1.07") && suministroyvaciadodeconcretoestructural3000Psi != null) {

					cantidad = 100 * suministroyvaciadodeconcretoestructural3000Psi;

				}
				if (data.getCodigo().equals("Ts1.08") && suministroyvaciadodeconcretoestructural3000Psi != null) {

					cantidad = 0.25 * suministroyvaciadodeconcretoestructural3000Psi;

				}
				if (data.getCodigo().equals("Ts1.09") && profundidadm != null && espesor != null && bordeLibre != null
						&& largodelprimercompartimientoL1ND != null && largodelsegundocompartimientoL1ND != null
						&& anchototal != null) {

					Double constante1 = 3.0;
					Double constante2 = 2.0;

					cantidad = (profundidadm + bordeLibre)
							* (largodelprimercompartimientoL1ND + largodelsegundocompartimientoL1ND
									+ constante1 * espesor)
							* constante2 + (profundidadm + bordeLibre) * (constante1 * anchototal);
					juntasdecontruccion = cantidad;

				}
				if (data.getCodigo().equals("Ts1.10")) {

					Double constante1 = 0.0;

					cantidad = (constante1);

				}

				if (data.getCodigo().equals("Ts1.11")) {

					Double constante1 = 1.0;

					cantidad = (constante1);

				}
				if (data.getCodigo().equals("Ts2.01")) {

					Double constante1 = 0.0;

					cantidad = (constante1);

				}
				if (data.getCodigo().equals("Ts2.02")) {

					Double constante1 = 1.0;

					cantidad = (constante1);

				}
				if (data.getCodigo().equals("Ts4.01")) {

					Double constante1 = 30.0;

					cantidad = (constante1);

				}
				if (data.getCodigo().equals("Ts4.02") && anchototal != null && largoTotallND != null) {

					Double constante1 = 5.0;
					Double constante2 = 4.0;
					Double constante3 = 0.5;

					cantidad = ((largoTotallND + constante1) * (anchototal + constante1));
					empradizacion = cantidad;
					cantidad = constante2 * Math.pow(cantidad, constante3);
				}
				if (data.getCodigo().equals("Ts4.03") && empradizacion != null) {

					cantidad = empradizacion;
				}
				if (data.getCodigo().equals("Ts5.01")) {

					cantidad = 1.0;
				}
				if (data.getCodigo().equals("Ts5.02")) {

					cantidad = 1.0;
				}
				if (data.getCodigo().equals("Ts5.03")) {

					cantidad = 1.0;
				}

				cantidad = (double) Math.round((cantidad) * 1000) / 1000;
				dto.setCantidad(cantidad);
				Double valorTotal = valorUnitario * cantidad;
				valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
				dto.setValorTotal(valorTotal);
				dataDetalle.add(dto);

			}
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
				txtsubtotalRecursos.setValue(subTotalRecursos);
				txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
				subtotalCostoOcv = FacesUtils.checkDouble(txtsubtotalCostoOcv);
				txtsubtotalCostoOcvAdministracion.setValue(subtotalCostoOcv * 0.1);
				subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion);
				txtsubtotalCostoOcvImprevistos.setValue(subtotalCostoOcv * 0.07);
				subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos);
				txtsubtotalCostoOcvUtilidad.setValue(subtotalCostoOcv * 0.08);
				subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad);
				txtsubtotalCostoOcvIvaSobreUtilidad.setValue(subtotalCostoOcvUtilidad * 0.16);
				subtotalCostoOcvIvaSobreUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad);
				txtsubtotalCostoOcvIvaEquipos.setValue(0.0);
				subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos);
				txttotalCostoOcvPrimerAnio.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
						+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad + subtotalCostoOcvIvaSobreUtilidad
						+ subtotalCostoOcvIvaEquipos);
				totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio);
				txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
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

					entity = businessDelegator2View.getTecnologiaTratamientoAgua(TecnoAgua);
					entityTecnologiaTratamientoAguaDetalle.setTecnologiaTratamientoAgua(entity);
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

	// login, ciudad, etc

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

	public List<RecursosTtaguaDTO> getRecursosTtagua() {
		return recursosTtagua;
	}

	public void setRecursosTtagua(List<RecursosTtaguaDTO> recursosTtagua) {
		this.recursosTtagua = recursosTtagua;
	}

	public InputText getTxtArVariable1() {
		return txtArVariable1;
	}

	public void setTxtArVariable1(InputText txtArVariable1) {
		this.txtArVariable1 = txtArVariable1;
	}

	public InputText getTxtArVariable10() {
		return txtArVariable10;
	}

	public void setTxtArVariable10(InputText txtArVariable10) {
		this.txtArVariable10 = txtArVariable10;
	}

	public InputText getTxtArVariable2() {
		return txtArVariable2;
	}

	public void setTxtArVariable2(InputText txtArVariable2) {
		this.txtArVariable2 = txtArVariable2;
	}

	public InputText getTxtArVariable3() {
		return txtArVariable3;
	}

	public void setTxtArVariable3(InputText txtArVariable3) {
		this.txtArVariable3 = txtArVariable3;
	}

	public InputText getTxtArVariable4() {
		return txtArVariable4;
	}

	public void setTxtArVariable4(InputText txtArVariable4) {
		this.txtArVariable4 = txtArVariable4;
	}

	public InputText getTxtArVariable5() {
		return txtArVariable5;
	}

	public void setTxtArVariable5(InputText txtArVariable5) {
		this.txtArVariable5 = txtArVariable5;
	}

	public InputText getTxtArVariable6() {
		return txtArVariable6;
	}

	public void setTxtArVariable6(InputText txtArVariable6) {
		this.txtArVariable6 = txtArVariable6;
	}

	public InputText getTxtArVariable7() {
		return txtArVariable7;
	}

	public void setTxtArVariable7(InputText txtArVariable7) {
		this.txtArVariable7 = txtArVariable7;
	}

	public InputText getTxtArVariable8() {
		return txtArVariable8;
	}

	public void setTxtArVariable8(InputText txtArVariable8) {
		this.txtArVariable8 = txtArVariable8;
	}

	public InputText getTxtArVariable9() {
		return txtArVariable9;
	}

	public void setTxtArVariable9(InputText txtArVariable9) {
		this.txtArVariable9 = txtArVariable9;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtDeVariable1() {
		return txtDeVariable1;
	}

	public void setTxtDeVariable1(InputText txtDeVariable1) {
		this.txtDeVariable1 = txtDeVariable1;
	}

	public InputText getTxtDeVariable10() {
		return txtDeVariable10;
	}

	public void setTxtDeVariable10(InputText txtDeVariable10) {
		this.txtDeVariable10 = txtDeVariable10;
	}

	public InputText getTxtDeVariable2() {
		return txtDeVariable2;
	}

	public void setTxtDeVariable2(InputText txtDeVariable2) {
		this.txtDeVariable2 = txtDeVariable2;
	}

	public InputText getTxtDeVariable3() {
		return txtDeVariable3;
	}

	public void setTxtDeVariable3(InputText txtDeVariable3) {
		this.txtDeVariable3 = txtDeVariable3;
	}

	public InputText getTxtDeVariable4() {
		return txtDeVariable4;
	}

	public void setTxtDeVariable4(InputText txtDeVariable4) {
		this.txtDeVariable4 = txtDeVariable4;
	}

	public InputText getTxtDeVariable5() {
		return txtDeVariable5;
	}

	public void setTxtDeVariable5(InputText txtDeVariable5) {
		this.txtDeVariable5 = txtDeVariable5;
	}

	public InputText getTxtDeVariable6() {
		return txtDeVariable6;
	}

	public void setTxtDeVariable6(InputText txtDeVariable6) {
		this.txtDeVariable6 = txtDeVariable6;
	}

	public InputText getTxtDeVariable7() {
		return txtDeVariable7;
	}

	public void setTxtDeVariable7(InputText txtDeVariable7) {
		this.txtDeVariable7 = txtDeVariable7;
	}

	public InputText getTxtDeVariable8() {
		return txtDeVariable8;
	}

	public void setTxtDeVariable8(InputText txtDeVariable8) {
		this.txtDeVariable8 = txtDeVariable8;
	}

	public InputText getTxtDeVariable9() {
		return txtDeVariable9;
	}

	public void setTxtDeVariable9(InputText txtDeVariable9) {
		this.txtDeVariable9 = txtDeVariable9;
	}

	public InputText getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(InputText txtEstado) {
		this.txtEstado = txtEstado;
	}

	public SelectOneMenu getTxtTipoTecnologia() {
		return txtTipoTecnologia;
	}

	public void setTxtTipoTecnologia(SelectOneMenu txtTipoTecnologia) {
		this.txtTipoTecnologia = txtTipoTecnologia;
	}

	public InputText getTxtTsrVariable1() {
		return txtTsrVariable1;
	}

	public void setTxtTsrVariable1(InputText txtTsrVariable1) {
		this.txtTsrVariable1 = txtTsrVariable1;
	}

	public InputText getTxtTsrVariable2() {
		return txtTsrVariable2;
	}

	public void setTxtTsrVariable2(InputText txtTsrVariable2) {
		this.txtTsrVariable2 = txtTsrVariable2;
	}

	public InputText getTxtTsrVariable3() {
		return txtTsrVariable3;
	}

	public void setTxtTsrVariable3(InputText txtTsrVariable3) {
		this.txtTsrVariable3 = txtTsrVariable3;
	}

	public InputText getTxtTsrVariable4() {
		return txtTsrVariable4;
	}

	public void setTxtTsrVariable4(InputText txtTsrVariable4) {
		this.txtTsrVariable4 = txtTsrVariable4;
	}

	public InputText getTxtUsuarioDigitacion() {
		return txtUsuarioDigitacion;
	}

	public void setTxtUsuarioDigitacion(InputText txtUsuarioDigitacion) {
		this.txtUsuarioDigitacion = txtUsuarioDigitacion;
	}

	public InputText getTxtVlteVariable1() {
		return txtVlteVariable1;
	}

	public void setTxtVlteVariable1(InputText txtVlteVariable1) {
		this.txtVlteVariable1 = txtVlteVariable1;
	}

	public InputText getTxtVlteVariable2() {
		return txtVlteVariable2;
	}

	public void setTxtVlteVariable2(InputText txtVlteVariable2) {
		this.txtVlteVariable2 = txtVlteVariable2;
	}

	public InputText getTxtVlteVariable3() {
		return txtVlteVariable3;
	}

	public void setTxtVlteVariable3(InputText txtVlteVariable3) {
		this.txtVlteVariable3 = txtVlteVariable3;
	}

	public InputText getTxtZaeVariable1() {
		return txtZaeVariable1;
	}

	public void setTxtZaeVariable1(InputText txtZaeVariable1) {
		this.txtZaeVariable1 = txtZaeVariable1;
	}

	public InputText getTxtZaldVariable1() {
		return txtZaldVariable1;
	}

	public void setTxtZaldVariable1(InputText txtZaldVariable1) {
		this.txtZaldVariable1 = txtZaldVariable1;
	}

	public InputText getTxtZaldVariable2() {
		return txtZaldVariable2;
	}

	public void setTxtZaldVariable2(InputText txtZaldVariable2) {
		this.txtZaldVariable2 = txtZaldVariable2;
	}

	public InputText getTxtZdVariable1() {
		return txtZdVariable1;
	}

	public void setTxtZdVariable1(InputText txtZdVariable1) {
		this.txtZdVariable1 = txtZdVariable1;
	}

	public InputText getTxtZdVariable2() {
		return txtZdVariable2;
	}

	public void setTxtZdVariable2(InputText txtZdVariable2) {
		this.txtZdVariable2 = txtZdVariable2;
	}

	public InputText getTxtZsVariable1() {
		return txtZsVariable1;
	}

	public void setTxtZsVariable1(InputText txtZsVariable1) {
		this.txtZsVariable1 = txtZsVariable1;
	}

	public InputText getTxtZsVariable2() {
		return txtZsVariable2;
	}

	public void setTxtZsVariable2(InputText txtZsVariable2) {
		this.txtZsVariable2 = txtZsVariable2;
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

	public List<TecnologiaTratamientoAguaDTO> getData() {
		return data;
	}

	public void setData(List<TecnologiaTratamientoAguaDTO> data) {
		this.data = data;
	}

	public TecnologiaTratamientoAguaDTO getSelectedTecnologiaTratamientoAgua() {
		return selectedTecnologiaTratamientoAgua;
	}

	public void setSelectedTecnologiaTratamientoAgua(TecnologiaTratamientoAguaDTO tecnologiaTratamientoAgua) {
		this.selectedTecnologiaTratamientoAgua = tecnologiaTratamientoAgua;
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
	
	public InputText getAlternativaStdId() {
		return alternativaStdId;
	}

	public void setAlternativaStdId(InputText alternativaStdId) {
		this.alternativaStdId = alternativaStdId;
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

	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetalle() {
		return dataDetalle;
	}

	public void setDataDetalle(List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) {
		this.dataDetalle = dataDetalle;
	}

	public InputNumber getTxtsubtotalCostoOcv() {
		return txtsubtotalCostoOcv;
	}

	public void setTxtsubtotalCostoOcv(InputNumber txtsubtotalCostoOcv) {
		this.txtsubtotalCostoOcv = txtsubtotalCostoOcv;
	}

	public InputNumber getTxtsubtotalCostoOcvAdministracion() {
		return txtsubtotalCostoOcvAdministracion;
	}

	public void setTxtsubtotalCostoOcvAdministracion(InputNumber txtsubtotalCostoOcvAdministracion) {
		this.txtsubtotalCostoOcvAdministracion = txtsubtotalCostoOcvAdministracion;
	}

	public InputNumber getTxtsubtotalCostoOcvImprevistos() {
		return txtsubtotalCostoOcvImprevistos;
	}

	public void setTxtsubtotalCostoOcvImprevistos(InputNumber txtsubtotalCostoOcvImprevistos) {
		this.txtsubtotalCostoOcvImprevistos = txtsubtotalCostoOcvImprevistos;
	}

	public InputNumber getTxtsubtotalCostoOcvUtilidad() {
		return txtsubtotalCostoOcvUtilidad;
	}

	public void setTxtsubtotalCostoOcvUtilidad(InputNumber txtsubtotalCostoOcvUtilidad) {
		this.txtsubtotalCostoOcvUtilidad = txtsubtotalCostoOcvUtilidad;
	}

	public InputNumber getTxtsubtotalCostoOcvIvaSobreUtilidad() {
		return txtsubtotalCostoOcvIvaSobreUtilidad;
	}

	public void setTxtsubtotalCostoOcvIvaSobreUtilidad(InputNumber txtsubtotalCostoOcvIvaSobreUtilidad) {
		this.txtsubtotalCostoOcvIvaSobreUtilidad = txtsubtotalCostoOcvIvaSobreUtilidad;
	}

	public InputNumber getTxtsubtotalCostoOcvIvaEquipos() {
		return txtsubtotalCostoOcvIvaEquipos;
	}

	public void setTxtsubtotalCostoOcvIvaEquipos(InputNumber txtsubtotalCostoOcvIvaEquipos) {
		this.txtsubtotalCostoOcvIvaEquipos = txtsubtotalCostoOcvIvaEquipos;
	}

	public InputNumber getTxttotalCostoOcvPrimerAnio() {
		return txttotalCostoOcvPrimerAnio;
	}

	public void setTxttotalCostoOcvPrimerAnio(InputNumber txttotalCostoOcvPrimerAnio) {
		this.txttotalCostoOcvPrimerAnio = txttotalCostoOcvPrimerAnio;
	}

	public InputNumber getTxttotalCostoOcvPrimerProyectado() {
		return txttotalCostoOcvPrimerProyectado;
	}

	public void setTxttotalCostoOcvPrimerProyectado(InputNumber txttotalCostoOcvPrimerProyectado) {
		this.txttotalCostoOcvPrimerProyectado = txttotalCostoOcvPrimerProyectado;
	}

	public TecnologiaTratamientoAguaDetalleDTO getSelectTecDetalle() {
		return selectTecDetalle;
	}

	public void setSelectTecDetalle(TecnologiaTratamientoAguaDetalleDTO selectTecDetalle) {
		this.selectTecDetalle = selectTecDetalle;
	}

	public InputNumber getTxtsubtotalRecursos() {
		return txtsubtotalRecursos;
	}

	public void setTxtsubtotalRecursos(InputNumber txtsubtotalRecursos) {
		this.txtsubtotalRecursos = txtsubtotalRecursos;
	}

	public List<ListaRecursosTtaguaDTO> getListaRecursosTtagua() {
		return listaRecursosTtagua;
	}

	public void setListaRecursosTtagua(List<ListaRecursosTtaguaDTO> listaRecursosTtagua) {
		this.listaRecursosTtagua = listaRecursosTtagua;
	}

	//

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

	public InputText getTxtCdeColiformesFecalesEfluenteUfc100ml() {
		return txtCdeColiformesFecalesEfluenteUfc100ml;
	}

	public void setTxtCdeColiformesFecalesEfluenteUfc100ml(InputText txtCdeColiformesFecalesEfluenteUfc100ml) {
		this.txtCdeColiformesFecalesEfluenteUfc100ml = txtCdeColiformesFecalesEfluenteUfc100ml;
	}

	public InputText getTxtCdeDboEfluentemgl() {
		return txtCdeDboEfluentemgl;
	}

	public void setTxtCdeDboEfluentemgl(InputText txtCdeDboEfluentemgl) {
		this.txtCdeDboEfluentemgl = txtCdeDboEfluentemgl;
	}

	public InputText getTxtCdeDqoEfluenteMgl() {
		return txtCdeDqoEfluenteMgl;
	}

	public void setTxtCdeDqoEfluenteMgl(InputText txtCdeDqoEfluenteMgl) {
		this.txtCdeDqoEfluenteMgl = txtCdeDqoEfluenteMgl;
	}

	public InputText getTxtCdeHuevosDeHelmintosl() {
		return txtCdeHuevosDeHelmintosl;
	}

	public void setTxtCdeHuevosDeHelmintosl(InputText txtCdeHuevosDeHelmintosl) {
		this.txtCdeHuevosDeHelmintosl = txtCdeHuevosDeHelmintosl;
	}

	public InputText getTxtCdeSstEfluenteMgl() {
		return txtCdeSstEfluenteMgl;
	}

	public void setTxtCdeSstEfluenteMgl(InputText txtCdeSstEfluenteMgl) {
		this.txtCdeSstEfluenteMgl = txtCdeSstEfluenteMgl;
	}

	public InputText getTxtCkgColiformesFecalesEfluenteUfc100ml() {
		return txtCkgColiformesFecalesEfluenteUfc100ml;
	}

	public void setTxtCkgColiformesFecalesEfluenteUfc100ml(InputText txtCkgColiformesFecalesEfluenteUfc100ml) {
		this.txtCkgColiformesFecalesEfluenteUfc100ml = txtCkgColiformesFecalesEfluenteUfc100ml;
	}

	public InputText getTxtCkgDboEfluenteKgd() {
		return txtCkgDboEfluenteKgd;
	}

	public void setTxtCkgDboEfluenteKgd(InputText txtCkgDboEfluenteKgd) {
		this.txtCkgDboEfluenteKgd = txtCkgDboEfluenteKgd;
	}

	public InputText getTxtCkgDqoEfluenteKgd() {
		return txtCkgDqoEfluenteKgd;
	}

	public void setTxtCkgDqoEfluenteKgd(InputText txtCkgDqoEfluenteKgd) {
		this.txtCkgDqoEfluenteKgd = txtCkgDqoEfluenteKgd;
	}

	public InputText getTxtCkgHuevosDeHelmintosdia() {
		return txtCkgHuevosDeHelmintosdia;
	}

	public void setTxtCkgHuevosDeHelmintosdia(InputText txtCkgHuevosDeHelmintosdia) {
		this.txtCkgHuevosDeHelmintosdia = txtCkgHuevosDeHelmintosdia;
	}

	public InputText getTxtCkgSstEfluenteKgd() {
		return txtCkgSstEfluenteKgd;
	}

	public void setTxtCkgSstEfluenteKgd(InputText txtCkgSstEfluenteKgd) {
		this.txtCkgSstEfluenteKgd = txtCkgSstEfluenteKgd;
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
	

	public Double getRrr() {
		return rrr;
	}

	public void setRrr(Double rrr) {
		this.rrr = rrr;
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

	public InputText getTxtDzmAlturam() {
		return txtDzmAlturam;
	}

	public void setTxtDzmAlturam(InputText txtDzmAlturam) {
		this.txtDzmAlturam = txtDzmAlturam;
	}

	public InputText getTxtDzmAnchom() {
		return txtDzmAnchom;
	}

	public void setTxtDzmAnchom(InputText txtDzmAnchom) {
		this.txtDzmAnchom = txtDzmAnchom;
	}

	public InputText getTxtDzmAreaM2() {
		return txtDzmAreaM2;
	}

	public void setTxtDzmAreaM2(InputText txtDzmAreaM2) {
		this.txtDzmAreaM2 = txtDzmAreaM2;
	}

	public InputText getTxtDzmCargaOrganicaKgDbom3() {
		return txtDzmCargaOrganicaKgDbom3;
	}

	public void setTxtDzmCargaOrganicaKgDbom3(InputText txtDzmCargaOrganicaKgDbom3) {
		this.txtDzmCargaOrganicaKgDbom3 = txtDzmCargaOrganicaKgDbom3;
	}

	public InputText getTxtDzmDiametrobm() {
		return txtDzmDiametrobm;
	}

	public void setTxtDzmDiametrobm(InputText txtDzmDiametrobm) {
		this.txtDzmDiametrobm = txtDzmDiametrobm;
	}

	public InputText getTxtDzmLargom() {
		return txtDzmLargom;
	}

	public void setTxtDzmLargom(InputText txtDzmLargom) {
		this.txtDzmLargom = txtDzmLargom;
	}

	public InputText getTxtDzmRelacionlb() {
		return txtDzmRelacionlb;
	}

	public void setTxtDzmRelacionlb(InputText txtDzmRelacionlb) {
		this.txtDzmRelacionlb = txtDzmRelacionlb;
	}

	public InputText getTxtDzmTiempoDeRetencionTotalenLaathoras() {
		return txtDzmTiempoDeRetencionTotalenLaathoras;
	}

	public void setTxtDzmTiempoDeRetencionTotalenLaathoras(InputText txtDzmTiempoDeRetencionTotalenLaathoras) {
		this.txtDzmTiempoDeRetencionTotalenLaathoras = txtDzmTiempoDeRetencionTotalenLaathoras;
	}

	public InputText getTxtDzmTiempoRetencionh() {
		return txtDzmTiempoRetencionh;
	}

	public void setTxtDzmTiempoRetencionh(InputText txtDzmTiempoRetencionh) {
		this.txtDzmTiempoRetencionh = txtDzmTiempoRetencionh;
	}

	public InputText getTxtDzmVelocidadmh() {
		return txtDzmVelocidadmh;
	}

	public void setTxtDzmVelocidadmh(InputText txtDzmVelocidadmh) {
		this.txtDzmVelocidadmh = txtDzmVelocidadmh;
	}

	public InputText getTxtDzmVolumenm3() {
		return txtDzmVolumenm3;
	}

	public void setTxtDzmVolumenm3(InputText txtDzmVolumenm3) {
		this.txtDzmVolumenm3 = txtDzmVolumenm3;
	}

	public InputText getTxtDzsAnchoSuperiorm() {
		return txtDzsAnchoSuperiorm;
	}

	public void setTxtDzsAnchoSuperiorm(InputText txtDzsAnchoSuperiorm) {
		this.txtDzsAnchoSuperiorm = txtDzsAnchoSuperiorm;
	}

	public InputText getTxtDzsLargoTotalAsumidom() {
		return txtDzsLargoTotalAsumidom;
	}

	public void setTxtDzsLargoTotalAsumidom(InputText txtDzsLargoTotalAsumidom) {
		this.txtDzsLargoTotalAsumidom = txtDzsLargoTotalAsumidom;
	}

	public InputText getTxtDzsLargoTotalConAnchoCalculadom3() {
		return txtDzsLargoTotalConAnchoCalculadom3;
	}

	public void setTxtDzsLargoTotalConAnchoCalculadom3(InputText txtDzsLargoTotalConAnchoCalculadom3) {
		this.txtDzsLargoTotalConAnchoCalculadom3 = txtDzsLargoTotalConAnchoCalculadom3;
	}

	public InputText getTxtDzsProfundidadZonaDeSedimentacionm() {
		return txtDzsProfundidadZonaDeSedimentacionm;
	}

	public void setTxtDzsProfundidadZonaDeSedimentacionm(InputText txtDzsProfundidadZonaDeSedimentacionm) {
		this.txtDzsProfundidadZonaDeSedimentacionm = txtDzsProfundidadZonaDeSedimentacionm;
	}

	public InputText getTxtDzsRelacionlbArriba() {
		return txtDzsRelacionlbArriba;
	}

	public void setTxtDzsRelacionlbArriba(InputText txtDzsRelacionlbArriba) {
		this.txtDzsRelacionlbArriba = txtDzsRelacionlbArriba;
	}

	public InputText getTxtDzsTalud() {
		return txtDzsTalud;
	}

	public void setTxtDzsTalud(InputText txtDzsTalud) {
		this.txtDzsTalud = txtDzsTalud;
	}

	public InputText getTxtDzsTiempoDeRetencionhoras() {
		return txtDzsTiempoDeRetencionhoras;
	}

	public void setTxtDzsTiempoDeRetencionhoras(InputText txtDzsTiempoDeRetencionhoras) {
		this.txtDzsTiempoDeRetencionhoras = txtDzsTiempoDeRetencionhoras;
	}

	public InputText getTxtDzsVolumenRequeridom3() {
		return txtDzsVolumenRequeridom3;
	}

	public void setTxtDzsVolumenRequeridom3(InputText txtDzsVolumenRequeridom3) {
		this.txtDzsVolumenRequeridom3 = txtDzsVolumenRequeridom3;
	}

	public InputText getTxtDzsVolumenTotalCalculadom3() {
		return txtDzsVolumenTotalCalculadom3;
	}

	public void setTxtDzsVolumenTotalCalculadom3(InputText txtDzsVolumenTotalCalculadom3) {
		this.txtDzsVolumenTotalCalculadom3 = txtDzsVolumenTotalCalculadom3;
	}

	public InputText getTxtDzsVolumenTotalConAnchoCalculadom3() {
		return txtDzsVolumenTotalConAnchoCalculadom3;
	}

	public void setTxtDzsVolumenTotalConAnchoCalculadom3(InputText txtDzsVolumenTotalConAnchoCalculadom3) {
		this.txtDzsVolumenTotalConAnchoCalculadom3 = txtDzsVolumenTotalConAnchoCalculadom3;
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

	public InputText getTxtRmKt() {
		return txtRmKt;
	}

	public void setTxtRmKt(InputText txtRmKt) {
		this.txtRmKt = txtRmKt;
	}

	public InputText getTxtRmRemocionColiformesFecalesporcen() {
		return txtRmRemocionColiformesFecalesporcen;
	}

	public void setTxtRmRemocionColiformesFecalesporcen(InputText txtRmRemocionColiformesFecalesporcen) {
		this.txtRmRemocionColiformesFecalesporcen = txtRmRemocionColiformesFecalesporcen;
	}

	public InputText getTxtRmRemocionCqoporcen() {
		return txtRmRemocionCqoporcen;
	}

	public void setTxtRmRemocionCqoporcen(InputText txtRmRemocionCqoporcen) {
		this.txtRmRemocionCqoporcen = txtRmRemocionCqoporcen;
	}

	public InputText getTxtRmRemocionDboporcen() {
		return txtRmRemocionDboporcen;
	}

	public void setTxtRmRemocionDboporcen(InputText txtRmRemocionDboporcen) {
		this.txtRmRemocionDboporcen = txtRmRemocionDboporcen;
	}

	public InputText getTxtRmRemocionHuevosh() {
		return txtRmRemocionHuevosh;
	}

	public void setTxtRmRemocionHuevosh(InputText txtRmRemocionHuevosh) {
		this.txtRmRemocionHuevosh = txtRmRemocionHuevosh;
	}

	public InputText getTxtRmRemocionSst() {
		return txtRmRemocionSst;
	}

	public void setTxtRmRemocionSst(InputText txtRmRemocionSst) {
		this.txtRmRemocionSst = txtRmRemocionSst;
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

	//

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

	public void CalcularLagunaAlta() {

		// Ingresados o calculados en general
		Double caudalMaximoMensual = FacesUtils.checkDouble(txtCaudalMaximoMensual);
		Double unidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double dqoMgl = FacesUtils.checkDouble(txtCdaDqomlg);
		Double dboMgl = FacesUtils.checkDouble(txtCdaDbomgl);
		Double sstMgl = FacesUtils.checkDouble(txtCdaSstmgl);
		Double coliformesF = FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml);
		Double huevosHel = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro);
		Double cargaOrganicaKgDbo = FacesUtils.checkDouble(txtDzmCargaOrganicaKgDbom3); // MIRA
		Double velocidadMh = FacesUtils.checkDouble(txtDzmVelocidadmh);
		Double relacionB = FacesUtils.checkDouble(txtDzmRelacionlb);
		Double tiempoDRetencionTotalLAAT = FacesUtils.checkDouble(txtDzmTiempoDeRetencionTotalenLaathoras);
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double ProfundidadZsedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double relacionLBarriba = FacesUtils.checkDouble(txtDzsRelacionlbArriba);
		Double taTemperaturaAmbi = FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc);
		Double espesorMuros = FacesUtils.checkDouble(txtUsruEspesorDeMurosM);
		// Calculos
		Double caucalDeCadaReactor = 0.0;
		Double volumenM3 = 0.0;
		Double tiempoRetencionH = 0.0;
		Double areaM2 = 0.0;
		Double anchoM = 0.0;
		Double largoM = 0.0;
		Double alturaM = 0.0;
		Double diametroM = 0.0;
		Double tiempoRetencionHoras = 0.0;
		Double anchoSuperiorM = 0.0;
		Double volumenRequeridoM3 = 0.0;
		Double volumenTotalCalcuM3 = 0.0;
		Double largoTotalAsumido = 0.0;
		Double volumenTotalCalculadoM3 = 0.0;
		Double largoTotalConAnchoCal = 0.0;
		Double remociondqoporcen = 0.0;
		Double remociondboporcen = 0.0;
		Double remocionsstporcen = 0.0;
		Double remocionktporcen = 0.0;
		Double remocioncoliformesFporcen = 0.0;
		Double remocionHuevosHporcen = 0.0;
		Double dboEfluente = 0.0;
		Double dqoEfluente = 0.0;
		Double sstEfluente = 0.0;
		Double coliformesFeEfluente = 0.0;
		Double huevosHelmeEfluente = 0.0;
		Double ckdboEfluenteKg = 0.0;
		Double ckdqoEfluenteKg = 0.0;
		Double ckHUevitosHelEfluenteKg = 0.0;
		Double ckColiformesFEfluenteKg = 0.0;
		Double cksstEfluenteKg = 0.0;
		Double alturaTotalM = 0.0;
		// caudal de cada reactor
		if (caudalMaximoMensual != null && unidades != null) {
			caucalDeCadaReactor = caudalMaximoMensual / unidades;
		}

		// Volumen m3
		if (caucalDeCadaReactor != null && dqoMgl != null && cargaOrganicaKgDbo != null) {
			Double resultado = dqoMgl * 86400.0 * caudalMaximoMensual / (cargaOrganicaKgDbo * 1000000);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmVolumenm3.setValue(resultadoRedondeado);
			volumenM3 = FacesUtils.checkDouble(txtDzmVolumenm3);
		}
		// Tiempo de retencion h
		if (volumenM3 != null && caucalDeCadaReactor != null) {
			Double resultado = volumenM3 / (3.6 * caucalDeCadaReactor);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmTiempoRetencionh.setValue(resultadoRedondeado);
			tiempoRetencionH = FacesUtils.checkDouble(txtDzmTiempoRetencionh);
		}
		// Area(m2)
		if (velocidadMh != null && caucalDeCadaReactor != null) {
			Double resultado = caucalDeCadaReactor * 3.6 / velocidadMh;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmAreaM2.setValue(resultadoRedondeado);
			areaM2 = FacesUtils.checkDouble(txtDzmAreaM2);
		}
		// Ancho m
		if (areaM2 != null && relacionB != null) {
			Double resultado = Math.sqrt(areaM2 / relacionB);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmAnchom.setValue(resultadoRedondeado);
			anchoM = FacesUtils.checkDouble(txtDzmAnchom);
		}
		// Largo M
		if (anchoM != null && relacionB != null) {
			Double resultado = anchoM * relacionB;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmLargom.setValue(resultadoRedondeado);
			largoM = FacesUtils.checkDouble(txtDzmLargom);
		}
		// alturaM
		if (tiempoRetencionH != null && velocidadMh != null) {
			Double resultado = tiempoRetencionH * velocidadMh;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmAlturam.setValue(resultadoRedondeado);
			alturaM = FacesUtils.checkDouble(txtDzmAlturam);
		}
		// diametroBm
		if (areaM2 != null) {
			Double resultado = Math.pow((areaM2 * 4 / Math.PI), 0.5);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmDiametrobm.setValue(resultadoRedondeado);
			diametroM = FacesUtils.checkDouble(txtDzmDiametrobm);
		}
		// Dimencionamiento zona de sedimentacion

		// tiempo Retencion horas
		if (tiempoDRetencionTotalLAAT != null && tiempoRetencionH != null) {
			Double resultado = tiempoDRetencionTotalLAAT - tiempoRetencionH;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsTiempoDeRetencionhoras.setValue(resultadoRedondeado);
			tiempoRetencionHoras = FacesUtils.checkDouble(txtDzsTiempoDeRetencionhoras);
		}
		// Ancho superior m
		if (anchoM != null && talud != null && ProfundidadZsedi != null) {
			Double resultado = anchoM + 2 * talud * ProfundidadZsedi;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsAnchoSuperiorm.setValue(resultadoRedondeado);
			anchoSuperiorM = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		}
		// volumen requerido
		if (tiempoRetencionHoras != null && caucalDeCadaReactor != null) {
			Double resultado = tiempoRetencionHoras * caucalDeCadaReactor * 3.6;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsVolumenRequeridom3.setValue(resultadoRedondeado);
			volumenRequeridoM3 = FacesUtils.checkDouble(txtDzsVolumenRequeridom3);
		}
		// Volumen total con ancho calculado
		if (volumenRequeridoM3 != null) {
			Double resultado = 2 * volumenRequeridoM3;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsVolumenTotalConAnchoCalculadom3.setValue(resultadoRedondeado);
			volumenTotalCalcuM3 = FacesUtils.checkDouble(txtDzsVolumenTotalConAnchoCalculadom3);
		}
		// largo total asumido
		if (anchoSuperiorM != null && relacionLBarriba != null) {
			Double resultado = relacionLBarriba * anchoSuperiorM;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsLargoTotalAsumidom.setValue(resultadoRedondeado);
			largoTotalAsumido = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		}
		// Volumne total calculado
		if (anchoSuperiorM != null && largoTotalAsumido != null && talud != null && ProfundidadZsedi != null) {

			Double C79 = anchoSuperiorM;
			Double C82 = largoTotalAsumido;
			Double C86 = talud;
			Double C87 = ProfundidadZsedi;
			double resultado = (C86 / 3) * (C79 * C82 + (C79 - 2 * C86 * C87) * (C82 - 2 * C86 * C87)
					+ Math.pow((C79 * C82 * (C79 - 2 * C86 * C87) * (C82 - 2 * C86 * C87)), 0.5));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsVolumenTotalCalculadom3.setValue(resultadoRedondeado);
			volumenTotalCalculadoM3 = FacesUtils.checkDouble(txtDzsVolumenTotalCalculadom3);
		}
		// largo total con ancho calculado
		if (largoTotalAsumido != null) {
			Double resultado = largoTotalAsumido / 2;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsLargoTotalConAnchoCalculadom3.setValue(resultadoRedondeado);
			largoTotalConAnchoCal = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);
		}
		// Remociones

		// Remociones dqo
		if (tiempoRetencionHoras != null) {
			Double resultado = 1 - 0.68 * Math.pow(tiempoRetencionHoras, -0.35);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionCqoporcen.setValue(resultadoRedondeado);
			remociondqoporcen = FacesUtils.checkDouble(txtRmRemocionCqoporcen);
		}
		// remocion dbo
		if (tiempoRetencionHoras != null) {
			Double resultado = 1 - 0.7 * Math.pow(tiempoRetencionHoras, -0.5);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionDboporcen.setValue(resultadoRedondeado);
			remociondboporcen = FacesUtils.checkDouble(txtRmRemocionDboporcen);
		}
		// remocion sst
		if (tiempoRetencionHoras != null) {
			Double resultado = 1 - 0.68 * Math.pow(tiempoRetencionHoras, -0.65);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionSst.setValue(resultadoRedondeado);
			remocionsstporcen = FacesUtils.checkDouble(txtRmRemocionSst);
		}
		// kt
		if (taTemperaturaAmbi != null) {
			Double resultado = Math.pow(2.6 * 1.19, taTemperaturaAmbi - 20);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmKt.setValue(resultadoRedondeado);
			remocionktporcen = FacesUtils.checkDouble(txtRmKt);
		}
		// coliformes fecales
		if (remocionktporcen != null) {
			Double resultado = (1 - 1 / (1 + remocionktporcen * (tiempoDRetencionTotalLAAT / 24)));
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionColiformesFecalesporcen.setValue(resultadoRedondeado);
			remocioncoliformesFporcen = FacesUtils.checkDouble(txtRmRemocionColiformesFecalesporcen);
		}
		// remociones huevos h
		if (tiempoRetencionH != null) {
			Double resultado = 1 - 0.14 * Math.exp(-0.38 * tiempoRetencionH / 24);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionHuevosh.setValue(resultadoRedondeado);
			remocionHuevosHporcen = FacesUtils.checkDouble(txtRmRemocionHuevosh);
		}
		// caracteristicas del efluente
		// DBO efluente
		if (remociondboporcen != null && dboMgl != null) {
			Double resultado = (1 - remociondboporcen) * dboMgl;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCdeDboEfluentemgl.setValue(resultadoRedondeado);
			dboEfluente = FacesUtils.checkDouble(txtCdeDboEfluentemgl);
		}
		// dqo efluente
		if (remociondqoporcen != null && dqoMgl != null) {
			Double resultado = (1 - remociondqoporcen) * dqoMgl;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCdeDqoEfluenteMgl.setValue(resultadoRedondeado);
			dqoEfluente = FacesUtils.checkDouble(txtCdeDqoEfluenteMgl);
		}
		// sst efluente
		if (remocionsstporcen != null && sstMgl != null) {
			Double resultado = (1 - remocionsstporcen) * sstMgl;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCdeSstEfluenteMgl.setValue(resultadoRedondeado);
			sstEfluente = FacesUtils.checkDouble(txtCdeSstEfluenteMgl);
		}
		// coliformes feca //revisar
		if (remocioncoliformesFporcen != null && coliformesF != null) {
			Double resultado = coliformesF * (1 - remocioncoliformesFporcen);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCdeColiformesFecalesEfluenteUfc100ml.setValue(resultadoRedondeado);
			coliformesFeEfluente = FacesUtils.checkDouble(txtCdeColiformesFecalesEfluenteUfc100ml);
		}
		// huevos helmeticos
		if (huevosHel != null && remocionHuevosHporcen != null) {
			Double resultado = (1 - remocionHuevosHporcen) * huevosHel;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCdeHuevosDeHelmintosl.setValue(resultadoRedondeado);
			huevosHelmeEfluente = FacesUtils.checkDouble(txtCdeHuevosDeHelmintosl);
		}
		// cargas

		// dbo efluente kg/d
		if (dboEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000000.0;
			Double constante1 = 86400.0;
			Double resultado = dboEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgDboEfluenteKgd.setValue(resultadoRedondeado);
			ckdboEfluenteKg = FacesUtils.checkDouble(txtCkgDboEfluenteKgd);
		}
		// dqo efluente kg/d
		if (dqoEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000000.0;
			Double constante1 = 86400.0;
			Double resultado = dqoEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgDqoEfluenteKgd.setValue(resultadoRedondeado);
			ckdqoEfluenteKg = FacesUtils.checkDouble(txtCkgDqoEfluenteKgd);
		}
		// sst efluente kg/d
		if (sstEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000000.0;
			Double constante1 = 86400.0;
			Double resultado = sstEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgSstEfluenteKgd.setValue(resultadoRedondeado);
			cksstEfluenteKg = FacesUtils.checkDouble(txtCkgSstEfluenteKgd);
		}
		// coliformes F
		if (coliformesFeEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000000.0;
			Double constante1 = 86400.0;
			Double resultado = coliformesFeEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgColiformesFecalesEfluenteUfc100ml.setValue(resultadoRedondeado);
			ckColiformesFEfluenteKg = FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml);
		}
		// huevos helmeticos
		if (huevosHelmeEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000000.0;
			Double constante1 = 86400.0;
			Double resultado = huevosHelmeEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgHuevosDeHelmintosdia.setValue(resultadoRedondeado);
			ckHUevitosHelEfluenteKg = FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia);
		}
		// uasb rectangular

		// altura util
		if (alturaM != null) {
			txtUsruAlturaUtilM.setValue(alturaM);
		}
		// altura total
		if (alturaM != null) {
			txtUsruAlturaTotalM.setValue(alturaM + 1);
			alturaTotalM = FacesUtils.checkDouble(txtUsruAlturaTotalM);
		}
		// profundidad de excavacion
		if (alturaTotalM != null) {
			txtUsruProfundidadDeExcavacionM.setValue(alturaTotalM / 2);
		}
		// espesro muros
		if (espesorMuros != null && largoM != null) {
			txtUsruL1M.setValue(largoM + 2 * espesorMuros + 0.4);
		}
	}

}


