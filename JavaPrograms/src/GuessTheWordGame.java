import java.util.Random;
import java.util.Scanner;

public class GuessTheWordGame {
	public static void main(String[] args) {
		/*
		 * take string array of words.
		 * select a random word which needs to be guessed.
		 * fill that random word with the dashes.
		 * input the character and that needs to be equal with word to guess.
		 * total 6 attempts will be given.
		 */
		String [] words = {"apple", "banana", "orange", "kiwi"};
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);
		String wordToGuess = words[random.nextInt(words.length)];
		int attempts = 6;
		char [] guessWord = new char[wordToGuess.length()];
		for(int i=0; i < guessWord.length; i++) {
			guessWord[i]= '-';
		}
		boolean wordGuessed= false;
		while(attempts>0 && !wordGuessed) {
			System.out.println("Word To guess: "+ new String(guessWord));
			System.out.println("Enter A letter to Guess the Word: ");
			char guess = scanner.next().toLowerCase().charAt(0);
			boolean wordFound= false;
			for(int i=0; i < guessWord.length; i++) {
				if(wordToGuess.charAt(i)==guess) {
					guessWord[i]= guess;
					wordFound=true;
				}
			}
			if(!wordFound) {
				attempts--;
				System.out.println("Incorrect Guess\nLeft only "+ attempts+" tries!!");
			}
			if(new String(guessWord).equals(wordToGuess)){
				wordGuessed= true;
				System.out.println("Word To guess: "+ new String(guessWord));
			}
		}
		if(wordGuessed) {
			System.out.println("Congratulations!! You Guessed the Word!!");
		}else {
			System.out.println("Sorry you ran out of tries..The word was: "+ wordToGuess);
		}
		scanner.close();
	}
}
