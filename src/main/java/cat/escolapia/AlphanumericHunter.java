package cat.escolapia;

/**
 * MISSIÓ 2 – ALPHANUMERIC HUNTER
 * Document: documents/02_projecte_secret.pdf
 *
 * Patró restringit C?NNNN:
 *   C = primera lletra coneguda (equip Grup_08: 'c')
 *   ? = una lletra d'un conjunt reduït de set lletres: a, e, i, o, u, t, r
 *   N = dígit 0..9  (quatre posicions)
 *
 * Inclou un generador genèric (repte addicional) per a patrons LLNNNN, NLLNNN, LNNNNL...
 * Reutilitza cat.escolapia.pdfCracker.comprovarPassword().
 */
public class AlphanumericHunter {

    // ---- Configuració de l'equip Grup_08 ----
    static final String DOCUMENT = "documents/02_projecte_secret.pdf";
    static final char   PRIMERA  = 'c';
    static final char[] LLETRES  = {'a', 'e', 'i', 'o', 'u', 't', 'r'};

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     PDF HUNTERS - MISSIÓ 2");
        System.out.println("      ALPHANUMERIC HUNTER");
        System.out.println("==================================");
        System.out.println("Document: " + DOCUMENT);
        System.out.println("Patró: C?NNNN  (C='" + PRIMERA + "', ? ∈ {a,e,i,o,u,t,r})");

        long combinacions = (long) LLETRES.length * 10_000;
        System.out.println("Combinacions possibles: " + combinacions);
        System.out.println("\nIniciant cerca...");

        long t0 = System.nanoTime();
        long intents = 0;
        String trobada = null;

        bucle:
        for (char segona : LLETRES) {
            for (int n = 0; n < 10_000; n++) {
                String pwd = "" + PRIMERA + segona + String.format("%04d", n);
                intents++;
                if (pdfCracker.comprovarPassword(DOCUMENT, pwd)) {
                    trobada = pwd;
                    break bucle;
                }
            }
        }

        double temps = (System.nanoTime() - t0) / 1_000_000_000.0;

        System.out.println("----------------------------------");
        if (trobada != null) {
            System.out.println("PASSWORD FOUND!");
            System.out.println("----------------------------------");
            System.out.println("Contrasenya: " + trobada);
            System.out.println("Intents: " + intents);
            System.out.println("Combinacions possibles: " + combinacions);
            System.out.printf("Temps: %.3f segons%n", temps);
            System.out.printf("Velocitat: %.0f intents/segon%n", temps > 0 ? intents / temps : 0);
            System.out.println("Document recuperat correctament!");
        } else {
            System.out.println("PASSWORD NOT FOUND");
            System.out.println("Intents realitzats: " + intents);
            System.out.printf("Temps: %.3f segons%n", temps);
        }
    }

    /**
     * REPTE ADDICIONAL: generador genèric per a patrons amb L (lletra a-z) i N (dígit 0-9).
     * Qualsevol altre caràcter del patró es considera fix. Exemples: "LLNNNN", "NLLNNN".
     * @return la contrasenya trobada o null.
     */
    public static String cercaPatroGeneric(String rutaPdf, String patro) {
        char[][] alfabets = new char[patro.length()][];
        for (int i = 0; i < patro.length(); i++) {
            char c = patro.charAt(i);
            if (c == 'L')      alfabets[i] = "abcdefghijklmnopqrstuvwxyz".toCharArray();
            else if (c == 'N') alfabets[i] = "0123456789".toCharArray();
            else               alfabets[i] = new char[]{c};
        }
        long total = 1;
        for (char[] a : alfabets) total *= a.length;

        int[] idx = new int[patro.length()];
        char[] buffer = new char[patro.length()];
        for (long k = 0; k < total; k++) {
            for (int i = 0; i < idx.length; i++) buffer[i] = alfabets[i][idx[i]];
            String pwd = new String(buffer);
            if (pdfCracker.comprovarPassword(rutaPdf, pwd)) return pwd;
            for (int i = idx.length - 1; i >= 0; i--) {
                if (++idx[i] < alfabets[i].length) break;
                idx[i] = 0;
            }
        }
        return null;
    }
}
