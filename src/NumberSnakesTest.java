import java.util.LinkedList;
import java.util.Random;

public class NumberSnakesTest {
    public static int time = 0;
    public static int gameUnit = 0;

    public static int targetX = -99;
    public static int targetY = -99;

    public static void main(String[] args) throws Exception {
        NumberSnakes game = new NumberSnakes();
        game.placeInitialTreasures();

        Player player = new Player();
        CRobot cRobot = new CRobot(NumberSnakes.map, NumberSnakes.cn);
        game.placeRobot();
        cRobot.cRobotX = NumberSnakes.x;
        cRobot.cRobotY = NumberSnakes.y;

        // Başlangıçta 3 SRobot üret
        for (int i = 0; i < 3; i++) {
            int sx = new Random().nextInt(NumberSnakes.GRID_WIDTH);
            int sy = new Random().nextInt(NumberSnakes.GRID_HEIGHT);
            if (NumberSnakes.map[sx][sy] == ' ') {
                SRobot s = new SRobot(sx, sy);
                SRobotManager.addSRobot(s);
                SRobot.Snake.SCount++;
            }
        }

        // High score yükle
        HighScoreManager.loadFromFile("highscore.txt");

        while (true) {
            NumberSnakes.cn.getTextWindow().setCursorPosition(0, 0); // ekranı temizlemeden güncelle
            game.printMaze();
            NumberSnakes.UI();

            // Oyuncu hareketi (enerji durumuna göre)
            if (Player.energy > 0 || gameUnit % 2 == 0) {
                player.updatePlayer();
                if (Player.energy > 0) Player.energy--; // Enerji tüketimi
            }

            // C Robot her 4 adımda bir hareket eder
            if (gameUnit % 4 == 0) {
                // Hedef güncelle
                if (targetX == -99 || targetY == -99 || (cRobot.cRobotX == targetX && cRobot.cRobotY == targetY)) {
                    CRobot.selectTarget();
                    cRobot.findPath(cRobot.cRobotX, cRobot.cRobotY, targetX, targetY);
                }

                // Hareket ettir
                cRobot.moveOnce();

                // S Robotları hareket ettir ve çarpışma kontrolü yap
                SRobotManager.moveAll();
                SRobotManager.checkCollisions();
            }

            // Tuzakları güncelle
            Trap.updateTraps(time);

            // Tuzak içindeki SRobotları yok et
            LinkedList<SRobot> toRemove = new LinkedList<>();
            for (SRobot s : SRobotManager.getRobots()) {
                if (Trap.isInTrapArea(s.head.x, s.head.y)) {
                    NumberSnakes.map[s.head.x][s.head.y] = ' ';
                    Player.score += 200;
                    SRobot.Snake.SCount--;
                    toRemove.add(s);
                }
            }
            for (SRobot s : toRemove) {
                SRobotManager.removeSRobot(s);
            }

            // Oyun bitiş kontrolü
            if (Player.life <= 0) {
                break;
            }

            // Süre ve oyun birimi
            Thread.sleep(100);
            gameUnit++;
            if (gameUnit % 10 == 0) time++;
            if (gameUnit % 20 == 0) Treasure.placeNewTreasures();
        }

        // Oyun bittiğinde high score güncelle
        NumberSnakes.cn.getTextWindow().setCursorPosition(0, 25);
        System.out.println("\nGAME OVER! Please enter your name:");
        String name = System.console().readLine();
        HighScoreManager.update(name, Player.score);
        HighScoreManager.saveToFile("highscore.txt");
        HighScoreManager.showScores();
    }
}
