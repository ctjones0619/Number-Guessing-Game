import java.util.Random;
import java.util.Scanner;

public class NumberGame{


   public static void main(String[] args){
      //create scanner
      Scanner keyboard = new Scanner(System.in);
      
      //Set variables
      int guess = 0;
      int attempt = 0;
      int attemptRemaining = 10;
      int score = 0;
      boolean correct =true;
      boolean repeat = true;
      boolean run = true;
      String gameStart = "";
      String keepPlaying = "";
      
      
     
      //Display game menu
      
      System.out.println("-----Number Guessing Game-----");
      System.out.println("Welcome to the number guessing game. The answer will be from 0-100. Good luck!");
      System.out.println("Would you like to play? (y/n)");
      gameStart = keyboard.nextLine();
     
      do { 
      //validate string input (y/n)
      if(gameStart.equalsIgnoreCase("y")){
         System.out.println("Game Started!");
         run = true;         
        
         
      }else if(gameStart.equalsIgnoreCase("n")){
         System.out.println("Game Was Not Started.");
         run = false;
      }else{
         System.out.println("Invalid Input. Please Enter 'y' or 'n'");
         run = false;
      }
      
      
       Random rand = new Random(); //generate answer
         int answer = rand.nextInt(100);
      
      while (run == true){
            
            
            
            //Collect user input
            System.out.println("Please enter your guess! (0-100) : ");
            guess = keyboard.nextInt();
            keyboard.nextLine();
            
            //guess loop 
            if (guess < 0 || guess > 100){
            System.out.println("Invalid guess. Please input a guess between 0 and 100."); //validate input
            continue;
            }
                  if(guess==answer){
                  System.out.println("CONGRATULATIONS! YOU WON THE GAME!");
                  correct = true;
                  run = false;
                  score ++;
                  }else if (guess < answer) {
                  System.out.println("Too Low! Try again!");
                  correct = false;
                  System.out.println("You have " + attemptRemaining + " guesses remaining!");
                  }else if (guess > answer) {
                  System.out.println("Too High! Try again!");
                  correct = false;
                  System.out.println("You have " + attemptRemaining + " guesses remaining!");
                  }else{
                  System.out.println("Invalid input. Game cancelled");
                  run = false;
                  }
                  attempt++;
                  attemptRemaining--;
            
            //check if user has attempts remaining
            if(attemptRemaining == 0){
            System.out.println("You have run out of attempt! Game over! You lost! LOSER!");
            run = false;
            score --;
            }else{
            run = true;
            }
            
            //ask user if they want to play again if they got it correct
            if(correct == true){
            System.out.println("Would you like to play again? (y/n): ");
            keepPlaying = keyboard.nextLine();
                      //validate input, if yes, repeat game
                      if(keepPlaying.equalsIgnoreCase("y")){
                      System.out.println("Game starting over.");
                      System.out.println("Your score is: " + score);
                      attemptRemaining = 10;
                      attempt = 0;
                      repeat = true;
                      }else if(keepPlaying.equalsIgnoreCase("n")){
                      System.out.println("Very well. Game closing. Thank you!");
                      repeat = false;
                      run = false;
                      }else{
                      System.out.println("Invalid input. Game closing");
                      repeat = false;
                      run = false;
                      }
            }
     }
   }while (repeat == true);


}
}
