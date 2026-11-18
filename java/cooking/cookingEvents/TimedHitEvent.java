package cooking.cookingEvents;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import game.Input;

public class TimedHitEvent extends CookingEvent{
    private long startTime = -1;
    private boolean keyDown = false;
    private int keyToHit = KeyEvent.VK_X;
    private int st = KeyEvent.VK_C;
    private int rst = KeyEvent.VK_R;
    private long hitTime = -1;
    private int perfectHit = 500;

    public TimedHitEvent(int tool, int delayBefore){
        this.toolSlot = tool;
        this.delayBefore = delayBefore;
    }
    public void start(){
        this.startTime = System.currentTimeMillis();
    }
    @Override
    public void update() {
        if(Input.getKey(rst)){
            startTime = -1;
            hitTime = -1;
        }
        // start key pressed and not started yet
        if(Input.getKey(st) && startTime == -1){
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
        return (double)Math.abs(perfectHit - (hitTime - startTime)) / (double)perfectHit;
    }
    @Override
    public void drawUI(Graphics2D g) {

    }
    @Override 
    public String toString(){
        return super.toString() + " and start time: " + startTime + " and hit time: " + hitTime;
    }
    
}
