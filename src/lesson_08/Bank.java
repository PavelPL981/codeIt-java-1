package lesson_08;

import java.util.Random;

public class Bank {

    static void main() {
        int[] people = new int[5];
        double summa = 0;

        for (int i = 0; i < people.length; i++) {
            people[i] = new Random().nextInt(100);
            summa += people[i];
        }

        double average = summa / (people.length);

        for (int person : people) {
            System.out.println(person);
        }

        System.out.println("summa = " + summa);
        System.out.println("average = " + average);

    }
}
