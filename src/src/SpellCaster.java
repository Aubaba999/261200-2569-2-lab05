public interface SpellCaster extends Character {
    int getMp();
    void castSpell(String spell, Character target);
}