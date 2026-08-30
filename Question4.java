import java.util.Scanner;

public class Question4{
    public static void main(string[] args){
        Scanner sc=new Scanner(System.in);

        system.out.println("Enter a whole number: ");
        int wholeNumber = sc.nextInt();

        system.out.println("Enter a decimal number: ");
        double decimalNumber = sc.nextDouble();

        system.out.println("Enter a single word: ");
        String singleWord = sc.next();

        System.out.println("You entered" + wholeNumber + " as a whole number, " + decimalNumber + " as a decimal number, and " + singleWord + " as a single word.");

        sc.close();
    }

}