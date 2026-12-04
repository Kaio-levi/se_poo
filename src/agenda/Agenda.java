/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agenda;

import formularios.CRUDContato;
import formularios.CRUDEvento;
import formularios.CRUDCompromisso;

/**
 *
 * @author Professor
 */
public class Agenda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        javax.swing.JFrame menu = new javax.swing.JFrame("Menu Principal");
        menu.setSize(320, 220);
        menu.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        menu.setLocationRelativeTo(null);
        menu.setLayout(new java.awt.GridLayout(3, 1, 10, 10));

        javax.swing.JButton btnContatos = new javax.swing.JButton("Gerenciar Contatos");
        javax.swing.JButton btnEventos = new javax.swing.JButton("Gerenciar Locais / Eventos");
        javax.swing.JButton btnCompromissos = new javax.swing.JButton("Gerenciar Compromissos");

        btnContatos.addActionListener(e -> new CRUDContato().setVisible(true));
        btnEventos.addActionListener(e -> new CRUDEvento().setVisible(true));
        btnCompromissos.addActionListener(e -> new CRUDCompromisso().setVisible(true));

        menu.add(btnContatos);
        menu.add(btnEventos);
        menu.add(btnCompromissos);

        menu.setVisible(true);
    }
    
}
