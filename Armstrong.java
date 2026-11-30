import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number :");
        int n=sc.nextInt();
        int sum=0;
        int temp=n;
        while(n>0){
            int digit=n%10;
            sum+=digit*digit*digit;
            n=n/10;
        }
        if(temp==sum){
            System.out.println("armstrong");
        }
        else{
            System.out.println("not Armstrong");
        }

    }    
}
