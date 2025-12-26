public class Owner {

    private String name;
    private String phone;
    private int petsCount;
    private boolean vip;

    public Owner(String name, String phone, int petsCount, boolean vip) {
        this.name = name;
        this.phone = phone;
        this.petsCount = petsCount;
        this.vip = vip;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getPetsCount() {
        return petsCount;
    }

    public boolean isVip() {
        return vip;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPetsCount(int petsCount) {
        this.petsCount = petsCount;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public void addPet() {
        petsCount++;
    }

    public boolean hasManyPets() {
        return petsCount >= 3;
    }

    @Override
    public String toString() {
        return "Owner{name='" + name +
                "', phone='" + phone +
                "', petsCount=" + petsCount +
                ", vip=" + vip + "}";
    }
}
