package co.com.arcosoft.modelo.control;
 
import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.AlternativaStaDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaStaDTO;
import co.com.arcosoft.utilities.Utilities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Scope;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;


/**
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
@Scope("singleton")
@Service("AlternativaStaLogic")
public class AlternativaStaLogic implements IAlternativaStaLogic {
    private static final Logger log = LoggerFactory.getLogger(AlternativaStaLogic.class);

    /**
     * DAO injected by Spring that manages AlternativaSta entities
     *
     */
    @Autowired
    private IAlternativaStaDAO alternativaStaDAO;

    /**
    * DAO injected by Spring that manages AlternativaBeneficios entities
    *
    */
    @Autowired
    private IAlternativaBeneficiosDAO alternativaBeneficiosDAO;

    /**
    * DAO injected by Spring that manages AlternativaCostos entities
    *
    */
    @Autowired
    private IAlternativaCostosDAO alternativaCostosDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisBeneficios entities
    *
    */
    @Autowired
    private IDatAnalisisBeneficiosDAO datAnalisisBeneficiosDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisCostos entities
    *
    */
    @Autowired
    private IDatAnalisisCostosDAO datAnalisisCostosDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisJerarquicoSubcriterio entities
    *
    */
    @Autowired
    private IDatAnalisisJerarquicoSubcriterioDAO datAnalisisJerarquicoSubcriterioDAO;

    /**
    * DAO injected by Spring that manages DatMatrizComparacionPares entities
    *
    */
    @Autowired
    private IDatMatrizComparacionParesDAO datMatrizComparacionParesDAO;

    /**
    * DAO injected by Spring that manages ProyectoAlternativaSta entities
    *
    */
    @Autowired
    private IProyectoAlternativaStaDAO proyectoAlternativaStaDAO;

    /**
    * DAO injected by Spring that manages SubAlternativaSta entities
    *
    */
    @Autowired
    private ISubAlternativaStaDAO subAlternativaStaDAO;

    @Transactional(readOnly = true)
    public List<AlternativaSta> getAlternativaSta() throws Exception {
        log.debug("finding all AlternativaSta instances");

        List<AlternativaSta> list = new ArrayList<AlternativaSta>();

        try {
            list = alternativaStaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all AlternativaSta failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "AlternativaSta");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,  List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta)
      throws Exception {
        log.debug("saving AlternativaSta instance");

        try {
            if ((entity.getAnioBase() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAnioBase(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("anioBase");
            }

            if ((entity.getAnioProyeccion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAnioProyeccion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "anioProyeccion");
            }

            if ((entity.getAreaDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAreaDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "areaDeInfiltracion");
            }

            if ((entity.getAreaDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAreaDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "areaDeInfiltracionProy");
            }

            if ((entity.getCargaDbo5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDbo5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDbo5");
            }

            if ((entity.getCargaDbo5Proy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDbo5Proy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDbo5Proy");
            }

            if ((entity.getCargaDqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDqo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cargaDqo");
            }

            if ((entity.getCargaDqoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDqoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDqoProy");
            }

            if ((entity.getCargaSst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaSst(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cargaSst");
            }

            if ((entity.getCargaSstProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaSstProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaSstProy");
            }

            if ((entity.getCaudalDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalDeInfiltracion");
            }

            if ((entity.getCaudalDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalDeInfiltracionProy");
            }

            if ((entity.getCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximo");
            }

            if ((entity.getCaudalMaximoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoProy");
            }

            if ((entity.getCaudalMedioDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMedioDiario(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMedioDiario");
            }

            if ((entity.getCaudalMedioDiarioProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMedioDiarioProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMedioDiarioProy");
            }

            if ((entity.getCaudalNoResidencial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalNoResidencial(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalNoResidencial");
            }

            if ((entity.getCaudalNoResidencialProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalNoResidencialProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalNoResidencialProy");
            }

            if ((entity.getCaudalonDeAguaResidencialDomestica() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalonDeAguaResidencialDomestica(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalonDeAguaResidencialDomestica");
            }

            if ((entity.getCaudalonDeAguaResidencialDomesticaProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalonDeAguaResidencialDomesticaProy(), 12,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalonDeAguaResidencialDomesticaProy");
            }

            if ((entity.getCodigo() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
                        20) == false)) {
                throw new ZMessManager().new NotValidFormatException("codigo");
            }

            if ((entity.getCoeficienteDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficienteDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficienteDeInfiltracion");
            }

            if ((entity.getCoeficienteDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficienteDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficienteDeInfiltracionProy");
            }

            if ((entity.getCoeficonDeRetorno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficonDeRetorno(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficonDeRetorno");
            }

            if ((entity.getCoeficonDeRetornoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficonDeRetornoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficonDeRetornoProy");
            }

            if ((entity.getCostoInversionAlcantarillado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoInversionAlcantarillado(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "costoInversionAlcantarillado");
            }

            if ((entity.getCostoInversionPtar() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoInversionPtar(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "costoInversionPtar");
            }

            if ((entity.getCostoOM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoOM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("costoOM");
            }

            if ((entity.getCostoOm() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoOm(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("costoOm");
            }

            if ((entity.getDbo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDbo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dbo");
            }

            if ((entity.getDboProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDboProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dboProy");
            }

            if ((entity.getDescripcion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescripcion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descripcion");
            }

            if ((entity.getDotacionNeta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDotacionNeta(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dotacionNeta");
            }

            if ((entity.getDotacionNetaProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDotacionNetaProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dotacionNetaProy");
            }

            if ((entity.getDqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDqo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dqo");
            }

            if ((entity.getDqoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDqoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dqoProy");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getFactorMayoracionDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFactorMayoracionDiario(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "factorMayoracionDiario");
            }

            if ((entity.getFactorMayoracionDiarioProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFactorMayoracionDiarioProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "factorMayoracionDiarioProy");
            }

            if ((entity.getInfoAdicional() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional");
            }

            if ((entity.getInfoAdicional2() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional2(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional2");
            }

            if ((entity.getNombre() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getNombre(),
                        300) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getPoblacionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPoblacionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "poblacionProy");
            }

            if ((entity.getSst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSst(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("sst");
            }

            if ((entity.getSstProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSstProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("sstProy");
            }

            if ((entity.getTieneSubAlternativas() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTieneSubAlternativas(), 20) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tieneSubAlternativas");
            }

            if ((entity.getTipoTecnologia() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoTecnologia(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoTecnologia");
            }

            if ((entity.getTotalCostoInversion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoInversion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoInversion");
            }
 

            alternativaStaDAO.save(entity);

            if (dataAlternativaCostos != null) {

				for (AlternativaCostosDTO valorDto : dataAlternativaCostos) {

					if (valorDto.getAlternativaCostosId() == null) {

						AlternativaCostos valor = new AlternativaCostos();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setAlternativaCostosId(valorDto.getAlternativaCostosId());
						valor.setListaCostos(valorDto.getListaCostosId_ListaCostos());
						valor.setValorTotalCostos(valorDto.getValorTotalCostos());
						
						valor.setValorAnio0(valorDto.getValorAnio0());
						valor.setValorAnio1(valorDto.getValorAnio1());
						valor.setValorAnio2(valorDto.getValorAnio2());
						valor.setValorAnio3(valorDto.getValorAnio3());
						valor.setValorAnio4(valorDto.getValorAnio4());
						valor.setValorAnio5(valorDto.getValorAnio5());
						valor.setValorAnio6(valorDto.getValorAnio6());
						valor.setValorAnio7(valorDto.getValorAnio7());
						valor.setValorAnio8(valorDto.getValorAnio8());
						valor.setValorAnio9(valorDto.getValorAnio9());
						valor.setValorAnio10(valorDto.getValorAnio10());
						valor.setValorAnio11(valorDto.getValorAnio11());
						valor.setValorAnio12(valorDto.getValorAnio12());
						valor.setValorAnio13(valorDto.getValorAnio13());
						valor.setValorAnio14(valorDto.getValorAnio14());
						valor.setValorAnio15(valorDto.getValorAnio15());
						valor.setValorAnio16(valorDto.getValorAnio16());
						valor.setValorAnio17(valorDto.getValorAnio17());
						valor.setValorAnio18(valorDto.getValorAnio18());
						valor.setValorAnio19(valorDto.getValorAnio19());
						valor.setValorAnio20(valorDto.getValorAnio20());
						valor.setValorAnio21(valorDto.getValorAnio21());
						valor.setValorAnio22(valorDto.getValorAnio22());
						valor.setValorAnio23(valorDto.getValorAnio23());
						valor.setValorAnio24(valorDto.getValorAnio24());
						valor.setValorAnio25(valorDto.getValorAnio25());
						valor.setValorAnio26(valorDto.getValorAnio26());
						valor.setValorAnio27(valorDto.getValorAnio27());
						valor.setValorAnio28(valorDto.getValorAnio28());
						valor.setValorAnio29(valorDto.getValorAnio29());
						valor.setTasaProyeccionVpn(valorDto.getTasaProyeccionVpn());
						valor.setValorVpn(valorDto.getValorVpn());

						
						valor.setAlternativaSta(entity);
						alternativaCostosDAO.save(valor);
					}

				}
			}
            
            if (dataAlternativaBeneficios != null) {

				for (AlternativaBeneficiosDTO valorDto : dataAlternativaBeneficios) {

					if (valorDto.getAlternativaBeneficiosId() == null) {

						AlternativaBeneficios valor = new AlternativaBeneficios();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setAlternativaBeneficiosId(valorDto.getAlternativaBeneficiosId());
						valor.setListaBeneficios(valorDto.getListaBeneficiosId_ListaBeneficios());
						valor.setValorTotalBeneficios(valorDto.getValorTotalBeneficios());
						valor.setValorAnio0(valorDto.getValorAnio0());
						valor.setValorAnio1(valorDto.getValorAnio1());
						valor.setValorAnio2(valorDto.getValorAnio2());
						valor.setValorAnio3(valorDto.getValorAnio3());
						valor.setValorAnio4(valorDto.getValorAnio4());
						valor.setValorAnio5(valorDto.getValorAnio5());
						valor.setValorAnio6(valorDto.getValorAnio6());
						valor.setValorAnio7(valorDto.getValorAnio7());
						valor.setValorAnio8(valorDto.getValorAnio8());
						valor.setValorAnio9(valorDto.getValorAnio9());
						valor.setValorAnio10(valorDto.getValorAnio10());
						valor.setValorAnio11(valorDto.getValorAnio11());
						valor.setValorAnio12(valorDto.getValorAnio12());
						valor.setValorAnio13(valorDto.getValorAnio13());
						valor.setValorAnio14(valorDto.getValorAnio14());
						valor.setValorAnio15(valorDto.getValorAnio15());
						valor.setValorAnio16(valorDto.getValorAnio16());
						valor.setValorAnio17(valorDto.getValorAnio17());
						valor.setValorAnio18(valorDto.getValorAnio18());
						valor.setValorAnio19(valorDto.getValorAnio19());
						valor.setValorAnio20(valorDto.getValorAnio20());
						valor.setValorAnio21(valorDto.getValorAnio21());
						valor.setValorAnio22(valorDto.getValorAnio22());
						valor.setValorAnio23(valorDto.getValorAnio23());
						valor.setValorAnio24(valorDto.getValorAnio24());
						valor.setValorAnio25(valorDto.getValorAnio25());
						valor.setValorAnio26(valorDto.getValorAnio26());
						valor.setValorAnio27(valorDto.getValorAnio27());
						valor.setValorAnio28(valorDto.getValorAnio28());
						valor.setValorAnio29(valorDto.getValorAnio29());
						valor.setTasaProyeccionVpn(valorDto.getTasaProyeccionVpn());
						valor.setValorVpn(valorDto.getValorVpn());

						valor.setAlternativaSta(entity);
						alternativaBeneficiosDAO.save(valor);
					}

				}
			}
            
            if (dataAlternativaSubAlternativaSta != null) {

				for (SubAlternativaStaDTO valorDto : dataAlternativaSubAlternativaSta) {

					if (valorDto.getSubAlternativaStaId() == null) {

						SubAlternativaSta valor = new SubAlternativaSta();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setSubAlternativaStaId(valorDto.getSubAlternativaStaId());
						valor.setNombre(valorDto.getNombre());
						valor.setDescripcion(valorDto.getDescripcion());
						valor.setAlternativaSta(entity);
						subAlternativaStaDAO.save(valor);
					}

				}
            }
            log.debug("save AlternativaSta successful");
        } catch (Exception e) {
            log.error("save AlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteAlternativaSta(AlternativaSta entity)
        throws Exception {
        log.debug("deleting AlternativaSta instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion("AlternativaSta");
        }

        if (entity.getAlternativaStaId() == null) {
            throw new ZMessManager().new EmptyFieldException("alternativaStaId");
        }

        List<AlternativaBeneficios> alternativaBeneficioses = null;
        List<AlternativaCostos> alternativaCostoses = null;
        List<DatAnalisisBeneficios> datAnalisisBeneficioses = null;
        List<DatAnalisisCostos> datAnalisisCostoses = null;
        List<DatAnalisisJerarquicoSubcriterio> datAnalisisJerarquicoSubcriterios =
            null;
        List<DatMatrizComparacionPares> datMatrizComparacionPareses = null;
        List<ProyectoAlternativaSta> proyectoAlternativaStas = null;
        List<SubAlternativaSta> subAlternativaStas = null;

        try {
            alternativaBeneficioses = alternativaBeneficiosDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(alternativaBeneficioses) == true) {
                throw new ZMessManager().new DeletingException(
                    "alternativaBeneficioses");
            }

            alternativaCostoses = alternativaCostosDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(alternativaCostoses) == true) {
                throw new ZMessManager().new DeletingException(
                    "alternativaCostoses");
            }

            datAnalisisBeneficioses = datAnalisisBeneficiosDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(datAnalisisBeneficioses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisBeneficioses");
            }

            datAnalisisCostoses = datAnalisisCostosDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(datAnalisisCostoses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisCostoses");
            }

            datAnalisisJerarquicoSubcriterios = datAnalisisJerarquicoSubcriterioDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(datAnalisisJerarquicoSubcriterios) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisJerarquicoSubcriterios");
            }

            datMatrizComparacionPareses = datMatrizComparacionParesDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(datMatrizComparacionPareses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datMatrizComparacionPareses");
            }

            proyectoAlternativaStas = proyectoAlternativaStaDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(proyectoAlternativaStas) == true) {
                throw new ZMessManager().new DeletingException(
                    "proyectoAlternativaStas");
            }

            subAlternativaStas = subAlternativaStaDAO.findByProperty("alternativaSta.alternativaStaId",
                    entity.getAlternativaStaId());

            if (Utilities.validationsList(subAlternativaStas) == true) {
                throw new ZMessManager().new DeletingException(
                    "subAlternativaStas");
            }

            alternativaStaDAO.delete(entity);

            log.debug("delete AlternativaSta successful");
        } catch (Exception e) {
            log.error("delete AlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,  List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta)

        throws Exception {
        log.debug("updating AlternativaSta instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "AlternativaSta");
            }

            if ((entity.getAnioBase() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAnioBase(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("anioBase");
            }

            if ((entity.getAnioProyeccion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAnioProyeccion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "anioProyeccion");
            }

            if ((entity.getAreaDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAreaDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "areaDeInfiltracion");
            }

            if ((entity.getAreaDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getAreaDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "areaDeInfiltracionProy");
            }

            if ((entity.getCargaDbo5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDbo5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDbo5");
            }

            if ((entity.getCargaDbo5Proy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDbo5Proy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDbo5Proy");
            }

            if ((entity.getCargaDqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDqo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cargaDqo");
            }

            if ((entity.getCargaDqoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaDqoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaDqoProy");
            }

            if ((entity.getCargaSst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaSst(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cargaSst");
            }

            if ((entity.getCargaSstProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCargaSstProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cargaSstProy");
            }

            if ((entity.getCaudalDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalDeInfiltracion");
            }

            if ((entity.getCaudalDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalDeInfiltracionProy");
            }

            if ((entity.getCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximo");
            }

            if ((entity.getCaudalMaximoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoProy");
            }

            if ((entity.getCaudalMedioDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMedioDiario(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMedioDiario");
            }

            if ((entity.getCaudalMedioDiarioProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMedioDiarioProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMedioDiarioProy");
            }

            if ((entity.getCaudalNoResidencial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalNoResidencial(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalNoResidencial");
            }

            if ((entity.getCaudalNoResidencialProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalNoResidencialProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalNoResidencialProy");
            }

            if ((entity.getCaudalonDeAguaResidencialDomestica() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalonDeAguaResidencialDomestica(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalonDeAguaResidencialDomestica");
            }

            if ((entity.getCaudalonDeAguaResidencialDomesticaProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalonDeAguaResidencialDomesticaProy(), 12,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalonDeAguaResidencialDomesticaProy");
            }

            if ((entity.getCodigo() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
                        20) == false)) {
                throw new ZMessManager().new NotValidFormatException("codigo");
            }

            if ((entity.getCoeficienteDeInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficienteDeInfiltracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficienteDeInfiltracion");
            }

            if ((entity.getCoeficienteDeInfiltracionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficienteDeInfiltracionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficienteDeInfiltracionProy");
            }

            if ((entity.getCoeficonDeRetorno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficonDeRetorno(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficonDeRetorno");
            }

            if ((entity.getCoeficonDeRetornoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCoeficonDeRetornoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "coeficonDeRetornoProy");
            }

            if ((entity.getCostoInversionAlcantarillado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoInversionAlcantarillado(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "costoInversionAlcantarillado");
            }

            if ((entity.getCostoInversionPtar() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoInversionPtar(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "costoInversionPtar");
            }

            if ((entity.getCostoOM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoOM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("costoOM");
            }

            if ((entity.getCostoOm() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCostoOm(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("costoOm");
            }

            if ((entity.getDbo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDbo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dbo");
            }

            if ((entity.getDboProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDboProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dboProy");
            }

            if ((entity.getDescripcion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescripcion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descripcion");
            }

            if ((entity.getDotacionNeta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDotacionNeta(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dotacionNeta");
            }

            if ((entity.getDotacionNetaProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDotacionNetaProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dotacionNetaProy");
            }

            if ((entity.getDqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDqo(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dqo");
            }

            if ((entity.getDqoProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDqoProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("dqoProy");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getFactorMayoracionDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFactorMayoracionDiario(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "factorMayoracionDiario");
            }

            if ((entity.getFactorMayoracionDiarioProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFactorMayoracionDiarioProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "factorMayoracionDiarioProy");
            }

            if ((entity.getInfoAdicional() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional");
            }

            if ((entity.getInfoAdicional2() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional2(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional2");
            }

            if ((entity.getNombre() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getNombre(),
                        300) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getPoblacionProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPoblacionProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "poblacionProy");
            }

            if ((entity.getSst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSst(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("sst");
            }

            if ((entity.getSstProy() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSstProy(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("sstProy");
            }

            if ((entity.getTieneSubAlternativas() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTieneSubAlternativas(), 20) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tieneSubAlternativas");
            }

            if ((entity.getTipoTecnologia() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoTecnologia(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoTecnologia");
            }

            if ((entity.getTotalCostoInversion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoInversion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoInversion");
            }

            alternativaStaDAO.update(entity);

            log.debug("update AlternativaSta successful");
        } catch (Exception e) {
            log.error("update AlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<AlternativaStaDTO> getDataAlternativaSta()
        throws Exception {
        try {
            List<AlternativaSta> alternativaSta = alternativaStaDAO.findAll();

            List<AlternativaStaDTO> alternativaStaDTO = new ArrayList<AlternativaStaDTO>();

            for (AlternativaSta alternativaStaTmp : alternativaSta) {
                AlternativaStaDTO alternativaStaDTO2 = new AlternativaStaDTO();

                alternativaStaDTO2.setAlternativaStaId(alternativaStaTmp.getAlternativaStaId());
                
                alternativaStaDTO2.setPrimariosecun((alternativaStaTmp.getPrimariosecun() != null)
                        ? alternativaStaTmp.getPrimariosecun() : null);
                alternativaStaDTO2.setTipotecnologia2((alternativaStaTmp.getTipotecnologia2() != null)
                        ? alternativaStaTmp.getTipotecnologia2() : null);
                
                alternativaStaDTO2.setAnioBase((alternativaStaTmp.getAnioBase() != null)
                    ? alternativaStaTmp.getAnioBase() : null);
                alternativaStaDTO2.setAnioProyeccion((alternativaStaTmp.getAnioProyeccion() != null)
                    ? alternativaStaTmp.getAnioProyeccion() : null);
                alternativaStaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((alternativaStaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? alternativaStaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                alternativaStaDTO2.setApdcDbo5PercapitaKghabdia((alternativaStaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcDbo5PercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcDqoPercapitaKghabdia((alternativaStaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcDqoPercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcEcoliPercapitaUfchabdia((alternativaStaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? alternativaStaTmp.getApdcEcoliPercapitaUfchabdia() : null);
                alternativaStaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((alternativaStaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? alternativaStaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                alternativaStaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((alternativaStaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                alternativaStaDTO2.setApdcSstPercapitaKghabdia((alternativaStaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcSstPercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcSulfatosPercapitaKghabdia((alternativaStaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcSulfatosPercapitaKghabdia() : null);
                alternativaStaDTO2.setAreaDeInfiltracion((alternativaStaTmp.getAreaDeInfiltracion() != null)
                    ? alternativaStaTmp.getAreaDeInfiltracion() : null);
                alternativaStaDTO2.setAreaDeInfiltracionProy((alternativaStaTmp.getAreaDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getAreaDeInfiltracionProy() : null);
                alternativaStaDTO2.setCargaDbo5((alternativaStaTmp.getCargaDbo5() != null)
                    ? alternativaStaTmp.getCargaDbo5() : null);
                alternativaStaDTO2.setCargaDbo5Proy((alternativaStaTmp.getCargaDbo5Proy() != null)
                    ? alternativaStaTmp.getCargaDbo5Proy() : null);
                alternativaStaDTO2.setCargaDqo((alternativaStaTmp.getCargaDqo() != null)
                    ? alternativaStaTmp.getCargaDqo() : null);
                alternativaStaDTO2.setCargaDqoProy((alternativaStaTmp.getCargaDqoProy() != null)
                    ? alternativaStaTmp.getCargaDqoProy() : null);
                alternativaStaDTO2.setCargaSst((alternativaStaTmp.getCargaSst() != null)
                    ? alternativaStaTmp.getCargaSst() : null);
                alternativaStaDTO2.setCargaSstProy((alternativaStaTmp.getCargaSstProy() != null)
                    ? alternativaStaTmp.getCargaSstProy() : null);
                alternativaStaDTO2.setCaudalDeInfiltracion((alternativaStaTmp.getCaudalDeInfiltracion() != null)
                    ? alternativaStaTmp.getCaudalDeInfiltracion() : null);
                alternativaStaDTO2.setCaudalDeInfiltracionProy((alternativaStaTmp.getCaudalDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getCaudalDeInfiltracionProy() : null);
                alternativaStaDTO2.setCaudalMaximo((alternativaStaTmp.getCaudalMaximo() != null)
                    ? alternativaStaTmp.getCaudalMaximo() : null);
                alternativaStaDTO2.setCaudalMaximoProy((alternativaStaTmp.getCaudalMaximoProy() != null)
                    ? alternativaStaTmp.getCaudalMaximoProy() : null);
                alternativaStaDTO2.setCaudalMedioDiario((alternativaStaTmp.getCaudalMedioDiario() != null)
                    ? alternativaStaTmp.getCaudalMedioDiario() : null);
                alternativaStaDTO2.setCaudalMedioDiarioProy((alternativaStaTmp.getCaudalMedioDiarioProy() != null)
                    ? alternativaStaTmp.getCaudalMedioDiarioProy() : null);
                alternativaStaDTO2.setCaudalNoResidencial((alternativaStaTmp.getCaudalNoResidencial() != null)
                    ? alternativaStaTmp.getCaudalNoResidencial() : null);
                alternativaStaDTO2.setCaudalNoResidencialProy((alternativaStaTmp.getCaudalNoResidencialProy() != null)
                    ? alternativaStaTmp.getCaudalNoResidencialProy() : null);
                alternativaStaDTO2.setCaudalonDeAguaResidencialDomestica((alternativaStaTmp.getCaudalonDeAguaResidencialDomestica() != null)
                    ? alternativaStaTmp.getCaudalonDeAguaResidencialDomestica()
                    : null);
                alternativaStaDTO2.setCaudalonDeAguaResidencialDomesticaProy((alternativaStaTmp.getCaudalonDeAguaResidencialDomesticaProy() != null)
                    ? alternativaStaTmp.getCaudalonDeAguaResidencialDomesticaProy()
                    : null);
                alternativaStaDTO2.setCcddDbo5AfluenteKgdia((alternativaStaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddDbo5AfluenteKgdia() : null);
                alternativaStaDTO2.setCcddDqoAfluenteKgdia((alternativaStaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddDqoAfluenteKgdia() : null);
                alternativaStaDTO2.setCcddSstAfluenteKgdia((alternativaStaTmp.getCcddSstAfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddSstAfluenteKgdia() : null);
                alternativaStaDTO2.setCcddTaTemperaturaAmbienteoc((alternativaStaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? alternativaStaTmp.getCcddTaTemperaturaAmbienteoc() : null);
                alternativaStaDTO2.setCcddTitemperaturaAfluenteoc((alternativaStaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? alternativaStaTmp.getCcddTitemperaturaAfluenteoc() : null);
                alternativaStaDTO2.setCdaColiformesFecalesUfc100ml((alternativaStaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? alternativaStaTmp.getCdaColiformesFecalesUfc100ml() : null);
                alternativaStaDTO2.setCdaDbomgl((alternativaStaTmp.getCdaDbomgl() != null)
                    ? alternativaStaTmp.getCdaDbomgl() : null);
                alternativaStaDTO2.setCdaDqomlg((alternativaStaTmp.getCdaDqomlg() != null)
                    ? alternativaStaTmp.getCdaDqomlg() : null);
                alternativaStaDTO2.setCdaEcoliUfc100Ml((alternativaStaTmp.getCdaEcoliUfc100Ml() != null)
                    ? alternativaStaTmp.getCdaEcoliUfc100Ml() : null);
                alternativaStaDTO2.setCdaHuevosDeHelmintosHuevoslitro((alternativaStaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? alternativaStaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                alternativaStaDTO2.setCdaNitrogenoTotalmgl((alternativaStaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? alternativaStaTmp.getCdaNitrogenoTotalmgl() : null);
                alternativaStaDTO2.setCdaPh((alternativaStaTmp.getCdaPh() != null)
                    ? alternativaStaTmp.getCdaPh() : null);
                alternativaStaDTO2.setCdaSstmgl((alternativaStaTmp.getCdaSstmgl() != null)
                    ? alternativaStaTmp.getCdaSstmgl() : null);
                alternativaStaDTO2.setCdaSulfatosmgl((alternativaStaTmp.getCdaSulfatosmgl() != null)
                    ? alternativaStaTmp.getCdaSulfatosmgl() : null);
                alternativaStaDTO2.setCdaTemperatura((alternativaStaTmp.getCdaTemperatura() != null)
                    ? alternativaStaTmp.getCdaTemperatura() : null);
                alternativaStaDTO2.setCddAreaComercial((alternativaStaTmp.getCddAreaComercial() != null)
                    ? alternativaStaTmp.getCddAreaComercial() : null);
                alternativaStaDTO2.setCddAreaIndustrial((alternativaStaTmp.getCddAreaIndustrial() != null)
                    ? alternativaStaTmp.getCddAreaIndustrial() : null);
                alternativaStaDTO2.setCddAreaInfiltracionHas((alternativaStaTmp.getCddAreaInfiltracionHas() != null)
                    ? alternativaStaTmp.getCddAreaInfiltracionHas() : null);
                alternativaStaDTO2.setCddAreaInstitucionales((alternativaStaTmp.getCddAreaInstitucionales() != null)
                    ? alternativaStaTmp.getCddAreaInstitucionales() : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesComerciales((alternativaStaTmp.getCddCaudalDeAguasResidualesComerciales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesComerciales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesDomesticas((alternativaStaTmp.getCddCaudalDeAguasResidualesDomesticas() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesDomesticas()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesIndustriales((alternativaStaTmp.getCddCaudalDeAguasResidualesIndustriales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesIndustriales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesInstitucionales((alternativaStaTmp.getCddCaudalDeAguasResidualesInstitucionales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesInstitucionales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeInfiltracionLs((alternativaStaTmp.getCddCaudalDeInfiltracionLs() != null)
                    ? alternativaStaTmp.getCddCaudalDeInfiltracionLs() : null);
                alternativaStaDTO2.setCddCaudalTotalDeAguasResiduales((alternativaStaTmp.getCddCaudalTotalDeAguasResiduales() != null)
                    ? alternativaStaTmp.getCddCaudalTotalDeAguasResiduales()
                    : null);
                alternativaStaDTO2.setCddCoberturaDeAlcantarillado((alternativaStaTmp.getCddCoberturaDeAlcantarillado() != null)
                    ? alternativaStaTmp.getCddCoberturaDeAlcantarillado() : null);
                alternativaStaDTO2.setCddDotacionNeta((alternativaStaTmp.getCddDotacionNeta() != null)
                    ? alternativaStaTmp.getCddDotacionNeta() : null);
                alternativaStaDTO2.setCddFactorDeRetorno((alternativaStaTmp.getCddFactorDeRetorno() != null)
                    ? alternativaStaTmp.getCddFactorDeRetorno() : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesComerciales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesComerciales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesComerciales()
                    : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesIndustriales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesInstitucionales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                alternativaStaDTO2.setCddInfiltracionLshas((alternativaStaTmp.getCddInfiltracionLshas() != null)
                    ? alternativaStaTmp.getCddInfiltracionLshas() : null);
                alternativaStaDTO2.setCddQmedioLs((alternativaStaTmp.getCddQmedioLs() != null)
                    ? alternativaStaTmp.getCddQmedioLs() : null);
                alternativaStaDTO2.setCodigo((alternativaStaTmp.getCodigo() != null)
                    ? alternativaStaTmp.getCodigo() : null);
                alternativaStaDTO2.setCoeficienteDeInfiltracion((alternativaStaTmp.getCoeficienteDeInfiltracion() != null)
                    ? alternativaStaTmp.getCoeficienteDeInfiltracion() : null);
                alternativaStaDTO2.setCoeficienteDeInfiltracionProy((alternativaStaTmp.getCoeficienteDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getCoeficienteDeInfiltracionProy() : null);
                alternativaStaDTO2.setCoeficonDeRetorno((alternativaStaTmp.getCoeficonDeRetorno() != null)
                    ? alternativaStaTmp.getCoeficonDeRetorno() : null);
                alternativaStaDTO2.setCoeficonDeRetornoProy((alternativaStaTmp.getCoeficonDeRetornoProy() != null)
                    ? alternativaStaTmp.getCoeficonDeRetornoProy() : null);
                alternativaStaDTO2.setCompania((alternativaStaTmp.getCompania() != null)
                    ? alternativaStaTmp.getCompania() : null);
                alternativaStaDTO2.setCostoInversionAlcantarillado((alternativaStaTmp.getCostoInversionAlcantarillado() != null)
                    ? alternativaStaTmp.getCostoInversionAlcantarillado() : null);
                alternativaStaDTO2.setCostoInversionPtar((alternativaStaTmp.getCostoInversionPtar() != null)
                    ? alternativaStaTmp.getCostoInversionPtar() : null);
                alternativaStaDTO2.setCostoOM((alternativaStaTmp.getCostoOM() != null)
                    ? alternativaStaTmp.getCostoOM() : null);
                alternativaStaDTO2.setCostoOm((alternativaStaTmp.getCostoOm() != null)
                    ? alternativaStaTmp.getCostoOm() : null);
                alternativaStaDTO2.setDbo((alternativaStaTmp.getDbo() != null)
                    ? alternativaStaTmp.getDbo() : null);
                alternativaStaDTO2.setDboProy((alternativaStaTmp.getDboProy() != null)
                    ? alternativaStaTmp.getDboProy() : null);
                alternativaStaDTO2.setDdAniocenso((alternativaStaTmp.getDdAniocenso() != null)
                    ? alternativaStaTmp.getDdAniocenso() : null);
                alternativaStaDTO2.setDdCenso2018((alternativaStaTmp.getDdCenso2018() != null)
                    ? alternativaStaTmp.getDdCenso2018() : null);
                alternativaStaDTO2.setDdMunicipio((alternativaStaTmp.getDdMunicipio() != null)
                    ? alternativaStaTmp.getDdMunicipio() : null);
                alternativaStaDTO2.setDdNumeroDeHabitantesPorVivienda((alternativaStaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? alternativaStaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                alternativaStaDTO2.setDdNumeroDeUsuarios((alternativaStaTmp.getDdNumeroDeUsuarios() != null)
                    ? alternativaStaTmp.getDdNumeroDeUsuarios() : null);
                alternativaStaDTO2.setDdPeriodoDeDisenio((alternativaStaTmp.getDdPeriodoDeDisenio() != null)
                    ? alternativaStaTmp.getDdPeriodoDeDisenio() : null);
                alternativaStaDTO2.setDdPlanta((alternativaStaTmp.getDdPlanta() != null)
                    ? alternativaStaTmp.getDdPlanta() : null);
                alternativaStaDTO2.setDdPoblacionActual((alternativaStaTmp.getDdPoblacionActual() != null)
                    ? alternativaStaTmp.getDdPoblacionActual() : null);
                alternativaStaDTO2.setDdPoblacionEsperada((alternativaStaTmp.getDdPoblacionEsperada() != null)
                    ? alternativaStaTmp.getDdPoblacionEsperada() : null);
                alternativaStaDTO2.setDdTasaGeometrica((alternativaStaTmp.getDdTasaGeometrica() != null)
                    ? alternativaStaTmp.getDdTasaGeometrica() : null);
                alternativaStaDTO2.setDdcCaudalDeCadaReactor((alternativaStaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? alternativaStaTmp.getDdcCaudalDeCadaReactor() : null);
                alternativaStaDTO2.setDdcCaudalDeDiseniols((alternativaStaTmp.getDdcCaudalDeDiseniols() != null)
                    ? alternativaStaTmp.getDdcCaudalDeDiseniols() : null);
                alternativaStaDTO2.setDdcCaudalMaximols((alternativaStaTmp.getDdcCaudalMaximols() != null)
                    ? alternativaStaTmp.getDdcCaudalMaximols() : null);
                alternativaStaDTO2.setDdcCaudalMediols((alternativaStaTmp.getDdcCaudalMediols() != null)
                    ? alternativaStaTmp.getDdcCaudalMediols() : null);
                alternativaStaDTO2.setDdcDboMgl((alternativaStaTmp.getDdcDboMgl() != null)
                    ? alternativaStaTmp.getDdcDboMgl() : null);
                alternativaStaDTO2.setDdcDqoMgl((alternativaStaTmp.getDdcDqoMgl() != null)
                    ? alternativaStaTmp.getDdcDqoMgl() : null);
                alternativaStaDTO2.setDdcNumeroDeUnidades((alternativaStaTmp.getDdcNumeroDeUnidades() != null)
                    ? alternativaStaTmp.getDdcNumeroDeUnidades() : null);
                alternativaStaDTO2.setDdcSstMgl((alternativaStaTmp.getDdcSstMgl() != null)
                    ? alternativaStaTmp.getDdcSstMgl() : null);
                alternativaStaDTO2.setDescripcion((alternativaStaTmp.getDescripcion() != null)
                    ? alternativaStaTmp.getDescripcion() : null);
                alternativaStaDTO2.setDotacionNeta((alternativaStaTmp.getDotacionNeta() != null)
                    ? alternativaStaTmp.getDotacionNeta() : null);
                alternativaStaDTO2.setDotacionNetaProy((alternativaStaTmp.getDotacionNetaProy() != null)
                    ? alternativaStaTmp.getDotacionNetaProy() : null);
                alternativaStaDTO2.setDqo((alternativaStaTmp.getDqo() != null)
                    ? alternativaStaTmp.getDqo() : null);
                alternativaStaDTO2.setDqoProy((alternativaStaTmp.getDqoProy() != null)
                    ? alternativaStaTmp.getDqoProy() : null);
                alternativaStaDTO2.setEstado((alternativaStaTmp.getEstado() != null)
                    ? alternativaStaTmp.getEstado() : null);
                alternativaStaDTO2.setFactorMayoracionDiario((alternativaStaTmp.getFactorMayoracionDiario() != null)
                    ? alternativaStaTmp.getFactorMayoracionDiario() : null);
                alternativaStaDTO2.setFactorMayoracionDiarioProy((alternativaStaTmp.getFactorMayoracionDiarioProy() != null)
                    ? alternativaStaTmp.getFactorMayoracionDiarioProy() : null);
                alternativaStaDTO2.setFechaCreacion(alternativaStaTmp.getFechaCreacion());
                alternativaStaDTO2.setFechaModificacion(alternativaStaTmp.getFechaModificacion());
                alternativaStaDTO2.setInfoAdicional((alternativaStaTmp.getInfoAdicional() != null)
                    ? alternativaStaTmp.getInfoAdicional() : null);
                alternativaStaDTO2.setInfoAdicional2((alternativaStaTmp.getInfoAdicional2() != null)
                    ? alternativaStaTmp.getInfoAdicional2() : null);
                alternativaStaDTO2.setNombre((alternativaStaTmp.getNombre() != null)
                    ? alternativaStaTmp.getNombre() : null);
                alternativaStaDTO2.setPoblacionProy((alternativaStaTmp.getPoblacionProy() != null)
                    ? alternativaStaTmp.getPoblacionProy() : null);
                alternativaStaDTO2.setSst((alternativaStaTmp.getSst() != null)
                    ? alternativaStaTmp.getSst() : null);
                alternativaStaDTO2.setSstProy((alternativaStaTmp.getSstProy() != null)
                    ? alternativaStaTmp.getSstProy() : null);
                alternativaStaDTO2.setTieneSubAlternativas((alternativaStaTmp.getTieneSubAlternativas() != null)
                    ? alternativaStaTmp.getTieneSubAlternativas() : null);
                alternativaStaDTO2.setTipoTecnologia((alternativaStaTmp.getTipoTecnologia() != null)
                    ? alternativaStaTmp.getTipoTecnologia() : null);
                alternativaStaDTO2.setTotalCostoInversion((alternativaStaTmp.getTotalCostoInversion() != null)
                    ? alternativaStaTmp.getTotalCostoInversion() : null);
                alternativaStaDTO2.setUsuarioCreacion((alternativaStaTmp.getUsuarioCreacion() != null)
                    ? alternativaStaTmp.getUsuarioCreacion() : null);
                alternativaStaDTO2.setUsuarioModificacion((alternativaStaTmp.getUsuarioModificacion() != null)
                    ? alternativaStaTmp.getUsuarioModificacion() : null);
                
                alternativaStaDTO2.setCaudalMaximoDiario((alternativaStaTmp.getCaudalMaximoDiario() != null)
                        ? alternativaStaTmp.getCaudalMaximoDiario()
                        : null);
                alternativaStaDTO2.setCaudalMaximoHorario((alternativaStaTmp.getCaudalMaximoHorario() != null)
                        ? alternativaStaTmp.getCaudalMaximoHorario()
                        : null);
                alternativaStaDTO2.setCaudalMaximoMensual((alternativaStaTmp.getCaudalMaximoMensual() != null)
                        ? alternativaStaTmp.getCaudalMaximoMensual()
                        : null);
                alternativaStaDTO2.setFmd((alternativaStaTmp.getFmd() != null)
                            ? alternativaStaTmp.getFmd() : null);
                alternativaStaDTO2.setFmdCalcu((alternativaStaTmp.getFmdCalcu() != null)
                            ? alternativaStaTmp.getFmdCalcu() : null);
                alternativaStaDTO2.setFmh((alternativaStaTmp.getFmh() != null)
                            ? alternativaStaTmp.getFmh() : null);
                alternativaStaDTO2.setFmhCalcu((alternativaStaTmp.getFmhCalcu() != null)
                            ? alternativaStaTmp.getFmhCalcu() : null);
                alternativaStaDTO2.setFmm((alternativaStaTmp.getFmm() != null)
                            ? alternativaStaTmp.getFmm() : null);
                    alternativaStaDTO2.setFmmCalcu((alternativaStaTmp.getFmmCalcu() != null)
                            ? alternativaStaTmp.getFmmCalcu() : null);
             
                
                    
                    
                
                alternativaStaDTO.add(alternativaStaDTO2);
            }

            return alternativaStaDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public AlternativaSta getAlternativaSta(Long alternativaStaId)
        throws Exception {
        log.debug("getting AlternativaSta instance");

        AlternativaSta entity = null;

        try {
            entity = alternativaStaDAO.findById(alternativaStaId);
        } catch (Exception e) {
            log.error("get AlternativaSta failed", e);
            throw new ZMessManager().new FindingException("AlternativaSta");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<AlternativaSta> findPageAlternativaSta(String sortColumnName,
        boolean sortAscending, int startRow, int maxResults)
        throws Exception {
        List<AlternativaSta> entity = null;

        try {
            entity = alternativaStaDAO.findPage(sortColumnName, sortAscending,
                    startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaSta Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberAlternativaSta() throws Exception {
        Long entity = null;

        try {
            entity = alternativaStaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaSta Count");
        } finally {
        }

        return entity;
    }

    /**
    *
    * @param varibles
    *            este arreglo debera tener:
    *
    * [0] = String variable = (String) varibles[i]; representa como se llama la
    * variable en el pojo
    *
    * [1] = Boolean booVariable = (Boolean) varibles[i + 1]; representa si el
    * valor necesita o no ''(comillas simples)usado para campos de tipo string
    *
    * [2] = Object value = varibles[i + 2]; representa el valor que se va a
    * buscar en la BD
    *
    * [3] = String comparator = (String) varibles[i + 3]; representa que tipo
    * de busqueda voy a hacer.., ejemplo: where nombre=william o where nombre<>william,
        * en este campo iria el tipo de comparador que quiero si es = o <>
            *
            * Se itera de 4 en 4..., entonces 4 registros del arreglo representan 1
            * busqueda en un campo, si se ponen mas pues el continuara buscando en lo
            * que se le ingresen en los otros 4
            *
            *
            * @param variablesBetween
            *
            * la diferencia son estas dos posiciones
            *
            * [0] = String variable = (String) varibles[j]; la variable ne la BD que va
            * a ser buscada en un rango
            *
            * [1] = Object value = varibles[j + 1]; valor 1 para buscar en un rango
            *
            * [2] = Object value2 = varibles[j + 2]; valor 2 para buscar en un rango
            * ejempolo: a > 1 and a < 5 --> 1 seria value y 5 seria value2
                *
                * [3] = String comparator1 = (String) varibles[j + 3]; comparador 1
                * ejemplo: a comparator1 1 and a < 5
                    *
                    * [4] = String comparator2 = (String) varibles[j + 4]; comparador 2
                    * ejemplo: a comparador1>1  and a comparador2<5  (el original: a > 1 and a <
                            * 5) *
                            * @param variablesBetweenDates(en
                            *            este caso solo para mysql)
                            *  [0] = String variable = (String) varibles[k]; el nombre de la variable que hace referencia a
                            *            una fecha
                            *
                            * [1] = Object object1 = varibles[k + 2]; fecha 1 a comparar(deben ser
                            * dates)
                            *
                            * [2] = Object object2 = varibles[k + 3]; fecha 2 a comparar(deben ser
                            * dates)
                            *
                            * esto hace un between entre las dos fechas.
                            *
                            * @return lista con los objetos que se necesiten
                            * @throws Exception
                            */
    @Transactional(readOnly = true)
    public List<AlternativaSta> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<AlternativaSta> list = new ArrayList<AlternativaSta>();
        String where = new String();
        String tempWhere = new String();

        if (variables != null) {
            for (int i = 0; i < variables.length; i++) {
                if ((variables[i] != null) && (variables[i + 1] != null) &&
                        (variables[i + 2] != null) &&
                        (variables[i + 3] != null)) {
                    String variable = (String) variables[i];
                    Boolean booVariable = (Boolean) variables[i + 1];
                    Object value = variables[i + 2];
                    String comparator = (String) variables[i + 3];

                    if (booVariable.booleanValue()) {
                        tempWhere = (tempWhere.length() == 0)
                            ? ("(model." + variable + " " + comparator + " \'" +
                            value + "\' )")
                            : (tempWhere + " AND (model." + variable + " " +
                            comparator + " \'" + value + "\' )");
                    } else {
                        tempWhere = (tempWhere.length() == 0)
                            ? ("(model." + variable + " " + comparator + " " +
                            value + " )")
                            : (tempWhere + " AND (model." + variable + " " +
                            comparator + " " + value + " )");
                    }
                }

                i = i + 3;
            }
        }

        if (variablesBetween != null) {
            for (int j = 0; j < variablesBetween.length; j++) {
                if ((variablesBetween[j] != null) &&
                        (variablesBetween[j + 1] != null) &&
                        (variablesBetween[j + 2] != null) &&
                        (variablesBetween[j + 3] != null) &&
                        (variablesBetween[j + 4] != null)) {
                    String variable = (String) variablesBetween[j];
                    Object value = variablesBetween[j + 1];
                    Object value2 = variablesBetween[j + 2];
                    String comparator1 = (String) variablesBetween[j + 3];
                    String comparator2 = (String) variablesBetween[j + 4];
                    tempWhere = (tempWhere.length() == 0)
                        ? ("(" + value + " " + comparator1 + " " + variable +
                        " and " + variable + " " + comparator2 + " " + value2 +
                        " )")
                        : (tempWhere + " AND (" + value + " " + comparator1 +
                        " " + variable + " and " + variable + " " +
                        comparator2 + " " + value2 + " )");
                }

                j = j + 4;
            }
        }

        if (variablesBetweenDates != null) {
            for (int k = 0; k < variablesBetweenDates.length; k++) {
                if ((variablesBetweenDates[k] != null) &&
                        (variablesBetweenDates[k + 1] != null) &&
                        (variablesBetweenDates[k + 2] != null)) {
                    String variable = (String) variablesBetweenDates[k];
                    Object object1 = variablesBetweenDates[k + 1];
                    Object object2 = variablesBetweenDates[k + 2];
                    String value = null;
                    String value2 = null;

                    try {
                        Date date1 = (Date) object1;
                        Date date2 = (Date) object2;
                        value = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date1);
                        value2 = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date2);
                    } catch (Exception e) {
                        list = null;
                        throw e;
                    }

                    tempWhere = (tempWhere.length() == 0)
                        ? ("(model." + variable + " between \'" + value +
                        "\' and \'" + value2 + "\')")
                        : (tempWhere + " AND (model." + variable +
                        " between \'" + value + "\' and \'" + value2 + "\')");
                }

                k = k + 2;
            }
        }

        if (tempWhere.length() == 0) {
            where = null;
        } else {
            where = "(" + tempWhere + ")";
        }

        try {
            list = alternativaStaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<AlternativaStaDTO> getDataAlternativaStaByCompania(Long compania)
        throws Exception {
        try {
            List<AlternativaSta> alternativaSta = alternativaStaDAO.findByCriteria("compania= "+ compania);

            List<AlternativaStaDTO> alternativaStaDTO = new ArrayList<AlternativaStaDTO>();

            for (AlternativaSta alternativaStaTmp : alternativaSta) {
                AlternativaStaDTO alternativaStaDTO2 = new AlternativaStaDTO();

                alternativaStaDTO2.setAlternativaStaId(alternativaStaTmp.getAlternativaStaId());
                alternativaStaDTO2.setAnioBase((alternativaStaTmp.getAnioBase() != null)
                    ? alternativaStaTmp.getAnioBase() : null);
                
                alternativaStaDTO2.setPrimariosecun((alternativaStaTmp.getPrimariosecun() != null)
                        ? alternativaStaTmp.getPrimariosecun() : null);
                alternativaStaDTO2.setTipotecnologia2((alternativaStaTmp.getTipotecnologia2() != null)
                        ? alternativaStaTmp.getTipotecnologia2() : null);
                
                alternativaStaDTO2.setAnioProyeccion((alternativaStaTmp.getAnioProyeccion() != null)
                    ? alternativaStaTmp.getAnioProyeccion() : null);
                alternativaStaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((alternativaStaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? alternativaStaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                alternativaStaDTO2.setApdcDbo5PercapitaKghabdia((alternativaStaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcDbo5PercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcDqoPercapitaKghabdia((alternativaStaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcDqoPercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcEcoliPercapitaUfchabdia((alternativaStaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? alternativaStaTmp.getApdcEcoliPercapitaUfchabdia() : null);
                alternativaStaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((alternativaStaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? alternativaStaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                alternativaStaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((alternativaStaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                alternativaStaDTO2.setApdcSstPercapitaKghabdia((alternativaStaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcSstPercapitaKghabdia() : null);
                alternativaStaDTO2.setApdcSulfatosPercapitaKghabdia((alternativaStaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? alternativaStaTmp.getApdcSulfatosPercapitaKghabdia() : null);
                alternativaStaDTO2.setAreaDeInfiltracion((alternativaStaTmp.getAreaDeInfiltracion() != null)
                    ? alternativaStaTmp.getAreaDeInfiltracion() : null);
                alternativaStaDTO2.setAreaDeInfiltracionProy((alternativaStaTmp.getAreaDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getAreaDeInfiltracionProy() : null);
                alternativaStaDTO2.setCargaDbo5((alternativaStaTmp.getCargaDbo5() != null)
                    ? alternativaStaTmp.getCargaDbo5() : null);
                alternativaStaDTO2.setCargaDbo5Proy((alternativaStaTmp.getCargaDbo5Proy() != null)
                    ? alternativaStaTmp.getCargaDbo5Proy() : null);
                alternativaStaDTO2.setCargaDqo((alternativaStaTmp.getCargaDqo() != null)
                    ? alternativaStaTmp.getCargaDqo() : null);
                alternativaStaDTO2.setCargaDqoProy((alternativaStaTmp.getCargaDqoProy() != null)
                    ? alternativaStaTmp.getCargaDqoProy() : null);
                alternativaStaDTO2.setCargaSst((alternativaStaTmp.getCargaSst() != null)
                    ? alternativaStaTmp.getCargaSst() : null);
                alternativaStaDTO2.setCargaSstProy((alternativaStaTmp.getCargaSstProy() != null)
                    ? alternativaStaTmp.getCargaSstProy() : null);
                alternativaStaDTO2.setCaudalDeInfiltracion((alternativaStaTmp.getCaudalDeInfiltracion() != null)
                    ? alternativaStaTmp.getCaudalDeInfiltracion() : null);
                alternativaStaDTO2.setCaudalDeInfiltracionProy((alternativaStaTmp.getCaudalDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getCaudalDeInfiltracionProy() : null);
                alternativaStaDTO2.setCaudalMaximo((alternativaStaTmp.getCaudalMaximo() != null)
                    ? alternativaStaTmp.getCaudalMaximo() : null);
                alternativaStaDTO2.setCaudalMaximoProy((alternativaStaTmp.getCaudalMaximoProy() != null)
                    ? alternativaStaTmp.getCaudalMaximoProy() : null);
                alternativaStaDTO2.setCaudalMedioDiario((alternativaStaTmp.getCaudalMedioDiario() != null)
                    ? alternativaStaTmp.getCaudalMedioDiario() : null);
                alternativaStaDTO2.setCaudalMedioDiarioProy((alternativaStaTmp.getCaudalMedioDiarioProy() != null)
                    ? alternativaStaTmp.getCaudalMedioDiarioProy() : null);
                alternativaStaDTO2.setCaudalNoResidencial((alternativaStaTmp.getCaudalNoResidencial() != null)
                    ? alternativaStaTmp.getCaudalNoResidencial() : null);
                alternativaStaDTO2.setCaudalNoResidencialProy((alternativaStaTmp.getCaudalNoResidencialProy() != null)
                    ? alternativaStaTmp.getCaudalNoResidencialProy() : null);
                alternativaStaDTO2.setCaudalonDeAguaResidencialDomestica((alternativaStaTmp.getCaudalonDeAguaResidencialDomestica() != null)
                    ? alternativaStaTmp.getCaudalonDeAguaResidencialDomestica()
                    : null);
                alternativaStaDTO2.setCaudalonDeAguaResidencialDomesticaProy((alternativaStaTmp.getCaudalonDeAguaResidencialDomesticaProy() != null)
                    ? alternativaStaTmp.getCaudalonDeAguaResidencialDomesticaProy()
                    : null);
                alternativaStaDTO2.setCcddDbo5AfluenteKgdia((alternativaStaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddDbo5AfluenteKgdia() : null);
                alternativaStaDTO2.setCcddDqoAfluenteKgdia((alternativaStaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddDqoAfluenteKgdia() : null);
                alternativaStaDTO2.setCcddSstAfluenteKgdia((alternativaStaTmp.getCcddSstAfluenteKgdia() != null)
                    ? alternativaStaTmp.getCcddSstAfluenteKgdia() : null);
                alternativaStaDTO2.setCcddTaTemperaturaAmbienteoc((alternativaStaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? alternativaStaTmp.getCcddTaTemperaturaAmbienteoc() : null);
                alternativaStaDTO2.setCcddTitemperaturaAfluenteoc((alternativaStaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? alternativaStaTmp.getCcddTitemperaturaAfluenteoc() : null);
                alternativaStaDTO2.setCdaColiformesFecalesUfc100ml((alternativaStaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? alternativaStaTmp.getCdaColiformesFecalesUfc100ml() : null);
                alternativaStaDTO2.setCdaDbomgl((alternativaStaTmp.getCdaDbomgl() != null)
                    ? alternativaStaTmp.getCdaDbomgl() : null);
                alternativaStaDTO2.setCdaDqomlg((alternativaStaTmp.getCdaDqomlg() != null)
                    ? alternativaStaTmp.getCdaDqomlg() : null);
                alternativaStaDTO2.setCdaEcoliUfc100Ml((alternativaStaTmp.getCdaEcoliUfc100Ml() != null)
                    ? alternativaStaTmp.getCdaEcoliUfc100Ml() : null);
                alternativaStaDTO2.setCdaHuevosDeHelmintosHuevoslitro((alternativaStaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? alternativaStaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                alternativaStaDTO2.setCdaNitrogenoTotalmgl((alternativaStaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? alternativaStaTmp.getCdaNitrogenoTotalmgl() : null);
                alternativaStaDTO2.setCdaPh((alternativaStaTmp.getCdaPh() != null)
                    ? alternativaStaTmp.getCdaPh() : null);
                alternativaStaDTO2.setCdaSstmgl((alternativaStaTmp.getCdaSstmgl() != null)
                    ? alternativaStaTmp.getCdaSstmgl() : null);
                alternativaStaDTO2.setCdaSulfatosmgl((alternativaStaTmp.getCdaSulfatosmgl() != null)
                    ? alternativaStaTmp.getCdaSulfatosmgl() : null);
                alternativaStaDTO2.setCdaTemperatura((alternativaStaTmp.getCdaTemperatura() != null)
                    ? alternativaStaTmp.getCdaTemperatura() : null);
                alternativaStaDTO2.setCddAreaComercial((alternativaStaTmp.getCddAreaComercial() != null)
                    ? alternativaStaTmp.getCddAreaComercial() : null);
                alternativaStaDTO2.setCddAreaIndustrial((alternativaStaTmp.getCddAreaIndustrial() != null)
                    ? alternativaStaTmp.getCddAreaIndustrial() : null);
                alternativaStaDTO2.setCddAreaInfiltracionHas((alternativaStaTmp.getCddAreaInfiltracionHas() != null)
                    ? alternativaStaTmp.getCddAreaInfiltracionHas() : null);
                alternativaStaDTO2.setCddAreaInstitucionales((alternativaStaTmp.getCddAreaInstitucionales() != null)
                    ? alternativaStaTmp.getCddAreaInstitucionales() : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesComerciales((alternativaStaTmp.getCddCaudalDeAguasResidualesComerciales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesComerciales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesDomesticas((alternativaStaTmp.getCddCaudalDeAguasResidualesDomesticas() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesDomesticas()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesIndustriales((alternativaStaTmp.getCddCaudalDeAguasResidualesIndustriales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesIndustriales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeAguasResidualesInstitucionales((alternativaStaTmp.getCddCaudalDeAguasResidualesInstitucionales() != null)
                    ? alternativaStaTmp.getCddCaudalDeAguasResidualesInstitucionales()
                    : null);
                alternativaStaDTO2.setCddCaudalDeInfiltracionLs((alternativaStaTmp.getCddCaudalDeInfiltracionLs() != null)
                    ? alternativaStaTmp.getCddCaudalDeInfiltracionLs() : null);
                alternativaStaDTO2.setCddCaudalTotalDeAguasResiduales((alternativaStaTmp.getCddCaudalTotalDeAguasResiduales() != null)
                    ? alternativaStaTmp.getCddCaudalTotalDeAguasResiduales()
                    : null);
                alternativaStaDTO2.setCddCoberturaDeAlcantarillado((alternativaStaTmp.getCddCoberturaDeAlcantarillado() != null)
                    ? alternativaStaTmp.getCddCoberturaDeAlcantarillado() : null);
                alternativaStaDTO2.setCddDotacionNeta((alternativaStaTmp.getCddDotacionNeta() != null)
                    ? alternativaStaTmp.getCddDotacionNeta() : null);
                alternativaStaDTO2.setCddFactorDeRetorno((alternativaStaTmp.getCddFactorDeRetorno() != null)
                    ? alternativaStaTmp.getCddFactorDeRetorno() : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesComerciales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesComerciales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesComerciales()
                    : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesIndustriales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                alternativaStaDTO2.setCddFactorProduccionDeAguasResidualesInstitucionales((alternativaStaTmp.getCddFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? alternativaStaTmp.getCddFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                alternativaStaDTO2.setCddInfiltracionLshas((alternativaStaTmp.getCddInfiltracionLshas() != null)
                    ? alternativaStaTmp.getCddInfiltracionLshas() : null);
                alternativaStaDTO2.setCddQmedioLs((alternativaStaTmp.getCddQmedioLs() != null)
                    ? alternativaStaTmp.getCddQmedioLs() : null);
                alternativaStaDTO2.setCodigo((alternativaStaTmp.getCodigo() != null)
                    ? alternativaStaTmp.getCodigo() : null);
                alternativaStaDTO2.setCoeficienteDeInfiltracion((alternativaStaTmp.getCoeficienteDeInfiltracion() != null)
                    ? alternativaStaTmp.getCoeficienteDeInfiltracion() : null);
                alternativaStaDTO2.setCoeficienteDeInfiltracionProy((alternativaStaTmp.getCoeficienteDeInfiltracionProy() != null)
                    ? alternativaStaTmp.getCoeficienteDeInfiltracionProy() : null);
                alternativaStaDTO2.setCoeficonDeRetorno((alternativaStaTmp.getCoeficonDeRetorno() != null)
                    ? alternativaStaTmp.getCoeficonDeRetorno() : null);
                alternativaStaDTO2.setCoeficonDeRetornoProy((alternativaStaTmp.getCoeficonDeRetornoProy() != null)
                    ? alternativaStaTmp.getCoeficonDeRetornoProy() : null);
                alternativaStaDTO2.setCompania((alternativaStaTmp.getCompania() != null)
                    ? alternativaStaTmp.getCompania() : null);
                alternativaStaDTO2.setCostoInversionAlcantarillado((alternativaStaTmp.getCostoInversionAlcantarillado() != null)
                    ? alternativaStaTmp.getCostoInversionAlcantarillado() : null);
                alternativaStaDTO2.setCostoInversionPtar((alternativaStaTmp.getCostoInversionPtar() != null)
                    ? alternativaStaTmp.getCostoInversionPtar() : null);
                alternativaStaDTO2.setCostoOM((alternativaStaTmp.getCostoOM() != null)
                    ? alternativaStaTmp.getCostoOM() : null);
                alternativaStaDTO2.setCostoOm((alternativaStaTmp.getCostoOm() != null)
                    ? alternativaStaTmp.getCostoOm() : null);
                alternativaStaDTO2.setDbo((alternativaStaTmp.getDbo() != null)
                    ? alternativaStaTmp.getDbo() : null);
                alternativaStaDTO2.setDboProy((alternativaStaTmp.getDboProy() != null)
                    ? alternativaStaTmp.getDboProy() : null);
                alternativaStaDTO2.setDdAniocenso((alternativaStaTmp.getDdAniocenso() != null)
                    ? alternativaStaTmp.getDdAniocenso() : null);
                alternativaStaDTO2.setDdCenso2018((alternativaStaTmp.getDdCenso2018() != null)
                    ? alternativaStaTmp.getDdCenso2018() : null);
                alternativaStaDTO2.setDdMunicipio((alternativaStaTmp.getDdMunicipio() != null)
                    ? alternativaStaTmp.getDdMunicipio() : null);
                alternativaStaDTO2.setDdNumeroDeHabitantesPorVivienda((alternativaStaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? alternativaStaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                alternativaStaDTO2.setDdNumeroDeUsuarios((alternativaStaTmp.getDdNumeroDeUsuarios() != null)
                    ? alternativaStaTmp.getDdNumeroDeUsuarios() : null);
                alternativaStaDTO2.setDdPeriodoDeDisenio((alternativaStaTmp.getDdPeriodoDeDisenio() != null)
                    ? alternativaStaTmp.getDdPeriodoDeDisenio() : null);
                alternativaStaDTO2.setDdPlanta((alternativaStaTmp.getDdPlanta() != null)
                    ? alternativaStaTmp.getDdPlanta() : null);
                alternativaStaDTO2.setDdPoblacionActual((alternativaStaTmp.getDdPoblacionActual() != null)
                    ? alternativaStaTmp.getDdPoblacionActual() : null);
                alternativaStaDTO2.setDdPoblacionEsperada((alternativaStaTmp.getDdPoblacionEsperada() != null)
                    ? alternativaStaTmp.getDdPoblacionEsperada() : null);
                alternativaStaDTO2.setDdTasaGeometrica((alternativaStaTmp.getDdTasaGeometrica() != null)
                    ? alternativaStaTmp.getDdTasaGeometrica() : null);
                alternativaStaDTO2.setDdcCaudalDeCadaReactor((alternativaStaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? alternativaStaTmp.getDdcCaudalDeCadaReactor() : null);
                alternativaStaDTO2.setDdcCaudalDeDiseniols((alternativaStaTmp.getDdcCaudalDeDiseniols() != null)
                    ? alternativaStaTmp.getDdcCaudalDeDiseniols() : null);
                alternativaStaDTO2.setDdcCaudalMaximols((alternativaStaTmp.getDdcCaudalMaximols() != null)
                    ? alternativaStaTmp.getDdcCaudalMaximols() : null);
                alternativaStaDTO2.setDdcCaudalMediols((alternativaStaTmp.getDdcCaudalMediols() != null)
                    ? alternativaStaTmp.getDdcCaudalMediols() : null);
                alternativaStaDTO2.setDdcDboMgl((alternativaStaTmp.getDdcDboMgl() != null)
                    ? alternativaStaTmp.getDdcDboMgl() : null);
                alternativaStaDTO2.setDdcDqoMgl((alternativaStaTmp.getDdcDqoMgl() != null)
                    ? alternativaStaTmp.getDdcDqoMgl() : null);
                alternativaStaDTO2.setDdcNumeroDeUnidades((alternativaStaTmp.getDdcNumeroDeUnidades() != null)
                    ? alternativaStaTmp.getDdcNumeroDeUnidades() : null);
                alternativaStaDTO2.setDdcSstMgl((alternativaStaTmp.getDdcSstMgl() != null)
                    ? alternativaStaTmp.getDdcSstMgl() : null);
                alternativaStaDTO2.setDescripcion((alternativaStaTmp.getDescripcion() != null)
                    ? alternativaStaTmp.getDescripcion() : null);
                alternativaStaDTO2.setDotacionNeta((alternativaStaTmp.getDotacionNeta() != null)
                    ? alternativaStaTmp.getDotacionNeta() : null);
                alternativaStaDTO2.setDotacionNetaProy((alternativaStaTmp.getDotacionNetaProy() != null)
                    ? alternativaStaTmp.getDotacionNetaProy() : null);
                alternativaStaDTO2.setDqo((alternativaStaTmp.getDqo() != null)
                    ? alternativaStaTmp.getDqo() : null);
                alternativaStaDTO2.setDqoProy((alternativaStaTmp.getDqoProy() != null)
                    ? alternativaStaTmp.getDqoProy() : null);
                alternativaStaDTO2.setEstado((alternativaStaTmp.getEstado() != null)
                    ? alternativaStaTmp.getEstado() : null);
                alternativaStaDTO2.setFactorMayoracionDiario((alternativaStaTmp.getFactorMayoracionDiario() != null)
                    ? alternativaStaTmp.getFactorMayoracionDiario() : null);
                alternativaStaDTO2.setFactorMayoracionDiarioProy((alternativaStaTmp.getFactorMayoracionDiarioProy() != null)
                    ? alternativaStaTmp.getFactorMayoracionDiarioProy() : null);
                alternativaStaDTO2.setFechaCreacion(alternativaStaTmp.getFechaCreacion());
                alternativaStaDTO2.setFechaModificacion(alternativaStaTmp.getFechaModificacion());
                alternativaStaDTO2.setInfoAdicional((alternativaStaTmp.getInfoAdicional() != null)
                    ? alternativaStaTmp.getInfoAdicional() : null);
                alternativaStaDTO2.setInfoAdicional2((alternativaStaTmp.getInfoAdicional2() != null)
                    ? alternativaStaTmp.getInfoAdicional2() : null);
                alternativaStaDTO2.setNombre((alternativaStaTmp.getNombre() != null)
                    ? alternativaStaTmp.getNombre() : null);
                alternativaStaDTO2.setPoblacionProy((alternativaStaTmp.getPoblacionProy() != null)
                    ? alternativaStaTmp.getPoblacionProy() : null);
                alternativaStaDTO2.setSst((alternativaStaTmp.getSst() != null)
                    ? alternativaStaTmp.getSst() : null);
                alternativaStaDTO2.setSstProy((alternativaStaTmp.getSstProy() != null)
                    ? alternativaStaTmp.getSstProy() : null);
                alternativaStaDTO2.setTieneSubAlternativas((alternativaStaTmp.getTieneSubAlternativas() != null)
                    ? alternativaStaTmp.getTieneSubAlternativas() : null);
                alternativaStaDTO2.setTipoTecnologia((alternativaStaTmp.getTipoTecnologia() != null)
                    ? alternativaStaTmp.getTipoTecnologia() : null);
                alternativaStaDTO2.setTotalCostoInversion((alternativaStaTmp.getTotalCostoInversion() != null)
                    ? alternativaStaTmp.getTotalCostoInversion() : null);
                alternativaStaDTO2.setUsuarioCreacion((alternativaStaTmp.getUsuarioCreacion() != null)
                    ? alternativaStaTmp.getUsuarioCreacion() : null);
                alternativaStaDTO2.setUsuarioModificacion((alternativaStaTmp.getUsuarioModificacion() != null)
                    ? alternativaStaTmp.getUsuarioModificacion() : null);
                

                alternativaStaDTO2.setCaudalMaximoDiario((alternativaStaTmp.getCaudalMaximoDiario() != null)
                        ? alternativaStaTmp.getCaudalMaximoDiario()
                        : null);
                alternativaStaDTO2.setCaudalMaximoHorario((alternativaStaTmp.getCaudalMaximoHorario() != null)
                        ? alternativaStaTmp.getCaudalMaximoHorario()
                        : null);
                alternativaStaDTO2.setCaudalMaximoMensual((alternativaStaTmp.getCaudalMaximoMensual() != null)
                        ? alternativaStaTmp.getCaudalMaximoMensual()
                        : null);
                alternativaStaDTO2.setFmd((alternativaStaTmp.getFmd() != null)
                            ? alternativaStaTmp.getFmd() : null);
                alternativaStaDTO2.setFmdCalcu((alternativaStaTmp.getFmdCalcu() != null)
                            ? alternativaStaTmp.getFmdCalcu() : null);
                alternativaStaDTO2.setFmh((alternativaStaTmp.getFmh() != null)
                            ? alternativaStaTmp.getFmh() : null);
                alternativaStaDTO2.setFmhCalcu((alternativaStaTmp.getFmhCalcu() != null)
                            ? alternativaStaTmp.getFmhCalcu() : null);
                alternativaStaDTO2.setFmm((alternativaStaTmp.getFmm() != null)
                            ? alternativaStaTmp.getFmm() : null);
                    alternativaStaDTO2.setFmmCalcu((alternativaStaTmp.getFmmCalcu() != null)
                            ? alternativaStaTmp.getFmmCalcu() : null);
                

                    
                    
                    
                    
                    
                    
                alternativaStaDTO.add(alternativaStaDTO2);
            }

            return alternativaStaDTO;
        } catch (Exception e) {
            throw e;
        }
    }
}
