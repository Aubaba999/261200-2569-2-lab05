public class Mage extends BaseCharacter implements SpellCaster {
    public Mage(String name) {
        super(name, new Stats(70, 40, 4, 15, 3, 9));
    }

    public void castSpell(String spell, Character target) {
        cast(spell, target);
    }
}