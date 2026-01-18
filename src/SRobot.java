import java.util.Random;

public class SRobot {

    SnakeNode head;
    SnakeNode tail;

    int targetX, targetY;
    int stuckCounter = 0;
    boolean isTargetMode = true;
    Random rand = new Random();

    public static int SCount; // Snake iç class'ındaki SCount'u buraya taşıyoruz

    public SRobot(int x, int y) {
        head = new SnakeNode(x, y);
        tail = head;
        NumberSnakes.map[x][y] = 'S';
    }

    public void selectTarget() {
        int tx, ty;
        do {
            tx = rand.nextInt(NumberSnakes.GRID_WIDTH);
            ty = rand.nextInt(NumberSnakes.GRID_HEIGHT);
        } while (!(NumberSnakes.map[tx][ty] == '1' || NumberSnakes.map[tx][ty] == '2' || NumberSnakes.map[tx][ty] == '3'));
        targetX = tx;
        targetY = ty;
        isTargetMode = true;
    }

    public void move() {
        if (isTargetMode) moveTowardsTarget();
        else moveRandomly();

        if (Trap.isInTrapArea(head.x, head.y)) {
            NumberSnakes.map[head.x][head.y] = ' ';
            SRobotManager.removeSRobot(this);
            SCount--;
            Player.score += 200;
        }
    }

    private void moveTowardsTarget() {
        int dx = Integer.compare(targetX, head.x);
        int dy = Integer.compare(targetY, head.y);

        int nextX = head.x + dx;
        int nextY = head.y + dy;

        if (canMoveTo(nextX, nextY)) {
            moveTo(nextX, nextY);
            stuckCounter = 0;
        } else {
            stuckCounter++;
            if (stuckCounter >= 25) {
                isTargetMode = false;
                stuckCounter = 0;
            }
        }
    }

    private void moveRandomly() {
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int i = 0; i < directions.length; i++) {
            int j = i + rand.nextInt(directions.length - i);
            int[] temp = directions[i];
            directions[i] = directions[j];
            directions[j] = temp;
        }

        boolean moved = false;
        for (int[] dir : directions) {
            int nx = head.x + dir[0];
            int ny = head.y + dir[1];
            if (canMoveTo(nx, ny)) {
                moveTo(nx, ny);
                moved = true;
                break;
            }
        }
        if (!moved) reverse();
    }

    private boolean canMoveTo(int x, int y) {
        if (x < 1 || x >= NumberSnakes.GRID_WIDTH - 1 || y < 1 || y >= NumberSnakes.GRID_HEIGHT - 1) return false;
        char cell = NumberSnakes.map[x][y];
        return cell == ' ' || cell == '1' || cell == '2' || cell == '3';
    }

    private void moveTo(int x, int y) {
        char cell = NumberSnakes.map[x][y];
        if (cell == '1' || cell == '2' || cell == '3') {
            grow(x, y);
        } else {
            NumberSnakes.map[tail.x][tail.y] = ' ';
            SnakeNode current = tail;
            while (current != head) {
                current.x = current.prev.x;
                current.y = current.prev.y;
                current = current.prev;
            }
            head.x = x;
            head.y = y;
            NumberSnakes.map[x][y] = 'S';
        }
    }

    private void grow(int x, int y) {
        SnakeNode newHead = new SnakeNode(x, y);
        newHead.next = head;
        head.prev = newHead;
        head = newHead;
        NumberSnakes.map[x][y] = 'S';
    }

    public void reverse() {
        SnakeNode current = head;
        SnakeNode prev = null;
        SnakeNode next = null;

        tail = head;

        while (current != null) {
            next = current.next;
            current.next = prev;
            current.prev = next;
            prev = current;
            current = next;
        }
        head = prev;
    }

    public void merge(SRobot other) {
        SnakeNode otherTail = other.tail;
        otherTail.next = head;
        head.prev = otherTail;
        other.tail = tail;
        head = other.head;
    }

    public SRobot splitFrom(SnakeNode collisionNode) {
        if (collisionNode == null || collisionNode.prev == null) return null;

        SnakeNode newHead = collisionNode.next;
        if (newHead == null) return null;

        collisionNode.next = null;
        newHead.prev = null;

        SRobot newSnake = new SRobot(newHead.x, newHead.y);
        newSnake.head = newHead;
        SnakeNode temp = newHead;
        while (temp.next != null) {
            temp = temp.next;
        }
        newSnake.tail = temp;

        return newSnake;
    }

    // İç class olarak Snake
    public static class Snake {
        public static int SCount;
    }
}
