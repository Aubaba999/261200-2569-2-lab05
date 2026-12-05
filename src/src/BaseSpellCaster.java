// Code shared by Mage and Support (both cast spells), written once.
public abstract class BaseSpellCaster extends BaseCharacter implements SpellCaster {
    private int mp;

    public BaseSpellCaster(String name, Stats baseStats) {
        super(name, baseStats);
        this.mp = baseStats.getMp();
    }

    public int getMp() {
        return mp;
    }

    public void castSpell(String spell, Character target) {
        if (!isAlive() || !target.isAlive()) return;

        int cost;
        int power;
        switch (spell) {
            case "Fire":    cost = 5; power = 2; break;
            case "Thunder": cost = 8; power = 3; break;
            default:
                System.out.println(getName() + " does not know " + spell);
                return;
        }
        if (!spendMp(cost)) return;

        System.out.println(getName() + " casts " + spell + " on " + target.getName()
                + " (MP " + mp + ")");
        target.takeDamage(getStats().getMagic() * power);
    }

    @Override
    public String toString() {
        return super.toString() + ", current MP " + mp;
    }

    protected boolean spendMp(int cost) {
        if (mp < cost) {
            System.out.println(getName() + " does not have enough MP");
            return false;
        }
        mp -= cost;
        return true;
    }
}