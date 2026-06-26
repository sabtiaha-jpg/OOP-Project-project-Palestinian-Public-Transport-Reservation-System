# OOP-Project-project-Palestinian-Public-Transport-Reservation-System
# Palestinian Public Transport Reservation System

A Java console application that simulates a taxi reservation system for routes between Palestinian cities. Users can book and cancel seats, search for passengers, and view trip details across three routes heading to Ramallah. The system saves and loads reservation data automatically, validates all user input, and handles errors gracefully.

## OOP Concepts Used

- **Inheritance** – `Passenger` and `Driver` extend the abstract `Person` class
- **Abstract Classes** – `Person` defines shared structure with an abstract `getRole()` method
- **Interfaces** – `Payable` interface handles fare calculation per route
- **Aggregation** – `Taxi` class contains a `Driver` and an array of `Passenger` objects
- **Polymorphism** – A `Person[]` array stores and displays both passengers and drivers
- **Custom Exception** – `InvalidReservationException` handles invalid inputs and booking errors
- **File I/O** – Reservations are saved to and loaded from `reservations.txt`
- **String Validation** – Regex validates names, Palestinian IDs, and driver license format
