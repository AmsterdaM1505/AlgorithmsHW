package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    private static final int MAX_UNITS_PER_TYPE = 11;
    private static final int FIELD_WIDTH = 3;
    private static final int FIELD_HEIGHT = 21;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        System.out.println("GeneratePresetImpl: Start generating army...");

        Army computerArmy = new Army();
        List<Unit> selectedUnits = new ArrayList<>();
        Set<String> occupiedCoords = new HashSet<>();
        Random random = new Random();

        int currentPoints = 0;

        unitList.sort((u1, u2) -> {
            double eff1 = efficiency(u1);
            double eff2 = efficiency(u2);
            return Double.compare(eff2, eff1);
        });

        for (Unit unitType : unitList) {
            int unitsAdded = 0;

            while (unitsAdded < MAX_UNITS_PER_TYPE &&
                    currentPoints + unitType.getCost() <= maxPoints) {

                int x;
                int y;
                do {
                    x = random.nextInt(FIELD_WIDTH);
                    y = random.nextInt(FIELD_HEIGHT);
                } while (occupiedCoords.contains(x + "," + y));

                occupiedCoords.add(x + "," + y);

                Unit newUnit = new Unit(
                        unitType.getName() + " " + unitsAdded,
                        unitType.getUnitType(),
                        unitType.getHealth(),
                        unitType.getBaseAttack(),
                        unitType.getCost(),
                        unitType.getAttackType(),
                        new HashMap<>(),
                        new HashMap<>(),
                        x,
                        y
                );

                newUnit.setProgram(unitType.getProgram());

                selectedUnits.add(newUnit);
                currentPoints += unitType.getCost();
                unitsAdded++;
            }
        }

        System.out.println("GeneratePresetImpl: Generated " + selectedUnits.size() + " units.");

        computerArmy.setUnits(selectedUnits);
        computerArmy.setPoints(currentPoints);

        return computerArmy;
    }

    private double efficiency(Unit unit) {
        return (double) unit.getBaseAttack() / unit.getCost()
                + (double) unit.getHealth() / unit.getCost();
    }
}
