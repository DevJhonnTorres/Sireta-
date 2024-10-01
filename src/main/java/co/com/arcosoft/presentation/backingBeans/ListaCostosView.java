package co.com.arcosoft.presentation.backingBeans;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.ListaCostos;
import co.com.arcosoft.modelo.Usuarios;
import co.com.arcosoft.modelo.dto.ListaCostosDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.FacesUtils;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.primefaces.event.RowEditEvent;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class ListaCostosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(ListaCostosView.class);
    private InputText txtCompania;
    private SelectOneRadio txtEstado;
    private InputTextarea txtInfoAdicional;
    private InputTextarea txtInfoAdicional2;
    private InputTextarea txtNombre;
    private InputText txtListaCostosId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<ListaCostosDTO> data;
    private ListaCostosDTO selectedListaCostos;
    private ListaCostos entity;
    
    private SelectOneMenu txtTipoTecnologia;
    
    
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;	

	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

    public ListaCostosView() {
        super();
    }

  
    public String action_new() {
        action_clear();
        selectedListaCostos = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedListaCostos = null;
        PrimeFaces.current().resetInputs(":dialogListaCostos :frm");
        
        if (txtCompania != null) {
            txtCompania.setValue(null);
            txtCompania.setDisabled(false);
        }

        if (txtEstado != null) {
        	 txtEstado.setValue("A");
            txtEstado.setDisabled(false);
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

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(false);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(false);
        }

        if (txtListaCostosId != null) {
            txtListaCostosId.setValue(null);
            txtListaCostosId.setDisabled(false);
        }

    	
		if (txtTipoTecnologia != null) {
			txtTipoTecnologia.setValue(null);
			txtTipoTecnologia.setDisabled(false);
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

    public String action_edit(ActionEvent evt) {
        selectedListaCostos = (ListaCostosDTO) (evt.getComponent()
                                                   .getAttributes()
                                                   .get("selectedListaCostos"));
        try {

			Long id = selectedListaCostos.getListaCostosId();
			Object[] condicion = { "listaCostosId", true, id, "=" };
			List<ListaCostos> lista = (id != null) ? businessDelegatorView
					.findByCriteriaInListaCostos(condicion, null, null) : null;

					if (lista != null && lista.size() > 0) {
						entity = lista.get(0);
						
						
        txtEstado.setValue(entity.getEstado());
        txtEstado.setDisabled(false);
        txtInfoAdicional.setValue(entity.getInfoAdicional());
        txtInfoAdicional.setDisabled(false);
        txtInfoAdicional2.setValue(entity.getInfoAdicional2());
        txtInfoAdicional2.setDisabled(false);
        
        txtTipoTecnologia.setValue(entity.getTipoTecnologia());
		txtTipoTecnologia.setDisabled(false);
		
        txtNombre.setValue(entity.getNombre());
        txtNombre.setDisabled(false);
        txtListaCostosId.setValue(entity.getListaCostosId());
        txtListaCostosId.setDisabled(true);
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
            if ((selectedListaCostos == null) && (entity == null)) {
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
            entity = new ListaCostos();

           // Long listaCostosId = FacesUtils.checkLong(txtListaCostosId);
            Long compania = new Long(getCompaniaIdSession());
       			// Long usuarioId = //new Long(getUsuarioIdSession());
       			Date date = new Date();
       			String estado = "A";
       			entity.setCompania(compania);
       			entity.setFechaCreacion(date);
       			entity.setEstado(estado);
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            businessDelegatorView.saveListaCostos(entity);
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
                Long listaCostosId = new Long(selectedListaCostos.getListaCostosId());
                entity = businessDelegatorView.getListaCostos(listaCostosId);
            }
            Long compania = new Long(getCompaniaIdSession());
			// Long usuarioId = //new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setFechaModificacion(date);
			entity.setTipoTecnologia(FacesUtils.checkString(txtTipoTecnologia));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            businessDelegatorView.updateListaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedListaCostos = (ListaCostosDTO) (evt.getComponent()
                                                       .getAttributes()
                                                       .get("selectedListaCostos"));

            Long listaCostosId = new Long(selectedListaCostos.getListaCostosId());
            entity = businessDelegatorView.getListaCostos(listaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long listaCostosId = FacesUtils.checkLong(txtListaCostosId);
            entity = businessDelegatorView.getListaCostos(listaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteListaCostos(entity);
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
            selectedListaCostos = (ListaCostosDTO) (evt.getComponent()
                                                       .getAttributes()
                                                       .get("selectedListaCostos"));

            Long listaCostosId = new Long(selectedListaCostos.getListaCostosId());
            entity = businessDelegatorView.getListaCostos(listaCostosId);
            businessDelegatorView.deleteListaCostos(entity);
            data.remove(selectedListaCostos);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
            action_clear();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_modifyWitDTO(Long compania, String estado,
        Date fechaCreacion, Date fechaModificacion, String infoAdicional,
        String infoAdicional2, Long listaCostosId, String nombre)
        throws Exception {
        try {
            entity.setCompania(FacesUtils.checkLong(compania));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
            entity.setNombre(FacesUtils.checkString(nombre));
            businessDelegatorView.updateListaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("ListaCostosView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtCompania() {
        return txtCompania;
    }

    public void setTxtCompania(InputText txtCompania) {
        this.txtCompania = txtCompania;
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

    public InputText getTxtListaCostosId() {
        return txtListaCostosId;
    }

    public void setTxtListaCostosId(InputText txtListaCostosId) {
        this.txtListaCostosId = txtListaCostosId;
    }

    public List<ListaCostosDTO> getData() {
        try {
            if (data == null) {
            	  Long compania = new Long(getCompaniaIdSession());
            	  Long usuarioId =  new Long(getUsuarioIdSession());
            	  if(usuarioId==1L) {
            		  data = businessDelegatorView.getDataListaCostos();
            	  }else {
            		  data = businessDelegatorView.getDataListaCostosByCompania(compania);
            	  }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<ListaCostosDTO> listaCostosDTO) {
        this.data = listaCostosDTO;
    }

    public ListaCostosDTO getSelectedListaCostos() {
        return selectedListaCostos;
    }

    public void setSelectedListaCostos(ListaCostosDTO listaCostos) {
        this.selectedListaCostos = listaCostos;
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


	public boolean isShowDialog() {
        return showDialog;
    }

    public void setShowDialog(boolean showDialog) {
        this.showDialog = showDialog;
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
	
	
	public SelectOneMenu getTxtTipoTecnologia() {
		return txtTipoTecnologia;
	}

	public void setTxtTipoTecnologia(SelectOneMenu txtTipoTecnologia) {
		this.txtTipoTecnologia = txtTipoTecnologia;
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
	
	
	
	
}
