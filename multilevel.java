class multilevel {
    String Name = "Sudhan_04";
    int emp_id = 101;
    double salary = 95000;
    void displayEmployee() {
        System.out.println(Name);
        System.out.println(emp_id);
        System.out.println(salary);
    }
    public static void main(String[] args) {
        developer d = new developer();
        d.displayEmployee();
        d.display();
        d.displayDeveloper();
    }
}
class manager extends multilevel {
    void display() {
        System.out.println("manager");
    }
}
class developer extends manager {
    void displayDeveloper() {
        System.out.println("developer");
    }
}

