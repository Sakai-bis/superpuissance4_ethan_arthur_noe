package sp4.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Partie {
    private final Joueur[] joueurs = new Joueur[2];
    private final PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat; 

    public Partie(String nomRouge, String nomJaune, Random hasard) {
        plateau = new PlateauDeJeu();
        joueurs[0] = new Joueur(nomRouge, "rouge");
        joueurs[1] = new Joueur(nomJaune, "jaune");
        joueurCourant = hasard.nextBoolean() ? joueurs[0] : joueurs[1];
        gagnant = null;
        etat = "en cours";
        placerEffets(hasard);
    }

    /** Numérote les 42 positions, les mélange et place un trou noir sur les cinq premières. */
    private void placerEffets(Random hasard) {
        ArrayList<Integer> positions = new ArrayList<>();
        for (int i = 0; i < PlateauDeJeu.NB_LIGNES * PlateauDeJeu.NB_COLONNES; i++) {
            positions.add(i);
        }
        Collections.shuffle(positions, hasard);
        for (int k = 0; k < 5; k++) {
            cellule(positions.get(k)).placerTrouNoir();
        }
    }

    /** Position numérotée : quotient par 7 = ligne, reste = colonne. */
    private CelluleDeGrille cellule(int position) {
        return plateau.getCellule(position / PlateauDeJeu.NB_COLONNES, position % PlateauDeJeu.NB_COLONNES);
    }

    public PlateauDeJeu getPlateau() { return plateau; }

    public Joueur getJoueurCourant() { return joueurCourant; }

    public Joueur getJoueur(String couleur) {
        if ("rouge".equals(couleur)) return joueurs[0];
        if ("jaune".equals(couleur)) return joueurs[1];
        return null;
    }

    public String getEtat() { return etat; }

    public Joueur getGagnant() { return gagnant; }

    public boolean poserJeton(int colonne) {
        if (!"en cours".equals(etat)) return false;
        if (!plateau.estDansPlateau(0, colonne)) return false;
        if (joueurCourant.getNombreJetons() == 0) return false;
        int ligne = plateau.trouverLigneDisponible(colonne);
        if (ligne < 0) return false;

        Jeton jeton = joueurCourant.retirerJetonReserve();
        CelluleDeGrille arrivee = plateau.getCellule(ligne, colonne);
        if (arrivee.aTrouNoir()) {
            arrivee.retirerTrouNoir();       // le jeton est absorbé, on l'écarte
        } else {
            arrivee.placerJeton(jeton);
        }
        terminerTour();
        return true;
    }

    private Joueur adversaire(Joueur j) {
        return j == joueurs[0] ? joueurs[1] : joueurs[0];
    }

    /** Arbitre les alignements, puis change de joueur et vérifie le blocage. */
    private void terminerTour() {
        boolean rouge = plateau.aAlignement("rouge");
        boolean jaune = plateau.aAlignement("jaune");
        if (rouge || jaune) {
            if (rouge && jaune) {
                gagnant = adversaire(joueurCourant);        // l'auteur du coup perd
            } else {
                gagnant = getJoueur(rouge ? "rouge" : "jaune");
            }
            etat = "victoire";
            return;
        }
        joueurCourant = adversaire(joueurCourant);
        if (!peutJouer(joueurCourant)) {
            etat = "nulle";
        }
    }

    private boolean peutJouer(Joueur joueur) {
        if (joueur.getNombreJetons() == 0) return false;
        for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
            if (plateau.trouverLigneDisponible(c) >= 0) return true;
        }
        return false;
    }
}