// Number Guessing Game using Java Swing with Animation
/*
Name - ADITYA BHARDWAJ
Section - D2
Roll No - 07
Course – B TECH
Branch – CSE
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class numberGuessingGameUI extends JFrame implements ActionListener {

    private JTextField guessField;
    private JLabel messageLabel, attemptLabel;
    private JButton guessButton, resetButton;

    private int randomNumber;
    private int attempts = 0;

    numberGuessingGameUI() {

        setTitle("Number Guessing Game");
        setSize(450, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("🎯 Guess the Number (1–100)");
        title.setBounds(80, 20, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        guessField = new JTextField();
        guessField.setBounds(150, 70, 120, 30);
        add(guessField);

        guessButton = new JButton("Guess");
        guessButton.setBounds(90, 120, 100, 30);
        guessButton.addActionListener(this);
        add(guessButton);

        resetButton = new JButton("Reset");
        resetButton.setBounds(220, 120, 100, 30);
        resetButton.addActionListener(this);
        add(resetButton);

        messageLabel = new JLabel("Enter your guess!");
        messageLabel.setBounds(140, 160, 250, 30);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(messageLabel);

        attemptLabel = new JLabel("Attempts: 0");
        attemptLabel.setBounds(170, 190, 150, 30);
        add(attemptLabel);

        generateNumber();
        setVisible(true);
    }

    private void generateNumber() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attempts = 0;
        attemptLabel.setText("Attempts: 0");
        messageLabel.setText("Enter your guess!");
        messageLabel.setForeground(Color.BLACK);
    }

    private void animateMessage(Color color) {
        Timer timer = new Timer(100, null);
        timer.addActionListener(new ActionListener() {
            int count = 0;

            public void actionPerformed(ActionEvent e) {
                messageLabel.setForeground(count % 2 == 0 ? color : Color.BLACK);
                count++;
                if (count == 6) {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {
            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;
                attemptLabel.setText("Attempts: " + attempts);

                if (guess < randomNumber) {
                    messageLabel.setText("Too Low!");
                    animateMessage(Color.BLUE);
                } else if (guess > randomNumber) {
                    messageLabel.setText("Too High!");
                    animateMessage(Color.ORANGE);
                } else {
                    messageLabel.setText("🎉 Correct! You won!");
                    animateMessage(Color.GREEN);
                }

            } catch (NumberFormatException ex) {
                messageLabel.setText("Please enter a valid number!");
                animateMessage(Color.RED);
            }
        }

        if (e.getSource() == resetButton) {
            generateNumber();
            guessField.setText("");
        }
    }

    public static void main(String[] args) {
        new numberGuessingGameUI();
    }
}
