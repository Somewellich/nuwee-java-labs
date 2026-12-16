package lab04;

public class Patient {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String address;
    private String phone;
    private int medicalCardNumber;
    private String diagnosis;

    // 1. Конструктор без параметрів (default constructor)
    public Patient() {
    }

    // 2. Скорочений конструктор (обов'язкові медичні дані)
    public Patient(int id, String lastName, String firstName, int medicalCardNumber, String diagnosis) {
        this(id, lastName, firstName, "Не вказано", "Не вказано", "Не вказано", medicalCardNumber, diagnosis);
    }

    // 3. Повний конструктор — ініціалізація через сеттери гарантує валідацію
    public Patient(
            int id,
            String lastName,
            String firstName,
            String middleName,
            String address,
            String phone,
            int medicalCardNumber,
            String diagnosis
    ) {
        setId(id);
        setLastName(lastName);
        setFirstName(firstName);
        setMiddleName(middleName);
        setAddress(address);
        setPhone(phone);
        setMedicalCardNumber(medicalCardNumber);
        setDiagnosis(diagnosis);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID пацієнта має бути додатним числом.");
        }
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = validateText(lastName, "Прізвище");
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = validateText(firstName, "Ім'я");
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = validateText(middleName, "По батькові");
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = validateText(address, "Адреса");
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = validateText(phone, "Телефон");
    }

    public int getMedicalCardNumber() {
        return medicalCardNumber;
    }

    public void setMedicalCardNumber(int medicalCardNumber) {
        if (medicalCardNumber <= 0) {
            throw new IllegalArgumentException("Номер медичної карти має бути додатним числом.");
        }
        this.medicalCardNumber = medicalCardNumber;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = validateText(diagnosis, "Діагноз");
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Поле '" + fieldName + "' не може бути порожнім.");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return String.format(
                "Patient{id=%d, ПІБ='%s %s %s', адреса='%s', телефон='%s', медкарта=%d, діагноз='%s'}",
                id, lastName, firstName, middleName, address, phone, medicalCardNumber, diagnosis
        );
    }
}