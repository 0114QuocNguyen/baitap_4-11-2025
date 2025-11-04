package model;

/**
 * Abstract base class representing a person with common attributes.
 * This class serves as the foundation for Student, Teacher, and Advisor classes.
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public abstract class Person {
    /** The full name of the person */
    protected String fullname;
    
    /** The email address of the person */
    protected String email;

    /**
     * Constructs a new Person with the specified attributes.
     * 
     * @param fullname the full name of the person
     * @param email the email address of the person
     */
    public Person(String fullname, String email) {
        this.fullname = fullname;
        this.email = email;
    }

    /**
     * Gets the full name of the person.
     * 
     * @return the full name
     */
    public String getFullname() {
        return fullname;
    }

    /**
     * Sets the full name of the person.
     * 
     * @param fullname the full name to set
     */
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    /**
     * Gets the email address of the person.
     * 
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the person.
     * 
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a string representation of the person.
     * 
     * @return a string containing the person's information
     */
    @Override
    public abstract String toString();
}
