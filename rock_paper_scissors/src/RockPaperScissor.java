import java.util.Random;

//backend
public class RockPaperScissor {
    // all of the choices that a computer can make
    private static final String[] computerChoices = {"Rock", "Paper", "Scissors"};

    public int getComputerScore() {
        return computerScore;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public String getComputerChoice() {
        return computerChoice;
    }

    //store the computer choice so that we can retrieve the value and display
    private String computerChoice;

    //store the scores so that we can retrieve the values and display
    private int computerScore, playerScore;

    // use to generate a random number to randomly choose an option for the computer
    private Random random;

    // constructor - to initialize random obj
    public RockPaperScissor(){
        random = new Random();
    }

    //call this method to begin playing
    //playerChoice - is the choice by the player
    //this method will return the result
    public String playRockPaperScissor(String playerChoice){
        //generate computer choice
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];

        //will contain the returning message
        String result;

        //evaluate the result
        if(computerChoice.equals("Rock")){
            if(playerChoice.equals("Paper")){
                result = "Player Wins";
                playerScore++;
            }else if(playerChoice.equals("S")){
                result = "Computer Wins";
                computerScore++;
            }else{
                result = "Draw";
            }
        }else if(computerChoice.equals("Paper")){
            if(playerChoice.equals("Scissors")){
                result = "Player Wins";
                playerScore++;
            }else if(playerChoice.equals("Rock")){
                result = "Computer Wins";
                computerScore++;
            }else{
                result = "Draw";
            }
        }else{
            if(playerChoice.equals("Rock")){
                result = "Player Wins";
                playerScore++;
            }else if(playerChoice.equals("Paper")){
                result = "Computer Wins";
                computerScore++;
            }else{
                result = "Draw";
            }
        }
        return result;
    }
}
