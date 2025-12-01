package Lesson03.app.config;

import Lesson03.app.staff.administration.Director;
import Lesson03.app.staff.administration.ProductChief;
import Lesson03.app.staff.administration.SalesChief;
import Lesson03.app.staff.specialists.Secretary;
import Lesson03.app.staff.specialists.productions.MachineOperator;
import Lesson03.app.staff.specialists.productions.StoreKeeper;
import Lesson03.app.staff.specialists.salles.Merchandiser;
import Lesson03.app.staff.specialists.salles.SalesManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Director getDirector() { return new Director(); }

    @Bean
    public ProductChief getProductionChief() {
        return new ProductChief();
    }

    @Bean
    public SalesChief getSalesChief() {
        return new SalesChief();
    }

    @Bean
    public MachineOperator getMachineOperator() {
        return new MachineOperator();
    }

    @Bean
    public StoreKeeper getStoreKeeper() {
        return new StoreKeeper();
    }

    @Bean
    public Merchandiser getMerchandiser() {
        return new Merchandiser();
    }

    @Bean
    public SalesManager getSalesManager() {
        return new SalesManager();
    }

    @Bean
    public Secretary secretary() {
        return new Secretary();
    }
}
