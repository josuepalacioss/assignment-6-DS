// Name:		  <Josue Palacios>
// Class:	      CS 3305/Section#
// Term:		  Fall 2025
// Instructor:    Dr. Haddad
// Assignment:    6
// IDE Name:	  <IntelliJ>

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.*;

public class myTestBST {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);

        int choice;
        boolean op0 = false;
        enum DataType {empty, integer, string}
        DataType selected = DataType.empty;

        BST<Integer> intTree = new BST<>();
        BST<String>  stringTree = new BST<>();

        do{
            System.out.println("---------------MAIN MENU---------------");//Displays menu
            System.out.println("0 – Enter Tree Data Type (integer or string)");
            System.out.println("1 - Insert Data Element");
            System.out.println("2 - Delete Data Element");
            System.out.println("3 - Search for Data Element");
            System.out.println("4 - Print Tree Size");
            System.out.println("5 - Path from Root to Data Element");
            System.out.println("6 - Check if Empty Tree");
            System.out.println("7 - Print Preorder Traversal");
            System.out.println("8 - Print Inorder Traversal");
            System.out.println("9 - Print Postorder Traversal");
            System.out.println("10 - Exit Program\n");
            System.out.print("Enter option number: ");



            choice = scan.nextInt();
            scan.nextLine();
            System.out.println();

            if (!op0 && choice != 0 && choice < 10){
                System.out.println("Please select the tree data type first (option 0).\n");
                continue;
            }



            switch(choice){
                case 0 -> {

                    System.out.print("Enter tree data type (Enter: \"integer\" or \"string\"): ");
                    String dataType = scan.nextLine();
                    if (dataType.equalsIgnoreCase("integer")) selected = DataType.integer;
                    else if (dataType.equalsIgnoreCase("string")) selected = DataType.string;
                    else System.out.println("Invalid entry, please enter \"integer\" or \"string\"");
                    op0 = true;
                }
                case 1 -> {
                    if (selected == DataType.integer){

                        try {
                            System.out.print("Enter integer: ");
                            int insertInt = scan.nextInt();

                            System.out.println();


                            System.out.println("Testing method Insert Data Element (Option 1)");
                            System.out.print("BST before inserting " + insertInt + " (Inorder):   ");
                            intTree.inorder();
                            intTree.insert(insertInt);
                            System.out.print("\nBST after inserting " + insertInt + " (Inorder):    ");
                            intTree.inorder();

                            System.out.println();
                        }
                        catch (InputMismatchException insertInt){
                            System.out.println("Invalid input! Please enter an integer.\n");
                            scan.nextLine();
                            continue;
                        }
                    }
                    else {
                            System.out.print("Enter string: ");
                            String insertString = scan.nextLine();
                            System.out.println();


                            System.out.println("Testing method Insert Data Element (Option 1)");
                            System.out.print("BST before inserting " + insertString + " (Inorder):   ");
                            stringTree.inorder();
                            stringTree.insert(insertString);
                            System.out.print("\nBST after inserting " + insertString + " (Inorder):    ");
                            stringTree.inorder();

                            System.out.println();

                    }

                }
                case 2 -> {

                    if (selected == DataType.integer){
                        try {
                            System.out.print("Enter integer to delete: ");
                            int deleteInt = scan.nextInt();
                            System.out.println();


                            System.out.println("Testing method delete Data Element (Option 2)");
                            System.out.print("BST before deleting " + deleteInt + " (Inorder):   ");
                            intTree.inorder();
                            intTree.delete(deleteInt);
                            System.out.print("\nBST after deleting " + deleteInt + " (Inorder):    ");
                            intTree.inorder();

                            System.out.println();
                        } catch(InputMismatchException deleteInt){
                            System.out.println("Invalid input! Please enter an integer.\n");
                            scan.nextLine();
                            continue;
                        }
                    }
                    if (selected == DataType.string){
                        System.out.print("Enter string to delete: ");
                        String deleteString = scan.nextLine();
                        System.out.println();


                        System.out.println("Testing method delete Data Element (Option 2)");
                        System.out.print("BST before deleting " + deleteString +  " (Inorder):   ");
                        stringTree.inorder();
                        stringTree.delete(deleteString);
                        System.out.print("\nBST after deleting " + deleteString +  " (Inorder):    ");
                        stringTree.inorder();

                        System.out.println();
                    }
                }

                case 3 -> {
                    if (selected == DataType.integer){
                        try {
                            System.out.print("Enter integer to search: ");
                            int searchInt = scan.nextInt();
                            System.out.println();


                            System.out.println("Testing method Search for Data Element (Option 3)");
                            System.out.print("Is " + searchInt + " in the tree? " + intTree.search(searchInt));


                            System.out.println();
                        } catch(InputMismatchException searchInt){
                            System.out.println("Invalid input! Please enter an integer.\n");
                            scan.nextLine();
                            continue;
                        }
                    }
                    if (selected == DataType.string){
                        System.out.print("Enter string to search: ");
                        String searchString = scan.nextLine();
                        System.out.println();


                        System.out.println("Testing method Search for Data Element (Option 3)");
                        System.out.print("Is " + searchString + " in the tree? " + stringTree.search(searchString));
                        stringTree.search(searchString);

                        System.out.println();
                    }
                }


                    
                case 4 -> {
                    System.out.println("Testing method Tree size (Option 4)");
                    if(selected == DataType.integer) System.out.print("Tree size: " + intTree.size + "\n");

                    else System.out.println("Tree size: " + stringTree.size);
                }

                case 5 -> {
                    System.out.println("Testing method Path from Root to Data Element (Option 5)");
                    if(selected == DataType.integer) {
                        try {
                            System.out.print("Please enter desired Data Element: ");
                            int pathInt = scan.nextInt();
                            if (!intTree.search(pathInt)) {
                                System.out.println("Element is not within the tree\n");
                                continue;
                            }
                            System.out.print("Path from root to " + pathInt + ": ");
                            ArrayList<BST.TreeNode<Integer>> pathIntArray = intTree.path(pathInt);

                            for(BST.TreeNode<Integer> node: pathIntArray){
                                System.out.print(node.element + " ");
                            }
                            System.out.println();
                        }
                        catch(InputMismatchException pathInteger){
                            System.out.println("Invalid input! Please enter an integer.\n");
                            scan.nextLine();
                            continue;
                        }
                    }

                    else {
                        System.out.print("Please enter desired Data Element: ");
                        String pathString = scan.nextLine();
                        if(!stringTree.search(pathString)){
                            System.out.println("Element is not within the tree\n");
                            continue;
                        }
                        System.out.print("Path from root to " + pathString + ": ");
                        ArrayList<BST.TreeNode<String>> pathStringArray = stringTree.path(pathString);

                        for(BST.TreeNode<String> node: pathStringArray){
                            System.out.print(node.element + " ");
                        }
                        System.out.println();
                    }
                }

                case 6 -> {
                    System.out.println("Testing method Check if Empty Tree (Option 6)");
                    if(selected == DataType.integer) System.out.print("Is Empty Tree?: " + intTree.isEmpty() + "\n");

                    else System.out.println("Is empty tree?: " + stringTree.isEmpty());
                }

                case 7 -> {
                    System.out.println("Testing method Preorder Traversal (Option 7)");
                    if(selected == DataType.integer) {
                        System.out.print("Preorder: ");
                        intTree.preorder();
                        System.out.println();
                    }
                    else {
                        System.out.print("Preorder: ");
                        stringTree.preorder();
                        System.out.println();
                    }
                }

                case 8 -> {
                    System.out.println("Testing method Inorder Traversal (Option 8)");
                    if(selected == DataType.integer) {
                        System.out.print("Inorder: ");
                        intTree.inorder();
                        System.out.println();
                    }
                    else {
                        System.out.print("Inorder: ");
                        stringTree.inorder();
                        System.out.println();
                    }
                }

                case 9 -> {
                    System.out.println("Testing method Postorder Traversal (Option 9)");
                    if(selected == DataType.integer) {
                        System.out.print("Postorder: ");
                        intTree.postorder();
                        System.out.println();
                    }
                    else {
                        System.out.print("Postorder: ");
                        stringTree.postorder();
                        System.out.println();
                    }
                }

                case 10 -> System.out.println("Terminating...");
                default -> System.out.println("Invalid Entry, please try again.");
            }


            System.out.println();
        }
        while(choice != 10);

    }
}

