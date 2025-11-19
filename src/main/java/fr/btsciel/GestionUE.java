package fr.btsciel;

import java.text.DecimalFormat;

public class GestionUE {

    private Pays[] pays;

    public GestionUE() {
        this.pays = initialiserPays();
    }
    private Pays[] initialiserPays() {
        return new Pays[]{
                new Pays("Allemagne", "Berlin",     83445000, 357569),
                new Pays("Autriche",  "Vienne",      9158750,  83879),
                new Pays("Belgique",  "Bruxelles",  11832049,  30667),
                new Pays("Bulgarie",  "Sofia",       6464541, 110899),
                new Pays("Chypre",    "Nicosie",      933505,   9253),
                new Pays("Croatie",   "Zagreb",      3861967,  56594),
                new Pays("Danemark",  "Copenhague",  5961249,  42925),
                new Pays("Espagne",   "Madrid",     48610458, 505983),
                new Pays("Estonie",   "Tallinn",     1374687,  45336),
                new Pays("Finlande", "Helsinki", 5603851, 338363),
                new Pays("France",    "Paris",      68041997, 551695),
                new Pays("Grece",     "Athenes",    10397193, 131694),
                new Pays("Hongrie",   "Budapest",    9584627,  93012),
                new Pays("Irlande",   "Dublin",      5543605,  70273),
                new Pays("Italie",    "Rome",        58989749, 302073),
                new Pays("Lettonie",  "Riga",        1871882,  64594),
                new Pays("Lituanie",  "Vilnius",     2885891,  65284),
                new Pays("Luxembourg","Luxembourg",   672050,   2595),
                new Pays("Malte",     "La Valette",   563443,    316),
                new Pays("Pays-Bas",  "Amsterdam",  17942394,  37391),
                new Pays("Pologne",   "Varsovie",   36620970, 311928),
                new Pays("Portugal",  "Lisbonne",   10639726,  92226),
                new Pays("Roumanie",  "Bucarest",   10064049, 238398),
                new Pays("Slovaquie", "Bratislava",  5424687,  49035),
                new Pays("Slovenie",  "Ljubljana",   2108973,  20273),
                new Pays("Suede",     "Stockholm",  10379295, 447424),
                new Pays("Tchequie",  "Prague",     10900555,  78871)
        };
    }
    public void listerParNom() {
        trierParNom(true);
        for (int i = 0; i < pays.length; i++) {
            System.out.println("[" + (i + 1) + "] " + pays[i].getNom());
        }
    }
    public void listerParCapitale() {
        trierParCapitale(true);
        for (int i = 0; i < pays.length; i++) {
            System.out.println("[" + (i + 1) + "] " + pays[i].getCapitale());
        }
    }
    public void listerParHabitants() {
        trierParHabitants(true);
        for (int i = 0; i < pays.length; i++) {
            System.out.println("[" + (i + 1) + "] "
                    + pays[i].getNom() + " : "
                    + pays[i].getNbHabitants() + " habitants");
        }
    }
    public void listerParSuperficie() {
        trierParSuperficie(true);
        for (int i = 0; i < pays.length; i++) {
            System.out.println("[" + (i + 1) + "] "
                    + pays[i].getNom() + " : "
                    + pays[i].getSuperficieKm2() + " km2");
        }
    }
    public void listerParDensite() {
        trierParDensite(true);
        DecimalFormat df = new DecimalFormat("0.00");
        for (int i = 0; i < pays.length; i++) {
            System.out.println("[" + (i + 1) + "] "
                    + pays[i].getNom() + " : "
                    + df.format(pays[i].getDensite()) + " hab/km2");
        }
    }
    private void trierParNom(boolean croissant) {
        boolean permutation;
        int n = pays.length;
        do {
            permutation = false;
            for (int i = 0; i < n - 1; i++) {
                int cmp = pays[i].getNom().compareToIgnoreCase(pays[i + 1].getNom());
                boolean mauvaisOrdre = (croissant && cmp > 0) ||
                        (!croissant && cmp < 0);
                if (mauvaisOrdre) {
                    echanger(i, i + 1);
                    permutation = true;
                }
            }
        } while (permutation);
    }
    private void trierParCapitale(boolean croissant) {
        boolean permutation;
        int n = pays.length;
        do {
            permutation = false;
            for (int i = 0; i < n - 1; i++) {
                int cmp = pays[i].getCapitale().compareToIgnoreCase(pays[i + 1].getCapitale());
                boolean mauvaisOrdre = (croissant && cmp > 0) ||
                        (!croissant && cmp < 0);
                if (mauvaisOrdre) {
                    echanger(i, i + 1);
                    permutation = true;
                }
            }
        } while (permutation);
    }
    private void trierParHabitants(boolean croissant) {
        boolean permutation;
        int n = pays.length;
        do {
            permutation = false;
            for (int i = 0; i < n - 1; i++) {
                long h1 = pays[i].getNbHabitants();
                long h2 = pays[i + 1].getNbHabitants();
                boolean mauvaisOrdre = (croissant && h1 > h2) ||
                        (!croissant && h1 < h2);
                if (mauvaisOrdre) {
                    echanger(i, i + 1);
                    permutation = true;
                }
            }
        } while (permutation);
    }
    private void trierParSuperficie(boolean croissant) {
        boolean permutation;
        int n = pays.length;
        do {
            permutation = false;
            for (int i = 0; i < n - 1; i++) {
                int s1 = pays[i].getSuperficieKm2();
                int s2 = pays[i + 1].getSuperficieKm2();
                boolean mauvaisOrdre = (croissant && s1 > s2) ||
                        (!croissant && s1 < s2);
                if (mauvaisOrdre) {
                    echanger(i, i + 1);
                    permutation = true;
                }
            }
        } while (permutation);
    }
    private void trierParDensite(boolean croissant) {
        boolean permutation;
        int n = pays.length;
        do {
            permutation = false;
            for (int i = 0; i < n - 1; i++) {
                double d1 = pays[i].getDensite();
                double d2 = pays[i + 1].getDensite();
                boolean mauvaisOrdre = (croissant && d1 > d2) ||
                        (!croissant && d1 < d2);
                if (mauvaisOrdre) {
                    echanger(i, i + 1);
                    permutation = true;
                }
            }
        } while (permutation);
    }
    private void echanger(int i, int j) {
        Pays temp = pays[i];
        pays[i] = pays[j];
        pays[j] = temp;
    }
    private static class Pays {

        private String nom;
        private String capitale;
        private long nbHabitants;
        private int superficieKm2;

        public Pays(String nom, String capitale, long nbHabitants, int superficieKm2) {
            setNom(nom);
            setCapitale(capitale);
            setNbHabitants(nbHabitants);
            setSuperficieKm2(superficieKm2);
            setPayslePlusPeuple(PayslePluspeuple);
        }
        public String getNom() {
            return nom;
        }
        public String getPayslePlusPeuple(){
            return PayslePlusPeuple;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }

        public String getCapitale() {
            return capitale;
        }
        public void setCapitale(String capitale) {
            this.capitale = capitale;
        }

        public long getNbHabitants() {
            return nbHabitants;
        }
        public void setNbHabitants(long nbHabitants) {
            this.nbHabitants = nbHabitants;
        }

        public int getSuperficieKm2() {
            return superficieKm2;
        }
        public void setSuperficieKm2(int superficieKm2) {
            this.superficieKm2 = superficieKm2;
        }

        public double getDensite() {
            return (double) getNbHabitants() / getSuperficieKm2();
        }
    }
}
