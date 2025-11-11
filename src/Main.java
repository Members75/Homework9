import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println(" Задание №1 ");


        int[] inputArray1 = {131, 203, 30, 400, 1241};
        int minPay = inputArray1[0];
        int sumPay = 0;
        float midPay = 0;
        int maxPay = 0;
        for (int max : inputArray1) {
            if (max > maxPay) {
                maxPay = max;
            }
        }
        System.out.println(" Максимальная выплата: " + maxPay);
        for (int min : inputArray1) {
            if (min < minPay) {
                minPay = min;
            }
        }
        System.out.println(" Минимальная выплата: " + minPay);
        for (int sum : inputArray1) {
            sumPay = sum + sumPay;
        }
        System.out.println(" Сумма выплат: " + sumPay);
        for (float mid : inputArray1) {
        }
        midPay = sumPay / 5;
        System.out.println(" Средняя выплата: " + midPay);
        System.out.println("");

        float[] outputArray1 = {sumPay, maxPay, minPay, midPay};
        for (int i = 0; i < outputArray1.length; i++) {
        }
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));


        System.out.println(" Задание №2 ");


        int[] inputArray2 = {253, 321, 435, 625, 2223};
        int element = 0;
        float[] outputArray2 = new float[5];
        for (float pay : inputArray2) {
            float tax = pay * 0.13f;
            outputArray2[element] = tax;
            element++;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));


        System.out.println(" Задание №3 ");


        int[] inputArray3 = {2500, 4000, 6000, 8000, 450};
        boolean[] outputArray3 = new boolean[5];
        int index = 0;
        for (int bonus : inputArray3) {
            if (bonus > 5000) {
                outputArray3[index] = true;
            } else {
                outputArray3[index] = false;
            }
            index++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));


        System.out.println(" Задание №4 ");


        int[] inputArray4 = {200, -110, 435, 330, 43};
        boolean outputArray4 = true;
        for (int overdue : inputArray4) {
            if (overdue < 0) {
                outputArray4 = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(outputArray4);


        System.out.println(" Задание №5 ");


        int[] inputArray5 = {0, 2000, 0, 0, 1200};
        int outputArray5 = 0;
        for (int month : inputArray5) {
            if (month > 0) {
                 outputArray5++;
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(" Прибыльных месяцев: " + outputArray5);
    }
}