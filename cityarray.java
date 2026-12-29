import java.util.ArrayList;

public class cityarray {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("SOAP");
        names.add("SNACKS");
        names.add("DRESS");
        names.add("GROCERY");
        names.add("OIL");
        names.add("TV");
        names.add("AIRCONDITION");

        System.out.println("The Initial items are:"  +names);
        System.out.println("  " + names.contains("OIL"));
        names.remove(4);
        names.set(2,"MOBILE");
        System.out.println("The Final items are :" +names);

        
    }
    
    
}
