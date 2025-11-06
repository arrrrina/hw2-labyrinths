package academy;

import academy.maze.algorithm.generation.DFSMazeGenerator;
import academy.maze.algorithm.generation.PrimMazeGenerator;
import academy.maze.algorithm.pathfinding.AStarMazeSolver;
import academy.maze.algorithm.pathfinding.DijkstraMazeSolver;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.view.MazeDisplay;
import academy.maze.view.MazeFileLoader;
import academy.maze.view.MazeFileSaver;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "Application Example", version = "Example 1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    @Option(
        names = {"generate"},
        description = "Генерация лабиринта")
    private boolean generate;

    @Option(
        names = {"--algorithm"},
        description = "Алгоритм генерации: dfs, prim. Или алгоритм для решения: astar, dijkstra")
    private String algorithm;

    @Option(
        names = {"--width"},
        description = "Ширина лабиринта")
    private Integer width;

    @Option(
        names = {"--height"},
        description = "Высота лабиринта")
    private Integer height;

    @Option(
        names = {"--output"},
        description = "Файл для сохранения лабиринта или лабиринта с решением")
    private File outputFile;


    @Option(
        names = {"solve"},
        description = "Решение лабиринта")
    private boolean solve;


    @Option(
        names = {"--file"},
        description = "Файл с лабиринтом")
    private File mazeFile;

    @Option(
        names = {"--start"},
        description = "Начальная точка (формат: x,y)")
    private String startPoint;

    @Option(
        names = {"--end"},
        description = "Конечная точка (формат: x,y)")
    private String endPoint;

    @Option(
            names = {"-s", "--font-size"},
            description = "Font size")
    int fontSize;

    @Parameters(
            paramLabel = "<word>",
            defaultValue = "Hello, picocli",
            description = "Words to be translated into ASCII art.")
    private String[] words;

    @Option(
            names = {"-c", "--config"},
            description = "Path to JSON config file")
    private File configPath;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);

    }

    @Override
    public void run() {
        var config = loadConfig();
        LOGGER.atInfo().addKeyValue("config", config).log("Config content");

        try {
            if (generate) {
                generateMaze();
            }
            else if (solve) {
                solveMaze();
            }
            else {
                System.out.println("Используйте команды:");
                System.out.println("Для подробной справки: --help");
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private void generateMaze() {
        if (algorithm == null || width == null || height == null) {
            throw new IllegalArgumentException("Для генерации укажите: --algorithm, --width, --height");
        }

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Ширина и высота должны быть положительными");
        }

        Maze maze = switch (algorithm.toLowerCase()) {
            case "dfs" -> new DFSMazeGenerator().generate(width, height);
            case "prim" -> new PrimMazeGenerator().generate(width, height);
            default -> throw new IllegalArgumentException("Неизвестный алгоритм: " + algorithm);
        };

        if (outputFile != null) {
            MazeFileSaver.saveMaze(maze, outputFile.getPath());
            MazeDisplay.printMaze(maze);
            System.out.println("Лабиринт сохранен в: " + outputFile.getPath());
        } else {
            System.out.println("Сгенерированный лабиринт:");
            MazeDisplay.printMaze(maze);
        }
    }

    private void solveMaze() {

        if (startPoint == null || endPoint == null) {
            throw new IllegalArgumentException("Для решения укажите: --start, --end");
        }

        if (!mazeFile.exists()) {
            throw new IllegalArgumentException("Файл не найден: " + mazeFile.getPath());
        }

        try {
            Maze maze = MazeFileLoader.loadMaze(mazeFile);
            Point start = parsePoint(startPoint);
            Point end = parsePoint(endPoint);

            Path solution = switch (algorithm.toLowerCase()) {
                case "astar" -> new AStarMazeSolver().solve(maze, start, end);
                case "dijkstra" -> new DijkstraMazeSolver().solve(maze, start, end);
                default -> throw new IllegalArgumentException("Неизвестный алгоритм решения: " + algorithm);
            };

            if (solution.points().length == 0) {
                System.out.println("Путь не найден!");
                return;
            }

            if (outputFile != null) {
                MazeFileSaver.saveMazeWithPath(maze, solution, outputFile.getPath());
                MazeDisplay.printMazeWithPath(maze, solution);
                System.out.println("Решение сохранено в: " + outputFile.getPath());
            } else {
                System.out.println("Решение лабиринта:");
                MazeDisplay.printMazeWithPath(maze, solution);
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private Point parsePoint(String pointStr) {
        try {
            String[] parts = pointStr.split(",");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Неверный формат точки. Используйте: x,y");
            }
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Координаты должны быть числами");
        }
    }

    private AppConfig loadConfig() {
        // fill with cli options
        if (configPath == null) return new AppConfig(fontSize, words);

        // use config file if provided
        try {
            return YAML_READER.readValue(configPath, AppConfig.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
