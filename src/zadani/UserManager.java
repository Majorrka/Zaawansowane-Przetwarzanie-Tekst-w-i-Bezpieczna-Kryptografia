package zadani;
import java.io.*;
import java.util.Scanner;

public class UserManager {
    private static final String USER_DB = "users.db";

    public static void register(String user, String pass) throws Exception {
        String salt = Logika.generateSalt();
        String hash = Logika.hashPassword(pass, salt);

        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(USER_DB, true)))) {
            out.println(user + ":" + salt + ":" + hash);
        }
    }

    public static boolean login(String user, String pass) throws Exception {
        File f = new File(USER_DB);
        if (!f.exists()) return false;

        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(":");
                if (parts[0].equals(user)) {
                    String computedHash = Logika.hashPassword(pass, parts[1]);
                    return parts[2].equals(computedHash);
                }
            }
        }
        return false;
    }
}