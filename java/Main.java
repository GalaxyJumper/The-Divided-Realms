
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Stack;


import game.GameLoop;
import maptool.MapTool;

public class Main {
    String independence; // <- declaration of independence
    public static void main(String[] args) { 


        if(GameLoop.mapToolMode){
            MapTool.start();
        } else {
            GameLoop.start();
        }
    }

    // public boolean contains(int value, BSTExtraNode o){

    //     if(value < o.getValue()){
    //         if(o.left() == null) return false;

    //         return contains(value, o.left());
    //     }
    //     else if(value > o.getValue()){
    //         if(o.right() == null) return false;
        
    //         return contains(value, o.right());
    //     } else {
    //         return true;
    //     }
    // }








    public static ArrayList<String> markLength4(ArrayList<String> thing){
        for(int i = 0; i < thing.size(); i++){
            if(thing.get(i).length() == 4){
                thing.add(i, "****");
                i++;
            }
        }
        return thing;
    }   
    public static double postFixCalc(LinkedList<String> queue){
        Stack<Double> numbers = new Stack<Double>();
        while(!queue.isEmpty()){
            // is number
            if((int)queue.peek().charAt(0) >= 48 &&  (int)queue.peek().charAt(0) <= 57){
                System.out.println("is number");
                numbers.push(Double.parseDouble(queue.pop())); // push
            } 
            // is operator
            else {
                double right = numbers.pop();
                double left = numbers.pop();
                String operator = queue.pop();
                if(operator.equals("+")){
                    numbers.push(left + right);
                } else if(operator.equals("-")){
                    numbers.push(left - right);
                } else if(operator.equals("*")){
                    numbers.push(left * right);
                } else if(operator.equals("/")){
                    numbers.push(left / right);
                }
            }
            System.out.println(numbers.toString());
        }
        return numbers.getFirst();
    }
    public static Map<String, Integer> tally(String[] array){ 
        Map<String, Integer> map = new HashMap<String, Integer>();
        for(String s : array){
            if(map.get(s) == null)
                 map.put(s, 1);
            else 
                 map.put(s, map.get(s) + 1);
        }
        return map;
    }
    
}

