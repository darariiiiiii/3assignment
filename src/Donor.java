public class Donor extends Person {
    private String contactEmail;
    private boolean isAnonymous;
    public Donor(int id, String name, String contactEmail, boolean isAnonymous) {
        super(id, name);
        this.contactEmail = contactEmail;
        this.isAnonymous = isAnonymous;
    }
    public String getContactEmail() {
        return contactEmail;
    }
    public boolean isAnonymous() {
        return isAnonymous;
    }
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
    public void setAnonymous(boolean isAnonymous) {
        this.isAnonymous = isAnonymous;
    }
    @Override
    public void printInfo() {
        System.out.println("Donor ID: " + getId());
        System.out.println("Donor name: " + getName());
        if (isAnonymous) {
            System.out.println("Donor is anonymous");
        } else {
            System.out.println("Email: " + contactEmail);
        }
    }
    @Override
    public String toString() {
        return "Donor{name='" + getName() + "', email=" +
                (isAnonymous ? "hidden" : contactEmail) + "}";
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Donor) {
            Donor other = (Donor) obj;
            return this.getId() == other.getId();
        }
        return false;
    }
    @Override
    public int hashCode() {
        return getId();
    }
}