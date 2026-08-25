/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart1;

/**
 *
 * @author Student
 */
public class Registration { //start of class
    
    String userName;
    String passWord;
    String cellPhone;
    
   public boolean checkUserName(String username){//start of username method
      if(username.contains("@") && username.length() >= 3){
         return true;
      }else{
         return false;
      }
       
   }//end of username method
   
   public boolean checkPasswordComplexity(String password){//start of password method
       if(password.length() >= 8 && password.matches(".*[A-Z].*") && password.matches(".*[A-Z].*") && password.matches(".*\\d.*") && password.matches(".*[^a-zA-Z0-9].*")){
           return true;
           
       }else{
           return false;  
       }
       
   }// end of password method
   
   public boolean checkCallPhoneNumber(String cellphone){ //start of cellphone method
       
       if(cellphone.matches(".*\\+27[0-9][9]$") || cellphone.matches(".*^0[0-9][9]")){
           return true;
       }else{
           return false;
       }
       
   } //end of cellphone method
   
   public String registerUser(String username, String password, String cellphone){
       
       if(checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellphone)){
           
           this.userName = username;
           this.passWord = password;
           this.cellPhone = cellphone;
           
           return "Registration was a success";
       }else{
           return "Registration was unsucessfull";
       }
       
   }
   
   public boolean registorStatus(String username, String password, String cellphone){
       
       if(checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellphone)){
           return true;
       }else{
           return false;
       }
   }

    private boolean checkCellPhoneNumber(String cellphone) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   
           
    
}//end of class
