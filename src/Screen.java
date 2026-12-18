import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

public class Screen {

    public static final int WIDTH = 80;
    public static final int HEIGHT = 20;

    private static final int INFO_WIDTH = 28;
    private static final int LOG_LINES = 8;
    private static final String CLEAR_CODE = "\033[H\033[2J";

    private final Player player;
    private final Player enemy;
    private final PrintStream terminal;
    private final ArrayList<String> log;

    public Screen(Player player, Player enemy) {
        if (player == null || enemy == null) {
            throw new IllegalArgumentException("Screen needs both a player and an enemy");
        }

        this.player = player;
        this.enemy = enemy;
        this.log = new ArrayList<String>();

        Sprite playerSprite = player.getCharacter().getSprite();
        Sprite enemySprite = enemy.getCharacter().getSprite();

        if (playerSprite != null) {
            playerSprite.setScreen(this);
        }

        if (enemySprite != null) {
            enemySprite.setScreen(this);
        }

        this.terminal = System.out;
        System.setOut(new PrintStream(new LogStream(), true));
    }

    public void render() {
        char[][] canvas = new char[HEIGHT][WIDTH];

        for (int row = 0; row < HEIGHT; row++) {
            for (int col = 0; col < WIDTH; col++) {
                canvas[row][col] = ' ';
            }
        }

        Sprite enemySprite = enemy.getCharacter().getSprite();
        Sprite playerSprite = player.getCharacter().getSprite();

        if (enemySprite != null) {
            draw(canvas, enemySprite,
                    WIDTH - enemySprite.getWidth() - 3, 3);
        }

        if (playerSprite != null) {
            draw(canvas, playerSprite,
                    3, HEIGHT - playerSprite.getHeight() - 1);
        }

        drawInfo(canvas, enemy, 1, 1);
        drawInfo(canvas, player, WIDTH - INFO_WIDTH - 1, HEIGHT - 4);

        StringBuilder frame = new StringBuilder();
        frame.append(CLEAR_CODE);

        for (String line : log) {
            frame.append(line).append("\n");
        }

        String border = "+" + "-".repeat(WIDTH) + "+\n";
        frame.append(border);

        for (char[] row : canvas) {
            frame.append("|").append(row).append("|\n");
        }

        frame.append(border);

        terminal.print(frame);
        terminal.flush();
    }

    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void drawInfo(char[][] canvas, Player owner, int col, int row) {
        Character c = owner.getCharacter();

        writeText(canvas, col, row,
                c.getName() + " (" + owner.getName() + ")  Lv" + c.getLevel());
        writeText(canvas, col, row + 1,
                "HP:" + c.getHealth() + "/" + c.getMaxHp());
        writeText(canvas, col, row + 2,
                c.getType() + (c.isFainted() ? "  FAINTED" : ""));
    }

    private void draw(char[][] canvas, Sprite sprite, int x, int y) {
        if (sprite == null) {
            return;
        }

        String[] art = sprite.getArt();

        int startX = x + sprite.getOffsetX();
        int startY = y + sprite.getOffsetY();

        for (int row = 0; row < art.length; row++) {
            for (int col = 0; col < art[row].length(); col++) {
                char c = art[row].charAt(col);

                int canvasRow = startY + row;
                int canvasCol = startX + col;

                boolean onCanvas = canvasRow >= 0
                        && canvasRow < canvas.length
                        && canvasCol >= 0
                        && canvasCol < canvas[canvasRow].length;

                if (c != ' ' && onCanvas) {
                    canvas[canvasRow][canvasCol] = c;
                }
            }
        }
    }

    private static void writeText(char[][] canvas, int col, int row, String text) {
        if (row < 0 || row >= canvas.length) {
            return;
        }

        for (int i = 0; i < text.length() && col + i < canvas[row].length; i++) {
            if (col + i >= 0) {
                canvas[row][col + i] = text.charAt(i);
            }
        }
    }

    private class LogStream extends OutputStream {
        private final ByteArrayOutputStream currentLine = new ByteArrayOutputStream();

        @Override
        public void write(int b) {
            write(new byte[] { (byte) b }, 0, 1);
        }

        @Override
        public void write(byte[] bytes, int offset, int length) {
            terminal.write(bytes, offset, length);
            terminal.flush();

            for (int i = offset; i < offset + length; i++) {
                if (bytes[i] == '\n') {
                    log.add(currentLine.toString());

                    if (log.size() > LOG_LINES) {
                        log.remove(0);
                    }

                    currentLine.reset();
                } else if (bytes[i] != '\r') {
                    currentLine.write(bytes[i]);
                }
            }
        }

        @Override
        public void flush() {
            terminal.flush();
        }
    }
}