package model;

import model.constants.Colour;
import model.constants.Discount;

import java.util.Objects;

public class Apple extends Food{
    public String colour;

    public Apple(int amount, double price, String colour) {
        super(amount,price);
        this.colour = colour;
        isVegetarian = true;
    }

    @Override
    public int getDiscount(){
        if (Objects.equals(colour, Colour.RED)) {
            return Discount.RED_DISCOUNT;
        } else {
            return Discount.NO_DISCOUNT;
        }
    }


}
