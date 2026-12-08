package game;
import java.awt.Component;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.*;

import gui.Renderer;
import maptool.MapTool;

public class Input implements KeyListener, MouseListener{
    private static boolean[] keys;
    private static double mouseX;
    private static double mouseY;
    public Input(){
        keys = new boolean[120];
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Player.handleKeyPress(e);
        if(e.getKeyCode() < 120){
            keys[e.getKeyCode()] = true;
        } 
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() < 120){
            keys[e.getKeyCode()] = false;
        }
    }

    public static boolean getKey(int keyCode){
        return keys[keyCode];
    }

    @Override
    public void keyTyped(KeyEvent e) { 

    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if(GameLoop.mapToolMode){
            System.out.println("Mouse pressed at: " + e.getX() + ", " + e.getY());
            MapTool.handleMouseClick(e);
        }
        else {
            int[] viewport = Renderer.getViewportSize();


            mouseX = getMouseX();                          // offset for player height
            mouseY = getMouseY(); 
        

            e = new MouseEvent((Component)e.getComponent(), e.getID(), e.getWhen(), e.getModifiers(), (int)mouseX, (int)mouseY, e.getClickCount(), e.isPopupTrigger());
            GameLoop.handleMouseClick(e);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
    public static int getMouseX(){
        Point mouseOnScreen = MouseInfo.getPointerInfo().getLocation();
        Point canvasOnScreen = Renderer.getGLCanvas().getLocationOnScreen();
        int x = mouseOnScreen.x - canvasOnScreen.x;
        int[] viewport = Renderer.getViewportSize();
        mouseX = x * ((double)viewport[2] / Renderer.getResolution().getWidth()) + viewport[0];     
        return (int)mouseX;
    }
    public static int getMouseY(){
        Point mouseOnScreen = MouseInfo.getPointerInfo().getLocation();
        Point canvasOnScreen = Renderer.getGLCanvas().getLocationOnScreen();
        int y = mouseOnScreen.y - canvasOnScreen.y;
        int[] viewport = Renderer.getViewportSize();
        mouseY = y * ((double)viewport[3] / Renderer.getResolution().getHeight()) + viewport[1];     
        return (int)mouseY;
    }
    public static int getMouseYWithBlackBars(){
        Point mouseOnScreen = MouseInfo.getPointerInfo().getLocation();
        Point canvasOnScreen = Renderer.getGLCanvas().getLocationOnScreen();
        int y = mouseOnScreen.y - canvasOnScreen.y;
        int[] viewport = Renderer.getViewportSize();
        mouseY = y * ((double)viewport[3] / Renderer.getResolution().getHeight()) + viewport[1] - Renderer.getBlackBarHeight();     
        return (int)mouseY;
    }
    public static boolean mouseInRect(Rectangle r){
        return r.contains(new Point(getMouseX(), getMouseY()));
    }
}
