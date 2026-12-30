/*
public class pa{
    public static void main(String args[]){
        for(int i = 1; i<=4 ; i++){
            for(int j = 1; j<=i ; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
*/

public class pa{
    public static void main(String args[]){
        int n = 1;
        for(int i = 1;i<=n;i++){
            for (int j=1;j<=n;j++){
                System.out.print(i);
                n++;
            }
            System.out.println();
        }
    }
}