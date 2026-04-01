package Classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataBase {
    private List<Beverage> beverages;

    public DataBase() {
        beverages = new ArrayList<>();
    }

    public void addBeverage(Beverage beverage) {
        beverages.add(beverage);
    }
    public void delBeverage(Beverage beverage) {
        beverages.remove(beverage);
    }
    public List<Beverage> getBeverages() {
        return Collections.unmodifiableList(beverages);
    }
}
