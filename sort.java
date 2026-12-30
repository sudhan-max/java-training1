import java.util.ArrayList;
import java.util.Collections;

public class sort {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(67);
        marks.add(87);
        marks.add(76);
        marks.add(56);
        marks.add(99);

        Collections.sort(marks);
        System.out.println("Ascending orders");
        System.out.println(marks);
         

        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);
    }
    
}
