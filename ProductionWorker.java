 /*
  Ashley Palmer
July 2025
Chapter 10
*/
public class ProductionWorker extends EmployeeMain{
   //declare variables
   int shift;
   double payRate;
   //my constructor
   public ProductionWorker(String name, String number, String date, int empShift, double empPayRate){
      super(name, number, date);
      shift = empShift;
      payRate = empPayRate;
   }
   //my setters
   public void setShift(int empShift){
      shift = empShift;
   }
   public void setPayRate(double empPayRate){
      payRate = empPayRate;
   }
   //my getters
   public int getShift(){
      return shift;
   }
   public double getPayRate(){
      return payRate;
   }
}