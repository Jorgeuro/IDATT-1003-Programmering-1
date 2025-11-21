import java.util.Scanner;

public class Oving3_oppg1 {
    public static void main(String[] args) throws Exception {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Skriv inn startverdi:");
        int start = scanner.nextInt();
        
        System.out.println("Skriv inn sluttverdi:");
        int slutt = scanner.nextInt();
        
        if (start > 0 && slutt >= start) {
            System.out.println("\n13-gangen:");
            for (int i = start; i <= slutt; i++) {
                System.out.println("13 x " + i + " = " + (13 * i));
            }

            // 14-gangen
            System.out.println("\n14-gangen:");
            for (int i = start; i <= slutt; i++) {
                System.out.println("14 x " + i + " = " + (14 * i));
            }

            // 15-gangen
            System.out.println("\n15-gangen:");
            for (int i = start; i <= slutt; i++) {
                System.out.println("15 x " + i + " = " + (15 * i));
            }
        } else {
            System.out.println("Ugyldig område. Sørg for at start er > 0 og slutt er ≥ start.");
        }

        scanner.close();
    }
}