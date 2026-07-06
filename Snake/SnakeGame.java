import javax.swing.JFrame;
public class SnakeGame extends JFrame{
  public SnakeGame(){
    GamePanel gp = new GamePanel();
    this.add(gp);
    this.setTitle("Snake");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setResizable(false);
    this.setVisible(true);
    this.pack();
    this.setLocationRelativeTo(null);
    }
  public static void main(String[] args){
    new SnakeGame();
    }
}