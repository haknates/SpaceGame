import javax.imageio.ImageIO;
import javax.imageio.stream.FileImageInputStream;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

class Fire {
    private int x;
    private int y;

    public Fire(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }


    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

public class Game extends JPanel implements KeyListener, ActionListener {

    Timer timer = new Timer(5,this);

    private int elapsedTime = 0;
    private int spentFire = 0;

    private BufferedImage image;

    private ArrayList<Fire> fires = new ArrayList<>();


    private int fireDirY = 5;

    private int ballX = 0;

    private int ballDirX = 2;

    private int spaceShipX = 0;

    private int dirSpaceX = 20;

    public boolean control(){

        for (Fire fire : fires) {

            if (new Rectangle(fire.getX(),fire.getY(),10,20).intersects(new Rectangle(ballX, 0,20,20))) {
                return true;
            }

        }
        return false;

    }


    public Game() {
        try {
            image = ImageIO.read(new FileImageInputStream(new File("spaceShip.png")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        setBackground(Color.BLACK);

        timer.start();

    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        elapsedTime += 5;

        g.setColor(Color.red);

        g.fillOval(ballX, 0, 20, 20);

        g.drawImage(image, spaceShipX, 490, image.getWidth()/10, image.getHeight()/10, this);

        for (Fire fire : fires) {
            if (fire.getY() < 0 ) {
                fires.remove(fire);
            }
        }

        g.setColor(Color.BLUE);

        for (Fire fire : fires) {
            g.fillRect(fire.getX(), fire.getY(), 10, 20);
        }
        if (control()) {
            timer.stop();
            String message = "You Win...\n" +
                    "Spent Fire : " +spentFire +
                    "\nElapsed Time : " + elapsedTime/1000.0 + " saniye";

            JOptionPane.showMessageDialog(this, message);
            System.exit(0);

        }
    }

    @Override
    public void repaint() {
        super.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for (Fire fire : fires) {
            fire.setY(fire.getY() - fireDirY);
        }

        ballX += ballDirX;

        if (ballX >= 750) {
            ballDirX = -ballDirX;
        }
        if (ballX <= 0) {
            ballDirX = -ballDirX;
        }

        repaint();

    }

    @Override
    public void keyTyped(KeyEvent e) {


    }

    @Override
    public void keyPressed(KeyEvent e) {

        int c = e.getKeyCode();

        if (c == KeyEvent.VK_LEFT) {
            if (spaceShipX <= 0) {
                spaceShipX = 0;
            }
            else {
                spaceShipX -= dirSpaceX;
            }

        }
        else if (c == KeyEvent.VK_RIGHT) {
            if (spaceShipX >= 750) {
                spaceShipX = 750;
            }
            else {
                spaceShipX += dirSpaceX;
            }
        } else if (c == KeyEvent.VK_CONTROL) {

            fires.add(new Fire(spaceShipX+15,470));

            spentFire++;

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
