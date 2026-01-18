import java.util.LinkedList;

public class SRobotManager {
    private static LinkedList<SRobot> sRobots = new LinkedList<>();

    public static void addSRobot(SRobot robot) {
        sRobots.add(robot);
    }

    public static void moveAll() {
        for (SRobot s : sRobots) {
            s.move();
        }
    }

    public static LinkedList<SRobot> getRobots() {
        return sRobots;
    }

    public static void removeSRobot(SRobot s) {
        sRobots.remove(s);
    }
    public static void checkCollisions() {
        LinkedList<SRobot> toRemove = new LinkedList<>();

        for (int i = 0; i < sRobots.size(); i++) {
            SRobot s1 = sRobots.get(i);
            for (int j = i + 1; j < sRobots.size(); j++) {
                SRobot s2 = sRobots.get(j);

                // Head-to-head collision
                if (s1.head.x == s2.head.x && s1.head.y == s2.head.y) {
                    NumberSnakes.map[s1.head.x][s1.head.y] = ' ';
                    toRemove.add(s1);
                    toRemove.add(s2);
                    SRobot.Snake.SCount -= 2;
                    break;
                }

                // s1 -> s2'ye çarptı mı?
                SnakeNode part = s2.head.next; // head harici
                int partIndex = 1;
                while (part != null) {
                    if (s1.head.x == part.x && s1.head.y == part.y) {
                        if (partIndex == 1) {
                            // çarptığı yer 1 → birleştir
                            s1.merge(s2);
                            toRemove.add(s2);
                            SRobot.Snake.SCount--;
                        } else {
                            // çarptığı yer 2 veya 3 → böl ve tersle
                            SRobot newS = s2.splitFrom(part);
                            if (newS != null) {
                                sRobots.add(newS);
                            }
                            s1.reverse();
                            if (newS != null) newS.reverse();
                        }
                        break;
                    }
                    part = part.next;
                    partIndex++;
                }
            }
        }

        for (SRobot s : toRemove) {
            sRobots.remove(s);
        }
    }


}
