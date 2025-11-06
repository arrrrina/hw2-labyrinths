package academy.maze.algorithm.pathfinding;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class AStarMazeSolver implements Solver {
    @Override
    public Path solve(Maze maze, Point start, Point end) {
        if (!isValidPoint(maze, start)) {
            throw new IllegalArgumentException(
                "Start point " + start + " is invalid. ");
        }

        if (!isValidPoint(maze, end)) {
            throw new IllegalArgumentException(
                "End point " + end + " is invalid. ");
        }

        if (start.equals(end)) {
            return new Path(new Point[]{start});
        }

        Map<Point, Double> gCost = new HashMap<>();
        Map<Point, Double> fCost = new HashMap<>();
        Map<Point, Point> parent = new HashMap<>();

        Set<Point> closedSet = new HashSet<>();

        PriorityQueue<Point> openSet = new PriorityQueue<>(
            Comparator.comparingDouble(fCost::get)
        );

        gCost.put(start, 0.0);
        double startHCost = heuristic(start, end);
        fCost.put(start, startHCost);
        parent.put(start, null);

        openSet.add(start);

        while (!openSet.isEmpty()) {
            Point current = openSet.poll();

            if (current.equals(end)) {
                return new Path(reconstructPath(parent, current));
            }

            closedSet.add(current);

            for (Point neighbor : getNeighbors(maze, current)) {
                if (closedSet.contains(neighbor)) {
                    continue;
                }

                double tentativeGCost = gCost.get(current) + getMoveCost(current, neighbor);

                if (!gCost.containsKey(neighbor) || tentativeGCost < gCost.get(neighbor)) {
                    gCost.put(neighbor, tentativeGCost);
                    double neighborHCost = heuristic(neighbor, end);
                    fCost.put(neighbor, tentativeGCost + neighborHCost);
                    parent.put(neighbor, current);

                    if(!openSet.contains(neighbor)){
                        openSet.add(neighbor);
                    }

                }
            }
        }

        return new Path(new Point[0]);
    }

    private double heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    private double getMoveCost(Point from, Point to) {
        return 1.0;
    }

    private List<Point> getNeighbors(Maze maze, Point pos) {
        List<Point> neighbors = new ArrayList<>();

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int[] dir : directions) {
            Point neighbor = new Point(pos.x() + dir[0], pos.y() + dir[1]);

            if (isValidPoint(maze, neighbor) &&
                maze.cells()[neighbor.y()][neighbor.x()] == CellType.PATH) {
                neighbors.add(neighbor);
            }
        }

        return neighbors;
    }

    private boolean isValidPoint(Maze maze, Point point) {
        if (point.y() <= 0 || point.y() >= maze.cells().length || point.x() <= 0 || point.x() >= maze.cells()[0].length) {
            return false;
        }
        return maze.cells()[point.y()][point.x()] == CellType.PATH;
    }

    private Point[] reconstructPath(Map<Point, Point> parent, Point end) {
        List<Point> path = new ArrayList<>();
        Point current = end;

        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);
        return path.toArray(new Point[0]);
    }



}
