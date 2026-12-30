/*
import java.util.*;
public class pl{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num;
        int even=0;
        int odd=0;
        int choice;
        do{
            System.out.print("Enter the value : ");
            num = sc.nextInt();
            
            if(num%2==0){
                even+=num;
            }else{
                odd+=num;
            }
        }
        while(num>0);
        System.out.println("Even sum is "+even);
        System.out.println("Odd sum is "+odd);
    }
}
*/
/*
import java.util.*;
public class pl{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int fact = 1;
        int num = sc.nextInt();
        for(int i = 1; i<=num ;i++){
            fact*=i;
        }
        System.out.print("Factorial of " +num+" is "+fact);
    }
}
*/

import java.util.*;
public class pl{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i = 1;i<=10;i++){
            int mul=1;
            mul=num*i;
            System.out.println(num+" * "+i+" = "+mul);
        }
    }
}