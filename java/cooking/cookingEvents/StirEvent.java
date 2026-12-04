package cooking.cookingEvents;

import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLProfile;

import game.Input;
import gui.Animation;
import gui.GLProfileTask;
import gui.Images;
import gui.Renderer;

public class StirEvent extends CookingEvent{

    private int tapCount = 0;
    private int reqTaps;
    private int[] keyCodes;
    private boolean[] keyStates = {false, false};
    private int currentKey;
    private int toolSlot;
    private int key1dex;
    private int key2dex;
    
    private static final Animation[] animations = new Animation[4];

    private final int[] validKeyCodes = {KeyEvent.VK_Z, KeyEvent.VK_X, KeyEvent.VK_C, KeyEvent.VK_V};

    public StirEvent(int toolSlot, int numTaps, int delayBefore){
        this.toolSlot = toolSlot;
        this.reqTaps = numTaps;
        // Get two random integers, the second one higher than the first.
        key1dex = (int)(Math.random() * 2d);
        key2dex = key1dex + (int)(Math.random() * (2.0 - (double)key1dex) + 1);

        keyCodes = new int[] {validKeyCodes[key1dex], validKeyCodes[key2dex]};

        currentKey = keyCodes[0];

        Renderer.addTask(new GLProfileTask() {
            public void runTask(GLProfile g){
                for(int i = 0; i < animations.length; i++){
                    animations[i] = new Animation (
                        Images.getImage("keyHit").getSubimage(0, 12*i, 33, 12), 
                        3, 1, 3, 60, false
                    );
                }
            }
        });
    }
    @Override
    public void update() {
        for(int i = 0; i < keyCodes.length; i++){
            // If key is newly pressed
            if(Input.getKey(keyCodes[i]) && !keyStates[i]){
                keyStates[i] = true;
                
                if(keyCodes[i] == currentKey){
                    currentKey = (currentKey == keyCodes[0])? keyCodes[1] : keyCodes[0]; // swap currentKey
                    tapCount ++;
                }
            }
            // If key is not pressed
            if(!Input.getKey(keyCodes[i])){
                keyStates[i] = false;
            }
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
    public void drawUI(GL2 gl) {
        if(keyStates[0]){
            animations[key1dex].start();
        }
        Renderer.textureQuad2D(gl, animations[key1dex].getFrameTexture(), Renderer.getViewportSize()[2] - 200, 360 + 220 * toolSlot, 50, 50);
        if(keyStates[1]){
            animations[key2dex].start();
        }
        Renderer.textureQuad2D(gl, animations[key2dex].getFrameTexture(), Renderer.getViewportSize()[2] - 130, 360 + 220 * toolSlot, 50, 50);
    }
    @Override 
    public String toString(){
        return super.toString() + " and taps " + tapCount + "/" + reqTaps + " and keys " + key1dex + ", " + key2dex;
    }
}
