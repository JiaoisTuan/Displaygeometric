import java.util.Scanner;

public class Displaygeoetric {
    public static void main(String[] args) {
        int choose = -1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Rectangle ");
        System.out.println("2. Right triangle ");
        System.out.println("3 .Inverted right triangle ");
        System.out.println("4 . Isosceles triangle ");
        System.out.println(" 0. Exit ");
        System.out.print("Enter your choose :  ");
        choose = scanner.nextInt();

        if (choose == 1) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
        if (choose == 2) {
            for (int i = 1; i <= 5; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
        if (choose == 3) {
            for (int i = 5; i >= 1; i--) {
                for (int j = 0; j < i; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
        if (choose == 4) {
            for (int i = 0; i <3; i++) {
                for (int j = 0; j < 5; j++) {
                    if (i + j >= 2 && j - i <= 2) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }

}
