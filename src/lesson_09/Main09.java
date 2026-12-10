package lesson_09;

import java.util.Scanner;

public class Main09 {

    public static int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    static void main() {
        printArray(array);
        array[1] = inputNumber();
        array[3] = inputNumber();
        printArray(array);
    }

    public static void printArray(int[] array) {
        for (int index : array) {
            System.out.print(index + " ");
        }
        System.out.println();
    }

    public static int inputNumber() {
        System.out.println("Enter a number:");
        return new Scanner(System.in).nextInt();
    }
}
