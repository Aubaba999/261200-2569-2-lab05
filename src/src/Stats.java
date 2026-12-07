public record Stats(int hp, int mp, int strength, int magic, int defense, int speed) {
    public Stats plus(Stats o) {
        return new Stats(hp + o.hp, mp + o.mp, strength + o.strength,
                magic + o.magic, defense + o.defense, speed + o.speed);
    }
}