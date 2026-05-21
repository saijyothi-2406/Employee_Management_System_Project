package com.employee_management_system;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Employee_Main {
public static void main(String[] args) throws InterruptedException
{
	Scanner sc= new Scanner(System.in);
	List<Employee>li=new ArrayList<Employee>();
   String st="-----Employee Management System----------";
   Employee_Bussiness eb=new Employee_Bussiness();
   eb.animatedString(st);
   System.out.println("Login to your Account ");
   System.out.println("Enter the Mobile Number");
   long mobileNumber=sc.nextLong();
   int genotp=eb.generateOTP();
   System.out.println("OTP generated "+genotp);
   System.out.println("Enter the OTP");
   
   int enotp=sc.nextInt();
   if(enotp==genotp)
   {
	   while(true)
	   {
	   System.out.println("Login Successfully ");
	   System.out.println("Select an operation ");
	   System.out.println("1.Add an Employee");
	   System.out.println("2.Update an Employee Details");
	   System.out.println("3.Remove Employee");
	   System.out.println("4.Read all the employee Details ");
	   System.out.println("5.Exit ");
	   int choice =sc.nextInt();
	   switch(choice)
	   {
	   case 1:{
		       Employee e=Employee_Bussiness.addEmployee();
		       li.add(e);
		       eb.animatedString("Employee added Successfully");
	   }break;
	   case 2:{
		   eb.updateEmployeeDetails(li);
	   }
	   break;
	   case 3:{
		   
		      eb.remove(li);
	   }
	   break;
	   case 4:{
		   eb.readAllEmployeeDetails(li);
	   }
	   break;
	   case 5:{
		    System.out.println("Logout Successfully");
		    System.exit(0);
	   }
	   break;
	   default :{System.out.println("Invalid choice..\n please select valid choice...");}
	   }
	   }
   }
   else
   {
	   System.out.println("Invalid OTP..\n Please try again ");
   }
}
}
