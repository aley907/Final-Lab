
/**
 * This is the base class that defines the fundamental identity of a person, holding the first name and last name.
 *
 * @author Alexander Ley
 * @version V1.0
 * @since 12/14/2025
 * 
 */

public class Citizen {
    // Instance variables [cite: 16]
    private String firstName;
    private String lastName;

    // No-argument constructor [cite: 28]
    public Citizen() {
        this.firstName = "No Name"; // Sets firstName to "No Name" [cite: 28]
        this.lastName = "No Name"; // Sets lastName to "No Name" [cite: 28]
    }

    // Two-argument constructor [cite: 22, 28]
    public Citizen(String inFirst, String inLast) {
        this.firstName = inFirst; // Sets firstName to value passed in [cite: 28]
        this.lastName = inLast;   // Sets lastName to value passed in [cite: 28]
    }

    // Getter methods [cite: 16]
    public String getFirstName() {
        return firstName; // Returns firstName [cite: 24]
    }

    public String getLastName() {
        return lastName; // Returns lastName [cite: 26]
    }

    // Setter methods [cite: 16]
    public void setFirstName(String inFirst) {
        this.firstName = inFirst; // Sets firstName [cite: 23]
    }

    public void setLastName(String inLast) {
        this.lastName = inLast; // Sets lastName [cite: 25]
    }

    // toString() method [cite: 17]
    @Override
    public String toString() {
        // Returns firstName, a space, and lastName [cite: 17]
        return firstName + " " + lastName;
    }
}