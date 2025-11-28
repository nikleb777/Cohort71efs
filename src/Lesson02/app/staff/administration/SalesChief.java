package Lesson02.app.staff.administration;


import Lesson02.app.staff.specialists.salles.Merchandiser;
import Lesson02.app.staff.specialists.salles.SalesManager;

public class SalesChief {
    private Merchandiser merchandiser;
    private SalesManager salesManager;

    public void giveOrders() {
        merchandiser.work();
        salesManager.work();
    }

    public Merchandiser getMerchandiser() {
        return merchandiser;
    }

    public void setMerchandiser(Merchandiser merchandiser) {
        this.merchandiser = merchandiser;
    }

    public SalesManager getSalesManager() {
        return salesManager;
    }

    public void setSalesManager(SalesManager salesManager) {
        this.salesManager = salesManager;
    }
}
