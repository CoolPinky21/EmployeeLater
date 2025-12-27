 /*
  Ashley Palmer
July 2025
Chapter 10
*/
public class EmployeeMain{
//declare variables
   String name;
   String number;
   String date;
   //the constructor
   public EmployeeMain(String empName, String empNumber, String empDate){
      name = empName;
      number = empNumber;
      date = empDate;
   }
   //my setters
   public void setName(String empName){
      name = empName;
   }
   public void setNumber(String empNumber){
      number = empNumber;
   }
   public void setDate(String empDate){
      date = empDate;
   }
   //my getters
   public String getName(){
      return name;
   }
   public String getNumber(){
      return number;
   }
   public String getDate(){
      return date;
   }
}