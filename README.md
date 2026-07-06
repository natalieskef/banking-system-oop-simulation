# Banking System - OOP & Exception Handling Simulation

A Java-based banking application designed to simulate financial transactions across different account types. This project focuses heavily on Object-Oriented Programming (OOP) architectures and robust error management.

## Key Features & OOP Concepts Covered

### 1. Class Hierarchy & Inheritance
* **`BankaHesabi` (Base Class):** Represents a standard retail banking account managing foundational states such as account numbers, balance verification, and daily transaction thresholds.
* **`KurumsalHesap` (Subclass):** Extends `BankaHesabi` to introduce commercial operations, overriding the core transfer logic to account for transaction fees (`islemUcreti`).

### 2. Custom Exception Handling
* **`TransferException`:** A custom user-defined checked exception extending `Exception` to gracefully catch and isolate business-logic failures (e.g., overdrafts, exceeding daily limits, or invalid negative inputs) without breaking execution.
* **`try-catch-finally` Blocks:** Extensively demonstrated within `Main.java` to manage runtime flows and ensure standard termination protocols (`finally`).

## Tech Stack
* **Language:** Java 8+
* **Core Pillars:** Polymorphism (Method Overriding), Inheritance (`super` callbacks), Encapsulation, and Custom Exception Handling.
