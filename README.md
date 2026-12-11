# Bayt Al Hekma Library Management System

A Java console application built using Object-Oriented Programming (OOP) principles to manage a small community library. It tracks library items (Books, Magazines, DVDs), registered members (Students, Teachers), borrowing limits, item availability, and late return fees.

## Features

* **Item Management:** Add and display Books, Magazines, and DVDs with unique catalogue IDs, specific metadata, and custom daily late fees.
* **Member Registration:** Register Students (max 3 items) and Teachers (max 5 items) with validation for grades, departments, and unique membership IDs.
* **Borrowing & Returning:** Enforces borrowing limits, prevents double-borrowing, validates ownership upon return, and calculates late fees in EGP.
* **In-Memory Storage & Validation:** Uses fixed-size arrays (capacity of 10 items and 10 members) with input validation to prevent crashes from invalid numbers, blank required text, duplicate IDs, or full arrays.

## Project Structure

* `LibraryItem.java` *(Abstract)*: Parent class storing `catalogueId`, `title`, and `borrowerId`, with availability, borrowing, returning, and late-fee calculation logic.
  * `Book.java`: Extends `LibraryItem` with `author` and a daily late fee of **EGP 0.50**.
  * `Magazine.java`: Extends `LibraryItem` with `issueNumber` and a daily late fee of **EGP 0.25**.
  * `DVD.java`: Extends `LibraryItem` with `durationMinutes` and a daily late fee of **EGP 1.00**.
* `Member.java`: Parent class storing `memberId`, `name`, and `borrowedCount`, with borrowing limit checks and count updates.
  * `Student.java`: Extends `Member` with `grade` (1–12) and a maximum limit of **3 items**.
  * `Teacher.java`: Extends `Member` with `department` and a maximum limit of **5 items**.
* `Library.java`: Manages the `LibraryItem[]` and `Member[]` arrays (capacity 10 each), enforces borrowing and returning rules, and handles lookups and displays.
* `Main.java`: Console entry point providing the interactive staff menu and input validation.
* `TESTS.md`: Test table documenting expected and actual results for required test cases.

## Requirements

* **Java:** JDK 17 or later.
* **Libraries / Storage:** Standard Java only; in-memory arrays (no database, GUI, or external libraries).

## How to Compile and Run

  1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>
