/*
import java.util.*;
public class pr{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = sc.nextInt();
        if(num>=0){
            System.out.print("Number is positive.");
        }else{
            System.out.print("Number is negative.");}
    }
}
*/

import java.util.*;
public class pr{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you temperature in F : ");
        double temp = sc.nextDouble();
        if(temp>98.0){
            System.out.print("You have fever.");
        }else{
        System.out.print("You don't have fever.");}
    }
}