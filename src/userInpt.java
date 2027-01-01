import java.util.Scanner;

public class userInpt {


public static void main(String[] args){
    Scanner scanner= new Scanner(System.in);
    System.out.print("Enter your name: ");
    String name= scanner.nextLine();



    System.out.print("Enter your age: ");
    int age= scanner.nextInt();


    System.out.println("Enter your gpa: ");
    double gpa=scanner.nextDouble();

    System.out.println("Are You A Student? (true/ false): ");
    boolean isStudent=scanner.nextBoolean();

    System.out.println("Hello"+" "+ name);
    System.out.println("Your age :"+ age);

    System.out.println("Your current Gpa: "+gpa);
    System.out.println("You are a Student: "+ isStudent);

scanner.close();

}









}
