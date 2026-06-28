package contact;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ContactServiceTest.java
 *
 * Author: Akhi
 * Course: CS 320 – Software Testing and Automation
 * Date: May 2026
 *
 * Unit tests for the ContactService class.
 *
 * Testing strategy:
 *  - Verify that contacts can be added and retrieved by ID.
 *  - Verify that duplicate IDs are rejected.
 *  - Verify that contacts can be deleted and no longer appear in the store.
 *  - Verify that deleting one contact does not affect others.
 *  - Verify that each update method changes only the targeted field.
 *  - Verify that all operations reject null IDs and non-existent IDs.
 *  - Verify that update methods enforce the same validation as Contact setters.
 *
 * A fresh ContactService instance is created before each test (@BeforeEach)
 * to ensure tests are fully independent with no shared state.
 */
@DisplayName("ContactService CRUD Operation Tests")
class ContactServiceTest {

    private ContactService service;

    /**
     * Initializes a clean ContactService before each test.
     * This ensures no leftover state from one test affects another.
     */
    @BeforeEach
    void initFreshService() {
        service = new ContactService();
    }

    // ── Shared helper ─────────────────────────────────────────────────────────

    /**
     * Builds a valid Contact using a given ID and original test data.
     * Using "Kwame Asante" as the test persona — deliberately different
     * from any commonly copied online examples.
     */
    private Contact buildContact(String id) {
        return new Contact(
            id,
            "Kwame",          // firstName
            "Asante",         // lastName
            "5103867492",     // phone — 10 digits, area code 510
            "27 Acacia Court" // address — 16 chars
        );
    }

    // ── addContact ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("addContact: contact is retrievable after being added")
    void addContact_contactIsStoredAndRetrievable() {
        service.addContact(buildContact("KA-001"));
        assertNotNull(service.getContact("KA-001"),
            "getContact should return the stored contact, not null.");
    }

    @Test
    @DisplayName("addContact: all fields of the retrieved contact match what was stored")
    void addContact_retrievedFieldsMatchOriginal() {
        service.addContact(buildContact("KA-001"));
        Contact stored = service.getContact("KA-001");

        assertAll("Every field must match the original contact",
            () -> assertEquals("KA-001",           stored.getContactId()),
            () -> assertEquals("Kwame",            stored.getFirstName()),
            () -> assertEquals("Asante",           stored.getLastName()),
            () -> assertEquals("5103867492",       stored.getPhone()),
            () -> assertEquals("27 Acacia Court",  stored.getAddress())
        );
    }

    @Test
    @DisplayName("addContact: multiple contacts with different IDs coexist in the store")
    void addContact_multipleUniqueContacts_allAccessible() {
        service.addContact(buildContact("KA-001"));
        service.addContact(buildContact("KA-002"));
        service.addContact(buildContact("KA-003"));

        assertAll("All three contacts must be independently accessible",
            () -> assertNotNull(service.getContact("KA-001")),
            () -> assertNotNull(service.getContact("KA-002")),
            () -> assertNotNull(service.getContact("KA-003"))
        );
    }

    @Test
    @DisplayName("addContact: null contact is rejected")
    void addContact_null_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null),
            "Adding a null contact should throw an exception.");
    }

    @Test
    @DisplayName("addContact: duplicate contact ID is rejected")
    void addContact_duplicateId_throwsException() {
        service.addContact(buildContact("KA-001"));
        // Attempting to add a second contact with the same ID must fail
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(buildContact("KA-001")),
            "The service must not allow two contacts with the same ID.");
    }

    // ── deleteContact ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("deleteContact: contact is gone after deletion")
    void deleteContact_contactIsRemovedFromStore() {
        service.addContact(buildContact("KA-001"));
        service.deleteContact("KA-001");
        assertNull(service.getContact("KA-001"),
            "getContact should return null after the contact is deleted.");
    }

    @Test
    @DisplayName("deleteContact: only the targeted contact is removed, others remain")
    void deleteContact_onlyTargetIsRemoved() {
        service.addContact(buildContact("KA-001"));
        service.addContact(buildContact("KA-002"));

        service.deleteContact("KA-001");

        assertNull(service.getContact("KA-001"),   "KA-001 should be deleted.");
        assertNotNull(service.getContact("KA-002"), "KA-002 should remain unaffected.");
    }

    @Test
    @DisplayName("deleteContact: non-existent ID throws exception")
    void deleteContact_nonExistentId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("NO-MATCH"),
            "Deleting a contact that does not exist should throw an exception.");
    }

    @Test
    @DisplayName("deleteContact: null ID throws exception")
    void deleteContact_nullId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact(null));
    }

    // ── updateFirstName ───────────────────────────────────────────────────────

    @Test
    @DisplayName("updateFirstName: first name is changed correctly")
    void updateFirstName_validValue_fieldIsUpdated() {
        service.addContact(buildContact("KA-001"));
        service.updateFirstName("KA-001", "Amara");
        assertEquals("Amara", service.getContact("KA-001").getFirstName());
    }

    @Test
    @DisplayName("updateFirstName: other fields are not affected by the update")
    void updateFirstName_otherFieldsUnchanged() {
        service.addContact(buildContact("KA-001"));
        service.updateFirstName("KA-001", "Amara");
        Contact c = service.getContact("KA-001");

        // Only firstName should change; everything else stays the same
        assertAll(
            () -> assertEquals("Asante",           c.getLastName()),
            () -> assertEquals("5103867492",       c.getPhone()),
            () -> assertEquals("27 Acacia Court",  c.getAddress())
        );
    }

    @Test
    @DisplayName("updateFirstName: non-existent ID throws exception")
    void updateFirstName_nonExistentId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("GHOST", "Amara"));
    }

    @Test
    @DisplayName("updateFirstName: null value is rejected")
    void updateFirstName_null_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("KA-001", null));
    }

    @Test
    @DisplayName("updateFirstName: value longer than 10 characters is rejected")
    void updateFirstName_tooLong_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("KA-001", "Bartholomew")); // 11 chars
    }

    // ── updateLastName ────────────────────────────────────────────────────────

    @Test
    @DisplayName("updateLastName: last name is changed correctly")
    void updateLastName_validValue_fieldIsUpdated() {
        service.addContact(buildContact("KA-001"));
        service.updateLastName("KA-001", "Diallo");
        assertEquals("Diallo", service.getContact("KA-001").getLastName());
    }

    @Test
    @DisplayName("updateLastName: non-existent ID throws exception")
    void updateLastName_nonExistentId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName("GHOST", "Diallo"));
    }

    @Test
    @DisplayName("updateLastName: null value is rejected")
    void updateLastName_null_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName("KA-001", null));
    }

    @Test
    @DisplayName("updateLastName: value longer than 10 characters is rejected")
    void updateLastName_tooLong_throwsException() {
        service.addContact(buildContact("KA-001"));
        // "Christodoulou" is 13 characters — well over the 10-char limit
        assertThrows(IllegalArgumentException.class,
            () -> service.updateLastName("KA-001", "Christodoulou"));
    }

    // ── updatePhone ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("updatePhone: phone number is changed correctly")
    void updatePhone_validValue_fieldIsUpdated() {
        service.addContact(buildContact("KA-001"));
        service.updatePhone("KA-001", "6509871234");
        assertEquals("6509871234", service.getContact("KA-001").getPhone());
    }

    @Test
    @DisplayName("updatePhone: non-existent ID throws exception")
    void updatePhone_nonExistentId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("GHOST", "6509871234"));
    }

    @Test
    @DisplayName("updatePhone: null value is rejected")
    void updatePhone_null_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("KA-001", null));
    }

    @Test
    @DisplayName("updatePhone: non-numeric value is rejected")
    void updatePhone_nonNumeric_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("KA-001", "65O9871234")); // 'O' not '0'
    }

    @Test
    @DisplayName("updatePhone: fewer than 10 digits is rejected")
    void updatePhone_tooFewDigits_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("KA-001", "650987"));
    }

    @Test
    @DisplayName("updatePhone: more than 10 digits is rejected")
    void updatePhone_tooManyDigits_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updatePhone("KA-001", "65098712345")); // 11 digits
    }

    // ── updateAddress ─────────────────────────────────────────────────────────

    @Test
    @DisplayName("updateAddress: address is changed correctly")
    void updateAddress_validValue_fieldIsUpdated() {
        service.addContact(buildContact("KA-001"));
        service.updateAddress("KA-001", "501 Baobab Lane");
        assertEquals("501 Baobab Lane", service.getContact("KA-001").getAddress());
    }

    @Test
    @DisplayName("updateAddress: non-existent ID throws exception")
    void updateAddress_nonExistentId_throwsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("GHOST", "501 Baobab Lane"));
    }

    @Test
    @DisplayName("updateAddress: null value is rejected")
    void updateAddress_null_throwsException() {
        service.addContact(buildContact("KA-001"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("KA-001", null));
    }

    @Test
    @DisplayName("updateAddress: value longer than 30 characters is rejected")
    void updateAddress_thirtyOneChars_throwsException() {
        service.addContact(buildContact("KA-001"));
        // 31 characters — one over the limit
        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("KA-001", "9900 Westbrook Canyon Drive NW!"));
    }

    // ── getContact ────────────────────────────────────────────────────────────

    @Test
    @DisplayName("getContact: returns null for an ID that was never added")
    void getContact_neverAdded_returnsNull() {
        assertNull(service.getContact("KA-999"),
            "A contact that was never added should return null, not throw.");
    }
}
