
/**
 * This class extends Citizen  to represent a registered vehicle owner. It adds specific details such as the vehicle license number, registration month, and year.
 *
 * @author Alexander Ley
 * @version V1.0
 * @since 12/14/2025
 */


public class CarOwner extends Citizen {
    // Instance variables [cite: 34, 35, 36]
    private String license;
    private int month;
    private int year;

    // No-argument constructor 
    public CarOwner() {
        super(); // Calls Citizen no-arg constructor to set names to "No Name" 
        this.license = "Not Assigned"; // Sets license to "Not Assigned" 
        this.month = 0; // Sets month to 0 
        this.year = 0;   // Sets year to 0 
    }

    // Five-argument constructor [cite: 29, 38]
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast); // Calls Citizen constructor for names 
        this.license = inLicense; // Sets license 
        this.month = inMonth;     // Sets month 
        this.year = inYear;       // Sets year 
    }

    // Getter methods [cite: 47]
    public String getLicense() {
        return license; // Returns license [cite: 40]
    }

    public int getMonth() {
        return month; // Returns month [cite: 42]
    }

    public int getYear() {
        return year; // Returns year [cite: 44]
    }

    // Setter methods [cite: 47]
    public void setLicense(String inLicense) {
        this.license = inLicense; // Sets license [cite: 39]
    }

    public void setMonth(int inMonth) {
        this.month = inMonth; // Sets month [cite: 41]
    }

    public void setYear(int inYear) {
        this.year = inYear; // Sets year [cite: 43]
    }

    // Override toString() method [cite: 48]
    @Override
    public String toString() {
        // Returns firstName, space, lastName (via super.toString()), then license, then month/year
        // Uses "\t" for nice lining up [cite: 50]
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year; // [cite: 48, 49, 50]
    }
}