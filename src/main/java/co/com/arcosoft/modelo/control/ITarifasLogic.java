package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.Tarifas;

import java.util.List;

public interface ITarifasLogic {
    public List<Tarifas> getTarifas(Long alternativaId) throws Exception;

    public void saveTarifas(Tarifas entity) throws Exception;

    public void updateTarifas(Tarifas entity) throws Exception;

    public void deleteTarifas(Tarifas entity) throws Exception;

    public Tarifas getTarifasById(Long id) throws Exception;
}
