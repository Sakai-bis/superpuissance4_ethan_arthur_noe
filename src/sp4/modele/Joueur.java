/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;
import java.util.ArrayList; 

/**
 *
 * @author Surface Pro 7 Plus
 */
public class Joueur {
    private final String nom;
    private final String couleur;
    private final ArrayList<Jeton> reserve = new ArrayList<>();
    private int nombreDesintegrateurs;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        nombreDesintegrateurs = 0;
        for (int i = 0; i < 24; i++) {
            reserve.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }
    public String getCouleur() {
        return couleur;
    }
    public int getNombreJetons() {
        return reserve.size();
    }
    Jeton retirerJetonReserve() {
        return reserve.remove(reserve.size() - 1);
    }

    /** La partie a vérifié que le jeton est de la couleur du joueur. */
    void remettreEnReserve(Jeton jeton) {
        reserve.add(jeton);
    }

    public int getNombreDesintegrateurs() {
        return nombreDesintegrateurs;
    }

    void gagnerDesintegrateur() {
        nombreDesintegrateurs++;
    }

    /** La partie a vérifié que le stock est positif. */
    void depenserDesintegrateur() {
        nombreDesintegrateurs--;
    }
}