package ru.yandex.praktikum.model;

import ru.yandex.praktikum.model.constants.Discount;

public abstract class Food implements Discountable {
    protected int amount;
    protected double price;
    protected boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    @Override
    public int getDiscount() {
        return Discount.NO_DISCOUNT;
    }

    public double getPrice() {
        return price;
    }

    public boolean getIsVegetarian() {
        return isVegetarian;
    }

    public int getAmount() {
        return amount;
    }

}
