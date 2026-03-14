import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class FirstScreen extends JFrame {
    private JButton button1;
    private JButton button2;
    private JLabel label;
    private Image imagine;

    public FirstScreen() {
        super("League of Warriors");

        setSize(700, 700);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JPanel pentru imagine si butoane
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        ImageIcon imageIcon = new ImageIcon("imagini/imagFundal.png");
        JLabel label = new JLabel(imageIcon);

        // plasez imaginea pe centru
        panel.add(label, BorderLayout.CENTER);

        // cele 2 butoane
        JButton button1 = new JButton("PLAY");
        JButton button2 = new JButton("EXIT");

        button1.setPreferredSize(new Dimension(320, 50));

        button1.setForeground(Color.WHITE);
        button1.setBackground(new Color(0x57ADD2));
        button1.setActionCommand("Play");


        button2.setPreferredSize(new Dimension(320, 50));

        button2.setForeground(Color.WHITE);
        button2.setBackground(new Color(0xEFD12A));
        button2.setActionCommand("Exit");

        // Adăugăm butoanele în partea de jos
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(button1);
        buttonPanel.add(button2);

        // butoanele sunt plasate în partea de jos
        add(buttonPanel, BorderLayout.SOUTH);

        // Adăugăm panelul cu imagine și butoane în fereastra principală
        add(panel);

        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verificăm ce buton a fost apăsat
                String actionCommand = e.getActionCommand();
                if ("Play".equals(actionCommand)) {
                    JOptionPane.showMessageDialog(FirstScreen.this, "Ai apăsat Play!");
                    dispose();

                    Login login = new Login();
                    login.setVisible(true);
                } else if ("Exit".equals(actionCommand)) {
                    JOptionPane.showMessageDialog(FirstScreen.this, "Ai apăsat Exit!");
                    System.exit(0); // inchid aplicatia complet daca dau exit
                }
            }
        };

        button1.addActionListener(buttonListener);
        button2.addActionListener(buttonListener);

        setVisible(true);
    }


    public static void main(String[] args) {
        new FirstScreen();
    }
}


