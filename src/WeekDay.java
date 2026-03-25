
public class WeekDay {
    private final String dayName;
    private final Subject[] slotList; //массив предметов по парам
    private static final int SLOTS_COUNT = 8; //максимум 8 пар в день

    public WeekDay(String dayName) {
        this.dayName = dayName;
        this.slotList = new Subject[SLOTS_COUNT];
    }

    public String getDayName() {
        return dayName;
    }

    //добавление начиная с 1
    public void add(int slotNumber, Subject subject) throws Exception {
        if (slotNumber < 1 || slotNumber > SLOTS_COUNT) {
            throw new IllegalArgumentException("Номер пары должен быть от 1 до " + SLOTS_COUNT);
        }
        int index = slotNumber - 1;
        if (slotList[index] != null) {
            throw new Exception("На " + slotNumber + "-ю пару уже назначен предмет: " + slotList[index]);
        }
        slotList[index] = subject;
    }


    public void print() {
        System.out.println("=================" + dayName + "===============");
        boolean hasSubjects = false;
        for (int i = 0; i < slotList.length; i++) {
            if (slotList[i] != null) {
                hasSubjects = true;
                System.out.println((i + 1) + ") " + slotList[i]);
            }
        }
        if (!hasSubjects) {
            System.out.println("Нет занятий");
        }
        System.out.println("==========================================");
    }


    public void findTeacherInDay(String teacherName, StringBuilder output) {
        for (int i = 0; i < slotList.length; i++) {
            if (slotList[i] != null && slotList[i].getTeacher().equalsIgnoreCase(teacherName)) {
                output.append(dayName).append(", ").append(i + 1).append("-я пара: ").append(slotList[i]).append("\n");
            }
        }
    }
}