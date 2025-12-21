package org.example.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.model.Product;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ProductJson {

    private static final String FILE = "products.json";

    public static List<Product> load() {
        try (Reader r = new FileReader(FILE)) {
            Type type = new TypeToken<List<Product>>(){}.getType();
            List<Product> data = new Gson().fromJson(r, type);
            return data != null ? data : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void updateStoreName(String oldName, String newName) {
        List<Product> products = load();

        for (Product p : products) {
            if (p.getStore().equals(oldName)) {
                p.setStore(newName);
            }
        }
        save(products);
    }

    public static void reduceStock(String productName, String store, int qty) {
        List<Product> products = load();
        for (Product p : products) {
            if (p.getName().equals(productName)
                    && p.getStore().equals(store)) {
                p.setStock(p.getStock() - qty);
                break;
            }
        }
        save(products);
    }

    public static void save(List<Product> data) {
        try (Writer w = new FileWriter(FILE)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(data, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void add(Product p) {
        List<Product> products = load();
        products.add(p);
        save(products);
    }

    public static void update(Product updated) {
        List<Product> products = load();
        for (Product p : products) {
            if (p.getName().equals(updated.getName())
                    && p.getStore().equals(updated.getStore())) {
                p.setDescription(updated.getDescription());
                p.setPrice(updated.getPrice());
                p.setStock(updated.getStock());
                break;
            }
        }
        save(products);
    }

    public static void delete(String productName, String store) {
        List<Product> products = load();
        products.removeIf(p ->
                p.getName().equals(productName)
                        && p.getStore().equals(store)
        );
        save(products);
    }

    public static List<Product> getByStore(String store) {
        List<Product> result = new ArrayList<>();
        for (Product p : load()) {
            if (p.getStore().equals(store)) {
                result.add(p);
            }
        }
        return result;
    }

    public static void restoreStock(String productName, String store, int qty) {
        List<Product> products = load();

        for (Product p : products) {
            if (p.getName().equals(productName)
                    && p.getStore().equals(store)) {
                p.setStock(p.getStock() + qty);
                break;
            }
        }
        save(products);
    }

    public static int getStock(String productName, String store) {
        return load().stream()
                .filter(p -> p.getName().equals(productName) && p.getStore().equals(store))
                .map(Product::getStock)
                .findFirst()
                .orElse(0);
    }

}
