package mlidm1;

import java.awt.EventQueue;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class MLIDM_1 {

    private JFrame frame;
    JTextField textField_1, textField_2;
    private JTextField inputFirstArray;
    private JTextField inputSecontArray;
    private JLabel resultLabel;
    private JLabel lblNewLabel_2;
    private JButton btnNewButton_1;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MLIDM_1 window = new MLIDM_1();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public MLIDM_1() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(237, 217, 196));
        frame.setTitle("Первая лабораторная");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100, 100, 1042, 643);
        frame.getContentPane().setLayout(null);

        JLabel lblNewLabel = new JLabel("Первый массив (A)");
        lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel.setBounds(34, 14, 160, 14);
        frame.getContentPane().add(lblNewLabel);

        inputFirstArray = new JTextField();
        inputFirstArray.setBounds(204, 11, 584, 20);
        frame.getContentPane().add(inputFirstArray);
        inputFirstArray.setColumns(10);

        JLabel lblNewLabel_1 = new JLabel("Второй массив (B)");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_1.setBounds(34, 42, 160, 14);
        frame.getContentPane().add(lblNewLabel_1);

        inputSecontArray = new JTextField();
        inputSecontArray.setBounds(204, 39, 584, 20);
        frame.getContentPane().add(inputSecontArray);
        inputSecontArray.setColumns(10);

        JButton btnNewButton = new JButton("Пересечение массивов");
        btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    String intersection = obj.peresechenie();
                    resultLabel.setText("<html>Пересечение массивов: " + intersection.toString() + "</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        btnNewButton.setBounds(815, 67, 203, 23);
        frame.getContentPane().add(btnNewButton);

        resultLabel = new JLabel();
        resultLabel.setBackground(new Color(98, 84, 77));
        resultLabel.setVerticalAlignment(SwingConstants.TOP);
        resultLabel.setBounds(34, 103, 754, 493);
        frame.getContentPane().add(resultLabel);

        lblNewLabel_2 = new JLabel("Пример ввода: d23e a67h d43s j87k d43s g89a (1. буква 2. четная цифра 3. цифра 4. буква)");
        lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        lblNewLabel_2.setBounds(34, 67, 754, 14);
        frame.getContentPane().add(lblNewLabel_2);

        btnNewButton_1 = new JButton("Объединение массивов");
        btnNewButton_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    String union = obj.unificationArrays();
                    resultLabel.setText("<html> Объединение массивов: " + union + "</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        JButton btnValidateArrays = new JButton("Проверить массивы");
        btnValidateArrays.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnValidateArrays.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    resultLabel.setText("<html>Массивы корректны</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        btnValidateArrays.setBounds(815, 10, 203, 23);
        frame.getContentPane().add(btnValidateArrays);

        btnNewButton_1.setBounds(815, 38, 203, 23);
        frame.getContentPane().add(btnNewButton_1);
        
        JButton btnSymmetricDifference = new JButton("Симметрическая разность");
        btnSymmetricDifference.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    String symmetricDiff = obj.sym();
                    resultLabel.setText("<html> Симметрическая разность: " + symmetricDiff + "</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        btnSymmetricDifference.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnSymmetricDifference.setBounds(815, 100, 203, 23);
        frame.getContentPane().add(btnSymmetricDifference);
        
        JButton btnComplementAB = new JButton("Дополнение A\\B");
        btnComplementAB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    String complementAB = obj.complementAB();
                    resultLabel.setText("<html>Дополнение A\\B: " + complementAB + "</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        btnComplementAB.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnComplementAB.setBounds(815, 133, 203, 23);
        frame.getContentPane().add(btnComplementAB);
        
        JButton btnComplementBA = new JButton("Дополнение B\\A");
        btnComplementBA.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mlidm1 obj = new mlidm1(inputFirstArray.getText(), inputSecontArray.getText());
                if (obj.validateArrays()) {
                    String complementBA = obj.complementBA();
                    resultLabel.setText("<html>Дополнение B\\A: " + complementBA + "</html>");
                } else {
                    resultLabel.setText("<html>" + obj.errors + "</html>");
                }
            }
        });
        btnComplementBA.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        btnComplementBA.setBounds(815, 166, 203, 23);
        frame.getContentPane().add(btnComplementBA);
    }
}
