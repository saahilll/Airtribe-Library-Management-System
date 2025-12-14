# Airtribe Library Management System

A robust and object-oriented Library Management System designed to handle multiple branches, book reservations, and dynamic search strategies. This system demonstrates key software design patterns to ensure scalability and maintainability.

## 📚 Features

*   **Book Management**:
    *   **Detailed Inventory**: Track books by ISBN, title, author, and year.
    *   **Physical Copies**: Manage individual book items with unique barcodes and statuses (Available, Loaned, Reserved).
    *   **Branches**: Support for multiple library branches with distinct inventories.
*   **Patron Services**:
    *   **Checkout & Return**: Seamless process for borrowing and returning books.
    *   **Reservations**: Place holds on unavailable books.
    *   **Notifications**: Auto-notify patrons when their reserved book becomes available (Observer Pattern).
*   **Search**:
    *   **Flexible Search**: currently implements Title-based search, extensible to Author/Subject via Strategy Pattern.
*   **Account Management**:
    *   **Factory Creation**: Standardized account creation for Patrons (extensible to Librarians).

## 🏗️ Architecture & Design Patterns

The project follows a modular architecture using several GOF Design Patterns:

### Design Patterns Used

1.  **Singleton Pattern** (`LibrarySystem`)
    *   Ensures a single central controller for managing branches, patrons, and transactions.
2.  **Strategy Pattern** (`SearchStrategy`)
    *   Allows the search algorithm to be swapped dynamically (e.g., from `TitleSearchStrategy` to `AuthorSearchStrategy`) without changing the core system logic.
3.  **Observer Pattern** (`NotificationObserver`)
    *   `Patron` implements this to receive updates. When a book is returned, the system notifies the next user in the reservation queue automatically.
4.  **Factory Pattern** (`AccountFactory`)
    *   Centralizes the logic for creating different types of accounts, decoupling instantiation logic from the client.

### Class Diagram

![Class Diagram](ClassDiagram.svg)


## 📂 Project Structure

```
src/main/java/com/library/
├── constants/       # Enums (BookStatus, AccountStatus)
├── factory/         # Factory classes (AccountFactory)
├── model/           # Data models (Book, Patron, Branch, etc.)
├── service/         # Interfaces (SearchStrategy, NotificationObserver)
│   └── impl/        # Implementation logic (TitleSearchStrategy)
└── system/          # Core Controller (LibrarySystem)
```

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 8 or higher
*   A Java IDE (IntelliJ IDEA, Eclipse) or CLI terminal

### Running the Application
1.  **Clone the repository**:
    ```bash
    git clone https://github.com/saahilll/Airtribe-Library-Management-System.git
    ```
2.  **Navigate to the source directory**:
    ```bash
    cd "Airtribe Library Management System"
    ```
3.  **Compile the code**:
    ```bash
    javac -d out src/main/java/com/library/Main.java
    ```
4.  **Run the Main class** (Ensure you have a `Main` class entry point):
    ```bash
    java -cp out com.library.Main
    ```
