package service;

import model.Food;

public class ShoppingCart {
    Food[] foodArray;

    public ShoppingCart(Food[] foodArray) {
        this.foodArray = foodArray;
    }

    public double getTotalPrice() {
        double price = 0;
        for(int i = 0; i < foodArray.length; i++) {
                price = price + (foodArray[i].getPrice() * foodArray[i].getAmount());
        }
        return price;
    }

    public double getTotalPriceWithDiscount() {
        double price = 0;
        for(int i = 0; i < foodArray.length; i++) {

            if (foodArray[i].getDiscount() != 0) {
                price = price + (foodArray[i].getPrice() * foodArray[i].getAmount()*0.6);
            } else {
                price = price + (foodArray[i].getPrice() * foodArray[i].getAmount());
            }
        }
        return price;
    }

    public double getTotalVeganPrice() {
        double price = 0;
        for(int i = 0; i < foodArray.length; i++) {
            if (foodArray[i].getIsVegetarian()) {
                price = price + (foodArray[i].getPrice() * foodArray[i].getAmount());
            }
        }
        return price;
    }
}
