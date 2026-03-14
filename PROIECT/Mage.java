import javax.swing.*;
import java.util.Random;

public class Mage extends  Character{
    private Random rand= new Random();

    public Mage(String name, int experience, int level) {
        super(name, 5, 10, 5, 100, 100, false, false, true, experience, level);
        //this.experience = experience;
        //this.level = level;
        //imun_ice = true;
    }

    public String toString() {
        return "Tip: " + "Mage" + "\n" + "Nume: " + name + "\n" + "Experience: " + experience + "\n" + "Level: " + level + "\n";
    }

    public void accept(Visitor<Entity> visitor) {
        visitor.visit(this);
    }

    public int calculateDamage() {
        //return (Strength + 2 * Charisma + Dexterity);
        Random rand1= new Random();
        // damagul e random intre 10 si 30
        int r = rand1.nextInt((30 - 10) + 1) + 10;
        return r;
    }

    @Override
    public int getDamage() {
        // dupa 2 treceri prin portal va fi disponibila aceasta optiune
        if (Charisma >= 50) {
            int random = rand.nextInt(2);
            if (random == 0) {
                //System.out.println("Damage-ul catre inamic s-a dublat.");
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
        if((Strength + Dexterity ) > 40) {
            int random = rand.nextInt(2);
            if (random == 0) {
                //System.out.println("Luptatorul nu a primit damage");
                //System.out.println("Damage-ul primit de inamic s-a injumatatit.");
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
        return "Mage";
    }

}
