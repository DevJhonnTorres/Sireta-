package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TarifasProyectosDet;

import java.util.List;

public interface ITarifasProyectosDetLogic {
    List<TarifasProyectosDet> getRecursosCalculados() throws Exception;
    void saveRecursosCalculados(TarifasProyectosDet entity) throws Exception;
    void updateRecursosCalculados(TarifasProyectosDet entity) throws Exception;
    void deleteRecursosCalculados(TarifasProyectosDet entity) throws Exception;
    TarifasProyectosDet getRecursosCalculados(Long id) throws Exception;
    List<TarifasProyectosDet> findByCriteria(Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;
}
