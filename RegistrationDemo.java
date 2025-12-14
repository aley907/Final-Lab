import java.io.IOException; 
/**
 * This is the main executable class that demonstrates the system's functionality.
 *
 * @author Alexander Ley
 * @version V1.0
 * @since 12/14/2025
 */


public class RegistrationDemo {
    public static void main(String[] args) {
        try {
            // 1. Create a RegistrationMethods object [cite: 86]
            RegistrationMethods dmv = new RegistrationMethods();

            // 2. Invoke setFileNames() [cite: 87]
            dmv.setFileNames();

            // 3. Invoke getArraySize() and assign to int var size [cite: 88]
            int size = dmv.getArraySize();
            
            // 4. Create a CarOwner[] called ltState set to size [cite: 89]
            CarOwner[] ltState = new CarOwner[size];
            
            // 5. Invoke processTextToArray() [cite: 90]
            dmv.processTextToArray(ltState);
            
            // 6. Invoke printArrayToFile() for the initial list [cite: 91, 92]
            dmv.printArrayToFile("List of Car Owners", ltState);
            
            // 7. Use flagOverdueOwners() to create overdue array [cite: 93]
            CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
            
            // 8. Use printArrayToFile() to print overdue array [cite: 94]
            dmv.printArrayToFile("Owners with Expired Registration", overdue);
            
            // 9. Use flagAlmostDueOwners() to create almostDue array [cite: 96]
            CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
            
            // 10. Use printArrayToFile() to print almostDue array [cite: 97]
            dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

            // 11. Use getOutputFileName() and print to screen [cite: 98]
            System.out.println("\nProcessing complete. Output file is located at: " + dmv.getOutputFileName());

        } catch (IOException e) {
            // Handle checked exception for file operations [cite: 66, 74, 77]
            System.err.println("An I/O error occurred: " + e.getMessage());
        }
    }
}