/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Thinkpad T480
 */
class Mango extends Fruits {
    private String fruitName;
    private String fruitColor;
    private boolean isDelicious;
    
    public Mango(String fruitName,String fruitColor, boolean isDelicious){
        super(fruitName,fruitColor);
        this.isDelicious = isDelicious;         
    }
    
}
