package puzzles.tilt.solver;

import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;
import puzzles.tilt.model.TiltConfig;

import java.io.*;
import java.util.LinkedList;

/**
 * Tilt function that tries to solve the puzzle in the main.
 * @author Shinea Gray
 */
public class Tilt {
    /**
     * Creates a new tilt config to read in the file then another one to start solving the puzzle with
     * the solver. Function also returns the steps to the solution and the unique configs and total configs.
     * @param args the file name
     * @throws IOException if file not found
     */
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: java Tilt filename");
        } else {
            String filename = args[0];
            //print file name
            System.out.println("File: " + filename);

            //tilt config that reads file and populates the grid, bluePieces list and greenPieces list.
            TiltConfig tilt = new TiltConfig(filename);

            //print the grid/board
            System.out.println(tilt);

            //the tilt puzzle
            TiltConfig tiltPuzzle = new TiltConfig(tilt);

            Solver sol = new Solver(tiltPuzzle);

            LinkedList<Configuration> path = sol.solve(tiltPuzzle);

            System.out.println("Total configs: " + sol.getConfigCount());
            System.out.println("Unique configs: " + sol.getUniqueConfigCount());

            sol.printSteps(path);
        }
    }
}
