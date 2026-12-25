package lab06.task1.model;

public class SchoolStudent extends Learner {
    private static final int SCHOOL_MAX_GRADE = 12;

    private final String schoolName;
    private final String className;

    public SchoolStudent(
            String fullName,
            int age,
            String schoolName,
            String className,
            String[] subjects,
            int[] grades
    ) {
        super(fullName, age, subjects, grades, SCHOOL_MAX_GRADE);
        if (schoolName == null || schoolName.isBlank()) {
            throw new IllegalArgumentException("Назва школи не може бути порожньою.");
        }
        if (className == null || className.isBlank()) {
            throw new IllegalArgumentException("Назва класу не може бути порожньою.");
        }
        this.schoolName = schoolName.trim();
        this.className = className.trim();
    }

    public String getSchoolName() {
        return schoolName;
    }

    public String getClassName() {
        return className;
    }

    @Override
    public String getEducationType() {
        return "Школяр";
    }

    @Override
    public String getPerformanceRating() {
        double avg = calculateAverageGrade();
        if (avg >= 10.0) {
            return "Високий рівень";
        }
        if (avg >= 7.0) {
            return "Достатній рівень";
        }
        if (avg >= 4.0) {
            return "Середній рівень";
        }
        return "Початковий рівень";
    }

    @Override
    protected String getInstitutionDetails() {
        return "Заклад: " + schoolName + ", клас: " + className;
    }
}