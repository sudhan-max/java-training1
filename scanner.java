import java.util.Scanner;
public class scanner{
    public  static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter a day:");
        String day =sc.nextLine();
        System.out.print("enter temperature :");
        double temp = sc.nextDouble();
        System.out.print("enter average temperature:");
        double average = sc.nextDouble();
        System.out.println(day);
        System.out.println(temp);
        System.out.println(average);
        sc.close();
    }
}
    

