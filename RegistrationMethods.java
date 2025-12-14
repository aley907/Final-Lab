import java.io.*; 
import java.util.Scanner;  
import java.util.Arrays; 
/**
 * This class acts as the core logic engine for the system. It handles file input/output (I/O) , reads data from the CSV file into an array
 *
 * @author Alexander Ley
 * @version V1.0
 * @since 12/14/2025 
*/
public class RegistrationMethods {
    // Instance variables [cite: 51]
    private String inputFileName;
    private String outputFileName;

    // Final static constants 
    public static final int REG_MONTH = 4; // Registration Month (April) 
    public static final int REG_YEAR = 2025; // Registration Year 
    
    // Scanner for user input
    private Scanner keyboard = new Scanner(System.in);

    // Constructor (Default)
    public RegistrationMethods() {
        this.inputFileName = "";
        this.outputFileName = "";
    }

    // 1. setFileNames() [cite: 54]
    public void setFileNames() {
        File inputFile;
        
        // Loop until a valid input file path is entered [cite: 56]
        do {
            System.out.println("Please provide the location of the csv file (e.g., registration.csv):"); // Prompt user [cite: 54]
            inputFileName = keyboard.nextLine();
            inputFile = new File(inputFileName); // Create File object to test existence [cite: 55]

            if (!inputFile.exists()) {
                System.out.println("Error: File not found at the path provided. Please try again.");
            }
        } while (!inputFile.exists());

        // Prompt for output file path [cite: 57]
        System.out.println("Please provide the desired location for the output file (e.g., output.txt):");
        outputFileName = keyboard.nextLine(); // Set outputFileName [cite: 58]
    }

    // 2. getArraySize() [cite: 61]
    public int getArraySize() throws IOException { // Throws IOException due to file operation [cite: 66]
        int count = 0; // Accumulator [cite: 63]
        File inputFile = new File(inputFileName); // Create File object [cite: 62]
        Scanner input = new Scanner(inputFile); // Create Scanner object [cite: 62]

        if (input.hasNextLine()) {
            input.nextLine(); // Move the line pointer down to ignore the header line [cite: 64]
        }
        
        // Loop while there are more lines with data [cite: 63]
        while (input.hasNextLine()) {
            input.nextLine(); // Must move line to line to avoid infinite loop [cite: 65]
            count++; // Increment accumulator [cite: 63]
        }
        
        input.close();
        return count; // Returns number of lines with data [cite: 61]
    }

    // 3. processTextToArray() [cite: 68]
    public void processTextToArray(CarOwner[] inArray) throws IOException { // Throws IOException [cite: 74]
        File inputFile = new File(inputFileName);
        Scanner inputStream = new Scanner(inputFile);

        if (inputStream.hasNextLine()) {
            // Pitfall: Make sure to clear the first line (header) [cite: 69]
            inputStream.nextLine();
        }

        int element = 0; // int var to track array element [cite: 72]
        String input;
        String[] parts;

        while (inputStream.hasNextLine() && element < inArray.length) {
            input = inputStream.nextLine();
            parts = input.split(","); // Use split based on "," to create a String array [cite: 70]
            
            // CSV is: last,first,license,month,year 
            // CarOwner constructor is: (first, last, license, month, year) [cite: 38]
            // Note: Csv has last,first reversed from constructor
            String lastName = parts[0];
            String firstName = parts[1];
            String license = parts[2];
            int month = Integer.parseInt(parts[3]);
            int year = Integer.parseInt(parts[4]);

            // Create new CarOwner object and add to inArray [cite: 68, 71]
            inArray[element] = new CarOwner(firstName, lastName, license, month, year);
            element++; // Increment element var [cite: 73]
        }

        inputStream.close();
    }

    // 4. printArrayToFile() [cite: 75]
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException { // Throws IOException [cite: 77]
        // Use FileWriter set to append (true) [cite: 76]
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter pw = new PrintWriter(fw);

        pw.println(inMsg); // Print Message Header (inMsg) [cite: 76]
        
        // Print each CarOwner object (which calls its toString())
        for (CarOwner owner : inArray) {
            pw.println(owner.toString());
        }
        pw.println(); // Add an empty line for separation (as seen in output.txt)
        
        pw.close();
    }

    // 5. flagOverdueOwners() [cite: 78]
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        // Overdue is defined as registrations over 12 months old based on REG_MONTH/REG_YEAR [cite: 79]
        // Logic: Calculate total months for current date (REG_YEAR * 12 + REG_MONTH).
        // A registration is overdue if its month/year makes it 12 or more months older than the current date.
        // Or: If (REG_YEAR - regYear) * 12 + (REG_MONTH - regMonth) >= 12
        final int currentMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0; // First pass to count occurrences [cite: 81]

        for (CarOwner owner : inArray) {
            int regMonths = owner.getYear() * 12 + owner.getMonth();
            if ((currentMonths - regMonths) >= 12) { // 12 or more months old [cite: 79]
                count++;
            }
        }
        
        // Create an array based on this size [cite: 81]
        CarOwner[] overdue = new CarOwner[count];
        int element = 0;

        // Second pass to add applicable owners to the new array [cite: 81]
        for (CarOwner owner : inArray) {
            int regMonths = owner.getYear() * 12 + owner.getMonth();
            if ((currentMonths - regMonths) >= 12) {
                overdue[element] = owner;
                element++;
            }
        }

        return overdue; // Return the new array [cite: 78]
    }

    // 6. flagAlmostDueOwners() [cite: 82]
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        // Almost Due is defined as registrations that expire in three months or less (months 10-12) [cite: 82]
        // This means the registration is 10, 11, or 12 months old relative to REG_MONTH/REG_YEAR.
        // It should NOT be over 1 year old (i.e., not overdue). [cite: 96]
        // Logic: 10 <= (currentMonths - regMonths) <= 12
        final int currentMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0; // First pass to count occurrences [cite: 81]

        for (CarOwner owner : inArray) {
            int regMonths = owner.getYear() * 12 + owner.getMonth();
            int ageInMonths = currentMonths - regMonths;
            // Check for 10, 11, or 12 months old
            if (ageInMonths >= 10 && ageInMonths <= 12) { // months 10-12 [cite: 83]
                count++;
            }
        }
        
        // Create an array based on this size [cite: 81]
        CarOwner[] almostDue = new CarOwner[count];
        int element = 0;

        // Second pass to add applicable owners to the new array [cite: 81]
        for (CarOwner owner : inArray) {
            int regMonths = owner.getYear() * 12 + owner.getMonth();
            int ageInMonths = currentMonths - regMonths;
            if (ageInMonths >= 10 && ageInMonths <= 12) {
                almostDue[element] = owner;
                element++;
            }
        }

        return almostDue; // Return the new array [cite: 82]
    }

    // 7. getOutputFileName() [cite: 84]
    public String getOutputFileName() {
        return outputFileName; // Returns the string path of the output file [cite: 84]
    }
}