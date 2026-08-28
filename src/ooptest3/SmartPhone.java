package ooptest3;

public class SmartPhone extends SmartDevice{
    public double payement(){
        double price=super.payment();
        price=price*0.9;
        return price;
    }
}
