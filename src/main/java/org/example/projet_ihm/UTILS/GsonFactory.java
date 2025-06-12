package org.example.projet_ihm.UTILS;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.example.projet_ihm.UTILS.RuntimeTypeAdapterFactory;

import org.example.projet_ihm.MODEL.*;

public class GsonFactory {
    public static Gson create() {
        RuntimeTypeAdapterFactory<ENTITE> entiteAdapter =
                RuntimeTypeAdapterFactory.of(ENTITE.class, "type")
                        .registerSubtype(Banane.class, "Banane")
                        .registerSubtype(Humain.class, "Humain")
                        .registerSubtype(Gorille.class, "Gorille")
                        .registerSubtype(Piege.class, "Piege");

        return new GsonBuilder()
                .registerTypeAdapterFactory(entiteAdapter)
                .setPrettyPrinting()
                .create();
    }
}
