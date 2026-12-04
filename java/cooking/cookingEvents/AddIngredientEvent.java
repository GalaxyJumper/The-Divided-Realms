package cooking.cookingEvents;

import cooking.CookingSystem;
import cooking.ItemData;
import gui.Images;
import gui.Renderer;

import java.util.Arrays;

import com.jogamp.opengl.GL2;
public class AddIngredientEvent extends CookingEvent{
    String ingredientToAdd;
    String[] ingredientsBefore;
    public AddIngredientEvent(int toolSlot, String ingredient, int time){
        this.ingredientsBefore = null;
        this.toolSlot = toolSlot;
        this.ingredientToAdd = ingredient;
        this.delayBefore = time;
    }

    @Override
    public void update() {
        if(ingredientsBefore == null){
            ingredientsBefore = Arrays.copyOf(CookingSystem.getIngredientsInSlot(toolSlot), CookingSystem.getIngredientsInSlot(toolSlot).length);
        }
        
    }

    @Override
    public boolean isFinished() {

        String[] ingredients = CookingSystem.getIngredientsInSlot(toolSlot);
        int thisIngredientBeforeCount = 0;
        int thisIngredientCount = 0;
        if(ingredientsBefore == null){
            return false;
        }
        for(int i = 0; i < ingredients.length; i++){
            if(ingredientsBefore[i] != null && ingredientsBefore[i].equals(ingredientToAdd)){
                thisIngredientBeforeCount++;
            }
            if(ingredients[i] != null && ingredients[i].equals(ingredientToAdd)){
                thisIngredientCount++;
            }
        }
        if(thisIngredientCount > thisIngredientBeforeCount){
            return true;
        }
        return false;
    }

    @Override
    public double getFinishedQuality() {
        return 1;
    }

    @Override 
    public void drawUI(GL2 gl2){
        Renderer.textureQuad2D(gl2, Images.getTexture("addIngredientAlert"), Renderer.getViewportSize()[2] - 375, 250 + 220 * toolSlot, 130, 110);
    
        Renderer.textureQuad2D(gl2, Images.getTexture((String) ItemData.getItemProperty(ingredientToAdd, "image")), Renderer.getViewportSize()[2] - 365, 260 + 220 * toolSlot, 90, 90);
    }
} 
