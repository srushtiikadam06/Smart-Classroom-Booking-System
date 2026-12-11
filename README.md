# Smart Classroom Booking System

A beginner-friendly Java console application for managing classroom reservations.

## Features
- Student menu to view classrooms, make bookings, view personal bookings and cancel bookings.
- Admin menu protected by a demo password.
- Admin can view all bookings and add classrooms.
- Prevents two bookings for the same classroom, date and time slot.
- Saves classroom and booking information in CSV files inside the `data` folder.

## Requirements
- Java Development Kit (JDK) 17 or later
- Visual Studio Code (optional)

## Run using the terminal
Open a terminal in the project root folder and run:

```bash
javac -d out src/main/java/com/smartclassroom/*.java
java -cp out com.smartclassroom.Main
```

## Demo admin login
- Password: `admin123`

Students can enter their name when choosing Student login. This is a simple classroom project demonstration, not a production authentication system.

## Data files
The application creates `data/classrooms.csv` and `data/bookings.csv` automatically the first time it runs. These files store data between runs.

## Suggested Git branch
Create your own branch before uploading, for example:

```bash
git checkout -b section-c-smart-classroom
```

Then commit and push your project, and open a Pull Request to the repository's default branch.
