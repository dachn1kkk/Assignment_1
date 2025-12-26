public class Veterinarian {

    private String name;
    private String specialization;
    private int experience;
    private boolean available;

    public Veterinarian(String name, String specialization, int experience, boolean available) {
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.available = available;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isExperienced() {
        return experience >= 5;
    }

    public void startWork() {
        available = false;
    }

    @Override
    public String toString() {
        return "Veterinarian{name='" + name +
                "', specialization='" + specialization +
                "', experience=" + experience +
                ", available=" + available + "}";
    }
}

