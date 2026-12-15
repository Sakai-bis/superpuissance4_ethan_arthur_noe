/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author Surface Pro 7 Plus
 */
public class FabriqueTest {
    public static Partie sansEffets(String rouge, String jaune) {
            Partie p = new Partie(rouge, jaune, new java.util.Random(0));
            for (int l = 0; l < 6; l++)
                for (int c = 0; c < 7; c++) {
                    p.getPlateau().getCellule(l, c).retirerTrouNoir();
                    p.getPlateau().getCellule(l, c).retirerDesintegrateur();
                }
            return p;
        }
}
