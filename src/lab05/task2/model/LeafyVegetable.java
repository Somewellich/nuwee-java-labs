package lab05.task2.model;

public class LeafyVegetable extends Vegetable {
    private final boolean crispLeaves;

    public LeafyVegetable(String name, double weightGrams, double caloriesPer100g, boolean crispLeaves) {
        super(name, weightGrams, caloriesPer100g);
        this.crispLeaves = crispLeaves;
    }

    public boolean isCrispLeaves() {
        return crispLeaves;
    }

    @Override
    public String getCategory() {
        return "Листовий овоч";
    }

    @Override
    public String getPreparationStep() {
        return crispLeaves ? "Промити, обсушити й порвати руками" : "Промити у холодній воді та дрібно нашаткувати";
    }
}