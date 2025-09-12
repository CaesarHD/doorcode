package org.teencan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferStrategy;


public class Main {
    public static final Font FONT = new Font("Arial", Font.PLAIN, 24);
    private final static InputState gameInputState = new InputState();
    private final static GameStatus gameStatus = GameStatus.RUNNING;
    private static int fps = 0;
    private static Canvas canvas = new Canvas();
    private static int frames = 0;
    private final static int frameWidth = 1000;
    private final static int frameHeigh = 700;


    public static void main(String[] args) {
        initWindow();

        runGameLoop();
    }

    private static void initWindow() {
        JFrame jFrame = new JFrame();
        jFrame.setMinimumSize(new Dimension(frameWidth, frameHeigh));
        jFrame.add(canvas);
        jFrame.setVisible(true);
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        canvas.createBufferStrategy(2);

        jFrame.addKeyListener(new KeyAdapter() {
            final InputState localInputState = new InputState();

            @Override
            public void keyPressed(KeyEvent e) {
                String key = KeyEvent.getKeyText(e.getKeyCode());

                if (localInputState.isKeyReleased(key)) {
                    localInputState.setKeyPressed(key);
                    gameInputState.setKeyPressed(key);
                    System.out.println("pressed: " + key);
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                String key = KeyEvent.getKeyText(e.getKeyCode());

                if (localInputState.isKeyPressed(key)) {
                    localInputState.setKeyReleased(key);
                    gameInputState.setKeyReleased(key);
                    System.out.println("released: " + key);
                }
            }
        });
    }

    private static void runGameLoop() {
        Thread loop = new Thread(Main::gameLoop);
        loop.start();
    }
//
//
//    public static void gameLoop() {
//        long lastTime = System.nanoTime();
//        double ns = 1_000_000_000 / 60D;
//        double deltaTime = 0;
//        double lastFPSCheck = 0;
//
//        while (gameStatus == GameStatus.RUNNING) {
//            long currentTime = System.nanoTime();
//            deltaTime += currentTime - lastTime / ns;
//            lastTime = currentTime;
//
//            if (deltaTime >= 1) {
//                updateGame();
//                renderGame();
//
//                frames++;
//                deltaTime--;
//
//                long newFPSCheck = System.currentTimeMillis();
//                if (newFPSCheck - lastFPSCheck >= 800) {
//                    fps = (int) (frames * 1000.0 / (newFPSCheck - lastFPSCheck));
//                    frames = 0;
//                    lastFPSCheck = newFPSCheck;
//                }
//            }
//        }
//    }

    public static void gameLoop() {
        long lastTime = System.nanoTime();
        double nsPerUpdate = 1_000_000_000 / 60D;
        double deltaTime = 0;
        double deltaFPSTime = 0;
        long lastFPSTime = System.nanoTime();
        int fpsCounter = 0;

        while (gameStatus == GameStatus.RUNNING) {
            long currentTime = System.nanoTime();
            deltaTime += (currentTime - lastTime) / nsPerUpdate;
            deltaFPSTime += (double) (currentTime - lastFPSTime) / 1_000_000_000;
            lastTime = currentTime;

            lastFPSTime = currentTime;

            if(deltaFPSTime >= 0.2) {
                fps = (int) (fpsCounter / deltaFPSTime);
                fpsCounter = 0;
                deltaFPSTime -= 0.2;
            }


            if (deltaTime >= 1) {
                updateGame();
                renderGame();

                fpsCounter++;
                deltaTime--;
            }
        }
    }

    private static void updateGame() {

    }

    private static void renderGame() {
        BufferStrategy bufferStrategy = canvas.getBufferStrategy();

        //TODO: check if we can reuse the same Graphics object every frame
        Graphics2D drawGraphics2D = (Graphics2D) bufferStrategy.getDrawGraphics();

        drawGraphics2D.setColor(Color.WHITE);
        drawGraphics2D.fillRect(canvas.getX(), canvas.getY(), canvas.getWidth(), canvas.getHeight());

        showFps(drawGraphics2D);

        PlayerFactory playerFactory = new PlayerFactory();
        Player witch = playerFactory.makePlayer(Witch.class, 400, 400);
        witch.drawPlayerWithBoundingBox(drawGraphics2D);

        Player warrior = playerFactory.makePlayer(Warrior.class, 410, 400);
        warrior.drawPlayerWithBoundingBox(drawGraphics2D);



        try {
            Thread.sleep(15);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        bufferStrategy.show();

        drawGraphics2D.dispose();
    }


    private static void showFps(Graphics2D drawGraphics) {


        drawGraphics.setColor(Color.red);

        drawGraphics.setFont(FONT);
        drawGraphics.drawString(String.valueOf(fps), canvas.getWidth() - 50, 25);
    }


}