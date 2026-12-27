DCIT 201 – Object-Oriented Programming Assignment 1

Name: Vanessa Yaa Fafa Awudi-Siaw
Student ID: 22473208
Course: DCIT 201

Project Description

This project demonstrates the four main principles of Object-Oriented Programming (OOP) using Java:
	1.	Encapsulation
	2.	Inheritance
	3.	Polymorphism
	4.	Abstraction

Each question is contained in its own folder and has a separate test program.

Project Structure

dcit201-assignment-java-22473208/
	•	q1-encapsulation/
	•	q2-inheritance/
	•	q3-polymorphism/
	•	q4-abstraction/
	•	README.md
	•	.gitignore

Question 1: Encapsulation

This question implements a Mobile Money Wallet system using encapsulation.

The MoMoWallet class protects its data using private fields and provides public methods to deposit, withdraw, transfer money and change PINs.

It also validates phone numbers, PINs, transaction amounts and daily withdrawal limits.

Sample output:
	•	Ama Mensah’s final balance: GHS 6,500.00
	•	Kofi Mensah’s final balance: GHS 500.00

Question 2: Inheritance

This question demonstrates inheritance using a transport system.

The Vehicle class is the parent class. The subclasses are Trotro, Taxi, IntercityBus and VipBus.

The subclasses inherit properties and methods from the parent class and override methods where necessary.

Sample fares for 20 km:
	•	Vehicle: GHS 40.00
	•	Trotro: GHS 24.00
	•	Taxi: GHS 54.00
	•	IntercityBus: GHS 60.00
	•	VipBus: GHS 120.00

The getRegistrationNumber() method is final, so subclasses cannot override it.

Question 3: Polymorphism

This question demonstrates polymorphism through an employee payroll system.

The program uses different employee types, including hourly employees, commission employees and interns.

Each employee type calculates its pay differently by overriding methods inherited from the abstract Employee class.

The Payroll class also demonstrates method overloading through its bonus calculation methods.

Sample output:
	•	Hourly employee pay: GHS 3,800.00
	•	Commission employee pay: GHS 3,000.00
	•	Intern pay: GHS 1,200.00
	•	Total payroll: GHS 8,000.00

Question 4: Abstraction

This question demonstrates abstraction through a notification system.

The abstract Notification class defines common notification properties and abstract methods.

The notification types include SMS Notification, Email Notification and Push Notification.

The Schedulable interface allows SMS and Email notifications to be scheduled.

The program validates recipients, calculates notification costs and handles long messages.

How to Compile and Run

Open a terminal in the folder for the question you want to run.

Compile the Java files using:

javac *.java

Run the test programs using the appropriate commands:

Question 1:
java WalletTest

Question 2:
java VehicleTest

Question 3:
java PayrollTest

Question 4:
java NotificationTest

AI Usage Statement

AI tools were used to assist with understanding Object-Oriented Programming concepts, debugging errors and improving the organization of the code. The code was reviewed, tested and compiled during the development process.