package co.com.arcosoft.dataaccess.dao;

import co.com.arcosoft.dataaccess.api.HibernateDaoImpl;
import co.com.arcosoft.modelo.TarifasProyectosDet;
import org.springframework.stereotype.Repository;

@Repository("RecursosCalculadosDAO")
public class RecursosCalculadosDAO extends HibernateDaoImpl<TarifasProyectosDet, Long> implements IRecursosCalculadosDAO {

}
