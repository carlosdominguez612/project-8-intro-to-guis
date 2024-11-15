package week_8.q3_garden;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.text.DateFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import static week_8.q3_garden.GardenServiceData.*;


/**
 * See the Lab 8 Questions.md file for the instructions.
 * Don't forget to add screenshots of your program's GUI running.
 * Save the screenshots in the screenshots directory of this project.
 */

public class GardenGUI extends JFrame {
    JPanel mainPanel;
    JPanel dataEntryPanel;
    JPanel invoicePreviewPanel;

    JTextArea invoicePreviewTextArea;
    JButton saveInvoiceButton;
    JTextField customerNameTextField;
    JTextField customerAddressTextField;
    JButton generateInvoicePreviewButton;
    JSpinner serviceDateSpinner;
    JCheckBox mowingServiceCheckBox;
    JLabel mowingServiceCost;
    JComboBox gardenSizeComboBox;
    JCheckBox leafRakingCheckBox;
    JLabel leafRakingCost;
    JLabel invoiceTotal;


    GardenGUI() {
        setTitle("Garden Service Invoice");
        setContentPane(mainPanel);
        setPreferredSize(new Dimension(1000, 600));
        pack();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);

        configureDateSpinner();   // Sets up the date spinner for you.

        configureComboBox();    // Sets up the comboBox options.

        // TODO add event handlers here
        // Remember to use an **Item Changed** listener (not an action listener) for the JCheckBox components.
        // Don't write all of your code in this constructor. You should create methods for different tasks.
        gardenSizeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTotalCost();
            }
        });

        mowingServiceCheckBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                updateTotalCost();
            }
        });

        leafRakingCheckBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                updateTotalCost();
            }
        });

        generateInvoicePreviewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // if customer name or address is empty, MessageDialog and clear invoice
                if (customerNameTextField.getText().isEmpty() || customerAddressTextField.getText().isEmpty()) {
                    showMessageDialog("Enter customer name and address", "Error", JOptionPane.ERROR_MESSAGE);
                    invoicePreviewTextArea.setText("");

                    // if no selection is not made, MessageDialog and clear invoice
                } else if (!(mowingServiceCheckBox.isSelected() || leafRakingCheckBox.isSelected())) {
                    showMessageDialog("Select Mowing Service or Leaf Raking", "Error", JOptionPane.ERROR_MESSAGE);
                    invoicePreviewTextArea.setText("");
                } else {
                    // else run method that creates the invoice
                    createInvoice();
                }
            }
        });

        saveInvoiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // If there is no text in the preview text area, then showMessageDialog()
                if (invoicePreviewTextArea.getText().isEmpty()) {
                    showMessageDialog("Invoice cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                } else { // ... else...

                    // Save the invoice text and store into String variable: saveToFile
                    String saveToFile = invoicePreviewTextArea.getText();

                    // Create a new filename using the createFileName() method.
                    Date now = new Date();
                    String customerName = invoicePreviewTextArea.getText();
                    String fileName = InvoiceWriter.createFileName(customerName, now);

                    // Writing to new file invoice text to new filename
                    InvoiceWriter.writeToFile(saveToFile, fileName);
                }
            }
        });


    }


    //  Use this method to show an alert dialog
    // type can be JOptionPane.ERROR_MESSAGE, or JOptionPane.INFORMATION_MESSAGE
    void showMessageDialog(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }



    // You don't need to modify this method.
    private void configureDateSpinner() {

        // Dates between Jan 1, 1970 and some time in 2920. I don't suppose this program will be around this long though...
        SpinnerDateModel spinnerDateModel = new SpinnerDateModel(new Date(), new Date(0), new Date(30000000000000L), Calendar.DAY_OF_YEAR);
        serviceDateSpinner.setModel(spinnerDateModel);
        // Create a DateEditor to configure the way dates are displayed and edited
        // Define format the dates will have - month, day, year
        JSpinner.DateEditor editor = new JSpinner.DateEditor(serviceDateSpinner, "MM-dd-yyyy");
        DateFormatter formatter = (DateFormatter) editor.getTextField().getFormatter();
        // Attempt to prevent invalid input
        formatter.setAllowsInvalid(false);
        // Allow user to type as well as use up/down buttons
        formatter.setOverwriteMode(true);
        // And tell the serviceDataSpinner to use this Editor
        serviceDateSpinner.setEditor(editor);

    }
    private void configureComboBox(){
        // Adds the garden sizes, "Small, Medium, Large" from the gardenSizes array
        // found in GardenServiceData.
        for (String size : GardenServiceData.gardenSizes)
            gardenSizeComboBox.addItem(size);
    }

    // Updates the total cost after the user changes the combobox option
    // and/or checks/un-checks any combobox option
    private void updateTotalCost() {

        double totalCost = 0.00;

        // Execute this code if no checkbox option is selected
        if (!(mowingServiceCheckBox.isSelected() && leafRakingCheckBox.isSelected())) {
            invoiceTotal.setText(String.format("%.2f", totalCost));
        }
        // Update the totalCost JLabel
        totalCost = calculateTotalCost();
        invoiceTotal.setText(String.format("%.2f", totalCost));

    }
    private double calculateTotalCost() {

        double mowingPrice = 0.00;
        double leafRakingPrice = 0.00;

        // Switch statements that update the mowingPrice and leafRakingPrice based on user selection.
        switch (gardenSizeComboBox.getSelectedIndex()) {
            case 0:
                mowingPrice = mowingServiceCheckBox.isSelected() ? MOWING : 0.0;
                leafRakingPrice = leafRakingCheckBox.isSelected() ? LEAF_RAKING : 0.0;
                break;
            case 1:
                mowingPrice = mowingServiceCheckBox.isSelected() ? MOWING * MEDIUM_PRICE_MULTIPLY : 0.0;
                leafRakingPrice = leafRakingCheckBox.isSelected() ? LEAF_RAKING * MEDIUM_PRICE_MULTIPLY : 0.0;
                break;
            case 2:
                mowingPrice = mowingServiceCheckBox.isSelected() ? MOWING * LARGE_PRICE_MULTIPLY : 0.0;
                leafRakingPrice = leafRakingCheckBox.isSelected() ? LEAF_RAKING * LARGE_PRICE_MULTIPLY : 0.0;
                break;
            default:
                mowingPrice = 0.0;
                leafRakingPrice = 0.0;
                break;

        }

        // Taking the new values of mowingPrice and leafRakingPrice and
        // pushing them out to their respective GUI JLabels.
        mowingServiceCost.setText(String.format("%.2f", mowingPrice));
        leafRakingCost.setText(String.format("%.2f", leafRakingPrice));

        // Returning the totalCost back to the updateTotalCost() method.
        return mowingPrice + leafRakingPrice;
    }

    private void createInvoice() {
        Map<String,String> fields = new HashMap<String,String>();

        // Formatting date from DateSpinner
        SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
        Date selectedDate = (Date) serviceDateSpinner.getValue();
        String formattedDate = formatter.format(selectedDate);

        // Ensure the values are properly parsed
        double mowingCostValue = Double.parseDouble(mowingServiceCost.getText());
        double leafRakingCostValue = Double.parseDouble(leafRakingCost.getText());
        double totalCostValue = Double.parseDouble(invoiceTotal.getText());

        // Formatting price for mowing, service, total cost.
        // Got the next block of code from Copilot.
        DecimalFormat priceFormat = new DecimalFormat("0.00");
        String mowingFormatPrice = priceFormat.format(mowingCostValue);
        String leafRakingFormatPrice = priceFormat.format(leafRakingCostValue);
        String invoiceFormatPrice = priceFormat.format(totalCostValue);

        // Storing into Map<>fields
        fields.put(InvoiceGenerator.NAME, customerNameTextField.getText());
        fields.put(InvoiceGenerator.ADDRESS, customerAddressTextField.getText());
        fields.put(InvoiceGenerator.DATE, formattedDate);
        fields.put(InvoiceGenerator.GARDEN_SIZE, gardenSizeComboBox.getSelectedItem().toString());
        fields.put(InvoiceGenerator.MOWING, mowingFormatPrice);
        fields.put(InvoiceGenerator.LEAVES, leafRakingFormatPrice);
        fields.put(InvoiceGenerator.TOTAL, invoiceFormatPrice);

        // Storing invoive as String text using the generate() method from the InvoiceGenerator class
        String newInvoice = InvoiceGenerator.generate(fields);
        // Adding invoice to the invoicePreviewTextArea
        invoicePreviewTextArea.setText(newInvoice);
    }


}
