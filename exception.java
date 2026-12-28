public class exception{
    public static void main(String[] args){
        int[] numbers ={10,20,30};
        try{
            int result = 10 / 5;
            System.out.println(numbers[2]);
        }catch (ArithmeticException e){
            System.out.println("cannot divide by zero");                               
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");                               
        }
        System.out.println("program completed");
    }
}
