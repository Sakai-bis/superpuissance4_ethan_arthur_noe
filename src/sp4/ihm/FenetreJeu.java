/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sp4.ihm;

import java.awt.GridLayout;
import javax.swing.JButton;
import sp4.modele.PlateauDeJeu;
import sp4.modele.Partie;
import sp4.modele.Joueur;
import sp4.modele.CelluleDeGrille;

/**
 *
 * @author Surface Pro 7 Plus
 */
public class FenetreJeu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreJeu.class.getName());

    private Partie partie; // null tant que personne n'a démarré
    private final JButton[] boutonsPose = new JButton[7];
    private final CelluleGraphique[][] cases = new CelluleGraphique[6][7];

    /**
     * Creates new form FenetreJeu
     */
    public FenetreJeu() {
        initComponents();
        panneauJoueurs.setVisible(false);
        panneauPartie.setVisible(false);
        creerColonnes();
        construireGrille(new PlateauDeJeu());
        pack();
    }

    private void creerColonnes() {
        panneauColonnes.setLayout(new GridLayout(1, 7));
        for (int c = 0; c < 7; c++) {
            JButton b = new JButton(String.valueOf(c + 1));
            boutonsPose[c] = b;
            final int colonne = c;
            b.addActionListener(e -> traiterPose(colonne));
            b.setEnabled(false);
            panneauColonnes.add(b);
        }
    }

    private void construireGrille(PlateauDeJeu plateau) {
        panneauGrille.removeAll();
        panneauGrille.setLayout(new GridLayout(6, 7));
        for (int l = 5; l >= 0; l--) {
            for (int c = 0; c < 7; c++) {
                CelluleGraphique b = new CelluleGraphique(
                        plateau.getCellule(l, c), l, c);
                cases[l][c] = b;
                 b.addActionListener(e -> traiterCase(b.getLigne(), b.getColonne()));
                b.setEnabled(false);
                panneauGrille.add(b);
            }
        }
        panneauGrille.revalidate();
        panneauGrille.repaint();
    }
 private String stocks(Joueur j) {
        return j.getNombreJetons() + " jetons / "
                + j.getNombreDesintegrateurs() + " désintégrateur(s)";
    }

    private void rafraichirAffichage() {
        Joueur r = partie.getJoueur("rouge"), j = partie.getJoueur("jaune");
        lblRouge.setText(r.getNom() + " (rouge)");
        lblJaune.setText(j.getNom() + " (jaune)");
        lblStockRouge.setText(stocks(r));
        lblStockJaune.setText(stocks(j));
        if ("victoire".equals(partie.getEtat()))
            lblTour.setText("Victoire de " + partie.getGagnant().getNom());
        else if ("nulle".equals(partie.getEtat()))
            lblTour.setText("Match nul");
        else
            lblTour.setText("Au tour de " + partie.getJoueurCourant().getNom());
        for (CelluleGraphique[] rangee : cases)
            for (CelluleGraphique b : rangee) b.actualiserIcone();
                actualiserCommandes();
    }
     private void traiterPose(int c) {
        String nom = partie.getJoueurCourant().getNom();
        boolean ok = partie.poserJeton(c);
        txtMessage.setText(ok ? nom + " a joué en colonne " + (c + 1)
                : "Pose refusée.");
        rafraichirAffichage();
    }

    private void traiterCase(int l, int c) {
        Joueur joueur = partie.getJoueurCourant();
        CelluleDeGrille cible = partie.getPlateau().getCellule(l, c);
        if (!cible.estOccupee()) return;
        boolean aSoi = joueur.getCouleur().equals(cible.getJeton().getCouleur());
        boolean ok;
        String action;
        if (aSoi) {
            ok = partie.recupererJeton(l, c);
            action = " a récupéré un jeton.";
        } else {
            ok = partie.desintegrerJeton(l, c);
            action = " a désintégré un jeton adverse.";
        }
        txtMessage.setText(ok ? joueur.getNom() + action : "Action refusée.");
        rafraichirAffichage();
    }
     private void actualiserCommandes() {
        boolean enCours = "en cours".equals(partie.getEtat());
        Joueur j = partie.getJoueurCourant();
        PlateauDeJeu p = partie.getPlateau();
        for (int c = 0; c < 7; c++) {
            boolean poser = enCours && j.getNombreJetons() > 0
                    && p.trouverLigneDisponible(c) >= 0;
            boutonsPose[c].setEnabled(poser);
            for (int l = 0; l < 6; l++) {
                CelluleDeGrille cellule = p.getCellule(l, c);
                boolean occupee = cellule.estOccupee();
                boolean aSoi = occupee && j.getCouleur().equals(
                        cellule.getJeton().getCouleur());
                boolean actif = enCours && occupee
                        && (aSoi || j.getNombreDesintegrateurs() > 0);
                CelluleGraphique b = cases[l][c];
                b.setEnabled(actif);
                b.setCursor(java.awt.Cursor.getPredefinedCursor(actif
                        ? java.awt.Cursor.HAND_CURSOR : java.awt.Cursor.DEFAULT_CURSOR));
                String aide = "Ligne " + (l + 1) + ", colonne " + (c + 1);
                if (actif) aide += aSoi ? " : récupérer" : " : désintégrer";
                b.setToolTipText(aide);
            }
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panneauColonnes = new javax.swing.JPanel();
        panneauGrille = new javax.swing.JPanel();
        panneauCreation = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        champRouge = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        champJaune = new javax.swing.JTextField();
        btnDemarrer = new javax.swing.JButton();
        panneauJoueurs = new javax.swing.JPanel();
        lblRouge = new javax.swing.JLabel();
        lblStockRouge = new javax.swing.JLabel();
        lblJaune = new javax.swing.JLabel();
        lblStockJaune = new javax.swing.JLabel();
        panneauPartie = new javax.swing.JPanel();
        lblTour = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMessage = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Super Puissance 4");

        panneauColonnes.setPreferredSize(new java.awt.Dimension(672, 36));

        javax.swing.GroupLayout panneauColonnesLayout = new javax.swing.GroupLayout(panneauColonnes);
        panneauColonnes.setLayout(panneauColonnesLayout);
        panneauColonnesLayout.setHorizontalGroup(
            panneauColonnesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 672, Short.MAX_VALUE)
        );
        panneauColonnesLayout.setVerticalGroup(
            panneauColonnesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panneauGrilleLayout = new javax.swing.GroupLayout(panneauGrille);
        panneauGrille.setLayout(panneauGrilleLayout);
        panneauGrilleLayout.setHorizontalGroup(
            panneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 672, Short.MAX_VALUE)
        );
        panneauGrilleLayout.setVerticalGroup(
            panneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 576, Short.MAX_VALUE)
        );

        panneauCreation.setBackground(new java.awt.Color(255, 255, 255));
        panneauCreation.setBorder(javax.swing.BorderFactory.createTitledBorder("Création"));

        jLabel1.setText("Nom joueur 1");

        jLabel2.setText("Nom joueur 2");

        btnDemarrer.setText("Démarrer la partie");
        btnDemarrer.addActionListener(this::btnDemarrerActionPerformed);

        javax.swing.GroupLayout panneauCreationLayout = new javax.swing.GroupLayout(panneauCreation);
        panneauCreation.setLayout(panneauCreationLayout);
        panneauCreationLayout.setHorizontalGroup(
            panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauCreationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panneauCreationLayout.createSequentialGroup()
                        .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(champRouge, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                            .addComponent(champJaune, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)))
                    .addComponent(btnDemarrer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        panneauCreationLayout.setVerticalGroup(
            panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauCreationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(champRouge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(champJaune, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDemarrer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panneauJoueurs.setBackground(new java.awt.Color(255, 255, 255));
        panneauJoueurs.setBorder(javax.swing.BorderFactory.createTitledBorder("Joueurs"));

        lblRouge.setText("Rouge");

        lblStockRouge.setText("Réserve");

        lblJaune.setText("Jaune");

        lblStockJaune.setText("Réserve");

        javax.swing.GroupLayout panneauJoueursLayout = new javax.swing.GroupLayout(panneauJoueurs);
        panneauJoueurs.setLayout(panneauJoueursLayout);
        panneauJoueursLayout.setHorizontalGroup(
            panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauJoueursLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRouge, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblStockRouge, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblJaune, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblStockJaune, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panneauJoueursLayout.setVerticalGroup(
            panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauJoueursLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblRouge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblStockRouge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJaune, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblStockJaune, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panneauPartie.setBackground(new java.awt.Color(255, 255, 255));
        panneauPartie.setBorder(javax.swing.BorderFactory.createTitledBorder("Partie"));

        lblTour.setText("Tour");

        txtMessage.setEditable(false);
        txtMessage.setColumns(20);
        txtMessage.setLineWrap(true);
        txtMessage.setRows(5);
        txtMessage.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtMessage);

        javax.swing.GroupLayout panneauPartieLayout = new javax.swing.GroupLayout(panneauPartie);
        panneauPartie.setLayout(panneauPartieLayout);
        panneauPartieLayout.setHorizontalGroup(
            panneauPartieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauPartieLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panneauPartieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTour, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panneauPartieLayout.setVerticalGroup(
            panneauPartieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauPartieLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTour, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panneauColonnes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panneauGrille, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panneauCreation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panneauJoueurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panneauPartie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panneauColonnes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panneauGrille, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panneauCreation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panneauJoueurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panneauPartie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDemarrerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDemarrerActionPerformed
        String rouge=champRouge.getText().trim();
String jaune=champJaune.getText().trim();
if(rouge.isEmpty()||jaune.isEmpty()){
javax.swing.JOptionPane.showMessageDialog(this,"Saisissez deux noms.");
return;
}
partie = new Partie(rouge, jaune, new java.util.Random()); 
construireGrille(partie.getPlateau());
champRouge.setEditable(false);
champJaune.setEditable(false);
btnDemarrer.setEnabled(false);
panneauJoueurs.setVisible(true);
panneauPartie.setVisible(true);
txtMessage.setText("La partie commence.");
rafraichirAffichage();
    }//GEN-LAST:event_btnDemarrerActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetreJeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDemarrer;
    private javax.swing.JTextField champJaune;
    private javax.swing.JTextField champRouge;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJaune;
    private javax.swing.JLabel lblRouge;
    private javax.swing.JLabel lblStockJaune;
    private javax.swing.JLabel lblStockRouge;
    private javax.swing.JLabel lblTour;
    private javax.swing.JPanel panneauColonnes;
    private javax.swing.JPanel panneauCreation;
    private javax.swing.JPanel panneauGrille;
    private javax.swing.JPanel panneauJoueurs;
    private javax.swing.JPanel panneauPartie;
    private javax.swing.JTextArea txtMessage;
    // End of variables declaration//GEN-END:variables
}
