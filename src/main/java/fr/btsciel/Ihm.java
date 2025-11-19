package fr.btsciel;

import clavier.In;

public class Ihm {
    public static void main(String[] args) {
        String ANSI_RED_BOLD = "\u001B[31;1m";
        String ANSI_GREEN = "\u001B[32m";
        String ANSI_YELLOW = "\u001B[33m";
        String ANSI_BLUE = "\u001B[34m";
        String ANSI_PURPLE = "\u001B[35;1m";
        String ANSI_CYAN = "\u001B[36m";
        String ANSI_RESET = "\u001B[0m";

        GestionUE ue = new GestionUE();

        int choix;
        do {
            System.out.println(ANSI_CYAN + "\n=== MENU UNION EUROPEENNE ===" + ANSI_RESET);
            System.out.println(ANSI_RED_BOLD + "1 : Lister par NOM ");
            System.out.println(ANSI_GREEN + "2 : Lister par CAPITALE ");
            System.out.println(ANSI_PURPLE + "3 : Lister par NOMBRE D'HABITANTS");
            System.out.println(ANSI_BLUE + "4 : Lister par SUPERFICIE");
            System.out.println(ANSI_YELLOW + "5 : Lister par DENSITE" + ANSI_RESET);
            System.out.println("0 : Quitter");
            System.out.print("\nVotre choix : ");

            choix = In.readInteger();

            switch (choix) {
                case 1:
                    System.out.println(ANSI_RED_BOLD + "Voici les pays par ordre croissant du nom : " + ANSI_RESET);
                    ue.listerParNom();
                    break;

                case 2:
                    System.out.println(ANSI_GREEN + "Voici les pays par ordre croissant de la capitale : " + ANSI_RESET);
                    ue.listerParCapitale();
                    break;

                case 3:
                    System.out.println(ANSI_PURPLE + "Voici les pays par ordre croissant du nombre d'habitants : " + ANSI_RESET);
                    ue.listerParHabitants();
                    break;

                case 4:
                    System.out.println(ANSI_BLUE + "Voici les pays par ordre croissant de la superficie : "+ANSI_RESET);
                    ue.listerParSuperficie();
                    break;

                case 5:
                    System.out.println(ANSI_YELLOW + "Voici les pays par ordre croissant de la densite : "+ANSI_RESET);
                    ue.listerParDensite();
                    break;

                case 0:
                    System.out.println("\nAu revoir !");
                    break;


                default:
                    System.out.println("\nChoix invalide, recommence.");
            }


        } while (choix != 0);
    }
}
