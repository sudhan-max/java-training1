class inheritance {
    String Name = "sudhan";
    int emp_id = 101;
    double salary = 95000;

    void displayEmployee() {
        System.out.println(Name);
        System.out.println(emp_id);
        System.out.println(salary);
    }

    public static void main(String[] args) {

        manager managerEmployee = new manager();
        developer developerEmployee = new developer();

        managerEmployee.displayEmployee();
        developerEmployee.displayEmployee();
    }
}

class manager extends inheritance {
}

class developer extends inheritance {
}