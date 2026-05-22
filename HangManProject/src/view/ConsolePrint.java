package view;

import logic.HangManLogic;

public class ConsolePrint {

	public static void main(String[] args) {
		
		String secretWord = "Futbol";
        String hint = "The most famous sport in the world";
        int attemptsAvailable = 6;
        
        // Inicializamos la lógica del juego usando HangManLogic
        
        HangManLogic game = new HangManLogic(secretWord, hint, attemptsAvailable);
        
        System.out.println("¡Welcome to the HangMan game!");
        System.out.println("HINT: "+game.getHint());
        
     // Bucle principal que controla las rondas del juego en consola
        while (game.getAttempts() > 0 && !game.isWordComplete()) {
            System.out.println("\nCurrent Word: " + game.fullWordCheck());
            System.out.println("\nRemaining attempts: " + game.getAttempts());
            
            // Usamos el método askChar que creamos dentro de tu lógica
            char letter = game.askChar("Give me a letter: ");

            // Comprobamos la letra ingresada por el usuario
            
            if (game.checkLetter(letter)) {
                System.out.println("-> ¡Excelent! The letter '" + letter + "' is in the word.");
            } else {
                game.decreaseAttempts(); // Restamos un intento 
                System.out.println("-> ¡Oh no! The letter '" + letter + "' is not in the word.");
            }
        }
        
        if (game.isWordComplete()) {
            System.out.println(" ¡FELICIDADES! ¡HAS GANADO EL JUEGO! ");
            System.out.println("The secret word was: " + game.getSecretWord());
        } else {
            System.out.println("          ¡GAME OVER! Has perdido.        ");
            System.out.println("The secret word was: " + game.getSecretWord());
        }
	}

}
