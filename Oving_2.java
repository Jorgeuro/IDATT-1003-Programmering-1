import java.util.*;

public class Oving_2 {
    public static void main(String[] args) {
        
        //Oppgave 1
        
        Scanner inp = new Scanner(System.in);
        System.out.println("Skriv inn et årstall:");
        int Aarstall=inp.nextInt();

        if(Aarstall % 4 == 0){
            if(Aarstall % 400 == 0){
                System.out.println(Aarstall + " er ikke et skuddår");}
            else{
                System.out.println(Aarstall + " er et skuddår");
            }
        }    
        else{
            System.out.println(Aarstall + " er ikke et skuddår");
        
        }
        
        //Oppgave 2

        double pris_kjottdeig_A = 35.90;    //kr
        double vekt_kjottdeig_A = 450;      //gram

        double pris_kjottdeig_B = 39.50;    //kr
        double vekt_kjottdeig_B = 500;      //gram

        double pris_per_kg_A = pris_kjottdeig_A/vekt_kjottdeig_A*1000;  //kr per kg
        double pris_per_kg_B = pris_kjottdeig_B/vekt_kjottdeig_B*1000;  //kr per kg
        
        if(pris_per_kg_A>pris_per_kg_B){
            System.out.println("Kjøttdeig B er billigere enn kjøttdeig A per kg.");
        }
        else if(pris_per_kg_A<pris_per_kg_B){
            System.out.println("Kjøttdeig A er billigere enn kjøttdeig B per kg.");
            }
        else{
            System.out.println("Kjøttdeig A og Kjøttdeig B er like billig per kg");
            }
        

    }

}
