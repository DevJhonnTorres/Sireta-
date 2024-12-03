package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TarifasProyectosDet;

import java.util.List;

public interface ITarifasProyectosDetLogic {
    public List<TarifasProyectosDet> getRecursosCalculados() throws Exception;
    public void saveRecursosCalculados(TarifasProyectosDet entity) throws Exception;
    public void updateRecursosCalculados(TarifasProyectosDet entity) throws Exception;
    public void deleteRecursosCalculados(TarifasProyectosDet entity) throws Exception;

    public TarifasProyectosDet getRecursosCalculados(Long id) throws Exception;
    public List<TarifasProyectosDet> findByCriteria(Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;
}
