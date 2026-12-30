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
/*
public class lp{
    public static void main(String args[]){
        for(int i =1;i<=4;i++){
            System.out.println("* * * *");
        }
    }
}
*/
/*
public class lp{
    public static void main(String args[]){
        int i = 1;
        while(i<=3){
            System.out.println("* * *");
            i++;
        }
    }
}
*/
/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        while(n>0){
            int last = n%10;
            rev = (rev*10)+last;
            n = n/10;
        }
        System.out.print(rev);
    }
}
*/
/*
public class lp{
    public static void main(String args[]){
        int l=1;
        do{
            System.out.println(l);
            l++;
        }while(l<=5);
    }
}
*/
/*
import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter the number : ");
            int num = sc.nextInt();
            if(num%10==0){
                break;
            }
        }while(true);
    }
}
*/
/*
public class lp{
    public static void main(String args[]){
        for(int i = 1; i<=10; i++){
            if(i==7){
                continue;
            }
            System.out.print(i+" ");
        }
    }
}
*/
/*
import java.util.*;
public class lp{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter the number : ");
            int num = sc.nextInt();
            if(num%10==0){
                continue;
            }
            System.out.println(num);
        } 
        while(true); 
    }
}
*/

import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value : ");
        int n = sc.nextInt();

        if(n==2){
            System.out.print(n+" is prime number.");
        }else{

            
            boolean isPrime = true;
            for(int i =2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    isPrime = false;
                }
            }
            if (isPrime ==true){
                System.out.print(n+" is a Prime number.");
            }else{
                System.out.print(n+" is not a Prime number.");
            }
        }
    }
}