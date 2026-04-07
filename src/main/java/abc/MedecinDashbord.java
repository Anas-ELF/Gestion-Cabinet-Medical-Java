/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abc;

/**
 *
 * @author redaa
 */
public class MedecinDashbord extends javax.swing.JFrame {
    public MedecinDashbord() {
        setTitle("Tableau de bord - Médecin");
        setSize(830, 373);
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new java.awt.BorderLayout());
        
        javax.swing.JLabel label = new javax.swing.JLabel("Tableau de bord - Espace Médecin", javax.swing.SwingConstants.CENTER);
        label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        add(label, java.awt.BorderLayout.CENTER);
        
        javax.swing.JPanel bottomPanel = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 20));
        javax.swing.JButton btnBilan = new javax.swing.JButton("Gérer les Bilans");
        javax.swing.JButton btnLogout = new javax.swing.JButton("Déconnexion");
        
        btnBilan.addActionListener(evt -> {
            new Bilan().setVisible(true);
            this.dispose();
        });
        
        btnLogout.addActionListener(evt -> {
            new LoginForm().setVisible(true);
            this.dispose();
        });
        
        bottomPanel.add(btnBilan);
        bottomPanel.add(btnLogout);
        add(bottomPanel, java.awt.BorderLayout.SOUTH);
    }
}
