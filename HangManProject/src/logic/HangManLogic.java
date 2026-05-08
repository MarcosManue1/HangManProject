package logic;

import java.util.Scanner;

public class HangManLogic {
	
	private String secretWord;
    private char[] progress;
    private int attempts;
    
    
	public HangManLogic(String secretWord, int attempts) {
		super();
		this.secretWord = secretWord;
		this.progress = new char[secretWord.length()];;
		this.attempts = attempts;
	}



	public static char askChar(String message) {
		Scanner keyboard = new Scanner (System.in);
		char auxChar;
		System.out.println(message);
		auxChar=keyboard.next().charAt(0);
		return auxChar;
	}
	
	public static String fullWordCheck() {
		
	}
}
