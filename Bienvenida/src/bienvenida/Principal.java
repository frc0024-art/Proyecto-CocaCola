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

public class Principal extends JFrame implements ActionListener{
    //componentes:
    private JLabel labelLogo, labelBienvenida, labelTitle, labelNombre, labelApellido,
            labelApellido2, labelDept, labelAnt, labelResultado, labelFooter;
    private JTextField tfNombre, tfApellido, tfApellido2;
    private JTextArea textarea1;
    private JMenuBar mb;
    private JComboBox comboboxdept, comboboxant;
    private JMenu opciones, calcular, acerca, fondo;
    private JMenuItem miCalculo, miRojo, miNegro, miCreador, miSalir,miNuevo;
    private JScrollPane scrollpane;
    String nombreadmin = "";
    
    //constructor:
    public Principal(){
        setLayout(null);
        setTitle("Pantalla Principal");
        //color de fondo
        getContentPane().setBackground(Color.red);
        //imagen de icono:
        setIconImage(new ImageIcon(getClass().getResource("/images/icon.png")).getImage());
        //crear objeto para recuperar y mostrar el nombre:
        Bienvenida ventanaBienvenida = new Bienvenida();
        nombreadmin = ventanaBienvenida.texto;
        
        //diseño de los componentes:
        
        //menu de opciones:barra
        mb = new JMenuBar();
        mb.setBackground(Color.red);
        setJMenuBar(mb);
        //opciones:
        opciones = new JMenu("Opciones");
        opciones.setBackground(Color.red);
        opciones.setFont(new Font("Andale Mono", Font.BOLD, 14));
        opciones.setForeground(Color.white);
        mb.add(opciones);
        //calcular:
        calcular = new JMenu("Calcular");
        calcular.setBackground(Color.red);
        calcular.setFont(new Font("Andale Mono", Font.BOLD, 14));
        calcular.setForeground(Color.white);
        mb.add(calcular);
        //acerca de:
        acerca = new JMenu("Acerca de");
        acerca.setBackground(Color.red);
        acerca.setFont(new Font("Andale Mono", Font.BOLD, 14));
        acerca.setForeground(Color.white);
        mb.add(acerca);
        
        //items de los menus:
        //submenu de fondo:
        fondo = new JMenu("Color de fondo");
        fondo.setFont(new Font("Andale Mono", Font.BOLD, 14));
        fondo.setForeground(Color.red);
        opciones.add(fondo);
        
        
        //calcular:
        miCalculo = new JMenuItem("Vacaciones");
        miCalculo.setForeground(Color.red);
        miCalculo.setFont(new Font("Andale Mono", Font.BOLD, 14));
        calcular.add(miCalculo);
        miCalculo.addActionListener(this);
        //color de fondo:
        miRojo = new JMenuItem("Rojo");
        miRojo.setFont(new Font("Andale Mono", Font.BOLD, 14));
        miRojo.setForeground(Color.red);
        fondo.add(miRojo);
        miRojo.addActionListener(this);
        
        miNegro = new JMenuItem("Negro");
        miNegro.setFont(new Font("Andale Mono", Font.BOLD, 14));
        miNegro.setForeground(Color.black);
        fondo.add(miNegro);
        miNegro.addActionListener(this);
        
        //items restantes:
        
        miNuevo = new JMenuItem("Nuevo");
        miNuevo.setFont(new Font("Andale Mono", Font.BOLD,14));
        miNuevo.setForeground(Color.red);
        opciones.add(miNuevo);
        miNuevo.addActionListener(this);
        
        miCreador = new JMenuItem("Creador");
        miCreador.setFont(new Font("Andale Mono", Font.BOLD,14));
        miCreador.setForeground(Color.red);
        acerca.add(miCreador);
        miCreador.addActionListener(this);
        
        miSalir = new JMenuItem("Salir");
        miSalir.setFont(new Font("Andale Mono", Font.BOLD,14));
        miSalir.setForeground(Color.red);
        opciones.add(miSalir);
        miSalir.addActionListener(this);
        
        //labels:
        //label como imagen:
        ImageIcon imagen = new ImageIcon(getClass().getResource("/images/logo-coca.png"));
        labelLogo= new JLabel(imagen);
        labelLogo.setBounds(5, 5, 250, 100);
        add(labelLogo);
        //label bienvenida:
        labelBienvenida = new JLabel("Bienvenido " + nombreadmin);
        labelBienvenida.setBounds(280, 30, 300, 50);
        labelBienvenida.setFont(new Font("Andale Mono", Font.PLAIN,32));
        labelBienvenida.setForeground(Color.white);
        add(labelBienvenida);
        //label de titulo:
        labelTitle = new JLabel("Datos del trabajador para calcular vacaciones");
        labelTitle.setBounds(45, 140, 900, 25);
        labelTitle.setFont(new Font("Andale Mono", Font.PLAIN, 24));
        labelTitle.setForeground(Color.white);
        add(labelTitle);
        //labels que tienes textfields:
        //label y texftield appelido:
        labelApellido = new JLabel("Pimer apellido");
        labelApellido.setBounds(25, 248, 180, 25);
        labelApellido.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelApellido.setForeground(Color.white);
        add(labelApellido);
        
        tfApellido = new JTextField();
        tfApellido.setBounds(25, 273, 150, 25);
        tfApellido.setBackground(Color.gray);
        tfApellido.setFont(new Font("Andale Mono", Font.BOLD, 14));
        tfApellido.setForeground(Color.white);
        add(tfApellido);
        //label y textfield de nombre:
        labelNombre = new JLabel("Nombre");
        labelNombre.setBounds(25, 188, 180, 25);
        labelNombre.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelNombre.setForeground(Color.white);
        add(labelNombre);
        
        tfNombre = new JTextField();
        tfNombre.setBounds(25, 213, 150, 25);
        tfNombre.setBackground(Color.gray);
        tfNombre.setFont(new Font("Andale Mono", Font.BOLD, 14));
        tfNombre.setForeground(Color.white);
        add(tfNombre);
        
        //label t textfield apellido 2:
        labelApellido2 = new JLabel("Apellido Materno");
        labelApellido2.setBounds(25, 308, 180, 25);
        labelApellido2.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelApellido2.setForeground(Color.white);
        add(labelApellido2);
        
        tfApellido2 = new JTextField();
        tfApellido2.setBounds(25, 334, 150, 25);
        tfApellido2.setBackground(Color.gray);
        tfApellido2.setFont(new Font("Andale Mono", Font.BOLD, 14));
        tfApellido2.setForeground(Color.white);
        add(tfApellido2);
        
        //label y combobox departamento:
        
        labelDept = new JLabel("Selecciona el Departamento: ");
        labelDept.setBounds(220, 188, 180, 25);
        labelDept.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelDept.setForeground(Color.white);
        add(labelDept);
        
        comboboxdept = new JComboBox();
        comboboxdept.setBounds(220, 213, 220, 25);
        comboboxdept.setBackground(Color.gray);
        comboboxdept.setFont(new Font("Andale Mono", Font.BOLD, 14));
        comboboxdept.setForeground(Color.white);
        add(comboboxdept);
        comboboxdept.addItem("");
        comboboxdept.addItem("Atencion al Cliente");
        comboboxdept.addItem("Logistica");
        comboboxdept.addItem("Gerencia");
        
        //lable y combobox de antiguedad:
        
        labelAnt= new JLabel("Indica la Antiguedad: ");
        labelAnt.setBounds(220, 248, 180, 25);
        labelAnt.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelAnt.setForeground(Color.white);
        add(labelAnt);
        
        comboboxant = new JComboBox();
        comboboxant.setBounds(220, 273, 220, 25);
        comboboxant.setBackground(Color.gray);
        comboboxant.setFont(new Font("Andale Mono", Font.BOLD, 14));
        comboboxant.setForeground(Color.white);
        add(comboboxant);
        comboboxant.addItem("");
        comboboxant.addItem("1 año de servicio");
        comboboxant.addItem("2 a 6 años de servicio");
        comboboxant.addItem("7 o mas años de servicio");
        
        //label y textarea del resultado:
        
        labelResultado= new JLabel("Resultado del calculo: ");
        labelResultado.setBounds(220, 307, 180, 25);
        labelResultado.setFont(new Font("Andale Mono", Font.PLAIN, 12));
        labelResultado.setForeground(Color.white);
        add(labelResultado);
        
        textarea1 = new JTextArea();
        textarea1.setEditable(false);
        textarea1.setBackground(Color.gray);
        textarea1.setFont(new Font("Andale Mono", Font.BOLD, 11));
        textarea1.setForeground(Color.white);
        textarea1.setText("\n    Aqui aparece el resultado de las vacaciones. ");
        scrollpane = new JScrollPane(textarea1);
        scrollpane.setBounds(220, 333, 385, 90);
        add(scrollpane);
        
        //label footer:
        labelFooter =  new JLabel("©2024 Coca-Cola Company | Todos los derecho reservados");
        labelFooter.setBounds(135, 445, 500, 30);
        labelFooter.setForeground(Color.white);
        labelFooter.setFont(new Font("Andale Mono", Font.BOLD, 12));
        add(labelFooter);
         }
    
    //eventos:
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==miCalculo){
            String nombre = tfNombre.getText();
            String apellido = tfApellido.getText();
            String apellido2 = tfApellido2.getText();
            String departamento = comboboxdept.getSelectedItem().toString();
            String anti = comboboxant.getSelectedItem().toString();
            if(nombre.equals("")||apellido.equals("")||apellido2.equals("")
                    ||departamento.equals("")||anti.equals("")){
                JOptionPane.showMessageDialog(null,"Debes llenar todos los campos.");
            }
            else{
                if(departamento.equals("Atencion al Cliente")){
                    if(anti.equals("1 año de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 6 dias de vacaciones. ");
                    }
                    if(anti.equals("2 a 6 años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 14 dias de vacaciones. ");
                    }
                    if(anti.equals("7 o mas años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 20 dias de vacaciones. ");
                    }
                }
                if(departamento.equals("Logistica")){
                    if(anti.equals("1 año de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 7 dias de vacaciones. ");
                    }
                    if(anti.equals("2 a 6 años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 15 dias de vacaciones. ");
                    }
                    if(anti.equals("7 o mas años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 22 dias de vacaciones. ");
                    }
                }
                if(departamento.equals("Gerencia")){
                    if(anti.equals("1 año de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 10 dias de vacaciones. ");
                    }
                    if(anti.equals("2 a 6 años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 20 dias de vacaciones. ");
                    }
                    if(anti.equals("7 o mas años de servicio")){
                        textarea1.setText("\n   El tabajador "+ nombre + " "+ apellido + 
                                          "\n   del departamento " + departamento + " con " + anti +
                                          "\n   recibe 30 dias de vacaciones. ");
                    }
                }
                    
            
            }
        }
        if(e.getSource()==miRojo){
            getContentPane().setBackground(Color.red);
            }
        if(e.getSource()==miNegro){
            getContentPane().setBackground(Color.black);
            }
        if(e.getSource()==miNuevo){
            tfNombre.setText("");
            tfApellido.setText("");
            tfApellido2.setText("");
            comboboxdept.setSelectedIndex(0);
            comboboxant.setSelectedIndex(0);
            textarea1.setText("\n    Aqui aparece el resultado de las vacaciones. ");
        }
        if(e.getSource()==miSalir){
        Bienvenida ventanabienvenida = new Bienvenida();
        ventanabienvenida.setBounds(0, 0, 350, 450);
        ventanabienvenida.setVisible(true);
        ventanabienvenida.setResizable(false);
        ventanabienvenida.setLocationRelativeTo(null);
        ventanabienvenida.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
        this.setVisible(false);
        
            
        }
        if(e.getSource()==miCreador){
            JOptionPane.showMessageDialog(null,"Creado por Freider Rubio. 17/12/2024");
        }
    }
    
   //main:
    public static void main(String[] args) {
        Principal ventanaPrincipal = new Principal();
        ventanaPrincipal.setBounds(0, 0, 640, 535);
        ventanaPrincipal.setVisible(true);
        ventanaPrincipal.setResizable(false);
        ventanaPrincipal.setLocationRelativeTo(null);
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    
    
    }




}
