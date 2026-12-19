package gui;

import com.jogamp.opengl.GL2;

import game.GameLoop;

public class Particle {
    private final double PARTICLE_SIZE = 0.07;

    private double x;
    private double y;
    private double z;
    private double xVel;
    private double yVel;
    private double zVel;

    private String type;
    private int spawnTime;

    public Particle(double x, double y, double z, double xVel, double yVel, double zVel, String type){
        this.x = x;
        this.y = y;
        this.z = z;
        
        this.xVel = xVel;
        this.yVel = yVel;
        this.zVel = zVel;

        this.type = type;
        this.spawnTime = (int)System.currentTimeMillis();
    }
    public Particle(double[] pos3d, double[] vel3d, String type){

        this.x = pos3d[0];
        this.y = pos3d[1];
        this.z = pos3d[2];

        
        this.xVel = vel3d[0];
        this.yVel = vel3d[1];
        this.zVel = vel3d[2];

        this.type = type;
    }
    public void render(GL2 gl){
        Renderer.textureQuad(gl, Images.getTexture(type),
            new float[]{(float)(x + PARTICLE_SIZE), (float)(y + PARTICLE_SIZE), (float)(z - PARTICLE_SIZE * 0.38)}, 
            new float[]{(float)(x - PARTICLE_SIZE), (float)(y + PARTICLE_SIZE), (float)(z - PARTICLE_SIZE * 0.38)}, 
            new float[]{(float)(x - PARTICLE_SIZE), (float)(y - PARTICLE_SIZE), (float)(z + PARTICLE_SIZE * 0.38)}, 
            new float[]{(float)(x + PARTICLE_SIZE), (float)(y - PARTICLE_SIZE), (float)(z + PARTICLE_SIZE * 0.38)}
        );
    }

    public void update(){
        this.x += xVel * GameLoop.deltaTime;
        this.y += yVel * GameLoop.deltaTime;
        this.z += zVel * GameLoop.deltaTime;

        this.xVel *= 1 - (0.1 * GameLoop.deltaTime);
        this.yVel *= 1 - (0.1 * GameLoop.deltaTime);
        this.zVel *= 1 - (0.1 * GameLoop.deltaTime);

        this.yVel -= 0.01 * GameLoop.deltaTime;
    }
    public int getSpawnTime(){
        return spawnTime;
    }
    public double getXPos() {
        return x;
    }
    public void setXPos(double x) {
        this.x = x;
    }
    public double getYPos() {
        return y;
    }
    public void setYPos(double y) {
        this.y = y;
    }
    public double getZPos() {
        return z;
    }
    public void setZPos(double z) {
        this.z = z;
    }
    public double getxVel() {
        return xVel;
    }
    public void setxVel(double xVel) {
        this.xVel = xVel;
    }
    public double getyVel() {
        return yVel;
    }
    public void setyVel(double yVel) {
        this.yVel = yVel;
    }
    public double getzVel() {
        return zVel;
    }
    public void setzVel(double zVel) {
        this.zVel = zVel;
    }
    public String getType() {
        return type;
    }
    
}
