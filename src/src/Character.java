import java.util.List;

public interface Character {
    String getName();
    int getHp();
    boolean isAlive();
    void takeDamage(int amount);
    Stats getStats();
    double getMoveSpeed();
    boolean applyStatus(String status);

    boolean equip(Accessory a);
    boolean unequip(Accessory a);
    List<Accessory> getAccessories();
}