package org.example.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.model.User;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UserJson {
    private static final String FILENAME = "users.json";

    public static List<User> load() {
        try (Reader reader = new FileReader(FILENAME)) {
            Type type = new TypeToken<List<User>>(){}.getType();
            List<User> data = new Gson().fromJson(reader, type);
            return data != null ? data : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void save(List<User> data) {
        try (Writer writer = new FileWriter(FILENAME)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(data, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void add(User user) {
        List<User> data = load();
        data.add(user);
        save(data);
    }
}

