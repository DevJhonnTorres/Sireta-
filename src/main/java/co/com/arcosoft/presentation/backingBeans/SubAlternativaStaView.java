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
import co.com.arcosoft.modelo.GroupMembers;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.CriterioSeleccion;
import co.com.arcosoft.exceptions.ZMessManager;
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
public class SubAlternativaStaView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaStaView.class);
    private InputText txtAnioBase;
    private InputText txtAnioProyeccion;
    private InputText txtAreaDeInfiltracion;
    private InputText txtAreaDeInfiltracionProy;
    private InputText txtCargaDbo5;
    private InputText txtCargaDbo5Proy;
    private InputText txtCargaDqo;
    private InputText txtCargaDqoProy;
    private InputText txtCargaSst;
    private InputText txtCargaSstProy;
    private InputText txtCaudalDeInfiltracion;
    private InputText txtCaudalDeInfiltracionProy;
    private InputText txtCaudalMaximo;
    private InputText txtCaudalMaximoProy;
    private InputText txtCaudalMedioDiario;
    private InputText txtCaudalMedioDiarioProy;
    private InputText txtCaudalNoResidencial;
    private InputText txtCaudalNoResidencialProy;
    private InputText txtCaudalonDeAguaResidencialDomestica;
    private InputText txtCaudalonDeAguaResidencialDomesticaProy;
    private InputText txtCodigo;
    private InputText txtCoeficienteDeInfiltracion;
    private InputText txtCoeficienteDeInfiltracionProy;
    private InputText txtCoeficonDeRetorno;
    private InputText txtCoeficonDeRetornoProy;
    private InputText txtCostoInversionAlcantarillado;
    private InputText txtCostoInversionPtar;
    private InputText txtCostoOM;
    private InputText txtDbo;
    private InputText txtDboProy;
    private InputText txtDescripcion;
    private InputText txtDotacionNeta;
    private InputText txtDotacionNetaProy;
    private InputText txtDqo;
    private InputText txtDqoProy;
    private InputText txtEstado;
    private InputText txtFactorMayoracionDiario;
    private InputText txtFactorMayoracionDiarioProy;
    private InputText txtInfoAdicional;
    private InputText txtInfoAdicional2;
    private InputText txtNombre;
    private InputText txtPoblacionProy;
    private InputText txtSst;
    private InputText txtSstProy;
    private InputText txtTotalCostoInversion;
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtAlternativaStaId_AlternativaSta;
    private InputText txtSubAlternativaStaId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<SubAlternativaStaDTO> data;
    private SubAlternativaStaDTO selectedSubAlternativaSta;
    private SubAlternativaSta entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;



    public SubAlternativaStaView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedSubAlternativaSta = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedSubAlternativaSta = null;

        if (txtAnioBase != null) {
            txtAnioBase.setValue(null);
            txtAnioBase.setDisabled(true);
        }

        if (txtAnioProyeccion != null) {
            txtAnioProyeccion.setValue(null);
            txtAnioProyeccion.setDisabled(true);
        }

        if (txtAreaDeInfiltracion != null) {
            txtAreaDeInfiltracion.setValue(null);
            txtAreaDeInfiltracion.setDisabled(true);
        }

        if (txtAreaDeInfiltracionProy != null) {
            txtAreaDeInfiltracionProy.setValue(null);
            txtAreaDeInfiltracionProy.setDisabled(true);
        }

        if (txtCargaDbo5 != null) {
            txtCargaDbo5.setValue(null);
            txtCargaDbo5.setDisabled(true);
        }

        if (txtCargaDbo5Proy != null) {
            txtCargaDbo5Proy.setValue(null);
            txtCargaDbo5Proy.setDisabled(true);
        }

        if (txtCargaDqo != null) {
            txtCargaDqo.setValue(null);
            txtCargaDqo.setDisabled(true);
        }

        if (txtCargaDqoProy != null) {
            txtCargaDqoProy.setValue(null);
            txtCargaDqoProy.setDisabled(true);
        }

        if (txtCargaSst != null) {
            txtCargaSst.setValue(null);
            txtCargaSst.setDisabled(true);
        }

        if (txtCargaSstProy != null) {
            txtCargaSstProy.setValue(null);
            txtCargaSstProy.setDisabled(true);
        }

        if (txtCaudalDeInfiltracion != null) {
            txtCaudalDeInfiltracion.setValue(null);
            txtCaudalDeInfiltracion.setDisabled(true);
        }

        if (txtCaudalDeInfiltracionProy != null) {
            txtCaudalDeInfiltracionProy.setValue(null);
            txtCaudalDeInfiltracionProy.setDisabled(true);
        }

        if (txtCaudalMaximo != null) {
            txtCaudalMaximo.setValue(null);
            txtCaudalMaximo.setDisabled(true);
        }

        if (txtCaudalMaximoProy != null) {
            txtCaudalMaximoProy.setValue(null);
            txtCaudalMaximoProy.setDisabled(true);
        }

        if (txtCaudalMedioDiario != null) {
            txtCaudalMedioDiario.setValue(null);
            txtCaudalMedioDiario.setDisabled(true);
        }

        if (txtCaudalMedioDiarioProy != null) {
            txtCaudalMedioDiarioProy.setValue(null);
            txtCaudalMedioDiarioProy.setDisabled(true);
        }

        if (txtCaudalNoResidencial != null) {
            txtCaudalNoResidencial.setValue(null);
            txtCaudalNoResidencial.setDisabled(true);
        }

        if (txtCaudalNoResidencialProy != null) {
            txtCaudalNoResidencialProy.setValue(null);
            txtCaudalNoResidencialProy.setDisabled(true);
        }

        if (txtCaudalonDeAguaResidencialDomestica != null) {
            txtCaudalonDeAguaResidencialDomestica.setValue(null);
            txtCaudalonDeAguaResidencialDomestica.setDisabled(true);
        }

        if (txtCaudalonDeAguaResidencialDomesticaProy != null) {
            txtCaudalonDeAguaResidencialDomesticaProy.setValue(null);
            txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(true);
        }

        if (txtCodigo != null) {
            txtCodigo.setValue(null);
            txtCodigo.setDisabled(true);
        }

        if (txtCoeficienteDeInfiltracion != null) {
            txtCoeficienteDeInfiltracion.setValue(null);
            txtCoeficienteDeInfiltracion.setDisabled(true);
        }

        if (txtCoeficienteDeInfiltracionProy != null) {
            txtCoeficienteDeInfiltracionProy.setValue(null);
            txtCoeficienteDeInfiltracionProy.setDisabled(true);
        }

        if (txtCoeficonDeRetorno != null) {
            txtCoeficonDeRetorno.setValue(null);
            txtCoeficonDeRetorno.setDisabled(true);
        }

        if (txtCoeficonDeRetornoProy != null) {
            txtCoeficonDeRetornoProy.setValue(null);
            txtCoeficonDeRetornoProy.setDisabled(true);
        }

        if (txtCostoInversionAlcantarillado != null) {
            txtCostoInversionAlcantarillado.setValue(null);
            txtCostoInversionAlcantarillado.setDisabled(true);
        }

        if (txtCostoInversionPtar != null) {
            txtCostoInversionPtar.setValue(null);
            txtCostoInversionPtar.setDisabled(true);
        }

        if (txtCostoOM != null) {
            txtCostoOM.setValue(null);
            txtCostoOM.setDisabled(true);
        }

        if (txtDbo != null) {
            txtDbo.setValue(null);
            txtDbo.setDisabled(true);
        }

        if (txtDboProy != null) {
            txtDboProy.setValue(null);
            txtDboProy.setDisabled(true);
        }

        if (txtDescripcion != null) {
            txtDescripcion.setValue(null);
            txtDescripcion.setDisabled(true);
        }

        if (txtDotacionNeta != null) {
            txtDotacionNeta.setValue(null);
            txtDotacionNeta.setDisabled(true);
        }

        if (txtDotacionNetaProy != null) {
            txtDotacionNetaProy.setValue(null);
            txtDotacionNetaProy.setDisabled(true);
        }

        if (txtDqo != null) {
            txtDqo.setValue(null);
            txtDqo.setDisabled(true);
        }

        if (txtDqoProy != null) {
            txtDqoProy.setValue(null);
            txtDqoProy.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue(null);
            txtEstado.setDisabled(true);
        }

        if (txtFactorMayoracionDiario != null) {
            txtFactorMayoracionDiario.setValue(null);
            txtFactorMayoracionDiario.setDisabled(true);
        }

        if (txtFactorMayoracionDiarioProy != null) {
            txtFactorMayoracionDiarioProy.setValue(null);
            txtFactorMayoracionDiarioProy.setDisabled(true);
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

        if (txtPoblacionProy != null) {
            txtPoblacionProy.setValue(null);
            txtPoblacionProy.setDisabled(true);
        }

        if (txtSst != null) {
            txtSst.setValue(null);
            txtSst.setDisabled(true);
        }

        if (txtSstProy != null) {
            txtSstProy.setValue(null);
            txtSstProy.setDisabled(true);
        }

        if (txtTotalCostoInversion != null) {
            txtTotalCostoInversion.setValue(null);
            txtTotalCostoInversion.setDisabled(true);
        }

        if (txtUsuarioCreacion != null) {
            txtUsuarioCreacion.setValue(null);
            txtUsuarioCreacion.setDisabled(true);
        }

        if (txtUsuarioModificacion != null) {
            txtUsuarioModificacion.setValue(null);
            txtUsuarioModificacion.setDisabled(true);
        }

        if (txtAlternativaStaId_AlternativaSta != null) {
            txtAlternativaStaId_AlternativaSta.setValue(null);
            txtAlternativaStaId_AlternativaSta.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtSubAlternativaStaId != null) {
            txtSubAlternativaStaId.setValue(null);
            txtSubAlternativaStaId.setDisabled(false);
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
            Long subAlternativaStaId = FacesUtils.checkLong(txtSubAlternativaStaId);
            entity = (subAlternativaStaId != null)
                ? businessDelegatorView.getSubAlternativaSta(subAlternativaStaId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtAnioBase.setDisabled(false);
            txtAnioProyeccion.setDisabled(false);
            txtAreaDeInfiltracion.setDisabled(false);
            txtAreaDeInfiltracionProy.setDisabled(false);
            txtCargaDbo5.setDisabled(false);
            txtCargaDbo5Proy.setDisabled(false);
            txtCargaDqo.setDisabled(false);
            txtCargaDqoProy.setDisabled(false);
            txtCargaSst.setDisabled(false);
            txtCargaSstProy.setDisabled(false);
            txtCaudalDeInfiltracion.setDisabled(false);
            txtCaudalDeInfiltracionProy.setDisabled(false);
            txtCaudalMaximo.setDisabled(false);
            txtCaudalMaximoProy.setDisabled(false);
            txtCaudalMedioDiario.setDisabled(false);
            txtCaudalMedioDiarioProy.setDisabled(false);
            txtCaudalNoResidencial.setDisabled(false);
            txtCaudalNoResidencialProy.setDisabled(false);
            txtCaudalonDeAguaResidencialDomestica.setDisabled(false);
            txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(false);
            txtCodigo.setDisabled(false);
            txtCoeficienteDeInfiltracion.setDisabled(false);
            txtCoeficienteDeInfiltracionProy.setDisabled(false);
            txtCoeficonDeRetorno.setDisabled(false);
            txtCoeficonDeRetornoProy.setDisabled(false);
            txtCostoInversionAlcantarillado.setDisabled(false);
            txtCostoInversionPtar.setDisabled(false);
            txtCostoOM.setDisabled(false);
            txtDbo.setDisabled(false);
            txtDboProy.setDisabled(false);
            txtDescripcion.setDisabled(false);
            txtDotacionNeta.setDisabled(false);
            txtDotacionNetaProy.setDisabled(false);
            txtDqo.setDisabled(false);
            txtDqoProy.setDisabled(false);
            txtEstado.setDisabled(false);
            txtFactorMayoracionDiario.setDisabled(false);
            txtFactorMayoracionDiarioProy.setDisabled(false);
            txtInfoAdicional.setDisabled(false);
            txtInfoAdicional2.setDisabled(false);
            txtNombre.setDisabled(false);
            txtPoblacionProy.setDisabled(false);
            txtSst.setDisabled(false);
            txtSstProy.setDisabled(false);
            txtTotalCostoInversion.setDisabled(false);
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtSubAlternativaStaId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtAnioBase.setValue(entity.getAnioBase());
            txtAnioBase.setDisabled(false);
            txtAnioProyeccion.setValue(entity.getAnioProyeccion());
            txtAnioProyeccion.setDisabled(false);
            txtAreaDeInfiltracion.setValue(entity.getAreaDeInfiltracion());
            txtAreaDeInfiltracion.setDisabled(false);
            txtAreaDeInfiltracionProy.setValue(entity.getAreaDeInfiltracionProy());
            txtAreaDeInfiltracionProy.setDisabled(false);
            txtCargaDbo5.setValue(entity.getCargaDbo5());
            txtCargaDbo5.setDisabled(false);
            txtCargaDbo5Proy.setValue(entity.getCargaDbo5Proy());
            txtCargaDbo5Proy.setDisabled(false);
            txtCargaDqo.setValue(entity.getCargaDqo());
            txtCargaDqo.setDisabled(false);
            txtCargaDqoProy.setValue(entity.getCargaDqoProy());
            txtCargaDqoProy.setDisabled(false);
            txtCargaSst.setValue(entity.getCargaSst());
            txtCargaSst.setDisabled(false);
            txtCargaSstProy.setValue(entity.getCargaSstProy());
            txtCargaSstProy.setDisabled(false);
            txtCaudalDeInfiltracion.setValue(entity.getCaudalDeInfiltracion());
            txtCaudalDeInfiltracion.setDisabled(false);
            txtCaudalDeInfiltracionProy.setValue(entity.getCaudalDeInfiltracionProy());
            txtCaudalDeInfiltracionProy.setDisabled(false);
            txtCaudalMaximo.setValue(entity.getCaudalMaximo());
            txtCaudalMaximo.setDisabled(false);
            txtCaudalMaximoProy.setValue(entity.getCaudalMaximoProy());
            txtCaudalMaximoProy.setDisabled(false);
            txtCaudalMedioDiario.setValue(entity.getCaudalMedioDiario());
            txtCaudalMedioDiario.setDisabled(false);
            txtCaudalMedioDiarioProy.setValue(entity.getCaudalMedioDiarioProy());
            txtCaudalMedioDiarioProy.setDisabled(false);
            txtCaudalNoResidencial.setValue(entity.getCaudalNoResidencial());
            txtCaudalNoResidencial.setDisabled(false);
            txtCaudalNoResidencialProy.setValue(entity.getCaudalNoResidencialProy());
            txtCaudalNoResidencialProy.setDisabled(false);
            txtCaudalonDeAguaResidencialDomestica.setValue(entity.getCaudalonDeAguaResidencialDomestica());
            txtCaudalonDeAguaResidencialDomestica.setDisabled(false);
            txtCaudalonDeAguaResidencialDomesticaProy.setValue(entity.getCaudalonDeAguaResidencialDomesticaProy());
            txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(false);
            txtCodigo.setValue(entity.getCodigo());
            txtCodigo.setDisabled(false);
            txtCoeficienteDeInfiltracion.setValue(entity.getCoeficienteDeInfiltracion());
            txtCoeficienteDeInfiltracion.setDisabled(false);
            txtCoeficienteDeInfiltracionProy.setValue(entity.getCoeficienteDeInfiltracionProy());
            txtCoeficienteDeInfiltracionProy.setDisabled(false);
            txtCoeficonDeRetorno.setValue(entity.getCoeficonDeRetorno());
            txtCoeficonDeRetorno.setDisabled(false);
            txtCoeficonDeRetornoProy.setValue(entity.getCoeficonDeRetornoProy());
            txtCoeficonDeRetornoProy.setDisabled(false);
            txtCostoInversionAlcantarillado.setValue(entity.getCostoInversionAlcantarillado());
            txtCostoInversionAlcantarillado.setDisabled(false);
            txtCostoInversionPtar.setValue(entity.getCostoInversionPtar());
            txtCostoInversionPtar.setDisabled(false);
            txtCostoOM.setValue(entity.getCostoOM());
            txtCostoOM.setDisabled(false);
            txtDbo.setValue(entity.getDbo());
            txtDbo.setDisabled(false);
            txtDboProy.setValue(entity.getDboProy());
            txtDboProy.setDisabled(false);
            txtDescripcion.setValue(entity.getDescripcion());
            txtDescripcion.setDisabled(false);
            txtDotacionNeta.setValue(entity.getDotacionNeta());
            txtDotacionNeta.setDisabled(false);
            txtDotacionNetaProy.setValue(entity.getDotacionNetaProy());
            txtDotacionNetaProy.setDisabled(false);
            txtDqo.setValue(entity.getDqo());
            txtDqo.setDisabled(false);
            txtDqoProy.setValue(entity.getDqoProy());
            txtDqoProy.setDisabled(false);
            txtEstado.setValue(entity.getEstado());
            txtEstado.setDisabled(false);
            txtFactorMayoracionDiario.setValue(entity.getFactorMayoracionDiario());
            txtFactorMayoracionDiario.setDisabled(false);
            txtFactorMayoracionDiarioProy.setValue(entity.getFactorMayoracionDiarioProy());
            txtFactorMayoracionDiarioProy.setDisabled(false);
            txtFechaCreacion.setValue(entity.getFechaCreacion());
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setValue(entity.getFechaModificacion());
            txtFechaModificacion.setDisabled(false);
            txtInfoAdicional.setValue(entity.getInfoAdicional());
            txtInfoAdicional.setDisabled(false);
            txtInfoAdicional2.setValue(entity.getInfoAdicional2());
            txtInfoAdicional2.setDisabled(false);
            txtNombre.setValue(entity.getNombre());
            txtNombre.setDisabled(false);
            txtPoblacionProy.setValue(entity.getPoblacionProy());
            txtPoblacionProy.setDisabled(false);
            txtSst.setValue(entity.getSst());
            txtSst.setDisabled(false);
            txtSstProy.setValue(entity.getSstProy());
            txtSstProy.setDisabled(false);
            txtTotalCostoInversion.setValue(entity.getTotalCostoInversion());
            txtTotalCostoInversion.setDisabled(false);
            txtUsuarioCreacion.setValue(entity.getUsuarioCreacion());
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setValue(entity.getUsuarioModificacion());
            txtUsuarioModificacion.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta()
                                                              .getAlternativaStaId());
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtSubAlternativaStaId.setValue(entity.getSubAlternativaStaId());
            txtSubAlternativaStaId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedSubAlternativaSta = (SubAlternativaStaDTO) (evt.getComponent()
                                                               .getAttributes()
                                                               .get("selectedSubAlternativaSta"));
        txtAnioBase.setValue(selectedSubAlternativaSta.getAnioBase());
        txtAnioBase.setDisabled(false);
        txtAnioProyeccion.setValue(selectedSubAlternativaSta.getAnioProyeccion());
        txtAnioProyeccion.setDisabled(false);
        txtAreaDeInfiltracion.setValue(selectedSubAlternativaSta.getAreaDeInfiltracion());
        txtAreaDeInfiltracion.setDisabled(false);
        txtAreaDeInfiltracionProy.setValue(selectedSubAlternativaSta.getAreaDeInfiltracionProy());
        txtAreaDeInfiltracionProy.setDisabled(false);
        txtCargaDbo5.setValue(selectedSubAlternativaSta.getCargaDbo5());
        txtCargaDbo5.setDisabled(false);
        txtCargaDbo5Proy.setValue(selectedSubAlternativaSta.getCargaDbo5Proy());
        txtCargaDbo5Proy.setDisabled(false);
        txtCargaDqo.setValue(selectedSubAlternativaSta.getCargaDqo());
        txtCargaDqo.setDisabled(false);
        txtCargaDqoProy.setValue(selectedSubAlternativaSta.getCargaDqoProy());
        txtCargaDqoProy.setDisabled(false);
        txtCargaSst.setValue(selectedSubAlternativaSta.getCargaSst());
        txtCargaSst.setDisabled(false);
        txtCargaSstProy.setValue(selectedSubAlternativaSta.getCargaSstProy());
        txtCargaSstProy.setDisabled(false);
        txtCaudalDeInfiltracion.setValue(selectedSubAlternativaSta.getCaudalDeInfiltracion());
        txtCaudalDeInfiltracion.setDisabled(false);
        txtCaudalDeInfiltracionProy.setValue(selectedSubAlternativaSta.getCaudalDeInfiltracionProy());
        txtCaudalDeInfiltracionProy.setDisabled(false);
        txtCaudalMaximo.setValue(selectedSubAlternativaSta.getCaudalMaximo());
        txtCaudalMaximo.setDisabled(false);
        txtCaudalMaximoProy.setValue(selectedSubAlternativaSta.getCaudalMaximoProy());
        txtCaudalMaximoProy.setDisabled(false);
        txtCaudalMedioDiario.setValue(selectedSubAlternativaSta.getCaudalMedioDiario());
        txtCaudalMedioDiario.setDisabled(false);
        txtCaudalMedioDiarioProy.setValue(selectedSubAlternativaSta.getCaudalMedioDiarioProy());
        txtCaudalMedioDiarioProy.setDisabled(false);
        txtCaudalNoResidencial.setValue(selectedSubAlternativaSta.getCaudalNoResidencial());
        txtCaudalNoResidencial.setDisabled(false);
        txtCaudalNoResidencialProy.setValue(selectedSubAlternativaSta.getCaudalNoResidencialProy());
        txtCaudalNoResidencialProy.setDisabled(false);
        txtCaudalonDeAguaResidencialDomestica.setValue(selectedSubAlternativaSta.getCaudalonDeAguaResidencialDomestica());
        txtCaudalonDeAguaResidencialDomestica.setDisabled(false);
        txtCaudalonDeAguaResidencialDomesticaProy.setValue(selectedSubAlternativaSta.getCaudalonDeAguaResidencialDomesticaProy());
        txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(false);
        txtCodigo.setValue(selectedSubAlternativaSta.getCodigo());
        txtCodigo.setDisabled(false);
        txtCoeficienteDeInfiltracion.setValue(selectedSubAlternativaSta.getCoeficienteDeInfiltracion());
        txtCoeficienteDeInfiltracion.setDisabled(false);
        txtCoeficienteDeInfiltracionProy.setValue(selectedSubAlternativaSta.getCoeficienteDeInfiltracionProy());
        txtCoeficienteDeInfiltracionProy.setDisabled(false);
        txtCoeficonDeRetorno.setValue(selectedSubAlternativaSta.getCoeficonDeRetorno());
        txtCoeficonDeRetorno.setDisabled(false);
        txtCoeficonDeRetornoProy.setValue(selectedSubAlternativaSta.getCoeficonDeRetornoProy());
        txtCoeficonDeRetornoProy.setDisabled(false);
        txtCostoInversionAlcantarillado.setValue(selectedSubAlternativaSta.getCostoInversionAlcantarillado());
        txtCostoInversionAlcantarillado.setDisabled(false);
        txtCostoInversionPtar.setValue(selectedSubAlternativaSta.getCostoInversionPtar());
        txtCostoInversionPtar.setDisabled(false);
        txtCostoOM.setValue(selectedSubAlternativaSta.getCostoOM());
        txtCostoOM.setDisabled(false);
        txtDbo.setValue(selectedSubAlternativaSta.getDbo());
        txtDbo.setDisabled(false);
        txtDboProy.setValue(selectedSubAlternativaSta.getDboProy());
        txtDboProy.setDisabled(false);
        txtDescripcion.setValue(selectedSubAlternativaSta.getDescripcion());
        txtDescripcion.setDisabled(false);
        txtDotacionNeta.setValue(selectedSubAlternativaSta.getDotacionNeta());
        txtDotacionNeta.setDisabled(false);
        txtDotacionNetaProy.setValue(selectedSubAlternativaSta.getDotacionNetaProy());
        txtDotacionNetaProy.setDisabled(false);
        txtDqo.setValue(selectedSubAlternativaSta.getDqo());
        txtDqo.setDisabled(false);
        txtDqoProy.setValue(selectedSubAlternativaSta.getDqoProy());
        txtDqoProy.setDisabled(false);
        txtEstado.setValue(selectedSubAlternativaSta.getEstado());
        txtEstado.setDisabled(false);
        txtFactorMayoracionDiario.setValue(selectedSubAlternativaSta.getFactorMayoracionDiario());
        txtFactorMayoracionDiario.setDisabled(false);
        txtFactorMayoracionDiarioProy.setValue(selectedSubAlternativaSta.getFactorMayoracionDiarioProy());
        txtFactorMayoracionDiarioProy.setDisabled(false);
        txtFechaCreacion.setValue(selectedSubAlternativaSta.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedSubAlternativaSta.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtInfoAdicional.setValue(selectedSubAlternativaSta.getInfoAdicional());
        txtInfoAdicional.setDisabled(false);
        txtInfoAdicional2.setValue(selectedSubAlternativaSta.getInfoAdicional2());
        txtInfoAdicional2.setDisabled(false);
        txtNombre.setValue(selectedSubAlternativaSta.getNombre());
        txtNombre.setDisabled(false);
        txtPoblacionProy.setValue(selectedSubAlternativaSta.getPoblacionProy());
        txtPoblacionProy.setDisabled(false);
        txtSst.setValue(selectedSubAlternativaSta.getSst());
        txtSst.setDisabled(false);
        txtSstProy.setValue(selectedSubAlternativaSta.getSstProy());
        txtSstProy.setDisabled(false);
        txtTotalCostoInversion.setValue(selectedSubAlternativaSta.getTotalCostoInversion());
        txtTotalCostoInversion.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedSubAlternativaSta.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedSubAlternativaSta.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtAlternativaStaId_AlternativaSta.setValue(selectedSubAlternativaSta.getAlternativaStaId_AlternativaSta());
        txtAlternativaStaId_AlternativaSta.setDisabled(false);
        txtSubAlternativaStaId.setValue(selectedSubAlternativaSta.getSubAlternativaStaId());
        txtSubAlternativaStaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedSubAlternativaSta == null) && (entity == null)) {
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
            entity = new SubAlternativaSta();

            Long subAlternativaStaId = FacesUtils.checkLong(txtSubAlternativaStaId);

            entity.setAnioBase(FacesUtils.checkDouble(txtAnioBase));
            entity.setAnioProyeccion(FacesUtils.checkDouble(txtAnioProyeccion));
            entity.setAreaDeInfiltracion(FacesUtils.checkDouble(
                    txtAreaDeInfiltracion));
            entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(
                    txtAreaDeInfiltracionProy));
            entity.setCargaDbo5(FacesUtils.checkDouble(txtCargaDbo5));
            entity.setCargaDbo5Proy(FacesUtils.checkDouble(txtCargaDbo5Proy));
            entity.setCargaDqo(FacesUtils.checkDouble(txtCargaDqo));
            entity.setCargaDqoProy(FacesUtils.checkDouble(txtCargaDqoProy));
            entity.setCargaSst(FacesUtils.checkDouble(txtCargaSst));
            entity.setCargaSstProy(FacesUtils.checkDouble(txtCargaSstProy));
            entity.setCaudalDeInfiltracion(FacesUtils.checkDouble(
                    txtCaudalDeInfiltracion));
            entity.setCaudalDeInfiltracionProy(FacesUtils.checkDouble(
                    txtCaudalDeInfiltracionProy));
            entity.setCaudalMaximo(FacesUtils.checkDouble(txtCaudalMaximo));
            entity.setCaudalMaximoProy(FacesUtils.checkDouble(
                    txtCaudalMaximoProy));
            entity.setCaudalMedioDiario(FacesUtils.checkDouble(
                    txtCaudalMedioDiario));
            entity.setCaudalMedioDiarioProy(FacesUtils.checkDouble(
                    txtCaudalMedioDiarioProy));
            entity.setCaudalNoResidencial(FacesUtils.checkDouble(
                    txtCaudalNoResidencial));
            entity.setCaudalNoResidencialProy(FacesUtils.checkDouble(
                    txtCaudalNoResidencialProy));
            entity.setCaudalonDeAguaResidencialDomestica(FacesUtils.checkDouble(
                    txtCaudalonDeAguaResidencialDomestica));
            entity.setCaudalonDeAguaResidencialDomesticaProy(FacesUtils.checkDouble(
                    txtCaudalonDeAguaResidencialDomesticaProy));
            entity.setCodigo(FacesUtils.checkString(txtCodigo));
            entity.setCoeficienteDeInfiltracion(FacesUtils.checkDouble(
                    txtCoeficienteDeInfiltracion));
            entity.setCoeficienteDeInfiltracionProy(FacesUtils.checkDouble(
                    txtCoeficienteDeInfiltracionProy));
            entity.setCoeficonDeRetorno(FacesUtils.checkDouble(
                    txtCoeficonDeRetorno));
            entity.setCoeficonDeRetornoProy(FacesUtils.checkDouble(
                    txtCoeficonDeRetornoProy));
            entity.setCostoInversionAlcantarillado(FacesUtils.checkDouble(
                    txtCostoInversionAlcantarillado));
            entity.setCostoInversionPtar(FacesUtils.checkDouble(
                    txtCostoInversionPtar));
            entity.setCostoOM(FacesUtils.checkDouble(txtCostoOM));
            entity.setDbo(FacesUtils.checkDouble(txtDbo));
            entity.setDboProy(FacesUtils.checkDouble(txtDboProy));
            entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
            entity.setDotacionNeta(FacesUtils.checkDouble(txtDotacionNeta));
            entity.setDotacionNetaProy(FacesUtils.checkDouble(
                    txtDotacionNetaProy));
            entity.setDqo(FacesUtils.checkDouble(txtDqo));
            entity.setDqoProy(FacesUtils.checkDouble(txtDqoProy));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFactorMayoracionDiario(FacesUtils.checkDouble(
                    txtFactorMayoracionDiario));
            entity.setFactorMayoracionDiarioProy(FacesUtils.checkDouble(
                    txtFactorMayoracionDiarioProy));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setPoblacionProy(FacesUtils.checkDouble(txtPoblacionProy));
            entity.setSst(FacesUtils.checkDouble(txtSst));
            entity.setSstProy(FacesUtils.checkDouble(txtSstProy));
            entity.setSubAlternativaStaId(subAlternativaStaId);
            entity.setTotalCostoInversion(FacesUtils.checkDouble(
                    txtTotalCostoInversion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            businessDelegatorView.saveSubAlternativaSta(entity);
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
                Long subAlternativaStaId = new Long(selectedSubAlternativaSta.getSubAlternativaStaId());
                entity = businessDelegatorView.getSubAlternativaSta(subAlternativaStaId);
            }

            entity.setAnioBase(FacesUtils.checkDouble(txtAnioBase));
            entity.setAnioProyeccion(FacesUtils.checkDouble(txtAnioProyeccion));
            entity.setAreaDeInfiltracion(FacesUtils.checkDouble(
                    txtAreaDeInfiltracion));
            entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(
                    txtAreaDeInfiltracionProy));
            entity.setCargaDbo5(FacesUtils.checkDouble(txtCargaDbo5));
            entity.setCargaDbo5Proy(FacesUtils.checkDouble(txtCargaDbo5Proy));
            entity.setCargaDqo(FacesUtils.checkDouble(txtCargaDqo));
            entity.setCargaDqoProy(FacesUtils.checkDouble(txtCargaDqoProy));
            entity.setCargaSst(FacesUtils.checkDouble(txtCargaSst));
            entity.setCargaSstProy(FacesUtils.checkDouble(txtCargaSstProy));
            entity.setCaudalDeInfiltracion(FacesUtils.checkDouble(
                    txtCaudalDeInfiltracion));
            entity.setCaudalDeInfiltracionProy(FacesUtils.checkDouble(
                    txtCaudalDeInfiltracionProy));
            entity.setCaudalMaximo(FacesUtils.checkDouble(txtCaudalMaximo));
            entity.setCaudalMaximoProy(FacesUtils.checkDouble(
                    txtCaudalMaximoProy));
            entity.setCaudalMedioDiario(FacesUtils.checkDouble(
                    txtCaudalMedioDiario));
            entity.setCaudalMedioDiarioProy(FacesUtils.checkDouble(
                    txtCaudalMedioDiarioProy));
            entity.setCaudalNoResidencial(FacesUtils.checkDouble(
                    txtCaudalNoResidencial));
            entity.setCaudalNoResidencialProy(FacesUtils.checkDouble(
                    txtCaudalNoResidencialProy));
            entity.setCaudalonDeAguaResidencialDomestica(FacesUtils.checkDouble(
                    txtCaudalonDeAguaResidencialDomestica));
            entity.setCaudalonDeAguaResidencialDomesticaProy(FacesUtils.checkDouble(
                    txtCaudalonDeAguaResidencialDomesticaProy));
            entity.setCodigo(FacesUtils.checkString(txtCodigo));
            entity.setCoeficienteDeInfiltracion(FacesUtils.checkDouble(
                    txtCoeficienteDeInfiltracion));
            entity.setCoeficienteDeInfiltracionProy(FacesUtils.checkDouble(
                    txtCoeficienteDeInfiltracionProy));
            entity.setCoeficonDeRetorno(FacesUtils.checkDouble(
                    txtCoeficonDeRetorno));
            entity.setCoeficonDeRetornoProy(FacesUtils.checkDouble(
                    txtCoeficonDeRetornoProy));
            entity.setCostoInversionAlcantarillado(FacesUtils.checkDouble(
                    txtCostoInversionAlcantarillado));
            entity.setCostoInversionPtar(FacesUtils.checkDouble(
                    txtCostoInversionPtar));
            entity.setCostoOM(FacesUtils.checkDouble(txtCostoOM));
            entity.setDbo(FacesUtils.checkDouble(txtDbo));
            entity.setDboProy(FacesUtils.checkDouble(txtDboProy));
            entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
            entity.setDotacionNeta(FacesUtils.checkDouble(txtDotacionNeta));
            entity.setDotacionNetaProy(FacesUtils.checkDouble(
                    txtDotacionNetaProy));
            entity.setDqo(FacesUtils.checkDouble(txtDqo));
            entity.setDqoProy(FacesUtils.checkDouble(txtDqoProy));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFactorMayoracionDiario(FacesUtils.checkDouble(
                    txtFactorMayoracionDiario));
            entity.setFactorMayoracionDiarioProy(FacesUtils.checkDouble(
                    txtFactorMayoracionDiarioProy));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setPoblacionProy(FacesUtils.checkDouble(txtPoblacionProy));
            entity.setSst(FacesUtils.checkDouble(txtSst));
            entity.setSstProy(FacesUtils.checkDouble(txtSstProy));
            entity.setTotalCostoInversion(FacesUtils.checkDouble(
                    txtTotalCostoInversion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
            businessDelegatorView.updateSubAlternativaSta(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedSubAlternativaSta = (SubAlternativaStaDTO) (evt.getComponent()
                                                                   .getAttributes()
                                                                   .get("selectedSubAlternativaSta"));

            Long subAlternativaStaId = new Long(selectedSubAlternativaSta.getSubAlternativaStaId());
            entity = businessDelegatorView.getSubAlternativaSta(subAlternativaStaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long subAlternativaStaId = FacesUtils.checkLong(txtSubAlternativaStaId);
            entity = businessDelegatorView.getSubAlternativaSta(subAlternativaStaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteSubAlternativaSta(entity);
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

    public String action_modifyWitDTO(Double anioBase, Double anioProyeccion,
        Double areaDeInfiltracion, Double areaDeInfiltracionProy,
        Double cargaDbo5, Double cargaDbo5Proy, Double cargaDqo,
        Double cargaDqoProy, Double cargaSst, Double cargaSstProy,
        Double caudalDeInfiltracion, Double caudalDeInfiltracionProy,
        Double caudalMaximo, Double caudalMaximoProy, Double caudalMedioDiario,
        Double caudalMedioDiarioProy, Double caudalNoResidencial,
        Double caudalNoResidencialProy,
        Double caudalonDeAguaResidencialDomestica,
        Double caudalonDeAguaResidencialDomesticaProy, String codigo,
        Double coeficienteDeInfiltracion, Double coeficienteDeInfiltracionProy,
        Double coeficonDeRetorno, Double coeficonDeRetornoProy,
        Double costoInversionAlcantarillado, Double costoInversionPtar,
        Double costoOM, Double dbo, Double dboProy, String descripcion,
        Double dotacionNeta, Double dotacionNetaProy, Double dqo,
        Double dqoProy, String estado, Double factorMayoracionDiario,
        Double factorMayoracionDiarioProy, Date fechaCreacion,
        Date fechaModificacion, String infoAdicional, String infoAdicional2,
        String nombre, Double poblacionProy, Double sst, Double sstProy,
        Long subAlternativaStaId, Double totalCostoInversion,
        Long usuarioCreacion, Long usuarioModificacion,
        Long alternativaStaId_AlternativaSta) throws Exception {
        try {
            entity.setAnioBase(FacesUtils.checkDouble(anioBase));
            entity.setAnioProyeccion(FacesUtils.checkDouble(anioProyeccion));
            entity.setAreaDeInfiltracion(FacesUtils.checkDouble(
                    areaDeInfiltracion));
            entity.setAreaDeInfiltracionProy(FacesUtils.checkDouble(
                    areaDeInfiltracionProy));
            entity.setCargaDbo5(FacesUtils.checkDouble(cargaDbo5));
            entity.setCargaDbo5Proy(FacesUtils.checkDouble(cargaDbo5Proy));
            entity.setCargaDqo(FacesUtils.checkDouble(cargaDqo));
            entity.setCargaDqoProy(FacesUtils.checkDouble(cargaDqoProy));
            entity.setCargaSst(FacesUtils.checkDouble(cargaSst));
            entity.setCargaSstProy(FacesUtils.checkDouble(cargaSstProy));
            entity.setCaudalDeInfiltracion(FacesUtils.checkDouble(
                    caudalDeInfiltracion));
            entity.setCaudalDeInfiltracionProy(FacesUtils.checkDouble(
                    caudalDeInfiltracionProy));
            entity.setCaudalMaximo(FacesUtils.checkDouble(caudalMaximo));
            entity.setCaudalMaximoProy(FacesUtils.checkDouble(caudalMaximoProy));
            entity.setCaudalMedioDiario(FacesUtils.checkDouble(
                    caudalMedioDiario));
            entity.setCaudalMedioDiarioProy(FacesUtils.checkDouble(
                    caudalMedioDiarioProy));
            entity.setCaudalNoResidencial(FacesUtils.checkDouble(
                    caudalNoResidencial));
            entity.setCaudalNoResidencialProy(FacesUtils.checkDouble(
                    caudalNoResidencialProy));
            entity.setCaudalonDeAguaResidencialDomestica(FacesUtils.checkDouble(
                    caudalonDeAguaResidencialDomestica));
            entity.setCaudalonDeAguaResidencialDomesticaProy(FacesUtils.checkDouble(
                    caudalonDeAguaResidencialDomesticaProy));
            entity.setCodigo(FacesUtils.checkString(codigo));
            entity.setCoeficienteDeInfiltracion(FacesUtils.checkDouble(
                    coeficienteDeInfiltracion));
            entity.setCoeficienteDeInfiltracionProy(FacesUtils.checkDouble(
                    coeficienteDeInfiltracionProy));
            entity.setCoeficonDeRetorno(FacesUtils.checkDouble(
                    coeficonDeRetorno));
            entity.setCoeficonDeRetornoProy(FacesUtils.checkDouble(
                    coeficonDeRetornoProy));
            entity.setCostoInversionAlcantarillado(FacesUtils.checkDouble(
                    costoInversionAlcantarillado));
            entity.setCostoInversionPtar(FacesUtils.checkDouble(
                    costoInversionPtar));
            entity.setCostoOM(FacesUtils.checkDouble(costoOM));
            entity.setDbo(FacesUtils.checkDouble(dbo));
            entity.setDboProy(FacesUtils.checkDouble(dboProy));
            entity.setDescripcion(FacesUtils.checkString(descripcion));
            entity.setDotacionNeta(FacesUtils.checkDouble(dotacionNeta));
            entity.setDotacionNetaProy(FacesUtils.checkDouble(dotacionNetaProy));
            entity.setDqo(FacesUtils.checkDouble(dqo));
            entity.setDqoProy(FacesUtils.checkDouble(dqoProy));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFactorMayoracionDiario(FacesUtils.checkDouble(
                    factorMayoracionDiario));
            entity.setFactorMayoracionDiarioProy(FacesUtils.checkDouble(
                    factorMayoracionDiarioProy));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
            entity.setNombre(FacesUtils.checkString(nombre));
            entity.setPoblacionProy(FacesUtils.checkDouble(poblacionProy));
            entity.setSst(FacesUtils.checkDouble(sst));
            entity.setSstProy(FacesUtils.checkDouble(sstProy));
            entity.setTotalCostoInversion(FacesUtils.checkDouble(
                    totalCostoInversion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            businessDelegatorView.updateSubAlternativaSta(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("SubAlternativaStaView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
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

    public InputText getTxtAreaDeInfiltracion() {
        return txtAreaDeInfiltracion;
    }

    public void setTxtAreaDeInfiltracion(InputText txtAreaDeInfiltracion) {
        this.txtAreaDeInfiltracion = txtAreaDeInfiltracion;
    }

    public InputText getTxtAreaDeInfiltracionProy() {
        return txtAreaDeInfiltracionProy;
    }

    public void setTxtAreaDeInfiltracionProy(
        InputText txtAreaDeInfiltracionProy) {
        this.txtAreaDeInfiltracionProy = txtAreaDeInfiltracionProy;
    }

    public InputText getTxtCargaDbo5() {
        return txtCargaDbo5;
    }

    public void setTxtCargaDbo5(InputText txtCargaDbo5) {
        this.txtCargaDbo5 = txtCargaDbo5;
    }

    public InputText getTxtCargaDbo5Proy() {
        return txtCargaDbo5Proy;
    }

    public void setTxtCargaDbo5Proy(InputText txtCargaDbo5Proy) {
        this.txtCargaDbo5Proy = txtCargaDbo5Proy;
    }

    public InputText getTxtCargaDqo() {
        return txtCargaDqo;
    }

    public void setTxtCargaDqo(InputText txtCargaDqo) {
        this.txtCargaDqo = txtCargaDqo;
    }

    public InputText getTxtCargaDqoProy() {
        return txtCargaDqoProy;
    }

    public void setTxtCargaDqoProy(InputText txtCargaDqoProy) {
        this.txtCargaDqoProy = txtCargaDqoProy;
    }

    public InputText getTxtCargaSst() {
        return txtCargaSst;
    }

    public void setTxtCargaSst(InputText txtCargaSst) {
        this.txtCargaSst = txtCargaSst;
    }

    public InputText getTxtCargaSstProy() {
        return txtCargaSstProy;
    }

    public void setTxtCargaSstProy(InputText txtCargaSstProy) {
        this.txtCargaSstProy = txtCargaSstProy;
    }

    public InputText getTxtCaudalDeInfiltracion() {
        return txtCaudalDeInfiltracion;
    }

    public void setTxtCaudalDeInfiltracion(InputText txtCaudalDeInfiltracion) {
        this.txtCaudalDeInfiltracion = txtCaudalDeInfiltracion;
    }

    public InputText getTxtCaudalDeInfiltracionProy() {
        return txtCaudalDeInfiltracionProy;
    }

    public void setTxtCaudalDeInfiltracionProy(
        InputText txtCaudalDeInfiltracionProy) {
        this.txtCaudalDeInfiltracionProy = txtCaudalDeInfiltracionProy;
    }

    public InputText getTxtCaudalMaximo() {
        return txtCaudalMaximo;
    }

    public void setTxtCaudalMaximo(InputText txtCaudalMaximo) {
        this.txtCaudalMaximo = txtCaudalMaximo;
    }

    public InputText getTxtCaudalMaximoProy() {
        return txtCaudalMaximoProy;
    }

    public void setTxtCaudalMaximoProy(InputText txtCaudalMaximoProy) {
        this.txtCaudalMaximoProy = txtCaudalMaximoProy;
    }

    public InputText getTxtCaudalMedioDiario() {
        return txtCaudalMedioDiario;
    }

    public void setTxtCaudalMedioDiario(InputText txtCaudalMedioDiario) {
        this.txtCaudalMedioDiario = txtCaudalMedioDiario;
    }

    public InputText getTxtCaudalMedioDiarioProy() {
        return txtCaudalMedioDiarioProy;
    }

    public void setTxtCaudalMedioDiarioProy(InputText txtCaudalMedioDiarioProy) {
        this.txtCaudalMedioDiarioProy = txtCaudalMedioDiarioProy;
    }

    public InputText getTxtCaudalNoResidencial() {
        return txtCaudalNoResidencial;
    }

    public void setTxtCaudalNoResidencial(InputText txtCaudalNoResidencial) {
        this.txtCaudalNoResidencial = txtCaudalNoResidencial;
    }

    public InputText getTxtCaudalNoResidencialProy() {
        return txtCaudalNoResidencialProy;
    }

    public void setTxtCaudalNoResidencialProy(
        InputText txtCaudalNoResidencialProy) {
        this.txtCaudalNoResidencialProy = txtCaudalNoResidencialProy;
    }

    public InputText getTxtCaudalonDeAguaResidencialDomestica() {
        return txtCaudalonDeAguaResidencialDomestica;
    }

    public void setTxtCaudalonDeAguaResidencialDomestica(
        InputText txtCaudalonDeAguaResidencialDomestica) {
        this.txtCaudalonDeAguaResidencialDomestica = txtCaudalonDeAguaResidencialDomestica;
    }

    public InputText getTxtCaudalonDeAguaResidencialDomesticaProy() {
        return txtCaudalonDeAguaResidencialDomesticaProy;
    }

    public void setTxtCaudalonDeAguaResidencialDomesticaProy(
        InputText txtCaudalonDeAguaResidencialDomesticaProy) {
        this.txtCaudalonDeAguaResidencialDomesticaProy = txtCaudalonDeAguaResidencialDomesticaProy;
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

    public void setTxtCoeficienteDeInfiltracion(
        InputText txtCoeficienteDeInfiltracion) {
        this.txtCoeficienteDeInfiltracion = txtCoeficienteDeInfiltracion;
    }

    public InputText getTxtCoeficienteDeInfiltracionProy() {
        return txtCoeficienteDeInfiltracionProy;
    }

    public void setTxtCoeficienteDeInfiltracionProy(
        InputText txtCoeficienteDeInfiltracionProy) {
        this.txtCoeficienteDeInfiltracionProy = txtCoeficienteDeInfiltracionProy;
    }

    public InputText getTxtCoeficonDeRetorno() {
        return txtCoeficonDeRetorno;
    }

    public void setTxtCoeficonDeRetorno(InputText txtCoeficonDeRetorno) {
        this.txtCoeficonDeRetorno = txtCoeficonDeRetorno;
    }

    public InputText getTxtCoeficonDeRetornoProy() {
        return txtCoeficonDeRetornoProy;
    }

    public void setTxtCoeficonDeRetornoProy(InputText txtCoeficonDeRetornoProy) {
        this.txtCoeficonDeRetornoProy = txtCoeficonDeRetornoProy;
    }

    public InputText getTxtCostoInversionAlcantarillado() {
        return txtCostoInversionAlcantarillado;
    }

    public void setTxtCostoInversionAlcantarillado(
        InputText txtCostoInversionAlcantarillado) {
        this.txtCostoInversionAlcantarillado = txtCostoInversionAlcantarillado;
    }

    public InputText getTxtCostoInversionPtar() {
        return txtCostoInversionPtar;
    }

    public void setTxtCostoInversionPtar(InputText txtCostoInversionPtar) {
        this.txtCostoInversionPtar = txtCostoInversionPtar;
    }

    public InputText getTxtCostoOM() {
        return txtCostoOM;
    }

    public void setTxtCostoOM(InputText txtCostoOM) {
        this.txtCostoOM = txtCostoOM;
    }

    public InputText getTxtDbo() {
        return txtDbo;
    }

    public void setTxtDbo(InputText txtDbo) {
        this.txtDbo = txtDbo;
    }

    public InputText getTxtDboProy() {
        return txtDboProy;
    }

    public void setTxtDboProy(InputText txtDboProy) {
        this.txtDboProy = txtDboProy;
    }

    public InputText getTxtDescripcion() {
        return txtDescripcion;
    }

    public void setTxtDescripcion(InputText txtDescripcion) {
        this.txtDescripcion = txtDescripcion;
    }

    public InputText getTxtDotacionNeta() {
        return txtDotacionNeta;
    }

    public void setTxtDotacionNeta(InputText txtDotacionNeta) {
        this.txtDotacionNeta = txtDotacionNeta;
    }

    public InputText getTxtDotacionNetaProy() {
        return txtDotacionNetaProy;
    }

    public void setTxtDotacionNetaProy(InputText txtDotacionNetaProy) {
        this.txtDotacionNetaProy = txtDotacionNetaProy;
    }

    public InputText getTxtDqo() {
        return txtDqo;
    }

    public void setTxtDqo(InputText txtDqo) {
        this.txtDqo = txtDqo;
    }

    public InputText getTxtDqoProy() {
        return txtDqoProy;
    }

    public void setTxtDqoProy(InputText txtDqoProy) {
        this.txtDqoProy = txtDqoProy;
    }

    public InputText getTxtEstado() {
        return txtEstado;
    }

    public void setTxtEstado(InputText txtEstado) {
        this.txtEstado = txtEstado;
    }

    public InputText getTxtFactorMayoracionDiario() {
        return txtFactorMayoracionDiario;
    }

    public void setTxtFactorMayoracionDiario(
        InputText txtFactorMayoracionDiario) {
        this.txtFactorMayoracionDiario = txtFactorMayoracionDiario;
    }

    public InputText getTxtFactorMayoracionDiarioProy() {
        return txtFactorMayoracionDiarioProy;
    }

    public void setTxtFactorMayoracionDiarioProy(
        InputText txtFactorMayoracionDiarioProy) {
        this.txtFactorMayoracionDiarioProy = txtFactorMayoracionDiarioProy;
    }

    public InputText getTxtInfoAdicional() {
        return txtInfoAdicional;
    }

    public void setTxtInfoAdicional(InputText txtInfoAdicional) {
        this.txtInfoAdicional = txtInfoAdicional;
    }

    public InputText getTxtInfoAdicional2() {
        return txtInfoAdicional2;
    }

    public void setTxtInfoAdicional2(InputText txtInfoAdicional2) {
        this.txtInfoAdicional2 = txtInfoAdicional2;
    }

    public InputText getTxtNombre() {
        return txtNombre;
    }

    public void setTxtNombre(InputText txtNombre) {
        this.txtNombre = txtNombre;
    }

    public InputText getTxtPoblacionProy() {
        return txtPoblacionProy;
    }

    public void setTxtPoblacionProy(InputText txtPoblacionProy) {
        this.txtPoblacionProy = txtPoblacionProy;
    }

    public InputText getTxtSst() {
        return txtSst;
    }

    public void setTxtSst(InputText txtSst) {
        this.txtSst = txtSst;
    }

    public InputText getTxtSstProy() {
        return txtSstProy;
    }

    public void setTxtSstProy(InputText txtSstProy) {
        this.txtSstProy = txtSstProy;
    }

    public InputText getTxtTotalCostoInversion() {
        return txtTotalCostoInversion;
    }

    public void setTxtTotalCostoInversion(InputText txtTotalCostoInversion) {
        this.txtTotalCostoInversion = txtTotalCostoInversion;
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

    public InputText getTxtAlternativaStaId_AlternativaSta() {
        return txtAlternativaStaId_AlternativaSta;
    }

    public void setTxtAlternativaStaId_AlternativaSta(
        InputText txtAlternativaStaId_AlternativaSta) {
        this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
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

    public InputText getTxtSubAlternativaStaId() {
        return txtSubAlternativaStaId;
    }

    public void setTxtSubAlternativaStaId(InputText txtSubAlternativaStaId) {
        this.txtSubAlternativaStaId = txtSubAlternativaStaId;
    }

    public List<SubAlternativaStaDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataSubAlternativaSta();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<SubAlternativaStaDTO> subAlternativaStaDTO) {
        this.data = subAlternativaStaDTO;
    }

    public SubAlternativaStaDTO getSelectedSubAlternativaSta() {
        return selectedSubAlternativaSta;
    }

    public void setSelectedSubAlternativaSta(
        SubAlternativaStaDTO subAlternativaSta) {
        this.selectedSubAlternativaSta = subAlternativaSta;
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
