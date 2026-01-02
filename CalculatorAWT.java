import java.awt.*;
import java.awt.event.*;

public class CalculatorAWT extends Frame implements ActionListener {

    TextField display;
    Button[] num = new Button[10];
    Button addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn;

    double n1 = 0, n2 = 0;
    String op = "";

    CalculatorAWT() {

        setLayout(null);
        setSize(360, 500);
        setTitle("Professional Calculator");
        setBackground(new Color(245, 245, 245));

        display = new TextField();
        display.setBounds(30, 50, 300, 50);
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);
        add(display);

        Font btnFont = new Font("Segoe UI", Font.BOLD, 18);

        int x = 30, y = 120;
        for (int i = 1; i <= 9; i++) {
            num[i] = new Button(String.valueOf(i));
            num[i].setBounds(x, y, 70, 50);
            num[i].setFont(btnFont);
            num[i].setBackground(new Color(230, 230, 230));
            num[i].setForeground(Color.BLACK);
            add(num[i]);
            num[i].addActionListener(this);

            x += 80;
            if (i % 3 == 0) {
                x = 30;
                y += 60;
            }
        }

        num[0] = new Button("0");
        num[0].setBounds(30, y, 150, 50);
        num[0].setFont(btnFont);
        num[0].setBackground(new Color(230, 230, 230));
        num[0].setForeground(Color.BLACK);
        add(num[0]);
        num[0].addActionListener(this);

        eqBtn = new Button("=");
        eqBtn.setBounds(190, y, 70, 50);
        eqBtn.setFont(btnFont);
        eqBtn.setBackground(new Color(100, 149, 237));
        eqBtn.setForeground(Color.WHITE);
        add(eqBtn);
        eqBtn.addActionListener(this);

        clrBtn = new Button("C");
        clrBtn.setBounds(270, y, 70, 50);
        clrBtn.setFont(btnFont);
        clrBtn.setBackground(new Color(255, 99, 71));
        clrBtn.setForeground(Color.WHITE);
        add(clrBtn);
        clrBtn.addActionListener(this);

        addBtn = new Button("+");
        addBtn.setBounds(270, 120, 70, 50);
        addBtn.setFont(btnFont);
        addBtn.setBackground(new Color(169, 169, 169));
        addBtn.setForeground(Color.BLACK);
        add(addBtn);
        addBtn.addActionListener(this);

        subBtn = new Button("-");
        subBtn.setBounds(270, 180, 70, 50);
        subBtn.setFont(btnFont);
        subBtn.setBackground(new Color(169, 169, 169));
        subBtn.setForeground(Color.BLACK);
        add(subBtn);
        subBtn.addActionListener(this);

        mulBtn = new Button("*");
        mulBtn.setBounds(270, 240, 70, 50);
        mulBtn.setFont(btnFont);
        mulBtn.setBackground(new Color(169, 169, 169));
        mulBtn.setForeground(Color.BLACK);
        add(mulBtn);
        mulBtn.addActionListener(this);

        divBtn = new Button("/");
        divBtn.setBounds(270, 360, 70, 50);
        divBtn.setFont(btnFont);
        divBtn.setBackground(new Color(169, 169, 169));
        divBtn.setForeground(Color.BLACK);
        add(divBtn);
        divBtn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if (s.matches("[0-9]")) {
            display.setText(display.getText() + s);
        } else if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
            if (!display.getText().equals("")) {
                n1 = Double.parseDouble(display.getText());
                op = s;
                display.setText("");
            }
        } else if (s.equals("=")) {
            if (display.getText().equals("")) return;

            n2 = Double.parseDouble(display.getText());

            switch (op) {
                case "+": display.setText(String.valueOf(n1 + n2)); break;
                case "-": display.setText(String.valueOf(n1 - n2)); break;
                case "*": display.setText(String.valueOf(n1 * n2)); break;
                case "/":
                    if (n2 == 0) display.setText("Error: Divide by 0");
                    else display.setText(String.valueOf(n1 / n2));
                    break;
            }
            op = "";
        } else if (s.equals("C")) {
            display.setText("");
            n1 = n2 = 0;
            op = "";
        }
    }

    public static void main(String[] args) {
        new CalculatorAWT();
    }
}
