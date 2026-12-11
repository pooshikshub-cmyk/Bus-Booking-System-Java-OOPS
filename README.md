# Bus-Booking-System-Java-OOPS
A console-based bus booking and fleet verification system built in Core Java using OOP principles and ArrayList.


# Bus Booking System (Java OOP)

A console-based bus reservation system built with Core Java. I designed this project to practice real-world Object-Oriented Programming concepts by modeling a three-role workflow: Bus Owners register buses, Employees verify them after physical inspection, and Customers book or cancel seats.

## How It Works

The application runs through an interactive console menu divided into three user roles:

1. **Bus Owner**
   - Adds new buses to the system with details like bus name, seating capacity, AC/Non-AC status, and travel route.
   - Every newly registered bus starts as **unverified** (`isVerified = false`) and cannot be booked by customers yet.

2. **Employee**
   - Logs in using password authentication.
   - Views the list of unverified buses waiting for approval and marks them as verified (`isVerified = true`) once inspected.

3. **Customer**
   - **Book Ticket:** Views only verified buses, checks seat availability, books seats, and receives an auto-generated Ticket ID (starting from 101).
   - **Cancel Ticket:** Cancels an existing booking using the Ticket ID and automatically adds the cancelled seats back to that bus.
   - **View Ticket:** Looks up booked ticket details anytime by entering the passenger name.

## Project Structure

- `Bus.java` — Stores bus details, verification status, seat availability, and display logic.
- `Ticket.java` — Stores booking details and generates unique Ticket IDs using a static counter.
- `Employee_Password_Auth.java` — Handles employee password verification.
- `Booking_App.java` — Main application file containing the menu loops, user validation, and `ArrayList` data handling.

## Running the Project

Make sure you have Java (JDK 8 or above) installed.

```bash
git clone https://github.com
cd Bus-Booking-System-Java-OOPS
javac *.java
java Booking_App
```

## Next Steps

- Connect this system to a **MySQL** database using **JDBC** so bus and ticket records persist after closing the program.
- Add input exception handling (`try-catch`) for invalid menu inputs.
