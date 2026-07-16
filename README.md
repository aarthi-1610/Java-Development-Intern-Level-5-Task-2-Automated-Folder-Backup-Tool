# 📂 Automated Folder Backup Tool

## 📌 Project Overview

The **Automated Folder Backup Tool** is a Java-based console application designed to create backups of folders and their contents automatically. The application copies all files and subfolders from a source directory to a destination directory while preserving the original folder structure.

This project demonstrates Java file handling, recursive directory traversal, exception handling, and clean project architecture. It is useful for understanding how backup utilities work and serves as a practical real-world file management application.

---

# 🎯 Objectives

- Learn file and directory handling in Java.
- Understand recursive folder traversal.
- Copy files and subdirectories efficiently.
- Preserve the original folder structure.
- Handle file-related exceptions gracefully.
- Follow a clean Maven project architecture.

---

# ✨ Features

- Backup an entire folder.
- Copy all files and subfolders recursively.
- Automatically create destination folders if they do not exist.
- Preserve the original folder hierarchy.
- Display backup progress in the console.
- Handle invalid source and destination paths.
- Provide clear success and error messages.
- Modular and maintainable code structure.

---

# 🛠 Technologies Used

- Java 17 (or above)
- Maven
- Java NIO (Files & Paths API)
- File Handling
- Exception Handling
- OOP Concepts
- Collections Framework

---

# 📂 Project Structure

```
FolderBackupTool
│
├── src
│   ├── main
│   │   ├── java
│   │   │
│   │   │── com
│   │   │    └── aarthi
│   │   │         └── backup
│   │   │
│   │   │             ├── Main.java
│   │   │             ├── service
│   │   │             │      └── BackupService.java
│   │   │             ├── util
│   │   │             │      ├── FileUtil.java
│   │   │             │      └── Constants.java
│   │   │             └── exception
│   │   │                    └── BackupException.java
│   │   │
│   │   └── resources
│   │
│   └── test
│
├── pom.xml
└── README.md
```

---

# 📦 Package Description

## service

Contains the business logic for performing folder backups.

### BackupService.java

Responsible for:

- Reading source folder
- Creating destination folder
- Copying files
- Copying subfolders recursively
- Displaying backup status

---

## util

Contains helper classes.

### FileUtil.java

Responsible for:

- File operations
- Directory operations
- Copying files
- Creating folders
- Path validation

### Constants.java

Stores application constants such as:

- Default backup folder
- Application messages
- File path constants

---

## exception

Contains custom exception classes.

### BackupException.java

Used for handling:

- Invalid folder path
- File copy failure
- Directory creation failure
- Permission denied errors
- General backup-related exceptions

---

# 🔄 Application Workflow

```
Start Application
        │
        ▼
Enter Source Folder
        │
        ▼
Enter Destination Folder
        │
        ▼
Validate Paths
        │
        ▼
Create Destination Folder
        │
        ▼
Read Source Directory
        │
        ▼
Copy Files
        │
        ▼
Copy Subfolders Recursively
        │
        ▼
Display Backup Status
        │
        ▼
Backup Completed
```

---

# 📁 Project Output

The application creates a complete backup of the selected folder while maintaining the original directory structure.

Example:

```
Source Folder
│
├── Documents
├── Images
├── Notes
└── Projects

↓

Backup Folder
│
├── Documents
├── Images
├── Notes
└── Projects
```

---

# ▶ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Run `Main.java`.
5. Enter the source folder path.
6. Enter the destination folder path.
7. The application creates the backup automatically.

---

# ⚠ Exception Handling

The application handles:

- Source folder not found
- Destination folder not found
- Invalid folder path
- File permission issues
- Directory creation failure
- File copy errors
- Input validation errors
- IOException

---

# 📚 Java Concepts Used

- Classes and Objects
- Packages
- Methods
- OOP
- Recursion
- File Handling
- Java NIO
- Paths API
- Files API
- Exception Handling
- Maven
- Utility Classes

---

# 💼 Skills Demonstrated

- File Management
- Recursive Programming
- Directory Traversal
- Java NIO API
- Exception Handling
- Clean Code
- Modular Programming
- Professional Project Structure

---