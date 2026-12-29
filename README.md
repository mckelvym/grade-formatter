# Grade Formatter

## About

Eclipse RCP tool from 2010 that matches exam grade reports to a class roster by name, flags uncertain matches for review, and writes an upload CSV.

## Context

A Scantron-type system gives exam results by student name. An online learning platform needs the grades by username. This tool merges the grade file with the class roster, so that the grades can go to the learning platform in one upload.

## How it works

1. In the window, select a **Grade File** and a **Roster File**, then click **Load**.
   - The grade file is a CSV file with three columns: `last_name`, `first_name` and the exam grade (for example `exam2`).
   - The roster file is a CSV file with three columns: `Last Name`, `First Name` and `Username`.
   - The **?** buttons show these formats.
2. The tool matches each grade to a student in these steps:
   1. The last name and the first name are the same. The confidence is GOOD.
   2. The names are the same after the tool removes hyphens, spaces and apostrophes. The confidence is GOOD.
   3. Only the last name is the same, and only one grade and one student have it. The confidence is OK.
   4. Only the first name is the same, and only one grade and one student have it. The confidence is OK.
   5. The grades and students that are not matched get the confidence BAD.
3. The table shows each entry with a check box, the last name, the first name, the username, the grade and a confidence icon. The log gives the number of matches for each step. You can edit the cells, select or clear entries, sort the columns and search the table.
4. Click **Save** to write the selected entries to a CSV file (`uploadformat.csv` by default) with the last name, the first name, the username and the grade.

The [`doc`](doc) folder has the files from two exams: the class rosters (`exam1-roster.csv`, `exam2-roster.csv`), the grade reports (`exam1-grades.txt`, `exam2-grades.csv`) and the merged results (`exam1-output.csv`, `exam2-output.csv`). The names, usernames and student IDs in these files are not real.

## Build

This is an Eclipse plug-in project for Java 6. To run it, open it in Eclipse with the Plug-in Development Environment, add an opencsv bundle to the target platform, and launch `grade_formatter.product`.

Known limitations:

- The grade loader reads only a CSV file with exactly three columns. The file dialog also offers `.txt` files, but the loader reads them as CSV. Thus `exam1-grades.txt` (a Scantron report) and `exam2-grades.csv` (seven columns) must be changed to the three-column format before you load them.
- `META-INF/MANIFEST.MF` requires the bundle `au.com.opencsv`, but the source code imports the package `com.opencsv`.
- `lib/log4j-1.2.15.jar` is a log4j 1.2 version that is no longer supported.

## Credits

- `com/swtdesigner/SWTResourceManager.java` is by Instantiations, Inc. Its header says that it "may be freely distributed as part of any application or plugin".
- [log4j](https://logging.apache.org/log4j/1.2/) 1.2.15 is by the Apache Software Foundation.
