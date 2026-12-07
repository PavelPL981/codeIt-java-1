package lesson_08.hw8;

import java.util.Random;

public class Task2HW8 {

    static void main() {
        int[] people = new int[10];

        for (int i = 0; i < people.length; i++) {
            people[i] = new Random().nextInt(40, 100);
            System.out.print(people[i] + ", ");
        }
        System.out.println();

        double result = averageWeight(people);
        System.out.println("Average weight of people is " + result);
    }

    public static double averageWeight(int[] people) {
        double summa = 0;
        for (int i = 0; i < people.length; i++) {
            summa += people[i];
        }
        return (summa / people.length);
    }
}
