class constructor {
    String name;
    int age;
    constructor(String n, int a){
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
    }

    public static void main(String[] args) {
        constructor s1 = new constructor("abc",21);
        s1.display();
    }
}