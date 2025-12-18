import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Main.getCostlyPrise();


    }

    public static void getCostlyPrise() {
        Flower flower3 = new Flower();
        flower3.flowerName = "роза";
        flower3.freshness = 1;
        flower3.price = 1000;

        Flower flower1 = new Flower();
        flower1.flowerName = "ромашка";
        flower1.freshness = 2;
        flower1.price = 950;

        Flower flower2 = new Flower();
        flower2.flowerName = "тюльпан";
        flower2.freshness = 3;
        flower2.price = 1100;

        Flower[] flowers = {flower1, flower2, flower3};

        for (Flower flower : flowers) {
            if (flower.freshness <= 1) {
                System.out.println("самый свежей цветок");
                flower.getInfo();
            }
        }


        if (flower1.price > flower2.price) {
            System.out.println("самый дорогой цветок");
            flower1.getInfo();
        } else if (flower2.price > flower1.price) {
            System.out.println("самый дорогой цветок");
            flower2.getInfo();
        } else {
            System.out.println("самый дорогой цветок");
            flower3.getInfo();
        }

    }
}
