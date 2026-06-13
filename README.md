# Study-Space Management System

A Java OOP-based system for managing educational study space bookings.

## Project Structure

```
StudySpaceManagementSystem/
├── Main.java
├── model/
│   ├── User.java          (abstract)
│   ├── Student.java       (extends User)
│   ├── Admin.java         (extends User)
│   ├── StudySpace.java    (abstract)
│   ├── Room.java          (extends StudySpace)
│   ├── Booking.java
│   └── TimeSlot.java
├── service/
│   ├── BookingService.java
│   ├── SpaceService.java
│   └── UserService.java
├── repository/
│   ├── BookingRepository.java
│   ├── SpaceRepository.java
│   └── UserRepository.java
└── exception/
    ├── BookingException.java
    └── SpaceNotFoundException.java
```

## OOP Concepts Used

| Concept           | Where Applied                                     |
|-------------------|---------------------------------------------------|
| Abstraction       | `User`, `StudySpace` are abstract classes         |
| Inheritance       | `Student`, `Admin` extend `User`                  |
| Polymorphism      | `getRole()`, `getSpaceType()` overridden          |
| Encapsulation     | All fields private with getters/setters           |
| Exception Handling| Custom `BookingException`, `SpaceNotFoundException`|

## How to Compile & Run

### Requirements
- Java 8 or higher
- Terminal / Command Prompt

### Steps

```bash
# 1. Navigate to the project folder
cd StudySpaceManagementSystem

# 2. Compile all Java files
javac -d out $(find . -name "*.java")

# On Windows use:
# javac -d out model\*.java exception\*.java repository\*.java service\*.java Main.java

# 3. Run the application
java -cp out Main
```

## Features

- Register Students and Admins
- Add/Remove Study Spaces (Rooms with types: GROUP, SILENT_ZONE, COMPUTER_LAB, INDIVIDUAL)
- Book a space for a time slot
- Conflict detection for overlapping bookings
- Cancel bookings (owner or admin only)
- Complete bookings
- View all bookings per user or globally
