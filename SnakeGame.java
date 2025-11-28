import java.util.Random;
import java.util.Scanner;

public class SnakeGame {
    // Game board dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 15;
    
    // Arrays to store snake body coordinates
    private static int[] snakeX = new int[WIDTH * HEIGHT]; // X coordinates of snake segments
    private static int[] snakeY = new int[WIDTH * HEIGHT]; // Y coordinates of snake segments
    private static int snakeLength = 3; // Initial snake length
    
    // Direction variables (dx, dy represent movement direction)
    private static int dx = 1;  // Moving right initially
    private static int dy = 0;  // Not moving vertically
    
    // Food and power-up positions
    private static int foodX, foodY;
    private static int powerUpX = -1, powerUpY = -1; // -1 means no power-up active
    
    // Game state variables
    private static int score = 0;
    private static boolean gameOver = false;
    private static boolean powerUpActive = false;
    private static int powerUpTimer = 0;
    private static final int POWER_UP_DURATION = 10; // Power-up lasts 10 moves
    
    // 2D array to represent the game board
    private static char[][] board = new char[HEIGHT][WIDTH];
    
    // Array of possible directions for user reference
    private static final String[] DIRECTIONS = {"UP (W)", "DOWN (S)", "LEFT (A)", "RIGHT (D)"};
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        initializeGame();
        
        System.out.println("=== SNAKE GAME ===");
        System.out.println("Controls: W=Up, S=Down, A=Left, D=Right");
        System.out.println("Food: @  |  Power-up: *  |  Snake: O");
        System.out.println("Power-ups give double points for 10 moves!");
        System.out.println("\nPress Enter to start...");
        scanner.nextLine();
        
        // Main game loop
        while (!gameOver) {
            clearScreen();
            updateBoard();
            displayBoard();
            displayScore();
            
            // Get input
            System.out.print("\nEnter direction (W/A/S/D): ");
            String input = scanner.nextLine().toUpperCase();
            
            // Condition to change direction based on input
            if (input.length() > 0) {
                changeDirection(input.charAt(0));
            }
            
            moveSnake();
            checkCollisions();
            checkFood();
            checkPowerUp();
            updatePowerUpTimer();
        }
        
        // Game over screen
        clearScreen();
        System.out.println("\n╔════════════════════════════╗");
        System.out.println("║       GAME OVER!          ║");
        System.out.println("╚════════════════════════════╝");
        System.out.println("\nFinal Score: " + score);
        System.out.println("Snake Length: " + snakeLength);
        
        scanner.close();
    }
    
    // Initialize game with starting positions
    private static void initializeGame() {
        // Loop to set initial snake position in the middle of board
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = WIDTH / 2 - i;
            snakeY[i] = HEIGHT / 2;
        }
        
        spawnFood();
        spawnPowerUp();
    }
    
    // Update the 2D board array with current game state
    private static void updateBoard() {
        // Loop through HEIGHT to initialize rows
        for (int i = 0; i < HEIGHT; i++) {
            // Loop through WIDTH to initialize columns
            for (int j = 0; j < WIDTH; j++) {
                board[i][j] = ' '; // Empty space
            }
        }
        
        // Place food on board using array indexing
        board[foodY][foodX] = '@';
        
        // Condition to check if power-up exists
        if (powerUpX != -1 && powerUpY != -1) {
            board[powerUpY][powerUpX] = '*';
        }
        
        // Loop through snake array to place snake body on board
        for (int i = 0; i < snakeLength; i++) {
            // Condition to check if coordinates are within bounds
            if (snakeY[i] >= 0 && snakeY[i] < HEIGHT && snakeX[i] >= 0 && snakeX[i] < WIDTH) {
                // Condition to differentiate head from body
                if (i == 0) {
                    board[snakeY[i]][snakeX[i]] = 'O'; // Head
                } else {
                    board[snakeY[i]][snakeX[i]] = 'o'; // Body
                }
            }
        }
    }
    
    // Display the board using loops
    private static void displayBoard() {
        // Top border
        System.out.print("┌");
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("─");
        }
        System.out.println("┐");
        
        // Loop through rows
        for (int i = 0; i < HEIGHT; i++) {
            System.out.print("│");
            // Loop through columns
            for (int j = 0; j < WIDTH; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println("│");
        }
        
        // Bottom border
        System.out.print("└");
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("─");
        }
        System.out.println("┘");
    }
    
    // Display score and power-up status
    private static void displayScore() {
        System.out.println("\n📊 Score: " + score + " | Length: " + snakeLength);
        
        // Condition to show power-up status
        if (powerUpActive) {
            System.out.println("⚡ POWER-UP ACTIVE! (" + powerUpTimer + " moves left) - Double Points!");
        }
    }
    
    // Move snake by updating array positions
    private static void moveSnake() {
        // Loop backwards through snake array to move body segments
        for (int i = snakeLength - 1; i > 0; i--) {
            snakeX[i] = snakeX[i - 1]; // Move segment to previous segment's position
            snakeY[i] = snakeY[i - 1];
        }
        
        // Move head in current direction
        snakeX[0] += dx;
        snakeY[0] += dy;
    }
    
    // Change direction based on input with conditions
    private static void changeDirection(char input) {
        // Conditions to prevent moving in opposite direction
        if (input == 'W' && dy != 1) {
            dx = 0;
            dy = -1; // Up
        } else if (input == 'S' && dy != -1) {
            dx = 0;
            dy = 1;  // Down
        } else if (input == 'A' && dx != 1) {
            dx = -1;
            dy = 0;  // Left
        } else if (input == 'D' && dx != -1) {
            dx = 1;
            dy = 0;  // Right
        }
    }
    
    // Check collisions using conditions
    private static void checkCollisions() {
        // Condition: Check wall collision
        if (snakeX[0] < 0 || snakeX[0] >= WIDTH || snakeY[0] < 0 || snakeY[0] >= HEIGHT) {
            gameOver = true;
            return;
        }
        
        // Condition: Check self collision using loop
        for (int i = 1; i < snakeLength; i++) {
            // Condition to compare head position with body segments
            if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) {
                gameOver = true;
                return;
            }
        }
    }
    
    // Check if snake ate food
    private static void checkFood() {
        // Condition to check if head coordinates match food coordinates
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            // Condition to determine points based on power-up status
            if (powerUpActive) {
                score += 20; // Double points
            } else {
                score += 10; // Normal points
            }
            
            snakeLength++; // Increase snake length (grows array usage)
            spawnFood();
            
            // Condition to randomly spawn power-up
            if (new Random().nextInt(3) == 0) { // 33% chance
                spawnPowerUp();
            }
        }
    }
    
    // Check if snake collected power-up
    private static void checkPowerUp() {
        // Condition to check if power-up exists and snake collected it
        if (powerUpX != -1 && powerUpY != -1 && snakeX[0] == powerUpX && snakeY[0] == powerUpY) {
            powerUpActive = true;
            powerUpTimer = POWER_UP_DURATION;
            score += 5; // Bonus points for collecting
            
            // Remove power-up from board
            powerUpX = -1;
            powerUpY = -1;
        }
    }
    
    // Update power-up timer
    private static void updatePowerUpTimer() {
        // Condition to check if power-up is active
        if (powerUpActive) {
            powerUpTimer--;
            // Condition to deactivate power-up when timer reaches 0
            if (powerUpTimer <= 0) {
                powerUpActive = false;
            }
        }
    }
    
    // Spawn food at random position using arrays
    private static void spawnFood() {
        Random random = new Random();
        boolean validPosition = false;
        
        // Loop until valid position is found
        while (!validPosition) {
            foodX = random.nextInt(WIDTH);
            foodY = random.nextInt(HEIGHT);
            
            validPosition = true;
            
            // Condition: Check if food spawns on snake using loop
            for (int i = 0; i < snakeLength; i++) {
                if (foodX == snakeX[i] && foodY == snakeY[i]) {
                    validPosition = false;
                    break;
                }
            }
        }
    }
    
    // Spawn power-up at random position
    private static void spawnPowerUp() {
        Random random = new Random();
        boolean validPosition = false;
        
        // Loop until valid position is found
        while (!validPosition) {
            powerUpX = random.nextInt(WIDTH);
            powerUpY = random.nextInt(HEIGHT);
            
            validPosition = true;
            
            // Condition: Check if power-up spawns on snake or food
            if (powerUpX == foodX && powerUpY == foodY) {
                validPosition = false;
                continue;
            }
            
            // Loop through snake to check collision
            for (int i = 0; i < snakeLength; i++) {
                if (powerUpX == snakeX[i] && powerUpY == snakeY[i]) {
                    validPosition = false;
                    break;
                }
            }
        }
    }
    
    // Clear screen (works in most terminals)
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
