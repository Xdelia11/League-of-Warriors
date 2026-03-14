import java.util.SortedSet;

public class TestBuilder {
    public static void main(String[] args) {
        Account.Information info1 = new Account.Information.Builder()
                .setCredentials(new Credentials("email1", "123"))
                .setTara("Romania")
                .build();

        // Construirea unui alt obiect Information cu mai puține atribute
        Account.Information info2 = new Account.Information.Builder()
                .setCredentials(new Credentials("email2", "1234"))
                .setName("Warrior1")
                .setTara("Germania")
                .build();


        // Afișarea obiectelor create
        System.out.println(info1);
        System.out.println(info2);
    }
}
