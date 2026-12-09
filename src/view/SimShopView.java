package view;
import model.SimSale;
import java.util.List;

public interface SimShopView {
<<<<<<< HEAD
    String[] formValues(); // TODO В Record
=======
    String[] formValues();
>>>>>>> origin/main
    String formTariff();
    String filterTariff();
    String filterName();
    String statPeriod();
<<<<<<< HEAD
    String statTariff();// TODO: Enum
=======
    String statTariff();
>>>>>>> origin/main
    void showTable(List<SimSale> list);
    void showStatus(int shown, int total, int revenue, String average);
    void showPeriodCount(int n);
    void showTariffRevenue(int sum);
    void showTop3(List<String> lines);
    void showUnique(int n);
    void showError(String message);
    void clearError();
    void added(int id);
}
