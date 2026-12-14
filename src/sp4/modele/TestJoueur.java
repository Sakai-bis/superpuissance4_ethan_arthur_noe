/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;


/**
 *
 * @author Surface Pro 7 Plus
 */
public class TestJoueur {
    public static void main(String[] args) {
        Joueur alice = new Joueur("Alice", "rouge");
        System.out.println(alice.getNom() + " / " + alice.getCouleur()
                + " / " + alice.getNombreJetons());

        Jeton j = alice.retirerJetonReserve();
        System.out.println(j.getCouleur() + " / " + alice.getNombreJetons());
    }
}
