import java.util.*;
public class conditional_using_switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number");
       // int age = sc.nextInt();
       // if (age <=18){
       //     System.out.println("you cant drive");
       // }else{
       //     System.out.println("Yes you can drive");
       // }     
        int number = sc.nextInt();
        if(number %2==0){
            System.out.println("the number is even");    
        }else{
            System.out.println("the number is odd");
        }
    }
}
