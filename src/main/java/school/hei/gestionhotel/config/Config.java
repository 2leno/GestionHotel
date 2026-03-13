package school.hei.gestionhotel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import school.hei.gestionhotel.dao.ReservationDAO;
import school.hei.gestionhotel.dao.impl.ReservationDAOImpl;

@Configuration
public class Config {

    @Bean
    public ReservationDAO bookingDAO() {
        return new ReservationDAOImpl();
    }
}
