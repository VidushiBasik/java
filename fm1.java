import java.util.*;
public class fm1{
    public static void main(){
        System.out.print("Enter first num : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("Enter second num : ");
        int b = sc.nextInt();
        System.out.print("Enter third num : ");
        int c = sc.nextInt();
        System.out.println("The avg is " + avg);
        sc.close();
    }
    public static void avg(int a , int b, int c) {
        return (a+b+c)/3;
    }
}