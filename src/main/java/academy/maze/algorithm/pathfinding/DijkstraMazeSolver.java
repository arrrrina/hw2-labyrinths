package academy.maze.algorithm.pathfinding;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class DijkstraMazeSolver implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        int height = maze.cells().length;
        int width = maze.cells()[0].length;

        if (!isValidPoint(maze, start)) {
            throw new IllegalArgumentException(
                "Start point " + start + " is invalid. ");
        }

        if (!isValidPoint(maze, end)) {
            throw new IllegalArgumentException(
                "End point " + end + " is invalid. ");
        }


        int[][] distances = new int[height][width];
        for (int i = 0; i < height; i++) {
            Arrays.fill(distances[i], Integer.MAX_VALUE);
        }
        distances[start.y()][start.x()] = 0;

        Point[][] previous = new Point[height][width];

        PriorityQueue<Point> queue = new PriorityQueue<>(
            Comparator.comparingInt(p -> distances[p.y()][p.x()])
        );
        queue.add(start);

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!queue.isEmpty()) {
            Point current = queue.poll();

            if (current.equals(end)) {
                return new Path(reconstructPath(previous, end));
            }

            for (int[] dir : directions) {
                Point neighbor = new Point(current.x() + dir[1], current.y() + dir[0]);

                if (!isValidPoint(maze, neighbor)) {
                    continue;
                }

                int newDistance = distances[current.y()][current.x()] + 1;

                if (newDistance < distances[neighbor.y()][neighbor.x()]) {
                    distances[neighbor.y()][neighbor.x()] = newDistance;
                    previous[neighbor.y()][neighbor.x()] = current;
                    queue.add(neighbor);
                }
            }
        }

        return new Path(new Point[0]);
    }

    private boolean isValidPoint(Maze maze, Point point) {
        if (point.y() <= 0 || point.y() >= maze.cells().length || point.x() <= 0 || point.x() >= maze.cells()[0].length) {
            return false;
        }
        return maze.cells()[point.y()][point.x()] == CellType.PATH;
    }

    private Point[] reconstructPath(Point[][] previous, Point end) {
        List<Point> path = new ArrayList<>();
        Point current = end;

        while (current != null) {
            path.add(current);
            current = previous[current.y()][current.x()];
        }

        Collections.reverse(path);
        return path.toArray(new Point[0]);
    }
}
