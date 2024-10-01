package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;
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
@Service("TecnologiaTratamientoAguaSediprimaLogic")
public class TecnologiaTratamientoAguaSediprimaLogic
    implements ITecnologiaTratamientoAguaSediprimaLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediprimaLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaSediprima entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaSediprimaDAO tecnologiaTratamientoAguaSediprimaDAO;
    
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;
    
    
    @Autowired
    IRecursosTtaguaLogic recursosTtaguaLogic ;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediprima> getTecnologiaTratamientoAguaSediprima()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaSediprima instances");

        List<TecnologiaTratamientoAguaSediprima> list = new ArrayList<TecnologiaTratamientoAguaSediprima>();

        try {
            list = tecnologiaTratamientoAguaSediprimaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaSediprima failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaSediprima");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaSediprima instance");

        try {
           

            tecnologiaTratamientoAguaSediprimaDAO.save(entity);
            
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaSedimentador(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
					tecnologiaTratamientoAguaDetalleDAO.save(valor);
				}
            }

            log.debug("save TecnologiaTratamientoAguaSediprima successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaSediprima failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaSediprima instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaSediprima");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaSediprimaDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaSediprima successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaSediprima failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaSediprima instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaSediprima");
            }

            tecnologiaTratamientoAguaSediprimaDAO.update(entity);
            if (dataDetalle != null) {

				for (TecnologiaTratamientoAguaDetalleDTO valorDto : dataDetalle) {

					TecnologiaTratamientoAguaDetalle valor = new TecnologiaTratamientoAguaDetalle();

					valor.setCantidad(valorDto.getCantidad());
					// valor.setRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
					valor.setValorUnitario(valorDto.getValorUnitario());
					valor.setValorTotal(valorDto.getValorTotal());
					valor.setDescUnidadMedida(valorDto.getDescUnidadMedida());
					valor.setObservacion(valorDto.getObservacion());
					valor.setTecnologiaTratamientoAguaSedimentador(entity);
					if (valorDto.getRecursosTtaguaId_RecursosTtagua() != null) {
						RecursosTtagua recursosTtagua = recursosTtaguaLogic
								.getRecursosTtagua(valorDto.getRecursosTtaguaId_RecursosTtagua());
						valor.setRecursosTtagua(recursosTtagua);
					}
				
           
           
				}
            }

            

            log.debug("update TecnologiaTratamientoAguaSediprima successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaSediprima failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTecnologiaTratamientoAguaSediprima()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaSediprima> tecnologiaTratamientoAguaSediprima =
                tecnologiaTratamientoAguaSediprimaDAO.findAll();

            List<TecnologiaTratamientoAguaSediprimaDTO> tecnologiaTratamientoAguaSediprimaDTO =
                new ArrayList<TecnologiaTratamientoAguaSediprimaDTO>();

            for (TecnologiaTratamientoAguaSediprima tecnologiaTratamientoAguaSediprimaTmp : tecnologiaTratamientoAguaSediprima) {
                TecnologiaTratamientoAguaSediprimaDTO tecnologiaTratamientoAguaSediprimaDTO2 = new TecnologiaTratamientoAguaSediprimaDTO();
                
                tecnologiaTratamientoAguaSediprimaDTO2.setAlternativastaid((tecnologiaTratamientoAguaSediprimaTmp.getAlternativastaid() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getAlternativastaid()
                        : null);

                tecnologiaTratamientoAguaSediprimaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaSediprimaTmp.getTecnologiaTratamientoAguaId());
                
                tecnologiaTratamientoAguaSediprimaDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaSediprimaTmp.getDistancialinderosparaarea() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getDistancialinderosparaarea()
                        : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalculoareafinal((tecnologiaTratamientoAguaSediprimaTmp.getCalculoareafinal() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getCalculoareafinal()
                        : null);
                
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediDbo5PercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediDqoPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediEColiPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediEColiPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediEColiPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediSstPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApccsediSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaSediprimaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediAlturaUtil((tecnologiaTratamientoAguaSediprimaTmp.getCalsediAlturaUtil() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediAlturaUtil()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediAreaUnidad((tecnologiaTratamientoAguaSediprimaTmp.getCalsediAreaUnidad() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediAreaUnidad()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediCaudalPorUnidad((tecnologiaTratamientoAguaSediprimaTmp.getCalsediCaudalPorUnidad() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediCaudalPorUnidad()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemdbo5((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdbo5() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdbo5()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemdqo((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdqo() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdqo()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionColiformesFecales((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionColiformesFecales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionColiformesFecales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionEcoli((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionEcoli() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionEcoli()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionHuevosDeHelmintos((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionHuevosDeHelmintos() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionHuevosDeHelmintos()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionNitrogenoTotal((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionNitrogenoTotal() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionNitrogenoTotal()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemsst((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsst() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsst()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemsulfatos((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsulfatos() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsulfatos()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediSeccion((tecnologiaTratamientoAguaSediprimaTmp.getCalsediSeccion() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediSeccion()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediTiempoDeRetencion((tecnologiaTratamientoAguaSediprimaTmp.getCalsediTiempoDeRetencion() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediTiempoDeRetencion()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCalsediVolumen((tecnologiaTratamientoAguaSediprimaTmp.getCalsediVolumen() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediVolumen()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaSediprimaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaSediprimaTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediDbo5AfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediDqoAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediSstAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediTaTemperaturaAmbienteOc((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTaTemperaturaAmbienteOc() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTaTemperaturaAmbienteOc()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediTiTemperaturaAfluenteOc((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTiTemperaturaAfluenteOc() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTiTemperaturaAfluenteOc()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaSediprimaTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaSediprimaTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaSediprimaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaPh((tecnologiaTratamientoAguaSediprimaTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaSediprimaTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdasediColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediDboMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediDboMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediDboMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediDqoMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediDqoMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediDqoMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediEColiUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdasediEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaSediprimaTmp.getCdasediHuevosDeHelmintosHuevosLitro() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediHuevosDeHelmintosHuevosLitro()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediNitrogenoTotalMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediNitrogenoTotalMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediNitrogenoTotalMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediSstMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediSstMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediSstMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediSulfatosMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediSulfatosMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediSulfatosMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCdasediTemperaturaGradosC((tecnologiaTratamientoAguaSediprimaTmp.getCdasediTemperaturaGradosC() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediTemperaturaGradosC()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediCargaAplicadaParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaAplicadaParaCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaAplicadaParaCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediCargaSobreVertederosParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaSobreVertederosParaCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaSobreVertederosParaCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCompania((tecnologiaTratamientoAguaSediprimaTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCompania() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCrisediAlturaM((tecnologiaTratamientoAguaSediprimaTmp.getCrisediAlturaM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediAlturaM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCrisediCargaSobreElVertederoM3mDia((tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSobreElVertederoM3mDia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSobreElVertederoM3mDia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCrisediCargaSuperficialAplicadaM3m2d((tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSuperficialAplicadaM3m2d() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSuperficialAplicadaM3m2d()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCrisediNumeroDeUnidades((tecnologiaTratamientoAguaSediprimaTmp.getCrisediNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCrisediTiempoDeRetencionMinimoHoras((tecnologiaTratamientoAguaSediprimaTmp.getCrisediTiempoDeRetencionMinimoHoras() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediTiempoDeRetencionMinimoHoras()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdAniocenso((tecnologiaTratamientoAguaSediprimaTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCenso2018((tecnologiaTratamientoAguaSediprimaTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaSediprimaTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaSediprimaTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaSediprimaTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdMunicipio((tecnologiaTratamientoAguaSediprimaTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaSediprimaTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdPlanta((tecnologiaTratamientoAguaSediprimaTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaSediprimaTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdQmedioLs() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaSediprimaTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaSediprimaTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaDeExcavacionM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaTotalM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaUtil((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaUtil() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaUtil()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediDiametroM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediDiametroM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediDiametroM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediEspesorDeMurosM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediEspesorLosaM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorLosaM() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorLosaM()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setDscsediL1M((tecnologiaTratamientoAguaSediprimaTmp.getDscsediL1M() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediL1M() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setEstado((tecnologiaTratamientoAguaSediprimaTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getEstado() : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setFechaCreacion(tecnologiaTratamientoAguaSediprimaTmp.getFechaCreacion());
                tecnologiaTratamientoAguaSediprimaDTO2.setFechaModificacion(tecnologiaTratamientoAguaSediprimaTmp.getFechaModificacion());
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getRemosediColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediDbo5EfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediDbo5EfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediDbo5EfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediDqoEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediDqoEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediDqoEfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediEColiUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getRemosediEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediHuevosDeHelmintosHuevosl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediHuevosDeHelmintosHuevosl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediHuevosDeHelmintosHuevosl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediNitrogenoTotalMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediNitrogenoTotalMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediNitrogenoTotalMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediSstEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediSstEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediSstEfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setRemosediSulfatosEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediSulfatosEfluenteMgl() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediSulfatosEfluenteMgl()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaSediprimaTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaSediprimaTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaSediprimaTmp.getUsuarioDigitacion()
                    : null);
                
                tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoDiario() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoDiario()
                        : null);
                tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoHorario() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoHorario()
                        : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoMensual() != null)
                        ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoMensual()
                        : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmd((tecnologiaTratamientoAguaSediprimaTmp.getFmd() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmd() : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmdCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmdCalcu() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmdCalcu() : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmh((tecnologiaTratamientoAguaSediprimaTmp.getFmh() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmh() : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmhCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmhCalcu() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmhCalcu() : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmm((tecnologiaTratamientoAguaSediprimaTmp.getFmm() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmm() : null);
                    tecnologiaTratamientoAguaSediprimaDTO2.setFmmCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmmCalcu() != null)
                            ? tecnologiaTratamientoAguaSediprimaTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaSediprimaDTO.add(tecnologiaTratamientoAguaSediprimaDTO2);
            }

            return tecnologiaTratamientoAguaSediprimaDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaSediprima getTecnologiaTratamientoAguaSediprima(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaSediprima instance");

        TecnologiaTratamientoAguaSediprima entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediprimaDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaSediprima failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediprima");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediprima> findPageTecnologiaTratamientoAguaSediprima(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaSediprima> entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediprimaDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediprima Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaSediprima()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediprimaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediprima Count");
        } finally {
        }

        return entity;
    }
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTratamientoAguaSedimentadorByFiltros( String tipoTecno)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaSediprima> tecnologiaTratamientoAguaSediprimas = tecnologiaTratamientoAguaSediprimaDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

            List<TecnologiaTratamientoAguaSediprimaDTO> tecnologiaTratamientoAguaSediprimaDTO = new ArrayList<TecnologiaTratamientoAguaSediprimaDTO>();

            for (TecnologiaTratamientoAguaSediprima tecnologiaTratamientoAguaSediprimaTmp : tecnologiaTratamientoAguaSediprimas) {
            	TecnologiaTratamientoAguaSediprimaDTO tecnologiaTratamientoAguaSediprimaDTO2 = new TecnologiaTratamientoAguaSediprimaDTO();
            	
            	 tecnologiaTratamientoAguaSediprimaDTO2.setAlternativastaid((tecnologiaTratamientoAguaSediprimaTmp.getAlternativastaid() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getAlternativastaid()
                         : null);
            	 
            	 tecnologiaTratamientoAguaSediprimaDTO2.setDistancialinderosparaarea((tecnologiaTratamientoAguaSediprimaTmp.getDistancialinderosparaarea() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getDistancialinderosparaarea()
                         : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalculoareafinal((tecnologiaTratamientoAguaSediprimaTmp.getCalculoareafinal() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getCalculoareafinal()
                         : null);

                 tecnologiaTratamientoAguaSediprimaDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaSediprimaTmp.getTecnologiaTratamientoAguaId());
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediColiformesFecalesPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediColiformesFecalesPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediDbo5PercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediDbo5PercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediDbo5PercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediDqoPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediDqoPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediDqoPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediEColiPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediEColiPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediEColiPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediHuevosDeHelmintosPercapitaHuevoshabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediHuevosDeHelmintosPercapitaHuevoshabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediNitrogenoTotalPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediNitrogenoTotalPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediSstPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediSstPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediSstPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApccsediSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApccsediSulfatosPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApccsediSulfatosPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcDbo5PercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcDbo5PercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcDqoPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcDqoPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcEcoliPercapitaUfchabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcEcoliPercapitaUfchabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaSediprimaTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcSstPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcSstPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaSediprimaTmp.getApdcSulfatosPercapitaKghabdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getApdcSulfatosPercapitaKghabdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediAlturaUtil((tecnologiaTratamientoAguaSediprimaTmp.getCalsediAlturaUtil() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediAlturaUtil()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediAreaUnidad((tecnologiaTratamientoAguaSediprimaTmp.getCalsediAreaUnidad() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediAreaUnidad()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediCaudalPorUnidad((tecnologiaTratamientoAguaSediprimaTmp.getCalsediCaudalPorUnidad() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediCaudalPorUnidad()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemdbo5((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdbo5() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdbo5()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemdqo((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdqo() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemdqo()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionColiformesFecales((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionColiformesFecales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionColiformesFecales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionEcoli((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionEcoli() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionEcoli()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionHuevosDeHelmintos((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionHuevosDeHelmintos() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionHuevosDeHelmintos()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemocionNitrogenoTotal((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionNitrogenoTotal() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemocionNitrogenoTotal()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemsst((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsst() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsst()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediRemsulfatos((tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsulfatos() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediRemsulfatos()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediSeccion((tecnologiaTratamientoAguaSediprimaTmp.getCalsediSeccion() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediSeccion()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediTiempoDeRetencion((tecnologiaTratamientoAguaSediprimaTmp.getCalsediTiempoDeRetencion() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediTiempoDeRetencion()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCalsediVolumen((tecnologiaTratamientoAguaSediprimaTmp.getCalsediVolumen() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCalsediVolumen()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddDbo5AfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcddDbo5AfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddDqoAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcddDqoAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcddSstAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcddSstAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaSediprimaTmp.getCcddTaTemperaturaAmbienteoc() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcddTaTemperaturaAmbienteoc()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaSediprimaTmp.getCcddTitemperaturaAfluenteoc() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcddTitemperaturaAfluenteoc()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediDbo5AfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDbo5AfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDbo5AfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediDqoAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDqoAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediDqoAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediSstAfluenteKgdia((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediSstAfluenteKgdia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediSstAfluenteKgdia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediTaTemperaturaAmbienteOc((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTaTemperaturaAmbienteOc() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTaTemperaturaAmbienteOc()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCcdsediTiTemperaturaAfluenteOc((tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTiTemperaturaAfluenteOc() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCcdsediTiTemperaturaAfluenteOc()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaSediprimaTmp.getCdaColiformesFecalesUfc100ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaColiformesFecalesUfc100ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaDbomgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaDbomgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaDbomgl() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaDqomlg((tecnologiaTratamientoAguaSediprimaTmp.getCdaDqomlg() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaDqomlg() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdaEcoliUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaEcoliUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaSediprimaTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaHuevosDeHelmintosHuevoslitro()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaNitrogenoTotalmgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaNitrogenoTotalmgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaPh((tecnologiaTratamientoAguaSediprimaTmp.getCdaPh() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaPh() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaSstmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaSstmgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaSstmgl() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaSediprimaTmp.getCdaSulfatosmgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaSulfatosmgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdaTemperatura((tecnologiaTratamientoAguaSediprimaTmp.getCdaTemperatura() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdaTemperatura()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdasediColiformesFecalesUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediColiformesFecalesUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediDboMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediDboMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediDboMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediDqoMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediDqoMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediDqoMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediEColiUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getCdasediEColiUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediEColiUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaSediprimaTmp.getCdasediHuevosDeHelmintosHuevosLitro() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediHuevosDeHelmintosHuevosLitro()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediNitrogenoTotalMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediNitrogenoTotalMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediNitrogenoTotalMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediSstMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediSstMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediSstMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediSulfatosMgl((tecnologiaTratamientoAguaSediprimaTmp.getCdasediSulfatosMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediSulfatosMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCdasediTemperaturaGradosC((tecnologiaTratamientoAguaSediprimaTmp.getCdasediTemperaturaGradosC() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCdasediTemperaturaGradosC()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediCargaAplicadaParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaAplicadaParaCaudalMaximo() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaAplicadaParaCaudalMaximo()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediCargaSobreVertederosParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaSobreVertederosParaCaudalMaximo() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediCargaSobreVertederosParaCaudalMaximo()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo((tecnologiaTratamientoAguaSediprimaTmp.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCompania((tecnologiaTratamientoAguaSediprimaTmp.getCompania() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCompania() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCrisediAlturaM((tecnologiaTratamientoAguaSediprimaTmp.getCrisediAlturaM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediAlturaM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCrisediCargaSobreElVertederoM3mDia((tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSobreElVertederoM3mDia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSobreElVertederoM3mDia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCrisediCargaSuperficialAplicadaM3m2d((tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSuperficialAplicadaM3m2d() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediCargaSuperficialAplicadaM3m2d()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCrisediNumeroDeUnidades((tecnologiaTratamientoAguaSediprimaTmp.getCrisediNumeroDeUnidades() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediNumeroDeUnidades()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCrisediTiempoDeRetencionMinimoHoras((tecnologiaTratamientoAguaSediprimaTmp.getCrisediTiempoDeRetencionMinimoHoras() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getCrisediTiempoDeRetencionMinimoHoras()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdAniocenso((tecnologiaTratamientoAguaSediprimaTmp.getDdAniocenso() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdAniocenso()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaComercial((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaComercial() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaComercial()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaIndustrial() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaIndustrial()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInfiltracionHas() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInfiltracionHas()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInstitucionales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdAreaInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesComerciales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesDomesticas()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesIndustriales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeAguasResidualesInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeInfiltracionLs() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalDeInfiltracionLs()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalTotalDeAguasResiduales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCaudalTotalDeAguasResiduales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCenso2018((tecnologiaTratamientoAguaSediprimaTmp.getDdCenso2018() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCenso2018()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaSediprimaTmp.getDdCoberturaDeAlcantarillado() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdCoberturaDeAlcantarillado()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaSediprimaTmp.getDdDotacionNeta() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdDotacionNeta()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorDeRetorno() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorDeRetorno()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaSediprimaTmp.getDdInfiltracionLshas() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdInfiltracionLshas()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdMunicipio((tecnologiaTratamientoAguaSediprimaTmp.getDdMunicipio() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdMunicipio()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeHabitantesPorVivienda()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeUsuarios() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdNumeroDeUsuarios()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaSediprimaTmp.getDdPeriodoDeDisenio() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdPeriodoDeDisenio()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdPlanta((tecnologiaTratamientoAguaSediprimaTmp.getDdPlanta() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdPlanta() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionActual() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionActual()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionEsperada() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdPoblacionEsperada()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdQmedioLs((tecnologiaTratamientoAguaSediprimaTmp.getDdQmedioLs() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdQmedioLs() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaSediprimaTmp.getDdTasaGeometrica() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdTasaGeometrica()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeCadaReactor() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeCadaReactor()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeDiseniols() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalDeDiseniols()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMaximols() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMaximols()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMediols() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcCaudalMediols()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcDboMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcDboMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcDboMgl() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcDqoMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcDqoMgl() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaSediprimaTmp.getDdcNumeroDeUnidades() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcNumeroDeUnidades()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDdcSstMgl((tecnologiaTratamientoAguaSediprimaTmp.getDdcSstMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDdcSstMgl() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaDeExcavacionM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaDeExcavacionM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaDeExcavacionM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaTotalM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaTotalM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaTotalM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediAlturaUtil((tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaUtil() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediAlturaUtil()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediDiametroM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediDiametroM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediDiametroM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediEspesorDeMurosM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorDeMurosM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorDeMurosM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediEspesorLosaM((tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorLosaM() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediEspesorLosaM()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setDscsediL1M((tecnologiaTratamientoAguaSediprimaTmp.getDscsediL1M() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getDscsediL1M() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setEstado((tecnologiaTratamientoAguaSediprimaTmp.getEstado() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getEstado() : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setFechaCreacion(tecnologiaTratamientoAguaSediprimaTmp.getFechaCreacion());
                 tecnologiaTratamientoAguaSediprimaDTO2.setFechaModificacion(tecnologiaTratamientoAguaSediprimaTmp.getFechaModificacion());
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getRemosediColiformesFecalesUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediColiformesFecalesUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediDbo5EfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediDbo5EfluenteMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediDbo5EfluenteMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediDqoEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediDqoEfluenteMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediDqoEfluenteMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediEColiUfc100Ml((tecnologiaTratamientoAguaSediprimaTmp.getRemosediEColiUfc100Ml() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediEColiUfc100Ml()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediHuevosDeHelmintosHuevosl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediHuevosDeHelmintosHuevosl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediHuevosDeHelmintosHuevosl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediNitrogenoTotalMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediNitrogenoTotalMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediNitrogenoTotalMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediSstEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediSstEfluenteMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediSstEfluenteMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setRemosediSulfatosEfluenteMgl((tecnologiaTratamientoAguaSediprimaTmp.getRemosediSulfatosEfluenteMgl() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getRemosediSulfatosEfluenteMgl()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcv() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcv()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvAdministracion() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvAdministracion()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvImprevistos() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvImprevistos()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaEquipos() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaEquipos()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvUtilidad() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalCostoOcvUtilidad()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaSediprimaTmp.getSubtotalRecursos() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getSubtotalRecursos()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setTipoTecnologia((tecnologiaTratamientoAguaSediprimaTmp.getTipoTecnologia() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getTipoTecnologia()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerAnio() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerAnio()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerProyectado() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getTotalCostoOcvPrimerProyectado()
                     : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaSediprimaTmp.getUsuarioDigitacion() != null)
                     ? tecnologiaTratamientoAguaSediprimaTmp.getUsuarioDigitacion()
                     : null);
                 
                 tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoDiario() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoDiario()
                         : null);
                 tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoHorario() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoHorario()
                         : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoMensual() != null)
                         ? tecnologiaTratamientoAguaSediprimaTmp.getCaudalMaximoMensual()
                         : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmd((tecnologiaTratamientoAguaSediprimaTmp.getFmd() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmd() : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmdCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmdCalcu() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmdCalcu() : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmh((tecnologiaTratamientoAguaSediprimaTmp.getFmh() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmh() : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmhCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmhCalcu() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmhCalcu() : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmm((tecnologiaTratamientoAguaSediprimaTmp.getFmm() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmm() : null);
                     tecnologiaTratamientoAguaSediprimaDTO2.setFmmCalcu((tecnologiaTratamientoAguaSediprimaTmp.getFmmCalcu() != null)
                             ? tecnologiaTratamientoAguaSediprimaTmp.getFmmCalcu() : null);
                     tecnologiaTratamientoAguaSediprimaDTO.add(tecnologiaTratamientoAguaSediprimaDTO2);
            }

            return tecnologiaTratamientoAguaSediprimaDTO;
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
    public List<TecnologiaTratamientoAguaSediprima> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaSediprima> list = new ArrayList<TecnologiaTratamientoAguaSediprima>();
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
            list = tecnologiaTratamientoAguaSediprimaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    
    
    
}
