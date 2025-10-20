package puzzles.tilt.model;


import puzzles.common.solver.Configuration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/**
 * The TiltConfig.
 * @author Shinea Gray
 */
public class TiltConfig implements Configuration {

    /**
     * dimensions of the grid
     */
    private static int DIM;

    /**
     * the amount of blue pieces
     */
    private static int totalBluePiece;


    /**
     * symbol that there is a hole
     */
    private final static String HOLE = "O";
    /**
     * symbol that there is a blue piece
     */
    private final static String BLUEPIECE = "B";
    /**
     * symbol that there is a green piece
     */
    private final static String GREENPIECE = "G";
    /**
     * symbol that there is an empty space
     */
    private final static String SPACE = ".";

    /**
     * north string
     */
    private final static String NORTH = "North";
    /**
     * south string
     */
    private final static String SOUTH = "South";
    /**
     * east string
     */
    private final static String EAST = "East";
    /**
     * west string
     */
    private final static String WEST = "West";

    /** list of valid directions */
    private final static List<String> directions = List.of(NORTH, SOUTH, EAST, WEST);


    /**
     * the grid that should be turned into a string
     */
    private String[][] grid;


    /**
     * Constructor that reads the file and creates the grid with the pieces.
     *
     * @param filename the name of the file for the tilt puzzle
     */
    public TiltConfig(String filename) throws IOException {
        totalBluePiece = 0;

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            //storing the lines
            ArrayList<String[]> info = new ArrayList<>();
            String line;

            while ((line = in.readLine()) != null) {
                info.add(line.split(" "));
            }
            DIM = Integer.parseInt(info.getFirst()[0]);
            info.removeFirst();

            grid = new String[DIM][DIM];
            for (int r = 0; r < info.size(); r++) {
                for (int c = 0; c < info.get(r).length; c++) {
                    grid[r][c] = info.get(r)[c];
                    String pieceType = info.get(r)[c];
                    if (pieceType.equals(BLUEPIECE)) {
                        totalBluePiece++;
                    }
                }
            }
        }
    }

    /**
     * The copy constructor for the grid.
     *
     * @param other the other config, the config we are copying
     */
    public TiltConfig(TiltConfig other) {

        //copying the grid
        this.grid = new String[DIM][DIM];
        for (int i = 0; i < DIM; i++) {
            this.grid[i] = Arrays.copyOf(other.grid[i], DIM);
        }

    }

    /**
     * Returns the total blue pieces.
     * @return the total blue pieces.
     */
    public int getTotalBluePiece(){
        return TiltConfig.totalBluePiece;
    }

    /**
     * Returns the total ammount of blue pieces currently on the board
     * @return total blue pieces currently on the board
     */
    public int getBluePiecesOnBoard(){
        int result = 0;
        for (int r = 0; r < DIM; r++) {
            for (int c = 0; c < DIM; c++) {
                if (grid[r][c].equals(BLUEPIECE)) {
                    result++;
                }
            }
        }
        return result;
    }


    /**
     * Returns the grid for the config.
     * @return the grid
     */
    public String[][] getGrid() {
        return this.grid;
    }

    /**
     * Config is the solution of the amountBluePieces on the board equals totalBluePiece,
     * and if all the green pieces are in the hole, none on the board.
     * @return true if puzzle config is the solution
     */
    @Override
    public boolean isSolution() {
        //amount of blue pieces on the board
        int amountBluePieces = 0;

        //the amount of green pieces on the board
        int amountGreenPieces = 0;


        for (int r = 0; r < DIM; r++) {
            for (int c = 0; c < DIM; c++) {
                if (grid[r][c].equals(BLUEPIECE)) {
                    amountBluePieces++;
                }
                if (grid[r][c].equals(GREENPIECE)) {
                    amountGreenPieces++;
                }
            }
        }
        //if the all the blue pieces aren't on the board, then not a solution
        if (amountBluePieces != totalBluePiece) {
            return false;
        }
        //if the amount of green pieces is equal to 0
        return amountGreenPieces == 0;
    }


    /**
     * Returns true or false if piece can move north.
     *
     * @param piece   the piece that we are checking
     * @return true or false if piece can go north
     */
    public boolean canGoNorth(int[] piece) {

        //if the row for the piece is 0, can't go north
        if (piece[0] == 0) {
            return false;
        }
        String pieceAbove = grid[piece[0] - 1][piece[1]];

        //if the piece above is a space/hole then it can go forward else it can't go
        return pieceAbove.equals(SPACE) || pieceAbove.equals(HOLE);
    }

    /**
     * Returns true or false if piece can move south.
     *
     * @param piece   the piece that we are checking
     * @return true or false if piece can go south
     */
    public boolean canGoSouth(int[] piece) {

        //if the row for the piece is the last row, can't go south
        if (piece[0] == DIM - 1) {
            return false;
        }
        String pieceBelow = grid[piece[0] + 1][piece[1]];

        //if the piece above is a space/hole then it can go down else it can't go
        return pieceBelow.equals(SPACE) || pieceBelow.equals(HOLE);
    }

    /**
     * Returns true or false if piece can move east.
     *
     * @param piece   the piece that we are checking
     * @return true or false if piece can go east
     */
    public boolean canGoEast(int[] piece) {

        //if the column for the piece is the last column, can't go east
        if (piece[1] == DIM - 1) {
            return false;
        }
        String pieceRight = grid[piece[0]][piece[1] + 1];

        //if the piece above is a space/hole then it can go down else it can't go
        return pieceRight.equals(SPACE) || pieceRight.equals(HOLE);
    }

    /**
     * Returns true or false if piece can move west.
     *
     * @param piece   the piece that we are checking
     * @return true or false if piece can go west
     */
    public boolean canGoWest(int[] piece) {

        //if the column for the piece is the last column, can't go east
        if (piece[1] == 0) {
            return false;
        }
        String pieceLeft = grid[piece[0]][piece[1] - 1];

        //if the piece above is a space/hole then it can go down else it can't go
        return pieceLeft.equals(SPACE) || pieceLeft.equals(HOLE);
    }

    /**
     * Returns the dimensions.
     * @return the dimensions.
     */
    public int getDIM(){
        return DIM;
    }

    /**
     * Function that moves the blue and green pieces based on direction.
     *
     * @param direction north, south, west, east, how the board moves, N, W, E, S
     */
    public void movingPiece(String direction) {

        if (direction.equals(NORTH)) {
            for (int c = 0; c < DIM; c++) {
                for (int r = 0; r < DIM; r++) {
                    if (this.grid[r][c].equals(BLUEPIECE) || this.grid[r][c].equals(GREENPIECE)) {
                        //saving the old piece
                        String pastPiece = grid[r][c];

                        //temporary row variable
                        int tempR = r;
                        while (canGoNorth(new int[]{tempR, c})) {
                            //checking if piece can go in the hole
                            if (grid[tempR - 1][c].equals(HOLE)) {
                                grid[r][c] = SPACE;
                                pastPiece = null;
                                break;
                            }
                            //go up
                            tempR--;
                        }
                        //moving the piece
                        if (pastPiece != null) {
                            this.grid[r][c] = SPACE;
                            this.grid[tempR][c] = pastPiece;
                        }
                    }
                }
            }
        }
        if (direction.equals(SOUTH)) {
            for (int c = 0; c < DIM; c++) {
                for (int r = DIM -1; r >= 0; r--) {
                    if (this.grid[r][c].equals(BLUEPIECE) || this.grid[r][c].equals(GREENPIECE)) {
                        //saving the old piece
                        String pastPiece = grid[r][c];

                        //temporary row variable
                        int tempR = r;

                        while (canGoSouth(new int[]{tempR, c})) {
                            //checking if piece can go in the hole
                            if (grid[tempR + 1][c].equals(HOLE)) {
                                grid[r][c] = SPACE;
                                pastPiece = null;
                                break;
                            }
                            //go down
                            tempR++;
                        }

                        //moving the piece
                        if (pastPiece != null) {
                            this.grid[r][c] = SPACE;
                            this.grid[tempR][c] = pastPiece;
                        }
                    }
                }
            }

        }
        if (direction.equals(EAST)) {
            for (int r = 0; r < DIM; r++) {
                for (int c = DIM - 1; c >= 0; c--) {
                    if (this.grid[r][c].equals(BLUEPIECE) || this.grid[r][c].equals(GREENPIECE)) {
                        //saving the old piece
                        String pastPiece = grid[r][c];

                        //temporary column variable
                        int tempC = c;

                        while (canGoEast(new int[]{r, tempC})) {
                            //checking if piece can go in the hole
                            if (grid[r][tempC + 1].equals(HOLE)) {
                                grid[r][c] = SPACE;
                                pastPiece = null;
                                break;
                            }
                            //go right
                            tempC++;

                        }

                        //moving the piece
                        if (pastPiece != null) {
                            this.grid[r][c] = SPACE;
                            this.grid[r][tempC] = pastPiece;
                        }
                    }
                }
            }

        }
        if (direction.equals(WEST)) {
            for (int r = 0; r < DIM; r++) {
                for (int c = 0; c < DIM; c++) {
                    if (this.grid[r][c].equals(BLUEPIECE) || this.grid[r][c].equals(GREENPIECE)) {
                        //saving the old piece
                        String pastPiece = grid[r][c];

                        //temporary column variable
                        int tempC = c;

                        while (canGoWest(new int[]{r, tempC})) {
                            //checking if piece can go in the hole
                            if (grid[r][tempC - 1].equals(HOLE)) {
                                grid[r][c] = SPACE;
                                pastPiece = null;
                                break;
                            }
                            //go left
                            tempC--;


                        }

                        //moving the piece
                        if (pastPiece != null) {
                            this.grid[r][c] = SPACE;
                            this.grid[r][tempC] = pastPiece;
                        }
                    }
                }
            }
        }
    }

    /**
     * Returns the neighbors of the tilt config for tilting in direction, north, south, east, and west.
     * @return the neighbors of the tilt config
     */
    @Override
    public Collection<Configuration> getNeighbors() {
        ArrayList<Configuration> neighbors = new ArrayList<>();
        for (String dir : directions) {
            //moving the pieces n,s,e,w in the config
            TiltConfig nbr = new TiltConfig(this);
            nbr.movingPiece(dir);
            if (!(Arrays.deepEquals(this.grid, nbr.getGrid()))) {
                neighbors.add(nbr);
            }
        }

        return neighbors;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof TiltConfig otherConfig)) {
            return false;
        }
        for (int row = 0; row < DIM; row++) {
            for (int col = 0; col < DIM; col++) {
                if (!(otherConfig.getGrid()[row][col].equals(this.grid[row][col]))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        int hash = 31;
        for (int row = 0; row < DIM; row++) {
            for (int col = 0; col < DIM; col++) {
                result = result * hash + this.grid[row][col].hashCode();
            }
        }
        return result;
    }

    /**
     * Makes the grid of the config as a string.
     * @return the grid of the config as a string
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int r = 0; r < DIM; r++) {
            for (int c = 0; c < DIM; c++) {
                result.append(grid[r][c]).append(" ");
            }
            result.append("\n");
        }

        return result.toString();
    }
}
