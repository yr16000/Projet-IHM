package org.example.projet_ihm.UTILS;

import org.example.projet_ihm.MODEL.Partie;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SauvegardeManager {

    public static void sauvegarderPartie(Partie partie, String nomFichier) {
        System.out.println("💾 sauvegarderPartie appelée");

        try {
            File savesFolder = new File("saves");
            if (savesFolder.mkdirs()) {
                System.out.println("📁 Dossier 'saves' créé");
            } else if (savesFolder.exists()) {
                System.out.println("📁 Dossier 'saves' déjà existant");
            } else {
                System.out.println("❌ Dossier 'saves' NON créé");
            }

            File fichier = new File("saves/" + nomFichier + ".txt");
            FileWriter writer = new FileWriter(fichier);
            writer.write("TEST");
            writer.close();

            System.out.println("✅ Fichier sauvegardé dans : " + fichier.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("❌ Erreur lors de la sauvegarde");
            e.printStackTrace();
        }
    }

}
