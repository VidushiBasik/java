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
/*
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
*/

import java.util.*;
public class pr{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of the week (1-7) : ");
        int day = sc.nextInt();
        switch(day){
            case 1: System.out.print("Monday");
            break;
            case 2: System.out.print("Tuesday");
            break;
            case 3: System.out.print("Wednesday");
            break;
            case 4: System.out.print("Thursday");
            break;
            case 5: System.out.print("Friday");
            break;
            case 6: System.out.print("Saturday");
            break;
            case 7: System.out.print("Sunday");
            break;
            default: System.out.print("Enter value 1 - 7 only !");
        }
    }
}