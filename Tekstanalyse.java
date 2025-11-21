public class Tekstanalyse {
    private int[] antallTegn = new int[30];  // 0–28: a–å, 29: andre tegn
    private String tekst;

    // Konstruktør tar inn teksten og fyller tabellen
    public Tekstanalyse(String tekst) {
        this.tekst = tekst.toLowerCase(); // gjør alt til små bokstaver

        for (int i = 0; i < this.tekst.length(); i++) {
            char tegn = this.tekst.charAt(i);

            if (tegn >= 'a' && tegn <= 'z') {
                antallTegn[tegn - 'a']++;
            } else if (tegn == 'æ') {
                antallTegn[26]++;
            } else if (tegn == 'ø') {
                antallTegn[27]++;
            } else if (tegn == 'å') {
                antallTegn[28]++;
            } else {
                antallTegn[29]++; // alt annet
            }
        }
    }

    // 1️ Antall forskjellige bokstaver
    public int finnAntallForskjelligeBokstaver() {
        int antall = 0;
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] > 0) {
                antall++;
            }
        }
        return antall;
    }

    // 2️ Totalt antall bokstaver
    public int finnTotaltAntallBokstaver() {
        int sum = 0;
        for (int i = 0; i < 29; i++) {
            sum += antallTegn[i];
        }
        return sum;
    }

    // 3️ Prosentandel som ikke er bokstaver
    public double prosentIkkeBokstaver() {
        int ikkeBokstaver = antallTegn[29];
        int total = tekst.length();
        return ((double) ikkeBokstaver / total) * 100;
    }

    // 4️ Antall forekomster av en bestemt bokstav
    public int finnAntallAvBokstav(char bokstav) {
        bokstav = Character.toLowerCase(bokstav);

        if (bokstav >= 'a' && bokstav <= 'z') {
            return antallTegn[bokstav - 'a'];
        } else if (bokstav == 'æ') {
            return antallTegn[26];
        } else if (bokstav == 'ø') {
            return antallTegn[27];
        } else if (bokstav == 'å') {
            return antallTegn[28];
        } else {
            return 0;
        }
    }

    // 5️ Bokstav som forekommer oftest
    public String finnVanligsteBokstav() {
        int maks = 0;
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] > maks) {
                maks = antallTegn[i];
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] == maks) {
                char bokstav;
                if (i < 26) {
                    bokstav = (char) ('a' + i);
                } else if (i == 26) bokstav = 'æ';
                else if (i == 27) bokstav = 'ø';
                else bokstav = 'å';

                sb.append(bokstav).append(" ");
            }
        }
        return sb.toString().trim();
    }
}