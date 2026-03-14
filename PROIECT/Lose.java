import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lose extends JFrame {

    public Lose() {
        super("GAME OVER");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 700);
        setLayout(new GridLayout(1, 2));

        Game game = Game.getInstance();

        ImageIcon imageIcon = new ImageIcon();

        if(game.character.getProfession().equals("Rogue")) {
            imageIcon = new ImageIcon("imagini/imagRogue.jpg");
        } else if(game.character.getProfession().equals("Warrior")) {
            imageIcon = new ImageIcon("imagini/imagWarrior.jpg");
        } else if(game.character.getProfession().equals("Mage")) {
            imageIcon = new ImageIcon("imagini/imagMage.jpg");
        }

        JLabel label = new JLabel(imageIcon);
        add(label);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(game.character.getName());
        nameField.setEditable(false);

        JLabel typeLabel = new JLabel("Type:");
        JTextField typeField = new JTextField(game.character.getProfession());
        typeField.setEditable(false);

        JLabel levelLabel = new JLabel("Level:");
        JTextField levelField = new JTextField(Integer.toString(game.character.getLevel()));
        levelField.setEditable(false);

        JLabel experienceLabel = new JLabel("Experience:");
        JTextField experienceField = new JTextField(Integer.toString(game.character.getExperience()));
        experienceField.setEditable(false);

        JLabel KilledEnemiesLabel = new JLabel("Killed enemies:");
        JTextField KilledEnemiesField = new JTextField(Integer.toString(game.character.getKilledEnemies()));
        experienceField.setEditable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2));
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(typeLabel);
        panel.add(typeField);
        panel.add(levelLabel);
        panel.add(levelField);
        panel.add(experienceLabel);
        panel.add(experienceField);
        panel.add(KilledEnemiesLabel);
        panel.add(KilledEnemiesField);

        JPanel buttonPanel  = new JPanel();
        JButton button1 = new JButton("SHOW");
        JButton button2 = new JButton("EXIT");

        button1.setPreferredSize(new Dimension(320, 50));
        button1.setForeground(Color.WHITE);   // setam culoare text
        button1.setBackground(new Color(0x57ADD2));  // setam culoare fundal
        button1.setActionCommand("Show");


        button2.setPreferredSize(new Dimension(320, 50));
        button2.setForeground(Color.WHITE);
        button2.setBackground(new Color(0xEFD12A));
        button2.setActionCommand("Exit");
        buttonPanel.add(button1);
        buttonPanel.add(button2);

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // setam iar viata jucatorului la maxim daca characterul va fi ales iar
                game.character.setCurrent_life(100);
                game.character.setCurrent_mana(100);
                dispose();
                ChooseCharacter chooseCharacter = new ChooseCharacter();
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Ai apăsat Exit!");
                System.exit(0);

            }
        });

        panel.add(buttonPanel);

        add(panel);

        setVisible(true);

    }
    public static void main(String[] args) {
        Lose lose = new Lose();
    }
}
