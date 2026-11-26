package cat.escolapia.Algoritmes;

import cat.escolapia.Statistics;
import cat.escolapia.pdfCracker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DiccionariCracker {

    // Missio 3 - DICTIONARY ATTACK: prova les paraules del diccionari una a una
    public static void executar(String rutaPdf, String rutaDiccionari) {
        System.out.println("==================================");
        System.out.println("        PDF HUNTERS - MISSIO 3");
        System.out.println("==================================");
        System.out.println("Document: " + rutaPdf);
        System.out.println("Estrategia: Atac de diccionari");
        System.out.println();

        List<String> paraules = llegirDiccionari(rutaDiccionari);

        if (paraules.isEmpty()) {
            System.out.println("El diccionari es buit o no s'ha pogut llegir.");
            return;
        }

        System.out.println("Paraules al diccionari: " + paraules.size());
        System.out.println("Iniciant cerca...");

        long inici = System.nanoTime();
        int intents = 0;
        String passwordTrobada = null;

        for (String intent : paraules) {
            intents++;
            System.out.println("Comprovant: " + intent);
            if (pdfCracker.comprovarPassword(rutaPdf, intent)) {
                passwordTrobada = intent;
                break;
            }
        }

        long fi = System.nanoTime();
        double temps = (fi - inici) / 1_000_000_000.0;

        System.out.println("----------------------------------");
        if (passwordTrobada != null) {
            System.out.println("PASSWORD FOUND!");
            System.out.println("----------------------------------");
            System.out.println("Contrasenya: " + passwordTrobada);
            System.out.println("Document recuperat correctament!");
        } else {
            System.out.println("No s'ha trobat la contrasenya al diccionari.");
        }
        System.out.println("Intents: " + intents);
        System.out.println("Temps: " + temps + " segons");

        Statistics.guardarMissio3(intents, temps, passwordTrobada);
    }

    // Llegeix el diccionari ignorant linies buides i espais sobrants (trim)
    private static List<String> llegirDiccionari(String ruta) {
        List<String> paraules = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
            String linia;
            while ((linia = lector.readLine()) != null) {
                linia = linia.trim();
                if (!linia.isEmpty()) {
                    paraules.add(linia);
                }
            }
        } catch (IOException e) {
            System.out.println("Error llegint el diccionari: " + e.getMessage());
        }
        return paraules;
    }
}
