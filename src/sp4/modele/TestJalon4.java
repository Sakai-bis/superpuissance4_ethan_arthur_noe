package sp4.modele;

import java.util.Random;
import sp4.console.MainConsole;

/**
 * Tests de l'avancée du jalon 4, page 15 du sujet.
 */
public class TestJalon4 {

    /**
     * Position de gauche de la page 15. Chaque jeton est retiré de la réserve
     * de son propriétaire avant d'être placé. Rouge : 19 en réserve, Jaune : 20.
     */
    static Partie positionDeGauche() {
        Partie partie = new Partie("Alice", "Bob", new Random(0));
        TestJalon3.effacerEffets(partie.getPlateau());
        String[] grille = {          // de la ligne 1 à la ligne 3
            "JJJR",
            "RRRJ",
            "...R"
        };
        for (int l = 0; l < grille.length; l++) {
            for (int c = 0; c < grille[l].length(); c++) {
                char x = grille[l].charAt(c);
                if (x != '.') {
                    Jeton j = partie.getJoueur(x == 'R' ? "rouge" : "jaune").retirerJetonReserve();
                    partie.getPlateau().getCellule(l, c).placerJeton(j);
                }
            }
        }
        return partie;
    }

    public static void main(String[] args) {
        // Deux alignements après un retrait
        Partie partie = positionDeGauche();
        MainConsole.afficherPlateau(partie.getPlateau());
        int avant = partie.getJoueur("rouge").getNombreJetons();
        boolean ok = partie.recupererJeton(0, 3);
        MainConsole.afficherPlateau(partie.getPlateau());
        System.out.println(ok + " / " + partie.getEtat() + " / " + partie.getGagnant().getCouleur()
                + ", réserve rouge " + avant + " -> " + partie.getJoueur("rouge").getNombreJetons()
                + "   (attendu : true / victoire / jaune, réserve rouge 19 -> 20)");

        // Refuser une récupération adverse
        partie = positionDeGauche();
        ok = partie.recupererJeton(0, 0);
        Joueur courant = partie.getJoueurCourant();
        System.out.println(ok + " / " + courant.getCouleur() + " / " + courant.getNombreJetons()
                + ", [0][0] contient " + TestJalon3.symbole(partie.getPlateau().getCellule(0, 0))
                + "   (attendu : false / rouge / 19, [0][0] contient J)");
    }
}
