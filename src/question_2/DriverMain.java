package question_2;

import java.util.Scanner;

public class DriverMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//Employee input
		
		System.out.println("Enter Employee ID : ");
		int empId=sc.nextInt();
		sc.nextLine();// consume newline
		System.out.println("Enter Employee Name : ");
		String name=sc.nextLine();
		System.out.println("Enter Monthly salary : ");
		double salary=sc.nextDouble();
		
		
		Employee emp= new Employee(empId,name,salary);
		
		//Product input
		
		System.out.println("Enter Product ID : ");
		int pid=sc.nextInt();
		System.out.println("Enter Product price : ");
		double price=sc.nextDouble();
		System.out.println("Enter Product quantity : ");
		int quantity=sc.nextInt();
		
		Product prod = new Product(pid, price, quantity);
		
		//Calculate taxes
		System.out.println("\n---Tax Calculations---");
		emp.calcTax();
		prod.calcTax();
		
		sc.close();
		
	}

}
