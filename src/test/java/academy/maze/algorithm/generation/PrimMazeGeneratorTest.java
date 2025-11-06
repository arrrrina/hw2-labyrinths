package academy.maze.algorithm.generation;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class PrimMazeGeneratorTest {
    private PrimMazeGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new PrimMazeGenerator();
    }

    @Test
    void testGenerateValidDimensions() {
        int width = 10;
        int height = 10;

        Maze maze = generator.generate(width, height);

        assertNotNull(maze);
        assertNotNull(maze.cells());
        assertEquals(height + 2, maze.cells().length); // +2 для границ
        assertEquals(width + 2, maze.cells()[0].length);
    }

    @Test
    void testGenerateWallsAndPath() {
        int width = 8;
        int height = 8;

        Maze maze = generator.generate(width, height);
        CellType[][] cells = maze.cells();

        assertEquals(CellType.PATH, maze.cells()[1][1]);

        for (int x = 0; x < cells[0].length; x++) {
            assertEquals(CellType.WALL, cells[0][x]);
            assertEquals(CellType.WALL, cells[cells.length - 1][x]);
        }

        for (CellType[] cell : cells) {
            assertEquals(CellType.WALL, cell[0]);
            assertEquals(CellType.WALL, cell[cells[0].length - 1]);
        }
    }

    @Test
    void testGenerateMazeHasPaths() {
        int width = 15;
        int height = 15;

        Maze maze = generator.generate(width, height);
        CellType[][] cells = maze.cells();

        long pathCount = Arrays.stream(cells)
            .flatMap(Arrays::stream)
            .filter(cell -> cell == CellType.PATH)
            .count();

        assertTrue(pathCount > 0);
        assertTrue(pathCount < cells.length * cells[0].length);
    }

    @Test
    void testGenerate_MinimumSize() {
        int width = 1;
        int height = 1;

        Maze maze = generator.generate(width, height);

        assertNotNull(maze);
        assertEquals(3, maze.cells().length);
        assertEquals(3, maze.cells()[0].length);
        assertEquals(CellType.PATH, maze.cells()[1][1]);
    }

    @Test
    void testGenerate_MultipleCallsProduceDifferentMazes() {
        int width = 10;
        int height = 10;

        Maze maze1 = generator.generate(width, height);
        Maze maze2 = generator.generate(width, height);

        assertFalse(Arrays.deepEquals(maze1.cells(), maze2.cells()));
    }
}
