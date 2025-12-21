package org.example.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.model.CartItem;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CartJson {

    private static final String FILE = "cart.json";
    private static final Gson GSON =
            new GsonBuilder().setPrettyPrinting().create();

    // =====================================================
    // LOAD
    // =====================================================
    public static List<CartItem> load() {
        try (Reader r = new FileReader(FILE)) {
            Type type = new TypeToken<List<CartItem>>() {}.getType();
            List<CartItem> data = new Gson().fromJson(r, type);
            return data != null ? data : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // =====================================================
    // SAVE
    // =====================================================
    private static void save(List<CartItem> data) {
        try (Writer w = new FileWriter(FILE)) {
            GSON.toJson(data, w);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ADD TO CART (OR INCREASE QUANTITY)
    // =====================================================
    public static void addToCart(CartItem item) {
        List<CartItem> cart = load();

        for (CartItem c : cart) {
            if (c.getUserNim().equals(item.getUserNim())
                    && c.getProductName().equals(item.getProductName())
                    && c.getStore().equals(item.getStore())) {

                c.increaseQty();
                save(cart);
                return;
            }
        }

        cart.add(item);
        save(cart);
    }

    // =====================================================
    // UPDATE QUANTITY
    // =====================================================
    public static void updateQuantity(
            String userNim,
            String productName,
            int quantity
    ) {
        List<CartItem> cart = load();

        for (CartItem c : cart) {
            if (c.getUserNim().equals(userNim)
                    && c.getProductName().equals(productName)) {

                c.setQuantity(quantity);
                break;
            }
        }
        save(cart);
    }

    // =====================================================
    // REMOVE ITEM
    // =====================================================
    public static void removeItem(
            String userNim,
            String productName
    ) {
        List<CartItem> cart = load();
        cart.removeIf(c ->
                c.getUserNim().equals(userNim)
                        && c.getProductName().equals(productName)
        );
        save(cart);
    }

    // =====================================================
    // GET CART BY USER
    // =====================================================
    public static List<CartItem> getUserCart(String userNim) {
        List<CartItem> result = new ArrayList<>();
        for (CartItem c : load()) {
            if (c.getUserNim().equals(userNim)) {
                result.add(c);
            }
        }
        return result;
    }

    // =====================================================
    // CLEAR USER CART
    // =====================================================
    public static void clearUserCart(String userNim) {
        List<CartItem> cart = load();
        cart.removeIf(c -> c.getUserNim().equals(userNim));
        save(cart);
    }
}
