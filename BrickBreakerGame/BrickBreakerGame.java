
package brick.breaker.game;

import java.awt.BorderLayout;
import javax.swing.JFrame;

public class BrickBreakerGame extends JFrame{
    BrickBreakerGame(){
        setBounds(250,100,800,620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Brick Breaker Game");
        setLayout(new BorderLayout());
        setResizable(false);
        GamePanel game = new GamePanel();
        add(game);
        setVisible(true);
        
        game.setFocusable(true);
        game.requestFocus();
        game.requestFocusInWindow();
    }
    public static void main(String[] args) {
        new BrickBreakerGame();
    }
    
}
