/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Comp Sci 1, project ESP Game.
 * Due: 9/16/2025
 * Platform/compiler:Java/Eclipse
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Ryan Nicholas
*/


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class ESPGame {

	public static void main(String[] args){
		//Var declaring
		boolean contGame = true; //Used later to ask if user wants to continue game
		boolean validGuess; //used to check and see if user color guess is valid
		int option; //What option user wishes to choose from table for game
		int colorLimit; //limits on color to be displayed
		int correctGuesses = 0; //Amount of correct guesses user got
		int randomIndex; //Random number used by code for them to choose color
		String fileName; //name of file
		String selectedColor; //color that the code selected will be stored here
		String userColor; //color the user guesses will be stored here
		String playAgain;  // if user wants to play game again
		Scanner input = new Scanner(System.in); //Scanner for input from users keyboard
		Random rand = new Random(); // random for color selection later
		File colorFile; // file for colors
		
		//Strings for import into textfile
		String userName;
		String description;
		String dueDate;
		
		
		// Constants for table of options
		final String OPTION_ONE = "1-	Display First 16 Colors";
		final String OPTION_TWO = "2-	Display First 10 Colors";
		final String OPTION_THREE ="3-	Display first 5 Colors";
		final String OPTION_FOUR = "4-	Exit from program";
		
		//constants for limits on colors
		final int MAX_COLORS_OPTION_ONE = 16;
		final int MAX_COLORS_OPTION_TWO = 10;
		final int MAX_COLORS_OPTION_THREE = 5;
		
		//misc constants
		final int NUMBER_OF_ROUNDS = 3;
		
		//colors constants
		final String COLOR_1 = "black";
        final String COLOR_2 = "white";
        final String COLOR_3 = "gray";
        final String COLOR_4 = "silver";
        final String COLOR_5 = "maroon";
        final String COLOR_6 = "red";
        final String COLOR_7 = "purple";
        final String COLOR_8 = "fuchsia";
        final String COLOR_9 = "green";
        final String COLOR_10 = "lime";
        final String COLOR_11 = "olive";
        final String COLOR_12 = "yellow";
        final String COLOR_13 = "navy";
        final String COLOR_14 = "blue";
        final String COLOR_15 = "teal";
        final String COLOR_16 = "aqua";
		
		
		System.out.println("CMSC203 Assignment1: Test your ESP skills!"
				+ "\nWelcome to ESP - extrasensory perception!");
		//First Text ^ welcoming user to the program
		while (contGame)
		{
			System.out.println("Please choose a option from the menu:\n");
			
			//Table of options 
			System.out.println(OPTION_ONE);
			System.out.println(OPTION_TWO);
			System.out.println(OPTION_THREE);
			System.out.println(OPTION_FOUR);
			//Prompts user for their selection
			System.out.println("Enter your option: ");
			option = input.nextInt();
			input.nextLine(); //advances scanner
			
			colorLimit = 0; //Sets color limit to 0
			
			switch (option) //uses switch statement with cases to choose option and assigns color limit to the right option
			{
				case 1:
					colorLimit = MAX_COLORS_OPTION_ONE;
					break;
				case 2:
					colorLimit = MAX_COLORS_OPTION_TWO;
					break;
				case 3:
					colorLimit = MAX_COLORS_OPTION_THREE;
					break;
				case 4:
					contGame = false;
					break;
				default:
					System.out.println("Invalid Option. Try Again.");
					continue;
			}
			
			if (!contGame)break; //stops program if user ended program
			
			System.out.println("Enter the filename: ");
			fileName = input.nextLine();
			colorFile = new File(fileName); // assigns file to color file
		
			
			
			System.out.println("There are sixteen colors from the file");
			try
			{
				Scanner colorReader = new Scanner(colorFile); // sets up a scanner to read the colors.
				int lineNum = 1; // Sets the line number so we can read the colors from each line in the file.
				
				while (lineNum <= colorLimit && colorReader.hasNextLine()) //displays color list by taking the line number and checking if there is a next line
				{
					String color = colorReader.nextLine(); //stores the color in file
					System.out.println(lineNum + " " + color); // prints color plus order its in
					lineNum++; //adds one to line number to repeat
				}
				colorReader.close();
			}
			catch (FileNotFoundException e)
			{
				System.out.println("Error: File could not be found!");
			}
			
			
			correctGuesses = 0; //sets correct guesses to 0
			
			//rounds control
			for (int round = 1; round <= NUMBER_OF_ROUNDS; round++)
			{
				System.out.println("\nRound " + round + "\n" );
				System.out.println("I am thinking of a color, what do you guess it is?");
				validGuess = false;
				do
				{
					System.out.println("Guess: ");
					userColor = input.nextLine();
					
					if ((colorLimit >= 1 && userColor.equalsIgnoreCase(COLOR_1)) ||
						(colorLimit >= 2 && userColor.equalsIgnoreCase(COLOR_2)) ||
						(colorLimit >= 3 && userColor.equalsIgnoreCase(COLOR_3)) ||
						(colorLimit >= 4 && userColor.equalsIgnoreCase(COLOR_4)) ||
						(colorLimit >= 5 && userColor.equalsIgnoreCase(COLOR_5)) ||
						(colorLimit >= 6 && userColor.equalsIgnoreCase(COLOR_6)) ||
						(colorLimit >= 7 && userColor.equalsIgnoreCase(COLOR_7)) ||
						(colorLimit >= 8 && userColor.equalsIgnoreCase(COLOR_8)) ||
						(colorLimit >= 9 && userColor.equalsIgnoreCase(COLOR_9)) ||
						(colorLimit >= 10 && userColor.equalsIgnoreCase(COLOR_10)) ||
						(colorLimit >= 11 && userColor.equalsIgnoreCase(COLOR_11)) ||
						(colorLimit >= 12 && userColor.equalsIgnoreCase(COLOR_12)) ||
						(colorLimit >= 13 && userColor.equalsIgnoreCase(COLOR_13)) ||
						(colorLimit >= 14 && userColor.equalsIgnoreCase(COLOR_14)) ||
						(colorLimit >= 15 && userColor.equalsIgnoreCase(COLOR_15)) ||
						(colorLimit >= 16 && userColor.equalsIgnoreCase(COLOR_16)))
						{
							validGuess = true;
						}
					else
					{
						System.out.println("Invalid color try again");
					}
				} while (!validGuess);
				//gets user color that they think its thinking of
				
				//generating color randomly
				
				//first we generate the line number of the color
				randomIndex = rand.nextInt(colorLimit) + 1;
				selectedColor = ""; //then we reset selected color so we can generate a new one 
				//then we reopen the file
				try {
					Scanner colorReader1 = new Scanner(colorFile);
					int lineNum = 1; // same as before
					
					while (lineNum <= colorLimit && colorReader1.hasNextLine()) //displays color list by taking the line number and checking if there is a next line
					{
						String color = colorReader1.nextLine(); //stores the color in file
						if (lineNum == randomIndex)
						{
							selectedColor = color;
						}
						lineNum++;
					}
					colorReader1.close();
				}
				catch (FileNotFoundException e)
				{
					System.out.println("Error: File could not be found!");
				}
				
				//color I was thinking of...
				System.out.println("\nI was thinking of " + selectedColor + ".");
				
				if (userColor.equalsIgnoreCase(selectedColor))
				{
					correctGuesses++;
				}
			}
			//game over screen
			System.out.println("Game Over");
			System.out.println("You guessed " + correctGuesses + " out of " + NUMBER_OF_ROUNDS + " correctly.");
			
			//Play again?
			System.out.println("\nWould you like to continue the game? Type Yes or No");
			playAgain = input.nextLine();
			
			if (playAgain.equalsIgnoreCase("No"))
			{
				contGame = false;
			}
		}
		
		System.out.print("Enter your name: ");
		userName = input.nextLine();
		System.out.print("Describe yourself: ");
		description = input.nextLine();
		System.out.print("Due Date: ");
		dueDate = input.nextLine();
		
		
		//write to file
		try {
			//Open file for writing
			PrintWriter writer = new PrintWriter("EspGameResults.txt");
			writer.println("Game Over!"); //writing to file
			writer.println("You guessed " + correctGuesses + " out of 3 colors correctly");
			writer.println("Due Date: " + dueDate);
			writer.println("Username: " + userName);
			writer.println("User Description: " + description);
			writer.println("Date: " + dueDate);
			writer.close(); //close the file
			System.out.println("\n Username: " + userName);
			System.out.println("User Description: " + description);
			System.out.println("Date: " + dueDate);
		}
		catch (FileNotFoundException e) //file error exception
		{
			System.out.println("Error: File could not be created!");
		}
		input.close();
		
	}

}
