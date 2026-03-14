public class CharacterFactory {
    public static Character create(String type, String name, int  experience, int level) {
        switch (type.toLowerCase()) {
            case "warrior":
                return new Warrior(name, experience, level);
            case "mage":
                return new Mage(name, experience, level);
            case "rogue":
                return new Rogue(name, experience, level);
            default:
                throw new IllegalArgumentException("Tip invalid: " + type);
        }
    }
}
