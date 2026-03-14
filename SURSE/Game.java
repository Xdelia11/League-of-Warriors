import java.beans.BeanDescriptor;
import java.util.ArrayList;
//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;

public class Game {
    private static Game instance;
    private ArrayList<Account> accounts;
    public Grid grid;
    public Character character;
    public int nrGames;
    public Vector<Character> characters = new Vector<>();
    public Account selectedAccount;

    private Game( ) {
        this.accounts = JsonInput.deserializeAccounts();
    }

    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

//    public static void resetInstance() {
//        instance = null;
//    }

    // sunt pe pozitia Grid[i][j] si trebuie sa ma deplasez
    public void afisare_optiuni(int i, int j) {
        // pot sa fac doar dreapta si jos
        if (i == 0 && j == 0 ) {
            System.out.println("Poti sa mergi la dreapta sau in jos");
            return;
        }

        if (i == grid.getLungime() && j == grid.getLatime()) {
            System.out.println("Poti sa mergi la stanga sau in sus");
            return;
        }

        if (j > 0) {
            System.out.println("Poti sa mergi la stanga (west)");
        }
        if (j < (grid.getLatime() - 1)) {
            System.out.println("Poti sa mergi la dreapta (east)");
        }

        if (i > 0 ) {
            System.out.println("Poti sa mergi in sus (north)");
        }

        if(i < (grid.getLungime() - 1) ) {
            System.out.println("Poti sa mergi in jos (south)");
        }
    }

    // metoda care parcurge acounturile si da posibilitatea utilizatorului
    // sa alega unul
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introdu email-ul pentru a incepe: ");

        boolean cont_corect = false;
        Account selectedAccount =  null;

        while (cont_corect == false) {
            try {
                String accountChoice = scanner.nextLine().trim();

                for (int i = 0; i < accounts.size(); i++) {
                    if (accounts.get(i).getInfo().getCredentials_email().equals(accountChoice)) {
                        System.out.println("Email valid.");
                        System.out.println("Introdu parola asociata email-ului: ");
                        selectedAccount =  new Account();
                        selectedAccount = accounts.get(i);

                        boolean validareParola = false;

                        while (validareParola == false) {
                            accountChoice = scanner.nextLine().trim();
                            if (selectedAccount.getInfo().getCredentials_password().equals(accountChoice)) {
                                System.out.println("Parola valida.");
                                cont_corect = true;
                                validareParola = true;
                            } else {
                                System.out.println("Parola invalida. Mai incearca");
                            }
                        }

                    }
                }

                if (selectedAccount == null) {
                    System.out.println("Email-ul nu este unul valid. Mai incearca. ");
                }

                if (cont_corect == true) {
                    System.out.println();
                    System.out.println("Autentificare reustita.");
                    System.out.println();
                    System.out.println("Contul pe care l-ai selectat este: ");
                    System.out.println("Email: " + selectedAccount.getInfo().getCredentials_email());
                    System.out.println("Password: informatie ascunsa ");
                    System.out.println("Nume: " + selectedAccount.getInfo().getName());
                    System.out.println("Tara: " + selectedAccount.getInfo().getTara());
                    System.out.println("Jocuri preferate:" + selectedAccount.getInfo().getFavorite_games());
                    System.out.println();

                    System.out.println("Introdu orice pentru a continua: ");
                    scanner.next();

                    System.out.println("Maps completed: " + selectedAccount.getNr_games());
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println("Input invalid! Nu este un număr întreg. Incearca iar");
                scanner.nextLine();
            }
        }

       //ArrayList<Character> characters = selectedAccount.getCharacters();
        ArrayList<Character> characters = new ArrayList<>();

        for (int i = 0; i < selectedAccount.getCharacters().size(); i++) {
            Character character = CharacterFactory.create(selectedAccount.getCharacters().get(i).getProfession(),selectedAccount.getCharacters().get(i).getName(),selectedAccount.getCharacters().get(i).getExperience(),selectedAccount.getCharacters().get(i).getLevel());
            characters.add(character);
        }


        for (int i = 0; i < characters.size(); i++) {
            System.out.println(i + 1 + ") ");
//            System.out.println("Nume: " + characters.get(i).getName());
//            System.out.println("Tip: " + characters.get(i).getProfession());
//            System.out.println("Nivel: " + characters.get(i).getLevel());
//            System.out.println("Experienta: " + characters.get(i).getExperience());
//            System.out.println();
            System.out.println(characters.get(i));

        }

        System.out.println("Selecteaza un caracter din lista de mai sus:");


        boolean caracter_corect = false;

        while (caracter_corect == false) {
            try {

                int characterChoice = scanner.nextInt();

                // Validate character choice
                while (characterChoice < 1 || characterChoice > characters.size()) {
                    System.out.println("S-a ales un nr invalid care nu corespunde unui caracter. Incearca iar");
                    characterChoice = scanner.nextInt();
                }

                caracter_corect = true;

                Character selectedCharacter = characters.get(characterChoice - 1);
                System.out.println();
                System.out.println("Caracterul pe care l-ai selectat este: ");
//                System.out.println("Nume: " + selectedCharacter.getName());
//                System.out.println("Tip: " + selectedCharacter.getProfession());
//                System.out.println("Nivel: " + selectedCharacter.getLevel());
//                System.out.println("Experienta: " + selectedCharacter.getExperience());
//                System.out.println();
                System.out.println(selectedCharacter);
                character = selectedCharacter;
                nrGames = selectedAccount.getNr_games();

            } catch (InputMismatchException e) {
                System.out.println("Input invalid! Nu este un număr întreg. Incearca iar");
                scanner.nextLine();
            }
        }
    }


    public int run1(String email, String password) {

        boolean cont_corect = false;
//        Account selectedAccount =  null;

        String accountChoice = email;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getInfo().getCredentials_email().equals(accountChoice)) {
//                selectedAccount =  new Account();
                selectedAccount = accounts.get(i);

                boolean validareParola = false;

                if (validareParola == false) {
                    accountChoice = password;

                    if (selectedAccount.getInfo().getCredentials_password().equals(accountChoice)) {
                        System.out.println("Parola valida.");
                        cont_corect = true;
                        validareParola = true;
                    } else {
                        System.out.println("Parola invalida. Mai incearca");
                        return 0;
                    }
                }

            }
        }

        if (selectedAccount == null) {
            System.out.println("Email-ul nu este unul valid. Mai incearca. ");
            return 0;
        }

//        if (cont_corect == true) {
//            return 1;
//        }


        //ArrayList<Character> characters = selectedAccount.getCharacters();
        //ArrayList<Character> characters = new ArrayList<>();

        Vector<Character> characters1 = new Vector<>();


        for (int i = 0; i < selectedAccount.getCharacters().size(); i++) {
            Character character = CharacterFactory.create(selectedAccount.getCharacters().get(i).getProfession(),selectedAccount.getCharacters().get(i).getName(),selectedAccount.getCharacters().get(i).getExperience(),selectedAccount.getCharacters().get(i).getLevel());
            characters1.add(character);
        }

        this.characters = characters1;
        //System.out.println("da" +this.character);


        return 1;
//
//
//        for (int i = 0; i < characters.size(); i++) {
//            System.out.println(i + 1 + ") ");
//            System.out.println(characters.get(i));
//
//        }

//        System.out.println("Selecteaza un caracter din lista de mai sus:");
//
//
//        boolean caracter_corect = false;
//
//        while (caracter_corect == false) {
//            try {
//
//                int characterChoice = scanner.nextInt();
//
//                // Validate character choice
//                while (characterChoice < 1 || characterChoice > characters.size()) {
//                    System.out.println("S-a ales un nr invalid care nu corespunde unui caracter. Incearca iar");
//                    characterChoice = scanner.nextInt();
//                }
//
//                caracter_corect = true;
//
//                Character selectedCharacter = characters.get(characterChoice - 1);
//                System.out.println(selectedCharacter);
//                character = selectedCharacter;
//                nrGames = selectedAccount.getNr_games();
//
//            } catch (InputMismatchException e) {
//                System.out.println("Input invalid! Nu este un număr întreg. Incearca iar");
//                scanner.nextLine();
//            }
//        }
    }



    // doar testarea conectarii si a alegerii contului
    public static void main(String[] args) {
        //Game game1 = new Game();
        //Game game2 = new Game();

        Game game1 = Game.getInstance();
        Game game2 = Game.getInstance();

        if (game1 == game2) {
            System.out.println("Ambele au aceasi instanta\n");
        } else {
            System.out.println("Au instante diferit\n");
        }

        game1.run();
        //game2.run();

    }
}
