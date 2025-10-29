// Name:		  <Josue Palacios>
// Class:	      CS 3305/Section#
// Term:		  Fall 2025
// Instructor:    Dr. Haddad
// Assignment:    6
// IDE Name:	  <IntelliJ>
import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String inputText = null;   // stores the last input line
        int choice;

        do {

            System.out.println("-----------------MAIN MENU---------------");
            System.out.println("1. Read input string");
            System.out.println("2. Remove duplicates and display outputs");
            System.out.println("3. Exit program");
            System.out.print("\nEnter option number: ");

            choice = scan.nextInt();
            scan.nextLine();
            System.out.println();


            switch (choice) {
                case 1 -> {
                    System.out.print("Please enter your text line: ");
                    inputText = scan.nextLine();
                    System.out.println();
                }

                case 2 -> {
                    if (inputText == null) {
                        System.out.println("No input found. Please select option 1 first.\n");
                        continue;
                    }

                    System.out.println("Original Text: ");
                    System.out.println(inputText + "\n");




                    BST<String> tree = new BST<>();
                    java.util.Scanner line = new java.util.Scanner(inputText);
                    while(line.hasNext()){ //
                         tree.insert(line.next());
                    }
                    line.close();
                    System.out.println("Processed Text: ");
                    tree.inorder();
                    System.out.println("\n");
                }

                case 3 -> {
                    System.out.println("Terminating...");
                    return;
                }


                default -> System.out.println("Invalid Entry, please try again.");
            }
        }
        while(choice != 3);
    }

    // Helper to print inorder with a trailing space at the end, matching sample format.



}
