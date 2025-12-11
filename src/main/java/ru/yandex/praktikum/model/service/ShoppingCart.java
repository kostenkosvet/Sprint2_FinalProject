package ru.yandex.praktikum.model.service;

import ru.yandex.praktikum.model.Food;

public class ShoppingCart {
    private final Food[] foodArray;

    public ShoppingCart(Food[] foodArray) {
        this.foodArray = foodArray;
    }

    public double getTotalPrice() {
        double price = 0;
        for (Food food : foodArray) {
            price = price + (food.getPrice() * food.getAmount());
        }
        return price;
    }

    public double getTotalPriceWithDiscount() {
        double price = 0;
        for (Food food : foodArray) {
            double discountedPriceMultiplier = (double) (100 - food.getDiscount()) / 100;
            price = price + (food.getPrice() * food.getAmount() * discountedPriceMultiplier);
        }
        return price;
    }

    public double getTotalVeganPrice() {
        double price = 0;
        for (Food food : foodArray) {
            if (food.getIsVegetarian()) {
                price = price + (food.getPrice() * food.getAmount());
            }
        }
        return price;
    }
}
