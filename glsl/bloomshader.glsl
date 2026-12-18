#version 120

varying vec2 v_texCoords;

uniform sampler2D u_texture;
uniform vec2 u_resolution;      // Width and height of the texture in pixels
uniform float u_threshold;      // Brightness cutoff (e.g., 0.7)
uniform float u_bloomSpread;    // Blur radius multiplier (e.g., 1.5)
uniform float u_bloomIntensity; // Glow strength (e.g., 1.0)

void main() {
    vec2 texelSize = 1.0 / u_resolution;
    vec4 baseColor = texture2D(u_texture, v_texCoords);
    vec3 bloomSum = vec3(0.0);
    
    // 5x5 blur kernel (25 samples)
    for (int x = -4; x <= 4; x++) {
        for (int y = -4; y <= 4; y++) {
            vec2 offset = vec2(float(x), float(y)) * texelSize * u_bloomSpread;
            vec3 sampleColor = texture2D(u_texture, v_texCoords + offset).rgb - 0.2;
            
            // Calculate perceived brightness (luminance)
            float brightness = dot(sampleColor, vec3(0.2126, 0.7152, 0.0722));
            
            
            // Only accumulate colors brighter than the threshold
            if (brightness > u_threshold) {
                bloomSum += sampleColor;
            }
        }
    }
    
    // Average the samples and scale by intensity
    vec3 bloom = (bloomSum / 25.0) * u_bloomIntensity;
    
    // Add the glow to the original pixel color
    gl_FragColor = vec4(baseColor.rgb + bloom, baseColor.a);
}