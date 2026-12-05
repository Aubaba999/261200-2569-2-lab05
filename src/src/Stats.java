public class Stats {
    private final int hp;
    private final int mp;
    private final int strength;
    private final int magic;
    private final int defense;
    private final int speed;

    public Stats(int hp, int mp, int strength, int magic, int defense, int speed) {
        this.hp = hp;
        this.mp = mp;
        this.strength = strength;
        this.magic = magic;
        this.defense = defense;
        this.speed = speed;
    }

    public Stats plus(Stats other) {
        return new Stats(hp + other.hp, mp + other.mp, strength + other.strength,
                magic + other.magic, defense + other.defense, speed + other.speed);
    }

    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public int getStrength() { return strength; }
    public int getMagic() { return magic; }
    public int getDefense() { return defense; }
    public int getSpeed() { return speed; }

    @Override
    public String toString() {
        return "HP " + hp + ", MP " + mp + ", STR " + strength + ", MAG " + magic
                + ", DEF " + defense + ", SPD " + speed;
    }
}