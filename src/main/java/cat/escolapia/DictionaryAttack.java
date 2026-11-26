package cat.escolapia;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * MISSIO 3 - DICTIONARY ATTACK
 * Document: documents/03_contrasenya_director.pdf
 *
 * Prova, una a una, les paraules d'un fitxer de diccionari fins a trobar la correcta.
 * REPTE ADDICIONAL: ignora linies buides i elimina espais sobrants (trim).
 * Gestiona errors: fitxer inexistent, il.legible o diccionari buit.
 * Reutilitza cat.escolapia.pdfCracker.comprovarPassword().
 */
public class DictionaryAttack {

    static final String DOCUMENT   = "documents/03_contrasenya_director.pdf";
    static final String DICCIONARI = "documents/diccionari.txt";

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     PDF HUNTERS - MISSIO 3");
        System.out.println("      DICTIONARY ATTACK");
        System.out.println("==================================");
        System.out.println("Document: " + DOCUMENT);
        System.out.println("Diccionari: " + DICCIONARI);

        List<String> paraules;
        try {
            paraules = llegirDiccionari(DICCIONARI);
        } catch (IOException e) {
            System.err.println("ERROR: no es pot llegir el diccionari: " + e.getMessage());
            return;
        } catch (IllegalStateException e) {
            System.err.println("ERROR: " + e.getMessage());
            return;
        }

        System.out.println("Paraules disponibles: " + paraules.size());
        System.out.println("\nIniciant cerca...");

        long t0 = System.nanoTime();
        long intents = 0;
        String trobada = null;

        for (String paraula : paraules) {
            intents++;
            System.out.println("Comprovant: " + paraula);
            if (pdfCracker.comprovarPassword(DOCUMENT, paraula)) {
                trobada = paraula;
                break;
            }
        }

        double temps = (System.nanoTime() - t0) / 1_000_000_000.0;

        System.out.println("----------------------------------");
        if (trobada != null) {
            System.out.println("PASSWORD FOUND!");
            System.out.println("----------------------------------");
            System.out.println("Contrasenya: " + trobada);
            System.out.println("Intents: " + intents + " / " + paraules.size());
            System.out.printf("Temps: %.3f segons%n", temps);
            System.out.printf("Velocitat: %.0f intents/segon%n", temps > 0 ? intents / temps : 0);
            System.out.println("Document recuperat correctament!");
        } else {
            System.out.println("PASSWORD NOT FOUND (no era al diccionari)");
            System.out.println("Intents realitzats: " + intents);
            System.out.printf("Temps: %.3f segons%n", temps);
        }
    }

    /**
     * Llegeix el diccionari ignorant linies buides i espais sobrants (trim).
     * @throws IOException si el fitxer no existeix o no es pot llegir.
     * @throws IllegalStateException si el diccionari es buit.
     */
    public static List<String> llegirDiccionari(String ruta) throws IOException {
        List<String> paraules = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), StandardCharsets.UTF_8))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                String paraula = linia.trim();
                if (!paraula.isEmpty()) {
                    paraules.add(paraula);
                }
            }
        }
        if (paraules.isEmpty()) {
            throw new IllegalStateException("El diccionari '" + ruta + "' es buit.");
        }
        return paraules;
    }
}
