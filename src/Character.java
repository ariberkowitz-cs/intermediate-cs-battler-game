/**
 * One fighter in a battle. Both the player's fighter and the enemy's fighter
 * are Characters.
 */
public class Character {

    private String name;
    private int health;
    private int maxHp;
    private double height;
    private int level;
    private Type type; // TODO (Type team): change to Type
    private int attack;
    private int speed;

    private Move move1;
    private Move move2;
    private Move move3;
    private StatusEffect status;
    // TODO (Sprites): sprite
    // TODO (Move team): move1, move2, move3
    // TODO (StatusEffect team): status
    private HeldItem heldItem;
    private Sprite sprite;

    /** Creates a Character at full health (health starts equal to maxHp). */
    public Character(String name, int maxHp, double height, int level,
            Type type, int attack, int speed) {
        setName(name);
        setMaxHp(maxHp);
        this.health = maxHp;
        setHeight(height);
        setLevel(level);
        setType(type);
        setAttack(attack);
        setSpeed(speed);
        // TODO (Sprite): can choose a default sprite
    }


    // ----- accessors -----

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public double getHeight() {
        return height;
    }

    public int getLevel() {
        return level;
    }

    public Type getType() { // TODO (Type team): return a Type
        return type;
    }

    public int getAttack() {
        return attack;
    }

    public int getSpeed() {
        return speed;
    }

    public StatusEffect getStatus(){
        return status;
    }

    /** True when this Character has 0 health. */
    public boolean isFainted() {
        return health == 0;
    }

    // ----- mutators -----

    public void setName(String name) {
        Utility.validateNotNull(name);
        this.name = name;
    }

    /** Sets health, kept between 0 and maxHp. */
    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > maxHp) {
            this.health = maxHp;
        } else {
            this.health = health;
        }
    }

    public void setMaxHp(int maxHp) {
        if (maxHp <= 0) {
            throw new IllegalArgumentException("maxHp must be greater than 0: " + maxHp);
        }
        this.maxHp = maxHp;
    }

    public void setHeight(double height) {
        if (height < 0) {
            throw new IllegalArgumentException("height cannot be negative: " + height);
        }
        this.height = height;
    }

    public void setLevel(int level) {
        Utility.validateNonNegative(level);
        this.level = level;
    }

    public void setType(Type type) {
    Utility.validateNotNull(type);
    this.type = type;
}

    public void setAttack(int attack) {
        Utility.validateNonNegative(attack);
        this.attack = attack;
    }

    public void setSpeed(int speed) {
        Utility.validateNonNegative(speed);
        this.speed = speed;
    }

    // ----- provided battle methods -----

    /** Lowers health by amount, never below 0. */
    public void takeDamage(int amount) {
    Utility.validateNonNegative(amount);

    if (heldItem != null) {
        amount = heldItem.modifyDefense(amount);
    }

    setHealth(health - amount);
    if (sprite != null) {
    sprite.animateHit();
}
}
    // =====================================================================
    // STUBS: each team replaces the body of its own methods below.
    // =====================================================================

    // ----- Move team -----

    /**
     * Returns move 1, 2, or 3. Throws an IllegalArgumentException for any other
     * number.
     */
    public Move getMove(int number) {
        Utility.validateInRange(number, 1, 3);
        if (number == 1) {
            return move1;
        } else if (number == 2) {
            return move2;
        } else {
            return move3;
        }
    }

    //to set the character's move, number is which move and then all the inputs
    public void setMove(int number, String name, AttackCategories category, ElementTypes type, 
        double accuracy, int power, StatType stat, int amount, StatusEffect effect) {
            if (number == 1) {
            move1 = new Move(name, category, type, accuracy, power, stat, amount, effect);
        } else if (number == 2) {
            move2 = new Move(name, category, type, accuracy, power, stat, amount, effect);
        } else {
            move3 = new Move(name, category, type, accuracy, power, stat, amount, effect);
        }
        }

    /** Raises attack or speed by amount. (The UsableItem team uses this too.) */
    public void increaseStat(StatType stat, int amount) {
        if (stat == StatType.ATTACK) {
            setAttack((int)(attack + (((amount * 0.5)) * attack)));
        } else if (stat == StatType.SPEED) {
        } else if (stat == StatType.SPEED) {
            setSpeed((int)(speed + (((amount * 0.5)) * speed)));
        }
        
    }

    // ----- UsableItem team -----

    /**
     * Raises health by amount, never above maxHp. A fainted Character can't be
     * healed.
     */
    public void heal(int amount) {
        if (health > 0) {
            health += amount;
            if (health > maxHp) {
                health = maxHp;
            }
        }
        System.out.println("Character's New Health: " + health);
    }

    // ----- StatusEffect team -----

    /** Gives this Character a copy of effect. Returns false if it didn't work. */
    public boolean applyStatus(StatusEffect effect) {
    Utility.validateNotNull(effect);

    if (status != null) {
        return false;
    }

    if (heldItem != null && heldItem.blocksStatus(effect)) {
        return false;
    }

    status = effect;
    return true;
}

    /** Removes this Character's status. */
    public void clearStatus() {
        // TODO (StatusEffect team)
        status = null;
        
    }

    /**
     * Runs the status at the start of this Character's turn. False means skip the
     * turn.
     */
    public boolean canAct() {
        // TODO (StatusEffect team)
       if(status == null){
        return true;
       }
       boolean canAct = status.onTurnStart(this);

       if(status.isExpired()) {
        System.out.println(name + " is no longer affected by " + status.getType() + ".");

        clearStatus();
    }
    return canAct;
}

    // ----- HeldItem team -----

    /** Returns this Character's held item, or null if it has none. */
    public HeldItem getHeldItem() {
        // TODO (HeldItem team)
        return null;
    }

    /** Gives this Character a held item (null means no item). */
    public void setHeldItem(HeldItem item) {
        // TODO (HeldItem team)
    }

    // ------ Sprite ------
    public Sprite getSprite() {
    return sprite;
    }

/** new art. */
public void setSprite(Sprite sprite) {
    Utility.validateNotNull(sprite);
    this.sprite = sprite;
}
    // =====================================================================

    public String toString() {
        return "\n"
                + "+---------------------------------------+\n"
                + "|           CHARACTER PROFILE \t\t|\n"
                + "+---------------------------------------+\n"
                + "|\t\t\t\t\t|\n"
                + "|🔷NAME:      " + name + "\t\t\t|\n"
                + "|🔥TYPE:      " + type + "\t\t\t|\n"
                + "|🌊LEVEL:     " + level + "\t\t\t|\n"
                + "|\t\t\t\t\t|\n"
                + "+---------------------------------------+\n"
                + "|            Vital Statistics\t\t|\n"
                + "+---------------------------------------+\n"
                + "|🔋HEALTH:    " + health + "HP\t\t\t|\n"
                + "|✅STATUS:    " + (!isFainted() ? "ALIVE\t\t\t|" : "DEFEATED\t\t\t|") + "\n"
                + "|EFFECT:      " + (status == null? "None" : status) + "\t\t\t|\n"
                + "|📏HEIGHT:    " + height + "m\t\t\t|\n"
                + "|🔪ATTACK:    " + attack + "\t\t\t|\n"
                + "+---------------------------------------+\n";
    }
}
