import enigma.console.Console;
import enigma.core.Enigma;
import enigma.console.TextAttributes;
import java.awt.Color;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

class NumberSnakes {
    public static Console cn = Enigma.getConsole("console",120,40,13);
    public static final int GRID_WIDTH = 55;
    public static final int GRID_HEIGHT = 23;
    static Random rand = new Random();
    TextAttributes blue = new TextAttributes(Color.BLUE, Color.BLACK);
    TextAttributes red = new TextAttributes(Color.RED, Color.BLACK);
    TextAttributes white = new TextAttributes(Color.WHITE, Color.BLACK);

    public static int x;
    public static int y;

    static public char[][] map;

    public NumberSnakes() {
        map = new char[GRID_WIDTH][GRID_HEIGHT];
        for(int i=0;i<GRID_WIDTH;i++){
            for(int j=0;j<GRID_HEIGHT;j++){
                map[i][j]=' ';
            }
        }
        fillMapWithWalls();
        createMaze();
    }

    public static void UI(){
        cn.getTextWindow().setCursorPosition(62, 0);
        cn.getTextWindow().output("Input");
        cn.getTextWindow().setCursorPosition(62, 1);
        cn.getTextWindow().output("<<<<<<<<<<<<<<<");
        cn.getTextWindow().setCursorPosition(62, 2);
        Treasure.printInputQueue();
        cn.getTextWindow().setCursorPosition(62, 3);
        cn.getTextWindow().output("<<<<<<<<<<<<<<<");

        cn.getTextWindow().setCursorPosition(62, 5);
        cn.getTextWindow().output("Time : "+NumberSnakesTest.time);

        cn.getTextWindow().setCursorPosition(62, 7);
        cn.getTextWindow().output("---- Player ----");
        cn.getTextWindow().setCursorPosition(62, 8);
        cn.getTextWindow().output("Energy: "+Player.energy);
        cn.getTextWindow().setCursorPosition(62, 9);
        cn.getTextWindow().output("Life: "+Player.life);
        cn.getTextWindow().setCursorPosition(62, 10);
        cn.getTextWindow().output("Trap: "+Player.trap);
        cn.getTextWindow().setCursorPosition(62, 11);
        cn.getTextWindow().output("Score: "+Player.score);
        cn.getTextWindow().setCursorPosition(62, 13);
        cn.getTextWindow().output("----Computer----");
        cn.getTextWindow().setCursorPosition(62, 14);
        cn.getTextWindow().output("S Robot: "+ SRobot.Snake.SCount);
        cn.getTextWindow().setCursorPosition(62, 15);
        cn.getTextWindow().output("Score: "+CRobot.score);

        cn.getTextWindow().setCursorPosition(62, 17);
        cn.getTextWindow().output(""+NumberSnakesTest.gameUnit);
    }
    public void fillMapWithWalls(){
        for (int y = 0; y < GRID_HEIGHT; y++) {
            for (int x = 0; x < GRID_WIDTH; x++) {
                if (x == 0 || x == GRID_WIDTH - 1 || y == 0 || y == GRID_HEIGHT - 1) {
                    map[x][y] = '#';
                } else {
                    map[x][y] = ' ';
                }
            }
        }
    }
    public void createMaze() {
        try {
            loadMazeFromFile("maze.txt");
        } catch (IOException e) {
            System.out.println("Error loading maze file: " + e.getMessage());
        }
    }
    private void loadMazeFromFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;
        int lineNumber = 0;

        while ((line = reader.readLine()) != null && lineNumber < GRID_HEIGHT) {
            for (int i = 0; i < line.length() && i < GRID_WIDTH; i++) {
                if (line.charAt(i) == '#') {
                    map[i][lineNumber] = '#';
                }
            }
            lineNumber++;
        }

        reader.close();
    }
    public void printMaze() {
        for (int y = 0; y < GRID_HEIGHT; y++) {
            for (int x = 0; x < GRID_WIDTH; x++) {
                if (map[x][y] == 'P'){
                    cn.getTextWindow().output(map[x][y], blue);
                }
                else if(map[x][y] == 'C' || map[x][y] == 'S'){
                    cn.getTextWindow().output(map[x][y], red);
                }
                else{
                    cn.getTextWindow().output(map[x][y], white);
                }
            }
            cn.getTextWindow().setCursorPosition(0, y+1);
        }
    }
    public void placeInitialTreasures(){
        Random rnd = new Random();
        int counter = 0;

        while (counter < 30) {
            int x = rnd.nextInt(GRID_WIDTH);
            int y = rnd.nextInt(GRID_HEIGHT);

            if (map[x][y] == ' ') {
                int treasure = rnd.nextInt(3) + 1;
                map[x][y] = (char) ('0' + treasure); // int → char dönüşümü
                //queue.enqueue(treasure);
                counter++;
            }
        }
        Treasure.createInputQueue();
    }

    static public void placeRobot(){
        x = rand.nextInt(1, GRID_WIDTH-1);
        y = rand.nextInt(1,GRID_HEIGHT-1);
        while(map[x][y]=='#'){
            x = rand.nextInt(1, GRID_WIDTH-1);
            y = rand.nextInt(1, GRID_HEIGHT-1);
        }
        map[x][y] = 'C';
    }
}