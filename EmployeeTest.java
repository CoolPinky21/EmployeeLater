 /*
  Ashley Palmer
July 2025
Chapter 10
*/
import java.util.*;

public class EmployeeTest{
   static Scanner scanner = new Scanner(System.in);

   public static void main(String[] args){
   //get the variables
      System.out.print("Enter employee name: ");
      String name = scanner.nextLine();
      System.out.print("Enter the employee number(XXX-L): ");
      String number = scanner.nextLine();
      System.out.print("Enter the hire date: ");
      String date = scanner.nextLine();
      System.out.print("Enter the shift number 1(day) or 2(night): ");
      int shift = scanner.nextInt();
      String shiftTime;
      //set time
      if (shift == 1)
         shiftTime = "Day";
      else
         shiftTime = "Night";
      System.out.print("Enter the hourly pay rate: ");
      double payRate = scanner.nextDouble();
      //call the class
      ProductionWorker worker = new ProductionWorker(name, number, date, shift, payRate);
      //print the results
      System.out.println("Employee name: " + worker.getName() + " Employee number: " + worker.getNumber() + " Employee hire date: " + worker.getDate() + " Employee shift: " + shiftTime + " Hourly Pay Rate: " + worker.getPayRate());
   }

}