import java.util.*;
public class fm1{
    public static void avg(){
        System.out.print("Enter first num : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("Enter second num : ");
        int b = sc.nextInt();
        System.out.print("Enter second num : ");
        int c = sc.nextInt();
        int avg = (a+b+c)/3;
    }
    public static void main(String[] args) {
        avg();
    }
}