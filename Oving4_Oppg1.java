import java.util.Scanner;

public class ValutaProgram {
    static class Valuta {
        private String navn;
        private double kurs;

        public Valuta(String navn, double kurs) {
            this.navn = navn;
            this.kurs = kurs;
        }
        public double tilNOK(double beløp) {
            return beløp*kurs;
        }
        public double fraNOK(double beløp) {
            return beløp/kurs;
        }
        public String getNavn() {
            return navn;
        }
    }
    public static void main(String[] args){

        Valuta dollar = new Valuta("Dollar", 10.5);
        Valuta euro = new Valuta("Euro", 11.3);
        Valuta sek = new Valuta("SEK", 0.98);

        Scanner scanner = new Scanner(System.in);
        boolean kjører = true;
        while(kjører) {
            System.out.println("\nVelg valuta:");
            System.out.println("1: Dollar");
            System.out.println("2: Euro");
            System.out.println("3: SEK");
            System.out.println("4: Avslutt");

            int valg = scanner.nextInt();
            
            Valuta valgtValuta = null;

            switch (valg) {
                case 1: valgtValuta = dollar;
                break;
                case 2: valgtValuta = euro;
                break;
                case 3: valgtValuta = sek;
                break;
                case 4: {kjører = false;
                System.out.println("Avslutter programmet...");
                continue;
            }
            default: {System.out.println("Ugyldig valg.");
                continue;}
            }

            System.out.println("Vil du:");
            System.out.println("1: Regne fra valgt valuta til NOK.");
            System.out.println("2: Regne fra Nok til valgt valuta.");

            int retning = scanner.nextInt();
            System.out.println("Skriv inn beløp: ");
            double beløp = scanner.nextDouble();

            if (retning == 1) {
                double nok = valgtValuta.tilNOK(beløp);
                System.out.printf("%.2f %s = %.2f NOK%n", beløp, valgtValuta.getNavn(), nok);
            }
            else if (retning == 2) {
                double omregnet = valgtValuta.fraNOK(beløp);
                System.out.printf("%.2f NOK = %.2f %s%n", beløp, omregnet, valgtValuta.getNavn());
            }
            else {
                System.out.println("Ugyldig retning.");
            }
        }
    }
}