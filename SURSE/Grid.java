import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class Grid extends ArrayList<ArrayList<Cell>>  {
    private int lungime;
    private int latime;
    private Character character;
    private Cell playerCell;
    private boolean gameOver = false;
    private boolean generatePortal = false;
    private boolean generateSanctuary = false;
    private boolean generateLupta = false;

    public boolean getGameOver(){
        return gameOver;
    }

    public boolean getGenerateSanctuary(){
        return generateSanctuary;
    }

    public void setGenerateSanctuary(boolean generateSanctuary){
        this.generateSanctuary = generateSanctuary;
    }

    public void setGenerateLupta(boolean generateLupta){
        this.generateLupta = generateLupta;
    }

    public boolean getGenerateLupta(){
        return generateLupta;
    }


    private Grid(int lungime, int latime) {
        this.lungime = lungime;
        this.latime = latime;
    }

    public boolean getGeneratePortal() {
        return generatePortal;
    }

    public int getLungime() {
        return lungime;
    }

    public int getLatime() {
        return latime;
    }

    public Character getCharacter() {
        return character;
    }

    public void setCharacter(Character character) {
        this.character = character;
    }

    public void setPlayerCell(Cell playerCell) {
        this.playerCell = playerCell;
    }

    public Cell getPlayerCell() {
        return playerCell;
    }

    public static void afisare(Grid grid) {
        System.out.println();
        for (ArrayList<Cell> row : grid) {
            for (Cell cell : row) {
                if (cell.getCellType() == CellEntityType.PLAYER) {
                    System.out.print("P" + " ");
                } else if (cell.getCellType() == CellEntityType.VOID && cell.getVizitat()  == 1) {
                    System.out.print("V" + " ");
                } else {
                    System.out.print("N" + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static Grid generateGrid(int lungime, int latime) {
        int i, j;

        if (lungime > 10 || latime > 10) {
            throw new IllegalArgumentException("Dimensiunea maximă este 10x10");
        }

        Grid grid = new Grid(lungime, latime);
        //grid.generateCells();

        Random rand = new Random();

        for (i = 0; i < lungime; i++) {
            ArrayList<Cell> row = new ArrayList<>();
            for (j = 0; j < latime; j++) {
                row.add(new Cell(i, j, CellEntityType.VOID, 0));
            }
            grid.add(row);
        }

        // plasez cel putin 2 sanctuare
        int nr = 0;

        while (nr < 2) {
            int Ox = rand.nextInt(lungime);
            int Oy = rand.nextInt(latime);

            // Plasăm doar în celule goale
            if (grid.get(Ox).get(Oy).getCellType() == CellEntityType.VOID) {
                grid.get(Ox).set(Oy, new Cell(Ox, Oy, CellEntityType.SANCTUARY, 0));
                nr++;
            }
        }

        // plasez cel putin 4 inamici
        nr = 0;

        while (nr < 4) {
            int Ox = rand.nextInt(lungime);
            int Oy = rand.nextInt(latime);

            // Plasăm doar în celule goale
            if (grid.get(Ox).get(Oy).getCellType() == CellEntityType.VOID) {
                grid.get(Ox).set(Oy, new Cell(Ox, Oy, CellEntityType.ENEMY, 0));
                nr++;
            }
        }

        // plasez un portal

        nr =  0;
        while (nr < 1) {
            int Ox = rand.nextInt(lungime);
            int Oy = rand.nextInt(latime);

            // Plasăm doar în celule goale
            if (grid.get(Ox).get(Oy).getCellType() == CellEntityType.VOID) {
                grid.get(Ox).set(Oy, new Cell(Ox, Oy, CellEntityType.PORTAL, 0));
                nr++;
            }
        }


        // plasez un player

        nr = 0;

        while (nr < 1) {
            int Ox = rand.nextInt(lungime);
            int Oy = rand.nextInt(latime);

            // Plasăm jucătorul doar într-o celulă goală
            if (grid.get(Ox).get(Oy).getCellType() == CellEntityType.VOID) {
                grid.playerCell = new Cell(Ox, Oy, CellEntityType.PLAYER, 0);
                grid.get(Ox).set(Oy, grid.playerCell);
                nr++;
            }
        }


        // punem aleatoriu in celelalte celule

        nr = 0;

        // pt generarea aleatorie si a tipului de celule
        // portal = 0
        // sanctuar = 1
        // inamic = 2


        // cate celule void pastrez
        int nrVoid = rand.nextInt(latime * lungime - 8);

        while (nr < (lungime * latime - 8 - nrVoid)) {
            int Ox = rand.nextInt(lungime);
            int Oy = rand.nextInt(latime);
            int tip = rand.nextInt(2);

            if (grid.get(Ox).get(Oy).getCellType() == CellEntityType.VOID) {

                if (tip == 0) {
                    grid.get(Ox).set(Oy, new Cell(Ox, Oy, CellEntityType.SANCTUARY, 0));
                }

                if (tip == 1) {
                    grid.get(Ox).set(Oy, new Cell(Ox, Oy, CellEntityType.ENEMY, 0));
                }
                nr++;
            }
        }

        return grid;
    }

    public void descoperire1(int Ox, int Oy) {
        if (this.get(Ox).get(Oy).getCellType() == CellEntityType.PORTAL) {
            //System.out.println("Player-ul a intrat in portal");
            character.experience += character.level * 5;
            character.level += 1;
            //System.out.println("Nivel player: " + character.level);
            //System.out.println("Experienta player: " + character.experience);
            generatePortal = true;
            //nrGames + = 1;

        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.SANCTUARY) {
            System.out.println("Player-ul se afla intr-o celula de tip santuar");
            Random viataMana = new Random();
            character.regenerateLife(viataMana.nextInt((50 - 1) + 1));
            character.regenerateMana(viataMana.nextInt((50 -1) + 1));
            System.out.println("Mana dupa regenerare: " + character.getCurrent_mana());
            System.out.println("Viata dupa regenerare: " + character.getCurrent_life());
            System.out.println();
            generateSanctuary = true;

        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.ENEMY) {
            //System.out.println("Suntem pe o celula de tip enemy. Lupta va incepe");
            generateLupta = true;

//            Enemy enemy = new Enemy();
//
//            // lista de abilitati
//            List<Spell> listaLuptator = new ArrayList<>();
//            int min = 3;
//            int max = 6;
//
//            //numar de abilitati generat aleator
//            Random rand = new Random();
//            int numar_abilitati = rand.nextInt((max - min) + 1) + min;
//
//            //se adauga cel putin cate o abilitate de fiecare tip
//            int damageLupta = rand.nextInt((50 - 30) + 1) + 30;
//            listaLuptator.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
//            damageLupta = rand.nextInt((45 - 25) + 1) + 25;
//            listaLuptator.add(new Earth(damageLupta, rand.nextInt((damageLupta - 23) + 1) + 23));
//            damageLupta = rand.nextInt((30 - 15) + 1) + 15;
//            listaLuptator.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));
//
//            // daca s-a generat un nr mai mare decat 3 se adaga aleator alte tipuri
//            // de abilitati
//            for (int i = 3; i < numar_abilitati; i++) {
//                rand = new Random();
//                int tip_abilitate = rand.nextInt(3);
//
//                // 0 = fire, 1 = earth, 2 = ice
//                if (tip_abilitate == 0) {
//                    damageLupta = rand.nextInt((50 - 30) + 1) + 30;
//                    listaLuptator.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
//                } else if (tip_abilitate == 1) {
//                    damageLupta = rand.nextInt((45 - 25) + 1) + 25;
//                    listaLuptator.add(new Earth(damageLupta, rand.nextInt((damageLupta - 21) + 1) + 23));
//                } else {
//                    damageLupta = rand.nextInt((30 - 20) + 1) + 20;
//                    listaLuptator.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));
//
//                }
//            }
//
//
//            // pt ianmic se genereaza lista de abilitati
//
//            List<Spell> listaInamic = new ArrayList<>();
//            min = 3;
//            max = 6;
//
//            //numar de abilitati generat aleator
//            numar_abilitati = rand.nextInt((max - min) + 1) + min;
//
//            //se adauga cel putin cate o abilitate de fiecare tip
//            damageLupta = rand.nextInt((50 - 30) + 1) + 30;
//            listaInamic.add(new Fire(damageLupta, rand.nextInt((damageLupta - 25) + 1) + 25));
//            damageLupta = rand.nextInt((45 - 25) + 1) + 25;
//            listaInamic.add(new Earth(damageLupta, rand.nextInt((damageLupta - 21) + 1) + 21));
//            damageLupta = rand.nextInt((30 - 20) + 1) + 20;
//            listaInamic.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));
//
//            // daca s-a generat un nr mai mare decat 3 se adaga aleator alte tipuri
//            // de abilitati
//            for (int i = 3; i < numar_abilitati; i++) {
//                rand = new Random();
//                int tip_abilitate = rand.nextInt(3);
//
//                // 0 = fire, 1 = earth, 2 = ice
//                if (tip_abilitate == 0) {
//                    damageLupta = rand.nextInt((50 - 30) + 1) + 30;
//                    listaInamic.add(new Fire(damageLupta, rand.nextInt((damageLupta - 23) + 1) + 23));
//                } else if (tip_abilitate == 1) {
//                    damageLupta = rand.nextInt((45 - 20) + 1) + 20;
//                    listaInamic.add(new Earth(damageLupta, rand.nextInt((damageLupta - 19) + 1) + 19));
//                } else {
//                    damageLupta = rand.nextInt((30 - 20) + 1) + 20;
//                    listaInamic.add(new Ice(damageLupta, rand.nextInt((damageLupta - 13) + 1) + 13));
//                }
//            }
//
//            // cat timp inamicul mai are viata
//            while (enemy.current_life > 0 && character.current_life > 0) {
////                System.out.println();
////                System.out.println("Alege 1 sau 2: ");
////                System.out.println("1.Batalie normala");
////                System.out.println("2.Foloseste abilitate");
////                System.out.println();
////                System.out.println("Viata player " + character.current_life);
////                System.out.println("Mana player: " + character.current_mana);
////                System.out.println("Viata inamic: " + enemy.current_life);
////                System.out.println("Mana inamic: " + enemy.current_mana);
//
//                Scanner in = new Scanner(System.in);
//                int batalie;
//                int ok = 0;
//
//                while (ok == 0) {
//                    if (in.hasNextInt()) {
//
//                        batalie = in.nextInt();
//
//                        if (listaLuptator.size() <= 0 && batalie == 2) {
//                            System.out.println("Lista de abilitati a characterului e goala.");
//                            batalie = 1;
//                        } else {
//
//                            while (batalie < 1 || batalie > 2) {
//                                System.out.println("Optiune invalida. Alege 1 sau 2");
//                                if (in.hasNextInt()) {
//                                    batalie = in.nextInt();
//                                } else {
//                                    System.out.println("Valoarea introdusa nu este numar intreg.");
//                                    in.next();
//                                }
//                            }
//                        }
//
//                        if (batalie == 1) {
//                            if (listaLuptator.size() <= 0){
//                                System.out.println("S-a ales implicit batalie normala.");
//                            } else {
//                                System.out.println("Ai ales batalie normala.");
//                            }
//                            System.out.println();
//                            ok = 1;
//
//                            //int damage1 = character.getDamage();
//                            enemy.reciveDamage(character.getDamage());
//                            System.out.println("Viata actuala a inamicului: " + enemy.getCurrent_life());
//                        } else if (batalie == 2) {
//                            System.out.println("Ai ales sa foloseste abilitate.");
//                            ok = 1;
//
//                            System.out.println("Abilitatile disponibile sunt: ");
//                            for (int i = 0; i < listaLuptator.size(); i++) {
//                                System.out.print(i + ")" + listaLuptator.get(i).tip_abilitate() + " " + listaLuptator.get(i));
//                            }
//                            System.out.println();
//
//                            System.out.println("Alege o abilitate: ");
//
//                            Scanner in2 = new Scanner(System.in);
//                            int ok2 = 0;
//                            int abilitate;
//
//                            while (ok2 == 0) {
//                                if (in2.hasNextInt()) {
//                                    abilitate = in2.nextInt();
//
//                                    while (abilitate < 0 || abilitate >= listaLuptator.size()) {
//                                        //System.out.println(listaLuptator.size());
//                                        System.out.println("Optiune invalida.");
//                                        if (in2.hasNextInt()) {
//                                            abilitate = in2.nextInt();
//                                        } else {
//                                            System.out.println("Valoarea introdusa nu este numar intreg.");
//                                            in2.next();
//                                        }
//                                    }
//
//                                    ok2 = 1;
//
//                                    Spell spell = listaLuptator.get(abilitate);
//
//                                    String result = character.useAbility(spell, enemy);
//
//                                    if ( result.equals("IMUN")) {
//                                        System.out.println("- " + listaLuptator.get(abilitate).getMana() + " mana");
//                                        character.current_mana = character.current_mana - spell.getMana();
//                                        if (!listaLuptator.isEmpty()) {
//                                            listaLuptator.remove(abilitate);
//                                        }
//
//                                    } else if (result.equals("ESEC")) {
//                                        System.out.println("Se va aplica atatc normal");
//
//                                        enemy.reciveDamage(character.getDamage());
//
//                                    } else if (result.equals("APLICA_ABILITATE")) {
//
//                                        System.out.println("- " + listaLuptator.get(abilitate).getMana() + " mana");
//                                        int damage1 = character.getDamage();
//
//                                        System.out.println("Damageul atatcului normal: " + damage1);
//                                        damage1 += spell.getDamage();
//
//                                        System.out.println("Pe langa damage-ul atatcului normal se adauga si damag-ul abilitatii ");
//                                        System.out.println("Damage total: " + damage1);
//
//                                        enemy.reciveDamage(damage1);
//
//                                        character.current_mana = character.current_mana - spell.getMana();
//
//                                        if (!listaLuptator.isEmpty()) {
//                                            listaLuptator.remove(abilitate);
//                                        }
//                                    }
//
//                                    System.out.println("Viata actuala a inamicului: " + enemy.getCurrent_life());
//                                    //System.out.println("Viata actuala a jucatorului: " + character.getCurrent_life());
//
//                                } else {
//                                    System.out.println("Valoarea introdusa nu este numar intreg.");
//                                    in2.next();
//                                }
//                            }
//
//                        }
//
//                    } else {
//                        System.out.println("Valoarea introdusa nu este numar intreg.");
//                        in.next();
//                    }
//                }
//
//                if (enemy.current_life <= 0 ) {
//                    System.out.println("Inamicul a fost invins.");
//                    System.out.println();
//
//                    if (character.getCurrent_life() * 2 > 100) {
//                        character.setCurrent_life(100);
//                    } else {
//                        character.setCurrent_life(character.getCurrent_life() * 2);
//                    }
//
//                    character.setCurrent_mana(100);
//                    System.out.println("Viata player-ului s-a dublat, devenind: " + character.getCurrent_life());
//                    System.out.println("Mana s-a incarcat complet.");
//                    System.out.println();
//                    return;
//                }
//
//                Scanner scannerAsteptare = new Scanner(System.in);
//                System.out.println();
//                System.out.println("Introdu orice pentru a urma randul inamicului: ");
//                scannerAsteptare.next();
//
//                System.out.println ("Este randul inamicului sa atace.");
//                System.out.println();
//
//                Random randInamic = new Random();
//
//                // 0 sau 1
//                // 0- batalie normala
//                // 1- abilitate
//                int alegeInamic;
//
//                if (listaInamic.size() <=0 ) {
//                    System.out.println("Lista de abilitati a inamicului e goala.");
//                    alegeInamic = 0;
//                } else {
//                    alegeInamic = randInamic.nextInt(2);
//                }
//
//
//                if (alegeInamic == 0) {
//                    if (listaInamic.size() <= 0) {
//                      System.out.println("S-a ales inplicit batalie normala.");
//                    } else {
//                        System.out.println("Inamicul a ales batalie normala.");
//                    }
//                    System.out.println();
//
//                    character.reciveDamage(enemy.getDamage());
//                    System.out.println("Viata actuala a player-ului: " + character.getCurrent_life());
//                } else {
//
//                    System.out.println("Inamicul a ales sa foloseasca o abilitate.");
//
//                    System.out.println("Abilitatile disponibile sunt: ");
//                    for (int i = 0; i < listaInamic.size(); i++) {
//                        System.out.print(i + ")" + listaInamic.get(i).tip_abilitate() + " " + listaInamic.get(i));
//                    }
//                    System.out.println();
//
//                    int alegeInamicAbilitate = randInamic.nextInt(listaInamic.size());
//                    System.out.println("Inamicul a ales abilitatea: " + alegeInamicAbilitate);
//
//                    Spell spell = listaInamic.get(alegeInamicAbilitate);
//
//                    String result = enemy.useAbility(spell, character);
//
//                    if (result.equals("IMUN")) {
//                        System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
//                        enemy.current_mana = enemy.current_mana - spell.getMana();
//                        if (!listaInamic.isEmpty()) {
//                            listaInamic.remove(alegeInamicAbilitate);
//                        }
//
//                    } else if (result.equals("ESEC")) {
//                        System.out.println("Se va aplica atatc normal");
//
//                        character.reciveDamage(enemy.getDamage());
//
//                    } else if (result.equals("APLICA_ABILITATE")) {
//                        System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
//                        int damage1 = enemy.getDamage();
//
//                        damage1 += spell.getDamage();
//
//                        System.out.println("Pe langa damage-ul normal se adauga si damag-ul abilitatii ");
//                        System.out.println("Damage total: " + damage1);
//
//                        character.reciveDamage(damage1);
//
//                        enemy.current_mana = enemy.current_mana - spell.getMana();
//
//                        if (!listaInamic.isEmpty()) {
//                            listaInamic.remove(alegeInamicAbilitate);
//                        }
//                    }
//
//                    System.out.println("Viata actuala characterului: " + character.getCurrent_life());
//                }
//            }
//
//            if (enemy.current_life == 0){
//                System.out.println("Inamicul a fost invins");
//                System.out.println();
//
//                // dublez viata si incarc mana la loc
//                if (character.getCurrent_life() * 2 <= 100) {
//                    character.setCurrent_life(character.getCurrent_life() * 2);
//                } else {
//                    character.setCurrent_life(100);
//                }
//
//                character.setCurrent_mana(100);
//                System.out.println("Viata player-ului s-a dublat, devenind: " + character.getCurrent_life());
//                System.out.println("Mana s-a incarcat complet");
//                System.out.println();
//
//            } else if (character.current_life == 0) {
//                System.out.println("Jucatorul a fost invins");
//                System.out.println();
//                System.out.println("GAME OVER");
//                gameOver = true;
//            }
//


        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.VOID && this.get(Ox).get(Oy).getVizitat() == 1) {
            System.out.println("Celula este deja vizitata.");
        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.VOID && this.get(Ox).get(Oy).getVizitat() == 0) {
            System.out.println("Celula este nevizitata, dar de tip void.");
        }
    }
    public void descoperire(int Ox, int Oy) {
        if (this.get(Ox).get(Oy).getCellType() == CellEntityType.PORTAL) {
            System.out.println("Player-ul a intrat in portal");
            character.experience += character.level * 5;
            character.level += 1;
            System.out.println("Nivel player: " + character.level);
            System.out.println("Experienta player: " + character.experience);
            generatePortal = true;
            //nrGames + = 1;

        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.SANCTUARY) {
            System.out.println("Player-ul se afla intr-o celula de tip santuar");
            Random viataMana = new Random();
            character.regenerateLife(viataMana.nextInt((50 - 1) + 1));
            character.regenerateMana(viataMana.nextInt((50 -1) + 1));
            System.out.println("Mana dupa regenerare: " + character.getCurrent_mana());
            System.out.println("Viata dupa regenerare: " + character.getCurrent_life());
            System.out.println();
            generateSanctuary = true;

        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.ENEMY) {
            System.out.println("Suntem pe o celula de tip enemy. Lupta va incepe");
            generateLupta = true;

            Enemy enemy = new Enemy();

            // lista de abilitati
            List<Spell> listaLuptator = new ArrayList<>();
            int min = 3;
            int max = 6;

            //numar de abilitati generat aleator
            Random rand = new Random();
            int numar_abilitati = rand.nextInt((max - min) + 1) + min;

            //se adauga cel putin cate o abilitate de fiecare tip
            //comentariu pt mine !!! TREBUIE SA ADAUGI ALAEATORcdamage si mana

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

            List<Spell> listaInamic = new ArrayList<>();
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

            // cat timp inamicul mai are viata
            while (enemy.current_life > 0 && character.current_life > 0) {
                System.out.println();
                System.out.println("Alege 1 sau 2: ");
                System.out.println("1.Batalie normala");
                System.out.println("2.Foloseste abilitate");
                System.out.println();
                System.out.println("Viata player " + character.current_life);
                System.out.println("Mana player: " + character.current_mana);
                System.out.println("Viata inamic: " + enemy.current_life);
                System.out.println("Mana inamic: " + enemy.current_mana);

                Scanner in = new Scanner(System.in);
                int batalie;
                int ok = 0;

                while (ok == 0) {
                    if (in.hasNextInt()) {

                        batalie = in.nextInt();

                        if (listaLuptator.size() <= 0 && batalie == 2) {
                            System.out.println("Lista de abilitati a characterului e goala.");
                            batalie = 1;
                        } else {

                            while (batalie < 1 || batalie > 2) {
                                System.out.println("Optiune invalida. Alege 1 sau 2");
                                if (in.hasNextInt()) {
                                    batalie = in.nextInt();
                                } else {
                                    System.out.println("Valoarea introdusa nu este numar intreg.");
                                    in.next();
                                }
                            }
                        }

                        if (batalie == 1) {
                            if (listaLuptator.size() <= 0){
                                System.out.println("S-a ales implicit batalie normala.");
                            } else {
                                System.out.println("Ai ales batalie normala.");
                            }
                            System.out.println();
                            ok = 1;

                            //int damage1 = character.getDamage();
                            enemy.reciveDamage(character.getDamage());
                            System.out.println("Viata actuala a inamicului: " + enemy.getCurrent_life());
                        } else if (batalie == 2) {
                            System.out.println("Ai ales sa foloseste abilitate.");
                            ok = 1;

                            System.out.println("Abilitatile disponibile sunt: ");
                            for (int i = 0; i < listaLuptator.size(); i++) {
                                System.out.print(i + ")" + listaLuptator.get(i).tip_abilitate() + " " + listaLuptator.get(i));
                            }
                            System.out.println();

                            System.out.println("Alege o abilitate: ");

                            Scanner in2 = new Scanner(System.in);
                            int ok2 = 0;
                            int abilitate;

                            while (ok2 == 0) {
                                if (in2.hasNextInt()) {
                                    abilitate = in2.nextInt();

                                    while (abilitate < 0 || abilitate >= listaLuptator.size()) {
                                        //System.out.println(listaLuptator.size());
                                        System.out.println("Optiune invalida.");
                                        if (in2.hasNextInt()) {
                                            abilitate = in2.nextInt();
                                        } else {
                                            System.out.println("Valoarea introdusa nu este numar intreg.");
                                            in2.next();
                                        }
                                    }

                                    ok2 = 1;

                                    Spell spell = listaLuptator.get(abilitate);

                                    String result = character.useAbility(spell, enemy);

                                    if ( result.equals("IMUN")) {
                                        System.out.println("- " + listaLuptator.get(abilitate).getMana() + " mana");
                                        character.current_mana = character.current_mana - spell.getMana();
                                        if (!listaLuptator.isEmpty()) {
                                            listaLuptator.remove(abilitate);
                                        }

                                    } else if (result.equals("ESEC")) {
                                        System.out.println("Se va aplica atatc normal");

                                        enemy.reciveDamage(character.getDamage());

                                    } else if (result.equals("APLICA_ABILITATE")) {

                                        System.out.println("- " + listaLuptator.get(abilitate).getMana() + " mana");
                                        int damage1 = character.getDamage();

                                        System.out.println("Damageul atatcului normal: " + damage1);
                                        damage1 += spell.getDamage();

                                        System.out.println("Pe langa damage-ul atatcului normal se adauga si damag-ul abilitatii ");
                                        System.out.println("Damage total: " + damage1);

                                        enemy.reciveDamage(damage1);

                                        character.current_mana = character.current_mana - spell.getMana();

                                        if (!listaLuptator.isEmpty()) {
                                            listaLuptator.remove(abilitate);
                                        }
                                    }

                                    System.out.println("Viata actuala a inamicului: " + enemy.getCurrent_life());
                                    //System.out.println("Viata actuala a jucatorului: " + character.getCurrent_life());

                                } else {
                                    System.out.println("Valoarea introdusa nu este numar intreg.");
                                    in2.next();
                                }
                            }

                        }

                    } else {
                        System.out.println("Valoarea introdusa nu este numar intreg.");
                        in.next();
                    }
                }

                if (enemy.current_life <= 0 ) {
                    System.out.println("Inamicul a fost invins.");
                    System.out.println();

                    if (character.getCurrent_life() * 2 > 100) {
                        character.setCurrent_life(100);
                    } else {
                        character.setCurrent_life(character.getCurrent_life() * 2);
                    }

                    character.setCurrent_mana(100);
                    System.out.println("Viata player-ului s-a dublat, devenind: " + character.getCurrent_life());
                    System.out.println("Mana s-a incarcat complet.");
                    System.out.println();
                    return;
                }

                Scanner scannerAsteptare = new Scanner(System.in);
                System.out.println();
                System.out.println("Introdu orice pentru a urma randul inamicului: ");
                scannerAsteptare.next();

                System.out.println ("Este randul inamicului sa atace.");
                System.out.println();

                Random randInamic = new Random();

                // 0 sau 1
                // 0- batalie normala
                // 1- abilitate
                int alegeInamic;

                if (listaInamic.size() <=0 ) {
                    System.out.println("Lista de abilitati a inamicului e goala.");
                    alegeInamic = 0;
                } else {
                    alegeInamic = randInamic.nextInt(2);
                }


                if (alegeInamic == 0) {
                    if (listaInamic.size() <= 0) {
                        System.out.println("S-a ales inplicit batalie normala.");
                    } else {
                        System.out.println("Inamicul a ales batalie normala.");
                    }
                    System.out.println();

                    character.reciveDamage(enemy.getDamage());
                    System.out.println("Viata actuala a player-ului: " + character.getCurrent_life());
                } else {

                    System.out.println("Inamicul a ales sa foloseasca o abilitate.");

                    System.out.println("Abilitatile disponibile sunt: ");
                    for (int i = 0; i < listaInamic.size(); i++) {
                        System.out.print(i + ")" + listaInamic.get(i).tip_abilitate() + " " + listaInamic.get(i));
                    }
                    System.out.println();

                    int alegeInamicAbilitate = randInamic.nextInt(listaInamic.size());
                    System.out.println("Inamicul a ales abilitatea: " + alegeInamicAbilitate);

                    Spell spell = listaInamic.get(alegeInamicAbilitate);

                    String result = enemy.useAbility(spell, character);

                    if (result.equals("IMUN")) {
                        System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
                        enemy.current_mana = enemy.current_mana - spell.getMana();
                        if (!listaInamic.isEmpty()) {
                            listaInamic.remove(alegeInamicAbilitate);
                        }

                    } else if (result.equals("ESEC")) {
                        System.out.println("Se va aplica atatc normal");

                        character.reciveDamage(enemy.getDamage());

                    } else if (result.equals("APLICA_ABILITATE")) {
                        System.out.println("- " + listaInamic.get(alegeInamicAbilitate).getMana() + " mana");
                        int damage1 = enemy.getDamage();

                        damage1 += spell.getDamage();

                        System.out.println("Pe langa damage-ul normal se adauga si damag-ul abilitatii ");
                        System.out.println("Damage total: " + damage1);

                        character.reciveDamage(damage1);

                        enemy.current_mana = enemy.current_mana - spell.getMana();

                        if (!listaInamic.isEmpty()) {
                            listaInamic.remove(alegeInamicAbilitate);
                        }
                    }

                    System.out.println("Viata actuala characterului: " + character.getCurrent_life());
                }
            }

            if (enemy.current_life == 0){
                System.out.println("Inamicul a fost invins");
                System.out.println();

                // dublez viata si incarc mana la loc
                if (character.getCurrent_life() * 2 <= 100) {
                    character.setCurrent_life(character.getCurrent_life() * 2);
                } else {
                    character.setCurrent_life(100);
                }

                character.setCurrent_mana(100);
                System.out.println("Viata player-ului s-a dublat, devenind: " + character.getCurrent_life());
                System.out.println("Mana s-a incarcat complet");
                System.out.println();

            } else if (character.current_life == 0) {
                System.out.println("Jucatorul a fost invins");
                System.out.println();
                System.out.println("GAME OVER");
                gameOver = true;
            }

        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.VOID && this.get(Ox).get(Oy).getVizitat() == 1) {
            System.out.println("Celula este deja vizitata.");
        } else if (this.get(Ox).get(Oy).getCellType() == CellEntityType.VOID && this.get(Ox).get(Oy).getVizitat() == 0) {
            System.out.println("Celula este nevizitata, dar de tip void.");
        }
    }


    // Metodele pentru mișcarea jucătorului
    public void goNorth() throws Exception {
        //movePlayer(-1, 0);
        int Ox = playerCell.getOx() - 1;
        int Oy = playerCell.getOy() ;

        if (Ox < 0 || Ox >= lungime || Oy < 0 || Oy >= latime) {
            throw new Exception("Miscare invalida la mutarea in north!");
        }

        descoperire1(Ox, Oy);

        // setez ca vizitata celula actuala si o marchez de tip void
        playerCell.setVizitat(1);
        playerCell.setCellType(CellEntityType.VOID);

        // setez playerul pe pozitia curenta si modific si tipul celulei
        playerCell = this.get(Ox).get(Oy);
        playerCell.setCellType(CellEntityType.PLAYER);
    }

    public void goSouth() throws Exception {
        //movePlayer(1, 0);
        int Ox = playerCell.getOx() + 1;
        int Oy = playerCell.getOy() ;

        if (Ox < 0 || Ox >= lungime || Oy < 0 || Oy >= latime) {
            throw new Exception("Miscare invalida la mutarea in south!");
        }

        playerCell.setVizitat(1);
        playerCell.setCellType(CellEntityType.VOID);

        descoperire1(Ox, Oy);

        playerCell = this.get(Ox).get(Oy);
        playerCell.setCellType(CellEntityType.PLAYER);
    }

    public void goWest() throws Exception {
        //movePlayer(0, -1);
        int Ox = playerCell.getOx();
        int Oy = playerCell.getOy() - 1;

        if (Ox < 0 || Ox >= lungime || Oy < 0 || Oy >= latime) {
            throw new Exception("Miscare invalida la mutarea in west");
        }

        playerCell.setVizitat(1);
        playerCell.setCellType(CellEntityType.VOID);

        descoperire1(Ox, Oy);

        playerCell = this.get(Ox).get(Oy);
        playerCell.setCellType(CellEntityType.PLAYER);

    }

    public void goEast() throws Exception {
        //movePlayer(0, 1);
        int Ox = playerCell.getOx();
        int Oy = playerCell.getOy() + 1;

        if (Ox < 0 || Ox >= lungime || Oy < 0 || Oy >= latime) {
            throw new Exception("Miscare invalida la mutarea in east!");
        }

        playerCell.setVizitat(1);
        playerCell.setCellType(CellEntityType.VOID);

        descoperire1(Ox, Oy);

        playerCell = this.get(Ox).get(Oy);
        playerCell.setCellType(CellEntityType.PLAYER);

    }

    public void updateAtribute(Grid grid) {
        if (grid.character.getProfession().equals("Mage")) {
            grid.character = new Mage(grid.character.name, grid.character.experience, grid.character.level);
            grid.character.Charisma += 20;
            grid.character.Dexterity += 5;
            grid.character.Strength += 5;
        } else if (grid.character.getProfession().equals("Warrior")) {
            grid.character = new Warrior(grid.character.name, grid.character.experience, grid.character.level);
            grid.character.Charisma += 20;
            grid.character.Dexterity += 5;
            grid.character.Strength += 5;
        } else if (grid.character.getProfession().equals("Rogue")) {
            grid.character = new Rogue(grid.character.name, grid.character.experience, grid.character.level);
            grid.character.Charisma += 5;
            grid.character.Dexterity += 20;
            grid.character.Strength += 5;
        }

    }

    public void afisareTipuriCelule(Grid grid) {
        for (ArrayList<Cell> row : grid) {
            for (Cell cell : row) {
                if (cell.getCellType() == CellEntityType.PORTAL) {
                    System.out.print("F" + " ");
                } else if (cell.getCellType() == CellEntityType.SANCTUARY) {
                    System.out.print("S" + " ");
                } else if (cell.getCellType() == CellEntityType.VOID && cell.getVizitat() == 0) {
                    System.out.print("N" + " ");
                } else if (cell.getCellType() == CellEntityType.PLAYER) {
                    System.out.print("P" + " ");
                } else if (cell.getCellType() == CellEntityType.ENEMY) {
                    System.out.print("E" + " ");
                } else if (cell.getCellType() == CellEntityType.VOID && cell.getVizitat() == 1) {
                    System.out.print("V" + " ");
                }
            }
            System.out.println();
        }
    }


    // testarea aplicatiei complete
    public static void main(String[] args) {
        // Grid grid = new Grid(3, 3,)
        Game game = Game.getInstance();
        //Game game = new Game();
        game.run();

        Scanner scannerAsteptare = new Scanner(System.in);
        System.out.println("Introdu orice pentru a trece la generarea hartii: ");
        scannerAsteptare.next();

        Random randGrid = new Random();

        // generez o harta de minim 3x3 si max 10x10
        int n = randGrid.nextInt((10 - 3) + 1) + 3;
        int m = randGrid.nextInt((10 - 3) + 1) + 3;
        Grid grid = Grid.generateGrid(n, m);
        game.grid = grid;
        grid.character = game.character;


        if (grid.character.getProfession().equals("Mage")) {
            grid.character = new Mage(grid.character.name, grid.character.experience, grid.character.level);
        } else if (grid.character.getProfession().equals("Warrior")) {
            grid.character = new Warrior(grid.character.name, grid.character.experience, grid.character.level);
        } else if (grid.character.getProfession().equals("Rogue")) {
            grid.character = new Rogue(grid.character.name, grid.character.experience, grid.character.level);
        }


        if (grid.gameOver == false){
            System.out.println();

            afisare(grid);
        }

        System.out.println();

        while (grid.gameOver == false) {
            // Testăm deplasările jucătorului
            try {
                Scanner sc = new Scanner(System.in);
                System.out.println("Tasteaza A, S, W, D, Q: ");
                System.out.println("A - West");
                System.out.println("S - South");
                System.out.println("W - North");
                System.out.println("D - East");
                System.out.println("Q - Quit");
                game.afisare_optiuni(grid.playerCell.getOx(), grid.playerCell.getOy());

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

                if (nr_invald == 20) {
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

                if (grid.generatePortal == true) {
                    game.nrGames++;
                    System.out.println("Maps completed: " + game.nrGames);
                    System.out.println();
                    n = randGrid.nextInt((10 - 3) + 1) + 3;
                    m = randGrid.nextInt((10 - 3) + 1) + 3;
                    grid = Grid.generateGrid(n, m);

                    game.grid = grid;
                    grid.character = game.character;

                    grid.updateAtribute(grid);
                }

                if (grid.gameOver == false) {

                    System.out.println("Introdu orice pentru a trece la generarea hartii: ");
                    scannerAsteptare.next();

                    afisare(grid);
                }


            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
