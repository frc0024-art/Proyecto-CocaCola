/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bienvenida;

/**
 *
 * @author Davidleohidalgo
 */
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Bienvenida extends JFrame implements ActionListener{
    
    //componentes:
    private JTextField textfield1;
    private JLabel label1, label2, label3, label4;
    private JButton boton1;
    public static String texto = "";//con public static le damos permiso a las otras clases para que accedan a esta variable
    
    
    //constructor:
    public Bienvenida(){
        
        setTitle("Bienvenido");
        setLayout(null);
        //color de fondo
        getContentPane().setBackground(Color.red);
        //agregar imagen como icono en la ventana:
        setIconImage(new ImageIcon(getClass().getResource("/images/icon.png")).getImage());

        //imagen como label:
        ImageIcon imagen = new ImageIcon(getClass().getResource("/images/logo-coca.png"));
        label1 = new JLabel(imagen);
        label1.setBounds(25, 15, 300, 150);
        add(label1);

        //labels restantes con fuentes y tamaños:
        label2= new JLabel("Sistema de Control Vacacional");
        label2.setBounds(35, 135, 300, 30);
        add(label2);
        label2.setFont(new Font("Andale Mono", 3, 18));
        label2.setForeground(Color.white);
        
        label3= new JLabel("Ingresa tu nombre");
        label3.setBounds(45, 212, 200, 30);
        add(label3);
        label3.setFont(new Font("Andale Mono", 1, 12));
        label3.setForeground(Color.white);
        
        label4= new JLabel("©2024 Coca-Cola Company");
        label4.setBounds(85, 375, 300, 30);
        add(label4);
        label4.setFont(new Font("Andale Mono", 1, 12));
        label4.setForeground(Color.white);        
        
        //componente textfield:
        textfield1 = new JTextField();
        textfield1.setBounds(45, 240, 255, 25);
        textfield1.setBackground(Color.gray);
        textfield1.setFont(new Font("Andale Mono", Font.BOLD, 15));
        textfield1.setForeground(Color.white);
        add(textfield1);
        
        //boton:
        boton1 = new JButton("Ingresar");
        boton1.setBounds(125, 280, 100, 30);
        boton1.setBackground(Color.white);
        boton1.setForeground(Color.red);
        boton1.setFont(new Font("Andale Mono", 1, 14));
        boton1.addActionListener(this);
        add(boton1);
        
    }
    //programar evento:
    
    public void actionPerformed (ActionEvent e){
        if(e.getSource()==boton1){
            //instrucciones
            texto = textfield1.getText().trim();
            if(texto.equals("")){
                JOptionPane.showMessageDialog(null,"Debes ingresar tu nombe");
            
            }else{
                //llevar a la segunda interfaz":
                Licencia ventanalicencia = new Licencia();
                ventanalicencia.setBounds(0, 0, 610, 370);
                ventanalicencia.setVisible(true);
                ventanalicencia.setResizable(false);
                ventanalicencia.setLocationRelativeTo(null);
                ventanalicencia.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setVisible(false);
            }
        
        }    
    }
    public static void main(String[] args) {
       Bienvenida ventanabienvenida = new Bienvenida();
       ventanabienvenida.setBounds(0, 0, 350, 450);
       ventanabienvenida.setVisible(true);
       ventanabienvenida.setResizable(false);
       ventanabienvenida.setLocationRelativeTo(null);
       ventanabienvenida.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
       
    }
    
}
