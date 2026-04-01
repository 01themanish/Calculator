package Project2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator {

    JFrame frame;
    JTextField display;
    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    public Calculator() {
        frame = new JFrame("Calculator");
        frame.setSize(300, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","C","=","+"
        };

        for(String text : buttons){
            JButton btn = new JButton(text);
            btn.addActionListener(e -> handleInput(text));
            panel.add(btn);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);

    }

    private void handleInput(String value) {
        if(value.matches("[0-9]")){
            display.setText(display.getText() + value);
        }
        else if(value.matches("[+\\-*/]")){
            num1 = Double.parseDouble(display.getText());
            operator = value;
            display.setText(display.getText() + " " + value + " ");
        }
        else if(value.equals("C")){
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = "";
        }
        else if(value.equals("=")){
            try {
                String text = display.getText();

                // Split input like "5 + 5"
                String[] parts = text.split(" ");

                if(parts.length < 3) return;

                num1 = Double.parseDouble(parts[0]);
                operator = parts[1];
                num2 = Double.parseDouble(parts[2]);

                switch(operator){
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if(num2 == 0){
                            display.setText("Error");
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                display.setText(String.valueOf(result));

            } catch(Exception e){
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}