package mock_live_coding_practice.oop_queue_task_manager_nov26;
import java.util.ArrayDeque;
public class TaskManager {
    private final ArrayDeque<String> tasks;

    public TaskManager(){
        this.tasks = new ArrayDeque<>();
    }

    public Object[] getTasks(){

        return tasks.toArray().clone();
    }

    public void addTask(String task){
        if (task == null ){throw new IllegalArgumentException("Task can`t be null");}
        if (task.isEmpty()){System.out.println("Task can`t be empty");}
        else{tasks.addLast(task);}
    }

    public void processTask(){
        if (tasks.isEmpty()){System.out.println("No tasks available");}
        else {
            System.out.println("Processing:" + tasks.pollFirst());
        }
    }

    public void showNextTask(){
        if (tasks.isEmpty()){System.out.println("No tasks available");}
        else {
            System.out.println("Next task:" + tasks.peekFirst());
        }
    }

    public void showAllTasks(){
        for(String task : tasks){
            System.out.println(task);
        }
    }









}
