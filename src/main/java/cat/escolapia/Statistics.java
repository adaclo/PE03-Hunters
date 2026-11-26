package cat.escolapia;

public class Statistics {

    private static String missio1 = "No executada";
    private static String missio2 = "No executada";
    private static String missio3 = "No executada";
    private static String missio4 = "No executada";

    public static void guardarMissio1(int intents, double temps, String password) {
        missio1 = formatarResultat(intents, temps, password);
    }

    public static void guardarMissio2(int intents, double temps, String password) {
        missio2 = formatarResultat(intents, temps, password);
    }

    public static void guardarMissio3(int intents, double temps, String password) {
        missio3 = formatarResultat(intents, temps, password);
    }

    public static void guardarMissio4(int intents, double temps, String password) {
        missio4 = formatarResultat(intents, temps, password);
    }

    private static String formatarResultat(int intents, double temps, String password) {
        double velocitat = intents / temps;

        if (password == null) {
            return "No trobada | Intents: " + intents + " | Temps: " + temps + "s";
        }
        return "Contrasenya: " + password + " | Intents: " + intents
                + " | Temps: " + temps + "s | Velocitat: " + velocitat + " intents/s";
    }

    public static void mostrar() {
        System.out.println("==================================");
        System.out.println("           ESTADISTIQUES");
        System.out.println("==================================");
        System.out.println("Missio 1 (Pin Breaker): " + missio1);
        System.out.println("Missio 2 (Alphanumeric Hunter): " + missio2);
        System.out.println("Missio 3 (Dictionary Attack): " + missio3);
        System.out.println("Missio 4 (Final Boss): " + missio4);
    }
}
