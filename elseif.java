import java.util.Scanner;
public class elseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter units :");
        int units = sc.nextInt();
        double bill ;
        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = units * 2.5;
        } else if (units <= 300) {
            bill = units * 3.00;
        } else {
            bill = units * 5.5;
        }
        System.out.println("electricity bill : " + bill);   
        sc.close();
    }
    
}
