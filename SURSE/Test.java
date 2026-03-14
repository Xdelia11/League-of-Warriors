import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Test {

    public static void main(String[] args) throws Exception {
        Game game = Game.getInstance();
        //Game game = new Game();
        game.run();

        // generarea unei harti de 5x5
        Grid grid = Grid.generateGrid(5, 5);

        // setarea player-ului
        grid.setPlayerCell(new Cell(0, 0, CellEntityType.PLAYER, 0));
        grid.get(0).set(0, grid.getPlayerCell());

        // suprascrierea hartii
        grid.get(0).set(1, new Cell(0, 1, CellEntityType.VOID, 0));
        grid.get(0).set(2, new Cell(0, 2, CellEntityType.VOID, 0));
        grid.get(0).set(3, new Cell(0, 3, CellEntityType.SANCTUARY, 0));
        grid.get(0).set(4, new Cell(0, 4, CellEntityType.VOID, 0));
        grid.get(1).set(0, new Cell(1, 0, CellEntityType.VOID, 0));
        grid.get(1).set(1, new Cell(1, 1, CellEntityType.VOID, 0));
        grid.get(1).set(2, new Cell(1, 2, CellEntityType.VOID, 0));
        grid.get(1).set(3, new Cell(1, 3, CellEntityType.SANCTUARY, 0));
        grid.get(1).set(4, new Cell(1, 4, CellEntityType.VOID, 0));
        grid.get(2).set(0, new Cell(2, 0, CellEntityType.SANCTUARY, 0));
        grid.get(2).set(1, new Cell(2, 1, CellEntityType.VOID, 0));
        grid.get(2).set(2, new Cell(2, 2, CellEntityType.VOID, 0));
        grid.get(2).set(3, new Cell(2, 3, CellEntityType.VOID, 0));
        grid.get(2).set(4, new Cell(2, 4, CellEntityType.VOID, 0));
        grid.get(3).set(0, new Cell(3, 0, CellEntityType.VOID, 0));
        grid.get(3).set(1, new Cell(3, 1, CellEntityType.VOID, 0));
        grid.get(3).set(2, new Cell(3, 2, CellEntityType.VOID, 0));
        grid.get(3).set(3, new Cell(3, 3, CellEntityType.VOID, 0));
        grid.get(3).set(4, new Cell(3, 4, CellEntityType.ENEMY, 0));
        grid.get(4).set(0, new Cell(4, 0, CellEntityType.VOID, 0));
        grid.get(4).set(1, new Cell(4, 1, CellEntityType.VOID, 0));
        grid.get(4).set(2, new Cell(4, 2, CellEntityType.VOID, 0));
        grid.get(4).set(3, new Cell(4, 3, CellEntityType.SANCTUARY, 0));
        grid.get(4).set(4, new Cell(4, 4, CellEntityType.PORTAL, 0));


        game.grid = grid;
        grid.setCharacter(game.character);

        // in functie de caracterul selectat se creaza Mage/Warrior/Rogue
        if (grid.getCharacter().getProfession().equals("Mage")) {
            grid.setCharacter(new Mage(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
        } else if (grid.getCharacter().getProfession().equals("Warrior")) {
            grid.setCharacter(new Warrior(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
        } else if (grid.getCharacter().getProfession().equals("Rogue")) {
            grid.setCharacter( new Rogue(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
        }

        Scanner scannerAsteptare = new Scanner(System.in);
        System.out.println("Introdu orice pentru a trece la generarea hartii: ");
        scannerAsteptare.next();

        if (grid.getGameOver() == false){
            Grid.afisare(grid);
        }
        System.out.println();

        while (grid.getGameOver() == false) {
            // Testăm deplasările jucătorului
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Tasteaza A, S, W, D, Q: ");
                System.out.println("A - West");
                System.out.println("S - South");
                System.out.println("W - North");
                System.out.println("D - East");
                System.out.println("Q - Quit");
                game.afisare_optiuni(grid.getPlayerCell().getOx(), grid.getPlayerCell().getOy());

                String move = sc.nextLine();

                int nr_invald = 0;
                boolean valid = false;
                while (nr_invald < 10 && valid == false) {
                    if (!move.equals("A") && !move.equals("S") && !move.equals("W") && !move.equals("D") && !move.equals("Q")) {
                        System.out.println("Mutare invalida! Incearca iar!");
                        move = sc.nextLine();
                        nr_invald++;
                    } else {
                        valid = true;
                    }
                }

                if (nr_invald == 10) {
                    System.out.println("Prea multe mutari inavlide. Jocul se opreste automat!");
                    return;
                }

                if (move.equals("A")) {
                    grid.goWest();
                }

                if (move.equals("S")) {
                    grid.goSouth();
                }

                if (move.equals("W")) {
                    grid.goNorth();
                }

                if (move.equals("D")) {
                    grid.goEast();
                }

                if (move.equals("Q")) {
                    return;
                }

                if (grid.getGeneratePortal() == true) {
                    game.nrGames++;
                    System.out.println("Maps completed: " + game.nrGames);
                    System.out.println();
                    Random randGrid = new Random();
                    int n = randGrid.nextInt((10 - 3) + 1) + 3;
                    int m = randGrid.nextInt((10 - 3) + 1) + 3;
                    grid = Grid.generateGrid(n, m);

                    game.grid = grid;
                    grid.setCharacter(game.character);

                    if (grid.getCharacter().getProfession().equals("Mage")) {
                        grid.setCharacter( new Mage(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
                        grid.getCharacter().Charisma += 20;
                        grid.getCharacter().Dexterity += 5;
                        grid.getCharacter().Strength += 5;
                    } else if (grid.getCharacter().getProfession().equals("Warrior")) {
                        grid.setCharacter( new Warrior(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
                        grid.getCharacter().Charisma += 20;
                        grid.getCharacter().Dexterity += 5;
                        grid.getCharacter().Strength += 5;
                    } else if (grid.getCharacter().getProfession().equals("Rogue")) {
                        grid.setCharacter( new Rogue(grid.getCharacter().name, grid.getCharacter().experience, grid.getCharacter().level));
                        grid.getCharacter().Charisma += 5;
                        grid.getCharacter().Dexterity += 20;
                        grid.getCharacter().Strength += 5;
                    }
                }

                if (grid.getGameOver() == false) {

                    System.out.println("Introdu orice pentru a trece la generarea hartii: ");
                    scannerAsteptare.next();

                    Grid.afisare(grid);
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


}
