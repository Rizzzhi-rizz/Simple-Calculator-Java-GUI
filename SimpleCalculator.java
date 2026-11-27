
import javax.swing.*;
import java.awt.*;

public class SimpleCalculator extends JFrame {

    JTextField num1, num2;
    JLabel result;

    SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JLabel title = new JLabel("SIMPLE CALCULATOR");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        num1 = new JTextField(15);
        num2 = new JTextField(15);
        result = new JLabel("Result: ");

        JButton add = new JButton("+");
        JButton sub = new JButton("-");
        JButton mul = new JButton("*");
        JButton div = new JButton("/");
        JButton clear = new JButton("Clear");

        add(title);
        add(new JLabel("Enter First Number:"));
        add(num1);

        add(new JLabel("Enter Second Number:"));
        add(num2);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clear);
        add(result);

        add.addActionListener(e -> calculate('+'));
        sub.addActionListener(e -> calculate('-'));
        mul.addActionListener(e -> calculate('*'));
        div.addActionListener(e -> calculate('/'));

        clear.addActionListener(e -> {
            num1.setText("");
            num2.setText("");
            result.setText("Result: ");
        });

        setVisible(true);
    }

    void calculate(char op) {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            double ans = 0;

            switch (op) {
                case '+': ans = a + b; break;
                case '-': ans = a - b; break;
                case '*': ans = a * b; break;
                case '/':
                    if (b == 0) {
                        result.setText("Cannot divide by zero!");
                        return;
                    }
                    ans = a / b;
                    break;
            }

            result.setText("Result: " + ans);

        } catch (NumberFormatException e) {
            result.setText("Enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
