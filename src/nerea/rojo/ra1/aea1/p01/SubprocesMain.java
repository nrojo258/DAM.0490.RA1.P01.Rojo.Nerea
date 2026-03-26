package nerea.rojo.ra1.aea1.p01;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class SubprocesMain {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  GUARDAR CONTINGUT EN FITXER MITJANÇANT SUBPROCÉS");
        System.out.println("==================================================");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.print("➤ Introdueix el contingut a guardar: ");
        String contingut = scanner.nextLine();

        System.out.print("➤ Introdueix la ruta i nom del fitxer (ex: C:\\temp\\arxiu.txt): ");
        String rutaFitxer = scanner.nextLine();

        scanner.close();

        System.out.println();
        System.out.println("⏳ Processant...");
        System.out.println();

        try {
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder pb;

            if (os.contains("win")) {
                String rutaComandes = rutaFitxer;
                if (rutaFitxer.contains(" ")) {
                    rutaComandes = "\"" + rutaFitxer + "\"";
                }
                pb = new ProcessBuilder("cmd.exe", "/c", "echo " + contingut + " > " + rutaComandes);
            } else {
                pb = new ProcessBuilder("sh", "-c", "echo \"" + contingut + "\" > " + rutaFitxer);
            }

            System.out.println("📌 Comanda executada: " + String.join(" ", pb.command()));
            System.out.println();

            Process process = pb.start();

            BufferedReader stdInput = new BufferedReader(
                    new InputStreamReader(process.getInputStream()));

            String linia;
            boolean hiHaSortida = false;
            while ((linia = stdInput.readLine()) != null) {
                hiHaSortida = true;
                System.out.println("[SORTIDA] " + linia);
            }

            if (!hiHaSortida) {
                System.out.println("[SORTIDA] No hi ha sortida estàndard");
            }

            BufferedReader stdError = new BufferedReader(
                    new InputStreamReader(process.getErrorStream()));

            boolean hiHaError = false;
            while ((linia = stdError.readLine()) != null) {
                hiHaError = true;
                System.err.println("[ERROR] " + linia);
            }

            if (!hiHaError) {
                System.out.println("[ERROR] No hi ha errors detectats");
            }

            int exitCode = process.waitFor();
            System.out.println();

            if (exitCode == 0) {
                System.out.println("✅ SUCCESS: El fitxer s'ha guardat correctament.");
                System.out.println("   📁 Ubicació: " + rutaFitxer);
                System.out.println("   📝 Contingut: \"" + contingut + "\"");
            } else {
                System.out.println("❌ ERROR: El subprocés ha fallat amb codi: " + exitCode);
                System.out.println("   Revisa que la carpeta de destinació existeixi i tingui permisos d'escriptura.");
            }

        } catch (Exception e) {
            System.err.println("❌ ERROR EXECUTANT EL SUBPROCÉS: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println();
        System.out.println("==================================================");
        System.out.println("  PROGRAMA FINALITZAT");
        System.out.println("==================================================");
    }
}