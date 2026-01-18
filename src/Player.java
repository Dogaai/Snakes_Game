import enigma.core.Enigma;
import enigma.event.TextMouseEvent;
import enigma.event.TextMouseListener;


import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class Player {
    public enigma.console.Console cn = Enigma.getConsole("Mouse and Keyboard");
    public TextMouseListener tmlis;
    public KeyListener klis;

    static public int energy = 1000;
    static public int life = 1000;
    static public int trap = 0;
    static public int score = 0;

    public int px, py;

    // ------ Standard variables for mouse and keyboard ------
    public int mousepr;          // mouse pressed?
    public int mousex, mousey;   // mouse text coords.
    public int keypr;   // key pressed?
    public int rkey;    // key (for press/release)
    // ----------------------------------------------------

    public Player(){   // --- Constructor

        // ------ Standard code for mouse and keyboard ------ Do not change
        Random rnd = new Random();

        tmlis = new TextMouseListener() {
            public void mouseClicked(TextMouseEvent arg0) {}
            public void mousePressed(TextMouseEvent arg0) {
                // Disabled mouse input by not setting mousepr
            }
            public void mouseReleased(TextMouseEvent arg0) {}
        };
        cn.getTextWindow().addTextMouseListener(tmlis);

        klis = new KeyListener() {
            public void keyTyped(KeyEvent e) {}
            public void keyPressed(KeyEvent e) {
                if (keypr == 0) {
                    keypr = 1;
                    rkey = e.getKeyCode();
                }
            }
            public void keyReleased(KeyEvent e) {}
        };
        cn.getTextWindow().addKeyListener(klis);
        // ----------------------------------------------------

        int px = rnd.nextInt(1, NumberSnakes.GRID_WIDTH - 1);
        int py = rnd.nextInt(1, NumberSnakes.GRID_HEIGHT - 1);
        while (true) {
            if (NumberSnakes.map[px][py] == '#') {
                px = rnd.nextInt(1, NumberSnakes.GRID_WIDTH - 1);
                py = rnd.nextInt(1, NumberSnakes.GRID_HEIGHT - 1);
            }
            else break;
        }
        NumberSnakes.map[px][py] = 'P';
        this.px = px;
        this.py = py;
    }

    public void updatePlayer(){
        if (keypr == 1) {
            if (rkey == KeyEvent.VK_LEFT && NumberSnakes.map[px - 1][py] != '#' && NumberSnakes.map[px - 1][py] != 'S' && NumberSnakes.map[px - 1][py] != 'C' && NumberSnakes.map[px - 1][py] != '='){
                NumberSnakes.map[px][py] = ' ';
                px -= 1;
                treasureCollection();
                energy--;
            }
            if (rkey == KeyEvent.VK_RIGHT && NumberSnakes.map[px + 1][py] != '#' && NumberSnakes.map[px +1][py] != 'S' && NumberSnakes.map[px +1][py] != 'C' && NumberSnakes.map[px +1][py] != '='){
                NumberSnakes.map[px][py] = ' ';
                px += 1;
                treasureCollection();
                energy--;
            }
            if (rkey == KeyEvent.VK_UP && NumberSnakes.map[px][py - 1] != '#'&& NumberSnakes.map[px][py - 1] != 'S' && NumberSnakes.map[px][py - 1] != 'C' && NumberSnakes.map[px][py - 1] != '='){
                NumberSnakes.map[px][py] = ' ';
                py -= 1;
                treasureCollection();
                energy--;
            }
            if (rkey == KeyEvent.VK_DOWN && NumberSnakes.map[px][py + 1] != '#'&& NumberSnakes.map[px][py + 1] != 'S' && NumberSnakes.map[px][py + 1] != 'C' && NumberSnakes.map[px][py + 1] != '='){
                NumberSnakes.map[px][py] = ' ';
                py += 1;
                treasureCollection();
                energy--;
            }
            if (rkey == KeyEvent.VK_SPACE && Player.trap > 0 && NumberSnakes.map[px][py + 1] == ' ') {
                Trap.placeTrap(px, py + 1, NumberSnakesTest.time);  // YENİ SATIR
                Player.trap--;
            }


            NumberSnakes.map[px][py] = 'P';
            keypr = 0;
        }
    }
    private void treasureCollection(){
        if(NumberSnakes.map[px][py] == '1'){
            score += 1;
            energy += 50;
        }
        else if(NumberSnakes.map[px][py] == '2'){
            score += 4;
            energy += 150;
        }
        else if(NumberSnakes.map[px][py] == '3'){
            score += 16;
            energy += 250;
        }
        else if(NumberSnakes.map[px][py] == '@'){
            trap++;
        }
    }
}