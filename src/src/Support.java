public class Support extends BaseCharacter implements Attacker, SpellCaster {
    private boolean buffed = false;

    public Support(String name) {
        super(name, new Stats(90, 25, 9, 9, 5, 11));
    }

    public void attack(Character target) {
        hit(target, getStats().strength() * 2);
    }

    public void castSpell(String spell, Character target) {
        if (spell.equals("Buff")) buffSelf();
        else cast(spell, target);
    }

    @Override
    public Stats getStats() {
        Stats s = super.getStats();
        return buffed ? s.plus(new Stats(0, 0, 6, 6, 0, 0)) : s;
    }

    private void buffSelf() {
        if (buffed || mp < 6) return;
        mp -= 6;
        buffed = true;
        System.out.println(getName() + " buffs itself (MP " + mp + ")");
    }
}