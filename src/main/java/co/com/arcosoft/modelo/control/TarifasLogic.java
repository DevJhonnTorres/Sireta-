package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.ITarifasDAO;
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.Tarifas;
import co.com.arcosoft.modelo.TarifasProyectosDet;
import co.com.arcosoft.utilities.Utilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Scope("singleton")
@Service("TarifasLogic")
public class TarifasLogic implements ITarifasLogic {
    private static final Logger log = LoggerFactory.getLogger(TarifasLogic.class);

    @Autowired
    private ITarifasDAO recursosCalculadosDAO;

    @Transactional(readOnly = true)
    public List<Tarifas> getTarifas() throws Exception {
        List<Tarifas> list;

        try {
            list = recursosCalculadosDAO.findAll();
        } catch (Exception e) {
            throw new ZMessManager().new GettingException(ZMessManager.ALL + "RecursosCalculados");
        }

        return list;
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void saveTarifas(Tarifas entity) throws Exception {
        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            if (entity.getNombreRecurso() == null || entity.getNombreRecurso().isEmpty()) {
                throw new ZMessManager().new EmptyFieldException("NombreRecurso");
            }

            recursosCalculadosDAO.save(entity);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            throw e;
        }
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void updateTarifas(Tarifas entity) throws Exception {
        log.debug("Updating RecursosCalculados instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            recursosCalculadosDAO.update(entity);
            log.debug("Update RecursosCalculados successful");
        } catch (Exception e) {
            log.error("Update RecursosCalculados failed", e);
            throw e;
        }
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void deleteTarifas(Tarifas entity) throws Exception {
        log.debug("Deleting RecursosCalculados instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            recursosCalculadosDAO.delete(entity);
            log.debug("Delete RecursosCalculados successful");
        } catch (Exception e) {
            log.error("Delete RecursosCalculados failed", e);
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public Tarifas getTarifas(Long id) throws Exception {
        log.debug("Getting RecursosCalculados instance");

        Tarifas entity;

        try {
            entity = recursosCalculadosDAO.findById(id);
        } catch (Exception e) {
            log.error("Get RecursosCalculados failed", e);
            throw new ZMessManager().new FindingException("RecursosCalculados");
        }

        return entity;
    }


}
