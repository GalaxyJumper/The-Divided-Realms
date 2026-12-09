package cooking.cookingEvents;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import com.jogamp.opengl.GL2;

import game.Input;
import gui.Images;
import gui.Renderer;

public class TimedHitEvent extends CookingEvent{
    private long startTime = -1;
    private int keyToHit = KeyEvent.VK_X;

    private long hitTime = -1;
    private double perfectHit = 500;

    public TimedHitEvent(int tool, int delayBefore){
        this.toolSlot = tool;
        this.delayBefore = delayBefore;
    }
    @Override
    public void update() {
        // update() only gets called when the event is active. The first time it gets called, set the start time.
        if(startTime == -1){
            startTime = System.currentTimeMillis();
        }
        // hit key pressed and for the first time and started
        if(Input.getKey(keyToHit) && hitTime == -1 && startTime != -1){
            hitTime = System.currentTimeMillis();
        }

    }

    @Override
    public boolean isFinished() {
        return hitTime != -1;
    }

    @Override
    public double getFinishedQuality() {
        
        double curveFactor = 2; // Even number or 1 - higher means that the score falloff happens later (more forgiving)
        

        
        // Position mapped 0 to 1. 0 = left side, 1 = right side. 0.5 = perfect hit
        // gonna be honest i wrote this formula at 2am so just trust the math and dont question how it works :p
        double hitPosition = Math.abs(((((double)hitTime - (double)startTime) % (perfectHit * 2)) - perfectHit) / perfectHit);
                     
        System.out.println("Hit position: " + hitPosition);

        double score = 1 - Math.abs(hitPosition - 0.5) * 2; 
        System.out.println("Score: " + score);

        double curvedScore = -Math.pow(score - 1, curveFactor) + 1;
        return score;
    }
    @Override
    public void drawUI(GL2 gl) {

        long timeSinceStart = System.currentTimeMillis() - startTime;
        
        double barWidth = perfectHit;

        double sliderPosition = Math.abs((double)(timeSinceStart) % (barWidth * 2.0) - barWidth);


        if(startTime == -1){
            sliderPosition = 0;
        }

        Renderer.textureQuad2D(gl, Images.getTexture("sandGrainy"), 500, 500, barWidth, 50);
        Renderer.textureQuad2D(gl, Images.getTexture("cliffside_dark"), 490 + sliderPosition, 490, 20, 70);

        
    }
    @Override 
    public String toString(){
        return super.toString() + " and start time: " + startTime + " and hit time: " + hitTime;
    }
    
}
