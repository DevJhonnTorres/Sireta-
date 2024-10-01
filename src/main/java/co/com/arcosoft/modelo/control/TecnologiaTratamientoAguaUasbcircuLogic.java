package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaUasbcircuDTO;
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
@Service("TecnologiaTratamientoAguaUasbcircuLogic")
public class TecnologiaTratamientoAguaUasbcircuLogic
    implements ITecnologiaTratamientoAguaUasbcircuLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaUasbcircuLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaUasbcircu entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaUasbcircuDAO tecnologiaTratamientoAguaUasbcircuDAO;
    
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;
    
    
    @Autowired
    IRecursosTtaguaLogic recursosTtaguaLogic ;
    

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaUasbcircu> getTecnologiaTratamientoAguaUasbcircu()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaUasbcircu instances");

        List<TecnologiaTratamientoAguaUasbcircu> list = new ArrayList<TecnologiaTratamientoAguaUasbcircu>();

        try {
            list = tecnologiaTratamientoAguaUasbcircuDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaUasbcircu failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaUasbcircu");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaUasbcircu instance");

        try {
        	 tecnologiaTratamientoAguaUasbcircuDAO.save(entity);
        	 if (dataDetalle != null) {

 				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

 					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

 					valor.setCantidad(valorDto.getCantidad());
 					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
 					valor.setValorUnitario(valorDto.getValorUnitario());
 					valor.setValorTotal(valorDto.getValorTotal());
 					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
 					valor.setObservacion(valorDto.getObservacion());
 					valor.setTecnologiaTratamientoAguaUASBCircu(entity);
 					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
 						RecursosTtagua recursosTtagua = recursosTtaguaLogic
 								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
 						valor.setRecursosTtagua(recursosTtagua);
 					}
 					tecnologiaTratamientoAguaDetalleDAO.save(valor);
 				}
             }
      
            log.debug("save TecnologiaTratamientoAguaUasbcircu successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaUasbcircu failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaUasbcircu instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaUasbcircu");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaUasbcircuDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaUasbcircu successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaUasbcircu failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaUasbcircu instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaUasbcircu");
            }

           

            tecnologiaTratamientoAguaUasbcircuDAO.update(entity);
            
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaUASBCircu(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
				
           
           
				}
            }
            

            log.debug("update TecnologiaTratamientoAguaUasbcircu successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaUasbcircu failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTecnologiaTratamientoAguaUasbcircu()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaUasbcircu> tecnologiaTratamientoAguaUasbcircu =
                tecnologiaTratamientoAguaUasbcircuDAO.findAll();

            List<TecnologiaTratamientoAguaUasbcircuDTO> tecnologiaTratamientoAguaUasbcircuDTO =
                new ArrayList<TecnologiaTratamientoAguaUasbcircuDTO>();

            for (TecnologiaTratamientoAguaUasbcircu tecnologiaTratamientoAguaUasbcircuTmp : tecnologiaTratamientoAguaUasbcircu) {
                TecnologiaTratamientoAguaUasbcircuDTO tecnologiaTratamientoAguaUasbcircuDTO2 =
                    new TecnologiaTratamientoAguaUasbcircuDTO();
                
                tecnologiaTratamientoAguaUasbcircuDTO2.setAlternativastaid((tecnologiaTratamientoAguaUasbcircuTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaUasbcircuTmp.getAlternativastaid()
                        : null);

                tecnologiaTratamientoAguaUasbcircuDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaUasbcircuTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaUasbcircuTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaUasbcircuTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaUasbcircuTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaUasbcircuTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaDbomgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaDqomlg((tecnologiaTratamientoAguaUasbcircuTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaUasbcircuTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaPh((tecnologiaTratamientoAguaUasbcircuTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaSstmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCdaTemperatura((tecnologiaTratamientoAguaUasbcircuTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setCompania((tecnologiaTratamientoAguaUasbcircuTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getCompania() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdAniocenso((tecnologiaTratamientoAguaUasbcircuTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaComercial((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCenso2018((tecnologiaTratamientoAguaUasbcircuTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaUasbcircuTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaUasbcircuTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaUasbcircuTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdMunicipio((tecnologiaTratamientoAguaUasbcircuTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaUasbcircuTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdPlanta((tecnologiaTratamientoAguaUasbcircuTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdQmedioLs((tecnologiaTratamientoAguaUasbcircuTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaUasbcircuTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcDboMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaUasbcircuTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setDdcSstMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setEstado((tecnologiaTratamientoAguaUasbcircuTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getEstado() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFechaCreacion(tecnologiaTratamientoAguaUasbcircuTmp.getFechaCreacion());
                tecnologiaTratamientoAguaUasbcircuDTO2.setFechaModificacion(tecnologiaTratamientoAguaUasbcircuTmp.getFechaModificacion());
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmd((tecnologiaTratamientoAguaUasbcircuTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmd() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmdCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmh((tecnologiaTratamientoAguaUasbcircuTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmh() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmhCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmm((tecnologiaTratamientoAguaUasbcircuTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmm() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setFmmCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setTipoTecnologia((tecnologiaTratamientoAguaUasbcircuTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbDboEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbDboEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbDboEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbDqoEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbDqoEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbDqoEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbRemocionDboporcen((tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDboporcen() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDboporcen()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbRemocionDqoporcen((tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDqoporcen() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDqoporcen()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbSstEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbSstEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbSstEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccColiformesFecalesPercapita((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccColiformesFecalesPercapita() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccColiformesFecalesPercapita()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccDbo5PercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDbo5PercapitaKgHab() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDbo5PercapitaKgHab()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccDqoPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDqoPercapitaKgHab() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDqoPercapitaKgHab()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccEColiPercapitaUfcHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccEColiPercapitaUfcHab() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccEColiPercapitaUfcHab()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccHuevosDeHelmintosPercapita((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccHuevosDeHelmintosPercapita() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccHuevosDeHelmintosPercapita()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccNitrogenoTotalPercapitaKg((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccNitrogenoTotalPercapitaKg() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccNitrogenoTotalPercapitaKg()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccSstPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSstPercapitaKgHab() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSstPercapitaKgHab()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccSulfatosPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSulfatosPercapitaKgHab() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSulfatosPercapitaKgHab()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdDbo5AfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDbo5AfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDbo5AfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdDqoAfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDqoAfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDqoAfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdSstAfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdSstAfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdSstAfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdTaTemperaturaAmbienteOc((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTaTemperaturaAmbienteOc() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTaTemperaturaAmbienteOc()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdTitemperaturaAfluenteOc((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTitemperaturaAfluenteOc() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTitemperaturaAfluenteOc()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaDboMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDboMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDboMgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaDqoMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDqoMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDqoMgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaEColiUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaHuevosDeHelmintosHuevosLitro() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaHuevosDeHelmintosHuevosLitro()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaNitogenoTotalMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaNitogenoTotalMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaNitogenoTotalMgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaSstMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSstMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSstMgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaSulfatosMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSulfatosMgl() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSulfatosMgl()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaDeExcavacionM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaTotalM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaUtilM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirDiametroInteriorM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirDiametroInteriorM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirDiametroInteriorM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirEspesorDeLosaM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeLosaM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirEspesorDeMurosM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirL1M((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirL1M() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirL1M() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalDeCadaReactorLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeCadaReactorLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeCadaReactorLs()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalDeDisenioLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeDisenioLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeDisenioLs()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalMaximoLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMaximoLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMaximoLs()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalMedioLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMedioLs() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMedioLs()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosDboMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDboMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDboMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosDqoMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDqoMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDqoMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosNumeroDeUnidades((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosSstMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosSstMgL() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosSstMgL()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAlturaM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAlturaM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAlturaM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAnchoM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAnchoM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAnchoM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAreaM2((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAreaM2() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAreaM2()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenCargaOrganicaKgdqo((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenCargaOrganicaKgdqo() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenCargaOrganicaKgdqo()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenDiametroM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenDiametroM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenDiametroM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenLargoM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenLargoM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenLargoM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenRelacionLb((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenRelacionLb() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenRelacionLb()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenTiempoRetencionH((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenTiempoRetencionH() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenTiempoRetencionH()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenVelocidadMh((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVelocidadMh() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVelocidadMh()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenVolumenM3((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVolumenM3() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVolumenM3()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruDistanciaALinderosM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruDistanciaALinderosM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeLosaM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruL1M((tecnologiaTratamientoAguaUasbcircuTmp.getUsruL1M() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruL1M() : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruProfundidadDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruProfundidadDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaUasbcircuTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaUasbcircuTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaUasbcircuDTO.add(tecnologiaTratamientoAguaUasbcircuDTO2);
            }

            return tecnologiaTratamientoAguaUasbcircuDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaUasbcircu getTecnologiaTratamientoAguaUasbcircu(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaUasbcircu instance");

        TecnologiaTratamientoAguaUasbcircu entity = null;

        try {
            entity = tecnologiaTratamientoAguaUasbcircuDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaUasbcircu failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaUasbcircu");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaUasbcircu> findPageTecnologiaTratamientoAguaUasbcircu(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaUasbcircu> entity = null;

        try {
            entity = tecnologiaTratamientoAguaUasbcircuDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaUasbcircu Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaUasbcircu()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaUasbcircuDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaUasbcircu Count");
        } finally {
        }

        return entity;
    }
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTratamientoAguaUASBByFiltros( String tipoTecno)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaUasbcircu> tecnologiaTratamientoAguaUasbcircus = tecnologiaTratamientoAguaUasbcircuDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

            List<TecnologiaTratamientoAguaUasbcircuDTO> tecnologiaTratamientoAguaUasbcircuDTO = new ArrayList<TecnologiaTratamientoAguaUasbcircuDTO>();

            for (TecnologiaTratamientoAguaUasbcircu tecnologiaTratamientoAguaUasbcircuTmp : tecnologiaTratamientoAguaUasbcircus) {
            	TecnologiaTratamientoAguaUasbcircuDTO tecnologiaTratamientoAguaUasbcircuDTO2 = new TecnologiaTratamientoAguaUasbcircuDTO();
            	
            	 tecnologiaTratamientoAguaUasbcircuDTO2.setAlternativastaid((tecnologiaTratamientoAguaUasbcircuTmp.getAlternativastaid() != null)
                         ? tecnologiaTratamientoAguaUasbcircuTmp.getAlternativastaid()
                         : null);

                 tecnologiaTratamientoAguaUasbcircuDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaUasbcircuTmp.getTecnologiaTratamientoAguaId());
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcDbo5PercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcDbo5PercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcDqoPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcDqoPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcEcoliPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcEcoliPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaUasbcircuTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcSstPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcSstPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaUasbcircuTmp.getApdcSulfatosPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getApdcSulfatosPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoDiario() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoDiario()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoHorario() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoHorario()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoMensual() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCaudalMaximoMensual()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddDbo5AfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddDbo5AfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddDqoAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddDqoAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaUasbcircuTmp.getCcddSstAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddSstAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaUasbcircuTmp.getCcddTaTemperaturaAmbienteoc() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddTaTemperaturaAmbienteoc()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaUasbcircuTmp.getCcddTitemperaturaAfluenteoc() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCcddTitemperaturaAfluenteoc()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaUasbcircuTmp.getCdaColiformesFecalesUfc100ml() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaColiformesFecalesUfc100ml()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaDbomgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaDbomgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaDbomgl() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaDqomlg((tecnologiaTratamientoAguaUasbcircuTmp.getCdaDqomlg() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaDqomlg() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getCdaEcoliUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaEcoliUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaUasbcircuTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaHuevosDeHelmintosHuevoslitro()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaNitrogenoTotalmgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaNitrogenoTotalmgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaPh((tecnologiaTratamientoAguaUasbcircuTmp.getCdaPh() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaPh() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaSstmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaSstmgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaSstmgl() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaUasbcircuTmp.getCdaSulfatosmgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaSulfatosmgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCdaTemperatura((tecnologiaTratamientoAguaUasbcircuTmp.getCdaTemperatura() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCdaTemperatura()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setCompania((tecnologiaTratamientoAguaUasbcircuTmp.getCompania() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getCompania() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdAniocenso((tecnologiaTratamientoAguaUasbcircuTmp.getDdAniocenso() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAniocenso()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaComercial((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaComercial() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaComercial()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaIndustrial() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaIndustrial()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInfiltracionHas() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInfiltracionHas()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInstitucionales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdAreaInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesComerciales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesDomesticas()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesIndustriales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeAguasResidualesInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeInfiltracionLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalDeInfiltracionLs()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalTotalDeAguasResiduales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCaudalTotalDeAguasResiduales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCenso2018((tecnologiaTratamientoAguaUasbcircuTmp.getDdCenso2018() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCenso2018()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaUasbcircuTmp.getDdCoberturaDeAlcantarillado() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdCoberturaDeAlcantarillado()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaUasbcircuTmp.getDdDotacionNeta() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdDotacionNeta()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorDeRetorno() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorDeRetorno()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaUasbcircuTmp.getDdInfiltracionLshas() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdInfiltracionLshas()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdMunicipio((tecnologiaTratamientoAguaUasbcircuTmp.getDdMunicipio() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdMunicipio()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeHabitantesPorVivienda()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeUsuarios() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdNumeroDeUsuarios()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaUasbcircuTmp.getDdPeriodoDeDisenio() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPeriodoDeDisenio()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdPlanta((tecnologiaTratamientoAguaUasbcircuTmp.getDdPlanta() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPlanta() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionActual() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionActual()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionEsperada() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdPoblacionEsperada()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdQmedioLs((tecnologiaTratamientoAguaUasbcircuTmp.getDdQmedioLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdQmedioLs() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaUasbcircuTmp.getDdTasaGeometrica() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdTasaGeometrica()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeCadaReactor() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeCadaReactor()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeDiseniols() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalDeDiseniols()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMaximols() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMaximols()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMediols() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcCaudalMediols()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcDboMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcDboMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcDboMgl() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcDqoMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcDqoMgl() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaUasbcircuTmp.getDdcNumeroDeUnidades() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcNumeroDeUnidades()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setDdcSstMgl((tecnologiaTratamientoAguaUasbcircuTmp.getDdcSstMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getDdcSstMgl() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setEstado((tecnologiaTratamientoAguaUasbcircuTmp.getEstado() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getEstado() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFechaCreacion(tecnologiaTratamientoAguaUasbcircuTmp.getFechaCreacion());
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFechaModificacion(tecnologiaTratamientoAguaUasbcircuTmp.getFechaModificacion());
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmd((tecnologiaTratamientoAguaUasbcircuTmp.getFmd() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmd() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmdCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmdCalcu() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmdCalcu() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmh((tecnologiaTratamientoAguaUasbcircuTmp.getFmh() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmh() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmhCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmhCalcu() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmhCalcu() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmm((tecnologiaTratamientoAguaUasbcircuTmp.getFmm() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmm() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setFmmCalcu((tecnologiaTratamientoAguaUasbcircuTmp.getFmmCalcu() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getFmmCalcu() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenAdministracion() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenAdministracion()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenImprevistos() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenImprevistos()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenIvaSobreUtilidad() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenIvaSobreUtilidad()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getPorcenUtilidad() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getPorcenUtilidad()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcv() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcv()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvAdministracion() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvAdministracion()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvImprevistos() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvImprevistos()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaEquipos() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaEquipos()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvUtilidad() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalCostoOcvUtilidad()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalRecursos() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getSubtotalRecursos()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setTipoTecnologia((tecnologiaTratamientoAguaUasbcircuTmp.getTipoTecnologia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getTipoTecnologia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerAnio() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerAnio()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerProyectado() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getTotalCostoOcvPrimerProyectado()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbDboEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbDboEfluenteMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbDboEfluenteMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbDqoEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbDqoEfluenteMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbDqoEfluenteMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbRemocionDboporcen((tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDboporcen() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDboporcen()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbRemocionDqoporcen((tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDqoporcen() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbRemocionDqoporcen()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbSstEfluenteMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbSstEfluenteMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbSstEfluenteMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccColiformesFecalesPercapita((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccColiformesFecalesPercapita() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccColiformesFecalesPercapita()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccDbo5PercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDbo5PercapitaKgHab() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDbo5PercapitaKgHab()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccDqoPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDqoPercapitaKgHab() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccDqoPercapitaKgHab()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccEColiPercapitaUfcHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccEColiPercapitaUfcHab() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccEColiPercapitaUfcHab()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccHuevosDeHelmintosPercapita((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccHuevosDeHelmintosPercapita() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccHuevosDeHelmintosPercapita()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccNitrogenoTotalPercapitaKg((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccNitrogenoTotalPercapitaKg() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccNitrogenoTotalPercapitaKg()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccSstPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSstPercapitaKgHab() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSstPercapitaKgHab()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbapccSulfatosPercapitaKgHab((tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSulfatosPercapitaKgHab() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbapccSulfatosPercapitaKgHab()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdDbo5AfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDbo5AfluenteKgDia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDbo5AfluenteKgDia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdDqoAfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDqoAfluenteKgDia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdDqoAfluenteKgDia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdSstAfluenteKgDia((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdSstAfluenteKgDia() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdSstAfluenteKgDia()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdTaTemperaturaAmbienteOc((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTaTemperaturaAmbienteOc() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTaTemperaturaAmbienteOc()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbccdTitemperaturaAfluenteOc((tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTitemperaturaAfluenteOc() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbccdTitemperaturaAfluenteOc()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaColiformesFecalesUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaColiformesFecalesUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaDboMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDboMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDboMgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaDqoMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDqoMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaDqoMgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaEColiUfc100Ml((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaEColiUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaEColiUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaHuevosDeHelmintosHuevosLitro() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaHuevosDeHelmintosHuevosLitro()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaNitogenoTotalMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaNitogenoTotalMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaNitogenoTotalMgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaSstMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSstMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSstMgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcdaSulfatosMgl((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSulfatosMgl() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcdaSulfatosMgl()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaDeExcavacionM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaDeExcavacionM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaDeExcavacionM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaTotalM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaTotalM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaTotalM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirAlturaUtilM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaUtilM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirAlturaUtilM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirDiametroInteriorM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirDiametroInteriorM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirDiametroInteriorM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirEspesorDeLosaM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeLosaM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeLosaM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirEspesorDeMurosM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeMurosM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirEspesorDeMurosM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbcirL1M((tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirL1M() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbcirL1M() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalDeCadaReactorLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeCadaReactorLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeCadaReactorLs()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalDeDisenioLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeDisenioLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalDeDisenioLs()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalMaximoLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMaximoLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMaximoLs()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosCaudalMedioLs((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMedioLs() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosCaudalMedioLs()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosDboMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDboMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDboMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosDqoMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDqoMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosDqoMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosNumeroDeUnidades((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosNumeroDeUnidades() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosNumeroDeUnidades()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdatosSstMgL((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosSstMgL() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdatosSstMgL()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAlturaM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAlturaM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAlturaM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAnchoM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAnchoM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAnchoM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenAreaM2((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAreaM2() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenAreaM2()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenCargaOrganicaKgdqo((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenCargaOrganicaKgdqo() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenCargaOrganicaKgdqo()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenDiametroM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenDiametroM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenDiametroM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenLargoM((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenLargoM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenLargoM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenRelacionLb((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenRelacionLb() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenRelacionLb()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenTiempoRetencionH((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenTiempoRetencionH() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenTiempoRetencionH()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenVelocidadMh((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVelocidadMh() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVelocidadMh()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUasbdimenVolumenM3((tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVolumenM3() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUasbdimenVolumenM3()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaTotalM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaTotalM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaUtilM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruAlturaUtilM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruDistanciaALinderosM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruDistanciaALinderosM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeLosaM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeLosaM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeMurosM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruEspesorDeMurosM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruL1M((tecnologiaTratamientoAguaUasbcircuTmp.getUsruL1M() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruL1M() : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaUasbcircuTmp.getUsruProfundidadDeExcavacionM() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsruProfundidadDeExcavacionM()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaUasbcircuTmp.getUsuarioDigitacion() != null)
                     ? tecnologiaTratamientoAguaUasbcircuTmp.getUsuarioDigitacion()
                     : null);
                 tecnologiaTratamientoAguaUasbcircuDTO.add(tecnologiaTratamientoAguaUasbcircuDTO2);
             }

             return tecnologiaTratamientoAguaUasbcircuDTO;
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
    public List<TecnologiaTratamientoAguaUasbcircu> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaUasbcircu> list = new ArrayList<TecnologiaTratamientoAguaUasbcircu>();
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
            list = tecnologiaTratamientoAguaUasbcircuDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
