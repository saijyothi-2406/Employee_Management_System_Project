package com.employee_management_system;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

//Bussiness/Logical Layer
public class Employee_Bussiness {
	static Scanner sc=new Scanner(System.in);
 public static void animatedString(String st) throws InterruptedException
 {
	 for(int i=0;i<=st.length()-1;i++)
	 {
		 System.out.print(st.charAt(i));
		 Thread.sleep(90);
	 }
	 System.out.println();
 }
 public static int generateOTP()
 {
	 Random r= new Random();
	 int otp=r.nextInt(99999);
	 return otp;
 }
 public static Employee addEmployee()
 {
	 System.out.println("Enter the Employee Name");
	 String empName=sc.next();
	 System.out.println("Enter the Employee Age ");
	 int age=sc.nextInt();
	 System.out.println("Enter the Employee Mobile Number");
	 long mobileNumber=sc.nextLong();
	 System.out.println("Enter the Employee  EmailId");
	 String emailId=sc.next();
	 System.out.println("Enter the Employee Job type");
	 String type=sc.next();
	 System.out.println("Enter the Employee Designation");
	 String designation=sc.next();
	 System.out.println("Enter the Employee Salary");
	 double salary=sc.nextDouble();
	 System.out.println("Enter the Employee Years of Experience");
	 double yearOfExp=sc.nextDouble();
	 
	 return new Employee(empName,age,emailId,mobileNumber,type,designation,salary,yearOfExp);
 }
 public static void readAllEmployeeDetails(List<Employee> li)
 {    System.err.println("===================Employee Details============");
	 for(Employee e:li)
	 {
		 System.out.println(e);
	 }
 }
 public static void remove(List<Employee>li)
 {
	 int index=sc.nextInt();
	 li.remove(index);
 }
 public static void updateEmployeeDetails(List<Employee>li)
 {
	 
          
        
 }
}
