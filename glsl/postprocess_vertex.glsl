#version 120

varying vec2 v_texCoords;

void main() {
    gl_Position = ftransform();
    v_texCoords = gl_MultiTexCoord0.xy;
}