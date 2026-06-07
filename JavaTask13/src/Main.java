import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        List<String> variants = new ArrayList<>(List.of(
                "Выход из программы",
                "Добавить дело",
                "Показать дела",
                "Удалить дело по номеру",
                "Удалить дело по названию",
                "Удалить по ключевому слову"
        ));

        List<String> tasks = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите операцию: ");

            for (int i = 0; i < variants.size(); i++) {
                System.out.println(i + ". " + variants.get(i));
            }

            String strVar = scanner.nextLine();

            try {
                int intVar = Integer.parseInt(strVar);
                System.out.print("Ваш выбор: " + intVar);
                System.out.println();
                if (intVar > variants.size() - 1 || intVar < 0) {
                    System.out.println("Такого варианта нет.");
                } else if (intVar == 0) {
                    break;
                } else if (intVar == 1) {
                    System.out.println();
                    System.out.print("Введите название задачи: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask);
                    System.out.println("Добавлено!");
                    printTasks(tasks);
                } else if (intVar == 2) {
                    System.out.println();
                    printTasks(tasks);
                } else if (intVar == 3) {
                    System.out.println();
                    System.out.print("Введите номер для удаления: ");
                    int taskIntDel = Integer.parseInt(scanner.nextLine());
                    if (taskIntDel > tasks.size() || taskIntDel <= 0) {
                        System.out.println("Нет такой позиции.");

                    } else {
                        String removedTask = tasks.remove(taskIntDel - 1);
                        tasks.remove(taskIntDel - 1);
                        System.out.println("Задача " + removedTask + " успешно удалена.");
                    }
                    printTasks(tasks);
                } else if (intVar == 4) {
                    System.out.println();
                    System.out.print("Выберите задачу для удаления: ");
                    String delName = scanner.nextLine();

                    if (tasks.remove(delName)) {
                        System.out.println("Задача " + delName + " успешно удалена.");

                    } else {
                        System.out.println("Такая задача отсутствует.");
                    }
                    printTasks(tasks);
                } else if (intVar == 5) {
                    System.out.println();
                    System.out.println("Введите ключевое слово для удаления задач, содержащих его: ");
                    String delKeyWord = scanner.nextLine();
                    boolean hasKeyword = tasks.stream().anyMatch(s -> s.contains(delKeyWord));
                    tasks.removeIf(s -> s.contains(delKeyWord));
                    if (hasKeyword) {
                        System.out.println("Задачи, содержавшие " + delKeyWord + " успешно удалены.");
                    } else {
                        System.out.println("Такого слова в задачах нет.");
                    }
                    printTasks(tasks);
                }

            } catch (NumberFormatException e) {
                System.out.println("Неверный формат ввода.");
                printTasks(tasks);
            }
            System.out.println();
        }
    }

    public static void printTasks(List<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Ваш список дел пуст.");
        } else {
            System.out.println("Ваш список дел: ");
            for (int j = 0; j < tasks.size(); j++) {
                System.out.println((j + 1) + ". " + tasks.get(j));
            }
        }
    }

}
