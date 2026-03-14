import javax.swing.*;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Enemy extends Entity{
    private Random rand= new Random();
    private int damage;

    public Enemy() {
        //super(rand.nextInt((100 - 5) + 1) + 5,  rand.nextInt((100 - 5) + 1) + 5,  rand.nextBoolean(),  rand.nextBoolean(),  rand.nextBoolean());
        int min = 5;
        int max = 100;
        this.current_life = rand.nextInt((max - min) + 1) + min;
        this.full_life = current_life;
        this.current_mana = rand.nextInt((max - min) + 1) + min;
        this.full_mana = current_mana;

        //setez ca inamicului sa fie imun
        int imun = rand.nextInt(10);

        if (imun == 0) {
            this.imun_fire = true;
        }

        if (imun == 1) {
            this.imun_ice = true;
        }

        if (imun == 2) {
            this.imun_earth = true;
        }

        if (imun == 3) {
            this.imun_ice = true;
            this.imun_earth = true;
        } else if (imun == 4) {
            this.imun_fire = true;
            this.imun_ice = true;
        } else if (imun == 5) {
            this.imun_earth = true;
            this.imun_fire = true;
        }
        //super(life, mana, imunFire, imunEarth, imunIce);
    }


    public int calculateDamage() {
        //damage-ul este intre 30 si 5
        damage = rand.nextInt((30 - 5) + 1) + 5;
        return damage;
    }
    @Override
    public int getDamage() {
        // poate sa ia 0 si 1
        int random = rand.nextInt(2);
        if(random == 0){
            int d = 2 * calculateDamage();
            //System.out.println("Damage-ul s-a dublat si este egal cu: " + d);
            JOptionPane.showMessageDialog(null, "Damage has doubled and is equal to: " + d);
            return d;
        } else {
            int d = calculateDamage();
            //System.out.println("Damageul atatcului normal: " + d);
            JOptionPane.showMessageDialog(null, "Damage of the normal attack: " + d);
            return d;
        }
    }

    @Override
    public void reciveDamage(int damage) {
        int random = rand.nextInt(2);
        if(random == 0){
            //System.out.println("Player-ul esueaza sa aplice damage inamicului.");
            JOptionPane.showMessageDialog(null, "The player fails to apply damage to the enemy.");
        } else {
            //System.out.println("Damage provocat inamicului se aplica si este egal cu: " + damage);
            JOptionPane.showMessageDialog(null, "The damage is applied and is equal to: " + damage);
            if (current_life - damage < 0) {
                current_life = 0;
            } else {
                current_life = current_life - damage;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testare getDamage si reciveDamage pt inamic");
         Enemy enemy = new Enemy();
         Random rand = new Random();

         System.out.println("viata inamic: " + enemy.getCurrent_life());
         while(enemy.getCurrent_life() > 0) {
            enemy.reciveDamage(rand.nextInt(30));
         }
         System.out.println("Inamicul a ramas fara viata");
         System.out.println();

        System.out.println(enemy.getDamage());
        System.out.println(enemy.getDamage());

    }

    public void accept(Visitor<Entity> visitor) {
        visitor.visit(this);
    }
}
