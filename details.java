public class details {
    String name;
    int mark;
    int rollno;
    void studentdetails(){
        System.out.println("student name :" + name);
        System.out.println("student mark:" + mark);
        System.out.println("enater roll no :" + rollno);
    }
    public static void main(String[] args) {
        details s1 = new details();
        s1.name = "pratheesh";
        s1.mark = 67;
        s1.rollno = 101;
        s1.studentdetails();

    }
}
