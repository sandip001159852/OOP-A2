# A2-YangCao

Theme Park Attraction and Visitor Management System — Java implementation.

GitHub :https://github.com/sandip001159852/OOP-A2
OneDrive: https://scuonline-my.sharepoint.com/personal/y_cao_29_student_scu_edu_au/_layouts/15/stream.aspx?id=%2Fpersonal%2Fy%5Fcao%5F29%5Fstudent%5Fscu%5Fedu%5Fau%2FDocuments%2FYangCao%20OOP%20A2%2Emp4&nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&ga=1&referrer=StreamWebApp%2EWeb&referrerScenario=AddressBarCopied%2Eview%2E45689f15%2Dbbc0%2D41e0%2D9682%2D1e4d5d84d7d3
## Project Overview

This project builds the backbone of a theme park attraction and visitor management
system in Java. The park employs staff who operate its attractions (rides and shows)
and admits visitors who queue for and take part in them. The system tracks who is
waiting for each attraction, who it has already served, serves visitors in cycles
that move them from the waiting line through the attraction, and backs up and
restores that information so it survives a restart. The system models a single day's
operation.

There is no user interface. All functionality is demonstrated through a scripted
simulation written in the `main` method of `AssignmentTwo`, with every state change
reported to the console so the whole simulation can be followed from the output.

## Project Structure

```
A2-YangCao/
├── src/
│   ├── AssignmentTwo.java                    # Main class holding the demonstration for all 8 parts
│   ├── Staff.java                            # Park staff who operate attractions
│   ├── Visitor.java                          # Park visitor, ordered by age
│   ├── Attraction.java                       # Common attraction machinery
│   ├── Inspectable.java                      # The inspectable contract
│   ├── Ride.java                             # Ride with its own cycle rule
│   ├── Show.java                             # Show with its own cycle rule
│   ├── Toilet.java                           # Inspectable facility
│   ├── VisitorNameThenAgeComparator.java     # Second ordering for the visit history
│   ├── ParkManager.java                      # Park-wide management
│   ├── Store.java                            # Backup and restore
│   └── ParkTask.java                         # Concurrent cycle task
├── .gitignore                                # Git ignore rules
└── README.md                                 # This file
```

## The Eight Parts

| Part | Topic | What It Delivers |
|---|---|---|
| 1 | Modelling the park's people | Staff and Visitor classes with controlled access to data, readable printing, and visitors ordered by age |
| 2 | Modelling the park's attractions | An attraction family (Ride, Show) plus a Toilet class, sharing common machinery while each supplies its own cycle rule; a reusable "inspectable" contract honoured by both rides and toilets |
| 3 | The waiting line | First-in-first-out waiting line for each attraction: add a visitor, remove the next visitor to be served, display the queue in arrival order |
| 4 | The visit history | A growing record of served visitors: record, search, count, display, and order the history in two different ways (by age and by two combined attributes) |
| 5 | Operating an attraction | Running a single cycle end-to-end: a ride refuses when there is no operator, no one waiting, or it is closed for inspection; a show runs even to an empty house; visitors move from line to history and the cycle count increments |
| 6 | Managing the park | A park class holding many attractions, direct lookup by identifier, per-attraction seat counts, and a park-wide count of distinct visitors |
| 7 | Backing up and restoring the park | Persisting attractions, operators, waiting visitors and served visitors to storage and loading them back, coping gracefully with missing, unreadable or malformed files |
| 8 | Running the park concurrently | Several attractions running their cycles at the same time, safely maintaining one shared park-wide total, and waiting for all to finish before reporting it |

## Build and Run

Compile and run from the project root:

```
javac -encoding UTF-8 -d out src/*.java
java -cp out AssignmentTwo
```

Requirements: JDK 8 or later (developed and verified on JDK 21).

## Academic Integrity

I did not use any generative AI tool to complete this assignment. Every part of the submitted work — all twelve source files, their comments, and this report — is my own work, 
