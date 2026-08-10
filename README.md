Railway Reservation System

A simple console-based Railway Reservation System developed using Java. The application allows users to book railway tickets, cancel booked tickets, view booked tickets, and manage passengers through Confirmed, RAC, and Waiting List categories.

Features
🎫 Book railway tickets
❌ Cancel booked tickets using PNR number
📋 View all booked tickets
✅ Confirmed ticket management
🔄 RAC ticket queue management
⏳ Waiting List management
🔢 Automatic PNR number generation
🚆 Berth preference selection (Lower, Middle, Upper)
👤 Passenger details management
Technologies Used
Java
Java Collections Framework
HashMap
Queue
LinkedList
Scanner for user input
How It Works

The system provides four main options:

Book Ticket – Enter passenger name, age, and berth preference. The system assigns a Confirmed, RAC, or Waiting List status based on ticket availability.
Cancel Ticket – Enter the PNR number to cancel a confirmed ticket.
View Booked Tickets – Displays the PNR, passenger name, age, berth preference, and ticket status.
Exit – Closes the application.

The application initially maintains 2 confirmed tickets, 1 RAC ticket, and 1 waiting-list ticket. When a confirmed ticket is cancelled, an RAC passenger can be promoted to Confirmed status.

Data Structures Used
HashMap – Stores booked tickets using PNR numbers as keys.
Queue / LinkedList – Manages RAC and Waiting List passengers.
Classes and Objects – Used to represent passengers and tickets.
Project Structure
Railway-Reservation-System/
│
├── Main.java
└── README.md
How to Run
1. Compile the program
javac Main.java
2. Run the program
java Main
Example Menu
===== Railway Reservation System =====
1. Book Ticket
2. Cancel Ticket
3. View Booked Tickets
4. Exit
Enter Choice:
Concepts Demonstrated

This project demonstrates practical usage of:

Object-Oriented Programming (OOP)
Classes and Objects
Constructors
Encapsulation
HashMap
Queue
LinkedList
Conditional Statements
Switch Case
Loops
Methods
User Input Handling
Basic Ticket Reservation Logic
Future Enhancements
Add database connectivity using MySQL
Add login and authentication
Implement complete berth allocation
Add train selection and journey details
Create a graphical user interface
Store booking history permanently
Add ticket search and PNR verification
Author

Ramya C

B.E. Computer Science and Engineering
