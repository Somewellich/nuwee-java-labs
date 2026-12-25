package lab06.task1.model;

import java.util.Arrays;
import java.util.Locale;

public abstract class Learner {
    private final String fullName;
    private final int age;
    private final String[] subjects;
    private final int[] grades;
    private final int maxGrade;

    protected Learner(String fullName, int age, String[] subjects, int[] grades, int maxGrade) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("ПІБ учня не може бути порожнім.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Вік має бути додатним числом.");
        }
        if (subjects == null || grades == null || subjects.length == 0) {
            throw new IllegalArgumentException("Масиви предметів та оцінок не можуть бути порожніми.");
        }
        if (subjects.length != grades.length) {
            throw new IllegalArgumentException("Кількість предметів повинна збігатися з кількістю оцінок.");
        }
        if (maxGrade <= 0) {
            throw new IllegalArgumentException("Максимальна оцінка шкали має бути додатною.");
        }

        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i] == null || subjects[i].isBlank()) {
                throw new IllegalArgumentException("Назва предмета на позиції " + i + " не може бути порожньою.");
            }
            if (grades[i] < 0 || grades[i] > maxGrade) {
                throw new IllegalArgumentException(
                        "Оцінка з предмета '" + subjects[i] + "' має бути в межах [0; " + maxGrade + "]."
                );
            }
        }

        this.fullName = fullName.trim();
        this.age = age;
        this.subjects = Arrays.copyOf(subjects, subjects.length);
        this.grades = Arrays.copyOf(grades, grades.length);
        this.maxGrade = maxGrade;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String[] getSubjects() {
        return Arrays.copyOf(subjects, subjects.length);
    }

    public int[] getGrades() {
        return Arrays.copyOf(grades, grades.length);
    }

    public int getMaxGrade() {
        return maxGrade;
    }

    public double calculateAverageGrade() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public abstract String getEducationType();

    public abstract String getPerformanceRating();

    public void printGradeSheet() {
        System.out.println("=== " + getEducationType() + ": " + fullName + " (" + age + " р.) ===");
        System.out.println(getInstitutionDetails());
        System.out.println("Предмети та оцінки (шкала 0-" + maxGrade + "):");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf(" - %-30s: %d%n", subjects[i], grades[i]);
        }
        System.out.printf(
                Locale.US,
                "Середній бал: %.2f | Рівень успішності: %s%n%n",
                calculateAverageGrade(),
                getPerformanceRating()
        );
    }

    protected abstract String getInstitutionDetails();
}