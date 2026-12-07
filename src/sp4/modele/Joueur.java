/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Surface Pro 7 Plus
 */
public class Joueur extends Jeton {
    public String nom;
    public int NombreJetons;


    
    public Joueur(String nom, String couleur){
        this.nom = nom;
        super(couleur);
        this.NombreJetons=24;
    }
        public void setNom(String nom) {
        this.nom = nom;
    }
}
