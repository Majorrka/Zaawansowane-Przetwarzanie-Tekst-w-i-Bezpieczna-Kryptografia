package zadani;

import javax.crypto.spec.SecretKeySpec;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.io.*;
import java.util.regex.*;

public class App {
    private static final String SECRET = "MojeSuperHaslo12";
    private static final SecretKeySpec KEY = new SecretKeySpec(SECRET.getBytes(), "AES");
    private static final String NOTE_FILE = "notatka.enc";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Rejestracja");
            System.out.println("2. Logowanie");
            int choice = Integer.parseInt(sc.nextLine());

            System.out.print("Login: "); String user = sc.nextLine();
            System.out.print("Hasło: "); String pass = sc.nextLine();

            if (choice == 1) {
                UserManager.register(user, pass);
                System.out.println("Zarejestrowano!!!!!!!!!!");
            } else if (UserManager.login(user, pass)) {
                System.out.println("Witaj " + user + "!1");
                runApp(sc);
            } else {
                System.out.println("Błędne dane :(((");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void runApp(Scanner sc) throws Exception {
        while (true) {
            System.out.println();
            System.out.println("1. Napisz notatkę");
            System.out.println("2. Przeszukaj notatkę");
            System.out.println("3. Wyjdź");
            int opt = Integer.parseInt(sc.nextLine());

            if (opt == 1) {
                System.out.print("Tekst: ");
                String text = sc.nextLine();
                byte[] encrypted = Algorytm.encrypt(text, KEY);
                Files.write(Paths.get(NOTE_FILE), encrypted);
                System.out.println("Zapisano do " + NOTE_FILE);
            } else if (opt == 2) {
                if (!new File(NOTE_FILE).exists()) {
                    System.out.println("Brak notatek."); continue;
                }
                byte[] content = Files.readAllBytes(Paths.get(NOTE_FILE));
                String decrypted = Algorytm.decrypt(content, KEY);

                System.out.print("Podaj tekst: ");
                String regex = sc.nextLine();
                Pattern p = Pattern.compile(regex);
                Matcher m = p.matcher(decrypted);

                while (m.find()) {
                    System.out.println("Znaleziono: " + m.group() + " na poz. " + m.start());
                }
            } else break;
        }
    }
}