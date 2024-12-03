package co.com.arcosoft.dataaccess.dao;

import co.com.arcosoft.dataaccess.api.HibernateDaoImpl;
import co.com.arcosoft.modelo.TarifasProyectosDet;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository("TarifasProyectosDetDAO")
public class TarifasProyectosDetDAO extends HibernateDaoImpl<TarifasProyectosDet, Long> implements ITarifasProyectosDetDAO {
        private static final Logger log = LoggerFactory.getLogger(TarifasProyectosDetDAO.class);
        @Resource
        private SessionFactory sessionFactory;

        public static ITarifasProyectosDetDAO getFromApplicationContext(
                ApplicationContext ctx) {
            return (ITarifasProyectosDetDAO) ctx.getBean(
                    "TecnologiaTratamientoAguaDAO");
        }
}
