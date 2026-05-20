import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Cw1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj adres e-mail: ");
        String email = scanner.nextLine();

        System.out.print("Podaj hasło: ");
        String password = scanner.nextLine();

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        String passwordRegex = "^(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-={}\\[\\]:;\"'<>,.?/]).{8,}$";

        Pattern emailPattern = Pattern.compile(emailRegex);
        Matcher emailMatcher = emailPattern.matcher(email);
        Pattern passwordPattern = Pattern.compile(passwordRegex);
        Matcher passwordMatcher = passwordPattern.matcher(password);

        if (emailMatcher.matches()) {
            System.out.println("Adres e-mail jest git \uD83D\uDE04.");
        } else {
            System.out.println("Adres e-mail jest nie git 67 \uD83E\uDD2E.");
        }

        if (passwordMatcher.matches()) {
            System.out.println("Hasło jest git. \uD83D\uDE04");
        } else {
            System.out.println("Hasło NIE jest git, zmień to \uD83D\uDE08.");
            System.out.println("Moje wymagania \uD83D\uDDFF:");
            System.out.println("- minimum 8 znaków \uD83D\uDE0F");
            System.out.println("- przynajmniej 1 cyfra \uD83E\uDEE9");
            System.out.println("- przynajmniej 1 znak specjalny \uD83E\uDD2B");
        }

        scanner.close();
    }
}