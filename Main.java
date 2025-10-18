import acm.program.ConsoleProgram;
import acm.util.RandomGenerator;

/*
    Authour: Arsenii Hrokh
    The task was to build a game that will provide an opportunity to play Roll Dice game for two players
    The number of dice that each player throws is determined at the beginning of the game. The number of sides of the cube is also set at the beginning of the game.
    And of course, with winner determination at the end of the game.
 */

public class Main extends ConsoleProgram {
    private RandomGenerator randomGenerator = RandomGenerator.getInstance();
    private int playerOneFlips = 1;
    private int playerTwoFlips = 1;
    private int dicesAmount;
    private int sidesAmount;
    public void run() {
        println("Welcome to Roll Dice game" + "\n");
        while (true) { // main game loop
            startGame();
            displayMenu();
            int option = getUserOption();
            if (option == 0) {
                println("Thank you for playing, bye");
                break;
            }
            else if (option == 1) {
                firstOptionGame();
            }
            else secondOptionGame();
        }
    }

    private void startGame() { // this method is responsible for dicesAmount and sidesAmount initialization
        print("Enter the amount of dices: ");
        dicesAmount = readInt();
        print("Enter the the amount of sides for both dices: ");
        sidesAmount = readInt();
        while (dicesAmount <= 0) {
            print("Enter positive value for dices amount: ");
            dicesAmount = readInt();
        }
        while (sidesAmount <= 0) {
            print("Enter positive value for sides amount: ");
            sidesAmount = readInt();
        }
    }

    private void displayMenu() { // this method is responsible for displaying menu
        println("#########################################");
        print("Enter 1 (a fixed amount of flips entered by you)" + "\n" + "Enter 2 (asks to continue after each flip)" + "\n" + "Enter 0 (exit)" + "\n");
        println("#########################################");
    }
    private int getUserOption() { // this method is responsible for getting user input in the main game loop
        print("Enter your option: ");
        int option = readInt();
        while (option != 1 && option != 2 && option != 0) {
            print("Enter a correct option: ");
            option = readInt();
        }
        return option;
    }

    private void firstOptionGame() { // this method is responsible for the logic required for the first game scenario
        boolean continueGame = true;
        int playerOneTotal = 0;
        int playerTwoTotal = 0;
        while (continueGame) {
            int random;
            print("Enter an amount of flips for both player: ");
            int flipsAmount = readInt();
            while (flipsAmount <= 0) {
                print("Enter a value greater than 0: ");
                flipsAmount = readInt();
            }
            println("Player's one values: ");
            for (int i = 0; i < flipsAmount; i++) {
                for (int j = 0; j < dicesAmount; j++) {
                    random = randomGenerator.nextInt(1, sidesAmount);
                    println(random);
                    playerOneTotal += random;
                }
            }
            println("Player's two values: ");
            for (int i = 0; i < flipsAmount; i++) {
                for (int j = 0; j < dicesAmount; j++) {
                    random = randomGenerator.nextInt(1, sidesAmount);
                    println(random);
                    playerTwoTotal += random;
                }
            }
            println("#########################################");
            println("Player's one total is: " + playerOneTotal);
            println("Player's two total is: " + playerTwoTotal);
            determineGameResults(playerOneTotal, playerTwoTotal);
            print("Would you like to continue with the same amount of dices and sides? (yes - 1), (no - 0): ");
            int ans = readInt();
            while (ans != 1 && ans != 0) {
                print("Enter correct value: ");
                ans = readInt();
            }
            if (ans == 1) continueGame = true;
            else  continueGame = false;
            playerOneTotal = 0;
            playerTwoTotal = 0;
        }
    }

    private void secondOptionGame() { // this method is responsible for the logic required for the second game scenario
        int playerOneTotal = 0;
        int playerTwoTotal = 0;
        int random;
        boolean continueGame = true;
        while (continueGame) {
            println("#########################################");
            println("Player 1 turn");

            while (true) {
                for (int i = 0; i < dicesAmount; i++) {
                    random = randomGenerator.nextInt(1, sidesAmount);
                    println(random);
                    playerOneTotal += random;
                }
                print("Player 1 do you want to continue? (1 - yes; 0 - no): ");
                int option = readInt();
                while (option != 1 && option != 0) {
                    print("Enter correct option: ");
                    option = readInt();
                }
                if (option == 0) break;
                playerOneFlips++;
            }
            println("#########################################");
            println("Player 2 turn");

            while (true) {
                for (int j = 0; j < dicesAmount; j++) {
                    random = randomGenerator.nextInt(1, sidesAmount);
                    println(random);
                    playerTwoTotal += random;
                }
                print("Player 2 do you want to continue? (1 - yes; 0 - no): ");
                int option = readInt();
                while (option != 1 && option != 0) {
                    print("Enter correct option: ");
                    option = readInt();
                }
                if (option == 0) break;
                playerTwoFlips++;
            }
            println("#########################################");
            println("Player's one total is: " + playerOneTotal + ", total flips made: " + playerOneFlips);
            println("Player's two total is: " + playerTwoTotal + ", total flips made: " + playerTwoFlips);
            determineGameResults(playerOneTotal, playerTwoTotal);
            print("Would you like to continue with the same amount of dices and sides? (yes - 1), (no - 0): ");
            int ans = readInt();
            while (ans != 1 && ans != 0) {
                print("Enter correct value: ");
                ans = readInt();
            }
            if (ans == 1) continueGame = true;
            else  continueGame = false;
            playerOneTotal = 0;
            playerTwoTotal = 0;
            playerOneFlips = 1;
            playerTwoFlips = 1;
        }
    }

    private void determineGameResults(int playerOneScore, int playerTwoScore) { // this method is responsible for game result determination
        if (playerOneScore > playerTwoScore) {
            println("Congratulations, player one won");
        } else if (playerTwoScore > playerOneScore) {
            println("Congratulations, player two won");
        } else {
            println("It is a tie");
        }
    }

    public static void main(String[] args) {
        new Main().start(args);
    }
}
