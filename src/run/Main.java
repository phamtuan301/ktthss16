package run;

import business.ProductRepository;
import model.ElectronicProduct;
import model.FoodProduct;
import model.Product;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductRepository repository = new ProductRepository();
        repository.add(new ElectronicProduct("E01", "Laptop", 15000000, 24));
        repository.add(new ElectronicProduct("E02", "Headphone", 2000000, 6));
        repository.add(new FoodProduct("F01", "Milk", 30000, 10));
        repository.add(new FoodProduct("F02", "Chocolate", 50000, 20));

        for (Product p : repository.findAll()) {
            if (p != null) {
                p.displayInfo();
                System.out.println("Final Price: " + p.calculateFinalPrice());
            }
        }


        Product found = repository.findById("E01");
        if (found != null) {
            found.displayInfo();
        } else {
            System.out.println("Khong tim thay san pham");
        }


        List<Product> sortedList = new ArrayList<>(repository.findAll());
        Collections.sort(sortedList, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        });

        for (Product p : sortedList) {
            p.displayInfo();
            System.out.println("Final Price: " + p.calculateFinalPrice());
        }


        Map<String, Integer> statistics = new HashMap<>();
        for (Product p : repository.findAll()) {
            if (p instanceof ElectronicProduct) {
                statistics.put("Electronic",
                        statistics.getOrDefault("Electronic", 0) + 1);
            } else if (p instanceof FoodProduct) {
                statistics.put("Food",
                        statistics.getOrDefault("Food", 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}