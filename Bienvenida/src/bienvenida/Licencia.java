/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bienvenida;

/**
 *
 * @author Davidleohidalgo
 */
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.event.*;

public class Licencia extends JFrame implements ActionListener, ChangeListener{
    //componentes:
    private JLabel label1, label2;
    private JCheckBox check1;
    private JScrollPane scrollpane1;
    private JTextArea textarea1;
    private JButton boton1, boton2;
    String nombre = "";
    
    //constructor:
    
    public Licencia(){
        setTitle("Terminos y Condiciones");
        setLayout(null);
        //imagen de icono:
        setIconImage(new ImageIcon(getClass().getResource("/images/icon.png")).getImage());
        //obtener valor de una variable de otra clase:
        Bienvenida ventanaBienvenida = new Bienvenida();
        nombre = ventanaBienvenida.texto;
        //label 1: titulo
        label1 = new JLabel("Terminos y Condiciones");
        label1.setBounds(215, 5, 200, 30);
        label1.setForeground(Color.black);
        label1.setFont(new Font("Andale Mono", 1, 14));
        add(label1);
        //textarea y scrollpane:
        textarea1 = new JTextArea();
        textarea1.setEditable(false);//para que no se edite el texto
        textarea1.setFont(new Font("Andale Mono", Font.PLAIN, 11));
        textarea1.setText("\n\n          TERMINOS Y CONDICIONES"+
                          "\n\n           A. AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+
                          "\n\n          B.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+
                          "\n\n          C.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+
                          "\n\n          D.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+
                          "\n\n          D.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+                        
                          "\n\n          D.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"+        
                          "\n\n          D.AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");                       
        
                        
        scrollpane1 = new JScrollPane(textarea1);
        scrollpane1.setBounds(10, 40, 575, 200);//coordenadas del scroll pane, ya que es el que contiene el textarea
        add(scrollpane1);
        //checkbox:
        check1 = new JCheckBox("Yo "+ nombre + " acepto");
        check1.setBounds(10, 250, 300, 30);
        check1.addChangeListener(this);
        add(check1);
        //botones:
        boton1 = new JButton("Continuar");
        boton1.setBounds(10, 290, 100, 30);
        boton1.addActionListener(this);
        boton1.setEnabled(false);
        add(boton1);
               
        boton2 = new JButton("No Acepto");
        boton2.setBounds(120, 290, 100, 30);
        boton2.addActionListener(this);
        boton2.setEnabled(true);
        add(boton2);        
        
        //label2: imagen
        ImageIcon imagen = new ImageIcon(getClass().getResource("/images/coca-cola.png"));
        label2 = new JLabel(imagen);
        label2.setBounds(315, 135, 300, 300);
        add(label2);
    
    }
    //eventos:::
    //checbox
    public void stateChanged(ChangeEvent e){
        if(check1.isSelected()== true){
        boton1.setEnabled(true);
        boton2.setEnabled(false);
        }else{
            boton1.setEnabled(false);
            boton2.setEnabled(true);
        }
    
    
    }
    //botones:
    public void actionPerformed(ActionEvent e){
        if(e.getSource()== boton1){
            Principal ventanaPrincipal = new Principal();
        ventanaPrincipal.setBounds(0, 0, 640, 535);
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.setResizable(false);
        ventanaPrincipal.setLocationRelativeTo(null);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(false);
        
        }
        if(e.getSource()==boton2){
            JOptionPane.showMessageDialog(null,"Debe aceptar los terminos y condiciones para continuar.");
        }
    
    
    }
    //main
    public static void main(String[] args) {
        Licencia ventanalicencia = new Licencia();
        ventanalicencia.setBounds(0, 0, 610, 370);
        ventanalicencia.setVisible(true);
        ventanalicencia.setResizable(false);
        ventanalicencia.setLocationRelativeTo(null);
        ventanalicencia.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }

    



}
