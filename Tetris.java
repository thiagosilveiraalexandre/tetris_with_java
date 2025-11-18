import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Tetris extends JFrame {
    private static final int SCREEN_WIDTH = 520;
    private static final int SCREEN_HEIGHT = 650;
    private static final int GAME_UPDATE_INTERVAL = 200;
    
    private Game game;
    private GamePanel gamePanel;
    private Timer gameTimer;
    
    public Tetris() {
        initUI();
    }
    
    private void initUI() {
        setTitle("Java Tetris");
        setSize(SCREEN_WIDTH, SCREEN_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        game = new Game();
        gamePanel = new GamePanel(game);
        add(gamePanel);
        
        setupTimer();
        setupKeyListener();
        
        setFocusable(true);
        requestFocusInWindow();
    }
    
    private void setupTimer() {
        gameTimer = new Timer(GAME_UPDATE_INTERVAL, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!game.isGameOver()) {
                    game.moveDown();
                    gamePanel.repaint();
                }
            }
        });
        gameTimer.start();
    }
    
    private void setupKeyListener() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (game.isGameOver()) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        game.setGameOver(false);
                        game.reset();
                        gamePanel.repaint();
                    }
                    return;
                }
                
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        game.moveLeft();
                        break;
                    case KeyEvent.VK_RIGHT:
                        game.moveRight();
                        break;
                    case KeyEvent.VK_DOWN:
                        game.moveDown();
                        game.updateScore(0, 1);
                        break;
                    case KeyEvent.VK_UP:
                        game.rotate();
                        break;
                    case KeyEvent.VK_SPACE:
                        game.hardDrop();
                        break;
                }
                gamePanel.repaint();
            }
        });
    }
}