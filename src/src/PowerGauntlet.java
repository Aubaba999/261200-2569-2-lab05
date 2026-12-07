public class PowerGauntlet implements StatModifier {
    private final Stats bonus = new Stats(20, 0, 10, 0, 0, 0);

    public String getName() { return "Power Gauntlet"; }
    public boolean canBeEquippedBy(Character c) { return c instanceof Attacker; }
    public Stats getBonus() { return bonus; }
}