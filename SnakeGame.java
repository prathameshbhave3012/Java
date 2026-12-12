import java.util.*;

public class SnakeGame {
    static int width = 20, height = 10;
    static int snakeX = width / 2, snakeY = height / 2;
    static int fruitX, fruitY;
    static int score = 0;
    static boolean gameOver = false;
    static LinkedList<int[]> snake = new LinkedList<>();
    static Random rand = new Random();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        spawnFruit();
        snake.add(new int[]{snakeX, snakeY});

        while (!gameOver) {
            printBoard();
            System.out.print("Move (W/A/S/D): ");
            char move = sc.next().toUpperCase().charAt(0);
            moveSnake(move);
        }
        System.out.println("Game Over! Final Score: " + score);
        sc.close();
    }

    static void spawnFruit() {
        fruitX = rand.nextInt(width);
        fruitY = rand.nextInt(height);
    }

    static void printBoard() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x == fruitX && y == fruitY) {
                    System.out.print("F ");
                } else if (isSnake(x, y)) {
                    System.out.print("O ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println("Score: " + score);
    }

    static boolean isSnake(int x, int y) {
        for (int[] part : snake) {
            if (part[0] == x && part[1] == y) return true;
        }
        return false;
    }

    static void moveSnake(char dir) {
        int newX = snakeX, newY = snakeY;
        switch (dir) {
            case 'W': newY--; break;
            case 'S': newY++; break;
            case 'A': newX--; break;
            case 'D': newX++; break;
            default: return;
        }

        // check collision
        if (newX < 0 || newX >= width || newY < 0 || newY >= height || isSnake(newX, newY)) {
            gameOver = true;
            return;
        }

        snakeX = newX;
        snakeY = newY;
        snake.addFirst(new int[]{snakeX, snakeY});

        if (snakeX == fruitX && snakeY == fruitY) {
            score++;
            spawnFruit();
        } else {
            snake.removeLast(); // move forward
        }
    }
}
