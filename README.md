# Self Defence Academy Management System (SDAMS)

## Project Overview

The **Self Defence Academy Management System (SDAMS)** is a Java-based desktop application developed to support and manage the daily operations of a martial arts academy.

The system is designed to centralise administrative and operational activities, including student management, class scheduling, payments, instructor ratings, equipment inventory, facility maintenance, and attendance tracking.

SDAMS provides different functionalities based on user roles, ensuring that each user can access only the features relevant to their responsibilities. The application is developed using **Object-Oriented Programming (OOP) principles**, with a graphical user interface (GUI) built using **Java Swing** and text files for data storage.

## User Roles and Functionalities

The system supports six user roles:

### 1. Manager
- Manage administrator accounts.
- View and search staff reports.
- Filter staff information by role and name.
- View and search monthly or yearly revenue reports.
- Monitor class registrations and total revenue.

### 2. Administrator
- Manage instructor and facilities officer accounts.
- Manage student records.
- View and search students' past payment records.

### 3. Student
- Browse and book available classes.
- View, search, reschedule, and cancel class bookings.
- Make payments for registered classes.
- View and search previous payment records.
- Submit and view instructor ratings.

### 4. Instructor
- Create and manage class schedules.
- View, search, update, and cancel scheduled classes.
- Report facility-related problems.
- View and search instructor ratings submitted by students.

### 5. Facilities Officer
- Manage martial arts equipment inventory.
- View, search, and update reported facility problems.
- View and search equipment stock reports.

### 6. Attendance Officer
- Manage class attendance.
- Record student attendance as present, absent, or late.
- Update attendance records when corrections are required.
- View and search attendance records.
- Generate attendance reports.

## Main System Workflows

### Class Management Workflow
1. Instructors create and manage class schedules.
2. Students browse and book available classes.
3. Students make payments for their registered classes.
4. Managers monitor class registrations and revenue through reports.
5. Attendance Officers record student attendance after classes take place.
6. Students can submit ratings for their instructors.

### Facility Management Workflow
1. Instructors identify and report facility-related problems.
2. Facilities Officers review and update reported problems.
3. Facilities Officers manage the equipment inventory and monitor stock levels.
4. Reported facility problems are updated until they are resolved.

## Technologies Used

- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **Programming Approach:** Object-Oriented Programming (OOP)
- **Data Storage:** Text files
- **Development Environment:** Visual Studio Code

## Project Structure and File Management

The project uses a file-based storage mechanism to store and manage system records. Dedicated file-handling components are used to perform reading, writing, and access-control operations.

Key components include:

- **FileMenu:** Contains predefined file names and references used throughout the system.
- **ReadFunction:** Handles reading operations.
- **FileFunction:** Manages file access permissions and file selection.
- **WriteFunction:** Handles authorised writing operations, including adding, updating, deleting, and logging records.
- **WriteFile:** Performs low-level file-writing operations.

## Data Storage Conventions

The system follows consistent conventions when storing and managing data:

- All data files are stored in the project's root `data` directory.
- The pipe symbol (`|`) is used as the field separator.
- The first row of every file contains the column headers.
- The ID is stored in the first column and must be unique.
- `N/A` is used instead of leaving a field empty.
- Stored values must not contain the pipe (`|`) character.
- File names should be referenced using predefined `FileMenu` constants.

## Access Control and Activity Logging

SDAMS implements role-based access control to ensure that users can only perform operations permitted by their assigned roles.

All authorised writing operations must go through `WriteFunction` rather than calling `WriteFile` directly. This ensures that the required permission checks are applied before modifying stored records.

For successful add, update, and delete operations, the responsible role must record the changes using the `logChange` function. Student operations are excluded from this logging requirement.

## Project Objectives

The main objectives of SDAMS are to:

- Centralise the daily management operations of a self-defence academy.
- Improve the organisation of student, staff, class, and payment records.
- Provide efficient class scheduling and attendance management.
- Support equipment inventory and facility problem management.
- Implement role-based access to system functionalities.
- Demonstrate the practical application of Object-Oriented Programming principles in Java.

## Future Improvements

Potential improvements include:

- Enhancing the graphical user interface for a more user-friendly experience.
- Improving the handling of linked records when information is deleted.
- Refining record update operations.
- Improving input validation and error handling.
- Expanding reporting and management capabilities.

## Project Context

This project is developed as part of the **CT038-3-2-OODJ – Object Oriented Development with Java** coursework at Asia Pacific University of Technology and Innovation (APU).

The project demonstrates the design and development of an object-oriented Java desktop application to address the operational requirements of a Self Defence Academy.
