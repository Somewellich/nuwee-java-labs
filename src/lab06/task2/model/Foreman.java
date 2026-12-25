package lab06.task2.model;

public class Foreman implements Employee {
    private final String fullName;
    private final String siteName;
    private final int teamSize;
    private final double hourlyRate;
    private final int hoursWorked;
    private final double managementAllowance;

    public Foreman(
            String fullName,
            String siteName,
            int teamSize,
            double hourlyRate,
            int hoursWorked,
            double managementAllowance
    ) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("ПІБ бригадира не може бути порожнім.");
        }
        if (siteName == null || siteName.isBlank()) {
            throw new IllegalArgumentException("Назва дільниці не може бути порожньою.");
        }
        if (teamSize <= 0) {
            throw new IllegalArgumentException("Кількість робітників у бригаді має бути більше нуля.");
        }
        if (hourlyRate < 0 || hoursWorked < 0 || managementAllowance < 0) {
            throw new IllegalArgumentException("Ставка, години та надбавка не можуть бути від'ємними.");
        }
        this.fullName = fullName.trim();
        this.siteName = siteName.trim();
        this.teamSize = teamSize;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
        this.managementAllowance = managementAllowance;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public String getPosition() {
        return "Бригадир (" + siteName + ", бригада: " + teamSize + " осіб)";
    }

    @Override
    public void performWork() {
        System.out.println(
                fullName + " координує бригаду з " + teamSize + " осіб на об'єкті \""
                        + siteName + "\" (відпрацьовано годин: " + hoursWorked + ")."
        );
    }

    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked + managementAllowance;
    }

    public String getSiteName() {
        return siteName;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void conductSafetyBriefing() {
        System.out.println("  -> [Бригадир] " + fullName + " проводить інструктаж з техніки безпеки для " + teamSize + " працівників.");
    }
}