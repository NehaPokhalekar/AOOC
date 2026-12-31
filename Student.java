import java.util.Scanner;
public class Student{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int roll_no;
        String name;
        float marks;

        System.out.println("Enter your Roll No:");
        roll_no=sc.nextInt();

        System.out.println("Enter your Name:");
        name=sc.next();

        System.out.println("Enter your Marks:");
        marks=sc.nextFloat();

        System.out.println("**Student Details**");
        System.out.println("Roll No:"+roll_no);
        System.out.println("Name:"+name);
        System.out.println("Marks:"+marks);
         
    }
}