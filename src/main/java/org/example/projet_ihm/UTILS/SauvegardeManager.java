package org.example.projet_ihm.UTILS;

import com.google.gson.Gson;
import org.example.projet_ihm.MODEL.Partie;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SauvegardeManager {
    private static final Gson gson = GsonFactory.create();

    public static void sauvegarderPartie(Partie partie, String path) {
        try (FileWriter writer = new FileWriter(path)) {
            gson.toJson(partie, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Partie charger(String path) {
        try (FileReader reader = new FileReader(path)) {
            return gson.fromJson(reader, Partie.class);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
