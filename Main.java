import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Main {
    
    // one shared buffered reader throughout whole program
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static TaskManager manager;

    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler("tasks.csv");
        
        manager = new TaskManager(fileHandler.load());

        boolean running = true;
        while (running) {
            printMenu();

            String choice = ask("select number: ");

            if (choice.equals("1")) {
                addTask(false);
            } else if (choice.equals("2")) {
                addTask(true);
            } else if (choice.equals("3")) {
                viewTasks();
            } else if (choice.equals("4")) {
                markTaskComplete();
            } else if (choice.equals("5")) {
                deleteTask();
            } else if (choice.equals("6")) {
                toggleCompleted();
            } else if (choice.equals("7")) {
                filterByType();
            } else if (choice.equals("8")) {
                fileHandler.save(manager.getAllTasks());
                IO.println("all saved, bye!");
                running = false;
            } else {
                IO.println("invalid choice");
            }
        }
    }

    private static void filterByType() {
        IO.println("1 - assignments only");
        IO.println("2 - exams only");
        IO.println("3 - show all");

        String choice = ask("select number: ");

        if (choice.equals("1")) {
            manager.setTypeFilter("ASSIGNMENT");
            IO.println("Showing assignments only.");
        } else if (choice.equals("2")) {
            manager.setTypeFilter("EXAM");
            IO.println("Showing exams only.");
        } else if (choice.equals("3")) {
            manager.setTypeFilter("ALL");
            IO.println("Showing all tasks.");
        } else {
            IO.println("invalid choice");
        }
    }   

    private static void printMenu() {
        IO.println();
        IO.println("Welcome to the Student Planner");
        IO.println("1 - add assignment");
        IO.println("2 - add exam");
        IO.println("3 - view all tasks");
        IO.println("4 - update completed task");
        IO.println("5 - delete task");
        IO.println("6 - hide/show completed tasks");
        IO.println("7 - filter by type");
        IO.println("8 - save and quit");
    }

    //reuses same helper method for every input and prevents errors from crashing program
    private static String ask(String prompt) {
        IO.print(prompt);
        try {
            String line = reader.readLine();
            if (line == null) {
                return "";
            }
            return line;
        } catch (Exception e) {
            return "";
        }
    }

    // uses same method for adding assignment or exam so code is less repetative
    private static void addTask(boolean isExam) {
        String title = ask("Name: ");
        if (title.isEmpty()) {
            IO.println("name can't be empty");
        }
        else {
            String dateText = ask("Due date (YYYY-MM-DD): ");
            try {
                LocalDate dueDate = LocalDate.parse(dateText);

                if (isExam) {
                    manager.addTask(new Exam(title, dueDate, false));
                } else {
                    manager.addTask(new Assignment(title, dueDate, false));
                }
                IO.println("Added!");
            } catch (Exception e) {
                IO.println("invalid, use YYYY-MM-DD (ex: 2026-12-15)");
            }
        }
    }

    private static void viewTasks() {
        ArrayList<Task> displayed = manager.getDisplayedTasks();
        if (!manager.isShowingCompleted()) {
            IO.println("(completed tasks are hidden)");
        }
        if (displayed.isEmpty()) {
            IO.println("no tasks yet");
        }
        for (int i = 0; i < displayed.size(); i++) {
            IO.println((i + 1) + ". " + displayed.get(i));
        }

        if (!(manager.getTypeFilter().equals("ALL"))) {
            IO.println("(showing " + manager.getTypeFilter() + " only)");
        }
    }

    //same numbering as the task list is used so easier for users to choose
    private static void markTaskComplete() {
        String numberText = ask("task number: ");
        try {
            int number = Integer.parseInt(numberText);
            if (manager.markComplete(number)) {
                IO.println("marked complete!");
            } else {
                IO.println("no task with that number.");
            }
        } catch (Exception e) {
            IO.println("Please enter a number");
        }
    }


    private static void deleteTask() {
        String numberText = ask("task number to delete: ");
        try {
            int number = Integer.parseInt(numberText);
            if (manager.deleteTask(number)) {
                IO.println("Deleted.");
            } else {
                IO.println("no task with that number");
            }
        } catch (Exception e) {
            IO.println("please enter a number");
        }
    }

    private static void toggleCompleted() {
        manager.toggleShowCompleted();
        if (manager.isShowingCompleted()) {
            IO.println("now showing completed tasks");
        } else {
            IO.println("now hiding completed tasks");
        }
    }

}

