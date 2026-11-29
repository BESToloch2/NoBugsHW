package mock_live_coding_practice.oop_queue_task_manager_nov26;
public class Main {
    /*Requirements:
    store,
    add to the end,
    pool first task,
    peek first task,
    print all tasks.
    Use principle FIFO

    Entities:
    TaskManager

    State:
    TaskManager: ArrayDequeue tasks;

    Behavior:
    addTask(String task)
    processTask()
    showNextTask()
    showAllTasks()

    Relationships:
    TaskManager contains objects of Task

   Design:
- ArrayDeque<String> for FIFO operations.
- Private final collection.
- Initialize collection in constructor.
- Public methods for managing tasks.
- Handle empty queue.
- Validate input.
    * */




    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.showNextTask();
        manager.processTask();
        manager.showAllTasks();
        manager.addTask("Task A");
        manager.addTask("Task B");
        manager.addTask("Task C");
        manager.showNextTask();
        manager.processTask();
        manager.showAllTasks();

    }
}
