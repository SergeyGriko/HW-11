import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

//        int[] weights = {90, 91, 89, 92, 90, 87, 88, 98, 91, 0, 0, 0};
//        int[] weightsCopy = {90, 91, 90, 92, 90, 87, 88, 90, 91, 0, 0, 0};
//        boolean arraysAreEqual = true;
//        arraysAreEqual = weights.length == weightsCopy.length;
//        if (arraysAreEqual) {
//            for (int i = 0; i < weights.length; i++) {
//                if (weights[i] != weightsCopy[i]) {
//                    arraysAreEqual = false;
//                }
//            }
//        }
//        if (arraysAreEqual) {
//            System.out.println("Массивы одинаковы");
//        } else {
//            System.out.println("Массивы не равны");
//        }
//        int maxWeight = -1;
//        for (final int current : weights) {
//            if (current > maxWeight) {
//                maxWeight = current;
//            }
//        }
//        System.out.println("Максимальный вес " + maxWeight);
//        for (int i = 0; i < weights.length - 1 && weights[i + 1] != 0; i++) {
//            System.out.println(weights[i + 1] - weights[i]);
//        }
//        int[] arr = {1, 2};
//        int[] arr2 = {1, 2};
//        System.out.println(Arrays.equals(arr, arr2));

        System.out.println("Задача первая");
        int[] payments = {237, 312, 211, 259, 294};
        int sum = 0;
        for (final int current:payments) {
            sum += current;
        }
        System.out.println("Сумма трат за месяц составила " + sum + " рублей");

        System.out.println();
        System.out.println("Задача вторая");
        int maxPayment = 0;
        for (final int current : payments) {
            if (current > maxPayment) {
                maxPayment = current;
            }
        }
        int minPayment = maxPayment;
        for (final int current : payments) {
            if (current < minPayment) {
                minPayment = current;
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила " + minPayment + " рублей. Максимальная сумма трат за неделю составила " + maxPayment + " рублей");

        System.out.println();
        System.out.println("Задача третья");
        double sumMonth = 0;
        double lengthArr = payments.length;
        for (final int current:payments) {
            sumMonth += current;
        }
        System.out.println("Средняя сумма трат за месяц составила " + sumMonth /lengthArr + " рублей");

        System.out.println();
        System.out.println("Задача четвертая");
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i = 0; i < reverseFullName.length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 -i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }
        System.out.println(Arrays.toString(reverseFullName));
    }
}