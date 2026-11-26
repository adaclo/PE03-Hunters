package cat.escolapia.Algoritmes;

import cat.escolapia.Statistics;
import cat.escolapia.pdfCracker;

public class AlphaCracker {

    // Missio 2 - ALPHANUMERIC HUNTER: patro C?NNNN
    // C = primera lletra coneguda ('c'); ? = lletra de {a,e,i,o,u,t,r}; N = digit 0-9
    public static void executar(String rutaPdf) {
        char primera = 'c';
        char[] lletres = {'a', 'e', 'i', 'o', 'u', 't', 'r'};

        System.out.println("==================================");
        System.out.println("        PDF HUNTERS - MISSIO 2");
        System.out.println("==================================");
        System.out.println("Document: " + rutaPdf);
        System.out.println("Estrategia: Forca bruta restringida (C?NNNN)");
        System.out.println();

        long combinacions = (long) lletres.length * 10000;
        System.out.println("Combinacions possibles: " + combinacions);
        System.out.println("Iniciant cerca...");

        long inici = System.nanoTime();
        int intents = 0;
        String passwordTrobada = null;

        bucle:
        for (char segona : lletres) {
            for (int n = 0; n <= 9999; n++) {
                String intent = "" + primera + segona + String.format("%04d", n);
                intents++;
                System.out.println("Comprovant: " + intent);
                if (pdfCracker.comprovarPassword(rutaPdf, intent)) {
                    passwordTrobada = intent;
                    break bucle;
                }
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

        Statistics.guardarMissio2(intents, temps, passwordTrobada);
    }
}
