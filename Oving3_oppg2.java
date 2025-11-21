import java.util.Scanner; 

public class Oving3_oppg2 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int tall; 
        boolean repeter = true;


        while (repeter) {
            System.out.println("Skriv et heltall større enn 1:");
            tall = scanner.nextInt();

            boolean erPrimtall = true;

            for (int i = 2; i < tall; i++) {
                if (tall<2) {
                    erPrimtall = false;
                    break;
                }
                if (tall % i == 0)  {
                erPrimtall = false;
                break;
                }
            }
            if (erPrimtall && tall > 1) {
            System.out.println(tall + " er et primtall.");
            }else{
            System.out.println(tall + " er ikke et primtall.");
            }

            System.out.println("Vil du sjekke et nytt tall? skriv 0 for å sjekke et nytt tall. Skriv 1 for å avslutte");
            int fortsett = scanner.nextInt();
            scanner.nextLine();

            if (fortsett == 0) {
                repeter = true;
            } else {
                repeter = false;
            
            }

        }
    }
    
}
