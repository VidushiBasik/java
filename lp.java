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
/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the last nn : ");
        int n = sc.nextInt();
        int i = 1;
        int sum = 0;
        while(i<=n){
            sum=sum+i;
            i++;
        }System.out.print(sum);
    }
}
*/
/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of last digit : ");
        int a = sc.nextInt();
        int b;
        for(b=0;a>=b;b++){
            System.out.print(b+" ");
        }
    }
}
*/

import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        int j;
        for(i=1;i<=n;i++){
            System.out.print("*");
            for(j=1;j<=n;j++){
            System.out.println("*");
            }
        }
    }
}