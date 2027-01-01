import  java.util.Scanner;



public class ifElseStatement {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age= scanner.nextInt();

        if (age<0){
            System.out.println("You Haven't been born yet!");
        } else if (age==0) {
            System.out.println("You are just born baby!");
        } else if (65>age && age>=18) {
            System.out.println("You are adult!");
        } else if (110>age && age>=65) {
            System.out.println("You are senior person!");
        } else if (age > 110) {
            System.out.println("Invalid age! Enter valid age!");
        }
        else {
            System.out.println("Error!");
        }


    }






}
