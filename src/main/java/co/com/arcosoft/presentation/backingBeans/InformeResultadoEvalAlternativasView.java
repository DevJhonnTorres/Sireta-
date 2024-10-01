package co.com.arcosoft.presentation.backingBeans;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;
import javax.servlet.ServletContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.event.ItemSelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.chart.BarChartModel;
import org.primefaces.model.chart.BarChartSeries;
import org.primefaces.model.chart.BubbleChartModel;
import org.primefaces.model.chart.CartesianChartModel;
import org.primefaces.model.chart.ChartSeries;
import org.primefaces.model.chart.DonutChartModel;
import org.primefaces.model.chart.HorizontalBarChartModel;
import org.primefaces.model.chart.LineChartModel;
import org.primefaces.model.chart.PieChartModel;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.axes.cartesian.CartesianScales;
import org.primefaces.model.charts.axes.cartesian.linear.CartesianLinearAxes;
import org.primefaces.model.charts.axes.cartesian.linear.CartesianLinearTicks;

import org.primefaces.model.charts.bar.BarChartOptions;
import org.primefaces.model.charts.optionconfig.legend.Legend;
import org.primefaces.model.charts.optionconfig.legend.LegendLabel;
import org.primefaces.model.charts.optionconfig.title.Title;
import org.primefaces.model.charts.polar.PolarAreaChartModel;
import org.primefaces.model.charts.radar.RadarChartModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import co.com.arcosoft.modelo.AlternativaSta;
import co.com.arcosoft.modelo.Compania;
import co.com.arcosoft.modelo.Proyecto;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.Usuarios;
import co.com.arcosoft.modelo.informes.dto.AnalisisJeraCostoBeneficioDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTecnologiaPorAlternativaTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.FacesUtils;

import org.primefaces.model.chart.Axis;
import org.primefaces.model.chart.AxisType;
import org.primefaces.model.chart.CategoryAxis;

@ManagedBean
@ViewScoped
public class InformeResultadoEvalAlternativasView implements Serializable {
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private static final Logger log = LoggerFactory.getLogger(InformeResultadoEvalAlternativasView.class);

	private boolean showDialog;

	private Calendar txtFechaInicial;
	private Calendar txtFechaFinal;

	private List<AnalisisJeraCostoBeneficioDTO> data;

	private SelectOneMenu txtCompania;
	SelectItem[] selectCompania;

	private StreamedContent file = null;
	private String disableButton = "true";

	private String visible = "hidden";

	private SelectOneMenu txtProyectoId;
	SelectItem[] selectItemProyecto;
	private List<Proyecto> proyecto;

	private InputText txtTotalAlternativas;
	private InputText txtTasaProyeccion1;
	private InputText txtTasaProyeccion2;
	private InputText txtTasaProyeccion3;

	private SelectOneMenu txtAlternativaSta;
	SelectItem[] selectItemAlternativaSta;
	private List<AlternativaSta> alternativaSta;

	private PieChartModel pieModel1;
	private PieChartModel pieModel;
	private BarChartModel barModel;
	private BarChartModel barModelBeneficios;
	private BarChartModel barModelCostos;
	private PolarAreaChartModel polarAreaModel;

	private LineChartModel lineModel;

	private LineChartModel cartesianLinerModel;

	private BarChartModel barModel2;

	private HorizontalBarChartModel hbarModel;

	private BarChartModel stackedBarModel;

	private BarChartModel stackedGroupBarModel;

	private RadarChartModel radarModel;

	private RadarChartModel radarModel2;

	private BubbleChartModel bubbleModel;

	private BarChartModel mixedModel;

	private DonutChartModel donutModel;
	private CartesianChartModel combinedModel;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	private Long companiaC;

	public InformeResultadoEvalAlternativasView() {
		super();
	}

	public String action_informe1() {
		setShowDialog(true);
		return "";
	}

	public StreamedContent getFile() {

		return file;
	}

	public void setFile(StreamedContent file) {

		if (file != null) {
			this.file = file;
		}
	}

	public void itemSelect(ItemSelectEvent event) {

		setShowDialog(true);

		FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Item selected",
				"Item Index: " + event.getItemIndex() + ", Series Index:" + event.getSeriesIndex());

		FacesContext.getCurrentInstance().addMessage(null, msg);
	}

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}

	public List<AnalisisJeraCostoBeneficioDTO> getData() {
		return data;
	}

	public void setData(List<AnalisisJeraCostoBeneficioDTO> data) {
		this.data = data;
	}

	public Calendar getTxtFechaInicial() {
		return txtFechaInicial;
	}

	public void setTxtFechaInicial(Calendar txtFechaInicial) {
		this.txtFechaInicial = txtFechaInicial;
	}

	public Calendar getTxtFechaFinal() {
		return txtFechaFinal;
	}

	public void setTxtFechaFinal(Calendar txtFechaFinal) {
		this.txtFechaFinal = txtFechaFinal;
	}

	public String getDisableButton() {
		return disableButton;
	}

	public void setDisableButton(String disableButton) {
		this.disableButton = disableButton;
	}

	public String getVisible() {
		return visible;
	}

	public void setVisible(String visible) {
		this.visible = visible;
	}

	public SelectOneMenu getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(SelectOneMenu txtCompania) {
		this.txtCompania = txtCompania;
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

	public SelectItem[] getSelectCompania() throws Exception {
		if (selectCompania == null || selectCompania.length == 0) {

			companiaC = Long.parseLong(getCompaniaIdSession());

			try {
				Object[] condicion = { "estado", true, "A", "=", "compania", true, companiaC, "=" };
				List<Compania> lista = businessDelegatorView.findByCriteriaInCompania(condicion, null, null);
				selectCompania = new SelectItem[lista.size()];

				int i = 0;
				for (Compania compania : lista) {
					selectCompania[i] = new SelectItem(compania.getCompaniaId(), compania.getNombre());
					i++;
				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectCompania;
	}

	public void setSelectCompania(SelectItem[] selectCompania) {
		this.selectCompania = selectCompania;
	}

	public void pr_consulta_priorizacion_alternativa_resumen() throws NumberFormatException, Exception {

		data = null;

		companiaC = Long.parseLong(getCompaniaIdSession());
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_consulta_priorizacion_alternativa_resumen(companiaC, proyectoId);
				if (data == null) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						numAlternativas += 1L;
					}
				}
				txtTotalAlternativas.setValue(numAlternativas);

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}

		}

	}

	public void pr_cuadro_resumen_eval_alternativas() throws NumberFormatException, Exception {

		data = null;

		companiaC = Long.parseLong(getCompaniaIdSession());
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_cuadro_resumen_eval_alternativas(companiaC, proyectoId);
				if (data == null) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						numAlternativas += 1L;
					}
					getbarModelCostos();
					getbarModelBeneficios();
				}
				txtTotalAlternativas.setValue(numAlternativas);

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}

		}

	}

	public void pr_consulta_priorizacion_alternativa_detallado() throws NumberFormatException, Exception {

		data = null;

		companiaC = Long.parseLong(getCompaniaIdSession());
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_consulta_priorizacion_alternativa_detallado(companiaC, proyectoId);
				if (data == null) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						numAlternativas += 1L;
					}
				}
				txtTotalAlternativas.setValue(numAlternativas);

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}

		}

	}

	public void pr_analisis_sensibilidad_costos() throws NumberFormatException, Exception {

		data = null;

		companiaC = Long.parseLong(getCompaniaIdSession());
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			Long alternativaId = FacesUtils.checkLong(txtAlternativaSta);
			Double tasaProy1 = FacesUtils.checkDouble(txtTasaProyeccion1);
			Double tasaProy2 = FacesUtils.checkDouble(txtTasaProyeccion2);
			Double tasaProy3 = FacesUtils.checkDouble(txtTasaProyeccion3);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_analisis_sensibilidad_costos(companiaC, proyectoId, alternativaId,
						tasaProy1, tasaProy2, tasaProy3);
				if (data == null) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						numAlternativas += 1L;
					}
					getbarModel();
				}
				txtTotalAlternativas.setValue(numAlternativas);

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}

		}

	}

	public SelectItem[] getSelectItemProyecto() {

		if (proyecto == null || proyecto.size() == 0) {
			try {

				companiaC = Long.parseLong(getCompaniaIdSession());

				Object[] condicion = { "estado", true, "A", "=", "compania", true, companiaC, "=" };
				List<Proyecto> lista = businessDelegatorView.findByCriteriaInProyecto(condicion, null, null);
				selectItemProyecto = new SelectItem[lista.size()];

				int i = 0;
				for (Proyecto c : lista) {
					selectItemProyecto[i] = new SelectItem(c.getProyectoId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemProyecto;
	}

	public void setSelectItemProyecto(SelectItem[] selectItemProyecto) {
		this.selectItemProyecto = selectItemProyecto;
	}

	public SelectOneMenu getTxtProyectoId() {
		return txtProyectoId;
	}

	public void setTxtProyectoId(SelectOneMenu txtProyectoId) {
		this.txtProyectoId = txtProyectoId;
	}

	public InputText getTxtTotalAlternativas() {
		return txtTotalAlternativas;
	}

	public void setTxtTotalAlternativas(InputText txtTotalAlternativas) {
		this.txtTotalAlternativas = txtTotalAlternativas;
	}

	public InputText getTxtTasaProyeccion1() {
		return txtTasaProyeccion1;
	}

	public InputText getTxtTasaProyeccion2() {
		return txtTasaProyeccion2;
	}

	public InputText getTxtTasaProyeccion3() {
		return txtTasaProyeccion3;
	}

	public void setTxtTasaProyeccion1(InputText txtTasaProyeccion1) {
		this.txtTasaProyeccion1 = txtTasaProyeccion1;
	}

	public void setTxtTasaProyeccion2(InputText txtTasaProyeccion2) {
		this.txtTasaProyeccion2 = txtTasaProyeccion2;
	}

	public void setTxtTasaProyeccion3(InputText txtTasaProyeccion3) {
		this.txtTasaProyeccion3 = txtTasaProyeccion3;
	}

	public SelectItem[] getSelectItemAlternativaSta() {

		if (alternativaSta == null || alternativaSta.size() == 0) {
			try {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<AlternativaSta> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null);
				}
				selectItemAlternativaSta = new SelectItem[lista.size()];

				int i = 0;
				for (AlternativaSta c : lista) {
					selectItemAlternativaSta[i] = new SelectItem(c.getAlternativaStaId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemAlternativaSta;
	}

	public void setSelectItemAlternativaSta(SelectItem[] selectItemAlternativaSta) {
		this.selectItemAlternativaSta = selectItemAlternativaSta;
	}

	public SelectOneMenu getTxtAlternativaSta() {
		return txtAlternativaSta;
	}

	public void setTxtAlternativaSta(SelectOneMenu txtAlternativaSta) {
		this.txtAlternativaSta = txtAlternativaSta;
	}

	public void exportarAnalisisJerarquico() throws Exception {
		// selectedProyecto = (ProyectoDTO)
		// (evt.getComponent().getAttributes().get("selectedProyecto"));
		companiaC = Long.parseLong(getCompaniaIdSession());

		Long proyectoId = FacesUtils.checkLong(txtProyectoId);
		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<ProyectoAlternativaSta> lista = (proyectoId != null)
				? businessDelegatorView.findByCriteriaInProyectoAlternativaSta(condicion, null, null)
				: null;
		int cantidadAlternativas = 0;
		if (lista != null && lista.size() > 0) {
			cantidadAlternativas = lista.size();
		}

		if (proyectoId != null) {

			try {
				List<AnalisisJeraCostoBeneficioDTO> data = null;

				InputStream stream = null;
				String filename = " ";

				FacesContext context = FacesContext.getCurrentInstance();
				ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
						.getContext();

				filename = servletContext.getRealPath("") + File.separator + "informes" + File.separator
						+ "informeResultadoAnalisisJerarquico.xlsx";

				data = businessDelegatorView.pr_consulta_priorizacion_alternativa_detallado(companiaC, proyectoId);

				try {

					File excelSalida = new File(filename);
					FileInputStream fis = new FileInputStream(excelSalida);
					XSSFWorkbook book = new XSSFWorkbook(fis);
					XSSFSheet sheet = book.getSheetAt(0);

					XSSFRow row = sheet.createRow(1);
					XSSFCell cell = null;

					sheet.setForceFormulaRecalculation(true);
					CellStyle style = book.createCellStyle();
					style.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style.setBorderRight((CellStyle.BORDER_MEDIUM));
					style.setBorderTop((CellStyle.BORDER_MEDIUM));
					style.setBorderBottom((CellStyle.BORDER_MEDIUM));

					CellStyle style1 = book.createCellStyle();
					style1.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style1.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style1.setBorderRight((CellStyle.BORDER_MEDIUM));
					style1.setBorderTop((CellStyle.BORDER_MEDIUM));
					style1.setBorderBottom((CellStyle.BORDER_MEDIUM));

					// Encabezado

					CellStyle style2 = book.createCellStyle();
					style2.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
					style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style2.setAlignment(CellStyle.ALIGN_CENTER);
					style2.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style2.setBorderRight((CellStyle.BORDER_MEDIUM));
					style2.setBorderTop((CellStyle.BORDER_MEDIUM));
					style2.setBorderBottom((CellStyle.BORDER_MEDIUM));

					style2.setAlignment(CellStyle.ALIGN_CENTER);

					Font font = book.createFont();
					font.setColor(IndexedColors.WHITE.getIndex());
					font.setFontHeightInPoints((short) 11);
					font.setBold(true);
					font.setFontName("Calibri");

					style2.setFont(font);

					CellStyle style3 = book.createCellStyle();
					style3.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style3.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style3.setBorderRight((CellStyle.BORDER_MEDIUM));
					style3.setBorderTop((CellStyle.BORDER_MEDIUM));
					style3.setBorderBottom((CellStyle.BORDER_MEDIUM));

					XSSFCellStyle dollarStyle = book.createCellStyle();
					DataFormat df = book.createDataFormat();
					style3.setDataFormat(df.getFormat("#,##0.000"));

					if (data != null) {

						cell = row.createCell(0);
						cell.setCellValue("PROYECTOID");
						cell.setCellStyle(style2);

						cell = row.createCell(1);
						cell.setCellValue("NOMBRE_PROYECTO");
						cell.setCellStyle(style2);

						cell = row.createCell(2);
						cell.setCellValue("ALTERNATIVASTAID");
						cell.setCellStyle(style2);

						cell = row.createCell(3);
						cell.setCellValue("ALTERNATIVA");
						cell.setCellStyle(style2);

						cell = row.createCell(4);
						cell.setCellValue("CRITERIOSELECCIONID");
						cell.setCellStyle(style2);

						cell = row.createCell(5);
						cell.setCellValue("CRITERIO SELECCION");
						cell.setCellStyle(style2);

						cell = row.createCell(6);
						cell.setCellValue("SECUENCIA");
						cell.setCellStyle(style2);

						cell = row.createCell(6);
						cell.setCellValue("VECTOR PROMEDIO ALTERNATIVA");
						cell.setCellStyle(style2);

						cell = row.createCell(7);
						cell.setCellValue("VECTOR PROMEDIO CRITERIO");
						cell.setCellStyle(style2);

						cell = row.createCell(8);
						cell.setCellValue("PRIORIZACION");
						cell.setCellStyle(style2);

						cell = row.createCell(9);
						cell.setCellValue("PRIORIZACION FINAL");
						cell.setCellStyle(style2);

						int pos_i = 2;

						for (AnalisisJeraCostoBeneficioDTO reporteDTO : data) {

							row = sheet.createRow(pos_i);
							cell = row.createCell(0);
							cell.setCellValue(reporteDTO.getProyecto_id().longValue());
							cell.setCellStyle(style);

							cell = row.createCell(1);
							cell.setCellValue(reporteDTO.getNom_proyecto());
							cell.setCellStyle(style);

							cell = row.createCell(2);
							cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
							cell.setCellStyle(style);
							cell = row.createCell(3);
							cell.setCellValue(reporteDTO.getNom_alternativa());
							cell.setCellStyle(style);
							cell = row.createCell(4);
							cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
							cell.setCellStyle(style);
							cell = row.createCell(5);
							cell.setCellValue(reporteDTO.getNom_criterio());
							cell.setCellStyle(style);
							cell = row.createCell(6);
							cell.setCellValue(reporteDTO.getSecuencia().longValue());
							cell.setCellStyle(style);
							cell = row.createCell(7);
							cell.setCellValue(reporteDTO.getVector_promedio_alternativa().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(8);
							cell.setCellValue(reporteDTO.getVector_promedio_criterio().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(9);
							cell.setCellValue(reporteDTO.getPriorizacionAltCriterio().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(10);
							cell.setCellValue(reporteDTO.getPriorizacionAlternativa().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(11);
							cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
							cell.setCellStyle(style);

							pos_i++;

						}
					} else {

						context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
								"No existe informacion asociada a los criterios de busqueda seleccionados "));
					}

					String rutaDescarga = servletContext.getRealPath("") + File.separator + "tmp_reportes"
							+ File.separator;
					FileOutputStream os = new FileOutputStream(new File(rutaDescarga + excelSalida.getName()));

					book.write(os);
					System.out.println("Writing on Excel file Finished ...");

					os.close();
					book.close();
					fis.close();

					stream = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext())
							.getResourceAsStream("/tmp_reportes/" + excelSalida.getName());

					file = new DefaultStreamedContent(stream, "application/xlsx",
							"informeResultadoAnalisisJerarquico.xlsx");

					context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Proceso Exitoso",
							"El informe se ha generado con éxito, ahora puedes Descargar el informe"));

					visible = "visible";
					disableButton = "false";

				} catch (Exception e) {

					e.printStackTrace();

					context.addMessage(null,
							new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error: " + e.getMessage()));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

	public void exportarComparativaVpnCostosBeneficios() throws Exception {
		// selectedProyecto = (ProyectoDTO)
		// (evt.getComponent().getAttributes().get("selectedProyecto"));
		companiaC = Long.parseLong(getCompaniaIdSession());

		Long proyectoId = FacesUtils.checkLong(txtProyectoId);
		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<ProyectoAlternativaSta> lista = (proyectoId != null)
				? businessDelegatorView.findByCriteriaInProyectoAlternativaSta(condicion, null, null)
				: null;
		int cantidadAlternativas = 0;
		if (lista != null && lista.size() > 0) {
			cantidadAlternativas = lista.size();
		}

		if (proyectoId != null) {

			try {
				List<AnalisisJeraCostoBeneficioDTO> data = null;

				InputStream stream = null;
				String filename = " ";

				FacesContext context = FacesContext.getCurrentInstance();
				ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
						.getContext();

				filename = servletContext.getRealPath("") + File.separator + "informes" + File.separator
						+ "informeComaprativaVpnCostosBeneficios.xlsx";

				data = businessDelegatorView.pr_cuadro_resumen_eval_alternativas(companiaC, proyectoId);

				try {

					File excelSalida = new File(filename);
					FileInputStream fis = new FileInputStream(excelSalida);
					XSSFWorkbook book = new XSSFWorkbook(fis);
					XSSFSheet sheet = book.getSheetAt(0);

					XSSFRow row = sheet.createRow(1);
					XSSFCell cell = null;

					sheet.setForceFormulaRecalculation(true);
					CellStyle style = book.createCellStyle();
					style.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style.setBorderRight((CellStyle.BORDER_MEDIUM));
					style.setBorderTop((CellStyle.BORDER_MEDIUM));
					style.setBorderBottom((CellStyle.BORDER_MEDIUM));

					CellStyle style1 = book.createCellStyle();
					style1.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style1.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style1.setBorderRight((CellStyle.BORDER_MEDIUM));
					style1.setBorderTop((CellStyle.BORDER_MEDIUM));
					style1.setBorderBottom((CellStyle.BORDER_MEDIUM));

					// Encabezado

					CellStyle style2 = book.createCellStyle();
					style2.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
					style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style2.setAlignment(CellStyle.ALIGN_CENTER);
					style2.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style2.setBorderRight((CellStyle.BORDER_MEDIUM));
					style2.setBorderTop((CellStyle.BORDER_MEDIUM));
					style2.setBorderBottom((CellStyle.BORDER_MEDIUM));

					style2.setAlignment(CellStyle.ALIGN_CENTER);

					Font font = book.createFont();
					font.setColor(IndexedColors.WHITE.getIndex());
					font.setFontHeightInPoints((short) 11);
					font.setBold(true);
					font.setFontName("Calibri");

					style2.setFont(font);

					CellStyle style3 = book.createCellStyle();
					style3.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style3.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style3.setBorderRight((CellStyle.BORDER_MEDIUM));
					style3.setBorderTop((CellStyle.BORDER_MEDIUM));
					style3.setBorderBottom((CellStyle.BORDER_MEDIUM));

					XSSFCellStyle dollarStyle = book.createCellStyle();
					DataFormat df = book.createDataFormat();
					style3.setDataFormat(df.getFormat("#,##0.000"));

					if (data != null) {

						cell = row.createCell(0);
						cell.setCellValue("PROYECTOID");
						cell.setCellStyle(style2);

						cell = row.createCell(1);
						cell.setCellValue("NOMBRE_PROYECTO");
						cell.setCellStyle(style2);

						cell = row.createCell(2);
						cell.setCellValue("ALTERNATIVASTAID");
						cell.setCellStyle(style2);

						cell = row.createCell(3);
						cell.setCellValue("ALTERNATIVA");
						cell.setCellStyle(style2);

						cell = row.createCell(4);
						cell.setCellValue("CONCEPTO COSTOS");
						cell.setCellStyle(style2);

						cell = row.createCell(5);
						cell.setCellValue("CONCEPTO BENEFICIOS");
						cell.setCellStyle(style2);

						cell = row.createCell(6);
						cell.setCellValue("VPN COSTOS");
						cell.setCellStyle(style2);

						cell = row.createCell(7);
						cell.setCellValue("VPN BENEFICIOS");
						cell.setCellStyle(style2);

						cell = row.createCell(8);
						cell.setCellValue("TASA COSTOS");
						cell.setCellStyle(style2);

						cell = row.createCell(9);
						cell.setCellValue("TASA BENEFICIOS");
						cell.setCellStyle(style2);

						cell = row.createCell(10);
						cell.setCellValue("PRIORIZACION FINAL");
						cell.setCellStyle(style2);

						int pos_i = 2;

						for (AnalisisJeraCostoBeneficioDTO reporteDTO : data) {

							row = sheet.createRow(pos_i);
							cell = row.createCell(0);
							cell.setCellValue(reporteDTO.getProyecto_id().longValue());
							cell.setCellStyle(style);

							cell = row.createCell(1);
							cell.setCellValue(reporteDTO.getNom_proyecto());
							cell.setCellStyle(style);

							cell = row.createCell(2);
							cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
							cell.setCellStyle(style);
							cell = row.createCell(3);
							cell.setCellValue(reporteDTO.getNom_alternativa());
							cell.setCellStyle(style);
							cell = row.createCell(4);
							cell.setCellValue(reporteDTO.getConceptoCostos());
							cell.setCellStyle(style);
							cell = row.createCell(5);
							cell.setCellValue(reporteDTO.getConceptoBeneficios());
							cell.setCellStyle(style);
							cell = row.createCell(6);
							cell.setCellValue(reporteDTO.getValorVpnCostos().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(7);
							cell.setCellValue(reporteDTO.getValorVpnBeneficios().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(8);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnCostos().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(9);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnBeneficios().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(10);
							cell.setCellValue(reporteDTO.getPriorizacionAlternativa().doubleValue());
							cell.setCellStyle(style);

							pos_i++;

						}
					} else {

						context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
								"No existe informacion asociada a los criterios de busqueda seleccionados "));
					}

					String rutaDescarga = servletContext.getRealPath("") + File.separator + "tmp_reportes"
							+ File.separator;
					FileOutputStream os = new FileOutputStream(new File(rutaDescarga + excelSalida.getName()));

					book.write(os);
					System.out.println("Writing on Excel file Finished ...");

					os.close();
					book.close();
					fis.close();

					stream = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext())
							.getResourceAsStream("/tmp_reportes/" + excelSalida.getName());

					file = new DefaultStreamedContent(stream, "application/xlsx",
							"informeComaprativaVpnCostosBeneficios.xlsx");

					context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Proceso Exitoso",
							"El informe se ha generado con éxito, ahora puedes Descargar el informe"));

					visible = "visible";
					disableButton = "false";

				} catch (Exception e) {

					e.printStackTrace();

					context.addMessage(null,
							new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error: " + e.getMessage()));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

	public void exportAnalisisSensibilidadCostosDetalle() throws Exception {
		// selectedProyecto = (ProyectoDTO)
		// (evt.getComponent().getAttributes().get("selectedProyecto"));

		companiaC = Long.parseLong(getCompaniaIdSession());
		Long proyectoId = FacesUtils.checkLong(txtProyectoId);

		Long alternativaId = FacesUtils.checkLong(txtAlternativaSta);

		Double tasaProy1 = FacesUtils.checkDouble(txtTasaProyeccion1);
		Double tasaProy2 = FacesUtils.checkDouble(txtTasaProyeccion2);
		Double tasaProy3 = FacesUtils.checkDouble(txtTasaProyeccion3);

		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<ProyectoAlternativaSta> lista = (proyectoId != null)
				? businessDelegatorView.findByCriteriaInProyectoAlternativaSta(condicion, null, null)
				: null;
		int cantidadAlternativas = 0;
		if (lista != null && lista.size() > 0) {
			cantidadAlternativas = lista.size();
		}

		if (proyectoId != null) {

			try {
				List<AnalisisJeraCostoBeneficioDTO> data = null;

				InputStream stream = null;
				String filename = " ";

				FacesContext context = FacesContext.getCurrentInstance();
				ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
						.getContext();

				filename = servletContext.getRealPath("") + File.separator + "informes" + File.separator
						+ "analisisSensibilidad.xlsx";

				data = businessDelegatorView.pr_analisis_sensibilidad_costos_detalle(companiaC, proyectoId,
						alternativaId, tasaProy1, tasaProy2, tasaProy3);

				try {

					File excelSalida = new File(filename);
					FileInputStream fis = new FileInputStream(excelSalida);
					XSSFWorkbook book = new XSSFWorkbook(fis);
					XSSFSheet sheet = book.getSheetAt(0);

					XSSFRow row = sheet.createRow(1);
					XSSFCell cell = null;

					sheet.setForceFormulaRecalculation(true);
					CellStyle style = book.createCellStyle();
					style.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style.setBorderRight((CellStyle.BORDER_MEDIUM));
					style.setBorderTop((CellStyle.BORDER_MEDIUM));
					style.setBorderBottom((CellStyle.BORDER_MEDIUM));

					CellStyle style1 = book.createCellStyle();
					style1.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style1.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style1.setBorderRight((CellStyle.BORDER_MEDIUM));
					style1.setBorderTop((CellStyle.BORDER_MEDIUM));
					style1.setBorderBottom((CellStyle.BORDER_MEDIUM));

					// Encabezado

					CellStyle style2 = book.createCellStyle();
					style2.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
					style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style2.setAlignment(CellStyle.ALIGN_CENTER);
					style2.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style2.setBorderRight((CellStyle.BORDER_MEDIUM));
					style2.setBorderTop((CellStyle.BORDER_MEDIUM));
					style2.setBorderBottom((CellStyle.BORDER_MEDIUM));

					style2.setAlignment(CellStyle.ALIGN_CENTER);

					Font font = book.createFont();
					font.setColor(IndexedColors.WHITE.getIndex());
					font.setFontHeightInPoints((short) 11);
					font.setBold(true);
					font.setFontName("Calibri");

					style2.setFont(font);

					CellStyle style3 = book.createCellStyle();
					style3.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style3.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style3.setBorderRight((CellStyle.BORDER_MEDIUM));
					style3.setBorderTop((CellStyle.BORDER_MEDIUM));
					style3.setBorderBottom((CellStyle.BORDER_MEDIUM));

					XSSFCellStyle dollarStyle = book.createCellStyle();
					DataFormat df = book.createDataFormat();
					style3.setDataFormat(df.getFormat("#,##0.000"));

					if (data != null) {

						cell = row.createCell(0);
						cell.setCellValue("PROYECTOID");
						cell.setCellStyle(style2);

						cell = row.createCell(1);
						cell.setCellValue("NOMBRE PROYECTO");
						cell.setCellStyle(style2);

						cell = row.createCell(2);
						cell.setCellValue("DESCRIPCIÓN PROYECTO");
						cell.setCellStyle(style2);

						cell = row.createCell(3);
						cell.setCellValue("POBLACION");
						cell.setCellStyle(style2);

						cell = row.createCell(4);
						cell.setCellValue("ALTERNATIVA");
						cell.setCellStyle(style2);

						cell = row.createCell(5);
						cell.setCellValue("SECUENCIA");
						cell.setCellStyle(style2);

						cell = row.createCell(6);
						cell.setCellValue("CONCEPTO DE COSTO");
						cell.setCellStyle(style2);

						cell = row.createCell(7);
						cell.setCellValue("TASA VPN ORIGINAL");
						cell.setCellStyle(style2);

						cell = row.createCell(8);
						cell.setCellValue("VALOR VPN ORIGINAL");
						cell.setCellStyle(style2);

						cell = row.createCell(9);
						cell.setCellValue("TASA DIG. USUARIO 1");
						cell.setCellStyle(style2);

						cell = row.createCell(10);
						cell.setCellValue("VALOR VPN  1");
						cell.setCellStyle(style2);

						cell = row.createCell(11);
						cell.setCellValue("TASA DIG. USUARIO  2");
						cell.setCellStyle(style2);

						cell = row.createCell(12);
						cell.setCellValue("VALOR VPN  2");
						cell.setCellStyle(style2);
						cell = row.createCell(13);

						cell.setCellValue("TASA DIG. USUARIO  3");
						cell.setCellStyle(style2);
						cell = row.createCell(14);

						cell.setCellValue("VALOR VPN  3");
						cell.setCellStyle(style2);
						cell = row.createCell(15);

						cell.setCellValue("VALOR AÑO 0");
						cell.setCellStyle(style2);

						cell = row.createCell(16);
						cell.setCellValue("VALOR AÑO 1");
						cell.setCellStyle(style2);

						cell = row.createCell(17);
						cell.setCellValue("VALOR AÑO 2");
						cell.setCellStyle(style2);

						cell = row.createCell(18);
						cell.setCellValue("VALOR AÑO 3");
						cell.setCellStyle(style2);

						cell = row.createCell(19);
						cell.setCellValue("VALOR AÑO 4");
						cell.setCellStyle(style2);

						cell = row.createCell(20);
						cell.setCellValue("VALOR AÑO 5");
						cell.setCellStyle(style2);

						cell = row.createCell(21);
						cell.setCellValue("VALOR AÑO 6");
						cell.setCellStyle(style2);

						cell = row.createCell(22);
						cell.setCellValue("VALOR AÑO 7");
						cell.setCellStyle(style2);

						cell = row.createCell(23);
						cell.setCellValue("VALOR AÑO 8");
						cell.setCellStyle(style2);

						cell = row.createCell(24);
						cell.setCellValue("VALOR AÑO 9");
						cell.setCellStyle(style2);

						cell = row.createCell(25);
						cell.setCellValue("VALOR AÑO 10");
						cell.setCellStyle(style2);

						cell = row.createCell(26);
						cell.setCellValue("VALOR AÑO 11");
						cell.setCellStyle(style2);

						cell = row.createCell(27);
						cell.setCellValue("VALOR AÑO 12");
						cell.setCellStyle(style2);

						cell = row.createCell(28);
						cell.setCellValue("VALOR AÑO 13");
						cell.setCellStyle(style2);

						cell = row.createCell(29);
						cell.setCellValue("VALOR AÑO 14");
						cell.setCellStyle(style2);

						cell = row.createCell(30);
						cell.setCellValue("VALOR AÑO 15");
						cell.setCellStyle(style2);

						cell = row.createCell(31);
						cell.setCellValue("VALOR AÑO 16");
						cell.setCellStyle(style2);

						cell = row.createCell(32);
						cell.setCellValue("VALOR AÑO 17");
						cell.setCellStyle(style2);

						cell = row.createCell(33);
						cell.setCellValue("VALOR AÑO 18");
						cell.setCellStyle(style2);

						cell = row.createCell(34);
						cell.setCellValue("VALOR AÑO 19");
						cell.setCellStyle(style2);

						cell = row.createCell(35);
						cell.setCellValue("VALOR AÑO 20");
						cell.setCellStyle(style2);

						cell = row.createCell(36);
						cell.setCellValue("VALOR AÑO 21");
						cell.setCellStyle(style2);

						cell = row.createCell(37);
						cell.setCellValue("VALOR AÑO 22");
						cell.setCellStyle(style2);

						cell = row.createCell(38);
						cell.setCellValue("VALOR AÑO 23");
						cell.setCellStyle(style2);

						cell = row.createCell(39);
						cell.setCellValue("VALOR AÑO 24");
						cell.setCellStyle(style2);

						cell = row.createCell(40);
						cell.setCellValue("VALOR AÑO 25");
						cell.setCellStyle(style2);

						cell = row.createCell(41);
						cell.setCellValue("VALOR AÑO 26");
						cell.setCellStyle(style2);

						cell = row.createCell(42);
						cell.setCellValue("VALOR AÑO 27");
						cell.setCellStyle(style2);

						cell = row.createCell(43);
						cell.setCellValue("VALOR AÑO 28");
						cell.setCellStyle(style2);

						cell = row.createCell(44);
						cell.setCellValue("VALOR AÑO 29");
						cell.setCellStyle(style2);

						int pos_i = 2;

						for (AnalisisJeraCostoBeneficioDTO reporteDTO : data) {

							row = sheet.createRow(pos_i);
							cell = row.createCell(0);
							cell.setCellValue(reporteDTO.getProyecto_id().longValue());
							cell.setCellStyle(style);

							cell = row.createCell(1);
							cell.setCellValue(reporteDTO.getNom_proyecto());
							cell.setCellStyle(style);

							cell = row.createCell(2);
							cell.setCellValue(reporteDTO.getDescirpcionProyecto());
							cell.setCellStyle(style);

							cell = row.createCell(3);
							cell.setCellValue(reporteDTO.getPoblacion().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(4);
							cell.setCellValue(reporteDTO.getNom_alternativa());
							cell.setCellStyle(style);
							cell = row.createCell(5);
							cell.setCellValue(reporteDTO.getSecuencia().longValue());
							cell.setCellStyle(style);
							cell = row.createCell(6);
							cell.setCellValue(reporteDTO.getConceptoCostos());
							cell.setCellStyle(style);

							cell = row.createCell(7);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnCostos().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(8);
							cell.setCellValue(reporteDTO.getValorVpnCostos().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(9);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnCostos1().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(10);
							cell.setCellValue(reporteDTO.getValorVpnCostos1().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(11);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnCostos2().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(12);
							cell.setCellValue(reporteDTO.getValorVpnCostos2().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(13);
							cell.setCellValue(reporteDTO.getTasaProyeccionVpnCostos3().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(14);
							cell.setCellValue(reporteDTO.getValorVpnCostos3().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(15);
							cell.setCellValue(reporteDTO.getValorAnio0().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(16);
							cell.setCellValue(reporteDTO.getValorAnio1().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(17);
							cell.setCellValue(reporteDTO.getValorAnio2().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(18);
							cell.setCellValue(reporteDTO.getValorAnio3().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(19);
							cell.setCellValue(reporteDTO.getValorAnio4().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(20);
							cell.setCellValue(reporteDTO.getValorAnio5().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(21);
							cell.setCellValue(reporteDTO.getValorAnio6().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(22);
							cell.setCellValue(reporteDTO.getValorAnio7().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(23);
							cell.setCellValue(reporteDTO.getValorAnio8().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(24);
							cell.setCellValue(reporteDTO.getValorAnio9().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(25);
							cell.setCellValue(reporteDTO.getValorAnio10().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(26);
							cell.setCellValue(reporteDTO.getValorAnio11().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(27);
							cell.setCellValue(reporteDTO.getValorAnio12().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(28);
							cell.setCellValue(reporteDTO.getValorAnio13().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(29);
							cell.setCellValue(reporteDTO.getValorAnio14().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(30);
							cell.setCellValue(reporteDTO.getValorAnio15().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(31);
							cell.setCellValue(reporteDTO.getValorAnio16().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(32);
							cell.setCellValue(reporteDTO.getValorAnio17().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(33);
							cell.setCellValue(reporteDTO.getValorAnio18().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(34);
							cell.setCellValue(reporteDTO.getValorAnio19().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(35);
							cell.setCellValue(reporteDTO.getValorAnio20().doubleValue());
							cell.setCellStyle(style);

							cell = row.createCell(36);
							cell.setCellValue(reporteDTO.getValorAnio21().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(37);
							cell.setCellValue(reporteDTO.getValorAnio22().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(38);
							cell.setCellValue(reporteDTO.getValorAnio23().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(39);
							cell.setCellValue(reporteDTO.getValorAnio24().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(40);
							cell.setCellValue(reporteDTO.getValorAnio25().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(41);
							cell.setCellValue(reporteDTO.getValorAnio26().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(42);
							cell.setCellValue(reporteDTO.getValorAnio27().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(43);
							cell.setCellValue(reporteDTO.getValorAnio28().doubleValue());
							cell.setCellStyle(style);
							cell = row.createCell(44);
							cell.setCellValue(reporteDTO.getValorAnio29().doubleValue());
							cell.setCellStyle(style);

							pos_i++;

						}
					} else {

						context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
								"No existe informacion asociada a los criterios de busqueda seleccionados "));
					}

					String rutaDescarga = servletContext.getRealPath("") + File.separator + "tmp_reportes"
							+ File.separator;
					FileOutputStream os = new FileOutputStream(new File(rutaDescarga + excelSalida.getName()));

					book.write(os);
					System.out.println("Writing on Excel file Finished ...");

					os.close();
					book.close();
					fis.close();

					stream = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext())
							.getResourceAsStream("/tmp_reportes/" + excelSalida.getName());

					file = new DefaultStreamedContent(stream, "application/xlsx", "analisisSensibilidad.xlsx");

					context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Proceso Exitoso",
							"El informe se ha generado con éxito, ahora puedes Descargar el informe"));

					visible = "visible";
					disableButton = "false";

				} catch (Exception e) {

					e.printStackTrace();

					context.addMessage(null,
							new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error: " + e.getMessage()));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

	public PieChartModel getPieModel1() throws NumberFormatException, Exception {

		createPieModel1();

		return pieModel1;
	}

	private void createPieModel1() throws NumberFormatException, Exception {

		pieModel1 = new PieChartModel();
		pieModel1.setLegendPosition("w");
		pieModel1.setSliceMargin(4);

		data = null;

		companiaC = Long.parseLong(getCompaniaIdSession());
		ChartSeries series = new ChartSeries();
		series.setLabel("Alternativas");
		pieModel1.setTitle("Análisis de sensibilidad de costos");
		pieModel1.setLegendPosition("ne");
		pieModel1.setShowDataLabels(true);
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			Long alternativaId = FacesUtils.checkLong(txtAlternativaSta);
			Double tasaProy1 = FacesUtils.checkDouble(txtTasaProyeccion1);
			Double tasaProy2 = FacesUtils.checkDouble(txtTasaProyeccion2);
			Double tasaProy3 = FacesUtils.checkDouble(txtTasaProyeccion3);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_analisis_sensibilidad_costos(companiaC, proyectoId, alternativaId,
						tasaProy1, tasaProy2, tasaProy3);
				if (data == null) {
					pieModel1.set("Sin datos", 0L);
					series.set("Sin datos", 0L);
					// pieModel1.addSeries(series);
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
					return;

				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						pieModel1.set(valor.getNom_alternativa(), valor.getValorVpnCostos());
						series.set(valor.getNom_alternativa(), valor.getValorVpnCostos());
						numAlternativas += 1L;
					}
				}
				txtTotalAlternativas.setValue(numAlternativas);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			pieModel1.set("Sin datos", 0L);
			series.set("Sin datos", 0L);
			// pieModel1.addSeries(series);
		}
	}

	public BarChartModel getbarModel() throws NumberFormatException, Exception {

		createbarModel();

		return barModel;
	}

	private void createbarModel() throws NumberFormatException, Exception {

		companiaC = Long.parseLong(getCompaniaIdSession());
		barModel = new BarChartModel();
		barModel.setLegendPosition("w");
		barModel.setTitle("Comparativo de VPN por Alternativas");
		barModel.setLegendPosition("ne");

		barModel.setSeriesColors("00688B");

		Axis yAxis = barModel.getAxis(AxisType.Y);
		barModel.setShowPointLabels(true);
		barModel.getAxes().put(AxisType.X, new CategoryAxis("Alternativas"));
		yAxis.setLabel("Costo Total Vpn");
		yAxis = barModel.getAxis(AxisType.X);
		yAxis.setTickAngle(-50);
		yAxis.setMin(0);
		yAxis.setMax(30);
		ChartSeries series = new ChartSeries();
		ChartSeries series1 = new ChartSeries();
		ChartSeries series2 = new ChartSeries();
		ChartSeries series3 = new ChartSeries();
		series.setLabel("Alternativas");

		data = null;
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			Long alternativaId = FacesUtils.checkLong(txtAlternativaSta);
			Double tasaProy1 = FacesUtils.checkDouble(txtTasaProyeccion1);
			Double tasaProy2 = FacesUtils.checkDouble(txtTasaProyeccion2);
			Double tasaProy3 = FacesUtils.checkDouble(txtTasaProyeccion3);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_analisis_sensibilidad_costos(companiaC, proyectoId, alternativaId,
						tasaProy1, tasaProy2, tasaProy3);
				if (data == null) {

					series.set("Sin datos", 0L);

					barModel.addSeries(series);
					// pieModel1.addSeries(series);
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
					return;

				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						series.set(valor.getNom_alternativa(), valor.getValorVpnCostos());
					}
					barModel.addSeries(series);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			series.set("Sin datos", 0L);
			barModel.addSeries(series);
		}

	}

	public CartesianChartModel getCombinedModel() throws NumberFormatException, Exception {

		createCombinedModel();

		return combinedModel;
	}

	private void createCombinedModel() throws NumberFormatException, Exception {

		combinedModel = new BarChartModel();

		combinedModel.setTitle("Comparativo de VPN por Alternativas");
		combinedModel.setLegendPosition("ne");
		combinedModel.setMouseoverHighlight(false);
		combinedModel.setShowDatatip(false);
		combinedModel.setShowPointLabels(true);
		Axis yAxis = combinedModel.getAxis(AxisType.Y);

		combinedModel.setShowPointLabels(true);
		combinedModel.getAxes().put(AxisType.X, new CategoryAxis("Alternativas"));
		yAxis.setLabel("Costo Total Vpn");
		yAxis = combinedModel.getAxis(AxisType.X);
		yAxis.setTickAngle(-50);
		// barModel.setSeriesColors("00688B");

		BarChartSeries serieVpn = new BarChartSeries();
		BarChartSeries serieVpn1 = new BarChartSeries();
		BarChartSeries serieVpn2 = new BarChartSeries();
		BarChartSeries serieVpn3 = new BarChartSeries();

		serieVpn.setLabel("VPN");
		serieVpn1.setLabel("VPN proy. 1");
		serieVpn2.setLabel("VPN proy. 2");
		serieVpn3.setLabel("VPN proy. 3");

		data = null;
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			Long alternativaId = FacesUtils.checkLong(txtAlternativaSta);
			Double tasaProy1 = FacesUtils.checkDouble(txtTasaProyeccion1);
			Double tasaProy2 = FacesUtils.checkDouble(txtTasaProyeccion2);
			Double tasaProy3 = FacesUtils.checkDouble(txtTasaProyeccion3);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_analisis_sensibilidad_costos(companiaC, proyectoId, alternativaId,
						tasaProy1, tasaProy2, tasaProy3);
				if (data == null) {
					serieVpn.set("Sin datos", 0L);
					serieVpn1.set("Sin datos", 0L);
					serieVpn2.set("Sin datos", 0L);
					serieVpn3.set("Sin datos", 0L);

					// pieModel1.addSeries(series);
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
					return;

				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						serieVpn.set(valor.getNom_alternativa(), valor.getValorVpnCostos());
						serieVpn1.set(valor.getNom_alternativa(), valor.getValorVpnCostos1());
						serieVpn2.set(valor.getNom_alternativa(), valor.getValorVpnCostos2());
						serieVpn3.set(valor.getNom_alternativa(), valor.getValorVpnCostos3());

					}
					combinedModel.addSeries(serieVpn);
					combinedModel.addSeries(serieVpn1);
					combinedModel.addSeries(serieVpn2);
					combinedModel.addSeries(serieVpn3);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			serieVpn.set("Sin datos", 0L);
			serieVpn1.set("Sin datos", 0L);
			serieVpn2.set("Sin datos", 0L);
			serieVpn3.set("Sin datos", 0L);
			combinedModel.addSeries(serieVpn);
			combinedModel.addSeries(serieVpn1);
			combinedModel.addSeries(serieVpn2);
			combinedModel.addSeries(serieVpn3);

		}

	}

	public BarChartModel getbarModelBeneficios() throws NumberFormatException, Exception {

		createbarModelBeneficios();

		return barModelBeneficios;
	}

	private void createbarModelBeneficios() throws NumberFormatException, Exception {

		companiaC = Long.parseLong(getCompaniaIdSession());
		barModelBeneficios = new BarChartModel();
		barModelBeneficios.setLegendPosition("w");
		barModelBeneficios.setTitle("Comparativo de VPN Beneficios por Alternativas");
		barModelBeneficios.setLegendPosition("ne");

		barModelBeneficios.setSeriesColors("7DCEA0");

		Axis yAxis = barModelBeneficios.getAxis(AxisType.Y);
		barModelBeneficios.setShowPointLabels(true);
		barModelBeneficios.getAxes().put(AxisType.X, new CategoryAxis("Alternativas"));
		yAxis.setLabel("Costo Total Vpn");
		yAxis = barModelBeneficios.getAxis(AxisType.X);
		yAxis.setTickAngle(-50);
		yAxis.setMin(0);

		barModelBeneficios.setMouseoverHighlight(false);
		barModelBeneficios.setShowDatatip(false);
		ChartSeries series = new ChartSeries();
		series.setLabel("Valor VPN");

		data = null;
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_cuadro_resumen_eval_alternativas(companiaC, proyectoId);
				if (data == null) {

					series.set("Sin datos", 0L);

					barModelBeneficios.addSeries(series);
					// pieModel1.addSeries(series);
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
					return;

				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						series.set(valor.getNom_alternativa(), valor.getValorVpnBeneficios());
					}
					barModelBeneficios.addSeries(series);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			series.set("Sin datos", 0L);
			barModelBeneficios.addSeries(series);
		}

	}

	public BarChartModel getbarModelCostos() throws NumberFormatException, Exception {

		createbarModelCostos();

		return barModelCostos;
	}

	private void createbarModelCostos() throws NumberFormatException, Exception {

		companiaC = Long.parseLong(getCompaniaIdSession());
		barModelCostos = new BarChartModel();
		barModelCostos.setLegendPosition("w");
		barModelCostos.setTitle("Comparativo de VPN Costos por Alternativas");
		barModelCostos.setLegendPosition("ne");

		barModelCostos.setSeriesColors("EFF95A");

		Axis yAxis = barModelCostos.getAxis(AxisType.Y);
		barModelCostos.setShowPointLabels(true);
		barModelCostos.getAxes().put(AxisType.X, new CategoryAxis("Alternativas"));
		yAxis.setLabel("Costo Total Vpn");
		yAxis = barModelCostos.getAxis(AxisType.X);
		yAxis.setTickAngle(-50);
		yAxis.setMin(0);

		barModelCostos.setMouseoverHighlight(false);
		barModelCostos.setShowDatatip(false);

		ChartSeries series = new ChartSeries();

		series.setLabel("Alternativas");

		data = null;
		if (txtProyectoId.getValue() != null) {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);

			try {
				Long numAlternativas = 0L;
				data = businessDelegatorView.pr_cuadro_resumen_eval_alternativas(companiaC, proyectoId);
				if (data == null) {

					series.set("Sin datos", 0L);

					barModelCostos.addSeries(series);
					// pieModel1.addSeries(series);
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se encuentran datos asociados a los parámetros de consulta  ", "Upps!"));
					return;

				}
				if (data != null) {
					for (AnalisisJeraCostoBeneficioDTO valor : data) {
						series.set(valor.getNom_alternativa(), valor.getValorVpnCostos());

					}
					barModelCostos.addSeries(series);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			series.set("Sin datos", 0L);
			barModelCostos.addSeries(series);
		}

	}

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
	}

	public void setBusinessDelegatorView(IBusinessDelegatorView businessDelegatorView) {
		this.businessDelegatorView = businessDelegatorView;
	}

	public void exportarComparativaCostosTecnologiaAlternativa() throws Exception {
		// selectedProyecto = (ProyectoDTO)
		// (evt.getComponent().getAttributes().get("selectedProyecto"));
		companiaC = Long.parseLong(getCompaniaIdSession());

		Long alternativaSta = FacesUtils.checkLong(txtAlternativaSta);

		if (alternativaSta != null) {

			try {
				List<CostosTecnologiaPorAlternativaTtaguaDTO> data = null;

				InputStream stream = null;
				String filename = " ";

				FacesContext context = FacesContext.getCurrentInstance();
				ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
						.getContext();

				filename = servletContext.getRealPath("") + File.separator + "informes" + File.separator
						+ "informeComaparativaCostosTecnologia.xlsx";

				data = businessDelegator2View.pr_comparativa_costos_tecnologia_tratamiento_agua(alternativaSta);
				if (data != null) {
					try {

						File excelSalida = new File(filename);
						FileInputStream fis = new FileInputStream(excelSalida);
						XSSFWorkbook book = new XSSFWorkbook(fis);
						XSSFSheet sheet = book.getSheetAt(0);

						XSSFRow row = sheet.createRow(1);
						XSSFCell cell = null;

						sheet.setForceFormulaRecalculation(true);
						CellStyle style = book.createCellStyle();
						style.setFillForegroundColor(IndexedColors.WHITE.getIndex());
						style.setFillPattern(CellStyle.SOLID_FOREGROUND);
						style.setFillPattern(CellStyle.SOLID_FOREGROUND);
						style.setBorderLeft((CellStyle.BORDER_MEDIUM));
						style.setBorderRight((CellStyle.BORDER_MEDIUM));
						style.setBorderTop((CellStyle.BORDER_MEDIUM));
						style.setBorderBottom((CellStyle.BORDER_MEDIUM));

						CellStyle style1 = book.createCellStyle();
						style1.setFillForegroundColor(IndexedColors.WHITE.getIndex());
						style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
						style1.setBorderLeft((CellStyle.BORDER_MEDIUM));
						style1.setBorderRight((CellStyle.BORDER_MEDIUM));
						style1.setBorderTop((CellStyle.BORDER_MEDIUM));
						style1.setBorderBottom((CellStyle.BORDER_MEDIUM));

						// Encabezado

						CellStyle style2 = book.createCellStyle();
						style2.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
						style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
						style2.setAlignment(CellStyle.ALIGN_CENTER);
						style2.setBorderLeft((CellStyle.BORDER_MEDIUM));
						style2.setBorderRight((CellStyle.BORDER_MEDIUM));
						style2.setBorderTop((CellStyle.BORDER_MEDIUM));
						style2.setBorderBottom((CellStyle.BORDER_MEDIUM));

						style2.setAlignment(CellStyle.ALIGN_CENTER);

						Font font = book.createFont();
						font.setColor(IndexedColors.WHITE.getIndex());
						font.setFontHeightInPoints((short) 11);
						font.setBold(true);
						font.setFontName("Calibri");

						style2.setFont(font);

						CellStyle style3 = book.createCellStyle();
						style3.setFillForegroundColor(IndexedColors.WHITE.getIndex());
						style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
						style3.setBorderLeft((CellStyle.BORDER_MEDIUM));
						style3.setBorderRight((CellStyle.BORDER_MEDIUM));
						style3.setBorderTop((CellStyle.BORDER_MEDIUM));
						style3.setBorderBottom((CellStyle.BORDER_MEDIUM));

						XSSFCellStyle dollarStyle = book.createCellStyle();
						DataFormat df = book.createDataFormat();
						style3.setDataFormat(df.getFormat("#,##0.000"));

						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("ALTERNATIVA ID");
							cell.setCellStyle(style2);

							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);

							cell = row.createCell(2);
							cell.setCellValue("TIPO TECNOLOGIA");
							cell.setCellStyle(style2);

							cell = row.createCell(3);
							cell.setCellValue("RECURSO");
							cell.setCellStyle(style2);

							cell = row.createCell(4);
							cell.setCellValue("CLASIFICACION");
							cell.setCellStyle(style2);

							cell = row.createCell(5);
							cell.setCellValue("VALOR TOTAL RECURSO");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (CostosTecnologiaPorAlternativaTtaguaDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getAlternativaStaId().longValue());
								cell.setCellStyle(style);

								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getNombreAlternativa());
								cell.setCellStyle(style);

								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getTipoTecnologia());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getNombreRecurso());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getClasificacion());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getValorTotalRecurso().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

						String rutaDescarga = servletContext.getRealPath("") + File.separator + "tmp_reportes"
								+ File.separator;
						FileOutputStream os = new FileOutputStream(new File(rutaDescarga + excelSalida.getName()));

						book.write(os);
						System.out.println("Writing on Excel file Finished ...");

						os.close();
						book.close();
						fis.close();

						stream = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext())
								.getResourceAsStream("/tmp_reportes/" + excelSalida.getName());

						file = new DefaultStreamedContent(stream, "application/xlsx",
								"informeComaparativaCostosTecnologia.xlsx");

						context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Proceso Exitoso",
								"El informe se ha generado con éxito, ahora puedes Descargar el informe"));

						visible = "visible";
						disableButton = "false";

					} catch (Exception e) {

						e.printStackTrace();

						context.addMessage(null,
								new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error: " + e.getMessage()));
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

}
