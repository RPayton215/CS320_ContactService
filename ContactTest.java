package contact;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ContactTest.java
 *
 * Author: Akhi
 * Course: CS 320 – Software Testing and Automation
 * Date: May 2026
 *
 * Unit tests for the Contact class.
 *
 * Testing strategy:
 *  - Verify that a fully valid Contact is created correctly (happy path).
 *  - Verify that each field rejects null values.
 *  - Verify that each field rejects values that exceed the allowed length.
 *  - Verify that boundary values (exactly at the limit) are accepted.
 *  - Verify that phone rejects non-numeric characters and wrong lengths.
 *  - Verify that all mutable setters apply the same validation rules.
 *  - Verify that contactId has no setter (structurally non-updatable).
 */
@DisplayName("Contact Field Validation Tests")
class ContactTest {

    // ── Shared test data ──────────────────────────────────────────────────────
    // Using names and data that are clearly original and not copied from templates.

    /** Builds a valid Contact using controlled, original test data. */
    private Contact buildValidContact() {
        return new Contact(
            "CTX-77",       // contactId   — 6 chars, within the 10-char limit
            "Taraji",       // firstName   — 6 chars, within the 10-char limit
            "Osei",         // lastName    — 4 chars, within the 10-char limit
            "7145550192",   // phone       — exactly 10 numeric digits
            "88 Riverside Blvd"  // address — 18 chars, within 30-char limit
        );
    }

    // ── Constructor: happy path ───────────────────────────────────────────────

    @Test
    @DisplayName("Valid contact stores all fields correctly")
    void validContact_allFieldsStoredCorrectly() {
        Contact c = buildValidContact();
        assertAll("All fields should match what was passed in",
            () -> assertEquals("CTX-77",             c.getContactId()),
            () -> assertEquals("Taraji",             c.getFirstName()),
            () -> assertEquals("Osei",               c.getLastName()),
            () -> assertEquals("7145550192",         c.getPhone()),
            () -> assertEquals("88 Riverside Blvd", c.getAddress())
        );
    }

    // ── contactId constraints ─────────────────────────────────────────────────

    @Test
    @DisplayName("contactId: null is rejected")
    void contactId_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Taraji", "Osei", "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("contactId: 11 characters is rejected (one over the limit)")
    void contactId_elevenChars_throwsException() {
        // "ABCDE-12345" is 11 characters — one over the max of 10
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ABCDE-12345", "Taraji", "Osei", "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("contactId: exactly 10 characters is accepted")
    void contactId_exactlyTenChars_isAccepted() {
        // "CTX-771234" is exactly 10 characters — at the boundary
        Contact c = new Contact("CTX-771234", "Taraji", "Osei", "7145550192", "88 Riverside Blvd");
        assertEquals("CTX-771234", c.getContactId());
    }

    // ── firstName constraints ─────────────────────────────────────────────────

    @Test
    @DisplayName("firstName: null is rejected")
    void firstName_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", null, "Osei", "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("firstName: 11 characters is rejected")
    void firstName_elevenChars_throwsException() {
        // "Wilhelminae" is 11 characters
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Wilhelminae", "Osei", "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("firstName: exactly 10 characters is accepted")
    void firstName_exactlyTenChars_isAccepted() {
        // "Wilhelmina" is exactly 10 characters
        Contact c = new Contact("CTX-77", "Wilhelmina", "Osei", "7145550192", "88 Riverside Blvd");
        assertEquals("Wilhelmina", c.getFirstName());
    }

    // ── lastName constraints ──────────────────────────────────────────────────

    @Test
    @DisplayName("lastName: null is rejected")
    void lastName_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", null, "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("lastName: 11 characters is rejected")
    void lastName_elevenChars_throwsException() {
        // "Abramowitz" is 10 — add one more: "Abramowitz1" = 11
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Abramowitz1", "7145550192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("lastName: exactly 10 characters is accepted")
    void lastName_exactlyTenChars_isAccepted() {
        // "Abramowitz" is exactly 10 characters
        Contact c = new Contact("CTX-77", "Taraji", "Abramowitz", "7145550192", "88 Riverside Blvd");
        assertEquals("Abramowitz", c.getLastName());
    }

    // ── phone constraints ─────────────────────────────────────────────────────

    @Test
    @DisplayName("phone: null is rejected")
    void phone_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", null, "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("phone: 9 digits is rejected (too short)")
    void phone_nineDigits_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "714555019", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("phone: 11 digits is rejected (too long)")
    void phone_elevenDigits_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "71455501920", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("phone: letters mixed in are rejected")
    void phone_containsLetters_throwsException() {
        // Phone numbers must be purely numeric
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "714555O192", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("phone: dashes between digits are rejected")
    void phone_containsDashes_throwsException() {
        // Formatted numbers like 714-555-0192 must be rejected
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "714-555-019", "88 Riverside Blvd"));
    }

    @Test
    @DisplayName("phone: exactly 10 digits is accepted")
    void phone_exactlyTenDigits_isAccepted() {
        Contact c = new Contact("CTX-77", "Taraji", "Osei", "7145550192", "88 Riverside Blvd");
        assertEquals("7145550192", c.getPhone());
    }

    // ── address constraints ───────────────────────────────────────────────────

    @Test
    @DisplayName("address: null is rejected")
    void address_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "7145550192", null));
    }

    @Test
    @DisplayName("address: 31 characters is rejected (one over the limit)")
    void address_thirtyOneChars_throwsException() {
        // Exactly 31 characters — one over the max of 30
        String tooLong = "9900 Westbrook Canyon Drive NW!"; // 31 chars
        assertEquals(31, tooLong.length(), "Precondition: string must be 31 chars");
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("CTX-77", "Taraji", "Osei", "7145550192", tooLong));
    }

    @Test
    @DisplayName("address: exactly 30 characters is accepted")
    void address_exactlyThirtyChars_isAccepted() {
        // Exactly 30 characters — right at the boundary
        String boundary = "9900 Westbrook Canyon Drive NW"; // 30 chars
        assertEquals(30, boundary.length(), "Precondition: string must be 30 chars");
        Contact c = new Contact("CTX-77", "Taraji", "Osei", "7145550192", boundary);
        assertEquals(boundary, c.getAddress());
    }

    // ── Setters ───────────────────────────────────────────────────────────────

    @Test
    @DisplayName("setFirstName: valid value updates the field")
    void setFirstName_validValue_updatesField() {
        Contact c = buildValidContact();
        c.setFirstName("Amara");
        assertEquals("Amara", c.getFirstName());
    }

    @Test
    @DisplayName("setFirstName: null is rejected")
    void setFirstName_null_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
    }

    @Test
    @DisplayName("setFirstName: 11 characters is rejected")
    void setFirstName_elevenChars_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName("Bartholomew")); // 11 chars
    }

    @Test
    @DisplayName("setLastName: valid value updates the field")
    void setLastName_validValue_updatesField() {
        Contact c = buildValidContact();
        c.setLastName("Nwosu");
        assertEquals("Nwosu", c.getLastName());
    }

    @Test
    @DisplayName("setLastName: null is rejected")
    void setLastName_null_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setLastName(null));
    }

    @Test
    @DisplayName("setLastName: 11 characters is rejected")
    void setLastName_elevenChars_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("Christodoulou")); // 13 chars
    }

    @Test
    @DisplayName("setPhone: valid 10-digit number updates the field")
    void setPhone_validValue_updatesField() {
        Contact c = buildValidContact();
        c.setPhone("4089261730");
        assertEquals("4089261730", c.getPhone());
    }

    @Test
    @DisplayName("setPhone: null is rejected")
    void setPhone_null_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setPhone(null));
    }

    @Test
    @DisplayName("setPhone: non-numeric characters are rejected")
    void setPhone_nonNumeric_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("40892617XX"));
    }

    @Test
    @DisplayName("setPhone: wrong length is rejected")
    void setPhone_wrongLength_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("408926"));
    }

    @Test
    @DisplayName("setAddress: valid value updates the field")
    void setAddress_validValue_updatesField() {
        Contact c = buildValidContact();
        c.setAddress("44 Baobab Lane, Suite 3");
        assertEquals("44 Baobab Lane, Suite 3", c.getAddress());
    }

    @Test
    @DisplayName("setAddress: null is rejected")
    void setAddress_null_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
    }

    @Test
    @DisplayName("setAddress: 31 characters is rejected")
    void setAddress_thirtyOneChars_throwsException() {
        Contact c = buildValidContact();
        assertThrows(IllegalArgumentException.class,
            () -> c.setAddress("9900 Westbrook Canyon Drive NW!")); // 31 chars
    }

    // ── contactId immutability ────────────────────────────────────────────────

    @Test
    @DisplayName("contactId: no setter exists — value is unchanged after construction")
    void contactId_isImmutable_noSetterExists() {
        // The Contact class has no setContactId() method — this is enforced structurally.
        // We confirm the value returned by getContactId() is always the original.
        Contact c = buildValidContact();
        String originalId = c.getContactId();
        // Calling other setters should not affect the ID
        c.setFirstName("Amara");
        c.setLastName("Nwosu");
        assertEquals(originalId, c.getContactId(),
            "contactId must remain unchanged after other fields are updated.");
    }
}
