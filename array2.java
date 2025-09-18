import java.util.Scanner;

public class array2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];
        int n;

        System.out.print("Enter initial size of array: ");
        n = sc.nextInt();

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        while (true) {
            System.out.println("\n============================");
            System.out.println("     ARRAY OPERATIONS MENU  ");
            System.out.println("============================");
            System.out.println("1. Traversal");
            System.out.println("2. Insert Element");
            System.out.println("3. Delete Element");
            System.out.println("4. Search Element");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < n; i++) {
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("1. Insert at Beginning");
                    System.out.println("2. Insert at Given Position");
                    System.out.println("3. Insert at End");
                    System.out.print("Enter your choice: ");
                    int insChoice = sc.nextInt();
                    System.out.print("Enter element to insert: ");
                    int elem = sc.nextInt();
                    if (insChoice == 1) {
                        for (int i = n; i > 0; i--) {
                            arr[i] = arr[i - 1];
                        }
                        arr[0] = elem;
                        n++;
                    } else if (insChoice == 2) {
                        System.out.print("Enter position (1 to " + (n + 1) + "): ");
                        int pos = sc.nextInt();
                        if (pos < 1 || pos > n + 1) {
                            System.out.println("Invalid position!");
                        } else {
                            for (int i = n; i >= pos; i--) {
                                arr[i] = arr[i - 1];
                            }
                            arr[pos - 1] = elem;
                            n++;
                        }
                    } else if (insChoice == 3) {
                        arr[n] = elem;
                        n++;
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 3:
                    System.out.println("1. Delete from Beginning");
                    System.out.println("2. Delete from Given Position");
                    System.out.println("3. Delete from End");
                    System.out.print("Enter your choice: ");
                    int delChoice = sc.nextInt();
                    if (n == 0) {
                        System.out.println("Array is empty!");
                        break;
                    }
                    if (delChoice == 1) {
                        for (int i = 0; i < n - 1; i++) {
                            arr[i] = arr[i + 1];
                        }
                        n--;
                    } else if (delChoice == 2) {
                        System.out.print("Enter position (1 to " + n + "): ");
                        int pos = sc.nextInt();
                        if (pos < 1 || pos > n) {
                            System.out.println("Invalid position!");
                        } else {
                            for (int i = pos - 1; i < n - 1; i++) {
                                arr[i] = arr[i + 1];
                            }
                            n--;
                        }
                    } else if (delChoice == 3) {
                        n--;
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 4:
                    System.out.print("Enter element to search: ");
                    int key = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (arr[i] == key) {
                            System.out.println("Element found at position " + (i + 1));
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Element not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
