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
    private ArrayList<Jeton> jetons = new ArrayList<>();

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        for (int i = 0; i < 24; i++) {
            jetons.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }
    public String getCouleur() {
        return couleur;
    }
    public int getNombreJetons() {
        return jetons.size();
    }
    Jeton retirerJetonReserve() {
        return jetons.remove(jetons.size() - 1);
    }

}