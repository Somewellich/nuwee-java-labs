package lab04;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = createSamplePatients();

        System.out.println("=== Повний список пацієнтів ===");
        printAllPatients(patients);

        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            // Критерій 1: пошук за діагнозом
            System.out.print("\nВведіть діагноз для пошуку (наприклад, Грип або Бронхіт): ");
            String targetDiagnosis = scanner.nextLine().trim();
            printPatientsByDiagnosis(patients, targetDiagnosis);

            // Критерій 2: пошук за інтервалом номера медичної карти
            System.out.println("\nПошук пацієнтів за інтервалом номера медичної карти:");
            Integer minCard = readInt(scanner, "Введіть початковий номер карти (min): ");
            if (minCard == null) {
                return;
            }
            Integer maxCard = readInt(scanner, "Введіть кінцевий номер карти (max): ");
            if (maxCard == null) {
                return;
            }

            printPatientsByCardRange(patients, minCard, maxCard);
        }
    }

    private static Patient[] createSamplePatients() {
        // Демонстрація повного конструктора
        Patient p1 = new Patient(
                1, "Коваленко", "Олександр", "Іванович",
                "м. Рівне, вул. Соборна, 15", "+380671112233", 1005, "Грип"
        );
        Patient p2 = new Patient(
                2, "Шевченко", "Марія", "Петрівна",
                "м. Рівне, вул. Київська, 42", "+380502223344", 1012, "Бронхіт"
        );
        Patient p3 = new Patient(
                3, "Мельник", "Андрій", "Сергійович",
                "м. Рівне, вул. Степана Бандери, 8", "+380933334455", 1025, "Грип"
        );
        Patient p4 = new Patient(
                4, "Бондар", "Олена", "Василівна",
                "м. Рівне, вул. Відінська, 21", "+380974445566", 1030, "Гіпертонія"
        );

        // Демонстрація скороченого конструктора + оновлення через сеттери
        Patient p5 = new Patient(5, "Ткачук", "Дмитро", 1048, "Бронхіт");
        p5.setMiddleName("Олегович");
        p5.setAddress("м. Рівне, вул. В'ячеслава Чорновола, 7");
        p5.setPhone("+380665556677");

        // Демонстрація конструктора без параметрів + ініціалізація через сеттери
        Patient p6 = new Patient();
        p6.setId(6);
        p6.setLastName("Кравчук");
        p6.setFirstName("Ірина");
        p6.setMiddleName("Миколаївна");
        p6.setAddress("м. Рівне, вул. Князя Романа, 10");
        p6.setPhone("+380686667788");
        p6.setMedicalCardNumber(1018);
        p6.setDiagnosis("Ангіна");

        return new Patient[]{p1, p2, p3, p4, p5, p6};
    }

    private static void printAllPatients(Patient[] patients) {
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    private static void printPatientsByDiagnosis(Patient[] patients, String diagnosis) {
        if (diagnosis == null || diagnosis.isBlank()) {
            System.err.println("Помилка: діагноз для пошуку не може бути порожнім.");
            return;
        }

        System.out.println("\n--- Пацієнти з діагнозом \"" + diagnosis + "\" ---");
        boolean found = false;
        for (Patient patient : patients) {
            if (diagnosis.equalsIgnoreCase(patient.getDiagnosis())) {
                System.out.println(patient);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Пацієнтів із таким діагнозом не знайдено.");
        }
    }

    private static void printPatientsByCardRange(Patient[] patients, int minCard, int maxCard) {
        if (minCard > maxCard) {
            System.err.println("Помилка: початкове значення інтервалу не може бути більшим за кінцеве.");
            return;
        }

        System.out.printf("%n--- Пацієнти з номером медкарти в інтервалі [%d; %d] ---%n", minCard, maxCard);
        boolean found = false;
        for (Patient patient : patients) {
            int cardNumber = patient.getMedicalCardNumber();
            if (cardNumber >= minCard && cardNumber <= maxCard) {
                System.out.println(patient);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Пацієнтів у заданому інтервалі не знайдено.");
        }
    }

    private static Integer readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.err.println("Помилка: \"" + line + "\" не є цілим числом.");
            return null;
        }
    }
}