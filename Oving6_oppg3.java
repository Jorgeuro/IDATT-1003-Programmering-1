public class Oving6_oppg3 {

    //  Indre klasse: Matrise
  
    static class Matrise {
        private final int[][] data;

        // Konstruktør
        public Matrise(int[][] data) {
            // Lager en kopi for immutabilitet
            this.data = new int[data.length][data[0].length];
            for (int i = 0; i < data.length; i++) {
                for (int j = 0; j < data[0].length; j++) {
                    this.data[i][j] = data[i][j];
                }
            }
        }

        public int getRader() {
            return data.length;
        }

        public int getKolonner() {
            return data[0].length;
        }

        //  Addisjon
        public Matrise add(Matrise annen) {
            if (annen.getRader() != this.getRader() || annen.getKolonner() != this.getKolonner()) {
                return null; // ugyldig
            }

            int[][] resultat = new int[this.getRader()][this.getKolonner()];
            for (int i = 0; i < this.getRader(); i++) {
                for (int j = 0; j < this.getKolonner(); j++) {
                    resultat[i][j] = this.data[i][j] + annen.data[i][j];
                }
            }
            return new Matrise(resultat);
        }

        //  Multiplikasjon
        public Matrise multiply(Matrise annen) {
            if (this.getKolonner() != annen.getRader()) {
                return null; // ugyldige dimensjoner
            }

            int[][] resultat = new int[this.getRader()][annen.getKolonner()];

            for (int i = 0; i < this.getRader(); i++) {
                for (int j = 0; j < annen.getKolonner(); j++) {
                    for (int k = 0; k < this.getKolonner(); k++) {
                        resultat[i][j] += this.data[i][k] * annen.data[k][j];
                    }
                }
            }
            return new Matrise(resultat);
        }

        //  Transponering
        public Matrise transpose() {
            int[][] trans = new int[this.getKolonner()][this.getRader()];
            for (int i = 0; i < this.getRader(); i++) {
                for (int j = 0; j < this.getKolonner(); j++) {
                    trans[j][i] = this.data[i][j];
                }
            }
            return new Matrise(trans);
        }

        // 🔹 Utskrift
        public void print() {
            for (int i = 0; i < data.length; i++) {
                for (int j = 0; j < data[0].length; j++) {
                    System.out.print(data[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }

    // 🔹 Hovedprogram
    public static void main(String[] args) {
        int[][] aData = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] bData = {
            {7, 8, 9},
            {1, 2, 3}
        };

        Matrise A = new Matrise(aData);
        Matrise B = new Matrise(bData);

        System.out.println("Matrise A:");
        A.print();

        System.out.println("\nMatrise B:");
        B.print();

        //  Addisjon
        System.out.println("\nA + B:");
        Matrise sum = A.add(B);
        if (sum != null) sum.print();
        else System.out.println("Kan ikke addere — ulik størrelse!");

        //  Transponering
        System.out.println("\nTransponert A:");
        A.transpose().print();

        //  Multiplikasjon (A 2x3 * C 3x2)
        int[][] cData = {
            {1, 2},
            {3, 4},
            {5, 6}
        };
        Matrise C = new Matrise(cData);

        System.out.println("\nA * C:");
        Matrise produkt = A.multiply(C);
        if (produkt != null) produkt.print();
        else System.out.println("Kan ikke multiplisere — ugyldige dimensjoner!");
    }
}
