import java.util.Scanner;

public class Assesment1 {
	public static void Add(int a,int b) {
		int add = a+b;
		System.out.println("The addition of two numbers : " +add);
	}
	public static void Sub(int a, int b) {
		int sub = a-b;
		System.out.println("The subtraction of two numbers : " +sub);
	}
	public static void Multiplication(int a, int b) {
		int multiply = a*b;
		System.out.println("The multiplication of two numbers : " +multiply);
	}
	public static void Division(int a, int b) {
		if(b!=0) {
			double division = (double)a/b;
			System.out.println("The division of two numbers : " +division);
		}
		else {
			System.out.println("Error! Can't divide by zero ");
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int choice=0;
		while(choice!=5) {
		
			System.out.println("=== Calculator Menu === ");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit!");
			System.out.println("Enter your choice :");
			choice=sc.nextInt();
			if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please choose between 1-5.");
                continue;
			}
			if(choice==5) {
				System.out.println("Exiting.......!");
				break;
			}
			System.out.println("Enter the value of a :");
			int a = sc.nextInt();
			System.out.println("Enter the value of b :");
			int b = sc.nextInt();
			switch(choice) {
			case 1-> Add(a,b);
			case 2->Sub(a,b);
			case 3 ->Multiplication(a,b);
			case 4 -> Division(a,b);
			
			}
		}
		sc.close();
	}
}
