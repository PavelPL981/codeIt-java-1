package lesson_08;

public class Main08 {

    static void main() {
        int[] values = new int[5];

        for (int i = 0; i < values.length; i++) {
            values[i] = i + 10;
        }

        for (int value : values) {
            System.out.println(value);
        }
    }
}
