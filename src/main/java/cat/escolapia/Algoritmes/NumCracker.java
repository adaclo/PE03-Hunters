package cat.escolapia.Algoritmes;

import cat.escolapia.Statistics;
import cat.escolapia.pdfCracker;

public class NumCracker {

    // Missió 1 - PIN BREAKER: prova totes les combinacions de 4 digits (0000-9999)
    public static void executar(String rutaPdf) {
        System.out.println("==================================");
        System.out.println("        PDF HUNTERS - MISSIO 1");
        System.out.println("==================================");
        System.out.println("Document: " + rutaPdf);
        System.out.println("Estrategia: Forca bruta");
        System.out.println("Longitud: 4 digits");
        System.out.println();
        System.out.println("Iniciant cerca...");

        long inici = System.nanoTime();
        int intents = 0;
        String passwordTrobada = null;

        for (int i = 0; i <= 9999; i++) {
            // Passem el numero a String de 4 xifres per no perdre els zeros inicials
            String intent = String.format("%04d", i);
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
            System.out.println("No s'ha trobat la contrasenya.");
        }
        System.out.println("Intents: " + intents);
        System.out.println("Temps: " + temps + " segons");

        Statistics.guardarMissio1(intents, temps, passwordTrobada);
    }
}
