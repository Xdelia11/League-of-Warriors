import javax.swing.*;
import java.util.Random;

public class Rogue extends  Character{
    private Random rand= new Random();
    public Rogue(String name, int  experience, int level) {
        super(name, 5, 5, 10, 100,100, false, true, false, experience, level);
    }

    public String toString() {
        return "Tip: " + "Rogue" + "\n" + "Nume: " + name + "\n" + "Experience: " + experience + "\n" + "Level: " + level + "\n";
    }

    public void accept(Visitor<Entity> visitor) {
        visitor.visit(this);
    }

    public int calculateDamage() {
        //return (Strength + Charisma + 2 * Dexterity);
        Random rand1= new Random();
        int r = rand1.nextInt((30 - 10) + 1) + 10;
        return r;
    }

    @Override
    public int getDamage() {
        if (Dexterity >= 50) {
            int random = rand.nextInt(2);
            if (random == 0) {
                //System.out.println("Damage-ul s-a dublat.");
                JOptionPane.showMessageDialog(null, "Damage has doubled.");
                return 2 * calculateDamage();
            } else {
                return calculateDamage();
            }
        } else {
            return calculateDamage();
        }
    }

    @Override
    public void reciveDamage(int damage) {
        // in functie de atributele secundare exista sansa ca damageul primit sa se injumatattesca
        if((Strength + Charisma ) > 30) {
            int random = rand.nextInt(2);
            if (random == 0) {
                //System.out.println("Luptatorul nu a primit damage");
                //System.out.println("Damage-ul s-a injumatatit.");
                JOptionPane.showMessageDialog(null, "Damage has been halved.");
                current_life = current_life - (int)damage/2;
                if (current_life < 0) {
                    current_life = 0;
                }

            } else {
                current_life = current_life - damage;
                if (current_life < 0) {
                    current_life = 0;
                }
            }
        } else {
            current_life = current_life - damage;
            if (current_life < 0) {
                current_life = 0;
            }
        }
    }

    @Override
    public String getProfession() {
        return "Rogue";
    }

    public static void main(String[] args) {
        System.out.println("Testare getDamage si reciveDamage pt Rogue");
        Rogue character= new Rogue ("Rogue1", 50, 2);
        Random rand1 = new Random();

        System.out.println("viata inamic: " + character.getCurrent_life());
        while(character.getCurrent_life() > 0) {
            character.reciveDamage(rand1.nextInt(30));
            System.out.println("viata dupa fiecare damage: " + character.getCurrent_life());
        }
        System.out.println("Luptatorul a ramas fara viata");
        System.out.println();

        System.out.println(character.getDamage());

        // schimb dexteritatea sa arat ca asa damagul are sansa sa se dubleze
        character.Dexterity = 50;
        System.out.println(character.getDamage());
    }

}
