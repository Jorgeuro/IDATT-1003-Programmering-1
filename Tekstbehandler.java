public class Tekstbehandler {
    private final String tekst;

    public Tekstbehandler (String tekst){
        this.tekst = tekst;
    }

    public String getTekst() {
        return tekst;
    }

    public int finnAntallOrd() {
        String[] ord = tekst.split(" ");
        return ord.length;
    }

    public double gjOrdlengde() {
        String[] ord = tekst.split(" ");
        int total = 0;
        for (int i = 0; i < ord.length; i++) {
            ord[i] = ord[i].replaceAll("[^a-zA-ZæøåÆØÅ]", "");
            total += ord[i].length();
        }
        return (double) total/ord.length;
    }

    public double gjAntallOrdPerPeriode(){
        String [] periode = tekst.split("[,.!:?]");
        return (double) this.finnAntallOrd()/periode.length;
    }

    public String bytteOrd(String ordUt, String ordInn){
        return tekst.replace(ordUt, ordInn);
    }

    public String storTekst() {
        return tekst.toUpperCase();
    }

    public static void main(String[] args) {
        Tekstbehandler tekst = new Tekstbehandler(
                "Lag en klasse for enkel tekstbehandling. " +
                "Konstruktøren skal ta en tekst som argument. " +
                "Klassen skal tilby følgende tjenester");
        System.out.println("original tekst:" + tekst.getTekst());
        System.out.println("teksten, men å er byttet ut med Å" + tekst.bytteOrd("en", "tre"));
        System.out.println("antall ord i teksten:" + tekst.finnAntallOrd());
        System.out.println("Gjennomsnittlig antall ord per periode: " +  tekst.gjAntallOrdPerPeriode());
        System.out.println("Gjennomsnittlig ordlengde: " + tekst.gjOrdlengde());
        System.out.println("Store bokstaver: " +  tekst.storTekst());
    }
}
