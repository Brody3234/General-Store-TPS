/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hb82tpsgui;

import java.time.LocalDate;
import java.util.ArrayList;

/**HB82Transaction.java
 * Creates HB82Transaction object with an ArrayList field to store 
 * TransactionItems
 * Defines methods for adding to, removing from, retrieving the ArrayList, 
 * and printing the contents of the ArrayList field
 * Fields: date, transaction, transactionPrint
 * Constructors: HB82Transaction(), HB82Transaction(date)
 * Methods: addItem(), addItemFromFile(), removeItem(), setDate(),
 * getTransaction(), getDate(), toString(), toStringCheckOut()
 * @author Brody Hughson
 * 4/30/25
 */
public class HB82Transaction extends HB82TransactionItem{
    //Fields
    private String date;
    private ArrayList<HB82TransactionItem> transaction;
    private StringBuilder transactionPrint;
    
    //Constructors
    public HB82Transaction(){
        transaction = new ArrayList<>();
        date = LocalDate.now().toString();
    }
    //One-para; Date parameter for loadFromFile
    public HB82Transaction(String date){
        transaction = new ArrayList<>();
        this.date = date;
    }
    
    //Methods
    //Mutators
    /*addItem(); Takes parameters name, stock, price, & quantity to create a
    TransactionItem. Adds TransactionItem to transaction ArrayList*/
    public void addItem(String name, int stock, double price, 
            int quantity){
        transaction.add(new HB82TransactionItem(name, stock, price, quantity));
    }
    
    /*addItemFromFile(); Takes name, stock, price, quantity, and subTotal
    to create transactionItem using five-para constructor*/
    public void addItemFromFile(String name, int stock, double price, 
            int quantity, double subTotal){
        transaction.add(new HB82TransactionItem(name, stock, price, quantity, 
                subTotal));
    }
    
    /*removeItem(); Takes String parameter name, loops through transaction
    to find transactionItem with same name, and removes that transactionItem.
    Returns true if successful removal, false otherwise*/
    public boolean removeItem(String name){
        //Loop through transaction
        for(int i = 0; i < transaction.size(); ++i){
            //Compare para name to TI.Product.name field
            //Match found
            if(name.toLowerCase().equals(transaction.get(i).getItem().
                    getName().toLowerCase())){
                transaction.remove(i);
                return true;
            }
        }
        //No match found
        return false;
    }
    public void setDate(String date){
        this.date = date;
    }
    
    //Accessors
    //getTransaction(); Returns transaction ArrayList
    public ArrayList<HB82TransactionItem> getTransaction(){
        return transaction;
    }
    public String getDate(){
        return date;
    }
    
    //toString(); For Manager view
    public String toString(){
        transactionPrint = new StringBuilder();
        //Append date
        transactionPrint.append(date);
        transactionPrint.append("\n");
        //Append transaction elements to StringBuilder transactionPrint
        for(int i = 0; i < transaction.size(); ++i){
            transactionPrint.append(transaction.get(i).toString());
            transactionPrint.append("\n");
        }
        return transactionPrint.toString();
    }
    //toStringCheckOut(); For checkout view
    public String toStringCheckOut(){
        transactionPrint = new StringBuilder();
        //Append transaction elements to StringBuilder transactionPrint
        for(int i = 0; i < transaction.size(); ++i){
            transactionPrint.append(transaction.get(i).toStringCheckOut());
            transactionPrint.append("\n");
        }
        return transactionPrint.toString();
    }
}
