package academy.maze.algorithm.generation;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DFSMazeGenerator implements Generator {

    private final Random random;

    public DFSMazeGenerator() {
        this.random = new Random();
    }

    @Override
    public Maze generate(int width, int height) {
        int actualWidth = width + 2;
        int actualHeight = height + 2;

        CellType[][] cells = new CellType[actualHeight][actualWidth];
        for (int i = 0; i < actualHeight; i++) {
            Arrays.fill(cells[i], CellType.WALL);
        }
        Maze maze = new Maze(cells);
        generateDFS(maze, new Point(1, 1));
        return maze;
    }

    private void generateDFS(Maze maze, Point current){
        maze.cells()[current.y()][current.x()] = CellType.PATH;
        List<Direction> directions = getShuffledDirections();

        for (Direction dir : directions) {
            Point neighbor = new Point(
                current.x() + 2 * dir.xDelta,
                current.y() + 2 * dir.yDelta
            );

            if (isValidNeighbor(maze, neighbor)) {
                Point wallBetween = new Point(
                    current.x() + dir.xDelta,
                    current.y() + dir.yDelta
                );
                maze.cells()[wallBetween.y()][wallBetween.x()] = CellType.PATH;

                generateDFS(maze, neighbor);
            }
        }
    }

    private boolean isValidNeighbor(Maze maze, Point pos) {
        return pos.x() > 0 && pos.x() < maze.cells()[0].length - 1 &&
            pos.y() > 0 && pos.y() < maze.cells().length - 1 &&
            maze.cells()[pos.y()][pos.x()] == CellType.WALL;
    }

    private List<Direction> getShuffledDirections() {
        List<Direction> directions = new ArrayList<>(List.of(
            new Direction(-1, 0),
            new Direction(1, 0),
            new Direction(0, 1),
            new Direction(0, -1)
        ));

        Collections.shuffle(directions, random);
        return directions;
    }

    private record Direction(int xDelta, int yDelta) {}
}
