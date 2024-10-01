package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputnumber.InputNumber;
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
public class TecnologiaTratamientoAguaSediprimaView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediprimaView.class);
	
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	
	private int activeTapIndex = 0;

	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;
	
	private InputText alternativaStdId;
	private SelectOneMenu txtTipoTecnologiaFiltro;
	private InputText txtTotalRegistros;
	
	
	private Double calculoAreafinal;
	private InputText txtDistanciaLinderosParaArea;
	
	private InputText txtApccsediColiformesFecalesPercapitaUfchabdia;
	private InputText txtApccsediDbo5PercapitaKghabdia;
	private InputText txtApccsediDqoPercapitaKghabdia;
	private InputText txtApccsediEColiPercapitaUfchabdia;
	private InputText txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia;
	private InputText txtApccsediNitrogenoTotalPercapitaKghabdia;
	private InputText txtApccsediSstPercapitaKghabdia;
	private InputText txtApccsediSulfatosPercapitaKghabdia;
	// PARA ARRIBA SEDIMENTADOR
	private InputText txtApdcColiformesFecalesPercapitaUfchabdia;
	private InputText txtApdcDbo5PercapitaKghabdia;
	private InputText txtApdcDqoPercapitaKghabdia;
	private InputText txtApdcEcoliPercapitaUfchabdia;
	private InputText txtApdcHuevosHelmintosPercapitaHuevosl;
	private InputText txtApdcNitrogenoTotalPercapitaKghabdia;
	private InputText txtApdcSstPercapitaKghabdia;
	private InputText txtApdcSulfatosPercapitaKghabdia;
	// Arriba generales
	private InputText txtCalsediAlturaUtil;
	private InputText txtCalsediAreaUnidad;
	private InputText txtCalsediCaudalPorUnidad;
	private InputText txtCalsediRemdbo5;
	private InputText txtCalsediRemdqo;
	private InputText txtCalsediRemocionColiformesFecales;
	private InputText txtCalsediRemocionEcoli;
	private InputText txtCalsediRemocionHuevosDeHelmintos;
	private InputText txtCalsediRemocionNitrogenoTotal;
	private InputText txtCalsediRemsst;
	private InputText txtCalsediRemsulfatos;
	private SelectOneMenu txtCalsediSeccion;
	private InputText txtCalsediTiempoDeRetencion;
	private InputText txtCalsediVolumen;
	// arriba sedimen
	private InputText txtCcddDbo5AfluenteKgdia;
	private InputText txtCcddDqoAfluenteKgdia;
	private InputText txtCcddSstAfluenteKgdia;
	private InputText txtCcddTaTemperaturaAmbienteoc;
	private InputText txtCcddTitemperaturaAfluenteoc;
	private InputText txtCcdsediDbo5AfluenteKgdia;
	private InputText txtCcdsediDqoAfluenteKgdia;
	private InputText txtCcdsediSstAfluenteKgdia;
	private InputText txtCcdsediTaTemperaturaAmbienteOc;
	private InputText txtCcdsediTiTemperaturaAfluenteOc;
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
	// arriba general
	private InputText txtCdasediColiformesFecalesUfc100Ml;
	private InputText txtCdasediDboMgl;
	private InputText txtCdasediDqoMgl;
	private InputText txtCdasediEColiUfc100Ml;
	private InputText txtCdasediHuevosDeHelmintosHuevosLitro;
	private InputText txtCdasediNitrogenoTotalMgl;
	private InputText txtCdasediSstMgl;
	private InputText txtCdasediSulfatosMgl;
	private InputText txtCdasediTemperaturaGradosC;
	private InputText txtCheqsediCargaAplicadaParaCaudalMaximo;
	private InputText txtCheqsediCargaSobreVertederosParaCaudalMaximo;
	private InputText txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
	private InputText txtCompania;
	private InputText txtCrisediAlturaM;
	private InputText txtCrisediCargaSobreElVertederoM3mDia;
	private InputText txtCrisediCargaSuperficialAplicadaM3m2d;
	private InputText txtCrisediNumeroDeUnidades;
	private InputText txtCrisediTiempoDeRetencionMinimoHoras;
	// arriba sedi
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
	// arriba gene
	private InputText txtDscsediAlturaDeExcavacionM;
	private InputText txtDscsediAlturaTotalM;
	private InputText txtDscsediAlturaUtil;
	private InputText txtDscsediDiametroM;
	private InputText txtDscsediEspesorDeMurosM;
	private InputText txtDscsediEspesorLosaM;
	private InputText txtDscsediL1M;
	// arriba sedi
	private InputText txtEstado;
	private InputText txtRemosediColiformesFecalesUfc100Ml;
	private InputText txtRemosediDbo5EfluenteMgl;
	private InputText txtRemosediDqoEfluenteMgl;
	private InputText txtRemosediEColiUfc100Ml;
	private InputText txtRemosediHuevosDeHelmintosHuevosl;
	private InputText txtRemosediNitrogenoTotalMgl;
	private InputText txtRemosediSstEfluenteMgl;
	private InputText txtRemosediSulfatosEfluenteMgl;
	// generales y carga recurso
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
	private InputText txtUsuarioDigitacion;
	private InputText txtTecnologiaTratamientoAguaId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	// algo
	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputText txtCaudalMaximoDiario;
	private InputText txtCaudalMaximoHorario;
	private InputText txtCaudalMaximoMensual;

	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<TecnologiaTratamientoAguaSediprimaDTO> data;
	private TecnologiaTratamientoAguaSediprimaDTO selectedTecnologiaTratamientoAguaSediprima;
	private TecnologiaTratamientoAguaSediprima entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public TecnologiaTratamientoAguaSediprimaView() {
		super();
	}

	public void rowEventListener(RowEditEvent e) {
		try {
			TecnologiaTratamientoAguaSediprimaDTO tecnologiaTratamientoAguaSediprimaDTO = (TecnologiaTratamientoAguaSediprimaDTO) e
					.getObject();

			if (txtCaudalMaximoDiario == null) {
				txtCaudalMaximoDiario = new InputText();
			}

			txtCaudalMaximoDiario.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCaudalMaximoDiario());

			if (txtCaudalMaximoHorario == null) {
				txtCaudalMaximoHorario = new InputText();
			}

			txtCaudalMaximoHorario.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCaudalMaximoHorario());

			if (txtCaudalMaximoMensual == null) {
				txtCaudalMaximoMensual = new InputText();
			}

			txtCaudalMaximoMensual.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCaudalMaximoMensual());

			if (txtFmd == null) {
				txtFmd = new InputText();
			}

			txtFmd.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmd());

			if (txtFmdCalcu == null) {
				txtFmdCalcu = new InputText();
			}

			txtFmdCalcu.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmdCalcu());

			if (txtFmh == null) {
				txtFmh = new InputText();
			}

			txtFmh.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmh());

			if (txtFmhCalcu == null) {
				txtFmhCalcu = new InputText();
			}

			txtFmhCalcu.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmhCalcu());

			if (txtFmm == null) {
				txtFmm = new InputText();
			}

			txtFmm.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmm());

			if (txtFmmCalcu == null) {
				txtFmmCalcu = new InputText();
			}

			txtFmmCalcu.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFmmCalcu());

			if (txtApccsediColiformesFecalesPercapitaUfchabdia == null) {
				txtApccsediColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApccsediColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediColiformesFecalesPercapitaUfchabdia());

			if (txtApccsediDbo5PercapitaKghabdia == null) {
				txtApccsediDbo5PercapitaKghabdia = new InputText();
			}

			txtApccsediDbo5PercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediDbo5PercapitaKghabdia());

			if (txtApccsediDqoPercapitaKghabdia == null) {
				txtApccsediDqoPercapitaKghabdia = new InputText();
			}

			txtApccsediDqoPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediDqoPercapitaKghabdia());

			if (txtApccsediEColiPercapitaUfchabdia == null) {
				txtApccsediEColiPercapitaUfchabdia = new InputText();
			}

			txtApccsediEColiPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediEColiPercapitaUfchabdia());

			if (txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia == null) {
				txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia = new InputText();
			}

			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setValue(
					tecnologiaTratamientoAguaSediprimaDTO.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia());

			if (txtApccsediNitrogenoTotalPercapitaKghabdia == null) {
				txtApccsediNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApccsediNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediNitrogenoTotalPercapitaKghabdia());

			if (txtApccsediSstPercapitaKghabdia == null) {
				txtApccsediSstPercapitaKghabdia = new InputText();
			}

			txtApccsediSstPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediSstPercapitaKghabdia());

			if (txtApccsediSulfatosPercapitaKghabdia == null) {
				txtApccsediSulfatosPercapitaKghabdia = new InputText();
			}

			txtApccsediSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApccsediSulfatosPercapitaKghabdia());

			if (txtApdcColiformesFecalesPercapitaUfchabdia == null) {
				txtApdcColiformesFecalesPercapitaUfchabdia = new InputText();
			}

			txtApdcColiformesFecalesPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcColiformesFecalesPercapitaUfchabdia());

			if (txtApdcDbo5PercapitaKghabdia == null) {
				txtApdcDbo5PercapitaKghabdia = new InputText();
			}

			txtApdcDbo5PercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcDbo5PercapitaKghabdia());

			if (txtApdcDqoPercapitaKghabdia == null) {
				txtApdcDqoPercapitaKghabdia = new InputText();
			}

			txtApdcDqoPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcDqoPercapitaKghabdia());

			if (txtApdcEcoliPercapitaUfchabdia == null) {
				txtApdcEcoliPercapitaUfchabdia = new InputText();
			}

			txtApdcEcoliPercapitaUfchabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcEcoliPercapitaUfchabdia());

			if (txtApdcHuevosHelmintosPercapitaHuevosl == null) {
				txtApdcHuevosHelmintosPercapitaHuevosl = new InputText();
			}

			txtApdcHuevosHelmintosPercapitaHuevosl
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcHuevosHelmintosPercapitaHuevosl());

			if (txtApdcNitrogenoTotalPercapitaKghabdia == null) {
				txtApdcNitrogenoTotalPercapitaKghabdia = new InputText();
			}

			txtApdcNitrogenoTotalPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcNitrogenoTotalPercapitaKghabdia());

			if (txtApdcSstPercapitaKghabdia == null) {
				txtApdcSstPercapitaKghabdia = new InputText();
			}

			txtApdcSstPercapitaKghabdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcSstPercapitaKghabdia());

			if (txtApdcSulfatosPercapitaKghabdia == null) {
				txtApdcSulfatosPercapitaKghabdia = new InputText();
			}

			txtApdcSulfatosPercapitaKghabdia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getApdcSulfatosPercapitaKghabdia());

			if (txtCalsediAlturaUtil == null) {
				txtCalsediAlturaUtil = new InputText();
			}

			txtCalsediAlturaUtil.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediAlturaUtil());

			if (txtCalsediAreaUnidad == null) {
				txtCalsediAreaUnidad = new InputText();
			}

			txtCalsediAreaUnidad.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediAreaUnidad());

			if (txtCalsediCaudalPorUnidad == null) {
				txtCalsediCaudalPorUnidad = new InputText();
			}

			txtCalsediCaudalPorUnidad.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediCaudalPorUnidad());

			if (txtCalsediRemdbo5 == null) {
				txtCalsediRemdbo5 = new InputText();
			}

			txtCalsediRemdbo5.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemdbo5());

			if (txtCalsediRemdqo == null) {
				txtCalsediRemdqo = new InputText();
			}

			txtCalsediRemdqo.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemdqo());

			if (txtCalsediRemocionColiformesFecales == null) {
				txtCalsediRemocionColiformesFecales = new InputText();
			}

			txtCalsediRemocionColiformesFecales
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemocionColiformesFecales());

			if (txtCalsediRemocionEcoli == null) {
				txtCalsediRemocionEcoli = new InputText();
			}

			txtCalsediRemocionEcoli.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemocionEcoli());

			if (txtCalsediRemocionHuevosDeHelmintos == null) {
				txtCalsediRemocionHuevosDeHelmintos = new InputText();
			}

			txtCalsediRemocionHuevosDeHelmintos
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemocionHuevosDeHelmintos());

			if (txtCalsediRemocionNitrogenoTotal == null) {
				txtCalsediRemocionNitrogenoTotal = new InputText();
			}

			txtCalsediRemocionNitrogenoTotal
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemocionNitrogenoTotal());

			if (txtCalsediRemsst == null) {
				txtCalsediRemsst = new InputText();
			}

			txtCalsediRemsst.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemsst());

			if (txtCalsediRemsulfatos == null) {
				txtCalsediRemsulfatos = new InputText();
			}

			txtCalsediRemsulfatos.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediRemsulfatos());

			if (txtCalsediSeccion == null) {
				txtCalsediSeccion = new SelectOneMenu();
			}

			txtCalsediSeccion.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediSeccion());

			if (txtCalsediTiempoDeRetencion == null) {
				txtCalsediTiempoDeRetencion = new InputText();
			}

			txtCalsediTiempoDeRetencion.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediTiempoDeRetencion());

			if (txtCalsediVolumen == null) {
				txtCalsediVolumen = new InputText();
			}

			txtCalsediVolumen.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCalsediVolumen());

			if (txtCcddDbo5AfluenteKgdia == null) {
				txtCcddDbo5AfluenteKgdia = new InputText();
			}

			txtCcddDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcddDbo5AfluenteKgdia());

			if (txtCcddDqoAfluenteKgdia == null) {
				txtCcddDqoAfluenteKgdia = new InputText();
			}

			txtCcddDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcddDqoAfluenteKgdia());

			if (txtCcddSstAfluenteKgdia == null) {
				txtCcddSstAfluenteKgdia = new InputText();
			}

			txtCcddSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcddSstAfluenteKgdia());

			if (txtCcddTaTemperaturaAmbienteoc == null) {
				txtCcddTaTemperaturaAmbienteoc = new InputText();
			}

			txtCcddTaTemperaturaAmbienteoc
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcddTaTemperaturaAmbienteoc());

			if (txtCcddTitemperaturaAfluenteoc == null) {
				txtCcddTitemperaturaAfluenteoc = new InputText();
			}

			txtCcddTitemperaturaAfluenteoc
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcddTitemperaturaAfluenteoc());

			if (txtCcdsediDbo5AfluenteKgdia == null) {
				txtCcdsediDbo5AfluenteKgdia = new InputText();
			}

			txtCcdsediDbo5AfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcdsediDbo5AfluenteKgdia());

			if (txtCcdsediDqoAfluenteKgdia == null) {
				txtCcdsediDqoAfluenteKgdia = new InputText();
			}

			txtCcdsediDqoAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcdsediDqoAfluenteKgdia());

			if (txtCcdsediSstAfluenteKgdia == null) {
				txtCcdsediSstAfluenteKgdia = new InputText();
			}

			txtCcdsediSstAfluenteKgdia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcdsediSstAfluenteKgdia());

			if (txtCcdsediTaTemperaturaAmbienteOc == null) {
				txtCcdsediTaTemperaturaAmbienteOc = new InputText();
			}

			txtCcdsediTaTemperaturaAmbienteOc
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcdsediTaTemperaturaAmbienteOc());

			if (txtCcdsediTiTemperaturaAfluenteOc == null) {
				txtCcdsediTiTemperaturaAfluenteOc = new InputText();
			}

			txtCcdsediTiTemperaturaAfluenteOc
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCcdsediTiTemperaturaAfluenteOc());

			if (txtCdaColiformesFecalesUfc100ml == null) {
				txtCdaColiformesFecalesUfc100ml = new InputText();
			}

			txtCdaColiformesFecalesUfc100ml
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaColiformesFecalesUfc100ml());

			if (txtCdaDbomgl == null) {
				txtCdaDbomgl = new InputText();
			}

			txtCdaDbomgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaDbomgl());

			if (txtCdaDqomlg == null) {
				txtCdaDqomlg = new InputText();
			}

			txtCdaDqomlg.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaDqomlg());

			if (txtCdaEcoliUfc100Ml == null) {
				txtCdaEcoliUfc100Ml = new InputText();
			}

			txtCdaEcoliUfc100Ml.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaEcoliUfc100Ml());

			if (txtCdaHuevosDeHelmintosHuevoslitro == null) {
				txtCdaHuevosDeHelmintosHuevoslitro = new InputText();
			}

			txtCdaHuevosDeHelmintosHuevoslitro
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaHuevosDeHelmintosHuevoslitro());

			if (txtCdaNitrogenoTotalmgl == null) {
				txtCdaNitrogenoTotalmgl = new InputText();
			}

			txtCdaNitrogenoTotalmgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaNitrogenoTotalmgl());

			if (txtCdaPh == null) {
				txtCdaPh = new InputText();
			}

			txtCdaPh.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaPh());

			if (txtCdaSstmgl == null) {
				txtCdaSstmgl = new InputText();
			}

			txtCdaSstmgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaSstmgl());

			if (txtCdaSulfatosmgl == null) {
				txtCdaSulfatosmgl = new InputText();
			}

			txtCdaSulfatosmgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaSulfatosmgl());

			if (txtCdaTemperatura == null) {
				txtCdaTemperatura = new InputText();
			}

			txtCdaTemperatura.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdaTemperatura());

			if (txtCdasediColiformesFecalesUfc100Ml == null) {
				txtCdasediColiformesFecalesUfc100Ml = new InputText();
			}

			txtCdasediColiformesFecalesUfc100Ml
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediColiformesFecalesUfc100Ml());

			if (txtCdasediDboMgl == null) {
				txtCdasediDboMgl = new InputText();
			}

			txtCdasediDboMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediDboMgl());

			if (txtCdasediDqoMgl == null) {
				txtCdasediDqoMgl = new InputText();
			}

			txtCdasediDqoMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediDqoMgl());

			if (txtCdasediEColiUfc100Ml == null) {
				txtCdasediEColiUfc100Ml = new InputText();
			}

			txtCdasediEColiUfc100Ml.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediEColiUfc100Ml());

			if (txtCdasediHuevosDeHelmintosHuevosLitro == null) {
				txtCdasediHuevosDeHelmintosHuevosLitro = new InputText();
			}

			txtCdasediHuevosDeHelmintosHuevosLitro
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediHuevosDeHelmintosHuevosLitro());

			if (txtCdasediNitrogenoTotalMgl == null) {
				txtCdasediNitrogenoTotalMgl = new InputText();
			}

			txtCdasediNitrogenoTotalMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediNitrogenoTotalMgl());

			if (txtCdasediSstMgl == null) {
				txtCdasediSstMgl = new InputText();
			}

			txtCdasediSstMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediSstMgl());

			if (txtCdasediSulfatosMgl == null) {
				txtCdasediSulfatosMgl = new InputText();
			}

			txtCdasediSulfatosMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediSulfatosMgl());

			if (txtCdasediTemperaturaGradosC == null) {
				txtCdasediTemperaturaGradosC = new InputText();
			}

			txtCdasediTemperaturaGradosC.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCdasediTemperaturaGradosC());

			if (txtCheqsediCargaAplicadaParaCaudalMaximo == null) {
				txtCheqsediCargaAplicadaParaCaudalMaximo = new InputText();
			}

			txtCheqsediCargaAplicadaParaCaudalMaximo
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCheqsediCargaAplicadaParaCaudalMaximo());

			if (txtCheqsediCargaSobreVertederosParaCaudalMaximo == null) {
				txtCheqsediCargaSobreVertederosParaCaudalMaximo = new InputText();
			}

			txtCheqsediCargaSobreVertederosParaCaudalMaximo
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCheqsediCargaSobreVertederosParaCaudalMaximo());

			if (txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo == null) {
				txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo = new InputText();
			}

			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setValue(
					tecnologiaTratamientoAguaSediprimaDTO.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCompania());

			if (txtCrisediAlturaM == null) {
				txtCrisediAlturaM = new InputText();
			}

			txtCrisediAlturaM.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCrisediAlturaM());

			if (txtCrisediCargaSobreElVertederoM3mDia == null) {
				txtCrisediCargaSobreElVertederoM3mDia = new InputText();
			}

			txtCrisediCargaSobreElVertederoM3mDia
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCrisediCargaSobreElVertederoM3mDia());

			if (txtCrisediCargaSuperficialAplicadaM3m2d == null) {
				txtCrisediCargaSuperficialAplicadaM3m2d = new InputText();
			}

			txtCrisediCargaSuperficialAplicadaM3m2d
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCrisediCargaSuperficialAplicadaM3m2d());

			if (txtCrisediNumeroDeUnidades == null) {
				txtCrisediNumeroDeUnidades = new InputText();
			}

			txtCrisediNumeroDeUnidades.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCrisediNumeroDeUnidades());

			if (txtCrisediTiempoDeRetencionMinimoHoras == null) {
				txtCrisediTiempoDeRetencionMinimoHoras = new InputText();
			}

			txtCrisediTiempoDeRetencionMinimoHoras
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getCrisediTiempoDeRetencionMinimoHoras());

			if (txtDdAniocenso == null) {
				txtDdAniocenso = new InputText();
			}

			txtDdAniocenso.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdAniocenso());

			if (txtDdAreaComercial == null) {
				txtDdAreaComercial = new InputText();
			}

			txtDdAreaComercial.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdAreaComercial());

			if (txtDdAreaIndustrial == null) {
				txtDdAreaIndustrial = new InputText();
			}

			txtDdAreaIndustrial.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdAreaIndustrial());

			if (txtDdAreaInfiltracionHas == null) {
				txtDdAreaInfiltracionHas = new InputText();
			}

			txtDdAreaInfiltracionHas.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdAreaInfiltracionHas());

			if (txtDdAreaInstitucionales == null) {
				txtDdAreaInstitucionales = new InputText();
			}

			txtDdAreaInstitucionales.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdAreaInstitucionales());

			if (txtDdCaudalDeAguasResidualesComerciales == null) {
				txtDdCaudalDeAguasResidualesComerciales = new InputText();
			}

			txtDdCaudalDeAguasResidualesComerciales
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalDeAguasResidualesComerciales());

			if (txtDdCaudalDeAguasResidualesDomesticas == null) {
				txtDdCaudalDeAguasResidualesDomesticas = new InputText();
			}

			txtDdCaudalDeAguasResidualesDomesticas
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalDeAguasResidualesDomesticas());

			if (txtDdCaudalDeAguasResidualesIndustriales == null) {
				txtDdCaudalDeAguasResidualesIndustriales = new InputText();
			}

			txtDdCaudalDeAguasResidualesIndustriales
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalDeAguasResidualesIndustriales());

			if (txtDdCaudalDeAguasResidualesInstitucionales == null) {
				txtDdCaudalDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdCaudalDeAguasResidualesInstitucionales
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalDeAguasResidualesInstitucionales());

			if (txtDdCaudalDeInfiltracionLs == null) {
				txtDdCaudalDeInfiltracionLs = new InputText();
			}

			txtDdCaudalDeInfiltracionLs.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalDeInfiltracionLs());

			if (txtDdCaudalTotalDeAguasResiduales == null) {
				txtDdCaudalTotalDeAguasResiduales = new InputText();
			}

			txtDdCaudalTotalDeAguasResiduales
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCaudalTotalDeAguasResiduales());

			if (txtDdCenso2018 == null) {
				txtDdCenso2018 = new InputText();
			}

			txtDdCenso2018.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCenso2018());

			if (txtDdCoberturaDeAlcantarillado == null) {
				txtDdCoberturaDeAlcantarillado = new InputText();
			}

			txtDdCoberturaDeAlcantarillado
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdCoberturaDeAlcantarillado());

			if (txtDdDotacionNeta == null) {
				txtDdDotacionNeta = new InputText();
			}

			txtDdDotacionNeta.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdDotacionNeta());

			if (txtDdFactorDeRetorno == null) {
				txtDdFactorDeRetorno = new InputText();
			}

			txtDdFactorDeRetorno.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdFactorDeRetorno());

			if (txtDdFactorProduccionDeAguasResidualesComerciales == null) {
				txtDdFactorProduccionDeAguasResidualesComerciales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesComerciales.setValue(
					tecnologiaTratamientoAguaSediprimaDTO.getDdFactorProduccionDeAguasResidualesComerciales());

			if (txtDdFactorProduccionDeAguasResidualesIndustriales == null) {
				txtDdFactorProduccionDeAguasResidualesIndustriales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(
					tecnologiaTratamientoAguaSediprimaDTO.getDdFactorProduccionDeAguasResidualesIndustriales());

			if (txtDdFactorProduccionDeAguasResidualesInstitucionales == null) {
				txtDdFactorProduccionDeAguasResidualesInstitucionales = new InputText();
			}

			txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(
					tecnologiaTratamientoAguaSediprimaDTO.getDdFactorProduccionDeAguasResidualesInstitucionales());

			if (txtDdInfiltracionLshas == null) {
				txtDdInfiltracionLshas = new InputText();
			}

			txtDdInfiltracionLshas.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdInfiltracionLshas());

			if (txtDdMunicipio == null) {
				txtDdMunicipio = new SelectOneMenu();
			}

			txtDdMunicipio.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdMunicipio());

			if (txtDdNumeroDeHabitantesPorVivienda == null) {
				txtDdNumeroDeHabitantesPorVivienda = new InputText();
			}

			txtDdNumeroDeHabitantesPorVivienda
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdNumeroDeHabitantesPorVivienda());

			if (txtDdNumeroDeUsuarios == null) {
				txtDdNumeroDeUsuarios = new InputText();
			}

			txtDdNumeroDeUsuarios.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdNumeroDeUsuarios());

			if (txtDdPeriodoDeDisenio == null) {
				txtDdPeriodoDeDisenio = new InputText();
			}

			txtDdPeriodoDeDisenio.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdPeriodoDeDisenio());

			if (txtDdPlanta == null) {
				txtDdPlanta = new InputText();
			}

			txtDdPlanta.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdPlanta());

			if (txtDdPoblacionActual == null) {
				txtDdPoblacionActual = new InputText();
			}

			txtDdPoblacionActual.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdPoblacionActual());

			if (txtDdPoblacionEsperada == null) {
				txtDdPoblacionEsperada = new InputText();
			}

			txtDdPoblacionEsperada.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdPoblacionEsperada());

			if (txtDdQmedioLs == null) {
				txtDdQmedioLs = new InputText();
			}

			txtDdQmedioLs.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdQmedioLs());

			if (txtDdTasaGeometrica == null) {
				txtDdTasaGeometrica = new InputText();
			}

			txtDdTasaGeometrica.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdTasaGeometrica());

			if (txtDdcCaudalDeCadaReactor == null) {
				txtDdcCaudalDeCadaReactor = new InputText();
			}

			txtDdcCaudalDeCadaReactor.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcCaudalDeCadaReactor());

			if (txtDdcCaudalDeDiseniols == null) {
				txtDdcCaudalDeDiseniols = new InputText();
			}

			txtDdcCaudalDeDiseniols.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcCaudalDeDiseniols());

			if (txtDdcCaudalMaximols == null) {
				txtDdcCaudalMaximols = new InputText();
			}

			txtDdcCaudalMaximols.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcCaudalMaximols());

			if (txtDdcCaudalMediols == null) {
				txtDdcCaudalMediols = new InputText();
			}

			txtDdcCaudalMediols.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcCaudalMediols());

			if (txtDdcDboMgl == null) {
				txtDdcDboMgl = new InputText();
			}

			txtDdcDboMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcDboMgl());

			if (txtDdcDqoMgl == null) {
				txtDdcDqoMgl = new InputText();
			}

			txtDdcDqoMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcDqoMgl());

			if (txtDdcNumeroDeUnidades == null) {
				txtDdcNumeroDeUnidades = new InputText();
			}

			txtDdcNumeroDeUnidades.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcNumeroDeUnidades());

			if (txtDdcSstMgl == null) {
				txtDdcSstMgl = new InputText();
			}

			txtDdcSstMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDdcSstMgl());

			if (txtDscsediAlturaDeExcavacionM == null) {
				txtDscsediAlturaDeExcavacionM = new InputText();
			}

			txtDscsediAlturaDeExcavacionM
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediAlturaDeExcavacionM());

			if (txtDscsediAlturaTotalM == null) {
				txtDscsediAlturaTotalM = new InputText();
			}

			txtDscsediAlturaTotalM.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediAlturaTotalM());

			if (txtDscsediAlturaUtil == null) {
				txtDscsediAlturaUtil = new InputText();
			}

			txtDscsediAlturaUtil.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediAlturaUtil());

			if (txtDscsediDiametroM == null) {
				txtDscsediDiametroM = new InputText();
			}

			txtDscsediDiametroM.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediDiametroM());

			if (txtDscsediEspesorDeMurosM == null) {
				txtDscsediEspesorDeMurosM = new InputText();
			}

			txtDscsediEspesorDeMurosM.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediEspesorDeMurosM());

			if (txtDscsediEspesorLosaM == null) {
				txtDscsediEspesorLosaM = new InputText();
			}

			txtDscsediEspesorLosaM.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediEspesorLosaM());

			if (txtDscsediL1M == null) {
				txtDscsediL1M = new InputText();
			}

			txtDscsediL1M.setValue(tecnologiaTratamientoAguaSediprimaDTO.getDscsediL1M());

			if (txtEstado == null) {
				txtEstado = new InputText();
			}

			txtEstado.setValue(tecnologiaTratamientoAguaSediprimaDTO.getEstado());

			if (txtRemosediColiformesFecalesUfc100Ml == null) {
				txtRemosediColiformesFecalesUfc100Ml = new InputText();
			}

			txtRemosediColiformesFecalesUfc100Ml
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediColiformesFecalesUfc100Ml());

			if (txtRemosediDbo5EfluenteMgl == null) {
				txtRemosediDbo5EfluenteMgl = new InputText();
			}

			txtRemosediDbo5EfluenteMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediDbo5EfluenteMgl());

			if (txtRemosediDqoEfluenteMgl == null) {
				txtRemosediDqoEfluenteMgl = new InputText();
			}

			txtRemosediDqoEfluenteMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediDqoEfluenteMgl());

			if (txtRemosediEColiUfc100Ml == null) {
				txtRemosediEColiUfc100Ml = new InputText();
			}

			txtRemosediEColiUfc100Ml.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediEColiUfc100Ml());

			if (txtRemosediHuevosDeHelmintosHuevosl == null) {
				txtRemosediHuevosDeHelmintosHuevosl = new InputText();
			}

			txtRemosediHuevosDeHelmintosHuevosl
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediHuevosDeHelmintosHuevosl());

			if (txtRemosediNitrogenoTotalMgl == null) {
				txtRemosediNitrogenoTotalMgl = new InputText();
			}

			txtRemosediNitrogenoTotalMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediNitrogenoTotalMgl());

			if (txtRemosediSstEfluenteMgl == null) {
				txtRemosediSstEfluenteMgl = new InputText();
			}

			txtRemosediSstEfluenteMgl.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediSstEfluenteMgl());

			if (txtRemosediSulfatosEfluenteMgl == null) {
				txtRemosediSulfatosEfluenteMgl = new InputText();
			}

			txtRemosediSulfatosEfluenteMgl
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getRemosediSulfatosEfluenteMgl());

			if (txtSubtotalCostoOcv == null) {
				txtSubtotalCostoOcv = new InputNumber();
			}

			txtSubtotalCostoOcv.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcv());

			if (txtSubtotalCostoOcvAdministracion == null) {
				txtSubtotalCostoOcvAdministracion = new InputNumber();
			}

			txtSubtotalCostoOcvAdministracion
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcvAdministracion());

			if (txtSubtotalCostoOcvImprevistos == null) {
				txtSubtotalCostoOcvImprevistos = new InputNumber();
			}

			txtSubtotalCostoOcvImprevistos
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcvImprevistos());

			if (txtSubtotalCostoOcvIvaEquipos == null) {
				txtSubtotalCostoOcvIvaEquipos = new InputNumber();
			}

			txtSubtotalCostoOcvIvaEquipos
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcvIvaEquipos());

			if (txtSubtotalCostoOcvIvaSobreUtilidad == null) {
				txtSubtotalCostoOcvIvaSobreUtilidad = new InputNumber();
			}

			txtSubtotalCostoOcvIvaSobreUtilidad
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcvIvaSobreUtilidad());

			if (txtSubtotalCostoOcvUtilidad == null) {
				txtSubtotalCostoOcvUtilidad = new InputNumber();
			}

			txtSubtotalCostoOcvUtilidad.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalCostoOcvUtilidad());

			if (txtSubtotalRecursos == null) {
				txtSubtotalRecursos = new InputNumber();
			}

			txtSubtotalRecursos.setValue(tecnologiaTratamientoAguaSediprimaDTO.getSubtotalRecursos());

			if (txtTipoTecnologia == null) {
				txtTipoTecnologia = new SelectOneMenu();
			}

			txtTipoTecnologia.setValue(tecnologiaTratamientoAguaSediprimaDTO.getTipoTecnologia());

			if (txtTotalCostoOcvPrimerAnio == null) {
				txtTotalCostoOcvPrimerAnio = new InputNumber();
			}

			txtTotalCostoOcvPrimerAnio.setValue(tecnologiaTratamientoAguaSediprimaDTO.getTotalCostoOcvPrimerAnio());

			if (txtTotalCostoOcvPrimerProyectado == null) {
				txtTotalCostoOcvPrimerProyectado = new InputNumber();
			}

			txtTotalCostoOcvPrimerProyectado
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getTotalCostoOcvPrimerProyectado());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(tecnologiaTratamientoAguaSediprimaDTO.getUsuarioDigitacion());

			if (txtTecnologiaTratamientoAguaId == null) {
				txtTecnologiaTratamientoAguaId = new InputText();
			}

			txtTecnologiaTratamientoAguaId
					.setValue(tecnologiaTratamientoAguaSediprimaDTO.getTecnologiaTratamientoAguaId());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(tecnologiaTratamientoAguaSediprimaDTO.getFechaModificacion());

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedTecnologiaTratamientoAguaSediprima = null;
		setShowDialog(true);

		return "";
	}

	//inicio clear
	public String action_clear() {
		entity = null;
		selectedTecnologiaTratamientoAguaSediprima = null;
		
		activeTapIndex = 0;
		
		if (dataDetalle != null) {
			dataDetalle = null;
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

		if (txtApccsediColiformesFecalesPercapitaUfchabdia != null) {
			txtApccsediColiformesFecalesPercapitaUfchabdia.setValue(null);
			txtApccsediColiformesFecalesPercapitaUfchabdia.setDisabled(true);
		}

		if (txtApccsediDbo5PercapitaKghabdia != null) {
			txtApccsediDbo5PercapitaKghabdia.setValue(null);
			txtApccsediDbo5PercapitaKghabdia.setDisabled(true);
		}

		if (txtApccsediDqoPercapitaKghabdia != null) {
			txtApccsediDqoPercapitaKghabdia.setValue(null);
			txtApccsediDqoPercapitaKghabdia.setDisabled(true);
		}

		if (txtApccsediEColiPercapitaUfchabdia != null) {
			txtApccsediEColiPercapitaUfchabdia.setValue(null);
			txtApccsediEColiPercapitaUfchabdia.setDisabled(true);
		}

		if (txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia != null) {
			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setValue(null);
			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setDisabled(true);
		}

		if (txtApccsediNitrogenoTotalPercapitaKghabdia != null) {
			txtApccsediNitrogenoTotalPercapitaKghabdia.setValue(null);
			txtApccsediNitrogenoTotalPercapitaKghabdia.setDisabled(true);
		}

		if (txtApccsediSstPercapitaKghabdia != null) {
			txtApccsediSstPercapitaKghabdia.setValue(null);
			txtApccsediSstPercapitaKghabdia.setDisabled(true);
		}

		if (txtApccsediSulfatosPercapitaKghabdia != null) {
			txtApccsediSulfatosPercapitaKghabdia.setValue(null);
			txtApccsediSulfatosPercapitaKghabdia.setDisabled(true);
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

		if (txtCalsediAlturaUtil != null) {
			txtCalsediAlturaUtil.setValue(null);
			txtCalsediAlturaUtil.setDisabled(true);
		}

		if (txtCalsediAreaUnidad != null) {
			txtCalsediAreaUnidad.setValue(null);
			txtCalsediAreaUnidad.setDisabled(true);
		}

		if (txtCalsediCaudalPorUnidad != null) {
			txtCalsediCaudalPorUnidad.setValue(null);
			txtCalsediCaudalPorUnidad.setDisabled(true);
		}

		if (txtCalsediRemdbo5 != null) {
			txtCalsediRemdbo5.setValue(null);
			txtCalsediRemdbo5.setDisabled(true);
		}

		if (txtCalsediRemdqo != null) {
			txtCalsediRemdqo.setValue(null);
			txtCalsediRemdqo.setDisabled(true);
		}

		if (txtCalsediRemocionColiformesFecales != null) {
			txtCalsediRemocionColiformesFecales.setValue(null);
			txtCalsediRemocionColiformesFecales.setDisabled(true);
		}

		if (txtCalsediRemocionEcoli != null) {
			txtCalsediRemocionEcoli.setValue(null);
			txtCalsediRemocionEcoli.setDisabled(true);
		}

		if (txtCalsediRemocionHuevosDeHelmintos != null) {
			txtCalsediRemocionHuevosDeHelmintos.setValue(null);
			txtCalsediRemocionHuevosDeHelmintos.setDisabled(true);
		}

		if (txtCalsediRemocionNitrogenoTotal != null) {
			txtCalsediRemocionNitrogenoTotal.setValue(null);
			txtCalsediRemocionNitrogenoTotal.setDisabled(true);
		}

		if (txtCalsediRemsst != null) {
			txtCalsediRemsst.setValue(null);
			txtCalsediRemsst.setDisabled(true);
		}

		if (txtCalsediRemsulfatos != null) {
			txtCalsediRemsulfatos.setValue(null);
			txtCalsediRemsulfatos.setDisabled(true);
		}

		if (txtCalsediSeccion != null) {
			txtCalsediSeccion.setValue(null);
			txtCalsediSeccion.setDisabled(false);
		}

		if (txtCalsediTiempoDeRetencion != null) {
			txtCalsediTiempoDeRetencion.setValue(null);
			txtCalsediTiempoDeRetencion.setDisabled(true);
		}

		if (txtCalsediVolumen != null) {
			txtCalsediVolumen.setValue(null);
			txtCalsediVolumen.setDisabled(true);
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

		if (txtCcdsediDbo5AfluenteKgdia != null) {
			txtCcdsediDbo5AfluenteKgdia.setValue(null);
			txtCcdsediDbo5AfluenteKgdia.setDisabled(true);
		}

		if (txtCcdsediDqoAfluenteKgdia != null) {
			txtCcdsediDqoAfluenteKgdia.setValue(null);
			txtCcdsediDqoAfluenteKgdia.setDisabled(true);
		}

		if (txtCcdsediSstAfluenteKgdia != null) {
			txtCcdsediSstAfluenteKgdia.setValue(null);
			txtCcdsediSstAfluenteKgdia.setDisabled(true);
		}

		if (txtCcdsediTaTemperaturaAmbienteOc != null) {
			txtCcdsediTaTemperaturaAmbienteOc.setValue(null);
			txtCcdsediTaTemperaturaAmbienteOc.setDisabled(true);
		}

		if (txtCcdsediTiTemperaturaAfluenteOc != null) {
			txtCcdsediTiTemperaturaAfluenteOc.setValue(null);
			txtCcdsediTiTemperaturaAfluenteOc.setDisabled(true);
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

		if (txtCdasediColiformesFecalesUfc100Ml != null) {
			txtCdasediColiformesFecalesUfc100Ml.setValue(null);
			txtCdasediColiformesFecalesUfc100Ml.setDisabled(true);
		}

		if (txtCdasediDboMgl != null) {
			txtCdasediDboMgl.setValue(null);
			txtCdasediDboMgl.setDisabled(true);
		}

		if (txtCdasediDqoMgl != null) {
			txtCdasediDqoMgl.setValue(null);
			txtCdasediDqoMgl.setDisabled(true);
		}

		if (txtCdasediEColiUfc100Ml != null) {
			txtCdasediEColiUfc100Ml.setValue(null);
			txtCdasediEColiUfc100Ml.setDisabled(true);
		}

		if (txtCdasediHuevosDeHelmintosHuevosLitro != null) {
			txtCdasediHuevosDeHelmintosHuevosLitro.setValue(null);
			txtCdasediHuevosDeHelmintosHuevosLitro.setDisabled(true);
		}

		if (txtCdasediNitrogenoTotalMgl != null) {
			txtCdasediNitrogenoTotalMgl.setValue(null);
			txtCdasediNitrogenoTotalMgl.setDisabled(true);
		}

		if (txtCdasediSstMgl != null) {
			txtCdasediSstMgl.setValue(null);
			txtCdasediSstMgl.setDisabled(true);
		}

		if (txtCdasediSulfatosMgl != null) {
			txtCdasediSulfatosMgl.setValue(null);
			txtCdasediSulfatosMgl.setDisabled(true);
		}

		if (txtCdasediTemperaturaGradosC != null) {
			txtCdasediTemperaturaGradosC.setValue(null);
			txtCdasediTemperaturaGradosC.setDisabled(true);
		}

		if (txtCheqsediCargaAplicadaParaCaudalMaximo != null) {
			txtCheqsediCargaAplicadaParaCaudalMaximo.setValue(null);
			txtCheqsediCargaAplicadaParaCaudalMaximo.setDisabled(true);
		}

		if (txtCheqsediCargaSobreVertederosParaCaudalMaximo != null) {
			txtCheqsediCargaSobreVertederosParaCaudalMaximo.setValue(null);
			txtCheqsediCargaSobreVertederosParaCaudalMaximo.setDisabled(true);
		}

		if (txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo != null) {
			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setValue(null);
			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setDisabled(true);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(true);
		}

		if (txtCrisediAlturaM != null) {
			txtCrisediAlturaM.setValue(null);
			txtCrisediAlturaM.setDisabled(false);
		}

		if (txtCrisediCargaSobreElVertederoM3mDia != null) {
			txtCrisediCargaSobreElVertederoM3mDia.setValue(null);
			txtCrisediCargaSobreElVertederoM3mDia.setDisabled(true);
		}

		if (txtCrisediCargaSuperficialAplicadaM3m2d != null) {
			txtCrisediCargaSuperficialAplicadaM3m2d.setValue(null);
			txtCrisediCargaSuperficialAplicadaM3m2d.setDisabled(false);
		}

		if (txtCrisediNumeroDeUnidades != null) {
			txtCrisediNumeroDeUnidades.setValue(null);
			txtCrisediNumeroDeUnidades.setDisabled(true);
		}

		if (txtCrisediTiempoDeRetencionMinimoHoras != null) {
			txtCrisediTiempoDeRetencionMinimoHoras.setValue(null);
			txtCrisediTiempoDeRetencionMinimoHoras.setDisabled(false);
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

		if (txtDscsediAlturaDeExcavacionM != null) {
			txtDscsediAlturaDeExcavacionM.setValue(null);
			txtDscsediAlturaDeExcavacionM.setDisabled(false);
		}

		if (txtDscsediAlturaTotalM != null) {
			txtDscsediAlturaTotalM.setValue(null);
			txtDscsediAlturaTotalM.setDisabled(true);
		}

		if (txtDscsediAlturaUtil != null) {
			txtDscsediAlturaUtil.setValue(null);
			txtDscsediAlturaUtil.setDisabled(true);
		}

		if (txtDscsediDiametroM != null) {
			txtDscsediDiametroM.setValue(null);
			txtDscsediDiametroM.setDisabled(true);
		}

		if (txtDscsediEspesorDeMurosM != null) {
			txtDscsediEspesorDeMurosM.setValue(null);
			txtDscsediEspesorDeMurosM.setDisabled(false);
		}

		if (txtDscsediEspesorLosaM != null) {
			txtDscsediEspesorLosaM.setValue(null);
			txtDscsediEspesorLosaM.setDisabled(false);
		}

		if (txtDscsediL1M != null) {
			txtDscsediL1M.setValue(null);
			txtDscsediL1M.setDisabled(true);
		}

		if (txtEstado != null) {
			txtEstado.setValue(null);
			txtEstado.setDisabled(true);
		}

		if (txtRemosediColiformesFecalesUfc100Ml != null) {
			txtRemosediColiformesFecalesUfc100Ml.setValue(null);
			txtRemosediColiformesFecalesUfc100Ml.setDisabled(true);
		}

		if (txtRemosediDbo5EfluenteMgl != null) {
			txtRemosediDbo5EfluenteMgl.setValue(null);
			txtRemosediDbo5EfluenteMgl.setDisabled(true);
		}

		if (txtRemosediDqoEfluenteMgl != null) {
			txtRemosediDqoEfluenteMgl.setValue(null);
			txtRemosediDqoEfluenteMgl.setDisabled(true);
		}

		if (txtRemosediEColiUfc100Ml != null) {
			txtRemosediEColiUfc100Ml.setValue(null);
			txtRemosediEColiUfc100Ml.setDisabled(true);
		}

		if (txtRemosediHuevosDeHelmintosHuevosl != null) {
			txtRemosediHuevosDeHelmintosHuevosl.setValue(null);
			txtRemosediHuevosDeHelmintosHuevosl.setDisabled(true);
		}

		if (txtRemosediNitrogenoTotalMgl != null) {
			txtRemosediNitrogenoTotalMgl.setValue(null);
			txtRemosediNitrogenoTotalMgl.setDisabled(true);
		}

		if (txtRemosediSstEfluenteMgl != null) {
			txtRemosediSstEfluenteMgl.setValue(null);
			txtRemosediSstEfluenteMgl.setDisabled(true);
		}

		if (txtRemosediSulfatosEfluenteMgl != null) {
			txtRemosediSulfatosEfluenteMgl.setValue(null);
			txtRemosediSulfatosEfluenteMgl.setDisabled(true);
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
					? businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {

			txtCaudalMaximoDiario.setDisabled(false);
			txtCaudalMaximoHorario.setDisabled(false);
			txtCaudalMaximoMensual.setDisabled(false);
			txtFmd.setDisabled(false);
			txtFmdCalcu.setDisabled(false);
			txtFmh.setDisabled(false);
			txtFmhCalcu.setDisabled(false);
			txtFmm.setDisabled(false);
			txtFmmCalcu.setDisabled(false);

			txtApccsediColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApccsediDbo5PercapitaKghabdia.setDisabled(false);
			txtApccsediDqoPercapitaKghabdia.setDisabled(false);
			txtApccsediEColiPercapitaUfchabdia.setDisabled(false);
			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setDisabled(false);
			txtApccsediNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApccsediSstPercapitaKghabdia.setDisabled(false);
			txtApccsediSulfatosPercapitaKghabdia.setDisabled(false);
			txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApdcDbo5PercapitaKghabdia.setDisabled(false);
			txtApdcDqoPercapitaKghabdia.setDisabled(false);
			txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
			txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
			txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApdcSstPercapitaKghabdia.setDisabled(false);
			txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
			txtCalsediAlturaUtil.setDisabled(false);
			txtCalsediAreaUnidad.setDisabled(false);
			txtCalsediCaudalPorUnidad.setDisabled(false);
			txtCalsediRemdbo5.setDisabled(false);
			txtCalsediRemdqo.setDisabled(false);
			txtCalsediRemocionColiformesFecales.setDisabled(false);
			txtCalsediRemocionEcoli.setDisabled(false);
			txtCalsediRemocionHuevosDeHelmintos.setDisabled(false);
			txtCalsediRemocionNitrogenoTotal.setDisabled(false);
			txtCalsediRemsst.setDisabled(false);
			txtCalsediRemsulfatos.setDisabled(false);
			txtCalsediSeccion.setDisabled(false);
			txtCalsediTiempoDeRetencion.setDisabled(false);
			txtCalsediVolumen.setDisabled(false);
			txtCcddDbo5AfluenteKgdia.setDisabled(false);
			txtCcddDqoAfluenteKgdia.setDisabled(false);
			txtCcddSstAfluenteKgdia.setDisabled(false);
			txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
			txtCcddTitemperaturaAfluenteoc.setDisabled(false);
			txtCcdsediDbo5AfluenteKgdia.setDisabled(false);
			txtCcdsediDqoAfluenteKgdia.setDisabled(false);
			txtCcdsediSstAfluenteKgdia.setDisabled(false);
			txtCcdsediTaTemperaturaAmbienteOc.setDisabled(false);
			txtCcdsediTiTemperaturaAfluenteOc.setDisabled(false);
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
			txtCdasediColiformesFecalesUfc100Ml.setDisabled(false);
			txtCdasediDboMgl.setDisabled(false);
			txtCdasediDqoMgl.setDisabled(false);
			txtCdasediEColiUfc100Ml.setDisabled(false);
			txtCdasediHuevosDeHelmintosHuevosLitro.setDisabled(false);
			txtCdasediNitrogenoTotalMgl.setDisabled(false);
			txtCdasediSstMgl.setDisabled(false);
			txtCdasediSulfatosMgl.setDisabled(false);
			txtCdasediTemperaturaGradosC.setDisabled(false);
			txtCheqsediCargaAplicadaParaCaudalMaximo.setDisabled(false);
			txtCheqsediCargaSobreVertederosParaCaudalMaximo.setDisabled(false);
			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setDisabled(false);
			txtCompania.setDisabled(false);
			txtCrisediAlturaM.setDisabled(false);
			txtCrisediCargaSobreElVertederoM3mDia.setDisabled(false);
			txtCrisediCargaSuperficialAplicadaM3m2d.setDisabled(false);
			txtCrisediNumeroDeUnidades.setDisabled(false);
			txtCrisediTiempoDeRetencionMinimoHoras.setDisabled(false);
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
			txtDscsediAlturaDeExcavacionM.setDisabled(false);
			txtDscsediAlturaTotalM.setDisabled(false);
			txtDscsediAlturaUtil.setDisabled(false);
			txtDscsediDiametroM.setDisabled(false);
			txtDscsediEspesorDeMurosM.setDisabled(false);
			txtDscsediEspesorLosaM.setDisabled(false);
			txtDscsediL1M.setDisabled(false);
			txtEstado.setDisabled(false);
			txtRemosediColiformesFecalesUfc100Ml.setDisabled(false);
			txtRemosediDbo5EfluenteMgl.setDisabled(false);
			txtRemosediDqoEfluenteMgl.setDisabled(false);
			txtRemosediEColiUfc100Ml.setDisabled(false);
			txtRemosediHuevosDeHelmintosHuevosl.setDisabled(false);
			txtRemosediNitrogenoTotalMgl.setDisabled(false);
			txtRemosediSstEfluenteMgl.setDisabled(false);
			txtRemosediSulfatosEfluenteMgl.setDisabled(false);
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

			txtApccsediColiformesFecalesPercapitaUfchabdia
					.setValue(entity.getApccsediColiformesFecalesPercapitaUfchabdia());
			txtApccsediColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			txtApccsediDbo5PercapitaKghabdia.setValue(entity.getApccsediDbo5PercapitaKghabdia());
			txtApccsediDbo5PercapitaKghabdia.setDisabled(false);
			txtApccsediDqoPercapitaKghabdia.setValue(entity.getApccsediDqoPercapitaKghabdia());
			txtApccsediDqoPercapitaKghabdia.setDisabled(false);
			txtApccsediEColiPercapitaUfchabdia.setValue(entity.getApccsediEColiPercapitaUfchabdia());
			txtApccsediEColiPercapitaUfchabdia.setDisabled(false);
			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia
					.setValue(entity.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia());
			txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setDisabled(false);
			txtApccsediNitrogenoTotalPercapitaKghabdia.setValue(entity.getApccsediNitrogenoTotalPercapitaKghabdia());
			txtApccsediNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			txtApccsediSstPercapitaKghabdia.setValue(entity.getApccsediSstPercapitaKghabdia());
			txtApccsediSstPercapitaKghabdia.setDisabled(false);
			txtApccsediSulfatosPercapitaKghabdia.setValue(entity.getApccsediSulfatosPercapitaKghabdia());
			txtApccsediSulfatosPercapitaKghabdia.setDisabled(false);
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
			txtCalsediAlturaUtil.setValue(entity.getCalsediAlturaUtil());
			txtCalsediAlturaUtil.setDisabled(false);
			txtCalsediAreaUnidad.setValue(entity.getCalsediAreaUnidad());
			txtCalsediAreaUnidad.setDisabled(false);
			txtCalsediCaudalPorUnidad.setValue(entity.getCalsediCaudalPorUnidad());
			txtCalsediCaudalPorUnidad.setDisabled(false);
			txtCalsediRemdbo5.setValue(entity.getCalsediRemdbo5());
			txtCalsediRemdbo5.setDisabled(false);
			txtCalsediRemdqo.setValue(entity.getCalsediRemdqo());
			txtCalsediRemdqo.setDisabled(false);
			txtCalsediRemocionColiformesFecales.setValue(entity.getCalsediRemocionColiformesFecales());
			txtCalsediRemocionColiformesFecales.setDisabled(false);
			txtCalsediRemocionEcoli.setValue(entity.getCalsediRemocionEcoli());
			txtCalsediRemocionEcoli.setDisabled(false);
			txtCalsediRemocionHuevosDeHelmintos.setValue(entity.getCalsediRemocionHuevosDeHelmintos());
			txtCalsediRemocionHuevosDeHelmintos.setDisabled(false);
			txtCalsediRemocionNitrogenoTotal.setValue(entity.getCalsediRemocionNitrogenoTotal());
			txtCalsediRemocionNitrogenoTotal.setDisabled(false);
			txtCalsediRemsst.setValue(entity.getCalsediRemsst());
			txtCalsediRemsst.setDisabled(false);
			txtCalsediRemsulfatos.setValue(entity.getCalsediRemsulfatos());
			txtCalsediRemsulfatos.setDisabled(false);
			txtCalsediSeccion.setValue(entity.getCalsediSeccion());
			txtCalsediSeccion.setDisabled(false);
			txtCalsediTiempoDeRetencion.setValue(entity.getCalsediTiempoDeRetencion());
			txtCalsediTiempoDeRetencion.setDisabled(false);
			txtCalsediVolumen.setValue(entity.getCalsediVolumen());
			txtCalsediVolumen.setDisabled(false);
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
			txtCcdsediDbo5AfluenteKgdia.setValue(entity.getCcdsediDbo5AfluenteKgdia());
			txtCcdsediDbo5AfluenteKgdia.setDisabled(false);
			txtCcdsediDqoAfluenteKgdia.setValue(entity.getCcdsediDqoAfluenteKgdia());
			txtCcdsediDqoAfluenteKgdia.setDisabled(false);
			txtCcdsediSstAfluenteKgdia.setValue(entity.getCcdsediSstAfluenteKgdia());
			txtCcdsediSstAfluenteKgdia.setDisabled(false);
			txtCcdsediTaTemperaturaAmbienteOc.setValue(entity.getCcdsediTaTemperaturaAmbienteOc());
			txtCcdsediTaTemperaturaAmbienteOc.setDisabled(false);
			txtCcdsediTiTemperaturaAfluenteOc.setValue(entity.getCcdsediTiTemperaturaAfluenteOc());
			txtCcdsediTiTemperaturaAfluenteOc.setDisabled(false);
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
			txtCdasediColiformesFecalesUfc100Ml.setValue(entity.getCdasediColiformesFecalesUfc100Ml());
			txtCdasediColiformesFecalesUfc100Ml.setDisabled(false);
			txtCdasediDboMgl.setValue(entity.getCdasediDboMgl());
			txtCdasediDboMgl.setDisabled(false);
			txtCdasediDqoMgl.setValue(entity.getCdasediDqoMgl());
			txtCdasediDqoMgl.setDisabled(false);
			txtCdasediEColiUfc100Ml.setValue(entity.getCdasediEColiUfc100Ml());
			txtCdasediEColiUfc100Ml.setDisabled(false);
			txtCdasediHuevosDeHelmintosHuevosLitro.setValue(entity.getCdasediHuevosDeHelmintosHuevosLitro());
			txtCdasediHuevosDeHelmintosHuevosLitro.setDisabled(false);
			txtCdasediNitrogenoTotalMgl.setValue(entity.getCdasediNitrogenoTotalMgl());
			txtCdasediNitrogenoTotalMgl.setDisabled(false);
			txtCdasediSstMgl.setValue(entity.getCdasediSstMgl());
			txtCdasediSstMgl.setDisabled(false);
			txtCdasediSulfatosMgl.setValue(entity.getCdasediSulfatosMgl());
			txtCdasediSulfatosMgl.setDisabled(false);
			txtCdasediTemperaturaGradosC.setValue(entity.getCdasediTemperaturaGradosC());
			txtCdasediTemperaturaGradosC.setDisabled(false);
			txtCheqsediCargaAplicadaParaCaudalMaximo.setValue(entity.getCheqsediCargaAplicadaParaCaudalMaximo());
			txtCheqsediCargaAplicadaParaCaudalMaximo.setDisabled(false);
			txtCheqsediCargaSobreVertederosParaCaudalMaximo
					.setValue(entity.getCheqsediCargaSobreVertederosParaCaudalMaximo());
			txtCheqsediCargaSobreVertederosParaCaudalMaximo.setDisabled(false);
			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo
					.setValue(entity.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo());
			txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setDisabled(false);
			txtCompania.setValue(entity.getCompania());
			txtCompania.setDisabled(false);
			txtCrisediAlturaM.setValue(entity.getCrisediAlturaM());
			txtCrisediAlturaM.setDisabled(false);
			txtCrisediCargaSobreElVertederoM3mDia.setValue(entity.getCrisediCargaSobreElVertederoM3mDia());
			txtCrisediCargaSobreElVertederoM3mDia.setDisabled(false);
			txtCrisediCargaSuperficialAplicadaM3m2d.setValue(entity.getCrisediCargaSuperficialAplicadaM3m2d());
			txtCrisediCargaSuperficialAplicadaM3m2d.setDisabled(false);
			txtCrisediNumeroDeUnidades.setValue(entity.getCrisediNumeroDeUnidades());
			txtCrisediNumeroDeUnidades.setDisabled(false);
			txtCrisediTiempoDeRetencionMinimoHoras.setValue(entity.getCrisediTiempoDeRetencionMinimoHoras());
			txtCrisediTiempoDeRetencionMinimoHoras.setDisabled(false);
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
			txtDscsediAlturaDeExcavacionM.setValue(entity.getDscsediAlturaDeExcavacionM());
			txtDscsediAlturaDeExcavacionM.setDisabled(false);
			txtDscsediAlturaTotalM.setValue(entity.getDscsediAlturaTotalM());
			txtDscsediAlturaTotalM.setDisabled(false);
			txtDscsediAlturaUtil.setValue(entity.getDscsediAlturaUtil());
			txtDscsediAlturaUtil.setDisabled(false);
			txtDscsediDiametroM.setValue(entity.getDscsediDiametroM());
			txtDscsediDiametroM.setDisabled(false);
			txtDscsediEspesorDeMurosM.setValue(entity.getDscsediEspesorDeMurosM());
			txtDscsediEspesorDeMurosM.setDisabled(false);
			txtDscsediEspesorLosaM.setValue(entity.getDscsediEspesorLosaM());
			txtDscsediEspesorLosaM.setDisabled(false);
			txtDscsediL1M.setValue(entity.getDscsediL1M());
			txtDscsediL1M.setDisabled(false);
			txtEstado.setValue(entity.getEstado());
			txtEstado.setDisabled(false);
			txtFechaCreacion.setValue(entity.getFechaCreacion());
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setValue(entity.getFechaModificacion());
			txtFechaModificacion.setDisabled(false);
			txtRemosediColiformesFecalesUfc100Ml.setValue(entity.getRemosediColiformesFecalesUfc100Ml());
			txtRemosediColiformesFecalesUfc100Ml.setDisabled(false);
			txtRemosediDbo5EfluenteMgl.setValue(entity.getRemosediDbo5EfluenteMgl());
			txtRemosediDbo5EfluenteMgl.setDisabled(false);
			txtRemosediDqoEfluenteMgl.setValue(entity.getRemosediDqoEfluenteMgl());
			txtRemosediDqoEfluenteMgl.setDisabled(false);
			txtRemosediEColiUfc100Ml.setValue(entity.getRemosediEColiUfc100Ml());
			txtRemosediEColiUfc100Ml.setDisabled(false);
			txtRemosediHuevosDeHelmintosHuevosl.setValue(entity.getRemosediHuevosDeHelmintosHuevosl());
			txtRemosediHuevosDeHelmintosHuevosl.setDisabled(false);
			txtRemosediNitrogenoTotalMgl.setValue(entity.getRemosediNitrogenoTotalMgl());
			txtRemosediNitrogenoTotalMgl.setDisabled(false);
			txtRemosediSstEfluenteMgl.setValue(entity.getRemosediSstEfluenteMgl());
			txtRemosediSstEfluenteMgl.setDisabled(false);
			txtRemosediSulfatosEfluenteMgl.setValue(entity.getRemosediSulfatosEfluenteMgl());
			txtRemosediSulfatosEfluenteMgl.setDisabled(false);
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
		selectedTecnologiaTratamientoAguaSediprima = (TecnologiaTratamientoAguaSediprimaDTO) (evt.getComponent()
				.getAttributes().get("selectedTecnologiaTratamientoAguaSediprima"));
		
		try {

		Date date = new Date();

		txtCaudalMaximoDiario.setValue(selectedTecnologiaTratamientoAguaSediprima.getCaudalMaximoDiario());
		txtCaudalMaximoDiario.setDisabled(false);
		txtCaudalMaximoHorario.setValue(selectedTecnologiaTratamientoAguaSediprima.getCaudalMaximoHorario());
		txtCaudalMaximoHorario.setDisabled(false);
		txtCaudalMaximoMensual.setValue(selectedTecnologiaTratamientoAguaSediprima.getCaudalMaximoMensual());
		txtCaudalMaximoMensual.setDisabled(false);
		txtFmd.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmd());
		txtFmd.setDisabled(false);
		txtFmdCalcu.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmdCalcu());
		txtFmdCalcu.setDisabled(false);
		txtFmh.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmh());
		txtFmh.setDisabled(false);
		txtFmhCalcu.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmhCalcu());
		txtFmhCalcu.setDisabled(false);
		txtFmm.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmm());
		txtFmm.setDisabled(false);
		txtFmmCalcu.setValue(selectedTecnologiaTratamientoAguaSediprima.getFmmCalcu());
		txtFmmCalcu.setDisabled(false);

			/*
			 * txtApccsediColiformesFecalesPercapitaUfchabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getApccsediColiformesFecalesPercapitaUfchabdia());
			 * txtApccsediColiformesFecalesPercapitaUfchabdia.setDisabled(false);
			 * txtApccsediDbo5PercapitaKghabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getApccsediDbo5PercapitaKghabdia()
			 * ); txtApccsediDbo5PercapitaKghabdia.setDisabled(false);
			 * txtApccsediDqoPercapitaKghabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getApccsediDqoPercapitaKghabdia())
			 * ; txtApccsediDqoPercapitaKghabdia.setDisabled(false);
			 * txtApccsediEColiPercapitaUfchabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getApccsediEColiPercapitaUfchabdia
			 * ()); txtApccsediEColiPercapitaUfchabdia.setDisabled(false);
			 * txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getApccsediHuevosDeHelmintosPercapitaHuevoshabdia());
			 * txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia.setDisabled(false);
			 * txtApccsediNitrogenoTotalPercapitaKghabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getApccsediNitrogenoTotalPercapitaKghabdia());
			 * txtApccsediNitrogenoTotalPercapitaKghabdia.setDisabled(false);
			 * txtApccsediSstPercapitaKghabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getApccsediSstPercapitaKghabdia())
			 * ; txtApccsediSstPercapitaKghabdia.setDisabled(false);
			 * txtApccsediSulfatosPercapitaKghabdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getApccsediSulfatosPercapitaKghabdia());
			 * txtApccsediSulfatosPercapitaKghabdia.setDisabled(false);
			 */
		
		
		txtApdcColiformesFecalesPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcColiformesFecalesPercapitaUfchabdia());
		txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
		txtApdcDbo5PercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcDbo5PercapitaKghabdia());
		txtApdcDbo5PercapitaKghabdia.setDisabled(false);
		txtApdcDqoPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcDqoPercapitaKghabdia());
		txtApdcDqoPercapitaKghabdia.setDisabled(false);
		txtApdcEcoliPercapitaUfchabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcEcoliPercapitaUfchabdia());
		txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
		txtApdcHuevosHelmintosPercapitaHuevosl.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcHuevosHelmintosPercapitaHuevosl());
		txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
		txtApdcNitrogenoTotalPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcNitrogenoTotalPercapitaKghabdia());
		txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
		txtApdcSstPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcSstPercapitaKghabdia());
		txtApdcSstPercapitaKghabdia.setDisabled(false);
		txtApdcSulfatosPercapitaKghabdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getApdcSulfatosPercapitaKghabdia());
		txtApdcSulfatosPercapitaKghabdia.setDisabled(false);
		txtCalsediAlturaUtil.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediAlturaUtil());
		txtCalsediAlturaUtil.setDisabled(false);
		txtCalsediAreaUnidad.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediAreaUnidad());
		txtCalsediAreaUnidad.setDisabled(false);
		txtCalsediCaudalPorUnidad.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediCaudalPorUnidad());
		txtCalsediCaudalPorUnidad.setDisabled(false);
		txtCalsediRemdbo5.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemdbo5());
		txtCalsediRemdbo5.setDisabled(false);
		txtCalsediRemdqo.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemdqo());
		txtCalsediRemdqo.setDisabled(false);
		txtCalsediRemocionColiformesFecales.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemocionColiformesFecales());
		txtCalsediRemocionColiformesFecales.setDisabled(false);
		txtCalsediRemocionEcoli.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemocionEcoli());
		txtCalsediRemocionEcoli.setDisabled(false);
		txtCalsediRemocionHuevosDeHelmintos.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemocionHuevosDeHelmintos());
		txtCalsediRemocionHuevosDeHelmintos.setDisabled(false);
		txtCalsediRemocionNitrogenoTotal.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemocionNitrogenoTotal());
		txtCalsediRemocionNitrogenoTotal.setDisabled(false);
		txtCalsediRemsst.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemsst());
		txtCalsediRemsst.setDisabled(false);
		txtCalsediRemsulfatos.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediRemsulfatos());
		txtCalsediRemsulfatos.setDisabled(false);
		txtCalsediSeccion.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediSeccion());
		txtCalsediSeccion.setDisabled(false);
		txtCalsediTiempoDeRetencion.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediTiempoDeRetencion());
		txtCalsediTiempoDeRetencion.setDisabled(false);
		txtCalsediVolumen.setValue(selectedTecnologiaTratamientoAguaSediprima.getCalsediVolumen());
		txtCalsediVolumen.setDisabled(false);
		txtCcddDbo5AfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getCcddDbo5AfluenteKgdia());
		txtCcddDbo5AfluenteKgdia.setDisabled(false);
		txtCcddDqoAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getCcddDqoAfluenteKgdia());
		txtCcddDqoAfluenteKgdia.setDisabled(false);
		txtCcddSstAfluenteKgdia.setValue(selectedTecnologiaTratamientoAguaSediprima.getCcddSstAfluenteKgdia());
		txtCcddSstAfluenteKgdia.setDisabled(false);
		txtCcddTaTemperaturaAmbienteoc.setValue(selectedTecnologiaTratamientoAguaSediprima.getCcddTaTemperaturaAmbienteoc());
		txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
		txtCcddTitemperaturaAfluenteoc.setValue(selectedTecnologiaTratamientoAguaSediprima.getCcddTitemperaturaAfluenteoc());
		txtCcddTitemperaturaAfluenteoc.setDisabled(false);
			/*
			 * txtCcdsediDbo5AfluenteKgdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCcdsediDbo5AfluenteKgdia());
			 * txtCcdsediDbo5AfluenteKgdia.setDisabled(false);
			 * txtCcdsediDqoAfluenteKgdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCcdsediDqoAfluenteKgdia());
			 * txtCcdsediDqoAfluenteKgdia.setDisabled(false);
			 * txtCcdsediSstAfluenteKgdia.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCcdsediSstAfluenteKgdia());
			 * txtCcdsediSstAfluenteKgdia.setDisabled(false);
			 * txtCcdsediTaTemperaturaAmbienteOc.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCcdsediTaTemperaturaAmbienteOc(
			 * )); txtCcdsediTaTemperaturaAmbienteOc.setDisabled(false);
			 * txtCcdsediTiTemperaturaAfluenteOc.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCcdsediTiTemperaturaAfluenteOc(
			 * )); txtCcdsediTiTemperaturaAfluenteOc.setDisabled(false);
			 */
		txtCdaColiformesFecalesUfc100ml.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaColiformesFecalesUfc100ml());
		txtCdaColiformesFecalesUfc100ml.setDisabled(false);
		txtCdaDbomgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaDbomgl());
		txtCdaDbomgl.setDisabled(false);
		txtCdaDqomlg.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaDqomlg());
		txtCdaDqomlg.setDisabled(false);
		txtCdaEcoliUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaEcoliUfc100Ml());
		txtCdaEcoliUfc100Ml.setDisabled(false);
		txtCdaHuevosDeHelmintosHuevoslitro.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaHuevosDeHelmintosHuevoslitro());
		txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
		txtCdaNitrogenoTotalmgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaNitrogenoTotalmgl());
		txtCdaNitrogenoTotalmgl.setDisabled(false);
		txtCdaPh.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaPh());
		txtCdaPh.setDisabled(false);
		txtCdaSstmgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaSstmgl());
		txtCdaSstmgl.setDisabled(false);
		txtCdaSulfatosmgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaSulfatosmgl());
		txtCdaSulfatosmgl.setDisabled(false);
		txtCdaTemperatura.setValue(selectedTecnologiaTratamientoAguaSediprima.getCdaTemperatura());
		txtCdaTemperatura.setDisabled(false);
			/*
			 * txtCdasediColiformesFecalesUfc100Ml.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediColiformesFecalesUfc100Ml());
			 * txtCdasediColiformesFecalesUfc100Ml.setDisabled(false);
			 * txtCdasediDboMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediDboMgl()); txtCdasediDboMgl.setDisabled(false);
			 * txtCdasediDqoMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediDqoMgl()); txtCdasediDqoMgl.setDisabled(false);
			 * txtCdasediEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediEColiUfc100Ml()); txtCdasediEColiUfc100Ml.setDisabled(false);
			 * txtCdasediHuevosDeHelmintosHuevosLitro.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediHuevosDeHelmintosHuevosLitro());
			 * txtCdasediHuevosDeHelmintosHuevosLitro.setDisabled(false);
			 * txtCdasediNitrogenoTotalMgl.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCdasediNitrogenoTotalMgl());
			 * txtCdasediNitrogenoTotalMgl.setDisabled(false);
			 * txtCdasediSstMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediSstMgl()); txtCdasediSstMgl.setDisabled(false);
			 * txtCdasediSulfatosMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.
			 * getCdasediSulfatosMgl()); txtCdasediSulfatosMgl.setDisabled(false);
			 */
			/*
			 * txtCdasediTemperaturaGradosC.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.getCdasediTemperaturaGradosC());
			 * txtCdasediTemperaturaGradosC.setDisabled(false);
			 * txtCheqsediCargaAplicadaParaCaudalMaximo.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getCheqsediCargaAplicadaParaCaudalMaximo());
			 * txtCheqsediCargaAplicadaParaCaudalMaximo.setDisabled(false);
			 * txtCheqsediCargaSobreVertederosParaCaudalMaximo.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getCheqsediCargaSobreVertederosParaCaudalMaximo());
			 * txtCheqsediCargaSobreVertederosParaCaudalMaximo.setDisabled(false);
			 * txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setValue(
			 * selectedTecnologiaTratamientoAguaSediprima.
			 * getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo());
			 * txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setDisabled(false);
			 */
		//txtCompania.setValue(selectedTecnologiaTratamientoAguaSediprima.getCompania());
		//txtCompania.setDisabled(false);
		txtCrisediAlturaM.setValue(selectedTecnologiaTratamientoAguaSediprima.getCrisediAlturaM());
		txtCrisediAlturaM.setDisabled(false);
		txtCrisediCargaSobreElVertederoM3mDia.setValue(selectedTecnologiaTratamientoAguaSediprima.getCrisediCargaSobreElVertederoM3mDia());
		txtCrisediCargaSobreElVertederoM3mDia.setDisabled(false);
		txtCrisediCargaSuperficialAplicadaM3m2d.setValue(selectedTecnologiaTratamientoAguaSediprima.getCrisediCargaSuperficialAplicadaM3m2d());
		txtCrisediCargaSuperficialAplicadaM3m2d.setDisabled(false);
		//txtCrisediNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaSediprima.getCrisediNumeroDeUnidades());
		//txtCrisediNumeroDeUnidades.setDisabled(false);
		txtCrisediTiempoDeRetencionMinimoHoras.setValue(selectedTecnologiaTratamientoAguaSediprima.getCrisediTiempoDeRetencionMinimoHoras());
		txtCrisediTiempoDeRetencionMinimoHoras.setDisabled(false);
		txtDdAniocenso.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdAniocenso());
		txtDdAniocenso.setDisabled(false);
		txtDdAreaComercial.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdAreaComercial());
		txtDdAreaComercial.setDisabled(false);
		txtDdAreaIndustrial.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdAreaIndustrial());
		txtDdAreaIndustrial.setDisabled(false);
		txtDdAreaInfiltracionHas.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdAreaInfiltracionHas());
		txtDdAreaInfiltracionHas.setDisabled(false);
		txtDdAreaInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdAreaInstitucionales());
		txtDdAreaInstitucionales.setDisabled(false);
		txtDdCaudalDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalDeAguasResidualesComerciales());
		txtDdCaudalDeAguasResidualesComerciales.setDisabled(false);
		txtDdCaudalDeAguasResidualesDomesticas.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalDeAguasResidualesDomesticas());
		txtDdCaudalDeAguasResidualesDomesticas.setDisabled(false);
		txtDdCaudalDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalDeAguasResidualesIndustriales());
		txtDdCaudalDeAguasResidualesIndustriales.setDisabled(false);
		txtDdCaudalDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalDeAguasResidualesInstitucionales());
		txtDdCaudalDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdCaudalDeInfiltracionLs.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalDeInfiltracionLs());
		txtDdCaudalDeInfiltracionLs.setDisabled(false);
		txtDdCaudalTotalDeAguasResiduales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCaudalTotalDeAguasResiduales());
		txtDdCaudalTotalDeAguasResiduales.setDisabled(false);
		txtDdCenso2018.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCenso2018());
		txtDdCenso2018.setDisabled(false);
		txtDdCoberturaDeAlcantarillado.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdCoberturaDeAlcantarillado());
		txtDdCoberturaDeAlcantarillado.setDisabled(false);
		txtDdDotacionNeta.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdDotacionNeta());
		txtDdDotacionNeta.setDisabled(false);
		txtDdFactorDeRetorno.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdFactorDeRetorno());
		txtDdFactorDeRetorno.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesComerciales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdFactorProduccionDeAguasResidualesComerciales());
		txtDdFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesIndustriales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdFactorProduccionDeAguasResidualesIndustriales());
		txtDdFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdFactorProduccionDeAguasResidualesInstitucionales());
		txtDdFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		txtDdInfiltracionLshas.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdInfiltracionLshas());
		txtDdInfiltracionLshas.setDisabled(false);
		txtDdMunicipio.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdMunicipio());
		txtDdMunicipio.setDisabled(false);
		txtDdNumeroDeHabitantesPorVivienda.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdNumeroDeHabitantesPorVivienda());
		txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
		txtDdNumeroDeUsuarios.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdNumeroDeUsuarios());
		txtDdNumeroDeUsuarios.setDisabled(false);
		txtDdPeriodoDeDisenio.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdPeriodoDeDisenio());
		txtDdPeriodoDeDisenio.setDisabled(false);
		txtDdPlanta.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdPlanta());
		txtDdPlanta.setDisabled(false);
		txtDdPoblacionActual.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdPoblacionActual());
		txtDdPoblacionActual.setDisabled(false);
		txtDdPoblacionEsperada.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdPoblacionEsperada());
		txtDdPoblacionEsperada.setDisabled(false);
		txtDdQmedioLs.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdQmedioLs());
		txtDdQmedioLs.setDisabled(false);
		txtDdTasaGeometrica.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdTasaGeometrica());
		txtDdTasaGeometrica.setDisabled(false);
		//txtDdcCaudalDeCadaReactor.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcCaudalDeCadaReactor());
		//txtDdcCaudalDeCadaReactor.setDisabled(false);
		txtDdcCaudalDeDiseniols.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcCaudalDeDiseniols());
		txtDdcCaudalDeDiseniols.setDisabled(false);
		txtDdcCaudalMaximols.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcCaudalMaximols());
		txtDdcCaudalMaximols.setDisabled(false);
		txtDdcCaudalMediols.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcCaudalMediols());
		txtDdcCaudalMediols.setDisabled(false);
		txtDdcDboMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcDboMgl());
		txtDdcDboMgl.setDisabled(false);
		txtDdcDqoMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcDqoMgl());
		txtDdcDqoMgl.setDisabled(false);
		txtDdcNumeroDeUnidades.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcNumeroDeUnidades());
		txtDdcNumeroDeUnidades.setDisabled(false);
		txtDdcSstMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getDdcSstMgl());
		txtDdcSstMgl.setDisabled(false);
		txtDscsediAlturaDeExcavacionM.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediAlturaDeExcavacionM());
		txtDscsediAlturaDeExcavacionM.setDisabled(false);
		txtDscsediAlturaTotalM.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediAlturaTotalM());
		txtDscsediAlturaTotalM.setDisabled(false);
		txtDscsediAlturaUtil.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediAlturaUtil());
		txtDscsediAlturaUtil.setDisabled(false);
		txtDscsediDiametroM.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediDiametroM());
		txtDscsediDiametroM.setDisabled(false);
		txtDscsediEspesorDeMurosM.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediEspesorDeMurosM());
		txtDscsediEspesorDeMurosM.setDisabled(false);
		txtDscsediEspesorLosaM.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediEspesorLosaM());
		txtDscsediEspesorLosaM.setDisabled(false);
		txtDscsediL1M.setValue(selectedTecnologiaTratamientoAguaSediprima.getDscsediL1M());
		txtDscsediL1M.setDisabled(false);
		txtEstado.setValue("A");
		txtEstado.setDisabled(false);
		// txtFechaCreacion.setValue(selectedTecnologiaTratamientoAguaSediprima.getFechaCreacion());
		// txtFechaCreacion.setDisabled(false);
		txtFechaModificacion.setValue(date);
		txtFechaModificacion.setDisabled(false);
		txtRemosediColiformesFecalesUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediColiformesFecalesUfc100Ml());
		txtRemosediColiformesFecalesUfc100Ml.setDisabled(false);
		txtRemosediDbo5EfluenteMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediDbo5EfluenteMgl());
		txtRemosediDbo5EfluenteMgl.setDisabled(false);
		txtRemosediDqoEfluenteMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediDqoEfluenteMgl());
		txtRemosediDqoEfluenteMgl.setDisabled(false);
		txtRemosediEColiUfc100Ml.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediEColiUfc100Ml());
		txtRemosediEColiUfc100Ml.setDisabled(false);
		txtRemosediHuevosDeHelmintosHuevosl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediHuevosDeHelmintosHuevosl());
		txtRemosediHuevosDeHelmintosHuevosl.setDisabled(false);
		txtRemosediNitrogenoTotalMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediNitrogenoTotalMgl());
		txtRemosediNitrogenoTotalMgl.setDisabled(false);
		txtRemosediSstEfluenteMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediSstEfluenteMgl());
		txtRemosediSstEfluenteMgl.setDisabled(false);
		txtRemosediSulfatosEfluenteMgl.setValue(selectedTecnologiaTratamientoAguaSediprima.getRemosediSulfatosEfluenteMgl());
		txtRemosediSulfatosEfluenteMgl.setDisabled(false);
		txtSubtotalCostoOcv.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcv());
		txtSubtotalCostoOcv.setDisabled(false);
		txtSubtotalCostoOcvAdministracion.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcvAdministracion());
		txtSubtotalCostoOcvAdministracion.setDisabled(false);
		txtSubtotalCostoOcvImprevistos.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcvImprevistos());
		txtSubtotalCostoOcvImprevistos.setDisabled(false);
		txtSubtotalCostoOcvIvaEquipos.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcvIvaEquipos());
		txtSubtotalCostoOcvIvaEquipos.setDisabled(false);
		txtSubtotalCostoOcvIvaSobreUtilidad.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcvIvaSobreUtilidad());
		txtSubtotalCostoOcvIvaSobreUtilidad.setDisabled(false);
		txtSubtotalCostoOcvUtilidad.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalCostoOcvUtilidad());
		txtSubtotalCostoOcvUtilidad.setDisabled(false);
		txtSubtotalRecursos.setValue(selectedTecnologiaTratamientoAguaSediprima.getSubtotalRecursos());
		txtSubtotalRecursos.setDisabled(false);
		txtTipoTecnologia.setValue(selectedTecnologiaTratamientoAguaSediprima.getTipoTecnologia());
		txtTipoTecnologia.setDisabled(false);
		txtTotalCostoOcvPrimerAnio.setValue(selectedTecnologiaTratamientoAguaSediprima.getTotalCostoOcvPrimerAnio());
		txtTotalCostoOcvPrimerAnio.setDisabled(false);
		txtTotalCostoOcvPrimerProyectado.setValue(selectedTecnologiaTratamientoAguaSediprima.getTotalCostoOcvPrimerProyectado());
		txtTotalCostoOcvPrimerProyectado.setDisabled(false);
		txtUsuarioDigitacion.setValue(selectedTecnologiaTratamientoAguaSediprima.getUsuarioDigitacion());
		txtUsuarioDigitacion.setDisabled(false);
		txtTecnologiaTratamientoAguaId.setValue(selectedTecnologiaTratamientoAguaSediprima.getTecnologiaTratamientoAguaId());
		txtTecnologiaTratamientoAguaId.setDisabled(true);
		dataDetalle = null;
		dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(selectedTecnologiaTratamientoAguaSediprima.getTecnologiaTratamientoAguaId());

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
			if ((selectedTecnologiaTratamientoAguaSediprima == null) && (entity == null)) {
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
			entity = new TecnologiaTratamientoAguaSediprima();

			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setEstado("A");
			entity.setFechaCreacion(date);

			entity.setAlternativastaid(FacesUtils.checkLong(alternativaStdId));
			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));

			entity.setApccsediColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApccsediColiformesFecalesPercapitaUfchabdia));
			entity.setApccsediDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDbo5PercapitaKghabdia));
			entity.setApccsediDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDqoPercapitaKghabdia));
			entity.setApccsediEColiPercapitaUfchabdia(FacesUtils.checkDouble(txtApccsediEColiPercapitaUfchabdia));
			entity.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
					FacesUtils.checkDouble(txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia));
			entity.setApccsediNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApccsediNitrogenoTotalPercapitaKghabdia));
			entity.setApccsediSstPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSstPercapitaKghabdia));
			entity.setApccsediSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSulfatosPercapitaKghabdia));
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
			entity.setCalsediAlturaUtil(FacesUtils.checkDouble(txtCalsediAlturaUtil));
			entity.setCalsediAreaUnidad(FacesUtils.checkDouble(txtCalsediAreaUnidad));
			entity.setCalsediCaudalPorUnidad(FacesUtils.checkDouble(txtCalsediCaudalPorUnidad));
			entity.setCalsediRemdbo5(FacesUtils.checkDouble(txtCalsediRemdbo5));
			entity.setCalsediRemdqo(FacesUtils.checkDouble(txtCalsediRemdqo));
			entity.setCalsediRemocionColiformesFecales(FacesUtils.checkDouble(txtCalsediRemocionColiformesFecales));
			entity.setCalsediRemocionEcoli(FacesUtils.checkDouble(txtCalsediRemocionEcoli));
			entity.setCalsediRemocionHuevosDeHelmintos(FacesUtils.checkDouble(txtCalsediRemocionHuevosDeHelmintos));
			entity.setCalsediRemocionNitrogenoTotal(FacesUtils.checkDouble(txtCalsediRemocionNitrogenoTotal));
			entity.setCalsediRemsst(FacesUtils.checkDouble(txtCalsediRemsst));
			entity.setCalsediRemsulfatos(FacesUtils.checkDouble(txtCalsediRemsulfatos));
			entity.setCalsediSeccion(FacesUtils.checkString(txtCalsediSeccion));
			entity.setCalsediTiempoDeRetencion(FacesUtils.checkDouble(txtCalsediTiempoDeRetencion));
			entity.setCalsediVolumen(FacesUtils.checkDouble(txtCalsediVolumen));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entity.setCcdsediDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcdsediDbo5AfluenteKgdia));
			entity.setCcdsediDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcdsediDqoAfluenteKgdia));
			entity.setCcdsediSstAfluenteKgdia(FacesUtils.checkDouble(txtCcdsediSstAfluenteKgdia));
			entity.setCcdsediTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtCcdsediTaTemperaturaAmbienteOc));
			entity.setCcdsediTiTemperaturaAfluenteOc(FacesUtils.checkDouble(txtCcdsediTiTemperaturaAfluenteOc));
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
			entity.setCdasediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtCdasediColiformesFecalesUfc100Ml));
			entity.setCdasediDboMgl(FacesUtils.checkDouble(txtCdasediDboMgl));
			entity.setCdasediDqoMgl(FacesUtils.checkDouble(txtCdasediDqoMgl));
			entity.setCdasediEColiUfc100Ml(FacesUtils.checkDouble(txtCdasediEColiUfc100Ml));
			entity.setCdasediHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtCdasediHuevosDeHelmintosHuevosLitro));
			entity.setCdasediNitrogenoTotalMgl(FacesUtils.checkDouble(txtCdasediNitrogenoTotalMgl));
			entity.setCdasediSstMgl(FacesUtils.checkDouble(txtCdasediSstMgl));
			entity.setCdasediSulfatosMgl(FacesUtils.checkDouble(txtCdasediSulfatosMgl));
			entity.setCdasediTemperaturaGradosC(FacesUtils.checkDouble(txtCdasediTemperaturaGradosC));
			entity.setCheqsediCargaAplicadaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaAplicadaParaCaudalMaximo));
			entity.setCheqsediCargaSobreVertederosParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaSobreVertederosParaCaudalMaximo));
			entity.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo));
			// entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setCrisediAlturaM(FacesUtils.checkDouble(txtCrisediAlturaM));
			entity.setCrisediCargaSobreElVertederoM3mDia(FacesUtils.checkDouble(txtCrisediCargaSobreElVertederoM3mDia));
			entity.setCrisediCargaSuperficialAplicadaM3m2d(
					FacesUtils.checkDouble(txtCrisediCargaSuperficialAplicadaM3m2d));
			entity.setCrisediNumeroDeUnidades(FacesUtils.checkDouble(txtCrisediNumeroDeUnidades));
			entity.setCrisediTiempoDeRetencionMinimoHoras(
					FacesUtils.checkDouble(txtCrisediTiempoDeRetencionMinimoHoras));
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
			entity.setDscsediAlturaDeExcavacionM(FacesUtils.checkDouble(txtDscsediAlturaDeExcavacionM));
			entity.setDscsediAlturaTotalM(FacesUtils.checkDouble(txtDscsediAlturaTotalM));
			entity.setDscsediAlturaUtil(FacesUtils.checkDouble(txtDscsediAlturaUtil));
			entity.setDscsediDiametroM(FacesUtils.checkDouble(txtDscsediDiametroM));
			entity.setDscsediEspesorDeMurosM(FacesUtils.checkDouble(txtDscsediEspesorDeMurosM));
			entity.setDscsediEspesorLosaM(FacesUtils.checkDouble(txtDscsediEspesorLosaM));
			entity.setDscsediL1M(FacesUtils.checkDouble(txtDscsediL1M));
			// entity.setEstado(FacesUtils.checkString(txtEstado));
			// entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setRemosediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtRemosediColiformesFecalesUfc100Ml));
			entity.setRemosediDbo5EfluenteMgl(FacesUtils.checkDouble(txtRemosediDbo5EfluenteMgl));
			entity.setRemosediDqoEfluenteMgl(FacesUtils.checkDouble(txtRemosediDqoEfluenteMgl));
			entity.setRemosediEColiUfc100Ml(FacesUtils.checkDouble(txtRemosediEColiUfc100Ml));
			entity.setRemosediHuevosDeHelmintosHuevosl(FacesUtils.checkDouble(txtRemosediHuevosDeHelmintosHuevosl));
			entity.setRemosediNitrogenoTotalMgl(FacesUtils.checkDouble(txtRemosediNitrogenoTotalMgl));
			entity.setRemosediSstEfluenteMgl(FacesUtils.checkDouble(txtRemosediSstEfluenteMgl));
			entity.setRemosediSulfatosEfluenteMgl(FacesUtils.checkDouble(txtRemosediSulfatosEfluenteMgl));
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
			// entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.saveTecnologiaTratamientoAguaSediprima(entity,dataDetalle);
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
						selectedTecnologiaTratamientoAguaSediprima.getTecnologiaTratamientoAguaId());
				entity = businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);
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

			entity.setApccsediColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApccsediColiformesFecalesPercapitaUfchabdia));
			entity.setApccsediDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDbo5PercapitaKghabdia));
			entity.setApccsediDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDqoPercapitaKghabdia));
			entity.setApccsediEColiPercapitaUfchabdia(FacesUtils.checkDouble(txtApccsediEColiPercapitaUfchabdia));
			entity.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
					FacesUtils.checkDouble(txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia));
			entity.setApccsediNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApccsediNitrogenoTotalPercapitaKghabdia));
			entity.setApccsediSstPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSstPercapitaKghabdia));
			entity.setApccsediSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSulfatosPercapitaKghabdia));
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
			entity.setCalsediAlturaUtil(FacesUtils.checkDouble(txtCalsediAlturaUtil));
			entity.setCalsediAreaUnidad(FacesUtils.checkDouble(txtCalsediAreaUnidad));
			entity.setCalsediCaudalPorUnidad(FacesUtils.checkDouble(txtCalsediCaudalPorUnidad));
			entity.setCalsediRemdbo5(FacesUtils.checkDouble(txtCalsediRemdbo5));
			entity.setCalsediRemdqo(FacesUtils.checkDouble(txtCalsediRemdqo));
			entity.setCalsediRemocionColiformesFecales(FacesUtils.checkDouble(txtCalsediRemocionColiformesFecales));
			entity.setCalsediRemocionEcoli(FacesUtils.checkDouble(txtCalsediRemocionEcoli));
			entity.setCalsediRemocionHuevosDeHelmintos(FacesUtils.checkDouble(txtCalsediRemocionHuevosDeHelmintos));
			entity.setCalsediRemocionNitrogenoTotal(FacesUtils.checkDouble(txtCalsediRemocionNitrogenoTotal));
			entity.setCalsediRemsst(FacesUtils.checkDouble(txtCalsediRemsst));
			entity.setCalsediRemsulfatos(FacesUtils.checkDouble(txtCalsediRemsulfatos));
			entity.setCalsediSeccion(FacesUtils.checkString(txtCalsediSeccion));
			entity.setCalsediTiempoDeRetencion(FacesUtils.checkDouble(txtCalsediTiempoDeRetencion));
			entity.setCalsediVolumen(FacesUtils.checkDouble(txtCalsediVolumen));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entity.setCcdsediDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcdsediDbo5AfluenteKgdia));
			entity.setCcdsediDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcdsediDqoAfluenteKgdia));
			entity.setCcdsediSstAfluenteKgdia(FacesUtils.checkDouble(txtCcdsediSstAfluenteKgdia));
			entity.setCcdsediTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtCcdsediTaTemperaturaAmbienteOc));
			entity.setCcdsediTiTemperaturaAfluenteOc(FacesUtils.checkDouble(txtCcdsediTiTemperaturaAfluenteOc));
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
			entity.setCdasediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtCdasediColiformesFecalesUfc100Ml));
			entity.setCdasediDboMgl(FacesUtils.checkDouble(txtCdasediDboMgl));
			entity.setCdasediDqoMgl(FacesUtils.checkDouble(txtCdasediDqoMgl));
			entity.setCdasediEColiUfc100Ml(FacesUtils.checkDouble(txtCdasediEColiUfc100Ml));
			entity.setCdasediHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtCdasediHuevosDeHelmintosHuevosLitro));
			entity.setCdasediNitrogenoTotalMgl(FacesUtils.checkDouble(txtCdasediNitrogenoTotalMgl));
			entity.setCdasediSstMgl(FacesUtils.checkDouble(txtCdasediSstMgl));
			entity.setCdasediSulfatosMgl(FacesUtils.checkDouble(txtCdasediSulfatosMgl));
			entity.setCdasediTemperaturaGradosC(FacesUtils.checkDouble(txtCdasediTemperaturaGradosC));
			entity.setCheqsediCargaAplicadaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaAplicadaParaCaudalMaximo));
			entity.setCheqsediCargaSobreVertederosParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaSobreVertederosParaCaudalMaximo));
			entity.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo));
			entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setCrisediAlturaM(FacesUtils.checkDouble(txtCrisediAlturaM));
			entity.setCrisediCargaSobreElVertederoM3mDia(FacesUtils.checkDouble(txtCrisediCargaSobreElVertederoM3mDia));
			entity.setCrisediCargaSuperficialAplicadaM3m2d(
					FacesUtils.checkDouble(txtCrisediCargaSuperficialAplicadaM3m2d));
			entity.setCrisediNumeroDeUnidades(FacesUtils.checkDouble(txtCrisediNumeroDeUnidades));
			entity.setCrisediTiempoDeRetencionMinimoHoras(
					FacesUtils.checkDouble(txtCrisediTiempoDeRetencionMinimoHoras));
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
			entity.setDscsediAlturaDeExcavacionM(FacesUtils.checkDouble(txtDscsediAlturaDeExcavacionM));
			entity.setDscsediAlturaTotalM(FacesUtils.checkDouble(txtDscsediAlturaTotalM));
			entity.setDscsediAlturaUtil(FacesUtils.checkDouble(txtDscsediAlturaUtil));
			entity.setDscsediDiametroM(FacesUtils.checkDouble(txtDscsediDiametroM));
			entity.setDscsediEspesorDeMurosM(FacesUtils.checkDouble(txtDscsediEspesorDeMurosM));
			entity.setDscsediEspesorLosaM(FacesUtils.checkDouble(txtDscsediEspesorLosaM));
			entity.setDscsediL1M(FacesUtils.checkDouble(txtDscsediL1M));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setRemosediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtRemosediColiformesFecalesUfc100Ml));
			entity.setRemosediDbo5EfluenteMgl(FacesUtils.checkDouble(txtRemosediDbo5EfluenteMgl));
			entity.setRemosediDqoEfluenteMgl(FacesUtils.checkDouble(txtRemosediDqoEfluenteMgl));
			entity.setRemosediEColiUfc100Ml(FacesUtils.checkDouble(txtRemosediEColiUfc100Ml));
			entity.setRemosediHuevosDeHelmintosHuevosl(FacesUtils.checkDouble(txtRemosediHuevosDeHelmintosHuevosl));
			entity.setRemosediNitrogenoTotalMgl(FacesUtils.checkDouble(txtRemosediNitrogenoTotalMgl));
			entity.setRemosediSstEfluenteMgl(FacesUtils.checkDouble(txtRemosediSstEfluenteMgl));
			entity.setRemosediSulfatosEfluenteMgl(FacesUtils.checkDouble(txtRemosediSulfatosEfluenteMgl));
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
			businessDelegator2View.updateTecnologiaTratamientoAguaSediprima(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedTecnologiaTratamientoAguaSediprima = (TecnologiaTratamientoAguaSediprimaDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaSediprima"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaSediprima.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long tecnologiaTratamientoAguaId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			entity = businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteTecnologiaTratamientoAguaSediprima(entity);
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
			selectedTecnologiaTratamientoAguaSediprima = (TecnologiaTratamientoAguaSediprimaDTO) (evt.getComponent()
					.getAttributes().get("selectedTecnologiaTratamientoAguaSediprima"));

			Long tecnologiaTratamientoAguaId = new Long(
					selectedTecnologiaTratamientoAguaSediprima.getTecnologiaTratamientoAguaId());
			entity = businessDelegator2View.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);
			businessDelegator2View.deleteTecnologiaTratamientoAguaSediprima(entity);
			data.remove(selectedTecnologiaTratamientoAguaSediprima);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(Double apccsediColiformesFecalesPercapitaUfchabdia,
			Double apccsediDbo5PercapitaKghabdia, Double apccsediDqoPercapitaKghabdia,
			Double apccsediEColiPercapitaUfchabdia, Double apccsediHuevosDeHelmintosPercapitaHuevoshabdia,
			Double apccsediNitrogenoTotalPercapitaKghabdia, Double apccsediSstPercapitaKghabdia,
			Double apccsediSulfatosPercapitaKghabdia, Double apdcColiformesFecalesPercapitaUfchabdia,
			Double apdcDbo5PercapitaKghabdia, Double apdcDqoPercapitaKghabdia, Double apdcEcoliPercapitaUfchabdia,
			Double apdcHuevosHelmintosPercapitaHuevosl, Double apdcNitrogenoTotalPercapitaKghabdia,
			Double apdcSstPercapitaKghabdia, Double apdcSulfatosPercapitaKghabdia, Double calsediAlturaUtil,
			Double calsediAreaUnidad, Double calsediCaudalPorUnidad, Double calsediRemdbo5, Double calsediRemdqo,
			Double calsediRemocionColiformesFecales, Double calsediRemocionEcoli,
			Double calsediRemocionHuevosDeHelmintos, Double calsediRemocionNitrogenoTotal, Double calsediRemsst,
			Double calsediRemsulfatos, String calsediSeccion, Double calsediTiempoDeRetencion, Double calsediVolumen,
			Double ccddDbo5AfluenteKgdia, Double ccddDqoAfluenteKgdia, Double ccddSstAfluenteKgdia,
			Double ccddTaTemperaturaAmbienteoc, Double ccddTitemperaturaAfluenteoc, Double ccdsediDbo5AfluenteKgdia,
			Double ccdsediDqoAfluenteKgdia, Double ccdsediSstAfluenteKgdia, Double ccdsediTaTemperaturaAmbienteOc,
			Double ccdsediTiTemperaturaAfluenteOc, Double cdaColiformesFecalesUfc100ml, Double cdaDbomgl,
			Double cdaDqomlg, Double cdaEcoliUfc100Ml, Double cdaHuevosDeHelmintosHuevoslitro,
			Double cdaNitrogenoTotalmgl, Double cdaPh, Double cdaSstmgl, Double cdaSulfatosmgl, Double cdaTemperatura,
			Double cdasediColiformesFecalesUfc100Ml, Double cdasediDboMgl, Double cdasediDqoMgl,
			Double cdasediEColiUfc100Ml, Double cdasediHuevosDeHelmintosHuevosLitro, Double cdasediNitrogenoTotalMgl,
			Double cdasediSstMgl, Double cdasediSulfatosMgl, Double cdasediTemperaturaGradosC,
			String cheqsediCargaAplicadaParaCaudalMaximo, String cheqsediCargaSobreVertederosParaCaudalMaximo,
			String cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo, Long compania, Double crisediAlturaM,
			Double crisediCargaSobreElVertederoM3mDia, Double crisediCargaSuperficialAplicadaM3m2d,
			Double crisediNumeroDeUnidades, Double crisediTiempoDeRetencionMinimoHoras, Double ddAniocenso,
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
			Double ddcNumeroDeUnidades, Double ddcSstMgl, Double dscsediAlturaDeExcavacionM, Double dscsediAlturaTotalM,
			Double dscsediAlturaUtil, Double dscsediDiametroM, Double dscsediEspesorDeMurosM,
			Double dscsediEspesorLosaM, Double dscsediL1M, String estado, Date fechaCreacion, Date fechaModificacion,
			Double remosediColiformesFecalesUfc100Ml, Double remosediDbo5EfluenteMgl, Double remosediDqoEfluenteMgl,
			Double remosediEColiUfc100Ml, Double remosediHuevosDeHelmintosHuevosl, Double remosediNitrogenoTotalMgl,
			Double remosediSstEfluenteMgl, Double remosediSulfatosEfluenteMgl, Double subtotalCostoOcv,
			Double subtotalCostoOcvAdministracion, Double subtotalCostoOcvImprevistos,
			Double subtotalCostoOcvIvaEquipos, Double subtotalCostoOcvIvaSobreUtilidad, Double subtotalCostoOcvUtilidad,
			Double subtotalRecursos, Long tecnologiaTratamientoAguaId, String tipoTecnologia,
			Double totalCostoOcvPrimerAnio, Double totalCostoOcvPrimerProyectado, Long usuarioDigitacion, Double fmd,
			Double fmdCalcu, Double fmh, Double fmhCalcu, Double fmm, Double fmmCalcu, Double caudalMaximoDiario,
			Double caudalMaximoHorario, Double caudalMaximoMensual) throws Exception {
		try {

			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(caudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(caudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(caudalMaximoMensual));
			entity.setFmd(FacesUtils.checkDouble(fmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(fmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(fmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(fmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(fmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(fmmCalcu));

			entity.setApccsediColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(apccsediColiformesFecalesPercapitaUfchabdia));
			entity.setApccsediDbo5PercapitaKghabdia(FacesUtils.checkDouble(apccsediDbo5PercapitaKghabdia));
			entity.setApccsediDqoPercapitaKghabdia(FacesUtils.checkDouble(apccsediDqoPercapitaKghabdia));
			entity.setApccsediEColiPercapitaUfchabdia(FacesUtils.checkDouble(apccsediEColiPercapitaUfchabdia));
			entity.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
					FacesUtils.checkDouble(apccsediHuevosDeHelmintosPercapitaHuevoshabdia));
			entity.setApccsediNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(apccsediNitrogenoTotalPercapitaKghabdia));
			entity.setApccsediSstPercapitaKghabdia(FacesUtils.checkDouble(apccsediSstPercapitaKghabdia));
			entity.setApccsediSulfatosPercapitaKghabdia(FacesUtils.checkDouble(apccsediSulfatosPercapitaKghabdia));
			entity.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(apdcColiformesFecalesPercapitaUfchabdia));
			entity.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(apdcDbo5PercapitaKghabdia));
			entity.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(apdcDqoPercapitaKghabdia));
			entity.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(apdcEcoliPercapitaUfchabdia));
			entity.setApdcHuevosHelmintosPercapitaHuevosl(FacesUtils.checkDouble(apdcHuevosHelmintosPercapitaHuevosl));
			entity.setApdcNitrogenoTotalPercapitaKghabdia(FacesUtils.checkDouble(apdcNitrogenoTotalPercapitaKghabdia));
			entity.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(apdcSstPercapitaKghabdia));
			entity.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(apdcSulfatosPercapitaKghabdia));
			entity.setCalsediAlturaUtil(FacesUtils.checkDouble(calsediAlturaUtil));
			entity.setCalsediAreaUnidad(FacesUtils.checkDouble(calsediAreaUnidad));
			entity.setCalsediCaudalPorUnidad(FacesUtils.checkDouble(calsediCaudalPorUnidad));
			entity.setCalsediRemdbo5(FacesUtils.checkDouble(calsediRemdbo5));
			entity.setCalsediRemdqo(FacesUtils.checkDouble(calsediRemdqo));
			entity.setCalsediRemocionColiformesFecales(FacesUtils.checkDouble(calsediRemocionColiformesFecales));
			entity.setCalsediRemocionEcoli(FacesUtils.checkDouble(calsediRemocionEcoli));
			entity.setCalsediRemocionHuevosDeHelmintos(FacesUtils.checkDouble(calsediRemocionHuevosDeHelmintos));
			entity.setCalsediRemocionNitrogenoTotal(FacesUtils.checkDouble(calsediRemocionNitrogenoTotal));
			entity.setCalsediRemsst(FacesUtils.checkDouble(calsediRemsst));
			entity.setCalsediRemsulfatos(FacesUtils.checkDouble(calsediRemsulfatos));
			entity.setCalsediSeccion(FacesUtils.checkString(calsediSeccion));
			entity.setCalsediTiempoDeRetencion(FacesUtils.checkDouble(calsediTiempoDeRetencion));
			entity.setCalsediVolumen(FacesUtils.checkDouble(calsediVolumen));
			entity.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(ccddDbo5AfluenteKgdia));
			entity.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(ccddDqoAfluenteKgdia));
			entity.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(ccddSstAfluenteKgdia));
			entity.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(ccddTaTemperaturaAmbienteoc));
			entity.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(ccddTitemperaturaAfluenteoc));
			entity.setCcdsediDbo5AfluenteKgdia(FacesUtils.checkDouble(ccdsediDbo5AfluenteKgdia));
			entity.setCcdsediDqoAfluenteKgdia(FacesUtils.checkDouble(ccdsediDqoAfluenteKgdia));
			entity.setCcdsediSstAfluenteKgdia(FacesUtils.checkDouble(ccdsediSstAfluenteKgdia));
			entity.setCcdsediTaTemperaturaAmbienteOc(FacesUtils.checkDouble(ccdsediTaTemperaturaAmbienteOc));
			entity.setCcdsediTiTemperaturaAfluenteOc(FacesUtils.checkDouble(ccdsediTiTemperaturaAfluenteOc));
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
			entity.setCdasediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(cdasediColiformesFecalesUfc100Ml));
			entity.setCdasediDboMgl(FacesUtils.checkDouble(cdasediDboMgl));
			entity.setCdasediDqoMgl(FacesUtils.checkDouble(cdasediDqoMgl));
			entity.setCdasediEColiUfc100Ml(FacesUtils.checkDouble(cdasediEColiUfc100Ml));
			entity.setCdasediHuevosDeHelmintosHuevosLitro(FacesUtils.checkDouble(cdasediHuevosDeHelmintosHuevosLitro));
			entity.setCdasediNitrogenoTotalMgl(FacesUtils.checkDouble(cdasediNitrogenoTotalMgl));
			entity.setCdasediSstMgl(FacesUtils.checkDouble(cdasediSstMgl));
			entity.setCdasediSulfatosMgl(FacesUtils.checkDouble(cdasediSulfatosMgl));
			entity.setCdasediTemperaturaGradosC(FacesUtils.checkDouble(cdasediTemperaturaGradosC));
			entity.setCheqsediCargaAplicadaParaCaudalMaximo(
					FacesUtils.checkString(cheqsediCargaAplicadaParaCaudalMaximo));
			entity.setCheqsediCargaSobreVertederosParaCaudalMaximo(
					FacesUtils.checkString(cheqsediCargaSobreVertederosParaCaudalMaximo));
			entity.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
					FacesUtils.checkString(cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo));
			entity.setCompania(FacesUtils.checkLong(compania));
			entity.setCrisediAlturaM(FacesUtils.checkDouble(crisediAlturaM));
			entity.setCrisediCargaSobreElVertederoM3mDia(FacesUtils.checkDouble(crisediCargaSobreElVertederoM3mDia));
			entity.setCrisediCargaSuperficialAplicadaM3m2d(
					FacesUtils.checkDouble(crisediCargaSuperficialAplicadaM3m2d));
			entity.setCrisediNumeroDeUnidades(FacesUtils.checkDouble(crisediNumeroDeUnidades));
			entity.setCrisediTiempoDeRetencionMinimoHoras(FacesUtils.checkDouble(crisediTiempoDeRetencionMinimoHoras));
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
			entity.setDscsediAlturaDeExcavacionM(FacesUtils.checkDouble(dscsediAlturaDeExcavacionM));
			entity.setDscsediAlturaTotalM(FacesUtils.checkDouble(dscsediAlturaTotalM));
			entity.setDscsediAlturaUtil(FacesUtils.checkDouble(dscsediAlturaUtil));
			entity.setDscsediDiametroM(FacesUtils.checkDouble(dscsediDiametroM));
			entity.setDscsediEspesorDeMurosM(FacesUtils.checkDouble(dscsediEspesorDeMurosM));
			entity.setDscsediEspesorLosaM(FacesUtils.checkDouble(dscsediEspesorLosaM));
			entity.setDscsediL1M(FacesUtils.checkDouble(dscsediL1M));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setRemosediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(remosediColiformesFecalesUfc100Ml));
			entity.setRemosediDbo5EfluenteMgl(FacesUtils.checkDouble(remosediDbo5EfluenteMgl));
			entity.setRemosediDqoEfluenteMgl(FacesUtils.checkDouble(remosediDqoEfluenteMgl));
			entity.setRemosediEColiUfc100Ml(FacesUtils.checkDouble(remosediEColiUfc100Ml));
			entity.setRemosediHuevosDeHelmintosHuevosl(FacesUtils.checkDouble(remosediHuevosDeHelmintosHuevosl));
			entity.setRemosediNitrogenoTotalMgl(FacesUtils.checkDouble(remosediNitrogenoTotalMgl));
			entity.setRemosediSstEfluenteMgl(FacesUtils.checkDouble(remosediSstEfluenteMgl));
			entity.setRemosediSulfatosEfluenteMgl(FacesUtils.checkDouble(remosediSulfatosEfluenteMgl));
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
			businessDelegator2View.updateTecnologiaTratamientoAguaSediprima(entity,dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaSediprimaView").requestRender();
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
	
	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
	}

	public InputText getTxtApccsediColiformesFecalesPercapitaUfchabdia() {
		return txtApccsediColiformesFecalesPercapitaUfchabdia;
	}

	public void setTxtApccsediColiformesFecalesPercapitaUfchabdia(
			InputText txtApccsediColiformesFecalesPercapitaUfchabdia) {
		this.txtApccsediColiformesFecalesPercapitaUfchabdia = txtApccsediColiformesFecalesPercapitaUfchabdia;
	}

	public InputText getTxtApccsediDbo5PercapitaKghabdia() {
		return txtApccsediDbo5PercapitaKghabdia;
	}

	public void setTxtApccsediDbo5PercapitaKghabdia(InputText txtApccsediDbo5PercapitaKghabdia) {
		this.txtApccsediDbo5PercapitaKghabdia = txtApccsediDbo5PercapitaKghabdia;
	}

	public InputText getTxtApccsediDqoPercapitaKghabdia() {
		return txtApccsediDqoPercapitaKghabdia;
	}

	public void setTxtApccsediDqoPercapitaKghabdia(InputText txtApccsediDqoPercapitaKghabdia) {
		this.txtApccsediDqoPercapitaKghabdia = txtApccsediDqoPercapitaKghabdia;
	}

	public InputText getTxtApccsediEColiPercapitaUfchabdia() {
		return txtApccsediEColiPercapitaUfchabdia;
	}

	public void setTxtApccsediEColiPercapitaUfchabdia(InputText txtApccsediEColiPercapitaUfchabdia) {
		this.txtApccsediEColiPercapitaUfchabdia = txtApccsediEColiPercapitaUfchabdia;
	}

	public InputText getTxtApccsediHuevosDeHelmintosPercapitaHuevoshabdia() {
		return txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia;
	}

	public void setTxtApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
			InputText txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia) {
		this.txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia = txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia;
	}

	public InputText getTxtApccsediNitrogenoTotalPercapitaKghabdia() {
		return txtApccsediNitrogenoTotalPercapitaKghabdia;
	}

	public void setTxtApccsediNitrogenoTotalPercapitaKghabdia(InputText txtApccsediNitrogenoTotalPercapitaKghabdia) {
		this.txtApccsediNitrogenoTotalPercapitaKghabdia = txtApccsediNitrogenoTotalPercapitaKghabdia;
	}

	public InputText getTxtApccsediSstPercapitaKghabdia() {
		return txtApccsediSstPercapitaKghabdia;
	}

	public void setTxtApccsediSstPercapitaKghabdia(InputText txtApccsediSstPercapitaKghabdia) {
		this.txtApccsediSstPercapitaKghabdia = txtApccsediSstPercapitaKghabdia;
	}

	public InputText getTxtApccsediSulfatosPercapitaKghabdia() {
		return txtApccsediSulfatosPercapitaKghabdia;
	}

	public void setTxtApccsediSulfatosPercapitaKghabdia(InputText txtApccsediSulfatosPercapitaKghabdia) {
		this.txtApccsediSulfatosPercapitaKghabdia = txtApccsediSulfatosPercapitaKghabdia;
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

	public InputText getTxtCalsediAlturaUtil() {
		return txtCalsediAlturaUtil;
	}

	public void setTxtCalsediAlturaUtil(InputText txtCalsediAlturaUtil) {
		this.txtCalsediAlturaUtil = txtCalsediAlturaUtil;
	}

	public InputText getTxtCalsediAreaUnidad() {
		return txtCalsediAreaUnidad;
	}

	public void setTxtCalsediAreaUnidad(InputText txtCalsediAreaUnidad) {
		this.txtCalsediAreaUnidad = txtCalsediAreaUnidad;
	}

	public InputText getTxtCalsediCaudalPorUnidad() {
		return txtCalsediCaudalPorUnidad;
	}

	public void setTxtCalsediCaudalPorUnidad(InputText txtCalsediCaudalPorUnidad) {
		this.txtCalsediCaudalPorUnidad = txtCalsediCaudalPorUnidad;
	}

	public InputText getTxtCalsediRemdbo5() {
		return txtCalsediRemdbo5;
	}

	public void setTxtCalsediRemdbo5(InputText txtCalsediRemdbo5) {
		this.txtCalsediRemdbo5 = txtCalsediRemdbo5;
	}

	public InputText getTxtCalsediRemdqo() {
		return txtCalsediRemdqo;
	}

	public void setTxtCalsediRemdqo(InputText txtCalsediRemdqo) {
		this.txtCalsediRemdqo = txtCalsediRemdqo;
	}

	public InputText getTxtCalsediRemocionColiformesFecales() {
		return txtCalsediRemocionColiformesFecales;
	}

	public void setTxtCalsediRemocionColiformesFecales(InputText txtCalsediRemocionColiformesFecales) {
		this.txtCalsediRemocionColiformesFecales = txtCalsediRemocionColiformesFecales;
	}

	public InputText getTxtCalsediRemocionEcoli() {
		return txtCalsediRemocionEcoli;
	}

	public void setTxtCalsediRemocionEcoli(InputText txtCalsediRemocionEcoli) {
		this.txtCalsediRemocionEcoli = txtCalsediRemocionEcoli;
	}

	public InputText getTxtCalsediRemocionHuevosDeHelmintos() {
		return txtCalsediRemocionHuevosDeHelmintos;
	}

	public void setTxtCalsediRemocionHuevosDeHelmintos(InputText txtCalsediRemocionHuevosDeHelmintos) {
		this.txtCalsediRemocionHuevosDeHelmintos = txtCalsediRemocionHuevosDeHelmintos;
	}

	public InputText getTxtCalsediRemocionNitrogenoTotal() {
		return txtCalsediRemocionNitrogenoTotal;
	}

	public void setTxtCalsediRemocionNitrogenoTotal(InputText txtCalsediRemocionNitrogenoTotal) {
		this.txtCalsediRemocionNitrogenoTotal = txtCalsediRemocionNitrogenoTotal;
	}

	public InputText getTxtCalsediRemsst() {
		return txtCalsediRemsst;
	}

	public void setTxtCalsediRemsst(InputText txtCalsediRemsst) {
		this.txtCalsediRemsst = txtCalsediRemsst;
	}

	public InputText getTxtCalsediRemsulfatos() {
		return txtCalsediRemsulfatos;
	}

	public void setTxtCalsediRemsulfatos(InputText txtCalsediRemsulfatos) {
		this.txtCalsediRemsulfatos = txtCalsediRemsulfatos;
	}

	public SelectOneMenu getTxtCalsediSeccion() {
		return txtCalsediSeccion;
	}

	public void setTxtCalsediSeccion(SelectOneMenu txtCalsediSeccion) {
		this.txtCalsediSeccion = txtCalsediSeccion;
	}

	public InputText getTxtCalsediTiempoDeRetencion() {
		return txtCalsediTiempoDeRetencion;
	}

	public void setTxtCalsediTiempoDeRetencion(InputText txtCalsediTiempoDeRetencion) {
		this.txtCalsediTiempoDeRetencion = txtCalsediTiempoDeRetencion;
	}

	public InputText getTxtCalsediVolumen() {
		return txtCalsediVolumen;
	}

	public void setTxtCalsediVolumen(InputText txtCalsediVolumen) {
		this.txtCalsediVolumen = txtCalsediVolumen;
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

	public InputText getTxtCcdsediDbo5AfluenteKgdia() {
		return txtCcdsediDbo5AfluenteKgdia;
	}

	public void setTxtCcdsediDbo5AfluenteKgdia(InputText txtCcdsediDbo5AfluenteKgdia) {
		this.txtCcdsediDbo5AfluenteKgdia = txtCcdsediDbo5AfluenteKgdia;
	}

	public InputText getTxtCcdsediDqoAfluenteKgdia() {
		return txtCcdsediDqoAfluenteKgdia;
	}

	public void setTxtCcdsediDqoAfluenteKgdia(InputText txtCcdsediDqoAfluenteKgdia) {
		this.txtCcdsediDqoAfluenteKgdia = txtCcdsediDqoAfluenteKgdia;
	}

	public InputText getTxtCcdsediSstAfluenteKgdia() {
		return txtCcdsediSstAfluenteKgdia;
	}

	public void setTxtCcdsediSstAfluenteKgdia(InputText txtCcdsediSstAfluenteKgdia) {
		this.txtCcdsediSstAfluenteKgdia = txtCcdsediSstAfluenteKgdia;
	}

	public InputText getTxtCcdsediTaTemperaturaAmbienteOc() {
		return txtCcdsediTaTemperaturaAmbienteOc;
	}

	public void setTxtCcdsediTaTemperaturaAmbienteOc(InputText txtCcdsediTaTemperaturaAmbienteOc) {
		this.txtCcdsediTaTemperaturaAmbienteOc = txtCcdsediTaTemperaturaAmbienteOc;
	}

	public InputText getTxtCcdsediTiTemperaturaAfluenteOc() {
		return txtCcdsediTiTemperaturaAfluenteOc;
	}

	public void setTxtCcdsediTiTemperaturaAfluenteOc(InputText txtCcdsediTiTemperaturaAfluenteOc) {
		this.txtCcdsediTiTemperaturaAfluenteOc = txtCcdsediTiTemperaturaAfluenteOc;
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

	public InputText getTxtCdasediColiformesFecalesUfc100Ml() {
		return txtCdasediColiformesFecalesUfc100Ml;
	}

	public void setTxtCdasediColiformesFecalesUfc100Ml(InputText txtCdasediColiformesFecalesUfc100Ml) {
		this.txtCdasediColiformesFecalesUfc100Ml = txtCdasediColiformesFecalesUfc100Ml;
	}

	public InputText getTxtCdasediDboMgl() {
		return txtCdasediDboMgl;
	}

	public void setTxtCdasediDboMgl(InputText txtCdasediDboMgl) {
		this.txtCdasediDboMgl = txtCdasediDboMgl;
	}

	public InputText getTxtCdasediDqoMgl() {
		return txtCdasediDqoMgl;
	}

	public void setTxtCdasediDqoMgl(InputText txtCdasediDqoMgl) {
		this.txtCdasediDqoMgl = txtCdasediDqoMgl;
	}

	public InputText getTxtCdasediEColiUfc100Ml() {
		return txtCdasediEColiUfc100Ml;
	}

	public void setTxtCdasediEColiUfc100Ml(InputText txtCdasediEColiUfc100Ml) {
		this.txtCdasediEColiUfc100Ml = txtCdasediEColiUfc100Ml;
	}

	public InputText getTxtCdasediHuevosDeHelmintosHuevosLitro() {
		return txtCdasediHuevosDeHelmintosHuevosLitro;
	}

	public void setTxtCdasediHuevosDeHelmintosHuevosLitro(InputText txtCdasediHuevosDeHelmintosHuevosLitro) {
		this.txtCdasediHuevosDeHelmintosHuevosLitro = txtCdasediHuevosDeHelmintosHuevosLitro;
	}

	public InputText getTxtCdasediNitrogenoTotalMgl() {
		return txtCdasediNitrogenoTotalMgl;
	}

	public void setTxtCdasediNitrogenoTotalMgl(InputText txtCdasediNitrogenoTotalMgl) {
		this.txtCdasediNitrogenoTotalMgl = txtCdasediNitrogenoTotalMgl;
	}

	public InputText getTxtCdasediSstMgl() {
		return txtCdasediSstMgl;
	}

	public void setTxtCdasediSstMgl(InputText txtCdasediSstMgl) {
		this.txtCdasediSstMgl = txtCdasediSstMgl;
	}

	public InputText getTxtCdasediSulfatosMgl() {
		return txtCdasediSulfatosMgl;
	}

	public void setTxtCdasediSulfatosMgl(InputText txtCdasediSulfatosMgl) {
		this.txtCdasediSulfatosMgl = txtCdasediSulfatosMgl;
	}

	public InputText getTxtCdasediTemperaturaGradosC() {
		return txtCdasediTemperaturaGradosC;
	}

	public void setTxtCdasediTemperaturaGradosC(InputText txtCdasediTemperaturaGradosC) {
		this.txtCdasediTemperaturaGradosC = txtCdasediTemperaturaGradosC;
	}

	public InputText getTxtCheqsediCargaAplicadaParaCaudalMaximo() {
		return txtCheqsediCargaAplicadaParaCaudalMaximo;
	}

	public void setTxtCheqsediCargaAplicadaParaCaudalMaximo(InputText txtCheqsediCargaAplicadaParaCaudalMaximo) {
		this.txtCheqsediCargaAplicadaParaCaudalMaximo = txtCheqsediCargaAplicadaParaCaudalMaximo;
	}

	public InputText getTxtCheqsediCargaSobreVertederosParaCaudalMaximo() {
		return txtCheqsediCargaSobreVertederosParaCaudalMaximo;
	}

	public void setTxtCheqsediCargaSobreVertederosParaCaudalMaximo(
			InputText txtCheqsediCargaSobreVertederosParaCaudalMaximo) {
		this.txtCheqsediCargaSobreVertederosParaCaudalMaximo = txtCheqsediCargaSobreVertederosParaCaudalMaximo;
	}

	public InputText getTxtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo() {
		return txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
	}

	public void setTxtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
			InputText txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo) {
		this.txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo = txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtCrisediAlturaM() {
		return txtCrisediAlturaM;
	}

	public void setTxtCrisediAlturaM(InputText txtCrisediAlturaM) {
		this.txtCrisediAlturaM = txtCrisediAlturaM;
	}

	public InputText getTxtCrisediCargaSobreElVertederoM3mDia() {
		return txtCrisediCargaSobreElVertederoM3mDia;
	}

	public void setTxtCrisediCargaSobreElVertederoM3mDia(InputText txtCrisediCargaSobreElVertederoM3mDia) {
		this.txtCrisediCargaSobreElVertederoM3mDia = txtCrisediCargaSobreElVertederoM3mDia;
	}

	public InputText getTxtCrisediCargaSuperficialAplicadaM3m2d() {
		return txtCrisediCargaSuperficialAplicadaM3m2d;
	}

	public void setTxtCrisediCargaSuperficialAplicadaM3m2d(InputText txtCrisediCargaSuperficialAplicadaM3m2d) {
		this.txtCrisediCargaSuperficialAplicadaM3m2d = txtCrisediCargaSuperficialAplicadaM3m2d;
	}

	public InputText getTxtCrisediNumeroDeUnidades() {
		return txtCrisediNumeroDeUnidades;
	}

	public void setTxtCrisediNumeroDeUnidades(InputText txtCrisediNumeroDeUnidades) {
		this.txtCrisediNumeroDeUnidades = txtCrisediNumeroDeUnidades;
	}

	public InputText getTxtCrisediTiempoDeRetencionMinimoHoras() {
		return txtCrisediTiempoDeRetencionMinimoHoras;
	}

	public void setTxtCrisediTiempoDeRetencionMinimoHoras(InputText txtCrisediTiempoDeRetencionMinimoHoras) {
		this.txtCrisediTiempoDeRetencionMinimoHoras = txtCrisediTiempoDeRetencionMinimoHoras;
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
	
	public InputText getAlternativaStdId() {
		return alternativaStdId;
	}

	public void setAlternativaStdId(InputText alternativaStdId) {
		this.alternativaStdId = alternativaStdId;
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

	public InputText getTxtDscsediAlturaDeExcavacionM() {
		return txtDscsediAlturaDeExcavacionM;
	}

	public void setTxtDscsediAlturaDeExcavacionM(InputText txtDscsediAlturaDeExcavacionM) {
		this.txtDscsediAlturaDeExcavacionM = txtDscsediAlturaDeExcavacionM;
	}

	public InputText getTxtDscsediAlturaTotalM() {
		return txtDscsediAlturaTotalM;
	}

	public void setTxtDscsediAlturaTotalM(InputText txtDscsediAlturaTotalM) {
		this.txtDscsediAlturaTotalM = txtDscsediAlturaTotalM;
	}

	public InputText getTxtDscsediAlturaUtil() {
		return txtDscsediAlturaUtil;
	}

	public void setTxtDscsediAlturaUtil(InputText txtDscsediAlturaUtil) {
		this.txtDscsediAlturaUtil = txtDscsediAlturaUtil;
	}

	public InputText getTxtDscsediDiametroM() {
		return txtDscsediDiametroM;
	}

	public void setTxtDscsediDiametroM(InputText txtDscsediDiametroM) {
		this.txtDscsediDiametroM = txtDscsediDiametroM;
	}

	public InputText getTxtDscsediEspesorDeMurosM() {
		return txtDscsediEspesorDeMurosM;
	}

	public void setTxtDscsediEspesorDeMurosM(InputText txtDscsediEspesorDeMurosM) {
		this.txtDscsediEspesorDeMurosM = txtDscsediEspesorDeMurosM;
	}

	public InputText getTxtDscsediEspesorLosaM() {
		return txtDscsediEspesorLosaM;
	}

	public void setTxtDscsediEspesorLosaM(InputText txtDscsediEspesorLosaM) {
		this.txtDscsediEspesorLosaM = txtDscsediEspesorLosaM;
	}

	public InputText getTxtDscsediL1M() {
		return txtDscsediL1M;
	}

	public void setTxtDscsediL1M(InputText txtDscsediL1M) {
		this.txtDscsediL1M = txtDscsediL1M;
	}

	public InputText getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(InputText txtEstado) {
		this.txtEstado = txtEstado;
	}

	public InputText getTxtRemosediColiformesFecalesUfc100Ml() {
		return txtRemosediColiformesFecalesUfc100Ml;
	}

	public void setTxtRemosediColiformesFecalesUfc100Ml(InputText txtRemosediColiformesFecalesUfc100Ml) {
		this.txtRemosediColiformesFecalesUfc100Ml = txtRemosediColiformesFecalesUfc100Ml;
	}

	public InputText getTxtRemosediDbo5EfluenteMgl() {
		return txtRemosediDbo5EfluenteMgl;
	}

	public void setTxtRemosediDbo5EfluenteMgl(InputText txtRemosediDbo5EfluenteMgl) {
		this.txtRemosediDbo5EfluenteMgl = txtRemosediDbo5EfluenteMgl;
	}

	public InputText getTxtRemosediDqoEfluenteMgl() {
		return txtRemosediDqoEfluenteMgl;
	}

	public void setTxtRemosediDqoEfluenteMgl(InputText txtRemosediDqoEfluenteMgl) {
		this.txtRemosediDqoEfluenteMgl = txtRemosediDqoEfluenteMgl;
	}

	public InputText getTxtRemosediEColiUfc100Ml() {
		return txtRemosediEColiUfc100Ml;
	}

	public void setTxtRemosediEColiUfc100Ml(InputText txtRemosediEColiUfc100Ml) {
		this.txtRemosediEColiUfc100Ml = txtRemosediEColiUfc100Ml;
	}

	public InputText getTxtRemosediHuevosDeHelmintosHuevosl() {
		return txtRemosediHuevosDeHelmintosHuevosl;
	}

	public void setTxtRemosediHuevosDeHelmintosHuevosl(InputText txtRemosediHuevosDeHelmintosHuevosl) {
		this.txtRemosediHuevosDeHelmintosHuevosl = txtRemosediHuevosDeHelmintosHuevosl;
	}

	public InputText getTxtRemosediNitrogenoTotalMgl() {
		return txtRemosediNitrogenoTotalMgl;
	}

	public void setTxtRemosediNitrogenoTotalMgl(InputText txtRemosediNitrogenoTotalMgl) {
		this.txtRemosediNitrogenoTotalMgl = txtRemosediNitrogenoTotalMgl;
	}

	public InputText getTxtRemosediSstEfluenteMgl() {
		return txtRemosediSstEfluenteMgl;
	}

	public void setTxtRemosediSstEfluenteMgl(InputText txtRemosediSstEfluenteMgl) {
		this.txtRemosediSstEfluenteMgl = txtRemosediSstEfluenteMgl;
	}

	public InputText getTxtRemosediSulfatosEfluenteMgl() {
		return txtRemosediSulfatosEfluenteMgl;
	}

	public void setTxtRemosediSulfatosEfluenteMgl(InputText txtRemosediSulfatosEfluenteMgl) {
		this.txtRemosediSulfatosEfluenteMgl = txtRemosediSulfatosEfluenteMgl;
	}

	public InputNumber getTxtSubtotalCostoOcv() {
		return txtSubtotalCostoOcv;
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

	public List<TecnologiaTratamientoAguaSediprimaDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataTecnologiaTratamientoAguaSediprima();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<TecnologiaTratamientoAguaSediprimaDTO> tecnologiaTratamientoAguaSediprimaDTO) {
		this.data = tecnologiaTratamientoAguaSediprimaDTO;
	}

	public TecnologiaTratamientoAguaSediprimaDTO getSelectedTecnologiaTratamientoAguaSediprima() {
		return selectedTecnologiaTratamientoAguaSediprima;
	}

	public void setSelectedTecnologiaTratamientoAguaSediprima(
			TecnologiaTratamientoAguaSediprimaDTO tecnologiaTratamientoAguaSediprima) {
		this.selectedTecnologiaTratamientoAguaSediprima = tecnologiaTratamientoAguaSediprima;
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

	public void calculoSedimentado0() {

		// ingresados
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Double cargaSuperficialApli = FacesUtils.checkDouble(txtCrisediCargaSuperficialAplicadaM3m2d);
		Double alturaM = FacesUtils.checkDouble(txtCrisediAlturaM);
		Double temperaturaAfluente = FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc);
		Double dqoCalidadA = FacesUtils.checkDouble(txtCdaDqomlg);
		Double dboCalidadA = FacesUtils.checkDouble(txtCdaDbomgl);
		Double sstCalidadA = FacesUtils.checkDouble(txtCdaSstmgl);
		String seccion = FacesUtils.checkString(txtCalsediSeccion);
		Double sedicircuEspesor = FacesUtils.checkDouble(txtDscsediEspesorDeMurosM);
		Double caudalMaximoHorario =  FacesUtils.checkDouble(txtCaudalMaximoHorario);
		// Calculados
		Double caudalXunidad = 0.0;
		Double alturaUtil = 0.0;
		Double areaXunidad = 0.0;
		Double volumen = 0.0;
		Double tiempoRetencionCalcu = 0.0;
		Double remocionDBO5 = 0.0;
		Double remocionSST = 0.0;
		Double sedicircuDiametro = 0.0;
		// criterios
		if (numeroUnidades != null) {
			Double resultado = 0.0124 * 15000;
			txtCrisediCargaSobreElVertederoM3mDia.setValue(resultado);
		}
		// caudal por unidad
		if (numeroUnidades != null && caudalMaximoHorario != null) {
			Double resultado = caudalMaximoHorario / numeroUnidades;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediCaudalPorUnidad.setValue(resultadoRedondeado);
			caudalXunidad = FacesUtils.checkDouble(txtCalsediCaudalPorUnidad);
		}
		if (cargaSuperficialApli != null && caudalXunidad != null) {
			Double constante = 86.4;
			Double resultado = caudalXunidad * constante / cargaSuperficialApli;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediAreaUnidad.setValue(resultadoRedondeado);
			areaXunidad = FacesUtils.checkDouble(txtCalsediAreaUnidad);
		}
		if (alturaM != null) {
			Double resultado = alturaM;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediAlturaUtil.setValue(resultadoRedondeado);
			alturaUtil = FacesUtils.checkDouble(txtCalsediAlturaUtil);
		}
		if (areaXunidad != null && alturaUtil != null) {
			Double resultado = areaXunidad * alturaUtil;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediVolumen.setValue(resultadoRedondeado);
			volumen = FacesUtils.checkDouble(txtCalsediVolumen);
		}
		if (volumen != null && caudalXunidad != null) {
			Double constante0 = 24.0;
			Double constante1 = 86.4;

			Double resultado = constante0 * volumen / (caudalXunidad * constante1);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediTiempoDeRetencion.setValue(resultadoRedondeado);
			tiempoRetencionCalcu = FacesUtils.checkDouble(txtCalsediTiempoDeRetencion);
		}

		// calculos internos constante de remocion

		Double aconsremo = 0.018 * Math.pow(1.035, temperaturaAfluente - 20);
		Double bConstremo = 0.0075 * Math.pow(1.035, temperaturaAfluente - 20);
		Double b2Constremo = 0.02 * Math.pow(1.035, temperaturaAfluente - 20);
		Double b3Constremo = 0.014 * Math.pow(1.035, temperaturaAfluente - 20);

		if (tiempoRetencionCalcu != null && aconsremo != null && b2Constremo != null) {
			Double resultado = tiempoRetencionCalcu / (aconsremo + b2Constremo * tiempoRetencionCalcu) / 100;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediRemdbo5.setValue(resultadoRedondeado);
			remocionDBO5 = FacesUtils.checkDouble(txtCalsediRemdbo5);
		}

		if (tiempoRetencionCalcu != null && bConstremo != null && b3Constremo != null) {
			Double resultado = tiempoRetencionCalcu / (bConstremo + b3Constremo * tiempoRetencionCalcu) / 100;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCalsediRemsst.setValue(resultadoRedondeado);
			remocionSST = FacesUtils.checkDouble(txtCalsediRemsst);
		}
		// remociones
		// dbo efluente
		if (remocionDBO5 != null && dqoCalidadA != null) {
			Double resultado = (1 - remocionDBO5) * dqoCalidadA;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediDqoEfluenteMgl.setValue(resultadoRedondeado);
		}
		// DB05 efluente
		if (remocionDBO5 != null && dboCalidadA != null) {
			Double resultado = (1 - remocionDBO5) * dboCalidadA;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediDbo5EfluenteMgl.setValue(resultadoRedondeado);
		}
		// DB05 efluente
		if (remocionSST != null && sstCalidadA != null) {
			Double resultado = (1 - remocionSST) * sstCalidadA;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediSstEfluenteMgl.setValue(resultadoRedondeado);
		}

		// dimensionamineto sedimentador circular
		// diametro m
		if (seccion != null && areaXunidad != null) {

			Double resultado = 0.0;

			if (seccion.equals("Circular")) {
				resultado = Math.pow(areaXunidad * 4 / Math.PI, 0.5);
			} else if (seccion .equals("Cuadrado")) {
				resultado = Math.pow(areaXunidad, 0.5);
			} else if (seccion .equals("Retangular")) {
				resultado = Math.pow(areaXunidad / 5, 0.5);
			}

			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDscsediDiametroM.setValue(resultadoRedondeado);
			
			sedicircuDiametro = FacesUtils.checkDouble(txtDscsediDiametroM);
		}
		// altura util
		if (alturaM != null) {
			txtDscsediAlturaUtil.setValue(alturaM);
		}
		// altura total
		if (alturaM != null) {
			txtDscsediAlturaTotalM.setValue(alturaM + 0.3);
		}
		// L1 m
		if (sedicircuDiametro != null && sedicircuEspesor != null) {
			Double resultado = (sedicircuDiametro + (2 * sedicircuEspesor) + 0.4);
			txtDscsediL1M.setValue(resultado);
		}
		// parametros de diseño

		// rango
		Double rango1 = 740 * 0.0407;
		Double rango2 = 1.5;
		Double rango3 = 100000 * 0.0124;
		Double rango4 = 3.0;
		Double rango5 = 1230 * 0.0407;
		Double rango6 = 2.5;
		Double rango7 = 0.0124 * 40000;
		Double rango8 = 4.8;
		// promedio
		Double promedio1 = 40.7;
		Double promedio2 = 2.0;
		Double promedio3 = 0.0124 * 15000;
		Double promedio4 = 4.2;
		// Maximo
		Double maximo = 22000 * 0.0407;

		// Chequeos
		String chequeo1 = ("Ajustar");
		String chequeo2 = ("Cumple");
		// Tiempo de retencion hidraulica

		if (volumen != null && caudalMaximoHorario != null && rango2 != null) {

			Double comparacion = 24.0 * volumen / (86.4 * caudalMaximoHorario);

			if (comparacion < rango2) {
				txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setValue(chequeo1);
			} else {
				txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo.setValue(chequeo2);
			}
		}

		// carga aplicada para caudal maximo
		if (rango5 != null && areaXunidad != null) {

			Double comparacion2 = 0.0 * 86.4 / areaXunidad;

			if (comparacion2 < rango5) {
				txtCheqsediCargaAplicadaParaCaudalMaximo.setValue(chequeo1);
			} else {
				txtCheqsediCargaAplicadaParaCaudalMaximo.setValue(chequeo2);
			}
		}
		// carga sobre vertederos
		if (sedicircuDiametro != null) {
			Double comparacion2 = 0.0 * 86.4 / Math.PI * sedicircuDiametro;

			if (comparacion2 < rango7) {

				txtCheqsediCargaSobreVertederosParaCaudalMaximo.setValue(chequeo1);
			} else {
				txtCheqsediCargaSobreVertederosParaCaudalMaximo.setValue(chequeo2);
			}
		}
		
		//calculo de area
		Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
		Double calculoArea = calculoAreafinal;
		Double diametroM = FacesUtils.checkDouble(txtDscsediDiametroM);
		
		if(distanciaLinderosArea != null && numeroUnidades != null && diametroM != null) {
			Double resultado = Math.pow(numeroUnidades*(diametroM+2*distanciaLinderosArea),2);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			calculoAreafinal = (resultadoRedondeado);
			calculoArea = resultadoRedondeado;
			}
		
	}

	// aqui inician los calculos generales

		public void calcularTecnologiasGenerales() {

			// Datos demograficos ingresados
			Double aniocenso = FacesUtils.checkDouble(txtDdAniocenso);
			Double poblacioncenso2018 = FacesUtils.checkDouble(txtDdCenso2018);
			Double tasageografica = FacesUtils.checkDouble(txtDdTasaGeometrica);
			Double periododisenio = FacesUtils.checkDouble(txtDdPeriodoDeDisenio);
			Double numerohabitantesxvivienda = FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda);
			// Calculos de datos demograficos
			Double poblacionactual = 0.0;
			Double poblacionesperada = 0.0;
			Double numerousuarios = 0.0;
			Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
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
			//calculo de area
			Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
			Double calculoArea = 0.0;
			Double diametroM = FacesUtils.checkDouble(txtDscsediDiametroM);
			
			if(distanciaLinderosArea != null && numeroUnidades != null && diametroM != null) {
				Double resultado = Math.pow(numeroUnidades*(diametroM+2*distanciaLinderosArea),2);
				double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
				calculoAreafinal = (resultadoRedondeado);
				calculoArea = resultadoRedondeado;
			}
			
		}
		
		
		public void action_ConsultarDatos() throws Exception {

			String tipoTecno = FacesUtils.checkString(txtTipoTecnologiaFiltro);

			if (tipoTecno == null) {
				tipoTecno = ("sedimentador_primario");
			}

			if (tipoTecno != null) {

				long totalRegistros = 0;
				data = businessDelegator2View.getDataTratamientoAguaSedimentadorByFiltros(tipoTecno);

				if (data != null && data.size() > 0) {

					for (TecnologiaTratamientoAguaSediprimaDTO data1 : data) {
						totalRegistros += 1;
					}
					txtTotalRegistros.setValue(totalRegistros);
				} else {
					txtTotalRegistros.setValue(totalRegistros);
				}

			}

		}
		
		public void cargarRecursosSedi() throws Exception {

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			// ingresadas por el usu

			Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
			Double l1m = FacesUtils.checkDouble(txtDscsediL1M);
			Double alturaExcavacion = FacesUtils.checkDouble(txtDscsediAlturaDeExcavacionM);
			Double diametro = FacesUtils.checkDouble(txtDscsediDiametroM);
			Double espesorLosa = FacesUtils.checkDouble(txtDscsediEspesorLosaM);
			Double alturaUtil = FacesUtils.checkDouble(txtDscsediAlturaTotalM);
			Double calculoArea = calculoAreafinal;
			//calculados
			Double excavacionRecursos = 0.0;
			Double rellenoConMaterialSele90 = 0.0;
			Double suminsitroColocacionBaseRocaMuerta95 = 0.0;
			Double suministroVaciadoConcretoEstructural3000PsiLosa = 0.0;
			Double suministroVaciadoConcretoEstructural3000PsiMuros = 0.0;
			Double juntasDeConstruccion = 0.0;
			
			if (dataDetalle != null && dataDetalle.size()>0) {
				for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
					dataDetalle.remove(data);
					dataDetalle = null;
				}
			} else {

				listaRecursosTtagua = null;
				listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "SEDI");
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
						if (data.getCodigo().equals("SE1.01") && alturaExcavacion != null && l1m != null) {
							
							cantidad = 1.5*alturaExcavacion*Math.pow(l1m, 2)*Math.PI/4;
							excavacionRecursos = cantidad;
						}
						//Relleno con material seleccionado del sitio compactado al 90% PM
						if (data.getCodigo().equals("SE1.02") && excavacionRecursos != null) {
							
							cantidad = 0.5*excavacionRecursos;
							rellenoConMaterialSele90 = cantidad;
						}
						//Retiro de material sobrante en el sitio
						if (data.getCodigo().equals("SE1.03") && excavacionRecursos != null && rellenoConMaterialSele90 != null) {
							
							cantidad = excavacionRecursos-rellenoConMaterialSele90;
						}
						//Suministro y colocación de base en roca muerta compactada al 95% PM
						if (data.getCodigo().equals("SE1.04") && l1m != null ) {
							
							cantidad = 0.25*Math.PI*Math.pow(l1m, 2)/4;
							suminsitroColocacionBaseRocaMuerta95 = cantidad;
						}
						//Suministro y vaciado de concreto simple para solado 
						if (data.getCodigo().equals("SE1.05") && suminsitroColocacionBaseRocaMuerta95 != null ) {
							
							cantidad = 0.05*suminsitroColocacionBaseRocaMuerta95/0.25;
						}
						//Suministro y vaciado de concreto estructural 3000 Psi  losa de fondo 0.25 m
						if (data.getCodigo().equals("SE1.06") && espesorLosa != null && diametro != null) {
							
							cantidad = espesorLosa*Math.pow(espesorLosa,2)*Math.PI/4;
							suministroVaciadoConcretoEstructural3000PsiLosa = cantidad;
						}
						
						//Suministro y vaciado de concreto estructural 3000 Psi - Muros
						if (data.getCodigo().equals("SE1.07") && espesorLosa != null && diametro != null) {
							
							cantidad = espesorLosa*Math.pow(espesorLosa,2)*Math.PI/4;
							suministroVaciadoConcretoEstructural3000PsiMuros = cantidad;
						}
						
						//Suministro, corte, figuración y colocación de acero de refuerzo
						if (data.getCodigo().equals("SE1.08") && suministroVaciadoConcretoEstructural3000PsiMuros != null && suministroVaciadoConcretoEstructural3000PsiLosa != null) {
							
							cantidad = 100.0*(suministroVaciadoConcretoEstructural3000PsiLosa+suministroVaciadoConcretoEstructural3000PsiMuros);
						}
						//Impermeabilización de estructuras con SIKAGUARD 63 o similar. 
						if (data.getCodigo().equals("SE1.09") && diametro != null && alturaUtil != null) {
							
							cantidad = Math.PI*diametro*alturaUtil+Math.PI*Math.pow(diametro, 2)/4;
						}
						//Juntas de construcción
						if (data.getCodigo().equals("SE1.10") && diametro != null) {
							
							cantidad = 3.0*Math.PI*diametro;
							juntasDeConstruccion = cantidad;
						}
						//Suministro y colocación de baranda HG, Diámetro  1½ 
						if (data.getCodigo().equals("SE1.11") && juntasDeConstruccion != null) {
							
							cantidad = juntasDeConstruccion;
						}
						//Suministro en obra e instalación de escalera metálica para acceso
						if (data.getCodigo().equals("SE1.12")) {
							
							cantidad = 1.0;
						}
						
						//Obra hidrosanitario
						
						//Tubería de alimentación 8"
						if (data.getCodigo().equals("SE2.01")) {
							
							cantidad = 15.0;
						}
						
						//Tubería de interconexión 10" aligerada
						if (data.getCodigo().equals("SE2.02")) {
							
							cantidad = 30.0;
						}
						
						//Vertedero fibra de vidrio
						if (data.getCodigo().equals("SE2.03")&& diametro != null) {
							
							cantidad = Math.PI*diametro;
						}
						
						//EQUIPOS
						
						//Suministro, transporte e instalación de los elementos internos del sedimentador
						if (data.getCodigo().equals("SE3.01")&& diametro != null) {
							
							cantidad = Math.PI*diametro;
						}
						
						//Suministro, transporte e instalación de los sistemas de extracción y manejo
						if (data.getCodigo().equals("SE3.02")&& diametro != null) {
							
							cantidad = Math.PI*diametro;
						}
						
						//OBRA ARQUITECTÓNICA
						
						//Unidad de operaciones
						
						//Cerramiento
						if (data.getCodigo().equals("SE4.02")&& calculoArea != null) {
							
							cantidad = Math.pow(4*calculoArea,0.5);
						}
						
						//Empradizacion
						if (data.getCodigo().equals("SE4.03")&& diametro != null) {
							
							cantidad = calculoArea;
						}
						
						//Obra electrica y datos
						
						//Sistema de bombeo
						if (data.getCodigo().equals("SE5.01")) {
							
							cantidad = 1.0;
						}
						//Unidad de operaciones
						if (data.getCodigo().equals("SE5.02")) {
							
							cantidad = 1.0;
						}
						//Alumbrado externo
						if (data.getCodigo().equals("SE5.03")) {
							
							cantidad = 1.0;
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
