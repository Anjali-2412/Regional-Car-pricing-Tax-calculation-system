package MiddleConcept;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employee {
	int age;
	   String name;
	   int salary;
	   String department;
	 
	   public Employee(int age, String name, int salary, String department) {
	       this.age = age;
	       this.name = name;
	       this.salary = salary;
	       this.department = department;
	   }
	 
	   public int getAge() {
	       return age;
	   }
	 
	   public String getName() {
	       return name;
	   }
	 
	   public int getSalary() {
	       return salary;
	   }
	 
	   public String getDepartment() {
	       return department;
	   }
	 
	   public void setAge(int age) {
	       this.age = age;
	   }
	 
	   public void setSalary(int salary) {
	       this.salary = salary;
	   }
	 
	   public void setName(String name) {
	       this.name = name;
	   }
	 
	   public void setDepartment(String department) {
	       this.department = department;
	   }
	 
	   public static void main(String[] args) {
	 
	       Employee employee1 = new Employee(30, "ABC", 30000, "HR");
	       Employee employee2 = new Employee(35, "DEF", 60000, "HR");
	       Employee employee3 = new Employee(30, "XYZ", 90000, "IT");
	       Employee employee4 = new Employee(39, "PQR", 40000, "HR");
	       Employee employee5 = new Employee(31, "FGH", 50000, "HR");
	       Employee employee6 = new Employee(26, "JKL", 50000, "IT");
	       Employee employee7 = new Employee(28, "OPQ", 70000, "IT");
	 
	       List<Employee> employees = new ArrayList<>();
	       employees.add(employee1);
	       employees.add(employee2);
	       employees.add(employee3);
	       employees.add(employee4);
	       employees.add(employee5);
	       employees.add(employee6);
	       employees.add(employee7);
	 
	       System.out.println("-------------");
	      
	      
	       Employee maxSalariedEmp = employees.get(0);
	      
	       for(Employee ee : employees) {
	    	   if(ee.salary>maxSalariedEmp.salary) {
	    		   maxSalariedEmp=ee;
	    	   }
	       }
	       System.out.println("name :"+maxSalariedEmp.name);
	       
	       
	       
	      Employee maxEmp = employees.get(0);
	      for(Employee e : employees) {
	    	  if(e.salary>maxEmp.salary) {
	    		  maxEmp=e;
	    	  }
	      }
	      System.out.println("name : "+maxEmp.name);
	 
}}
