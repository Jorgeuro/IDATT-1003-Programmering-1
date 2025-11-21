import java.util.Scanner;

public class Oving6_oppg2 { // Dette er hovedklassen som kjører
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

// Ikke public — bare en hjelpekodeklasse
class Tekstanalyse {
    private int[] antallTegn = new int[30];
    private String tekst;

    public Tekstanalyse(String tekst) {
        this.tekst = tekst.toLowerCase();
        for (int i = 0; i < this.tekst.length(); i++) {
            char tegn = this.tekst.charAt(i);

            if (tegn >= 'a' && tegn <= 'z') {
                antallTegn[tegn - 'a']++;
            } else if (tegn == 'æ') {
                antallTegn[26]++;
            } else if (tegn == 'ø') {
                antallTegn[27]++;
            } else if (tegn == 'å') {
                antallTegn[28]++;
            } else {
                antallTegn[29]++;
            }
        }
    }

    public int finnAntallForskjelligeBokstaver() {
        int antall = 0;
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] > 0) antall++;
        }
        return antall;
    }

    public int finnTotaltAntallBokstaver() {
        int sum = 0;
        for (int i = 0; i < 29; i++) sum += antallTegn[i];
        return sum;
    }

    public double prosentIkkeBokstaver() {
        int ikkeBokstaver = antallTegn[29];
        int total = tekst.length();
        return ((double) ikkeBokstaver / total) * 100;
    }

    public int finnAntallAvBokstav(char bokstav) {
        bokstav = Character.toLowerCase(bokstav);
        if (bokstav >= 'a' && bokstav <= 'z') return antallTegn[bokstav - 'a'];
        else if (bokstav == 'æ') return antallTegn[26];
        else if (bokstav == 'ø') return antallTegn[27];
        else if (bokstav == 'å') return antallTegn[28];
        else return 0;
    }

    public String finnVanligsteBokstav() {
        int maks = 0;
        for (int i = 0; i < 29; i++) if (antallTegn[i] > maks) maks = antallTegn[i];

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] == maks) {
                char bokstav;
                if (i < 26) bokstav = (char) ('a' + i);
                else if (i == 26) bokstav = 'æ';
                else if (i == 27) bokstav = 'ø';
                else bokstav = 'å';
                sb.append(bokstav).append(" ");
            }
        }
        return sb.toString().trim();
    }
}
