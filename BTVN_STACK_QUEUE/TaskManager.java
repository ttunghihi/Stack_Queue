package BTVN_STACK_QUEUE;

import java.util.*;

public class TaskManager<T extends Task> {

    private final Stack<T> undoStack = new Stack<>();
    private final Stack<T> redoHistory = new Stack<>();
    private Queue<T> queueTasks = new LinkedList<>();

    public void addTaskToStack(T task) {
        undoStack.push(task);
        System.out.printf("Task được thêm vào Stack: %s%n", task);
    }

    public T handleTaskFromStack() {
        if (undoStack.isEmpty()) {
            System.out.println("Không còn task nào trong Stack!");
            return null;
        }

        T removedTask = undoStack.pop();
        redoHistory.push(removedTask);
        System.out.printf("Task đã xử lý: %s%n", removedTask);
        return removedTask;
    }

    public T viewTopStackTask() {
        return undoStack.isEmpty() ? null : undoStack.peek();
    }

    public boolean stackIsEmpty() {
        if (undoStack.isEmpty()) {
            System.out.println("Hiện tại Stack đang trống.");
            return true;
        }
        return false;
    }

    public void enqueueTask(T task) {
        queueTasks.offer(task);
        System.out.printf("Task được thêm vào Queue: %s%n", task);
    }

    public T viewFrontQueueTask() {
        return queueTasks.peek();
    }

    public T processTaskFromQueue() {
        if (queueTasks.isEmpty()) {
            System.out.println("Queue hiện đang rỗng.");
            return null;
        }

        T task = queueTasks.poll();
        System.out.printf("Task được xử lý: %s%n", task);
        return task;
    }

    public boolean queueIsEmpty() {
        if (queueTasks.isEmpty()) {
            System.out.println("Không còn task nào trong Queue.");
            return true;
        }
        return false;
    }

    public void redoLastAction() {
        if (redoHistory.isEmpty()) {
            System.out.println("Không có hành động nào để redo.");
            return;
        }

        T task = redoHistory.pop();
        undoStack.push(task);
        System.out.printf("Đã hoàn tác lại task: %s%n", task);
    }

    public T handleHighestPriorityTask() {
        if (queueTasks.isEmpty()) {
            System.out.println("Queue đang trống, không có task ưu tiên.");
            return null;
        }

        int priorityLevel = 1;
        while (true) {
            int currentSize = queueTasks.size();
            boolean isFound = false;
            Queue<T> tempStorage = new LinkedList<>();
            T priorityTask = null;

            for (int i = 0; i < currentSize; i++) {
                T task = queueTasks.poll();

                if (!isFound && task.getPriority() == priorityLevel) {
                    priorityTask = task;
                    isFound = true;
                    System.out.printf("Đã xử lý task có ưu tiên cao nhất: %s%n", task);
                } else {
                    tempStorage.offer(task);
                }
            }

            queueTasks = tempStorage;

            if (isFound) return priorityTask;
            priorityLevel++;
        }
    }

    public Stack<T> getUndoStack() {
        return undoStack;
    }

    public Queue<T> getQueueTasks() {
        return queueTasks;
    }
}
