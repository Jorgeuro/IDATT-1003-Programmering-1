import java.util.Scanner;

final class NyString {
    private final String tekst;

    public  NyString(String tekst) {
        this.tekst = tekst;
    }

    public String forkort() {
        String[] ord = tekst.split(" ");
        StringBuilder forkortet = new StringBuilder();
        for (String s : ord) {
            forkortet.append(s.charAt(0));
        }
        return forkortet.toString();
    }
    public String fjernTegn(char e) {
        String nyTekst = tekst;
        int fjernTegn = nyTekst.indexOf(e);

        while (fjernTegn != -1) {
            nyTekst = nyTekst.substring(0, fjernTegn) + nyTekst.substring(fjernTegn + 1);
            fjernTegn = nyTekst.indexOf(e);
        }
        return nyTekst;
    }
    public String getTekst() {
        return tekst;
    }

    public String storTekst() {
        return tekst.toUpperCase();
    }

}

public class Oving7Oppg1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tekst;

        do {
            System.out.println("Skriv inn en tekst du vil behandle eller skriv stopp for å avslutte.");
            tekst = scanner.nextLine();

            if (!tekst.equalsIgnoreCase("stopp")) {
                NyString nyTekst = new NyString(tekst);

                if (!tekst.isEmpty()) {
                    System.out.println("Forkortet tekst: " + nyTekst.forkort());
                    System.out.println("Hvilket tegn vil du fjerne fra teksten? ");

                    char tegn = scanner.nextLine().charAt(0);
                    System.out.println("Tekst uten " + tegn + "':\n" + nyTekst.fjernTegn(tegn));
                }
            }
        }while (!tekst.equalsIgnoreCase("stopp"));

        System.out.println("Programmet avsluttes...");
                scanner.close();
    }
}