import java.util.GregorianCalendar;
import java.util.Scanner;

class Person {
    private final String fornavn;
    private final String etternavn;
    private final int årstall;
    public Person(String fornavn, String etternavn, int årstall) {
        this.fornavn = fornavn;
        this.etternavn = etternavn;
        this.årstall = årstall;
    }
    public String getFornavn() {
        return fornavn;
    }
    public String getEtternavn() {
        return etternavn;
    }
    public int getårstall() {
        return årstall;
    }
}

class ArbTaker {
    private final Person personalia;
    private final int arbtakernr;
    private final int ansettelsesår;
    private double månedslønn;
    private double skatteprosent;

    GregorianCalendar kalender = new GregorianCalendar();
    int år = this.kalender.get(GregorianCalendar.YEAR);

    public ArbTaker(Person personalia, int arbtakernr, int ansettelsesår, double månedslønn, double skatteprosent) {
        this.personalia = personalia;
        this.arbtakernr = arbtakernr;
        this.ansettelsesår = ansettelsesår;
        this.månedslønn = månedslønn;
        this.skatteprosent = skatteprosent;
    }

    public Person getPersonalia() {
        return personalia;
    }

    public String getNavn() {
        return personalia.getEtternavn() + ", " + personalia.getFornavn();
    }

    public int getAlder() {
        return this.år - this.personalia.getårstall();
    }

    public int getArbtakernr() {
        return arbtakernr;
    }

    public int getAnsettelsesår() {
        return ansettelsesår;
    }

    public int antallÅrAnsatt() {
        return this.år-ansettelsesår;
    }

    public boolean harVærtAnsattMerEnn(int x) {
        int antallÅrAnsatt = this.år - ansettelsesår;
        return antallÅrAnsatt > x;
    }

    public void setMånedslønn(double månedslønn) {
        this.månedslønn = månedslønn;
    }

    public void setSkatteprosent(double skatteprosent) {
        this.skatteprosent = skatteprosent;
    }

    public double skattPerMåned() {
        return månedslønn * (skatteprosent / 100);
    }
    public double skattPerÅr(){
        return skattPerMåned()*10.5;
    }

    public double bruttolønnPerÅr(){
        return månedslønn*12;
    }

    public double nettolønnPerÅr() {
        return bruttolønnPerÅr()-skattPerÅr();
    }
}

public class Oving8Oppg1 {
    public static void main(String[] args) {

        Person p = new Person("Jørgen", "Rørvik", 2005);
        ArbTaker a = new ArbTaker(p, 1, 2024, 45000.0, 30.0);

        Scanner scanner = new Scanner(System.in);
        boolean kjør = true;

        while(kjør) {
            System.out.println("\n--- meny ---");
            System.out.println("1. Vis informasjon om arbeidstaker");
            System.out.println("2. Endre månedslønn");
            System.out.println("3. Endre skatteprosent");
            System.out.println("4. Sjekk om ansatt mer enn x år");
            System.out.println("5. Avslutt");
            System.out.println("Velg et alternativ: ");

            int valg = scanner.nextInt();
            switch (valg) {
                case 1:
                    System.out.println("Navn: " + a.getNavn());
                    System.out.println("Fornavn: " + a.getPersonalia().getFornavn());
                    System.out.println("Etternavn: " + a.getPersonalia().getEtternavn());
                    System.out.println("Alder: " + a.getAlder());
                    System.out.println("Arbeidstakernr: " + a.getArbtakernr());
                    System.out.println("Antall år ansatt: " + a.antallÅrAnsatt());
                    System.out.println("Månedslønn: " + a.bruttolønnPerÅr()/12);
                    System.out.println("Bruttolønn per år: " + a.bruttolønnPerÅr());
                    System.out.println("Skatt per måned: " + a.skattPerMåned());
                    System.out.println("Skatt per år: " + a.skattPerÅr());
                    break;

                case 2:
                    System.out.print("Skriv inn ny månedslønn: ");
                    double nyMånedslønn = scanner.nextDouble();
                    a.setMånedslønn(nyMånedslønn);
                    System.out.println("Månedslønn oppdatert!");
                    break;

                case 3:
                    System.out.print("Skriv inn ny skatteprosent: ");
                    double nySkatteprosent = scanner.nextDouble();
                    a.setSkatteprosent(nySkatteprosent);
                    System.out.println("Skatteprosent oppdatert!");
                    break;

                case 4:
                    System.out.print("Sjekk ansatt mer enn hvor mange år? ");
                    int x = scanner.nextInt();
                    if (a.harVærtAnsattMerEnn(x)) {
                        System.out.println("Ja, ansatt mer enn " + x + " år.");
                    } else {
                        System.out.println("Nei, ansatt mindre enn eller lik " + x + " år.");
                    }
                    break;

                case 5:
                    kjør = false;
                    System.out.println("Avslutter programmet.");
                    break;

                default:
                    System.out.println("Ugyldig valg. Prøv igjen.");
                    break;
            }
        }

        scanner.close();
    }
}