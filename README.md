# Organizer

A simple task and contact organizer written in Java. I built it during my university Java course, one step at a time: first a console app, then a Swing GUI, then a rewrite with records, streams and Lombok, then JUnit tests, and finally a small web version.

## Features

- Tasks: add, remove, mark as done, set a priority and a deadline
- Contacts: add and remove (name, email, phone)
- Assign a contact to a task, or unassign it
- Summary: number of done tasks, list of contact names
- Wrong input (empty text, bad priority, wrong index) throws a checked `OrganizerException`, and the GUI shows it in a dialog

## Tech stack

Java 25 · Maven · Swing (NetBeans GUI Builder) · Lombok · JUnit 5 · Jakarta EE 11 Servlets (Payara 7)

## Project structure

The project follows the MVC pattern:

```
src/main/java/pl/polsl/
├── model/        Organizer, Task (record), Contact (record), OrganizerException
├── view/         MainFrame (Swing window with Tasks / Contacts tabs)
├── controller/   Controller, Command (enum with button actions)
└── organizer/    Main (entry point)
src/test/java/    JUnit 5 tests for the model
web/              web version: HTML form + servlet as the controller
```

## How to run

Desktop app:

```bash
mvn compile exec:java
```

You can also pass command line arguments, and they pre-fill the form.

Tests:

```bash
mvn test
```

Web version: build it with `mvn package` in `web/`, then deploy `web/target/OrganizerWeb-1.0-SNAPSHOT.war` to a Jakarta EE 11 server (I used Payara 7). The web version is minimal: you can add a task through a form and see the list of tasks.

## Development history

Each stage is a separate commit:

1. Console app with MVC structure
2. Swing GUI with Tasks and Contacts tabs
3. Records, collections, streams, Lombok and a `Command` enum
4. JUnit 5 tests for the model (parameterized tests, exceptions)
5. Web version with servlets

## What I learned

- Splitting an app into model, view and controller
- Building a GUI in Swing with the NetBeans designer
- Records, generic collections and the Stream API
- Using Lombok to remove boilerplate
- Writing unit tests with JUnit 5
- Basics of servlets and deploying to an application server
