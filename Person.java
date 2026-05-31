/**
 * Represents a basic person with a name.
 *
 * @author Lorence Sacco-Salerno
 * @since 05/30/2025
 * @version v1F.02.26
 */
public class Person {
    private String name;

    /**
     * Default constructor that sets name to TBD.
     */
    public Person()
    {
        name = "TBD";
    }

    /**
     * Constructor that sets the name.
     *
     * @param inName the person's name
     */
    public Person(String inName)
    {
        name = inName;
    }

    /**
     * Sets the person's name.
     *
     * @param newName the new name
     */
    public void setName(String newName)
    {
        name = newName;
    }

    /**
     * Gets the person's name.
     *
     * @return the person's name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns the person's name.
     *
     * @return name
     */
    public String toString()
    {
        return name;
    }
}