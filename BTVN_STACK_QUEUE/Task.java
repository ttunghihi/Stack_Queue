package BTVN_STACK_QUEUE;

public class Task {
    private String title;
    private int priorityLevel;

    public Task() {}

    public Task(String title, int priorityLevel) {
        this.title = title;
        this.priorityLevel = priorityLevel;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priorityLevel;
    }

    @Override
    public String toString() {
        return String.format("Task{title='%s', priorityLevel=%d}", title, priorityLevel);
    }
}
