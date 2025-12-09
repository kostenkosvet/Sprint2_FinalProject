package ru.yandex.praktikum.model.service;

import ru.yandex.praktikum.model.Food;

public class ShoppingCart {
    private final Food[] foodArray;

    public ShoppingCart(Food[] foodArray) {
        this.foodArray = foodArray;
    }

    public double getTotalPrice() {
        double price = 0;
        for (int i = 0; i < foodArray.length; i++) {
            price = price + (foodArray[i].getPrice() * foodArray[i].getAmount());
        }
        return price;
    }

    public double getTotalPriceWithDiscount() {
        double price = 0;
        for (int i = 0; i < foodArray.length; i++) {
            double discountedPriceMultiplier = (double) (100 - foodArray[i].getDiscount()) / 100;
            price = price + (foodArray[i].getPrice() * foodArray[i].getAmount() * discountedPriceMultiplier);
        }
        return price;
    }

    public double getTotalVeganPrice() {
        double price = 0;
        for (int i = 0; i < foodArray.length; i++) {
            if (foodArray[i].getIsVegetarian()) {
                price = price + (foodArray[i].getPrice() * foodArray[i].getAmount());
            }
        }
        return price;
    }
}
