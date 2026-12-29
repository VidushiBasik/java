/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the start value : ");
        int a= sc.nextInt();
        while(100>=a){
            System.out.println(a);
            a++;
        }System.out.println("Printed number till 100.");
    }
}
*/
/*
public class lp{
    public static void main(String args[]){
        int a = 1;
        while(a <= 100){
            System.out.print( a+" " );
            a++ ;
        }
    }
}
*/
/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range number ending : ");
        int n = sc.nextInt();
        int m = 1;
        while(m<=n){
            System.out.print(m+" ");
            m++;
        }
    }
}
*/

import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number till which we have to perform addition.");
        int n = sc.nextInt();
        int m = 1;
        int sum = 0;
        while(m<=n){
            System.out.print(sum);
            sum=sum+m;
            m++;
        }
    }
}