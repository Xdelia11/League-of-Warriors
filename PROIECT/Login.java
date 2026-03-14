import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Login extends JFrame {
    private JLabel labelEmail, labelPassword;
    private JTextField textFieldEmail, textFieldPassword;
    private JButton button;
    private JLabel mesaj = new JLabel("Incorrect email or password. Try again");

    public Login() {
        super("Login");

        // setam layout-ul și dimensiunea ferestrei
        setLayout(new FlowLayout());
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("LOGIN");
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setBorder(BorderFactory.createEmptyBorder(0, 130, 0, 0));

        panel.add(label);
        panel.add(Box.createVerticalStrut(10));


        labelEmail = new JLabel("Email:");
        labelEmail.setFont(new Font("Arial", Font.BOLD, 15));

        panel.add(labelEmail);
        textFieldEmail = new JTextField(20);
        textFieldEmail.setPreferredSize(new Dimension(50, 30));

        panel.add(textFieldEmail);
        panel.add(Box.createVerticalStrut(10));


        labelPassword = new JLabel("Password:");
        labelPassword.setFont(new Font("Arial", Font.BOLD, 15));

        textFieldPassword = new JTextField(20);
        textFieldPassword.setPreferredSize(new Dimension(50, 30));


        panel.add(labelPassword);

        panel.add(textFieldPassword);
        panel.add(Box.createVerticalStrut(10));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton ok = new JButton("Login");
        ok.setBounds(100, 80, 80, 50);
        ok.setPreferredSize(new Dimension(70, 40));

        ok.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                String email = textFieldEmail.getText();
                String password = textFieldPassword.getText();
                System.out.println(email);
                System.out.println(password);
                Game game1 = Game.getInstance();

                if (game1.run1(email, password) == 0) {

                    mesaj.setFont(new Font("Arial", Font.PLAIN, 10));
                    mesaj.setForeground(Color.RED);
                    mesaj.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
                    panel.add(mesaj);
                    textFieldPassword.setText("");
                    textFieldEmail.setText("");
                    setVisible(true);

                } else {
                    ChooseCharacter chooseCharacter = new ChooseCharacter();
                }

            }
        });

        JButton backButton = new JButton("Back");
        backButton.setBounds(100, 80, 80, 50);
        backButton.setPreferredSize(new Dimension(70, 40));

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                FirstScreen frame = new FirstScreen();
                frame.setVisible(true);

            }
        });

        buttonPanel.add(backButton);
        buttonPanel.add(ok);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.add(panel);
        mainPanel.add(buttonPanel);

        add(mainPanel);

        // se face fereastra vizibila
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}

