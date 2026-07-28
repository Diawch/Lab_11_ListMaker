import java.util.ArrayList;
import java.util.Scanner;

public class Lab_11_ListMaker
{
   private static final Scanner in = new Scanner(System.in);
    private static final ArrayList<String> list = new ArrayList<>();

    public static void main (String[] args) {
        boolean done = false;

        while (!done) {
            displayList();
            displayMenu();

            String command = SafeInput.getRegExString(
                    in,
                    "Enter a command", "[AaDdIiPpQq]").toUpperCase();

            switch (command) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    done = quit();
                    break;
                default:
                    // The regular expression validation makes this unreachable.
                    System.out.println("Invalid command, do you want to quit?");
            }
        }

        System.out.println("\nProgram Terminated.");
    }

        private static void displayMenu() {
            System.out.println("\nCommand Options");
            System.out.println("A - Add an item");
            System.out.println("D - Delete an item");
            System.out.println("I - Insert an item");
            System.out.println("P - Print the list");
            System.out.println("Q - Quit");
    }

    private static void displayList() {
        System.out.println("\nCurrent List");
        System.out.println("------------");

        if (list.isEmpty()) {
            System.out.println("[The list is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, list.get(i));
            }
        }
    }

    private static void addItem() {
        String item =
                SafeInput.getNonZeroLenString(in, "Enter the item to add");
        list.add(item);
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        int number = SafeInput.getRangedInt(
                in, "Enter the item number to delete", 1, list.size());

        list.remove(number - 1);
    }

    private static void insertItem() {
        int position = SafeInput.getRangedInt(
                in, "Enter the insertion position", 1, list.size() + 1);

        String item =
                SafeInput.getNonZeroLenString(in, "Enter the item to insert");

        list.add(position - 1, item);
    }

    private static void printList() {
        displayList();
    }

    private static boolean quit() {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}
