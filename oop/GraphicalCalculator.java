import java.awt.*;
import java.awt.event.*;

// Main class
public class GraphicalCalculator extends Frame implements ActionListener {

    TextField t1, t2, result;
    Button add, sub, mul, div;

    public GraphicalCalculator() {

        setTitle("Calculator");
        setSize(300, 250);
        setLayout(new FlowLayout());

        // Input fields
        t1 = new TextField(10);
        t2 = new TextField(10);
        result = new TextField(15);
        result.setEditable(false);

        // Buttons
        add = new Button("Add");
        sub = new Button("Subtract");
        mul = new Button("Multiply");
        div = new Button("Divide");

        // Add components
        add(new Label("Enter Number 1:"));
        add(t1);
        add(new Label("Enter Number 2:"));
        add(t2);

        add(add);
        add(sub);
        add(mul);
        add(div);

        add(new Label("Result:"));
        add(result);

        // Action listeners
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        // Window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Event handling
    public void actionPerformed(ActionEvent e) {

        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double res = 0;

            if (e.getSource() == add) {
                res = num1 + num2;
            } else if (e.getSource() == sub) {
                res = num1 - num2;
            } else if (e.getSource() == mul) {
                res = num1 * num2;
            } else if (e.getSource() == div) {
                if (num2 == 0) {
                    result.setText("Cannot divide by 0");
                    return;
                }
                res = num1 / num2;
            }

            result.setText(String.valueOf(res));

        } catch (Exception ex) {
            result.setText("Invalid Input");
        }
    }

    // Main method
    public static void main(String[] args) {
        new GraphicalCalculator();
    }
}