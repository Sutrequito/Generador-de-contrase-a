import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.SecureRandom;

public class Generador {
    public static String contraseñaResul = "";
    public static StringBuilder contraseña = new StringBuilder();
    public static SecureRandom random = new SecureRandom();
    public static void main(String[] args) {

        //ventana
        JFrame frame = new JFrame("Generador de Contraseñas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(null);

        //botoones y checkboxes y campos de texto
        JButton generar = new JButton("Generar");
        generar.setBounds((frame.getWidth() - 100) / 2, frame.getHeight() - 90, 100, 50);
        frame.add(generar);
        JCheckBox mayusculas = new JCheckBox("Mayúsculas");
        mayusculas.setBounds(10, 10, 100, 50);
        frame.add(mayusculas);
        JCheckBox simbolos = new JCheckBox("simbolos");
        simbolos.setBounds(10, 60, 100, 50);
        frame.add(simbolos);
        JCheckBox numeros = new JCheckBox("numeros");
        numeros.setBounds(10, 110, 100, 50);
        frame.add(numeros);
        JTextField longitud = new JTextField(3);    
        longitud.setBounds(10, 160, 100, 50);
        frame.add(longitud);
        JLabel longitudLabel = new JLabel("Longitud");
        longitudLabel.setBounds(120, 160, 100, 50);
        frame.add(longitudLabel);
        JLabel contraseña = new JLabel("Contraseña: " + contraseñaResul);
        contraseña.setBounds(110, 110, 250, 50);
        JButton copiar = new JButton("Copiar");
        int labelX = contraseña.getX();
        int labelY = contraseña.getY();
        int labelWidth = contraseña.getPreferredSize().width;
        copiar.setBounds(labelX + labelWidth + 10, labelY, 90, 40);
        frame.add(copiar);

        frame.add(contraseña);

        frame.setVisible(true);

        //eventos
        generar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String longitudText = longitud.getText().trim();
                if (longitudText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "La longitud no puede estar vacía");
                    return;
                }
                if (!longitudText.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "La longitud solo debe contener números");
                    return;
                }
           
                
                contraseñaResul = generarContraseña(longitudText, mayusculas.isSelected(), simbolos.isSelected(), numeros.isSelected());
                // Aumenta el tamaño del JLabel para mostrar la contraseña completa
                    contraseña.setText("Contraseña: " + contraseñaResul);
                    int labelX = contraseña.getX();
                    int labelY = contraseña.getY();
                    int labelWidth = contraseña.getPreferredSize().width;
                    copiar.setBounds(labelX + labelWidth + 10, labelY, 90, 40);

            }
        });
        copiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(contraseñaResul), null);
            }
        });
    }
    public static String generarContraseña(String longitud, boolean mayusculas, boolean simbolos, boolean numeros) {
        int Longitud1 = Integer.parseInt(longitud);
        contraseña.setLength(0); // borra el contenido anterior
        if (Longitud1 < 8 || Longitud1 > 16) {
            JOptionPane.showMessageDialog(null, "La longitud debe estar entre 8 y 16");
            return "";
        }
        String caracteres = "abcdefghijklmnopqrstuvwxyz";
        if (mayusculas) {
            caracteres += "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        }
        if (simbolos) {
            caracteres += "!@#$%^&*()";
        }
        if (numeros) {
            caracteres += "0123456789";
        }
        for (int i = 0; i < Longitud1; i++) {
            int indice =  random.nextInt(caracteres.length());
            contraseña.append(caracteres.charAt(indice));
        }
        return contraseña.toString();
    }
}