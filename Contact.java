package contact;

/**
 * Contact.java
 *
 * Author: Akhi
 * Course: CS 320 – Software Testing and Automation
 * Date: May 2026
 *
 * Represents a single contact entry in the contact management application.
 * All fields are validated at construction time and within each setter.
 * The contactId field is immutable — it is assigned once and cannot be changed.
 */
public class Contact {

    // contactId is final: assigned once at construction, never changeable
    private final String contactId;

    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Constructs a fully validated Contact object.
     *
     * @param contactId unique identifier — max 10 characters, not null, not updatable
     * @param firstName contact's first name — max 10 characters, not null
     * @param lastName  contact's last name — max 10 characters, not null
     * @param phone     contact's phone number — exactly 10 numeric digits, not null
     * @param address   contact's address — max 30 characters, not null
     * @throws IllegalArgumentException if any field fails its constraint
     */
    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {

        // Validate contactId: not null, not longer than 10 characters
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException(
                "contactId must not be null and must be 10 characters or fewer.");
        }

        // Validate firstName: not null, not longer than 10 characters
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException(
                "firstName must not be null and must be 10 characters or fewer.");
        }

        // Validate lastName: not null, not longer than 10 characters
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException(
                "lastName must not be null and must be 10 characters or fewer.");
        }

        // Validate phone: not null, must be exactly 10 numeric digits (no letters or symbols)
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                "phone must not be null and must contain exactly 10 numeric digits.");
        }

        // Validate address: not null, not longer than 30 characters
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException(
                "address must not be null and must be 30 characters or fewer.");
        }

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.phone     = phone;
        this.address   = address;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** Returns the contact's unique ID. This value cannot be changed after construction. */
    public String getContactId() { return contactId; }

    /** Returns the contact's first name. */
    public String getFirstName()  { return firstName; }

    /** Returns the contact's last name. */
    public String getLastName()   { return lastName; }

    /** Returns the contact's phone number. */
    public String getPhone()      { return phone; }

    /** Returns the contact's address. */
    public String getAddress()    { return address; }

    // ── Setters ───────────────────────────────────────────────────────────────
    // Note: there is intentionally no setContactId() — the ID is not updatable.

    /**
     * Updates the contact's first name.
     * @param firstName new first name — max 10 characters, not null
     * @throws IllegalArgumentException if the value is null or too long
     */
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException(
                "firstName must not be null and must be 10 characters or fewer.");
        }
        this.firstName = firstName;
    }

    /**
     * Updates the contact's last name.
     * @param lastName new last name — max 10 characters, not null
     * @throws IllegalArgumentException if the value is null or too long
     */
    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException(
                "lastName must not be null and must be 10 characters or fewer.");
        }
        this.lastName = lastName;
    }

    /**
     * Updates the contact's phone number.
     * @param phone new phone — exactly 10 numeric digits, not null
     * @throws IllegalArgumentException if the value is null or not exactly 10 digits
     */
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                "phone must not be null and must contain exactly 10 numeric digits.");
        }
        this.phone = phone;
    }

    /**
     * Updates the contact's address.
     * @param address new address — max 30 characters, not null
     * @throws IllegalArgumentException if the value is null or too long
     */
    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException(
                "address must not be null and must be 30 characters or fewer.");
        }
        this.address = address;
    }
}
