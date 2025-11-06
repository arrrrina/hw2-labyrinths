package academy.maze.algorithm.generation;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class PrimMazeGenerator implements Generator {
    private final Random random;

    public PrimMazeGenerator() {
        this.random = new Random();
    }

    @Override
    public Maze generate(int width, int height) {
        int gridWidth = width + 2;
        int gridHeight = height + 2;

        CellType[][] grid = new CellType[gridHeight][gridWidth];
        for (int i = 0; i < gridHeight; i++) {
            Arrays.fill(grid[i], CellType.WALL);
        }

        Maze maze = new Maze(grid);
        Set<Point> visited = new HashSet<>();

        List<Point> frontierWalls = new ArrayList<>();

        Point start = new Point(1, 1);
        visited.add(start);
        maze.cells()[start.y()][start.x()] = CellType.PATH;

        addNeighborWalls(maze, start, frontierWalls);

        while (!frontierWalls.isEmpty()) {
            Point wallPos = frontierWalls.remove(random.nextInt(frontierWalls.size()));

            List<Point> adjacentCells = getAdjacentCells(wallPos);

            Point visitedCell = null;
            Point unvisitedCell = null;

            for (Point cell : adjacentCells) {
                if (isValidInternalCell(maze, cell)) {
                    if (visited.contains(cell)) {
                        visitedCell = cell;
                    } else if (maze.cells()[cell.y()][cell.x()] == CellType.WALL) {
                        unvisitedCell = cell;
                    }
                }
            }

            if (visitedCell != null && unvisitedCell != null) {
                maze.cells()[wallPos.y()][wallPos.x()] = CellType.PATH;

                visited.add(unvisitedCell);
                maze.cells()[unvisitedCell.y()][unvisitedCell.x()] = CellType.PATH;

                addNeighborWalls(maze, unvisitedCell, frontierWalls);
            }
        }
        return maze;
    }
    private void addNeighborWalls(Maze maze, Point cell, List<Point> frontierWalls) {
        int[][] directions = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}};

        for (int[] dir : directions) {
            Point wallPos = new Point(cell.x() + dir[0]/2, cell.y() + dir[1]/2);
            Point neighborCell = new Point(cell.x() + dir[0], cell.y() + dir[1]);

            if (isValidInternalCell(maze, neighborCell) &&
                !frontierWalls.contains(wallPos)) {
                frontierWalls.add(wallPos);
            }
        }
    }

    private List<Point> getAdjacentCells(Point wallPos) {
        List<Point> cells = new ArrayList<>();

        cells.add(new Point(wallPos.x() - 1, wallPos.y()));
        cells.add(new Point(wallPos.x() + 1, wallPos.y()));

        cells.add(new Point(wallPos.x(), wallPos.y() - 1));
        cells.add(new Point(wallPos.x(), wallPos.y() + 1));

        return cells;
    }

    private boolean isValidInternalCell(Maze maze, Point pos) {
        return pos.x() > 0 && pos.x() < maze.cells()[0].length - 1 &&
            pos.y() > 0 && pos.y() < maze.cells().length - 1;
    }
}
