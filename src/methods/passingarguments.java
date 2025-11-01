package methods;

public class passingarguments {
     public static void greet(String name){
        System.out.println("good morning " +name);
    }
    public static void student (String name ,int marks, char grade){
        System.out.println(name + "your marks is  " + marks + " and grade is " + grade);
    }
    public static void main(String[] args) {
        sum(2,5);
        greet("shivam's sangita");
        greet("sugar mommy ");
    }
    public static void sum(int a,int b){
        System.out.println(a+b);
        student("Shivam ", 99, 'A');
    }
}
