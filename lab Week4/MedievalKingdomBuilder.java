import java.util.*;
abstract class MagicalStructure {
    String structureName;
    int magicPower;
    String location;
    boolean isActive;
    MagicalStructure(String structureName, int magicPower, String location, boolean isActive) {
        this.structureName = structureName;
        this.magicPower = magicPower;
        this.location = location;
        this.isActive = isActive;
    }
    MagicalStructure(String structureName, int magicPower, String location) {
        this(structureName, magicPower, location, true);
    }
    MagicalStructure(String structureName) {
        this(structureName, 50, "Unknown", true);
    }
    abstract String castMagicSpell();
}
class WizardTower extends MagicalStructure {
    int spellCapacity;
    String[] knownSpells;
    WizardTower(String name) {
        this(name, 100, "Hilltop", true, 5, new String[]{"Fireball"});
    }
    WizardTower(String name, String[] spells) {
        this(name, 150, "Mountain", true, spells.length, spells);
    }
    WizardTower(String name, int capacity, String[] spells) {
        this(name, 200, "Sacred Peak", true, capacity, spells);
    }
    WizardTower(String name, int power, String location, boolean active, int capacity, String[] spells) {
        super(name, power, location, active);
        this.spellCapacity = capacity;
        this.knownSpells = spells;
    }
    String castMagicSpell() {
        return structureName + " casts " + (knownSpells.length > 0 ? knownSpells[0] : "a weak spell");
    }
}
class EnchantedCastle extends MagicalStructure {
    int defenseRating;
    boolean hasDrawbridge;
    EnchantedCastle(String name) {
        this(name, 80, "Plains", true, 50, false);
    }
    EnchantedCastle(String name, int defense) {
        this(name, 120, "Valley", true, defense, true);
    }
    EnchantedCastle(String name, int power, String location, boolean active, int defense, boolean drawbridge) {
        super(name, power, location, active);
        this.defenseRating = defense;
        this.hasDrawbridge = drawbridge;
    }
    String castMagicSpell() {
        return structureName + " radiates protective aura!";
    }
}
class MysticLibrary extends MagicalStructure {
    int bookCount;
    String ancientLanguage;
    MysticLibrary(String name) {
        this(name, 70, "Town", true, 100, "None");
    }
    MysticLibrary(String name, int books, String lang) {
        this(name, 120, "Sacred Grove", true, books, lang);
    }
    MysticLibrary(String name, int power, String location, boolean active, int books, String lang) {
        super(name, power, location, active);
        this.bookCount = books;
        this.ancientLanguage = lang;
    }
    String castMagicSpell() {
        return structureName + " whispers knowledge in " + ancientLanguage;
    }
}
class DragonLair extends MagicalStructure {
    String dragonType;
    int treasureValue;
    DragonLair(String name) {
        this(name, 200, "Cave", true, "Fire Dragon", 1000);
    }
    DragonLair(String name, String dragonType) {
        this(name, 250, "Volcano", true, dragonType, 2000);
    }
    DragonLair(String name, int power, String location, boolean active, String dragonType, int treasure) {
        super(name, power, location, active);
        this.dragonType = dragonType;
        this.treasureValue = treasure;
    }
    String castMagicSpell() {
        return structureName + " unleashes dragon flames of " + dragonType;
    }
}
class StructureInteractions {
    static boolean canStructuresInteract(MagicalStructure s1, MagicalStructure s2) {
        return !(s1 instanceof DragonLair && s2 instanceof DragonLair);
    }
    static String performMagicBattle(MagicalStructure attacker, MagicalStructure defender) {
        if (!canStructuresInteract(attacker, defender)) return "No battle possible";
        return attacker.magicPower > defender.magicPower ?
                attacker.structureName + " wins!" : defender.structureName + " wins!";
    }
    static int calculateKingdomMagicPower(MagicalStructure[] structures) {
        int total = 0;
        for (MagicalStructure s : structures) {
            total += s.magicPower;
        }
        return total;
    }
    static void applySpecialEffects(MagicalStructure[] structures) {
        for (MagicalStructure s1 : structures) {
            for (MagicalStructure s2 : structures) {
                if (s1 instanceof WizardTower && s2 instanceof MysticLibrary) {
                    ((WizardTower) s1).spellCapacity *= 2;
                }
                if (s1 instanceof EnchantedCastle && s2 instanceof DragonLair) {
                    ((EnchantedCastle) s1).defenseRating *= 3;
                }
            }
        }
        int towerCount = 0;
        for (MagicalStructure s : structures) if (s instanceof WizardTower) towerCount++;
        if (towerCount > 1) {
            for (MagicalStructure s : structures) {
                if (s instanceof WizardTower) ((WizardTower) s).spellCapacity += 10;
            }
        }
    }
}
class KingdomManager {
    static void categorizeStructures(MagicalStructure[] structures) {
        for (MagicalStructure s : structures) {
            if (s instanceof WizardTower) System.out.println(s.structureName + " is a Wizard Tower");
            else if (s instanceof EnchantedCastle) System.out.println(s.structureName + " is an Enchanted Castle");
            else if (s instanceof MysticLibrary) System.out.println(s.structureName + " is a Mystic Library");
            else if (s instanceof DragonLair) System.out.println(s.structureName + " is a Dragon Lair");
        }
    }
    static void calculateTaxes(MagicalStructure[] structures) {
        for (MagicalStructure s : structures) {
            int tax;
            if (s instanceof WizardTower) tax = 100;
            else if (s instanceof EnchantedCastle) tax = 200;
            else if (s instanceof MysticLibrary) tax = 150;
            else tax = 300;
            System.out.println(s.structureName + " pays tax: " + tax);
        }
    }
    static void determineSpecialization(MagicalStructure[] structures) {
        int magic = 0, defense = 0, knowledge = 0, dragons = 0;
        for (MagicalStructure s : structures) {
            if (s instanceof WizardTower) magic++;
            else if (s instanceof EnchantedCastle) defense++;
            else if (s instanceof MysticLibrary) knowledge++;
            else if (s instanceof DragonLair) dragons++;
        }
        if (magic >= defense && magic >= knowledge && magic >= dragons) 
            System.out.println("Kingdom is Magic-focused");
        else if (defense >= magic && defense >= knowledge && defense >= dragons) 
            System.out.println("Kingdom is Defense-focused");
        else if (knowledge >= magic && knowledge >= defense && knowledge >= dragons) 
            System.out.println("Kingdom is Knowledge-focused");
        else System.out.println("Kingdom is Dragon-focused");
    }
}
public class MedievalKingdomBuilder {
    public static void main(String[] args) {
        MagicalStructure[] kingdom = {
                new WizardTower("Arcane Spire"),
                new WizardTower("Storm Tower", new String[]{"Lightning", "Ice"}),
                new EnchantedCastle("Royal Keep", 200),
                new MysticLibrary("Elder Library", 300, "Ancient Runes"),
                new DragonLair("Cinder Lair", "Shadow Dragon")
        };
        KingdomManager.categorizeStructures(kingdom);
        StructureInteractions.applySpecialEffects(kingdom);
        System.out.println("\nBattle: " + StructureInteractions.performMagicBattle(kingdom[0], kingdom[2]));
        System.out.println("\nTotal Magic Power: " + StructureInteractions.calculateKingdomMagicPower(kingdom));
        KingdomManager.calculateTaxes(kingdom);
        KingdomManager.determineSpecialization(kingdom);
    }
}
