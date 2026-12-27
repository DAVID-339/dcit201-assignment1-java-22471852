# DCIT 201 – Assignment 1: Java

## Student Information

- **Name:** David Addo
- **Student ID:** 22471852
- **Course:** DCIT 201
- **Programming Language:** Java

## GitHub Repository

https://github.com/DAVID-339/dcit201-assignment1-java-22471852

## Assignment Overview

This assignment covers four major Object-Oriented Programming (OOP) concepts:

1. Encapsulation – Mobile Money Wallet
2. Inheritance – Transport Fare System
3. Polymorphism – Staff Payroll System
4. Abstraction – Student Notification Service


## Question 1: Encapsulation – Mobile Money Wallet

### Files
- `MoMoWallet.java`
- `WalletTest.java`

### How to Compile and Run

Open the terminal in VS Code and enter:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Program Output

```text
===== MOBILE MONEY WALLET TESTS =====

Test 1: Valid deposit
Result: true

Test 2: Invalid deposit
Result: false

Test 3: Withdrawal with wrong PIN
Result: false

Test 4: Successful withdrawal
Result: true

Test 5: Successful transfer
Result: true

Test 6: Withdrawal larger than balance
Result: false

Test 7: Withdrawal exceeding daily limit
Result: false

Test 8: Successful PIN change
Result: true

Test 9: Invalid phone number
Exception caught: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
David Addo (024****567): GHS 4500.00
John Mensah (055****321): GHS 1000.00

===== TRANSACTION COUNTS =====
David's transactions: 3
John's transactions: 1
```

### In Your README

**1. Why does the class have no `setBalance()` method?**

The class has no `setBalance()` method because the balance should only be changed through controlled operations such as deposits, withdrawals and transfers. This prevents users from directly changing the wallet balance and bypassing the rules of the system.

**2. Why does the class have no `getPin()` method?**

The class has no `getPin()` method because the PIN is private and confidential. Exposing it through a getter could allow unauthorized people to access sensitive information and compromise wallet security.

**3. What could go wrong if balance were public?**

If the balance were public, anyone could change it directly without making a valid deposit or withdrawal. This could lead to incorrect balances, unauthorized changes and inaccurate transaction records.

### Problems Encountered and Solutions

During development, VS Code displayed Java language-server errors, including errors indicating that classes and methods could not be resolved. Although the programs could compile and run, these errors appeared in the Problems panel.

I resolved the issue by using the VS Code command `Java: Clean Java Language Server Workspace` and restarting the Java language server. After that, the Problems panel cleared.




## Question 2: Inheritance – Transport Fare System

### Files
- `Vehicle.java`
- `Trotro.java`
- `Taxi.java`
- `IntercityBus.java`
- `VipBus.java`
- `VehicleTest.java`

### How to Compile and Run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | Air Conditioned: Yes
Fare for 20 km: GHS 78.00

Reg: AS-1234-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 110.00

Reg: GT-9876-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 225.00
```

### In Your README

**1. Draw the class hierarchy.**
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**2. What happens when you try to override getRegistrationNumber() in Taxi?**

**Compiler Error**

When I attempted to override `getRegistrationNumber()` in the Taxi class, the compiler displayed:

```text
Taxi.java:34: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
```
The error occurs because getRegistrationNumber() is declared as final in the Vehicle class. Java does not allow a final method to be overridden by a subclass. Therefore, Taxi inherits the original method and cannot provide its own implementation.

### Problems Encountered and Solutions

During development, VS Code displayed Java language-server errors, including errors indicating that classes and methods could not be resolved. I used the `Java: Clean Java Language Server Workspace` command and restarted the Java language server to resolve the problem.


## Question 3: Polymorphism – Staff Payroll System

### Files
- `Employee.java`
- `HourlyEmployee.java`
- `CommissionEmployee.java`
- `Intern.java`
- `Payroll.java`
- `PayrollTest.java`

### How to Compile and Run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Program Output
```text
STAFF PAYROLL
----------------------------
Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 4000.00
Staff ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3500.00
Staff ID: ST003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 4500.00
Staff ID: ST004 | Name: Yaw Osei | Role: Intern | Pay: GHS 1200.00

TOTAL PAYROLL: GHS 13200.00

BONUS CALCULATIONS
----------------------------
Default 10% bonus: GHS 450.00
Custom 15% bonus: GHS 675.00

EMPLOYEE DESCRIPTIONS
----------------------------
Ama Mensah receives a fixed amount.
Kojo Asare worked 170.0 hours.
Akosua Boateng made sales of GHS 50000.00.
Yaw Osei receives a fixed amount.
```

### In Your README

**1. Which parts of your code demonstrate compile-time polymorphism?**

The overloaded `calculateBonus()` methods in the Payroll class demonstrate compile-time polymorphism. One method accepts an Employee object, while the other accepts an Employee object and a percentage. Java determines which method to call based on the arguments supplied.

**2. Which parts demonstrate run-time polymorphism?**

Run-time polymorphism is demonstrated through method overriding in the Employee subclasses. The subclasses provide their own implementations of methods such as `calculatePay()` and `getRole()`.

**3. Why does each employee print the correct role even though the array is of type Employee[]?**

Although the array is declared as `Employee[]`, it stores objects of different subclasses. Java uses run-time polymorphism to call the overridden `getRole()` method belonging to the actual object. This allows each employee to display the correct role.

### Problems Encountered and Solutions

During development, VS Code displayed several Java language-server errors in the Problems panel. I used the `Java: Clean Java Language Server Workspace` command and restarted the Java language server. This cleared the errors.


## Question 4: Abstraction – Student Notification Service

### Files
- `Notification.java`
- `Schedulable.java`
- `SmsNotification.java`
- `EmailNotification.java`
- `PushNotification.java`
- `NotificationService.java`
- `NotificationTest.java`

### How to Compile and Run

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Program Output
```text
SENDING NOTIFICATIONS
---------------------
Channel: SMS | Recipient: 0241234567 | Message: Your registration has been con... | Cost: GHS 0.05
Channel: Email | Recipient: student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have a new notification. | Cost: GHS 0.00
Failed to send SMS: Invalid recipient 12345
Channel: SMS | Recipient: 0551234567 | Message: This is a long message for tes... | Cost: GHS 0.10

Total notification cost: GHS 0.15

SCHEDULED NOTIFICATIONS
-----------------------
SMS scheduled for 2026-12-28 09:00 to 0241234567
Email scheduled for 2026-12-28 09:00 to student@example.com
SMS scheduled for 2026-12-28 09:00 to 0551234567

```

### In Your README

**Compiler Error**

When I attempted to create an object directly from the Notification class, the compiler displayed:

```text
NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("recipient", "message");
                            ^
1 error
```

Explanation:

The error occurs because Notification is declared as an abstract class. Abstract classes cannot be instantiated directly. Instead, objects must be created from concrete subclasses such as SmsNotification, EmailNotification and PushNotification.


**1. Why is Notification an abstract class and not a concrete class?**

Notification is an abstract class because it provides common properties and methods that all notification types share. However, different notification types have their own implementations of methods such as `getChannel()`, `isValidRecipient()` and `getCost()`. Making it abstract prevents direct creation of a general notification object.

**2. Why is Schedulable an interface and not an abstract class?**

Schedulable is an interface because it defines a capability that certain notification types can implement. SMS and Email notifications can be scheduled, but Push notifications do not implement scheduling. The interface allows classes to follow the scheduling contract without forcing every notification type to support it.

### Problems Encountered and Solutions

During development, I encountered Java language-server errors in VS Code. I used the `Java: Clean Java Language Server Workspace` command and restarted the Java language server to clear the errors.




## AI Usage

I used ChatGPT to get explanations of Java concepts, understand how concepts such as encapsulation, inheritance, polymorphism and abstraction work, clarify compiler errors and error messages encountered in VS Code, and receive assistance with code implementation. I asked questions about concepts I did not understand and used the explanations to improve my understanding of the topics.