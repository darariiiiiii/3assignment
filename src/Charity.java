public class Charity {
    private int charityId;
    private String name;
    private String description;
    private double targetAmount;
    private double collectedAmount;
    public Charity(int charityId, String name, String description, double targetAmount, double collectedAmount) {
        this.charityId = charityId;
        this.name = name;
        this.description = description;
        this.targetAmount = targetAmount;
        this.collectedAmount = collectedAmount;
    }
    public int getCharityId() {
        return this.charityId;
    }
    public String getName() {
        return this.name;
    }
    public String getDescription() {
        return this.description;
    }
    public double getTargetAmount() {
        return this.targetAmount;
    }
    public double getCollectedAmount() {
        return this.collectedAmount;
    }
    public void setCollectedAmount(double collectedAmount) {
        this.collectedAmount = collectedAmount;
    }
    public void printInfo() {
        System.out.println("Charity ID: " + this.charityId);
        System.out.println("Name: " + this.name);
        System.out.println("Description: " + this.description);
        System.out.println("Target amount: " + this.targetAmount);
        System.out.println("Collected amount: " + this.collectedAmount);
    }
    public String toString() {
        return "Charity{name='" + this.name + "', collected=" + this.collectedAmount + ", target=" + this.targetAmount + "}";
    }
    public boolean equals(Object obj) {
        if (obj instanceof Charity other) {
            return this.charityId == other.charityId;
        } else {
            return false;
        }
    }
    public int hashCode() {
        return this.charityId;
    }
}