package week_8.q2_agile_waterfall;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * See the Lab 8 Questions.md file for the instructions.
 * Don't forget to add screenshots of your program's GUI running.
 * Save the screenshots in the screenshots directory of this project.
 * */

public class AgileWaterfallGUI extends JFrame {

    private JPanel mainPanel;
    private JTextField projectName;
    private JSlider peopleOnTeam;
    private JCheckBox firmDeadlines;
    private JCheckBox experienceAllPhases;
    private JCheckBox qualityControl;
    private JCheckBox earlyIntegration;
    private JCheckBox earlyWorkingModels;
    private JButton recommendMethodology;
    private JLabel recommendation;
    private JLabel numberOfEmployees;

    public final static String AGILE = "Agile";
    public final static String WATERFALL = "Waterfall";
    public final static String EITHER = "either";

    public final static String RECOMMENDATION_TEMPLATE = "%s could use %s";

    AgileWaterfallGUI() {
        setTitle("Agile or Waterfall?");
        setContentPane(mainPanel);
        pack();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);

        //TODO any GUI configuration needed
        //TODO add event handler to read the data entered, and selections made,
        //TODO recommend a methodology, display in JLabel.
        // Use the recommendationTemplate to display a String like "Android App should use Agile"
        configureEventHandlers();

    }

    private void configureEventHandlers() {

//        // Text change in projectName text box
//        projectName.getDocument().addDocumentListener(new DocumentListener() {
//            @Override
//            public void insertUpdate(DocumentEvent e) {
//                updateRecommendation();
//            }
//
//            @Override
//            public void removeUpdate(DocumentEvent e) {
//                updateRecommendation();
//            }
//
//            @Override
//            public void changedUpdate(DocumentEvent e) {
//
//            }
//        });
//
        // Change event on slider
        peopleOnTeam.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                updateSliderOnly();
            }
        });
//
//        // Change event on Deadlines checkbox
//        firmDeadlines.addChangeListener(new ChangeListener() {
//            @Override
//            public void stateChanged(ChangeEvent e) {
//                updateRecommendation();
//            }
//        });
//
//        // Change event on Experience All Phases checkbox
//        experienceAllPhases.addChangeListener(new ChangeListener() {
//            @Override
//            public void stateChanged(ChangeEvent e) {
//                updateRecommendation();
//            }
//        });
//
//        // Change event on Quality Control checkbox
//        qualityControl.addChangeListener(new ChangeListener() {
//            @Override
//            public void stateChanged(ChangeEvent e) {
//
//            }
//        });
//
//        // Change event on Early Integration checkbox
//        earlyIntegration.addChangeListener(new ChangeListener() {
//            @Override
//            public void stateChanged(ChangeEvent e) {
//                updateRecommendation();
//            }
//        });
//
//        // Change event on Early Working Models checkbox
//        earlyWorkingModels.addChangeListener(new ChangeListener() {
//            @Override
//            public void stateChanged(ChangeEvent e) {
//                updateRecommendation();
//            }
//        });

        // Listener is checking if user selects the button
        recommendMethodology.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateRecommendation();
            }
        });

    }

    private void updateSliderOnly () {
        numberOfEmployees.setText("Number of employees: " + peopleOnTeam.getValue());
    }


    private void updateRecommendation() {
        String projectName = this.projectName.getText();
        int peopleOnTeamValue = peopleOnTeam.getValue();
        boolean firmDeadlinesValue = firmDeadlines.isSelected();
        boolean experienceAllPhasesValue = experienceAllPhases.isSelected();
        boolean qualityControlValue = qualityControl.isSelected();
        boolean earlyIntegrationValue = earlyIntegration.isSelected();
        boolean earlyWorkingModelsValue = earlyWorkingModels.isSelected();


        // Call agileOrWaterfall method, passing data obtained from the user as arguments
        // Storing return String value in String methodology variable
        String methodology = agileOrWaterfall(peopleOnTeamValue, firmDeadlinesValue,
                experienceAllPhasesValue, qualityControlValue, earlyIntegrationValue, earlyWorkingModelsValue);
        // Use variable that stored method String return.

        recommendation.setText(String.format(RECOMMENDATION_TEMPLATE, projectName,methodology));
        //System.out.println(projectName + " could use " + AGILE);


    }

    public static String agileOrWaterfall(int numberOfProgrammers, boolean deadlinesSchedule, boolean experience,
                                          boolean qualityControl, boolean earlyIntegration, boolean earlyModels) {
        // initializing local variables
        int agileMethodology = 0;
        int waterfallMethodology = 0;

        // 1-point to waterfall if more than 30
        if (numberOfProgrammers > 30) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        // 1-point to waterfall if true
        if (deadlinesSchedule) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        //1-point to agile if true
        if (experience) {
            agileMethodology++;
        } else {//else point goes to agile
            waterfallMethodology++;
        }

        //1-point to waterfall if true
        if (qualityControl) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        //1-point to agile if true
        if (earlyIntegration) {
            agileMethodology++;
        } else {//else point goes to agile
            waterfallMethodology++;
        }

        //1-point to agile if true
        if (earlyModels) {
            agileMethodology++;
        } else { // else point goes to waterfall
            waterfallMethodology++;
        }


        //System.out.println(waterfallMethodology); //used to print number of points
        //System.out.println(agileMethodology); //used to print number of points

        // return statements
        if (agileMethodology < waterfallMethodology) {
            return WATERFALL;
        } else if (agileMethodology > waterfallMethodology) {
            return AGILE;
        } else {
            return EITHER;
        }
    }

}
