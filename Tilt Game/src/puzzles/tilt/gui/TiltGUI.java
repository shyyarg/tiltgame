package puzzles.tilt.gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import puzzles.common.Observer;
import puzzles.tilt.model.TiltModel;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import java.io.File;

/**
 * The TIlt GUI.
 * @author Shinea Gray
 */

public class TiltGUI extends Application implements Observer<TiltModel, String> {
    /** The resources directory is located directly underneath the gui package */
    private final static String RESOURCES_DIR = "resources/";

    /** the Tilt model */
    private TiltModel model;

    /** dimensions of the puzzle */
    private int dim;

    /** message label at the top */
    private final Label msgLabel = new Label("Message ");
    /** the messages that will be displayed next to the label, text field */
    private final TextField msgTextField = new TextField();

    /** grid of buttons */
    private Button[][] buttonGrid;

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
     * symbol that there is a blocker
     */
    private final static String BLOCK = "*";

    /** images for the pieces on the board */
    private final Image greenDisk = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"green.png"));
    private final Image gridBlocks = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"gridblocks.png"));
    private final Image blueDisk = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"blue.png"));
    private final Image blockDisk = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"block.png"));
    private final Image hole = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"hole.png"));

    /** images for the arrows */
    private final Image upImage = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"up.png"));
    private final Image downImage = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"down.png"));
    private final Image rightImage = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"right.png"));
    private final Image leftImage = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"left.png"));

    /** image for background */
    private final Image skyImage = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"background.jpg"));

    /** file name */
    private String filename;

    /** the font */
    private final static javafx.scene.text.Font AHARONI = Font.font("Aharoni", FontWeight.BOLD,12);


    /**
     * Functions that sets up the model, dimensions of the puzzle, the buttonGrid and adds the GUI
     * as an observer.
     */
    public void init() {
        filename = getParameters().getRaw().getFirst();
        this.model = new TiltModel(filename);
        this.dim = model.getDimension();
        this.buttonGrid = new Button[dim][dim];
        this.model.addObserver(this);

        //message text field
        msgTextField.setMinSize(400,10);
        msgTextField.setEditable(false);

        //changing the font of the labels and buttons
        msgLabel.setFont(AHARONI);
        msgTextField.setFont(AHARONI);
    }

    /**
     * Rebuilds the grid pane/board when loading in a new puzzle.
     * @param base the grid pane that needs to be rebuilt
     */
    private void rebuildBoard(BorderPane base) {
        //create board as a grid pane
        GridPane board = new GridPane();

        //setting dimensions and button grid to match the new puzzle
        this.dim = model.getDimension();
        this.buttonGrid = new Button[dim][dim];

        //create buttons
        for (int r = 0; r < dim; r++){
            for (int c = 0; c < dim; c++){
                Button b = new Button();
                buttonGrid[r][c] = b;
                b.setMinSize(65, 65);
                b.setPadding(Insets.EMPTY);
                b.setBackground(Background.fill(Color.TRANSPARENT));
                b.setGraphic(new ImageView(gridBlocks));
                board.add(b,c,r);
            }
        }
        board.setAlignment(Pos.CENTER);
        base.setCenter(board);

    }

    /**
     * Function that sets up the arrows, changes the padding of the buttons, and how pretty they look.
     * Also changes the button actions.
     * @param leftArrow the left arrow button
     * @param rightArrow the right arrow button
     * @param upArrow the up arrow button
     * @param downArrow the down arrow button
     */
    private void setUpArrows(Button leftArrow, Button rightArrow, Button upArrow, Button downArrow) {
        leftArrow.setPadding(Insets.EMPTY);
        rightArrow.setPadding(Insets.EMPTY);
        upArrow.setPadding(Insets.EMPTY);
        downArrow.setPadding(Insets.EMPTY);


        leftArrow.setMinSize(65,617);
        rightArrow.setMinSize(65,617);
        upArrow.setMinSize(815,60);
        downArrow.setMinSize(815,60);

        //setting images of the direction buttons
        leftArrow.setGraphic(new ImageView(leftImage));
        rightArrow.setGraphic(new ImageView(rightImage));
        upArrow.setGraphic(new ImageView(upImage));
        downArrow.setGraphic(new ImageView(downImage));

        leftArrow.setBackground(Background.fill(Color.TRANSPARENT));
        rightArrow.setBackground(Background.fill(Color.TRANSPARENT));
        upArrow.setBackground(Background.fill(Color.TRANSPARENT));
        downArrow.setBackground(Background.fill(Color.TRANSPARENT));


        //setting actions for the tilt button
        upArrow.setOnAction(e -> model.tilt('N'));
        downArrow.setOnAction(e -> model.tilt('S'));
        leftArrow.setOnAction(e -> model.tilt('W'));
        rightArrow.setOnAction(e -> model.tilt('E'));
    }

    /**
     * Function that sets up the main buttons, their actions and makes them look pretty.
     * @param hint hint button
     * @param load load button
     * @param reset reset button
     * @param stage the stage
     * @param base the border pane
     */
    private void setUpMainButtons(Button hint, Button load, Button reset, Stage stage, BorderPane base) {
        //changing color of the main buttons ^
        hint.setBackground(Background.fill(Color.WHITE));
        load.setBackground(Background.fill(Color.WHITE));
        reset.setBackground(Background.fill(Color.WHITE));

        //setting the action for the main buttons
        hint.setOnAction(e -> this.model.getHint());
        load.setOnAction(e -> {
            //create a new FileChooser
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Load a puzzle.");

            //open up a window for the user to interact with.
            try {
                fileChooser.setInitialDirectory(new File(System.getProperty("user.dir")+"/data/tilt"));
                File selectedFile = fileChooser.showOpenDialog(stage);
                if (selectedFile != null) {
                    filename = selectedFile.getPath();
                    model.loadPuzzleFromFile(filename);
                    rebuildBoard(base);
                    update(this.model, "The File " + selectedFile.getName() + " Has Been Loaded");
                }

            } catch (NullPointerException error) {
                System.out.println("No file selected!");
                msgTextField.setText("Failure to Load File.");
            }
        });
        reset.setOnAction(e -> this.model.reset());
        //changing the font
        hint.setFont(AHARONI);
        load.setFont(AHARONI);
        reset.setFont(AHARONI);
    }


    @Override
    public void start(Stage stage) throws Exception {

        //create boarder pane
        BorderPane base = new BorderPane();

        //creating a v-box for the top of the borderpane base and the bottom
        VBox topSection = new VBox();
        VBox bottomSection = new VBox();

        //v-box for the message label and the text field
        HBox messageSection = new HBox();
        messageSection.getChildren().addAll(msgLabel,msgTextField);

        //creating buttons for arrows and the size
        Button leftArrow = new Button("");
        Button rightArrow = new Button("");
        Button upArrow = new Button("");
        Button downArrow = new Button("");
        setUpArrows(leftArrow, rightArrow, upArrow, downArrow);

        //putting left arrow and right arrow in separate h-boxes
        VBox leftBox = new VBox();
        VBox rightBox = new VBox();
        leftBox.getChildren().add(leftArrow);
        rightBox.getChildren().add(rightArrow);


        //creating the buttons for hint, load, and reset
        Button hint = new Button("Hint");
        Button load = new Button("Load");
        Button reset = new Button("Reset");
        setUpMainButtons(hint, load, reset, stage, base);

        //creating a h-box for the these ^ buttons and adding them
        HBox mainButtons = new HBox(5);
        mainButtons.getChildren().addAll(load,reset,hint);


        //creating the grid pane for the center, the board
        GridPane board = new GridPane();
        for (int r = 0; r < dim; r++){
            for (int c = 0; c < dim; c++){
                Button b = new Button();
                buttonGrid[r][c] = b;
                b.setMinSize(65, 65);
                b.setPadding(Insets.EMPTY);
                b.setBackground(Background.fill(Color.TRANSPARENT));
                b.setGraphic(new ImageView(gridBlocks));
                board.add(b,c,r);
            }
        }

        //setting up the top and bottom section
        topSection.getChildren().addAll(messageSection,upArrow);
        bottomSection.getChildren().addAll(downArrow,mainButtons);


        //aligning things
        topSection.setAlignment(Pos.CENTER);
        leftBox.setAlignment(Pos.CENTER_RIGHT);
        rightBox.setAlignment(Pos.CENTER_LEFT);
        mainButtons.setAlignment(Pos.CENTER);
        bottomSection.setAlignment(Pos.CENTER);
        board.setAlignment(Pos.CENTER);
        messageSection.setAlignment(Pos.CENTER);

        //adding the top and bottom sections to borderpane/base, also adding the board/grid pane and
        //left and right
        base.setTop(topSection);
        base.setBottom(bottomSection);
        base.setCenter(board);
        base.setLeft(leftBox);
        base.setRight(rightBox);


        //sets up the puzzle
        update(this.model, "Loaded the file " + filename);

        //background image
        Group group = new Group();
        group.getChildren().addAll(new ImageView(skyImage),base);

        //store the border pane into the scene and display it
        Scene scene = new Scene(group,500,300);


        //stage related things
        stage.setScene(scene);
        stage.setTitle("Tilt GUI");
        stage.setWidth(829);
        stage.setHeight(825);
        stage.setResizable(false);


        stage.show();
    }

    /**
     * A loop that updates the pieces of the GUI board based on the board from the models' config.
     * Also changes the text field with game updates.
     * @param tiltModel the object that wishes to inform this object
     *                about something that has happened.
     * @param message optional data the server.model can send to the observer
     *
     */
    @Override
    public void update(TiltModel tiltModel, String message) {
        for (int r= 0; r < dim; r++){
            for (int c= 0; c < dim; c++){
                if (model.getCurrentConfig().getGrid()[r][c].equals(BLUEPIECE)){
                    buttonGrid[r][c].setGraphic(new ImageView(blueDisk));
                }
                else if (model.getCurrentConfig().getGrid()[r][c].equals(GREENPIECE)){
                    buttonGrid[r][c].setGraphic(new ImageView(greenDisk));
                }
                else if (model.getCurrentConfig().getGrid()[r][c].equals(HOLE)){
                    buttonGrid[r][c].setGraphic(new ImageView(hole));
                }
                else if (model.getCurrentConfig().getGrid()[r][c].equals(SPACE)){
                    buttonGrid[r][c].setGraphic(new ImageView(gridBlocks));
                }
                else if (model.getCurrentConfig().getGrid()[r][c].equals(BLOCK)){
                    buttonGrid[r][c].setGraphic(new ImageView(blockDisk));
                }
            }
        }
        msgTextField.setText(message);

    }

    /**
     * Runs the GUI.
     * @param args file name
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java TiltGUI filename");
            System.exit(0);
        } else {
            Application.launch(args);
        }
    }
}
