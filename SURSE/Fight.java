import jdk.jshell.execution.JdiDefaultExecutionControl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Fight extends JFrame {
    private static Fight instanta;
    public boolean ability = false;
    public boolean attack = false;
    public List<Spell> listaLuptator;
    public  List<Spell> listaInamic;
    public  JProgressBar rightHealth;
    public  JProgressBar leftHealth;
    public JProgressBar rightManaBar;
    public JProgressBar leftManaBar;
    public  Enemy enemy;
    public int abilitateAleasa;
    public boolean fail = false;
    public boolean win = false;
    public JLabel text;


    public static Fight getInstance() {
        if (instanta == null) {
            instanta = new Fight();
        }
        return instanta;
    }

    public static void resetInstance() {
        instanta = null;
    }

    public void newEnemy() {
        enemy = new Enemy();

        rightHealth.setValue(enemy.current_life);
        rightHealth.setString("Health: " + enemy.current_life);

        rightManaBar.setValue(enemy.current_mana);
        rightManaBar.setString("Mana: " + enemy.current_mana);

        revalidate();
        repaint();

        ability = false;
        attack = false;
        fail = false;
        win = false;
    }


    public void abilityList() {
        listaLuptator = new ArrayList<>();
        int min = 3;
        int max = 6;

        //numar de abilitati generat aleator
        Random rand = new Random();
        int numar_abilitati = rand.nextInt((max - min) + 1) + min;

        //se adauga cel putin cate o abilitate de fiecare tip
        int damageLupta = rand.nextInt((50 - 30) + 1) + 30;
        listaLuptator.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
        damageLupta = rand.nextInt((45 - 25) + 1) + 25;
        listaLuptator.add(new Earth(damageLupta, rand.nextInt((damageLupta - 23) + 1) + 23));
        damageLupta = rand.nextInt((30 - 15) + 1) + 15;
        listaLuptator.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));

        // daca s-a generat un nr mai mare decat 3 se adaga aleator alte tipuri
        // de abilitati
        for (int i = 3; i < numar_abilitati; i++) {
            rand = new Random();
            int tip_abilitate = rand.nextInt(3);

            // 0 = fire, 1 = earth, 2 = ice
            if (tip_abilitate == 0) {
                damageLupta = rand.nextInt((50 - 30) + 1) + 30;
                listaLuptator.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
            } else if (tip_abilitate == 1) {
                damageLupta = rand.nextInt((45 - 25) + 1) + 25;
                listaLuptator.add(new Earth(damageLupta, rand.nextInt((damageLupta - 21) + 1) + 23));
            } else {
                damageLupta = rand.nextInt((30 - 20) + 1) + 20;
                listaLuptator.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));

            }
        }

        // pt ianmic se genereaza lista de abilitati

        listaInamic = new ArrayList<>();
        min = 3;
        max = 6;

        //numar de abilitati generat aleator
        numar_abilitati = rand.nextInt((max - min) + 1) + min;

        //se adauga cel putin cate o abilitate de fiecare tip
        damageLupta = rand.nextInt((50 - 30) + 1) + 30;
        listaInamic.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
        damageLupta = rand.nextInt((45 - 25) + 1) + 25;
        listaInamic.add(new Earth(damageLupta, rand.nextInt((damageLupta - 21) + 1) + 21));
        damageLupta = rand.nextInt((30 - 20) + 1) + 20;
        listaInamic.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));

        // daca s-a generat un nr mai mare decat 3 se adaga aleator alte tipuri
        // de abilitati
        for (int i = 3; i < numar_abilitati; i++) {
            rand = new Random();
            int tip_abilitate = rand.nextInt(3);

            // 0 = fire, 1 = earth, 2 = ice
            if (tip_abilitate == 0) {
                damageLupta = rand.nextInt((50 - 30) + 1) + 30;
                listaInamic.add(new Fire(damageLupta, rand.nextInt((damageLupta - 23) + 1) + 23));
            } else if (tip_abilitate == 1) {
                damageLupta = rand.nextInt((45 - 20) + 1) + 20;
                listaInamic.add(new Earth(damageLupta, rand.nextInt((damageLupta - 19) + 1) + 19));
            } else {
                damageLupta = rand.nextInt((30 - 20) + 1) + 20;
                listaInamic.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));
            }
        }
    }

    public void abilitateAtac() {

        Game game = Game.getInstance();

        // cat timp inamicul mai are viata
        if (enemy.current_life > 0 && game.character.current_life > 0) {
            if (listaLuptator.size() <= 0 && ability) {
                JOptionPane.showMessageDialog(null, "The character's ability list is empty");
            }

            if (attack || (listaLuptator.size() <= 0 && ability)) {
                if (listaLuptator.size() <= 0) {
                    JOptionPane.showMessageDialog(null, "By default, normal battle was chosen.");
                } else {
                    JOptionPane.showMessageDialog(null, "You chose a normal battle.");
                }

                enemy.reciveDamage(game.character.getDamage());
                rightHealth.setValue(enemy.getCurrent_life());
                rightHealth.setString("Health: " + enemy.getCurrent_life());
                revalidate();
                repaint();

            } else if (ability) {

//                System.out.println("Abilitatile disponibile sunt: ");
//                for (int i = 0; i < listaLuptator.size(); i++) {
//                    System.out.print(i + ")" + listaLuptator.get(i).tip_abilitate() + " " + listaLuptator.get(i));
//                }
//                System.out.println();

                Spell spell = listaLuptator.get(abilitateAleasa);

                String result = game.character.useAbility(spell, enemy);

                if (result.equals("IMUN")) {
                    //System.out.println("- " + listaLuptator.get(abilitateAleasa).getMana() + " mana");
                    game.character.current_mana = game.character.current_mana - spell.getMana();
                    if (!listaLuptator.isEmpty()) {
                        listaLuptator.remove(abilitateAleasa);
                    }

                } else if (result.equals("ESEC")) {
                    enemy.reciveDamage(game.character.getDamage());

                } else if (result.equals("APLICA_ABILITATE")) {
                    //System.out.println("- " + listaLuptator.get(abilitateAleasa).getMana() + " mana");
                    int damage1 = game.character.getDamage();

                    //System.out.println("Damageul atatcului normal: " + damage1);
                    damage1 += spell.getDamage();

                    //System.out.println("Pe langa damage-ul atatcului normal se adauga si damag-ul abilitatii ");
                    //System.out.println("Damage total: " + damage1);

                    text.setText("- " + listaLuptator.get(abilitateAleasa).getMana() + " mana");
                    text.setForeground(Color.BLUE);

                    // pun un timer pt ca textul sa fie temporar
                    Timer timer = new Timer(5000, e -> {
                        text.setText("");
                    });
                    timer.setRepeats(false);
                    timer.start();

                    enemy.reciveDamage(damage1);

                    game.character.current_mana = game.character.current_mana - spell.getMana();

                    if (!listaLuptator.isEmpty()) {
                        listaLuptator.remove(abilitateAleasa);
                    }
                }

                ability = false;

                rightHealth.setValue(enemy.getCurrent_life());
                rightHealth.setString("Health: " + enemy.getCurrent_life());
                leftManaBar.setValue(game.character.current_mana);
                leftManaBar.setString("Mana: " + game.character.current_mana);
                revalidate();
                repaint();

            }

            if (enemy.current_life <= 0) {
                JOptionPane.showMessageDialog(null, "Inamicul a fost invins");

                if (game.character.getCurrent_life() * 2 > 100) {
                    game.character.setCurrent_life(100);
                } else {
                    game.character.setCurrent_life(game.character.getCurrent_life() * 2);
                }

                game.character.setCurrent_mana(100);
                game.character.setKilledEnemies(game.character.getKilledEnemies() + 1);
//                System.out.println("Viata player-ului s-a dublat, devenind: " + game.character.getCurrent_life());
//                System.out.println("Mana s-a incarcat complet.");
//                System.out.println();

                leftManaBar.setValue(100);
                leftManaBar.setString("Mana: " + 100);
                leftHealth.setValue(game.character.current_life);
                leftHealth.setString("Health: " + game.character.current_life);

                win = true;
                return;
            }

//            System.out.println("Este randul inamicului sa atace.");
//            System.out.println();
            JOptionPane.showMessageDialog(null, "It's enemy turn.");

            setVisible(false);

            JFrame enemyTurn = new JFrame();

            enemyTurn.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            enemyTurn.setSize(300, 300);
            enemyTurn.setLayout(new FlowLayout());


            // 0 sau 1
            // 0- batalie normala
            // 1- abilitate

            JButton button = new JButton("Press to choose randomly.");
            button.setPreferredSize(new Dimension(200, 150));
            enemyTurn.add(button);

            JLabel label = new JLabel("");
            enemyTurn.add(label);

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Random randInamic = new Random();
                    int alegeInamic;

                    if (listaInamic.size() <= 0) {
                        //System.out.println("Lista de abilitati a inamicului e goala.");
                        label.setText("");
                        alegeInamic = 0;
                    } else {
                        alegeInamic = randInamic.nextInt(2);
                    }

                    // Aleatoriu 0 sau 1 pentru a decide între bătălie normală și cu abilitate
                    button.setEnabled(false);
                    button.setText("Wait for enemy to attack");

                    if (alegeInamic == 0) {
                        if (listaInamic.size() <= 0) {
                            label.setText("By default, normal battle was chosen because the ability list is empty.");
                        } else {
                            label.setText("Enemy chose a normal battle.");
                        }

                            game.character.reciveDamage(enemy.getDamage());
                            //System.out.println("Viata actuala a player-ului: " + game.character.getCurrent_life());
                            leftHealth.setValue(game.character.current_life);
                            leftHealth.setString("Health: " + game.character.current_life);

                            enemyTurn.dispose();

                            setVisible(true);
                            revalidate();
                            repaint();

                    } else {

                        //System.out.println("Inamicul a ales sa foloseasca o abilitate.");
                        label.setText("Ability was chosen!");

                        //System.out.println("Abilitatile disponibile sunt: ");
//                        for (int i = 0; i < listaInamic.size(); i++) {
//                            System.out.print(i + ")" + listaInamic.get(i).tip_abilitate() + " " + listaInamic.get(i));
//                        }
//                        System.out.println();

                        int alegeInamicAbilitate = randInamic.nextInt(listaInamic.size());

                        Spell spell = listaInamic.get(alegeInamicAbilitate);

                        String result = enemy.useAbility(spell, game.character);

                        if (result.equals("IMUN")) {
                            //System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
                            enemy.current_mana = enemy.current_mana - spell.getMana();
                            if (!listaInamic.isEmpty()) {
                                listaInamic.remove(alegeInamicAbilitate);
                            }

                        } else if (result.equals("ESEC")) {
                            //System.out.println("Se va aplica atatc normal");

                            game.character.reciveDamage(enemy.getDamage());
                            leftHealth.setValue(game.character.current_life);
                            leftHealth.setString("Health: " + game.character.current_life);


                        } else if (result.equals("APLICA_ABILITATE")) {
                            //System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
                            int damage1 = enemy.getDamage();

                            damage1 += spell.getDamage();

                            //System.out.println("Pe langa damage-ul normal se adauga si damag-ul abilitatii ");
                            //System.out.println("Damage total: " + damage1);

                            JOptionPane.showMessageDialog(null, "Total damage: " + damage1);

                            game.character.reciveDamage(damage1);

                            enemy.current_mana = enemy.current_mana - spell.getMana();

                            leftHealth.setValue(game.character.current_life);
                            leftHealth.setString("Health: " + game.character.current_life);
                            rightManaBar.setValue(enemy.getCurrent_mana());
                            rightManaBar.setString("Mana: " + enemy.getCurrent_mana());


                            if (!listaInamic.isEmpty()) {
                                listaInamic.remove(alegeInamicAbilitate);
                            }
                        }

                        //System.out.println("Viata actuala characterului: " + game.character.getCurrent_life());

                        enemyTurn.dispose();

                        setVisible(true);
                    }

                        if (enemy.current_life == 0) {
                            //System.out.println("Inamicul a fost invins");
                            //System.out.println();

                            // dublez viata si incarc mana la loc
                            if (game.character.getCurrent_life() * 2 <= 100) {
                                game.character.setCurrent_life(game.character.getCurrent_life() * 2);
                            } else {
                                game.character.setCurrent_life(100);
                            }

                            game.character.setCurrent_mana(100);
                            game.character.setKilledEnemies(game.character.getKilledEnemies() + 1);
//                            System.out.println("Viata player-ului s-a dublat, devenind: " + game.character.getCurrent_life());
//                            System.out.println("Mana s-a incarcat complet");
//                            System.out.println();

                        } else if (game.character.current_life == 0) {
//                            System.out.println("Jucatorul a fost invins");
//                            System.out.println();
//                            System.out.println("GAME OVER");

                            JOptionPane.showMessageDialog(null, "The player has been defeated");

                            dispose();
                            Map map = Map.getInstance();
                            map.dispose();

                            Lose lose = new Lose();
                            lose.setVisible(true);

                        }


                }
            });

            enemyTurn.setVisible(true);

            if (enemy.current_life == 0) {
//                System.out.println("Inamicul a fost invins");
//                System.out.println();

                // dublez viata si incarc mana la loc
                if (game.character.getCurrent_life() * 2 <= 100) {
                    game.character.setCurrent_life(game.character.getCurrent_life() * 2);
                } else {
                    game.character.setCurrent_life(100);
                }

                game.character.setCurrent_mana(100);
                game.character.setKilledEnemies(game.character.getKilledEnemies() + 1);
//                System.out.println("Viata player-ului s-a dublat, devenind: " + game.character.getCurrent_life());
//                System.out.println("Mana s-a incarcat complet");
//                System.out.println();

            } else if (game.character.current_life == 0) {
//                System.out.println("Jucatorul a fost invins");
//                System.out.println();
//                System.out.println("GAME OVER");

                JOptionPane.showMessageDialog(null, "The player has been defeated");

                dispose();
                Lose lose = new Lose();
                lose.setVisible(true);

            }
          }
    }


    public Fight() {
        super("Fight");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 3));
        setSize(800, 800);

        Game game = Game.getInstance();

        JPanel playerPanel = new JPanel();
        playerPanel.setLayout(new GridLayout(2, 1));

        ImageIcon imageIcon = new ImageIcon("imagini/player1.jpg");
        JLabel label = new JLabel(imageIcon);

        leftHealth = new JProgressBar(0, 100);
        leftHealth.setValue(game.character.getCurrent_life());
        leftHealth.setString("Health: " + game.character.getCurrent_life());
        leftHealth.setStringPainted(true); // Afișează textul pe bară
        leftHealth.setForeground(Color.GREEN);

        leftManaBar = new JProgressBar(0, 100);
        leftManaBar.setValue(game.character.getCurrent_mana());
        leftManaBar.setString("Mana: " + game.character.getCurrent_mana());
        leftManaBar.setStringPainted(true);
        leftManaBar.setForeground(new Color(0x8D021F));

        playerPanel.add(leftHealth);
        playerPanel.add(leftManaBar);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.add(label, BorderLayout.CENTER);
        leftPanel.add(playerPanel, BorderLayout.SOUTH);


        JPanel enemyPanel = new JPanel();
        enemyPanel.setLayout(new GridLayout(2, 1));

        ImageIcon imageIcon2 = new ImageIcon("imagini/enemy.jpg");
        JLabel label2 = new JLabel(imageIcon2);

        rightHealth = new JProgressBar(0, 100);
        rightHealth.setStringPainted(true);
        rightHealth.setForeground(Color.GREEN);

        rightManaBar = new JProgressBar(0, 100);
        rightManaBar.setStringPainted(true);
        rightManaBar.setForeground(new Color(0x8D021F));

        enemyPanel.add(rightHealth);
        enemyPanel.add(rightManaBar);

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        rightPanel.add(label2, BorderLayout.CENTER);
        rightPanel.add(enemyPanel, BorderLayout.SOUTH);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(null);

        JButton attackButton = new JButton("ATTACK");
        attackButton.setBounds(90, 300, 100, 50);

        JLabel gifLabel = new JLabel(new ImageIcon("imagini/gif1.gif"));
        gifLabel.setBounds(8, 80, 250, 150);
        middlePanel.add(gifLabel);

        JButton abilityButton = new JButton("ABILITY");
        abilityButton.setBounds(90, 400, 100, 50);

        JLabel gifLabel1 = new JLabel(new ImageIcon("imagini/gif3.gif"));
        gifLabel1.setBounds(8, 500, 250, 150);
        middlePanel.add(gifLabel1);

        text = new JLabel("");
        text.setFont(new Font("Arial", Font.PLAIN, 14));
        text.setHorizontalAlignment(SwingConstants.CENTER);
        text.setBounds(8, 600, 250, 150);
        middlePanel.add(text);

        attackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attack = true;
                abilitateAtac();
                attack = false;

                if(win) {
                    dispose();
                    revalidate();
                    repaint();
                    Map map = Map.getInstance();
                    map.setVisible(true);
                    map.revalidate();
                    map.repaint();
                }
            }
        });

        abilityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "You chose to use an ability!");
                ability = true;

                if(listaLuptator.isEmpty()) {
                 abilitateAtac();
                 ability = false;

                } else {
                    Ability ability1 = new Ability();
                    ability1.setVisible(true);
                }

                if(win) {
                    dispose();
                    revalidate();
                    repaint();
                    Map map = Map.getInstance();
                    map.healthField.setText(Integer.toString(game.character.getCurrent_life()));
                    map.manaField.setText(Integer.toString(game.character.getCurrent_mana()));
                    map.setVisible(true);
                    map.revalidate();
                    map.repaint();
                }
            }
        });

        middlePanel.add(attackButton);
        middlePanel.add(abilityButton);

        add(leftPanel);
        add(middlePanel);
        add(rightPanel);

    }

    public static void main(String[] args) {
        new Fight();
    }
}
