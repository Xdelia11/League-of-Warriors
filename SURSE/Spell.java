import java.util.*;

public abstract class Spell implements Visitor<Entity>{
    private int damage;
    private int mana;

    public Spell(int damage, int mana) {
        this.damage = damage;
        this.mana = mana;
    }

    public int getdamage() {
        return damage;
    }

    public int getmana() {
        return mana;
    }

    public String toString() {
        return  "Damage: " + damage  + " Mana: " + mana + "\n" ;

    }

    public int getDamage() {
        return damage;
    }

    public int getMana() {
        return mana;
    }

    public abstract String tip_abilitate();
}

class Fire extends Spell {
    public Fire(int damage, int mana) {
        super(damage, mana);
    }

    public String tip_abilitate() {
        return "Fire";
    }

    @Override
    public void visit(Entity entity) {
        if (entity.imun_fire) {
            System.out.println("Imunitate la foc");
        }
//        } else {
//            entity.setHealth(entity.getHealth() - getDamage());
//            System.out.println(entity.getName() + " takes " + getDamage() + " Fire damage!");
//        }
    }


}

class Ice extends Spell {
    public Ice(int damage, int mana) {
        super(damage, mana);
    }

    public String tip_abilitate() {
        return "Ice";
    }

    @Override
    public void visit(Entity entity) {
        if (entity.imun_ice) {
            System.out.println("Imunitate la gheata");
        } else {
            entity.reciveDamage(getDamage());
        }
    }
}

class Earth extends Spell {
    public Earth(int damage, int mana) {
        super(damage, mana);
    }

    public String tip_abilitate() {
        return "Earth";
    }

    @Override
    public void visit(Entity entity) {
        if (entity.imun_earth) {
            System.out.println("Imunitate la pamant");
        }
    }
}

class Test1 {
    public  static void main(String[] args) {
        // lista de abilitati
        List<Spell> l = new ArrayList<>();
        int min = 3;
        int max = 6;

        //numar de abilitati generat aleator
        Random rand = new Random();
        int numar_abilitati = rand.nextInt((max - min) + 1) + min;
        System.out.println(numar_abilitati);

        //se adauga cel putin cate o abilitate de fiecare tip
        l.add(new Fire(1, 4));
        l.add(new Earth(6, 8));
        l.add(new Ice(3, 5));

        // daca s-a generat un nr mai mare decat 3 se adaga aleator alte tipuri
        // de abilitati
        for (int i = 3; i < numar_abilitati; i++) {
            rand = new Random();
            int tip_abilitate= rand.nextInt(3);

            // 0 = fire, 1 = earth, 2 = ice
            if(tip_abilitate == 0){
                l.add(new Fire(1, 4));
            } else if(tip_abilitate == 1){
                l.add(new Earth(6, 8));
            } else {
                l.add(new Ice(3, 5));
            }
        }

        System.out.println(l);

        // mage e imun la gheata
        Character player1 = new Rogue("player1", 100, 1);
        Enemy enemy1 = new Enemy();
        Spell ice = new Ice(30, 5);

        System.out.println("viata inamic inainte: " + enemy1.getCurrent_life());


        player1.accept(ice);
        enemy1.accept(ice);

        System.out.println("viata jucatpr: " + player1.getCurrent_life());

       System.out.println("viata inamic dupa: " + enemy1.getCurrent_life());

//        Fire s = new Fire(1, 21) ;
//        System.out.println(s);
    }
}