public class TestFactory {
    public static void main(String[] args) {
        Character character1 = CharacterFactory.create("Warrior", "Warrior1", 10, 2);
        Character character2 = CharacterFactory.create("Rogue", "Rogue1", 20, 1);
        Character character3 = CharacterFactory.create("Warrior", "Warrior2", 14, 4);

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);
    }
}
