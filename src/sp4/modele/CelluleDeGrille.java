/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Surface Pro 7 Plus le boss
 */
public class CelluleDeGrille {

    private Jeton jeton;

    public CelluleDeGrille() {
        jeton = null;
    }

    public Jeton getJeton() {
        return jeton;
    }

    public boolean estOccupee() {
        return jeton != null;
    }

    // sans modificateur : accessible seulement dans sp4.modele
    void placerJeton(Jeton jeton) {
        this.jeton = jeton;
    }
}
    

