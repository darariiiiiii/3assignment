import java.time.LocalDate;

public class Donation {
    private double amount;
    private LocalDate donationDate;
    private Donor donor;
    private Charity charity;
    private String purpose;
    public Donation(double amount, LocalDate donationDate, Donor donor, Charity charity, String purpose) {
        this.amount = amount;
        this.donationDate = donationDate;
        this.donor = donor;
        this.charity = charity;
        this.purpose = purpose;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDate getDonationDate() {
        return donationDate;
    }
    public Donor getDonor() {
        return donor;
    }
    public Charity getCharity() {
        return charity;
    }
    public String getPurpose() {
        return purpose;
    }
    public void printInfo() {
        System.out.println("Donation amount: " + amount);
        System.out.println("Donation date: " + donationDate);
        System.out.println("Donor name: " + donor.getName());
        System.out.println("Charity name: " + charity.getName());
        System.out.println("Purpose: " + purpose);
    }
    @Override
    public String toString() {
        return "Donation{amount=" + amount +
                ", donor=" + donor.getName() +
                ", charity=" + charity.getName() +
                ", date=" + donationDate +
                ", purpose='" + purpose + "'}";
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Donation) {
            Donation other = (Donation) obj;
            return this.amount == other.amount &&
                    this.donor.equals(other.donor);
        }
        return false;
    }
    @Override
    public int hashCode() {
        return (int) amount + donor.hashCode();
    }
}