package cooking;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

import org.json.simple.JSONArray;

import com.jogamp.opengl.GL2;

import cooking.cookingEvents.AddIngredientEvent;
import cooking.cookingEvents.StirEvent;
import cooking.cookingEvents.TimedHitEvent;

public class CookingSystem {

    private static int nextAvailableID = 0;

    private static ArrayList<InProgressDish> inProgressDishes = new ArrayList<InProgressDish>();

    private static StirEvent timedHit = new StirEvent(0, 8, 13000);

    // Slot 1: pan
    // Slot 2: pot
    // Slot 3: cutting board

    private static String[][] toolSlots = new String[3][5];

    public static void setup(){
        inProgressDishes.add(new InProgressDish("Slime sandwich"));
    }

    public static void update(){
        for(InProgressDish d : inProgressDishes){
            d.update();
        }
    }
    public static void updateRequiringGL(GL2 gl){

    }
    


    public static String getResult(ArrayList<String> ingredients) {
        ArrayList<String> dishesArray = ItemData.getDishesArray();
        for(int i = 0; i < dishesArray.size(); i++){
            String dishName = dishesArray.get(i);
            JSONArray dishIngredients = (JSONArray) ItemData.getItemProperty(dishName, "ingredients");
            ArrayList<String> dishArrayList = (ArrayList<String>) dishIngredients;
            
            Collections.sort(ingredients); 
            Collections.sort(dishArrayList);
            if(dishArrayList.equals(ingredients) && dishIngredients.size() == ingredients.size()){
                return dishName;
            }
        }
        return null;
    }
    /*
        Adds ingredient to tool slot. Returns a boolean that states whether or not it was able to be placed in that slot.
    */
    public static boolean addIngredientToToolSlot(String ingredient, int slot){
        for(int i = 0; i < toolSlots[slot].length; i++){
            if(toolSlots[slot][i] == null){
                toolSlots[slot][i] = ingredient;
                return true;
            }
        }
        return false;
    }
    public static int getNextAvailableID(){
        nextAvailableID ++;
        return nextAvailableID - 1;
    }
    public static String[][] getToolSlots() {
        return toolSlots;
    }
    public static String[] getIngredientsInSlot(int toolSlot){
        return toolSlots[toolSlot];
    }
    
}
