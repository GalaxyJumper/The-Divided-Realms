package gui;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.HashMap;

import javax.imageio.ImageIO;

import com.jogamp.opengl.GLProfile;
import com.jogamp.opengl.util.texture.Texture;
import com.jogamp.opengl.util.texture.awt.AWTTextureIO;

public class Images {
    private static HashMap<String, BufferedImage> imagesMap = new HashMap<String, BufferedImage>();
    private static HashMap<String, Texture> texturesMap = new HashMap<String, Texture>();
    private static String[] imageNames;

    private static ArrayList<BufferedImage> tempImageList = new ArrayList<BufferedImage>();
    private static ArrayList<String> tempImageNames = new ArrayList<String>();

    private static GLProfile glprofile;

    public static void init(GLProfile glp) {
        glprofile = glp;
        //Load the images (see recursiveImageLoad)
        
        System.out.println("Loading images............");
        recursiveImageLoad("img");
        imageNames = tempImageNames.toArray(new String[tempImageNames.size()]);
    }
    // Load images using recursive tree traversal
    private static void recursiveImageLoad(String folderPath){
        File folder = new File(folderPath);


        if (!folder.exists()) {
            System.err.println("Image folder/file does not exist: " + folder.getAbsolutePath());
            return;
        }

        if (folder.isDirectory()) {
            File[] contents = folder.listFiles();
            if (contents == null) {
                return;
            }
            for (File content : contents) {
                recursiveImageLoad(content.getAbsolutePath());
            }
            return;
        }

        if (!folder.getName().toLowerCase().endsWith(".png")) {
            return;
        }

        try {
            BufferedImage image = ImageIO.read(folder);
            if (image == null) {
                System.err.println("Could not decode PNG: " + folder.getAbsolutePath());
                return;
            }

            String fileName = folder.getName();
            String imageName = fileName.substring(0, fileName.length() - 4);
            imagesMap.put(imageName, image);
            tempImageList.add(image);
            tempImageNames.add(imageName);

            if (glprofile != null) {
                texturesMap.put(imageName, AWTTextureIO.newTexture(glprofile, image, false));
            }
        } catch(Exception e){
            System.err.println("Could not load image: " + folder.getAbsolutePath());
            e.printStackTrace();
        }
    }
    public static BufferedImage getImage(String name){
        BufferedImage image = imagesMap.get(name);
        if (image == null) {
            System.err.println("Missing image for key: '" + name + "' (folder contains " + imagesMap.size() + " images)");
            try {
                image = ImageIO.read(new File("img/missing.png"));
                System.err.println("Loaded missing.png as a placeholder for missing image.");
            } catch (Exception e) {
                System.err.println("Could not load missing.png");
                e.printStackTrace();
            }
        }
        return image;
    }
    public static Texture getTexture(String name){
        return texturesMap.get(name);
    }
    public static String[] getImageNames(){
        return imageNames;
    }
    public static int getNumImages(){
        return tempImageNames.size();
    }
    public static Texture[] readSpriteSheet(BufferedImage image, GLProfile profile, int rows, int columns){
    
        Texture[] result = new Texture[rows*columns];
        for(int i = 0; i < rows; i++){
            for(int k = 0; k < columns; k++){
                result[i*columns + k] = AWTTextureIO.newTexture(
                    profile, 
                    image.getSubimage(
                        (image.getWidth() / columns) * k, 
                        (image.getHeight() / rows) * i, 
                        (image.getWidth() / columns), 
                        (image.getHeight() / rows)
                    ),
                    false
                );
            }   
        }
        return result;
    }
    public static BufferedImage[] readSpriteSheetToBufferedImage(BufferedImage image, GLProfile profile, int rows, int columns){
    
        BufferedImage[] result = new BufferedImage[rows*columns];
        for(int i = 0; i < rows; i++){
            for(int k = 0; k < columns; k++){
                result[i*columns + k] = 
                    image.getSubimage(
                        (image.getWidth() / columns) * k, 
                        (image.getHeight() / rows) * i, 
                        (image.getWidth() / columns), 
                        (image.getHeight() / rows)
                    );
            }   
        }
        return result;
    }
    

}