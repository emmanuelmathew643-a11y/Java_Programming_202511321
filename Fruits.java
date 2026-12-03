/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Thinkpad T480
 */
public class Fruits {
    private String fruitName;
    private String fruitColor;
    
    public Fruits(String fruitName, String fruitColor){
        this.fruitName = fruitName;
        this.fruitColor= fruitColor;
    }
    public String getFruitName(){
        return fruitName;
    }
    public String getFruitColor(){
        return fruitColor;
    }
    public void setFruitName(String fruitName){
        this.fruitName= fruitName;
    }
    public void setFruitColor(String fruitColor){
        this.fruitColor = fruitColor;
    }
   
}
