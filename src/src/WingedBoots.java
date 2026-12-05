public class WingedBoots extends BaseAccessory implements MovementModifier {
    private double speedMultiplier;
    private double dodgeChance;

    public WingedBoots() {
        super("Winged Boots");
        this.speedMultiplier = 1.5;
        this.dodgeChance = 0.3;
    }

    public double getSpeedMultiplier() {
        return speedMultiplier;
    }

    public double getDodgeChance() {
        return dodgeChance;
    }
}