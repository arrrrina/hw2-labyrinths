package academy.maze.view;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MazeFileSaver {
    public static void saveMazeWithPath(Maze maze, Path path, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            char[][] grid = MazeRenderer.createMazeGrid(maze, path);

            for (char[] row : grid) {
                for (char cell : row) {
                    writer.write(cell);
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }

    public static void saveMaze(Maze maze, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            char[][] grid = MazeRenderer.createMazeGrid(maze, null);

            for (char[] row : grid) {
                for (char cell : row) {
                    writer.write(cell);
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }

}
