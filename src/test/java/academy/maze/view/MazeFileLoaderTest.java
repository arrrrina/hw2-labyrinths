package academy.maze.view;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class MazeFileLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void testLoadMazeValidFile() throws IOException {
        File file = tempDir.resolve("test_maze.txt").toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("###\n");
            writer.write("# #\n");
            writer.write("###\n");
        }

        Maze maze = MazeFileLoader.loadMaze(file);

        assertNotNull(maze);
        CellType[][] cells = maze.cells();
        assertEquals(3, cells.length);
        assertEquals(3, cells[0].length);

        assertEquals(CellType.WALL, cells[0][0]);
        assertEquals(CellType.WALL, cells[0][1]);
        assertEquals(CellType.WALL, cells[0][2]);
        assertEquals(CellType.WALL, cells[1][0]);
        assertEquals(CellType.PATH, cells[1][1]);
        assertEquals(CellType.WALL, cells[1][2]);
        assertEquals(CellType.WALL, cells[2][0]);
        assertEquals(CellType.WALL, cells[2][1]);
        assertEquals(CellType.WALL, cells[2][2]);
    }

    @Test
    void testLoadMazeEmptyFile() throws IOException {
        File file = tempDir.resolve("empty.txt").toFile();
        try (FileWriter writer = new FileWriter(file)) {
        }
        IOException exception = assertThrows(IOException.class, () -> {
            MazeFileLoader.loadMaze(file);
        });
        assertEquals("Файл пуст", exception.getMessage());
    }

    @Test
    void testLoadMaze_FileNotFound() {
        File nonExistentFile = new File("non_existent_file.txt");

        assertThrows(IOException.class, () -> {
            MazeFileLoader.loadMaze(nonExistentFile);
        });
    }

}
