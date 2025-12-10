import java.util.Scanner;

class Student{
    int a;
    void greet(){

        System.out.println("Welcome to java" +  a);
    }
}
public class Learning_class {
    public static void main(String[]args){
        Student s1 = new Student();
        s1.greet();
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sc.close();
    }
}
