package lesson_09;

import java.util.Scanner;

public class Robot {

    public static int x;
    public static int y;

    static void main() {
        boolean isContinue = true;
        while (isContinue) {
            int command = inputCommand();
            if (command == 1) {
                y -= inputSteps();
            } else if (command == 2) {
                y += inputSteps();
            } else if (command == 3) {
                x += inputSteps();
            } else if (command == 4) {
                x -= inputSteps();
            } else if (command == 5) {
                printCoordinates();
            } else if (command == 6) {
                isContinue = false;
            } else {
                inputError();
            }
        }
    }

    private static void inputError() {
        System.out.println("ERROR!");
    }

    private static void printCoordinates() {
        System.out.println("Координаты: Х " + x + ", Y " + y);
    }

    private static int inputCommand() {
        System.out.println("Введи комаду: \n1 - пойти вниз, "
                + "\n2 - пойти вверх, "
                + "\n3 - пойти направо, "
                + "\n4 - пойти налево, "
                + "\n5 - печать текущих координат, "
                + "\n6 - Выход");
        return new Scanner(System.in).nextInt();
    }

    private static int inputSteps() {
        System.out.println("Введите кол-во шагов: ");
        return new Scanner(System.in).nextInt();
    }
}
