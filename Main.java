import java.util.Scanner; // this is the import statement in java which is used to import the Scanner class from the java.util package
public class Main{
    // this is the normal main class in java
    /*public static void main(String[] args){
        System.out.print("hello ji");*/

    // this is the main method in java
    public static void main(String[] args){
        System.out.print("arg[0] = " + args[0]);
//by doing this i get the concept of command line arguments in java and javac and java command in terminal 
//now i have learned everything is package and basic methods such as print and println are in the java.lang package and this package is imported by default in every java program (29 dec 2026 )
//system is a class in java.lang package and out is a static member of system class and print is a method of out object which is an instance of printstream class
         Scanner input = new Scanner(System.in); //Scanner function has constructor which takes input stream as argument and System.in is an input stream which is used to take input from the console
         System.out.println(input.nextInt()); //this is the method of scanner class which is used to take input from the console and nextInt() method is used to take integer input from the console
         

    }
}