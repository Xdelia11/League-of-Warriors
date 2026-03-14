import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.channels.AsynchronousChannelGroup;
import java.util.Arrays;
import java.util.Random;


public class Map extends JFrame {

    private JLabel healthLabel, manaLabel, experienceLabel, levelLabel;
    private JButton northButton, southButton, westButton, eastButton;
    private static Map instanta;
    private JPanel gridPanel;
    public JTextField healthField, manaField;

    public static Map getInstance() {
        if (instanta == null) {
            instanta = new Map();
        }
        return instanta;
    }

    public static void resetInstance() {
        instanta = null;
    }

    public Map() {
        setTitle("Jocul de Luptă");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);

        setLayout(new BorderLayout());

        JPanel leftPanel1 = new JPanel();
        leftPanel1.setLayout(new GridLayout(4, 1));
        leftPanel1.setPreferredSize(new Dimension(200, 0));

        northButton = new JButton("NORTH");
        southButton = new JButton("SOUTH");
        eastButton = new JButton("EAST");
        westButton = new JButton("WEST");

        leftPanel1.add(northButton);
        leftPanel1.add(southButton);
        leftPanel1.add(eastButton);
        leftPanel1.add(westButton);

        JPanel leftPanel2 = new JPanel();
        leftPanel2.setLayout(new GridLayout(4, 2));
        leftPanel2.setPreferredSize(new Dimension(200, 0));

        Game game = Game.getInstance();
        System.out.println(game.character);

        JLabel levelLabel = new JLabel("Level:");
        JTextField levelField = new JTextField(Integer.toString(game.character.getLevel()));
        levelField.setEditable(false); // Numai pentru citire

        JLabel experienceLabel = new JLabel("Experience:");
        JTextField experienceField = new JTextField(Integer.toString(game.character.getExperience()));
        System.out.println(game.character.getExperience());

        experienceField.setEditable(false);

        JLabel healthLabel = new JLabel("Health:");
        healthField = new JTextField(Integer.toString(game.character.getCurrent_life()));
        healthField.setEditable(false);

        JLabel manaLabel = new JLabel("Mana:");
        manaField = new JTextField(Integer.toString(game.character.getCurrent_mana()));
        manaField.setEditable(false);


        leftPanel2.add(levelLabel);
        leftPanel2.add(levelField);
        leftPanel2.add(experienceLabel);
        leftPanel2.add(experienceField);
        leftPanel2.add(healthLabel);
        leftPanel2.add(healthField);
        leftPanel2.add(manaLabel);
        leftPanel2.add(manaField);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1));
        panel.add(leftPanel1);
        panel.add(leftPanel2);


        Random randGrid = new Random();

        // generez o harta de minim 3x3 si max 10x10
        final int[] n = {randGrid.nextInt((10 - 3) + 1) + 3};
        final int[] m = {randGrid.nextInt((10 - 3) + 1) + 3};
        System.out.println(n[0]);
        System.out.println(m[0]);

        final Grid[] grid = {Grid.generateGrid(n[0], m[0])};
        game.grid = grid[0];
        grid[0].setCharacter(game.character);
        grid[0].afisareTipuriCelule(grid[0]);


        if (grid[0].getCharacter() != null) {
            if (grid[0].getCharacter().getProfession().equals("Mage")) {
                grid[0].setCharacter(new Mage(grid[0].getCharacter().name, grid[0].getCharacter().experience, grid[0].getCharacter().level));
            } else if (grid[0].getCharacter().getProfession().equals("Warrior")) {
                grid[0].setCharacter(new Warrior(grid[0].getCharacter().name, grid[0].getCharacter().experience, grid[0].getCharacter().level));
            } else if (grid[0].getCharacter().getProfession().equals("Rogue")) {
                grid[0].setCharacter(new Rogue(grid[0].getCharacter().name, grid[0].getCharacter().experience, grid[0].getCharacter().level));
            }
        }

        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(n[0], m[0]));

        // dezactivez butonul, dar totusi vreau sa fie colorat
        UIManager.put("Button.disabledText", new Color(0xB47EDE));

        // Adăugarea celulelor în matrice
        for (int i = 0; i < n[0]; i++) {
            for (int j = 0; j < m[0]; j++) {
                JButton cell = new JButton("❔");
                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                cell.setEnabled(false);
                cell.setBackground(Color.LIGHT_GRAY);

                if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                    cell.setText("\uD83D\uDE42");
                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                    cell.setBackground(new Color(0x95CBD8));
                } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                    cell.setText("❌");
                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                    cell.setBackground(new Color(0x95CBD8));
                }

                gridPanel.add(cell);
            }
        }

        northButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    grid[0].goNorth();
                    grid[0].afisareTipuriCelule(grid[0]);

                    remove(gridPanel);

                    gridPanel = new JPanel();
                    gridPanel.setLayout(new GridLayout(n[0], m[0]));
                    grid[0].setCharacter(game.character);


                    for (int i = 0; i < n[0]; i++) {
                        for (int j = 0; j < m[0]; j++) {
                            JButton cell = new JButton("❔");
                            cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                            cell.setEnabled(false);
                            cell.setBackground(Color.LIGHT_GRAY);

                            if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                cell.setText("\uD83D\uDE42");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                cell.setBackground(new Color(0x95CBD8));
                            } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                cell.setText("❌");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                            }

                            gridPanel.add(cell);
                        }
                    }

                    healthField.setText(Integer.toString(grid[0].getCharacter().getCurrent_life()));
                    manaField.setText(Integer.toString(grid[0].getCharacter().getCurrent_mana()));

                    add(gridPanel, BorderLayout.CENTER);

                    revalidate();
                    repaint();
                    setVisible(true);

                    if (grid[0].getGeneratePortal() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the portal.");
                        game.nrGames++;
                        game.character = grid[0].getCharacter();
                        n[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        m[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        grid[0] = Grid.generateGrid(n[0], m[0]);

                        game.grid = grid[0];
                        grid[0].setCharacter(game.character);

                        grid[0].updateAtribute(grid[0]);

                        game.character = grid[0].getCharacter();

                        remove(gridPanel);

                        gridPanel = new JPanel();
                        gridPanel.setLayout(new GridLayout(n[0], m[0]));

                        for (int i = 0; i < n[0]; i++) {
                            for (int j = 0; j < m[0]; j++) {
                                JButton cell = new JButton("❔");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                                cell.setEnabled(false);
                                cell.setBackground(Color.LIGHT_GRAY);

                                if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                    cell.setText("\uD83D\uDE42");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                    cell.setBackground(new Color(0x95CBD8));
                                } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                    cell.setText("❌");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                }

                                gridPanel.add(cell);
                            }
                        }

                        levelField.setText(Integer.toString(grid[0].getCharacter().getLevel()));
                        experienceField.setText(Integer.toString(grid[0].getCharacter().getExperience()));

                        add(gridPanel, BorderLayout.CENTER);
                        revalidate();
                        repaint();
                        setVisible(true);
                        grid[0].afisareTipuriCelule(grid[0]);
                    } else if (grid[0].getGenerateSanctuary() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the sanctuary.");
                        grid[0].setGenerateSanctuary(false);

                        healthField.setText(Integer.toString(game.character.getCurrent_life()));
                        manaField.setText(Integer.toString(game.character.getCurrent_mana()));

                        revalidate();
                        repaint();
                        setVisible(true);

                    } else if (grid[0].getGenerateLupta() == true) {
                        JOptionPane.showMessageDialog(null, "You are on an enemy-type cell. The battle will begin!");

                        setVisible(false);
                        grid[0].setGenerateLupta(false);

                        Fight fight= Fight.getInstance();
                        fight.newEnemy();
                        fight.abilityList();
                        fight.setVisible(true);

                    }

                }
                catch (Exception e1) {
                    JOptionPane.showMessageDialog(null, "Invalid move! Try again");
                }
            }
        });

        southButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    grid[0].goSouth();
                    grid[0].afisareTipuriCelule(grid[0]);
                    grid[0].setCharacter(game.character);
                    remove(gridPanel);

                    gridPanel = new JPanel();
                    gridPanel.setLayout(new GridLayout(n[0], m[0]));


                    for (int i = 0; i < n[0]; i++) {
                        for (int j = 0; j < m[0]; j++) {
                            JButton cell = new JButton("❔");
                            cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                            cell.setEnabled(false);
                            cell.setBackground(Color.LIGHT_GRAY);

                            if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                cell.setText("\uD83D\uDE42");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                cell.setBackground(new Color(0x95CBD8));
                            } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                cell.setText("❌");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                            }

                            gridPanel.add(cell);
                        }
                    }
                    add(gridPanel, BorderLayout.CENTER);

                    healthField.setText(Integer.toString(grid[0].getCharacter().getCurrent_life()));
                    manaField.setText(Integer.toString(grid[0].getCharacter().getCurrent_mana()));

                    revalidate();
                    repaint();
                    setVisible(true);

                    if (grid[0].getGeneratePortal() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the portal.");
                        game.nrGames++;
                        game.character = grid[0].getCharacter();
                        n[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        m[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        grid[0] = Grid.generateGrid(n[0], m[0]);

                        game.grid = grid[0];
                        grid[0].setCharacter(game.character);

                        grid[0].updateAtribute(grid[0]);

                        game.character = grid[0].getCharacter();

                        remove(gridPanel);

                        gridPanel = new JPanel();
                        gridPanel.setLayout(new GridLayout(n[0], m[0]));


                        for (int i = 0; i < n[0]; i++) {
                            for (int j = 0; j < m[0]; j++) {
                                JButton cell = new JButton("❔");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                                cell.setEnabled(false);
                                cell.setBackground(Color.LIGHT_GRAY);

                                if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                    cell.setText("\uD83D\uDE42");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                    cell.setBackground(new Color(0x95CBD8));
                                } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                    cell.setText("❌");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                }

                                gridPanel.add(cell);
                            }
                        }

                        levelField.setText(Integer.toString(grid[0].getCharacter().getLevel()));
                        experienceField.setText(Integer.toString(grid[0].getCharacter().getExperience()));

                        add(gridPanel, BorderLayout.CENTER);
                        revalidate();
                        repaint();
                        setVisible(true);
                        grid[0].afisareTipuriCelule(grid[0]);
                    } else if (grid[0].getGenerateSanctuary() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the sanctuary.");
                        grid[0].setGenerateSanctuary(false);

                        healthField.setText(Integer.toString(game.character.getCurrent_life()));
                        manaField.setText(Integer.toString(game.character.getCurrent_mana()));

                        revalidate();
                        repaint();
                        setVisible(true);

                    } else if (grid[0].getGenerateLupta() == true) {
                        JOptionPane.showMessageDialog(null, "You are on an enemy-type cell. The battle will begin!");
                        grid[0].setGenerateLupta(false);

                        setVisible(false);

                        Fight fight= Fight.getInstance();
                        fight.newEnemy();
                        fight.abilityList();
                        fight.setVisible(true);

                    }


                }
                catch (Exception e2) {
                    JOptionPane.showMessageDialog(null, "Invalid move! Try again");
                }
            }
        });

        eastButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    grid[0].goEast();
                    grid[0].afisareTipuriCelule(grid[0]);
                    grid[0].setCharacter(game.character);

                    remove(gridPanel);

                    gridPanel = new JPanel();
                    gridPanel.setLayout(new GridLayout(n[0], m[0]));

                    for (int i = 0; i < n[0]; i++) {
                        for (int j = 0; j < m[0]; j++) {
                            JButton cell = new JButton("❔");
                            cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                            cell.setEnabled(false);
                            cell.setBackground(Color.LIGHT_GRAY);

                            if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                cell.setText("\uD83D\uDE42");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                cell.setBackground(new Color(0x95CBD8));
                            } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                cell.setText("❌");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                            }

                            gridPanel.add(cell);
                        }
                    }

                    healthField.setText(Integer.toString(grid[0].getCharacter().getCurrent_life()));
                    manaField.setText(Integer.toString(grid[0].getCharacter().getCurrent_mana()));

                    add(gridPanel, BorderLayout.CENTER);

                    revalidate();
                    repaint();
                    setVisible(true);

                    if (grid[0].getGeneratePortal() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the portal.");
                        game.nrGames++;
                        game.character = grid[0].getCharacter();
                        n[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        m[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        grid[0] = Grid.generateGrid(n[0], m[0]);

                        game.grid = grid[0];
                        grid[0].setCharacter(game.character);

                        grid[0].updateAtribute(grid[0]);

                        game.character = grid[0].getCharacter();

                        remove(gridPanel);

                        gridPanel = new JPanel();
                        gridPanel.setLayout(new GridLayout(n[0], m[0]));

                        for (int i = 0; i < n[0]; i++) {
                            for (int j = 0; j < m[0]; j++) {

                                JButton cell = new JButton("❔");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                //cell.setPreferredSize(new Dimension(100, 100));

                                cell.setEnabled(false);
                                cell.setBackground(Color.LIGHT_GRAY);

                                if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                    cell.setText("\uD83D\uDE42");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                    cell.setBackground(new Color(0x95CBD8));
                                } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                    cell.setText("❌");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                }

                                gridPanel.add(cell);
                            }
                        }

                        levelField.setText(Integer.toString(grid[0].getCharacter().getLevel()));
                        experienceField.setText(Integer.toString(grid[0].getCharacter().getExperience()));

                        add(gridPanel, BorderLayout.CENTER);
                        revalidate();
                        repaint();
                        setVisible(true);
                        grid[0].afisareTipuriCelule(grid[0]);
                    } else if (grid[0].getGenerateSanctuary() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the sanctuary.");
                        grid[0].setGenerateSanctuary(false);

                        healthField.setText(Integer.toString(game.character.getCurrent_life()));
                        manaField.setText(Integer.toString(game.character.getCurrent_mana()));

                        revalidate();
                        repaint();
                        setVisible(true);

                    } else if (grid[0].getGenerateLupta() == true) {
                        JOptionPane.showMessageDialog(null, "You are on an enemy-type cell. The battle will begin!");

                        grid[0].setGenerateLupta(false);
                        //Fight fight = new Fight();
                        setVisible(false);
                        Fight fight= Fight.getInstance();
                        fight.newEnemy();
                        fight.abilityList();
                        fight.setVisible(true);
                    }


                }
                catch (Exception e3) {
                    JOptionPane.showMessageDialog(null, "Invalid move! Try again");
                }
            }
        });

        westButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    grid[0].goWest();
                    grid[0].afisareTipuriCelule(grid[0]);

                    remove(gridPanel);

                    gridPanel = new JPanel();
                    gridPanel.setLayout(new GridLayout(n[0], m[0]));
                    grid[0].setCharacter(game.character);


                    for (int i = 0; i < n[0]; i++) {
                        for (int j = 0; j < m[0]; j++) {
                            JButton cell = new JButton("❔");
                            cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                            cell.setEnabled(false);
                            cell.setBackground(Color.LIGHT_GRAY);

                            if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                cell.setText("\uD83D\uDE42");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                cell.setBackground(new Color(0x95CBD8));
                            } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                cell.setText("❌");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                            }

                            gridPanel.add(cell);
                        }
                    }


                    healthField.setText(Integer.toString(grid[0].getCharacter().getCurrent_life()));
                    manaField.setText(Integer.toString(grid[0].getCharacter().getCurrent_mana()));

                    add(gridPanel, BorderLayout.CENTER);

                    revalidate();
                    repaint();
                    setVisible(true);

                    if (grid[0].getGeneratePortal() == true) {
                        JOptionPane.showMessageDialog(null, "You have entered the portal.");
                        game.nrGames++;
                        game.character = grid[0].getCharacter();
                        n[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        m[0] = randGrid.nextInt((10 - 3) + 1) + 3;
                        grid[0] = Grid.generateGrid(n[0], m[0]);

                        game.grid = grid[0];
                        grid[0].setCharacter(game.character);

                        grid[0].updateAtribute(grid[0]);

                        game.character = grid[0].getCharacter();

                        remove(gridPanel);

                        gridPanel = new JPanel();
                        gridPanel.setLayout(new GridLayout(n[0], m[0]));

                        for (int i = 0; i < n[0]; i++) {
                            for (int j = 0; j < m[0]; j++) {
                                JButton cell = new JButton("❔");
                                cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

                                cell.setEnabled(false);
                                cell.setBackground(Color.LIGHT_GRAY);
                                if (grid[0].get(i).get(j).getCellType() == CellEntityType.PLAYER) {
                                    cell.setText("\uD83D\uDE42");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                    cell.setBackground(new Color(0x95CBD8));
                                } else if (grid[0].get(i).get(j).getCellType() == CellEntityType.VOID && grid[0].get(i).get(j).getVizitat() == 1) {
                                    cell.setText("❌");
                                    cell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                                }

                                gridPanel.add(cell);
                            }
                        }

                        levelField.setText(Integer.toString(grid[0].getCharacter().getLevel()));
                        experienceField.setText(Integer.toString(grid[0].getCharacter().getExperience()));

                        add(gridPanel, BorderLayout.CENTER);
                        revalidate();
                        repaint();
                        setVisible(true);
                        grid[0].afisareTipuriCelule(grid[0]);
                    } else if (grid[0].getGenerateSanctuary() == true) {

                        JOptionPane.showMessageDialog(null, "You have entered the sanctuary.");
                        grid[0].setGenerateSanctuary(false);

                        healthField.setText(Integer.toString(game.character.getCurrent_life()));
                        manaField.setText(Integer.toString(game.character.getCurrent_mana()));

                        revalidate();
                        repaint();
                        setVisible(true);


                    } else if (grid[0].getGenerateLupta() == true) {
                        JOptionPane.showMessageDialog(null, "You are on an enemy-type cell. The battle will begin!");
                        grid[0].setGenerateLupta(false);

                        setVisible(false);
                        Fight fight= Fight.getInstance();
                        fight.newEnemy();
                        fight.abilityList();
                        fight.setVisible(true);

                    }

                }
                catch (Exception e4) {
                    JOptionPane.showMessageDialog(null, "Invalid move! Try again");
                }
            }
        });

        add(gridPanel, BorderLayout.CENTER);
        add(panel, BorderLayout.WEST);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Map();
    }
}

