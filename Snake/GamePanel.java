import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;
import javax.swing.Timer;
import java.awt.Dimension;
public class GamePanel extends JPanel implements ActionListener {
  static final int SCREEN_WIDTH = 600;
  static final int SCREEN_HEIGHT = 600;
  static final int UNIT_SIZE = 25;
  static final int GAME_UNITS = (SCREEN_HEIGHT * SCREEN_WIDTH) / UNIT_SIZE;
  static int DELAY = 50;
  final int x[] = new int[GAME_UNITS];
  final int y[] = new int[GAME_UNITS];
  int bodyParts = 6;
  int applesEaten;
  int appleX;
  int appleY;
  int coconutEaten;
  int cocoX;
  int cocoY;
  char direction = 'R';
  boolean running = false;
  Timer timer;
  Random random;
  public GamePanel(){
    random = new Random();
    this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
    this.setBackground(Color.black);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());
    startGame();
  }
  public void startGame(){
    newApple();
    newCoconut();
    running = true;
    timer = new Timer(DELAY, this);
    timer.start();  
  }
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    draw(g);    
  }
  public void draw(Graphics g){
    if (running) {
      for (int i = 0;i < SCREEN_HEIGHT/UNIT_SIZE ; i++) {
        g.drawLine(i * UNIT_SIZE, 0, i * UNIT_SIZE, SCREEN_HEIGHT);
        g.drawLine(0, i * UNIT_SIZE, SCREEN_WIDTH, i * UNIT_SIZE);
      } // end of for
      g.setColor(Color.GREEN);
      g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
      g.setColor(new Color(135,62,35));
      g.fillOval(cocoX, cocoY, UNIT_SIZE, UNIT_SIZE);
      g.setColor(Color.white);
      g.fillOval(cocoX + 4, cocoY - 1, 10, 10);
      g.fillOval(cocoX + 12, cocoY + 4, 10, 10);
      g.fillOval(cocoX + 8, cocoY + 8, 10, 10);
      for (int i = 0; i < bodyParts ; i++) {
        if (i == 0) {
          if (bodyParts % 2 == 0){
            g.setColor(Color.CYAN);
          }else{
            g.setColor(Color.GREEN);
            }
          g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
        } // end of if
        else {
          if (applesEaten % 2 == 0){
            g.setColor(new Color(204, 14, 153));
          }else{
            g.setColor(new Color(6,57,112));
            }
          g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
        } // end of if-else
      } // end of for
      System.out.println("Ihr Score:" + applesEaten);
      System.out.println("Body parts: " + bodyParts);
      System.out.println("GAME_UNITS: " + GAME_UNITS);
    } // end of if
    else {
      gameOver(g);
    } // end of if-else
    }
  public void newApple(){
    appleX = random.nextInt((int) (SCREEN_WIDTH/UNIT_SIZE)) * UNIT_SIZE;
    appleY = random.nextInt((int) (SCREEN_HEIGHT/UNIT_SIZE)) * UNIT_SIZE;
  }
  public void newCoconut(){
    cocoX = random.nextInt((int) (SCREEN_WIDTH/UNIT_SIZE)) * UNIT_SIZE;
    cocoY = random.nextInt((int) (SCREEN_WIDTH/UNIT_SIZE)) * UNIT_SIZE;
    }
  public void move(){
    for (int i = bodyParts; i > 0 ; i-- ) {
      x[i] = x[i - 1];
      y[i] = y[i - 1];
    } // end of for
    switch (direction) {
      case  'L': 
        x[0] = x[0] - UNIT_SIZE;
        break;
      case  'R': 
        x[0] = x[0] + UNIT_SIZE;
        break;
      case 'U':
        y[0] = y[0] - UNIT_SIZE; 
        break;
      case 'D':
        y[0] = y[0] + UNIT_SIZE;
        break;
      default: 
        
    } // end of switch
    if (applesEaten % 2 == 0) {
      DELAY = DELAY * 2;
    } // end of if
  }
  public void checkApple(){
    if ((x[0] == appleX) && (y[0] == appleY)) {
      bodyParts++;
      applesEaten++;
      newApple();
    } // end of if
  }
  public void checkCoconut(){
    if ((x[0] == cocoX) && (y[0] == cocoY)) {
      bodyParts = bodyParts - 1;
      coconutEaten++;
      newCoconut();
      if (bodyParts == 0) {
        running = false;
      } // end of if
    } // end of if
  }
    public void checkCollisions() {
    for (int i = bodyParts; i > 0 && i < x.length; i--) { 
        if (x[0] == x[i] && y[0] == y[i]) {
            running = false;
            break;
        }
    }
    if (x[0] < 0 || x[0] >= SCREEN_WIDTH || y[0] < 0 || y[0] >= SCREEN_HEIGHT) {
        running = false;
    }
    if (!running) {
        timer.stop();
    }
  }
  public void gameOver(Graphics g){
    g.setColor(Color.RED);
    g.setFont(new Font("Ink Free", Font.BOLD, 40));
    FontMetrics metrics1 = getFontMetrics(g.getFont());
    g.drawString("Score: " + (applesEaten - coconutEaten), (SCREEN_WIDTH - metrics1.stringWidth("Score: " + (applesEaten - coconutEaten))) / 2, g.getFont().getSize());
    
    g.setColor(Color.RED);
    g.setFont(new Font("Ink Free", Font.BOLD, 40));
    FontMetrics metrics2 = getFontMetrics(g.getFont());
    g.drawString("Score: " + (applesEaten - coconutEaten), (SCREEN_WIDTH - metrics2.stringWidth("Game Over ")) / 2, SCREEN_HEIGHT / 2);
    }                                               
  public void actionPerformed(ActionEvent e){
    if (running) {
      move();
      checkApple();
      checkCoconut();
      checkCollisions();
    } // end of if
    repaint();
  }
  public class MyKeyAdapter extends KeyAdapter{
    @Override
    public void keyPressed(KeyEvent e){
      switch (e.getKeyCode()) {
        case  KeyEvent.VK_RIGHT: 
          if (direction != 'L'){
            direction = 'R';
            System.out.println("Ihre Taste: "+ direction);
            }
          break;
        case  KeyEvent.VK_LEFT: 
          if (direction != 'R'){
            direction = 'L';
            System.out.println("Ihre Taste: "+ direction);
            }
          break;
        case  KeyEvent.VK_UP: 
          if (direction != 'D'){
            direction = 'U';
            System.out.println("Ihre Taste: "+ direction);
            }
          break;
         case  KeyEvent.VK_DOWN: 
          if (direction != 'U'){
            direction = 'D';
            System.out.println("Ihre Taste: "+ direction);
            }
          break;      
        default: 
          System.out.println("Ungültige Taste!");
      } // end of switch
    } 
  }
}