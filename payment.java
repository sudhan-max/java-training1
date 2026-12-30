public class payment {
   void pay(String mode, double amount){
    System.out.println("Paying:" + amount + " via " + mode);
   } 
}
class upiPayment extends payment{
    @Override
    void pay(String mode , double amount){
        System.out.println("Zero-fee UPI" + amount + mode);

    }
}
@SuppressWarnings("unused")
class Main{
    public static void main(String[] args){
        payment p = new upiPayment();
        p.pay("Gpay",1200.50);
    }
}