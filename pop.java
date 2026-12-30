import java.util.*;
public class pop{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        do{
            n = sc.nextInt();
            if(n%2==0){
                System.out.print("Even Row : "+n);
            }else{
                System.out.print("Odd Row : "+n);
            }
        }while(true);
    }
}