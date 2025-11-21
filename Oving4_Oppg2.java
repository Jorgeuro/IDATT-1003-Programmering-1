import java.util.Random;

class spiller {
    int SumPoeng;
    String SpillerNummer;
    Random terning;

    public spiller(String SpillerNummer, int SumPoeng) {
        this.SpillerNummer = SpillerNummer;
        this.SumPoeng = SumPoeng;
        this.terning = new Random();
    }

    public boolean erFerdig() {
        return SumPoeng == 100;
    }
    public void kastTerningen() {
        int kast = terning.nextInt(6)+1;
        System.out.println(SpillerNummer + " kastet " + kast);

        if (kast == 1) {
            SumPoeng = 0;
            System.out.println(SpillerNummer + " mistet alle poengene sine!");
        }else{
            int nySum = SumPoeng + kast;
        if(nySum > 100) {
            SumPoeng -= kast;
            System.out.println(SpillerNummer + " gikk over 100 poeng og mister " + kast + " poeng.");
        }else{
            SumPoeng = nySum;
            }
        }
    }
}


public class Terningspill {
    public static void main(String[] args) {
        spiller spiller_1 = new spiller("Spiller 1", 0);
        spiller spiller_2 = new spiller("Spiller 2", 0);

        int runde = 1;        

        while (!spiller_1.erFerdig() && !spiller_2.erFerdig()) {
            System.out.println("\nRunde " + runde);
            spiller_1.kastTerningen();
            System.out.println(spiller_1.SpillerNummer + " har " + spiller_1.SumPoeng + " poeng.");

            if (spiller_1.erFerdig()) break;

            spiller_2.kastTerningen();
            System.out.println(spiller_2.SpillerNummer + " har " + spiller_2.SumPoeng + " poeng.");

            if (spiller_2.erFerdig()) break;

            runde++;
        }

        System.out.println("\nSpillet er over!");
        if (spiller_1.erFerdig()) {
            System.out.println("Vinneren er " + spiller_1.SpillerNummer + "!");
        }else{
            System.out.println("Vinneren er " + spiller_2.SpillerNummer + "!");
        }
    }
}
