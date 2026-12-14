/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.ihm;

/**
 *
 * @author Surface Pro 7 Plus
 */

public class MainGraphique {

    public static void main(String[] args) {
        System.out.println(CelluleGraphique.class.getResource(
                "/images/celluleVide.png") != null);
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu().setVisible(true));
    }
}
    

