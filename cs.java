/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you age : ");
        int a = sc.nextInt();
        if(a>=18){
            System.out.print("You are an adult.");
        }
        else{
            System.out.print("You are not an adult.");
    }
}
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of A : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of B : ");
        int b = sc.nextInt();
        if(a<b){
            System.out.print("B is greater than A.");
        }else{
            System.out.print("A is greater than B.");
    }
}    
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number : ");
        int a = sc.nextInt();
        if(a%2==0){
        System.out.print(a+" is even number.");
    }else{
        System.out.print(a+" is odd number.");
    }
}
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int a = sc.nextInt();
        if(a>=18){
            System.out.print("You are an adult.");
        }else if(12<a && a<18){
            System.out.print("You are a teenagare.");
        }else{
            System.out.print("You are a child.");
        }
    }
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income : ");
        int income = sc.nextInt();
        if(income<500000){
            System.out.print("You have to give 0% tax.");
        }else if(income>=500000 && income<=1000000){
            System.out.print("You have to give 20% tax.");
        }else{
            System.out.print("You have to give 30% tax.");
        }
    }
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of A : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of B : ");
        int b = sc.nextInt();
        System.out.print("Enter the value of C : ");
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.print("A is the greatest number.");
        }else if(b>a && b>c){
            System.out.print("B is the greatest number.");
        }else{
        System.out.print("C is the greatest number.");
}
}
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        String type =((num%2)==0)?"Number is even":"Number is odd";
        System.out.print(type);
    }
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        String result = (num>=33)? "Pass":"Fail";
        System.out.print(result);
    }
}
*/
/*
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number between 1 to 4 : ");
        int num = sc.nextInt();
        switch(num){
            case 1: System.out.println("Red");
            break;
            case 2: System.out.println("Yellow");
            break;
            case 3: System.out.println("Blue");
            break;
            case 4: System.out.println("Green");
            break;
            default: System.out.println(" Try again !");
        }
    }
}
*/
import java.util.*;
public class cs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        char operator = sc.next().charAt(0);
        System.out.println("Enter the operation you want to perform : ");
        switch(operator){
            case'+' : System.out.println(a+b);
            break;
            case'-' : System.out.println(a-b);
            break;
            case'*' : System.out.println(a*b);
            break;
            case'/' : System.out.println(a/b);
            break;
            default: System.out.print("Error !");
        }
    }
}