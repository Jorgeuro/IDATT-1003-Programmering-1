import java.util.Scanner;

public class Oving11 {

    static class Eiendom {
        private final int kommunenr;
        private final String kommunenavn;
        private final int gnr;
        private final int bnr;
        private final String bruksnavn;
        private final double areal;
        private final String eier;

        public Eiendom(int kommunenr, String kommunenavn, int gnr, int bnr, String bruksnavn, double areal, String eier) {
            this.kommunenr = kommunenr;
            this.kommunenavn = kommunenavn;
            this.gnr = gnr;
            this.bnr = bnr;
            this.bruksnavn = bruksnavn;
            this.areal = areal;
            this.eier = eier;
        }

        public int getKommunenr() { return kommunenr; }
        public int getGnr() { return gnr; }
        public int getBnr() { return bnr; }
        public double getAreal() { return areal; }

        public String toString() {
            String navn;
            if (bruksnavn == null || bruksnavn.isEmpty()) {
                navn = "-";
            } else {
                navn = bruksnavn;
            }
            return kommunenr + "-" + gnr + "/" + bnr +
                    " | " + navn +
                    " | Areal: " + areal + " m2" +
                    " | Eier: " + eier;
        }
    }

    static class EiendomRegister {
        private Eiendom[] eiendommer;
        private int antall;

        public EiendomRegister(int maks) {
            eiendommer = new Eiendom[maks];
            antall = 0;
        }

        public void registrerEiendom(Eiendom e) {
            if (antall < eiendommer.length) {
                eiendommer[antall++] = e;
            } else {
                System.out.println("Registeret er fullt, kan ikke registrere flere eiendommer.");
            }
        }

        public Eiendom finnEiendom(int kommunenr, int gnr, int bnr) {
            for (int i = 0; i < antall; i++) {
                Eiendom e = eiendommer[i];
                if (e.getKommunenr() == kommunenr && e.getGnr() == gnr && e.getBnr() == bnr) {
                    return e;
                }
            }
            return null;
        }

        public Eiendom[] finnEiendommerMedGnr(int gnr) {
            Eiendom[] midlertidig = new Eiendom[antall];
            int count = 0;

            for (int i = 0; i < antall; i++) {
                if (eiendommer[i].getGnr() == gnr) {
                    midlertidig[count++] = eiendommer[i];
                }
            }

            Eiendom[] resultat = new Eiendom[count];
            for (int i = 0; i < count; i++) {
                resultat[i] = midlertidig[i];
            }

            return resultat;
        }

        public void skrivUtAlle() {
            if (antall == 0) {
                System.out.println("Ingen eiendommer registrert.");
                return;
            }
            for (int i = 0; i < antall; i++) {
                System.out.println(eiendommer[i]);
            }
        }

        public double gjennomsnittAreal() {
            if (antall == 0) return 0;
            double sum = 0;
            for (int i = 0; i < antall; i++) {
                sum += eiendommer[i].getAreal();
            }
            return sum / antall;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EiendomRegister register = new EiendomRegister(100); // maks 100 eiendommer

        register.registrerEiendom(new Eiendom(1445, "Gloppen", 77, 631, "Syningom", 1017.6, "Jens Olsen"));
        register.registrerEiendom(new Eiendom(1445, "Gloppen", 77, 131, "Prosjektfiler", 661.3, "Nicolay Madsen"));
        register.registrerEiendom(new Eiendom(1445, "Gloppen", 75, 19, "Fugletun", 650.6, "Evilyn Jensen"));
        register.registrerEiendom(new Eiendom(1445, "Gloppen", 74, 69, "Høiberg", 1457.2, "Karl Ove Bråten"));
        register.registrerEiendom(new Eiendom(1445, "Gloppen", 47, 188, "Indregård", 1339.4, "Elsa Indregård"));

        boolean kjør = true;

        while (kjør) {
            System.out.println("\n--- Tomteregister ---");
            System.out.println("1. Registrer ny eiendom");
            System.out.println("2. Skriv ut alle eiendommer");
            System.out.println("3. Søk etter eiendom (kommunenr, gnr, bnr)");
            System.out.println("4. Vis gjennomsnittlig areal");
            System.out.println("5. Finn alle eiendommer med et gitt gårdsnummer");
            System.out.println("6. Avslutt");
            System.out.print("Velg et alternativ: ");
            int valg = sc.nextInt();
            sc.nextLine(); // rydde linjeskift

            switch (valg) {
                case 1:
                    System.out.print("Kommunenr: ");
                    int kommunenr = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Kommunenavn: ");
                    String kommunenavn = sc.nextLine();
                    System.out.print("Gårdsnr: ");
                    int gnr = sc.nextInt();
                    System.out.print("Bruksnr: ");
                    int bnr = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Bruksnavn (kan være tomt): ");
                    String bruksnavn = sc.nextLine();
                    System.out.print("Areal (m2): ");
                    double areal = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Eier: ");
                    String eier = sc.nextLine();

                    Eiendom ny = new Eiendom(kommunenr, kommunenavn, gnr, bnr, bruksnavn, areal, eier);
                    register.registrerEiendom(ny);
                    System.out.println("Eiendom registrert!");
                    break;

                case 2:
                    System.out.println("\nAlle registrerte eiendommer:");
                    register.skrivUtAlle();
                    break;

                case 3:
                    System.out.print("Kommunenr: ");
                    int knr = sc.nextInt();
                    System.out.print("Gårdsnr: ");
                    int gnrSøk = sc.nextInt();
                    System.out.print("Bruksnr: ");
                    int bnrSøk = sc.nextInt();
                    sc.nextLine();

                    Eiendom funnet = register.finnEiendom(knr, gnrSøk, bnrSøk);
                    if (funnet != null) {
                        System.out.println("Fant eiendom: " + funnet);
                    } else {
                        System.out.println("Ingen eiendom funnet med disse opplysningene.");
                    }
                    break;

                case 4:
                    double snitt = register.gjennomsnittAreal();
                    System.out.println("Gjennomsnittlig areal: " + String.format("%.2f", snitt) + " m2");
                    break;

                case 5:
                    System.out.print("Gårdsnummer å søke etter: ");
                    int søkGnr = sc.nextInt();
                    sc.nextLine();
                    Eiendom[] funnetGnr = register.finnEiendommerMedGnr(søkGnr);
                    if (funnetGnr.length == 0) {
                        System.out.println("Ingen eiendommer med gårdsnummer " + søkGnr);
                    } else {
                        System.out.println("Eiendommer med gårdsnummer " + søkGnr + ":");
                        for (Eiendom e : funnetGnr) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 6:
                    kjør = false;
                    System.out.println("Avslutter programmet.");
                    break;

                default:
                    System.out.println("Ugyldig valg, prøv igjen.");
            }
        }

        sc.close();
    }
}
