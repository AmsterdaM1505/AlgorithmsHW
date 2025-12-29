package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {

    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        List<Unit> playerUnits = playerArmy.getUnits();
        List<Unit> computerUnits = computerArmy.getUnits();

        while (hasAliveUnits(playerUnits) && hasAliveUnits(computerUnits)) {

            List<Unit> turnQueue = new ArrayList<>();
            turnQueue.addAll(playerUnits);
            turnQueue.addAll(computerUnits);

            turnQueue.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

            for (Unit unit : turnQueue) {
                if (!unit.isAlive()) {
                    continue;
                }

                Unit target = unit.getProgram().attack();

                if (printBattleLog != null) {
                    printBattleLog.printBattleLog(unit, target);
                }

                if (!hasAliveUnits(playerUnits) || !hasAliveUnits(computerUnits)) {
                    return;
                }
            }
        }
    }

    private boolean hasAliveUnits(List<Unit> units) {
        for (Unit unit : units) {
            if (unit.isAlive()) {
                return true;
            }
        }
        return false;
    }
}
