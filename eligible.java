import java.util.Scanner;
public class eligible {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter age :");
        int age = sc.nextInt();
        System.out.println("enter citizenship :");
        String citizenship = sc.next();

        

        if (age>=18){
            System.out.println("you are eligible to vote");
        } if (citizenship.equals("india")){
            System.out.println("you are eligible to vote");
        }
        else{
            System.out.println("you are not eligible to vote in this country");
        }
        sc.close();
    }
}
