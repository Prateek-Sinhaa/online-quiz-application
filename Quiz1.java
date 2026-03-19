import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Quiz1 implements ActionListener {

    static int count = 0;

    JFrame frame;
    JLabel title, question1;
    JCheckBox answer1, answer2, answer3, answer4;
    JButton submitButton;

    Quiz1() {
        createWindow();
        setLocationAndSize();
        addComponentsToFrame();
        addActionEvent();
    }

    public void createWindow() {
        frame = new JFrame();
        frame.setTitle("Question 1");
        frame.setBounds(300, 300, 1200, 980);
        frame.getContentPane().setBackground(Color.white);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
    }

    public void setLocationAndSize() {
        title = new JLabel("Quiz Question 1");
        question1 = new JLabel("1) Which is the container that doesn't contain title bar and Menu bar but can have other components like button, textfield etc?");
        answer1 = new JCheckBox("a. Window");
        answer2 = new JCheckBox("b. Frame");
        answer3 = new JCheckBox("c. Panel");
        answer4 = new JCheckBox("d. Container");
        submitButton = new JButton("Submit");

        title = new JLabel("Quiz Question 2");
        question1 = new JLabel("1) Which is the container that doesn't contain title bar and Menu bar but can have other components like button, textfield etc?");
        answer1 = new JCheckBox("a. Window");
        answer2 = new JCheckBox("b. Frame");
        answer3 = new JCheckBox("c. Panel");
        answer4 = new JCheckBox("d. Container");
        submitButton = new JButton("Submit");

        title = new JLabel("Quiz Question 3");
        question1 = new JLabel("1) Which is the container that doesn't contain title bar and Menu bar but can have other components like button, textfield etc?");
        answer1 = new JCheckBox("a. Window");
        answer2 = new JCheckBox("b. Frame");
        answer3 = new JCheckBox("c. Panel");
        answer4 = new JCheckBox("d. Container");
        submitButton = new JButton("Submit");

        title = new JLabel("Quiz Question 4");
        question1 = new JLabel("1) Which is the container that doesn't contain title bar and Menu bar but can have other components like button, textfield etc?");
        answer1 = new JCheckBox("a. Window");
        answer2 = new JCheckBox("b. Frame");
        answer3 = new JCheckBox("c. Panel");
        answer4 = new JCheckBox("d. Container");
        submitButton = new JButton("Submit");

        title.setBounds(350, 10, 608, 48);
        title.setFont(new Font("Cambria", Font.CENTER_BASELINE, 25));

        question1.setBounds(50, 60, 1100, 48);
        question1.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));

        answer1.setBounds(50, 130, 400, 40);
        answer1.setBackground(Color.white);
        answer1.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));

        answer2.setBounds(50, 180, 400, 40);
        answer2.setBackground(Color.white);
        answer2.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));

        answer3.setBounds(50, 230, 400, 40);
        answer3.setBackground(Color.white);
        answer3.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));

        answer4.setBounds(50, 280, 400, 40);
        answer4.setBackground(Color.white);
        answer4.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));

        submitButton.setBounds(50, 330, 288, 40);
        submitButton.setFont(new Font("Cambria", Font.CENTER_BASELINE, 18));
    }

    public void addComponentsToFrame() {
        frame.add(title);
        frame.add(question1);
        frame.add(answer1);
        frame.add(answer2);
        frame.add(answer3);
        frame.add(answer4);
        frame.add(submitButton);
    }

    public void addActionEvent() {
        submitButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String answer = "";

            if (answer1.isSelected()) answer = "a. Window";
            else if (answer2.isSelected()) answer = "b. Frame";
            else if (answer3.isSelected()) answer = "c. Panel";
            else if (answer4.isSelected()) answer = "d. Container";

            if (answer.equals("c. Panel")) {
                JOptionPane.showMessageDialog(null, "Wait for result!");
                JOptionPane.showMessageDialog(null, "Correct Answer!");

                FeedBack fd = new FeedBack();
                count++;
            } else {
                JOptionPane.showMessageDialog(null, "Wait for result!");
                JOptionPane.showMessageDialog(null, "Wrong Answer!");

                FeedBack fd = new FeedBack();
            }

            // Proceed to next question (assume Quiz2 is implemented)
            // For now, we just dispose the frame
            frame.dispose();

            // Uncomment and create Quiz2 if needed
            // Quiz2 q2 = new Quiz2(count);
        }
    }

    public static void main(String[] args) {
        new Quiz1();
    }
}
