package puzzles.tilt.model;

import puzzles.common.Observer;
import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;
import java.util.LinkedList;
import java.util.List;

/**
 * The tilt model, where all the logic is.
 * @author Shinea Gray
 */
public class TiltModel {
    /** the collection of observers of this model */
    private final List<Observer<TiltModel, String>> observers = new LinkedList<>();

    /** the current configuration */
    private TiltConfig currentConfig;
    /** the original configuration */
    private TiltConfig originalConfig;

    /** message if puzzle failed to load */
    public static String LOAD_FAILED = "Failed To Load: ";
    /** the message that signals a hint */
    public static String HINT = "Next Step!\n";
    /** message that signals there is no solution */
    public static String NO_SOLUTION = "No Solution\n";
    /** message that signals board being tilted*/
    public static String TILTED = "You Tilted ";
    /** message if there is a reset */
    public static String RESET = "Puzzle Reset!\n";

    /** message if there is an illegal move */
    public static String ILLEGAL = "Illegal move. A blue slider will fall through the hole!\n";
    /** message if puzzle already solved */
    public static String SOLVED = "Already solved!\n";


    /**
     * The tilt model constructor which loads in the puzzle file.
     */
    public TiltModel(String filename){
        boolean loaded;
        loaded = loadPuzzleFromFile(filename);
        //initializing original config
        originalConfig =  new TiltConfig(currentConfig);
        if(loaded){
            System.out.println("Loaded: " + filename + "\n");
            System.out.println(currentConfig.toString());
        } else {
            System.out.println("Failed to load: " + filename);
        }
    }

    /**
     * Tries to load board with the given filename. TiltConfig reads in the file and sets everything up.
     * It will announce to observers if it was loaded.
     * @param filename the file to load
     * @return true if loaded successfully
     */
    public boolean loadPuzzleFromFile(String filename){
        try {
            //config already reads file
            currentConfig = new TiltConfig(filename);
            originalConfig = new TiltConfig(filename);
        } catch (Exception e) {
            alertObservers(LOAD_FAILED + filename + "\n");
            return false;
        }
        return true;
    }

    /**
     * Tilts the board, North, South, East, or West.
     * @param dir first letter of the direction
     */
    public void tilt(char dir) {
        TiltConfig originalConfig = new TiltConfig(currentConfig);
        if (!solved()) {
            if (dir == 'N') {
                currentConfig.movingPiece("North");
                if (getCurrentConfig().getTotalBluePiece() != getCurrentConfig().getBluePiecesOnBoard()) {
                    //revert back to original config and then alert
                    currentConfig = originalConfig;
                    alertObservers(ILLEGAL);
                } else {
                    alertObservers(TILTED + "North\n");
                }
            }
            if (dir == 'S') {
                currentConfig.movingPiece("South");
                if (getCurrentConfig().getTotalBluePiece() != getCurrentConfig().getBluePiecesOnBoard()) {
                    //revert back to original config and then alert
                    currentConfig = originalConfig;
                    alertObservers(ILLEGAL);
                } else {
                    alertObservers(TILTED + "South\n");
                }
            }
            if (dir == 'E') {
                currentConfig.movingPiece("East");
                if (getCurrentConfig().getTotalBluePiece() != getCurrentConfig().getBluePiecesOnBoard()) {
                    //revert back to original config and then alert
                    currentConfig = originalConfig;
                    alertObservers(ILLEGAL);
                } else {
                    alertObservers(TILTED + "East\n");
                }
            }
            if (dir == 'W') {
                currentConfig.movingPiece("West");
                if (getCurrentConfig().getTotalBluePiece() != getCurrentConfig().getBluePiecesOnBoard()) {
                    //revert back to original config and then alert
                    currentConfig = originalConfig;
                    alertObservers(ILLEGAL);
                } else {
                    alertObservers(TILTED + "West\n");
                }
            }
            if (solved()) {
                alertObservers(SOLVED);
            }

        }
    }

    /**
     * Returns the current tiltConfig.
     * @return current tiltConfig
     */
    public TiltConfig getCurrentConfig(){
        return this.currentConfig;
    }

    /**
     * Resets the board to its original state.
     */
    public void reset(){
            currentConfig = new TiltConfig(originalConfig);
            alertObservers(RESET);
    }


    /**
     * Gives a hint to the player. This requires solving the entire puzzle.
     */
    public void getHint() {
        TiltConfig hint;
        if (!solved()) {
            //create configuration and solve it
            TiltConfig getHint = new TiltConfig(currentConfig);
            Solver solver = new Solver(getHint);
            LinkedList<Configuration> path = solver.solve(getHint);

            //get the next step which would be the last in the path
            if (path != null) {
                //remove the last thing which is the starting config
                path.removeLast();
                //then get the next which is the
                hint = (TiltConfig) path.getLast();

                //assign hint to current config
                currentConfig = hint;

                //update and print hint
                alertObservers(HINT);
                if (solved()){
                    alertObservers(SOLVED);
            }
            } else {
                alertObservers(NO_SOLUTION);
            }
        }
    }

    /**
     * Returns the dimensions.
     * @return the dimensions
     */
    public int getDimension(){
        return currentConfig.getDIM();
    }

    /**
     * Checks if the puzzle is solved.
     * @return true if the puzzle is solved.
     */
    public boolean solved(){
        return currentConfig.isSolution();
    }

    /**
     * The view calls this to add itself as an observer.
     * @param observer the view
     */
    public void addObserver(Observer<TiltModel, String> observer) {
        this.observers.add(observer);
    }

    /**
     * The model's state has changed (the counter), so inform the view via
     * the update method
     */
    private void alertObservers(String data) {
        for (var observer : observers) {
            observer.update(this, data);
        }
    }

}
