package Interfaz;

import java.awt.event.*;
import javax.swing.*;

public class Interfaz1 extends JFrame implements ActionListener {

    JLabel etiqueta1, etiqueta2, resultado;
    JTextField campo1, campo2;
    JButton botonSumar, botonRestar, botonMultiplicar, botonDividir;

    Operacion1 operacion = new Operacion1();

    // Recibe el nombre del usuario para mostrarlo en el título
    public Interfaz1(String usuario) {
        setTitle("Mini Calculadora  –  Usuario: " + usuario);
        setSize(320, 280);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        etiqueta1 = new JLabel("Número 1:");
        etiqueta1.setBounds(30, 20, 100, 30);
        add(etiqueta1);

        campo1 = new JTextField();
        campo1.setBounds(120, 20, 100, 30);
        add(campo1);

        etiqueta2 = new JLabel("Número 2:");
        etiqueta2.setBounds(30, 60, 100, 30);
        add(etiqueta2);

        campo2 = new JTextField();
        campo2.setBounds(120, 60, 100, 30);
        add(campo2);

        botonSumar = new JButton("+");
        botonSumar.setBounds(20, 110, 60, 30);
        botonSumar.addActionListener(e -> actionPerformed(e));
        add(botonSumar);
        
        botonRestar = new JButton("-");
        botonRestar.setBounds(90, 110, 60, 30);
        botonRestar.addActionListener(e -> actionPerformed(e));
        add(botonRestar);
        
        botonMultiplicar = new JButton("X");
        botonMultiplicar.setBounds(160, 110, 60, 30);
        botonMultiplicar.addActionListener(e -> actionPerformed(e));
        add(botonMultiplicar);
        
        botonDividir = new JButton("÷");
        botonDividir.setBounds(230, 110, 60, 30);
        botonDividir.addActionListener(e -> actionPerformed(e));
        add(botonDividir);

        resultado = new JLabel("Resultado: ");
        resultado.setBounds(30, 160, 250, 30);
        add(resultado);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //try {
            int num1 = Integer.parseInt(campo1.getText());
            int num2 = Integer.parseInt(campo2.getText());
            //int suma = operacion.sumar(num1, num2);
            //resultado.setText("Resultado: " + suma);
            
            if (e.getSource() == botonSumar) {
                resultado.setText("Resultado: " + operacion.sumar(num1, num2));
            } else if (e.getSource() == botonRestar) {
                resultado.setText("Resultado: " + operacion.restar(num1, num2));
            } else if (e.getSource() == botonMultiplicar) {
                resultado.setText("Resultado: " + operacion.multiplicar(num1, num2));
            } else if (e.getSource() == botonDividir) {
                if (num2 == 0) {
                    resultado.setText("Error: No se puede dividir entre 0");
                } else {
                    resultado.setText("Resultado: " + operacion.dividir(num1, num2));
                }
            }
        }
            
            
       // } catch (NumberFormatException ex) {
            //resultado.setText("Ingresa solo números enteros.");
        //}
        
        
    }
