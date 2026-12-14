package sp4.modele;

import java.util.Random;

/**
 * Tests de l'avancée du jalon 3, page 14 du sujet.
 */
public class TestJalon3 {

    /** Retire tous les effets du plateau, pour construire une position précise. */
    static void effacerEffets(PlateauDeJeu p) {
        for (int l = 0; l < PlateauDeJeu.NB_LIGNES; l++) {
            for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
                p.getCellule(l, c).retirerTrouNoir();
                p.getCellule(l, c).retirerDesintegrateur();
            }
        }
    }

    /** Affiche le contenu d'une cellule comme la console. */
    static String symbole(CelluleDeGrille cellule) {
        if (cellule.estOccupee()) {
            return cellule.getJeton().getCouleur().equals("rouge") ? "R" : "J";
        }
        return cellule.aTrouNoir() ? "@" : ".";
    }

    public static void main(String[] args) {
        // Compter les trous noirs, avec plusieurs graines
        for (long graine : new long[]{0, 1, 42}) {
            PlateauDeJeu p = new Partie("Alice", "Bob", new Random(graine)).getPlateau();
            int n = 0;
            for (int l = 0; l < PlateauDeJeu.NB_LIGNES; l++) {
                for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
                    if (p.getCellule(l, c).aTrouNoir()) {
                        n++;
                    }
                }
            }
            System.out.println("Graine " + graine + ", trous noirs : " + n + "   (attendu : 5)");
        }

        // Traverser puis déclencher un trou noir
        Partie partie = new Partie("Alice", "Bob", new Random(0));
        PlateauDeJeu p = partie.getPlateau();
        effacerEffets(p);
        p.getCellule(1, 0).placerTrouNoir();
        String[] attendus = {"R / @", "R / ., réserve jaune 23", "R / R, réserve rouge 22"};
        for (int i = 0; i < 3; i++) {
            boolean ok = partie.poserJeton(0);
            System.out.println(ok + " : " + symbole(p.getCellule(0, 0)) + " / " + symbole(p.getCellule(1, 0))
                    + ", réserve rouge " + partie.getJoueur("rouge").getNombreJetons()
                    + ", réserve jaune " + partie.getJoueur("jaune").getNombreJetons()
                    + "   (attendu : true : " + attendus[i] + ")");
        }
    }
}
