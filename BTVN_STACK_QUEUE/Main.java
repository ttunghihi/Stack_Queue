package BTVN_STACK_QUEUE;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager<Task> manager = new TaskManager<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int choice;
            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Thêm Task vào Stack");
                System.out.println("2. Xem Stack");
                System.out.println("3. Xử lý Task cuối trong Stack");
                System.out.println("4. Redo Task vừa xử lý");
                System.out.println("5. Thêm Task vào Queue");
                System.out.println("6. Xem Queue");
                System.out.println("7. Xử lý Task đầu Queue");
                System.out.println("8. Xử lý Task ưu tiên cao nhất trong Queue");
                System.out.println("9. Thoát");
                System.out.print("Lựa chọn của bạn: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        Task stackTask = inputTask(scanner);
                        manager.addTaskToStack(stackTask);
                        break;
                    case 2:
                        System.out.println(manager.getUndoStack());
                        break;
                    case 3:
                        manager.handleTaskFromStack();
                        break;
                    case 4:
                        manager.redoLastAction();
                        break;
                    case 5:
                        Task queueTask = inputTask(scanner);
                        manager.enqueueTask(queueTask);
                        break;
                    case 6:
                        System.out.println(manager.getQueueTasks());
                        break;
                    case 7:
                        manager.processTaskFromQueue();
                        break;
                    case 8:
                        manager.handleHighestPriorityTask();
                        break;
                    case 9:
                        System.out.println("Thoát chương trình.");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
                }
            } while (choice < 1 || choice > 9);
        }
    }

    private static Task inputTask(Scanner sc) {
        System.out.print("Nhập tiêu đề Task: ");
        String title = sc.nextLine();

        int priorityLevel;
        do {
            System.out.print("Nhập độ ưu tiên (>=1): ");
            priorityLevel = sc.nextInt();
        } while (priorityLevel < 1);
        sc.nextLine();

        return new Task(title, priorityLevel);
    }
}
