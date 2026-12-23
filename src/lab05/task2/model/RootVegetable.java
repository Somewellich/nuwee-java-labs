package lab05.task2.model;

public class RootVegetable extends Vegetable {
    private final boolean requiresPeeling;

    public RootVegetable(String name, double weightGrams, double caloriesPer100g, boolean requiresPeeling) {
        super(name, weightGrams, caloriesPer100g);
        this.requiresPeeling = requiresPeeling;
    }

    public boolean isRequiresPeeling() {
        return requiresPeeling;
    }

    @Override
    public String getCategory() {
        return "Коренеплід";
    }

    @Override
    public String getPreparationStep() {
        return requiresPeeling ? "Помити, очистити від шкірки та натерти" : "Ретельно вимити щіткою та нарізати";
    }
}