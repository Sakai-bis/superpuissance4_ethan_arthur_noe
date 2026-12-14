package sp4.modele;

import sp4.console.MainConsole;

/**
 * Tests de l'avancée du jalon 1, page 11 du sujet.
 * Les tests de la page 10 sont dans TestJoueur et TestPlateau.
 */
public class TestJalon1 {

    public static void main(String[] args) {
        PlateauDeJeu p = new PlateauDeJeu();
        Joueur rouge = new Joueur("Alice", "rouge");
        Joueur jaune = new Joueur("Bob", "jaune");

        // Du plateau vide au premier empilement
        MainConsole.afficherPlateau(p);
        p.getCellule(p.trouverLigneDisponible(0), 0).placerJeton(rouge.retirerJetonReserve());
        p.getCellule(p.trouverLigneDisponible(0), 0).placerJeton(jaune.retirerJetonReserve());
        System.out.println();
        MainConsole.afficherPlateau(p);
        System.out.println("Attendu : J juste au-dessus de R en colonne 1");

        // Une colonne pleine
        for (int i = 0; i < 4; i++) {
            Joueur j = (i % 2 == 0) ? rouge : jaune;
            p.getCellule(p.trouverLigneDisponible(0), 0).placerJeton(j.retirerJetonReserve());
        }
        System.out.println("Colonne 0 : " + p.trouverLigneDisponible(0)
                + " et Colonne 1 : " + p.trouverLigneDisponible(1)
                + "   (attendu : -1 et 0)");
    }
}
