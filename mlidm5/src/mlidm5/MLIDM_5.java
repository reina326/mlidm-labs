package mlidm5;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class MLIDM_5 {

    private JFrame frame;
    private JTextArea matrixArea;
    private JTextArea powersArea;
    private JTextArea resultArea;

    /**
     * Запуск приложения.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MLIDM_5 window = new MLIDM_5();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /*
     * Создание приложения.
     */
    public MLIDM_5() {
        initialize();
    }

    /**
     * Инициализация содержимого фрейма.
     */
    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(98, 84, 77));
        frame.setBounds(100, 100, 419, 556);  // увеличил ширину окна
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblAdjacencyMatrix = new JLabel("Матрица смежности:");
        lblAdjacencyMatrix.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix.setBounds(30, 10, 150, 20);
        frame.getContentPane().add(lblAdjacencyMatrix);

        matrixArea = new JTextArea();
        matrixArea.setBackground(new Color(237, 217, 196));
        matrixArea.setBounds(30, 40, 156, 142);
        frame.getContentPane().add(matrixArea);

        JLabel lblPowers = new JLabel("Степени матрицы:");
        lblPowers.setForeground(new Color(237, 217, 196));
        lblPowers.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblPowers.setBounds(220, 10, 150, 20);
        frame.getContentPane().add(lblPowers);

        powersArea = new JTextArea();
        powersArea.setBackground(new Color(237, 217, 196));
        powersArea.setBounds(220, 40, 156, 325);
        frame.getContentPane().add(powersArea);

        JLabel lblResult = new JLabel("Матрица достижимости:");
        lblResult.setForeground(new Color(237, 217, 196));
        lblResult.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblResult.setBounds(30, 192, 156, 20);
        frame.getContentPane().add(lblResult);

        resultArea = new JTextArea();
        resultArea.setBackground(new Color(237, 217, 196));
        resultArea.setBounds(30, 223, 156, 142);
        frame.getContentPane().add(resultArea);

        JButton btnCalculate = new JButton("Найти матрицу достижимости");
        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                findReachabilityMatrix();
            }
        });
        btnCalculate.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnCalculate.setBounds(30, 481, 346, 30);
        frame.getContentPane().add(btnCalculate);

        JLabel lblAdjacencyMatrix_1 = new JLabel("Пример ввода:");
        lblAdjacencyMatrix_1.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix_1.setBounds(30, 375, 125, 20);
        frame.getContentPane().add(lblAdjacencyMatrix_1);

        JLabel lblAdjacencyMatrix_1_1 = new JLabel("0 0 0 0");
        lblAdjacencyMatrix_1_1.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix_1_1.setBounds(30, 405, 125, 20);
        frame.getContentPane().add(lblAdjacencyMatrix_1_1);
        
        JLabel lblAdjacencyMatrix_1_2 = new JLabel("0 0 1 0");
        lblAdjacencyMatrix_1_2.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix_1_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix_1_2.setBounds(30, 421, 125, 20);
        frame.getContentPane().add(lblAdjacencyMatrix_1_2);
        
        JLabel lblAdjacencyMatrix_1_3 = new JLabel("1 0 0 1");
        lblAdjacencyMatrix_1_3.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix_1_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix_1_3.setBounds(30, 435, 125, 20);
        frame.getContentPane().add(lblAdjacencyMatrix_1_3);

        JLabel lblAdjacencyMatrix_1_4 = new JLabel("1 0 0 0");
        lblAdjacencyMatrix_1_4.setForeground(new Color(237, 217, 196));
        lblAdjacencyMatrix_1_4.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblAdjacencyMatrix_1_4.setBounds(30, 451, 125, 20);
        frame.getContentPane().add(lblAdjacencyMatrix_1_4);
    }

    // Метод для обработки нажатия кнопки и вычисления матрицы достижимости
    private void findReachabilityMatrix() {
        try {
            String matrixInput = matrixArea.getText();
            String[] results = mlidm5.calculateReachabilityMatrix(matrixInput);
            powersArea.setText(results[0]);
            resultArea.setText(results[1]);
        } catch (Exception ex) {
            powersArea.setText("Ошибка ввода данных.");
            resultArea.setText("Ошибка ввода данных.");
        }
    }
}