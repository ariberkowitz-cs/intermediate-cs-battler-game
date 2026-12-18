/**
 * HeldItem: written by the HeldItem team.
 * See the "HeldItem" section of the project handout for the full spec,
 * and TestHeldItem.java for the scenarios your class must pass.
 */
public class HeldItem {
    // TODO (HeldItem team): instance variables, constructor(s), methods, toString()
    private String name;
    private double attackMultiplier = 1.0;
    private double damageReduction = 0.0;
    private StatusTypes protectsAgainst;

    public HeldItem(String name, double attackMultiplier, double damageReduction, StatusTypes protectsAgainst) {
        this.name = name;
        this.attackMultiplier = attackMultiplier;
        this.damageReduction = damageReduction;
        this.protectsAgainst = protectsAgainst;
    }

    public String getName() {
        return name;
    }

    public int modifyAttack(int damage) {
        return (int)(damage * attackMultiplier);
    }

    public int modifyDefense(int damage) {
        return (int)(damage * (1 - damageReduction));
    }

    public boolean blocksStatus(StatusEffect effect) {
        if (effect != null && effect.getType() == protectsAgainst) {            return true;
        } else {
            return false;
        }
    }

    //message for toString. I just check to see what parameters have been tweaked in the held item and make a string based on that.
    public String toString() {
        String info = "";
        if (attackMultiplier > 1.0) {
            info = " does " + attackMultiplier*100 + "% damage)";
        } else if (damageReduction > 0.0) {
            info = " (blocks " + damageReduction*100 + "% damage)";
        } else if (protectsAgainst != null) {
            info = " (blocks attacks from " + protectsAgainst + ")";
        }

        String item = name + info;
        return item;
    }
}