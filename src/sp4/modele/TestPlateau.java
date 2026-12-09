/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Arthur
 */
public class TestPlateau {
     public static void main(String[] args) {
        PlateauDeJeu p = new PlateauDeJeu();

        System.out.println(p.estDansPlateau(0, 0));      // coin bas gauche
        System.out.println(p.estDansPlateau(5, 6));      // coin haut droit
        System.out.println(p.estDansPlateau(6, 0));      // ligne hors limite
        System.out.println(p.estDansPlateau(0, 7));      // colonne hors limite

        System.out.println(p.trouverLigneDisponible(0)); // première ligne libre, colonne 0
    }
    
}


