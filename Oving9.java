class Student{
    private String navn;
    private int antOppg;
    public Student(String navn, int antOppg) {
        this.navn = navn;
        this.antOppg = antOppg;
    }
    public String getNavn() {return navn;}
    public int getAntOppg() {return antOppg;}
    public void økAntOppg(int økning){antOppg+=økning;}
    public String toString() {return navn + " har " + antOppg + " oppgaver godkjent.";
    }
}
class Oppgaveoversikt{
    private Student[] studenter;
    private int antStud = 0;

    public Oppgaveoversikt(int maksAntall) {
        studenter = new Student[maksAntall];
    }
    public void nyStudent(String navn, int antOppg) {
        if (antStud < studenter.length) {
            studenter[antStud++] = new Student(navn, antOppg);
        } else {
            System.out.println("Ingen plass til flere studenter!");
        }
    }
    public int antOppgForStudent(String navn){
        for (int i = 0; i<antStud; i++){
            if(studenter[i].getNavn().equals(navn)){
                return studenter[i].getAntOppg();
            }
        }
        return -1;
    }
    public void økAntOppgForStudent(String navn, int økning){
        for (int i = 0; i<antStud; i++){
            if(studenter[i].getNavn().equals(navn)){
                studenter[i].økAntOppg(økning);
                return;
            }
        }
    }
    public String toString() {
        StringBuilder sb = new StringBuilder(); // effektiv måte å bygge strenger på

        for (int i = 0; i < antStud; i++) {
            sb.append(studenter[i].toString());
            sb.append("\n"); // linjeskift mellom hver student
        }

        return sb.toString();
    }
    public int getAntStud() {
        return antStud;
    }

}


public class Oving9 {
    public static void main(String[] args) {
        // Lag en oversikt med plass til 5 studenter
        Oppgaveoversikt oversikt = new Oppgaveoversikt(5);

        // Registrer noen studenter
        oversikt.nyStudent("Kari", 3);
        oversikt.nyStudent("Ola", 5);
        oversikt.nyStudent("Per", 2);


        // Skriv ut hele oversikten
        System.out.println("Oversikt over studenter:");
        System.out.println(oversikt);

        // Hent antall oppgaver for en student
        System.out.println("Antall oppgaver Kari har løst: " + oversikt.antOppgForStudent("Kari"));

        // Øk antall oppgaver for en student
        oversikt.økAntOppgForStudent("Kari", 2);
        System.out.println("Etter å ha økt antall oppgaver for Kari:");
        System.out.println(oversikt);

        // Test hva som skjer hvis du spør om en student som ikke finnes
        System.out.println("Antall oppgaver for Anna: " + oversikt.antOppgForStudent("Anna"));
    }
}

