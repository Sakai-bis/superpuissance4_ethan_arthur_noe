/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.console;

import sp4.modele.PlateauDeJeu;
import sp4.modele.CelluleDeGrille;
public class MainConsole {
   
    


    public static void afficherPlateau(PlateauDeJeu plateau) {

        for (int ligne = 5; ligne >= 0; ligne--) {

            System.out.print((ligne + 1) + " ");

            for (int colonne = 0; colonne < 7; colonne++) {

                CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);

                if (cellule.estOccupee()) {

                    if (cellule.getJeton().getCouleur().equals("rouge")) {
                        System.out.print("R ");
                    } else {
                        System.out.print("J ");
                    }

                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }

        System.out.println("  1 2 3 4 5 6 7");
    }

    public static void main(String[] args) {

        PlateauDeJeu plateau = new PlateauDeJeu();

        afficherPlateau(plateau);
    }
}
    

