class Student2{
    int a;
    int b;

    Student2(){
        System.out.println("This is a default construtor");

    }
    Student2(int x, int y){
        a = x;
        b = y;
    }
    void greet(){
        System.out.println("Th reuslt is "+  (a+b));
    }
}
public class constructor_overloading {
    public static void main(String[] args){
        System.out.println("The is the first line of code");
        Student2 s1 = new Student2();
        s1.greet();
    }
}
