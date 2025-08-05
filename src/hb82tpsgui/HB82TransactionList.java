/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hb82tpsgui;

import java.util.ArrayList;

/**HB82TransactionList.java
 * Creates an ArrayList of HB82Transaction objects
 * Defines methods for adding transactions, and printing the transactionList
 * Constructor: HB82TransactionList()
 * Methods: addTransaction(), getTransactionList(), toString()
 * @author Brody Hughson
 * 4/30/25
 */
public class HB82TransactionList extends HB82Transaction{
    //Fields
    private ArrayList<HB82Transaction> transactionList;
    private StringBuilder transListPrint;
    
    //Constructor
    public HB82TransactionList(){
        transactionList = new ArrayList<>();
    }
    
    //Methods
    //addTransaction(); Takes HB82Transaction object, & adds to transactionList
    public void addTransaction(HB82Transaction transaction){
        transactionList.add(transaction);
    }
    
    //getTransactionList(); returns transactionList
    public ArrayList<HB82Transaction> getTransactionList(){
        return transactionList;
    }
    
    //toString
    public String toString(){
        transListPrint = new StringBuilder();
        //Loop through transactionList, append elements to transListPrint
        for(int i = 0; i < transactionList.size(); ++i){
            transListPrint.append(transactionList.get(i).toString());
            transListPrint.append("\n");
        }
        return transListPrint.toString();
    }
}
