class Rett {
    private final String navn;
    private final String type;
    private final double pris;
    private final String oppskrift;

    public Rett(String navn, String type, double pris, String oppskrift) {
        this.navn = navn;
        this.type = type;
        this.pris = pris;
        this.oppskrift = oppskrift;
    }

    public String getNavn() {
        return navn;
    }

    public String getType() {
        return type;
    }

    public double getPris() {
        return pris;
    }

    public String getOppskrift() {
        return oppskrift;
    }

    public String toString() {
        return navn + " (" + type + ") - " + pris + " kr";
    }
}

class Meny {
    private final Rett[] retter;
    private int antall;

    public Meny(int maksRetter) {
        this.retter = new Rett[maksRetter];
        this.antall = 0;
    }

    public void leggTilRett(Rett rett) {
        if (antall < retter.length) {
            retter[antall] = rett;
            antall++;
        } else {
            System.out.println("Kan ikke legge til flere retter i menyen.");
        }
    }

    public double totalPris() {
        double sum = 0;
        for (int i = 0; i < antall; i++) {
            sum += retter[i].getPris();
        }
        return sum;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Meny: ");
        for (int i = 0; i < antall; i++) {
            sb.append(retter[i].getNavn());
            if (i < antall - 1) sb.append(", ");
        }
        sb.append(" | Totalpris: ").append(totalPris()).append(" kr");
        return sb.toString();
    }
}

class MenyRegister {
    private final Rett[] retter;
    private final Meny[] menyer;
    private int antallRetter;
    private int antallMenyer;

    public MenyRegister(int maksRetter, int maksMenyer) {
        this.retter = new Rett[maksRetter];
        this.menyer = new Meny[maksMenyer];
        this.antallRetter = 0;
        this.antallMenyer = 0;
    }

    public void registrerRett(Rett rett) {
        if (antallRetter < retter.length) {
            retter[antallRetter] = rett;
            antallRetter++;
        } else {
            System.out.println("Kan ikke registrere flere retter.");
        }
    }

    public Rett finnRett(String navn) {
        for (int i = 0; i < antallRetter; i++) {
            if (retter[i].getNavn().equalsIgnoreCase(navn)) {
                return retter[i];
            }
        }
        return null;
    }

    public Rett[] finnRetterAvType(String type) {
        Rett[] funnet = new Rett[antallRetter];
        int count = 0;
        for (int i = 0; i < antallRetter; i++) {
            if (retter[i].getType().equalsIgnoreCase(type)) {
                funnet[count++] = retter[i];
            }
        }
        Rett[] resultat = new Rett[count];
        for (int i = 0; i < count; i++) {
            resultat[i] = funnet[i];
        }
        return resultat;
    }

    public void registrerMeny(Meny meny) {
        if (antallMenyer < menyer.length) {
            menyer[antallMenyer] = meny;
            antallMenyer++;
        } else {
            System.out.println("Kan ikke registrere flere menyer.");
        }
    }

    public Meny[] finnMenyerInnenforPris(double minPris, double maxPris) {
        Meny[] funnet = new Meny[antallMenyer];
        int count = 0;
        for (int i = 0; i < antallMenyer; i++) {
            double pris = menyer[i].totalPris();
            if (pris >= minPris && pris <= maxPris) {
                funnet[count++] = menyer[i];
            }
        }
        Meny[] resultat = new Meny[count];
        for (int i = 0; i < count; i++) {
            resultat[i] = funnet[i];
        }
        return resultat;
    }

    public String toString() {
        return antallRetter + " retter, " + antallMenyer + " menyer registrert.";
    }
}

public class Oving10Oppg2 {
    // ---------- main ----------
    public static void main(String[] args) {
        MenyRegister register = new MenyRegister(20, 10);

        // Opprett retter
        Rett r1 = new Rett("Tomatsuppe", "Forrett", 89, "Kok tomater og løk i buljong.");
        Rett r2 = new Rett("Biff Stroganoff", "Hovedrett", 229, "Stek biff og tilsett fløte.");
        Rett r3 = new Rett("Sjokoladekake", "Dessert", 99, "Bland smør, kakao og mel.");
        Rett r4 = new Rett("Caesarsalat", "Forrett", 119, "Bland salat, kylling og dressing.");

        // Registrer retter
        register.registrerRett(r1);
        register.registrerRett(r2);
        register.registrerRett(r3);
        register.registrerRett(r4);

        // Lag menyer
        Meny meny1 = new Meny(10);
        meny1.leggTilRett(r1);
        meny1.leggTilRett(r2);
        meny1.leggTilRett(r3);

        Meny meny2 = new Meny(10);
        meny2.leggTilRett(r4);
        meny2.leggTilRett(r2);

        // Registrer menyer
        register.registrerMeny(meny1);
        register.registrerMeny(meny2);

        // Utskrift
        System.out.println("=== Forretter ===");
        for (Rett r : register.finnRetterAvType("forrett")) {
            System.out.println("  " + r);
        }

        System.out.println("\n=== Menyer mellom 400 og 500 kr ===");
        for (Meny m : register.finnMenyerInnenforPris(400, 500)) {
            System.out.println("  " + m);
        }

        System.out.println("\n=== Oppsummering ===");
        System.out.println(register);
    }
}
