import java.util.LinkedList;

public class Trap {
    int x, y;
    int placedTime;

    public Trap(int x, int y, int time) {
        this.x = x;
        this.y = y;
        this.placedTime = time;
    }

    public static LinkedList<Trap> activeTraps = new LinkedList<>();

    public static void placeTrap(int x, int y, int time) {
        NumberSnakes.map[x][y] = '=';
        activeTraps.add(new Trap(x, y, time));
    }

    public static void updateTraps(int currentTime) {
        // Tuzak süresi dolanları sil
        activeTraps.removeIf(trap -> {
            if (currentTime - trap.placedTime >= 10) {
                NumberSnakes.map[trap.x][trap.y] = ' ';
                return true;
            }
            return false;
        });
    }

    public static boolean isInTrapArea(int x, int y) {
        for (Trap trap : activeTraps) {
            if (Math.abs(trap.x - x) <= 1 && Math.abs(trap.y - y) <= 1) {
                return true;
            }
        }
        return false;
    }
}
