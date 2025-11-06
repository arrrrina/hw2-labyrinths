package academy.maze.view;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;
import java.io.BufferedReader;
import java.io.FileReader;

class MazeFileSaverTest {
    @TempDir
    Path tempDir;

    @Test
    void testSaveMaze() throws IOException {
        CellType[][] cells = {
            {CellType.WALL, CellType.WALL, CellType.WALL},
            {CellType.WALL, CellType.PATH, CellType.WALL},
            {CellType.WALL, CellType.WALL, CellType.WALL}
        };
        Maze maze = new Maze(cells);
        File file = tempDir.resolve("saved_maze.txt").toFile();

        MazeFileSaver.saveMaze(maze, file.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            assertEquals("###", reader.readLine());
            assertEquals("# #", reader.readLine());
            assertEquals("###", reader.readLine());
            assertNull(reader.readLine());
        }
    }

    @Test
    void testSaveMaze_EmptyMaze() throws IOException {
        CellType[][] cells = {
            {CellType.PATH, CellType.PATH},
            {CellType.PATH, CellType.PATH}
        };
        Maze maze = new Maze(cells);
        File file = tempDir.resolve("empty_maze.txt").toFile();
        MazeFileSaver.saveMaze(maze, file.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            assertEquals("  ", reader.readLine());
            assertEquals("  ", reader.readLine());
        }
    }
}
