import java.util.Scanner;

public class ifelsecondition {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        System.out.print("enter your mark :");
        int mark = sc.nextInt();
          if (mark>=40){
            System.out.println("you are pass");
        }else{
            System.out.println("you are fail");
            }
    sc.close();
    }
    
}
