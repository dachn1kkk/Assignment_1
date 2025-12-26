public class Main {
    public static void main(String[] args) {

        System.out.println("=== Veterinary Clinic Management System ===\n");

        Pet pet = new Pet("Belka", "Cat", 1, true);
        Owner owner = new Owner("Danil Tsoy", "+77071234567", 2, false);
        Veterinarian vet = new Veterinarian("Ramazanov Madiyar", "Terapia", 6, true);

        System.out.println("--- INITIAL STATE ---");
        System.out.println(pet);
        System.out.println(owner);
        System.out.println(vet);

        pet.increaseAge();
        owner.addPet();
        vet.startWork();

        System.out.println("\n--- AFTER CALLING METHODS ---");
        System.out.println(pet);
        System.out.println(owner);
        System.out.println(vet);

        System.out.println("\n=== PROGRAM COMPLETE ===");
    }
}
