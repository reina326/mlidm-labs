package mlidm2;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class MLIDM_2 {

    private JFrame frame;
    private JLabel resultLabel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MLIDM_2 window = new MLIDM_2();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public MLIDM_2() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(237, 217, 196));
        frame.setBackground(new Color(255, 255, 255));
        frame.setTitle("Вторая лабораторная работа ");
        frame.setBounds(100, 100, 679, 553);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JTextArea textArea = new JTextArea();
        textArea.setTabSize(6);
        textArea.setForeground(new Color(237, 217, 196));
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        textArea.setBackground(new Color(98, 84, 77));
        textArea.setBounds(151, 10, 504, 106);
        frame.getContentPane().add(textArea);

        JButton btnNewButton = new JButton("<html> Выполнить <br> операции </html>");
        btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnNewButton.setForeground(new Color(0, 0, 0));
        btnNewButton.setBackground(new Color(255, 255, 255));
        btnNewButton.setToolTipText("");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            }
        });
        btnNewButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    mlidm2 operations = new mlidm2(textArea.getText());
                    if (operations.validate()) {
                        resultLabel.setText("<html>Свойства отношения: <br>"
                                + (operations.isReflexive() ? "Отношение рефлексивно.<br>" : "Отношение не рефлексивно.<br>")
                                + (operations.isSymmetric() ? "Отношение симметрично.<br>" : "Отношение не симметрично.<br>")
                                + (operations.isAntisymmetric() ? "Отношение кососимметрично.<br>" : "Отношение не кососимметрично.<br>")
                                + (operations.isTransitive() ? "Отношение транзитивно.<br>" : "Отношение не транзитивно.<br>")
                                + "</html>");
                    } else {
                        resultLabel.setText("Ошибка ввода");
                    }
                } catch (ArrayIndexOutOfBoundsException ex) {
                    resultLabel.setText("Ошибка ввода");
                }
            }
        });
        btnNewButton.setBounds(10, 10, 131, 106);
        frame.getContentPane().add(btnNewButton);
        resultLabel = new JLabel("");
        resultLabel.setForeground(new Color(0, 0, 0));
        resultLabel.setBackground(Color.BLACK);
        resultLabel.setVerticalAlignment(SwingConstants.TOP);
        resultLabel.setToolTipText("");
        resultLabel.setBounds(10, 155, 645, 351);
        frame.getContentPane().add(resultLabel);
        
        JTextArea txtrAb = new JTextArea();
        txtrAb.setBackground(new Color(237, 217, 196));
        txtrAb.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        txtrAb.setText("Пример ввода: a|a b|b c|c a|c a|d b|d c|a d|a b|a c|d d|c d|d b|c");
        txtrAb.setBounds(151, 129, 504, 16);
        frame.getContentPane().add(txtrAb);

    }
}