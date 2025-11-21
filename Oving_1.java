import java.util.*;


public class Oving_1 {
    public static void main(String[] args) {
        //Oppgave 1
        Scanner scan = new Scanner(System.in);
        System.out.println("skriv inn antall tommer");
        double antall_tommer = scan.nextDouble();
        double tomme = 2.54;
        double cm = antall_tommer*tomme;
        System.out.println(antall_tommer + " tommer = " + cm + " cm");

        //Oppgave 2

        int timer = 3;
        int minutter = 10;
        int sekunder = 30;

        int tot_sekunder = sekunder + minutter*60 + timer*60*60;
        System.out.println(timer + "t, "+ minutter + "min, " + sekunder + "s tilsvarer: " + tot_sekunder + "s");

        //Oppgave 3

        int antall_sekunder = tot_sekunder;

        int antall_timer = antall_sekunder / 3600;
        int rest_etter_timer = antall_sekunder % 3600;

        int antall_minutter = rest_etter_timer / 60;
        int rest_sekunder = rest_etter_timer % 60;

        System.out.println(antall_sekunder + "s tilsvarer:" + antall_timer + "t, " + antall_minutter + "min, " + rest_sekunder + "s");
    }
}