package lab06.task1;

import lab06.task1.model.Learner;
import lab06.task1.model.SchoolStudent;
import lab06.task1.model.UniversityStudent;

public class EducationApp {
    public static void main(String[] args) {
        Learner[] learners = {
                new SchoolStudent(
                        "Петренко Максим",
                        15,
                        "Ліцей №12",
                        "10-А",
                        new String[]{"Математика", "Фізика", "Інформатика", "Англійська мова", "Історія України"},
                        new int[]{11, 10, 12, 9, 10}
                ),
                new SchoolStudent(
                        "Сидоренко Анна",
                        14,
                        "Гімназія №7",
                        "9-Б",
                        new String[]{"Українська мова", "Алгебра", "Біологія", "Географія"},
                        new int[]{8, 7, 9, 8}
                ),
                new UniversityStudent(
                        "Коваленко Артем",
                        20,
                        "Факультет комп'ютерних наук",
                        "КН-31",
                        3,
                        new String[]{"Програмування мовою Java", "Організація баз даних", "Комп'ютерні мережі", "Дискретна математика"},
                        new int[]{95, 88, 92, 85}
                ),
                new UniversityStudent(
                        "Мельник Софія",
                        19,
                        "Факультет кібернетики",
                        "ІСТ-21",
                        2,
                        new String[]{"Алгоритми та структури даних", "Операційні системи", "Вища математика", "Іноземна мова"},
                        new int[]{78, 82, 74, 86}
                )
        };

        for (Learner learner : learners) {
            learner.printGradeSheet();
        }
    }
}