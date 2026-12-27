/*import java.util.*;
public class prac{
    public static void main(String args[]){
        // ques 1 - to find the average of 3 input numbers 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number ");
        int a = sc.nextInt();
        System.out.print("Enter the first number ");
        int b = sc.nextInt();
        System.out.print("Enter the first number ");
        int c = sc.nextInt();
        int avg = (a+b+c)/3;
        System.out.print("Average is "+avg);
    }
}
*/
import java.util.*;
public class prac{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int side = sc.nextInt();
        System.out.println("Enter the side of the square = ");
        int area = side*side;
        System.out.println("Area of Square is "+area);        
    }
}