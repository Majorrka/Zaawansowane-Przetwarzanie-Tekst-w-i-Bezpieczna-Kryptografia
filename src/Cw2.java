import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class Cw2 {
    public static void main(String[] args) {
        try {
            SecretKey klucz = generujBezpiecznyKlucz();

            String kluczBase64 = Base64.getEncoder().encodeToString(klucz.getEncoded());

            System.out.println("Wygenerowany klucz: ");
            System.out.println(kluczBase64);
            System.out.println("Długość w bajtach: " + klucz.getEncoded().length);

        } catch (NoSuchAlgorithmException e) {
            System.err.println("Błąd \uD83D\uDE0E");
        }
    }

    public static SecretKey generujBezpiecznyKlucz() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");

        keyGen.init(256);

        return keyGen.generateKey();
    }
}