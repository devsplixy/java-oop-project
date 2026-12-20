# Object-Oriented-Programming-Project
-Java course project solving two advanced problems on core language concepts.

| Contributers | ID | GitHub |
|------|------|------|
| Fares Shady | `20251096` | [@devsplixy](https://github.com/devsplixy/) |
| Ahmed El Kamel | `20251183` | [@BlazedScythe](https://github.com/AhmedElkamel7/) |
| Zhou Wenhao | `202521934` | [@Zhou20251934](https://github.com/Zhou20251934/) |
| Kareem Said Fathy | `20252052` | [@KareemMekdad25](https://github.com/KareemMekdad25/) |

## Project overview
This repository contains two OOP problems implemented in Java (Maven/NetBeans projects):

- **Problem 1 (Student Grade Management)**: add students, enter grades, calculate averages, display/search students.
- **Problem 2 (Vehicle Rental System)**: manage vehicles/customers and rent/return vehicles.

---

## Code explanation (what we used and why)

### Problem 1 (Student Grade Management)

**Main classes**
- `Student` (`Problem1/src/main/java/com/mycompany/problem1/Student.java`)
  - Stores student data: `studentID`, `name`, `subjects`, `grades[]`, `average`.
  - Uses **encapsulation** (private fields + methods to access/update data).
  - `setGrades()` reads grades and stores them in an array.
  - `avgScore()` calculates the average (loops over the grades array and ignores unset grades).
  - `getLetterGrade()` returns A/B/C/D/F using a `switch` statement.
  - `displayInfo()` prints the student details.

- `StudentManager` (`Problem1/src/main/java/com/mycompany/problem1/StudentManager.java`)
  - Manages a list of students using `ArrayList<Student>` (dynamic list).
  - `addStudent(...)` creates and stores a `Student` object (with a max limit check).
  - `enterGrades(id)` finds a student by ID and records grades.
  - `calculateAllAverages()` computes averages for all students.
  - `displayAllStudents()` / `searchStudent(id)` print student info.

- `Problem1` (`Problem1/src/main/java/com/mycompany/problem1/Problem1.java`)
  - Console menu (UI) using `Scanner`.
  - Uses a `while(true)` loop and `switch` to handle menu options.
  - Calls `StudentManager` methods (separates UI from the data/logic).

**OOP concepts used (Problem 1)**
- **Classes & Objects** (creating `Student` objects)
- **Encapsulation** (private fields, public methods)
- **Composition / "has-a" relationship** (`StudentManager` has a list of `Student`s)
- **Arrays** (`float[] grades`)
- **Collections (`ArrayList`)** for storing students

### Problem 2 (Vehicle Rental System)

**Main classes / interface**
- `Rentable` (interface)
  - Declares `rent(int days, Customer c)` and `returnVehicle()`.
  - Used to enforce a common rental behavior.

- `Vehicle` (abstract class)
  - Base class for all vehicles (common fields like `vehicleID`, `modelName`, `baseRentalPricePerDay`, `rented`, `rentedBy`, `totalPrice`).
  - Implements `Rentable`.
  - Contains shared logic for renting/returning.
  - Declares abstract method `calculatePrice(int days)` (polymorphism).

- `Car`, `Bike`, `Bus` (subclasses of `Vehicle`)
  - **Inheritance**: all extend `Vehicle`.
  - **Method overriding / polymorphism**: each class implements `calculatePrice(int days)` differently.
    - `Car`: base price * days + seats fee
    - `Bike`: discount after 7 days
    - `Bus`: base price * days + capacity fee

- `Customer`
  - Simple data class for customer info (ID, name, phone).

- `RentalManager`
  - Stores vehicles/customers in arrays (`Vehicle[]`, `Customer[]`) and tracks counts.
  - Adds/searches vehicles/customers.
  - Rents/returns vehicles by ID and validates common errors (not found, already rented, invalid days).

- `Problem2`
  - Console menu (UI) using `Scanner` + `switch`.
  - Calls `RentalManager` methods.

**OOP concepts used (Problem 2)**
- **Classes & Objects**
- **Encapsulation**
- **Inheritance** (`Car/Bike/Bus extends Vehicle`)
- **Abstraction** (`abstract class Vehicle`, abstract `calculatePrice`)
- **Interface** (`Rentable`)
- **Polymorphism** (different price calculation per vehicle type)
- **Arrays** (managing fixed-size lists of vehicles/customers)


**UML DIAGRAMS:**
[PROBLEM 1](https://devsplixy.github.io/docs/problem1_uml.html)
[PROBLEM 2](https://devsplixy.github.io/docs/problem2_uml.html)
