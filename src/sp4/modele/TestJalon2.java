package sp4.modele;

import java.util.Random;
import sp4.console.MainConsole;

/**
 * Tests de l'avancée du jalon 2, pages 12 et 13 du sujet.
 * Le test « Refuser puis accepter une saisie » se fait au clavier :
 * lancer MainConsole avec l'argument 0, puis saisir a, 0, 1.
 */
public class TestJalon2 {

    public static void main(String[] args) {
        // Tester une diagonale avant de jouer (p. 12)
        PlateauDeJeu p = new PlateauDeJeu();
        for (int i = 0; i < 3; i++) {
            p.getCellule(i, i).placerJeton(new Jeton("rouge"));
        }
        System.out.print(p.aAlignement("rouge") + ", ");
        p.getCellule(3, 3).placerJeton(new Jeton("rouge"));
        System.out.println(p.aAlignement("rouge") + ", jaune " + p.aAlignement("jaune")
                + "   (attendu : false, true, jaune false)");

        // Gagner verticalement (p. 13) : colonnes publiques 1, 2, 1, 2, 1, 2, 1
        Partie partie = new Partie("Alice", "Bob", new Random(0));
        TestJalon3.effacerEffets(partie.getPlateau());   // depuis le jalon 3
        for (int colonne : new int[]{0, 1, 0, 1, 0, 1, 0}) {
            partie.poserJeton(colonne);
        }
        MainConsole.afficherPlateau(partie.getPlateau());
        System.out.println(partie.getEtat() + " / " + partie.getGagnant().getCouleur()
                + ", poserJeton(2) : " + partie.poserJeton(2)
                + "   (attendu : victoire / rouge, false)");

        // Reconnaître le match nul (p. 13)
        partie = new Partie("Alice", "Bob", new Random(0));
        TestJalon3.effacerEffets(partie.getPlateau());
        String[] grille = {          // de la ligne 6 à la ligne 1
            "JJRRJJR",
            "RRJJRRJ",
            "JJRRJJR",
            "RRJJRRJ",
            "JJRRJJR",
            "RRJJRRJ"
        };
        for (int l = 0; l < 6; l++) {
            for (int c = 0; c < 7; c++) {
                if (l == 5 && c == 6) {
                    continue;        // case supérieure droite laissée vide
                }
                String couleur = grille[5 - l].charAt(c) == 'R' ? "rouge" : "jaune";
                Jeton j = partie.getJoueur(couleur).retirerJetonReserve();
                partie.getPlateau().getCellule(l, c).placerJeton(j);
            }
        }
        partie.poserJeton(6);
        MainConsole.afficherPlateau(partie.getPlateau());
        System.out.println(partie.getEtat() + " / " + partie.getGagnant()
                + "   (attendu au jalon 2 : nulle / null. Depuis le jalon 4 : en cours / null,"
                + " car Jaune peut encore récupérer un jeton, cf. p. 2)");
    }
}
