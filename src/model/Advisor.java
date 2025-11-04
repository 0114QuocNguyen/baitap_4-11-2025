package model;

/**
 * Represents an external advisor (not affiliated with the institution).
 * Advisors have a full name and email but no institutional ID.
 * They can guide students on thesis projects from outside the institution.
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class Advisor extends Person {
    /** The organization or company the advisor is affiliated with */
    private String organization;

    /**
     * Constructs a new Advisor with the specified attributes.
     * 
     * @param fullname the full name of the advisor
     * @param email the email address of the advisor
     * @param organization the organization the advisor represents
     */
    public Advisor(String fullname, String email, String organization) {
        super(fullname, email);
        this.organization = organization;
    }

    /**
     * Gets the organization of the advisor.
     * 
     * @return the organization name
     */
    public String getOrganization() {
        return organization;
    }

    /**
     * Sets the organization of the advisor.
     * 
     * @param organization the organization name to set
     */
    public void setOrganization(String organization) {
        this.organization = organization;
    }

    /**
     * Returns a string representation of the advisor.
     * 
     * @return a formatted string containing advisor information
     */
    @Override
    public String toString() {
        return String.format("Advisor[Name=%s, Organization=%s, Email=%s]", 
                           fullname, organization, email);
    }
}
