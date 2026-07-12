import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int lives = 3;

        System.out.println("===== ESCAPE ROOM GAME =====");
        System.out.println("1. Start Game");
        System.out.println("2. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 2) {
            System.out.println("Thank You!");
            return;
        }

        // Room 1
        while (lives > 0) {
            System.out.print("\nRoom 1 - Guess the number: ");
            int num = sc.nextInt();

            if (num == 12) {
                System.out.println("Correct! Room 1 Cleared.");
                break;
            } else {
                lives--;
                System.out.println("Wrong! Lives Left: " + lives);
            }
        }

        if (lives == 0) {
            System.out.println("Game Over!");
            return;
        }

        // Room 2
        int arr[] = {1, 2, 3, 4, 5, 6};

        while (lives > 0) {
            System.out.print("\nArray: ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }

            System.out.print("\nIndex of number 6: ");
            int ans = sc.nextInt();

            if (ans == 5) {
                System.out.println("Correct! Room 2 Cleared.");
                break;
            } else {
                lives--;
                System.out.println("Wrong! Lives Left: " + lives);
            }
        }

        if (lives == 0) {
            System.out.println("Game Over!");
            return;
        }

        // Room 3
        String str = "chill";

        while (lives > 0) {
            System.out.print("\nLength of \"" + str + "\" : ");
            int len = sc.nextInt();

            if (len == str.length()) {
                System.out.println("Correct! Room 3 Cleared.");
                break;
            } else {
                lives--;
                System.out.println("Wrong! Lives Left: " + lives);
            }
        }

        if (lives == 0) {
            System.out.println("Game Over!");
            return;
        }

        // Room 4
        while (lives > 0) {

            System.out.println("\nWhich is used to find the length of an array?");
            System.out.println("1. arr.length()");
            System.out.println("2. arr.size()");
            System.out.println("3. arr.length");
            System.out.println("4. arr.count()");

            int option = sc.nextInt();

            switch (option) {
                case 3:
                    System.out.println("Correct!");
                    System.out.println("\nDoor Opens...");
                    System.out.println("YOU ESCAPED!");
                    return;

                case 1:
                case 2:
                case 4:
                    lives--;
                    System.out.println("Wrong! Lives Left: " + lives);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        System.out.println("Game Over!");
    }
}