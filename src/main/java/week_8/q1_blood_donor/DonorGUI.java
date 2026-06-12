package week_8.q1_blood_donor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * See the Lab 8 Questions.md file for the instructions.
 * Don't forget to add screenshots of your program's GUI running.
 * Save the screenshots in the screenshots directory of this project.
 */


public class DonorGUI extends JFrame {

    public static final String ELIGIBLE = "Eligible!";
    public static final String NOT_ELIGIBLE = "Sorry, not eligible.";
    public static final String INPUT_ERROR = "Error - enter positive numbers";
    public static final String WEIGHT_TEXT = "Enter Weight Here";
    public static final String AGE_TEXT = "Enter Age Here";

    private JPanel mainPanel;
    private JButton checkEligibilityButton;
    private JTextField ageTextField;
    private JTextField weightTextField;
    private JLabel resultLabel;
    private JLabel ageLabel;
    private JLabel weightLabel;

    DonorGUI() {
        setTitle("Blood Donor Eligibility");
        setContentPane(mainPanel);
        setSize(350, 200);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //resultLabel.setVisible(true);
        ageLabel.setText(AGE_TEXT);
        weightLabel.setText(WEIGHT_TEXT);
        // Constructor initializer
        configureEventHandlers();
        setVisible(true);

    }
    private void configureEventHandlers() {
        // listener for your new checkEligibilityButton.
        checkEligibilityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    double age = Double.parseDouble(ageTextField.getText());
                    double weight = Double.parseDouble(weightTextField.getText());

                    // This should verify that the user has entered a positive double number
                    // in both the weightTextField and ageTextField JTextField
                    if (age < 0 || weight < 0) {
                        // If not a positive number
                        resultLabel.setText(INPUT_ERROR);

                        // If both weight and age are positive double numbers, use the data
                        // to decide if the user is eligible to be a blood donor.
                        // To be eligible, a person must be 17 or older.
                        // AND weigh 110 lbs or more.
                    } else if (age >= 17 && weight >= 110) {
                        // Display the ELIGIBLE text in resultLabel if they are eligible.
                        resultLabel.setText(ELIGIBLE);

                    } else {
                        // Display the NOT_ELIGIBLE text in resultLabel if they are not eligible.
                        resultLabel.setText(NOT_ELIGIBLE);
                    }

                } catch (NumberFormatException ex) {
                    // If either or both are not valid (nothing entered, or not a number),
                    // the resultLabel should display the INPUT_ERROR text.
                    resultLabel.setText(INPUT_ERROR);
                }
                //System.out.println("Age text: '" + ageTextField.getText() + "'");
                //System.out.println("Weight text: '" + weightTextField.getText() + "'");
            }
        });

    }

}
