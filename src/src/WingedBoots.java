public class WingedBoots implements MovementModifier {
    private final double speedMultiplier = 1.5;
    private final double dodgeChance = 0.3;

    public String getName() { return "Winged Boots"; }
    public boolean canBeEquippedBy(Character c) { return true; }
    public double getSpeedMultiplier() { return speedMultiplier; }
    public double getDodgeChance() { return dodgeChance; }
}