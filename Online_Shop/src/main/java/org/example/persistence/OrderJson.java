package org.example.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.model.Order;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class OrderJson {

    private static final String FILE = "orders.json";

    public static List<Order> load() {
        try (Reader r = new FileReader(FILE)) {
            Type type = new TypeToken<List<Order>>(){}.getType();
            List<Order> data = new Gson().fromJson(r, type);
            return data != null ? data : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void add(Order order) {
        List<Order> orders = load();
        orders.add(order);
        save(orders);
    }

    private static void save(List<Order> orders) {
        try (Writer w = new FileWriter(FILE)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(orders, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // BUYER HISTORY
    public static List<Order> getByBuyer(String buyerNim) {
        List<Order> result = new ArrayList<>();
        for (Order o : load()) {
            if (o.getBuyerNim().equals(buyerNim)) {
                result.add(o);
            }
        }
        return result;
    }

    // SELLER HISTORY
    public static List<Order> getByStore(String store) {
        List<Order> result = new ArrayList<>();
        for (Order o : load()) {
            if (o.getStore().equals(store)) {
                result.add(o);
            }
        }
        return result;
    }

    public static void deleteById(String orderId) {
        List<Order> orders = load();
        orders.removeIf(o -> o.getId().equals(orderId));
        save(orders);
    }
}
