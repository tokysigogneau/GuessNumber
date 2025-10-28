import java.util.Scanner;
import java.util.Random;

public class GuessNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("bonjour et bienvenu dans mon programme java");
		
		//ask_user will be used whenever we need information from the user
		Scanner ask_user = new Scanner(System.in);
		
		// We ask the user if he want to play the game, and we take his answer
		System.out.println("Souhaitez vous jouer à mon jeu o/n ?");
		String game_start_str = ask_user.nextLine();
		//i convert his answer to char format so i can check the condition to start the " if ... else "
		char game_start_char = game_start_str.charAt(0);
		
		if (game_start_char == ('o')) {
			//the answer is positive so we can start the game
			StartGame(ask_user);
		}
		else {
			//negative answer means he doesn't want to play
			System.out.println("Passez une bonne journée");
			//System.out.println(game_start_char);
		}
		//we need to close the scanner() at the end of the program
		ask_user.close();
	} 

	
		
	static void StartGame(Scanner ask_user) {
		// random() generate a number between 0 and the number given which is not included in the result so i need to add 1 to the total to get 1-100
		Random random = new Random();
		int goal_number = random.nextInt(100) + 1;
		//here i use this variable to check the result if the user has found the number or not n means no, o means oui 
		char result_found = 'n';
		//this is the number of tries the user has used to reach the goal, it starts with 0
		int number_of_try = 0;
		
		//while the result has not been found, it loops here until he change the value of result_found
		while (result_found == 'n') {

			System.out.println("Essayez de deviner le nombre choisi entre 1 et 100");
			String user_guess_str = ask_user.nextLine();
			//i need to convert the input to int to be used in the comparator and create a new variable
			int user_guess_int = Integer.parseInt(user_guess_str);

			
			if (user_guess_int < goal_number) {
				System.out.println("La valeur recherchée est plus grande");
				number_of_try ++; //this increase the number of try whenever the user enter a wrong number
			} 
			else if (user_guess_int > goal_number) {
				System.out.println("La valeur recherchée est plus petite");
				number_of_try ++; //this increase the number of try whenever the user enter a wrong number
			}
			else {
				System.out.println("Félicitation vous avez trouvé le nombre " + goal_number + " en " + number_of_try + " essais ");
				result_found = 'o'; //we update the value of the result_found so the loop can stop then we ask the user if he want start a new game
				System.out.println("Voulez-vous rejouer?");
				
				String game_continue_str = ask_user.nextLine();
				//i need to convert the input to char to be used in the comparator and create a new variable
				char game_continue_char = game_continue_str.charAt(0);
				if (game_continue_char == ('o')) {
					//the answer is positive so we can start the game
					StartGame(ask_user);
				}
				else {
					System.out.println("Passez une bonne journée");
					//System.out.println(game_continue_char);
				}
				
			}
			
		}
		
		
	}
}

