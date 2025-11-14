import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class PersonalizedGreeting {
    public static void main(String[] args) {
        // Using Scanner for reading input from the console
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        // Using a newer IO class (Files from java.nio) to write the greeting to a file
        // This demonstrates using both Scanner and a newer IO class
        String greeting = "Hello, " + name + "! You are " + age + " years old.";
        try {
            Files.write(Paths.get("greeting.txt"), greeting.getBytes());
            System.out.println("Greeting written to greeting.txt: " + greeting);
        } catch (IOException e) {
            System.out.importjava.util.Scanner;

public class PersonalGreeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.println("Hello, " + name + "! You are " + age + " years old. Welcome!");
        
        scanner.close();
    }
}t.println("Error writing to file: " + e.getMessage());
        }
        
        scanner.close();
    }
}
