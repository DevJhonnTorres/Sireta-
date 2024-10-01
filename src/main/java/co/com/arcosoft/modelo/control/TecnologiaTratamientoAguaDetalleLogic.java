package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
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
@Service("TecnologiaTratamientoAguaDetalleLogic")
public class TecnologiaTratamientoAguaDetalleLogic
    implements ITecnologiaTratamientoAguaDetalleLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaDetalleLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaDetalle entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;

    /**
    * Logic injected by Spring that manages RecursosTtagua entities
    *
    */
    @Autowired
    IRecursosTtaguaLogic logicRecursosTtagua1;

    /**
    * Logic injected by Spring that manages TecnologiaTratamientoAgua entities
    *
    */
    @Autowired
    ITecnologiaTratamientoAguaLogic logicTecnologiaTratamientoAgua2;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalle> getTecnologiaTratamientoAguaDetalle()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaDetalle instances");

        List<TecnologiaTratamientoAguaDetalle> list = new ArrayList<TecnologiaTratamientoAguaDetalle>();

        try {
            list = tecnologiaTratamientoAguaDetalleDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaDetalle failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaDetalle");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaDetalle instance");

        try {
            if (entity.getRecursosTtagua() == null) {
                throw new ZMessManager().new ForeignException("recursosTtagua");
            }

            if (entity.getTecnologiaTratamientoAgua() == null) {
                throw new ZMessManager().new ForeignException(
                    "tecnologiaTratamientoAgua");
            }

            if ((entity.getCantidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCantidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cantidad");
            }

            if ((entity.getDescUnidadMedida() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescUnidadMedida(), 60) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descUnidadMedida");
            }

            if ((entity.getObservacion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getObservacion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "observacion");
            }

            if ((entity.getValorTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotal");
            }

            if ((entity.getValorUnitario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorUnitario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorUnitario");
            }

            if (entity.getRecursosTtagua().getRecursosTtaguaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "recursosTtaguaId_RecursosTtagua");
            }

            if (entity.getTecnologiaTratamientoAgua()
                          .getTecnologiaTratamientoAguaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua");
            }

           

            tecnologiaTratamientoAguaDetalleDAO.save(entity);

            log.debug("save TecnologiaTratamientoAguaDetalle successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaDetalle failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaDetalle instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaDetalle");
        }

        if (entity.getTecnologiaTratamientoAguaDetalleId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaDetalleId");
        }

        try {
            tecnologiaTratamientoAguaDetalleDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaDetalle successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaDetalle failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaDetalle instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaDetalle");
            }

            if (entity.getRecursosTtagua() == null) {
                throw new ZMessManager().new ForeignException("recursosTtagua");
            }

            if (entity.getTecnologiaTratamientoAgua() == null) {
                throw new ZMessManager().new ForeignException(
                    "tecnologiaTratamientoAgua");
            }

            if ((entity.getCantidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCantidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cantidad");
            }

            if ((entity.getDescUnidadMedida() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescUnidadMedida(), 60) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descUnidadMedida");
            }

            if ((entity.getObservacion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getObservacion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "observacion");
            }

            if ((entity.getValorTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotal");
            }

            if ((entity.getValorUnitario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorUnitario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorUnitario");
            }

            if (entity.getRecursosTtagua().getRecursosTtaguaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "recursosTtaguaId_RecursosTtagua");
            }

            if (entity.getTecnologiaTratamientoAgua()
                          .getTecnologiaTratamientoAguaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua");
            }

            tecnologiaTratamientoAguaDetalleDAO.update(entity);

            log.debug("update TecnologiaTratamientoAguaDetalle successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaDetalle failed", e);
            throw e;
        } finally {
        }
    }

	@Transactional(readOnly = true)
	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalle() throws Exception {
		try {
			List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle = tecnologiaTratamientoAguaDetalleDAO
					.findAll();

			List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO = new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

			for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
				TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 = new TecnologiaTratamientoAguaDetalleDTO();

				tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(
						tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
				tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getCantidad()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2
						.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2
						.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getObservacion()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2
						.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getValorTotal()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2
						.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(
						(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId() != null)
								? tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId()
								: null);
				tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp
								.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
												.getTecnologiaTratamientoAguaId(): null);
				
				

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

				
				
				tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
			}

			return tecnologiaTratamientoAguaDetalleDTO;
		} catch (Exception e) {
			throw e;
		}
	}
    
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltro(Long tecnologiaTratamientoAguaId)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle =
                tecnologiaTratamientoAguaDetalleDAO.findByCriteria("tecnologiaTratamientoAgua.tecnologiaTratamientoAguaId ="+tecnologiaTratamientoAguaId);

            List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO =
                new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

            for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
                TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 =
                    new TecnologiaTratamientoAguaDetalleDTO();

                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
                tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getCantidad() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
                    : null);
                tecnologiaTratamientoAguaDetalleDTO2.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getObservacion() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorTotal() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
                    : null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                                                                                                                  .getTecnologiaTratamientoAguaId() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                         .getTecnologiaTratamientoAguaId()
                    : null);
                
                if( tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua()!=null) {
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getCodigo());
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getNombre());
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getClasificacion());
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId());
                	if(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getInfoAdicional()!=null) {
                		tecnologiaTratamientoAguaDetalleDTO2.setTipoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getInfoAdicional());
                    	if(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getInfoAdicional().equals("MANTENIMIENTO - OPERACION")) {
	                		tecnologiaTratamientoAguaDetalleDTO2.setColorTipoCosto("#E4F6F5");
	                	}
	                	if(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getInfoAdicional().equals("INVERSION")) {
	                		tecnologiaTratamientoAguaDetalleDTO2.setColorTipoCosto("#F8FECC");
	                	} 
                	}
                	   
                }else {
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setTipoRecurso(null);
                	
                }
                tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
            }

            return tecnologiaTratamientoAguaDetalleDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(Long tecnologiaTratamientoAguaId)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle =
                tecnologiaTratamientoAguaDetalleDAO.findByCriteria("tecnologiaTratamientoAguaUASBCircu.tecnologiaTratamientoAguaId ="+tecnologiaTratamientoAguaId);

            List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO =
                new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

            for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
                TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 =
                    new TecnologiaTratamientoAguaDetalleDTO();

                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
                tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getCantidad() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
                    : null);
                tecnologiaTratamientoAguaDetalleDTO2.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getObservacion() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorTotal() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
                    : null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                                                                                                                  .getTecnologiaTratamientoAguaId() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                         .getTecnologiaTratamientoAguaId()
                    : null);
                
                if( tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua()!=null) {
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getCodigo());
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getNombre());
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getClasificacion());
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId());
                	
                }else {
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(null);
                	
                	
                }
                tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
            }

            return tecnologiaTratamientoAguaDetalleDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(Long tecnologiaTratamientoAguaId)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle =
                tecnologiaTratamientoAguaDetalleDAO.findByCriteria("tecnologiaTratamientoAguaSedimentador.tecnologiaTratamientoAguaId ="+tecnologiaTratamientoAguaId);

            List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO =
                new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

            for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
                TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 =
                    new TecnologiaTratamientoAguaDetalleDTO();

                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
                tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getCantidad() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
                    : null);
                tecnologiaTratamientoAguaDetalleDTO2.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getObservacion() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorTotal() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
                    : null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                                                                                                                  .getTecnologiaTratamientoAguaId() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                         .getTecnologiaTratamientoAguaId()
                    : null);
                
                if( tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua()!=null) {
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getCodigo());
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getNombre());
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getClasificacion());
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId());
                	
                }else {
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(null);
                	
                	
                }
                tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
            }

            return tecnologiaTratamientoAguaDetalleDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(Long tecnologiaTratamientoAguaId)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle =
                tecnologiaTratamientoAguaDetalleDAO.findByCriteria("tecnologiaTratamientoAguaFacultativa.tecnologiaTratamientoAguaId ="+tecnologiaTratamientoAguaId);

            List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO =
                new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

            for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
                TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 =
                    new TecnologiaTratamientoAguaDetalleDTO();

                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
                tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getCantidad() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
                    : null);
                tecnologiaTratamientoAguaDetalleDTO2.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getObservacion() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorTotal() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
                    : null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                                                                                                                  .getTecnologiaTratamientoAguaId() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                         .getTecnologiaTratamientoAguaId()
                    : null);
                
                if( tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua()!=null) {
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getCodigo());
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getNombre());
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getClasificacion());
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId());
                	
                }else {
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(null);
                	
                	
                }
                tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
            }

            return tecnologiaTratamientoAguaDetalleDTO;
        } catch (Exception e) {
            throw e;
        }
    }
         
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroAnaerobios(Long tecnologiaTratamientoAguaId)
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalle =
                tecnologiaTratamientoAguaDetalleDAO.findByCriteria("tecnologiaTratamientoAguaAnaerobios.tecnologiaTratamientoAguaId ="+tecnologiaTratamientoAguaId);

            List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO =
                new ArrayList<TecnologiaTratamientoAguaDetalleDTO>();

            for (TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalleTmp : tecnologiaTratamientoAguaDetalle) {
                TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO2 =
                    new TecnologiaTratamientoAguaDetalleDTO();

                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAguaDetalleId());
                tecnologiaTratamientoAguaDetalleDTO2.setCantidad((tecnologiaTratamientoAguaDetalleTmp.getCantidad() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getCantidad() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setDescUnidadMedida((tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getDescUnidadMedida()
                    : null);
                tecnologiaTratamientoAguaDetalleDTO2.setObservacion((tecnologiaTratamientoAguaDetalleTmp.getObservacion() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getObservacion() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorTotal((tecnologiaTratamientoAguaDetalleTmp.getValorTotal() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorTotal() : null);
                tecnologiaTratamientoAguaDetalleDTO2.setValorUnitario((tecnologiaTratamientoAguaDetalleTmp.getValorUnitario() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getValorUnitario()
                    : null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaUASBCircu(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaFacultativa(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);

					tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaAnaerobios(
					    (tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() != null) ? 
					    tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua().getTecnologiaTratamientoAguaId() : 
					    null);
                
                tecnologiaTratamientoAguaDetalleDTO2.setTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua((tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                                                                                                                  .getTecnologiaTratamientoAguaId() != null)
                    ? tecnologiaTratamientoAguaDetalleTmp.getTecnologiaTratamientoAgua()
                                                         .getTecnologiaTratamientoAguaId()
                    : null);
                
                if( tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua()!=null) {
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getCodigo());
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getNombre());
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getClasificacion());
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(tecnologiaTratamientoAguaDetalleTmp.getRecursosTtagua().getRecursosTtaguaId());
                	
                }else {
                	tecnologiaTratamientoAguaDetalleDTO2.setNombreRecurso(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setClasificacion(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setRecursosTtaguaId_RecursosTtagua(null);
                	tecnologiaTratamientoAguaDetalleDTO2.setCodigoRecurso(null);
                	
                	
                }
                tecnologiaTratamientoAguaDetalleDTO.add(tecnologiaTratamientoAguaDetalleDTO2);
            }

            return tecnologiaTratamientoAguaDetalleDTO;
        } catch (Exception e) {
            throw e;
        }
    }
    
    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaDetalle getTecnologiaTratamientoAguaDetalle(
        Long tecnologiaTratamientoAguaDetalleId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaDetalle instance");

        TecnologiaTratamientoAguaDetalle entity = null;

        try {
            entity = tecnologiaTratamientoAguaDetalleDAO.findById(tecnologiaTratamientoAguaDetalleId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaDetalle failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaDetalle");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaDetalle> findPageTecnologiaTratamientoAguaDetalle(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaDetalle> entity = null;

        try {
            entity = tecnologiaTratamientoAguaDetalleDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaDetalle Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaDetalle()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaDetalleDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaDetalle Count");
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
    public List<TecnologiaTratamientoAguaDetalle> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaDetalle> list = new ArrayList<TecnologiaTratamientoAguaDetalle>();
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
            list = tecnologiaTratamientoAguaDetalleDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
