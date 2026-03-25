
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Shedule shedule = new Shedule();

    public static void main(String[] args) {
        System.out.println("Система расписания!");
        while (true) {
            showMenu();
            String command = scanner.nextLine().trim();
            if (command.isEmpty()) continue;

            switch (command) {
                case "1":
                    getAdd();
                    break;
                case "2":
                    shedule.print();
                    break;
                case "3":
                    findTeacher();
                    break;
                case "0":
                    System.out.println("Выход из программы");
                    return;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1 - Добавить занятие");
        System.out.println("2 - Показать расписание");
        System.out.println("3 - Найти преподавателя");
        System.out.println("0 - Выход");
        System.out.print("Выберите действие: ");
    }

    private static void getAdd() {
        System.out.println("Введите данные через пробел в формате:");
        System.out.println("день(1-7) номер_пары(1-8) название_предмета преподаватель аудитория тип(лекция/практика/лабораторная). Ввод через пробел: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Ошибка: пустой ввод.");
            return;
        }

        String[] parts = input.split("\\s+");
        if (parts.length != 6) {
            System.out.println("Ошибка: необходимо ввести 6 параметров. Вы ввели " + parts.length);
            return;
        }

        try {
            int day = Integer.parseInt(parts[0]);
            int slot = Integer.parseInt(parts[1]);
            String name = parts[2];
            String teacher = parts[3];
            String room = parts[4];
            String type = parts[5];

            shedule.add(day, slot, name, teacher, room, type);
            System.out.println("Занятие успешно добавлено!");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: день и номер пары должны быть целыми числами.");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void findTeacher() {
        System.out.print("Введите фамилию преподавателя: ");
        String teacher = scanner.nextLine().trim();
        if (teacher.isEmpty()) {
            System.out.println("Ошибка: фамилия не может быть пустой.");
            return;
        }
        shedule.findTeacher(teacher);
    }
}