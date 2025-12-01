package Lesson03.app.code;

import Lesson02.app.staff.administration.Director;
import Lesson02.app.staff.administration.ProductChief;
import Lesson02.app.staff.administration.SalesChief;
import Lesson02.app.staff.specialists.Secretary;
import Lesson02.app.staff.specialists.productions.MachineOperator;
import Lesson02.app.staff.specialists.productions.StoreKeeper;
import Lesson02.app.staff.specialists.salles.Merchandiser;
import Lesson02.app.staff.specialists.salles.SalesManager;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class ApplicationWithSpring {

    public static void main(String[] args) {

        // Запуск приложения со Spring

        // Получаем объект контекста
        AbstractApplicationContext context =
                new AnnotationConfigApplicationContext("lesson03.app.config");

        // Из контекста получаем Bean директора
        Director director = context.getBean(Director.class);

        director.manageCompany();

    }
}
