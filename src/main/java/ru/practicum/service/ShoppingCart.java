package ru.practicum.service;

import ru.practicum.model.Food;

public class ShoppingCart {
    private final Food[] selectedFoods;
    public ShoppingCart (Food[] selectedFoods){
        this.selectedFoods = selectedFoods;
    }

    public double getPriceWithoutDiscount(){
        double price = 0;
        for (int i = 0; i<selectedFoods.length; i++){
            Food food = selectedFoods[i];
            price = price + food.getAmount()*food.getPrice();
        }
        return price;
    }

    public double getPriceWithDiscount(){
        double price = 0;
        for (int i = 0; i<selectedFoods.length; i++){
            Food food = selectedFoods[i];
            price = price + food.getAmount()*food.getPrice()*(100 - food.getDiscount())/100;
        }
        return price;
    }

    public double getVegetarianPriceWithoutDiscount(){
        double price = 0;
        for (int i = 0; i<selectedFoods.length; i++){
            Food food = selectedFoods[i];
            if (food.isVegetarian()){
            price = price + food.getAmount()*food.getPrice();}
        }
        return price;
    }
}
