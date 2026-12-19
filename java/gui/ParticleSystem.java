package gui;

import java.util.ArrayList;

import com.jogamp.opengl.GL2;

public class ParticleSystem {
    private static ArrayList<Particle> particles = new ArrayList<Particle>();
    public static void spawnParticleGroup(double x, double y, double z, double[] vel3d, int numParticles, double maxSpawnDist, double startVel){
        for(int i = 0; i < numParticles; i++){
            double dx = Math.random() * maxSpawnDist * 2 - maxSpawnDist;
            double dy = Math.random() * maxSpawnDist * 2 - maxSpawnDist;
            double dz = Math.random() * maxSpawnDist * 2 - maxSpawnDist;
            double vx = vel3d[0] + Math.random() * startVel * 2 - startVel;
            double vy = vel3d[1] + Math.random() * startVel * 2 - startVel;
            double vz = vel3d[2] + Math.random() * startVel;
            particles.add(
                new Particle(
                    new double[] {x + dx, y + dy, z + dz},
                    new double[] {vx, vy, vz},
                    "slimeParticle"
                )
            );
        }
    }

    public static void updateParticles(){
        for(int i = 0; i < particles.size(); i++){
            Particle p = particles.get(i);
            p.update();
            if((int)System.currentTimeMillis() - p.getSpawnTime() > 5000 || (p.getYPos() < 0)){
                particles.remove(i);
            }
        }
    }
    
    public static void drawParticles(GL2 gl){
        for (int i = 0; i < particles.size(); i++) {
            particles.get(i).render(gl);
        }
    }
}
