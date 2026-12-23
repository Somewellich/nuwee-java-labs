package lab05.task1;

import lab05.task1.model.City;
import lab05.task1.model.Country;
import lab05.task1.model.District;
import lab05.task1.model.Region;

import java.util.List;

public class StateApp {
    public static void main(String[] args) {
        City kyiv = new City("Київ", 2952301, 839.0);
        City boryspil = new City("Бориспіль", 63674, 37.01);
        City brovary = new City("Бровари", 109473, 34.0);

        City rivne = new City("Рівне", 243873, 63.0);
        City kostopil = new City("Костопіль", 31060, 15.99);
        City dubno = new City("Дубно", 37257, 27.0);

        City lviv = new City("Львів", 717273, 148.95);
        City drohobych = new City("Дрогобич", 74610, 44.5);

        District boryspilDistrict = new District("Бориспільський район", 3873.2, List.of(boryspil));
        District brovaryDistrict = new District("Броварський район", 2888.2, List.of(brovary));
        Region kyivRegion = new Region("Київська область", kyiv, List.of(boryspilDistrict, brovaryDistrict));

        District rivneDistrict = new District("Рівненський район", 7218.0, List.of(rivne, kostopil));
        District dubnoDistrict = new District("Дубенський район", 3294.6, List.of(dubno));
        Region rivneRegion = new Region("Рівненська область", rivne, List.of(rivneDistrict, dubnoDistrict));

        District lvivDistrict = new District("Львівський район", 4976.2, List.of(lviv));
        District drohobychDistrict = new District("Дрогобицький район", 1493.4, List.of(drohobych));
        Region lvivRegion = new Region("Львівська область", lviv, List.of(lvivDistrict, drohobychDistrict));

        Country ukraine = new Country("Україна", kyiv, List.of(kyivRegion, rivneRegion, lvivRegion));

        System.out.println("=== Інформація про державу ===");
        System.out.println(ukraine);
        ukraine.printCapital();
        ukraine.printRegionCount();
        ukraine.printTotalArea();
        ukraine.printRegionalCenters();

        // Перевірка коректної роботи equals() та hashCode()
        City rivneCopy = new City("Рівне", 243873, 63.0);
        System.out.println("\n=== Перевірка equals() і hashCode() ===");
        System.out.println("rivne.equals(rivneCopy): " + rivne.equals(rivneCopy));
        System.out.println("rivne.hashCode() == rivneCopy.hashCode(): " + (rivne.hashCode() == rivneCopy.hashCode()));
    }
}