package academy.maze.view;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.Arrays;
import static academy.maze.dto.CellType.WALL;

public class MazeDisplay {
    public static void printMazeWithPath(Maze maze, Path path) {
        char[][] grid = MazeRenderer.createMazeGrid(maze, path);
        for (char[] row : grid) {
            for (char cell : row) {
                System.out.print(cell);
            }
            System.out.println();
        }
    }

    public static void printMaze(Maze maze) {
        char[][] grid = MazeRenderer.createMazeGrid(maze, null);
        for (char[] row : grid) {
            for (char cell : row) {
                System.out.print(cell);
            }
            System.out.println();
        }
    }

}
