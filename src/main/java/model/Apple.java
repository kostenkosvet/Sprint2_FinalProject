package model;

public class Apple extends Food implements Discountable{
    public String colour;

    public Apple(int amount, double price, String colour) {
        super(amount,price);
        this.colour = colour;
        isVegetarian = true;
    }

    //Для красных яблок (colour равно "red") скидка должна быть равна 60%: соответствующий метод возвращает значение 60.
    @Override
    public int getDiscount(){
        return 60;
    }


}
