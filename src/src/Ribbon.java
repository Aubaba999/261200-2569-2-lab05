public class Ribbon implements StatusGuard {
    public String getName() { return "Ribbon"; }
    public boolean canBeEquippedBy(Character c) { return true; }
    public boolean blocks(String status) { return true; }
}