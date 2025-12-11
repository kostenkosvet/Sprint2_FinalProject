package ru.yandex.praktikum;

import ru.yandex.praktikum.model.Apple;
import ru.yandex.praktikum.model.Food;
import ru.yandex.praktikum.model.Meat;
import ru.yandex.praktikum.model.constants.Colour;
import ru.yandex.praktikum.model.service.ShoppingCart;

public class Main {

    public static void main(String[] args) {
        Food meat = new Meat(5, 100);
        Food redApple = new Apple(10, 50, Colour.RED);
        Food greenApple = new Apple(8, 60, Colour.GREEN);

        Food[] shoppingList = {meat, redApple, greenApple};
        ShoppingCart shoppingCart = new ShoppingCart(shoppingList);

        System.out.printf("Total shopping card price: %s \n", shoppingCart.getTotalPrice());
        System.out.printf("Total shopping card price with discounts: %s \n", shoppingCart.getTotalPriceWithDiscount());
        System.out.printf("Total shopping card price with only vegetarian items: %s \n", shoppingCart.getTotalVeganPrice());
    }
}
