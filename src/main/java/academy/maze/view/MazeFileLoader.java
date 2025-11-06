package academy.maze.view;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MazeFileLoader {
    public static Maze loadMaze(File file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            List<String> lines = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

            if (lines.isEmpty()) {
                throw new IOException("Файл пуст");
            }

            int height = lines.size();
            int width = lines.get(0).length();
            CellType[][] cells = new CellType[height][width];

            for (int y = 0; y < height; y++) {
                String row = lines.get(y);
                if (row.length() != width) {
                    throw new IOException("Неравномерная ширина лабиринта в строке " + (y + 1));
                }

                for (int x = 0; x < width; x++) {
                    char c = row.charAt(x);
                    cells[y][x] = (c == '#') ? CellType.WALL : CellType.PATH;
                }
            }

            return new Maze(cells);
        }
    }
}
