/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: (Give a brief description for each Class)
 * Due: 09/19/2025
 * Platform/compiler: BBEdit, Terminal (Mac)
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Jacqueline Wong
*/
import java.io.*;
import java.util.Scanner;
import java.util.Random;


public class ESPGame {

	public static void main(String[] args) throws IOException {
		
		// initializing variables
		final int maxGuesses = 3;
		final int maxColors_16 = 16;
		final int maxColors_10 = 10;
		final int maxColors_5 = 5;
		
		int choice = 0;
		int limit = 0;
		
		Scanner keyboard = new Scanner(System.in);
		
		System.out.println("CMSC203 Assignment 1: Test your ESP skills!");
		System.out.println("Welcome to ESP - extrasensory perception!");
		System.out.println("Please choose one of the 4 options from the menu:\n");
		System.out.println("    1. Read and display on the screen first 16 colors");
		System.out.println("    2. Read and display on the screen first 10 colors.");
		System.out.println("    3. Read and display on the screen first 5 colors.");
		System.out.println("    4. Exit from the program.");
	
	
		// Users select one of the options
		System.out.print("Choose an option (1-4): ");
		
		if (keyboard.hasNextInt()) {
			choice = keyboard.nextInt();
		}
		
		keyboard.nextLine();
		
		while (choice < 1 || choice > 4) {
			System.out.print("Invalid choice, please enter 1, 2, 3, or 4: ");
			if (keyboard.hasNextInt()) {
				choice = keyboard.nextInt();
			}
			keyboard.nextLine();
		}
		
	
		switch (choice) {
    		case 1:
        		limit = maxColors_16;
        		break;
    		case 2:
        		limit = maxColors_10;
        		break;
    		case 3:
        		limit = maxColors_5;
        		break;
    		case 4:
        		System.out.println("Exiting program...");
        		keyboard.close();
        		return;
    		default:
        		System.out.println("Invalid choice.");
        		break;
		}
		
		// variable
		int count = 0;
		
		// Display colors from file
		File colorFile = new File ("colors.txt");
		Scanner fileReader = new Scanner(colorFile);
		
		System.out.println("\nAvailable Colors: ");
		
		while (fileReader.hasNext() && count < limit) {
			count++;
			System.out.println(count + ". " + fileReader.nextLine());
		}
		fileReader.close();
		
		// variable
		int correctGuesses = 0;
		int pos;
		String color;
		
		Random rand = new Random();
		
		String playAgain;
		// do while loop for player to replay game
		
		do {
		// Game loop
		for (int round = 1; round <= maxGuesses; round++) {
			int randomNum = rand.nextInt(limit) +1;
			
			Scanner finder = new Scanner(new File("colors.txt"));
			String selectedColor = "";
			pos = 1;
			
			while (finder.hasNext() && pos <= limit) {
				color = finder.nextLine();
				if (pos == randomNum)
					selectedColor = color;
				pos++;
			}
			finder.close();
			
			// variable
			String guess;
			
			System.out.print("\nRound " + round + " - Enter your guess: ");
			guess = keyboard.nextLine();
			
			// shows actual color
			System.out.println("Computer selected: " + selectedColor);
			
			if (guess.equalsIgnoreCase(selectedColor))
				correctGuesses++;
			
		}
		
		// variables
		String userName;
		String userDesc;
		String dueDate;
		
		System.out.print("\nEnter your name: ");
		userName = keyboard.nextLine();
		System.out.print("Enter a description of yourself: ");
		userDesc = keyboard.nextLine();
		System.out.print("Enter due date (MM/DD/YY): ");
		dueDate = keyboard.nextLine();
		
		// final results
		System.out.println("\nGame over");
		System.out.println("You guessed " + correctGuesses + " out of " + maxGuesses +
							" colors correctly.\n");
		System.out.println("Username: " + userName);
		System.out.println("User Description: " + userDesc + "\n");
		System.out.println("Due Date: " + dueDate);
		
		// saves results to file
		FileWriter writer = new FileWriter("EspGameResults.txt");
		writer.write("Game Over\n");
		writer.write("You guessed " + correctGuesses + " out of " + maxGuesses);
		writer.write("Username: " + userName + "\n");
		writer.write("User Description: " + userDesc + "\n");
		writer.write("Due Date: " + dueDate + "\n");
		writer.close();
		
		System.out.print("\nDo you want to play again? (y/n): ");
		playAgain = keyboard.nextLine();
		
		} while (playAgain.equalsIgnoreCase("y"));
	}
}