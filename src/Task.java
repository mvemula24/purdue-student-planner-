import java.time.LocalDate;

//contains shared aspects of assignments and exams and live in a single list
public class Task {
    private String title;
    private LocalDate dueDate;
    private boolean completion;

    public Task(String title, LocalDate dueDate, boolean completion){
        this.title = title;
        this.dueDate = dueDate;
        this.completion = completion;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completion;
    }

    public void setCompleted(boolean completion){
        this.completion = completion;
    }

    //identifies each task and allows for override
    public String getType(){
        return "TASK";
    }

    public String output(){
        return getType() + "," + title + "," + dueDate + "," + completion;
    }

    public String toString(){
        String box;
        if(completion){
            box = "[X]";
        } else {
            box = "[ ]";
        }

        return box + " " + getType() + ": " + title + " (due " + dueDate + ")";
    }


}