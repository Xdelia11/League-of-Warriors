import java.util.NavigableMap;

public interface Battle {

    public void reciveDamage(int damage);
    
    public int getDamage();
}

enum CellEntityType {
    PLAYER,
    VOID,
    ENEMY,
    SANCTUARY,
    PORTAL

//    void setSimbolP() {
//        PLAYER.setSimbolP();
//    }
}

