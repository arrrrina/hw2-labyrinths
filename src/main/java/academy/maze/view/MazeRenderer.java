package academy.maze.view;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;

public class MazeRenderer {
    public static char[][] createMazeGrid(Maze maze, Path path) {
        char[][] grid = new char[maze.cells().length][maze.cells()[0].length];

        for (int i = 0; i < maze.cells().length; i++) {
            for (int j = 0; j < maze.cells()[0].length; j++) {
                switch (maze.cells()[i][j]) {
                    case WALL -> grid[i][j] = '#';
                    case PATH -> grid[i][j] = ' ';
                }
            }
        }

        if (path != null) {
            for (int i = 1; i < path.points().length - 1; i++) {
                grid[path.points()[i].y()][path.points()[i].x()] = '.';
            }

            grid[path.points()[0].y()][path.points()[0].x()] = 'O';
            grid[path.points()[path.points().length - 1].y()][path.points()[path.points().length - 1].x()] = 'X';
        }

        return grid;
    }
}
