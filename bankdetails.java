public class bankdetails {
    String name;
    long accno;
    double balance;
    
    void details(){
        System.out.println("acc holder name:" + name);
        System.out.println("account no:" + accno);
        System.out.println("account balance:" + balance);


    }
    public static void main(String[] args) {
        bankdetails s1 = new bankdetails();
        s1.name = "SUDHAN V L";
        s1.accno = 710725243101L;
        s1.balance = 3542666;
        s1.details();
    }

}


