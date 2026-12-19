package gui;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLUniformData;

public class Shader {
    int shaderId;
    GLUniformData[] uniformVals;

    public Shader(int shaderId, GLUniformData[] uniformVals){
        this.shaderId = shaderId;
        this.uniformVals = uniformVals;

    }

    public void setUniforms(GL2 gl2){
        for(int i = 0; i < uniformVals.length; i++){
            gl2.glUniform(uniformVals[i]);
        }
    }
    public void resolveUniforms(int shaderProgram, GL2 gl2){
        for(int i = 0; i < uniformVals.length; i++){
            uniformVals[i].setLocation(
                gl2.glGetUniformLocation(shaderProgram, uniformVals[i].getName())
            );
        }
    }
    public int getID(){
        System.out.println("Shader id: " + shaderId);
        return shaderId;
    }
}
