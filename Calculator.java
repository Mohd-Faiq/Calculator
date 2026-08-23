import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

    int boardWidth = 360;
    int boardHeight = 600;

    Color customLightGrey = new Color(212,212,210);
    Color customDarkGrey = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(255,145,0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "DEL", "="
    };

    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A = "0";
    String operator = null;
    String B = null;

    Calculator() {

        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // DISPLAY
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 60));
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setBackground(customBlack);
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.setPreferredSize(new Dimension(boardWidth, 150));
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        // BUTTON PANEL
        buttonsPanel.setLayout(new GridLayout(5,4,5,5));
        buttonsPanel.setBackground(customBlack);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        frame.add(buttonsPanel, BorderLayout.CENTER);

        for (String buttonValue : buttonValues) {

            JButton button = new JButton(buttonValue);
            button.setFont(new Font("Arial", Font.BOLD, 22));
            button.setFocusable(false);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorder(new LineBorder(Color.BLACK));

            // COLORS
            if (buttonValue.equals("DEL")) {
                button.setBackground(new Color(255, 59, 48)); // RED
                button.setForeground(Color.WHITE);
            }
            else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGrey);
                button.setForeground(Color.BLACK);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);
            }
            else {
                button.setBackground(customDarkGrey);
                button.setForeground(Color.WHITE);
            }

            buttonsPanel.add(button);
            button.addActionListener(e -> handleInput(buttonValue));
        }

        frame.setVisible(true);

        // IMPORTANT: request focus AFTER visible
        frame.requestFocusInWindow();

        // KEYBOARD SUPPORT
        frame.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {

                char key = e.getKeyChar();
                int code = e.getKeyCode();

                if (Character.isDigit(key)) {
                    handleInput(String.valueOf(key));
                }
                else if (key == '+') handleInput("+");
                else if (key == '-') handleInput("-");
                else if (key == '*') handleInput("×");
                else if (key == '/') handleInput("÷");
                else if (key == '.') handleInput(".");
                else if (code == KeyEvent.VK_ENTER) handleInput("=");
                else if (code == KeyEvent.VK_BACK_SPACE) handleInput("DEL");
                else if (code == KeyEvent.VK_ESCAPE) handleInput("AC");
            }
        });
    }

    void handleInput(String buttonValue) {

        if (Arrays.asList(rightSymbols).contains(buttonValue)) {

            if (buttonValue.equals("=")) {

                if (operator == null) return;

                B = displayLabel.getText();
                double numA = Double.parseDouble(A);
                double numB = Double.parseDouble(B);
                double result = 0;

                switch(operator) {
                    case "+": result = numA + numB; break;
                    case "-": result = numA - numB; break;
                    case "×": result = numA * numB; break;
                    case "÷":
                        if (numB == 0) {
                            displayLabel.setText("Error");
                            clearAll();
                            return;
                        }
                        result = numA / numB;
                        break;
                }

                displayLabel.setText(removeZeroDecimal(result));
                clearAll();
            }  
            else {
                A = displayLabel.getText();
                operator = buttonValue;
                displayLabel.setText("0");
            }
        }

        else if (Arrays.asList(topSymbols).contains(buttonValue)) {

            if (buttonValue.equals("AC")) {
                clearAll();
                displayLabel.setText("0");
            }
            else if (buttonValue.equals("+/-")) {
                double num = Double.parseDouble(displayLabel.getText());
                displayLabel.setText(removeZeroDecimal(num * -1));
            }
            else if (buttonValue.equals("%")) {
                double num = Double.parseDouble(displayLabel.getText());
                displayLabel.setText(removeZeroDecimal(num / 100));
            }
        }

        else {

            if (buttonValue.equals("DEL")) {
                String text = displayLabel.getText();
                if (text.length() > 1) {
                    displayLabel.setText(text.substring(0, text.length()-1));
                } else {
                    displayLabel.setText("0");
                }
            }

            else if (buttonValue.equals(".")) {
                if (!displayLabel.getText().contains(".")) {
                    displayLabel.setText(displayLabel.getText() + ".");
                }
            }

            else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText(buttonValue);
                } else {
                    displayLabel.setText(displayLabel.getText() + buttonValue);
                }
            }
        }
    }

    void clearAll() {
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double num) {
        if (num % 1 == 0) {
            return Integer.toString((int) num);
        }
        return Double.toString(num);
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        new Calculator();  
    }
}
