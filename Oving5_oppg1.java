public class Brok {

    private int teller;
    private int nevner;

    public Brok(int teller, int nevner) {
        if (nevner == 0) {
            throw new IllegalArgumentException("Nevner kan ikke være 0");
        }

        this.teller = teller;
        this.nevner = nevner;
    }
    public Brok(int teller) {
        this.teller = teller;
        this.nevner = 1;
}

    public int getTeller() {
        return teller;
    }
    public int getNevner() {
        return nevner;
    }
    public void summer(Brok annen) {
        int annenTeller = annen.getTeller();
        int annenNevner = annen.getNevner();

        this.teller = this.teller*annenNevner + annenTeller*this.nevner;
        this.nevner = this.nevner*annenNevner;
    }
    public void subtraher(Brok annen) {
        int annenTeller = annen.getTeller();
        int annenNevner = annen.getNevner();

        this.teller = this.teller*annenNevner - annenTeller*this.nevner;
        this.nevner = this.nevner*annenNevner;
    }
    public void multipliser(Brok annen) {
        int annenTeller = annen.getTeller();
        int annenNevner = annen.getNevner();

        this.teller = this.teller*annenTeller;
        this.nevner = this.nevner*annenNevner;
    }
    public void divider(Brok annen) {
        int annenTeller = annen.getTeller();
        int annenNevner = annen.getNevner();

        if (annenTeller == 0) {
            throw new IllegalArgumentException("Annen teller kan ikke være 0");
        }

        this.teller = this.teller*annenNevner;
        this.nevner = annenTeller*this.nevner;
    }
    public static void main(String[] args) {
        Brok b1 = new Brok(1,2);
        Brok b2 = new Brok(1,4);

        System.out.println("Startverdi b1: " + b1.getTeller() + "/" + b1.getNevner());
        System.out.println("Startverdi b2: " + b2.getTeller() + "/" + b2.getNevner());

        b1.summer(b2);
        System.out.println("Etter summering: " + b1.getTeller() + "/" + b1.getNevner());

        b1.subtraher(b2);
        System.out.println("Etter subtrahering: " + b1.getTeller() + "/" + b1.getNevner());

        b1.multipliser(b2);
        System.out.println("Etter multiplisering: " + b1.getTeller() + "/" + b1.getNevner());

        b1.divider(b2);
        System.out.println("Etter Divisjon: " + b1.getTeller() + "/" + b1.getNevner());
}
}
