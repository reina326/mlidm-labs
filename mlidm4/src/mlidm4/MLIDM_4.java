package mlidm4;

import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class MLIDM_4 {

    private JFrame frame;
    private JTextField startVertexField;
    private JTextField endVertexField;
    private JTextArea matrixArea;
    private JLabel lblMatrix_1;
    private JTextArea resultArea;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MLIDM_4 window = new MLIDM_4();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public MLIDM_4() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(98, 84, 77));
        frame.getContentPane().setLayout(null);
        frame.setBounds(100, 100, 604, 377);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblStartVertex = new JLabel("Начальная вершина:");
        lblStartVertex.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblStartVertex.setForeground(new Color(237, 217, 196));
        lblStartVertex.setBounds(373, 18, 140, 20);
        frame.getContentPane().add(lblStartVertex);

        startVertexField = new JTextField();
        startVertexField.setBounds(506, 20, 50, 20);
        frame.getContentPane().add(startVertexField);
        startVertexField.setColumns(10);

        JLabel lblEndVertex = new JLabel("Конечная вершина:");
        lblEndVertex.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblEndVertex.setForeground(new Color(237, 217, 196));
        lblEndVertex.setBounds(373, 48, 140, 20);
        frame.getContentPane().add(lblEndVertex);

        endVertexField = new JTextField();
        endVertexField.setBounds(506, 50, 50, 20);
        frame.getContentPane().add(endVertexField);
        endVertexField.setColumns(10);
        
        JLabel lblMatrix_2 = new JLabel("Пример ввода:");
        lblMatrix_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_2.setForeground(new Color(237, 217, 196));
        lblMatrix_2.setBounds(20, 48, 140, 20);
        frame.getContentPane().add(lblMatrix_2);
        
        JLabel lblMatrix_2_1 = new JLabel("0 10 3 0");
        lblMatrix_2_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_2_1.setForeground(new Color(237, 217, 196));
        lblMatrix_2_1.setBounds(20, 76, 140, 20);
        frame.getContentPane().add(lblMatrix_2_1);
        
        JLabel lblMatrix_2_1_1 = new JLabel("10 0 4 0");
        lblMatrix_2_1_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_2_1_1.setForeground(new Color(237, 217, 196));
        
        lblMatrix_2_1_1.setBounds(20, 93, 140, 20);
        frame.getContentPane().add(lblMatrix_2_1_1);
        
        JLabel lblMatrix_2_1_2 = new JLabel("3 4 0 11");
        lblMatrix_2_1_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_2_1_2.setForeground(new Color(237, 217, 196));
        lblMatrix_2_1_2.setBounds(20, 111, 140, 20);
        frame.getContentPane().add(lblMatrix_2_1_2);
        
        JLabel lblMatrix_2_1_3 = new JLabel("0 0 11 0");
        lblMatrix_2_1_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_2_1_3.setForeground(new Color(237, 217, 196));
        lblMatrix_2_1_3.setBounds(20, 128, 140, 20);
        frame.getContentPane().add(lblMatrix_2_1_3);
        
        JLabel lblMatrix = new JLabel("Матрица смежности:");
        lblMatrix.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix.setForeground(new Color(237, 217, 196));
        lblMatrix.setBounds(20, 19, 140, 20);
        frame.getContentPane().add(lblMatrix);

        matrixArea = new JTextArea();
        matrixArea.setBackground(new Color(237, 217, 196));
        matrixArea.setBounds(170, 22, 193, 160);
        frame.getContentPane().add(matrixArea);

        JButton btnCalculate = new JButton("Вычислить маршрут");
        btnCalculate.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateShortestPath();
            }
        });
        btnCalculate.setBounds(369, 78, 187, 30);
        frame.getContentPane().add(btnCalculate);
        
        lblMatrix_1 = new JLabel("Кратчайший маршрут и его стоимость:");
        lblMatrix_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblMatrix_1.setForeground(new Color(237, 217, 196));
        lblMatrix_1.setBounds(20, 200, 292, 20);
        frame.getContentPane().add(lblMatrix_1);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(237, 217, 196));
        panel.setBounds(20, 230, 547, 87);
        frame.getContentPane().add(panel);
        panel.setLayout(null);

        resultArea = new JTextArea();
        resultArea.setBackground(new Color(237, 217, 196));
        resultArea.setEditable(false);
        resultArea.setBounds(0, 0, 546, 87);
        panel.add(resultArea);
    }

    private void calculateShortestPath() {
        try {
            String[] rows = matrixArea.getText().split("\n");
            int[][] matrix = new int[rows.length][rows.length];

            for (int i = 0; i < rows.length; i++) {
                String[] cols = rows[i].split(" ");
                for (int j = 0; j < cols.length; j++) {
                    matrix[i][j] = Integer.parseInt(cols[j]);
                }
            }

            int startVertex = Integer.parseInt(startVertexField.getText()) - 1;
            int endVertex = Integer.parseInt(endVertexField.getText()) - 1;

            mlidm4 graph = new mlidm4(matrix);
            if (!graph.isUndirected()) {
                resultArea.setText("Ошибка: граф должен быть неориентированным.");
                return;
            }

            String result = graph.dijkstra(startVertex, endVertex);
            resultArea.setText(result);
        } catch (Exception e) {
            resultArea.setText("Ошибка ввода данных.");
        }
    }
}
