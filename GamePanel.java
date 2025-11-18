import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private Game game;
    
    public GamePanel(Game game) {
        this.game = game;
        setBackground(Colors.darkBlue);
        setPreferredSize(new Dimension(500, 620));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        g.setColor(Colors.white);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Score", 320, 50);
        g.drawString("Next", 320, 200);
        
        if (game.isGameOver()) {
            g.drawString("GAME OVER", 320, 450);
        }
        
        g.setColor(Colors.lightBlue);
        g.fillRoundRect(320, 55, 170, 60, 10, 10);
        
        g.setColor(Colors.white);
        g.drawString(String.valueOf(game.getScore()), 380, 95);
        
        g.setColor(Colors.lightBlue);
        g.fillRoundRect(320, 215, 170, 180, 10, 10);
        
        game.draw(g);
    }
}