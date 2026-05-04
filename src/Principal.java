/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import javax.swing.JOptionPane;

/**
 *
 * @author Julia
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int [] numeros = new int[20];
        int soma = 0;
        double media;

        for (int i = 0; i < 20; i++) {
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o número da posição " + (i+1)));
            soma += numeros[i];
        }
        
        media= soma/20;
        
        JOptionPane.showMessageDialog(null, "A soma de todos os número inseridos é " + soma);
        
        JOptionPane.showMessageDialog(null, "A média aritmética de todos os número inseridos é " + media);
    }

}
