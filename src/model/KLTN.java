package model;

/**
 * Generic class representing a thesis project (Khoa Luan Tot Nghiep - KLTN).
 * This class uses generics to allow flexibility in student and advisor types.
 * 
 * @param <T> the type of student (must extend Person)
 * @param <V> the type of advisor (must extend Person)
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class KLTN<T extends Person, V extends Person> implements Comparable<KLTN<?, ?>> {
    /** The student working on the thesis */
    private T student;
    
    /** The advisor guiding the thesis */
    private V advisor;
    
    /** The title/name of the thesis project */
    private String thesisName;

    /**
     * Constructs a new thesis project with the specified parameters.
     * 
     * @param student the student working on the thesis
     * @param advisor the advisor guiding the thesis
     * @param thesisName the title of the thesis project
     */
    public KLTN(T student, V advisor, String thesisName) {
        this.student = student;
        this.advisor = advisor;
        this.thesisName = thesisName;
    }

    /**
     * Gets the student of this thesis.
     * 
     * @return the student
     */
    public T getStudent() {
        return student;
    }

    /**
     * Sets the student of this thesis.
     * 
     * @param student the student to set
     */
    public void setStudent(T student) {
        this.student = student;
    }

    /**
     * Gets the advisor of this thesis.
     * 
     * @return the advisor
     */
    public V getAdvisor() {
        return advisor;
    }

    /**
     * Sets the advisor of this thesis.
     * 
     * @param advisor the advisor to set
     */
    public void setAdvisor(V advisor) {
        this.advisor = advisor;
    }

    /**
     * Gets the thesis name.
     * 
     * @return the thesis name
     */
    public String getThesisName() {
        return thesisName;
    }

    /**
     * Sets the thesis name.
     * 
     * @param thesisName the thesis name to set
     */
    public void setThesisName(String thesisName) {
        this.thesisName = thesisName;
    }

    /**
     * Compares this thesis with another thesis based on thesis name alphabetically.
     * Used for sorting thesis projects.
     * 
     * @param other the other thesis to compare with
     * @return a negative integer, zero, or a positive integer as this thesis name
     *         is less than, equal to, or greater than the specified thesis name
     */
    @Override
    public int compareTo(KLTN<?, ?> other) {
        return this.thesisName.compareToIgnoreCase(other.thesisName);
    }

    /**
     * Returns a string representation of the thesis project.
     * 
     * @return a formatted string containing thesis information
     */
    @Override
    public String toString() {
        return String.format("╔═══════════════════════════════════════════════════════════════╗\n" +
                           "║ Thesis: %-53s ║\n" +
                           "╠═══════════════════════════════════════════════════════════════╣\n" +
                           "║ Student: %-51s ║\n" +
                           "║ Advisor: %-51s ║\n" +
                           "╚═══════════════════════════════════════════════════════════════╝",
                           thesisName, student.getFullname(), advisor.getFullname());
    }
}
