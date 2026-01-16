
package brick.breaker.game;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements KeyListener{
    int panelPosx = 320,panelPosy=540;
    int dirX=10;
    int speedX=6,speedY=-6,ballSize=20;
    int ballX=360,ballY=520,panelWidth=100,panelHeight =20;
    Rectangle ballRect,paddleRect;
    Timer timer;
    int rows = 10,cols = 11 , brickWidth = 60,brickHeight = 18;
    int map[][] = new int[21][21];
    Color brickColors[][] = new Color[21][21];
    int totalBricks = rows*cols;
    Image img;
    JLabel lbl,lbl1;
    int lives = 3 , score = 0;
    int Score = 0;
    GamePanel(){
        this.setBackground(Color.BLACK);
        addKeyListener(this);
        timer = new Timer(40,(e)->{
            moveBall();
        });
        ballRect = new Rectangle(ballX,ballY,ballSize,ballSize);
        paddleRect = new Rectangle(panelPosx,panelPosy,panelWidth,panelHeight);
        
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                map[i][j]=1;
                brickColors[i][j] = Color.BLACK;
            }
        }
        img = new ImageIcon(
                getClass().getResource("heart.png")
        ).getImage();
        
        setLayout(null);
        lbl = new JLabel("3");
        lbl.setFont(new Font("Arial",Font.BOLD,20));
        lbl.setBounds(580,10,25,25);
        lbl.setForeground(Color.WHITE);
        add(lbl);
        
        lbl1 = new JLabel("Score 0");
        lbl1.setFont(new Font("Arial",Font.BOLD,20));
        lbl1.setBounds(610,10,115,25);
        lbl1.setForeground(Color.WHITE);
        add(lbl1);
        
    }
    public void resetBallAndPaddle(){
        panelPosx = 320;
        panelPosy=540;
        ballSize=20;
        ballX=360;ballY=520;
        ballRect.setLocation(ballX,ballY);
        speedX=6;
        speedY=-6;
        panelPosx = 320;
        panelPosy=540;
        paddleRect.setLocation(panelPosx,panelPosy);
        repaint();
    }
    public void restartGame(){
        
        Score = 0;
        lives = 3;
        lbl.setText(""+lives);
        speedX=6;
        speedY=-6;
        lbl1.setText("score : "+Score);
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                brickColors[i][j] = Color.BLACK;
                map[i][j]=1;
            }   
        }
        resetBallAndPaddle();
    }
    private void moveBall(){
        ballX+=speedX;
        ballY+=speedY;
        if(ballX<=0 || ballX>=this.getWidth()-ballSize){
            speedX=-speedX;
        }
        if(ballY<=0){
            speedY=-speedY;
        }
        ballRect.setLocation(ballX,ballY);
        
        if(ballRect.intersects(paddleRect)){
            
            speedY=-speedY;
            
        }
        if(ballY>610){
            timer.stop();
            lives--;
            lbl.setText(""+lives);
            resetBallAndPaddle();
            if(lives==0 && totalBricks !=0){
                timer.stop();
                int x = JOptionPane.showConfirmDialog(this,
                        "You lost the game ! \n Your score is "+Score+"\n Do u want to play again ? ",
                        "Confirm",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );
                if(x==JOptionPane.YES_OPTION){
                    restartGame();
                }else if(x==JOptionPane.NO_OPTION){
                    System.exit(0);
                }
                return;
            }
        }
        isBallCollidedWithBrick();
        repaint();
    }
    private void isBallCollidedWithBrick(){
        int xpos= 90,ypos = 60;
        int rowno = 0,colno = 0;
        for(int i=0;i<rows;i++){
            xpos= 90;   colno = 0;
            A:for(int j=0;j<cols;j++){
                if(map[i][j]>0){
                    Rectangle r = new Rectangle(xpos-1,ypos-1,brickWidth+1,brickHeight+1);
                    if(ballRect.intersects(r)){   
                        map[i][j] = -1;
                        totalBricks--;
                        Score++;
                        lbl1.setText("Score : "+Score);
                        if(totalBricks==0){
                            timer.stop();
                        }
                        if(ballX<=r.x || ballX>=r.x+brickWidth){
                            speedX=-speedX;
                        }else{
                            speedY = -speedY;
                        }
                        
                        repaint();
                        return;
                    }
                }
                colno++;
                xpos+=54;
            }
            rowno++;
            ypos+=25;
        }
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
          Graphics2D g2d = (Graphics2D) g;
        
        // ball
        g.setColor(Color.PINK);
        g.fillOval(ballX,ballY,ballSize,ballSize);
        
        // lives (heart image)
        g.drawImage(img,550,10,25,25, this);
        
        // paddle 
        g.setColor(Color.YELLOW);
        g.fillRoundRect(panelPosx,panelPosy,panelWidth,panelHeight,20,20);
        int xpos= 90,ypos = 60;
        Color clr = new Color(200,123,56);
        for(int i=0;i<rows;i++){
            xpos = 90;
            for(int j=0;j<cols;j++){
                if(map[i][j]>0){
                    int x = (int)(Math.random()*255);
                    int y = (int)(Math.random()*255);
                    int z = (int)(Math.random()*255);
                    clr = new Color(x,y,z);
                    if( brickColors[i][j] == Color.BLACK){
                        brickColors[i][j] = new Color(x,y,z);
                    }
                    g.setColor( brickColors[i][j]);
                    g.fillRect(xpos,ypos,brickWidth,brickHeight);
                    g.setColor(Color.BLACK);
                    g2d.setStroke(new BasicStroke(2));
                    g.drawRect(xpos-1,ypos-1,brickWidth+1,brickHeight+1);
                }  
                xpos+=54;
            }
            ypos+=25;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyPressed(KeyEvent e) {
        if(!timer.isRunning()){
            timer.start();
        }
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            if(panelPosx>=5){
                panelPosx-=dirX;
                 paddleRect.setLocation(panelPosx,panelPosy);
            }
            
        }else if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            if(panelPosx<=670){
                panelPosx+=dirX;
                paddleRect.setLocation(panelPosx,panelPosy);
            }
            
        }
        repaint();
    }
}
