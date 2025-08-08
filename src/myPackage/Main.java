
package myPackage;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        int currentYear = 2025;
        int year = currentYear + (60 - age);
        
        System.out.println("Hey! " + name + ", you are " + age + " years old!");
        System.out.println("You will turn 60 years old in " + year + ".");
    }
    
}
