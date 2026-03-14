import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Entity implements Battle, Element<Entity> {
    public List<Spell> spells;
    public int full_life;
    public int current_life;
    public int full_mana;
    public int current_mana;
    public boolean imun_fire;
    public boolean imun_earth;
    public boolean imun_ice;

    public Entity(int full_life, int full_mana, boolean imun_fire, boolean imun_earth, boolean imun_ice) {
        spells = new ArrayList<>();
        this.full_life = full_life;
        this.current_life = full_life; // initial viata e maxima
        this.full_mana = full_mana;
        this.current_mana = full_mana;
        this.imun_fire = imun_fire;
        this.imun_earth = imun_earth;
        this.imun_ice = imun_ice;
    }

    public Entity() {
        spells = new ArrayList<>();
    }

    public int getCurrent_life() {
        return current_life;
    }

    public void setCurrent_life(int current_life) {
        this.current_life = current_life;
    }

    public int getCurrent_mana() {
        return current_mana;
    }

    public void setCurrent_mana(int current_mana) {
        this.current_mana = current_mana;
    }

    // metoda care adauga viata, dar tine cont ca viata nu poate sa fie mai
    // mare decat maximul
    public void regenerateLife(int add_life) {
        if ((current_life + add_life) > full_life) {
            current_life = full_life;
        } else {
            current_life += add_life;
        }
    }

    public void regenerateMana(int add_mana) {
        if ((current_mana + add_mana) > full_mana) {
            current_mana = full_mana;
        } else {
            current_mana += add_mana;
        }
    }

    public String useAbility (Spell spell, Entity entity) {
        if(current_mana < spell.getMana() ) {
            //System.out.println("Nu ai suficienta mana.");
            JOptionPane.showMessageDialog(null, "Not enough mana!");
            return "ESEC";
        }

        if (spell.tip_abilitate().equals("Fire")) {
            if (entity.imun_fire == true) {
                //System.out.println("Entitatea e imuna la foc");
                JOptionPane.showMessageDialog(null, "The entity is immune to fire!");
                return "IMUN";
            }
        }

        if (spell.tip_abilitate().equals("Earth")) {
            if (entity.imun_earth == true) {
                //System.out.println("Entitatea e imuna la pamant");
                JOptionPane.showMessageDialog(null, "The entity is immune to earth!");
                return "IMUN";
            }
        }

        if (spell.tip_abilitate().equals("Ice")) {
            if (entity.imun_ice == true) {
                //System.out.println("Entitatea e imuna la gheata");
                JOptionPane.showMessageDialog(null, "The entity is immune to ice!");
                return "IMUN";
            }
        }

        return "APLICA_ABILITATE";
        //daca s-a ajuns aici insemna ca se poate apela getDamage/reciveDamage

    }
}