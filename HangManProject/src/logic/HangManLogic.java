package logic;

import java.util.Scanner;

public class HangManLogic {
    
    private String secretWord;
    private char[] progress;
    private int attempts;
    private String hint; 
    private Scanner keyboard; 
    
    // Actualizamos el constructor para recibir también la pista
    
    public HangManLogic(String secretWord, String hint, int attempts) {
        this.secretWord = secretWord.toLowerCase();
        this.hint = hint;
        this.attempts = attempts;
        this.keyboard = new Scanner(System.in);
        
        this.progress = new char[secretWord.length()];
        for (int i = 0; i < progress.length; i++) {
            this.progress[i] = '_';
        }
    }

    public char askChar(String message) {
        System.out.print(message);
        String input = keyboard.next().toLowerCase();
        
        while (input.length() == 0) {
            System.out.print("Please, introduce a letter: ");
            input = keyboard.next().toLowerCase();
        }
        return input.charAt(0);
    }
    
    public String fullWordCheck() {
        return new String(progress);
    }

    public boolean checkLetter(char letter) {
        boolean found = false;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == letter) {
                progress[i] = letter;
                found = true;
            }
        }
        return found;
    }

    // Método para que ConsolePrint sepa si ya ganamos
    
    public boolean isWordComplete() {
        return secretWord.equals(fullWordCheck());
    }

    // Métodos para que ConsolePrint pueda consultar los intentos y la pista
    
    public int getAttempts() {
        return attempts;
    }

    public void decreaseAttempts() {
        this.attempts--;
    }

    public String getHint() {
        return hint;
    }

    public String getSecretWord() {
        return secretWord;
    }
}