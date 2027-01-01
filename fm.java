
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
/*
public class fm{
    public static int Multiply(int a , int b){
        int product = a*b;
        return product;
    }
    public static void main(String args[]){
        int product = Multiply(20,5);
        System.out.print(product);
    }
}
*/
/*
import java.util.*;
public class fm{
    public static int fact(int n){
        System.out.print("Value of n : ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int f = 1;
        for(int i=1;i<=n;i++){
            f*=i;
        }return f;
    }
    public static void main(String args[]){
        System.out.print("Factorial is "+fact(n));
    }
}
*/
/*
public class fm{
    public static int fact(int n){
        int f =1;
        for(int i =1; i<=n; i++){
            f*=i;
        }return f;
    }
    public static int bincof(int n,int r){
        int fact_n = fact(n);
        int fact_r = fact(r);
        int fact_nmr = fact(n-r);
        int bincof = fact_n / (fact_r * fact_nmr);
        return bincof;
    }
    public static void main(String args[]){
        System.out.println(bincof(78,21));
    }
}
*/
/*
public class fm{
    // funtion to calculate integer sum
    public static int sum(int a,int b){
        return(a+b);
    }
    public static float sum(float a, float b){
        return(a+b);
    }
    // function to calculate float sum
    public static void main(String args[]){
        System.out.println(sum(2,4));
        System.out.println(sum(1.2f,4.8f));
    }
}
*/
/*
import java.util.*;
public class fm{
    public static void Prime(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        if(n<2){
            System.out.print("Cannot be determined !");
        }
        else if(n==2){
            System.out.print("Prime");
        }else{
            for(int i = 2;i<=n-1;i++){
        if(n%i == 0){
                    System.out.print("Not Prime");
                    return;
                }
            }
            System.out.print("Prime");
        }
    }
    public static void main(String args[]){
        Prime();
    }
}
*/
import java.util.*;
public class fm{
    public static void Prime(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        if(n<2){
            System.out.print("Cannot be determined !");
        }
        else if(n==2){
            System.out.print("Prime");
        }else{
            for(int i = 2;i<= Math.sqrt(n);i++){
        if(n%i == 0){
                    System.out.print("Not Prime");
                    return;
                }
            }
            System.out.print("Prime");
        }
    }
    public static void main(String args[]){
        Prime();
    }
}
