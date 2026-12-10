public class logical {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 30;
        System.out.println("Logical AND:" + (a < b && a > c));
        System.out.println("Logical OR:" + (a < b || a > c));
        System.out.println("Logical NOT:" + !(a < b));
    }
}
