import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

// Code shared by every character, written once (no duplicate code).
public abstract class BaseCharacter implements Character {
    private static final int MAX_ACCESSORIES = 3;
    private static final Random RANDOM = new Random(2026); // fixed seed = same output every run

    private final String name;
    private final List<Accessory> accessories = new ArrayList<>();
    private final List<String> statuses = new ArrayList<>();
    protected int hp;
    protected Stats baseStats;

    public BaseCharacter(String name, Stats baseStats) {
        this.name = name;
        this.baseStats = baseStats;
        this.hp = baseStats.getHp();
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int amount) {
        if (!isAlive()) return;
        if (RANDOM.nextDouble() < getDodgeChance()) {
            System.out.println("  " + name + " dodged!");
            return;
        }
        int real = Math.max(1, amount - getStats().getDefense());
        hp = Math.max(0, hp - real);
        System.out.println("  " + name + " takes " + real + " damage (HP " + hp + ")");
        if (!isAlive()) System.out.println("  " + name + " is defeated!");
    }

    public Stats getStats() {
        Stats total = baseStats;
        for (Accessory a : accessories) {
            if (a instanceof StatModifier) {
                total = total.plus(((StatModifier) a).getBonus());
            }
        }
        return total;
    }

    public double getMoveSpeed() {
        double speed = getStats().getSpeed();
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier) {
                speed *= ((MovementModifier) a).getSpeedMultiplier();
            }
        }
        return speed;
    }

    public boolean applyStatus(String status) {
        for (Accessory a : accessories) {
            if (a instanceof StatusGuard && ((StatusGuard) a).blocks(status)) {
                System.out.println("  " + a.getName() + " blocks " + status + " on " + name);
                return false;
            }
        }
        statuses.add(status);
        System.out.println("  " + name + " is now " + status);
        return true;
    }

    public boolean equip(Accessory a) {
        if (accessories.size() >= MAX_ACCESSORIES || accessories.contains(a)
                || !a.canBeEquippedBy(this)) {
            System.out.println(name + " cannot equip " + a.getName());
            return false;
        }
        accessories.add(a);
        System.out.println(name + " equips " + a.getName());
        return true;
    }

    public boolean unequip(Accessory a) {
        boolean removed = accessories.remove(a);
        if (removed) System.out.println(name + " unequips " + a.getName());
        return removed;
    }

    public List<Accessory> getAccessories() {
        return Collections.unmodifiableList(accessories);
    }

    // Used by every Attacker, so the damage code is not repeated in Fighter and Support.
    protected void hit(Character target, int damage) {
        if (!isAlive() || !target.isAlive()) return;
        System.out.println(name + " attacks " + target.getName());
        target.takeDamage(damage);
    }

    private double getDodgeChance() {
        double chance = 0;
        for (Accessory a : accessories) {
            if (a instanceof MovementModifier) {
                chance += ((MovementModifier) a).getDodgeChance();
            }
        }
        return chance;
    }

    @Override
    public String toString() {
        return name + " [HP " + hp + "/" + getStats().getHp() + "] " + getStats()
                + ", move " + getMoveSpeed() + ", accessories " + accessories
                + (statuses.isEmpty() ? "" : ", status " + statuses);
    }
}