import java.util.Scanner;

public class Question3{
    public static void main(string[] args){
        Scanner sc=new Scanner(System.in);

// prompt user for name and age 

        system.out.println("Enter your name: ");
        String name = sc.nextLine();
        system.out.println("Enter your age: ");
        int age = sc.nextInt();

// combine both values into one personal sentence.
        system.out.println("Hello " + name +"! In five years you will be " + (age + 5) + " years old.");

        sc.close();
    }
}