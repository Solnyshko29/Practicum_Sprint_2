package ru.practicum;

import ru.practicum.model.Apple;
import ru.practicum.model.Food;
import ru.practicum.model.Meat;
import ru.practicum.service.ShoppingCart;

import static ru.practicum.model.constants.Colour.GREEN;
import static ru.practicum.model.constants.Colour.RED;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, RED);
        Apple greenApple = new Apple(8, 60, GREEN);

        Food[] foods = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(foods);

        System.out.println("Общая сумма товаров без скидки = " + shoppingCart.getPriceWithoutDiscount() + " рублей");
        System.out.println("Общая сумма товаров со скидкой = " + shoppingCart.getPriceWithDiscount() + " рублей");
        System.out.println("Сумма всех вегетарианских продуктов без скидки = " + shoppingCart.getVegetarianPriceWithoutDiscount() + " рублей");
    }
}