import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class Ability extends JFrame {
    public int abilitateAleasa;
    public JButton button0;
    public JButton button1;
    public JButton button2;
    public JButton button3;
    public JButton button4;
    public JButton button5;
    private List<JButton> listaButoane = new ArrayList<>();;

    public Ability() {
        super("Ability");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 700);

        Fight fight = Fight.getInstance();
        if (fight.listaLuptator.size() <= 3) {
            setLayout(new GridLayout(1, 3));
        } else {
            setLayout(new GridLayout(2, 3));
        }

        int i = 0;


        while (i < fight.listaLuptator.size()) {
            ImageIcon imageIcon = new ImageIcon();

            if(fight.listaLuptator.get(i).tip_abilitate().equals("Ice")) {
                imageIcon = new ImageIcon("imagini/ice10.jpeg");
            } else if(fight.listaLuptator.get(i).tip_abilitate().equals("Fire")) {
                imageIcon = new ImageIcon("imagini/fire3.jpeg");
            } else if(fight.listaLuptator.get(i).tip_abilitate().equals("Earth")) {
                imageIcon = new ImageIcon("imagini/earth3.jpeg");
            }

            JLabel label = new JLabel(imageIcon);

            JLabel nameLabel = new JLabel("Name:");
            JTextField nameField = new JTextField(fight.listaLuptator.get(i).tip_abilitate());
            nameField.setEditable(false);

            JLabel manaLabel = new JLabel("Mana cost:");
            JTextField manaField = new JTextField(Integer.toString(fight.listaLuptator.get(i).getMana()));
            manaField.setEditable(false);

            JLabel damageLabel = new JLabel("Damage:");
            JTextField damageField = new JTextField(Integer.toString(fight.listaLuptator.get(i).getDamage()));
            damageField.setEditable(false);

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(4, 2));
            panel.add(nameLabel);
            panel.add(nameField);
            panel.add(manaLabel);
            panel.add(manaField);
            panel.add(damageLabel);
            panel.add(damageField);


            JButton button = new JButton("SELECT");
            button.setPreferredSize(new Dimension(400, 50));

            if(fight.listaLuptator.get(i).tip_abilitate().equals("Ice")) {
                button.setBackground(Color.BLUE);
                button.setForeground(Color.WHITE);
            } else if(fight.listaLuptator.get(i).tip_abilitate().equals("Fire")) {
                button.setBackground(Color.RED);
                button.setForeground(Color.WHITE);
            } else if(fight.listaLuptator.get(i).tip_abilitate().equals("Earth")) {
                button.setBackground(Color.GREEN);
                button.setForeground(Color.WHITE);
            }

            panel.add(button);
            listaButoane.add(button);


            JPanel principalPanel = new JPanel();
            principalPanel.setLayout(new BorderLayout());
            principalPanel.add(label, BorderLayout.CENTER);
            principalPanel.add(panel, BorderLayout.SOUTH);

            //panel.add(principalPanel);
            add(principalPanel);

            i++;
        }


        for (i = 0; i < fight.listaLuptator.size(); i++) {
            int finalI = i;
            listaButoane.get(i).addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    abilitateAleasa = finalI;

                    System.out.println(abilitateAleasa);
                    Fight fight = Fight.getInstance();
                    fight.abilitateAleasa = abilitateAleasa;
                    fight.ability = true;
                    fight.abilitateAtac();

                    fight.ability = false;
                    dispose();
                    if(fight.win) {
                        fight.dispose();
                        fight.win = false;

                        Game game = Game.getInstance();

                        Map map = Map.getInstance();
                        map.healthField.setText(Integer.toString(game.character.getCurrent_life()));
                        map.manaField.setText(Integer.toString(game.character.getCurrent_mana()));
                        map.setVisible(true);
                        map.revalidate();
                        map.repaint();
                    }
                }
            });
        }

    setVisible(true);
    }

    public static void main(String[] args) {
        new Ability();
    }
}
