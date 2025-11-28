package Lesson02.app.code;

import Lesson02.app.staff.administration.Director;
import Lesson02.app.staff.administration.ProductChief;
import Lesson02.app.staff.administration.SalesChief;
import Lesson02.app.staff.specialists.Secretary;
import Lesson02.app.staff.specialists.productions.MachineOperator;
import Lesson02.app.staff.specialists.productions.StoreKeeper;
import Lesson02.app.staff.specialists.salles.Merchandiser;
import Lesson02.app.staff.specialists.salles.SalesManager;

public class Application {

    public static void main(String[] args) {

        // Production Department
        MachineOperator machineOperator = new MachineOperator();
        StoreKeeper storeKeeper = new StoreKeeper();

        // Sales Department
        Merchandiser merchandiser = new Merchandiser();
        SalesManager salesManager = new SalesManager();

        Secretary secretary = new Secretary();

        ProductChief productChief = new ProductChief();
        productChief.setMachineOperator(machineOperator);
        productChief.setStoreKeeper(storeKeeper);

        SalesChief salesChief = new SalesChief();
        salesChief.setMerchandiser(merchandiser);
        salesChief.setSalesManager(salesManager);

        Director director = new Director();
        director.setSecretary(secretary);
        director.setProductChief(productChief);
        director.setSalesChief(salesChief);

        director.manageCompany();

    }
}
