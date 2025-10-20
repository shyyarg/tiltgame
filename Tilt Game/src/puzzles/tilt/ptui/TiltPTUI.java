package puzzles.tilt.ptui;

import puzzles.common.Observer;
import puzzles.tilt.model.TiltModel;

import java.util.Scanner;

/**
 * The tilt plain text UI.
 * @author Shinea Gray
 */
public class TiltPTUI implements Observer<TiltModel, String> {

    /** the tilt model */
    private final TiltModel model;
    /** scanner to read user input */
    private Scanner in;

    /** message if puzzle was loaded successfully */
    public static String LOADED = "Loaded: ";


    /**
     * TiltPTUI constructor that sets up the model, adds the model as an observer and initializes the scanner.
     * @param filename the file for the puzzle
     */
    public TiltPTUI(String filename) {
        this.model = new TiltModel(filename);
        this.model.addObserver(this);
        this.in = new Scanner(System.in);

    }

    /**
     * Get hint.
     */
    public void getHint(){
        model.getHint();
    }


    /**
     * Reset the game.
     */
    public void reset(){
        model.reset();
    }

    /**
     * Displays the board as a string.
     * @return a string of the board
     */
    public String displayBoard(String msg){
        return "> " + msg + model.getCurrentConfig().toString();
    }

    /**
     * Displays the text for the hint, load, tilting, quitting and resetting.
     * @return the string of the text to display
     */
    public String displayText(){
        return "h(int)\t\t\t\t-- hint next move\nl(oad) filename\t\t-- load new puzzle file\nt(ilt) {N|S|E|W}\t-- puzzles.tilt the board in the given direction\nq(uit)\t\t\t\t-- quit the game\nr(eset)\t\t\t\t-- reset the current game";
    }

    /**
     * Displays if the file was loaded or not, shows the initial puzzle and the text display.
     * Puzzle loops that lets the puzzle continue being playing.
     * Responds to user input, gives hint, quit, resets, load, and tilt.
     */
    private void puzzleLoop(){
        String msg = "\n";
        //display the text and the board
        System.out.println(displayText());
        System.out.println(displayBoard(msg));


        while(true){

            //user input
            String command1 =  in.nextLine().toLowerCase();

            if (command1.equals("q") || command1.equals("quit")) {
                System.out.println("Quitting!");
                in = new Scanner(System.in);//get rid of any remaining commands from the start menu
                return;
            }
            else if (command1.equals("h") || command1.equals("hint")) {
                getHint();
            }
            else if (command1.equals("r") || command1.equals("reset")) {
                reset();
            }
            else if (command1.contains(" ")){
                String firstCommand = command1.split(" ")[0];
                String secondCommand = command1.split(" ")[1];
                if (firstCommand.equals("t") || firstCommand.equals("T")){
                    switch (secondCommand) {
                        case "N", "n" -> model.tilt('N');
                        case "s" -> model.tilt('S');
                        case "e" -> model.tilt('E');
                        case "w" -> model.tilt('W');
                        default -> System.out.println("Enter a valid command.");
                    }
                }
                else if (firstCommand.equals("l") || firstCommand.equals("load")){
                    if (model.loadPuzzleFromFile(secondCommand)){
                        update(this.model, LOADED + secondCommand + "\n");
                    }

                }
            } else {
                System.out.println("Enter a valid command.");
            }
        }
    }


    /**
     * Updates the view, displays the current grid.
     * @param model the object that wishes to inform this object
     *                about something that has happened.
     * @param msg optional data the server.model can send to the observer
     *
     */
    @Override
    public void update(TiltModel model, String msg) {
        System.out.println(displayBoard(msg)); // displays the board
    }

    /**
     * Main program that gets the file name, create a new puzzle and starts the puzzle loop.
     * @param args the command line
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java TiltPTUI filename");
        } else {
            String filename = args[0];
            //load the file
            TiltPTUI puzzle = new TiltPTUI(filename);
            puzzle.puzzleLoop();
        }
    }
}
