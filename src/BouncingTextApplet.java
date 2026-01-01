import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class BouncingTextApplet extends Applet implements Runnable {

    private String name;
    private int x;
    private Thread t;

    @Override
    public void init() {
        setSize(400, 200);
        setBackground(Color.BLACK);
        name = "Mekete Fekadu";
        x = 0;
    }

    @Override
    public void start() {
        t = new Thread(this);
        t.start();
    }

    @Override
    public void stop() {
        t = null;
    }

    @Override
    public void run() {
        while (Thread.currentThread() == t) {
            x += 10;
            if (x > getWidth()) {
                x = -getFontMetrics(getFont()).stringWidth(name);
            }
            repaint();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString(name, x, getHeight() / 2);
    }
}
