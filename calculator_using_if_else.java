import java.util.*;
public class calculator_using_if_else {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter operator (+,-,*,/,%): ");
        char op = sc.next().charAt(0);

        if(op == '+'){
            System.out.println("Answer = " + (num1 + num2));
        }else if(op == '-'){
            System.out.println("Answer = " + (num1 - num2));
        }else if(op == '*'){
            System.out.println("Answer = " + (num1 * num2));
        }
        else if(op == '/'){
            if(num2 == 0){
                System.out.println("Cannot divide by zero.");
            }else{
                System.out.println("Answer = " + (num1 / num2));
            }
        }
        else if(op == '%'){
            System.out.println("Answer = " + (num1 % num2));
        }else{
            System.out.println("Invalid Operator");
        }
        sc.close();
    }
}
