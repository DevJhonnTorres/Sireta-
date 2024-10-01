package co.com.arcosoft.presentation.backingBeans;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.model.SelectItem;

import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.event.ItemSelectEvent;
//import org.primefaces.model.chart.PieChartModel;
import org.primefaces.model.chart.BarChartModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

 

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.primefaces.event.RowEditEvent;
import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;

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
import co.com.arcosoft.modelo.GroupMembers;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.CriterioSeleccion;
import co.com.arcosoft.modelo.AlternativaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaBeneficios;
import co.com.arcosoft.modelo.DatMatrizComparacionPares;
import co.com.arcosoft.modelo.Ciudad;
import co.com.arcosoft.modelo.SubAlternativaCostos;
import co.com.arcosoft.modelo.ProyectoCriteriosSeleccion;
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
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.GroupsDTO;
import co.com.arcosoft.modelo.dto.UsuariosDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJerarquicoDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.modelo.AnaLaboratorio;
import co.com.arcosoft.modelo.AnaLaboratorioVariable;
 
import co.com.arcosoft.modelo.dto.AnaLaboratorioDTO;
import co.com.arcosoft.modelo.dto.AnaLaboratorioVariableDTO;
import co.com.arcosoft.modelo.VariableLab;	 
import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;
/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class AnalisisJerarquicoSubCriterioView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory
			.getLogger(AnalisisJerarquicoSubCriterioView.class);

    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
	private BarChartModel barModel1;
	private boolean showDialog;

	// private List<ProntuarioLotesDTO> data;
	private Calendar txtFechaInicial;
	private Calendar txtFechaFinal;

	private InputText txtIdentificacion;
	private InputText txtConsecutivo;
	
	private List<AnalisisJerarquicoDTO> data;
	private AnalisisJerarquicoDTO selectAnalisisJerarquico;
	
	private SelectOneMenu txtProyecto;
	SelectItem[] selectProyecto;
	private List<Proyecto> proyecto;
	
	private SelectOneMenu txtCriterioSeleccion;
	SelectItem[] selectCriterioSeleccion;
	private List<CriterioSeleccion> criterioSeleccion;
	
	
	private final static List<String> VALID_COLUMN_KEYS =
			Arrays.asList("proyecto_id",	"alternativa_sta_id",	"nom_alternativa",	"criterio_seleccion_id",	"nom_criterio",	"sub_criterio_seleccion_id",	
					"nom_subcriterio",	"alt1",	"alt2",	"alt3",	"alt4",	"alt5",	"alt6",	"alt7",	"alt8",	
					"alt9",	"alt10",	"alt11",	"alt12",	"alt13",	"alt14",	
					"alt15",	"alt16",	"alt17",	"alt18",	"alt19",	"alt20");
    
	/*,	
					"mtz1",	"mtz2",	"mtz3",	"mtz4",	"mtz5",	"mtz6",	
					"mtz7",	"mtz8",	"mtz9",	"mtz10",	"mtz11",	"mtz12",	
					"mtz13",	"mtz14",	"mtz15",	"mtz16",	"mtz17",	
					"mtz18",	"mtz19",	"mtz20"*/
    private String columnTemplate = "";
    private String variableMatriz = "";
    private List<ColumnModel> columns;

    private String visibleDialog;
    private List<AnalisisJerarquicoDTO> filteredData;
     
    

    public String getColumnTemplate() {
        return columnTemplate;
    }
 
    public void setColumnTemplate(String columnTemplate) {
        this.columnTemplate = columnTemplate;
    }
 
    public List<ColumnModel> getColumns() {
        return columns;
    }
 
    public void  action_dialogPesos() {
    	visibleDialog="true";
    }
    
   
    /* 
    public void updateColumns() {
        //reset table state
        UIComponent table = FacesContext.getCurrentInstance().getViewRoot().findComponent(":form:data");
        table.setValueExpression("sortBy", null);
         
        //update columns
        createDynamicColumns();
    }
     */
    static public class ColumnModel implements Serializable {
 
        private String header;
        private String property;
 
        public ColumnModel(String header, String property) {
            this.header = header;
            this.property = property;
        }
 
        public String getHeader() {
            return header;
        }
 
        public String getProperty() {
            return property;
        }
    }
	
	
	public AnalisisJerarquicoSubCriterioView() {
		super();
	}

	public String action_informe1() {
		setShowDialog(true);
		return "";
	}

	public void itemSelect(ItemSelectEvent event) {

		setShowDialog(true);

		FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO,
				"Item selected", "Item Index: " + event.getItemIndex()
						+ ", Series Index:" + event.getSeriesIndex());

		FacesContext.getCurrentInstance().addMessage(null, msg);
	}

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}

	 

    public IBusinessDelegatorView getBusinessDelegatorView() {
		return businessDelegatorView;
	}

	public void setBusinessDelegatorView(IBusinessDelegatorView businessDelegatorView) {
		this.businessDelegatorView = businessDelegatorView;
	}


	public void cargarAnalisisJerarquicoSubCriterio() {
			try {
				// String zona = "1";
				
				//String identificacionId = FacesUtils.checkString(txtIdentificacion);
				columnTemplate ="";
				Long proyectoid =  FacesUtils.checkLong(txtProyecto);
				Long criterioSeleccionId=  FacesUtils.checkLong(txtCriterioSeleccion);
				
				Object[] condicion = { "proyecto.proyectoId", true, proyectoid, "=" };
				List<ProyectoAlternativaSta> lista = (proyectoid != null) ? businessDelegatorView
						.findByCriteriaInProyectoAlternativaSta(condicion, null, null) : null;
						if (lista != null && lista.size() > 0) {
							for(int i=1; i<=lista.size(); i++) {
								columnTemplate+="alt"+i+" ";
							//	variableMatriz+="mtz"+i+" ";
							}
						}	
			//	columnTemplate = "nom_subcriterio"+" "+"nom_alternativa"+" "+columnTemplate +variableMatriz;
			//	columnTemplate = columnTemplate ;
						
						if(proyectoid != null && criterioSeleccionId!=null){
					data=null;
					data = businessDelegatorView.analisisJerarquicoSubCriterio(proyectoid);
					
				    String[] columnKeys = columnTemplate.split(" ");
			        columns = new ArrayList<ColumnModel>();   
			         
			        for(String columnKey : columnKeys) {
			            String key = columnKey.trim();
			             
			            if(VALID_COLUMN_KEYS.contains(key)) {
			                columns.add(new ColumnModel(columnKey.toUpperCase(), columnKey));
			            }
			        }
			        
					setShowDialog(true);
				}else {
					data =null;
					columns=null;
					columnTemplate="";
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
	
		}
	  
	 /* private void createDynamicColumns() {
		    String[] columnKeys = columnTemplate.split(" ");
	        columns = new ArrayList<ColumnModel>();   
	         
	        for(String columnKey : columnKeys) {
	            String key = columnKey.trim();
	             
	            if(VALID_COLUMN_KEYS.contains(key)) {
	                columns.add(new ColumnModel(columnKey.toUpperCase(), columnKey));
	            }
	        }
	    }
	  */
	  
	public List<AnalisisJerarquicoDTO> getData() {
		return data;
	}

	public void setData(List<AnalisisJerarquicoDTO> data) {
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


	public SelectOneMenu getTxtProyecto() {
		return txtProyecto;
	}

	public void setTxtProyecto(SelectOneMenu txtProyecto) {
		this.txtProyecto = txtProyecto;
	}

	public SelectItem[] getSelectProyecto() {
		if (proyecto == null || proyecto.size() == 0) {// Para que vaya solo una
														// vez a la base de
		
			try {

				
				Object[] condicion = { "estado", true, "A", "=" };
				List<Proyecto> lista = businessDelegatorView
						.findByCriteriaInProyecto(condicion, null, null);
				selectProyecto = new SelectItem[lista.size()];

				int i = 0;
				for (Proyecto Proyecto : lista) {
					selectProyecto[i] = new SelectItem(
							Proyecto.getProyectoId(), Proyecto.getNombre());
					i++;
				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}

		return selectProyecto;
	}

	public void setSelectProyecto(SelectItem[] selectProyecto) {
		this.selectProyecto = selectProyecto;
	}


	public SelectItem[] getSelectCriterioSeleccion() {
		if (criterioSeleccion == null || criterioSeleccion.size() == 0) {// Para que vaya solo una
														// vez a la base de
		
			try {

				
				Object[] condicion = { "estado", true, "A", "=" };
				List<CriterioSeleccion> lista = businessDelegatorView
						.findByCriteriaInCriterioSeleccion(condicion, null, null);
				selectCriterioSeleccion = new SelectItem[lista.size()];

				int i = 0;
				for (CriterioSeleccion CriterioSeleccion : lista) {
					selectCriterioSeleccion[i] = new SelectItem(
							CriterioSeleccion.getCriterioSeleccionId(), CriterioSeleccion.getNombre());
					i++;
				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}

		return selectCriterioSeleccion;
	}

	public void setSelectCriterioSeleccion(SelectItem[] selectCriterioSeleccion) {
		this.selectCriterioSeleccion = selectCriterioSeleccion;
	}



	public InputText getTxtIdentificacion() {
		return txtIdentificacion;
	}

	public void setTxtIdentificacion(InputText txtIdentificacion) {
		this.txtIdentificacion = txtIdentificacion;
	}

	public InputText getTxtConsecutivo() {
		return txtConsecutivo;
	}

	public void setTxtConsecutivo(InputText txtConsecutivo) {
		this.txtConsecutivo = txtConsecutivo;
	}

	public List<AnalisisJerarquicoDTO> getFilteredData() {
		return filteredData;
	}

	public void setFilteredData(List<AnalisisJerarquicoDTO> filteredData) {
		this.filteredData = filteredData;
	}

	public String getVariableMatriz() {
		return variableMatriz;
	}

	public void setVariableMatriz(String variableMatriz) {
		this.variableMatriz = variableMatriz;
	}

	public AnalisisJerarquicoDTO getSelectAnalisisJerarquico() {
		return selectAnalisisJerarquico;
	}

	public void setSelectAnalisisJerarquico(AnalisisJerarquicoDTO selectAnalisisJerarquico) {
		this.selectAnalisisJerarquico = selectAnalisisJerarquico;
	}

	public SelectOneMenu getTxtCriterioSeleccion() {
		return txtCriterioSeleccion;
	}

	public void setTxtCriterioSeleccion(SelectOneMenu txtCriterioSeleccion) {
		this.txtCriterioSeleccion = txtCriterioSeleccion;
	}

	public String getVisibleDialog() {
		return visibleDialog;
	}

	public void setVisibleDialog(String visibleDialog) {
		this.visibleDialog = visibleDialog;
	}



	
}
