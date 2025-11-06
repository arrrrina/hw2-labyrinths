package academy.maze.algorithm.pathfinding;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AStarMazeSolverTest {

    private AStarMazeSolver solver;

    private CellType[][] createTestMaze() {
        return new CellType[][] {
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL}
        };
    }

    @BeforeEach
    void setUp() {
        solver = new AStarMazeSolver();
    }

    @Test
    void testSolveStraightPath() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        Point start = new Point(1, 1);
        Point end = new Point(2, 2);

        Path path = solver.solve(maze, start, end);

        assertNotNull(path);
        assertTrue(path.points().length > 0);
        assertEquals(start, path.points()[0]);
        assertEquals(end, path.points()[path.points().length - 1]);
    }

    @Test
    void testSolveStartEqualsEnd() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        Point point = new Point(1, 1);

        Path path = solver.solve(maze, point, point);

        assertNotNull(path);
        assertEquals(1, path.points().length);
        assertEquals(point, path.points()[0]);
    }

    @Test
    void testSolveInvalidStartPoint() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH}
        };
        Maze maze = new Maze(cells);
        Point invalidStart = new Point(0, 0);
        Point validEnd = new Point(1, 1);
        assertThrows(IllegalArgumentException.class, () -> {
            solver.solve(maze, invalidStart, validEnd);
        });
    }

    @Test
    void testSolveInvalidEndPoint() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH}
        };
        Maze maze = new Maze(cells);
        Point validStart = new Point(1, 1);
        Point invalidEnd = new Point(0, 0);
        assertThrows(IllegalArgumentException.class, () -> {
            solver.solve(maze, validStart, invalidEnd);
        });
    }

    @Test
    void testSolveOutOfBoundsPoints() {
        CellType[][] cells = {
            {CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        Point start = new Point(1, 0);
        Point outOfBoundsEnd = new Point(5, 5);

        assertThrows(IllegalArgumentException.class, () -> {
            solver.solve(maze, start, outOfBoundsEnd);
        });
    }

    @Test
    void testSolve_NoPathExists() {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        Point start = new Point(1, 1);
        Point end = new Point(2, 2);
        Path path = solver.solve(maze, start, end);

        assertNotNull(path);
        assertEquals(0, path.points().length);
    }

    @Test
    void testSolveFindsRightPath() {
        CellType[][] cells = createTestMaze();
        Maze maze = new Maze(cells);
        Point start = new Point(1, 1);
        Point end = new Point(3, 3);

        Path path = solver.solve(maze, start, end);

        assertNotNull(path);
        assertTrue(path.points().length > 0);
        assertTrue(path.points().length <= 5);
    }

    @Test
    void testSolveFindsShortestPath() {
        CellType[][] cells = createTestMaze();
        Maze maze = new Maze(cells);
        Point start = new Point(1, 1);
        Point end = new Point(2, 3);

        Path path = solver.solve(maze, start, end);

        assertNotNull(path);
        assertEquals(4, path.points().length);
    }

}
