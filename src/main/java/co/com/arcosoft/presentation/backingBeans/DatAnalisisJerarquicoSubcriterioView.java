package co.com.arcosoft.presentation.backingBeans;
 
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.DatAnalisisJerarquicoSubcriterio;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.utilities.FacesUtils;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;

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


/**
 * @author Zathura Code Generator http://zathuracode.org
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class DatAnalisisJerarquicoSubcriterioView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisJerarquicoSubcriterioView.class);
    private InputText txtCompania;
    private InputText txtEstado;
    private InputText txtMatrizNormalizada1;
    private InputText txtMatrizNormalizada10;
    private InputText txtMatrizNormalizada11;
    private InputText txtMatrizNormalizada12;
    private InputText txtMatrizNormalizada13;
    private InputText txtMatrizNormalizada14;
    private InputText txtMatrizNormalizada15;
    private InputText txtMatrizNormalizada16;
    private InputText txtMatrizNormalizada17;
    private InputText txtMatrizNormalizada18;
    private InputText txtMatrizNormalizada19;
    private InputText txtMatrizNormalizada2;
    private InputText txtMatrizNormalizada20;
    private InputText txtMatrizNormalizada3;
    private InputText txtMatrizNormalizada4;
    private InputText txtMatrizNormalizada5;
    private InputText txtMatrizNormalizada6;
    private InputText txtMatrizNormalizada7;
    private InputText txtMatrizNormalizada8;
    private InputText txtMatrizNormalizada9;
    private InputText txtRelacionConsistencia;
    private InputText txtUsuarioDigitacion;
    private InputText txtVariable1;
    private InputText txtVariable10;
    private InputText txtVariable11;
    private InputText txtVariable12;
    private InputText txtVariable13;
    private InputText txtVariable14;
    private InputText txtVariable15;
    private InputText txtVariable16;
    private InputText txtVariable17;
    private InputText txtVariable18;
    private InputText txtVariable19;
    private InputText txtVariable2;
    private InputText txtVariable20;
    private InputText txtVariable3;
    private InputText txtVariable4;
    private InputText txtVariable5;
    private InputText txtVariable6;
    private InputText txtVariable7;
    private InputText txtVariable8;
    private InputText txtVariable9;
    private InputText txtVectorPromedio;
    private InputText txtAlternativaStaId_AlternativaSta;
    private InputText txtCriterioSeleccionId_CriterioSeleccion;
    private InputText txtProyectoId_Proyecto;
    private InputText txtSubCriterioSeleccionId_SubCriterioSeleccion;
    private InputText txtDatAnalisisJerarquicoSubcriterioId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<DatAnalisisJerarquicoSubcriterioDTO> data;
    private DatAnalisisJerarquicoSubcriterioDTO selectedDatAnalisisJerarquicoSubcriterio;
    private DatAnalisisJerarquicoSubcriterio entity;
    private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

    public DatAnalisisJerarquicoSubcriterioView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedDatAnalisisJerarquicoSubcriterio = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedDatAnalisisJerarquicoSubcriterio = null;

        if (txtCompania != null) {
            txtCompania.setValue(null);
            txtCompania.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue(null);
            txtEstado.setDisabled(true);
        }

        if (txtMatrizNormalizada1 != null) {
            txtMatrizNormalizada1.setValue(null);
            txtMatrizNormalizada1.setDisabled(true);
        }

        if (txtMatrizNormalizada10 != null) {
            txtMatrizNormalizada10.setValue(null);
            txtMatrizNormalizada10.setDisabled(true);
        }

        if (txtMatrizNormalizada11 != null) {
            txtMatrizNormalizada11.setValue(null);
            txtMatrizNormalizada11.setDisabled(true);
        }

        if (txtMatrizNormalizada12 != null) {
            txtMatrizNormalizada12.setValue(null);
            txtMatrizNormalizada12.setDisabled(true);
        }

        if (txtMatrizNormalizada13 != null) {
            txtMatrizNormalizada13.setValue(null);
            txtMatrizNormalizada13.setDisabled(true);
        }

        if (txtMatrizNormalizada14 != null) {
            txtMatrizNormalizada14.setValue(null);
            txtMatrizNormalizada14.setDisabled(true);
        }

        if (txtMatrizNormalizada15 != null) {
            txtMatrizNormalizada15.setValue(null);
            txtMatrizNormalizada15.setDisabled(true);
        }

        if (txtMatrizNormalizada16 != null) {
            txtMatrizNormalizada16.setValue(null);
            txtMatrizNormalizada16.setDisabled(true);
        }

        if (txtMatrizNormalizada17 != null) {
            txtMatrizNormalizada17.setValue(null);
            txtMatrizNormalizada17.setDisabled(true);
        }

        if (txtMatrizNormalizada18 != null) {
            txtMatrizNormalizada18.setValue(null);
            txtMatrizNormalizada18.setDisabled(true);
        }

        if (txtMatrizNormalizada19 != null) {
            txtMatrizNormalizada19.setValue(null);
            txtMatrizNormalizada19.setDisabled(true);
        }

        if (txtMatrizNormalizada2 != null) {
            txtMatrizNormalizada2.setValue(null);
            txtMatrizNormalizada2.setDisabled(true);
        }

        if (txtMatrizNormalizada20 != null) {
            txtMatrizNormalizada20.setValue(null);
            txtMatrizNormalizada20.setDisabled(true);
        }

        if (txtMatrizNormalizada3 != null) {
            txtMatrizNormalizada3.setValue(null);
            txtMatrizNormalizada3.setDisabled(true);
        }

        if (txtMatrizNormalizada4 != null) {
            txtMatrizNormalizada4.setValue(null);
            txtMatrizNormalizada4.setDisabled(true);
        }

        if (txtMatrizNormalizada5 != null) {
            txtMatrizNormalizada5.setValue(null);
            txtMatrizNormalizada5.setDisabled(true);
        }

        if (txtMatrizNormalizada6 != null) {
            txtMatrizNormalizada6.setValue(null);
            txtMatrizNormalizada6.setDisabled(true);
        }

        if (txtMatrizNormalizada7 != null) {
            txtMatrizNormalizada7.setValue(null);
            txtMatrizNormalizada7.setDisabled(true);
        }

        if (txtMatrizNormalizada8 != null) {
            txtMatrizNormalizada8.setValue(null);
            txtMatrizNormalizada8.setDisabled(true);
        }

        if (txtMatrizNormalizada9 != null) {
            txtMatrizNormalizada9.setValue(null);
            txtMatrizNormalizada9.setDisabled(true);
        }

        if (txtRelacionConsistencia != null) {
            txtRelacionConsistencia.setValue(null);
            txtRelacionConsistencia.setDisabled(true);
        }

        if (txtUsuarioDigitacion != null) {
            txtUsuarioDigitacion.setValue(null);
            txtUsuarioDigitacion.setDisabled(true);
        }

        if (txtVariable1 != null) {
            txtVariable1.setValue(null);
            txtVariable1.setDisabled(true);
        }

        if (txtVariable10 != null) {
            txtVariable10.setValue(null);
            txtVariable10.setDisabled(true);
        }

        if (txtVariable11 != null) {
            txtVariable11.setValue(null);
            txtVariable11.setDisabled(true);
        }

        if (txtVariable12 != null) {
            txtVariable12.setValue(null);
            txtVariable12.setDisabled(true);
        }

        if (txtVariable13 != null) {
            txtVariable13.setValue(null);
            txtVariable13.setDisabled(true);
        }

        if (txtVariable14 != null) {
            txtVariable14.setValue(null);
            txtVariable14.setDisabled(true);
        }

        if (txtVariable15 != null) {
            txtVariable15.setValue(null);
            txtVariable15.setDisabled(true);
        }

        if (txtVariable16 != null) {
            txtVariable16.setValue(null);
            txtVariable16.setDisabled(true);
        }

        if (txtVariable17 != null) {
            txtVariable17.setValue(null);
            txtVariable17.setDisabled(true);
        }

        if (txtVariable18 != null) {
            txtVariable18.setValue(null);
            txtVariable18.setDisabled(true);
        }

        if (txtVariable19 != null) {
            txtVariable19.setValue(null);
            txtVariable19.setDisabled(true);
        }

        if (txtVariable2 != null) {
            txtVariable2.setValue(null);
            txtVariable2.setDisabled(true);
        }

        if (txtVariable20 != null) {
            txtVariable20.setValue(null);
            txtVariable20.setDisabled(true);
        }

        if (txtVariable3 != null) {
            txtVariable3.setValue(null);
            txtVariable3.setDisabled(true);
        }

        if (txtVariable4 != null) {
            txtVariable4.setValue(null);
            txtVariable4.setDisabled(true);
        }

        if (txtVariable5 != null) {
            txtVariable5.setValue(null);
            txtVariable5.setDisabled(true);
        }

        if (txtVariable6 != null) {
            txtVariable6.setValue(null);
            txtVariable6.setDisabled(true);
        }

        if (txtVariable7 != null) {
            txtVariable7.setValue(null);
            txtVariable7.setDisabled(true);
        }

        if (txtVariable8 != null) {
            txtVariable8.setValue(null);
            txtVariable8.setDisabled(true);
        }

        if (txtVariable9 != null) {
            txtVariable9.setValue(null);
            txtVariable9.setDisabled(true);
        }

        if (txtVectorPromedio != null) {
            txtVectorPromedio.setValue(null);
            txtVectorPromedio.setDisabled(true);
        }

        if (txtAlternativaStaId_AlternativaSta != null) {
            txtAlternativaStaId_AlternativaSta.setValue(null);
            txtAlternativaStaId_AlternativaSta.setDisabled(true);
        }

        if (txtCriterioSeleccionId_CriterioSeleccion != null) {
            txtCriterioSeleccionId_CriterioSeleccion.setValue(null);
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(true);
        }

        if (txtProyectoId_Proyecto != null) {
            txtProyectoId_Proyecto.setValue(null);
            txtProyectoId_Proyecto.setDisabled(true);
        }

        if (txtSubCriterioSeleccionId_SubCriterioSeleccion != null) {
            txtSubCriterioSeleccionId_SubCriterioSeleccion.setValue(null);
            txtSubCriterioSeleccionId_SubCriterioSeleccion.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtDatAnalisisJerarquicoSubcriterioId != null) {
            txtDatAnalisisJerarquicoSubcriterioId.setValue(null);
            txtDatAnalisisJerarquicoSubcriterioId.setDisabled(false);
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

    public void listener_txtId() {
        try {
            Long datAnalisisJerarquicoSubcriterioId = FacesUtils.checkLong(txtDatAnalisisJerarquicoSubcriterioId);
            entity = (datAnalisisJerarquicoSubcriterioId != null)
                ? businessDelegatorView.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtCompania.setDisabled(false);
            txtEstado.setDisabled(false);
            txtMatrizNormalizada1.setDisabled(false);
            txtMatrizNormalizada10.setDisabled(false);
            txtMatrizNormalizada11.setDisabled(false);
            txtMatrizNormalizada12.setDisabled(false);
            txtMatrizNormalizada13.setDisabled(false);
            txtMatrizNormalizada14.setDisabled(false);
            txtMatrizNormalizada15.setDisabled(false);
            txtMatrizNormalizada16.setDisabled(false);
            txtMatrizNormalizada17.setDisabled(false);
            txtMatrizNormalizada18.setDisabled(false);
            txtMatrizNormalizada19.setDisabled(false);
            txtMatrizNormalizada2.setDisabled(false);
            txtMatrizNormalizada20.setDisabled(false);
            txtMatrizNormalizada3.setDisabled(false);
            txtMatrizNormalizada4.setDisabled(false);
            txtMatrizNormalizada5.setDisabled(false);
            txtMatrizNormalizada6.setDisabled(false);
            txtMatrizNormalizada7.setDisabled(false);
            txtMatrizNormalizada8.setDisabled(false);
            txtMatrizNormalizada9.setDisabled(false);
            txtRelacionConsistencia.setDisabled(false);
            txtUsuarioDigitacion.setDisabled(false);
            txtVariable1.setDisabled(false);
            txtVariable10.setDisabled(false);
            txtVariable11.setDisabled(false);
            txtVariable12.setDisabled(false);
            txtVariable13.setDisabled(false);
            txtVariable14.setDisabled(false);
            txtVariable15.setDisabled(false);
            txtVariable16.setDisabled(false);
            txtVariable17.setDisabled(false);
            txtVariable18.setDisabled(false);
            txtVariable19.setDisabled(false);
            txtVariable2.setDisabled(false);
            txtVariable20.setDisabled(false);
            txtVariable3.setDisabled(false);
            txtVariable4.setDisabled(false);
            txtVariable5.setDisabled(false);
            txtVariable6.setDisabled(false);
            txtVariable7.setDisabled(false);
            txtVariable8.setDisabled(false);
            txtVariable9.setDisabled(false);
            txtVectorPromedio.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
            txtProyectoId_Proyecto.setDisabled(false);
            txtSubCriterioSeleccionId_SubCriterioSeleccion.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtDatAnalisisJerarquicoSubcriterioId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtCompania.setValue(entity.getCompania());
            txtCompania.setDisabled(false);
            txtEstado.setValue(entity.getEstado());
            txtEstado.setDisabled(false);
            txtFechaCreacion.setValue(entity.getFechaCreacion());
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setValue(entity.getFechaModificacion());
            txtFechaModificacion.setDisabled(false);
            txtMatrizNormalizada1.setValue(entity.getMatrizNormalizada1());
            txtMatrizNormalizada1.setDisabled(false);
            txtMatrizNormalizada10.setValue(entity.getMatrizNormalizada10());
            txtMatrizNormalizada10.setDisabled(false);
            txtMatrizNormalizada11.setValue(entity.getMatrizNormalizada11());
            txtMatrizNormalizada11.setDisabled(false);
            txtMatrizNormalizada12.setValue(entity.getMatrizNormalizada12());
            txtMatrizNormalizada12.setDisabled(false);
            txtMatrizNormalizada13.setValue(entity.getMatrizNormalizada13());
            txtMatrizNormalizada13.setDisabled(false);
            txtMatrizNormalizada14.setValue(entity.getMatrizNormalizada14());
            txtMatrizNormalizada14.setDisabled(false);
            txtMatrizNormalizada15.setValue(entity.getMatrizNormalizada15());
            txtMatrizNormalizada15.setDisabled(false);
            txtMatrizNormalizada16.setValue(entity.getMatrizNormalizada16());
            txtMatrizNormalizada16.setDisabled(false);
            txtMatrizNormalizada17.setValue(entity.getMatrizNormalizada17());
            txtMatrizNormalizada17.setDisabled(false);
            txtMatrizNormalizada18.setValue(entity.getMatrizNormalizada18());
            txtMatrizNormalizada18.setDisabled(false);
            txtMatrizNormalizada19.setValue(entity.getMatrizNormalizada19());
            txtMatrizNormalizada19.setDisabled(false);
            txtMatrizNormalizada2.setValue(entity.getMatrizNormalizada2());
            txtMatrizNormalizada2.setDisabled(false);
            txtMatrizNormalizada20.setValue(entity.getMatrizNormalizada20());
            txtMatrizNormalizada20.setDisabled(false);
            txtMatrizNormalizada3.setValue(entity.getMatrizNormalizada3());
            txtMatrizNormalizada3.setDisabled(false);
            txtMatrizNormalizada4.setValue(entity.getMatrizNormalizada4());
            txtMatrizNormalizada4.setDisabled(false);
            txtMatrizNormalizada5.setValue(entity.getMatrizNormalizada5());
            txtMatrizNormalizada5.setDisabled(false);
            txtMatrizNormalizada6.setValue(entity.getMatrizNormalizada6());
            txtMatrizNormalizada6.setDisabled(false);
            txtMatrizNormalizada7.setValue(entity.getMatrizNormalizada7());
            txtMatrizNormalizada7.setDisabled(false);
            txtMatrizNormalizada8.setValue(entity.getMatrizNormalizada8());
            txtMatrizNormalizada8.setDisabled(false);
            txtMatrizNormalizada9.setValue(entity.getMatrizNormalizada9());
            txtMatrizNormalizada9.setDisabled(false);
            txtRelacionConsistencia.setValue(entity.getRelacionConsistencia());
            txtRelacionConsistencia.setDisabled(false);
            txtUsuarioDigitacion.setValue(entity.getUsuarioDigitacion());
            txtUsuarioDigitacion.setDisabled(false);
            txtVariable1.setValue(entity.getVariable1());
            txtVariable1.setDisabled(false);
            txtVariable10.setValue(entity.getVariable10());
            txtVariable10.setDisabled(false);
            txtVariable11.setValue(entity.getVariable11());
            txtVariable11.setDisabled(false);
            txtVariable12.setValue(entity.getVariable12());
            txtVariable12.setDisabled(false);
            txtVariable13.setValue(entity.getVariable13());
            txtVariable13.setDisabled(false);
            txtVariable14.setValue(entity.getVariable14());
            txtVariable14.setDisabled(false);
            txtVariable15.setValue(entity.getVariable15());
            txtVariable15.setDisabled(false);
            txtVariable16.setValue(entity.getVariable16());
            txtVariable16.setDisabled(false);
            txtVariable17.setValue(entity.getVariable17());
            txtVariable17.setDisabled(false);
            txtVariable18.setValue(entity.getVariable18());
            txtVariable18.setDisabled(false);
            txtVariable19.setValue(entity.getVariable19());
            txtVariable19.setDisabled(false);
            txtVariable2.setValue(entity.getVariable2());
            txtVariable2.setDisabled(false);
            txtVariable20.setValue(entity.getVariable20());
            txtVariable20.setDisabled(false);
            txtVariable3.setValue(entity.getVariable3());
            txtVariable3.setDisabled(false);
            txtVariable4.setValue(entity.getVariable4());
            txtVariable4.setDisabled(false);
            txtVariable5.setValue(entity.getVariable5());
            txtVariable5.setDisabled(false);
            txtVariable6.setValue(entity.getVariable6());
            txtVariable6.setDisabled(false);
            txtVariable7.setValue(entity.getVariable7());
            txtVariable7.setDisabled(false);
            txtVariable8.setValue(entity.getVariable8());
            txtVariable8.setDisabled(false);
            txtVariable9.setValue(entity.getVariable9());
            txtVariable9.setDisabled(false);
            txtVectorPromedio.setValue(entity.getVectorPromedio());
            txtVectorPromedio.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta()
                                                              .getAlternativaStaId());
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtCriterioSeleccionId_CriterioSeleccion.setValue(entity.getCriterioSeleccion()
                                                                    .getCriterioSeleccionId());
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
            txtProyectoId_Proyecto.setValue(entity.getProyecto().getProyectoId());
            txtProyectoId_Proyecto.setDisabled(false);
            txtSubCriterioSeleccionId_SubCriterioSeleccion.setValue(entity.getSubCriterioSeleccion()
                                                                          .getSubCriterioSeleccionId());
            txtSubCriterioSeleccionId_SubCriterioSeleccion.setDisabled(false);
            txtDatAnalisisJerarquicoSubcriterioId.setValue(entity.getDatAnalisisJerarquicoSubcriterioId());
            txtDatAnalisisJerarquicoSubcriterioId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedDatAnalisisJerarquicoSubcriterio = (DatAnalisisJerarquicoSubcriterioDTO) (evt.getComponent()
                                                                                             .getAttributes()
                                                                                             .get("selectedDatAnalisisJerarquicoSubcriterio"));
        txtCompania.setValue(selectedDatAnalisisJerarquicoSubcriterio.getCompania());
        txtCompania.setDisabled(false);
        txtEstado.setValue(selectedDatAnalisisJerarquicoSubcriterio.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedDatAnalisisJerarquicoSubcriterio.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedDatAnalisisJerarquicoSubcriterio.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtMatrizNormalizada1.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada1());
        txtMatrizNormalizada1.setDisabled(false);
        txtMatrizNormalizada10.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada10());
        txtMatrizNormalizada10.setDisabled(false);
        txtMatrizNormalizada11.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada11());
        txtMatrizNormalizada11.setDisabled(false);
        txtMatrizNormalizada12.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada12());
        txtMatrizNormalizada12.setDisabled(false);
        txtMatrizNormalizada13.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada13());
        txtMatrizNormalizada13.setDisabled(false);
        txtMatrizNormalizada14.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada14());
        txtMatrizNormalizada14.setDisabled(false);
        txtMatrizNormalizada15.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada15());
        txtMatrizNormalizada15.setDisabled(false);
        txtMatrizNormalizada16.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada16());
        txtMatrizNormalizada16.setDisabled(false);
        txtMatrizNormalizada17.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada17());
        txtMatrizNormalizada17.setDisabled(false);
        txtMatrizNormalizada18.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada18());
        txtMatrizNormalizada18.setDisabled(false);
        txtMatrizNormalizada19.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada19());
        txtMatrizNormalizada19.setDisabled(false);
        txtMatrizNormalizada2.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada2());
        txtMatrizNormalizada2.setDisabled(false);
        txtMatrizNormalizada20.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada20());
        txtMatrizNormalizada20.setDisabled(false);
        txtMatrizNormalizada3.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada3());
        txtMatrizNormalizada3.setDisabled(false);
        txtMatrizNormalizada4.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada4());
        txtMatrizNormalizada4.setDisabled(false);
        txtMatrizNormalizada5.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada5());
        txtMatrizNormalizada5.setDisabled(false);
        txtMatrizNormalizada6.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada6());
        txtMatrizNormalizada6.setDisabled(false);
        txtMatrizNormalizada7.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada7());
        txtMatrizNormalizada7.setDisabled(false);
        txtMatrizNormalizada8.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada8());
        txtMatrizNormalizada8.setDisabled(false);
        txtMatrizNormalizada9.setValue(selectedDatAnalisisJerarquicoSubcriterio.getMtzNormalizada9());
        txtMatrizNormalizada9.setDisabled(false);
        txtRelacionConsistencia.setValue(selectedDatAnalisisJerarquicoSubcriterio.getRelacionConsistencia());
        txtRelacionConsistencia.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedDatAnalisisJerarquicoSubcriterio.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtVariable1.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa1());
        txtVariable1.setDisabled(false);
        txtVariable10.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa10());
        txtVariable10.setDisabled(false);
        txtVariable11.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa11());
        txtVariable11.setDisabled(false);
        txtVariable12.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa12());
        txtVariable12.setDisabled(false);
        txtVariable13.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa13());
        txtVariable13.setDisabled(false);
        txtVariable14.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa14());
        txtVariable14.setDisabled(false);
        txtVariable15.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa15());
        txtVariable15.setDisabled(false);
        txtVariable16.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa16());
        txtVariable16.setDisabled(false);
        txtVariable17.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa17());
        txtVariable17.setDisabled(false);
        txtVariable18.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa18());
        txtVariable18.setDisabled(false);
        txtVariable19.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa19());
        txtVariable19.setDisabled(false);
        txtVariable2.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa2());
        txtVariable2.setDisabled(false);
        txtVariable20.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa20());
        txtVariable20.setDisabled(false);
        txtVariable3.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa3());
        txtVariable3.setDisabled(false);
        txtVariable4.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa4());
        txtVariable4.setDisabled(false);
        txtVariable5.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa5());
        txtVariable5.setDisabled(false);
        txtVariable6.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa6());
        txtVariable6.setDisabled(false);
        txtVariable7.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa7());
        txtVariable7.setDisabled(false);
        txtVariable8.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa8());
        txtVariable8.setDisabled(false);
        txtVariable9.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativa9());
        txtVariable9.setDisabled(false);
        txtVectorPromedio.setValue(selectedDatAnalisisJerarquicoSubcriterio.getVectorPromedio());
        txtVectorPromedio.setDisabled(false);
        txtAlternativaStaId_AlternativaSta.setValue(selectedDatAnalisisJerarquicoSubcriterio.getAlternativaStaId_AlternativaSta());
        txtAlternativaStaId_AlternativaSta.setDisabled(false);
        txtCriterioSeleccionId_CriterioSeleccion.setValue(selectedDatAnalisisJerarquicoSubcriterio.getCriterioSeleccionId_CriterioSeleccion());
        txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
        txtProyectoId_Proyecto.setValue(selectedDatAnalisisJerarquicoSubcriterio.getProyectoId_Proyecto());
        txtProyectoId_Proyecto.setDisabled(false);
        txtSubCriterioSeleccionId_SubCriterioSeleccion.setValue(selectedDatAnalisisJerarquicoSubcriterio.getSubCriterioSeleccionId_SubCriterioSeleccion());
        txtSubCriterioSeleccionId_SubCriterioSeleccion.setDisabled(false);
        txtDatAnalisisJerarquicoSubcriterioId.setValue(selectedDatAnalisisJerarquicoSubcriterio.getDatAnalisisJerarquicoSubcriterioId());
        txtDatAnalisisJerarquicoSubcriterioId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedDatAnalisisJerarquicoSubcriterio == null) &&
                    (entity == null)) {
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
            entity = new DatAnalisisJerarquicoSubcriterio();

            Long datAnalisisJerarquicoSubcriterioId = FacesUtils.checkLong(txtDatAnalisisJerarquicoSubcriterioId);

            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setDatAnalisisJerarquicoSubcriterioId(datAnalisisJerarquicoSubcriterioId);
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setMatrizNormalizada1(FacesUtils.checkDouble(
                    txtMatrizNormalizada1));
            entity.setMatrizNormalizada10(FacesUtils.checkDouble(
                    txtMatrizNormalizada10));
            entity.setMatrizNormalizada11(FacesUtils.checkDouble(
                    txtMatrizNormalizada11));
            entity.setMatrizNormalizada12(FacesUtils.checkDouble(
                    txtMatrizNormalizada12));
            entity.setMatrizNormalizada13(FacesUtils.checkDouble(
                    txtMatrizNormalizada13));
            entity.setMatrizNormalizada14(FacesUtils.checkDouble(
                    txtMatrizNormalizada14));
            entity.setMatrizNormalizada15(FacesUtils.checkDouble(
                    txtMatrizNormalizada15));
            entity.setMatrizNormalizada16(FacesUtils.checkDouble(
                    txtMatrizNormalizada16));
            entity.setMatrizNormalizada17(FacesUtils.checkDouble(
                    txtMatrizNormalizada17));
            entity.setMatrizNormalizada18(FacesUtils.checkDouble(
                    txtMatrizNormalizada18));
            entity.setMatrizNormalizada19(FacesUtils.checkDouble(
                    txtMatrizNormalizada19));
            entity.setMatrizNormalizada2(FacesUtils.checkDouble(
                    txtMatrizNormalizada2));
            entity.setMatrizNormalizada20(FacesUtils.checkDouble(
                    txtMatrizNormalizada20));
            entity.setMatrizNormalizada3(FacesUtils.checkDouble(
                    txtMatrizNormalizada3));
            entity.setMatrizNormalizada4(FacesUtils.checkDouble(
                    txtMatrizNormalizada4));
            entity.setMatrizNormalizada5(FacesUtils.checkDouble(
                    txtMatrizNormalizada5));
            entity.setMatrizNormalizada6(FacesUtils.checkDouble(
                    txtMatrizNormalizada6));
            entity.setMatrizNormalizada7(FacesUtils.checkDouble(
                    txtMatrizNormalizada7));
            entity.setMatrizNormalizada8(FacesUtils.checkDouble(
                    txtMatrizNormalizada8));
            entity.setMatrizNormalizada9(FacesUtils.checkDouble(
                    txtMatrizNormalizada9));
            entity.setRelacionConsistencia(FacesUtils.checkDouble(
                    txtRelacionConsistencia));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            entity.setVariable1(FacesUtils.checkDouble(txtVariable1));
            entity.setVariable10(FacesUtils.checkDouble(txtVariable10));
            entity.setVariable11(FacesUtils.checkDouble(txtVariable11));
            entity.setVariable12(FacesUtils.checkDouble(txtVariable12));
            entity.setVariable13(FacesUtils.checkDouble(txtVariable13));
            entity.setVariable14(FacesUtils.checkDouble(txtVariable14));
            entity.setVariable15(FacesUtils.checkDouble(txtVariable15));
            entity.setVariable16(FacesUtils.checkDouble(txtVariable16));
            entity.setVariable17(FacesUtils.checkDouble(txtVariable17));
            entity.setVariable18(FacesUtils.checkDouble(txtVariable18));
            entity.setVariable19(FacesUtils.checkDouble(txtVariable19));
            entity.setVariable2(FacesUtils.checkDouble(txtVariable2));
            entity.setVariable20(FacesUtils.checkDouble(txtVariable20));
            entity.setVariable3(FacesUtils.checkDouble(txtVariable3));
            entity.setVariable4(FacesUtils.checkDouble(txtVariable4));
            entity.setVariable5(FacesUtils.checkDouble(txtVariable5));
            entity.setVariable6(FacesUtils.checkDouble(txtVariable6));
            entity.setVariable7(FacesUtils.checkDouble(txtVariable7));
            entity.setVariable8(FacesUtils.checkDouble(txtVariable8));
            entity.setVariable9(FacesUtils.checkDouble(txtVariable9));
            entity.setVectorPromedio(FacesUtils.checkDouble(txtVectorPromedio));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            entity.setCriterioSeleccion((FacesUtils.checkLong(
                    txtCriterioSeleccionId_CriterioSeleccion) != null)
                ? businessDelegatorView.getCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtCriterioSeleccionId_CriterioSeleccion)) : null);
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            entity.setSubCriterioSeleccion((FacesUtils.checkLong(
                    txtSubCriterioSeleccionId_SubCriterioSeleccion) != null)
                ? businessDelegatorView.getSubCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtSubCriterioSeleccionId_SubCriterioSeleccion)) : null);
            businessDelegatorView.saveDatAnalisisJerarquicoSubcriterio(entity);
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
                Long datAnalisisJerarquicoSubcriterioId = new Long(selectedDatAnalisisJerarquicoSubcriterio.getDatAnalisisJerarquicoSubcriterioId());
                entity = businessDelegatorView.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId);
            }

            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setMatrizNormalizada1(FacesUtils.checkDouble(
                    txtMatrizNormalizada1));
            entity.setMatrizNormalizada10(FacesUtils.checkDouble(
                    txtMatrizNormalizada10));
            entity.setMatrizNormalizada11(FacesUtils.checkDouble(
                    txtMatrizNormalizada11));
            entity.setMatrizNormalizada12(FacesUtils.checkDouble(
                    txtMatrizNormalizada12));
            entity.setMatrizNormalizada13(FacesUtils.checkDouble(
                    txtMatrizNormalizada13));
            entity.setMatrizNormalizada14(FacesUtils.checkDouble(
                    txtMatrizNormalizada14));
            entity.setMatrizNormalizada15(FacesUtils.checkDouble(
                    txtMatrizNormalizada15));
            entity.setMatrizNormalizada16(FacesUtils.checkDouble(
                    txtMatrizNormalizada16));
            entity.setMatrizNormalizada17(FacesUtils.checkDouble(
                    txtMatrizNormalizada17));
            entity.setMatrizNormalizada18(FacesUtils.checkDouble(
                    txtMatrizNormalizada18));
            entity.setMatrizNormalizada19(FacesUtils.checkDouble(
                    txtMatrizNormalizada19));
            entity.setMatrizNormalizada2(FacesUtils.checkDouble(
                    txtMatrizNormalizada2));
            entity.setMatrizNormalizada20(FacesUtils.checkDouble(
                    txtMatrizNormalizada20));
            entity.setMatrizNormalizada3(FacesUtils.checkDouble(
                    txtMatrizNormalizada3));
            entity.setMatrizNormalizada4(FacesUtils.checkDouble(
                    txtMatrizNormalizada4));
            entity.setMatrizNormalizada5(FacesUtils.checkDouble(
                    txtMatrizNormalizada5));
            entity.setMatrizNormalizada6(FacesUtils.checkDouble(
                    txtMatrizNormalizada6));
            entity.setMatrizNormalizada7(FacesUtils.checkDouble(
                    txtMatrizNormalizada7));
            entity.setMatrizNormalizada8(FacesUtils.checkDouble(
                    txtMatrizNormalizada8));
            entity.setMatrizNormalizada9(FacesUtils.checkDouble(
                    txtMatrizNormalizada9));
            entity.setRelacionConsistencia(FacesUtils.checkDouble(
                    txtRelacionConsistencia));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(
                    txtUsuarioDigitacion));
            entity.setVariable1(FacesUtils.checkDouble(txtVariable1));
            entity.setVariable10(FacesUtils.checkDouble(txtVariable10));
            entity.setVariable11(FacesUtils.checkDouble(txtVariable11));
            entity.setVariable12(FacesUtils.checkDouble(txtVariable12));
            entity.setVariable13(FacesUtils.checkDouble(txtVariable13));
            entity.setVariable14(FacesUtils.checkDouble(txtVariable14));
            entity.setVariable15(FacesUtils.checkDouble(txtVariable15));
            entity.setVariable16(FacesUtils.checkDouble(txtVariable16));
            entity.setVariable17(FacesUtils.checkDouble(txtVariable17));
            entity.setVariable18(FacesUtils.checkDouble(txtVariable18));
            entity.setVariable19(FacesUtils.checkDouble(txtVariable19));
            entity.setVariable2(FacesUtils.checkDouble(txtVariable2));
            entity.setVariable20(FacesUtils.checkDouble(txtVariable20));
            entity.setVariable3(FacesUtils.checkDouble(txtVariable3));
            entity.setVariable4(FacesUtils.checkDouble(txtVariable4));
            entity.setVariable5(FacesUtils.checkDouble(txtVariable5));
            entity.setVariable6(FacesUtils.checkDouble(txtVariable6));
            entity.setVariable7(FacesUtils.checkDouble(txtVariable7));
            entity.setVariable8(FacesUtils.checkDouble(txtVariable8));
            entity.setVariable9(FacesUtils.checkDouble(txtVariable9));
            entity.setVectorPromedio(FacesUtils.checkDouble(txtVectorPromedio));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            entity.setCriterioSeleccion((FacesUtils.checkLong(
                    txtCriterioSeleccionId_CriterioSeleccion) != null)
                ? businessDelegatorView.getCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtCriterioSeleccionId_CriterioSeleccion)) : null);
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            entity.setSubCriterioSeleccion((FacesUtils.checkLong(
                    txtSubCriterioSeleccionId_SubCriterioSeleccion) != null)
                ? businessDelegatorView.getSubCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtSubCriterioSeleccionId_SubCriterioSeleccion)) : null);
            businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedDatAnalisisJerarquicoSubcriterio = (DatAnalisisJerarquicoSubcriterioDTO) (evt.getComponent()
                                                                                                 .getAttributes()
                                                                                                 .get("selectedDatAnalisisJerarquicoSubcriterio"));

            Long datAnalisisJerarquicoSubcriterioId = new Long(selectedDatAnalisisJerarquicoSubcriterio.getDatAnalisisJerarquicoSubcriterioId());
            entity = businessDelegatorView.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long datAnalisisJerarquicoSubcriterioId = FacesUtils.checkLong(txtDatAnalisisJerarquicoSubcriterioId);
            entity = businessDelegatorView.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteDatAnalisisJerarquicoSubcriterio(entity);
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

    public String action_modifyWitDTO(Long compania,
        Long datAnalisisJerarquicoSubcriterioId, String estado,
        Date fechaCreacion, Date fechaModificacion, Double matrizNormalizada1,
        Double matrizNormalizada10, Double matrizNormalizada11,
        Double matrizNormalizada12, Double matrizNormalizada13,
        Double matrizNormalizada14, Double matrizNormalizada15,
        Double matrizNormalizada16, Double matrizNormalizada17,
        Double matrizNormalizada18, Double matrizNormalizada19,
        Double matrizNormalizada2, Double matrizNormalizada20,
        Double matrizNormalizada3, Double matrizNormalizada4,
        Double matrizNormalizada5, Double matrizNormalizada6,
        Double matrizNormalizada7, Double matrizNormalizada8,
        Double matrizNormalizada9, Double relacionConsistencia,
        Long usuarioDigitacion, Double variable1, Double variable10,
        Double variable11, Double variable12, Double variable13,
        Double variable14, Double variable15, Double variable16,
        Double variable17, Double variable18, Double variable19,
        Double variable2, Double variable20, Double variable3,
        Double variable4, Double variable5, Double variable6, Double variable7,
        Double variable8, Double variable9, Double vectorPromedio,
        Long alternativaStaId_AlternativaSta,
        Long criterioSeleccionId_CriterioSeleccion, Long proyectoId_Proyecto,
        Long subCriterioSeleccionId_SubCriterioSeleccion)
        throws Exception {
        try {
            entity.setCompania(FacesUtils.checkLong(compania));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setMatrizNormalizada1(FacesUtils.checkDouble(
                    matrizNormalizada1));
            entity.setMatrizNormalizada10(FacesUtils.checkDouble(
                    matrizNormalizada10));
            entity.setMatrizNormalizada11(FacesUtils.checkDouble(
                    matrizNormalizada11));
            entity.setMatrizNormalizada12(FacesUtils.checkDouble(
                    matrizNormalizada12));
            entity.setMatrizNormalizada13(FacesUtils.checkDouble(
                    matrizNormalizada13));
            entity.setMatrizNormalizada14(FacesUtils.checkDouble(
                    matrizNormalizada14));
            entity.setMatrizNormalizada15(FacesUtils.checkDouble(
                    matrizNormalizada15));
            entity.setMatrizNormalizada16(FacesUtils.checkDouble(
                    matrizNormalizada16));
            entity.setMatrizNormalizada17(FacesUtils.checkDouble(
                    matrizNormalizada17));
            entity.setMatrizNormalizada18(FacesUtils.checkDouble(
                    matrizNormalizada18));
            entity.setMatrizNormalizada19(FacesUtils.checkDouble(
                    matrizNormalizada19));
            entity.setMatrizNormalizada2(FacesUtils.checkDouble(
                    matrizNormalizada2));
            entity.setMatrizNormalizada20(FacesUtils.checkDouble(
                    matrizNormalizada20));
            entity.setMatrizNormalizada3(FacesUtils.checkDouble(
                    matrizNormalizada3));
            entity.setMatrizNormalizada4(FacesUtils.checkDouble(
                    matrizNormalizada4));
            entity.setMatrizNormalizada5(FacesUtils.checkDouble(
                    matrizNormalizada5));
            entity.setMatrizNormalizada6(FacesUtils.checkDouble(
                    matrizNormalizada6));
            entity.setMatrizNormalizada7(FacesUtils.checkDouble(
                    matrizNormalizada7));
            entity.setMatrizNormalizada8(FacesUtils.checkDouble(
                    matrizNormalizada8));
            entity.setMatrizNormalizada9(FacesUtils.checkDouble(
                    matrizNormalizada9));
            entity.setRelacionConsistencia(FacesUtils.checkDouble(
                    relacionConsistencia));
            entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
            entity.setVariable1(FacesUtils.checkDouble(variable1));
            entity.setVariable10(FacesUtils.checkDouble(variable10));
            entity.setVariable11(FacesUtils.checkDouble(variable11));
            entity.setVariable12(FacesUtils.checkDouble(variable12));
            entity.setVariable13(FacesUtils.checkDouble(variable13));
            entity.setVariable14(FacesUtils.checkDouble(variable14));
            entity.setVariable15(FacesUtils.checkDouble(variable15));
            entity.setVariable16(FacesUtils.checkDouble(variable16));
            entity.setVariable17(FacesUtils.checkDouble(variable17));
            entity.setVariable18(FacesUtils.checkDouble(variable18));
            entity.setVariable19(FacesUtils.checkDouble(variable19));
            entity.setVariable2(FacesUtils.checkDouble(variable2));
            entity.setVariable20(FacesUtils.checkDouble(variable20));
            entity.setVariable3(FacesUtils.checkDouble(variable3));
            entity.setVariable4(FacesUtils.checkDouble(variable4));
            entity.setVariable5(FacesUtils.checkDouble(variable5));
            entity.setVariable6(FacesUtils.checkDouble(variable6));
            entity.setVariable7(FacesUtils.checkDouble(variable7));
            entity.setVariable8(FacesUtils.checkDouble(variable8));
            entity.setVariable9(FacesUtils.checkDouble(variable9));
            entity.setVectorPromedio(FacesUtils.checkDouble(vectorPromedio));
            businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("DatAnalisisJerarquicoSubcriterioView").requestRender();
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

    public InputText getTxtEstado() {
        return txtEstado;
    }

    public void setTxtEstado(InputText txtEstado) {
        this.txtEstado = txtEstado;
    }

    public InputText getTxtMatrizNormalizada1() {
        return txtMatrizNormalizada1;
    }

    public void setTxtMatrizNormalizada1(InputText txtMatrizNormalizada1) {
        this.txtMatrizNormalizada1 = txtMatrizNormalizada1;
    }

    public InputText getTxtMatrizNormalizada10() {
        return txtMatrizNormalizada10;
    }

    public void setTxtMatrizNormalizada10(InputText txtMatrizNormalizada10) {
        this.txtMatrizNormalizada10 = txtMatrizNormalizada10;
    }

    public InputText getTxtMatrizNormalizada11() {
        return txtMatrizNormalizada11;
    }

    public void setTxtMatrizNormalizada11(InputText txtMatrizNormalizada11) {
        this.txtMatrizNormalizada11 = txtMatrizNormalizada11;
    }

    public InputText getTxtMatrizNormalizada12() {
        return txtMatrizNormalizada12;
    }

    public void setTxtMatrizNormalizada12(InputText txtMatrizNormalizada12) {
        this.txtMatrizNormalizada12 = txtMatrizNormalizada12;
    }

    public InputText getTxtMatrizNormalizada13() {
        return txtMatrizNormalizada13;
    }

    public void setTxtMatrizNormalizada13(InputText txtMatrizNormalizada13) {
        this.txtMatrizNormalizada13 = txtMatrizNormalizada13;
    }

    public InputText getTxtMatrizNormalizada14() {
        return txtMatrizNormalizada14;
    }

    public void setTxtMatrizNormalizada14(InputText txtMatrizNormalizada14) {
        this.txtMatrizNormalizada14 = txtMatrizNormalizada14;
    }

    public InputText getTxtMatrizNormalizada15() {
        return txtMatrizNormalizada15;
    }

    public void setTxtMatrizNormalizada15(InputText txtMatrizNormalizada15) {
        this.txtMatrizNormalizada15 = txtMatrizNormalizada15;
    }

    public InputText getTxtMatrizNormalizada16() {
        return txtMatrizNormalizada16;
    }

    public void setTxtMatrizNormalizada16(InputText txtMatrizNormalizada16) {
        this.txtMatrizNormalizada16 = txtMatrizNormalizada16;
    }

    public InputText getTxtMatrizNormalizada17() {
        return txtMatrizNormalizada17;
    }

    public void setTxtMatrizNormalizada17(InputText txtMatrizNormalizada17) {
        this.txtMatrizNormalizada17 = txtMatrizNormalizada17;
    }

    public InputText getTxtMatrizNormalizada18() {
        return txtMatrizNormalizada18;
    }

    public void setTxtMatrizNormalizada18(InputText txtMatrizNormalizada18) {
        this.txtMatrizNormalizada18 = txtMatrizNormalizada18;
    }

    public InputText getTxtMatrizNormalizada19() {
        return txtMatrizNormalizada19;
    }

    public void setTxtMatrizNormalizada19(InputText txtMatrizNormalizada19) {
        this.txtMatrizNormalizada19 = txtMatrizNormalizada19;
    }

    public InputText getTxtMatrizNormalizada2() {
        return txtMatrizNormalizada2;
    }

    public void setTxtMatrizNormalizada2(InputText txtMatrizNormalizada2) {
        this.txtMatrizNormalizada2 = txtMatrizNormalizada2;
    }

    public InputText getTxtMatrizNormalizada20() {
        return txtMatrizNormalizada20;
    }

    public void setTxtMatrizNormalizada20(InputText txtMatrizNormalizada20) {
        this.txtMatrizNormalizada20 = txtMatrizNormalizada20;
    }

    public InputText getTxtMatrizNormalizada3() {
        return txtMatrizNormalizada3;
    }

    public void setTxtMatrizNormalizada3(InputText txtMatrizNormalizada3) {
        this.txtMatrizNormalizada3 = txtMatrizNormalizada3;
    }

    public InputText getTxtMatrizNormalizada4() {
        return txtMatrizNormalizada4;
    }

    public void setTxtMatrizNormalizada4(InputText txtMatrizNormalizada4) {
        this.txtMatrizNormalizada4 = txtMatrizNormalizada4;
    }

    public InputText getTxtMatrizNormalizada5() {
        return txtMatrizNormalizada5;
    }

    public void setTxtMatrizNormalizada5(InputText txtMatrizNormalizada5) {
        this.txtMatrizNormalizada5 = txtMatrizNormalizada5;
    }

    public InputText getTxtMatrizNormalizada6() {
        return txtMatrizNormalizada6;
    }

    public void setTxtMatrizNormalizada6(InputText txtMatrizNormalizada6) {
        this.txtMatrizNormalizada6 = txtMatrizNormalizada6;
    }

    public InputText getTxtMatrizNormalizada7() {
        return txtMatrizNormalizada7;
    }

    public void setTxtMatrizNormalizada7(InputText txtMatrizNormalizada7) {
        this.txtMatrizNormalizada7 = txtMatrizNormalizada7;
    }

    public InputText getTxtMatrizNormalizada8() {
        return txtMatrizNormalizada8;
    }

    public void setTxtMatrizNormalizada8(InputText txtMatrizNormalizada8) {
        this.txtMatrizNormalizada8 = txtMatrizNormalizada8;
    }

    public InputText getTxtMatrizNormalizada9() {
        return txtMatrizNormalizada9;
    }

    public void setTxtMatrizNormalizada9(InputText txtMatrizNormalizada9) {
        this.txtMatrizNormalizada9 = txtMatrizNormalizada9;
    }

    public InputText getTxtRelacionConsistencia() {
        return txtRelacionConsistencia;
    }

    public void setTxtRelacionConsistencia(InputText txtRelacionConsistencia) {
        this.txtRelacionConsistencia = txtRelacionConsistencia;
    }

    public InputText getTxtUsuarioDigitacion() {
        return txtUsuarioDigitacion;
    }

    public void setTxtUsuarioDigitacion(InputText txtUsuarioDigitacion) {
        this.txtUsuarioDigitacion = txtUsuarioDigitacion;
    }

    public InputText getTxtVariable1() {
        return txtVariable1;
    }

    public void setTxtVariable1(InputText txtVariable1) {
        this.txtVariable1 = txtVariable1;
    }

    public InputText getTxtVariable10() {
        return txtVariable10;
    }

    public void setTxtVariable10(InputText txtVariable10) {
        this.txtVariable10 = txtVariable10;
    }

    public InputText getTxtVariable11() {
        return txtVariable11;
    }

    public void setTxtVariable11(InputText txtVariable11) {
        this.txtVariable11 = txtVariable11;
    }

    public InputText getTxtVariable12() {
        return txtVariable12;
    }

    public void setTxtVariable12(InputText txtVariable12) {
        this.txtVariable12 = txtVariable12;
    }

    public InputText getTxtVariable13() {
        return txtVariable13;
    }

    public void setTxtVariable13(InputText txtVariable13) {
        this.txtVariable13 = txtVariable13;
    }

    public InputText getTxtVariable14() {
        return txtVariable14;
    }

    public void setTxtVariable14(InputText txtVariable14) {
        this.txtVariable14 = txtVariable14;
    }

    public InputText getTxtVariable15() {
        return txtVariable15;
    }

    public void setTxtVariable15(InputText txtVariable15) {
        this.txtVariable15 = txtVariable15;
    }

    public InputText getTxtVariable16() {
        return txtVariable16;
    }

    public void setTxtVariable16(InputText txtVariable16) {
        this.txtVariable16 = txtVariable16;
    }

    public InputText getTxtVariable17() {
        return txtVariable17;
    }

    public void setTxtVariable17(InputText txtVariable17) {
        this.txtVariable17 = txtVariable17;
    }

    public InputText getTxtVariable18() {
        return txtVariable18;
    }

    public void setTxtVariable18(InputText txtVariable18) {
        this.txtVariable18 = txtVariable18;
    }

    public InputText getTxtVariable19() {
        return txtVariable19;
    }

    public void setTxtVariable19(InputText txtVariable19) {
        this.txtVariable19 = txtVariable19;
    }

    public InputText getTxtVariable2() {
        return txtVariable2;
    }

    public void setTxtVariable2(InputText txtVariable2) {
        this.txtVariable2 = txtVariable2;
    }

    public InputText getTxtVariable20() {
        return txtVariable20;
    }

    public void setTxtVariable20(InputText txtVariable20) {
        this.txtVariable20 = txtVariable20;
    }

    public InputText getTxtVariable3() {
        return txtVariable3;
    }

    public void setTxtVariable3(InputText txtVariable3) {
        this.txtVariable3 = txtVariable3;
    }

    public InputText getTxtVariable4() {
        return txtVariable4;
    }

    public void setTxtVariable4(InputText txtVariable4) {
        this.txtVariable4 = txtVariable4;
    }

    public InputText getTxtVariable5() {
        return txtVariable5;
    }

    public void setTxtVariable5(InputText txtVariable5) {
        this.txtVariable5 = txtVariable5;
    }

    public InputText getTxtVariable6() {
        return txtVariable6;
    }

    public void setTxtVariable6(InputText txtVariable6) {
        this.txtVariable6 = txtVariable6;
    }

    public InputText getTxtVariable7() {
        return txtVariable7;
    }

    public void setTxtVariable7(InputText txtVariable7) {
        this.txtVariable7 = txtVariable7;
    }

    public InputText getTxtVariable8() {
        return txtVariable8;
    }

    public void setTxtVariable8(InputText txtVariable8) {
        this.txtVariable8 = txtVariable8;
    }

    public InputText getTxtVariable9() {
        return txtVariable9;
    }

    public void setTxtVariable9(InputText txtVariable9) {
        this.txtVariable9 = txtVariable9;
    }

    public InputText getTxtVectorPromedio() {
        return txtVectorPromedio;
    }

    public void setTxtVectorPromedio(InputText txtVectorPromedio) {
        this.txtVectorPromedio = txtVectorPromedio;
    }

    public InputText getTxtAlternativaStaId_AlternativaSta() {
        return txtAlternativaStaId_AlternativaSta;
    }

    public void setTxtAlternativaStaId_AlternativaSta(
        InputText txtAlternativaStaId_AlternativaSta) {
        this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
    }

    public InputText getTxtCriterioSeleccionId_CriterioSeleccion() {
        return txtCriterioSeleccionId_CriterioSeleccion;
    }

    public void setTxtCriterioSeleccionId_CriterioSeleccion(
        InputText txtCriterioSeleccionId_CriterioSeleccion) {
        this.txtCriterioSeleccionId_CriterioSeleccion = txtCriterioSeleccionId_CriterioSeleccion;
    }

    public InputText getTxtProyectoId_Proyecto() {
        return txtProyectoId_Proyecto;
    }

    public void setTxtProyectoId_Proyecto(InputText txtProyectoId_Proyecto) {
        this.txtProyectoId_Proyecto = txtProyectoId_Proyecto;
    }

    public InputText getTxtSubCriterioSeleccionId_SubCriterioSeleccion() {
        return txtSubCriterioSeleccionId_SubCriterioSeleccion;
    }

    public void setTxtSubCriterioSeleccionId_SubCriterioSeleccion(
        InputText txtSubCriterioSeleccionId_SubCriterioSeleccion) {
        this.txtSubCriterioSeleccionId_SubCriterioSeleccion = txtSubCriterioSeleccionId_SubCriterioSeleccion;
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

    public InputText getTxtDatAnalisisJerarquicoSubcriterioId() {
        return txtDatAnalisisJerarquicoSubcriterioId;
    }

    public void setTxtDatAnalisisJerarquicoSubcriterioId(
        InputText txtDatAnalisisJerarquicoSubcriterioId) {
        this.txtDatAnalisisJerarquicoSubcriterioId = txtDatAnalisisJerarquicoSubcriterioId;
    }

    public List<DatAnalisisJerarquicoSubcriterioDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataDatAnalisisJerarquicoSubcriterio();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<DatAnalisisJerarquicoSubcriterioDTO> datAnalisisJerarquicoSubcriterioDTO) {
        this.data = datAnalisisJerarquicoSubcriterioDTO;
    }

    public DatAnalisisJerarquicoSubcriterioDTO getSelectedDatAnalisisJerarquicoSubcriterio() {
        return selectedDatAnalisisJerarquicoSubcriterio;
    }

    public void setSelectedDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterioDTO datAnalisisJerarquicoSubcriterio) {
        this.selectedDatAnalisisJerarquicoSubcriterio = datAnalisisJerarquicoSubcriterio;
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
}
