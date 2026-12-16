public class strigbuilderr {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("java");
        sb.append(" programiing");
        System.out.println(sb);
        sb.insert(11,"A");
        System.out.println(sb);
        sb.replace(0,5,"python ");
        System.out.println(sb);
        sb.delete(0,6);
        System.out.println(sb);
        sb.deleteCharAt(0);
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        sb.setCharAt(1, 'a');    
        System.out.println(sb);


    }
}
