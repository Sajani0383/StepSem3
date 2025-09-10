import java.util.*;
class VirtualPet {
    final String petId;
    String petName;
    String species;
    int age;
    int happiness;
    int health;
    String currentStage;
    boolean isGhost;
    static final String[] EVOLUTION_STAGES = {"Egg", "Baby", "Child", "Teen", "Adult", "Elder"};
    static int totalPetsCreated = 0;
    VirtualPet(String petName, String species, int age, int happiness, int health, String stage) {
        this.petId = generatePetId();
        this.petName = petName;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.currentStage = stage;
        this.isGhost = false;
        totalPetsCreated++;
    }
    VirtualPet() {
        this("Unknown", getRandomSpecies(), 0, 50, 50, EVOLUTION_STAGES[0]);
    }
    VirtualPet(String petName) {
        this(petName, getRandomSpecies(), 0, 60, 60, EVOLUTION_STAGES[1]);
    }
    VirtualPet(String petName, String species) {
        this(petName, species, 2, 70, 70, EVOLUTION_STAGES[2]);
    }
    static String generatePetId() {
        return UUID.randomUUID().toString();
    }
    static String getRandomSpecies() {
        String[] speciesList = {"Dragon", "Cat", "Dog", "Phoenix", "Unicorn"};
        Random rand = new Random();
        return speciesList[rand.nextInt(speciesList.length)];
    }
    void feedPet() {
        if (!isGhost) {
            happiness += 5;
            health += 10;
        }
    }
    void playWithPet() {
        if (!isGhost) {
            happiness += 10;
            health -= 5;
        }
    }
    void healPet() {
        if (!isGhost) {
            health += 15;
        }
    }
    void simulateDay() {
        if (isGhost) return;
        age++;
        Random rand = new Random();
        happiness -= rand.nextInt(10);
        health -= rand.nextInt(10);
        if (health <= 0) {
            becomeGhost();
        } else {
            evolvePet();
        }
    }
    void evolvePet() {
        if (isGhost) return;
        if (age < 2) currentStage = EVOLUTION_STAGES[1];
        else if (age < 5) currentStage = EVOLUTION_STAGES[2];
        else if (age < 10) currentStage = EVOLUTION_STAGES[3];
        else if (age < 15) currentStage = EVOLUTION_STAGES[4];
        else currentStage = EVOLUTION_STAGES[5];
    }
    void becomeGhost() {
        isGhost = true;
        species = "Ghost";
        currentStage = "Spirit";
        happiness = 0;
        health = 0;
    }
    String getPetStatus() {
        return petName + " (" + species + ") | Stage: " + currentStage +
                " | Age: " + age + " | Happiness: " + happiness +
                " | Health: " + health + " | Ghost: " + isGhost;
    }
}
public class VirtualPetSimulator {
    public static void main(String[] args) {
        ArrayList<VirtualPet> daycare = new ArrayList<>();
        daycare.add(new VirtualPet());
        daycare.add(new VirtualPet("Buddy"));
        daycare.add(new VirtualPet("Luna", "Cat"));
        daycare.add(new VirtualPet("Max", "Dragon", 7, 80, 90, "Teen"));
        for (int day = 1; day <= 7; day++) {
            System.out.println("\n--- Day " + day + " ---");
            for (VirtualPet pet : daycare) {
                pet.simulateDay();
                pet.feedPet();
                pet.playWithPet();
                System.out.println(pet.getPetStatus());
            }
        }
        System.out.println("\nTotal Pets Created: " + VirtualPet.totalPetsCreated);
    }
}
