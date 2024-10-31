package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.modelo.DatAnalisisJerarquicoSubcriterio;

import co.com.arcosoft.modelo.ListaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaSta;
import co.com.arcosoft.modelo.Compania;
import co.com.arcosoft.modelo.DatAnalisisCostos;
import co.com.arcosoft.modelo.ListaCostos;
import co.com.arcosoft.modelo.DatAnalisisBeneficios;
import co.com.arcosoft.modelo.AlternativaSta;
import co.com.arcosoft.modelo.GroupAuthorities;
import co.com.arcosoft.modelo.Pais;
import co.com.arcosoft.modelo.SubCriterioSeleccion;
import co.com.arcosoft.modelo.TecnologiaTratamientoAgua;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaAnaerobios;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaDetalle;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFacultiva;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaHumedalartificial;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediprima;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaUasbcircu;
import co.com.arcosoft.modelo.GroupMembers;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.CriterioSeleccion;
import co.com.arcosoft.modelo.AlternativaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaBeneficios;
import co.com.arcosoft.modelo.DatMatrizComparacionPares;
import co.com.arcosoft.modelo.Ciudad;
import co.com.arcosoft.modelo.SubAlternativaCostos;
import co.com.arcosoft.modelo.ProyectoCriteriosSeleccion;
import co.com.arcosoft.modelo.RecursosTtagua;
import co.com.arcosoft.modelo.Estado;
import co.com.arcosoft.modelo.Proyecto;
import co.com.arcosoft.modelo.AlternativaCostos;
import co.com.arcosoft.modelo.Groups;
import co.com.arcosoft.modelo.Usuarios;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;
import co.com.arcosoft.modelo.dto.ListaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.CompaniaDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisCostosDTO;
import co.com.arcosoft.modelo.dto.ListaCostosDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaStaDTO;
import co.com.arcosoft.modelo.dto.GroupAuthoritiesDTO;
import co.com.arcosoft.modelo.dto.PaisDTO;
import co.com.arcosoft.modelo.dto.SubCriterioSeleccionDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaUasbcircuDTO;
import co.com.arcosoft.modelo.dto.GroupMembersDTO;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.CriterioSeleccionDTO;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.DatMatrizComparacionParesDTO;
import co.com.arcosoft.modelo.dto.CiudadDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;
import co.com.arcosoft.modelo.dto.EstadoDTO;
import co.com.arcosoft.modelo.dto.ProyectoDTO;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.GroupsDTO;
import co.com.arcosoft.modelo.dto.UsuariosDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;

import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputnumber.InputNumber;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.primefaces.event.CellEditEvent;
import org.primefaces.event.RowEditEvent;
import co.com.arcosoft.utilities.FacesUtils;
import co.com.arcosoft.exceptions.ZMessManager;
import java.util.*;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class AlternativasStaFinalView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(AlternativasStaFinalView.class);
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle2;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle2;
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetalle;
	private List<RecursosTtaguaDTO> recursosTtagua;

	private List<ListaRecursosTtaguaDTO> listaRecursosTtagua;
	private List<String> fields;
	private Map<String, String> fieldValues = new HashMap<String, String>();
	private Map<String, Double> salarioValues = new HashMap<String, Double>();
	private Map<String, Double> prestacionesValues = new HashMap<String, Double>();
	private Map<String, Double> totalMensualValues = new HashMap<String, Double>();
	private Double calculoAreafinal;
	private InputText txtDistanciaLinderosParaArea;
	private InputText txtDistanciaLinderosParaAreaUnificado;
	private SelectOneMenu txtPrimarioOsecun;
	private SelectOneMenu tipoTecnologia2;

	// variables para ocultar
	private String ocultarLaguna;
	private String ocultarUasb;
	private String ocultarTanqueSeptico;
	private String ocultarSediprimario;
	private String ocultarBiodigestor;
	private String ocultarColectores;
	private String ocultarFpercolador;
	private String ocultarsediSecundario;
	private String ocultarlodosactivados;
	private String ocultarfacultativabafles;
	private String ocultarFanaerobio;
	private String ocultarHumedal;
	// variables humedal
	private InputText txtnitrogenoAmoniacalAfluente;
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
	private InputText txtnumeroUnidades;
	// fin

	// varables anaerobios
	private InputText txtNumeroUnidesfilAnaerobio;
	private InputText txtlienderos;
	private InputText txtCaudalMedioM3d;

	private InputText txtDqoEfluenteMgl;
	private InputText txtAncho;
	private InputText txtAlturaDeExcavacionM;
	private InputText txtAlturaDelLechoM;
	private InputText txtAlturaTotalM;
	private InputText txtAlturaUtilM;
	private InputText txtAreaDelFiltroM2;
	private InputText txtBordeLibre;
	private InputText txtConstante1;
	private InputText txtConstante2;
	private InputText txtChequeoTiempoDeRetencionH;
	private InputText txtDiametro;
	private InputText txtDiametroM;
	private InputText txtDiametroMfiltro;
	private InputText txtEficienciaDeRemocionDqo5;
	private InputText txtEspesorDeLosaInferiorM;
	private InputText txtEspesorDeLosaSuperiorM;
	private InputText txtEspesorDeMurosM;
	private InputText txtFalsoFondo;
	private InputText txtLargo;
	private InputText txtNumeroDeUnidades;
	private InputText txtNumeroDeUnidades2;
	private InputText txtPorosidadDelLecho;
	private InputText txtRelacionLargoAncho;
	private InputText txtSeccionCircular;
	private InputText txtSeccionRectangular;
	private InputText txtSobrenadante;
	private InputText txtTiempoDeRetencionH;
	private InputText txtVolumenDeMaterialRequerido;
	private InputText txtVolumenDeVaciosDeCadaFiltroM3;
	private InputText txtVolumenRequeridoDeMedioFiltranteM3;
	// fin variables anaerobios

	// variables recursos
	private InputNumber txtsubtotalCostoOcv;
	private InputNumber txtsubtotalRecursos;
	private InputNumber txtsubtotalCostoOcvAdministracion;
	private InputNumber txtsubtotalCostoOcvImprevistos;
	private InputNumber txtsubtotalCostoOcvUtilidad;
	private InputNumber txtsubtotalCostoOcvIvaSobreUtilidad;
	private InputNumber txtsubtotalCostoOcvIvaEquipos;
	private InputNumber txttotalCostoOcvPrimerAnio;
	private InputNumber txttotalCostoOcvPrimerProyectado;
	private InputNumber txtsubtotalOM;
	private InputNumber txtsubtotalOMSecun;
	// variables recursos SECUNDARIOS
	private InputNumber txtsubtotalCostoOcvSecun;
	private InputNumber txtsubtotalRecursosSecun;
	private InputNumber txtsubtotalCostoOcvAdministracionSecun;
	private InputNumber txtsubtotalCostoOcvImprevistosSecun;
	private InputNumber txtsubtotalCostoOcvUtilidadSecun;
	private InputNumber txtsubtotalCostoOcvIvaSobreUtilidadSecun;
	private InputNumber txtsubtotalCostoOcvIvaEquiposSecun;
	private InputNumber txttotalCostoOcvPrimerAnioSecun;
	private InputNumber txttotalCostoOcvPrimerProyectadoSecun;

	// variables tanque

	private InputText txtTsrVariable1;
	private InputText txtTsrVariable2;
	private InputText txtTsrVariable3;
	private InputText txtTsrVariable4;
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

	// Variables laguna
	private Double largoSedimentacion;
	private InputText txtLaguUsruAlturaTotalM;
	private InputText txtLaguUsruAlturaUtilM;
	private InputText txtLaguUsruDistanciaALinderosM;
	private InputText txtLaguUsruEspesorDeLosaM;
	private InputText txtLaguUsruEspesorDeMurosM;
	private InputText txtLaguUsruL1M;
	private InputText txtLaguUsruProfundidadDeExcavacionM;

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
	private InputText txtRmKt;
	private InputText txtRmRemocionColiformesFecalesporcen;
	private InputText txtRmRemocionCqoporcen;
	private InputText txtRmRemocionDboporcen;
	private InputText txtRmRemocionHuevosh;
	private InputText txtRmRemocionSst;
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

	// Variables sedimentador pri

	private InputText txtDscsediAlturaDeExcavacionM;
	private InputText txtDscsediAlturaTotalM;
	private InputText txtDscsediAlturaUtil;
	private InputText txtDscsediDiametroM;
	private InputText txtDscsediEspesorDeMurosM;
	private InputText txtDscsediEspesorLosaM;
	private InputText txtDscsediL1M;

	private InputText txtApccsediColiformesFecalesPercapitaUfchabdia;
	private InputText txtApccsediDbo5PercapitaKghabdia;
	private InputText txtApccsediDqoPercapitaKghabdia;
	private InputText txtApccsediEColiPercapitaUfchabdia;
	private InputText txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia;
	private InputText txtApccsediNitrogenoTotalPercapitaKghabdia;
	private InputText txtApccsediSstPercapitaKghabdia;
	private InputText txtApccsediSulfatosPercapitaKghabdia;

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
	private InputText txtCrisediAlturaM;
	private InputText txtCrisediCargaSobreElVertederoM3mDia;
	private InputText txtCrisediCargaSuperficialAplicadaM3m2d;
	private InputText txtCrisediNumeroDeUnidades;
	private InputText txtCrisediTiempoDeRetencionMinimoHoras;

	private InputText txtRemosediColiformesFecalesUfc100Ml;
	private InputText txtRemosediDbo5EfluenteMgl;
	private InputText txtRemosediDqoEfluenteMgl;
	private InputText txtRemosediEColiUfc100Ml;
	private InputText txtRemosediHuevosDeHelmintosHuevosl;
	private InputText txtRemosediNitrogenoTotalMgl;
	private InputText txtRemosediSstEfluenteMgl;
	private InputText txtRemosediSulfatosEfluenteMgl;
	private InputText txtsediNumerodeunidades;

	// variables uasb circular
	private InputText txtNumeroUniUasb;
	private InputText txtUsruAlturaTotalM;
	private InputText txtUsruAlturaUtilM;
	private InputText txtUsruDistanciaALinderosM;
	private InputText txtUsruEspesorDeLosaM;
	private InputText txtUsruEspesorDeMurosM;
	private InputText txtUsruL1M;
	private InputText txtUsruProfundidadDeExcavacionM;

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

	// Variables facultiva unificacion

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

	// fin

	// Variables generales para unificacion

	private InputText txtApdcColiformesFecalesPercapitaUfchabdiaunificacion;
	private InputText txtApdcDbo5PercapitaKghabdiaunificacion;
	private InputText txtApdcDqoPercapitaKghabdiaunificacion;
	private InputText txtApdcEcoliPercapitaUfchabdiaunificacion;
	private InputText txtApdcHuevosHelmintosPercapitaHuevoslunificacion;
	private InputText txtApdcNitrogenoTotalPercapitaKghabdiaunificacion;
	private InputText txtApdcSstPercapitaKghabdiaunificacion;
	private InputText txtApdcSulfatosPercapitaKghabdiaunificacion;

	private InputText txtCcddDbo5AfluenteKgdiaunificacion;
	private InputText txtCcddDqoAfluenteKgdiaunificacion;
	private InputText txtCcddSstAfluenteKgdiaunificacion;
	private InputText txtCcddTaTemperaturaAmbienteocunificacion;
	private InputText txtCcddTitemperaturaAfluenteocunificacion;
	private InputText txtCdaColiformesFecalesUfc100mlunificacion;
	private InputText txtCdaDbomglunificacion;
	private InputText txtCdaDqomlgunificacion;
	private InputText txtCdaEcoliUfc100Mlunificacion;
	private InputText txtCdaHuevosDeHelmintosHuevoslitrounificacion;
	private InputText txtCdaNitrogenoTotalmglunificacion;
	private InputText txtCdaPhunificacion;
	private InputText txtCdaSstmglunificacion;
	private InputText txtCdaSulfatosmglunificacion;
	private InputText txtCdaTemperaturaunificacion;
	private InputText txtCddAreaComercialunificacion;
	private InputText txtCddAreaIndustrialunificacion;
	private InputText txtCddAreaInfiltracionHasunificacion;
	private InputText txtCddAreaInstitucionalesunificacion;
	private InputText txtCddCaudalDeAguasResidualesComercialesunificacion;
	private InputText txtCddCaudalDeAguasResidualesDomesticasunificacion;
	private InputText txtCddCaudalDeAguasResidualesIndustrialesunificacion;
	private InputText txtCddCaudalDeAguasResidualesInstitucionalesunificacion;
	private InputText txtCddCaudalDeInfiltracionLsunificacion;
	private InputText txtCddCaudalTotalDeAguasResidualesunificacion;
	private InputText txtCddCoberturaDeAlcantarilladounificacion;
	private InputText txtCddDotacionNetaunificacion;
	private InputText txtCddFactorDeRetornounificacion;
	private InputText txtCddFactorProduccionDeAguasResidualesComercialesunificacion;
	private InputText txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion;
	private InputText txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion;
	private InputText txtCddInfiltracionLshasunificacion;
	private InputText txtCddQmedioLsunificacion;

	private InputText txtDdAniocensounificacion;
	private InputText txtDdCenso2018unificacion;
	private SelectOneMenu txtDdMunicipiounificacion;
	private InputText txtDdNumeroDeHabitantesPorViviendaunificacion;
	private InputText txtDdNumeroDeUsuariosunificacion;
	private InputText txtDdPeriodoDeDiseniounificacion;
	private InputText txtDdPlantaunificacion;
	private InputText txtDdPoblacionActualunificacion;
	private InputText txtDdPoblacionEsperadaunificacion;
	private InputText txtDdTasaGeometricaunificacion;
	private InputText txtDdcCaudalDeCadaReactorunificacion;
	private InputText txtDdcCaudalDeDiseniolsunificacion;
	private InputText txtDdcCaudalMaximolsunificacion;
	private InputText txtDdcCaudalMediolsunificacion;
	private InputText txtDdcDboMglunificacion;
	private InputText txtDdcDqoMglunificacion;
	private InputText txtDdcNumeroDeUnidadesunificacion;
	private InputText txtDdcSstMglunificacion;

	private InputText txtFmdunificacion;
	private InputText txtFmdCalcuunificacion;
	private InputText txtFmhunificacion;
	private InputText txtFmhCalcuunificacion;
	private InputText txtFmmunificacion;
	private InputText txtFmmCalcuunificacion;
	private InputText txtCaudalMaximoDiariounificacion;
	private InputText txtCaudalMaximoHorariounificacion;
	private InputText txtCaudalMaximoMensualunificacion;

	// fin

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
	private InputText txtCddAreaComercial;
	private InputText txtCddAreaIndustrial;
	private InputText txtCddAreaInfiltracionHas;
	private InputText txtCddAreaInstitucionales;
	private InputText txtCddCaudalDeAguasResidualesComerciales;
	private InputText txtCddCaudalDeAguasResidualesDomesticas;
	private InputText txtCddCaudalDeAguasResidualesIndustriales;
	private InputText txtCddCaudalDeAguasResidualesInstitucionales;
	private InputText txtCddCaudalDeInfiltracionLs;
	private InputText txtCddCaudalTotalDeAguasResiduales;
	private InputText txtCddCoberturaDeAlcantarillado;
	private InputText txtCddDotacionNeta;
	private InputText txtCddFactorDeRetorno;
	private InputText txtCddFactorProduccionDeAguasResidualesComerciales;
	private InputText txtCddFactorProduccionDeAguasResidualesIndustriales;
	private InputText txtCddFactorProduccionDeAguasResidualesInstitucionales;
	private InputText txtCddInfiltracionLshas;
	private InputText txtCddQmedioLs;

	private InputText txtDdAniocenso;
	private InputText txtDdCenso2018;
	private SelectOneMenu txtDdMunicipio;
	private InputText txtDdNumeroDeHabitantesPorVivienda;
	private InputText txtDdNumeroDeUsuarios;
	private InputText txtDdPeriodoDeDisenio;
	private InputText txtDdPlanta;
	private InputText txtDdPoblacionActual;
	private InputText txtDdPoblacionEsperada;
	private InputText txtDdTasaGeometrica;
	private InputText txtDdcCaudalDeCadaReactor;
	private InputText txtDdcCaudalDeDiseniols;
	private InputText txtDdcCaudalMaximols;
	private InputText txtDdcCaudalMediols;
	private InputText txtDdcDboMgl;
	private InputText txtDdcDqoMgl;
	private InputText txtDdcNumeroDeUnidades;
	private InputText txtDdcSstMgl;

	private InputText txtFmd;
	private InputText txtFmdCalcu;
	private InputText txtFmh;
	private InputText txtFmhCalcu;
	private InputText txtFmm;
	private InputText txtFmmCalcu;
	private InputText txtCaudalMaximoDiario;
	private InputText txtCaudalMaximoHorario;
	private InputText txtCaudalMaximoMensual;

	private InputText txtAreaDeInfiltracion;
	private InputText txtCargaDbo5;
	private InputText txtCargaDqo;
	private InputText txtCargaSst;
	private InputText txtCaudalDeInfiltracion;
	private InputText txtCaudalMaximo;
	private InputText txtCaudalMedioDiario;
	private InputText txtCaudalNoResidencial;
	private InputText txtCaudalonDeAguaResidencialDomestica;
	private InputText txtCodigo;
	private InputText txtCoeficienteDeInfiltracion;
	private InputText txtCoeficonDeRetorno;
	private InputText txtCompania;
	private InputText txtDbo;
	private InputTextarea txtDescripcion;
	private InputText txtDotacionNeta;
	private InputText txtDqo;
	private SelectOneRadio txtEstado;
	private InputText txtFactorMayoracionDiario;
	private InputTextarea txtInfoAdicional;
	private InputTextarea txtInfoAdicional2;
	private InputTextarea txtNombre;
	private InputText txtPoblacion;
	private InputText txtSst;
	private InputText txtUsuarioCreacion;
	private InputText txtUsuarioModificacion;

	/******************* proyecciones ***/
	private InputText txtAreaDeInfiltracionProy;
	private InputText txtCargaDbo5Proy;
	private InputText txtCargaDqoProy;
	private InputText txtCargaSstProy;
	private InputText txtCaudalDeInfiltracionProy;
	private InputText txtCaudalMaximoProy;
	private InputText txtCaudalMedioDiarioProy;
	private InputText txtCaudalNoResidencialProy;
	private InputText txtCaudalonDeAguaResidencialDomesticaProy;
	private InputText txtCoeficienteDeInfiltracionProy;
	private InputText txtCoeficonDeRetornoProy;
	private InputText txtDboProy;
	private InputText txtDotacionNetaProy;
	private InputText txtDqoProy;
	private InputText txtFactorMayoracionDiarioProy;
	private InputText txtPoblacionProy;
	private InputText txtSstProy;

	private InputText txtProyectoId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;

	private List<AlternativaStaDTO> data;
	private AlternativaStaDTO selectedAlternativaSta;
	private AlternativaSta entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	private List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta;
	private List<AlternativaBeneficiosDTO> dataAlternativaBeneficios;

	private List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta;

	private List<AlternativaCostosDTO> dataAlternativaCostos;
	private List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion;

	private SubAlternativaStaDTO selectSubAlternativaSta;
	private ProyectoAlternativaStaDTO selectProyectoAlternativaSta;
	private AlternativaBeneficiosDTO selectProyectoBeneficios;
	private AlternativaCostosDTO selectProyectoCostos;
	private ProyectoCriteriosSeleccionDTO selectProyectoCriteriosSeleccion;

	private SelectOneMenu txtCiudadId_Ciudad;
	SelectItem[] selectItemCiudad;
	private List<Ciudad> ciudad;

	private SelectOneMenu txtBeneficios;
	SelectItem[] selectItemBeneficios;
	private List<ListaBeneficios> beneficios;

	private SelectOneMenu txtCostos;
	SelectItem[] selectItemCostos;
	private List<ListaCostos> costos;

	private InputText txtAlternativaStaId;
//	SelectItem[] selectItemAlternativaSta;
	// private List<AlternativaSta> alternativaSta;

	private SelectOneMenu txtCriterioSeleccion;
	SelectItem[] selectItemCriterioSeleccion;
	private List<CriterioSeleccion> criterioSeleccion;

	private InputText txtAnioBase;
	private InputText txtAnioProyeccion;

	private InputText txtSubAlternativaSta;
	SelectItem[] selectItemSubAlternativaSta;
	private List<SubAlternativaSta> subAlternativaSta;

	private SelectOneMenu txtTipoTecnologia;

	private CommandButton agregarBeneficios;
	private CommandButton agregarCriterios;
	private CommandButton agregarCostos;
	private CommandButton agregarSubAlternativaSta;

	private InputText txtValorBeneficios;
	private InputText txtValorCostos;

	private InputNumber txtValorAcumuladoCostos;
	private InputNumber txtValorAcumuladoBeneficios;
	private int activeTapIndex = 0;
	private List<String> aniosProyeccionCostos;
	private List<String> aniosProyeccionBeneficios;

	private String[] selectedAniosProyeccionCostos;
	private String[] selectedAniosProyeccionBeneficios;

	private AlternativaBeneficios entityBeneficios;
	private AlternativaCostos entityCostos;

	private InputText txtTasaProyeccionCostos;
	private InputText txtTasaProyeccionBeneficios;

	private String visibleCostos;
	private String visibleBeneficios;

	private InputNumber txtAcumuladoVpnBeneficios;
	private InputNumber txtAcumuladoVpnCostos;

	private String disable_laguna;
	private String disable_sediprimario;
	private String disable_facultiva;
	private String disable_uasbcircu;
	private String disable_tanque;
	private String disable_filtroAnaero;
	private String disable_humedal;

	private CommandButton btnSaveTecnlogia;
	private String tipoTecnologiaFinal; // este tipo de tecnologia lo utilizo para hacer el IF al momento de grabar la
										// informaciÃ³n segun el tipo de tecnologÃ­a

	private Long alternativaStaIdFinal; // este el ID de las alternativas que sera guardado como llave foranea en las
										// tecnologias de tratamiento de aguas

	/* variables lodos activados ***/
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

	private InputText txtpruebam3m2d;

	// VARIABLES DE LODOS CON SEDI SECUNDARIO
	private InputText txtNumeroUndSedi;
	private InputText txtCargasobreVertederom3Mdiasedi;
	private InputText txtAlturaMsedi;
	private InputText txtCaudalmaximohorariosed;
	private InputText txtcaudalporUnidadsedi;
	private InputText txtareaporUnidadsedi;
	private InputText txtalturautilsedi;
	private SelectOneMenu txtseccionsedi;
	private InputText txtvoulmensedi;
	private InputText txttiemporetencionsedi;
	private InputText txtremsstsedi;
	private InputText txtremdbo5sedi;
	private InputText txtDQoefluentemgLsedi;
	private InputText txtDBO5efluentemglsedi;
	private InputText txtSSTefluentemgLsedi;
	private InputText txtDiametromsedi;
	private InputText txtAlturTotalmsedi;
	private InputText txtL1msedi;

	/*** variables colectores **/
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

	/**** variables sedimentador secundario **/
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

	/** variables percolador **/

	private InputText txtFpercoladorAlturaFalsoFondo;
	private InputText txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
	private InputText txtFpercoladorCargaHidraulicaAplicadaLM2Min;
	private InputText txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
	private InputText txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
	private InputText txtFpercoladorCaudalPorUnidadDeTratamiento;
	private InputText txtFpercoladorColiformesFecalesUfc100Ml;
	private InputText txtFpercoladorDbo5AfluenteKgDia;
	private InputText txtFpercoladorDbo5EfluenteMgL;
	private InputText txtFpercoladorDboMgL;
	private InputText txtFpercoladorDiametroM;
	private InputText txtFpercoladorDimensionAlturaUtilM;
	private InputText txtFpercoladorDqoAfluenteKgDia;
	private InputText txtFpercoladorDqoMgL;
	private InputText txtFpercoladorEColiUfc100Ml;
	private InputText txtFpercoladorEspesorDeLosaIntermediaM;
	private InputText txtFpercoladorEspesorDeLosaM;
	private InputText txtFpercoladorEspesorDeMurosM;
	private InputText txtFpercoladorFactorDeRecirculacion;
	private InputText txtFpercoladorFiltroAlturaDeExcavacionM;
	private InputText txtFpercoladorFiltroAlturaDeLechoM;
	private InputText txtFpercoladorFiltroAlturaTotalM;
	private InputText txtFpercoladorFiltroDiametroM;
	private InputText txtFpercoladorHuevosDeHelmintosHuevosLitro;
	private InputText txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
	private InputText txtFpercoladorKATemperaturaDeDiseno;
	private InputText txtFpercoladorNitogenoTotalMgL;
	private InputText txtFpercoladorNumeroDeUnidades;
	private InputText txtFpercoladorPorcRemocionReqFiltroPercolador;
	private InputText txtFpercoladorProduccionDeLodosKgDia;
	private InputText txtFpercoladorProfundidad;
	private InputText txtFpercoladorQLS;
	private InputText txtFpercoladorSstAfluenteKgDia;
	private InputText txtFpercoladorSstMgL;
	private InputText txtFpercoladorSulfatosMgL;
	private InputText txtFpercoladorTemperaturaC;
	private InputText txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
	/*** variables biodigestor ***/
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
	
	/*** 09/10/2024 nuevos campos para el calculo de tarifas**/
	private SelectOneMenu txtPrimarioOsecunTarifas;
	private SelectOneMenu txtTipoTecnologiaTarifas;
	private SelectOneMenu txtTipoTecnologia2Tarifas;
	private InputText txtAlternativaStaIdTarifas;
	
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetTarifasSecundaria;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDet2TarifasSecundaria;
	private List<TecnologiaTratamientoAguaDetalleDTO> dataDetTarifasPrimaria;
	private TecnologiaTratamientoAguaDetalleDTO selectTecDetlleTarifasPrimaria;
	
	InputNumber txtSubTotalCostosAdministrativos ;
	InputNumber txtSubTotalCostosInversion ;
	InputNumber txtSubTotalCostosReposicion;
	InputNumber txtSubTotalCostosTasasAmbiental;
	InputNumber txtTotalCostosTarifa;

	public AlternativasStaFinalView() {
		super();
	}

	public String action_new() {
		action_clear();
		selectedAlternativaSta = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		activeTapIndex = 0;
		selectedAlternativaSta = null;
		PrimeFaces.current().resetInputs(":dialogAlternativaSta :frm");

		visibleCostos = "hidden";
		visibleBeneficios = "hidden";

		if (dataDetalle != null) {
			dataDetalle = null;
		}

		if (dataDetalle2 != null) {
			dataDetalle2 = null;
		}

		if (btnSaveTecnlogia != null) {

			btnSaveTecnlogia.setDisabled(false);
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

		if (txtCddAreaComercial != null) {
			txtCddAreaComercial.setValue(null);
			txtCddAreaComercial.setDisabled(false);
		}

		if (txtCddAreaIndustrial != null) {
			txtCddAreaIndustrial.setValue(null);
			txtCddAreaIndustrial.setDisabled(false);
		}

		if (txtCddAreaInfiltracionHas != null) {
			txtCddAreaInfiltracionHas.setValue(null);
			txtCddAreaInfiltracionHas.setDisabled(false);
		}

		if (txtCddAreaInstitucionales != null) {
			txtCddAreaInstitucionales.setValue(null);
			txtCddAreaInstitucionales.setDisabled(false);
		}

		if (txtCddCaudalDeAguasResidualesComerciales != null) {
			txtCddCaudalDeAguasResidualesComerciales.setValue(null);
			txtCddCaudalDeAguasResidualesComerciales.setDisabled(true);
		}

		if (txtCddCaudalDeAguasResidualesDomesticas != null) {
			txtCddCaudalDeAguasResidualesDomesticas.setValue(null);
			txtCddCaudalDeAguasResidualesDomesticas.setDisabled(true);
		}

		if (txtCddCaudalDeAguasResidualesIndustriales != null) {
			txtCddCaudalDeAguasResidualesIndustriales.setValue(null);
			txtCddCaudalDeAguasResidualesIndustriales.setDisabled(true);
		}

		if (txtCddCaudalDeAguasResidualesInstitucionales != null) {
			txtCddCaudalDeAguasResidualesInstitucionales.setValue(null);
			txtCddCaudalDeAguasResidualesInstitucionales.setDisabled(true);
		}

		if (txtCddCaudalDeInfiltracionLs != null) {
			txtCddCaudalDeInfiltracionLs.setValue(null);
			txtCddCaudalDeInfiltracionLs.setDisabled(true);
		}

		if (txtCddCaudalTotalDeAguasResiduales != null) {
			txtCddCaudalTotalDeAguasResiduales.setValue(null);
			txtCddCaudalTotalDeAguasResiduales.setDisabled(true);
		}

		if (txtCddCoberturaDeAlcantarillado != null) {
			txtCddCoberturaDeAlcantarillado.setValue(null);
			txtCddCoberturaDeAlcantarillado.setDisabled(false);
		}

		if (txtCddDotacionNeta != null) {
			txtCddDotacionNeta.setValue(null);
			txtCddDotacionNeta.setDisabled(false);
		}

		if (txtCddFactorDeRetorno != null) {
			txtCddFactorDeRetorno.setValue(null);
			txtCddFactorDeRetorno.setDisabled(false);
		}

		if (txtCddFactorProduccionDeAguasResidualesComerciales != null) {
			txtCddFactorProduccionDeAguasResidualesComerciales.setValue(null);
			txtCddFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
		}

		if (txtCddFactorProduccionDeAguasResidualesIndustriales != null) {
			txtCddFactorProduccionDeAguasResidualesIndustriales.setValue(null);
			txtCddFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
		}

		if (txtCddFactorProduccionDeAguasResidualesInstitucionales != null) {
			txtCddFactorProduccionDeAguasResidualesInstitucionales.setValue(null);
			txtCddFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
		}

		if (txtCddInfiltracionLshas != null) {
			txtCddInfiltracionLshas.setValue(null);
			txtCddInfiltracionLshas.setDisabled(false);
		}

		if (txtCddQmedioLs != null) {
			txtCddQmedioLs.setValue(null);
			txtCddQmedioLs.setDisabled(true);
		}

		if (txtDdAniocenso != null) {
			txtDdAniocenso.setValue(null);
			txtDdAniocenso.setDisabled(false);
		}

		if (txtDdCenso2018 != null) {
			txtDdCenso2018.setValue(null);
			txtDdCenso2018.setDisabled(false);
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
			txtDdcDboMgl.setDisabled(false);
		}

		if (txtDdcDqoMgl != null) {
			txtDdcDqoMgl.setValue(null);
			txtDdcDqoMgl.setDisabled(false);
		}

		if (txtDdcNumeroDeUnidades != null) {
			txtDdcNumeroDeUnidades.setValue(null);
			txtDdcNumeroDeUnidades.setDisabled(false);
		}

		if (txtDdcSstMgl != null) {
			txtDdcSstMgl.setValue(null);
			txtDdcSstMgl.setDisabled(false);
		}

		// fin nuevo

		if (txtAcumuladoVpnBeneficios != null) {
			txtAcumuladoVpnBeneficios.setValue(null);
			txtAcumuladoVpnBeneficios.setDisabled(false);
		}

		if (txtAcumuladoVpnCostos != null) {
			txtAcumuladoVpnCostos.setValue(null);
			txtAcumuladoVpnCostos.setDisabled(false);
		}

		if (txtCostos != null) {
			txtCostos.setValue(null);
			txtCostos.setDisabled(false);
		}

		if (txtTasaProyeccionCostos != null) {
			txtTasaProyeccionCostos.setValue(null);
			txtTasaProyeccionCostos.setDisabled(false);
		}
		if (txtTasaProyeccionBeneficios != null) {
			txtTasaProyeccionBeneficios.setValue(null);
			txtTasaProyeccionBeneficios.setDisabled(false);
		}
		if (txtAlternativaStaId != null) {
			txtAlternativaStaId.setValue(null);
			txtAlternativaStaId.setDisabled(false);
		}

		if (txtTipoTecnologia != null) {
			txtTipoTecnologia.setValue(null);
			txtTipoTecnologia.setDisabled(false);
		}
		if (txtSubAlternativaSta != null) {
			txtSubAlternativaSta.setValue(null);
			txtSubAlternativaSta.setDisabled(false);
		}

		if (txtBeneficios != null) {
			txtBeneficios.setValue(null);
			txtBeneficios.setDisabled(false);
		}

		if (txtCriterioSeleccion != null) {
			txtCriterioSeleccion.setValue(null);
			txtCriterioSeleccion.setDisabled(false);
		}
		if (dataProyectoAlternativaSta != null) {
			dataProyectoAlternativaSta = null;
		}
		if (dataAlternativaBeneficios != null) {
			dataAlternativaBeneficios = null;
		}
		if (dataAlternativaCostos != null) {
			dataAlternativaCostos = null;
		}
		if (dataProyectoCriteriosSeleccion != null) {
			dataProyectoCriteriosSeleccion = null;
		}

		if (txtAreaDeInfiltracion != null) {
			txtAreaDeInfiltracion.setValue(null);
			txtAreaDeInfiltracion.setDisabled(false);
		}

		if (txtCargaDbo5 != null) {
			txtCargaDbo5.setValue(null);
			txtCargaDbo5.setDisabled(false);
		}

		if (txtCargaDqo != null) {
			txtCargaDqo.setValue(null);
			txtCargaDqo.setDisabled(false);
		}

		if (txtCargaSst != null) {
			txtCargaSst.setValue(null);
			txtCargaSst.setDisabled(false);
		}

		if (txtCaudalDeInfiltracion != null) {
			txtCaudalDeInfiltracion.setValue(null);
			txtCaudalDeInfiltracion.setDisabled(false);
		}

		if (txtCaudalMaximo != null) {
			txtCaudalMaximo.setValue(null);
			txtCaudalMaximo.setDisabled(false);
		}

		if (txtCaudalMedioDiario != null) {
			txtCaudalMedioDiario.setValue(null);
			txtCaudalMedioDiario.setDisabled(false);
		}

		if (txtCaudalNoResidencial != null) {
			txtCaudalNoResidencial.setValue(null);
			txtCaudalNoResidencial.setDisabled(false);
		}

		if (txtCaudalonDeAguaResidencialDomestica != null) {
			txtCaudalonDeAguaResidencialDomestica.setValue(null);
			txtCaudalonDeAguaResidencialDomestica.setDisabled(false);
		}

		if (txtCodigo != null) {
			txtCodigo.setValue(null);
			txtCodigo.setDisabled(false);
		}

		if (txtCoeficienteDeInfiltracion != null) {
			txtCoeficienteDeInfiltracion.setValue(null);
			txtCoeficienteDeInfiltracion.setDisabled(false);
		}

		if (txtCoeficonDeRetorno != null) {
			txtCoeficonDeRetorno.setValue(null);
			txtCoeficonDeRetorno.setDisabled(false);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(false);
		}

		if (txtDbo != null) {
			txtDbo.setValue(null);
			txtDbo.setDisabled(false);
		}

		if (txtDescripcion != null) {
			txtDescripcion.setValue(null);
			txtDescripcion.setDisabled(false);
		}

		if (txtDotacionNeta != null) {
			txtDotacionNeta.setValue(null);
			txtDotacionNeta.setDisabled(false);
		}

		if (txtDqo != null) {
			txtDqo.setValue(null);
			txtDqo.setDisabled(false);
		}

		if (txtEstado != null) {
			txtEstado.setValue("A");
			txtEstado.setDisabled(false);
		}

		if (txtFactorMayoracionDiario != null) {
			txtFactorMayoracionDiario.setValue(null);
			txtFactorMayoracionDiario.setDisabled(false);
		}

		if (txtInfoAdicional != null) {
			txtInfoAdicional.setValue(null);
			txtInfoAdicional.setDisabled(false);
		}

		if (txtInfoAdicional2 != null) {
			txtInfoAdicional2.setValue(null);
			txtInfoAdicional2.setDisabled(false);
		}

		if (txtNombre != null) {
			txtNombre.setValue(null);
			txtNombre.setDisabled(false);
		}

		if (txtPoblacion != null) {
			txtPoblacion.setValue(null);
			txtPoblacion.setDisabled(false);
		}

		if (txtSst != null) {
			txtSst.setValue(null);
			txtSst.setDisabled(false);
		}

		if (txtUsuarioCreacion != null) {
			txtUsuarioCreacion.setValue(null);
			txtUsuarioCreacion.setDisabled(false);
		}

		if (txtUsuarioModificacion != null) {
			txtUsuarioModificacion.setValue(null);
			txtUsuarioModificacion.setDisabled(false);
		}

		if (txtCiudadId_Ciudad != null) {
			txtCiudadId_Ciudad.setValue(null);
			txtCiudadId_Ciudad.setDisabled(false);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(false);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(false);
		}

		if (txtProyectoId != null) {
			txtProyectoId.setValue(null);
			txtProyectoId.setDisabled(false);
		}

		if (btnSave != null) {
			btnSave.setDisabled(false);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(false);
		}
		if (agregarBeneficios != null) {
			agregarBeneficios.setDisabled(false);
		}
		if (agregarCriterios != null) {
			agregarCriterios.setDisabled(false);
		}
		if (agregarCostos != null) {
			agregarCostos.setDisabled(false);
		}
		if (agregarSubAlternativaSta != null) {
			agregarSubAlternativaSta.setDisabled(false);
		}

		if (txtAreaDeInfiltracionProy != null) {
			txtAreaDeInfiltracionProy.setValue(null);
			txtAreaDeInfiltracionProy.setDisabled(false);
		}

		if (txtCargaDbo5Proy != null) {
			txtCargaDbo5Proy.setValue(null);
			txtCargaDbo5Proy.setDisabled(false);
		}

		if (txtCargaDqoProy != null) {
			txtCargaDqoProy.setValue(null);
			txtCargaDqoProy.setDisabled(false);
		}

		if (txtCargaSstProy != null) {
			txtCargaSstProy.setValue(null);
			txtCargaSstProy.setDisabled(false);
		}

		if (txtCaudalDeInfiltracionProy != null) {
			txtCaudalDeInfiltracionProy.setValue(null);
			txtCaudalDeInfiltracionProy.setDisabled(false);
		}

		if (txtCaudalMaximoProy != null) {
			txtCaudalMaximoProy.setValue(null);
			txtCaudalMaximoProy.setDisabled(false);
		}

		if (txtCaudalMedioDiarioProy != null) {
			txtCaudalMedioDiarioProy.setValue(null);
			txtCaudalMedioDiarioProy.setDisabled(false);
		}

		if (txtCaudalNoResidencialProy != null) {
			txtCaudalNoResidencialProy.setValue(null);
			txtCaudalNoResidencialProy.setDisabled(false);
		}

		if (txtCaudalonDeAguaResidencialDomesticaProy != null) {
			txtCaudalonDeAguaResidencialDomesticaProy.setValue(null);
			txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(false);
		}

		if (txtCoeficienteDeInfiltracionProy != null) {
			txtCoeficienteDeInfiltracionProy.setValue(null);
			txtCoeficienteDeInfiltracionProy.setDisabled(false);
		}

		if (txtCoeficonDeRetornoProy != null) {
			txtCoeficonDeRetornoProy.setValue(null);
			txtCoeficonDeRetornoProy.setDisabled(false);
		}

		if (txtDboProy != null) {
			txtDboProy.setValue(null);
			txtDboProy.setDisabled(false);
		}

		if (txtDotacionNetaProy != null) {
			txtDotacionNetaProy.setValue(null);
			txtDotacionNetaProy.setDisabled(false);
		}

		if (txtDqoProy != null) {
			txtDqoProy.setValue(null);
			txtDqoProy.setDisabled(false);
		}

		if (txtFactorMayoracionDiarioProy != null) {
			txtFactorMayoracionDiarioProy.setValue(null);
			txtFactorMayoracionDiarioProy.setDisabled(false);
		}

		if (txtPoblacionProy != null) {
			txtPoblacionProy.setValue(null);
			txtPoblacionProy.setDisabled(false);
		}

		if (txtSstProy != null) {
			txtSstProy.setValue(null);
			txtSstProy.setDisabled(false);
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

	public String action_edit(ActionEvent evt) {
		selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes().get("selectedAlternativaSta"));
		try {

			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);
				txtBeneficios.setDisabled(false);
				txtCostos.setDisabled(false);

				dataAlternativaBeneficios = null;
				dataAlternativaBeneficios = businessDelegatorView.getDataAlternativaBeneficiosByAlternativa(id);

				dataAlternativaCostos = null;
				dataAlternativaCostos = businessDelegatorView.getDataAlternativaCostosByAlternativa(id);
				txtAlternativaStaId.setValue(selectedAlternativaSta.getAlternativaStaId());
				txtAlternativaStaId.setDisabled(false);
				// inicio nuevo
				txtNombre.setValue(selectedAlternativaSta.getNombre());
				txtNombre.setDisabled(false);
				txtDescripcion.setValue(selectedAlternativaSta.getDescripcion());
				txtDescripcion.setDisabled(false);

				// txtTipoTecnologia.setValue(selectedAlternativaSta.getTipoTecnologia());
				// txtTipoTecnologia.setDisabled(false);
				txtDistanciaLinderosParaArea.setValue(selectedAlternativaSta.getAreaDeInfiltracionProy());
				txtCaudalMaximoDiario.setValue(selectedAlternativaSta.getCaudalMaximoDiario());
				txtCaudalMaximoDiario.setDisabled(false);
				txtCaudalMaximoHorario.setValue(selectedAlternativaSta.getCaudalMaximoHorario());
				txtCaudalMaximoHorario.setDisabled(false);
				txtCaudalMaximoMensual.setValue(selectedAlternativaSta.getCaudalMaximoMensual());
				txtCaudalMaximoMensual.setDisabled(false);
				txtFmd.setValue(selectedAlternativaSta.getFmd());
				txtFmd.setDisabled(false);
				txtFmdCalcu.setValue(selectedAlternativaSta.getFmdCalcu());
				txtFmdCalcu.setDisabled(false);
				txtFmh.setValue(selectedAlternativaSta.getFmh());
				txtFmh.setDisabled(false);
				txtFmhCalcu.setValue(selectedAlternativaSta.getFmhCalcu());
				txtFmhCalcu.setDisabled(false);
				txtFmm.setValue(selectedAlternativaSta.getFmm());
				txtFmm.setDisabled(false);
				txtFmmCalcu.setValue(selectedAlternativaSta.getFmmCalcu());
				txtFmmCalcu.setDisabled(false);

				txtApdcColiformesFecalesPercapitaUfchabdia
						.setValue(selectedAlternativaSta.getApdcColiformesFecalesPercapitaUfchabdia());
				txtApdcColiformesFecalesPercapitaUfchabdia.setDisabled(false);
				txtApdcDbo5PercapitaKghabdia.setValue(selectedAlternativaSta.getApdcDbo5PercapitaKghabdia());
				txtApdcDbo5PercapitaKghabdia.setDisabled(false);
				txtApdcDqoPercapitaKghabdia.setValue(selectedAlternativaSta.getApdcDqoPercapitaKghabdia());
				txtApdcDqoPercapitaKghabdia.setDisabled(false);
				txtApdcEcoliPercapitaUfchabdia.setValue(selectedAlternativaSta.getApdcEcoliPercapitaUfchabdia());
				txtApdcEcoliPercapitaUfchabdia.setDisabled(false);
				txtApdcHuevosHelmintosPercapitaHuevosl
						.setValue(selectedAlternativaSta.getApdcHuevosHelmintosPercapitaHuevosl());
				txtApdcHuevosHelmintosPercapitaHuevosl.setDisabled(false);
				txtApdcNitrogenoTotalPercapitaKghabdia
						.setValue(selectedAlternativaSta.getApdcNitrogenoTotalPercapitaKghabdia());
				txtApdcNitrogenoTotalPercapitaKghabdia.setDisabled(false);
				txtApdcSstPercapitaKghabdia.setValue(selectedAlternativaSta.getApdcSstPercapitaKghabdia());
				txtApdcSstPercapitaKghabdia.setDisabled(false);
				txtApdcSulfatosPercapitaKghabdia.setValue(selectedAlternativaSta.getApdcSulfatosPercapitaKghabdia());
				txtApdcSulfatosPercapitaKghabdia.setDisabled(false);

				txtCcddDbo5AfluenteKgdia.setValue(selectedAlternativaSta.getCcddDbo5AfluenteKgdia());
				txtCcddDbo5AfluenteKgdia.setDisabled(false);
				txtCcddDqoAfluenteKgdia.setValue(selectedAlternativaSta.getCcddDqoAfluenteKgdia());
				txtCcddDqoAfluenteKgdia.setDisabled(false);
				txtCcddSstAfluenteKgdia.setValue(selectedAlternativaSta.getCcddSstAfluenteKgdia());
				txtCcddSstAfluenteKgdia.setDisabled(false);
				txtCcddTaTemperaturaAmbienteoc.setValue(selectedAlternativaSta.getCcddTaTemperaturaAmbienteoc());
				txtCcddTaTemperaturaAmbienteoc.setDisabled(false);
				txtCcddTitemperaturaAfluenteoc.setValue(selectedAlternativaSta.getCcddTitemperaturaAfluenteoc());
				txtCcddTitemperaturaAfluenteoc.setDisabled(false);
				txtCdaColiformesFecalesUfc100ml.setValue(selectedAlternativaSta.getCdaColiformesFecalesUfc100ml());
				txtCdaColiformesFecalesUfc100ml.setDisabled(false);
				txtCdaDbomgl.setValue(selectedAlternativaSta.getCdaDbomgl());
				txtCdaDbomgl.setDisabled(false);
				txtCdaDqomlg.setValue(selectedAlternativaSta.getCdaDqomlg());
				txtCdaDqomlg.setDisabled(false);
				txtCdaEcoliUfc100Ml.setValue(selectedAlternativaSta.getCdaEcoliUfc100Ml());
				txtCdaEcoliUfc100Ml.setDisabled(false);
				txtCdaHuevosDeHelmintosHuevoslitro
						.setValue(selectedAlternativaSta.getCdaHuevosDeHelmintosHuevoslitro());
				txtCdaHuevosDeHelmintosHuevoslitro.setDisabled(false);
				txtCdaNitrogenoTotalmgl.setValue(selectedAlternativaSta.getCdaNitrogenoTotalmgl());
				txtCdaNitrogenoTotalmgl.setDisabled(false);
				txtCdaPh.setValue(selectedAlternativaSta.getCdaPh());
				txtCdaPh.setDisabled(false);
				txtCdaSstmgl.setValue(selectedAlternativaSta.getCdaSstmgl());
				txtCdaSstmgl.setDisabled(false);
				txtCdaSulfatosmgl.setValue(selectedAlternativaSta.getCdaSulfatosmgl());
				txtCdaSulfatosmgl.setDisabled(false);
				txtCdaTemperatura.setValue(selectedAlternativaSta.getCdaTemperatura());
				txtCdaTemperatura.setDisabled(false);
				txtCddAreaComercial.setValue(selectedAlternativaSta.getCddAreaComercial());
				txtCddAreaComercial.setDisabled(false);
				txtCddAreaIndustrial.setValue(selectedAlternativaSta.getCddAreaIndustrial());
				txtCddAreaIndustrial.setDisabled(false);
				txtCddAreaInfiltracionHas.setValue(selectedAlternativaSta.getCddAreaInfiltracionHas());
				txtCddAreaInfiltracionHas.setDisabled(false);
				txtCddAreaInstitucionales.setValue(selectedAlternativaSta.getCddAreaInstitucionales());
				txtCddAreaInstitucionales.setDisabled(false);
				txtCddCaudalDeAguasResidualesComerciales
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesComerciales());
				txtCddCaudalDeAguasResidualesComerciales.setDisabled(false);
				txtCddCaudalDeAguasResidualesDomesticas
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesDomesticas());
				txtCddCaudalDeAguasResidualesDomesticas.setDisabled(false);
				txtCddCaudalDeAguasResidualesIndustriales
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesIndustriales());
				txtCddCaudalDeAguasResidualesIndustriales.setDisabled(false);
				txtCddCaudalDeAguasResidualesInstitucionales
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesInstitucionales());
				txtCddCaudalDeAguasResidualesInstitucionales.setDisabled(false);
				txtCddCaudalDeInfiltracionLs.setValue(selectedAlternativaSta.getCddCaudalDeInfiltracionLs());
				txtCddCaudalDeInfiltracionLs.setDisabled(false);
				txtCddCaudalTotalDeAguasResiduales
						.setValue(selectedAlternativaSta.getCddCaudalTotalDeAguasResiduales());
				txtCddCaudalTotalDeAguasResiduales.setDisabled(false);
				txtCddCoberturaDeAlcantarillado.setValue(selectedAlternativaSta.getCddCoberturaDeAlcantarillado());
				txtCddCoberturaDeAlcantarillado.setDisabled(false);
				txtCddDotacionNeta.setValue(selectedAlternativaSta.getCddDotacionNeta());
				txtCddDotacionNeta.setDisabled(false);
				txtCddFactorDeRetorno.setValue(selectedAlternativaSta.getCddFactorDeRetorno());
				txtCddFactorDeRetorno.setDisabled(false);
				txtCddFactorProduccionDeAguasResidualesComerciales
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesComerciales());
				txtCddFactorProduccionDeAguasResidualesComerciales.setDisabled(false);
				txtCddFactorProduccionDeAguasResidualesIndustriales
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesIndustriales());
				txtCddFactorProduccionDeAguasResidualesIndustriales.setDisabled(false);
				txtCddFactorProduccionDeAguasResidualesInstitucionales
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesInstitucionales());
				txtCddFactorProduccionDeAguasResidualesInstitucionales.setDisabled(false);
				txtCddInfiltracionLshas.setValue(selectedAlternativaSta.getCddInfiltracionLshas());
				txtCddInfiltracionLshas.setDisabled(false);
				txtCddQmedioLs.setValue(selectedAlternativaSta.getCddQmedioLs());
				txtCddQmedioLs.setDisabled(false);

				txtDdAniocenso.setValue(selectedAlternativaSta.getDdAniocenso());
				txtDdAniocenso.setDisabled(false);
				txtDdCenso2018.setValue(selectedAlternativaSta.getDdCenso2018());
				txtDdCenso2018.setDisabled(false);
				txtDdMunicipio.setValue(selectedAlternativaSta.getDdMunicipio());
				txtDdMunicipio.setDisabled(false);
				txtDdNumeroDeHabitantesPorVivienda
						.setValue(selectedAlternativaSta.getDdNumeroDeHabitantesPorVivienda());
				txtDdNumeroDeHabitantesPorVivienda.setDisabled(false);
				txtDdNumeroDeUsuarios.setValue(selectedAlternativaSta.getDdNumeroDeUsuarios());
				txtDdNumeroDeUsuarios.setDisabled(false);
				txtDdPeriodoDeDisenio.setValue(selectedAlternativaSta.getDdPeriodoDeDisenio());
				txtDdPeriodoDeDisenio.setDisabled(false);
				txtDdPlanta.setValue(selectedAlternativaSta.getDdPlanta());
				txtDdPlanta.setDisabled(false);
				txtDdPoblacionActual.setValue(selectedAlternativaSta.getDdPoblacionActual());
				txtDdPoblacionActual.setDisabled(false);
				txtDdPoblacionEsperada.setValue(selectedAlternativaSta.getDdPoblacionEsperada());
				txtDdPoblacionEsperada.setDisabled(false);
				txtDdTasaGeometrica.setValue(selectedAlternativaSta.getDdTasaGeometrica());
				txtDdTasaGeometrica.setDisabled(false);
				// txtDdcCaudalDeCadaReactor.setValue(selectedAlternativaSta.getDdcCaudalDeCadaReactor());
				// txtDdcCaudalDeCadaReactor.setDisabled(false);
				// txtDdcCaudalDeDiseniols.setValue(selectedAlternativaSta.getDdcCaudalDeDiseniols());
				// txtDdcCaudalDeDiseniols.setDisabled(false);
				// txtDdcCaudalMaximols.setValue(selectedAlternativaSta.getDdcCaudalMaximols());
				// txtDdcCaudalMaximols.setDisabled(false);
				// txtDdcCaudalMediols.setValue(selectedAlternativaSta.getDdcCaudalMediols());
				// txtDdcCaudalMediols.setDisabled(false);
				// txtDdcDboMgl.setValue(selectedAlternativaSta.getDdcDboMgl());
				// txtDdcDboMgl.setDisabled(false);
				// txtDdcDqoMgl.setValue(selectedAlternativaSta.getDdcDqoMgl());
				// txtDdcDqoMgl.setDisabled(false);
				txtDdcNumeroDeUnidades.setValue(selectedAlternativaSta.getDdcNumeroDeUnidades());
				txtDdcNumeroDeUnidades.setDisabled(false);
				// txtDdcSstMgl.setValue(selectedAlternativaSta.getDdcSstMgl());
				// txtDdcSstMgl.setDisabled(false);

				// fin nuevo

				activeTapIndex = 0;
				btnSave.setDisabled(false);
				setShowDialog(true);

			}
		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	public String action_save() {
		try {
			if ((selectedAlternativaSta == null) && (entity == null)) {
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
			entity = new AlternativaSta();

			// inicio nuevo

			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(txtDistanciaLinderosParaArea));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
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
			entity.setCddAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entity.setCddAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entity.setCddAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entity.setCddAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entity.setCddCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entity.setCddCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entity.setCddCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entity.setCddCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entity.setCddCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entity.setCddCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entity.setCddCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entity.setCddDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entity.setCddFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entity.setCddFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entity.setCddFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entity.setCddFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entity.setCddInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entity.setCddQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));

			entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entity.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entity.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entity.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entity.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entity.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));

			// fin nuevo

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setEstado(estado);
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setAnioProyeccion(FacesUtils.checkDouble(txtAnioProyeccion));
			entity.setAnioBase(FacesUtils.checkDouble(txtAnioBase));

			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));

			entity.setAreaDeInfiltracion(FacesUtils.checkDouble(txtAreaDeInfiltracion));
			entity.setCargaDbo5(FacesUtils.checkDouble(txtCargaDbo5));
			entity.setCargaDqo(FacesUtils.checkDouble(txtCargaDqo));
			entity.setCargaSst(FacesUtils.checkDouble(txtCargaSst));
			entity.setCaudalDeInfiltracion(FacesUtils.checkDouble(txtCaudalDeInfiltracion));
			entity.setCaudalMaximo(FacesUtils.checkDouble(txtCaudalMaximo));
			entity.setCaudalMedioDiario(FacesUtils.checkDouble(txtCaudalMedioDiario));
			entity.setCaudalNoResidencial(FacesUtils.checkDouble(txtCaudalNoResidencial));
			entity.setCaudalonDeAguaResidencialDomestica(FacesUtils.checkDouble(txtCaudalonDeAguaResidencialDomestica));
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setCoeficienteDeInfiltracion(FacesUtils.checkDouble(txtCoeficienteDeInfiltracion));
			entity.setCoeficonDeRetorno(FacesUtils.checkDouble(txtCoeficonDeRetorno));
			entity.setDbo(FacesUtils.checkDouble(txtDbo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setDotacionNeta(FacesUtils.checkDouble(txtDotacionNeta));
			entity.setDqo(FacesUtils.checkDouble(txtDqo));
			entity.setFactorMayoracionDiario(FacesUtils.checkDouble(txtFactorMayoracionDiario));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));

			// entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(txtAreaDeInfiltracionProy));
			entity.setCargaDbo5Proy(FacesUtils.checkDouble(txtCargaDbo5Proy));
			entity.setCargaDqoProy(FacesUtils.checkDouble(txtCargaDqoProy));
			entity.setCargaSstProy(FacesUtils.checkDouble(txtCargaSstProy));
			entity.setCaudalDeInfiltracionProy(FacesUtils.checkDouble(txtCaudalDeInfiltracionProy));
			entity.setCaudalMaximoProy(FacesUtils.checkDouble(txtCaudalMaximoProy));
			entity.setCaudalMedioDiarioProy(FacesUtils.checkDouble(txtCaudalMedioDiarioProy));
			entity.setCaudalNoResidencialProy(FacesUtils.checkDouble(txtCaudalNoResidencialProy));
			entity.setCaudalonDeAguaResidencialDomesticaProy(
					FacesUtils.checkDouble(txtCaudalonDeAguaResidencialDomesticaProy));
			entity.setCoeficienteDeInfiltracionProy(FacesUtils.checkDouble(txtCoeficienteDeInfiltracionProy));
			entity.setCoeficonDeRetornoProy(FacesUtils.checkDouble(txtCoeficonDeRetornoProy));
			entity.setDboProy(FacesUtils.checkDouble(txtDboProy));
			entity.setDotacionNetaProy(FacesUtils.checkDouble(txtDotacionNetaProy));
			entity.setDqoProy(FacesUtils.checkDouble(txtDqoProy));
			entity.setFactorMayoracionDiarioProy(FacesUtils.checkDouble(txtFactorMayoracionDiarioProy));
			entity.setPoblacionProy(FacesUtils.checkDouble(txtPoblacionProy));
			entity.setSstProy(FacesUtils.checkDouble(txtSstProy));

			businessDelegatorView.saveAlternativaSta(entity, dataAlternativaBeneficios, dataAlternativaCostos,
					dataAlternativaSubAlternativaSta);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);

			Object[] condicion = { "compania", true, compania, "=" };
			List<AlternativaSta> lista = (compania != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				Long idMaximo = (long) lista.size() - 1;
				entity = lista.get(idMaximo.intValue());
				entity.getAlternativaStaId();

				txtAlternativaStaId.setValue(entity.getAlternativaStaId());
				dataAlternativaBeneficios = null;
				dataAlternativaBeneficios = businessDelegatorView
						.getDataAlternativaBeneficiosByAlternativa(entity.getAlternativaStaId());

				dataAlternativaCostos = null;
				dataAlternativaCostos = businessDelegatorView
						.getDataAlternativaCostosByAlternativa(entity.getAlternativaStaId());

				dataAlternativaSubAlternativaSta = null;
				dataAlternativaSubAlternativaSta = businessDelegatorView
						.getDataAlternativaBySubAlternativa(entity.getAlternativaStaId());

			}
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
				Long alternativaStaId = new Long(selectedAlternativaSta.getAlternativaStaId());
				entity = businessDelegatorView.getAlternativaSta(alternativaStaId);
			}

			// incio nuevo

			entity.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entity.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entity.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entity.setFmd(FacesUtils.checkDouble(txtFmd));
			entity.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entity.setFmh(FacesUtils.checkDouble(txtFmh));
			entity.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entity.setFmm(FacesUtils.checkDouble(txtFmm));
			entity.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			Double algo = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
			entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(txtDistanciaLinderosParaArea));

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
			entity.setCddAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entity.setCddAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entity.setCddAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entity.setCddAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entity.setCddCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entity.setCddCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entity.setCddCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entity.setCddCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entity.setCddCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entity.setCddCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entity.setCddCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entity.setCddDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entity.setCddFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entity.setCddFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entity.setCddFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entity.setCddFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entity.setCddInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entity.setCddQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));

			entity.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entity.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entity.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entity.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entity.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entity.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entity.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entity.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entity.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entity.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entity.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entity.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entity.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entity.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entity.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entity.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entity.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entity.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));

			// fin nuevo

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setEstado(estado);
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setAnioProyeccion(FacesUtils.checkDouble(txtAnioProyeccion));
			entity.setAnioBase(FacesUtils.checkDouble(txtAnioBase));

			entity.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));

			entity.setAreaDeInfiltracion(FacesUtils.checkDouble(txtAreaDeInfiltracion));
			entity.setCargaDbo5(FacesUtils.checkDouble(txtCargaDbo5));
			entity.setCargaDqo(FacesUtils.checkDouble(txtCargaDqo));
			entity.setCargaSst(FacesUtils.checkDouble(txtCargaSst));
			entity.setCaudalDeInfiltracion(FacesUtils.checkDouble(txtCaudalDeInfiltracion));
			entity.setCaudalMaximo(FacesUtils.checkDouble(txtCaudalMaximo));
			entity.setCaudalMedioDiario(FacesUtils.checkDouble(txtCaudalMedioDiario));
			entity.setCaudalNoResidencial(FacesUtils.checkDouble(txtCaudalNoResidencial));
			entity.setCaudalonDeAguaResidencialDomestica(FacesUtils.checkDouble(txtCaudalonDeAguaResidencialDomestica));
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setCoeficienteDeInfiltracion(FacesUtils.checkDouble(txtCoeficienteDeInfiltracion));
			entity.setCoeficonDeRetorno(FacesUtils.checkDouble(txtCoeficonDeRetorno));
			entity.setDbo(FacesUtils.checkDouble(txtDbo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setDotacionNeta(FacesUtils.checkDouble(txtDotacionNeta));
			entity.setDqo(FacesUtils.checkDouble(txtDqo));

			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));

			entity.setFactorMayoracionDiario(FacesUtils.checkDouble(txtFactorMayoracionDiario));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			// entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(txtAreaDeInfiltracionProy));
			entity.setCargaDbo5Proy(FacesUtils.checkDouble(txtCargaDbo5Proy));
			entity.setCargaDqoProy(FacesUtils.checkDouble(txtCargaDqoProy));
			entity.setCargaSstProy(FacesUtils.checkDouble(txtCargaSstProy));
			entity.setCaudalDeInfiltracionProy(FacesUtils.checkDouble(txtCaudalDeInfiltracionProy));
			entity.setCaudalMaximoProy(FacesUtils.checkDouble(txtCaudalMaximoProy));
			entity.setCaudalMedioDiarioProy(FacesUtils.checkDouble(txtCaudalMedioDiarioProy));
			entity.setCaudalNoResidencialProy(FacesUtils.checkDouble(txtCaudalNoResidencialProy));
			entity.setCaudalonDeAguaResidencialDomesticaProy(
					FacesUtils.checkDouble(txtCaudalonDeAguaResidencialDomesticaProy));
			entity.setCoeficienteDeInfiltracionProy(FacesUtils.checkDouble(txtCoeficienteDeInfiltracionProy));
			entity.setCoeficonDeRetornoProy(FacesUtils.checkDouble(txtCoeficonDeRetornoProy));
			entity.setDboProy(FacesUtils.checkDouble(txtDboProy));
			entity.setDotacionNetaProy(FacesUtils.checkDouble(txtDotacionNetaProy));
			entity.setDqoProy(FacesUtils.checkDouble(txtDqoProy));
			entity.setFactorMayoracionDiarioProy(FacesUtils.checkDouble(txtFactorMayoracionDiarioProy));
			entity.setPoblacionProy(FacesUtils.checkDouble(txtPoblacionProy));
			entity.setSstProy(FacesUtils.checkDouble(txtSstProy));

			businessDelegatorView.updateAlternativaSta(entity, dataAlternativaBeneficios, dataAlternativaCostos,
					dataAlternativaSubAlternativaSta);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
			action_clear();
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes()
					.get("selectedAlternativaSta"));

			Long alternativaStaId = new Long(selectedAlternativaSta.getAlternativaStaId());
			entity = businessDelegatorView.getAlternativaSta(alternativaStaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long alternativaStaId = FacesUtils.checkLong(txtAlternativaStaId);
			entity = businessDelegatorView.getAlternativaSta(alternativaStaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegatorView.deleteAlternativaSta(entity);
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
			selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes()
					.get("selectedAlternativaSta"));

			Long AlternativaStaId = new Long(selectedAlternativaSta.getAlternativaStaId());
			entity = businessDelegatorView.getAlternativaSta(AlternativaStaId);
			businessDelegatorView.deleteAlternativaSta(entity);
			data.remove(selectedAlternativaSta);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String getOcultarHumedal() {
		return ocultarHumedal;
	}

	public void setOcultarHumedal(String ocultarHumedal) {
		this.ocultarHumedal = ocultarHumedal;
	}

	public String getOcultarfacultativabafles() {
		return ocultarfacultativabafles;
	}

	public void setOcultarfacultativabafles(String ocultarfacultativabafles) {
		this.ocultarfacultativabafles = ocultarfacultativabafles;
	}

	public String getOcultarFanaerobio() {
		return ocultarFanaerobio;
	}

	public void setOcultarFanaerobio(String ocultarFanaerobio) {
		this.ocultarFanaerobio = ocultarFanaerobio;
	}

	public String getOcultarlodosactivados() {
		return ocultarlodosactivados;
	}

	public void setOcultarlodosactivados(String ocultarlodosactivados) {
		this.ocultarlodosactivados = ocultarlodosactivados;
	}

	public String getOcultarColectores() {
		return ocultarColectores;
	}

	public void setOcultarColectores(String ocultarColectores) {
		this.ocultarColectores = ocultarColectores;
	}

	public String getOcultarFpercolador() {
		return ocultarFpercolador;
	}

	public void setOcultarFpercolador(String ocultarFpercolador) {
		this.ocultarFpercolador = ocultarFpercolador;
	}

	public String getOcultarsediSecundario() {
		return ocultarsediSecundario;
	}

	public void setOcultarsediSecundario(String ocultarsediSecundario) {
		this.ocultarsediSecundario = ocultarsediSecundario;
	}

	public String getOcultarBiodigestor() {
		return ocultarBiodigestor;
	}

	public void setOcultarBiodigestor(String ocultarBiodigestor) {
		this.ocultarBiodigestor = ocultarBiodigestor;
	}

	public String getOcultarTanqueSeptico() {
		return ocultarTanqueSeptico;
	}

	public void setOcultarTanqueSeptico(String ocultarTanqueSeptico) {
		this.ocultarTanqueSeptico = ocultarTanqueSeptico;
	}

	public String getOcultarSediprimario() {
		return ocultarSediprimario;
	}

	public void setOcultarSediprimario(String ocultarSediprimario) {
		this.ocultarSediprimario = ocultarSediprimario;
	}

	public String getOcultarLaguna() {
		return ocultarLaguna;
	}

	public void setOcultarLaguna(String ocultarLaguna) {
		this.ocultarLaguna = ocultarLaguna;
	}

	public String getOcultarUasb() {
		return ocultarUasb;
	}

	public void setOcultarUasb(String ocultarUasb) {
		this.ocultarUasb = ocultarUasb;
	}

	public InputText getTxtAreaDeInfiltracion() {
		return txtAreaDeInfiltracion;
	}

	public void setTxtAreaDeInfiltracion(InputText txtAreaDeInfiltracion) {
		this.txtAreaDeInfiltracion = txtAreaDeInfiltracion;
	}

	public InputText getTxtCargaDbo5() {
		return txtCargaDbo5;
	}

	public void setTxtCargaDbo5(InputText txtCargaDbo5) {
		this.txtCargaDbo5 = txtCargaDbo5;
	}

	public InputText getTxtCargaDqo() {
		return txtCargaDqo;
	}

	public void setTxtCargaDqo(InputText txtCargaDqo) {
		this.txtCargaDqo = txtCargaDqo;
	}

	public InputText getTxtCargaSst() {
		return txtCargaSst;
	}

	public void setTxtCargaSst(InputText txtCargaSst) {
		this.txtCargaSst = txtCargaSst;
	}

	public InputText getTxtCaudalDeInfiltracion() {
		return txtCaudalDeInfiltracion;
	}

	public void setTxtCaudalDeInfiltracion(InputText txtCaudalDeInfiltracion) {
		this.txtCaudalDeInfiltracion = txtCaudalDeInfiltracion;
	}

	public InputText getTxtCaudalMaximo() {
		return txtCaudalMaximo;
	}

	public void setTxtCaudalMaximo(InputText txtCaudalMaximo) {
		this.txtCaudalMaximo = txtCaudalMaximo;
	}

	public InputText getTxtCaudalMedioDiario() {
		return txtCaudalMedioDiario;
	}

	public void setTxtCaudalMedioDiario(InputText txtCaudalMedioDiario) {
		this.txtCaudalMedioDiario = txtCaudalMedioDiario;
	}

	public InputText getTxtCaudalNoResidencial() {
		return txtCaudalNoResidencial;
	}

	public void setTxtCaudalNoResidencial(InputText txtCaudalNoResidencial) {
		this.txtCaudalNoResidencial = txtCaudalNoResidencial;
	}

	public InputText getTxtCaudalonDeAguaResidencialDomestica() {
		return txtCaudalonDeAguaResidencialDomestica;
	}

	public void setTxtCaudalonDeAguaResidencialDomestica(InputText txtCaudalonDeAguaResidencialDomestica) {
		this.txtCaudalonDeAguaResidencialDomestica = txtCaudalonDeAguaResidencialDomestica;
	}

	public InputText getTxtCodigo() {
		return txtCodigo;
	}

	public void setTxtCodigo(InputText txtCodigo) {
		this.txtCodigo = txtCodigo;
	}

	public InputText getTxtCoeficienteDeInfiltracion() {
		return txtCoeficienteDeInfiltracion;
	}

	public void setTxtCoeficienteDeInfiltracion(InputText txtCoeficienteDeInfiltracion) {
		this.txtCoeficienteDeInfiltracion = txtCoeficienteDeInfiltracion;
	}

	public InputText getTxtCoeficonDeRetorno() {
		return txtCoeficonDeRetorno;
	}

	public void setTxtCoeficonDeRetorno(InputText txtCoeficonDeRetorno) {
		this.txtCoeficonDeRetorno = txtCoeficonDeRetorno;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtDbo() {
		return txtDbo;
	}

	public void setTxtDbo(InputText txtDbo) {
		this.txtDbo = txtDbo;
	}

	public InputText getTxtDotacionNeta() {
		return txtDotacionNeta;
	}

	public void setTxtDotacionNeta(InputText txtDotacionNeta) {
		this.txtDotacionNeta = txtDotacionNeta;
	}

	public InputText getTxtDqo() {
		return txtDqo;
	}

	public void setTxtDqo(InputText txtDqo) {
		this.txtDqo = txtDqo;
	}

	public InputText getTxtFactorMayoracionDiario() {
		return txtFactorMayoracionDiario;
	}

	public void setTxtFactorMayoracionDiario(InputText txtFactorMayoracionDiario) {
		this.txtFactorMayoracionDiario = txtFactorMayoracionDiario;
	}

	public String getTipoTecnologiaFinal() {
		return tipoTecnologiaFinal;
	}

	public void setTipoTecnologiaFinal(String tipoTecnologiaFinal) {
		this.tipoTecnologiaFinal = tipoTecnologiaFinal;
	}

	public InputText getTxtPoblacion() {
		return txtPoblacion;
	}

	public void setTxtPoblacion(InputText txtPoblacion) {
		this.txtPoblacion = txtPoblacion;
	}

	public InputText getTxtSst() {
		return txtSst;
	}

	public void setTxtSst(InputText txtSst) {
		this.txtSst = txtSst;
	}

	public InputText getTxtUsuarioCreacion() {
		return txtUsuarioCreacion;
	}

	public void setTxtUsuarioCreacion(InputText txtUsuarioCreacion) {
		this.txtUsuarioCreacion = txtUsuarioCreacion;
	}

	public InputText getTxtUsuarioModificacion() {
		return txtUsuarioModificacion;
	}

	public void setTxtUsuarioModificacion(InputText txtUsuarioModificacion) {
		this.txtUsuarioModificacion = txtUsuarioModificacion;
	}

	public SelectOneMenu getTxtCiudadId_Ciudad() {
		return txtCiudadId_Ciudad;
	}

	public void setTxtCiudadId_Ciudad(SelectOneMenu txtCiudadId_Ciudad) {
		this.txtCiudadId_Ciudad = txtCiudadId_Ciudad;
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

	public InputText getTxtProyectoId() {
		return txtProyectoId;
	}

	public void setTxtProyectoId(InputText txtProyectoId) {
		this.txtProyectoId = txtProyectoId;
	}

	public List<AlternativaStaDTO> getData() {
		try {
			if (data == null) {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				if (usuarioId == 1L) {
					data = businessDelegatorView.getDataAlternativaSta();
				} else {
					data = businessDelegatorView.getDataAlternativaStaByCompania(compania);
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<AlternativaStaDTO> alternativaStaDTO) {
		this.data = alternativaStaDTO;
	}

	public AlternativaStaDTO getSelectedAlternativaSta() {
		return selectedAlternativaSta;
	}

	public void setSelectedAlternativaSta(AlternativaStaDTO selectedAlternativaSta) {
		this.selectedAlternativaSta = selectedAlternativaSta;
	}

	public void setEntity(AlternativaSta entity) {
		this.entity = entity;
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

	public Long getAlternativaStaIdFinal() {
		return alternativaStaIdFinal;
	}

	public void setAlternativaStaIdFinal(Long alternativaStaIdFinal) {
		this.alternativaStaIdFinal = alternativaStaIdFinal;
	}

	public void setBtnModify(CommandButton btnModify) {
		this.btnModify = btnModify;
	}

	public CommandButton getBtnDelete() {
		return btnDelete;
	}

	public InputText getTxtDistanciaLinderosParaAreaUnificado() {
		return txtDistanciaLinderosParaAreaUnificado;
	}

	public void setTxtDistanciaLinderosParaAreaUnificado(InputText txtDistanciaLinderosParaAreaUnificado) {
		this.txtDistanciaLinderosParaAreaUnificado = txtDistanciaLinderosParaAreaUnificado;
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

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta() {
		return dataProyectoAlternativaSta;
	}

	public void setDataProyectoAlternativaSta(List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta) {
		this.dataProyectoAlternativaSta = dataProyectoAlternativaSta;
	}

	public List<AlternativaBeneficiosDTO> getdataAlternativaBeneficios() {
		return dataAlternativaBeneficios;
	}

	public void setdataAlternativaBeneficios(List<AlternativaBeneficiosDTO> dataAlternativaBeneficios) {
		this.dataAlternativaBeneficios = dataAlternativaBeneficios;
	}

	public List<AlternativaCostosDTO> getdataAlternativaCostos() {
		return dataAlternativaCostos;
	}

	public void setdataAlternativaCostos(List<AlternativaCostosDTO> dataAlternativaCostos) {
		this.dataAlternativaCostos = dataAlternativaCostos;
	}

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccion() {
		return dataProyectoCriteriosSeleccion;
	}

	public void setDataProyectoCriteriosSeleccion(List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) {
		this.dataProyectoCriteriosSeleccion = dataProyectoCriteriosSeleccion;
	}

	public ProyectoAlternativaStaDTO getSelectProyectoAlternativaSta() {
		return selectProyectoAlternativaSta;
	}

	public void setSelectProyectoAlternativaSta(ProyectoAlternativaStaDTO selectProyectoAlternativaSta) {
		this.selectProyectoAlternativaSta = selectProyectoAlternativaSta;
	}

	public AlternativaBeneficiosDTO getSelectProyectoBeneficios() {
		return selectProyectoBeneficios;
	}

	public void setSelectProyectoBeneficios(AlternativaBeneficiosDTO selectProyectoBeneficios) {
		this.selectProyectoBeneficios = selectProyectoBeneficios;
	}

	public AlternativaCostosDTO getSelectProyectoCostos() {
		return selectProyectoCostos;
	}

	public void setSelectProyectoCostos(AlternativaCostosDTO selectProyectoCostos) {
		this.selectProyectoCostos = selectProyectoCostos;
	}

	public ProyectoCriteriosSeleccionDTO getSelectProyectoCriteriosSeleccion() {
		return selectProyectoCriteriosSeleccion;
	}

	public void setSelectProyectoCriteriosSeleccion(ProyectoCriteriosSeleccionDTO selectProyectoCriteriosSeleccion) {
		this.selectProyectoCriteriosSeleccion = selectProyectoCriteriosSeleccion;
	}

	public List<Ciudad> getCiudad() {
		return ciudad;
	}

	public void setCiudad(List<Ciudad> ciudad) {
		this.ciudad = ciudad;
	}

	public void setTxtDescripcion(InputTextarea txtDescripcion) {
		this.txtDescripcion = txtDescripcion;
	}

	public void setTxtEstado(SelectOneRadio txtEstado) {
		this.txtEstado = txtEstado;
	}

	public void setTxtInfoAdicional(InputTextarea txtInfoAdicional) {
		this.txtInfoAdicional = txtInfoAdicional;
	}

	public void setTxtInfoAdicional2(InputTextarea txtInfoAdicional2) {
		this.txtInfoAdicional2 = txtInfoAdicional2;
	}

	public void setTxtNombre(InputTextarea txtNombre) {
		this.txtNombre = txtNombre;
	}

	public InputTextarea getTxtDescripcion() {
		return txtDescripcion;
	}

	public SelectOneRadio getTxtEstado() {
		return txtEstado;
	}

	public InputTextarea getTxtInfoAdicional() {
		return txtInfoAdicional;
	}

	public InputTextarea getTxtInfoAdicional2() {
		return txtInfoAdicional2;
	}

	public InputTextarea getTxtNombre() {
		return txtNombre;
	}

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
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

	public String actionDeleteSubAlternativaSta(ActionEvent evt) {
		try {
			selectSubAlternativaSta = (SubAlternativaStaDTO) (evt.getComponent().getAttributes()
					.get("selectSubAlternativaSta"));

			if (selectSubAlternativaSta.getSubAlternativaStaId() == null) {
				dataAlternativaSubAlternativaSta.remove(selectSubAlternativaSta);
			} else {
				Long id = new Long(selectSubAlternativaSta.getSubAlternativaStaId());
				SubAlternativaSta entity = businessDelegatorView.getSubAlternativaSta(id);
				businessDelegatorView.deleteSubAlternativaSta(entity);
				dataAlternativaSubAlternativaSta.remove(selectSubAlternativaSta);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String actionDeleteProyectoCriteriosSeleccion(ActionEvent evt) {
		try {
			selectProyectoCriteriosSeleccion = (ProyectoCriteriosSeleccionDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoCriteriosSeleccion"));

			if (selectProyectoCriteriosSeleccion.getProyectoCriteriosId() == null) {
				dataProyectoCriteriosSeleccion.remove(selectProyectoCriteriosSeleccion);
			} else {
				Long id = new Long(selectProyectoCriteriosSeleccion.getProyectoCriteriosId());
				ProyectoCriteriosSeleccion entity = businessDelegatorView.getProyectoCriteriosSeleccion(id);
				businessDelegatorView.deleteProyectoCriteriosSeleccion(entity);
				dataProyectoCriteriosSeleccion.remove(selectProyectoCriteriosSeleccion);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String actionDeleteProyectoCostos(ActionEvent evt) {
		try {
			selectProyectoCostos = (AlternativaCostosDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoCostos"));

			if (selectProyectoCostos.getAlternativaCostosId() == null) {
				dataAlternativaCostos.remove(selectProyectoCostos);
			} else {
				Long id = new Long(selectProyectoCostos.getAlternativaCostosId());
				AlternativaCostos entity = businessDelegatorView.getAlternativaCostos(id);
				businessDelegatorView.deleteAlternativaCostos(entity);
				dataAlternativaCostos.remove(selectProyectoCostos);
			}

			if (dataAlternativaCostos != null && dataAlternativaCostos.size() > 0) {
				visibleCostos = "visible";
				Double vpnCostos = 0.0;
				for (AlternativaCostosDTO valor : dataAlternativaCostos) {
					vpnCostos += valor.getValorVpn();
				}
				txtAcumuladoVpnCostos.setValue(vpnCostos);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String actionDeleteProyectoBeneficios(ActionEvent evt) {
		try {
			selectProyectoBeneficios = (AlternativaBeneficiosDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoBeneficios"));

			if (selectProyectoBeneficios.getAlternativaBeneficiosId() == null) {
				dataAlternativaBeneficios.remove(selectProyectoBeneficios);
			} else {
				Long id = new Long(selectProyectoBeneficios.getAlternativaBeneficiosId());
				AlternativaBeneficios entity = businessDelegatorView.getAlternativaBeneficios(id);
				businessDelegatorView.deleteAlternativaBeneficios(entity);
				dataAlternativaBeneficios.remove(selectProyectoBeneficios);
			}

			if (dataAlternativaBeneficios != null && dataAlternativaBeneficios.size() > 0) {
				visibleBeneficios = "visible";
				Double vpnBeneficios = 0.0;
				for (AlternativaBeneficiosDTO valor : dataAlternativaBeneficios) {
					vpnBeneficios += valor.getValorVpn();
				}
				txtAcumuladoVpnBeneficios.setValue(vpnBeneficios);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	/********** Agregar beneficios ***/
	public List<AlternativaBeneficiosDTO> getDataBeneficios() {

		if (dataAlternativaBeneficios == null || dataAlternativaBeneficios.size() == 0) {
			return null;
		} else {
			return dataAlternativaBeneficios;
		}

	}

	public void action_agregarBeneficios() throws Exception {
		Double tasaProyeccionBeneficiosVpn = FacesUtils.checkDouble(txtTasaProyeccionBeneficios);
		if (txtBeneficios.getValue() != null
				&& txtTipoTecnologia.getValue() != null & tasaProyeccionBeneficiosVpn != null) {
			Long beneficiosId = FacesUtils.checkLong(txtBeneficios);
			String tipoTecnologia = FacesUtils.checkString(txtTipoTecnologia);
			ListaBeneficios beneficios = businessDelegatorView.getListaBeneficios(beneficiosId);

			if (tipoTecnologia.equals(beneficios.getTipoTecnologia())
					|| beneficios.getTipoTecnologia().equals("Todas")) {

				String nombreBeneficio = beneficios.getNombre();
				Double valorBeneficios = FacesUtils.checkDouble(txtValorBeneficios);
				if (valorBeneficios == null) {
					valorBeneficios = 0.0;
				}

				Date fechaCreacion = new Date();

				Long usuarioId = new Long(getUsuarioIdSession());

				Double valorAnio0 = 0.0;
				Double valorAnio1 = 0.0;
				Double valorAnio2 = 0.0;
				Double valorAnio3 = 0.0;
				Double valorAnio4 = 0.0;
				Double valorAnio5 = 0.0;
				Double valorAnio6 = 0.0;
				Double valorAnio7 = 0.0;
				Double valorAnio8 = 0.0;
				Double valorAnio9 = 0.0;
				Double valorAnio10 = 0.0;
				Double valorAnio11 = 0.0;
				Double valorAnio12 = 0.0;
				Double valorAnio13 = 0.0;
				Double valorAnio14 = 0.0;
				Double valorAnio15 = 0.0;
				Double valorAnio16 = 0.0;
				Double valorAnio17 = 0.0;
				Double valorAnio18 = 0.0;
				Double valorAnio19 = 0.0;
				Double valorAnio20 = 0.0;
				Double valorAnio21 = 0.0;
				Double valorAnio22 = 0.0;
				Double valorAnio23 = 0.0;
				Double valorAnio24 = 0.0;
				Double valorAnio25 = 0.0;
				Double valorAnio26 = 0.0;
				Double valorAnio27 = 0.0;
				Double valorAnio28 = 0.0;
				Double valorAnio29 = 0.0;
				Double valorVpn = 0.0;

				int tamanoCadena = 0;
				if (selectedAniosProyeccionBeneficios != null) {
					String[] aux1 = selectedAniosProyeccionBeneficios;

					for (tamanoCadena = 0; tamanoCadena < aux1.length;) {

						if (aux1[tamanoCadena].toString().equals("0")) {
							valorAnio0 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("1")) {
							valorAnio1 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("2")) {
							valorAnio2 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("3")) {
							valorAnio3 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("4")) {
							valorAnio4 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("5")) {
							valorAnio5 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("6")) {
							valorAnio6 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("7")) {
							valorAnio7 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("8")) {
							valorAnio8 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("9")) {
							valorAnio9 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("10")) {
							valorAnio10 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("11")) {
							valorAnio11 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("12")) {
							valorAnio12 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("13")) {
							valorAnio13 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("14")) {
							valorAnio14 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("15")) {
							valorAnio15 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("16")) {
							valorAnio16 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("17")) {
							valorAnio17 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("18")) {
							valorAnio18 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("19")) {
							valorAnio19 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("20")) {
							valorAnio20 = valorBeneficios;
						}

						if (aux1[tamanoCadena].toString().equals("21")) {
							valorAnio21 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("22")) {
							valorAnio22 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("23")) {
							valorAnio23 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("24")) {
							valorAnio24 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("25")) {
							valorAnio25 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("26")) {
							valorAnio26 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("27")) {
							valorAnio27 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("28")) {
							valorAnio28 = valorBeneficios;
						}
						if (aux1[tamanoCadena].toString().equals("29")) {
							valorAnio29 = valorBeneficios;
						}

						tamanoCadena++;

					}

				}

				Double tasaFinal = (double) Math.round((tasaProyeccionBeneficiosVpn / 100) * 100) / 100;
				valorVpn = valorAnio0 + ((valorAnio1 / (double) Math.pow((1 + tasaFinal), 1))
						+ (valorAnio2 / (double) Math.pow((1 + tasaFinal), 2))
						+ (valorAnio3 / (double) Math.pow((1 + tasaFinal), 3))
						+ (valorAnio4 / (double) Math.pow((1 + tasaFinal), 4))
						+ (valorAnio5 / (double) Math.pow((1 + tasaFinal), 5))
						+ (valorAnio6 / (double) Math.pow((1 + tasaFinal), 6))
						+ (valorAnio7 / (double) Math.pow((1 + tasaFinal), 7))
						+ (valorAnio8 / (double) Math.pow((1 + tasaFinal), 8))
						+ (valorAnio9 / (double) Math.pow((1 + tasaFinal), 9))
						+ (valorAnio10 / (double) Math.pow((1 + tasaFinal), 10))
						+ (valorAnio11 / (double) Math.pow((1 + tasaFinal), 11))
						+ (valorAnio12 / (double) Math.pow((1 + tasaFinal), 12))
						+ (valorAnio13 / (double) Math.pow((1 + tasaFinal), 13))
						+ (valorAnio14 / (double) Math.pow((1 + tasaFinal), 14))
						+ (valorAnio15 / (double) Math.pow((1 + tasaFinal), 15))
						+ (valorAnio16 / (double) Math.pow((1 + tasaFinal), 16))
						+ (valorAnio17 / (double) Math.pow((1 + tasaFinal), 17))
						+ (valorAnio18 / (double) Math.pow((1 + tasaFinal), 18))
						+ (valorAnio19 / (double) Math.pow((1 + tasaFinal), 19))
						+ (valorAnio20 / (double) Math.pow((1 + tasaFinal), 20))
						+ (valorAnio21 / (double) Math.pow((1 + tasaFinal), 21))
						+ (valorAnio22 / (double) Math.pow((1 + tasaFinal), 22))
						+ (valorAnio23 / (double) Math.pow((1 + tasaFinal), 23))
						+ (valorAnio24 / (double) Math.pow((1 + tasaFinal), 24))
						+ (valorAnio25 / (double) Math.pow((1 + tasaFinal), 25))
						+ (valorAnio26 / (double) Math.pow((1 + tasaFinal), 26))
						+ (valorAnio27 / (double) Math.pow((1 + tasaFinal), 27))
						+ (valorAnio28 / (double) Math.pow((1 + tasaFinal), 28))
						+ (valorAnio29 / (double) Math.pow((1 + tasaFinal), 29)));

				valorVpn = (double) Math.round((valorVpn) * 100) / 100;
				valorBeneficios = valorAnio0 + valorAnio1 + valorAnio2 + valorAnio3 + valorAnio4 + valorAnio5
						+ valorAnio6 + valorAnio7 + valorAnio8 + valorAnio9 + valorAnio10 + valorAnio11 + valorAnio12
						+ valorAnio13 + valorAnio14 + valorAnio15 + valorAnio16 + valorAnio17 + valorAnio18
						+ valorAnio19 + valorAnio20 + valorAnio21 + valorAnio22 + valorAnio23 + valorAnio24
						+ valorAnio25 + valorAnio26 + valorAnio27 + valorAnio28 + valorAnio29;

				if (dataAlternativaBeneficios == null) {
					dataAlternativaBeneficios = new ArrayList<AlternativaBeneficiosDTO>();

				}
				boolean existeProducto = false;
				if (dataAlternativaBeneficios.size() > 0) {

					for (AlternativaBeneficiosDTO d : dataAlternativaBeneficios) {

						if (d.getListaBeneficiosId_ListaBeneficios().longValue() == beneficios.getListaBeneficiosId()
								.longValue()) {

							existeProducto = true;

							FacesContext.getCurrentInstance().addMessage(null,
									new FacesMessage(FacesMessage.SEVERITY_WARN,
											"El beneficio " + nombreBeneficio
													+ " ya fue agregado a la lista, por favor seleccione otro. ",
											"Upps!"));
							break;
						}
					}

				}

				if (existeProducto == false) {
					AlternativaBeneficiosDTO alternativaBeneficiosDTO2 = new AlternativaBeneficiosDTO();
					alternativaBeneficiosDTO2.setFechaCreacion(fechaCreacion);
					alternativaBeneficiosDTO2.setUsuarioCreacion(usuarioId);
					alternativaBeneficiosDTO2.setNombreBeneficio(nombreBeneficio);
					alternativaBeneficiosDTO2.setFechaModificacion(fechaCreacion);
					alternativaBeneficiosDTO2.setListaBeneficiosId_ListaBeneficios(beneficiosId);
					alternativaBeneficiosDTO2.setValorTotalBeneficios(valorBeneficios);

					alternativaBeneficiosDTO2.setValorAnio0(valorAnio0);
					alternativaBeneficiosDTO2.setValorAnio1(valorAnio1);
					alternativaBeneficiosDTO2.setValorAnio2(valorAnio2);
					alternativaBeneficiosDTO2.setValorAnio3(valorAnio3);
					alternativaBeneficiosDTO2.setValorAnio4(valorAnio4);
					alternativaBeneficiosDTO2.setValorAnio5(valorAnio5);
					alternativaBeneficiosDTO2.setValorAnio6(valorAnio6);
					alternativaBeneficiosDTO2.setValorAnio7(valorAnio7);
					alternativaBeneficiosDTO2.setValorAnio8(valorAnio8);
					alternativaBeneficiosDTO2.setValorAnio9(valorAnio9);
					alternativaBeneficiosDTO2.setValorAnio10(valorAnio10);
					alternativaBeneficiosDTO2.setValorAnio11(valorAnio11);
					alternativaBeneficiosDTO2.setValorAnio12(valorAnio12);
					alternativaBeneficiosDTO2.setValorAnio13(valorAnio13);
					alternativaBeneficiosDTO2.setValorAnio14(valorAnio14);
					alternativaBeneficiosDTO2.setValorAnio15(valorAnio15);
					alternativaBeneficiosDTO2.setValorAnio16(valorAnio16);
					alternativaBeneficiosDTO2.setValorAnio17(valorAnio17);
					alternativaBeneficiosDTO2.setValorAnio18(valorAnio18);
					alternativaBeneficiosDTO2.setValorAnio19(valorAnio19);
					alternativaBeneficiosDTO2.setValorAnio20(valorAnio20);
					alternativaBeneficiosDTO2.setValorAnio21(valorAnio21);
					alternativaBeneficiosDTO2.setValorAnio22(valorAnio22);
					alternativaBeneficiosDTO2.setValorAnio23(valorAnio23);
					alternativaBeneficiosDTO2.setValorAnio24(valorAnio24);
					alternativaBeneficiosDTO2.setValorAnio25(valorAnio25);
					alternativaBeneficiosDTO2.setValorAnio26(valorAnio26);
					alternativaBeneficiosDTO2.setValorAnio27(valorAnio27);
					alternativaBeneficiosDTO2.setValorAnio28(valorAnio28);
					alternativaBeneficiosDTO2.setValorAnio29(valorAnio29);
					alternativaBeneficiosDTO2.setTasaProyeccionVpn(tasaProyeccionBeneficiosVpn);
					alternativaBeneficiosDTO2.setValorVpn(valorVpn);

					Double totalBeneficios = 0.0;
					dataAlternativaBeneficios.add(alternativaBeneficiosDTO2);
					visibleBeneficios = "visible";

					if (dataAlternativaBeneficios != null && dataAlternativaBeneficios.size() > 0) {
						for (AlternativaBeneficiosDTO data : dataAlternativaBeneficios) {
							totalBeneficios += data.getValorVpn();
						}
						txtAcumuladoVpnBeneficios.setValue(totalBeneficios);
					}

				}
				tasaProyeccionBeneficiosVpn = null;
				usuarioId = null;
				fechaCreacion = null;
				nombreBeneficio = null;
				txtBeneficios.setValue(null);
				txtValorBeneficios.setValue(0.0);
				selectedAniosProyeccionBeneficios = null;
			} else {
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
						"Verifique  si el tipo de tecnologÃ­a asociada al Beneficio coincide con el de la alternativa de selecciÃ³n ",
						"Upps!"));

			}

		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Verifique que los campos tipo de tecnologÃ­a, beneficios  tenga datos. ", "Upps!"));

		}

	}

	/**** agregar costos **/
	public List<AlternativaCostosDTO> getCostos() {

		if (dataAlternativaCostos == null || dataAlternativaCostos.size() == 0) {
			return null;
		} else {
			return dataAlternativaCostos;
		}

	}

	public void action_agregarCostos() throws Exception {
		Double tasaProyeccionCostosVpn = FacesUtils.checkDouble(txtTasaProyeccionCostos);

		if (txtCostos.getValue() != null & txtTipoTecnologia.getValue() != null & tasaProyeccionCostosVpn != null) {
			Long costosId = FacesUtils.checkLong(txtCostos);
			String tipoTecnologia = FacesUtils.checkString(txtTipoTecnologia);
			ListaCostos costos = businessDelegatorView.getListaCostos(costosId);

			if (tipoTecnologia.equals(costos.getTipoTecnologia()) || costos.getTipoTecnologia().equals("Todas")) {

				String nombreCosto = costos.getNombre();
				Date fechaCreacion = new Date();
				Double valorCostos = FacesUtils.checkDouble(txtValorCostos);
				if (valorCostos == null) {
					valorCostos = 0.0;
				}
				Long usuarioId = new Long(getUsuarioIdSession());

				Double valorAnio0 = 0.0;
				Double valorAnio1 = 0.0;
				Double valorAnio2 = 0.0;
				Double valorAnio3 = 0.0;
				Double valorAnio4 = 0.0;
				Double valorAnio5 = 0.0;
				Double valorAnio6 = 0.0;
				Double valorAnio7 = 0.0;
				Double valorAnio8 = 0.0;
				Double valorAnio9 = 0.0;
				Double valorAnio10 = 0.0;
				Double valorAnio11 = 0.0;
				Double valorAnio12 = 0.0;
				Double valorAnio13 = 0.0;
				Double valorAnio14 = 0.0;
				Double valorAnio15 = 0.0;
				Double valorAnio16 = 0.0;
				Double valorAnio17 = 0.0;
				Double valorAnio18 = 0.0;
				Double valorAnio19 = 0.0;
				Double valorAnio20 = 0.0;
				Double valorAnio21 = 0.0;
				Double valorAnio22 = 0.0;
				Double valorAnio23 = 0.0;
				Double valorAnio24 = 0.0;
				Double valorAnio25 = 0.0;
				Double valorAnio26 = 0.0;
				Double valorAnio27 = 0.0;
				Double valorAnio28 = 0.0;
				Double valorAnio29 = 0.0;

				Double valorVpn = 0.0;

				int tamanoCadena = 0;
				if (selectedAniosProyeccionCostos != null) {
					String[] aux1 = selectedAniosProyeccionCostos;

					for (tamanoCadena = 0; tamanoCadena < aux1.length;) {

						if (aux1[tamanoCadena].toString().equals("0")) {
							valorAnio0 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("1")) {
							valorAnio1 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("2")) {
							valorAnio2 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("3")) {
							valorAnio3 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("4")) {
							valorAnio4 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("5")) {
							valorAnio5 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("6")) {
							valorAnio6 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("7")) {
							valorAnio7 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("8")) {
							valorAnio8 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("9")) {
							valorAnio9 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("10")) {
							valorAnio10 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("11")) {
							valorAnio11 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("12")) {
							valorAnio12 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("13")) {
							valorAnio13 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("14")) {
							valorAnio14 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("15")) {
							valorAnio15 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("16")) {
							valorAnio16 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("17")) {
							valorAnio17 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("18")) {
							valorAnio18 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("19")) {
							valorAnio19 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("20")) {
							valorAnio20 = valorCostos;
						}

						if (aux1[tamanoCadena].toString().equals("21")) {
							valorAnio21 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("22")) {
							valorAnio22 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("23")) {
							valorAnio23 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("24")) {
							valorAnio24 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("25")) {
							valorAnio25 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("26")) {
							valorAnio26 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("27")) {
							valorAnio27 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("28")) {
							valorAnio28 = valorCostos;
						}
						if (aux1[tamanoCadena].toString().equals("29")) {
							valorAnio29 = valorCostos;
						}

						tamanoCadena++;

					}

				}

				Double tasaFinal = (double) Math.round((tasaProyeccionCostosVpn / 100) * 100) / 100;
				valorVpn = valorAnio0 + ((valorAnio1 / (double) Math.pow((1 + tasaFinal), 1))
						+ (valorAnio2 / (double) Math.pow((1 + tasaFinal), 2))
						+ (valorAnio3 / (double) Math.pow((1 + tasaFinal), 3))
						+ (valorAnio4 / (double) Math.pow((1 + tasaFinal), 4))
						+ (valorAnio5 / (double) Math.pow((1 + tasaFinal), 5))
						+ (valorAnio6 / (double) Math.pow((1 + tasaFinal), 6))
						+ (valorAnio7 / (double) Math.pow((1 + tasaFinal), 7))
						+ (valorAnio8 / (double) Math.pow((1 + tasaFinal), 8))
						+ (valorAnio9 / (double) Math.pow((1 + tasaFinal), 9))
						+ (valorAnio10 / (double) Math.pow((1 + tasaFinal), 10))
						+ (valorAnio11 / (double) Math.pow((1 + tasaFinal), 11))
						+ (valorAnio12 / (double) Math.pow((1 + tasaFinal), 12))
						+ (valorAnio13 / (double) Math.pow((1 + tasaFinal), 13))
						+ (valorAnio14 / (double) Math.pow((1 + tasaFinal), 14))
						+ (valorAnio15 / (double) Math.pow((1 + tasaFinal), 15))
						+ (valorAnio16 / (double) Math.pow((1 + tasaFinal), 16))
						+ (valorAnio17 / (double) Math.pow((1 + tasaFinal), 17))
						+ (valorAnio18 / (double) Math.pow((1 + tasaFinal), 18))
						+ (valorAnio19 / (double) Math.pow((1 + tasaFinal), 19))
						+ (valorAnio20 / (double) Math.pow((1 + tasaFinal), 20))
						+ (valorAnio21 / (double) Math.pow((1 + tasaFinal), 21))
						+ (valorAnio22 / (double) Math.pow((1 + tasaFinal), 22))
						+ (valorAnio23 / (double) Math.pow((1 + tasaFinal), 23))
						+ (valorAnio24 / (double) Math.pow((1 + tasaFinal), 24))
						+ (valorAnio25 / (double) Math.pow((1 + tasaFinal), 25))
						+ (valorAnio26 / (double) Math.pow((1 + tasaFinal), 26))
						+ (valorAnio27 / (double) Math.pow((1 + tasaFinal), 27))
						+ (valorAnio28 / (double) Math.pow((1 + tasaFinal), 28))
						+ (valorAnio29 / (double) Math.pow((1 + tasaFinal), 29)));

				valorVpn = (double) Math.round((valorVpn) * 100) / 100;
				valorCostos = valorAnio0 + valorAnio1 + valorAnio2 + valorAnio3 + valorAnio4 + valorAnio5 + valorAnio6
						+ valorAnio7 + valorAnio8 + valorAnio9 + valorAnio10 + valorAnio11 + valorAnio12 + valorAnio13
						+ valorAnio14 + valorAnio15 + valorAnio16 + valorAnio17 + valorAnio18 + valorAnio19
						+ valorAnio20 + valorAnio21 + valorAnio22 + valorAnio23 + valorAnio24 + valorAnio25
						+ valorAnio26 + valorAnio27 + valorAnio28 + valorAnio29;

				if (dataAlternativaCostos == null) {
					dataAlternativaCostos = new ArrayList<AlternativaCostosDTO>();

				}

				boolean existeProducto = false;
				if (dataAlternativaCostos.size() > 0) {

					for (AlternativaCostosDTO d : dataAlternativaCostos) {

						if (d.getListaCostosId_ListaCostos().longValue() == costos.getListaCostosId().longValue()) {

							existeProducto = true;

							FacesContext.getCurrentInstance().addMessage(null,
									new FacesMessage(FacesMessage.SEVERITY_WARN,
											"El tipo de costo " + nombreCosto
													+ " ya fue agregado a la lista, por favor seleccione otro. ",
											"Upps!"));
							break;
						}
					}

				}

				if (existeProducto == false) {
					AlternativaCostosDTO alternativaCostosDTO2 = new AlternativaCostosDTO();
					alternativaCostosDTO2.setFechaCreacion(fechaCreacion);
					alternativaCostosDTO2.setUsuarioCreacion(usuarioId);
					alternativaCostosDTO2.setNombreCosto(nombreCosto);
					alternativaCostosDTO2.setFechaModificacion(fechaCreacion);
					alternativaCostosDTO2.setListaCostosId_ListaCostos(costosId);
					alternativaCostosDTO2.setValorTotalCostos(valorCostos);

					alternativaCostosDTO2.setValorAnio0(valorAnio0);
					alternativaCostosDTO2.setValorAnio1(valorAnio1);
					alternativaCostosDTO2.setValorAnio2(valorAnio2);
					alternativaCostosDTO2.setValorAnio3(valorAnio3);
					alternativaCostosDTO2.setValorAnio4(valorAnio4);
					alternativaCostosDTO2.setValorAnio5(valorAnio5);
					alternativaCostosDTO2.setValorAnio6(valorAnio6);
					alternativaCostosDTO2.setValorAnio7(valorAnio7);
					alternativaCostosDTO2.setValorAnio8(valorAnio8);
					alternativaCostosDTO2.setValorAnio9(valorAnio9);
					alternativaCostosDTO2.setValorAnio10(valorAnio10);
					alternativaCostosDTO2.setValorAnio11(valorAnio11);
					alternativaCostosDTO2.setValorAnio12(valorAnio12);
					alternativaCostosDTO2.setValorAnio13(valorAnio13);
					alternativaCostosDTO2.setValorAnio14(valorAnio14);
					alternativaCostosDTO2.setValorAnio15(valorAnio15);
					alternativaCostosDTO2.setValorAnio16(valorAnio16);
					alternativaCostosDTO2.setValorAnio17(valorAnio17);
					alternativaCostosDTO2.setValorAnio18(valorAnio18);
					alternativaCostosDTO2.setValorAnio19(valorAnio19);
					alternativaCostosDTO2.setValorAnio20(valorAnio20);
					alternativaCostosDTO2.setValorAnio21(valorAnio21);
					alternativaCostosDTO2.setValorAnio22(valorAnio22);
					alternativaCostosDTO2.setValorAnio23(valorAnio23);
					alternativaCostosDTO2.setValorAnio24(valorAnio24);
					alternativaCostosDTO2.setValorAnio25(valorAnio25);
					alternativaCostosDTO2.setValorAnio26(valorAnio26);
					alternativaCostosDTO2.setValorAnio27(valorAnio27);
					alternativaCostosDTO2.setValorAnio28(valorAnio28);
					alternativaCostosDTO2.setValorAnio29(valorAnio29);
					alternativaCostosDTO2.setTasaProyeccionVpn(tasaProyeccionCostosVpn);
					alternativaCostosDTO2.setValorVpn(valorVpn);

					dataAlternativaCostos.add(alternativaCostosDTO2);
					visibleCostos = "visible";
					Double totalCostos = 0.0;
					if (dataAlternativaCostos != null && dataAlternativaCostos.size() > 0) {
						for (AlternativaCostosDTO data : dataAlternativaCostos) {
							totalCostos += data.getValorVpn();
						}
						txtAcumuladoVpnCostos.setValue(totalCostos);
					}

				}
				tasaProyeccionCostosVpn = null;
				usuarioId = null;
				fechaCreacion = null;
				nombreCosto = null;
				txtCostos.setValue(null);
				txtValorCostos.setValue(0.0);
				selectedAniosProyeccionCostos = null;

			} else {
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
						"Verifique  si el tipo de tecnologÃ­a asociada al costo coincide con el de la alternativa de selecciÃ³n ",
						"Upps!"));

			}
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Verifique que los campos tipo de tecnologÃ­a, costos  tenga datos. ", "Upps!"));

		}

	}

	/**** agregar AlternativasSta **/
	public List<SubAlternativaStaDTO> getSubAlternativasSta() {

		if (dataAlternativaSubAlternativaSta == null || dataAlternativaSubAlternativaSta.size() == 0) {
			return null;
		} else {
			return dataAlternativaSubAlternativaSta;
		}

	}

	public void action_agregarSubAlternativaSta() throws Exception {

		if (txtSubAlternativaSta.getValue() != null) {

			String nombreAlternativaSta = FacesUtils.checkString(txtSubAlternativaSta);
			Date fechaCreacion = new Date();

			Long usuarioId = new Long(getUsuarioIdSession());

			if (dataAlternativaSubAlternativaSta == null) {
				dataAlternativaSubAlternativaSta = new ArrayList<SubAlternativaStaDTO>();

			}

			boolean existeProducto = false;
			if (dataAlternativaSubAlternativaSta.size() > 0) {

				for (SubAlternativaStaDTO d : dataAlternativaSubAlternativaSta) {

					if (d.getNombre().equals(nombreAlternativaSta)) {

						existeProducto = true;

						FacesContext.getCurrentInstance()
								.addMessage(null,
										new FacesMessage(FacesMessage.SEVERITY_WARN,
												"La sub-alternativa  " + nombreAlternativaSta
														+ " ya fue agregada a la lista, por favor seleccione otro. ",
												"Upps!"));
						break;
					}
				}

			}

			if (existeProducto == false) {

				SubAlternativaStaDTO subAlternativaStaDTO2 = new SubAlternativaStaDTO();
				subAlternativaStaDTO2.setFechaCreacion(fechaCreacion);
				subAlternativaStaDTO2.setUsuarioCreacion(usuarioId);
				subAlternativaStaDTO2.setNombre(nombreAlternativaSta);
				subAlternativaStaDTO2.setFechaModificacion(fechaCreacion);

				if (dataAlternativaSubAlternativaSta.size() < 10) {
					dataAlternativaSubAlternativaSta.add(subAlternativaStaDTO2);
				} else {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se pueden agregar mÃ¡s de 10 alternativas de selecciÃ³n ", "Upps!"));
				}
			}

			usuarioId = null;
			fechaCreacion = null;
			nombreAlternativaSta = null;

		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Upps!",
					"Verifique que el campo sub-alternativa de selecciÃ³n tenga datos  "));

		}

	}

	public SelectOneMenu getTxtBeneficios() {
		return txtBeneficios;
	}

	public void setTxtBeneficios(SelectOneMenu txtBeneficios) {
		this.txtBeneficios = txtBeneficios;
	}

	public SelectOneMenu getTxtCostos() {
		return txtCostos;
	}

	public void setTxtCostos(SelectOneMenu txtCostos) {
		this.txtCostos = txtCostos;
	}

	public InputText getTxtAlternativaStaId() {
		return txtAlternativaStaId;
	}

	public void setTxtAlternativaStaId(InputText txtAlternativaStaId) {
		this.txtAlternativaStaId = txtAlternativaStaId;
	}

	public SelectOneMenu getTxtCriterioSeleccion() {
		return txtCriterioSeleccion;
	}

	public void setTxtCriterioSeleccion(SelectOneMenu txtCriterioSeleccion) {
		this.txtCriterioSeleccion = txtCriterioSeleccion;
	}

	public CommandButton getAgregarBeneficios() {
		return agregarBeneficios;
	}

	public void setAgregarBeneficios(CommandButton agregarBeneficios) {
		this.agregarBeneficios = agregarBeneficios;
	}

	public CommandButton getAgregarCriterios() {
		return agregarCriterios;
	}

	public void setAgregarCriterios(CommandButton agregarCriterios) {
		this.agregarCriterios = agregarCriterios;
	}

	public CommandButton getAgregarCostos() {
		return agregarCostos;
	}

	public void setAgregarCostos(CommandButton agregarCostos) {
		this.agregarCostos = agregarCostos;
	}

	public CommandButton getAgregarSubAlternativaSta() {
		return agregarSubAlternativaSta;
	}

	public void setAgregarSubAlternativaSta(CommandButton agregarSubAlternativaSta) {
		this.agregarSubAlternativaSta = agregarSubAlternativaSta;
	}

	public SelectItem[] getSelectItemSubAlternativaSta() {

		if (subAlternativaSta == null || subAlternativaSta.size() == 0) {
			try {
				List<SubAlternativaSta> lista = null;
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());

				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInSubAlternativaSta(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInSubAlternativaSta(condicion, null, null);

				}
				selectItemSubAlternativaSta = new SelectItem[lista.size()];

				int i = 0;
				for (SubAlternativaSta c : lista) {
					selectItemSubAlternativaSta[i] = new SelectItem(c.getSubAlternativaStaId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemSubAlternativaSta;
	}

	public void setSelectItemSubAlternativaSta(SelectItem[] selectItemSubAlternativaSta) {
		this.selectItemSubAlternativaSta = selectItemSubAlternativaSta;
	}

	public SelectItem[] getSelectItemCostos() {

		if (costos == null || costos.size() == 0) {
			try {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<ListaCostos> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInListaCostos(condicion, null, null);
					selectItemCostos = new SelectItem[lista.size()];
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInListaCostos(condicion, null, null);
					selectItemCostos = new SelectItem[lista.size()];
				}

				int i = 0;
				for (ListaCostos c : lista) {
					selectItemCostos[i] = new SelectItem(c.getListaCostosId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemCostos;
	}

	public void setSelectItemCostos(SelectItem[] selectItemCostos) {
		this.selectItemCostos = selectItemCostos;
	}

	public SelectItem[] getSelectItemBeneficios() {

		if (beneficios == null || beneficios.size() == 0) {
			try {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<ListaBeneficios> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInListaBeneficios(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInListaBeneficios(condicion, null, null);
				}
				selectItemBeneficios = new SelectItem[lista.size()];

				int i = 0;
				for (ListaBeneficios c : lista) {
					selectItemBeneficios[i] = new SelectItem(c.getListaBeneficiosId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemBeneficios;
	}

	public void setSelectItemBeneficios(SelectItem[] selectItemBeneficios) {
		this.selectItemBeneficios = selectItemBeneficios;
	}

	public SelectItem[] getSelectItemCriterioSeleccion() {

		if (criterioSeleccion == null || criterioSeleccion.size() == 0) {
			try {
				List<CriterioSeleccion> lista = null;
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null, null);
				}
				selectItemCriterioSeleccion = new SelectItem[lista.size()];

				int i = 0;
				for (CriterioSeleccion c : lista) {
					selectItemCriterioSeleccion[i] = new SelectItem(c.getCriterioSeleccionId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemCriterioSeleccion;
	}

	public void setSelectItemCriterioSeleccion(SelectItem[] selectItemCriterioSeleccion) {
		this.selectItemCriterioSeleccion = selectItemCriterioSeleccion;
	}

	public InputText getTxtAnioBase() {
		return txtAnioBase;
	}

	public void setTxtAnioBase(InputText txtAnioBase) {
		this.txtAnioBase = txtAnioBase;
	}

	public InputText getTxtAnioProyeccion() {
		return txtAnioProyeccion;
	}

	public void setTxtAnioProyeccion(InputText txtAnioProyeccion) {
		this.txtAnioProyeccion = txtAnioProyeccion;
	}

	public InputText getTxtAreaDeInfiltracionProy() {
		return txtAreaDeInfiltracionProy;
	}

	public void setTxtAreaDeInfiltracionProy(InputText txtAreaDeInfiltracionProy) {
		this.txtAreaDeInfiltracionProy = txtAreaDeInfiltracionProy;
	}

	public InputText getTxtCargaDbo5Proy() {
		return txtCargaDbo5Proy;
	}

	public void setTxtCargaDbo5Proy(InputText txtCargaDbo5Proy) {
		this.txtCargaDbo5Proy = txtCargaDbo5Proy;
	}

	public InputText getTxtCargaDqoProy() {
		return txtCargaDqoProy;
	}

	public void setTxtCargaDqoProy(InputText txtCargaDqoProy) {
		this.txtCargaDqoProy = txtCargaDqoProy;
	}

	public InputText getTxtCargaSstProy() {
		return txtCargaSstProy;
	}

	public void setTxtCargaSstProy(InputText txtCargaSstProy) {
		this.txtCargaSstProy = txtCargaSstProy;
	}

	public InputText getTxtCaudalDeInfiltracionProy() {
		return txtCaudalDeInfiltracionProy;
	}

	public void setTxtCaudalDeInfiltracionProy(InputText txtCaudalDeInfiltracionProy) {
		this.txtCaudalDeInfiltracionProy = txtCaudalDeInfiltracionProy;
	}

	public InputText getTxtCaudalMaximoProy() {
		return txtCaudalMaximoProy;
	}

	public void setTxtCaudalMaximoProy(InputText txtCaudalMaximoProy) {
		this.txtCaudalMaximoProy = txtCaudalMaximoProy;
	}

	public InputText getTxtCaudalMedioDiarioProy() {
		return txtCaudalMedioDiarioProy;
	}

	public void setTxtCaudalMedioDiarioProy(InputText txtCaudalMedioDiarioProy) {
		this.txtCaudalMedioDiarioProy = txtCaudalMedioDiarioProy;
	}

	public InputText getTxtCaudalNoResidencialProy() {
		return txtCaudalNoResidencialProy;
	}

	public void setTxtCaudalNoResidencialProy(InputText txtCaudalNoResidencialProy) {
		this.txtCaudalNoResidencialProy = txtCaudalNoResidencialProy;
	}

	public InputNumber getTxtsubtotalOMSecun() {
		return txtsubtotalOMSecun;
	}

	public void setTxtsubtotalOMSecun(InputNumber txtsubtotalOMSecun) {
		this.txtsubtotalOMSecun = txtsubtotalOMSecun;
	}

	public InputText getTxtCaudalonDeAguaResidencialDomesticaProy() {
		return txtCaudalonDeAguaResidencialDomesticaProy;
	}

	public void setTxtCaudalonDeAguaResidencialDomesticaProy(InputText txtCaudalonDeAguaResidencialDomesticaProy) {
		this.txtCaudalonDeAguaResidencialDomesticaProy = txtCaudalonDeAguaResidencialDomesticaProy;
	}

	public InputText getTxtCoeficienteDeInfiltracionProy() {
		return txtCoeficienteDeInfiltracionProy;
	}

	public void setTxtCoeficienteDeInfiltracionProy(InputText txtCoeficienteDeInfiltracionProy) {
		this.txtCoeficienteDeInfiltracionProy = txtCoeficienteDeInfiltracionProy;
	}

	public InputText getTxtCoeficonDeRetornoProy() {
		return txtCoeficonDeRetornoProy;
	}

	public void setTxtCoeficonDeRetornoProy(InputText txtCoeficonDeRetornoProy) {
		this.txtCoeficonDeRetornoProy = txtCoeficonDeRetornoProy;
	}

	public InputText getTxtDboProy() {
		return txtDboProy;
	}

	public void setTxtDboProy(InputText txtDboProy) {
		this.txtDboProy = txtDboProy;
	}

	public InputText getTxtDotacionNetaProy() {
		return txtDotacionNetaProy;
	}

	public void setTxtDotacionNetaProy(InputText txtDotacionNetaProy) {
		this.txtDotacionNetaProy = txtDotacionNetaProy;
	}

	public InputText getTxtDqoProy() {
		return txtDqoProy;
	}

	public void setTxtDqoProy(InputText txtDqoProy) {
		this.txtDqoProy = txtDqoProy;
	}

	public InputText getTxtFactorMayoracionDiarioProy() {
		return txtFactorMayoracionDiarioProy;
	}

	public void setTxtFactorMayoracionDiarioProy(InputText txtFactorMayoracionDiarioProy) {
		this.txtFactorMayoracionDiarioProy = txtFactorMayoracionDiarioProy;
	}

	public InputText getTxtPoblacionProy() {
		return txtPoblacionProy;
	}

	public void setTxtPoblacionProy(InputText txtPoblacionProy) {
		this.txtPoblacionProy = txtPoblacionProy;
	}

	public InputText getTxtSstProy() {
		return txtSstProy;
	}

	public void setTxtSstProy(InputText txtSstProy) {
		this.txtSstProy = txtSstProy;
	}

	public List<CriterioSeleccion> getCriterioSeleccion() {
		return criterioSeleccion;
	}

	public void setCriterioSeleccion(List<CriterioSeleccion> criterioSeleccion) {
		this.criterioSeleccion = criterioSeleccion;
	}

	public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficios() {
		return dataAlternativaBeneficios;
	}

	public void setDataAlternativaBeneficios(List<AlternativaBeneficiosDTO> dataAlternativaBeneficios) {
		this.dataAlternativaBeneficios = dataAlternativaBeneficios;
	}

	public List<SubAlternativaStaDTO> getDataAlternativaSubAlternativaSta() {
		return dataAlternativaSubAlternativaSta;
	}

	public void setDataAlternativaSubAlternativaSta(List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta) {
		this.dataAlternativaSubAlternativaSta = dataAlternativaSubAlternativaSta;
	}

	public List<AlternativaCostosDTO> getDataAlternativaCostos() {
		return dataAlternativaCostos;
	}

	public void setDataAlternativaCostos(List<AlternativaCostosDTO> dataAlternativaCostos) {
		this.dataAlternativaCostos = dataAlternativaCostos;
	}

	public SelectOneMenu getTxtTipoTecnologia() {
		return txtTipoTecnologia;
	}

	public void setTxtTipoTecnologia(SelectOneMenu txtTipoTecnologia) {
		this.txtTipoTecnologia = txtTipoTecnologia;
	}

	public InputText getTxtSubAlternativaSta() {
		return txtSubAlternativaSta;
	}

	public void setTxtSubAlternativaSta(InputText txtSubAlternativaSta) {
		this.txtSubAlternativaSta = txtSubAlternativaSta;
	}

	public InputText getTxtValorBeneficios() {
		return txtValorBeneficios;
	}

	public void setTxtValorBeneficios(InputText txtValorBeneficios) {
		this.txtValorBeneficios = txtValorBeneficios;
	}

	public InputText getTxtValorCostos() {
		return txtValorCostos;
	}

	public void setTxtValorCostos(InputText txtValorCostos) {
		this.txtValorCostos = txtValorCostos;
	}

	public InputNumber getTxtValorAcumuladoCostos() {
		return txtValorAcumuladoCostos;
	}

	public void setTxtValorAcumuladoCostos(InputNumber txtValorAcumuladoCostos) {
		this.txtValorAcumuladoCostos = txtValorAcumuladoCostos;
	}

	public InputNumber getTxtValorAcumuladoBeneficios() {
		return txtValorAcumuladoBeneficios;
	}

	public void setTxtValorAcumuladoBeneficios(InputNumber txtValorAcumuladoBeneficios) {
		this.txtValorAcumuladoBeneficios = txtValorAcumuladoBeneficios;
	}

	public int getActiveTapIndex() {
		return activeTapIndex;
	}

	public void setActiveTapIndex(int activeTapIndex) {
		this.activeTapIndex = activeTapIndex;
	}

	public List<String> getAniosProyeccionCostos() {

		aniosProyeccionCostos = new ArrayList<String>();
		aniosProyeccionCostos.add("0");
		aniosProyeccionCostos.add("1");
		aniosProyeccionCostos.add("2");
		aniosProyeccionCostos.add("3");
		aniosProyeccionCostos.add("4");
		aniosProyeccionCostos.add("5");
		aniosProyeccionCostos.add("6");
		aniosProyeccionCostos.add("7");
		aniosProyeccionCostos.add("8");
		aniosProyeccionCostos.add("9");
		aniosProyeccionCostos.add("10");
		aniosProyeccionCostos.add("11");
		aniosProyeccionCostos.add("12");
		aniosProyeccionCostos.add("13");
		aniosProyeccionCostos.add("14");
		aniosProyeccionCostos.add("15");
		aniosProyeccionCostos.add("16");
		aniosProyeccionCostos.add("17");
		aniosProyeccionCostos.add("18");
		aniosProyeccionCostos.add("19");
		aniosProyeccionCostos.add("20");
		aniosProyeccionCostos.add("21");
		aniosProyeccionCostos.add("22");
		aniosProyeccionCostos.add("23");
		aniosProyeccionCostos.add("24");
		aniosProyeccionCostos.add("25");
		aniosProyeccionCostos.add("26");
		aniosProyeccionCostos.add("27");
		aniosProyeccionCostos.add("28");
		aniosProyeccionCostos.add("29");

		return aniosProyeccionCostos;
	}

	public List<String> getAniosProyeccionBeneficios() {

		aniosProyeccionBeneficios = new ArrayList<String>();
		aniosProyeccionBeneficios.add("0");
		aniosProyeccionBeneficios.add("1");
		aniosProyeccionBeneficios.add("2");
		aniosProyeccionBeneficios.add("3");
		aniosProyeccionBeneficios.add("4");
		aniosProyeccionBeneficios.add("5");
		aniosProyeccionBeneficios.add("6");
		aniosProyeccionBeneficios.add("7");
		aniosProyeccionBeneficios.add("8");
		aniosProyeccionBeneficios.add("9");
		aniosProyeccionBeneficios.add("10");
		aniosProyeccionBeneficios.add("11");
		aniosProyeccionBeneficios.add("12");
		aniosProyeccionBeneficios.add("13");
		aniosProyeccionBeneficios.add("14");
		aniosProyeccionBeneficios.add("15");
		aniosProyeccionBeneficios.add("16");
		aniosProyeccionBeneficios.add("17");
		aniosProyeccionBeneficios.add("18");
		aniosProyeccionBeneficios.add("19");
		aniosProyeccionBeneficios.add("20");
		aniosProyeccionBeneficios.add("21");
		aniosProyeccionBeneficios.add("22");
		aniosProyeccionBeneficios.add("23");
		aniosProyeccionBeneficios.add("24");
		aniosProyeccionBeneficios.add("25");
		aniosProyeccionBeneficios.add("26");
		aniosProyeccionBeneficios.add("27");
		aniosProyeccionBeneficios.add("28");
		aniosProyeccionBeneficios.add("29");

		return aniosProyeccionBeneficios;
	}

	public void setAniosProyeccionCostos(List<String> aniosProyeccionCostos) {
		this.aniosProyeccionCostos = aniosProyeccionCostos;
	}

	public void setAniosProyeccionBeneficios(List<String> aniosProyeccionBeneficios) {
		this.aniosProyeccionBeneficios = aniosProyeccionBeneficios;
	}

	public void onCellEditCostos(CellEditEvent evt) throws Exception {

		Long alternativaStaId = FacesUtils.checkLong(txtAlternativaStaId);
		selectProyectoCostos = null;
		if (alternativaStaId != null) {
			// caso 1 : la tabla transaccional no tiene valores
			selectProyectoCostos = (AlternativaCostosDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoCostos"));

			if (selectProyectoCostos.getAlternativaCostosId() != null) {

				Long alternativaCostosId = selectProyectoCostos.getAlternativaCostosId().longValue();

				String columnaCell = evt.getColumn().getHeaderText();

				Object oldValue = evt.getOldValue();
				Object newValue = evt.getNewValue();

				if (newValue != null) {

					entityCostos = null;
					entityCostos = businessDelegatorView.getAlternativaCostos(alternativaCostosId);

					if (columnaCell.equals("AÃ±o 0")) {

						entityCostos.setValorAnio0(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 1")) {
						entityCostos.setValorAnio1(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 2")) {
						entityCostos.setValorAnio2(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 3")) {
						entityCostos.setValorAnio3(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 4")) {
						entityCostos.setValorAnio4(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 5")) {
						entityCostos.setValorAnio5(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 6")) {
						entityCostos.setValorAnio6(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 7")) {
						entityCostos.setValorAnio7(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 8")) {
						entityCostos.setValorAnio8(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 9")) {
						entityCostos.setValorAnio9(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 10")) {
						entityCostos.setValorAnio10(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 11")) {
						entityCostos.setValorAnio11(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 12")) {
						entityCostos.setValorAnio12(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 13")) {
						entityCostos.setValorAnio13(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 14")) {
						entityCostos.setValorAnio14(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 15")) {
						entityCostos.setValorAnio15(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 16")) {
						entityCostos.setValorAnio16(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 17")) {
						entityCostos.setValorAnio17(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 18")) {
						entityCostos.setValorAnio18(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 19")) {
						entityCostos.setValorAnio19(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 20")) {
						entityCostos.setValorAnio20(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 21")) {
						entityCostos.setValorAnio21(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 22")) {
						entityCostos.setValorAnio22(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 23")) {
						entityCostos.setValorAnio23(Double.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("AÃ±o 24")) {
						entityCostos.setValorAnio24(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 25")) {
						entityCostos.setValorAnio25(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 26")) {
						entityCostos.setValorAnio26(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 27")) {
						entityCostos.setValorAnio27(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 28")) {
						entityCostos.setValorAnio28(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 29")) {
						entityCostos.setValorAnio29(Double.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("Tasa")) {
						entityCostos.setTasaProyeccionVpn(Double.valueOf(evt.getNewValue().toString()));
					}

					if (newValue != null && !newValue.equals(oldValue)) {
						FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Cell Changed",
								"Old: " + oldValue + ", New:" + newValue);
						FacesContext.getCurrentInstance().addMessage(null, msg);

					}

					Double tasaFinal = (double) Math.round((entityCostos.getTasaProyeccionVpn() / 100) * 100) / 100;
					Double valorVpn = entityCostos.getValorAnio0()
							+ ((entityCostos.getValorAnio1() / (double) Math.pow((1 + tasaFinal), 1))
									+ (entityCostos.getValorAnio2() / (double) Math.pow((1 + tasaFinal), 2))
									+ (entityCostos.getValorAnio3() / (double) Math.pow((1 + tasaFinal), 3))
									+ (entityCostos.getValorAnio4() / (double) Math.pow((1 + tasaFinal), 4))
									+ (entityCostos.getValorAnio5() / (double) Math.pow((1 + tasaFinal), 5))
									+ (entityCostos.getValorAnio6() / (double) Math.pow((1 + tasaFinal), 6))
									+ (entityCostos.getValorAnio7() / (double) Math.pow((1 + tasaFinal), 7))
									+ (entityCostos.getValorAnio8() / (double) Math.pow((1 + tasaFinal), 8))
									+ (entityCostos.getValorAnio9() / (double) Math.pow((1 + tasaFinal), 9))
									+ (entityCostos.getValorAnio10() / (double) Math.pow((1 + tasaFinal), 10))
									+ (entityCostos.getValorAnio11() / (double) Math.pow((1 + tasaFinal), 11))
									+ (entityCostos.getValorAnio12() / (double) Math.pow((1 + tasaFinal), 12))
									+ (entityCostos.getValorAnio13() / (double) Math.pow((1 + tasaFinal), 13))
									+ (entityCostos.getValorAnio14() / (double) Math.pow((1 + tasaFinal), 14))
									+ (entityCostos.getValorAnio15() / (double) Math.pow((1 + tasaFinal), 15))
									+ (entityCostos.getValorAnio16() / (double) Math.pow((1 + tasaFinal), 16))
									+ (entityCostos.getValorAnio17() / (double) Math.pow((1 + tasaFinal), 17))
									+ (entityCostos.getValorAnio18() / (double) Math.pow((1 + tasaFinal), 18))
									+ (entityCostos.getValorAnio19() / (double) Math.pow((1 + tasaFinal), 19))
									+ (entityCostos.getValorAnio20() / (double) Math.pow((1 + tasaFinal), 20))
									+ (entityCostos.getValorAnio21() / (double) Math.pow((1 + tasaFinal), 21))
									+ (entityCostos.getValorAnio22() / (double) Math.pow((1 + tasaFinal), 22))
									+ (entityCostos.getValorAnio23() / (double) Math.pow((1 + tasaFinal), 23))
									+ (entityCostos.getValorAnio24() / (double) Math.pow((1 + tasaFinal), 24))
									+ (entityCostos.getValorAnio25() / (double) Math.pow((1 + tasaFinal), 25))
									+ (entityCostos.getValorAnio26() / (double) Math.pow((1 + tasaFinal), 26))
									+ (entityCostos.getValorAnio27() / (double) Math.pow((1 + tasaFinal), 27))
									+ (entityCostos.getValorAnio28() / (double) Math.pow((1 + tasaFinal), 28))
									+ (entityCostos.getValorAnio29() / (double) Math.pow((1 + tasaFinal), 29)));

					valorVpn = (double) Math.round((valorVpn) * 100) / 100;
					entityCostos.setValorVpn(valorVpn);

					Double valorCostos = entityCostos.getValorAnio0() + entityCostos.getValorAnio1()
							+ entityCostos.getValorAnio2() + entityCostos.getValorAnio3() + entityCostos.getValorAnio4()
							+ entityCostos.getValorAnio5() + entityCostos.getValorAnio6() + entityCostos.getValorAnio7()
							+ entityCostos.getValorAnio8() + entityCostos.getValorAnio9()
							+ entityCostos.getValorAnio10() + entityCostos.getValorAnio11()
							+ entityCostos.getValorAnio12() + entityCostos.getValorAnio13()
							+ entityCostos.getValorAnio14() + entityCostos.getValorAnio15()
							+ entityCostos.getValorAnio16() + entityCostos.getValorAnio17()
							+ entityCostos.getValorAnio18() + entityCostos.getValorAnio1()
							+ entityCostos.getValorAnio20() + entityCostos.getValorAnio21()
							+ entityCostos.getValorAnio22() + entityCostos.getValorAnio23()
							+ entityCostos.getValorAnio24() + entityCostos.getValorAnio25()
							+ entityCostos.getValorAnio26() + entityCostos.getValorAnio27()
							+ entityCostos.getValorAnio28() + entityCostos.getValorAnio29();

					entityCostos.setValorTotalCostos(valorCostos);

					entity = businessDelegatorView.getAlternativaSta(alternativaStaId);
					entityCostos.setAlternativaSta(entity);
					businessDelegatorView.updateAlternativaCostos(entityCostos);

					selectProyectoCostos = null;
					entityCostos = null;

					dataAlternativaCostos = null;
					dataAlternativaCostos = businessDelegatorView
							.getDataAlternativaCostosByAlternativa(alternativaStaId);

				} else {

					dataAlternativaCostos = null;
					dataAlternativaCostos = businessDelegatorView
							.getDataAlternativaCostosByAlternativa(alternativaStaId);

				}

			} else {
				Double tasaFinal = (double) Math.round((selectProyectoCostos.getTasaProyeccionVpn() / 100) * 100) / 100;
				Double valorVpn = selectProyectoCostos.getValorAnio0()
						+ ((selectProyectoCostos.getValorAnio1() / (double) Math.pow((1 + tasaFinal), 1))
								+ (selectProyectoCostos.getValorAnio2() / (double) Math.pow((1 + tasaFinal), 2))
								+ (selectProyectoCostos.getValorAnio3() / (double) Math.pow((1 + tasaFinal), 3))
								+ (selectProyectoCostos.getValorAnio4() / (double) Math.pow((1 + tasaFinal), 4))
								+ (selectProyectoCostos.getValorAnio5() / (double) Math.pow((1 + tasaFinal), 5))
								+ (selectProyectoCostos.getValorAnio6() / (double) Math.pow((1 + tasaFinal), 6))
								+ (selectProyectoCostos.getValorAnio7() / (double) Math.pow((1 + tasaFinal), 7))
								+ (selectProyectoCostos.getValorAnio8() / (double) Math.pow((1 + tasaFinal), 8))
								+ (selectProyectoCostos.getValorAnio9() / (double) Math.pow((1 + tasaFinal), 9))
								+ (selectProyectoCostos.getValorAnio10() / (double) Math.pow((1 + tasaFinal), 10))
								+ (selectProyectoCostos.getValorAnio11() / (double) Math.pow((1 + tasaFinal), 11))
								+ (selectProyectoCostos.getValorAnio12() / (double) Math.pow((1 + tasaFinal), 12))
								+ (selectProyectoCostos.getValorAnio13() / (double) Math.pow((1 + tasaFinal), 13))
								+ (selectProyectoCostos.getValorAnio14() / (double) Math.pow((1 + tasaFinal), 14))
								+ (selectProyectoCostos.getValorAnio15() / (double) Math.pow((1 + tasaFinal), 15))
								+ (selectProyectoCostos.getValorAnio16() / (double) Math.pow((1 + tasaFinal), 16))
								+ (selectProyectoCostos.getValorAnio17() / (double) Math.pow((1 + tasaFinal), 17))
								+ (selectProyectoCostos.getValorAnio18() / (double) Math.pow((1 + tasaFinal), 18))
								+ (selectProyectoCostos.getValorAnio19() / (double) Math.pow((1 + tasaFinal), 19))
								+ (selectProyectoCostos.getValorAnio20() / (double) Math.pow((1 + tasaFinal), 20))
								+ (selectProyectoCostos.getValorAnio21() / (double) Math.pow((1 + tasaFinal), 21))
								+ (selectProyectoCostos.getValorAnio22() / (double) Math.pow((1 + tasaFinal), 22))
								+ (selectProyectoCostos.getValorAnio23() / (double) Math.pow((1 + tasaFinal), 23))
								+ (selectProyectoCostos.getValorAnio24() / (double) Math.pow((1 + tasaFinal), 24))
								+ (selectProyectoCostos.getValorAnio25() / (double) Math.pow((1 + tasaFinal), 25))
								+ (selectProyectoCostos.getValorAnio26() / (double) Math.pow((1 + tasaFinal), 26))
								+ (selectProyectoCostos.getValorAnio27() / (double) Math.pow((1 + tasaFinal), 27))
								+ (selectProyectoCostos.getValorAnio28() / (double) Math.pow((1 + tasaFinal), 28))
								+ (selectProyectoCostos.getValorAnio29() / (double) Math.pow((1 + tasaFinal), 29)));

				valorVpn = (double) Math.round((valorVpn) * 100) / 100;
				Double valorTotal = selectProyectoCostos.getValorAnio0() + selectProyectoCostos.getValorAnio1()
						+ selectProyectoCostos.getValorAnio2() + selectProyectoCostos.getValorAnio3()
						+ selectProyectoCostos.getValorAnio4() + selectProyectoCostos.getValorAnio5()
						+ selectProyectoCostos.getValorAnio6() + selectProyectoCostos.getValorAnio7()
						+ selectProyectoCostos.getValorAnio8() + selectProyectoCostos.getValorAnio9()
						+ selectProyectoCostos.getValorAnio10() + selectProyectoCostos.getValorAnio11()
						+ selectProyectoCostos.getValorAnio12() + selectProyectoCostos.getValorAnio13()
						+ selectProyectoCostos.getValorAnio14() + selectProyectoCostos.getValorAnio15()
						+ selectProyectoCostos.getValorAnio16() + selectProyectoCostos.getValorAnio17()
						+ selectProyectoCostos.getValorAnio18() + selectProyectoCostos.getValorAnio19()
						+ selectProyectoCostos.getValorAnio20() + selectProyectoCostos.getValorAnio21()
						+ selectProyectoCostos.getValorAnio22() + selectProyectoCostos.getValorAnio23()
						+ selectProyectoCostos.getValorAnio24() + selectProyectoCostos.getValorAnio25()
						+ selectProyectoCostos.getValorAnio26() + selectProyectoCostos.getValorAnio27()
						+ selectProyectoCostos.getValorAnio28() + selectProyectoCostos.getValorAnio29();
				selectProyectoCostos.setValorVpn(valorVpn);
				selectProyectoCostos.setValorTotalCostos(valorTotal);

			}

			if (dataAlternativaCostos != null && dataAlternativaCostos.size() > 0) {
				visibleCostos = "visible";
				Double vpnCostos = 0.0;
				for (AlternativaCostosDTO valor : dataAlternativaCostos) {
					vpnCostos += valor.getValorVpn();
				}
				txtAcumuladoVpnCostos.setValue(vpnCostos);
			}

		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Para poder modificar la informaciÃ³n, primero los datos deben estar grabados. ", "Upps!"));
			Object oldValue = evt.getOldValue();
			Object newValue = oldValue;
		}

		// }

	}

	public void onCellEditBeneficios(CellEditEvent evt) throws Exception {

		Long alternativaStaId = FacesUtils.checkLong(txtAlternativaStaId);
		if (alternativaStaId != null) {

			selectProyectoBeneficios = (AlternativaBeneficiosDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoBeneficios"));
			// caso 1 : la tabla transaccional no tiene valores

			if (selectProyectoBeneficios.getAlternativaBeneficiosId() != null) {

				Long alternativaBeneficiosId = selectProyectoBeneficios.getAlternativaBeneficiosId().longValue();

				String columnaCell = evt.getColumn().getHeaderText();

				Object oldValue = evt.getOldValue();
				Object newValue = evt.getNewValue();

				if (newValue != null) {

					entityBeneficios = null;
					entityBeneficios = businessDelegatorView.getAlternativaBeneficios(alternativaBeneficiosId);

					if (columnaCell.equals("AÃ±o 0")) {
						entityBeneficios.setValorAnio0(Double.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("AÃ±o 1")) {
						entityBeneficios.setValorAnio1(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 2")) {
						entityBeneficios.setValorAnio2(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 3")) {
						entityBeneficios.setValorAnio3(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 4")) {
						entityBeneficios.setValorAnio4(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 5")) {
						entityBeneficios.setValorAnio5(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 6")) {
						entityBeneficios.setValorAnio6(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 7")) {
						entityBeneficios.setValorAnio7(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 8")) {
						entityBeneficios.setValorAnio8(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 9")) {
						entityBeneficios.setValorAnio9(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 10")) {
						entityBeneficios.setValorAnio10(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 11")) {
						entityBeneficios.setValorAnio11(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 12")) {
						entityBeneficios.setValorAnio12(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 13")) {
						entityBeneficios.setValorAnio13(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 14")) {
						entityBeneficios.setValorAnio14(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 15")) {
						entityBeneficios.setValorAnio15(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 16")) {
						entityBeneficios.setValorAnio16(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 17")) {
						entityBeneficios.setValorAnio17(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 18")) {
						entityBeneficios.setValorAnio18(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 19")) {
						entityBeneficios.setValorAnio19(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 20")) {
						entityBeneficios.setValorAnio20(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 21")) {
						entityBeneficios.setValorAnio21(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 22")) {
						entityBeneficios.setValorAnio22(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 23")) {
						entityBeneficios.setValorAnio23(Double.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("AÃ±o 24")) {
						entityBeneficios.setValorAnio24(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 25")) {
						entityBeneficios.setValorAnio25(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 26")) {
						entityBeneficios.setValorAnio26(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 27")) {
						entityBeneficios.setValorAnio27(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 28")) {
						entityBeneficios.setValorAnio28(Double.valueOf(evt.getNewValue().toString()));
					}
					if (columnaCell.equals("AÃ±o 29")) {
						entityBeneficios.setValorAnio29(Double.valueOf(evt.getNewValue().toString()));
					}

					if (columnaCell.equals("Tasa")) {
						entityBeneficios.setTasaProyeccionVpn(Double.valueOf(evt.getNewValue().toString()));
					}
					if (newValue != null && !newValue.equals(oldValue)) {
						FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Cell Changed",
								"Old: " + oldValue + ", New:" + newValue);
						FacesContext.getCurrentInstance().addMessage(null, msg);
						selectProyectoBeneficios = null;
					}

					Double tasaFinal = (double) Math.round((entityBeneficios.getTasaProyeccionVpn() / 100) * 100) / 100;
					Double valorVpn = entityBeneficios.getValorAnio0()
							+ ((entityBeneficios.getValorAnio1() / (double) Math.pow((1 + tasaFinal), 1))
									+ (entityBeneficios.getValorAnio2() / (double) Math.pow((1 + tasaFinal), 2))
									+ (entityBeneficios.getValorAnio3() / (double) Math.pow((1 + tasaFinal), 3))
									+ (entityBeneficios.getValorAnio4() / (double) Math.pow((1 + tasaFinal), 4))
									+ (entityBeneficios.getValorAnio5() / (double) Math.pow((1 + tasaFinal), 5))
									+ (entityBeneficios.getValorAnio6() / (double) Math.pow((1 + tasaFinal), 6))
									+ (entityBeneficios.getValorAnio7() / (double) Math.pow((1 + tasaFinal), 7))
									+ (entityBeneficios.getValorAnio8() / (double) Math.pow((1 + tasaFinal), 8))
									+ (entityBeneficios.getValorAnio9() / (double) Math.pow((1 + tasaFinal), 9))
									+ (entityBeneficios.getValorAnio10() / (double) Math.pow((1 + tasaFinal), 10))
									+ (entityBeneficios.getValorAnio11() / (double) Math.pow((1 + tasaFinal), 11))
									+ (entityBeneficios.getValorAnio12() / (double) Math.pow((1 + tasaFinal), 12))
									+ (entityBeneficios.getValorAnio13() / (double) Math.pow((1 + tasaFinal), 13))
									+ (entityBeneficios.getValorAnio14() / (double) Math.pow((1 + tasaFinal), 14))
									+ (entityBeneficios.getValorAnio15() / (double) Math.pow((1 + tasaFinal), 15))
									+ (entityBeneficios.getValorAnio16() / (double) Math.pow((1 + tasaFinal), 16))
									+ (entityBeneficios.getValorAnio17() / (double) Math.pow((1 + tasaFinal), 17))
									+ (entityBeneficios.getValorAnio18() / (double) Math.pow((1 + tasaFinal), 18))
									+ (entityBeneficios.getValorAnio19() / (double) Math.pow((1 + tasaFinal), 19))
									+ (entityBeneficios.getValorAnio20() / (double) Math.pow((1 + tasaFinal), 20))
									+ (entityBeneficios.getValorAnio21() / (double) Math.pow((1 + tasaFinal), 21))
									+ (entityBeneficios.getValorAnio22() / (double) Math.pow((1 + tasaFinal), 22))
									+ (entityBeneficios.getValorAnio23() / (double) Math.pow((1 + tasaFinal), 23))
									+ (entityBeneficios.getValorAnio24() / (double) Math.pow((1 + tasaFinal), 24))
									+ (entityBeneficios.getValorAnio25() / (double) Math.pow((1 + tasaFinal), 25))
									+ (entityBeneficios.getValorAnio26() / (double) Math.pow((1 + tasaFinal), 26))
									+ (entityBeneficios.getValorAnio27() / (double) Math.pow((1 + tasaFinal), 27))
									+ (entityBeneficios.getValorAnio28() / (double) Math.pow((1 + tasaFinal), 28))
									+ (entityBeneficios.getValorAnio29() / (double) Math.pow((1 + tasaFinal), 29)));

					valorVpn = (double) Math.round((valorVpn) * 100) / 100;
					entityBeneficios.setValorVpn(valorVpn);

					Double valorBeneficios = entityBeneficios.getValorAnio0() + entityBeneficios.getValorAnio1()
							+ entityBeneficios.getValorAnio2() + entityBeneficios.getValorAnio3()
							+ entityBeneficios.getValorAnio4() + entityBeneficios.getValorAnio5()
							+ entityBeneficios.getValorAnio6() + entityBeneficios.getValorAnio7()
							+ entityBeneficios.getValorAnio8() + entityBeneficios.getValorAnio9()
							+ entityBeneficios.getValorAnio10() + entityBeneficios.getValorAnio11()
							+ entityBeneficios.getValorAnio12() + entityBeneficios.getValorAnio13()
							+ entityBeneficios.getValorAnio14() + entityBeneficios.getValorAnio15()
							+ entityBeneficios.getValorAnio16() + entityBeneficios.getValorAnio17()
							+ entityBeneficios.getValorAnio18() + entityBeneficios.getValorAnio1()
							+ entityBeneficios.getValorAnio20() + entityBeneficios.getValorAnio21()
							+ entityBeneficios.getValorAnio22() + entityBeneficios.getValorAnio23()
							+ entityBeneficios.getValorAnio24() + entityBeneficios.getValorAnio25()
							+ entityBeneficios.getValorAnio26() + entityBeneficios.getValorAnio27()
							+ entityBeneficios.getValorAnio28() + entityBeneficios.getValorAnio29();

					entityBeneficios.setValorTotalBeneficios(valorBeneficios);

					entity = businessDelegatorView.getAlternativaSta(alternativaStaId);
					entityBeneficios.setAlternativaSta(entity);
					businessDelegatorView.updateAlternativaBeneficios(entityBeneficios);

					selectProyectoBeneficios = null;
					entityBeneficios = null;

					dataAlternativaBeneficios = null;
					dataAlternativaBeneficios = businessDelegatorView
							.getDataAlternativaBeneficiosByAlternativa(alternativaStaId);

				} else {

					dataAlternativaBeneficios = null;
					dataAlternativaBeneficios = businessDelegatorView
							.getDataAlternativaBeneficiosByAlternativa(alternativaStaId);

				}

			} else {
				Double tasaFinal = (double) Math.round((selectProyectoBeneficios.getTasaProyeccionVpn() / 100) * 100)
						/ 100;
				Double valorVpn = selectProyectoBeneficios.getValorAnio0()
						+ ((selectProyectoBeneficios.getValorAnio1() / (double) Math.pow((1 + tasaFinal), 1))
								+ (selectProyectoBeneficios.getValorAnio2() / (double) Math.pow((1 + tasaFinal), 2))
								+ (selectProyectoBeneficios.getValorAnio3() / (double) Math.pow((1 + tasaFinal), 3))
								+ (selectProyectoBeneficios.getValorAnio4() / (double) Math.pow((1 + tasaFinal), 4))
								+ (selectProyectoBeneficios.getValorAnio5() / (double) Math.pow((1 + tasaFinal), 5))
								+ (selectProyectoBeneficios.getValorAnio6() / (double) Math.pow((1 + tasaFinal), 6))
								+ (selectProyectoBeneficios.getValorAnio7() / (double) Math.pow((1 + tasaFinal), 7))
								+ (selectProyectoBeneficios.getValorAnio8() / (double) Math.pow((1 + tasaFinal), 8))
								+ (selectProyectoBeneficios.getValorAnio9() / (double) Math.pow((1 + tasaFinal), 9))
								+ (selectProyectoBeneficios.getValorAnio10() / (double) Math.pow((1 + tasaFinal), 10))
								+ (selectProyectoBeneficios.getValorAnio11() / (double) Math.pow((1 + tasaFinal), 11))
								+ (selectProyectoBeneficios.getValorAnio12() / (double) Math.pow((1 + tasaFinal), 12))
								+ (selectProyectoBeneficios.getValorAnio13() / (double) Math.pow((1 + tasaFinal), 13))
								+ (selectProyectoBeneficios.getValorAnio14() / (double) Math.pow((1 + tasaFinal), 14))
								+ (selectProyectoBeneficios.getValorAnio15() / (double) Math.pow((1 + tasaFinal), 15))
								+ (selectProyectoBeneficios.getValorAnio16() / (double) Math.pow((1 + tasaFinal), 16))
								+ (selectProyectoBeneficios.getValorAnio17() / (double) Math.pow((1 + tasaFinal), 17))
								+ (selectProyectoBeneficios.getValorAnio18() / (double) Math.pow((1 + tasaFinal), 18))
								+ (selectProyectoBeneficios.getValorAnio19() / (double) Math.pow((1 + tasaFinal), 19))
								+ (selectProyectoBeneficios.getValorAnio20() / (double) Math.pow((1 + tasaFinal), 20))
								+ (selectProyectoBeneficios.getValorAnio21() / (double) Math.pow((1 + tasaFinal), 21))
								+ (selectProyectoBeneficios.getValorAnio22() / (double) Math.pow((1 + tasaFinal), 22))
								+ (selectProyectoBeneficios.getValorAnio23() / (double) Math.pow((1 + tasaFinal), 23))
								+ (selectProyectoBeneficios.getValorAnio24() / (double) Math.pow((1 + tasaFinal), 24))
								+ (selectProyectoBeneficios.getValorAnio25() / (double) Math.pow((1 + tasaFinal), 25))
								+ (selectProyectoBeneficios.getValorAnio26() / (double) Math.pow((1 + tasaFinal), 26))
								+ (selectProyectoBeneficios.getValorAnio27() / (double) Math.pow((1 + tasaFinal), 27))
								+ (selectProyectoBeneficios.getValorAnio28() / (double) Math.pow((1 + tasaFinal), 28))
								+ (selectProyectoBeneficios.getValorAnio29() / (double) Math.pow((1 + tasaFinal), 29)));

				valorVpn = (double) Math.round((valorVpn) * 100) / 100;
				Double valorTotal = selectProyectoBeneficios.getValorAnio0() + selectProyectoBeneficios.getValorAnio1()
						+ selectProyectoBeneficios.getValorAnio2() + selectProyectoBeneficios.getValorAnio3()
						+ selectProyectoBeneficios.getValorAnio4() + selectProyectoBeneficios.getValorAnio5()
						+ selectProyectoBeneficios.getValorAnio6() + selectProyectoBeneficios.getValorAnio7()
						+ selectProyectoBeneficios.getValorAnio8() + selectProyectoBeneficios.getValorAnio9()
						+ selectProyectoBeneficios.getValorAnio10() + selectProyectoBeneficios.getValorAnio11()
						+ selectProyectoBeneficios.getValorAnio12() + selectProyectoBeneficios.getValorAnio13()
						+ selectProyectoBeneficios.getValorAnio14() + selectProyectoBeneficios.getValorAnio15()
						+ selectProyectoBeneficios.getValorAnio16() + selectProyectoBeneficios.getValorAnio17()
						+ selectProyectoBeneficios.getValorAnio18() + selectProyectoBeneficios.getValorAnio19()
						+ selectProyectoBeneficios.getValorAnio20() + selectProyectoBeneficios.getValorAnio21()
						+ selectProyectoBeneficios.getValorAnio22() + selectProyectoBeneficios.getValorAnio23()
						+ selectProyectoBeneficios.getValorAnio24() + selectProyectoBeneficios.getValorAnio25()
						+ selectProyectoBeneficios.getValorAnio26() + selectProyectoBeneficios.getValorAnio27()
						+ selectProyectoBeneficios.getValorAnio28() + selectProyectoBeneficios.getValorAnio29();
				selectProyectoBeneficios.setValorVpn(valorVpn);
				selectProyectoBeneficios.setValorTotalBeneficios(valorTotal);

			}

			if (dataAlternativaBeneficios != null && dataAlternativaBeneficios.size() > 0) {
				visibleBeneficios = "visible";
				Double vpnBeneficios = 0.0;
				for (AlternativaBeneficiosDTO valor : dataAlternativaBeneficios) {
					vpnBeneficios += valor.getValorVpn();
				}
				txtAcumuladoVpnBeneficios.setValue(vpnBeneficios);
			}

		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Para poder modificar la informaciÃ³n, primero los datos deben estar grabados. ", "Upps!"));
			Object oldValue = evt.getOldValue();
			Object newValue = oldValue;
		}

		/* } */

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

	public TecnologiaTratamientoAguaDetalleDTO getSelectTecDetalle2() {
		return selectTecDetalle2;
	}

	public void setSelectTecDetalle2(TecnologiaTratamientoAguaDetalleDTO selectTecDetalle2) {
		this.selectTecDetalle2 = selectTecDetalle2;
	}

	public List<RecursosTtaguaDTO> getRecursosTtagua() {
		return recursosTtagua;
	}

	public void setRecursosTtagua(List<RecursosTtaguaDTO> recursosTtagua) {
		this.recursosTtagua = recursosTtagua;
	}

	public String[] getSelectedAniosProyeccionCostos() {
		selectedAniosProyeccionCostos = null;
		return selectedAniosProyeccionCostos;
	}

	public void setSelectedAniosProyeccionCostos(String[] selectedAniosProyeccionCostos) {
		this.selectedAniosProyeccionCostos = selectedAniosProyeccionCostos;
	}

	public String[] getSelectedAniosProyeccionBeneficios() {
		selectedAniosProyeccionBeneficios = null;
		return selectedAniosProyeccionBeneficios;
	}

	public void setSelectedAniosProyeccionBeneficios(String[] selectedAniosProyeccionBeneficios) {
		this.selectedAniosProyeccionBeneficios = selectedAniosProyeccionBeneficios;
	}

	public InputText getTxtTasaProyeccionCostos() {
		return txtTasaProyeccionCostos;
	}

	public void setTxtTasaProyeccionCostos(InputText txtTasaProyeccionCostos) {
		this.txtTasaProyeccionCostos = txtTasaProyeccionCostos;
	}

	public InputText getTxtTasaProyeccionBeneficios() {
		return txtTasaProyeccionBeneficios;
	}

	public void setTxtTasaProyeccionBeneficios(InputText txtTasaProyeccionBeneficios) {
		this.txtTasaProyeccionBeneficios = txtTasaProyeccionBeneficios;
	}

	public String getVisibleCostos() {
		return visibleCostos;
	}

	public String getVisibleBeneficios() {
		return visibleBeneficios;
	}

	public void setVisibleCostos(String visibleCostos) {
		this.visibleCostos = visibleCostos;
	}

	public void setVisibleBeneficios(String visibleBeneficios) {
		this.visibleBeneficios = visibleBeneficios;
	}

	public InputNumber getTxtAcumuladoVpnBeneficios() {
		return txtAcumuladoVpnBeneficios;
	}

	public InputNumber getTxtAcumuladoVpnCostos() {
		return txtAcumuladoVpnCostos;
	}

	public void setTxtAcumuladoVpnBeneficios(InputNumber txtAcumuladoVpnBeneficios) {
		this.txtAcumuladoVpnBeneficios = txtAcumuladoVpnBeneficios;
	}

	public void setTxtAcumuladoVpnCostos(InputNumber txtAcumuladoVpnCostos) {
		this.txtAcumuladoVpnCostos = txtAcumuladoVpnCostos;
	}

	// getter y setter generales

	public InputText getTxtApdcColiformesFecalesPercapitaUfchabdia() {
		return txtApdcColiformesFecalesPercapitaUfchabdia;
	}

	public SelectOneMenu getTxtPrimarioOsecun() {
		return txtPrimarioOsecun;
	}

	public void setTxtPrimarioOsecun(SelectOneMenu txtPrimarioOsecun) {
		this.txtPrimarioOsecun = txtPrimarioOsecun;
	}

	public SelectOneMenu getTipoTecnologia2() {
		return tipoTecnologia2;
	}

	public void setTipoTecnologia2(SelectOneMenu tipoTecnologia2) {
		this.tipoTecnologia2 = tipoTecnologia2;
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

	public InputText getTxtCddAreaComercial() {
		return txtCddAreaComercial;
	}

	public void setTxtCddAreaComercial(InputText txtCddAreaComercial) {
		this.txtCddAreaComercial = txtCddAreaComercial;
	}

	public InputText getTxtCddAreaIndustrial() {
		return txtCddAreaIndustrial;
	}

	public void setTxtCddAreaIndustrial(InputText txtCddAreaIndustrial) {
		this.txtCddAreaIndustrial = txtCddAreaIndustrial;
	}

	public InputText getTxtCddAreaInfiltracionHas() {
		return txtCddAreaInfiltracionHas;
	}

	public void setTxtCddAreaInfiltracionHas(InputText txtCddAreaInfiltracionHas) {
		this.txtCddAreaInfiltracionHas = txtCddAreaInfiltracionHas;
	}

	public InputText getTxtCddAreaInstitucionales() {
		return txtCddAreaInstitucionales;
	}

	public void setTxtCddAreaInstitucionales(InputText txtCddAreaInstitucionales) {
		this.txtCddAreaInstitucionales = txtCddAreaInstitucionales;
	}

	public InputText getTxtCddCaudalDeAguasResidualesComerciales() {
		return txtCddCaudalDeAguasResidualesComerciales;
	}

	public void setTxtCddCaudalDeAguasResidualesComerciales(InputText txtCddCaudalDeAguasResidualesComerciales) {
		this.txtCddCaudalDeAguasResidualesComerciales = txtCddCaudalDeAguasResidualesComerciales;
	}

	public InputText getTxtCddCaudalDeAguasResidualesDomesticas() {
		return txtCddCaudalDeAguasResidualesDomesticas;
	}

	public void setTxtCddCaudalDeAguasResidualesDomesticas(InputText txtCddCaudalDeAguasResidualesDomesticas) {
		this.txtCddCaudalDeAguasResidualesDomesticas = txtCddCaudalDeAguasResidualesDomesticas;
	}

	public InputText getTxtCddCaudalDeAguasResidualesIndustriales() {
		return txtCddCaudalDeAguasResidualesIndustriales;
	}

	public void setTxtCddCaudalDeAguasResidualesIndustriales(InputText txtCddCaudalDeAguasResidualesIndustriales) {
		this.txtCddCaudalDeAguasResidualesIndustriales = txtCddCaudalDeAguasResidualesIndustriales;
	}

	public InputText getTxtCddCaudalDeAguasResidualesInstitucionales() {
		return txtCddCaudalDeAguasResidualesInstitucionales;
	}

	public void setTxtCddCaudalDeAguasResidualesInstitucionales(
			InputText txtCddCaudalDeAguasResidualesInstitucionales) {
		this.txtCddCaudalDeAguasResidualesInstitucionales = txtCddCaudalDeAguasResidualesInstitucionales;
	}

	public InputText getTxtCddCaudalDeInfiltracionLs() {
		return txtCddCaudalDeInfiltracionLs;
	}

	public void setTxtCddCaudalDeInfiltracionLs(InputText txtCddCaudalDeInfiltracionLs) {
		this.txtCddCaudalDeInfiltracionLs = txtCddCaudalDeInfiltracionLs;
	}

	public InputText getTxtCddCaudalTotalDeAguasResiduales() {
		return txtCddCaudalTotalDeAguasResiduales;
	}

	public void setTxtCddCaudalTotalDeAguasResiduales(InputText txtCddCaudalTotalDeAguasResiduales) {
		this.txtCddCaudalTotalDeAguasResiduales = txtCddCaudalTotalDeAguasResiduales;
	}

	public InputText getTxtCddCoberturaDeAlcantarillado() {
		return txtCddCoberturaDeAlcantarillado;
	}

	public void setTxtCddCoberturaDeAlcantarillado(InputText txtCddCoberturaDeAlcantarillado) {
		this.txtCddCoberturaDeAlcantarillado = txtCddCoberturaDeAlcantarillado;
	}

	public InputText getTxtCddDotacionNeta() {
		return txtCddDotacionNeta;
	}

	public void setTxtCddDotacionNeta(InputText txtCddDotacionNeta) {
		this.txtCddDotacionNeta = txtCddDotacionNeta;
	}

	public InputText getTxtCddFactorDeRetorno() {
		return txtCddFactorDeRetorno;
	}

	public void setTxtCddFactorDeRetorno(InputText txtCddFactorDeRetorno) {
		this.txtCddFactorDeRetorno = txtCddFactorDeRetorno;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesComerciales() {
		return txtCddFactorProduccionDeAguasResidualesComerciales;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesComerciales(
			InputText txtCddFactorProduccionDeAguasResidualesComerciales) {
		this.txtCddFactorProduccionDeAguasResidualesComerciales = txtCddFactorProduccionDeAguasResidualesComerciales;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesIndustriales() {
		return txtCddFactorProduccionDeAguasResidualesIndustriales;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesIndustriales(
			InputText txtCddFactorProduccionDeAguasResidualesIndustriales) {
		this.txtCddFactorProduccionDeAguasResidualesIndustriales = txtCddFactorProduccionDeAguasResidualesIndustriales;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesInstitucionales() {
		return txtCddFactorProduccionDeAguasResidualesInstitucionales;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesInstitucionales(
			InputText txtCddFactorProduccionDeAguasResidualesInstitucionales) {
		this.txtCddFactorProduccionDeAguasResidualesInstitucionales = txtCddFactorProduccionDeAguasResidualesInstitucionales;
	}

	public InputText getTxtCddInfiltracionLshas() {
		return txtCddInfiltracionLshas;
	}

	public void setTxtCddInfiltracionLshas(InputText txtCddInfiltracionLshas) {
		this.txtCddInfiltracionLshas = txtCddInfiltracionLshas;
	}

	public InputText getTxtCddQmedioLs() {
		return txtCddQmedioLs;
	}

	public void setTxtCddQmedioLs(InputText txtCddQmedioLs) {
		this.txtCddQmedioLs = txtCddQmedioLs;
	}

	public InputText getTxtDdAniocenso() {
		return txtDdAniocenso;
	}

	public void setTxtDdAniocenso(InputText txtDdAniocenso) {
		this.txtDdAniocenso = txtDdAniocenso;
	}

	public InputText getTxtDdCenso2018() {
		return txtDdCenso2018;
	}

	public void setTxtDdCenso2018(InputText txtDdCenso2018) {
		this.txtDdCenso2018 = txtDdCenso2018;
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

	public InputNumber getTxtsubtotalOM() {
		return txtsubtotalOM;
	}

	public void setTxtsubtotalOM(InputNumber txtsubtotalOM) {
		this.txtsubtotalOM = txtsubtotalOM;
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

	// fina getter y setter generales

	// getter y setter sedimentador

	public InputText getTxtApccsediColiformesFecalesPercapitaUfchabdia() {
		return txtApccsediColiformesFecalesPercapitaUfchabdia;
	}

	public InputText getTxtsediNumerodeunidades() {
		return txtsediNumerodeunidades;
	}

	public void setTxtsediNumerodeunidades(InputText txtsediNumerodeunidades) {
		this.txtsediNumerodeunidades = txtsediNumerodeunidades;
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

	public CommandButton getBtnSaveTecnlogia() {
		return btnSaveTecnlogia;
	}

	public void setBtnSaveTecnlogia(CommandButton btnSaveTecnlogia) {
		this.btnSaveTecnlogia = btnSaveTecnlogia;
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

	public InputNumber getTxtsubtotalCostoOcvSecun() {
		return txtsubtotalCostoOcvSecun;
	}

	public void setTxtsubtotalCostoOcvSecun(InputNumber txtsubtotalCostoOcvSecun) {
		this.txtsubtotalCostoOcvSecun = txtsubtotalCostoOcvSecun;
	}

	public InputNumber getTxtsubtotalRecursosSecun() {
		return txtsubtotalRecursosSecun;
	}

	public void setTxtsubtotalRecursosSecun(InputNumber txtsubtotalRecursosSecun) {
		this.txtsubtotalRecursosSecun = txtsubtotalRecursosSecun;
	}

	public InputNumber getTxtsubtotalCostoOcvAdministracionSecun() {
		return txtsubtotalCostoOcvAdministracionSecun;
	}

	public void setTxtsubtotalCostoOcvAdministracionSecun(InputNumber txtsubtotalCostoOcvAdministracionSecun) {
		this.txtsubtotalCostoOcvAdministracionSecun = txtsubtotalCostoOcvAdministracionSecun;
	}

	public InputNumber getTxtsubtotalCostoOcvImprevistosSecun() {
		return txtsubtotalCostoOcvImprevistosSecun;
	}

	public void setTxtsubtotalCostoOcvImprevistosSecun(InputNumber txtsubtotalCostoOcvImprevistosSecun) {
		this.txtsubtotalCostoOcvImprevistosSecun = txtsubtotalCostoOcvImprevistosSecun;
	}

	public InputNumber getTxtsubtotalCostoOcvUtilidadSecun() {
		return txtsubtotalCostoOcvUtilidadSecun;
	}

	public void setTxtsubtotalCostoOcvUtilidadSecun(InputNumber txtsubtotalCostoOcvUtilidadSecun) {
		this.txtsubtotalCostoOcvUtilidadSecun = txtsubtotalCostoOcvUtilidadSecun;
	}

	public InputNumber getTxtsubtotalCostoOcvIvaSobreUtilidadSecun() {
		return txtsubtotalCostoOcvIvaSobreUtilidadSecun;
	}

	public void setTxtsubtotalCostoOcvIvaSobreUtilidadSecun(InputNumber txtsubtotalCostoOcvIvaSobreUtilidadSecun) {
		this.txtsubtotalCostoOcvIvaSobreUtilidadSecun = txtsubtotalCostoOcvIvaSobreUtilidadSecun;
	}

	public InputNumber getTxtsubtotalCostoOcvIvaEquiposSecun() {
		return txtsubtotalCostoOcvIvaEquiposSecun;
	}

	public void setTxtsubtotalCostoOcvIvaEquiposSecun(InputNumber txtsubtotalCostoOcvIvaEquiposSecun) {
		this.txtsubtotalCostoOcvIvaEquiposSecun = txtsubtotalCostoOcvIvaEquiposSecun;
	}

	public InputNumber getTxttotalCostoOcvPrimerAnioSecun() {
		return txttotalCostoOcvPrimerAnioSecun;
	}

	public void setTxttotalCostoOcvPrimerAnioSecun(InputNumber txttotalCostoOcvPrimerAnioSecun) {
		this.txttotalCostoOcvPrimerAnioSecun = txttotalCostoOcvPrimerAnioSecun;
	}

	public InputNumber getTxttotalCostoOcvPrimerProyectadoSecun() {
		return txttotalCostoOcvPrimerProyectadoSecun;
	}

	public void setTxttotalCostoOcvPrimerProyectadoSecun(InputNumber txttotalCostoOcvPrimerProyectadoSecun) {
		this.txttotalCostoOcvPrimerProyectadoSecun = txttotalCostoOcvPrimerProyectadoSecun;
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

	// fin getter setter sedimentador

	// getter y setter unificacion

	public InputText getTxtApdcColiformesFecalesPercapitaUfchabdiaunificacion() {
		return txtApdcColiformesFecalesPercapitaUfchabdiaunificacion;
	}

	public void setTxtApdcColiformesFecalesPercapitaUfchabdiaunificacion(
			InputText txtApdcColiformesFecalesPercapitaUfchabdiaunificacion) {
		this.txtApdcColiformesFecalesPercapitaUfchabdiaunificacion = txtApdcColiformesFecalesPercapitaUfchabdiaunificacion;
	}

	public InputText getTxtApdcDbo5PercapitaKghabdiaunificacion() {
		return txtApdcDbo5PercapitaKghabdiaunificacion;
	}

	public void setTxtApdcDbo5PercapitaKghabdiaunificacion(InputText txtApdcDbo5PercapitaKghabdiaunificacion) {
		this.txtApdcDbo5PercapitaKghabdiaunificacion = txtApdcDbo5PercapitaKghabdiaunificacion;
	}

	public InputText getTxtApdcDqoPercapitaKghabdiaunificacion() {
		return txtApdcDqoPercapitaKghabdiaunificacion;
	}

	public void setTxtApdcDqoPercapitaKghabdiaunificacion(InputText txtApdcDqoPercapitaKghabdiaunificacion) {
		this.txtApdcDqoPercapitaKghabdiaunificacion = txtApdcDqoPercapitaKghabdiaunificacion;
	}

	public InputText getTxtApdcEcoliPercapitaUfchabdiaunificacion() {
		return txtApdcEcoliPercapitaUfchabdiaunificacion;
	}

	public void setTxtApdcEcoliPercapitaUfchabdiaunificacion(InputText txtApdcEcoliPercapitaUfchabdiaunificacion) {
		this.txtApdcEcoliPercapitaUfchabdiaunificacion = txtApdcEcoliPercapitaUfchabdiaunificacion;
	}

	public InputText getTxtApdcHuevosHelmintosPercapitaHuevoslunificacion() {
		return txtApdcHuevosHelmintosPercapitaHuevoslunificacion;
	}

	public void setTxtApdcHuevosHelmintosPercapitaHuevoslunificacion(
			InputText txtApdcHuevosHelmintosPercapitaHuevoslunificacion) {
		this.txtApdcHuevosHelmintosPercapitaHuevoslunificacion = txtApdcHuevosHelmintosPercapitaHuevoslunificacion;
	}

	public InputText getTxtApdcNitrogenoTotalPercapitaKghabdiaunificacion() {
		return txtApdcNitrogenoTotalPercapitaKghabdiaunificacion;
	}

	public void setTxtApdcNitrogenoTotalPercapitaKghabdiaunificacion(
			InputText txtApdcNitrogenoTotalPercapitaKghabdiaunificacion) {
		this.txtApdcNitrogenoTotalPercapitaKghabdiaunificacion = txtApdcNitrogenoTotalPercapitaKghabdiaunificacion;
	}

	public InputText getTxtApdcSstPercapitaKghabdiaunificacion() {
		return txtApdcSstPercapitaKghabdiaunificacion;
	}

	public void setTxtApdcSstPercapitaKghabdiaunificacion(InputText txtApdcSstPercapitaKghabdiaunificacion) {
		this.txtApdcSstPercapitaKghabdiaunificacion = txtApdcSstPercapitaKghabdiaunificacion;
	}

	public InputText getTxtApdcSulfatosPercapitaKghabdiaunificacion() {
		return txtApdcSulfatosPercapitaKghabdiaunificacion;
	}

	public void setTxtApdcSulfatosPercapitaKghabdiaunificacion(InputText txtApdcSulfatosPercapitaKghabdiaunificacion) {
		this.txtApdcSulfatosPercapitaKghabdiaunificacion = txtApdcSulfatosPercapitaKghabdiaunificacion;
	}

	public InputText getTxtCcddDbo5AfluenteKgdiaunificacion() {
		return txtCcddDbo5AfluenteKgdiaunificacion;
	}

	public void setTxtCcddDbo5AfluenteKgdiaunificacion(InputText txtCcddDbo5AfluenteKgdiaunificacion) {
		this.txtCcddDbo5AfluenteKgdiaunificacion = txtCcddDbo5AfluenteKgdiaunificacion;
	}

	public InputText getTxtCcddDqoAfluenteKgdiaunificacion() {
		return txtCcddDqoAfluenteKgdiaunificacion;
	}

	public void setTxtCcddDqoAfluenteKgdiaunificacion(InputText txtCcddDqoAfluenteKgdiaunificacion) {
		this.txtCcddDqoAfluenteKgdiaunificacion = txtCcddDqoAfluenteKgdiaunificacion;
	}

	public InputText getTxtCcddSstAfluenteKgdiaunificacion() {
		return txtCcddSstAfluenteKgdiaunificacion;
	}

	public void setTxtCcddSstAfluenteKgdiaunificacion(InputText txtCcddSstAfluenteKgdiaunificacion) {
		this.txtCcddSstAfluenteKgdiaunificacion = txtCcddSstAfluenteKgdiaunificacion;
	}

	public InputText getTxtCcddTaTemperaturaAmbienteocunificacion() {
		return txtCcddTaTemperaturaAmbienteocunificacion;
	}

	public void setTxtCcddTaTemperaturaAmbienteocunificacion(InputText txtCcddTaTemperaturaAmbienteocunificacion) {
		this.txtCcddTaTemperaturaAmbienteocunificacion = txtCcddTaTemperaturaAmbienteocunificacion;
	}

	public InputText getTxtCcddTitemperaturaAfluenteocunificacion() {
		return txtCcddTitemperaturaAfluenteocunificacion;
	}

	public void setTxtCcddTitemperaturaAfluenteocunificacion(InputText txtCcddTitemperaturaAfluenteocunificacion) {
		this.txtCcddTitemperaturaAfluenteocunificacion = txtCcddTitemperaturaAfluenteocunificacion;
	}

	public InputText getTxtCdaColiformesFecalesUfc100mlunificacion() {
		return txtCdaColiformesFecalesUfc100mlunificacion;
	}

	public void setTxtCdaColiformesFecalesUfc100mlunificacion(InputText txtCdaColiformesFecalesUfc100mlunificacion) {
		this.txtCdaColiformesFecalesUfc100mlunificacion = txtCdaColiformesFecalesUfc100mlunificacion;
	}

	public InputText getTxtCdaDbomglunificacion() {
		return txtCdaDbomglunificacion;
	}

	public void setTxtCdaDbomglunificacion(InputText txtCdaDbomglunificacion) {
		this.txtCdaDbomglunificacion = txtCdaDbomglunificacion;
	}

	public InputText getTxtCdaDqomlgunificacion() {
		return txtCdaDqomlgunificacion;
	}

	public void setTxtCdaDqomlgunificacion(InputText txtCdaDqomlgunificacion) {
		this.txtCdaDqomlgunificacion = txtCdaDqomlgunificacion;
	}

	public InputText getTxtCdaEcoliUfc100Mlunificacion() {
		return txtCdaEcoliUfc100Mlunificacion;
	}

	public void setTxtCdaEcoliUfc100Mlunificacion(InputText txtCdaEcoliUfc100Mlunificacion) {
		this.txtCdaEcoliUfc100Mlunificacion = txtCdaEcoliUfc100Mlunificacion;
	}

	public InputText getTxtCdaHuevosDeHelmintosHuevoslitrounificacion() {
		return txtCdaHuevosDeHelmintosHuevoslitrounificacion;
	}

	public void setTxtCdaHuevosDeHelmintosHuevoslitrounificacion(
			InputText txtCdaHuevosDeHelmintosHuevoslitrounificacion) {
		this.txtCdaHuevosDeHelmintosHuevoslitrounificacion = txtCdaHuevosDeHelmintosHuevoslitrounificacion;
	}

	public InputText getTxtCdaNitrogenoTotalmglunificacion() {
		return txtCdaNitrogenoTotalmglunificacion;
	}

	public void setTxtCdaNitrogenoTotalmglunificacion(InputText txtCdaNitrogenoTotalmglunificacion) {
		this.txtCdaNitrogenoTotalmglunificacion = txtCdaNitrogenoTotalmglunificacion;
	}

	public InputText getTxtCdaPhunificacion() {
		return txtCdaPhunificacion;
	}

	public void setTxtCdaPhunificacion(InputText txtCdaPhunificacion) {
		this.txtCdaPhunificacion = txtCdaPhunificacion;
	}

	public InputText getTxtCdaSstmglunificacion() {
		return txtCdaSstmglunificacion;
	}

	public void setTxtCdaSstmglunificacion(InputText txtCdaSstmglunificacion) {
		this.txtCdaSstmglunificacion = txtCdaSstmglunificacion;
	}

	public InputText getTxtCdaSulfatosmglunificacion() {
		return txtCdaSulfatosmglunificacion;
	}

	public void setTxtCdaSulfatosmglunificacion(InputText txtCdaSulfatosmglunificacion) {
		this.txtCdaSulfatosmglunificacion = txtCdaSulfatosmglunificacion;
	}

	public InputText getTxtCdaTemperaturaunificacion() {
		return txtCdaTemperaturaunificacion;
	}

	public void setTxtCdaTemperaturaunificacion(InputText txtCdaTemperaturaunificacion) {
		this.txtCdaTemperaturaunificacion = txtCdaTemperaturaunificacion;
	}

	public InputText getTxtCddAreaComercialunificacion() {
		return txtCddAreaComercialunificacion;
	}

	public void setTxtCddAreaComercialunificacion(InputText txtCddAreaComercialunificacion) {
		this.txtCddAreaComercialunificacion = txtCddAreaComercialunificacion;
	}

	public InputText getTxtCddAreaIndustrialunificacion() {
		return txtCddAreaIndustrialunificacion;
	}

	public void setTxtCddAreaIndustrialunificacion(InputText txtCddAreaIndustrialunificacion) {
		this.txtCddAreaIndustrialunificacion = txtCddAreaIndustrialunificacion;
	}

	public InputText getTxtCddAreaInfiltracionHasunificacion() {
		return txtCddAreaInfiltracionHasunificacion;
	}

	public void setTxtCddAreaInfiltracionHasunificacion(InputText txtCddAreaInfiltracionHasunificacion) {
		this.txtCddAreaInfiltracionHasunificacion = txtCddAreaInfiltracionHasunificacion;
	}

	public InputText getTxtCddAreaInstitucionalesunificacion() {
		return txtCddAreaInstitucionalesunificacion;
	}

	public void setTxtCddAreaInstitucionalesunificacion(InputText txtCddAreaInstitucionalesunificacion) {
		this.txtCddAreaInstitucionalesunificacion = txtCddAreaInstitucionalesunificacion;
	}

	public InputText getTxtCddCaudalDeAguasResidualesComercialesunificacion() {
		return txtCddCaudalDeAguasResidualesComercialesunificacion;
	}

	public void setTxtCddCaudalDeAguasResidualesComercialesunificacion(
			InputText txtCddCaudalDeAguasResidualesComercialesunificacion) {
		this.txtCddCaudalDeAguasResidualesComercialesunificacion = txtCddCaudalDeAguasResidualesComercialesunificacion;
	}

	public InputText getTxtCddCaudalDeAguasResidualesDomesticasunificacion() {
		return txtCddCaudalDeAguasResidualesDomesticasunificacion;
	}

	public void setTxtCddCaudalDeAguasResidualesDomesticasunificacion(
			InputText txtCddCaudalDeAguasResidualesDomesticasunificacion) {
		this.txtCddCaudalDeAguasResidualesDomesticasunificacion = txtCddCaudalDeAguasResidualesDomesticasunificacion;
	}

	public InputText getTxtCddCaudalDeAguasResidualesIndustrialesunificacion() {
		return txtCddCaudalDeAguasResidualesIndustrialesunificacion;
	}

	public void setTxtCddCaudalDeAguasResidualesIndustrialesunificacion(
			InputText txtCddCaudalDeAguasResidualesIndustrialesunificacion) {
		this.txtCddCaudalDeAguasResidualesIndustrialesunificacion = txtCddCaudalDeAguasResidualesIndustrialesunificacion;
	}

	public InputText getTxtCddCaudalDeAguasResidualesInstitucionalesunificacion() {
		return txtCddCaudalDeAguasResidualesInstitucionalesunificacion;
	}

	public void setTxtCddCaudalDeAguasResidualesInstitucionalesunificacion(
			InputText txtCddCaudalDeAguasResidualesInstitucionalesunificacion) {
		this.txtCddCaudalDeAguasResidualesInstitucionalesunificacion = txtCddCaudalDeAguasResidualesInstitucionalesunificacion;
	}

	public InputText getTxtCddCaudalDeInfiltracionLsunificacion() {
		return txtCddCaudalDeInfiltracionLsunificacion;
	}

	public void setTxtCddCaudalDeInfiltracionLsunificacion(InputText txtCddCaudalDeInfiltracionLsunificacion) {
		this.txtCddCaudalDeInfiltracionLsunificacion = txtCddCaudalDeInfiltracionLsunificacion;
	}

	public InputText getTxtCddCaudalTotalDeAguasResidualesunificacion() {
		return txtCddCaudalTotalDeAguasResidualesunificacion;
	}

	public void setTxtCddCaudalTotalDeAguasResidualesunificacion(
			InputText txtCddCaudalTotalDeAguasResidualesunificacion) {
		this.txtCddCaudalTotalDeAguasResidualesunificacion = txtCddCaudalTotalDeAguasResidualesunificacion;
	}

	public InputText getTxtCddCoberturaDeAlcantarilladounificacion() {
		return txtCddCoberturaDeAlcantarilladounificacion;
	}

	public void setTxtCddCoberturaDeAlcantarilladounificacion(InputText txtCddCoberturaDeAlcantarilladounificacion) {
		this.txtCddCoberturaDeAlcantarilladounificacion = txtCddCoberturaDeAlcantarilladounificacion;
	}

	public InputText getTxtCddDotacionNetaunificacion() {
		return txtCddDotacionNetaunificacion;
	}

	public void setTxtCddDotacionNetaunificacion(InputText txtCddDotacionNetaunificacion) {
		this.txtCddDotacionNetaunificacion = txtCddDotacionNetaunificacion;
	}

	public InputText getTxtCddFactorDeRetornounificacion() {
		return txtCddFactorDeRetornounificacion;
	}

	public void setTxtCddFactorDeRetornounificacion(InputText txtCddFactorDeRetornounificacion) {
		this.txtCddFactorDeRetornounificacion = txtCddFactorDeRetornounificacion;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesComercialesunificacion() {
		return txtCddFactorProduccionDeAguasResidualesComercialesunificacion;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesComercialesunificacion(
			InputText txtCddFactorProduccionDeAguasResidualesComercialesunificacion) {
		this.txtCddFactorProduccionDeAguasResidualesComercialesunificacion = txtCddFactorProduccionDeAguasResidualesComercialesunificacion;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesIndustrialesunificacion() {
		return txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesIndustrialesunificacion(
			InputText txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion) {
		this.txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion = txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion;
	}

	public InputText getTxtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion() {
		return txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion;
	}

	public void setTxtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion(
			InputText txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion) {
		this.txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion = txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion;
	}

	public InputText getTxtCddInfiltracionLshasunificacion() {
		return txtCddInfiltracionLshasunificacion;
	}

	public void setTxtCddInfiltracionLshasunificacion(InputText txtCddInfiltracionLshasunificacion) {
		this.txtCddInfiltracionLshasunificacion = txtCddInfiltracionLshasunificacion;
	}

	public InputText getTxtCddQmedioLsunificacion() {
		return txtCddQmedioLsunificacion;
	}

	public void setTxtCddQmedioLsunificacion(InputText txtCddQmedioLsunificacion) {
		this.txtCddQmedioLsunificacion = txtCddQmedioLsunificacion;
	}

	public InputText getTxtDdAniocensounificacion() {
		return txtDdAniocensounificacion;
	}

	public void setTxtDdAniocensounificacion(InputText txtDdAniocensounificacion) {
		this.txtDdAniocensounificacion = txtDdAniocensounificacion;
	}

	public InputText getTxtDdCenso2018unificacion() {
		return txtDdCenso2018unificacion;
	}

	public void setTxtDdCenso2018unificacion(InputText txtDdCenso2018unificacion) {
		this.txtDdCenso2018unificacion = txtDdCenso2018unificacion;
	}

	public SelectOneMenu getTxtDdMunicipiounificacion() {
		return txtDdMunicipiounificacion;
	}

	public void setTxtDdMunicipiounificacion(SelectOneMenu txtDdMunicipiounificacion) {
		this.txtDdMunicipiounificacion = txtDdMunicipiounificacion;
	}

	public InputText getTxtDdNumeroDeHabitantesPorViviendaunificacion() {
		return txtDdNumeroDeHabitantesPorViviendaunificacion;
	}

	public void setTxtDdNumeroDeHabitantesPorViviendaunificacion(
			InputText txtDdNumeroDeHabitantesPorViviendaunificacion) {
		this.txtDdNumeroDeHabitantesPorViviendaunificacion = txtDdNumeroDeHabitantesPorViviendaunificacion;
	}

	public InputText getTxtDdNumeroDeUsuariosunificacion() {
		return txtDdNumeroDeUsuariosunificacion;
	}

	public void setTxtDdNumeroDeUsuariosunificacion(InputText txtDdNumeroDeUsuariosunificacion) {
		this.txtDdNumeroDeUsuariosunificacion = txtDdNumeroDeUsuariosunificacion;
	}

	public InputText getTxtDdPeriodoDeDiseniounificacion() {
		return txtDdPeriodoDeDiseniounificacion;
	}

	public void setTxtDdPeriodoDeDiseniounificacion(InputText txtDdPeriodoDeDiseniounificacion) {
		this.txtDdPeriodoDeDiseniounificacion = txtDdPeriodoDeDiseniounificacion;
	}

	public InputText getTxtDdPlantaunificacion() {
		return txtDdPlantaunificacion;
	}

	public void setTxtDdPlantaunificacion(InputText txtDdPlantaunificacion) {
		this.txtDdPlantaunificacion = txtDdPlantaunificacion;
	}

	public InputText getTxtDdPoblacionActualunificacion() {
		return txtDdPoblacionActualunificacion;
	}

	public void setTxtDdPoblacionActualunificacion(InputText txtDdPoblacionActualunificacion) {
		this.txtDdPoblacionActualunificacion = txtDdPoblacionActualunificacion;
	}

	public InputText getTxtDdPoblacionEsperadaunificacion() {
		return txtDdPoblacionEsperadaunificacion;
	}

	public void setTxtDdPoblacionEsperadaunificacion(InputText txtDdPoblacionEsperadaunificacion) {
		this.txtDdPoblacionEsperadaunificacion = txtDdPoblacionEsperadaunificacion;
	}

	public InputText getTxtDdTasaGeometricaunificacion() {
		return txtDdTasaGeometricaunificacion;
	}

	public void setTxtDdTasaGeometricaunificacion(InputText txtDdTasaGeometricaunificacion) {
		this.txtDdTasaGeometricaunificacion = txtDdTasaGeometricaunificacion;
	}

	public InputText getTxtDdcCaudalDeCadaReactorunificacion() {
		return txtDdcCaudalDeCadaReactorunificacion;
	}

	public void setTxtDdcCaudalDeCadaReactorunificacion(InputText txtDdcCaudalDeCadaReactorunificacion) {
		this.txtDdcCaudalDeCadaReactorunificacion = txtDdcCaudalDeCadaReactorunificacion;
	}

	public InputText getTxtDdcCaudalDeDiseniolsunificacion() {
		return txtDdcCaudalDeDiseniolsunificacion;
	}

	public void setTxtDdcCaudalDeDiseniolsunificacion(InputText txtDdcCaudalDeDiseniolsunificacion) {
		this.txtDdcCaudalDeDiseniolsunificacion = txtDdcCaudalDeDiseniolsunificacion;
	}

	public InputText getTxtDdcCaudalMaximolsunificacion() {
		return txtDdcCaudalMaximolsunificacion;
	}

	public void setTxtDdcCaudalMaximolsunificacion(InputText txtDdcCaudalMaximolsunificacion) {
		this.txtDdcCaudalMaximolsunificacion = txtDdcCaudalMaximolsunificacion;
	}

	public InputText getTxtDdcCaudalMediolsunificacion() {
		return txtDdcCaudalMediolsunificacion;
	}

	public void setTxtDdcCaudalMediolsunificacion(InputText txtDdcCaudalMediolsunificacion) {
		this.txtDdcCaudalMediolsunificacion = txtDdcCaudalMediolsunificacion;
	}

	public InputText getTxtDdcDboMglunificacion() {
		return txtDdcDboMglunificacion;
	}

	public void setTxtDdcDboMglunificacion(InputText txtDdcDboMglunificacion) {
		this.txtDdcDboMglunificacion = txtDdcDboMglunificacion;
	}

	public InputText getTxtDdcDqoMglunificacion() {
		return txtDdcDqoMglunificacion;
	}

	public void setTxtDdcDqoMglunificacion(InputText txtDdcDqoMglunificacion) {
		this.txtDdcDqoMglunificacion = txtDdcDqoMglunificacion;
	}

	public InputText getTxtDdcNumeroDeUnidadesunificacion() {
		return txtDdcNumeroDeUnidadesunificacion;
	}

	public void setTxtDdcNumeroDeUnidadesunificacion(InputText txtDdcNumeroDeUnidadesunificacion) {
		this.txtDdcNumeroDeUnidadesunificacion = txtDdcNumeroDeUnidadesunificacion;
	}

	public InputText getTxtDdcSstMglunificacion() {
		return txtDdcSstMglunificacion;
	}

	public void setTxtDdcSstMglunificacion(InputText txtDdcSstMglunificacion) {
		this.txtDdcSstMglunificacion = txtDdcSstMglunificacion;
	}

	public InputText getTxtFmdunificacion() {
		return txtFmdunificacion;
	}

	public void setTxtFmdunificacion(InputText txtFmdunificacion) {
		this.txtFmdunificacion = txtFmdunificacion;
	}

	public InputText getTxtFmdCalcuunificacion() {
		return txtFmdCalcuunificacion;
	}

	public void setTxtFmdCalcuunificacion(InputText txtFmdCalcuunificacion) {
		this.txtFmdCalcuunificacion = txtFmdCalcuunificacion;
	}

	public InputText getTxtFmhunificacion() {
		return txtFmhunificacion;
	}

	public void setTxtFmhunificacion(InputText txtFmhunificacion) {
		this.txtFmhunificacion = txtFmhunificacion;
	}

	public InputText getTxtFmhCalcuunificacion() {
		return txtFmhCalcuunificacion;
	}

	public void setTxtFmhCalcuunificacion(InputText txtFmhCalcuunificacion) {
		this.txtFmhCalcuunificacion = txtFmhCalcuunificacion;
	}

	public InputText getTxtFmmunificacion() {
		return txtFmmunificacion;
	}

	public void setTxtFmmunificacion(InputText txtFmmunificacion) {
		this.txtFmmunificacion = txtFmmunificacion;
	}

	public InputText getTxtFmmCalcuunificacion() {
		return txtFmmCalcuunificacion;
	}

	public void setTxtFmmCalcuunificacion(InputText txtFmmCalcuunificacion) {
		this.txtFmmCalcuunificacion = txtFmmCalcuunificacion;
	}

	public InputText getTxtCaudalMaximoDiariounificacion() {
		return txtCaudalMaximoDiariounificacion;
	}

	public void setTxtCaudalMaximoDiariounificacion(InputText txtCaudalMaximoDiariounificacion) {
		this.txtCaudalMaximoDiariounificacion = txtCaudalMaximoDiariounificacion;
	}

	public InputText getTxtCaudalMaximoHorariounificacion() {
		return txtCaudalMaximoHorariounificacion;
	}

	public void setTxtCaudalMaximoHorariounificacion(InputText txtCaudalMaximoHorariounificacion) {
		this.txtCaudalMaximoHorariounificacion = txtCaudalMaximoHorariounificacion;
	}

	public InputText getTxtCaudalMaximoMensualunificacion() {
		return txtCaudalMaximoMensualunificacion;
	}

	public void setTxtCaudalMaximoMensualunificacion(InputText txtCaudalMaximoMensualunificacion) {
		this.txtCaudalMaximoMensualunificacion = txtCaudalMaximoMensualunificacion;
	}

	// fin getter y setter unificacion

	// continuacion getter y setter sedi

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

	// fin continuacion sedi

	// laguna setter y getter

	public InputText getTxtUsruAlturaTotalM() {
		return txtUsruAlturaTotalM;
	}

	public void setTxtUsruAlturaTotalM(InputText txtUsruAlturaTotalM) {
		this.txtUsruAlturaTotalM = txtUsruAlturaTotalM;
	}

	public InputText getTxtNumeroUniUasb() {
		return txtNumeroUniUasb;
	}

	public void setTxtNumeroUniUasb(InputText txtNumeroUniUasb) {
		this.txtNumeroUniUasb = txtNumeroUniUasb;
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

	// fin laguna getter y setter

	// facultiva getter y setter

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

	// termina getter y setter facultativa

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

	public InputText getTxtLaguUsruAlturaTotalM() {
		return txtLaguUsruAlturaTotalM;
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

	public void setTxtLaguUsruAlturaTotalM(InputText txtLaguUsruAlturaTotalM) {
		this.txtLaguUsruAlturaTotalM = txtLaguUsruAlturaTotalM;
	}

	public InputText getTxtLaguUsruAlturaUtilM() {
		return txtLaguUsruAlturaUtilM;
	}

	public void setTxtLaguUsruAlturaUtilM(InputText txtLaguUsruAlturaUtilM) {
		this.txtLaguUsruAlturaUtilM = txtLaguUsruAlturaUtilM;
	}

	public InputText getTxtLaguUsruDistanciaALinderosM() {
		return txtLaguUsruDistanciaALinderosM;
	}

	public void setTxtLaguUsruDistanciaALinderosM(InputText txtLaguUsruDistanciaALinderosM) {
		this.txtLaguUsruDistanciaALinderosM = txtLaguUsruDistanciaALinderosM;
	}

	public Double getLargoSedimentacion() {
		return largoSedimentacion;
	}

	public void setLargoSedimentacion(Double largoSedimentacion) {
		this.largoSedimentacion = largoSedimentacion;
	}

	public InputText getTxtLaguUsruEspesorDeLosaM() {
		return txtLaguUsruEspesorDeLosaM;
	}

	public void setTxtLaguUsruEspesorDeLosaM(InputText txtLaguUsruEspesorDeLosaM) {
		this.txtLaguUsruEspesorDeLosaM = txtLaguUsruEspesorDeLosaM;
	}

	public InputText getTxtLaguUsruEspesorDeMurosM() {
		return txtLaguUsruEspesorDeMurosM;
	}

	public void setTxtLaguUsruEspesorDeMurosM(InputText txtLaguUsruEspesorDeMurosM) {
		this.txtLaguUsruEspesorDeMurosM = txtLaguUsruEspesorDeMurosM;
	}

	public InputText getTxtLaguUsruL1M() {
		return txtLaguUsruL1M;
	}

	public void setTxtLaguUsruL1M(InputText txtLaguUsruL1M) {
		this.txtLaguUsruL1M = txtLaguUsruL1M;
	}

	public InputText getTxtLaguUsruProfundidadDeExcavacionM() {
		return txtLaguUsruProfundidadDeExcavacionM;
	}

	public void setTxtLaguUsruProfundidadDeExcavacionM(InputText txtLaguUsruProfundidadDeExcavacionM) {
		this.txtLaguUsruProfundidadDeExcavacionM = txtLaguUsruProfundidadDeExcavacionM;
	}

	// getter y setter tanque

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetalle() {
		return dataDetalle;
	}

	public void setDataDetalle(List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) {
		this.dataDetalle = dataDetalle;
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetalle2() {
		return dataDetalle2;
	}

	public void setDataDetalle2(List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle2) {
		this.dataDetalle2 = dataDetalle2;
	}

	public String action_registrar_tecnologia(ActionEvent evt) {
		selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes().get("selectedAlternativaSta"));
		try {

			Long id = selectedAlternativaSta.getAlternativaStaId();
			alternativaStaIdFinal = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				ocultarHumedal = " false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";
				ocultarFpercolador = " false";
				ocultarlodosactivados = "false";
				ocultarsediSecundario = "false";
				ocultarColectores = "false";
				ocultarBiodigestor = "false";
				ocultarLaguna = "false";
				ocultarUasb = "false";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "false";

				entity = lista.get(0);

				txtTipoTecnologia.setValue(null);
				if (txtTipoTecnologia != null) {
					txtTipoTecnologia.setValue(null);
				}
				txtTipoTecnologia.setDisabled(false);

				txtNombre.setValue(selectedAlternativaSta.getNombre());
				txtNombre.setReadonly(true);
				txtDescripcion.setValue(selectedAlternativaSta.getDescripcion());
				txtDescripcion.setReadonly(true);

				txtCaudalMaximoDiariounificacion.setValue(selectedAlternativaSta.getCaudalMaximoDiario());
				txtCaudalMaximoDiariounificacion.setReadonly(true);
				txtCaudalMaximoHorariounificacion.setValue(selectedAlternativaSta.getCaudalMaximoHorario());
				txtCaudalMaximoHorariounificacion.setReadonly(true);
				txtCaudalMaximoMensualunificacion.setValue(selectedAlternativaSta.getCaudalMaximoMensual());
				txtCaudalMaximoMensualunificacion.setReadonly(true);

				txtFmdunificacion.setValue(selectedAlternativaSta.getFmd());
				txtFmdunificacion.setReadonly(true);
				txtFmdCalcuunificacion.setValue(selectedAlternativaSta.getFmdCalcu());
				txtFmdCalcuunificacion.setReadonly(true);
				txtFmhunificacion.setValue(selectedAlternativaSta.getFmh());
				txtFmhunificacion.setReadonly(true);
				txtFmhCalcuunificacion.setValue(selectedAlternativaSta.getFmhCalcu());
				txtFmhCalcuunificacion.setReadonly(true);
				txtFmmunificacion.setValue(selectedAlternativaSta.getFmm());
				txtFmmunificacion.setReadonly(true);
				txtFmmCalcuunificacion.setValue(selectedAlternativaSta.getFmmCalcu());
				txtFmmCalcuunificacion.setReadonly(true);

				txtApdcColiformesFecalesPercapitaUfchabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcColiformesFecalesPercapitaUfchabdia());
				txtApdcColiformesFecalesPercapitaUfchabdiaunificacion.setReadonly(true);
				txtApdcDbo5PercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcDbo5PercapitaKghabdia());
				txtApdcDbo5PercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcDqoPercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcDqoPercapitaKghabdia());
				txtApdcDqoPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcEcoliPercapitaUfchabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcEcoliPercapitaUfchabdia());
				txtApdcEcoliPercapitaUfchabdiaunificacion.setReadonly(true);
				txtApdcHuevosHelmintosPercapitaHuevoslunificacion
						.setValue(selectedAlternativaSta.getApdcHuevosHelmintosPercapitaHuevosl());
				txtApdcHuevosHelmintosPercapitaHuevoslunificacion.setReadonly(true);
				txtApdcNitrogenoTotalPercapitaKghabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcNitrogenoTotalPercapitaKghabdia());
				txtApdcNitrogenoTotalPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcSstPercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcSstPercapitaKghabdia());
				txtApdcSstPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcSulfatosPercapitaKghabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcSulfatosPercapitaKghabdia());
				txtApdcSulfatosPercapitaKghabdiaunificacion.setReadonly(true);
				txtDistanciaLinderosParaAreaUnificado.setValue(selectedAlternativaSta.getAreaDeInfiltracionProy());
				txtCcddDbo5AfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddDbo5AfluenteKgdia());
				txtCcddDbo5AfluenteKgdiaunificacion.setReadonly(true);
				txtCcddDqoAfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddDqoAfluenteKgdia());
				txtCcddDqoAfluenteKgdiaunificacion.setReadonly(true);
				txtCcddSstAfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddSstAfluenteKgdia());
				txtCcddSstAfluenteKgdiaunificacion.setReadonly(true);
				txtCcddTaTemperaturaAmbienteocunificacion
						.setValue(selectedAlternativaSta.getCcddTaTemperaturaAmbienteoc());
				txtCcddTaTemperaturaAmbienteocunificacion.setReadonly(true);
				txtCcddTitemperaturaAfluenteocunificacion
						.setValue(selectedAlternativaSta.getCcddTitemperaturaAfluenteoc());
				txtCcddTitemperaturaAfluenteocunificacion.setReadonly(true);
				txtCdaColiformesFecalesUfc100mlunificacion
						.setValue(selectedAlternativaSta.getCdaColiformesFecalesUfc100ml());
				txtCdaColiformesFecalesUfc100mlunificacion.setReadonly(true);
				txtCdaDbomglunificacion.setValue(selectedAlternativaSta.getCdaDbomgl());
				txtCdaDbomglunificacion.setReadonly(true);
				txtCdaDqomlgunificacion.setValue(selectedAlternativaSta.getCdaDqomlg());
				txtCdaDqomlgunificacion.setReadonly(true);
				txtCdaEcoliUfc100Mlunificacion.setValue(selectedAlternativaSta.getCdaEcoliUfc100Ml());
				txtCdaEcoliUfc100Mlunificacion.setReadonly(true);
				txtCdaHuevosDeHelmintosHuevoslitrounificacion
						.setValue(selectedAlternativaSta.getCdaHuevosDeHelmintosHuevoslitro());
				txtCdaHuevosDeHelmintosHuevoslitrounificacion.setReadonly(true);
				txtCdaNitrogenoTotalmglunificacion.setValue(selectedAlternativaSta.getCdaNitrogenoTotalmgl());
				txtCdaNitrogenoTotalmglunificacion.setReadonly(true);
				txtCdaPhunificacion.setValue(selectedAlternativaSta.getCdaPh());
				txtCdaPhunificacion.setReadonly(true);
				txtCdaSstmglunificacion.setValue(selectedAlternativaSta.getCdaSstmgl());
				txtCdaSstmglunificacion.setReadonly(true);
				txtCdaSulfatosmglunificacion.setValue(selectedAlternativaSta.getCdaSulfatosmgl());
				txtCdaSulfatosmglunificacion.setReadonly(true);
				txtCdaTemperaturaunificacion.setValue(selectedAlternativaSta.getCdaTemperatura());
				txtCdaTemperaturaunificacion.setReadonly(true);
				txtCddAreaComercialunificacion.setValue(selectedAlternativaSta.getCddAreaComercial());
				txtCddAreaComercialunificacion.setReadonly(true);
				txtCddAreaIndustrialunificacion.setValue(selectedAlternativaSta.getCddAreaIndustrial());
				txtCddAreaIndustrialunificacion.setReadonly(true);
				txtCddAreaInfiltracionHasunificacion.setValue(selectedAlternativaSta.getCddAreaInfiltracionHas());
				txtCddAreaInfiltracionHasunificacion.setReadonly(true);
				txtCddAreaInstitucionalesunificacion.setValue(selectedAlternativaSta.getCddAreaInstitucionales());
				txtCddAreaInstitucionalesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesComercialesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesComerciales());
				txtCddCaudalDeAguasResidualesComercialesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesDomesticasunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesDomesticas());
				txtCddCaudalDeAguasResidualesDomesticasunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesIndustrialesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesIndustriales());
				txtCddCaudalDeAguasResidualesIndustrialesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesInstitucionalesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesInstitucionales());
				txtCddCaudalDeAguasResidualesInstitucionalesunificacion.setReadonly(true);
				txtCddCaudalDeInfiltracionLsunificacion.setValue(selectedAlternativaSta.getCddCaudalDeInfiltracionLs());
				txtCddCaudalDeInfiltracionLsunificacion.setReadonly(true);
				txtCddCaudalTotalDeAguasResidualesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalTotalDeAguasResiduales());
				txtCddCaudalTotalDeAguasResidualesunificacion.setReadonly(true);
				txtCddCoberturaDeAlcantarilladounificacion
						.setValue(selectedAlternativaSta.getCddCoberturaDeAlcantarillado());
				txtCddCoberturaDeAlcantarilladounificacion.setReadonly(true);
				txtCddDotacionNetaunificacion.setValue(selectedAlternativaSta.getCddDotacionNeta());
				txtCddDotacionNetaunificacion.setReadonly(true);
				txtCddFactorDeRetornounificacion.setValue(selectedAlternativaSta.getCddFactorDeRetorno());
				txtCddFactorDeRetornounificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesComercialesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesComerciales());
				txtCddFactorProduccionDeAguasResidualesComercialesunificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesIndustriales());
				txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesInstitucionales());
				txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion.setReadonly(true);
				txtCddInfiltracionLshasunificacion.setValue(selectedAlternativaSta.getCddInfiltracionLshas());
				txtCddInfiltracionLshasunificacion.setReadonly(true);
				txtCddQmedioLsunificacion.setValue(selectedAlternativaSta.getCddQmedioLs());
				txtCddQmedioLsunificacion.setReadonly(true);

				txtDdAniocensounificacion.setValue(selectedAlternativaSta.getDdAniocenso());
				txtDdAniocensounificacion.setReadonly(true);
				txtDdCenso2018unificacion.setValue(selectedAlternativaSta.getDdCenso2018());
				txtDdCenso2018unificacion.setReadonly(true);
				txtDdMunicipiounificacion.setValue(selectedAlternativaSta.getDdMunicipio());
				txtDdMunicipiounificacion.setDisabled(false);
				txtDdNumeroDeHabitantesPorViviendaunificacion
						.setValue(selectedAlternativaSta.getDdNumeroDeHabitantesPorVivienda());
				txtDdNumeroDeHabitantesPorViviendaunificacion.setReadonly(true);
				txtDdNumeroDeUsuariosunificacion.setValue(selectedAlternativaSta.getDdNumeroDeUsuarios());
				txtDdNumeroDeUsuariosunificacion.setReadonly(true);
				txtDdPeriodoDeDiseniounificacion.setValue(selectedAlternativaSta.getDdPeriodoDeDisenio());
				txtDdPeriodoDeDiseniounificacion.setReadonly(true);
				txtDdPlantaunificacion.setValue(selectedAlternativaSta.getDdPlanta());
				txtDdPlantaunificacion.setReadonly(true);
				txtDdPoblacionActualunificacion.setValue(selectedAlternativaSta.getDdPoblacionActual());
				txtDdPoblacionActualunificacion.setReadonly(true);
				txtDdPoblacionEsperadaunificacion.setValue(selectedAlternativaSta.getDdPoblacionEsperada());
				txtDdPoblacionEsperadaunificacion.setReadonly(true);
				txtDdTasaGeometricaunificacion.setValue(selectedAlternativaSta.getDdTasaGeometrica());
				txtDdTasaGeometricaunificacion.setReadonly(true);
				// txtDdcCaudalDeCadaReactorunificacion.setValue(selectedAlternativaSta.getDdcCaudalDeCadaReactor());
				// txtDdcCaudalDeCadaReactorunificacion.setDisabled(false);
				// txtDdcCaudalDeDiseniolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalDeDiseniols());
				// txtDdcCaudalDeDiseniolsunificacion.setDisabled(false);
				// txtDdcCaudalMaximolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalMaximols());
				// txtDdcCaudalMaximolsunificacion.setDisabled(false);
				// txtDdcCaudalMediolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalMediols());
				// txtDdcCaudalMediolsunificacion.setDisabled(false);
				// txtDdcDboMglunificacion.setValue(selectedAlternativaSta.getDdcDboMgl());
				// txtDdcDboMglunificacion.setDisabled(false);
				// txtDdcDqoMglunificacion.setValue(selectedAlternativaSta.getDdcDqoMgl());
				// txtDdcDqoMglunificacion.setDisabled(false);
				txtDdcNumeroDeUnidadesunificacion.setValue(selectedAlternativaSta.getDdcNumeroDeUnidades());
				txtDdcNumeroDeUnidadesunificacion.setReadonly(true);
				// txtDdcSstMglunificacion.setValue(selectedAlternativaSta.getDdcSstMgl());
				// txtDdcSstMglunificacion.setDisabled(false);

				disable_laguna = "true";
				disable_sediprimario = "true";
				disable_facultiva = "true";
				disable_uasbcircu = "true";
				disable_tanque = "true";
				disable_filtroAnaero = "true";
				disable_humedal = "true";

				activeTapIndex = 0;
				btnSaveTecnlogia.setDisabled(false);
				setShowDialog(true);

			}

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	// getter setter humedal

	public String action_registrar_tecnologia2(ActionEvent evt) {
		selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes().get("selectedAlternativaSta"));
		try {

			Long id = selectedAlternativaSta.getAlternativaStaId();
			alternativaStaIdFinal = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				ocultarHumedal = " false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";
				ocultarFpercolador = " false";
				ocultarlodosactivados = "false";
				ocultarsediSecundario = "false";
				ocultarColectores = "false";
				ocultarBiodigestor = "false";
				ocultarLaguna = "false";
				ocultarUasb = "false";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "false";

				entity = lista.get(0);
				txtTipoTecnologia.setValue(selectedAlternativaSta.getTipoTecnologia());
				if (txtTipoTecnologia != null) {
					txtTipoTecnologia.setValue(null);
				}
				txtTipoTecnologia.setDisabled(false);

				txtNombre.setValue(selectedAlternativaSta.getNombre());
				txtNombre.setReadonly(true);
				txtDescripcion.setValue(selectedAlternativaSta.getDescripcion());
				txtDescripcion.setReadonly(true);

				txtCaudalMaximoDiariounificacion.setValue(selectedAlternativaSta.getCaudalMaximoDiario());
				txtCaudalMaximoDiariounificacion.setReadonly(true);
				txtCaudalMaximoHorariounificacion.setValue(selectedAlternativaSta.getCaudalMaximoHorario());
				txtCaudalMaximoHorariounificacion.setReadonly(true);
				txtCaudalMaximoMensualunificacion.setValue(selectedAlternativaSta.getCaudalMaximoMensual());
				txtCaudalMaximoMensualunificacion.setReadonly(true);

				txtFmdunificacion.setValue(selectedAlternativaSta.getFmd());
				txtFmdunificacion.setReadonly(true);
				txtFmdCalcuunificacion.setValue(selectedAlternativaSta.getFmdCalcu());
				txtFmdCalcuunificacion.setReadonly(true);
				txtFmhunificacion.setValue(selectedAlternativaSta.getFmh());
				txtFmhunificacion.setReadonly(true);
				txtFmhCalcuunificacion.setValue(selectedAlternativaSta.getFmhCalcu());
				txtFmhCalcuunificacion.setReadonly(true);
				txtFmmunificacion.setValue(selectedAlternativaSta.getFmm());
				txtFmmunificacion.setReadonly(true);
				txtFmmCalcuunificacion.setValue(selectedAlternativaSta.getFmmCalcu());
				txtFmmCalcuunificacion.setReadonly(true);

				txtApdcColiformesFecalesPercapitaUfchabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcColiformesFecalesPercapitaUfchabdia());
				txtApdcColiformesFecalesPercapitaUfchabdiaunificacion.setReadonly(true);
				txtApdcDbo5PercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcDbo5PercapitaKghabdia());
				txtApdcDbo5PercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcDqoPercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcDqoPercapitaKghabdia());
				txtApdcDqoPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcEcoliPercapitaUfchabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcEcoliPercapitaUfchabdia());
				txtApdcEcoliPercapitaUfchabdiaunificacion.setReadonly(true);
				txtApdcHuevosHelmintosPercapitaHuevoslunificacion
						.setValue(selectedAlternativaSta.getApdcHuevosHelmintosPercapitaHuevosl());
				txtApdcHuevosHelmintosPercapitaHuevoslunificacion.setReadonly(true);
				txtApdcNitrogenoTotalPercapitaKghabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcNitrogenoTotalPercapitaKghabdia());
				txtApdcNitrogenoTotalPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcSstPercapitaKghabdiaunificacion.setValue(selectedAlternativaSta.getApdcSstPercapitaKghabdia());
				txtApdcSstPercapitaKghabdiaunificacion.setReadonly(true);
				txtApdcSulfatosPercapitaKghabdiaunificacion
						.setValue(selectedAlternativaSta.getApdcSulfatosPercapitaKghabdia());
				txtApdcSulfatosPercapitaKghabdiaunificacion.setReadonly(true);
				txtDistanciaLinderosParaAreaUnificado.setValue(selectedAlternativaSta.getAreaDeInfiltracionProy());
				txtCcddDbo5AfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddDbo5AfluenteKgdia());
				txtCcddDbo5AfluenteKgdiaunificacion.setReadonly(true);
				txtCcddDqoAfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddDqoAfluenteKgdia());
				txtCcddDqoAfluenteKgdiaunificacion.setReadonly(true);
				txtCcddSstAfluenteKgdiaunificacion.setValue(selectedAlternativaSta.getCcddSstAfluenteKgdia());
				txtCcddSstAfluenteKgdiaunificacion.setReadonly(true);
				txtCcddTaTemperaturaAmbienteocunificacion
						.setValue(selectedAlternativaSta.getCcddTaTemperaturaAmbienteoc());
				txtCcddTaTemperaturaAmbienteocunificacion.setReadonly(true);
				txtCcddTitemperaturaAfluenteocunificacion
						.setValue(selectedAlternativaSta.getCcddTitemperaturaAfluenteoc());
				txtCcddTitemperaturaAfluenteocunificacion.setReadonly(true);
				txtCdaColiformesFecalesUfc100mlunificacion
						.setValue(selectedAlternativaSta.getCdaColiformesFecalesUfc100ml());
				txtCdaColiformesFecalesUfc100mlunificacion.setReadonly(true);
				txtCdaDbomglunificacion.setValue(selectedAlternativaSta.getCdaDbomgl());
				txtCdaDbomglunificacion.setReadonly(true);
				txtCdaDqomlgunificacion.setValue(selectedAlternativaSta.getCdaDqomlg());
				txtCdaDqomlgunificacion.setReadonly(true);
				txtCdaEcoliUfc100Mlunificacion.setValue(selectedAlternativaSta.getCdaEcoliUfc100Ml());
				txtCdaEcoliUfc100Mlunificacion.setReadonly(true);
				txtCdaHuevosDeHelmintosHuevoslitrounificacion
						.setValue(selectedAlternativaSta.getCdaHuevosDeHelmintosHuevoslitro());
				txtCdaHuevosDeHelmintosHuevoslitrounificacion.setReadonly(true);
				txtCdaNitrogenoTotalmglunificacion.setValue(selectedAlternativaSta.getCdaNitrogenoTotalmgl());
				txtCdaNitrogenoTotalmglunificacion.setReadonly(true);
				txtCdaPhunificacion.setValue(selectedAlternativaSta.getCdaPh());
				txtCdaPhunificacion.setReadonly(true);
				txtCdaSstmglunificacion.setValue(selectedAlternativaSta.getCdaSstmgl());
				txtCdaSstmglunificacion.setReadonly(true);
				txtCdaSulfatosmglunificacion.setValue(selectedAlternativaSta.getCdaSulfatosmgl());
				txtCdaSulfatosmglunificacion.setReadonly(true);
				txtCdaTemperaturaunificacion.setValue(selectedAlternativaSta.getCdaTemperatura());
				txtCdaTemperaturaunificacion.setReadonly(true);
				txtCddAreaComercialunificacion.setValue(selectedAlternativaSta.getCddAreaComercial());
				txtCddAreaComercialunificacion.setReadonly(true);
				txtCddAreaIndustrialunificacion.setValue(selectedAlternativaSta.getCddAreaIndustrial());
				txtCddAreaIndustrialunificacion.setReadonly(true);
				txtCddAreaInfiltracionHasunificacion.setValue(selectedAlternativaSta.getCddAreaInfiltracionHas());
				txtCddAreaInfiltracionHasunificacion.setReadonly(true);
				txtCddAreaInstitucionalesunificacion.setValue(selectedAlternativaSta.getCddAreaInstitucionales());
				txtCddAreaInstitucionalesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesComercialesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesComerciales());
				txtCddCaudalDeAguasResidualesComercialesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesDomesticasunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesDomesticas());
				txtCddCaudalDeAguasResidualesDomesticasunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesIndustrialesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesIndustriales());
				txtCddCaudalDeAguasResidualesIndustrialesunificacion.setReadonly(true);
				txtCddCaudalDeAguasResidualesInstitucionalesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalDeAguasResidualesInstitucionales());
				txtCddCaudalDeAguasResidualesInstitucionalesunificacion.setReadonly(true);
				txtCddCaudalDeInfiltracionLsunificacion.setValue(selectedAlternativaSta.getCddCaudalDeInfiltracionLs());
				txtCddCaudalDeInfiltracionLsunificacion.setReadonly(true);
				txtCddCaudalTotalDeAguasResidualesunificacion
						.setValue(selectedAlternativaSta.getCddCaudalTotalDeAguasResiduales());
				txtCddCaudalTotalDeAguasResidualesunificacion.setReadonly(true);
				txtCddCoberturaDeAlcantarilladounificacion
						.setValue(selectedAlternativaSta.getCddCoberturaDeAlcantarillado());
				txtCddCoberturaDeAlcantarilladounificacion.setReadonly(true);
				txtCddDotacionNetaunificacion.setValue(selectedAlternativaSta.getCddDotacionNeta());
				txtCddDotacionNetaunificacion.setReadonly(true);
				txtCddFactorDeRetornounificacion.setValue(selectedAlternativaSta.getCddFactorDeRetorno());
				txtCddFactorDeRetornounificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesComercialesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesComerciales());
				txtCddFactorProduccionDeAguasResidualesComercialesunificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesIndustriales());
				txtCddFactorProduccionDeAguasResidualesIndustrialesunificacion.setReadonly(true);
				txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion
						.setValue(selectedAlternativaSta.getCddFactorProduccionDeAguasResidualesInstitucionales());
				txtCddFactorProduccionDeAguasResidualesInstitucionalesunificacion.setReadonly(true);
				txtCddInfiltracionLshasunificacion.setValue(selectedAlternativaSta.getCddInfiltracionLshas());
				txtCddInfiltracionLshasunificacion.setReadonly(true);
				txtCddQmedioLsunificacion.setValue(selectedAlternativaSta.getCddQmedioLs());
				txtCddQmedioLsunificacion.setReadonly(true);

				txtDdAniocensounificacion.setValue(selectedAlternativaSta.getDdAniocenso());
				txtDdAniocensounificacion.setReadonly(true);
				txtDdCenso2018unificacion.setValue(selectedAlternativaSta.getDdCenso2018());
				txtDdCenso2018unificacion.setReadonly(true);
				txtDdMunicipiounificacion.setValue(selectedAlternativaSta.getDdMunicipio());
				txtDdMunicipiounificacion.setDisabled(false);
				txtDdNumeroDeHabitantesPorViviendaunificacion
						.setValue(selectedAlternativaSta.getDdNumeroDeHabitantesPorVivienda());
				txtDdNumeroDeHabitantesPorViviendaunificacion.setReadonly(true);
				txtDdNumeroDeUsuariosunificacion.setValue(selectedAlternativaSta.getDdNumeroDeUsuarios());
				txtDdNumeroDeUsuariosunificacion.setReadonly(true);
				txtDdPeriodoDeDiseniounificacion.setValue(selectedAlternativaSta.getDdPeriodoDeDisenio());
				txtDdPeriodoDeDiseniounificacion.setReadonly(true);
				txtDdPlantaunificacion.setValue(selectedAlternativaSta.getDdPlanta());
				txtDdPlantaunificacion.setReadonly(true);
				txtDdPoblacionActualunificacion.setValue(selectedAlternativaSta.getDdPoblacionActual());
				txtDdPoblacionActualunificacion.setReadonly(true);
				txtDdPoblacionEsperadaunificacion.setValue(selectedAlternativaSta.getDdPoblacionEsperada());
				txtDdPoblacionEsperadaunificacion.setReadonly(true);
				txtDdTasaGeometricaunificacion.setValue(selectedAlternativaSta.getDdTasaGeometrica());
				txtDdTasaGeometricaunificacion.setReadonly(true);
				// txtDdcCaudalDeCadaReactorunificacion.setValue(selectedAlternativaSta.getDdcCaudalDeCadaReactor());
				// txtDdcCaudalDeCadaReactorunificacion.setDisabled(false);
				// txtDdcCaudalDeDiseniolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalDeDiseniols());
				// txtDdcCaudalDeDiseniolsunificacion.setDisabled(false);
				// txtDdcCaudalMaximolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalMaximols());
				// txtDdcCaudalMaximolsunificacion.setDisabled(false);
				// txtDdcCaudalMediolsunificacion.setValue(selectedAlternativaSta.getDdcCaudalMediols());
				// txtDdcCaudalMediolsunificacion.setDisabled(false);
				// txtDdcDboMglunificacion.setValue(selectedAlternativaSta.getDdcDboMgl());
				// txtDdcDboMglunificacion.setDisabled(false);
				// txtDdcDqoMglunificacion.setValue(selectedAlternativaSta.getDdcDqoMgl());
				// txtDdcDqoMglunificacion.setDisabled(false);
				txtDdcNumeroDeUnidadesunificacion.setValue(selectedAlternativaSta.getDdcNumeroDeUnidades());
				txtDdcNumeroDeUnidadesunificacion.setReadonly(true);
				// txtDdcSstMglunificacion.setValue(selectedAlternativaSta.getDdcSstMgl());
				// txtDdcSstMglunificacion.setDisabled(false);

				disable_laguna = "true";
				disable_sediprimario = "true";
				disable_facultiva = "true";
				disable_uasbcircu = "true";
				disable_tanque = "true";
				disable_filtroAnaero = "true";
				disable_humedal = "true";

				activeTapIndex = 0;
				btnSaveTecnlogia.setDisabled(false);
				setShowDialog(true);

			}

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	public InputNumber getTxtsubtotalCostoOcv() {
		return txtsubtotalCostoOcv;
	}

	public InputText getTxtnumeroUnidades() {
		return txtnumeroUnidades;
	}

	public void setTxtnumeroUnidades(InputText txtnumeroUnidades) {
		this.txtnumeroUnidades = txtnumeroUnidades;
	}

	public InputText getTxtnitrogenoAmoniacalAfluente() {
		return txtnitrogenoAmoniacalAfluente;
	}

	public void setTxtnitrogenoAmoniacalAfluente(InputText txtnitrogenoAmoniacalAfluente) {
		this.txtnitrogenoAmoniacalAfluente = txtnitrogenoAmoniacalAfluente;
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

	public void setTxtsubtotalCostoOcv(InputNumber txtsubtotalCostoOcv) {
		this.txtsubtotalCostoOcv = txtsubtotalCostoOcv;
	}

	public InputNumber getTxtsubtotalRecursos() {
		return txtsubtotalRecursos;
	}

	public void setTxtsubtotalRecursos(InputNumber txtsubtotalRecursos) {
		this.txtsubtotalRecursos = txtsubtotalRecursos;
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

	public String getDisable_laguna() {
		return disable_laguna;
	}

	public void setDisable_laguna(String disable_laguna) {
		this.disable_laguna = disable_laguna;
	}

	public String getDisable_sediprimario() {
		return disable_sediprimario;
	}

	public void setDisable_sediprimario(String disable_sediprimario) {
		this.disable_sediprimario = disable_sediprimario;
	}

	public String getDisable_facultiva() {
		return disable_facultiva;
	}

	public void setDisable_facultiva(String disable_facultiva) {
		this.disable_facultiva = disable_facultiva;
	}

	public String getDisable_uasbcircu() {
		return disable_uasbcircu;
	}

	public void setDisable_uasbcircu(String disable_uasbcircu) {
		this.disable_uasbcircu = disable_uasbcircu;
	}

	public String getDisable_tanque() {
		return disable_tanque;
	}

	public void setDisable_tanque(String disable_tanque) {
		this.disable_tanque = disable_tanque;
	}

	public String getDisable_filtroAnaero() {
		return disable_filtroAnaero;
	}

	public void setDisable_filtroAnaero(String disable_filtroAnaero) {
		this.disable_filtroAnaero = disable_filtroAnaero;
	}

	public String getDisable_humedal() {
		return disable_humedal;
	}

	public void setDisable_humedal(String disable_humedal) {
		this.disable_humedal = disable_humedal;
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

	// getter y setter anaerobios

	public InputText getTxtCaudalMedioM3d() {
		return txtCaudalMedioM3d;
	}

	public InputText getTxtNumeroUnidesfilAnaerobio() {
		return txtNumeroUnidesfilAnaerobio;
	}

	public void setTxtNumeroUnidesfilAnaerobio(InputText txtNumeroUnidesfilAnaerobio) {
		this.txtNumeroUnidesfilAnaerobio = txtNumeroUnidesfilAnaerobio;
	}

	public InputText getTxtlienderos() {
		return txtlienderos;
	}

	public void setTxtlienderos(InputText txtlienderos) {
		this.txtlienderos = txtlienderos;
	}

	public void setTxtCaudalMedioM3d(InputText txtCaudalMedioM3d) {
		this.txtCaudalMedioM3d = txtCaudalMedioM3d;
	}

	public InputText getTxtDqoEfluenteMgl() {
		return txtDqoEfluenteMgl;
	}

	public void setTxtDqoEfluenteMgl(InputText txtDqoEfluenteMgl) {
		this.txtDqoEfluenteMgl = txtDqoEfluenteMgl;
	}

	public InputText getTxtAncho() {
		return txtAncho;
	}

	public void setTxtAncho(InputText txtAncho) {
		this.txtAncho = txtAncho;
	}

	public InputText getTxtAlturaDeExcavacionM() {
		return txtAlturaDeExcavacionM;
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

	public InputText getTxtChequeoTiempoDeRetencionH() {
		return txtChequeoTiempoDeRetencionH;
	}

	public void setTxtChequeoTiempoDeRetencionH(InputText txtChequeoTiempoDeRetencionH) {
		this.txtChequeoTiempoDeRetencionH = txtChequeoTiempoDeRetencionH;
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

	public InputText getTxtFalsoFondo() {
		return txtFalsoFondo;
	}

	public void setTxtFalsoFondo(InputText txtFalsoFondo) {
		this.txtFalsoFondo = txtFalsoFondo;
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

	public InputText getTxtTiempoDeRetencionH() {
		return txtTiempoDeRetencionH;
	}

	public void setTxtTiempoDeRetencionH(InputText txtTiempoDeRetencionH) {
		this.txtTiempoDeRetencionH = txtTiempoDeRetencionH;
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

	public String action_save_tecnologia() {
		try {

			String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecun);
			String tipoDeTecnologias = FacesUtils.checkString(tipoTecnologia2);

			if (priamrioSecun.equals("Primaria")) {

				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("uasb_circular")) {

					Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
							"uasb_circular" };
					List<TecnologiaTratamientoAguaUasbcircu> lista = null;

					lista = (alternativaStaIdFinal != null)
							? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAguaUasbcircu(condicion, null,
									null)
							: null;

					if (lista != null && lista.size() > 0) {
						Long idRegistro = lista.get(0).getTecnologiaTratamientoAguaId();
						action_modify_uasb_circular(idRegistro);

					} else {
						action_create_uasb_circular();
					}

				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("tanque_sep")) {
					action_create_laguna_tanque_septico();
				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("sedimentador_pri")) {
					action_create_sedimentador_primario();
				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("laguna_altat")) {
					action_create_laguna_alta();
				}

			}
			if (priamrioSecun.equals("Secundaria")) {

				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("uasb_circular")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					action_create_uasb_circular();
					action_create_facultiva_yblafes();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("uasb_circular")
						&& tipoDeTecnologias.equals("humedal")) {
					action_create_uasb_circular();
					action_create_humedal();

				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("uasb_circular")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					action_create_uasb_circular();
					action_create_anaerobios();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("laguna_altat")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					action_create_laguna_alta();
					action_create_facultiva_yblafes();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("laguna_altat")
						&& tipoDeTecnologias.equals("humedal")) {
					action_create_laguna_alta();
					action_create_humedal();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("laguna_altat")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					action_create_laguna_alta();
					action_create_anaerobios();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("tanque_sep")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					action_create_laguna_tanque_septico();
					action_create_facultiva_yblafes();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("tanque_sep")
						&& tipoDeTecnologias.equals("humedal")) {
					action_create_laguna_tanque_septico();
					action_create_humedal();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("tanque_sep")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					action_create_laguna_tanque_septico();
					action_create_anaerobios();

				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					action_create_sedimentador_primario();
					action_create_facultiva_yblafes();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("humedal")) {
					action_create_sedimentador_primario();
					action_create_humedal();
				}
				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					action_create_sedimentador_primario();
					action_create_anaerobios();
				}

			}

			action_clear();

		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_laguna_tanque_septico() {

		try {
			TecnologiaTratamientoAgua entityLagunaTanque = new TecnologiaTratamientoAgua();

			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entityLagunaTanque.setAlternativastaid(alternativaStaIdFinal);

			entityLagunaTanque.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityLagunaTanque.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityLagunaTanque.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityLagunaTanque.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityLagunaTanque.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityLagunaTanque.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityLagunaTanque.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityLagunaTanque
					.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entityLagunaTanque.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityLagunaTanque.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityLagunaTanque.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityLagunaTanque.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityLagunaTanque.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityLagunaTanque.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityLagunaTanque.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityLagunaTanque.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityLagunaTanque.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityLagunaTanque.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityLagunaTanque.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityLagunaTanque.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityLagunaTanque
					.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityLagunaTanque.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityLagunaTanque.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityLagunaTanque.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityLagunaTanque.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityLagunaTanque.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			entityLagunaTanque.setCdeColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCdeColiformesFecalesEfluenteUfc100ml));
			entityLagunaTanque.setCdeDboEfluentemgl(FacesUtils.checkDouble(txtCdeDboEfluentemgl));
			entityLagunaTanque.setCdeDqoEfluenteMgl(FacesUtils.checkDouble(txtCdeDqoEfluenteMgl));
			entityLagunaTanque.setCdeHuevosDeHelmintosl(FacesUtils.checkDouble(txtCdeHuevosDeHelmintosl));
			entityLagunaTanque.setCdeSstEfluenteMgl(FacesUtils.checkDouble(txtCdeSstEfluenteMgl));
			entityLagunaTanque.setCkgColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml));
			entityLagunaTanque.setCkgDboEfluenteKgd(FacesUtils.checkDouble(txtCkgDboEfluenteKgd));
			entityLagunaTanque.setCkgDqoEfluenteKgd(FacesUtils.checkDouble(txtCkgDqoEfluenteKgd));
			entityLagunaTanque.setCkgHuevosDeHelmintosdia(FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia));
			entityLagunaTanque.setCkgSstEfluenteKgd(FacesUtils.checkDouble(txtCkgSstEfluenteKgd));
			entityLagunaTanque.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityLagunaTanque.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityLagunaTanque.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityLagunaTanque.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityLagunaTanque.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityLagunaTanque.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityLagunaTanque.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityLagunaTanque
					.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityLagunaTanque.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityLagunaTanque.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityLagunaTanque.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityLagunaTanque.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityLagunaTanque.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityLagunaTanque.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityLagunaTanque
					.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityLagunaTanque.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityLagunaTanque.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityLagunaTanque.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityLagunaTanque.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityLagunaTanque.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityLagunaTanque.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityLagunaTanque.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityLagunaTanque.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityLagunaTanque.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityLagunaTanque.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityLagunaTanque.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityLagunaTanque.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityLagunaTanque.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityLagunaTanque.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityLagunaTanque.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));

			entityLagunaTanque.setFmd(FacesUtils.checkDouble(txtFmd));
			entityLagunaTanque.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityLagunaTanque.setFmh(FacesUtils.checkDouble(txtFmh));
			entityLagunaTanque.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityLagunaTanque.setFmm(FacesUtils.checkDouble(txtFmm));
			entityLagunaTanque.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));

			entityLagunaTanque.setCompania(companiaId);
			entityLagunaTanque.setUsuarioDigitacion(usuarioId);

			entityLagunaTanque.setArVariable1(FacesUtils.checkDouble(txtArVariable1));
			entityLagunaTanque.setArVariable10(FacesUtils.checkDouble(txtArVariable10));
			entityLagunaTanque.setArVariable2(FacesUtils.checkDouble(txtArVariable2));
			entityLagunaTanque.setArVariable3(FacesUtils.checkDouble(txtArVariable3));
			entityLagunaTanque.setArVariable4(FacesUtils.checkDouble(txtArVariable4));
			entityLagunaTanque.setArVariable5(FacesUtils.checkDouble(txtArVariable5));
			entityLagunaTanque.setArVariable6(FacesUtils.checkDouble(txtArVariable6));
			entityLagunaTanque.setArVariable7(FacesUtils.checkDouble(txtArVariable7));
			entityLagunaTanque.setArVariable8(FacesUtils.checkDouble(txtArVariable8));
			entityLagunaTanque.setArVariable9(FacesUtils.checkDouble(txtArVariable9));
			entityLagunaTanque.setDeVariable1(FacesUtils.checkDouble(txtDeVariable1));
			entityLagunaTanque.setDeVariable10(FacesUtils.checkDouble(txtDeVariable10));
			entityLagunaTanque.setDeVariable2(FacesUtils.checkDouble(txtDeVariable2));
			entityLagunaTanque.setDeVariable3(FacesUtils.checkDouble(txtDeVariable3));
			entityLagunaTanque.setDeVariable4(FacesUtils.checkDouble(txtDeVariable4));
			entityLagunaTanque.setDeVariable5(FacesUtils.checkDouble(txtDeVariable5));
			entityLagunaTanque.setDeVariable6(FacesUtils.checkDouble(txtDeVariable6));
			entityLagunaTanque.setDeVariable7(FacesUtils.checkDouble(txtDeVariable7));
			entityLagunaTanque.setDeVariable8(FacesUtils.checkDouble(txtDeVariable8));
			entityLagunaTanque.setDeVariable9(FacesUtils.checkDouble(txtDeVariable9));

			entityLagunaTanque.setEstado("A");
			entityLagunaTanque.setFechaCreacion(date);

			// entityLagunaTanque.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			// entityLagunaTanque.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);

			entityLagunaTanque.setTipoTecnologia(tipoTecnologiaFinal);
			entityLagunaTanque.setTsrVariable1(FacesUtils.checkDouble(txtTsrVariable1));
			entityLagunaTanque.setTsrVariable2(FacesUtils.checkDouble(txtTsrVariable2));
			entityLagunaTanque.setTsrVariable3(FacesUtils.checkDouble(txtTsrVariable3));
			entityLagunaTanque.setTsrVariable4(FacesUtils.checkDouble(txtTsrVariable4));

			entityLagunaTanque.setVlteVariable1(FacesUtils.checkDouble(txtVlteVariable1));
			entityLagunaTanque.setVlteVariable2(FacesUtils.checkDouble(txtVlteVariable2));
			entityLagunaTanque.setVlteVariable3(FacesUtils.checkDouble(txtVlteVariable3));
			entityLagunaTanque.setZaeVariable1(FacesUtils.checkDouble(txtZaeVariable1));
			entityLagunaTanque.setZaldVariable1(FacesUtils.checkDouble(txtZaldVariable1));
			entityLagunaTanque.setZaldVariable2(FacesUtils.checkDouble(txtZaldVariable2));
			entityLagunaTanque.setZdVariable1(FacesUtils.checkDouble(txtZdVariable1));
			entityLagunaTanque.setZdVariable2(FacesUtils.checkDouble(txtZdVariable2));
			entityLagunaTanque.setZsVariable1(FacesUtils.checkDouble(txtZsVariable1));
			entityLagunaTanque.setZsVariable2(FacesUtils.checkDouble(txtZsVariable2));
			entityLagunaTanque.setSubtotalRecursos(FacesUtils.checkDouble(txtsubtotalRecursos));
			entityLagunaTanque.setSubtotalCostoOcv(FacesUtils.checkDouble(txtsubtotalCostoOcv));
			entityLagunaTanque
					.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			entityLagunaTanque.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos));
			entityLagunaTanque.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad));
			entityLagunaTanque
					.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad));
			entityLagunaTanque.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos));
			entityLagunaTanque.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio));
			entityLagunaTanque
					.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txttotalCostoOcvPrimerProyectado));

			businessDelegator2View.saveTecnologiaTratamientoAgua(entityLagunaTanque, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_laguna_alta() {
		try {
			TecnologiaTratamientoAgua entityLagunaTanque = new TecnologiaTratamientoAgua();

			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entityLagunaTanque.setAlternativastaid(alternativaStaIdFinal);

			entityLagunaTanque.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityLagunaTanque.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityLagunaTanque.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityLagunaTanque.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityLagunaTanque.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityLagunaTanque.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityLagunaTanque.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityLagunaTanque
					.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));

			entityLagunaTanque.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityLagunaTanque.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityLagunaTanque.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityLagunaTanque.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityLagunaTanque.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityLagunaTanque.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityLagunaTanque.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityLagunaTanque.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityLagunaTanque.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityLagunaTanque.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityLagunaTanque.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityLagunaTanque.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityLagunaTanque
					.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityLagunaTanque.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityLagunaTanque.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityLagunaTanque.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityLagunaTanque.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityLagunaTanque.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			entityLagunaTanque.setCdeColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCdeColiformesFecalesEfluenteUfc100ml));
			entityLagunaTanque.setCdeDboEfluentemgl(FacesUtils.checkDouble(txtCdeDboEfluentemgl));
			entityLagunaTanque.setCdeDqoEfluenteMgl(FacesUtils.checkDouble(txtCdeDqoEfluenteMgl));
			entityLagunaTanque.setCdeHuevosDeHelmintosl(FacesUtils.checkDouble(txtCdeHuevosDeHelmintosl));
			entityLagunaTanque.setCdeSstEfluenteMgl(FacesUtils.checkDouble(txtCdeSstEfluenteMgl));
			entityLagunaTanque.setCkgColiformesFecalesEfluenteUfc100ml(
					FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml));
			entityLagunaTanque.setCkgDboEfluenteKgd(FacesUtils.checkDouble(txtCkgDboEfluenteKgd));
			entityLagunaTanque.setCkgDqoEfluenteKgd(FacesUtils.checkDouble(txtCkgDqoEfluenteKgd));
			entityLagunaTanque.setCkgHuevosDeHelmintosdia(FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia));
			entityLagunaTanque.setCkgSstEfluenteKgd(FacesUtils.checkDouble(txtCkgSstEfluenteKgd));

			entityLagunaTanque.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityLagunaTanque.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityLagunaTanque.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityLagunaTanque.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityLagunaTanque.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityLagunaTanque.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityLagunaTanque.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityLagunaTanque.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityLagunaTanque
					.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityLagunaTanque.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityLagunaTanque.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityLagunaTanque.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityLagunaTanque.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityLagunaTanque.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityLagunaTanque.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityLagunaTanque.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityLagunaTanque
					.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityLagunaTanque.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityLagunaTanque.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityLagunaTanque.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityLagunaTanque.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityLagunaTanque.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityLagunaTanque.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityLagunaTanque.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityLagunaTanque.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityLagunaTanque.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityLagunaTanque.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityLagunaTanque.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityLagunaTanque.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityLagunaTanque.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityLagunaTanque.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityLagunaTanque.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));

			entityLagunaTanque.setDzmAlturam(FacesUtils.checkDouble(txtDzmAlturam));
			entityLagunaTanque.setDzmAnchom(FacesUtils.checkDouble(txtDzmAnchom));
			entityLagunaTanque.setDzmAreaM2(FacesUtils.checkDouble(txtDzmAreaM2));
			entityLagunaTanque.setDzmCargaOrganicaKgDbom3(FacesUtils.checkDouble(txtDzmCargaOrganicaKgDbom3));
			entityLagunaTanque.setDzmDiametrobm(FacesUtils.checkDouble(txtDzmDiametrobm));
			entityLagunaTanque.setDzmLargom(FacesUtils.checkDouble(txtDzmLargom));
			entityLagunaTanque.setDzmRelacionlb(FacesUtils.checkDouble(txtDzmRelacionlb));
			entityLagunaTanque.setDzmTiempoDeRetencionTotalenLaathoras(
					FacesUtils.checkDouble(txtDzmTiempoDeRetencionTotalenLaathoras));
			entityLagunaTanque.setDzmTiempoRetencionh(FacesUtils.checkDouble(txtDzmTiempoRetencionh));
			entityLagunaTanque.setDzmVelocidadmh(FacesUtils.checkDouble(txtDzmVelocidadmh));
			entityLagunaTanque.setDzmVolumenm3(FacesUtils.checkDouble(txtDzmVolumenm3));
			entityLagunaTanque.setDzsAnchoSuperiorm(FacesUtils.checkDouble(txtDzsAnchoSuperiorm));
			entityLagunaTanque.setDzsLargoTotalAsumidom(FacesUtils.checkDouble(txtDzsLargoTotalAsumidom));
			entityLagunaTanque
					.setDzsLargoTotalConAnchoCalculadom3(FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3));
			entityLagunaTanque.setDzsProfundidadZonaDeSedimentacionm(
					FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm));
			entityLagunaTanque.setDzsRelacionlbArriba(FacesUtils.checkDouble(txtDzsRelacionlbArriba));
			entityLagunaTanque.setDzsTalud(FacesUtils.checkDouble(txtDzsTalud));
			entityLagunaTanque.setDzsTiempoDeRetencionhoras(FacesUtils.checkDouble(txtDzsTiempoDeRetencionhoras));
			entityLagunaTanque.setDzsVolumenRequeridom3(FacesUtils.checkDouble(txtDzsVolumenRequeridom3));
			entityLagunaTanque.setDzsVolumenTotalCalculadom3(FacesUtils.checkDouble(txtDzsVolumenTotalCalculadom3));
			entityLagunaTanque.setDzsVolumenTotalConAnchoCalculadom3(
					FacesUtils.checkDouble(txtDzsVolumenTotalConAnchoCalculadom3));

			entityLagunaTanque.setFmd(FacesUtils.checkDouble(txtFmd));
			entityLagunaTanque.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityLagunaTanque.setFmh(FacesUtils.checkDouble(txtFmh));
			entityLagunaTanque.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityLagunaTanque.setFmm(FacesUtils.checkDouble(txtFmm));
			entityLagunaTanque.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entityLagunaTanque.setRmKt(FacesUtils.checkDouble(txtRmKt));
			entityLagunaTanque
					.setRmRemocionColiformesFecalesporcen(FacesUtils.checkDouble(txtRmRemocionColiformesFecalesporcen));
			entityLagunaTanque.setRmRemocionCqoporcen(FacesUtils.checkDouble(txtRmRemocionCqoporcen));
			entityLagunaTanque.setRmRemocionDboporcen(FacesUtils.checkDouble(txtRmRemocionDboporcen));
			entityLagunaTanque.setRmRemocionHuevosh(FacesUtils.checkDouble(txtRmRemocionHuevosh));
			entityLagunaTanque.setRmRemocionSst(FacesUtils.checkDouble(txtRmRemocionSst));

			entityLagunaTanque.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entityLagunaTanque.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entityLagunaTanque.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entityLagunaTanque.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entityLagunaTanque.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entityLagunaTanque.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entityLagunaTanque.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));

			entityLagunaTanque.setCompania(companiaId);
			entityLagunaTanque.setUsuarioDigitacion(usuarioId);

			entityLagunaTanque.setEstado("A");

			entityLagunaTanque.setFechaCreacion(date);
			entityLagunaTanque.setTipoTecnologia(tipoTecnologiaFinal);

			// entityLagunaTanque.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			// entityLagunaTanque.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);

			entityLagunaTanque.setSubtotalRecursos(FacesUtils.checkDouble(txtsubtotalRecursos));
			entityLagunaTanque.setSubtotalCostoOcv(FacesUtils.checkDouble(txtsubtotalCostoOcv));
			entityLagunaTanque
					.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			entityLagunaTanque.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos));
			entityLagunaTanque.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad));
			entityLagunaTanque
					.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad));
			entityLagunaTanque.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos));
			entityLagunaTanque.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio));
			entityLagunaTanque
					.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txttotalCostoOcvPrimerProyectado));
			entityLagunaTanque.setSubtotalOM(FacesUtils.checkDouble(txtsubtotalOM));
			businessDelegator2View.saveTecnologiaTratamientoAgua(entityLagunaTanque, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_sedimentador_primario() {
		try {
			TecnologiaTratamientoAguaSediprima entitySedimentadorPri = new TecnologiaTratamientoAguaSediprima();

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entitySedimentadorPri.setCompania(companiaId);
			entitySedimentadorPri.setUsuarioDigitacion(usuarioId);
			entitySedimentadorPri.setEstado("A");
			entitySedimentadorPri.setFechaCreacion(date);

			entitySedimentadorPri.setAlternativastaid(alternativaStaIdFinal);
			entitySedimentadorPri.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entitySedimentadorPri.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entitySedimentadorPri.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entitySedimentadorPri.setFmd(FacesUtils.checkDouble(txtFmd));
			entitySedimentadorPri.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entitySedimentadorPri.setFmh(FacesUtils.checkDouble(txtFmh));
			entitySedimentadorPri.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entitySedimentadorPri.setFmm(FacesUtils.checkDouble(txtFmm));
			entitySedimentadorPri.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));

			entitySedimentadorPri.setApccsediColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApccsediColiformesFecalesPercapitaUfchabdia));
			entitySedimentadorPri
					.setApccsediDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDbo5PercapitaKghabdia));
			entitySedimentadorPri
					.setApccsediDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediDqoPercapitaKghabdia));
			entitySedimentadorPri
					.setApccsediEColiPercapitaUfchabdia(FacesUtils.checkDouble(txtApccsediEColiPercapitaUfchabdia));
			entitySedimentadorPri.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
					FacesUtils.checkDouble(txtApccsediHuevosDeHelmintosPercapitaHuevoshabdia));
			entitySedimentadorPri.setApccsediNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApccsediNitrogenoTotalPercapitaKghabdia));
			entitySedimentadorPri
					.setApccsediSstPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSstPercapitaKghabdia));
			entitySedimentadorPri
					.setApccsediSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApccsediSulfatosPercapitaKghabdia));
			entitySedimentadorPri.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entitySedimentadorPri.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entitySedimentadorPri.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entitySedimentadorPri
					.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entitySedimentadorPri.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entitySedimentadorPri.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entitySedimentadorPri.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entitySedimentadorPri
					.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entitySedimentadorPri.setCalsediAlturaUtil(FacesUtils.checkDouble(txtCalsediAlturaUtil));
			entitySedimentadorPri.setCalsediAreaUnidad(FacesUtils.checkDouble(txtCalsediAreaUnidad));
			entitySedimentadorPri.setCalsediCaudalPorUnidad(FacesUtils.checkDouble(txtCalsediCaudalPorUnidad));
			entitySedimentadorPri.setCalsediRemdbo5(FacesUtils.checkDouble(txtCalsediRemdbo5));
			entitySedimentadorPri.setCalsediRemdqo(FacesUtils.checkDouble(txtCalsediRemdqo));
			entitySedimentadorPri
					.setCalsediRemocionColiformesFecales(FacesUtils.checkDouble(txtCalsediRemocionColiformesFecales));
			entitySedimentadorPri.setCalsediRemocionEcoli(FacesUtils.checkDouble(txtCalsediRemocionEcoli));
			entitySedimentadorPri
					.setCalsediRemocionHuevosDeHelmintos(FacesUtils.checkDouble(txtCalsediRemocionHuevosDeHelmintos));
			entitySedimentadorPri
					.setCalsediRemocionNitrogenoTotal(FacesUtils.checkDouble(txtCalsediRemocionNitrogenoTotal));
			entitySedimentadorPri.setCalsediRemsst(FacesUtils.checkDouble(txtCalsediRemsst));
			entitySedimentadorPri.setCalsediRemsulfatos(FacesUtils.checkDouble(txtCalsediRemsulfatos));
			entitySedimentadorPri.setCalsediSeccion(FacesUtils.checkString(txtCalsediSeccion));
			entitySedimentadorPri.setCalsediTiempoDeRetencion(FacesUtils.checkDouble(txtCalsediTiempoDeRetencion));
			entitySedimentadorPri.setCalsediVolumen(FacesUtils.checkDouble(txtCalsediVolumen));
			entitySedimentadorPri.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entitySedimentadorPri.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entitySedimentadorPri.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entitySedimentadorPri
					.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entitySedimentadorPri
					.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entitySedimentadorPri.setCcdsediDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entitySedimentadorPri.setCcdsediDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entitySedimentadorPri.setCcdsediSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			// entitySedimentadorPri.setCcdsediTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtCcdsediTaTemperaturaAmbienteOc));
			// entitySedimentadorPri.setCcdsediTiTemperaturaAfluenteOc(FacesUtils.checkDouble(txtCcdsediTiTemperaturaAfluenteOc));
			entitySedimentadorPri
					.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entitySedimentadorPri.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entitySedimentadorPri.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entitySedimentadorPri.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entitySedimentadorPri
					.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entitySedimentadorPri.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entitySedimentadorPri.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entitySedimentadorPri.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entitySedimentadorPri.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entitySedimentadorPri.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			entitySedimentadorPri
					.setCdasediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtCdasediColiformesFecalesUfc100Ml));
			entitySedimentadorPri.setCdasediDboMgl(FacesUtils.checkDouble(txtCdasediDboMgl));
			entitySedimentadorPri.setCdasediDqoMgl(FacesUtils.checkDouble(txtCdasediDqoMgl));
			entitySedimentadorPri.setCdasediEColiUfc100Ml(FacesUtils.checkDouble(txtCdasediEColiUfc100Ml));
			entitySedimentadorPri.setCdasediHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtCdasediHuevosDeHelmintosHuevosLitro));
			entitySedimentadorPri.setCdasediNitrogenoTotalMgl(FacesUtils.checkDouble(txtCdasediNitrogenoTotalMgl));
			entitySedimentadorPri.setCdasediSstMgl(FacesUtils.checkDouble(txtCdasediSstMgl));
			entitySedimentadorPri.setCdasediSulfatosMgl(FacesUtils.checkDouble(txtCdasediSulfatosMgl));
			entitySedimentadorPri.setCdasediTemperaturaGradosC(FacesUtils.checkDouble(txtCdasediTemperaturaGradosC));
			entitySedimentadorPri.setCheqsediCargaAplicadaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaAplicadaParaCaudalMaximo));
			entitySedimentadorPri.setCheqsediCargaSobreVertederosParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediCargaSobreVertederosParaCaudalMaximo));
			entitySedimentadorPri.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
					FacesUtils.checkString(txtCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo));
			// entitySedimentadorPri.setCompania(FacesUtils.checkLong(txtCompania));
			entitySedimentadorPri.setCrisediAlturaM(FacesUtils.checkDouble(txtCrisediAlturaM));
			entitySedimentadorPri.setCrisediCargaSobreElVertederoM3mDia(
					FacesUtils.checkDouble(txtCrisediCargaSobreElVertederoM3mDia));
			entitySedimentadorPri.setCrisediCargaSuperficialAplicadaM3m2d(
					FacesUtils.checkDouble(txtCrisediCargaSuperficialAplicadaM3m2d));
			entitySedimentadorPri.setCrisediNumeroDeUnidades(FacesUtils.checkDouble(txtCrisediNumeroDeUnidades));
			entitySedimentadorPri.setCrisediTiempoDeRetencionMinimoHoras(
					FacesUtils.checkDouble(txtCrisediTiempoDeRetencionMinimoHoras));
			entitySedimentadorPri.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entitySedimentadorPri.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entitySedimentadorPri.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entitySedimentadorPri.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entitySedimentadorPri.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entitySedimentadorPri.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entitySedimentadorPri.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entitySedimentadorPri.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entitySedimentadorPri.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entitySedimentadorPri.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entitySedimentadorPri
					.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entitySedimentadorPri.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entitySedimentadorPri
					.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entitySedimentadorPri.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entitySedimentadorPri.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entitySedimentadorPri.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entitySedimentadorPri.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entitySedimentadorPri.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entitySedimentadorPri.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entitySedimentadorPri.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entitySedimentadorPri
					.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entitySedimentadorPri.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entitySedimentadorPri.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entitySedimentadorPri.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entitySedimentadorPri.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entitySedimentadorPri.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entitySedimentadorPri.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entitySedimentadorPri.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entitySedimentadorPri.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entitySedimentadorPri.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entitySedimentadorPri.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entitySedimentadorPri.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entitySedimentadorPri.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entitySedimentadorPri.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entitySedimentadorPri.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entitySedimentadorPri.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			entitySedimentadorPri.setDscsediAlturaDeExcavacionM(FacesUtils.checkDouble(txtDscsediAlturaDeExcavacionM));
			entitySedimentadorPri.setDscsediAlturaTotalM(FacesUtils.checkDouble(txtDscsediAlturaTotalM));
			entitySedimentadorPri.setDscsediAlturaUtil(FacesUtils.checkDouble(txtDscsediAlturaUtil));
			entitySedimentadorPri.setDscsediDiametroM(FacesUtils.checkDouble(txtDscsediDiametroM));
			entitySedimentadorPri.setDscsediEspesorDeMurosM(FacesUtils.checkDouble(txtDscsediEspesorDeMurosM));
			entitySedimentadorPri.setDscsediEspesorLosaM(FacesUtils.checkDouble(txtDscsediEspesorLosaM));
			entitySedimentadorPri.setDscsediL1M(FacesUtils.checkDouble(txtDscsediL1M));
			// entitySedimentadorPri.setEstado(FacesUtils.checkString(txtEstado));
			// entitySedimentadorPri.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entitySedimentadorPri.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entitySedimentadorPri
					.setRemosediColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtRemosediColiformesFecalesUfc100Ml));
			entitySedimentadorPri.setRemosediDbo5EfluenteMgl(FacesUtils.checkDouble(txtRemosediDbo5EfluenteMgl));
			entitySedimentadorPri.setRemosediDqoEfluenteMgl(FacesUtils.checkDouble(txtRemosediDqoEfluenteMgl));
			entitySedimentadorPri.setRemosediEColiUfc100Ml(FacesUtils.checkDouble(txtRemosediEColiUfc100Ml));
			entitySedimentadorPri
					.setRemosediHuevosDeHelmintosHuevosl(FacesUtils.checkDouble(txtRemosediHuevosDeHelmintosHuevosl));
			entitySedimentadorPri.setRemosediNitrogenoTotalMgl(FacesUtils.checkDouble(txtRemosediNitrogenoTotalMgl));
			entitySedimentadorPri.setRemosediSstEfluenteMgl(FacesUtils.checkDouble(txtRemosediSstEfluenteMgl));
			entitySedimentadorPri
					.setRemosediSulfatosEfluenteMgl(FacesUtils.checkDouble(txtRemosediSulfatosEfluenteMgl));
			// entitySedimentadorPri.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			// entitySedimentadorPri.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			// entitySedimentadorPri.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			// entitySedimentadorPri.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			// entitySedimentadorPri.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			// entitySedimentadorPri.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			// entitySedimentadorPri.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			// entitySedimentadorPri.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			entitySedimentadorPri.setTipoTecnologia(tipoTecnologiaFinal);
			// entitySedimentadorPri.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			// entitySedimentadorPri.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			// entitySedimentadorPri.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));

			businessDelegator2View.saveTecnologiaTratamientoAguaSediprima(entitySedimentadorPri, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();

		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_facultiva_yblafes() {
		try {

			TecnologiaTratamientoAguaFacultiva entityFacultativs = new TecnologiaTratamientoAguaFacultiva();
			String tipoDeTecnologias = FacesUtils.checkString(tipoTecnologia2);
			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entityFacultativs.setCompania(companiaId);
			entityFacultativs.setUsuarioDigitacion(usuarioId);
			entityFacultativs.setEstado("A");
			entityFacultativs.setFechaCreacion(date);

			entityFacultativs.setAlternativastaid(alternativaStaIdFinal);

			entityFacultativs.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityFacultativs.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityFacultativs.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityFacultativs.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityFacultativs.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityFacultativs.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityFacultativs.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityFacultativs
					.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entityFacultativs.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityFacultativs.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityFacultativs.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityFacultativs.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityFacultativs.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityFacultativs.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityFacultativs.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityFacultativs.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityFacultativs.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityFacultativs.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityFacultativs.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityFacultativs.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityFacultativs
					.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityFacultativs.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityFacultativs.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityFacultativs.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityFacultativs.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityFacultativs.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			// entityFacultativs.setCompania(FacesUtils.checkLong(txtCompania));
			entityFacultativs.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityFacultativs.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityFacultativs.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityFacultativs.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityFacultativs.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityFacultativs.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityFacultativs.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityFacultativs.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityFacultativs.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityFacultativs.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityFacultativs
					.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityFacultativs.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityFacultativs.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityFacultativs.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityFacultativs.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityFacultativs.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityFacultativs.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityFacultativs.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityFacultativs.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityFacultativs.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityFacultativs
					.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityFacultativs.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityFacultativs.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityFacultativs.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityFacultativs.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityFacultativs.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityFacultativs.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityFacultativs.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityFacultativs.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityFacultativs.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityFacultativs.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityFacultativs.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityFacultativs.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityFacultativs.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityFacultativs.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityFacultativs.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			// entityFacultativs.setEstado(FacesUtils.checkString(txtEstado));
			entityFacultativs.setFacultivaAComp1(FacesUtils.checkDouble(txtFacultivaAComp1));
			entityFacultativs
					.setFacultivaAreaRequeridaHectareas(FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas));
			entityFacultativs.setFacultivaAsCoronaM2(FacesUtils.checkDouble(txtFacultivaAsCoronaM2));
			entityFacultativs.setFacultivaAsLYB(FacesUtils.checkDouble(txtFacultivaAsLYB));
			entityFacultativs.setFacultivaAsUtilM2(FacesUtils.checkDouble(txtFacultivaAsUtilM2));
			entityFacultativs.setFacultivaBArribaUtilAsumido(FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido));
			entityFacultativs.setFacultivaBEnElFondo(FacesUtils.checkDouble(txtFacultivaBEnElFondo));
			entityFacultativs.setFacultivaBL(FacesUtils.checkDouble(txtFacultivaBL));
			entityFacultativs.setFacultivaBUtilM(FacesUtils.checkDouble(txtFacultivaBUtilM));
			entityFacultativs.setFacultivaBordeLibre(FacesUtils.checkDouble(txtFacultivaBordeLibre));
			entityFacultativs
					.setFacultivaCargaOrganicaAAplicarDbo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDbo));
			entityFacultativs
					.setFacultivaCargaOrganicaAAplicarDqo(FacesUtils.checkDouble(txtFacultivaCargaOrganicaAAplicarDqo));
			entityFacultativs.setFacultivaCargaOrganicaSuperficialDbohadia(
					FacesUtils.checkDouble(txtFacultivaCargaOrganicaSuperficialDbohadia));
			entityFacultativs.setFacultivaChequeoTrh(FacesUtils.checkDouble(txtFacultivaChequeoTrh));
			entityFacultativs.setFacultivaChequeoTrhCumple(FacesUtils.checkString(txtFacultivaChequeoTrhCumple));
			entityFacultativs.setFacultivaColiformesFecalesUfc100Ml(
					FacesUtils.checkDouble(txtFacultivaColiformesFecalesUfc100Ml));
			entityFacultativs
					.setFacultivaConcretosIncRefuerzo(FacesUtils.checkDouble(txtFacultivaConcretosIncRefuerzo));
			entityFacultativs.setFacultivaDboEfluente(FacesUtils.checkDouble(txtFacultivaDboEfluente));
			entityFacultativs.setFacultivaDboFiltrada(FacesUtils.checkDouble(txtFacultivaDboFiltrada));
			entityFacultativs.setFacultivaDboMgl(FacesUtils.checkDouble(txtFacultivaDboMgl));
			entityFacultativs.setFacultivaDqoMgl(FacesUtils.checkDouble(txtFacultivaDqoMgl));
			entityFacultativs.setFacultivaEColiUfc100Ml(FacesUtils.checkDouble(txtFacultivaEColiUfc100Ml));
			entityFacultativs.setFacultivaEficiencia(FacesUtils.checkDouble(txtFacultivaEficiencia));
			entityFacultativs
					.setFacultivaEquipoElectromecanico(FacesUtils.checkDouble(txtFacultivaEquipoElectromecanico));
			entityFacultativs.setFacultivaExcavaciones(FacesUtils.checkDouble(txtFacultivaExcavaciones));
			entityFacultativs.setFacultivaH(FacesUtils.checkDouble(txtFacultivaH));
			entityFacultativs.setFacultivaHUtilM(FacesUtils.checkDouble(txtFacultivaHUtilM));
			entityFacultativs.setFacultivaHuevosDeHelmintosHuevoslitro(
					FacesUtils.checkDouble(txtFacultivaHuevosDeHelmintosHuevoslitro));
			entityFacultativs
					.setFacultivaImpermeabilizaciones(FacesUtils.checkDouble(txtFacultivaImpermeabilizaciones));
			entityFacultativs.setFacultivaK1(FacesUtils.checkDouble(txtFacultivaK1));
			entityFacultativs.setFacultivaKt(FacesUtils.checkDouble(txtFacultivaKt));
			entityFacultativs.setFacultivaLArribaUtil(FacesUtils.checkDouble(txtFacultivaLArribaUtil));
			entityFacultativs.setFacultivaLComp1(FacesUtils.checkDouble(txtFacultivaLComp1));
			entityFacultativs.setFacultivaLEnElFondo(FacesUtils.checkDouble(txtFacultivaLEnElFondo));
			entityFacultativs.setFacultivaLUtilM(FacesUtils.checkDouble(txtFacultivaLUtilM));
			entityFacultativs.setFacultivaManejoDeGases(FacesUtils.checkDouble(txtFacultivaManejoDeGases));
			entityFacultativs.setFacultivaManejoDeLodos(FacesUtils.checkDouble(txtFacultivaManejoDeLodos));
			entityFacultativs.setFacultivaNitrogenoTotalMgl(FacesUtils.checkDouble(txtFacultivaNitrogenoTotalMgl));
			entityFacultativs.setFacultivaNuevoTrh(FacesUtils.checkDouble(txtFacultivaNuevoTrh));
			entityFacultativs.setFacultivaNumeroDeUnidades(FacesUtils.checkDouble(txtFacultivaNumeroDeUnidades));
			entityFacultativs.setFacultivaPorcenRemCf(FacesUtils.checkDouble(txtFacultivaPorcenRemCf));
			entityFacultativs.setFacultivaPorcenRemDbo5(FacesUtils.checkDouble(txtFacultivaPorcenRemDbo5));
			entityFacultativs.setFacultivaPorcenRemHh(FacesUtils.checkDouble(txtFacultivaPorcenRemHh));
			entityFacultativs.setFacultivaQLs(FacesUtils.checkDouble(txtFacultivaQLs));
			entityFacultativs.setFacultivaS(FacesUtils.checkDouble(txtFacultivaS));
			entityFacultativs.setFacultivaSstMgl(FacesUtils.checkDouble(txtFacultivaSstMgl));
			entityFacultativs.setFacultivaSulfatosMgl(FacesUtils.checkDouble(txtFacultivaSulfatosMgl));
			entityFacultativs.setFacultivaTalud(FacesUtils.checkDouble(txtFacultivaTalud));
			entityFacultativs.setFacultivaTemperaturaC(FacesUtils.checkDouble(txtFacultivaTemperaturaC));
			entityFacultativs.setFacultivaTrh(FacesUtils.checkDouble(txtFacultivaTrh));
			entityFacultativs.setFacultivaTrhQf1(FacesUtils.checkDouble(txtFacultivaTrhQf1));
			entityFacultativs.setFacultivaTrhQf2(FacesUtils.checkDouble(txtFacultivaTrhQf2));
			entityFacultativs.setFacultivaTrhQf3(FacesUtils.checkDouble(txtFacultivaTrhQf3));
			entityFacultativs.setFacultivaTuberias(FacesUtils.checkDouble(txtFacultivaTuberias));
			entityFacultativs.setFacultivaVolComp1(FacesUtils.checkDouble(txtFacultivaVolComp1));
			entityFacultativs.setFacultivaVolComp2(FacesUtils.checkDouble(txtFacultivaVolComp2));
			entityFacultativs.setFacultivaVolComp3(FacesUtils.checkDouble(txtFacultivaVolComp3));
			entityFacultativs.setFacultivaVolumenRequerido(FacesUtils.checkString(txtFacultivaVolumenRequerido));
			entityFacultativs.setFacultivaVolumenUtil(FacesUtils.checkDouble(txtFacultivaVolumenUtil));
			entityFacultativs.setFacultivaVolumenUtil2(FacesUtils.checkDouble(txtFacultivaVolumenUtil2));
			// entityFacultativs.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entityFacultativs.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entityFacultativs.setFmd(FacesUtils.checkDouble(txtFmd));
			entityFacultativs.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityFacultativs.setFmh(FacesUtils.checkDouble(txtFmh));
			entityFacultativs.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityFacultativs.setFmm(FacesUtils.checkDouble(txtFmm));
			entityFacultativs.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			// entityFacultativs.setPorcenAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			// entityFacultativs.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			// entityFacultativs.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			// entityFacultativs.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			// entityFacultativs.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			// entityFacultativs.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			// entityFacultativs.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			// entityFacultativs.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			// entityFacultativs.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			// entityFacultativs.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			// entityFacultativs.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			// entityFacultativs.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			entityFacultativs.setTipoTecnologia(tipoDeTecnologias);
			// entityFacultativs.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			// entityFacultativs.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			// entityFacultativs.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			businessDelegator2View.saveTecnologiaTratamientoAguaFacultiva(entityFacultativs, dataDetalle2);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_uasb_circular() {
		try {
			TecnologiaTratamientoAguaUasbcircu entityUasb = new TecnologiaTratamientoAguaUasbcircu();

			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(tecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entityUasb.setAlternativastaid(alternativaStaIdFinal);
			entityUasb.setTipoTecnologia(tipoTecnologiaFinal);
			entityUasb.setCompania(companiaId);
			entityUasb.setUsuarioDigitacion(usuarioId);
			entityUasb.setEstado("A");
			entityUasb.setFechaCreacion(date);

			entityUasb.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityUasb.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityUasb.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityUasb.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityUasb.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityUasb.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityUasb.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityUasb.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entityUasb.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityUasb.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityUasb.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityUasb.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityUasb.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityUasb.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityUasb.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityUasb.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityUasb.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityUasb.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityUasb.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityUasb.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityUasb.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityUasb.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityUasb.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityUasb.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityUasb.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityUasb.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			// entityUasb.setCompania(FacesUtils.checkLong(txtCompania));
			entityUasb.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityUasb.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityUasb.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityUasb.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityUasb.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityUasb.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityUasb.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityUasb.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityUasb.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityUasb.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityUasb.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityUasb.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityUasb.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityUasb.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityUasb.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityUasb.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityUasb.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityUasb.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityUasb.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityUasb.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityUasb.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityUasb.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityUasb.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityUasb.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityUasb.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityUasb.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityUasb.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityUasb.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityUasb.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityUasb.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityUasb.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityUasb.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityUasb.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityUasb.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityUasb.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityUasb.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			// entityUasb.setEstado(FacesUtils.checkString(txtEstado));
			// entityUasb.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entityUasb.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entityUasb.setFmd(FacesUtils.checkDouble(txtFmd));
			entityUasb.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityUasb.setFmh(FacesUtils.checkDouble(txtFmh));
			entityUasb.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityUasb.setFmm(FacesUtils.checkDouble(txtFmm));
			entityUasb.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			// entityUasb.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			// entityUasb.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			// entityUasb.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			// entityUasb.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			// entityUasb.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			// entityUasb.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			// entityUasb.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			// entityUasb.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			// entityUasb.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			// entityUasb.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			// entityUasb.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			// entityUasb.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);

			// entityUasb.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			// entityUasb.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			entityUasb.setUasbDboEfluenteMgL(FacesUtils.checkDouble(txtUasbDboEfluenteMgL));
			entityUasb.setUasbDqoEfluenteMgL(FacesUtils.checkDouble(txtUasbDqoEfluenteMgL));
			entityUasb.setUasbRemocionDboporcen(FacesUtils.checkDouble(txtUasbRemocionDboporcen));
			entityUasb.setUasbRemocionDqoporcen(FacesUtils.checkDouble(txtUasbRemocionDqoporcen));
			entityUasb.setUasbSstEfluenteMgL(FacesUtils.checkDouble(txtUasbSstEfluenteMgL));
			entityUasb.setUasbapccColiformesFecalesPercapita(
					FacesUtils.checkDouble(txtUasbapccColiformesFecalesPercapita));
			entityUasb.setUasbapccDbo5PercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDbo5PercapitaKgHab));
			entityUasb.setUasbapccDqoPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDqoPercapitaKgHab));
			entityUasb.setUasbapccEColiPercapitaUfcHab(FacesUtils.checkDouble(txtUasbapccEColiPercapitaUfcHab));
			entityUasb.setUasbapccHuevosDeHelmintosPercapita(
					FacesUtils.checkDouble(txtUasbapccHuevosDeHelmintosPercapita));
			entityUasb
					.setUasbapccNitrogenoTotalPercapitaKg(FacesUtils.checkDouble(txtUasbapccNitrogenoTotalPercapitaKg));
			entityUasb.setUasbapccSstPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSstPercapitaKgHab));
			entityUasb.setUasbapccSulfatosPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSulfatosPercapitaKgHab));
			entityUasb.setUasbccdDbo5AfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDbo5AfluenteKgDia));
			entityUasb.setUasbccdDqoAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDqoAfluenteKgDia));
			entityUasb.setUasbccdSstAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdSstAfluenteKgDia));
			entityUasb.setUasbccdTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtUasbccdTaTemperaturaAmbienteOc));
			entityUasb.setUasbccdTitemperaturaAfluenteOc(FacesUtils.checkDouble(txtUasbccdTitemperaturaAfluenteOc));
			entityUasb.setUasbcdaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtUasbcdaColiformesFecalesUfc100Ml));
			entityUasb.setUasbcdaDboMgl(FacesUtils.checkDouble(txtUasbcdaDboMgl));
			entityUasb.setUasbcdaDqoMgl(FacesUtils.checkDouble(txtUasbcdaDqoMgl));
			entityUasb.setUasbcdaEColiUfc100Ml(FacesUtils.checkDouble(txtUasbcdaEColiUfc100Ml));
			entityUasb.setUasbcdaHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtUasbcdaHuevosDeHelmintosHuevosLitro));
			entityUasb.setUasbcdaNitogenoTotalMgl(FacesUtils.checkDouble(txtUasbcdaNitogenoTotalMgl));
			entityUasb.setUasbcdaSstMgl(FacesUtils.checkDouble(txtUasbcdaSstMgl));
			entityUasb.setUasbcdaSulfatosMgl(FacesUtils.checkDouble(txtUasbcdaSulfatosMgl));
			entityUasb.setUasbcirAlturaDeExcavacionM(FacesUtils.checkDouble(txtUasbcirAlturaDeExcavacionM));
			entityUasb.setUasbcirAlturaTotalM(FacesUtils.checkDouble(txtUasbcirAlturaTotalM));
			entityUasb.setUasbcirAlturaUtilM(FacesUtils.checkDouble(txtUasbcirAlturaUtilM));
			entityUasb.setUasbcirDiametroInteriorM(FacesUtils.checkDouble(txtUasbcirDiametroInteriorM));
			entityUasb.setUasbcirEspesorDeLosaM(FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM));
			entityUasb.setUasbcirEspesorDeMurosM(FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM));
			entityUasb.setUasbcirL1M(FacesUtils.checkDouble(txtUasbcirL1M));
			entityUasb.setUasbdatosCaudalDeCadaReactorLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs));
			entityUasb.setUasbdatosCaudalDeDisenioLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeDisenioLs));
			entityUasb.setUasbdatosCaudalMaximoLs(FacesUtils.checkDouble(txtUasbdatosCaudalMaximoLs));
			entityUasb.setUasbdatosCaudalMedioLs(FacesUtils.checkDouble(txtUasbdatosCaudalMedioLs));
			entityUasb.setUasbdatosDboMgL(FacesUtils.checkDouble(txtUasbdatosDboMgL));
			entityUasb.setUasbdatosDqoMgL(FacesUtils.checkDouble(txtUasbdatosDqoMgL));
			entityUasb.setUasbdatosNumeroDeUnidades(FacesUtils.checkDouble(txtUasbdatosNumeroDeUnidades));
			entityUasb.setUasbdatosSstMgL(FacesUtils.checkDouble(txtUasbdatosSstMgL));
			entityUasb.setUasbdimenAlturaM(FacesUtils.checkDouble(txtUasbdimenAlturaM));
			entityUasb.setUasbdimenAnchoM(FacesUtils.checkDouble(txtUasbdimenAnchoM));
			entityUasb.setUasbdimenAreaM2(FacesUtils.checkDouble(txtUasbdimenAreaM2));
			entityUasb.setUasbdimenCargaOrganicaKgdqo(FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo));
			entityUasb.setUasbdimenDiametroM(FacesUtils.checkDouble(txtUasbdimenDiametroM));
			entityUasb.setUasbdimenLargoM(FacesUtils.checkDouble(txtUasbdimenLargoM));
			entityUasb.setUasbdimenRelacionLb(FacesUtils.checkDouble(txtUasbdimenRelacionLb));
			entityUasb.setUasbdimenTiempoRetencionH(FacesUtils.checkDouble(txtUasbdimenTiempoRetencionH));
			entityUasb.setUasbdimenVelocidadMh(FacesUtils.checkDouble(txtUasbdimenVelocidadMh));
			entityUasb.setUasbdimenVolumenM3(FacesUtils.checkDouble(txtUasbdimenVolumenM3));
			entityUasb.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entityUasb.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entityUasb.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entityUasb.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entityUasb.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entityUasb.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entityUasb.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			// entityUasb.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));

			businessDelegator2View.saveTecnologiaTratamientoAguaUasbcircu(entityUasb, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modify_uasb_circular(Long idRegistro) {
		try {
			TecnologiaTratamientoAguaUasbcircu entityUasb = null;
			entityUasb = businessDelegator2View.getTecnologiaTratamientoAguaUasbcircu(idRegistro);

			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(tecnologiaTratamientoAguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entityUasb.setAlternativastaid(alternativaStaIdFinal);
			entityUasb.setTipoTecnologia(tipoTecnologiaFinal);
			entityUasb.setCompania(companiaId);
			entityUasb.setUsuarioDigitacion(usuarioId);
			entityUasb.setEstado("A");
			entityUasb.setFechaCreacion(date);

			entityUasb.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityUasb.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityUasb.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityUasb.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityUasb.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityUasb.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityUasb.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityUasb.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entityUasb.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityUasb.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityUasb.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityUasb.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityUasb.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityUasb.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityUasb.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityUasb.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityUasb.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityUasb.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityUasb.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityUasb.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityUasb.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityUasb.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityUasb.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityUasb.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityUasb.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityUasb.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			// entityUasb.setCompania(FacesUtils.checkLong(txtCompania));
			entityUasb.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityUasb.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityUasb.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityUasb.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityUasb.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityUasb.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityUasb.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityUasb.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityUasb.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityUasb.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityUasb.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityUasb.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityUasb.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityUasb.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityUasb.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityUasb.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityUasb.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityUasb.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityUasb.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityUasb.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityUasb.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityUasb.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityUasb.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityUasb.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityUasb.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityUasb.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityUasb.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityUasb.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityUasb.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityUasb.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityUasb.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityUasb.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityUasb.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityUasb.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityUasb.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityUasb.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			// entityUasb.setEstado(FacesUtils.checkString(txtEstado));
			// entityUasb.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			// entityUasb.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entityUasb.setFmd(FacesUtils.checkDouble(txtFmd));
			entityUasb.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityUasb.setFmh(FacesUtils.checkDouble(txtFmh));
			entityUasb.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityUasb.setFmm(FacesUtils.checkDouble(txtFmm));
			entityUasb.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			// entityUasb.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			// entityUasb.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			// entityUasb.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			// entityUasb.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			// entityUasb.setSubtotalCostoOcv(FacesUtils.checkDouble(txtSubtotalCostoOcv));
			// entityUasb.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtSubtotalCostoOcvAdministracion));
			// entityUasb.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtSubtotalCostoOcvImprevistos));
			// entityUasb.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaEquipos));
			// entityUasb.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvIvaSobreUtilidad));
			// entityUasb.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtSubtotalCostoOcvUtilidad));
			// entityUasb.setSubtotalRecursos(FacesUtils.checkDouble(txtSubtotalRecursos));
			// entityUasb.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);

			// entityUasb.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txtTotalCostoOcvPrimerAnio));
			// entityUasb.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txtTotalCostoOcvPrimerProyectado));
			entityUasb.setUasbDboEfluenteMgL(FacesUtils.checkDouble(txtUasbDboEfluenteMgL));
			entityUasb.setUasbDqoEfluenteMgL(FacesUtils.checkDouble(txtUasbDqoEfluenteMgL));
			entityUasb.setUasbRemocionDboporcen(FacesUtils.checkDouble(txtUasbRemocionDboporcen));
			entityUasb.setUasbRemocionDqoporcen(FacesUtils.checkDouble(txtUasbRemocionDqoporcen));
			entityUasb.setUasbSstEfluenteMgL(FacesUtils.checkDouble(txtUasbSstEfluenteMgL));
			entityUasb.setUasbapccColiformesFecalesPercapita(
					FacesUtils.checkDouble(txtUasbapccColiformesFecalesPercapita));
			entityUasb.setUasbapccDbo5PercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDbo5PercapitaKgHab));
			entityUasb.setUasbapccDqoPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccDqoPercapitaKgHab));
			entityUasb.setUasbapccEColiPercapitaUfcHab(FacesUtils.checkDouble(txtUasbapccEColiPercapitaUfcHab));
			entityUasb.setUasbapccHuevosDeHelmintosPercapita(
					FacesUtils.checkDouble(txtUasbapccHuevosDeHelmintosPercapita));
			entityUasb
					.setUasbapccNitrogenoTotalPercapitaKg(FacesUtils.checkDouble(txtUasbapccNitrogenoTotalPercapitaKg));
			entityUasb.setUasbapccSstPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSstPercapitaKgHab));
			entityUasb.setUasbapccSulfatosPercapitaKgHab(FacesUtils.checkDouble(txtUasbapccSulfatosPercapitaKgHab));
			entityUasb.setUasbccdDbo5AfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDbo5AfluenteKgDia));
			entityUasb.setUasbccdDqoAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdDqoAfluenteKgDia));
			entityUasb.setUasbccdSstAfluenteKgDia(FacesUtils.checkDouble(txtUasbccdSstAfluenteKgDia));
			entityUasb.setUasbccdTaTemperaturaAmbienteOc(FacesUtils.checkDouble(txtUasbccdTaTemperaturaAmbienteOc));
			entityUasb.setUasbccdTitemperaturaAfluenteOc(FacesUtils.checkDouble(txtUasbccdTitemperaturaAfluenteOc));
			entityUasb.setUasbcdaColiformesFecalesUfc100Ml(FacesUtils.checkDouble(txtUasbcdaColiformesFecalesUfc100Ml));
			entityUasb.setUasbcdaDboMgl(FacesUtils.checkDouble(txtUasbcdaDboMgl));
			entityUasb.setUasbcdaDqoMgl(FacesUtils.checkDouble(txtUasbcdaDqoMgl));
			entityUasb.setUasbcdaEColiUfc100Ml(FacesUtils.checkDouble(txtUasbcdaEColiUfc100Ml));
			entityUasb.setUasbcdaHuevosDeHelmintosHuevosLitro(
					FacesUtils.checkDouble(txtUasbcdaHuevosDeHelmintosHuevosLitro));
			entityUasb.setUasbcdaNitogenoTotalMgl(FacesUtils.checkDouble(txtUasbcdaNitogenoTotalMgl));
			entityUasb.setUasbcdaSstMgl(FacesUtils.checkDouble(txtUasbcdaSstMgl));
			entityUasb.setUasbcdaSulfatosMgl(FacesUtils.checkDouble(txtUasbcdaSulfatosMgl));
			entityUasb.setUasbcirAlturaDeExcavacionM(FacesUtils.checkDouble(txtUasbcirAlturaDeExcavacionM));
			entityUasb.setUasbcirAlturaTotalM(FacesUtils.checkDouble(txtUasbcirAlturaTotalM));
			entityUasb.setUasbcirAlturaUtilM(FacesUtils.checkDouble(txtUasbcirAlturaUtilM));
			entityUasb.setUasbcirDiametroInteriorM(FacesUtils.checkDouble(txtUasbcirDiametroInteriorM));
			entityUasb.setUasbcirEspesorDeLosaM(FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM));
			entityUasb.setUasbcirEspesorDeMurosM(FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM));
			entityUasb.setUasbcirL1M(FacesUtils.checkDouble(txtUasbcirL1M));
			entityUasb.setUasbdatosCaudalDeCadaReactorLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs));
			entityUasb.setUasbdatosCaudalDeDisenioLs(FacesUtils.checkDouble(txtUasbdatosCaudalDeDisenioLs));
			entityUasb.setUasbdatosCaudalMaximoLs(FacesUtils.checkDouble(txtUasbdatosCaudalMaximoLs));
			entityUasb.setUasbdatosCaudalMedioLs(FacesUtils.checkDouble(txtUasbdatosCaudalMedioLs));
			entityUasb.setUasbdatosDboMgL(FacesUtils.checkDouble(txtUasbdatosDboMgL));
			entityUasb.setUasbdatosDqoMgL(FacesUtils.checkDouble(txtUasbdatosDqoMgL));
			entityUasb.setUasbdatosNumeroDeUnidades(FacesUtils.checkDouble(txtUasbdatosNumeroDeUnidades));
			entityUasb.setUasbdatosSstMgL(FacesUtils.checkDouble(txtUasbdatosSstMgL));
			entityUasb.setUasbdimenAlturaM(FacesUtils.checkDouble(txtUasbdimenAlturaM));
			entityUasb.setUasbdimenAnchoM(FacesUtils.checkDouble(txtUasbdimenAnchoM));
			entityUasb.setUasbdimenAreaM2(FacesUtils.checkDouble(txtUasbdimenAreaM2));
			entityUasb.setUasbdimenCargaOrganicaKgdqo(FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo));
			entityUasb.setUasbdimenDiametroM(FacesUtils.checkDouble(txtUasbdimenDiametroM));
			entityUasb.setUasbdimenLargoM(FacesUtils.checkDouble(txtUasbdimenLargoM));
			entityUasb.setUasbdimenRelacionLb(FacesUtils.checkDouble(txtUasbdimenRelacionLb));
			entityUasb.setUasbdimenTiempoRetencionH(FacesUtils.checkDouble(txtUasbdimenTiempoRetencionH));
			entityUasb.setUasbdimenVelocidadMh(FacesUtils.checkDouble(txtUasbdimenVelocidadMh));
			entityUasb.setUasbdimenVolumenM3(FacesUtils.checkDouble(txtUasbdimenVolumenM3));
			entityUasb.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entityUasb.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entityUasb.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entityUasb.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entityUasb.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entityUasb.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entityUasb.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			// entityUasb.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));

			businessDelegator2View.updateTecnologiaTratamientoAguaUasbcircu(entityUasb, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_humedal() {

		try {
			TecnologiaTratamientoAguaHumedalartificial entityHumedal = new TecnologiaTratamientoAguaHumedalartificial();

			// Long tecnologiaTratamientoAguaId =
			// FacesUtils.checkLong(txtTecnologiaTratamientoAguaId);
			String tipoDeTecnologias = FacesUtils.checkString(tipoTecnologia2);
			entityHumedal.setCaudalMaximoDiario(FacesUtils.checkDouble(txtCaudalMaximoDiario));
			entityHumedal.setCaudalMaximoHorario(FacesUtils.checkDouble(txtCaudalMaximoHorario));
			entityHumedal.setCaudalMaximoMensual(FacesUtils.checkDouble(txtCaudalMaximoMensual));
			entityHumedal.setFmd(FacesUtils.checkDouble(txtFmd));
			entityHumedal.setFmdCalcu(FacesUtils.checkDouble(txtFmdCalcu));
			entityHumedal.setFmh(FacesUtils.checkDouble(txtFmh));
			entityHumedal.setFmhCalcu(FacesUtils.checkDouble(txtFmhCalcu));
			entityHumedal.setFmm(FacesUtils.checkDouble(txtFmm));
			entityHumedal.setFmmCalcu(FacesUtils.checkDouble(txtFmmCalcu));
			entityHumedal.setAlternativaStaId(FacesUtils.checkLong(txtAlternativaStaId));
			entityHumedal.setApdcColiformesFecalesPercapitaUfchabdia(
					FacesUtils.checkDouble(txtApdcColiformesFecalesPercapitaUfchabdia));
			entityHumedal.setApdcDbo5PercapitaKghabdia(FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia));
			entityHumedal.setApdcDqoPercapitaKghabdia(FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia));
			entityHumedal.setApdcEcoliPercapitaUfchabdia(FacesUtils.checkDouble(txtApdcEcoliPercapitaUfchabdia));
			entityHumedal.setApdcHuevosHelmintosPercapitaHuevosl(
					FacesUtils.checkDouble(txtApdcHuevosHelmintosPercapitaHuevosl));
			entityHumedal.setApdcNitrogenoTotalPercapitaKghabdia(
					FacesUtils.checkDouble(txtApdcNitrogenoTotalPercapitaKghabdia));
			entityHumedal.setApdcSstPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia));
			entityHumedal.setApdcSulfatosPercapitaKghabdia(FacesUtils.checkDouble(txtApdcSulfatosPercapitaKghabdia));
			entityHumedal.setCcddDbo5AfluenteKgdia(FacesUtils.checkDouble(txtCcddDbo5AfluenteKgdia));
			entityHumedal.setCcddDqoAfluenteKgdia(FacesUtils.checkDouble(txtCcddDqoAfluenteKgdia));
			entityHumedal.setCcddSstAfluenteKgdia(FacesUtils.checkDouble(txtCcddSstAfluenteKgdia));
			entityHumedal.setCcddTaTemperaturaAmbienteoc(FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteoc));
			entityHumedal.setCcddTitemperaturaAfluenteoc(FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteoc));
			entityHumedal.setCdaColiformesFecalesUfc100ml(FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100ml));
			entityHumedal.setCdaDbomgl(FacesUtils.checkDouble(txtCdaDbomgl));
			entityHumedal.setCdaDqomlg(FacesUtils.checkDouble(txtCdaDqomlg));
			entityHumedal.setCdaEcoliUfc100Ml(FacesUtils.checkDouble(txtCdaEcoliUfc100Ml));
			entityHumedal
					.setCdaHuevosDeHelmintosHuevoslitro(FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitro));
			entityHumedal.setCdaNitrogenoTotalmgl(FacesUtils.checkDouble(txtCdaNitrogenoTotalmgl));
			entityHumedal.setCdaPh(FacesUtils.checkDouble(txtCdaPh));
			entityHumedal.setCdaSstmgl(FacesUtils.checkDouble(txtCdaSstmgl));
			entityHumedal.setCdaSulfatosmgl(FacesUtils.checkDouble(txtCdaSulfatosmgl));
			entityHumedal.setCdaTemperatura(FacesUtils.checkDouble(txtCdaTemperatura));
			entityHumedal.setCompania(FacesUtils.checkLong(txtCompania));
			entityHumedal.setDdAniocenso(FacesUtils.checkDouble(txtDdAniocenso));
			entityHumedal.setDdAreaComercial(FacesUtils.checkDouble(txtCddAreaComercial));
			entityHumedal.setDdAreaIndustrial(FacesUtils.checkDouble(txtCddAreaIndustrial));
			entityHumedal.setDdAreaInfiltracionHas(FacesUtils.checkDouble(txtCddAreaInfiltracionHas));
			entityHumedal.setDdAreaInstitucionales(FacesUtils.checkDouble(txtCddAreaInstitucionales));
			entityHumedal.setDdCaudalDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales));
			entityHumedal.setDdCaudalDeAguasResidualesDomesticas(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas));
			entityHumedal.setDdCaudalDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales));
			entityHumedal.setDdCaudalDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales));
			entityHumedal.setDdCaudalDeInfiltracionLs(FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs));
			entityHumedal.setDdCaudalTotalDeAguasResiduales(FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales));
			entityHumedal.setDdCenso2018(FacesUtils.checkDouble(txtDdCenso2018));
			entityHumedal.setDdCoberturaDeAlcantarillado(FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado));
			entityHumedal.setDdDotacionNeta(FacesUtils.checkDouble(txtCddDotacionNeta));
			entityHumedal.setDdFactorDeRetorno(FacesUtils.checkDouble(txtCddFactorDeRetorno));
			entityHumedal.setDdFactorProduccionDeAguasResidualesComerciales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales));
			entityHumedal.setDdFactorProduccionDeAguasResidualesIndustriales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales));
			entityHumedal.setDdFactorProduccionDeAguasResidualesInstitucionales(
					FacesUtils.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales));
			entityHumedal.setDdInfiltracionLshas(FacesUtils.checkDouble(txtCddInfiltracionLshas));
			entityHumedal.setDdMunicipio(FacesUtils.checkString(txtDdMunicipio));
			entityHumedal
					.setDdNumeroDeHabitantesPorVivienda(FacesUtils.checkDouble(txtDdNumeroDeHabitantesPorVivienda));
			entityHumedal.setDdNumeroDeUsuarios(FacesUtils.checkDouble(txtDdNumeroDeUsuarios));
			entityHumedal.setDdPeriodoDeDisenio(FacesUtils.checkDouble(txtDdPeriodoDeDisenio));
			entityHumedal.setDdPlanta(FacesUtils.checkString(txtDdPlanta));
			entityHumedal.setDdPoblacionActual(FacesUtils.checkDouble(txtDdPoblacionActual));
			entityHumedal.setDdPoblacionEsperada(FacesUtils.checkDouble(txtDdPoblacionEsperada));
			entityHumedal.setDdQmedioLs(FacesUtils.checkDouble(txtCddQmedioLs));
			entityHumedal.setDdTasaGeometrica(FacesUtils.checkDouble(txtDdTasaGeometrica));
			entityHumedal.setDdcCaudalDeCadaReactor(FacesUtils.checkDouble(txtDdcCaudalDeCadaReactor));
			entityHumedal.setDdcCaudalDeDiseniols(FacesUtils.checkDouble(txtDdcCaudalDeDiseniols));
			entityHumedal.setDdcCaudalMaximols(FacesUtils.checkDouble(txtDdcCaudalMaximols));
			entityHumedal.setDdcCaudalMediols(FacesUtils.checkDouble(txtDdcCaudalMediols));
			entityHumedal.setDdcDboMgl(FacesUtils.checkDouble(txtDdcDboMgl));
			entityHumedal.setDdcDqoMgl(FacesUtils.checkDouble(txtDdcDqoMgl));
			entityHumedal.setDdcNumeroDeUnidades(FacesUtils.checkDouble(txtDdcNumeroDeUnidades));
			entityHumedal.setDdcSstMgl(FacesUtils.checkDouble(txtDdcSstMgl));
			entityHumedal.setEstado(FacesUtils.checkString(txtEstado));
			entityHumedal.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entityHumedal.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entityHumedal.setHuarticalculosanchoM(FacesUtils.checkDouble(txtHuarticalculosanchoM));
			entityHumedal
					.setHuarticalculosareaSuperficialM2(FacesUtils.checkDouble(txtHuarticalculosareaSuperficialM2));
			entityHumedal.setHuarticalculosareaTranversalM2(FacesUtils.checkDouble(txtHuarticalculosareaTranversalM2));
			entityHumedal.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve));
			entityHumedal.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1));
			entityHumedal.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
					FacesUtils.checkDouble(txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1));
			entityHumedal.setHuarticridisealturaDelMedioM(FacesUtils.checkDouble(txtHuarticridisealturaDelMedioM));
			entityHumedal
					.setHuarticridisecargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticridisecargaHidraulicaCmd));
			entityHumedal.setHuarticridisecaudalM3d(FacesUtils.checkDouble(txtHuarticridisecaudalM3d));
			entityHumedal.setHuarticridisedboAfluenteMgl(FacesUtils.checkDouble(txtHuarticridisedboAfluenteMgl));
			entityHumedal.setHuarticridisedboEfluenteEsperadoMgl(
					FacesUtils.checkDouble(txtHuarticridisedboEfluenteEsperadoMgl));
			entityHumedal.setHuarticulos(FacesUtils.checkDouble(txtHuarticulos));
			entityHumedal.setHuarticuloscargaHidraulicaCmd(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd));
			entityHumedal.setHuarticuloscargaHidraulicaCmd2(FacesUtils.checkDouble(txtHuarticuloscargaHidraulicaCmd2));
			entityHumedal.setHuarticulosconstanteCorregidaParaTemperaturaND1(
					FacesUtils.checkDouble(txtHuarticulosconstanteCorregidaParaTemperaturaND1));
			entityHumedal
					.setHuarticulosconstantePara20gcND1(FacesUtils.checkDouble(txtHuarticulosconstantePara20gcND1));
			entityHumedal.setHuarticulosdboEfluenteGm3(FacesUtils.checkDouble(txtHuarticulosdboEfluenteGm3));
			entityHumedal.setHuarticuloslargoM(FacesUtils.checkDouble(txtHuarticuloslargoM));
			entityHumedal.setHuarticulosnitrogenoAmoniacalEfluenteMgl(
					FacesUtils.checkDouble(txtHuarticulosnitrogenoAmoniacalEfluenteMgl));
			entityHumedal.setHuarticulosnoColiformesFecales100MlEfluente(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente));
			entityHumedal.setHuarticulosnoColiformesFecales100MlEfluente2(
					FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente2));
			entityHumedal.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
					FacesUtils.checkDouble(txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho));
			entityHumedal.setHuarticulosrelacionLargoancho(FacesUtils.checkDouble(txtHuarticulosrelacionLargoancho));
			entityHumedal.setHuarticulosremocionColiformesFecalesPorcen(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen));
			entityHumedal.setHuarticulosremocionColiformesFecalesPorcen2(
					FacesUtils.checkDouble(txtHuarticulosremocionColiformesFecalesPorcen2));
			entityHumedal.setHuarticulosremocionDbo5Porcen(FacesUtils.checkDouble(txtHuarticulosremocionDbo5Porcen));
			entityHumedal.setHuarticulosremocionNPorcen(FacesUtils.checkDouble(txtHuarticulosremocionNPorcen));
			entityHumedal.setHuarticulosremocionSstPorcen(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen));
			entityHumedal.setHuarticulosremocionSstPorcen2(FacesUtils.checkDouble(txtHuarticulosremocionSstPorcen2));
			entityHumedal.setHuarticulosstEfluenteMgl(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl));
			entityHumedal.setHuarticulosstEfluenteMgl2(FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl2));
			entityHumedal.setHuarticulostiempoDeRetencionHidraulicoD(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD));
			entityHumedal.setHuarticulostiempoDeRetencionHidraulicoD2(
					FacesUtils.checkDouble(txtHuarticulostiempoDeRetencionHidraulicoD2));
			entityHumedal
					.setHuartidatosentraalturaDelMedioM(FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM));
			entityHumedal.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
					FacesUtils.checkDouble(txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d));
			entityHumedal.setHuartidatosentraconstantePara20gcDboD1(
					FacesUtils.checkDouble(txtHuartidatosentraconstantePara20gcDboD1));
			entityHumedal.setHuartidatosentralargoDeLaRaizM(FacesUtils.checkDouble(txtHuartidatosentralargoDeLaRaizM));
			entityHumedal.setHuartidatosentrapendiente(FacesUtils.checkDouble(txtHuartidatosentrapendiente));
			entityHumedal
					.setHuartidatosentraporosidadDelMedio(FacesUtils.checkDouble(txtHuartidatosentraporosidadDelMedio));
			entityHumedal.setHuartidatosentratemperaturaGc(FacesUtils.checkDouble(txtHuartidatosentratemperaturaGc));
			entityHumedal.setHuartidatosentratipoDeLecho(FacesUtils.checkString(txtHuartidatosentratipoDeLecho));
			// entityHumedal.setPorcenAdministracion(FacesUtils.checkDouble(txtPorcenAdministracion));
			// entityHumedal.setPorcenImprevistos(FacesUtils.checkDouble(txtPorcenImprevistos));
			// entityHumedal.setPorcenIvaSobreUtilidad(FacesUtils.checkDouble(txtPorcenIvaSobreUtilidad));
			// entityHumedal.setPorcenUtilidad(FacesUtils.checkDouble(txtPorcenUtilidad));
			entityHumedal.setSubtotalCostoOcv(FacesUtils.checkDouble(txtsubtotalCostoOcv));
			entityHumedal.setSubtotalCostoOcvAdministracion(FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracion));
			entityHumedal.setSubtotalCostoOcvImprevistos(FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistos));
			entityHumedal.setSubtotalCostoOcvIvaEquipos(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos));
			entityHumedal
					.setSubtotalCostoOcvIvaSobreUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidad));
			entityHumedal.setSubtotalCostoOcvUtilidad(FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad));
			entityHumedal.setSubtotalRecursos(FacesUtils.checkDouble(txtsubtotalRecursos));
			// entityHumedal.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaId);
			// entityHumedal.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
			entityHumedal.setTipoTecnologia(tipoDeTecnologias);
			entityHumedal.setTotalCostoOcvPrimerAnio(FacesUtils.checkDouble(txttotalCostoOcvPrimerAnio));
			entityHumedal.setTotalCostoOcvPrimerProyectado(FacesUtils.checkDouble(txttotalCostoOcvPrimerProyectado));
			entityHumedal.setUsruAlturaTotalM(FacesUtils.checkDouble(txtUsruAlturaTotalM));
			entityHumedal.setUsruAlturaUtilM(FacesUtils.checkDouble(txtUsruAlturaUtilM));
			entityHumedal.setUsruDistanciaALinderosM(FacesUtils.checkDouble(txtUsruDistanciaALinderosM));
			entityHumedal.setUsruEspesorDeLosaM(FacesUtils.checkDouble(txtUsruEspesorDeLosaM));
			entityHumedal.setUsruEspesorDeMurosM(FacesUtils.checkDouble(txtUsruEspesorDeMurosM));
			entityHumedal.setUsruL1M(FacesUtils.checkDouble(txtUsruL1M));
			entityHumedal.setUsruProfundidadDeExcavacionM(FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM));
			// entityHumedal.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioCreacion));

			businessDelegator2View.saveTecnologiaTratamientoAguaHumedalartificial(entityHumedal, dataDetalle);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			// action_clear();
		} catch (Exception e) {

			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create_anaerobios() {

		return "";
	}

	public String cargarRecursos() {
		try {

			String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecun);
			String tipoDeTecnologias = FacesUtils.checkString(tipoTecnologia2);
			String tipoTecnologiaPrima = FacesUtils.checkString(txtTipoTecnologia);
			if (priamrioSecun.equals("Primaria")) {

				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("uasb_circular")) {
					cargarRecursosUasb();
				} else if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("laguna_altat")) {
					cargarRecursosLagunaAlta();
				} else if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("tanque_sep")) {
					cargarRecursos_tanque_septico();
				} else if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("sedimentador_pri")) {
					cargarRecursosSedi();
				}

			}
			if (priamrioSecun.equals("Secundaria")) {

				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("uasb_circular")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					cargarRecursosUasb();
					cargarRecursos_facultiva_yblafes();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("uasb_circular")
						&& tipoDeTecnologias.equals("humedal")) {
					cargarRecursosUasb();
					cargarRecursos_humedal();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("uasb_circular")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					cargarRecursosUasb();
					cargarRecursos_filtro_anaerobio();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("laguna_altat")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					cargarRecursosLagunaAlta();
					cargarRecursos_facultiva_yblafes();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("laguna_altat")
						&& tipoDeTecnologias.equals("humedal")) {
					cargarRecursosLagunaAlta();
					cargarRecursos_humedal();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("laguna_altat")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					cargarRecursosLagunaAlta();
					cargarRecursos_filtro_anaerobio();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("tanque_sep")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					cargarRecursos_tanque_septico();
					cargarRecursos_facultiva_yblafes();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("tanque_sep")
						&& tipoDeTecnologias.equals("humedal")) {
					cargarRecursos_tanque_septico();
					cargarRecursos_humedal();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("tanque_sep")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					cargarRecursos_tanque_septico();
					cargarRecursos_filtro_anaerobio();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("facultiva_Bafles") || tipoDeTecnologias.equals("facultiva")) {
					cargarRecursosSedi();
					cargarRecursos_facultiva_yblafes();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("humedal")) {
					cargarRecursosSedi();
					cargarRecursos_humedal();
				}
				if (tipoTecnologiaPrima != null && tipoTecnologiaPrima.equals("sedimentador_pri")
						&& tipoDeTecnologias.equals("filtro_anaero")) {
					cargarRecursosSedi();
					cargarRecursos_filtro_anaerobio();

				}
				if (tipoTecnologiaPrima != null && tipoDeTecnologias.equals("Biodigestor")) {
					cargarRecursos_Biodigestor();

				}
				if (tipoTecnologiaPrima != null && tipoDeTecnologias.equals("Colectores_Secun")) {
					cargarRecursos_Colectores_Secun();

				}
				if (tipoTecnologiaPrima != null && tipoDeTecnologias.equals("f_percolador")) {
					cargarRecursos_f_percolador();

				}
				if (tipoTecnologiaPrima != null && tipoDeTecnologias.equals("sedi_secundario")) {
					cargarRecursos_sedi_secundario();

				}
				if (tipoTecnologiaPrima != null && tipoDeTecnologias.equals("lodos_lactivados")) {
					cargarRecursos_lodosactivados();

				}

			}

		} catch (Exception e) {
			entity = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	// cargar recursos
	public void cargarRecursos_facultiva_yblafes() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double excavaciones = FacesUtils.checkDouble(txtFacultivaExcavaciones);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);
		Double impermeabilizacion = FacesUtils.checkDouble(txtFacultivaImpermeabilizaciones);
		Double concretoIncR = FacesUtils.checkDouble(txtFacultivaConcretosIncRefuerzo);
		Double benelfondo = FacesUtils.checkDouble(txtFacultivaBEnElFondo);
		Double bArribaUtilAsumido = FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido);
		Double tuberias = FacesUtils.checkDouble(txtFacultivaTuberias);
		Double calculoArea = calculoAreafinal;
		Double areaRequeridaHecta = FacesUtils.checkDouble(txtFacultivaAreaRequeridaHectareas);
		// calculados
		Double excavacion = 0.0;
		Double estructurasDeConcretoIncRefuerzo = 0.0;
		// =LAGFACUL!C52*LAGFACUL!C5*LAGFACUL!C7*0,2*86400/(1040*1000000/0,04)
		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		Double c52 = 0.0;
		Double c5 = 0.0;
		Double c7 = 0.0;
		if (b2 != null && numeroUnidades != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {
				b2Ante = FacesUtils.checkDouble(txtCddQmedioLsunificacion);
				b2 = b2Ante / 1000;
				numeroUnidades = lista.get(0).getDdcNumeroDeUnidades();
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				c52 = FacesUtils.checkDouble(txtFacultivaPorcenRemDbo5);
				c5 = FacesUtils.checkDouble(txtCdeDboEfluentemgl);
				c7 = FacesUtils.checkDouble(txtCdeSstEfluenteMgl);
				b5 = c52 * c5 * c7 * 0.2 * 86400 / (1040 * 1000000 / 0.04);

				// =(LAAT!C65*(LAAT!C97*LAAT!C70*86400/1000000)+0,1*(LAAT!C96*LAAT!C68*LAAT!C65*86400/1000000))/(1020*0,08)
				// (UASB!C65*(UASB!C86*UASB!C70*86400/1000000)+0,2*(UASB!C85*UASB!C34*UASB!C65*86400/1000000))/(1020*0,04)
			}

		}

		if (dataDetalle2 != null && dataDetalle2.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle2) {
				dataDetalle2.remove(data);

			}
			dataDetalle2 = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle2 == null || dataDetalle2.size() == 0) {
						dataDetalle2 = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}
					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunilagunafacultativabafles() != null) {
						valorUnitario = data.getValorunilagunafacultativabafles().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// OBRA

					// Excavacion
					if (data.getCodigo().equals("Tal1.01") && excavaciones != null) {

						cantidad = excavaciones;
						excavacion = cantidad;
					}
					// Relleno con material del sitio + Conf. Taludes
					if (data.getCodigo().equals("Tal1.03") && excavacion != null) {
						Double constante = 0.51;
						cantidad = constante * excavacion;

					}
					// impermeabilizacion

					if (data.getCodigo().equals("Tal6.95") && impermeabilizacion != null) {

						cantidad = impermeabilizacion;
					}
					// Estructuras de concreto. Inc. Refuerzo
					if (data.getCodigo().equals("Tal6.84") && concretoIncR != null) {
						Double constante = 2.0;
						cantidad = constante * impermeabilizacion;
						estructurasDeConcretoIncRefuerzo = cantidad;
					}

					// Acero de refuerzo
					if (data.getCodigo().equals("Tal6.85") && estructurasDeConcretoIncRefuerzo != null) {
						Double constante = 110.0;

						cantidad = constante * estructurasDeConcretoIncRefuerzo;

					}

					// Remates geomembrana sobre muros
					if (data.getCodigo().equals("Tal1.12") && benelfondo != null && bArribaUtilAsumido != null) {
						Double constante = 0.7;
						Double constante2 = 4.5;
						cantidad = benelfondo * constante * constante2 + (bArribaUtilAsumido) * 2 / 4;

					}

					// OBRA HIDROSANITARIA

					// TuberÃ­a de alimentaciÃ³n 8"
					if (data.getCodigo().equals("Tal2.01") && tuberias != null) {
						Double constante = 2.0;

						cantidad = tuberias / constante;
					}
					// TuberÃ­a de interconexiÃ³n 10" aligerada
					if (data.getCodigo().equals("Tal2.02") && bArribaUtilAsumido != null) {
						Double constante = 2.0;

						cantidad = constante * bArribaUtilAsumido;
					}
					// Vertedero fibra de vidrio //ingresado por el usuario
					if (data.getCodigo().equals("Tal6.70")) {
						Double constante = 1.0;

						cantidad = constante;
					}
					// Obra arquitectonica

					// Unidad de operaciones //ingresado por el usuario
					if (data.getCodigo().equals("Tal4.01")) {
						Double constante = 30.0;

						cantidad = constante * bArribaUtilAsumido;
					}
					// Cerramiento //
					if (data.getCodigo().equals("Tal4.04") && calculoArea != null) {
						Double constante = Math.pow(4.0 * calculoArea, 0.5);

						cantidad = constante * bArribaUtilAsumido;
					}
					// EmpradizaciÃ³n //
					if (data.getCodigo().equals("Tal4.04") && calculoArea != null && areaRequeridaHecta != null) {
						Double constante = calculoArea - areaRequeridaHecta * 10000;

						cantidad = constante;
					}

					// Obra electrica

					// Sistema de bombeo //se ingresa

					if (data.getCodigo().equals("Tal3.02")) {
						Double constante = 1.0;

						cantidad = constante;
					}
					// Unidad de operaciones
					if (data.getCodigo().equals("Tal4.03")) {
						Double constante = 1.0;

						cantidad = constante;
					}
					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01")) {
						Double constante = 1.0;

						cantidad = constante;
					}

					// Comienzo de OyM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {
						Double caldedic = 0.0;
						Double Calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							Calcanti = 0.125;
						}
						if (b2 < 0.09) {
							Calcanti = 0.25;
						}
						if (b2 < 0.7) {
							Calcanti = 0.5;
						}
						if (b2 > 0.7) {
							Calcanti = 1.0;
						}

						cantidad = Calcanti * caldedic;
						valorUnitario = cantidad * 12;
					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double caldedic = 0.0;
						Double Calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						} else if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							Calcanti = 0.125;
						}
						if (b2 < 0.09) {
							Calcanti = 0.25;
						}
						if (b2 < 0.7) {
							Calcanti = 0.5;
						} else if (b2 > 0.7) {
							Calcanti = 1.0;
						}

						cantidad = Calcanti * caldedic;
						valorUnitario = cantidad * 12;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double caldedic = 0.0;
						Double Calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						} else if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							Calcanti = 0.125;
						}
						if (b2 < 0.09) {
							Calcanti = 0.25;
						}
						if (b2 < 0.7) {
							Calcanti = 0.5;
						} else if (b2 > 0.7) {
							Calcanti = 1.0;
						}

						cantidad = Calcanti * caldedic;
						valorUnitario = cantidad * 12;
					}

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						cantidad = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));

					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.01 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.02 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {
						if (b2 < 0.01) {
							cantidad = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.045 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 1.0;
						}
						if (b2 < 0.09) {
							cantidad = 2.0;
						}
						if (b2 < 0.7) {
							cantidad = 3.0;
						} else if (b2 > 0.7) {
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						cantidad = 0.0;
					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						cantidad = 0.0;

					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 1.0;
						}
						if (b2 < 0.7) {
							cantidad = 1.0;
						} else if (b2 > 0.7) {
							cantidad = 2.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 0.1;
						}
						if (b2 < 0.7) {
							cantidad = 2.0;
						} else if (b2 > 0.7) {
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
						valorUnitario = cantidad * 12;
					}

					// Mantenimiento sistema de biogas/aÃ±o

					if (data.getCodigo().equals("Tal6.45")) {

						cantidad = 0.0;
						valorUnitario = cantidad * 12;
					}

					// Mantenimiento equipo de bombeo de lodos extracciÃ³n

					if (data.getCodigo().equals("Tal6.46")) {

						cantidad = 0.0;
						valorUnitario = cantidad * 12;
					}

					// Mantenimiento equipos de aeraciÃ³n

					if (data.getCodigo().equals("Tal6.47")) {

						cantidad = 0.0;
					}

					// Mantenimiento equipos de distribuciÃ³n filtro percolador
					if (data.getCodigo().equals("Tal6.48")) {

						cantidad = 0.0;
					}

					// Mantemiento equipos barrelodos
					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					// Insumos Mantenimiento alcantarillado

					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo agua cruda

					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo agua tratada recirculaciÃ³n

					if (data.getCodigo().equals("Tal6.52") && numeroUnidades != null) {

						cantidad = numeroUnidades;
					}

					// EnergÃ­a brazo distribuidor

					if (data.getCodigo().equals("Tal6.53")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo lodos

					if (data.getCodigo().equals("Tal6.54") && b5 != null) {

						Double c60 = (b5) / (3600 * 1);

						cantidad = (c60) * 10.2 * 20 * 1 / (0.85 * 0.85);
						valorUnitario = cantidad * 12;
					}

					// EnergÃ­a barrelodos

					if (data.getCodigo().equals("Tal6.54")) {

						cantidad = 0.0;
					}

//Retiro de lodos primarios lagunas

					if (data.getCodigo().equals("Tal6.56") && b5 != null) {

						if (b5 < 10) {
							cantidad = 1.0;
						}
						if (b5 < 20) {
							cantidad = 2.0;
						}
						if (b5 < 30) {
							cantidad = 3.0;
						}
						if (b5 < 40) {
							cantidad = 4.0;
						}
						if (b5 < 50) {
							cantidad = 5.0;
						}
						if (b5 >= 50) {
							cantidad = 6.0;
						}
						valorUnitario = cantidad * 12;
					}

//Transporte de lodos sitio final

					if (data.getCodigo().equals("Tal6.57") && b5 != null) {
						Double calcanti = 0.0;
						Double caldedic = (b5 * 0.001 / 0.08) / 10;

						if (b5 < 10) {
							calcanti = 1.0;
						}
						if (b5 < 20) {
							calcanti = 2.0;
						}
						if (b5 < 30) {
							calcanti = 3.0;
						}
						if (b5 < 40) {
							calcanti = 4.0;
						}
						if (b5 < 50) {
							calcanti = 5.0;
						}
						if (b5 >= 50) {
							calcanti = 6.0;
						}

						cantidad = calcanti * caldedic;
						valorUnitario = cantidad * 12;
					}

//Transporte de material podado
					if (data.getCodigo().equals("Tal6.58")) {

						cantidad = 0.0;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle2.add(dto);

					}
					Double subTotalRecursos = 0.0;
					if (dataDetalle2 != null && dataDetalle2.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle2) {
							subTotalRecursos += dataDet.getValorTotal();

						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtsubtotalRecursosSecun.setValue(subTotalRecursos);
						txtsubtotalCostoOcvSecun.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(txtsubtotalCostoOcvSecun);
						txtsubtotalCostoOcvAdministracionSecun.setValue(subtotalCostoOcv * 0.1);
						subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracionSecun);
						txtsubtotalCostoOcvImprevistosSecun.setValue(subtotalCostoOcv * 0.07);
						subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistosSecun);
						txtsubtotalCostoOcvUtilidadSecun.setValue(subtotalCostoOcv * 0.08);
						subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad);
						txtsubtotalCostoOcvIvaSobreUtilidadSecun.setValue(subtotalCostoOcvUtilidad * 0.16);
						subtotalCostoOcvIvaSobreUtilidad = FacesUtils
								.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidadSecun);
						txtsubtotalCostoOcvIvaEquiposSecun.setValue(0.0);
						subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos);
						txttotalCostoOcvPrimerAnioSecun.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txttotalCostoOcvPrimerAnioSecun);
						txttotalCostoOcvPrimerProyectadoSecun.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}

	}

	// cargar recursos
	public void cargarRecursos_humedal() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());

		Double alturamedioM = FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM);
		Double AresSuperficialm2 = FacesUtils.checkDouble(txtHuarticalculosareaSuperficialM2);
		Double largoM = FacesUtils.checkDouble(txtHuarticuloslargoM);
		Double anchoM = FacesUtils.checkDouble(txtHuarticalculosanchoM);
		Double pendiente = FacesUtils.checkDouble(txtHuartidatosentrapendiente);
		Double materialsoporte = 0.0;
		Double lienderos = FacesUtils.checkDouble(txtDistanciaLinderosParaAreaUnificado);
		Double rellenomaterialsitio = 0.0;
		Double mallas = 0.0;

		// ingresadas por el usu
		Double anchoAnaerobios = FacesUtils.checkDouble(txtAncho);
		Double largoAnaerobios = FacesUtils.checkDouble(txtLargo);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);
		Double calculoArea = calculoAreafinal;
		Double alturaDeExca = FacesUtils.checkDouble(txtAlturaDeExcavacionM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtEspesorDeMurosM);
		Double espesorDeLosaInte = FacesUtils.checkDouble(txtEspesorDeLosaInferiorM);
		Double espesorDeLosaSupe = FacesUtils.checkDouble(txtEspesorDeLosaSuperiorM);
		Double alturaTotal = FacesUtils.checkDouble(txtAlturaTotalM);
		Double volumenDeMaterialReque = FacesUtils.checkDouble(txtVolumenDeMaterialRequerido);
		Double caudalMedioLs = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);

		// calculados
		Double excavacionAMaquinaHastaProfunReque = 0.0;
		Double rellenoConMaterialSeleSitioCompac90Por = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaInferior = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaSupe = 0.0;
		Double SuministroVaciadOConcretoEstructural4000PsiMuros = 0.0;

		if (dataDetalle2 != null && dataDetalle2.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle2) {
				dataDetalle2.remove(data);

			}
			dataDetalle2 = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle2 == null || dataDetalle2.size() == 0) {
						dataDetalle2 = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}
					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunihumedal() != null) {
						valorUnitario = data.getValorunihumedal().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// OBRA

					// ExcavaciÃ³n a maquina hasta la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && alturamedioM != null && AresSuperficialm2 != null) {

						cantidad = (alturamedioM + 0.3) * AresSuperficialm2;
						excavacionAMaquinaHastaProfunReque = cantidad;
					}

					// impermealizacion
					if (data.getCodigo().equals("Tal6.95") && AresSuperficialm2 != null) {

						cantidad = Math.pow(Math.pow(AresSuperficialm2, 0.5) + 3, 2);
						rellenoConMaterialSeleSitioCompac90Por = cantidad;
					}

					// Estructuras de concreto. Inc. Refuerzo

					if (data.getCodigo().equals("Tal6.92") && anchoM != null && largoM != null) {

						Double concretos = (largoM + 2 * 0.2) * (anchoM + 2 * 0.2) * 0.25 + (largoM * 2 * 0.2 * 0)
								+ (anchoM * 2 * 0.2 * 0);

						cantidad = 2 * concretos;

					}

					// Material de soporte

					if (data.getCodigo().equals("Tal6.86") && AresSuperficialm2 != null && largoM != null
							&& alturamedioM != null && pendiente != null) {

						cantidad = ((alturamedioM + pendiente * largoM) / 2) * AresSuperficialm2;
						materialsoporte = cantidad;
					}

					// Relleno con material del sitio
					if (data.getCodigo().equals("Tal6.96") && excavacionAMaquinaHastaProfunReque != null
							&& materialsoporte != null) {

						cantidad = excavacionAMaquinaHastaProfunReque - materialsoporte;
						rellenomaterialsitio = cantidad;
					}

					// Geotextil
					if (data.getCodigo().equals("Tal6.93") && AresSuperficialm2 != null) {

						cantidad = Math.pow(Math.pow(AresSuperficialm2, 0.5) + 1.5, 2);

					}

					// tuberia de 12
					if (data.getCodigo().equals("Tal6.94") && AresSuperficialm2 != null) {

						cantidad = 80.0;

					}
					// =(C41+A125*0,25)*2+(C42+A125*2,5)*2 mallas + murete
					if (data.getCodigo().equals("Tal1.13") && anchoM != null && largoM != null && lienderos != null) {

						cantidad = (anchoM + lienderos * 0.25) * 2 + (largoM + lienderos * 2.5) * 2;
						mallas = cantidad;
					}

					// via interna
					if (data.getCodigo().equals("Tal4.07") && anchoM != null && largoM != null) {

						cantidad = (anchoM * 2 + largoM * 2) * 1.5 / 1000;

					}

					// empradizacion
					if (data.getCodigo().equals("Tal4.05") && AresSuperficialm2 != null && anchoM != null
							&& largoM != null && lienderos != null) {

						Double CalArea = ((anchoM + 2 * lienderos) * (largoM + 2 * lienderos));

						cantidad = (CalArea - AresSuperficialm2);
					}

					// retiro sorbantes
					if (data.getCodigo().equals("Tal6.77") && excavacionAMaquinaHastaProfunReque != null
							&& rellenomaterialsitio != null) {

						cantidad = (excavacionAMaquinaHastaProfunReque - rellenomaterialsitio) / 0.9;
					}

					// andenes
					if (data.getCodigo().equals("Tal4.06") && anchoM != null && largoM != null) {

						cantidad = (anchoM * 2) + (largoM * 2);
					}

					// alumbrado externo
					if (data.getCodigo().equals("Tal5.01") && mallas != null) {

						cantidad = mallas;
					}

					// sistema de areacion
					if (data.getCodigo().equals("Tal6.78")) {

						cantidad = 1.0;
					}

					// unidad de operaciones electrica
					if (data.getCodigo().equals("Tal4.03")) {

						cantidad = 1.0;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					dataDetalle2.add(dto);
					Double subTotalRecursos = 0.0;
					if (dataDetalle2 != null && dataDetalle2.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle2) {
							subTotalRecursos += dataDet.getValorTotal();

						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtsubtotalRecursosSecun.setValue(subTotalRecursos);
						txtsubtotalCostoOcvSecun.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(txtsubtotalCostoOcvSecun);
						txtsubtotalCostoOcvAdministracionSecun.setValue(subtotalCostoOcv * 0.1);
						subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracionSecun);
						txtsubtotalCostoOcvImprevistosSecun.setValue(subtotalCostoOcv * 0.07);
						subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistosSecun);
						txtsubtotalCostoOcvUtilidadSecun.setValue(subtotalCostoOcv * 0.08);
						subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad);
						txtsubtotalCostoOcvIvaSobreUtilidadSecun.setValue(subtotalCostoOcvUtilidad * 0.16);
						subtotalCostoOcvIvaSobreUtilidad = FacesUtils
								.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidadSecun);
						txtsubtotalCostoOcvIvaEquiposSecun.setValue(0.0);
						subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos);
						txttotalCostoOcvPrimerAnioSecun.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txttotalCostoOcvPrimerAnioSecun);
						txttotalCostoOcvPrimerProyectadoSecun.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}

	}

	public void cargarRecursos_lodosactivados() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double anteb2 = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		Double b17 = 0.0;
		if (b2 != null && numeroUnidades != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {
				anteb2 = FacesUtils.checkDouble(txtLactivadosQLS);
				b2 = anteb2 / 1000;
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				b17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);
				numeroUnidades = lista.get(0).getDdcNumeroDeUnidades();

				/*
				 * b2Ante = lista.get(0).getCaudalMaximoMensual(); b2 = b2Ante/1000; b7 =
				 * lista.get(0).getDdNumeroDeHabitantesPorVivienda(); b8 =
				 * lista.get(0).getCddDotacionNeta(); c96 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); c70 = lista.get(0).getCdaSstmgl();
				 * c68 = lista.get(0).getCdaDqomlg(); c95 =
				 * FacesUtils.checkDouble(txtRmRemocionCqoporcen); c65 =
				 * lista.get(0).getCaudalMaximoMensual(); c97 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); Double b5Parte1 =
				 * (c65*(c97*c70*86400/1000000)); Double b5Parte2 = (c96*c68*c65*84600/1000000);
				 * Double b5parte3 = (1020*0.08); b5 = (b5Parte1 + 0.1 * b5Parte2)/ b5parte3;
				 */

			}
		}
		Double caudalCadaR = b2Ante / numeroUnidades;

		Double alturaExcavacion = FacesUtils.checkDouble(txtLactivadosAlturaDeExcavacionM);
		Double anchom = FacesUtils.checkDouble(txtLactivadosAnchoMUnidad);
		Double longitudM = FacesUtils.checkDouble(txtLactivadosLongitudMUnidad);
		Double espesorMuros = FacesUtils.checkDouble(txtLactivadosEspesorDeMurosM);
		Double suminbase95 = 0.0;
		Double espesorlosa = FacesUtils.checkDouble(txtLactivadosEspesorLosaM);
		Double alTOTAL = FacesUtils.checkDouble(txtLactivadosAlturaTotalM);
		Double qLS = FacesUtils.checkDouble(txtLactivadosQLS);
		Double difusores = 0.0;
		Double calAREA = FacesUtils.checkDouble(txtLactivadosCalculoDeArea);
		Double maderasPuas = 0.0;

		Double profundidadExca = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);
		Double l1M = FacesUtils.checkDouble(txtUasbcirL1M);

		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);

		//

		// ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);

		// Guardan variables para las operaciones
		Double maderaPlasticaPua = 0.0;
		Double difusor2 = 0.0;
		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;

		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunilodos() != null) {
						valorUnitario = data.getValorunilodos().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// =1,5*(D113*(D116+2*D114)^2)
					// ExcavaciÃ³n en tierra a la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && alturaExcavacion != null && anchom != null
							&& longitudM != null) {

						cantidad = alturaExcavacion * anchom * longitudM * 1.5;
						excavacionTierraProfundidad = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado al 90%

					if (data.getCodigo().equals("Tal1.02") && excavacionTierraProfundidad != null) {

						cantidad = 0.22 * excavacionTierraProfundidad;
						rellenoMaterial90 = cantidad;
					}

					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && espesorMuros != null && anchom != null
							&& longitudM != null) {

						Double part1 = anchom + 2 * espesorMuros + 1.2 + 1.16 * 0.3;
						Double part2 = longitudM + 2 * espesorMuros + 1.2 + 1.16 * 0.3;
						Double part3 = anchom + 2 * espesorMuros + 1.2;
						Double part4 = longitudM + 2 * espesorMuros + 1.2;

						Double term1 = part1 * part2;
						Double term2 = part3 * part4;
						Double term3 = Math.pow((term1 * term2), 0.5);

						cantidad = (0.3 / 3) * (term1 + term2 + term3);
						suminbase95 = cantidad;

					}

					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && espesorMuros != null && anchom != null
							&& longitudM != null && suminbase95 != null) {
						Double part1 = anchom + 2 * espesorMuros + 1.2 + 1.16 * 0.35;
						Double part2 = longitudM + 2 * espesorMuros + 1.2 + 1.16 * 0.35;
						Double part3 = anchom + 2 * espesorMuros + 1.2;
						Double part4 = longitudM + 2 * espesorMuros + 1.2;

						Double term1 = part1 * part2;
						Double term2 = part3 * part4;
						Double term3 = Math.pow(term1 * term2, 0.5);

						cantidad = ((0.35 / 3) * (term1 + term2 + term3)) - suminbase95;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi losa de fondo 0.25 m
					// //revisar

					if (data.getCodigo().equals("Tal1.06") && longitudM != null && anchom != null
							&& espesorlosa != null) {

						cantidad = anchom * longitudM * espesorlosa;
						SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
					if (data.getCodigo().equals("Tal1.07") && longitudM != null && anchom != null
							&& espesorMuros != null && alTOTAL != null) {

						cantidad = (((longitudM + (2 * espesorMuros)) * (anchom + (2 * espesorMuros))
								* (espesorMuros + 0.05))
								+ (2 * ((alTOTAL * (longitudM + (2 * espesorMuros)) * espesorMuros))));
						suministroVaciadoconcretoestructural3000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo //revisar
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null
							&& suministroVaciadoconcretoestructural3000PsiMuros != null) {

						cantidad = 100 * (SuministroVaciadoConcretoEstructural3000PsiLosaFondo
								+ suministroVaciadoconcretoestructural3000PsiMuros);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && anchom != null && longitudM != null && alTOTAL != null) {

						cantidad = ((2 * (anchom + longitudM)) * (alTOTAL));
						// =((D78+D114)*4)*D112+D78^2
					}

					// Juntas de construcciÃ³n

					if (data.getCodigo().equals("Tal1.10") && longitudM != null) {

						cantidad = (3 * 4 * longitudM);

					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "
					if (data.getCodigo().equals("Tal1.14") && anchom != null) {

						cantidad = 4 * anchom;
						// =2*D80
					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15")) {

						cantidad = 1.0;

					}

					// OBRA SANITARIA

					// TuberÃ­a de alimentaciÃ³n 8" //revisar

					if (data.getCodigo().equals("Tal2.01") && anchom != null) {

						cantidad = 2.5 * anchom;
						tuberiaAlimentacion8 = cantidad;
					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada

					if (data.getCodigo().equals("Tal2.02") && tuberiaAlimentacion8 != null) {

						cantidad = (3 * tuberiaAlimentacion8);
						tuberaInterConexion10Aligerada = cantidad;
					}

					// vertedero de vidrio
					if (data.getCodigo().equals("Tal6.70") && anchom != null) {

						cantidad = anchom;

					}

					// suministro difusores
					if (data.getCodigo().equals("Tal6.65") && qLS != null) {

						cantidad = 40 * qLS / 700;
						difusor2 = cantidad;
					}

					// Suministro e instalaciÃ³n de bombas para recirculaciÃ³n de agua

					if (data.getCodigo().equals("Tal6.75") && difusor2 != null) {

						cantidad = difusor2;

					}

					// Suministro, transporte e instalaciÃ³n de los sistemas de extracciÃ³n y manejo
					// de lodos

					if (data.getCodigo().equals("Tal2.03") && difusor2 != null) {

						cantidad = 2 * difusor2;

					}

					// Madera plÃ¡stica y pÃºas

					if (data.getCodigo().equals("Tal6.76") && calAREA != null) {

						cantidad = Math.pow(calAREA, 0.5) * 4;
						maderaPlasticaPua = cantidad;
					}

					// VÃ­a interna
					if (data.getCodigo().equals("Tal4.07") && maderaPlasticaPua != null) {

						cantidad = maderaPlasticaPua / 1000;

					}

					// empradizacion
					if (data.getCodigo().equals("Tal4.05") && anchom != null && longitudM != null && calAREA != null) {

						cantidad = calAREA - anchom * longitudM;
					}

					// retiro de sobrantes
					if (data.getCodigo().equals("Tal6.77") && rellenoMaterial90 != null
							&& excavacionTierraProfundidad != null) {

						cantidad = excavacionTierraProfundidad - rellenoMaterial90;
					}

					// ANDENES
					if (data.getCodigo().equals("Tal4.06") && anchom != null) {

						cantidad = 4 * anchom * 1.5;

					}

					// OBRA ELECTRICA

					// SISTEMA AEREACION
					if (data.getCodigo().equals("Tal6.78") && qLS != null) {

						cantidad = (qLS / 1000) / 0.7;

					}
					// unidad de operaciones electricas
					if (data.getCodigo().equals("Tal4.03")) {

						cantidad = 1.0;
					}

					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01") && maderaPlasticaPua != null) {

						cantidad = maderaPlasticaPua;

					}

					// inicio de OYM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {

						Double caldedic = 0.0;
						Double calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						}
						if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = caldedic * calcanti;
						valorUnitario = cantidad * 12;
					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double caldedic = 0.0;
						Double calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						}
						if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = caldedic * calcanti;
						valorUnitario = cantidad * 12;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double caldedic = 0.0;
						Double calcanti = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						}
						if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = caldedic * calcanti;
						valorUnitario = cantidad * 12;

					}

					// Math.ceil(0.4 * (B2 * 86400 * 1000 * 0.85) / (B7 * B8));

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						cantidad = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));
						;
						valorUnitario = cantidad * 12;
					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.01 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.02 * b2 * 86400;
						}

						valorUnitario = cantidad * 12;
					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {
						if (b2 < 0.01) {
							cantidad = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.045 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 1.0;
						}
						if (b2 < 0.09) {
							cantidad = 2.0;
						}
						if (b2 < 0.7) {
							cantidad = 3.0;
						} else if (b2 > 0.7) {
							cantidad = 3.0;
						}

						valorUnitario = cantidad * 12;
					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						} else if (b2 > 0.7) {
							cantidad = 2.0;
						}

						valorUnitario = cantidad * 12;

					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						} else if (b2 > 0.7) {
							cantidad = 2.0;
						}

						valorUnitario = cantidad * 12;
					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 1.0;
						}
						if (b2 < 0.7) {
							cantidad = 2.0;
						} else if (b2 > 0.7) {
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						} else if (b2 > 0.7) {
							cantidad = 1.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
						valorUnitario = cantidad * 12;
					}

					// Mantenimiento equipos de aeraciÃ³n

					if (data.getCodigo().equals("Tal6.47") && b17 != null) {

						cantidad = b17;
						valorUnitario = cantidad * 12;
					}

//	Mantenimiento equipos de distribuciÃ³n filtro percolador																	
					if (data.getCodigo().equals("Tal6.48")) {

						cantidad = 0.0;
					}

					// Mantemiento equipos barrelodos
					if (data.getCodigo().equals("Tal6.49") && b17 != null) {

						cantidad = b17;
						valorUnitario = cantidad * 12;
					}

//		alcantarillado

					if (data.getCodigo().equals("Tal6.50")) {

						cantidad = 0.0 * 7200000;
					}

					// EnergÃ­a bombeo agua cruda

					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

//EnergÃ­a bombeo agua tratada recirculaciÃ³n

					if (data.getCodigo().equals("Tal6.52") && numeroUnidades != null) {

						cantidad = numeroUnidades;
					}

//EnergÃ­a brazo distribuidor

					if (data.getCodigo().equals("Tal6.53")) {

						cantidad = 0.0;
					}

//EnergÃ­a bombeo lodos---falta b5 de c60--(C60)*

					if (data.getCodigo().equals("Tal6.54")) {

						cantidad = 10.2 * 12 * 4 / (0.75 * 0.75);
					}

//Retiro de lodos primarios lagunas

					if (data.getCodigo().equals("Tal6.56")) {

						cantidad = 0.0;
					}

//Transporte de lodos sitio final

					if (data.getCodigo().equals("Tal6.57")) {

						cantidad = 0.0;
					}

//Transporte de material podado
					if (data.getCodigo().equals("Tal6.58")) {

						cantidad = 0.0;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}

				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}
					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
					txtsubtotalRecursos.setValue(subTotalRecursos);
					txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
					subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
					totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
					txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
				}

			}

		}

	}

	public void cargarRecursos_f_percolador() throws Exception {

		// Dato proveniente de base de datos
		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		Double b13 = 0.0;
		Double b15 = 0.0;
		Double b6 = 0.0;
		if (b2 != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {

				b2Ante = FacesUtils.checkDouble(txtFpercoladorQLS);
				b2 = b2Ante / 1000;
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				b13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);
				b15 = FacesUtils.checkDouble(txtFpercoladorFactorDeRecirculacion);
				b6 = b2 * b15 / 1000;
				/*
				 * b2Ante = lista.get(0).getCaudalMaximoMensual(); b2 = b2Ante/1000; b7 =
				 * lista.get(0).getDdNumeroDeHabitantesPorVivienda(); b8 =
				 * lista.get(0).getCddDotacionNeta(); c96 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); c70 = lista.get(0).getCdaSstmgl();
				 * c68 = lista.get(0).getCdaDqomlg(); c95 =
				 * FacesUtils.checkDouble(txtRmRemocionCqoporcen); c65 =
				 * lista.get(0).getCaudalMaximoMensual(); c97 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); Double b5Parte1 =
				 * (c65*(c97*c70*86400/1000000)); Double b5Parte2 = (c96*c68*c65*84600/1000000);
				 * Double b5parte3 = (1020*0.08); b5 = (b5Parte1 + 0.1 * b5Parte2)/ b5parte3;
				 */
			}
		}
		// Variables FPERCOLADOR
		Double alturaexcavacion = FacesUtils.checkDouble(txtFpercoladorFiltroAlturaDeExcavacionM);
		Double espesorMuros = FacesUtils.checkDouble(txtFpercoladorEspesorDeMurosM);
		Double DiametoM = FacesUtils.checkDouble(txtFpercoladorFiltroDiametroM);

		Double esperLosa = FacesUtils.checkDouble(txtFpercoladorEspesorDeLosaM);
		Double Losaintermedia = FacesUtils.checkDouble(txtFpercoladorEspesorDeLosaIntermediaM);
		Double alturaMtotal = FacesUtils.checkDouble(txtFpercoladorFiltroAlturaTotalM);

		Double volumenrequerM3 = FacesUtils.checkDouble(txtFpercoladorVolumenRequeridoDeMedioFiltranteM3);

		Double arearequerida = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);
		Double linderosAREA = FacesUtils.checkDouble(txtDistanciaLinderosParaArea);
		Double maderapua = 0.0;
		Double Sum95Porcen = 0.0;
		Double losetaCorte = 0.0;
		Double filtrointer = 0.0;
		////////////

		Double caudalCadaR = b2Ante / numeroUnidades;
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		Double profundidadExca = FacesUtils.checkDouble(txtLaguUsruProfundidadDeExcavacionM);
		Double l1M = FacesUtils.checkDouble(txtLaguUsruL1M);

		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);

		Double espesorDelosa = FacesUtils.checkDouble(txtLaguUsruEspesorDeLosaM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtLaguUsruEspesorDeMurosM);
		Double largoZonaMez = FacesUtils.checkDouble(txtDzmLargom);
		Double alturaTotal = FacesUtils.checkDouble(txtLaguUsruAlturaTotalM);

		Double largoTotalConAnchoCalculado = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);
		Double distanciaLinderos = FacesUtils.checkDouble(txtLaguUsruDistanciaALinderosM);
		Double factorMM = b2;
		//
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double largoTotalAsumidoSedi = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		Double anchoZonaMezcla = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		Double profunZonaSedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double anchoLagu = FacesUtils.checkDouble(txtDzmAnchom);

		// ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);

		// Guardan variables para las operaciones

		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;
		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {
			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunifpercolador() != null) {
						valorUnitario = data.getValorunifpercolador().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// ExcavaciÃ³n en tierra a la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && espesorMuros != null && alturaexcavacion != null
							&& DiametoM != null) {
						;
						cantidad = 1.5 * alturaexcavacion * Math.PI * Math.pow((DiametoM + 2 * espesorMuros), 2) / 4;
						excavacionTierraProfundidad = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado al 90%
					// PM//=((D89*C89+1,2+D89*C89)+(1,2*D89))*(B89+B92*2)

					if (data.getCodigo().equals("Tal1.02") && excavacionTierraProfundidad != null) {

						cantidad = 0.12 * excavacionTierraProfundidad;
						rellenoMaterial90 = cantidad;
					}

					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && excavacionTierraProfundidad != null
							&& alturaexcavacion != null) {

						cantidad = 0.2 * excavacionTierraProfundidad / alturaexcavacion;
						Sum95Porcen = cantidad;
					}
					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && Sum95Porcen != null && espesorMuros != null
							&& DiametoM != null) {

						Double coeficiente = 0.5 / 3;

						Double part1 = DiametoM + 2 * espesorMuros + 1.2 + 1.16 * 0.5;
						Double part2 = DiametoM + 2 * espesorMuros + 1.2;

						Double term1 = part1 * part1; // Elevar al cuadrado part1
						Double term2 = part2 * part2; // Elevar al cuadrado part2
						Double term3 = Math.pow(term1 * term2, 0.5); // RaÃ­z cuadrada del producto de term1 y term2

						cantidad = (coeficiente * (term1 + term2 + term3)) - Sum95Porcen;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi losa de fondo 0.25 m
					// //revisar

					if (data.getCodigo().equals("Tal1.06") && DiametoM != null && espesorMuros != null
							&& esperLosa != null) {

						cantidad = (3.14 * Math.pow(DiametoM + 2 * espesorMuros, 2) / 4) * esperLosa;
						SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					}
					// Loseta de soporte

					if (data.getCodigo().equals("Tal6.79") && DiametoM != null && Losaintermedia != null) {

						cantidad = Losaintermedia * Math.pow(DiametoM, 2) * Math.PI / 4;
						losetaCorte = cantidad;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
					if (data.getCodigo().equals("Tal1.07") && DiametoM != null && alturaMtotal != null
							&& espesorMuros != null) {

						cantidad = Math.PI * DiametoM * alturaMtotal * espesorMuros;
						suministroVaciadoconcretoestructural3000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo //revisar
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null
							&& suministroVaciadoconcretoestructural3000PsiMuros != null) {

						cantidad = 80 * (SuministroVaciadoConcretoEstructural3000PsiLosaFondo
								+ suministroVaciadoconcretoestructural3000PsiMuros + losetaCorte);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && DiametoM != null) {

						cantidad = (3.14 * DiametoM * 1);

					}

					// Juntas de construcciÃ³n

					if (data.getCodigo().equals("Tal1.10") && DiametoM != null && espesorMuros != null) {

						cantidad = 1.1 * (3.14 * (DiametoM + (2 * espesorMuros)));

					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "
					if (data.getCodigo().equals("Tal1.14") && alturaMtotal != null) {

						cantidad = 4 * alturaMtotal;

					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15") && alturaMtotal != null) {

						cantidad = 1.0;

					}

					// OBRA SANITARIA

					// TuberÃ­a de alimentaciÃ³n 8" //revisar

					if (data.getCodigo().equals("Tal2.01") && DiametoM != null) {

						cantidad = 2.5 * DiametoM;
						tuberiaAlimentacion8 = cantidad;
					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada

					if (data.getCodigo().equals("Tal2.02") && tuberiaAlimentacion8 != null) {

						cantidad = 3 * tuberiaAlimentacion8;

					}

					// Suministro e instalaciÃ³n de material filtrante

					if (data.getCodigo().equals("Tal6.71") && anchoZonaMezcla != null && largoZonaMez != null) {

						cantidad = volumenrequerM3;

					}

					// EQUIPOS

					// Suministro, transporte e instalaciÃ³n de los elementos internos del filtro
					// percolador - internacional

					if (data.getCodigo().equals("Tal6.64") && DiametoM != null) {

						cantidad = DiametoM / 36;
						filtrointer = cantidad;
					}
					// Suministro bombas para recirculaciÃ³n de agua

					if (data.getCodigo().equals("Tal6.75") && filtrointer != null) {

						cantidad = filtrointer;

					}

					// Suminis, transpor e insta de la tube de extra y man de lodos
					if (data.getCodigo().equals("Tal2.03") && filtrointer != null) {

						cantidad = 2 * filtrointer;

					}

					// OBRA ARQUITECTONICA
					// maderas y puas
					if (data.getCodigo().equals("Tal6.76") && DiametoM != null && linderosAREA != null) {

						Double calculoarea = Math.pow((DiametoM + 2 * linderosAREA), 2);

						cantidad = Math.pow(calculoarea, 0.5) * 4;
						maderapua = cantidad;

					}

					// unidad de operaciones obra arquitectonica

					// via interna
					if (data.getCodigo().equals("Tal4.07") && maderapua != null) {

						Double resultado = maderapua / 1000;

						cantidad = resultado;
					}

					// Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("Tal1.03") && excavacionTierraProfundidad != null
							&& rellenoMaterial90 != null && Sum95Porcen != null) {

						cantidad = excavacionTierraProfundidad * 1.1 - rellenoMaterial90 - Sum95Porcen;
					}

					// Unidad de operaciones ELECTRICA

					if (data.getCodigo().equals("Tal4.03")) {

						cantidad = 0.0;
					} // *ESTOS NO VAN*

					// Cerramiento

					if (data.getCodigo().equals("Tal4.04") && anchoSuperior != null && largoZonaMez != null
							&& largoTotalConAnchoCalculado != null && distanciaLinderos != null) {

						cantidad = ((largoTotalConAnchoCalculado + largoZonaMez + distanciaLinderos * 2)
								+ (anchoSuperior + distanciaLinderos * 2)) * 2;
						cerramineto = cantidad;
					}

					// EmpradizaciÃ³n - PENDIENTE DE HACER FORMULA
					if (data.getCodigo().equals("Tal4.05")) {
						// E42-(PI()*(C81+C85)^2)/4

						cantidad = 1.0;
					}

					// Andenes

					if (data.getCodigo().equals("Tal4.06") && maderapua != null) {

						cantidad = maderapua * 1.5;
					}

					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01") && maderapua != null) {

						cantidad = maderapua;

					}

					// Sistema de alimentaciÃ³n filtro percolador

					if (data.getCodigo().equals("Tal6.80") && maderapua != null) {

						cantidad = maderapua;

					}

					// comienzo de OYM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {

						Double calcanti = 0.0;
						Double dedic = 0.0;

						if (b2 < 0.01) {
							dedic = 0.125;
						}
						if (b2 < 0.09) {
							dedic = 0.25;
						}
						if (b2 < 0.7) {
							dedic = 0.5;
						} else if (b2 > 0.7) { // Nota: Se asegura que sea > 0.7.
							dedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) { // Si B2 es mayor que 0.7, el resultado serÃ¡ 1.
							calcanti = 1.0;
						}

						cantidad = calcanti * dedic;
						valorUnitario = cantidad * 12;

					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double calcanti = 0.0;
						Double dedic = 0.0;

						if (b2 < 0.01) {
							dedic = 0.125;
						}
						if (b2 < 0.09) {
							dedic = 0.25;
						}
						if (b2 < 0.7) {
							dedic = 0.5;
						} else if (b2 > 0.7) { // Nota: Se asegura que sea > 0.7.
							dedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) { // Si B2 es mayor que 0.7, el resultado serÃ¡ 1.
							calcanti = 1.0;
						}

						cantidad = calcanti * dedic;
						valorUnitario = cantidad * 12;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double calcanti = 0.0;
						Double dedic = 0.0;

						if (b2 < 0.01) {
							dedic = 0.125;
						}
						if (b2 < 0.09) {
							dedic = 0.25;
						}
						if (b2 < 0.7) {
							dedic = 0.5;
						} else if (b2 > 0.7) { // Nota: Se asegura que sea > 0.7.
							dedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) { // Si B2 es mayor que 0.7, el resultado serÃ¡ 1.
							calcanti = 1.0;
						}

						cantidad = calcanti * dedic;
						valorUnitario = cantidad * 12;

					}

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						cantidad = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));
						valorUnitario = cantidad * 12;
					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.01 * 86400;
						} else if (b2 > 0.7) { // Para el caso de B2 > 0.7.
							cantidad = 0.02 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) { // Si B2 > 0.7
							cantidad = 0.045 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 1.0;
						}
						if (b2 < 0.09) {
							cantidad = 2.0;
						}
						if (b2 < 0.7) {
							cantidad = 3.0;
						} else if (b2 > 0.7) { // Para el caso de B2 > 0.7 o igual a 0.7
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.25;
						} else if (b2 > 0.7) { // Si B2 > 0.7
							cantidad = 1.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.25;
						} else if (b2 > 0.7) { // Si B2 > 0.7
							cantidad = 1.0;
						}
						valorUnitario = cantidad * 12;

					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 1.0;
						}
						if (b2 < 0.7) {
							cantidad = 2.0;
						} else if (b2 > 0.7) { // Si B2 > 0.7
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						} else if (b2 > 0.7) { // Si B2 > 0.7
							cantidad = 1.0;
						}

						valorUnitario = cantidad * 12;
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
						valorUnitario = cantidad * 12;
					}

					// Mantenimiento equipos de aeraciÃ³n

					if (data.getCodigo().equals("Tal6.47")) {

						cantidad = 0.0;
					}

					// Mantenimiento equipos de distribuciÃ³n filtro percolador
					if (data.getCodigo().equals("Tal6.48") && b13 != null) {

						cantidad = b13;
					}

//			Mantemiento equipos barrelodos															
					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					// alcantarillado
					if (data.getCodigo().equals("Tal6.50")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo agua cruda

					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo agua tratada recirculaciÃ³n

					if (data.getCodigo().equals("Tal6.52") && b6 != null) {

						cantidad = (b6) * 9.8 * 15 * 24 / (0.75 * 0.9);
						valorUnitario = cantidad * 12;
					}

					// EnergÃ­a brazo distribuidor
					if (data.getCodigo().equals("Tal6.53") && b2 != null) {

						cantidad = (b2) * 9.8 * 2 * 24 / (0.75 * 0.9);
						valorUnitario = cantidad * 12;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					dataDetalle.add(dto);

				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}
					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
					txtsubtotalRecursos.setValue(subTotalRecursos);
					txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
					subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
					totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
					txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
				}

			}
		}

	}

	public void cargarRecursos_sedi_secundario() throws Exception {

	}

	public void cargarRecursos_Colectores_Secun() throws Exception {

		// VARIABLES COLECTORES
		Double profundidadInicalcolec = FacesUtils.checkDouble(txtLcolectoresProfundidadInicialColectorFinal);

		Double longitudBajoagua = FacesUtils.checkDouble(txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua);
		Double AnchoExcavacion = FacesUtils.checkDouble(txtLcolectoresAnchoDeLaExcavacion);
		Double profunidadLLEgada = FacesUtils.checkDouble(txtLcolectoresProfundidadDeLlegada);
		Double excavacionSeco = FacesUtils.checkDouble(txtLcolectoresPorcDeLongitudDeExcavacionEnSeco);
		Double FranjaTuberia = FacesUtils.checkDouble(txtLcolectoresFranjaTuberia);
		Double longitudEntibado = FacesUtils.checkDouble(txtLcolectoresLongitudDeEntibado);
		Double diasbombeo = FacesUtils.checkDouble(txtLcolectoresDiasDeBombeoDeAgua);

		// Dato proveniente de base de datos
		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		if (b2 != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {
				/*
				 * b2Ante = lista.get(0).getCaudalMaximoMensual(); b2 = b2Ante/1000; b7 =
				 * lista.get(0).getDdNumeroDeHabitantesPorVivienda(); b8 =
				 * lista.get(0).getCddDotacionNeta(); c96 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); c70 = lista.get(0).getCdaSstmgl();
				 * c68 = lista.get(0).getCdaDqomlg(); c95 =
				 * FacesUtils.checkDouble(txtRmRemocionCqoporcen); c65 =
				 * lista.get(0).getCaudalMaximoMensual(); c97 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); Double b5Parte1 =
				 * (c65*(c97*c70*86400/1000000)); Double b5Parte2 = (c96*c68*c65*84600/1000000);
				 * Double b5parte3 = (1020*0.08); b5 = (b5Parte1 + 0.1 * b5Parte2)/ b5parte3;
				 */
			}
		}
		//
		Double arearequerida = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);
		Double maderapua = 0.0;
		Double camara1525 = FacesUtils.checkDouble(txtLcolectoresCamaras1525);
		Double camaras2535 = FacesUtils.checkDouble(txtLcolectoresCamaras2535);
		Double camaras3545 = FacesUtils.checkDouble(txtLcolectoresCamarasDe3540);
		Double camaras45 = FacesUtils.checkDouble(txtLcolectoresCamrasDeMayor45);
		Double DiametrocomercialSeleccionado = FacesUtils.checkDouble(txtLcolectoresDiametroComercialSeleccionado);
		Double distanciaFinalPlanta = FacesUtils.checkDouble(txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta);
		////////////

		Double caudalCadaR = b2Ante / numeroUnidades;
		Long companiaId = Long.parseLong(getCompaniaIdSession());

		// ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);

		// Guardan variables para las operaciones

		Double excavacionagua = 0.0;
		Double excavacionseco = 0.0;
		Double gravilla = 0.0;
		Double material90por = 0.0;
		Double retirositio = 0.0;

		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;
		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {
			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunicolectores() != null) {
						valorUnitario = data.getValorunicolectores().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// Relleno con material del sitio compactado al 90% PM

					if (data.getCodigo().equals("Tal1.02") && distanciaFinalPlanta != null && AnchoExcavacion != null
							&& FranjaTuberia != null) {

						cantidad = 0.25 * AnchoExcavacion * distanciaFinalPlanta + FranjaTuberia / 2;
						material90por = cantidad;
					}

					// Excavacion mecÃ¡nica bajo agua

					if (data.getCodigo().equals("Tal6.87") && profundidadInicalcolec != null
							&& profunidadLLEgada != null && distanciaFinalPlanta != null && AnchoExcavacion != null
							&& longitudBajoagua != null) {

						cantidad = (profundidadInicalcolec + profunidadLLEgada) * distanciaFinalPlanta * AnchoExcavacion
								* longitudBajoagua / 200;
						excavacionagua = cantidad;

					}
					// ExcavaciÃ³n mecÃ¡nica seco

					if (data.getCodigo().equals("Tal6.88") && profundidadInicalcolec != null
							&& profunidadLLEgada != null && distanciaFinalPlanta != null && AnchoExcavacion != null
							&& excavacionSeco != null) {

						cantidad = (profundidadInicalcolec + profunidadLLEgada) * distanciaFinalPlanta * AnchoExcavacion
								* excavacionSeco / 200;
						excavacionseco = cantidad;
					}

					// CimentaciÃ³n gravilla

					if (data.getCodigo().equals("Tal6.89") && AnchoExcavacion != null && distanciaFinalPlanta != null
							&& FranjaTuberia != null) {

						cantidad = 0.15 * AnchoExcavacion * distanciaFinalPlanta + FranjaTuberia / 2;
						gravilla = cantidad;
					}

					// entibado

					if (data.getCodigo().equals("Tal6.90") && profunidadLLEgada != null && longitudEntibado != null) {

						cantidad = (2.5 + profunidadLLEgada) * longitudEntibado;

					}

					// Bombeo de agua excavaciÃ³n

					if (data.getCodigo().equals("Tal6.91") && diasbombeo != null) {

						cantidad = diasbombeo;
					}

					// camaras 1.5-2.5

					if (data.getCodigo().equals("Tal6.97") && camara1525 != null) {

						cantidad = Math.floor(camara1525) + 1;

					}
					// camaras 2.5-3.5

					if (data.getCodigo().equals("Tal6.98") && camaras2535 != null) {

						cantidad = Math.floor(camaras2535);
						;

					}

					// camaras 3.5-4.5

					if (data.getCodigo().equals("Tal6.99") && camaras3545 != null) {

						cantidad = Math.floor(camaras3545);

					}

					// retiro sobrantes

					if (data.getCodigo().equals("Tal6.77") && excavacionagua != null && excavacionseco != null
							&& retirositio != null && gravilla != null && material90por != null) {

						cantidad = (excavacionagua + excavacionseco) * 1.1 - (retirositio + gravilla + material90por);

					}

					// TUBERIAS
					if (data.getCodigo().equals("Tal7.01") && DiametrocomercialSeleccionado != null
							&& distanciaFinalPlanta != null) {

						if (DiametrocomercialSeleccionado <= 0.099) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 31498.0;

						}
						if (DiametrocomercialSeleccionado > 0.099 && DiametrocomercialSeleccionado <= 0.145) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 72599.0;

						}
						if (DiametrocomercialSeleccionado < 0.145 && DiametrocomercialSeleccionado <= 0.182) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 88319.0;

						}
						if (DiametrocomercialSeleccionado > 0.182 && DiametrocomercialSeleccionado <= 0.227) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 95912.0;

						}
						if (DiametrocomercialSeleccionado > 0.227 && DiametrocomercialSeleccionado <= 0.284) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 186913.0;

						}
						if (DiametrocomercialSeleccionado > 0.284 && DiametrocomercialSeleccionado <= 0.327) {

							cantidad = distanciaFinalPlanta;
							valorUnitario = 0.0;

						}
						if (DiametrocomercialSeleccionado > 0.327 && DiametrocomercialSeleccionado <= 0.362) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 236921.0;

						}
						if (DiametrocomercialSeleccionado > 0.362 && DiametrocomercialSeleccionado <= 0.407) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 3760742.0;

						}
						if (DiametrocomercialSeleccionado > 0.407 && DiametrocomercialSeleccionado <= 0.452) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 458112.0;

						}
						if (DiametrocomercialSeleccionado > 0.452 && DiametrocomercialSeleccionado <= 0.595) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 567404.0;

						}
						if (DiametrocomercialSeleccionado > 0.595 && DiametrocomercialSeleccionado <= 0.67) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 663565.0;

						}
						if (DiametrocomercialSeleccionado > 0.67 && DiametrocomercialSeleccionado <= 0.747) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 822558.0;

						}
						if (DiametrocomercialSeleccionado > 0.747 && DiametrocomercialSeleccionado <= 0.824) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 929562.0;

						}
						if (DiametrocomercialSeleccionado > 0.824 && DiametrocomercialSeleccionado <= 0.9) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 1050485.0;

						}
						if (DiametrocomercialSeleccionado > 0.9 && DiametrocomercialSeleccionado <= 0.9776) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 1187138.0;

						}
						if (DiametrocomercialSeleccionado > 0.9776 && DiametrocomercialSeleccionado <= 1.054) {
							cantidad = distanciaFinalPlanta;
							valorUnitario = 1341568.0;

						}
					}

					// Relleno con material del sitio -- D36-(D39+D41+C27)+D37

					if (data.getCodigo().equals("Tal7.02") && excavacionagua != null && excavacionseco != null
							&& gravilla != null && material90por != null && FranjaTuberia != null) {

						cantidad = excavacionagua - (gravilla + material90por + FranjaTuberia) + excavacionseco;
						retirositio = cantidad;
					}

					// camaras<4.5
					if (data.getCodigo().equals("Tal7.03") && camaras45 != null) {

						cantidad = Math.floor(camaras45);

					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					dataDetalle.add(dto);
					;

				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}
					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
					txtsubtotalRecursos.setValue(subTotalRecursos);
					txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
					subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
					totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
					txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
				}

			}
		}

	}

	public void cargarRecursos_Biodigestor() throws Exception {

		// Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidades);
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double AnchoMUnidad = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);
		Double LongitudMUnidad = FacesUtils.checkDouble(txtTbiodigestorLongitudMUnidad);
		Double AlturaDeExcavacionM = FacesUtils.checkDouble(txtTbiodigestorAlturaDeExcavacionM);
		Double b35 = FacesUtils.checkDouble(txtTbiodigestorLongitudM);
		Double b36 = FacesUtils.checkDouble(txtTbiodigestorAnchoM);
		Double b39 = FacesUtils.checkDouble(txtTbiodigestorEspesorDeMurosM);
		Double b40 = FacesUtils.checkDouble(txtTbiodigestorEspesorLosaM);
		Double b37 = FacesUtils.checkDouble(txtTbiodigestorEspesorLosaM);
		Double b34 = FacesUtils.checkDouble(txtTbiodigestorLongitudMUnidad);
		Double b17 = FacesUtils.checkDouble(txtTbiodigestorNumeroDeUnidades);
		Double b5 = FacesUtils.checkDouble(txtTbiodigestorQLS);
		Double a46 = FacesUtils.checkDouble(txtTbiodigestorCalculoDeArea);
		Double b33 = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);
		Double Unidades = FacesUtils.checkDouble(txtTbiodigestorNumeroDeUnidades);
		// variables calculadas
		Double d54 = 0.0;
		Double D56 = 0.0;
		Double d59 = 0.0;
		Double d58 = 0.0;
		Double d67 = 0.0;
		Double d72 = 0.0;
		Double d78 = 0.0;
		Double d55 = 0.0;
		Double numeroDeUnidad = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double b2 = 0.0;
		Double b2ante = 0.0;
		Double numeroUnidades = 0.0;
		Double b19 = 0.0;
		Double b23 = 0.0;
		Double b5OyM = 0.0;
		if (b2 != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {

				b2ante = FacesUtils.checkDouble(txtTbiodigestorQLS);
				b2 = b2ante / 1000;
				numeroUnidades = lista.get(0).getDdcNumeroDeUnidades();
				b19 = FacesUtils.checkDouble(txtTbiodigestorSprimarioProduccionDeLodosKgDia);
				b23 = FacesUtils.checkDouble(txtTbiodigestorSsecundarioProduccionDeLodosKgDia);
				b5OyM = (b19 + b23) / (1020 * 0.04);

			}
		}

		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);
				dataDetalle = null;
			}
		} else {

			listaRecursosTtagua = null;

			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");

			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunibiodigestor() != null) {
						valorUnitario = data.getValorunibiodigestor().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// ExcavaciÃ³n a maquina hasta la profundidad requerida

					if (data.getCodigo().equals("Tal1.01") && AnchoMUnidad != null && LongitudMUnidad != null
							&& AlturaDeExcavacionM != null) {

						Double resultado = AnchoMUnidad * LongitudMUnidad * AlturaDeExcavacionM * 1.5;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
						d54 = resultadoRedon;

					}
					// Relleno con material seleccionado del sitio compactado al 90% PM

					if (data.getCodigo().equals("Tal1.02") && d54 != null) {

						Double resultado = 0.22 * d54;

						Double resultadoRedOM = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedOM;
						d55 = resultadoRedOM;
					}

					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM

					if (data.getCodigo().equals("Tal1.04") && b35 != null && b36 != null && b39 != null) {

						Double resultado = (0.3 / 3)
								* (((b35 + (2 * b39) + 1.2 + (1.16 * 0.3)) * (b36 + (2 * b39) + 1.2 + (1.16 * 0.3)))
										+ ((b35 + (2 * b39) + 1.2) * (b36 + (2 * b39) + 1.2))
										+ Math.pow(((b35 + (2 * b39) + 1.2 + (1.16 * 0.3))
												* (b36 + (2 * b39) + 1.2 + (1.16 * 0.3)))
												* ((b35 + (2 * b39) + 1.2) * (b36 + (2 * b39) + 1.2)), 0.5));

						Double resultadoRedonn = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedonn;
						D56 = resultadoRedonn;

					}
					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && b35 != null && b36 != null && b39 != null
							&& D56 != null) {

						Double resultado = ((0.35 / 3)
								* (((b35 + (2 * b39) + 1.2 + (1.16 * 0.35)) * (b36 + (2 * b39) + 1.2 + (1.16 * 0.35)))
										+ ((b35 + (2 * b39) + 1.2) * (b36 + (2 * b39) + 1.2))
										+ Math.pow(((b35 + (2 * b39) + 1.2 + (1.16 * 0.35))
												* (b36 + (2 * b39) + 1.2 + (1.16 * 0.35)))
												* ((b35 + (2 * b39) + 1.2) * (b36 + (2 * b39) + 1.2)), 0.5)))
								- D56;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// Suministro y vaciado de concreto estructural 4000 Psi . LOSAS

					if (data.getCodigo().equals("Tal1.06") && b35 != null && b36 != null && b40 != null) {

						Double resultado = b36 * b35 * b40;

						Double resultadoRedoN = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedoN;
						d58 = resultadoRedoN;
					}

					// Suministro y vaciado de concreto estructural 4000 Psi . MUROS

					if (data.getCodigo().equals("Tal1.07") && b35 != null && b36 != null && b39 != null
							&& b37 != null) {

						Double resultado = (((b35 + (2 * b39)) * (b36 + (2 * b39)) * (b39 + 0.05))
								+ (2 * ((b37 * (b35 + (2 * b39)) * b39))));

						Double resultadoRedonnn = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedonnn;
						d59 = resultadoRedonnn;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo

					if (data.getCodigo().equals("Tal1.08") && d59 != null && d58 != null) {

						Double resultado = 100 * (d59 + d58);

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && b35 != null && b36 != null && b37 != null) {

						Double resultado = ((2 * (b35 + b36)) * (b37));

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// Juntas de contrucciÃ³n

					if (data.getCodigo().equals("Tal1.10") && b34 != null) {

						Double resultado = 3 * 4 * b34;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "

					if (data.getCodigo().equals("Tal1.14") && b35 != null) {

						Double resultado = 4 * b35;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15")) {

						Double resultado = 1.0;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// tuberia de 8
					if (data.getCodigo().equals("Tal2.01") && b35 != null) {

						Double resultado = 2.5 * b35;

						Double resultadoRedonN = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedonN;
						d67 = resultadoRedonN;
					}
					// tuberia de 10
					if (data.getCodigo().equals("Tal2.02") && d67 != null) {

						Double resultado = 3 * d67;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// vertedero de vidrio
					if (data.getCodigo().equals("Tal6.70") && b35 != null) {
						Double resultado = b35;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;

					}

					// Espesador de lodos

					if (data.getCodigo().equals("Tal6.63") && b5 != null && b17 != null) {
						Double resultado = b5 / (850 * b17);

						Double resultadoRedOn = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedOn;
						d72 = resultadoRedOn;
					}
					// Suministro e instalaciÃ³n de equipos interior del biodigestor

					if (data.getCodigo().equals("Tal6.62") && d72 != null) {
						Double resultado = d72;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}
					// manejo biogas
					if (data.getCodigo().equals("Tal6.82") && d72 != null) {
						Double resultado = d72;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// maderas puas
					if (data.getCodigo().equals("Tal6.76") && a46 != null) {
						Double resultado = Math.pow(a46, 0.5) * 4;

						Double resultadoRedonNN = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedonNN;
						d78 = resultadoRedonNN;
					}

					// via interna
					if (data.getCodigo().equals("Tal4.07") && d78 != null) {
						Double resultado = d78 / 1000;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// empradizacion
					if (data.getCodigo().equals("Tal4.05") && a46 != null && b33 != null && b34 != null) {
						Double resultado = a46 - b33 * b34;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// retiro de sobrantes
					if (data.getCodigo().equals("Tal6.77") && d54 != null && d55 != null) {
						Double resultado = d54 - d55;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// andenes
					if (data.getCodigo().equals("Tal4.06") && b35 != null) {
						Double resultado = 4 * b35 * 1.5;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// sistema de agitacion
					if (data.getCodigo().equals("Tal6.81") && d72 != null) {
						Double resultado = d72;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}
					// unidad operaciones electricas
					if (data.getCodigo().equals("Tal4.03")) {
						Double resultado = 1.0;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}
					// akumbrado externo
					if (data.getCodigo().equals("Tal5.01") && d78 != null) {
						Double resultado = d78;

						Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
						cantidad = resultadoRedon;
					}

					// Comienzo de OyM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33")) {

						cantidad = 0.0 * 1;

					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34")) {

						cantidad = 0.0;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35")) {

						cantidad = 0.0 * 1;

					}

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36")) {

						cantidad = 0.0;

					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37")) {

						cantidad = 0.0;

					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38")) {

						cantidad = 0.0;

					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39")) {

						cantidad = 0.0;

					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.0;
						}
						if (b2 < 0.09) {
							cantidad = 0.0;
						}
						if (b2 < 0.7) {
							cantidad = 0.125;
						}
						if (b2 > 0.7) {
							cantidad = 0.25;
						}

					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.0;
						}
						if (b2 < 0.09) {
							cantidad = 0.0;
						}
						if (b2 < 0.7) {
							cantidad = 0.125;
						}
						if (b2 > 0.7) {
							cantidad = 0.25;
						}

					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.0;
						}
						if (b2 < 0.09) {
							cantidad = 0.0;
						}
						if (b2 < 0.7) {
							cantidad = 0.125;
						}
						if (b2 > 0.7) {
							cantidad = 0.25;
						}
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.0;
						}
						if (b2 < 0.09) {
							cantidad = 0.0;
						}
						if (b2 < 0.7) {
							cantidad = 0.0;
						}
						if (b2 > 0.7) {
							cantidad = 0.125;
						}
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44")) {

						cantidad = 1.0;
					}

					// Mantenimiento equipos de aeraciÃ³n

					if (data.getCodigo().equals("Tal6.47")) {

						cantidad = 0.0;
					}

					// Mantenimiento equipos de distribuciÃ³n filtro percolador
					if (data.getCodigo().equals("Tal6.48")) {

						cantidad = 0.0;
					}

					// Mantemiento equipos barrelodos
					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo agua cruda

					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

//	EnergÃ­a bombeo agua tratada recirculaciÃ³n

					if (data.getCodigo().equals("Tal6.52") && numeroUnidades != null) {

						cantidad = numeroUnidades;
					}

//EnergÃ­a brazo distribuidor

					if (data.getCodigo().equals("Tal6.53")) {

						cantidad = 0.0;
					}

					// EnergÃ­a bombeo lodos

					if (data.getCodigo().equals("Tal6.54") && b5OyM != null) {

						Double c60 = b5OyM / (3600 * 4);

						cantidad = (c60) * 10.2 * 12 * 4 / (0.5 * 0.5);
					}

					// Retiro de lodos primarios lagunas

					if (data.getCodigo().equals("Tal6.56")) {

						cantidad = 0.0;
					}

					// Transporte de lodos sitio final

					if (data.getCodigo().equals("Tal6.57")) {

						cantidad = 0.0;
					}

					// Transporte de material podado
					if (data.getCodigo().equals("Tal6.58")) {

						cantidad = 0.0;
					}

					// Mantenimiento espesador/aÃ±o
					if (data.getCodigo().equals("Tal7.04") && Unidades != null) {

						cantidad = Unidades;
					}

					// Mantenimiento equipo interior biodigestor

					if (data.getCodigo().equals("Tal7.05") && Unidades != null) {

						cantidad = Unidades;
					}

					// EnergÃ­a equipo interior biodigestor

					if (data.getCodigo().equals("Tal7.06") && b5OyM != null) {

						cantidad = (b5OyM) * 10.2 * 12 * 4 / (3600 * 0.5 * 0.5);
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					dataDetalle.add(dto);
					Double subTotalRecursos = 0.0;
					Double subTotalOM = 0.0;
					if (dataDetalle != null && dataDetalle.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
							if (dataDet.getTipoRecurso().equals("INVERSION")) {
								subTotalRecursos += dataDet.getValorTotal();
							}
							if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
								subTotalOM += dataDet.getValorTotal();
							}

						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtsubtotalOM.setValue(subTotalOM);
						txtsubtotalRecursos.setValue(subTotalRecursos);
						txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
						txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}
	}

	public void cargarRecursos_filtro_anaerobio() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu
		Double anchoAnaerobios = FacesUtils.checkDouble(txtAncho);
		Double largoAnaerobios = FacesUtils.checkDouble(txtLargo);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtNumeroUnidesfilAnaerobio);
		Double calculoArea = calculoAreafinal;
		Double alturaDeExca = FacesUtils.checkDouble(txtAlturaDeExcavacionM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtEspesorDeMurosM);
		Double espesorDeLosaInte = FacesUtils.checkDouble(txtEspesorDeLosaInferiorM);
		Double espesorDeLosaSupe = FacesUtils.checkDouble(txtEspesorDeLosaSuperiorM);
		Double alturaTotal = FacesUtils.checkDouble(txtAlturaTotalM);
		Double volumenDeMaterialReque = FacesUtils.checkDouble(txtVolumenDeMaterialRequerido);
		Double caudalMedioLs = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);
		Double lienderos = FacesUtils.checkDouble(txtlienderos);
		Double Filtrom2 = FacesUtils.checkDouble(txtAreaDelFiltroM2);
		// calculados
		Double maderas = 0.0;
		Double excavacionAMaquinaHastaProfunReque = 0.0;
		Double rellenoConMaterialSeleSitioCompac90Por = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaInferior = 0.0;
		Double SuministroVaciadoConcretoEstructural4000PsiLosaSupe = 0.0;
		Double SuministroVaciadOConcretoEstructural4000PsiMuros = 0.0;

		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;

		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		if (b2 != null && numeroUnidades != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {
				b2Ante = FacesUtils.checkDouble(txtFmdCalcu);
				b2 = b2Ante / 1000;
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();

				// =(LAAT!C65*(LAAT!C97*LAAT!C70*86400/1000000)+0,1*(LAAT!C96*LAAT!C68*LAAT!C65*86400/1000000))/(1020*0,08)
				// (UASB!C65*(UASB!C86*UASB!C70*86400/1000000)+0,2*(UASB!C85*UASB!C34*UASB!C65*86400/1000000))/(1020*0,04)
			}
		}
		if (dataDetalle2 != null && dataDetalle2.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle2) {
				dataDetalle2.remove(data);

			}
			dataDetalle2 = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle2 == null || dataDetalle2.size() == 0) {
						dataDetalle2 = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}
					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunianaerobios() != null) {
						valorUnitario = data.getValorunianaerobios().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// OBRA

					// ExcavaciÃ³n a maquina hasta la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && anchoAnaerobios != null && largoAnaerobios != null
							&& alturaDeExca != null) {

						cantidad = (anchoAnaerobios + 0.5) * (largoAnaerobios + 0.5) * alturaDeExca;
						excavacionAMaquinaHastaProfunReque = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado al 90% PM
					if (data.getCodigo().equals("Tal1.02") && excavacionAMaquinaHastaProfunReque != null) {

						cantidad = 0.12 * excavacionAMaquinaHastaProfunReque;
						rellenoConMaterialSeleSitioCompac90Por = cantidad;
					}

					// Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("Tal1.03") && excavacionAMaquinaHastaProfunReque != null
							&& rellenoConMaterialSeleSitioCompac90Por != null) {

						cantidad = (excavacionAMaquinaHastaProfunReque - rellenoConMaterialSeleSitioCompac90Por) / 0.9;

					}

					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && excavacionAMaquinaHastaProfunReque != null
							&& alturaDeExca != null) {

						cantidad = 0.2 * excavacionAMaquinaHastaProfunReque / alturaDeExca;

					}

					// Suministro y vaciado de concreto simple para solado
					if (data.getCodigo().equals("Tal1.05") && espesorDeMuros != null && anchoAnaerobios != null
							&& largoAnaerobios != null && numeroDeUnidad != null) {

						Double d32 = anchoAnaerobios;
						Double d33 = largoAnaerobios;
						Double d21 = numeroDeUnidad;
						Double d49 = espesorDeMuros;
						cantidad = 0.5 * ((d32 * d21 / 2 + d49 * d21 / 2) * (d33 + 2 * d49));

					}

					// Suministro y vaciado de concreto estructural 4000 Psi Losa inferior
					if (data.getCodigo().equals("Tal1.06") && espesorDeLosaInte != null && anchoAnaerobios != null
							&& largoAnaerobios != null && espesorDeMuros != null) {

						cantidad = (anchoAnaerobios + 2 * espesorDeMuros) * (largoAnaerobios + 2 * espesorDeMuros)
								* espesorDeLosaInte;
						SuministroVaciadoConcretoEstructural4000PsiLosaInferior = cantidad;
					}

					// Suministro y vaciado de concreto estructural 4000 Psi Muros
					if (data.getCodigo().equals("Tal1.07") && alturaTotal != null && anchoAnaerobios != null
							&& largoAnaerobios != null && espesorDeMuros != null) {

						cantidad = (alturaTotal * (2 * (anchoAnaerobios + 2 * espesorDeMuros)
								+ 2 * (largoAnaerobios + 2 * espesorDeMuros)) * espesorDeMuros);
						SuministroVaciadOConcretoEstructural4000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural4000PsiLosaInferior != null
							&& SuministroVaciadOConcretoEstructural4000PsiMuros != null
							&& SuministroVaciadoConcretoEstructural4000PsiLosaSupe != null) {

						cantidad = 110 * (SuministroVaciadoConcretoEstructural4000PsiLosaInferior
								+ SuministroVaciadOConcretoEstructural4000PsiMuros
								+ SuministroVaciadoConcretoEstructural4000PsiLosaSupe);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.
					if (data.getCodigo().equals("Tal1.09")
							&& SuministroVaciadoConcretoEstructural4000PsiLosaInferior != null) {

						cantidad = SuministroVaciadoConcretoEstructural4000PsiLosaInferior * 0.25;

					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "

					if (data.getCodigo().equals("Tal1.14") && anchoAnaerobios != null) {

						cantidad = anchoAnaerobios * 4;

					}

					// Suministro e instalaciÃ³n de material filtrante

					if (data.getCodigo().equals("Tal6.72") && volumenDeMaterialReque != null) {

						cantidad = volumenDeMaterialReque;

					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15") && alturaTotal != null) {

						cantidad = alturaTotal;

					}

					// Obra hidrosanitaria

					// Vertedero fibra de vidrio recolector
					if (data.getCodigo().equals("Tal6.70") && anchoAnaerobios != null && largoAnaerobios != null) {

						cantidad = (anchoAnaerobios / 1) * largoAnaerobios;

					}

					// TuberÃ­a de alimentaciÃ³n 8"
					if (data.getCodigo().equals("Tal2.01") && anchoAnaerobios != null) {

						cantidad = anchoAnaerobios;

					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada
					if (data.getCodigo().equals("Tal2.02") && largoAnaerobios != null) {

						cantidad = 3 * largoAnaerobios;

					}

					// OBRA ARQUITECTÃ“NICA

					// juntas de construccion
					if (data.getCodigo().equals("Tal1.10") && espesorDeMuros != null && alturaTotal != null
							&& SuministroVaciadOConcretoEstructural4000PsiMuros != null) {

						cantidad = 2
								* (SuministroVaciadOConcretoEstructural4000PsiMuros / (espesorDeMuros * alturaTotal));

					}

					// Cerramiento
					if (data.getCodigo().equals("Tal4.04") && calculoArea != null) {

						cantidad = 4.0 * Math.pow(calculoArea, 0.5);

					}

					// maderas puas
					if (data.getCodigo().equals("Tal6.76") && lienderos != null && anchoAnaerobios != null
							&& largoAnaerobios != null) {

						Double CalculoArea = ((anchoAnaerobios + lienderos) * (largoAnaerobios + lienderos));

						cantidad = Math.pow(CalculoArea, 0.5) * 4;
						maderas = cantidad;

					}
					// EmpradizaciÃ³n
					if (data.getCodigo().equals("Tal4.05") && lienderos != null && anchoAnaerobios != null
							&& Filtrom2 != null) {

						cantidad = Math.pow((anchoAnaerobios + lienderos), 2) - Filtrom2;

					}

					// via interna
					if (data.getCodigo().equals("Tal4.07") && maderas != null) {

						cantidad = maderas * 4 * 1.5 / 1000;

					}

					// ANDENES
					if (data.getCodigo().equals("Tal4.06") && maderas != null) {

						cantidad = maderas;

					}
					// obra electrica

					// unidad de operaciones

					if (data.getCodigo().equals("Tal4.03")) {

						cantidad = 0.0;

					}

					// Alumbrado externo

					if (data.getCodigo().equals("Tal5.01") && maderas != null) {

						cantidad = maderas;

					}

					// Comienzo de OyM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {

						Double calcanti = 0.0;
						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						} else if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = calcanti * caldedic;

						valorUnitario = cantidad * 12;

					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double calcanti = 0.0;
						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						} else if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = calcanti * caldedic;

						valorUnitario = cantidad * 12;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double calcanti = 0.0;
						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						} else if (b2 > 0.7) {
							caldedic = 0.5;
						}

						if (b2 < 0.01) {
							calcanti = 0.125;
						}
						if (b2 < 0.09) {
							calcanti = 0.25;
						}
						if (b2 < 0.7) {
							calcanti = 0.5;
						} else if (b2 > 0.7) {
							calcanti = 1.0;
						}

						cantidad = calcanti * caldedic;

						valorUnitario = cantidad * 12;

					}

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						cantidad = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));

						valorUnitario = cantidad * 12;
					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.01 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.02 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {
						if (b2 < 0.01) {
							cantidad = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.045 * b2 * 86400;
						}
						valorUnitario = cantidad * 12;
					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 1.0;
						}
						if (b2 < 0.09) {
							cantidad = 2.0;
						}
						if (b2 < 0.7) {
							cantidad = 3.0;
						} else if (b2 > 0.7) {
							cantidad = 3.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40")) {

						cantidad = 0.0;

					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41")) {

						cantidad = 0.0;

					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 1.0;
						}
						if (b2 < 0.7) {
							cantidad = 1.0;
						}
						if (b2 > 0.7) {
							cantidad = 2.0;
						}
						valorUnitario = cantidad * 12;
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						} else if (b2 > 0.7) {
							cantidad = 1.0;
						}

						valorUnitario = cantidad * 12;
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
						valorUnitario = cantidad * 12;
					}

					// =(B6)*$C$53*$C$50*C54/($C$51*$C$52)
					// EnergÃ­a bombeo agua tratada recirculaciÃ³n

					if (data.getCodigo().equals("Tal6.52")) {

						cantidad = (0) * 9.8 * 15 * 24 / (0.75 * 0.9);
						valorUnitario = cantidad * 12;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}
					Double subTotalRecursos = 0.0;
					if (dataDetalle2 != null && dataDetalle2.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle2) {
							subTotalRecursos += dataDet.getValorTotal();

						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtsubtotalRecursosSecun.setValue(subTotalRecursos);
						txtsubtotalCostoOcvSecun.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(txtsubtotalCostoOcvSecun);
						txtsubtotalCostoOcvAdministracionSecun.setValue(subtotalCostoOcv * 0.1);
						subtotalCostoOcvAdministracion = FacesUtils.checkDouble(txtsubtotalCostoOcvAdministracionSecun);
						txtsubtotalCostoOcvImprevistosSecun.setValue(subtotalCostoOcv * 0.07);
						subtotalCostoOcvImprevistos = FacesUtils.checkDouble(txtsubtotalCostoOcvImprevistosSecun);
						txtsubtotalCostoOcvUtilidadSecun.setValue(subtotalCostoOcv * 0.08);
						subtotalCostoOcvUtilidad = FacesUtils.checkDouble(txtsubtotalCostoOcvUtilidad);
						txtsubtotalCostoOcvIvaSobreUtilidadSecun.setValue(subtotalCostoOcvUtilidad * 0.16);
						subtotalCostoOcvIvaSobreUtilidad = FacesUtils
								.checkDouble(txtsubtotalCostoOcvIvaSobreUtilidadSecun);
						txtsubtotalCostoOcvIvaEquiposSecun.setValue(0.0);
						subtotalCostoOcvIvaEquipos = FacesUtils.checkDouble(txtsubtotalCostoOcvIvaEquipos);
						txttotalCostoOcvPrimerAnioSecun.setValue(subtotalCostoOcv + subtotalCostoOcvAdministracion
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(txttotalCostoOcvPrimerAnioSecun);
						txttotalCostoOcvPrimerProyectadoSecun.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}

	}

	public void cargarRecursosSedi() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double c60 = 0.0;
		Double c80 = 0.0;
		if (b2 != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {

				b2Ante = FacesUtils.checkDouble(txtCalsediCaudalPorUnidad);
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				b2 = b2Ante / 1000;
				c60 = FacesUtils.checkDouble(txtCcddSstAfluenteKgdiaunificacion);
				c80 = FacesUtils.checkDouble(txtCalsediRemsst);
				b5 = c60 * c80 / (1020 * 0.04);

				/*
				 * b2Ante = lista.get(0).getCaudalMaximoMensual(); b2 = b2Ante/1000; b7 =
				 * lista.get(0).getDdNumeroDeHabitantesPorVivienda(); b8 =
				 * lista.get(0).getCddDotacionNeta(); c96 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); c70 = lista.get(0).getCdaSstmgl();
				 * c68 = lista.get(0).getCdaDqomlg(); c95 =
				 * FacesUtils.checkDouble(txtRmRemocionCqoporcen); c65 =
				 * lista.get(0).getCaudalMaximoMensual(); c97 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); Double b5Parte1 =
				 * (c65*(c97*c70*86400/1000000)); Double b5Parte2 = (c96*c68*c65*84600/1000000);
				 * Double b5parte3 = (1020*0.08); b5 = (b5Parte1 + 0.1 * b5Parte2)/ b5parte3;
				 */

			}
		}

		Double profundidadExca = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);

		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);

		Double espesorDeMuros = FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM);
		Double largoZonaMez = FacesUtils.checkDouble(txtDzmLargom);

		Double largoTotalConAnchoCalculado = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);

		Double factorMM = b2;
		//
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double largoTotalAsumidoSedi = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		Double anchoZonaMezcla = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		Double profunZonaSedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double anchoLagu = FacesUtils.checkDouble(txtUasbdimenAnchoM);
		Double largoM = FacesUtils.checkDouble(txtUasbdimenLargoM);
		// ingresados por el usuario

		Double diametroM = FacesUtils.checkDouble(txtDscsediDiametroM);
		Double numeroDeUnidad = FacesUtils.checkDouble(txtsediNumerodeunidades);
		Double espesorDelosa = FacesUtils.checkDouble(txtDscsediEspesorLosaM);
		Double CaudalmedioLs = FacesUtils.checkDouble(txtUasbdatosCaudalMedioLs);
		Double alturaUtil = FacesUtils.checkDouble(txtDscsediAlturaUtil);
		Double espesorDemuros = FacesUtils.checkDouble(txtDscsediEspesorDeMurosM);
		Double alturaTotal = FacesUtils.checkDouble(txtDscsediAlturaTotalM);
		Double c27 = FacesUtils.checkDouble(txtCddQmedioLsunificacion);
		Double distanciaLinderos = FacesUtils.checkDouble(txtDistanciaLinderosParaAreaUnificado);

		Double caudalUnidad = FacesUtils.checkDouble(txtCalsediCaudalPorUnidad);

		// Guardan variables para las operaciones

		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;

		///
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;
		Double Tal68 = 0.0;

		Double l1m = FacesUtils.checkDouble(txtDscsediL1M);
		Double alturaExcavacion = FacesUtils.checkDouble(txtDscsediAlturaDeExcavacionM);

		Double diametro = FacesUtils.checkDouble(txtDscsediDiametroM);

		Double calculoArea = calculoAreafinal;

		// calculados
		Double sumicompactado95 = 0.0;

		Double excavacionRecursos = 0.0;
		Double rellenoConMaterialSele90 = 0.0;
		Double suminsitroColocacionBaseRocaMuerta95 = 0.0;
		Double suministroVaciadoConcretoEstructural3000PsiLosa = 0.0;
		Double suministroVaciadoConcretoEstructural3000PsiMuros = 0.0;
		Double juntasDeConstruccion = 0.0;

		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);
				dataDetalle = null;
			}
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}
					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunisedeprimario() != null) {
						valorUnitario = data.getValorunisedeprimario().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// ExcavaciÃ³n en tierra a la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && l1m != null && alturaExcavacion != null) {
						Double constante = 1.5;
						cantidad = 1.5 * alturaExcavacion * Math.pow(l1m, 2) * Math.PI / 4;
						excavacionTierraProfundidad = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado 90

					if (data.getCodigo().equals("Tal1.02") && excavacionTierraProfundidad != null) {

						cantidad = 0.5 * excavacionTierraProfundidad;

						rellenoMaterial90 = cantidad;
					}

					// Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("Tal1.03") && excavacionTierraProfundidad != null
							&& rellenoMaterial90 != null) {

						cantidad = excavacionTierraProfundidad - rellenoMaterial90;

					}
					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && l1m != null) {

						cantidad = 0.25 * Math.PI * Math.pow(l1m, 2) / 4;

						sumicompactado95 = cantidad;

					}
					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && sumicompactado95 != null) {

						cantidad = 0.05 * sumicompactado95 / 0.25;

					}

					// Suministro y vaciado de concreto estructural 3000 Psi losa de fondo 0.25 m

					if (data.getCodigo().equals("Tal1.06") && diametroM != null && espesorDelosa != null) {

						cantidad = espesorDelosa * Math.pow(diametroM, 2) * Math.PI / 4;
						SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
					if (data.getCodigo().equals("Tal1.07") && diametroM != null && espesorDemuros != null
							&& alturaUtil != null) {

						cantidad = Math.PI * diametroM * alturaUtil * espesorDemuros;
						;

						suministroVaciadoconcretoestructural3000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo //revisar
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null
							&& suministroVaciadoconcretoestructural3000PsiMuros != null) {

						cantidad = 100 * (SuministroVaciadoConcretoEstructural3000PsiLosaFondo
								+ suministroVaciadoconcretoestructural3000PsiMuros);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && diametroM != null && alturaTotal != null) {

						cantidad = Math.PI * diametroM * alturaTotal + (Math.PI * Math.pow(diametroM, 2)) / 4;
					}

					// Juntas de construcciÃ³n

					if (data.getCodigo().equals("Tal1.10") && diametroM != null) {

						cantidad = 3 * Math.PI * diametroM;
						juntasDeConstruccion = cantidad;
					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "
					if (data.getCodigo().equals("Tal1.14") && juntasDeConstruccion != null) {

						cantidad = juntasDeConstruccion;

					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15") && alturaTotal != null) {

						cantidad = alturaTotal;

					}

					// OBRA SANITARIA

					// TuberÃ­a de alimentaciÃ³n 8" //revisar

					if (data.getCodigo().equals("Tal2.01")) {

						cantidad = 15.0;
						tuberiaAlimentacion8 = cantidad;
					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada

					if (data.getCodigo().equals("Tal2.02")) {

						cantidad = 30.0;

					}

					// Vertedero fibra de vidrio

					if (data.getCodigo().equals("Tal6.70") && diametroM != null) {

						cantidad = Math.PI * diametroM;

					}

					// Suministro, transporte e instalaciÃ³n de los elementos internos del
					// sedimentador

					if (data.getCodigo().equals("Tal6.68") && c27 != null && numeroDeUnidad != null) {

						cantidad = c27 * 2 / (700 * numeroDeUnidad);
						Tal68 = cantidad;
					}

					// Suministro, transporte e instalaciÃ³n de los sistemas de extracciÃ³n y manejo
					// lodos

					if (data.getCodigo().equals("Tal6.69") && Tal68 != null) {

						cantidad = Tal68;

					}

					// OBRA ARQUITECTONICA

					// unidad de operaciones obra arquitectonica

					if (data.getCodigo().equals("Tal4.01")) {

						Double resultado;
						Double k16 = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);

						if ((k16 / 90) < 1) {
							resultado = 1.0;
						}
						if ((k16 / 90) < 2) {
							resultado = 2.0;
						}
						if ((k16 / 90) < 3) {
							resultado = 3.0;
						}
						if ((k16 / 90) < 4) {
							resultado = 4.0;
						}
						if ((k16 / 90) < 5) {
							resultado = 5.0;
						}
						if ((k16 / 90) < 6) {
							resultado = 6.0;
						} else {
							resultado = k16 / 90;
						}

						cantidad = resultado * 30;
						Casetadebombeo = cantidad;
					}

					// Cerramiento

					if (data.getCodigo().equals("Tal4.04") && diametroM != null && distanciaLinderos != null) {

						Double calculinter = Math.pow(diametroM + 2 * distanciaLinderos, 2);

						cantidad = 4 * Math.pow(calculinter, 0.5);
						cerramineto = cantidad;
					}

					// EmpradizaciÃ³n
					if (data.getCodigo().equals("Tal4.05") && diametroM != null && distanciaLinderos != null
							&& espesorDemuros != null) {

						Double calculinter = Math.pow(diametroM + 2 * distanciaLinderos, 2);

						cantidad = calculinter - (Math.PI * Math.pow(diametroM + 2 * espesorDemuros, 2) / 4);
					}

					// Andenes

					if (data.getCodigo().equals("Tal4.06") && diametroM != null) {

						cantidad = diametroM * Math.PI * 1.2;
						;

					}
					// via interna
					if (data.getCodigo().equals("Tal4.07") && cerramineto != null) {

						cantidad = cerramineto / 1000;
					}

					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01") && cerramineto != null) {

						cantidad = cerramineto;

					}

					// Unidad de operaciones electrica

					if (data.getCodigo().equals("Tal4.03") && caudalUnidad != null) {

						Double ratio = caudalUnidad / 90;

						if (ratio < 1) {
							cantidad = 1.0;
						} else if (ratio < 2) {
							cantidad = 2.0;
						} else if (ratio < 3) {
							cantidad = 3.0;
						} else if (ratio < 4) {
							cantidad = 4.0;
						} else if (ratio < 5) {
							cantidad = 5.0;
						} else if (ratio < 6) {
							cantidad = 2.0;
						} else {
							cantidad = ratio;
						}

					}

					// Comienzo de OyM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {

						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						Double calCant = 0.0;

						if (b2 < 0.01) {
							calCant = 0.125;
						}
						if (b2 < 0.09) {
							calCant = 0.25;
						}
						if (b2 < 0.7) {
							calCant = 0.5;
						} else if (b2 > 0.7) {
							calCant = 1.0;
						}

						cantidad = calCant * caldedic;

					}

					// Personal de vigilancia

					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						Double calCant = 0.0;

						if (b2 < 0.01) {
							calCant = 0.125;
						}
						if (b2 < 0.09) {
							calCant = 0.25;
						}
						if (b2 < 0.7) {
							calCant = 0.5;
						} else if (b2 > 0.7) {
							calCant = 1.0;
						}

						cantidad = calCant * caldedic;

					}

					// Personal admin. no calif. 1 secretaria

					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double caldedic = 0.0;

						if (b2 < 0.01) {
							caldedic = 0.125;
						}
						if (b2 < 0.09) {
							caldedic = 0.25;
						}
						if (b2 < 0.7) {
							caldedic = 0.5;
						}
						if (b2 > 0.7) {
							caldedic = 0.5;
						}

						Double calCant = 0.0;

						if (b2 < 0.01) {
							calCant = 0.125;
						}
						if (b2 < 0.09) {
							calCant = 0.25;
						}
						if (b2 < 0.7) {
							calCant = 0.5;
						} else if (b2 > 0.7) {
							calCant = 1.0;
						}

						cantidad = calCant * caldedic;

					}

					// PapelerÃ­a
					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						cantidad = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));

					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.01 * 86400;
						}
						if (b2 > 0.7) {
							cantidad = 0.02 * b2 * 86400;
						}

					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							cantidad = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							cantidad = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) {
							cantidad = 0.045 * b2 * 86400;
						}

					}

					// AnÃ¡lisis de laboratorio/aÃ±o
					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 1.0;
						}
						if (b2 < 0.09) {
							cantidad = 2.0;
						}
						if (b2 < 0.7) {
							cantidad = 3.0;
						} else {
							cantidad = 3.0;
						}

					}

					// Personal op. calif. 1 Tecn. quÃ­mico
					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						}
						if (b2 > 0.7) {
							cantidad = 2.0;
						}

					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.5;
						}
						if (b2 < 0.7) {
							cantidad = 1.0;
						}
						if (b2 > 0.7) {
							cantidad = 2.0;
						}

					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.25;
						}
						if (b2 < 0.09) {
							cantidad = 1.0;
						}
						if (b2 < 0.7) {
							cantidad = 2.0;
						}
						if (b2 > 0.7) {
							cantidad = 3.0;
						}
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						if (b2 < 0.01) {
							cantidad = 0.125;
						}
						if (b2 < 0.09) {
							cantidad = 0.25;
						}
						if (b2 < 0.7) {
							cantidad = 0.5;
						}
						if (b2 > 0.7) {
							cantidad = 1.0;
						}
					}

					// Compra de insumos de aseo

					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
					}

					// Mantenimiento equipos de aeraciÃ³n

					if (data.getCodigo().equals("Tal6.47")) {

						cantidad = 0.0;
					}

					// Mantenimiento equipos de distribuciÃ³n filtro percolador
					if (data.getCodigo().equals("Tal6.48")) {

						cantidad = 0.0;
					}

					// Mantemiento equipos barrelodos
					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					// insumo de alcantarillado
					if (data.getCodigo().equals("Tal6.50")) {

						cantidad = 0.0 * 7200000;
					}

					// energia bombeo agua cruda
					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

					// energia agua tratada recirculacion---- queda pendiente colocarle b6
					if (data.getCodigo().equals("Tal6.52")) {

						cantidad = 9.8 * 3 * 24 / (0.75 * 0.9);

					}

					// energia bombeo lodos
					if (data.getCodigo().equals("Tal6.54") && b5 != null) {

						Double cal = b5 / (3600 * 4);

						cantidad = (cal) * 10.2 * 12 * 4 / (0.75 * 0.75);
						valorUnitario = valorUnitario * 12;
					}

					// EnergÃ­a barrelodos
					if (data.getCodigo().equals("Tal6.55") && b5 != null) {

						cantidad = (b5) * 10.2 * 12 * 4 / (3600 * 0.75 * 0.75);
						valorUnitario = valorUnitario * 12;

					}

					// Retiro de lodos primarios lagunas

					if (data.getCodigo().equals("Tal6.56")) {

						cantidad = 0.0;

					}
					// Transporte de lodos sitio final
					if (data.getCodigo().equals("Tal6.57")) {

						cantidad = (b5 * 0.001 / 0.08);
						valorUnitario = valorUnitario * 12;

					}

					// Transporte de material podado
					if (data.getCodigo().equals("Tal6.58")) {

						cantidad = 0.0;

					}

					// EnergÃ­a lodos activados

					if (data.getCodigo().equals("Tal7.03")) {

						cantidad = 0.0;

					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}

					Double subTotalRecursos = 0.0;
					Double subTotalOM = 0.0;
					if (dataDetalle != null && dataDetalle.size() > 0) {
						for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
							if (dataDet.getTipoRecurso().equals("INVERSION")) {
								subTotalRecursos += dataDet.getValorTotal();
							}
							if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
								subTotalOM += dataDet.getValorTotal();
							}

						}
						Double subtotalCostoOcv = 0.0;
						Double subtotalCostoOcvUtilidad = 0.0;
						Double subtotalCostoOcvAdministracion = 0.0;
						Double subtotalCostoOcvImprevistos = 0.0;
						Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
						Double subtotalCostoOcvIvaEquipos = 0.0;
						Double totalCostoOcvPrimerAnio = 0.0;
						txtsubtotalOM.setValue(subTotalOM);
						txtsubtotalRecursos.setValue(subTotalRecursos);
						txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
						subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
								+ subtotalCostoOcvImprevistos + subtotalCostoOcvUtilidad
								+ subtotalCostoOcvIvaSobreUtilidad + subtotalCostoOcvIvaEquipos);
						totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
						txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
					}

				}
			}
		}
	}

	public void cargarRecursosUasb() throws Exception {

		Long companiaId = Long.parseLong(getCompaniaIdSession());
		// ingresadas por el usu

		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c86Ante = 0.0;
		Double c86 = 0.0;
		Double c70 = 0.0;
		Double c85 = 0.0;
		Double c34 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;

		Double numeroUnidades = 0.0;
		if (b2 != null && numeroUnidades != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {

				numeroUnidades = FacesUtils.checkDouble(txtNumeroUniUasb);
				b2Ante = lista.get(0).getCaudalMaximoMensual();
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				b2 = b2Ante / 1000;

				c86Ante = FacesUtils.checkDouble(txtUasbRemocionDboporcen);
				c86 = 0.85 * c86Ante / 1000;
				c70 = lista.get(0).getCdaSstmgl();
				c34 = lista.get(0).getCdaDqomlg();
				c85 = FacesUtils.checkDouble(txtUasbRemocionDqoporcen);
				c65 = lista.get(0).getCaudalMaximoMensual();

				Double b5Parte1 = (c65 * (c86 * c70 * 86400 / 1000000));
				Double b5Parte2 = (c85 * c34 * c65 * 84600 / 1000000);
				Double b5parte3 = (1020 * 0.04);
				b5 = (b5Parte1 + 0.2 * b5Parte2) / b5parte3;

				// =(UASB!C65*(UASB!C86*UASB!C70*86400/1000000)+0,2*(UASB!C85*UASB!C34*UASB!C65*86400/1000000))/(1020*0,04)

				/*
				 * b2Ante = lista.get(0).getCaudalMaximoMensual(); b2 = b2Ante/1000;
				 * 
				 * c96 = FacesUtils.checkDouble(txtRmRemocionSst); c70 =
				 * lista.get(0).getCdaSstmgl(); c68 = lista.get(0).getCdaDqomlg(); c95 =
				 * FacesUtils.checkDouble(txtRmRemocionCqoporcen); c65 =
				 * lista.get(0).getCaudalMaximoMensual(); c97 =
				 * FacesUtils.checkDouble(txtRmRemocionSst); Double b5Parte1 =
				 * (c65*(c97*c70*86400/1000000)); Double b5Parte2 = (c96*c68*c65*84600/1000000);
				 * Double b5parte3 = (1020*0.08); b5 = (b5Parte1 + 0.1 * b5Parte2)/ b5parte3;
				 */

			}
		}
		Double caudalCadaR = b2Ante / numeroUnidades;

		Double profundidadExca = FacesUtils.checkDouble(txtUsruProfundidadDeExcavacionM);
		Double l1M = FacesUtils.checkDouble(txtUasbcirL1M);

		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);

		Double espesorDelosa = FacesUtils.checkDouble(txtUasbcirEspesorDeLosaM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtUasbcirEspesorDeMurosM);
		Double largoZonaMez = FacesUtils.checkDouble(txtDzmLargom);
		Double alturaTotal = FacesUtils.checkDouble(txtUsruAlturaTotalM);

		Double largoTotalConAnchoCalculado = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);
		Double distanciaLinderos = FacesUtils.checkDouble(txtUsruDistanciaALinderosM);
		Double factorMM = b2;
		//
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double largoTotalAsumidoSedi = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		Double anchoZonaMezcla = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		Double profunZonaSedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double anchoLagu = FacesUtils.checkDouble(txtUasbdimenAnchoM);
		Double largoM = FacesUtils.checkDouble(txtUasbdimenLargoM);
		// ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);

		Double CaudalReactor = FacesUtils.checkDouble(txtUasbdatosCaudalDeCadaReactorLs);
		Double CaudalmedioLs = FacesUtils.checkDouble(txtUasbdatosCaudalMaximoLs);
		Double lienderosGeneral = FacesUtils.checkDouble(txtUsruDistanciaALinderosM);
		Double diametrointerno = FacesUtils.checkDouble(txtUasbcirDiametroInteriorM);

		// Guardan variables para las operaciones

		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;

		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValoruniuasb() != null) {
						valorUnitario = data.getValoruniuasb().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// =1,5*(D113*(D116+2*D114)^2)
					// ExcavaciÃ³n en tierra a la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && l1M != null && profundidadExca != null
							&& anchoLagu != null) {
						Double constante = 1.5;
						cantidad = 1.5 * l1M * (profundidadExca * anchoLagu);
						excavacionTierraProfundidad = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado al 90%
					// PM//=((D89*C89+1,2+D89*C89)+(1,2*D89))*(B89+B92*2)

					if (data.getCodigo().equals("Tal1.02") && excavacionTierraProfundidad != null) {

						cantidad = 0.05 * excavacionTierraProfundidad;
						rellenoMaterial90 = cantidad;
					}

					// Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("Tal1.03") && excavacionTierraProfundidad != null
							&& rellenoMaterial90 != null) {

						cantidad = excavacionTierraProfundidad - rellenoMaterial90;

					}

					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && anchoLagu != null && espesorDeMuros != null
							&& largoM != null) {

						cantidad = 0.25 * (anchoLagu + 2 * espesorDeMuros) * (largoM + 2 * espesorDeMuros);

					}
					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && anchoLagu != null && espesorDeMuros != null
							&& largoM != null) {

						cantidad = 0.05 * (anchoLagu + 2 * espesorDeMuros) * (largoM + 2 * espesorDeMuros);

					}

					// Suministro y vaciado de concreto estructural 3000 Psi losa de fondo 0.25 m
					// //revisar

					if (data.getCodigo().equals("Tal1.06") && espesorDeMuros != null && anchoLagu != null
							&& espesorDelosa != null && largoM != null) {

						cantidad = espesorDelosa * (anchoLagu + 2 * espesorDeMuros) * (largoM + 2 * espesorDeMuros);
						SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
					if (data.getCodigo().equals("Tal1.07") && anchoLagu != null && espesorDeMuros != null
							&& largoM != null) {

						cantidad = (espesorDeMuros * 2 + espesorDeMuros * 2 + anchoLagu * 4) * largoM * espesorDeMuros;
						suministroVaciadoconcretoestructural3000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo //revisar
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null
							&& suministroVaciadoconcretoestructural3000PsiMuros != null) {

						cantidad = 100 * (SuministroVaciadoConcretoEstructural3000PsiLosaFondo
								+ suministroVaciadoconcretoestructural3000PsiMuros);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && largoM != null && alturaTotal != null) {

						cantidad = (largoM * 4) * alturaTotal;
						// =((D78+D114)*4)*D112+D78^2
					}

					// Juntas de construcciÃ³n

					if (data.getCodigo().equals("Tal1.10") && anchoLagu != null && largoM != null) {

						cantidad = 3 * (anchoLagu * 2 + largoM * 2);

					}

					// Remate geomembrana sobre muros

					if (data.getCodigo().equals("Tal1.12") && anchoLagu != null && largoM != null) {

						cantidad = (anchoLagu + 0.5) * 2 + (largoM * 0.5) * 2;

					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "
					if (data.getCodigo().equals("Tal1.14") && anchoLagu != null && largoM != null) {

						cantidad = 2 * anchoLagu + 2 * largoM;
						// =2*D80
					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15") && alturaTotal != null) {

						cantidad = alturaTotal;

					}

					// OBRA SANITARIA

					// TuberÃ­a de alimentaciÃ³n 8" //revisar

					if (data.getCodigo().equals("Tal2.01") && anchoLagu != null && largoM != null) {

						cantidad = (anchoLagu / 0.5) * largoM;
						tuberiaAlimentacion8 = cantidad;
					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada

					if (data.getCodigo().equals("Tal2.02") && largoM != null) {

						cantidad = (2 * largoM);
						tuberaInterConexion10Aligerada = cantidad;
					}

					// Suministro, transporte e instalaciÃ³n de la tuberÃ­a de extracciÃ³n y manejo
					// de
					// lodos

					if (data.getCodigo().equals("Tal2.03") && tuberiaAlimentacion8 != null
							&& tuberaInterConexion10Aligerada != null) {

						cantidad = tuberiaAlimentacion8 + tuberaInterConexion10Aligerada;

					}

					// Suministro, transporte e instalaciÃ³n de geomembrana captua de biogÃ¡s
					if (data.getCodigo().equals("Tal2.04") && largoM != null && anchoLagu != null) {

						cantidad = anchoLagu * largoM;

					}

					// Remate geomembrana sobre muros =(D78+0,5)*2+(D80*0,5)*2

					if (data.getCodigo().equals("Tal2.05") && anchoLagu != null && largoM != null) {

						cantidad = (anchoLagu + 0.5) * 2 + (largoM * 0.5) * 2;

					}

					// EQUIPOS

					// SISTEMA DE BOMBEO LODOS
					if (data.getCodigo().equals("Tal3.02") && CaudalReactor != null) {

						cantidad = (40 * CaudalReactor) / 700;

					}

					// SISTEMA DE MANEJO DE BIOGAS
					if (data.getCodigo().equals("Tal3.03") && CaudalmedioLs != null && numeroUnidades != null) {

						cantidad = CaudalmedioLs / (850 * numeroUnidades);

					}

					// unidad de operaciones obra arquitectonica
					if (data.getCodigo().equals("Tal4.01") && CaudalmedioLs != null) {

						Double ratio = CaudalmedioLs / 90;

						if (ratio < 1) {
							cantidad = 30 * 1.0;
						} else if (ratio < 2) {
							cantidad = 30 * 2.0;
						} else if (ratio < 3) {
							cantidad = 30 * 3.0;
						} else if (ratio < 4) {
							cantidad = 30 * 4.0;
						} else if (ratio < 5) {
							cantidad = 30 * 5.0;
						} else if (ratio < 6) {
							cantidad = 30 * 6.0;
						} else {
							cantidad = 30 * ratio;
						}

					}

					// CERRAMIENTO
					if (data.getCodigo().equals("Tal4.04") && CaudalmedioLs != null && numeroUnidades != null
							&& diametrointerno != null && lienderosGeneral != null && cerramineto != null) {

						Double resultInterno = 2 * Math.pow(diametrointerno + 2 * lienderosGeneral, 2);

						cantidad = 4 * Math.pow(resultInterno, 0.5);
						cerramineto = cantidad;

					}

					// EmpradizaciÃ³n
					if (data.getCodigo().equals("Tal4.05") && anchoLagu != null && diametrointerno != null
							&& lienderosGeneral != null && largoM != null && espesorDeMuros != null) {

						Double calcuareainterno = (anchoLagu + 2 * lienderosGeneral)
								* (anchoLagu + 2 * lienderosGeneral);

						cantidad = (calcuareainterno
								- (largoM + 2 * espesorDeMuros) * (anchoLagu + 2 * espesorDeMuros));

					}

					// ANDENES
					if (data.getCodigo().equals("Tal4.06") && anchoLagu != null) {

						cantidad = 4 * (anchoLagu) * 1.5;

					}

					// VIA INTERNA =D140/1000
					if (data.getCodigo().equals("Tal4.07") && cerramineto != null) {

						cantidad = cerramineto / 1000;

					}

					// unidad de operaciones electricas
					if (data.getCodigo().equals("Tal4.03") && CaudalmedioLs != null) {

						Double ratio = CaudalmedioLs / 90;

						if (ratio < 1) {
							cantidad = 1.0;
						} else if (ratio < 2) {
							cantidad = 2.0;
						} else if (ratio < 3) {
							cantidad = 3.0;
						} else if (ratio < 4) {
							cantidad = 4.0;
						} else if (ratio < 5) {
							cantidad = 5.0;
						} else if (ratio < 6) {
							cantidad = 2.0;
						} else {
							cantidad = ratio;
						}

					}

					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01") && cerramineto != null) {

						cantidad = cerramineto;

					}

					// INICIO DE OYM

					// Personal admin. calif. 1 administrador
					if (data.getCodigo().equals("Tal6.33") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.125;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.7) {
							resultadoDedic = 0.5;
						}
						if (b2 > 0.7) {
							resultadoDedic = 1.0;
						} else {
							resultadoDedic = 0.0;

						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Personal de vigilancia
					if (data.getCodigo().equals("Tal6.34") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.125;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.7) {
							resultadoDedic = 0.5;
						}
						if (b2 > 0.7) {
							resultadoDedic = 1.0;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Personal admin. no calif. 1 secretaria
					if (data.getCodigo().equals("Tal6.35") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.125;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.7) {
							resultadoDedic = 0.5;
						}
						if (b2 > 0.7) {
							resultadoDedic = 1.0;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// PapelerÃ­a

					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						Double resultadoDedic = 0.0;

						resultadoDedic = Math.ceil(0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8));

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Servicio de agua

					if (data.getCodigo().equals("Tal6.37") && b2 != null) {

						Double resultadoDedic = 0.0;
						if (b2 < 0.01) {
							resultadoDedic = 0.15 * b2 * 86400;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.03 * b2 * 86400;
						}
						if (b2 < 0.7) {
							resultadoDedic = b2 * 0.01 * 86400;
						}
						if (b2 > 0.7) {
							resultadoDedic = 0.02 * b2 * 86400;
						}
						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Servicio de energÃ­a elÃ©ctrica

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.35 * b2 * 86400;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.05 * b2 * 86400;
						}
						if (b2 < 0.7) {
							resultadoDedic = b2 * 0.025 * 86400;
						}
						if (b2 > 0.7) {
							resultadoDedic = 0.045 * b2 * 86400;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// AnÃ¡lisis de laboratorio/aÃ±o

					if (data.getCodigo().equals("Tal6.39") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 1.0;
						}
						if (b2 < 0.09) {
							resultadoDedic = 2.0;
						}
						if (b2 < 0.7) {
							resultadoDedic = 3.0;
						}
						if (b2 > 0.7) {
							resultadoDedic = 3.0;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// O&M

					// Personal op. calif. 1 Tecn. quÃ­mico

					if (data.getCodigo().equals("Tal6.40") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.0;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.7) {
							resultadoDedic = 0.5;
						}
						if (b2 > 0.7) {
							resultadoDedic = 1.0;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Personal op. calif. 1 Tecn. electric.

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.0;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.7) {
							resultadoDedic = 0.25;
						}
						if (b2 > 0.7) {
							resultadoDedic = 1.0;
						}

						cantidad = resultadoDedic;
						valorUnitario = valorUnitario * 12;
					}

					// Personal op. no calif. operadores

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.5;
						}
						if (b2 < 0.09) {
							resultadoDedic = 1.0;
						}
						if (b2 < 0.7) {
							resultadoDedic = 2.0;
						}
						if (b2 > 0.7) {
							resultadoDedic = 3.0;
						}

						cantidad = resultadoDedic * 3;
						valorUnitario = valorUnitario * 12;
					}

					// Personal adicional
					if (data.getCodigo().equals("Tal6.43") && b2 != null) {

						Double resultadoDedic = 0.0;

						if (b2 < 0.01) {
							resultadoDedic = 0.25;
						}
						if (b2 < 0.09) {
							resultadoDedic = 0.5;
						}
						if (b2 < 0.7) {
							resultadoDedic = 1.0;
						}
						if (b2 > 0.7) {
							resultadoDedic = 2.0;
						}

						cantidad = resultadoDedic * 3;
						valorUnitario = valorUnitario * 12;
					}

					// Compra de insumos de aseo
					if (data.getCodigo().equals("Tal6.44") && b2 != null) {

						cantidad = b2 / 0.09;
						valorUnitario = valorUnitario * 12;
					}

					// Mantenimiento sistema de biogas/aÃ±o

					if (data.getCodigo().equals("Tal6.45")) {

						cantidad = 1.0;
						valorUnitario = valorUnitario * 12;
					}

					// Mantenimiento equipo de bombeo de lodos extracciÃ³n

					if (data.getCodigo().equals("Tal6.46")) {

						cantidad = 1.0;
						valorUnitario = valorUnitario * 12;
					}

					// EnergÃ­a bombeo lodos

					if (data.getCodigo().equals("Tal6.54") && b5 != null) {

						Double c61 = (b5) / (3600 * 6);

						cantidad = (c61) * 10.2 * 4 * 6 / (0.5 * 0.5);
						valorUnitario = valorUnitario * 12;
					}

					// Transporte de lodos sitio final

					if (data.getCodigo().equals("Tal6.57") && b5 != null) {

						cantidad = (b5 * 0.001 / 0.08) / 10;
						valorUnitario = valorUnitario * 12;
					}

					// Ingeniero de planta

					if (data.getCodigo().equals("Tal6.60") && b5 != null) {

						cantidad = (b5 * 0.001 / 0.08) / 10;
						valorUnitario = valorUnitario * 12;
					}

					// Retiro de lodos primarios lagunas zona sedimentaciÃ³n

					if (data.getCodigo().equals("Tal6.56") && b5 != null) {

						Double calcuDdic = 0.0;

						calcuDdic = b5 * 0.01;

						if (calcuDdic < 10) {
							cantidad = 1.0;
						}
						if (calcuDdic < 20) {
							cantidad = 2.0;
						}
						if (calcuDdic < 30) {
							cantidad = 3.0;
						}
						if (calcuDdic < 40) {
							cantidad = 4.0;
						}
						if (calcuDdic < 50) {
							cantidad = 5.0;
						} else if (calcuDdic >= 5) {
							cantidad = 6.0;
						}
						valorUnitario = valorUnitario * 12;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}

				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}
					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
					txtsubtotalRecursos.setValue(subTotalRecursos);
					txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
					subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
					totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
					txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
				}

			}

		}
	}

	public void cargarRecursosLagunaAlta() throws Exception {
		// Dato proveniente de base de datos
		Double b2 = 0.0;
		Double b7 = 0.0;
		Double b8 = 0.0;
		Double c96 = 0.0;
		Double c70 = 0.0;
		Double c95 = 0.0;
		Double c68 = 0.0;
		Double c65 = 0.0;
		Double b5 = 0.0;
		Double b2Ante = 0.0;
		Double c97 = 0.0;
		Double numeroUnidades = 0.0;
		if (b2 != null && numeroUnidades != null) {
			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null) {
				b2Ante = lista.get(0).getCaudalMaximoMensual();
				b2 = b2Ante / 1000;
				numeroUnidades = lista.get(0).getDdcNumeroDeUnidades();
				b7 = lista.get(0).getDdNumeroDeHabitantesPorVivienda();
				b8 = lista.get(0).getCddDotacionNeta();
				c96 = FacesUtils.checkDouble(txtRmRemocionSst);
				c70 = lista.get(0).getCdaSstmgl();
				c68 = lista.get(0).getCdaDqomlg();
				c95 = FacesUtils.checkDouble(txtRmRemocionCqoporcen);
				c65 = lista.get(0).getCaudalMaximoMensual();
				c97 = FacesUtils.checkDouble(txtRmRemocionSst);
				Double b5Parte1 = (c65 * (c97 * c70 * 86400 / 1000000));
				Double b5Parte2 = (c96 * c68 * c65 * 84600 / 1000000);
				Double b5parte3 = (1020 * 0.08);
				b5 = (b5Parte1 + 0.1 * b5Parte2) / b5parte3;
				// =(LAAT!C65*(LAAT!C97*LAAT!C70*86400/1000000)+0,1*(LAAT!C96*LAAT!C68*LAAT!C65*86400/1000000))/(1020*0,08)
				// (UASB!C65*(UASB!C86*UASB!C70*86400/1000000)+0,2*(UASB!C85*UASB!C34*UASB!C65*86400/1000000))/(1020*0,04)
			}
		}

		Double caudalCadaR = b2Ante / numeroUnidades;
		Long companiaId = Long.parseLong(getCompaniaIdSession());
		Double profundidadExca = FacesUtils.checkDouble(txtLaguUsruProfundidadDeExcavacionM);
		Double l1M = FacesUtils.checkDouble(txtLaguUsruL1M);

		Double anchoSuperior = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);

		Double espesorDelosa = FacesUtils.checkDouble(txtLaguUsruEspesorDeLosaM);
		Double espesorDeMuros = FacesUtils.checkDouble(txtLaguUsruEspesorDeMurosM);
		Double largoZonaMez = FacesUtils.checkDouble(txtDzmLargom);
		Double alturaTotal = FacesUtils.checkDouble(txtLaguUsruAlturaTotalM);

		Double largoTotalConAnchoCalculado = FacesUtils.checkDouble(txtDzsLargoTotalConAnchoCalculadom3);
		Double distanciaLinderos = FacesUtils.checkDouble(txtLaguUsruDistanciaALinderosM);
		Double factorMM = b2;
		//
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double largoTotalAsumidoSedi = FacesUtils.checkDouble(txtDzsLargoTotalAsumidom);
		Double anchoZonaMezcla = FacesUtils.checkDouble(txtDzsAnchoSuperiorm);
		Double profunZonaSedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double anchoLagu = FacesUtils.checkDouble(txtDzmAnchom);

		// ingresados por el usuario
		Double numeroDeUnidad = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);

		// Guardan variables para las operaciones

		Double excavacionTierraProfundidad = 0.0;
		Double rellenoMaterial90 = 0.0;
		Double biogas = 0.0;
		Double Bombeolodos = 0.0;
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroVaciadoconcretoestructural3000PsiMuros = 0.0;
		Double SuministroVaciadoConcretoEstructural3000PsiLosaFondo = 0.0;
		Double tuberaInterConexion10Aligerada = 0.0;
		Double tuberiaAlimentacion8 = 0.0;
		Double Casetadebombeo = 0.0;
		Double cerramineto = 0.0;
		if (dataDetalle != null && dataDetalle.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {
			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunilaguna() != null) {
						valorUnitario = data.getValorunilaguna().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					// =1,5*(D113*(D116+2*D114)^2)
					// ExcavaciÃ³n en tierra a la profundidad requerida
					if (data.getCodigo().equals("Tal1.01") && l1M != null && profundidadExca != null
							&& profunZonaSedi != null && anchoSuperior != null && anchoZonaMezcla != null && l1M != null
							&& espesorDeMuros != null) {
						Double constante = 1.5;
						cantidad = constante * (profundidadExca * Math.pow((l1M + 2 * espesorDeMuros), 2));
						excavacionTierraProfundidad = cantidad;
					}

					// Relleno con material seleccionado del sitio compactado al 90%
					// PM//=((D89*C89+1,2+D89*C89)+(1,2*D89))*(B89+B92*2)

					if (data.getCodigo().equals("Tal1.02") && excavacionamaquinahastalaprofundidadrequerida != null) {

						cantidad = ((profunZonaSedi * talud + 1.2 + profunZonaSedi * talud) + (1.2 * profunZonaSedi))
								* (anchoZonaMezcla + largoSedimentacion * 2);
						rellenoMaterial90 = cantidad;
					}

					// Retiro de material sobrante en el sitio
					if (data.getCodigo().equals("Tal1.03") && excavacionamaquinahastalaprofundidadrequerida != null
							&& rellenoconmaterialseleccionadodelsitiocompactadoal90PM != null
							&& excavacionTierraProfundidad != null && rellenoMaterial90 != null) {

						cantidad = 1.1 * excavacionTierraProfundidad - rellenoMaterial90 / 0.9;

					}
					// Suministro y colocaciÃ³n de base en roca muerta compactada al 95% PM
					if (data.getCodigo().equals("Tal1.04") && anchoLagu != null && espesorDeMuros != null) {

						cantidad = 0.25 * Math.pow((anchoLagu + 2 * espesorDeMuros), 2);

					}
					// Suministro y vaciado de concreto simple para solado

					if (data.getCodigo().equals("Tal1.05") && anchoLagu != null && espesorDeMuros != null) {

						cantidad = 0.05 * Math.pow((anchoLagu + 2 * espesorDeMuros), 2);

					}

					// Suministro y vaciado de concreto estructural 3000 Psi losa de fondo 0.25 m
					// //revisar

					if (data.getCodigo().equals("Tal1.06") && espesorDeMuros != null && anchoLagu != null
							&& espesorDelosa != null) {

						cantidad = espesorDelosa * Math.pow((anchoLagu + 2 * espesorDeMuros), 2);
						SuministroVaciadoConcretoEstructural3000PsiLosaFondo = cantidad;
					}

					// Suministro y vaciado de concreto estructural 3000 Psi - Muros //revisar
					if (data.getCodigo().equals("Tal1.07") && anchoLagu != null && espesorDeMuros != null
							&& largoZonaMez != null) {

						cantidad = ((anchoLagu + espesorDeMuros) * 4) * alturaTotal * espesorDeMuros;
						suministroVaciadoconcretoestructural3000PsiMuros = cantidad;
					}

					// Suministro, corte, figuraciÃ³n y colocaciÃ³n de acero de refuerzo //revisar
					if (data.getCodigo().equals("Tal1.08")
							&& SuministroVaciadoConcretoEstructural3000PsiLosaFondo != null
							&& suministroVaciadoconcretoestructural3000PsiMuros != null) {

						cantidad = 100 * (SuministroVaciadoConcretoEstructural3000PsiLosaFondo
								+ suministroVaciadoconcretoestructural3000PsiMuros);

					}

					// ImpermeabilizaciÃ³n de estructuras con SIKAGUARD 63 o similar.

					if (data.getCodigo().equals("Tal1.09") && largoZonaMez != null && anchoLagu != null
							&& espesorDeMuros != null && alturaTotal != null) {

						cantidad = ((anchoLagu + espesorDeMuros) * 4) * alturaTotal + Math.pow(anchoLagu, 2);
						// =((D78+D114)*4)*D112+D78^2
					}

					// Juntas de construcciÃ³n

					if (data.getCodigo().equals("Tal1.10") && largoZonaMez != null && anchoZonaMezcla != null) {

						cantidad = 3 * (largoZonaMez * 2 + anchoZonaMezcla * 2);

					}

					// Geomembrana impermeable //probar formula
					if (data.getCodigo().equals("Tal1.11") && largoSedimentacion != null && anchoSuperior != null) {

						cantidad = 1.5 * anchoSuperior * largoSedimentacion;

					}

					// Remate geomembrana sobre muros

					if (data.getCodigo().equals("Tal1.12") && anchoZonaMezcla != null && anchoSuperior != null) {

						cantidad = 1.2 * anchoSuperior;

					}

					// Mallas

					if (data.getCodigo().equals("Tal1.13") && anchoSuperior != null) {

						cantidad = 0.5 * anchoSuperior / 2;
						// =0,5*B89/2
					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½ "
					if (data.getCodigo().equals("Tal1.14") && largoZonaMez != null && anchoZonaMezcla != null) {

						cantidad = 2 * largoZonaMez;
						// =2*D80
					}

					// Suministro en obra e instalaciÃ³n de escalera metÃ¡lica para acceso

					if (data.getCodigo().equals("Tal1.15") && alturaTotal != null) {

						cantidad = alturaTotal;

					}

					// OBRA SANITARIA

					// TuberÃ­a de alimentaciÃ³n 8" //revisar

					if (data.getCodigo().equals("Tal2.01") && anchoZonaMezcla != null && largoZonaMez != null) {

						cantidad = (anchoZonaMezcla) * largoZonaMez;
						tuberiaAlimentacion8 = cantidad;
					}

					// TuberÃ­a de interconexiÃ³n 10" aligerada

					if (data.getCodigo().equals("Tal2.02") && largoZonaMez != null) {

						cantidad = (2 * largoZonaMez);

					}

					// Suministro, transporte e instalaciÃ³n de la tuberÃ­a de extracciÃ³n y manejo
					// de
					// lodos

					if (data.getCodigo().equals("Tal2.03") && tuberiaAlimentacion8 != null
							&& tuberaInterConexion10Aligerada != null) {

						cantidad = tuberiaAlimentacion8;

					}

					// Suministro, transporte e instalaciÃ³n de geomembrana captua de biogÃ¡s
					if (data.getCodigo().equals("Tal2.04") && anchoZonaMezcla != null && largoZonaMez != null) {

						cantidad = anchoLagu * largoZonaMez * 1.2;

					}

					// Remate geomembrana sobre muros

					if (data.getCodigo().equals("Tal2.05") && anchoZonaMezcla != null && largoZonaMez != null) {

						cantidad = 2 * 1.1 * anchoZonaMezcla + 2 * 1.1 * largoZonaMez;

					}

					// EQUIPOS

					// SISTEMA DE BOMBEO INGRESO AGUA RESIDUAL - INCL CASETA

					if (data.getCodigo().equals("Tal3.01")) {

						cantidad = 1.0;

					}
					// SISTEMA DE BOMBEO LODOS
					if (data.getCodigo().equals("Tal3.02") && caudalCadaR != null) {

						cantidad = (40 * caudalCadaR) / 700;

					}

					// SISTEMA DE MANEJO DE BIOGAS
					if (data.getCodigo().equals("Tal3.03") && b2 != null && numeroUnidades != null) {

						cantidad = caudalCadaR / 850;

					}

					// OBRA ARQUITECTONICA

					// unidad de operaciones obra arquitectonica

					if (data.getCodigo().equals("Tal4.01")) {

						Double resultado;
						Double k16 = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);

						if ((k16 / 90) < 1) {
							resultado = 1.0;
						}
						if ((k16 / 90) < 2) {
							resultado = 2.0;
						}
						if ((k16 / 90) < 3) {
							resultado = 3.0;
						}
						if ((k16 / 90) < 4) {
							resultado = 4.0;
						}
						if ((k16 / 90) < 5) {
							resultado = 5.0;
						}
						if ((k16 / 90) < 6) {
							resultado = 6.0;
						} else {
							resultado = k16 / 90;
						}

						cantidad = resultado * 30;
						Casetadebombeo = cantidad;
					}

					// Bombas *ESTOS VA EN COLECTORES*

					/*
					 * if (data.getCodigo().equals("Tal4.02") && Casetadebombeo != null) {
					 * 
					 * cantidad = Casetadebombeo * 3;
					 * 
					 * }
					 */

					// Unidad de operaciones ELECTRICA

					if (data.getCodigo().equals("Tal4.03")) {

						Double resultado;
						Double k16 = FacesUtils.checkDouble(txtCaudalMaximoDiariounificacion);

						if ((k16 / 90) < 1) {
							resultado = 1.0;
						}
						if ((k16 / 90) < 2) {
							resultado = 2.0;
						}
						if ((k16 / 90) < 3) {
							resultado = 3.0;
						}
						if ((k16 / 90) < 4) {
							resultado = 4.0;
						}
						if ((k16 / 90) < 5) {
							resultado = 5.0;
						}
						if ((k16 / 90) < 6) {
							resultado = 6.0;
						} else {
							resultado = k16 / 90;
						}

						cantidad = resultado;
					} // *ESTOS NO VAN*

					// Cerramiento

					if (data.getCodigo().equals("Tal4.04") && anchoSuperior != null && largoZonaMez != null
							&& largoTotalConAnchoCalculado != null && distanciaLinderos != null) {

						cantidad = ((largoTotalConAnchoCalculado + largoZonaMez + distanciaLinderos * 2)
								+ (anchoSuperior + distanciaLinderos * 2)) * 2;
						cerramineto = cantidad;
					}

					// EmpradizaciÃ³n
					if (data.getCodigo().equals("Tal4.05") && anchoZonaMezcla != null && largoZonaMez != null
							&& largoTotalConAnchoCalculado != null && distanciaLinderos != null) {

						cantidad = (anchoZonaMezcla + distanciaLinderos * 2)
								* (largoZonaMez + largoTotalConAnchoCalculado + distanciaLinderos * 2)
								- (largoTotalConAnchoCalculado + anchoZonaMezcla) * (anchoSuperior);
					}
					// Andenes

					if (data.getCodigo().equals("Tal4.06") && largoTotalConAnchoCalculado != null
							&& largoSedimentacion != null) {

						Double resultado = 6 * (largoTotalConAnchoCalculado + largoSedimentacion);

						cantidad = resultado;
					}
					// via interna
					if (data.getCodigo().equals("Tal4.07") && cerramineto != null) {

						Double resultado = (cerramineto / 1000);

						cantidad = resultado;
					}

					// Alumbrado externo
					if (data.getCodigo().equals("Tal5.01")) {

						cantidad = cerramineto;

					}

					if (data.getCodigo().equals("Tal6.01")) {

						Double resultadoCalculoInversion = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal3.03",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {
							/**
							 * obtengo el valor unitario del recurso de inversion SISTEMA DE MANEJO DE
							 * BIOGAS
							 **/
							Double valorUnitarioBiogas = lista.get(0).getValorUnitario();
							Double valorTotalBiogas = caudalCadaR / 850 * valorUnitarioBiogas;
							Double valorTotal = valorTotalBiogas * numeroUnidades; // corregir formula de acuerdo a los
																					// campos de formulario de LAAT
							cantidad = 1.0;
							valorUnitario = valorTotal;
							biogas = valorUnitario;
						}
					}

					if (data.getCodigo().equals("Tal6.02")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double Costobombassalida = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal3.02",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double valorUnitarioBombeoLodos = lista.get(0).getValorUnitario();
							Double valorTotal = (40 * b2) / 700 * valorUnitarioBombeoLodos;
							cantidad = 1.0;
							valorUnitario = valorTotal;

							// desarrollo el calculo del recurso de inversion

						}
					}

					if (data.getCodigo().equals("Tal6.03")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double CostoEquipobombeo = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal3.02",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double valorUnitariobomlodos = lista.get(0).getValorUnitario();
							Double valortotalBio = (40 * caudalCadaR) / 700 * valorUnitariobomlodos;
							Double valortol = valortotalBio * numeroUnidades;
							cantidad = 1.0;
							valorUnitario = valortol;
							Bombeolodos = valorUnitario;
						}

					}

					if (data.getCodigo().equals("Tal6.04")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double CostoEquipAeracia = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.04",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							if (data.getCodigo().equals("Tal6.04")) {

								cantidad = 0.0;
								CostoEquipAeracia = cantidad;
							}
							// desarrollo el calculo del recurso de inversion
							resultadoCalculoInversion = lista.get(0).getValorUnitario();
							Double calculoOyM = resultadoCalculoInversion * CostoEquipAeracia;
							cantidad = calculoOyM;
						}
					}

					if (data.getCodigo().equals("Tal6.05")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double CostoequipodistribuidorFiltrop = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.05",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							if (data.getCodigo().equals("Tal6.05")) {

								cantidad = 0.0;
								CostoequipodistribuidorFiltrop = cantidad;
							}
							// desarrollo el calculo del recurso de inversion
							resultadoCalculoInversion = lista.get(0).getValorUnitario();
							Double calculoOyM = resultadoCalculoInversion * CostoequipodistribuidorFiltrop;
							cantidad = calculoOyM;
						}
					}

					if (data.getCodigo().equals("Tal6.06")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double CostoEbarrelodosSedSecundario = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.06",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							if (data.getCodigo().equals("Tal6.06")) {

								cantidad = 0.0;
								CostoEbarrelodosSedSecundario = cantidad;
							}
							// desarrollo el calculo del recurso de inversion
							resultadoCalculoInversion = lista.get(0).getValorUnitario();
							Double calculoOyM = resultadoCalculoInversion
									* excavacionamaquinahastalaprofundidadrequerida;
							cantidad = calculoOyM;
						}
					}

					if (data.getCodigo().equals("Tal6.07")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonaladminalifAdministrador = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.07",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.08")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalDevigilancia = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.08",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.09")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalAdminNocalifecretaria = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.09",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.10")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifTecnQuÃ­mico = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.10",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.11")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifTecnElectric = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.11",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.12")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.12",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {
							Double constante = 0.6;
							Double prestaciones = constante * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.13")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.13",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.14")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.14",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.15")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.15",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.16")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.16",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.17")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.17",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.18")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.18",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.19")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.19",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.20")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.20",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.21")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.21",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.22")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.22",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.23")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.23",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.24")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.24",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.25")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.25",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.26")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.26",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.27")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.27",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.28")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.28",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.29")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.29",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;
							cantidad = 1.0;
						}
					}

					if (data.getCodigo().equals("Tal6.30")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.30",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 1.0;

							Double prestaciones = cantidad * lista.get(0).getValorUnitario();

							// desarrollo el calculo del recurso de inversion
							valorUnitario = lista.get(0).getValorUnitario() + prestaciones;
							Double calculoOyM = resultadoCalculoInversion;

						}
					}

					if (data.getCodigo().equals("Tal6.31")) {
						// RESULTADO CALCULO DE INVERSION
						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.31",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							cantidad = 6.0;

							// Double calculoOyM = valorUnitario;
							// cantidad = calculoOyM;
						}
					}

					if (data.getCodigo().equals("Tal6.32") && b5 != null) {

						Double prestaciones = 6.0;

						// =(B5-C94)/(3600*C59)
						Double c94 = b5 * 0.01;
						cantidad = (b5 - c94) / (3600 * prestaciones);
					}

					if (data.getCodigo().equals("Tal6.33") && factorMM != null) {

						Double resultadoCalculoInversion = 0.0;
						Double PersonalOpCalifOperadores = 0.0;
						Double calDedicacion = 0.0;
						Double calCantidad = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.33",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							// calculo de dedicacion
							if (b2 < 0.01) {
								calDedicacion = 0.125;
							} else if (b2 < 0.09) {
								calDedicacion = 0.25;
							} else if (b2 < 0.7) {
								calDedicacion = 0.5;
							} else if (b2 > 0.7) {
								calDedicacion = 0.5;
							} else {
								calDedicacion = 0.5; // Caso adicional si B2 es exactamente 0.7, por la lÃ³gica dada
							}
							;

							// calculo de cantidad
							if (b2 < 0.01) {
								calCantidad = 0.125;
							} else if (b2 < 0.09) {
								calCantidad = 0.25;
							} else if (b2 < 0.7) {
								calCantidad = 0.5;
							} else {
								calCantidad = 0.5;
							}

							cantidad = calCantidad * calDedicacion;
							valorUnitario = valorUnitario * 12;

						}
					}

					if (data.getCodigo().equals("Tal6.34") && factorMM != null) {

						Double calcuDedic = 0.0;
						Double cantiCalculado = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.34",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							// calculo de dedicacion
							if (b2 < 0.01) {
								calcuDedic = 0.125;
							} else if (b2 < 0.09) {
								calcuDedic = 0.25;
							} else if (b2 < 0.7) {
								calcuDedic = 0.5;
							} else if (b2 > 0.7) {
								calcuDedic = 0.5;
							} else {
								calcuDedic = 0.5;
							}
							;

							// calculo de cantidad
							if (b2 < 0.01) {
								cantiCalculado = 0.125;
							} else if (b2 < 0.09) {
								cantiCalculado = 0.25;
							} else if (b2 < 0.7) {
								cantiCalculado = 0.5;
							} else if (b2 > 0.7) {
								cantiCalculado = 1.0;
							}

							cantidad = cantiCalculado * calcuDedic;
							valorUnitario = valorUnitario * 12;

						}
					}

					if (data.getCodigo().equals("Tal6.35") && factorMM != null) {

						Double cantidadCALC = 0.0;
						Double dedicacCalc = 0.0;

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.35",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							// calculo dedicacion
							if (b2 < 0.01) {
								dedicacCalc = 0.125;
							} else if (b2 < 0.09) {
								dedicacCalc = 0.25;
							} else if (b2 < 0.7) {
								dedicacCalc = 0.5;
							} else if (b2 > 0.7) {
								dedicacCalc = 0.5;
							} else {
								dedicacCalc = 0.5; // Caso adicional si B2 es exactamente 0.7, por la lÃ³gica dada
							}
							;

							// calculo cantidad
							if (b2 < 0.01) {
								cantidadCALC = 0.125;
							} else if (b2 < 0.09) {
								cantidadCALC = 0.25;
							} else if (b2 < 0.7) {
								cantidadCALC = 0.5;
							} else if (b2 > 0.7) {
								cantidadCALC = 1.0;
							}

							cantidad = dedicacCalc * cantidadCALC;
							valorUnitario = valorUnitario * 12;
						}
					}

					if (data.getCodigo().equals("Tal6.36") && b2 != null && b7 != null && b8 != null) {

						Double formula = 0.4 * (b2 * 86400 * 1000 * 0.85) / (b7 * b8);
						Double resultadoRedondeado = (Double) Math.floor(formula);
						cantidad = resultadoRedondeado;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.37") && factorMM != null) {

						String tipoTecnologia = "laguna_alta";
						Object[] condicion = { "tipoTecnologia", true, tipoTecnologia, "=", "codigo", true, "Tal6.37",
								"=" };
						List<RecursosTtagua> lista = (tipoTecnologia != null)
								? businessDelegator2View.findByCriteriaInRecursosTtagua(condicion, null, null)
								: null;
						if (lista != null && lista.size() > 0) {

							// calculo cantidad
							valorUnitario = valorUnitario * 12;

							if (b2 < 0.01) {
								cantidad = 0.15 * b2 * 86400;
							} else if (b2 < 0.09) {
								cantidad = 0.03 * b2 * 86400;
							} else if (b2 < 0.7) {
								cantidad = b2 * 0.01 * 86400;
							} else if (b2 > 0.7) {
								cantidad = 0.02 * b2 * 86400;
							}

						}
					}

					if (data.getCodigo().equals("Tal6.38") && b2 != null) {
						// =(SI(B2<0.01,0.35*B2*86400,SI(B2<0.09,0.05*B2*86400,SI(B2<0.7,B2*0.025*86400,SI(B2>0.7,0.045*B2*86400)))))

						Double formula = 0.0;

						if (b2 < 0.01) {
							formula = 0.35 * b2 * 86400;
						} else if (b2 < 0.09) {
							formula = 0.05 * b2 * 86400;
						} else if (b2 < 0.7) {
							formula = b2 * 0.025 * 86400;
						} else if (b2 > 0.7) {
							formula = 0.045 * b2 * 86400;
						}
						cantidad = formula;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.39") && b2 != null) {
						// =SI(B2<0.01,1,SI(B2<0.09,2,SI(B2<0.7,3,SI(B2>0.7,3))))

						Double formula = 0.0;

						if (b2 < 0.01) {
							formula = 1.0;
						} else if (b2 < 0.09) {
							formula = 2.0;
						} else if (b2 < 0.7) {
							formula = 3.0;
						} else if (b2 > 0.7) {
							formula = 3.0;
						}

						cantidad = formula;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.40") && b2 != null) {
						// =SI(B2<0.01,0,SI(B2<0.09,0.25,SI(B2<0.7,0.25,SI(B2>0.7,0.5))))

						Double formulaDedi = 0.0;

						if (b2 < 0.01) {
							formulaDedi = 0.0;
						} else if (b2 < 0.09) {
							formulaDedi = 0.25;
						} else if (b2 < 0.7) {
							formulaDedi = 0.5;
						} else if (b2 > 0.7) {
							formulaDedi = 1.0;
						}

						cantidad = formulaDedi * 1;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.41") && b2 != null) {
						// =SI(B2<0.01,0,SI(B2<0.09,0.25,SI(B2<0.7,0.25,SI(B2>0.7,0.5))))
						Double formulaDedi = 0.0;

						if (b2 < 0.01) {
							formulaDedi = 0.0;
						} else if (b2 < 0.09) {
							formulaDedi = 0.25;
						} else if (b2 < 0.7) {
							formulaDedi = 0.5;
						} else if (b2 > 0.7) {
							formulaDedi = 1.0;
						}

						cantidad = formulaDedi * 1;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.42") && b2 != null) {
						// =SI(B2<0.01,0.25,SI(B2<0.09,1,SI(B2<0.7,1,SI(B2>0.7,2))))

						Double formulaDedi = 0.0;

						if (b2 < 0.01) {
							formulaDedi = 0.25;
						} else if (b2 < 0.09) {
							formulaDedi = 1.0;
						} else if (b2 < 0.7) {
							formulaDedi = 2.0;
						} else if (b2 > 0.7) {
							formulaDedi = 3.0;
						}

						cantidad = formulaDedi * 3.0;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.43") && b2 != null) {
						// =SI(B2<0.01,0,SI(B2<0.09,0.125,SI(B2<0.7,0.25,SI(B2>0.7,0.5))))

						Double formulaDedi = 0.0;

						if (b2 < 0.01) {
							formulaDedi = 0.0;
						} else if (b2 < 0.09) {
							formulaDedi = 0.125;
						} else if (b2 < 0.7) {
							formulaDedi = 0.25;
						} else if (b2 > 0.7) {
							formulaDedi = 0.5;
						}

						cantidad = formulaDedi * 1.0;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.44") && b2 != null) {
						// =B2/0.09

						Double formulacanti = b2 / 0.09;
						cantidad = formulacanti;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.45") && b2 != null) {

						cantidad = 1.0;
						valorUnitario = (biogas * 0.03);
					}

					if (data.getCodigo().equals("Tal6.46")) {

						cantidad = 1.0;
						valorUnitario = Bombeolodos * 0.03;
					}

					if (data.getCodigo().equals("Tal6.47")) {

						cantidad = 0.0;
					}

					if (data.getCodigo().equals("Tal6.48")) {

						cantidad = 0.0;
					}

					if (data.getCodigo().equals("Tal6.49")) {

						cantidad = 0.0;
					}

					if (data.getCodigo().equals("Tal6.50")) {

						cantidad = 0.0 * 7200000;
					}

					if (data.getCodigo().equals("Tal6.51")) {

						cantidad = 0.0;
					}

					if (data.getCodigo().equals("Tal6.52")) {
						// Double calculoDec = 0.0;

						// calculoDec = 9.8*15*24/(0.75*0.9);-- duda si dedicacion se se coloca en la
						// formula

						cantidad = numeroUnidades;

					}

					if (data.getCodigo().equals("Tal6.53")) {

						cantidad = 0.0;

					}

					if (data.getCodigo().equals("Tal6.54") && b5 != null) {

						Double bombeo = b5 / (3600 * 6.0);
						Double cantcalcu = (bombeo) * 10.2 * 4.0 * 6.0 / (0.5 * 0.5);
						Double formulaAnte = cantcalcu;

						// =(C60)*$C$58*$C$55*C59/($C$56*$C$57)

						cantidad = 1.0 * formulaAnte * 30;
						valorUnitario = valorUnitario * 12;
					}

					if (data.getCodigo().equals("Tal6.55")) {

						cantidad = 0.0;

					}

					if (data.getCodigo().equals("Tal6.56")) {
						Double calculocanti = 0.0;
						Double calcudec = 0.0;

						calcudec = b5 * 0.01;

						if (calcudec < 10) {
							calculocanti = 1.0;
						} else if (calcudec < 20) {
							calculocanti = 2.0;
						} else if (calcudec < 30) {
							calculocanti = 3.0;
						} else if (calcudec < 40) {
							calculocanti = 4.0;
						} else if (calcudec < 50) {
							calculocanti = 5.0;
						} else {
							calculocanti = 6.0; // Cualquier valor mayor o igual a 50
						}

						cantidad = calculocanti;
						valorUnitario = valorUnitario * 12;

					}
					if (data.getCodigo().equals("Tal6.57")) {
						Double calculDeDic = 0.0;
						Double cantiCalc = 0.0;

						// =C87*D87*E87*30
						calculDeDic = (b5 * 0.001 / 0.08) / 10;

						cantidad = calculDeDic * 1;
						valorUnitario = valorUnitario * 12;

						// =(B5*0,001/0,08)/10
					}

					if (data.getCodigo().equals("Tal6.58")) {

						cantidad = 0.0;

					}

					if (data.getCodigo().equals("Tal6.59")) {
						Double resuldedic = 0.0;

						// SI(C96<0.01;0;SI(B96<0.09;0.25;SI(B96<0.7;0.5;SI(B96>0.7;1))))

						valorUnitario = valorUnitario * 1.64;

						if (b2 < 0.01) {
							resuldedic = 0.0;
						} else if (b2 < 0.09) {
							resuldedic = 0.25;
						} else if (b2 < 0.7) {
							resuldedic = 0.5;
						} else if (b2 > 0.7) {
							resuldedic = 1.0;
						}

						cantidad = resuldedic;
						valorUnitario = (valorUnitario * 1.64) * 12;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}
				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}
					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
					txtsubtotalRecursos.setValue(subTotalRecursos);
					txtsubtotalCostoOcv.setValue(subTotalRecursos * numeroDeUnidad);
					subtotalCostoOcv = FacesUtils.checkDouble(getTxtsubtotalCostoOcv());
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
					totalCostoOcvPrimerAnio = FacesUtils.checkDouble(getTxttotalCostoOcvPrimerAnio());
					txttotalCostoOcvPrimerProyectado.setValue(Math.pow(1.03, 16.0) * totalCostoOcvPrimerAnio);
				}

			}
		}

	}

	public void cargarRecursos_tanque_septico() throws Exception {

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

		Double porcentajeevacuacionlodos = FacesUtils.checkDouble(txtDeVariable9);
		porcentajeevacuacionlodos = porcentajeevacuacionlodos / 100;
		// ingresadas por el usu
		Double porcentajeespumasrelacionnvolumenlodos = FacesUtils.checkDouble(txtDeVariable10);
		porcentajeespumasrelacionnvolumenlodos = porcentajeespumasrelacionnvolumenlodos / 100;
		// ingresadas por el usu
		Double factorrdependedelintervaloderetirodelodosrDE = FacesUtils.checkDouble(txtZaldVariable1);
		// ingresadas por el usu
		Double profundidadm = FacesUtils.checkDouble(txtArVariable1);

		Double areadelprimercompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable5);
		Double areadelsegundocompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable8);
		Double largodelprimercompartimientoL1ND = FacesUtils.checkDouble(txtArVariable6);
		Double largodelsegundocompartimientoL1ND = FacesUtils.checkDouble(txtArVariable9);
		Double anchototal = FacesUtils.checkDouble(txtArVariable7);
		Double largoTotallND = FacesUtils.checkDouble(txtArVariable3);
		Double anchotoTal = FacesUtils.checkDouble(txtArVariable4);
		Double caudalUnidad = FacesUtils.checkDouble(txtDeVariable4);

		Double excavasion = 1.8;
		Double bordeLibre = 0.35;
		Double espesor = 0.2;
		Double espesorLosa = 0.25;

		// Guardan variables para las operaciones
		Double excavacionamaquinahastalaprofundidadrequerida = 0.0;
		Double rellenoconmaterialseleccionadodelsitiocompactadoal90PM = 0.0;
		Double suministroyvaciadodeconcretosimpleparasolado = 0.0;
		Double suministroyvaciadodeconcretoestructural3000Psi = 0.0;
		Double Suministrocortefiguracionycolocaciondeaceroderefuerzo = 0.0;
		Double impermeabilizaciondeestructurasconSIKAGUARD63osimilar = 0.0;
		Double juntasdecontruccion = 0.0;
		Double empradizacion = 0.0;
		Double cerramiento = 0.0;
		if (dataDetalle != null) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetalle) {
				dataDetalle.remove(data);

			}
			dataDetalle = null;
		} else {

			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetalle == null || dataDetalle.size() == 0) {
						dataDetalle = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							dto.setColorTipoCosto("#E4F6F5");
						}
						if (data.getTipoRecurso().equals("INVERSION")) {
							dto.setColorTipoCosto("#F8FECC");
						}
					}
					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValoruniseptico() != null) {
						valorUnitario = data.getValoruniseptico().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);

					if (data.getCodigo().equals("Tal1.01") && numeroDeUnidad != null
							&& areadelprimercompartimientoAr1ND != null && areadelsegundocompartimientoAr1ND != null
							&& excavasion != null) {
						Double constante = 1.2;
						cantidad = (numeroDeUnidad
								* (areadelprimercompartimientoAr1ND + areadelsegundocompartimientoAr1ND)) * excavasion
								* constante;
						excavacionamaquinahastalaprofundidadrequerida = cantidad;

					}
					if (data.getCodigo().equals("Tal1.02") && excavacionamaquinahastalaprofundidadrequerida != null) {

						Double constante1 = 0.2;
						Double constante2 = 1.1;
						cantidad = constante1 * excavacionamaquinahastalaprofundidadrequerida / constante2;
						rellenoconmaterialseleccionadodelsitiocompactadoal90PM = cantidad;
					}
					if (data.getCodigo().equals("Tal1.03") && excavacionamaquinahastalaprofundidadrequerida != null
							&& rellenoconmaterialseleccionadodelsitiocompactadoal90PM != null) {

						Double constante = 0.9;
						cantidad = (excavacionamaquinahastalaprofundidadrequerida
								- rellenoconmaterialseleccionadodelsitiocompactadoal90PM) / constante;

					}
					if (data.getCodigo().equals("Tal1.04") && excavacionamaquinahastalaprofundidadrequerida != null
							&& profundidadm != null) {

						Double constante = 0.2;
						cantidad = constante * (excavacionamaquinahastalaprofundidadrequerida / profundidadm);

					}
					if (data.getCodigo().equals("Tal1.05") && espesor != null
							&& largodelprimercompartimientoL1ND != null && largodelsegundocompartimientoL1ND != null
							&& anchototal != null) {

						Double constante = 0.05;
						Double constante2 = 3.0;
						Double constante3 = 2.0;
						cantidad = constante * ((espesor * constante2 + largodelsegundocompartimientoL1ND
								+ largodelprimercompartimientoL1ND) + (espesor * constante3 + anchototal));
						suministroyvaciadodeconcretosimpleparasolado = cantidad;

					}
					if (data.getCodigo().equals("Tal1.06") && largoTotallND != null && bordeLibre != null
							&& espesorLosa != null && profundidadm != null && espesor != null
							&& largodelprimercompartimientoL1ND != null && largodelsegundocompartimientoL1ND != null
							&& anchototal != null) {

						Double constante1 = 2.0;
						Double constante2 = 3.0;

						cantidad = (profundidadm + bordeLibre)
								* (largodelprimercompartimientoL1ND + largodelsegundocompartimientoL1ND
										+ constante2 * espesor)
								* constante1 * espesor
								+ (profundidadm + bordeLibre) * (constante2 * anchototal) * espesor + espesorLosa
										* (anchototal + espesor * constante1) * (largoTotallND + constante2 * espesor);
						suministroyvaciadodeconcretoestructural3000Psi = cantidad;

					}
					if (data.getCodigo().equals("Tal1.08") && suministroyvaciadodeconcretoestructural3000Psi != null) {

						cantidad = 100 * suministroyvaciadodeconcretoestructural3000Psi;

					}
					if (data.getCodigo().equals("Tal1.09") && suministroyvaciadodeconcretoestructural3000Psi != null) {

						cantidad = suministroyvaciadodeconcretoestructural3000Psi * 0.25;

					}

					if (data.getCodigo().equals("Tal1.15")) {

						Double constante1 = 1.0;

						cantidad = (constante1);

					}

					if (data.getCodigo().equals("Tal6.74")) {

						Double constante1 = 1.0;

						cantidad = (constante1);

					}
					if (data.getCodigo().equals("Tal4.01")) {

						Double constante1 = 30.0;

						cantidad = (constante1);

					}
					if (data.getCodigo().equals("Tal4.04") && anchototal != null && largoTotallND != null) {

						Double constante1 = 5.0;
						Double constante2 = 4.0;
						Double constante3 = 0.5;

						cantidad = ((largoTotallND + constante1) * (anchototal + constante1));
						empradizacion = cantidad;
						cantidad = constante2 * Math.pow(cantidad, constante3);
						cerramiento = cantidad;
					}
					if (data.getCodigo().equals("Tal4.05") && empradizacion != null) {

						cantidad = empradizacion;
					}
					if (data.getCodigo().equals("Tal4.03")) {

						cantidad = 1.0;
					}

					if (data.getCodigo().equals("Tal5.01")) {

						cantidad = 1.0;
					}

					// Suministro y colocaciÃ³n de baranda HG, DiÃ¡metro 1Â½
					if (data.getCodigo().equals("Tal1.14") && anchotoTal != null && largoTotallND != null) {

						cantidad = anchotoTal + largoTotallND;
					}

					// TuberÃ­a de alimentaciÃ³n 8
					if (data.getCodigo().equals("Tal2.01") && largoTotallND != null) {

						cantidad = 2 * largoTotallND * 1.5;
					}

					// tuberia 10
					if (data.getCodigo().equals("Tal2.02") && largoTotallND != null) {

						cantidad = largoTotallND;
					}

					// Suminis, transpor e insta de la tube de extra y man de lodos
					if (data.getCodigo().equals("Tal2.03") && largoTotallND != null) {

						cantidad = 2 * largoTotallND * 1.5;
					}

					// SISTEMA DE BOMBEO LODOS
					if (data.getCodigo().equals("Tal3.02") && caudalUnidad != null && numeroDeUnidad != null) {

						cantidad = 40 * (caudalUnidad * numeroDeUnidad) / 700;
					}

					// SISTEMA DE MANEJO DE BIOGAS
					if (data.getCodigo().equals("Tal3.03") && caudalUnidad != null && numeroDeUnidad != null) {

						cantidad = caudalUnidad / (850 * numeroDeUnidad);
					}

					// andenes
					if (data.getCodigo().equals("Tal4.06") && largoTotallND != null && anchotoTal != null) {

						cantidad = 2 * largoTotallND + 2 * anchotoTal;
					}

					// via interna Tal4.07
					if (data.getCodigo().equals("Tal4.07") && cerramiento != null && anchotoTal != null) {

						cantidad = cerramiento / 1000;
					}

					cantidad = (double) Math.round((cantidad) * 1000) / 1000;
					dto.setCantidad(cantidad);
					Double valorTotal = valorUnitario * cantidad;
					valorTotal = (double) Math.round((valorTotal) * 1000) / 1000;
					dto.setValorTotal(valorTotal);
					if (valorTotal != 0.0) {
						dataDetalle.add(dto);
					}
				}
				Double subTotalRecursos = 0.0;
				Double subTotalOM = 0.0;
				if (dataDetalle != null && dataDetalle.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetalle) {
						if (dataDet.getTipoRecurso().equals("INVERSION")) {
							subTotalRecursos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("MANTENIMIENTO - OPERACION")) {
							subTotalOM += dataDet.getValorTotal();
						}
					}

					Double subtotalCostoOcv = 0.0;
					Double subtotalCostoOcvUtilidad = 0.0;
					Double subtotalCostoOcvAdministracion = 0.0;
					Double subtotalCostoOcvImprevistos = 0.0;
					Double subtotalCostoOcvIvaSobreUtilidad = 0.0;
					Double subtotalCostoOcvIvaEquipos = 0.0;
					Double totalCostoOcvPrimerAnio = 0.0;
					txtsubtotalOM.setValue(subTotalOM);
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
	}

	// termina recursos

	public void onCellEditEventos(CellEditEvent evt) throws Exception {

		// caso 1 : la tabla transaccional no tiene valores Long datCompras =

		selectTecDetalle = (TecnologiaTratamientoAguaDetalleDTO) (evt.getComponent().getAttributes()
				.get("selectTecDetalle"));
		if (selectTecDetalle.getTecnologiaTratamientoAguaDetalleId() != null) {
			Long TecnoDetalleid = selectTecDetalle.getTecnologiaTratamientoAguaDetalleId().longValue();
			Long tecnologiTrtamientoId = null;
			if (selectTecDetalle.getTecnologiaTratamientoAguaUASBCircu() != null) {
				tecnologiTrtamientoId = selectTecDetalle.getTecnologiaTratamientoAguaUASBCircu().longValue();
			}

			String columnaCell = evt.getColumn().getHeaderText();
			TecnologiaTratamientoAguaDetalle entityTecnologiaTratamientoAguaDetalle = null;
			Object oldValue = evt.getOldValue();
			Object newValue = evt.getNewValue();

			if (newValue != null) {

				if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("uasb_circular")) {
					TecnologiaTratamientoAguaUasbcircu entityUasb = new TecnologiaTratamientoAguaUasbcircu();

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

					if (columnaCell.equals("Observacionn")) {

						entityTecnologiaTratamientoAguaDetalle
								.setObservacion(String.valueOf(evt.getNewValue().toString()));

					}

					entityTecnologiaTratamientoAguaDetalle.setTecnologiaTratamientoAguaUASBCircu(entityUasb);
					businessDelegator2View
							.updateTecnologiaTratamientoAguaDetalle(entityTecnologiaTratamientoAguaDetalle);

					selectTecDetalle = null;
					entityTecnologiaTratamientoAguaDetalle = null;

					dataDetalle = null;
					dataDetalle = businessDelegator2View
							.getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(tecnologiTrtamientoId);

				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("tanque_sep")) {

				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("sedimentador_pri")) {

					TecnologiaTratamientoAguaSediprima entitySedimentadorPri = new TecnologiaTratamientoAguaSediprima();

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

					if (columnaCell.equals("Observacion")) {

						entityTecnologiaTratamientoAguaDetalle
								.setObservacion(String.valueOf(evt.getNewValue().toString()));

					}

					entityTecnologiaTratamientoAguaDetalle
							.setTecnologiaTratamientoAguaSedimentador(entitySedimentadorPri);
					businessDelegator2View
							.updateTecnologiaTratamientoAguaDetalle(entityTecnologiaTratamientoAguaDetalle);

					selectTecDetalle = null;
					entityTecnologiaTratamientoAguaDetalle = null;

					dataDetalle = null;
					dataDetalle = businessDelegator2View
							.getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(tecnologiTrtamientoId);

				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("facultiva")
						|| tipoTecnologiaFinal.equals("facultiva_Bafles")) {

					TecnologiaTratamientoAguaFacultiva entityFacultativs = new TecnologiaTratamientoAguaFacultiva();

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

					if (columnaCell.equals("Observacion")) {

						entityTecnologiaTratamientoAguaDetalle
								.setObservacion(String.valueOf(evt.getNewValue().toString()));

					}

					entityTecnologiaTratamientoAguaDetalle.setTecnologiaTratamientoAguaFacultativa(entityFacultativs);
					businessDelegator2View
							.updateTecnologiaTratamientoAguaDetalle(entityTecnologiaTratamientoAguaDetalle);

					selectTecDetalle = null;
					entityTecnologiaTratamientoAguaDetalle = null;

					dataDetalle = null;
					dataDetalle = businessDelegator2View
							.getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(tecnologiTrtamientoId);

				} else if (tipoTecnologiaFinal != null && tipoTecnologiaFinal.equals("filtro_anaero")) {

				}

			}

		}

	}

	public void primario_secun() {

		String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecun);

		if (priamrioSecun.equals("Primaria")) {

			txtTipoTecnologia.setDisabled(false);

			tipoTecnologia2.setValue(null);
			tipoTecnologia2.setDisabled(true);

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		} else {

			txtTipoTecnologia.setDisabled(false);

			tipoTecnologia2.setDisabled(false);

		}

		ocultarTecnologias();

	}

	public void tipo_Tecnologia2() {

		String tipo_Tecnologia2 = FacesUtils.checkString(tipoTecnologia2);
		String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecun);

		if (priamrioSecun.equals("Primaria")) {

			// desbloqueo falcultativa

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		}

		if (tipo_Tecnologia2.equals("facultiva_Bafles") || tipo_Tecnologia2.equals("facultiva")) {

			// desbloqueo falcultativa

			disable_facultiva = "false";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		}

		if (tipo_Tecnologia2.equals("humedal")) {

			// desbloqueo humedal

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "false";

			activeTapIndex = 0;

		}
		if (tipo_Tecnologia2.equals("filtro_anaero")) {

			// desbloqueo filtro_anaero

			disable_facultiva = "true";
			disable_filtroAnaero = "false";
			disable_humedal = "true";

			activeTapIndex = 0;

		}

	}

	public void tipo_tecnologia() {
		tipoTecnologiaFinal = FacesUtils.checkString(txtTipoTecnologia);

		String tipoDeTecnologias = FacesUtils.checkString(txtTipoTecnologia);

		if (tipoDeTecnologias.equals("uasb_circular")) {

			// desbloqueo uasb circular

			disable_laguna = "true";
			disable_sediprimario = "true";
			disable_uasbcircu = "false";
			disable_tanque = "true";
			activeTapIndex = 0;

		}

		if (tipoDeTecnologias.equals("sedimentador_pri")) {

			// desbloqueo sedimentador primario

			disable_laguna = "true";
			disable_sediprimario = "false";
			disable_uasbcircu = "true";
			disable_tanque = "true";

			activeTapIndex = 0;

		}

		if (tipoDeTecnologias.equals("tanque_sep")) {

			// desbloqueo sedimentador primario

			disable_laguna = "true";
			disable_sediprimario = "true";
			disable_uasbcircu = "true";
			disable_tanque = "false";

			activeTapIndex = 0;

		}

		if (tipoDeTecnologias.equals("laguna_altat")) {

			// desbloqueo laguna_altat

			disable_laguna = "false";
			disable_sediprimario = "true";
			disable_uasbcircu = "true";
			disable_tanque = "true";

			activeTapIndex = 0;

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

			Double resultado = poblacioncenso2018;
			Double resultadoRedondeado = (Double) Math.floor(resultado);
			txtDdPoblacionActual.setValue(resultadoRedondeado);
			poblacionactual = FacesUtils.checkDouble(txtDdPoblacionActual);
		}

		if (poblacionactual != null && tasageografica != null && periododisenio != null) {
			Double resultado = (poblacionactual * Math.pow((1 + tasageografica), periododisenio));
			Double resultadoRedondeado = (Double) Math.floor(resultado);
			txtDdPoblacionEsperada.setValue(resultadoRedondeado);
			poblacionesperada = FacesUtils.checkDouble(txtDdPoblacionEsperada);
		}
		if (poblacionesperada != null && numerohabitantesxvivienda != null) {

			Double resultado = (poblacionesperada / numerohabitantesxvivienda);
			Double resultadoRedondeado = (Double) Math.floor(resultado);
			txtDdNumeroDeUsuarios.setValue(resultadoRedondeado);
			numerousuarios = FacesUtils.checkDouble(txtDdNumeroDeUsuarios);
		}
		// final

		// Datos ingresados caudal de diseÃ±o
		Double DotacionNeta = FacesUtils.checkDouble(txtCddDotacionNeta);
		Double coberturaAlcantarillado = FacesUtils.checkDouble(txtCddCoberturaDeAlcantarillado);
		Double factorRetorno = FacesUtils.checkDouble(txtCddFactorDeRetorno);
		Double factorProduccionAguasRIndustri = FacesUtils
				.checkDouble(txtCddFactorProduccionDeAguasResidualesIndustriales);
		Double areaIndustri = FacesUtils.checkDouble(txtCddAreaIndustrial);
		Double factorProduccionAguasRComerci = FacesUtils
				.checkDouble(txtCddFactorProduccionDeAguasResidualesComerciales);
		Double areaComerial = FacesUtils.checkDouble(txtCddAreaComercial);
		Double factorProduccionAguasRInstitucio = FacesUtils
				.checkDouble(txtCddFactorProduccionDeAguasResidualesInstitucionales);
		Double areaInstitu = FacesUtils.checkDouble(txtCddAreaInstitucionales);
		Double areaInfiltracionHas = FacesUtils.checkDouble(txtCddAreaInfiltracionHas);
		Double infiltracionHas = FacesUtils.checkDouble(txtCddInfiltracionLshas);

		// calculos caudal de diseÃ±o
		Double caudalAguaDomesticas = 0.0;
		Double caudalAguaIndustriales = 0.0;
		Double caudalAguaComercial = 0.0;
		Double caudalAguaInstitu = 0.0;
		Double caudalTotalDeAguas = 0.0;
		Double caudalDeinfiltracion = 0.0;
		Double qMedioLs = 0.0;

		// inicio calculos caudales de diseÃ±o
		if (poblacionesperada != null && DotacionNeta != null && factorRetorno != null
				&& coberturaAlcantarillado != null) {

			Double constante = 86400.0;
			Double resultado = (poblacionesperada * DotacionNeta * factorRetorno * coberturaAlcantarillado) / constante;

			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalDeAguasResidualesDomesticas.setValue(resultadoRedondeado);
			caudalAguaDomesticas = FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesDomesticas);
		}

		if (factorProduccionAguasRIndustri != null && areaIndustri != null) {
			Double resultado = (factorProduccionAguasRIndustri * areaIndustri);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalDeAguasResidualesIndustriales.setValue(resultadoRedondeado);
			caudalAguaIndustriales = FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesIndustriales);
		}

		if (factorProduccionAguasRComerci != null && areaComerial != null) {
			Double resultado = (factorProduccionAguasRComerci * areaComerial);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalDeAguasResidualesComerciales.setValue(resultadoRedondeado);
			caudalAguaComercial = FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesComerciales);
		}

		if (factorProduccionAguasRInstitucio != null && areaInstitu != null) {
			Double resultado = (factorProduccionAguasRInstitucio * areaInstitu);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalDeAguasResidualesInstitucionales.setValue(resultadoRedondeado);
			caudalAguaInstitu = FacesUtils.checkDouble(txtCddCaudalDeAguasResidualesInstitucionales);
		}

		if (caudalAguaDomesticas != null && caudalAguaIndustriales != null && caudalAguaComercial != null
				&& caudalAguaInstitu != null) {

			Double resultado = (caudalAguaDomesticas + caudalAguaIndustriales + caudalAguaComercial
					+ caudalAguaInstitu);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalTotalDeAguasResiduales.setValue(resultadoRedondeado);
			caudalTotalDeAguas = FacesUtils.checkDouble(txtCddCaudalTotalDeAguasResiduales);
		}

		if (areaInfiltracionHas != null && infiltracionHas != null) {

			Double resultado = (areaInfiltracionHas * infiltracionHas);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddCaudalDeInfiltracionLs.setValue(resultadoRedondeado);
			caudalDeinfiltracion = FacesUtils.checkDouble(txtCddCaudalDeInfiltracionLs);
		}

		if (caudalTotalDeAguas != null && caudalDeinfiltracion != null) {

			Double resultado = (caudalTotalDeAguas + caudalDeinfiltracion);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCddQmedioLs.setValue(resultadoRedondeado);
			qMedioLs = FacesUtils.checkDouble(txtCddQmedioLs);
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
			Double fmh2L8 = (constanteL9 - constanteL7) / (constanteK9 - constanteK7);
			Double fmd1M6 = (constanteM7 - constanteM5) / (constanteK7 - constanteK5);
			Double fmd2M8 = (constanteM9 - constanteM7) / (constanteK9 - constanteK7);
			Double fmm1N6 = (constanteN7 - constanteN5) / (constanteK7 - constanteK5);
			Double fmm2N8 = (constanteN9 - constanteN7) / (constanteK9 - constanteK7);

			if (caudalTotalDeAguas <= constanteK5) {
				fmh = (constanteL5);
				txtFmh.setValue(fmh);

			}
			if (caudalTotalDeAguas > constanteK5) {
				fmh = (constanteL7 + (-constanteK7 + caudalTotalDeAguas) * fmh1L6);
				BigDecimal bd = new BigDecimal(fmh.toString());

				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmh.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK7) {
				fmh = (constanteL7);
				txtFmh.setValue(fmh);

			}
			if (caudalTotalDeAguas > constanteK7) {
				fmh = (constanteL9 - (constanteK9 - caudalTotalDeAguas) * fmh2L8);
				BigDecimal bd = new BigDecimal(fmh.toString());
				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmh.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK9) {
				fmh = (constanteL9);
				txtFmh.setValue(fmh);

			}
			if (caudalTotalDeAguas > constanteK9) {
				fmh = (constanteL9);
				txtFmh.setValue(fmh);
			}

			// fmd

			if (caudalTotalDeAguas <= constanteK5) {
				fmd = constanteM5;
				txtFmd.setValue(fmd);

			}
			if (caudalTotalDeAguas > constanteK5) {
				fmd = constanteM7 + (-constanteK7 + caudalTotalDeAguas) * fmd1M6;
				BigDecimal bd = new BigDecimal(fmd.toString());
				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmd.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK7) {
				fmd = constanteM7;
				txtFmd.setValue(fmd);

			}
			if (caudalTotalDeAguas > constanteK7) {
				fmd = constanteM9 - (constanteK9 - caudalTotalDeAguas) * fmd2M8;
				BigDecimal bd = new BigDecimal(fmd.toString());
				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmd.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK9) {
				fmd = constanteM9;
				txtFmd.setValue(fmd);

			}
			if (caudalTotalDeAguas > constanteK9) {
				fmd = constanteM9;
				txtFmd.setValue(fmd);
			}

			// fmm

			if (caudalTotalDeAguas <= constanteK5) {
				fmm = constanteN5;
				txtFmm.setValue(fmm);

			}
			if (caudalTotalDeAguas > constanteK5) {
				fmm = constanteN7 + (-constanteK7 + caudalTotalDeAguas) * fmm1N6;
				BigDecimal bd = new BigDecimal(fmm.toString());
				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmm.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK7) {
				fmm = constanteN7;
				txtFmm.setValue(fmm);

			}
			if (caudalTotalDeAguas > constanteK7) {
				fmm = constanteN9 - (constanteK9 - caudalTotalDeAguas) * fmm2N8;
				BigDecimal bd = new BigDecimal(fmm.toString());
				BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
				txtFmm.setValue(resultadoRedondeado);

			}
			if (caudalTotalDeAguas == constanteK9) {
				fmm = constanteN9;
				txtFmm.setValue(fmm);

			}
			if (caudalTotalDeAguas > constanteK9) {
				fmm = constanteN9;
				txtFmm.setValue(fmm);
			}

		}

		if (fmh != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmh * caudalTotalDeAguas + caudalDeinfiltracion;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtFmhCalcu.setValue(resultadoRedondeado);
			fmhCalculado = FacesUtils.checkDouble(txtFmhCalcu);
		}
		if (fmd != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmd * caudalTotalDeAguas + caudalDeinfiltracion;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtFmdCalcu.setValue(resultadoRedondeado);
			fmdCalculado = FacesUtils.checkDouble(txtFmdCalcu);
		}
		if (fmm != null && caudalTotalDeAguas != null && caudalDeinfiltracion != null) {
			Double resultado = fmm * caudalTotalDeAguas + caudalDeinfiltracion;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtFmmCalcu.setValue(resultadoRedondeado);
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
		Double caudalDeCadaReactor = qMedioLs;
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
		if (caudalDeCadaReactor != null && dboMgl != null && poblacionesperada != null && areaComerial != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (caudalDeCadaReactor * dboMgl * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcDbo5PercapitaKghabdia.setValue(resultadoRedondeado);
			dboAportesPerca = FacesUtils.checkDouble(txtApdcDbo5PercapitaKghabdia);
		}

		if (caudalDeCadaReactor != null && dqoMgl != null && poblacionesperada != null && areaComerial != null
				&& caudalTotalDeAguas != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (caudalDeCadaReactor * dqoMgl * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcDqoPercapitaKghabdia.setValue(resultadoRedondeado);
			dqoAportesPerca = FacesUtils.checkDouble(txtApdcDqoPercapitaKghabdia);
		}
		if (caudalDeCadaReactor != null && sstMlg != null && poblacionesperada != null && areaComerial != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (caudalDeCadaReactor * sstMlg * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcSstPercapitaKghabdia.setValue(resultadoRedondeado);
			sstAportesPerca = FacesUtils.checkDouble(txtApdcSstPercapitaKghabdia);
		}
		if (caudalDeCadaReactor != null && sulfatosPerca != null && poblacionesperada != null && areaComerial != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (caudalDeCadaReactor * sulfatosPerca * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcSulfatosPercapitaKghabdia.setValue(resultadoRedondeado);
		}
		if (qMedioLs != null && nitrogrnoTo != null && poblacionesperada != null && caudalDeCadaReactor != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (caudalDeCadaReactor * nitrogrnoTo * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcNitrogenoTotalPercapitaKghabdia.setValue(resultadoRedondeado);
		}
		if (caudalDeCadaReactor != null && eColiPercapita != null && poblacionesperada != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (eColiPercapita * caudalDeCadaReactor * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcEcoliPercapitaUfchabdia.setValue(resultadoRedondeado);
		}
		if (caudalDeCadaReactor != null && coliformesFeca != null && poblacionesperada != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (coliformesFeca * caudalDeCadaReactor * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtApdcColiformesFecalesPercapitaUfchabdia.setValue(resultadoRedondeado);
		}
		// preguntar porque algunas estan vacias en excel
		if (caudalDeCadaReactor != null && huevosHelmeticos != null && poblacionesperada != null) {
			Double constante = 86400.0;
			Double constante2 = 1000000.0;
			Double resultado = (huevosHelmeticos * caudalDeCadaReactor * constante / (poblacionesperada * constante2));
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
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
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtCcddDbo5AfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (dqoAportesPerca != null && poblacionesperada != null) {
			Double resultado = dqoAportesPerca * poblacionesperada;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(3, RoundingMode.HALF_UP);
			txtCcddDqoAfluenteKgdia.setValue(resultadoRedondeado);
		}
		if (sstAportesPerca != null && poblacionesperada != null) {
			Double resultado = sstAportesPerca * poblacionesperada;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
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

	// Metodo Alta tasa

	public void CalcularLagunaAlta() {

		// Ingresados o calculados en general
		Double caudalMaximoMensual = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);
		Double unidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);
		Double dqoMgl = FacesUtils.checkDouble(txtCdaDqomlgunificacion);
		Double dboMgl = FacesUtils.checkDouble(txtCdaDbomglunificacion);
		Double sstMgl = FacesUtils.checkDouble(txtCdaSstmglunificacion);
		Double coliformesF = FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100mlunificacion);
		Double huevosHel = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitrounificacion);
		Double cargaOrganicaKgDqo = (1.2); // MIRA
		Double velocidadMh = FacesUtils.checkDouble(txtDzmVelocidadmh);
		Double relacionB = FacesUtils.checkDouble(txtDzmRelacionlb);
		Double tiempoDRetencionTotalLAAT = FacesUtils.checkDouble(txtDzmTiempoDeRetencionTotalenLaathoras);
		Double talud = FacesUtils.checkDouble(txtDzsTalud);
		Double ProfundidadZsedi = FacesUtils.checkDouble(txtDzsProfundidadZonaDeSedimentacionm);
		Double relacionLBarriba = FacesUtils.checkDouble(txtDzsRelacionlbArriba);
		Double taTemperaturaAmbi = FacesUtils.checkDouble(txtCcddTaTemperaturaAmbienteocunificacion);
		Double espesorMuros = FacesUtils.checkDouble(txtLaguUsruEspesorDeMurosM);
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
		largoSedimentacion = 0.0;
		// caudal de cada reactor
		if (caudalMaximoMensual != null && unidades != null) {
			caucalDeCadaReactor = caudalMaximoMensual / unidades;
		}

		// Volumen m3
		if (caucalDeCadaReactor != null && dqoMgl != null && cargaOrganicaKgDqo != null) {
			Double resultado = dqoMgl * 86400.0 * caucalDeCadaReactor / (cargaOrganicaKgDqo * 1000000);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzmVolumenm3.setValue(resultadoRedondeado);
			volumenM3 = FacesUtils.checkDouble(txtDzmVolumenm3);
		}
		// Tiempo de retencion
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
		// Dimensionamiento zona de sedimentacion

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

			Double b89 = anchoSuperiorM;
			Double b91 = largoTotalAsumido;
			Double c89 = talud;
			Double d89 = ProfundidadZsedi;
			Double parte1 = b89 * b91;
			Double parte2 = (b89 - (2 * c89 * d89)) * (b91 - (2 * c89 * d89));
			Double parte3 = ((b89 - (2 * c89 * d89)) * (b91 - (2 * c89 * d89)) * b89 * b91);
			// =1,15*((B89*B91+(B89-(2*C89*D89))*(B91-(2*C89*D89))+((B89-(2*C89*D89))*(B91-(2*C89*D89))*B89*B91)^0,5)*D89/3)
			Double parte3Ele = Math.pow(parte3, 0.5);
			Double resultado = 1.15 * ((parte1 + parte2 + parte3Ele) * (d89 / 3));
			// =1,15*((B89*B91+(B89-(2*C89*D89))*(B91-(2*C89*D89))+((B89-(2*C89*D89))*(B91-(2*C89*D89))*B89*B91)^0,5)*D89/3)
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtDzsVolumenTotalCalculadom3.setValue(resultadoRedondeado);
			volumenTotalCalculadoM3 = FacesUtils.checkDouble(txtDzsVolumenTotalCalculadom3);
		}

		// LARGO SEDIMENTACION

		if (anchoSuperiorM != null && tiempoRetencionHoras != null) {
			Double resultado = tiempoRetencionHoras * anchoSuperiorM * 0.6;
			Double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			largoSedimentacion = resultadoRedondeado;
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
		if (tiempoRetencionH != null) {
			Double resultado = 1 - 0.7 * Math.pow(tiempoRetencionH, -0.5);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionCqoporcen.setValue(resultadoRedondeado);
			remociondqoporcen = FacesUtils.checkDouble(txtRmRemocionCqoporcen);
		}
		// remocion dbo
		if (tiempoRetencionH != null) {
			Double resultado = 1 - 0.68 * Math.pow(tiempoRetencionH, -0.35);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionDboporcen.setValue(resultadoRedondeado);
			remociondboporcen = FacesUtils.checkDouble(txtRmRemocionDboporcen);
		}
		// remocion sst
		if (remociondboporcen != null) {
			Double resultado = 0.85 * remociondboporcen;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRmRemocionSst.setValue(resultadoRedondeado);
			remocionsstporcen = FacesUtils.checkDouble(txtRmRemocionSst);
		}
		// kt
		if (taTemperaturaAmbi != null) {
			Double resultado = 2.6 * Math.pow(1.19, taTemperaturaAmbi - 20);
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
			Double resultado = 1
					- 0.14 * Math.pow(2.72, (-0.38 * (tiempoRetencionH + tiempoRetencionHoras) / 24)) / 100;
			// =1-(0,14*POTENCIA(2,72;(-0,38*(B82+B87)/24)))/100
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
			Double constante = 1000.0;
			Double constante1 = 86400.0;
			Double resultado = coliformesFeEfluente * caudalMaximoMensual * constante1 / constante;
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtCkgColiformesFecalesEfluenteUfc100ml.setValue(100.0);
			ckColiformesFEfluenteKg = FacesUtils.checkDouble(txtCkgColiformesFecalesEfluenteUfc100ml);
		}
		// huevos helmeticos
		if (huevosHelmeEfluente != null && caudalMaximoMensual != null) {
			Double constante = 1000.0;
			Double constante1 = 86400.0;
			Double resultado = huevosHelmeEfluente * caudalMaximoMensual * constante1 / constante;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtCkgHuevosDeHelmintosdia.setValue(resultadoRedondeado);
			ckHUevitosHelEfluenteKg = FacesUtils.checkDouble(txtCkgHuevosDeHelmintosdia);
		}
		// uasb rectangular

		// altura util
		if (alturaM != null) {
			txtLaguUsruAlturaUtilM.setValue(alturaM);
		}
		// altura total
		if (alturaM != null) {
			txtLaguUsruAlturaTotalM.setValue(alturaM + 1);
			alturaTotalM = FacesUtils.checkDouble(txtLaguUsruAlturaTotalM);
		}
		// profundidad de excavacion
		if (alturaTotalM != null) {
			txtLaguUsruProfundidadDeExcavacionM.setValue(alturaTotalM / 2);
		}
		// espesro muros
		if (espesorMuros != null && largoM != null) {
			Double resultado = (largoM + 2 * espesorMuros + 0.4);
			BigDecimal bd = new BigDecimal(resultado.toString());
			BigDecimal resultadoRedondeado = bd.setScale(2, RoundingMode.HALF_UP);
			txtLaguUsruL1M.setValue(resultadoRedondeado);

		}
	}

	// metodo facultativa

	// Calculos Facultiva
	public void calcularTecnologiaFacultiva() {

		// ingresados
		Double temperatura = FacesUtils.checkDouble(txtCdaTemperaturaunificacion);

		// DBO PRIMARIA
		Double dboMgl = 0.0;
		Double dboLaguna = FacesUtils.checkDouble(txtCdeDboEfluentemgl);
		if (dboLaguna != null && dboLaguna > 0.0) {
			dboMgl = dboLaguna;
		}

		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);
		Double h = FacesUtils.checkDouble(txtFacultivaH);
		Double s = FacesUtils.checkDouble(txtFacultivaS);
		Double bordeLibre = FacesUtils.checkDouble(txtFacultivaBordeLibre);
		Double bL = FacesUtils.checkDouble(txtFacultivaBL);
		Double bArribautilasumido = FacesUtils.checkDouble(txtFacultivaBArribaUtilAsumido);
		Double huevosHelmintos = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitrounificacion);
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
		Double qMedioLs = FacesUtils.checkDouble(txtCddQmedioLsunificacion);
		Double kt = 0.0;
		Double k1 = 0.0;
		Double trhhqf1 = 0.0;
		Double trhhqf2 = 0.0;
		Double trhhqf3 = 0.0;
		Double remcf = 0.0;
		Double dboEfluente = 0.0;
		String chequoCumple = "";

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

		// falta Volumen requerido

		if (chequoCumple != null) {
			if (chequoCumple == "No aceptado") {
				Double resultado = 4 * chequeoTrh * 86.4;
				txtFacultivaVolumenRequerido.setValue(resultado);
			} else {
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
			txtFacultivaVolumenUtil2.setValue(resultadoRedondeado);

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
			double resultado = 100 * (c12 - c12 * (0.14 * Math.pow(2.72, (-0.38 * c47)))
					* (0.14 * Math.pow(2.72, (-0.38 * c48))) * (0.14 * Math.pow(2.72, (-0.38 * c49)))) / c12;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtFacultivaPorcenRemHh.setValue(resultadoRedondeado);
		}
		// remDbo
		if (dboMgl != null && k1 != null && trhhqf1 != null && trhhqf2 != null && trhhqf3 != null) {
			Double resultado = 100
					* (dboMgl - (dboMgl / ((1 + (k1 * trhhqf1)) * (1 + (k1 * trhhqf2)) * (1 + (k1 * trhhqf3)))))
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

	}
	// metodo sedimentador

	public void calculoSedimentado() {

		// ingresados
		Double numeroUnidades = FacesUtils.checkDouble(txtsediNumerodeunidades);
		Double cargaSuperficialApli = FacesUtils.checkDouble(txtCrisediCargaSuperficialAplicadaM3m2d);
		Double alturaM = FacesUtils.checkDouble(txtCrisediAlturaM);
		Double temperaturaAfluente = FacesUtils.checkDouble(txtCcddTitemperaturaAfluenteocunificacion);
		String seccion = FacesUtils.checkString(txtCalsediSeccion);
		Double sedicircuEspesor = FacesUtils.checkDouble(txtDscsediEspesorDeMurosM);
		Double caudalMaximoHorario = FacesUtils.checkDouble(txtCaudalMaximoHorariounificacion);
		//////////
		// DATOS DE ENTRADA DE GENERALES
		Double dqoCalidadA = FacesUtils.checkDouble(txtCdaDqomlgunificacion);
		Double dboCalidadA = FacesUtils.checkDouble(txtCdaDbomglunificacion);
		Double sstCalidadA = FacesUtils.checkDouble(txtCdaSstmglunificacion);
		Double sulfatosCalidadA = FacesUtils.checkDouble(txtCdaSulfatosmglunificacion);
		Double nitrogenoCalidadA = FacesUtils.checkDouble(txtCdaNitrogenoTotalmglunificacion);
		Double ecoliUFCCalidadA = FacesUtils.checkDouble(txtCdaEcoliUfc100Mlunificacion);
		Double coliformesfecalesCalidadA = FacesUtils.checkDouble(txtCdaColiformesFecalesUfc100mlunificacion);
		Double huevoshelmitosCalidadA = FacesUtils.checkDouble(txtCdaHuevosDeHelmintosHuevoslitrounificacion);
		////////////////////////////////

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
			txtCalsediRemdqo.setValue(resultadoRedondeado);

		}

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
		// dqo efluente
		if (remocionDBO5 != null && dqoCalidadA != null) {
			Double resultado = (1 - remocionDBO5) * dqoCalidadA;
			Double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediDqoEfluenteMgl.setValue(resultadoRedondeado);
		}
		// DB05 efluente
		if (remocionDBO5 != null && dboCalidadA != null) {
			Double resultado = (1 - remocionDBO5) * dboCalidadA;
			Double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediDbo5EfluenteMgl.setValue(resultadoRedondeado);
		}
		// DB05 efluente
		if (remocionSST != null && sstCalidadA != null) {
			Double resultado = (1 - remocionSST) * sstCalidadA;
			Double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtRemosediSstEfluenteMgl.setValue(resultadoRedondeado);
		}

		// dimensionamineto sedimentador circular
		// diametro m
		if (seccion != null && areaXunidad != null) {

			Double resultado = 0.0;

			if (seccion.equals("Circular")) {
				resultado = Math.pow(areaXunidad * 4 / Math.PI, 0.5);
			} else if (seccion.equals("Cuadrado")) {
				resultado = Math.pow(areaXunidad, 0.5);
			} else if (seccion.equals("Retangular")) {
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
		// parametros de diseÃ±o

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

		// calculo de area
		Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaAreaUnificado);
		Double calculoArea = 0.0;
		Double diametroM = FacesUtils.checkDouble(txtDscsediDiametroM);

		if (distanciaLinderosArea != null && numeroUnidades != null && diametroM != null) {
			Double resultado = Math.pow(numeroUnidades * (diametroM + 2 * distanciaLinderosArea), 2);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			calculoAreafinal = (resultadoRedondeado);
			calculoArea = resultadoRedondeado;
		}

		// CALCULOS FIJOS DE LOS REM.

		if (calculoArea != null) {

			Double resultado = 0.5;

			txtCalsediRemsulfatos.setValue(resultado);
		}

		if (calculoArea != null) {

			Double resultado = 0.5;

			txtCalsediRemocionNitrogenoTotal.setValue(resultado);
		}

		if (calculoArea != null) {

			Double resultado = 0.5;

			txtCalsediRemocionEcoli.setValue(resultado);
		}

		if (calculoArea != null) {

			Double resultado = 0.5;

			txtCalsediRemocionColiformesFecales.setValue(resultado);
		}

		if (calculoArea != null) {

			Double resultado = 0.5;

			txtCalsediRemocionHuevosDeHelmintos.setValue(resultado);
		}

		// CALCULOS DE LOS EFLUENTES

		if (sulfatosCalidadA != null) {
			Double sulfatosrem = FacesUtils.checkDouble(txtCalsediRemsulfatos);

			Double resultado = (1 - sulfatosCalidadA) * sulfatosrem;

			txtRemosediSulfatosEfluenteMgl.setValue(resultado);
		}

		if (nitrogenoCalidadA != null) {
			Double nitro = FacesUtils.checkDouble(txtCalsediRemocionNitrogenoTotal);

			Double resultado = (1 - nitro) * nitrogenoCalidadA;

			txtRemosediNitrogenoTotalMgl.setValue(resultado);
		}

		if (ecoliUFCCalidadA != null) {
			Double ecoli = FacesUtils.checkDouble(txtCalsediRemocionEcoli);

			Double resultado = (1 - ecoli) * ecoliUFCCalidadA;

			txtRemosediEColiUfc100Ml.setValue(resultado);
		}

		if (coliformesfecalesCalidadA != null) {
			Double colif = FacesUtils.checkDouble(txtCalsediRemocionColiformesFecales);

			Double resultado = (1 - colif) * coliformesfecalesCalidadA;

			txtRemosediColiformesFecalesUfc100Ml.setValue(resultado);
		}

		if (huevoshelmitosCalidadA != null) {
			Double huevos = FacesUtils.checkDouble(txtCalsediRemocionHuevosDeHelmintos);

			Double resultado = (1 - huevos) * huevoshelmitosCalidadA;

			txtRemosediHuevosDeHelmintosHuevosl.setValue(resultado);
		}

	}

	// metodo tanque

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
			// Caudal de diseÃ±o (l/s) (Poblacion [MULTIPLICA] Dotacion [MULTIPLICA]
			// Coeficente de retorno) [DIVIDE] 86400) [SUMA] Caudal de infiltracion
			Double caudalInfiltra = 3.5;

			Double resultado = (((poblacion * dotacion * coedeRetorno) / 86400) + caudalInfiltra);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtDeVariable4.setValue(resultadoRedon);

		}

		if (poblacion != null && dotacion != null && numeroDeUnidad != null) {

			// Tiempo medio de retenciÃ³n hidrÃ¡ulico (dÃ­as) st

			Double constante1 = 1.5;
			Double constante2 = 0.3;
			Double Resultado1 = constante1 - (constante2 * Math.log10((poblacion / numeroDeUnidad) * dotacion));

			if (Resultado1 < 0.2) {
				Resultado1 = 0.2;
			} else {
				Resultado1 = constante1 - (constante2 * Math.log10((poblacion / numeroDeUnidad) * dotacion));
			}

			Double resultadoRedon = Math.round(Resultado1 * 100.0) / 100.0;

			txtZsVariable1.setValue(resultadoRedon);
			tiempodigestionlodos = FacesUtils.checkDouble(txtZsVariable1);
		}

		if (poblacion != null && dotacion != null && numeroDeUnidad != null && tiempodigestionlodos != null) {
			// Volumen de zona de sedimentaciÃ³n (m3)vs ND

			Double constante = 0.001;

			Double ResultadoVolumensedimentacion = constante * (poblacion / numeroDeUnidad) * dotacion
					* tiempodigestionlodos;

			Double resultadoRedon = Math.round(ResultadoVolumensedimentacion * 100.0) / 100.0;
			txtZsVariable2.setValue(resultadoRedon);

			volumendezonadesedimentacionm3vsnd = FacesUtils.checkDouble(txtZsVariable2);
		}

		if (temperatura != null) {
			// Tiempo requerido para la digestiÃ³nde lodos (dÃ­as) td ND

			Double resultado = (30 * Math.pow(1.035, (35 - temperatura)));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtZdVariable1.setValue(resultadoRedon);

			tiemporequeridoparaladigestionndlodosdastdND = FacesUtils.checkDouble(txtZdVariable1);

		}

		if (poblacion != null && tiemporequeridoparaladigestionndlodosdastdND != null && numeroDeUnidad != null) {
			// Volumen de la zona de sedimentaciÃ³n(m3) Vd ND

			Double resultado = ((0.5 * 0.001 * poblacion * tiemporequeridoparaladigestionndlodosdastdND)
					/ numeroDeUnidad);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtZdVariable2.setValue(resultadoRedon);
			volumendelazonadesedimentacionm3 = FacesUtils.checkDouble(txtZdVariable2);
		}

		if (poblacion != null && numeroDeUnidad != null && PeriododeretirodelodosnDE != null
				&& porcentajeevacuacionlodos != null && factorrdependedelintervaloderetirodelodosrDE != null) {

			// Volumen de almacenamiento de lodos(m3)
			volumendealmacenamientodelodosm3 = (factorrdependedelintervaloderetirodelodosrDE * poblacion
					* PeriododeretirodelodosnDE * porcentajeevacuacionlodos) / numeroDeUnidad;
			Double resultadoRedon = Math.round(volumendealmacenamientodelodosm3 * 100.0) / 100.0;
			txtZaldVariable2.setValue(resultadoRedon);

		}

		if (porcentajeespumasrelacionnvolumenlodos != null && volumendealmacenamientodelodosm3 != null) {
			// Volumen de almacenamiento de espumas (m3)

			Double resultado = (volumendealmacenamientodelodosm3 * porcentajeespumasrelacionnvolumenlodos);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtZaeVariable1.setValue(resultadoRedon);
			volumendealmacenamientodeespumasm3vend = FacesUtils.checkDouble(txtZaeVariable1);
		}

		if (porcentajeespumasrelacionnvolumenlodos != null && volumendelazonadesedimentacionm3 != null) {
			// Volumen Total (m3) Vt ND

			Double resultado = (volumendealmacenamientodeespumasm3vend + volumendezonadesedimentacionm3vsnd
					+ volumendealmacenamientodelodosm3 + volumendelazonadesedimentacionm3);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtVlteVariable1.setValue(resultadoRedon);
			volumentotalm3 = FacesUtils.checkDouble(txtVlteVariable1);
		}

		if (volumentotalm3 != null) {

			// Volumen del primer compartimiento (m3)
			Double resultado = (volumentotalm3 * 2 / 3);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtVlteVariable2.setValue(resultadoRedon);
			volumendelprimercompartimientom3 = FacesUtils.checkDouble(txtVlteVariable2);

		}
		if (volumentotalm3 != null) {

			// Volumen del segundo compartimiento (m3)
			Double resultado = (volumentotalm3 * 1 / 3);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtVlteVariable3.setValue(resultadoRedon);
			volumendelsegundocompartimientom3 = FacesUtils.checkDouble(txtVlteVariable3);
		}
		if (volumentotalm3 != null && profundidadm != null) {
			// Area del tanque sÃ©ptico (m2)
			Double resultado = (volumentotalm3 / profundidadm);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable2.setValue(resultadoRedon);
			areadeltanquesepticom2 = FacesUtils.checkDouble(txtArVariable2);

		}
		if (areadeltanquesepticom2 != null && relacionLargoAncho != null) {
			// Ancho Total
			Double resultado = (Math.sqrt(areadeltanquesepticom2 / relacionLargoAncho));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable4.setValue(resultadoRedon);
			anchototal = FacesUtils.checkDouble(txtArVariable4);
		}
		if (anchototal != null && relacionLargoAncho != null) {
			// Largo Total
			Double resultado = (anchototal * relacionLargoAncho);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable3.setValue(resultadoRedon);
			largoTotallND = FacesUtils.checkDouble(txtArVariable3);

		}
		if (volumendelprimercompartimientom3 != null && profundidadm != null) {
			// Area del primer compartimiento
			Double resultado = (volumendelprimercompartimientom3 / profundidadm);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable5.setValue(resultadoRedon);
			areadelprimercompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable5);
		}

		if (largoTotallND != null && relacionLargoAncho != null) {
			// Largo del primer compartimiento L1 ND
			Double resultado = (largoTotallND * (relacionLargoAncho - 1) / relacionLargoAncho);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable6.setValue(resultadoRedon);
			largodelprimercompartimientoL1ND = FacesUtils.checkDouble(txtArVariable6);
		}
		if (anchototal != null) {
			// Ancho del primer compartimiento A1 ND
			txtArVariable7.setValue(anchototal);
			anchototal = FacesUtils.checkDouble(txtArVariable7);
		}
		if (volumendelsegundocompartimientom3 != null && profundidadm != null) {
			// Area del segundo compartimiento Ar2 ND
			Double resultado = (volumendelsegundocompartimientom3 / profundidadm);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable8.setValue(resultadoRedon);
			areadelsegundocompartimientoAr1ND = FacesUtils.checkDouble(txtArVariable8);
		}
		if (largoTotallND != null && relacionLargoAncho != null) {
			// Largo del segundo compartimiento L2 ND
			Double resultado = (largoTotallND * 1) / relacionLargoAncho;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable9.setValue(resultadoRedon);
			largodelsegundocompartimientoL1ND = FacesUtils.checkDouble(txtArVariable9);
		}
		if (anchototal != null) {
			// Ancho del segundo compartimiento A1 ND
			Double resultado = anchototal;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtArVariable10.setValue(resultadoRedon);
		}
	}

	// calcular uasb

	public void CalcularUasb() {

		// Ingresados o calculados anteriores

		Double numeroUni = FacesUtils.checkDouble(txtNumeroUniUasb);
		Double caudalMaximoM = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);
		Double dbomgl = FacesUtils.checkDouble(txtCdaDbomglunificacion);
		Double dqomgl = FacesUtils.checkDouble(txtCdaDqomlgunificacion);
		Double cargaOrganicaDqo = FacesUtils.checkDouble(txtUasbdimenCargaOrganicaKgdqo);
		Double velocidadmh = FacesUtils.checkDouble(txtUasbdimenVelocidadMh);
		Double relacionLb = FacesUtils.checkDouble(txtUasbdimenRelacionLb);
		Double infiltracionHas = FacesUtils.checkDouble(txtCddInfiltracionLshasunificacion);
		Double caudalMaximoH = FacesUtils.checkDouble(txtCaudalMaximoHorariounificacion);
		Double sstmgl = FacesUtils.checkDouble(txtCdaSstmglunificacion);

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
		Double remocionSStInter = 0.0;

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
		if (caudalDeCadaReactor != null && dqomgl != null && cargaOrganicaDqo != null) {
			Double constante = 86400.0;
			Double constante1 = 1000000.0;
			Double resultado = dqomgl * constante * caudalDeCadaReactor / (cargaOrganicaDqo * constante1);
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

		// remocion sst

		if (dboPorcen != null) {
			Double resultado = dboPorcen * 0.85;
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			remocionSStInter = resultadoRedondeado;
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
		if (sstmgl != null && remocionSStInter != null) {
			Double resultado = remocionSStInter * sstmgl;
			Double resultadoEnPorcen = resultado / 100;
			double resultadoRedondeado = Math.round(resultadoEnPorcen * 100.0) / 100.0;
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

			double resultado = (diametroInte + (constante0 * constante1) + constante1);
			double resultadoRedondeado = Math.round(resultado * 100.0) / 100.0;
			txtUasbcirL1M.setValue(resultadoRedondeado);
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

	// Calculo Anaerobios

	public void calcularAnaerobios() {

		// ingresados anaerobios
		Double dboEfluente = FacesUtils.checkDouble(txtDqoEfluenteMgl);
		Double constante1 = FacesUtils.checkDouble(txtConstante1);
		Double constante2 = FacesUtils.checkDouble(txtConstante2);
		Double caudalMedioLs = FacesUtils.checkDouble(txtCaudalMaximoMensualunificacion);
		Double numeroUnidades = FacesUtils.checkDouble(txtDdcNumeroDeUnidadesunificacion);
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
		Double afluenteBQOmgl = 0.0;
		// efluente primaria
		Double afluenteSediprimarioDbo = FacesUtils.checkDouble(txtRemosediDbo5EfluenteMgl);
		Double afluenteLagunaDqo = FacesUtils.checkDouble(txtCdeDqoEfluenteMgl);
		if (afluenteSediprimarioDbo != null) {
			afluenteBQOmgl = afluenteSediprimarioDbo;
		}
		if (afluenteLagunaDqo != null) {
			afluenteBQOmgl = afluenteLagunaDqo;
		}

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

		Double distanciaLinderosArea = FacesUtils.checkDouble(txtDistanciaLinderosParaAreaUnificado);
		Double calculoArea = 0.0;

		// caudal medio (m3/d)
		if (caudalMedioLs != null) {
			Double resultado = caudalMedioLs * 86.4;
			double resultadoRedondeado = (double) Math.round(resultado * 100.0) / 100.0;
			txtCaudalMedioM3d.setValue(resultadoRedondeado);
			caudalmedio = FacesUtils.checkDouble(txtCaudalMedioM3d);
		}

		// Eficiencia de remocion dbo
		if (afluenteBQOmgl != null && dboEfluente != null) {
			Double resultado = (afluenteBQOmgl - dboEfluente) / afluenteBQOmgl;
			double resultadoRedondeado = (double) Math.round(resultado * 100.0) / 100.0;
			txtEficienciaDeRemocionDqo5.setValue(resultadoRedondeado);
			eficienciaAnaerobiosBQO5 = FacesUtils.checkDouble(txtEficienciaDeRemocionDqo5);
		}
		// tiempo retencion (h)
		if (eficienciaAnaerobiosBQO5 != null && constante1 != null && constante2 != null) {
			double resultado = Math.pow(((1 - eficienciaAnaerobiosBQO5) / constante1), (-1 / constante2));
			double resultadoRedondeado = (double) Math.round(resultado * 100.0) / 100.0;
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
		if (volumenDeMaterialR != null && alturaLecho != null) {
			double resultado = volumenDeMaterialR / alturaLecho;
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

		// calculo area
		if (distanciaLinderosArea != null && anchoAnaerobios != null && largoAnaerobios != null) {
			Double resultado = (anchoAnaerobios + distanciaLinderosArea) * (largoAnaerobios + distanciaLinderosArea);
			double resultadoRedondeado = Math.round(resultado);
			calculoAreafinal = (resultadoRedondeado);
			calculoArea = resultadoRedondeado;
		}
	}

	public SelectOneMenu getTxtseccionsedi() {
		return txtseccionsedi;
	}

	public void setTxtseccionsedi(SelectOneMenu txtseccionsedi) {
		this.txtseccionsedi = txtseccionsedi;
	}

	public InputText getTxtpruebam3m2d() {
		return txtpruebam3m2d;
	}

	public void setTxtpruebam3m2d(InputText txtpruebam3m2d) {
		this.txtpruebam3m2d = txtpruebam3m2d;
	}

	public InputText getTxtNumeroUndSedi() {
		return txtNumeroUndSedi;
	}

	public void setTxtNumeroUndSedi(InputText txtNumeroUndSedi) {
		this.txtNumeroUndSedi = txtNumeroUndSedi;
	}

	public InputText getTxtCargasobreVertederom3Mdiasedi() {
		return txtCargasobreVertederom3Mdiasedi;
	}

	public void setTxtCargasobreVertederom3Mdiasedi(InputText txtCargasobreVertederom3Mdiasedi) {
		this.txtCargasobreVertederom3Mdiasedi = txtCargasobreVertederom3Mdiasedi;
	}

	public InputText getTxtAlturaMsedi() {
		return txtAlturaMsedi;
	}

	public void setTxtAlturaMsedi(InputText txtAlturaMsedi) {
		this.txtAlturaMsedi = txtAlturaMsedi;
	}

	public InputText getTxtCaudalmaximohorariosed() {
		return txtCaudalmaximohorariosed;
	}

	public void setTxtCaudalmaximohorariosed(InputText txtCaudalmaximohorariosed) {
		this.txtCaudalmaximohorariosed = txtCaudalmaximohorariosed;
	}

	public InputText getTxtcaudalporUnidadsedi() {
		return txtcaudalporUnidadsedi;
	}

	public void setTxtcaudalporUnidadsedi(InputText txtcaudalporUnidadsedi) {
		this.txtcaudalporUnidadsedi = txtcaudalporUnidadsedi;
	}

	public InputText getTxtareaporUnidadsedi() {
		return txtareaporUnidadsedi;
	}

	public void setTxtareaporUnidadsedi(InputText txtareaporUnidadsedi) {
		this.txtareaporUnidadsedi = txtareaporUnidadsedi;
	}

	public InputText getTxtalturautilsedi() {
		return txtalturautilsedi;
	}

	public void setTxtalturautilsedi(InputText txtalturautilsedi) {
		this.txtalturautilsedi = txtalturautilsedi;
	}

	public InputText getTxtvoulmensedi() {
		return txtvoulmensedi;
	}

	public void setTxtvoulmensedi(InputText txtvoulmensedi) {
		this.txtvoulmensedi = txtvoulmensedi;
	}

	public InputText getTxttiemporetencionsedi() {
		return txttiemporetencionsedi;
	}

	public void setTxttiemporetencionsedi(InputText txttiemporetencionsedi) {
		this.txttiemporetencionsedi = txttiemporetencionsedi;
	}

	public InputText getTxtremsstsedi() {
		return txtremsstsedi;
	}

	public void setTxtremsstsedi(InputText txtremsstsedi) {
		this.txtremsstsedi = txtremsstsedi;
	}

	public InputText getTxtremdbo5sedi() {
		return txtremdbo5sedi;
	}

	public void setTxtremdbo5sedi(InputText txtremdbo5sedi) {
		this.txtremdbo5sedi = txtremdbo5sedi;
	}

	public InputText getTxtDQoefluentemgLsedi() {
		return txtDQoefluentemgLsedi;
	}

	public void setTxtDQoefluentemgLsedi(InputText txtDQoefluentemgLsedi) {
		this.txtDQoefluentemgLsedi = txtDQoefluentemgLsedi;
	}

	public InputText getTxtDBO5efluentemglsedi() {
		return txtDBO5efluentemglsedi;
	}

	public void setTxtDBO5efluentemglsedi(InputText txtDBO5efluentemglsedi) {
		this.txtDBO5efluentemglsedi = txtDBO5efluentemglsedi;
	}

	public InputText getTxtSSTefluentemgLsedi() {
		return txtSSTefluentemgLsedi;
	}

	public void setTxtSSTefluentemgLsedi(InputText txtSSTefluentemgLsedi) {
		this.txtSSTefluentemgLsedi = txtSSTefluentemgLsedi;
	}

	public InputText getTxtDiametromsedi() {
		return txtDiametromsedi;
	}

	public void setTxtDiametromsedi(InputText txtDiametromsedi) {
		this.txtDiametromsedi = txtDiametromsedi;
	}

	public InputText getTxtAlturTotalmsedi() {
		return txtAlturTotalmsedi;
	}

	public void setTxtAlturTotalmsedi(InputText txtAlturTotalmsedi) {
		this.txtAlturTotalmsedi = txtAlturTotalmsedi;
	}

	public InputText getTxtL1msedi() {
		return txtL1msedi;
	}

	public void setTxtL1msedi(InputText txtL1msedi) {
		this.txtL1msedi = txtL1msedi;
	}

	public InputText getTxtLactivadosAlturaDeExcavacionM() {
		return txtLactivadosAlturaDeExcavacionM;
	}

	public void setTxtLactivadosAlturaDeExcavacionM(InputText txtLactivadosAlturaDeExcavacionM) {
		this.txtLactivadosAlturaDeExcavacionM = txtLactivadosAlturaDeExcavacionM;
	}

	public InputText getTxtLactivadosAlturaTotalM() {
		return txtLactivadosAlturaTotalM;
	}

	public void setTxtLactivadosAlturaTotalM(InputText txtLactivadosAlturaTotalM) {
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

	public void setTxtLactivadosAnchoMUnidad(InputText txtLactivadosAnchoMUnidad) {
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

	public void setTxtLactivadosCalculoDeArea(InputText txtLactivadosCalculoDeArea) {
		this.txtLactivadosCalculoDeArea = txtLactivadosCalculoDeArea;
	}

	public InputText getTxtLactivadosColiformesFecalesUfc100Ml() {
		return txtLactivadosColiformesFecalesUfc100Ml;
	}

	public void setTxtLactivadosColiformesFecalesUfc100Ml(InputText txtLactivadosColiformesFecalesUfc100Ml) {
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

	public void setTxtLactivadosDistanciaALinderos(InputText txtLactivadosDistanciaALinderos) {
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

	public void setTxtLactivadosEColiUfc100Ml(InputText txtLactivadosEColiUfc100Ml) {
		this.txtLactivadosEColiUfc100Ml = txtLactivadosEColiUfc100Ml;
	}

	public InputText getTxtLactivadosEspesorDeMurosM() {
		return txtLactivadosEspesorDeMurosM;
	}

	public void setTxtLactivadosEspesorDeMurosM(InputText txtLactivadosEspesorDeMurosM) {
		this.txtLactivadosEspesorDeMurosM = txtLactivadosEspesorDeMurosM;
	}

	public InputText getTxtLactivadosEspesorLosaM() {
		return txtLactivadosEspesorLosaM;
	}

	public void setTxtLactivadosEspesorLosaM(InputText txtLactivadosEspesorLosaM) {
		this.txtLactivadosEspesorLosaM = txtLactivadosEspesorLosaM;
	}

	public InputText getTxtLactivadosHuevosDeHelmintosHuevosLitro() {
		return txtLactivadosHuevosDeHelmintosHuevosLitro;
	}

	public void setTxtLactivadosHuevosDeHelmintosHuevosLitro(InputText txtLactivadosHuevosDeHelmintosHuevosLitro) {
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

	public void setTxtLactivadosLongitudMUnidad(InputText txtLactivadosLongitudMUnidad) {
		this.txtLactivadosLongitudMUnidad = txtLactivadosLongitudMUnidad;
	}

	public InputText getTxtLactivadosNitogenoTotalMgL() {
		return txtLactivadosNitogenoTotalMgL;
	}

	public void setTxtLactivadosNitogenoTotalMgL(InputText txtLactivadosNitogenoTotalMgL) {
		this.txtLactivadosNitogenoTotalMgL = txtLactivadosNitogenoTotalMgL;
	}

	public InputText getTxtLactivadosNumeroDeUnidades() {
		return txtLactivadosNumeroDeUnidades;
	}

	public void setTxtLactivadosNumeroDeUnidades(InputText txtLactivadosNumeroDeUnidades) {
		this.txtLactivadosNumeroDeUnidades = txtLactivadosNumeroDeUnidades;
	}

	public InputText getTxtLactivadosProduccionDeLodosKgDia() {
		return txtLactivadosProduccionDeLodosKgDia;
	}

	public void setTxtLactivadosProduccionDeLodosKgDia(InputText txtLactivadosProduccionDeLodosKgDia) {
		this.txtLactivadosProduccionDeLodosKgDia = txtLactivadosProduccionDeLodosKgDia;
	}

	public InputText getTxtLactivadosProfundidadUtilMUnidad() {
		return txtLactivadosProfundidadUtilMUnidad;
	}

	public void setTxtLactivadosProfundidadUtilMUnidad(InputText txtLactivadosProfundidadUtilMUnidad) {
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

	public void setTxtLactivadosRelacAMReco0204(InputText txtLactivadosRelacAMReco0204) {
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

	public void setTxtLactivadosTemperaturaC(InputText txtLactivadosTemperaturaC) {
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

	public void setTxtLactivadosVolumenDelTanqueDeAeracion(InputText txtLactivadosVolumenDelTanqueDeAeracion) {
		this.txtLactivadosVolumenDelTanqueDeAeracion = txtLactivadosVolumenDelTanqueDeAeracion;
	}

	public InputText getTxtLactivadosXvMgLSsvlmRecom15003000() {
		return txtLactivadosXvMgLSsvlmRecom15003000;
	}

	public void setTxtLactivadosXvMgLSsvlmRecom15003000(InputText txtLactivadosXvMgLSsvlmRecom15003000) {
		this.txtLactivadosXvMgLSsvlmRecom15003000 = txtLactivadosXvMgLSsvlmRecom15003000;
	}

	public InputText getTxtLcolectoresAlturaDeExcesoEntibado() {
		return txtLcolectoresAlturaDeExcesoEntibado;
	}

	public void setTxtLcolectoresAlturaDeExcesoEntibado(InputText txtLcolectoresAlturaDeExcesoEntibado) {
		this.txtLcolectoresAlturaDeExcesoEntibado = txtLcolectoresAlturaDeExcesoEntibado;
	}

	public InputText getTxtLcolectoresAnchoDeLaExcavacion() {
		return txtLcolectoresAnchoDeLaExcavacion;
	}

	public void setTxtLcolectoresAnchoDeLaExcavacion(InputText txtLcolectoresAnchoDeLaExcavacion) {
		this.txtLcolectoresAnchoDeLaExcavacion = txtLcolectoresAnchoDeLaExcavacion;
	}

	public InputText getTxtLcolectoresCaidaEnCamara() {
		return txtLcolectoresCaidaEnCamara;
	}

	public void setTxtLcolectoresCaidaEnCamara(InputText txtLcolectoresCaidaEnCamara) {
		this.txtLcolectoresCaidaEnCamara = txtLcolectoresCaidaEnCamara;
	}

	public InputText getTxtLcolectoresCaidaPorPendiente() {
		return txtLcolectoresCaidaPorPendiente;
	}

	public void setTxtLcolectoresCaidaPorPendiente(InputText txtLcolectoresCaidaPorPendiente) {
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

	public void setTxtLcolectoresCaidasEnCamaras(InputText txtLcolectoresCaidasEnCamaras) {
		this.txtLcolectoresCaidasEnCamaras = txtLcolectoresCaidasEnCamaras;
	}

	public InputText getTxtLcolectoresCamaras1525() {
		return txtLcolectoresCamaras1525;
	}

	public void setTxtLcolectoresCamaras1525(InputText txtLcolectoresCamaras1525) {
		this.txtLcolectoresCamaras1525 = txtLcolectoresCamaras1525;
	}

	public InputText getTxtLcolectoresCamaras2535() {
		return txtLcolectoresCamaras2535;
	}

	public void setTxtLcolectoresCamaras2535(InputText txtLcolectoresCamaras2535) {
		this.txtLcolectoresCamaras2535 = txtLcolectoresCamaras2535;
	}

	public InputText getTxtLcolectoresCamarasDe3540() {
		return txtLcolectoresCamarasDe3540;
	}

	public void setTxtLcolectoresCamarasDe3540(InputText txtLcolectoresCamarasDe3540) {
		this.txtLcolectoresCamarasDe3540 = txtLcolectoresCamarasDe3540;
	}

	public InputText getTxtLcolectoresCamrasDeMayor45() {
		return txtLcolectoresCamrasDeMayor45;
	}

	public void setTxtLcolectoresCamrasDeMayor45(InputText txtLcolectoresCamrasDeMayor45) {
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

	public void setTxtLcolectoresDiametroCalculado(InputText txtLcolectoresDiametroCalculado) {
		this.txtLcolectoresDiametroCalculado = txtLcolectoresDiametroCalculado;
	}

	public InputText getTxtLcolectoresDiametroComercialSeleccionado() {
		return txtLcolectoresDiametroComercialSeleccionado;
	}

	public void setTxtLcolectoresDiametroComercialSeleccionado(InputText txtLcolectoresDiametroComercialSeleccionado) {
		this.txtLcolectoresDiametroComercialSeleccionado = txtLcolectoresDiametroComercialSeleccionado;
	}

	public InputText getTxtLcolectoresDiametroExterno() {
		return txtLcolectoresDiametroExterno;
	}

	public void setTxtLcolectoresDiametroExterno(InputText txtLcolectoresDiametroExterno) {
		this.txtLcolectoresDiametroExterno = txtLcolectoresDiametroExterno;
	}

	public InputText getTxtLcolectoresDiasDeBombeoDeAgua() {
		return txtLcolectoresDiasDeBombeoDeAgua;
	}

	public void setTxtLcolectoresDiasDeBombeoDeAgua(InputText txtLcolectoresDiasDeBombeoDeAgua) {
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

	public void setTxtLcolectoresFranjaTuberia(InputText txtLcolectoresFranjaTuberia) {
		this.txtLcolectoresFranjaTuberia = txtLcolectoresFranjaTuberia;
	}

	public InputText getTxtLcolectoresLongitudDeEntibado() {
		return txtLcolectoresLongitudDeEntibado;
	}

	public void setTxtLcolectoresLongitudDeEntibado(InputText txtLcolectoresLongitudDeEntibado) {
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

	public void setTxtLcolectoresNumeroDeCamarasEstimado(InputText txtLcolectoresNumeroDeCamarasEstimado) {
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

	public void setTxtLcolectoresProfundidadDeLlegada(InputText txtLcolectoresProfundidadDeLlegada) {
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

	public void setTxtLcolectoresRelacionYDAdoptada(InputText txtLcolectoresRelacionYDAdoptada) {
		this.txtLcolectoresRelacionYDAdoptada = txtLcolectoresRelacionYDAdoptada;
	}

	public InputText getTxtLcolectoresSAsumidaPendienteDeLaTuberia() {
		return txtLcolectoresSAsumidaPendienteDeLaTuberia;
	}

	public void setTxtLcolectoresSAsumidaPendienteDeLaTuberia(InputText txtLcolectoresSAsumidaPendienteDeLaTuberia) {
		this.txtLcolectoresSAsumidaPendienteDeLaTuberia = txtLcolectoresSAsumidaPendienteDeLaTuberia;
	}

	public InputText getTxtLcolectoresSeccionesDeCamaras() {
		return txtLcolectoresSeccionesDeCamaras;
	}

	public void setTxtLcolectoresSeccionesDeCamaras(InputText txtLcolectoresSeccionesDeCamaras) {
		this.txtLcolectoresSeccionesDeCamaras = txtLcolectoresSeccionesDeCamaras;
	}

	public InputText getTxtSsecundarioAlturaDeExcavacionM() {
		return txtSsecundarioAlturaDeExcavacionM;
	}

	public void setTxtSsecundarioAlturaDeExcavacionM(InputText txtSsecundarioAlturaDeExcavacionM) {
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

	public void setTxtSsecundarioAlturaTotalM(InputText txtSsecundarioAlturaTotalM) {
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

	public void setTxtSsecundarioCargaAplicadaParaCaudalMaximo(InputText txtSsecundarioCargaAplicadaParaCaudalMaximo) {
		this.txtSsecundarioCargaAplicadaParaCaudalMaximo = txtSsecundarioCargaAplicadaParaCaudalMaximo;
	}

	public InputText getTxtSsecundarioCargaSobreElVertederoM3MDia() {
		return txtSsecundarioCargaSobreElVertederoM3MDia;
	}

	public void setTxtSsecundarioCargaSobreElVertederoM3MDia(InputText txtSsecundarioCargaSobreElVertederoM3MDia) {
		this.txtSsecundarioCargaSobreElVertederoM3MDia = txtSsecundarioCargaSobreElVertederoM3MDia;
	}

	public InputText getTxtSsecundarioCargaSobreVerteCaudalMaximo() {
		return txtSsecundarioCargaSobreVerteCaudalMaximo;
	}

	public void setTxtSsecundarioCargaSobreVerteCaudalMaximo(InputText txtSsecundarioCargaSobreVerteCaudalMaximo) {
		this.txtSsecundarioCargaSobreVerteCaudalMaximo = txtSsecundarioCargaSobreVerteCaudalMaximo;
	}

	public InputText getTxtSsecundarioCargaSuperficialAplicadaM3M2D() {
		return txtSsecundarioCargaSuperficialAplicadaM3M2D;
	}

	public void setTxtSsecundarioCargaSuperficialAplicadaM3M2D(InputText txtSsecundarioCargaSuperficialAplicadaM3M2D) {
		this.txtSsecundarioCargaSuperficialAplicadaM3M2D = txtSsecundarioCargaSuperficialAplicadaM3M2D;
	}

	public InputText getTxtSsecundarioCaudalPorUnidad() {
		return txtSsecundarioCaudalPorUnidad;
	}

	public void setTxtSsecundarioCaudalPorUnidad(InputText txtSsecundarioCaudalPorUnidad) {
		this.txtSsecundarioCaudalPorUnidad = txtSsecundarioCaudalPorUnidad;
	}

	public InputText getTxtSsecundarioColiformesFecalesUfc100Ml() {
		return txtSsecundarioColiformesFecalesUfc100Ml;
	}

	public void setTxtSsecundarioColiformesFecalesUfc100Ml(InputText txtSsecundarioColiformesFecalesUfc100Ml) {
		this.txtSsecundarioColiformesFecalesUfc100Ml = txtSsecundarioColiformesFecalesUfc100Ml;
	}

	public InputText getTxtSsecundarioDbo5EfluenteMgL() {
		return txtSsecundarioDbo5EfluenteMgL;
	}

	public void setTxtSsecundarioDbo5EfluenteMgL(InputText txtSsecundarioDbo5EfluenteMgL) {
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

	public void setTxtSsecundarioDimensionamientoAlturaUtil(InputText txtSsecundarioDimensionamientoAlturaUtil) {
		this.txtSsecundarioDimensionamientoAlturaUtil = txtSsecundarioDimensionamientoAlturaUtil;
	}

	public InputText getTxtSsecundarioDqoEfluenteMgL() {
		return txtSsecundarioDqoEfluenteMgL;
	}

	public void setTxtSsecundarioDqoEfluenteMgL(InputText txtSsecundarioDqoEfluenteMgL) {
		this.txtSsecundarioDqoEfluenteMgL = txtSsecundarioDqoEfluenteMgL;
	}

	public InputText getTxtSsecundarioEColiUfc100Ml() {
		return txtSsecundarioEColiUfc100Ml;
	}

	public void setTxtSsecundarioEColiUfc100Ml(InputText txtSsecundarioEColiUfc100Ml) {
		this.txtSsecundarioEColiUfc100Ml = txtSsecundarioEColiUfc100Ml;
	}

	public InputText getTxtSsecundarioEspesorDeMurosM() {
		return txtSsecundarioEspesorDeMurosM;
	}

	public void setTxtSsecundarioEspesorDeMurosM(InputText txtSsecundarioEspesorDeMurosM) {
		this.txtSsecundarioEspesorDeMurosM = txtSsecundarioEspesorDeMurosM;
	}

	public InputText getTxtSsecundarioEspesorLosaM() {
		return txtSsecundarioEspesorLosaM;
	}

	public void setTxtSsecundarioEspesorLosaM(InputText txtSsecundarioEspesorLosaM) {
		this.txtSsecundarioEspesorLosaM = txtSsecundarioEspesorLosaM;
	}

	public InputText getTxtSsecundarioHuevosDeHelmintosHuevosL() {
		return txtSsecundarioHuevosDeHelmintosHuevosL;
	}

	public void setTxtSsecundarioHuevosDeHelmintosHuevosL(InputText txtSsecundarioHuevosDeHelmintosHuevosL) {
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

	public void setTxtSsecundarioNitrogenoTotalMgL(InputText txtSsecundarioNitrogenoTotalMgL) {
		this.txtSsecundarioNitrogenoTotalMgL = txtSsecundarioNitrogenoTotalMgL;
	}

	public InputText getTxtSsecundarioNumeroDeUnidades() {
		return txtSsecundarioNumeroDeUnidades;
	}

	public void setTxtSsecundarioNumeroDeUnidades(InputText txtSsecundarioNumeroDeUnidades) {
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

	public void setTxtSsecundarioRemocioncoliformesFecales(InputText txtSsecundarioRemocioncoliformesFecales) {
		this.txtSsecundarioRemocioncoliformesFecales = txtSsecundarioRemocioncoliformesFecales;
	}

	public InputText getTxtSsecundarioRemocionecoli() {
		return txtSsecundarioRemocionecoli;
	}

	public void setTxtSsecundarioRemocionecoli(InputText txtSsecundarioRemocionecoli) {
		this.txtSsecundarioRemocionecoli = txtSsecundarioRemocionecoli;
	}

	public InputText getTxtSsecundarioRemocionhuevosDeHelmintos() {
		return txtSsecundarioRemocionhuevosDeHelmintos;
	}

	public void setTxtSsecundarioRemocionhuevosDeHelmintos(InputText txtSsecundarioRemocionhuevosDeHelmintos) {
		this.txtSsecundarioRemocionhuevosDeHelmintos = txtSsecundarioRemocionhuevosDeHelmintos;
	}

	public InputText getTxtSsecundarioRemocionnitrogenoTotal() {
		return txtSsecundarioRemocionnitrogenoTotal;
	}

	public void setTxtSsecundarioRemocionnitrogenoTotal(InputText txtSsecundarioRemocionnitrogenoTotal) {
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

	public void setTxtSsecundarioRemsulfatos(InputText txtSsecundarioRemsulfatos) {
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

	public void setTxtSsecundarioSstEfluenteMgL(InputText txtSsecundarioSstEfluenteMgL) {
		this.txtSsecundarioSstEfluenteMgL = txtSsecundarioSstEfluenteMgL;
	}

	public InputText getTxtSsecundarioSulfatosEfluenteMgL() {
		return txtSsecundarioSulfatosEfluenteMgL;
	}

	public void setTxtSsecundarioSulfatosEfluenteMgL(InputText txtSsecundarioSulfatosEfluenteMgL) {
		this.txtSsecundarioSulfatosEfluenteMgL = txtSsecundarioSulfatosEfluenteMgL;
	}

	public InputText getTxtSsecundarioTiempoDeReteHidraCaudalMaximo() {
		return txtSsecundarioTiempoDeReteHidraCaudalMaximo;
	}

	public void setTxtSsecundarioTiempoDeReteHidraCaudalMaximo(InputText txtSsecundarioTiempoDeReteHidraCaudalMaximo) {
		this.txtSsecundarioTiempoDeReteHidraCaudalMaximo = txtSsecundarioTiempoDeReteHidraCaudalMaximo;
	}

	public InputText getTxtSsecundarioTiempoDeRetencion() {
		return txtSsecundarioTiempoDeRetencion;
	}

	public void setTxtSsecundarioTiempoDeRetencion(InputText txtSsecundarioTiempoDeRetencion) {
		this.txtSsecundarioTiempoDeRetencion = txtSsecundarioTiempoDeRetencion;
	}

	public InputText getTxtSsecundarioTiempoDeRetencionMinimoHoras() {
		return txtSsecundarioTiempoDeRetencionMinimoHoras;
	}

	public void setTxtSsecundarioTiempoDeRetencionMinimoHoras(InputText txtSsecundarioTiempoDeRetencionMinimoHoras) {
		this.txtSsecundarioTiempoDeRetencionMinimoHoras = txtSsecundarioTiempoDeRetencionMinimoHoras;
	}

	public InputText getTxtSsecundarioVolumen() {
		return txtSsecundarioVolumen;
	}

	public void setTxtSsecundarioVolumen(InputText txtSsecundarioVolumen) {
		this.txtSsecundarioVolumen = txtSsecundarioVolumen;
	}

	public InputText getTxtFpercoladorAlturaFalsoFondo() {
		return txtFpercoladorAlturaFalsoFondo;
	}

	public void setTxtFpercoladorAlturaFalsoFondo(InputText txtFpercoladorAlturaFalsoFondo) {
		this.txtFpercoladorAlturaFalsoFondo = txtFpercoladorAlturaFalsoFondo;
	}

	public InputText getTxtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro() {
		return txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
	}

	public void setTxtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(
			InputText txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro) {
		this.txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro = txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro;
	}

	public InputText getTxtFpercoladorCargaHidraulicaAplicadaLM2Min() {
		return txtFpercoladorCargaHidraulicaAplicadaLM2Min;
	}

	public void setTxtFpercoladorCargaHidraulicaAplicadaLM2Min(InputText txtFpercoladorCargaHidraulicaAplicadaLM2Min) {
		this.txtFpercoladorCargaHidraulicaAplicadaLM2Min = txtFpercoladorCargaHidraulicaAplicadaLM2Min;
	}

	public InputText getTxtFpercoladorCargaOrganicaAplicadaKgdbo5M3() {
		return txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
	}

	public void setTxtFpercoladorCargaOrganicaAplicadaKgdbo5M3(InputText txtFpercoladorCargaOrganicaAplicadaKgdbo5M3) {
		this.txtFpercoladorCargaOrganicaAplicadaKgdbo5M3 = txtFpercoladorCargaOrganicaAplicadaKgdbo5M3;
	}

	public InputText getTxtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia() {
		return txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
	}

	public void setTxtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(
			InputText txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia) {
		this.txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia = txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia;
	}

	public InputText getTxtFpercoladorCaudalPorUnidadDeTratamiento() {
		return txtFpercoladorCaudalPorUnidadDeTratamiento;
	}

	public void setTxtFpercoladorCaudalPorUnidadDeTratamiento(InputText txtFpercoladorCaudalPorUnidadDeTratamiento) {
		this.txtFpercoladorCaudalPorUnidadDeTratamiento = txtFpercoladorCaudalPorUnidadDeTratamiento;
	}

	public InputText getTxtFpercoladorColiformesFecalesUfc100Ml() {
		return txtFpercoladorColiformesFecalesUfc100Ml;
	}

	public void setTxtFpercoladorColiformesFecalesUfc100Ml(InputText txtFpercoladorColiformesFecalesUfc100Ml) {
		this.txtFpercoladorColiformesFecalesUfc100Ml = txtFpercoladorColiformesFecalesUfc100Ml;
	}

	public InputText getTxtFpercoladorDbo5AfluenteKgDia() {
		return txtFpercoladorDbo5AfluenteKgDia;
	}

	public void setTxtFpercoladorDbo5AfluenteKgDia(InputText txtFpercoladorDbo5AfluenteKgDia) {
		this.txtFpercoladorDbo5AfluenteKgDia = txtFpercoladorDbo5AfluenteKgDia;
	}

	public InputText getTxtFpercoladorDbo5EfluenteMgL() {
		return txtFpercoladorDbo5EfluenteMgL;
	}

	public void setTxtFpercoladorDbo5EfluenteMgL(InputText txtFpercoladorDbo5EfluenteMgL) {
		this.txtFpercoladorDbo5EfluenteMgL = txtFpercoladorDbo5EfluenteMgL;
	}

	public InputText getTxtFpercoladorDboMgL() {
		return txtFpercoladorDboMgL;
	}

	public void setTxtFpercoladorDboMgL(InputText txtFpercoladorDboMgL) {
		this.txtFpercoladorDboMgL = txtFpercoladorDboMgL;
	}

	public InputText getTxtFpercoladorDiametroM() {
		return txtFpercoladorDiametroM;
	}

	public void setTxtFpercoladorDiametroM(InputText txtFpercoladorDiametroM) {
		this.txtFpercoladorDiametroM = txtFpercoladorDiametroM;
	}

	public InputText getTxtFpercoladorDimensionAlturaUtilM() {
		return txtFpercoladorDimensionAlturaUtilM;
	}

	public void setTxtFpercoladorDimensionAlturaUtilM(InputText txtFpercoladorDimensionAlturaUtilM) {
		this.txtFpercoladorDimensionAlturaUtilM = txtFpercoladorDimensionAlturaUtilM;
	}

	public InputText getTxtFpercoladorDqoAfluenteKgDia() {
		return txtFpercoladorDqoAfluenteKgDia;
	}

	public void setTxtFpercoladorDqoAfluenteKgDia(InputText txtFpercoladorDqoAfluenteKgDia) {
		this.txtFpercoladorDqoAfluenteKgDia = txtFpercoladorDqoAfluenteKgDia;
	}

	public InputText getTxtFpercoladorDqoMgL() {
		return txtFpercoladorDqoMgL;
	}

	public void setTxtFpercoladorDqoMgL(InputText txtFpercoladorDqoMgL) {
		this.txtFpercoladorDqoMgL = txtFpercoladorDqoMgL;
	}

	public InputText getTxtFpercoladorEColiUfc100Ml() {
		return txtFpercoladorEColiUfc100Ml;
	}

	public void setTxtFpercoladorEColiUfc100Ml(InputText txtFpercoladorEColiUfc100Ml) {
		this.txtFpercoladorEColiUfc100Ml = txtFpercoladorEColiUfc100Ml;
	}

	public InputText getTxtFpercoladorEspesorDeLosaIntermediaM() {
		return txtFpercoladorEspesorDeLosaIntermediaM;
	}

	public void setTxtFpercoladorEspesorDeLosaIntermediaM(InputText txtFpercoladorEspesorDeLosaIntermediaM) {
		this.txtFpercoladorEspesorDeLosaIntermediaM = txtFpercoladorEspesorDeLosaIntermediaM;
	}

	public InputText getTxtFpercoladorEspesorDeLosaM() {
		return txtFpercoladorEspesorDeLosaM;
	}

	public void setTxtFpercoladorEspesorDeLosaM(InputText txtFpercoladorEspesorDeLosaM) {
		this.txtFpercoladorEspesorDeLosaM = txtFpercoladorEspesorDeLosaM;
	}

	public InputText getTxtFpercoladorEspesorDeMurosM() {
		return txtFpercoladorEspesorDeMurosM;
	}

	public void setTxtFpercoladorEspesorDeMurosM(InputText txtFpercoladorEspesorDeMurosM) {
		this.txtFpercoladorEspesorDeMurosM = txtFpercoladorEspesorDeMurosM;
	}

	public InputText getTxtFpercoladorFactorDeRecirculacion() {
		return txtFpercoladorFactorDeRecirculacion;
	}

	public void setTxtFpercoladorFactorDeRecirculacion(InputText txtFpercoladorFactorDeRecirculacion) {
		this.txtFpercoladorFactorDeRecirculacion = txtFpercoladorFactorDeRecirculacion;
	}

	public InputText getTxtFpercoladorFiltroAlturaDeExcavacionM() {
		return txtFpercoladorFiltroAlturaDeExcavacionM;
	}

	public void setTxtFpercoladorFiltroAlturaDeExcavacionM(InputText txtFpercoladorFiltroAlturaDeExcavacionM) {
		this.txtFpercoladorFiltroAlturaDeExcavacionM = txtFpercoladorFiltroAlturaDeExcavacionM;
	}

	public InputText getTxtFpercoladorFiltroAlturaDeLechoM() {
		return txtFpercoladorFiltroAlturaDeLechoM;
	}

	public void setTxtFpercoladorFiltroAlturaDeLechoM(InputText txtFpercoladorFiltroAlturaDeLechoM) {
		this.txtFpercoladorFiltroAlturaDeLechoM = txtFpercoladorFiltroAlturaDeLechoM;
	}

	public InputText getTxtFpercoladorFiltroAlturaTotalM() {
		return txtFpercoladorFiltroAlturaTotalM;
	}

	public void setTxtFpercoladorFiltroAlturaTotalM(InputText txtFpercoladorFiltroAlturaTotalM) {
		this.txtFpercoladorFiltroAlturaTotalM = txtFpercoladorFiltroAlturaTotalM;
	}

	public InputText getTxtFpercoladorFiltroDiametroM() {
		return txtFpercoladorFiltroDiametroM;
	}

	public void setTxtFpercoladorFiltroDiametroM(InputText txtFpercoladorFiltroDiametroM) {
		this.txtFpercoladorFiltroDiametroM = txtFpercoladorFiltroDiametroM;
	}

	public InputText getTxtFpercoladorHuevosDeHelmintosHuevosLitro() {
		return txtFpercoladorHuevosDeHelmintosHuevosLitro;
	}

	public void setTxtFpercoladorHuevosDeHelmintosHuevosLitro(InputText txtFpercoladorHuevosDeHelmintosHuevosLitro) {
		this.txtFpercoladorHuevosDeHelmintosHuevosLitro = txtFpercoladorHuevosDeHelmintosHuevosLitro;
	}

	public InputText getTxtFpercoladorKA20EnFuncionDeLaAlturaAdoptada() {
		return txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
	}

	public void setTxtFpercoladorKA20EnFuncionDeLaAlturaAdoptada(
			InputText txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada) {
		this.txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada = txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada;
	}

	public InputText getTxtFpercoladorKATemperaturaDeDiseno() {
		return txtFpercoladorKATemperaturaDeDiseno;
	}

	public void setTxtFpercoladorKATemperaturaDeDiseno(InputText txtFpercoladorKATemperaturaDeDiseno) {
		this.txtFpercoladorKATemperaturaDeDiseno = txtFpercoladorKATemperaturaDeDiseno;
	}

	public InputText getTxtFpercoladorNitogenoTotalMgL() {
		return txtFpercoladorNitogenoTotalMgL;
	}

	public void setTxtFpercoladorNitogenoTotalMgL(InputText txtFpercoladorNitogenoTotalMgL) {
		this.txtFpercoladorNitogenoTotalMgL = txtFpercoladorNitogenoTotalMgL;
	}

	public InputText getTxtFpercoladorNumeroDeUnidades() {
		return txtFpercoladorNumeroDeUnidades;
	}

	public void setTxtFpercoladorNumeroDeUnidades(InputText txtFpercoladorNumeroDeUnidades) {
		this.txtFpercoladorNumeroDeUnidades = txtFpercoladorNumeroDeUnidades;
	}

	public InputText getTxtFpercoladorPorcRemocionReqFiltroPercolador() {
		return txtFpercoladorPorcRemocionReqFiltroPercolador;
	}

	public void setTxtFpercoladorPorcRemocionReqFiltroPercolador(
			InputText txtFpercoladorPorcRemocionReqFiltroPercolador) {
		this.txtFpercoladorPorcRemocionReqFiltroPercolador = txtFpercoladorPorcRemocionReqFiltroPercolador;
	}

	public InputText getTxtFpercoladorProduccionDeLodosKgDia() {
		return txtFpercoladorProduccionDeLodosKgDia;
	}

	public void setTxtFpercoladorProduccionDeLodosKgDia(InputText txtFpercoladorProduccionDeLodosKgDia) {
		this.txtFpercoladorProduccionDeLodosKgDia = txtFpercoladorProduccionDeLodosKgDia;
	}

	public InputText getTxtFpercoladorProfundidad() {
		return txtFpercoladorProfundidad;
	}

	public void setTxtFpercoladorProfundidad(InputText txtFpercoladorProfundidad) {
		this.txtFpercoladorProfundidad = txtFpercoladorProfundidad;
	}

	public InputText getTxtFpercoladorQLS() {
		return txtFpercoladorQLS;
	}

	public void setTxtFpercoladorQLS(InputText txtFpercoladorQLS) {
		this.txtFpercoladorQLS = txtFpercoladorQLS;
	}

	public InputText getTxtFpercoladorSstAfluenteKgDia() {
		return txtFpercoladorSstAfluenteKgDia;
	}

	public void setTxtFpercoladorSstAfluenteKgDia(InputText txtFpercoladorSstAfluenteKgDia) {
		this.txtFpercoladorSstAfluenteKgDia = txtFpercoladorSstAfluenteKgDia;
	}

	public InputText getTxtFpercoladorSstMgL() {
		return txtFpercoladorSstMgL;
	}

	public void setTxtFpercoladorSstMgL(InputText txtFpercoladorSstMgL) {
		this.txtFpercoladorSstMgL = txtFpercoladorSstMgL;
	}

	public InputText getTxtFpercoladorSulfatosMgL() {
		return txtFpercoladorSulfatosMgL;
	}

	public void setTxtFpercoladorSulfatosMgL(InputText txtFpercoladorSulfatosMgL) {
		this.txtFpercoladorSulfatosMgL = txtFpercoladorSulfatosMgL;
	}

	public InputText getTxtFpercoladorTemperaturaC() {
		return txtFpercoladorTemperaturaC;
	}

	public void setTxtFpercoladorTemperaturaC(InputText txtFpercoladorTemperaturaC) {
		this.txtFpercoladorTemperaturaC = txtFpercoladorTemperaturaC;
	}

	public InputText getTxtFpercoladorVolumenRequeridoDeMedioFiltranteM3() {
		return txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
	}

	public void setTxtFpercoladorVolumenRequeridoDeMedioFiltranteM3(
			InputText txtFpercoladorVolumenRequeridoDeMedioFiltranteM3) {
		this.txtFpercoladorVolumenRequeridoDeMedioFiltranteM3 = txtFpercoladorVolumenRequeridoDeMedioFiltranteM3;
	}

	public InputText getTxtTbiodigestorAlturaDeExcavacionM() {
		return txtTbiodigestorAlturaDeExcavacionM;
	}

	public void setTxtTbiodigestorAlturaDeExcavacionM(InputText txtTbiodigestorAlturaDeExcavacionM) {
		this.txtTbiodigestorAlturaDeExcavacionM = txtTbiodigestorAlturaDeExcavacionM;
	}

	public InputText getTxtTbiodigestorAlturaTotalM() {
		return txtTbiodigestorAlturaTotalM;
	}

	public void setTxtTbiodigestorAlturaTotalM(InputText txtTbiodigestorAlturaTotalM) {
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

	public void setTxtTbiodigestorAnchoMUnidad(InputText txtTbiodigestorAnchoMUnidad) {
		this.txtTbiodigestorAnchoMUnidad = txtTbiodigestorAnchoMUnidad;
	}

	public InputText getTxtTbiodigestorCalculoDeArea() {
		return txtTbiodigestorCalculoDeArea;
	}

	public void setTxtTbiodigestorCalculoDeArea(InputText txtTbiodigestorCalculoDeArea) {
		this.txtTbiodigestorCalculoDeArea = txtTbiodigestorCalculoDeArea;
	}

	public InputText getTxtTbiodigestorColiformesFecalesUfc100Ml() {
		return txtTbiodigestorColiformesFecalesUfc100Ml;
	}

	public void setTxtTbiodigestorColiformesFecalesUfc100Ml(InputText txtTbiodigestorColiformesFecalesUfc100Ml) {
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

	public void setTxtTbiodigestorDistanciaALinderos(InputText txtTbiodigestorDistanciaALinderos) {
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

	public void setTxtTbiodigestorEColiUfc100Ml(InputText txtTbiodigestorEColiUfc100Ml) {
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

	public void setTxtTbiodigestorEspesorDeMurosM(InputText txtTbiodigestorEspesorDeMurosM) {
		this.txtTbiodigestorEspesorDeMurosM = txtTbiodigestorEspesorDeMurosM;
	}

	public InputText getTxtTbiodigestorEspesorLosaM() {
		return txtTbiodigestorEspesorLosaM;
	}

	public void setTxtTbiodigestorEspesorLosaM(InputText txtTbiodigestorEspesorLosaM) {
		this.txtTbiodigestorEspesorLosaM = txtTbiodigestorEspesorLosaM;
	}

	public InputText getTxtTbiodigestorHuevosDeHelmintosHuevosLitro() {
		return txtTbiodigestorHuevosDeHelmintosHuevosLitro;
	}

	public void setTxtTbiodigestorHuevosDeHelmintosHuevosLitro(InputText txtTbiodigestorHuevosDeHelmintosHuevosLitro) {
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

	public void setTxtTbiodigestorLongitudMUnidad(InputText txtTbiodigestorLongitudMUnidad) {
		this.txtTbiodigestorLongitudMUnidad = txtTbiodigestorLongitudMUnidad;
	}

	public InputText getTxtTbiodigestorNitogenoTotalMgL() {
		return txtTbiodigestorNitogenoTotalMgL;
	}

	public void setTxtTbiodigestorNitogenoTotalMgL(InputText txtTbiodigestorNitogenoTotalMgL) {
		this.txtTbiodigestorNitogenoTotalMgL = txtTbiodigestorNitogenoTotalMgL;
	}

	public InputText getTxtTbiodigestorNumeroDeUnidades() {
		return txtTbiodigestorNumeroDeUnidades;
	}

	public void setTxtTbiodigestorNumeroDeUnidades(InputText txtTbiodigestorNumeroDeUnidades) {
		this.txtTbiodigestorNumeroDeUnidades = txtTbiodigestorNumeroDeUnidades;
	}

	public InputText getTxtTbiodigestorProfundidadUtilMUnidad() {
		return txtTbiodigestorProfundidadUtilMUnidad;
	}

	public void setTxtTbiodigestorProfundidadUtilMUnidad(InputText txtTbiodigestorProfundidadUtilMUnidad) {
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

	public void setTxtTbiodigestorSprimarioConcentracionPorc(InputText txtTbiodigestorSprimarioConcentracionPorc) {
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

	public void setTxtTbiodigestorSsecundarioConcentracionPorc(InputText txtTbiodigestorSsecundarioConcentracionPorc) {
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

	public void setTxtTbiodigestorSulfatosMgL(InputText txtTbiodigestorSulfatosMgL) {
		this.txtTbiodigestorSulfatosMgL = txtTbiodigestorSulfatosMgL;
	}

	public InputText getTxtTbiodigestorTemperaturaC() {
		return txtTbiodigestorTemperaturaC;
	}

	public void setTxtTbiodigestorTemperaturaC(InputText txtTbiodigestorTemperaturaC) {
		this.txtTbiodigestorTemperaturaC = txtTbiodigestorTemperaturaC;
	}

	public InputText getTxtTbiodigestorTiempoDeDigestionAnaerobia() {
		return txtTbiodigestorTiempoDeDigestionAnaerobia;
	}

	public void setTxtTbiodigestorTiempoDeDigestionAnaerobia(InputText txtTbiodigestorTiempoDeDigestionAnaerobia) {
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

	// CALCULOS DE BIODIGESTOR

	public void calcularBiodigestorBoton() {
		produccionDeLodosKgDia();
		ProduccionDeLodosM3Dia();
		SsecundarioProduccionDeLodosKgDia();
		SsecundarioProduccionDeLodosM3Dia();
		TiempoDeDigestionAnaerobia();
		VolumenDelTanqueDeBiodigestor();
		TbiodigestorTrh();
		TbiodigestorAnchoMUnidad();
		TbiodigestorCalculoDeArea();
		TbioLongitudMUnidad();
		TbiodigestorLongitudM();
		TbiodigestorAnchoM();
		TbiodigestorAlturaTotalM();
	}

	public void produccionDeLodosKgDia() {
		Double b18 = FacesUtils.checkDouble(txtTbiodigestorEficienciaSedimentadorPrimario);
		Double b17 = FacesUtils.checkDouble(txtTbiodigestorNumeroDeUnidades);
		Double b10 = FacesUtils.checkDouble(txtTbiodigestorSstMgL);
		Double b5 = FacesUtils.checkDouble(txtTbiodigestorQLS);

		if (b18 != null && b17 != null && b10 != null && b5 != null) {
			Double resultado = (b18 * b10 * b5 * 0.0864) / b17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorSprimarioProduccionDeLodosKgDia.setValue(resultadoRedon);
		}

	}

	public void ProduccionDeLodosM3Dia() {

		Double b19 = FacesUtils.checkDouble(txtTbiodigestorSprimarioProduccionDeLodosKgDia);
		Double b20 = FacesUtils.checkDouble(txtTbiodigestorSprimarioConcentracionPorc);

		if (b19 != null && b20 != null) {
			Double resultado = b19 / (b20 * 10);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorSprimarioProduccionDeLodosM3Dia.setValue(resultadoRedon);
		}
	}

	public void SsecundarioProduccionDeLodosKgDia() {
		Double b22 = FacesUtils.checkDouble(txtTbiodigestorEficienciaSedimentadorSecundario);
		Double b10 = FacesUtils.checkDouble(txtTbiodigestorSstMgL);
		Double b5 = FacesUtils.checkDouble(txtTbiodigestorQLS);
		Double b18 = FacesUtils.checkDouble(txtTbiodigestorEficienciaSedimentadorPrimario);
		Double b17 = FacesUtils.checkDouble(txtTbiodigestorNumeroDeUnidades);

		if (b18 != null && b17 != null && b10 != null && b5 != null && b22 != null) {
			Double resultado = (b22 * b10 * b5 * 0.0864 * b18) / b17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorSsecundarioProduccionDeLodosKgDia.setValue(resultadoRedon);
		}

	}

	public void SsecundarioProduccionDeLodosM3Dia() {
		Double b23 = FacesUtils.checkDouble(txtTbiodigestorSsecundarioProduccionDeLodosKgDia);
		Double b24 = FacesUtils.checkDouble(txtTbiodigestorSsecundarioConcentracionPorc);

		if (b23 != null && b24 != null) {
			Double resultado = b23 / (b24 * 10);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorSsecundarioProduccionDeLodosM3Dia.setValue(resultadoRedon);
		}

	}

	public void TiempoDeDigestionAnaerobia() {
		Double b7 = FacesUtils.checkDouble(txtTbiodigestorTemperaturaC);

		if (b7 != null) {
			Double resultado = 30 * Math.pow(1.035, (35 - b7));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorTiempoDeDigestionAnaerobia.setValue(resultadoRedon);
		}

	}

	// CALCULOS DE Volumen del tanque de biodigestor

	public void VolumenDelTanqueDeBiodigestor() {
		Double b26 = FacesUtils.checkDouble(txtTbiodigestorTiempoDeDigestionAnaerobia);
		Double b25 = FacesUtils.checkDouble(txtTbiodigestorSsecundarioProduccionDeLodosM3Dia);
		Double b21 = FacesUtils.checkDouble(txtTbiodigestorSprimarioProduccionDeLodosM3Dia);

		if (b26 != null && b25 != null && b21 != null) {
			Double resultado = b26 * (b25 + b21);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorVolumenDelTanqueDeBiodigestor.setValue(resultadoRedon);
		}

	}

	public void TbiodigestorTrh() {
		Double b17 = FacesUtils.checkDouble(txtTbiodigestorNumeroDeUnidades);
		Double b29 = FacesUtils.checkDouble(txtTbiodigestorVolumenDelTanqueDeBiodigestor);
		Double b5 = FacesUtils.checkDouble(txtTbiodigestorQLS);

		if (b17 != null && b29 != null && b5 != null) {
			Double resultado = (b17 * b29 / (b5 / 1000)) / 3600;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorTrh.setValue(resultadoRedon);
		}

	}

	public void TbiodigestorAnchoMUnidad() {
		Double b29 = FacesUtils.checkDouble(txtTbiodigestorVolumenDelTanqueDeBiodigestor);
		Double b32 = FacesUtils.checkDouble(txtTbiodigestorProfundidadUtilMUnidad);

		if (b32 != null && b29 != null) {
			Double resultado = (Math.pow(b29 / b32, 0.5));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorAnchoMUnidad.setValue(resultadoRedon);
		}
	}

	public void TbiodigestorCalculoDeArea() {
		Double b33 = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);
		Double b44 = FacesUtils.checkDouble(txtTbiodigestorDistanciaALinderos);

		if (b33 != null && b44 != null) {
			Double resultado = Math.pow(b33 + 2 * b44, 2);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtTbiodigestorCalculoDeArea.setValue(resultadoRedon);
		}
	}

	public void TbioLongitudMUnidad() {
		Double anchoMunidad = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);

		Double resultado = anchoMunidad;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtTbiodigestorLongitudMUnidad.setValue(resultadoRedon);

	}

	public void TbiodigestorLongitudM() {
		Double anchoMunidad2 = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);

		Double resultado = anchoMunidad2;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtTbiodigestorLongitudM.setValue(resultadoRedon);

	}

	public void TbiodigestorAnchoM() {
		Double anchoMunidad3 = FacesUtils.checkDouble(txtTbiodigestorAnchoMUnidad);

		Double resultado = anchoMunidad3;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtTbiodigestorAnchoM.setValue(resultadoRedon);

	}

	public void TbiodigestorAlturaTotalM() {
		Double b32 = FacesUtils.checkDouble(txtTbiodigestorProfundidadUtilMUnidad);

		Double resultado = b32 + 1;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtTbiodigestorAlturaTotalM.setValue(resultadoRedon);

	}

	// CALCULOS Fpercolador

	public void calcularPercoladorBoton() {

		CaudalPorUnidadDeTratamiento();
		CargaOrganicaUnidadKgdbo5M3Dia();
		KA20EnFuncionDeLaAlturaAdoptada();
		KATemperaturaDeDiseno();
		AreaRequeridaParaRemocionDeseadaEnElFiltro();
		DiametroM();
		FiltroDiametroM();
		AlturaFalsoFondo();
		CargaHidraulicaAplicadaLM2Min();
		CargaOrganicaAplicadaKgdbo5M3();
		DimensionAlturaUtilM();
		VolumenRequeridoDeMedioFiltranteM3();
		FiltroAlturaTotalM();
		FiltroAlturaDeLechoM();
		ProduccionDeLodosKgDiaf();
		RemocionRequeridaFpercolador();
		Dqoafluente();
		dbo5afluente();
		sstafluente();

	}

	public void CaudalPorUnidadDeTratamiento() {
		Double B2 = FacesUtils.checkDouble(txtFpercoladorQLS);
		Double B13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);

		if (B2 != null && B13 != null) {
			Double resultado = (B2 / B13);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorCaudalPorUnidadDeTratamiento.setValue(resultadoRedon);
		}
	}

	public void CargaOrganicaUnidadKgdbo5M3Dia() {
		Double B6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double B13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);
		Double B15 = FacesUtils.checkDouble(txtFpercoladorFactorDeRecirculacion);

		if (B6 != null && B13 != null && B15 != null) {
			Double resultado = (B6 / B13) * (1 / (1 + B15));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia.setValue(resultadoRedon);
		}
	}

	public void KA20EnFuncionDeLaAlturaAdoptada() {
		Double B6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double B14 = FacesUtils.checkDouble(txtFpercoladorProfundidad);

		if (B6 != null && B14 != null) {
			Double resultado = 0.203 * Math.pow((6.1 / B14), 0.5) * Math.pow((150 / B6), 0.5);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada.setValue(resultadoRedon);
		}
	}

	public void KATemperaturaDeDiseno() {
		Double C25 = FacesUtils.checkDouble(txtFpercoladorKA20EnFuncionDeLaAlturaAdoptada);
		Double B4 = FacesUtils.checkDouble(txtFpercoladorTemperaturaC);

		if (C25 != null && B4 != null) {
			Double resultado = C25 * Math.pow(1.035, (B4 - 20));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorKATemperaturaDeDiseno.setValue(resultadoRedon);

		}
	}

	public void AreaRequeridaParaRemocionDeseadaEnElFiltro() {
		Double C23 = FacesUtils.checkDouble(txtFpercoladorCaudalPorUnidadDeTratamiento);
		Double B16 = FacesUtils.checkDouble(txtFpercoladorDbo5EfluenteMgL);
		Double B6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double C26 = FacesUtils.checkDouble(txtFpercoladorKATemperaturaDeDiseno);
		Double B14 = FacesUtils.checkDouble(txtFpercoladorProfundidad);

		if (C23 != null && B16 != null && B6 != null && C26 != null && B14 != null) {
			Double resultado = C23 * Math.pow((Math.log(B16 / B6) / (-C26 * B14)), 2);
			Double resultadoRedon = Math.round(resultado * 1000.0) / 1000.0;
			txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro.setValue(resultadoRedon);
		}
	}

	public void DiametroM() {
		Double C27 = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);

		if (C27 != null) {

			Double resultado = Math.pow((4 * C27 / 3.141592654), 0.5);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorDiametroM.setValue(resultadoRedon);
		}
	}

	public void FiltroDiametroM() {
		Double C33 = FacesUtils.checkDouble(txtFpercoladorDiametroM);

		if (C33 != null) {

			Double resultado = C33;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorFiltroDiametroM.setValue(resultadoRedon);
		}

	}

	public void AlturaFalsoFondo() {
		Double c37 = FacesUtils.checkDouble(txtFpercoladorFiltroDiametroM);

		if (c37 != null) {

			Double resultado = (0.05 * c37) / 0.95;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorAlturaFalsoFondo.setValue(resultadoRedon);
		}

	}

	///////////
	public void CargaHidraulicaAplicadaLM2Min() {
		Double C23 = FacesUtils.checkDouble(txtFpercoladorCaudalPorUnidadDeTratamiento);
		Double C27 = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);

		if (C27 != null && C23 != null) {

			Double resultado = (C23 * 60) / (C27);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorCargaHidraulicaAplicadaLM2Min.setValue(resultadoRedon);
		}
	}

	public void CargaOrganicaAplicadaKgdbo5M3() {
		Double C24 = FacesUtils.checkDouble(txtFpercoladorCargaOrganicaUnidadKgdbo5M3Dia);
		Double B14 = FacesUtils.checkDouble(txtFpercoladorProfundidad);
		Double C27 = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);
		if (C24 != null && B14 != null && C27 != null) {

			Double resultado = C24 / (C27 * B14);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorCargaOrganicaAplicadaKgdbo5M3.setValue(resultadoRedon);
		}
	}

	public void DimensionAlturaUtilM() {
		Double B14 = FacesUtils.checkDouble(txtFpercoladorProfundidad);

		if (B14 != null) {

			Double resultado = B14;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorDimensionAlturaUtilM.setValue(resultadoRedon);
		}
	}

	public void VolumenRequeridoDeMedioFiltranteM3() {
		Double c27 = FacesUtils.checkDouble(txtFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro);
		Double c34 = FacesUtils.checkDouble(txtFpercoladorDimensionAlturaUtilM);

		if (c27 != null && c34 != null) {

			Double resultado = c27 * c34;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorVolumenRequeridoDeMedioFiltranteM3.setValue(resultadoRedon);
		}
	}

	public void FiltroAlturaTotalM() {
		Double C34 = FacesUtils.checkDouble(txtFpercoladorDimensionAlturaUtilM);
		Double C42 = FacesUtils.checkDouble(txtFpercoladorEspesorDeLosaIntermediaM);
		Double C28 = FacesUtils.checkDouble(txtFpercoladorAlturaFalsoFondo);

		if (C34 != null && C42 != null && C28 != null) {

			Double resultado = C34 + C42 + C28 + 0.5;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorFiltroAlturaTotalM.setValue(resultadoRedon);
		}
	}

	public void FiltroAlturaDeLechoM() {
		Double B14 = FacesUtils.checkDouble(txtFpercoladorProfundidad);

		if (B14 != null) {

			Double resultado = B14;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorFiltroAlturaDeLechoM.setValue(resultadoRedon);
		}
	}

	public void ProduccionDeLodosKgDiaf() {
		Double b6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double b13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);
		Double b2 = FacesUtils.checkDouble(txtFpercoladorQLS);

		if (b13 != null && b6 != null && b2 != null) {

			Double resultado = (0.4 * b2 * b6 * 0.0864 / b13) / 4;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtFpercoladorProduccionDeLodosKgDia.setValue(resultadoRedon);
		}
	}

	public void RemocionRequeridaFpercolador() {
		Double b6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double b16 = FacesUtils.checkDouble(txtFpercoladorDbo5EfluenteMgL);

		Double resultado = (b6 - b16) / b6;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtFpercoladorPorcRemocionReqFiltroPercolador.setValue(resultadoRedon);

	}

	public void Dqoafluente() {
		Double b5 = FacesUtils.checkDouble(txtFpercoladorQLS);
		Double b2 = FacesUtils.checkDouble(txtFpercoladorDqoMgL);
		Double b13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);

		Double resultado = b5 * (b2 / b13) * 86400 / 1000000;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtFpercoladorDqoAfluenteKgDia.setValue(resultadoRedon);

	}

	public void dbo5afluente() {
		Double b6 = FacesUtils.checkDouble(txtFpercoladorDboMgL);
		Double b2 = FacesUtils.checkDouble(txtFpercoladorDqoMgL);
		Double b13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);

		Double resultado = b6 * (b2 / b13) * 86400 / 1000000;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtFpercoladorDbo5AfluenteKgDia.setValue(resultadoRedon);

	}

	public void sstafluente() {
		Double b2 = FacesUtils.checkDouble(txtFpercoladorDqoMgL);
		Double b13 = FacesUtils.checkDouble(txtFpercoladorNumeroDeUnidades);
		Double b7 = FacesUtils.checkDouble(txtFpercoladorSstMgL);

		Double resultado = b7 * (b2 / b13) * 86400 / 1000000;
		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtFpercoladorSstAfluenteKgDia.setValue(resultadoRedon);

	}

	// CALCULOS DE LODOS ACTIVADOS

	public void calcularLodosActivadosBoton() {
		ProduccionDeLodosKgDia();
		VolumenDelTanqueDeAeracion();
		LactivadosTrh();
		AnchoMUnidad();
		LongitudMUnidad();
		AlturaTotalM();
		LCalculoDeArea();
		numerounidad();
		cargasobrevertedero();
		caudalmaximohorariosedi();
		caudalporUnidad();
		areaunidad();
		volumensedi();
		tiempoderetencion();
		remsst();
		remdbo5();
		dqoefluente();
		dbo5efluente();
		sstefluente();
		alturaTotalM();
		diametroM();
	}

	public void ProduccionDeLodosKgDia() {
		Double B9 = FacesUtils.checkDouble(txtLactivadosDboMgL);
		Double C60 = FacesUtils.checkDouble(txtSsecundarioRemdbo5);
		Double B5 = FacesUtils.checkDouble(txtLactivadosQLS);
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);

		if (B9 != null && C60 != null && B5 != null && B17 != null) {

			Double resultado = (0.6 * B9 * (C60) * 0.0864 * B5) / B17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosProduccionDeLodosKgDia.setValue(resultadoRedon);
		}
	}

	public void VolumenDelTanqueDeAeracion() {
		Double B9 = FacesUtils.checkDouble(txtLactivadosDboMgL);
		Double B18 = FacesUtils.checkDouble(txtLactivadosRelacAMReco0204);
		Double B5 = FacesUtils.checkDouble(txtLactivadosQLS);
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);
		Double B19 = FacesUtils.checkDouble(txtLactivadosXvMgLSsvlmRecom15003000);

		if (B9 != null && B18 != null && B5 != null && B17 != null && B19 != null) {

			Double resultado = B9 * 24 * 3600 * B5 / (1000 * B18 * B19 * B17);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosVolumenDelTanqueDeAeracion.setValue(resultadoRedon);
		}
	}

	public void LactivadosTrh() {
		Double B21 = FacesUtils.checkDouble(txtLactivadosVolumenDelTanqueDeAeracion);
		Double B5 = FacesUtils.checkDouble(txtLactivadosQLS);
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);

		if (B5 != null && B17 != null && B21 != null) {

			Double resultado = (B17 * B21 / (B5 / 1000)) / 3600;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosTrh.setValue(resultadoRedon);
		}
	}

	public void AnchoMUnidad() {
		Double B21 = FacesUtils.checkDouble(txtLactivadosVolumenDelTanqueDeAeracion);
		Double B24 = FacesUtils.checkDouble(txtLactivadosProfundidadUtilMUnidad);

		if (B24 != null && B21 != null) {

			Double resultado = Math.pow((B21 / B24), 0.5);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosAnchoMUnidad.setValue(resultadoRedon);
		}
	}

	public void LongitudMUnidad() {
		Double B25 = FacesUtils.checkDouble(txtLactivadosAnchoMUnidad);

		if (B25 != null) {

			Double resultado = B25;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosLongitudMUnidad.setValue(resultadoRedon);
		}
	}

	public void AlturaTotalM() {
		Double B24 = FacesUtils.checkDouble(txtLactivadosProfundidadUtilMUnidad);

		if (B24 != null) {

			Double resultado = B24 + 1;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosAlturaTotalM.setValue(resultadoRedon);
		}
	}

	public void LCalculoDeArea() {
		Double B25 = FacesUtils.checkDouble(txtLactivadosAnchoMUnidad);
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);
		Double A36 = FacesUtils.checkDouble(txtLactivadosDistanciaALinderos);

		if (B25 != null && B17 != null && A36 != null) {

			Double resultado = Math.pow((B25 + 2 * A36), 2) * B17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLactivadosCalculoDeArea.setValue(resultadoRedon);
		}
	}

	// sedisecudnario
	public void numerounidad() {
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);

		if (B17 != null) {

			Double resultado = B17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtNumeroUndSedi.setValue(resultadoRedon);
		}
	}

	public void cargasobrevertedero() {
		Double constan = 0.0124;

		if (constan != null) {

			Double resultado = constan * 15000;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtCargasobreVertederom3Mdiasedi.setValue(resultadoRedon);
		}
	}

	public void caudalmaximohorariosedi() {
		Double B17 = FacesUtils.checkDouble(txtLactivadosNumeroDeUnidades);
		Double qls = FacesUtils.checkDouble(txtLactivadosQLS);

		if (B17 != null && qls != null) {

			Double resultado = qls * 2 / B17;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtCaudalmaximohorariosed.setValue(resultadoRedon);
		}
	}

	public void caudalporUnidad() {
		Double C43 = FacesUtils.checkDouble(txtNumeroUndSedi);
		Double C51 = FacesUtils.checkDouble(txtCaudalmaximohorariosed);

		if (C51 != null && C43 != null) {

			Double resultado = C51 / C43;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtcaudalporUnidadsedi.setValue(resultadoRedon);
		}
	}

	public void areaunidad() {
		Double C43 = FacesUtils.checkDouble(txtcaudalporUnidadsedi);
		Double C51 = FacesUtils.checkDouble(txtpruebam3m2d);

		if (C51 != null && C43 != null) {

			Double resultado = C51 * 86.4 / C43;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtareaporUnidadsedi.setValue(resultadoRedon);
		}
	}

	public void volumensedi() {
		Double C53 = FacesUtils.checkDouble(txtcaudalporUnidadsedi);
		Double C54 = FacesUtils.checkDouble(txtalturautilsedi);

		if (C53 != null && C54 != null) {

			Double resultado = C53 * C54;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtvoulmensedi.setValue(resultadoRedon);
		}
	}

	// =24*C56/(C52*86,4)

	public void tiempoderetencion() {
		Double C53 = FacesUtils.checkDouble(txtcaudalporUnidadsedi);
		Double C54 = FacesUtils.checkDouble(txtvoulmensedi);

		if (C53 != null && C54 != null) {

			Double resultado = 24 * C54 / (C53 * 86.4);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txttiemporetencionsedi.setValue(resultadoRedon);
		}
	}

	public void remsst() {
		Double C57 = FacesUtils.checkDouble(txttiemporetencionsedi);

		if (C57 != null) {

			Double resultado = C57 / (0.008 + 0.0203 * C57) / 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtremsstsedi.setValue(resultadoRedon);
		}
	}

	public void remdbo5() {
		Double C57 = FacesUtils.checkDouble(txtremsstsedi);
		Double C52 = FacesUtils.checkDouble(txtLactivadosDqoMgL);
		Double C53 = FacesUtils.checkDouble(txtLactivadosDboMgL);

		if (C57 != null && C52 != null && C53 != null) {

			Double resultado = (C52 / C53) * (1 - C57) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtremdbo5sedi.setValue(resultadoRedon);
		}
	}

	public void dqoefluente() {
		Double C57 = FacesUtils.checkDouble(txtremdbo5sedi);
		Double C52 = FacesUtils.checkDouble(txtLactivadosDqoMgL);
		Double C53 = FacesUtils.checkDouble(txtLactivadosDboMgL);

		if (C57 != null && C52 != null && C53 != null) {

			Double resultado = (C52 / C53) * (1 - C57) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtDQoefluentemgLsedi.setValue(resultadoRedon);
		}
	}

	public void dbo5efluente() {
		Double C57 = FacesUtils.checkDouble(txtremdbo5sedi);
		Double C53 = FacesUtils.checkDouble(txtLactivadosDboMgL);

		if (C57 != null && C53 != null) {

			Double resultado = (1 - C57) * C53;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtDBO5efluentemglsedi.setValue(resultadoRedon);
		}
	}

	public void sstefluente() {
		Double C57 = FacesUtils.checkDouble(txtLactivadosSstMgL);
		Double C53 = FacesUtils.checkDouble(txtremsstsedi);

		if (C57 != null && C53 != null) {

			Double resultado = (1 - C53) * C57;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtSSTefluentemgLsedi.setValue(resultadoRedon);
		}
	}

	public void alturaTotalM() {
		Double C57 = FacesUtils.checkDouble(txtalturautilsedi);

		if (C57 != null) {

			Double resultado = C57 + 0.5;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtAlturTotalmsedi.setValue(resultadoRedon);
		}
	}

	public void diametroM() {
		String seccion = FacesUtils.checkString(txtseccionsedi);
		Double C53 = FacesUtils.checkDouble(txtareaporUnidadsedi);

		if (seccion != null && C53 != null) {

			Double resultado = 0.0;

			if (seccion.equals("circular")) {
				resultado = Math.pow((C53 * 4) / Math.PI, 0.5);
			}
			if (seccion.equals("cuadrado")) {
				resultado = Math.pow(C53, 0.5);
			} else if (seccion.equals("rectangular")) {
				resultado = Math.pow(C53 / 5, 0.5);
			}

			// =SI(C55="circular";(C53*4/PI())^0,5;SI(C55="cuadrado";C53^0,5;SI(C55="rectangular";(C53/5)^0,5)))

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtDiametromsedi.setValue(resultadoRedon);
		}

	}

	// BOTON PARA CALCULLAR COLECTORES

	public void calcularBotonColectores() {
		NumeroDeCamarasEstimado();
		CaidasEnCamaras();
		CaidaPorPendiente();
		CaidaTotal();
		ProfundidadDeLlegada();

		///////////////////////////////////

		SeccionesDeCamaras();
		LcolectoresCamaras1525();
		LcolectoresCamaras2535();
		LcolectoresCamarasDe3540();
		LcolectoresCamrasDeMayor45();
		LcolectoresQTuboLleno();
		DiametroCalculado();
		diametroComercialSeleccionado();

		LcolectoresEntibados();
		AlturaDeExcesoEntibado();
		LongitudDeEntibado();
		AnchoDeLaExcavacion();
		DiametroExterno();
		FranjaTuberia();
		PorcDeLongitudDeExcavacionEnSeco();
		DiasDeBombeoDeAgua();
	}

	public void NumeroDeCamarasEstimado() {
		Double c1 = FacesUtils.checkDouble(txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta);

		if (c1 != null) {
			Double resultado = (c1 / 80);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			Double result = Math.ceil(resultado);
			txtLcolectoresNumeroDeCamarasEstimado.setValue(result);

		}

	}

	public void CaidasEnCamaras() {
		Double c17 = FacesUtils.checkDouble(txtLcolectoresCaidaEnCamara);
		Double c2 = FacesUtils.checkDouble(txtLcolectoresNumeroDeCamarasEstimado);

		if (c17 != null) {
			Double resultado = (c17 * c2);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCaidasEnCamaras.setValue(resultadoRedon);
		}

	}

	public void CaidaPorPendiente() {
		Double c1 = FacesUtils.checkDouble(txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta);
		Double c13 = FacesUtils.checkDouble(txtLcolectoresSAsumidaPendienteDeLaTuberia);

		if (c1 != null && c13 != null) {
			Double resultado = c1 * c13;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCaidaPorPendiente.setValue(resultadoRedon);
		}

	}

	public void CaidaTotal() {
		Double c19 = FacesUtils.checkDouble(txtLcolectoresCaidaPorPendiente);
		Double c18 = FacesUtils.checkDouble(txtLcolectoresCaidasEnCamaras);

		if (c19 != null && c18 != null) {
			Double resultado = c19 + c18;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCaidaTotal.setValue(resultadoRedon);
		}

	}

	public void ProfundidadDeLlegada() {
		Double c20 = FacesUtils.checkDouble(txtLcolectoresCaidaTotal);
		Double c21 = FacesUtils.checkDouble(txtLcolectoresProfundidadInicialColectorFinal);

		if (c20 != null && c21 != null) {
			Double resultado = c20 + c21;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresProfundidadDeLlegada.setValue(resultadoRedon);
		}

	}

	public void SeccionesDeCamaras() {
		Double c22 = FacesUtils.checkDouble(txtLcolectoresProfundidadDeLlegada);

		if (c22 != null) {

			Double resultado = 0.0;

			if (c22 > 4.5) {
				resultado = 4.0;
			} else if (c22 > 3.5) {
				resultado = 3.0;
			} else if (c22 > 2.5) {
				resultado = 2.0;
			} else if (c22 < 2.5) {
				resultado = 1.0;
			} else {
				resultado = 0.0;
			}

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresSeccionesDeCamaras.setValue(resultadoRedon);
		}

	}

	public void LcolectoresCamaras1525() {
		Double c3 = FacesUtils.checkDouble(txtLcolectoresSeccionesDeCamaras);
		Double c2 = FacesUtils.checkDouble(txtLcolectoresNumeroDeCamarasEstimado);

		if (c3 != null && c2 != null) {
			Double resultado = 0.0;

			if (c3 == 4.0) {
				resultado = c2 / 4;
			} else if (c3 == 3.0) {
				resultado = c2 / 3;
			} else if (c3 == 2.0) {
				resultado = c2 / 2;
			} else {
				resultado = c2;
			}

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCamaras1525.setValue(resultadoRedon);
		}

	}

	public void LcolectoresCamaras2535() {
		Double c4 = FacesUtils.checkDouble(txtLcolectoresCamaras1525);
		Double c2 = FacesUtils.checkDouble(txtLcolectoresNumeroDeCamarasEstimado);

		if (c4 != null && c2 != null) {
			Double resultado = 0.0;
			Double algo2 = c2 / 3;
			Double redonAlgof2 = Math.round(algo2 * 100.0) / 100.0;
			Double algo3 = c2 / 4;
			Double redondeo3 = Math.round(algo3 * 100.0) / 100.0;
			Double algo4 = c2 / 2;
			Double redondeo4 = Math.round(algo4 * 100.0) / 100.0;

			if (c4.equals(redondeo4)) {
				resultado = c4;
			}
			if (c4.equals(redonAlgof2)) {
				resultado = c4;
			}
			if (c4.equals(redondeo3)) {
				resultado = c4;
			}

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCamaras2535.setValue(resultadoRedon);
		}

	}

	public void LcolectoresCamarasDe3540() {
		Double c4 = FacesUtils.checkDouble(txtLcolectoresCamaras1525);
		Double c2 = FacesUtils.checkDouble(txtLcolectoresNumeroDeCamarasEstimado);

		Double resultado = 0.0;

		if (c4 != null && c2 != null) {

			Double redondeado1 = (Math.round((c2 / 3) * 100.0) / 100.0);
			Double redondeado2 = (Math.round((c2 / 4) * 100.0) / 100.0);
			if (c4.equals(redondeado1)) {
				resultado = c4;
			}
			if (c4.equals(redondeado2)) {
				resultado = c2 / 4;
			}

		}

		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtLcolectoresCamarasDe3540.setValue(resultadoRedon);

	}

	public void LcolectoresCamrasDeMayor45() {
		Double c4 = FacesUtils.checkDouble(txtLcolectoresCamaras1525);
		Double c2 = FacesUtils.checkDouble(txtLcolectoresNumeroDeCamarasEstimado);

		if (c4 != null && c2 != null) {

			Double resultado = 0.0;
			if (c4 == (c2 / 4)) {
				resultado = c4;
			} else {
				resultado = 0.0;
			}

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresCamrasDeMayor45.setValue(resultadoRedon);
		}

	}

	public void LcolectoresQTuboLleno() {
		Double c8 = FacesUtils.checkDouble(txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar);
		Double c11 = FacesUtils.checkDouble(txtLcolectoresRelacionQQ);

		if (c8 != null && c11 != null) {

			Double resultado = c8 / c11;

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresQTuboLleno.setValue(resultadoRedon);
		}

	}

	public void DiametroCalculado() {
		Double c8 = FacesUtils.checkDouble(txtLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar);
		Double c13 = FacesUtils.checkDouble(txtLcolectoresSAsumidaPendienteDeLaTuberia);
		Double c0 = FacesUtils.checkDouble(txtLcolectoresRelacionQQ);

		if (c8 != null && c13 != null) {
			Double calcurelacion = c8 / c0;
			Double resultado = Math.pow(4, 5.0 / 8.0)
					* Math.pow((calcurelacion * 0.013 / (Math.PI * Math.sqrt(c13))), 3.0 / 8.0);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresDiametroCalculado.setValue(resultadoRedon);
		}

	}

	public void diametroComercialSeleccionado() {
		Double c14 = FacesUtils.checkDouble(txtLcolectoresDiametroCalculado);

		if (c14 != null) {
			Double resultado = 0.0;

			if (c14 <= 0.099) {
				resultado = 0.099;

			}
			if (c14 >= 0.099 && c14 <= 0.145) {
				resultado = 0.145;

			}
			if (c14 > 0.145 && c14 <= 0.182) {
				resultado = 0.182;
			}
			if (c14 > 0.182 && c14 <= 0.227) {
				resultado = 0.227;
			}
			if (c14 > 0.227 && c14 <= 0.284) {
				resultado = 0.284;
			}
			if (c14 > 0.284 && c14 <= 0.327) {
				resultado = 0.327;
			}
			if (c14 > 0.327 && c14 <= 0.362) {
				resultado = 0.362;
			}
			if (c14 > 0.362 && c14 <= 0.407) {
				resultado = 0.407;
			}
			if (c14 > 0.407 && c14 <= 0.452) {
				resultado = 0.452;
			}
			if (c14 > 0.452 && c14 <= 0.595) {
				resultado = 0.595;
			}
			if (c14 > 0.595 && c14 <= 0.67) {
				resultado = 0.67;
			}
			if (c14 > 0.67 && c14 <= 0.747) {
				resultado = 0.747;
			}
			if (c14 > 0.747 && c14 <= 0.824) {
				resultado = 0.824;
			}
			if (c14 > 0.824 && c14 <= 0.9) {
				resultado = 0.9;
			}
			if (c14 > 0.9 && c14 <= 0.9776) {
				resultado = 0.9776;
			}
			if (c14 > 0.9776 && c14 <= 1.054) {
				resultado = 1.054;
			}

			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresDiametroComercialSeleccionado.setValue(resultadoRedon);
		}

	}

	public void DiametroExterno() {
		Double c15 = FacesUtils.checkDouble(txtLcolectoresDiametroComercialSeleccionado);
		Double resultado = 0.0;

		if (c15 <= 0.099) {
			resultado = 110.0;
		}
		if (c15 >= 0.099 && c15 <= 0.145) {
			resultado = 160.0;
		}
		if (c15 > 0.145 && c15 <= 0.182) {
			resultado = 200.0;
		}
		if (c15 > 0.182 && c15 <= 0.227) {
			resultado = 250.0;
		}
		if (c15 > 0.227 && c15 <= 0.284) {
			resultado = 315.0;
		}
		if (c15 > 0.227 && c15 <= 0.327) {
			resultado = 355.0;
		}
		if (c15 > 0.327 && c15 <= 0.362) {
			resultado = 450.0;
		}
		if (c15 > 0.362 && c15 <= 0.407) {
			resultado = 455.0;
		}
		if (c15 > 0.407 && c15 <= 0.452) {
			resultado = 500.0;
		}
		if (c15 > 0.452 && c15 <= 0.595) {
			resultado = 650.0;
		}
		if (c15 > 0.595 && c15 <= 0.67) {
			resultado = 730.0;
		}
		if (c15 > 0.67 && c15 <= 0.747) {
			resultado = 813.0;
		}
		if (c15 > 0.747 && c15 <= 0.824) {
			resultado = 898.0;
		}
		if (c15 > 0.824 && c15 <= 0.9) {
			resultado = 980.0;
		}
		if (c15 > 0.9 && c15 <= 0.9776) {
			resultado = 1065.0;
		}
		if (c15 > 0.9776 && c15 <= 1.054) {
			resultado = 1149.0;
		}
		if (c15 > 1.054 && c15 <= 1.127) {
			resultado = 1227.0;
		}
		if (c15 > 1.127 && c15 <= 1.202) {
			resultado = 1302.0;
		}
		if (c15 > 1.202 && c15 <= 1.295) {
			resultado = 1395.0;
		}
		if (c15 > 1.295 && c15 <= 1.355) {
			resultado = 1455.0;
		}
		if (c15 > 1.355 && c15 <= 1.507) {
			resultado = 1607.0;
		}
		Double result = resultado / 1000;
		Double resultadoRedon = Math.round(result * 100.0) / 100.0;
		txtLcolectoresDiametroExterno.setValue(resultadoRedon);
	}

	public void LcolectoresEntibados() {
		Double c22 = FacesUtils.checkDouble(txtLcolectoresProfundidadDeLlegada);

		if (c22 != null) {

			String resultado;

			if (c22 > 2.5) {
				resultado = "SÃ­";
			} else {
				resultado = "No";
			}
			txtLcolectoresEntibados.setValue(resultado);
		}

	}

	public void AlturaDeExcesoEntibado() {
		Double c22 = FacesUtils.checkDouble(txtLcolectoresProfundidadDeLlegada);

		if (c22 != null) {
			Double resultado = (c22 - 2.5);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresAlturaDeExcesoEntibado.setValue(resultadoRedon);
		}

	}

	public void LongitudDeEntibado() {
		Double c13 = FacesUtils.checkDouble(txtLcolectoresSAsumidaPendienteDeLaTuberia);
		Double c24 = FacesUtils.checkDouble(txtLcolectoresAlturaDeExcesoEntibado);

		if (c13 != null && c24 != null) {
			Double resultado = c24 / c13;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresLongitudDeEntibado.setValue(resultadoRedon);
		}

	}

	public void AnchoDeLaExcavacion() {
		Double c15 = FacesUtils.checkDouble(txtLcolectoresDiametroComercialSeleccionado);
		Double resultado = 0.0;

		if (c15 <= 0.099) {
			resultado = 0.099;
		}
		if (c15 <= 0.145) {
			resultado = 0.145;
		}
		if (c15 <= 0.182) {
			resultado = 0.182;
		}
		if (c15 <= 0.227) {
			resultado = 0.227;
		}
		if (c15 <= 0.284) {
			resultado = 0.284;
		}
		if (c15 <= 0.327) {
			resultado = 0.327;
		}
		if (c15 <= 0.362) {
			resultado = 0.362;
		}
		if (c15 <= 0.407) {
			resultado = 0.407;
		}
		if (c15 <= 0.452) {
			resultado = 0.452;
		}
		if (c15 <= 0.595) {
			resultado = 0.595;
		}
		if (c15 <= 0.67) {
			resultado = 0.67;
		}
		if (c15 <= 0.747) {
			resultado = 0.747;
		}
		if (c15 <= 0.824) {
			resultado = 0.824;
		}
		if (c15 <= 0.9) {
			resultado = 0.9;
		}
		if (c15 <= 0.9776) {
			resultado = 0.9776;
		}
		if (c15 <= 1.054) {
			resultado = 1.054;
		}
		if (c15 <= 1.127) {
			resultado = 1.127;
		}
		if (c15 <= 1.202) {
			resultado = 1.202;
		}
		if (c15 <= 1.295) {
			resultado = 1.295;
		}
		if (c15 <= 1.355) {
			resultado = 1.355;
		}
		if (c15 <= 1.507) {
			resultado = 1.507;
		}

		Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
		txtLcolectoresAnchoDeLaExcavacion.setValue(resultadoRedon);
	}

	// double resultado = C1 * C16 * C16 - (Math.PI * Math.pow(C16, 2)) / 4;

	public void FranjaTuberia() {
		Double c1 = FacesUtils.checkDouble(txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta);
		Double c16 = FacesUtils.checkDouble(txtLcolectoresDiametroExterno);

		if (c1 != null && c16 != null) {
			Double resultado = c1 * c16 * c16 - (Math.PI * Math.pow(c16, 2)) / 4;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresFranjaTuberia.setValue(resultadoRedon);
		}

	}

	// txtLcolectoresPorcDeLongitudDeExcavacionEnSeco

	public void PorcDeLongitudDeExcavacionEnSeco() {
		Double c29 = FacesUtils.checkDouble(txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua);

		if (c29 != null) {
			Double resultado = 100 - c29;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresPorcDeLongitudDeExcavacionEnSeco.setValue(resultadoRedon);
		}

	}

	public void DiasDeBombeoDeAgua() {
		Double c29 = FacesUtils.checkDouble(txtLcolectoresPorcDeLongitudDeExcavacionBajoAgua);
		Double c1 = FacesUtils.checkDouble(txtLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta);

		if (c29 != null && c1 != null) {
			Double resultado = c1 * c29 / (100 * 10);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtLcolectoresDiasDeBombeoDeAgua.setValue(resultadoRedon);
		}

	}

	// metodo para ocultar al usuario formularios
	public void ocultarTecnologias() {
		try {
			String tecnologia1 = FacesUtils.checkString(txtTipoTecnologia);
			String tecnologia2 = FacesUtils.checkString(tipoTecnologia2);

			String primarioOsecundaria = FacesUtils.checkString(txtPrimarioOsecun);

			if (tecnologia1 != null && tecnologia1.equals("laguna_altat")) {
				ocultarLaguna = "true";
				ocultarUasb = "false";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "false";

				Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
						"laguna_altat" };
				List<TecnologiaTratamientoAgua> lista = null;

				lista = (alternativaStaIdFinal != null)
						? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAgua(condicion, null, null)
						: null;

				if (lista != null && lista.size() > 0) {
					TecnologiaTratamientoAgua entityT = lista.get(0);
					Long idRegistro = entityT.getTecnologiaTratamientoAguaId();
					// buscamos y pasamos valores a las variables de entrada de cada tecnologia
					txtDzmTiempoDeRetencionTotalenLaathoras.setValue(entityT.getDzmTiempoDeRetencionTotalenLaathoras());

					CalcularLagunaAlta();

					dataDetalle = null;
					dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(idRegistro);

				}

			}
			if (tecnologia1 != null && tecnologia1.equals("uasb_circular")) {
				ocultarLaguna = "false";
				ocultarUasb = "true";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "false";

				Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
						"uasb_circular" };
				List<TecnologiaTratamientoAguaUasbcircu> lista = null;

				lista = (alternativaStaIdFinal != null)
						? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAguaUasbcircu(condicion, null,
								null)
						: null;

				if (lista != null && lista.size() > 0) {
					TecnologiaTratamientoAguaUasbcircu entityT = lista.get(0);
					// buscamos y pasamos valores a las variables de entrada de cada tecnologia
					txtUasbdimenCargaOrganicaKgdqo.setValue(entityT.getUasbdimenCargaOrganicaKgdqo());

					CalcularLagunaAlta();

				}

			}

			if (tecnologia1 != null && tecnologia1.equals("sedimentador_pri")) {
				ocultarLaguna = "false";
				ocultarUasb = "false";
				ocultarSediprimario = "true";
				ocultarTanqueSeptico = "false";

			}

			if (tecnologia1 != null && tecnologia1.equals("tanque_sep")) {
				ocultarLaguna = "false";
				ocultarUasb = "false";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "true";

			}

			if (tecnologia2 != null && tecnologia2.equals("tanque_sep")) {
				ocultarLaguna = "false";
				ocultarUasb = "false";
				ocultarSediprimario = "false";
				ocultarTanqueSeptico = "true";

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void tipotecnologia2() {

		String tecnologia2 = FacesUtils.checkString(tipoTecnologia2);
		try {
			if (tecnologia2 != null && tecnologia2.equals("Biodigestor")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "true";
				ocultarColectores = "false";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";

			}
			if (tecnologia2 != null && tecnologia2.equals("Filtro percolador")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "false";
				ocultarFpercolador = "true";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";

			}
			if (tecnologia2 != null && tecnologia2.equals("Colectores_Secun")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "true";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";

			}
			if (tecnologia2 != null && tecnologia2.equals("sedi_secundario")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "flase";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "true";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";

			}
			if (tecnologia2 != null && tecnologia2.equals("lodos_lactivados")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "true";
				ocultarBiodigestor = "false";
				ocultarColectores = "flase";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";
			}
			if (tecnologia2 != null && tecnologia2.equals("filtro_anaero")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "flase";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "true";
			}

			if (tecnologia2 != null && tecnologia2.equals("facultiva_Bafles")) {
				ocultarHumedal = "false";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "flase";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "true";
				ocultarFanaerobio = "false";

				Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
						"facultiva_Bafles" };
				List<TecnologiaTratamientoAguaFacultiva> lista = null;

				lista = (alternativaStaIdFinal != null)
						? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAguaFacultiva(condicion, null,
								null)
						: null;

				if (lista != null && lista.size() > 0) {
					TecnologiaTratamientoAguaFacultiva entityT = lista.get(0);
					// buscamos y pasamos valores a las variables de entrada de cada tecnologia
					txtFacultivaH.setValue(entityT.getFacultivaH());

					CalcularLagunaAlta();

				}
			}

			if (tecnologia2 != null && tecnologia2.equals("humedal")) {
				ocultarHumedal = "true";
				ocultarlodosactivados = "false";
				ocultarBiodigestor = "false";
				ocultarColectores = "flase";
				ocultarFpercolador = "false";
				ocultarsediSecundario = "false";
				ocultarfacultativabafles = "false";
				ocultarFanaerobio = "false";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void calcularHumedal() {
		// datos de entrada
		Double caudalMedioLs = FacesUtils.checkDouble(txtCddQmedioLsunificacion);
		Double numeroUnidades = FacesUtils.checkDouble(txtnumeroUnidades);
		Double c19 = 0.0; // c19
		Double c34 = FacesUtils.checkDouble(txtCdaTemperaturaunificacion);
		Double c21 = FacesUtils.checkDouble(txtHuarticridisedboAfluenteMgl);
		Double c22 = FacesUtils.checkDouble(txtHuarticulosremocionDbo5Porcen);
		Double c24 = FacesUtils.checkDouble(txtnitrogenoAmoniacalAfluente);
		Double c25 = FacesUtils.checkDouble(txtHuarticulosremocionNPorcen);
		Double c27 = FacesUtils.checkDouble(txtHuarticulosstEfluenteMgl);
		Double c28 = FacesUtils.checkDouble(txtHuarticulosnoColiformesFecales100MlEfluente);
		Double c31 = FacesUtils.checkDouble(txtHuartidatosentralargoDeLaRaizM);
		Double c32 = FacesUtils.checkDouble(txtHuartidatosentraconductividadHidraulicaDelLechoM3m2d);
		Double c33 = FacesUtils.checkDouble(txtHuartidatosentraporosidadDelMedio);
		Double c35 = FacesUtils.checkDouble(txtHuartidatosentrapendiente);
		Double c36 = 1.104;
		Double c37 = FacesUtils.checkDouble(txtHuartidatosentraalturaDelMedioM);
		/////////////////////////////////////////////

		////////////////////////////////////////
		// contasntes
		Double c23 = 0.0;
		Double c38 = 0.0;
		Double c40 = 0.0;
		Double c39 = 0.0;
		Double c41 = 0.0;
		Double c42 = 0.0;
		Double c45 = 0.0;
		Double c46 = 0.0;
		Double c48 = 0.0;
		Double c44 = 0.0;
		Double c49 = 0.0;
		Double c51 = 0.0;
		Double c55 = 0.0;
		Double c56 = 0.0;
		Double c26 = 0.0;
		Double c57 = 0.0;
		Double c59 = 0.0;
		Double c60 = 0.0;
		Double c62 = 0.0;
		Double c58 = 0.0;
		Double c63 = 0.0;
		// caudalm3
		if (caudalMedioLs != null && numeroUnidades != null) {

			Double resultado = caudalMedioLs * 86.4 / numeroUnidades;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c19 = resultadoRedon;
		}

		// DBO efluente (mg/L)
		if (c21 != null && c22 != null) {
			Double resultado = c21 - (c21 * c22 / 100);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticridisedboEfluenteEsperadoMgl.setValue(resultadoRedon);
		}

		// Constante corregida para temperatura (DBO) (d-1)
		if (c36 != null && c34 != null) {
			Double resultado = c36 * Math.pow(1.06, c34 - 20);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosconstanteCorregidaParaTemperaturaDboD1.setValue(resultadoRedon);
			c38 = resultadoRedon;
		}

		// interna constante dbo efluente mgl
		if (c21 != null && c22 != null) {
			Double resultado = c21 - (c21 * c22 / 100);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c23 = resultadoRedon;

		}

		// Ã�rea superficial (m2)
		if (c37 != null && c19 != null && c21 != null && c23 != null && c38 != null && c33 != null) {

			Double resultado = (c19 * (Math.log(c21) - Math.log(c23))) / (c38 * c37 * c33);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosareaSuperficialM2.setValue(resultadoRedon);
			c39 = resultadoRedon;
		}

		// Ã�rea tranversal (m2)

		if (c19 != null && c32 != null && c35 != null) {

			Double resultado = c19 / (c32 * c35);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosareaTranversalM2.setValue(resultadoRedon);
			c40 = resultadoRedon;
		}

		// Ancho (m)
		if (c40 != null && c37 != null) {

			Double resultado = c40 / c37;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosanchoM.setValue(resultadoRedon);
			c41 = resultadoRedon;
		}

		// largo m
		if (c41 != null && c39 != null) {

			Double resultado = c39 / c41;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticuloslargoM.setValue(resultadoRedon);
			c42 = resultadoRedon;
		}

		// relacion largo ancho
		if (c41 != null && c42 != null) {

			Double resultado = c42 / c41;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosrelacionLargoancho.setValue(resultadoRedon);

		}

		// Tiempo de retenciÃ³n hidrÃ¡ulico (d)
		if (c41 != null && c42 != null && c37 != null && c33 != null && c19 != null) {

			Double resultado = (c42 * c41 * c37 * c33) / c19;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulostiempoDeRetencionHidraulicoD.setValue(resultadoRedon);
			c44 = resultadoRedon;
		}

		// Carga hidrÃ¡ulica (cm/d)
		if (c39 != null && c19 != null) {

			Double resultado = c19 / c39 * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticridisecargaHidraulicaCmd.setValue(resultadoRedon);
			c45 = resultadoRedon;
		}

		// SST efluente (mg/L)
		if (c27 != null && c45 != null) {

			Double resultado = c27 * (0.1058 + (0.0011 * c45));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosstEfluenteMgl2.setValue(resultadoRedon);
			c46 = resultadoRedon;
		}

		// RemociÃ³n SST (%)
		if (c27 != null && c46 != null) {

			Double resultado = ((c27 - c46) / c27) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosremocionSstPorcen.setValue(resultadoRedon);

		}

		// Constante corregida para temperatura (Coliformes) (d-1)
		if (c34 != null) {

			Double resultado = 2.6 * Math.pow(1.19, c34 - 20);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve.setValue(resultadoRedon);
			c48 = resultadoRedon;
		}

		// No. Coliformes fecales / 100 ml efluente
		if (c28 != null && c44 != null && c48 != null && numeroUnidades != null) {

			Double resultado = c28 / Math.pow((1 + (c44 * c48)), numeroUnidades);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosnoColiformesFecales100MlEfluente2.setValue(resultadoRedon);
			c49 = resultadoRedon;
		}

		// RemociÃ³n Coliformes fecales (%)
		if (c28 != null && c44 != null && c48 != null && numeroUnidades != null) {

			Double resultado = ((c28 - c49) / c28) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosremocionColiformesFecalesPorcen.setValue(resultadoRedon);

		}

		// NitrÃ³geno amoniacal efluente (mg/L)
		if (c24 != null && c44 != null && c38 != null) {

			Double resultado = c24 * Math.exp(-c38 * c44);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosnitrogenoAmoniacalEfluenteMgl.setValue(resultadoRedon);
			c51 = resultadoRedon;
		}

		// RemociÃ³n N (%)
		if (c24 != null && c51 != null) {

			Double resultado = ((c24 - c51) / c24) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;

		}
		// Porcentaje ocupado por las raÃ­ces en el lecho
		if (c31 != null && c37 != null && c38 != null) {

			Double resultado = c31 / c37;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho.setValue(resultadoRedon);

		}
		// Constante para 20Â°C (N) (d-1)
		if (c31 != null) {

			Double resultado = 0.01854 + 0.3922 * Math.pow(0.83, 2.6077);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c55 = resultadoRedon;
		}
		// Constante corregida para temperatura (N) (d-1)

		if (c55 != null && c34 != null) {

			Double resultado = c55 * Math.pow(1.048, c34 - 20);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosconstanteCorregidaParaTemperaturaND1.setValue(resultadoRedon);
			c56 = resultadoRedon;
		}
		// constante NitrÃ³geno amoniacal efluente (mg/L)--- C$24-($C$24*$C$25/100)

		if (c24 != null && c25 != null) {

			Double resultado = c24 - (c24 * c25 / 100);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c26 = resultadoRedon;

		}

		// Ã�rea superficial (m2) interna
		if (c24 != null && c19 != null && c56 != null && c37 != null && c26 != null) {

			Double resultado = (c19 * Math.log(c24 / c26)) / (c56 * c37 * c33);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c57 = resultadoRedon;

		}
		// interna Tiempo de retenciÃ³n hidrÃ¡ulico (d)
		if (c19 != null && c33 != null && c37 != null && c57 != null) {

			Double resultado = (c57 * c37 * c33) / c19;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c58 = resultadoRedon;

		}
		// interna carga organica cmd
		if (c24 != null && c19 != null && c57 != null) {

			Double resultado = c19 / c57 * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c59 = resultadoRedon;

		}
		// interna SST efluente (mg/L)
		if (c27 != null && c59 != null) {

			Double resultado = c27 * (0.1058 + (0.0011 * c59));
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c60 = resultadoRedon;
		}
		// interna RemociÃ³n SST (%)
		if (c27 != null && c60 != null) {

			Double resultado = ((c27 - c60) / c27) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;

		}
		// interna de Constante corregida para temperatura (Coliformes) (d-1)
		if (c27 != null) {

			Double resultado = 2.6 * Math.pow(1.19, c34 - 20);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c62 = resultadoRedon;
		}

		// interna No. Coliformes fecales / 100 ml efluente

		if (c28 != null && c62 != null && c58 != null) {

			Double resultado = c28 / Math.pow((1 + (c58 * c62)), numeroUnidades);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			c63 = resultadoRedon;

		}

		// RemociÃ³n Coliformes fecales (%)
		if (c28 != null && c63 != null) {

			Double resultado = ((c28 - c63) / c28) * 100;
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;

		}

		if (c21 != null && c56 != null && c58 != null) {

			Double resultado = c21 * Math.exp(-c56 * c58);
			Double resultadoRedon = Math.round(resultado * 100.0) / 100.0;
			txtHuarticulosdboEfluenteGm3.setValue(resultadoRedon);

		}

	}

	/**************** actualizacion 09-10-2024: metodos de ocultar tab ***/
	public String action_calcular_tarifas(ActionEvent evt) {
		selectedAlternativaSta = (AlternativaStaDTO) (evt.getComponent().getAttributes().get("selectedAlternativaSta"));
		try {

			Long id = selectedAlternativaSta.getAlternativaStaId();
			Object[] condicion = { "alternativaStaId", true, id, "=" };
			List<AlternativaSta> lista = (id != null)
					? businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				 
				  entity = lista.get(0);
				  txtAlternativaStaIdTarifas.setValue(selectedAlternativaSta.getAlternativaStaId());
				  txtAlternativaStaIdTarifas.setDisabled(false);
				 
					txtPrimarioOsecunTarifas.setDisabled(false);
					txtPrimarioOsecunTarifas.setValue(null);
					
					txtTipoTecnologiaTarifas.setDisabled(false);
					txtTipoTecnologia2Tarifas.setValue(null);
						
						
					txtTipoTecnologiaTarifas.setDisabled(false);
					txtTipoTecnologia2Tarifas.setValue(null);
					
				 
				setShowDialog(true);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

		return "";

	}

	public SelectOneMenu getTxtPrimarioOsecunTarifas() {
		return txtPrimarioOsecunTarifas;
	}

	public void setTxtPrimarioOsecunTarifas(SelectOneMenu txtPrimarioOsecunTarifas) {
		this.txtPrimarioOsecunTarifas = txtPrimarioOsecunTarifas;
	}

	public SelectOneMenu getTxtTipoTecnologiaTarifas() {
		return txtTipoTecnologiaTarifas;
	}

	public void setTxtTipoTecnologiaTarifas(SelectOneMenu txtTipoTecnologiaTarifas) {
		this.txtTipoTecnologiaTarifas = txtTipoTecnologiaTarifas;
	}

	public SelectOneMenu getTxtTipoTecnologia2Tarifas() {
		return txtTipoTecnologia2Tarifas;
	}

	public void setTxtTipoTecnologia2Tarifas(SelectOneMenu txtTipoTecnologia2Tarifas) {
		this.txtTipoTecnologia2Tarifas = txtTipoTecnologia2Tarifas;
	}
	
	
	public InputText getTxtAlternativaStaIdTarifas() {
		return txtAlternativaStaIdTarifas;
	}

	public void setTxtAlternativaStaIdTarifas(InputText txtAlternativaStaIdTarifas) {
		this.txtAlternativaStaIdTarifas = txtAlternativaStaIdTarifas;
	}

	public void primario_secun_tarifas() {

		String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecunTarifas);

		if (priamrioSecun.equals("Primaria")) {
			txtTipoTecnologiaTarifas.setDisabled(false);

			txtTipoTecnologia2Tarifas.setValue(null);
			txtTipoTecnologia2Tarifas.setDisabled(true);

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		} else {

			txtTipoTecnologiaTarifas.setDisabled(false);

			txtTipoTecnologia2Tarifas.setDisabled(false);

		}

		ocultarTecnologiasTarifas();

	}

	public void tipotecnologia2Tarifas() {

		String tipo_Tecnologia2 = FacesUtils.checkString(txtTipoTecnologia2Tarifas);
		String priamrioSecun = FacesUtils.checkString(txtPrimarioOsecunTarifas);

		if (priamrioSecun.equals("Primaria")) {

			// desbloqueo falcultativa

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		}

		if (tipo_Tecnologia2.equals("facultiva_Bafles") || tipo_Tecnologia2.equals("facultiva")) {

			// desbloqueo falcultativa

			disable_facultiva = "false";
			disable_filtroAnaero = "true";
			disable_humedal = "true";
			activeTapIndex = 0;

		}

		if (tipo_Tecnologia2.equals("humedal")) {

			// desbloqueo humedal

			disable_facultiva = "true";
			disable_filtroAnaero = "true";
			disable_humedal = "false";

			activeTapIndex = 0;

		}
		if (tipo_Tecnologia2.equals("filtro_anaero")) {

			// desbloqueo filtro_anaero

			disable_facultiva = "true";
			disable_filtroAnaero = "false";
			disable_humedal = "true";

			activeTapIndex = 0;

		}

	}
	 private double multiplicador;
	 private double salario_mensual_admin;
	 private double personal_admin_calif_administrador;
	 private double personal_vigilancia;
	 private double personal_admin_no_calif_secretaria;
	 private double insumos_aseo_instalaciones_administrativas;
	 private double costos_de_hacer_recibos;
	 private double costos_de_analisis_de_laboratorio;
	 private double m3_de_agua;
	 private double kw_hora;
	 private double caudal_medio_diario;
	 private double numero_de_subscriptores;
	public double getSalario_mensual_admin() {
		return salario_mensual_admin;
	}

	public void setSalario_mensual_admin(double salario_mensual_admin) {
		this.salario_mensual_admin = salario_mensual_admin;
	}

	public double getPersonal_admin_calif_administrador() {
		return personal_admin_calif_administrador;
	}

	public void setPersonal_admin_calif_administrador(double personal_admin_calif_administrador) {
		this.personal_admin_calif_administrador = personal_admin_calif_administrador;
	}

	public double getPersonal_vigilancia() {
		return personal_vigilancia;
	}

	public void setPersonal_vigilancia(double personal_vigilancia) {
		this.personal_vigilancia = personal_vigilancia;
	}

	public double getPersonal_admin_no_calif_secretaria() {
		return personal_admin_no_calif_secretaria;
	}

	public void setPersonal_admin_no_calif_secretaria(double personal_admin_no_calif_secretaria) {
		this.personal_admin_no_calif_secretaria = personal_admin_no_calif_secretaria;
	}

	public double getInsumos_aseo_instalaciones_administrativas() {
		return insumos_aseo_instalaciones_administrativas;
	}

	public void setInsumos_aseo_instalaciones_administrativas(double insumos_aseo_instalaciones_administrativas) {
		this.insumos_aseo_instalaciones_administrativas = insumos_aseo_instalaciones_administrativas;
	}

	public double getCostos_de_hacer_recibos() {
		return costos_de_hacer_recibos;
	}

	public void setCostos_de_hacer_recibos(double costos_de_hacer_recibos) {
		this.costos_de_hacer_recibos = costos_de_hacer_recibos;
	}

	public double getCostos_de_analisis_de_laboratorio() {
		return costos_de_analisis_de_laboratorio;
	}

	public void setCostos_de_analisis_de_laboratorio(double costos_de_analisis_de_laboratorio) {
		this.costos_de_analisis_de_laboratorio = costos_de_analisis_de_laboratorio;
	}

	public double getM3_de_agua() {
		return m3_de_agua;
	}

	public void setM3_de_agua(double m3_de_agua) {
		this.m3_de_agua = m3_de_agua;
	}

	public double getKw_hora() {
		return kw_hora;
	}

	public void setKw_hora(double kw_hora) {
		this.kw_hora = kw_hora;
	}

	public double getCaudal_medio_diario() {
		return caudal_medio_diario;
	}

	public void setCaudal_medio_diario(double caudal_medio_diario) {
		this.caudal_medio_diario = caudal_medio_diario;
	}

	public double getNumero_de_subscriptores() {
		return numero_de_subscriptores;
	}

	public void setNumero_de_subscriptores(double numero_de_subscriptores) {
		this.numero_de_subscriptores = numero_de_subscriptores;
	}

		// metodo para ocultar al usuario formularios
		public void ocultarTecnologiasTarifas() {
			try {
				String tecnologia1 = FacesUtils.checkString(txtTipoTecnologiaTarifas);
				String tecnologia2 = FacesUtils.checkString(txtTipoTecnologia2Tarifas);

				String primarioOsecundaria = FacesUtils.checkString(txtPrimarioOsecunTarifas);

				cargarTarifas(tecnologia1);
				if (tecnologia1 != null && tecnologia1.equals("laguna_altat")) {
					personal_admin_calif_administrador =  6400000.0;
					personal_vigilancia = 1920000;
					personal_admin_no_calif_secretaria = 3200000;
					insumos_aseo_instalaciones_administrativas = 1000000;
					costos_de_hacer_recibos = 50;
					costos_de_analisis_de_laboratorio = 3500000;
					m3_de_agua = 2300;
					kw_hora = 8773;
					caudal_medio_diario = 025;
					numero_de_subscriptores = 1500;
					
					multiplicador = 12;
					ocultarLaguna = "true";
					ocultarUasb = "false";
					ocultarSediprimario = "false";
					ocultarTanqueSeptico = "false";
					
					

					Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
							"laguna_altat" };
					List<TecnologiaTratamientoAgua> lista = null;

					lista = (alternativaStaIdFinal != null)
							? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAgua(condicion, null, null)
							: null;

					if (lista != null && lista.size() > 0) {
						TecnologiaTratamientoAgua entityT = lista.get(0);
						Long idRegistro = entityT.getTecnologiaTratamientoAguaId();
						// buscamos y pasamos valores a las variables de entrada de cada tecnologia
						 
						dataDetalle = null;
						dataDetalle = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalleByFiltro(idRegistro);

					}

				}
				if (tecnologia1 != null && tecnologia1.equals("uasb_circular")) {
					personal_admin_calif_administrador =  6400000.0;
					personal_vigilancia = 1920000;
					personal_admin_no_calif_secretaria = 3200000;
					insumos_aseo_instalaciones_administrativas = 1000000;
					costos_de_hacer_recibos = 50;
					costos_de_analisis_de_laboratorio = 3500000;
					m3_de_agua = 2300;
					kw_hora = 8773;
					caudal_medio_diario = 025;
					numero_de_subscriptores = 1500;
					
					multiplicador = 12;
					ocultarLaguna = "false";
					ocultarUasb = "true";
					ocultarSediprimario = "false";
					ocultarTanqueSeptico = "false";

					Object[] condicion = { "alternativaStaId", true, alternativaStaIdFinal, "=", "tipoTecnologia", true,
							"uasb_circular" };
					List<TecnologiaTratamientoAguaUasbcircu> lista = null;

					lista = (alternativaStaIdFinal != null)
							? businessDelegator2View.findByCriteriaInTecnologiaTratamientoAguaUasbcircu(condicion, null,
									null)
							: null;

					if (lista != null && lista.size() > 0) {
						TecnologiaTratamientoAguaUasbcircu entityT = lista.get(0);
					 
 

					}

				}

				if (tecnologia1 != null && tecnologia1.equals("sedimentador_pri")) {
					personal_admin_calif_administrador =  6400000.0;
					personal_vigilancia = 1920000;
					personal_admin_no_calif_secretaria = 3200000;
					insumos_aseo_instalaciones_administrativas = 1000000;
					costos_de_hacer_recibos = 50;
					costos_de_analisis_de_laboratorio = 3500000;
					m3_de_agua = 2300;
					kw_hora = 8773;
					caudal_medio_diario = 025;
					numero_de_subscriptores = 1500;
					
					multiplicador = 12;
					ocultarLaguna = "false";
					ocultarUasb = "false";
					ocultarSediprimario = "true";
					ocultarTanqueSeptico = "false";

				}

				if (tecnologia1 != null && tecnologia1.equals("tanque_sep")) {
					personal_admin_calif_administrador =  6400000.0;
					personal_vigilancia = 1920000;
					personal_admin_no_calif_secretaria = 3200000;
					insumos_aseo_instalaciones_administrativas = 1000000;
					costos_de_hacer_recibos = 50;
					costos_de_analisis_de_laboratorio = 3500000;
					m3_de_agua = 2300;
					kw_hora = 8773;
					caudal_medio_diario = 025;
					numero_de_subscriptores = 1500;
					
					multiplicador = 15;
					ocultarLaguna = "false";
					ocultarUasb = "false";
					ocultarSediprimario = "false";
					ocultarTanqueSeptico = "true";

				}

				 

				if(tecnologia1 != null){
					loadFields(tecnologia1);
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		
		
		// metodo para ocultar al usuario formularios
	public void ocultarTecnologiasSecundariasTarifas() {
					try {
						String tecnologia1 = FacesUtils.checkString(txtTipoTecnologiaTarifas);
						String tecnologia2 = FacesUtils.checkString(txtTipoTecnologia2Tarifas);

						String primarioOsecundaria = FacesUtils.checkString(txtPrimarioOsecunTarifas);

						if (tecnologia2 != null && tecnologia2.equals("facultiva_Bafles")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="true";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";
 
						}
						if (tecnologia2 != null && tecnologia2.equals("facultiva")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="true";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";
 
						}

						if (tecnologia2 != null && tecnologia2.equals("humedal")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="true";
						}

						if (tecnologia2 != null && tecnologia2.equals("filtro_anaero")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="true";
							 ocultarHumedal="false";

						}

						if (tecnologia2 != null && tecnologia2.equals("Biodigestor")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="true";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";

						}
						 
						
						if (tecnologia2 != null && tecnologia2.equals("Colectores_Secun")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="true";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";
						}
						if (tecnologia2 != null && tecnologia2.equals("Fpercolador")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="true";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";
						}
						if (tecnologia2 != null && tecnologia2.equals("sedi_secundario")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="true";
							 ocultarlodosactivados="false";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";

						}
						if (tecnologia2 != null && tecnologia2.equals("lodos_lactivados")) {
							personal_admin_calif_administrador =  6400000.0;
							personal_vigilancia = 1920000;
							personal_admin_no_calif_secretaria = 3200000;
							insumos_aseo_instalaciones_administrativas = 1000000;
							costos_de_hacer_recibos = 50;
							costos_de_analisis_de_laboratorio = 3500000;
							m3_de_agua = 2300;
							kw_hora = 8773;
							caudal_medio_diario = 025;
							numero_de_subscriptores = 1500;
							
							multiplicador = 12;
							ocultarSediprimario ="false";
							 ocultarBiodigestor="false";
							 ocultarColectores="false";
							 ocultarFpercolador="false";
							 ocultarsediSecundario="false";
							 ocultarlodosactivados="true";
							 ocultarfacultativabafles="false";
							 ocultarFanaerobio="false";
							 ocultarHumedal="false";

						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
	public void loadFields(String technology) {
		if (technology != null && !technology.isEmpty()) {
			fields = getFields(technology);
			System.out.println(fields);
			for (String field : fields) {
				fieldValues.put(field, "");

				if (field.equals("Personal admin. calif. administrador")) {
					double salario = 4000000.0;
					salarioValues.put(field, salario);
					prestacionesValues.put(field, salario * 0.6);
					totalMensualValues.put(field, salarioValues.get(field) + prestacionesValues.get(field));

				} else if (field.equals("Personal de vigilancia")) {
					double salario = 1200000.0;
					salarioValues.put(field, salario);
					prestacionesValues.put(field, salario * 0.6);
					totalMensualValues.put(field, salarioValues.get(field) + prestacionesValues.get(field));
				} else if (field.equals("Personal admin. no calif. secretaria")) {
					double salario = 2000000.0;
					salarioValues.put(field, salario);
					prestacionesValues.put(field, salario * 0.6);
					totalMensualValues.put(field, salarioValues.get(field) + prestacionesValues.get(field));
				}
				else if (field.equals("Insumos aseo instalaciones administrativas")) {
					fieldValues.put(field, "100000");
				}
				else if (field.equals("Costos de hacer recibos")) {
					fieldValues.put(field, "50");
				}
				else if (field.equals("Costos de hacer recibos")) {
					fieldValues.put(field, "3500000");
				}
				else if (field.equals("Costos de análisis de laboratorio")) {
					fieldValues.put(field, "200000");
				} else {
					salarioValues.put(field, 0.0);
					prestacionesValues.put(field, 0.0);
					totalMensualValues.put(field, 0.0);
				}

			}
		} else {
			fields = null;
			fieldValues.clear();
		}
	}
	public static List<String> getFields(String technology) {
		Map<String, List<String>> technologyFields = new HashMap<String, List<String>>();

		technologyFields.put("tanque_sep", Arrays.asList(
				"Personal admin. calif. administrador",
				"Personal de vigilancia",
				"Personal admin. no calif. secretaria",
				"Insumos aseo instalaciones administrativas",
				"Costos de hacer recibos",
				"Costos de análisis de laboratorio"
		));

		technologyFields.put("laguna_altat", Arrays.asList(
				"Costos de personal",
				"Factor prestacional",
				"Personal técnico",
				"Costo de equipos",
				"Mantenimiento"
		));

		technologyFields.put("uasb_circular", Arrays.asList(
				"Personal admin. calif. administrador",
				"Personal de vigilancia",
				"Personal admin. no calif. secretaria",
				"Insumos aseo instalaciones administrativas",
				"Costos de hacer recibos",
				"Costos de análisis de laboratorio",
				"$/m3 de agua",
				"$/Kw-hora"
		));

		technologyFields.put("sedimentador_pri", Arrays.asList(
				"Costos de personal",
				"Equipo de bombeo",
				"Costo de químicos",
				"Mantenimiento"
		));

		technologyFields.put("Biodigestor", Arrays.asList(
				"Costos de personal",
				"Costo de digestión",
				"Monitoreo de calidad",
				"Mantenimiento"
		));
		List<String> defaultList = new ArrayList<String>();
		return technologyFields.containsKey(technology) ? technologyFields.get(technology) : defaultList;
	}

	public Map<String, String> getFieldValues() {
		return fieldValues;
	}

	public List<String> getFields() {
		return fields;
	}

	public Map<String, Double> getSalarioValues() {
		return salarioValues;
	}

	public Map<String, Double> getPrestacionesValues() {
		return prestacionesValues;
	}

	public Map<String, Double> getTotalMensualValues() {
		return totalMensualValues;
	}
	
	/** fecha 17-10-204: Cargue de datos en tablas de recursos
	 * @throws Exception **/
	
	public void cargarTarifas(String tecnologia ) throws Exception {
		if(tecnologia!=null) {
			  
			if (tecnologia.equals("laguna_altat")) {
				cargarTarifasLagunaAlta();
			}
			if (tecnologia.equals("uasb_circular")) {
			//	cargarTarifasUasb();	
						}
			if (tecnologia.equals("sedimentador_pri")) {
			//	cargarTarifasSedi();
			}
			if (tecnologia.equals("tanque_sep")) {
			//	cargarTarifas_tanque_septico();
			}
		}
		
		
	}
	
	public void cargarTarifasLagunaAlta() throws Exception {
		// Dato proveniente de base de datos
		 
		Long companiaId = new Long(getCompaniaIdSession());
		 
		if (dataDetTarifasPrimaria != null && dataDetTarifasPrimaria.size() > 0) {
			for (TecnologiaTratamientoAguaDetalleDTO data : dataDetTarifasPrimaria) {
				dataDetTarifasPrimaria.remove(data);

			}
			dataDetTarifasPrimaria = null;
		} else {
			listaRecursosTtagua = null;
			listaRecursosTtagua = businessDelegator2View.pr_lista_recursos(companiaId, "laguna_alta");
			if (listaRecursosTtagua != null && listaRecursosTtagua.size() > 0) {
				for (ListaRecursosTtaguaDTO data : listaRecursosTtagua) {

					if (dataDetTarifasPrimaria == null || dataDetTarifasPrimaria.size() == 0) {
						dataDetTarifasPrimaria = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();
					}

					TecnologiaTratamientoAguaDetalleDTO dto = new TecnologiaTratamientoAguaDetalleDTO();
					if(data.getTipoRecurso().equals("COSTOS ADMINISTRATIVOS") || 
							data.getTipoRecurso().equals("COSTO MEDIO DE INVERSION")) {
						
					dto.setTipoRecurso(data.getTipoRecurso());
					if (data.getTipoRecurso() != null) {
						if (data.getTipoRecurso().equals("COSTOS ADMINISTRATIVOS")) {
							dto.setColorTipoCosto("#eccdf4");
						}
						if (data.getTipoRecurso().equals("COSTO MEDIO DE INVERSION")) {
							dto.setColorTipoCosto("#cdf4de");
						}
					}

					dto.setDescUnidadMedida(data.getDescUnidadMedida());
					dto.setCodigoRecurso(data.getCodigo());
					dto.setRecursosTtaguaId_RecursosTtagua(data.getRecursosTtaguaId());
					dto.setNombreRecurso(data.getNombre());
					dto.setObservacion("");
					dto.setClasificacion(data.getClasificacion());

					Double cantidad = 0.0;
					Double valorUnitario = 0.0;
					if (data.getValorunilaguna() != null) {
						valorUnitario = data.getValorunilaguna().doubleValue();
					}
					dto.setValorUnitario(valorUnitario);
					if(cantidad>0) {
						dto.setValorTotal(cantidad*valorUnitario);
					}else {
						dto.setValorTotal(valorUnitario);
					}
					dataDetTarifasPrimaria.add(dto);
					}
					
				}
				
				Double subTotalCostosAdministrativos = 0.0;
				Double subTotalCostosInversion = 0.0;
				Double subTotalCostosReposicion = 0.0;
				Double subTotalCostosTasasAmbiental = 0.0;
				 
				
				if (dataDetTarifasPrimaria != null && dataDetTarifasPrimaria.size() > 0) {
					for (TecnologiaTratamientoAguaDetalleDTO dataDet : dataDetTarifasPrimaria) {
						if (dataDet.getTipoRecurso().equals("COSTOS ADMINISTRATIVOS")) {
							subTotalCostosAdministrativos += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("COSTO MEDIO DE INVERSION")) {
							subTotalCostosInversion += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("COSTOS REPOSICION")) {
							subTotalCostosReposicion += dataDet.getValorTotal();
						}
						if (dataDet.getTipoRecurso().equals("COSTO TASA AMBIENTAL")) {
							subTotalCostosTasasAmbiental += dataDet.getValorTotal();
						}
					}
					
				
				}
				txtSubTotalCostosAdministrativos.setValue(subTotalCostosAdministrativos);
				txtSubTotalCostosInversion.setValue(subTotalCostosInversion);
				txtSubTotalCostosReposicion.setValue(subTotalCostosReposicion);
				txtSubTotalCostosTasasAmbiental.setValue(subTotalCostosTasasAmbiental);
				txtTotalCostosTarifa.setValue(subTotalCostosAdministrativos+subTotalCostosInversion+subTotalCostosReposicion+subTotalCostosTasasAmbiental);
				txtSubTotalCostosAdministrativos.setReadonly(true);
				txtSubTotalCostosInversion.setReadonly(true);
				txtSubTotalCostosReposicion.setReadonly(true);
				txtSubTotalCostosTasasAmbiental.setReadonly(true);
				txtTotalCostosTarifa.setReadonly(true);
				
			}
		}

	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetTarifasSecundaria() {
		return dataDetTarifasSecundaria;
	}

	public void setDataDetTarifasSecundaria(List<TecnologiaTratamientoAguaDetalleDTO> dataDetTarifasSecundaria) {
		this.dataDetTarifasSecundaria = dataDetTarifasSecundaria;
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataDetTarifasPrimaria() {
		return dataDetTarifasPrimaria;
	}

	public void setDataDetTarifasPrimaria(List<TecnologiaTratamientoAguaDetalleDTO> dataDetTarifasPrimaria) {
		this.dataDetTarifasPrimaria = dataDetTarifasPrimaria;
	}

	public InputNumber getTxtSubTotalCostosAdministrativos() {
		return txtSubTotalCostosAdministrativos;
	}

	public void setTxtSubTotalCostosAdministrativos(InputNumber txtSubTotalCostosAdministrativos) {
		this.txtSubTotalCostosAdministrativos = txtSubTotalCostosAdministrativos;
	}

	public InputNumber getTxtSubTotalCostosInversion() {
		return txtSubTotalCostosInversion;
	}

	public void setTxtSubTotalCostosInversion(InputNumber txtSubTotalCostosInversion) {
		this.txtSubTotalCostosInversion = txtSubTotalCostosInversion;
	}

	public InputNumber getTxtSubTotalCostosReposicion() {
		return txtSubTotalCostosReposicion;
	}

	public void setTxtSubTotalCostosReposicion(InputNumber txtSubTotalCostosReposicion) {
		this.txtSubTotalCostosReposicion = txtSubTotalCostosReposicion;
	}

	public InputNumber getTxtSubTotalCostosTasasAmbiental() {
		return txtSubTotalCostosTasasAmbiental;
	}

	public void setTxtSubTotalCostosTasasAmbiental(InputNumber txtSubTotalCostosTasasAmbiental) {
		this.txtSubTotalCostosTasasAmbiental = txtSubTotalCostosTasasAmbiental;
	}

	public InputNumber getTxtTotalCostosTarifa() {
		return txtTotalCostosTarifa;
	}

	public void setTxtTotalCostosTarifa(InputNumber txtTotalCostosTarifa) {
		this.txtTotalCostosTarifa = txtTotalCostosTarifa;
	}
	
   

    private double dbo;
    private double sst;
   
    private double resultado;

    // Getters y Setters
    public double getDbo() {
        return dbo;
    }

    public void setDbo(double dbo) {
        this.dbo = dbo;
    }

    public double getSst() {
        return sst;
    }

    public void setSst(double sst) {
        this.sst = sst;
    }

    public double getResultado() {
        return resultado;
    }

    public void setResultado(double resultado) {
        this.resultado = resultado;
    }

    // Método para calcular las tarifas usando dbo, sst y multiplicador
    public void calcularTarifas() {
            double suma = personal_admin_calif_administrador  +
            		personal_vigilancia  +
                          personal_admin_no_calif_secretaria  +
                          insumos_aseo_instalaciones_administrativas  +
                         costos_de_hacer_recibos  +
                          costos_de_analisis_de_laboratorio  +
                          m3_de_agua  +
                          kw_hora  +
                          caudal_medio_diario  +
                          numero_de_subscriptores + 
                          dbo +
                          sst ;

            resultado = suma * multiplicador;

            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Resultado del cálculo", "El resultado es: " + resultado));
        }
    }
