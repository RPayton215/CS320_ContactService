package contact;

import java.util.HashMap;
import java.util.Map;

/**
 * ContactService.java
 *
 * Author: Akhi
 * Course: CS 320 – Software Testing and Automation
 * Date: May 2026
 *
 * Provides in-memory storage and management of Contact objects.
 * Supports adding contacts with a unique ID, deleting contacts by ID,
 * and updating individual contact fields by ID.
 *
 * No database or external storage is used — all data lives in a HashMap
 * that is scoped to the lifetime of this service instance.
 */
public class ContactService {

    /**
     * In-memory store mapping each contactId to its Contact object.
     * Using HashMap for O(1) average-case lookup, insert, and delete.
     */
    private final Map<String, Contact> contactStore = new HashMap<>();

    // ── Add ───────────────────────────────────────────────────────────────────

    /**
     * Adds a new Contact to the service.
     * The contact's ID must be unique — no two contacts may share an ID.
     *
     * @param contact the Contact object to store
     * @throws IllegalArgumentException if contact is null, or if its ID already exists
     */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Cannot add a null contact.");
        }
        // Enforce unique ID constraint
        if (contactStore.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                "A contact with ID '" + contact.getContactId() + "' already exists.");
        }
        contactStore.put(contact.getContactId(), contact);
    }

    // ── Delete ────────────────────────────────────────────────────────────────

    /**
     * Removes the contact identified by the given ID from the service.
     *
     * @param contactId the ID of the contact to remove
     * @throws IllegalArgumentException if contactId is null or no matching contact exists
     */
    public void deleteContact(String contactId) {
        requireExists(contactId);
        contactStore.remove(contactId);
    }

    // ── Update methods ────────────────────────────────────────────────────────

    /**
     * Updates the first name of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param firstName the new first name (max 10 characters, not null)
     * @throws IllegalArgumentException if the contact is not found, or if firstName is invalid
     */
    public void updateFirstName(String contactId, String firstName) {
        requireExists(contactId);
        contactStore.get(contactId).setFirstName(firstName);
    }

    /**
     * Updates the last name of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param lastName  the new last name (max 10 characters, not null)
     * @throws IllegalArgumentException if the contact is not found, or if lastName is invalid
     */
    public void updateLastName(String contactId, String lastName) {
        requireExists(contactId);
        contactStore.get(contactId).setLastName(lastName);
    }

    /**
     * Updates the phone number of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param phone     the new phone number (exactly 10 numeric digits, not null)
     * @throws IllegalArgumentException if the contact is not found, or if phone is invalid
     */
    public void updatePhone(String contactId, String phone) {
        requireExists(contactId);
        contactStore.get(contactId).setPhone(phone);
    }

    /**
     * Updates the address of the contact with the given ID.
     *
     * @param contactId the ID of the contact to update
     * @param address   the new address (max 30 characters, not null)
     * @throws IllegalArgumentException if the contact is not found, or if address is invalid
     */
    public void updateAddress(String contactId, String address) {
        requireExists(contactId);
        contactStore.get(contactId).setAddress(address);
    }

    // ── Lookup (used by tests to inspect stored state) ────────────────────────

    /**
     * Returns the Contact stored under the given ID, or null if none exists.
     * This method does not throw — it is intended for use in assertions.
     *
     * @param contactId the ID to look up
     * @return the matching Contact, or null if not found
     */
    public Contact getContact(String contactId) {
        return contactStore.get(contactId);
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    /**
     * Verifies that a contactId is non-null and present in the store.
     * Called before any operation that requires an existing contact.
     *
     * @param contactId the ID to verify
     * @throws IllegalArgumentException if contactId is null or not found
     */
    private void requireExists(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId must not be null.");
        }
        if (!contactStore.containsKey(contactId)) {
            throw new IllegalArgumentException(
                "No contact found with ID '" + contactId + "'.");
        }
    }
}
