package lab06.task2.model;

public class Engineer implements Employee {
    private final String fullName;
    private final String specialization;
    private final double baseSalary;
    private final int completedProjects;
    private final double bonusPerProject;

    public Engineer(
            String fullName,
            String specialization,
            double baseSalary,
            int completedProjects,
            double bonusPerProject
    ) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("ПІБ інженера не може бути порожнім.");
        }
        if (specialization == null || specialization.isBlank()) {
            throw new IllegalArgumentException("Спеціалізація не може бути порожньою.");
        }
        if (baseSalary < 0 || completedProjects < 0 || bonusPerProject < 0) {
            throw new IllegalArgumentException("Фінансові та кількісні показники не можуть бути від'ємними.");
        }
        this.fullName = fullName.trim();
        this.specialization = specialization.trim();
        this.baseSalary = baseSalary;
        this.completedProjects = completedProjects;
        this.bonusPerProject = bonusPerProject;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public String getPosition() {
        return "Інженер (" + specialization + ")";
    }

    @Override
    public void performWork() {
        System.out.println(
                fullName + " проєктує технічні рішення у напрямі \"" + specialization
                        + "\" (виконано проєктів за місяць: " + completedProjects + ")."
        );
    }

    @Override
    public double calculateMonthlySalary() {
        return baseSalary + completedProjects * bonusPerProject;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getCompletedProjects() {
        return completedProjects;
    }

    public void reviewTechnicalDocumentation() {
        System.out.println("  -> [Інженер] " + fullName + " проводить технічний аудит документації.");
    }
}