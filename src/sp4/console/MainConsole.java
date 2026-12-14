package sp4.console;

import java.util.Random;
import java.util.Scanner;
import sp4.modele.CelluleDeGrille;
import sp4.modele.Joueur;
import sp4.modele.Partie;
import sp4.modele.PlateauDeJeu;

/**
 * Partie de Super Puissance 4 au clavier.
 * Lancement : sans argument pour une partie normale, avec une graine
 * (ex. 0) pour rejouer un tirage précis dans les tests du sujet.
 */
public class MainConsole {

    public static void afficherPlateau(PlateauDeJeu plateau) {
        for (int ligne = PlateauDeJeu.NB_LIGNES - 1; ligne >= 0; ligne--) {
            System.out.print((ligne + 1) + " ");
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);
                if (cellule.estOccupee()) {
                    System.out.print(cellule.getJeton().getCouleur().equals("rouge") ? "R " : "J ");
                } else if (cellule.aTrouNoir()) {
                    System.out.print("@ ");          // priorité sur un bonus caché
                } else if (cellule.aDesintegrateur()) {
                    System.out.print("D ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println("  1 2 3 4 5 6 7");
    }

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        System.out.print("Nom du joueur rouge : ");
        String nomRouge = clavier.nextLine();
        System.out.print("Nom du joueur jaune : ");
        String nomJaune = clavier.nextLine();
        Random hasard = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();
        Partie partie = new Partie(nomRouge, nomJaune, hasard);

        while (partie.getEtat().equals("en cours")) {
            afficherPlateau(partie.getPlateau());
            afficherSituation(partie);
            boolean bonus = partie.getJoueurCourant().getNombreDesintegrateurs() > 0;
            int action = bonus
                    ? lireEntier(clavier, "Action (1 = poser, 2 = récupérer, 3 = désintégrer) : ", 1, 3)
                    : lireEntier(clavier, "Action (1 = poser, 2 = récupérer) : ", 1, 2);
            boolean accepte;
            if (action == 1) {
                accepte = poser(clavier, partie);
            } else {
                int ligne = lireEntier(clavier, "Ligne (1 à 6) : ", 1, PlateauDeJeu.NB_LIGNES) - 1;
                int colonne = lireEntier(clavier, "Colonne (1 à 7) : ", 1, PlateauDeJeu.NB_COLONNES) - 1;
                accepte = action == 2
                        ? partie.recupererJeton(ligne, colonne)
                        : partie.desintegrerJeton(ligne, colonne);
            }
            if (!accepte) {
                System.out.println("Coup refusé, rejouez.");
            }
        }

        afficherPlateau(partie.getPlateau());
        if (partie.getEtat().equals("victoire")) {
            Joueur g = partie.getGagnant();
            System.out.println("Victoire de " + g.getNom() + " (" + g.getCouleur() + ") !");
        } else {
            System.out.println("Match nul.");
        }
    }

    /** Demande une colonne et pose. Annonce une absorption par un trou noir. */
    private static boolean poser(Scanner clavier, Partie partie) {
        int colonne = lireEntier(clavier, "Colonne (1 à 7) : ", 1, PlateauDeJeu.NB_COLONNES) - 1;
        // On mémorise la cellule d'arrivée avant l'appel
        PlateauDeJeu plateau = partie.getPlateau();
        int ligne = plateau.trouverLigneDisponible(colonne);
        boolean trouNoir = ligne >= 0 && plateau.getCellule(ligne, colonne).aTrouNoir();
        boolean bonus = ligne >= 0 && plateau.getCellule(ligne, colonne).aDesintegrateur();
        boolean accepte = partie.poserJeton(colonne);
        if (accepte && trouNoir) {
            System.out.println("Le jeton est tombé dans un trou noir !");
        }
        if (accepte && bonus) {
            System.out.println("Désintégrateur ramassé !");
        }
        return accepte;
    }

    private static void afficherSituation(Partie partie) {
        Joueur j = partie.getJoueurCourant();
        Joueur rouge = partie.getJoueur("rouge");
        Joueur jaune = partie.getJoueur("jaune");
        System.out.println("Rouge (" + rouge.getNom() + ") : " + rouge.getNombreJetons() + " jetons, "
                + rouge.getNombreDesintegrateurs() + " désintégrateur(s). Jaune (" + jaune.getNom() + ") : "
                + jaune.getNombreJetons() + " jetons, " + jaune.getNombreDesintegrateurs() + " désintégrateur(s).");
        System.out.println("À " + j.getNom() + " (" + j.getCouleur() + ") de jouer.");
    }

    /** Redemande tant que la saisie n'est pas un entier entre min et max. */
    private static int lireEntier(Scanner clavier, String question, int min, int max) {
        while (true) {
            System.out.print(question);
            String saisie = clavier.nextLine().trim();
            try {
                int n = Integer.parseInt(saisie);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // saisie illisible : on redemande
            }
            System.out.println("Saisie refusée : entrez un entier entre " + min + " et " + max + ".");
        }
    }
}
