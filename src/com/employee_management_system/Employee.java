package com.employee_management_system;
//Bean Class
public class Employee {
	private static String empId;
	private String name;
	private int age;
	private String emailId;
	private long mobileNumber;
	private String type;
	private String designation;
	private double salary;
	private double yearOfExp;
	Employee(String name, int age, String emailId, long mobileNumber, String type, String designation,
			double salary, double yearOfExp) {
		
		this.name = name;
		this.age = age;
		this.emailId = emailId;
		this.mobileNumber = mobileNumber;
		this.type = type;
		this.designation = designation;
		this.salary = salary;
		this.yearOfExp = yearOfExp;
		this.empId=Employee_Validation.generateId(name);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public double getYearOfExp() {
		return yearOfExp;
	}
	public void setYearOfExp(int yearOfExp) {
		this.yearOfExp = yearOfExp;
	}
	@Override
	public String toString() {
		return "Employee_Validation [empId =" +empId+ ",name=" + name + ", age=" + age + ", emailId=" + emailId + ", mobileNumber="
				+ mobileNumber + ", type=" + type + ", designation=" + designation + ", salary=" + salary + " LPA, yearOfExp="
				+ yearOfExp + "Years ]";
	}
}
