package ru.practicum.model;

import static ru.practicum.model.constants.Colour.RED;
import static ru.practicum.model.constants.Discount.DISCOUNT_0;
import static ru.practicum.model.constants.Discount.DISCOUNT_60;

public class Apple extends Food{

    private final String colour;
    public Apple (int amount, double price, String colour) {
        this.amount = amount;
        this.price = price;
        this.colour = colour;
        isVegetarian = true;
    }

    @Override
    public double getDiscount(){
        if (colour.equals(RED)){
            return DISCOUNT_60;
        } else {
            return DISCOUNT_0;
        }
    }
}
