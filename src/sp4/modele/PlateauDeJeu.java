/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Surface Pro 7 Plus
 */
public class PlateauDeJeu {
     public static final int NB_LIGNES = 6;
    public static final int NB_COLONNES = 7;

    private final CelluleDeGrille[][] cellules;

    public PlateauDeJeu() {
        cellules = new CelluleDeGrille[NB_LIGNES][NB_COLONNES];
        for (int L = 0; L < NB_LIGNES; L+=1) {
            for (int c = 0; c < NB_COLONNES; c+=1) {
                cellules[L][c] = new CelluleDeGrille();  
            }
        }
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < NB_LIGNES
            && colonne >= 0 && colonne < NB_COLONNES;
    }

    public CelluleDeGrille getCellule(int ligne, int colonne) {
        return cellules[ligne][colonne];
    }

    public int trouverLigneDisponible(int colonne) {
        for (int L = 0; L < NB_LIGNES; L+=1) {      
            if (!cellules[L][colonne].estOccupee()) {
                return L;
            }
        }
        return -1;
    }

    /**
     * Retire le jeton de la cible occupée, puis fait descendre d'une ligne
     * chaque jeton du dessus. Seules les références aux jetons bougent :
     * les cellules et leurs effets restent en place.
     */
    Jeton retirerJetonEtTasser(int ligne, int colonne) {
        Jeton retire = cellules[ligne][colonne].retirerJeton();
        for (int L = ligne; L + 1 < NB_LIGNES && cellules[L + 1][colonne].estOccupee(); L++) {
            cellules[L][colonne].placerJeton(cellules[L + 1][colonne].retirerJeton());
        }
        return retire;
    }

    
public boolean aAlignement(String couleur) {

    int[][] directions = {
        {0, 1},   // horizontal
        {1, 0},   // vertical
        {1, 1},   // diagonale montante
        {1, -1}   // diagonale descendante
    };

    for (int ligne = 0; ligne < NB_LIGNES; ligne++) {

        for (int colonne = 0; colonne < NB_COLONNES; colonne++) {

            CelluleDeGrille cellule = cellules[ligne][colonne];

            if (!cellule.estOccupee()) {
                continue;
            }

            if (!cellule.getJeton().getCouleur().equals(couleur)) {
                continue;
            }

            for (int[] direction : directions) {

                int compteur = 1;

                int l = ligne + direction[0];
                int c = colonne + direction[1];

                while (estDansPlateau(l, c)
                        && cellules[l][c].estOccupee()
                        && cellules[l][c].getJeton().getCouleur().equals(couleur)) {

                    compteur++;

                    if (compteur >= 4) {
                        return true;
                    }

                    l += direction[0];
                    c += direction[1];
                }
            }
        }
    }

    return false;
}
}