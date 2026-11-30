import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a,b values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("1.add");
        System.out.println("2.subraction");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        System.out.println("5.exit");
        System.out.println("enter choice :");
        int c=sc.nextInt();
        switch(c){
            case 1:
                System.out.println("addition :"+(a+b));
                break;
            case 2:
                System.out.println("subtraction :"+(a-b));
                break;
            case 3:
                System.out.println("multiplication :"+(a*b));
                break;
            case 4:
                System.out.println("division :"+(a/b));
                break;
            case 5:
                System.err.println("existing....");
                System.exit(0);
                break;
        }
    }
    
}
