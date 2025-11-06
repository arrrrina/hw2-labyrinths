package academy.maze.view;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MazeRendererTest {

    @Test
    void testCreateMazeGrid() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);

        char[][] grid = MazeRenderer.createMazeGrid(maze, null);

        assertNotNull(grid);
        assertEquals(3, grid.length);
        assertEquals(3, grid[0].length);

        assertEquals('#', grid[0][0]);
        assertEquals('#', grid[0][1]);
        assertEquals('#', grid[0][2]);
        assertEquals('#', grid[1][0]);
        assertEquals(' ', grid[1][1]);
        assertEquals('#', grid[1][2]);
        assertEquals('#', grid[2][0]);
        assertEquals('#', grid[2][1]);
        assertEquals('#', grid[2][2]);
    }

    @Test
    void testCreateMazeGridWithPath() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        Point[] pathPoints = {
            new Point(1, 1),
            new Point(2, 1),
            new Point(2, 2),
            new Point(1, 2)
        };
        Path path = new Path(pathPoints);

        char[][] grid = MazeRenderer.createMazeGrid(maze, path);

        assertNotNull(grid);

        assertEquals('O', grid[1][1]);
        assertEquals('.', grid[1][2]);
        assertEquals('.', grid[2][2]);
        assertEquals('X', grid[2][1]);
        assertEquals('#', grid[0][0]);
        assertEquals('#', grid[3][3]);
    }

}
