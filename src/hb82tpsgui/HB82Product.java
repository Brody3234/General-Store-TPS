/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hb82tpsgui;

/**Product.java
 * Creates HB82Product object
 * Fields: name, stock, & price
 * Constructors: Product(), & Product(name, stock, price)
 * Methods: getName(), getStock(), getPrice(), setName(), setStock(),
 * setPrice(), overrides equals(), toString(), toStringInventory()
 *
 * @author Brody Hughson
 * 4/20/25
 */
public class HB82Product {
    //Fields
    private String name;
    private int stock;
    private double price;
    
    //Constructors
    //Default
    public HB82Product(){
        name = "PRODUCT";
        stock = 0;
        price = 0.0;
    }
    //Three-para
    public HB82Product(String name, int stock, double price){
        this.name = name;
        this.stock = stock;
        this.price = price;
    }
    
    //Methods
    //Mutators
    public void setName(String name){
        this.name = name;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
    public void setPrice(double price){
        this.price = price;
    }
    //Accessors
    public String getName(){
        return name;
    }
    public int getStock(){
        return stock;
    }
    public double getPrice(){
        return price;
    }
    
    //@Overrides equals() to compare name field
    public boolean equals(HB82Product item){
        return this.name.equals(item.name);
    }
    
    //toString()
    public String toString(){
        return name + "--$" + price;
    }
    
    //toStringInventory(); For Inventory view
    public String toStringInventory(){
        return name + "--$" + price + "; Stock: " + stock;
    }
}
