
/*
public class fm{
    public static int HelloWorld(){
        System.out.print("Hello World !");
        System.out.print("Hello World !");
        System.out.print("Hello World !");
        return 1;
    }
    public static void main(String args[]){
        HelloWorld();
        }
} */
import java.util.*;
public class fm{
    public static void CalSum(int a , int b){
        int sum = a+b ;
        System.out.print("Sum is : " +sum);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int num1 = sc.nextInt(); 
        System.out.print("Enter the value of b : ");
        int num2 = sc.nextInt();
        CalSum(num1, num2);
    }
}