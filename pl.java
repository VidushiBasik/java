import java.util.*;
public class pl{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num;
        int even=0;
        int odd=0;
        int choice;
        do{
            System.out.print("Enter the value : ");
            num = sc.nextInt();

            if(num%2==0){
                even+=num;
                System.out.print("Even sum is "+num);
            }else{
                odd+=num;
                System.out.print("Odd sum is "+num);
            }
        }
        while(num>0);
    }
}