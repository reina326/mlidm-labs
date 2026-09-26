package mlidm3;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;

public class MLIDM_3 {

    private JFrame frame;
    private JTextArea result;

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    MLIDM_3 window = new MLIDM_3();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public MLIDM_3() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(98, 84, 77));
        frame.setBounds(100, 100, 607, 323);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JTextArea mat = new JTextArea();
        mat.setBackground(new Color(237, 217, 196));
        mat.setBounds(37, 34, 209, 127);
        frame.getContentPane().add(mat);

        result = new JTextArea();
        result.setBackground(new Color(237, 217, 196));
        result.setBounds(268, 34, 293, 127);
        frame.getContentPane().add(result);

        JButton checkButton = new JButton("Проверка функции");
        checkButton.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        checkButton.setBackground(new Color(237, 217, 196));
        checkButton.setHorizontalAlignment(SwingConstants.LEFT);
        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = mat.getText();
                String output = mlidm3.processInput(input);
                result.setText(output);
            }
        });
        checkButton.setForeground(new Color(0, 0, 0));
        checkButton.setBounds(268, 171, 209, 62);
        frame.getContentPane().add(checkButton);
        
        JLabel lblX = new JLabel("X");
        lblX.setForeground(new Color(237, 217, 196));
        lblX.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblX.setBackground(new Color(237, 217, 196));
        lblX.setBounds(10, 100, 34, 14);
        frame.getContentPane().add(lblX);
        
        JLabel lblY = new JLabel("Y");
        lblY.setForeground(new Color(237, 217, 196));
        lblY.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblY.setBackground(new Color(237, 217, 196));
        lblY.setBounds(130, 10, 34, 14);
        frame.getContentPane().add(lblY);
        
        JLabel lblNewLabel_1 = new JLabel("Пример ввода");
        lblNewLabel_1.setForeground(new Color(237, 217, 196));
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_1.setBackground(new Color(237, 217, 196));
        lblNewLabel_1.setBounds(37, 162, 182, 23);
        frame.getContentPane().add(lblNewLabel_1);
        
        JLabel lblNewLabel_2 = new JLabel("0 1 0 0");
        lblNewLabel_2.setForeground(new Color(237, 217, 196));
        lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_2.setBackground(new Color(237, 217, 196));
        lblNewLabel_2.setBounds(37, 195, 182, 14);
        frame.getContentPane().add(lblNewLabel_2);
        
        JLabel lblNewLabel_3 = new JLabel("0 0 0 1");
        lblNewLabel_3.setForeground(new Color(237, 217, 196));
        lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_3.setBackground(new Color(237, 217, 196));
        lblNewLabel_3.setBounds(37, 206, 182, 14);
        frame.getContentPane().add(lblNewLabel_3);
        
        JLabel lblNewLabel_4 = new JLabel("1 0 0 0");
        lblNewLabel_4.setForeground(new Color(237, 217, 196));

        lblNewLabel_4.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_4.setBackground(new Color(237, 217, 196));
        lblNewLabel_4.setBounds(37, 219, 182, 14);
        frame.getContentPane().add(lblNewLabel_4);
        
        JLabel lblNewLabel_5 = new JLabel("Свойства функции:");
        lblNewLabel_5.setForeground(new Color(237, 217, 196));
        lblNewLabel_5.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_5.setBackground(new Color(237, 217, 196));
        lblNewLabel_5.setBounds(268, 10, 182, 14);
        frame.getContentPane().add(lblNewLabel_5);
        
        JLabel lblNewLabel_1_1 = new JLabel("\r\nматрицы множеств:");
        lblNewLabel_1_1.setForeground(new Color(237, 217, 196));
        lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_1_1.setBackground(new Color(237, 217, 196));
        lblNewLabel_1_1.setBounds(37, 171, 182, 29);
        frame.getContentPane().add(lblNewLabel_1_1);
    }
}