package lab05.task2.model;

public class FruitVegetable extends Vegetable {
    private final boolean hasSeedsToRemove;

    public FruitVegetable(String name, double weightGrams, double caloriesPer100g, boolean hasSeedsToRemove) {
        super(name, weightGrams, caloriesPer100g);
        this.hasSeedsToRemove = hasSeedsToRemove;
    }

    public boolean isHasSeedsToRemove() {
        return hasSeedsToRemove;
    }

    @Override
    public String getCategory() {
        return "Плодовий овоч";
    }

    @Override
    public String getPreparationStep() {
        return hasSeedsToRemove ? "Помити, видалити насіння й нарізати смужками" : "Помити та нарізати кубиками";
    }
}