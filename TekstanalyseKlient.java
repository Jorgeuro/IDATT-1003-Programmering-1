import java.util.Scanner;

public class TekstanalyseKlient {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\nSkriv inn en tekst (eller skriv 'stopp' for å avslutte):");
            String tekst = input.nextLine();

            if (tekst.equalsIgnoreCase("stopp")) {
                System.out.println("Avslutter programmet...");
                break;
            }

            Tekstanalyse analyse = new Tekstanalyse(tekst);

            System.out.println("\nResultat av tekstanalyse:");
            System.out.println("Antall forskjellige bokstaver: " + analyse.finnAntallForskjelligeBokstaver());
            System.out.println("Totalt antall bokstaver: " + analyse.finnTotaltAntallBokstaver());
            System.out.printf("Prosent ikke-bokstaver: %.2f %%\n", analyse.prosentIkkeBokstaver());
            System.out.println("Vanligste bokstav(er): " + analyse.finnVanligsteBokstav());

            System.out.println("\nVil du sjekke en bestemt bokstav? (skriv bokstav, eller trykk Enter for å hoppe over)");
            String svar = input.nextLine();
            if (svar.length() == 1) {
                char bokstav = svar.charAt(0);
                System.out.println("Antall av '" + bokstav + "': " + analyse.finnAntallAvBokstav(bokstav));
            }
        }

        input.close();
    }
}