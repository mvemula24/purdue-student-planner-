import java.time.LocalDate;

public class Exam extends Task {
    public Exam(String title, LocalDate dueDate, boolean completion){
        super(title, dueDate, completion);
    }

    public String getType(){
        return "EXAM";
    }
}