package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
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
@Service("TecnologiaTratamientoAguaLogic")
public class TecnologiaTratamientoAguaLogic
    implements ITecnologiaTratamientoAguaLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAgua entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaDAO tecnologiaTratamientoAguaDAO;
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;
    
    
    @Autowired
    IRecursosTtaguaLogic recursosTtaguaLogic ;
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAgua> getTecnologiaTratamientoAgua()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAgua instances");

        List<TecnologiaTratamientoAgua> list = new ArrayList<TecnologiaTratamientoAgua>();

        try {
            list = tecnologiaTratamientoAguaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAgua failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAgua");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle)
        throws Exception {
        log.debug("saving TecnologiaTratamientoAgua instance");

        try {
             

            tecnologiaTratamientoAguaDAO.save(entity);

/*** incluir funcion para guardar el detalle*/
            
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAgua(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
					tecnologiaTratamientoAguaDetalleDAO.save(valor);
				}
            }
            log.debug("save TecnologiaTratamientoAgua successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAgua failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAgua(
        TecnologiaTratamientoAgua entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAgua instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAgua");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAgua successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAgua failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAgua(
        TecnologiaTratamientoAgua entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("updating TecnologiaTratamientoAgua instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAgua");
            }
            tecnologiaTratamientoAguaDAO.update(entity);
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAgua(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
				
           
           
				}
            }
            log.debug("update TecnologiaTratamientoAgua successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAgua failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDTO> getDataTratamientoAguaByFiltros( String tipoTecno)
        throws Exception {
        try {
            List<TecnologiaTratamientoAgua> tecnologiaTratamientoAgua = tecnologiaTratamientoAguaDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

            List<TecnologiaTratamientoAguaDTO> tecnologiaTratamientoAguaDTO = new ArrayList<TecnologiaTratamientoAguaDTO>();

            for (TecnologiaTratamientoAgua tecnologiaTratamientoAguaTmp : tecnologiaTratamientoAgua) {
                TecnologiaTratamientoAguaDTO tecnologiaTratamientoAguaDTO2 = new TecnologiaTratamientoAguaDTO();
                
                tecnologiaTratamientoAguaDTO2.setAlternativastaid((tecnologiaTratamientoAguaTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaTmp.getAlternativastaid()
                        : null);

                tecnologiaTratamientoAguaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setArVariable1((tecnologiaTratamientoAguaTmp.getArVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable10((tecnologiaTratamientoAguaTmp.getArVariable10() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable10() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable2((tecnologiaTratamientoAguaTmp.getArVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable3((tecnologiaTratamientoAguaTmp.getArVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable4((tecnologiaTratamientoAguaTmp.getArVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable5((tecnologiaTratamientoAguaTmp.getArVariable5() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable5() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable6((tecnologiaTratamientoAguaTmp.getArVariable6() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable6() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable7((tecnologiaTratamientoAguaTmp.getArVariable7() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable7() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable8((tecnologiaTratamientoAguaTmp.getArVariable8() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable8() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable9((tecnologiaTratamientoAguaTmp.getArVariable9() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable9() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoDiario() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoHorario() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoMensual() : null);
                tecnologiaTratamientoAguaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaEcoliUfc100Ml() : null);
                tecnologiaTratamientoAguaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaPh((tecnologiaTratamientoAguaTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaSulfatosmgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaTemperatura() : null);
                tecnologiaTratamientoAguaDTO2.setCdeColiformesFecalesEfluenteUfc100ml((tecnologiaTratamientoAguaTmp.getCdeColiformesFecalesEfluenteUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeColiformesFecalesEfluenteUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdeDboEfluentemgl((tecnologiaTratamientoAguaTmp.getCdeDboEfluentemgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeDboEfluentemgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdeDqoEfluenteMgl((tecnologiaTratamientoAguaTmp.getCdeDqoEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeDqoEfluenteMgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdeHuevosDeHelmintosl((tecnologiaTratamientoAguaTmp.getCdeHuevosDeHelmintosl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeHuevosDeHelmintosl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdeSstEfluenteMgl((tecnologiaTratamientoAguaTmp.getCdeSstEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeSstEfluenteMgl() : null);
                tecnologiaTratamientoAguaDTO2.setCkgColiformesFecalesEfluenteUfc100ml((tecnologiaTratamientoAguaTmp.getCkgColiformesFecalesEfluenteUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgColiformesFecalesEfluenteUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCkgDboEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgDboEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgDboEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCkgDqoEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgDqoEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgDqoEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCkgHuevosDeHelmintosdia((tecnologiaTratamientoAguaTmp.getCkgHuevosDeHelmintosdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgHuevosDeHelmintosdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCkgSstEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgSstEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgSstEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCompania((tecnologiaTratamientoAguaTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaTmp.getCompania() : null);
                tecnologiaTratamientoAguaDTO2.setDdAniocenso((tecnologiaTratamientoAguaTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAniocenso() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaComercial() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaIndustrial() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCenso2018((tecnologiaTratamientoAguaTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCenso2018() : null);
                tecnologiaTratamientoAguaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdDotacionNeta() : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorDeRetorno() : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdInfiltracionLshas() : null);
                tecnologiaTratamientoAguaDTO2.setDdMunicipio((tecnologiaTratamientoAguaTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdMunicipio() : null);
                tecnologiaTratamientoAguaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdNumeroDeUsuarios() : null);
                tecnologiaTratamientoAguaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPeriodoDeDisenio() : null);
                tecnologiaTratamientoAguaDTO2.setDdPlanta((tecnologiaTratamientoAguaTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPoblacionActual() : null);
                tecnologiaTratamientoAguaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPoblacionEsperada() : null);
                tecnologiaTratamientoAguaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdTasaGeometrica() : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalMaximols() : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalMediols() : null);
                tecnologiaTratamientoAguaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcNumeroDeUnidades() : null);
                tecnologiaTratamientoAguaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable1((tecnologiaTratamientoAguaTmp.getDeVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable10((tecnologiaTratamientoAguaTmp.getDeVariable10() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable10() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable2((tecnologiaTratamientoAguaTmp.getDeVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable3((tecnologiaTratamientoAguaTmp.getDeVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable4((tecnologiaTratamientoAguaTmp.getDeVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable5((tecnologiaTratamientoAguaTmp.getDeVariable5() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable5() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable6((tecnologiaTratamientoAguaTmp.getDeVariable6() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable6() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable7((tecnologiaTratamientoAguaTmp.getDeVariable7() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable7() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable8((tecnologiaTratamientoAguaTmp.getDeVariable8() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable8() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable9((tecnologiaTratamientoAguaTmp.getDeVariable9() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable9() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAlturam((tecnologiaTratamientoAguaTmp.getDzmAlturam() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAlturam() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAnchom((tecnologiaTratamientoAguaTmp.getDzmAnchom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAnchom() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAreaM2((tecnologiaTratamientoAguaTmp.getDzmAreaM2() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAreaM2() : null);
                tecnologiaTratamientoAguaDTO2.setDzmCargaOrganicaKgDbom3((tecnologiaTratamientoAguaTmp.getDzmCargaOrganicaKgDbom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmCargaOrganicaKgDbom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzmDiametrobm((tecnologiaTratamientoAguaTmp.getDzmDiametrobm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmDiametrobm() : null);
                tecnologiaTratamientoAguaDTO2.setDzmLargom((tecnologiaTratamientoAguaTmp.getDzmLargom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmLargom() : null);
                tecnologiaTratamientoAguaDTO2.setDzmRelacionlb((tecnologiaTratamientoAguaTmp.getDzmRelacionlb() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmRelacionlb() : null);
                tecnologiaTratamientoAguaDTO2.setDzmTiempoDeRetencionTotalenLaathoras((tecnologiaTratamientoAguaTmp.getDzmTiempoDeRetencionTotalenLaathoras() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmTiempoDeRetencionTotalenLaathoras()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzmTiempoRetencionh((tecnologiaTratamientoAguaTmp.getDzmTiempoRetencionh() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmTiempoRetencionh() : null);
                tecnologiaTratamientoAguaDTO2.setDzmVelocidadmh((tecnologiaTratamientoAguaTmp.getDzmVelocidadmh() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmVelocidadmh() : null);
                tecnologiaTratamientoAguaDTO2.setDzmVolumenm3((tecnologiaTratamientoAguaTmp.getDzmVolumenm3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmVolumenm3() : null);
                tecnologiaTratamientoAguaDTO2.setDzsAnchoSuperiorm((tecnologiaTratamientoAguaTmp.getDzsAnchoSuperiorm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsAnchoSuperiorm() : null);
                tecnologiaTratamientoAguaDTO2.setDzsLargoTotalAsumidom((tecnologiaTratamientoAguaTmp.getDzsLargoTotalAsumidom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsLargoTotalAsumidom()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsLargoTotalConAnchoCalculadom3((tecnologiaTratamientoAguaTmp.getDzsLargoTotalConAnchoCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsLargoTotalConAnchoCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsProfundidadZonaDeSedimentacionm((tecnologiaTratamientoAguaTmp.getDzsProfundidadZonaDeSedimentacionm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsProfundidadZonaDeSedimentacionm()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsRelacionlbArriba((tecnologiaTratamientoAguaTmp.getDzsRelacionlbArriba() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsRelacionlbArriba() : null);
                tecnologiaTratamientoAguaDTO2.setDzsTalud((tecnologiaTratamientoAguaTmp.getDzsTalud() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsTalud() : null);
                tecnologiaTratamientoAguaDTO2.setDzsTiempoDeRetencionhoras((tecnologiaTratamientoAguaTmp.getDzsTiempoDeRetencionhoras() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsTiempoDeRetencionhoras()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenRequeridom3((tecnologiaTratamientoAguaTmp.getDzsVolumenRequeridom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenRequeridom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenTotalCalculadom3((tecnologiaTratamientoAguaTmp.getDzsVolumenTotalCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenTotalCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenTotalConAnchoCalculadom3((tecnologiaTratamientoAguaTmp.getDzsVolumenTotalConAnchoCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenTotalConAnchoCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setEstado((tecnologiaTratamientoAguaTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaTmp.getEstado() : null);
                tecnologiaTratamientoAguaDTO2.setFechaCreacion(tecnologiaTratamientoAguaTmp.getFechaCreacion());
                tecnologiaTratamientoAguaDTO2.setFechaModificacion(tecnologiaTratamientoAguaTmp.getFechaModificacion());
                tecnologiaTratamientoAguaDTO2.setFmd((tecnologiaTratamientoAguaTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmd() : null);
                tecnologiaTratamientoAguaDTO2.setFmdCalcu((tecnologiaTratamientoAguaTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setFmh((tecnologiaTratamientoAguaTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmh() : null);
                tecnologiaTratamientoAguaDTO2.setFmhCalcu((tecnologiaTratamientoAguaTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setFmm((tecnologiaTratamientoAguaTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmm() : null);
                tecnologiaTratamientoAguaDTO2.setFmmCalcu((tecnologiaTratamientoAguaTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setRmKt((tecnologiaTratamientoAguaTmp.getRmKt() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmKt() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionColiformesFecalesporcen((tecnologiaTratamientoAguaTmp.getRmRemocionColiformesFecalesporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionColiformesFecalesporcen()
                    : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionCqoporcen((tecnologiaTratamientoAguaTmp.getRmRemocionCqoporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionCqoporcen() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionDboporcen((tecnologiaTratamientoAguaTmp.getRmRemocionDboporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionDboporcen() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionHuevosh((tecnologiaTratamientoAguaTmp.getRmRemocionHuevosh() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionHuevosh() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionSst((tecnologiaTratamientoAguaTmp.getRmRemocionSst() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionSst() : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcv() : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalRecursos() : null);
                tecnologiaTratamientoAguaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaTmp.getTipoTecnologia() : null);
                tecnologiaTratamientoAguaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable1((tecnologiaTratamientoAguaTmp.getTsrVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable2((tecnologiaTratamientoAguaTmp.getTsrVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable3((tecnologiaTratamientoAguaTmp.getTsrVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable4((tecnologiaTratamientoAguaTmp.getTsrVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaTmp.getUsruAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruAlturaTotalM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaTmp.getUsruAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruAlturaUtilM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaTmp.getUsruDistanciaALinderosM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruDistanciaALinderosM()
                    : null);
                tecnologiaTratamientoAguaDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaTmp.getUsruEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruEspesorDeLosaM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaTmp.getUsruEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruEspesorDeMurosM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruL1M((tecnologiaTratamientoAguaTmp.getUsruL1M() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruL1M() : null);
                tecnologiaTratamientoAguaDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaTmp.getUsruProfundidadDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruProfundidadDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsuarioDigitacion() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable1((tecnologiaTratamientoAguaTmp.getVlteVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable2((tecnologiaTratamientoAguaTmp.getVlteVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable3((tecnologiaTratamientoAguaTmp.getVlteVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setZaeVariable1((tecnologiaTratamientoAguaTmp.getZaeVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaeVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZaldVariable1((tecnologiaTratamientoAguaTmp.getZaldVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaldVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZaldVariable2((tecnologiaTratamientoAguaTmp.getZaldVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaldVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setZdVariable1((tecnologiaTratamientoAguaTmp.getZdVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZdVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZdVariable2((tecnologiaTratamientoAguaTmp.getZdVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZdVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setZsVariable1((tecnologiaTratamientoAguaTmp.getZsVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZsVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZsVariable2((tecnologiaTratamientoAguaTmp.getZsVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZsVariable2() : null);
                
                tecnologiaTratamientoAguaDTO.add(tecnologiaTratamientoAguaDTO2);
            }

            return tecnologiaTratamientoAguaDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAgua getTecnologiaTratamientoAgua(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAgua instance");

        TecnologiaTratamientoAgua entity = null;

        try {
            entity = tecnologiaTratamientoAguaDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAgua failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAgua");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAgua> findPageTecnologiaTratamientoAgua(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAgua> entity = null;

        try {
            entity = tecnologiaTratamientoAguaDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAgua Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAgua()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAgua Count");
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
    public List<TecnologiaTratamientoAgua> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<TecnologiaTratamientoAgua> list = new ArrayList<TecnologiaTratamientoAgua>();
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
            list = tecnologiaTratamientoAguaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDTO> getDataTecnologiaTratamientoAgua()
        throws Exception {
        try {
            List<TecnologiaTratamientoAgua> tecnologiaTratamientoAgua = tecnologiaTratamientoAguaDAO.findAll();

            List<TecnologiaTratamientoAguaDTO> tecnologiaTratamientoAguaDTO = new ArrayList<TecnologiaTratamientoAguaDTO>();

            for (TecnologiaTratamientoAgua tecnologiaTratamientoAguaTmp : tecnologiaTratamientoAgua) {
                TecnologiaTratamientoAguaDTO tecnologiaTratamientoAguaDTO2 = new TecnologiaTratamientoAguaDTO();
                
                tecnologiaTratamientoAguaDTO2.setAlternativastaid((tecnologiaTratamientoAguaTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaTmp.getAlternativastaid()
                        : null);

                tecnologiaTratamientoAguaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setArVariable1((tecnologiaTratamientoAguaTmp.getArVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable10((tecnologiaTratamientoAguaTmp.getArVariable10() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable10() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable2((tecnologiaTratamientoAguaTmp.getArVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable3((tecnologiaTratamientoAguaTmp.getArVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable4((tecnologiaTratamientoAguaTmp.getArVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable5((tecnologiaTratamientoAguaTmp.getArVariable5() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable5() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable6((tecnologiaTratamientoAguaTmp.getArVariable6() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable6() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable7((tecnologiaTratamientoAguaTmp.getArVariable7() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable7() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable8((tecnologiaTratamientoAguaTmp.getArVariable8() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable8() : null);
                tecnologiaTratamientoAguaDTO2.setArVariable9((tecnologiaTratamientoAguaTmp.getArVariable9() != null)
                    ? tecnologiaTratamientoAguaTmp.getArVariable9() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoDiario() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoHorario() : null);
                tecnologiaTratamientoAguaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaTmp.getCaudalMaximoMensual() : null);
                tecnologiaTratamientoAguaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaEcoliUfc100Ml() : null);
                tecnologiaTratamientoAguaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdaPh((tecnologiaTratamientoAguaTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaSulfatosmgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdaTemperatura() : null);
                tecnologiaTratamientoAguaDTO2.setCdeColiformesFecalesEfluenteUfc100ml((tecnologiaTratamientoAguaTmp.getCdeColiformesFecalesEfluenteUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeColiformesFecalesEfluenteUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdeDboEfluentemgl((tecnologiaTratamientoAguaTmp.getCdeDboEfluentemgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeDboEfluentemgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdeDqoEfluenteMgl((tecnologiaTratamientoAguaTmp.getCdeDqoEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeDqoEfluenteMgl() : null);
                tecnologiaTratamientoAguaDTO2.setCdeHuevosDeHelmintosl((tecnologiaTratamientoAguaTmp.getCdeHuevosDeHelmintosl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeHuevosDeHelmintosl()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCdeSstEfluenteMgl((tecnologiaTratamientoAguaTmp.getCdeSstEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getCdeSstEfluenteMgl() : null);
                tecnologiaTratamientoAguaDTO2.setCkgColiformesFecalesEfluenteUfc100ml((tecnologiaTratamientoAguaTmp.getCkgColiformesFecalesEfluenteUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgColiformesFecalesEfluenteUfc100ml()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCkgDboEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgDboEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgDboEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCkgDqoEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgDqoEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgDqoEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCkgHuevosDeHelmintosdia((tecnologiaTratamientoAguaTmp.getCkgHuevosDeHelmintosdia() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgHuevosDeHelmintosdia()
                    : null);
                tecnologiaTratamientoAguaDTO2.setCkgSstEfluenteKgd((tecnologiaTratamientoAguaTmp.getCkgSstEfluenteKgd() != null)
                    ? tecnologiaTratamientoAguaTmp.getCkgSstEfluenteKgd() : null);
                tecnologiaTratamientoAguaDTO2.setCompania((tecnologiaTratamientoAguaTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaTmp.getCompania() : null);
                tecnologiaTratamientoAguaDTO2.setDdAniocenso((tecnologiaTratamientoAguaTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAniocenso() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaComercial() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaIndustrial() : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdCenso2018((tecnologiaTratamientoAguaTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCenso2018() : null);
                tecnologiaTratamientoAguaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdDotacionNeta() : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorDeRetorno() : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdInfiltracionLshas() : null);
                tecnologiaTratamientoAguaDTO2.setDdMunicipio((tecnologiaTratamientoAguaTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdMunicipio() : null);
                tecnologiaTratamientoAguaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdNumeroDeUsuarios() : null);
                tecnologiaTratamientoAguaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPeriodoDeDisenio() : null);
                tecnologiaTratamientoAguaDTO2.setDdPlanta((tecnologiaTratamientoAguaTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPoblacionActual() : null);
                tecnologiaTratamientoAguaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdPoblacionEsperada() : null);
                tecnologiaTratamientoAguaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdTasaGeometrica() : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalMaximols() : null);
                tecnologiaTratamientoAguaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcCaudalMediols() : null);
                tecnologiaTratamientoAguaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcNumeroDeUnidades() : null);
                tecnologiaTratamientoAguaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable1((tecnologiaTratamientoAguaTmp.getDeVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable10((tecnologiaTratamientoAguaTmp.getDeVariable10() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable10() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable2((tecnologiaTratamientoAguaTmp.getDeVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable3((tecnologiaTratamientoAguaTmp.getDeVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable4((tecnologiaTratamientoAguaTmp.getDeVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable5((tecnologiaTratamientoAguaTmp.getDeVariable5() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable5() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable6((tecnologiaTratamientoAguaTmp.getDeVariable6() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable6() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable7((tecnologiaTratamientoAguaTmp.getDeVariable7() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable7() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable8((tecnologiaTratamientoAguaTmp.getDeVariable8() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable8() : null);
                tecnologiaTratamientoAguaDTO2.setDeVariable9((tecnologiaTratamientoAguaTmp.getDeVariable9() != null)
                    ? tecnologiaTratamientoAguaTmp.getDeVariable9() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAlturam((tecnologiaTratamientoAguaTmp.getDzmAlturam() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAlturam() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAnchom((tecnologiaTratamientoAguaTmp.getDzmAnchom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAnchom() : null);
                tecnologiaTratamientoAguaDTO2.setDzmAreaM2((tecnologiaTratamientoAguaTmp.getDzmAreaM2() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmAreaM2() : null);
                tecnologiaTratamientoAguaDTO2.setDzmCargaOrganicaKgDbom3((tecnologiaTratamientoAguaTmp.getDzmCargaOrganicaKgDbom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmCargaOrganicaKgDbom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzmDiametrobm((tecnologiaTratamientoAguaTmp.getDzmDiametrobm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmDiametrobm() : null);
                tecnologiaTratamientoAguaDTO2.setDzmLargom((tecnologiaTratamientoAguaTmp.getDzmLargom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmLargom() : null);
                tecnologiaTratamientoAguaDTO2.setDzmRelacionlb((tecnologiaTratamientoAguaTmp.getDzmRelacionlb() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmRelacionlb() : null);
                tecnologiaTratamientoAguaDTO2.setDzmTiempoDeRetencionTotalenLaathoras((tecnologiaTratamientoAguaTmp.getDzmTiempoDeRetencionTotalenLaathoras() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmTiempoDeRetencionTotalenLaathoras()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzmTiempoRetencionh((tecnologiaTratamientoAguaTmp.getDzmTiempoRetencionh() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmTiempoRetencionh() : null);
                tecnologiaTratamientoAguaDTO2.setDzmVelocidadmh((tecnologiaTratamientoAguaTmp.getDzmVelocidadmh() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmVelocidadmh() : null);
                tecnologiaTratamientoAguaDTO2.setDzmVolumenm3((tecnologiaTratamientoAguaTmp.getDzmVolumenm3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzmVolumenm3() : null);
                tecnologiaTratamientoAguaDTO2.setDzsAnchoSuperiorm((tecnologiaTratamientoAguaTmp.getDzsAnchoSuperiorm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsAnchoSuperiorm() : null);
                tecnologiaTratamientoAguaDTO2.setDzsLargoTotalAsumidom((tecnologiaTratamientoAguaTmp.getDzsLargoTotalAsumidom() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsLargoTotalAsumidom()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsLargoTotalConAnchoCalculadom3((tecnologiaTratamientoAguaTmp.getDzsLargoTotalConAnchoCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsLargoTotalConAnchoCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsProfundidadZonaDeSedimentacionm((tecnologiaTratamientoAguaTmp.getDzsProfundidadZonaDeSedimentacionm() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsProfundidadZonaDeSedimentacionm()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsRelacionlbArriba((tecnologiaTratamientoAguaTmp.getDzsRelacionlbArriba() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsRelacionlbArriba() : null);
                tecnologiaTratamientoAguaDTO2.setDzsTalud((tecnologiaTratamientoAguaTmp.getDzsTalud() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsTalud() : null);
                tecnologiaTratamientoAguaDTO2.setDzsTiempoDeRetencionhoras((tecnologiaTratamientoAguaTmp.getDzsTiempoDeRetencionhoras() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsTiempoDeRetencionhoras()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenRequeridom3((tecnologiaTratamientoAguaTmp.getDzsVolumenRequeridom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenRequeridom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenTotalCalculadom3((tecnologiaTratamientoAguaTmp.getDzsVolumenTotalCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenTotalCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setDzsVolumenTotalConAnchoCalculadom3((tecnologiaTratamientoAguaTmp.getDzsVolumenTotalConAnchoCalculadom3() != null)
                    ? tecnologiaTratamientoAguaTmp.getDzsVolumenTotalConAnchoCalculadom3()
                    : null);
                tecnologiaTratamientoAguaDTO2.setEstado((tecnologiaTratamientoAguaTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaTmp.getEstado() : null);
                tecnologiaTratamientoAguaDTO2.setFechaCreacion(tecnologiaTratamientoAguaTmp.getFechaCreacion());
                tecnologiaTratamientoAguaDTO2.setFechaModificacion(tecnologiaTratamientoAguaTmp.getFechaModificacion());
                tecnologiaTratamientoAguaDTO2.setFmd((tecnologiaTratamientoAguaTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmd() : null);
                tecnologiaTratamientoAguaDTO2.setFmdCalcu((tecnologiaTratamientoAguaTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setFmh((tecnologiaTratamientoAguaTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmh() : null);
                tecnologiaTratamientoAguaDTO2.setFmhCalcu((tecnologiaTratamientoAguaTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setFmm((tecnologiaTratamientoAguaTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmm() : null);
                tecnologiaTratamientoAguaDTO2.setFmmCalcu((tecnologiaTratamientoAguaTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaDTO2.setRmKt((tecnologiaTratamientoAguaTmp.getRmKt() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmKt() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionColiformesFecalesporcen((tecnologiaTratamientoAguaTmp.getRmRemocionColiformesFecalesporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionColiformesFecalesporcen()
                    : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionCqoporcen((tecnologiaTratamientoAguaTmp.getRmRemocionCqoporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionCqoporcen() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionDboporcen((tecnologiaTratamientoAguaTmp.getRmRemocionDboporcen() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionDboporcen() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionHuevosh((tecnologiaTratamientoAguaTmp.getRmRemocionHuevosh() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionHuevosh() : null);
                tecnologiaTratamientoAguaDTO2.setRmRemocionSst((tecnologiaTratamientoAguaTmp.getRmRemocionSst() != null)
                    ? tecnologiaTratamientoAguaTmp.getRmRemocionSst() : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcv() : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaTmp.getSubtotalRecursos() : null);
                tecnologiaTratamientoAguaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaTmp.getTipoTecnologia() : null);
                tecnologiaTratamientoAguaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable1((tecnologiaTratamientoAguaTmp.getTsrVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable2((tecnologiaTratamientoAguaTmp.getTsrVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable3((tecnologiaTratamientoAguaTmp.getTsrVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setTsrVariable4((tecnologiaTratamientoAguaTmp.getTsrVariable4() != null)
                    ? tecnologiaTratamientoAguaTmp.getTsrVariable4() : null);
                tecnologiaTratamientoAguaDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaTmp.getUsruAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruAlturaTotalM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaTmp.getUsruAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruAlturaUtilM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaTmp.getUsruDistanciaALinderosM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruDistanciaALinderosM()
                    : null);
                tecnologiaTratamientoAguaDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaTmp.getUsruEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruEspesorDeLosaM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaTmp.getUsruEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruEspesorDeMurosM() : null);
                tecnologiaTratamientoAguaDTO2.setUsruL1M((tecnologiaTratamientoAguaTmp.getUsruL1M() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruL1M() : null);
                tecnologiaTratamientoAguaDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaTmp.getUsruProfundidadDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsruProfundidadDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaTmp.getUsuarioDigitacion() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable1((tecnologiaTratamientoAguaTmp.getVlteVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable2((tecnologiaTratamientoAguaTmp.getVlteVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setVlteVariable3((tecnologiaTratamientoAguaTmp.getVlteVariable3() != null)
                    ? tecnologiaTratamientoAguaTmp.getVlteVariable3() : null);
                tecnologiaTratamientoAguaDTO2.setZaeVariable1((tecnologiaTratamientoAguaTmp.getZaeVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaeVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZaldVariable1((tecnologiaTratamientoAguaTmp.getZaldVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaldVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZaldVariable2((tecnologiaTratamientoAguaTmp.getZaldVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZaldVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setZdVariable1((tecnologiaTratamientoAguaTmp.getZdVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZdVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZdVariable2((tecnologiaTratamientoAguaTmp.getZdVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZdVariable2() : null);
                tecnologiaTratamientoAguaDTO2.setZsVariable1((tecnologiaTratamientoAguaTmp.getZsVariable1() != null)
                    ? tecnologiaTratamientoAguaTmp.getZsVariable1() : null);
                tecnologiaTratamientoAguaDTO2.setZsVariable2((tecnologiaTratamientoAguaTmp.getZsVariable2() != null)
                    ? tecnologiaTratamientoAguaTmp.getZsVariable2() : null);
                
                tecnologiaTratamientoAguaDTO2.setSubtotalOM((tecnologiaTratamientoAguaTmp.getSubtotalOM() != null)
                        ? tecnologiaTratamientoAguaTmp.getSubtotalOM() : null);
                
                tecnologiaTratamientoAguaDTO.add(tecnologiaTratamientoAguaDTO2);
            }

            return tecnologiaTratamientoAguaDTO;
        } catch (Exception e) {
            throw e;
        }
    }
}
