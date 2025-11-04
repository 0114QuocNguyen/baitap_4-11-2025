package model;

/**
 * Represents a student with an ID, full name, and email.
 * Students are involved in thesis projects (KLTN) with advisors.
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class Student extends Person {
    /** The unique identifier of the student */
    private String id;

    /**
     * Constructs a new Student with the specified attributes.
     * 
     * @param fullname the full name of the student
     * @param id the unique identifier of the student
     * @param email the email address of the student
     */
    public Student(String fullname, String id, String email) {
        super(fullname, email);
        this.id = id;
    }

    /**
     * Gets the ID of the student.
     * 
     * @return the student ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the student.
     * 
     * @param id the student ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns a string representation of the student.
     * 
     * @return a formatted string containing student information
     */
    @Override
    public String toString() {
        return String.format("Student[ID=%s, Name=%s, Email=%s]", id, fullname, email);
    }
}
