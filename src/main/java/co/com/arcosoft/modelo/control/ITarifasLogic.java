package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.Tarifas;

import java.util.List;

public interface ITarifasLogic {
    List<Tarifas> getTarifas() throws Exception;
    void saveTarifas(Tarifas entity) throws Exception;
    void updateTarifas(Tarifas entity) throws Exception;
    void deleteTarifas(Tarifas entity) throws Exception;
    Tarifas getTarifas(Long id) throws Exception;
    List<Tarifas> findByCriteria(Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;
}
