public class Support extends BaseSpellCaster implements Attacker {
    private static final Stats BUFF = new Stats(0, 0, 6, 6, 0, 0);
    private boolean buffed = false;

    public Support(String name) {
        super(name, new Stats(90, 25, 9, 9, 5, 11));
    }

    public void attack(Character target) {
        hit(target, getStats().getStrength() * 2);
    }

    @Override
    public void castSpell(String spell, Character target) {
        if (spell.equals("Buff")) {
            buffSelf();
        } else {
            super.castSpell(spell, target);
        }
    }

    @Override
    public Stats getStats() {
        return buffed ? super.getStats().plus(BUFF) : super.getStats();
    }

    private void buffSelf() {
        if (buffed || !spendMp(6)) return;
        buffed = true;
        System.out.println(getName() + " buffs itself (+6 STR, +6 MAG, MP " + getMp() + ")");
    }
}