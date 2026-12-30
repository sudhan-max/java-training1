import java.util.*;
public class itr{
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("sri");
        students.add("sudhan");
        students.add("vasanth");
        students.add("pratheesh");
        ListIterator<String> itr = students.listIterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("sri")){
                itr.remove();
            }
        }
        System.out.println("updated Students List");
        System.out.println(students);

    }
}
