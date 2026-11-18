package cooking.cookingEvents;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import game.Input;

public class TapEvent extends CookingEvent{

    private int tapCount = 0;
    private int reqTaps;
    private int keyCode;
    private boolean keyState = false;
                                     
    private final int[] validKeyCodes = {KeyEvent.VK_Z, KeyEvent.VK_X, KeyEvent.VK_C, KeyEvent.VK_V};

    public TapEvent(int numTaps, int delayBefore){
        keyCode = validKeyCodes[(int)(Math.random() * 3)];
        reqTaps = (int)(Math.random() * 5) + 3;
        System.out.println("Tap time! key code " + keyCode + " and num taps " + reqTaps);
    }
    @Override
    public void update() {
        
            // If key is newly pressed
            if(Input.getKey(keyCode) && !keyState){
                keyState = true;
                
                tapCount ++;
                System.out.println("New tap! Code: " + keyCode + " and tapCount: " + tapCount);
                
            }
            // If key is not pressed
            if(!Input.getKey(keyCode)){
                keyState = false;
            }
        
    }

    @Override
    public boolean isFinished() {
        return tapCount >= reqTaps;
    }

    @Override
    public double getFinishedQuality() {
        return (double)tapCount / (double) reqTaps;
    }
    @Override
    public void drawUI(Graphics2D g) {

    }

    
}
