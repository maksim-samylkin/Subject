
public class Shedule {
    private final WeekDay[] days;
    private static final String[] DAY_NAMES = {
            "Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье"
    };

    public Shedule() {
        days = new WeekDay[7];
        for (int i = 0; i < days.length; i++) {
            days[i] = new WeekDay(DAY_NAMES[i]);
        }
    }


    public void add(int dayNumber, int slot, String name, String teacher, String room, String type) throws Exception {
        if (dayNumber < 1 || dayNumber > 7) {
            throw new IllegalArgumentException("День недели должен быть от 1 (Пн) до 7 (Вс)");
        }
        Subject subject;
        try {
            subject = new Subject(name, teacher, room, type);
        } catch (IllegalArgumentException e) {
            throw new Exception("Ошибка при создании предмета: " + e.getMessage());
        }
        days[dayNumber - 1].add(slot, subject);
    }


    public void print() {
        for (WeekDay day : days) {
            day.print();
        }
    }


    public void findTeacher(String teacherName) {
        StringBuilder result = new StringBuilder();
        for (WeekDay day : days) {
            day.findTeacherInDay(teacherName, result);
        }
        if (result.length() == 0) {
            System.out.println("Преподаватель " + teacherName + " не найден.");
        } else {
            System.out.println("Занятия преподавателя " + teacherName + ":");
            System.out.print(result);
        }
    }
}