package sp4.modele;

import java.util.Random;

/**
 * Tests de l'avancée du jalon 5, page 16 du sujet.
 */
public class TestJalon5 {

    public static void main(String[] args) {
        // Les bonus cachés, avec plusieurs graines
        for (long graine : new long[]{0, 1, 42}) {
            PlateauDeJeu p = new Partie("Alice", "Bob", new Random(graine)).getPlateau();
            int trous = 0, bonus = 0, deux = 0, visibles = 0;
            for (int l = 0; l < PlateauDeJeu.NB_LIGNES; l++) {
                for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
                    CelluleDeGrille x = p.getCellule(l, c);
                    if (x.aTrouNoir()) trous++;
                    if (x.aDesintegrateur()) bonus++;
                    if (x.aTrouNoir() && x.aDesintegrateur()) deux++;
                    if (!x.aTrouNoir() && x.aDesintegrateur()) visibles++;
                }
            }
            System.out.println("Graine " + graine + " : " + trous + " trous noirs / " + bonus + " bonus / "
                    + deux + " superpositions / " + visibles + " D visibles   (attendu : 5 / 5 / 2 / 3)");
        }

        // Collecter, refuser, puis désintégrer
        Partie partie = new Partie("Alice", "Bob", new Random(0));
        PlateauDeJeu p = partie.getPlateau();
        TestJalon3.effacerEffets(p);
        p.getCellule(0, 0).placerTrouNoir();
        p.getCellule(0, 0).placerDesintegrateur();
        Joueur rouge = partie.getJoueur("rouge");
        Joueur jaune = partie.getJoueur("jaune");

        partie.poserJeton(0);    // Rouge : trou noir avec bonus
        System.out.println("[0][0] : " + TestJalon3.symbole(p.getCellule(0, 0))
                + ", stock rouge " + rouge.getNombreDesintegrateurs() + "   (attendu : [0][0] : ., stock rouge 1)");
        partie.poserJeton(1);    // Jaune
        boolean essai1 = partie.desintegrerJeton(0, 0);
        boolean essai2 = partie.desintegrerJeton(0, 1);
        System.out.println(essai1 + ", " + essai2 + ", stock rouge " + rouge.getNombreDesintegrateurs()
                + ", [0][1] : " + TestJalon3.symbole(p.getCellule(0, 1))
                + ", réserve jaune " + jaune.getNombreJetons()
                + ", main à " + partie.getJoueurCourant().getCouleur()
                + "   (attendu : false, true, stock rouge 0, [0][1] : ., réserve jaune 23, main à jaune)");
    }
}
