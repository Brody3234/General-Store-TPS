/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hb82tpsgui;

//Utility imports
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
//GUI imports
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
//File I/O imports
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Path;

/** HB82TPSGui.java
 * Creates GUI for General Store Transaction Processing System (Register)
 * Implements HB82Product.java, HB82TransactionList.java, HB82Transaction.java
 * and HB82TransactionItem.java to create record of transactions for processing
 * and documentation. Also implements HB82Manager.java to provide access to 
 * inventory management features.
 * @author Brody Hughson
 * 4/20/25 (Last updated 8/4/2025)
 */
public class HB82TPSGui extends Application{
    //Global objects and Variables
    //Manager
    private HB82Manager manager;
    //TextFields and TextAreas
    private TextField inputBoxA;
    private TextField inputBoxB;
    private TextField inputBoxC;
    private TextArea transactionArea;
    private TextArea catalogArea;
    //ArrayList
    private ArrayList<HB82Product> catalog = new ArrayList<>();
    private StringBuilder catalogStr;
    //TransactionList; HB82TransactionList
    private HB82TransactionList transList;
    //Transaction; HB82Transaction
    private HB82Transaction transaction;
    //Root and Boxes
    private BorderPane root;
    //Labels
    private Label message;
    private Label inputTitleOne;
    private Label inputTitleTwo;
    private Label inputTitleThree;
    private Label dueTitle;
    private Label duePrint;
    private Label salesTaxTitle;
    private Label salesTaxPrint;
    private Label totalPrint;
    private Label changeTitle;
    private Label changePrint;
    private Label catalogTitle;
    private Label yourCartTitle;
    private Label transactionLabel;
    //Buttons
    private Button checkOutHome;
    private Button manageButton;
    private Button checkOutOne;
    private Button addButton;
    private Button removeButton;
    private Button cancelButton;
    private Button payButton;
    private Button backButton;
    private Button backManageButton;
    private Button exitButton;
    private Button loginButton;
    private Button logoutButton;
    private Button inventoryButton;
    private Button historyButton;
    private Button addProductButton;
    private Button changeStockButton;
    private Button changePriceButton;
    private Button deleteProdButton;
    private Button saveProdButton;
    //Data
    private double total = 0;
    private double salesTax = 0;
    private final double SALES_TAX_RATE = 0.1;
    private double due = 0;
    private double change = 0;
    
    //Start()
    // set up GUI components and display the window
    public void start(Stage stage) {
        //Initialize manager
        manager = new HB82Manager("manager", "manage");
        //Initialize catalog
        loadFromCatalog(catalog);
        //Initialize transList
        transList = new HB82TransactionList();
        loadFromHistory(transList);
        
        //Initialize Labels
        message = new Label("Welcome to General Store");
        message.setFont( new Font(20) );
        inputTitleOne = new Label("Product:");
        inputTitleOne.setFont(Font.font(16));
        inputTitleTwo = new Label("Quantity:");
        inputTitleTwo.setFont(Font.font(16));
        inputTitleThree = new Label("Price:");
        inputTitleThree.setFont(Font.font(16));
        catalogTitle = new Label("Catalog:");
        catalogTitle.setFont(new Font(18));
        yourCartTitle = new Label("Your Cart:");
        yourCartTitle.setFont(new Font(18));
        transactionLabel = new Label();
        transactionLabel.setFont( new Font(18) );
        dueTitle = new Label ("Due:");
        dueTitle.setFont(Font.font(16));
        duePrint = new Label (Double.toString(due));
        duePrint.setFont(Font.font(16));
        salesTaxTitle = new Label("Sales tax:");
        salesTaxTitle.setFont(Font.font(18));
        salesTaxPrint = new Label(Double.toString(salesTax));
        salesTaxPrint.setFont(Font.font(18));
        totalPrint = new Label(Double.toString(total));
        totalPrint.setFont(Font.font(16));
        changeTitle = new Label("Change:");
        changeTitle.setFont(Font.font(16));
        changePrint = new Label(Double.toString(change));
        changePrint.setFont(Font.font(16));
        
        //TextFields
        inputBoxA = new TextField();
        inputBoxA.setFont(Font.font(14));
        inputBoxB = new TextField();
        inputBoxB.setFont(Font.font(14));
        inputBoxC = new TextField();
        inputBoxC.setFont(Font.font(14));
        
        //TextAreas
        transactionArea = new TextArea();
        transactionArea.setFont(Font.font(16));
        transactionArea.setPrefWidth(200);
        transactionArea.setPrefHeight(100);
        transactionArea.setEditable(false);
        transactionArea.setWrapText(true);
        
        catalogArea = new TextArea();
        catalogArea.setFont(Font.font(16));
        catalogArea.setPrefWidth(200);
        catalogArea.setPrefHeight(100);
        catalogArea.setEditable(false);
        catalogArea.setWrapText(true);
        
        //Buttons
        //Home Page Buttons
        //CheckOutHome; Go from Home to Checkout1(Add to Transaction)
        checkOutHome = new Button("Check out");
        checkOutHome.setOnAction( e -> {
            toCheckOutOne();
                });
        
        //ManageButton; Go from Home to Manage page
        manageButton = new Button("Manage");
        manageButton.setOnAction(e -> toLogin());
        //End Home Page Buttons
        
        //Checkout1 (Add to Transaction) Page Buttons
        //CheckOutOne; Go from Checkout1 to CheckOut2(Pay)
        checkOutOne = new Button("Check out");
        checkOutOne.setOnAction(e -> {
            //Check if cart (transaction) is empty
            if(transaction.toString().isBlank()){
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Empty Cart");
                alert.setHeaderText("No products entered");
                alert.setContentText("Please enter a product and quantity");
                alert.showAndWait();
                inputBoxA.selectAll();
                inputBoxA.requestFocus();
            }
            else{
                toCheckOutTwo();
                processTotal();
            }
            
                });
        
        //AddButton; Calls addTransactionItem()
        addButton = new Button("Add");
        addButton.setOnAction(e -> addTransactionItem());
        
        //RemoveButton; Calls Transaction.removeItem()
        removeButton = new Button("Remove");
        removeButton.setOnAction(e -> {
            //Successful removal
            if(transaction.removeItem(inputBoxA.getText())){
                transactionArea.setText(transaction.toStringCheckOut());
            }
            //Unsuccessful removal (item not found)
            else{
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Removal failed");
                alert.setHeaderText("Item not found");
                alert.setContentText("Please enter a valid product name");
                alert.showAndWait();
                inputBoxA.selectAll();
                inputBoxA.requestFocus();
            }
        });
        
        //CancelButton; Clears & ends transaction
        cancelButton = new Button("Cancel");
        cancelButton.setOnAction(e -> cancel());
        //End Checkout1 Page Buttons
        
        //Checkout2 (Pay) Page Buttons
        //PayButton; Go from Checkout2 to Checkout3 (Thank you for Shopping)
        payButton = new Button("Pay");
        payButton.setOnAction(e -> processPay());
        
        //BackButton; Go from Checkout2 (Pay) to Checkout1 (Add to Transaction)
        backButton = new Button("Back");
        backButton.setOnAction(e -> goBack());
        //End Checkout2 Page Buttons
        
        //Checkout3 (Thank you) Page Button
        exitButton = new Button("Exit");
        exitButton.setOnAction(e -> {
            toHome();
        });
        
        //Login Buttons (reuses exitButton)
        loginButton = new Button("Login");
        loginButton.setOnAction(e -> {
           //If valid credentials, go to Manage
           if(manager.checkCredentials(
                   inputBoxA.getText(), inputBoxB.getText())){
               toManage();
           }
           //Invalid credentials
           else{
               Alert alert = new Alert(AlertType.ERROR);
               alert.setTitle("Invalid Credentials");
               alert.setHeaderText("Invalid username or password");
               alert.setContentText("Please enter valid credentials");
               alert.showAndWait();
               inputBoxA.selectAll();
               inputBoxA.requestFocus();
           }
        });
        
        //Manage Buttons
        //Inventory
        inventoryButton = new Button("Inventory");
        inventoryButton.setOnAction(e -> toInventory());
        //TransactionHistory
        historyButton = new Button("History");
        historyButton.setOnAction(e -> toHistory());
        //Logout
        logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> toLogin());
        //End Manage Buttons
        
        //Inventory Buttons
        //addProduct
        addProductButton = new Button("New");
        addProductButton.setOnAction(e -> addProduct());
        
        //changeStock
        changeStockButton = new Button("Set stock");
        changeStockButton.setOnAction(e -> setStock());
        
        //changePrice
        changePriceButton = new Button("Set price");
        changePriceButton.setOnAction(e -> setPrice());
        
        //deleteProduct
        deleteProdButton = new Button("Delete");
        deleteProdButton.setOnAction(e -> {
            //Successful deletion
            if(deleteProduct(inputBoxA.getText())){
                catalogArea.setText(catalogStr.toString());
            }
            //Unsuccessful removal (item not found)
            else{
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Removal failed");
                alert.setHeaderText("Item not found");
                alert.setContentText("Please enter a valid product name");
                alert.showAndWait();
                inputBoxA.selectAll();
                inputBoxA.requestFocus();
            }
        });
        
        //saveProd; Call writeToCatalog()
        saveProdButton = new Button("Save");
        saveProdButton.setOnAction(e -> writeToCatalog());
        
        //backManage
        backManageButton = new Button("Back");
        backManageButton.setOnAction(e -> goBackManage());
        
        //End Button
        
        //Home Page
        //Label HBox (container)
        HBox labelContainer = new HBox(20, message);
        labelContainer.setAlignment(Pos.CENTER);
        //Button VBox
        VBox homeButtonColumn = new VBox(20, checkOutHome, manageButton);
        homeButtonColumn.setAlignment(Pos.CENTER);
        
        //BorderPane
        root = new BorderPane();
        root.setPadding(new Insets(10, 5, 10, 5));
        root.setTop(labelContainer);
        root.setCenter(homeButtonColumn);
        
        //Scene
        Scene scene = new Scene(root, 500, 400);
        stage.setScene(scene);
        
        //Stage
        stage.setTitle("Welcome to General Store");
        stage.show();
    } // end start()
    
    //Private helper methods
    //GUI Transitions
    //toCheckOutOne(); Adds and removes root children to create Checkout1
    private void toCheckOutOne(){
        //Initialize catalogStr with StringBuilder object, append with catalog
        catalogStr = new StringBuilder();
        for(int i = 0; i < catalog.size(); ++i){
            catalogStr.append(catalog.get(i).toString());
            catalogStr.append("\n");
        }
        //Create new transaction
        transaction = new HB82Transaction();
        //Change Labels
        message.setText("Enter product name and quantity");
        inputTitleOne.setText("Product:");
        inputTitleTwo.setText("Quantity:");
        //Set transactionArea
        transactionArea.setText(transaction.toStringCheckOut());
        transactionArea.setPrefWidth(200);
        transactionArea.setPrefHeight(150);
        //Set catalogArea
        //Set transactionArea
        catalogArea.setText(catalogStr.toString());
        catalogArea.setPrefWidth(200);
        catalogArea.setPrefHeight(150);
        //Clear
        root.setCenter(null);
        //Create elements for Checkout1
        //Input
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo);
        VBox inputBoxLines = new VBox(10, inputBoxA, inputBoxB);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        //Displayed Information
        HBox catalogCartTitles = new HBox(40, catalogTitle, yourCartTitle);
        catalogCartTitles.setAlignment(Pos.CENTER);
        HBox catalogCartLists = new HBox(20, catalogArea, transactionArea);
        catalogCartLists.setAlignment(Pos.CENTER);
        VBox catalogCartContainer = new VBox(20, catalogCartTitles, 
                catalogCartLists);
        catalogCartContainer.setAlignment(Pos.CENTER);
        VBox contentContainer = new VBox(20, catalogCartContainer,
                inputContainer);
        contentContainer.setAlignment(Pos.CENTER);
        //Button container
        HBox transButtonLine = new HBox(20, addButton, removeButton, 
                checkOutOne, cancelButton);
        transButtonLine.setAlignment(Pos.CENTER);
        root.setCenter(contentContainer);
        root.setBottom(transButtonLine);
        inputBoxA.requestFocus();
    }//end toCheckOutOne()
    
    //toCheckOutTwo(); Adds and removes root children to create Checkout2
    private void toCheckOutTwo(){
        //Change Labels
        message.setText("Enter payment amount");
        inputTitleOne.setText("Total:");
        inputTitleTwo.setText("Amount: $");
        //Change inputBoxA length & Default text
        inputBoxA.setPrefWidth(60);
        inputBoxA.setText("0.00");
        //Change size of TextArea
        transactionArea.setPrefWidth(100);
        //Clear
        root.setCenter(null);
        root.setBottom(null);
        //Create elements for Checkout2
        
        //Displayed Information
        HBox salesTaxContainer = new HBox(20, salesTaxTitle, salesTaxPrint);
        salesTaxContainer.setAlignment(Pos.CENTER);
        VBox transactionContainer = new VBox(20, yourCartTitle, transactionArea,
                salesTaxContainer);
        transactionContainer.setAlignment(Pos.CENTER);
        //Total, Amount, and Due
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo, 
                dueTitle);
        VBox inputBoxLines = new VBox(10, totalPrint, inputBoxA, duePrint);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        //Button Container
        VBox payButtonContainer = new VBox(10, payButton, backButton);
        VBox rightContainer = new VBox(20, inputContainer, payButtonContainer);
        rightContainer.setAlignment(Pos.CENTER);
        root.setCenter(transactionContainer);
        root.setRight(rightContainer);
        
        //Create margin between center and right
        root.setMargin(transactionContainer, new Insets(0, 10, 0, 0));
    }//End toCheckOutTwo()
    
    //toCheckOutThree(); Adds and removes root children to create Checkout3
    private void toCheckOutThree(){
        //Change Label
        message.setText("Thank you for shopping at General Store");
        changePrint.setText("$" + String.format("%.2f", change));
        //Clear
        root.setCenter(null);
        root.setRight(null);
        //Create elements for Checkout3
        HBox changeContainer = new HBox(10, changeTitle, changePrint);
        changeContainer.setAlignment(Pos.CENTER);
        VBox contentContainer = new VBox(40, changeContainer, exitButton);
        contentContainer.setAlignment(Pos.CENTER);
        root.setCenter(contentContainer);
    }//end toCheckOutThree()
    
    //toHome(); Adds and removes root children to recreate Home screen
    private void toHome(){
        //Change Label
        message.setText("Welcome to General Store");
        //Clear
        root.setCenter(null);
        //Create elements for Home
        //Button VBox
        VBox homeButtonColumn = new VBox(20, checkOutHome, manageButton);
        homeButtonColumn.setAlignment(Pos.CENTER);
        root.setCenter(homeButtonColumn);
    }//end toHome()
    
    //toLogin(); Adds and removes root children to create Login screen
    private void toLogin(){
        //Clear
        root.setCenter(null);
        //Change Labels
        message.setText("Enter credentials \n"
                + "(Username: manager\nPassword: manage)");
        inputTitleOne.setText("Username:");
        inputTitleTwo.setText("Password:");
        
        //Clear inputBoxes
        inputBoxA.setText("");
        inputBoxB.setText("");
        
        //Input
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo);
        VBox inputBoxLines = new VBox(10, inputBoxA, inputBoxB);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        
        //Button container
        HBox buttonContainer = new HBox(10, loginButton, exitButton);
        buttonContainer.setAlignment(Pos.CENTER);
        
        //Credentials container
        VBox credentContainer = new VBox(20, inputContainer, buttonContainer);
        credentContainer.setAlignment(Pos.CENTER);
        root.setCenter(credentContainer);
    }//end toLogin()
    
    //toManage(); Adds and removes root children to create Manage screen
    private void toManage(){
        //Clear
        root.setCenter(null);
        //Change Labels
        message.setText(manager.toString());
        
        //Clear inputBox text
        inputBoxA.setText("");
        inputBoxB.setText("");
        
        //Button container
        VBox buttonContainer = new VBox(10, inventoryButton, historyButton, 
                logoutButton);
        buttonContainer.setAlignment(Pos.CENTER);
        
        root.setCenter(buttonContainer);
    }//end toManage()
    
    //toInventory(); Adds and removes root children to create Inventory screen
    private void toInventory(){
        //Clear
        root.setCenter(null);
        //Change Labels
        message.setText("Inventory");
        inputTitleOne.setText("Product:");
        inputTitleTwo.setText("Stock:");
        //Change catalogPrint
        catalogStr = new StringBuilder();
        for(int i = 0; i < catalog.size(); ++i){
            catalogStr.append(catalog.get(i).toStringInventory());
            catalogStr.append("\n");
        }
        //Change catalogArea text and size
        catalogArea.setText(catalogStr.toString());
        catalogArea.setPrefWidth(250);
        
        //Clear inputBox text
        inputBoxA.setText("");
        inputBoxB.setText("");
        
        //Displayed Information
        HBox catalogContainer = new HBox(catalogArea);
        catalogContainer.setAlignment(Pos.CENTER);
        //Input
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo, 
                inputTitleThree);
        VBox inputBoxLines = new VBox(10, inputBoxA, inputBoxB, inputBoxC);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        //Button container
        HBox buttonContainer = new HBox(10, addProductButton, changeStockButton,
                changePriceButton, deleteProdButton, saveProdButton,
                backManageButton);
        buttonContainer.setAlignment(Pos.CENTER);
        
        //contentContainer
        VBox contentContainer = new VBox(20, inputContainer, 
                buttonContainer);
        
        root.setCenter(catalogContainer);
        root.setBottom(contentContainer);
        
        //Create margin between center and right
        root.setMargin(contentContainer, new Insets(10, 0, 0, 0));
    }
    
    //toHistory(); Adds and removes root children to create History screen
    private void toHistory(){
        //Clear
        root.setCenter(null);
        root.setBottom(null);
        //Change Labels
        message.setText("Transaction History");
        inputTitleOne.setText("Most bought:");
        inputTitleTwo.setText("Least bought:");
        
        //Change transactionArea to transactionList
        transactionArea.setText(transList.toString());
        //Change transactionArea size
        transactionArea.setPrefWidth(250);
        
        //Change inputBoxes; calcMostLeastBought()
        //If statement to prevent method call if transList is empty
        if(!transList.getTransactionList().isEmpty()){
            calcMostLeastBought();
        }
        
        //Displayed Information
        HBox transListContainer = new HBox(transactionArea);
        transListContainer.setAlignment(Pos.CENTER);
        //Input
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo);
        VBox inputBoxLines = new VBox(10, inputBoxA, inputBoxB);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        //Button container
        HBox buttonContainer = new HBox(backManageButton);
        buttonContainer.setAlignment(Pos.CENTER);
        
        //contentContainer
        VBox contentContainer = new VBox(20, inputContainer, 
                buttonContainer);
        
        root.setCenter(transListContainer);
        root.setBottom(contentContainer);
        
        //Create margin between center and right
        root.setMargin(contentContainer, new Insets(10, 0, 0, 0));
    }//end toHistory()
    
    //goBack(); Adds and removes root children to recreate Checkout1
    private void goBack(){
        //Change Labels
        message.setText("Enter product name and quantity");
        inputTitleOne.setText("Product:");
        inputTitleTwo.setText("Quantity:");
        //Change inputBoxA length & Default text
        inputBoxA.setPrefWidth(60);
        inputBoxA.clear();
        inputBoxB.clear();
        
        //Change transactionArea and catalogArea size
        transactionArea.setPrefWidth(200);
        transactionArea.setPrefHeight(150);
        catalogArea.setPrefWidth(200);
        catalogArea.setPrefHeight(150);
        //Clear
        root.setCenter(null);
        root.setRight(null);
        //Create elements for Checkout1
        VBox inputBoxTitles = new VBox(10, inputTitleOne, inputTitleTwo);
        VBox inputBoxLines = new VBox(10, inputBoxA, inputBoxB);
        HBox inputContainer = new HBox(10, inputBoxTitles, inputBoxLines);
        inputContainer.setAlignment(Pos.CENTER);
        HBox catalogCartTitles = new HBox(40, catalogTitle, yourCartTitle);
        catalogCartTitles.setAlignment(Pos.CENTER);
        HBox catalogCartLists = new HBox(20, catalogArea, transactionArea);
        catalogCartLists.setAlignment(Pos.CENTER);
        VBox catalogCartContainer = new VBox(20, catalogCartTitles, 
                catalogCartLists);
        catalogCartContainer.setAlignment(Pos.CENTER);
        VBox contentContainer = new VBox(20, catalogCartContainer,
                inputContainer);
        contentContainer.setAlignment(Pos.CENTER);
        //Button container
        HBox transButtonLine = new HBox(20, addButton, removeButton, 
                checkOutOne, cancelButton);
        transButtonLine.setAlignment(Pos.CENTER);
        root.setCenter(contentContainer);
        root.setBottom(transButtonLine);
    }//end goBack()
    
    //goBackManage(); Adds and removes root children to recreate Manage screen
    private void goBackManage(){
        //Clear
        root.setCenter(null);
        root.setBottom(null);
        //Change Labels
        message.setText(manager.toString());
        
        //Clear inputBoxes
        inputBoxA.clear();
        inputBoxB.clear();
        inputBoxC.clear();
        
        //Reset inputBoxes to editable and reset width
        inputBoxA.setEditable(true);
        inputBoxB.setEditable(true);
        inputBoxA.setPrefWidth(100);
        inputBoxB.setPrefWidth(100);
        
        //Button container
        VBox buttonContainer = new VBox(10, inventoryButton, historyButton, 
                logoutButton);
        buttonContainer.setAlignment(Pos.CENTER);
        
        root.setCenter(buttonContainer);
    }//End goBackManage()
    
    /*cancel(); Adds and removes root children to recreate Home. Removes
    ArrayList entry for transaction*/
    private void cancel(){
        //Change Label
        message.setText("Welcome to General Store");
        //Clear
        root.setCenter(null);
        root.setBottom(null);
        //Create elements for Home
        //Button VBox
        VBox homeButtonColumn = new VBox(20, checkOutHome, manageButton);
        homeButtonColumn.setAlignment(Pos.CENTER);
        root.setCenter(homeButtonColumn);
    }//end toHome()
    //End GUI Transition methods
    
    //Transaction processing methods
    /*addTransactionItem(); takes intput from textField objects to add a product
    to the transaction as a new HB82TransactionItem*/
    private void addTransactionItem(){
        boolean validProdName = false;
        boolean validProdQuantity = false;
        //Temporary product variables for creating new transactionItem
        String prodName;
        int stock = 0;
        double price = 0;
        int quantity = 0;
        //Check if product name is valid
        //Check for empty input
        if(inputBoxA.getText().isBlank()){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid name");
            alert.setContentText("Please enter a valid product name");
            alert.showAndWait();
            inputBoxA.selectAll();
            inputBoxA.requestFocus();
            return;
        }
        else{
            prodName = inputBoxA.getText().toLowerCase();
        }
        //Loop through catalog
        for(int i = 0; i < catalog.size(); ++i){
            //If match is found, update validProduct and break loop
            if(prodName.equals(catalog.get(i).getName().toLowerCase()) == true){
                validProdName = true;
                prodName = catalog.get(i).getName();
                stock = catalog.get(i).getStock();
                price = catalog.get(i).getPrice();
                
                //Break loop
                i = catalog.size();
            }
        }
        //Not valid product name
        if(!validProdName){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid name");
            alert.setContentText("Please enter a valid product name");
            alert.showAndWait();
            inputBoxA.selectAll();
            inputBoxA.requestFocus();
            return;
        }
        //Check if quantity is valid
        try{
            //Get quantity from inputBoxB
            quantity = Integer.parseInt(inputBoxB.getText());
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid quantity");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
            return;
        }
        //Validate that user is purchasing quantity <= stock
        if(quantity <= stock){
            validProdQuantity = true;
        }
        else{
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid quantity");
            alert.setContentText("Quantity exceeds number of items in stock");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
            return;
        }
        //If valid, add Transaction Item
        if(validProdName && validProdQuantity){
            transaction.addItem(prodName, stock, price, quantity);
            
            //Change transactionPrint Label
            transactionArea.setText(transaction.toStringCheckOut());
            
            //Clear inputBoxes (For quality of service)
            inputBoxA.clear();
            inputBoxB.clear();
        }
    }//End addTransactionItem()
    
    /*processTotal(); Adds value of subtotal field for each Transaction Item
    in ArrayList transactionList. Outputs Salestax on sale, and adds that to
    sum of subtotal fields to get total*/
    private void processTotal(){
        int size = transaction.getTransaction().size();
        int sumSubTotal = 0;
        //Calculate subtotal
        for(int i = 0; i < size; ++i){
            sumSubTotal += transaction.getTransaction().get(i).getSubTotal();
            /*Update subTotal for each transactionItem to include sales tax
            (For recording total revenue from sale; does not affect total)*/
            double prevSubTotal = transaction.getTransaction().get(i)
                    .getSubTotal();
            transaction.getTransaction().get(i).setSubTotal(prevSubTotal + 
                    (prevSubTotal * SALES_TAX_RATE));
        }
        //Calc Sales tax
        salesTax = sumSubTotal * SALES_TAX_RATE;
        //Calculate total
        total = sumSubTotal + salesTax;
        
        //Set due to total
        due = total;
        
        //Change salesTax, total, and due Labels
        totalPrint.setText("$" + Double.toString(total));
        salesTaxPrint.setText("$" + String.format("%.2f", salesTax));
        duePrint.setText("$" + Double.toString(due));
    }//End processTotal()
    
    /*processPay(); Takes input from inputBoxA, subtracts input from due.
    Updates duePrint to show amount user still needs to pay. Once user enters
    enough for due to become 0, toCheckOutThree() is called. If due becomes
    <0, negates negative value of due, and assigns due to change*/
    private void processPay(){
        double payAmount = 0;
        //Validate and get input from inputBoxA
        try{
            payAmount = Double.parseDouble(inputBoxA.getText());
            //Round to nearest hundredth
            payAmount = Math.round(payAmount * 100.0)/ 100.0;
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid amount");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxA.selectAll();
            inputBoxA.requestFocus();
            return;
        }
        //Validate that payAmount is within a plausible range
        if(payAmount < 0 || payAmount > 1000){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid amount");
            alert.setContentText("Amount paid is outside of plausible range");
            alert.showAndWait();
            inputBoxA.selectAll();
            inputBoxA.requestFocus();
            return;
        }
        //Decrement due by payAmount
        due -= payAmount;
        //Round to remove decimal point imprecision
        due = Math.round(due * 100.0) / 100.0;
        //If due>0, continue prompting for pay
        if(due > 0){
            duePrint.setText("$" + Double.toString(due));
            inputBoxA.selectAll();
            inputBoxA.requestFocus();
        }
        /*If due < 0, negate due, assign it to change, 
        and call toCheckOutThree()*/
        else{
            change = due * (-1);
            //Eliminate decimal point < 0.01
            if(change < 0.01){
                //Typecast double change to integer, then back to double
                change = (int)change;
                change = (double)change;
            }
            transList.addTransaction(transaction);
            updateStock();
            //Save transaction to history
            writeToHistory();
            toCheckOutThree();
        }
    }//end processPay()
    
    /*updateStock();Loops through transaction, decrements Product stock by the
    quantity of the corresponding TransactionItem*/
    private void updateStock(){
        int transSize = transaction.getTransaction().size();
        int catalogSize = catalog.size();
        //Loop through transaction
        for(int i = 0; i < transSize; ++i){
            //Loop through catalog, compare name fields
            for(int j = 0; j < catalogSize; ++j){
                //If TI.Prod.name == catalog.Prod.name, c.P.stock -= TI.quantity
                if(transaction.getTransaction().get(i).getItem().equals(
                        catalog.get(j))){
                    //Decrement Product stock by TransactionItem quantity
                    catalog.get(j).setStock(catalog.get(j).getStock() - 
                            transaction.getTransaction().get(i).getQuantity());
                    /*Set TI.Prod.stock to c.P.stock to reflect update in
                    history*/
                    transaction.getTransaction().get(i).getItem().setStock(
                            catalog.get(j).getStock());
                }
            }//Exit catalog loop
        }//Exit transaction loop
        //Call writeToCatalog() to update product stock in memory
        writeToCatalog();
    }//end updateStock()
    
    /*addProduct(); Takes user input, and uses input to create new Product in
    catalog*/
    private void addProduct(){
        //Temporary variables
        String name;
        int stock;
        double price;
        
        //Get name
        name = inputBoxA.getText();
        
        //Get stock
        try{
            //Get quantity from inputBoxB
            stock = Integer.parseInt(inputBoxB.getText());
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid stock");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
            return;
        }
        //Get price
        try{
            //Get quantity from inputBoxB
            price = Double.parseDouble(inputBoxC.getText());
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid price");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxC.selectAll();
            inputBoxC.requestFocus();
            return;
        }
        
        //Add new Product to catalog
        catalog.add(new HB82Product(name, stock, price));
        
        //Reinitialize catalogStr
        catalogStr = new StringBuilder();
        for(int i = 0; i < catalog.size(); ++i){
            catalogStr.append(catalog.get(i).toStringInventory());
            catalogStr.append("\n");
        }
        //Change catalogArea
        catalogArea.setText(catalogStr.toString());
    }//end addProduct()
    
    /*deleteProduct(); Takes String name from input, removes Product in catalog
    with the same name*/
    private boolean deleteProduct(String name){
        //Loop through catalog
        for(int i = 0; i < catalog.size(); ++i){
            //Compare para name to catalog.Product.name field
            //Match found
            if(name.toLowerCase().equals(catalog.get(i).
                    getName().toLowerCase())){
                catalog.remove(i);
                //Reinitialize catalogStr
                catalogStr = new StringBuilder();
                for(int j = 0; j < catalog.size(); ++j){
                    catalogStr.append(catalog.get(j).toStringInventory());
                    catalogStr.append("\n");
                }
                return true;
            }
        }
        return false;
    }//end deleteProduct()
    
    /*setStock(); Takes user input, compares String name to Product field name, 
    and changes Product stock to user input if it finds a match*/
    private void setStock(){
        //Temporary variables
        String name = inputBoxA.getText();
        int stock;
        
        //Get stock
        try{
            //Get quantity from inputBoxB
            stock = Integer.parseInt(inputBoxB.getText());
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid stock");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
            return;
        }
        //Loop through catalog
        for(int i = 0; i < catalog.size(); ++i){
            //Match found
            if(name.equals(catalog.get(i).getName())){
                catalog.get(i).setStock(stock);
                
                //Reinitialize catalogStr
                catalogStr = new StringBuilder();
                for(int j = 0; j < catalog.size(); ++j){
                    catalogStr.append(catalog.get(j).toStringInventory());
                    catalogStr.append("\n");
                }
                //Change catalogArea
                catalogArea.setText(catalogStr.toString());
                return;
            }
        }
        //No match found
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Invalid Input");
        alert.setHeaderText("Invalid name");
        alert.setContentText("Please enter a valid name");
        alert.showAndWait();
        inputBoxA.selectAll();
        inputBoxA.requestFocus();
    }//end setStock()
    
    /*setPrice(); Takes user input, compares String name to Product field name, 
    and changes Product price to user input if it finds a match*/
    private void setPrice(){
        //Temporary variables
        String name = inputBoxA.getText();
        double price;
        
        //Get stock
        try{
            //Get quantity from inputBoxB
            price = Double.parseDouble(inputBoxC.getText());
        }
        //Catch exceptions
        catch(NumberFormatException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Invalid price");
            alert.setContentText("Please enter a valid number");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
            return;
        }
        //Loop through catalog
        for(int i = 0; i < catalog.size(); ++i){
            //Match found
            if(name.equals(catalog.get(i).getName())){
                catalog.get(i).setPrice(price);
                
                //Reinitialize catalogStr
                catalogStr = new StringBuilder();
                for(int j = 0; j < catalog.size(); ++j){
                    catalogStr.append(catalog.get(j).toStringInventory());
                    catalogStr.append("\n");
                }
                //Change catalogArea
                catalogArea.setText(catalogStr.toString());
                return;
            }
        }
        //No match found
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Invalid Input");
        alert.setHeaderText("Invalid name");
        alert.setContentText("Please enter a valid name");
        alert.showAndWait();
        inputBoxA.selectAll();
        inputBoxA.requestFocus();
    }//end setPrice()
    
    /*calcMostLeastBought(); Loops through transactionList, sets inputBoxes
    to most and least bought Products*/
    private void calcMostLeastBought(){
        //Variables for most bought product and least bought product
        String mostBought;
        String leastBought;
        String mostBoughtPrint;
        String leastBoughtPrint;
        int numMostBought;
        int numLeastBought;
        int indexOfMost;
        int indexOfLeast;
        
        /*ArrayLists to store names of unique products, price of each product, &
        quantity bought of each*/
        ArrayList<String> prodList = new ArrayList<>();
        ArrayList<Integer> countList = new ArrayList<>();
        ArrayList<Double> priceList = new ArrayList<>();
        
        //Loop through transList
        for(int i = 0; i < transList.getTransactionList().size(); ++i){
            //Loop through transaction
            for(int j = 0; j < transList.getTransactionList().get(
                    i).getTransaction().size(); ++j){
                //Boolean to track if product is new
                boolean isNewProduct = true;
                //Loop through prodList
                for(int k = 0; k < prodList.size(); ++k){
                    /*If product name equals name of prodList element, 
                    isNewProduct = false & add product quantity to countList
                    element corresponding to prodList element*/
                    if(transList.getTransactionList().get(
                        i).getTransaction().get(
                            j).getItem().getName().equals(prodList.get(k))){
                        //Product name will not be added to prodList
                        isNewProduct = false;
                        
                        //CountList.get(k) += transactionItem.quantity
                        countList.set(k, (countList.get(k) + 
                            transList.getTransactionList().get(
                            i).getTransaction().get(j).getQuantity()));
                    }
                }//end prodList loop
                /*If product is new, add to prodList & add corresponding 
                countList element*/
                if(isNewProduct){
                    //Add product name
                    prodList.add(transList.getTransactionList().get(
                        i).getTransaction().get(
                            j).getItem().getName());
                    //Create element to count quantity bought
                    countList.add(transList.getTransactionList().get(
                            i).getTransaction().get(j).getQuantity());
                    //Add product price
                    priceList.add(transList.getTransactionList().get(
                        i).getTransaction().get(
                            j).getItem().getPrice());
                }
            }//end transaction loop
        }//end transactionList loop
        
        /*Method has now looped through entire transaction history 
        & counted quantity bought for each Product*/
        //Loop through countList to find indeces of highest and lowest values;
        indexOfMost = 0;
        indexOfLeast = 0;
        for(int i = 0; i < countList.size(); ++i){
            //New highest
            if(countList.get(i) > countList.get(indexOfMost)){
                indexOfMost = i;
            }
            //New lowest
            if(countList.get(i) < countList.get(indexOfLeast)){
                indexOfLeast = i;
            }
        }//end of countList loop
        
        /*Can now assign inputBoxes with string displaying 
        (name, quantity, revenue)*/
        mostBought = prodList.get(indexOfMost);
        leastBought = prodList.get(indexOfLeast);
        numMostBought = countList.get(indexOfMost);
        numLeastBought = countList.get(indexOfLeast);
        mostBoughtPrint = mostBought + "; Quantity: " + numMostBought + 
                "; Revenue: $" + 
                ((numMostBought * priceList.get(indexOfMost)) + 
                ((numMostBought * priceList.get(indexOfMost)) * 0.1));
        leastBoughtPrint = leastBought + "; Quantity: " + numLeastBought + 
                "; Revenue: $" + 
                ((numLeastBought * priceList.get(indexOfLeast)) + 
                ((numLeastBought * priceList.get(indexOfLeast)) * 0.1));
        inputBoxA.setText(mostBoughtPrint);
        inputBoxB.setText(leastBoughtPrint);
        
        //Set inputBoxes to uneditable for Transaction History screen
        inputBoxA.setEditable(false);
        inputBoxB.setEditable(false);
        //Adjust inputBox size for display
        inputBoxA.setPrefWidth(250);
        inputBoxB.setPrefWidth(250);
    }//end calcMostLeastBought()
    
    //File Operation methods
    /*loadFromHistory();Read key data from history, use to recreate transaction
    *objects to populate transactionList*/
    private void loadFromHistory(HB82TransactionList list){
        //Filename
        String fileName = "data/history.txt";
        
        //ArrayList for read data
        ArrayList<String> load = new ArrayList<>();
        
        //Scanner
        Scanner fileIn = null;
        //Boolean for successful file read
        boolean success = false;
        
        //Open file
        try{
            //Open file
            fileIn = new Scanner(Path.of(fileName));
            
            //Read from file
            while(fileIn.hasNextLine()){
                String input = fileIn.nextLine();
                load.add(input);
            }
            //Set success to true is successful
            success = true;
        }
        catch(IOException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("File Operation Failed");
            alert.setHeaderText("ERROR");
            alert.setContentText("Failed to open file");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
        }
        finally{
            //Close file
            if(fileIn != null){
                fileIn.close();
            }
            
            //Sort if file read successful
            if(success){
                //Variables for transaction and transactionItems
                HB82Transaction transaction = new HB82Transaction();
                int numOfTransactions = 0;
                String date = "XXXX-XX-XX";
                String name = "XXXX";
                int stock = 0;
                double price = 0;
                int quantity = 0;
                double revenue = 0;
                
                //Loop through arr
                for(int i = 0; i < load.size(); ++i){
                    //Sort for date
                    if((load.get(i).length() == 10) && 
                            (load.get(i).charAt(4) == '-') && 
                            (load.get(i).charAt(7) == '-')){
                        //We now have the position of a date
                        date = load.get(i);
                        //Create new transaction object
                        transaction = new HB82Transaction(date);
                        //Add transaction to transList
                        list.addTransaction(transaction);
                        //Increment numOfTransactions
                        ++numOfTransactions;
                    }
                    //Sort for name w/ASCII value comparison
                    else if(load.get(i).charAt(0) >= 'A' && 
                            load.get(i).charAt(0) <= 'Z' ){
                        //We now have the position of a name
                        name = load.get(i);
                        
                        //The next four positions are numeric data
                        //Get 1st number; stock
                        stock = Integer.parseInt(load.get(i + 1));
                        //Get 2nd number; price
                        price = Double.parseDouble(load.get(i + 2));
                        //Get 3rd number; quantity
                        quantity = Integer.parseInt(load.get(i + 3));
                        //Get 4th number; revenue
                        revenue = Double.parseDouble(load.get(i + 4));
                        
                        //Create and add transactionItem to latest transaction
                        list.getTransactionList().get(numOfTransactions - 1).
                                addItemFromFile(name, stock, price, 
                                        quantity, revenue);
                    }
                }//end loop
            }//end success block
        }//end finally block
    }
    /*loadFromCatalog(); Read key data from catalog file to recreate products
    to populate catalog*/
    private void loadFromCatalog(ArrayList<HB82Product> list){
        //Filename
        String fileName = "data/catalog.txt";
        
        //ArrayList for read data
        ArrayList<String> load = new ArrayList<>();
        
        //Scanner
        Scanner fileIn = null;
        //Boolean for successful file read
        boolean success = false;
        
        //Open file
        try{
            //Open file
            fileIn = new Scanner(Path.of(fileName));
            
            //Read from file
            while(fileIn.hasNextLine()){
                String input = fileIn.nextLine();
                load.add(input);
            }
            //Set success to true is successful
            success = true;
        }
        catch(IOException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("File Operation Failed");
            alert.setHeaderText("ERROR");
            alert.setContentText("Failed to open file");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
        }
        finally{
            //Close file
            if(fileIn != null){
                fileIn.close();
            }
            
            //Sort if file read successful
            if(success){
                //Variables for Product
                HB82Product prod;
                String name = "XXXX";
                int stock = 0;
                double price = 0;
                
                //Loop through arr
                for(int i = 0; i < load.size(); ++i){
                    //Sort for name w/ASCII value comparison
                    if(load.get(i).charAt(0) >= 'A' && 
                            load.get(i).charAt(0) <= 'Z' ){
                        //We now have the position of a name
                        name = load.get(i);
                        
                        //The next two positions are numeric data
                        //Get 1st number; stock
                        stock = Integer.parseInt(load.get(i + 1));
                        //Get 2nd number; price
                        price = Double.parseDouble(load.get(i + 2));
                        
                        //Fully initialize Products with read data
                        list.add(prod = new HB82Product(name, stock, price));
                    }
                }//end loop
            }//end success block
        }//end finally block
    }
    
    /*writeToHistory();Loop through transaction, get key data for each 
    *transactionItem (date, prod name, quantity, revenue),
    and write data to file*/
    private void writeToHistory(){
        //Filename
        String fileName = "data/history.txt";
        
        /*Create BufferedWriter object for efficiently writing to file,
          declaring it with a FileWriter object set to true to append*/
        try(BufferedWriter writer = 
                new BufferedWriter(new FileWriter(fileName, true))){
            /*Loop through transaction ArrayList, get key data
            *(date, name, stock, price, quantity, subTotal)
            *Write to file such that the TransactionItem objects can be
            *recreated using loadFromHistory()*/
            //Write transaction date
            writer.write(transaction.getDate() + "\n");
            for(int i = 0; i < transaction.getTransaction().size(); ++i){
                //Retrieve key data for each transactionItem, write to file
                //HB82Product key data
                writer.write(transaction.getTransaction().get(i).getItem()
                        .getName() + "\n");
                writer.write(transaction.getTransaction().get(i).getItem()
                        .getStock() + "\n");
                writer.write(transaction.getTransaction().get(i).getItem()
                        .getPrice() + "\n");
                //Quantity and subTotal
                writer.write(transaction.getTransaction().get(i)
                        .getQuantity() + "\n");
                writer.write(transaction.getTransaction().get(i)
                        .getSubTotal() + "\n");
            }//end for loop
        }
        catch(IOException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("File Operation Failed");
            alert.setHeaderText("ERROR");
            alert.setContentText("Failed to open file");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
        }
    }//end writeToHistory()
    
    /*writeToCatalog(); Clear file to make way for updated catalog
    *Loop through catalog, get key data for each product
    *(prod name, stock, price), and write data to file*/
    private void writeToCatalog(){
        //Filename
        String fileName = "data/catalog.txt";
        
        /*Create BufferedWriter object for efficiently writing to file.
        * FileWriter will not be set to true so that the old catalog will
        * be replaced with the new catalog (if products are added/removed)*/
        try(BufferedWriter writer = 
                new BufferedWriter(new FileWriter(fileName))){
            /*Loop through catalog ArrayList, get key data
            *(name, stock, price). Write to file such that the Product objects 
            *can be recreated using loadFromCatalog()*/
            for(int i = 0; i < catalog.size(); ++i){
                //Retrieve key data for each Product, write to file
                //HB82Product key data
                writer.write(catalog.get(i).getName() + "\n");
                writer.write(catalog.get(i).getStock() + "\n");
                writer.write(catalog.get(i).getPrice() + "\n");
            }//end for loop
        }
        catch(IOException e){
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("File Operation Failed");
            alert.setHeaderText("ERROR");
            alert.setContentText("Failed to open file");
            alert.showAndWait();
            inputBoxB.selectAll();
            inputBoxB.requestFocus();
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args); // Run this Application
    }
    
}
