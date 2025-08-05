/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hb82tpsgui;

/**HB82Manager.java
 * Creates Manager object with the ability to access Manage view
 * Fields: username, password
 * Constructors: HB82Manager(), HB82Manager(username, password)
 * Methods: getUsername(), getPassword(), setUsername(), setPassword(),
 * checkCredentials(), toString()
 * @author Brody Hughson
 * 4/25/25
 */
public class HB82Manager {
    //Fields
    private String username;
    private String password;
    
    //Constructors
    //Default
    public HB82Manager(){
        username = "USERNAME";
        password = "PASSWORD";
    }
    //Two-para
    public HB82Manager(String username, String password){
        this.username = username;
        this.password = password;
    }
    
    //Methods
    //Mutators
    public void setUsername(String username){
        this.username = username;
    }
    public void setPassword(String password){
        this.password = password;
    }
    //Accessors
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    
    /*checkCredentials(); Compares user input to username and password fields.
    Returns true if user input matches fields, and false if they do not match
    or if fields equal default values*/
    public boolean checkCredentials(String username, String password){
        //Credentials are default values; return false
        if(this.username.equals("USERNAME") || this.password.equals(
                "PASSWORD")){
            return false;
        }
        //Valid credentials
        if(this.username.equals(username) && this.password.equals(password)){
            return true;
        }
        //Invalid credentials
        return false;
    }
    
    //toString()
    public String toString(){
        return "Welcome " + username;
    }
}
