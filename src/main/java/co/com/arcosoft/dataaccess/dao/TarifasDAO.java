package co.com.arcosoft.dataaccess.dao;

import co.com.arcosoft.dataaccess.api.HibernateDaoImpl;
import co.com.arcosoft.modelo.Tarifas;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository("TarifasDAO")
public class TarifasDAO extends HibernateDaoImpl<Tarifas, Long> implements ITarifasDAO {
    private static final Logger log = LoggerFactory.getLogger(TarifasDAO.class);
    @Resource
    private SessionFactory sessionFactory;

    public static ITarifasDAO getFromApplicationContext(
            ApplicationContext ctx) {
        return (ITarifasDAO) ctx.getBean(
                "TecnologiaTratamientoAguaDAO");
    }
}
