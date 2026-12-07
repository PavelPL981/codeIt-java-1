package lesson_08.hw8;

public class Task1HW8 {

    static void main() {
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int value : values) {
            System.out.print(value + ", ");
        }
        System.out.println();

        for (int i = values.length - 1; i >= 0; i--) {
            System.out.print(values[i] + ", ");
        }
        System.out.println();

        int temp;
        for (int i = 0; i < values.length / 2; i++) {
            temp = values[i];
            values[i] = values[values.length - 1 - i];
            values[values.length - 1 - i] = temp;
        }

        for (int value : values) {
            System.out.print(value + ", ");
        }
        System.out.println();
    }
}
