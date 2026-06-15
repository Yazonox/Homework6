//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("Домашняя работа 6");


        System.out.println("Задача 1");

        for (int i = 1; i < 11; i++) {
            System.out.println(i);
        }

        System.out.println("Задача 2");

        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }

        System.out.println("Задача 3");

        for (int i = 0; i < 18; i += 2) {
            System.out.println(i);
        }

        System.out.println("Задача 4");

        for (int i = 10; i > -11; i--) {
            System.out.println(i);
        }

        System.out.println("Задача 5");

        for (int i = 1904; i < 2097; i += 4) {
            System.out.println(i + " год является високосным");
        }

        System.out.println("Задача 6");

        for (int i = 7; i < 99; i += 7) {
            System.out.println(i);
        }

        System.out.println("Задача 7");

        for (int i = 1; i < 513; i = i * 2) {
            System.out.println(i);
        }

        System.out.println("Задача 8");

        int deposit = 29000;
        int sumOfSavings = 0;


        for (int i = 1; i < 13; i++) {
            sumOfSavings += deposit;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + sumOfSavings + "рублей");
        }

        System.out.println("Задача 9");

        int depositSec = 29000;
        float sumOfSavingsSec = 0;
        float bankingKoeff = 1.01f;

        for (int i = 1; i < 13; i++) {
            sumOfSavingsSec = (sumOfSavingsSec + depositSec) * bankingKoeff;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + sumOfSavingsSec + "рублей");
        }

        System.out.println("Задача 10");

        byte two = 2;
        int result = 0;

        for (int i = 1; i < 11; i++){
            result = two * i;
            System.out.println(two + " * " + i + " = " + result);
        }


    }
}