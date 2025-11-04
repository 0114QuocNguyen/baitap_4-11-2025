package model;

/**
 * Represents a teacher with an ID, full name, email, and academic title.
 * Teachers can serve as advisors for student thesis projects.
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class Teacher extends Person {
    /** The unique identifier of the teacher */
    private String id;
    
    /** The academic title of the teacher (e.g., Professor, Associate Professor) */
    private String title;

    /**
     * Constructs a new Teacher with the specified attributes.
     * 
     * @param fullname the full name of the teacher
     * @param id the unique identifier of the teacher
     * @param email the email address of the teacher
     * @param title the academic title of the teacher
     */
    public Teacher(String fullname, String id, String email, String title) {
        super(fullname, email);
        this.id = id;
        this.title = title;
    }

    /**
     * Gets the ID of the teacher.
     * 
     * @return the teacher ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the teacher.
     * 
     * @param id the teacher ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the academic title of the teacher.
     * 
     * @return the academic title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the academic title of the teacher.
     * 
     * @param title the academic title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns a string representation of the teacher.
     * 
     * @return a formatted string containing teacher information
     */
    @Override
    public String toString() {
        return String.format("Teacher[ID=%s, Name=%s, Title=%s, Email=%s]", 
                           id, fullname, title, email);
    }
}
