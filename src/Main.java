import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Logikklass logik = new Logikklass();

        System.out.println("Skriv in lite text. Skriv 'stop' för att avsluta :)");

        while (true) {
            String rad = scanner.nextLine();
            if (rad.equalsIgnoreCase("stop")) {
                break;
            }
            logik.laggTillRad(rad);
        }

        System.out.println("Antal rader: " + logik.getAntalRader());
        System.out.println("Antal tecken: " + logik.getAntalTecken());
    }

}