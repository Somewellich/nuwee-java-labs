package lab06.task1.model;

public class UniversityStudent extends Learner {
    private static final int UNIVERSITY_MAX_GRADE = 100;

    private final String faculty;
    private final String group;
    private final int course;

    public UniversityStudent(
            String fullName,
            int age,
            String faculty,
            String group,
            int course,
            String[] subjects,
            int[] grades
    ) {
        super(fullName, age, subjects, grades, UNIVERSITY_MAX_GRADE);
        if (faculty == null || faculty.isBlank()) {
            throw new IllegalArgumentException("Назва факультету не може бути порожньою.");
        }
        if (group == null || group.isBlank()) {
            throw new IllegalArgumentException("Назва групи не може бути порожньою.");
        }
        if (course < 1 || course > 6) {
            throw new IllegalArgumentException("Курс має бути в межах від 1 до 6.");
        }
        this.faculty = faculty.trim();
        this.group = group.trim();
        this.course = course;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getGroup() {
        return group;
    }

    public int getCourse() {
        return course;
    }

    @Override
    public String getEducationType() {
        return "Студент";
    }

    @Override
    public String getPerformanceRating() {
        double avg = calculateAverageGrade();
        if (avg >= 90.0) {
            return "A (Відмінно)";
        }
        if (avg >= 82.0) {
            return "B (Дуже добре)";
        }
        if (avg >= 74.0) {
            return "C (Добре)";
        }
        if (avg >= 64.0) {
            return "D (Задовільно)";
        }
        if (avg >= 60.0) {
            return "E (Достатньо)";
        }
        return "FX (Незадовільно)";
    }

    @Override
    protected String getInstitutionDetails() {
        return "Факультет: " + faculty + ", група: " + group + ", курс: " + course;
    }
}