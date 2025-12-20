package org.example.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.model.Pesanan;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PesananJson {
    private static final String FILENAME = "pesanan.json";

    public static List<Pesanan> load(){
        try(Reader reader = new FileReader(FILENAME)){
            Type type = new TypeToken<List<Pesanan>>(){}.getType();
            return new Gson().fromJson(reader, type);
        }
        catch (Exception e){
            return new ArrayList<>();
        }
    }

    public static void save(List<Pesanan> data){
        try(Writer writer = new FileWriter(FILENAME)){
            new GsonBuilder().setPrettyPrinting().create().toJson(data, writer);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
