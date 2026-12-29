import java.util.*;
public class lp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the start value : ");
        int a= sc.nextInt();
        int num = 100;
        while(num>=a){
            System.out.println(a);
            a++;
        }
    }
}