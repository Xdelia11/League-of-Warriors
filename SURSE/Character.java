public abstract class Character extends  Entity {
    public String name;
    public int experience;
    public int level;
    public int Strength;
    public int Charisma;
    public int Dexterity;
    public int killedEnemies = 0;

    public Character (String name, int Strength, int Charisma, int Dexterity, int full_life, int full_mana, boolean imun_fire, boolean imun_earth, boolean imun_ice, int experience, int level) {
        super(full_life, full_mana, imun_fire, imun_earth, imun_ice);
        this.name = name;
        this.experience = experience;
        this.level = level ;
        this.Strength = Strength;
        this.Charisma = Charisma;
        this.Dexterity = Dexterity;
    }

    public abstract String toString();

    // dupa fiecare lupta trebuie sa creasca experienta
    public void addExperience () {
        experience += level * 15 + Strength * 5 + Charisma * 5 + Dexterity * 5 + 10;

        // cat se ajunge la o anumita experinta se da next level

        // level 2
//        if (experience == 50) {
//            nextLevel();
//        }

        // level 3
//        if (experience == 200) {
//            nextLevel();
//        }

        // level 4
//        if (experience == 500) {
//            nextLevel();
//        }

        // level 5
//        if (experience == 1500) {
//            nextLevel();
//        }

        // level 6
//        if (experience == 5000) {
//            nextLevel();
//        }

        //final level
//        if (experience == 10000) {
//            nextLevel();
//        }
    }

    public void nextLevel() {
        level++;
        Strength += 2;
        Charisma += 2;
        Dexterity += 2;
        System.out.println("Level: " + level + " Strength: " + Strength + " Dexterity: " + Dexterity +" Charisma: " + Charisma);

    }

    public abstract int calculateDamage();

    public  int lostLife() {
        current_life -=calculateDamage();
        return current_life;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public int getLevel() {
        return level;
    }

    public abstract String getProfession();

    public int getKilledEnemies() {
        return killedEnemies;
    }

    public void setKilledEnemies(int killedEnemies) {
        this.killedEnemies = killedEnemies;
    }

}
