# Purdue Student Planner 
This is a study planner for Purdue students to track assignments and exams which are sorted by due date.

## The Problem
Students are responsible for managing assignments and exams across their many classes and deadlines are very eacy to lose track of. Disorganization can cause stress and tardiness. This planner keeps every task in a sorted manner with the closest due date at the top and helps students manage all their deadlines. 

## How It Works
A menu is shown and reads the user's input. Filehandler loads any saved tasks from tasks.csv. TaskManager keeps all tasks in an arraylist and handles adding, sorting, deleting, marking complete and filtering by type. FileHandler writes every task bak to tasks.csv when user quits. 

## System Diagram
<img width="1298" height="1101" alt="Flowchart" src="https://github.com/user-attachments/assets/a30e8af1-5509-4391-a664-49cfe978709d" />


## Tech Stack
- Language: Java
- Libraries:
    - ArrayLists (holds task list, grows and shrinks as number of tasks change)
    - java.IO (utilized for reading user's inputs, read saved tasks from task.csv, handling exceptions)
    - java.time (stores each due date and checks if user input is valid)
- Data storage: local text file named tasks.csv which is saved in the folder user runs Main.java from. It is not included in the and each task will include the name, due date, class, completion
- Tools: terminal, VS Code and Github

## Setup instructions
1. Check Java is installed (Java Development Kit)
2. Clone the repo with terminal and enter the folder (cd purdue-student-planner-)
3. Compile (javac src/*.java)
4. Run java Main (java -cp src Main)

Example Run:
```
Welcome to the Student Planner
1 - add assignment
2 - add exam
3 - view all tasks
4 - update completed task
5 - delete task
6 - hide completed tasks
7 - filter by type
8 - save and quit

select number: 2 
Name: Midterm
Due date (YYYY-MM-DD): 2026-12-01
Added!

select number: 1 
Name: Homework 1
Due date (YYYY-MM-DD): 2026-12-10
Added!

select number: 3
1. [] EXAM: Midterm (due 2026-12-01)
2. [] ASSIGNMENT: Homework 1 (due 2026-12-10)

select number: 8
all saved, bye!
```
## Roadmap
- [X] Add assignments/ exams with titles and due dates
- [X] Display tasks based on due dates
- [X] Mark tasks complete
- [X] Delete tasks and hide comepleted tasks (schedule)
- [X] Filter based on assignments and exams (schedule)
- [ ] Weekly or monthly calender view of all tasks (schedule)
- [ ] Reminders for upcoming deadlines (schedule)

## Demo
https://drive.google.com/file/d/130YEdEfQmnIBB6gheCvsayI4tPCk9i80/view?usp=sharing 
