import java.util.Random;

public class Oving6_oppg1 {

    public static void main(String[] args) {
        Random random = new Random();

        int[] antall = new int[10];
        int antallTrekk = 1000;

        for (int i = 0; i < antallTrekk; i++) {
            int tall = random.nextInt(10);
            antall[tall]++;
        }

        System.out.println("Resultater for " + antallTrekk + " trekninger\n");

        for (int i = 0; i < antall.length; i++) {
            int teller = antall[i];
        

        int stjerner = Math.round(teller / 10.0f);

        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < stjerner; j++){
            sb.append("*");
        }

        System.out.printf("%d %d %s%n", i, teller, sb.toString());

        }
    }
}
