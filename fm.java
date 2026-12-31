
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
    public static void CalSum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt(); 
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        int sum = a+b ;
        System.out.print("Sum is : " +sum);
    }
    public static void main(String args[]){
        CalSum();
    }
}