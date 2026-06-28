# Contact Service

A simple in-memory contact management library built for CS 320: Software Test Automation. It provides a validated `Contact` model and a `ContactService` for adding, deleting, and updating contacts, backed by a full JUnit 5 test suite.

## Features

- **Field validation at construction and on every update** — invalid data is rejected immediately with an `IllegalArgumentException`, never stored silently.
- **Immutable contact IDs** — `contactId` is set once in the constructor and has no setter, so it can never change after creation.
- **In-memory storage** — `ContactService` keeps contacts in a `HashMap` for O(1) average-case add, lookup, and delete. No database or external dependency required.
- **Unique ID enforcement** — the service rejects any attempt to add a contact whose ID already exists.

## Project Structure

```
contact/
├── Contact.java            # Validated contact entity
├── ContactService.java     # In-memory CRUD operations over Contact objects
├── ContactTest.java        # Unit tests for Contact field validation
└── ContactServiceTest.java # Unit tests for ContactService operations
```

## Contact Field Rules

| Field       | Rule                                  | Mutable? |
|-------------|----------------------------------------|----------|
| `contactId` | Not null, max 10 characters            | No       |
| `firstName` | Not null, max 10 characters            | Yes      |
| `lastName`  | Not null, max 10 characters            | Yes      |
| `phone`     | Not null, exactly 10 numeric digits    | Yes      |
| `address`   | Not null, max 30 characters            | Yes      |

Any value that fails its rule throws `IllegalArgumentException`, whether it's passed to the constructor or to a setter.

## ContactService Operations

| Method | Description |
|---|---|
| `addContact(Contact)` | Adds a contact. Throws if the contact is `null` or its ID is already taken. |
| `deleteContact(String contactId)` | Removes a contact by ID. Throws if the ID is `null` or not found. |
| `updateFirstName(String contactId, String firstName)` | Updates first name, enforcing `Contact`'s validation rules. |
| `updateLastName(String contactId, String lastName)` | Updates last name, enforcing `Contact`'s validation rules. |
| `updatePhone(String contactId, String phone)` | Updates phone, enforcing `Contact`'s validation rules. |
| `updateAddress(String contactId, String address)` | Updates address, enforcing `Contact`'s validation rules. |
| `getContact(String contactId)` | Returns the matching `Contact`, or `null` if none exists (used for assertions; doesn't throw). |

## Getting Started

### Prerequisites
- Java 11+
- JUnit 5 (Jupiter) on the classpath for running tests

### Build and Test

Using Maven:
```bash
mvn test
```

Using javac/java directly (adjust classpath to your JUnit jars):
```bash
javac -d out -cp .:junit-jupiter-api.jar src/contact/*.java
java -cp out:junit-platform-console-standalone.jar org.junit.platform.console.ConsoleLauncher --scan-classpath
```

### Example Usage

```java
ContactService service = new ContactService();

Contact contact = new Contact(
    "KA-001",
    "Kwame",
    "Asante",
    "5103867492",
    "27 Acacia Court"
);

service.addContact(contact);
service.updatePhone("KA-001", "6509871234");

Contact updated = service.getContact("KA-001");
System.out.println(updated.getPhone()); // 6509871234

service.deleteContact("KA-001");
```

## Testing Approach

The suite uses black-box testing: each class is verified against its expected inputs and outputs without reference to its internal implementation, so the tests stay tied to behavior and keep working through refactors. Two techniques anchor the coverage:

- **Equivalence partitioning** — each field is tested with one representative valid case and one representative invalid case (null, wrong type, etc.), since every value in a partition should fail or pass the same way.
- **Boundary value analysis** — every length constraint is tested both exactly at the limit and one character past it (e.g. 10 vs. 11 characters), since off-by-one errors tend to surface at edges, not in the middle.

`ContactTest` also confirms structurally that `contactId` has no setter, and that updating other fields never changes a contact's ID. `ContactServiceTest` covers the full lifecycle of a record across the service layer: adding, duplicate-ID rejection, deleting, and updating each field independently, plus confirming that an update to one contact never leaks into another.

No coverage tool (e.g. JaCoCo) was run against this suite, so no coverage percentage is claimed. Instead, every test is written to fail for one specific, named reason — a test that only passes because the implementation actively rejects bad input is stronger evidence than one that simply never encountered a failure case.

## Author

Raheem Payton— CS 320: Software Testing and Automation
