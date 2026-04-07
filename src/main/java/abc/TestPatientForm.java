/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abc;


import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import DAO.PatientDAO;
import Entites.Patient;

public class TestPatientForm extends JFrame {
    public TestPatientForm() {
        setTitle("Ajouter Patient");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField tfNom = new JTextField(15);
        JTextField tfPrenom = new JTextField(15);
        JTextField tfDate = new JTextField("2000-01-01", 15);
        JButton btnSave = new JButton("Enregistrer");

        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("Nom:")); panel.add(tfNom);
        panel.add(new JLabel("Prénom:")); panel.add(tfPrenom);
        panel.add(new JLabel("Date Naissance (yyyy-mm-dd):")); panel.add(tfDate);
        panel.add(new JLabel()); panel.add(btnSave);

        add(panel);

        btnSave.addActionListener(e -> {
            try {
                Patient p = new Patient();
                p.setNom(tfNom.getText());
                p.setPrenom(tfPrenom.getText());
                p.setDateNaissance(java.sql.Date.valueOf(tfDate.getText()));
                new PatientDAO().save(p);
                JOptionPane.showMessageDialog(this, "Patient enregistré !");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur: " + ex.getMessage());
            }
        });
    }

    public static void main(String[] args) {
        new TestPatientForm().setVisible(true);
    }
}