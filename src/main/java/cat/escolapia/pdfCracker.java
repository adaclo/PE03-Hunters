package cat.escolapia;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.File;
import java.io.IOException;

/**
 * Comprova si una contrasenya obre un document PDF protegit (Apache PDFBox 3.0.8).
 */
public class pdfCracker {

    public static boolean comprovarPassword(String rutaPdf, String password) {
        File pdfFile = new File(rutaPdf);
        try (PDDocument document = Loader.loadPDF(pdfFile, password)) {
            // La contrasenya es correcta
            return true;
        } catch (org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException e) {
            // Contrasenya incorrecta
            return false;
        } catch (IOException e) {
            System.out.println("Error llegint el PDF: " + e.getMessage());
            return false;
        }
    }
}
