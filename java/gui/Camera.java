package gui;
import game.GameLoop;
public class Camera {
    static double x = 6;
    static double y = 20;
    static double offsetX = 0.5;
    static double offsetY = 28;

    static public void update(double playerX, double playerY){
        if(GameLoop.deltaTime < 20) {
            x += Math.copySign(Math.pow(((playerX + offsetX) - x) / 5, 2), (playerX + offsetX) - x) * GameLoop.deltaTime;
            y += Math.copySign(Math.pow(((playerY + offsetY) - y) / 5, 2), (playerY + offsetY) - y) * GameLoop.deltaTime;
        }
        if((playerX + offsetX) - x > 100 || (playerX + offsetX) - x < -100){
            x = playerX;
        }
        if(playerY + offsetY - y > 100 || playerY + offsetY - y < -100){
            y = playerY;
        }
    }

    public static double getX() {
        return x;
    }

    public static double getY() {
        return y;
    }
    
}
