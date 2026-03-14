import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Vector;

public class ChooseCharacter extends JFrame {

    private JLabel labelEmail, labelPassword;
    private JTextField textFieldEmail, textFieldPassword;
    private JButton button;

    public ChooseCharacter() {
        super("Choose character");

        Game game1 = Game.getInstance();

        Vector<Character> characters1 = new Vector<>();
        for (int i = 0; i < game1.selectedAccount.getCharacters().size(); i++) {
            Character character = CharacterFactory.create(game1.selectedAccount.getCharacters().get(i).getProfession(),game1.selectedAccount.getCharacters().get(i).getName(),game1.selectedAccount.getCharacters().get(i).getExperience(),game1.selectedAccount.getCharacters().get(i).getLevel());
            characters1.add(character);
        }

        game1.characters = characters1;

        JFrame frame = new JFrame("Choose character");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLayout(new GridLayout(0, 3, 10, 10));

        JList<Character> characterList = new JList<>(game1.characters);

        ImageIcon warriorImage = new ImageIcon("imagini/imagWarrior.jpg");
        ImageIcon mageImage = new ImageIcon("imagini/imagMage.jpg");
        ImageIcon rogueImage = new ImageIcon("imagini/imagRogue.jpg");

        ImageIcon image = null;

        for (Character character : game1.characters) {
            if (character.getProfession().equals("Mage")) {
                image = mageImage;
            } else if (character.getProfession().equals("Rogue")) {
                image = rogueImage;
            } else if (character.getProfession().equals("Warrior")) {
                image = warriorImage;
            }

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());

            JPanel auxPanel = new JPanel();
            auxPanel.setLayout(new BoxLayout(auxPanel, BoxLayout.Y_AXIS));

            JLabel imageLabel = new JLabel(image);
            panel.add(imageLabel, BorderLayout.CENTER);

            JLabel textLabel = new JLabel(character.getName());
            textLabel.setFont(new Font("Arial", Font.BOLD, 20));

            textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            textLabel.setForeground(Color.WHITE);

            auxPanel.add(textLabel);
            auxPanel.setBackground(Color.BLACK);

            textLabel = new JLabel(character.getProfession());
            textLabel.setFont(new Font("Arial", Font.BOLD, 20));
            textLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            textLabel.setForeground(Color.WHITE);
            auxPanel.add(textLabel);

            panel.add(auxPanel, BorderLayout.NORTH);


            JPanel auxPanel1 = new JPanel();
            auxPanel1.setLayout(new BoxLayout(auxPanel1, BoxLayout.Y_AXIS));
            auxPanel1.setBackground(Color.BLACK);

            String text = "Level: " + String.valueOf(character.getLevel());
            textLabel = new JLabel(text);
            textLabel.setFont(new Font("Arial",Font.PLAIN , 20));
            textLabel.setForeground(Color.WHITE);
            auxPanel1.add(textLabel);

            text = "Experience: " + String.valueOf(character.getExperience());
            textLabel = new JLabel(text);
            textLabel.setFont(new Font("Arial",Font.PLAIN , 20));
            textLabel.setForeground(Color.WHITE);
            auxPanel1.add(textLabel);

            panel.add(auxPanel1, BorderLayout.SOUTH);

            JButton characterButton = new JButton(character.getName(), image);
            characterButton.add(panel);

            characterButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    frame.dispose();
                    JOptionPane.showMessageDialog(frame, "You selected " + character.getName());
                    game1.character = character;

                    Map.resetInstance();
                    Map map = Map.getInstance();

                    Fight.resetInstance();

                    map.setVisible(true);

                }
            });
            frame.add(characterButton);
        }

        frame.setVisible(true);

    }

    public static void main(String[] args) {
        new ChooseCharacter();
    }
}
