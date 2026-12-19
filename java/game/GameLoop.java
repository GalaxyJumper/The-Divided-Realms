package game;
import java.util.ArrayList;
import java.util.Arrays;

import cooking.CookingSystem;
import cooking.ItemData;
import cooking.cookingEvents.StirEvent;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.time.Duration;

import game.Input;
import game.Player;
import gui.Renderer;
import enemies.Bee;
import enemies.Enemy;
import enemies.Slime;
import gui.Camera;
import gui.ParticleSystem;

public class GameLoop {
    public static final float ONE_OVER_SQRT2 = (float)(1f / Math.sqrt(2));
    private static boolean running = false;
    // M A P  T O O L  M O D E //
    public static final boolean mapToolMode = false;
    // Timing
    private static int framesLastSecond = 0;
    public static int framesThisSecond = 0;
    private static long lastSecondTime = System.nanoTime();
    private static long now;

    public static Input input;
    
    private static double lastFrameTimes[] = new double[] {System.nanoTime(), System.nanoTime(), System.nanoTime()};
    private static ArrayList<Enemy> enemies = new ArrayList<Enemy>();


    public static double deltaTime = 1;
    public static void start () {
        Thread thread = new Thread() {

            public void run (){
                running = true;

                new Sounds();

                ItemData.readDataFromFile();
                
                input = new Input();
                Renderer.init();

                CookingSystem.setup();
                
                for(int i = 0; i < 8; i++){
                    enemies.add(new Slime(10 + Math.random() * 20, 10 + Math.random() * 20));
                }
                for(int i = 0; i < 4; i++){
                    enemies.add(new Bee(5 + Math.random() * 30, 5 + Math.random() * 30));
                }

                //new Sounds();
                //Sounds.playSound("Countryside");
                while(running) {
                    now = System.nanoTime();
                                             // 1 second
                    if(now > lastSecondTime + 1000000000){
                        lastSecondTime = now;
                        framesLastSecond = framesThisSecond;
                        framesThisSecond = 0;
                        System.out.println(framesLastSecond);
                    }


                    Camera.update(Player.getxPos(), Player.getyPos());
                    ParticleSystem.updateParticles();
                    for(int i = 0; i < enemies.size(); i++){
                        if(rectangleCollide(enemies.get(i).getHitbox(), Player.getAttackHitbox())){
                            double distanceToTarget = GameLoop.dist(enemies.get(i).getxPos(), enemies.get(i).getyPos(), Player.getxPos(), Player.getyPos());
                            // print player attack hitbox and enemy hitbox
                            if((int)System.currentTimeMillis() - Player.getLastAttack() < 80 && (int)System.currentTimeMillis() - Player.getLastAttack() > 60){
                                enemies.get(i).applyDamage(20);
                                enemies.get(i).applyVelocity(
                                    (0.5 * (enemies.get(i).getxPos() - Player.getxPos()) / distanceToTarget) * GameLoop.deltaTime + Player.getxVel() * 0.4 * GameLoop.deltaTime,
                                    (0.5 * (enemies.get(i).getyPos() - Player.getyPos()) / distanceToTarget) * GameLoop.deltaTime + Player.getyVel() * 0.4 * GameLoop.deltaTime
                                );
                                if(enemies.get(i).getClass().getCanonicalName().equals("enemies.Slime"))
                                    ParticleSystem.spawnParticleGroup(
                                        enemies.get(i).getxPos() + 0.5, 
                                        0.5, 
                                        enemies.get(i).getyPos() + 0.5, 
                                        new double[] {enemies.get(i).getxVel(), 0.1, enemies.get(i).getyVel()},
                                        5, 0.5, 0.05
                                    );
                            }
                            if((int)System.currentTimeMillis() - Player.getLastSpecialAttack() < 80 && (int)System.currentTimeMillis() - Player.getLastSpecialAttack() > 60){
                                enemies.get(i).applyDamage(40);
                                enemies.get(i).applyVelocity((0.2 * (enemies.get(i).getxPos() - Player.getxPos()) / distanceToTarget) + Player.getxVel() * 1.0, (0.2 * (enemies.get(i).getyPos() - Player.getyPos()) / distanceToTarget) + Player.getyVel() * 1.0);
                                
                                if(enemies.get(i).getClass().getCanonicalName().equals("enemies.Slime"))
                                    ParticleSystem.spawnParticleGroup(
                                        enemies.get(i).getxPos() + 0.5, 
                                        0.5, 
                                        enemies.get(i).getyPos() + 0.5, 
                                        new double[] {enemies.get(i).getxVel(), 0.1, enemies.get(i).getyVel()},
                                        5, 0.5, 0.05
                                    );
                                    
                            }
                        }
                        
                        enemies.get(i).update();
                    }
                    for(int i = 0; i < enemies.size(); i++){
                        if(rectangleCollide(enemies.get(i).getHitbox(), Player.getHitbox())){
                            double distanceToTarget = GameLoop.dist(enemies.get(i).getxPos(), enemies.get(i).getyPos(), Player.getxPos(), Player.getyPos());

                            if((int)System.currentTimeMillis() - Player.getLastHit() > 700 && (int)System.currentTimeMillis() - Player.getLastDash() > 1000){
                                Player.applyDamage(enemies.get(i).getDamage());
                                System.out.println(Player.getHealth());
                                Player.applyVelocity(
                                    -(0.2 * (enemies.get(i).getxPos() - Player.getxPos()) / distanceToTarget) * 2,
                                    -(0.2 * (enemies.get(i).getyPos() - Player.getyPos()) / distanceToTarget) * 2
                                );
                            }
                        }
                    }
                    CookingSystem.update();
                    Renderer.renderGame();
                    Player.update();
                    framesThisSecond ++;
                    lastFrameTimes[2] = lastFrameTimes[1];
                    lastFrameTimes[1] = lastFrameTimes[0];
                    lastFrameTimes[0] = System.nanoTime();
                    deltaTime = ((lastFrameTimes[0] - lastFrameTimes[1]) + (lastFrameTimes[1] - lastFrameTimes[2])) / (16666667.0 * (lastFrameTimes.length - 1));
                }
            }
        };
        thread.setName("GameLoop");
        thread.start();
        // rectangle collisions:

        // DETECTION:
        //
        // graph collisions:

        // for every point:
        //  if(point < mx + b and is within bounds){
        //      everything move by   
        //  }
    }
    public static ArrayList<Enemy> getEnemies(){
        return enemies;
    }
    public static boolean rectangleCollide(double[] a, double[] b) {
        return a[0] < b[0] + b[2]
            && a[0] + a[2] > b[0]
            && a[1] < b[1] + b[3]
            && a[1] + a[3] > b[1];
    }
    public static void handleMouseClick(MouseEvent e){
        Player.handleMouseClick(e);
    }
    public static double clamp(double val, double min, double max) {
        return Math.max(min, Math.min(max, val));
    }
    public static double dist(double x1, double y1, double x2, double y2){
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }
}
