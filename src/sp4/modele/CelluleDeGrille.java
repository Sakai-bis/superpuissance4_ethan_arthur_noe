/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Surface Pro 7 Plus
 */
public class CelluleDeGrille {

    private Jeton jeton;
    private boolean trouNoir;
    private boolean desintegrateur;

    public CelluleDeGrille() {
        jeton = null;
        trouNoir = false;
        desintegrateur = false;
    }

    public Jeton getJeton() {
        return jeton;
    }

    public boolean estOccupee() {
        return jeton != null;
    }

    void placerJeton(Jeton jeton) {
        this.jeton = jeton;
    }

    /** Libère la cellule occupée et renvoie le jeton qui s'y trouvait. */
    Jeton retirerJeton() {
        Jeton retire = jeton;
        jeton = null;
        return retire;
    }

    public boolean aTrouNoir() {
        return trouNoir;
    }

    void placerTrouNoir() {
        trouNoir = true;
    }

    void retirerTrouNoir() {
        trouNoir = false;
    }

    /** Vrai si un bonus est présent, y compris caché derrière un trou noir. */
    public boolean aDesintegrateur() {
        return desintegrateur;
    }

    void placerDesintegrateur() {
        desintegrateur = true;
    }

    void retirerDesintegrateur() {
        desintegrateur = false;
    }
}
