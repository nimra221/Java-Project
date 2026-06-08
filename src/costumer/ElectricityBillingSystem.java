package costumer;

import javax.swing.*;
import java.awt.event.*;

public class ElectricityBillingSystem extends JFrame implements ActionListener
{
    JComboBox<String> typeBox;
    JTextField unitsField;
    JTextArea resultArea;
    JButton calculateButton;

    public ElectricityBillingSystem()
    {
        setTitle("Electricity Billing System");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel typeLabel = new JLabel("Consumer Type:");
        typeLabel.setBounds(20,20,120,25);
        add(typeLabel);

        typeBox = new JComboBox<>();
        typeBox.addItem("Residential");
        typeBox.addItem("Commercial");
        typeBox.addItem("Industrial");
        typeBox.setBounds(150,20,150,25);
        add(typeBox);

        JLabel unitsLabel = new JLabel("Units:");
        unitsLabel.setBounds(20,60,120,25);
        add(unitsLabel);

        unitsField = new JTextField();
        unitsField.setBounds(150,60,150,25);
        add(unitsField);

        calculateButton = new JButton("Calculate");
        calculateButton.setBounds(120,100,120,30);
        calculateButton.addActionListener(this);
        add(calculateButton);

        resultArea = new JTextArea();
        resultArea.setBounds(20,150,330,80);
        add(resultArea);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        int units = Integer.parseInt(unitsField.getText());

        Consumer c;

        String type = (String) typeBox.getSelectedItem();

        if(type.equals("Residential"))
            c = new Residential();
        else if(type.equals("Commercial"))
            c = new Commercial();
        else
            c = new Industrial();

        double bill = c.calculateBill(units);

        resultArea.setText(
                "Type: " + type +
                "\nUnits: " + units +
                "\nBill: Rs. " + bill);
    }

    public static void main(String[] args)
    {
        new ElectricityBillingSystem();
    }
}