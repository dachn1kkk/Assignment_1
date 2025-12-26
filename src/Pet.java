public class Pet {

    private String name;
    private String type;
    private int age;
    private boolean vaccinated;

    public Pet(String name, String type, int age, boolean vaccinated) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.vaccinated = vaccinated;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getAge() {
        return age;
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public boolean isYoung() {
        return age < 2;
    }

    public void increaseAge() {
        age++;
    }

    @Override
    public String toString() {
        return "Pet{name='" + name +
                "', type='" + type +
                "', age=" + age +
                ", vaccinated=" + vaccinated + "}";
    }
}
