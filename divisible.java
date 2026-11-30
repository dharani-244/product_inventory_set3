import java.util.Scanner;
class divisible{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%5==0 && n%11==0){
            System.out.println("divisible by 5 and 7");
            return;
        }
        System.out.println("not divisible");



    }
}