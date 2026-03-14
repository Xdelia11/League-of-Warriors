import java.util.ArrayList;
import java.util.SortedSet;
import java.util.TreeSet;

public class Account {
    private Information info;
    public ArrayList<Character> characters;
    private  int nr_games;

    public Account() {
        this.nr_games = 0;
    }

    public Account(ArrayList<Character> characters, int nr_games, Information info) {
        this.info = info;
        this.characters = characters;
        this.nr_games = nr_games;

    }

    public Information getInfo() {
        return info;
    }

    public static class Information {
        public Credentials credentials;
        public String name;
        public String tara;
        public SortedSet<String> favorite_games;

        public Information(Credentials credentials, SortedSet<String> favorite_games, String name, String tara) {
            this.credentials = credentials;
            this.name = name;
            this.tara = tara;
            this.favorite_games = favorite_games;
        }

        private Information(Builder builder) {
            this.credentials = builder.credentials;
            this.name = builder.name;
            this.tara = builder.tara;
            this.favorite_games = builder.favorite_games;
        }


        public String getTara() {
            return tara;
        }

        public String getName() {
            return name;
        }

        public SortedSet<String> getFavorite_games() {
            return favorite_games;
        }

        public String getCredentials_email() {
            return credentials.email;
        }

        public String  getCredentials_password() {
            return credentials.password;
        }

        public static class Builder {
            public Credentials credentials;
            public String name;
            public String tara;
            public SortedSet<String> favorite_games;

            public Builder setCredentials(Credentials credentials) {
                this.credentials = credentials;
                return this;
            }

            public Builder setName(String name) {
                this.name = name;
                return this;
            }

            public Builder setTara(String tara) {
                this.tara = tara;
                return this;
            }

            public Builder setFavorite_games(SortedSet<String> favorite_games) {
                this.favorite_games = favorite_games;
                return this;
            }

            public Information build() {
                return new Information(this);
            }
        }

        public String toString() {
            return "Email: " + credentials.email + "\n" + "Password: " + credentials.password + "\n" + "Nume: " + name + "\n" + "Tara: " + tara + "\n" + "Favorite Games: " + favorite_games + "\n";
        }

    }
    public ArrayList<Character> getCharacters() {
        return this.characters;
    }

    public int getNr_games() {
        return nr_games;
    }

    public void setNr_games(int nr_games) {
        this.nr_games = nr_games;
    }


}
