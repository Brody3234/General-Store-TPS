/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hb82tpsgui;

/**HB82TransactionItem.java
 * Creates HB82TransactionItem object & extends HB82Product
 * Fields: item, quantity, date, subTotal
 * Constructors: HB82TransactionItem(), 
 * HB82TransactionItem(name, stock, price, quantity)
 * HB82TransactionItem(name, stock, price, quantity, subTotal)
 * Methods: setItem(), setQuantity, setSubTotal(), getItem(), getQuantity(),
 * getDate(), getSubTotal(), toString(), toStringCheckOut()
 *
 * @author Brody Hughson
 * 4/20/25
 */
public class HB82TransactionItem extends HB82Product {
    //Fields
    private HB82Product item;
    private int quantity;
    private double subTotal;
    
    //Constructors
    //Default
    public HB82TransactionItem(){
        item = new HB82Product();
        quantity = 0;
        subTotal = 0;
    }
    /*Four-para (Always initializes subTotal with 
    (price * quantity))*/
    public HB82TransactionItem(String name, int stock, double price, 
            int quantity){
        item = new HB82Product(name, stock, price);
        this.quantity = quantity;
        this.subTotal = price * quantity;
    }
    //Five-para; For loadFromHistory()
    public HB82TransactionItem(String name, int stock, double price, 
            int quantity, double subTotal){
        item = new HB82Product(name, stock, price);
        this.quantity = quantity;
        this.subTotal = subTotal;
    }
    
    //Methods
    //Mutators
    public void setItem(String name, int stock, double price){
        item.setName(name);
        item.setStock(stock);
        item.setPrice(price);
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public void setSubTotal(double subTotal){
        this.subTotal = subTotal;
    }
    //Accessors
    public HB82Product getItem(){
        return item;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getSubTotal(){
        return subTotal;
    }
    
    //Overrides toString() to include date, quantity, and subTotal
    public String toString(){
        return item.toString() + "; " + quantity
                + "x;  Revenue: $" + subTotal;
    }
    
    //toStringCheckOut(); For checkout
    public String toStringCheckOut(){
        return quantity + "x " + item.getName() 
                + ";  Subtotal: $" + subTotal;
    }
}
