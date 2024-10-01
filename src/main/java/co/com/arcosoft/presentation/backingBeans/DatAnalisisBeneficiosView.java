package co.com.arcosoft.presentation.backingBeans;



import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;

import org.primefaces.event.RowEditEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.DatAnalisisBeneficios;
import co.com.arcosoft.modelo.dto.DatAnalisisBeneficiosDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.utilities.FacesUtils;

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
public class DatAnalisisBeneficiosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisBeneficiosView.class);
    private InputText txtCompania;
    private InputText txtEstado;
    private InputText txtTotalBeneficios;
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
    private InputText txtVariable21;
    private InputText txtVariable22;
    private InputText txtVariable23;
    private InputText txtVariable24;
    private InputText txtVariable25;
    private InputText txtVariable26;
    private InputText txtVariable27;
    private InputText txtVariable28;
    private InputText txtVariable29;
    private InputText txtVariable3;
    private InputText txtVariable30;
    private InputText txtVariable4;
    private InputText txtVariable5;
    private InputText txtVariable6;
    private InputText txtVariable7;
    private InputText txtVariable8;
    private InputText txtVariable9;
    private InputText txtAlternativaStaId_AlternativaSta;
    private InputText txtListaBeneficiosId_ListaBeneficios;
    private InputText txtProyectoId_Proyecto;
    private InputText txtDatAnalisisBeneficiosId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<DatAnalisisBeneficiosDTO> data;
    private DatAnalisisBeneficiosDTO selectedDatAnalisisBeneficios;
    private DatAnalisisBeneficios entity;
    private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

    public DatAnalisisBeneficiosView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedDatAnalisisBeneficios = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedDatAnalisisBeneficios = null;

        if (txtCompania != null) {
            txtCompania.setValue(null);
            txtCompania.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue(null);
            txtEstado.setDisabled(true);
        }

        if (txtTotalBeneficios != null) {
            txtTotalBeneficios.setValue(null);
            txtTotalBeneficios.setDisabled(true);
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

        if (txtVariable21 != null) {
            txtVariable21.setValue(null);
            txtVariable21.setDisabled(true);
        }

        if (txtVariable22 != null) {
            txtVariable22.setValue(null);
            txtVariable22.setDisabled(true);
        }

        if (txtVariable23 != null) {
            txtVariable23.setValue(null);
            txtVariable23.setDisabled(true);
        }

        if (txtVariable24 != null) {
            txtVariable24.setValue(null);
            txtVariable24.setDisabled(true);
        }

        if (txtVariable25 != null) {
            txtVariable25.setValue(null);
            txtVariable25.setDisabled(true);
        }

        if (txtVariable26 != null) {
            txtVariable26.setValue(null);
            txtVariable26.setDisabled(true);
        }

        if (txtVariable27 != null) {
            txtVariable27.setValue(null);
            txtVariable27.setDisabled(true);
        }

        if (txtVariable28 != null) {
            txtVariable28.setValue(null);
            txtVariable28.setDisabled(true);
        }

        if (txtVariable29 != null) {
            txtVariable29.setValue(null);
            txtVariable29.setDisabled(true);
        }

        if (txtVariable3 != null) {
            txtVariable3.setValue(null);
            txtVariable3.setDisabled(true);
        }

        if (txtVariable30 != null) {
            txtVariable30.setValue(null);
            txtVariable30.setDisabled(true);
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

        if (txtAlternativaStaId_AlternativaSta != null) {
            txtAlternativaStaId_AlternativaSta.setValue(null);
            txtAlternativaStaId_AlternativaSta.setDisabled(true);
        }

        if (txtListaBeneficiosId_ListaBeneficios != null) {
            txtListaBeneficiosId_ListaBeneficios.setValue(null);
            txtListaBeneficiosId_ListaBeneficios.setDisabled(true);
        }

        if (txtProyectoId_Proyecto != null) {
            txtProyectoId_Proyecto.setValue(null);
            txtProyectoId_Proyecto.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtDatAnalisisBeneficiosId != null) {
            txtDatAnalisisBeneficiosId.setValue(null);
            txtDatAnalisisBeneficiosId.setDisabled(false);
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
            Long datAnalisisBeneficiosId = FacesUtils.checkLong(txtDatAnalisisBeneficiosId);
            entity = (datAnalisisBeneficiosId != null)
                ? businessDelegatorView.getDatAnalisisBeneficios(datAnalisisBeneficiosId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtCompania.setDisabled(false);
            txtEstado.setDisabled(false);
            txtTotalBeneficios.setDisabled(false);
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
            txtVariable21.setDisabled(false);
            txtVariable22.setDisabled(false);
            txtVariable23.setDisabled(false);
            txtVariable24.setDisabled(false);
            txtVariable25.setDisabled(false);
            txtVariable26.setDisabled(false);
            txtVariable27.setDisabled(false);
            txtVariable28.setDisabled(false);
            txtVariable29.setDisabled(false);
            txtVariable3.setDisabled(false);
            txtVariable30.setDisabled(false);
            txtVariable4.setDisabled(false);
            txtVariable5.setDisabled(false);
            txtVariable6.setDisabled(false);
            txtVariable7.setDisabled(false);
            txtVariable8.setDisabled(false);
            txtVariable9.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
            txtProyectoId_Proyecto.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtDatAnalisisBeneficiosId.setDisabled(false);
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
            txtTotalBeneficios.setValue(entity.getTotalBeneficios());
            txtTotalBeneficios.setDisabled(false);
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
            txtVariable21.setValue(entity.getVariable21());
            txtVariable21.setDisabled(false);
            txtVariable22.setValue(entity.getVariable22());
            txtVariable22.setDisabled(false);
            txtVariable23.setValue(entity.getVariable23());
            txtVariable23.setDisabled(false);
            txtVariable24.setValue(entity.getVariable24());
            txtVariable24.setDisabled(false);
            txtVariable25.setValue(entity.getVariable25());
            txtVariable25.setDisabled(false);
            txtVariable26.setValue(entity.getVariable26());
            txtVariable26.setDisabled(false);
            txtVariable27.setValue(entity.getVariable27());
            txtVariable27.setDisabled(false);
            txtVariable28.setValue(entity.getVariable28());
            txtVariable28.setDisabled(false);
            txtVariable29.setValue(entity.getVariable29());
            txtVariable29.setDisabled(false);
            txtVariable3.setValue(entity.getVariable3());
            txtVariable3.setDisabled(false);
            txtVariable30.setValue(entity.getVariable30());
            txtVariable30.setDisabled(false);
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
            txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta()
                                                              .getAlternativaStaId());
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtListaBeneficiosId_ListaBeneficios.setValue(entity.getListaBeneficios()
                                                                .getListaBeneficiosId());
            txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
            txtProyectoId_Proyecto.setValue(entity.getProyecto().getProyectoId());
            txtProyectoId_Proyecto.setDisabled(false);
            txtDatAnalisisBeneficiosId.setValue(entity.getDatAnalisisBeneficiosId());
            txtDatAnalisisBeneficiosId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedDatAnalisisBeneficios = (DatAnalisisBeneficiosDTO) (evt.getComponent()
                                                                       .getAttributes()
                                                                       .get("selectedDatAnalisisBeneficios"));
        txtCompania.setValue(selectedDatAnalisisBeneficios.getCompania());
        txtCompania.setDisabled(false);
        txtEstado.setValue(selectedDatAnalisisBeneficios.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedDatAnalisisBeneficios.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedDatAnalisisBeneficios.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtTotalBeneficios.setValue(selectedDatAnalisisBeneficios.getTotalBeneficios());
        txtTotalBeneficios.setDisabled(false);
        txtUsuarioDigitacion.setValue(selectedDatAnalisisBeneficios.getUsuarioDigitacion());
        txtUsuarioDigitacion.setDisabled(false);
        txtVariable1.setValue(selectedDatAnalisisBeneficios.getVariable1());
        txtVariable1.setDisabled(false);
        txtVariable10.setValue(selectedDatAnalisisBeneficios.getVariable10());
        txtVariable10.setDisabled(false);
        txtVariable11.setValue(selectedDatAnalisisBeneficios.getVariable11());
        txtVariable11.setDisabled(false);
        txtVariable12.setValue(selectedDatAnalisisBeneficios.getVariable12());
        txtVariable12.setDisabled(false);
        txtVariable13.setValue(selectedDatAnalisisBeneficios.getVariable13());
        txtVariable13.setDisabled(false);
        txtVariable14.setValue(selectedDatAnalisisBeneficios.getVariable14());
        txtVariable14.setDisabled(false);
        txtVariable15.setValue(selectedDatAnalisisBeneficios.getVariable15());
        txtVariable15.setDisabled(false);
        txtVariable16.setValue(selectedDatAnalisisBeneficios.getVariable16());
        txtVariable16.setDisabled(false);
        txtVariable17.setValue(selectedDatAnalisisBeneficios.getVariable17());
        txtVariable17.setDisabled(false);
        txtVariable18.setValue(selectedDatAnalisisBeneficios.getVariable18());
        txtVariable18.setDisabled(false);
        txtVariable19.setValue(selectedDatAnalisisBeneficios.getVariable19());
        txtVariable19.setDisabled(false);
        txtVariable2.setValue(selectedDatAnalisisBeneficios.getVariable2());
        txtVariable2.setDisabled(false);
        txtVariable20.setValue(selectedDatAnalisisBeneficios.getVariable20());
        txtVariable20.setDisabled(false);
        txtVariable21.setValue(selectedDatAnalisisBeneficios.getVariable21());
        txtVariable21.setDisabled(false);
        txtVariable22.setValue(selectedDatAnalisisBeneficios.getVariable22());
        txtVariable22.setDisabled(false);
        txtVariable23.setValue(selectedDatAnalisisBeneficios.getVariable23());
        txtVariable23.setDisabled(false);
        txtVariable24.setValue(selectedDatAnalisisBeneficios.getVariable24());
        txtVariable24.setDisabled(false);
        txtVariable25.setValue(selectedDatAnalisisBeneficios.getVariable25());
        txtVariable25.setDisabled(false);
        txtVariable26.setValue(selectedDatAnalisisBeneficios.getVariable26());
        txtVariable26.setDisabled(false);
        txtVariable27.setValue(selectedDatAnalisisBeneficios.getVariable27());
        txtVariable27.setDisabled(false);
        txtVariable28.setValue(selectedDatAnalisisBeneficios.getVariable28());
        txtVariable28.setDisabled(false);
        txtVariable29.setValue(selectedDatAnalisisBeneficios.getVariable29());
        txtVariable29.setDisabled(false);
        txtVariable3.setValue(selectedDatAnalisisBeneficios.getVariable3());
        txtVariable3.setDisabled(false);
        txtVariable30.setValue(selectedDatAnalisisBeneficios.getVariable30());
        txtVariable30.setDisabled(false);
        txtVariable4.setValue(selectedDatAnalisisBeneficios.getVariable4());
        txtVariable4.setDisabled(false);
        txtVariable5.setValue(selectedDatAnalisisBeneficios.getVariable5());
        txtVariable5.setDisabled(false);
        txtVariable6.setValue(selectedDatAnalisisBeneficios.getVariable6());
        txtVariable6.setDisabled(false);
        txtVariable7.setValue(selectedDatAnalisisBeneficios.getVariable7());
        txtVariable7.setDisabled(false);
        txtVariable8.setValue(selectedDatAnalisisBeneficios.getVariable8());
        txtVariable8.setDisabled(false);
        txtVariable9.setValue(selectedDatAnalisisBeneficios.getVariable9());
        txtVariable9.setDisabled(false);
        txtAlternativaStaId_AlternativaSta.setValue(selectedDatAnalisisBeneficios.getAlternativaStaId_AlternativaSta());
        txtAlternativaStaId_AlternativaSta.setDisabled(false);
        txtListaBeneficiosId_ListaBeneficios.setValue(selectedDatAnalisisBeneficios.getListaBeneficiosId_ListaBeneficios());
        txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
        txtProyectoId_Proyecto.setValue(selectedDatAnalisisBeneficios.getProyectoId_Proyecto());
        txtProyectoId_Proyecto.setDisabled(false);
        txtDatAnalisisBeneficiosId.setValue(selectedDatAnalisisBeneficios.getDatAnalisisBeneficiosId());
        txtDatAnalisisBeneficiosId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedDatAnalisisBeneficios == null) && (entity == null)) {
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
            entity = new DatAnalisisBeneficios();

            Long datAnalisisBeneficiosId = FacesUtils.checkLong(txtDatAnalisisBeneficiosId);

            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setDatAnalisisBeneficiosId(datAnalisisBeneficiosId);
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setTotalBeneficios(FacesUtils.checkDouble(txtTotalBeneficios));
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
            entity.setVariable21(FacesUtils.checkDouble(txtVariable21));
            entity.setVariable22(FacesUtils.checkDouble(txtVariable22));
            entity.setVariable23(FacesUtils.checkDouble(txtVariable23));
            entity.setVariable24(FacesUtils.checkDouble(txtVariable24));
            entity.setVariable25(FacesUtils.checkDouble(txtVariable25));
            entity.setVariable26(FacesUtils.checkDouble(txtVariable26));
            entity.setVariable27(FacesUtils.checkDouble(txtVariable27));
            entity.setVariable28(FacesUtils.checkDouble(txtVariable28));
            entity.setVariable29(FacesUtils.checkDouble(txtVariable29));
            entity.setVariable3(FacesUtils.checkDouble(txtVariable3));
            entity.setVariable30(FacesUtils.checkDouble(txtVariable30));
            entity.setVariable4(FacesUtils.checkDouble(txtVariable4));
            entity.setVariable5(FacesUtils.checkDouble(txtVariable5));
            entity.setVariable6(FacesUtils.checkDouble(txtVariable6));
            entity.setVariable7(FacesUtils.checkDouble(txtVariable7));
            entity.setVariable8(FacesUtils.checkDouble(txtVariable8));
            entity.setVariable9(FacesUtils.checkDouble(txtVariable9));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            entity.setListaBeneficios((FacesUtils.checkLong(
                    txtListaBeneficiosId_ListaBeneficios) != null)
                ? businessDelegatorView.getListaBeneficios(FacesUtils.checkLong(
                        txtListaBeneficiosId_ListaBeneficios)) : null);
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            businessDelegatorView.saveDatAnalisisBeneficios(entity);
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
                Long datAnalisisBeneficiosId = new Long(selectedDatAnalisisBeneficios.getDatAnalisisBeneficiosId());
                entity = businessDelegatorView.getDatAnalisisBeneficios(datAnalisisBeneficiosId);
            }

            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setTotalBeneficios(FacesUtils.checkDouble(txtTotalBeneficios));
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
            entity.setVariable21(FacesUtils.checkDouble(txtVariable21));
            entity.setVariable22(FacesUtils.checkDouble(txtVariable22));
            entity.setVariable23(FacesUtils.checkDouble(txtVariable23));
            entity.setVariable24(FacesUtils.checkDouble(txtVariable24));
            entity.setVariable25(FacesUtils.checkDouble(txtVariable25));
            entity.setVariable26(FacesUtils.checkDouble(txtVariable26));
            entity.setVariable27(FacesUtils.checkDouble(txtVariable27));
            entity.setVariable28(FacesUtils.checkDouble(txtVariable28));
            entity.setVariable29(FacesUtils.checkDouble(txtVariable29));
            entity.setVariable3(FacesUtils.checkDouble(txtVariable3));
            entity.setVariable30(FacesUtils.checkDouble(txtVariable30));
            entity.setVariable4(FacesUtils.checkDouble(txtVariable4));
            entity.setVariable5(FacesUtils.checkDouble(txtVariable5));
            entity.setVariable6(FacesUtils.checkDouble(txtVariable6));
            entity.setVariable7(FacesUtils.checkDouble(txtVariable7));
            entity.setVariable8(FacesUtils.checkDouble(txtVariable8));
            entity.setVariable9(FacesUtils.checkDouble(txtVariable9));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            entity.setListaBeneficios((FacesUtils.checkLong(
                    txtListaBeneficiosId_ListaBeneficios) != null)
                ? businessDelegatorView.getListaBeneficios(FacesUtils.checkLong(
                        txtListaBeneficiosId_ListaBeneficios)) : null);
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            businessDelegatorView.updateDatAnalisisBeneficios(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedDatAnalisisBeneficios = (DatAnalisisBeneficiosDTO) (evt.getComponent()
                                                                           .getAttributes()
                                                                           .get("selectedDatAnalisisBeneficios"));

            Long datAnalisisBeneficiosId = new Long(selectedDatAnalisisBeneficios.getDatAnalisisBeneficiosId());
            entity = businessDelegatorView.getDatAnalisisBeneficios(datAnalisisBeneficiosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long datAnalisisBeneficiosId = FacesUtils.checkLong(txtDatAnalisisBeneficiosId);
            entity = businessDelegatorView.getDatAnalisisBeneficios(datAnalisisBeneficiosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteDatAnalisisBeneficios(entity);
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
        Long datAnalisisBeneficiosId, String estado, Date fechaCreacion,
        Date fechaModificacion, Double totalBeneficios, Long usuarioDigitacion,
        Double variable1, Double variable10, Double variable11,
        Double variable12, Double variable13, Double variable14,
        Double variable15, Double variable16, Double variable17,
        Double variable18, Double variable19, Double variable2,
        Double variable20, Double variable21, Double variable22,
        Double variable23, Double variable24, Double variable25,
        Double variable26, Double variable27, Double variable28,
        Double variable29, Double variable3, Double variable30,
        Double variable4, Double variable5, Double variable6, Double variable7,
        Double variable8, Double variable9,
        Long alternativaStaId_AlternativaSta,
        Long listaBeneficiosId_ListaBeneficios, Long proyectoId_Proyecto)
        throws Exception {
        try {
            entity.setCompania(FacesUtils.checkLong(compania));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setTotalBeneficios(FacesUtils.checkDouble(totalBeneficios));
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
            entity.setVariable21(FacesUtils.checkDouble(variable21));
            entity.setVariable22(FacesUtils.checkDouble(variable22));
            entity.setVariable23(FacesUtils.checkDouble(variable23));
            entity.setVariable24(FacesUtils.checkDouble(variable24));
            entity.setVariable25(FacesUtils.checkDouble(variable25));
            entity.setVariable26(FacesUtils.checkDouble(variable26));
            entity.setVariable27(FacesUtils.checkDouble(variable27));
            entity.setVariable28(FacesUtils.checkDouble(variable28));
            entity.setVariable29(FacesUtils.checkDouble(variable29));
            entity.setVariable3(FacesUtils.checkDouble(variable3));
            entity.setVariable30(FacesUtils.checkDouble(variable30));
            entity.setVariable4(FacesUtils.checkDouble(variable4));
            entity.setVariable5(FacesUtils.checkDouble(variable5));
            entity.setVariable6(FacesUtils.checkDouble(variable6));
            entity.setVariable7(FacesUtils.checkDouble(variable7));
            entity.setVariable8(FacesUtils.checkDouble(variable8));
            entity.setVariable9(FacesUtils.checkDouble(variable9));
            businessDelegatorView.updateDatAnalisisBeneficios(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("DatAnalisisBeneficiosView").requestRender();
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

    public InputText getTxtTotalBeneficios() {
        return txtTotalBeneficios;
    }

    public void setTxtTotalBeneficios(InputText txtTotalBeneficios) {
        this.txtTotalBeneficios = txtTotalBeneficios;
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

    public InputText getTxtVariable21() {
        return txtVariable21;
    }

    public void setTxtVariable21(InputText txtVariable21) {
        this.txtVariable21 = txtVariable21;
    }

    public InputText getTxtVariable22() {
        return txtVariable22;
    }

    public void setTxtVariable22(InputText txtVariable22) {
        this.txtVariable22 = txtVariable22;
    }

    public InputText getTxtVariable23() {
        return txtVariable23;
    }

    public void setTxtVariable23(InputText txtVariable23) {
        this.txtVariable23 = txtVariable23;
    }

    public InputText getTxtVariable24() {
        return txtVariable24;
    }

    public void setTxtVariable24(InputText txtVariable24) {
        this.txtVariable24 = txtVariable24;
    }

    public InputText getTxtVariable25() {
        return txtVariable25;
    }

    public void setTxtVariable25(InputText txtVariable25) {
        this.txtVariable25 = txtVariable25;
    }

    public InputText getTxtVariable26() {
        return txtVariable26;
    }

    public void setTxtVariable26(InputText txtVariable26) {
        this.txtVariable26 = txtVariable26;
    }

    public InputText getTxtVariable27() {
        return txtVariable27;
    }

    public void setTxtVariable27(InputText txtVariable27) {
        this.txtVariable27 = txtVariable27;
    }

    public InputText getTxtVariable28() {
        return txtVariable28;
    }

    public void setTxtVariable28(InputText txtVariable28) {
        this.txtVariable28 = txtVariable28;
    }

    public InputText getTxtVariable29() {
        return txtVariable29;
    }

    public void setTxtVariable29(InputText txtVariable29) {
        this.txtVariable29 = txtVariable29;
    }

    public InputText getTxtVariable3() {
        return txtVariable3;
    }

    public void setTxtVariable3(InputText txtVariable3) {
        this.txtVariable3 = txtVariable3;
    }

    public InputText getTxtVariable30() {
        return txtVariable30;
    }

    public void setTxtVariable30(InputText txtVariable30) {
        this.txtVariable30 = txtVariable30;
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

    public InputText getTxtAlternativaStaId_AlternativaSta() {
        return txtAlternativaStaId_AlternativaSta;
    }

    public void setTxtAlternativaStaId_AlternativaSta(
        InputText txtAlternativaStaId_AlternativaSta) {
        this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
    }

    public InputText getTxtListaBeneficiosId_ListaBeneficios() {
        return txtListaBeneficiosId_ListaBeneficios;
    }

    public void setTxtListaBeneficiosId_ListaBeneficios(
        InputText txtListaBeneficiosId_ListaBeneficios) {
        this.txtListaBeneficiosId_ListaBeneficios = txtListaBeneficiosId_ListaBeneficios;
    }

    public InputText getTxtProyectoId_Proyecto() {
        return txtProyectoId_Proyecto;
    }

    public void setTxtProyectoId_Proyecto(InputText txtProyectoId_Proyecto) {
        this.txtProyectoId_Proyecto = txtProyectoId_Proyecto;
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

    public InputText getTxtDatAnalisisBeneficiosId() {
        return txtDatAnalisisBeneficiosId;
    }

    public void setTxtDatAnalisisBeneficiosId(
        InputText txtDatAnalisisBeneficiosId) {
        this.txtDatAnalisisBeneficiosId = txtDatAnalisisBeneficiosId;
    }

    public List<DatAnalisisBeneficiosDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataDatAnalisisBeneficios();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<DatAnalisisBeneficiosDTO> datAnalisisBeneficiosDTO) {
        this.data = datAnalisisBeneficiosDTO;
    }

    public DatAnalisisBeneficiosDTO getSelectedDatAnalisisBeneficios() {
        return selectedDatAnalisisBeneficios;
    }

    public void setSelectedDatAnalisisBeneficios(
        DatAnalisisBeneficiosDTO datAnalisisBeneficios) {
        this.selectedDatAnalisisBeneficios = datAnalisisBeneficios;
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
