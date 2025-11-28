# Snake Game - Learning Arrays, Loops, and Conditions

A console-based Snake game implementation in Java that demonstrates fundamental programming concepts: **Arrays**, **Loops**, and **Conditions**. This educational project includes score tracking and power-ups to make learning more engaging.

## 🎮 Game Features

- Classic Snake gameplay in the console
- Score tracking system
- Power-ups that double points for 10 moves
- Dynamic snake growth
- Collision detection (walls and self)

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any IDE (VS Code, IntelliJ IDEA, Eclipse) or terminal

### Running in VS Code
1. Open the `snake-game-java` folder in VS Code
2. Open `SnakeGame.java`
3. Click the "Run" button or press `F5`

### Running from Terminal
```bash
# Navigate to the project directory
cd snake-game-java

# Compile the Java file
javac SnakeGame.java

# Run the game
java SnakeGame
```

## 🎯 Game Controls

- **W** - Move Up
- **S** - Move Down
- **A** - Move Left
- **D** - Move Right

### Game Elements
- `O` - Snake head
- `o` - Snake body
- `@` - Food (10 points, 20 with power-up)
- `*` - Power-up (doubles points for 10 moves)

---

## 📚 Learning Concepts: How Arrays, Loops, and Conditions Work

This game is designed to teach you three fundamental programming concepts. Let's explore each one with examples from the code.

---

### 1️⃣ ARRAYS - Storing Multiple Related Values

Arrays are data structures that store multiple values of the same type in a single variable. Instead of creating separate variables like `snake1X`, `snake2X`, `snake3X`, we use an array.

#### **One-Dimensional Arrays (1D Arrays)**

**What is it?** A list of values stored in sequence, accessed by index (position).

**In the Game:**
```java
// Arrays to store snake body coordinates
private static int[] snakeX = new int[WIDTH * HEIGHT]; // X coordinates
private static int[] snakeY = new int[WIDTH * HEIGHT]; // Y coordinates
```

**Why use arrays here?**
- The snake can grow from 3 segments to 300 segments
- We don't know the final length beforehand
- Arrays let us store ALL segment positions in one structure

**How it works:**
```java
// Initialize snake starting position
for (int i = 0; i < snakeLength; i++) {
    snakeX[i] = WIDTH / 2 - i;  // snakeX[0]=10, snakeX[1]=9, snakeX[2]=8
    snakeY[i] = HEIGHT / 2;     // All segments at same Y initially
}
```

**Array Index Visualization:**
```
Index:    [0]   [1]   [2]   [3]   [4]  ...
snakeX:   [10]  [9]   [8]   [7]   [6]  ...  <- X positions
snakeY:   [7]   [7]   [7]   [7]   [7]  ...  <- Y positions

Position 0 = Head, Position 1,2,3... = Body segments
```

#### **Two-Dimensional Arrays (2D Arrays)**

**What is it?** An array of arrays - think of it as a grid or table with rows and columns.

**In the Game:**
```java
// 2D array representing the game board (15 rows × 20 columns)
private static char[][] board = new char[HEIGHT][WIDTH];
```

**Visual Representation:**
```
     [0] [1] [2] [3] [4] ... [19]  <- Column indices
[0]   ' ' ' ' ' ' ' ' ' '     ' '   <- Row 0
[1]   ' ' ' ' ' ' ' ' ' '     ' '   <- Row 1
[2]   ' ' ' ' '@' ' ' ' '     ' '   <- Food at [2][3]
[3]   ' ' ' ' 'O' 'o' 'o'     ' '   <- Snake at [3][2,3,4]
...
[14]  ' ' ' ' ' ' ' ' ' '     ' '   <- Row 14
```

**Accessing 2D Array Elements:**
```java
board[foodY][foodX] = '@';  // Place food at row=foodY, col=foodX
board[3][5] = 'O';           // Place snake head at row 3, column 5
```

#### **String Arrays**

```java
// Array of strings for game directions
private static final String[] DIRECTIONS = {"UP (W)", "DOWN (S)", "LEFT (A)", "RIGHT (D)"};
```

---

### 2️⃣ LOOPS - Repeating Actions Efficiently

Loops allow us to execute code multiple times without writing it repeatedly. The game uses three types of loops.

#### **FOR Loop - When You Know How Many Times to Loop**

**Syntax:**
```java
for (initialization; condition; increment) {
    // Code to repeat
}
```

**Example 1: Initializing the Snake**
```java
// Loop runs exactly 3 times (initial snake length)
for (int i = 0; i < snakeLength; i++) {
    snakeX[i] = WIDTH / 2 - i;
    snakeY[i] = HEIGHT / 2;
}

// Iteration breakdown:
// i=0: snakeX[0]=10, snakeY[0]=7  (head)
// i=1: snakeX[1]=9,  snakeY[1]=7  (body segment 1)
// i=2: snakeX[2]=8,  snakeY[2]=7  (body segment 2)
```

**Example 2: Moving the Snake Body**
```java
// Loop backwards through array to avoid overwriting data
for (int i = snakeLength - 1; i > 0; i--) {
    snakeX[i] = snakeX[i - 1];  // Move each segment to previous position
    snakeY[i] = snakeY[i - 1];
}

// If snake has 4 segments:
// i=3: snakeX[3] = snakeX[2]  (tail follows 3rd segment)
// i=2: snakeX[2] = snakeX[1]  (3rd segment follows 2nd)
// i=1: snakeX[1] = snakeX[0]  (2nd segment follows head)
// Head moves separately after this loop
```

**Example 3: Nested FOR Loops (2D Array Processing)**
```java
// Outer loop: iterate through rows
for (int i = 0; i < HEIGHT; i++) {
    // Inner loop: iterate through columns
    for (int j = 0; j < WIDTH; j++) {
        board[i][j] = ' ';  // Clear each cell
    }
}

// Total iterations = HEIGHT × WIDTH = 15 × 20 = 300 cells
```

**Nested Loop Visualization:**
```
i=0: j goes 0→19 (processes entire row 0)
i=1: j goes 0→19 (processes entire row 1)
i=2: j goes 0→19 (processes entire row 2)
...
i=14: j goes 0→19 (processes entire row 14)
```

#### **WHILE Loop - When You Don't Know How Many Iterations Needed**

**Syntax:**
```java
while (condition) {
    // Keep looping as long as condition is true
}
```

**Example 1: Main Game Loop**
```java
while (!gameOver) {
    clearScreen();
    updateBoard();
    displayBoard();
    displayScore();
    // ... get input and update game
}

// Runs indefinitely until gameOver becomes true (collision occurs)
```

**Example 2: Finding Valid Food Position**
```java
boolean validPosition = false;

while (!validPosition) {
    foodX = random.nextInt(WIDTH);
    foodY = random.nextInt(HEIGHT);
    
    validPosition = true;  // Assume valid
    
    // Check if food spawns on snake
    for (int i = 0; i < snakeLength; i++) {
        if (foodX == snakeX[i] && foodY == snakeY[i]) {
            validPosition = false;  // Invalid! Loop again
            break;
        }
    }
}

// Keeps generating random positions until one doesn't overlap with snake
```

---

### 3️⃣ CONDITIONS - Making Decisions

Conditions allow the program to make decisions and execute different code based on whether something is true or false.

#### **IF Statements - Simple Decision Making**

**Syntax:**
```java
if (condition) {
    // Execute if condition is true
}
```

**Example: Checking Food Collection**
```java
if (snakeX[0] == foodX && snakeY[0] == foodY) {
    // Snake head position matches food position
    score += 10;
    snakeLength++;
    spawnFood();
}
```

#### **IF-ELSE Statements - Two Alternative Paths**

**Example: Power-up Point System**
```java
if (powerUpActive) {
    score += 20;  // Double points when power-up is active
} else {
    score += 10;  // Normal points
}
```

#### **IF-ELSE IF-ELSE Chain - Multiple Alternatives**

**Example: Direction Control**
```java
if (input == 'W' && dy != 1) {
    dx = 0;
    dy = -1;  // Move up
} else if (input == 'S' && dy != -1) {
    dx = 0;
    dy = 1;   // Move down
} else if (input == 'A' && dx != 1) {
    dx = -1;
    dy = 0;   // Move left
} else if (input == 'D' && dx != -1) {
    dx = 1;
    dy = 0;   // Move right
}
```

**Why the extra conditions?** (`dy != 1`, `dx != 1`, etc.)
- Prevents snake from moving backward into itself
- If moving up (`dy = -1`), can't immediately move down (`dy = 1`)

#### **Nested Conditions - Conditions Inside Conditions**

**Example: Placing Snake on Board**
```java
for (int i = 0; i < snakeLength; i++) {
    // First condition: Check if coordinates are valid
    if (snakeY[i] >= 0 && snakeY[i] < HEIGHT && snakeX[i] >= 0 && snakeX[i] < WIDTH) {
        // Second condition: Differentiate head from body
        if (i == 0) {
            board[snakeY[i]][snakeX[i]] = 'O';  // Head
        } else {
            board[snakeY[i]][snakeX[i]] = 'o';  // Body
        }
    }
}
```

#### **Logical Operators in Conditions**

**AND Operator (`&&`)** - Both conditions must be true
```java
if (snakeX[0] == foodX && snakeY[0] == foodY) {
    // TRUE only if X coordinates match AND Y coordinates match
}
```

**OR Operator (`||`)** - At least one condition must be true
```java
if (snakeX[0] < 0 || snakeX[0] >= WIDTH || snakeY[0] < 0 || snakeY[0] >= HEIGHT) {
    gameOver = true;  // Hit any wall = game over
}
```

**NOT Operator (`!`)** - Reverses the condition
```java
while (!gameOver) {  // While NOT game over (while game is running)
    // Game loop
}
```

---

## 🔗 How Arrays, Loops, and Conditions Work Together

The game combines all three concepts constantly. Here's a complete example:

### **Collision Detection System**

```java
private static void checkCollisions() {
    // CONDITION 1: Check wall collision using OR logic
    if (snakeX[0] < 0 || snakeX[0] >= WIDTH || snakeY[0] < 0 || snakeY[0] >= HEIGHT) {
        gameOver = true;
        return;
    }
    
    // LOOP: Check each body segment
    for (int i = 1; i < snakeLength; i++) {
        // CONDITION 2: Check if head hits body segment
        if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) {
            gameOver = true;
            return;
        }
    }
}
```

**What's happening:**
1. **ARRAYS** store snake head position (`snakeX[0]`, `snakeY[0]`) and all body positions
2. **CONDITIONS** check if head is outside boundaries
3. **LOOP** iterates through body segment array (starting from index 1, not 0)
4. **CONDITIONS** inside loop compare head position with each body segment

---

## 🎓 Key Takeaways

### Why Arrays?
- ✅ Store multiple related values efficiently
- ✅ Dynamic data - snake can be any length
- ✅ Easy to iterate through with loops
- ✅ 2D arrays perfect for grid-based games

### Why Loops?
- ✅ Avoid repeating code hundreds of times
- ✅ Process entire arrays with just a few lines
- ✅ Create continuous game loop
- ✅ Nested loops handle 2D structures

### Why Conditions?
- ✅ Make intelligent decisions
- ✅ Handle user input
- ✅ Detect collisions
- ✅ Implement game rules and logic

---

## 🧪 Experiment and Learn

Try modifying these values to see how arrays work:

1. **Change board size:**
   ```java
   private static final int WIDTH = 30;   // Make board wider
   private static final int HEIGHT = 20;  // Make board taller
   ```

2. **Change initial snake length:**
   ```java
   private static int snakeLength = 5;  // Start with longer snake
   ```

3. **Add more power-up spawn chance:**
   ```java
   if (new Random().nextInt(2) == 0) {  // 50% chance instead of 33%
       spawnPowerUp();
   }
   ```

4. **Change power-up duration:**
   ```java
   private static final int POWER_UP_DURATION = 15;  // Lasts longer
   ```

---

## 📊 Code Statistics

- **Arrays Used:** 3 (snakeX, snakeY, board)
- **FOR Loops:** 10+
- **WHILE Loops:** 3
- **IF Conditions:** 20+
- **Total Lines:** ~310

---

## 🎯 Learning Path

1. **Beginner:** Understand how the snake moves using arrays
2. **Intermediate:** Study collision detection with loops + conditions
3. **Advanced:** Modify power-up system or add new features

---

## 🤝 Contributing

Feel free to fork this project and add your own features:
- Different power-up types
- Obstacles on the board
- Multiple difficulty levels
- High score tracking

---

## 📝 License

This project is created for educational purposes. Feel free to use and modify it for learning.

---

## 🌟 Happy Learning!

Understanding arrays, loops, and conditions is fundamental to programming. This game demonstrates how these concepts work together to create interactive applications. Keep experimenting and building! 🚀
