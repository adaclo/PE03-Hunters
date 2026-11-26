package cat.escolapia;

import cat.escolapia.Algoritmes.NumCracker;
import cat.escolapia.Algoritmes.AlphaCracker;
import cat.escolapia.Algoritmes.DiccionariCracker;
import cat.escolapia.Algoritmes.VariantCracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int opcio;

        do {
            mostrarMenu();
            opcio = teclat.nextInt();

            switch (opcio) {
                case 1:
                    NumCracker.executar("documents/01_caixa_forta.pdf");
                    break;
                case 2:
                    AlphaCracker.executar("documents/02_projecte_secret.pdf");
                    break;
                case 3:
                    DiccionariCracker.executar("documents/03_contrasenya_director.pdf", "documents/diccionari.txt");
                    break;
                case 4:
                    VariantCracker.executar("documents/04_arxiu_ultrasecret.pdf", "documents/diccionari.txt");
                    break;
                case 5:
                    Statistics.mostrar();
                    break;
                case 0:
                    System.out.println("Sortint...");
                    break;
                default:
                    System.out.println("Opcio no valida.");
            }

        } while (opcio != 0);

        teclat.close();
    }

    private static void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("                 PDF HUNTERS");
        System.out.println();
        System.out.println("           OPERACIO FORCA BRUTA");
        System.out.println("========================================");
        System.out.println("   1. PIN BREAKER");
        System.out.println("   2. ALPHANUMERIC HUNTER");
        System.out.println("   3. DICTIONARY ATTACK");
        System.out.println("   4. FINAL BOSS");
        System.out.println("   5. ESTADISTIQUES");
        System.out.println("   0. SORTIR");
        System.out.println("========================================");
        System.out.print("Selecciona una missio: ");
    }
}
