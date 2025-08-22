package ru.netology;

import ru.netology.service.CustomsService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Привет, я помогу тебе рассчитать пошлину");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите цену товара (в руб.): ");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг.): ");
        int weight = scanner.nextInt();

        int customsFee = CustomsService.calculateCustoms(price, weight);
        System.out.println("Размер пошлины (в руб.) составит: " + customsFee);
    }
}
