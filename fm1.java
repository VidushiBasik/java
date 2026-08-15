import java.util.*;
public class fm1{
    public static void main(){
        try(Scanner s = new Scanner(System.in)){
        System.out.print("Enter first num : ");
        int a = s.nextInt();
        System.out.print("Enter second num : ");
        int b = s.nextInt();
        System.out.print("Enter third num : ");
        int c = s.nextInt();
        System.out.println("The avg is "+ avg(a ,b ,c ));
        s.close();
        }
    }
    public static int avg(int a , int b, int c) {
        return (a + b + c) / 3;
    }
}