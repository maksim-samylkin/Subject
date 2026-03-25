
public class Subject {
    private final String name;
    private final String teacher;
    private final String room;
    private final String type;


    private static final String[] VALID_TYPES = {"лекция", "практика", "лабораторная"};

    public Subject(String name, String teacher, String room, String type) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название предмета не может быть пустым");
        }
        if (teacher == null || teacher.trim().isEmpty()) {
            throw new IllegalArgumentException("Преподаватель не может быть пустым");
        }
        if (room == null || room.trim().isEmpty()) {
            throw new IllegalArgumentException("Аудитория не может быть пустой");
        }
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип занятия не может быть пустым");
        }
        //Проверка на допустимый тип
        boolean valid = false;
        for (String t : VALID_TYPES) {
            if (t.equalsIgnoreCase(type.trim())) {
                valid = true;
                break;
            }
        }
        if (!valid) {
            throw new IllegalArgumentException("Недопустимый тип занятия. Разрешённые: лекция, практика, лабораторная");
        }

        this.name = name.trim();
        this.teacher = teacher.trim();
        this.room = room.trim();
        this.type = type.trim().toLowerCase(); //регистр
    }

    public String getName() {
        return this.name;
    }

    public String getTeacher() {
        return this.teacher;
    }

    public String getRoom() {
        return this.room;
    }

    public String getType() {
        return this.type;
    }

    @Override
    public String toString() {
        return String.format("%s (%s), преп. %s, ауд. %s", name, type, teacher, room);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Subject subject = (Subject) obj;
        return name.equals(subject.name) && teacher.equals(subject.teacher) && room.equals(subject.room) &&
                type.equals(subject.type);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, teacher, room, type);
    }
}