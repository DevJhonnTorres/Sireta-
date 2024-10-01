package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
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
@Service("TecnologiaTratamientoAguaAnaerobiosLogic")
public class TecnologiaTratamientoAguaAnaerobiosLogic
    implements ITecnologiaTratamientoAguaAnaerobiosLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaAnaerobiosLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaAnaerobios entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaAnaerobiosDAO tecnologiaTratamientoAguaAnaerobiosDAO;
    
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;
    
    
    @Autowired
    IRecursosTtaguaLogic recursosTtaguaLogic ;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaAnaerobios> getTecnologiaTratamientoAguaAnaerobios()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaAnaerobios instances");

        List<TecnologiaTratamientoAguaAnaerobios> list = new ArrayList<TecnologiaTratamientoAguaAnaerobios>();

        try {
            list = tecnologiaTratamientoAguaAnaerobiosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaAnaerobios failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaAnaerobios");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaAnaerobios instance");

        try {
            
        	
        	
            tecnologiaTratamientoAguaAnaerobiosDAO.save(entity);

            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaAnaerobios(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
					tecnologiaTratamientoAguaDetalleDAO.save(valor);
				}
            }
            
            log.debug("save TecnologiaTratamientoAguaAnaerobios successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaAnaerobios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaAnaerobios instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaAnaerobios");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaAnaerobiosDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaAnaerobios successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaAnaerobios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaAnaerobios instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaAnaerobios");
            }

           

            tecnologiaTratamientoAguaAnaerobiosDAO.update(entity);
            
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaAnaerobios(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
				
           
           
				}
            }

            log.debug("update TecnologiaTratamientoAguaAnaerobios successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaAnaerobios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTecnologiaTratamientoAguaAnaerobios()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaAnaerobios> tecnologiaTratamientoAguaAnaerobios =
                tecnologiaTratamientoAguaAnaerobiosDAO.findAll();

            List<TecnologiaTratamientoAguaAnaerobiosDTO> tecnologiaTratamientoAguaAnaerobiosDTO =
                new ArrayList<TecnologiaTratamientoAguaAnaerobiosDTO>();

            for (TecnologiaTratamientoAguaAnaerobios tecnologiaTratamientoAguaAnaerobiosTmp : tecnologiaTratamientoAguaAnaerobios) {
                TecnologiaTratamientoAguaAnaerobiosDTO tecnologiaTratamientoAguaAnaerobiosDTO2 =
                    new TecnologiaTratamientoAguaAnaerobiosDTO();

                tecnologiaTratamientoAguaAnaerobiosDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaAnaerobiosTmp.getTecnologiaTratamientoAguaId());
                
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaAnaerobiosTmp.getDistancialinderosparaarea() != null)
                        ? tecnologiaTratamientoAguaAnaerobiosTmp.getDistancialinderosparaarea()
                        : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCalculoareafinal((tecnologiaTratamientoAguaAnaerobiosTmp.getCalculoareafinal() != null)
                        ? tecnologiaTratamientoAguaAnaerobiosTmp.getCalculoareafinal()
                        : null);
                
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlternativaStaId((tecnologiaTratamientoAguaAnaerobiosTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaDeExcavacionM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaDelLechoM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDelLechoM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDelLechoM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaTotalM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaUtilM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAncho((tecnologiaTratamientoAguaAnaerobiosTmp.getAncho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAncho() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAreaDelFiltroM2((tecnologiaTratamientoAguaAnaerobiosTmp.getAreaDelFiltroM2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAreaDelFiltroM2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setBordeLibre((tecnologiaTratamientoAguaAnaerobiosTmp.getBordeLibre() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getBordeLibre()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoDiarioFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiarioFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiarioFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoHorarioFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorarioFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorarioFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoM3d((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoM3d() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoM3d()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoMensualFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensualFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensualFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMedioLs((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMedioM3d((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioM3d() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioM3d()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaDbomgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaDqomlg((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaPh((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaSstmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaTemperatura((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setChequeoTiempoDeRetencionH((tecnologiaTratamientoAguaAnaerobiosTmp.getChequeoTiempoDeRetencionH() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getChequeoTiempoDeRetencionH()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCompania((tecnologiaTratamientoAguaAnaerobiosTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCompania() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setConstante1((tecnologiaTratamientoAguaAnaerobiosTmp.getConstante1() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getConstante1()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setConstante2((tecnologiaTratamientoAguaAnaerobiosTmp.getConstante2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getConstante2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAniocenso((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaComercial((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCenso2018((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaAnaerobiosTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdMunicipio((tecnologiaTratamientoAguaAnaerobiosTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPlanta((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdQmedioLs((tecnologiaTratamientoAguaAnaerobiosTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaAnaerobiosTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcDboMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcSstMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametro((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametro() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametroM((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroM() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametroMfiltro((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroMfiltro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroMfiltro()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDqoAfluenteMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDqoAfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDqoAfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDqoEfluenteMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDqoEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDqoEfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEficienciaDeRemocionDqo5((tecnologiaTratamientoAguaAnaerobiosTmp.getEficienciaDeRemocionDqo5() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEficienciaDeRemocionDqo5()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeLosaInferiorM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaInferiorM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaInferiorM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeLosaSuperiorM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaSuperiorM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaSuperiorM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeMurosM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEstado((tecnologiaTratamientoAguaAnaerobiosTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEstado() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFalsoFondo((tecnologiaTratamientoAguaAnaerobiosTmp.getFalsoFondo() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFalsoFondo()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFechaCreacion(tecnologiaTratamientoAguaAnaerobiosTmp.getFechaCreacion());
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFechaModificacion(tecnologiaTratamientoAguaAnaerobiosTmp.getFechaModificacion());
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmd((tecnologiaTratamientoAguaAnaerobiosTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmd() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmdCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmh((tecnologiaTratamientoAguaAnaerobiosTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmh() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmhCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmm((tecnologiaTratamientoAguaAnaerobiosTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmm() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmmCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setLargo((tecnologiaTratamientoAguaAnaerobiosTmp.getLargo() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getLargo() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setNumeroDeUnidades((tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setNumeroDeUnidades2((tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorosidadDelLecho((tecnologiaTratamientoAguaAnaerobiosTmp.getPorosidadDelLecho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorosidadDelLecho()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setRelacionLargoAncho((tecnologiaTratamientoAguaAnaerobiosTmp.getRelacionLargoAncho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getRelacionLargoAncho()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSeccionCircular((tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionCircular() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionCircular()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSeccionRectangular((tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionRectangular() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionRectangular()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSobrenadante((tecnologiaTratamientoAguaAnaerobiosTmp.getSobrenadante() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSobrenadante()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTiempoDeRetencionH((tecnologiaTratamientoAguaAnaerobiosTmp.getTiempoDeRetencionH() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTiempoDeRetencionH()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTipoTecnologia((tecnologiaTratamientoAguaAnaerobiosTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruDistanciaALinderosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruDistanciaALinderosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeLosaM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruL1M((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruL1M() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruL1M() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruProfundidadDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruProfundidadDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaAnaerobiosTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenDeMaterialRequerido((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeMaterialRequerido() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeMaterialRequerido()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenDeVaciosDeCadaFiltroM3((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeVaciosDeCadaFiltroM3() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeVaciosDeCadaFiltroM3()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenRequeridoDeMedioFiltranteM3((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenRequeridoDeMedioFiltranteM3() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenRequeridoDeMedioFiltranteM3()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO.add(tecnologiaTratamientoAguaAnaerobiosDTO2);
            }

            return tecnologiaTratamientoAguaAnaerobiosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaAnaerobios getTecnologiaTratamientoAguaAnaerobios(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaAnaerobios instance");

        TecnologiaTratamientoAguaAnaerobios entity = null;

        try {
            entity = tecnologiaTratamientoAguaAnaerobiosDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaAnaerobios failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaAnaerobios");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaAnaerobios> findPageTecnologiaTratamientoAguaAnaerobios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaAnaerobios> entity = null;

        try {
            entity = tecnologiaTratamientoAguaAnaerobiosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaAnaerobios Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaAnaerobios()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaAnaerobiosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaAnaerobios Count");
        } finally {
        }

        return entity;
    }
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTratamientoAguaAnaerobiosByFiltros( String tipoTecno)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaAnaerobios> tecnologiaTratamientoAguaAnaerobios = tecnologiaTratamientoAguaAnaerobiosDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

            List<TecnologiaTratamientoAguaAnaerobiosDTO> TecnologiaTratamientoAguaAnaerobiosDTO = new ArrayList<TecnologiaTratamientoAguaAnaerobiosDTO>();

            for (TecnologiaTratamientoAguaAnaerobios tecnologiaTratamientoAguaAnaerobiosTmp : tecnologiaTratamientoAguaAnaerobios) {
                TecnologiaTratamientoAguaAnaerobiosDTO tecnologiaTratamientoAguaAnaerobiosDTO2 = new TecnologiaTratamientoAguaAnaerobiosDTO();
                
                
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaAnaerobiosTmp.getTecnologiaTratamientoAguaId());
                
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaAnaerobiosTmp.getDistancialinderosparaarea() != null)
                        ? tecnologiaTratamientoAguaAnaerobiosTmp.getDistancialinderosparaarea()
                        : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCalculoareafinal((tecnologiaTratamientoAguaAnaerobiosTmp.getCalculoareafinal() != null)
                        ? tecnologiaTratamientoAguaAnaerobiosTmp.getCalculoareafinal()
                        : null);
                
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlternativaStaId((tecnologiaTratamientoAguaAnaerobiosTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaDeExcavacionM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaDelLechoM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDelLechoM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaDelLechoM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaTotalM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAlturaUtilM((tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAncho((tecnologiaTratamientoAguaAnaerobiosTmp.getAncho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAncho() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setAreaDelFiltroM2((tecnologiaTratamientoAguaAnaerobiosTmp.getAreaDelFiltroM2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getAreaDelFiltroM2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setBordeLibre((tecnologiaTratamientoAguaAnaerobiosTmp.getBordeLibre() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getBordeLibre()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoDiarioFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiarioFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoDiarioFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoHorarioFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorarioFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoHorarioFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoM3d((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoM3d() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoM3d()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMaximoMensualFdm((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensualFdm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMaximoMensualFdm()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMedioLs((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCaudalMedioM3d((tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioM3d() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCaudalMedioM3d()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaDbomgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaDqomlg((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaPh((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaSstmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCdaTemperatura((tecnologiaTratamientoAguaAnaerobiosTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setChequeoTiempoDeRetencionH((tecnologiaTratamientoAguaAnaerobiosTmp.getChequeoTiempoDeRetencionH() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getChequeoTiempoDeRetencionH()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setCompania((tecnologiaTratamientoAguaAnaerobiosTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getCompania() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setConstante1((tecnologiaTratamientoAguaAnaerobiosTmp.getConstante1() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getConstante1()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setConstante2((tecnologiaTratamientoAguaAnaerobiosTmp.getConstante2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getConstante2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAniocenso((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaComercial((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCenso2018((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaAnaerobiosTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaAnaerobiosTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaAnaerobiosTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdMunicipio((tecnologiaTratamientoAguaAnaerobiosTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPlanta((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdQmedioLs((tecnologiaTratamientoAguaAnaerobiosTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaAnaerobiosTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcDboMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDdcSstMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametro((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametro() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametroM((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroM() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDiametroMfiltro((tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroMfiltro() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDiametroMfiltro()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDqoAfluenteMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDqoAfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDqoAfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setDqoEfluenteMgl((tecnologiaTratamientoAguaAnaerobiosTmp.getDqoEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getDqoEfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEficienciaDeRemocionDqo5((tecnologiaTratamientoAguaAnaerobiosTmp.getEficienciaDeRemocionDqo5() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEficienciaDeRemocionDqo5()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeLosaInferiorM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaInferiorM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaInferiorM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeLosaSuperiorM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaSuperiorM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeLosaSuperiorM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEspesorDeMurosM((tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setEstado((tecnologiaTratamientoAguaAnaerobiosTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getEstado() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFalsoFondo((tecnologiaTratamientoAguaAnaerobiosTmp.getFalsoFondo() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFalsoFondo()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFechaCreacion(tecnologiaTratamientoAguaAnaerobiosTmp.getFechaCreacion());
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFechaModificacion(tecnologiaTratamientoAguaAnaerobiosTmp.getFechaModificacion());
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmd((tecnologiaTratamientoAguaAnaerobiosTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmd() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmdCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmh((tecnologiaTratamientoAguaAnaerobiosTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmh() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmhCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmm((tecnologiaTratamientoAguaAnaerobiosTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmm() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setFmmCalcu((tecnologiaTratamientoAguaAnaerobiosTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setLargo((tecnologiaTratamientoAguaAnaerobiosTmp.getLargo() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getLargo() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setNumeroDeUnidades((tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setNumeroDeUnidades2((tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades2() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getNumeroDeUnidades2()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setPorosidadDelLecho((tecnologiaTratamientoAguaAnaerobiosTmp.getPorosidadDelLecho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getPorosidadDelLecho()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setRelacionLargoAncho((tecnologiaTratamientoAguaAnaerobiosTmp.getRelacionLargoAncho() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getRelacionLargoAncho()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSeccionCircular((tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionCircular() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionCircular()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSeccionRectangular((tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionRectangular() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSeccionRectangular()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSobrenadante((tecnologiaTratamientoAguaAnaerobiosTmp.getSobrenadante() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSobrenadante()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTiempoDeRetencionH((tecnologiaTratamientoAguaAnaerobiosTmp.getTiempoDeRetencionH() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTiempoDeRetencionH()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTipoTecnologia((tecnologiaTratamientoAguaAnaerobiosTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruAlturaTotalM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruAlturaUtilM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruDistanciaALinderosM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruDistanciaALinderosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruDistanciaALinderosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruEspesorDeLosaM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeLosaM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruEspesorDeMurosM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruL1M((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruL1M() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruL1M() : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsruProfundidadDeExcavacionM((tecnologiaTratamientoAguaAnaerobiosTmp.getUsruProfundidadDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsruProfundidadDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaAnaerobiosTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenDeMaterialRequerido((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeMaterialRequerido() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeMaterialRequerido()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenDeVaciosDeCadaFiltroM3((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeVaciosDeCadaFiltroM3() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenDeVaciosDeCadaFiltroM3()
                    : null);
                tecnologiaTratamientoAguaAnaerobiosDTO2.setVolumenRequeridoDeMedioFiltranteM3((tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenRequeridoDeMedioFiltranteM3() != null)
                    ? tecnologiaTratamientoAguaAnaerobiosTmp.getVolumenRequeridoDeMedioFiltranteM3()
                    : null);
                
                
                TecnologiaTratamientoAguaAnaerobiosDTO.add(tecnologiaTratamientoAguaAnaerobiosDTO2);
            }

            return TecnologiaTratamientoAguaAnaerobiosDTO;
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
    public List<TecnologiaTratamientoAguaAnaerobios> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaAnaerobios> list = new ArrayList<TecnologiaTratamientoAguaAnaerobios>();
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
            list = tecnologiaTratamientoAguaAnaerobiosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
