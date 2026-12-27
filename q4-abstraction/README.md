DCIT 201 – Assignment 1: Object-Oriented Programming in Java

Student Name: Vanessa Yaa Fafa Awudi-Siaw
Student ID: 22473208
Course: DCIT 201

Project Description

This assignment demonstrates the four major principles of Object-Oriented Programming (OOP) using Java:
	1.	Encapsulation
	2.	Inheritance
	3.	Polymorphism
	4.	Abstraction

Each question is stored in a separate folder and contains its own Java classes and test program.

Project Structure

dcit201-assignment-java-22473208/
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── q4-abstraction/
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── .gitignore
└── README.md

Question 1: Encapsulation

The MoMo Wallet system demonstrates encapsulation by keeping its data fields private and controlling access through public methods.

The system supports:
	•	Depositing money.
	•	Withdrawing money.
	•	Transferring money between wallets.
	•	Changing PINs.
	•	Checking wallet balances and transaction counts.
	•	Validating phone numbers and PINs.
	•	Enforcing a daily withdrawal limit.

Sample output:
	•	Ama Mensah’s final balance: GHS 6,500.00
	•	Kofi Mensah’s final balance: GHS 500.00

Question 2: Inheritance

The Vehicle Management System demonstrates inheritance by creating different vehicle types from a parent Vehicle class.
Class hierarchy:
Vehicle
                |
   ┌────────────┼────────────┐
   |            |            |
 Trotro        Taxi      IntercityBus
                              |
                            VipBus

  The subclasses inherit common properties and methods from the parent class while implementing their own specific behaviours.

Sample fares for 20 km:
   Vehicle
Fare
Vehicle
GHS 40.00
Trotro
GHS 24.00
Taxi
GHS 54.00
IntercityBus
GHS 60.00
VipBus
GHS 120.00

Final method demonstration:

The getRegistrationNumber() method in the Vehicle class is declared final. Attempting to override it in a subclass produces a compilation error because final methods cannot be overridden.

Question 3: Polymorphism

The Payroll Management System demonstrates polymorphism through method overriding and method overloading.

The system contains:
	•	Employee
	•	HourlyEmployee
	•	CommissionEmployee
	•	Intern
	•	Payroll

Each employee type calculates its pay differently using the overridden calculatePay() method.

Method overloading is demonstrated through the two calculateBonus() methods.

Sample output:
Employee
Pay
Ama Mensah
GHS 3,800.00
Kofi Mensah
GHS 3,000.00
Abena Owusu
GHS 1,200.00
Total Payroll: GHS 8,000.00

Question 4: Abstraction

The Notification System demonstrates abstraction through an abstract Notification class and the Schedulable interface.

The system contains:
	•	Notification
	•	Schedulable
	•	SmsNotification
	•	EmailNotification
	•	PushNotification
	•	NotificationService

The system supports SMS, email and push notifications.

It also demonstrates:
	•	Recipient validation.
	•	Notification costs.
	•	Message previews.
	•	Scheduling SMS and email notifications.
	•	Rejection of invalid recipients.

SMS notifications cost GHS 0.05 per 160 characters or part thereof, while email and push notifications are free.

How to Compile and Run

Each question should be compiled and executed separately.

Question 1
cd q1-encapsulation
javac *.java
java WalletTest

Question 2
cd q2-inheritance
javac *.java
java VehicleTest

Question 3
cd q3-polymorphism
javac *.java
java PayrollTest

Question 4
cd q4-abstraction
javac *.java
java NotificationTest

AI Usage Statement

Artificial Intelligence tools, including ChatGPT, were used as learning and development assistance during this assignment. They helped with understanding Object-Oriented Programming concepts, reviewing code, identifying errors and improving the implementation. I reviewed, tested and compiled the Java programs as part of completing the assignment.