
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
/*
import java.util.*;
public class fm{
    public static int CalSum(int a , int b){
        int sum = a+b ;
        return sum;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt(); 
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        int sum = CalSum(a,b);
        System.out.print("Sum is : " + sum);
    }
}
*/
/*
public class fm{
    public static void main(String args[]){
        int a = 5;
        int b = 10;
        
        int temp = a ;
        a = b;
        b = temp;
        System.out.print(a +" and "+ b);
    }
}
*/

import java.util.*;
public class fm{
    public static void Multiply(int a , int b){
        System.out.print(a*b);
        return;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        Multiply(a,b);
    }
}