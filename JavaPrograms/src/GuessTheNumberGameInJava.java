import java.util.*;
class GuessTheNumberGame{
	int guessNumber;
	int randomNumber;
	int numberOfGuesses=0;
	
	public GuessTheNumberGame() {
		Random rand = new Random();
		this.randomNumber = rand.nextInt(10)+1;
	}
	public void validationOfGame() {
		try {
			while(true) {
				Scanner sc = new Scanner(System.in);
				guessNumber = sc.nextInt();
				numberOfGuesses++;
				if(guessNumber<=0|| guessNumber>10) {
					System.out.println("Number Cannot be less than or equal to 0 or Greater then the range number 10...Please enter value greater than 0");
					break;
				}
				if(randomNumber==guessNumber) {
					System.out.println("You Guessed it right!!!\nThe Number was: "+randomNumber);
					break;
				}else if(guessNumber> randomNumber) {
					System.out.println("You Guessed Too High!!!\nPlease enter smaller number");
				}else {
					System.out.println("You Guessed Too Low!!!\nPlease enter bigger number");
				}
			}
			System.out.println("No. Of Guesses: "+ numberOfGuesses);
			System.out.println("Thanks For Playing!!!!");
		}catch(Exception e) {
			System.out.println("Oops!!! An error occured..\nPlease enter a valid integer value");
		}
	}
}
public class GuessTheNumberGameInJava {
	public static void main(String[] args) {
		System.out.println("Welcome To Guess The Number Game!!!\nPlease Enter The Number between 1 to 10");
		System.out.println("Enter the number to guess");
			GuessTheNumberGame game = new GuessTheNumberGame();
			game.validationOfGame();		
	}
}
