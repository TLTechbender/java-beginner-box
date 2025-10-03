// import java.awt.*;
// import java.awt.event.*;
// import java.util.Arrays;
// import javax.swing.*;
// import javax.swing.border.LineBorder;

// public class Calculator {
//     int boardWidth = 360;
//     int boardHeight = 540;

//     Color customLightGray = new Color(212, 212, 210);
//     Color customDarkGray = new Color(80, 80, 80);
//     Color customBlack = new Color(28, 28, 28);
//     Color customOrange = new Color(255, 149, 0);

//     String[] buttonValues = {
//         "AC", "+/-", "%", "÷", 
//         "7", "8", "9", "×", 
//         "4", "5", "6", "-",
//         "1", "2", "3", "+",
//         "0", ".", "√", "="
//     };
//     String[] rightSymbols = {"÷", "×", "-", "+", "="};
//     String[] topSymbols = {"AC", "+/-", "%"};
    
//     JFrame frame = new JFrame("Calculator");
//     JLabel displayLabel = new JLabel();
//     JPanel displayPanel = new JPanel();
//     JPanel buttonsPanel = new JPanel();

//     //A+B, A-B, A*B, A/B
//     String A = "0";
//     String operator = null;
//     String B = null;

//     Calculator() {
//         frame.setVisible(true);
//         frame.setSize(boardWidth, boardHeight);
//         frame.setLocationRelativeTo(null);
//         frame.setResizable(false);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setLayout(new BorderLayout());

//         displayLabel.setBackground(customBlack);
//         displayLabel.setForeground(Color.white);
//         displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
//         displayLabel.setHorizontalAlignment(JLabel.RIGHT);
//         displayLabel.setText("0");
//         displayLabel.setOpaque(true);

//         displayPanel.setLayout(new BorderLayout());
//         displayPanel.add(displayLabel);
//         frame.add(displayPanel, BorderLayout.NORTH);

//         buttonsPanel.setLayout(new GridLayout(5, 4));
//         buttonsPanel.setBackground(customBlack);
//         frame.add(buttonsPanel);

//         for(String buttonValue : buttonValues) {
//             JButton button = new JButton();
          
//             button.setFont(new Font("Arial", Font.PLAIN, 30));
//             button.setText(buttonValue);
//             button.setFocusable(false);
//             button.setBorder(new LineBorder(customBlack));
//             if (Arrays.asList(topSymbols).contains(buttonValue)) {
//                 button.setBackground(customLightGray);
//                 button.setForeground(customBlack);
//             }
//             else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
//                 button.setBackground(customOrange);
//                 button.setForeground(Color.white);
//             }
//             else {
//                 button.setBackground(customDarkGray);
//                 button.setForeground(Color.white);
//             }
//             buttonsPanel.add(button);

//             button.addActionListener(new ActionListener() {
//                 public void actionPerformed(ActionEvent e) {
//                     JButton button = (JButton) e.getSource();
//                     String buttonValue = button.getText();
//                     if (Arrays.asList(rightSymbols).contains(buttonValue)) {
//                         if (buttonValue == "=") {
//                             if (A != null) {
//                                 B = displayLabel.getText();
//                                 double numA = Double.parseDouble(A);
//                                 double numB = Double.parseDouble(B);

//                                 if (operator == "+") {
//                                     displayLabel.setText(removeZeroDecimal(numA+numB));
//                                 }
//                                 else if (operator == "-") {
//                                     displayLabel.setText(removeZeroDecimal(numA-numB));
//                                 }
//                                 else if (operator == "×") {
//                                     displayLabel.setText(removeZeroDecimal(numA*numB));
//                                 }
//                                 else if (operator == "÷") {
//                                     displayLabel.setText(removeZeroDecimal(numA/numB));
//                                 }
//                                 clearAll();
//                             }
//                         }
//                         else if ("+-×÷".contains(buttonValue)) {
//                             if (operator == null) {
//                                 A = displayLabel.getText();
//                                 displayLabel.setText("0");
//                                 B = "0";
//                             }
//                             operator = buttonValue;
//                         }
//                     }
//                     else if (Arrays.asList(topSymbols).contains(buttonValue)) {
//                         if (buttonValue == "AC") {
//                             clearAll();
//                             displayLabel.setText("0");
//                         }
//                         else if (buttonValue == "+/-") {
//                             double numDisplay = Double.parseDouble(displayLabel.getText());
//                             numDisplay *= -1;
//                             displayLabel.setText(removeZeroDecimal(numDisplay));
//                         }
//                         else if (buttonValue == "%") {
//                             double numDisplay = Double.parseDouble(displayLabel.getText());
//                             numDisplay /= 100;
//                             displayLabel.setText(removeZeroDecimal(numDisplay));
//                         }
//                     }
//                     else { //digits or . 
//                         if (buttonValue == ".") {
//                             if (!displayLabel.getText().contains(buttonValue)) {
//                                 displayLabel.setText(displayLabel.getText() + buttonValue);
//                             }
//                         }
//                         else if ("0123456789".contains(buttonValue)) {
//                             if (displayLabel.getText() == "0") {
//                                 displayLabel.setText(buttonValue);
//                             }
//                             else {
//                                 displayLabel.setText(displayLabel.getText() + buttonValue);
//                             }
//                         }
//                     }
//                 }
//             });
//             frame.setVisible(true);
//         }
//     }

//     void clearAll() {
//         A = "0";
//         operator = null;
//         B = null;
//     }

//     String removeZeroDecimal(double numDisplay) {
//         if (numDisplay % 1 == 0) {
//             return Integer.toString((int) numDisplay);
//         }
//         return Double.toString(numDisplay);
//     }
// }


/**
 * The code above was my way of moving things, now this be the optimized way recommended by claude
 */


 import java.awt.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
   
    private static final int WINDOW_WIDTH = 360;
    private static final int WINDOW_HEIGHT = 540;

   
    private static final Color LIGHT_GRAY = new Color(212, 212, 210);
    private static final Color DARK_GRAY = new Color(80, 80, 80);
    private static final Color BACKGROUND_BLACK = new Color(28, 28, 28);
    private static final Color ACCENT_ORANGE = new Color(255, 149, 0);

   
    private static final String[] BUTTON_LABELS = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    private static final String[] OPERATOR_BUTTONS = {"÷", "×", "-", "+", "="};
    private static final String[] FUNCTION_BUTTONS = {"AC", "+/-", "%"};
    
   
    private final JFrame frame;
    private final JLabel displayLabel;
    private final JPanel displayPanel;
    private final JPanel buttonsPanel;

    // Calculator state
    private String firstOperand;
    private String currentOperator;
    private String secondOperand;

    public Calculator() {
        this.frame = new JFrame("Calculator");
        this.displayLabel = new JLabel();
        this.displayPanel = new JPanel();
        this.buttonsPanel = new JPanel();
        
        
        this.firstOperand = "0";
        this.currentOperator = null;
        this.secondOperand = null;
        
        initializeFrame();
        initializeDisplay();
        initializeButtons();
        
        frame.setVisible(true);
    }

    private void initializeFrame() {
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
    }

    private void initializeDisplay() {
        displayLabel.setBackground(BACKGROUND_BLACK);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);
    }

    private void initializeButtons() {
        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(BACKGROUND_BLACK);
        frame.add(buttonsPanel);

        for (String label : BUTTON_LABELS) {
            JButton button = createButton(label);
            buttonsPanel.add(button);
        }
    }

    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.PLAIN, 30));
        button.setFocusable(false);
        button.setBorder(new LineBorder(BACKGROUND_BLACK));
        
     
        if (Arrays.asList(FUNCTION_BUTTONS).contains(label)) {
            button.setBackground(LIGHT_GRAY);
            button.setForeground(BACKGROUND_BLACK);
        } else if (Arrays.asList(OPERATOR_BUTTONS).contains(label)) {
            button.setBackground(ACCENT_ORANGE);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(DARK_GRAY);
            button.setForeground(Color.WHITE);
        }
        
        button.addActionListener(e -> handleButtonClick(label));
        return button;
    }

    private void handleButtonClick(String buttonLabel) {
        if (Arrays.asList(OPERATOR_BUTTONS).contains(buttonLabel)) {
            handleOperatorClick(buttonLabel);
        } else if (Arrays.asList(FUNCTION_BUTTONS).contains(buttonLabel)) {
            handleFunctionClick(buttonLabel);
        } else {
            handleDigitOrDecimalClick(buttonLabel);
        }
    }

    private void handleOperatorClick(String operator) {
        if (operator.equals("=")) {
            calculateResult();
        } else if ("+-×÷".contains(operator)) {
            if (currentOperator == null) {
                firstOperand = displayLabel.getText();
                displayLabel.setText("0");
                secondOperand = "0";
            }
            currentOperator = operator;
        }
    }

    private void calculateResult() {
        if (firstOperand != null && currentOperator != null) {
            secondOperand = displayLabel.getText();
            double num1 = Double.parseDouble(firstOperand);
            double num2 = Double.parseDouble(secondOperand);
            double result = 0;

            switch (currentOperator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                case "÷":
                    result = num1 / num2;
                    break;
            }
            
            displayLabel.setText(formatResult(result));
            resetCalculatorState();
        }
    }

    private void handleFunctionClick(String function) {
        switch (function) {
            case "AC":
                resetCalculatorState();
                displayLabel.setText("0");
                break;
            case "+/-":
                double negatedValue = Double.parseDouble(displayLabel.getText()) * -1;
                displayLabel.setText(formatResult(negatedValue));
                break;
            case "%":
                double percentValue = Double.parseDouble(displayLabel.getText()) / 100;
                displayLabel.setText(formatResult(percentValue));
                break;
        }
    }

    private void handleDigitOrDecimalClick(String input) {
        if (input.equals(".")) {
            if (!displayLabel.getText().contains(".")) {
                displayLabel.setText(displayLabel.getText() + ".");
            }
        } else if ("0123456789".contains(input)) {
            String currentDisplay = displayLabel.getText();
            if (currentDisplay.equals("0")) {
                displayLabel.setText(input);
            } else {
                displayLabel.setText(currentDisplay + input);
            }
        }
    }

    private void resetCalculatorState() {
        firstOperand = "0";
        currentOperator = null;
        secondOperand = null;
    }

    private String formatResult(double value) {
        if (value % 1 == 0) {
            return Integer.toString((int) value);
        }
        return Double.toString(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}