package puzzles.common.solver;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/**
 * The solver for the puzzle.
 * @author Shinea Gray
 */
public class Solver {

    /** the predecessor map */
    private final HashMap<Configuration, Configuration> predecessors;
    /** the amount of configurations generated */
    private int configCount;
    /** the amount of unique configurations generated */
    private int uniqueConfigCount;
    /** the configuration we are solving */
    Configuration config;

    public Solver(Configuration puzzle) {
        this.config = puzzle;
        this.predecessors = new HashMap<>();
        this.uniqueConfigCount = 0;
        this.configCount = 1;

    }

    /**
     * Solves the puzzle using BFS.
     *
     * @param puzzle the current puzzle that is going to be solved
     * @return the path to solve the puzzle
     */
    public LinkedList<Configuration> solve(Configuration puzzle) {
        //queue created.
        Queue<Configuration> queue = new LinkedList<>();

        //add the first puzzle config to the queue
        queue.add(puzzle);
        //add the first puzzle config to the predecessor map, and its value is null
        this.predecessors.put(puzzle, null);

        //loop to populate the predecessor map
        while (!queue.isEmpty() && !queue.peek().isSolution()) {
            Configuration currentConfig = queue.remove();
            for (Configuration nbr : currentConfig.getNeighbors()) {
                this.configCount++;
                if (!this.predecessors.containsKey(nbr)) {
                    this.predecessors.put(nbr, currentConfig);
                    queue.offer(nbr);
                }
            }
        }

        //unique configs
        this.uniqueConfigCount = this.predecessors.size();


        //creating path
        LinkedList<Configuration> path;

        //if the queue is empty, there is no solution
        if (queue.isEmpty()) {
            return null;
        } else {
            //populate the path
            path = new LinkedList<>();

            //add solution to the path
            path.add(queue.remove());
            Configuration config = this.predecessors.get(path.getFirst());
            while (config != null) {
                path.add(config);
                config = this.predecessors.get(config);
            }
        }

        return path;
    }

    /**
     * Prints the steps to find the solution of the puzzle.
     * @param path the path given by the bfs solver
     */
    public void printSteps(LinkedList<Configuration> path) {

        if (path == null) {
            System.out.println("No solution");
        } else {
            //go through the path backwards from the start to end
            for (int i = path.size() -1; i >= 0; i--) {
                System.out.println("Step " + (path.size() - i - 1) + ": \n" + path.get(i));
            }
        }
    }

    /**
     * The total amount of configurations generated.
     * @return the number of configurations generated.
     */
    public int getConfigCount() {
        return this.configCount;
    }

    /**
     * The total amount of unique configurations generated.
     * @return the number of unique configurations generated.
     */
    public int getUniqueConfigCount() {
        return this.uniqueConfigCount;
    }

}
