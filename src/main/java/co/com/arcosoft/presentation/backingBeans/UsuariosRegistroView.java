package co.com.arcosoft.presentation.backingBeans;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputmask.InputMask;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.password.Password;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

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
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.FacesUtils; 

/**
 * @author Zathura Code Generator http://zathuracode.org www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class UsuariosRegistroView implements Serializable {
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private static final Logger log = LoggerFactory.getLogger(UsuariosRegistroView.class);
	private Password txtContrasena;
	private String contrasena;
	private InputText txtEnabled;
	private SelectOneRadio txtEstado;
	private InputText txtLogin;
	private InputText txtNombre;
	private InputText txtUsuariosId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<UsuariosDTO> data;

	private UsuariosDTO selectedUsuarios;
	private List<Groups> selectedItemGrpUser;
	private List<String> grpUser;

	private Usuarios entity;
	private boolean showDialog;
 
	private String contrasenaEdit;
	
	/*** Selects ***/

	private SelectOneMenu txtCompania;
	SelectItem[] selectCompania;

	private String companiaIdUser;
	private long usuarioId;
	
	private SelectOneMenu txtTurnoCampo;
	
	private SelectOneRadio txtActivaCambioContrasena;
	private InputMask txtTelefono;
	private InputText txtCorreoElectronico;
	private SelectOneMenu txtNivelEducacion;
	private InputText txtOficio;
	
	/*** Selects ***/
	  @ManagedProperty(value = "#{BusinessDelegatorView}")
	    private IBusinessDelegatorView businessDelegatorView;
	    
	    @ManagedProperty(value = "#{BusinessDelegator2View}")
	    private IBusinessDelegator2View businessDelegator2View;

	public UsuariosRegistroView() {
		super();
	}

	public String getCompaniaIdSession() {

		FacesContext ctx = FacesContext.getCurrentInstance();
		HttpServletRequest peticion = (HttpServletRequest) ctx.getExternalContext().getRequest();

		Cookie[] cookies = peticion.getCookies();

		for (Cookie cookie2 : cookies) {
			if ((cookie2.getName()).equals("companiaUsuario")) {
				companiaIdUser = cookie2.getValue();

			}
		}

		return companiaIdUser;

	}

	public Long getUsuarioIdSession() throws Exception {

		FacesContext ctx = FacesContext.getCurrentInstance();
		HttpServletRequest peticion = (HttpServletRequest) ctx.getExternalContext().getRequest();

		Cookie[] cookies = peticion.getCookies();

		for (Cookie cookie2 : cookies) {
			if ((cookie2.getName()).equals("usuarioDigitacion")) {
				usuarioId = Long.parseLong(cookie2.getValue());

			}
		}

		return usuarioId;
	}

	public String action_new() {
		action_clear();
		selectedUsuarios = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedUsuarios = null;
		contrasena = "";
		
		if(txtActivaCambioContrasena != null) {
			txtActivaCambioContrasena.setValue("A");
			txtActivaCambioContrasena.setDisabled(true);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(true);
		}

		if (txtTurnoCampo != null) {
			txtTurnoCampo.setValue(null);
			txtTurnoCampo.setDisabled(true);
		}

		if (txtContrasena != null) {
			txtContrasena.setValue(null);
			txtContrasena.setDisabled(true);
		}

		if (txtEnabled != null) {
			txtEnabled.setValue(null);
			txtEnabled.setDisabled(true);
		}

		if (txtEstado != null) {
			txtEstado.setValue("true");
			txtEstado.setDisabled(true);
		}

		if (txtLogin != null) {
			txtLogin.setValue(null);
			txtLogin.setDisabled(false);
		}

		if (txtNombre != null) {
			txtNombre.setValue(null);
			txtNombre.setDisabled(true);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(true);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(true);
		}

		if (txtUsuariosId != null) {
			txtUsuariosId.setValue(null);
			txtUsuariosId.setDisabled(false);
		}

		if (txtUsuariosId != null) {
			txtUsuariosId.setValue(null);
			txtUsuariosId.setDisabled(false);
		}

		if (txtUsuariosId != null) {
			txtUsuariosId.setValue(null);
			txtUsuariosId.setDisabled(false);
		}

		if (txtUsuariosId != null) {
			txtUsuariosId.setValue(null);
			txtUsuariosId.setDisabled(false);
		}

		if (txtUsuariosId != null) {
			txtUsuariosId.setValue(null);
			txtUsuariosId.setDisabled(false);
		}

		if (txtCorreoElectronico != null) {
			txtCorreoElectronico.setValue(null);
			txtCorreoElectronico.setDisabled(false);
		}

		if (txtTelefono != null) {
			txtTelefono.setValue(null);
			txtTelefono.setDisabled(false);
		}

		if (txtOficio != null) {
			txtOficio.setValue(null);
			txtOficio.setDisabled(false);
		}

		if (txtNivelEducacion != null) {
			txtNivelEducacion.setValue(null);
			txtNivelEducacion.setDisabled(false);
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
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public void listener_txtFechaModificacion() {
		Date inputDate = (Date) txtFechaModificacion.getValue();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public String passwordEncoderGenerator(String password) {

		BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String hashedPassword = passwordEncoder.encode(password);

		return hashedPassword;
	}

	public void listener_txtLogin() {

		try {

			String login = FacesUtils.checkString(txtCorreoElectronico).toLowerCase();
			Object[] condicion = { "login", true, login, "=" };
			List<Usuarios> lista = (login != null)
					? businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				FacesUtils.addErrorMessage("Lo sentimos el correo  digitado " + login + " no esta disponible! ");

			} else {
				FacesUtils.addInfoMessage(
						"El correo digitado esta disponible!, si deseas puedes crear un nuevo registro con el login: "
								+ login);

				entity = null;
				selectedUsuarios = null;

			}

		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
		//	txtCompania.setDisabled(false);
		//	txtContrasena.setDisabled(false);
			contrasena =null;
		
			txtNombre.setDisabled(false);
		
			
			txtCorreoElectronico.setDisabled(false);
			txtTelefono.setDisabled(false);
			txtOficio.setDisabled(false);
		//	txtNivelEducacion.setValue(null);
				
		//	btnSave.setDisabled(false);
		} else {

			entity = null;

		}
	}

	public String action_edit(ActionEvent evt) {
		selectedUsuarios = (UsuariosDTO) (evt.getComponent().getAttributes().get("selectedUsuarios"));
		try {

			String codigo = selectedUsuarios.getLogin();
			Object[] condicion = { "login", true, codigo, "=" };
			List<Usuarios> lista = (codigo != null)
					? businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);
				txtCompania.setValue(selectedUsuarios.getCompaniaId_Compania());
				txtCompania.setDisabled(false);
				contrasena = entity.getContrasena().toString();
				// txtContrasena.setDisabled(false);
				txtEstado.setValue(selectedUsuarios.getEnabled());
				txtEstado.setDisabled(false);
				txtLogin.setValue(selectedUsuarios.getLogin());
				txtLogin.setDisabled(false);
				txtNombre.setValue(selectedUsuarios.getNombre());
				txtNombre.setDisabled(false);
				txtUsuariosId.setValue(selectedUsuarios.getUsuarioId());
				txtUsuariosId.setDisabled(true);
				
				txtCorreoElectronico.setValue(selectedUsuarios.getCorreoElectronico());
				txtTelefono.setValue(selectedUsuarios.getTelefono());
				txtOficio.setValue(selectedUsuarios.getOficio());
				txtNivelEducacion.setValue(selectedUsuarios.getNivelEducacion());
					
				
				txtCorreoElectronico.setDisabled(false);
				txtTelefono.setDisabled(false);
				txtOficio.setDisabled(false);
				txtNivelEducacion.setValue(null);
					
				/*
				
				Object[] condicion2 = { "usuarios.usuarioId", false, selectedUsuarios.getUsuarioId().longValue(),
						"=" };
				List<GroupMembers> gm = businessDelegatorView.findByCriteriaInGroupMembers(condicion2, null, null);

				if (gm != null && gm.size() > 0) {

					Object[] grouspMembers = gm.toArray();
					grpUser = new ArrayList<String>();

					for (int i = 0; i < grouspMembers.length; i++) {

						GroupMembers groupMembers = (GroupMembers) grouspMembers[i];
						grpUser.add(groupMembers.getGroups().getGroupId().toString());

					}
				}*/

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
			if ((selectedUsuarios == null) && (entity == null)) {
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
			
			FacesContext ctx = FacesContext.getCurrentInstance();
			HttpServletRequest peticion = (HttpServletRequest) ctx.getExternalContext().getRequest();
			Object contextPath = peticion.getContextPath();
			
			
			entity = new Usuarios();

			Date date = new Date();

			entity.setContrasena(passwordEncoderGenerator(contrasena));
			entity.setEnabled("true");
			
			entity.setFechaCreacion(date);
			entity.setLogin(FacesUtils.checkString(txtCorreoElectronico).toLowerCase());
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setTelefono(FacesUtils.checkString(txtTelefono));
			entity.setOficio(FacesUtils.checkString(txtOficio));
			entity.setNivelEducacion(FacesUtils.checkString(txtNivelEducacion));
			entity.setCorreoElectronico(FacesUtils.checkString(txtCorreoElectronico));
			/* entity.setCompania((FacesUtils.checkLong(txtCompania) != null)
		                ? businessDelegatorView.getCompania(FacesUtils.checkLong(
		                		txtCompania)) : null);
			  */
			grpUser = new ArrayList<String>();
			
			grpUser.add("1");
			
			String login = FacesUtils.checkString(txtCorreoElectronico).toLowerCase();
			Object[] condicion = { "login", true, login, "=" };
			List<Usuarios> lista = (login != null)
					? businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null)
					: null;
			if (lista != null && lista.size() > 0) {
				Usuarios entityUsers = lista.get(0);
				FacesUtils.addErrorMessage("Lo sentimos el correo  digitado " + login + " no esta disponible! ");
				entity = null;
			} else {
					 
					Compania entityCompania = new Compania();
					entityCompania.setCodigo(FacesUtils.checkString(txtCorreoElectronico).toLowerCase());
		            entityCompania.setEmail(FacesUtils.checkString(txtCorreoElectronico).toLowerCase());
		            entityCompania.setEstado("A");
		            entityCompania.setFechaCreacion(date);
		            entityCompania.setNombre(FacesUtils.checkString(txtNombre));
		            entityCompania.setPbx("");
		            entityCompania.setRut("");
		            entityCompania.setInfoAdicional(FacesUtils.checkString(txtOficio));
		            entityCompania.setTelefono(FacesUtils.checkString(txtTelefono));
		            businessDelegatorView.saveCompania(entityCompania);
		            
		            
		            String codigoCompania = FacesUtils.checkString(txtCorreoElectronico).toLowerCase();
					Object[] condicionCompania = { "codigo", true, codigoCompania, "=" };
					List<Compania> listaCompania = (codigoCompania != null)
							? businessDelegatorView.findByCriteriaInCompania(condicionCompania, null, null)
							: null;
					if(listaCompania!=null && listaCompania.size()>0) {
						Compania entityCompania2 = listaCompania.get(0);
						
						entity.setCompania(entityCompania2);
						businessDelegatorView.saveUsuarios(entity, grpUser);
						FacesUtils.addInfoMessage(ZMessManager.ENTITY_CREARUSUARIOS);
						ctx.getExternalContext().redirect(contextPath + "/login.xhtml");
					
					}
		            
		          
			}
			
			
			action_clear();
		} catch (Exception e) {
			entity = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}
	
	// funciona con el id de usuario de incio de session 
	
	public String action_cambioContrasena () {
		
		FacesContext ctx = FacesContext.getCurrentInstance();
		HttpServletRequest peticion = (HttpServletRequest) ctx.getExternalContext().getRequest();
		Object contextPath = peticion.getContextPath();
		
		try {
	        
			Long usuariosId = new Long(getUsuarioIdSession());
			entity = businessDelegatorView.getUsuarios(usuariosId);

			BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			String passBd = entity.getContrasena();
			String password = txtContrasena.getValue().toString();

			if (passwordEncoder.matches(password, passBd)) {
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_CAMBIO_CONTRASENA);
			} else {

				entity.setContrasena(passwordEncoderGenerator(FacesUtils.checkString(txtContrasena)));
				businessDelegatorView.updateUsuarios(entity, null);
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);

				eliminarSesion();
				ctx.getExternalContext().redirect(contextPath + "/login.xhtml?loggedout=true");

			}

		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}		
		
		return "";
	}
	
	
	public void eliminarSesion() {

		FacesContext ctx = FacesContext.getCurrentInstance();
		HttpServletRequest peticion = (HttpServletRequest) ctx.getExternalContext().getRequest();
		HttpServletResponse respuest = (HttpServletResponse) ctx.getExternalContext().getResponse();

		Cookie[] cookies = peticion.getCookies();

		for (Cookie cookie2 : cookies) {
			if ((cookie2.getName()).equals("JSESSIONID")) {
				cookie2.setMaxAge(0);
				respuest.addCookie(cookie2);
			}
		}

	}

	public String action_modify() {
		try {
			if (entity == null) {
				Long usuariosId = new Long(selectedUsuarios.getUsuarioId());
				entity = businessDelegatorView.getUsuarios(usuariosId);
			}

			Date date = new Date();
			BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			String passBd = entity.getContrasena();
			String password = txtContrasena.getValue().toString();

			if (passwordEncoder.matches(password, passBd)) {

				entity.setContrasena(passBd);
				entity.setEnabled(FacesUtils.checkString(txtEstado));
				entity.setFechaModificacion(date);
				entity.setLogin(FacesUtils.checkString(txtLogin));
				entity.setNombre(FacesUtils.checkString(txtNombre));
				entity.setTelefono(FacesUtils.checkString(txtTelefono));
				entity.setOficio(FacesUtils.checkString(txtOficio));
				entity.setNivelEducacion(FacesUtils.checkString(txtNivelEducacion));
				entity.setCorreoElectronico(FacesUtils.checkString(txtCorreoElectronico));

				 entity.setCompania((FacesUtils.checkLong(txtCompania) != null)
			                ? businessDelegatorView.getCompania(FacesUtils.checkLong(
			                		txtCompania)) : null);
				businessDelegatorView.updateUsuarios(entity, grpUser);
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);

			} else {

				entity.setContrasena(passwordEncoderGenerator(FacesUtils.checkString(txtContrasena)));
				entity.setEnabled(FacesUtils.checkString(txtEstado));
				entity.setFechaModificacion(date);
				entity.setLogin(FacesUtils.checkString(txtLogin));
				entity.setTelefono(FacesUtils.checkString(txtTelefono));
				entity.setOficio(FacesUtils.checkString(txtOficio));
				entity.setNivelEducacion(FacesUtils.checkString(txtNivelEducacion));
				entity.setCorreoElectronico(FacesUtils.checkString(txtCorreoElectronico));

				entity.setNombre(FacesUtils.checkString(txtNombre));
				 entity.setCompania((FacesUtils.checkLong(txtCompania) != null)
			                ? businessDelegatorView.getCompania(FacesUtils.checkLong(
			                		txtCompania)) : null);
				businessDelegatorView.updateUsuarios(entity, null);
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);

			}

		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedUsuarios = (UsuariosDTO) (evt.getComponent().getAttributes().get("selectedUsuarios"));

			Long usuariosId = new Long(selectedUsuarios.getUsuarioId());
			entity = businessDelegatorView.getUsuarios(usuariosId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long usuariosId = FacesUtils.checkLong(txtUsuariosId);
			entity = businessDelegatorView.getUsuarios(usuariosId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegatorView.deleteUsuarios(entity);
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

	

	public SelectOneMenu getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(SelectOneMenu txtCompania) {
		this.txtCompania = txtCompania;
	}

	public SelectItem[] getSelectCompania() throws Exception {

		if (selectCompania == null || selectCompania.length == 0) {

			Long companiaId = new Long(getCompaniaIdSession());
			Long userId = new Long(getUsuarioIdSession());

			try {

				Usuarios u = businessDelegatorView.getUsuarios(userId);

				if (u.getUsuarioId().equals(1L)) {

					Object[] condicion = { "estado", true, "A", "=" };
					List<Compania> lista = businessDelegatorView.findByCriteriaInCompania(condicion, null, null);
					selectCompania = new SelectItem[lista.size()];

					int i = 0;
					for (Compania compania : lista) {
						selectCompania[i] = new SelectItem(compania.getCompaniaId(), compania.getNombre());
						i++;
					}

				} else {

					Object[] condicion1 = { "compania", true, companiaId, "=" };
					List<Usuarios> lista1 = businessDelegatorView.findByCriteriaInUsuarios(condicion1, null, null);

					Object[] condicion = { "estado", true, "A", "=", "companiaId", true, companiaId, "=" };
					List<Compania> lista = businessDelegatorView.findByCriteriaInCompania(condicion, null, null);
					selectCompania = new SelectItem[lista.size()];

					int i = 0;
					for (Compania compania : lista) {
						if (compania!=null) {
							selectCompania[i] = new SelectItem(compania.getCompaniaId(), compania.getNombre());
							i++;
						}
					}
				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectCompania;
	}

	public List<Groups> getSelectedItemGrpUser() {

		if (selectedItemGrpUser == null || selectedItemGrpUser.size() == 0) {

			try {
				selectedItemGrpUser = businessDelegatorView.getGroups();

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}

		}

		return selectedItemGrpUser;
	}

	public void setSelectCompania(SelectItem[] selectCompania) {
		this.selectCompania = selectCompania;
	}

	public Password getTxtContrasena() {
		return txtContrasena;
	}

	public void setTxtContrasena(Password txtContrasena) {
		this.txtContrasena = txtContrasena;
	}

	public InputText getTxtEnabled() {
		return txtEnabled;
	}

	public void setTxtEnabled(InputText txtEnabled) {
		this.txtEnabled = txtEnabled;
	}

	public SelectOneRadio getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(SelectOneRadio txtEstado) {
		this.txtEstado = txtEstado;
	}

	public InputText getTxtLogin() {
		return txtLogin;
	}

	public void setTxtLogin(InputText txtLogin) {
		this.txtLogin = txtLogin;
	}

	public InputText getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(InputText txtNombre) {
		this.txtNombre = txtNombre;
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

	public InputText getTxtUsuariosId() {
		return txtUsuariosId;
	}

	public void setTxtUsuariosId(InputText txtUsuariosId) {
		this.txtUsuariosId = txtUsuariosId;
	}

	public List<UsuariosDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegatorView.getDataUsuarios();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<UsuariosDTO> usuariosDTO) {
		this.data = usuariosDTO;
	}

	public UsuariosDTO getSelectedUsuarios() {
		return selectedUsuarios;
	}

	public void setSelectedUsuarios(UsuariosDTO usuarios) {
		this.selectedUsuarios = usuarios;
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

 

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}

	public List<String> getGrpUser() {
		return grpUser;
	}

	public void setGrpUser(List<String> grpUser) {
		this.grpUser = grpUser;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getCompaniaIdUser() {
		return companiaIdUser;
	}

	public void setCompaniaIdUser(String companiaIdUser) {
		this.companiaIdUser = companiaIdUser;
	}

	public SelectOneRadio getTxtActivaCambioContrasena() {
		return txtActivaCambioContrasena;
	}

	public void setTxtActivaCambioContrasena(SelectOneRadio txtActivaCambioContrasena) {
		this.txtActivaCambioContrasena = txtActivaCambioContrasena;
	}

	public SelectOneMenu getTxtTurnoCampo() {
		return txtTurnoCampo;
	}

	public void setTxtTurnoCampo(SelectOneMenu txtTurnoCampo) {
		this.txtTurnoCampo = txtTurnoCampo;
	}

	public InputMask getTxtTelefono() {
		return txtTelefono;
	}

	public void setTxtTelefono(InputMask txtTelefono) {
		this.txtTelefono = txtTelefono;
	}

	public InputText getTxtCorreoElectronico() {
		return txtCorreoElectronico;
	}

	public void setTxtCorreoElectronico(InputText txtCorreoElectronico) {
		this.txtCorreoElectronico = txtCorreoElectronico;
	}

	public SelectOneMenu getTxtNivelEducacion() {
		return txtNivelEducacion;
	}

	public void setTxtNivelEducacion(SelectOneMenu txtNivelEducacion) {
		this.txtNivelEducacion = txtNivelEducacion;
	}

	public InputText getTxtOficio() {
		return txtOficio;
	}

	public void setTxtOficio(InputText txtOficio) {
		this.txtOficio = txtOficio;
	}
	

	public void listener_txtIdActualizarClave() {

		try {

			String login = FacesUtils.checkString(txtLogin).toUpperCase();
			Object[] condicion = { "login", true, login, "=" };
			List<Usuarios> lista = (login != null)
					? businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				FacesUtils.addInfoMessage("Puede proceder a modificar la clave de su usuario " + login );

			} else {
				FacesUtils.addErrorMessage(
						"El login digitado NO existe, si deseas puedes crear un nuevo registro con el login: "
								+ login);
			}

		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
			txtContrasena.setDisabled(false);
	//		txtEnabled.setDisabled(false);
			txtLogin.setDisabled(false);
		//	txtNombre.setDisabled(false);
		//	txtCompaniaId_Compania.setDisabled(false);
		//	txtNivelAutorizacion1.setDisabled(false);
		//	txtNivelAutorizacion2.setDisabled(false);
			// txtFechaCreacion.setDisabled(false);
			// txtFechaModificacion.setDisabled(false);
			txtUsuariosId.setDisabled(false);
			// txtPermisosMovil.setDisabled(false);

			btnSave.setDisabled(true);
		} else {

			contrasenaEdit = entity.getContrasena().toString();
			contrasena = entity.getContrasena().toString();
			txtUsuariosId.setValue(entity.getUsuarioId());
			txtUsuariosId.setDisabled(true);
			txtLogin.setValue(entity.getLogin());
			txtLogin.setDisabled(false);

			btnSave.setDisabled(false);
		}
	}

	
	public String action_modifyActualizarClave() {
		try {
			if (entity == null) {
				Long usuarioId = new Long(selectedUsuarios.getUsuarioId());
				entity = businessDelegatorView.getUsuarios(usuarioId);
			}

			String nuevaContrasena = contrasena;
			
			if (nuevaContrasena.substring(0, 4).equals(contrasenaEdit.substring(0, 4))) {

				entity.setContrasena(entity.getContrasena().toString());
				businessDelegatorView.updateUsuarios(entity, null);
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);

			} else {
				
				entity.setContrasena(passwordEncoderGenerator(nuevaContrasena));
				businessDelegatorView.updateUsuarios(entity, null);
				FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
				
				
			}

		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String getContrasenaEdit() {
		return contrasenaEdit;
	}

	public void setContrasenaEdit(String contrasenaEdit) {
		this.contrasenaEdit = contrasenaEdit;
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
