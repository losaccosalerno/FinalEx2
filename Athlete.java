import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Represents an Olympic athlete with a name and event.
 *
 * @author Lorence Sacco-Salerno
 * @since 05/30/2025
 * @version v1F.03.26
 */
public class Athlete extends Person
{
    private String eventName;
    private String inputFile;
    private String outputFile;

    public static final int ARRAY_SIZE = 4;

    /**
     * Default constructor that sets name and eventName to TBD.
     */
    public Athlete()
    {
        super("TBD");
        eventName = "TBD";
    }

    /**
     * Constructor that sets name and eventName.
     *
     * @param inName the athlete's name
     * @param inEventName the athlete's event name
     */
    public Athlete(String inName, String inEventName)
    {
        super(inName);
        eventName = inEventName;
    }

    /**
     * Collects and validates the input file path and sets the output file path.
     */
    public void setFileNames()
    {
        Scanner keyboard = new Scanner(System.in);
        File checkFile;

        do
        {
            System.out.print("Enter the full path for athletes.csv (/Users/lorencesacco/Desktop/SCHOOL/FinalExam2/athletes.csv): ");
            inputFile = keyboard.nextLine();

            checkFile = new File(inputFile);

            if (!checkFile.exists())
            {
                System.out.println("Invalid file path. Please try again.");
            }

        } while (!checkFile.exists());

        outputFile = "/Users/lorencesacco/Desktop/SCHOOL/FinalExam2/final.txt";
    }

    /**
     * Reads athletes.csv and stores the data into an Athlete array.
     *
     * @return an array of Athlete objects
     * @throws IOException if the input file cannot be read
     */
    public Athlete[] csv2Array() throws IOException
    {
        Athlete[] athletes = new Athlete[ARRAY_SIZE];

        Scanner fileScan = new Scanner(new File(inputFile));

        int index = 0;

        while (fileScan.hasNextLine() && index < ARRAY_SIZE)
        {
            String line = fileScan.nextLine();
            String[] parts = line.split(",");

            athletes[index] = new Athlete(parts[0], parts[1]);

            index++;
        }

        fileScan.close();

        return athletes;
    }

    /**
     * Sets the athlete's event name.
     *
     * @param newEventName the new event name
     */
    public void setEventName(String newEventName)
    {
        eventName = newEventName;
    }

    /**
     * Prints the Athlete array to the output file.
     *
     * @param inArray the Athlete array
     * @param inMsg the message printed before the array
     * @throws IOException if the output file cannot be written
     */
    public void printArray2File(Athlete[] inArray, String inMsg) throws IOException
    {
        PrintWriter output = new PrintWriter(new FileWriter(outputFile, true));

        output.println(inMsg);
        output.println("Athlete\t\tEvent Name");

        for (int i = 0; i < inArray.length; i++)
        {
            output.println(inArray[i]);
        }

        output.println();

        output.close();
    }

    /**
     * Returns the athlete's name and event name.
     *
     * @return name, tab, and event name
     */
    public String toString()
    {
        return getName() + "\t\t" + eventName;
    }
}
