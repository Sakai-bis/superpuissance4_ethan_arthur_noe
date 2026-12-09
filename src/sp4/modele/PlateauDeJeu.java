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
        for (int L = 0; L < NB_LIGNES; L=+1) {
            for (int c = 0; c < NB_COLONNES; c=+1) {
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
        for (int l = 0; l < NB_LIGNES; l++) {      
            if (!cellules[l][colonne].estOccupee()) {
                return l;
            }
        }
        return -1;                                
    }
}
    
