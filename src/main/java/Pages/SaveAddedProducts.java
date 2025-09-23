package Pages;

import java.util.HashMap;
import java.util.Map;

public class SaveAddedProducts {
    static Map<String, Integer> expectedProducts = new HashMap<>();
    static Map<String, Integer> actualProducts = new HashMap<>();
    static int totalExpectedPrice = 0;
    public static void addExpectedProduct(String name, int price) {
        expectedProducts.put(name, price);
    }

    public static Map<String, Integer> getExpectedProducts() {
        return expectedProducts;
    }
    public static void addActualProduct(String name, int price) {
        actualProducts.put(name, price);
    }
    public static Map<String, Integer> getActualProducts() {
        return actualProducts;
    }

    public static void clear() {
        expectedProducts.clear();
    }

}