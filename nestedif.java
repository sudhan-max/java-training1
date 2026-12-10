import java.util.Scanner;
public class nestedif{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your mark :");
        int mark = sc.nextInt();    
        if (mark>=40){
            System.out.println("you are pass");
            if (mark>=75){
                System.out.println("you are pass with distinction");
            }else{
                System.out.println("you are pass with first class");
            }
        }else{
            System.out.println("you are fail");
        }
        sc.close(); 
    }

}