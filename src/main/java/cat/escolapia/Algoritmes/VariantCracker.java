package cat.escolapia.Algoritmes;

import cat.escolapia.Statistics;
import cat.escolapia.pdfCracker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class VariantCracker {

    // Missió 4 - FINAL BOSS: diccionari + variants (majuscula inicial i dos digits finals)
    public static void executar(String rutaPdf, String rutaDiccionari) {
        System.out.println("==================================");
        System.out.println("        PDF HUNTERS - MISSIO 4");
        System.out.println("==================================");
        System.out.println("Document: " + rutaPdf);
        System.out.println("Estrategia: Diccionari + variants");
        System.out.println();

        List<String> paraules = llegirDiccionari(rutaDiccionari);

        if (paraules.isEmpty()) {
            System.out.println("El diccionari es buit o no s'ha pogut llegir.");
            return;
        }

        List<String> variants = generarVariants(paraules);

        System.out.println("Paraules al diccionari: " + paraules.size());
        System.out.println("Variants generades: " + variants.size());
        System.out.println("Iniciant cerca...");

        long inici = System.nanoTime();
        int intents = 0;
        String passwordTrobada = null;

        for (String intent : variants) {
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
            System.out.println("No s'ha trobat la contrasenya entre les variants generades.");
        }
        System.out.println("Variants generades: " + variants.size());
        System.out.println("Intents: " + intents);
        System.out.println("Temps: " + temps + " segons");

        Statistics.guardarMissio4(intents, temps, passwordTrobada);
    }

    // Llegeix el diccionari linia a linia, ignorant linies buides i espais sobrants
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

    // Genera variants: paraula en minuscules i amb la primera lletra en majuscula,
    // totes dues combinades amb dos digits finals (00 a 99)
    private static List<String> generarVariants(List<String> paraules) {
        List<String> variants = new ArrayList<>();

        for (String paraula : paraules) {
            String ambMajuscula = primeraMajuscula(paraula);

            for (int i = 0; i <= 99; i++) {
                String digits = String.format("%02d", i);
                variants.add(paraula + digits);
                variants.add(ambMajuscula + digits);
            }
        }

        return variants;
    }

    private static String primeraMajuscula(String paraula) {
        return Character.toUpperCase(paraula.charAt(0)) + paraula.substring(1);
    }
}
