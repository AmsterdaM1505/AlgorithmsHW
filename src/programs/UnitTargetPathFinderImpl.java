package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.*;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    private static final int[][] DIRECTIONS = {
            { 0,  1}, { 0, -1}, { 1,  0}, {-1,  0},
            { 1,  1}, { 1, -1}, {-1,  1}, {-1, -1}
    };

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        Set<String> occupiedCells = new HashSet<>();

        for (Unit unit : existingUnitList) {
            if (unit.isAlive() && unit != attackUnit && unit != targetUnit) {
                occupiedCells.add(unit.getxCoordinate() + "," + unit.getyCoordinate());
            }
        }

        Edge start = new Edge(attackUnit.getxCoordinate(), attackUnit.getyCoordinate());

        Queue<Edge> queue = new LinkedList<>();
        queue.add(start);

        Map<Edge, Edge> parentMap = new HashMap<>();
        parentMap.put(start, null);

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        visited[start.getX()][start.getY()] = true;

        Edge end = null;

        while (!queue.isEmpty()) {
            Edge current = queue.poll();

            if (current.getX() == targetUnit.getxCoordinate() &&
                    current.getY() == targetUnit.getyCoordinate()) {
                end = current;
                break;
            }

            for (int[] dir : DIRECTIONS) {
                int nx = current.getX() + dir[0];
                int ny = current.getY() + dir[1];

                if (!isValid(nx, ny) || visited[nx][ny]) {
                    continue;
                }

                if (occupiedCells.contains(nx + "," + ny)) {
                    continue;
                }

                Edge next = new Edge(nx, ny);
                visited[nx][ny] = true;
                parentMap.put(next, current);
                queue.add(next);
            }
        }

        List<Edge> path = new ArrayList<>();
        if (end != null) {
            for (Edge cur = end; cur != null; cur = parentMap.get(cur)) {
                path.add(cur);
            }

            Collections.reverse(path);

            if (!path.isEmpty() &&
                    path.get(0).getX() == attackUnit.getxCoordinate() &&
                    path.get(0).getY() == attackUnit.getyCoordinate()) {
                path.remove(0);
            }
        }

        return path;
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }
}
