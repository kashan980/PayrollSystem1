Employee Payroll Management System
1. Introduction

This is a simple menu-driven Java console application that manages employees and calculates their salaries.
The program allows the user to add employees (Permanent or Contract), calculate tax, net salary, generate payslips, search employees, and view salary statistics.

This project was created as part of the Advanced Computer Programming (ACP) course to practice Object-Oriented Programming (OOP) concepts in Java using NetBeans IDE.

2. Object-Oriented Concepts Used

✅ Encapsulation – Private data members + Getters/Setters
✅ Inheritance – PermanentEmployee and ContractEmployee inherit Employee
✅ Abstraction – Abstract class Employee and abstract method calculateTax()
✅ Polymorphism – Method overriding & dynamic dispatch
✅ Interface – Payable interface implemented by both subclasses

3. Class Structure
Payable (interface)
   ↑
Employee (abstract class)
   ↑                 ↑
PermanentEmployee   ContractEmployee

4. Features / Functionalities (Menu Options)

1️⃣ Add Employee

Add Permanent or Contract Employee

Validate unique ID, positive salary, bonus/duration

Maximum 5 employees allowed

2️⃣ View All Employees

Display in tabular format (ID, Name, Type, Salary, Tax, Net Salary)

3️⃣ Search Employee by ID

Displays full details of that employee

4️⃣ Highest Net Salary

Finds and displays the employee with highest net salary

5️⃣ Average Salary

Calculates average net salary of all employees

6️⃣ Generate Payslip

Calls generatePayslip() to show full breakdown

7️⃣ Exit

Displays total employees and overall average salary

Program ends

5. How to Run

Open project in NetBeans

Run the program (Shift + F6 or Run File)

Enter menu option (1–7)

Follow input instructions shown on screen

6. Constraints / Validations

✅ Maximum 5 employees
✅ Employee ID must be unique
✅ Salary and bonus must be positive
✅ Contract duration must be positive
✅ Handles invalid input gracefully

7. Sample Output (Screenshots)
7.1 Adding & Searching Employee

7.2 Program Output (Menu / Other operations)

7.3 Generate Payslip

8. Learning Outcomes

By completing this project, I practiced:

Creating classes and objects

Using constructors

Implementing interfaces

Abstract classes and methods

Inheritance and polymorphism

Encapsulation with getters/setters

Menu-driven programs using arrays

Salary calculation logic in Java

9. Technologies Used

Java (Core)

NetBeans IDE

Git & GitHub (Version Control)

10. Author

Name: Kashan Shahid 53686
Course: BSCS - Advanced Computer Programming (ACP)
University: Riphah International University