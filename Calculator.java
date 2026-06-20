import java.util.Scanner;

public class Calculator{
    int a=5;
    int b=10;
    void addition(int a, int b){
        int sum = a+b;
        System.out.println("Addition is : " +sum);
      }
    void subtraction(int a, int b){
        int diff = a-b;
        System.out.println("subtraction is : " +diff);
      }
    void multiplication(int a, int b){
        int mul = a*b;
        System.out.println("multiplication is : " +mul);
      }
    void division(int a, int b){
        int div = b/a;
        System.out.println("division is : " +div);
      }
    public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator(); 
        System.out.println("Choose operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

      int choice = sc.nextInt();
        
      switch(choice){
        case 1: calc.addition(5,10);
        break;
        case 2: calc.subtraction(5,10);
        break;
        case 3: calc.multiplication(5,10);
        break;
        case 4: calc.division(5,10);
        break;
      }
    }
}