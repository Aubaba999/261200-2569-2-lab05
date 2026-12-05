public class PowerGauntlet extends BaseAccessory implements StatModifier {
    private Stats bonus;

    public PowerGauntlet() {
        super("Power Gauntlet");
        this.bonus = new Stats(20, 0, 10, 0, 0, 0);
    }

    @Override
    public boolean canBeEquippedBy(Character c) {
        return c instanceof Attacker;
    }

    public Stats getBonus() {
        return bonus;
    }
}