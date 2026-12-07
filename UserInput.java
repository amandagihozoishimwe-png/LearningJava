/*Using functions for scanning -best practice*/
import java.util.Scanner;
public class UserInput{
  public static Scanner scanner= new Scanner();
  public static String getName(){
    System.out.println("Enter your name: ");
    return scanner.nextLine();
  }
  public int getAge(){
    System.out.println("Enter your age: ");
    return scanner.nextInt();
  }
  public static void main(String[]args){
    String name=getName();
    int age=getAge();
    System.out.println("Hello "+name+" your age is "+age);
  }
}
