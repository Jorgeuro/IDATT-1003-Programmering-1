import java.util.Random;

public class minRandom {
    private Random rand;

    public minRandom() {
        rand = new Random();
    }

    public int nesteHeltall(int nedre, int ovre) {
        return nedre + rand.nextInt(ovre-nedre);
    }
    public double nesteDesimaltall(double nedre, double ovre) {
        return nedre + rand.nextDouble()*(ovre-nedre);
    }
    public static void main(String[]args)  {
        minRandom mr = new minRandom();
        System.out.println("Heltall mellom 10 og 20: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(mr.nesteHeltall(10, 20));
        }

        System.out.println("\nDesimaltall mellom 0.5 og 2.5: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(mr.nesteDesimaltall(0.5, 2.5));
        }
    }
}
