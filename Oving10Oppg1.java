import java.util.*;

class Arrangement {
private final int nummer;
private final String navn;
private final String sted;
private final String arrangor;
private final String type;
private final long tidspunkt;

    public Arrangement(int nummer, String navn, String sted, String arrangør, String type,  long tidspunkt) {
        this.nummer = nummer;
        this.navn = navn;
        this.sted = sted;
        this.arrangor = arrangør;
        this.type = type;
        this.tidspunkt = tidspunkt;
}
    public int getNummer() {return nummer;}
    public String getNavn() {return navn;}
    public String getSted() {return sted;}
    public String getArrangor(){ return arrangor;}
    public String getType() {return type;}
    public long getTidspunkt(){return tidspunkt;}

    public String toString(){
        return String.format("%d: %s, %s, %s, %s, %d",
                nummer, navn, sted, arrangor, type, tidspunkt);
    }
}

class ArrangementRegister{
    private final ArrayList<Arrangement> arrangementer = new ArrayList<>();

    public void registrerArrangement(Arrangement a) {
        arrangementer.add(a);
    }

    public List<Arrangement> finnEtterSted(String sted){
        List<Arrangement> resultat = new ArrayList<>();
        for (Arrangement a : arrangementer){
            if (a.getSted().equalsIgnoreCase(sted)){
                resultat.add(a);
            }
        }
        return resultat;
    }

    public List<Arrangement> finnEtterDato(long dato){
        List<Arrangement> resultat = new ArrayList<>();
        for (Arrangement a : arrangementer){

            long datoFraTidspunkt = a.getTidspunkt()/10000;
            if  (datoFraTidspunkt == dato){
                resultat.add(a);
            }
        }
        return resultat;
    }

    public List<Arrangement> finnEtterTidsintervall(long fra, long til){
    List<Arrangement> resultat = new ArrayList<>();
    for (Arrangement a : arrangementer){
        if (a.getTidspunkt() >= fra && a.getTidspunkt() <= til){
            resultat.add(a);
        }
    }
    resultat.sort(Comparator.comparingLong(Arrangement::getTidspunkt));
    return resultat;
    }

    public List<Arrangement> sorterEtterSted(){
        List<Arrangement> kopi = new ArrayList<>();
        kopi.sort(Comparator.comparing(Arrangement::getSted));
        return kopi;
    }

    public List<Arrangement> sorterEtterTidspunkt(){
        List<Arrangement> kopi = new ArrayList<>();
        kopi.sort(Comparator.comparingLong(Arrangement::getTidspunkt));
        return kopi;
    }

    public List<Arrangement> sorterEtterType(){
        List<Arrangement> kopi = new ArrayList<>();
        kopi.sort(Comparator.comparing(Arrangement::getType));
        return kopi;
    }

    public List<Arrangement> getAlle() {
        return arrangementer;
    }
}



public class Oving10Oppg1 {


    private static String lesString(String melding) {
        System.out.print(melding);
        return in.nextLine();
    }
    private static int lesInt(String melding) {
        System.out.print(melding);
        return Integer.parseInt(in.nextLine());
    }
    private static long lesLong(String melding) {
        System.out.print(melding);
        return Long.parseLong(in.nextLine());
    }
    private static void skrivUt(List<Arrangement> liste) {
        if (liste.isEmpty()) {
            System.out.println("Ingen treff.");
        } else {
            for (Arrangement a : liste) {
                System.out.println(a);
            }
        }
    }
    private static void leggTilArrangement() {
        int nummer = lesInt("Nummer: ");
        String navn = lesString("Navn: ");
        String sted = lesString("Sted: ");
        String arrangor = lesString("Arrangør: ");
        String type = lesString("Type: ");
        long tidspunkt = lesLong("Tidspunkt (YYYYMMDDHHMM): ");

        register.registrerArrangement(new Arrangement(nummer, navn, sted, arrangor, type, tidspunkt));
        System.out.println("Arrangement registrert!");
    }

    private static Scanner in = new Scanner(System.in);
    private static final ArrangementRegister register = new ArrangementRegister();

    public static void main(String[] args) {
        boolean ferdig = false;

        while (!ferdig){
            System.out.println("\n--- ARRANGEMENT REGISTER ---");
            System.out.println("1. Registrer nytt arrangement");
            System.out.println("2. Finn arrangementer på sted");
            System.out.println("3. Finn arrangementer på dato");
            System.out.println("4. Finn arrangementer i tidsintervall");
            System.out.println("5. Vis alle sortert etter sted");
            System.out.println("6. Vis alle sortert etter type");
            System.out.println("7. Vis alle sortert etter tid");
            System.out.println("8. Avslutt");
            System.out.print("Valg: ");

            int valg = Integer.parseInt(in.nextLine());

            switch (valg) {
                case 1:
                    leggTilArrangement();
                    break;
                case 2:
                    skrivUt(register.finnEtterSted(lesString("Sted: ")));
                    break;
                case 3:
                    skrivUt(register.finnEtterDato(lesLong("Dato (YYYYMMDD): ")));
                    break;
                case 4:
                    long fra = lesLong("Fra tidspunkt (YYYYMMDDHHMM): ");
                    long til = lesLong("Til tidspunkt (YYYYMMDDHHMM): ");
                    skrivUt(register.finnEtterTidsintervall(fra, til));
                    break;
                case 5:
                    skrivUt(register.sorterEtterSted());
                    break;
                case 6:
                    skrivUt(register.sorterEtterTidspunkt());
                    break;
                case 7:
                    skrivUt(register.sorterEtterType());
                    break;
                case 8:
                    ferdig = true;
                    break;
                default :
                    System.out.println("Ugyldig valg!");
                    break;

            }
        }
    }
}
