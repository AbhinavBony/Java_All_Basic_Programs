import java.util.Random;
import java.util.Scanner;

class RockPaperScissor{
	
	int userInput, computerInput;
	String userChoice, computerChoice;
	int numberOfTrials=5;
	int computerWins=0, userWins=0, draw=0;
	
	public void computerPlays() {
		Random compRandom = new Random();
		this.computerInput = compRandom.nextInt(3)+1;
		if(computerInput==1) {
			computerChoice="ROCK";
		}else if(computerInput==2) {
			computerChoice="PAPER";
		}else if(computerInput==3){
			computerChoice="SCISSOR";
		}
	}
	public void gameValidation() {
		try {
		System.out.println("Welcome To The ROCK, PAPER, SCISSOR GAME!!!\nPlease Enter\n1.ROCK\n2.PAPER\n3.SCISSOR");
		System.out.println("You Have "+ numberOfTrials+" Trials Given To Play This Game\nWhosover will Win The Most Of The Matches will WIN Finally");
		System.out.println("Let's Play");
		Scanner scanner = new Scanner(System.in);
		while(numberOfTrials>0) {
		computerPlays();
		userChoice = scanner.next();
		userChoice = userChoice.toUpperCase();
		numberOfTrials--;
		if(userChoice.contains("ROCK")|| userChoice.contains("PAPER") || userChoice.contains("SCISSOR")) {
			if(userChoice.equalsIgnoreCase(computerChoice)) {
				System.out.println("Its A Draw!!!");
				System.out.println("You Choose: "+ userChoice+"\nComputer Choose: "+ computerChoice);
				draw++;
			}else if((userChoice.equals("ROCK") && computerChoice.equals("PAPER")) ||(userChoice.equals("SCISSOR") && computerChoice.equals("PAPER"))|| (userChoice.equals("ROCK") && computerChoice.equals("SCISSOR"))) {
				System.out.println("YOU WIN!!!!!");
				System.out.println("You Choose: "+ userChoice+"\nComputer Choose: "+ computerChoice);
				userWins++;
			}else {
				System.out.println("COMPUTER WINS!!!");
				System.out.println("You Choose: "+ userChoice+"\nComputer Choose: "+ computerChoice);
				computerWins++;
			}
			System.out.println("Number Of Trials Left: "+numberOfTrials);
		}
		else {
			System.out.println("Invalid Input Entered");
		}
		}
		System.out.println("You Win: "+ userWins+"\nComputer Win: "+ computerWins+"\nDraw Happened: "+draw);
		if(userWins>computerWins) {
			System.out.println("Congratulations!!!YOU WON THE MATCH!!!");
		}else if(userWins==computerWins){
			System.out.println("The Match Got Drawn!!!");
			
		}else {
			System.out.println("You Loose The Match\nBetter Try Again!!!");
		}
		System.out.println("Thanks For Playing!!!");
		scanner.close();
	}catch(Exception e) {
		System.out.println("Error Occured\nInvalid User Input Entered!!!");
	}
}
	}
public class RockPaperScissorGame {
	public static void main(String[] args) {
		RockPaperScissor game = new RockPaperScissor();
		game.gameValidation();
	}
}
