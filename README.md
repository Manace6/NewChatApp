# QuickChat Application — Part 3: Advanced Message Management Engine

QuickChat is a robust, modular Java console application built using the NetBeans IDE. The system handles secure user authentication, real-time message validation, file-based JSON serialization, and complex data reporting utilizing parallel arrays. 

This project serves as a comprehensive implementation of software development and data structure fundamentals for information systems coursework.

---

## 🚀 Features Breakdown

### 🔒 1. Authentication & Security Layer (`Login.java`)
* **Username Constraints:** Restricts input strings to a maximum of 5 characters and enforces the mandatory placement of an underscore (`_`).
* **Password Complexity Validation:** Runs checking algorithms to ensure passwords have a minimum length of 8 characters, at least one uppercase letter, one digit, and one special character.
* **Localization Verification:** Enforces strict compliance with South African cell phone formats using regular expressions (`^\\+27\\d{9}$`).

### 💬 2. Message Capture & Formatting Engine (`Message.java`)
* **Allocation Thresholds:** Employs loop boundaries to dynamically restrict user actions based on their self-defined limit.
* **Length Guarding:** Tracks string character sizes dynamically, alerting users with the exact character overflow count if an entry exceeds the 250-character limit.
* **Custom Hash Extraction:** Generates unique tracking keys using a structured format combining the first two characters of the message ID, the loop index sequence, and stripped uppercase alphanumeric characters from the first and last words of the text payload.
* **JSON File Storage:** Formats active properties into structural JSON objects and appends them to an external `stored_messages.json` file using Java's `FileWriter`.

### 📊 3. Data Engine & Sub-Menu Reports (`Main.java`)
* **Parallel Array Architecture:** Coordinates data across five tracking arrays (`recipientsArray`, `messagesArray`, `statusFlagsArray`, `messageIDsArray`, `messageHashesArray`) synchronized via shared index locations.
* **Pre-Loaded Assignment Datasets:** Automatically initializes your lecturer's required matrix data on runtime startup to verify execution reliability before user input.
* **Comprehensive Query Matrix:**
  * Displays sender identification (Message ID) mapped to specific target recipients.
  * Dynamically scans the entire string array to identify and return the single longest stored text message payload.
  * Performs exact-match searches by unique `Message ID`.
  * Filters and groups multiple text records matching a target `Recipient Phone Number`.
  * Safely handles index record deletions using unique `Hash Key` lookups to nullify selected array spaces.

---

## 🛠️ Code Architecture and Method Documentation

### Class Structure Overview
The application separates its core business logic from the user interface, splitting execution patterns into specialized
