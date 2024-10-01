package co.com.arcosoft.presentation.backingBeans;

 

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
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
import javax.faces.model.SelectItem;
import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;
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
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;

import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;


/**
 * @author Zathura Code Generator http://zathuracode.org
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class CompaniaView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(CompaniaView.class);
    private InputText txtCodigo;
    private InputText txtDireccion;
    private InputText txtEmail;
    private SelectOneRadio txtEstado;
    private InputText txtFrecuenciaCitasMm;
    private InputTextarea txtInfoAdicional;
    private InputTextarea txtInfoAdicional2;
    private InputText txtNombre;
    private InputText txtPbx;
    private InputText txtRut;
    private InputText txtTelefono;
 
    private InputText txtCompaniaId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private Calendar txtHorarioInicioAtencion;
    
    private SelectOneMenu txtCiudadId_Ciudad;
    SelectItem[] selectCiudad;
    
    
    
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<CompaniaDTO> data;
    private CompaniaDTO selectedCompania;
    private Compania entity;
    private boolean showDialog;
    
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;

   
    public CompaniaView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedCompania = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedCompania = null;

        if (txtCodigo != null) {
            txtCodigo.setValue(null);
            txtCodigo.setDisabled(true);
        }

        if (txtDireccion != null) {
            txtDireccion.setValue(null);
            txtDireccion.setDisabled(true);
        }

        if (txtEmail != null) {
            txtEmail.setValue(null);
            txtEmail.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue("A");
            txtEstado.setDisabled(true);
        }

        if (txtFrecuenciaCitasMm != null) {
            txtFrecuenciaCitasMm.setValue(null);
            txtFrecuenciaCitasMm.setDisabled(true);
        }
        if (txtHorarioInicioAtencion != null) {
        	txtHorarioInicioAtencion.setValue(null);
        	txtHorarioInicioAtencion.setDisabled(true);
        }

        if (txtInfoAdicional != null) {
            txtInfoAdicional.setValue(null);
            txtInfoAdicional.setDisabled(true);
        }

        if (txtInfoAdicional2 != null) {
            txtInfoAdicional2.setValue(null);
            txtInfoAdicional2.setDisabled(true);
        }

        if (txtNombre != null) {
            txtNombre.setValue(null);
            txtNombre.setDisabled(true);
        }

        if (txtPbx != null) {
            txtPbx.setValue(null);
            txtPbx.setDisabled(true);
        }

        if (txtRut != null) {
            txtRut.setValue(null);
            txtRut.setDisabled(true);
        }

        if (txtTelefono != null) {
            txtTelefono.setValue(null);
            txtTelefono.setDisabled(true);
        }

        if (txtCiudadId_Ciudad != null) {
            txtCiudadId_Ciudad.setValue(null);
            txtCiudadId_Ciudad.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtCompaniaId != null) {
            txtCompaniaId.setValue(null);
            txtCompaniaId.setDisabled(false);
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

    public void listener_txtCodigo() {
    	try {

			String codigo = FacesUtils.checkString(txtCodigo).toUpperCase();
			Object[] condicion = { "codigo", true, codigo, "=" };
			List<Compania> lista = (codigo != null)
					? businessDelegatorView.findByCriteriaInCompania(condicion, null, null) : null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);
			} else
				FacesUtils.addInfoMessage(
						"Upps! El Código digitado no existe!, si deseas puedes crear un nuevo registro con el código: "
								+ codigo);

		} catch (Exception e) {
			entity = null;
		}

        if (entity == null) {
            txtCodigo.setDisabled(false);
            txtDireccion.setDisabled(false);
            txtEmail.setDisabled(false);
            txtEstado.setDisabled(false);
            txtFrecuenciaCitasMm.setDisabled(false);
            txtHorarioInicioAtencion.setDisabled(false);
            txtInfoAdicional.setDisabled(false);
            txtInfoAdicional2.setDisabled(false);
            txtNombre.setDisabled(false);
            txtPbx.setDisabled(false);
            txtRut.setDisabled(false);
            txtTelefono.setDisabled(false);
            txtCiudadId_Ciudad.setDisabled(false);
          
            btnSave.setDisabled(false);
        } else {
            txtCodigo.setValue(entity.getCodigo());
            txtCodigo.setDisabled(false);
            txtDireccion.setValue(entity.getDireccion());
            txtDireccion.setDisabled(false);
            
            txtEstado.setValue(entity.getEstado());
            txtEstado.setDisabled(false);
   
           
            
            txtInfoAdicional.setValue(entity.getInfoAdicional());
            txtInfoAdicional.setDisabled(false);
            txtInfoAdicional2.setValue(entity.getInfoAdicional2());
            txtInfoAdicional2.setDisabled(false);
            txtNombre.setValue(entity.getNombre());
            txtNombre.setDisabled(false);
            txtPbx.setValue(entity.getPbx());
            txtPbx.setDisabled(false);
            txtRut.setValue(entity.getRut());
            txtRut.setDisabled(false);
            txtTelefono.setValue(entity.getTelefono());
            txtTelefono.setDisabled(false);
         
			txtCiudadId_Ciudad.setDisabled(false);
			
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedCompania = (CompaniaDTO) (evt.getComponent().getAttributes()
                                             .get("selectedCompania"));
        txtCodigo.setValue(selectedCompania.getCodigo());
        txtCodigo.setDisabled(false);
        txtDireccion.setValue(selectedCompania.getDireccion());
        txtDireccion.setDisabled(false);
       
        txtEstado.setValue(selectedCompania.getEstado());
        txtEstado.setDisabled(false);
        
       
        txtInfoAdicional.setValue(selectedCompania.getInfoAdicional());
        txtInfoAdicional.setDisabled(false);
        txtInfoAdicional2.setValue(selectedCompania.getInfoAdicional2());
        txtInfoAdicional2.setDisabled(false);
        txtNombre.setValue(selectedCompania.getNombre());
        txtNombre.setDisabled(false);
        txtPbx.setValue(selectedCompania.getPbx());
        txtPbx.setDisabled(false);
        txtRut.setValue(selectedCompania.getRut());
        txtRut.setDisabled(false);
        txtTelefono.setValue(selectedCompania.getTelefono());
        txtTelefono.setDisabled(false);
    	if(selectedCompania.getCiudadId()!=null){
			txtCiudadId_Ciudad.setValue(selectedCompania.getCiudadId());
		}
		
		txtCiudadId_Ciudad.setDisabled(false);
		
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedCompania == null) && (entity == null)) {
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
            entity = new Compania();

            Date date = new Date();

            entity.setCodigo(FacesUtils.checkString(txtCodigo));
            entity.setDireccion(FacesUtils.checkString(txtDireccion));
            
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(date);
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
           
            
           
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setPbx(FacesUtils.checkString(txtPbx));
            entity.setRut(FacesUtils.checkString(txtRut));
            entity.setTelefono(FacesUtils.checkString(txtTelefono));
           
            businessDelegatorView.saveCompania(entity);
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
                Long companiaId = new Long(selectedCompania.getCompaniaId());
                entity = businessDelegatorView.getCompania(companiaId);
            }

            Date date = new Date();

            entity.setCodigo(FacesUtils.checkString(txtCodigo));
            entity.setDireccion(FacesUtils.checkString(txtDireccion));
          
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaModificacion(date);
           
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setPbx(FacesUtils.checkString(txtPbx));
            entity.setRut(FacesUtils.checkString(txtRut));
            entity.setTelefono(FacesUtils.checkString(txtTelefono));
            
            businessDelegatorView.updateCompania(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedCompania = (CompaniaDTO) (evt.getComponent().getAttributes()
                                                 .get("selectedCompania"));

            Long companiaId = new Long(selectedCompania.getCompaniaId());
            entity = businessDelegatorView.getCompania(companiaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long companiaId = FacesUtils.checkLong(txtCompaniaId);
            entity = businessDelegatorView.getCompania(companiaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteCompania(entity);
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

    public String action_modifyWitDTO(String codigo, Long companiaId,
        String direccion, String email, String estado, Date fechaCreacion,
        Date fechaModificacion, Long frecuenciaCitasMm, String infoAdicional,
        String infoAdicional2, String nombre, String pbx, String rut,
        String telefono, Long ciudadId_Ciudad) throws Exception {
        try {
            entity.setCodigo(FacesUtils.checkString(codigo));
            entity.setDireccion(FacesUtils.checkString(direccion));
           
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
      
            entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
            entity.setNombre(FacesUtils.checkString(nombre));
            entity.setPbx(FacesUtils.checkString(pbx));
            entity.setRut(FacesUtils.checkString(rut));
            entity.setTelefono(FacesUtils.checkString(telefono));
            businessDelegatorView.updateCompania(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("CompaniaView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtCodigo() {
        return txtCodigo;
    }

    public void setTxtCodigo(InputText txtCodigo) {
        this.txtCodigo = txtCodigo;
    }

    public InputText getTxtDireccion() {
        return txtDireccion;
    }

    public void setTxtDireccion(InputText txtDireccion) {
        this.txtDireccion = txtDireccion;
    }

    public InputText getTxtEmail() {
        return txtEmail;
    }

    public void setTxtEmail(InputText txtEmail) {
        this.txtEmail = txtEmail;
    }

    public SelectOneRadio getTxtEstado() {
        return txtEstado;
    }

    public void setTxtEstado(SelectOneRadio txtEstado) {
        this.txtEstado = txtEstado;
    }

    public InputText getTxtFrecuenciaCitasMm() {
        return txtFrecuenciaCitasMm;
    }

    public void setTxtFrecuenciaCitasMm(InputText txtFrecuenciaCitasMm) {
        this.txtFrecuenciaCitasMm = txtFrecuenciaCitasMm;
    }

    public InputTextarea getTxtInfoAdicional() {
        return txtInfoAdicional;
    }

    public void setTxtInfoAdicional(InputTextarea txtInfoAdicional) {
        this.txtInfoAdicional = txtInfoAdicional;
    }

    public InputTextarea getTxtInfoAdicional2() {
        return txtInfoAdicional2;
    }

    public void setTxtInfoAdicional2(InputTextarea txtInfoAdicional2) {
        this.txtInfoAdicional2 = txtInfoAdicional2;
    }

    public InputText getTxtNombre() {
        return txtNombre;
    }

    public void setTxtNombre(InputText txtNombre) {
        this.txtNombre = txtNombre;
    }

    public InputText getTxtPbx() {
        return txtPbx;
    }

    public void setTxtPbx(InputText txtPbx) {
        this.txtPbx = txtPbx;
    }

    public InputText getTxtRut() {
        return txtRut;
    }

    public void setTxtRut(InputText txtRut) {
        this.txtRut = txtRut;
    }

    public InputText getTxtTelefono() {
        return txtTelefono;
    }

    public void setTxtTelefono(InputText txtTelefono) {
        this.txtTelefono = txtTelefono;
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

    public InputText getTxtCompaniaId() {
        return txtCompaniaId;
    }

    public void setTxtCompaniaId(InputText txtCompaniaId) {
        this.txtCompaniaId = txtCompaniaId;
    }

    public List<CompaniaDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataCompania();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<CompaniaDTO> companiaDTO) {
        this.data = companiaDTO;
    }

    public CompaniaDTO getSelectedCompania() {
        return selectedCompania;
    }

    public void setSelectedCompania(CompaniaDTO compania) {
        this.selectedCompania = compania;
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
    
    public SelectItem[] getSelectCiudad() {
		try {
			
				// Criteria
				Object[] condicion = { "estado", true, "A", "="};
				List<Ciudad> lista = businessDelegatorView
						.findByCriteriaInCiudad(condicion, null, null);
				selectCiudad = new SelectItem[lista.size()];

				int i = 0;
				for (Ciudad c : lista) {
				
						selectCiudad[i] = new SelectItem(c.getCiudadId(),
								c.getNombre());
					}
					
					i++;

				
				
			

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		
		return selectCiudad;
	}

	public void setSelectCiudad(SelectItem[] selectCiudad) {
		this.selectCiudad = selectCiudad;
	}

	public Calendar getTxtHorarioInicioAtencion() {
		return txtHorarioInicioAtencion;
	}

	public void setTxtHorarioInicioAtencion(Calendar txtHorarioInicioAtencion) {
		this.txtHorarioInicioAtencion = txtHorarioInicioAtencion;
	}
	
	
}
