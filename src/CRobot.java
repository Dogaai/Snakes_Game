import enigma.console.Console;

import java.util.Random;

public class CRobot {

    static class Point {
        int x, y;
        Point parent;

        Point(int x, int y, Point parent) {
            this.x = x;
            this.y = y;
            this.parent = parent;
        }
    }

    public int cRobotX, cRobotY;
    private char[][] maze;
    private Console cn;
    public Point destination;
    private Stack path;

    static public int score;

    public CRobot(char[][] maze, Console cn) {
        this.maze = maze;
        this.cn = cn;
    }
    public void findPath(int startX, int startY, int targetX, int targetY){
        boolean[][] visited = new boolean[NumberSnakes.GRID_WIDTH][NumberSnakes.GRID_HEIGHT];
        Stack stack = new Stack(10000);
        stack.push(new Point(startX, startY, null));
        destination = null;

        int[][] directions = {
                {1, 0},  // alt
                {0, 1},   // sağ
                {0, -1}, // sol
                {-1, 0} // üst
        };


        while (!stack.isEmpty()) {
            Point current = (Point)stack.pop();

            if(!visited[current.x][current.y]) {
                visited[current.x][current.y] = true;
            }

            if (current.x == targetX && current.y == targetY) {
                destination = current;
                break;
            }

            for (int[] dir : directions) {
                int nx = current.x + dir[0];
                int ny = current.y + dir[1];

                if (isValid(nx, ny, visited)) {
                    stack.push(new Point(nx, ny, current));
                }
            }
        }


        path = new Stack(10000);
        Point current = destination;
        while (current != null){
            path.push(current);
            current = current.parent;
        }
        if(!path.isEmpty()){
            path.pop();
        }
    }
    public void moveOnce() {
        if (path == null) {
            System.out.println("No path available");
            return;
        }


        if (!path.isEmpty()) {
            Point nextStep = (Point)path.pop();

            // Safety check - make sure the next step is valid
            if (isValid(nextStep.x, nextStep.y, new boolean[NumberSnakes.GRID_WIDTH][NumberSnakes.GRID_HEIGHT])) {
                NumberSnakes.map[cRobotX][cRobotY] = ' ';

                cRobotX = nextStep.x;
                cRobotY = nextStep.y;

                // Check for treasure collection
                if (maze[cRobotX][cRobotY] == '1') CRobot.score++;
                if (maze[cRobotX][cRobotY] == '2') CRobot.score += 4;
                if (maze[cRobotX][cRobotY] == '3') CRobot.score += 16;
                if (maze[cRobotX][cRobotY] == '@') CRobot.score += 50;

                NumberSnakes.map[cRobotX][cRobotY] = 'C';
            } else {
                System.out.println("Next step is no longer valid, recalculating path");
                // The path became invalid - recalculate in the next game cycle
                path = null;
            }
        } else {
            // Path is empty but we haven't reached the target - might be stuck
            if (cRobotX != NumberSnakesTest.targetX || cRobotY != NumberSnakesTest.targetY) {
                System.out.println("Path exhausted but target not reached");
            }
            path = null;
        }
    }
    private boolean isValid(int x, int y, boolean[][] visited) {
        if (x < 0 || y < 0 || x >= NumberSnakes.GRID_WIDTH || y >= NumberSnakes.GRID_HEIGHT) return false;
        if (maze[x][y] == '#' || visited[x][y]) return false; //Harita için
        if (maze[x][y] == 'P' || maze[x][y] == 'S') return false;  //Engeller için
        return true;
    }

    static public void selectTarget(){
        Random rnd = new Random();
        do {
            NumberSnakesTest.targetX = rnd.nextInt(1,NumberSnakes.GRID_WIDTH - 1);
            NumberSnakesTest.targetY = rnd.nextInt(1, NumberSnakes.GRID_HEIGHT - 1);
        }
        while(!(NumberSnakes.map[NumberSnakesTest.targetX][NumberSnakesTest.targetY] == '1' ||
                NumberSnakes.map[NumberSnakesTest.targetX][NumberSnakesTest.targetY] == '2' ||
                NumberSnakes.map[NumberSnakesTest.targetX][NumberSnakesTest.targetY] == '3' ||
                NumberSnakes.map[NumberSnakesTest.targetX][NumberSnakesTest.targetY] == '@'));
    }
}