import java.util.Scanner;
public class threenumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a :");
        int a = sc.nextInt();
        System.out.print("enter b :");
        int b = sc.nextInt();
        System.out.print("enter c :");
        int c = sc.nextInt();
        if (a>b && a>c){
            System.out.println("a is largest");
        }if (b>c){
            System.out.println("b is largest");
        }else{
            System.out.println("c is largest");
        }
        sc.close();
    }
}
