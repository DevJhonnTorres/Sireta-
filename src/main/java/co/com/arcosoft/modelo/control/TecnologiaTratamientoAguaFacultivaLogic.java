
package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFacultivaDTO;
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
@Service("TecnologiaTratamientoAguaFacultivaLogic")
public class TecnologiaTratamientoAguaFacultivaLogic
    implements ITecnologiaTratamientoAguaFacultivaLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaFacultivaLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaFacultiva entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaFacultivaDAO tecnologiaTratamientoAguaFacultivaDAO;
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;
    
    @Autowired
    IRecursosTtaguaLogic recursosTtaguaLogic ;
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFacultiva> getTecnologiaTratamientoAguaFacultiva()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaFacultiva instances");

        List<TecnologiaTratamientoAguaFacultiva> list = new ArrayList<TecnologiaTratamientoAguaFacultiva>();

        try {
            list = tecnologiaTratamientoAguaFacultivaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaFacultiva failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaFacultiva");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaFacultiva instance");

        try {
            
            
            tecnologiaTratamientoAguaFacultivaDAO.save(entity);
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaFacultativa(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
					tecnologiaTratamientoAguaDetalleDAO.save(valor);
				}
            }

            log.debug("save TecnologiaTratamientoAguaFacultiva successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaFacultiva failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaFacultiva instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaFacultiva");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaFacultivaDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaFacultiva successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaFacultiva failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaFacultiva instance");

        try {
            

            tecnologiaTratamientoAguaFacultivaDAO.update(entity);
            
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaFacultativa(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
				
           
           
				}
            }

            log.debug("update TecnologiaTratamientoAguaFacultiva successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaFacultiva failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTecnologiaTratamientoAguaFacultiva()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaFacultiva> tecnologiaTratamientoAguaFacultiva =
                tecnologiaTratamientoAguaFacultivaDAO.findAll();

            List<TecnologiaTratamientoAguaFacultivaDTO> tecnologiaTratamientoAguaFacultivaDTO =
                new ArrayList<TecnologiaTratamientoAguaFacultivaDTO>();

            for (TecnologiaTratamientoAguaFacultiva tecnologiaTratamientoAguaFacultivaTmp : tecnologiaTratamientoAguaFacultiva) {
                TecnologiaTratamientoAguaFacultivaDTO tecnologiaTratamientoAguaFacultivaDTO2 =
                    new TecnologiaTratamientoAguaFacultivaDTO();

                tecnologiaTratamientoAguaFacultivaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaFacultivaTmp.getTecnologiaTratamientoAguaId());
                
                tecnologiaTratamientoAguaFacultivaDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaFacultivaTmp.getDistancialinderosparaarea() != null)
                        ? tecnologiaTratamientoAguaFacultivaTmp.getDistancialinderosparaarea()
                        : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCalculoareafinal((tecnologiaTratamientoAguaFacultivaTmp.getCalculoareafinal() != null)
                        ? tecnologiaTratamientoAguaFacultivaTmp.getCalculoareafinal()
                        : null);
                
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaFacultivaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaFacultivaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaFacultivaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaFacultivaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaFacultivaTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaFacultivaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaPh((tecnologiaTratamientoAguaFacultivaTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaFacultivaTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCompania((tecnologiaTratamientoAguaFacultivaTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCompania() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAniocenso((tecnologiaTratamientoAguaFacultivaTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCenso2018((tecnologiaTratamientoAguaFacultivaTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaFacultivaTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaFacultivaTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaFacultivaTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdMunicipio((tecnologiaTratamientoAguaFacultivaTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaFacultivaTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPlanta((tecnologiaTratamientoAguaFacultivaTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaFacultivaTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaFacultivaTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaFacultivaTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setEstado((tecnologiaTratamientoAguaFacultivaTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getEstado() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAreaRequeridaHectareas((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAreaRequeridaHectareas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAreaRequeridaHectareas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsCoronaM2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsCoronaM2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsCoronaM2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsLYB((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsLYB() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsLYB()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsUtilM2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsUtilM2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsUtilM2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBArribaUtilAsumido((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBArribaUtilAsumido() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBArribaUtilAsumido()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBEnElFondo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBEnElFondo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBEnElFondo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBL((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBL() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBL()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBordeLibre((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBordeLibre() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBordeLibre()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaAAplicarDbo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDbo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDbo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaAAplicarDqo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDqo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDqo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaSuperficialDbohadia((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaSuperficialDbohadia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaSuperficialDbohadia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaChequeoTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaChequeoTrhCumple((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrhCumple() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrhCumple()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaConcretosIncRefuerzo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaConcretosIncRefuerzo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaConcretosIncRefuerzo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboEfluente((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboEfluente() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboEfluente()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboFiltrada((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboFiltrada() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboFiltrada()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDqoMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDqoMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDqoMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEColiUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEficiencia((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEficiencia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEficiencia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEquipoElectromecanico((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEquipoElectromecanico() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEquipoElectromecanico()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaExcavaciones((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaExcavaciones() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaExcavaciones()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaH((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaH() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaH() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaHUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaImpermeabilizaciones((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaImpermeabilizaciones() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaImpermeabilizaciones()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaK1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaK1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaK1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaKt((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaKt() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaKt()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLArribaUtil((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLArribaUtil() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLArribaUtil()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLEnElFondo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLEnElFondo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLEnElFondo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaManejoDeGases((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeGases() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeGases()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaManejoDeLodos((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeLodos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeLodos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNitrogenoTotalMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNitrogenoTotalMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNitrogenoTotalMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNuevoTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNuevoTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNuevoTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNumeroDeUnidades((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemCf((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemCf() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemCf()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemDbo5((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemDbo5() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemDbo5()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemHh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemHh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemHh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaQLs((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaQLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaQLs()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaS((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaS() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaS() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaSstMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSstMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSstMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaSulfatosMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSulfatosMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSulfatosMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTalud((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTalud() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTalud()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTemperaturaC((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTemperaturaC() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTemperaturaC()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf3((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf3() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf3()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTuberias((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTuberias() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTuberias()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp3((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp3() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp3()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenRequerido((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenRequerido() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenRequerido()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenUtil((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenUtil2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFechaCreacion(tecnologiaTratamientoAguaFacultivaTmp.getFechaCreacion());
                tecnologiaTratamientoAguaFacultivaDTO2.setFechaModificacion(tecnologiaTratamientoAguaFacultivaTmp.getFechaModificacion());
                tecnologiaTratamientoAguaFacultivaDTO2.setFmd((tecnologiaTratamientoAguaFacultivaTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmd() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmdCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmh((tecnologiaTratamientoAguaFacultivaTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmh() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmhCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmm((tecnologiaTratamientoAguaFacultivaTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmm() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmmCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaFacultivaTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaFacultivaTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaFacultivaTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaFacultivaTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getUsuarioDigitacion()
                    : null);
                
                tecnologiaTratamientoAguaFacultivaDTO2.setAlternativastaid((tecnologiaTratamientoAguaFacultivaTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaFacultivaTmp.getAlternativastaid()
                        : null);
                
                tecnologiaTratamientoAguaFacultivaDTO.add(tecnologiaTratamientoAguaFacultivaDTO2);
            }

            return tecnologiaTratamientoAguaFacultivaDTO;
        } catch (Exception e) {
            throw e;
        }
    }
    
    //detalle
    
    

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaFacultiva getTecnologiaTratamientoAguaFacultiva(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaFacultiva instance");

        TecnologiaTratamientoAguaFacultiva entity = null;

        try {
            entity = tecnologiaTratamientoAguaFacultivaDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaFacultiva failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFacultiva");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFacultiva> findPageTecnologiaTratamientoAguaFacultiva(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaFacultiva> entity = null;

        try {
            entity = tecnologiaTratamientoAguaFacultivaDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFacultiva Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaFacultiva()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaFacultivaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFacultiva Count");
        } finally {
        }

        return entity;
    }
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTratamientoAguaFacultativaByFiltros( String tipoTecno)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaFacultiva> tecnologiaTratamientoAguaFacultiva = tecnologiaTratamientoAguaFacultivaDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

            List<TecnologiaTratamientoAguaFacultivaDTO> tecnologiaTratamientoAguaFacultivaDTO = new ArrayList<TecnologiaTratamientoAguaFacultivaDTO>();

            for (TecnologiaTratamientoAguaFacultiva tecnologiaTratamientoAguaFacultivaTmp : tecnologiaTratamientoAguaFacultiva) {
            	TecnologiaTratamientoAguaFacultivaDTO tecnologiaTratamientoAguaFacultivaDTO2 = new TecnologiaTratamientoAguaFacultivaDTO();
            	
            	
            	
            	tecnologiaTratamientoAguaFacultivaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaFacultivaTmp.getTecnologiaTratamientoAguaId());
            	
            	 tecnologiaTratamientoAguaFacultivaDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaFacultivaTmp.getDistancialinderosparaarea() != null)
                         ? tecnologiaTratamientoAguaFacultivaTmp.getDistancialinderosparaarea()
                         : null);
                 tecnologiaTratamientoAguaFacultivaDTO2.setCalculoareafinal((tecnologiaTratamientoAguaFacultivaTmp.getCalculoareafinal() != null)
                         ? tecnologiaTratamientoAguaFacultivaTmp.getCalculoareafinal()
                         : null);
            	
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaFacultivaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaFacultivaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaFacultivaTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaFacultivaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaFacultivaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaFacultivaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaFacultivaTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaFacultivaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaPh((tecnologiaTratamientoAguaFacultivaTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaFacultivaTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaFacultivaTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setCompania((tecnologiaTratamientoAguaFacultivaTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getCompania() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAniocenso((tecnologiaTratamientoAguaFacultivaTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCenso2018((tecnologiaTratamientoAguaFacultivaTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaFacultivaTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaFacultivaTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaFacultivaTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdMunicipio((tecnologiaTratamientoAguaFacultivaTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaFacultivaTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPlanta((tecnologiaTratamientoAguaFacultivaTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaFacultivaTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaFacultivaTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaFacultivaTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaFacultivaTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setEstado((tecnologiaTratamientoAguaFacultivaTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getEstado() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAreaRequeridaHectareas((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAreaRequeridaHectareas() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAreaRequeridaHectareas()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsCoronaM2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsCoronaM2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsCoronaM2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsLYB((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsLYB() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsLYB()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaAsUtilM2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsUtilM2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaAsUtilM2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBArribaUtilAsumido((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBArribaUtilAsumido() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBArribaUtilAsumido()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBEnElFondo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBEnElFondo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBEnElFondo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBL((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBL() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBL()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaBordeLibre((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBordeLibre() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaBordeLibre()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaAAplicarDbo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDbo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDbo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaAAplicarDqo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDqo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaAAplicarDqo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaCargaOrganicaSuperficialDbohadia((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaSuperficialDbohadia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaCargaOrganicaSuperficialDbohadia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaChequeoTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaChequeoTrhCumple((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrhCumple() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaChequeoTrhCumple()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaConcretosIncRefuerzo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaConcretosIncRefuerzo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaConcretosIncRefuerzo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboEfluente((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboEfluente() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboEfluente()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboFiltrada((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboFiltrada() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboFiltrada()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDboMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDboMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaDqoMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDqoMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaDqoMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEColiUfc100Ml((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEficiencia((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEficiencia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEficiencia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaEquipoElectromecanico((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEquipoElectromecanico() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaEquipoElectromecanico()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaExcavaciones((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaExcavaciones() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaExcavaciones()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaH((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaH() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaH() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaHUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaImpermeabilizaciones((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaImpermeabilizaciones() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaImpermeabilizaciones()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaK1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaK1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaK1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaKt((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaKt() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaKt()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLArribaUtil((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLArribaUtil() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLArribaUtil()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLEnElFondo((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLEnElFondo() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLEnElFondo()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaLUtilM((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLUtilM() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaLUtilM()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaManejoDeGases((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeGases() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeGases()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaManejoDeLodos((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeLodos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaManejoDeLodos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNitrogenoTotalMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNitrogenoTotalMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNitrogenoTotalMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNuevoTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNuevoTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNuevoTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaNumeroDeUnidades((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemCf((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemCf() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemCf()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemDbo5((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemDbo5() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemDbo5()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaPorcenRemHh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemHh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaPorcenRemHh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaQLs((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaQLs() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaQLs()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaS((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaS() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaS() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaSstMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSstMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSstMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaSulfatosMgl((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSulfatosMgl() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaSulfatosMgl()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTalud((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTalud() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTalud()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTemperaturaC((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTemperaturaC() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTemperaturaC()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrh((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrh()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTrhQf3((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf3() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTrhQf3()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaTuberias((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTuberias() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaTuberias()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp1((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp1() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp1()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolComp3((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp3() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolComp3()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenRequerido((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenRequerido() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenRequerido()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenUtil((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFacultivaVolumenUtil2((tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil2() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFacultivaVolumenUtil2()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFechaCreacion(tecnologiaTratamientoAguaFacultivaTmp.getFechaCreacion());
                tecnologiaTratamientoAguaFacultivaDTO2.setFechaModificacion(tecnologiaTratamientoAguaFacultivaTmp.getFechaModificacion());
                tecnologiaTratamientoAguaFacultivaDTO2.setFmd((tecnologiaTratamientoAguaFacultivaTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmd() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmdCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmh((tecnologiaTratamientoAguaFacultivaTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmh() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmhCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmm((tecnologiaTratamientoAguaFacultivaTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmm() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setFmmCalcu((tecnologiaTratamientoAguaFacultivaTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaFacultivaTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaFacultivaTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaFacultivaTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaFacultivaTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaFacultivaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaFacultivaTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaFacultivaTmp.getUsuarioDigitacion()
                    : null);
                
                tecnologiaTratamientoAguaFacultivaDTO2.setAlternativastaid((tecnologiaTratamientoAguaFacultivaTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaFacultivaTmp.getAlternativastaid()
                        : null);
            	
            	
            	tecnologiaTratamientoAguaFacultivaDTO.add(tecnologiaTratamientoAguaFacultivaDTO2);
            }

            return tecnologiaTratamientoAguaFacultivaDTO;
        } catch (Exception e) {
            throw e;
        }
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
    public List<TecnologiaTratamientoAguaFacultiva> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaFacultiva> list = new ArrayList<TecnologiaTratamientoAguaFacultiva>();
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
            list = tecnologiaTratamientoAguaFacultivaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
