package ru.yandex.praktikum;

import ru.yandex.praktikum.model.Apple;
import ru.yandex.praktikum.model.Food;
import ru.yandex.praktikum.model.Meat;
import ru.yandex.praktikum.model.service.ShoppingCart;

public class Main {

    public static void main(String[] args) {
        Food meat = new Meat(5, 100);
        Food redApple = new Apple(10, 50, "red");
        Food greenApple = new Apple(8, 60, "green");

        Food[] shoppingList = {meat, redApple, greenApple};
        ShoppingCart shoppingCart = new ShoppingCart(shoppingList);

        System.out.println("Total shopping card price: "  + shoppingCart.getTotalPrice());
        System.out.println("Total shopping card price with discounts: "  + shoppingCart.getTotalPriceWithDiscount());
        System.out.println("Total shopping card price with only vegetarian items: "  + shoppingCart.getTotalVeganPrice());
    }
}
