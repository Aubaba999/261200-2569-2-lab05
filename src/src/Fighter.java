public class Fighter extends BaseCharacter implements Attacker {
    private int weaponPower = 2;

    public Fighter(String name) {
        super(name, new Stats(120, 0, 14, 2, 8, 10));
    }

    public void attack(Character target) {
        hit(target, getStats().strength() * weaponPower);
    }
}