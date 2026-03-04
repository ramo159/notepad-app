# Notepad Application

A desktop text editor built with Java Swing, developed as part of an Object-Oriented Design course project.

## Overview

This application provides a graphical notepad with text editing, styling, and file management capabilities. It demonstrates core OOP principles including encapsulation, composition, and custom exception handling.

## Features

- **File Management** — Create, open, save, and save-as plain text files (.txt, .text)
- **Text Styling** — Customize background color, font color, and font size
- **Word Count** — Built-in tool to count words in the current document
- **Document Details** — View file metadata including creation timestamp and character count
- **Error Handling** — User-friendly dialogs for invalid input and I/O errors

## Tech Stack

| Component     | Technology                  |
|---------------|-----------------------------|
| Language      | Java 21                     |
| UI Framework  | Java Swing / AWT            |
| Build Tool    | Gradle 8.14                 |
| Dependencies  | Google Guava, JUnit         |

## Project Structure

```
ood-group-25-project-main/
├── app/
│   ├── src/
│   │   └── main/java/org/notepad/
│   │       ├── Notepad.java                  # Main GUI class (JFrame + ActionListener)
│   │       ├── TextDocument.java             # Document data model
│   │       └── InvalidFontSizeException.java # Custom exception for font validation
│   └── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
└── UML Diagrams.txt
```

## Prerequisites

- Java 21 or later
- Gradle (or use the included Gradle wrapper — no installation required)

## Getting Started

### Clone the repository

```bash
git clone <repository-url>
cd ood-group-25-project-main
```

### Build the project

```bash
./gradlew build
```

On Windows:

```bash
gradlew.bat build
```

### Run the application

```bash
./gradlew run
```

## Design

The application follows an MVC-like architecture:

- **`Notepad`** — Acts as both view and controller; manages the GUI, menus, and user interactions
- **`TextDocument`** — The model; encapsulates document state (file name, content, font size, creation time)
- **`InvalidFontSizeException`** — Custom exception enforcing a minimum font size of 8pt

## Authors

Alec, Isobel, Keli, and Omar — Group 25, Object-Oriented Design course project
