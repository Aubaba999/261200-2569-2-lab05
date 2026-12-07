import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class BaseCharacter implements Character {
    private static final Random RANDOM = new Random(2026);
    private final String name;
    private final List<Accessory> accessories = new ArrayList<>();
    private final List<String> statuses = new ArrayList<>();
    protected final Stats baseStats;
    protected int hp;
    protected int mp;

    public BaseCharacter(String name, Stats baseStats) {
        this.name = name;
        this.baseStats = baseStats;
        this.hp = baseStats.hp();
        this.mp = baseStats.mp();
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public boolean isAlive() { return hp > 0; }
    public List<Accessory> getAccessories() { return List.copyOf(accessories); }

    public Stats getStats() {
        Stats total = baseStats;
        for (Accessory a : accessories) {
            if (a instanceof StatModifier m) total = total.plus(m.getBonus());
        }
        return total;
    }

    public double getMoveSpeed() {
        double speed = getStats().speed();
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier m) speed *= m.getSpeedMultiplier();
        }
        return speed;
    }

    public void takeDamage(int amount) {
        double dodge = 0;
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier m) dodge += m.getDodgeChance();
        }
        if (RANDOM.nextDouble() < dodge) {
            System.out.println("  " + name + " dodged!");
            return;
        }
        hp = Math.max(0, hp - Math.max(1, amount - getStats().defense()));
        System.out.println("  " + name + " HP " + hp + (isAlive() ? "" : " (defeated)"));
    }

    public boolean applyStatus(String status) {
        for (Accessory a : accessories) {
            if (a instanceof StatusGuard g && g.blocks(status)) {
                System.out.println("  " + a.getName() + " blocks " + status);
                return false;
            }
        }
        statuses.add(status);
        System.out.println("  " + name + " is " + status);
        return true;
    }

    public boolean equip(Accessory a) {
        boolean ok = accessories.size() < 3 && !accessories.contains(a) && a.canBeEquippedBy(this);
        if (ok) accessories.add(a);
        System.out.println(name + (ok ? " equips " : " cannot equip ") + a.getName());
        return ok;
    }

    public boolean unequip(Accessory a) {
        return accessories.remove(a);
    }

    // Shared by Fighter and Support
    protected void hit(Character target, int damage) {
        if (!isAlive() || !target.isAlive()) return;
        System.out.println(name + " attacks " + target.getName());
        target.takeDamage(damage);
    }

    // Shared by Mage and Support
    protected void cast(String spell, Character target) {
        int cost = spell.equals("Fire") ? 5 : spell.equals("Thunder") ? 8 : -1;
        if (cost < 0 || mp < cost || !isAlive() || !target.isAlive()) {
            System.out.println(name + " cannot cast " + spell);
            return;
        }
        mp -= cost;
        System.out.println(name + " casts " + spell + " on " + target.getName() + " (MP " + mp + ")");
        target.takeDamage(getStats().magic() * cost / 2);
    }

    @Override
    public String toString() {
        return name + " HP " + hp + ", MP " + mp + ", " + getStats() + ", move " + getMoveSpeed()
                + (statuses.isEmpty() ? "" : ", " + statuses);
    }
}